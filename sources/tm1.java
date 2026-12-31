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
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class tm1 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ tm1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
        qe4.g(r0, true);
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
        r1.b(org.telegram.messenger.beta.R.drawable.msg_calendar2, rf6.M0(r5, r4), new bf2((java.lang.Object) r8, r9, (java.lang.Object) r15, (byte) 17), false);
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
        s8d b2;
        wu1 wu1Var;
        z77 z77Var;
        z77 z77Var2;
        e eVar;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        Context context;
        z77 z77Var3;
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
        z77 z77Var4;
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
        wue wueVar;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2;
        ?? r4;
        long j2;
        wu1 wu1Var2;
        long j3;
        lqb lqbVar;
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
                wu1 wu1Var3 = (wu1) obj4;
                TL_keyboard.KeyboardInlineButton keyboardInlineButton = (TL_keyboard.KeyboardInlineButton) obj3;
                z77 z77Var5 = (z77) obj2;
                mu1 mu1Var = (mu1) obj;
                TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) jvd.a(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrl.class);
                if (wu1Var3.getParentActivity() == null || (!(wu1Var3.h1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || jvd.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || jvd.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeCallback.class) || jvd.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeGame.class) || jvd.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeBuy.class) || jvd.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || jvd.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) || tL_inlineButtonTypeUrl == null)) {
                    return false;
                }
                wu1Var3.za(null, tL_inlineButtonTypeUrl.url, true, null, z77Var5);
                try {
                    mu1Var.performHapticFeedback(0, 1);
                } catch (Exception unused) {
                }
                return true;
            default:
                s12 s12Var = (s12) obj4;
                Context context2 = (Context) obj3;
                wue wueVar2 = (wue) obj2;
                e eVar2 = (e) obj;
                w02 w02Var = s12Var.U1;
                e eVar3 = s12Var.n1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout3 = s12Var.s1;
                int i7 = s12Var.Q2;
                long j4 = s12Var.d1;
                if ((j4 != 0 || (eVar3 instanceof wu1)) && s12Var.O0 - s12Var.P0 >= 0 && !s12Var.A0.f) {
                    if (eVar3 instanceof wu1) {
                        wu1 wu1Var4 = (wu1) eVar3;
                        s8d h = wu1Var4.h();
                        z77 z77Var6 = wu1Var4.K5;
                        z77 z77Var7 = wu1Var4.H5;
                        if (!wu1Var4.f8() && wu1Var4.k4 != 5) {
                            b2 = h;
                            wu1Var = wu1Var4;
                            z77Var = z77Var6;
                            z77Var2 = z77Var7;
                            j4 = wu1Var4.a();
                        }
                    } else {
                        b2 = gg7.w1(i7).b2(Long.valueOf(j4));
                        wu1Var = null;
                        z77Var = null;
                        z77Var2 = null;
                    }
                    rx1 rx1Var = s12Var.p1;
                    if (rx1Var != null) {
                        rx1Var.dismiss();
                    }
                    rx1 rx1Var2 = new rx1(s12Var, context2, wueVar2, b3);
                    s12Var.p1 = rx1Var2;
                    rx1Var2.s(w02Var, false, new b0(s12Var, eVar2, wueVar2, (byte) 20));
                    ArrayList arrayList3 = new ArrayList();
                    g12 g12Var = s12Var.K1;
                    if (g12Var == chatAttachAlertPhotoLayout3 || g12Var == s12Var.z1) {
                        eVar = eVar2;
                        chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
                        context = context2;
                        HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
                        ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
                        if (selectedPhotos.isEmpty()) {
                            z77Var3 = null;
                            z = false;
                            z2 = false;
                        } else {
                            String str2 = "";
                            int ceil = (int) Math.ceil(selectedPhotos.size() / 10.0f);
                            int i8 = 0;
                            int i9 = 0;
                            z = false;
                            z2 = false;
                            z77 z77Var8 = null;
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
                                        ds6 ds6Var = (ds6) selectedPhotos.get(selectedPhotosOrder.get(i15));
                                        thc thcVar = new thc();
                                        int i17 = i8 + 1;
                                        thcVar.id = i8;
                                        hashMap = selectedPhotos;
                                        thcVar.out = true;
                                        arrayList = selectedPhotosOrder;
                                        thcVar.from_id = gg7.w1(i7).C1(zhf.h(i7).e());
                                        thcVar.peer_id = gg7.w1(i7).C1(j4);
                                        boolean z8 = ds6Var.b;
                                        if (z8 || (str = ds6Var.h) == null) {
                                            String str4 = ds6Var.I;
                                            if (str4 != null) {
                                                thcVar.attachPath = str4;
                                            }
                                        } else {
                                            thcVar.attachPath = str;
                                        }
                                        if (i14 > 0) {
                                            thcVar.grouped_id = nextLong;
                                        }
                                        int i18 = ds6Var.F;
                                        int i19 = ds6Var.G;
                                        int i20 = ds6Var.J;
                                        if (z8) {
                                            i = i18;
                                            if (ds6Var.Q == -1) {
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
                                                        if (ds6Var.d()) {
                                                            i2 = i19;
                                                            try {
                                                                if (ds6Var.m > 0) {
                                                                    File file = new File(ds6Var.I);
                                                                    ParcelFileDescriptor open = ParcelFileDescriptor.open(file, TLObject.FLAG_28);
                                                                    try {
                                                                        parcelFileDescriptor2 = open;
                                                                        try {
                                                                            mediaMetadataRetriever2.setDataSource(open.getFileDescriptor(), ds6Var.m, file.length() - ds6Var.m);
                                                                            mediaMetadataRetriever3 = mediaMetadataRetriever2;
                                                                            ds6Var.Q = Integer.parseInt(mediaMetadataRetriever3.extractMetadata(24));
                                                                            mediaMetadataRetriever3.release();
                                                                            boolean z9 = true;
                                                                            if (parcelFileDescriptor2 != null) {
                                                                                try {
                                                                                    parcelFileDescriptor2.close();
                                                                                } catch (IOException e3) {
                                                                                    qe4.g(e3, z9);
                                                                                }
                                                                            }
                                                                        } catch (Exception e4) {
                                                                            e = e4;
                                                                            parcelFileDescriptor = parcelFileDescriptor2;
                                                                            i5 = 0;
                                                                            try {
                                                                                ds6Var.Q = i5;
                                                                                qe4.g(e, true);
                                                                                if (mediaMetadataRetriever2 != null) {
                                                                                }
                                                                                if (parcelFileDescriptor != null) {
                                                                                }
                                                                                i20 = ds6Var.Q;
                                                                                if ((i20 / 90) % 2 != 0) {
                                                                                }
                                                                                if (ds6Var.d()) {
                                                                                }
                                                                                thcVar.media.spoiler = ds6Var.M;
                                                                                CharSequence charSequence2 = ds6Var.a;
                                                                                if (charSequence2 == null) {
                                                                                }
                                                                                thcVar.message = charSequence;
                                                                                if (TextUtils.isEmpty(charSequence)) {
                                                                                }
                                                                                if (i12 == 0) {
                                                                                }
                                                                                z77Var4 = new z77(i7, thcVar, true, false);
                                                                                if (i12 == 0) {
                                                                                }
                                                                                z77Var4.A0 = ds6Var;
                                                                                z77Var4.B0 = true;
                                                                                z77Var4.w1 = true;
                                                                                z77Var4.d3 = Boolean.TRUE;
                                                                                arrayList2 = arrayList4;
                                                                                arrayList2.add(z77Var4);
                                                                                if (z77Var8 == null) {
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
                                                                                        qe4.g(e5, true);
                                                                                        if (parcelFileDescriptor2 == null) {
                                                                                            throw th;
                                                                                        }
                                                                                        try {
                                                                                            parcelFileDescriptor2.close();
                                                                                            throw th;
                                                                                        } catch (IOException e6) {
                                                                                            qe4.g(e6, z4);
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
                                                                ds6Var.Q = i5;
                                                                qe4.g(e, true);
                                                                if (mediaMetadataRetriever2 != null) {
                                                                    try {
                                                                        mediaMetadataRetriever2.release();
                                                                    } catch (IOException e9) {
                                                                        qe4.g(e9, true);
                                                                    }
                                                                }
                                                                if (parcelFileDescriptor != null) {
                                                                    try {
                                                                        parcelFileDescriptor.close();
                                                                    } catch (IOException e10) {
                                                                        qe4.g(e10, true);
                                                                    }
                                                                }
                                                                i20 = ds6Var.Q;
                                                                if ((i20 / 90) % 2 != 0) {
                                                                }
                                                                if (ds6Var.d()) {
                                                                }
                                                                thcVar.media.spoiler = ds6Var.M;
                                                                CharSequence charSequence22 = ds6Var.a;
                                                                if (charSequence22 == null) {
                                                                }
                                                                thcVar.message = charSequence;
                                                                if (TextUtils.isEmpty(charSequence)) {
                                                                    CharSequence[] charSequenceArr = {s12Var.i0().getText()};
                                                                    z77.d(charSequenceArr[0], true);
                                                                    thcVar.entities = cw6.e0(i7).Z(charSequenceArr, true, true);
                                                                    thcVar.message = charSequenceArr[0].toString();
                                                                }
                                                                if (i12 == 0) {
                                                                    jhc jhcVar = new jhc();
                                                                    if (z77Var2 != null) {
                                                                    }
                                                                    jhcVar.flags |= 16;
                                                                    jhcVar.reply_to_msg_id = z77Var.j1();
                                                                    thcVar.reply_to = jhcVar;
                                                                }
                                                                z77Var4 = new z77(i7, thcVar, true, false);
                                                                if (i12 == 0) {
                                                                    z77Var4.C = z77Var;
                                                                }
                                                                z77Var4.A0 = ds6Var;
                                                                z77Var4.B0 = true;
                                                                z77Var4.w1 = true;
                                                                z77Var4.d3 = Boolean.TRUE;
                                                                arrayList2 = arrayList4;
                                                                arrayList2.add(z77Var4);
                                                                if (z77Var8 == null) {
                                                                    z77Var8 = z77Var4;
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
                                                        ds6Var.Q = Integer.parseInt(mediaMetadataRetriever3.extractMetadata(24));
                                                        mediaMetadataRetriever3.release();
                                                        boolean z92 = true;
                                                        if (parcelFileDescriptor2 != null) {
                                                        }
                                                    } catch (Exception e11) {
                                                        e = e11;
                                                        mediaMetadataRetriever2 = mediaMetadataRetriever3;
                                                        parcelFileDescriptor = parcelFileDescriptor2;
                                                        i5 = 0;
                                                        ds6Var.Q = i5;
                                                        qe4.g(e, true);
                                                        if (mediaMetadataRetriever2 != null) {
                                                        }
                                                        if (parcelFileDescriptor != null) {
                                                        }
                                                        i20 = ds6Var.Q;
                                                        if ((i20 / 90) % 2 != 0) {
                                                        }
                                                        if (ds6Var.d()) {
                                                        }
                                                        thcVar.media.spoiler = ds6Var.M;
                                                        CharSequence charSequence222 = ds6Var.a;
                                                        if (charSequence222 == null) {
                                                        }
                                                        thcVar.message = charSequence;
                                                        if (TextUtils.isEmpty(charSequence)) {
                                                        }
                                                        if (i12 == 0) {
                                                        }
                                                        z77Var4 = new z77(i7, thcVar, true, false);
                                                        if (i12 == 0) {
                                                        }
                                                        z77Var4.A0 = ds6Var;
                                                        z77Var4.B0 = true;
                                                        z77Var4.w1 = true;
                                                        z77Var4.d3 = Boolean.TRUE;
                                                        arrayList2 = arrayList4;
                                                        arrayList2.add(z77Var4);
                                                        if (z77Var8 == null) {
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
                                                    mediaMetadataRetriever3.setDataSource(ds6Var.I);
                                                    parcelFileDescriptor2 = null;
                                                } catch (Exception e12) {
                                                    e = e12;
                                                    mediaMetadataRetriever2 = mediaMetadataRetriever3;
                                                    parcelFileDescriptor = null;
                                                    i5 = 0;
                                                    ds6Var.Q = i5;
                                                    qe4.g(e, true);
                                                    if (mediaMetadataRetriever2 != null) {
                                                    }
                                                    if (parcelFileDescriptor != null) {
                                                    }
                                                    i20 = ds6Var.Q;
                                                    if ((i20 / 90) % 2 != 0) {
                                                    }
                                                    if (ds6Var.d()) {
                                                    }
                                                    thcVar.media.spoiler = ds6Var.M;
                                                    CharSequence charSequence2222 = ds6Var.a;
                                                    if (charSequence2222 == null) {
                                                    }
                                                    thcVar.message = charSequence;
                                                    if (TextUtils.isEmpty(charSequence)) {
                                                    }
                                                    if (i12 == 0) {
                                                    }
                                                    z77Var4 = new z77(i7, thcVar, true, false);
                                                    if (i12 == 0) {
                                                    }
                                                    z77Var4.A0 = ds6Var;
                                                    z77Var4.B0 = true;
                                                    z77Var4.w1 = true;
                                                    z77Var4.d3 = Boolean.TRUE;
                                                    arrayList2 = arrayList4;
                                                    arrayList2.add(z77Var4);
                                                    if (z77Var8 == null) {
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
                                            i20 = ds6Var.Q;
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
                                        if (ds6Var.d()) {
                                            fgc fgcVar = new fgc();
                                            thcVar.media = fgcVar;
                                            j = nextLong;
                                            fgcVar.live_photo = true;
                                            fgcVar.photo = new TLRPC.TL_photo();
                                            TLRPC.TL_photoSize tL_photoSize = new TLRPC.TL_photoSize();
                                            tL_photoSize.w = i3;
                                            tL_photoSize.h = i4;
                                            tL_photoSize.location = new TLRPC.TL_fileLocationToBeDeprecated();
                                            thcVar.media.photo.sizes.add(tL_photoSize);
                                            thcVar.media.document = new TLRPC.TL_document();
                                            thcVar.media.document.mime_type = MimeTypeMap.getSingleton().getExtensionFromMimeType(thcVar.attachPath);
                                            qvb qvbVar = new qvb();
                                            qvbVar.w = i3;
                                            qvbVar.h = i4;
                                            qvbVar.duration = ds6Var.E;
                                            thcVar.media.document.attributes.add(qvbVar);
                                        } else {
                                            j = nextLong;
                                            if (ds6Var.b) {
                                                rfc rfcVar = new rfc();
                                                thcVar.media = rfcVar;
                                                rfcVar.document = new TLRPC.TL_document();
                                                thcVar.media.document.mime_type = MimeTypeMap.getSingleton().getExtensionFromMimeType(thcVar.attachPath);
                                                qvb qvbVar2 = new qvb();
                                                qvbVar2.w = i3;
                                                qvbVar2.h = i4;
                                                qvbVar2.duration = ds6Var.E;
                                                thcVar.media.document.attributes.add(qvbVar2);
                                            } else {
                                                fgc fgcVar2 = new fgc();
                                                thcVar.media = fgcVar2;
                                                fgcVar2.photo = new TLRPC.TL_photo();
                                                TLRPC.TL_photoSize tL_photoSize2 = new TLRPC.TL_photoSize();
                                                tL_photoSize2.w = i3;
                                                tL_photoSize2.h = i4;
                                                tL_photoSize2.location = new TLRPC.TL_fileLocationToBeDeprecated();
                                                thcVar.media.photo.sizes.add(tL_photoSize2);
                                            }
                                        }
                                        thcVar.media.spoiler = ds6Var.M;
                                        CharSequence charSequence22222 = ds6Var.a;
                                        charSequence = charSequence22222 == null ? str3 : charSequence22222.toString();
                                        thcVar.message = charSequence;
                                        if (TextUtils.isEmpty(charSequence) && i12 == 0 && i16 == 0) {
                                            CharSequence[] charSequenceArr2 = {s12Var.i0().getText()};
                                            z77.d(charSequenceArr2[0], true);
                                            thcVar.entities = cw6.e0(i7).Z(charSequenceArr2, true, true);
                                            thcVar.message = charSequenceArr2[0].toString();
                                        }
                                        if (i12 == 0 && z77Var != null && !z77Var.p) {
                                            jhc jhcVar2 = new jhc();
                                            if (z77Var2 != null) {
                                                jhcVar2.flags |= 2;
                                                jhcVar2.reply_to_top_id = z77Var2.j1();
                                            }
                                            jhcVar2.flags |= 16;
                                            jhcVar2.reply_to_msg_id = z77Var.j1();
                                            thcVar.reply_to = jhcVar2;
                                        }
                                        z77Var4 = new z77(i7, thcVar, true, false);
                                        if (i12 == 0 && z77Var != null && !z77Var.p) {
                                            z77Var4.C = z77Var;
                                        }
                                        z77Var4.A0 = ds6Var;
                                        z77Var4.B0 = true;
                                        z77Var4.w1 = true;
                                        z77Var4.d3 = Boolean.TRUE;
                                        arrayList2 = arrayList4;
                                        arrayList2.add(z77Var4);
                                        if (z77Var8 == null && !TextUtils.isEmpty(thcVar.message)) {
                                            z77Var8 = z77Var4;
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
                            z77Var3 = z77Var8;
                        }
                        z3 = z2;
                    } else {
                        if (g12Var == s12Var.t1) {
                            if (TextUtils.isEmpty(s12Var.i0().getText())) {
                                i6 = 0;
                                z7 = false;
                            } else {
                                thc thcVar2 = new thc();
                                thcVar2.id = 0;
                                thcVar2.out = true;
                                thcVar2.from_id = gg7.w1(i7).C1(zhf.h(i7).e());
                                thcVar2.peer_id = gg7.w1(i7).C1(j4);
                                CharSequence[] charSequenceArr3 = {s12Var.i0().getText()};
                                z77.d(charSequenceArr3[0], true);
                                thcVar2.entities = cw6.e0(i7).Z(charSequenceArr3, true, true);
                                thcVar2.message = charSequenceArr3[0].toString();
                                z77 z77Var9 = new z77(i7, thcVar2, true, false);
                                z77Var9.B0 = true;
                                z77Var9.w1 = true;
                                z77Var9.d3 = Boolean.TRUE;
                                arrayList3 = arrayList3;
                                arrayList3.add(z77Var9);
                                i6 = 1;
                                z7 = true;
                            }
                            ArrayList<s8d> selected = s12Var.t1.getSelected();
                            boolean z10 = z7;
                            int i21 = 0;
                            while (i21 < selected.size()) {
                                s8d s8dVar = selected.get(i21);
                                Context context3 = context2;
                                thc thcVar3 = new thc();
                                int i22 = i6 + 1;
                                thcVar3.id = i6;
                                ArrayList<s8d> arrayList5 = selected;
                                thcVar3.out = true;
                                e eVar4 = eVar2;
                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout4 = chatAttachAlertPhotoLayout3;
                                thcVar3.from_id = gg7.w1(i7).C1(zhf.h(i7).e());
                                thcVar3.peer_id = gg7.w1(i7).C1(j4);
                                nfc nfcVar = new nfc();
                                thcVar3.media = nfcVar;
                                nfcVar.phone_number = s8dVar.phone;
                                nfcVar.first_name = s8dVar.first_name;
                                nfcVar.last_name = s8dVar.last_name;
                                if (s8dVar.restriction_reason.isEmpty() || !s8dVar.restriction_reason.get(0).text.startsWith("BEGIN:VCARD")) {
                                    thcVar3.media.vcard = "";
                                } else {
                                    thcVar3.media.vcard = s8dVar.restriction_reason.get(0).text;
                                }
                                thcVar3.media.user_id = s8dVar.id;
                                z77 z77Var10 = new z77(i7, thcVar3, true, false);
                                z77Var10.B0 = true;
                                z77Var10.w1 = true;
                                z77Var10.d3 = Boolean.TRUE;
                                arrayList3.add(z77Var10);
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
                            if (g12Var == s12Var.y1) {
                                z3 = false;
                                int i23 = 0;
                                z77Var3 = null;
                                for (int i24 = 0; i24 < s12Var.y1.k0.size(); i24++) {
                                    String str5 = (String) s12Var.y1.k0.get(i24);
                                    if (str5 != null) {
                                        int lastIndexOf = str5.lastIndexOf(File.separator);
                                        String substring = lastIndexOf < 0 ? str5 : str5.substring(lastIndexOf + 1);
                                        if (!TextUtils.isEmpty(substring)) {
                                            thc thcVar4 = new thc();
                                            int i25 = i23 + 1;
                                            thcVar4.id = i23;
                                            thcVar4.out = true;
                                            thcVar4.from_id = gg7.w1(i7).C1(zhf.h(i7).e());
                                            thcVar4.peer_id = gg7.w1(i7).C1(j4);
                                            rfc rfcVar2 = new rfc();
                                            thcVar4.media = rfcVar2;
                                            thcVar4.attachPath = str5;
                                            rfcVar2.document = new TLRPC.TL_document();
                                            TLRPC.Document document = thcVar4.media.document;
                                            document.file_name = substring;
                                            document.size = new File(str5).length();
                                            if (TextUtils.isEmpty(thcVar4.message) && i24 == 0) {
                                                z5 = true;
                                                z6 = false;
                                                CharSequence[] charSequenceArr4 = {s12Var.i0().getText()};
                                                thcVar4.entities = cw6.e0(i7).Z(charSequenceArr4, true, true);
                                                thcVar4.message = charSequenceArr4[0].toString();
                                            } else {
                                                z5 = true;
                                                z6 = false;
                                            }
                                            z77 z77Var11 = new z77(i7, thcVar4, z5, z6);
                                            z77Var11.y0 = z5;
                                            z77Var11.B0 = z5;
                                            z77Var11.w1 = z5;
                                            z77Var11.d3 = Boolean.TRUE;
                                            arrayList3.add(z77Var11);
                                            if (i24 == 0 && z77Var3 == null && !TextUtils.isEmpty(thcVar4.message)) {
                                                z77Var3 = z77Var11;
                                            }
                                            i23 = i25;
                                            z3 = true;
                                        }
                                    }
                                }
                            } else {
                                c22 c22Var = s12Var.u1;
                                if (g12Var == c22Var) {
                                    arrayList3.addAll(c22Var.getSelected());
                                    if (!arrayList3.isEmpty()) {
                                        z77 z77Var12 = (z77) arrayList3.get(0);
                                        CharSequence[] charSequenceArr5 = {s12Var.i0().getText()};
                                        z77.d(charSequenceArr5[0], true);
                                        z77Var12.k.entities = cw6.e0(i7).Z(charSequenceArr5, true, true);
                                        z77Var12.k.message = charSequenceArr5[0].toString();
                                        if (!TextUtils.isEmpty(z77Var12.k.message)) {
                                            z77Var12.l0();
                                            z77Var3 = z77Var12;
                                            if (arrayList3.size() > 1) {
                                                for (int i26 = 0; i26 < Math.ceil(arrayList3.size() / 10.0f); i26++) {
                                                    int i27 = i26 * 10;
                                                    int min2 = Math.min(10, arrayList3.size() - i27);
                                                    long nextLong2 = Utilities.b.nextLong();
                                                    for (int i28 = 0; i28 < min2; i28++) {
                                                        int i29 = i27 + i28;
                                                        if (i29 < arrayList3.size()) {
                                                            ((z77) arrayList3.get(i29)).k.grouped_id = nextLong2;
                                                        }
                                                    }
                                                }
                                            }
                                            z3 = true;
                                        }
                                    }
                                    z77Var3 = null;
                                    if (arrayList3.size() > 1) {
                                    }
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                            }
                            z = false;
                        }
                        z77Var3 = null;
                        z = false;
                    }
                    if (!arrayList3.isEmpty()) {
                        wx5 I = wx5.I(s12Var.d, wueVar2, w02Var);
                        if (z77Var3 != null) {
                            g12 g12Var2 = s12Var.K1;
                            chatAttachAlertPhotoLayout2 = chatAttachAlertPhotoLayout;
                            if (g12Var2 == chatAttachAlertPhotoLayout2 || g12Var2 == s12Var.z1) {
                                r4 = 0;
                                r4 = 0;
                                wueVar = wueVar2;
                                j2 = j4;
                                x87 x87Var = new x87(context, R.raw.position_below, rf6.M0(2131752503, null), R.raw.position_above, rf6.M0(2131752502, null), wueVar);
                                fac facVar = z77Var3.k;
                                boolean z11 = s12Var.k1;
                                facVar.invert_media = z11;
                                x87Var.a(!z11, false);
                                x87Var.setOnClickListener(new b0(s12Var, z77Var3, x87Var, (byte) 21));
                                I.q(x87Var);
                                if (s12Var.O2 == null) {
                                    I.k();
                                }
                            } else {
                                wueVar = wueVar2;
                                j2 = j4;
                                r4 = 0;
                            }
                        } else {
                            wueVar = wueVar2;
                            chatAttachAlertPhotoLayout2 = chatAttachAlertPhotoLayout;
                            r4 = 0;
                            j2 = j4;
                        }
                        boolean D = iif.D(b2);
                        if (s12Var.O2 == null) {
                            if (wu1Var != null) {
                                if (!gd2.p0(wu1Var.e)) {
                                    break;
                                }
                            }
                            break;
                        }
                        wu1 wu1Var5 = wu1Var;
                        long j5 = j2;
                        g12 g12Var3 = s12Var.K1;
                        if ((g12Var3 == chatAttachAlertPhotoLayout2 || g12Var3 == s12Var.z1) && g12Var3.getSelectedItemsCount() == 1 && wu1Var5 != null && gd2.p0(wu1Var5.e)) {
                            wu1Var2 = wu1Var5;
                            j3 = j5;
                            I.b(R.drawable.input_suggest_paid_24, rf6.M0(2131746602, r4), new dd7((Object) s12Var, j5, (Object) wu1Var2, (Object) wueVar, (byte) 5), false);
                        } else {
                            j3 = j5;
                            wu1Var2 = wu1Var5;
                        }
                        if (s12Var.O2 == null && !D) {
                            I.b(R.drawable.input_notify_off, rf6.M0(2131745106, r4), new is0(s12Var, (byte) 6), false);
                        }
                        if (s12Var.O2 == null && z && wu1Var2 != null && gd2.V(wu1Var2.e) && (lqbVar = wu1Var2.y8) != null && lqbVar.paid_media_allowed) {
                            I.b(R.drawable.menu_feature_paid, rf6.M0(2131747262, r4), r4, false);
                            c8 B = I.B();
                            B.setOnClickListener(new vh((Object) s12Var, (Object) context, (Object) B, (Object) wueVar, (byte) 10));
                            long starsPrice = chatAttachAlertPhotoLayout2.getStarsPrice();
                            if (starsPrice > 0) {
                                B.setText(rf6.M0(2131747260, r4));
                                B.setSubtext(rf6.G((int) starsPrice, "Stars", new Object[0]));
                            } else {
                                B.setText(rf6.M0(2131747262, r4));
                                B.setSubtext(r4);
                            }
                            s12Var.p1.t(starsPrice);
                        }
                        I.b0();
                        s12Var.p1.q(I);
                        s12Var.p1.r(arrayList3);
                        if (s12Var.O2 == null && j3 >= 0 && z3) {
                            s12Var.p1.a(eVar);
                            s12Var.p1.p(s12Var.Z1);
                        }
                        s12Var.p1.show();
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
