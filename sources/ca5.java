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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ca5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ ca5(sh8 sh8Var, String str, int i, TLObject tLObject, boolean z, qzc qzcVar) {
        this.a = (byte) 1;
        this.d = sh8Var;
        this.e = str;
        this.b = i;
        this.f = tLObject;
        this.c = z;
        this.h = qzcVar;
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
    /* JADX WARN: Removed duplicated region for block: B:267:0x0358 A[Catch: Exception -> 0x035b, TRY_ENTER, TRY_LEAVE, TryCatch #7 {Exception -> 0x035b, blocks: (B:240:0x02e0, B:267:0x0358), top: B:233:0x02d2 }] */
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
    /* JADX WARN: Type inference failed for: r4v32, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r4v36, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v12, types: [android.content.ContentResolver] */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r5v9 */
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
        Pair P0;
        final int intValue;
        boolean z2;
        int i10;
        TLRPC.InputMedia inputMedia;
        TLRPC.InputMedia inputMedia2;
        int i11;
        t7c t7cVar;
        TLRPC.InputMedia inputMedia3;
        int i12;
        int i13;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        od2 od2Var;
        String z22;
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
                oa5 oa5Var = (oa5) obj3;
                fjd fjdVar = (fjd) obj2;
                w7f w7fVar = (w7f) obj;
                try {
                    try {
                        String str3 = fjdVar.domain;
                        WalletEngine2.ImportedWalletProof createImportProof = z3 ? WalletEngine2.createImportProof(oa5Var, str3, fjdVar.payload, i15) : WalletEngine2.createOwnershipProof(oa5Var, str3, fjdVar.payload, i15);
                        oa5Var.close();
                        importedWalletProof = createImportProof;
                        e = null;
                    } catch (Exception e) {
                        e = e;
                        c.p("createImportProof", e);
                        oa5Var.close();
                    }
                    nm.h3(new rj4(cVar, importedWalletProof, e, w7fVar));
                    return;
                } catch (Throwable th) {
                    oa5Var.close();
                    throw th;
                }
            case 1:
                sh8 sh8Var = (sh8) obj4;
                String str4 = (String) obj3;
                TLObject tLObject = (TLObject) obj2;
                qzc qzcVar = (qzc) obj;
                HashMap hashMap = sh8Var.h;
                ArrayList arrayList = sh8Var.f;
                ArrayList arrayList2 = sh8Var.n;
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
                    rh4.v(1, arrayList2);
                }
                sh8Var.p0();
                if (i15 != sh8Var.H) {
                    return;
                }
                int size2 = arrayList.size();
                if (tLObject != null) {
                    kad kadVar = (kad) tLObject;
                    sh8Var.x = kadVar.next_offset;
                    int i17 = 0;
                    int i18 = 0;
                    for (int size3 = kadVar.results.size(); i17 < size3; size3 = i2) {
                        frb frbVar = kadVar.results.get(i17);
                        if (z3 ? "gif".equals(frbVar.type) : "photo".equals(frbVar.type)) {
                            if (!hashMap.containsKey(frbVar.id)) {
                                yu6 yu6Var = new yu6();
                                if (!z3) {
                                    i2 = size3;
                                    TLRPC.Photo photo2 = frbVar.photo;
                                    if (photo2 != null) {
                                        TLRPC.PhotoSize y = og4.y(photo2.sizes, nm.b1(false), false, null, false);
                                        TLRPC.PhotoSize y2 = og4.y(frbVar.photo.sizes, yv7.q5, false, null, false);
                                        if (y != null) {
                                            yu6Var.E = y.w;
                                            yu6Var.F = y.h;
                                            yu6Var.L = y;
                                            yu6Var.K = frbVar.photo;
                                            yu6Var.G = y.size;
                                            yu6Var.M = y2;
                                            yu6Var.B = frbVar.id;
                                            yu6Var.H = z3;
                                            yu6Var.N = frbVar;
                                            HashMap hashMap2 = new HashMap();
                                            yu6Var.O = hashMap2;
                                            hashMap2.put("id", frbVar.id);
                                            yu6Var.O.put("query_id", String.valueOf(kadVar.query_id));
                                            yu6Var.O.put("bot_name", n6f.p(qzcVar));
                                            arrayList.add(yu6Var);
                                            hashMap.put(yu6Var.B, yu6Var);
                                            i18++;
                                        }
                                    }
                                    if (frbVar.content == null) {
                                    }
                                } else if (frbVar.document != null) {
                                    for (int i19 = 0; i19 < frbVar.document.attributes.size(); i19++) {
                                        TLRPC.DocumentAttribute documentAttribute = frbVar.document.attributes.get(i19);
                                        if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                                            yu6Var.E = documentAttribute.w;
                                            yu6Var.F = documentAttribute.h;
                                            yu6Var.J = frbVar.document;
                                            yu6Var.G = 0;
                                            photo = frbVar.photo;
                                            if (photo == null) {
                                                i2 = size3;
                                                TLRPC.PhotoSize y3 = og4.y(photo.sizes, sh8Var.V, true, null, false);
                                                if (y3 != null) {
                                                    frbVar.document.thumbs.add(y3);
                                                    frbVar.document.flags |= 1;
                                                }
                                            } else {
                                                i2 = size3;
                                            }
                                            yu6Var.B = frbVar.id;
                                            yu6Var.H = z3;
                                            yu6Var.N = frbVar;
                                            HashMap hashMap22 = new HashMap();
                                            yu6Var.O = hashMap22;
                                            hashMap22.put("id", frbVar.id);
                                            yu6Var.O.put("query_id", String.valueOf(kadVar.query_id));
                                            yu6Var.O.put("bot_name", n6f.p(qzcVar));
                                            arrayList.add(yu6Var);
                                            hashMap.put(yu6Var.B, yu6Var);
                                            i18++;
                                        }
                                    }
                                    yu6Var.J = frbVar.document;
                                    yu6Var.G = 0;
                                    photo = frbVar.photo;
                                    if (photo == null) {
                                    }
                                    yu6Var.B = frbVar.id;
                                    yu6Var.H = z3;
                                    yu6Var.N = frbVar;
                                    HashMap hashMap222 = new HashMap();
                                    yu6Var.O = hashMap222;
                                    hashMap222.put("id", frbVar.id);
                                    yu6Var.O.put("query_id", String.valueOf(kadVar.query_id));
                                    yu6Var.O.put("bot_name", n6f.p(qzcVar));
                                    arrayList.add(yu6Var);
                                    hashMap.put(yu6Var.B, yu6Var);
                                    i18++;
                                } else {
                                    i2 = size3;
                                    if (frbVar.content == null) {
                                        int i20 = 0;
                                        while (true) {
                                            if (i20 < frbVar.content.attributes.size()) {
                                                TLRPC.DocumentAttribute documentAttribute2 = frbVar.content.attributes.get(i20);
                                                if (documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize) {
                                                    yu6Var.E = documentAttribute2.w;
                                                    yu6Var.F = documentAttribute2.h;
                                                } else {
                                                    i20++;
                                                }
                                            }
                                        }
                                        f2d f2dVar = frbVar.thumb;
                                        if (f2dVar != null) {
                                            yu6Var.D = f2dVar.url;
                                        } else {
                                            yu6Var.D = null;
                                        }
                                        f2d f2dVar2 = frbVar.content;
                                        yu6Var.C = f2dVar2.url;
                                        yu6Var.G = z3 ? 0 : f2dVar2.size;
                                        yu6Var.B = frbVar.id;
                                        yu6Var.H = z3;
                                        yu6Var.N = frbVar;
                                        HashMap hashMap2222 = new HashMap();
                                        yu6Var.O = hashMap2222;
                                        hashMap2222.put("id", frbVar.id);
                                        yu6Var.O.put("query_id", String.valueOf(kadVar.query_id));
                                        yu6Var.O.put("bot_name", n6f.p(qzcVar));
                                        arrayList.add(yu6Var);
                                        hashMap.put(yu6Var.B, yu6Var);
                                        i18++;
                                    }
                                }
                                i17++;
                            }
                        }
                        i2 = size3;
                        i17++;
                    }
                    sh8Var.s = size2 == arrayList.size() || sh8Var.x == null;
                    i = i18;
                } else {
                    i = 0;
                }
                sh8Var.r = false;
                if (i != 0) {
                    sh8Var.P.p(size2, i);
                } else if (sh8Var.s) {
                    z = true;
                    sh8Var.P.s(arrayList.size() - 1);
                    if (arrayList.size() > 0) {
                        sh8Var.R.e(false, z);
                        return;
                    }
                    return;
                }
                z = true;
                if (arrayList.size() > 0) {
                }
                break;
            case 2:
                final mq9 mq9Var = (mq9) obj4;
                ?? r4 = (Uri) obj3;
                String str5 = (String) obj2;
                final nm0 nm0Var = (nm0) obj;
                try {
                    str = nm.V0(r4);
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    str = null;
                }
                final boolean z4 = this.c;
                final int i21 = this.b;
                if (str == null || !mq1.u(str)) {
                    Context context = mq9Var.getContext();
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
                                            tg4.g(e, true);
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
                                    File file = new File(og4.B(4), "rich_external_" + (-i21) + "_" + fna.p() + "." + extensionFromMimeType);
                                    fileOutputStream = new FileOutputStream(file);
                                    try {
                                        nm.D(r4, fileOutputStream);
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
                                        tg4.g(e, true);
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
                if (str2 == null || !mq1.u(str2)) {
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
                                            tg4.g(e, true);
                                            if (mediaMetadataRetriever != null) {
                                            }
                                            i5 = 0;
                                            if (!z4) {
                                            }
                                            intValue = 0;
                                            nm.h3(new Runnable() { // from class: op9
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    boolean z5 = z4;
                                                    uu6 uu6Var = new uu6(i21, str2, z5 ? i5 : 0, z5, i9, i8);
                                                    uu6Var.J = i7;
                                                    uu6Var.K = intValue;
                                                    mq9 mq9Var2 = mq9.this;
                                                    nm0 nm0Var2 = nm0Var;
                                                    if (nm0Var2 == null || !mq9.I3(nm0Var2.b)) {
                                                        mq9Var2.j2(uu6Var);
                                                    } else {
                                                        mq9Var2.Y1(nm0Var2, uu6Var);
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
                                            tg4.g(e, true);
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
                                            nm.h3(new Runnable() { // from class: op9
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    boolean z5 = z4;
                                                    uu6 uu6Var = new uu6(i21, str2, z5 ? i5 : 0, z5, i9, i8);
                                                    uu6Var.J = i7;
                                                    uu6Var.K = intValue;
                                                    mq9 mq9Var2 = mq9.this;
                                                    nm0 nm0Var2 = nm0Var;
                                                    if (nm0Var2 == null || !mq9.I3(nm0Var2.b)) {
                                                        mq9Var2.j2(uu6Var);
                                                    } else {
                                                        mq9Var2.Y1(nm0Var2, uu6Var);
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
                                    tg4.g(e, true);
                                    if (mediaMetadataRetriever != null) {
                                    }
                                    i5 = 0;
                                    if (!z4) {
                                    }
                                    intValue = 0;
                                    nm.h3(new Runnable() { // from class: op9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            boolean z5 = z4;
                                            uu6 uu6Var = new uu6(i21, str2, z5 ? i5 : 0, z5, i9, i8);
                                            uu6Var.J = i7;
                                            uu6Var.K = intValue;
                                            mq9 mq9Var2 = mq9.this;
                                            nm0 nm0Var2 = nm0Var;
                                            if (nm0Var2 == null || !mq9.I3(nm0Var2.b)) {
                                                mq9Var2.j2(uu6Var);
                                            } else {
                                                mq9Var2.Y1(nm0Var2, uu6Var);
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
                            tg4.g(e10, true);
                        }
                        try {
                            P0 = nm.P0(str2);
                            i6 = ((Integer) P0.first).intValue();
                        } catch (Exception e11) {
                            e = e11;
                            i6 = 0;
                        }
                        try {
                            i7 = i6;
                            i8 = i3;
                            i9 = i4;
                            intValue = ((Integer) P0.second).intValue();
                        } catch (Exception e12) {
                            e = e12;
                            tg4.g(e, true);
                            i7 = i6;
                            i8 = i3;
                            i9 = i4;
                            intValue = 0;
                            nm.h3(new Runnable() { // from class: op9
                                @Override // java.lang.Runnable
                                public final void run() {
                                    boolean z5 = z4;
                                    uu6 uu6Var = new uu6(i21, str2, z5 ? i5 : 0, z5, i9, i8);
                                    uu6Var.J = i7;
                                    uu6Var.K = intValue;
                                    mq9 mq9Var2 = mq9.this;
                                    nm0 nm0Var2 = nm0Var;
                                    if (nm0Var2 == null || !mq9.I3(nm0Var2.b)) {
                                        mq9Var2.j2(uu6Var);
                                    } else {
                                        mq9Var2.Y1(nm0Var2, uu6Var);
                                    }
                                }
                            });
                            return;
                        }
                        nm.h3(new Runnable() { // from class: op9
                            @Override // java.lang.Runnable
                            public final void run() {
                                boolean z5 = z4;
                                uu6 uu6Var = new uu6(i21, str2, z5 ? i5 : 0, z5, i9, i8);
                                uu6Var.J = i7;
                                uu6Var.K = intValue;
                                mq9 mq9Var2 = mq9.this;
                                nm0 nm0Var2 = nm0Var;
                                if (nm0Var2 == null || !mq9.I3(nm0Var2.b)) {
                                    mq9Var2.j2(uu6Var);
                                } else {
                                    mq9Var2.Y1(nm0Var2, uu6Var);
                                }
                            }
                        });
                        return;
                    }
                    i8 = i3;
                    i9 = i4;
                    i7 = 0;
                    intValue = 0;
                    nm.h3(new Runnable() { // from class: op9
                        @Override // java.lang.Runnable
                        public final void run() {
                            boolean z5 = z4;
                            uu6 uu6Var = new uu6(i21, str2, z5 ? i5 : 0, z5, i9, i8);
                            uu6Var.J = i7;
                            uu6Var.K = intValue;
                            mq9 mq9Var2 = mq9.this;
                            nm0 nm0Var2 = nm0Var;
                            if (nm0Var2 == null || !mq9.I3(nm0Var2.b)) {
                                mq9Var2.j2(uu6Var);
                            } else {
                                mq9Var2.Y1(nm0Var2, uu6Var);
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
                nm.h3(new Runnable() { // from class: op9
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z5 = z4;
                        uu6 uu6Var = new uu6(i21, str2, z5 ? i5 : 0, z5, i9, i8);
                        uu6Var.J = i7;
                        uu6Var.K = intValue;
                        mq9 mq9Var2 = mq9.this;
                        nm0 nm0Var2 = nm0Var;
                        if (nm0Var2 == null || !mq9.I3(nm0Var2.b)) {
                            mq9Var2.j2(uu6Var);
                        } else {
                            mq9Var2.Y1(nm0Var2, uu6Var);
                        }
                    }
                });
                return;
            case 3:
                vfa vfaVar = (vfa) obj4;
                TLMethod tLMethod = (TLMethod) obj3;
                hfa hfaVar = (hfa) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                if (tLMethod instanceof y2e) {
                    y2e y2eVar = (y2e) tLMethod;
                    int size4 = y2eVar.multi_media.size();
                    z2 = false;
                    while (i11 < size4) {
                        if (i15 >= 0) {
                            i11 = i15 != i11 ? i11 + 1 : 0;
                            vfaVar.h0(((xa7) arrayList3.get(i11)).j1(), z3);
                            t7cVar = y2eVar.multi_media.get(i11);
                            inputMedia3 = t7cVar.media;
                            if (!(inputMedia3 instanceof TLRPC.TL_inputMediaPhoto)) {
                                t7cVar.media = (TLRPC.InputMedia) hfaVar.A.get(i11);
                            } else if (inputMedia3 instanceof TLRPC.TL_inputMediaDocument) {
                                t7cVar.media = (TLRPC.InputMedia) hfaVar.A.get(i11);
                            }
                            hfaVar.o = (daf) hfaVar.w.get(i11);
                            hfaVar.l = (String) hfaVar.v.get(i11);
                            TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) hfaVar.u.get(i11);
                            hfaVar.g = photoSize;
                            hfaVar.p = true;
                            if (t7cVar.media.file != null || photoSize != null) {
                                z2 = true;
                            }
                            vfaVar.L(hfaVar, i11);
                        } else {
                            if (hfaVar.y.get(i11) == null) {
                            }
                            vfaVar.h0(((xa7) arrayList3.get(i11)).j1(), z3);
                            t7cVar = y2eVar.multi_media.get(i11);
                            inputMedia3 = t7cVar.media;
                            if (!(inputMedia3 instanceof TLRPC.TL_inputMediaPhoto)) {
                            }
                            hfaVar.o = (daf) hfaVar.w.get(i11);
                            hfaVar.l = (String) hfaVar.v.get(i11);
                            TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) hfaVar.u.get(i11);
                            hfaVar.g = photoSize2;
                            hfaVar.p = true;
                            if (t7cVar.media.file != null) {
                            }
                            z2 = true;
                            vfaVar.L(hfaVar, i11);
                        }
                    }
                } else if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                    TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia = (TLRPC.TL_inputMediaPaidMedia) ((TLRPC.TL_messages_sendMedia) tLMethod).media;
                    int size5 = tL_inputMediaPaidMedia.extended_media.size();
                    boolean z5 = false;
                    while (i10 < size5) {
                        if (i15 >= 0) {
                            i10 = i15 != i10 ? i10 + 1 : 0;
                            vfaVar.h0(((xa7) arrayList3.get(i10)).j1(), z3);
                            inputMedia = tL_inputMediaPaidMedia.extended_media.get(i10);
                            if (inputMedia instanceof TLRPC.TL_inputMediaPhoto) {
                                if (inputMedia instanceof TLRPC.TL_inputMediaDocument) {
                                    ArrayList<TLRPC.InputMedia> arrayList4 = tL_inputMediaPaidMedia.extended_media;
                                    inputMedia2 = (TLRPC.InputMedia) hfaVar.A.get(i10);
                                    arrayList4.set(i10, inputMedia2);
                                }
                                hfaVar.o = (daf) hfaVar.w.get(i10);
                                hfaVar.l = (String) hfaVar.v.get(i10);
                                TLRPC.PhotoSize photoSize3 = (TLRPC.PhotoSize) hfaVar.u.get(i10);
                                hfaVar.g = photoSize3;
                                hfaVar.p = true;
                                if (inputMedia.file != null || photoSize3 != null) {
                                    z5 = true;
                                }
                                vfaVar.L(hfaVar, i10);
                            } else {
                                ArrayList<TLRPC.InputMedia> arrayList5 = tL_inputMediaPaidMedia.extended_media;
                                inputMedia2 = (TLRPC.InputMedia) hfaVar.A.get(i10);
                                arrayList5.set(i10, inputMedia2);
                            }
                            inputMedia = inputMedia2;
                            hfaVar.o = (daf) hfaVar.w.get(i10);
                            hfaVar.l = (String) hfaVar.v.get(i10);
                            TLRPC.PhotoSize photoSize32 = (TLRPC.PhotoSize) hfaVar.u.get(i10);
                            hfaVar.g = photoSize32;
                            hfaVar.p = true;
                            if (inputMedia.file != null) {
                            }
                            z5 = true;
                            vfaVar.L(hfaVar, i10);
                        } else {
                            if (hfaVar.y.get(i10) == null) {
                            }
                            vfaVar.h0(((xa7) arrayList3.get(i10)).j1(), z3);
                            inputMedia = tL_inputMediaPaidMedia.extended_media.get(i10);
                            if (inputMedia instanceof TLRPC.TL_inputMediaPhoto) {
                            }
                            inputMedia = inputMedia2;
                            hfaVar.o = (daf) hfaVar.w.get(i10);
                            hfaVar.l = (String) hfaVar.v.get(i10);
                            TLRPC.PhotoSize photoSize322 = (TLRPC.PhotoSize) hfaVar.u.get(i10);
                            hfaVar.g = photoSize322;
                            hfaVar.p = true;
                            if (inputMedia.file != null) {
                            }
                            z5 = true;
                            vfaVar.L(hfaVar, i10);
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
                    TLRPC.Message message = ((xa7) arrayList3.get(i22)).k;
                    vfaVar.getMessagesStorage().R0(z3 ? 1 : 0, message);
                    message.send_state = 2;
                    message.errorAllowedPriceStars = 0L;
                    message.errorNewPriceStars = 0L;
                    vfaVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                    vfaVar.c0(message.id);
                    vfaVar.h0(message.id, z3);
                }
                return;
            case 4:
                nva nvaVar = (nva) obj4;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj3;
                xa7 xa7Var = (xa7) obj2;
                od2 od2Var2 = (od2) obj;
                RLottieNative[] rLottieNativeArr = nvaVar.h1;
                RLottieNative[] rLottieNativeArr2 = nvaVar.k1;
                int[] iArr = nvaVar.e;
                if (nvaVar.Y0) {
                    nm.h3(new lva(nvaVar, (byte) 0));
                    return;
                }
                int i23 = 0;
                boolean z6 = false;
                while (true) {
                    int length = rLottieNativeArr2.length + 2;
                    int i24 = this.b;
                    if (i23 >= length) {
                        od2 od2Var3 = od2Var2;
                        if (z6) {
                            nm.h3(new lva(nvaVar, (byte) 1));
                            return;
                        } else {
                            nm.h3(new rt1(nvaVar, z3, i24, od2Var3));
                            return;
                        }
                    }
                    if (i23 <= 2) {
                        if (rLottieNativeArr2[i23] == null) {
                            if (i23 == 0) {
                                int i25 = nvaVar.d1;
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
                                    og4.I(b6f.w0);
                                    z22 = nm.z2(og4.M(document, null, r13, r13), 0);
                                    if (TextUtils.isEmpty(z22)) {
                                        tL_messages_stickerSet = tL_messages_stickerSet2;
                                        od2Var = od2Var2;
                                        RLottieNative b2 = RLottieNative.b(z22, iArr, null, null);
                                        if (i23 <= 2) {
                                            rLottieNativeArr2[i23] = b2;
                                            nvaVar.l1[i23] = iArr[0];
                                        } else {
                                            rLottieNativeArr[i23 == 3 ? 0 : i13] = b2;
                                            nvaVar.i1[i23 == 3 ? 0 : i13] = iArr[0];
                                        }
                                    } else {
                                        tL_messages_stickerSet = tL_messages_stickerSet2;
                                        mva mvaVar = new mva(document, i24, xa7Var, od2Var2, tL_messages_stickerSet, (byte) 0);
                                        od2Var = od2Var2;
                                        nm.h3(mvaVar);
                                        z6 = true;
                                    }
                                }
                                i13 = i14;
                                TLRPC.Document document2 = tL_messages_stickerSet2.documents.get(i12);
                                og4.I(b6f.w0);
                                z22 = nm.z2(og4.M(document2, null, r13, r13), 0);
                                if (TextUtils.isEmpty(z22)) {
                                }
                            } else if (i23 == r13) {
                                int i26 = nvaVar.e1;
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
                                    og4.I(b6f.w0);
                                    z22 = nm.z2(og4.M(document22, null, r13, r13), 0);
                                    if (TextUtils.isEmpty(z22)) {
                                    }
                                }
                                i13 = i14;
                                TLRPC.Document document222 = tL_messages_stickerSet2.documents.get(i12);
                                og4.I(b6f.w0);
                                z22 = nm.z2(og4.M(document222, null, r13, r13), 0);
                                if (TextUtils.isEmpty(z22)) {
                                }
                            } else {
                                int i27 = nvaVar.f1;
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
                                    og4.I(b6f.w0);
                                    z22 = nm.z2(og4.M(document2222, null, r13, r13), 0);
                                    if (TextUtils.isEmpty(z22)) {
                                    }
                                }
                                i13 = i14;
                                TLRPC.Document document22222 = tL_messages_stickerSet2.documents.get(i12);
                                og4.I(b6f.w0);
                                z22 = nm.z2(og4.M(document22222, null, r13, r13), 0);
                                if (TextUtils.isEmpty(z22)) {
                                }
                            }
                        }
                        tL_messages_stickerSet = tL_messages_stickerSet2;
                        i13 = i14;
                        od2Var = od2Var2;
                    } else {
                        if (rLottieNativeArr[i23] == null) {
                            if (i23 == 3) {
                                i13 = i14;
                                i12 = r13;
                                TLRPC.Document document222222 = tL_messages_stickerSet2.documents.get(i12);
                                og4.I(b6f.w0);
                                z22 = nm.z2(og4.M(document222222, null, r13, r13), 0);
                                if (TextUtils.isEmpty(z22)) {
                                }
                            } else {
                                i12 = 2;
                                i13 = i14;
                                TLRPC.Document document2222222 = tL_messages_stickerSet2.documents.get(i12);
                                og4.I(b6f.w0);
                                z22 = nm.z2(og4.M(document2222222, null, r13, r13), 0);
                                if (TextUtils.isEmpty(z22)) {
                                }
                            }
                        }
                        tL_messages_stickerSet = tL_messages_stickerSet2;
                        i13 = i14;
                        od2Var = od2Var2;
                    }
                    i23++;
                    od2Var2 = od2Var;
                    tL_messages_stickerSet2 = tL_messages_stickerSet;
                    i14 = i13;
                    r13 = true;
                }
            default:
                yhf.a = 0L;
                yhf.g((Activity) obj4, this.b, (h4c) obj3, this.c, (a1c) obj2, (HashSet) obj);
                return;
        }
    }

    public /* synthetic */ ca5(mq9 mq9Var, Uri uri, boolean z, String str, int i, nm0 nm0Var) {
        this.a = (byte) 2;
        this.d = mq9Var;
        this.e = uri;
        this.c = z;
        this.f = str;
        this.b = i;
        this.h = nm0Var;
    }

    public /* synthetic */ ca5(Activity activity, int i, h4c h4cVar, boolean z, a1c a1cVar, HashSet hashSet) {
        this.a = (byte) 5;
        this.d = activity;
        this.b = i;
        this.e = h4cVar;
        this.c = z;
        this.f = a1cVar;
        this.h = hashSet;
    }

    public /* synthetic */ ca5(Object obj, TLObject tLObject, int i, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = tLObject;
        this.b = i;
        this.f = obj2;
        this.h = obj3;
        this.c = z;
    }

    public /* synthetic */ ca5(c cVar, boolean z, oa5 oa5Var, fjd fjdVar, int i, w7f w7fVar) {
        this.a = (byte) 0;
        this.d = cVar;
        this.c = z;
        this.e = oa5Var;
        this.f = fjdVar;
        this.b = i;
        this.h = w7fVar;
    }
}
