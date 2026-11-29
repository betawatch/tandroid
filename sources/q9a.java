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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q9a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ q9a(t34 t34Var, cq4 cq4Var, TLObject tLObject, TLRPC.StickerSet stickerSet, TLRPC.Document document, boolean z) {
        this.a = (byte) 8;
        this.c = t34Var;
        this.e = cq4Var;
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
        zj6 zj6Var;
        zj6 zj6Var2;
        SparseIntArray sparseIntArray;
        zj6 zj6Var3;
        boolean z;
        int i;
        zj6 zj6Var4;
        ArrayList arrayList2;
        int i2;
        zj6 zj6Var5;
        long j;
        zj6 zj6Var6;
        q9a q9aVar = this;
        ye7 ye7Var = (ye7) q9aVar.c;
        TLRPC.TL_messages_dialogs tL_messages_dialogs = (TLRPC.TL_messages_dialogs) q9aVar.d;
        zj6 zj6Var7 = (zj6) q9aVar.e;
        zj6 zj6Var8 = (zj6) q9aVar.f;
        LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) q9aVar.h;
        ArrayList arrayList3 = ye7Var.y;
        SparseIntArray sparseIntArray2 = ye7Var.S1;
        zj6 zj6Var9 = ye7Var.S;
        zj6 zj6Var10 = ye7Var.T;
        SparseArray sparseArray = ye7Var.V;
        b8c b8cVar = ye7Var.j4;
        zj6 zj6Var11 = ye7Var.R;
        Long l = 0L;
        long j2 = 0;
        ye7Var.k4(tL_messages_dialogs.users, true);
        ye7Var.d4(tL_messages_dialogs.chats, true);
        int i3 = 0;
        while (i3 < zj6Var7.m()) {
            Long l2 = l;
            long j3 = zj6Var7.j(i3);
            if (f21.a) {
                longSparseIntArray = longSparseIntArray2;
                fd4.b("processDialogsUpdate " + j3);
            } else {
                longSparseIntArray = longSparseIntArray2;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) zj6Var7.n(i3);
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) zj6Var11.f(j3);
            ArrayList arrayList4 = arrayList3;
            ArrayList arrayList5 = (ArrayList) zj6Var8.f(dialog.id);
            boolean z2 = q9aVar.b;
            if (dialog2 == null) {
                if (f21.a) {
                    fd4.b("processDialogsUpdate dialog null");
                }
                zj6Var = zj6Var7;
                sparseIntArray2.put(dialog.folder_id, sparseIntArray2.get(dialog.folder_id, 0) + 1);
                zj6Var11.k(j3, dialog);
                zj6Var9.k(j3, arrayList5);
                if (arrayList5 == null || arrayList5.size() <= 0) {
                    zj6Var2 = zj6Var8;
                    if (z2) {
                        ye7Var.J(dialog, null, j2);
                    }
                    if (f21.a) {
                        fd4.b("processDialogsUpdate new message is null");
                    }
                } else {
                    int i4 = 0;
                    while (i4 < arrayList5.size()) {
                        s67 s67Var = (s67) arrayList5.get(i4);
                        if (s67Var != null) {
                            zj6Var6 = zj6Var8;
                            if (s67Var.k.peer_id.channel_id == j2) {
                                sparseArray.put(s67Var.e1(), s67Var);
                                ye7Var.O = Math.min(ye7Var.O, s67Var.k.date);
                                long j4 = s67Var.k.random_id;
                                if (j4 != j2) {
                                    zj6Var10.k(j4, s67Var);
                                }
                            }
                        } else {
                            zj6Var6 = zj6Var8;
                        }
                        i4++;
                        zj6Var8 = zj6Var6;
                    }
                    zj6Var2 = zj6Var8;
                    if (f21.a) {
                        fd4.b("processDialogsUpdate new message not null");
                    }
                }
                if (b8cVar.u(j3)) {
                    b8cVar.d(j3);
                }
                sparseIntArray = sparseIntArray2;
                zj6Var4 = zj6Var9;
                i = i3;
            } else {
                zj6Var = zj6Var7;
                zj6Var2 = zj6Var8;
                if (f21.a) {
                    fd4.b("processDialogsUpdate dialog not null");
                }
                dialog2.unread_count = dialog.unread_count;
                int i5 = dialog2.unread_mentions_count;
                int i6 = dialog.unread_mentions_count;
                sparseIntArray = sparseIntArray2;
                if (i5 != i6) {
                    dialog2.unread_mentions_count = i6;
                    zj6 zj6Var12 = zj6Var9;
                    if (ye7Var.n0.contains(Long.valueOf(dialog2.id))) {
                        zj6Var3 = zj6Var12;
                        ye7Var.getNotificationCenter().k(op7.e1, Long.valueOf(dialog2.id), l2, Integer.valueOf(dialog2.unread_mentions_count));
                    } else {
                        zj6Var3 = zj6Var12;
                    }
                } else {
                    zj6Var3 = zj6Var9;
                }
                int i7 = dialog2.unread_reactions_count;
                int i8 = dialog.unread_reactions_count;
                if (i7 != i8) {
                    dialog2.unread_reactions_count = i8;
                    ye7Var.getNotificationCenter().k(op7.b5, Long.valueOf(dialog2.id), l2, Integer.valueOf(dialog2.unread_reactions_count), null);
                }
                int i9 = dialog2.unread_poll_votes_count;
                int i10 = dialog.unread_poll_votes_count;
                if (i9 != i10) {
                    dialog2.unread_poll_votes_count = i10;
                    ye7Var.getNotificationCenter().k(op7.c5, Long.valueOf(dialog2.id), l2, Integer.valueOf(dialog2.unread_poll_votes_count), null);
                }
                zj6 zj6Var13 = zj6Var3;
                ArrayList arrayList6 = (ArrayList) zj6Var13.f(j3);
                for (int i11 = 0; arrayList6 != null && i11 < arrayList6.size(); i11++) {
                    if (arrayList6.get(i11) != null && ((s67) arrayList6.get(i11)).Z) {
                        z = true;
                        break;
                    }
                }
                z = false;
                if (f21.a) {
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
                    fd4.b(sb.toString());
                    fd4.b("processDialogsUpdate oldMsgDeleted " + z);
                } else {
                    i = i3;
                }
                if (arrayList6 == null || dialog2.top_message > 0) {
                    if (!z && dialog.top_message <= dialog2.top_message) {
                        if ((arrayList6 == null) == (arrayList5 == null) && (arrayList6 == null || arrayList5 == null || arrayList6.size() == arrayList5.size())) {
                            zj6Var4 = zj6Var13;
                            if (z2 && arrayList5 == null) {
                                j = 0;
                                ye7Var.J(dialog, null, 0L);
                                if (!f21.a) {
                                    fd4.b("processDialogsUpdate new messages are null");
                                }
                                i3 = i + 1;
                                q9aVar = this;
                                j2 = j;
                                l = l2;
                                longSparseIntArray2 = longSparseIntArray;
                                arrayList3 = arrayList4;
                                zj6Var7 = zj6Var;
                                zj6Var8 = zj6Var2;
                                sparseIntArray2 = sparseIntArray;
                                zj6Var9 = zj6Var4;
                            }
                        }
                    }
                    zj6Var11.k(j3, dialog);
                    zj6Var13.k(j3, arrayList5);
                    int i12 = 0;
                    while (arrayList6 != null && i12 < arrayList6.size()) {
                        s67 s67Var2 = (s67) arrayList6.get(i12);
                        if (s67Var2 != null) {
                            i2 = i12;
                            zj6Var5 = zj6Var13;
                            if (s67Var2.k.peer_id.channel_id == 0) {
                                sparseArray.remove(s67Var2.e1());
                                long j5 = s67Var2.k.random_id;
                                if (j5 != 0) {
                                    zj6Var10.l(j5);
                                }
                            }
                        } else {
                            i2 = i12;
                            zj6Var5 = zj6Var13;
                        }
                        i12 = i2 + 1;
                        zj6Var13 = zj6Var5;
                    }
                    zj6Var4 = zj6Var13;
                    if (arrayList5 != null) {
                        int i13 = 0;
                        while (i13 < arrayList5.size()) {
                            s67 s67Var3 = (s67) arrayList5.get(i13);
                            int i14 = 0;
                            while (arrayList6 != null && i14 < arrayList6.size()) {
                                s67 s67Var4 = (s67) arrayList6.get(i14);
                                if (s67Var4 != null) {
                                    arrayList2 = arrayList6;
                                    if (s67Var4.e1() == s67Var3.e1()) {
                                        s67Var3.Z = s67Var4.Z;
                                        break;
                                    }
                                } else {
                                    arrayList2 = arrayList6;
                                }
                                i14++;
                                arrayList6 = arrayList2;
                            }
                            arrayList2 = arrayList6;
                            if (s67Var3 != null && s67Var3.k.peer_id.channel_id == 0) {
                                sparseArray.put(s67Var3.e1(), s67Var3);
                                ye7Var.O = Math.min(ye7Var.O, s67Var3.k.date);
                                long j6 = s67Var3.k.random_id;
                                if (j6 != 0) {
                                    zj6Var10.k(j6, s67Var3);
                                }
                            }
                            i13++;
                            arrayList6 = arrayList2;
                        }
                    }
                    if (b8cVar.u(j3)) {
                        b8cVar.d(j3);
                    }
                    if (z2) {
                        j = 0;
                        ye7Var.J(dialog, null, 0L);
                        if (!f21.a) {
                        }
                        i3 = i + 1;
                        q9aVar = this;
                        j2 = j;
                        l = l2;
                        longSparseIntArray2 = longSparseIntArray;
                        arrayList3 = arrayList4;
                        zj6Var7 = zj6Var;
                        zj6Var8 = zj6Var2;
                        sparseIntArray2 = sparseIntArray;
                        zj6Var9 = zj6Var4;
                    }
                } else {
                    if (z || ye7.E3(arrayList5) > ye7.E3(arrayList6)) {
                        zj6Var11.k(j3, dialog);
                        zj6Var13.k(j3, arrayList5);
                        for (int i15 = 0; i15 < arrayList6.size(); i15++) {
                            s67 s67Var5 = (s67) arrayList6.get(i15);
                            if (s67Var5 != null && s67Var5.k.peer_id.channel_id == 0) {
                                sparseArray.remove(s67Var5.e1());
                            }
                        }
                        if (arrayList5 != null) {
                            for (int i16 = 0; i16 < arrayList5.size(); i16++) {
                                s67 s67Var6 = (s67) arrayList5.get(i16);
                                int i17 = 0;
                                while (true) {
                                    if (i17 >= arrayList6.size()) {
                                        break;
                                    }
                                    s67 s67Var7 = (s67) arrayList6.get(i17);
                                    if (s67Var7 != null && s67Var7.e1() == s67Var6.e1()) {
                                        s67Var6.Z = s67Var7.Z;
                                        break;
                                    }
                                    i17++;
                                }
                                if (s67Var6 != null && s67Var6.k.peer_id.channel_id == 0) {
                                    sparseArray.put(s67Var6.e1(), s67Var6);
                                    ye7Var.O = Math.min(ye7Var.O, s67Var6.k.date);
                                    long j7 = s67Var6.k.random_id;
                                    if (j7 != 0) {
                                        zj6Var10.k(j7, s67Var6);
                                    }
                                }
                            }
                        }
                        for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                            long j8 = ((s67) arrayList6.get(i18)).k.random_id;
                            if (j8 != 0) {
                                zj6Var10.l(j8);
                            }
                        }
                        if (b8cVar.u(j3)) {
                            b8cVar.d(j3);
                        }
                    }
                    zj6Var4 = zj6Var13;
                }
            }
            j = 0;
            i3 = i + 1;
            q9aVar = this;
            j2 = j;
            l = l2;
            longSparseIntArray2 = longSparseIntArray;
            arrayList3 = arrayList4;
            zj6Var7 = zj6Var;
            zj6Var8 = zj6Var2;
            sparseIntArray2 = sparseIntArray;
            zj6Var9 = zj6Var4;
        }
        LongSparseIntArray longSparseIntArray3 = longSparseIntArray2;
        ArrayList arrayList7 = arrayList3;
        arrayList7.clear();
        int m = zj6Var11.m();
        int i19 = 0;
        while (i19 < m) {
            TLRPC.Dialog dialog3 = (TLRPC.Dialog) zj6Var11.n(i19);
            if (ye7Var.u0.h(dialog3.id) >= 0) {
                arrayList = arrayList7;
            } else {
                arrayList = arrayList7;
                arrayList.add(dialog3);
            }
            i19++;
            arrayList7 = arrayList;
        }
        ye7Var.i5(null);
        ye7Var.getNotificationCenter().k(op7.r, new Object[0]);
        ye7Var.getNotificationsController().J(longSparseIntArray3);
    }

    /* JADX WARN: Removed duplicated region for block: B:149:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x03cf A[Catch: all -> 0x03d5, TRY_LEAVE, TryCatch #7 {all -> 0x03d5, blocks: (B:158:0x03c7, B:160:0x03cf), top: B:157:0x03c7 }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03db  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0462  */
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
        String str2;
        Bitmap bitmap;
        char c;
        byte b = 5;
        char c2 = '\b';
        byte b2 = 3;
        boolean z3 = true;
        char c3 = 1;
        int i2 = 0;
        switch (this.a) {
            case 0:
                jaa jaaVar = (jaa) this.c;
                TLObject tLObject = (TLObject) this.d;
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) this.e;
                zv1 zv1Var = (zv1) this.f;
                String str3 = (String) this.h;
                boolean z4 = this.b;
                if (tLObject == null) {
                    jk.n0(zv1Var, str3, false, z4);
                    return;
                }
                if (tLObject instanceof TLRPC.TL_urlAuthResultRequest) {
                    zs7.b(false, jaaVar.currentAccount, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultRequest) tLObject, null, null, null, false, null);
                    return;
                } else if (tLObject instanceof TLRPC.TL_urlAuthResultAccepted) {
                    zs7.b(false, jaaVar.currentAccount, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultAccepted) tLObject, null, null, null, false, null);
                    return;
                } else {
                    if (tLObject instanceof TLRPC.TL_urlAuthResultDefault) {
                        jk.n0(zv1Var, str3, false, z4);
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
                        m11.u(jk1Var.getContext(), ((TLRPC.TL_payments_starsRevenueWithdrawalUrl) tLObject2).url);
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
                    d41.e0(tL_error);
                    return;
                }
                twoStepVerificationActivity.t0();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                alertDialog$Builder.a.S = nd6.M0(2131751230, null);
                LinearLayout linearLayout = new LinearLayout(activity);
                linearLayout.setPadding(hm.L(24.0f), hm.L(2.0f), hm.L(24.0f), 0);
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                TextView textView = new TextView(activity);
                int i3 = brb.j5;
                asb.X(textView, i3, null);
                textView.setTextSize(1, 16.0f);
                textView.setGravity((nd6.a0 ? 5 : 3) | 48);
                textView.setText(hm.S2(nd6.M0(2131742463, null)));
                linearLayout.addView(textView, dve.o(-1, -2));
                LinearLayout linearLayout2 = new LinearLayout(activity);
                linearLayout2.setOrientation(0);
                linearLayout.addView(linearLayout2, dve.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                ImageView imageView = new ImageView(activity);
                imageView.setImageResource(R.drawable.list_circle);
                imageView.setPadding(nd6.a0 ? hm.L(11.0f) : 0, hm.L(9.0f), nd6.a0 ? 0 : hm.L(11.0f), 0);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                asb.s(imageView, i3, null, mode);
                TextView textView2 = new TextView(activity);
                asb.X(textView2, i3, null);
                textView2.setTextSize(1, 16.0f);
                textView2.setGravity((nd6.a0 ? 5 : 3) | 48);
                textView2.setText(hm.S2(nd6.M0(2131751233, null)));
                if (nd6.a0) {
                    linearLayout2.addView(textView2, dve.o(-1, -2));
                    linearLayout2.addView(imageView, dve.r(-2, -2, 5));
                } else {
                    linearLayout2.addView(imageView, dve.o(-2, -2));
                    linearLayout2.addView(textView2, dve.o(-1, -2));
                }
                LinearLayout m = ht2.m(activity, 0);
                linearLayout.addView(m, dve.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                ImageView imageView2 = new ImageView(activity);
                imageView2.setImageResource(R.drawable.list_circle);
                imageView2.setPadding(nd6.a0 ? hm.L(11.0f) : 0, hm.L(9.0f), nd6.a0 ? 0 : hm.L(11.0f), 0);
                asb.s(imageView2, i3, null, mode);
                TextView textView3 = new TextView(activity);
                asb.X(textView3, i3, null);
                textView3.setTextSize(1, 16.0f);
                textView3.setGravity((nd6.a0 ? 5 : 3) | 48);
                textView3.setText(hm.S2(nd6.M0(2131751232, null)));
                if (nd6.a0) {
                    m.addView(textView3, dve.o(-1, -2));
                    i = 5;
                    m.addView(imageView2, dve.r(-2, -2, 5));
                } else {
                    i = 5;
                    m.addView(imageView2, dve.o(-2, -2));
                    m.addView(textView3, dve.o(-1, -2));
                }
                if ("PASSWORD_MISSING".equals(tL_error.text)) {
                    alertDialog$Builder.j(nd6.M0(2131751224, null), new mj1(jk1Var));
                    alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                } else {
                    TextView textView4 = new TextView(activity);
                    asb.X(textView4, i3, null);
                    textView4.setTextSize(1, 16.0f);
                    mk9.q(textView4, (nd6.a0 ? i : 3) | 48, null, 2131751231);
                    linearLayout.addView(textView4, dve.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                    alertDialog$Builder.g(nd6.M0(2131747526, null), null);
                }
                twoStepVerificationActivity.showDialog(alertDialog$Builder.a);
                return;
            case 3:
                ((zv1) this.f).Z8((bd2) this.c, this.b, (String) this.h, (TLRPC.User[]) this.d, (CharacterStyle) this.e);
                return;
            case 4:
                zv1 zv1Var2 = (zv1) this.f;
                ie ieVar = (ie) this.c;
                boolean[] zArr = (boolean[]) this.d;
                boolean z6 = this.b;
                s67 s67Var = (s67) this.e;
                TLRPC.TL_webPage tL_webPage = (TLRPC.TL_webPage) this.h;
                try {
                    ieVar.dismiss();
                } catch (Throwable unused) {
                }
                if (zArr[0]) {
                    return;
                }
                if (z6) {
                    zv1Var2.createArticleViewer(false).L(s67Var, tL_webPage, null, null);
                    return;
                }
                try {
                    hm.r2(s67Var, zv1Var2.getParentActivity(), zv1Var2.Ca, false);
                    return;
                } catch (Exception e) {
                    fd4.g(e, true);
                    zv1Var2.F4(s67Var);
                    return;
                }
            case 5:
                va2 va2Var = (va2) this.c;
                TLRPC.TL_channels_toggleUsername tL_channels_toggleUsername = (TLRPC.TL_channels_toggleUsername) this.e;
                TLObject tLObject3 = (TLObject) this.d;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.f;
                boolean z7 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                xa2 xa2Var = va2Var.a;
                ya2 ya2Var = xa2Var.i3;
                ya2Var.Q.remove(tL_channels_toggleUsername.username);
                if (tLObject3 instanceof TLRPC.TL_boolTrue) {
                    xa2Var.B1(tL_username, !z7, false);
                } else if (tL_error2 == null || !"USERNAMES_ACTIVE_TOO_MUCH".equals(tL_error2.text)) {
                    xa2Var.B1(tL_username, z7, true);
                    ya2Var.b0();
                } else {
                    hm.c3(new ec7((Object) va2Var, (Object) tL_username, z7, (byte) 13));
                }
                ya2Var.getMessagesController().I5(ya2Var.Y, tL_username.username, tL_username.active);
                return;
            case 6:
                rw2 rw2Var = (rw2) this.c;
                boolean z8 = this.b;
                ArrayList arrayList = (ArrayList) this.d;
                HashMap hashMap = (HashMap) this.e;
                HashMap hashMap2 = (HashMap) this.f;
                ArrayList arrayList2 = (ArrayList) this.h;
                if (z8) {
                    int size = arrayList.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        TLRPC.User Y1 = rw2Var.getMessagesController().Y1(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i4)).user_id));
                        if (Y1 != null && !TextUtils.isEmpty(Y1.phone)) {
                            String str4 = Y1.phone;
                            ow2 ow2Var = (ow2) hashMap.get(str4.substring(Math.max(0, str4.length() - 7)));
                            if (ow2Var == null) {
                                String a = ow2.a(Y1.first_name, Y1.last_name);
                                ArrayList arrayList3 = (ArrayList) hashMap2.get(a);
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                    hashMap2.put(a, arrayList3);
                                    arrayList2.add(a);
                                }
                                arrayList3.add(Y1);
                            } else if (ow2Var.m == null) {
                                ow2Var.m = Y1;
                            }
                        }
                    }
                }
                Collator u = rw2.u();
                Iterator it = hashMap2.values().iterator();
                while (it.hasNext()) {
                    Collections.sort((ArrayList) it.next(), new ko0(u, b2));
                }
                Collections.sort(arrayList2, new ko0(u, (byte) 4));
                hm.c3(new dw2(rw2Var, arrayList2, hashMap, hashMap2));
                return;
            case 7:
                p23 p23Var = (p23) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                c61 c61Var = (c61) this.e;
                boolean z9 = this.b;
                HashSet hashSet = (HashSet) this.f;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.h;
                if (!(tLObject4 instanceof TLRPC.Updates)) {
                    if (!(tLObject4 instanceof TL_phone.groupCall)) {
                        if (tL_error3 != null) {
                            um8.u(p23Var.F, p23Var.J0, tL_error3, false);
                            return;
                        }
                        return;
                    }
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject4;
                    ye7.t1(p23Var.a).k4(groupcall.users, false);
                    ye7.t1(p23Var.a).d4(groupcall.chats, false);
                    if (LaunchActivity.H1 == null) {
                        p23Var.X1 = false;
                        c61Var.setLoading(false);
                        return;
                    }
                    TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                    TLRPC.GroupCall groupCall = groupcall.call;
                    tL_inputGroupCall.id = groupCall.id;
                    tL_inputGroupCall.access_hash = groupCall.access_hash;
                    p23Var.dismiss();
                    aoc.g(LaunchActivity.H1, p23Var.a, tL_inputGroupCall, z9, groupcall.call, hashSet);
                    return;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject4;
                ye7.t1(p23Var.a).k4(updates.users, false);
                ye7.t1(p23Var.a).d4(updates.chats, false);
                ArrayList y0 = ye7.y0(updates, TL_update.TL_updateGroupCall.class);
                int size2 = y0.size();
                int i5 = 0;
                TLRPC.GroupCall groupCall2 = null;
                while (i5 < size2) {
                    Object obj = y0.get(i5);
                    i5++;
                    groupCall2 = ((TL_update.TL_updateGroupCall) obj).call;
                }
                Utilities.d.c(new hw2((Object) p23Var, (Object) updates, (byte) 11));
                if (groupCall2 == null || LaunchActivity.H1 == null) {
                    p23Var.X1 = false;
                    c61Var.setLoading(false);
                    return;
                }
                TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
                tL_inputGroupCall2.id = groupCall2.id;
                tL_inputGroupCall2.access_hash = groupCall2.access_hash;
                p23Var.dismiss();
                aoc.g(LaunchActivity.H1, p23Var.a, tL_inputGroupCall2, z9, groupCall2, hashSet);
                return;
            case 8:
                ((t34) this.c).I((cq4) this.e, (TLObject) this.d, (TLRPC.StickerSet) this.f, (TLRPC.Document) this.h, this.b, true);
                return;
            case 9:
                kc4 kc4Var = (kc4) this.c;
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
                    if (kc4Var.a1) {
                        try {
                            GZIPInputStream gZIPInputStream = new GZIPInputStream(new FileInputStream(file5));
                            ad4.o(gZIPInputStream, kc4Var.K0);
                            gZIPInputStream.close();
                            file5.delete();
                            file = kc4Var.K0;
                            try {
                                kc4Var.a1 = false;
                            } catch (ZipException unused2) {
                                file5 = file;
                                z = false;
                                kc4Var.a1 = z;
                                if (kc4Var.a1) {
                                }
                            } catch (Throwable th) {
                                th = th;
                                Typeface typeface = hm.a;
                                fd4.g(th, !((th instanceof FileNotFoundException) || (th instanceof EOFException)));
                                if (f21.a) {
                                    fd4.d("unable to ungzip temp = " + file5 + " to final = " + kc4Var.L0);
                                }
                                file5 = file;
                                if (kc4Var.a1) {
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
                    if (kc4Var.a1) {
                        Utilities.d.c(new ac4(kc4Var, b));
                        return;
                    }
                    if (kc4Var.p0 instanceof TLRPC.TL_theme) {
                        try {
                            renameTo = hm.E(file5, kc4Var.L0);
                        } catch (Exception e2) {
                            fd4.g(e2, true);
                            z2 = false;
                            if (!z2) {
                                try {
                                    z2 = hm.E(file5, kc4Var.L0);
                                    if (z2) {
                                    }
                                } catch (Throwable th3) {
                                    fd4.g(th3, true);
                                }
                            }
                            if (z2) {
                            }
                            Utilities.d.c(new fc4(kc4Var, z10, c3 == true ? 1 : 0));
                            return;
                        }
                    } else {
                        try {
                            if (kc4Var.c1 != null) {
                                synchronized (kc4.m1) {
                                    try {
                                        kc4Var.L0 = new File(kc4Var.T0, kc4Var.s);
                                        int i6 = 1;
                                        while (kc4Var.L0.exists()) {
                                            int lastIndexOf = kc4Var.s.lastIndexOf(46);
                                            kc4Var.L0 = new File(kc4Var.T0, lastIndexOf > 0 ? kc4Var.s.substring(0, lastIndexOf) + " (" + i6 + ")" + kc4Var.s.substring(lastIndexOf) : kc4Var.s + " (" + i6 + ")");
                                            i6++;
                                        }
                                    } finally {
                                    }
                                }
                            }
                            renameTo = file5.renameTo(kc4Var.L0);
                        } catch (Exception e3) {
                            fd4.g(e3, true);
                            z2 = false;
                            if (!z2) {
                            }
                            if (z2) {
                            }
                            Utilities.d.c(new fc4(kc4Var, z10, c3 == true ? 1 : 0));
                            return;
                        }
                    }
                    z2 = renameTo;
                    if (!z2 && kc4Var.m0 == 3) {
                        z2 = hm.E(file5, kc4Var.L0);
                        if (z2) {
                            kc4Var.L0.delete();
                        }
                    }
                    if (z2) {
                        kc4Var.O0 = true;
                        if (kc4Var.c1 != null && kc4Var.L0.exists()) {
                            yc4 yc4Var = kc4Var.g0;
                            xy xyVar = kc4Var.c1;
                            File file6 = kc4Var.L0;
                            ld4 ld4Var = yc4Var.e.d;
                            long j = xyVar.b;
                            int i7 = xyVar.c;
                            byte b3 = xyVar.d;
                            String file7 = file6 != null ? file6.toString() : null;
                            ld4Var.getClass();
                            ld4Var.h(new jd4(ld4Var, j, i7, b3, file7, 0));
                        }
                    } else {
                        if (f21.a) {
                            fd4.d("unable to rename temp = " + file5 + " to final = " + kc4Var.L0 + " retry = " + kc4Var.m0);
                        }
                        int i8 = kc4Var.m0 + 1;
                        kc4Var.m0 = i8;
                        if (i8 < 3) {
                            kc4Var.Y = (byte) 1;
                            Utilities.d.d(new fc4(kc4Var, z10, (byte) 0), 200L);
                            return;
                        } else {
                            kc4Var.L0 = file5;
                            kc4Var.O0 = false;
                        }
                    }
                }
                Utilities.d.c(new fc4(kc4Var, z10, c3 == true ? 1 : 0));
                return;
            case 10:
                c27 c27Var = (c27) this.c;
                Pair pair = (Pair) this.d;
                c27Var.b.i.w(((Integer) pair.first).intValue(), (s17) pair.second, (ic6) this.e, (hv6) this.f, (IOException) this.h, this.b);
                return;
            case 11:
                a();
                return;
            case 12:
                sxa sxaVar = (sxa) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                k65 k65Var = (k65) this.f;
                TwoStepVerificationActivity twoStepVerificationActivity2 = (TwoStepVerificationActivity) this.h;
                boolean z11 = this.b;
                TLObject tLObject5 = (TLObject) this.d;
                long j2 = sxaVar.S1;
                if (sxaVar.getContext() != null) {
                    if (tL_error4 != null && k65Var != null && tL_error4.text.startsWith("TMP_PASSWORD")) {
                        k65Var.a(Boolean.TRUE);
                        return;
                    }
                    if (k65Var != null) {
                        k65Var.a(Boolean.FALSE);
                    }
                    if (tL_error4 != null) {
                        sxaVar.Q1(tL_error4, twoStepVerificationActivity2, z11);
                        return;
                    }
                    if (twoStepVerificationActivity2 != null) {
                        twoStepVerificationActivity2.t0();
                        twoStepVerificationActivity2.finishFragment();
                    }
                    if (tLObject5 instanceof TL_stars.starGiftWithdrawalUrl) {
                        m11.w(sxaVar.getContext(), ((TL_stars.starGiftWithdrawalUrl) tLObject5).url, false);
                        return;
                    }
                    if (!(tLObject5 instanceof TLRPC.TL_boolTrue)) {
                        if (tLObject5 instanceof TLRPC.TL_boolFalse) {
                            d41.c0("NULL_ERROR");
                            return;
                        }
                        return;
                    }
                    TL_stars.TL_starGiftUnique B1 = sxaVar.B1();
                    c C = c.C(sxaVar.a);
                    if (B1 != null) {
                        str = B1.gift_address;
                        str2 = B1.slug;
                    } else {
                        str = null;
                        str2 = null;
                    }
                    s35 s35Var = C.B;
                    hm.r(s35Var);
                    C.y = str;
                    C.z = str2;
                    C.A = 0;
                    C.A().d();
                    C.G().g();
                    C.J();
                    int i9 = C.A;
                    long[] jArr = c.U;
                    if (i9 < 7) {
                        C.A = i9 + 1;
                        hm.d3(s35Var, jArr[i9]);
                    }
                    long e4 = aec.h(sxaVar.a).e();
                    e0b.v(sxaVar.a, false).M(e4);
                    if (j2 != 0 && j2 != e4) {
                        e0b.v(sxaVar.a, false).M(j2);
                    }
                    if (B1 != null && !TextUtils.isEmpty(B1.slug)) {
                        int i10 = sxaVar.a;
                        String str5 = B1.slug;
                        HashMap hashMap3 = nv7.a;
                        if (!TextUtils.isEmpty(str5)) {
                            hm.d3(new np1(i10, 0, str5, z3), nv7.c[0]);
                        }
                        hm.c3(new cu9(new qi6((byte) 29), B1.getDocument(), nd6.M0(2131750028, null)));
                    }
                    sxaVar.dismiss();
                    return;
                }
                return;
            default:
                bwc bwcVar = (bwc) this.c;
                int[] iArr = (int[]) this.d;
                int[] iArr2 = (int[]) this.e;
                int[] iArr3 = (int[]) this.f;
                int[] iArr4 = (int[]) this.h;
                boolean z12 = this.b;
                bq3 bq3Var = wxc.a;
                int i11 = 0;
                while (true) {
                    int i12 = op7.J4;
                    if (i11 >= 288) {
                        int i13 = 0;
                        while (i13 < 288) {
                            for (int i14 = i2; i14 < 288; i14++) {
                                iArr4[i14] = iArr3[(i14 * op7.K4) + i13];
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
                                iArr3[(i15 * op7.K4) + i13] = wxc.b[i16];
                                i15++;
                                i2 = 0;
                                i12 = op7.J4;
                            }
                            i13++;
                            i2 = 0;
                            i12 = op7.J4;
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
                                    int i23 = ((255 - i22) * max2) / op7.d4;
                                    int i24 = i22 + i23;
                                    int i25 = ((i21 >> 16) & op7.d4) * i22;
                                    int i26 = i23 * op7.d4;
                                    c = c2;
                                    i21 = ((((i21 & op7.d4) * i22) + i26) / i24) | (i24 << 24) | (((i25 + i26) / i24) << 16) | ((((((i21 >> 8) & op7.d4) * i22) + i26) / i24) << 8);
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
                        if (z12) {
                            int i27 = 0;
                            for (int i28 = 0; i28 < 82944; i28 += 7) {
                                if ((iArr2[i28] >>> 24) > 0) {
                                    i27++;
                                }
                            }
                            if (i27 > 592) {
                                Bitmap createBitmap = Bitmap.createBitmap(iArr2, op7.K4, op7.K4, Bitmap.Config.ARGB_8888);
                                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 128, 128, true);
                                Bitmap extractAlpha = createScaledBitmap.extractAlpha();
                                bitmap = Bitmap.createBitmap(op7.F2, op7.F2, Bitmap.Config.ALPHA_8);
                                Paint paint = new Paint(1);
                                paint.setMaskFilter(new BlurMaskFilter(5.0f, BlurMaskFilter.Blur.NORMAL));
                                new Canvas(bitmap).drawBitmap(extractAlpha, 24.0f, 24.0f, paint);
                                createBitmap.recycle();
                                createScaledBitmap.recycle();
                                extractAlpha.recycle();
                                hm.c3(new c9c(bwcVar, iArr2, bitmap, (byte) 27));
                                return;
                            }
                        }
                        bitmap = null;
                        hm.c3(new c9c(bwcVar, iArr2, bitmap, (byte) 27));
                        return;
                    }
                    int i29 = i11 * op7.K4;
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

    public /* synthetic */ q9a(zv1 zv1Var, bd2 bd2Var, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        this.a = (byte) 3;
        this.f = zv1Var;
        this.c = bd2Var;
        this.b = z;
        this.h = str;
        this.d = userArr;
        this.e = characterStyle;
    }

    public /* synthetic */ q9a(va2 va2Var, TLRPC.TL_channels_toggleUsername tL_channels_toggleUsername, TLObject tLObject, TLRPC.TL_username tL_username, boolean z, TLRPC.TL_error tL_error) {
        this.a = (byte) 5;
        this.c = va2Var;
        this.e = tL_channels_toggleUsername;
        this.d = tLObject;
        this.f = tL_username;
        this.b = z;
        this.h = tL_error;
    }

    public /* synthetic */ q9a(rw2 rw2Var, boolean z, ArrayList arrayList, HashMap hashMap, HashMap hashMap2, ArrayList arrayList2) {
        this.a = (byte) 6;
        this.c = rw2Var;
        this.b = z;
        this.d = arrayList;
        this.e = hashMap;
        this.f = hashMap2;
        this.h = arrayList2;
    }

    public /* synthetic */ q9a(p23 p23Var, TLObject tLObject, c61 c61Var, boolean z, HashSet hashSet, TLRPC.TL_error tL_error) {
        this.a = (byte) 7;
        this.c = p23Var;
        this.d = tLObject;
        this.e = c61Var;
        this.b = z;
        this.f = hashSet;
        this.h = tL_error;
    }

    public /* synthetic */ q9a(zv1 zv1Var, ie ieVar, boolean[] zArr, boolean z, s67 s67Var, TLRPC.TL_webPage tL_webPage) {
        this.a = (byte) 4;
        this.f = zv1Var;
        this.c = ieVar;
        this.d = zArr;
        this.b = z;
        this.e = s67Var;
        this.h = tL_webPage;
    }

    public /* synthetic */ q9a(KeyEvent.Callback callback, TLRPC.TL_error tL_error, Object obj, Object obj2, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.c = callback;
        this.e = tL_error;
        this.f = obj;
        this.h = obj2;
        this.b = z;
        this.d = tLObject;
    }

    public /* synthetic */ q9a(Object obj, Object obj2, Object obj3, Object obj4, Serializable serializable, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = serializable;
        this.b = z;
    }

    public /* synthetic */ q9a(Object obj, Object obj2, Object obj3, Object obj4, boolean z, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = z;
        this.h = obj5;
    }
}
