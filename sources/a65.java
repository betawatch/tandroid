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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class a65 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ a65(yn9 yn9Var, Uri uri, boolean z, String str, int i, jl0 jl0Var) {
        this.a = (byte) 3;
        this.d = yn9Var;
        this.e = uri;
        this.c = z;
        this.f = str;
        this.b = i;
        this.h = jl0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:494:0x07ef, code lost:
    
        r1 = false;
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
    /* JADX WARN: Type inference failed for: r3v100 */
    /* JADX WARN: Type inference failed for: r3v72, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r3v73 */
    /* JADX WARN: Type inference failed for: r3v74 */
    /* JADX WARN: Type inference failed for: r3v75, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v77, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v98, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v2, types: [xq7] */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r7v13 */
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
        ?? r7;
        tq7 tq7Var;
        mq7 mq7Var;
        tq7 tq7Var2;
        tq7 tq7Var3;
        int i4;
        int i5;
        boolean z2;
        int i6;
        TLRPC.Photo photo;
        String str;
        ?? r4;
        FileOutputStream fileOutputStream;
        String extensionFromMimeType;
        final String str2;
        boolean z3;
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
        boolean z4;
        int i14;
        TLRPC.InputMedia inputMedia;
        TLRPC.InputMedia inputMedia2;
        int i15;
        TLRPC.TL_inputSingleMedia tL_inputSingleMedia;
        TLRPC.InputMedia inputMedia3;
        int i16;
        int i17;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        ld2 ld2Var;
        String w2;
        byte b2 = this.a;
        int i18 = 4;
        int i19 = this.b;
        boolean z5 = this.c;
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
                m65 m65Var = (m65) obj3;
                TL_wallet.proofChallenge proofchallenge = (TL_wallet.proofChallenge) obj2;
                jic jicVar = (jic) obj;
                try {
                    try {
                        String str3 = proofchallenge.domain;
                        WalletEngine2.ImportedWalletProof createImportProof = z5 ? WalletEngine2.createImportProof(m65Var, str3, proofchallenge.payload, i19) : WalletEngine2.createOwnershipProof(m65Var, str3, proofchallenge.payload, i19);
                        m65Var.close();
                        importedWalletProof = createImportProof;
                        e = null;
                    } catch (Exception e) {
                        e = e;
                        c.n("createImportProof", e);
                        m65Var.close();
                    }
                    ol.d3(new ph4(cVar, importedWalletProof, e, jicVar));
                    return;
                } catch (Throwable th) {
                    m65Var.close();
                    throw th;
                }
            case 1:
                ?? r42 = (xq7) obj4;
                uq7 uq7Var = (uq7) obj3;
                String str4 = (String) obj2;
                TLObject tLObject = (TLObject) obj;
                HashSet hashSet = r42.d;
                if (r42.h) {
                    return;
                }
                uq7Var.s = false;
                ArrayList arrayList = uq7Var.a;
                if (uq7Var.w) {
                    uq7Var.w = false;
                    r42.S0(i19, true);
                    return;
                }
                if (i19 == 2 && !str4.equals(r42.R)) {
                    if (TextUtils.isEmpty(r42.R) || r42.S != null) {
                        xq7.r1(uq7Var);
                        return;
                    } else {
                        r42.S0(i19, true);
                        return;
                    }
                }
                boolean z6 = z5 || !uq7Var.t;
                uq7Var.t = true;
                uq7Var.x = false;
                if (z5 && ((tLObject instanceof TL_feed.ForYouFeed) || (tLObject instanceof TL_feed.TL_feedMessages))) {
                    arrayList.clear();
                    uq7Var.b.clear();
                    uq7Var.c.clear();
                    uq7Var.d.clear();
                    uq7Var.e.clear();
                    uq7Var.p = null;
                    uq7Var.r = Utilities.b.nextInt(3);
                    uq7Var.F = null;
                    uq7Var.u = false;
                    uq7Var.I.clear();
                    zq7 f0 = r42.f0(i19);
                    if (f0 != null) {
                        f0.d.clear();
                    }
                }
                if (tLObject instanceof TL_feed.ForYouFeed) {
                    TL_feed.ForYouFeed forYouFeed = (TL_feed.ForYouFeed) tLObject;
                    Long valueOf = (forYouFeed.flags & 1) != 0 ? Long.valueOf(forYouFeed.recommendation_id) : null;
                    r42.k0(forYouFeed.users, forYouFeed.chats);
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
                        boolean z7 = z6;
                        if (feedItem2 instanceof TL_feed.TL_feedItemMessage) {
                            TL_feed.TL_feedItemMessage tL_feedItemMessage = (TL_feed.TL_feedItemMessage) feedItem2;
                            i4 = size;
                            i20++;
                            xq7.i0(uq7Var, Collections.singletonList(tL_feedItemMessage.message), new xc4(valueOf, i20, "preview"));
                            if (r42.g0(uq7Var, tL_feedItemMessage.message, -1)) {
                                i21++;
                            }
                        } else {
                            i4 = size;
                            if (feedItem2 instanceof TL_feed.TL_feedItemMessageGroup) {
                                ArrayList<TLRPC.Message> arrayList3 = ((TL_feed.TL_feedItemMessageGroup) feedItem2).messages;
                                if (arrayList3 != null) {
                                    i20++;
                                    xq7.i0(uq7Var, arrayList3, new xc4(valueOf, i20, "preview"));
                                }
                                TLRPC.Message Y0 = xq7.Y0(arrayList3);
                                if (r42.g0(uq7Var, Y0, -1)) {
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
                                        TLRPC.Message message3 = Y0;
                                        if (message2 != Y0) {
                                            r42.g0(uq7Var, message2, -1);
                                        }
                                        Y0 = message3;
                                        arrayList3 = arrayList4;
                                    }
                                }
                            } else if ((feedItem2 instanceof TL_feed.TL_feedItemInterestCategories) && i19 == 0 && !r42.s && !xq7.C0(uq7Var)) {
                                arrayList.add(feedItem2);
                            }
                        }
                        z6 = z7;
                        size = i4;
                    }
                    z = z6;
                    i2 = i21;
                    i = size;
                } else {
                    z = z6;
                    if (tLObject instanceof TL_feed.TL_feedMessages) {
                        TL_feed.TL_feedMessages tL_feedMessages = (TL_feed.TL_feedMessages) tLObject;
                        r42.k0(tL_feedMessages.users, tL_feedMessages.chats);
                        TL_feed.FeedPosition feedPosition = tL_feedMessages.read_max_position;
                        if (feedPosition != null && xq7.I0(feedPosition, uq7Var.G)) {
                            uq7Var.G = tL_feedMessages.read_max_position;
                        }
                        i = tL_feedMessages.messages.size();
                        ArrayList<TLRPC.Message> arrayList5 = tL_feedMessages.messages;
                        int size4 = arrayList5.size();
                        i2 = 0;
                        int i24 = 0;
                        while (i24 < size4) {
                            TLRPC.Message message4 = arrayList5.get(i24);
                            i24++;
                            if (r42.g0(uq7Var, message4, -1)) {
                                i2++;
                            }
                        }
                        TL_feed.FeedPosition feedPosition2 = tL_feedMessages.min_position;
                        if (feedPosition2 != null) {
                            uq7Var.F = feedPosition2;
                        } else if (!tL_feedMessages.messages.isEmpty()) {
                            TLRPC.Message message5 = (TLRPC.Message) z00.g(1, tL_feedMessages.messages);
                            TL_feed.FeedPosition feedPosition3 = new TL_feed.FeedPosition();
                            uq7Var.F = feedPosition3;
                            feedPosition3.date = message5.date;
                            feedPosition3.peer = message5.peer_id;
                            feedPosition3.id = message5.id;
                        }
                    } else {
                        if (!(tLObject instanceof TL_feed.TL_feedMessagesNotModified)) {
                            uq7Var.v = true;
                        }
                        i = 0;
                        i2 = 0;
                    }
                }
                if (!uq7Var.v) {
                    if (i19 != 2) {
                        if (i19 != 0) {
                            break;
                        }
                        uq7Var.u = r1;
                        if (i19 != 0 || i19 == 1) {
                            r42.h1(i19);
                        }
                    }
                    boolean z8 = true;
                    uq7Var.u = z8;
                    if (i19 != 0) {
                    }
                    r42.h1(i19);
                }
                boolean z9 = z & ((uq7Var.v || uq7Var.g == null) ? false : true);
                if (z9) {
                    i3 = 0;
                    uq7Var.g.g3.O(false);
                } else {
                    i3 = 0;
                    xq7.r1(uq7Var);
                }
                if (z5 && !uq7Var.v && (tq7Var3 = uq7Var.g) != null) {
                    tq7Var3.z0(i3);
                }
                if (z9 && (tq7Var2 = uq7Var.g) != null) {
                    tq7Var2.getViewTreeObserver().addOnPreDrawListener(new gb(tq7Var2, (byte) 7));
                    tq7Var2.invalidate();
                }
                if (!z5 || (mq7Var = uq7Var.i) == null) {
                    b = 0;
                } else {
                    b = 0;
                    mq7Var.setRefreshing(false);
                }
                if (i19 == 1 && (tq7Var = uq7Var.g) != null) {
                    tq7Var.post(new eq7(r42, uq7Var, b));
                }
                if (i19 == 0) {
                    if (z5 && !r42.f && !xq7.C0(uq7Var)) {
                        hashSet.clear();
                        hashSet.addAll(r42.e);
                    }
                    r7 = 1;
                    r42.s1(true);
                } else {
                    r7 = 1;
                }
                if (i19 == 0 || i19 == r7) {
                    r42.u1(i19, r7);
                }
                if (z5) {
                    r42.l0(i19);
                }
                tq7 tq7Var4 = uq7Var.g;
                if (tq7Var4 != null) {
                    tq7Var4.post(new bq7(r42, i19, r7));
                    return;
                }
                return;
            case 2:
                ke8 ke8Var = (ke8) obj4;
                String str5 = (String) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                HashMap hashMap = ke8Var.h;
                ArrayList arrayList6 = ke8Var.f;
                ArrayList arrayList7 = ke8Var.n;
                int size5 = arrayList7.size();
                int i25 = 0;
                while (true) {
                    if (i25 < size5) {
                        if (((String) arrayList7.get(i25)).equalsIgnoreCase(str5)) {
                            arrayList7.remove(i25);
                        } else {
                            i25++;
                        }
                    }
                }
                arrayList7.add(0, str5);
                while (arrayList7.size() > 20) {
                    jg4.v(1, arrayList7);
                }
                ke8Var.h0();
                if (i19 != ke8Var.E) {
                    return;
                }
                int size6 = arrayList6.size();
                if (tLObject2 != null) {
                    TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject2;
                    ke8Var.x = messages_botresults.next_offset;
                    int i26 = 0;
                    i5 = 0;
                    for (int size7 = messages_botresults.results.size(); i26 < size7; size7 = i6) {
                        TLRPC.BotInlineResult botInlineResult = messages_botresults.results.get(i26);
                        if (z5 ? "gif".equals(botInlineResult.type) : "photo".equals(botInlineResult.type)) {
                            if (!hashMap.containsKey(botInlineResult.id)) {
                                ps6 ps6Var = new ps6();
                                if (!z5) {
                                    i6 = size7;
                                    TLRPC.Photo photo2 = botInlineResult.photo;
                                    if (photo2 != null) {
                                        TLRPC.PhotoSize x = qe4.x(photo2.sizes, ol.Z0(false), false, null, false);
                                        TLRPC.PhotoSize x2 = qe4.x(botInlineResult.photo.sizes, es7.q5, false, null, false);
                                        if (x != null) {
                                            ps6Var.E = x.w;
                                            ps6Var.F = x.h;
                                            ps6Var.L = x;
                                            ps6Var.K = botInlineResult.photo;
                                            ps6Var.G = x.size;
                                            ps6Var.M = x2;
                                            ps6Var.B = botInlineResult.id;
                                            ps6Var.H = z5;
                                            ps6Var.N = botInlineResult;
                                            HashMap hashMap2 = new HashMap();
                                            ps6Var.O = hashMap2;
                                            hashMap2.put("id", botInlineResult.id);
                                            ps6Var.O.put("query_id", String.valueOf(messages_botresults.query_id));
                                            ps6Var.O.put("bot_name", mhc.p(user));
                                            arrayList6.add(ps6Var);
                                            hashMap.put(ps6Var.B, ps6Var);
                                            i5++;
                                        }
                                    }
                                    if (botInlineResult.content == null) {
                                    }
                                } else if (botInlineResult.document != null) {
                                    for (int i27 = 0; i27 < botInlineResult.document.attributes.size(); i27++) {
                                        TLRPC.DocumentAttribute documentAttribute = botInlineResult.document.attributes.get(i27);
                                        if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                                            ps6Var.E = documentAttribute.w;
                                            ps6Var.F = documentAttribute.h;
                                            ps6Var.J = botInlineResult.document;
                                            ps6Var.G = 0;
                                            photo = botInlineResult.photo;
                                            if (photo == null) {
                                                i6 = size7;
                                                TLRPC.PhotoSize x3 = qe4.x(photo.sizes, ke8Var.S, true, null, false);
                                                if (x3 != null) {
                                                    botInlineResult.document.thumbs.add(x3);
                                                    botInlineResult.document.flags |= 1;
                                                }
                                            } else {
                                                i6 = size7;
                                            }
                                            ps6Var.B = botInlineResult.id;
                                            ps6Var.H = z5;
                                            ps6Var.N = botInlineResult;
                                            HashMap hashMap22 = new HashMap();
                                            ps6Var.O = hashMap22;
                                            hashMap22.put("id", botInlineResult.id);
                                            ps6Var.O.put("query_id", String.valueOf(messages_botresults.query_id));
                                            ps6Var.O.put("bot_name", mhc.p(user));
                                            arrayList6.add(ps6Var);
                                            hashMap.put(ps6Var.B, ps6Var);
                                            i5++;
                                        }
                                    }
                                    ps6Var.J = botInlineResult.document;
                                    ps6Var.G = 0;
                                    photo = botInlineResult.photo;
                                    if (photo == null) {
                                    }
                                    ps6Var.B = botInlineResult.id;
                                    ps6Var.H = z5;
                                    ps6Var.N = botInlineResult;
                                    HashMap hashMap222 = new HashMap();
                                    ps6Var.O = hashMap222;
                                    hashMap222.put("id", botInlineResult.id);
                                    ps6Var.O.put("query_id", String.valueOf(messages_botresults.query_id));
                                    ps6Var.O.put("bot_name", mhc.p(user));
                                    arrayList6.add(ps6Var);
                                    hashMap.put(ps6Var.B, ps6Var);
                                    i5++;
                                } else {
                                    i6 = size7;
                                    if (botInlineResult.content == null) {
                                        int i28 = 0;
                                        while (true) {
                                            if (i28 < botInlineResult.content.attributes.size()) {
                                                TLRPC.DocumentAttribute documentAttribute2 = botInlineResult.content.attributes.get(i28);
                                                if (documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize) {
                                                    ps6Var.E = documentAttribute2.w;
                                                    ps6Var.F = documentAttribute2.h;
                                                } else {
                                                    i28++;
                                                }
                                            }
                                        }
                                        TLRPC.WebDocument webDocument = botInlineResult.thumb;
                                        if (webDocument != null) {
                                            ps6Var.D = webDocument.url;
                                        } else {
                                            ps6Var.D = null;
                                        }
                                        TLRPC.WebDocument webDocument2 = botInlineResult.content;
                                        ps6Var.C = webDocument2.url;
                                        ps6Var.G = z5 ? 0 : webDocument2.size;
                                        ps6Var.B = botInlineResult.id;
                                        ps6Var.H = z5;
                                        ps6Var.N = botInlineResult;
                                        HashMap hashMap2222 = new HashMap();
                                        ps6Var.O = hashMap2222;
                                        hashMap2222.put("id", botInlineResult.id);
                                        ps6Var.O.put("query_id", String.valueOf(messages_botresults.query_id));
                                        ps6Var.O.put("bot_name", mhc.p(user));
                                        arrayList6.add(ps6Var);
                                        hashMap.put(ps6Var.B, ps6Var);
                                        i5++;
                                    }
                                }
                                i26++;
                            }
                        }
                        i6 = size7;
                        i26++;
                    }
                    ke8Var.s = size6 == arrayList6.size() || ke8Var.x == null;
                } else {
                    i5 = 0;
                }
                ke8Var.r = false;
                if (i5 != 0) {
                    ke8Var.M.p(size6, i5);
                } else if (ke8Var.s) {
                    z2 = true;
                    ke8Var.M.s(arrayList6.size() - 1);
                    if (arrayList6.size() > 0) {
                        ke8Var.O.e(false, z2);
                        return;
                    }
                    return;
                }
                z2 = true;
                if (arrayList6.size() > 0) {
                }
                break;
            case 3:
                final yn9 yn9Var = (yn9) obj4;
                Uri uri = (Uri) obj3;
                String str6 = (String) obj2;
                final jl0 jl0Var = (jl0) obj;
                try {
                    str = ol.T0(uri);
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    str = null;
                }
                final boolean z10 = this.c;
                final int i29 = this.b;
                if (str == null || !cq1.t(str)) {
                    ?? context = yn9Var.getContext();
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
                                            ve4.g(e, true);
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
                                    File file = new File(qe4.A(4), "rich_external_" + (-i29) + "_" + mka.p() + "." + extensionFromMimeType);
                                    fileOutputStream = new FileOutputStream(file);
                                    try {
                                        ol.D(context, fileOutputStream);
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
                                        ve4.g(e, true);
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
                if (str2 == null || !cq1.t(str2)) {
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
                                            z3 = true;
                                            i7 = 0;
                                            ve4.g(e, z3);
                                            if (mediaMetadataRetriever != null) {
                                            }
                                            i9 = 0;
                                            if (!z10) {
                                            }
                                            intValue = 0;
                                            ol.d3(new Runnable() { // from class: ym9
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    boolean z11 = z10;
                                                    ls6 ls6Var = new ls6(i29, str2, z11 ? i9 : 0, z11, i13, i12);
                                                    ls6Var.J = i11;
                                                    ls6Var.K = intValue;
                                                    yn9 yn9Var2 = yn9.this;
                                                    jl0 jl0Var2 = jl0Var;
                                                    if (jl0Var2 == null || !yn9.G3(jl0Var2.b)) {
                                                        yn9Var2.h2(ls6Var);
                                                    } else {
                                                        yn9Var2.W1(jl0Var2, ls6Var);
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
                                            z3 = true;
                                            ve4.g(e, z3);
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
                                            ol.d3(new Runnable() { // from class: ym9
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    boolean z11 = z10;
                                                    ls6 ls6Var = new ls6(i29, str2, z11 ? i9 : 0, z11, i13, i12);
                                                    ls6Var.J = i11;
                                                    ls6Var.K = intValue;
                                                    yn9 yn9Var2 = yn9.this;
                                                    jl0 jl0Var2 = jl0Var;
                                                    if (jl0Var2 == null || !yn9.G3(jl0Var2.b)) {
                                                        yn9Var2.h2(ls6Var);
                                                    } else {
                                                        yn9Var2.W1(jl0Var2, ls6Var);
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
                                z3 = true;
                                i7 = 0;
                                i8 = 0;
                                ve4.g(e, z3);
                                if (mediaMetadataRetriever != null) {
                                }
                                i9 = 0;
                                if (!z10) {
                                }
                                intValue = 0;
                                ol.d3(new Runnable() { // from class: ym9
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        boolean z11 = z10;
                                        ls6 ls6Var = new ls6(i29, str2, z11 ? i9 : 0, z11, i13, i12);
                                        ls6Var.J = i11;
                                        ls6Var.K = intValue;
                                        yn9 yn9Var2 = yn9.this;
                                        jl0 jl0Var2 = jl0Var;
                                        if (jl0Var2 == null || !yn9.G3(jl0Var2.b)) {
                                            yn9Var2.h2(ls6Var);
                                        } else {
                                            yn9Var2.W1(jl0Var2, ls6Var);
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
                            ve4.g(e10, true);
                        }
                        try {
                            O0 = ol.O0(str2);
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
                            ve4.g(e, true);
                            i11 = i10;
                            i12 = i7;
                            i13 = i8;
                            intValue = 0;
                            ol.d3(new Runnable() { // from class: ym9
                                @Override // java.lang.Runnable
                                public final void run() {
                                    boolean z11 = z10;
                                    ls6 ls6Var = new ls6(i29, str2, z11 ? i9 : 0, z11, i13, i12);
                                    ls6Var.J = i11;
                                    ls6Var.K = intValue;
                                    yn9 yn9Var2 = yn9.this;
                                    jl0 jl0Var2 = jl0Var;
                                    if (jl0Var2 == null || !yn9.G3(jl0Var2.b)) {
                                        yn9Var2.h2(ls6Var);
                                    } else {
                                        yn9Var2.W1(jl0Var2, ls6Var);
                                    }
                                }
                            });
                            return;
                        }
                        ol.d3(new Runnable() { // from class: ym9
                            @Override // java.lang.Runnable
                            public final void run() {
                                boolean z11 = z10;
                                ls6 ls6Var = new ls6(i29, str2, z11 ? i9 : 0, z11, i13, i12);
                                ls6Var.J = i11;
                                ls6Var.K = intValue;
                                yn9 yn9Var2 = yn9.this;
                                jl0 jl0Var2 = jl0Var;
                                if (jl0Var2 == null || !yn9.G3(jl0Var2.b)) {
                                    yn9Var2.h2(ls6Var);
                                } else {
                                    yn9Var2.W1(jl0Var2, ls6Var);
                                }
                            }
                        });
                        return;
                    }
                    i12 = i7;
                    i13 = i8;
                    i11 = 0;
                    intValue = 0;
                    ol.d3(new Runnable() { // from class: ym9
                        @Override // java.lang.Runnable
                        public final void run() {
                            boolean z11 = z10;
                            ls6 ls6Var = new ls6(i29, str2, z11 ? i9 : 0, z11, i13, i12);
                            ls6Var.J = i11;
                            ls6Var.K = intValue;
                            yn9 yn9Var2 = yn9.this;
                            jl0 jl0Var2 = jl0Var;
                            if (jl0Var2 == null || !yn9.G3(jl0Var2.b)) {
                                yn9Var2.h2(ls6Var);
                            } else {
                                yn9Var2.W1(jl0Var2, ls6Var);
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
                ol.d3(new Runnable() { // from class: ym9
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z11 = z10;
                        ls6 ls6Var = new ls6(i29, str2, z11 ? i9 : 0, z11, i13, i12);
                        ls6Var.J = i11;
                        ls6Var.K = intValue;
                        yn9 yn9Var2 = yn9.this;
                        jl0 jl0Var2 = jl0Var;
                        if (jl0Var2 == null || !yn9.G3(jl0Var2.b)) {
                            yn9Var2.h2(ls6Var);
                        } else {
                            yn9Var2.W1(jl0Var2, ls6Var);
                        }
                    }
                });
                return;
            case 4:
                dda ddaVar = (dda) obj4;
                TLObject tLObject3 = (TLObject) obj3;
                pca pcaVar = (pca) obj2;
                ArrayList arrayList8 = (ArrayList) obj;
                if (tLObject3 instanceof TLRPC.TL_messages_sendMultiMedia) {
                    TLRPC.TL_messages_sendMultiMedia tL_messages_sendMultiMedia = (TLRPC.TL_messages_sendMultiMedia) tLObject3;
                    int size8 = tL_messages_sendMultiMedia.multi_media.size();
                    z4 = false;
                    while (i15 < size8) {
                        if (i19 >= 0) {
                            i15 = i19 != i15 ? i15 + 1 : 0;
                            ddaVar.h0(((t87) arrayList8.get(i15)).e1(), z5);
                            tL_inputSingleMedia = tL_messages_sendMultiMedia.multi_media.get(i15);
                            inputMedia3 = tL_inputSingleMedia.media;
                            if (!(inputMedia3 instanceof TLRPC.TL_inputMediaPhoto)) {
                                tL_inputSingleMedia.media = (TLRPC.InputMedia) pcaVar.A.get(i15);
                            } else if (inputMedia3 instanceof TLRPC.TL_inputMediaDocument) {
                                tL_inputSingleMedia.media = (TLRPC.InputMedia) pcaVar.A.get(i15);
                            }
                            pcaVar.o = (pkc) pcaVar.w.get(i15);
                            pcaVar.l = (String) pcaVar.v.get(i15);
                            TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) pcaVar.u.get(i15);
                            pcaVar.g = photoSize;
                            pcaVar.p = true;
                            if (tL_inputSingleMedia.media.file != null || photoSize != null) {
                                z4 = true;
                            }
                            ddaVar.L(pcaVar, i15);
                        } else {
                            if (pcaVar.y.get(i15) == null) {
                            }
                            ddaVar.h0(((t87) arrayList8.get(i15)).e1(), z5);
                            tL_inputSingleMedia = tL_messages_sendMultiMedia.multi_media.get(i15);
                            inputMedia3 = tL_inputSingleMedia.media;
                            if (!(inputMedia3 instanceof TLRPC.TL_inputMediaPhoto)) {
                            }
                            pcaVar.o = (pkc) pcaVar.w.get(i15);
                            pcaVar.l = (String) pcaVar.v.get(i15);
                            TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) pcaVar.u.get(i15);
                            pcaVar.g = photoSize2;
                            pcaVar.p = true;
                            if (tL_inputSingleMedia.media.file != null) {
                            }
                            z4 = true;
                            ddaVar.L(pcaVar, i15);
                        }
                    }
                } else if (tLObject3 instanceof TLRPC.TL_messages_sendMedia) {
                    TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia = (TLRPC.TL_inputMediaPaidMedia) ((TLRPC.TL_messages_sendMedia) tLObject3).media;
                    int size9 = tL_inputMediaPaidMedia.extended_media.size();
                    boolean z11 = false;
                    while (i14 < size9) {
                        if (i19 >= 0) {
                            i14 = i19 != i14 ? i14 + 1 : 0;
                            ddaVar.h0(((t87) arrayList8.get(i14)).e1(), z5);
                            inputMedia = tL_inputMediaPaidMedia.extended_media.get(i14);
                            if (inputMedia instanceof TLRPC.TL_inputMediaPhoto) {
                                if (inputMedia instanceof TLRPC.TL_inputMediaDocument) {
                                    ArrayList<TLRPC.InputMedia> arrayList9 = tL_inputMediaPaidMedia.extended_media;
                                    inputMedia2 = (TLRPC.InputMedia) pcaVar.A.get(i14);
                                    arrayList9.set(i14, inputMedia2);
                                }
                                pcaVar.o = (pkc) pcaVar.w.get(i14);
                                pcaVar.l = (String) pcaVar.v.get(i14);
                                TLRPC.PhotoSize photoSize3 = (TLRPC.PhotoSize) pcaVar.u.get(i14);
                                pcaVar.g = photoSize3;
                                pcaVar.p = true;
                                if (inputMedia.file != null || photoSize3 != null) {
                                    z11 = true;
                                }
                                ddaVar.L(pcaVar, i14);
                            } else {
                                ArrayList<TLRPC.InputMedia> arrayList10 = tL_inputMediaPaidMedia.extended_media;
                                inputMedia2 = (TLRPC.InputMedia) pcaVar.A.get(i14);
                                arrayList10.set(i14, inputMedia2);
                            }
                            inputMedia = inputMedia2;
                            pcaVar.o = (pkc) pcaVar.w.get(i14);
                            pcaVar.l = (String) pcaVar.v.get(i14);
                            TLRPC.PhotoSize photoSize32 = (TLRPC.PhotoSize) pcaVar.u.get(i14);
                            pcaVar.g = photoSize32;
                            pcaVar.p = true;
                            if (inputMedia.file != null) {
                            }
                            z11 = true;
                            ddaVar.L(pcaVar, i14);
                        } else {
                            if (pcaVar.y.get(i14) == null) {
                            }
                            ddaVar.h0(((t87) arrayList8.get(i14)).e1(), z5);
                            inputMedia = tL_inputMediaPaidMedia.extended_media.get(i14);
                            if (inputMedia instanceof TLRPC.TL_inputMediaPhoto) {
                            }
                            inputMedia = inputMedia2;
                            pcaVar.o = (pkc) pcaVar.w.get(i14);
                            pcaVar.l = (String) pcaVar.v.get(i14);
                            TLRPC.PhotoSize photoSize322 = (TLRPC.PhotoSize) pcaVar.u.get(i14);
                            pcaVar.g = photoSize322;
                            pcaVar.p = true;
                            if (inputMedia.file != null) {
                            }
                            z11 = true;
                            ddaVar.L(pcaVar, i14);
                        }
                    }
                    z4 = z11;
                } else {
                    z4 = false;
                }
                if (z4) {
                    return;
                }
                for (int i30 = 0; i30 < arrayList8.size(); i30++) {
                    TLRPC.Message message6 = ((t87) arrayList8.get(i30)).k;
                    ddaVar.getMessagesStorage().N0(z5 ? 1 : 0, message6);
                    message6.send_state = 2;
                    message6.errorAllowedPriceStars = 0L;
                    message6.errorNewPriceStars = 0L;
                    ddaVar.getNotificationCenter().k(23, Integer.valueOf(message6.id));
                    ddaVar.c0(message6.id);
                    ddaVar.h0(message6.id, z5);
                }
                return;
            case 5:
                eta etaVar = (eta) obj4;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj3;
                t87 t87Var = (t87) obj2;
                ld2 ld2Var2 = (ld2) obj;
                RLottieNative[] rLottieNativeArr = etaVar.g1;
                RLottieNative[] rLottieNativeArr2 = etaVar.j1;
                int[] iArr = etaVar.e;
                if (etaVar.X0) {
                    ol.d3(new cta(etaVar, (byte) 0));
                    return;
                }
                int i31 = 0;
                boolean z12 = false;
                while (true) {
                    int length = rLottieNativeArr2.length + 2;
                    int i32 = this.b;
                    if (i31 >= length) {
                        ld2 ld2Var3 = ld2Var2;
                        if (z12) {
                            ol.d3(new cta(etaVar, (byte) 1));
                            return;
                        } else {
                            ol.d3(new qt1(etaVar, z5, i32, ld2Var3));
                            return;
                        }
                    }
                    if (i31 <= 2) {
                        if (rLottieNativeArr2[i31] == null) {
                            if (i31 == 0) {
                                int i33 = etaVar.c1;
                                if (i33 == r3) {
                                    i17 = 5;
                                } else if (i33 == 2) {
                                    i17 = 6;
                                } else {
                                    if (i33 == 3) {
                                        i16 = i18;
                                        i17 = 7;
                                    } else if (i33 == i18) {
                                        i17 = i18;
                                        i16 = i17;
                                    } else {
                                        i17 = 3;
                                    }
                                    TLRPC.Document document = tL_messages_stickerSet2.documents.get(i17);
                                    qe4.H(ygc.t0);
                                    w2 = ol.w2(qe4.L(document, null, r3, r3), 0);
                                    if (TextUtils.isEmpty(w2)) {
                                        tL_messages_stickerSet = tL_messages_stickerSet2;
                                        ld2Var = ld2Var2;
                                        RLottieNative b3 = RLottieNative.b(w2, iArr, null, null);
                                        if (i31 <= 2) {
                                            rLottieNativeArr2[i31] = b3;
                                            etaVar.k1[i31] = iArr[0];
                                        } else {
                                            rLottieNativeArr[i31 == 3 ? 0 : i16] = b3;
                                            etaVar.h1[i31 == 3 ? 0 : i16] = iArr[0];
                                        }
                                    } else {
                                        tL_messages_stickerSet = tL_messages_stickerSet2;
                                        dta dtaVar = new dta(document, i32, t87Var, ld2Var2, tL_messages_stickerSet, (byte) 0);
                                        ld2Var = ld2Var2;
                                        ol.d3(dtaVar);
                                        z12 = true;
                                    }
                                }
                                i16 = i18;
                                TLRPC.Document document2 = tL_messages_stickerSet2.documents.get(i17);
                                qe4.H(ygc.t0);
                                w2 = ol.w2(qe4.L(document2, null, r3, r3), 0);
                                if (TextUtils.isEmpty(w2)) {
                                }
                            } else if (i31 == r3) {
                                int i34 = etaVar.d1;
                                if (i34 == r3) {
                                    i17 = 11;
                                } else if (i34 == 2) {
                                    i17 = 12;
                                } else if (i34 == 3) {
                                    i17 = 13;
                                } else if (i34 == i18) {
                                    i17 = 10;
                                } else {
                                    i16 = i18;
                                    i17 = 9;
                                    TLRPC.Document document22 = tL_messages_stickerSet2.documents.get(i17);
                                    qe4.H(ygc.t0);
                                    w2 = ol.w2(qe4.L(document22, null, r3, r3), 0);
                                    if (TextUtils.isEmpty(w2)) {
                                    }
                                }
                                i16 = i18;
                                TLRPC.Document document222 = tL_messages_stickerSet2.documents.get(i17);
                                qe4.H(ygc.t0);
                                w2 = ol.w2(qe4.L(document222, null, r3, r3), 0);
                                if (TextUtils.isEmpty(w2)) {
                                }
                            } else {
                                int i35 = etaVar.e1;
                                if (i35 == r3) {
                                    i17 = 17;
                                } else {
                                    if (i35 == 2) {
                                        i16 = i18;
                                        i17 = 18;
                                    } else if (i35 == 3) {
                                        i16 = i18;
                                        i17 = 19;
                                    } else {
                                        i17 = i35 == i18 ? 16 : 15;
                                    }
                                    TLRPC.Document document2222 = tL_messages_stickerSet2.documents.get(i17);
                                    qe4.H(ygc.t0);
                                    w2 = ol.w2(qe4.L(document2222, null, r3, r3), 0);
                                    if (TextUtils.isEmpty(w2)) {
                                    }
                                }
                                i16 = i18;
                                TLRPC.Document document22222 = tL_messages_stickerSet2.documents.get(i17);
                                qe4.H(ygc.t0);
                                w2 = ol.w2(qe4.L(document22222, null, r3, r3), 0);
                                if (TextUtils.isEmpty(w2)) {
                                }
                            }
                        }
                        tL_messages_stickerSet = tL_messages_stickerSet2;
                        i16 = i18;
                        ld2Var = ld2Var2;
                    } else {
                        if (rLottieNativeArr[i31] == null) {
                            if (i31 == 3) {
                                i17 = r3;
                                i16 = i18;
                                TLRPC.Document document222222 = tL_messages_stickerSet2.documents.get(i17);
                                qe4.H(ygc.t0);
                                w2 = ol.w2(qe4.L(document222222, null, r3, r3), 0);
                                if (TextUtils.isEmpty(w2)) {
                                }
                            } else {
                                i16 = i18;
                                i17 = 2;
                                TLRPC.Document document2222222 = tL_messages_stickerSet2.documents.get(i17);
                                qe4.H(ygc.t0);
                                w2 = ol.w2(qe4.L(document2222222, null, r3, r3), 0);
                                if (TextUtils.isEmpty(w2)) {
                                }
                            }
                        }
                        tL_messages_stickerSet = tL_messages_stickerSet2;
                        i16 = i18;
                        ld2Var = ld2Var2;
                    }
                    i31++;
                    ld2Var2 = ld2Var;
                    tL_messages_stickerSet2 = tL_messages_stickerSet;
                    i18 = i16;
                    r3 = true;
                }
            default:
                brc.a = 0L;
                brc.g((Activity) obj4, this.b, (TLRPC.InputGroupCall) obj3, this.c, (TLRPC.GroupCall) obj2, (HashSet) obj);
                return;
        }
    }

    public /* synthetic */ a65(Activity activity, int i, TLRPC.InputGroupCall inputGroupCall, boolean z, TLRPC.GroupCall groupCall, HashSet hashSet) {
        this.a = (byte) 6;
        this.d = activity;
        this.b = i;
        this.e = inputGroupCall;
        this.c = z;
        this.f = groupCall;
        this.h = hashSet;
    }

    public /* synthetic */ a65(Object obj, TLObject tLObject, int i, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = tLObject;
        this.b = i;
        this.f = obj2;
        this.h = obj3;
        this.c = z;
    }

    public /* synthetic */ a65(e eVar, Object obj, int i, Object obj2, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.d = eVar;
        this.e = obj;
        this.b = i;
        this.f = obj2;
        this.c = z;
        this.h = tLObject;
    }

    public /* synthetic */ a65(c cVar, boolean z, m65 m65Var, TL_wallet.proofChallenge proofchallenge, int i, jic jicVar) {
        this.a = (byte) 0;
        this.d = cVar;
        this.c = z;
        this.e = m65Var;
        this.f = proofchallenge;
        this.b = i;
        this.h = jicVar;
    }
}
