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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class pea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ pea(y44 y44Var, hs4 hs4Var, TLObject tLObject, TLRPC.StickerSet stickerSet, TLRPC.Document document, boolean z) {
        this.a = (byte) 8;
        this.c = y44Var;
        this.e = hs4Var;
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
        vn6 vn6Var;
        vn6 vn6Var2;
        SparseIntArray sparseIntArray;
        vn6 vn6Var3;
        boolean z;
        int i;
        vn6 vn6Var4;
        ArrayList arrayList2;
        int i2;
        vn6 vn6Var5;
        long j;
        vn6 vn6Var6;
        pea peaVar = this;
        li7 li7Var = (li7) peaVar.c;
        TLRPC.TL_messages_dialogs tL_messages_dialogs = (TLRPC.TL_messages_dialogs) peaVar.d;
        vn6 vn6Var7 = (vn6) peaVar.e;
        vn6 vn6Var8 = (vn6) peaVar.f;
        LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) peaVar.h;
        ArrayList arrayList3 = li7Var.y;
        SparseIntArray sparseIntArray2 = li7Var.U1;
        vn6 vn6Var9 = li7Var.U;
        vn6 vn6Var10 = li7Var.V;
        SparseArray sparseArray = li7Var.X;
        hdc hdcVar = li7Var.l4;
        vn6 vn6Var11 = li7Var.T;
        Long l = 0L;
        long j2 = 0;
        li7Var.k4(tL_messages_dialogs.users, true);
        li7Var.d4(tL_messages_dialogs.chats, true);
        int i3 = 0;
        while (i3 < vn6Var7.m()) {
            Long l2 = l;
            long j3 = vn6Var7.j(i3);
            if (o21.a) {
                longSparseIntArray = longSparseIntArray2;
                lf4.b("processDialogsUpdate " + j3);
            } else {
                longSparseIntArray = longSparseIntArray2;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) vn6Var7.n(i3);
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) vn6Var11.f(j3);
            ArrayList arrayList4 = arrayList3;
            ArrayList arrayList5 = (ArrayList) vn6Var8.f(dialog.id);
            boolean z2 = peaVar.b;
            if (dialog2 == null) {
                if (o21.a) {
                    lf4.b("processDialogsUpdate dialog null");
                }
                vn6Var = vn6Var7;
                sparseIntArray2.put(dialog.folder_id, sparseIntArray2.get(dialog.folder_id, 0) + 1);
                vn6Var11.k(j3, dialog);
                vn6Var9.k(j3, arrayList5);
                if (arrayList5 == null || arrayList5.size() <= 0) {
                    vn6Var2 = vn6Var8;
                    if (z2) {
                        li7Var.J(dialog, null, j2);
                    }
                    if (o21.a) {
                        lf4.b("processDialogsUpdate new message is null");
                    }
                } else {
                    int i4 = 0;
                    while (i4 < arrayList5.size()) {
                        ca7 ca7Var = (ca7) arrayList5.get(i4);
                        if (ca7Var != null) {
                            vn6Var6 = vn6Var8;
                            if (ca7Var.k.peer_id.channel_id == j2) {
                                sparseArray.put(ca7Var.f1(), ca7Var);
                                li7Var.O = Math.min(li7Var.O, ca7Var.k.date);
                                long j4 = ca7Var.k.random_id;
                                if (j4 != j2) {
                                    vn6Var10.k(j4, ca7Var);
                                }
                            }
                        } else {
                            vn6Var6 = vn6Var8;
                        }
                        i4++;
                        vn6Var8 = vn6Var6;
                    }
                    vn6Var2 = vn6Var8;
                    if (o21.a) {
                        lf4.b("processDialogsUpdate new message not null");
                    }
                }
                if (hdcVar.v(j3)) {
                    hdcVar.e(j3);
                }
                sparseIntArray = sparseIntArray2;
                vn6Var4 = vn6Var9;
                i = i3;
            } else {
                vn6Var = vn6Var7;
                vn6Var2 = vn6Var8;
                if (o21.a) {
                    lf4.b("processDialogsUpdate dialog not null");
                }
                dialog2.unread_count = dialog.unread_count;
                int i5 = dialog2.unread_mentions_count;
                int i6 = dialog.unread_mentions_count;
                sparseIntArray = sparseIntArray2;
                if (i5 != i6) {
                    dialog2.unread_mentions_count = i6;
                    vn6 vn6Var12 = vn6Var9;
                    if (li7Var.p0.contains(Long.valueOf(dialog2.id))) {
                        vn6Var3 = vn6Var12;
                        li7Var.getNotificationCenter().k(ru7.g1, Long.valueOf(dialog2.id), l2, Integer.valueOf(dialog2.unread_mentions_count));
                    } else {
                        vn6Var3 = vn6Var12;
                    }
                } else {
                    vn6Var3 = vn6Var9;
                }
                int i7 = dialog2.unread_reactions_count;
                int i8 = dialog.unread_reactions_count;
                if (i7 != i8) {
                    dialog2.unread_reactions_count = i8;
                    li7Var.getNotificationCenter().k(ru7.d5, Long.valueOf(dialog2.id), l2, Integer.valueOf(dialog2.unread_reactions_count), null);
                }
                int i9 = dialog2.unread_poll_votes_count;
                int i10 = dialog.unread_poll_votes_count;
                if (i9 != i10) {
                    dialog2.unread_poll_votes_count = i10;
                    li7Var.getNotificationCenter().k(ru7.e5, Long.valueOf(dialog2.id), l2, Integer.valueOf(dialog2.unread_poll_votes_count), null);
                }
                vn6 vn6Var13 = vn6Var3;
                ArrayList arrayList6 = (ArrayList) vn6Var13.f(j3);
                for (int i11 = 0; arrayList6 != null && i11 < arrayList6.size(); i11++) {
                    if (arrayList6.get(i11) != null && ((ca7) arrayList6.get(i11)).Z) {
                        z = true;
                        break;
                    }
                }
                z = false;
                if (o21.a) {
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
                    lf4.b(sb.toString());
                    lf4.b("processDialogsUpdate oldMsgDeleted " + z);
                } else {
                    i = i3;
                }
                if (arrayList6 == null || dialog2.top_message > 0) {
                    if (!z && dialog.top_message <= dialog2.top_message) {
                        if ((arrayList6 == null) == (arrayList5 == null) && (arrayList6 == null || arrayList5 == null || arrayList6.size() == arrayList5.size())) {
                            vn6Var4 = vn6Var13;
                            if (z2 && arrayList5 == null) {
                                j = 0;
                                li7Var.J(dialog, null, 0L);
                                if (!o21.a) {
                                    lf4.b("processDialogsUpdate new messages are null");
                                }
                                i3 = i + 1;
                                peaVar = this;
                                j2 = j;
                                l = l2;
                                longSparseIntArray2 = longSparseIntArray;
                                arrayList3 = arrayList4;
                                vn6Var7 = vn6Var;
                                vn6Var8 = vn6Var2;
                                sparseIntArray2 = sparseIntArray;
                                vn6Var9 = vn6Var4;
                            }
                        }
                    }
                    vn6Var11.k(j3, dialog);
                    vn6Var13.k(j3, arrayList5);
                    int i12 = 0;
                    while (arrayList6 != null && i12 < arrayList6.size()) {
                        ca7 ca7Var2 = (ca7) arrayList6.get(i12);
                        if (ca7Var2 != null) {
                            i2 = i12;
                            vn6Var5 = vn6Var13;
                            if (ca7Var2.k.peer_id.channel_id == 0) {
                                sparseArray.remove(ca7Var2.f1());
                                long j5 = ca7Var2.k.random_id;
                                if (j5 != 0) {
                                    vn6Var10.l(j5);
                                }
                            }
                        } else {
                            i2 = i12;
                            vn6Var5 = vn6Var13;
                        }
                        i12 = i2 + 1;
                        vn6Var13 = vn6Var5;
                    }
                    vn6Var4 = vn6Var13;
                    if (arrayList5 != null) {
                        int i13 = 0;
                        while (i13 < arrayList5.size()) {
                            ca7 ca7Var3 = (ca7) arrayList5.get(i13);
                            int i14 = 0;
                            while (arrayList6 != null && i14 < arrayList6.size()) {
                                ca7 ca7Var4 = (ca7) arrayList6.get(i14);
                                if (ca7Var4 != null) {
                                    arrayList2 = arrayList6;
                                    if (ca7Var4.f1() == ca7Var3.f1()) {
                                        ca7Var3.Z = ca7Var4.Z;
                                        break;
                                    }
                                } else {
                                    arrayList2 = arrayList6;
                                }
                                i14++;
                                arrayList6 = arrayList2;
                            }
                            arrayList2 = arrayList6;
                            if (ca7Var3 != null && ca7Var3.k.peer_id.channel_id == 0) {
                                sparseArray.put(ca7Var3.f1(), ca7Var3);
                                li7Var.O = Math.min(li7Var.O, ca7Var3.k.date);
                                long j6 = ca7Var3.k.random_id;
                                if (j6 != 0) {
                                    vn6Var10.k(j6, ca7Var3);
                                }
                            }
                            i13++;
                            arrayList6 = arrayList2;
                        }
                    }
                    if (hdcVar.v(j3)) {
                        hdcVar.e(j3);
                    }
                    if (z2) {
                        j = 0;
                        li7Var.J(dialog, null, 0L);
                        if (!o21.a) {
                        }
                        i3 = i + 1;
                        peaVar = this;
                        j2 = j;
                        l = l2;
                        longSparseIntArray2 = longSparseIntArray;
                        arrayList3 = arrayList4;
                        vn6Var7 = vn6Var;
                        vn6Var8 = vn6Var2;
                        sparseIntArray2 = sparseIntArray;
                        vn6Var9 = vn6Var4;
                    }
                } else {
                    if (z || li7.E3(arrayList5) > li7.E3(arrayList6)) {
                        vn6Var11.k(j3, dialog);
                        vn6Var13.k(j3, arrayList5);
                        for (int i15 = 0; i15 < arrayList6.size(); i15++) {
                            ca7 ca7Var5 = (ca7) arrayList6.get(i15);
                            if (ca7Var5 != null && ca7Var5.k.peer_id.channel_id == 0) {
                                sparseArray.remove(ca7Var5.f1());
                            }
                        }
                        if (arrayList5 != null) {
                            for (int i16 = 0; i16 < arrayList5.size(); i16++) {
                                ca7 ca7Var6 = (ca7) arrayList5.get(i16);
                                int i17 = 0;
                                while (true) {
                                    if (i17 >= arrayList6.size()) {
                                        break;
                                    }
                                    ca7 ca7Var7 = (ca7) arrayList6.get(i17);
                                    if (ca7Var7 != null && ca7Var7.f1() == ca7Var6.f1()) {
                                        ca7Var6.Z = ca7Var7.Z;
                                        break;
                                    }
                                    i17++;
                                }
                                if (ca7Var6 != null && ca7Var6.k.peer_id.channel_id == 0) {
                                    sparseArray.put(ca7Var6.f1(), ca7Var6);
                                    li7Var.O = Math.min(li7Var.O, ca7Var6.k.date);
                                    long j7 = ca7Var6.k.random_id;
                                    if (j7 != 0) {
                                        vn6Var10.k(j7, ca7Var6);
                                    }
                                }
                            }
                        }
                        for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                            long j8 = ((ca7) arrayList6.get(i18)).k.random_id;
                            if (j8 != 0) {
                                vn6Var10.l(j8);
                            }
                        }
                        if (hdcVar.v(j3)) {
                            hdcVar.e(j3);
                        }
                    }
                    vn6Var4 = vn6Var13;
                }
            }
            j = 0;
            i3 = i + 1;
            peaVar = this;
            j2 = j;
            l = l2;
            longSparseIntArray2 = longSparseIntArray;
            arrayList3 = arrayList4;
            vn6Var7 = vn6Var;
            vn6Var8 = vn6Var2;
            sparseIntArray2 = sparseIntArray;
            vn6Var9 = vn6Var4;
        }
        LongSparseIntArray longSparseIntArray3 = longSparseIntArray2;
        ArrayList arrayList7 = arrayList3;
        arrayList7.clear();
        int m = vn6Var11.m();
        int i19 = 0;
        while (i19 < m) {
            TLRPC.Dialog dialog3 = (TLRPC.Dialog) vn6Var11.n(i19);
            if (li7Var.w0.h(dialog3.id) >= 0) {
                arrayList = arrayList7;
            } else {
                arrayList = arrayList7;
                arrayList.add(dialog3);
            }
            i19++;
            arrayList7 = arrayList;
        }
        li7Var.i5(null);
        li7Var.getNotificationCenter().k(ru7.r, new Object[0]);
        li7Var.getNotificationsController().J(longSparseIntArray3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x04c1  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x04cd A[Catch: all -> 0x04d3, TRY_LEAVE, TryCatch #3 {all -> 0x04d3, blocks: (B:191:0x04c5, B:193:0x04cd), top: B:190:0x04c5 }] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x051f  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0560  */
    /* JADX WARN: Type inference failed for: r15v29 */
    /* JADX WARN: Type inference failed for: r15v30, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r15v32 */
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
        char c;
        byte b = 13;
        char c2 = '\b';
        byte b2 = 5;
        byte b3 = 4;
        byte b4 = 3;
        boolean z3 = true;
        z3 = true;
        int i2 = 0;
        switch (this.a) {
            case 0:
                ifa ifaVar = (ifa) this.c;
                TLObject tLObject = (TLObject) this.d;
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) this.e;
                hw1 hw1Var = (hw1) this.f;
                String str4 = (String) this.h;
                boolean z4 = this.b;
                if (tLObject == null) {
                    ck.n0(hw1Var, str4, false, z4);
                    return;
                }
                if (tLObject instanceof TLRPC.TL_urlAuthResultRequest) {
                    ay7.b(false, ifaVar.currentAccount, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultRequest) tLObject, null, null, null, false, null);
                    return;
                } else if (tLObject instanceof TLRPC.TL_urlAuthResultAccepted) {
                    ay7.b(false, ifaVar.currentAccount, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultAccepted) tLObject, null, null, null, false, null);
                    return;
                } else {
                    if (tLObject instanceof TLRPC.TL_urlAuthResultDefault) {
                        ck.n0(hw1Var, str4, false, z4);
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
                boolean z5 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error == null) {
                    twoStepVerificationActivity.u0();
                    twoStepVerificationActivity.finishFragment();
                    if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueWithdrawalUrl) {
                        v11.u(sk1Var.getContext(), ((TLRPC.TL_payments_starsRevenueWithdrawalUrl) tLObject2).url);
                        if (z5) {
                            sk1Var.I(true);
                        }
                    }
                    sk1Var.K();
                    return;
                }
                if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                    if ("SRP_ID_INVALID".equals(tL_error.text)) {
                        ConnectionsManager.getInstance(sk1Var.o0).sendRequest(new TL_account.getPassword(), new fk1((Object) sk1Var, (Object) twoStepVerificationActivity, z5, (byte) 0), 8);
                        return;
                    }
                    twoStepVerificationActivity.u0();
                    twoStepVerificationActivity.finishFragment();
                    m41.e0(tL_error);
                    return;
                }
                twoStepVerificationActivity.u0();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                alertDialog$Builder.a.S = jh6.M0(2131751256, null);
                LinearLayout linearLayout = new LinearLayout(activity);
                linearLayout.setPadding(am.M(24.0f), am.M(2.0f), am.M(24.0f), 0);
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                TextView textView = new TextView(activity);
                int i3 = jwb.j5;
                hxb.X(textView, i3, null);
                textView.setTextSize(1, 16.0f);
                textView.setGravity((jh6.a0 ? 5 : 3) | 48);
                textView.setText(am.V2(jh6.M0(2131742341, null)));
                linearLayout.addView(textView, b1f.o(-1, -2));
                LinearLayout linearLayout2 = new LinearLayout(activity);
                linearLayout2.setOrientation(0);
                linearLayout.addView(linearLayout2, b1f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                ImageView imageView = new ImageView(activity);
                imageView.setImageResource(R.drawable.list_circle);
                imageView.setPadding(jh6.a0 ? am.M(11.0f) : 0, am.M(9.0f), jh6.a0 ? 0 : am.M(11.0f), 0);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                hxb.s(imageView, i3, null, mode);
                TextView textView2 = new TextView(activity);
                hxb.X(textView2, i3, null);
                textView2.setTextSize(1, 16.0f);
                textView2.setGravity((jh6.a0 ? 5 : 3) | 48);
                textView2.setText(am.V2(jh6.M0(2131751259, null)));
                if (jh6.a0) {
                    linearLayout2.addView(textView2, b1f.o(-1, -2));
                    linearLayout2.addView(imageView, b1f.r(-2, -2, 5));
                } else {
                    linearLayout2.addView(imageView, b1f.o(-2, -2));
                    linearLayout2.addView(textView2, b1f.o(-1, -2));
                }
                LinearLayout l = ku2.l(activity, 0);
                linearLayout.addView(l, b1f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                ImageView imageView2 = new ImageView(activity);
                imageView2.setImageResource(R.drawable.list_circle);
                imageView2.setPadding(jh6.a0 ? am.M(11.0f) : 0, am.M(9.0f), jh6.a0 ? 0 : am.M(11.0f), 0);
                hxb.s(imageView2, i3, null, mode);
                TextView textView3 = new TextView(activity);
                hxb.X(textView3, i3, null);
                textView3.setTextSize(1, 16.0f);
                textView3.setGravity((jh6.a0 ? 5 : 3) | 48);
                textView3.setText(am.V2(jh6.M0(2131751258, null)));
                if (jh6.a0) {
                    l.addView(textView3, b1f.o(-1, -2));
                    i = 5;
                    l.addView(imageView2, b1f.r(-2, -2, 5));
                } else {
                    i = 5;
                    l.addView(imageView2, b1f.o(-2, -2));
                    l.addView(textView3, b1f.o(-1, -2));
                }
                if ("PASSWORD_MISSING".equals(tL_error.text)) {
                    alertDialog$Builder.j(jh6.M0(2131751250, null), new vj1(sk1Var));
                    alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                } else {
                    TextView textView4 = new TextView(activity);
                    hxb.X(textView4, i3, null);
                    textView4.setTextSize(1, 16.0f);
                    gp9.q(textView4, (jh6.a0 ? i : 3) | 48, null, 2131751257);
                    linearLayout.addView(textView4, b1f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                    alertDialog$Builder.g(jh6.M0(2131747489, null), null);
                }
                twoStepVerificationActivity.showDialog(alertDialog$Builder.a);
                return;
            case 3:
                ((hw1) this.f).Z8((td2) this.c, this.b, (String) this.h, (TLRPC.User[]) this.d, (CharacterStyle) this.e);
                return;
            case 4:
                hw1 hw1Var2 = (hw1) this.f;
                ce ceVar = (ce) this.c;
                boolean[] zArr = (boolean[]) this.d;
                boolean z6 = this.b;
                ca7 ca7Var = (ca7) this.e;
                TLRPC.TL_webPage tL_webPage = (TLRPC.TL_webPage) this.h;
                try {
                    ceVar.dismiss();
                } catch (Throwable unused) {
                }
                if (zArr[0]) {
                    return;
                }
                if (z6) {
                    hw1Var2.createArticleViewer(false).L(ca7Var, tL_webPage, null, null);
                    return;
                }
                try {
                    am.u2(ca7Var, hw1Var2.getParentActivity(), hw1Var2.Ha, false);
                    return;
                } catch (Exception e) {
                    lf4.g(e, true);
                    hw1Var2.G4(ca7Var);
                    return;
                }
            case 5:
                ob2 ob2Var = (ob2) this.c;
                TLRPC.TL_channels_toggleUsername tL_channels_toggleUsername = (TLRPC.TL_channels_toggleUsername) this.e;
                TLObject tLObject3 = (TLObject) this.d;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.f;
                boolean z7 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                qb2 qb2Var = ob2Var.a;
                rb2 rb2Var = qb2Var.j3;
                rb2Var.Q.remove(tL_channels_toggleUsername.username);
                if (tLObject3 instanceof TLRPC.TL_boolTrue) {
                    qb2Var.G1(tL_username, !z7, false);
                } else if (tL_error2 == null || !"USERNAMES_ACTIVE_TOO_MUCH".equals(tL_error2.text)) {
                    qb2Var.G1(tL_username, z7, true);
                    rb2Var.c0();
                } else {
                    am.f3(new pf7(ob2Var, tL_username, z7, b));
                }
                rb2Var.getMessagesController().J5(tL_username.username, rb2Var.Y, tL_username.active);
                return;
            case 6:
                px2 px2Var = (px2) this.c;
                boolean z8 = this.b;
                ArrayList arrayList = (ArrayList) this.d;
                HashMap hashMap = (HashMap) this.e;
                HashMap hashMap2 = (HashMap) this.f;
                ArrayList arrayList2 = (ArrayList) this.h;
                if (z8) {
                    int size = arrayList.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        TLRPC.User X1 = px2Var.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i4)).user_id));
                        if (X1 != null && !TextUtils.isEmpty(X1.phone)) {
                            String str5 = X1.phone;
                            mx2 mx2Var = (mx2) hashMap.get(str5.substring(Math.max(0, str5.length() - 7)));
                            if (mx2Var == null) {
                                String a = mx2.a(X1.first_name, X1.last_name);
                                ArrayList arrayList3 = (ArrayList) hashMap2.get(a);
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                    hashMap2.put(a, arrayList3);
                                    arrayList2.add(a);
                                }
                                arrayList3.add(X1);
                            } else if (mx2Var.m == null) {
                                mx2Var.m = X1;
                            }
                        }
                    }
                }
                Collator u = px2.u();
                Iterator it = hashMap2.values().iterator();
                while (it.hasNext()) {
                    Collections.sort((ArrayList) it.next(), new to0(u, b4));
                }
                Collections.sort(arrayList2, new to0(u, b3));
                am.f3(new cx2(px2Var, arrayList2, hashMap, hashMap2));
                return;
            case 7:
                p33 p33Var = (p33) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                l61 l61Var = (l61) this.e;
                boolean z9 = this.b;
                HashSet hashSet = (HashSet) this.f;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.h;
                if (!(tLObject4 instanceof TLRPC.Updates)) {
                    if (!(tLObject4 instanceof TL_phone.groupCall)) {
                        if (tL_error3 != null) {
                            zr8.u(p33Var.E, p33Var.H0, tL_error3, false);
                            return;
                        }
                        return;
                    }
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject4;
                    li7.s1(p33Var.a).k4(groupcall.users, false);
                    li7.s1(p33Var.a).d4(groupcall.chats, false);
                    if (LaunchActivity.I1 == null) {
                        p33Var.T1 = false;
                        l61Var.setLoading(false);
                        return;
                    }
                    TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                    TLRPC.GroupCall groupCall = groupcall.call;
                    tL_inputGroupCall.id = groupCall.id;
                    tL_inputGroupCall.access_hash = groupCall.access_hash;
                    p33Var.dismiss();
                    gtc.g(LaunchActivity.I1, p33Var.a, tL_inputGroupCall, z9, groupcall.call, hashSet);
                    return;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject4;
                li7.s1(p33Var.a).k4(updates.users, false);
                li7.s1(p33Var.a).d4(updates.chats, false);
                ArrayList y0 = li7.y0(updates, TL_update.TL_updateGroupCall.class);
                int size2 = y0.size();
                int i5 = 0;
                TLRPC.GroupCall groupCall2 = null;
                while (i5 < size2) {
                    Object obj = y0.get(i5);
                    i5++;
                    groupCall2 = ((TL_update.TL_updateGroupCall) obj).call;
                }
                Utilities.d.b(new gx2((Object) p33Var, (Object) updates, (byte) 10));
                if (groupCall2 == null || LaunchActivity.I1 == null) {
                    p33Var.T1 = false;
                    l61Var.setLoading(false);
                    return;
                }
                TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
                tL_inputGroupCall2.id = groupCall2.id;
                tL_inputGroupCall2.access_hash = groupCall2.access_hash;
                p33Var.dismiss();
                gtc.g(LaunchActivity.I1, p33Var.a, tL_inputGroupCall2, z9, groupCall2, hashSet);
                return;
            case 8:
                ((y44) this.c).J((hs4) this.e, (TLObject) this.d, (TLRPC.StickerSet) this.f, (TLRPC.Document) this.h, this.b, true);
                return;
            case 9:
                qe4 qe4Var = (qe4) this.c;
                File file2 = (File) this.d;
                File file3 = (File) this.e;
                File file4 = (File) this.f;
                File file5 = (File) this.h;
                boolean z10 = this.b;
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
                    if (qe4Var.a1) {
                        try {
                            GZIPInputStream gZIPInputStream = new GZIPInputStream(new FileInputStream(file5));
                            gf4.p(gZIPInputStream, qe4Var.K0);
                            gZIPInputStream.close();
                            file5.delete();
                            file = qe4Var.K0;
                            z = false;
                            try {
                                qe4Var.a1 = false;
                            } catch (ZipException unused2) {
                                file5 = file;
                                qe4Var.a1 = z;
                                if (qe4Var.a1) {
                                }
                            } catch (Throwable th) {
                                th = th;
                                Typeface typeface = am.a;
                                lf4.g(th, !((th instanceof FileNotFoundException) || (th instanceof EOFException)));
                                if (o21.a) {
                                    lf4.d("unable to ungzip temp = " + file5 + " to final = " + qe4Var.L0);
                                }
                                file5 = file;
                                if (qe4Var.a1) {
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
                    if (qe4Var.a1) {
                        Utilities.d.b(new ge4(qe4Var, b2));
                        return;
                    }
                    if (qe4Var.p0 instanceof TLRPC.TL_theme) {
                        try {
                            renameTo = am.E(file5, qe4Var.L0);
                        } catch (Exception e2) {
                            lf4.g(e2, true);
                            z2 = false;
                            if (!z2) {
                                try {
                                    z2 = am.E(file5, qe4Var.L0);
                                    if (z2) {
                                    }
                                } catch (Throwable th3) {
                                    lf4.g(th3, true);
                                }
                            }
                            if (z2) {
                            }
                            Utilities.d.b(new le4(qe4Var, z10, z3 ? (byte) 1 : (byte) 0));
                            return;
                        }
                    } else {
                        try {
                            if (qe4Var.c1 != null) {
                                synchronized (qe4.m1) {
                                    try {
                                        qe4Var.L0 = new File(qe4Var.T0, qe4Var.s);
                                        int i6 = 1;
                                        while (qe4Var.L0.exists()) {
                                            int lastIndexOf = qe4Var.s.lastIndexOf(46);
                                            qe4Var.L0 = new File(qe4Var.T0, lastIndexOf > 0 ? qe4Var.s.substring(0, lastIndexOf) + " (" + i6 + ")" + qe4Var.s.substring(lastIndexOf) : qe4Var.s + " (" + i6 + ")");
                                            i6++;
                                        }
                                    } finally {
                                    }
                                }
                            }
                            renameTo = file5.renameTo(qe4Var.L0);
                        } catch (Exception e3) {
                            lf4.g(e3, true);
                            z2 = false;
                            if (!z2) {
                            }
                            if (z2) {
                            }
                            Utilities.d.b(new le4(qe4Var, z10, z3 ? (byte) 1 : (byte) 0));
                            return;
                        }
                    }
                    z2 = renameTo;
                    if (!z2 && qe4Var.m0 == 3) {
                        z2 = am.E(file5, qe4Var.L0);
                        if (z2) {
                            qe4Var.L0.delete();
                        }
                    }
                    if (z2) {
                        qe4Var.O0 = true;
                        if (qe4Var.c1 != null && qe4Var.L0.exists()) {
                            ef4 ef4Var = qe4Var.g0;
                            ty tyVar = qe4Var.c1;
                            File file6 = qe4Var.L0;
                            sf4 sf4Var = ef4Var.e.d;
                            long j = tyVar.b;
                            int i7 = tyVar.c;
                            byte b5 = tyVar.d;
                            String file7 = file6 != null ? file6.toString() : null;
                            sf4Var.getClass();
                            sf4Var.i(new pf4(sf4Var, j, i7, b5, file7, 0));
                        }
                    } else {
                        if (o21.a) {
                            lf4.d("unable to rename temp = " + file5 + " to final = " + qe4Var.L0 + " retry = " + qe4Var.m0);
                        }
                        int i8 = qe4Var.m0 + 1;
                        qe4Var.m0 = i8;
                        if (i8 < 3) {
                            qe4Var.Y = (byte) 1;
                            Utilities.d.c(new le4(qe4Var, z10, (byte) 0), 200L);
                            return;
                        } else {
                            qe4Var.L0 = file5;
                            qe4Var.O0 = false;
                        }
                    }
                }
                Utilities.d.b(new le4(qe4Var, z10, z3 ? (byte) 1 : (byte) 0));
                return;
            case 10:
                l57 l57Var = (l57) this.c;
                Pair pair = (Pair) this.d;
                l57Var.b.i.w(((Integer) pair.first).intValue(), (b57) pair.second, (dg6) this.e, (qy6) this.f, (IOException) this.h, this.b);
                return;
            case 11:
                a();
                return;
            case 12:
                String str6 = (String) this.h;
                String str7 = (String) this.c;
                boolean z11 = this.b;
                HashSet hashSet2 = (HashSet) this.d;
                c8 c8Var = (c8) this.e;
                ewb ewbVar = (ewb) this.f;
                if (!TextUtils.equals(str6, str7) && (!z11 || !hashSet2.contains(str6))) {
                    z3 = false;
                }
                c8Var.setRightIcon(z3 ? R.drawable.news_menu_check : 0);
                if (z3 && c8Var.getRightIcon() != null) {
                    c8Var.getRightIcon().setColorFilter(new PorterDuffColorFilter(jwb.w0(jwb.G6, ewbVar), PorterDuff.Mode.SRC_IN));
                }
                c8Var.setPadding(am.M(16.0f), 0, am.M(15.0f), 0);
                return;
            case 13:
                bt7 bt7Var = (bt7) this.c;
                hc6 hc6Var = (hc6) this.d;
                boolean z12 = this.b;
                String str8 = (String) this.h;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                if (bt7Var.a.getParentActivity() != null) {
                    uz5 L = uz5.L(bt7Var.a, hc6Var);
                    a2a e4 = bt7Var.e(L);
                    if (z12 && bt7Var.a().n4.w0.f) {
                        str = null;
                        r15 = 0;
                        L.b(R.drawable.ic_gram, jh6.M0(2131742567, null), new ws7(bt7Var, str8, b3), false);
                    } else {
                        str = null;
                        r15 = 0;
                    }
                    L.b(R.drawable.msg_copy, jh6.M0(2131742722, str), new ys7(bt7Var, e4, str8, r15), r15);
                    if (z12) {
                        L.b(R.drawable.msg_search, jh6.M0(2131742440, str), new ws7(bt7Var, str8, b2), r15);
                        L.k();
                        if (userArr[r15] != null) {
                            L.j(bt7Var.a.getCurrentAccount(), userArr[r15].id, new fk7(bt7Var, userArr, (byte) 14));
                        } else {
                            L.p(13, -1, jh6.M0(2131742768, null));
                        }
                    }
                    bt7Var.h(e4, L, hc6Var, characterStyle, null);
                    return;
                }
                return;
            case 14:
                d3b d3bVar = (d3b) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                da5 da5Var = (da5) this.f;
                TwoStepVerificationActivity twoStepVerificationActivity2 = (TwoStepVerificationActivity) this.h;
                boolean z13 = this.b;
                TLObject tLObject5 = (TLObject) this.d;
                long j2 = d3bVar.O1;
                if (d3bVar.getContext() != null) {
                    if (tL_error4 != null && da5Var != null && tL_error4.text.startsWith("TMP_PASSWORD")) {
                        da5Var.a(Boolean.TRUE);
                        return;
                    }
                    if (da5Var != null) {
                        da5Var.a(Boolean.FALSE);
                    }
                    if (tL_error4 != null) {
                        d3bVar.M1(tL_error4, twoStepVerificationActivity2, z13);
                        return;
                    }
                    if (twoStepVerificationActivity2 != null) {
                        twoStepVerificationActivity2.u0();
                        twoStepVerificationActivity2.finishFragment();
                    }
                    if (tLObject5 instanceof TL_stars.starGiftWithdrawalUrl) {
                        v11.w(d3bVar.getContext(), ((TL_stars.starGiftWithdrawalUrl) tLObject5).url, false);
                        return;
                    }
                    if (!(tLObject5 instanceof TLRPC.TL_boolTrue)) {
                        if (tLObject5 instanceof TLRPC.TL_boolFalse) {
                            m41.c0("NULL_ERROR");
                            return;
                        }
                        return;
                    }
                    TL_stars.TL_starGiftUnique x1 = d3bVar.x1();
                    c D = c.D(d3bVar.a);
                    if (x1 != null) {
                        str2 = x1.gift_address;
                        str3 = x1.slug;
                    } else {
                        str2 = null;
                        str3 = null;
                    }
                    d75 d75Var = D.B;
                    am.r(d75Var);
                    D.y = str2;
                    D.z = str3;
                    D.A = 0;
                    D.B().d();
                    D.H().h();
                    D.M();
                    int i9 = D.A;
                    long[] jArr = c.U;
                    if (i9 < 7) {
                        D.A = i9 + 1;
                        am.g3(d75Var, jArr[i9]);
                    }
                    long e5 = djc.h(d3bVar.a).e();
                    o5b.v(d3bVar.a, false).M(e5);
                    if (j2 != 0 && j2 != e5) {
                        o5b.v(d3bVar.a, false).M(j2);
                    }
                    if (x1 != null && !TextUtils.isEmpty(x1.slug)) {
                        int i10 = d3bVar.a;
                        String str9 = x1.slug;
                        HashMap hashMap3 = q08.a;
                        if (!TextUtils.isEmpty(str9)) {
                            am.g3(new vp1(i10, 0, str9, z3), q08.c[0]);
                        }
                        am.f3(new j0b(new fta((byte) 3), x1.getDocument(), jh6.M0(2131750054, null), b3));
                    }
                    d3bVar.dismiss();
                    return;
                }
                return;
            default:
                j1d j1dVar = (j1d) this.c;
                int[] iArr = (int[]) this.d;
                int[] iArr2 = (int[]) this.e;
                int[] iArr3 = (int[]) this.f;
                int[] iArr4 = (int[]) this.h;
                boolean z14 = this.b;
                dr3 dr3Var = k3d.a;
                int i11 = 0;
                while (true) {
                    int i12 = ru7.J4;
                    if (i11 >= 288) {
                        int i13 = 0;
                        while (i13 < 288) {
                            for (int i14 = i2; i14 < 288; i14++) {
                                iArr4[i14] = iArr3[(i14 * ru7.K4) + i13];
                            }
                            int i15 = i2;
                            while (i15 < 288) {
                                int min = Math.min(i12, i15 + 8);
                                int i16 = 128;
                                for (int max = Math.max(i2, i15 - 8); max <= min; max++) {
                                    int i17 = iArr4[max];
                                    if (i17 < 8) {
                                        int i18 = max - i15;
                                        int i19 = (i18 * i18) + (i17 * i17);
                                        if (i19 < i16) {
                                            i16 = i19;
                                        }
                                    }
                                }
                                iArr3[(i15 * ru7.K4) + i13] = k3d.b[i16];
                                i15++;
                                i12 = ru7.J4;
                                i2 = 0;
                            }
                            i13++;
                            i12 = ru7.J4;
                            i2 = 0;
                        }
                        int i20 = 0;
                        while (i20 < 82944) {
                            int i21 = iArr[i20];
                            int i22 = i21 >>> 24;
                            int max2 = Math.max(iArr3[i20], i22);
                            if (i22 != 255) {
                                if (i22 == 0) {
                                    i21 = 16777215 | (max2 << 24);
                                } else {
                                    int i23 = ((255 - i22) * max2) / ru7.d4;
                                    int i24 = i22 + i23;
                                    int i25 = ((i21 >> 16) & ru7.d4) * i22;
                                    int i26 = i23 * ru7.d4;
                                    c = c2;
                                    i21 = ((((i21 & ru7.d4) * i22) + i26) / i24) | (i24 << 24) | (((i25 + i26) / i24) << 16) | ((((((i21 >> 8) & ru7.d4) * i22) + i26) / i24) << 8);
                                    iArr2[i20] = i21;
                                    i20++;
                                    c2 = c;
                                }
                            }
                            c = c2;
                            iArr2[i20] = i21;
                            i20++;
                            c2 = c;
                        }
                        if (z14) {
                            int i27 = 0;
                            for (int i28 = 0; i28 < 82944; i28 += 7) {
                                if ((iArr2[i28] >>> 24) > 0) {
                                    i27++;
                                }
                            }
                            if (i27 > 592) {
                                Bitmap createBitmap = Bitmap.createBitmap(iArr2, ru7.K4, ru7.K4, Bitmap.Config.ARGB_8888);
                                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 128, 128, true);
                                Bitmap extractAlpha = createScaledBitmap.extractAlpha();
                                bitmap = Bitmap.createBitmap(ru7.F2, ru7.F2, Bitmap.Config.ALPHA_8);
                                Paint paint = new Paint(1);
                                paint.setMaskFilter(new BlurMaskFilter(5.0f, BlurMaskFilter.Blur.NORMAL));
                                new Canvas(bitmap).drawBitmap(extractAlpha, 24.0f, 24.0f, paint);
                                createBitmap.recycle();
                                createScaledBitmap.recycle();
                                extractAlpha.recycle();
                                am.f3(new nyc(j1dVar, iArr2, bitmap, (byte) 6));
                                return;
                            }
                        }
                        bitmap = null;
                        am.f3(new nyc(j1dVar, iArr2, bitmap, (byte) 6));
                        return;
                    }
                    int i29 = i11 * ru7.K4;
                    int i30 = 8;
                    for (int i31 = 0; i31 < 288; i31++) {
                        int i32 = i29 + i31;
                        i30 = (iArr[i32] >>> 24) >= 128 ? 0 : Math.min(i30 + 1, 8);
                        iArr3[i32] = i30;
                    }
                    int i33 = 8;
                    while (i12 >= 0) {
                        int i34 = i29 + i12;
                        i33 = iArr3[i34] == 0 ? 0 : Math.min(i33 + 1, 8);
                        if (i33 < iArr3[i34]) {
                            iArr3[i34] = i33;
                        }
                        i12--;
                    }
                    i11++;
                }
        }
    }

    public /* synthetic */ pea(hw1 hw1Var, td2 td2Var, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        this.a = (byte) 3;
        this.f = hw1Var;
        this.c = td2Var;
        this.b = z;
        this.h = str;
        this.d = userArr;
        this.e = characterStyle;
    }

    public /* synthetic */ pea(ob2 ob2Var, TLRPC.TL_channels_toggleUsername tL_channels_toggleUsername, TLObject tLObject, TLRPC.TL_username tL_username, boolean z, TLRPC.TL_error tL_error) {
        this.a = (byte) 5;
        this.c = ob2Var;
        this.e = tL_channels_toggleUsername;
        this.d = tLObject;
        this.f = tL_username;
        this.b = z;
        this.h = tL_error;
    }

    public /* synthetic */ pea(px2 px2Var, boolean z, ArrayList arrayList, HashMap hashMap, HashMap hashMap2, ArrayList arrayList2) {
        this.a = (byte) 6;
        this.c = px2Var;
        this.b = z;
        this.d = arrayList;
        this.e = hashMap;
        this.f = hashMap2;
        this.h = arrayList2;
    }

    public /* synthetic */ pea(p33 p33Var, TLObject tLObject, l61 l61Var, boolean z, HashSet hashSet, TLRPC.TL_error tL_error) {
        this.a = (byte) 7;
        this.c = p33Var;
        this.d = tLObject;
        this.e = l61Var;
        this.b = z;
        this.f = hashSet;
        this.h = tL_error;
    }

    public /* synthetic */ pea(hw1 hw1Var, ce ceVar, boolean[] zArr, boolean z, ca7 ca7Var, TLRPC.TL_webPage tL_webPage) {
        this.a = (byte) 4;
        this.f = hw1Var;
        this.c = ceVar;
        this.d = zArr;
        this.b = z;
        this.e = ca7Var;
        this.h = tL_webPage;
    }

    public /* synthetic */ pea(bt7 bt7Var, hc6 hc6Var, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        this.a = (byte) 13;
        this.c = bt7Var;
        this.d = hc6Var;
        this.b = z;
        this.h = str;
        this.e = userArr;
        this.f = characterStyle;
    }

    public /* synthetic */ pea(KeyEvent.Callback callback, TLRPC.TL_error tL_error, Object obj, Object obj2, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.c = callback;
        this.e = tL_error;
        this.f = obj;
        this.h = obj2;
        this.b = z;
        this.d = tLObject;
    }

    public /* synthetic */ pea(Object obj, Object obj2, Object obj3, Object obj4, Serializable serializable, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = serializable;
        this.b = z;
    }

    public /* synthetic */ pea(Object obj, Object obj2, Object obj3, Object obj4, boolean z, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = z;
        this.h = obj5;
    }

    public /* synthetic */ pea(String str, String str2, boolean z, HashSet hashSet, c8 c8Var, ewb ewbVar) {
        this.a = (byte) 12;
        this.h = str;
        this.c = str2;
        this.b = z;
        this.d = hashSet;
        this.e = c8Var;
        this.f = ewbVar;
    }
}
