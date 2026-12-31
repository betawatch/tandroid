// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class f6b extends y31 {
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
    public f6b(Context context, TLObject tLObject, int i, int i2, TLRPC.Document document, wue wueVar) {
        super(context, wueVar);
        TLRPC.Document document2;
        rzc rzcVar;
        uzc uzcVar;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.Document document3;
        tq5 k;
        dpd o0;
        boolean z = tLObject instanceof dpd;
        if (z) {
            dpd dpdVar = (dpd) tLObject;
            rzcVar = dpdVar.set;
            ArrayList<TLRPC.Document> arrayList2 = dpdVar.documents;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                document3 = arrayList2.get(0);
                document2 = document3;
                if (rzcVar == null && document2 != null && (o0 = cw6.e0(zhf.w0).o0(z77.o1(document2), true)) != null) {
                    rzcVar = o0.set;
                }
                rzc rzcVar2 = rzcVar;
                if (document2 == null) {
                    TLObject y = rzcVar2 == null ? null : le4.y(rzcVar2.thumbs, 90, false, null, false);
                    y = y == null ? document2 : y;
                    boolean z2 = y instanceof TLRPC.Document;
                    if (z2) {
                        k = tq5.d(le4.y(document2.thumbs, 90, false, null, false), document2);
                    } else {
                        k = tq5.k((TLRPC.PhotoSize) y, document2, tLObject instanceof szc ? ((szc) tLObject).set.thumb_version : z ? ((dpd) tLObject).set.thumb_version : 0);
                    }
                    tq5 tq5Var = k;
                    if (z2 && (z77.W2(document2, true) || z77.b5(document2) || z77.G3(document2, false))) {
                        this.a.j(tq5.c(document2), "50_50", tq5Var, null, 0, tLObject);
                    } else if (tq5Var == null || tq5Var.p != 1) {
                        this.a.o(tq5Var, "50_50", "webp", null, tLObject);
                    } else {
                        this.a.o(tq5Var, "50_50", "tgs", null, tLObject);
                    }
                } else {
                    this.a.o(null, null, "webp", null, tLObject);
                }
                if (z77.P4(document2)) {
                    this.a.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                }
                switch (i2) {
                    case 0:
                        if (rzcVar2 != null) {
                            if (rzcVar2.masks) {
                                this.b.setText(rf6.M0(2131748278, null));
                                this.c.setText(rf6.a0("MasksRemovedInfo", null, 2131748277, rzcVar2.title));
                                return;
                            }
                            boolean z3 = rzcVar2.emojis;
                            TextView textView = this.b;
                            if (!z3) {
                                textView.setText(rf6.M0(2131744271, null));
                                this.c.setText(rf6.a0("StickersRemovedInfo", null, 2131744270, rzcVar2.title));
                                return;
                            }
                            textView.setText(rf6.M0(2131751094, null));
                            TextView textView2 = this.c;
                            if (i > 1) {
                                textView2.setText(rf6.G(i, "EmojiRemovedMultipleInfo", new Object[0]));
                                return;
                            } else {
                                textView2.setText(rf6.a0("EmojiRemovedInfo", null, 2131751093, rzcVar2.title));
                                return;
                            }
                        }
                        return;
                    case 1:
                        if (rzcVar2 != null) {
                            if (rzcVar2.masks) {
                                this.b.setText(rf6.M0(2131748284, null));
                                this.c.setText(rf6.a0("MasksArchivedInfo", null, 2131748283, rzcVar2.title));
                                return;
                            }
                            boolean z4 = rzcVar2.emojis;
                            TextView textView3 = this.b;
                            if (z4) {
                                textView3.setText(rf6.M0(2131751110, null));
                                this.c.setText(rf6.a0("EmojiArchivedInfo", null, 2131751109, rzcVar2.title));
                                return;
                            } else {
                                textView3.setText(rf6.M0(2131744286, null));
                                this.c.setText(rf6.a0("StickersArchivedInfo", null, 2131744285, rzcVar2.title));
                                return;
                            }
                        }
                        return;
                    case 2:
                        if (rzcVar2 != null) {
                            if (rzcVar2.masks) {
                                this.b.setText(rf6.M0(2131754396, null));
                                this.c.setText(rf6.a0("AddMasksInstalledInfo", null, 2131754395, rzcVar2.title));
                                return;
                            }
                            boolean z5 = rzcVar2.emojis;
                            TextView textView4 = this.b;
                            if (!z5) {
                                textView4.setText(rf6.M0(2131754380, null));
                                this.c.setText(rf6.a0("AddStickersInstalledInfo", null, 2131754379, rzcVar2.title));
                                return;
                            }
                            textView4.setText(rf6.M0(2131754433, null));
                            TextView textView5 = this.c;
                            if (i > 1) {
                                textView5.setText(rf6.G(i, "AddEmojiMultipleInstalledInfo", new Object[0]));
                                return;
                            } else {
                                textView5.setText(rf6.a0("AddEmojiInstalledInfo", null, 2131754432, rzcVar2.title));
                                return;
                            }
                        }
                        return;
                    case 3:
                        this.b.setText(rf6.M0(2131745813, null));
                        this.c.setVisibility(8);
                        return;
                    case 4:
                        this.b.setText(rf6.M0(2131745814, null));
                        this.c.setVisibility(8);
                        return;
                    case 5:
                        this.b.setText(rf6.M0(2131754347, null));
                        this.c.setVisibility(8);
                        return;
                    case 6:
                        if (zhf.h(zhf.w0).p() || gg7.w1(zhf.w0).R3()) {
                            this.b.setText(rf6.a0("LimitReachedFavoriteStickers", null, 2131748602, Integer.valueOf(gg7.w1(zhf.w0).r4.o1.f())));
                            this.c.setText(rf6.a0("LimitReachedFavoriteStickersSubtitlePremium", null, 2131748600, new Object[0]));
                            return;
                        } else {
                            this.b.setText(rf6.a0("LimitReachedFavoriteStickers", null, 2131748602, Integer.valueOf(gg7.w1(zhf.w0).r4.n1.f())));
                            this.c.setText(pm.S2(rf6.a0("LimitReachedFavoriteStickersSubtitle", null, 2131748601, Integer.valueOf(gg7.w1(zhf.w0).r4.o1.f())), -1, 2, new ch1(context, (byte) 22), null));
                            return;
                        }
                    case 7:
                        boolean p = zhf.h(zhf.w0).p();
                        if (!gg7.w1(zhf.w0).R3() && !p) {
                            this.b.setText(rf6.a0(null, null, 2131748605, Integer.valueOf(gg7.w1(zhf.w0).r4.l1.f())));
                            this.c.setText(pm.S2(rf6.a0(null, null, 2131748604, Integer.valueOf(gg7.w1(zhf.w0).r4.m1.f())), -1, 2, new ch1(context, (byte) 23), null));
                            return;
                        } else {
                            TextView textView6 = this.b;
                            us usVar = gg7.w1(zhf.w0).r4;
                            textView6.setText(rf6.a0(null, null, 2131748605, Integer.valueOf((p ? usVar.m1 : usVar.l1).f())));
                            this.c.setText(rf6.M0(2131748603, null));
                            return;
                        }
                    default:
                        return;
                }
            }
            document3 = document;
            document2 = document3;
            if (rzcVar == null) {
                rzcVar = o0.set;
            }
            rzc rzcVar22 = rzcVar;
            if (document2 == null) {
            }
            if (z77.P4(document2)) {
            }
            switch (i2) {
            }
        } else if (tLObject instanceof szc) {
            szc szcVar = (szc) tLObject;
            rzcVar = szcVar.set;
            TLRPC.Document document4 = szcVar.cover;
            if (document4 != null) {
                document3 = document4;
            } else if (szcVar.covers.isEmpty()) {
                if ((szcVar instanceof uzc) && (arrayList = (uzcVar = (uzc) szcVar).documents) != null && !arrayList.isEmpty()) {
                    document3 = uzcVar.documents.get(0);
                }
                document3 = document;
            } else {
                document3 = szcVar.covers.get(0);
            }
            document2 = document3;
            if (rzcVar == null) {
            }
            rzc rzcVar222 = rzcVar;
            if (document2 == null) {
            }
            if (z77.P4(document2)) {
            }
            switch (i2) {
            }
        } else {
            if (document == null && tLObject != null) {
                boolean z6 = n21.a;
                zw1.b(tLObject.getClass(), "Invalid type of the given setObject: ");
                throw null;
            }
            document2 = document;
            rzcVar = null;
            if (rzcVar == null) {
            }
            rzc rzcVar2222 = rzcVar;
            if (document2 == null) {
            }
            if (z77.P4(document2)) {
            }
            switch (i2) {
            }
        }
    }
}
