// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class c24 implements uv7 {
    public final ArrayList a;
    public ArrayList b;
    public ArrayList[] c;
    public final int d;
    public boolean e = false;
    public final /* synthetic */ e24 f;

    public c24(e24 e24Var, int i, ArrayList arrayList) {
        this.f = e24Var;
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
                        b44 b44Var = new b44();
                        long j = document.id;
                        for (int i4 = 0; i4 < tL_messages_stickerSet.packs.size() && ((arrayList = tL_messages_stickerSet.packs.get(i4).documents) == null || !arrayList.contains(Long.valueOf(j))); i4++) {
                        }
                        b44Var.a = tL_messages_stickerSet;
                        b44Var.b = document.id;
                        this.c[i].add(b44Var);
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

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.StickerSet stickerSet;
        if (i == yv7.D0) {
            for (int i3 = 0; i3 < this.b.size(); i3++) {
                if (this.b.get(i3) == null) {
                    sy6 e0 = sy6.e0(this.d);
                    ArrayList arrayList = this.a;
                    TLRPC.TL_messages_stickerSet o0 = e0.o0((x7c) arrayList.get(i3), true);
                    if (this.b.size() == 1 && o0 != null && (stickerSet = o0.set) != null && !stickerSet.emojis) {
                        e24 e24Var = this.f;
                        e24Var.dismiss();
                        Context context = e24Var.getContext();
                        e eVar = e24Var.l1;
                        x7c x7cVar = (x7c) arrayList.get(i3);
                        e eVar2 = e24Var.l1;
                        new tcb(context, eVar, x7cVar, null, eVar2 instanceof yv1 ? ((yv1) eVar2).e0 : null, e24Var.K0).show();
                        return;
                    }
                    this.b.set(i3, o0);
                    if (o0 != null) {
                        a(i3, o0);
                    }
                }
            }
            e24 e24Var2 = ((s14) this).h;
            e24Var2.E0();
            qx qxVar = e24Var2.p1;
            if (qxVar == null || qxVar.getAdapter() == null) {
                return;
            }
            qxVar.getAdapter().f();
        }
    }
}
