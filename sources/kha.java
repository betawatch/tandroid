// default package

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.KeyEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.Serializable;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipException;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.tlgen.TLMethod_channels_toggleUsername;
import org.telegram.tlgen.TLMethod_messages_requestUrlAuth;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kha implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ kha(n54 n54Var, xs4 xs4Var, TLObject tLObject, TLRPC.StickerSet stickerSet, TLRPC.Document document, boolean z) {
        this.a = (byte) 8;
        this.c = n54Var;
        this.e = xs4Var;
        this.d = tLObject;
        this.f = stickerSet;
        this.h = document;
        this.b = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x040a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        ArrayList arrayList;
        LongSparseIntArray longSparseIntArray;
        kp6 kp6Var;
        kp6 kp6Var2;
        SparseIntArray sparseIntArray;
        kp6 kp6Var3;
        boolean z;
        int i;
        kp6 kp6Var4;
        ArrayList arrayList2;
        int i2;
        kp6 kp6Var5;
        long j;
        kp6 kp6Var6;
        kha khaVar = this;
        pk7 pk7Var = (pk7) khaVar.c;
        TLRPC.TL_messages_dialogs tL_messages_dialogs = (TLRPC.TL_messages_dialogs) khaVar.d;
        kp6 kp6Var7 = (kp6) khaVar.e;
        kp6 kp6Var8 = (kp6) khaVar.f;
        LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) khaVar.h;
        ArrayList arrayList3 = pk7Var.y;
        SparseIntArray sparseIntArray2 = pk7Var.U1;
        kp6 kp6Var9 = pk7Var.U;
        kp6 kp6Var10 = pk7Var.V;
        SparseArray sparseArray = pk7Var.X;
        aic aicVar = pk7Var.l4;
        kp6 kp6Var11 = pk7Var.T;
        Long l = 0L;
        long j2 = 0;
        pk7Var.m4(tL_messages_dialogs.users, true);
        pk7Var.f4(tL_messages_dialogs.chats, true);
        int i3 = 0;
        while (i3 < kp6Var7.m()) {
            Long l2 = l;
            long j3 = kp6Var7.j(i3);
            if (l21.a) {
                longSparseIntArray = longSparseIntArray2;
                zf4.b("processDialogsUpdate " + j3);
            } else {
                longSparseIntArray = longSparseIntArray2;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) kp6Var7.n(i3);
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) kp6Var11.f(j3);
            ArrayList arrayList4 = arrayList3;
            ArrayList arrayList5 = (ArrayList) kp6Var8.f(dialog.id);
            boolean z2 = khaVar.b;
            if (dialog2 == null) {
                if (l21.a) {
                    zf4.b("processDialogsUpdate dialog null");
                }
                kp6Var = kp6Var7;
                sparseIntArray2.put(dialog.folder_id, sparseIntArray2.get(dialog.folder_id, 0) + 1);
                kp6Var11.k(j3, dialog);
                kp6Var9.k(j3, arrayList5);
                if (arrayList5 == null || arrayList5.size() <= 0) {
                    kp6Var2 = kp6Var8;
                    if (z2) {
                        pk7Var.J(dialog, null, j2);
                    }
                    if (l21.a) {
                        zf4.b("processDialogsUpdate new message is null");
                    }
                } else {
                    int i4 = 0;
                    while (i4 < arrayList5.size()) {
                        fc7 fc7Var = (fc7) arrayList5.get(i4);
                        if (fc7Var != null) {
                            kp6Var6 = kp6Var8;
                            if (fc7Var.k.peer_id.channel_id == j2) {
                                sparseArray.put(fc7Var.i1(), fc7Var);
                                pk7Var.O = Math.min(pk7Var.O, fc7Var.k.date);
                                long j4 = fc7Var.k.random_id;
                                if (j4 != j2) {
                                    kp6Var10.k(j4, fc7Var);
                                }
                            }
                        } else {
                            kp6Var6 = kp6Var8;
                        }
                        i4++;
                        kp6Var8 = kp6Var6;
                    }
                    kp6Var2 = kp6Var8;
                    if (l21.a) {
                        zf4.b("processDialogsUpdate new message not null");
                    }
                }
                if (aicVar.v(j3)) {
                    aicVar.e(j3);
                }
                sparseIntArray = sparseIntArray2;
                kp6Var4 = kp6Var9;
                i = i3;
            } else {
                kp6Var = kp6Var7;
                kp6Var2 = kp6Var8;
                if (l21.a) {
                    zf4.b("processDialogsUpdate dialog not null");
                }
                dialog2.unread_count = dialog.unread_count;
                int i5 = dialog2.unread_mentions_count;
                int i6 = dialog.unread_mentions_count;
                sparseIntArray = sparseIntArray2;
                if (i5 != i6) {
                    dialog2.unread_mentions_count = i6;
                    kp6 kp6Var12 = kp6Var9;
                    if (pk7Var.p0.contains(Long.valueOf(dialog2.id))) {
                        kp6Var3 = kp6Var12;
                        pk7Var.getNotificationCenter().k(xw7.g1, Long.valueOf(dialog2.id), l2, Integer.valueOf(dialog2.unread_mentions_count));
                    } else {
                        kp6Var3 = kp6Var12;
                    }
                } else {
                    kp6Var3 = kp6Var9;
                }
                int i7 = dialog2.unread_reactions_count;
                int i8 = dialog.unread_reactions_count;
                if (i7 != i8) {
                    dialog2.unread_reactions_count = i8;
                    pk7Var.getNotificationCenter().k(xw7.g5, Long.valueOf(dialog2.id), l2, Integer.valueOf(dialog2.unread_reactions_count), null);
                }
                int i9 = dialog2.unread_poll_votes_count;
                int i10 = dialog.unread_poll_votes_count;
                if (i9 != i10) {
                    dialog2.unread_poll_votes_count = i10;
                    pk7Var.getNotificationCenter().k(xw7.h5, Long.valueOf(dialog2.id), l2, Integer.valueOf(dialog2.unread_poll_votes_count), null);
                }
                kp6 kp6Var13 = kp6Var3;
                ArrayList arrayList6 = (ArrayList) kp6Var13.f(j3);
                for (int i11 = 0; arrayList6 != null && i11 < arrayList6.size(); i11++) {
                    if (arrayList6.get(i11) != null && ((fc7) arrayList6.get(i11)).Z) {
                        z = true;
                        break;
                    }
                }
                z = false;
                if (l21.a) {
                    i = i3;
                    StringBuilder sb = new StringBuilder("processDialogsUpdate oldMsgs (count = ");
                    sb.append(arrayList6 == null ? "null" : Integer.valueOf(arrayList6.size()));
                    sb.append(") old top_message = ");
                    sb.append(dialog2.top_message);
                    sb.append(" new top_message = ");
                    sb.append(dialog.top_message);
                    sb.append("  unread_count =");
                    sb.append(dialog2.unread_count);
                    sb.append(" fromCache=");
                    sb.append(z2);
                    zf4.b(sb.toString());
                    zf4.b("processDialogsUpdate oldMsgDeleted " + z);
                } else {
                    i = i3;
                }
                if (arrayList6 == null || dialog2.top_message > 0) {
                    if (!z && dialog.top_message <= dialog2.top_message) {
                        if ((arrayList6 == null) == (arrayList5 == null) && (arrayList6 == null || arrayList5 == null || arrayList6.size() == arrayList5.size())) {
                            kp6Var4 = kp6Var13;
                            if (z2 && arrayList5 == null) {
                                j = 0;
                                pk7Var.J(dialog, null, 0L);
                                if (!l21.a) {
                                    zf4.b("processDialogsUpdate new messages are null");
                                }
                                i3 = i + 1;
                                khaVar = this;
                                j2 = j;
                                l = l2;
                                longSparseIntArray2 = longSparseIntArray;
                                arrayList3 = arrayList4;
                                kp6Var7 = kp6Var;
                                kp6Var8 = kp6Var2;
                                sparseIntArray2 = sparseIntArray;
                                kp6Var9 = kp6Var4;
                            }
                        }
                    }
                    kp6Var11.k(j3, dialog);
                    kp6Var13.k(j3, arrayList5);
                    int i12 = 0;
                    while (arrayList6 != null && i12 < arrayList6.size()) {
                        fc7 fc7Var2 = (fc7) arrayList6.get(i12);
                        if (fc7Var2 != null) {
                            i2 = i12;
                            kp6Var5 = kp6Var13;
                            if (fc7Var2.k.peer_id.channel_id == 0) {
                                sparseArray.remove(fc7Var2.i1());
                                long j5 = fc7Var2.k.random_id;
                                if (j5 != 0) {
                                    kp6Var10.l(j5);
                                }
                            }
                        } else {
                            i2 = i12;
                            kp6Var5 = kp6Var13;
                        }
                        i12 = i2 + 1;
                        kp6Var13 = kp6Var5;
                    }
                    kp6Var4 = kp6Var13;
                    if (arrayList5 != null) {
                        int i13 = 0;
                        while (i13 < arrayList5.size()) {
                            fc7 fc7Var3 = (fc7) arrayList5.get(i13);
                            int i14 = 0;
                            while (arrayList6 != null && i14 < arrayList6.size()) {
                                fc7 fc7Var4 = (fc7) arrayList6.get(i14);
                                if (fc7Var4 != null) {
                                    arrayList2 = arrayList6;
                                    if (fc7Var4.i1() == fc7Var3.i1()) {
                                        fc7Var3.Z = fc7Var4.Z;
                                        break;
                                    }
                                } else {
                                    arrayList2 = arrayList6;
                                }
                                i14++;
                                arrayList6 = arrayList2;
                            }
                            arrayList2 = arrayList6;
                            if (fc7Var3 != null && fc7Var3.k.peer_id.channel_id == 0) {
                                sparseArray.put(fc7Var3.i1(), fc7Var3);
                                pk7Var.O = Math.min(pk7Var.O, fc7Var3.k.date);
                                long j6 = fc7Var3.k.random_id;
                                if (j6 != 0) {
                                    kp6Var10.k(j6, fc7Var3);
                                }
                            }
                            i13++;
                            arrayList6 = arrayList2;
                        }
                    }
                    if (aicVar.v(j3)) {
                        aicVar.e(j3);
                    }
                    if (z2) {
                        j = 0;
                        pk7Var.J(dialog, null, 0L);
                        if (!l21.a) {
                        }
                        i3 = i + 1;
                        khaVar = this;
                        j2 = j;
                        l = l2;
                        longSparseIntArray2 = longSparseIntArray;
                        arrayList3 = arrayList4;
                        kp6Var7 = kp6Var;
                        kp6Var8 = kp6Var2;
                        sparseIntArray2 = sparseIntArray;
                        kp6Var9 = kp6Var4;
                    }
                } else {
                    if (z || pk7.G3(arrayList5) > pk7.G3(arrayList6)) {
                        kp6Var11.k(j3, dialog);
                        kp6Var13.k(j3, arrayList5);
                        for (int i15 = 0; i15 < arrayList6.size(); i15++) {
                            fc7 fc7Var5 = (fc7) arrayList6.get(i15);
                            if (fc7Var5 != null && fc7Var5.k.peer_id.channel_id == 0) {
                                sparseArray.remove(fc7Var5.i1());
                            }
                        }
                        if (arrayList5 != null) {
                            for (int i16 = 0; i16 < arrayList5.size(); i16++) {
                                fc7 fc7Var6 = (fc7) arrayList5.get(i16);
                                int i17 = 0;
                                while (true) {
                                    if (i17 >= arrayList6.size()) {
                                        break;
                                    }
                                    fc7 fc7Var7 = (fc7) arrayList6.get(i17);
                                    if (fc7Var7 != null && fc7Var7.i1() == fc7Var6.i1()) {
                                        fc7Var6.Z = fc7Var7.Z;
                                        break;
                                    }
                                    i17++;
                                }
                                if (fc7Var6 != null && fc7Var6.k.peer_id.channel_id == 0) {
                                    sparseArray.put(fc7Var6.i1(), fc7Var6);
                                    pk7Var.O = Math.min(pk7Var.O, fc7Var6.k.date);
                                    long j7 = fc7Var6.k.random_id;
                                    if (j7 != 0) {
                                        kp6Var10.k(j7, fc7Var6);
                                    }
                                }
                            }
                        }
                        for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                            long j8 = ((fc7) arrayList6.get(i18)).k.random_id;
                            if (j8 != 0) {
                                kp6Var10.l(j8);
                            }
                        }
                        if (aicVar.v(j3)) {
                            aicVar.e(j3);
                        }
                    }
                    kp6Var4 = kp6Var13;
                }
            }
            j = 0;
            i3 = i + 1;
            khaVar = this;
            j2 = j;
            l = l2;
            longSparseIntArray2 = longSparseIntArray;
            arrayList3 = arrayList4;
            kp6Var7 = kp6Var;
            kp6Var8 = kp6Var2;
            sparseIntArray2 = sparseIntArray;
            kp6Var9 = kp6Var4;
        }
        LongSparseIntArray longSparseIntArray3 = longSparseIntArray2;
        ArrayList arrayList7 = arrayList3;
        arrayList7.clear();
        int m = kp6Var11.m();
        int i19 = 0;
        while (i19 < m) {
            TLRPC.Dialog dialog3 = (TLRPC.Dialog) kp6Var11.n(i19);
            if (pk7Var.w0.h(dialog3.id) >= 0) {
                arrayList = arrayList7;
            } else {
                arrayList = arrayList7;
                arrayList.add(dialog3);
            }
            i19++;
            arrayList7 = arrayList;
        }
        pk7Var.k5(null);
        pk7Var.getNotificationCenter().k(xw7.r, new Object[0]);
        pk7Var.getNotificationsController().J(longSparseIntArray3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0410  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x04bd A[Catch: all -> 0x04c3, TRY_LEAVE, TryCatch #4 {all -> 0x04c3, blocks: (B:188:0x04b5, B:190:0x04bd), top: B:187:0x04b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x050f  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0550  */
    /* JADX WARN: Type inference failed for: r15v31 */
    /* JADX WARN: Type inference failed for: r15v32, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r15v34 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        File file;
        boolean z;
        boolean renameTo;
        boolean z2;
        String str;
        ?? r15;
        String str2;
        String str3;
        Bitmap bitmap;
        byte b;
        byte b2 = 13;
        byte b3 = 4;
        byte b4 = 3;
        byte b5 = 5;
        byte b6 = 8;
        byte b7 = 1;
        int i2 = 0;
        switch (this.a) {
            case 0:
                pia piaVar = (pia) this.c;
                TLObject tLObject = (TLObject) this.d;
                TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth = (TLMethod_messages_requestUrlAuth) this.e;
                zv1 zv1Var = (zv1) this.f;
                String str4 = (String) this.h;
                boolean z3 = this.b;
                if (tLObject == null) {
                    dk.n0(zv1Var, str4, false, z3);
                    return;
                }
                if (tLObject instanceof TLRPC.TL_urlAuthResultRequest) {
                    h08.b(false, piaVar.currentAccount, tLMethod_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultRequest) tLObject, null, null, null, false, null);
                    return;
                } else if (tLObject instanceof TLRPC.TL_urlAuthResultAccepted) {
                    h08.b(false, piaVar.currentAccount, tLMethod_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultAccepted) tLObject, null, null, null, false, null);
                    return;
                } else {
                    if (tLObject instanceof TLRPC.TL_urlAuthResultDefault) {
                        dk.n0(zv1Var, str4, false, z3);
                        return;
                    }
                    return;
                }
            case 1:
                ((CameraController) this.c).lambda$recordVideo$13(this.d, (CameraController.ICameraView) this.e, (File) this.f, this.b, (Runnable) this.h);
                return;
            case 2:
                sk1 sk1Var = (sk1) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                Activity activity = (Activity) this.h;
                boolean z4 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error == null) {
                    twoStepVerificationActivity.u0();
                    twoStepVerificationActivity.finishFragment();
                    if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueWithdrawalUrl) {
                        s11.u(sk1Var.getContext(), ((TLRPC.TL_payments_starsRevenueWithdrawalUrl) tLObject2).url);
                        if (z4) {
                            sk1Var.I(true);
                        }
                    }
                    sk1Var.K();
                    return;
                }
                if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                    if ("SRP_ID_INVALID".equals(tL_error.text)) {
                        ConnectionsManager.getInstance(sk1Var.o0).sendRequest(new TLMethod_account_getPassword(), new fk1((Object) sk1Var, (Object) twoStepVerificationActivity, z4, (byte) 0), 8);
                        return;
                    }
                    twoStepVerificationActivity.u0();
                    twoStepVerificationActivity.finishFragment();
                    j41.e0(tL_error);
                    return;
                }
                twoStepVerificationActivity.u0();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                alertDialog$Builder.a.S = wi6.M0(2131751253, null);
                LinearLayout linearLayout = new LinearLayout(activity);
                linearLayout.setPadding(bm.M(24.0f), bm.M(2.0f), bm.M(24.0f), 0);
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                TextView textView = new TextView(activity);
                int i3 = p0c.d5;
                r1c.X(textView, i3, null);
                textView.setTextSize(1, 16.0f);
                textView.setGravity((wi6.a0 ? 5 : 3) | 48);
                textView.setText(bm.W2(wi6.M0(2131742238, null)));
                linearLayout.addView(textView, n6f.o(-1, -2));
                LinearLayout linearLayout2 = new LinearLayout(activity);
                linearLayout2.setOrientation(0);
                linearLayout.addView(linearLayout2, n6f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                ImageView imageView = new ImageView(activity);
                imageView.setImageResource(R.drawable.list_circle);
                imageView.setPadding(wi6.a0 ? bm.M(11.0f) : 0, bm.M(9.0f), wi6.a0 ? 0 : bm.M(11.0f), 0);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                r1c.s(imageView, i3, null, mode);
                TextView textView2 = new TextView(activity);
                r1c.X(textView2, i3, null);
                textView2.setTextSize(1, 16.0f);
                textView2.setGravity((wi6.a0 ? 5 : 3) | 48);
                textView2.setText(bm.W2(wi6.M0(2131751256, null)));
                if (wi6.a0) {
                    linearLayout2.addView(textView2, n6f.o(-1, -2));
                    linearLayout2.addView(imageView, n6f.r(-2, -2, 5));
                } else {
                    linearLayout2.addView(imageView, n6f.o(-2, -2));
                    linearLayout2.addView(textView2, n6f.o(-1, -2));
                }
                LinearLayout k = xu2.k(activity, 0);
                linearLayout.addView(k, n6f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                ImageView imageView2 = new ImageView(activity);
                imageView2.setImageResource(R.drawable.list_circle);
                imageView2.setPadding(wi6.a0 ? bm.M(11.0f) : 0, bm.M(9.0f), wi6.a0 ? 0 : bm.M(11.0f), 0);
                r1c.s(imageView2, i3, null, mode);
                TextView textView3 = new TextView(activity);
                r1c.X(textView3, i3, null);
                textView3.setTextSize(1, 16.0f);
                textView3.setGravity((wi6.a0 ? 5 : 3) | 48);
                textView3.setText(bm.W2(wi6.M0(2131751255, null)));
                if (wi6.a0) {
                    k.addView(textView3, n6f.o(-1, -2));
                    i = 5;
                    k.addView(imageView2, n6f.r(-2, -2, 5));
                } else {
                    i = 5;
                    k.addView(imageView2, n6f.o(-2, -2));
                    k.addView(textView3, n6f.o(-1, -2));
                }
                if ("PASSWORD_MISSING".equals(tL_error.text)) {
                    alertDialog$Builder.j(wi6.M0(2131751247, null), new vj1(sk1Var));
                    alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                } else {
                    TextView textView4 = new TextView(activity);
                    r1c.X(textView4, i3, null);
                    textView4.setTextSize(1, 16.0f);
                    nu9.q(textView4, (wi6.a0 ? i : 3) | 48, null, 2131751254);
                    linearLayout.addView(textView4, n6f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                    alertDialog$Builder.g(wi6.M0(2131747424, null), null);
                }
                twoStepVerificationActivity.showDialog(alertDialog$Builder.a);
                return;
            case 3:
                ((zv1) this.f).X8((yd2) this.c, this.b, (String) this.h, (TLRPC.User[]) this.d, (CharacterStyle) this.e);
                return;
            case 4:
                zv1 zv1Var2 = (zv1) this.f;
                de deVar = (de) this.c;
                boolean[] zArr = (boolean[]) this.d;
                boolean z5 = this.b;
                fc7 fc7Var = (fc7) this.e;
                TLRPC.TL_webPage tL_webPage = (TLRPC.TL_webPage) this.h;
                try {
                    deVar.dismiss();
                } catch (Throwable unused) {
                }
                if (zArr[0]) {
                    return;
                }
                if (z5) {
                    zv1Var2.createArticleViewer(false).L(fc7Var, tL_webPage, null, null);
                    return;
                }
                try {
                    bm.v2(fc7Var, zv1Var2.getParentActivity(), zv1Var2.Ia, false);
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    zv1Var2.E4(fc7Var);
                    return;
                }
            case 5:
                qb2 qb2Var = (qb2) this.c;
                TLMethod_channels_toggleUsername tLMethod_channels_toggleUsername = (TLMethod_channels_toggleUsername) this.e;
                TLObject tLObject3 = (TLObject) this.d;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.f;
                boolean z6 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                sb2 sb2Var = qb2Var.a;
                tb2 tb2Var = sb2Var.i3;
                tb2Var.Q.remove(tLMethod_channels_toggleUsername.username);
                if (tLObject3 instanceof TLRPC.TL_boolTrue) {
                    sb2Var.H1(tL_username, !z6, false);
                } else if (tL_error2 == null || !"USERNAMES_ACTIVE_TOO_MUCH".equals(tL_error2.text)) {
                    sb2Var.H1(tL_username, z6, true);
                    tb2Var.b0();
                } else {
                    bm.g3(new vh7(qb2Var, tL_username, z6, b2));
                }
                tb2Var.getMessagesController().L5(tL_username.username, tb2Var.Y, tL_username.active);
                return;
            case 6:
                yx2 yx2Var = (yx2) this.c;
                boolean z7 = this.b;
                ArrayList arrayList = (ArrayList) this.d;
                HashMap hashMap = (HashMap) this.e;
                HashMap hashMap2 = (HashMap) this.f;
                ArrayList arrayList2 = (ArrayList) this.h;
                if (z7) {
                    int size = arrayList.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        TLRPC.User Z1 = yx2Var.getMessagesController().Z1(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i4)).user_id));
                        if (Z1 != null && !TextUtils.isEmpty(Z1.phone)) {
                            String str5 = Z1.phone;
                            vx2 vx2Var = (vx2) hashMap.get(str5.substring(Math.max(0, str5.length() - 7)));
                            if (vx2Var == null) {
                                String a = vx2.a(Z1.first_name, Z1.last_name);
                                ArrayList arrayList3 = (ArrayList) hashMap2.get(a);
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                    hashMap2.put(a, arrayList3);
                                    arrayList2.add(a);
                                }
                                arrayList3.add(Z1);
                            } else if (vx2Var.m == null) {
                                vx2Var.m = Z1;
                            }
                        }
                    }
                }
                Collator u = yx2.u();
                Iterator it = hashMap2.values().iterator();
                while (it.hasNext()) {
                    Collections.sort((ArrayList) it.next(), new ro0(u, b4));
                }
                Collections.sort(arrayList2, new ro0(u, b3));
                bm.g3(new mx2(yx2Var, arrayList2, hashMap, hashMap2));
                return;
            case 7:
                y33 y33Var = (y33) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                l61 l61Var = (l61) this.e;
                boolean z8 = this.b;
                HashSet hashSet = (HashSet) this.f;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.h;
                if (!(tLObject4 instanceof TLRPC.Updates)) {
                    if (!(tLObject4 instanceof TL_phone.groupCall)) {
                        if (tL_error3 != null) {
                            vu8.v(y33Var.E, y33Var.H0, tL_error3, false);
                            return;
                        }
                        return;
                    }
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject4;
                    pk7.u1(y33Var.a).m4(groupcall.users, false);
                    pk7.u1(y33Var.a).f4(groupcall.chats, false);
                    if (LaunchActivity.L1 == null) {
                        y33Var.T1 = false;
                        l61Var.setLoading(false);
                        return;
                    }
                    TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                    TLRPC.GroupCall groupCall = groupcall.call;
                    tL_inputGroupCall.id = groupCall.id;
                    tL_inputGroupCall.access_hash = groupCall.access_hash;
                    y33Var.dismiss();
                    syc.g(LaunchActivity.L1, y33Var.a, tL_inputGroupCall, z8, groupcall.call, hashSet);
                    return;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject4;
                pk7.u1(y33Var.a).m4(updates.users, false);
                pk7.u1(y33Var.a).f4(updates.chats, false);
                ArrayList y0 = pk7.y0(updates, TL_update.TL_updateGroupCall.class);
                int size2 = y0.size();
                int i5 = 0;
                TLRPC.GroupCall groupCall2 = null;
                while (i5 < size2) {
                    Object obj = y0.get(i5);
                    i5++;
                    groupCall2 = ((TL_update.TL_updateGroupCall) obj).call;
                }
                Utilities.d.b(new qy2(y33Var, updates, b6));
                if (groupCall2 == null || LaunchActivity.L1 == null) {
                    y33Var.T1 = false;
                    l61Var.setLoading(false);
                    return;
                }
                TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
                tL_inputGroupCall2.id = groupCall2.id;
                tL_inputGroupCall2.access_hash = groupCall2.access_hash;
                y33Var.dismiss();
                syc.g(LaunchActivity.L1, y33Var.a, tL_inputGroupCall2, z8, groupCall2, hashSet);
                return;
            case 8:
                ((n54) this.c).I((xs4) this.e, (TLObject) this.d, (TLRPC.StickerSet) this.f, (TLRPC.Document) this.h, this.b, true);
                return;
            case 9:
                ef4 ef4Var = (ef4) this.c;
                File file2 = (File) this.d;
                File file3 = (File) this.e;
                File file4 = (File) this.f;
                File file5 = (File) this.h;
                boolean z9 = this.b;
                if (file2 != null) {
                    file2.delete();
                }
                if (file3 != null) {
                    file3.delete();
                }
                if (file4 != null) {
                    file4.delete();
                }
                if (file5 != null) {
                    if (ef4Var.b1) {
                        try {
                            GZIPInputStream gZIPInputStream = new GZIPInputStream(new FileInputStream(file5));
                            uf4.q(gZIPInputStream, ef4Var.L0);
                            gZIPInputStream.close();
                            file5.delete();
                            file = ef4Var.L0;
                            z = false;
                            try {
                                ef4Var.b1 = false;
                            } catch (ZipException unused2) {
                                file5 = file;
                                ef4Var.b1 = z;
                                if (ef4Var.b1) {
                                }
                            } catch (Throwable th) {
                                th = th;
                                Typeface typeface = bm.a;
                                zf4.g(th, !((th instanceof FileNotFoundException) || (th instanceof EOFException)));
                                if (l21.a) {
                                    zf4.d("unable to ungzip temp = " + file5 + " to final = " + ef4Var.M0);
                                }
                                file5 = file;
                                if (ef4Var.b1) {
                                }
                            }
                        } catch (ZipException unused3) {
                            z = false;
                        } catch (Throwable th2) {
                            th = th2;
                            file = file5;
                        }
                        file5 = file;
                    }
                    if (ef4Var.b1) {
                        Utilities.d.b(new ue4(ef4Var, b5));
                        return;
                    }
                    if (ef4Var.q0 instanceof TLRPC.TL_theme) {
                        try {
                            renameTo = bm.E(file5, ef4Var.M0);
                        } catch (Exception e2) {
                            zf4.g(e2, true);
                            z2 = false;
                            if (!z2) {
                                try {
                                    z2 = bm.E(file5, ef4Var.M0);
                                    if (z2) {
                                    }
                                } catch (Throwable th3) {
                                    zf4.g(th3, true);
                                }
                            }
                            if (z2) {
                            }
                            Utilities.d.b(new ze4(ef4Var, z9, b7));
                            return;
                        }
                    } else {
                        try {
                            if (ef4Var.d1 != null) {
                                synchronized (ef4.n1) {
                                    try {
                                        ef4Var.M0 = new File(ef4Var.U0, ef4Var.t);
                                        int i6 = 1;
                                        while (ef4Var.M0.exists()) {
                                            int lastIndexOf = ef4Var.t.lastIndexOf(46);
                                            ef4Var.M0 = new File(ef4Var.U0, lastIndexOf > 0 ? ef4Var.t.substring(0, lastIndexOf) + " (" + i6 + ")" + ef4Var.t.substring(lastIndexOf) : ef4Var.t + " (" + i6 + ")");
                                            i6++;
                                        }
                                    } finally {
                                    }
                                }
                            }
                            renameTo = file5.renameTo(ef4Var.M0);
                        } catch (Exception e3) {
                            zf4.g(e3, true);
                            z2 = false;
                            if (!z2) {
                            }
                            if (z2) {
                            }
                            Utilities.d.b(new ze4(ef4Var, z9, b7));
                            return;
                        }
                    }
                    z2 = renameTo;
                    if (!z2 && ef4Var.n0 == 3) {
                        z2 = bm.E(file5, ef4Var.M0);
                        if (z2) {
                            ef4Var.M0.delete();
                        }
                    }
                    if (z2) {
                        ef4Var.P0 = true;
                        if (ef4Var.d1 != null && ef4Var.M0.exists()) {
                            sf4 sf4Var = ef4Var.h0;
                            uy uyVar = ef4Var.d1;
                            File file6 = ef4Var.M0;
                            gg4 gg4Var = sf4Var.e.d;
                            long j = uyVar.b;
                            int i7 = uyVar.c;
                            byte b8 = uyVar.d;
                            String file7 = file6 != null ? file6.toString() : null;
                            gg4Var.getClass();
                            gg4Var.i(new dg4(gg4Var, j, i7, b8, file7, 0));
                        }
                    } else {
                        if (l21.a) {
                            zf4.d("unable to rename temp = " + file5 + " to final = " + ef4Var.M0 + " retry = " + ef4Var.n0);
                        }
                        int i8 = ef4Var.n0 + 1;
                        ef4Var.n0 = i8;
                        if (i8 < 3) {
                            ef4Var.Z = (byte) 1;
                            Utilities.d.c(new ze4(ef4Var, z9, (byte) 0), 200L);
                            return;
                        } else {
                            ef4Var.M0 = file5;
                            ef4Var.P0 = false;
                        }
                    }
                }
                Utilities.d.b(new ze4(ef4Var, z9, b7));
                return;
            case 10:
                p77 p77Var = (p77) this.c;
                Pair pair = (Pair) this.d;
                p77Var.b.i.w(((Integer) pair.first).intValue(), (f77) pair.second, (qh6) this.e, (t07) this.f, (IOException) this.h, this.b);
                return;
            case 11:
                a();
                return;
            case 12:
                String str6 = (String) this.h;
                String str7 = (String) this.c;
                boolean z10 = this.b;
                HashSet hashSet2 = (HashSet) this.d;
                c8 c8Var = (c8) this.e;
                k0c k0cVar = (k0c) this.f;
                if (!TextUtils.equals(str6, str7) && (!z10 || !hashSet2.contains(str6))) {
                    b7 = 0;
                }
                c8Var.setRightIcon(b7 != 0 ? R.drawable.news_menu_check : 0);
                if (b7 != 0 && c8Var.getRightIcon() != null) {
                    c8Var.getRightIcon().setColorFilter(new PorterDuffColorFilter(p0c.u0(p0c.A6, k0cVar), PorterDuff.Mode.SRC_IN));
                }
                c8Var.setPadding(bm.M(16.0f), 0, bm.M(15.0f), 0);
                return;
            case 13:
                hv7 hv7Var = (hv7) this.c;
                ud6 ud6Var = (ud6) this.d;
                boolean z11 = this.b;
                String str8 = (String) this.h;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                if (hv7Var.a.getParentActivity() != null) {
                    g16 L = g16.L(hv7Var.a, ud6Var);
                    g5a e4 = hv7Var.e(L);
                    if (z11 && hv7Var.a().n4.B0.f) {
                        str = null;
                        r15 = 0;
                        L.b(R.drawable.ic_gram, wi6.M0(2131742467, null), new cv7(hv7Var, str8, b3), false);
                    } else {
                        str = null;
                        r15 = 0;
                    }
                    L.b(R.drawable.msg_copy, wi6.M0(2131742623, str), new ev7(hv7Var, e4, str8, r15), r15);
                    if (z11) {
                        L.b(R.drawable.msg_search, wi6.M0(2131742337, str), new cv7(hv7Var, str8, b5), r15);
                        L.k();
                        if (userArr[r15] != null) {
                            L.j(hv7Var.a.getCurrentAccount(), userArr[r15].id, new im7(hv7Var, userArr, (byte) 17));
                        } else {
                            L.p(13, -1, wi6.M0(2131742670, null));
                        }
                    }
                    hv7Var.h(e4, L, ud6Var, characterStyle, null);
                    return;
                }
                return;
            case 14:
                o6b o6bVar = (o6b) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                hb5 hb5Var = (hb5) this.f;
                TwoStepVerificationActivity twoStepVerificationActivity2 = (TwoStepVerificationActivity) this.h;
                boolean z12 = this.b;
                TLObject tLObject5 = (TLObject) this.d;
                long j2 = o6bVar.O1;
                if (o6bVar.getContext() != null) {
                    if (tL_error4 != null && hb5Var != null && tL_error4.text.startsWith("TMP_PASSWORD")) {
                        hb5Var.a(Boolean.TRUE);
                        return;
                    }
                    if (hb5Var != null) {
                        hb5Var.a(Boolean.FALSE);
                    }
                    if (tL_error4 != null) {
                        o6bVar.P1(tL_error4, twoStepVerificationActivity2, z12);
                        return;
                    }
                    if (twoStepVerificationActivity2 != null) {
                        twoStepVerificationActivity2.u0();
                        twoStepVerificationActivity2.finishFragment();
                    }
                    if (tLObject5 instanceof TL_stars.starGiftWithdrawalUrl) {
                        s11.w(o6bVar.getContext(), ((TL_stars.starGiftWithdrawalUrl) tLObject5).url, false);
                        return;
                    }
                    if (!(tLObject5 instanceof TLRPC.TL_boolTrue)) {
                        if (tLObject5 instanceof TLRPC.TL_boolFalse) {
                            j41.c0("NULL_ERROR");
                            return;
                        }
                        return;
                    }
                    TL_stars.TL_starGiftUnique A1 = o6bVar.A1();
                    c F = c.F(o6bVar.a);
                    if (A1 != null) {
                        str2 = A1.gift_address;
                        str3 = A1.slug;
                    } else {
                        str2 = null;
                        str3 = null;
                    }
                    g85 g85Var = F.C;
                    bm.r(g85Var);
                    F.z = str2;
                    F.A = str3;
                    F.B = 0;
                    F.D().d();
                    F.J().h();
                    F.O();
                    int i9 = F.B;
                    long[] jArr = c.V;
                    if (i9 < 7) {
                        F.B = i9 + 1;
                        bm.h3(g85Var, jArr[i9]);
                    }
                    long e5 = znc.h(o6bVar.a).e();
                    a9b.v(o6bVar.a, false).M(e5);
                    if (j2 != 0 && j2 != e5) {
                        a9b.v(o6bVar.a, false).M(j2);
                    }
                    if (A1 != null && !TextUtils.isEmpty(A1.slug)) {
                        l38.z(o6bVar.a, A1.slug, true, null);
                        bm.g3(new dra((Object) new g4b((byte) 1), (Object) A1.getDocument(), (Object) wi6.M0(2131750013, null), (byte) 15));
                    }
                    o6bVar.dismiss();
                    return;
                }
                return;
            default:
                w6d w6dVar = (w6d) this.c;
                int[] iArr = (int[]) this.d;
                int[] iArr2 = (int[]) this.e;
                int[] iArr3 = (int[]) this.f;
                int[] iArr4 = (int[]) this.h;
                boolean z13 = this.b;
                xr3 xr3Var = y8d.a;
                int i10 = 0;
                while (true) {
                    int i11 = xw7.J4;
                    if (i10 >= 288) {
                        int i12 = 0;
                        while (i12 < 288) {
                            for (int i13 = i2; i13 < 288; i13++) {
                                iArr4[i13] = iArr3[(i13 * xw7.K4) + i12];
                            }
                            int i14 = i2;
                            while (i14 < 288) {
                                int min = Math.min(i11, i14 + 8);
                                int i15 = 128;
                                for (int max = Math.max(i2, i14 - 8); max <= min; max++) {
                                    int i16 = iArr4[max];
                                    if (i16 < 8) {
                                        int i17 = max - i14;
                                        int i18 = (i17 * i17) + (i16 * i16);
                                        if (i18 < i15) {
                                            i15 = i18;
                                        }
                                    }
                                }
                                iArr3[(i14 * xw7.K4) + i12] = y8d.b[i15];
                                i14++;
                                i11 = xw7.J4;
                                i2 = 0;
                            }
                            i12++;
                            i11 = xw7.J4;
                            i2 = 0;
                        }
                        int i19 = 0;
                        while (i19 < 82944) {
                            int i20 = iArr[i19];
                            int i21 = i20 >>> 24;
                            int max2 = Math.max(iArr3[i19], i21);
                            if (i21 != 255) {
                                if (i21 == 0) {
                                    i20 = 16777215 | (max2 << 24);
                                } else {
                                    int i22 = ((255 - i21) * max2) / xw7.d4;
                                    int i23 = i21 + i22;
                                    int i24 = ((i20 >> 16) & xw7.d4) * i21;
                                    int i25 = i22 * xw7.d4;
                                    b = b6;
                                    i20 = ((((i20 & xw7.d4) * i21) + i25) / i23) | (i23 << 24) | (((i24 + i25) / i23) << 16) | ((((((i20 >> 8) & xw7.d4) * i21) + i25) / i23) << 8);
                                    iArr2[i19] = i20;
                                    i19++;
                                    b6 = b;
                                }
                            }
                            b = b6;
                            iArr2[i19] = i20;
                            i19++;
                            b6 = b;
                        }
                        if (z13) {
                            int i26 = 0;
                            for (int i27 = 0; i27 < 82944; i27 += 7) {
                                if ((iArr2[i27] >>> 24) > 0) {
                                    i26++;
                                }
                            }
                            if (i26 > 592) {
                                Bitmap createBitmap = Bitmap.createBitmap(iArr2, xw7.K4, xw7.K4, Bitmap.Config.ARGB_8888);
                                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 128, 128, true);
                                Bitmap extractAlpha = createScaledBitmap.extractAlpha();
                                bitmap = Bitmap.createBitmap(xw7.F2, xw7.F2, Bitmap.Config.ALPHA_8);
                                Paint paint = new Paint(1);
                                paint.setMaskFilter(new BlurMaskFilter(5.0f, BlurMaskFilter.Blur.NORMAL));
                                new Canvas(bitmap).drawBitmap(extractAlpha, 24.0f, 24.0f, paint);
                                createBitmap.recycle();
                                createScaledBitmap.recycle();
                                extractAlpha.recycle();
                                bm.g3(new ptc(w6dVar, iArr2, bitmap, (byte) 18));
                                return;
                            }
                        }
                        bitmap = null;
                        bm.g3(new ptc(w6dVar, iArr2, bitmap, (byte) 18));
                        return;
                    }
                    int i28 = i10 * xw7.K4;
                    int i29 = 8;
                    for (int i30 = 0; i30 < 288; i30++) {
                        int i31 = i28 + i30;
                        i29 = (iArr[i31] >>> 24) >= 128 ? 0 : Math.min(i29 + 1, 8);
                        iArr3[i31] = i29;
                    }
                    int i32 = 8;
                    while (i11 >= 0) {
                        int i33 = i28 + i11;
                        i32 = iArr3[i33] == 0 ? 0 : Math.min(i32 + 1, 8);
                        if (i32 < iArr3[i33]) {
                            iArr3[i33] = i32;
                        }
                        i11--;
                    }
                    i10++;
                }
        }
    }

    public /* synthetic */ kha(zv1 zv1Var, yd2 yd2Var, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        this.a = (byte) 3;
        this.f = zv1Var;
        this.c = yd2Var;
        this.b = z;
        this.h = str;
        this.d = userArr;
        this.e = characterStyle;
    }

    public /* synthetic */ kha(qb2 qb2Var, TLMethod_channels_toggleUsername tLMethod_channels_toggleUsername, TLObject tLObject, TLRPC.TL_username tL_username, boolean z, TLRPC.TL_error tL_error) {
        this.a = (byte) 5;
        this.c = qb2Var;
        this.e = tLMethod_channels_toggleUsername;
        this.d = tLObject;
        this.f = tL_username;
        this.b = z;
        this.h = tL_error;
    }

    public /* synthetic */ kha(yx2 yx2Var, boolean z, ArrayList arrayList, HashMap hashMap, HashMap hashMap2, ArrayList arrayList2) {
        this.a = (byte) 6;
        this.c = yx2Var;
        this.b = z;
        this.d = arrayList;
        this.e = hashMap;
        this.f = hashMap2;
        this.h = arrayList2;
    }

    public /* synthetic */ kha(y33 y33Var, TLObject tLObject, l61 l61Var, boolean z, HashSet hashSet, TLRPC.TL_error tL_error) {
        this.a = (byte) 7;
        this.c = y33Var;
        this.d = tLObject;
        this.e = l61Var;
        this.b = z;
        this.f = hashSet;
        this.h = tL_error;
    }

    public /* synthetic */ kha(zv1 zv1Var, de deVar, boolean[] zArr, boolean z, fc7 fc7Var, TLRPC.TL_webPage tL_webPage) {
        this.a = (byte) 4;
        this.f = zv1Var;
        this.c = deVar;
        this.d = zArr;
        this.b = z;
        this.e = fc7Var;
        this.h = tL_webPage;
    }

    public /* synthetic */ kha(hv7 hv7Var, ud6 ud6Var, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        this.a = (byte) 13;
        this.c = hv7Var;
        this.d = ud6Var;
        this.b = z;
        this.h = str;
        this.e = userArr;
        this.f = characterStyle;
    }

    public /* synthetic */ kha(KeyEvent.Callback callback, TLRPC.TL_error tL_error, Object obj, Object obj2, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.c = callback;
        this.e = tL_error;
        this.f = obj;
        this.h = obj2;
        this.b = z;
        this.d = tLObject;
    }

    public /* synthetic */ kha(Object obj, Object obj2, Object obj3, Object obj4, Serializable serializable, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = serializable;
        this.b = z;
    }

    public /* synthetic */ kha(Object obj, Object obj2, Object obj3, Object obj4, boolean z, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = z;
        this.h = obj5;
    }

    public /* synthetic */ kha(String str, String str2, boolean z, HashSet hashSet, c8 c8Var, k0c k0cVar) {
        this.a = (byte) 12;
        this.h = str;
        this.c = str2;
        this.b = z;
        this.d = hashSet;
        this.e = c8Var;
        this.f = k0cVar;
    }
}
