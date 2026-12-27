// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class g54 implements a38 {
    public final ArrayList a;
    public ArrayList b;
    public ArrayList[] c;
    public final int d;
    public boolean e = false;
    public final /* synthetic */ i54 f;

    public g54(i54 i54Var, int i, ArrayList arrayList) {
        this.f = i54Var;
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
                        q74 q74Var = new q74();
                        long j = document.id;
                        for (int i4 = 0; i4 < tL_messages_stickerSet.packs.size() && ((arrayList = tL_messages_stickerSet.packs.get(i4).documents) == null || !arrayList.contains(Long.valueOf(j))); i4++) {
                        }
                        q74Var.a = tL_messages_stickerSet;
                        q74Var.b = document.id;
                        this.c[i].add(q74Var);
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

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.StickerSet stickerSet;
        if (i == e38.D0) {
            for (int i3 = 0; i3 < this.b.size(); i3++) {
                if (this.b.get(i3) == null) {
                    q57 e0 = q57.e0(this.d);
                    ArrayList arrayList = this.a;
                    TLRPC.TL_messages_stickerSet o0 = e0.o0((TLRPC.InputStickerSet) arrayList.get(i3), true);
                    if (this.b.size() == 1 && o0 != null && (stickerSet = o0.set) != null && !stickerSet.emojis) {
                        i54 i54Var = this.f;
                        i54Var.dismiss();
                        Context context = i54Var.getContext();
                        e eVar = i54Var.l1;
                        TLRPC.InputStickerSet inputStickerSet = (TLRPC.InputStickerSet) arrayList.get(i3);
                        e eVar2 = i54Var.l1;
                        new bob(context, eVar, inputStickerSet, null, eVar2 instanceof rx1 ? ((rx1) eVar2).e0 : null, i54Var.K0).show();
                        return;
                    }
                    this.b.set(i3, o0);
                    if (o0 != null) {
                        a(i3, o0);
                    }
                }
            }
            i54 i54Var2 = ((v44) this).h;
            i54Var2.E0();
            fy fyVar = i54Var2.p1;
            if (fyVar == null || fyVar.getAdapter() == null) {
                return;
            }
            fyVar.getAdapter().f();
        }
    }
}
