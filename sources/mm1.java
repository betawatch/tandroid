// default package

import android.content.Context;
import android.media.MediaMetadataRetriever;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.view.View;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class mm1 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ mm1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:(4:244|245|246|(14:248|249|250|251|252|253|254|255|256|257|258|259|260|(2:262|263)))(1:332)|256|257|258|259|260|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0713, code lost:
    
        r5 = 2131745388;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x070b, code lost:
    
        if (r8.K1.e() != false) goto L267;
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x047b, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x047c, code lost:
    
        r2 = true;
        xc4.g(r0, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0703, code lost:
    
        if (r7.T4() == false) goto L265;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x070d, code lost:
    
        if (r2 == false) goto L269;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x070f, code lost:
    
        r5 = 2131745037;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0716, code lost:
    
        r13 = r7;
        r9 = r26;
        r1.b(org.telegram.messenger.beta.R.drawable.msg_calendar2, md6.M0(r5, r4), new ge2((java.lang.Object) r8, r9, (java.lang.Object) r15, (byte) 17), false);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x04f8  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0507  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x05d1  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x05e0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:213:0x060c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0619  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x063c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0655  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x05d4  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0564  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0482 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:279:0x04c2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:284:0x04b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:295:0x04e0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:302:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:303:0x04d3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.CharSequence, java.lang.Runnable, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // android.view.View.OnLongClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onLongClick(View view) {
        w8d b2;
        ku1 ku1Var;
        n57 n57Var;
        n57 n57Var2;
        e eVar;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        Context context;
        n57 n57Var3;
        boolean z;
        boolean z2;
        boolean z3;
        HashMap<Object, Object> hashMap;
        ArrayList<Object> arrayList;
        int i;
        int i2;
        int i3;
        int i4;
        long j;
        String charSequence;
        n57 n57Var4;
        ArrayList arrayList2;
        Throwable th;
        MediaMetadataRetriever mediaMetadataRetriever;
        ParcelFileDescriptor parcelFileDescriptor;
        int i5;
        MediaMetadataRetriever mediaMetadataRetriever2;
        ParcelFileDescriptor parcelFileDescriptor2;
        boolean z4;
        MediaMetadataRetriever mediaMetadataRetriever3;
        Throwable th2;
        String str;
        ave aveVar;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2;
        ?? r4;
        long j2;
        ku1 ku1Var2;
        long j3;
        nlb nlbVar;
        boolean z5;
        boolean z6;
        int i6;
        boolean z7;
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        byte b3 = 1;
        switch (b) {
            case 0:
                ku1 ku1Var3 = (ku1) obj4;
                v7c v7cVar = (v7c) obj3;
                n57 n57Var5 = (n57) obj2;
                au1 au1Var = (au1) obj;
                ixb ixbVar = (ixb) ovd.b(v7cVar, ixb.class);
                if (ku1Var3.getParentActivity() == null || (!(ku1Var3.h1.getVisibility() != 0 || ixbVar != null || ovd.d(v7cVar, hxb.class) || ovd.d(v7cVar, dxb.class) || ovd.d(v7cVar, gxb.class) || ovd.d(v7cVar, cxb.class) || ovd.d(v7cVar, jxb.class) || ovd.d(v7cVar, kxb.class)) || ixbVar == null)) {
                    return false;
                }
                ku1Var3.za(null, ixbVar.url, true, null, n57Var5);
                try {
                    au1Var.performHapticFeedback(0, 1);
                } catch (Exception unused) {
                }
                return true;
            default:
                f12 f12Var = (f12) obj4;
                Context context2 = (Context) obj3;
                ave aveVar2 = (ave) obj2;
                e eVar2 = (e) obj;
                j02 j02Var = f12Var.U1;
                e eVar3 = f12Var.n1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout3 = f12Var.s1;
                int i7 = f12Var.Q2;
                long j4 = f12Var.d1;
                if ((j4 != 0 || (eVar3 instanceof ku1)) && f12Var.O0 - f12Var.P0 >= 0 && !f12Var.A0.f) {
                    if (eVar3 instanceof ku1) {
                        ku1 ku1Var4 = (ku1) eVar3;
                        w8d l = ku1Var4.l();
                        n57 n57Var6 = ku1Var4.K5;
                        n57 n57Var7 = ku1Var4.H5;
                        if (!ku1Var4.f8() && ku1Var4.k4 != 5) {
                            b2 = l;
                            ku1Var = ku1Var4;
                            n57Var = n57Var6;
                            n57Var2 = n57Var7;
                            j4 = ku1Var4.a();
                        }
                    } else {
                        b2 = rd7.w1(i7).b2(Long.valueOf(j4));
                        ku1Var = null;
                        n57Var = null;
                        n57Var2 = null;
                    }
                    fx1 fx1Var = f12Var.p1;
                    if (fx1Var != null) {
                        fx1Var.dismiss();
                    }
                    fx1 fx1Var2 = new fx1(f12Var, context2, aveVar2, b3);
                    f12Var.p1 = fx1Var2;
                    fx1Var2.s(j02Var, false, new b0(f12Var, eVar2, aveVar2, (byte) 20));
                    ArrayList arrayList3 = new ArrayList();
                    t02 t02Var = f12Var.K1;
                    if (t02Var == chatAttachAlertPhotoLayout3 || t02Var == f12Var.z1) {
                        eVar = eVar2;
                        chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
                        context = context2;
                        HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
                        ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
                        if (selectedPhotos.isEmpty()) {
                            n57Var3 = null;
                            z = false;
                            z2 = false;
                        } else {
                            String str2 = "";
                            int ceil = (int) Math.ceil(selectedPhotos.size() / 10.0f);
                            int i8 = 0;
                            int i9 = 0;
                            z = false;
                            z2 = false;
                            n57 n57Var8 = null;
                            while (i9 < ceil) {
                                int i10 = i9 * 10;
                                String str3 = str2;
                                int i11 = ceil;
                                int min = Math.min(10, selectedPhotos.size() - i10);
                                ArrayList arrayList4 = arrayList3;
                                long nextLong = Utilities.b.nextLong();
                                i8 = i8;
                                int i12 = i9;
                                int i13 = 0;
                                while (i13 < min) {
                                    int i14 = min;
                                    int i15 = i10 + i13;
                                    int i16 = i13;
                                    if (i15 >= selectedPhotosOrder.size()) {
                                        hashMap = selectedPhotos;
                                        arrayList = selectedPhotosOrder;
                                        j = nextLong;
                                        arrayList2 = arrayList4;
                                    } else {
                                        vp6 vp6Var = (vp6) selectedPhotos.get(selectedPhotosOrder.get(i15));
                                        lgc lgcVar = new lgc();
                                        int i17 = i8 + 1;
                                        lgcVar.id = i8;
                                        hashMap = selectedPhotos;
                                        lgcVar.out = true;
                                        arrayList = selectedPhotosOrder;
                                        lgcVar.from_id = rd7.w1(i7).C1(yhf.h(i7).e());
                                        lgcVar.peer_id = rd7.w1(i7).C1(j4);
                                        boolean z8 = vp6Var.b;
                                        if (z8 || (str = vp6Var.h) == null) {
                                            String str4 = vp6Var.I;
                                            if (str4 != null) {
                                                lgcVar.attachPath = str4;
                                            }
                                        } else {
                                            lgcVar.attachPath = str;
                                        }
                                        if (i14 > 0) {
                                            lgcVar.grouped_id = nextLong;
                                        }
                                        int i18 = vp6Var.F;
                                        int i19 = vp6Var.G;
                                        int i20 = vp6Var.J;
                                        if (z8) {
                                            i = i18;
                                            if (vp6Var.Q == -1) {
                                                try {
                                                    mediaMetadataRetriever2 = new MediaMetadataRetriever();
                                                    try {
                                                        try {
                                                        } catch (Throwable th3) {
                                                            th = th3;
                                                            mediaMetadataRetriever3 = mediaMetadataRetriever2;
                                                        }
                                                    } catch (Exception e) {
                                                        e = e;
                                                        i2 = i19;
                                                    }
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    i2 = i19;
                                                    parcelFileDescriptor = null;
                                                    i5 = 0;
                                                    mediaMetadataRetriever2 = null;
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    mediaMetadataRetriever = null;
                                                }
                                                try {
                                                    try {
                                                        if (vp6Var.d()) {
                                                            i2 = i19;
                                                            try {
                                                                if (vp6Var.m > 0) {
                                                                    File file = new File(vp6Var.I);
                                                                    ParcelFileDescriptor open = ParcelFileDescriptor.open(file, TLObject.FLAG_28);
                                                                    try {
                                                                        parcelFileDescriptor2 = open;
                                                                        try {
                                                                            mediaMetadataRetriever2.setDataSource(open.getFileDescriptor(), vp6Var.m, file.length() - vp6Var.m);
                                                                            mediaMetadataRetriever3 = mediaMetadataRetriever2;
                                                                            vp6Var.Q = Integer.parseInt(mediaMetadataRetriever3.extractMetadata(24));
                                                                            mediaMetadataRetriever3.release();
                                                                            boolean z9 = true;
                                                                            if (parcelFileDescriptor2 != null) {
                                                                                try {
                                                                                    parcelFileDescriptor2.close();
                                                                                } catch (IOException e3) {
                                                                                    xc4.g(e3, z9);
                                                                                }
                                                                            }
                                                                        } catch (Exception e4) {
                                                                            e = e4;
                                                                            parcelFileDescriptor = parcelFileDescriptor2;
                                                                            i5 = 0;
                                                                            try {
                                                                                vp6Var.Q = i5;
                                                                                xc4.g(e, true);
                                                                                if (mediaMetadataRetriever2 != null) {
                                                                                }
                                                                                if (parcelFileDescriptor != null) {
                                                                                }
                                                                                i20 = vp6Var.Q;
                                                                                if ((i20 / 90) % 2 != 0) {
                                                                                }
                                                                                if (vp6Var.d()) {
                                                                                }
                                                                                lgcVar.media.spoiler = vp6Var.M;
                                                                                CharSequence charSequence2 = vp6Var.a;
                                                                                if (charSequence2 == null) {
                                                                                }
                                                                                lgcVar.message = charSequence;
                                                                                if (TextUtils.isEmpty(charSequence)) {
                                                                                }
                                                                                if (i12 == 0) {
                                                                                }
                                                                                n57Var4 = new n57(i7, lgcVar, true, false);
                                                                                if (i12 == 0) {
                                                                                }
                                                                                n57Var4.A0 = vp6Var;
                                                                                n57Var4.B0 = true;
                                                                                n57Var4.w1 = true;
                                                                                n57Var4.d3 = Boolean.TRUE;
                                                                                arrayList2 = arrayList4;
                                                                                arrayList2.add(n57Var4);
                                                                                if (n57Var8 == null) {
                                                                                }
                                                                                i8 = i17;
                                                                                z = true;
                                                                                z2 = true;
                                                                                i13 = i16 + 1;
                                                                                arrayList4 = arrayList2;
                                                                                min = i14;
                                                                                selectedPhotos = hashMap;
                                                                                selectedPhotosOrder = arrayList;
                                                                                nextLong = j;
                                                                            } catch (Throwable th5) {
                                                                                th = th5;
                                                                                parcelFileDescriptor2 = parcelFileDescriptor;
                                                                                mediaMetadataRetriever = mediaMetadataRetriever2;
                                                                                if (mediaMetadataRetriever != null) {
                                                                                    try {
                                                                                        mediaMetadataRetriever.release();
                                                                                    } catch (IOException e5) {
                                                                                        z4 = true;
                                                                                        xc4.g(e5, true);
                                                                                        if (parcelFileDescriptor2 == null) {
                                                                                            throw th;
                                                                                        }
                                                                                        try {
                                                                                            parcelFileDescriptor2.close();
                                                                                            throw th;
                                                                                        } catch (IOException e6) {
                                                                                            xc4.g(e6, z4);
                                                                                            throw th;
                                                                                        }
                                                                                    }
                                                                                }
                                                                                z4 = true;
                                                                                if (parcelFileDescriptor2 == null) {
                                                                                }
                                                                            }
                                                                        } catch (Throwable th6) {
                                                                            th2 = th6;
                                                                            mediaMetadataRetriever3 = mediaMetadataRetriever2;
                                                                            th = th2;
                                                                            mediaMetadataRetriever = mediaMetadataRetriever3;
                                                                            if (mediaMetadataRetriever != null) {
                                                                            }
                                                                            z4 = true;
                                                                            if (parcelFileDescriptor2 == null) {
                                                                            }
                                                                        }
                                                                    } catch (Exception e7) {
                                                                        e = e7;
                                                                        parcelFileDescriptor2 = open;
                                                                    } catch (Throwable th7) {
                                                                        th2 = th7;
                                                                        parcelFileDescriptor2 = open;
                                                                    }
                                                                }
                                                            } catch (Exception e8) {
                                                                e = e8;
                                                                parcelFileDescriptor = null;
                                                                i5 = 0;
                                                                vp6Var.Q = i5;
                                                                xc4.g(e, true);
                                                                if (mediaMetadataRetriever2 != null) {
                                                                    try {
                                                                        mediaMetadataRetriever2.release();
                                                                    } catch (IOException e9) {
                                                                        xc4.g(e9, true);
                                                                    }
                                                                }
                                                                if (parcelFileDescriptor != null) {
                                                                    try {
                                                                        parcelFileDescriptor.close();
                                                                    } catch (IOException e10) {
                                                                        xc4.g(e10, true);
                                                                    }
                                                                }
                                                                i20 = vp6Var.Q;
                                                                if ((i20 / 90) % 2 != 0) {
                                                                }
                                                                if (vp6Var.d()) {
                                                                }
                                                                lgcVar.media.spoiler = vp6Var.M;
                                                                CharSequence charSequence22 = vp6Var.a;
                                                                if (charSequence22 == null) {
                                                                }
                                                                lgcVar.message = charSequence;
                                                                if (TextUtils.isEmpty(charSequence)) {
                                                                    CharSequence[] charSequenceArr = {f12Var.j0().getText()};
                                                                    n57.d(charSequenceArr[0], true);
                                                                    lgcVar.entities = ut6.e0(i7).Z(charSequenceArr, true, true);
                                                                    lgcVar.message = charSequenceArr[0].toString();
                                                                }
                                                                if (i12 == 0) {
                                                                    bgc bgcVar = new bgc();
                                                                    if (n57Var2 != null) {
                                                                    }
                                                                    bgcVar.flags |= 16;
                                                                    bgcVar.reply_to_msg_id = n57Var.j1();
                                                                    lgcVar.reply_to = bgcVar;
                                                                }
                                                                n57Var4 = new n57(i7, lgcVar, true, false);
                                                                if (i12 == 0) {
                                                                    n57Var4.C = n57Var;
                                                                }
                                                                n57Var4.A0 = vp6Var;
                                                                n57Var4.B0 = true;
                                                                n57Var4.w1 = true;
                                                                n57Var4.d3 = Boolean.TRUE;
                                                                arrayList2 = arrayList4;
                                                                arrayList2.add(n57Var4);
                                                                if (n57Var8 == null) {
                                                                    n57Var8 = n57Var4;
                                                                }
                                                                i8 = i17;
                                                                z = true;
                                                                z2 = true;
                                                                i13 = i16 + 1;
                                                                arrayList4 = arrayList2;
                                                                min = i14;
                                                                selectedPhotos = hashMap;
                                                                selectedPhotosOrder = arrayList;
                                                                nextLong = j;
                                                            }
                                                        } else {
                                                            i2 = i19;
                                                        }
                                                        vp6Var.Q = Integer.parseInt(mediaMetadataRetriever3.extractMetadata(24));
                                                        mediaMetadataRetriever3.release();
                                                        boolean z92 = true;
                                                        if (parcelFileDescriptor2 != null) {
                                                        }
                                                    } catch (Exception e11) {
                                                        e = e11;
                                                        mediaMetadataRetriever2 = mediaMetadataRetriever3;
                                                        parcelFileDescriptor = parcelFileDescriptor2;
                                                        i5 = 0;
                                                        vp6Var.Q = i5;
                                                        xc4.g(e, true);
                                                        if (mediaMetadataRetriever2 != null) {
                                                        }
                                                        if (parcelFileDescriptor != null) {
                                                        }
                                                        i20 = vp6Var.Q;
                                                        if ((i20 / 90) % 2 != 0) {
                                                        }
                                                        if (vp6Var.d()) {
                                                        }
                                                        lgcVar.media.spoiler = vp6Var.M;
                                                        CharSequence charSequence222 = vp6Var.a;
                                                        if (charSequence222 == null) {
                                                        }
                                                        lgcVar.message = charSequence;
                                                        if (TextUtils.isEmpty(charSequence)) {
                                                        }
                                                        if (i12 == 0) {
                                                        }
                                                        n57Var4 = new n57(i7, lgcVar, true, false);
                                                        if (i12 == 0) {
                                                        }
                                                        n57Var4.A0 = vp6Var;
                                                        n57Var4.B0 = true;
                                                        n57Var4.w1 = true;
                                                        n57Var4.d3 = Boolean.TRUE;
                                                        arrayList2 = arrayList4;
                                                        arrayList2.add(n57Var4);
                                                        if (n57Var8 == null) {
                                                        }
                                                        i8 = i17;
                                                        z = true;
                                                        z2 = true;
                                                        i13 = i16 + 1;
                                                        arrayList4 = arrayList2;
                                                        min = i14;
                                                        selectedPhotos = hashMap;
                                                        selectedPhotosOrder = arrayList;
                                                        nextLong = j;
                                                    } catch (Throwable th8) {
                                                        th2 = th8;
                                                        th = th2;
                                                        mediaMetadataRetriever = mediaMetadataRetriever3;
                                                        if (mediaMetadataRetriever != null) {
                                                        }
                                                        z4 = true;
                                                        if (parcelFileDescriptor2 == null) {
                                                        }
                                                    }
                                                    mediaMetadataRetriever3.setDataSource(vp6Var.I);
                                                    parcelFileDescriptor2 = null;
                                                } catch (Exception e12) {
                                                    e = e12;
                                                    mediaMetadataRetriever2 = mediaMetadataRetriever3;
                                                    parcelFileDescriptor = null;
                                                    i5 = 0;
                                                    vp6Var.Q = i5;
                                                    xc4.g(e, true);
                                                    if (mediaMetadataRetriever2 != null) {
                                                    }
                                                    if (parcelFileDescriptor != null) {
                                                    }
                                                    i20 = vp6Var.Q;
                                                    if ((i20 / 90) % 2 != 0) {
                                                    }
                                                    if (vp6Var.d()) {
                                                    }
                                                    lgcVar.media.spoiler = vp6Var.M;
                                                    CharSequence charSequence2222 = vp6Var.a;
                                                    if (charSequence2222 == null) {
                                                    }
                                                    lgcVar.message = charSequence;
                                                    if (TextUtils.isEmpty(charSequence)) {
                                                    }
                                                    if (i12 == 0) {
                                                    }
                                                    n57Var4 = new n57(i7, lgcVar, true, false);
                                                    if (i12 == 0) {
                                                    }
                                                    n57Var4.A0 = vp6Var;
                                                    n57Var4.B0 = true;
                                                    n57Var4.w1 = true;
                                                    n57Var4.d3 = Boolean.TRUE;
                                                    arrayList2 = arrayList4;
                                                    arrayList2.add(n57Var4);
                                                    if (n57Var8 == null) {
                                                    }
                                                    i8 = i17;
                                                    z = true;
                                                    z2 = true;
                                                    i13 = i16 + 1;
                                                    arrayList4 = arrayList2;
                                                    min = i14;
                                                    selectedPhotos = hashMap;
                                                    selectedPhotosOrder = arrayList;
                                                    nextLong = j;
                                                } catch (Throwable th9) {
                                                    th = th9;
                                                    th = th;
                                                    mediaMetadataRetriever = mediaMetadataRetriever3;
                                                    parcelFileDescriptor2 = null;
                                                    if (mediaMetadataRetriever != null) {
                                                    }
                                                    z4 = true;
                                                    if (parcelFileDescriptor2 == null) {
                                                    }
                                                }
                                                mediaMetadataRetriever3 = mediaMetadataRetriever2;
                                            } else {
                                                i2 = i19;
                                            }
                                            i20 = vp6Var.Q;
                                        } else {
                                            i = i18;
                                            i2 = i19;
                                        }
                                        if ((i20 / 90) % 2 != 0) {
                                            i4 = i;
                                            i3 = i2;
                                        } else {
                                            i3 = i;
                                            i4 = i2;
                                        }
                                        if (vp6Var.d()) {
                                            zec zecVar = new zec();
                                            lgcVar.media = zecVar;
                                            j = nextLong;
                                            zecVar.live_photo = true;
                                            zecVar.photo = new TLRPC.TL_photo();
                                            unc uncVar = new unc();
                                            uncVar.w = i3;
                                            uncVar.h = i4;
                                            uncVar.location = new TLRPC.TL_fileLocationToBeDeprecated();
                                            lgcVar.media.photo.sizes.add(uncVar);
                                            lgcVar.media.document = new rsb();
                                            lgcVar.media.document.mime_type = MimeTypeMap.getSingleton().getExtensionFromMimeType(lgcVar.attachPath);
                                            psb psbVar = new psb();
                                            psbVar.w = i3;
                                            psbVar.h = i4;
                                            psbVar.duration = vp6Var.E;
                                            lgcVar.media.document.attributes.add(psbVar);
                                        } else {
                                            j = nextLong;
                                            if (vp6Var.b) {
                                                kec kecVar = new kec();
                                                lgcVar.media = kecVar;
                                                kecVar.document = new rsb();
                                                lgcVar.media.document.mime_type = MimeTypeMap.getSingleton().getExtensionFromMimeType(lgcVar.attachPath);
                                                psb psbVar2 = new psb();
                                                psbVar2.w = i3;
                                                psbVar2.h = i4;
                                                psbVar2.duration = vp6Var.E;
                                                lgcVar.media.document.attributes.add(psbVar2);
                                            } else {
                                                zec zecVar2 = new zec();
                                                lgcVar.media = zecVar2;
                                                zecVar2.photo = new TLRPC.TL_photo();
                                                unc uncVar2 = new unc();
                                                uncVar2.w = i3;
                                                uncVar2.h = i4;
                                                uncVar2.location = new TLRPC.TL_fileLocationToBeDeprecated();
                                                lgcVar.media.photo.sizes.add(uncVar2);
                                            }
                                        }
                                        lgcVar.media.spoiler = vp6Var.M;
                                        CharSequence charSequence22222 = vp6Var.a;
                                        charSequence = charSequence22222 == null ? str3 : charSequence22222.toString();
                                        lgcVar.message = charSequence;
                                        if (TextUtils.isEmpty(charSequence) && i12 == 0 && i16 == 0) {
                                            CharSequence[] charSequenceArr2 = {f12Var.j0().getText()};
                                            n57.d(charSequenceArr2[0], true);
                                            lgcVar.entities = ut6.e0(i7).Z(charSequenceArr2, true, true);
                                            lgcVar.message = charSequenceArr2[0].toString();
                                        }
                                        if (i12 == 0 && n57Var != null && !n57Var.p) {
                                            bgc bgcVar2 = new bgc();
                                            if (n57Var2 != null) {
                                                bgcVar2.flags |= 2;
                                                bgcVar2.reply_to_top_id = n57Var2.j1();
                                            }
                                            bgcVar2.flags |= 16;
                                            bgcVar2.reply_to_msg_id = n57Var.j1();
                                            lgcVar.reply_to = bgcVar2;
                                        }
                                        n57Var4 = new n57(i7, lgcVar, true, false);
                                        if (i12 == 0 && n57Var != null && !n57Var.p) {
                                            n57Var4.C = n57Var;
                                        }
                                        n57Var4.A0 = vp6Var;
                                        n57Var4.B0 = true;
                                        n57Var4.w1 = true;
                                        n57Var4.d3 = Boolean.TRUE;
                                        arrayList2 = arrayList4;
                                        arrayList2.add(n57Var4);
                                        if (n57Var8 == null && !TextUtils.isEmpty(lgcVar.message)) {
                                            n57Var8 = n57Var4;
                                        }
                                        i8 = i17;
                                        z = true;
                                        z2 = true;
                                    }
                                    i13 = i16 + 1;
                                    arrayList4 = arrayList2;
                                    min = i14;
                                    selectedPhotos = hashMap;
                                    selectedPhotosOrder = arrayList;
                                    nextLong = j;
                                }
                                arrayList3 = arrayList4;
                                i9 = i12 + 1;
                                ceil = i11;
                                str2 = str3;
                            }
                            n57Var3 = n57Var8;
                        }
                        z3 = z2;
                    } else {
                        if (t02Var == f12Var.t1) {
                            if (TextUtils.isEmpty(f12Var.j0().getText())) {
                                i6 = 0;
                                z7 = false;
                            } else {
                                lgc lgcVar2 = new lgc();
                                lgcVar2.id = 0;
                                lgcVar2.out = true;
                                lgcVar2.from_id = rd7.w1(i7).C1(yhf.h(i7).e());
                                lgcVar2.peer_id = rd7.w1(i7).C1(j4);
                                CharSequence[] charSequenceArr3 = {f12Var.j0().getText()};
                                n57.d(charSequenceArr3[0], true);
                                lgcVar2.entities = ut6.e0(i7).Z(charSequenceArr3, true, true);
                                lgcVar2.message = charSequenceArr3[0].toString();
                                n57 n57Var9 = new n57(i7, lgcVar2, true, false);
                                n57Var9.B0 = true;
                                n57Var9.w1 = true;
                                n57Var9.d3 = Boolean.TRUE;
                                arrayList3 = arrayList3;
                                arrayList3.add(n57Var9);
                                i6 = 1;
                                z7 = true;
                            }
                            ArrayList<w8d> selected = f12Var.t1.getSelected();
                            boolean z10 = z7;
                            int i21 = 0;
                            while (i21 < selected.size()) {
                                w8d w8dVar = selected.get(i21);
                                Context context3 = context2;
                                lgc lgcVar3 = new lgc();
                                int i22 = i6 + 1;
                                lgcVar3.id = i6;
                                ArrayList<w8d> arrayList5 = selected;
                                lgcVar3.out = true;
                                e eVar4 = eVar2;
                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout4 = chatAttachAlertPhotoLayout3;
                                lgcVar3.from_id = rd7.w1(i7).C1(yhf.h(i7).e());
                                lgcVar3.peer_id = rd7.w1(i7).C1(j4);
                                gec gecVar = new gec();
                                lgcVar3.media = gecVar;
                                gecVar.phone_number = w8dVar.phone;
                                gecVar.first_name = w8dVar.first_name;
                                gecVar.last_name = w8dVar.last_name;
                                if (w8dVar.restriction_reason.isEmpty() || !w8dVar.restriction_reason.get(0).text.startsWith("BEGIN:VCARD")) {
                                    lgcVar3.media.vcard = "";
                                } else {
                                    lgcVar3.media.vcard = w8dVar.restriction_reason.get(0).text;
                                }
                                lgcVar3.media.user_id = w8dVar.id;
                                n57 n57Var10 = new n57(i7, lgcVar3, true, false);
                                n57Var10.B0 = true;
                                n57Var10.w1 = true;
                                n57Var10.d3 = Boolean.TRUE;
                                arrayList3.add(n57Var10);
                                i21++;
                                selected = arrayList5;
                                i6 = i22;
                                context2 = context3;
                                eVar2 = eVar4;
                                chatAttachAlertPhotoLayout3 = chatAttachAlertPhotoLayout4;
                                z10 = true;
                            }
                            eVar = eVar2;
                            chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
                            context = context2;
                            z3 = z10;
                        } else {
                            eVar = eVar2;
                            chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
                            context = context2;
                            if (t02Var == f12Var.y1) {
                                z3 = false;
                                int i23 = 0;
                                n57Var3 = null;
                                for (int i24 = 0; i24 < f12Var.y1.k0.size(); i24++) {
                                    String str5 = (String) f12Var.y1.k0.get(i24);
                                    if (str5 != null) {
                                        int lastIndexOf = str5.lastIndexOf(File.separator);
                                        String substring = lastIndexOf < 0 ? str5 : str5.substring(lastIndexOf + 1);
                                        if (!TextUtils.isEmpty(substring)) {
                                            lgc lgcVar4 = new lgc();
                                            int i25 = i23 + 1;
                                            lgcVar4.id = i23;
                                            lgcVar4.out = true;
                                            lgcVar4.from_id = rd7.w1(i7).C1(yhf.h(i7).e());
                                            lgcVar4.peer_id = rd7.w1(i7).C1(j4);
                                            kec kecVar2 = new kec();
                                            lgcVar4.media = kecVar2;
                                            lgcVar4.attachPath = str5;
                                            kecVar2.document = new rsb();
                                            dsb dsbVar = lgcVar4.media.document;
                                            dsbVar.file_name = substring;
                                            dsbVar.size = new File(str5).length();
                                            if (TextUtils.isEmpty(lgcVar4.message) && i24 == 0) {
                                                z5 = true;
                                                z6 = false;
                                                CharSequence[] charSequenceArr4 = {f12Var.j0().getText()};
                                                lgcVar4.entities = ut6.e0(i7).Z(charSequenceArr4, true, true);
                                                lgcVar4.message = charSequenceArr4[0].toString();
                                            } else {
                                                z5 = true;
                                                z6 = false;
                                            }
                                            n57 n57Var11 = new n57(i7, lgcVar4, z5, z6);
                                            n57Var11.y0 = z5;
                                            n57Var11.B0 = z5;
                                            n57Var11.w1 = z5;
                                            n57Var11.d3 = Boolean.TRUE;
                                            arrayList3.add(n57Var11);
                                            if (i24 == 0 && n57Var3 == null && !TextUtils.isEmpty(lgcVar4.message)) {
                                                n57Var3 = n57Var11;
                                            }
                                            i23 = i25;
                                            z3 = true;
                                        }
                                    }
                                }
                            } else {
                                p12 p12Var = f12Var.u1;
                                if (t02Var == p12Var) {
                                    arrayList3.addAll(p12Var.getSelected());
                                    if (!arrayList3.isEmpty()) {
                                        n57 n57Var12 = (n57) arrayList3.get(0);
                                        CharSequence[] charSequenceArr5 = {f12Var.j0().getText()};
                                        n57.d(charSequenceArr5[0], true);
                                        n57Var12.k.entities = ut6.e0(i7).Z(charSequenceArr5, true, true);
                                        n57Var12.k.message = charSequenceArr5[0].toString();
                                        if (!TextUtils.isEmpty(n57Var12.k.message)) {
                                            n57Var12.l0();
                                            n57Var3 = n57Var12;
                                            if (arrayList3.size() > 1) {
                                                for (int i26 = 0; i26 < Math.ceil(arrayList3.size() / 10.0f); i26++) {
                                                    int i27 = i26 * 10;
                                                    int min2 = Math.min(10, arrayList3.size() - i27);
                                                    long nextLong2 = Utilities.b.nextLong();
                                                    for (int i28 = 0; i28 < min2; i28++) {
                                                        int i29 = i27 + i28;
                                                        if (i29 < arrayList3.size()) {
                                                            ((n57) arrayList3.get(i29)).k.grouped_id = nextLong2;
                                                        }
                                                    }
                                                }
                                            }
                                            z3 = true;
                                        }
                                    }
                                    n57Var3 = null;
                                    if (arrayList3.size() > 1) {
                                    }
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                            }
                            z = false;
                        }
                        n57Var3 = null;
                        z = false;
                    }
                    if (!arrayList3.isEmpty()) {
                        uv5 I = uv5.I(f12Var.d, aveVar2, j02Var);
                        if (n57Var3 != null) {
                            t02 t02Var2 = f12Var.K1;
                            chatAttachAlertPhotoLayout2 = chatAttachAlertPhotoLayout;
                            if (t02Var2 == chatAttachAlertPhotoLayout2 || t02Var2 == f12Var.z1) {
                                r4 = 0;
                                r4 = 0;
                                aveVar = aveVar2;
                                j2 = j4;
                                j67 j67Var = new j67(context, R.raw.position_below, md6.M0(2131752503, null), R.raw.position_above, md6.M0(2131752502, null), aveVar);
                                a9c a9cVar = n57Var3.k;
                                boolean z11 = f12Var.k1;
                                a9cVar.invert_media = z11;
                                j67Var.a(!z11, false);
                                j67Var.setOnClickListener(new b0(f12Var, n57Var3, j67Var, (byte) 21));
                                I.q(j67Var);
                                if (f12Var.O2 == null) {
                                    I.k();
                                }
                            } else {
                                aveVar = aveVar2;
                                j2 = j4;
                                r4 = 0;
                            }
                        } else {
                            aveVar = aveVar2;
                            chatAttachAlertPhotoLayout2 = chatAttachAlertPhotoLayout;
                            r4 = 0;
                            j2 = j4;
                        }
                        boolean D = hif.D(b2);
                        if (f12Var.O2 == null) {
                            if (ku1Var != null) {
                                if (!lc2.p0(ku1Var.e)) {
                                    break;
                                }
                            }
                            break;
                        }
                        ku1 ku1Var5 = ku1Var;
                        long j5 = j2;
                        t02 t02Var3 = f12Var.K1;
                        if ((t02Var3 == chatAttachAlertPhotoLayout2 || t02Var3 == f12Var.z1) && t02Var3.getSelectedItemsCount() == 1 && ku1Var5 != null && lc2.p0(ku1Var5.e)) {
                            ku1Var2 = ku1Var5;
                            j3 = j5;
                            I.b(R.drawable.input_suggest_paid_24, md6.M0(2131746602, r4), new qa7((Object) f12Var, j5, (Object) ku1Var2, (Object) aveVar, (byte) 5), false);
                        } else {
                            j3 = j5;
                            ku1Var2 = ku1Var5;
                        }
                        if (f12Var.O2 == null && !D) {
                            I.b(R.drawable.input_notify_off, md6.M0(2131745106, r4), new fs0(f12Var, (byte) 6), false);
                        }
                        if (f12Var.O2 == null && z && ku1Var2 != null && lc2.V(ku1Var2.e) && (nlbVar = ku1Var2.y8) != null && nlbVar.paid_media_allowed) {
                            I.b(R.drawable.menu_feature_paid, md6.M0(2131747262, r4), r4, false);
                            c8 B = I.B();
                            B.setOnClickListener(new xh((Object) f12Var, (Object) context, (Object) B, (Object) aveVar, (byte) 10));
                            long starsPrice = chatAttachAlertPhotoLayout2.getStarsPrice();
                            if (starsPrice > 0) {
                                B.setText(md6.M0(2131747260, r4));
                                B.setSubtext(md6.G((int) starsPrice, "Stars", new Object[0]));
                            } else {
                                B.setText(md6.M0(2131747262, r4));
                                B.setSubtext(r4);
                            }
                            f12Var.p1.t(starsPrice);
                        }
                        I.b0();
                        f12Var.p1.q(I);
                        f12Var.p1.r(arrayList3);
                        if (f12Var.O2 == null && j3 >= 0 && z3) {
                            f12Var.p1.a(eVar);
                            f12Var.p1.p(f12Var.Z1);
                        }
                        f12Var.p1.show();
                        try {
                            view.performHapticFeedback(3, 2);
                        } catch (Exception unused2) {
                        }
                        return true;
                    }
                }
                return false;
        }
    }
}
