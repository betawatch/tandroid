// default package

import android.content.Context;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class h05 extends h61 {
    public static final HashMap k0;
    public TLRPC.Document g0;
    public TLRPC.VideoSize h0;
    public boolean i0;
    public final v64 j0;

    static {
        HashMap hashMap = new HashMap();
        k0 = hashMap;
        o40.s(1, hashMap, "1⃣", 3, "2⃣");
        o40.s(6, hashMap, "3⃣", 12, "4⃣");
        hashMap.put(24, "5⃣");
    }

    public h05(vb2 vb2Var, int i, ayb aybVar) {
        super(vb2Var, i, aybVar);
        this.j0 = new v64(this, vb2Var, (byte) 4);
    }

    @Override // h61
    public final boolean C() {
        return this.j;
    }

    @Override // h61
    public final void I(bb7 bb7Var, im1 im1Var) {
        if (im1Var == null) {
            return;
        }
        this.a.playSoundEffect(0);
        K(bb7Var, im1Var);
    }

    @Override // h61
    public final void K(bb7 bb7Var, im1 im1Var) {
        TLRPC.Message message;
        int i = bb7Var.D;
        ea2 ea2Var = this.a;
        if (i == 25) {
            im1 delegate = ea2Var.getDelegate();
            if (delegate != null) {
                bm.f3(new pj4(this, delegate, (TLRPC.TL_messageActionGiftCode) this.i.k.action, (byte) 7));
                return;
            }
            return;
        }
        String str = null;
        if (i == 18) {
            TLRPC.TL_premiumGiftOption tL_premiumGiftOption = new TLRPC.TL_premiumGiftOption();
            bb7 bb7Var2 = this.i;
            TLRPC.MessageAction messageAction = bb7Var2.k.action;
            tL_premiumGiftOption.amount = messageAction.amount;
            tL_premiumGiftOption.months = messageAction.months;
            tL_premiumGiftOption.currency = messageAction.currency;
            if (bb7Var2 != null && (messageAction instanceof TLRPC.TL_messageActionGiftCode) && !V()) {
                str = ((TLRPC.TL_messageActionGiftCode) this.i.k.action).slug;
            }
            String str2 = str;
            im1 delegate2 = ea2Var.getDelegate();
            if (delegate2 != null) {
                bm.f3(new kp1(this, delegate2, tL_premiumGiftOption, str2, (byte) 22));
                return;
            }
            return;
        }
        bb7 bb7Var3 = this.i;
        if (bb7Var3 == null || (message = bb7Var3.k) == null) {
            return;
        }
        ayb aybVar = ea2Var.I0.J;
        TLRPC.MessageAction messageAction2 = message.action;
        if (messageAction2 instanceof TLRPC.TL_messageActionGiftStars) {
            Context context = ea2Var.getContext();
            TLRPC.Message message2 = bb7Var3.k;
            int i2 = message2.date;
            TLRPC.Peer peer = message2.from_id;
            TLRPC.Peer peer2 = message2.peer_id;
            TLRPC.TL_messageActionGiftStars tL_messageActionGiftStars = (TLRPC.TL_messageActionGiftStars) message2.action;
            TL_stars.StarsTransaction starsTransaction = new TL_stars.StarsTransaction();
            starsTransaction.title = null;
            starsTransaction.description = null;
            starsTransaction.photo = null;
            TL_stars.TL_starsTransactionPeer tL_starsTransactionPeer = new TL_stars.TL_starsTransactionPeer();
            starsTransaction.peer = tL_starsTransactionPeer;
            tL_starsTransactionPeer.peer = peer;
            starsTransaction.date = i2;
            starsTransaction.amount = TL_stars.StarsAmount.ofStars(tL_messageActionGiftStars.stars);
            starsTransaction.id = tL_messageActionGiftStars.transaction_id;
            starsTransaction.gift = true;
            starsTransaction.sent_by = peer;
            starsTransaction.received_by = peer2;
            k9b.m1(context, false, 0L, this.c, starsTransaction, aybVar);
            return;
        }
        if (messageAction2 instanceof TLRPC.TL_messageActionPrizeStars) {
            Context context2 = ea2Var.getContext();
            TLRPC.Message message3 = bb7Var3.k;
            int i3 = message3.date;
            TLRPC.Peer peer3 = message3.from_id;
            TLRPC.Peer peer4 = message3.peer_id;
            TLRPC.TL_messageActionPrizeStars tL_messageActionPrizeStars = (TLRPC.TL_messageActionPrizeStars) message3.action;
            TL_stars.StarsTransaction starsTransaction2 = new TL_stars.StarsTransaction();
            starsTransaction2.title = null;
            starsTransaction2.description = null;
            starsTransaction2.photo = null;
            TL_stars.TL_starsTransactionPeer tL_starsTransactionPeer2 = new TL_stars.TL_starsTransactionPeer();
            starsTransaction2.peer = tL_starsTransactionPeer2;
            tL_starsTransactionPeer2.peer = tL_messageActionPrizeStars.boost_peer;
            starsTransaction2.date = i3;
            starsTransaction2.amount = TL_stars.StarsAmount.ofStars(tL_messageActionPrizeStars.stars);
            starsTransaction2.id = tL_messageActionPrizeStars.transaction_id;
            starsTransaction2.gift = true;
            starsTransaction2.flags |= TLObject.FLAG_13;
            starsTransaction2.giveaway_post_id = tL_messageActionPrizeStars.giveaway_msg_id;
            starsTransaction2.sent_by = peer3;
            starsTransaction2.received_by = peer4;
            k9b.m1(context2, false, 0L, this.c, starsTransaction2, aybVar);
            return;
        }
        if (messageAction2 instanceof TLRPC.TL_messageActionGiftTon) {
            Context context3 = ea2Var.getContext();
            TLRPC.Message message4 = bb7Var3.k;
            int i4 = message4.date;
            TLRPC.Peer peer5 = message4.from_id;
            TLRPC.Peer peer6 = message4.peer_id;
            TLRPC.TL_messageActionGiftTon tL_messageActionGiftTon = (TLRPC.TL_messageActionGiftTon) message4.action;
            TL_stars.StarsTransaction starsTransaction3 = new TL_stars.StarsTransaction();
            starsTransaction3.title = null;
            starsTransaction3.description = null;
            starsTransaction3.photo = null;
            TL_stars.TL_starsTransactionPeer tL_starsTransactionPeer3 = new TL_stars.TL_starsTransactionPeer();
            starsTransaction3.peer = tL_starsTransactionPeer3;
            tL_starsTransactionPeer3.peer = peer5;
            starsTransaction3.date = i4;
            TL_stars.TL_starsTonAmount tL_starsTonAmount = new TL_stars.TL_starsTonAmount();
            starsTransaction3.amount = tL_starsTonAmount;
            tL_starsTonAmount.amount = tL_messageActionGiftTon.cryptoAmount;
            starsTransaction3.id = tL_messageActionGiftTon.transaction_id;
            starsTransaction3.gift = true;
            starsTransaction3.sent_by = peer5;
            starsTransaction3.received_by = peer6;
            k9b.m1(context3, false, 0L, this.c, starsTransaction3, aybVar);
            return;
        }
        if (messageAction2 instanceof TLRPC.TL_messageActionStarGift) {
            if (((TLRPC.TL_messageActionStarGift) messageAction2).forceIn) {
                return;
            }
            t4b t4bVar = new t4b(ea2Var.getContext(), this.c, bb7.B0(bb7Var3.k), this.d, null);
            t4bVar.h2(bb7Var3, null);
            t4bVar.show();
            return;
        }
        if (messageAction2 instanceof TLRPC.TL_messageActionStarGiftUnique) {
            if (!((TLRPC.TL_messageActionStarGiftUnique) messageAction2).gift.burned) {
                t4b t4bVar2 = new t4b(ea2Var.getContext(), this.c, bb7.B0(bb7Var3.k), this.d, null);
                t4bVar2.h2(bb7Var3, null);
                t4bVar2.show();
                return;
            } else {
                e S = LaunchActivity.S();
                if (S != null) {
                    zu2.u(null, 2131743438, m41.b0(S), R.raw.fire_on, 36);
                    return;
                }
                return;
            }
        }
        if (messageAction2 instanceof TLRPC.TL_messageActionSetChatTheme) {
            TLRPC.ChatTheme chatTheme = ((TLRPC.TL_messageActionSetChatTheme) messageAction2).theme;
            if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                TL_stars.StarGift starGift = ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift;
                if (starGift instanceof TL_stars.TL_starGiftUnique) {
                    t4b t4bVar3 = new t4b(ea2Var.getContext(), this.c, 0L, this.d, null);
                    t4bVar3.i2(starGift.slug, (TL_stars.TL_starGiftUnique) starGift, null);
                    t4bVar3.show();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x011f A[EDGE_INSN: B:105:0x011f->B:101:0x011f BREAK  A[LOOP:1: B:75:0x00d4->B:103:0x011c], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:10:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00dc  */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v5, types: [org.telegram.tgnet.TLRPC$messages_StickerSet] */
    @Override // h61
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P(bb7 bb7Var, boolean z) {
        String str;
        int i;
        bb7 bb7Var2;
        bb7 bb7Var3;
        TLRPC.Document document;
        TLRPC.Document document2;
        String str2;
        int i2;
        TLRPC.Document document3;
        ImageReceiver imageReceiver = this.e;
        int i3 = 0;
        imageReceiver.q0(0);
        TLRPC.MessageAction messageAction = bb7Var.k.action;
        boolean z2 = messageAction instanceof TLRPC.TL_messageActionSetChatTheme;
        int i4 = this.c;
        if (z2) {
            TL_stars.StarGift starGift = ((TLRPC.TL_chatThemeUniqueGift) ((TLRPC.TL_messageActionSetChatTheme) messageAction).theme).gift;
            if (starGift != null) {
                document = l3c.e(starGift);
                N(starGift);
            } else {
                document = null;
            }
            i = i4;
            bb7Var3 = null;
        } else {
            if (!(messageAction instanceof TLRPC.TL_messageActionStarGift)) {
                if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                    TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                    if (tL_messageActionStarGiftUnique.refunded) {
                        TL_stars.StarGift starGift2 = tL_messageActionStarGiftUnique.gift;
                        if (starGift2 != null) {
                            document3 = starGift2.getDocument();
                            document = document3;
                        }
                        document = null;
                    }
                }
                if (messageAction instanceof TLRPC.TL_messageActionGiftTon) {
                    str = glc.h(i4).d0;
                    if (str == null) {
                        qy6.d0(i4).E();
                        return;
                    }
                } else {
                    str = glc.h(i4).c0;
                    if (str == null) {
                        qy6.d0(i4).B();
                        return;
                    }
                }
                TLRPC.TL_messages_stickerSet q0 = qy6.d0(i4).q0(str);
                ?? r5 = q0;
                if (q0 == null) {
                    r5 = qy6.d0(i4).o0(str);
                }
                if (r5 != 0) {
                    if (bb7Var.D != 30) {
                        String str3 = (String) k0.get(Integer.valueOf(bb7Var.k.action.months));
                        ArrayList<TLRPC.TL_stickerPack> arrayList = r5.packs;
                        int size = arrayList.size();
                        int i5 = 0;
                        document2 = null;
                        while (i5 < size) {
                            TLRPC.TL_stickerPack tL_stickerPack = arrayList.get(i5);
                            i5++;
                            TLRPC.TL_stickerPack tL_stickerPack2 = tL_stickerPack;
                            if (Objects.equals(tL_stickerPack2.emoticon, str3)) {
                                ArrayList<Long> arrayList2 = tL_stickerPack2.documents;
                                int size2 = arrayList2.size();
                                int i6 = i3;
                                while (i6 < size2) {
                                    Long l = arrayList2.get(i6);
                                    i6++;
                                    long longValue = l.longValue();
                                    ArrayList<TLRPC.Document> arrayList3 = r5.documents;
                                    int size3 = arrayList3.size();
                                    str2 = str;
                                    int i7 = 0;
                                    while (true) {
                                        if (i7 >= size3) {
                                            i = i4;
                                            break;
                                        }
                                        TLRPC.Document document4 = arrayList3.get(i7);
                                        i7++;
                                        int i8 = size3;
                                        TLRPC.Document document5 = document4;
                                        i = i4;
                                        ArrayList<TLRPC.Document> arrayList4 = arrayList3;
                                        if (document5.id == longValue) {
                                            document2 = document5;
                                            break;
                                        } else {
                                            i4 = i;
                                            size3 = i8;
                                            arrayList3 = arrayList4;
                                        }
                                    }
                                    if (document2 != null) {
                                        break;
                                    }
                                    str = str2;
                                    i4 = i;
                                }
                            }
                            str2 = str;
                            i = i4;
                            if (document2 != null) {
                                break;
                            }
                            str = str2;
                            i4 = i;
                            i3 = 0;
                        }
                    } else {
                        TLRPC.MessageAction messageAction2 = bb7Var.k.action;
                        String str4 = "3⃣";
                        if (messageAction2 instanceof TLRPC.TL_messageActionGiftTon) {
                            long j = messageAction2.cryptoAmount;
                            if (j > 10000000000L) {
                                if (j <= 50000000000L) {
                                    str4 = "1⃣";
                                }
                                i2 = 0;
                                while (true) {
                                    if (i2 < r5.packs.size()) {
                                        break;
                                    }
                                    TLRPC.TL_stickerPack tL_stickerPack3 = r5.packs.get(i2);
                                    if (TextUtils.equals(tL_stickerPack3.emoticon, str4) && !tL_stickerPack3.documents.isEmpty()) {
                                        long longValue2 = tL_stickerPack3.documents.get(0).longValue();
                                        for (int i9 = 0; i9 < r5.documents.size(); i9++) {
                                            document2 = r5.documents.get(i9);
                                            if (document2 != null && document2.id == longValue2) {
                                                break;
                                            }
                                        }
                                    } else {
                                        i2++;
                                    }
                                }
                                document2 = null;
                            }
                            str4 = "2⃣";
                            i2 = 0;
                            while (true) {
                                if (i2 < r5.packs.size()) {
                                }
                                i2++;
                            }
                            document2 = null;
                        } else {
                            long j2 = messageAction2 instanceof TLRPC.TL_messageActionGiftStars ? ((TLRPC.TL_messageActionGiftStars) messageAction2).stars : ((TLRPC.TL_messageActionPrizeStars) messageAction2).stars;
                            if (j2 > 1000) {
                                if (j2 >= 2500) {
                                    str4 = "4⃣";
                                }
                                i2 = 0;
                                while (true) {
                                    if (i2 < r5.packs.size()) {
                                    }
                                    i2++;
                                }
                                document2 = null;
                            }
                            str4 = "2⃣";
                            i2 = 0;
                            while (true) {
                                if (i2 < r5.packs.size()) {
                                }
                                i2++;
                            }
                            document2 = null;
                        }
                        bb7Var2 = r5;
                        str = str2;
                        document = (document2 == null || r5.documents.isEmpty()) ? document2 : r5.documents.get(0);
                        bb7Var3 = bb7Var2;
                    }
                    str2 = str;
                    i = i4;
                    bb7Var2 = r5;
                    str = str2;
                    document = (document2 == null || r5.documents.isEmpty()) ? document2 : r5.documents.get(0);
                    bb7Var3 = bb7Var2;
                } else {
                    i = i4;
                    bb7Var2 = r5;
                    bb7Var3 = null;
                    document = null;
                }
                this.i0 = bb7Var.n1;
                this.g0 = document;
                if (document != null) {
                    if (str != null) {
                        qy6.d0(i).e1(str, false, bb7Var2 == null);
                        return;
                    }
                    return;
                }
                imageReceiver.h1 = this.j ? null : this.j0;
                this.h0 = null;
                int i10 = 0;
                while (true) {
                    if (i10 >= document.video_thumbs.size()) {
                        break;
                    }
                    if ("f".equals(document.video_thumbs.get(i10).type)) {
                        this.h0 = document.video_thumbs.get(i10);
                        break;
                    }
                    i10++;
                }
                if (z || bb7Var.D != 18) {
                    O(bb7Var, document, bb7Var3);
                    return;
                } else {
                    imageReceiver.v0 = true;
                    return;
                }
            }
            TL_stars.StarGift starGift3 = ((TLRPC.TL_messageActionStarGift) messageAction).gift;
            if (starGift3 != null) {
                document3 = starGift3.sticker;
                document = document3;
            }
            document = null;
            bb7Var3 = bb7Var;
            i = i4;
        }
        str = null;
        bb7Var2 = null;
        this.i0 = bb7Var.n1;
        this.g0 = document;
        if (document != null) {
        }
    }

    public final boolean V() {
        bb7 bb7Var = this.i;
        if (bb7Var == null) {
            return false;
        }
        TLRPC.Message message = bb7Var.k;
        TLRPC.MessageAction messageAction = message.action;
        if (((messageAction instanceof TLRPC.TL_messageActionGiftCode) || (messageAction instanceof TLRPC.TL_messageActionGiftStars)) && (message.from_id instanceof TLRPC.TL_peerUser)) {
            return tlc.D(mj7.s1(this.c).X1(Long.valueOf(this.i.k.from_id.user_id)));
        }
        return false;
    }

    @Override // h61, q8
    public final boolean i() {
        int i;
        bb7 bb7Var = this.i;
        if (bb7Var == null || (i = bb7Var.D) == 18 || i == 25) {
            return false;
        }
        if (i != 30) {
            return true;
        }
        TLRPC.MessageAction messageAction = bb7Var.k.action;
        return ((messageAction instanceof TLRPC.TL_messageActionGiftStars) || (messageAction instanceof TLRPC.TL_messageActionStarGift) || (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) ? false : true;
    }

    @Override // h61
    public final void l(CharSequence charSequence) {
        String str;
        CharSequence charSequence2;
        String str2;
        String a0;
        TL_stars.StarGift starGift;
        String str3;
        CharSequence V2;
        String str4;
        String str5;
        SpannableStringBuilder spannableStringBuilder;
        String q;
        int i;
        int i2;
        char c;
        Object valueOf;
        TLRPC.Peer peer;
        SpannableStringBuilder spannableStringBuilder2;
        bb7 bb7Var = this.i;
        int i3 = bb7Var.D;
        ea2 ea2Var = this.a;
        int i4 = this.c;
        TextPaint textPaint = this.g;
        if (i3 == 25) {
            int M = this.n - bm.M(16.0f);
            float M2 = bm.M(14.0f);
            TextPaint textPaint2 = this.f;
            textPaint2.setTextSize(M2);
            textPaint.setTextSize(bm.M(13.0f));
            TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode = (TLRPC.TL_messageActionGiftCode) this.i.k.action;
            int i5 = tL_messageActionGiftCode.months;
            TLRPC.Chat M0 = mj7.s1(i4).M0(Long.valueOf(-si3.n(tL_messageActionGiftCode.boost_peer)));
            String str6 = M0 == null ? null : M0.title;
            boolean z = tL_messageActionGiftCode.via_giveaway;
            String M02 = tL_messageActionGiftCode.unclaimed ? ii6.M0(2131753163, null) : ii6.M0(2131753529, null);
            String G = i5 == 12 ? ii6.G(1, "BoldYears", new Object[0]) : ii6.G(i5, "BoldMonths", new Object[0]);
            if (!z) {
                spannableStringBuilder2 = new SpannableStringBuilder(bm.V2(str6 == null ? ii6.M0(2131753297, null) : ii6.a0(null, null, 2131753298, str6)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                e37.s(null, null, 2131753299, new Object[]{G}, spannableStringBuilder2);
            } else if (tL_messageActionGiftCode.unclaimed) {
                spannableStringBuilder2 = new SpannableStringBuilder(bm.V2(ii6.a0(null, null, 2131753153, str6)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                e37.s(null, null, 2131753162, new Object[]{G}, spannableStringBuilder2);
            } else {
                spannableStringBuilder2 = new SpannableStringBuilder(bm.V2(ii6.a0(null, null, 2131753294, str6)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                e37.s(null, null, 2131753295, new Object[]{G}, spannableStringBuilder2);
            }
            String M03 = ii6.M0(2131753296, null);
            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(M02);
            valueOf2.setSpan(new fic(bm.o()), 0, valueOf2.length(), 33);
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            this.y = new StaticLayout(valueOf2, textPaint2, M, alignment, 1.1f, 0.0f, false);
            this.B = null;
            this.A = null;
            g61 g61Var = this.H;
            if (g61Var != null) {
                bn.release(g61Var.i.a, g61Var.h);
            }
            g61 g61Var2 = new g61(this);
            this.H = g61Var2;
            g61Var2.a(M, textPaint, spannableStringBuilder2);
            SpannableStringBuilder valueOf3 = SpannableStringBuilder.valueOf(M03);
            valueOf3.setSpan(new fic(bm.o()), 0, valueOf3.length(), 33);
            this.D = false;
            this.E = 0;
            this.L = null;
            StaticLayout staticLayout = new StaticLayout(valueOf3, (TextPaint) ea2Var.U("paintChatActionText"), M, alignment, 1.0f, 0.0f, false);
            this.M = staticLayout;
            this.O = true;
            this.N = h61.H(staticLayout);
            return;
        }
        if (i3 != 30) {
            if (i3 == 31) {
                TL_stars.StarGift starGift2 = ((TLRPC.TL_chatThemeUniqueGift) ((TLRPC.TL_messageActionSetChatTheme) bb7Var.k.action).theme).gift;
                StringBuilder sb = new StringBuilder();
                sb.append(starGift2.title);
                sb.append(" #");
                String m = e37.m(starGift2.num, ',', sb);
                long a1 = bb7Var.a1();
                if (glc.h(i4).e() == a1) {
                    str2 = null;
                    a0 = ii6.a0(null, null, 2131749335, m);
                } else {
                    str2 = null;
                    a0 = ii6.a0(null, null, 2131749336, si3.r(i4, a1), m);
                }
                n(null, null, bm.V2(a0), false, ii6.M0(2131749337, str2), 11, null, this.n, true);
                return;
            }
            if (i3 == 18) {
                TLRPC.MessageAction messageAction = bb7Var.k.action;
                TLRPC.TL_textWithEntities tL_textWithEntities = messageAction instanceof TLRPC.TL_messageActionGiftPremium ? ((TLRPC.TL_messageActionGiftPremium) messageAction).message : messageAction instanceof TLRPC.TL_messageActionGiftCode ? ((TLRPC.TL_messageActionGiftCode) messageAction).message : null;
                if (tL_textWithEntities == null || TextUtils.isEmpty(tL_textWithEntities.text)) {
                    str = null;
                    charSequence2 = null;
                } else {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(tL_textWithEntities.text);
                    textPaint.setTextSize(bm.M(13.0f));
                    bb7.b(spannableStringBuilder3, tL_textWithEntities.entities, false, false, true, true, 0);
                    str = null;
                    charSequence2 = bb7.E5(ry3.m(spannableStringBuilder3, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
                }
                if (charSequence2 == null) {
                    charSequence2 = ii6.M0(2131754634, str);
                }
                CharSequence charSequence3 = charSequence2;
                bb7 bb7Var2 = this.i;
                CharSequence M04 = ii6.M0((bb7Var2 == null || !(bb7Var2.k.action instanceof TLRPC.TL_messageActionGiftCode) || V()) ? 2131754627 : 2131749416, null);
                TLRPC.MessageAction messageAction2 = bb7Var.k.action;
                int i6 = messageAction2.months;
                if (i6 >= 1) {
                    n(ii6.H(',', "ActionGiftPremiumTitle2", i6), null, charSequence3, true, M04, 11, null, this.n, false);
                    return;
                } else {
                    n(ii6.H(',', "ActionGiftPremiumTitle2Days", messageAction2.days), null, charSequence3, true, M04, 11, null, this.n, false);
                    return;
                }
            }
            return;
        }
        TLRPC.User X1 = mj7.s1(i4).X1(Long.valueOf(bb7.B0(bb7Var.k)));
        TLRPC.MessageAction messageAction3 = bb7Var.k.action;
        if (messageAction3 instanceof TLRPC.TL_messageActionGiftStars) {
            n(ii6.H(',', "ActionGiftStarsTitle", (int) ((TLRPC.TL_messageActionGiftStars) messageAction3).stars), null, bm.V2(bb7Var.Q3() ? ii6.a0(null, null, 2131754624, tlc.l(X1)) : ii6.M0(2131754623, null)), false, ii6.M0(2131754619, null), 11, null, this.n, true);
            return;
        }
        if ((messageAction3 instanceof TLRPC.TL_messageActionStarGiftUnique) && ((TLRPC.TL_messageActionStarGiftUnique) messageAction3).refunded) {
            long e = glc.h(i4).e();
            TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) bb7Var.k.action;
            if (bb7Var.Q3() != (!tL_messageActionStarGiftUnique.upgrade)) {
                e = bb7.B0(bb7Var.k);
            }
            TLRPC.User X12 = mj7.s1(i4).X1(Long.valueOf(e));
            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
            spannableStringBuilder4.append((CharSequence) ii6.M0(tL_messageActionStarGiftUnique.prepaid_upgrade ? 2131750379 : 2131750388, null)).append((CharSequence) " ");
            if (X12 != null && X12.photo != null) {
                spannableStringBuilder4.append((CharSequence) "a ");
                pd0 pd0Var = new pd0(18.0f, i4, ea2Var);
                pd0Var.e(X12);
                spannableStringBuilder4.setSpan(pd0Var, spannableStringBuilder4.length() - 2, spannableStringBuilder4.length() - 1, 33);
            }
            spannableStringBuilder4.append((CharSequence) tlc.l(X12));
            n(spannableStringBuilder4, null, ii6.M0(2131750380, null), false, ii6.M0(2131754619, null), 12, ii6.M0(2131749831, null), this.n, true);
            return;
        }
        if (!(messageAction3 instanceof TLRPC.TL_messageActionStarGift)) {
            if (messageAction3 instanceof TLRPC.TL_messageActionGiftTon) {
                n(ii6.M0(2131754617, null), null, bb7Var.v, false, ii6.M0(2131754619, null), 11, null, this.n, true);
                return;
            } else {
                n(ii6.M0(2131754546, null), null, bb7Var.v, false, ii6.M0(2131754619, null), 11, null, this.n, true);
                return;
            }
        }
        TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction3;
        long j = tL_messageActionStarGift.convert_stars;
        long e2 = glc.h(i4).e();
        TLRPC.Peer peer2 = tL_messageActionStarGift.peer;
        boolean z2 = peer2 != null && (!tL_messageActionStarGift.prepaid_upgrade || (peer2 instanceof TLRPC.TL_peerChannel));
        boolean z3 = bb7.B0(bb7Var.k) == e2 && !z2;
        long a12 = bb7Var.a1();
        if (!tL_messageActionStarGift.prepaid_upgrade && (peer = tL_messageActionStarGift.from_id) != null) {
            a12 = si3.n(peer);
        }
        SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
        boolean z4 = z2;
        TLObject b2 = mj7.s1(i4).b2(a12);
        long n = si3.n(tL_messageActionStarGift.to_id);
        boolean z5 = z3;
        TLObject b22 = mj7.s1(i4).b2(n);
        boolean z6 = tL_messageActionStarGift.can_upgrade && !tL_messageActionStarGift.converted && tL_messageActionStarGift.upgrade_stars > 0 && !tL_messageActionStarGift.upgraded;
        if (n != 0 && tL_messageActionStarGift.auction_acquired && b22 != null) {
            spannableStringBuilder5.append((CharSequence) ii6.M0(2131750385, null)).append((CharSequence) " ");
            if (!(b22 instanceof TLRPC.User) ? !(!(b22 instanceof TLRPC.Chat) || ((TLRPC.Chat) b22).photo == null) : ((TLRPC.User) b22).photo != null) {
                spannableStringBuilder5.append((CharSequence) "a ");
                pd0 pd0Var2 = new pd0(18.0f, i4, ea2Var);
                ad0 ad0Var = pd0Var2.c;
                ad0Var.o(b22);
                pd0Var2.b.U(b22, ad0Var, null);
                spannableStringBuilder5.setSpan(pd0Var2, spannableStringBuilder5.length() - 2, spannableStringBuilder5.length() - 1, 33);
            }
            spannableStringBuilder5.append((CharSequence) si3.t(b22));
        } else if (!z5) {
            spannableStringBuilder5.append((CharSequence) ii6.M0(tL_messageActionStarGift.prepaid_upgrade ? 2131750379 : 2131750388, null)).append((CharSequence) " ");
            if (!(b2 instanceof TLRPC.User) ? !(!(b2 instanceof TLRPC.Chat) || ((TLRPC.Chat) b2).photo == null) : ((TLRPC.User) b2).photo != null) {
                spannableStringBuilder5.append((CharSequence) "a ");
                pd0 pd0Var3 = new pd0(18.0f, i4, ea2Var);
                ad0 ad0Var2 = pd0Var3.c;
                ad0Var2.o(b2);
                pd0Var3.b.U(b2, ad0Var2, null);
                spannableStringBuilder5.setSpan(pd0Var3, spannableStringBuilder5.length() - 2, spannableStringBuilder5.length() - 1, 33);
            }
            spannableStringBuilder5.append((CharSequence) si3.t(b2));
        } else if (tL_messageActionStarGift.gift_num <= 0 || (starGift = tL_messageActionStarGift.gift) == null || (str3 = starGift.title) == null) {
            spannableStringBuilder5.append((CharSequence) ii6.M0(2131750390, null));
        } else {
            spannableStringBuilder5.append((CharSequence) str3).append((CharSequence) " #").append((CharSequence) ii6.E(tL_messageActionStarGift.gift_num, ','));
        }
        boolean z7 = ((bb7Var.Q3() && !z5) || !tL_messageActionStarGift.converted) && tL_messageActionStarGift.convert_stars > 0 && ((int) mj7.s1(i4).n4.E3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(i4).getCurrentTime() - bb7Var.k.date) > 0 && !tL_messageActionStarGift.refunded;
        if (tL_messageActionStarGift.refunded) {
            V2 = ii6.M0(2131750416, null);
        } else {
            TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_messageActionStarGift.message;
            if (tL_textWithEntities2 != null && !TextUtils.isEmpty(tL_textWithEntities2.text)) {
                SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder(tL_messageActionStarGift.message.text);
                textPaint.setTextSize(bm.M(13.0f));
                bb7.b(spannableStringBuilder6, tL_messageActionStarGift.message.entities, false, false, true, true, 0);
                V2 = bb7.E5(ry3.m(spannableStringBuilder6, textPaint.getFontMetricsInt(), false, null, 0), tL_messageActionStarGift.message.entities, textPaint.getFontMetricsInt(), false);
            } else if (tL_messageActionStarGift.auction_acquired) {
                V2 = ii6.a0(null, null, 2131750371, ii6.E(tL_messageActionStarGift.gift.stars + tL_messageActionStarGift.upgrade_stars, ','));
            } else if (z4) {
                V2 = tL_messageActionStarGift.converted ? ii6.H(',', "Gift2ActionConvertedInfo", (int) j) : (!z7 || j <= 0) ? bm.V2(ii6.M0(2131750409, null)) : bm.V2(ii6.H(',', "Gift2ActionInfoChannel", (int) j));
            } else if (z5) {
                V2 = (!tL_messageActionStarGift.converted || j <= 0) ? tL_messageActionStarGift.can_upgrade ? bm.V2(ii6.M0(2131750393, null)) : bm.V2(ii6.M0(2131750394, null)) : ii6.H(',', "Gift2ActionConvertedInfo", (int) j);
            } else if (z6) {
                V2 = bm.V2(bb7Var.Q3() ? ii6.a0(null, null, 2131750381, tlc.l(X1)) : ii6.M0(2131750382, null));
            } else {
                V2 = bb7Var.Q3() ? (!z7 || j <= 0) ? tL_messageActionStarGift.can_upgrade ? bm.V2(ii6.a0(null, null, 2131750402, tlc.l(X1))) : bm.V2(ii6.a0(null, null, 2131750403, tlc.l(X1))) : bm.V2(ii6.K("Gift2ActionOutInfo", (int) j, ',', tlc.l(X1))) : tL_messageActionStarGift.converted ? ii6.H(',', "Gift2ActionConvertedInfo", (int) j) : tL_messageActionStarGift.saved ? !z7 ? ii6.M0(2131750417, null) : ii6.M0(2131750396, null) : !z7 ? ii6.M0(2131750418, null) : bm.V2(ii6.H(',', "Gift2ActionInfo", (int) j));
            }
        }
        TL_stars.StarGift starGift3 = tL_messageActionStarGift.gift;
        if (starGift3 == null || !starGift3.limited) {
            str4 = null;
            str5 = null;
        } else {
            int i7 = starGift3.availability_total;
            if (i7 > 1500) {
                c = 0;
                valueOf = bm.p0(i7, 0);
            } else {
                c = 0;
                valueOf = Integer.valueOf(i7);
            }
            Object[] objArr = new Object[1];
            objArr[c] = valueOf;
            str4 = null;
            str5 = ii6.a0(null, null, 2131750084, objArr);
        }
        CharSequence M05 = ii6.M0(2131754619, str4);
        CharSequence charSequence4 = M05;
        charSequence4 = M05;
        if (!bb7Var.Q3() && z6) {
            SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder();
            spannableStringBuilder7.append("^  ");
            ip2 ip2Var = new ip2(R.drawable.gift_unpack, 0);
            ip2Var.I = 0.8f;
            ip2Var.J = 0.8f;
            spannableStringBuilder7.setSpan(ip2Var, 0, 1, 33);
            spannableStringBuilder7.append(ii6.M0(2131749822, null));
            charSequence4 = spannableStringBuilder7;
        }
        TL_stars.StarGift starGift4 = tL_messageActionStarGift.gift;
        if (starGift4 == null || starGift4.released_by == null || (q = si3.q(mj7.s1(i4).b2(si3.n(tL_messageActionStarGift.gift.released_by)))) == null) {
            spannableStringBuilder = null;
        } else {
            String a02 = ii6.a0(null, null, 2131750398, "@".concat(q));
            int i8 = t4b.y3;
            int indexOf = a02.indexOf("**");
            int indexOf2 = a02.indexOf("**", indexOf + 1);
            String replace = a02.replace("**", "");
            if (indexOf < 0 || indexOf2 < 0 || (i2 = indexOf2 - indexOf) <= 2) {
                indexOf = -1;
                i = 0;
            } else {
                i = i2 - 2;
            }
            spannableStringBuilder = new SpannableStringBuilder(replace);
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new eb2((byte) 1), indexOf, i + indexOf, 0);
            }
        }
        n(spannableStringBuilder5, spannableStringBuilder, V2, false, charSequence4, 11, str5, this.n, true);
    }

    @Override // h61
    public final int x() {
        bb7 bb7Var = this.i;
        if (bb7Var == null || bb7Var.D != 30) {
            return 0;
        }
        return bm.M(16.0f);
    }

    @Override // h61
    public final int z() {
        bb7 bb7Var = this.i;
        return (bb7Var == null || bb7Var.D != 30) ? 16 : 14;
    }
}
