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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class cea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ cea(w44 w44Var, ds4 ds4Var, TLObject tLObject, TLRPC.StickerSet stickerSet, TLRPC.Document document, boolean z) {
        this.a = (byte) 8;
        this.c = w44Var;
        this.e = ds4Var;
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
        qm6 qm6Var;
        qm6 qm6Var2;
        SparseIntArray sparseIntArray;
        qm6 qm6Var3;
        boolean z;
        int i;
        qm6 qm6Var4;
        ArrayList arrayList2;
        int i2;
        qm6 qm6Var5;
        long j;
        qm6 qm6Var6;
        cea ceaVar = this;
        qh7 qh7Var = (qh7) ceaVar.c;
        TLRPC.TL_messages_dialogs tL_messages_dialogs = (TLRPC.TL_messages_dialogs) ceaVar.d;
        qm6 qm6Var7 = (qm6) ceaVar.e;
        qm6 qm6Var8 = (qm6) ceaVar.f;
        LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) ceaVar.h;
        ArrayList arrayList3 = qh7Var.y;
        SparseIntArray sparseIntArray2 = qh7Var.U1;
        qm6 qm6Var9 = qh7Var.U;
        qm6 qm6Var10 = qh7Var.V;
        SparseArray sparseArray = qh7Var.X;
        tcc tccVar = qh7Var.l4;
        qm6 qm6Var11 = qh7Var.T;
        Long l = 0L;
        long j2 = 0;
        qh7Var.k4(tL_messages_dialogs.users, true);
        qh7Var.d4(tL_messages_dialogs.chats, true);
        int i3 = 0;
        while (i3 < qm6Var7.m()) {
            Long l2 = l;
            long j3 = qm6Var7.j(i3);
            if (j21.a) {
                longSparseIntArray = longSparseIntArray2;
                if4.b("processDialogsUpdate " + j3);
            } else {
                longSparseIntArray = longSparseIntArray2;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) qm6Var7.n(i3);
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) qm6Var11.f(j3);
            ArrayList arrayList4 = arrayList3;
            ArrayList arrayList5 = (ArrayList) qm6Var8.f(dialog.id);
            boolean z2 = ceaVar.b;
            if (dialog2 == null) {
                if (j21.a) {
                    if4.b("processDialogsUpdate dialog null");
                }
                qm6Var = qm6Var7;
                sparseIntArray2.put(dialog.folder_id, sparseIntArray2.get(dialog.folder_id, 0) + 1);
                qm6Var11.k(j3, dialog);
                qm6Var9.k(j3, arrayList5);
                if (arrayList5 == null || arrayList5.size() <= 0) {
                    qm6Var2 = qm6Var8;
                    if (z2) {
                        qh7Var.J(dialog, null, j2);
                    }
                    if (j21.a) {
                        if4.b("processDialogsUpdate new message is null");
                    }
                } else {
                    int i4 = 0;
                    while (i4 < arrayList5.size()) {
                        k97 k97Var = (k97) arrayList5.get(i4);
                        if (k97Var != null) {
                            qm6Var6 = qm6Var8;
                            if (k97Var.k.peer_id.channel_id == j2) {
                                sparseArray.put(k97Var.f1(), k97Var);
                                qh7Var.O = Math.min(qh7Var.O, k97Var.k.date);
                                long j4 = k97Var.k.random_id;
                                if (j4 != j2) {
                                    qm6Var10.k(j4, k97Var);
                                }
                            }
                        } else {
                            qm6Var6 = qm6Var8;
                        }
                        i4++;
                        qm6Var8 = qm6Var6;
                    }
                    qm6Var2 = qm6Var8;
                    if (j21.a) {
                        if4.b("processDialogsUpdate new message not null");
                    }
                }
                if (tccVar.v(j3)) {
                    tccVar.e(j3);
                }
                sparseIntArray = sparseIntArray2;
                qm6Var4 = qm6Var9;
                i = i3;
            } else {
                qm6Var = qm6Var7;
                qm6Var2 = qm6Var8;
                if (j21.a) {
                    if4.b("processDialogsUpdate dialog not null");
                }
                dialog2.unread_count = dialog.unread_count;
                int i5 = dialog2.unread_mentions_count;
                int i6 = dialog.unread_mentions_count;
                sparseIntArray = sparseIntArray2;
                if (i5 != i6) {
                    dialog2.unread_mentions_count = i6;
                    qm6 qm6Var12 = qm6Var9;
                    if (qh7Var.p0.contains(Long.valueOf(dialog2.id))) {
                        qm6Var3 = qm6Var12;
                        qh7Var.getNotificationCenter().k(yt7.g1, Long.valueOf(dialog2.id), l2, Integer.valueOf(dialog2.unread_mentions_count));
                    } else {
                        qm6Var3 = qm6Var12;
                    }
                } else {
                    qm6Var3 = qm6Var9;
                }
                int i7 = dialog2.unread_reactions_count;
                int i8 = dialog.unread_reactions_count;
                if (i7 != i8) {
                    dialog2.unread_reactions_count = i8;
                    qh7Var.getNotificationCenter().k(yt7.d5, Long.valueOf(dialog2.id), l2, Integer.valueOf(dialog2.unread_reactions_count), null);
                }
                int i9 = dialog2.unread_poll_votes_count;
                int i10 = dialog.unread_poll_votes_count;
                if (i9 != i10) {
                    dialog2.unread_poll_votes_count = i10;
                    qh7Var.getNotificationCenter().k(yt7.e5, Long.valueOf(dialog2.id), l2, Integer.valueOf(dialog2.unread_poll_votes_count), null);
                }
                qm6 qm6Var13 = qm6Var3;
                ArrayList arrayList6 = (ArrayList) qm6Var13.f(j3);
                for (int i11 = 0; arrayList6 != null && i11 < arrayList6.size(); i11++) {
                    if (arrayList6.get(i11) != null && ((k97) arrayList6.get(i11)).Z) {
                        z = true;
                        break;
                    }
                }
                z = false;
                if (j21.a) {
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
                    if4.b(sb.toString());
                    if4.b("processDialogsUpdate oldMsgDeleted " + z);
                } else {
                    i = i3;
                }
                if (arrayList6 == null || dialog2.top_message > 0) {
                    if (!z && dialog.top_message <= dialog2.top_message) {
                        if ((arrayList6 == null) == (arrayList5 == null) && (arrayList6 == null || arrayList5 == null || arrayList6.size() == arrayList5.size())) {
                            qm6Var4 = qm6Var13;
                            if (z2 && arrayList5 == null) {
                                j = 0;
                                qh7Var.J(dialog, null, 0L);
                                if (!j21.a) {
                                    if4.b("processDialogsUpdate new messages are null");
                                }
                                i3 = i + 1;
                                ceaVar = this;
                                j2 = j;
                                l = l2;
                                longSparseIntArray2 = longSparseIntArray;
                                arrayList3 = arrayList4;
                                qm6Var7 = qm6Var;
                                qm6Var8 = qm6Var2;
                                sparseIntArray2 = sparseIntArray;
                                qm6Var9 = qm6Var4;
                            }
                        }
                    }
                    qm6Var11.k(j3, dialog);
                    qm6Var13.k(j3, arrayList5);
                    int i12 = 0;
                    while (arrayList6 != null && i12 < arrayList6.size()) {
                        k97 k97Var2 = (k97) arrayList6.get(i12);
                        if (k97Var2 != null) {
                            i2 = i12;
                            qm6Var5 = qm6Var13;
                            if (k97Var2.k.peer_id.channel_id == 0) {
                                sparseArray.remove(k97Var2.f1());
                                long j5 = k97Var2.k.random_id;
                                if (j5 != 0) {
                                    qm6Var10.l(j5);
                                }
                            }
                        } else {
                            i2 = i12;
                            qm6Var5 = qm6Var13;
                        }
                        i12 = i2 + 1;
                        qm6Var13 = qm6Var5;
                    }
                    qm6Var4 = qm6Var13;
                    if (arrayList5 != null) {
                        int i13 = 0;
                        while (i13 < arrayList5.size()) {
                            k97 k97Var3 = (k97) arrayList5.get(i13);
                            int i14 = 0;
                            while (arrayList6 != null && i14 < arrayList6.size()) {
                                k97 k97Var4 = (k97) arrayList6.get(i14);
                                if (k97Var4 != null) {
                                    arrayList2 = arrayList6;
                                    if (k97Var4.f1() == k97Var3.f1()) {
                                        k97Var3.Z = k97Var4.Z;
                                        break;
                                    }
                                } else {
                                    arrayList2 = arrayList6;
                                }
                                i14++;
                                arrayList6 = arrayList2;
                            }
                            arrayList2 = arrayList6;
                            if (k97Var3 != null && k97Var3.k.peer_id.channel_id == 0) {
                                sparseArray.put(k97Var3.f1(), k97Var3);
                                qh7Var.O = Math.min(qh7Var.O, k97Var3.k.date);
                                long j6 = k97Var3.k.random_id;
                                if (j6 != 0) {
                                    qm6Var10.k(j6, k97Var3);
                                }
                            }
                            i13++;
                            arrayList6 = arrayList2;
                        }
                    }
                    if (tccVar.v(j3)) {
                        tccVar.e(j3);
                    }
                    if (z2) {
                        j = 0;
                        qh7Var.J(dialog, null, 0L);
                        if (!j21.a) {
                        }
                        i3 = i + 1;
                        ceaVar = this;
                        j2 = j;
                        l = l2;
                        longSparseIntArray2 = longSparseIntArray;
                        arrayList3 = arrayList4;
                        qm6Var7 = qm6Var;
                        qm6Var8 = qm6Var2;
                        sparseIntArray2 = sparseIntArray;
                        qm6Var9 = qm6Var4;
                    }
                } else {
                    if (z || qh7.E3(arrayList5) > qh7.E3(arrayList6)) {
                        qm6Var11.k(j3, dialog);
                        qm6Var13.k(j3, arrayList5);
                        for (int i15 = 0; i15 < arrayList6.size(); i15++) {
                            k97 k97Var5 = (k97) arrayList6.get(i15);
                            if (k97Var5 != null && k97Var5.k.peer_id.channel_id == 0) {
                                sparseArray.remove(k97Var5.f1());
                            }
                        }
                        if (arrayList5 != null) {
                            for (int i16 = 0; i16 < arrayList5.size(); i16++) {
                                k97 k97Var6 = (k97) arrayList5.get(i16);
                                int i17 = 0;
                                while (true) {
                                    if (i17 >= arrayList6.size()) {
                                        break;
                                    }
                                    k97 k97Var7 = (k97) arrayList6.get(i17);
                                    if (k97Var7 != null && k97Var7.f1() == k97Var6.f1()) {
                                        k97Var6.Z = k97Var7.Z;
                                        break;
                                    }
                                    i17++;
                                }
                                if (k97Var6 != null && k97Var6.k.peer_id.channel_id == 0) {
                                    sparseArray.put(k97Var6.f1(), k97Var6);
                                    qh7Var.O = Math.min(qh7Var.O, k97Var6.k.date);
                                    long j7 = k97Var6.k.random_id;
                                    if (j7 != 0) {
                                        qm6Var10.k(j7, k97Var6);
                                    }
                                }
                            }
                        }
                        for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                            long j8 = ((k97) arrayList6.get(i18)).k.random_id;
                            if (j8 != 0) {
                                qm6Var10.l(j8);
                            }
                        }
                        if (tccVar.v(j3)) {
                            tccVar.e(j3);
                        }
                    }
                    qm6Var4 = qm6Var13;
                }
            }
            j = 0;
            i3 = i + 1;
            ceaVar = this;
            j2 = j;
            l = l2;
            longSparseIntArray2 = longSparseIntArray;
            arrayList3 = arrayList4;
            qm6Var7 = qm6Var;
            qm6Var8 = qm6Var2;
            sparseIntArray2 = sparseIntArray;
            qm6Var9 = qm6Var4;
        }
        LongSparseIntArray longSparseIntArray3 = longSparseIntArray2;
        ArrayList arrayList7 = arrayList3;
        arrayList7.clear();
        int m = qm6Var11.m();
        int i19 = 0;
        while (i19 < m) {
            TLRPC.Dialog dialog3 = (TLRPC.Dialog) qm6Var11.n(i19);
            if (qh7Var.w0.h(dialog3.id) >= 0) {
                arrayList = arrayList7;
            } else {
                arrayList = arrayList7;
                arrayList.add(dialog3);
            }
            i19++;
            arrayList7 = arrayList;
        }
        qh7Var.i5(null);
        qh7Var.getNotificationCenter().k(yt7.r, new Object[0]);
        qh7Var.getNotificationsController().J(longSparseIntArray3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x04c1  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x04cd A[Catch: all -> 0x04d3, TRY_LEAVE, TryCatch #3 {all -> 0x04d3, blocks: (B:191:0x04c5, B:193:0x04cd), top: B:190:0x04c5 }] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x051f  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0560  */
    /* JADX WARN: Type inference failed for: r14v22 */
    /* JADX WARN: Type inference failed for: r14v23, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r14v25 */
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
        ?? r14;
        String str2;
        String str3;
        Bitmap bitmap;
        char c;
        byte b = 13;
        byte b2 = 4;
        char c2 = '\b';
        byte b3 = 3;
        boolean z3 = true;
        z3 = true;
        int i2 = 0;
        switch (this.a) {
            case 0:
                vea veaVar = (vea) this.c;
                TLObject tLObject = (TLObject) this.d;
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) this.e;
                gw1 gw1Var = (gw1) this.f;
                String str4 = (String) this.h;
                boolean z4 = this.b;
                if (tLObject == null) {
                    xj.n0(gw1Var, str4, false, z4);
                    return;
                }
                if (tLObject instanceof TLRPC.TL_urlAuthResultRequest) {
                    ix7.b(false, veaVar.currentAccount, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultRequest) tLObject, null, null, null, false, null);
                    return;
                } else if (tLObject instanceof TLRPC.TL_urlAuthResultAccepted) {
                    ix7.b(false, veaVar.currentAccount, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultAccepted) tLObject, null, null, null, false, null);
                    return;
                } else {
                    if (tLObject instanceof TLRPC.TL_urlAuthResultDefault) {
                        xj.n0(gw1Var, str4, false, z4);
                        return;
                    }
                    return;
                }
            case 1:
                ((CameraController) this.c).lambda$recordVideo$13(this.d, (CameraController.ICameraView) this.e, (File) this.f, this.b, (Runnable) this.h);
                return;
            case 2:
                pk1 pk1Var = (pk1) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                Activity activity = (Activity) this.h;
                boolean z5 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error == null) {
                    twoStepVerificationActivity.t0();
                    twoStepVerificationActivity.finishFragment();
                    if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueWithdrawalUrl) {
                        q11.u(pk1Var.getContext(), ((TLRPC.TL_payments_starsRevenueWithdrawalUrl) tLObject2).url);
                        if (z5) {
                            pk1Var.I(true);
                        }
                    }
                    pk1Var.K();
                    return;
                }
                if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                    if ("SRP_ID_INVALID".equals(tL_error.text)) {
                        ConnectionsManager.getInstance(pk1Var.o0).sendRequest(new TL_account.getPassword(), new ck1((Object) pk1Var, (Object) twoStepVerificationActivity, z5, (byte) 0), 8);
                        return;
                    }
                    twoStepVerificationActivity.t0();
                    twoStepVerificationActivity.finishFragment();
                    h41.e0(tL_error);
                    return;
                }
                twoStepVerificationActivity.t0();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                alertDialog$Builder.a.S = fg6.M0(2131751255, null);
                LinearLayout linearLayout = new LinearLayout(activity);
                linearLayout.setPadding(ul.M(24.0f), ul.M(2.0f), ul.M(24.0f), 0);
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                TextView textView = new TextView(activity);
                int i3 = svb.j5;
                qwb.X(textView, i3, null);
                textView.setTextSize(1, 16.0f);
                textView.setGravity((fg6.a0 ? 5 : 3) | 48);
                textView.setText(ul.U2(fg6.M0(2131742364, null)));
                linearLayout.addView(textView, n0f.o(-1, -2));
                LinearLayout linearLayout2 = new LinearLayout(activity);
                linearLayout2.setOrientation(0);
                linearLayout.addView(linearLayout2, n0f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                ImageView imageView = new ImageView(activity);
                imageView.setImageResource(R.drawable.list_circle);
                imageView.setPadding(fg6.a0 ? ul.M(11.0f) : 0, ul.M(9.0f), fg6.a0 ? 0 : ul.M(11.0f), 0);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                qwb.s(imageView, i3, null, mode);
                TextView textView2 = new TextView(activity);
                qwb.X(textView2, i3, null);
                textView2.setTextSize(1, 16.0f);
                textView2.setGravity((fg6.a0 ? 5 : 3) | 48);
                textView2.setText(ul.U2(fg6.M0(2131751258, null)));
                if (fg6.a0) {
                    linearLayout2.addView(textView2, n0f.o(-1, -2));
                    linearLayout2.addView(imageView, n0f.r(-2, -2, 5));
                } else {
                    linearLayout2.addView(imageView, n0f.o(-2, -2));
                    linearLayout2.addView(textView2, n0f.o(-1, -2));
                }
                LinearLayout l = gu2.l(activity, 0);
                linearLayout.addView(l, n0f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                ImageView imageView2 = new ImageView(activity);
                imageView2.setImageResource(R.drawable.list_circle);
                imageView2.setPadding(fg6.a0 ? ul.M(11.0f) : 0, ul.M(9.0f), fg6.a0 ? 0 : ul.M(11.0f), 0);
                qwb.s(imageView2, i3, null, mode);
                TextView textView3 = new TextView(activity);
                qwb.X(textView3, i3, null);
                textView3.setTextSize(1, 16.0f);
                textView3.setGravity((fg6.a0 ? 5 : 3) | 48);
                textView3.setText(ul.U2(fg6.M0(2131751257, null)));
                if (fg6.a0) {
                    l.addView(textView3, n0f.o(-1, -2));
                    i = 5;
                    l.addView(imageView2, n0f.r(-2, -2, 5));
                } else {
                    i = 5;
                    l.addView(imageView2, n0f.o(-2, -2));
                    l.addView(textView3, n0f.o(-1, -2));
                }
                if ("PASSWORD_MISSING".equals(tL_error.text)) {
                    alertDialog$Builder.j(fg6.M0(2131751249, null), new tj1(pk1Var));
                    alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                } else {
                    TextView textView4 = new TextView(activity);
                    qwb.X(textView4, i3, null);
                    textView4.setTextSize(1, 16.0f);
                    to9.q(textView4, (fg6.a0 ? i : 3) | 48, null, 2131751256);
                    linearLayout.addView(textView4, n0f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                    alertDialog$Builder.g(fg6.M0(2131747506, null), null);
                }
                twoStepVerificationActivity.showDialog(alertDialog$Builder.a);
                return;
            case 3:
                ((gw1) this.f).Y8((qd2) this.c, this.b, (String) this.h, (TLRPC.User[]) this.d, (CharacterStyle) this.e);
                return;
            case 4:
                gw1 gw1Var2 = (gw1) this.f;
                wd wdVar = (wd) this.c;
                boolean[] zArr = (boolean[]) this.d;
                boolean z6 = this.b;
                k97 k97Var = (k97) this.e;
                TLRPC.TL_webPage tL_webPage = (TLRPC.TL_webPage) this.h;
                try {
                    wdVar.dismiss();
                } catch (Throwable unused) {
                }
                if (zArr[0]) {
                    return;
                }
                if (z6) {
                    gw1Var2.createArticleViewer(false).L(k97Var, tL_webPage, null, null);
                    return;
                }
                try {
                    ul.t2(k97Var, gw1Var2.getParentActivity(), gw1Var2.Da, false);
                    return;
                } catch (Exception e) {
                    if4.g(e, true);
                    gw1Var2.F4(k97Var);
                    return;
                }
            case 5:
                lb2 lb2Var = (lb2) this.c;
                TLRPC.TL_channels_toggleUsername tL_channels_toggleUsername = (TLRPC.TL_channels_toggleUsername) this.e;
                TLObject tLObject3 = (TLObject) this.d;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.f;
                boolean z7 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                nb2 nb2Var = lb2Var.a;
                ob2 ob2Var = nb2Var.j3;
                ob2Var.Q.remove(tL_channels_toggleUsername.username);
                if (tLObject3 instanceof TLRPC.TL_boolTrue) {
                    nb2Var.G1(tL_username, !z7, false);
                } else if (tL_error2 == null || !"USERNAMES_ACTIVE_TOO_MUCH".equals(tL_error2.text)) {
                    nb2Var.G1(tL_username, z7, true);
                    ob2Var.b0();
                } else {
                    ul.e3(new we7(lb2Var, tL_username, z7, b));
                }
                ob2Var.getMessagesController().J5(tL_username.username, ob2Var.Y, tL_username.active);
                return;
            case 6:
                nx2 nx2Var = (nx2) this.c;
                boolean z8 = this.b;
                ArrayList arrayList = (ArrayList) this.d;
                HashMap hashMap = (HashMap) this.e;
                HashMap hashMap2 = (HashMap) this.f;
                ArrayList arrayList2 = (ArrayList) this.h;
                if (z8) {
                    int size = arrayList.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        TLRPC.User X1 = nx2Var.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i4)).user_id));
                        if (X1 != null && !TextUtils.isEmpty(X1.phone)) {
                            String str5 = X1.phone;
                            kx2 kx2Var = (kx2) hashMap.get(str5.substring(Math.max(0, str5.length() - 7)));
                            if (kx2Var == null) {
                                String a = kx2.a(X1.first_name, X1.last_name);
                                ArrayList arrayList3 = (ArrayList) hashMap2.get(a);
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                    hashMap2.put(a, arrayList3);
                                    arrayList2.add(a);
                                }
                                arrayList3.add(X1);
                            } else if (kx2Var.m == null) {
                                kx2Var.m = X1;
                            }
                        }
                    }
                }
                Collator u = nx2.u();
                Iterator it = hashMap2.values().iterator();
                while (it.hasNext()) {
                    Collections.sort((ArrayList) it.next(), new no0(u, b3));
                }
                Collections.sort(arrayList2, new no0(u, b2));
                ul.e3(new zw2(nx2Var, arrayList2, hashMap, hashMap2));
                return;
            case 7:
                l33 l33Var = (l33) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                g61 g61Var = (g61) this.e;
                boolean z9 = this.b;
                HashSet hashSet = (HashSet) this.f;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.h;
                if (!(tLObject4 instanceof TLRPC.Updates)) {
                    if (!(tLObject4 instanceof TL_phone.groupCall)) {
                        if (tL_error3 != null) {
                            er8.u(l33Var.E, l33Var.H0, tL_error3, false);
                            return;
                        }
                        return;
                    }
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject4;
                    qh7.s1(l33Var.a).k4(groupcall.users, false);
                    qh7.s1(l33Var.a).d4(groupcall.chats, false);
                    if (LaunchActivity.H1 == null) {
                        l33Var.T1 = false;
                        g61Var.setLoading(false);
                        return;
                    }
                    TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                    TLRPC.GroupCall groupCall = groupcall.call;
                    tL_inputGroupCall.id = groupCall.id;
                    tL_inputGroupCall.access_hash = groupCall.access_hash;
                    l33Var.dismiss();
                    xsc.g(LaunchActivity.H1, l33Var.a, tL_inputGroupCall, z9, groupcall.call, hashSet);
                    return;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject4;
                qh7.s1(l33Var.a).k4(updates.users, false);
                qh7.s1(l33Var.a).d4(updates.chats, false);
                ArrayList y0 = qh7.y0(updates, TL_update.TL_updateGroupCall.class);
                int size2 = y0.size();
                int i5 = 0;
                TLRPC.GroupCall groupCall2 = null;
                while (i5 < size2) {
                    Object obj = y0.get(i5);
                    i5++;
                    groupCall2 = ((TL_update.TL_updateGroupCall) obj).call;
                }
                Utilities.d.b(new dx2((Object) l33Var, (Object) updates, (byte) 9));
                if (groupCall2 == null || LaunchActivity.H1 == null) {
                    l33Var.T1 = false;
                    g61Var.setLoading(false);
                    return;
                }
                TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
                tL_inputGroupCall2.id = groupCall2.id;
                tL_inputGroupCall2.access_hash = groupCall2.access_hash;
                l33Var.dismiss();
                xsc.g(LaunchActivity.H1, l33Var.a, tL_inputGroupCall2, z9, groupCall2, hashSet);
                return;
            case 8:
                ((w44) this.c).I((ds4) this.e, (TLObject) this.d, (TLRPC.StickerSet) this.f, (TLRPC.Document) this.h, this.b, true);
                return;
            case 9:
                ne4 ne4Var = (ne4) this.c;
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
                    if (ne4Var.a1) {
                        try {
                            GZIPInputStream gZIPInputStream = new GZIPInputStream(new FileInputStream(file5));
                            df4.p(gZIPInputStream, ne4Var.K0);
                            gZIPInputStream.close();
                            file5.delete();
                            file = ne4Var.K0;
                            z = false;
                            try {
                                ne4Var.a1 = false;
                            } catch (ZipException unused2) {
                                file5 = file;
                                ne4Var.a1 = z;
                                if (ne4Var.a1) {
                                }
                            } catch (Throwable th) {
                                th = th;
                                Typeface typeface = ul.a;
                                if4.g(th, !((th instanceof FileNotFoundException) || (th instanceof EOFException)));
                                if (j21.a) {
                                    if4.d("unable to ungzip temp = " + file5 + " to final = " + ne4Var.L0);
                                }
                                file5 = file;
                                if (ne4Var.a1) {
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
                    if (ne4Var.a1) {
                        Utilities.d.b(new de4(ne4Var, (byte) 5));
                        return;
                    }
                    if (ne4Var.p0 instanceof TLRPC.TL_theme) {
                        try {
                            renameTo = ul.E(file5, ne4Var.L0);
                        } catch (Exception e2) {
                            if4.g(e2, true);
                            z2 = false;
                            if (!z2) {
                                try {
                                    z2 = ul.E(file5, ne4Var.L0);
                                    if (z2) {
                                    }
                                } catch (Throwable th3) {
                                    if4.g(th3, true);
                                }
                            }
                            if (z2) {
                            }
                            Utilities.d.b(new ie4(ne4Var, z10, z3 ? (byte) 1 : (byte) 0));
                            return;
                        }
                    } else {
                        try {
                            if (ne4Var.c1 != null) {
                                synchronized (ne4.m1) {
                                    try {
                                        ne4Var.L0 = new File(ne4Var.T0, ne4Var.s);
                                        int i6 = 1;
                                        while (ne4Var.L0.exists()) {
                                            int lastIndexOf = ne4Var.s.lastIndexOf(46);
                                            ne4Var.L0 = new File(ne4Var.T0, lastIndexOf > 0 ? ne4Var.s.substring(0, lastIndexOf) + " (" + i6 + ")" + ne4Var.s.substring(lastIndexOf) : ne4Var.s + " (" + i6 + ")");
                                            i6++;
                                        }
                                    } finally {
                                    }
                                }
                            }
                            renameTo = file5.renameTo(ne4Var.L0);
                        } catch (Exception e3) {
                            if4.g(e3, true);
                            z2 = false;
                            if (!z2) {
                            }
                            if (z2) {
                            }
                            Utilities.d.b(new ie4(ne4Var, z10, z3 ? (byte) 1 : (byte) 0));
                            return;
                        }
                    }
                    z2 = renameTo;
                    if (!z2 && ne4Var.m0 == 3) {
                        z2 = ul.E(file5, ne4Var.L0);
                        if (z2) {
                            ne4Var.L0.delete();
                        }
                    }
                    if (z2) {
                        ne4Var.O0 = true;
                        if (ne4Var.c1 != null && ne4Var.L0.exists()) {
                            bf4 bf4Var = ne4Var.g0;
                            py pyVar = ne4Var.c1;
                            File file6 = ne4Var.L0;
                            pf4 pf4Var = bf4Var.e.d;
                            long j = pyVar.b;
                            int i7 = pyVar.c;
                            byte b4 = pyVar.d;
                            String file7 = file6 != null ? file6.toString() : null;
                            pf4Var.getClass();
                            pf4Var.i(new mf4(pf4Var, j, i7, b4, file7, 0));
                        }
                    } else {
                        if (j21.a) {
                            if4.d("unable to rename temp = " + file5 + " to final = " + ne4Var.L0 + " retry = " + ne4Var.m0);
                        }
                        int i8 = ne4Var.m0 + 1;
                        ne4Var.m0 = i8;
                        if (i8 < 3) {
                            ne4Var.Y = (byte) 1;
                            Utilities.d.c(new ie4(ne4Var, z10, (byte) 0), 200L);
                            return;
                        } else {
                            ne4Var.L0 = file5;
                            ne4Var.O0 = false;
                        }
                    }
                }
                Utilities.d.b(new ie4(ne4Var, z10, z3 ? (byte) 1 : (byte) 0));
                return;
            case 10:
                t47 t47Var = (t47) this.c;
                Pair pair = (Pair) this.d;
                t47Var.b.i.w(((Integer) pair.first).intValue(), (j47) pair.second, (ze6) this.e, (xx6) this.f, (IOException) this.h, this.b);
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
                nvb nvbVar = (nvb) this.f;
                if (!TextUtils.equals(str6, str7) && (!z11 || !hashSet2.contains(str6))) {
                    z3 = false;
                }
                c8Var.setRightIcon(z3 ? R.drawable.news_menu_check : 0);
                if (z3 && c8Var.getRightIcon() != null) {
                    c8Var.getRightIcon().setColorFilter(new PorterDuffColorFilter(svb.w0(svb.G6, nvbVar), PorterDuff.Mode.SRC_IN));
                }
                c8Var.setPadding(ul.M(16.0f), 0, ul.M(15.0f), 0);
                return;
            case 13:
                hs7 hs7Var = (hs7) this.c;
                db6 db6Var = (db6) this.d;
                boolean z12 = this.b;
                String str8 = (String) this.h;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                if (hs7Var.a.getParentActivity() != null) {
                    sy5 L = sy5.L(hs7Var.a, db6Var);
                    o1a e4 = hs7Var.e(L);
                    if (z12 && hs7Var.a().n4.x0.f) {
                        str = null;
                        r14 = 0;
                        L.b(R.drawable.ic_gram, fg6.M0(2131742590, null), new cs7(hs7Var, str8, b2), false);
                    } else {
                        str = null;
                        r14 = 0;
                    }
                    L.b(R.drawable.msg_copy, fg6.M0(2131742745, str), new es7(hs7Var, e4, str8, r14), r14);
                    if (z12) {
                        L.b(R.drawable.msg_search, fg6.M0(2131742463, str), new cs7(hs7Var, str8, (byte) 5), r14);
                        L.k();
                        if (userArr[r14] != null) {
                            L.j(hs7Var.a.getCurrentAccount(), userArr[r14].id, new sj7(hs7Var, userArr, (byte) 11));
                        } else {
                            L.p(13, -1, fg6.M0(2131742791, null));
                        }
                    }
                    hs7Var.h(e4, L, db6Var, characterStyle, null);
                    return;
                }
                return;
            case 14:
                m2b m2bVar = (m2b) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                z85 z85Var = (z85) this.f;
                TwoStepVerificationActivity twoStepVerificationActivity2 = (TwoStepVerificationActivity) this.h;
                boolean z13 = this.b;
                TLObject tLObject5 = (TLObject) this.d;
                long j2 = m2bVar.O1;
                if (m2bVar.getContext() != null) {
                    if (tL_error4 != null && z85Var != null && tL_error4.text.startsWith("TMP_PASSWORD")) {
                        z85Var.a(Boolean.TRUE);
                        return;
                    }
                    if (z85Var != null) {
                        z85Var.a(Boolean.FALSE);
                    }
                    if (tL_error4 != null) {
                        m2bVar.K1(tL_error4, twoStepVerificationActivity2, z13);
                        return;
                    }
                    if (twoStepVerificationActivity2 != null) {
                        twoStepVerificationActivity2.t0();
                        twoStepVerificationActivity2.finishFragment();
                    }
                    if (tLObject5 instanceof TL_stars.starGiftWithdrawalUrl) {
                        q11.w(m2bVar.getContext(), ((TL_stars.starGiftWithdrawalUrl) tLObject5).url, false);
                        return;
                    }
                    if (!(tLObject5 instanceof TLRPC.TL_boolTrue)) {
                        if (tLObject5 instanceof TLRPC.TL_boolFalse) {
                            h41.c0("NULL_ERROR");
                            return;
                        }
                        return;
                    }
                    TL_stars.TL_starGiftUnique v1 = m2bVar.v1();
                    c D = c.D(m2bVar.a);
                    if (v1 != null) {
                        str2 = v1.gift_address;
                        str3 = v1.slug;
                    } else {
                        str2 = null;
                        str3 = null;
                    }
                    z55 z55Var = D.B;
                    ul.r(z55Var);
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
                        ul.f3(z55Var, jArr[i9]);
                    }
                    long e5 = uic.h(m2bVar.a).e();
                    x4b.v(m2bVar.a, false).M(e5);
                    if (j2 != 0 && j2 != e5) {
                        x4b.v(m2bVar.a, false).M(j2);
                    }
                    if (v1 != null && !TextUtils.isEmpty(v1.slug)) {
                        int i10 = m2bVar.a;
                        String str9 = v1.slug;
                        HashMap hashMap3 = wz7.a;
                        if (!TextUtils.isEmpty(str9)) {
                            ul.f3(new tp1(i10, 0, str9, z3), wz7.c[0]);
                        }
                        ul.e3(new vza(new eva((byte) 1), v1.getDocument(), fg6.M0(2131750053, null), b3));
                    }
                    m2bVar.dismiss();
                    return;
                }
                return;
            default:
                z0d z0dVar = (z0d) this.c;
                int[] iArr = (int[]) this.d;
                int[] iArr2 = (int[]) this.e;
                int[] iArr3 = (int[]) this.f;
                int[] iArr4 = (int[]) this.h;
                boolean z14 = this.b;
                br3 br3Var = z2d.a;
                int i11 = 0;
                while (true) {
                    int i12 = yt7.J4;
                    if (i11 >= 288) {
                        int i13 = 0;
                        while (i13 < 288) {
                            for (int i14 = i2; i14 < 288; i14++) {
                                iArr4[i14] = iArr3[(i14 * yt7.K4) + i13];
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
                                iArr3[(i15 * yt7.K4) + i13] = z2d.b[i16];
                                i15++;
                                i12 = yt7.J4;
                                i2 = 0;
                            }
                            i13++;
                            i12 = yt7.J4;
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
                                    int i23 = ((255 - i22) * max2) / yt7.d4;
                                    int i24 = i22 + i23;
                                    int i25 = ((i21 >> 16) & yt7.d4) * i22;
                                    int i26 = i23 * yt7.d4;
                                    c = c2;
                                    i21 = ((((i21 & yt7.d4) * i22) + i26) / i24) | (i24 << 24) | (((i25 + i26) / i24) << 16) | ((((((i21 >> 8) & yt7.d4) * i22) + i26) / i24) << 8);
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
                                Bitmap createBitmap = Bitmap.createBitmap(iArr2, yt7.K4, yt7.K4, Bitmap.Config.ARGB_8888);
                                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 128, 128, true);
                                Bitmap extractAlpha = createScaledBitmap.extractAlpha();
                                bitmap = Bitmap.createBitmap(yt7.F2, yt7.F2, Bitmap.Config.ALPHA_8);
                                Paint paint = new Paint(1);
                                paint.setMaskFilter(new BlurMaskFilter(5.0f, BlurMaskFilter.Blur.NORMAL));
                                new Canvas(bitmap).drawBitmap(extractAlpha, 24.0f, 24.0f, paint);
                                createBitmap.recycle();
                                createScaledBitmap.recycle();
                                extractAlpha.recycle();
                                ul.e3(new azc(z0dVar, iArr2, bitmap, (byte) 5));
                                return;
                            }
                        }
                        bitmap = null;
                        ul.e3(new azc(z0dVar, iArr2, bitmap, (byte) 5));
                        return;
                    }
                    int i29 = i11 * yt7.K4;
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

    public /* synthetic */ cea(gw1 gw1Var, qd2 qd2Var, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        this.a = (byte) 3;
        this.f = gw1Var;
        this.c = qd2Var;
        this.b = z;
        this.h = str;
        this.d = userArr;
        this.e = characterStyle;
    }

    public /* synthetic */ cea(lb2 lb2Var, TLRPC.TL_channels_toggleUsername tL_channels_toggleUsername, TLObject tLObject, TLRPC.TL_username tL_username, boolean z, TLRPC.TL_error tL_error) {
        this.a = (byte) 5;
        this.c = lb2Var;
        this.e = tL_channels_toggleUsername;
        this.d = tLObject;
        this.f = tL_username;
        this.b = z;
        this.h = tL_error;
    }

    public /* synthetic */ cea(nx2 nx2Var, boolean z, ArrayList arrayList, HashMap hashMap, HashMap hashMap2, ArrayList arrayList2) {
        this.a = (byte) 6;
        this.c = nx2Var;
        this.b = z;
        this.d = arrayList;
        this.e = hashMap;
        this.f = hashMap2;
        this.h = arrayList2;
    }

    public /* synthetic */ cea(l33 l33Var, TLObject tLObject, g61 g61Var, boolean z, HashSet hashSet, TLRPC.TL_error tL_error) {
        this.a = (byte) 7;
        this.c = l33Var;
        this.d = tLObject;
        this.e = g61Var;
        this.b = z;
        this.f = hashSet;
        this.h = tL_error;
    }

    public /* synthetic */ cea(gw1 gw1Var, wd wdVar, boolean[] zArr, boolean z, k97 k97Var, TLRPC.TL_webPage tL_webPage) {
        this.a = (byte) 4;
        this.f = gw1Var;
        this.c = wdVar;
        this.d = zArr;
        this.b = z;
        this.e = k97Var;
        this.h = tL_webPage;
    }

    public /* synthetic */ cea(hs7 hs7Var, db6 db6Var, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        this.a = (byte) 13;
        this.c = hs7Var;
        this.d = db6Var;
        this.b = z;
        this.h = str;
        this.e = userArr;
        this.f = characterStyle;
    }

    public /* synthetic */ cea(KeyEvent.Callback callback, TLRPC.TL_error tL_error, Object obj, Object obj2, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.c = callback;
        this.e = tL_error;
        this.f = obj;
        this.h = obj2;
        this.b = z;
        this.d = tLObject;
    }

    public /* synthetic */ cea(Object obj, Object obj2, Object obj3, Object obj4, Serializable serializable, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = serializable;
        this.b = z;
    }

    public /* synthetic */ cea(Object obj, Object obj2, Object obj3, Object obj4, boolean z, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = z;
        this.h = obj5;
    }

    public /* synthetic */ cea(String str, String str2, boolean z, HashSet hashSet, c8 c8Var, nvb nvbVar) {
        this.a = (byte) 12;
        this.h = str;
        this.c = str2;
        this.b = z;
        this.d = hashSet;
        this.e = c8Var;
        this.f = nvbVar;
    }
}
