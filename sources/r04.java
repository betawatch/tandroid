// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class r04 implements ut7 {
    public final ArrayList a;
    public ArrayList b;
    public ArrayList[] c;
    public final int d;
    public boolean e = false;
    public final /* synthetic */ t04 f;

    public r04(t04 t04Var, int i, ArrayList arrayList) {
        this.f = t04Var;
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
                        c34 c34Var = new c34();
                        long j = document.id;
                        for (int i4 = 0; i4 < tL_messages_stickerSet.packs.size() && ((arrayList = tL_messages_stickerSet.packs.get(i4).documents) == null || !arrayList.contains(Long.valueOf(j))); i4++) {
                        }
                        c34Var.a = tL_messages_stickerSet;
                        c34Var.b = document.id;
                        this.c[i].add(c34Var);
                        if (this.f.x1) {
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

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.StickerSet stickerSet;
        if (i == yt7.D0) {
            for (int i3 = 0; i3 < this.b.size(); i3++) {
                if (this.b.get(i3) == null) {
                    yw6 d0 = yw6.d0(this.d);
                    ArrayList arrayList = this.a;
                    TLRPC.TL_messages_stickerSet n0 = d0.n0((TLRPC.InputStickerSet) arrayList.get(i3), true);
                    if (this.b.size() == 1 && n0 != null && (stickerSet = n0.set) != null && !stickerSet.emojis) {
                        t04 t04Var = this.f;
                        t04Var.dismiss();
                        Context context = t04Var.getContext();
                        e eVar = t04Var.i1;
                        TLRPC.InputStickerSet inputStickerSet = (TLRPC.InputStickerSet) arrayList.get(i3);
                        e eVar2 = t04Var.i1;
                        new icb(context, eVar, inputStickerSet, null, eVar2 instanceof gw1 ? ((gw1) eVar2).a0 : null, t04Var.H0).show();
                        return;
                    }
                    this.b.set(i3, n0);
                    if (n0 != null) {
                        a(i3, n0);
                    }
                }
            }
            t04 t04Var2 = ((f04) this).h;
            t04Var2.D0();
            zw zwVar = t04Var2.m1;
            if (zwVar == null || zwVar.getAdapter() == null) {
                return;
            }
            zwVar.getAdapter().f();
        }
    }
}
