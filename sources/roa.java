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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class roa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ roa(j94 j94Var, rx4 rx4Var, TLObject tLObject, TLRPC.StickerSet stickerSet, TLRPC.Document document, boolean z) {
        this.a = (byte) 8;
        this.c = j94Var;
        this.e = rx4Var;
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
        fv6 fv6Var;
        fv6 fv6Var2;
        SparseIntArray sparseIntArray;
        fv6 fv6Var3;
        boolean z;
        int i;
        fv6 fv6Var4;
        ArrayList arrayList2;
        int i2;
        fv6 fv6Var5;
        long j;
        fv6 fv6Var6;
        roa roaVar = this;
        kq7 kq7Var = (kq7) roaVar.c;
        TLRPC.TL_messages_dialogs tL_messages_dialogs = (TLRPC.TL_messages_dialogs) roaVar.d;
        fv6 fv6Var7 = (fv6) roaVar.e;
        fv6 fv6Var8 = (fv6) roaVar.f;
        LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) roaVar.h;
        ArrayList arrayList3 = kq7Var.y;
        SparseIntArray sparseIntArray2 = kq7Var.X1;
        fv6 fv6Var9 = kq7Var.X;
        fv6 fv6Var10 = kq7Var.Y;
        SparseArray sparseArray = kq7Var.a0;
        l9e l9eVar = kq7Var.o4;
        fv6 fv6Var11 = kq7Var.W;
        Long l = 0L;
        long j2 = 0;
        kq7Var.q4(tL_messages_dialogs.users, true);
        kq7Var.j4(tL_messages_dialogs.chats, true);
        int i3 = 0;
        while (i3 < fv6Var7.m()) {
            Long l2 = l;
            long j3 = fv6Var7.j(i3);
            if (a41.a) {
                longSparseIntArray = longSparseIntArray2;
                mk4.b("processDialogsUpdate " + j3);
            } else {
                longSparseIntArray = longSparseIntArray2;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) fv6Var7.n(i3);
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) fv6Var11.f(j3);
            ArrayList arrayList4 = arrayList3;
            ArrayList arrayList5 = (ArrayList) fv6Var8.f(dialog.id);
            boolean z2 = roaVar.b;
            if (dialog2 == null) {
                if (a41.a) {
                    mk4.b("processDialogsUpdate dialog null");
                }
                fv6Var = fv6Var7;
                sparseIntArray2.put(dialog.folder_id, sparseIntArray2.get(dialog.folder_id, 0) + 1);
                fv6Var11.k(j3, dialog);
                fv6Var9.k(j3, arrayList5);
                if (arrayList5 == null || arrayList5.size() <= 0) {
                    fv6Var2 = fv6Var8;
                    if (z2) {
                        kq7Var.J(dialog, null, j2);
                    }
                    if (a41.a) {
                        mk4.b("processDialogsUpdate new message is null");
                    }
                } else {
                    int i4 = 0;
                    while (i4 < arrayList5.size()) {
                        vh7 vh7Var = (vh7) arrayList5.get(i4);
                        if (vh7Var != null) {
                            fv6Var6 = fv6Var8;
                            if (vh7Var.k.peer_id.channel_id == j2) {
                                sparseArray.put(vh7Var.i1(), vh7Var);
                                kq7Var.R = Math.min(kq7Var.R, vh7Var.k.date);
                                long j4 = vh7Var.k.random_id;
                                if (j4 != j2) {
                                    fv6Var10.k(j4, vh7Var);
                                }
                            }
                        } else {
                            fv6Var6 = fv6Var8;
                        }
                        i4++;
                        fv6Var8 = fv6Var6;
                    }
                    fv6Var2 = fv6Var8;
                    if (a41.a) {
                        mk4.b("processDialogsUpdate new message not null");
                    }
                }
                if (l9eVar.w(j3)) {
                    l9eVar.e(j3);
                }
                sparseIntArray = sparseIntArray2;
                fv6Var4 = fv6Var9;
                i = i3;
            } else {
                fv6Var = fv6Var7;
                fv6Var2 = fv6Var8;
                if (a41.a) {
                    mk4.b("processDialogsUpdate dialog not null");
                }
                dialog2.unread_count = dialog.unread_count;
                int i5 = dialog2.unread_mentions_count;
                int i6 = dialog.unread_mentions_count;
                sparseIntArray = sparseIntArray2;
                if (i5 != i6) {
                    dialog2.unread_mentions_count = i6;
                    fv6 fv6Var12 = fv6Var9;
                    if (kq7Var.s0.contains(Long.valueOf(dialog2.id))) {
                        fv6Var3 = fv6Var12;
                        kq7Var.getNotificationCenter().k(e38.g1, Long.valueOf(dialog2.id), l2, Integer.valueOf(dialog2.unread_mentions_count));
                    } else {
                        fv6Var3 = fv6Var12;
                    }
                } else {
                    fv6Var3 = fv6Var9;
                }
                int i7 = dialog2.unread_reactions_count;
                int i8 = dialog.unread_reactions_count;
                if (i7 != i8) {
                    dialog2.unread_reactions_count = i8;
                    kq7Var.getNotificationCenter().k(e38.h5, Long.valueOf(dialog2.id), l2, Integer.valueOf(dialog2.unread_reactions_count), null);
                }
                int i9 = dialog2.unread_poll_votes_count;
                int i10 = dialog.unread_poll_votes_count;
                if (i9 != i10) {
                    dialog2.unread_poll_votes_count = i10;
                    kq7Var.getNotificationCenter().k(e38.i5, Long.valueOf(dialog2.id), l2, Integer.valueOf(dialog2.unread_poll_votes_count), null);
                }
                fv6 fv6Var13 = fv6Var3;
                ArrayList arrayList6 = (ArrayList) fv6Var13.f(j3);
                for (int i11 = 0; arrayList6 != null && i11 < arrayList6.size(); i11++) {
                    if (arrayList6.get(i11) != null && ((vh7) arrayList6.get(i11)).Z) {
                        z = true;
                        break;
                    }
                }
                z = false;
                if (a41.a) {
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
                    mk4.b(sb.toString());
                    mk4.b("processDialogsUpdate oldMsgDeleted " + z);
                } else {
                    i = i3;
                }
                if (arrayList6 == null || dialog2.top_message > 0) {
                    if (!z && dialog.top_message <= dialog2.top_message) {
                        if ((arrayList6 == null) == (arrayList5 == null) && (arrayList6 == null || arrayList5 == null || arrayList6.size() == arrayList5.size())) {
                            fv6Var4 = fv6Var13;
                            if (z2 && arrayList5 == null) {
                                j = 0;
                                kq7Var.J(dialog, null, 0L);
                                if (!a41.a) {
                                    mk4.b("processDialogsUpdate new messages are null");
                                }
                                i3 = i + 1;
                                roaVar = this;
                                j2 = j;
                                l = l2;
                                longSparseIntArray2 = longSparseIntArray;
                                arrayList3 = arrayList4;
                                fv6Var7 = fv6Var;
                                fv6Var8 = fv6Var2;
                                sparseIntArray2 = sparseIntArray;
                                fv6Var9 = fv6Var4;
                            }
                        }
                    }
                    fv6Var11.k(j3, dialog);
                    fv6Var13.k(j3, arrayList5);
                    int i12 = 0;
                    while (arrayList6 != null && i12 < arrayList6.size()) {
                        vh7 vh7Var2 = (vh7) arrayList6.get(i12);
                        if (vh7Var2 != null) {
                            i2 = i12;
                            fv6Var5 = fv6Var13;
                            if (vh7Var2.k.peer_id.channel_id == 0) {
                                sparseArray.remove(vh7Var2.i1());
                                long j5 = vh7Var2.k.random_id;
                                if (j5 != 0) {
                                    fv6Var10.l(j5);
                                }
                            }
                        } else {
                            i2 = i12;
                            fv6Var5 = fv6Var13;
                        }
                        i12 = i2 + 1;
                        fv6Var13 = fv6Var5;
                    }
                    fv6Var4 = fv6Var13;
                    if (arrayList5 != null) {
                        int i13 = 0;
                        while (i13 < arrayList5.size()) {
                            vh7 vh7Var3 = (vh7) arrayList5.get(i13);
                            int i14 = 0;
                            while (arrayList6 != null && i14 < arrayList6.size()) {
                                vh7 vh7Var4 = (vh7) arrayList6.get(i14);
                                if (vh7Var4 != null) {
                                    arrayList2 = arrayList6;
                                    if (vh7Var4.i1() == vh7Var3.i1()) {
                                        vh7Var3.Z = vh7Var4.Z;
                                        break;
                                    }
                                } else {
                                    arrayList2 = arrayList6;
                                }
                                i14++;
                                arrayList6 = arrayList2;
                            }
                            arrayList2 = arrayList6;
                            if (vh7Var3 != null && vh7Var3.k.peer_id.channel_id == 0) {
                                sparseArray.put(vh7Var3.i1(), vh7Var3);
                                kq7Var.R = Math.min(kq7Var.R, vh7Var3.k.date);
                                long j6 = vh7Var3.k.random_id;
                                if (j6 != 0) {
                                    fv6Var10.k(j6, vh7Var3);
                                }
                            }
                            i13++;
                            arrayList6 = arrayList2;
                        }
                    }
                    if (l9eVar.w(j3)) {
                        l9eVar.e(j3);
                    }
                    if (z2) {
                        j = 0;
                        kq7Var.J(dialog, null, 0L);
                        if (!a41.a) {
                        }
                        i3 = i + 1;
                        roaVar = this;
                        j2 = j;
                        l = l2;
                        longSparseIntArray2 = longSparseIntArray;
                        arrayList3 = arrayList4;
                        fv6Var7 = fv6Var;
                        fv6Var8 = fv6Var2;
                        sparseIntArray2 = sparseIntArray;
                        fv6Var9 = fv6Var4;
                    }
                } else {
                    if (z || kq7.J3(arrayList5) > kq7.J3(arrayList6)) {
                        fv6Var11.k(j3, dialog);
                        fv6Var13.k(j3, arrayList5);
                        for (int i15 = 0; i15 < arrayList6.size(); i15++) {
                            vh7 vh7Var5 = (vh7) arrayList6.get(i15);
                            if (vh7Var5 != null && vh7Var5.k.peer_id.channel_id == 0) {
                                sparseArray.remove(vh7Var5.i1());
                            }
                        }
                        if (arrayList5 != null) {
                            for (int i16 = 0; i16 < arrayList5.size(); i16++) {
                                vh7 vh7Var6 = (vh7) arrayList5.get(i16);
                                int i17 = 0;
                                while (true) {
                                    if (i17 >= arrayList6.size()) {
                                        break;
                                    }
                                    vh7 vh7Var7 = (vh7) arrayList6.get(i17);
                                    if (vh7Var7 != null && vh7Var7.i1() == vh7Var6.i1()) {
                                        vh7Var6.Z = vh7Var7.Z;
                                        break;
                                    }
                                    i17++;
                                }
                                if (vh7Var6 != null && vh7Var6.k.peer_id.channel_id == 0) {
                                    sparseArray.put(vh7Var6.i1(), vh7Var6);
                                    kq7Var.R = Math.min(kq7Var.R, vh7Var6.k.date);
                                    long j7 = vh7Var6.k.random_id;
                                    if (j7 != 0) {
                                        fv6Var10.k(j7, vh7Var6);
                                    }
                                }
                            }
                        }
                        for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                            long j8 = ((vh7) arrayList6.get(i18)).k.random_id;
                            if (j8 != 0) {
                                fv6Var10.l(j8);
                            }
                        }
                        if (l9eVar.w(j3)) {
                            l9eVar.e(j3);
                        }
                    }
                    fv6Var4 = fv6Var13;
                }
            }
            j = 0;
            i3 = i + 1;
            roaVar = this;
            j2 = j;
            l = l2;
            longSparseIntArray2 = longSparseIntArray;
            arrayList3 = arrayList4;
            fv6Var7 = fv6Var;
            fv6Var8 = fv6Var2;
            sparseIntArray2 = sparseIntArray;
            fv6Var9 = fv6Var4;
        }
        LongSparseIntArray longSparseIntArray3 = longSparseIntArray2;
        ArrayList arrayList7 = arrayList3;
        arrayList7.clear();
        int m = fv6Var11.m();
        int i19 = 0;
        while (i19 < m) {
            TLRPC.Dialog dialog3 = (TLRPC.Dialog) fv6Var11.n(i19);
            if (kq7Var.z0.h(dialog3.id) >= 0) {
                arrayList = arrayList7;
            } else {
                arrayList = arrayList7;
                arrayList.add(dialog3);
            }
            i19++;
            arrayList7 = arrayList;
        }
        kq7Var.o5(null);
        kq7Var.getNotificationCenter().k(e38.r, new Object[0]);
        kq7Var.getNotificationsController().J(longSparseIntArray3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x04b2  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x04be A[Catch: all -> 0x04c4, TRY_LEAVE, TryCatch #5 {all -> 0x04c4, blocks: (B:188:0x04b6, B:190:0x04be), top: B:187:0x04b6 }] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0510  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0551  */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r8v21 */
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
        ?? r8;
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
                wpa wpaVar = (wpa) this.c;
                TLObject tLObject = (TLObject) this.d;
                jad jadVar = (jad) this.e;
                rx1 rx1Var = (rx1) this.f;
                String str4 = (String) this.h;
                boolean z3 = this.b;
                if (tLObject == null) {
                    dl.n0(rx1Var, str4, false, z3);
                    return;
                }
                if (tLObject instanceof TLRPC.TL_urlAuthResultRequest) {
                    o68.b(false, wpaVar.currentAccount, jadVar, (TLRPC.TL_urlAuthResultRequest) tLObject, null, null, null, false, null);
                    return;
                } else if (tLObject instanceof TLRPC.TL_urlAuthResultAccepted) {
                    o68.b(false, wpaVar.currentAccount, jadVar, (TLRPC.TL_urlAuthResultAccepted) tLObject, null, null, null, false, null);
                    return;
                } else {
                    if (tLObject instanceof TLRPC.TL_urlAuthResultDefault) {
                        dl.n0(rx1Var, str4, false, z3);
                        return;
                    }
                    return;
                }
            case 1:
                ((CameraController) this.c).lambda$recordVideo$13(this.d, (CameraController.ICameraView) this.e, (File) this.f, this.b, (Runnable) this.h);
                return;
            case 2:
                jm1 jm1Var = (jm1) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                Activity activity = (Activity) this.h;
                boolean z4 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error == null) {
                    twoStepVerificationActivity.B0();
                    twoStepVerificationActivity.finishFragment();
                    if (tLObject2 instanceof cpc) {
                        g31.u(jm1Var.getContext(), ((cpc) tLObject2).url);
                        if (z4) {
                            jm1Var.I(true);
                        }
                    }
                    jm1Var.K();
                    return;
                }
                if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                    if ("SRP_ID_INVALID".equals(tL_error.text)) {
                        ConnectionsManager.getInstance(jm1Var.r0).sendRequest(new psc(), new wl1((Object) jm1Var, (Object) twoStepVerificationActivity, z4, (byte) 0), 8);
                        return;
                    }
                    twoStepVerificationActivity.B0();
                    twoStepVerificationActivity.finishFragment();
                    x51.e0(tL_error);
                    return;
                }
                twoStepVerificationActivity.B0();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                alertDialog$Builder.a.V = qo6.M0(2131751220, null);
                LinearLayout linearLayout = new LinearLayout(activity);
                linearLayout.setPadding(an.M(24.0f), an.M(2.0f), an.M(24.0f), 0);
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                TextView textView = new TextView(activity);
                int i3 = ord.d5;
                qsd.X(textView, i3, null);
                textView.setTextSize(1, 16.0f);
                textView.setGravity((qo6.a0 ? 5 : 3) | 48);
                textView.setText(an.X2(qo6.M0(2131742210, null)));
                linearLayout.addView(textView, tzg.o(-1, -2));
                LinearLayout linearLayout2 = new LinearLayout(activity);
                linearLayout2.setOrientation(0);
                linearLayout.addView(linearLayout2, tzg.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                ImageView imageView = new ImageView(activity);
                imageView.setImageResource(R.drawable.list_circle);
                imageView.setPadding(qo6.a0 ? an.M(11.0f) : 0, an.M(9.0f), qo6.a0 ? 0 : an.M(11.0f), 0);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                qsd.s(imageView, i3, null, mode);
                TextView textView2 = new TextView(activity);
                qsd.X(textView2, i3, null);
                textView2.setTextSize(1, 16.0f);
                textView2.setGravity((qo6.a0 ? 5 : 3) | 48);
                textView2.setText(an.X2(qo6.M0(2131751223, null)));
                if (qo6.a0) {
                    linearLayout2.addView(textView2, tzg.o(-1, -2));
                    linearLayout2.addView(imageView, tzg.r(-2, -2, 5));
                } else {
                    linearLayout2.addView(imageView, tzg.o(-2, -2));
                    linearLayout2.addView(textView2, tzg.o(-1, -2));
                }
                LinearLayout m = kl4.m(activity, 0);
                linearLayout.addView(m, tzg.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                ImageView imageView2 = new ImageView(activity);
                imageView2.setImageResource(R.drawable.list_circle);
                imageView2.setPadding(qo6.a0 ? an.M(11.0f) : 0, an.M(9.0f), qo6.a0 ? 0 : an.M(11.0f), 0);
                qsd.s(imageView2, i3, null, mode);
                TextView textView3 = new TextView(activity);
                qsd.X(textView3, i3, null);
                textView3.setTextSize(1, 16.0f);
                textView3.setGravity((qo6.a0 ? 5 : 3) | 48);
                textView3.setText(an.X2(qo6.M0(2131751222, null)));
                if (qo6.a0) {
                    m.addView(textView3, tzg.o(-1, -2));
                    i = 5;
                    m.addView(imageView2, tzg.r(-2, -2, 5));
                } else {
                    i = 5;
                    m.addView(imageView2, tzg.o(-2, -2));
                    m.addView(textView3, tzg.o(-1, -2));
                }
                if ("PASSWORD_MISSING".equals(tL_error.text)) {
                    alertDialog$Builder.j(qo6.M0(2131751214, null), new nl1(jm1Var));
                    alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                } else {
                    TextView textView4 = new TextView(activity);
                    qsd.X(textView4, i3, null);
                    textView4.setTextSize(1, 16.0f);
                    de9.p(textView4, (qo6.a0 ? i : 3) | 48, null, 2131751221);
                    linearLayout.addView(textView4, tzg.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                    alertDialog$Builder.g(qo6.M0(2131747396, null), null);
                }
                twoStepVerificationActivity.showDialog(alertDialog$Builder.a);
                return;
            case 3:
                ((rx1) this.f).j9((wf2) this.c, this.b, (String) this.h, (TLRPC.User[]) this.d, (CharacterStyle) this.e);
                return;
            case 4:
                rx1 rx1Var2 = (rx1) this.f;
                df dfVar = (df) this.c;
                boolean[] zArr = (boolean[]) this.d;
                boolean z5 = this.b;
                vh7 vh7Var = (vh7) this.e;
                TLRPC.TL_webPage tL_webPage = (TLRPC.TL_webPage) this.h;
                try {
                    dfVar.dismiss();
                } catch (Throwable unused) {
                }
                if (zArr[0]) {
                    return;
                }
                if (z5) {
                    rx1Var2.createArticleViewer(false).L(vh7Var, tL_webPage, null, null);
                    return;
                }
                try {
                    an.v2(vh7Var, rx1Var2.getParentActivity(), rx1Var2.Na, false);
                    return;
                } catch (Exception e) {
                    mk4.g(e, true);
                    rx1Var2.L4(vh7Var);
                    return;
                }
            case 5:
                od2 od2Var = (od2) this.c;
                wzc wzcVar = (wzc) this.e;
                TLObject tLObject3 = (TLObject) this.d;
                cgc cgcVar = (cgc) this.f;
                boolean z6 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                pd2 pd2Var = od2Var.a;
                qd2 qd2Var = pd2Var.l3;
                qd2Var.T.remove(wzcVar.username);
                if (tLObject3 instanceof TLRPC.TL_boolTrue) {
                    pd2Var.I1(cgcVar, !z6, false);
                } else if (tL_error2 == null || !"USERNAMES_ACTIVE_TOO_MUCH".equals(tL_error2.text)) {
                    pd2Var.I1(cgcVar, z6, true);
                    qd2Var.j0();
                } else {
                    an.h3(new pn7((Object) od2Var, (Object) cgcVar, z6, (byte) 14));
                }
                qd2Var.getMessagesController().P5(cgcVar.username, qd2Var.b0, cgcVar.active);
                return;
            case 6:
                b03 b03Var = (b03) this.c;
                boolean z7 = this.b;
                ArrayList arrayList = (ArrayList) this.d;
                HashMap hashMap = (HashMap) this.e;
                HashMap hashMap2 = (HashMap) this.f;
                ArrayList arrayList2 = (ArrayList) this.h;
                if (z7) {
                    int size = arrayList.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        TLRPC.User b22 = b03Var.getMessagesController().b2(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i4)).user_id));
                        if (b22 != null && !TextUtils.isEmpty(b22.phone)) {
                            String str5 = b22.phone;
                            yz2 yz2Var = (yz2) hashMap.get(str5.substring(Math.max(0, str5.length() - 7)));
                            if (yz2Var == null) {
                                String a = yz2.a(b22.first_name, b22.last_name);
                                ArrayList arrayList3 = (ArrayList) hashMap2.get(a);
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                    hashMap2.put(a, arrayList3);
                                    arrayList2.add(a);
                                }
                                arrayList3.add(b22);
                            } else if (yz2Var.m == null) {
                                yz2Var.m = b22;
                            }
                        }
                    }
                }
                Collator u = b03.u();
                Iterator it = hashMap2.values().iterator();
                while (it.hasNext()) {
                    Collections.sort((ArrayList) it.next(), new fq0(u, b2));
                }
                Collections.sort(arrayList2, new fq0(u, b));
                an.h3(new oz2(b03Var, arrayList2, hashMap, hashMap2));
                return;
            case 7:
                b63 b63Var = (b63) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                z71 z71Var = (z71) this.e;
                boolean z8 = this.b;
                HashSet hashSet = (HashSet) this.f;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.h;
                if (!(tLObject4 instanceof TLRPC.Updates)) {
                    if (!(tLObject4 instanceof TL_phone.groupCall)) {
                        if (tL_error3 != null) {
                            g19.v(b63Var.H, b63Var.K0, tL_error3, false);
                            return;
                        }
                        return;
                    }
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject4;
                    kq7.w1(b63Var.a).q4(groupcall.users, false);
                    kq7.w1(b63Var.a).j4(groupcall.chats, false);
                    if (LaunchActivity.N1 == null) {
                        b63Var.W1 = false;
                        z71Var.setLoading(false);
                        return;
                    }
                    TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                    TLRPC.GroupCall groupCall = groupcall.call;
                    tL_inputGroupCall.id = groupCall.id;
                    tL_inputGroupCall.access_hash = groupCall.access_hash;
                    b63Var.dismiss();
                    lre.g(LaunchActivity.N1, b63Var.a, tL_inputGroupCall, z8, groupcall.call, hashSet);
                    return;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject4;
                kq7.w1(b63Var.a).q4(updates.users, false);
                kq7.w1(b63Var.a).j4(updates.chats, false);
                ArrayList z0 = kq7.z0(updates, fcc.class);
                int size2 = z0.size();
                int i5 = 0;
                TLRPC.GroupCall groupCall2 = null;
                while (i5 < size2) {
                    Object obj = z0.get(i5);
                    i5++;
                    groupCall2 = ((fcc) obj).call;
                }
                Utilities.d.b(new sz2((Object) b63Var, (Object) updates, (byte) 10));
                if (groupCall2 == null || LaunchActivity.N1 == null) {
                    b63Var.W1 = false;
                    z71Var.setLoading(false);
                    return;
                }
                TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
                tL_inputGroupCall2.id = groupCall2.id;
                tL_inputGroupCall2.access_hash = groupCall2.access_hash;
                b63Var.dismiss();
                lre.g(LaunchActivity.N1, b63Var.a, tL_inputGroupCall2, z8, groupCall2, hashSet);
                return;
            case 8:
                ((j94) this.c).H((rx4) this.e, (TLObject) this.d, (TLRPC.StickerSet) this.f, (TLRPC.Document) this.h, this.b, true);
                return;
            case 9:
                rj4 rj4Var = (rj4) this.c;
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
                    if (rj4Var.b1) {
                        try {
                            GZIPInputStream gZIPInputStream = new GZIPInputStream(new FileInputStream(file5));
                            hk4.q(gZIPInputStream, rj4Var.L0);
                            gZIPInputStream.close();
                            file5.delete();
                            file = rj4Var.L0;
                            z = false;
                            try {
                                rj4Var.b1 = false;
                            } catch (ZipException unused2) {
                                file5 = file;
                                rj4Var.b1 = z;
                                if (rj4Var.b1) {
                                }
                            } catch (Throwable th) {
                                th = th;
                                Typeface typeface = an.a;
                                mk4.g(th, !((th instanceof FileNotFoundException) || (th instanceof EOFException)));
                                if (a41.a) {
                                    mk4.d("unable to ungzip temp = " + file5 + " to final = " + rj4Var.M0);
                                }
                                file5 = file;
                                if (rj4Var.b1) {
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
                    if (rj4Var.b1) {
                        Utilities.d.b(new hj4(rj4Var, b3));
                        return;
                    }
                    if (rj4Var.q0 instanceof TLRPC.TL_theme) {
                        try {
                            renameTo = an.E(file5, rj4Var.M0);
                        } catch (Exception e2) {
                            mk4.g(e2, true);
                            z2 = false;
                            if (!z2) {
                                try {
                                    z2 = an.E(file5, rj4Var.M0);
                                    if (z2) {
                                    }
                                } catch (Throwable th3) {
                                    mk4.g(th3, true);
                                }
                            }
                            if (z2) {
                            }
                            Utilities.d.b(new mj4(rj4Var, z9, b4));
                            return;
                        }
                    } else {
                        try {
                            if (rj4Var.d1 != null) {
                                synchronized (rj4.n1) {
                                    try {
                                        rj4Var.M0 = new File(rj4Var.U0, rj4Var.t);
                                        int i6 = 1;
                                        while (rj4Var.M0.exists()) {
                                            int lastIndexOf = rj4Var.t.lastIndexOf(46);
                                            rj4Var.M0 = new File(rj4Var.U0, lastIndexOf > 0 ? rj4Var.t.substring(0, lastIndexOf) + " (" + i6 + ")" + rj4Var.t.substring(lastIndexOf) : rj4Var.t + " (" + i6 + ")");
                                            i6++;
                                        }
                                    } finally {
                                    }
                                }
                            }
                            renameTo = file5.renameTo(rj4Var.M0);
                        } catch (Exception e3) {
                            mk4.g(e3, true);
                            z2 = false;
                            if (!z2) {
                            }
                            if (z2) {
                            }
                            Utilities.d.b(new mj4(rj4Var, z9, b4));
                            return;
                        }
                    }
                    z2 = renameTo;
                    if (!z2 && rj4Var.n0 == 3) {
                        z2 = an.E(file5, rj4Var.M0);
                        if (z2) {
                            rj4Var.M0.delete();
                        }
                    }
                    if (z2) {
                        rj4Var.P0 = true;
                        if (rj4Var.d1 != null && rj4Var.M0.exists()) {
                            fk4 fk4Var = rj4Var.h0;
                            xz xzVar = rj4Var.d1;
                            File file6 = rj4Var.M0;
                            uk4 uk4Var = fk4Var.e.d;
                            long j = xzVar.b;
                            int i7 = xzVar.c;
                            byte b5 = xzVar.d;
                            String file7 = file6 != null ? file6.toString() : null;
                            uk4Var.getClass();
                            uk4Var.i(new rk4(uk4Var, j, i7, b5, file7, 0));
                        }
                    } else {
                        if (a41.a) {
                            mk4.d("unable to rename temp = " + file5 + " to final = " + rj4Var.M0 + " retry = " + rj4Var.n0);
                        }
                        int i8 = rj4Var.n0 + 1;
                        rj4Var.n0 = i8;
                        if (i8 < 3) {
                            rj4Var.Z = (byte) 1;
                            Utilities.d.c(new mj4(rj4Var, z9, (byte) 0), 200L);
                            return;
                        } else {
                            rj4Var.M0 = file5;
                            rj4Var.P0 = false;
                        }
                    }
                }
                Utilities.d.b(new mj4(rj4Var, z9, b4));
                return;
            case 10:
                hd7 hd7Var = (hd7) this.c;
                Pair pair = (Pair) this.d;
                hd7Var.b.i.x(((Integer) pair.first).intValue(), (xc7) pair.second, (kn6) this.e, (p67) this.f, (IOException) this.h, this.b);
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
                krd krdVar = (krd) this.f;
                if (!TextUtils.equals(str6, str7) && (!z10 || !hashSet2.contains(str6))) {
                    b4 = 0;
                }
                c8Var.setRightIcon(b4 != 0 ? R.drawable.news_menu_check : 0);
                if (b4 != 0 && c8Var.getRightIcon() != null) {
                    c8Var.getRightIcon().setColorFilter(new PorterDuffColorFilter(ord.u0(ord.A6, krdVar), PorterDuff.Mode.SRC_IN));
                }
                c8Var.setPadding(an.M(16.0f), 0, an.M(15.0f), 0);
                return;
            case 13:
                m18 m18Var = (m18) this.c;
                pj6 pj6Var = (pj6) this.d;
                boolean z11 = this.b;
                String str8 = (String) this.h;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                if (m18Var.a.getParentActivity() != null) {
                    y66 L = y66.L(m18Var.a, pj6Var);
                    ica e4 = m18Var.e(L);
                    if (z11 && m18Var.a().r4.D0.f) {
                        str = null;
                        r8 = 0;
                        L.b(R.drawable.ic_gram, qo6.M0(2131742439, null), new i18(m18Var, str8, b), false);
                    } else {
                        str = null;
                        r8 = 0;
                    }
                    L.b(R.drawable.msg_copy, qo6.M0(2131742595, str), new j18(m18Var, e4, str8, r8), r8);
                    if (z11) {
                        L.b(R.drawable.msg_search, qo6.M0(2131742309, str), new i18(m18Var, str8, b3), r8);
                        L.k();
                        if (userArr[r8] != null) {
                            L.j(m18Var.a.getCurrentAccount(), userArr[r8].id, new vq7(m18Var, userArr, (byte) 27));
                        } else {
                            L.p(13, -1, qo6.M0(2131742642, null));
                        }
                    }
                    m18Var.h(e4, L, pj6Var, characterStyle, null);
                    return;
                }
                return;
            case 14:
                geb gebVar = (geb) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                pg5 pg5Var = (pg5) this.f;
                TwoStepVerificationActivity twoStepVerificationActivity2 = (TwoStepVerificationActivity) this.h;
                boolean z12 = this.b;
                TLObject tLObject5 = (TLObject) this.d;
                long j2 = gebVar.R1;
                if (gebVar.getContext() != null) {
                    if (tL_error4 != null && pg5Var != null && tL_error4.text.startsWith("TMP_PASSWORD")) {
                        pg5Var.a(Boolean.TRUE);
                        return;
                    }
                    if (pg5Var != null) {
                        pg5Var.a(Boolean.FALSE);
                    }
                    if (tL_error4 != null) {
                        gebVar.P1(tL_error4, twoStepVerificationActivity2, z12);
                        return;
                    }
                    if (twoStepVerificationActivity2 != null) {
                        twoStepVerificationActivity2.B0();
                        twoStepVerificationActivity2.finishFragment();
                    }
                    if (tLObject5 instanceof xoc) {
                        g31.w(gebVar.getContext(), ((xoc) tLObject5).url, false);
                        return;
                    }
                    if (!(tLObject5 instanceof TLRPC.TL_boolTrue)) {
                        if (tLObject5 instanceof TLRPC.TL_boolFalse) {
                            x51.c0("NULL_ERROR");
                            return;
                        }
                        return;
                    }
                    TL_stars.TL_starGiftUnique A1 = gebVar.A1();
                    c F = c.F(gebVar.a);
                    if (A1 != null) {
                        str2 = A1.gift_address;
                        str3 = A1.slug;
                    } else {
                        str2 = null;
                        str3 = null;
                    }
                    od5 od5Var = F.C;
                    an.r(od5Var);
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
                        an.i3(od5Var, jArr[i9]);
                    }
                    long e5 = mfe.h(gebVar.a).e();
                    sgb.v(gebVar.a, false).M(e5);
                    if (j2 != 0 && j2 != e5) {
                        sgb.v(gebVar.a, false).M(j2);
                    }
                    if (A1 != null && !TextUtils.isEmpty(A1.slug)) {
                        u98.z(gebVar.a, A1.slug, true, null);
                        an.h3(new kta((Object) new wbb((byte) 0), (Object) A1.getDocument(), (Object) qo6.M0(2131749979, null), (byte) 17));
                    }
                    gebVar.dismiss();
                    return;
                }
                return;
            default:
                tze tzeVar = (tze) this.c;
                int[] iArr = (int[]) this.d;
                int[] iArr2 = (int[]) this.e;
                int[] iArr3 = (int[]) this.f;
                int[] iArr4 = (int[]) this.h;
                boolean z13 = this.b;
                kv3 kv3Var = v1f.a;
                int i10 = 0;
                while (true) {
                    int i11 = e38.J4;
                    if (i10 >= 288) {
                        int i12 = 0;
                        while (i12 < 288) {
                            for (int i13 = i2; i13 < 288; i13++) {
                                iArr4[i13] = iArr3[(i13 * e38.K4) + i12];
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
                                iArr3[(i14 * e38.K4) + i12] = v1f.b[i15];
                                i14++;
                                i11 = e38.J4;
                                i2 = 0;
                            }
                            i12++;
                            i11 = e38.J4;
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
                                    int i22 = ((255 - i21) * max2) / e38.d4;
                                    int i23 = i21 + i22;
                                    int i24 = ((i20 >> 16) & e38.d4) * i21;
                                    int i25 = i22 * e38.d4;
                                    c = c2;
                                    i20 = ((((i20 & e38.d4) * i21) + i25) / i23) | (i23 << 24) | (((i24 + i25) / i23) << 16) | ((((((i20 >> 8) & e38.d4) * i21) + i25) / i23) << 8);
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
                                Bitmap createBitmap = Bitmap.createBitmap(iArr2, e38.K4, e38.K4, Bitmap.Config.ARGB_8888);
                                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 128, 128, true);
                                Bitmap extractAlpha = createScaledBitmap.extractAlpha();
                                bitmap = Bitmap.createBitmap(e38.F2, e38.F2, Bitmap.Config.ALPHA_8);
                                Paint paint = new Paint(1);
                                paint.setMaskFilter(new BlurMaskFilter(5.0f, BlurMaskFilter.Blur.NORMAL));
                                new Canvas(bitmap).drawBitmap(extractAlpha, 24.0f, 24.0f, paint);
                                createBitmap.recycle();
                                createScaledBitmap.recycle();
                                extractAlpha.recycle();
                                an.h3(new yle(tzeVar, iArr2, bitmap, (byte) 19));
                                return;
                            }
                        }
                        bitmap = null;
                        an.h3(new yle(tzeVar, iArr2, bitmap, (byte) 19));
                        return;
                    }
                    int i28 = i10 * e38.K4;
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

    public /* synthetic */ roa(rx1 rx1Var, df dfVar, boolean[] zArr, boolean z, vh7 vh7Var, TLRPC.TL_webPage tL_webPage) {
        this.a = (byte) 4;
        this.f = rx1Var;
        this.c = dfVar;
        this.d = zArr;
        this.b = z;
        this.e = vh7Var;
        this.h = tL_webPage;
    }

    public /* synthetic */ roa(rx1 rx1Var, wf2 wf2Var, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        this.a = (byte) 3;
        this.f = rx1Var;
        this.c = wf2Var;
        this.b = z;
        this.h = str;
        this.d = userArr;
        this.e = characterStyle;
    }

    public /* synthetic */ roa(od2 od2Var, wzc wzcVar, TLObject tLObject, cgc cgcVar, boolean z, TLRPC.TL_error tL_error) {
        this.a = (byte) 5;
        this.c = od2Var;
        this.e = wzcVar;
        this.d = tLObject;
        this.f = cgcVar;
        this.b = z;
        this.h = tL_error;
    }

    public /* synthetic */ roa(b03 b03Var, boolean z, ArrayList arrayList, HashMap hashMap, HashMap hashMap2, ArrayList arrayList2) {
        this.a = (byte) 6;
        this.c = b03Var;
        this.b = z;
        this.d = arrayList;
        this.e = hashMap;
        this.f = hashMap2;
        this.h = arrayList2;
    }

    public /* synthetic */ roa(b63 b63Var, TLObject tLObject, z71 z71Var, boolean z, HashSet hashSet, TLRPC.TL_error tL_error) {
        this.a = (byte) 7;
        this.c = b63Var;
        this.d = tLObject;
        this.e = z71Var;
        this.b = z;
        this.f = hashSet;
        this.h = tL_error;
    }

    public /* synthetic */ roa(byte b, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, boolean z) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = z;
        this.h = obj5;
    }

    public /* synthetic */ roa(m18 m18Var, pj6 pj6Var, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        this.a = (byte) 13;
        this.c = m18Var;
        this.d = pj6Var;
        this.b = z;
        this.h = str;
        this.e = userArr;
        this.f = characterStyle;
    }

    public /* synthetic */ roa(KeyEvent.Callback callback, TLRPC.TL_error tL_error, Object obj, Object obj2, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.c = callback;
        this.e = tL_error;
        this.f = obj;
        this.h = obj2;
        this.b = z;
        this.d = tLObject;
    }

    public /* synthetic */ roa(Object obj, Object obj2, Object obj3, Object obj4, Serializable serializable, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = serializable;
        this.b = z;
    }

    public /* synthetic */ roa(String str, String str2, boolean z, HashSet hashSet, c8 c8Var, krd krdVar) {
        this.a = (byte) 12;
        this.h = str;
        this.c = str2;
        this.b = z;
        this.d = hashSet;
        this.e = c8Var;
        this.f = krdVar;
    }
}
