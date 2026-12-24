// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class m54 implements f38 {
    public final ArrayList a;
    public ArrayList b;
    public ArrayList[] c;
    public final int d;
    public boolean e = false;
    public final /* synthetic */ o54 f;

    public m54(o54 o54Var, int i, ArrayList arrayList) {
        this.f = o54Var;
        this.d = i;
        this.a = arrayList == null ? new ArrayList() : arrayList;
    }

    public final void a(int i, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        ArrayList<Long> arrayList;
        if (i >= 0) {
            ArrayList[] arrayListArr = this.c;
            if (i < arrayListArr.length) {
                if (tL_messages_stickerSet == null || tL_messages_stickerSet.documents == null) {
                    arrayListArr[i] = new ArrayList(12);
                    for (int i2 = 0; i2 < 12; i2++) {
                        this.c[i].add(null);
                    }
                    return;
                }
                arrayListArr[i] = new ArrayList();
                for (int i3 = 0; i3 < tL_messages_stickerSet.documents.size(); i3++) {
                    TLRPC.Document document = tL_messages_stickerSet.documents.get(i3);
                    if (document == null) {
                        this.c[i].add(null);
                    } else {
                        w74 w74Var = new w74();
                        long j = document.id;
                        for (int i4 = 0; i4 < tL_messages_stickerSet.packs.size() && ((arrayList = tL_messages_stickerSet.packs.get(i4).documents) == null || !arrayList.contains(Long.valueOf(j))); i4++) {
                        }
                        w74Var.a = tL_messages_stickerSet;
                        w74Var.b = document.id;
                        this.c[i].add(w74Var);
                        if (this.f.A1) {
                            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                            if (this.c[i].size() >= ((stickerSet == null || stickerSet.emojis) ? 16 : 10)) {
                                return;
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
        }
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.StickerSet stickerSet;
        if (i == j38.D0) {
            for (int i3 = 0; i3 < this.b.size(); i3++) {
                if (this.b.get(i3) == null) {
                    x57 e0 = x57.e0(this.d);
                    ArrayList arrayList = this.a;
                    TLRPC.TL_messages_stickerSet o0 = e0.o0((TLRPC.InputStickerSet) arrayList.get(i3), true);
                    if (this.b.size() == 1 && o0 != null && (stickerSet = o0.set) != null && !stickerSet.emojis) {
                        o54 o54Var = this.f;
                        o54Var.dismiss();
                        Context context = o54Var.getContext();
                        e eVar = o54Var.l1;
                        TLRPC.InputStickerSet inputStickerSet = (TLRPC.InputStickerSet) arrayList.get(i3);
                        e eVar2 = o54Var.l1;
                        new iob(context, eVar, inputStickerSet, null, eVar2 instanceof yx1 ? ((yx1) eVar2).e0 : null, o54Var.K0).show();
                        return;
                    }
                    this.b.set(i3, o0);
                    if (o0 != null) {
                        a(i3, o0);
                    }
                }
            }
            o54 o54Var2 = ((b54) this).h;
            o54Var2.E0();
            hy hyVar = o54Var2.p1;
            if (hyVar == null || hyVar.getAdapter() == null) {
                return;
            }
            hyVar.getAdapter().f();
        }
    }
}
