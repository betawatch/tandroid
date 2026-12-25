// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class k54 implements r28 {
    public final ArrayList a;
    public ArrayList b;
    public ArrayList[] c;
    public final int d;
    public boolean e = false;
    public final /* synthetic */ m54 f;

    public k54(m54 m54Var, int i, ArrayList arrayList) {
        this.f = m54Var;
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
                        u74 u74Var = new u74();
                        long j = document.id;
                        for (int i4 = 0; i4 < tL_messages_stickerSet.packs.size() && ((arrayList = tL_messages_stickerSet.packs.get(i4).documents) == null || !arrayList.contains(Long.valueOf(j))); i4++) {
                        }
                        u74Var.a = tL_messages_stickerSet;
                        u74Var.b = document.id;
                        this.c[i].add(u74Var);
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

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.StickerSet stickerSet;
        if (i == v28.D0) {
            for (int i3 = 0; i3 < this.b.size(); i3++) {
                if (this.b.get(i3) == null) {
                    i57 e0 = i57.e0(this.d);
                    ArrayList arrayList = this.a;
                    TLRPC.TL_messages_stickerSet o0 = e0.o0((TLRPC.InputStickerSet) arrayList.get(i3), true);
                    if (this.b.size() == 1 && o0 != null && (stickerSet = o0.set) != null && !stickerSet.emojis) {
                        m54 m54Var = this.f;
                        m54Var.dismiss();
                        Context context = m54Var.getContext();
                        e eVar = m54Var.l1;
                        TLRPC.InputStickerSet inputStickerSet = (TLRPC.InputStickerSet) arrayList.get(i3);
                        e eVar2 = m54Var.l1;
                        new jnb(context, eVar, inputStickerSet, null, eVar2 instanceof wx1 ? ((wx1) eVar2).e0 : null, m54Var.K0).show();
                        return;
                    }
                    this.b.set(i3, o0);
                    if (o0 != null) {
                        a(i3, o0);
                    }
                }
            }
            m54 m54Var2 = ((z44) this).h;
            m54Var2.E0();
            hy hyVar = m54Var2.p1;
            if (hyVar == null || hyVar.getAdapter() == null) {
                return;
            }
            hyVar.getAdapter().f();
        }
    }
}
