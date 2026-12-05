// default package

import android.app.Activity;
import android.content.Context;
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
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j65 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ j65(lr7 lr7Var, TLObject tLObject, hr7 hr7Var, int i, String str, boolean z) {
        this.a = (byte) 1;
        this.d = lr7Var;
        this.e = tLObject;
        this.f = hr7Var;
        this.b = i;
        this.h = str;
        this.c = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x025d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x03d6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x03c4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:231:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0358 A[Catch: Exception -> 0x035b, TRY_ENTER, TRY_LEAVE, TryCatch #6 {Exception -> 0x035b, blocks: (B:240:0x02e0, B:267:0x0358), top: B:233:0x02d2 }] */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0353 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x043e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:286:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0439 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0501  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x051e  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x055b  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x05d1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:399:0x060b  */
    /* JADX WARN: Removed duplicated region for block: B:401:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x019f  */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r4v34, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v37, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r4v38, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v14, types: [android.content.ContentResolver] */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.io.OutputStream] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        boolean z;
        int i2;
        TLRPC.Photo photo;
        String str;
        ?? r5;
        FileOutputStream fileOutputStream;
        String extensionFromMimeType;
        final String str2;
        int i3;
        int i4;
        int ceil;
        final int i5;
        int i6;
        final int i7;
        final int i8;
        final int i9;
        Pair O0;
        final int intValue;
        boolean z2;
        int i10;
        TLRPC.InputMedia inputMedia;
        TLRPC.InputMedia inputMedia2;
        int i11;
        TLRPC.TL_inputSingleMedia tL_inputSingleMedia;
        TLRPC.InputMedia inputMedia3;
        int i12;
        int i13;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        ld2 ld2Var;
        String x2;
        byte b = this.a;
        int i14 = 4;
        int i15 = this.b;
        boolean z3 = this.c;
        WalletEngine2.ImportedWalletProof importedWalletProof = null;
        r11 = null;
        MediaMetadataRetriever mediaMetadataRetriever = null;
        InputStream inputStream = null;
        ?? r13 = true;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                c cVar = (c) obj4;
                v65 v65Var = (v65) obj3;
                TL_wallet.proofChallenge proofchallenge = (TL_wallet.proofChallenge) obj2;
                yjc yjcVar = (yjc) obj;
                try {
                    try {
                        String str3 = proofchallenge.domain;
                        WalletEngine2.ImportedWalletProof createImportProof = z3 ? WalletEngine2.createImportProof(v65Var, str3, proofchallenge.payload, i15) : WalletEngine2.createOwnershipProof(v65Var, str3, proofchallenge.payload, i15);
                        v65Var.close();
                        importedWalletProof = createImportProof;
                        e = null;
                    } catch (Exception e) {
                        e = e;
                        c.n("createImportProof", e);
                        v65Var.close();
                    }
                    pl.e3(new ai4(cVar, importedWalletProof, e, yjcVar));
                    return;
                } catch (Throwable th) {
                    v65Var.close();
                    throw th;
                }
            case 1:
                ((lr7) obj4).d1((TLObject) obj3, (hr7) obj2, this.b, (String) obj, this.c);
                return;
            case 2:
                sf8 sf8Var = (sf8) obj4;
                String str4 = (String) obj3;
                TLObject tLObject = (TLObject) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                HashMap hashMap = sf8Var.h;
                ArrayList arrayList = sf8Var.f;
                ArrayList arrayList2 = sf8Var.n;
                int size = arrayList2.size();
                int i16 = 0;
                while (true) {
                    if (i16 < size) {
                        if (((String) arrayList2.get(i16)).equalsIgnoreCase(str4)) {
                            arrayList2.remove(i16);
                        } else {
                            i16++;
                        }
                    }
                }
                arrayList2.add(0, str4);
                while (arrayList2.size() > 20) {
                    tg4.w(1, arrayList2);
                }
                sf8Var.h0();
                if (i15 != sf8Var.E) {
                    return;
                }
                int size2 = arrayList.size();
                if (tLObject != null) {
                    TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
                    sf8Var.x = messages_botresults.next_offset;
                    int i17 = 0;
                    int i18 = 0;
                    for (int size3 = messages_botresults.results.size(); i17 < size3; size3 = i2) {
                        TLRPC.BotInlineResult botInlineResult = messages_botresults.results.get(i17);
                        if (z3 ? "gif".equals(botInlineResult.type) : "photo".equals(botInlineResult.type)) {
                            if (!hashMap.containsKey(botInlineResult.id)) {
                                at6 at6Var = new at6();
                                if (!z3) {
                                    i2 = size3;
                                    TLRPC.Photo photo2 = botInlineResult.photo;
                                    if (photo2 != null) {
                                        TLRPC.PhotoSize x = ze4.x(photo2.sizes, pl.Z0(false), false, null, false);
                                        TLRPC.PhotoSize x3 = ze4.x(botInlineResult.photo.sizes, rt7.q5, false, null, false);
                                        if (x != null) {
                                            at6Var.E = x.w;
                                            at6Var.F = x.h;
                                            at6Var.L = x;
                                            at6Var.K = botInlineResult.photo;
                                            at6Var.G = x.size;
                                            at6Var.M = x3;
                                            at6Var.B = botInlineResult.id;
                                            at6Var.H = z3;
                                            at6Var.N = botInlineResult;
                                            HashMap hashMap2 = new HashMap();
                                            at6Var.O = hashMap2;
                                            hashMap2.put("id", botInlineResult.id);
                                            at6Var.O.put("query_id", String.valueOf(messages_botresults.query_id));
                                            at6Var.O.put("bot_name", bjc.p(user));
                                            arrayList.add(at6Var);
                                            hashMap.put(at6Var.B, at6Var);
                                            i18++;
                                        }
                                    }
                                    if (botInlineResult.content == null) {
                                    }
                                } else if (botInlineResult.document != null) {
                                    for (int i19 = 0; i19 < botInlineResult.document.attributes.size(); i19++) {
                                        TLRPC.DocumentAttribute documentAttribute = botInlineResult.document.attributes.get(i19);
                                        if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                                            at6Var.E = documentAttribute.w;
                                            at6Var.F = documentAttribute.h;
                                            at6Var.J = botInlineResult.document;
                                            at6Var.G = 0;
                                            photo = botInlineResult.photo;
                                            if (photo == null) {
                                                i2 = size3;
                                                TLRPC.PhotoSize x4 = ze4.x(photo.sizes, sf8Var.S, true, null, false);
                                                if (x4 != null) {
                                                    botInlineResult.document.thumbs.add(x4);
                                                    botInlineResult.document.flags |= 1;
                                                }
                                            } else {
                                                i2 = size3;
                                            }
                                            at6Var.B = botInlineResult.id;
                                            at6Var.H = z3;
                                            at6Var.N = botInlineResult;
                                            HashMap hashMap22 = new HashMap();
                                            at6Var.O = hashMap22;
                                            hashMap22.put("id", botInlineResult.id);
                                            at6Var.O.put("query_id", String.valueOf(messages_botresults.query_id));
                                            at6Var.O.put("bot_name", bjc.p(user));
                                            arrayList.add(at6Var);
                                            hashMap.put(at6Var.B, at6Var);
                                            i18++;
                                        }
                                    }
                                    at6Var.J = botInlineResult.document;
                                    at6Var.G = 0;
                                    photo = botInlineResult.photo;
                                    if (photo == null) {
                                    }
                                    at6Var.B = botInlineResult.id;
                                    at6Var.H = z3;
                                    at6Var.N = botInlineResult;
                                    HashMap hashMap222 = new HashMap();
                                    at6Var.O = hashMap222;
                                    hashMap222.put("id", botInlineResult.id);
                                    at6Var.O.put("query_id", String.valueOf(messages_botresults.query_id));
                                    at6Var.O.put("bot_name", bjc.p(user));
                                    arrayList.add(at6Var);
                                    hashMap.put(at6Var.B, at6Var);
                                    i18++;
                                } else {
                                    i2 = size3;
                                    if (botInlineResult.content == null) {
                                        int i20 = 0;
                                        while (true) {
                                            if (i20 < botInlineResult.content.attributes.size()) {
                                                TLRPC.DocumentAttribute documentAttribute2 = botInlineResult.content.attributes.get(i20);
                                                if (documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize) {
                                                    at6Var.E = documentAttribute2.w;
                                                    at6Var.F = documentAttribute2.h;
                                                } else {
                                                    i20++;
                                                }
                                            }
                                        }
                                        TLRPC.WebDocument webDocument = botInlineResult.thumb;
                                        if (webDocument != null) {
                                            at6Var.D = webDocument.url;
                                        } else {
                                            at6Var.D = null;
                                        }
                                        TLRPC.WebDocument webDocument2 = botInlineResult.content;
                                        at6Var.C = webDocument2.url;
                                        at6Var.G = z3 ? 0 : webDocument2.size;
                                        at6Var.B = botInlineResult.id;
                                        at6Var.H = z3;
                                        at6Var.N = botInlineResult;
                                        HashMap hashMap2222 = new HashMap();
                                        at6Var.O = hashMap2222;
                                        hashMap2222.put("id", botInlineResult.id);
                                        at6Var.O.put("query_id", String.valueOf(messages_botresults.query_id));
                                        at6Var.O.put("bot_name", bjc.p(user));
                                        arrayList.add(at6Var);
                                        hashMap.put(at6Var.B, at6Var);
                                        i18++;
                                    }
                                }
                                i17++;
                            }
                        }
                        i2 = size3;
                        i17++;
                    }
                    sf8Var.s = size2 == arrayList.size() || sf8Var.x == null;
                    i = i18;
                } else {
                    i = 0;
                }
                sf8Var.r = false;
                if (i != 0) {
                    sf8Var.M.p(size2, i);
                } else if (sf8Var.s) {
                    z = true;
                    sf8Var.M.s(arrayList.size() - 1);
                    if (arrayList.size() > 0) {
                        sf8Var.O.e(false, z);
                        return;
                    }
                    return;
                }
                z = true;
                if (arrayList.size() > 0) {
                }
                break;
            case 3:
                final dp9 dp9Var = (dp9) obj4;
                ?? r4 = (Uri) obj3;
                String str5 = (String) obj2;
                final kl0 kl0Var = (kl0) obj;
                try {
                    str = pl.T0(r4);
                } catch (Exception e2) {
                    ef4.g(e2, true);
                    str = null;
                }
                final boolean z4 = this.c;
                final int i21 = this.b;
                if (str == null || !cq1.u(str)) {
                    Context context = dp9Var.getContext();
                    try {
                        try {
                            if (context != null) {
                                try {
                                    r4 = context.getContentResolver().openInputStream(r4);
                                } catch (Exception e3) {
                                    e = e3;
                                    r4 = 0;
                                    fileOutputStream = null;
                                } catch (Throwable th2) {
                                    th = th2;
                                    r5 = 0;
                                    if (inputStream != null) {
                                    }
                                    if (r5 != 0) {
                                    }
                                }
                                if (r4 != 0) {
                                    if (str5 != null) {
                                        try {
                                            extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(str5);
                                        } catch (Exception e4) {
                                            e = e4;
                                            fileOutputStream = null;
                                            ef4.g(e, true);
                                            if (r4 != 0) {
                                            }
                                            if (fileOutputStream != null) {
                                            }
                                            str = null;
                                            str2 = str;
                                            if (str2 == null) {
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            context = null;
                                            inputStream = r4;
                                            r5 = context;
                                            if (inputStream != null) {
                                                try {
                                                    inputStream.close();
                                                } catch (Exception unused) {
                                                }
                                            }
                                            if (r5 != 0) {
                                                throw th;
                                            }
                                            try {
                                                r5.close();
                                                throw th;
                                            } catch (Exception unused2) {
                                                throw th;
                                            }
                                        }
                                    } else {
                                        extensionFromMimeType = null;
                                    }
                                    if (TextUtils.isEmpty(extensionFromMimeType)) {
                                        extensionFromMimeType = z4 ? "mp4" : "jpg";
                                    }
                                    File file = new File(ze4.A(4), "rich_external_" + (-i21) + "_" + tla.p() + "." + extensionFromMimeType);
                                    fileOutputStream = new FileOutputStream(file);
                                    try {
                                        pl.D(r4, fileOutputStream);
                                        str = file.getAbsolutePath();
                                        try {
                                            r4.close();
                                        } catch (Exception unused3) {
                                        }
                                        try {
                                            fileOutputStream.close();
                                        } catch (Exception unused4) {
                                        }
                                    } catch (Exception e5) {
                                        e = e5;
                                        ef4.g(e, true);
                                        if (r4 != 0) {
                                            try {
                                                r4.close();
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
                                } else if (r4 != 0) {
                                    r4.close();
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    } catch (Exception unused6) {
                    }
                    str = null;
                }
                str2 = str;
                if (str2 == null || !cq1.u(str2)) {
                    return;
                }
                if (z4) {
                    try {
                        try {
                            MediaMetadataRetriever mediaMetadataRetriever2 = new MediaMetadataRetriever();
                            try {
                                try {
                                    mediaMetadataRetriever2.setDataSource(str2);
                                    String extractMetadata = mediaMetadataRetriever2.extractMetadata(18);
                                    String extractMetadata2 = mediaMetadataRetriever2.extractMetadata(19);
                                    String extractMetadata3 = mediaMetadataRetriever2.extractMetadata(9);
                                    i4 = extractMetadata != null ? Integer.parseInt(extractMetadata) : 0;
                                    if (extractMetadata2 != null) {
                                        try {
                                            i3 = Integer.parseInt(extractMetadata2);
                                        } catch (Exception e6) {
                                            e = e6;
                                            mediaMetadataRetriever = mediaMetadataRetriever2;
                                            i3 = 0;
                                            ef4.g(e, true);
                                            if (mediaMetadataRetriever != null) {
                                            }
                                            i5 = 0;
                                            if (!z4) {
                                            }
                                            intValue = 0;
                                            pl.e3(new Runnable() { // from class: eo9
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    boolean z5 = z4;
                                                    ws6 ws6Var = new ws6(i21, str2, z5 ? i5 : 0, z5, i9, i8);
                                                    ws6Var.J = i7;
                                                    ws6Var.K = intValue;
                                                    dp9 dp9Var2 = dp9.this;
                                                    kl0 kl0Var2 = kl0Var;
                                                    if (kl0Var2 == null || !dp9.F3(kl0Var2.b)) {
                                                        dp9Var2.g2(ws6Var);
                                                    } else {
                                                        dp9Var2.V1(kl0Var2, ws6Var);
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                    } else {
                                        i3 = 0;
                                    }
                                    if (extractMetadata3 != null) {
                                        try {
                                            ceil = (int) Math.ceil(Long.parseLong(extractMetadata3) / 1000.0d);
                                        } catch (Exception e7) {
                                            e = e7;
                                            mediaMetadataRetriever = mediaMetadataRetriever2;
                                            ef4.g(e, true);
                                            if (mediaMetadataRetriever != null) {
                                                try {
                                                    mediaMetadataRetriever.release();
                                                } catch (Exception unused7) {
                                                }
                                            }
                                            i5 = 0;
                                            if (!z4) {
                                            }
                                            intValue = 0;
                                            pl.e3(new Runnable() { // from class: eo9
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    boolean z5 = z4;
                                                    ws6 ws6Var = new ws6(i21, str2, z5 ? i5 : 0, z5, i9, i8);
                                                    ws6Var.J = i7;
                                                    ws6Var.K = intValue;
                                                    dp9 dp9Var2 = dp9.this;
                                                    kl0 kl0Var2 = kl0Var;
                                                    if (kl0Var2 == null || !dp9.F3(kl0Var2.b)) {
                                                        dp9Var2.g2(ws6Var);
                                                    } else {
                                                        dp9Var2.V1(kl0Var2, ws6Var);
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
                                    i5 = ceil;
                                } catch (Exception e8) {
                                    e = e8;
                                    mediaMetadataRetriever = mediaMetadataRetriever2;
                                    i3 = 0;
                                    i4 = 0;
                                    ef4.g(e, true);
                                    if (mediaMetadataRetriever != null) {
                                    }
                                    i5 = 0;
                                    if (!z4) {
                                    }
                                    intValue = 0;
                                    pl.e3(new Runnable() { // from class: eo9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            boolean z5 = z4;
                                            ws6 ws6Var = new ws6(i21, str2, z5 ? i5 : 0, z5, i9, i8);
                                            ws6Var.J = i7;
                                            ws6Var.K = intValue;
                                            dp9 dp9Var2 = dp9.this;
                                            kl0 kl0Var2 = kl0Var;
                                            if (kl0Var2 == null || !dp9.F3(kl0Var2.b)) {
                                                dp9Var2.g2(ws6Var);
                                            } else {
                                                dp9Var2.V1(kl0Var2, ws6Var);
                                            }
                                        }
                                    });
                                    return;
                                }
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
                        } catch (Throwable th6) {
                            th = th6;
                        }
                    } catch (Exception e9) {
                        e = e9;
                    }
                    if (!z4) {
                        try {
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inJustDecodeBounds = true;
                            BitmapFactory.decodeFile(str2, options);
                            i4 = options.outWidth;
                            i3 = options.outHeight;
                        } catch (Exception e10) {
                            ef4.g(e10, true);
                        }
                        try {
                            O0 = pl.O0(str2);
                            i6 = ((Integer) O0.first).intValue();
                        } catch (Exception e11) {
                            e = e11;
                            i6 = 0;
                        }
                        try {
                            i7 = i6;
                            i8 = i3;
                            i9 = i4;
                            intValue = ((Integer) O0.second).intValue();
                        } catch (Exception e12) {
                            e = e12;
                            ef4.g(e, true);
                            i7 = i6;
                            i8 = i3;
                            i9 = i4;
                            intValue = 0;
                            pl.e3(new Runnable() { // from class: eo9
                                @Override // java.lang.Runnable
                                public final void run() {
                                    boolean z5 = z4;
                                    ws6 ws6Var = new ws6(i21, str2, z5 ? i5 : 0, z5, i9, i8);
                                    ws6Var.J = i7;
                                    ws6Var.K = intValue;
                                    dp9 dp9Var2 = dp9.this;
                                    kl0 kl0Var2 = kl0Var;
                                    if (kl0Var2 == null || !dp9.F3(kl0Var2.b)) {
                                        dp9Var2.g2(ws6Var);
                                    } else {
                                        dp9Var2.V1(kl0Var2, ws6Var);
                                    }
                                }
                            });
                            return;
                        }
                        pl.e3(new Runnable() { // from class: eo9
                            @Override // java.lang.Runnable
                            public final void run() {
                                boolean z5 = z4;
                                ws6 ws6Var = new ws6(i21, str2, z5 ? i5 : 0, z5, i9, i8);
                                ws6Var.J = i7;
                                ws6Var.K = intValue;
                                dp9 dp9Var2 = dp9.this;
                                kl0 kl0Var2 = kl0Var;
                                if (kl0Var2 == null || !dp9.F3(kl0Var2.b)) {
                                    dp9Var2.g2(ws6Var);
                                } else {
                                    dp9Var2.V1(kl0Var2, ws6Var);
                                }
                            }
                        });
                        return;
                    }
                    i8 = i3;
                    i9 = i4;
                    i7 = 0;
                    intValue = 0;
                    pl.e3(new Runnable() { // from class: eo9
                        @Override // java.lang.Runnable
                        public final void run() {
                            boolean z5 = z4;
                            ws6 ws6Var = new ws6(i21, str2, z5 ? i5 : 0, z5, i9, i8);
                            ws6Var.J = i7;
                            ws6Var.K = intValue;
                            dp9 dp9Var2 = dp9.this;
                            kl0 kl0Var2 = kl0Var;
                            if (kl0Var2 == null || !dp9.F3(kl0Var2.b)) {
                                dp9Var2.g2(ws6Var);
                            } else {
                                dp9Var2.V1(kl0Var2, ws6Var);
                            }
                        }
                    });
                    return;
                }
                i3 = 0;
                i4 = 0;
                i5 = 0;
                if (!z4) {
                }
                intValue = 0;
                pl.e3(new Runnable() { // from class: eo9
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z5 = z4;
                        ws6 ws6Var = new ws6(i21, str2, z5 ? i5 : 0, z5, i9, i8);
                        ws6Var.J = i7;
                        ws6Var.K = intValue;
                        dp9 dp9Var2 = dp9.this;
                        kl0 kl0Var2 = kl0Var;
                        if (kl0Var2 == null || !dp9.F3(kl0Var2.b)) {
                            dp9Var2.g2(ws6Var);
                        } else {
                            dp9Var2.V1(kl0Var2, ws6Var);
                        }
                    }
                });
                return;
            case 4:
                kea keaVar = (kea) obj4;
                TLObject tLObject2 = (TLObject) obj3;
                wda wdaVar = (wda) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                if (tLObject2 instanceof TLRPC.TL_messages_sendMultiMedia) {
                    TLRPC.TL_messages_sendMultiMedia tL_messages_sendMultiMedia = (TLRPC.TL_messages_sendMultiMedia) tLObject2;
                    int size4 = tL_messages_sendMultiMedia.multi_media.size();
                    z2 = false;
                    while (i11 < size4) {
                        if (i15 >= 0) {
                            i11 = i15 != i11 ? i11 + 1 : 0;
                            keaVar.h0(((e97) arrayList3.get(i11)).f1(), z3);
                            tL_inputSingleMedia = tL_messages_sendMultiMedia.multi_media.get(i11);
                            inputMedia3 = tL_inputSingleMedia.media;
                            if (!(inputMedia3 instanceof TLRPC.TL_inputMediaPhoto)) {
                                tL_inputSingleMedia.media = (TLRPC.InputMedia) wdaVar.A.get(i11);
                            } else if (inputMedia3 instanceof TLRPC.TL_inputMediaDocument) {
                                tL_inputSingleMedia.media = (TLRPC.InputMedia) wdaVar.A.get(i11);
                            }
                            wdaVar.o = (emc) wdaVar.w.get(i11);
                            wdaVar.l = (String) wdaVar.v.get(i11);
                            TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) wdaVar.u.get(i11);
                            wdaVar.g = photoSize;
                            wdaVar.p = true;
                            if (tL_inputSingleMedia.media.file != null || photoSize != null) {
                                z2 = true;
                            }
                            keaVar.L(wdaVar, i11);
                        } else {
                            if (wdaVar.y.get(i11) == null) {
                            }
                            keaVar.h0(((e97) arrayList3.get(i11)).f1(), z3);
                            tL_inputSingleMedia = tL_messages_sendMultiMedia.multi_media.get(i11);
                            inputMedia3 = tL_inputSingleMedia.media;
                            if (!(inputMedia3 instanceof TLRPC.TL_inputMediaPhoto)) {
                            }
                            wdaVar.o = (emc) wdaVar.w.get(i11);
                            wdaVar.l = (String) wdaVar.v.get(i11);
                            TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) wdaVar.u.get(i11);
                            wdaVar.g = photoSize2;
                            wdaVar.p = true;
                            if (tL_inputSingleMedia.media.file != null) {
                            }
                            z2 = true;
                            keaVar.L(wdaVar, i11);
                        }
                    }
                } else if (tLObject2 instanceof TLRPC.TL_messages_sendMedia) {
                    TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia = (TLRPC.TL_inputMediaPaidMedia) ((TLRPC.TL_messages_sendMedia) tLObject2).media;
                    int size5 = tL_inputMediaPaidMedia.extended_media.size();
                    boolean z5 = false;
                    while (i10 < size5) {
                        if (i15 >= 0) {
                            i10 = i15 != i10 ? i10 + 1 : 0;
                            keaVar.h0(((e97) arrayList3.get(i10)).f1(), z3);
                            inputMedia = tL_inputMediaPaidMedia.extended_media.get(i10);
                            if (inputMedia instanceof TLRPC.TL_inputMediaPhoto) {
                                if (inputMedia instanceof TLRPC.TL_inputMediaDocument) {
                                    ArrayList<TLRPC.InputMedia> arrayList4 = tL_inputMediaPaidMedia.extended_media;
                                    inputMedia2 = (TLRPC.InputMedia) wdaVar.A.get(i10);
                                    arrayList4.set(i10, inputMedia2);
                                }
                                wdaVar.o = (emc) wdaVar.w.get(i10);
                                wdaVar.l = (String) wdaVar.v.get(i10);
                                TLRPC.PhotoSize photoSize3 = (TLRPC.PhotoSize) wdaVar.u.get(i10);
                                wdaVar.g = photoSize3;
                                wdaVar.p = true;
                                if (inputMedia.file != null || photoSize3 != null) {
                                    z5 = true;
                                }
                                keaVar.L(wdaVar, i10);
                            } else {
                                ArrayList<TLRPC.InputMedia> arrayList5 = tL_inputMediaPaidMedia.extended_media;
                                inputMedia2 = (TLRPC.InputMedia) wdaVar.A.get(i10);
                                arrayList5.set(i10, inputMedia2);
                            }
                            inputMedia = inputMedia2;
                            wdaVar.o = (emc) wdaVar.w.get(i10);
                            wdaVar.l = (String) wdaVar.v.get(i10);
                            TLRPC.PhotoSize photoSize32 = (TLRPC.PhotoSize) wdaVar.u.get(i10);
                            wdaVar.g = photoSize32;
                            wdaVar.p = true;
                            if (inputMedia.file != null) {
                            }
                            z5 = true;
                            keaVar.L(wdaVar, i10);
                        } else {
                            if (wdaVar.y.get(i10) == null) {
                            }
                            keaVar.h0(((e97) arrayList3.get(i10)).f1(), z3);
                            inputMedia = tL_inputMediaPaidMedia.extended_media.get(i10);
                            if (inputMedia instanceof TLRPC.TL_inputMediaPhoto) {
                            }
                            inputMedia = inputMedia2;
                            wdaVar.o = (emc) wdaVar.w.get(i10);
                            wdaVar.l = (String) wdaVar.v.get(i10);
                            TLRPC.PhotoSize photoSize322 = (TLRPC.PhotoSize) wdaVar.u.get(i10);
                            wdaVar.g = photoSize322;
                            wdaVar.p = true;
                            if (inputMedia.file != null) {
                            }
                            z5 = true;
                            keaVar.L(wdaVar, i10);
                        }
                    }
                    z2 = z5;
                } else {
                    z2 = false;
                }
                if (z2) {
                    return;
                }
                for (int i22 = 0; i22 < arrayList3.size(); i22++) {
                    TLRPC.Message message = ((e97) arrayList3.get(i22)).k;
                    keaVar.getMessagesStorage().O0(z3 ? 1 : 0, message);
                    message.send_state = 2;
                    message.errorAllowedPriceStars = 0L;
                    message.errorNewPriceStars = 0L;
                    keaVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                    keaVar.c0(message.id);
                    keaVar.h0(message.id, z3);
                }
                return;
            case 5:
                qua quaVar = (qua) obj4;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj3;
                e97 e97Var = (e97) obj2;
                ld2 ld2Var2 = (ld2) obj;
                RLottieNative[] rLottieNativeArr = quaVar.g1;
                RLottieNative[] rLottieNativeArr2 = quaVar.j1;
                int[] iArr = quaVar.e;
                if (quaVar.X0) {
                    pl.e3(new oua(quaVar, (byte) 0));
                    return;
                }
                int i23 = 0;
                boolean z6 = false;
                while (true) {
                    int length = rLottieNativeArr2.length + 2;
                    int i24 = this.b;
                    if (i23 >= length) {
                        ld2 ld2Var3 = ld2Var2;
                        if (z6) {
                            pl.e3(new oua(quaVar, (byte) 1));
                            return;
                        } else {
                            pl.e3(new qt1(quaVar, z3, i24, ld2Var3));
                            return;
                        }
                    }
                    if (i23 <= 2) {
                        if (rLottieNativeArr2[i23] == null) {
                            if (i23 == 0) {
                                int i25 = quaVar.c1;
                                if (i25 == r13) {
                                    i12 = 5;
                                } else if (i25 == 2) {
                                    i12 = 6;
                                } else if (i25 == 3) {
                                    i12 = 7;
                                } else {
                                    if (i25 == i14) {
                                        i12 = i14;
                                        i13 = i12;
                                    } else {
                                        i13 = i14;
                                        i12 = 3;
                                    }
                                    TLRPC.Document document = tL_messages_stickerSet2.documents.get(i12);
                                    ze4.H(nic.t0);
                                    x2 = pl.x2(ze4.L(document, null, r13, r13), 0);
                                    if (TextUtils.isEmpty(x2)) {
                                        tL_messages_stickerSet = tL_messages_stickerSet2;
                                        ld2Var = ld2Var2;
                                        RLottieNative b2 = RLottieNative.b(x2, iArr, null, null);
                                        if (i23 <= 2) {
                                            rLottieNativeArr2[i23] = b2;
                                            quaVar.k1[i23] = iArr[0];
                                        } else {
                                            rLottieNativeArr[i23 == 3 ? 0 : i13] = b2;
                                            quaVar.h1[i23 == 3 ? 0 : i13] = iArr[0];
                                        }
                                    } else {
                                        tL_messages_stickerSet = tL_messages_stickerSet2;
                                        pua puaVar = new pua(document, i24, e97Var, ld2Var2, tL_messages_stickerSet, (byte) 0);
                                        ld2Var = ld2Var2;
                                        pl.e3(puaVar);
                                        z6 = true;
                                    }
                                }
                                i13 = i14;
                                TLRPC.Document document2 = tL_messages_stickerSet2.documents.get(i12);
                                ze4.H(nic.t0);
                                x2 = pl.x2(ze4.L(document2, null, r13, r13), 0);
                                if (TextUtils.isEmpty(x2)) {
                                }
                            } else if (i23 == r13) {
                                int i26 = quaVar.d1;
                                if (i26 == r13) {
                                    i12 = 11;
                                } else if (i26 == 2) {
                                    i12 = 12;
                                } else if (i26 == 3) {
                                    i12 = 13;
                                } else if (i26 == i14) {
                                    i12 = 10;
                                } else {
                                    i13 = i14;
                                    i12 = 9;
                                    TLRPC.Document document22 = tL_messages_stickerSet2.documents.get(i12);
                                    ze4.H(nic.t0);
                                    x2 = pl.x2(ze4.L(document22, null, r13, r13), 0);
                                    if (TextUtils.isEmpty(x2)) {
                                    }
                                }
                                i13 = i14;
                                TLRPC.Document document222 = tL_messages_stickerSet2.documents.get(i12);
                                ze4.H(nic.t0);
                                x2 = pl.x2(ze4.L(document222, null, r13, r13), 0);
                                if (TextUtils.isEmpty(x2)) {
                                }
                            } else {
                                int i27 = quaVar.e1;
                                if (i27 == r13) {
                                    i12 = 17;
                                } else {
                                    if (i27 == 2) {
                                        i13 = i14;
                                        i12 = 18;
                                    } else if (i27 == 3) {
                                        i13 = i14;
                                        i12 = 19;
                                    } else {
                                        i12 = i27 == i14 ? 16 : 15;
                                    }
                                    TLRPC.Document document2222 = tL_messages_stickerSet2.documents.get(i12);
                                    ze4.H(nic.t0);
                                    x2 = pl.x2(ze4.L(document2222, null, r13, r13), 0);
                                    if (TextUtils.isEmpty(x2)) {
                                    }
                                }
                                i13 = i14;
                                TLRPC.Document document22222 = tL_messages_stickerSet2.documents.get(i12);
                                ze4.H(nic.t0);
                                x2 = pl.x2(ze4.L(document22222, null, r13, r13), 0);
                                if (TextUtils.isEmpty(x2)) {
                                }
                            }
                        }
                        tL_messages_stickerSet = tL_messages_stickerSet2;
                        i13 = i14;
                        ld2Var = ld2Var2;
                    } else {
                        if (rLottieNativeArr[i23] == null) {
                            if (i23 == 3) {
                                i13 = i14;
                                i12 = r13;
                                TLRPC.Document document222222 = tL_messages_stickerSet2.documents.get(i12);
                                ze4.H(nic.t0);
                                x2 = pl.x2(ze4.L(document222222, null, r13, r13), 0);
                                if (TextUtils.isEmpty(x2)) {
                                }
                            } else {
                                i12 = 2;
                                i13 = i14;
                                TLRPC.Document document2222222 = tL_messages_stickerSet2.documents.get(i12);
                                ze4.H(nic.t0);
                                x2 = pl.x2(ze4.L(document2222222, null, r13, r13), 0);
                                if (TextUtils.isEmpty(x2)) {
                                }
                            }
                        }
                        tL_messages_stickerSet = tL_messages_stickerSet2;
                        i13 = i14;
                        ld2Var = ld2Var2;
                    }
                    i23++;
                    ld2Var2 = ld2Var;
                    tL_messages_stickerSet2 = tL_messages_stickerSet;
                    i14 = i13;
                    r13 = true;
                }
            default:
                psc.a = 0L;
                psc.g((Activity) obj4, this.b, (TLRPC.InputGroupCall) obj3, this.c, (TLRPC.GroupCall) obj2, (HashSet) obj);
                return;
        }
    }

    public /* synthetic */ j65(sf8 sf8Var, String str, int i, TLObject tLObject, boolean z, TLRPC.User user) {
        this.a = (byte) 2;
        this.d = sf8Var;
        this.e = str;
        this.b = i;
        this.f = tLObject;
        this.c = z;
        this.h = user;
    }

    public /* synthetic */ j65(dp9 dp9Var, Uri uri, boolean z, String str, int i, kl0 kl0Var) {
        this.a = (byte) 3;
        this.d = dp9Var;
        this.e = uri;
        this.c = z;
        this.f = str;
        this.b = i;
        this.h = kl0Var;
    }

    public /* synthetic */ j65(Activity activity, int i, TLRPC.InputGroupCall inputGroupCall, boolean z, TLRPC.GroupCall groupCall, HashSet hashSet) {
        this.a = (byte) 6;
        this.d = activity;
        this.b = i;
        this.e = inputGroupCall;
        this.c = z;
        this.f = groupCall;
        this.h = hashSet;
    }

    public /* synthetic */ j65(Object obj, TLObject tLObject, int i, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = tLObject;
        this.b = i;
        this.f = obj2;
        this.h = obj3;
        this.c = z;
    }

    public /* synthetic */ j65(c cVar, boolean z, v65 v65Var, TL_wallet.proofChallenge proofchallenge, int i, yjc yjcVar) {
        this.a = (byte) 0;
        this.d = cVar;
        this.c = z;
        this.e = v65Var;
        this.f = proofchallenge;
        this.b = i;
        this.h = yjcVar;
    }
}
