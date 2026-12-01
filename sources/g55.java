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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g55 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ g55(hn9 hn9Var, Uri uri, boolean z, String str, int i, xk0 xk0Var) {
        this.a = (byte) 3;
        this.d = hn9Var;
        this.e = uri;
        this.c = z;
        this.f = str;
        this.b = i;
        this.h = xk0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:515:0x0857, code lost:
    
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
    /* JADX WARN: Removed duplicated region for block: B:265:0x035b A[Catch: Exception -> 0x035e, TRY_ENTER, TRY_LEAVE, TryCatch #4 {Exception -> 0x035e, blocks: (B:238:0x02e3, B:265:0x035b), top: B:231:0x02d5 }] */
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
    /* JADX WARN: Type inference failed for: r3v65, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r3v66 */
    /* JADX WARN: Type inference failed for: r3v67 */
    /* JADX WARN: Type inference failed for: r3v68, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v70, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v91, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v93 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r4v6 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        WalletEngine2.ImportedWalletProof importedWalletProof;
        boolean z;
        int i;
        int i2;
        TL_feed.FeedPosition feedPosition;
        int i3;
        int i4;
        int i5;
        byte b;
        cq7 cq7Var;
        vp7 vp7Var;
        cq7 cq7Var2;
        cq7 cq7Var3;
        boolean z2;
        Long l;
        int i6;
        TLRPC.Message message;
        int i7;
        boolean z3;
        int i8;
        TLRPC.Photo photo;
        String str;
        ?? r4;
        FileOutputStream fileOutputStream;
        String extensionFromMimeType;
        final String str2;
        boolean z4;
        int i9;
        int i10;
        int ceil;
        final int i11;
        int i12;
        final int i13;
        final int i14;
        final int i15;
        Pair O0;
        final int intValue;
        boolean z5;
        int i16;
        TLRPC.InputMedia inputMedia;
        TLRPC.InputMedia inputMedia2;
        int i17;
        TLRPC.TL_inputSingleMedia tL_inputSingleMedia;
        TLRPC.InputMedia inputMedia3;
        int i18;
        int i19;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        yc2 yc2Var;
        String w2;
        byte b2 = this.a;
        int i20 = 4;
        int i21 = this.b;
        boolean z6 = this.c;
        InputStream inputStream = null;
        r13 = null;
        MediaMetadataRetriever mediaMetadataRetriever = null;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        ?? r3 = true;
        switch (b2) {
            case 0:
                c cVar = (c) obj4;
                s55 s55Var = (s55) obj3;
                TL_wallet.proofChallenge proofchallenge = (TL_wallet.proofChallenge) obj2;
                lhc lhcVar = (lhc) obj;
                try {
                    try {
                        String str3 = proofchallenge.domain;
                        WalletEngine2.ImportedWalletProof createImportProof = z6 ? WalletEngine2.createImportProof(s55Var, str3, proofchallenge.payload, i21) : WalletEngine2.createOwnershipProof(s55Var, str3, proofchallenge.payload, i21);
                        s55Var.close();
                        importedWalletProof = createImportProof;
                        e = null;
                    } catch (Exception e) {
                        e = e;
                        c.n("createImportProof", e);
                        s55Var.close();
                        importedWalletProof = null;
                    }
                    gl.d3(new ug4(cVar, importedWalletProof, e, lhcVar));
                    return;
                } catch (Throwable th) {
                    s55Var.close();
                    throw th;
                }
            case 1:
                gq7 gq7Var = (gq7) obj4;
                dq7 dq7Var = (dq7) obj3;
                String str4 = (String) obj2;
                TLObject tLObject = (TLObject) obj;
                if (gq7Var.h) {
                    return;
                }
                dq7Var.l = false;
                ArrayList arrayList = dq7Var.a;
                if (dq7Var.p) {
                    dq7Var.p = false;
                    gq7Var.K0(i21, true);
                    return;
                }
                if (i21 == 2 && !str4.equals(gq7Var.Q)) {
                    if (TextUtils.isEmpty(gq7Var.Q) || gq7Var.R != null) {
                        gq7.c1(dq7Var);
                        return;
                    } else {
                        gq7Var.K0(i21, true);
                        return;
                    }
                }
                boolean z7 = z6 || !dq7Var.m;
                dq7Var.m = true;
                dq7Var.q = false;
                if (z6 && ((tLObject instanceof TL_feed.ForYouFeed) || (tLObject instanceof TL_feed.TL_feedMessages))) {
                    arrayList.clear();
                    dq7Var.b.clear();
                    dq7Var.c.clear();
                    dq7Var.d.clear();
                    dq7Var.e.clear();
                    dq7Var.i = null;
                    dq7Var.k = Utilities.b.nextInt(3);
                    dq7Var.s = null;
                    dq7Var.n = false;
                    dq7Var.v.clear();
                    iq7 e0 = gq7Var.e0(i21);
                    if (e0 != null) {
                        e0.d.clear();
                    }
                }
                if (tLObject instanceof TL_feed.ForYouFeed) {
                    TL_feed.ForYouFeed forYouFeed = (TL_feed.ForYouFeed) tLObject;
                    Long valueOf = (forYouFeed.flags & 1) != 0 ? Long.valueOf(forYouFeed.recommendation_id) : null;
                    ArrayList<TLRPC.User> arrayList2 = forYouFeed.users;
                    ArrayList<TLRPC.Chat> arrayList3 = forYouFeed.chats;
                    gq7Var.getMessagesController().j4(arrayList2, false);
                    gq7Var.getMessagesController().c4(arrayList3, false);
                    gq7Var.getMessagesStorage().n1(arrayList2, arrayList3, true, true);
                    int size = forYouFeed.items.size();
                    ArrayList<TL_feed.FeedItem> arrayList4 = forYouFeed.items;
                    int size2 = arrayList4.size();
                    int i22 = 0;
                    int i23 = 0;
                    int i24 = 0;
                    while (i24 < size2) {
                        TL_feed.FeedItem feedItem = arrayList4.get(i24);
                        i24++;
                        TL_feed.FeedItem feedItem2 = feedItem;
                        if (feedItem2 instanceof TL_feed.TL_feedItemMessage) {
                            TL_feed.TL_feedItemMessage tL_feedItemMessage = (TL_feed.TL_feedItemMessage) feedItem2;
                            z2 = z7;
                            i22++;
                            gq7.h0(dq7Var, Collections.singletonList(tL_feedItemMessage.message), new dc4(valueOf, i22, "preview"));
                            if (gq7Var.f0(dq7Var, tL_feedItemMessage.message, -1)) {
                                i23++;
                            }
                            l = valueOf;
                        } else {
                            z2 = z7;
                            if (feedItem2 instanceof TL_feed.TL_feedItemMessageGroup) {
                                ArrayList<TLRPC.Message> arrayList5 = ((TL_feed.TL_feedItemMessageGroup) feedItem2).messages;
                                if (arrayList5 != null) {
                                    i22++;
                                    gq7.h0(dq7Var, arrayList5, new dc4(valueOf, i22, "preview"));
                                }
                                if (arrayList5 == null || arrayList5.isEmpty()) {
                                    l = valueOf;
                                    i6 = -1;
                                    message = null;
                                } else {
                                    int size3 = arrayList5.size();
                                    int i25 = 0;
                                    while (true) {
                                        if (i25 < size3) {
                                            TLRPC.Message message2 = arrayList5.get(i25);
                                            i25++;
                                            message = message2;
                                            l = valueOf;
                                            if (message == null || TextUtils.isEmpty(message.message)) {
                                                valueOf = l;
                                            }
                                        } else {
                                            l = valueOf;
                                            message = arrayList5.get(0);
                                        }
                                    }
                                    i6 = -1;
                                }
                                if (gq7Var.f0(dq7Var, message, i6)) {
                                    i23++;
                                }
                                if (arrayList5 != null) {
                                    int size4 = arrayList5.size();
                                    int i26 = 0;
                                    while (i26 < size4) {
                                        TLRPC.Message message3 = arrayList5.get(i26);
                                        i26++;
                                        TLRPC.Message message4 = message3;
                                        ArrayList<TLRPC.Message> arrayList6 = arrayList5;
                                        if (message4 != message) {
                                            gq7Var.f0(dq7Var, message4, -1);
                                        }
                                        arrayList5 = arrayList6;
                                    }
                                }
                            } else {
                                l = valueOf;
                                if ((feedItem2 instanceof TL_feed.TL_feedItemInterestCategories) && i21 == 0 && !gq7Var.s) {
                                    int size5 = arrayList.size();
                                    int i27 = 0;
                                    while (true) {
                                        if (i27 < size5) {
                                            Object obj5 = arrayList.get(i27);
                                            i27++;
                                            if (obj5 instanceof TL_feed.TL_feedItemInterestCategories) {
                                                break;
                                            }
                                        } else {
                                            arrayList.add(feedItem2);
                                        }
                                    }
                                }
                            }
                        }
                        z7 = z2;
                        valueOf = l;
                    }
                    z = z7;
                    i = size;
                    i2 = i23;
                } else {
                    z = z7;
                    if (tLObject instanceof TL_feed.TL_feedMessages) {
                        TL_feed.TL_feedMessages tL_feedMessages = (TL_feed.TL_feedMessages) tLObject;
                        ArrayList<TLRPC.User> arrayList7 = tL_feedMessages.users;
                        ArrayList<TLRPC.Chat> arrayList8 = tL_feedMessages.chats;
                        gq7Var.getMessagesController().j4(arrayList7, false);
                        gq7Var.getMessagesController().c4(arrayList8, false);
                        gq7Var.getMessagesStorage().n1(arrayList7, arrayList8, true, true);
                        TL_feed.FeedPosition feedPosition2 = tL_feedMessages.read_max_position;
                        if (feedPosition2 != null && ((feedPosition = dq7Var.t) == null || (i3 = feedPosition2.date) > (i4 = feedPosition.date) || (i3 == i4 && feedPosition2.id > feedPosition.id))) {
                            dq7Var.t = feedPosition2;
                        }
                        i = tL_feedMessages.messages.size();
                        ArrayList<TLRPC.Message> arrayList9 = tL_feedMessages.messages;
                        int size6 = arrayList9.size();
                        i2 = 0;
                        int i28 = 0;
                        while (i28 < size6) {
                            TLRPC.Message message5 = arrayList9.get(i28);
                            i28++;
                            if (gq7Var.f0(dq7Var, message5, -1)) {
                                i2++;
                            }
                        }
                        TL_feed.FeedPosition feedPosition3 = tL_feedMessages.min_position;
                        if (feedPosition3 != null) {
                            dq7Var.s = feedPosition3;
                        } else if (!tL_feedMessages.messages.isEmpty()) {
                            TLRPC.Message message6 = (TLRPC.Message) m00.g(1, tL_feedMessages.messages);
                            TL_feed.FeedPosition feedPosition4 = new TL_feed.FeedPosition();
                            dq7Var.s = feedPosition4;
                            feedPosition4.date = message6.date;
                            feedPosition4.peer = message6.peer_id;
                            feedPosition4.id = message6.id;
                        }
                    } else {
                        if (!(tLObject instanceof TL_feed.TL_feedMessagesNotModified)) {
                            dq7Var.o = true;
                        }
                        i = 0;
                        i2 = 0;
                    }
                }
                boolean z8 = dq7Var.o;
                if (!z8) {
                    if (i21 != 2) {
                        if (i21 != 0) {
                            break;
                        }
                        dq7Var.n = r0;
                    }
                    boolean z9 = true;
                    dq7Var.n = z9;
                }
                boolean z10 = z & ((z8 || dq7Var.f == null) ? false : true);
                if (z10) {
                    i5 = 0;
                    dq7Var.f.g3.O(false);
                } else {
                    i5 = 0;
                    gq7.c1(dq7Var);
                }
                if (z6 && !dq7Var.o && (cq7Var3 = dq7Var.f) != null) {
                    cq7Var3.z0(i5);
                }
                if (z10 && (cq7Var2 = dq7Var.f) != null) {
                    cq7Var2.getViewTreeObserver().addOnPreDrawListener(new fb(cq7Var2, (byte) 7));
                    cq7Var2.invalidate();
                }
                if (!z6 || (vp7Var = dq7Var.h) == null) {
                    b = 0;
                } else {
                    b = 0;
                    vp7Var.setRefreshing(false);
                }
                if (i21 == 1 && (cq7Var = dq7Var.f) != null) {
                    cq7Var.post(new mp7(gq7Var, dq7Var, b));
                }
                if (z6) {
                    gq7Var.j0(i21);
                }
                cq7 cq7Var4 = dq7Var.f;
                if (cq7Var4 != null) {
                    cq7Var4.post(new ip7(gq7Var, i21, (byte) 1));
                    return;
                }
                return;
            case 2:
                td8 td8Var = (td8) obj4;
                String str5 = (String) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                HashMap hashMap = td8Var.h;
                ArrayList arrayList10 = td8Var.f;
                ArrayList arrayList11 = td8Var.n;
                int size7 = arrayList11.size();
                int i29 = 0;
                while (true) {
                    if (i29 < size7) {
                        if (((String) arrayList11.get(i29)).equalsIgnoreCase(str5)) {
                            arrayList11.remove(i29);
                        } else {
                            i29++;
                        }
                    }
                }
                arrayList11.add(0, str5);
                while (arrayList11.size() > 20) {
                    of4.w(1, arrayList11);
                }
                td8Var.g0();
                if (i21 != td8Var.E) {
                    return;
                }
                int size8 = arrayList10.size();
                if (tLObject2 != null) {
                    TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject2;
                    td8Var.x = messages_botresults.next_offset;
                    int i30 = 0;
                    i7 = 0;
                    for (int size9 = messages_botresults.results.size(); i30 < size9; size9 = i8) {
                        TLRPC.BotInlineResult botInlineResult = messages_botresults.results.get(i30);
                        if (z6 ? "gif".equals(botInlineResult.type) : "photo".equals(botInlineResult.type)) {
                            if (!hashMap.containsKey(botInlineResult.id)) {
                                wr6 wr6Var = new wr6();
                                if (!z6) {
                                    i8 = size9;
                                    TLRPC.Photo photo2 = botInlineResult.photo;
                                    if (photo2 != null) {
                                        TLRPC.PhotoSize x = vd4.x(photo2.sizes, gl.Z0(false), false, null, false);
                                        TLRPC.PhotoSize x2 = vd4.x(botInlineResult.photo.sizes, nr7.q5, false, null, false);
                                        if (x != null) {
                                            wr6Var.E = x.w;
                                            wr6Var.F = x.h;
                                            wr6Var.L = x;
                                            wr6Var.K = botInlineResult.photo;
                                            wr6Var.G = x.size;
                                            wr6Var.M = x2;
                                            wr6Var.B = botInlineResult.id;
                                            wr6Var.H = z6;
                                            wr6Var.N = botInlineResult;
                                            HashMap hashMap2 = new HashMap();
                                            wr6Var.O = hashMap2;
                                            hashMap2.put("id", botInlineResult.id);
                                            wr6Var.O.put("query_id", String.valueOf(messages_botresults.query_id));
                                            wr6Var.O.put("bot_name", ogc.p(user));
                                            arrayList10.add(wr6Var);
                                            hashMap.put(wr6Var.B, wr6Var);
                                            i7++;
                                        }
                                    }
                                    if (botInlineResult.content == null) {
                                    }
                                } else if (botInlineResult.document != null) {
                                    for (int i31 = 0; i31 < botInlineResult.document.attributes.size(); i31++) {
                                        TLRPC.DocumentAttribute documentAttribute = botInlineResult.document.attributes.get(i31);
                                        if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                                            wr6Var.E = documentAttribute.w;
                                            wr6Var.F = documentAttribute.h;
                                            wr6Var.J = botInlineResult.document;
                                            wr6Var.G = 0;
                                            photo = botInlineResult.photo;
                                            if (photo == null) {
                                                i8 = size9;
                                                TLRPC.PhotoSize x3 = vd4.x(photo.sizes, td8Var.S, true, null, false);
                                                if (x3 != null) {
                                                    botInlineResult.document.thumbs.add(x3);
                                                    botInlineResult.document.flags |= 1;
                                                }
                                            } else {
                                                i8 = size9;
                                            }
                                            wr6Var.B = botInlineResult.id;
                                            wr6Var.H = z6;
                                            wr6Var.N = botInlineResult;
                                            HashMap hashMap22 = new HashMap();
                                            wr6Var.O = hashMap22;
                                            hashMap22.put("id", botInlineResult.id);
                                            wr6Var.O.put("query_id", String.valueOf(messages_botresults.query_id));
                                            wr6Var.O.put("bot_name", ogc.p(user));
                                            arrayList10.add(wr6Var);
                                            hashMap.put(wr6Var.B, wr6Var);
                                            i7++;
                                        }
                                    }
                                    wr6Var.J = botInlineResult.document;
                                    wr6Var.G = 0;
                                    photo = botInlineResult.photo;
                                    if (photo == null) {
                                    }
                                    wr6Var.B = botInlineResult.id;
                                    wr6Var.H = z6;
                                    wr6Var.N = botInlineResult;
                                    HashMap hashMap222 = new HashMap();
                                    wr6Var.O = hashMap222;
                                    hashMap222.put("id", botInlineResult.id);
                                    wr6Var.O.put("query_id", String.valueOf(messages_botresults.query_id));
                                    wr6Var.O.put("bot_name", ogc.p(user));
                                    arrayList10.add(wr6Var);
                                    hashMap.put(wr6Var.B, wr6Var);
                                    i7++;
                                } else {
                                    i8 = size9;
                                    if (botInlineResult.content == null) {
                                        int i32 = 0;
                                        while (true) {
                                            if (i32 < botInlineResult.content.attributes.size()) {
                                                TLRPC.DocumentAttribute documentAttribute2 = botInlineResult.content.attributes.get(i32);
                                                if (documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize) {
                                                    wr6Var.E = documentAttribute2.w;
                                                    wr6Var.F = documentAttribute2.h;
                                                } else {
                                                    i32++;
                                                }
                                            }
                                        }
                                        TLRPC.WebDocument webDocument = botInlineResult.thumb;
                                        if (webDocument != null) {
                                            wr6Var.D = webDocument.url;
                                        } else {
                                            wr6Var.D = null;
                                        }
                                        TLRPC.WebDocument webDocument2 = botInlineResult.content;
                                        wr6Var.C = webDocument2.url;
                                        wr6Var.G = z6 ? 0 : webDocument2.size;
                                        wr6Var.B = botInlineResult.id;
                                        wr6Var.H = z6;
                                        wr6Var.N = botInlineResult;
                                        HashMap hashMap2222 = new HashMap();
                                        wr6Var.O = hashMap2222;
                                        hashMap2222.put("id", botInlineResult.id);
                                        wr6Var.O.put("query_id", String.valueOf(messages_botresults.query_id));
                                        wr6Var.O.put("bot_name", ogc.p(user));
                                        arrayList10.add(wr6Var);
                                        hashMap.put(wr6Var.B, wr6Var);
                                        i7++;
                                    }
                                }
                                i30++;
                            }
                        }
                        i8 = size9;
                        i30++;
                    }
                    td8Var.s = size8 == arrayList10.size() || td8Var.x == null;
                } else {
                    i7 = 0;
                }
                td8Var.r = false;
                if (i7 != 0) {
                    td8Var.M.p(size8, i7);
                } else if (td8Var.s) {
                    z3 = true;
                    td8Var.M.s(arrayList10.size() - 1);
                    if (arrayList10.size() > 0) {
                        td8Var.O.e(false, z3);
                        return;
                    }
                    return;
                }
                z3 = true;
                if (arrayList10.size() > 0) {
                }
                break;
            case 3:
                final hn9 hn9Var = (hn9) obj4;
                Uri uri = (Uri) obj3;
                String str6 = (String) obj2;
                final xk0 xk0Var = (xk0) obj;
                try {
                    str = gl.T0(uri);
                } catch (Exception e2) {
                    ae4.g(e2, true);
                    str = null;
                }
                final boolean z11 = this.c;
                final int i33 = this.b;
                if (str == null || !pp1.t(str)) {
                    ?? context = hn9Var.getContext();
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
                                            ae4.g(e, true);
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
                                        extensionFromMimeType = z11 ? "mp4" : "jpg";
                                    }
                                    File file = new File(vd4.A(4), "rich_external_" + (-i33) + "_" + vja.p() + "." + extensionFromMimeType);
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
                                        ae4.g(e, true);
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
                if (z11) {
                    try {
                        try {
                            MediaMetadataRetriever mediaMetadataRetriever2 = new MediaMetadataRetriever();
                            try {
                                try {
                                    mediaMetadataRetriever2.setDataSource(str2);
                                    String extractMetadata = mediaMetadataRetriever2.extractMetadata(18);
                                    String extractMetadata2 = mediaMetadataRetriever2.extractMetadata(19);
                                    String extractMetadata3 = mediaMetadataRetriever2.extractMetadata(9);
                                    i10 = extractMetadata != null ? Integer.parseInt(extractMetadata) : 0;
                                    if (extractMetadata2 != null) {
                                        try {
                                            i9 = Integer.parseInt(extractMetadata2);
                                        } catch (Exception e6) {
                                            e = e6;
                                            mediaMetadataRetriever = mediaMetadataRetriever2;
                                            z4 = true;
                                            i9 = 0;
                                            ae4.g(e, z4);
                                            if (mediaMetadataRetriever != null) {
                                            }
                                            i11 = 0;
                                            if (!z11) {
                                            }
                                            intValue = 0;
                                            gl.d3(new Runnable() { // from class: hm9
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    boolean z12 = z11;
                                                    sr6 sr6Var = new sr6(i33, str2, z12 ? i11 : 0, z12, i15, i14);
                                                    sr6Var.J = i13;
                                                    sr6Var.K = intValue;
                                                    hn9 hn9Var2 = hn9.this;
                                                    xk0 xk0Var2 = xk0Var;
                                                    if (xk0Var2 == null || !hn9.F3(xk0Var2.b)) {
                                                        hn9Var2.g2(sr6Var);
                                                    } else {
                                                        hn9Var2.V1(xk0Var2, sr6Var);
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                    } else {
                                        i9 = 0;
                                    }
                                    if (extractMetadata3 != null) {
                                        try {
                                            ceil = (int) Math.ceil(Long.parseLong(extractMetadata3) / 1000.0d);
                                        } catch (Exception e7) {
                                            e = e7;
                                            mediaMetadataRetriever = mediaMetadataRetriever2;
                                            z4 = true;
                                            ae4.g(e, z4);
                                            if (mediaMetadataRetriever != null) {
                                                try {
                                                    mediaMetadataRetriever.release();
                                                } catch (Exception unused7) {
                                                }
                                            }
                                            i11 = 0;
                                            if (!z11) {
                                            }
                                            intValue = 0;
                                            gl.d3(new Runnable() { // from class: hm9
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    boolean z12 = z11;
                                                    sr6 sr6Var = new sr6(i33, str2, z12 ? i11 : 0, z12, i15, i14);
                                                    sr6Var.J = i13;
                                                    sr6Var.K = intValue;
                                                    hn9 hn9Var2 = hn9.this;
                                                    xk0 xk0Var2 = xk0Var;
                                                    if (xk0Var2 == null || !hn9.F3(xk0Var2.b)) {
                                                        hn9Var2.g2(sr6Var);
                                                    } else {
                                                        hn9Var2.V1(xk0Var2, sr6Var);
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
                                    i11 = ceil;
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
                                i9 = 0;
                                i10 = 0;
                                ae4.g(e, z4);
                                if (mediaMetadataRetriever != null) {
                                }
                                i11 = 0;
                                if (!z11) {
                                }
                                intValue = 0;
                                gl.d3(new Runnable() { // from class: hm9
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        boolean z12 = z11;
                                        sr6 sr6Var = new sr6(i33, str2, z12 ? i11 : 0, z12, i15, i14);
                                        sr6Var.J = i13;
                                        sr6Var.K = intValue;
                                        hn9 hn9Var2 = hn9.this;
                                        xk0 xk0Var2 = xk0Var;
                                        if (xk0Var2 == null || !hn9.F3(xk0Var2.b)) {
                                            hn9Var2.g2(sr6Var);
                                        } else {
                                            hn9Var2.V1(xk0Var2, sr6Var);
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
                    if (!z11) {
                        try {
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inJustDecodeBounds = true;
                            BitmapFactory.decodeFile(str2, options);
                            i10 = options.outWidth;
                            i9 = options.outHeight;
                        } catch (Exception e10) {
                            ae4.g(e10, true);
                        }
                        try {
                            O0 = gl.O0(str2);
                            i12 = ((Integer) O0.first).intValue();
                        } catch (Exception e11) {
                            e = e11;
                            i12 = 0;
                        }
                        try {
                            intValue = ((Integer) O0.second).intValue();
                            i13 = i12;
                            i14 = i9;
                            i15 = i10;
                        } catch (Exception e12) {
                            e = e12;
                            ae4.g(e, true);
                            i13 = i12;
                            i14 = i9;
                            i15 = i10;
                            intValue = 0;
                            gl.d3(new Runnable() { // from class: hm9
                                @Override // java.lang.Runnable
                                public final void run() {
                                    boolean z12 = z11;
                                    sr6 sr6Var = new sr6(i33, str2, z12 ? i11 : 0, z12, i15, i14);
                                    sr6Var.J = i13;
                                    sr6Var.K = intValue;
                                    hn9 hn9Var2 = hn9.this;
                                    xk0 xk0Var2 = xk0Var;
                                    if (xk0Var2 == null || !hn9.F3(xk0Var2.b)) {
                                        hn9Var2.g2(sr6Var);
                                    } else {
                                        hn9Var2.V1(xk0Var2, sr6Var);
                                    }
                                }
                            });
                            return;
                        }
                        gl.d3(new Runnable() { // from class: hm9
                            @Override // java.lang.Runnable
                            public final void run() {
                                boolean z12 = z11;
                                sr6 sr6Var = new sr6(i33, str2, z12 ? i11 : 0, z12, i15, i14);
                                sr6Var.J = i13;
                                sr6Var.K = intValue;
                                hn9 hn9Var2 = hn9.this;
                                xk0 xk0Var2 = xk0Var;
                                if (xk0Var2 == null || !hn9.F3(xk0Var2.b)) {
                                    hn9Var2.g2(sr6Var);
                                } else {
                                    hn9Var2.V1(xk0Var2, sr6Var);
                                }
                            }
                        });
                        return;
                    }
                    i14 = i9;
                    i15 = i10;
                    i13 = 0;
                    intValue = 0;
                    gl.d3(new Runnable() { // from class: hm9
                        @Override // java.lang.Runnable
                        public final void run() {
                            boolean z12 = z11;
                            sr6 sr6Var = new sr6(i33, str2, z12 ? i11 : 0, z12, i15, i14);
                            sr6Var.J = i13;
                            sr6Var.K = intValue;
                            hn9 hn9Var2 = hn9.this;
                            xk0 xk0Var2 = xk0Var;
                            if (xk0Var2 == null || !hn9.F3(xk0Var2.b)) {
                                hn9Var2.g2(sr6Var);
                            } else {
                                hn9Var2.V1(xk0Var2, sr6Var);
                            }
                        }
                    });
                    return;
                }
                i9 = 0;
                i10 = 0;
                i11 = 0;
                if (!z11) {
                }
                intValue = 0;
                gl.d3(new Runnable() { // from class: hm9
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z12 = z11;
                        sr6 sr6Var = new sr6(i33, str2, z12 ? i11 : 0, z12, i15, i14);
                        sr6Var.J = i13;
                        sr6Var.K = intValue;
                        hn9 hn9Var2 = hn9.this;
                        xk0 xk0Var2 = xk0Var;
                        if (xk0Var2 == null || !hn9.F3(xk0Var2.b)) {
                            hn9Var2.g2(sr6Var);
                        } else {
                            hn9Var2.V1(xk0Var2, sr6Var);
                        }
                    }
                });
                return;
            case 4:
                nca ncaVar = (nca) obj4;
                TLObject tLObject3 = (TLObject) obj3;
                yba ybaVar = (yba) obj2;
                ArrayList arrayList12 = (ArrayList) obj;
                if (tLObject3 instanceof TLRPC.TL_messages_sendMultiMedia) {
                    TLRPC.TL_messages_sendMultiMedia tL_messages_sendMultiMedia = (TLRPC.TL_messages_sendMultiMedia) tLObject3;
                    int size10 = tL_messages_sendMultiMedia.multi_media.size();
                    z5 = false;
                    while (i17 < size10) {
                        if (i21 >= 0) {
                            i17 = i21 != i17 ? i17 + 1 : 0;
                            ncaVar.h0(((a87) arrayList12.get(i17)).e1(), z6);
                            tL_inputSingleMedia = tL_messages_sendMultiMedia.multi_media.get(i17);
                            inputMedia3 = tL_inputSingleMedia.media;
                            if (!(inputMedia3 instanceof TLRPC.TL_inputMediaPhoto)) {
                                tL_inputSingleMedia.media = (TLRPC.InputMedia) ybaVar.A.get(i17);
                            } else if (inputMedia3 instanceof TLRPC.TL_inputMediaDocument) {
                                tL_inputSingleMedia.media = (TLRPC.InputMedia) ybaVar.A.get(i17);
                            }
                            ybaVar.o = (sjc) ybaVar.w.get(i17);
                            ybaVar.l = (String) ybaVar.v.get(i17);
                            TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) ybaVar.u.get(i17);
                            ybaVar.g = photoSize;
                            ybaVar.p = true;
                            if (tL_inputSingleMedia.media.file != null || photoSize != null) {
                                z5 = true;
                            }
                            ncaVar.L(ybaVar, i17);
                        } else {
                            if (ybaVar.y.get(i17) == null) {
                            }
                            ncaVar.h0(((a87) arrayList12.get(i17)).e1(), z6);
                            tL_inputSingleMedia = tL_messages_sendMultiMedia.multi_media.get(i17);
                            inputMedia3 = tL_inputSingleMedia.media;
                            if (!(inputMedia3 instanceof TLRPC.TL_inputMediaPhoto)) {
                            }
                            ybaVar.o = (sjc) ybaVar.w.get(i17);
                            ybaVar.l = (String) ybaVar.v.get(i17);
                            TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) ybaVar.u.get(i17);
                            ybaVar.g = photoSize2;
                            ybaVar.p = true;
                            if (tL_inputSingleMedia.media.file != null) {
                            }
                            z5 = true;
                            ncaVar.L(ybaVar, i17);
                        }
                    }
                } else if (tLObject3 instanceof TLRPC.TL_messages_sendMedia) {
                    TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia = (TLRPC.TL_inputMediaPaidMedia) ((TLRPC.TL_messages_sendMedia) tLObject3).media;
                    int size11 = tL_inputMediaPaidMedia.extended_media.size();
                    boolean z12 = false;
                    while (i16 < size11) {
                        if (i21 >= 0) {
                            i16 = i21 != i16 ? i16 + 1 : 0;
                            ncaVar.h0(((a87) arrayList12.get(i16)).e1(), z6);
                            inputMedia = tL_inputMediaPaidMedia.extended_media.get(i16);
                            if (inputMedia instanceof TLRPC.TL_inputMediaPhoto) {
                                if (inputMedia instanceof TLRPC.TL_inputMediaDocument) {
                                    ArrayList<TLRPC.InputMedia> arrayList13 = tL_inputMediaPaidMedia.extended_media;
                                    inputMedia2 = (TLRPC.InputMedia) ybaVar.A.get(i16);
                                    arrayList13.set(i16, inputMedia2);
                                }
                                ybaVar.o = (sjc) ybaVar.w.get(i16);
                                ybaVar.l = (String) ybaVar.v.get(i16);
                                TLRPC.PhotoSize photoSize3 = (TLRPC.PhotoSize) ybaVar.u.get(i16);
                                ybaVar.g = photoSize3;
                                ybaVar.p = true;
                                if (inputMedia.file != null || photoSize3 != null) {
                                    z12 = true;
                                }
                                ncaVar.L(ybaVar, i16);
                            } else {
                                ArrayList<TLRPC.InputMedia> arrayList14 = tL_inputMediaPaidMedia.extended_media;
                                inputMedia2 = (TLRPC.InputMedia) ybaVar.A.get(i16);
                                arrayList14.set(i16, inputMedia2);
                            }
                            inputMedia = inputMedia2;
                            ybaVar.o = (sjc) ybaVar.w.get(i16);
                            ybaVar.l = (String) ybaVar.v.get(i16);
                            TLRPC.PhotoSize photoSize32 = (TLRPC.PhotoSize) ybaVar.u.get(i16);
                            ybaVar.g = photoSize32;
                            ybaVar.p = true;
                            if (inputMedia.file != null) {
                            }
                            z12 = true;
                            ncaVar.L(ybaVar, i16);
                        } else {
                            if (ybaVar.y.get(i16) == null) {
                            }
                            ncaVar.h0(((a87) arrayList12.get(i16)).e1(), z6);
                            inputMedia = tL_inputMediaPaidMedia.extended_media.get(i16);
                            if (inputMedia instanceof TLRPC.TL_inputMediaPhoto) {
                            }
                            inputMedia = inputMedia2;
                            ybaVar.o = (sjc) ybaVar.w.get(i16);
                            ybaVar.l = (String) ybaVar.v.get(i16);
                            TLRPC.PhotoSize photoSize322 = (TLRPC.PhotoSize) ybaVar.u.get(i16);
                            ybaVar.g = photoSize322;
                            ybaVar.p = true;
                            if (inputMedia.file != null) {
                            }
                            z12 = true;
                            ncaVar.L(ybaVar, i16);
                        }
                    }
                    z5 = z12;
                } else {
                    z5 = false;
                }
                if (z5) {
                    return;
                }
                for (int i34 = 0; i34 < arrayList12.size(); i34++) {
                    TLRPC.Message message7 = ((a87) arrayList12.get(i34)).k;
                    ncaVar.getMessagesStorage().N0(z6 ? 1 : 0, message7);
                    message7.send_state = 2;
                    message7.errorAllowedPriceStars = 0L;
                    message7.errorNewPriceStars = 0L;
                    ncaVar.getNotificationCenter().k(23, Integer.valueOf(message7.id));
                    ncaVar.c0(message7.id);
                    ncaVar.h0(message7.id, z6);
                }
                return;
            case 5:
                ksa ksaVar = (ksa) obj4;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj3;
                a87 a87Var = (a87) obj2;
                yc2 yc2Var2 = (yc2) obj;
                RLottieNative[] rLottieNativeArr = ksaVar.g1;
                RLottieNative[] rLottieNativeArr2 = ksaVar.j1;
                int[] iArr = ksaVar.e;
                if (ksaVar.X0) {
                    gl.d3(new isa(ksaVar, (byte) 0));
                    return;
                }
                int i35 = 0;
                boolean z13 = false;
                while (true) {
                    int length = rLottieNativeArr2.length + 2;
                    int i36 = this.b;
                    if (i35 >= length) {
                        yc2 yc2Var3 = yc2Var2;
                        if (z13) {
                            gl.d3(new isa(ksaVar, (byte) 1));
                            return;
                        } else {
                            gl.d3(new dt1(ksaVar, z6, i36, yc2Var3));
                            return;
                        }
                    }
                    if (i35 <= 2) {
                        if (rLottieNativeArr2[i35] == null) {
                            if (i35 == 0) {
                                int i37 = ksaVar.c1;
                                if (i37 == r3) {
                                    i19 = 5;
                                } else if (i37 == 2) {
                                    i19 = 6;
                                } else {
                                    if (i37 == 3) {
                                        i18 = i20;
                                        i19 = 7;
                                    } else if (i37 == i20) {
                                        i19 = i20;
                                        i18 = i19;
                                    } else {
                                        i19 = 3;
                                    }
                                    TLRPC.Document document = tL_messages_stickerSet2.documents.get(i19);
                                    vd4.H(bgc.t0);
                                    w2 = gl.w2(vd4.L(document, null, r3, r3), 0);
                                    if (TextUtils.isEmpty(w2)) {
                                        tL_messages_stickerSet = tL_messages_stickerSet2;
                                        yc2Var = yc2Var2;
                                        RLottieNative b3 = RLottieNative.b(w2, iArr, null, null);
                                        if (i35 <= 2) {
                                            rLottieNativeArr2[i35] = b3;
                                            ksaVar.k1[i35] = iArr[0];
                                        } else {
                                            rLottieNativeArr[i35 == 3 ? 0 : i18] = b3;
                                            ksaVar.h1[i35 == 3 ? 0 : i18] = iArr[0];
                                        }
                                    } else {
                                        tL_messages_stickerSet = tL_messages_stickerSet2;
                                        jsa jsaVar = new jsa(document, i36, a87Var, yc2Var2, tL_messages_stickerSet, (byte) 0);
                                        yc2Var = yc2Var2;
                                        gl.d3(jsaVar);
                                        z13 = true;
                                    }
                                }
                                i18 = i20;
                                TLRPC.Document document2 = tL_messages_stickerSet2.documents.get(i19);
                                vd4.H(bgc.t0);
                                w2 = gl.w2(vd4.L(document2, null, r3, r3), 0);
                                if (TextUtils.isEmpty(w2)) {
                                }
                            } else if (i35 == r3) {
                                int i38 = ksaVar.d1;
                                if (i38 == r3) {
                                    i19 = 11;
                                } else if (i38 == 2) {
                                    i19 = 12;
                                } else if (i38 == 3) {
                                    i19 = 13;
                                } else if (i38 == i20) {
                                    i19 = 10;
                                } else {
                                    i18 = i20;
                                    i19 = 9;
                                    TLRPC.Document document22 = tL_messages_stickerSet2.documents.get(i19);
                                    vd4.H(bgc.t0);
                                    w2 = gl.w2(vd4.L(document22, null, r3, r3), 0);
                                    if (TextUtils.isEmpty(w2)) {
                                    }
                                }
                                i18 = i20;
                                TLRPC.Document document222 = tL_messages_stickerSet2.documents.get(i19);
                                vd4.H(bgc.t0);
                                w2 = gl.w2(vd4.L(document222, null, r3, r3), 0);
                                if (TextUtils.isEmpty(w2)) {
                                }
                            } else {
                                int i39 = ksaVar.e1;
                                if (i39 == r3) {
                                    i19 = 17;
                                } else {
                                    if (i39 == 2) {
                                        i18 = i20;
                                        i19 = 18;
                                    } else if (i39 == 3) {
                                        i18 = i20;
                                        i19 = 19;
                                    } else {
                                        i19 = i39 == i20 ? 16 : 15;
                                    }
                                    TLRPC.Document document2222 = tL_messages_stickerSet2.documents.get(i19);
                                    vd4.H(bgc.t0);
                                    w2 = gl.w2(vd4.L(document2222, null, r3, r3), 0);
                                    if (TextUtils.isEmpty(w2)) {
                                    }
                                }
                                i18 = i20;
                                TLRPC.Document document22222 = tL_messages_stickerSet2.documents.get(i19);
                                vd4.H(bgc.t0);
                                w2 = gl.w2(vd4.L(document22222, null, r3, r3), 0);
                                if (TextUtils.isEmpty(w2)) {
                                }
                            }
                        }
                        tL_messages_stickerSet = tL_messages_stickerSet2;
                        i18 = i20;
                        yc2Var = yc2Var2;
                    } else {
                        if (rLottieNativeArr[i35] == null) {
                            if (i35 == 3) {
                                i19 = r3;
                                i18 = i20;
                                TLRPC.Document document222222 = tL_messages_stickerSet2.documents.get(i19);
                                vd4.H(bgc.t0);
                                w2 = gl.w2(vd4.L(document222222, null, r3, r3), 0);
                                if (TextUtils.isEmpty(w2)) {
                                }
                            } else {
                                i18 = i20;
                                i19 = 2;
                                TLRPC.Document document2222222 = tL_messages_stickerSet2.documents.get(i19);
                                vd4.H(bgc.t0);
                                w2 = gl.w2(vd4.L(document2222222, null, r3, r3), 0);
                                if (TextUtils.isEmpty(w2)) {
                                }
                            }
                        }
                        tL_messages_stickerSet = tL_messages_stickerSet2;
                        i18 = i20;
                        yc2Var = yc2Var2;
                    }
                    i35++;
                    yc2Var2 = yc2Var;
                    tL_messages_stickerSet2 = tL_messages_stickerSet;
                    i20 = i18;
                    r3 = true;
                }
            default:
                dqc.a = 0L;
                dqc.g((Activity) obj4, this.b, (TLRPC.InputGroupCall) obj3, this.c, (TLRPC.GroupCall) obj2, (HashSet) obj);
                return;
        }
    }

    public /* synthetic */ g55(Activity activity, int i, TLRPC.InputGroupCall inputGroupCall, boolean z, TLRPC.GroupCall groupCall, HashSet hashSet) {
        this.a = (byte) 6;
        this.d = activity;
        this.b = i;
        this.e = inputGroupCall;
        this.c = z;
        this.f = groupCall;
        this.h = hashSet;
    }

    public /* synthetic */ g55(Object obj, TLObject tLObject, int i, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = tLObject;
        this.b = i;
        this.f = obj2;
        this.h = obj3;
        this.c = z;
    }

    public /* synthetic */ g55(e eVar, Object obj, int i, Object obj2, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.d = eVar;
        this.e = obj;
        this.b = i;
        this.f = obj2;
        this.c = z;
        this.h = tLObject;
    }

    public /* synthetic */ g55(c cVar, boolean z, s55 s55Var, TL_wallet.proofChallenge proofchallenge, int i, lhc lhcVar) {
        this.a = (byte) 0;
        this.d = cVar;
        this.c = z;
        this.e = s55Var;
        this.f = proofchallenge;
        this.b = i;
        this.h = lhcVar;
    }
}
