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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class hn1 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ hn1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:(4:244|245|246|(14:248|249|250|251|252|253|254|255|256|257|258|259|260|(2:262|263)))(1:332)|256|257|258|259|260|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0713, code lost:
    
        r5 = 2131745532;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x070b, code lost:
    
        if (r8.H1.e() != false) goto L267;
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x047b, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x047c, code lost:
    
        r2 = true;
        if4.g(r0, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0703, code lost:
    
        if (r7.M4() == false) goto L265;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x070d, code lost:
    
        if (r2 == false) goto L269;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x070f, code lost:
    
        r5 = 2131745187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0716, code lost:
    
        r13 = r7;
        r9 = r26;
        r1.b(org.telegram.messenger.beta.R.drawable.msg_calendar2, fg6.M0(r5, r4), new pg2((java.lang.Object) r8, r9, (java.lang.Object) r15, (byte) 17), false);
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
        gw1 gw1Var;
        k97 k97Var;
        k97 k97Var2;
        e eVar;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        Context context;
        k97 k97Var3;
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
        k97 k97Var4;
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
        nvb nvbVar;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2;
        ?? r4;
        long j2;
        gw1 gw1Var2;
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
                gw1 gw1Var3 = (gw1) obj4;
                TL_keyboard.KeyboardInlineButton keyboardInlineButton = (TL_keyboard.KeyboardInlineButton) obj3;
                k97 k97Var5 = (k97) obj2;
                uv1 uv1Var = (uv1) obj;
                TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) vob.a(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrl.class);
                if (gw1Var3.getParentActivity() == null || (!(gw1Var3.d1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || vob.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || vob.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeCallback.class) || vob.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeGame.class) || vob.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeBuy.class) || vob.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || vob.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) || tL_inlineButtonTypeUrl == null)) {
                    return false;
                }
                gw1Var3.oa(null, tL_inlineButtonTypeUrl.url, true, null, k97Var5);
                try {
                    uv1Var.performHapticFeedback(0, 1);
                } catch (Exception unused) {
                }
                return true;
            default:
                b32 b32Var = (b32) obj4;
                Context context2 = (Context) obj3;
                nvb nvbVar2 = (nvb) obj2;
                e eVar2 = (e) obj;
                d22 d22Var = b32Var.R1;
                e eVar3 = b32Var.k1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout3 = b32Var.p1;
                int i7 = b32Var.N2;
                long j4 = b32Var.a1;
                if ((j4 != 0 || (eVar3 instanceof gw1)) && b32Var.L0 - b32Var.M0 >= 0 && !b32Var.x0.f) {
                    if (eVar3 instanceof gw1) {
                        gw1 gw1Var4 = (gw1) eVar3;
                        TLRPC.User i8 = gw1Var4.i();
                        k97 k97Var6 = gw1Var4.F5;
                        k97 k97Var7 = gw1Var4.C5;
                        if (!gw1Var4.W7() && gw1Var4.g4 != 5) {
                            X1 = i8;
                            gw1Var = gw1Var4;
                            k97Var = k97Var6;
                            k97Var2 = k97Var7;
                            j4 = gw1Var4.a();
                        }
                    } else {
                        X1 = qh7.s1(i7).X1(Long.valueOf(j4));
                        gw1Var = null;
                        k97Var = null;
                        k97Var2 = null;
                    }
                    vy1 vy1Var = b32Var.m1;
                    if (vy1Var != null) {
                        vy1Var.dismiss();
                    }
                    vy1 vy1Var2 = new vy1(b32Var, context2, nvbVar2, b2);
                    b32Var.m1 = vy1Var2;
                    vy1Var2.s(d22Var, false, new c0(b32Var, eVar2, nvbVar2, (byte) 20));
                    ArrayList arrayList3 = new ArrayList();
                    p22 p22Var = b32Var.H1;
                    if (p22Var == chatAttachAlertPhotoLayout3 || p22Var == b32Var.w1) {
                        eVar = eVar2;
                        chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
                        context = context2;
                        HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
                        ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
                        if (selectedPhotos.isEmpty()) {
                            k97Var3 = null;
                            z = false;
                            z2 = false;
                        } else {
                            String str2 = "";
                            int ceil = (int) Math.ceil(selectedPhotos.size() / 10.0f);
                            int i9 = 0;
                            int i10 = 0;
                            z = false;
                            z2 = false;
                            k97 k97Var8 = null;
                            while (i10 < ceil) {
                                int i11 = i10 * 10;
                                String str3 = str2;
                                int i12 = ceil;
                                int min = Math.min(10, selectedPhotos.size() - i11);
                                ArrayList arrayList4 = arrayList3;
                                long nextLong = Utilities.b.nextLong();
                                i9 = i9;
                                int i13 = i10;
                                int i14 = 0;
                                while (i14 < min) {
                                    int i15 = min;
                                    int i16 = i11 + i14;
                                    int i17 = i14;
                                    if (i16 >= selectedPhotosOrder.size()) {
                                        hashMap = selectedPhotos;
                                        arrayList = selectedPhotosOrder;
                                        j = nextLong;
                                        arrayList2 = arrayList4;
                                    } else {
                                        ct6 ct6Var = (ct6) selectedPhotos.get(selectedPhotosOrder.get(i16));
                                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                        int i18 = i9 + 1;
                                        tL_message.id = i9;
                                        hashMap = selectedPhotos;
                                        tL_message.out = true;
                                        arrayList = selectedPhotosOrder;
                                        tL_message.from_id = qh7.s1(i7).y1(uic.h(i7).e());
                                        tL_message.peer_id = qh7.s1(i7).y1(j4);
                                        boolean z8 = ct6Var.b;
                                        if (z8 || (str = ct6Var.h) == null) {
                                            String str4 = ct6Var.I;
                                            if (str4 != null) {
                                                tL_message.attachPath = str4;
                                            }
                                        } else {
                                            tL_message.attachPath = str;
                                        }
                                        if (i15 > 0) {
                                            tL_message.grouped_id = nextLong;
                                        }
                                        int i19 = ct6Var.F;
                                        int i20 = ct6Var.G;
                                        int i21 = ct6Var.J;
                                        if (z8) {
                                            i = i19;
                                            if (ct6Var.Q == -1) {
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
                                                        i2 = i20;
                                                    }
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    i2 = i20;
                                                    parcelFileDescriptor = null;
                                                    i5 = 0;
                                                    mediaMetadataRetriever2 = null;
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    mediaMetadataRetriever = null;
                                                }
                                                try {
                                                    try {
                                                        if (ct6Var.d()) {
                                                            i2 = i20;
                                                            try {
                                                                if (ct6Var.m > 0) {
                                                                    File file = new File(ct6Var.I);
                                                                    ParcelFileDescriptor open = ParcelFileDescriptor.open(file, TLObject.FLAG_28);
                                                                    try {
                                                                        parcelFileDescriptor2 = open;
                                                                        try {
                                                                            mediaMetadataRetriever2.setDataSource(open.getFileDescriptor(), ct6Var.m, file.length() - ct6Var.m);
                                                                            mediaMetadataRetriever3 = mediaMetadataRetriever2;
                                                                            ct6Var.Q = Integer.parseInt(mediaMetadataRetriever3.extractMetadata(24));
                                                                            mediaMetadataRetriever3.release();
                                                                            boolean z9 = true;
                                                                            if (parcelFileDescriptor2 != null) {
                                                                                try {
                                                                                    parcelFileDescriptor2.close();
                                                                                } catch (IOException e3) {
                                                                                    if4.g(e3, z9);
                                                                                }
                                                                            }
                                                                        } catch (Exception e4) {
                                                                            e = e4;
                                                                            parcelFileDescriptor = parcelFileDescriptor2;
                                                                            i5 = 0;
                                                                            try {
                                                                                ct6Var.Q = i5;
                                                                                if4.g(e, true);
                                                                                if (mediaMetadataRetriever2 != null) {
                                                                                }
                                                                                if (parcelFileDescriptor != null) {
                                                                                }
                                                                                i21 = ct6Var.Q;
                                                                                if ((i21 / 90) % 2 != 0) {
                                                                                }
                                                                                if (ct6Var.d()) {
                                                                                }
                                                                                tL_message.media.spoiler = ct6Var.M;
                                                                                CharSequence charSequence2 = ct6Var.a;
                                                                                if (charSequence2 == null) {
                                                                                }
                                                                                tL_message.message = charSequence;
                                                                                if (TextUtils.isEmpty(charSequence)) {
                                                                                }
                                                                                if (i13 == 0) {
                                                                                }
                                                                                k97Var4 = new k97(i7, tL_message, true, false);
                                                                                if (i13 == 0) {
                                                                                }
                                                                                k97Var4.A0 = ct6Var;
                                                                                k97Var4.B0 = true;
                                                                                k97Var4.w1 = true;
                                                                                k97Var4.W2 = Boolean.TRUE;
                                                                                arrayList2 = arrayList4;
                                                                                arrayList2.add(k97Var4);
                                                                                if (k97Var8 == null) {
                                                                                }
                                                                                i9 = i18;
                                                                                z = true;
                                                                                z2 = true;
                                                                                i14 = i17 + 1;
                                                                                arrayList4 = arrayList2;
                                                                                min = i15;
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
                                                                                        if4.g(e5, true);
                                                                                        if (parcelFileDescriptor2 == null) {
                                                                                            throw th;
                                                                                        }
                                                                                        try {
                                                                                            parcelFileDescriptor2.close();
                                                                                            throw th;
                                                                                        } catch (IOException e6) {
                                                                                            if4.g(e6, z4);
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
                                                                ct6Var.Q = i5;
                                                                if4.g(e, true);
                                                                if (mediaMetadataRetriever2 != null) {
                                                                    try {
                                                                        mediaMetadataRetriever2.release();
                                                                    } catch (IOException e9) {
                                                                        if4.g(e9, true);
                                                                    }
                                                                }
                                                                if (parcelFileDescriptor != null) {
                                                                    try {
                                                                        parcelFileDescriptor.close();
                                                                    } catch (IOException e10) {
                                                                        if4.g(e10, true);
                                                                    }
                                                                }
                                                                i21 = ct6Var.Q;
                                                                if ((i21 / 90) % 2 != 0) {
                                                                }
                                                                if (ct6Var.d()) {
                                                                }
                                                                tL_message.media.spoiler = ct6Var.M;
                                                                CharSequence charSequence22 = ct6Var.a;
                                                                if (charSequence22 == null) {
                                                                }
                                                                tL_message.message = charSequence;
                                                                if (TextUtils.isEmpty(charSequence)) {
                                                                    CharSequence[] charSequenceArr = {b32Var.j0().getText()};
                                                                    k97.d(charSequenceArr[0], true);
                                                                    tL_message.entities = yw6.d0(i7).Y(charSequenceArr, true, true);
                                                                    tL_message.message = charSequenceArr[0].toString();
                                                                }
                                                                if (i13 == 0) {
                                                                    TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                                                    if (k97Var2 != null) {
                                                                    }
                                                                    tL_messageReplyHeader.flags |= 16;
                                                                    tL_messageReplyHeader.reply_to_msg_id = k97Var.f1();
                                                                    tL_message.reply_to = tL_messageReplyHeader;
                                                                }
                                                                k97Var4 = new k97(i7, tL_message, true, false);
                                                                if (i13 == 0) {
                                                                    k97Var4.C = k97Var;
                                                                }
                                                                k97Var4.A0 = ct6Var;
                                                                k97Var4.B0 = true;
                                                                k97Var4.w1 = true;
                                                                k97Var4.W2 = Boolean.TRUE;
                                                                arrayList2 = arrayList4;
                                                                arrayList2.add(k97Var4);
                                                                if (k97Var8 == null) {
                                                                    k97Var8 = k97Var4;
                                                                }
                                                                i9 = i18;
                                                                z = true;
                                                                z2 = true;
                                                                i14 = i17 + 1;
                                                                arrayList4 = arrayList2;
                                                                min = i15;
                                                                selectedPhotos = hashMap;
                                                                selectedPhotosOrder = arrayList;
                                                                nextLong = j;
                                                            }
                                                        } else {
                                                            i2 = i20;
                                                        }
                                                        ct6Var.Q = Integer.parseInt(mediaMetadataRetriever3.extractMetadata(24));
                                                        mediaMetadataRetriever3.release();
                                                        boolean z92 = true;
                                                        if (parcelFileDescriptor2 != null) {
                                                        }
                                                    } catch (Exception e11) {
                                                        e = e11;
                                                        mediaMetadataRetriever2 = mediaMetadataRetriever3;
                                                        parcelFileDescriptor = parcelFileDescriptor2;
                                                        i5 = 0;
                                                        ct6Var.Q = i5;
                                                        if4.g(e, true);
                                                        if (mediaMetadataRetriever2 != null) {
                                                        }
                                                        if (parcelFileDescriptor != null) {
                                                        }
                                                        i21 = ct6Var.Q;
                                                        if ((i21 / 90) % 2 != 0) {
                                                        }
                                                        if (ct6Var.d()) {
                                                        }
                                                        tL_message.media.spoiler = ct6Var.M;
                                                        CharSequence charSequence222 = ct6Var.a;
                                                        if (charSequence222 == null) {
                                                        }
                                                        tL_message.message = charSequence;
                                                        if (TextUtils.isEmpty(charSequence)) {
                                                        }
                                                        if (i13 == 0) {
                                                        }
                                                        k97Var4 = new k97(i7, tL_message, true, false);
                                                        if (i13 == 0) {
                                                        }
                                                        k97Var4.A0 = ct6Var;
                                                        k97Var4.B0 = true;
                                                        k97Var4.w1 = true;
                                                        k97Var4.W2 = Boolean.TRUE;
                                                        arrayList2 = arrayList4;
                                                        arrayList2.add(k97Var4);
                                                        if (k97Var8 == null) {
                                                        }
                                                        i9 = i18;
                                                        z = true;
                                                        z2 = true;
                                                        i14 = i17 + 1;
                                                        arrayList4 = arrayList2;
                                                        min = i15;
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
                                                    mediaMetadataRetriever3.setDataSource(ct6Var.I);
                                                    parcelFileDescriptor2 = null;
                                                } catch (Exception e12) {
                                                    e = e12;
                                                    mediaMetadataRetriever2 = mediaMetadataRetriever3;
                                                    parcelFileDescriptor = null;
                                                    i5 = 0;
                                                    ct6Var.Q = i5;
                                                    if4.g(e, true);
                                                    if (mediaMetadataRetriever2 != null) {
                                                    }
                                                    if (parcelFileDescriptor != null) {
                                                    }
                                                    i21 = ct6Var.Q;
                                                    if ((i21 / 90) % 2 != 0) {
                                                    }
                                                    if (ct6Var.d()) {
                                                    }
                                                    tL_message.media.spoiler = ct6Var.M;
                                                    CharSequence charSequence2222 = ct6Var.a;
                                                    if (charSequence2222 == null) {
                                                    }
                                                    tL_message.message = charSequence;
                                                    if (TextUtils.isEmpty(charSequence)) {
                                                    }
                                                    if (i13 == 0) {
                                                    }
                                                    k97Var4 = new k97(i7, tL_message, true, false);
                                                    if (i13 == 0) {
                                                    }
                                                    k97Var4.A0 = ct6Var;
                                                    k97Var4.B0 = true;
                                                    k97Var4.w1 = true;
                                                    k97Var4.W2 = Boolean.TRUE;
                                                    arrayList2 = arrayList4;
                                                    arrayList2.add(k97Var4);
                                                    if (k97Var8 == null) {
                                                    }
                                                    i9 = i18;
                                                    z = true;
                                                    z2 = true;
                                                    i14 = i17 + 1;
                                                    arrayList4 = arrayList2;
                                                    min = i15;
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
                                                i2 = i20;
                                            }
                                            i21 = ct6Var.Q;
                                        } else {
                                            i = i19;
                                            i2 = i20;
                                        }
                                        if ((i21 / 90) % 2 != 0) {
                                            i4 = i;
                                            i3 = i2;
                                        } else {
                                            i3 = i;
                                            i4 = i2;
                                        }
                                        if (ct6Var.d()) {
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
                                            tL_documentAttributeVideo.duration = ct6Var.E;
                                            tL_message.media.document.attributes.add(tL_documentAttributeVideo);
                                        } else {
                                            j = nextLong;
                                            if (ct6Var.b) {
                                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                                tL_message.media = tL_messageMediaDocument;
                                                tL_messageMediaDocument.document = new TLRPC.TL_document();
                                                tL_message.media.document.mime_type = MimeTypeMap.getSingleton().getExtensionFromMimeType(tL_message.attachPath);
                                                TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo2 = new TLRPC.TL_documentAttributeVideo();
                                                tL_documentAttributeVideo2.w = i3;
                                                tL_documentAttributeVideo2.h = i4;
                                                tL_documentAttributeVideo2.duration = ct6Var.E;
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
                                        tL_message.media.spoiler = ct6Var.M;
                                        CharSequence charSequence22222 = ct6Var.a;
                                        charSequence = charSequence22222 == null ? str3 : charSequence22222.toString();
                                        tL_message.message = charSequence;
                                        if (TextUtils.isEmpty(charSequence) && i13 == 0 && i17 == 0) {
                                            CharSequence[] charSequenceArr2 = {b32Var.j0().getText()};
                                            k97.d(charSequenceArr2[0], true);
                                            tL_message.entities = yw6.d0(i7).Y(charSequenceArr2, true, true);
                                            tL_message.message = charSequenceArr2[0].toString();
                                        }
                                        if (i13 == 0 && k97Var != null && !k97Var.p) {
                                            TLRPC.TL_messageReplyHeader tL_messageReplyHeader2 = new TLRPC.TL_messageReplyHeader();
                                            if (k97Var2 != null) {
                                                tL_messageReplyHeader2.flags |= 2;
                                                tL_messageReplyHeader2.reply_to_top_id = k97Var2.f1();
                                            }
                                            tL_messageReplyHeader2.flags |= 16;
                                            tL_messageReplyHeader2.reply_to_msg_id = k97Var.f1();
                                            tL_message.reply_to = tL_messageReplyHeader2;
                                        }
                                        k97Var4 = new k97(i7, tL_message, true, false);
                                        if (i13 == 0 && k97Var != null && !k97Var.p) {
                                            k97Var4.C = k97Var;
                                        }
                                        k97Var4.A0 = ct6Var;
                                        k97Var4.B0 = true;
                                        k97Var4.w1 = true;
                                        k97Var4.W2 = Boolean.TRUE;
                                        arrayList2 = arrayList4;
                                        arrayList2.add(k97Var4);
                                        if (k97Var8 == null && !TextUtils.isEmpty(tL_message.message)) {
                                            k97Var8 = k97Var4;
                                        }
                                        i9 = i18;
                                        z = true;
                                        z2 = true;
                                    }
                                    i14 = i17 + 1;
                                    arrayList4 = arrayList2;
                                    min = i15;
                                    selectedPhotos = hashMap;
                                    selectedPhotosOrder = arrayList;
                                    nextLong = j;
                                }
                                arrayList3 = arrayList4;
                                i10 = i13 + 1;
                                ceil = i12;
                                str2 = str3;
                            }
                            k97Var3 = k97Var8;
                        }
                        z3 = z2;
                    } else {
                        if (p22Var == b32Var.q1) {
                            if (TextUtils.isEmpty(b32Var.j0().getText())) {
                                i6 = 0;
                                z7 = false;
                            } else {
                                TLRPC.TL_message tL_message2 = new TLRPC.TL_message();
                                tL_message2.id = 0;
                                tL_message2.out = true;
                                tL_message2.from_id = qh7.s1(i7).y1(uic.h(i7).e());
                                tL_message2.peer_id = qh7.s1(i7).y1(j4);
                                CharSequence[] charSequenceArr3 = {b32Var.j0().getText()};
                                k97.d(charSequenceArr3[0], true);
                                tL_message2.entities = yw6.d0(i7).Y(charSequenceArr3, true, true);
                                tL_message2.message = charSequenceArr3[0].toString();
                                k97 k97Var9 = new k97(i7, tL_message2, true, false);
                                k97Var9.B0 = true;
                                k97Var9.w1 = true;
                                k97Var9.W2 = Boolean.TRUE;
                                arrayList3 = arrayList3;
                                arrayList3.add(k97Var9);
                                i6 = 1;
                                z7 = true;
                            }
                            ArrayList<TLRPC.User> selected = b32Var.q1.getSelected();
                            boolean z10 = z7;
                            int i22 = 0;
                            while (i22 < selected.size()) {
                                TLRPC.User user = selected.get(i22);
                                Context context3 = context2;
                                TLRPC.TL_message tL_message3 = new TLRPC.TL_message();
                                int i23 = i6 + 1;
                                tL_message3.id = i6;
                                ArrayList<TLRPC.User> arrayList5 = selected;
                                tL_message3.out = true;
                                e eVar4 = eVar2;
                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout4 = chatAttachAlertPhotoLayout3;
                                tL_message3.from_id = qh7.s1(i7).y1(uic.h(i7).e());
                                tL_message3.peer_id = qh7.s1(i7).y1(j4);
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
                                k97 k97Var10 = new k97(i7, tL_message3, true, false);
                                k97Var10.B0 = true;
                                k97Var10.w1 = true;
                                k97Var10.W2 = Boolean.TRUE;
                                arrayList3.add(k97Var10);
                                i22++;
                                selected = arrayList5;
                                i6 = i23;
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
                            if (p22Var == b32Var.v1) {
                                z3 = false;
                                int i24 = 0;
                                k97Var3 = null;
                                for (int i25 = 0; i25 < b32Var.v1.h0.size(); i25++) {
                                    String str5 = (String) b32Var.v1.h0.get(i25);
                                    if (str5 != null) {
                                        int lastIndexOf = str5.lastIndexOf(File.separator);
                                        String substring = lastIndexOf < 0 ? str5 : str5.substring(lastIndexOf + 1);
                                        if (!TextUtils.isEmpty(substring)) {
                                            TLRPC.TL_message tL_message4 = new TLRPC.TL_message();
                                            int i26 = i24 + 1;
                                            tL_message4.id = i24;
                                            tL_message4.out = true;
                                            tL_message4.from_id = qh7.s1(i7).y1(uic.h(i7).e());
                                            tL_message4.peer_id = qh7.s1(i7).y1(j4);
                                            TLRPC.TL_messageMediaDocument tL_messageMediaDocument2 = new TLRPC.TL_messageMediaDocument();
                                            tL_message4.media = tL_messageMediaDocument2;
                                            tL_message4.attachPath = str5;
                                            tL_messageMediaDocument2.document = new TLRPC.TL_document();
                                            TLRPC.Document document = tL_message4.media.document;
                                            document.file_name = substring;
                                            document.size = new File(str5).length();
                                            if (TextUtils.isEmpty(tL_message4.message) && i25 == 0) {
                                                z5 = true;
                                                z6 = false;
                                                CharSequence[] charSequenceArr4 = {b32Var.j0().getText()};
                                                tL_message4.entities = yw6.d0(i7).Y(charSequenceArr4, true, true);
                                                tL_message4.message = charSequenceArr4[0].toString();
                                            } else {
                                                z5 = true;
                                                z6 = false;
                                            }
                                            k97 k97Var11 = new k97(i7, tL_message4, z5, z6);
                                            k97Var11.y0 = z5;
                                            k97Var11.B0 = z5;
                                            k97Var11.w1 = z5;
                                            k97Var11.W2 = Boolean.TRUE;
                                            arrayList3.add(k97Var11);
                                            if (i25 == 0 && k97Var3 == null && !TextUtils.isEmpty(tL_message4.message)) {
                                                k97Var3 = k97Var11;
                                            }
                                            i24 = i26;
                                            z3 = true;
                                        }
                                    }
                                }
                            } else {
                                l32 l32Var = b32Var.r1;
                                if (p22Var == l32Var) {
                                    arrayList3.addAll(l32Var.getSelected());
                                    if (!arrayList3.isEmpty()) {
                                        k97 k97Var12 = (k97) arrayList3.get(0);
                                        CharSequence[] charSequenceArr5 = {b32Var.j0().getText()};
                                        k97.d(charSequenceArr5[0], true);
                                        k97Var12.k.entities = yw6.d0(i7).Y(charSequenceArr5, true, true);
                                        k97Var12.k.message = charSequenceArr5[0].toString();
                                        if (!TextUtils.isEmpty(k97Var12.k.message)) {
                                            k97Var12.k0();
                                            k97Var3 = k97Var12;
                                            if (arrayList3.size() > 1) {
                                                for (int i27 = 0; i27 < Math.ceil(arrayList3.size() / 10.0f); i27++) {
                                                    int i28 = i27 * 10;
                                                    int min2 = Math.min(10, arrayList3.size() - i28);
                                                    long nextLong2 = Utilities.b.nextLong();
                                                    for (int i29 = 0; i29 < min2; i29++) {
                                                        int i30 = i28 + i29;
                                                        if (i30 < arrayList3.size()) {
                                                            ((k97) arrayList3.get(i30)).k.grouped_id = nextLong2;
                                                        }
                                                    }
                                                }
                                            }
                                            z3 = true;
                                        }
                                    }
                                    k97Var3 = null;
                                    if (arrayList3.size() > 1) {
                                    }
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                            }
                            z = false;
                        }
                        k97Var3 = null;
                        z = false;
                    }
                    if (!arrayList3.isEmpty()) {
                        sy5 I = sy5.I(b32Var.d, nvbVar2, d22Var);
                        if (k97Var3 != null) {
                            p22 p22Var2 = b32Var.H1;
                            chatAttachAlertPhotoLayout2 = chatAttachAlertPhotoLayout;
                            if (p22Var2 == chatAttachAlertPhotoLayout2 || p22Var2 == b32Var.w1) {
                                r4 = 0;
                                r4 = 0;
                                nvbVar = nvbVar2;
                                j2 = j4;
                                la7 la7Var = new la7(context, R.raw.position_below, fg6.M0(2131752534, null), R.raw.position_above, fg6.M0(2131752533, null), nvbVar);
                                TLRPC.Message message = k97Var3.k;
                                boolean z11 = b32Var.h1;
                                message.invert_media = z11;
                                la7Var.a(!z11, false);
                                la7Var.setOnClickListener(new c0(b32Var, k97Var3, la7Var, (byte) 21));
                                I.q(la7Var);
                                if (b32Var.L2 == null) {
                                    I.k();
                                }
                            } else {
                                nvbVar = nvbVar2;
                                j2 = j4;
                                r4 = 0;
                            }
                        } else {
                            nvbVar = nvbVar2;
                            chatAttachAlertPhotoLayout2 = chatAttachAlertPhotoLayout;
                            r4 = 0;
                            j2 = j4;
                        }
                        boolean D = ijc.D(X1);
                        if (b32Var.L2 == null) {
                            if (gw1Var != null) {
                                if (!se2.p0(gw1Var.e)) {
                                    break;
                                }
                            }
                            break;
                        }
                        gw1 gw1Var5 = gw1Var;
                        long j5 = j2;
                        p22 p22Var3 = b32Var.H1;
                        if ((p22Var3 == chatAttachAlertPhotoLayout2 || p22Var3 == b32Var.w1) && p22Var3.getSelectedItemsCount() == 1 && gw1Var5 != null && se2.p0(gw1Var5.e)) {
                            gw1Var2 = gw1Var5;
                            j3 = j5;
                            I.b(R.drawable.input_suggest_paid_24, fg6.M0(2131746746, r4), new ye7((Object) b32Var, j5, (Object) gw1Var2, (Object) nvbVar, (byte) 5), false);
                        } else {
                            j3 = j5;
                            gw1Var2 = gw1Var5;
                        }
                        if (b32Var.L2 == null && !D) {
                            I.b(R.drawable.input_notify_off, fg6.M0(2131745256, r4), new yr0(b32Var, (byte) 6), false);
                        }
                        if (b32Var.L2 == null && z && gw1Var2 != null && se2.V(gw1Var2.e) && (chatFull = gw1Var2.s8) != null && chatFull.paid_media_allowed) {
                            I.b(R.drawable.menu_feature_paid, fg6.M0(2131747405, r4), r4, false);
                            c8 B = I.B();
                            B.setOnClickListener(new qg((Object) b32Var, (Object) context, (Object) B, (Object) nvbVar, (byte) 10));
                            long starsPrice = chatAttachAlertPhotoLayout2.getStarsPrice();
                            if (starsPrice > 0) {
                                B.setText(fg6.M0(2131747403, r4));
                                B.setSubtext(fg6.G((int) starsPrice, "Stars", new Object[0]));
                            } else {
                                B.setText(fg6.M0(2131747405, r4));
                                B.setSubtext(r4);
                            }
                            b32Var.m1.t(starsPrice);
                        }
                        I.b0();
                        b32Var.m1.q(I);
                        b32Var.m1.r(arrayList3);
                        if (b32Var.L2 == null && j3 >= 0 && z3) {
                            b32Var.m1.a(eVar);
                            b32Var.m1.p(b32Var.W1);
                        }
                        b32Var.m1.show();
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
