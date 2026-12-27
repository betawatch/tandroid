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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class sna implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ sna(i94 i94Var, qx4 qx4Var, TLObject tLObject, TLRPC.StickerSet stickerSet, TLRPC.Document document, boolean z) {
        this.a = (byte) 8;
        this.c = i94Var;
        this.e = qx4Var;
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
        dv6 dv6Var;
        dv6 dv6Var2;
        SparseIntArray sparseIntArray;
        dv6 dv6Var3;
        boolean z;
        int i;
        dv6 dv6Var4;
        ArrayList arrayList2;
        int i2;
        dv6 dv6Var5;
        long j;
        dv6 dv6Var6;
        sna snaVar = this;
        wp7 wp7Var = (wp7) snaVar.c;
        TLRPC.TL_messages_dialogs tL_messages_dialogs = (TLRPC.TL_messages_dialogs) snaVar.d;
        dv6 dv6Var7 = (dv6) snaVar.e;
        dv6 dv6Var8 = (dv6) snaVar.f;
        LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) snaVar.h;
        ArrayList arrayList3 = wp7Var.y;
        SparseIntArray sparseIntArray2 = wp7Var.X1;
        dv6 dv6Var9 = wp7Var.X;
        dv6 dv6Var10 = wp7Var.Y;
        SparseArray sparseArray = wp7Var.a0;
        z7e z7eVar = wp7Var.o4;
        dv6 dv6Var11 = wp7Var.W;
        Long l = 0L;
        long j2 = 0;
        wp7Var.q4(tL_messages_dialogs.users, true);
        wp7Var.j4(tL_messages_dialogs.chats, true);
        int i3 = 0;
        while (i3 < dv6Var7.m()) {
            Long l2 = l;
            long j3 = dv6Var7.j(i3);
            if (z31.a) {
                longSparseIntArray = longSparseIntArray2;
                lk4.b("processDialogsUpdate " + j3);
            } else {
                longSparseIntArray = longSparseIntArray2;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) dv6Var7.n(i3);
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) dv6Var11.f(j3);
            ArrayList arrayList4 = arrayList3;
            ArrayList arrayList5 = (ArrayList) dv6Var8.f(dialog.id);
            boolean z2 = snaVar.b;
            if (dialog2 == null) {
                if (z31.a) {
                    lk4.b("processDialogsUpdate dialog null");
                }
                dv6Var = dv6Var7;
                sparseIntArray2.put(dialog.folder_id, sparseIntArray2.get(dialog.folder_id, 0) + 1);
                dv6Var11.k(j3, dialog);
                dv6Var9.k(j3, arrayList5);
                if (arrayList5 == null || arrayList5.size() <= 0) {
                    dv6Var2 = dv6Var8;
                    if (z2) {
                        wp7Var.J(dialog, null, j2);
                    }
                    if (z31.a) {
                        lk4.b("processDialogsUpdate new message is null");
                    }
                } else {
                    int i4 = 0;
                    while (i4 < arrayList5.size()) {
                        hh7 hh7Var = (hh7) arrayList5.get(i4);
                        if (hh7Var != null) {
                            dv6Var6 = dv6Var8;
                            if (hh7Var.k.peer_id.channel_id == j2) {
                                sparseArray.put(hh7Var.i1(), hh7Var);
                                wp7Var.R = Math.min(wp7Var.R, hh7Var.k.date);
                                long j4 = hh7Var.k.random_id;
                                if (j4 != j2) {
                                    dv6Var10.k(j4, hh7Var);
                                }
                            }
                        } else {
                            dv6Var6 = dv6Var8;
                        }
                        i4++;
                        dv6Var8 = dv6Var6;
                    }
                    dv6Var2 = dv6Var8;
                    if (z31.a) {
                        lk4.b("processDialogsUpdate new message not null");
                    }
                }
                if (z7eVar.w(j3)) {
                    z7eVar.e(j3);
                }
                sparseIntArray = sparseIntArray2;
                dv6Var4 = dv6Var9;
                i = i3;
            } else {
                dv6Var = dv6Var7;
                dv6Var2 = dv6Var8;
                if (z31.a) {
                    lk4.b("processDialogsUpdate dialog not null");
                }
                dialog2.unread_count = dialog.unread_count;
                int i5 = dialog2.unread_mentions_count;
                int i6 = dialog.unread_mentions_count;
                sparseIntArray = sparseIntArray2;
                if (i5 != i6) {
                    dialog2.unread_mentions_count = i6;
                    dv6 dv6Var12 = dv6Var9;
                    if (wp7Var.s0.contains(Long.valueOf(dialog2.id))) {
                        dv6Var3 = dv6Var12;
                        wp7Var.getNotificationCenter().k(q28.g1, Long.valueOf(dialog2.id), l2, Integer.valueOf(dialog2.unread_mentions_count));
                    } else {
                        dv6Var3 = dv6Var12;
                    }
                } else {
                    dv6Var3 = dv6Var9;
                }
                int i7 = dialog2.unread_reactions_count;
                int i8 = dialog.unread_reactions_count;
                if (i7 != i8) {
                    dialog2.unread_reactions_count = i8;
                    wp7Var.getNotificationCenter().k(q28.h5, Long.valueOf(dialog2.id), l2, Integer.valueOf(dialog2.unread_reactions_count), null);
                }
                int i9 = dialog2.unread_poll_votes_count;
                int i10 = dialog.unread_poll_votes_count;
                if (i9 != i10) {
                    dialog2.unread_poll_votes_count = i10;
                    wp7Var.getNotificationCenter().k(q28.i5, Long.valueOf(dialog2.id), l2, Integer.valueOf(dialog2.unread_poll_votes_count), null);
                }
                dv6 dv6Var13 = dv6Var3;
                ArrayList arrayList6 = (ArrayList) dv6Var13.f(j3);
                for (int i11 = 0; arrayList6 != null && i11 < arrayList6.size(); i11++) {
                    if (arrayList6.get(i11) != null && ((hh7) arrayList6.get(i11)).Z) {
                        z = true;
                        break;
                    }
                }
                z = false;
                if (z31.a) {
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
                    lk4.b(sb.toString());
                    lk4.b("processDialogsUpdate oldMsgDeleted " + z);
                } else {
                    i = i3;
                }
                if (arrayList6 == null || dialog2.top_message > 0) {
                    if (!z && dialog.top_message <= dialog2.top_message) {
                        if ((arrayList6 == null) == (arrayList5 == null) && (arrayList6 == null || arrayList5 == null || arrayList6.size() == arrayList5.size())) {
                            dv6Var4 = dv6Var13;
                            if (z2 && arrayList5 == null) {
                                j = 0;
                                wp7Var.J(dialog, null, 0L);
                                if (!z31.a) {
                                    lk4.b("processDialogsUpdate new messages are null");
                                }
                                i3 = i + 1;
                                snaVar = this;
                                j2 = j;
                                l = l2;
                                longSparseIntArray2 = longSparseIntArray;
                                arrayList3 = arrayList4;
                                dv6Var7 = dv6Var;
                                dv6Var8 = dv6Var2;
                                sparseIntArray2 = sparseIntArray;
                                dv6Var9 = dv6Var4;
                            }
                        }
                    }
                    dv6Var11.k(j3, dialog);
                    dv6Var13.k(j3, arrayList5);
                    int i12 = 0;
                    while (arrayList6 != null && i12 < arrayList6.size()) {
                        hh7 hh7Var2 = (hh7) arrayList6.get(i12);
                        if (hh7Var2 != null) {
                            i2 = i12;
                            dv6Var5 = dv6Var13;
                            if (hh7Var2.k.peer_id.channel_id == 0) {
                                sparseArray.remove(hh7Var2.i1());
                                long j5 = hh7Var2.k.random_id;
                                if (j5 != 0) {
                                    dv6Var10.l(j5);
                                }
                            }
                        } else {
                            i2 = i12;
                            dv6Var5 = dv6Var13;
                        }
                        i12 = i2 + 1;
                        dv6Var13 = dv6Var5;
                    }
                    dv6Var4 = dv6Var13;
                    if (arrayList5 != null) {
                        int i13 = 0;
                        while (i13 < arrayList5.size()) {
                            hh7 hh7Var3 = (hh7) arrayList5.get(i13);
                            int i14 = 0;
                            while (arrayList6 != null && i14 < arrayList6.size()) {
                                hh7 hh7Var4 = (hh7) arrayList6.get(i14);
                                if (hh7Var4 != null) {
                                    arrayList2 = arrayList6;
                                    if (hh7Var4.i1() == hh7Var3.i1()) {
                                        hh7Var3.Z = hh7Var4.Z;
                                        break;
                                    }
                                } else {
                                    arrayList2 = arrayList6;
                                }
                                i14++;
                                arrayList6 = arrayList2;
                            }
                            arrayList2 = arrayList6;
                            if (hh7Var3 != null && hh7Var3.k.peer_id.channel_id == 0) {
                                sparseArray.put(hh7Var3.i1(), hh7Var3);
                                wp7Var.R = Math.min(wp7Var.R, hh7Var3.k.date);
                                long j6 = hh7Var3.k.random_id;
                                if (j6 != 0) {
                                    dv6Var10.k(j6, hh7Var3);
                                }
                            }
                            i13++;
                            arrayList6 = arrayList2;
                        }
                    }
                    if (z7eVar.w(j3)) {
                        z7eVar.e(j3);
                    }
                    if (z2) {
                        j = 0;
                        wp7Var.J(dialog, null, 0L);
                        if (!z31.a) {
                        }
                        i3 = i + 1;
                        snaVar = this;
                        j2 = j;
                        l = l2;
                        longSparseIntArray2 = longSparseIntArray;
                        arrayList3 = arrayList4;
                        dv6Var7 = dv6Var;
                        dv6Var8 = dv6Var2;
                        sparseIntArray2 = sparseIntArray;
                        dv6Var9 = dv6Var4;
                    }
                } else {
                    if (z || wp7.J3(arrayList5) > wp7.J3(arrayList6)) {
                        dv6Var11.k(j3, dialog);
                        dv6Var13.k(j3, arrayList5);
                        for (int i15 = 0; i15 < arrayList6.size(); i15++) {
                            hh7 hh7Var5 = (hh7) arrayList6.get(i15);
                            if (hh7Var5 != null && hh7Var5.k.peer_id.channel_id == 0) {
                                sparseArray.remove(hh7Var5.i1());
                            }
                        }
                        if (arrayList5 != null) {
                            for (int i16 = 0; i16 < arrayList5.size(); i16++) {
                                hh7 hh7Var6 = (hh7) arrayList5.get(i16);
                                int i17 = 0;
                                while (true) {
                                    if (i17 >= arrayList6.size()) {
                                        break;
                                    }
                                    hh7 hh7Var7 = (hh7) arrayList6.get(i17);
                                    if (hh7Var7 != null && hh7Var7.i1() == hh7Var6.i1()) {
                                        hh7Var6.Z = hh7Var7.Z;
                                        break;
                                    }
                                    i17++;
                                }
                                if (hh7Var6 != null && hh7Var6.k.peer_id.channel_id == 0) {
                                    sparseArray.put(hh7Var6.i1(), hh7Var6);
                                    wp7Var.R = Math.min(wp7Var.R, hh7Var6.k.date);
                                    long j7 = hh7Var6.k.random_id;
                                    if (j7 != 0) {
                                        dv6Var10.k(j7, hh7Var6);
                                    }
                                }
                            }
                        }
                        for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                            long j8 = ((hh7) arrayList6.get(i18)).k.random_id;
                            if (j8 != 0) {
                                dv6Var10.l(j8);
                            }
                        }
                        if (z7eVar.w(j3)) {
                            z7eVar.e(j3);
                        }
                    }
                    dv6Var4 = dv6Var13;
                }
            }
            j = 0;
            i3 = i + 1;
            snaVar = this;
            j2 = j;
            l = l2;
            longSparseIntArray2 = longSparseIntArray;
            arrayList3 = arrayList4;
            dv6Var7 = dv6Var;
            dv6Var8 = dv6Var2;
            sparseIntArray2 = sparseIntArray;
            dv6Var9 = dv6Var4;
        }
        LongSparseIntArray longSparseIntArray3 = longSparseIntArray2;
        ArrayList arrayList7 = arrayList3;
        arrayList7.clear();
        int m = dv6Var11.m();
        int i19 = 0;
        while (i19 < m) {
            TLRPC.Dialog dialog3 = (TLRPC.Dialog) dv6Var11.n(i19);
            if (wp7Var.z0.h(dialog3.id) >= 0) {
                arrayList = arrayList7;
            } else {
                arrayList = arrayList7;
                arrayList.add(dialog3);
            }
            i19++;
            arrayList7 = arrayList;
        }
        wp7Var.o5(null);
        wp7Var.getNotificationCenter().k(q28.r, new Object[0]);
        wp7Var.getNotificationsController().J(longSparseIntArray3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x04b7  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x04c3 A[Catch: all -> 0x04c9, TRY_LEAVE, TryCatch #5 {all -> 0x04c9, blocks: (B:211:0x04bb, B:213:0x04c3), top: B:210:0x04bb }] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x04cf  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0515  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0556  */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v29, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r7v30 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        File file;
        boolean z;
        boolean E;
        boolean z2;
        String str;
        ?? r7;
        String str2;
        String str3;
        Bitmap bitmap;
        char c;
        byte b = 4;
        char c2 = '\b';
        byte b2 = 3;
        byte b3 = 5;
        byte b4 = 1;
        int i2 = 0;
        switch (this.a) {
            case 0:
                xoa xoaVar = (xoa) this.c;
                TLObject tLObject = (TLObject) this.d;
                z8d z8dVar = (z8d) this.e;
                qx1 qx1Var = (qx1) this.f;
                String str4 = (String) this.h;
                boolean z3 = this.b;
                if (tLObject == null) {
                    dl.n0(qx1Var, str4, false, z3);
                    return;
                }
                if (tLObject instanceof TLRPC.TL_urlAuthResultRequest) {
                    a68.b(false, xoaVar.currentAccount, z8dVar, (TLRPC.TL_urlAuthResultRequest) tLObject, null, null, null, false, null);
                    return;
                } else if (tLObject instanceof TLRPC.TL_urlAuthResultAccepted) {
                    a68.b(false, xoaVar.currentAccount, z8dVar, (TLRPC.TL_urlAuthResultAccepted) tLObject, null, null, null, false, null);
                    return;
                } else {
                    if (tLObject instanceof TLRPC.TL_urlAuthResultDefault) {
                        dl.n0(qx1Var, str4, false, z3);
                        return;
                    }
                    return;
                }
            case 1:
                ((CameraController) this.c).lambda$recordVideo$13(this.d, (CameraController.ICameraView) this.e, (File) this.f, this.b, (Runnable) this.h);
                return;
            case 2:
                im1 im1Var = (im1) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                Activity activity = (Activity) this.h;
                boolean z4 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error == null) {
                    twoStepVerificationActivity.B0();
                    twoStepVerificationActivity.finishFragment();
                    if (tLObject2 instanceof unc) {
                        f31.u(im1Var.getContext(), ((unc) tLObject2).url);
                        if (z4) {
                            im1Var.I(true);
                        }
                    }
                    im1Var.K();
                    return;
                }
                if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                    if ("SRP_ID_INVALID".equals(tL_error.text)) {
                        ConnectionsManager.getInstance(im1Var.r0).sendRequest(new hrc(), new vl1((Object) im1Var, (Object) twoStepVerificationActivity, z4, (byte) 0), 8);
                        return;
                    }
                    twoStepVerificationActivity.B0();
                    twoStepVerificationActivity.finishFragment();
                    w51.e0(tL_error);
                    return;
                }
                twoStepVerificationActivity.B0();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                alertDialog$Builder.a.V = oo6.M0(2131751220, null);
                LinearLayout linearLayout = new LinearLayout(activity);
                linearLayout.setPadding(an.M(24.0f), an.M(2.0f), an.M(24.0f), 0);
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                TextView textView = new TextView(activity);
                int i3 = fqd.d5;
                hrd.X(textView, i3, null);
                textView.setTextSize(1, 16.0f);
                textView.setGravity((oo6.a0 ? 5 : 3) | 48);
                textView.setText(an.X2(oo6.M0(2131742210, null)));
                linearLayout.addView(textView, hyg.o(-1, -2));
                LinearLayout linearLayout2 = new LinearLayout(activity);
                linearLayout2.setOrientation(0);
                linearLayout.addView(linearLayout2, hyg.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                ImageView imageView = new ImageView(activity);
                imageView.setImageResource(R.drawable.list_circle);
                imageView.setPadding(oo6.a0 ? an.M(11.0f) : 0, an.M(9.0f), oo6.a0 ? 0 : an.M(11.0f), 0);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                hrd.s(imageView, i3, null, mode);
                TextView textView2 = new TextView(activity);
                hrd.X(textView2, i3, null);
                textView2.setTextSize(1, 16.0f);
                textView2.setGravity((oo6.a0 ? 5 : 3) | 48);
                textView2.setText(an.X2(oo6.M0(2131751223, null)));
                if (oo6.a0) {
                    linearLayout2.addView(textView2, hyg.o(-1, -2));
                    linearLayout2.addView(imageView, hyg.r(-2, -2, 5));
                } else {
                    linearLayout2.addView(imageView, hyg.o(-2, -2));
                    linearLayout2.addView(textView2, hyg.o(-1, -2));
                }
                LinearLayout m = jl4.m(activity, 0);
                linearLayout.addView(m, hyg.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                ImageView imageView2 = new ImageView(activity);
                imageView2.setImageResource(R.drawable.list_circle);
                imageView2.setPadding(oo6.a0 ? an.M(11.0f) : 0, an.M(9.0f), oo6.a0 ? 0 : an.M(11.0f), 0);
                hrd.s(imageView2, i3, null, mode);
                TextView textView3 = new TextView(activity);
                hrd.X(textView3, i3, null);
                textView3.setTextSize(1, 16.0f);
                textView3.setGravity((oo6.a0 ? 5 : 3) | 48);
                textView3.setText(an.X2(oo6.M0(2131751222, null)));
                if (oo6.a0) {
                    m.addView(textView3, hyg.o(-1, -2));
                    i = 5;
                    m.addView(imageView2, hyg.r(-2, -2, 5));
                } else {
                    i = 5;
                    m.addView(imageView2, hyg.o(-2, -2));
                    m.addView(textView3, hyg.o(-1, -2));
                }
                if ("PASSWORD_MISSING".equals(tL_error.text)) {
                    alertDialog$Builder.j(oo6.M0(2131751214, null), new ml1(im1Var));
                    alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                } else {
                    TextView textView4 = new TextView(activity);
                    hrd.X(textView4, i3, null);
                    textView4.setTextSize(1, 16.0f);
                    dd9.p(textView4, (oo6.a0 ? i : 3) | 48, null, 2131751221);
                    linearLayout.addView(textView4, hyg.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                    alertDialog$Builder.g(oo6.M0(2131747396, null), null);
                }
                twoStepVerificationActivity.showDialog(alertDialog$Builder.a);
                return;
            case 3:
                ((qx1) this.f).j9((vf2) this.c, this.b, (String) this.h, (TLRPC.User[]) this.d, (CharacterStyle) this.e);
                return;
            case 4:
                qx1 qx1Var2 = (qx1) this.f;
                df dfVar = (df) this.c;
                boolean[] zArr = (boolean[]) this.d;
                boolean z5 = this.b;
                hh7 hh7Var = (hh7) this.e;
                TLRPC.TL_webPage tL_webPage = (TLRPC.TL_webPage) this.h;
                try {
                    dfVar.dismiss();
                } catch (Throwable unused) {
                }
                if (zArr[0]) {
                    return;
                }
                if (z5) {
                    qx1Var2.createArticleViewer(false).L(hh7Var, tL_webPage, null, null);
                    return;
                }
                try {
                    an.v2(hh7Var, qx1Var2.getParentActivity(), qx1Var2.Na, false);
                    return;
                } catch (Exception e) {
                    lk4.g(e, true);
                    qx1Var2.L4(hh7Var);
                    return;
                }
            case 5:
                nd2 nd2Var = (nd2) this.c;
                oyc oycVar = (oyc) this.e;
                TLObject tLObject3 = (TLObject) this.d;
                uec uecVar = (uec) this.f;
                boolean z6 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                od2 od2Var = nd2Var.a;
                pd2 pd2Var = od2Var.l3;
                pd2Var.T.remove(oycVar.username);
                if (tLObject3 instanceof TLRPC.TL_boolTrue) {
                    od2Var.I1(uecVar, !z6, false);
                } else if (tL_error2 == null || !"USERNAMES_ACTIVE_TOO_MUCH".equals(tL_error2.text)) {
                    od2Var.I1(uecVar, z6, true);
                    pd2Var.j0();
                } else {
                    an.h3(new an7((Object) nd2Var, (Object) uecVar, z6, (byte) 14));
                }
                pd2Var.getMessagesController().P5(uecVar.username, pd2Var.b0, uecVar.active);
                return;
            case 6:
                a03 a03Var = (a03) this.c;
                boolean z7 = this.b;
                ArrayList arrayList = (ArrayList) this.d;
                HashMap hashMap = (HashMap) this.e;
                HashMap hashMap2 = (HashMap) this.f;
                ArrayList arrayList2 = (ArrayList) this.h;
                if (z7) {
                    int size = arrayList.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        TLRPC.User b22 = a03Var.getMessagesController().b2(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i4)).user_id));
                        if (b22 != null && !TextUtils.isEmpty(b22.phone)) {
                            String str5 = b22.phone;
                            xz2 xz2Var = (xz2) hashMap.get(str5.substring(Math.max(0, str5.length() - 7)));
                            if (xz2Var == null) {
                                String a = xz2.a(b22.first_name, b22.last_name);
                                ArrayList arrayList3 = (ArrayList) hashMap2.get(a);
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                    hashMap2.put(a, arrayList3);
                                    arrayList2.add(a);
                                }
                                arrayList3.add(b22);
                            } else if (xz2Var.m == null) {
                                xz2Var.m = b22;
                            }
                        }
                    }
                }
                Collator u = a03.u();
                Iterator it = hashMap2.values().iterator();
                while (it.hasNext()) {
                    Collections.sort((ArrayList) it.next(), new fq0(u, b2));
                }
                Collections.sort(arrayList2, new fq0(u, b));
                an.h3(new nz2(a03Var, arrayList2, hashMap, hashMap2));
                return;
            case 7:
                a63 a63Var = (a63) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                y71 y71Var = (y71) this.e;
                boolean z8 = this.b;
                HashSet hashSet = (HashSet) this.f;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.h;
                if (!(tLObject4 instanceof TLRPC.Updates)) {
                    if (!(tLObject4 instanceof TL_phone.groupCall)) {
                        if (tL_error3 != null) {
                            g09.v(a63Var.H, a63Var.K0, tL_error3, false);
                            return;
                        }
                        return;
                    }
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject4;
                    wp7.w1(a63Var.a).q4(groupcall.users, false);
                    wp7.w1(a63Var.a).j4(groupcall.chats, false);
                    if (LaunchActivity.N1 == null) {
                        a63Var.W1 = false;
                        y71Var.setLoading(false);
                        return;
                    }
                    TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                    TLRPC.GroupCall groupCall = groupcall.call;
                    tL_inputGroupCall.id = groupCall.id;
                    tL_inputGroupCall.access_hash = groupCall.access_hash;
                    a63Var.dismiss();
                    wpe.g(LaunchActivity.N1, a63Var.a, tL_inputGroupCall, z8, groupcall.call, hashSet);
                    return;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject4;
                wp7.w1(a63Var.a).q4(updates.users, false);
                wp7.w1(a63Var.a).j4(updates.chats, false);
                ArrayList z0 = wp7.z0(updates, xac.class);
                int size2 = z0.size();
                int i5 = 0;
                TLRPC.GroupCall groupCall2 = null;
                while (i5 < size2) {
                    Object obj = z0.get(i5);
                    i5++;
                    groupCall2 = ((xac) obj).call;
                }
                Utilities.d.b(new rz2((Object) a63Var, (Object) updates, (byte) 10));
                if (groupCall2 == null || LaunchActivity.N1 == null) {
                    a63Var.W1 = false;
                    y71Var.setLoading(false);
                    return;
                }
                TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
                tL_inputGroupCall2.id = groupCall2.id;
                tL_inputGroupCall2.access_hash = groupCall2.access_hash;
                a63Var.dismiss();
                wpe.g(LaunchActivity.N1, a63Var.a, tL_inputGroupCall2, z8, groupCall2, hashSet);
                return;
            case 8:
                ((i94) this.c).H((qx4) this.e, (TLObject) this.d, (TLRPC.StickerSet) this.f, (TLRPC.Document) this.h, this.b, true);
                return;
            case 9:
                qj4 qj4Var = (qj4) this.c;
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
                    if (qj4Var.b1) {
                        try {
                            GZIPInputStream gZIPInputStream = new GZIPInputStream(new FileInputStream(file5));
                            gk4.q(gZIPInputStream, qj4Var.L0);
                            gZIPInputStream.close();
                            file5.delete();
                            file = qj4Var.L0;
                            z = false;
                            try {
                                qj4Var.b1 = false;
                            } catch (ZipException unused2) {
                                file5 = file;
                                qj4Var.b1 = z;
                                if (qj4Var.b1) {
                                }
                            } catch (Throwable th) {
                                th = th;
                                Typeface typeface = an.a;
                                lk4.g(th, !((th instanceof FileNotFoundException) || (th instanceof EOFException)));
                                if (z31.a) {
                                    lk4.d("unable to ungzip temp = " + file5 + " to final = " + qj4Var.M0);
                                }
                                file5 = file;
                                if (qj4Var.b1) {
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
                    if (qj4Var.b1) {
                        Utilities.d.b(new gj4(qj4Var, b3));
                        return;
                    }
                    if (qj4Var.q0 instanceof TLRPC.TL_theme) {
                        try {
                            E = an.E(file5, qj4Var.M0);
                        } catch (Exception e2) {
                            lk4.g(e2, true);
                            z2 = false;
                            if (!z2) {
                            }
                            if (z2) {
                            }
                            Utilities.d.b(new lj4(qj4Var, z9, b4));
                            return;
                        }
                    } else {
                        try {
                            if (qj4Var.d1 != null) {
                                synchronized (qj4.n1) {
                                    try {
                                        qj4Var.M0 = new File(qj4Var.U0, qj4Var.t);
                                        int i6 = 1;
                                        while (qj4Var.M0.exists()) {
                                            int lastIndexOf = qj4Var.t.lastIndexOf(46);
                                            qj4Var.M0 = new File(qj4Var.U0, lastIndexOf > 0 ? qj4Var.t.substring(0, lastIndexOf) + " (" + i6 + ")" + qj4Var.t.substring(lastIndexOf) : qj4Var.t + " (" + i6 + ")");
                                            i6++;
                                        }
                                    } finally {
                                    }
                                }
                            }
                            E = file5.renameTo(qj4Var.M0);
                        } catch (Exception e3) {
                            lk4.g(e3, true);
                            z2 = false;
                            if (!z2) {
                                try {
                                    z2 = an.E(file5, qj4Var.M0);
                                    if (z2) {
                                    }
                                } catch (Throwable th3) {
                                    lk4.g(th3, true);
                                }
                            }
                            if (z2) {
                            }
                            Utilities.d.b(new lj4(qj4Var, z9, b4));
                            return;
                        }
                    }
                    z2 = E;
                    if (!z2 && qj4Var.n0 == 3) {
                        z2 = an.E(file5, qj4Var.M0);
                        if (z2) {
                            qj4Var.M0.delete();
                        }
                    }
                    if (z2) {
                        qj4Var.P0 = true;
                        if (qj4Var.d1 != null && qj4Var.M0.exists()) {
                            ek4 ek4Var = qj4Var.h0;
                            xz xzVar = qj4Var.d1;
                            File file6 = qj4Var.M0;
                            tk4 tk4Var = ek4Var.e.d;
                            long j = xzVar.b;
                            int i7 = xzVar.c;
                            byte b5 = xzVar.d;
                            String file7 = file6 != null ? file6.toString() : null;
                            tk4Var.getClass();
                            tk4Var.i(new qk4(tk4Var, j, i7, b5, file7, 0));
                        }
                    } else {
                        if (z31.a) {
                            lk4.d("unable to rename temp = " + file5 + " to final = " + qj4Var.M0 + " retry = " + qj4Var.n0);
                        }
                        int i8 = qj4Var.n0 + 1;
                        qj4Var.n0 = i8;
                        if (i8 < 3) {
                            qj4Var.Z = (byte) 1;
                            Utilities.d.c(new lj4(qj4Var, z9, (byte) 0), 200L);
                            return;
                        } else {
                            qj4Var.M0 = file5;
                            qj4Var.P0 = false;
                        }
                    }
                }
                Utilities.d.b(new lj4(qj4Var, z9, b4));
                return;
            case 10:
                tc7 tc7Var = (tc7) this.c;
                Pair pair = (Pair) this.d;
                tc7Var.b.i.x(((Integer) pair.first).intValue(), (jc7) pair.second, (in6) this.e, (b67) this.f, (IOException) this.h, this.b);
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
                bqd bqdVar = (bqd) this.f;
                if (!TextUtils.equals(str6, str7) && (!z10 || !hashSet2.contains(str6))) {
                    b4 = 0;
                }
                c8Var.setRightIcon(b4 != 0 ? R.drawable.news_menu_check : 0);
                if (b4 != 0 && c8Var.getRightIcon() != null) {
                    c8Var.getRightIcon().setColorFilter(new PorterDuffColorFilter(fqd.u0(fqd.A6, bqdVar), PorterDuff.Mode.SRC_IN));
                }
                c8Var.setPadding(an.M(16.0f), 0, an.M(15.0f), 0);
                return;
            case 13:
                y08 y08Var = (y08) this.c;
                nj6 nj6Var = (nj6) this.d;
                boolean z11 = this.b;
                String str8 = (String) this.h;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                if (y08Var.a.getParentActivity() != null) {
                    w66 L = w66.L(y08Var.a, nj6Var);
                    jba e4 = y08Var.e(L);
                    if (z11 && y08Var.a().r4.C0.f) {
                        str = null;
                        r7 = 0;
                        L.b(R.drawable.ic_gram, oo6.M0(2131742439, null), new u08(y08Var, str8, b), false);
                    } else {
                        str = null;
                        r7 = 0;
                    }
                    L.b(R.drawable.msg_copy, oo6.M0(2131742595, str), new v08(y08Var, e4, str8, r7), r7);
                    if (z11) {
                        L.b(R.drawable.msg_search, oo6.M0(2131742309, str), new u08(y08Var, str8, b3), r7);
                        L.k();
                        if (userArr[r7] != null) {
                            L.j(y08Var.a.getCurrentAccount(), userArr[r7].id, new qq7(y08Var, userArr, (byte) 26));
                        } else {
                            L.p(13, -1, oo6.M0(2131742642, null));
                        }
                    }
                    y08Var.h(e4, L, nj6Var, characterStyle, null);
                    return;
                }
                return;
            case 14:
                byte b6 = 16;
                hdb hdbVar = (hdb) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                ng5 ng5Var = (ng5) this.f;
                TwoStepVerificationActivity twoStepVerificationActivity2 = (TwoStepVerificationActivity) this.h;
                boolean z12 = this.b;
                TLObject tLObject5 = (TLObject) this.d;
                long j2 = hdbVar.R1;
                if (hdbVar.getContext() != null) {
                    if (tL_error4 != null && ng5Var != null && tL_error4.text.startsWith("TMP_PASSWORD")) {
                        ng5Var.a(Boolean.TRUE);
                        return;
                    }
                    if (ng5Var != null) {
                        ng5Var.a(Boolean.FALSE);
                    }
                    if (tL_error4 != null) {
                        hdbVar.P1(tL_error4, twoStepVerificationActivity2, z12);
                        return;
                    }
                    if (twoStepVerificationActivity2 != null) {
                        twoStepVerificationActivity2.B0();
                        twoStepVerificationActivity2.finishFragment();
                    }
                    if (tLObject5 instanceof pnc) {
                        f31.w(hdbVar.getContext(), ((pnc) tLObject5).url, false);
                        return;
                    }
                    if (!(tLObject5 instanceof TLRPC.TL_boolTrue)) {
                        if (tLObject5 instanceof TLRPC.TL_boolFalse) {
                            w51.c0("NULL_ERROR");
                            return;
                        }
                        return;
                    }
                    TL_stars.TL_starGiftUnique A1 = hdbVar.A1();
                    c F = c.F(hdbVar.a);
                    if (A1 != null) {
                        str2 = A1.gift_address;
                        str3 = A1.slug;
                    } else {
                        str2 = null;
                        str3 = null;
                    }
                    nd5 nd5Var = F.C;
                    an.r(nd5Var);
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
                        an.i3(nd5Var, jArr[i9]);
                    }
                    long e5 = aee.h(hdbVar.a).e();
                    tfb.v(hdbVar.a, false).M(e5);
                    if (j2 != 0 && j2 != e5) {
                        tfb.v(hdbVar.a, false).M(j2);
                    }
                    if (A1 != null && !TextUtils.isEmpty(A1.slug)) {
                        w88.z(hdbVar.a, A1.slug, true, null);
                        an.h3(new hxa((Object) new xab((byte) 0), (Object) A1.getDocument(), (Object) oo6.M0(2131749979, null), b6));
                    }
                    hdbVar.dismiss();
                    return;
                }
                return;
            default:
                fye fyeVar = (fye) this.c;
                int[] iArr = (int[]) this.d;
                int[] iArr2 = (int[]) this.e;
                int[] iArr3 = (int[]) this.f;
                int[] iArr4 = (int[]) this.h;
                boolean z13 = this.b;
                jv3 jv3Var = g0f.a;
                int i10 = 0;
                while (true) {
                    int i11 = q28.J4;
                    if (i10 >= 288) {
                        int i12 = 0;
                        while (i12 < 288) {
                            for (int i13 = i2; i13 < 288; i13++) {
                                iArr4[i13] = iArr3[(i13 * q28.K4) + i12];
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
                                iArr3[(i14 * q28.K4) + i12] = g0f.b[i15];
                                i14++;
                                i11 = q28.J4;
                                i2 = 0;
                            }
                            i12++;
                            i11 = q28.J4;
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
                                    int i22 = ((255 - i21) * max2) / q28.d4;
                                    int i23 = i21 + i22;
                                    int i24 = ((i20 >> 16) & q28.d4) * i21;
                                    int i25 = i22 * q28.d4;
                                    c = c2;
                                    i20 = ((((i20 & q28.d4) * i21) + i25) / i23) | (i23 << 24) | (((i24 + i25) / i23) << 16) | ((((((i20 >> 8) & q28.d4) * i21) + i25) / i23) << 8);
                                    iArr2[i19] = i20;
                                    i19++;
                                    c2 = c;
                                }
                            }
                            c = c2;
                            iArr2[i19] = i20;
                            i19++;
                            c2 = c;
                        }
                        if (z13) {
                            int i26 = 0;
                            for (int i27 = 0; i27 < 82944; i27 += 7) {
                                if ((iArr2[i27] >>> 24) > 0) {
                                    i26++;
                                }
                            }
                            if (i26 > 592) {
                                Bitmap createBitmap = Bitmap.createBitmap(iArr2, q28.K4, q28.K4, Bitmap.Config.ARGB_8888);
                                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 128, 128, true);
                                Bitmap extractAlpha = createScaledBitmap.extractAlpha();
                                bitmap = Bitmap.createBitmap(q28.F2, q28.F2, Bitmap.Config.ALPHA_8);
                                Paint paint = new Paint(1);
                                paint.setMaskFilter(new BlurMaskFilter(5.0f, BlurMaskFilter.Blur.NORMAL));
                                new Canvas(bitmap).drawBitmap(extractAlpha, 24.0f, 24.0f, paint);
                                createBitmap.recycle();
                                createScaledBitmap.recycle();
                                extractAlpha.recycle();
                                an.h3(new nke(fyeVar, iArr2, bitmap, (byte) 18));
                                return;
                            }
                        }
                        bitmap = null;
                        an.h3(new nke(fyeVar, iArr2, bitmap, (byte) 18));
                        return;
                    }
                    int i28 = i10 * q28.K4;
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

    public /* synthetic */ sna(qx1 qx1Var, df dfVar, boolean[] zArr, boolean z, hh7 hh7Var, TLRPC.TL_webPage tL_webPage) {
        this.a = (byte) 4;
        this.f = qx1Var;
        this.c = dfVar;
        this.d = zArr;
        this.b = z;
        this.e = hh7Var;
        this.h = tL_webPage;
    }

    public /* synthetic */ sna(qx1 qx1Var, vf2 vf2Var, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        this.a = (byte) 3;
        this.f = qx1Var;
        this.c = vf2Var;
        this.b = z;
        this.h = str;
        this.d = userArr;
        this.e = characterStyle;
    }

    public /* synthetic */ sna(nd2 nd2Var, oyc oycVar, TLObject tLObject, uec uecVar, boolean z, TLRPC.TL_error tL_error) {
        this.a = (byte) 5;
        this.c = nd2Var;
        this.e = oycVar;
        this.d = tLObject;
        this.f = uecVar;
        this.b = z;
        this.h = tL_error;
    }

    public /* synthetic */ sna(a03 a03Var, boolean z, ArrayList arrayList, HashMap hashMap, HashMap hashMap2, ArrayList arrayList2) {
        this.a = (byte) 6;
        this.c = a03Var;
        this.b = z;
        this.d = arrayList;
        this.e = hashMap;
        this.f = hashMap2;
        this.h = arrayList2;
    }

    public /* synthetic */ sna(a63 a63Var, TLObject tLObject, y71 y71Var, boolean z, HashSet hashSet, TLRPC.TL_error tL_error) {
        this.a = (byte) 7;
        this.c = a63Var;
        this.d = tLObject;
        this.e = y71Var;
        this.b = z;
        this.f = hashSet;
        this.h = tL_error;
    }

    public /* synthetic */ sna(byte b, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, boolean z) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = z;
        this.h = obj5;
    }

    public /* synthetic */ sna(y08 y08Var, nj6 nj6Var, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        this.a = (byte) 13;
        this.c = y08Var;
        this.d = nj6Var;
        this.b = z;
        this.h = str;
        this.e = userArr;
        this.f = characterStyle;
    }

    public /* synthetic */ sna(KeyEvent.Callback callback, TLRPC.TL_error tL_error, Object obj, Object obj2, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.c = callback;
        this.e = tL_error;
        this.f = obj;
        this.h = obj2;
        this.b = z;
        this.d = tLObject;
    }

    public /* synthetic */ sna(Object obj, Object obj2, Object obj3, Object obj4, Serializable serializable, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = serializable;
        this.b = z;
    }

    public /* synthetic */ sna(String str, String str2, boolean z, HashSet hashSet, c8 c8Var, bqd bqdVar) {
        this.a = (byte) 12;
        this.h = str;
        this.c = str2;
        this.b = z;
        this.d = hashSet;
        this.e = c8Var;
        this.f = bqdVar;
    }
}
