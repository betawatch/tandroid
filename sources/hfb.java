// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class hfb extends x31 {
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
    public hfb(Context context, TLObject tLObject, int i, int i2, TLRPC.Document document, k0c k0cVar) {
        super(context, k0cVar);
        TLRPC.Document document2;
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_stickerSetFullCovered tL_stickerSetFullCovered;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.Document document3;
        gu5 k;
        TLRPC.TL_messages_stickerSet o0;
        boolean z = tLObject instanceof TLRPC.TL_messages_stickerSet;
        if (z) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject;
            stickerSet = tL_messages_stickerSet.set;
            ArrayList<TLRPC.Document> arrayList2 = tL_messages_stickerSet.documents;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                document3 = arrayList2.get(0);
                document2 = document3;
                if (stickerSet == null && document2 != null && (o0 = uz6.e0(znc.t0).o0(fc7.m1(document2), true)) != null) {
                    stickerSet = o0.set;
                }
                TLRPC.StickerSet stickerSet2 = stickerSet;
                if (document2 == null) {
                    TLObject y = stickerSet2 == null ? null : uf4.y(stickerSet2.thumbs, 90, false, null, false);
                    y = y == null ? document2 : y;
                    boolean z2 = y instanceof TLRPC.Document;
                    if (z2) {
                        k = gu5.c(uf4.y(document2.thumbs, 90, false, null, false), document2);
                    } else {
                        k = gu5.k((TLRPC.PhotoSize) y, document2, tLObject instanceof TLRPC.StickerSetCovered ? ((TLRPC.StickerSetCovered) tLObject).set.thumb_version : z ? ((TLRPC.TL_messages_stickerSet) tLObject).set.thumb_version : 0);
                    }
                    gu5 gu5Var = k;
                    if (z2 && (fc7.Q2(document2, true) || fc7.X4(document2) || fc7.C3(document2, false))) {
                        this.a.j(gu5.b(document2), "50_50", gu5Var, null, 0, tLObject);
                    } else if (gu5Var == null || gu5Var.p != 1) {
                        this.a.o(gu5Var, "50_50", "webp", null, tLObject);
                    } else {
                        this.a.o(gu5Var, "50_50", "tgs", null, tLObject);
                    }
                } else {
                    this.a.o(null, null, "webp", null, tLObject);
                }
                if (fc7.L4(document2)) {
                    this.a.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                }
                switch (i2) {
                    case 0:
                        if (stickerSet2 != null) {
                            if (stickerSet2.masks) {
                                this.b.setText(wi6.M0(2131748341, null));
                                this.c.setText(wi6.a0("MasksRemovedInfo", null, 2131748340, stickerSet2.title));
                                return;
                            }
                            boolean z3 = stickerSet2.emojis;
                            TextView textView = this.b;
                            if (!z3) {
                                textView.setText(wi6.M0(2131744334, null));
                                this.c.setText(wi6.a0("StickersRemovedInfo", null, 2131744333, stickerSet2.title));
                                return;
                            }
                            textView.setText(wi6.M0(2131751127, null));
                            TextView textView2 = this.c;
                            if (i > 1) {
                                textView2.setText(wi6.G(i, "EmojiRemovedMultipleInfo", new Object[0]));
                                return;
                            } else {
                                textView2.setText(wi6.a0("EmojiRemovedInfo", null, 2131751126, stickerSet2.title));
                                return;
                            }
                        }
                        return;
                    case 1:
                        if (stickerSet2 != null) {
                            if (stickerSet2.masks) {
                                this.b.setText(wi6.M0(2131748347, null));
                                this.c.setText(wi6.a0("MasksArchivedInfo", null, 2131748346, stickerSet2.title));
                                return;
                            }
                            boolean z4 = stickerSet2.emojis;
                            TextView textView3 = this.b;
                            if (z4) {
                                textView3.setText(wi6.M0(2131751143, null));
                                this.c.setText(wi6.a0("EmojiArchivedInfo", null, 2131751142, stickerSet2.title));
                                return;
                            } else {
                                textView3.setText(wi6.M0(2131744349, null));
                                this.c.setText(wi6.a0("StickersArchivedInfo", null, 2131744348, stickerSet2.title));
                                return;
                            }
                        }
                        return;
                    case 2:
                        if (stickerSet2 != null) {
                            if (stickerSet2.masks) {
                                this.b.setText(wi6.M0(2131754396, null));
                                this.c.setText(wi6.a0("AddMasksInstalledInfo", null, 2131754395, stickerSet2.title));
                                return;
                            }
                            boolean z5 = stickerSet2.emojis;
                            TextView textView4 = this.b;
                            if (!z5) {
                                textView4.setText(wi6.M0(2131754380, null));
                                this.c.setText(wi6.a0("AddStickersInstalledInfo", null, 2131754379, stickerSet2.title));
                                return;
                            }
                            textView4.setText(wi6.M0(2131754433, null));
                            TextView textView5 = this.c;
                            if (i > 1) {
                                textView5.setText(wi6.G(i, "AddEmojiMultipleInstalledInfo", new Object[0]));
                                return;
                            } else {
                                textView5.setText(wi6.a0("AddEmojiInstalledInfo", null, 2131754432, stickerSet2.title));
                                return;
                            }
                        }
                        return;
                    case 3:
                        this.b.setText(wi6.M0(2131745874, null));
                        this.c.setVisibility(8);
                        return;
                    case 4:
                        this.b.setText(wi6.M0(2131745875, null));
                        this.c.setVisibility(8);
                        return;
                    case 5:
                        this.b.setText(wi6.M0(2131754347, null));
                        this.c.setVisibility(8);
                        return;
                    case 6:
                        if (znc.h(znc.t0).p() || pk7.u1(znc.t0).P3()) {
                            this.b.setText(wi6.a0("LimitReachedFavoriteStickers", null, 2131748635, Integer.valueOf(pk7.u1(znc.t0).n4.l1.f())));
                            this.c.setText(wi6.a0("LimitReachedFavoriteStickersSubtitlePremium", null, 2131748633, new Object[0]));
                            return;
                        } else {
                            this.b.setText(wi6.a0("LimitReachedFavoriteStickers", null, 2131748635, Integer.valueOf(pk7.u1(znc.t0).n4.k1.f())));
                            this.c.setText(bm.R2(wi6.a0("LimitReachedFavoriteStickersSubtitle", null, 2131748634, Integer.valueOf(pk7.u1(znc.t0).n4.l1.f())), -1, 2, new gh1(context, (byte) 22), null));
                            return;
                        }
                    case 7:
                        boolean p = znc.h(znc.t0).p();
                        if (!pk7.u1(znc.t0).P3() && !p) {
                            this.b.setText(wi6.a0(null, null, 2131748638, Integer.valueOf(pk7.u1(znc.t0).n4.i1.f())));
                            this.c.setText(bm.R2(wi6.a0(null, null, 2131748637, Integer.valueOf(pk7.u1(znc.t0).n4.j1.f())), -1, 2, new gh1(context, (byte) 23), null));
                            return;
                        } else {
                            TextView textView6 = this.b;
                            gs gsVar = pk7.u1(znc.t0).n4;
                            textView6.setText(wi6.a0(null, null, 2131748638, Integer.valueOf((p ? gsVar.j1 : gsVar.i1).f())));
                            this.c.setText(wi6.M0(2131748636, null));
                            return;
                        }
                    default:
                        return;
                }
            }
            document3 = document;
            document2 = document3;
            if (stickerSet == null) {
                stickerSet = o0.set;
            }
            TLRPC.StickerSet stickerSet22 = stickerSet;
            if (document2 == null) {
            }
            if (fc7.L4(document2)) {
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
            if (fc7.L4(document2)) {
            }
            switch (i2) {
            }
        } else {
            if (document == null && tLObject != null) {
                boolean z6 = l21.a;
                i32.c(tLObject.getClass(), "Invalid type of the given setObject: ");
                throw null;
            }
            document2 = document;
            stickerSet = null;
            if (stickerSet == null) {
            }
            TLRPC.StickerSet stickerSet2222 = stickerSet;
            if (document2 == null) {
            }
            if (fc7.L4(document2)) {
            }
            switch (i2) {
            }
        }
    }
}
