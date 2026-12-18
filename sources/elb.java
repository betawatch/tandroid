// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class elb extends s41 {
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
    public elb(Context context, TLObject tLObject, int i, int i2, TLRPC.Document document, f6c f6cVar) {
        super(context, f6cVar);
        TLRPC.Document document2;
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_stickerSetFullCovered tL_stickerSetFullCovered;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.Document document3;
        qy5 k;
        TLRPC.TL_messages_stickerSet n0;
        boolean z = tLObject instanceof TLRPC.TL_messages_stickerSet;
        if (z) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject;
            stickerSet = tL_messages_stickerSet.set;
            ArrayList<TLRPC.Document> arrayList2 = tL_messages_stickerSet.documents;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                document3 = arrayList2.get(0);
                document2 = document3;
                if (stickerSet == null && document2 != null && (n0 = l47.d0(ztc.w0).n0(ug7.j1(document2), true)) != null) {
                    stickerSet = n0.set;
                }
                TLRPC.StickerSet stickerSet2 = stickerSet;
                if (document2 == null) {
                    TLObject x = stickerSet2 == null ? null : kj4.x(stickerSet2.thumbs, 90, false, null, false);
                    x = x == null ? document2 : x;
                    boolean z2 = x instanceof TLRPC.Document;
                    if (z2) {
                        k = qy5.c(kj4.x(document2.thumbs, 90, false, null, false), document2);
                    } else {
                        k = qy5.k((TLRPC.PhotoSize) x, document2, tLObject instanceof TLRPC.StickerSetCovered ? ((TLRPC.StickerSetCovered) tLObject).set.thumb_version : z ? ((TLRPC.TL_messages_stickerSet) tLObject).set.thumb_version : 0);
                    }
                    qy5 qy5Var = k;
                    if (z2 && (ug7.P2(document2, true) || ug7.S4(document2) || ug7.x3(document2, false))) {
                        this.a.j(qy5.b(document2), "50_50", qy5Var, null, 0, tLObject);
                    } else if (qy5Var == null || qy5Var.p != 1) {
                        this.a.o(qy5Var, "50_50", "webp", null, tLObject);
                    } else {
                        this.a.o(qy5Var, "50_50", "tgs", null, tLObject);
                    }
                } else {
                    this.a.o(null, null, "webp", null, tLObject);
                }
                if (ug7.G4(document2)) {
                    this.a.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                }
                switch (i2) {
                    case 0:
                        if (stickerSet2 != null) {
                            if (stickerSet2.masks) {
                                this.b.setText(on6.M0(2131748354, null));
                                this.c.setText(on6.a0("MasksRemovedInfo", null, 2131748353, stickerSet2.title));
                                return;
                            }
                            boolean z3 = stickerSet2.emojis;
                            TextView textView = this.b;
                            if (!z3) {
                                textView.setText(on6.M0(2131744377, null));
                                this.c.setText(on6.a0("StickersRemovedInfo", null, 2131744376, stickerSet2.title));
                                return;
                            }
                            textView.setText(on6.M0(2131751130, null));
                            TextView textView2 = this.c;
                            if (i > 1) {
                                textView2.setText(on6.G(i, "EmojiRemovedMultipleInfo", new Object[0]));
                                return;
                            } else {
                                textView2.setText(on6.a0("EmojiRemovedInfo", null, 2131751129, stickerSet2.title));
                                return;
                            }
                        }
                        return;
                    case 1:
                        if (stickerSet2 != null) {
                            if (stickerSet2.masks) {
                                this.b.setText(on6.M0(2131748360, null));
                                this.c.setText(on6.a0("MasksArchivedInfo", null, 2131748359, stickerSet2.title));
                                return;
                            }
                            boolean z4 = stickerSet2.emojis;
                            TextView textView3 = this.b;
                            if (z4) {
                                textView3.setText(on6.M0(2131751146, null));
                                this.c.setText(on6.a0("EmojiArchivedInfo", null, 2131751145, stickerSet2.title));
                                return;
                            } else {
                                textView3.setText(on6.M0(2131744392, null));
                                this.c.setText(on6.a0("StickersArchivedInfo", null, 2131744391, stickerSet2.title));
                                return;
                            }
                        }
                        return;
                    case 2:
                        if (stickerSet2 != null) {
                            if (stickerSet2.masks) {
                                this.b.setText(on6.M0(2131754396, null));
                                this.c.setText(on6.a0("AddMasksInstalledInfo", null, 2131754395, stickerSet2.title));
                                return;
                            }
                            boolean z5 = stickerSet2.emojis;
                            TextView textView4 = this.b;
                            if (!z5) {
                                textView4.setText(on6.M0(2131754380, null));
                                this.c.setText(on6.a0("AddStickersInstalledInfo", null, 2131754379, stickerSet2.title));
                                return;
                            }
                            textView4.setText(on6.M0(2131754433, null));
                            TextView textView5 = this.c;
                            if (i > 1) {
                                textView5.setText(on6.G(i, "AddEmojiMultipleInstalledInfo", new Object[0]));
                                return;
                            } else {
                                textView5.setText(on6.a0("AddEmojiInstalledInfo", null, 2131754432, stickerSet2.title));
                                return;
                            }
                        }
                        return;
                    case 3:
                        this.b.setText(on6.M0(2131745888, null));
                        this.c.setVisibility(8);
                        return;
                    case 4:
                        this.b.setText(on6.M0(2131745889, null));
                        this.c.setVisibility(8);
                        return;
                    case 5:
                        this.b.setText(on6.M0(2131754347, null));
                        this.c.setVisibility(8);
                        return;
                    case 6:
                        if (ztc.h(ztc.w0).p() || ep7.s1(ztc.w0).N3()) {
                            this.b.setText(on6.a0("LimitReachedFavoriteStickers", null, 2131748648, Integer.valueOf(ep7.s1(ztc.w0).q4.g1.f())));
                            this.c.setText(on6.a0("LimitReachedFavoriteStickersSubtitlePremium", null, 2131748646, new Object[0]));
                            return;
                        } else {
                            this.b.setText(on6.a0("LimitReachedFavoriteStickers", null, 2131748648, Integer.valueOf(ep7.s1(ztc.w0).q4.f1.f())));
                            this.c.setText(cm.Q2(on6.a0("LimitReachedFavoriteStickersSubtitle", null, 2131748647, Integer.valueOf(ep7.s1(ztc.w0).q4.g1.f())), -1, 2, new di1(context, (byte) 22), null));
                            return;
                        }
                    case 7:
                        boolean p = ztc.h(ztc.w0).p();
                        if (!ep7.s1(ztc.w0).N3() && !p) {
                            this.b.setText(on6.a0(null, null, 2131748651, Integer.valueOf(ep7.s1(ztc.w0).q4.d1.f())));
                            this.c.setText(cm.Q2(on6.a0(null, null, 2131748650, Integer.valueOf(ep7.s1(ztc.w0).q4.e1.f())), -1, 2, new di1(context, (byte) 23), null));
                            return;
                        } else {
                            TextView textView6 = this.b;
                            hs hsVar = ep7.s1(ztc.w0).q4;
                            textView6.setText(on6.a0(null, null, 2131748651, Integer.valueOf((p ? hsVar.e1 : hsVar.d1).f())));
                            this.c.setText(on6.M0(2131748649, null));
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
            if (ug7.G4(document2)) {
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
            if (ug7.G4(document2)) {
            }
            switch (i2) {
            }
        } else {
            if (document == null && tLObject != null) {
                boolean z6 = g31.a;
                dz1.c(tLObject.getClass(), "Invalid type of the given setObject: ");
                throw null;
            }
            document2 = document;
            stickerSet = null;
            if (stickerSet == null) {
            }
            TLRPC.StickerSet stickerSet2222 = stickerSet;
            if (document2 == null) {
            }
            if (ug7.G4(document2)) {
            }
            switch (i2) {
            }
        }
    }
}
