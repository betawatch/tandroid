// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class d24 implements ax7 {
    public final ArrayList a;
    public ArrayList b;
    public ArrayList[] c;
    public final int d;
    public boolean e = false;
    public final /* synthetic */ f24 f;

    public d24(f24 f24Var, int i, ArrayList arrayList) {
        this.f = f24Var;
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
                        c44 c44Var = new c44();
                        long j = document.id;
                        for (int i4 = 0; i4 < tL_messages_stickerSet.packs.size() && ((arrayList = tL_messages_stickerSet.packs.get(i4).documents) == null || !arrayList.contains(Long.valueOf(j))); i4++) {
                        }
                        c44Var.a = tL_messages_stickerSet;
                        c44Var.b = document.id;
                        this.c[i].add(c44Var);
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

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.StickerSet stickerSet;
        if (i == ex7.D0) {
            for (int i3 = 0; i3 < this.b.size(); i3++) {
                if (this.b.get(i3) == null) {
                    zz6 e0 = zz6.e0(this.d);
                    ArrayList arrayList = this.a;
                    TLRPC.TL_messages_stickerSet o0 = e0.o0((oac) arrayList.get(i3), true);
                    if (this.b.size() == 1 && o0 != null && (stickerSet = o0.set) != null && !stickerSet.emojis) {
                        f24 f24Var = this.f;
                        f24Var.dismiss();
                        Context context = f24Var.getContext();
                        e eVar = f24Var.l1;
                        oac oacVar = (oac) arrayList.get(i3);
                        e eVar2 = f24Var.l1;
                        new meb(context, eVar, oacVar, null, eVar2 instanceof yv1 ? ((yv1) eVar2).e0 : null, f24Var.K0).show();
                        return;
                    }
                    this.b.set(i3, o0);
                    if (o0 != null) {
                        a(i3, o0);
                    }
                }
            }
            f24 f24Var2 = ((t14) this).h;
            f24Var2.E0();
            qx qxVar = f24Var2.p1;
            if (qxVar == null || qxVar.getAdapter() == null) {
                return;
            }
            qxVar.getAdapter().f();
        }
    }
}
