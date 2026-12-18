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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class do1 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ do1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:(4:244|245|246|(14:248|249|250|251|252|253|254|255|256|257|258|259|260|(2:262|263)))(1:332)|256|257|258|259|260|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0713, code lost:
    
        r5 = 2131745463;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x070b, code lost:
    
        if (r8.K1.e() != false) goto L267;
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x047b, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x047c, code lost:
    
        r2 = true;
        pj4.g(r0, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0703, code lost:
    
        if (r7.S4() == false) goto L265;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x070d, code lost:
    
        if (r2 == false) goto L269;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x070f, code lost:
    
        r5 = 2131745112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0716, code lost:
    
        r13 = r7;
        r9 = r26;
        r1.b(org.telegram.messenger.beta.R.drawable.msg_calendar2, on6.M0(r5, r4), new ei2((java.lang.Object) r8, r9, (java.lang.Object) r15, (byte) 17), false);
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
        TLRPC.User X1;
        zw1 zw1Var;
        ug7 ug7Var;
        ug7 ug7Var2;
        e eVar;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        Context context;
        ug7 ug7Var3;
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
        ug7 ug7Var4;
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
        f6c f6cVar;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2;
        ?? r4;
        long j2;
        zw1 zw1Var2;
        long j3;
        TLRPC.ChatFull chatFull;
        boolean z5;
        boolean z6;
        int i6;
        boolean z7;
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                zw1 zw1Var3 = (zw1) obj4;
                TL_keyboard.KeyboardInlineButton keyboardInlineButton = (TL_keyboard.KeyboardInlineButton) obj3;
                ug7 ug7Var5 = (ug7) obj2;
                nw1 nw1Var = (nw1) obj;
                TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) nzb.a(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrl.class);
                if (zw1Var3.getParentActivity() == null || (!(zw1Var3.g1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || nzb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || nzb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeCallback.class) || nzb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeGame.class) || nzb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeBuy.class) || nzb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || nzb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) || tL_inlineButtonTypeUrl == null)) {
                    return false;
                }
                zw1Var3.sa(null, tL_inlineButtonTypeUrl.url, true, null, ug7Var5);
                try {
                    nw1Var.performHapticFeedback(0, 1);
                } catch (Exception unused) {
                }
                return true;
            default:
                d42 d42Var = (d42) obj4;
                Context context2 = (Context) obj3;
                f6c f6cVar2 = (f6c) obj2;
                e eVar2 = (e) obj;
                f32 f32Var = d42Var.U1;
                e eVar3 = d42Var.n1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout3 = d42Var.s1;
                int i7 = d42Var.Q2;
                long j4 = d42Var.d1;
                if ((j4 != 0 || (eVar3 instanceof zw1)) && d42Var.O0 - d42Var.P0 >= 0 && !d42Var.A0.f) {
                    if (eVar3 instanceof zw1) {
                        zw1 zw1Var4 = (zw1) eVar3;
                        TLRPC.User j5 = zw1Var4.j();
                        ug7 ug7Var6 = zw1Var4.I5;
                        ug7 ug7Var7 = zw1Var4.F5;
                        if (!zw1Var4.a8() && zw1Var4.j4 != 5) {
                            X1 = j5;
                            zw1Var = zw1Var4;
                            ug7Var = ug7Var6;
                            ug7Var2 = ug7Var7;
                            j4 = zw1Var4.a();
                        }
                    } else {
                        X1 = ep7.s1(i7).X1(Long.valueOf(j4));
                        zw1Var = null;
                        ug7Var = null;
                        ug7Var2 = null;
                    }
                    vz1 vz1Var = d42Var.p1;
                    if (vz1Var != null) {
                        vz1Var.dismiss();
                    }
                    vz1 vz1Var2 = new vz1(d42Var, context2, f6cVar2, b2);
                    d42Var.p1 = vz1Var2;
                    vz1Var2.s(f32Var, false, new b0(d42Var, eVar2, f6cVar2, (byte) 20));
                    ArrayList arrayList3 = new ArrayList();
                    r32 r32Var = d42Var.K1;
                    if (r32Var == chatAttachAlertPhotoLayout3 || r32Var == d42Var.z1) {
                        eVar = eVar2;
                        chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
                        context = context2;
                        HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
                        ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
                        if (selectedPhotos.isEmpty()) {
                            ug7Var3 = null;
                            z = false;
                            z2 = false;
                        } else {
                            String str2 = "";
                            int ceil = (int) Math.ceil(selectedPhotos.size() / 10.0f);
                            int i8 = 0;
                            int i9 = 0;
                            z = false;
                            z2 = false;
                            ug7 ug7Var8 = null;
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
                                        p07 p07Var = (p07) selectedPhotos.get(selectedPhotosOrder.get(i15));
                                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                        int i17 = i8 + 1;
                                        tL_message.id = i8;
                                        hashMap = selectedPhotos;
                                        tL_message.out = true;
                                        arrayList = selectedPhotosOrder;
                                        tL_message.from_id = ep7.s1(i7).y1(ztc.h(i7).e());
                                        tL_message.peer_id = ep7.s1(i7).y1(j4);
                                        boolean z8 = p07Var.b;
                                        if (z8 || (str = p07Var.h) == null) {
                                            String str4 = p07Var.I;
                                            if (str4 != null) {
                                                tL_message.attachPath = str4;
                                            }
                                        } else {
                                            tL_message.attachPath = str;
                                        }
                                        if (i14 > 0) {
                                            tL_message.grouped_id = nextLong;
                                        }
                                        int i18 = p07Var.F;
                                        int i19 = p07Var.G;
                                        int i20 = p07Var.J;
                                        if (z8) {
                                            i = i18;
                                            if (p07Var.Q == -1) {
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
                                                        if (p07Var.d()) {
                                                            i2 = i19;
                                                            try {
                                                                if (p07Var.m > 0) {
                                                                    File file = new File(p07Var.I);
                                                                    ParcelFileDescriptor open = ParcelFileDescriptor.open(file, TLObject.FLAG_28);
                                                                    try {
                                                                        parcelFileDescriptor2 = open;
                                                                        try {
                                                                            mediaMetadataRetriever2.setDataSource(open.getFileDescriptor(), p07Var.m, file.length() - p07Var.m);
                                                                            mediaMetadataRetriever3 = mediaMetadataRetriever2;
                                                                            p07Var.Q = Integer.parseInt(mediaMetadataRetriever3.extractMetadata(24));
                                                                            mediaMetadataRetriever3.release();
                                                                            boolean z9 = true;
                                                                            if (parcelFileDescriptor2 != null) {
                                                                                try {
                                                                                    parcelFileDescriptor2.close();
                                                                                } catch (IOException e3) {
                                                                                    pj4.g(e3, z9);
                                                                                }
                                                                            }
                                                                        } catch (Exception e4) {
                                                                            e = e4;
                                                                            parcelFileDescriptor = parcelFileDescriptor2;
                                                                            i5 = 0;
                                                                            try {
                                                                                p07Var.Q = i5;
                                                                                pj4.g(e, true);
                                                                                if (mediaMetadataRetriever2 != null) {
                                                                                }
                                                                                if (parcelFileDescriptor != null) {
                                                                                }
                                                                                i20 = p07Var.Q;
                                                                                if ((i20 / 90) % 2 != 0) {
                                                                                }
                                                                                if (p07Var.d()) {
                                                                                }
                                                                                tL_message.media.spoiler = p07Var.M;
                                                                                CharSequence charSequence2 = p07Var.a;
                                                                                if (charSequence2 == null) {
                                                                                }
                                                                                tL_message.message = charSequence;
                                                                                if (TextUtils.isEmpty(charSequence)) {
                                                                                }
                                                                                if (i12 == 0) {
                                                                                }
                                                                                ug7Var4 = new ug7(i7, tL_message, true, false);
                                                                                if (i12 == 0) {
                                                                                }
                                                                                ug7Var4.A0 = p07Var;
                                                                                ug7Var4.B0 = true;
                                                                                ug7Var4.w1 = true;
                                                                                ug7Var4.X2 = Boolean.TRUE;
                                                                                arrayList2 = arrayList4;
                                                                                arrayList2.add(ug7Var4);
                                                                                if (ug7Var8 == null) {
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
                                                                                        pj4.g(e5, true);
                                                                                        if (parcelFileDescriptor2 == null) {
                                                                                            throw th;
                                                                                        }
                                                                                        try {
                                                                                            parcelFileDescriptor2.close();
                                                                                            throw th;
                                                                                        } catch (IOException e6) {
                                                                                            pj4.g(e6, z4);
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
                                                                p07Var.Q = i5;
                                                                pj4.g(e, true);
                                                                if (mediaMetadataRetriever2 != null) {
                                                                    try {
                                                                        mediaMetadataRetriever2.release();
                                                                    } catch (IOException e9) {
                                                                        pj4.g(e9, true);
                                                                    }
                                                                }
                                                                if (parcelFileDescriptor != null) {
                                                                    try {
                                                                        parcelFileDescriptor.close();
                                                                    } catch (IOException e10) {
                                                                        pj4.g(e10, true);
                                                                    }
                                                                }
                                                                i20 = p07Var.Q;
                                                                if ((i20 / 90) % 2 != 0) {
                                                                }
                                                                if (p07Var.d()) {
                                                                }
                                                                tL_message.media.spoiler = p07Var.M;
                                                                CharSequence charSequence22 = p07Var.a;
                                                                if (charSequence22 == null) {
                                                                }
                                                                tL_message.message = charSequence;
                                                                if (TextUtils.isEmpty(charSequence)) {
                                                                    CharSequence[] charSequenceArr = {d42Var.i0().getText()};
                                                                    ug7.d(charSequenceArr[0], true);
                                                                    tL_message.entities = l47.d0(i7).Y(charSequenceArr, true, true);
                                                                    tL_message.message = charSequenceArr[0].toString();
                                                                }
                                                                if (i12 == 0) {
                                                                    TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                                                    if (ug7Var2 != null) {
                                                                    }
                                                                    tL_messageReplyHeader.flags |= 16;
                                                                    tL_messageReplyHeader.reply_to_msg_id = ug7Var.f1();
                                                                    tL_message.reply_to = tL_messageReplyHeader;
                                                                }
                                                                ug7Var4 = new ug7(i7, tL_message, true, false);
                                                                if (i12 == 0) {
                                                                    ug7Var4.C = ug7Var;
                                                                }
                                                                ug7Var4.A0 = p07Var;
                                                                ug7Var4.B0 = true;
                                                                ug7Var4.w1 = true;
                                                                ug7Var4.X2 = Boolean.TRUE;
                                                                arrayList2 = arrayList4;
                                                                arrayList2.add(ug7Var4);
                                                                if (ug7Var8 == null) {
                                                                    ug7Var8 = ug7Var4;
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
                                                        p07Var.Q = Integer.parseInt(mediaMetadataRetriever3.extractMetadata(24));
                                                        mediaMetadataRetriever3.release();
                                                        boolean z92 = true;
                                                        if (parcelFileDescriptor2 != null) {
                                                        }
                                                    } catch (Exception e11) {
                                                        e = e11;
                                                        mediaMetadataRetriever2 = mediaMetadataRetriever3;
                                                        parcelFileDescriptor = parcelFileDescriptor2;
                                                        i5 = 0;
                                                        p07Var.Q = i5;
                                                        pj4.g(e, true);
                                                        if (mediaMetadataRetriever2 != null) {
                                                        }
                                                        if (parcelFileDescriptor != null) {
                                                        }
                                                        i20 = p07Var.Q;
                                                        if ((i20 / 90) % 2 != 0) {
                                                        }
                                                        if (p07Var.d()) {
                                                        }
                                                        tL_message.media.spoiler = p07Var.M;
                                                        CharSequence charSequence222 = p07Var.a;
                                                        if (charSequence222 == null) {
                                                        }
                                                        tL_message.message = charSequence;
                                                        if (TextUtils.isEmpty(charSequence)) {
                                                        }
                                                        if (i12 == 0) {
                                                        }
                                                        ug7Var4 = new ug7(i7, tL_message, true, false);
                                                        if (i12 == 0) {
                                                        }
                                                        ug7Var4.A0 = p07Var;
                                                        ug7Var4.B0 = true;
                                                        ug7Var4.w1 = true;
                                                        ug7Var4.X2 = Boolean.TRUE;
                                                        arrayList2 = arrayList4;
                                                        arrayList2.add(ug7Var4);
                                                        if (ug7Var8 == null) {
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
                                                    mediaMetadataRetriever3.setDataSource(p07Var.I);
                                                    parcelFileDescriptor2 = null;
                                                } catch (Exception e12) {
                                                    e = e12;
                                                    mediaMetadataRetriever2 = mediaMetadataRetriever3;
                                                    parcelFileDescriptor = null;
                                                    i5 = 0;
                                                    p07Var.Q = i5;
                                                    pj4.g(e, true);
                                                    if (mediaMetadataRetriever2 != null) {
                                                    }
                                                    if (parcelFileDescriptor != null) {
                                                    }
                                                    i20 = p07Var.Q;
                                                    if ((i20 / 90) % 2 != 0) {
                                                    }
                                                    if (p07Var.d()) {
                                                    }
                                                    tL_message.media.spoiler = p07Var.M;
                                                    CharSequence charSequence2222 = p07Var.a;
                                                    if (charSequence2222 == null) {
                                                    }
                                                    tL_message.message = charSequence;
                                                    if (TextUtils.isEmpty(charSequence)) {
                                                    }
                                                    if (i12 == 0) {
                                                    }
                                                    ug7Var4 = new ug7(i7, tL_message, true, false);
                                                    if (i12 == 0) {
                                                    }
                                                    ug7Var4.A0 = p07Var;
                                                    ug7Var4.B0 = true;
                                                    ug7Var4.w1 = true;
                                                    ug7Var4.X2 = Boolean.TRUE;
                                                    arrayList2 = arrayList4;
                                                    arrayList2.add(ug7Var4);
                                                    if (ug7Var8 == null) {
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
                                            i20 = p07Var.Q;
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
                                        if (p07Var.d()) {
                                            TLRPC.TL_messageMediaPhoto tL_messageMediaPhoto = new TLRPC.TL_messageMediaPhoto();
                                            tL_message.media = tL_messageMediaPhoto;
                                            j = nextLong;
                                            tL_messageMediaPhoto.live_photo = true;
                                            tL_messageMediaPhoto.photo = new TLRPC.TL_photo();
                                            TLRPC.TL_photoSize tL_photoSize = new TLRPC.TL_photoSize();
                                            tL_photoSize.w = i3;
                                            tL_photoSize.h = i4;
                                            tL_photoSize.location = new TLRPC.TL_fileLocationToBeDeprecated();
                                            tL_message.media.photo.sizes.add(tL_photoSize);
                                            tL_message.media.document = new TLRPC.TL_document();
                                            tL_message.media.document.mime_type = MimeTypeMap.getSingleton().getExtensionFromMimeType(tL_message.attachPath);
                                            TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = new TLRPC.TL_documentAttributeVideo();
                                            tL_documentAttributeVideo.w = i3;
                                            tL_documentAttributeVideo.h = i4;
                                            tL_documentAttributeVideo.duration = p07Var.E;
                                            tL_message.media.document.attributes.add(tL_documentAttributeVideo);
                                        } else {
                                            j = nextLong;
                                            if (p07Var.b) {
                                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                                tL_message.media = tL_messageMediaDocument;
                                                tL_messageMediaDocument.document = new TLRPC.TL_document();
                                                tL_message.media.document.mime_type = MimeTypeMap.getSingleton().getExtensionFromMimeType(tL_message.attachPath);
                                                TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo2 = new TLRPC.TL_documentAttributeVideo();
                                                tL_documentAttributeVideo2.w = i3;
                                                tL_documentAttributeVideo2.h = i4;
                                                tL_documentAttributeVideo2.duration = p07Var.E;
                                                tL_message.media.document.attributes.add(tL_documentAttributeVideo2);
                                            } else {
                                                TLRPC.TL_messageMediaPhoto tL_messageMediaPhoto2 = new TLRPC.TL_messageMediaPhoto();
                                                tL_message.media = tL_messageMediaPhoto2;
                                                tL_messageMediaPhoto2.photo = new TLRPC.TL_photo();
                                                TLRPC.TL_photoSize tL_photoSize2 = new TLRPC.TL_photoSize();
                                                tL_photoSize2.w = i3;
                                                tL_photoSize2.h = i4;
                                                tL_photoSize2.location = new TLRPC.TL_fileLocationToBeDeprecated();
                                                tL_message.media.photo.sizes.add(tL_photoSize2);
                                            }
                                        }
                                        tL_message.media.spoiler = p07Var.M;
                                        CharSequence charSequence22222 = p07Var.a;
                                        charSequence = charSequence22222 == null ? str3 : charSequence22222.toString();
                                        tL_message.message = charSequence;
                                        if (TextUtils.isEmpty(charSequence) && i12 == 0 && i16 == 0) {
                                            CharSequence[] charSequenceArr2 = {d42Var.i0().getText()};
                                            ug7.d(charSequenceArr2[0], true);
                                            tL_message.entities = l47.d0(i7).Y(charSequenceArr2, true, true);
                                            tL_message.message = charSequenceArr2[0].toString();
                                        }
                                        if (i12 == 0 && ug7Var != null && !ug7Var.p) {
                                            TLRPC.TL_messageReplyHeader tL_messageReplyHeader2 = new TLRPC.TL_messageReplyHeader();
                                            if (ug7Var2 != null) {
                                                tL_messageReplyHeader2.flags |= 2;
                                                tL_messageReplyHeader2.reply_to_top_id = ug7Var2.f1();
                                            }
                                            tL_messageReplyHeader2.flags |= 16;
                                            tL_messageReplyHeader2.reply_to_msg_id = ug7Var.f1();
                                            tL_message.reply_to = tL_messageReplyHeader2;
                                        }
                                        ug7Var4 = new ug7(i7, tL_message, true, false);
                                        if (i12 == 0 && ug7Var != null && !ug7Var.p) {
                                            ug7Var4.C = ug7Var;
                                        }
                                        ug7Var4.A0 = p07Var;
                                        ug7Var4.B0 = true;
                                        ug7Var4.w1 = true;
                                        ug7Var4.X2 = Boolean.TRUE;
                                        arrayList2 = arrayList4;
                                        arrayList2.add(ug7Var4);
                                        if (ug7Var8 == null && !TextUtils.isEmpty(tL_message.message)) {
                                            ug7Var8 = ug7Var4;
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
                            ug7Var3 = ug7Var8;
                        }
                        z3 = z2;
                    } else {
                        if (r32Var == d42Var.t1) {
                            if (TextUtils.isEmpty(d42Var.i0().getText())) {
                                i6 = 0;
                                z7 = false;
                            } else {
                                TLRPC.TL_message tL_message2 = new TLRPC.TL_message();
                                tL_message2.id = 0;
                                tL_message2.out = true;
                                tL_message2.from_id = ep7.s1(i7).y1(ztc.h(i7).e());
                                tL_message2.peer_id = ep7.s1(i7).y1(j4);
                                CharSequence[] charSequenceArr3 = {d42Var.i0().getText()};
                                ug7.d(charSequenceArr3[0], true);
                                tL_message2.entities = l47.d0(i7).Y(charSequenceArr3, true, true);
                                tL_message2.message = charSequenceArr3[0].toString();
                                ug7 ug7Var9 = new ug7(i7, tL_message2, true, false);
                                ug7Var9.B0 = true;
                                ug7Var9.w1 = true;
                                ug7Var9.X2 = Boolean.TRUE;
                                arrayList3 = arrayList3;
                                arrayList3.add(ug7Var9);
                                i6 = 1;
                                z7 = true;
                            }
                            ArrayList<TLRPC.User> selected = d42Var.t1.getSelected();
                            boolean z10 = z7;
                            int i21 = 0;
                            while (i21 < selected.size()) {
                                TLRPC.User user = selected.get(i21);
                                Context context3 = context2;
                                TLRPC.TL_message tL_message3 = new TLRPC.TL_message();
                                int i22 = i6 + 1;
                                tL_message3.id = i6;
                                ArrayList<TLRPC.User> arrayList5 = selected;
                                tL_message3.out = true;
                                e eVar4 = eVar2;
                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout4 = chatAttachAlertPhotoLayout3;
                                tL_message3.from_id = ep7.s1(i7).y1(ztc.h(i7).e());
                                tL_message3.peer_id = ep7.s1(i7).y1(j4);
                                TLRPC.TL_messageMediaContact tL_messageMediaContact = new TLRPC.TL_messageMediaContact();
                                tL_message3.media = tL_messageMediaContact;
                                tL_messageMediaContact.phone_number = user.phone;
                                tL_messageMediaContact.first_name = user.first_name;
                                tL_messageMediaContact.last_name = user.last_name;
                                if (user.restriction_reason.isEmpty() || !user.restriction_reason.get(0).text.startsWith("BEGIN:VCARD")) {
                                    tL_message3.media.vcard = "";
                                } else {
                                    tL_message3.media.vcard = user.restriction_reason.get(0).text;
                                }
                                tL_message3.media.user_id = user.id;
                                ug7 ug7Var10 = new ug7(i7, tL_message3, true, false);
                                ug7Var10.B0 = true;
                                ug7Var10.w1 = true;
                                ug7Var10.X2 = Boolean.TRUE;
                                arrayList3.add(ug7Var10);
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
                            if (r32Var == d42Var.y1) {
                                z3 = false;
                                int i23 = 0;
                                ug7Var3 = null;
                                for (int i24 = 0; i24 < d42Var.y1.k0.size(); i24++) {
                                    String str5 = (String) d42Var.y1.k0.get(i24);
                                    if (str5 != null) {
                                        int lastIndexOf = str5.lastIndexOf(File.separator);
                                        String substring = lastIndexOf < 0 ? str5 : str5.substring(lastIndexOf + 1);
                                        if (!TextUtils.isEmpty(substring)) {
                                            TLRPC.TL_message tL_message4 = new TLRPC.TL_message();
                                            int i25 = i23 + 1;
                                            tL_message4.id = i23;
                                            tL_message4.out = true;
                                            tL_message4.from_id = ep7.s1(i7).y1(ztc.h(i7).e());
                                            tL_message4.peer_id = ep7.s1(i7).y1(j4);
                                            TLRPC.TL_messageMediaDocument tL_messageMediaDocument2 = new TLRPC.TL_messageMediaDocument();
                                            tL_message4.media = tL_messageMediaDocument2;
                                            tL_message4.attachPath = str5;
                                            tL_messageMediaDocument2.document = new TLRPC.TL_document();
                                            TLRPC.Document document = tL_message4.media.document;
                                            document.file_name = substring;
                                            document.size = new File(str5).length();
                                            if (TextUtils.isEmpty(tL_message4.message) && i24 == 0) {
                                                z5 = true;
                                                z6 = false;
                                                CharSequence[] charSequenceArr4 = {d42Var.i0().getText()};
                                                tL_message4.entities = l47.d0(i7).Y(charSequenceArr4, true, true);
                                                tL_message4.message = charSequenceArr4[0].toString();
                                            } else {
                                                z5 = true;
                                                z6 = false;
                                            }
                                            ug7 ug7Var11 = new ug7(i7, tL_message4, z5, z6);
                                            ug7Var11.y0 = z5;
                                            ug7Var11.B0 = z5;
                                            ug7Var11.w1 = z5;
                                            ug7Var11.X2 = Boolean.TRUE;
                                            arrayList3.add(ug7Var11);
                                            if (i24 == 0 && ug7Var3 == null && !TextUtils.isEmpty(tL_message4.message)) {
                                                ug7Var3 = ug7Var11;
                                            }
                                            i23 = i25;
                                            z3 = true;
                                        }
                                    }
                                }
                            } else {
                                n42 n42Var = d42Var.u1;
                                if (r32Var == n42Var) {
                                    arrayList3.addAll(n42Var.getSelected());
                                    if (!arrayList3.isEmpty()) {
                                        ug7 ug7Var12 = (ug7) arrayList3.get(0);
                                        CharSequence[] charSequenceArr5 = {d42Var.i0().getText()};
                                        ug7.d(charSequenceArr5[0], true);
                                        ug7Var12.k.entities = l47.d0(i7).Y(charSequenceArr5, true, true);
                                        ug7Var12.k.message = charSequenceArr5[0].toString();
                                        if (!TextUtils.isEmpty(ug7Var12.k.message)) {
                                            ug7Var12.k0();
                                            ug7Var3 = ug7Var12;
                                            if (arrayList3.size() > 1) {
                                                for (int i26 = 0; i26 < Math.ceil(arrayList3.size() / 10.0f); i26++) {
                                                    int i27 = i26 * 10;
                                                    int min2 = Math.min(10, arrayList3.size() - i27);
                                                    long nextLong2 = Utilities.b.nextLong();
                                                    for (int i28 = 0; i28 < min2; i28++) {
                                                        int i29 = i27 + i28;
                                                        if (i29 < arrayList3.size()) {
                                                            ((ug7) arrayList3.get(i29)).k.grouped_id = nextLong2;
                                                        }
                                                    }
                                                }
                                            }
                                            z3 = true;
                                        }
                                    }
                                    ug7Var3 = null;
                                    if (arrayList3.size() > 1) {
                                    }
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                            }
                            z = false;
                        }
                        ug7Var3 = null;
                        z = false;
                    }
                    if (!arrayList3.isEmpty()) {
                        y56 I = y56.I(d42Var.d, f6cVar2, f32Var);
                        if (ug7Var3 != null) {
                            r32 r32Var2 = d42Var.K1;
                            chatAttachAlertPhotoLayout2 = chatAttachAlertPhotoLayout;
                            if (r32Var2 == chatAttachAlertPhotoLayout2 || r32Var2 == d42Var.z1) {
                                r4 = 0;
                                r4 = 0;
                                f6cVar = f6cVar2;
                                j2 = j4;
                                uh7 uh7Var = new uh7(context, R.raw.position_below, on6.M0(2131752535, null), R.raw.position_above, on6.M0(2131752534, null), f6cVar);
                                TLRPC.Message message = ug7Var3.k;
                                boolean z11 = d42Var.k1;
                                message.invert_media = z11;
                                uh7Var.a(!z11, false);
                                uh7Var.setOnClickListener(new b0(d42Var, ug7Var3, uh7Var, (byte) 21));
                                I.q(uh7Var);
                                if (d42Var.O2 == null) {
                                    I.k();
                                }
                            } else {
                                f6cVar = f6cVar2;
                                j2 = j4;
                                r4 = 0;
                            }
                        } else {
                            f6cVar = f6cVar2;
                            chatAttachAlertPhotoLayout2 = chatAttachAlertPhotoLayout;
                            r4 = 0;
                            j2 = j4;
                        }
                        boolean D = muc.D(X1);
                        if (d42Var.O2 == null) {
                            if (zw1Var != null) {
                                if (!dg2.p0(zw1Var.e)) {
                                    break;
                                }
                            }
                            break;
                        }
                        zw1 zw1Var5 = zw1Var;
                        long j6 = j2;
                        r32 r32Var3 = d42Var.K1;
                        if ((r32Var3 == chatAttachAlertPhotoLayout2 || r32Var3 == d42Var.z1) && r32Var3.getSelectedItemsCount() == 1 && zw1Var5 != null && dg2.p0(zw1Var5.e)) {
                            zw1Var2 = zw1Var5;
                            j3 = j6;
                            I.b(R.drawable.input_suggest_paid_24, on6.M0(2131746677, r4), new jm7((Object) d42Var, j6, (Object) zw1Var2, (Object) f6cVar, (byte) 5), false);
                        } else {
                            j3 = j6;
                            zw1Var2 = zw1Var5;
                        }
                        if (d42Var.O2 == null && !D) {
                            I.b(R.drawable.input_notify_off, on6.M0(2131745181, r4), new us0(d42Var, (byte) 6), false);
                        }
                        if (d42Var.O2 == null && z && zw1Var2 != null && dg2.V(zw1Var2.e) && (chatFull = zw1Var2.v8) != null && chatFull.paid_media_allowed) {
                            I.b(R.drawable.menu_feature_paid, on6.M0(2131747336, r4), r4, false);
                            c8 B = I.B();
                            B.setOnClickListener(new xg((Object) d42Var, (Object) context, (Object) B, (Object) f6cVar, (byte) 10));
                            long starsPrice = chatAttachAlertPhotoLayout2.getStarsPrice();
                            if (starsPrice > 0) {
                                B.setText(on6.M0(2131747334, r4));
                                B.setSubtext(on6.G((int) starsPrice, "Stars", new Object[0]));
                            } else {
                                B.setText(on6.M0(2131747336, r4));
                                B.setSubtext(r4);
                            }
                            d42Var.p1.t(starsPrice);
                        }
                        I.b0();
                        d42Var.p1.q(I);
                        d42Var.p1.r(arrayList3);
                        if (d42Var.O2 == null && j3 >= 0 && z3) {
                            d42Var.p1.a(eVar);
                            d42Var.p1.p(d42Var.Z1);
                        }
                        d42Var.p1.show();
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
