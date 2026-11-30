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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i45 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ i45(em9 em9Var, Uri uri, boolean z, String str, int i, mk0 mk0Var) {
        this.a = (byte) 3;
        this.d = em9Var;
        this.e = uri;
        this.c = z;
        this.f = str;
        this.b = i;
        this.h = mk0Var;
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
        ap7 ap7Var;
        ya4 ya4Var;
        ap7 ap7Var2;
        ap7 ap7Var3;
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
        fc2 fc2Var;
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
                u45 u45Var = (u45) obj3;
                TL_wallet.proofChallenge proofchallenge = (TL_wallet.proofChallenge) obj2;
                ggc ggcVar = (ggc) obj;
                try {
                    try {
                        String str3 = proofchallenge.domain;
                        WalletEngine2.ImportedWalletProof createImportProof = z6 ? WalletEngine2.createImportProof(u45Var, str3, proofchallenge.payload, i21) : WalletEngine2.createOwnershipProof(u45Var, str3, proofchallenge.payload, i21);
                        u45Var.close();
                        importedWalletProof = createImportProof;
                        e = null;
                    } catch (Exception e) {
                        e = e;
                        c.n("createImportProof", e);
                        u45Var.close();
                        importedWalletProof = null;
                    }
                    hl.d3(new uf4(cVar, importedWalletProof, e, ggcVar));
                    return;
                } catch (Throwable th) {
                    u45Var.close();
                    throw th;
                }
            case 1:
                ep7 ep7Var = (ep7) obj4;
                bp7 bp7Var = (bp7) obj3;
                String str4 = (String) obj2;
                TLObject tLObject = (TLObject) obj;
                if (ep7Var.h) {
                    return;
                }
                bp7Var.k = false;
                ArrayList arrayList = bp7Var.a;
                if (bp7Var.o) {
                    bp7Var.o = false;
                    ep7Var.I0(i21, true);
                    return;
                }
                if (i21 == 2 && !str4.equals(ep7Var.Q)) {
                    if (TextUtils.isEmpty(ep7Var.Q) || ep7Var.R != null) {
                        ep7.a1(bp7Var);
                        return;
                    } else {
                        ep7Var.I0(i21, true);
                        return;
                    }
                }
                boolean z7 = z6 || !bp7Var.l;
                bp7Var.l = true;
                bp7Var.p = false;
                if (z6 && ((tLObject instanceof TL_feed.ForYouFeed) || (tLObject instanceof TL_feed.TL_feedMessages))) {
                    arrayList.clear();
                    bp7Var.b.clear();
                    bp7Var.c.clear();
                    bp7Var.d.clear();
                    bp7Var.e.clear();
                    bp7Var.i = null;
                    bp7Var.j = Utilities.b.nextInt(3);
                    bp7Var.r = null;
                    bp7Var.m = false;
                    bp7Var.u.clear();
                    gp7 e0 = ep7Var.e0(i21);
                    if (e0 != null) {
                        e0.d.clear();
                    }
                }
                if (tLObject instanceof TL_feed.ForYouFeed) {
                    TL_feed.ForYouFeed forYouFeed = (TL_feed.ForYouFeed) tLObject;
                    Long valueOf = (forYouFeed.flags & 1) != 0 ? Long.valueOf(forYouFeed.recommendation_id) : null;
                    ArrayList<TLRPC.User> arrayList2 = forYouFeed.users;
                    ArrayList<TLRPC.Chat> arrayList3 = forYouFeed.chats;
                    ep7Var.getMessagesController().j4(arrayList2, false);
                    ep7Var.getMessagesController().c4(arrayList3, false);
                    ep7Var.getMessagesStorage().n1(arrayList2, arrayList3, true, true);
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
                            ep7.h0(bp7Var, Collections.singletonList(tL_feedItemMessage.message), new hb4(valueOf, i22, "preview"));
                            if (ep7Var.f0(bp7Var, tL_feedItemMessage.message, -1)) {
                                i23++;
                            }
                            l = valueOf;
                        } else {
                            z2 = z7;
                            if (feedItem2 instanceof TL_feed.TL_feedItemMessageGroup) {
                                ArrayList<TLRPC.Message> arrayList5 = ((TL_feed.TL_feedItemMessageGroup) feedItem2).messages;
                                if (arrayList5 != null) {
                                    i22++;
                                    ep7.h0(bp7Var, arrayList5, new hb4(valueOf, i22, "preview"));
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
                                if (ep7Var.f0(bp7Var, message, i6)) {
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
                                            ep7Var.f0(bp7Var, message4, -1);
                                        }
                                        arrayList5 = arrayList6;
                                    }
                                }
                            } else {
                                l = valueOf;
                                if ((feedItem2 instanceof TL_feed.TL_feedItemInterestCategories) && i21 == 0 && !ep7Var.s) {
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
                        ep7Var.getMessagesController().j4(arrayList7, false);
                        ep7Var.getMessagesController().c4(arrayList8, false);
                        ep7Var.getMessagesStorage().n1(arrayList7, arrayList8, true, true);
                        TL_feed.FeedPosition feedPosition2 = tL_feedMessages.read_max_position;
                        if (feedPosition2 != null && ((feedPosition = bp7Var.s) == null || (i3 = feedPosition2.date) > (i4 = feedPosition.date) || (i3 == i4 && feedPosition2.id > feedPosition.id))) {
                            bp7Var.s = feedPosition2;
                        }
                        i = tL_feedMessages.messages.size();
                        ArrayList<TLRPC.Message> arrayList9 = tL_feedMessages.messages;
                        int size6 = arrayList9.size();
                        i2 = 0;
                        int i28 = 0;
                        while (i28 < size6) {
                            TLRPC.Message message5 = arrayList9.get(i28);
                            i28++;
                            if (ep7Var.f0(bp7Var, message5, -1)) {
                                i2++;
                            }
                        }
                        TL_feed.FeedPosition feedPosition3 = tL_feedMessages.min_position;
                        if (feedPosition3 != null) {
                            bp7Var.r = feedPosition3;
                        } else if (!tL_feedMessages.messages.isEmpty()) {
                            TLRPC.Message message6 = (TLRPC.Message) b00.g(1, tL_feedMessages.messages);
                            TL_feed.FeedPosition feedPosition4 = new TL_feed.FeedPosition();
                            bp7Var.r = feedPosition4;
                            feedPosition4.date = message6.date;
                            feedPosition4.peer = message6.peer_id;
                            feedPosition4.id = message6.id;
                        }
                    } else {
                        if (!(tLObject instanceof TL_feed.TL_feedMessagesNotModified)) {
                            bp7Var.n = true;
                        }
                        i = 0;
                        i2 = 0;
                    }
                }
                boolean z8 = bp7Var.n;
                if (!z8) {
                    if (i21 != 2) {
                        if (i21 != 0) {
                            break;
                        }
                        bp7Var.m = r0;
                    }
                    boolean z9 = true;
                    bp7Var.m = z9;
                }
                boolean z10 = z & ((z8 || bp7Var.f == null) ? false : true);
                if (z10) {
                    i5 = 0;
                    bp7Var.f.g3.O(false);
                } else {
                    i5 = 0;
                    ep7.a1(bp7Var);
                }
                if (z6 && !bp7Var.n && (ap7Var3 = bp7Var.f) != null) {
                    ap7Var3.y0(i5);
                }
                if (z10 && (ap7Var2 = bp7Var.f) != null) {
                    ap7Var2.getViewTreeObserver().addOnPreDrawListener(new gb(ap7Var2, (byte) 7));
                    ap7Var2.invalidate();
                }
                if (!z6 || (ya4Var = bp7Var.h) == null) {
                    b = 0;
                } else {
                    b = 0;
                    ya4Var.setRefreshing(false);
                }
                if (i21 == 1 && (ap7Var = bp7Var.f) != null) {
                    ap7Var.post(new mo7(ep7Var, bp7Var, b));
                }
                if (z6) {
                    ep7Var.j0(i21);
                }
                ap7 ap7Var4 = bp7Var.f;
                if (ap7Var4 != null) {
                    ap7Var4.post(new io7(ep7Var, i21, (byte) 1));
                    return;
                }
                return;
            case 2:
                qc8 qc8Var = (qc8) obj4;
                String str5 = (String) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                HashMap hashMap = qc8Var.h;
                ArrayList arrayList10 = qc8Var.f;
                ArrayList arrayList11 = qc8Var.n;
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
                    se4.w(1, arrayList11);
                }
                qc8Var.g0();
                if (i21 != qc8Var.E) {
                    return;
                }
                int size8 = arrayList10.size();
                if (tLObject2 != null) {
                    TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject2;
                    qc8Var.x = messages_botresults.next_offset;
                    int i30 = 0;
                    i7 = 0;
                    for (int size9 = messages_botresults.results.size(); i30 < size9; size9 = i8) {
                        TLRPC.BotInlineResult botInlineResult = messages_botresults.results.get(i30);
                        if (z6 ? "gif".equals(botInlineResult.type) : "photo".equals(botInlineResult.type)) {
                            if (!hashMap.containsKey(botInlineResult.id)) {
                                yq6 yq6Var = new yq6();
                                if (!z6) {
                                    i8 = size9;
                                    TLRPC.Photo photo2 = botInlineResult.photo;
                                    if (photo2 != null) {
                                        TLRPC.PhotoSize x = zc4.x(photo2.sizes, hl.Z0(false), false, null, false);
                                        TLRPC.PhotoSize x2 = zc4.x(botInlineResult.photo.sizes, lq7.q5, false, null, false);
                                        if (x != null) {
                                            yq6Var.E = x.w;
                                            yq6Var.F = x.h;
                                            yq6Var.L = x;
                                            yq6Var.K = botInlineResult.photo;
                                            yq6Var.G = x.size;
                                            yq6Var.M = x2;
                                            yq6Var.B = botInlineResult.id;
                                            yq6Var.H = z6;
                                            yq6Var.N = botInlineResult;
                                            HashMap hashMap2 = new HashMap();
                                            yq6Var.O = hashMap2;
                                            hashMap2.put("id", botInlineResult.id);
                                            yq6Var.O.put("query_id", String.valueOf(messages_botresults.query_id));
                                            yq6Var.O.put("bot_name", jfc.p(user));
                                            arrayList10.add(yq6Var);
                                            hashMap.put(yq6Var.B, yq6Var);
                                            i7++;
                                        }
                                    }
                                    if (botInlineResult.content == null) {
                                    }
                                } else if (botInlineResult.document != null) {
                                    for (int i31 = 0; i31 < botInlineResult.document.attributes.size(); i31++) {
                                        TLRPC.DocumentAttribute documentAttribute = botInlineResult.document.attributes.get(i31);
                                        if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                                            yq6Var.E = documentAttribute.w;
                                            yq6Var.F = documentAttribute.h;
                                            yq6Var.J = botInlineResult.document;
                                            yq6Var.G = 0;
                                            photo = botInlineResult.photo;
                                            if (photo == null) {
                                                i8 = size9;
                                                TLRPC.PhotoSize x3 = zc4.x(photo.sizes, qc8Var.S, true, null, false);
                                                if (x3 != null) {
                                                    botInlineResult.document.thumbs.add(x3);
                                                    botInlineResult.document.flags |= 1;
                                                }
                                            } else {
                                                i8 = size9;
                                            }
                                            yq6Var.B = botInlineResult.id;
                                            yq6Var.H = z6;
                                            yq6Var.N = botInlineResult;
                                            HashMap hashMap22 = new HashMap();
                                            yq6Var.O = hashMap22;
                                            hashMap22.put("id", botInlineResult.id);
                                            yq6Var.O.put("query_id", String.valueOf(messages_botresults.query_id));
                                            yq6Var.O.put("bot_name", jfc.p(user));
                                            arrayList10.add(yq6Var);
                                            hashMap.put(yq6Var.B, yq6Var);
                                            i7++;
                                        }
                                    }
                                    yq6Var.J = botInlineResult.document;
                                    yq6Var.G = 0;
                                    photo = botInlineResult.photo;
                                    if (photo == null) {
                                    }
                                    yq6Var.B = botInlineResult.id;
                                    yq6Var.H = z6;
                                    yq6Var.N = botInlineResult;
                                    HashMap hashMap222 = new HashMap();
                                    yq6Var.O = hashMap222;
                                    hashMap222.put("id", botInlineResult.id);
                                    yq6Var.O.put("query_id", String.valueOf(messages_botresults.query_id));
                                    yq6Var.O.put("bot_name", jfc.p(user));
                                    arrayList10.add(yq6Var);
                                    hashMap.put(yq6Var.B, yq6Var);
                                    i7++;
                                } else {
                                    i8 = size9;
                                    if (botInlineResult.content == null) {
                                        int i32 = 0;
                                        while (true) {
                                            if (i32 < botInlineResult.content.attributes.size()) {
                                                TLRPC.DocumentAttribute documentAttribute2 = botInlineResult.content.attributes.get(i32);
                                                if (documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize) {
                                                    yq6Var.E = documentAttribute2.w;
                                                    yq6Var.F = documentAttribute2.h;
                                                } else {
                                                    i32++;
                                                }
                                            }
                                        }
                                        TLRPC.WebDocument webDocument = botInlineResult.thumb;
                                        if (webDocument != null) {
                                            yq6Var.D = webDocument.url;
                                        } else {
                                            yq6Var.D = null;
                                        }
                                        TLRPC.WebDocument webDocument2 = botInlineResult.content;
                                        yq6Var.C = webDocument2.url;
                                        yq6Var.G = z6 ? 0 : webDocument2.size;
                                        yq6Var.B = botInlineResult.id;
                                        yq6Var.H = z6;
                                        yq6Var.N = botInlineResult;
                                        HashMap hashMap2222 = new HashMap();
                                        yq6Var.O = hashMap2222;
                                        hashMap2222.put("id", botInlineResult.id);
                                        yq6Var.O.put("query_id", String.valueOf(messages_botresults.query_id));
                                        yq6Var.O.put("bot_name", jfc.p(user));
                                        arrayList10.add(yq6Var);
                                        hashMap.put(yq6Var.B, yq6Var);
                                        i7++;
                                    }
                                }
                                i30++;
                            }
                        }
                        i8 = size9;
                        i30++;
                    }
                    qc8Var.s = size8 == arrayList10.size() || qc8Var.x == null;
                } else {
                    i7 = 0;
                }
                qc8Var.r = false;
                if (i7 != 0) {
                    qc8Var.M.p(size8, i7);
                } else if (qc8Var.s) {
                    z3 = true;
                    qc8Var.M.s(arrayList10.size() - 1);
                    if (arrayList10.size() > 0) {
                        qc8Var.O.e(false, z3);
                        return;
                    }
                    return;
                }
                z3 = true;
                if (arrayList10.size() > 0) {
                }
                break;
            case 3:
                final em9 em9Var = (em9) obj4;
                Uri uri = (Uri) obj3;
                String str6 = (String) obj2;
                final mk0 mk0Var = (mk0) obj;
                try {
                    str = hl.T0(uri);
                } catch (Exception e2) {
                    ed4.g(e2, true);
                    str = null;
                }
                final boolean z11 = this.c;
                final int i33 = this.b;
                if (str == null || !dp1.t(str)) {
                    ?? context = em9Var.getContext();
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
                                            ed4.g(e, true);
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
                                    File file = new File(zc4.A(4), "rich_external_" + (-i33) + "_" + qia.p() + "." + extensionFromMimeType);
                                    fileOutputStream = new FileOutputStream(file);
                                    try {
                                        hl.D(context, fileOutputStream);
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
                                        ed4.g(e, true);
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
                if (str2 == null || !dp1.t(str2)) {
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
                                            ed4.g(e, z4);
                                            if (mediaMetadataRetriever != null) {
                                            }
                                            i11 = 0;
                                            if (!z11) {
                                            }
                                            intValue = 0;
                                            hl.d3(new Runnable() { // from class: el9
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    boolean z12 = z11;
                                                    uq6 uq6Var = new uq6(i33, str2, z12 ? i11 : 0, z12, i15, i14);
                                                    uq6Var.J = i13;
                                                    uq6Var.K = intValue;
                                                    em9 em9Var2 = em9.this;
                                                    mk0 mk0Var2 = mk0Var;
                                                    if (mk0Var2 == null || !em9.C3(mk0Var2.b)) {
                                                        em9Var2.d2(uq6Var);
                                                    } else {
                                                        em9Var2.S1(mk0Var2, uq6Var);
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
                                            ed4.g(e, z4);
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
                                            hl.d3(new Runnable() { // from class: el9
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    boolean z12 = z11;
                                                    uq6 uq6Var = new uq6(i33, str2, z12 ? i11 : 0, z12, i15, i14);
                                                    uq6Var.J = i13;
                                                    uq6Var.K = intValue;
                                                    em9 em9Var2 = em9.this;
                                                    mk0 mk0Var2 = mk0Var;
                                                    if (mk0Var2 == null || !em9.C3(mk0Var2.b)) {
                                                        em9Var2.d2(uq6Var);
                                                    } else {
                                                        em9Var2.S1(mk0Var2, uq6Var);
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
                                ed4.g(e, z4);
                                if (mediaMetadataRetriever != null) {
                                }
                                i11 = 0;
                                if (!z11) {
                                }
                                intValue = 0;
                                hl.d3(new Runnable() { // from class: el9
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        boolean z12 = z11;
                                        uq6 uq6Var = new uq6(i33, str2, z12 ? i11 : 0, z12, i15, i14);
                                        uq6Var.J = i13;
                                        uq6Var.K = intValue;
                                        em9 em9Var2 = em9.this;
                                        mk0 mk0Var2 = mk0Var;
                                        if (mk0Var2 == null || !em9.C3(mk0Var2.b)) {
                                            em9Var2.d2(uq6Var);
                                        } else {
                                            em9Var2.S1(mk0Var2, uq6Var);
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
                            ed4.g(e10, true);
                        }
                        try {
                            O0 = hl.O0(str2);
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
                            ed4.g(e, true);
                            i13 = i12;
                            i14 = i9;
                            i15 = i10;
                            intValue = 0;
                            hl.d3(new Runnable() { // from class: el9
                                @Override // java.lang.Runnable
                                public final void run() {
                                    boolean z12 = z11;
                                    uq6 uq6Var = new uq6(i33, str2, z12 ? i11 : 0, z12, i15, i14);
                                    uq6Var.J = i13;
                                    uq6Var.K = intValue;
                                    em9 em9Var2 = em9.this;
                                    mk0 mk0Var2 = mk0Var;
                                    if (mk0Var2 == null || !em9.C3(mk0Var2.b)) {
                                        em9Var2.d2(uq6Var);
                                    } else {
                                        em9Var2.S1(mk0Var2, uq6Var);
                                    }
                                }
                            });
                            return;
                        }
                        hl.d3(new Runnable() { // from class: el9
                            @Override // java.lang.Runnable
                            public final void run() {
                                boolean z12 = z11;
                                uq6 uq6Var = new uq6(i33, str2, z12 ? i11 : 0, z12, i15, i14);
                                uq6Var.J = i13;
                                uq6Var.K = intValue;
                                em9 em9Var2 = em9.this;
                                mk0 mk0Var2 = mk0Var;
                                if (mk0Var2 == null || !em9.C3(mk0Var2.b)) {
                                    em9Var2.d2(uq6Var);
                                } else {
                                    em9Var2.S1(mk0Var2, uq6Var);
                                }
                            }
                        });
                        return;
                    }
                    i14 = i9;
                    i15 = i10;
                    i13 = 0;
                    intValue = 0;
                    hl.d3(new Runnable() { // from class: el9
                        @Override // java.lang.Runnable
                        public final void run() {
                            boolean z12 = z11;
                            uq6 uq6Var = new uq6(i33, str2, z12 ? i11 : 0, z12, i15, i14);
                            uq6Var.J = i13;
                            uq6Var.K = intValue;
                            em9 em9Var2 = em9.this;
                            mk0 mk0Var2 = mk0Var;
                            if (mk0Var2 == null || !em9.C3(mk0Var2.b)) {
                                em9Var2.d2(uq6Var);
                            } else {
                                em9Var2.S1(mk0Var2, uq6Var);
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
                hl.d3(new Runnable() { // from class: el9
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z12 = z11;
                        uq6 uq6Var = new uq6(i33, str2, z12 ? i11 : 0, z12, i15, i14);
                        uq6Var.J = i13;
                        uq6Var.K = intValue;
                        em9 em9Var2 = em9.this;
                        mk0 mk0Var2 = mk0Var;
                        if (mk0Var2 == null || !em9.C3(mk0Var2.b)) {
                            em9Var2.d2(uq6Var);
                        } else {
                            em9Var2.S1(mk0Var2, uq6Var);
                        }
                    }
                });
                return;
            case 4:
                kba kbaVar = (kba) obj4;
                TLObject tLObject3 = (TLObject) obj3;
                vaa vaaVar = (vaa) obj2;
                ArrayList arrayList12 = (ArrayList) obj;
                if (tLObject3 instanceof TLRPC.TL_messages_sendMultiMedia) {
                    TLRPC.TL_messages_sendMultiMedia tL_messages_sendMultiMedia = (TLRPC.TL_messages_sendMultiMedia) tLObject3;
                    int size10 = tL_messages_sendMultiMedia.multi_media.size();
                    z5 = false;
                    while (i17 < size10) {
                        if (i21 >= 0) {
                            i17 = i21 != i17 ? i17 + 1 : 0;
                            kbaVar.h0(((a77) arrayList12.get(i17)).e1(), z6);
                            tL_inputSingleMedia = tL_messages_sendMultiMedia.multi_media.get(i17);
                            inputMedia3 = tL_inputSingleMedia.media;
                            if (!(inputMedia3 instanceof TLRPC.TL_inputMediaPhoto)) {
                                tL_inputSingleMedia.media = (TLRPC.InputMedia) vaaVar.A.get(i17);
                            } else if (inputMedia3 instanceof TLRPC.TL_inputMediaDocument) {
                                tL_inputSingleMedia.media = (TLRPC.InputMedia) vaaVar.A.get(i17);
                            }
                            vaaVar.o = (nic) vaaVar.w.get(i17);
                            vaaVar.l = (String) vaaVar.v.get(i17);
                            TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) vaaVar.u.get(i17);
                            vaaVar.g = photoSize;
                            vaaVar.p = true;
                            if (tL_inputSingleMedia.media.file != null || photoSize != null) {
                                z5 = true;
                            }
                            kbaVar.L(vaaVar, i17);
                        } else {
                            if (vaaVar.y.get(i17) == null) {
                            }
                            kbaVar.h0(((a77) arrayList12.get(i17)).e1(), z6);
                            tL_inputSingleMedia = tL_messages_sendMultiMedia.multi_media.get(i17);
                            inputMedia3 = tL_inputSingleMedia.media;
                            if (!(inputMedia3 instanceof TLRPC.TL_inputMediaPhoto)) {
                            }
                            vaaVar.o = (nic) vaaVar.w.get(i17);
                            vaaVar.l = (String) vaaVar.v.get(i17);
                            TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) vaaVar.u.get(i17);
                            vaaVar.g = photoSize2;
                            vaaVar.p = true;
                            if (tL_inputSingleMedia.media.file != null) {
                            }
                            z5 = true;
                            kbaVar.L(vaaVar, i17);
                        }
                    }
                } else if (tLObject3 instanceof TLRPC.TL_messages_sendMedia) {
                    TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia = (TLRPC.TL_inputMediaPaidMedia) ((TLRPC.TL_messages_sendMedia) tLObject3).media;
                    int size11 = tL_inputMediaPaidMedia.extended_media.size();
                    boolean z12 = false;
                    while (i16 < size11) {
                        if (i21 >= 0) {
                            i16 = i21 != i16 ? i16 + 1 : 0;
                            kbaVar.h0(((a77) arrayList12.get(i16)).e1(), z6);
                            inputMedia = tL_inputMediaPaidMedia.extended_media.get(i16);
                            if (inputMedia instanceof TLRPC.TL_inputMediaPhoto) {
                                if (inputMedia instanceof TLRPC.TL_inputMediaDocument) {
                                    ArrayList<TLRPC.InputMedia> arrayList13 = tL_inputMediaPaidMedia.extended_media;
                                    inputMedia2 = (TLRPC.InputMedia) vaaVar.A.get(i16);
                                    arrayList13.set(i16, inputMedia2);
                                }
                                vaaVar.o = (nic) vaaVar.w.get(i16);
                                vaaVar.l = (String) vaaVar.v.get(i16);
                                TLRPC.PhotoSize photoSize3 = (TLRPC.PhotoSize) vaaVar.u.get(i16);
                                vaaVar.g = photoSize3;
                                vaaVar.p = true;
                                if (inputMedia.file != null || photoSize3 != null) {
                                    z12 = true;
                                }
                                kbaVar.L(vaaVar, i16);
                            } else {
                                ArrayList<TLRPC.InputMedia> arrayList14 = tL_inputMediaPaidMedia.extended_media;
                                inputMedia2 = (TLRPC.InputMedia) vaaVar.A.get(i16);
                                arrayList14.set(i16, inputMedia2);
                            }
                            inputMedia = inputMedia2;
                            vaaVar.o = (nic) vaaVar.w.get(i16);
                            vaaVar.l = (String) vaaVar.v.get(i16);
                            TLRPC.PhotoSize photoSize32 = (TLRPC.PhotoSize) vaaVar.u.get(i16);
                            vaaVar.g = photoSize32;
                            vaaVar.p = true;
                            if (inputMedia.file != null) {
                            }
                            z12 = true;
                            kbaVar.L(vaaVar, i16);
                        } else {
                            if (vaaVar.y.get(i16) == null) {
                            }
                            kbaVar.h0(((a77) arrayList12.get(i16)).e1(), z6);
                            inputMedia = tL_inputMediaPaidMedia.extended_media.get(i16);
                            if (inputMedia instanceof TLRPC.TL_inputMediaPhoto) {
                            }
                            inputMedia = inputMedia2;
                            vaaVar.o = (nic) vaaVar.w.get(i16);
                            vaaVar.l = (String) vaaVar.v.get(i16);
                            TLRPC.PhotoSize photoSize322 = (TLRPC.PhotoSize) vaaVar.u.get(i16);
                            vaaVar.g = photoSize322;
                            vaaVar.p = true;
                            if (inputMedia.file != null) {
                            }
                            z12 = true;
                            kbaVar.L(vaaVar, i16);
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
                    TLRPC.Message message7 = ((a77) arrayList12.get(i34)).k;
                    kbaVar.getMessagesStorage().N0(z6 ? 1 : 0, message7);
                    message7.send_state = 2;
                    message7.errorAllowedPriceStars = 0L;
                    message7.errorNewPriceStars = 0L;
                    kbaVar.getNotificationCenter().k(23, Integer.valueOf(message7.id));
                    kbaVar.c0(message7.id);
                    kbaVar.h0(message7.id, z6);
                }
                return;
            case 5:
                gra graVar = (gra) obj4;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj3;
                a77 a77Var = (a77) obj2;
                fc2 fc2Var2 = (fc2) obj;
                RLottieNative[] rLottieNativeArr = graVar.g1;
                RLottieNative[] rLottieNativeArr2 = graVar.j1;
                int[] iArr = graVar.e;
                if (graVar.X0) {
                    hl.d3(new era(graVar, (byte) 0));
                    return;
                }
                int i35 = 0;
                boolean z13 = false;
                while (true) {
                    int length = rLottieNativeArr2.length + 2;
                    int i36 = this.b;
                    if (i35 >= length) {
                        fc2 fc2Var3 = fc2Var2;
                        if (z13) {
                            hl.d3(new era(graVar, (byte) 1));
                            return;
                        } else {
                            hl.d3(new rs1(graVar, z6, i36, fc2Var3));
                            return;
                        }
                    }
                    if (i35 <= 2) {
                        if (rLottieNativeArr2[i35] == null) {
                            if (i35 == 0) {
                                int i37 = graVar.c1;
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
                                    zc4.H(wec.t0);
                                    w2 = hl.w2(zc4.K(document, null, r3, r3), 0);
                                    if (TextUtils.isEmpty(w2)) {
                                        tL_messages_stickerSet = tL_messages_stickerSet2;
                                        fc2Var = fc2Var2;
                                        RLottieNative b3 = RLottieNative.b(w2, iArr, null, null);
                                        if (i35 <= 2) {
                                            rLottieNativeArr2[i35] = b3;
                                            graVar.k1[i35] = iArr[0];
                                        } else {
                                            rLottieNativeArr[i35 == 3 ? 0 : i18] = b3;
                                            graVar.h1[i35 == 3 ? 0 : i18] = iArr[0];
                                        }
                                    } else {
                                        tL_messages_stickerSet = tL_messages_stickerSet2;
                                        fra fraVar = new fra(document, i36, a77Var, fc2Var2, tL_messages_stickerSet, (byte) 0);
                                        fc2Var = fc2Var2;
                                        hl.d3(fraVar);
                                        z13 = true;
                                    }
                                }
                                i18 = i20;
                                TLRPC.Document document2 = tL_messages_stickerSet2.documents.get(i19);
                                zc4.H(wec.t0);
                                w2 = hl.w2(zc4.K(document2, null, r3, r3), 0);
                                if (TextUtils.isEmpty(w2)) {
                                }
                            } else if (i35 == r3) {
                                int i38 = graVar.d1;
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
                                    zc4.H(wec.t0);
                                    w2 = hl.w2(zc4.K(document22, null, r3, r3), 0);
                                    if (TextUtils.isEmpty(w2)) {
                                    }
                                }
                                i18 = i20;
                                TLRPC.Document document222 = tL_messages_stickerSet2.documents.get(i19);
                                zc4.H(wec.t0);
                                w2 = hl.w2(zc4.K(document222, null, r3, r3), 0);
                                if (TextUtils.isEmpty(w2)) {
                                }
                            } else {
                                int i39 = graVar.e1;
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
                                    zc4.H(wec.t0);
                                    w2 = hl.w2(zc4.K(document2222, null, r3, r3), 0);
                                    if (TextUtils.isEmpty(w2)) {
                                    }
                                }
                                i18 = i20;
                                TLRPC.Document document22222 = tL_messages_stickerSet2.documents.get(i19);
                                zc4.H(wec.t0);
                                w2 = hl.w2(zc4.K(document22222, null, r3, r3), 0);
                                if (TextUtils.isEmpty(w2)) {
                                }
                            }
                        }
                        tL_messages_stickerSet = tL_messages_stickerSet2;
                        i18 = i20;
                        fc2Var = fc2Var2;
                    } else {
                        if (rLottieNativeArr[i35] == null) {
                            if (i35 == 3) {
                                i19 = r3;
                                i18 = i20;
                                TLRPC.Document document222222 = tL_messages_stickerSet2.documents.get(i19);
                                zc4.H(wec.t0);
                                w2 = hl.w2(zc4.K(document222222, null, r3, r3), 0);
                                if (TextUtils.isEmpty(w2)) {
                                }
                            } else {
                                i18 = i20;
                                i19 = 2;
                                TLRPC.Document document2222222 = tL_messages_stickerSet2.documents.get(i19);
                                zc4.H(wec.t0);
                                w2 = hl.w2(zc4.K(document2222222, null, r3, r3), 0);
                                if (TextUtils.isEmpty(w2)) {
                                }
                            }
                        }
                        tL_messages_stickerSet = tL_messages_stickerSet2;
                        i18 = i20;
                        fc2Var = fc2Var2;
                    }
                    i35++;
                    fc2Var2 = fc2Var;
                    tL_messages_stickerSet2 = tL_messages_stickerSet;
                    i20 = i18;
                    r3 = true;
                }
            default:
                yoc.a = 0L;
                yoc.g((Activity) obj4, this.b, (TLRPC.InputGroupCall) obj3, this.c, (TLRPC.GroupCall) obj2, (HashSet) obj);
                return;
        }
    }

    public /* synthetic */ i45(Activity activity, int i, TLRPC.InputGroupCall inputGroupCall, boolean z, TLRPC.GroupCall groupCall, HashSet hashSet) {
        this.a = (byte) 6;
        this.d = activity;
        this.b = i;
        this.e = inputGroupCall;
        this.c = z;
        this.f = groupCall;
        this.h = hashSet;
    }

    public /* synthetic */ i45(Object obj, TLObject tLObject, int i, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = tLObject;
        this.b = i;
        this.f = obj2;
        this.h = obj3;
        this.c = z;
    }

    public /* synthetic */ i45(e eVar, Object obj, int i, Object obj2, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.d = eVar;
        this.e = obj;
        this.b = i;
        this.f = obj2;
        this.c = z;
        this.h = tLObject;
    }

    public /* synthetic */ i45(c cVar, boolean z, u45 u45Var, TL_wallet.proofChallenge proofchallenge, int i, ggc ggcVar) {
        this.a = (byte) 0;
        this.d = cVar;
        this.c = z;
        this.e = u45Var;
        this.f = proofchallenge;
        this.b = i;
        this.h = ggcVar;
    }
}
