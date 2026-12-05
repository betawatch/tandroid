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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class rda implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ rda(s44 s44Var, bs4 bs4Var, TLObject tLObject, TLRPC.StickerSet stickerSet, TLRPC.Document document, boolean z) {
        this.a = (byte) 8;
        this.c = s44Var;
        this.e = bs4Var;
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
        lm6 lm6Var;
        lm6 lm6Var2;
        SparseIntArray sparseIntArray;
        lm6 lm6Var3;
        boolean z;
        int i;
        lm6 lm6Var4;
        ArrayList arrayList2;
        int i2;
        lm6 lm6Var5;
        long j;
        lm6 lm6Var6;
        rda rdaVar = this;
        kh7 kh7Var = (kh7) rdaVar.c;
        TLRPC.TL_messages_dialogs tL_messages_dialogs = (TLRPC.TL_messages_dialogs) rdaVar.d;
        lm6 lm6Var7 = (lm6) rdaVar.e;
        lm6 lm6Var8 = (lm6) rdaVar.f;
        LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) rdaVar.h;
        ArrayList arrayList3 = kh7Var.y;
        SparseIntArray sparseIntArray2 = kh7Var.U1;
        lm6 lm6Var9 = kh7Var.U;
        lm6 lm6Var10 = kh7Var.V;
        SparseArray sparseArray = kh7Var.X;
        ncc nccVar = kh7Var.l4;
        lm6 lm6Var11 = kh7Var.T;
        Long l = 0L;
        long j2 = 0;
        kh7Var.k4(tL_messages_dialogs.users, true);
        kh7Var.d4(tL_messages_dialogs.chats, true);
        int i3 = 0;
        while (i3 < lm6Var7.m()) {
            Long l2 = l;
            long j3 = lm6Var7.j(i3);
            if (e21.a) {
                longSparseIntArray = longSparseIntArray2;
                ef4.b("processDialogsUpdate " + j3);
            } else {
                longSparseIntArray = longSparseIntArray2;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) lm6Var7.n(i3);
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) lm6Var11.f(j3);
            ArrayList arrayList4 = arrayList3;
            ArrayList arrayList5 = (ArrayList) lm6Var8.f(dialog.id);
            boolean z2 = rdaVar.b;
            if (dialog2 == null) {
                if (e21.a) {
                    ef4.b("processDialogsUpdate dialog null");
                }
                lm6Var = lm6Var7;
                sparseIntArray2.put(dialog.folder_id, sparseIntArray2.get(dialog.folder_id, 0) + 1);
                lm6Var11.k(j3, dialog);
                lm6Var9.k(j3, arrayList5);
                if (arrayList5 == null || arrayList5.size() <= 0) {
                    lm6Var2 = lm6Var8;
                    if (z2) {
                        kh7Var.J(dialog, null, j2);
                    }
                    if (e21.a) {
                        ef4.b("processDialogsUpdate new message is null");
                    }
                } else {
                    int i4 = 0;
                    while (i4 < arrayList5.size()) {
                        e97 e97Var = (e97) arrayList5.get(i4);
                        if (e97Var != null) {
                            lm6Var6 = lm6Var8;
                            if (e97Var.k.peer_id.channel_id == j2) {
                                sparseArray.put(e97Var.f1(), e97Var);
                                kh7Var.O = Math.min(kh7Var.O, e97Var.k.date);
                                long j4 = e97Var.k.random_id;
                                if (j4 != j2) {
                                    lm6Var10.k(j4, e97Var);
                                }
                            }
                        } else {
                            lm6Var6 = lm6Var8;
                        }
                        i4++;
                        lm6Var8 = lm6Var6;
                    }
                    lm6Var2 = lm6Var8;
                    if (e21.a) {
                        ef4.b("processDialogsUpdate new message not null");
                    }
                }
                if (nccVar.v(j3)) {
                    nccVar.e(j3);
                }
                sparseIntArray = sparseIntArray2;
                lm6Var4 = lm6Var9;
                i = i3;
            } else {
                lm6Var = lm6Var7;
                lm6Var2 = lm6Var8;
                if (e21.a) {
                    ef4.b("processDialogsUpdate dialog not null");
                }
                dialog2.unread_count = dialog.unread_count;
                int i5 = dialog2.unread_mentions_count;
                int i6 = dialog.unread_mentions_count;
                sparseIntArray = sparseIntArray2;
                if (i5 != i6) {
                    dialog2.unread_mentions_count = i6;
                    lm6 lm6Var12 = lm6Var9;
                    if (kh7Var.p0.contains(Long.valueOf(dialog2.id))) {
                        lm6Var3 = lm6Var12;
                        kh7Var.getNotificationCenter().k(rt7.g1, Long.valueOf(dialog2.id), l2, Integer.valueOf(dialog2.unread_mentions_count));
                    } else {
                        lm6Var3 = lm6Var12;
                    }
                } else {
                    lm6Var3 = lm6Var9;
                }
                int i7 = dialog2.unread_reactions_count;
                int i8 = dialog.unread_reactions_count;
                if (i7 != i8) {
                    dialog2.unread_reactions_count = i8;
                    kh7Var.getNotificationCenter().k(rt7.d5, Long.valueOf(dialog2.id), l2, Integer.valueOf(dialog2.unread_reactions_count), null);
                }
                int i9 = dialog2.unread_poll_votes_count;
                int i10 = dialog.unread_poll_votes_count;
                if (i9 != i10) {
                    dialog2.unread_poll_votes_count = i10;
                    kh7Var.getNotificationCenter().k(rt7.e5, Long.valueOf(dialog2.id), l2, Integer.valueOf(dialog2.unread_poll_votes_count), null);
                }
                lm6 lm6Var13 = lm6Var3;
                ArrayList arrayList6 = (ArrayList) lm6Var13.f(j3);
                for (int i11 = 0; arrayList6 != null && i11 < arrayList6.size(); i11++) {
                    if (arrayList6.get(i11) != null && ((e97) arrayList6.get(i11)).Z) {
                        z = true;
                        break;
                    }
                }
                z = false;
                if (e21.a) {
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
                    ef4.b(sb.toString());
                    ef4.b("processDialogsUpdate oldMsgDeleted " + z);
                } else {
                    i = i3;
                }
                if (arrayList6 == null || dialog2.top_message > 0) {
                    if (!z && dialog.top_message <= dialog2.top_message) {
                        if ((arrayList6 == null) == (arrayList5 == null) && (arrayList6 == null || arrayList5 == null || arrayList6.size() == arrayList5.size())) {
                            lm6Var4 = lm6Var13;
                            if (z2 && arrayList5 == null) {
                                j = 0;
                                kh7Var.J(dialog, null, 0L);
                                if (!e21.a) {
                                    ef4.b("processDialogsUpdate new messages are null");
                                }
                                i3 = i + 1;
                                rdaVar = this;
                                j2 = j;
                                l = l2;
                                longSparseIntArray2 = longSparseIntArray;
                                arrayList3 = arrayList4;
                                lm6Var7 = lm6Var;
                                lm6Var8 = lm6Var2;
                                sparseIntArray2 = sparseIntArray;
                                lm6Var9 = lm6Var4;
                            }
                        }
                    }
                    lm6Var11.k(j3, dialog);
                    lm6Var13.k(j3, arrayList5);
                    int i12 = 0;
                    while (arrayList6 != null && i12 < arrayList6.size()) {
                        e97 e97Var2 = (e97) arrayList6.get(i12);
                        if (e97Var2 != null) {
                            i2 = i12;
                            lm6Var5 = lm6Var13;
                            if (e97Var2.k.peer_id.channel_id == 0) {
                                sparseArray.remove(e97Var2.f1());
                                long j5 = e97Var2.k.random_id;
                                if (j5 != 0) {
                                    lm6Var10.l(j5);
                                }
                            }
                        } else {
                            i2 = i12;
                            lm6Var5 = lm6Var13;
                        }
                        i12 = i2 + 1;
                        lm6Var13 = lm6Var5;
                    }
                    lm6Var4 = lm6Var13;
                    if (arrayList5 != null) {
                        int i13 = 0;
                        while (i13 < arrayList5.size()) {
                            e97 e97Var3 = (e97) arrayList5.get(i13);
                            int i14 = 0;
                            while (arrayList6 != null && i14 < arrayList6.size()) {
                                e97 e97Var4 = (e97) arrayList6.get(i14);
                                if (e97Var4 != null) {
                                    arrayList2 = arrayList6;
                                    if (e97Var4.f1() == e97Var3.f1()) {
                                        e97Var3.Z = e97Var4.Z;
                                        break;
                                    }
                                } else {
                                    arrayList2 = arrayList6;
                                }
                                i14++;
                                arrayList6 = arrayList2;
                            }
                            arrayList2 = arrayList6;
                            if (e97Var3 != null && e97Var3.k.peer_id.channel_id == 0) {
                                sparseArray.put(e97Var3.f1(), e97Var3);
                                kh7Var.O = Math.min(kh7Var.O, e97Var3.k.date);
                                long j6 = e97Var3.k.random_id;
                                if (j6 != 0) {
                                    lm6Var10.k(j6, e97Var3);
                                }
                            }
                            i13++;
                            arrayList6 = arrayList2;
                        }
                    }
                    if (nccVar.v(j3)) {
                        nccVar.e(j3);
                    }
                    if (z2) {
                        j = 0;
                        kh7Var.J(dialog, null, 0L);
                        if (!e21.a) {
                        }
                        i3 = i + 1;
                        rdaVar = this;
                        j2 = j;
                        l = l2;
                        longSparseIntArray2 = longSparseIntArray;
                        arrayList3 = arrayList4;
                        lm6Var7 = lm6Var;
                        lm6Var8 = lm6Var2;
                        sparseIntArray2 = sparseIntArray;
                        lm6Var9 = lm6Var4;
                    }
                } else {
                    if (z || kh7.E3(arrayList5) > kh7.E3(arrayList6)) {
                        lm6Var11.k(j3, dialog);
                        lm6Var13.k(j3, arrayList5);
                        for (int i15 = 0; i15 < arrayList6.size(); i15++) {
                            e97 e97Var5 = (e97) arrayList6.get(i15);
                            if (e97Var5 != null && e97Var5.k.peer_id.channel_id == 0) {
                                sparseArray.remove(e97Var5.f1());
                            }
                        }
                        if (arrayList5 != null) {
                            for (int i16 = 0; i16 < arrayList5.size(); i16++) {
                                e97 e97Var6 = (e97) arrayList5.get(i16);
                                int i17 = 0;
                                while (true) {
                                    if (i17 >= arrayList6.size()) {
                                        break;
                                    }
                                    e97 e97Var7 = (e97) arrayList6.get(i17);
                                    if (e97Var7 != null && e97Var7.f1() == e97Var6.f1()) {
                                        e97Var6.Z = e97Var7.Z;
                                        break;
                                    }
                                    i17++;
                                }
                                if (e97Var6 != null && e97Var6.k.peer_id.channel_id == 0) {
                                    sparseArray.put(e97Var6.f1(), e97Var6);
                                    kh7Var.O = Math.min(kh7Var.O, e97Var6.k.date);
                                    long j7 = e97Var6.k.random_id;
                                    if (j7 != 0) {
                                        lm6Var10.k(j7, e97Var6);
                                    }
                                }
                            }
                        }
                        for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                            long j8 = ((e97) arrayList6.get(i18)).k.random_id;
                            if (j8 != 0) {
                                lm6Var10.l(j8);
                            }
                        }
                        if (nccVar.v(j3)) {
                            nccVar.e(j3);
                        }
                    }
                    lm6Var4 = lm6Var13;
                }
            }
            j = 0;
            i3 = i + 1;
            rdaVar = this;
            j2 = j;
            l = l2;
            longSparseIntArray2 = longSparseIntArray;
            arrayList3 = arrayList4;
            lm6Var7 = lm6Var;
            lm6Var8 = lm6Var2;
            sparseIntArray2 = sparseIntArray;
            lm6Var9 = lm6Var4;
        }
        LongSparseIntArray longSparseIntArray3 = longSparseIntArray2;
        ArrayList arrayList7 = arrayList3;
        arrayList7.clear();
        int m = lm6Var11.m();
        int i19 = 0;
        while (i19 < m) {
            TLRPC.Dialog dialog3 = (TLRPC.Dialog) lm6Var11.n(i19);
            if (kh7Var.w0.h(dialog3.id) >= 0) {
                arrayList = arrayList7;
            } else {
                arrayList = arrayList7;
                arrayList.add(dialog3);
            }
            i19++;
            arrayList7 = arrayList;
        }
        kh7Var.i5(null);
        kh7Var.getNotificationCenter().k(rt7.r, new Object[0]);
        kh7Var.getNotificationsController().J(longSparseIntArray3);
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
                kea keaVar = (kea) this.c;
                TLObject tLObject = (TLObject) this.d;
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) this.e;
                bw1 bw1Var = (bw1) this.f;
                String str4 = (String) this.h;
                boolean z4 = this.b;
                if (tLObject == null) {
                    rj.n0(bw1Var, str4, false, z4);
                    return;
                }
                if (tLObject instanceof TLRPC.TL_urlAuthResultRequest) {
                    bx7.b(false, keaVar.currentAccount, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultRequest) tLObject, null, null, null, false, null);
                    return;
                } else if (tLObject instanceof TLRPC.TL_urlAuthResultAccepted) {
                    bx7.b(false, keaVar.currentAccount, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultAccepted) tLObject, null, null, null, false, null);
                    return;
                } else {
                    if (tLObject instanceof TLRPC.TL_urlAuthResultDefault) {
                        rj.n0(bw1Var, str4, false, z4);
                        return;
                    }
                    return;
                }
            case 1:
                ((CameraController) this.c).lambda$recordVideo$13(this.d, (CameraController.ICameraView) this.e, (File) this.f, this.b, (Runnable) this.h);
                return;
            case 2:
                jk1 jk1Var = (jk1) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                Activity activity = (Activity) this.h;
                boolean z5 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error == null) {
                    twoStepVerificationActivity.t0();
                    twoStepVerificationActivity.finishFragment();
                    if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueWithdrawalUrl) {
                        l11.u(jk1Var.getContext(), ((TLRPC.TL_payments_starsRevenueWithdrawalUrl) tLObject2).url);
                        if (z5) {
                            jk1Var.I(true);
                        }
                    }
                    jk1Var.K();
                    return;
                }
                if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                    if ("SRP_ID_INVALID".equals(tL_error.text)) {
                        ConnectionsManager.getInstance(jk1Var.o0).sendRequest(new TL_account.getPassword(), new wj1((Object) jk1Var, (Object) twoStepVerificationActivity, z5, (byte) 0), 8);
                        return;
                    }
                    twoStepVerificationActivity.t0();
                    twoStepVerificationActivity.finishFragment();
                    c41.e0(tL_error);
                    return;
                }
                twoStepVerificationActivity.t0();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                alertDialog$Builder.a.S = ag6.M0(2131751254, null);
                LinearLayout linearLayout = new LinearLayout(activity);
                linearLayout.setPadding(pl.M(24.0f), pl.M(2.0f), pl.M(24.0f), 0);
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                TextView textView = new TextView(activity);
                int i3 = lvb.j5;
                jwb.X(textView, i3, null);
                textView.setTextSize(1, 16.0f);
                textView.setGravity((ag6.a0 ? 5 : 3) | 48);
                textView.setText(pl.U2(ag6.M0(2131742363, null)));
                linearLayout.addView(textView, j0f.o(-1, -2));
                LinearLayout linearLayout2 = new LinearLayout(activity);
                linearLayout2.setOrientation(0);
                linearLayout.addView(linearLayout2, j0f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                ImageView imageView = new ImageView(activity);
                imageView.setImageResource(R.drawable.list_circle);
                imageView.setPadding(ag6.a0 ? pl.M(11.0f) : 0, pl.M(9.0f), ag6.a0 ? 0 : pl.M(11.0f), 0);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                jwb.s(imageView, i3, null, mode);
                TextView textView2 = new TextView(activity);
                jwb.X(textView2, i3, null);
                textView2.setTextSize(1, 16.0f);
                textView2.setGravity((ag6.a0 ? 5 : 3) | 48);
                textView2.setText(pl.U2(ag6.M0(2131751257, null)));
                if (ag6.a0) {
                    linearLayout2.addView(textView2, j0f.o(-1, -2));
                    linearLayout2.addView(imageView, j0f.r(-2, -2, 5));
                } else {
                    linearLayout2.addView(imageView, j0f.o(-2, -2));
                    linearLayout2.addView(textView2, j0f.o(-1, -2));
                }
                LinearLayout l = tg4.l(activity, 0);
                linearLayout.addView(l, j0f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                ImageView imageView2 = new ImageView(activity);
                imageView2.setImageResource(R.drawable.list_circle);
                imageView2.setPadding(ag6.a0 ? pl.M(11.0f) : 0, pl.M(9.0f), ag6.a0 ? 0 : pl.M(11.0f), 0);
                jwb.s(imageView2, i3, null, mode);
                TextView textView3 = new TextView(activity);
                jwb.X(textView3, i3, null);
                textView3.setTextSize(1, 16.0f);
                textView3.setGravity((ag6.a0 ? 5 : 3) | 48);
                textView3.setText(pl.U2(ag6.M0(2131751256, null)));
                if (ag6.a0) {
                    l.addView(textView3, j0f.o(-1, -2));
                    i = 5;
                    l.addView(imageView2, j0f.r(-2, -2, 5));
                } else {
                    i = 5;
                    l.addView(imageView2, j0f.o(-2, -2));
                    l.addView(textView3, j0f.o(-1, -2));
                }
                if ("PASSWORD_MISSING".equals(tL_error.text)) {
                    alertDialog$Builder.j(ag6.M0(2131751248, null), new nj1(jk1Var));
                    alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                } else {
                    TextView textView4 = new TextView(activity);
                    jwb.X(textView4, i3, null);
                    textView4.setTextSize(1, 16.0f);
                    io9.p(textView4, (ag6.a0 ? i : 3) | 48, null, 2131751255);
                    linearLayout.addView(textView4, j0f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                    alertDialog$Builder.g(ag6.M0(2131747505, null), null);
                }
                twoStepVerificationActivity.showDialog(alertDialog$Builder.a);
                return;
            case 3:
                ((bw1) this.f).Y8((ld2) this.c, this.b, (String) this.h, (TLRPC.User[]) this.d, (CharacterStyle) this.e);
                return;
            case 4:
                bw1 bw1Var2 = (bw1) this.f;
                qd qdVar = (qd) this.c;
                boolean[] zArr = (boolean[]) this.d;
                boolean z6 = this.b;
                e97 e97Var = (e97) this.e;
                TLRPC.TL_webPage tL_webPage = (TLRPC.TL_webPage) this.h;
                try {
                    qdVar.dismiss();
                } catch (Throwable unused) {
                }
                if (zArr[0]) {
                    return;
                }
                if (z6) {
                    bw1Var2.createArticleViewer(false).L(e97Var, tL_webPage, null, null);
                    return;
                }
                try {
                    pl.t2(e97Var, bw1Var2.getParentActivity(), bw1Var2.Da, false);
                    return;
                } catch (Exception e) {
                    ef4.g(e, true);
                    bw1Var2.F4(e97Var);
                    return;
                }
            case 5:
                gb2 gb2Var = (gb2) this.c;
                TLRPC.TL_channels_toggleUsername tL_channels_toggleUsername = (TLRPC.TL_channels_toggleUsername) this.e;
                TLObject tLObject3 = (TLObject) this.d;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.f;
                boolean z7 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                ib2 ib2Var = gb2Var.a;
                jb2 jb2Var = ib2Var.i3;
                jb2Var.Q.remove(tL_channels_toggleUsername.username);
                if (tLObject3 instanceof TLRPC.TL_boolTrue) {
                    ib2Var.F1(tL_username, !z7, false);
                } else if (tL_error2 == null || !"USERNAMES_ACTIVE_TOO_MUCH".equals(tL_error2.text)) {
                    ib2Var.F1(tL_username, z7, true);
                    jb2Var.b0();
                } else {
                    pl.e3(new re7(gb2Var, tL_username, z7, b));
                }
                jb2Var.getMessagesController().J5(tL_username.username, jb2Var.Y, tL_username.active);
                return;
            case 6:
                ix2 ix2Var = (ix2) this.c;
                boolean z8 = this.b;
                ArrayList arrayList = (ArrayList) this.d;
                HashMap hashMap = (HashMap) this.e;
                HashMap hashMap2 = (HashMap) this.f;
                ArrayList arrayList2 = (ArrayList) this.h;
                if (z8) {
                    int size = arrayList.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        TLRPC.User X1 = ix2Var.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i4)).user_id));
                        if (X1 != null && !TextUtils.isEmpty(X1.phone)) {
                            String str5 = X1.phone;
                            fx2 fx2Var = (fx2) hashMap.get(str5.substring(Math.max(0, str5.length() - 7)));
                            if (fx2Var == null) {
                                String a = fx2.a(X1.first_name, X1.last_name);
                                ArrayList arrayList3 = (ArrayList) hashMap2.get(a);
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                    hashMap2.put(a, arrayList3);
                                    arrayList2.add(a);
                                }
                                arrayList3.add(X1);
                            } else if (fx2Var.m == null) {
                                fx2Var.m = X1;
                            }
                        }
                    }
                }
                Collator u = ix2.u();
                Iterator it = hashMap2.values().iterator();
                while (it.hasNext()) {
                    Collections.sort((ArrayList) it.next(), new io0(u, b3));
                }
                Collections.sort(arrayList2, new io0(u, b2));
                pl.e3(new uw2(ix2Var, arrayList2, hashMap, hashMap2));
                return;
            case 7:
                g33 g33Var = (g33) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                b61 b61Var = (b61) this.e;
                boolean z9 = this.b;
                HashSet hashSet = (HashSet) this.f;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.h;
                if (!(tLObject4 instanceof TLRPC.Updates)) {
                    if (!(tLObject4 instanceof TL_phone.groupCall)) {
                        if (tL_error3 != null) {
                            xq8.u(g33Var.E, g33Var.H0, tL_error3, false);
                            return;
                        }
                        return;
                    }
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject4;
                    kh7.s1(g33Var.a).k4(groupcall.users, false);
                    kh7.s1(g33Var.a).d4(groupcall.chats, false);
                    if (LaunchActivity.H1 == null) {
                        g33Var.T1 = false;
                        b61Var.setLoading(false);
                        return;
                    }
                    TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                    TLRPC.GroupCall groupCall = groupcall.call;
                    tL_inputGroupCall.id = groupCall.id;
                    tL_inputGroupCall.access_hash = groupCall.access_hash;
                    g33Var.dismiss();
                    psc.g(LaunchActivity.H1, g33Var.a, tL_inputGroupCall, z9, groupcall.call, hashSet);
                    return;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject4;
                kh7.s1(g33Var.a).k4(updates.users, false);
                kh7.s1(g33Var.a).d4(updates.chats, false);
                ArrayList y0 = kh7.y0(updates, TL_update.TL_updateGroupCall.class);
                int size2 = y0.size();
                int i5 = 0;
                TLRPC.GroupCall groupCall2 = null;
                while (i5 < size2) {
                    Object obj = y0.get(i5);
                    i5++;
                    groupCall2 = ((TL_update.TL_updateGroupCall) obj).call;
                }
                Utilities.d.b(new yw2((Object) g33Var, (Object) updates, (byte) 9));
                if (groupCall2 == null || LaunchActivity.H1 == null) {
                    g33Var.T1 = false;
                    b61Var.setLoading(false);
                    return;
                }
                TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
                tL_inputGroupCall2.id = groupCall2.id;
                tL_inputGroupCall2.access_hash = groupCall2.access_hash;
                g33Var.dismiss();
                psc.g(LaunchActivity.H1, g33Var.a, tL_inputGroupCall2, z9, groupCall2, hashSet);
                return;
            case 8:
                ((s44) this.c).I((bs4) this.e, (TLObject) this.d, (TLRPC.StickerSet) this.f, (TLRPC.Document) this.h, this.b, true);
                return;
            case 9:
                je4 je4Var = (je4) this.c;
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
                    if (je4Var.a1) {
                        try {
                            GZIPInputStream gZIPInputStream = new GZIPInputStream(new FileInputStream(file5));
                            ze4.p(gZIPInputStream, je4Var.K0);
                            gZIPInputStream.close();
                            file5.delete();
                            file = je4Var.K0;
                            z = false;
                            try {
                                je4Var.a1 = false;
                            } catch (ZipException unused2) {
                                file5 = file;
                                je4Var.a1 = z;
                                if (je4Var.a1) {
                                }
                            } catch (Throwable th) {
                                th = th;
                                Typeface typeface = pl.a;
                                ef4.g(th, !((th instanceof FileNotFoundException) || (th instanceof EOFException)));
                                if (e21.a) {
                                    ef4.d("unable to ungzip temp = " + file5 + " to final = " + je4Var.L0);
                                }
                                file5 = file;
                                if (je4Var.a1) {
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
                    if (je4Var.a1) {
                        Utilities.d.b(new zd4(je4Var, (byte) 5));
                        return;
                    }
                    if (je4Var.p0 instanceof TLRPC.TL_theme) {
                        try {
                            renameTo = pl.E(file5, je4Var.L0);
                        } catch (Exception e2) {
                            ef4.g(e2, true);
                            z2 = false;
                            if (!z2) {
                                try {
                                    z2 = pl.E(file5, je4Var.L0);
                                    if (z2) {
                                    }
                                } catch (Throwable th3) {
                                    ef4.g(th3, true);
                                }
                            }
                            if (z2) {
                            }
                            Utilities.d.b(new ee4(je4Var, z10, z3 ? (byte) 1 : (byte) 0));
                            return;
                        }
                    } else {
                        try {
                            if (je4Var.c1 != null) {
                                synchronized (je4.m1) {
                                    try {
                                        je4Var.L0 = new File(je4Var.T0, je4Var.s);
                                        int i6 = 1;
                                        while (je4Var.L0.exists()) {
                                            int lastIndexOf = je4Var.s.lastIndexOf(46);
                                            je4Var.L0 = new File(je4Var.T0, lastIndexOf > 0 ? je4Var.s.substring(0, lastIndexOf) + " (" + i6 + ")" + je4Var.s.substring(lastIndexOf) : je4Var.s + " (" + i6 + ")");
                                            i6++;
                                        }
                                    } finally {
                                    }
                                }
                            }
                            renameTo = file5.renameTo(je4Var.L0);
                        } catch (Exception e3) {
                            ef4.g(e3, true);
                            z2 = false;
                            if (!z2) {
                            }
                            if (z2) {
                            }
                            Utilities.d.b(new ee4(je4Var, z10, z3 ? (byte) 1 : (byte) 0));
                            return;
                        }
                    }
                    z2 = renameTo;
                    if (!z2 && je4Var.m0 == 3) {
                        z2 = pl.E(file5, je4Var.L0);
                        if (z2) {
                            je4Var.L0.delete();
                        }
                    }
                    if (z2) {
                        je4Var.O0 = true;
                        if (je4Var.c1 != null && je4Var.L0.exists()) {
                            xe4 xe4Var = je4Var.g0;
                            ky kyVar = je4Var.c1;
                            File file6 = je4Var.L0;
                            lf4 lf4Var = xe4Var.e.d;
                            long j = kyVar.b;
                            int i7 = kyVar.c;
                            byte b4 = kyVar.d;
                            String file7 = file6 != null ? file6.toString() : null;
                            lf4Var.getClass();
                            lf4Var.i(new if4(lf4Var, j, i7, b4, file7, 0));
                        }
                    } else {
                        if (e21.a) {
                            ef4.d("unable to rename temp = " + file5 + " to final = " + je4Var.L0 + " retry = " + je4Var.m0);
                        }
                        int i8 = je4Var.m0 + 1;
                        je4Var.m0 = i8;
                        if (i8 < 3) {
                            je4Var.Y = (byte) 1;
                            Utilities.d.c(new ee4(je4Var, z10, (byte) 0), 200L);
                            return;
                        } else {
                            je4Var.L0 = file5;
                            je4Var.O0 = false;
                        }
                    }
                }
                Utilities.d.b(new ee4(je4Var, z10, z3 ? (byte) 1 : (byte) 0));
                return;
            case 10:
                n47 n47Var = (n47) this.c;
                Pair pair = (Pair) this.d;
                n47Var.b.i.w(((Integer) pair.first).intValue(), (d47) pair.second, (ue6) this.e, (rx6) this.f, (IOException) this.h, this.b);
                return;
            case 11:
                a();
                return;
            case 12:
                String str6 = (String) this.h;
                String str7 = (String) this.c;
                boolean z11 = this.b;
                HashSet hashSet2 = (HashSet) this.d;
                b8 b8Var = (b8) this.e;
                hvb hvbVar = (hvb) this.f;
                if (!TextUtils.equals(str6, str7) && (!z11 || !hashSet2.contains(str6))) {
                    z3 = false;
                }
                b8Var.setRightIcon(z3 ? R.drawable.news_menu_check : 0);
                if (z3 && b8Var.getRightIcon() != null) {
                    b8Var.getRightIcon().setColorFilter(new PorterDuffColorFilter(lvb.v0(lvb.G6, hvbVar), PorterDuff.Mode.SRC_IN));
                }
                b8Var.setPadding(pl.M(16.0f), 0, pl.M(15.0f), 0);
                return;
            case 13:
                bs7 bs7Var = (bs7) this.c;
                ya6 ya6Var = (ya6) this.d;
                boolean z12 = this.b;
                String str8 = (String) this.h;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                if (bs7Var.a.getParentActivity() != null) {
                    ny5 L = ny5.L(bs7Var.a, ya6Var);
                    d1a e4 = bs7Var.e(L);
                    if (z12 && bs7Var.a().n4.x0.f) {
                        str = null;
                        r14 = 0;
                        L.b(R.drawable.ic_gram, ag6.M0(2131742589, null), new wr7(bs7Var, str8, b2), false);
                    } else {
                        str = null;
                        r14 = 0;
                    }
                    L.b(R.drawable.msg_copy, ag6.M0(2131742744, str), new yr7(bs7Var, e4, str8, r14), r14);
                    if (z12) {
                        L.b(R.drawable.msg_search, ag6.M0(2131742462, str), new wr7(bs7Var, str8, (byte) 5), r14);
                        L.k();
                        if (userArr[r14] != null) {
                            L.j(bs7Var.a.getCurrentAccount(), userArr[r14].id, new mj7(bs7Var, userArr, (byte) 11));
                        } else {
                            L.p(13, -1, ag6.M0(2131742790, null));
                        }
                    }
                    bs7Var.h(e4, L, ya6Var, characterStyle, null);
                    return;
                }
                return;
            case 14:
                d2b d2bVar = (d2b) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                t85 t85Var = (t85) this.f;
                TwoStepVerificationActivity twoStepVerificationActivity2 = (TwoStepVerificationActivity) this.h;
                boolean z13 = this.b;
                TLObject tLObject5 = (TLObject) this.d;
                long j2 = d2bVar.O1;
                if (d2bVar.getContext() != null) {
                    if (tL_error4 != null && t85Var != null && tL_error4.text.startsWith("TMP_PASSWORD")) {
                        t85Var.a(Boolean.TRUE);
                        return;
                    }
                    if (t85Var != null) {
                        t85Var.a(Boolean.FALSE);
                    }
                    if (tL_error4 != null) {
                        d2bVar.K1(tL_error4, twoStepVerificationActivity2, z13);
                        return;
                    }
                    if (twoStepVerificationActivity2 != null) {
                        twoStepVerificationActivity2.t0();
                        twoStepVerificationActivity2.finishFragment();
                    }
                    if (tLObject5 instanceof TL_stars.starGiftWithdrawalUrl) {
                        l11.w(d2bVar.getContext(), ((TL_stars.starGiftWithdrawalUrl) tLObject5).url, false);
                        return;
                    }
                    if (!(tLObject5 instanceof TLRPC.TL_boolTrue)) {
                        if (tLObject5 instanceof TLRPC.TL_boolFalse) {
                            c41.c0("NULL_ERROR");
                            return;
                        }
                        return;
                    }
                    TL_stars.TL_starGiftUnique v1 = d2bVar.v1();
                    c D = c.D(d2bVar.a);
                    if (v1 != null) {
                        str2 = v1.gift_address;
                        str3 = v1.slug;
                    } else {
                        str2 = null;
                        str3 = null;
                    }
                    t55 t55Var = D.B;
                    pl.r(t55Var);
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
                        pl.f3(t55Var, jArr[i9]);
                    }
                    long e5 = nic.h(d2bVar.a).e();
                    o4b.v(d2bVar.a, false).M(e5);
                    if (j2 != 0 && j2 != e5) {
                        o4b.v(d2bVar.a, false).M(j2);
                    }
                    if (v1 != null && !TextUtils.isEmpty(v1.slug)) {
                        int i10 = d2bVar.a;
                        String str9 = v1.slug;
                        HashMap hashMap3 = pz7.a;
                        if (!TextUtils.isEmpty(str9)) {
                            pl.f3(new np1(i10, 0, str9, z3), pz7.c[0]);
                        }
                        pl.e3(new mza(new wua((byte) 1), v1.getDocument(), ag6.M0(2131750052, null), b3));
                    }
                    d2bVar.dismiss();
                    return;
                }
                return;
            default:
                s0d s0dVar = (s0d) this.c;
                int[] iArr = (int[]) this.d;
                int[] iArr2 = (int[]) this.e;
                int[] iArr3 = (int[]) this.f;
                int[] iArr4 = (int[]) this.h;
                boolean z14 = this.b;
                wq3 wq3Var = s2d.a;
                int i11 = 0;
                while (true) {
                    int i12 = rt7.J4;
                    if (i11 >= 288) {
                        int i13 = 0;
                        while (i13 < 288) {
                            for (int i14 = i2; i14 < 288; i14++) {
                                iArr4[i14] = iArr3[(i14 * rt7.K4) + i13];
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
                                iArr3[(i15 * rt7.K4) + i13] = s2d.b[i16];
                                i15++;
                                i12 = rt7.J4;
                                i2 = 0;
                            }
                            i13++;
                            i12 = rt7.J4;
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
                                    int i23 = ((255 - i22) * max2) / rt7.d4;
                                    int i24 = i22 + i23;
                                    int i25 = ((i21 >> 16) & rt7.d4) * i22;
                                    int i26 = i23 * rt7.d4;
                                    c = c2;
                                    i21 = ((((i21 & rt7.d4) * i22) + i26) / i24) | (i24 << 24) | (((i25 + i26) / i24) << 16) | ((((((i21 >> 8) & rt7.d4) * i22) + i26) / i24) << 8);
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
                                Bitmap createBitmap = Bitmap.createBitmap(iArr2, rt7.K4, rt7.K4, Bitmap.Config.ARGB_8888);
                                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 128, 128, true);
                                Bitmap extractAlpha = createScaledBitmap.extractAlpha();
                                bitmap = Bitmap.createBitmap(rt7.F2, rt7.F2, Bitmap.Config.ALPHA_8);
                                Paint paint = new Paint(1);
                                paint.setMaskFilter(new BlurMaskFilter(5.0f, BlurMaskFilter.Blur.NORMAL));
                                new Canvas(bitmap).drawBitmap(extractAlpha, 24.0f, 24.0f, paint);
                                createBitmap.recycle();
                                createScaledBitmap.recycle();
                                extractAlpha.recycle();
                                pl.e3(new tyc(s0dVar, iArr2, bitmap, (byte) 5));
                                return;
                            }
                        }
                        bitmap = null;
                        pl.e3(new tyc(s0dVar, iArr2, bitmap, (byte) 5));
                        return;
                    }
                    int i29 = i11 * rt7.K4;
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

    public /* synthetic */ rda(bw1 bw1Var, ld2 ld2Var, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        this.a = (byte) 3;
        this.f = bw1Var;
        this.c = ld2Var;
        this.b = z;
        this.h = str;
        this.d = userArr;
        this.e = characterStyle;
    }

    public /* synthetic */ rda(gb2 gb2Var, TLRPC.TL_channels_toggleUsername tL_channels_toggleUsername, TLObject tLObject, TLRPC.TL_username tL_username, boolean z, TLRPC.TL_error tL_error) {
        this.a = (byte) 5;
        this.c = gb2Var;
        this.e = tL_channels_toggleUsername;
        this.d = tLObject;
        this.f = tL_username;
        this.b = z;
        this.h = tL_error;
    }

    public /* synthetic */ rda(ix2 ix2Var, boolean z, ArrayList arrayList, HashMap hashMap, HashMap hashMap2, ArrayList arrayList2) {
        this.a = (byte) 6;
        this.c = ix2Var;
        this.b = z;
        this.d = arrayList;
        this.e = hashMap;
        this.f = hashMap2;
        this.h = arrayList2;
    }

    public /* synthetic */ rda(g33 g33Var, TLObject tLObject, b61 b61Var, boolean z, HashSet hashSet, TLRPC.TL_error tL_error) {
        this.a = (byte) 7;
        this.c = g33Var;
        this.d = tLObject;
        this.e = b61Var;
        this.b = z;
        this.f = hashSet;
        this.h = tL_error;
    }

    public /* synthetic */ rda(bw1 bw1Var, qd qdVar, boolean[] zArr, boolean z, e97 e97Var, TLRPC.TL_webPage tL_webPage) {
        this.a = (byte) 4;
        this.f = bw1Var;
        this.c = qdVar;
        this.d = zArr;
        this.b = z;
        this.e = e97Var;
        this.h = tL_webPage;
    }

    public /* synthetic */ rda(bs7 bs7Var, ya6 ya6Var, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        this.a = (byte) 13;
        this.c = bs7Var;
        this.d = ya6Var;
        this.b = z;
        this.h = str;
        this.e = userArr;
        this.f = characterStyle;
    }

    public /* synthetic */ rda(KeyEvent.Callback callback, TLRPC.TL_error tL_error, Object obj, Object obj2, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.c = callback;
        this.e = tL_error;
        this.f = obj;
        this.h = obj2;
        this.b = z;
        this.d = tLObject;
    }

    public /* synthetic */ rda(Object obj, Object obj2, Object obj3, Object obj4, Serializable serializable, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = serializable;
        this.b = z;
    }

    public /* synthetic */ rda(Object obj, Object obj2, Object obj3, Object obj4, boolean z, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = z;
        this.h = obj5;
    }

    public /* synthetic */ rda(String str, String str2, boolean z, HashSet hashSet, b8 b8Var, hvb hvbVar) {
        this.a = (byte) 12;
        this.h = str;
        this.c = str2;
        this.b = z;
        this.d = hashSet;
        this.e = b8Var;
        this.f = hvbVar;
    }
}
