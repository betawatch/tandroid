// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class f1b extends s31 {
    /* JADX WARN: Removed duplicated region for block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0078 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0388  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public f1b(Context context, TLObject tLObject, int i, int i2, dsb dsbVar, ave aveVar) {
        super(context, aveVar);
        dsb dsbVar2;
        uzc uzcVar;
        xzc xzcVar;
        ArrayList<dsb> arrayList;
        dsb dsbVar3;
        vo5 k;
        jpd o0;
        boolean z = tLObject instanceof jpd;
        if (z) {
            jpd jpdVar = (jpd) tLObject;
            uzcVar = jpdVar.set;
            ArrayList<dsb> arrayList2 = jpdVar.documents;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                dsbVar3 = arrayList2.get(0);
                dsbVar2 = dsbVar3;
                if (uzcVar == null && dsbVar2 != null && (o0 = ut6.e0(yhf.w0).o0(n57.n1(dsbVar2), true)) != null) {
                    uzcVar = o0.set;
                }
                uzc uzcVar2 = uzcVar;
                if (dsbVar2 == null) {
                    TLObject y = uzcVar2 == null ? null : sc4.y(uzcVar2.thumbs, 90, false, null, false);
                    y = y == null ? dsbVar2 : y;
                    boolean z2 = y instanceof dsb;
                    if (z2) {
                        k = vo5.c(sc4.y(dsbVar2.thumbs, 90, false, null, false), dsbVar2);
                    } else {
                        k = vo5.k((qnc) y, dsbVar2, tLObject instanceof vzc ? ((vzc) tLObject).set.thumb_version : z ? ((jpd) tLObject).set.thumb_version : 0);
                    }
                    vo5 vo5Var = k;
                    if (z2 && (n57.W2(dsbVar2, true) || n57.b5(dsbVar2) || n57.F3(dsbVar2, false))) {
                        this.a.j(vo5.b(dsbVar2), "50_50", vo5Var, null, 0, tLObject);
                    } else if (vo5Var == null || vo5Var.p != 1) {
                        this.a.n(vo5Var, "50_50", "webp", null, tLObject);
                    } else {
                        this.a.n(vo5Var, "50_50", "tgs", null, tLObject);
                    }
                } else {
                    this.a.n(null, null, "webp", null, tLObject);
                }
                if (n57.P4(dsbVar2)) {
                    this.a.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                }
                switch (i2) {
                    case 0:
                        if (uzcVar2 != null) {
                            if (uzcVar2.masks) {
                                this.b.setText(md6.M0(2131748278, null));
                                this.c.setText(md6.a0("MasksRemovedInfo", null, 2131748277, uzcVar2.title));
                                return;
                            }
                            boolean z3 = uzcVar2.emojis;
                            TextView textView = this.b;
                            if (!z3) {
                                textView.setText(md6.M0(2131744236, null));
                                this.c.setText(md6.a0("StickersRemovedInfo", null, 2131744235, uzcVar2.title));
                                return;
                            }
                            textView.setText(md6.M0(2131751094, null));
                            TextView textView2 = this.c;
                            if (i > 1) {
                                textView2.setText(md6.G(i, "EmojiRemovedMultipleInfo", new Object[0]));
                                return;
                            } else {
                                textView2.setText(md6.a0("EmojiRemovedInfo", null, 2131751093, uzcVar2.title));
                                return;
                            }
                        }
                        return;
                    case 1:
                        if (uzcVar2 != null) {
                            if (uzcVar2.masks) {
                                this.b.setText(md6.M0(2131748284, null));
                                this.c.setText(md6.a0("MasksArchivedInfo", null, 2131748283, uzcVar2.title));
                                return;
                            }
                            boolean z4 = uzcVar2.emojis;
                            TextView textView3 = this.b;
                            if (z4) {
                                textView3.setText(md6.M0(2131751110, null));
                                this.c.setText(md6.a0("EmojiArchivedInfo", null, 2131751109, uzcVar2.title));
                                return;
                            } else {
                                textView3.setText(md6.M0(2131744251, null));
                                this.c.setText(md6.a0("StickersArchivedInfo", null, 2131744250, uzcVar2.title));
                                return;
                            }
                        }
                        return;
                    case 2:
                        if (uzcVar2 != null) {
                            if (uzcVar2.masks) {
                                this.b.setText(md6.M0(2131754396, null));
                                this.c.setText(md6.a0("AddMasksInstalledInfo", null, 2131754395, uzcVar2.title));
                                return;
                            }
                            boolean z5 = uzcVar2.emojis;
                            TextView textView4 = this.b;
                            if (!z5) {
                                textView4.setText(md6.M0(2131754380, null));
                                this.c.setText(md6.a0("AddStickersInstalledInfo", null, 2131754379, uzcVar2.title));
                                return;
                            }
                            textView4.setText(md6.M0(2131754433, null));
                            TextView textView5 = this.c;
                            if (i > 1) {
                                textView5.setText(md6.G(i, "AddEmojiMultipleInstalledInfo", new Object[0]));
                                return;
                            } else {
                                textView5.setText(md6.a0("AddEmojiInstalledInfo", null, 2131754432, uzcVar2.title));
                                return;
                            }
                        }
                        return;
                    case 3:
                        this.b.setText(md6.M0(2131745813, null));
                        this.c.setVisibility(8);
                        return;
                    case 4:
                        this.b.setText(md6.M0(2131745814, null));
                        this.c.setVisibility(8);
                        return;
                    case 5:
                        this.b.setText(md6.M0(2131754347, null));
                        this.c.setVisibility(8);
                        return;
                    case 6:
                        if (yhf.h(yhf.w0).p() || rd7.w1(yhf.w0).R3()) {
                            this.b.setText(md6.a0("LimitReachedFavoriteStickers", null, 2131748602, Integer.valueOf(rd7.w1(yhf.w0).r4.o1.f())));
                            this.c.setText(md6.a0("LimitReachedFavoriteStickersSubtitlePremium", null, 2131748600, new Object[0]));
                            return;
                        } else {
                            this.b.setText(md6.a0("LimitReachedFavoriteStickers", null, 2131748602, Integer.valueOf(rd7.w1(yhf.w0).r4.n1.f())));
                            this.c.setText(pm.S2(md6.a0("LimitReachedFavoriteStickersSubtitle", null, 2131748601, Integer.valueOf(rd7.w1(yhf.w0).r4.o1.f())), -1, 2, new wg1(context, (byte) 22), null));
                            return;
                        }
                    case 7:
                        boolean p = yhf.h(yhf.w0).p();
                        if (!rd7.w1(yhf.w0).R3() && !p) {
                            this.b.setText(md6.a0(null, null, 2131748605, Integer.valueOf(rd7.w1(yhf.w0).r4.l1.f())));
                            this.c.setText(pm.S2(md6.a0(null, null, 2131748604, Integer.valueOf(rd7.w1(yhf.w0).r4.m1.f())), -1, 2, new wg1(context, (byte) 23), null));
                            return;
                        } else {
                            TextView textView6 = this.b;
                            us usVar = rd7.w1(yhf.w0).r4;
                            textView6.setText(md6.a0(null, null, 2131748605, Integer.valueOf((p ? usVar.m1 : usVar.l1).f())));
                            this.c.setText(md6.M0(2131748603, null));
                            return;
                        }
                    default:
                        return;
                }
            }
            dsbVar3 = dsbVar;
            dsbVar2 = dsbVar3;
            if (uzcVar == null) {
                uzcVar = o0.set;
            }
            uzc uzcVar22 = uzcVar;
            if (dsbVar2 == null) {
            }
            if (n57.P4(dsbVar2)) {
            }
            switch (i2) {
            }
        } else if (tLObject instanceof vzc) {
            vzc vzcVar = (vzc) tLObject;
            uzcVar = vzcVar.set;
            dsb dsbVar4 = vzcVar.cover;
            if (dsbVar4 != null) {
                dsbVar3 = dsbVar4;
            } else if (vzcVar.covers.isEmpty()) {
                if ((vzcVar instanceof xzc) && (arrayList = (xzcVar = (xzc) vzcVar).documents) != null && !arrayList.isEmpty()) {
                    dsbVar3 = xzcVar.documents.get(0);
                }
                dsbVar3 = dsbVar;
            } else {
                dsbVar3 = vzcVar.covers.get(0);
            }
            dsbVar2 = dsbVar3;
            if (uzcVar == null) {
            }
            uzc uzcVar222 = uzcVar;
            if (dsbVar2 == null) {
            }
            if (n57.P4(dsbVar2)) {
            }
            switch (i2) {
            }
        } else {
            if (dsbVar == null && tLObject != null) {
                boolean z6 = i21.a;
                nw1.c(tLObject.getClass(), "Invalid type of the given setObject: ");
                throw null;
            }
            dsbVar2 = dsbVar;
            uzcVar = null;
            if (uzcVar == null) {
            }
            uzc uzcVar2222 = uzcVar;
            if (dsbVar2 == null) {
            }
            if (n57.P4(dsbVar2)) {
            }
            switch (i2) {
            }
        }
    }
}
