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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class j75 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ j75(pe8 pe8Var, String str, int i, TLObject tLObject, boolean z, s8d s8dVar) {
        this.a = (byte) 1;
        this.d = pe8Var;
        this.e = str;
        this.b = i;
        this.f = tLObject;
        this.c = z;
        this.h = s8dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0257 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x03d0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:204:0x03be A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:231:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0352 A[Catch: Exception -> 0x0355, TRY_ENTER, TRY_LEAVE, TryCatch #20 {Exception -> 0x0355, blocks: (B:240:0x02da, B:267:0x0352), top: B:233:0x02cc }] */
    /* JADX WARN: Removed duplicated region for block: B:268:0x034d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0438 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:283:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0433 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:348:0x04fb  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0518  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x0555  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x05cb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:400:0x0605  */
    /* JADX WARN: Removed duplicated region for block: B:402:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0199  */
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
        FileOutputStream fileOutputStream;
        InputStream inputStream;
        String extensionFromMimeType;
        final String str2;
        int i3;
        int i4;
        MediaMetadataRetriever mediaMetadataRetriever;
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
        v2c v2cVar;
        v2c v2cVar2;
        int i11;
        m6c m6cVar;
        v2c v2cVar3;
        int i12;
        int i13;
        dpd dpdVar;
        hc2 hc2Var;
        String z22;
        byte b = this.a;
        int i14 = 4;
        int i15 = this.b;
        boolean z3 = this.c;
        WalletEngine2.ImportedWalletProof importedWalletProof = null;
        r11 = null;
        MediaMetadataRetriever mediaMetadataRetriever2 = null;
        InputStream inputStream2 = null;
        boolean z4 = true;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                c cVar = (c) obj4;
                v75 v75Var = (v75) obj3;
                yud yudVar = (yud) obj2;
                rjf rjfVar = (rjf) obj;
                try {
                    try {
                        String str3 = yudVar.domain;
                        WalletEngine2.ImportedWalletProof createImportProof = z3 ? WalletEngine2.createImportProof(v75Var, str3, yudVar.payload, i15) : WalletEngine2.createOwnershipProof(v75Var, str3, yudVar.payload, i15);
                        v75Var.close();
                        importedWalletProof = createImportProof;
                        e = null;
                    } catch (Exception e) {
                        e = e;
                        c.p("createImportProof", e);
                        v75Var.close();
                    }
                    pm.h3(new ih4(cVar, importedWalletProof, e, rjfVar));
                    return;
                } catch (Throwable th) {
                    v75Var.close();
                    throw th;
                }
            case 1:
                pe8 pe8Var = (pe8) obj4;
                String str4 = (String) obj3;
                TLObject tLObject = (TLObject) obj2;
                s8d s8dVar = (s8d) obj;
                HashMap hashMap = pe8Var.h;
                ArrayList arrayList = pe8Var.f;
                ArrayList arrayList2 = pe8Var.n;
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
                    of4.w(1, arrayList2);
                }
                pe8Var.o0();
                if (i15 != pe8Var.H) {
                    return;
                }
                int size2 = arrayList.size();
                if (tLObject != null) {
                    kld kldVar = (kld) tLObject;
                    pe8Var.x = kldVar.next_offset;
                    int i17 = 0;
                    int i18 = 0;
                    for (int size3 = kldVar.results.size(); i17 < size3; size3 = i2) {
                        pmb pmbVar = kldVar.results.get(i17);
                        if (z3 ? "gif".equals(pmbVar.type) : "photo".equals(pmbVar.type)) {
                            if (!hashMap.containsKey(pmbVar.id)) {
                                hs6 hs6Var = new hs6();
                                if (!z3) {
                                    i2 = size3;
                                    TLRPC.Photo photo2 = pmbVar.photo;
                                    if (photo2 != null) {
                                        TLRPC.PhotoSize y = le4.y(photo2.sizes, pm.b1(false), false, null, false);
                                        TLRPC.PhotoSize y2 = le4.y(pmbVar.photo.sizes, ws7.q5, false, null, false);
                                        if (y != null) {
                                            hs6Var.E = y.w;
                                            hs6Var.F = y.h;
                                            hs6Var.L = y;
                                            hs6Var.K = pmbVar.photo;
                                            hs6Var.G = y.size;
                                            hs6Var.M = y2;
                                            hs6Var.B = pmbVar.id;
                                            hs6Var.H = z3;
                                            hs6Var.N = pmbVar;
                                            HashMap hashMap2 = new HashMap();
                                            hs6Var.O = hashMap2;
                                            hashMap2.put("id", pmbVar.id);
                                            hs6Var.O.put("query_id", String.valueOf(kldVar.query_id));
                                            hs6Var.O.put("bot_name", iif.p(s8dVar));
                                            arrayList.add(hs6Var);
                                            hashMap.put(hs6Var.B, hs6Var);
                                            i18++;
                                        }
                                    }
                                    if (pmbVar.content == null) {
                                    }
                                } else if (pmbVar.document != null) {
                                    for (int i19 = 0; i19 < pmbVar.document.attributes.size(); i19++) {
                                        jvb jvbVar = pmbVar.document.attributes.get(i19);
                                        if ((jvbVar instanceof ovb) || (jvbVar instanceof qvb)) {
                                            hs6Var.E = jvbVar.w;
                                            hs6Var.F = jvbVar.h;
                                            hs6Var.J = pmbVar.document;
                                            hs6Var.G = 0;
                                            photo = pmbVar.photo;
                                            if (photo == null) {
                                                i2 = size3;
                                                TLRPC.PhotoSize y3 = le4.y(photo.sizes, pe8Var.V, true, null, false);
                                                if (y3 != null) {
                                                    pmbVar.document.thumbs.add(y3);
                                                    pmbVar.document.flags |= 1;
                                                }
                                            } else {
                                                i2 = size3;
                                            }
                                            hs6Var.B = pmbVar.id;
                                            hs6Var.H = z3;
                                            hs6Var.N = pmbVar;
                                            HashMap hashMap22 = new HashMap();
                                            hs6Var.O = hashMap22;
                                            hashMap22.put("id", pmbVar.id);
                                            hs6Var.O.put("query_id", String.valueOf(kldVar.query_id));
                                            hs6Var.O.put("bot_name", iif.p(s8dVar));
                                            arrayList.add(hs6Var);
                                            hashMap.put(hs6Var.B, hs6Var);
                                            i18++;
                                        }
                                    }
                                    hs6Var.J = pmbVar.document;
                                    hs6Var.G = 0;
                                    photo = pmbVar.photo;
                                    if (photo == null) {
                                    }
                                    hs6Var.B = pmbVar.id;
                                    hs6Var.H = z3;
                                    hs6Var.N = pmbVar;
                                    HashMap hashMap222 = new HashMap();
                                    hs6Var.O = hashMap222;
                                    hashMap222.put("id", pmbVar.id);
                                    hs6Var.O.put("query_id", String.valueOf(kldVar.query_id));
                                    hs6Var.O.put("bot_name", iif.p(s8dVar));
                                    arrayList.add(hs6Var);
                                    hashMap.put(hs6Var.B, hs6Var);
                                    i18++;
                                } else {
                                    i2 = size3;
                                    if (pmbVar.content == null) {
                                        int i20 = 0;
                                        while (true) {
                                            if (i20 < pmbVar.content.attributes.size()) {
                                                jvb jvbVar2 = pmbVar.content.attributes.get(i20);
                                                if (jvbVar2 instanceof ovb) {
                                                    hs6Var.E = jvbVar2.w;
                                                    hs6Var.F = jvbVar2.h;
                                                } else {
                                                    i20++;
                                                }
                                            }
                                        }
                                        ocd ocdVar = pmbVar.thumb;
                                        if (ocdVar != null) {
                                            hs6Var.D = ocdVar.url;
                                        } else {
                                            hs6Var.D = null;
                                        }
                                        ocd ocdVar2 = pmbVar.content;
                                        hs6Var.C = ocdVar2.url;
                                        hs6Var.G = z3 ? 0 : ocdVar2.size;
                                        hs6Var.B = pmbVar.id;
                                        hs6Var.H = z3;
                                        hs6Var.N = pmbVar;
                                        HashMap hashMap2222 = new HashMap();
                                        hs6Var.O = hashMap2222;
                                        hashMap2222.put("id", pmbVar.id);
                                        hs6Var.O.put("query_id", String.valueOf(kldVar.query_id));
                                        hs6Var.O.put("bot_name", iif.p(s8dVar));
                                        arrayList.add(hs6Var);
                                        hashMap.put(hs6Var.B, hs6Var);
                                        i18++;
                                    }
                                }
                                i17++;
                            }
                        }
                        i2 = size3;
                        i17++;
                    }
                    pe8Var.s = size2 == arrayList.size() || pe8Var.x == null;
                    i = i18;
                } else {
                    i = 0;
                }
                pe8Var.r = false;
                if (i != 0) {
                    pe8Var.P.p(size2, i);
                } else if (pe8Var.s) {
                    z = true;
                    pe8Var.P.s(arrayList.size() - 1);
                    if (arrayList.size() > 0) {
                        pe8Var.R.e(false, z);
                        return;
                    }
                    return;
                }
                z = true;
                if (arrayList.size() > 0) {
                }
                break;
            case 2:
                final om9 om9Var = (om9) obj4;
                Uri uri = (Uri) obj3;
                String str5 = (String) obj2;
                final hm0 hm0Var = (hm0) obj;
                try {
                    str = pm.V0(uri);
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    str = null;
                }
                final boolean z5 = this.c;
                final int i21 = this.b;
                if (str == null || !vp1.u(str)) {
                    Context context = om9Var.getContext();
                    try {
                        if (context != null) {
                            try {
                                inputStream = context.getContentResolver().openInputStream(uri);
                            } catch (Exception e3) {
                                e = e3;
                                inputStream = null;
                                fileOutputStream = null;
                            } catch (Throwable th2) {
                                th = th2;
                                fileOutputStream = null;
                                if (inputStream2 != null) {
                                }
                                if (fileOutputStream == null) {
                                }
                            }
                            if (inputStream != null) {
                                if (str5 != null) {
                                    try {
                                        extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(str5);
                                    } catch (Exception e4) {
                                        e = e4;
                                        fileOutputStream = null;
                                        qe4.g(e, true);
                                        if (inputStream != null) {
                                        }
                                        if (fileOutputStream != null) {
                                        }
                                        str = null;
                                        str2 = str;
                                        if (str2 == null) {
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        fileOutputStream = null;
                                        inputStream2 = inputStream;
                                        if (inputStream2 != null) {
                                        }
                                        if (fileOutputStream == null) {
                                        }
                                    }
                                } else {
                                    extensionFromMimeType = null;
                                }
                                if (TextUtils.isEmpty(extensionFromMimeType)) {
                                    extensionFromMimeType = z5 ? "mp4" : "jpg";
                                }
                                File file = new File(le4.B(4), "rich_external_" + (-i21) + "_" + oia.p() + "." + extensionFromMimeType);
                                fileOutputStream = new FileOutputStream(file);
                                try {
                                    try {
                                        pm.D(inputStream, fileOutputStream);
                                        str = file.getAbsolutePath();
                                        try {
                                            inputStream.close();
                                        } catch (Exception unused) {
                                        }
                                        try {
                                            fileOutputStream.close();
                                        } catch (Exception unused2) {
                                        }
                                    } catch (Exception e5) {
                                        e = e5;
                                        qe4.g(e, true);
                                        if (inputStream != null) {
                                            try {
                                                inputStream.close();
                                            } catch (Exception unused3) {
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
                                } catch (Throwable th4) {
                                    th = th4;
                                    inputStream2 = inputStream;
                                    if (inputStream2 != null) {
                                        try {
                                            inputStream2.close();
                                        } catch (Exception unused4) {
                                        }
                                    }
                                    if (fileOutputStream == null) {
                                        throw th;
                                    }
                                    try {
                                        fileOutputStream.close();
                                        throw th;
                                    } catch (Exception unused5) {
                                        throw th;
                                    }
                                }
                            } else if (inputStream != null) {
                                inputStream.close();
                            }
                        }
                    } catch (Exception unused6) {
                    }
                    str = null;
                }
                str2 = str;
                if (str2 == null || !vp1.u(str2)) {
                    return;
                }
                if (z5) {
                    try {
                        try {
                            mediaMetadataRetriever = new MediaMetadataRetriever();
                        } catch (Exception e6) {
                            e = e6;
                        }
                        try {
                            try {
                                mediaMetadataRetriever.setDataSource(str2);
                                String extractMetadata = mediaMetadataRetriever.extractMetadata(18);
                                String extractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                                String extractMetadata3 = mediaMetadataRetriever.extractMetadata(9);
                                i4 = extractMetadata != null ? Integer.parseInt(extractMetadata) : 0;
                                if (extractMetadata2 != null) {
                                    try {
                                        i3 = Integer.parseInt(extractMetadata2);
                                    } catch (Exception e7) {
                                        e = e7;
                                        mediaMetadataRetriever2 = mediaMetadataRetriever;
                                        i3 = 0;
                                        qe4.g(e, true);
                                        if (mediaMetadataRetriever2 != null) {
                                        }
                                        i5 = 0;
                                        if (!z5) {
                                        }
                                        intValue = 0;
                                        pm.h3(new Runnable() { // from class: ql9
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                boolean z6 = z5;
                                                ds6 ds6Var = new ds6(i21, str2, z6 ? i5 : 0, z6, i9, i8);
                                                ds6Var.J = i7;
                                                ds6Var.K = intValue;
                                                om9 om9Var2 = om9.this;
                                                hm0 hm0Var2 = hm0Var;
                                                if (hm0Var2 == null || !om9.I3(hm0Var2.b)) {
                                                    om9Var2.j2(ds6Var);
                                                } else {
                                                    om9Var2.Y1(hm0Var2, ds6Var);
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
                                    } catch (Exception e8) {
                                        e = e8;
                                        mediaMetadataRetriever2 = mediaMetadataRetriever;
                                        qe4.g(e, true);
                                        if (mediaMetadataRetriever2 != null) {
                                        }
                                        i5 = 0;
                                        if (!z5) {
                                        }
                                        intValue = 0;
                                        pm.h3(new Runnable() { // from class: ql9
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                boolean z6 = z5;
                                                ds6 ds6Var = new ds6(i21, str2, z6 ? i5 : 0, z6, i9, i8);
                                                ds6Var.J = i7;
                                                ds6Var.K = intValue;
                                                om9 om9Var2 = om9.this;
                                                hm0 hm0Var2 = hm0Var;
                                                if (hm0Var2 == null || !om9.I3(hm0Var2.b)) {
                                                    om9Var2.j2(ds6Var);
                                                } else {
                                                    om9Var2.Y1(hm0Var2, ds6Var);
                                                }
                                            }
                                        });
                                        return;
                                    }
                                } else {
                                    ceil = 0;
                                }
                                try {
                                    mediaMetadataRetriever.release();
                                } catch (Exception unused7) {
                                }
                                i5 = ceil;
                            } catch (Exception e9) {
                                e = e9;
                                mediaMetadataRetriever2 = mediaMetadataRetriever;
                                i3 = 0;
                                i4 = 0;
                                qe4.g(e, true);
                                if (mediaMetadataRetriever2 != null) {
                                    try {
                                        mediaMetadataRetriever2.release();
                                    } catch (Exception unused8) {
                                    }
                                }
                                i5 = 0;
                                if (!z5) {
                                }
                                intValue = 0;
                                pm.h3(new Runnable() { // from class: ql9
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        boolean z6 = z5;
                                        ds6 ds6Var = new ds6(i21, str2, z6 ? i5 : 0, z6, i9, i8);
                                        ds6Var.J = i7;
                                        ds6Var.K = intValue;
                                        om9 om9Var2 = om9.this;
                                        hm0 hm0Var2 = hm0Var;
                                        if (hm0Var2 == null || !om9.I3(hm0Var2.b)) {
                                            om9Var2.j2(ds6Var);
                                        } else {
                                            om9Var2.Y1(hm0Var2, ds6Var);
                                        }
                                    }
                                });
                                return;
                            }
                            if (!z5) {
                                try {
                                    BitmapFactory.Options options = new BitmapFactory.Options();
                                    options.inJustDecodeBounds = true;
                                    BitmapFactory.decodeFile(str2, options);
                                    i4 = options.outWidth;
                                    i3 = options.outHeight;
                                } catch (Exception e10) {
                                    qe4.g(e10, true);
                                }
                                try {
                                    P0 = pm.P0(str2);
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
                                    qe4.g(e, true);
                                    i7 = i6;
                                    i8 = i3;
                                    i9 = i4;
                                    intValue = 0;
                                    pm.h3(new Runnable() { // from class: ql9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            boolean z6 = z5;
                                            ds6 ds6Var = new ds6(i21, str2, z6 ? i5 : 0, z6, i9, i8);
                                            ds6Var.J = i7;
                                            ds6Var.K = intValue;
                                            om9 om9Var2 = om9.this;
                                            hm0 hm0Var2 = hm0Var;
                                            if (hm0Var2 == null || !om9.I3(hm0Var2.b)) {
                                                om9Var2.j2(ds6Var);
                                            } else {
                                                om9Var2.Y1(hm0Var2, ds6Var);
                                            }
                                        }
                                    });
                                    return;
                                }
                                pm.h3(new Runnable() { // from class: ql9
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        boolean z6 = z5;
                                        ds6 ds6Var = new ds6(i21, str2, z6 ? i5 : 0, z6, i9, i8);
                                        ds6Var.J = i7;
                                        ds6Var.K = intValue;
                                        om9 om9Var2 = om9.this;
                                        hm0 hm0Var2 = hm0Var;
                                        if (hm0Var2 == null || !om9.I3(hm0Var2.b)) {
                                            om9Var2.j2(ds6Var);
                                        } else {
                                            om9Var2.Y1(hm0Var2, ds6Var);
                                        }
                                    }
                                });
                                return;
                            }
                            i8 = i3;
                            i9 = i4;
                            i7 = 0;
                            intValue = 0;
                            pm.h3(new Runnable() { // from class: ql9
                                @Override // java.lang.Runnable
                                public final void run() {
                                    boolean z6 = z5;
                                    ds6 ds6Var = new ds6(i21, str2, z6 ? i5 : 0, z6, i9, i8);
                                    ds6Var.J = i7;
                                    ds6Var.K = intValue;
                                    om9 om9Var2 = om9.this;
                                    hm0 hm0Var2 = hm0Var;
                                    if (hm0Var2 == null || !om9.I3(hm0Var2.b)) {
                                        om9Var2.j2(ds6Var);
                                    } else {
                                        om9Var2.Y1(hm0Var2, ds6Var);
                                    }
                                }
                            });
                            return;
                        } catch (Throwable th5) {
                            th = th5;
                            mediaMetadataRetriever2 = mediaMetadataRetriever;
                            if (mediaMetadataRetriever2 != null) {
                                try {
                                    mediaMetadataRetriever2.release();
                                } catch (Exception unused9) {
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                    }
                } else {
                    i3 = 0;
                    i4 = 0;
                }
                i5 = 0;
                if (!z5) {
                }
                intValue = 0;
                pm.h3(new Runnable() { // from class: ql9
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z6 = z5;
                        ds6 ds6Var = new ds6(i21, str2, z6 ? i5 : 0, z6, i9, i8);
                        ds6Var.J = i7;
                        ds6Var.K = intValue;
                        om9 om9Var2 = om9.this;
                        hm0 hm0Var2 = hm0Var;
                        if (hm0Var2 == null || !om9.I3(hm0Var2.b)) {
                            om9Var2.j2(ds6Var);
                        } else {
                            om9Var2.Y1(hm0Var2, ds6Var);
                        }
                    }
                });
                return;
            case 3:
                hba hbaVar = (hba) obj4;
                TLMethod tLMethod = (TLMethod) obj3;
                waa waaVar = (waa) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                if (tLMethod instanceof wee) {
                    wee weeVar = (wee) tLMethod;
                    int size4 = weeVar.multi_media.size();
                    z2 = false;
                    while (i11 < size4) {
                        if (i15 >= 0) {
                            i11 = i15 != i11 ? i11 + 1 : 0;
                            hbaVar.h0(((z77) arrayList3.get(i11)).j1(), z3);
                            m6cVar = weeVar.multi_media.get(i11);
                            v2cVar3 = m6cVar.media;
                            if (!(v2cVar3 instanceof f3c)) {
                                m6cVar.media = (v2c) waaVar.A.get(i11);
                            } else if (v2cVar3 instanceof y2c) {
                                m6cVar.media = (v2c) waaVar.A.get(i11);
                            }
                            waaVar.o = (bmf) waaVar.w.get(i11);
                            waaVar.l = (String) waaVar.v.get(i11);
                            TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) waaVar.u.get(i11);
                            waaVar.g = photoSize;
                            waaVar.p = true;
                            if (m6cVar.media.file != null || photoSize != null) {
                                z2 = true;
                            }
                            hbaVar.L(waaVar, i11);
                        } else {
                            if (waaVar.y.get(i11) == null) {
                            }
                            hbaVar.h0(((z77) arrayList3.get(i11)).j1(), z3);
                            m6cVar = weeVar.multi_media.get(i11);
                            v2cVar3 = m6cVar.media;
                            if (!(v2cVar3 instanceof f3c)) {
                            }
                            waaVar.o = (bmf) waaVar.w.get(i11);
                            waaVar.l = (String) waaVar.v.get(i11);
                            TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) waaVar.u.get(i11);
                            waaVar.g = photoSize2;
                            waaVar.p = true;
                            if (m6cVar.media.file != null) {
                            }
                            z2 = true;
                            hbaVar.L(waaVar, i11);
                        }
                    }
                } else if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                    d3c d3cVar = (d3c) ((TLRPC.TL_messages_sendMedia) tLMethod).media;
                    int size5 = d3cVar.extended_media.size();
                    boolean z6 = false;
                    while (i10 < size5) {
                        if (i15 >= 0) {
                            i10 = i15 != i10 ? i10 + 1 : 0;
                            hbaVar.h0(((z77) arrayList3.get(i10)).j1(), z3);
                            v2cVar = d3cVar.extended_media.get(i10);
                            if (v2cVar instanceof f3c) {
                                if (v2cVar instanceof y2c) {
                                    ArrayList<v2c> arrayList4 = d3cVar.extended_media;
                                    v2cVar2 = (v2c) waaVar.A.get(i10);
                                    arrayList4.set(i10, v2cVar2);
                                }
                                waaVar.o = (bmf) waaVar.w.get(i10);
                                waaVar.l = (String) waaVar.v.get(i10);
                                TLRPC.PhotoSize photoSize3 = (TLRPC.PhotoSize) waaVar.u.get(i10);
                                waaVar.g = photoSize3;
                                waaVar.p = true;
                                if (v2cVar.file != null || photoSize3 != null) {
                                    z6 = true;
                                }
                                hbaVar.L(waaVar, i10);
                            } else {
                                ArrayList<v2c> arrayList5 = d3cVar.extended_media;
                                v2cVar2 = (v2c) waaVar.A.get(i10);
                                arrayList5.set(i10, v2cVar2);
                            }
                            v2cVar = v2cVar2;
                            waaVar.o = (bmf) waaVar.w.get(i10);
                            waaVar.l = (String) waaVar.v.get(i10);
                            TLRPC.PhotoSize photoSize32 = (TLRPC.PhotoSize) waaVar.u.get(i10);
                            waaVar.g = photoSize32;
                            waaVar.p = true;
                            if (v2cVar.file != null) {
                            }
                            z6 = true;
                            hbaVar.L(waaVar, i10);
                        } else {
                            if (waaVar.y.get(i10) == null) {
                            }
                            hbaVar.h0(((z77) arrayList3.get(i10)).j1(), z3);
                            v2cVar = d3cVar.extended_media.get(i10);
                            if (v2cVar instanceof f3c) {
                            }
                            v2cVar = v2cVar2;
                            waaVar.o = (bmf) waaVar.w.get(i10);
                            waaVar.l = (String) waaVar.v.get(i10);
                            TLRPC.PhotoSize photoSize322 = (TLRPC.PhotoSize) waaVar.u.get(i10);
                            waaVar.g = photoSize322;
                            waaVar.p = true;
                            if (v2cVar.file != null) {
                            }
                            z6 = true;
                            hbaVar.L(waaVar, i10);
                        }
                    }
                    z2 = z6;
                } else {
                    z2 = false;
                }
                if (z2) {
                    return;
                }
                for (int i22 = 0; i22 < arrayList3.size(); i22++) {
                    fac facVar = ((z77) arrayList3.get(i22)).k;
                    hbaVar.getMessagesStorage().S0(z3 ? 1 : 0, facVar);
                    facVar.send_state = 2;
                    facVar.errorAllowedPriceStars = 0L;
                    facVar.errorNewPriceStars = 0L;
                    hbaVar.getNotificationCenter().k(23, Integer.valueOf(facVar.id));
                    hbaVar.c0(facVar.id);
                    hbaVar.h0(facVar.id, z3);
                }
                return;
            case 4:
                qqa qqaVar = (qqa) obj4;
                dpd dpdVar2 = (dpd) obj3;
                z77 z77Var = (z77) obj2;
                hc2 hc2Var2 = (hc2) obj;
                RLottieNative[] rLottieNativeArr = qqaVar.h1;
                RLottieNative[] rLottieNativeArr2 = qqaVar.k1;
                int[] iArr = qqaVar.e;
                if (qqaVar.Y0) {
                    pm.h3(new oqa(qqaVar, (byte) 2));
                    return;
                }
                int i23 = 0;
                boolean z7 = false;
                while (true) {
                    int length = rLottieNativeArr2.length + 2;
                    int i24 = this.b;
                    if (i23 >= length) {
                        hc2 hc2Var3 = hc2Var2;
                        if (z7) {
                            pm.h3(new oqa(qqaVar, (byte) 3));
                            return;
                        } else {
                            pm.h3(new vs1(qqaVar, z3, i24, hc2Var3));
                            return;
                        }
                    }
                    if (i23 <= 2) {
                        if (rLottieNativeArr2[i23] == null) {
                            if (i23 == 0) {
                                int i25 = qqaVar.d1;
                                if (i25 == z4) {
                                    i13 = 5;
                                } else if (i25 == 2) {
                                    i13 = 6;
                                } else if (i25 == 3) {
                                    i13 = 7;
                                } else if (i25 == i14) {
                                    i13 = i14;
                                    i12 = i13;
                                    TLRPC.Document document = dpdVar2.documents.get(i13);
                                    le4.I(zhf.w0);
                                    z22 = pm.z2(le4.M(document, null, z4, z4), 0);
                                    if (TextUtils.isEmpty(z22)) {
                                        dpdVar = dpdVar2;
                                        hc2Var = hc2Var2;
                                        pm.h3(new pqa(document, i24, z77Var, hc2Var2, dpdVar, (byte) 1));
                                        z7 = true;
                                    } else {
                                        dpdVar = dpdVar2;
                                        hc2Var = hc2Var2;
                                        RLottieNative b2 = RLottieNative.b(z22, iArr, null, null);
                                        if (i23 <= 2) {
                                            rLottieNativeArr2[i23] = b2;
                                            qqaVar.l1[i23] = iArr[0];
                                        } else {
                                            rLottieNativeArr[i23 == 3 ? 0 : i12] = b2;
                                            qqaVar.i1[i23 == 3 ? 0 : i12] = iArr[0];
                                        }
                                    }
                                } else {
                                    i13 = 3;
                                }
                                i12 = i14;
                                TLRPC.Document document2 = dpdVar2.documents.get(i13);
                                le4.I(zhf.w0);
                                z22 = pm.z2(le4.M(document2, null, z4, z4), 0);
                                if (TextUtils.isEmpty(z22)) {
                                }
                            } else if (i23 == z4) {
                                int i26 = qqaVar.e1;
                                if (i26 == z4) {
                                    i13 = 11;
                                } else if (i26 == 2) {
                                    i13 = 12;
                                } else if (i26 == 3) {
                                    i13 = 13;
                                } else if (i26 == i14) {
                                    i13 = 10;
                                } else {
                                    i12 = i14;
                                    i13 = 9;
                                    TLRPC.Document document22 = dpdVar2.documents.get(i13);
                                    le4.I(zhf.w0);
                                    z22 = pm.z2(le4.M(document22, null, z4, z4), 0);
                                    if (TextUtils.isEmpty(z22)) {
                                    }
                                }
                                i12 = i14;
                                TLRPC.Document document222 = dpdVar2.documents.get(i13);
                                le4.I(zhf.w0);
                                z22 = pm.z2(le4.M(document222, null, z4, z4), 0);
                                if (TextUtils.isEmpty(z22)) {
                                }
                            } else {
                                int i27 = qqaVar.f1;
                                if (i27 == z4) {
                                    i13 = 17;
                                } else {
                                    if (i27 == 2) {
                                        i12 = i14;
                                        i13 = 18;
                                    } else if (i27 == 3) {
                                        i12 = i14;
                                        i13 = 19;
                                    } else {
                                        i13 = i27 == i14 ? 16 : 15;
                                    }
                                    TLRPC.Document document2222 = dpdVar2.documents.get(i13);
                                    le4.I(zhf.w0);
                                    z22 = pm.z2(le4.M(document2222, null, z4, z4), 0);
                                    if (TextUtils.isEmpty(z22)) {
                                    }
                                }
                                i12 = i14;
                                TLRPC.Document document22222 = dpdVar2.documents.get(i13);
                                le4.I(zhf.w0);
                                z22 = pm.z2(le4.M(document22222, null, z4, z4), 0);
                                if (TextUtils.isEmpty(z22)) {
                                }
                            }
                        }
                        dpdVar = dpdVar2;
                        i12 = i14;
                        hc2Var = hc2Var2;
                    } else {
                        if (rLottieNativeArr[i23] == null) {
                            i12 = i14;
                            i13 = i23 == 3 ? z4 : 2;
                            TLRPC.Document document222222 = dpdVar2.documents.get(i13);
                            le4.I(zhf.w0);
                            z22 = pm.z2(le4.M(document222222, null, z4, z4), 0);
                            if (TextUtils.isEmpty(z22)) {
                            }
                        }
                        dpdVar = dpdVar2;
                        i12 = i14;
                        hc2Var = hc2Var2;
                    }
                    i23++;
                    hc2Var2 = hc2Var;
                    dpdVar2 = dpdVar;
                    i14 = i12;
                    z4 = true;
                }
            default:
                pei.a = 0L;
                pei.g((Activity) obj4, this.b, (c2c) obj3, this.c, (tyb) obj2, (HashSet) obj);
                return;
        }
    }

    public /* synthetic */ j75(om9 om9Var, Uri uri, boolean z, String str, int i, hm0 hm0Var) {
        this.a = (byte) 2;
        this.d = om9Var;
        this.e = uri;
        this.c = z;
        this.f = str;
        this.b = i;
        this.h = hm0Var;
    }

    public /* synthetic */ j75(Activity activity, int i, c2c c2cVar, boolean z, tyb tybVar, HashSet hashSet) {
        this.a = (byte) 5;
        this.d = activity;
        this.b = i;
        this.e = c2cVar;
        this.c = z;
        this.f = tybVar;
        this.h = hashSet;
    }

    public /* synthetic */ j75(Object obj, TLObject tLObject, int i, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = tLObject;
        this.b = i;
        this.f = obj2;
        this.h = obj3;
        this.c = z;
    }

    public /* synthetic */ j75(c cVar, boolean z, v75 v75Var, yud yudVar, int i, rjf rjfVar) {
        this.a = (byte) 0;
        this.d = cVar;
        this.c = z;
        this.e = v75Var;
        this.f = yudVar;
        this.b = i;
        this.h = rjfVar;
    }
}
