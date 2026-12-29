// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class gdb extends k41 {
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
    public gdb(Context context, TLObject tLObject, int i, int i2, TLRPC.Document document, ule uleVar) {
        super(context, uleVar);
        TLRPC.Document document2;
        TLRPC.StickerSet stickerSet;
        luc lucVar;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.Document document3;
        au5 k;
        TLRPC.TL_messages_stickerSet o0;
        boolean z = tLObject instanceof TLRPC.TL_messages_stickerSet;
        if (z) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject;
            stickerSet = tL_messages_stickerSet.set;
            ArrayList<TLRPC.Document> arrayList2 = tL_messages_stickerSet.documents;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                document3 = arrayList2.get(0);
                document2 = document3;
                if (stickerSet == null && document2 != null && (o0 = zz6.e0(t9f.w0).o0(dc7.n1(document2), true)) != null) {
                    stickerSet = o0.set;
                }
                TLRPC.StickerSet stickerSet2 = stickerSet;
                if (document2 == null) {
                    TLObject y = stickerSet2 == null ? null : pg4.y(stickerSet2.thumbs, 90, false, null, false);
                    y = y == null ? document2 : y;
                    boolean z2 = y instanceof TLRPC.Document;
                    if (z2) {
                        k = au5.c(pg4.y(document2.thumbs, 90, false, null, false), document2);
                    } else {
                        k = au5.k((TLRPC.PhotoSize) y, document2, tLObject instanceof juc ? ((juc) tLObject).set.thumb_version : z ? ((TLRPC.TL_messages_stickerSet) tLObject).set.thumb_version : 0);
                    }
                    au5 au5Var = k;
                    if (z2 && (dc7.W2(document2, true) || dc7.b5(document2) || dc7.G3(document2, false))) {
                        this.a.i(au5.b(document2), "50_50", au5Var, null, 0, tLObject);
                    } else if (au5Var == null || au5Var.p != 1) {
                        this.a.o(au5Var, "50_50", "webp", null, tLObject);
                    } else {
                        this.a.o(au5Var, "50_50", "tgs", null, tLObject);
                    }
                } else {
                    this.a.o(null, null, "webp", null, tLObject);
                }
                if (dc7.P4(document2)) {
                    this.a.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                }
                switch (i2) {
                    case 0:
                        if (stickerSet2 != null) {
                            if (stickerSet2.masks) {
                                this.b.setText(fj6.M0(2131748278, null));
                                this.c.setText(fj6.a0("MasksRemovedInfo", null, 2131748277, stickerSet2.title));
                                return;
                            }
                            boolean z3 = stickerSet2.emojis;
                            TextView textView = this.b;
                            if (!z3) {
                                textView.setText(fj6.M0(2131744273, null));
                                this.c.setText(fj6.a0("StickersRemovedInfo", null, 2131744272, stickerSet2.title));
                                return;
                            }
                            textView.setText(fj6.M0(2131751094, null));
                            TextView textView2 = this.c;
                            if (i > 1) {
                                textView2.setText(fj6.G(i, "EmojiRemovedMultipleInfo", new Object[0]));
                                return;
                            } else {
                                textView2.setText(fj6.a0("EmojiRemovedInfo", null, 2131751093, stickerSet2.title));
                                return;
                            }
                        }
                        return;
                    case 1:
                        if (stickerSet2 != null) {
                            if (stickerSet2.masks) {
                                this.b.setText(fj6.M0(2131748284, null));
                                this.c.setText(fj6.a0("MasksArchivedInfo", null, 2131748283, stickerSet2.title));
                                return;
                            }
                            boolean z4 = stickerSet2.emojis;
                            TextView textView3 = this.b;
                            if (z4) {
                                textView3.setText(fj6.M0(2131751110, null));
                                this.c.setText(fj6.a0("EmojiArchivedInfo", null, 2131751109, stickerSet2.title));
                                return;
                            } else {
                                textView3.setText(fj6.M0(2131744288, null));
                                this.c.setText(fj6.a0("StickersArchivedInfo", null, 2131744287, stickerSet2.title));
                                return;
                            }
                        }
                        return;
                    case 2:
                        if (stickerSet2 != null) {
                            if (stickerSet2.masks) {
                                this.b.setText(fj6.M0(2131754396, null));
                                this.c.setText(fj6.a0("AddMasksInstalledInfo", null, 2131754395, stickerSet2.title));
                                return;
                            }
                            boolean z5 = stickerSet2.emojis;
                            TextView textView4 = this.b;
                            if (!z5) {
                                textView4.setText(fj6.M0(2131754380, null));
                                this.c.setText(fj6.a0("AddStickersInstalledInfo", null, 2131754379, stickerSet2.title));
                                return;
                            }
                            textView4.setText(fj6.M0(2131754433, null));
                            TextView textView5 = this.c;
                            if (i > 1) {
                                textView5.setText(fj6.G(i, "AddEmojiMultipleInstalledInfo", new Object[0]));
                                return;
                            } else {
                                textView5.setText(fj6.a0("AddEmojiInstalledInfo", null, 2131754432, stickerSet2.title));
                                return;
                            }
                        }
                        return;
                    case 3:
                        this.b.setText(fj6.M0(2131745813, null));
                        this.c.setVisibility(8);
                        return;
                    case 4:
                        this.b.setText(fj6.M0(2131745814, null));
                        this.c.setVisibility(8);
                        return;
                    case 5:
                        this.b.setText(fj6.M0(2131754347, null));
                        this.c.setVisibility(8);
                        return;
                    case 6:
                        if (t9f.h(t9f.w0).p() || mk7.w1(t9f.w0).R3()) {
                            this.b.setText(fj6.a0("LimitReachedFavoriteStickers", null, 2131748602, Integer.valueOf(mk7.w1(t9f.w0).r4.o1.f())));
                            this.c.setText(fj6.a0("LimitReachedFavoriteStickersSubtitlePremium", null, 2131748600, new Object[0]));
                            return;
                        } else {
                            this.b.setText(fj6.a0("LimitReachedFavoriteStickers", null, 2131748602, Integer.valueOf(mk7.w1(t9f.w0).r4.n1.f())));
                            this.c.setText(nm.S2(fj6.a0("LimitReachedFavoriteStickersSubtitle", null, 2131748601, Integer.valueOf(mk7.w1(t9f.w0).r4.o1.f())), -1, 2, new rh1(context, (byte) 22), null));
                            return;
                        }
                    case 7:
                        boolean p = t9f.h(t9f.w0).p();
                        if (!mk7.w1(t9f.w0).R3() && !p) {
                            this.b.setText(fj6.a0(null, null, 2131748605, Integer.valueOf(mk7.w1(t9f.w0).r4.l1.f())));
                            this.c.setText(nm.S2(fj6.a0(null, null, 2131748604, Integer.valueOf(mk7.w1(t9f.w0).r4.m1.f())), -1, 2, new rh1(context, (byte) 23), null));
                            return;
                        } else {
                            TextView textView6 = this.b;
                            ss ssVar = mk7.w1(t9f.w0).r4;
                            textView6.setText(fj6.a0(null, null, 2131748605, Integer.valueOf((p ? ssVar.m1 : ssVar.l1).f())));
                            this.c.setText(fj6.M0(2131748603, null));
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
            if (dc7.P4(document2)) {
            }
            switch (i2) {
            }
        } else if (tLObject instanceof juc) {
            juc jucVar = (juc) tLObject;
            stickerSet = jucVar.set;
            TLRPC.Document document4 = jucVar.cover;
            if (document4 != null) {
                document3 = document4;
            } else if (jucVar.covers.isEmpty()) {
                if ((jucVar instanceof luc) && (arrayList = (lucVar = (luc) jucVar).documents) != null && !arrayList.isEmpty()) {
                    document3 = lucVar.documents.get(0);
                }
                document3 = document;
            } else {
                document3 = jucVar.covers.get(0);
            }
            document2 = document3;
            if (stickerSet == null) {
            }
            TLRPC.StickerSet stickerSet222 = stickerSet;
            if (document2 == null) {
            }
            if (dc7.P4(document2)) {
            }
            switch (i2) {
            }
        } else {
            if (document == null && tLObject != null) {
                boolean z6 = z21.a;
                ay1.b(tLObject.getClass(), "Invalid type of the given setObject: ");
                throw null;
            }
            document2 = document;
            stickerSet = null;
            if (stickerSet == null) {
            }
            TLRPC.StickerSet stickerSet2222 = stickerSet;
            if (document2 == null) {
            }
            if (dc7.P4(document2)) {
            }
            switch (i2) {
            }
        }
    }
}
