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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class n55 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ n55(wb8 wb8Var, String str, int i, TLObject tLObject, boolean z, w8d w8dVar) {
        this.a = (byte) 1;
        this.d = wb8Var;
        this.e = str;
        this.b = i;
        this.f = tLObject;
        this.c = z;
        this.h = w8dVar;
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
        c1c c1cVar;
        c1c c1cVar2;
        int i11;
        w4c w4cVar;
        c1c c1cVar3;
        int i12;
        int i13;
        jpd jpdVar;
        nb2 nb2Var;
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
                z55 z55Var = (z55) obj3;
                dvd dvdVar = (dvd) obj2;
                qjf qjfVar = (qjf) obj;
                try {
                    try {
                        String str3 = dvdVar.domain;
                        WalletEngine2.ImportedWalletProof createImportProof = z3 ? WalletEngine2.createImportProof(z55Var, str3, dvdVar.payload, i15) : WalletEngine2.createOwnershipProof(z55Var, str3, dvdVar.payload, i15);
                        z55Var.close();
                        importedWalletProof = createImportProof;
                        e = null;
                    } catch (Exception e) {
                        e = e;
                        c.p("createImportProof", e);
                        z55Var.close();
                    }
                    pm.h3(new pf4(cVar, importedWalletProof, e, qjfVar));
                    return;
                } catch (Throwable th) {
                    z55Var.close();
                    throw th;
                }
            case 1:
                wb8 wb8Var = (wb8) obj4;
                String str4 = (String) obj3;
                TLObject tLObject = (TLObject) obj2;
                w8d w8dVar = (w8d) obj;
                HashMap hashMap = wb8Var.h;
                ArrayList arrayList = wb8Var.f;
                ArrayList arrayList2 = wb8Var.n;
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
                    vd4.w(1, arrayList2);
                }
                wb8Var.n0();
                if (i15 != wb8Var.H) {
                    return;
                }
                int size2 = arrayList.size();
                if (tLObject != null) {
                    old oldVar = (old) tLObject;
                    wb8Var.x = oldVar.next_offset;
                    int i17 = 0;
                    int i18 = 0;
                    for (int size3 = oldVar.results.size(); i17 < size3; size3 = i2) {
                        ghb ghbVar = oldVar.results.get(i17);
                        if (z3 ? "gif".equals(ghbVar.type) : "photo".equals(ghbVar.type)) {
                            if (!hashMap.containsKey(ghbVar.id)) {
                                zp6 zp6Var = new zp6();
                                if (!z3) {
                                    i2 = size3;
                                    TLRPC.Photo photo2 = ghbVar.photo;
                                    if (photo2 != null) {
                                        qnc y = sc4.y(photo2.sizes, pm.b1(false), false, null, false);
                                        qnc y2 = sc4.y(ghbVar.photo.sizes, jq7.q5, false, null, false);
                                        if (y != null) {
                                            zp6Var.E = y.w;
                                            zp6Var.F = y.h;
                                            zp6Var.L = y;
                                            zp6Var.K = ghbVar.photo;
                                            zp6Var.G = y.size;
                                            zp6Var.M = y2;
                                            zp6Var.B = ghbVar.id;
                                            zp6Var.H = z3;
                                            zp6Var.N = ghbVar;
                                            HashMap hashMap2 = new HashMap();
                                            zp6Var.O = hashMap2;
                                            hashMap2.put("id", ghbVar.id);
                                            zp6Var.O.put("query_id", String.valueOf(oldVar.query_id));
                                            zp6Var.O.put("bot_name", hif.p(w8dVar));
                                            arrayList.add(zp6Var);
                                            hashMap.put(zp6Var.B, zp6Var);
                                            i18++;
                                        }
                                    }
                                    if (ghbVar.content == null) {
                                    }
                                } else if (ghbVar.document != null) {
                                    for (int i19 = 0; i19 < ghbVar.document.attributes.size(); i19++) {
                                        esb esbVar = ghbVar.document.attributes.get(i19);
                                        if ((esbVar instanceof lsb) || (esbVar instanceof psb)) {
                                            zp6Var.E = esbVar.w;
                                            zp6Var.F = esbVar.h;
                                            zp6Var.J = ghbVar.document;
                                            zp6Var.G = 0;
                                            photo = ghbVar.photo;
                                            if (photo == null) {
                                                i2 = size3;
                                                qnc y3 = sc4.y(photo.sizes, wb8Var.V, true, null, false);
                                                if (y3 != null) {
                                                    ghbVar.document.thumbs.add(y3);
                                                    ghbVar.document.flags |= 1;
                                                }
                                            } else {
                                                i2 = size3;
                                            }
                                            zp6Var.B = ghbVar.id;
                                            zp6Var.H = z3;
                                            zp6Var.N = ghbVar;
                                            HashMap hashMap22 = new HashMap();
                                            zp6Var.O = hashMap22;
                                            hashMap22.put("id", ghbVar.id);
                                            zp6Var.O.put("query_id", String.valueOf(oldVar.query_id));
                                            zp6Var.O.put("bot_name", hif.p(w8dVar));
                                            arrayList.add(zp6Var);
                                            hashMap.put(zp6Var.B, zp6Var);
                                            i18++;
                                        }
                                    }
                                    zp6Var.J = ghbVar.document;
                                    zp6Var.G = 0;
                                    photo = ghbVar.photo;
                                    if (photo == null) {
                                    }
                                    zp6Var.B = ghbVar.id;
                                    zp6Var.H = z3;
                                    zp6Var.N = ghbVar;
                                    HashMap hashMap222 = new HashMap();
                                    zp6Var.O = hashMap222;
                                    hashMap222.put("id", ghbVar.id);
                                    zp6Var.O.put("query_id", String.valueOf(oldVar.query_id));
                                    zp6Var.O.put("bot_name", hif.p(w8dVar));
                                    arrayList.add(zp6Var);
                                    hashMap.put(zp6Var.B, zp6Var);
                                    i18++;
                                } else {
                                    i2 = size3;
                                    if (ghbVar.content == null) {
                                        int i20 = 0;
                                        while (true) {
                                            if (i20 < ghbVar.content.attributes.size()) {
                                                esb esbVar2 = ghbVar.content.attributes.get(i20);
                                                if (esbVar2 instanceof lsb) {
                                                    zp6Var.E = esbVar2.w;
                                                    zp6Var.F = esbVar2.h;
                                                } else {
                                                    i20++;
                                                }
                                            }
                                        }
                                        scd scdVar = ghbVar.thumb;
                                        if (scdVar != null) {
                                            zp6Var.D = scdVar.url;
                                        } else {
                                            zp6Var.D = null;
                                        }
                                        scd scdVar2 = ghbVar.content;
                                        zp6Var.C = scdVar2.url;
                                        zp6Var.G = z3 ? 0 : scdVar2.size;
                                        zp6Var.B = ghbVar.id;
                                        zp6Var.H = z3;
                                        zp6Var.N = ghbVar;
                                        HashMap hashMap2222 = new HashMap();
                                        zp6Var.O = hashMap2222;
                                        hashMap2222.put("id", ghbVar.id);
                                        zp6Var.O.put("query_id", String.valueOf(oldVar.query_id));
                                        zp6Var.O.put("bot_name", hif.p(w8dVar));
                                        arrayList.add(zp6Var);
                                        hashMap.put(zp6Var.B, zp6Var);
                                        i18++;
                                    }
                                }
                                i17++;
                            }
                        }
                        i2 = size3;
                        i17++;
                    }
                    wb8Var.s = size2 == arrayList.size() || wb8Var.x == null;
                    i = i18;
                } else {
                    i = 0;
                }
                wb8Var.r = false;
                if (i != 0) {
                    wb8Var.P.p(size2, i);
                } else if (wb8Var.s) {
                    z = true;
                    wb8Var.P.s(arrayList.size() - 1);
                    if (arrayList.size() > 0) {
                        wb8Var.R.e(false, z);
                        return;
                    }
                    return;
                }
                z = true;
                if (arrayList.size() > 0) {
                }
                break;
            case 2:
                final ni9 ni9Var = (ni9) obj4;
                Uri uri = (Uri) obj3;
                String str5 = (String) obj2;
                final em0 em0Var = (em0) obj;
                try {
                    str = pm.V0(uri);
                } catch (Exception e2) {
                    xc4.g(e2, true);
                    str = null;
                }
                final boolean z5 = this.c;
                final int i21 = this.b;
                if (str == null || !op1.u(str)) {
                    Context context = ni9Var.getContext();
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
                                        xc4.g(e, true);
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
                                File file = new File(sc4.B(4), "rich_external_" + (-i21) + "_" + yda.p() + "." + extensionFromMimeType);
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
                                        xc4.g(e, true);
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
                if (str2 == null || !op1.u(str2)) {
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
                                        xc4.g(e, true);
                                        if (mediaMetadataRetriever2 != null) {
                                        }
                                        i5 = 0;
                                        if (!z5) {
                                        }
                                        intValue = 0;
                                        pm.h3(new Runnable() { // from class: sh9
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                boolean z6 = z5;
                                                vp6 vp6Var = new vp6(i21, str2, z6 ? i5 : 0, z6, i9, i8);
                                                vp6Var.J = i7;
                                                vp6Var.K = intValue;
                                                ni9 ni9Var2 = ni9.this;
                                                em0 em0Var2 = em0Var;
                                                if (em0Var2 == null || !ni9.I3(em0Var2.b)) {
                                                    ni9Var2.j2(vp6Var);
                                                } else {
                                                    ni9Var2.Y1(em0Var2, vp6Var);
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
                                        xc4.g(e, true);
                                        if (mediaMetadataRetriever2 != null) {
                                        }
                                        i5 = 0;
                                        if (!z5) {
                                        }
                                        intValue = 0;
                                        pm.h3(new Runnable() { // from class: sh9
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                boolean z6 = z5;
                                                vp6 vp6Var = new vp6(i21, str2, z6 ? i5 : 0, z6, i9, i8);
                                                vp6Var.J = i7;
                                                vp6Var.K = intValue;
                                                ni9 ni9Var2 = ni9.this;
                                                em0 em0Var2 = em0Var;
                                                if (em0Var2 == null || !ni9.I3(em0Var2.b)) {
                                                    ni9Var2.j2(vp6Var);
                                                } else {
                                                    ni9Var2.Y1(em0Var2, vp6Var);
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
                                xc4.g(e, true);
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
                                pm.h3(new Runnable() { // from class: sh9
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        boolean z6 = z5;
                                        vp6 vp6Var = new vp6(i21, str2, z6 ? i5 : 0, z6, i9, i8);
                                        vp6Var.J = i7;
                                        vp6Var.K = intValue;
                                        ni9 ni9Var2 = ni9.this;
                                        em0 em0Var2 = em0Var;
                                        if (em0Var2 == null || !ni9.I3(em0Var2.b)) {
                                            ni9Var2.j2(vp6Var);
                                        } else {
                                            ni9Var2.Y1(em0Var2, vp6Var);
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
                                    xc4.g(e10, true);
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
                                    xc4.g(e, true);
                                    i7 = i6;
                                    i8 = i3;
                                    i9 = i4;
                                    intValue = 0;
                                    pm.h3(new Runnable() { // from class: sh9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            boolean z6 = z5;
                                            vp6 vp6Var = new vp6(i21, str2, z6 ? i5 : 0, z6, i9, i8);
                                            vp6Var.J = i7;
                                            vp6Var.K = intValue;
                                            ni9 ni9Var2 = ni9.this;
                                            em0 em0Var2 = em0Var;
                                            if (em0Var2 == null || !ni9.I3(em0Var2.b)) {
                                                ni9Var2.j2(vp6Var);
                                            } else {
                                                ni9Var2.Y1(em0Var2, vp6Var);
                                            }
                                        }
                                    });
                                    return;
                                }
                                pm.h3(new Runnable() { // from class: sh9
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        boolean z6 = z5;
                                        vp6 vp6Var = new vp6(i21, str2, z6 ? i5 : 0, z6, i9, i8);
                                        vp6Var.J = i7;
                                        vp6Var.K = intValue;
                                        ni9 ni9Var2 = ni9.this;
                                        em0 em0Var2 = em0Var;
                                        if (em0Var2 == null || !ni9.I3(em0Var2.b)) {
                                            ni9Var2.j2(vp6Var);
                                        } else {
                                            ni9Var2.Y1(em0Var2, vp6Var);
                                        }
                                    }
                                });
                                return;
                            }
                            i8 = i3;
                            i9 = i4;
                            i7 = 0;
                            intValue = 0;
                            pm.h3(new Runnable() { // from class: sh9
                                @Override // java.lang.Runnable
                                public final void run() {
                                    boolean z6 = z5;
                                    vp6 vp6Var = new vp6(i21, str2, z6 ? i5 : 0, z6, i9, i8);
                                    vp6Var.J = i7;
                                    vp6Var.K = intValue;
                                    ni9 ni9Var2 = ni9.this;
                                    em0 em0Var2 = em0Var;
                                    if (em0Var2 == null || !ni9.I3(em0Var2.b)) {
                                        ni9Var2.j2(vp6Var);
                                    } else {
                                        ni9Var2.Y1(em0Var2, vp6Var);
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
                pm.h3(new Runnable() { // from class: sh9
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z6 = z5;
                        vp6 vp6Var = new vp6(i21, str2, z6 ? i5 : 0, z6, i9, i8);
                        vp6Var.J = i7;
                        vp6Var.K = intValue;
                        ni9 ni9Var2 = ni9.this;
                        em0 em0Var2 = em0Var;
                        if (em0Var2 == null || !ni9.I3(em0Var2.b)) {
                            ni9Var2.j2(vp6Var);
                        } else {
                            ni9Var2.Y1(em0Var2, vp6Var);
                        }
                    }
                });
                return;
            case 3:
                u6a u6aVar = (u6a) obj4;
                TLMethod tLMethod = (TLMethod) obj3;
                k6a k6aVar = (k6a) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                if (tLMethod instanceof efe) {
                    efe efeVar = (efe) tLMethod;
                    int size4 = efeVar.multi_media.size();
                    z2 = false;
                    while (i11 < size4) {
                        if (i15 >= 0) {
                            i11 = i15 != i11 ? i11 + 1 : 0;
                            u6aVar.h0(((n57) arrayList3.get(i11)).j1(), z3);
                            w4cVar = efeVar.multi_media.get(i11);
                            c1cVar3 = w4cVar.media;
                            if (!(c1cVar3 instanceof o1c)) {
                                w4cVar.media = (c1c) k6aVar.A.get(i11);
                            } else if (c1cVar3 instanceof f1c) {
                                w4cVar.media = (c1c) k6aVar.A.get(i11);
                            }
                            k6aVar.o = (bmf) k6aVar.w.get(i11);
                            k6aVar.l = (String) k6aVar.v.get(i11);
                            qnc qncVar = (qnc) k6aVar.u.get(i11);
                            k6aVar.g = qncVar;
                            k6aVar.p = true;
                            if (w4cVar.media.file != null || qncVar != null) {
                                z2 = true;
                            }
                            u6aVar.L(k6aVar, i11);
                        } else {
                            if (k6aVar.y.get(i11) == null) {
                            }
                            u6aVar.h0(((n57) arrayList3.get(i11)).j1(), z3);
                            w4cVar = efeVar.multi_media.get(i11);
                            c1cVar3 = w4cVar.media;
                            if (!(c1cVar3 instanceof o1c)) {
                            }
                            k6aVar.o = (bmf) k6aVar.w.get(i11);
                            k6aVar.l = (String) k6aVar.v.get(i11);
                            qnc qncVar2 = (qnc) k6aVar.u.get(i11);
                            k6aVar.g = qncVar2;
                            k6aVar.p = true;
                            if (w4cVar.media.file != null) {
                            }
                            z2 = true;
                            u6aVar.L(k6aVar, i11);
                        }
                    }
                } else if (tLMethod instanceof cfe) {
                    m1c m1cVar = (m1c) ((cfe) tLMethod).media;
                    int size5 = m1cVar.extended_media.size();
                    boolean z6 = false;
                    while (i10 < size5) {
                        if (i15 >= 0) {
                            i10 = i15 != i10 ? i10 + 1 : 0;
                            u6aVar.h0(((n57) arrayList3.get(i10)).j1(), z3);
                            c1cVar = m1cVar.extended_media.get(i10);
                            if (c1cVar instanceof o1c) {
                                if (c1cVar instanceof f1c) {
                                    ArrayList<c1c> arrayList4 = m1cVar.extended_media;
                                    c1cVar2 = (c1c) k6aVar.A.get(i10);
                                    arrayList4.set(i10, c1cVar2);
                                }
                                k6aVar.o = (bmf) k6aVar.w.get(i10);
                                k6aVar.l = (String) k6aVar.v.get(i10);
                                qnc qncVar3 = (qnc) k6aVar.u.get(i10);
                                k6aVar.g = qncVar3;
                                k6aVar.p = true;
                                if (c1cVar.file != null || qncVar3 != null) {
                                    z6 = true;
                                }
                                u6aVar.L(k6aVar, i10);
                            } else {
                                ArrayList<c1c> arrayList5 = m1cVar.extended_media;
                                c1cVar2 = (c1c) k6aVar.A.get(i10);
                                arrayList5.set(i10, c1cVar2);
                            }
                            c1cVar = c1cVar2;
                            k6aVar.o = (bmf) k6aVar.w.get(i10);
                            k6aVar.l = (String) k6aVar.v.get(i10);
                            qnc qncVar32 = (qnc) k6aVar.u.get(i10);
                            k6aVar.g = qncVar32;
                            k6aVar.p = true;
                            if (c1cVar.file != null) {
                            }
                            z6 = true;
                            u6aVar.L(k6aVar, i10);
                        } else {
                            if (k6aVar.y.get(i10) == null) {
                            }
                            u6aVar.h0(((n57) arrayList3.get(i10)).j1(), z3);
                            c1cVar = m1cVar.extended_media.get(i10);
                            if (c1cVar instanceof o1c) {
                            }
                            c1cVar = c1cVar2;
                            k6aVar.o = (bmf) k6aVar.w.get(i10);
                            k6aVar.l = (String) k6aVar.v.get(i10);
                            qnc qncVar322 = (qnc) k6aVar.u.get(i10);
                            k6aVar.g = qncVar322;
                            k6aVar.p = true;
                            if (c1cVar.file != null) {
                            }
                            z6 = true;
                            u6aVar.L(k6aVar, i10);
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
                    a9c a9cVar = ((n57) arrayList3.get(i22)).k;
                    u6aVar.getMessagesStorage().S0(z3 ? 1 : 0, a9cVar);
                    a9cVar.send_state = 2;
                    a9cVar.errorAllowedPriceStars = 0L;
                    a9cVar.errorNewPriceStars = 0L;
                    u6aVar.getNotificationCenter().k(23, Integer.valueOf(a9cVar.id));
                    u6aVar.c0(a9cVar.id);
                    u6aVar.h0(a9cVar.id, z3);
                }
                return;
            case 4:
                ula ulaVar = (ula) obj4;
                jpd jpdVar2 = (jpd) obj3;
                n57 n57Var = (n57) obj2;
                nb2 nb2Var2 = (nb2) obj;
                RLottieNative[] rLottieNativeArr = ulaVar.h1;
                RLottieNative[] rLottieNativeArr2 = ulaVar.k1;
                int[] iArr = ulaVar.e;
                if (ulaVar.Y0) {
                    pm.h3(new sla(ulaVar, (byte) 2));
                    return;
                }
                int i23 = 0;
                boolean z7 = false;
                while (true) {
                    int length = rLottieNativeArr2.length + 2;
                    int i24 = this.b;
                    if (i23 >= length) {
                        nb2 nb2Var3 = nb2Var2;
                        if (z7) {
                            pm.h3(new sla(ulaVar, (byte) 3));
                            return;
                        } else {
                            pm.h3(new ms1(ulaVar, z3, i24, nb2Var3));
                            return;
                        }
                    }
                    if (i23 <= 2) {
                        if (rLottieNativeArr2[i23] == null) {
                            if (i23 == 0) {
                                int i25 = ulaVar.d1;
                                if (i25 == z4) {
                                    i13 = 5;
                                } else if (i25 == 2) {
                                    i13 = 6;
                                } else if (i25 == 3) {
                                    i13 = 7;
                                } else if (i25 == i14) {
                                    i13 = i14;
                                    i12 = i13;
                                    dsb dsbVar = jpdVar2.documents.get(i13);
                                    sc4.I(yhf.w0);
                                    z22 = pm.z2(sc4.M(dsbVar, null, z4, z4), 0);
                                    if (TextUtils.isEmpty(z22)) {
                                        jpdVar = jpdVar2;
                                        nb2Var = nb2Var2;
                                        pm.h3(new tla(dsbVar, i24, n57Var, nb2Var2, jpdVar, (byte) 1));
                                        z7 = true;
                                    } else {
                                        jpdVar = jpdVar2;
                                        nb2Var = nb2Var2;
                                        RLottieNative b2 = RLottieNative.b(z22, iArr, null, null);
                                        if (i23 <= 2) {
                                            rLottieNativeArr2[i23] = b2;
                                            ulaVar.l1[i23] = iArr[0];
                                        } else {
                                            rLottieNativeArr[i23 == 3 ? 0 : i12] = b2;
                                            ulaVar.i1[i23 == 3 ? 0 : i12] = iArr[0];
                                        }
                                    }
                                } else {
                                    i13 = 3;
                                }
                                i12 = i14;
                                dsb dsbVar2 = jpdVar2.documents.get(i13);
                                sc4.I(yhf.w0);
                                z22 = pm.z2(sc4.M(dsbVar2, null, z4, z4), 0);
                                if (TextUtils.isEmpty(z22)) {
                                }
                            } else if (i23 == z4) {
                                int i26 = ulaVar.e1;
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
                                    dsb dsbVar22 = jpdVar2.documents.get(i13);
                                    sc4.I(yhf.w0);
                                    z22 = pm.z2(sc4.M(dsbVar22, null, z4, z4), 0);
                                    if (TextUtils.isEmpty(z22)) {
                                    }
                                }
                                i12 = i14;
                                dsb dsbVar222 = jpdVar2.documents.get(i13);
                                sc4.I(yhf.w0);
                                z22 = pm.z2(sc4.M(dsbVar222, null, z4, z4), 0);
                                if (TextUtils.isEmpty(z22)) {
                                }
                            } else {
                                int i27 = ulaVar.f1;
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
                                    dsb dsbVar2222 = jpdVar2.documents.get(i13);
                                    sc4.I(yhf.w0);
                                    z22 = pm.z2(sc4.M(dsbVar2222, null, z4, z4), 0);
                                    if (TextUtils.isEmpty(z22)) {
                                    }
                                }
                                i12 = i14;
                                dsb dsbVar22222 = jpdVar2.documents.get(i13);
                                sc4.I(yhf.w0);
                                z22 = pm.z2(sc4.M(dsbVar22222, null, z4, z4), 0);
                                if (TextUtils.isEmpty(z22)) {
                                }
                            }
                        }
                        jpdVar = jpdVar2;
                        i12 = i14;
                        nb2Var = nb2Var2;
                    } else {
                        if (rLottieNativeArr[i23] == null) {
                            i12 = i14;
                            i13 = i23 == 3 ? z4 : 2;
                            dsb dsbVar222222 = jpdVar2.documents.get(i13);
                            sc4.I(yhf.w0);
                            z22 = pm.z2(sc4.M(dsbVar222222, null, z4, z4), 0);
                            if (TextUtils.isEmpty(z22)) {
                            }
                        }
                        jpdVar = jpdVar2;
                        i12 = i14;
                        nb2Var = nb2Var2;
                    }
                    i23++;
                    nb2Var2 = nb2Var;
                    jpdVar2 = jpdVar;
                    i14 = i12;
                    z4 = true;
                }
            default:
                efi.a = 0L;
                efi.g((Activity) obj4, this.b, (j0c) obj3, this.c, (lwb) obj2, (HashSet) obj);
                return;
        }
    }

    public /* synthetic */ n55(ni9 ni9Var, Uri uri, boolean z, String str, int i, em0 em0Var) {
        this.a = (byte) 2;
        this.d = ni9Var;
        this.e = uri;
        this.c = z;
        this.f = str;
        this.b = i;
        this.h = em0Var;
    }

    public /* synthetic */ n55(Activity activity, int i, j0c j0cVar, boolean z, lwb lwbVar, HashSet hashSet) {
        this.a = (byte) 5;
        this.d = activity;
        this.b = i;
        this.e = j0cVar;
        this.c = z;
        this.f = lwbVar;
        this.h = hashSet;
    }

    public /* synthetic */ n55(Object obj, TLObject tLObject, int i, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = tLObject;
        this.b = i;
        this.f = obj2;
        this.h = obj3;
        this.c = z;
    }

    public /* synthetic */ n55(c cVar, boolean z, z55 z55Var, dvd dvdVar, int i, qjf qjfVar) {
        this.a = (byte) 0;
        this.d = cVar;
        this.c = z;
        this.e = z55Var;
        this.f = dvdVar;
        this.b = i;
        this.h = qjfVar;
    }
}
