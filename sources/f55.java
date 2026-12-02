// default package

import android.app.Activity;
import android.graphics.BitmapFactory;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f55 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ f55(in9 in9Var, Uri uri, boolean z, String str, int i, xk0 xk0Var) {
        this.a = (byte) 3;
        this.d = in9Var;
        this.e = uri;
        this.c = z;
        this.f = str;
        this.b = i;
        this.h = xk0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:497:0x07f9, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x025c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x03db A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x03c9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:229:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x035b A[Catch: Exception -> 0x035e, TRY_ENTER, TRY_LEAVE, TryCatch #5 {Exception -> 0x035e, blocks: (B:238:0x02e3, B:265:0x035b), top: B:231:0x02d5 }] */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0356 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x043f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:284:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:285:0x043a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x051f  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x055c  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x05d2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:397:0x060b  */
    /* JADX WARN: Removed duplicated region for block: B:399:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x019e  */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v55, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r3v56 */
    /* JADX WARN: Type inference failed for: r3v57 */
    /* JADX WARN: Type inference failed for: r3v58, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v60, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v81, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v83 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r4v6 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        int i;
        int i2;
        int i3;
        byte b;
        dq7 dq7Var;
        wp7 wp7Var;
        dq7 dq7Var2;
        dq7 dq7Var3;
        boolean z2;
        int i4;
        int i5;
        boolean z3;
        int i6;
        TLRPC.Photo photo;
        String str;
        ?? r4;
        FileOutputStream fileOutputStream;
        String extensionFromMimeType;
        final String str2;
        boolean z4;
        int i7;
        int i8;
        int ceil;
        final int i9;
        int i10;
        final int i11;
        final int i12;
        final int i13;
        Pair O0;
        final int intValue;
        boolean z5;
        int i14;
        TLRPC.InputMedia inputMedia;
        TLRPC.InputMedia inputMedia2;
        int i15;
        TLRPC.TL_inputSingleMedia tL_inputSingleMedia;
        TLRPC.InputMedia inputMedia3;
        int i16;
        int i17;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        yc2 yc2Var;
        String w2;
        byte b2 = this.a;
        int i18 = 4;
        int i19 = this.b;
        boolean z6 = this.c;
        WalletEngine2.ImportedWalletProof importedWalletProof = null;
        r13 = null;
        MediaMetadataRetriever mediaMetadataRetriever = null;
        InputStream inputStream = null;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        ?? r3 = true;
        switch (b2) {
            case 0:
                c cVar = (c) obj4;
                r55 r55Var = (r55) obj3;
                TL_wallet.proofChallenge proofchallenge = (TL_wallet.proofChallenge) obj2;
                ohc ohcVar = (ohc) obj;
                try {
                    try {
                        String str3 = proofchallenge.domain;
                        WalletEngine2.ImportedWalletProof createImportProof = z6 ? WalletEngine2.createImportProof(r55Var, str3, proofchallenge.payload, i19) : WalletEngine2.createOwnershipProof(r55Var, str3, proofchallenge.payload, i19);
                        r55Var.close();
                        importedWalletProof = createImportProof;
                        e = null;
                    } catch (Throwable th) {
                        r55Var.close();
                        throw th;
                    }
                } catch (Exception e) {
                    e = e;
                    c.n("createImportProof", e);
                    r55Var.close();
                }
                gl.d3(new tg4(cVar, importedWalletProof, e, ohcVar));
                return;
            case 1:
                hq7 hq7Var = (hq7) obj4;
                eq7 eq7Var = (eq7) obj3;
                String str4 = (String) obj2;
                TLObject tLObject = (TLObject) obj;
                if (hq7Var.h) {
                    return;
                }
                eq7Var.s = false;
                ArrayList arrayList = eq7Var.a;
                if (eq7Var.w) {
                    eq7Var.w = false;
                    hq7Var.R0(i19, true);
                    return;
                }
                if (i19 == 2 && !str4.equals(hq7Var.R)) {
                    if (TextUtils.isEmpty(hq7Var.R) || hq7Var.S != null) {
                        hq7.q1(eq7Var);
                        return;
                    } else {
                        hq7Var.R0(i19, true);
                        return;
                    }
                }
                boolean z7 = z6 || !eq7Var.t;
                eq7Var.t = true;
                eq7Var.x = false;
                if (z6 && ((tLObject instanceof TL_feed.ForYouFeed) || (tLObject instanceof TL_feed.TL_feedMessages))) {
                    arrayList.clear();
                    eq7Var.b.clear();
                    eq7Var.c.clear();
                    eq7Var.d.clear();
                    eq7Var.e.clear();
                    eq7Var.p = null;
                    eq7Var.r = Utilities.b.nextInt(3);
                    eq7Var.F = null;
                    eq7Var.u = false;
                    eq7Var.I.clear();
                    jq7 f0 = hq7Var.f0(i19);
                    if (f0 != null) {
                        f0.d.clear();
                    }
                }
                if (tLObject instanceof TL_feed.ForYouFeed) {
                    TL_feed.ForYouFeed forYouFeed = (TL_feed.ForYouFeed) tLObject;
                    Long valueOf = (forYouFeed.flags & 1) != 0 ? Long.valueOf(forYouFeed.recommendation_id) : null;
                    hq7Var.k0(forYouFeed.users, forYouFeed.chats);
                    int size = forYouFeed.items.size();
                    ArrayList<TL_feed.FeedItem> arrayList2 = forYouFeed.items;
                    int size2 = arrayList2.size();
                    int i20 = 0;
                    int i21 = 0;
                    int i22 = 0;
                    while (i22 < size2) {
                        TL_feed.FeedItem feedItem = arrayList2.get(i22);
                        i22++;
                        TL_feed.FeedItem feedItem2 = feedItem;
                        if (feedItem2 instanceof TL_feed.TL_feedItemMessage) {
                            TL_feed.TL_feedItemMessage tL_feedItemMessage = (TL_feed.TL_feedItemMessage) feedItem2;
                            z2 = z7;
                            i20++;
                            hq7.i0(eq7Var, Collections.singletonList(tL_feedItemMessage.message), new cc4(valueOf, i20, "preview"));
                            if (hq7Var.g0(eq7Var, tL_feedItemMessage.message, -1)) {
                                i21++;
                            }
                        } else {
                            z2 = z7;
                            if (feedItem2 instanceof TL_feed.TL_feedItemMessageGroup) {
                                ArrayList<TLRPC.Message> arrayList3 = ((TL_feed.TL_feedItemMessageGroup) feedItem2).messages;
                                if (arrayList3 != null) {
                                    i20++;
                                    hq7.i0(eq7Var, arrayList3, new cc4(valueOf, i20, "preview"));
                                }
                                TLRPC.Message X0 = hq7.X0(arrayList3);
                                if (hq7Var.g0(eq7Var, X0, -1)) {
                                    i21++;
                                }
                                if (arrayList3 != null) {
                                    int size3 = arrayList3.size();
                                    int i23 = 0;
                                    while (i23 < size3) {
                                        TLRPC.Message message = arrayList3.get(i23);
                                        i23++;
                                        ArrayList<TLRPC.Message> arrayList4 = arrayList3;
                                        TLRPC.Message message2 = message;
                                        int i24 = size;
                                        if (message2 != X0) {
                                            hq7Var.g0(eq7Var, message2, -1);
                                        }
                                        size = i24;
                                        arrayList3 = arrayList4;
                                    }
                                }
                            } else {
                                i4 = size;
                                if ((feedItem2 instanceof TL_feed.TL_feedItemInterestCategories) && i19 == 0 && !hq7Var.s) {
                                    int size4 = arrayList.size();
                                    int i25 = 0;
                                    while (true) {
                                        if (i25 < size4) {
                                            Object obj5 = arrayList.get(i25);
                                            i25++;
                                            if (obj5 instanceof TL_feed.TL_feedItemInterestCategories) {
                                                break;
                                            }
                                        } else {
                                            arrayList.add(feedItem2);
                                        }
                                    }
                                }
                                z7 = z2;
                                size = i4;
                            }
                        }
                        i4 = size;
                        z7 = z2;
                        size = i4;
                    }
                    z = z7;
                    i2 = i21;
                    i = size;
                } else {
                    z = z7;
                    if (tLObject instanceof TL_feed.TL_feedMessages) {
                        TL_feed.TL_feedMessages tL_feedMessages = (TL_feed.TL_feedMessages) tLObject;
                        hq7Var.k0(tL_feedMessages.users, tL_feedMessages.chats);
                        TL_feed.FeedPosition feedPosition = tL_feedMessages.read_max_position;
                        if (feedPosition != null && hq7.H0(feedPosition, eq7Var.G)) {
                            eq7Var.G = tL_feedMessages.read_max_position;
                        }
                        i = tL_feedMessages.messages.size();
                        ArrayList<TLRPC.Message> arrayList5 = tL_feedMessages.messages;
                        int size5 = arrayList5.size();
                        i2 = 0;
                        int i26 = 0;
                        while (i26 < size5) {
                            TLRPC.Message message3 = arrayList5.get(i26);
                            i26++;
                            if (hq7Var.g0(eq7Var, message3, -1)) {
                                i2++;
                            }
                        }
                        TL_feed.FeedPosition feedPosition2 = tL_feedMessages.min_position;
                        if (feedPosition2 != null) {
                            eq7Var.F = feedPosition2;
                        } else if (!tL_feedMessages.messages.isEmpty()) {
                            TLRPC.Message message4 = (TLRPC.Message) m00.g(1, tL_feedMessages.messages);
                            TL_feed.FeedPosition feedPosition3 = new TL_feed.FeedPosition();
                            eq7Var.F = feedPosition3;
                            feedPosition3.date = message4.date;
                            feedPosition3.peer = message4.peer_id;
                            feedPosition3.id = message4.id;
                        }
                    } else {
                        if (!(tLObject instanceof TL_feed.TL_feedMessagesNotModified)) {
                            eq7Var.v = true;
                        }
                        i = 0;
                        i2 = 0;
                    }
                }
                if (!eq7Var.v) {
                    if (i19 != 2) {
                        if (i19 != 0) {
                            break;
                        }
                        eq7Var.u = r0;
                        if (i19 != 0 || i19 == 1) {
                            hq7Var.g1(i19);
                        }
                    }
                    boolean z8 = true;
                    eq7Var.u = z8;
                    if (i19 != 0) {
                    }
                    hq7Var.g1(i19);
                }
                boolean z9 = z & ((eq7Var.v || eq7Var.g == null) ? false : true);
                if (z9) {
                    i3 = 0;
                    eq7Var.g.g3.O(false);
                } else {
                    i3 = 0;
                    hq7.q1(eq7Var);
                }
                if (z6 && !eq7Var.v && (dq7Var3 = eq7Var.g) != null) {
                    dq7Var3.z0(i3);
                }
                if (z9 && (dq7Var2 = eq7Var.g) != null) {
                    dq7Var2.getViewTreeObserver().addOnPreDrawListener(new fb(dq7Var2, (byte) 7));
                    dq7Var2.invalidate();
                }
                if (!z6 || (wp7Var = eq7Var.i) == null) {
                    b = 0;
                } else {
                    b = 0;
                    wp7Var.setRefreshing(false);
                }
                if (i19 == 1 && (dq7Var = eq7Var.g) != null) {
                    dq7Var.post(new op7(hq7Var, eq7Var, b));
                }
                if (i19 == 0 || i19 == 1) {
                    hq7Var.t1(i19, true);
                }
                if (z6) {
                    hq7Var.l0(i19);
                }
                dq7 dq7Var4 = eq7Var.g;
                if (dq7Var4 != null) {
                    dq7Var4.post(new lp7(hq7Var, i19, (byte) 1));
                    return;
                }
                return;
            case 2:
                ud8 ud8Var = (ud8) obj4;
                String str5 = (String) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                HashMap hashMap = ud8Var.h;
                ArrayList arrayList6 = ud8Var.f;
                ArrayList arrayList7 = ud8Var.n;
                int size6 = arrayList7.size();
                int i27 = 0;
                while (true) {
                    if (i27 < size6) {
                        if (((String) arrayList7.get(i27)).equalsIgnoreCase(str5)) {
                            arrayList7.remove(i27);
                        } else {
                            i27++;
                        }
                    }
                }
                arrayList7.add(0, str5);
                while (arrayList7.size() > 20) {
                    nf4.w(1, arrayList7);
                }
                ud8Var.h0();
                if (i19 != ud8Var.E) {
                    return;
                }
                int size7 = arrayList6.size();
                if (tLObject2 != null) {
                    TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject2;
                    ud8Var.x = messages_botresults.next_offset;
                    int i28 = 0;
                    i5 = 0;
                    for (int size8 = messages_botresults.results.size(); i28 < size8; size8 = i6) {
                        TLRPC.BotInlineResult botInlineResult = messages_botresults.results.get(i28);
                        if (z6 ? "gif".equals(botInlineResult.type) : "photo".equals(botInlineResult.type)) {
                            if (!hashMap.containsKey(botInlineResult.id)) {
                                vr6 vr6Var = new vr6();
                                if (!z6) {
                                    i6 = size8;
                                    TLRPC.Photo photo2 = botInlineResult.photo;
                                    if (photo2 != null) {
                                        TLRPC.PhotoSize x = ud4.x(photo2.sizes, gl.Z0(false), false, null, false);
                                        TLRPC.PhotoSize x2 = ud4.x(botInlineResult.photo.sizes, or7.q5, false, null, false);
                                        if (x != null) {
                                            vr6Var.E = x.w;
                                            vr6Var.F = x.h;
                                            vr6Var.L = x;
                                            vr6Var.K = botInlineResult.photo;
                                            vr6Var.G = x.size;
                                            vr6Var.M = x2;
                                            vr6Var.B = botInlineResult.id;
                                            vr6Var.H = z6;
                                            vr6Var.N = botInlineResult;
                                            HashMap hashMap2 = new HashMap();
                                            vr6Var.O = hashMap2;
                                            hashMap2.put("id", botInlineResult.id);
                                            vr6Var.O.put("query_id", String.valueOf(messages_botresults.query_id));
                                            vr6Var.O.put("bot_name", rgc.p(user));
                                            arrayList6.add(vr6Var);
                                            hashMap.put(vr6Var.B, vr6Var);
                                            i5++;
                                        }
                                    }
                                    if (botInlineResult.content == null) {
                                    }
                                } else if (botInlineResult.document != null) {
                                    for (int i29 = 0; i29 < botInlineResult.document.attributes.size(); i29++) {
                                        TLRPC.DocumentAttribute documentAttribute = botInlineResult.document.attributes.get(i29);
                                        if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                                            vr6Var.E = documentAttribute.w;
                                            vr6Var.F = documentAttribute.h;
                                            vr6Var.J = botInlineResult.document;
                                            vr6Var.G = 0;
                                            photo = botInlineResult.photo;
                                            if (photo == null) {
                                                i6 = size8;
                                                TLRPC.PhotoSize x3 = ud4.x(photo.sizes, ud8Var.S, true, null, false);
                                                if (x3 != null) {
                                                    botInlineResult.document.thumbs.add(x3);
                                                    botInlineResult.document.flags |= 1;
                                                }
                                            } else {
                                                i6 = size8;
                                            }
                                            vr6Var.B = botInlineResult.id;
                                            vr6Var.H = z6;
                                            vr6Var.N = botInlineResult;
                                            HashMap hashMap22 = new HashMap();
                                            vr6Var.O = hashMap22;
                                            hashMap22.put("id", botInlineResult.id);
                                            vr6Var.O.put("query_id", String.valueOf(messages_botresults.query_id));
                                            vr6Var.O.put("bot_name", rgc.p(user));
                                            arrayList6.add(vr6Var);
                                            hashMap.put(vr6Var.B, vr6Var);
                                            i5++;
                                        }
                                    }
                                    vr6Var.J = botInlineResult.document;
                                    vr6Var.G = 0;
                                    photo = botInlineResult.photo;
                                    if (photo == null) {
                                    }
                                    vr6Var.B = botInlineResult.id;
                                    vr6Var.H = z6;
                                    vr6Var.N = botInlineResult;
                                    HashMap hashMap222 = new HashMap();
                                    vr6Var.O = hashMap222;
                                    hashMap222.put("id", botInlineResult.id);
                                    vr6Var.O.put("query_id", String.valueOf(messages_botresults.query_id));
                                    vr6Var.O.put("bot_name", rgc.p(user));
                                    arrayList6.add(vr6Var);
                                    hashMap.put(vr6Var.B, vr6Var);
                                    i5++;
                                } else {
                                    i6 = size8;
                                    if (botInlineResult.content == null) {
                                        int i30 = 0;
                                        while (true) {
                                            if (i30 < botInlineResult.content.attributes.size()) {
                                                TLRPC.DocumentAttribute documentAttribute2 = botInlineResult.content.attributes.get(i30);
                                                if (documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize) {
                                                    vr6Var.E = documentAttribute2.w;
                                                    vr6Var.F = documentAttribute2.h;
                                                } else {
                                                    i30++;
                                                }
                                            }
                                        }
                                        TLRPC.WebDocument webDocument = botInlineResult.thumb;
                                        if (webDocument != null) {
                                            vr6Var.D = webDocument.url;
                                        } else {
                                            vr6Var.D = null;
                                        }
                                        TLRPC.WebDocument webDocument2 = botInlineResult.content;
                                        vr6Var.C = webDocument2.url;
                                        vr6Var.G = z6 ? 0 : webDocument2.size;
                                        vr6Var.B = botInlineResult.id;
                                        vr6Var.H = z6;
                                        vr6Var.N = botInlineResult;
                                        HashMap hashMap2222 = new HashMap();
                                        vr6Var.O = hashMap2222;
                                        hashMap2222.put("id", botInlineResult.id);
                                        vr6Var.O.put("query_id", String.valueOf(messages_botresults.query_id));
                                        vr6Var.O.put("bot_name", rgc.p(user));
                                        arrayList6.add(vr6Var);
                                        hashMap.put(vr6Var.B, vr6Var);
                                        i5++;
                                    }
                                }
                                i28++;
                            }
                        }
                        i6 = size8;
                        i28++;
                    }
                    ud8Var.s = size7 == arrayList6.size() || ud8Var.x == null;
                } else {
                    i5 = 0;
                }
                ud8Var.r = false;
                if (i5 != 0) {
                    ud8Var.M.p(size7, i5);
                } else if (ud8Var.s) {
                    z3 = true;
                    ud8Var.M.s(arrayList6.size() - 1);
                    if (arrayList6.size() > 0) {
                        ud8Var.O.e(false, z3);
                        return;
                    }
                    return;
                }
                z3 = true;
                if (arrayList6.size() > 0) {
                }
                break;
            case 3:
                final in9 in9Var = (in9) obj4;
                Uri uri = (Uri) obj3;
                String str6 = (String) obj2;
                final xk0 xk0Var = (xk0) obj;
                try {
                    str = gl.T0(uri);
                } catch (Exception e2) {
                    zd4.g(e2, true);
                    str = null;
                }
                final boolean z10 = this.c;
                final int i31 = this.b;
                if (str == null || !pp1.t(str)) {
                    ?? context = in9Var.getContext();
                    try {
                        try {
                            if (context != 0) {
                                try {
                                    context = context.getContentResolver().openInputStream(uri);
                                } catch (Exception e3) {
                                    e = e3;
                                    context = 0;
                                    fileOutputStream = null;
                                } catch (Throwable th2) {
                                    th = th2;
                                    r4 = 0;
                                    if (inputStream != null) {
                                    }
                                    if (r4 != 0) {
                                    }
                                }
                                if (context != 0) {
                                    if (str6 != null) {
                                        try {
                                            extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(str6);
                                        } catch (Exception e4) {
                                            e = e4;
                                            fileOutputStream = null;
                                            zd4.g(e, true);
                                            if (context != 0) {
                                            }
                                            if (fileOutputStream != null) {
                                            }
                                            str = null;
                                            str2 = str;
                                            if (str2 == null) {
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            obj4 = null;
                                            inputStream = context;
                                            r4 = obj4;
                                            if (inputStream != null) {
                                                try {
                                                    inputStream.close();
                                                } catch (Exception unused) {
                                                }
                                            }
                                            if (r4 != 0) {
                                                throw th;
                                            }
                                            try {
                                                r4.close();
                                                throw th;
                                            } catch (Exception unused2) {
                                                throw th;
                                            }
                                        }
                                    } else {
                                        extensionFromMimeType = null;
                                    }
                                    if (TextUtils.isEmpty(extensionFromMimeType)) {
                                        extensionFromMimeType = z10 ? "mp4" : "jpg";
                                    }
                                    File file = new File(ud4.A(4), "rich_external_" + (-i31) + "_" + wja.p() + "." + extensionFromMimeType);
                                    fileOutputStream = new FileOutputStream(file);
                                    try {
                                        gl.D(context, fileOutputStream);
                                        str = file.getAbsolutePath();
                                        try {
                                            context.close();
                                        } catch (Exception unused3) {
                                        }
                                        try {
                                            fileOutputStream.close();
                                        } catch (Exception unused4) {
                                        }
                                    } catch (Exception e5) {
                                        e = e5;
                                        zd4.g(e, true);
                                        if (context != 0) {
                                            try {
                                                context.close();
                                            } catch (Exception unused5) {
                                            }
                                        }
                                        if (fileOutputStream != null) {
                                            fileOutputStream.close();
                                        }
                                        str = null;
                                        str2 = str;
                                        if (str2 == null) {
                                            return;
                                        } else {
                                            return;
                                        }
                                    }
                                } else if (context != 0) {
                                    context.close();
                                }
                            }
                        } catch (Exception unused6) {
                        }
                        str = null;
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
                str2 = str;
                if (str2 == null || !pp1.t(str2)) {
                    return;
                }
                if (z10) {
                    try {
                        try {
                            MediaMetadataRetriever mediaMetadataRetriever2 = new MediaMetadataRetriever();
                            try {
                                try {
                                    mediaMetadataRetriever2.setDataSource(str2);
                                    String extractMetadata = mediaMetadataRetriever2.extractMetadata(18);
                                    String extractMetadata2 = mediaMetadataRetriever2.extractMetadata(19);
                                    String extractMetadata3 = mediaMetadataRetriever2.extractMetadata(9);
                                    i8 = extractMetadata != null ? Integer.parseInt(extractMetadata) : 0;
                                    if (extractMetadata2 != null) {
                                        try {
                                            i7 = Integer.parseInt(extractMetadata2);
                                        } catch (Exception e6) {
                                            e = e6;
                                            mediaMetadataRetriever = mediaMetadataRetriever2;
                                            z4 = true;
                                            i7 = 0;
                                            zd4.g(e, z4);
                                            if (mediaMetadataRetriever != null) {
                                            }
                                            i9 = 0;
                                            if (!z10) {
                                            }
                                            intValue = 0;
                                            gl.d3(new Runnable() { // from class: im9
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    boolean z11 = z10;
                                                    rr6 rr6Var = new rr6(i31, str2, z11 ? i9 : 0, z11, i13, i12);
                                                    rr6Var.J = i11;
                                                    rr6Var.K = intValue;
                                                    in9 in9Var2 = in9.this;
                                                    xk0 xk0Var2 = xk0Var;
                                                    if (xk0Var2 == null || !in9.F3(xk0Var2.b)) {
                                                        in9Var2.g2(rr6Var);
                                                    } else {
                                                        in9Var2.V1(xk0Var2, rr6Var);
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                    } else {
                                        i7 = 0;
                                    }
                                    if (extractMetadata3 != null) {
                                        try {
                                            ceil = (int) Math.ceil(Long.parseLong(extractMetadata3) / 1000.0d);
                                        } catch (Exception e7) {
                                            e = e7;
                                            mediaMetadataRetriever = mediaMetadataRetriever2;
                                            z4 = true;
                                            zd4.g(e, z4);
                                            if (mediaMetadataRetriever != null) {
                                                try {
                                                    mediaMetadataRetriever.release();
                                                } catch (Exception unused7) {
                                                }
                                            }
                                            i9 = 0;
                                            if (!z10) {
                                            }
                                            intValue = 0;
                                            gl.d3(new Runnable() { // from class: im9
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    boolean z11 = z10;
                                                    rr6 rr6Var = new rr6(i31, str2, z11 ? i9 : 0, z11, i13, i12);
                                                    rr6Var.J = i11;
                                                    rr6Var.K = intValue;
                                                    in9 in9Var2 = in9.this;
                                                    xk0 xk0Var2 = xk0Var;
                                                    if (xk0Var2 == null || !in9.F3(xk0Var2.b)) {
                                                        in9Var2.g2(rr6Var);
                                                    } else {
                                                        in9Var2.V1(xk0Var2, rr6Var);
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                    } else {
                                        ceil = 0;
                                    }
                                    try {
                                        mediaMetadataRetriever2.release();
                                    } catch (Exception unused8) {
                                    }
                                    i9 = ceil;
                                } catch (Throwable th5) {
                                    th = th5;
                                    mediaMetadataRetriever = mediaMetadataRetriever2;
                                    if (mediaMetadataRetriever != null) {
                                        try {
                                            mediaMetadataRetriever.release();
                                        } catch (Exception unused9) {
                                        }
                                    }
                                    throw th;
                                }
                            } catch (Exception e8) {
                                e = e8;
                                mediaMetadataRetriever = mediaMetadataRetriever2;
                                z4 = true;
                                i7 = 0;
                                i8 = 0;
                                zd4.g(e, z4);
                                if (mediaMetadataRetriever != null) {
                                }
                                i9 = 0;
                                if (!z10) {
                                }
                                intValue = 0;
                                gl.d3(new Runnable() { // from class: im9
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        boolean z11 = z10;
                                        rr6 rr6Var = new rr6(i31, str2, z11 ? i9 : 0, z11, i13, i12);
                                        rr6Var.J = i11;
                                        rr6Var.K = intValue;
                                        in9 in9Var2 = in9.this;
                                        xk0 xk0Var2 = xk0Var;
                                        if (xk0Var2 == null || !in9.F3(xk0Var2.b)) {
                                            in9Var2.g2(rr6Var);
                                        } else {
                                            in9Var2.V1(xk0Var2, rr6Var);
                                        }
                                    }
                                });
                                return;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                        }
                    } catch (Exception e9) {
                        e = e9;
                    }
                    if (!z10) {
                        try {
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inJustDecodeBounds = true;
                            BitmapFactory.decodeFile(str2, options);
                            i8 = options.outWidth;
                            i7 = options.outHeight;
                        } catch (Exception e10) {
                            zd4.g(e10, true);
                        }
                        try {
                            O0 = gl.O0(str2);
                            i10 = ((Integer) O0.first).intValue();
                        } catch (Exception e11) {
                            e = e11;
                            i10 = 0;
                        }
                        try {
                            intValue = ((Integer) O0.second).intValue();
                            i11 = i10;
                            i12 = i7;
                            i13 = i8;
                        } catch (Exception e12) {
                            e = e12;
                            zd4.g(e, true);
                            i11 = i10;
                            i12 = i7;
                            i13 = i8;
                            intValue = 0;
                            gl.d3(new Runnable() { // from class: im9
                                @Override // java.lang.Runnable
                                public final void run() {
                                    boolean z11 = z10;
                                    rr6 rr6Var = new rr6(i31, str2, z11 ? i9 : 0, z11, i13, i12);
                                    rr6Var.J = i11;
                                    rr6Var.K = intValue;
                                    in9 in9Var2 = in9.this;
                                    xk0 xk0Var2 = xk0Var;
                                    if (xk0Var2 == null || !in9.F3(xk0Var2.b)) {
                                        in9Var2.g2(rr6Var);
                                    } else {
                                        in9Var2.V1(xk0Var2, rr6Var);
                                    }
                                }
                            });
                            return;
                        }
                        gl.d3(new Runnable() { // from class: im9
                            @Override // java.lang.Runnable
                            public final void run() {
                                boolean z11 = z10;
                                rr6 rr6Var = new rr6(i31, str2, z11 ? i9 : 0, z11, i13, i12);
                                rr6Var.J = i11;
                                rr6Var.K = intValue;
                                in9 in9Var2 = in9.this;
                                xk0 xk0Var2 = xk0Var;
                                if (xk0Var2 == null || !in9.F3(xk0Var2.b)) {
                                    in9Var2.g2(rr6Var);
                                } else {
                                    in9Var2.V1(xk0Var2, rr6Var);
                                }
                            }
                        });
                        return;
                    }
                    i12 = i7;
                    i13 = i8;
                    i11 = 0;
                    intValue = 0;
                    gl.d3(new Runnable() { // from class: im9
                        @Override // java.lang.Runnable
                        public final void run() {
                            boolean z11 = z10;
                            rr6 rr6Var = new rr6(i31, str2, z11 ? i9 : 0, z11, i13, i12);
                            rr6Var.J = i11;
                            rr6Var.K = intValue;
                            in9 in9Var2 = in9.this;
                            xk0 xk0Var2 = xk0Var;
                            if (xk0Var2 == null || !in9.F3(xk0Var2.b)) {
                                in9Var2.g2(rr6Var);
                            } else {
                                in9Var2.V1(xk0Var2, rr6Var);
                            }
                        }
                    });
                    return;
                }
                i7 = 0;
                i8 = 0;
                i9 = 0;
                if (!z10) {
                }
                intValue = 0;
                gl.d3(new Runnable() { // from class: im9
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z11 = z10;
                        rr6 rr6Var = new rr6(i31, str2, z11 ? i9 : 0, z11, i13, i12);
                        rr6Var.J = i11;
                        rr6Var.K = intValue;
                        in9 in9Var2 = in9.this;
                        xk0 xk0Var2 = xk0Var;
                        if (xk0Var2 == null || !in9.F3(xk0Var2.b)) {
                            in9Var2.g2(rr6Var);
                        } else {
                            in9Var2.V1(xk0Var2, rr6Var);
                        }
                    }
                });
                return;
            case 4:
                oca ocaVar = (oca) obj4;
                TLObject tLObject3 = (TLObject) obj3;
                aca acaVar = (aca) obj2;
                ArrayList arrayList8 = (ArrayList) obj;
                if (tLObject3 instanceof TLRPC.TL_messages_sendMultiMedia) {
                    TLRPC.TL_messages_sendMultiMedia tL_messages_sendMultiMedia = (TLRPC.TL_messages_sendMultiMedia) tLObject3;
                    int size9 = tL_messages_sendMultiMedia.multi_media.size();
                    z5 = false;
                    while (i15 < size9) {
                        if (i19 >= 0) {
                            i15 = i19 != i15 ? i15 + 1 : 0;
                            ocaVar.h0(((z77) arrayList8.get(i15)).e1(), z6);
                            tL_inputSingleMedia = tL_messages_sendMultiMedia.multi_media.get(i15);
                            inputMedia3 = tL_inputSingleMedia.media;
                            if (!(inputMedia3 instanceof TLRPC.TL_inputMediaPhoto)) {
                                tL_inputSingleMedia.media = (TLRPC.InputMedia) acaVar.A.get(i15);
                            } else if (inputMedia3 instanceof TLRPC.TL_inputMediaDocument) {
                                tL_inputSingleMedia.media = (TLRPC.InputMedia) acaVar.A.get(i15);
                            }
                            acaVar.o = (vjc) acaVar.w.get(i15);
                            acaVar.l = (String) acaVar.v.get(i15);
                            TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) acaVar.u.get(i15);
                            acaVar.g = photoSize;
                            acaVar.p = true;
                            if (tL_inputSingleMedia.media.file != null || photoSize != null) {
                                z5 = true;
                            }
                            ocaVar.L(acaVar, i15);
                        } else {
                            if (acaVar.y.get(i15) == null) {
                            }
                            ocaVar.h0(((z77) arrayList8.get(i15)).e1(), z6);
                            tL_inputSingleMedia = tL_messages_sendMultiMedia.multi_media.get(i15);
                            inputMedia3 = tL_inputSingleMedia.media;
                            if (!(inputMedia3 instanceof TLRPC.TL_inputMediaPhoto)) {
                            }
                            acaVar.o = (vjc) acaVar.w.get(i15);
                            acaVar.l = (String) acaVar.v.get(i15);
                            TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) acaVar.u.get(i15);
                            acaVar.g = photoSize2;
                            acaVar.p = true;
                            if (tL_inputSingleMedia.media.file != null) {
                            }
                            z5 = true;
                            ocaVar.L(acaVar, i15);
                        }
                    }
                } else if (tLObject3 instanceof TLRPC.TL_messages_sendMedia) {
                    TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia = (TLRPC.TL_inputMediaPaidMedia) ((TLRPC.TL_messages_sendMedia) tLObject3).media;
                    int size10 = tL_inputMediaPaidMedia.extended_media.size();
                    boolean z11 = false;
                    while (i14 < size10) {
                        if (i19 >= 0) {
                            i14 = i19 != i14 ? i14 + 1 : 0;
                            ocaVar.h0(((z77) arrayList8.get(i14)).e1(), z6);
                            inputMedia = tL_inputMediaPaidMedia.extended_media.get(i14);
                            if (inputMedia instanceof TLRPC.TL_inputMediaPhoto) {
                                if (inputMedia instanceof TLRPC.TL_inputMediaDocument) {
                                    ArrayList<TLRPC.InputMedia> arrayList9 = tL_inputMediaPaidMedia.extended_media;
                                    inputMedia2 = (TLRPC.InputMedia) acaVar.A.get(i14);
                                    arrayList9.set(i14, inputMedia2);
                                }
                                acaVar.o = (vjc) acaVar.w.get(i14);
                                acaVar.l = (String) acaVar.v.get(i14);
                                TLRPC.PhotoSize photoSize3 = (TLRPC.PhotoSize) acaVar.u.get(i14);
                                acaVar.g = photoSize3;
                                acaVar.p = true;
                                if (inputMedia.file != null || photoSize3 != null) {
                                    z11 = true;
                                }
                                ocaVar.L(acaVar, i14);
                            } else {
                                ArrayList<TLRPC.InputMedia> arrayList10 = tL_inputMediaPaidMedia.extended_media;
                                inputMedia2 = (TLRPC.InputMedia) acaVar.A.get(i14);
                                arrayList10.set(i14, inputMedia2);
                            }
                            inputMedia = inputMedia2;
                            acaVar.o = (vjc) acaVar.w.get(i14);
                            acaVar.l = (String) acaVar.v.get(i14);
                            TLRPC.PhotoSize photoSize32 = (TLRPC.PhotoSize) acaVar.u.get(i14);
                            acaVar.g = photoSize32;
                            acaVar.p = true;
                            if (inputMedia.file != null) {
                            }
                            z11 = true;
                            ocaVar.L(acaVar, i14);
                        } else {
                            if (acaVar.y.get(i14) == null) {
                            }
                            ocaVar.h0(((z77) arrayList8.get(i14)).e1(), z6);
                            inputMedia = tL_inputMediaPaidMedia.extended_media.get(i14);
                            if (inputMedia instanceof TLRPC.TL_inputMediaPhoto) {
                            }
                            inputMedia = inputMedia2;
                            acaVar.o = (vjc) acaVar.w.get(i14);
                            acaVar.l = (String) acaVar.v.get(i14);
                            TLRPC.PhotoSize photoSize322 = (TLRPC.PhotoSize) acaVar.u.get(i14);
                            acaVar.g = photoSize322;
                            acaVar.p = true;
                            if (inputMedia.file != null) {
                            }
                            z11 = true;
                            ocaVar.L(acaVar, i14);
                        }
                    }
                    z5 = z11;
                } else {
                    z5 = false;
                }
                if (z5) {
                    return;
                }
                for (int i32 = 0; i32 < arrayList8.size(); i32++) {
                    TLRPC.Message message5 = ((z77) arrayList8.get(i32)).k;
                    ocaVar.getMessagesStorage().N0(z6 ? 1 : 0, message5);
                    message5.send_state = 2;
                    message5.errorAllowedPriceStars = 0L;
                    message5.errorNewPriceStars = 0L;
                    ocaVar.getNotificationCenter().k(23, Integer.valueOf(message5.id));
                    ocaVar.c0(message5.id);
                    ocaVar.h0(message5.id, z6);
                }
                return;
            case 5:
                lsa lsaVar = (lsa) obj4;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj3;
                z77 z77Var = (z77) obj2;
                yc2 yc2Var2 = (yc2) obj;
                RLottieNative[] rLottieNativeArr = lsaVar.g1;
                RLottieNative[] rLottieNativeArr2 = lsaVar.j1;
                int[] iArr = lsaVar.e;
                if (lsaVar.X0) {
                    gl.d3(new jsa(lsaVar, (byte) 0));
                    return;
                }
                int i33 = 0;
                boolean z12 = false;
                while (true) {
                    int length = rLottieNativeArr2.length + 2;
                    int i34 = this.b;
                    if (i33 >= length) {
                        yc2 yc2Var3 = yc2Var2;
                        if (z12) {
                            gl.d3(new jsa(lsaVar, (byte) 1));
                            return;
                        } else {
                            gl.d3(new dt1(lsaVar, z6, i34, yc2Var3));
                            return;
                        }
                    }
                    if (i33 <= 2) {
                        if (rLottieNativeArr2[i33] == null) {
                            if (i33 == 0) {
                                int i35 = lsaVar.c1;
                                if (i35 == r3) {
                                    i17 = 5;
                                } else if (i35 == 2) {
                                    i17 = 6;
                                } else {
                                    if (i35 == 3) {
                                        i16 = i18;
                                        i17 = 7;
                                    } else if (i35 == i18) {
                                        i17 = i18;
                                        i16 = i17;
                                    } else {
                                        i17 = 3;
                                    }
                                    TLRPC.Document document = tL_messages_stickerSet2.documents.get(i17);
                                    ud4.H(dgc.t0);
                                    w2 = gl.w2(ud4.L(document, null, r3, r3), 0);
                                    if (TextUtils.isEmpty(w2)) {
                                        tL_messages_stickerSet = tL_messages_stickerSet2;
                                        yc2Var = yc2Var2;
                                        RLottieNative b3 = RLottieNative.b(w2, iArr, null, null);
                                        if (i33 <= 2) {
                                            rLottieNativeArr2[i33] = b3;
                                            lsaVar.k1[i33] = iArr[0];
                                        } else {
                                            rLottieNativeArr[i33 == 3 ? 0 : i16] = b3;
                                            lsaVar.h1[i33 == 3 ? 0 : i16] = iArr[0];
                                        }
                                    } else {
                                        tL_messages_stickerSet = tL_messages_stickerSet2;
                                        ksa ksaVar = new ksa(document, i34, z77Var, yc2Var2, tL_messages_stickerSet, (byte) 0);
                                        yc2Var = yc2Var2;
                                        gl.d3(ksaVar);
                                        z12 = true;
                                    }
                                }
                                i16 = i18;
                                TLRPC.Document document2 = tL_messages_stickerSet2.documents.get(i17);
                                ud4.H(dgc.t0);
                                w2 = gl.w2(ud4.L(document2, null, r3, r3), 0);
                                if (TextUtils.isEmpty(w2)) {
                                }
                            } else if (i33 == r3) {
                                int i36 = lsaVar.d1;
                                if (i36 == r3) {
                                    i17 = 11;
                                } else if (i36 == 2) {
                                    i17 = 12;
                                } else if (i36 == 3) {
                                    i17 = 13;
                                } else if (i36 == i18) {
                                    i17 = 10;
                                } else {
                                    i16 = i18;
                                    i17 = 9;
                                    TLRPC.Document document22 = tL_messages_stickerSet2.documents.get(i17);
                                    ud4.H(dgc.t0);
                                    w2 = gl.w2(ud4.L(document22, null, r3, r3), 0);
                                    if (TextUtils.isEmpty(w2)) {
                                    }
                                }
                                i16 = i18;
                                TLRPC.Document document222 = tL_messages_stickerSet2.documents.get(i17);
                                ud4.H(dgc.t0);
                                w2 = gl.w2(ud4.L(document222, null, r3, r3), 0);
                                if (TextUtils.isEmpty(w2)) {
                                }
                            } else {
                                int i37 = lsaVar.e1;
                                if (i37 == r3) {
                                    i17 = 17;
                                } else {
                                    if (i37 == 2) {
                                        i16 = i18;
                                        i17 = 18;
                                    } else if (i37 == 3) {
                                        i16 = i18;
                                        i17 = 19;
                                    } else {
                                        i17 = i37 == i18 ? 16 : 15;
                                    }
                                    TLRPC.Document document2222 = tL_messages_stickerSet2.documents.get(i17);
                                    ud4.H(dgc.t0);
                                    w2 = gl.w2(ud4.L(document2222, null, r3, r3), 0);
                                    if (TextUtils.isEmpty(w2)) {
                                    }
                                }
                                i16 = i18;
                                TLRPC.Document document22222 = tL_messages_stickerSet2.documents.get(i17);
                                ud4.H(dgc.t0);
                                w2 = gl.w2(ud4.L(document22222, null, r3, r3), 0);
                                if (TextUtils.isEmpty(w2)) {
                                }
                            }
                        }
                        tL_messages_stickerSet = tL_messages_stickerSet2;
                        i16 = i18;
                        yc2Var = yc2Var2;
                    } else {
                        if (rLottieNativeArr[i33] == null) {
                            if (i33 == 3) {
                                i17 = r3;
                                i16 = i18;
                                TLRPC.Document document222222 = tL_messages_stickerSet2.documents.get(i17);
                                ud4.H(dgc.t0);
                                w2 = gl.w2(ud4.L(document222222, null, r3, r3), 0);
                                if (TextUtils.isEmpty(w2)) {
                                }
                            } else {
                                i16 = i18;
                                i17 = 2;
                                TLRPC.Document document2222222 = tL_messages_stickerSet2.documents.get(i17);
                                ud4.H(dgc.t0);
                                w2 = gl.w2(ud4.L(document2222222, null, r3, r3), 0);
                                if (TextUtils.isEmpty(w2)) {
                                }
                            }
                        }
                        tL_messages_stickerSet = tL_messages_stickerSet2;
                        i16 = i18;
                        yc2Var = yc2Var2;
                    }
                    i33++;
                    yc2Var2 = yc2Var;
                    tL_messages_stickerSet2 = tL_messages_stickerSet;
                    i18 = i16;
                    r3 = true;
                }
            default:
                gqc.a = 0L;
                gqc.g((Activity) obj4, this.b, (TLRPC.InputGroupCall) obj3, this.c, (TLRPC.GroupCall) obj2, (HashSet) obj);
                return;
        }
    }

    public /* synthetic */ f55(Activity activity, int i, TLRPC.InputGroupCall inputGroupCall, boolean z, TLRPC.GroupCall groupCall, HashSet hashSet) {
        this.a = (byte) 6;
        this.d = activity;
        this.b = i;
        this.e = inputGroupCall;
        this.c = z;
        this.f = groupCall;
        this.h = hashSet;
    }

    public /* synthetic */ f55(Object obj, TLObject tLObject, int i, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = tLObject;
        this.b = i;
        this.f = obj2;
        this.h = obj3;
        this.c = z;
    }

    public /* synthetic */ f55(e eVar, Object obj, int i, Object obj2, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.d = eVar;
        this.e = obj;
        this.b = i;
        this.f = obj2;
        this.c = z;
        this.h = tLObject;
    }

    public /* synthetic */ f55(c cVar, boolean z, r55 r55Var, TL_wallet.proofChallenge proofchallenge, int i, ohc ohcVar) {
        this.a = (byte) 0;
        this.d = cVar;
        this.c = z;
        this.e = r55Var;
        this.f = proofchallenge;
        this.b = i;
        this.h = ohcVar;
    }
}
