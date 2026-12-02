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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jca implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ jca(r44 r44Var, sr4 sr4Var, TLObject tLObject, TLRPC.StickerSet stickerSet, TLRPC.Document document, boolean z) {
        this.a = (byte) 8;
        this.c = r44Var;
        this.e = sr4Var;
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
        am6 am6Var;
        am6 am6Var2;
        SparseIntArray sparseIntArray;
        am6 am6Var3;
        boolean z;
        int i;
        am6 am6Var4;
        ArrayList arrayList2;
        int i2;
        am6 am6Var5;
        long j;
        am6 am6Var6;
        jca jcaVar = this;
        zg7 zg7Var = (zg7) jcaVar.c;
        TLRPC.TL_messages_dialogs tL_messages_dialogs = (TLRPC.TL_messages_dialogs) jcaVar.d;
        am6 am6Var7 = (am6) jcaVar.e;
        am6 am6Var8 = (am6) jcaVar.f;
        LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) jcaVar.h;
        ArrayList arrayList3 = zg7Var.y;
        SparseIntArray sparseIntArray2 = zg7Var.S1;
        am6 am6Var9 = zg7Var.S;
        am6 am6Var10 = zg7Var.T;
        SparseArray sparseArray = zg7Var.V;
        zac zacVar = zg7Var.j4;
        am6 am6Var11 = zg7Var.R;
        Long l = 0L;
        long j2 = 0;
        zg7Var.i4(tL_messages_dialogs.users, true);
        zg7Var.b4(tL_messages_dialogs.chats, true);
        int i3 = 0;
        while (i3 < am6Var7.m()) {
            Long l2 = l;
            long j3 = am6Var7.j(i3);
            if (d21.a) {
                longSparseIntArray = longSparseIntArray2;
                ve4.b("processDialogsUpdate " + j3);
            } else {
                longSparseIntArray = longSparseIntArray2;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) am6Var7.n(i3);
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) am6Var11.f(j3);
            ArrayList arrayList4 = arrayList3;
            ArrayList arrayList5 = (ArrayList) am6Var8.f(dialog.id);
            boolean z2 = jcaVar.b;
            if (dialog2 == null) {
                if (d21.a) {
                    ve4.b("processDialogsUpdate dialog null");
                }
                am6Var = am6Var7;
                sparseIntArray2.put(dialog.folder_id, sparseIntArray2.get(dialog.folder_id, 0) + 1);
                am6Var11.k(j3, dialog);
                am6Var9.k(j3, arrayList5);
                if (arrayList5 == null || arrayList5.size() <= 0) {
                    am6Var2 = am6Var8;
                    if (z2) {
                        zg7Var.J(dialog, null, j2);
                    }
                    if (d21.a) {
                        ve4.b("processDialogsUpdate new message is null");
                    }
                } else {
                    int i4 = 0;
                    while (i4 < arrayList5.size()) {
                        t87 t87Var = (t87) arrayList5.get(i4);
                        if (t87Var != null) {
                            am6Var6 = am6Var8;
                            if (t87Var.k.peer_id.channel_id == j2) {
                                sparseArray.put(t87Var.e1(), t87Var);
                                zg7Var.O = Math.min(zg7Var.O, t87Var.k.date);
                                long j4 = t87Var.k.random_id;
                                if (j4 != j2) {
                                    am6Var10.k(j4, t87Var);
                                }
                            }
                        } else {
                            am6Var6 = am6Var8;
                        }
                        i4++;
                        am6Var8 = am6Var6;
                    }
                    am6Var2 = am6Var8;
                    if (d21.a) {
                        ve4.b("processDialogsUpdate new message not null");
                    }
                }
                if (zacVar.u(j3)) {
                    zacVar.d(j3);
                }
                sparseIntArray = sparseIntArray2;
                am6Var4 = am6Var9;
                i = i3;
            } else {
                am6Var = am6Var7;
                am6Var2 = am6Var8;
                if (d21.a) {
                    ve4.b("processDialogsUpdate dialog not null");
                }
                dialog2.unread_count = dialog.unread_count;
                int i5 = dialog2.unread_mentions_count;
                int i6 = dialog.unread_mentions_count;
                sparseIntArray = sparseIntArray2;
                if (i5 != i6) {
                    dialog2.unread_mentions_count = i6;
                    am6 am6Var12 = am6Var9;
                    if (zg7Var.n0.contains(Long.valueOf(dialog2.id))) {
                        am6Var3 = am6Var12;
                        zg7Var.getNotificationCenter().k(es7.e1, Long.valueOf(dialog2.id), l2, Integer.valueOf(dialog2.unread_mentions_count));
                    } else {
                        am6Var3 = am6Var12;
                    }
                } else {
                    am6Var3 = am6Var9;
                }
                int i7 = dialog2.unread_reactions_count;
                int i8 = dialog.unread_reactions_count;
                if (i7 != i8) {
                    dialog2.unread_reactions_count = i8;
                    zg7Var.getNotificationCenter().k(es7.b5, Long.valueOf(dialog2.id), l2, Integer.valueOf(dialog2.unread_reactions_count), null);
                }
                int i9 = dialog2.unread_poll_votes_count;
                int i10 = dialog.unread_poll_votes_count;
                if (i9 != i10) {
                    dialog2.unread_poll_votes_count = i10;
                    zg7Var.getNotificationCenter().k(es7.c5, Long.valueOf(dialog2.id), l2, Integer.valueOf(dialog2.unread_poll_votes_count), null);
                }
                am6 am6Var13 = am6Var3;
                ArrayList arrayList6 = (ArrayList) am6Var13.f(j3);
                for (int i11 = 0; arrayList6 != null && i11 < arrayList6.size(); i11++) {
                    if (arrayList6.get(i11) != null && ((t87) arrayList6.get(i11)).Z) {
                        z = true;
                        break;
                    }
                }
                z = false;
                if (d21.a) {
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
                            am6Var4 = am6Var13;
                            if (z2 && arrayList5 == null) {
                                j = 0;
                                zg7Var.J(dialog, null, 0L);
                                if (!d21.a) {
                                    ve4.b("processDialogsUpdate new messages are null");
                                }
                                i3 = i + 1;
                                jcaVar = this;
                                j2 = j;
                                l = l2;
                                longSparseIntArray2 = longSparseIntArray;
                                arrayList3 = arrayList4;
                                am6Var7 = am6Var;
                                am6Var8 = am6Var2;
                                sparseIntArray2 = sparseIntArray;
                                am6Var9 = am6Var4;
                            }
                        }
                    }
                    am6Var11.k(j3, dialog);
                    am6Var13.k(j3, arrayList5);
                    int i12 = 0;
                    while (arrayList6 != null && i12 < arrayList6.size()) {
                        t87 t87Var2 = (t87) arrayList6.get(i12);
                        if (t87Var2 != null) {
                            i2 = i12;
                            am6Var5 = am6Var13;
                            if (t87Var2.k.peer_id.channel_id == 0) {
                                sparseArray.remove(t87Var2.e1());
                                long j5 = t87Var2.k.random_id;
                                if (j5 != 0) {
                                    am6Var10.l(j5);
                                }
                            }
                        } else {
                            i2 = i12;
                            am6Var5 = am6Var13;
                        }
                        i12 = i2 + 1;
                        am6Var13 = am6Var5;
                    }
                    am6Var4 = am6Var13;
                    if (arrayList5 != null) {
                        int i13 = 0;
                        while (i13 < arrayList5.size()) {
                            t87 t87Var3 = (t87) arrayList5.get(i13);
                            int i14 = 0;
                            while (arrayList6 != null && i14 < arrayList6.size()) {
                                t87 t87Var4 = (t87) arrayList6.get(i14);
                                if (t87Var4 != null) {
                                    arrayList2 = arrayList6;
                                    if (t87Var4.e1() == t87Var3.e1()) {
                                        t87Var3.Z = t87Var4.Z;
                                        break;
                                    }
                                } else {
                                    arrayList2 = arrayList6;
                                }
                                i14++;
                                arrayList6 = arrayList2;
                            }
                            arrayList2 = arrayList6;
                            if (t87Var3 != null && t87Var3.k.peer_id.channel_id == 0) {
                                sparseArray.put(t87Var3.e1(), t87Var3);
                                zg7Var.O = Math.min(zg7Var.O, t87Var3.k.date);
                                long j6 = t87Var3.k.random_id;
                                if (j6 != 0) {
                                    am6Var10.k(j6, t87Var3);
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
                        zg7Var.J(dialog, null, 0L);
                        if (!d21.a) {
                        }
                        i3 = i + 1;
                        jcaVar = this;
                        j2 = j;
                        l = l2;
                        longSparseIntArray2 = longSparseIntArray;
                        arrayList3 = arrayList4;
                        am6Var7 = am6Var;
                        am6Var8 = am6Var2;
                        sparseIntArray2 = sparseIntArray;
                        am6Var9 = am6Var4;
                    }
                } else {
                    if (z || zg7.C3(arrayList5) > zg7.C3(arrayList6)) {
                        am6Var11.k(j3, dialog);
                        am6Var13.k(j3, arrayList5);
                        for (int i15 = 0; i15 < arrayList6.size(); i15++) {
                            t87 t87Var5 = (t87) arrayList6.get(i15);
                            if (t87Var5 != null && t87Var5.k.peer_id.channel_id == 0) {
                                sparseArray.remove(t87Var5.e1());
                            }
                        }
                        if (arrayList5 != null) {
                            for (int i16 = 0; i16 < arrayList5.size(); i16++) {
                                t87 t87Var6 = (t87) arrayList5.get(i16);
                                int i17 = 0;
                                while (true) {
                                    if (i17 >= arrayList6.size()) {
                                        break;
                                    }
                                    t87 t87Var7 = (t87) arrayList6.get(i17);
                                    if (t87Var7 != null && t87Var7.e1() == t87Var6.e1()) {
                                        t87Var6.Z = t87Var7.Z;
                                        break;
                                    }
                                    i17++;
                                }
                                if (t87Var6 != null && t87Var6.k.peer_id.channel_id == 0) {
                                    sparseArray.put(t87Var6.e1(), t87Var6);
                                    zg7Var.O = Math.min(zg7Var.O, t87Var6.k.date);
                                    long j7 = t87Var6.k.random_id;
                                    if (j7 != 0) {
                                        am6Var10.k(j7, t87Var6);
                                    }
                                }
                            }
                        }
                        for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                            long j8 = ((t87) arrayList6.get(i18)).k.random_id;
                            if (j8 != 0) {
                                am6Var10.l(j8);
                            }
                        }
                        if (zacVar.u(j3)) {
                            zacVar.d(j3);
                        }
                    }
                    am6Var4 = am6Var13;
                }
            }
            j = 0;
            i3 = i + 1;
            jcaVar = this;
            j2 = j;
            l = l2;
            longSparseIntArray2 = longSparseIntArray;
            arrayList3 = arrayList4;
            am6Var7 = am6Var;
            am6Var8 = am6Var2;
            sparseIntArray2 = sparseIntArray;
            am6Var9 = am6Var4;
        }
        LongSparseIntArray longSparseIntArray3 = longSparseIntArray2;
        ArrayList arrayList7 = arrayList3;
        arrayList7.clear();
        int m = am6Var11.m();
        int i19 = 0;
        while (i19 < m) {
            TLRPC.Dialog dialog3 = (TLRPC.Dialog) am6Var11.n(i19);
            if (zg7Var.u0.h(dialog3.id) >= 0) {
                arrayList = arrayList7;
            } else {
                arrayList = arrayList7;
                arrayList.add(dialog3);
            }
            i19++;
            arrayList7 = arrayList;
        }
        zg7Var.g5(null);
        zg7Var.getNotificationCenter().k(es7.r, new Object[0]);
        zg7Var.getNotificationsController().J(longSparseIntArray3);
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
                bw1 bw1Var = (bw1) this.f;
                String str4 = (String) this.h;
                boolean z4 = this.b;
                if (tLObject == null) {
                    qj.n0(bw1Var, str4, false, z4);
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
                        qj.n0(bw1Var, str4, false, z4);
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
                        k11.u(jk1Var.getContext(), ((TLRPC.TL_payments_starsRevenueWithdrawalUrl) tLObject2).url);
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
                    b41.e0(tL_error);
                    return;
                }
                twoStepVerificationActivity.t0();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                alertDialog$Builder.a.S = pf6.M0(2131751254, null);
                LinearLayout linearLayout = new LinearLayout(activity);
                linearLayout.setPadding(ol.M(24.0f), ol.M(2.0f), ol.M(24.0f), 0);
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                TextView textView = new TextView(activity);
                int i3 = xtb.j5;
                vub.X(textView, i3, null);
                textView.setTextSize(1, 16.0f);
                textView.setGravity((pf6.a0 ? 5 : 3) | 48);
                textView.setText(ol.T2(pf6.M0(2131742408, null)));
                linearLayout.addView(textView, tye.o(-1, -2));
                LinearLayout linearLayout2 = new LinearLayout(activity);
                linearLayout2.setOrientation(0);
                linearLayout.addView(linearLayout2, tye.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                ImageView imageView = new ImageView(activity);
                imageView.setImageResource(R.drawable.list_circle);
                imageView.setPadding(pf6.a0 ? ol.M(11.0f) : 0, ol.M(9.0f), pf6.a0 ? 0 : ol.M(11.0f), 0);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                vub.s(imageView, i3, null, mode);
                TextView textView2 = new TextView(activity);
                vub.X(textView2, i3, null);
                textView2.setTextSize(1, 16.0f);
                textView2.setGravity((pf6.a0 ? 5 : 3) | 48);
                textView2.setText(ol.T2(pf6.M0(2131751257, null)));
                if (pf6.a0) {
                    linearLayout2.addView(textView2, tye.o(-1, -2));
                    linearLayout2.addView(imageView, tye.r(-2, -2, 5));
                } else {
                    linearLayout2.addView(imageView, tye.o(-2, -2));
                    linearLayout2.addView(textView2, tye.o(-1, -2));
                }
                LinearLayout m = wt2.m(activity, 0);
                linearLayout.addView(m, tye.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                ImageView imageView2 = new ImageView(activity);
                imageView2.setImageResource(R.drawable.list_circle);
                imageView2.setPadding(pf6.a0 ? ol.M(11.0f) : 0, ol.M(9.0f), pf6.a0 ? 0 : ol.M(11.0f), 0);
                vub.s(imageView2, i3, null, mode);
                TextView textView3 = new TextView(activity);
                vub.X(textView3, i3, null);
                textView3.setTextSize(1, 16.0f);
                textView3.setGravity((pf6.a0 ? 5 : 3) | 48);
                textView3.setText(ol.T2(pf6.M0(2131751256, null)));
                if (pf6.a0) {
                    m.addView(textView3, tye.o(-1, -2));
                    i = 5;
                    m.addView(imageView2, tye.r(-2, -2, 5));
                } else {
                    i = 5;
                    m.addView(imageView2, tye.o(-2, -2));
                    m.addView(textView3, tye.o(-1, -2));
                }
                if ("PASSWORD_MISSING".equals(tL_error.text)) {
                    alertDialog$Builder.j(pf6.M0(2131751248, null), new nj1(jk1Var));
                    alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                } else {
                    TextView textView4 = new TextView(activity);
                    vub.X(textView4, i3, null);
                    textView4.setTextSize(1, 16.0f);
                    dn9.q(textView4, (pf6.a0 ? i : 3) | 48, null, 2131751255);
                    linearLayout.addView(textView4, tye.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                    alertDialog$Builder.g(pf6.M0(2131747545, null), null);
                }
                twoStepVerificationActivity.showDialog(alertDialog$Builder.a);
                return;
            case 3:
                ((bw1) this.f).Y8((ld2) this.c, this.b, (String) this.h, (TLRPC.User[]) this.d, (CharacterStyle) this.e);
                return;
            case 4:
                bw1 bw1Var2 = (bw1) this.f;
                pd pdVar = (pd) this.c;
                boolean[] zArr = (boolean[]) this.d;
                boolean z6 = this.b;
                t87 t87Var = (t87) this.e;
                TLRPC.TL_webPage tL_webPage = (TLRPC.TL_webPage) this.h;
                try {
                    pdVar.dismiss();
                } catch (Throwable unused) {
                }
                if (zArr[0]) {
                    return;
                }
                if (z6) {
                    bw1Var2.createArticleViewer(false).L(t87Var, tL_webPage, null, null);
                    return;
                }
                try {
                    ol.s2(t87Var, bw1Var2.getParentActivity(), bw1Var2.Da, false);
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
                    bw1Var2.F4(t87Var);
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
                    ib2Var.G1(tL_username, !z7, false);
                } else if (tL_error2 == null || !"USERNAMES_ACTIVE_TOO_MUCH".equals(tL_error2.text)) {
                    ib2Var.G1(tL_username, z7, true);
                    jb2Var.b0();
                } else {
                    ol.d3(new de7(gb2Var, tL_username, z7, b));
                }
                jb2Var.getMessagesController().G5(jb2Var.Y, tL_username.username, tL_username.active);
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
                    Collections.sort((ArrayList) it.next(), new ho0(u, (byte) 3));
                }
                Collections.sort(arrayList2, new ho0(u, b2));
                ol.d3(new uw2(ix2Var, arrayList2, hashMap, hashMap2));
                return;
            case 7:
                g33 g33Var = (g33) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                a61 a61Var = (a61) this.e;
                boolean z9 = this.b;
                HashSet hashSet = (HashSet) this.f;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.h;
                if (!(tLObject4 instanceof TLRPC.Updates)) {
                    if (!(tLObject4 instanceof TL_phone.groupCall)) {
                        if (tL_error3 != null) {
                            op8.u(g33Var.E, g33Var.H0, tL_error3, false);
                            return;
                        }
                        return;
                    }
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject4;
                    zg7.s1(g33Var.a).i4(groupcall.users, false);
                    zg7.s1(g33Var.a).b4(groupcall.chats, false);
                    if (LaunchActivity.H1 == null) {
                        g33Var.T1 = false;
                        a61Var.setLoading(false);
                        return;
                    }
                    TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                    TLRPC.GroupCall groupCall = groupcall.call;
                    tL_inputGroupCall.id = groupCall.id;
                    tL_inputGroupCall.access_hash = groupCall.access_hash;
                    g33Var.dismiss();
                    brc.g(LaunchActivity.H1, g33Var.a, tL_inputGroupCall, z9, groupcall.call, hashSet);
                    return;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject4;
                zg7.s1(g33Var.a).i4(updates.users, false);
                zg7.s1(g33Var.a).b4(updates.chats, false);
                ArrayList y0 = zg7.y0(updates, TL_update.TL_updateGroupCall.class);
                int size2 = y0.size();
                int i5 = 0;
                TLRPC.GroupCall groupCall2 = null;
                while (i5 < size2) {
                    Object obj = y0.get(i5);
                    i5++;
                    groupCall2 = ((TL_update.TL_updateGroupCall) obj).call;
                }
                Utilities.d.c(new yw2((Object) g33Var, (Object) updates, (byte) 9));
                if (groupCall2 == null || LaunchActivity.H1 == null) {
                    g33Var.T1 = false;
                    a61Var.setLoading(false);
                    return;
                }
                TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
                tL_inputGroupCall2.id = groupCall2.id;
                tL_inputGroupCall2.access_hash = groupCall2.access_hash;
                g33Var.dismiss();
                brc.g(LaunchActivity.H1, g33Var.a, tL_inputGroupCall2, z9, groupCall2, hashSet);
                return;
            case 8:
                ((r44) this.c).J((sr4) this.e, (TLObject) this.d, (TLRPC.StickerSet) this.f, (TLRPC.Document) this.h, this.b, true);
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
                                Typeface typeface = ol.a;
                                ve4.g(th, !((th instanceof FileNotFoundException) || (th instanceof EOFException)));
                                if (d21.a) {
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
                        Utilities.d.c(new qd4(ae4Var, b3));
                        return;
                    }
                    if (ae4Var.p0 instanceof TLRPC.TL_theme) {
                        try {
                            E = ol.E(file5, ae4Var.L0);
                        } catch (Exception e2) {
                            ve4.g(e2, true);
                            z2 = false;
                            if (!z2) {
                            }
                            if (z2) {
                            }
                            Utilities.d.c(new vd4(ae4Var, z10, c3 == true ? 1 : 0));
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
                                    z2 = ol.E(file5, ae4Var.L0);
                                    if (z2) {
                                    }
                                } catch (Throwable th3) {
                                    ve4.g(th3, true);
                                }
                            }
                            if (z2) {
                            }
                            Utilities.d.c(new vd4(ae4Var, z10, c3 == true ? 1 : 0));
                            return;
                        }
                    }
                    z2 = E;
                    if (!z2 && ae4Var.m0 == 3) {
                        z2 = ol.E(file5, ae4Var.L0);
                        if (z2) {
                            ae4Var.L0.delete();
                        }
                    }
                    if (z2) {
                        ae4Var.O0 = true;
                        if (ae4Var.c1 != null && ae4Var.L0.exists()) {
                            oe4 oe4Var = ae4Var.g0;
                            jy jyVar = ae4Var.c1;
                            File file6 = ae4Var.L0;
                            bf4 bf4Var = oe4Var.e.d;
                            long j = jyVar.b;
                            int i7 = jyVar.c;
                            byte b4 = jyVar.d;
                            String file7 = file6 != null ? file6.toString() : null;
                            bf4Var.getClass();
                            bf4Var.h(new ze4(bf4Var, j, i7, b4, file7, 0));
                        }
                    } else {
                        if (d21.a) {
                            ve4.d("unable to rename temp = " + file5 + " to final = " + ae4Var.L0 + " retry = " + ae4Var.m0);
                        }
                        int i8 = ae4Var.m0 + 1;
                        ae4Var.m0 = i8;
                        if (i8 < 3) {
                            ae4Var.Y = (byte) 1;
                            Utilities.d.d(new vd4(ae4Var, z10, (byte) 0), 200L);
                            return;
                        } else {
                            ae4Var.L0 = file5;
                            ae4Var.O0 = false;
                        }
                    }
                }
                Utilities.d.c(new vd4(ae4Var, z10, c3 == true ? 1 : 0));
                return;
            case 10:
                c47 c47Var = (c47) this.c;
                Pair pair = (Pair) this.d;
                c47Var.b.i.w(((Integer) pair.first).intValue(), (s37) pair.second, (je6) this.e, (gx6) this.f, (IOException) this.h, this.b);
                return;
            case 11:
                a();
                return;
            case 12:
                gr7 gr7Var = (gr7) this.c;
                na6 na6Var = (na6) this.d;
                boolean z11 = this.b;
                String str6 = (String) this.h;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                if (gr7Var.a.getParentActivity() != null) {
                    cy5 L = cy5.L(gr7Var.a, na6Var);
                    wz9 e4 = gr7Var.e(L);
                    if (z11 && gr7Var.a().l4.v0.f) {
                        str = null;
                        r15 = 0;
                        L.b(R.drawable.ic_gram, pf6.M0(2131742634, null), new br7(gr7Var, str6, b2), false);
                    } else {
                        str = null;
                        r15 = 0;
                    }
                    L.b(R.drawable.msg_copy, pf6.M0(2131742789, str), new dr7(gr7Var, e4, str6, r15), r15);
                    if (z11) {
                        L.b(R.drawable.msg_search, pf6.M0(2131742507, str), new br7(gr7Var, str6, b3), r15);
                        L.k();
                        if (userArr[r15] != null) {
                            L.j(gr7Var.a.getCurrentAccount(), userArr[r15].id, new sp7(gr7Var, userArr, b3));
                        } else {
                            L.p(13, -1, pf6.M0(2131742835, null));
                        }
                    }
                    gr7Var.h(e4, L, na6Var, characterStyle, null);
                    return;
                }
                return;
            case 13:
                q0b q0bVar = (q0b) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                k85 k85Var = (k85) this.f;
                TwoStepVerificationActivity twoStepVerificationActivity2 = (TwoStepVerificationActivity) this.h;
                boolean z12 = this.b;
                TLObject tLObject5 = (TLObject) this.d;
                long j2 = q0bVar.O1;
                if (q0bVar.getContext() != null) {
                    if (tL_error4 != null && k85Var != null && tL_error4.text.startsWith("TMP_PASSWORD")) {
                        k85Var.a(Boolean.TRUE);
                        return;
                    }
                    if (k85Var != null) {
                        k85Var.a(Boolean.FALSE);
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
                        k11.w(q0bVar.getContext(), ((TL_stars.starGiftWithdrawalUrl) tLObject5).url, false);
                        return;
                    }
                    if (!(tLObject5 instanceof TLRPC.TL_boolTrue)) {
                        if (tLObject5 instanceof TLRPC.TL_boolFalse) {
                            b41.c0("NULL_ERROR");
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
                    k55 k55Var = D.B;
                    ol.r(k55Var);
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
                        ol.e3(k55Var, jArr[i9]);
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
                            ol.e3(new op1(i10, 0, str7, z3), gy7.c[0]);
                        }
                        ol.d3(new jya((Object) new rk6((byte) 29), (Object) v1.getDocument(), (Object) pf6.M0(2131750052, null), (byte) (c4 == true ? 1 : 0)));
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
                vq3 vq3Var = d1d.a;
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
                                ol.d3(new lyc(dzcVar, iArr2, bitmap, (byte) 3));
                                return;
                            }
                        }
                        bitmap = null;
                        ol.d3(new lyc(dzcVar, iArr2, bitmap, (byte) 3));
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

    public /* synthetic */ jca(bw1 bw1Var, ld2 ld2Var, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        this.a = (byte) 3;
        this.f = bw1Var;
        this.c = ld2Var;
        this.b = z;
        this.h = str;
        this.d = userArr;
        this.e = characterStyle;
    }

    public /* synthetic */ jca(gb2 gb2Var, TLRPC.TL_channels_toggleUsername tL_channels_toggleUsername, TLObject tLObject, TLRPC.TL_username tL_username, boolean z, TLRPC.TL_error tL_error) {
        this.a = (byte) 5;
        this.c = gb2Var;
        this.e = tL_channels_toggleUsername;
        this.d = tLObject;
        this.f = tL_username;
        this.b = z;
        this.h = tL_error;
    }

    public /* synthetic */ jca(ix2 ix2Var, boolean z, ArrayList arrayList, HashMap hashMap, HashMap hashMap2, ArrayList arrayList2) {
        this.a = (byte) 6;
        this.c = ix2Var;
        this.b = z;
        this.d = arrayList;
        this.e = hashMap;
        this.f = hashMap2;
        this.h = arrayList2;
    }

    public /* synthetic */ jca(g33 g33Var, TLObject tLObject, a61 a61Var, boolean z, HashSet hashSet, TLRPC.TL_error tL_error) {
        this.a = (byte) 7;
        this.c = g33Var;
        this.d = tLObject;
        this.e = a61Var;
        this.b = z;
        this.f = hashSet;
        this.h = tL_error;
    }

    public /* synthetic */ jca(bw1 bw1Var, pd pdVar, boolean[] zArr, boolean z, t87 t87Var, TLRPC.TL_webPage tL_webPage) {
        this.a = (byte) 4;
        this.f = bw1Var;
        this.c = pdVar;
        this.d = zArr;
        this.b = z;
        this.e = t87Var;
        this.h = tL_webPage;
    }

    public /* synthetic */ jca(gr7 gr7Var, na6 na6Var, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        this.a = (byte) 12;
        this.c = gr7Var;
        this.d = na6Var;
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
