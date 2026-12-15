// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class mdb extends a41 {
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
    public mdb(Context context, TLObject tLObject, int i, int i2, TLRPC.Document document, cyb cybVar) {
        super(context, cybVar);
        TLRPC.Document document2;
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_stickerSetFullCovered tL_stickerSetFullCovered;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.Document document3;
        vt5 k;
        TLRPC.TL_messages_stickerSet n0;
        boolean z = tLObject instanceof TLRPC.TL_messages_stickerSet;
        if (z) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject;
            stickerSet = tL_messages_stickerSet.set;
            ArrayList<TLRPC.Document> arrayList2 = tL_messages_stickerSet.documents;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                document3 = arrayList2.get(0);
                document2 = document3;
                if (stickerSet == null && document2 != null && (n0 = sy6.d0(ilc.t0).n0(db7.j1(document2), true)) != null) {
                    stickerSet = n0.set;
                }
                TLRPC.StickerSet stickerSet2 = stickerSet;
                if (document2 == null) {
                    TLObject x = stickerSet2 == null ? null : xf4.x(stickerSet2.thumbs, 90, false, null, false);
                    x = x == null ? document2 : x;
                    boolean z2 = x instanceof TLRPC.Document;
                    if (z2) {
                        k = vt5.c(xf4.x(document2.thumbs, 90, false, null, false), document2);
                    } else {
                        k = vt5.k((TLRPC.PhotoSize) x, document2, tLObject instanceof TLRPC.StickerSetCovered ? ((TLRPC.StickerSetCovered) tLObject).set.thumb_version : z ? ((TLRPC.TL_messages_stickerSet) tLObject).set.thumb_version : 0);
                    }
                    vt5 vt5Var = k;
                    if (z2 && (db7.M2(document2, true) || db7.P4(document2) || db7.u3(document2, false))) {
                        this.a.j(vt5.b(document2), "50_50", vt5Var, null, 0, tLObject);
                    } else if (vt5Var == null || vt5Var.p != 1) {
                        this.a.o(vt5Var, "50_50", "webp", null, tLObject);
                    } else {
                        this.a.o(vt5Var, "50_50", "tgs", null, tLObject);
                    }
                } else {
                    this.a.o(null, null, "webp", null, tLObject);
                }
                if (db7.D4(document2)) {
                    this.a.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                }
                switch (i2) {
                    case 0:
                        if (stickerSet2 != null) {
                            if (stickerSet2.masks) {
                                this.b.setText(ki6.M0(2131748390, null));
                                this.c.setText(ki6.a0("MasksRemovedInfo", null, 2131748389, stickerSet2.title));
                                return;
                            }
                            boolean z3 = stickerSet2.emojis;
                            TextView textView = this.b;
                            if (!z3) {
                                textView.setText(ki6.M0(2131744413, null));
                                this.c.setText(ki6.a0("StickersRemovedInfo", null, 2131744412, stickerSet2.title));
                                return;
                            }
                            textView.setText(ki6.M0(2131751130, null));
                            TextView textView2 = this.c;
                            if (i > 1) {
                                textView2.setText(ki6.G(i, "EmojiRemovedMultipleInfo", new Object[0]));
                                return;
                            } else {
                                textView2.setText(ki6.a0("EmojiRemovedInfo", null, 2131751129, stickerSet2.title));
                                return;
                            }
                        }
                        return;
                    case 1:
                        if (stickerSet2 != null) {
                            if (stickerSet2.masks) {
                                this.b.setText(ki6.M0(2131748396, null));
                                this.c.setText(ki6.a0("MasksArchivedInfo", null, 2131748395, stickerSet2.title));
                                return;
                            }
                            boolean z4 = stickerSet2.emojis;
                            TextView textView3 = this.b;
                            if (z4) {
                                textView3.setText(ki6.M0(2131751146, null));
                                this.c.setText(ki6.a0("EmojiArchivedInfo", null, 2131751145, stickerSet2.title));
                                return;
                            } else {
                                textView3.setText(ki6.M0(2131744428, null));
                                this.c.setText(ki6.a0("StickersArchivedInfo", null, 2131744427, stickerSet2.title));
                                return;
                            }
                        }
                        return;
                    case 2:
                        if (stickerSet2 != null) {
                            if (stickerSet2.masks) {
                                this.b.setText(ki6.M0(2131754396, null));
                                this.c.setText(ki6.a0("AddMasksInstalledInfo", null, 2131754395, stickerSet2.title));
                                return;
                            }
                            boolean z5 = stickerSet2.emojis;
                            TextView textView4 = this.b;
                            if (!z5) {
                                textView4.setText(ki6.M0(2131754380, null));
                                this.c.setText(ki6.a0("AddStickersInstalledInfo", null, 2131754379, stickerSet2.title));
                                return;
                            }
                            textView4.setText(ki6.M0(2131754433, null));
                            TextView textView5 = this.c;
                            if (i > 1) {
                                textView5.setText(ki6.G(i, "AddEmojiMultipleInstalledInfo", new Object[0]));
                                return;
                            } else {
                                textView5.setText(ki6.a0("AddEmojiInstalledInfo", null, 2131754432, stickerSet2.title));
                                return;
                            }
                        }
                        return;
                    case 3:
                        this.b.setText(ki6.M0(2131745924, null));
                        this.c.setVisibility(8);
                        return;
                    case 4:
                        this.b.setText(ki6.M0(2131745925, null));
                        this.c.setVisibility(8);
                        return;
                    case 5:
                        this.b.setText(ki6.M0(2131754347, null));
                        this.c.setVisibility(8);
                        return;
                    case 6:
                        if (ilc.h(ilc.t0).p() || oj7.s1(ilc.t0).N3()) {
                            this.b.setText(ki6.a0("LimitReachedFavoriteStickers", null, 2131748684, Integer.valueOf(oj7.s1(ilc.t0).n4.f1.f())));
                            this.c.setText(ki6.a0("LimitReachedFavoriteStickersSubtitlePremium", null, 2131748682, new Object[0]));
                            return;
                        } else {
                            this.b.setText(ki6.a0("LimitReachedFavoriteStickers", null, 2131748684, Integer.valueOf(oj7.s1(ilc.t0).n4.e1.f())));
                            this.c.setText(bm.Q2(ki6.a0("LimitReachedFavoriteStickersSubtitle", null, 2131748683, Integer.valueOf(oj7.s1(ilc.t0).n4.f1.f())), -1, 2, new jh1(context, (byte) 22), null));
                            return;
                        }
                    case 7:
                        boolean p = ilc.h(ilc.t0).p();
                        if (!oj7.s1(ilc.t0).N3() && !p) {
                            this.b.setText(ki6.a0(null, null, 2131748687, Integer.valueOf(oj7.s1(ilc.t0).n4.c1.f())));
                            this.c.setText(bm.Q2(ki6.a0(null, null, 2131748686, Integer.valueOf(oj7.s1(ilc.t0).n4.d1.f())), -1, 2, new jh1(context, (byte) 23), null));
                            return;
                        } else {
                            TextView textView6 = this.b;
                            gs gsVar = oj7.s1(ilc.t0).n4;
                            textView6.setText(ki6.a0(null, null, 2131748687, Integer.valueOf((p ? gsVar.d1 : gsVar.c1).f())));
                            this.c.setText(ki6.M0(2131748685, null));
                            return;
                        }
                    default:
                        return;
                }
            }
            document3 = document;
            document2 = document3;
            if (stickerSet == null) {
                stickerSet = n0.set;
            }
            TLRPC.StickerSet stickerSet22 = stickerSet;
            if (document2 == null) {
            }
            if (db7.D4(document2)) {
            }
            switch (i2) {
            }
        } else if (tLObject instanceof TLRPC.StickerSetCovered) {
            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) tLObject;
            stickerSet = stickerSetCovered.set;
            TLRPC.Document document4 = stickerSetCovered.cover;
            if (document4 != null) {
                document3 = document4;
            } else if (stickerSetCovered.covers.isEmpty()) {
                if ((stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) && (arrayList = (tL_stickerSetFullCovered = (TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents) != null && !arrayList.isEmpty()) {
                    document3 = tL_stickerSetFullCovered.documents.get(0);
                }
                document3 = document;
            } else {
                document3 = stickerSetCovered.covers.get(0);
            }
            document2 = document3;
            if (stickerSet == null) {
            }
            TLRPC.StickerSet stickerSet222 = stickerSet;
            if (document2 == null) {
            }
            if (db7.D4(document2)) {
            }
            switch (i2) {
            }
        } else {
            if (document == null && tLObject != null) {
                boolean z6 = o21.a;
                p32.c(tLObject.getClass(), "Invalid type of the given setObject: ");
                throw null;
            }
            document2 = document;
            stickerSet = null;
            if (stickerSet == null) {
            }
            TLRPC.StickerSet stickerSet2222 = stickerSet;
            if (document2 == null) {
            }
            if (db7.D4(document2)) {
            }
            switch (i2) {
            }
        }
    }
}
