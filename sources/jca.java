// default package

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jca implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ jca(s44 s44Var, tr4 tr4Var, TLObject tLObject, TLRPC.StickerSet stickerSet, TLRPC.Document document, boolean z) {
        this.a = (byte) 8;
        this.c = s44Var;
        this.e = tr4Var;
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
        bm6 bm6Var;
        bm6 bm6Var2;
        SparseIntArray sparseIntArray;
        bm6 bm6Var3;
        boolean z;
        int i;
        bm6 bm6Var4;
        ArrayList arrayList2;
        int i2;
        bm6 bm6Var5;
        long j;
        bm6 bm6Var6;
        jca jcaVar = this;
        ah7 ah7Var = (ah7) jcaVar.c;
        TLRPC.TL_messages_dialogs tL_messages_dialogs = (TLRPC.TL_messages_dialogs) jcaVar.d;
        bm6 bm6Var7 = (bm6) jcaVar.e;
        bm6 bm6Var8 = (bm6) jcaVar.f;
        LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) jcaVar.h;
        ArrayList arrayList3 = ah7Var.y;
        SparseIntArray sparseIntArray2 = ah7Var.U1;
        bm6 bm6Var9 = ah7Var.U;
        bm6 bm6Var10 = ah7Var.V;
        SparseArray sparseArray = ah7Var.X;
        zac zacVar = ah7Var.l4;
        bm6 bm6Var11 = ah7Var.T;
        Long l = 0L;
        long j2 = 0;
        ah7Var.k4(tL_messages_dialogs.users, true);
        ah7Var.d4(tL_messages_dialogs.chats, true);
        int i3 = 0;
        while (i3 < bm6Var7.m()) {
            Long l2 = l;
            long j3 = bm6Var7.j(i3);
            if (e21.a) {
                longSparseIntArray = longSparseIntArray2;
                ve4.b("processDialogsUpdate " + j3);
            } else {
                longSparseIntArray = longSparseIntArray2;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) bm6Var7.n(i3);
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) bm6Var11.f(j3);
            ArrayList arrayList4 = arrayList3;
            ArrayList arrayList5 = (ArrayList) bm6Var8.f(dialog.id);
            boolean z2 = jcaVar.b;
            if (dialog2 == null) {
                if (e21.a) {
                    ve4.b("processDialogsUpdate dialog null");
                }
                bm6Var = bm6Var7;
                sparseIntArray2.put(dialog.folder_id, sparseIntArray2.get(dialog.folder_id, 0) + 1);
                bm6Var11.k(j3, dialog);
                bm6Var9.k(j3, arrayList5);
                if (arrayList5 == null || arrayList5.size() <= 0) {
                    bm6Var2 = bm6Var8;
                    if (z2) {
                        ah7Var.J(dialog, null, j2);
                    }
                    if (e21.a) {
                        ve4.b("processDialogsUpdate new message is null");
                    }
                } else {
                    int i4 = 0;
                    while (i4 < arrayList5.size()) {
                        u87 u87Var = (u87) arrayList5.get(i4);
                        if (u87Var != null) {
                            bm6Var6 = bm6Var8;
                            if (u87Var.k.peer_id.channel_id == j2) {
                                sparseArray.put(u87Var.f1(), u87Var);
                                ah7Var.O = Math.min(ah7Var.O, u87Var.k.date);
                                long j4 = u87Var.k.random_id;
                                if (j4 != j2) {
                                    bm6Var10.k(j4, u87Var);
                                }
                            }
                        } else {
                            bm6Var6 = bm6Var8;
                        }
                        i4++;
                        bm6Var8 = bm6Var6;
                    }
                    bm6Var2 = bm6Var8;
                    if (e21.a) {
                        ve4.b("processDialogsUpdate new message not null");
                    }
                }
                if (zacVar.u(j3)) {
                    zacVar.d(j3);
                }
                sparseIntArray = sparseIntArray2;
                bm6Var4 = bm6Var9;
                i = i3;
            } else {
                bm6Var = bm6Var7;
                bm6Var2 = bm6Var8;
                if (e21.a) {
                    ve4.b("processDialogsUpdate dialog not null");
                }
                dialog2.unread_count = dialog.unread_count;
                int i5 = dialog2.unread_mentions_count;
                int i6 = dialog.unread_mentions_count;
                sparseIntArray = sparseIntArray2;
                if (i5 != i6) {
                    dialog2.unread_mentions_count = i6;
                    bm6 bm6Var12 = bm6Var9;
                    if (ah7Var.p0.contains(Long.valueOf(dialog2.id))) {
                        bm6Var3 = bm6Var12;
                        ah7Var.getNotificationCenter().k(es7.e1, Long.valueOf(dialog2.id), l2, Integer.valueOf(dialog2.unread_mentions_count));
                    } else {
                        bm6Var3 = bm6Var12;
                    }
                } else {
                    bm6Var3 = bm6Var9;
                }
                int i7 = dialog2.unread_reactions_count;
                int i8 = dialog.unread_reactions_count;
                if (i7 != i8) {
                    dialog2.unread_reactions_count = i8;
                    ah7Var.getNotificationCenter().k(es7.b5, Long.valueOf(dialog2.id), l2, Integer.valueOf(dialog2.unread_reactions_count), null);
                }
                int i9 = dialog2.unread_poll_votes_count;
                int i10 = dialog.unread_poll_votes_count;
                if (i9 != i10) {
                    dialog2.unread_poll_votes_count = i10;
                    ah7Var.getNotificationCenter().k(es7.c5, Long.valueOf(dialog2.id), l2, Integer.valueOf(dialog2.unread_poll_votes_count), null);
                }
                bm6 bm6Var13 = bm6Var3;
                ArrayList arrayList6 = (ArrayList) bm6Var13.f(j3);
                for (int i11 = 0; arrayList6 != null && i11 < arrayList6.size(); i11++) {
                    if (arrayList6.get(i11) != null && ((u87) arrayList6.get(i11)).Z) {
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
                    ve4.b(sb.toString());
                    ve4.b("processDialogsUpdate oldMsgDeleted " + z);
                } else {
                    i = i3;
                }
                if (arrayList6 == null || dialog2.top_message > 0) {
                    if (!z && dialog.top_message <= dialog2.top_message) {
                        if ((arrayList6 == null) == (arrayList5 == null) && (arrayList6 == null || arrayList5 == null || arrayList6.size() == arrayList5.size())) {
                            bm6Var4 = bm6Var13;
                            if (z2 && arrayList5 == null) {
                                j = 0;
                                ah7Var.J(dialog, null, 0L);
                                if (!e21.a) {
                                    ve4.b("processDialogsUpdate new messages are null");
                                }
                                i3 = i + 1;
                                jcaVar = this;
                                j2 = j;
                                l = l2;
                                longSparseIntArray2 = longSparseIntArray;
                                arrayList3 = arrayList4;
                                bm6Var7 = bm6Var;
                                bm6Var8 = bm6Var2;
                                sparseIntArray2 = sparseIntArray;
                                bm6Var9 = bm6Var4;
                            }
                        }
                    }
                    bm6Var11.k(j3, dialog);
                    bm6Var13.k(j3, arrayList5);
                    int i12 = 0;
                    while (arrayList6 != null && i12 < arrayList6.size()) {
                        u87 u87Var2 = (u87) arrayList6.get(i12);
                        if (u87Var2 != null) {
                            i2 = i12;
                            bm6Var5 = bm6Var13;
                            if (u87Var2.k.peer_id.channel_id == 0) {
                                sparseArray.remove(u87Var2.f1());
                                long j5 = u87Var2.k.random_id;
                                if (j5 != 0) {
                                    bm6Var10.l(j5);
                                }
                            }
                        } else {
                            i2 = i12;
                            bm6Var5 = bm6Var13;
                        }
                        i12 = i2 + 1;
                        bm6Var13 = bm6Var5;
                    }
                    bm6Var4 = bm6Var13;
                    if (arrayList5 != null) {
                        int i13 = 0;
                        while (i13 < arrayList5.size()) {
                            u87 u87Var3 = (u87) arrayList5.get(i13);
                            int i14 = 0;
                            while (arrayList6 != null && i14 < arrayList6.size()) {
                                u87 u87Var4 = (u87) arrayList6.get(i14);
                                if (u87Var4 != null) {
                                    arrayList2 = arrayList6;
                                    if (u87Var4.f1() == u87Var3.f1()) {
                                        u87Var3.Z = u87Var4.Z;
                                        break;
                                    }
                                } else {
                                    arrayList2 = arrayList6;
                                }
                                i14++;
                                arrayList6 = arrayList2;
                            }
                            arrayList2 = arrayList6;
                            if (u87Var3 != null && u87Var3.k.peer_id.channel_id == 0) {
                                sparseArray.put(u87Var3.f1(), u87Var3);
                                ah7Var.O = Math.min(ah7Var.O, u87Var3.k.date);
                                long j6 = u87Var3.k.random_id;
                                if (j6 != 0) {
                                    bm6Var10.k(j6, u87Var3);
                                }
                            }
                            i13++;
                            arrayList6 = arrayList2;
                        }
                    }
                    if (zacVar.u(j3)) {
                        zacVar.d(j3);
                    }
                    if (z2) {
                        j = 0;
                        ah7Var.J(dialog, null, 0L);
                        if (!e21.a) {
                        }
                        i3 = i + 1;
                        jcaVar = this;
                        j2 = j;
                        l = l2;
                        longSparseIntArray2 = longSparseIntArray;
                        arrayList3 = arrayList4;
                        bm6Var7 = bm6Var;
                        bm6Var8 = bm6Var2;
                        sparseIntArray2 = sparseIntArray;
                        bm6Var9 = bm6Var4;
                    }
                } else {
                    if (z || ah7.E3(arrayList5) > ah7.E3(arrayList6)) {
                        bm6Var11.k(j3, dialog);
                        bm6Var13.k(j3, arrayList5);
                        for (int i15 = 0; i15 < arrayList6.size(); i15++) {
                            u87 u87Var5 = (u87) arrayList6.get(i15);
                            if (u87Var5 != null && u87Var5.k.peer_id.channel_id == 0) {
                                sparseArray.remove(u87Var5.f1());
                            }
                        }
                        if (arrayList5 != null) {
                            for (int i16 = 0; i16 < arrayList5.size(); i16++) {
                                u87 u87Var6 = (u87) arrayList5.get(i16);
                                int i17 = 0;
                                while (true) {
                                    if (i17 >= arrayList6.size()) {
                                        break;
                                    }
                                    u87 u87Var7 = (u87) arrayList6.get(i17);
                                    if (u87Var7 != null && u87Var7.f1() == u87Var6.f1()) {
                                        u87Var6.Z = u87Var7.Z;
                                        break;
                                    }
                                    i17++;
                                }
                                if (u87Var6 != null && u87Var6.k.peer_id.channel_id == 0) {
                                    sparseArray.put(u87Var6.f1(), u87Var6);
                                    ah7Var.O = Math.min(ah7Var.O, u87Var6.k.date);
                                    long j7 = u87Var6.k.random_id;
                                    if (j7 != 0) {
                                        bm6Var10.k(j7, u87Var6);
                                    }
                                }
                            }
                        }
                        for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                            long j8 = ((u87) arrayList6.get(i18)).k.random_id;
                            if (j8 != 0) {
                                bm6Var10.l(j8);
                            }
                        }
                        if (zacVar.u(j3)) {
                            zacVar.d(j3);
                        }
                    }
                    bm6Var4 = bm6Var13;
                }
            }
            j = 0;
            i3 = i + 1;
            jcaVar = this;
            j2 = j;
            l = l2;
            longSparseIntArray2 = longSparseIntArray;
            arrayList3 = arrayList4;
            bm6Var7 = bm6Var;
            bm6Var8 = bm6Var2;
            sparseIntArray2 = sparseIntArray;
            bm6Var9 = bm6Var4;
        }
        LongSparseIntArray longSparseIntArray3 = longSparseIntArray2;
        ArrayList arrayList7 = arrayList3;
        arrayList7.clear();
        int m = bm6Var11.m();
        int i19 = 0;
        while (i19 < m) {
            TLRPC.Dialog dialog3 = (TLRPC.Dialog) bm6Var11.n(i19);
            if (ah7Var.w0.h(dialog3.id) >= 0) {
                arrayList = arrayList7;
            } else {
                arrayList = arrayList7;
                arrayList.add(dialog3);
            }
            i19++;
            arrayList7 = arrayList;
        }
        ah7Var.i5(null);
        ah7Var.getNotificationCenter().k(es7.r, new Object[0]);
        ah7Var.getNotificationsController().J(longSparseIntArray3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0471 A[Catch: all -> 0x0477, TRY_LEAVE, TryCatch #6 {all -> 0x0477, blocks: (B:198:0x0469, B:200:0x0471), top: B:197:0x0469 }] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0505  */
    /* JADX WARN: Type inference failed for: r15v30 */
    /* JADX WARN: Type inference failed for: r15v31, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r15v32 */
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
        ?? r15;
        String str2;
        String str3;
        Bitmap bitmap;
        char c;
        byte b = 13;
        byte b2 = 4;
        char c2 = '\b';
        byte b3 = 5;
        boolean z3 = true;
        char c3 = 1;
        char c4 = 1;
        int i2 = 0;
        switch (this.a) {
            case 0:
                dda ddaVar = (dda) this.c;
                TLObject tLObject = (TLObject) this.d;
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) this.e;
                cw1 cw1Var = (cw1) this.f;
                String str4 = (String) this.h;
                boolean z4 = this.b;
                if (tLObject == null) {
                    rj.n0(cw1Var, str4, false, z4);
                    return;
                }
                if (tLObject instanceof TLRPC.TL_urlAuthResultRequest) {
                    sv7.b(false, ddaVar.currentAccount, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultRequest) tLObject, null, null, null, false, null);
                    return;
                } else if (tLObject instanceof TLRPC.TL_urlAuthResultAccepted) {
                    sv7.b(false, ddaVar.currentAccount, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultAccepted) tLObject, null, null, null, false, null);
                    return;
                } else {
                    if (tLObject instanceof TLRPC.TL_urlAuthResultDefault) {
                        rj.n0(cw1Var, str4, false, z4);
                        return;
                    }
                    return;
                }
            case 1:
                ((CameraController) this.c).lambda$recordVideo$13(this.d, (CameraController.ICameraView) this.e, (File) this.f, this.b, (Runnable) this.h);
                return;
            case 2:
                kk1 kk1Var = (kk1) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                Activity activity = (Activity) this.h;
                boolean z5 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error == null) {
                    twoStepVerificationActivity.t0();
                    twoStepVerificationActivity.finishFragment();
                    if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueWithdrawalUrl) {
                        l11.u(kk1Var.getContext(), ((TLRPC.TL_payments_starsRevenueWithdrawalUrl) tLObject2).url);
                        if (z5) {
                            kk1Var.I(true);
                        }
                    }
                    kk1Var.K();
                    return;
                }
                if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                    if ("SRP_ID_INVALID".equals(tL_error.text)) {
                        ConnectionsManager.getInstance(kk1Var.o0).sendRequest(new TL_account.getPassword(), new xj1((Object) kk1Var, (Object) twoStepVerificationActivity, z5, (byte) 0), 8);
                        return;
                    }
                    twoStepVerificationActivity.t0();
                    twoStepVerificationActivity.finishFragment();
                    c41.e0(tL_error);
                    return;
                }
                twoStepVerificationActivity.t0();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                alertDialog$Builder.a.S = qf6.M0(2131751254, null);
                LinearLayout linearLayout = new LinearLayout(activity);
                linearLayout.setPadding(pl.M(24.0f), pl.M(2.0f), pl.M(24.0f), 0);
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                TextView textView = new TextView(activity);
                int i3 = wtb.j5;
                uub.X(textView, i3, null);
                textView.setTextSize(1, 16.0f);
                textView.setGravity((qf6.a0 ? 5 : 3) | 48);
                textView.setText(pl.U2(qf6.M0(2131742405, null)));
                linearLayout.addView(textView, sye.o(-1, -2));
                LinearLayout linearLayout2 = new LinearLayout(activity);
                linearLayout2.setOrientation(0);
                linearLayout.addView(linearLayout2, sye.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                ImageView imageView = new ImageView(activity);
                imageView.setImageResource(R.drawable.list_circle);
                imageView.setPadding(qf6.a0 ? pl.M(11.0f) : 0, pl.M(9.0f), qf6.a0 ? 0 : pl.M(11.0f), 0);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                uub.s(imageView, i3, null, mode);
                TextView textView2 = new TextView(activity);
                uub.X(textView2, i3, null);
                textView2.setTextSize(1, 16.0f);
                textView2.setGravity((qf6.a0 ? 5 : 3) | 48);
                textView2.setText(pl.U2(qf6.M0(2131751257, null)));
                if (qf6.a0) {
                    linearLayout2.addView(textView2, sye.o(-1, -2));
                    linearLayout2.addView(imageView, sye.r(-2, -2, 5));
                } else {
                    linearLayout2.addView(imageView, sye.o(-2, -2));
                    linearLayout2.addView(textView2, sye.o(-1, -2));
                }
                LinearLayout l = zt2.l(activity, 0);
                linearLayout.addView(l, sye.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                ImageView imageView2 = new ImageView(activity);
                imageView2.setImageResource(R.drawable.list_circle);
                imageView2.setPadding(qf6.a0 ? pl.M(11.0f) : 0, pl.M(9.0f), qf6.a0 ? 0 : pl.M(11.0f), 0);
                uub.s(imageView2, i3, null, mode);
                TextView textView3 = new TextView(activity);
                uub.X(textView3, i3, null);
                textView3.setTextSize(1, 16.0f);
                textView3.setGravity((qf6.a0 ? 5 : 3) | 48);
                textView3.setText(pl.U2(qf6.M0(2131751256, null)));
                if (qf6.a0) {
                    l.addView(textView3, sye.o(-1, -2));
                    i = 5;
                    l.addView(imageView2, sye.r(-2, -2, 5));
                } else {
                    i = 5;
                    l.addView(imageView2, sye.o(-2, -2));
                    l.addView(textView3, sye.o(-1, -2));
                }
                if ("PASSWORD_MISSING".equals(tL_error.text)) {
                    alertDialog$Builder.j(qf6.M0(2131751248, null), new oj1(kk1Var));
                    alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                } else {
                    TextView textView4 = new TextView(activity);
                    uub.X(textView4, i3, null);
                    textView4.setTextSize(1, 16.0f);
                    ep9.p(textView4, (qf6.a0 ? i : 3) | 48, null, 2131751255);
                    linearLayout.addView(textView4, sye.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                    alertDialog$Builder.g(qf6.M0(2131747545, null), null);
                }
                twoStepVerificationActivity.showDialog(alertDialog$Builder.a);
                return;
            case 3:
                ((cw1) this.f).Y8((md2) this.c, this.b, (String) this.h, (TLRPC.User[]) this.d, (CharacterStyle) this.e);
                return;
            case 4:
                cw1 cw1Var2 = (cw1) this.f;
                qd qdVar = (qd) this.c;
                boolean[] zArr = (boolean[]) this.d;
                boolean z6 = this.b;
                u87 u87Var = (u87) this.e;
                TLRPC.TL_webPage tL_webPage = (TLRPC.TL_webPage) this.h;
                try {
                    qdVar.dismiss();
                } catch (Throwable unused) {
                }
                if (zArr[0]) {
                    return;
                }
                if (z6) {
                    cw1Var2.createArticleViewer(false).L(u87Var, tL_webPage, null, null);
                    return;
                }
                try {
                    pl.t2(u87Var, cw1Var2.getParentActivity(), cw1Var2.Da, false);
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
                    cw1Var2.F4(u87Var);
                    return;
                }
            case 5:
                hb2 hb2Var = (hb2) this.c;
                TLRPC.TL_channels_toggleUsername tL_channels_toggleUsername = (TLRPC.TL_channels_toggleUsername) this.e;
                TLObject tLObject3 = (TLObject) this.d;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.f;
                boolean z7 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                jb2 jb2Var = hb2Var.a;
                kb2 kb2Var = jb2Var.i3;
                kb2Var.Q.remove(tL_channels_toggleUsername.username);
                if (tLObject3 instanceof TLRPC.TL_boolTrue) {
                    jb2Var.G1(tL_username, !z7, false);
                } else if (tL_error2 == null || !"USERNAMES_ACTIVE_TOO_MUCH".equals(tL_error2.text)) {
                    jb2Var.G1(tL_username, z7, true);
                    kb2Var.b0();
                } else {
                    pl.e3(new ie7(hb2Var, tL_username, z7, b));
                }
                kb2Var.getMessagesController().I5(kb2Var.Y, tL_username.username, tL_username.active);
                return;
            case 6:
                jx2 jx2Var = (jx2) this.c;
                boolean z8 = this.b;
                ArrayList arrayList = (ArrayList) this.d;
                HashMap hashMap = (HashMap) this.e;
                HashMap hashMap2 = (HashMap) this.f;
                ArrayList arrayList2 = (ArrayList) this.h;
                if (z8) {
                    int size = arrayList.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        TLRPC.User X1 = jx2Var.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i4)).user_id));
                        if (X1 != null && !TextUtils.isEmpty(X1.phone)) {
                            String str5 = X1.phone;
                            gx2 gx2Var = (gx2) hashMap.get(str5.substring(Math.max(0, str5.length() - 7)));
                            if (gx2Var == null) {
                                String a = gx2.a(X1.first_name, X1.last_name);
                                ArrayList arrayList3 = (ArrayList) hashMap2.get(a);
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                    hashMap2.put(a, arrayList3);
                                    arrayList2.add(a);
                                }
                                arrayList3.add(X1);
                            } else if (gx2Var.m == null) {
                                gx2Var.m = X1;
                            }
                        }
                    }
                }
                Collator u = jx2.u();
                Iterator it = hashMap2.values().iterator();
                while (it.hasNext()) {
                    Collections.sort((ArrayList) it.next(), new io0(u, (byte) 3));
                }
                Collections.sort(arrayList2, new io0(u, b2));
                pl.e3(new vw2(jx2Var, arrayList2, hashMap, hashMap2));
                return;
            case 7:
                h33 h33Var = (h33) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                b61 b61Var = (b61) this.e;
                boolean z9 = this.b;
                HashSet hashSet = (HashSet) this.f;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.h;
                if (!(tLObject4 instanceof TLRPC.Updates)) {
                    if (!(tLObject4 instanceof TL_phone.groupCall)) {
                        if (tL_error3 != null) {
                            op8.u(h33Var.E, h33Var.H0, tL_error3, false);
                            return;
                        }
                        return;
                    }
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject4;
                    ah7.s1(h33Var.a).k4(groupcall.users, false);
                    ah7.s1(h33Var.a).d4(groupcall.chats, false);
                    if (LaunchActivity.H1 == null) {
                        h33Var.T1 = false;
                        b61Var.setLoading(false);
                        return;
                    }
                    TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                    TLRPC.GroupCall groupCall = groupcall.call;
                    tL_inputGroupCall.id = groupCall.id;
                    tL_inputGroupCall.access_hash = groupCall.access_hash;
                    h33Var.dismiss();
                    brc.g(LaunchActivity.H1, h33Var.a, tL_inputGroupCall, z9, groupcall.call, hashSet);
                    return;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject4;
                ah7.s1(h33Var.a).k4(updates.users, false);
                ah7.s1(h33Var.a).d4(updates.chats, false);
                ArrayList y0 = ah7.y0(updates, TL_update.TL_updateGroupCall.class);
                int size2 = y0.size();
                int i5 = 0;
                TLRPC.GroupCall groupCall2 = null;
                while (i5 < size2) {
                    Object obj = y0.get(i5);
                    i5++;
                    groupCall2 = ((TL_update.TL_updateGroupCall) obj).call;
                }
                Utilities.d.b(new zw2((Object) h33Var, (Object) updates, (byte) 9));
                if (groupCall2 == null || LaunchActivity.H1 == null) {
                    h33Var.T1 = false;
                    b61Var.setLoading(false);
                    return;
                }
                TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
                tL_inputGroupCall2.id = groupCall2.id;
                tL_inputGroupCall2.access_hash = groupCall2.access_hash;
                h33Var.dismiss();
                brc.g(LaunchActivity.H1, h33Var.a, tL_inputGroupCall2, z9, groupCall2, hashSet);
                return;
            case 8:
                ((s44) this.c).J((tr4) this.e, (TLObject) this.d, (TLRPC.StickerSet) this.f, (TLRPC.Document) this.h, this.b, true);
                return;
            case 9:
                ae4 ae4Var = (ae4) this.c;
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
                    if (ae4Var.a1) {
                        try {
                            GZIPInputStream gZIPInputStream = new GZIPInputStream(new FileInputStream(file5));
                            qe4.p(gZIPInputStream, ae4Var.K0);
                            gZIPInputStream.close();
                            file5.delete();
                            file = ae4Var.K0;
                            z = false;
                            try {
                                ae4Var.a1 = false;
                            } catch (ZipException unused2) {
                                file5 = file;
                                ae4Var.a1 = z;
                                if (ae4Var.a1) {
                                }
                            } catch (Throwable th) {
                                th = th;
                                Typeface typeface = pl.a;
                                ve4.g(th, !((th instanceof FileNotFoundException) || (th instanceof EOFException)));
                                if (e21.a) {
                                    ve4.d("unable to ungzip temp = " + file5 + " to final = " + ae4Var.L0);
                                }
                                file5 = file;
                                if (ae4Var.a1) {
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
                    if (ae4Var.a1) {
                        Utilities.d.b(new qd4(ae4Var, b3));
                        return;
                    }
                    if (ae4Var.p0 instanceof TLRPC.TL_theme) {
                        try {
                            E = pl.E(file5, ae4Var.L0);
                        } catch (Exception e2) {
                            ve4.g(e2, true);
                            z2 = false;
                            if (!z2) {
                            }
                            if (z2) {
                            }
                            Utilities.d.b(new vd4(ae4Var, z10, c3 == true ? 1 : 0));
                            return;
                        }
                    } else {
                        try {
                            if (ae4Var.c1 != null) {
                                synchronized (ae4.m1) {
                                    try {
                                        ae4Var.L0 = new File(ae4Var.T0, ae4Var.s);
                                        int i6 = 1;
                                        while (ae4Var.L0.exists()) {
                                            int lastIndexOf = ae4Var.s.lastIndexOf(46);
                                            ae4Var.L0 = new File(ae4Var.T0, lastIndexOf > 0 ? ae4Var.s.substring(0, lastIndexOf) + " (" + i6 + ")" + ae4Var.s.substring(lastIndexOf) : ae4Var.s + " (" + i6 + ")");
                                            i6++;
                                        }
                                    } finally {
                                    }
                                }
                            }
                            E = file5.renameTo(ae4Var.L0);
                        } catch (Exception e3) {
                            ve4.g(e3, true);
                            z2 = false;
                            if (!z2) {
                                try {
                                    z2 = pl.E(file5, ae4Var.L0);
                                    if (z2) {
                                    }
                                } catch (Throwable th3) {
                                    ve4.g(th3, true);
                                }
                            }
                            if (z2) {
                            }
                            Utilities.d.b(new vd4(ae4Var, z10, c3 == true ? 1 : 0));
                            return;
                        }
                    }
                    z2 = E;
                    if (!z2 && ae4Var.m0 == 3) {
                        z2 = pl.E(file5, ae4Var.L0);
                        if (z2) {
                            ae4Var.L0.delete();
                        }
                    }
                    if (z2) {
                        ae4Var.O0 = true;
                        if (ae4Var.c1 != null && ae4Var.L0.exists()) {
                            oe4 oe4Var = ae4Var.g0;
                            ky kyVar = ae4Var.c1;
                            File file6 = ae4Var.L0;
                            cf4 cf4Var = oe4Var.e.d;
                            long j = kyVar.b;
                            int i7 = kyVar.c;
                            byte b4 = kyVar.d;
                            String file7 = file6 != null ? file6.toString() : null;
                            cf4Var.getClass();
                            cf4Var.i(new ze4(cf4Var, j, i7, b4, file7, 0));
                        }
                    } else {
                        if (e21.a) {
                            ve4.d("unable to rename temp = " + file5 + " to final = " + ae4Var.L0 + " retry = " + ae4Var.m0);
                        }
                        int i8 = ae4Var.m0 + 1;
                        ae4Var.m0 = i8;
                        if (i8 < 3) {
                            ae4Var.Y = (byte) 1;
                            Utilities.d.c(new vd4(ae4Var, z10, (byte) 0), 200L);
                            return;
                        } else {
                            ae4Var.L0 = file5;
                            ae4Var.O0 = false;
                        }
                    }
                }
                Utilities.d.b(new vd4(ae4Var, z10, c3 == true ? 1 : 0));
                return;
            case 10:
                d47 d47Var = (d47) this.c;
                Pair pair = (Pair) this.d;
                d47Var.b.i.w(((Integer) pair.first).intValue(), (t37) pair.second, (ke6) this.e, (hx6) this.f, (IOException) this.h, this.b);
                return;
            case 11:
                a();
                return;
            case 12:
                gr7 gr7Var = (gr7) this.c;
                oa6 oa6Var = (oa6) this.d;
                boolean z11 = this.b;
                String str6 = (String) this.h;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                if (gr7Var.a.getParentActivity() != null) {
                    dy5 L = dy5.L(gr7Var.a, oa6Var);
                    wz9 e4 = gr7Var.e(L);
                    if (z11 && gr7Var.a().n4.w0.f) {
                        str = null;
                        r15 = 0;
                        L.b(R.drawable.ic_gram, qf6.M0(2131742631, null), new br7(gr7Var, str6, b2), false);
                    } else {
                        str = null;
                        r15 = 0;
                    }
                    L.b(R.drawable.msg_copy, qf6.M0(2131742786, str), new dr7(gr7Var, e4, str6, r15), r15);
                    if (z11) {
                        L.b(R.drawable.msg_search, qf6.M0(2131742504, str), new br7(gr7Var, str6, b3), r15);
                        L.k();
                        if (userArr[r15] != null) {
                            L.j(gr7Var.a.getCurrentAccount(), userArr[r15].id, new sp7(gr7Var, userArr, b3));
                        } else {
                            L.p(13, -1, qf6.M0(2131742832, null));
                        }
                    }
                    gr7Var.h(e4, L, oa6Var, characterStyle, null);
                    return;
                }
                return;
            case 13:
                q0b q0bVar = (q0b) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                l85 l85Var = (l85) this.f;
                TwoStepVerificationActivity twoStepVerificationActivity2 = (TwoStepVerificationActivity) this.h;
                boolean z12 = this.b;
                TLObject tLObject5 = (TLObject) this.d;
                long j2 = q0bVar.O1;
                if (q0bVar.getContext() != null) {
                    if (tL_error4 != null && l85Var != null && tL_error4.text.startsWith("TMP_PASSWORD")) {
                        l85Var.a(Boolean.TRUE);
                        return;
                    }
                    if (l85Var != null) {
                        l85Var.a(Boolean.FALSE);
                    }
                    if (tL_error4 != null) {
                        q0bVar.K1(tL_error4, twoStepVerificationActivity2, z12);
                        return;
                    }
                    if (twoStepVerificationActivity2 != null) {
                        twoStepVerificationActivity2.t0();
                        twoStepVerificationActivity2.finishFragment();
                    }
                    if (tLObject5 instanceof TL_stars.starGiftWithdrawalUrl) {
                        l11.w(q0bVar.getContext(), ((TL_stars.starGiftWithdrawalUrl) tLObject5).url, false);
                        return;
                    }
                    if (!(tLObject5 instanceof TLRPC.TL_boolTrue)) {
                        if (tLObject5 instanceof TLRPC.TL_boolFalse) {
                            c41.c0("NULL_ERROR");
                            return;
                        }
                        return;
                    }
                    TL_stars.TL_starGiftUnique v1 = q0bVar.v1();
                    c D = c.D(q0bVar.a);
                    if (v1 != null) {
                        str2 = v1.gift_address;
                        str3 = v1.slug;
                    } else {
                        str2 = null;
                        str3 = null;
                    }
                    l55 l55Var = D.B;
                    pl.r(l55Var);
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
                        pl.f3(l55Var, jArr[i9]);
                    }
                    long e5 = ygc.h(q0bVar.a).e();
                    c3b.v(q0bVar.a, false).M(e5);
                    if (j2 != 0 && j2 != e5) {
                        c3b.v(q0bVar.a, false).M(j2);
                    }
                    if (v1 != null && !TextUtils.isEmpty(v1.slug)) {
                        int i10 = q0bVar.a;
                        String str7 = v1.slug;
                        HashMap hashMap3 = gy7.a;
                        if (!TextUtils.isEmpty(str7)) {
                            pl.f3(new pp1(i10, 0, str7, z3), gy7.c[0]);
                        }
                        pl.e3(new jya((Object) new sk6((byte) 29), (Object) v1.getDocument(), (Object) qf6.M0(2131750052, null), (byte) (c4 == true ? 1 : 0)));
                    }
                    q0bVar.dismiss();
                    return;
                }
                return;
            default:
                dzc dzcVar = (dzc) this.c;
                int[] iArr = (int[]) this.d;
                int[] iArr2 = (int[]) this.e;
                int[] iArr3 = (int[]) this.f;
                int[] iArr4 = (int[]) this.h;
                boolean z13 = this.b;
                wq3 wq3Var = d1d.a;
                int i11 = 0;
                while (true) {
                    int i12 = es7.J4;
                    if (i11 >= 288) {
                        int i13 = 0;
                        while (i13 < 288) {
                            for (int i14 = i2; i14 < 288; i14++) {
                                iArr4[i14] = iArr3[(i14 * es7.K4) + i13];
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
                                iArr3[(i15 * es7.K4) + i13] = d1d.b[i16];
                                i15++;
                                i2 = 0;
                                i12 = es7.J4;
                            }
                            i13++;
                            i2 = 0;
                            i12 = es7.J4;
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
                                    int i23 = ((255 - i22) * max2) / es7.d4;
                                    int i24 = i22 + i23;
                                    int i25 = ((i21 >> 16) & es7.d4) * i22;
                                    int i26 = i23 * es7.d4;
                                    c = c2;
                                    i21 = ((((i21 & es7.d4) * i22) + i26) / i24) | (i24 << 24) | (((i25 + i26) / i24) << 16) | ((((((i21 >> 8) & es7.d4) * i22) + i26) / i24) << 8);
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
                        if (z13) {
                            int i27 = 0;
                            for (int i28 = 0; i28 < 82944; i28 += 7) {
                                if ((iArr2[i28] >>> 24) > 0) {
                                    i27++;
                                }
                            }
                            if (i27 > 592) {
                                Bitmap createBitmap = Bitmap.createBitmap(iArr2, es7.K4, es7.K4, Bitmap.Config.ARGB_8888);
                                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 128, 128, true);
                                Bitmap extractAlpha = createScaledBitmap.extractAlpha();
                                bitmap = Bitmap.createBitmap(es7.F2, es7.F2, Bitmap.Config.ALPHA_8);
                                Paint paint = new Paint(1);
                                paint.setMaskFilter(new BlurMaskFilter(5.0f, BlurMaskFilter.Blur.NORMAL));
                                new Canvas(bitmap).drawBitmap(extractAlpha, 24.0f, 24.0f, paint);
                                createBitmap.recycle();
                                createScaledBitmap.recycle();
                                extractAlpha.recycle();
                                pl.e3(new lyc(dzcVar, iArr2, bitmap, (byte) 3));
                                return;
                            }
                        }
                        bitmap = null;
                        pl.e3(new lyc(dzcVar, iArr2, bitmap, (byte) 3));
                        return;
                    }
                    int i29 = i11 * es7.K4;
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

    public /* synthetic */ jca(cw1 cw1Var, md2 md2Var, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        this.a = (byte) 3;
        this.f = cw1Var;
        this.c = md2Var;
        this.b = z;
        this.h = str;
        this.d = userArr;
        this.e = characterStyle;
    }

    public /* synthetic */ jca(hb2 hb2Var, TLRPC.TL_channels_toggleUsername tL_channels_toggleUsername, TLObject tLObject, TLRPC.TL_username tL_username, boolean z, TLRPC.TL_error tL_error) {
        this.a = (byte) 5;
        this.c = hb2Var;
        this.e = tL_channels_toggleUsername;
        this.d = tLObject;
        this.f = tL_username;
        this.b = z;
        this.h = tL_error;
    }

    public /* synthetic */ jca(jx2 jx2Var, boolean z, ArrayList arrayList, HashMap hashMap, HashMap hashMap2, ArrayList arrayList2) {
        this.a = (byte) 6;
        this.c = jx2Var;
        this.b = z;
        this.d = arrayList;
        this.e = hashMap;
        this.f = hashMap2;
        this.h = arrayList2;
    }

    public /* synthetic */ jca(h33 h33Var, TLObject tLObject, b61 b61Var, boolean z, HashSet hashSet, TLRPC.TL_error tL_error) {
        this.a = (byte) 7;
        this.c = h33Var;
        this.d = tLObject;
        this.e = b61Var;
        this.b = z;
        this.f = hashSet;
        this.h = tL_error;
    }

    public /* synthetic */ jca(cw1 cw1Var, qd qdVar, boolean[] zArr, boolean z, u87 u87Var, TLRPC.TL_webPage tL_webPage) {
        this.a = (byte) 4;
        this.f = cw1Var;
        this.c = qdVar;
        this.d = zArr;
        this.b = z;
        this.e = u87Var;
        this.h = tL_webPage;
    }

    public /* synthetic */ jca(gr7 gr7Var, oa6 oa6Var, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        this.a = (byte) 12;
        this.c = gr7Var;
        this.d = oa6Var;
        this.b = z;
        this.h = str;
        this.e = userArr;
        this.f = characterStyle;
    }

    public /* synthetic */ jca(KeyEvent.Callback callback, TLRPC.TL_error tL_error, Object obj, Object obj2, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.c = callback;
        this.e = tL_error;
        this.f = obj;
        this.h = obj2;
        this.b = z;
        this.d = tLObject;
    }

    public /* synthetic */ jca(Object obj, Object obj2, Object obj3, Object obj4, Serializable serializable, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = serializable;
        this.b = z;
    }

    public /* synthetic */ jca(Object obj, Object obj2, Object obj3, Object obj4, boolean z, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = z;
        this.h = obj5;
    }
}
