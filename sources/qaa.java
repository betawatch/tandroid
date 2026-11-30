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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qaa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ qaa(a34 a34Var, cq4 cq4Var, TLObject tLObject, TLRPC.StickerSet stickerSet, TLRPC.Document document, boolean z) {
        this.a = (byte) 8;
        this.c = a34Var;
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
        ik6 ik6Var;
        ik6 ik6Var2;
        SparseIntArray sparseIntArray;
        ik6 ik6Var3;
        boolean z;
        int i;
        ik6 ik6Var4;
        ArrayList arrayList2;
        int i2;
        ik6 ik6Var5;
        long j;
        ik6 ik6Var6;
        qaa qaaVar = this;
        ef7 ef7Var = (ef7) qaaVar.c;
        TLRPC.TL_messages_dialogs tL_messages_dialogs = (TLRPC.TL_messages_dialogs) qaaVar.d;
        ik6 ik6Var7 = (ik6) qaaVar.e;
        ik6 ik6Var8 = (ik6) qaaVar.f;
        LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) qaaVar.h;
        ArrayList arrayList3 = ef7Var.y;
        SparseIntArray sparseIntArray2 = ef7Var.S1;
        ik6 ik6Var9 = ef7Var.S;
        ik6 ik6Var10 = ef7Var.T;
        SparseArray sparseArray = ef7Var.V;
        y8c y8cVar = ef7Var.j4;
        ik6 ik6Var11 = ef7Var.R;
        Long l = 0L;
        long j2 = 0;
        ef7Var.j4(tL_messages_dialogs.users, true);
        ef7Var.c4(tL_messages_dialogs.chats, true);
        int i3 = 0;
        while (i3 < ik6Var7.m()) {
            Long l2 = l;
            long j3 = ik6Var7.j(i3);
            if (g11.a) {
                longSparseIntArray = longSparseIntArray2;
                ed4.b("processDialogsUpdate " + j3);
            } else {
                longSparseIntArray = longSparseIntArray2;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) ik6Var7.n(i3);
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) ik6Var11.f(j3);
            ArrayList arrayList4 = arrayList3;
            ArrayList arrayList5 = (ArrayList) ik6Var8.f(dialog.id);
            boolean z2 = qaaVar.b;
            if (dialog2 == null) {
                if (g11.a) {
                    ed4.b("processDialogsUpdate dialog null");
                }
                ik6Var = ik6Var7;
                sparseIntArray2.put(dialog.folder_id, sparseIntArray2.get(dialog.folder_id, 0) + 1);
                ik6Var11.k(j3, dialog);
                ik6Var9.k(j3, arrayList5);
                if (arrayList5 == null || arrayList5.size() <= 0) {
                    ik6Var2 = ik6Var8;
                    if (z2) {
                        ef7Var.J(dialog, null, j2);
                    }
                    if (g11.a) {
                        ed4.b("processDialogsUpdate new message is null");
                    }
                } else {
                    int i4 = 0;
                    while (i4 < arrayList5.size()) {
                        a77 a77Var = (a77) arrayList5.get(i4);
                        if (a77Var != null) {
                            ik6Var6 = ik6Var8;
                            if (a77Var.k.peer_id.channel_id == j2) {
                                sparseArray.put(a77Var.e1(), a77Var);
                                ef7Var.O = Math.min(ef7Var.O, a77Var.k.date);
                                long j4 = a77Var.k.random_id;
                                if (j4 != j2) {
                                    ik6Var10.k(j4, a77Var);
                                }
                            }
                        } else {
                            ik6Var6 = ik6Var8;
                        }
                        i4++;
                        ik6Var8 = ik6Var6;
                    }
                    ik6Var2 = ik6Var8;
                    if (g11.a) {
                        ed4.b("processDialogsUpdate new message not null");
                    }
                }
                if (y8cVar.u(j3)) {
                    y8cVar.d(j3);
                }
                sparseIntArray = sparseIntArray2;
                ik6Var4 = ik6Var9;
                i = i3;
            } else {
                ik6Var = ik6Var7;
                ik6Var2 = ik6Var8;
                if (g11.a) {
                    ed4.b("processDialogsUpdate dialog not null");
                }
                dialog2.unread_count = dialog.unread_count;
                int i5 = dialog2.unread_mentions_count;
                int i6 = dialog.unread_mentions_count;
                sparseIntArray = sparseIntArray2;
                if (i5 != i6) {
                    dialog2.unread_mentions_count = i6;
                    ik6 ik6Var12 = ik6Var9;
                    if (ef7Var.n0.contains(Long.valueOf(dialog2.id))) {
                        ik6Var3 = ik6Var12;
                        ef7Var.getNotificationCenter().k(lq7.e1, Long.valueOf(dialog2.id), l2, Integer.valueOf(dialog2.unread_mentions_count));
                    } else {
                        ik6Var3 = ik6Var12;
                    }
                } else {
                    ik6Var3 = ik6Var9;
                }
                int i7 = dialog2.unread_reactions_count;
                int i8 = dialog.unread_reactions_count;
                if (i7 != i8) {
                    dialog2.unread_reactions_count = i8;
                    ef7Var.getNotificationCenter().k(lq7.b5, Long.valueOf(dialog2.id), l2, Integer.valueOf(dialog2.unread_reactions_count), null);
                }
                int i9 = dialog2.unread_poll_votes_count;
                int i10 = dialog.unread_poll_votes_count;
                if (i9 != i10) {
                    dialog2.unread_poll_votes_count = i10;
                    ef7Var.getNotificationCenter().k(lq7.c5, Long.valueOf(dialog2.id), l2, Integer.valueOf(dialog2.unread_poll_votes_count), null);
                }
                ik6 ik6Var13 = ik6Var3;
                ArrayList arrayList6 = (ArrayList) ik6Var13.f(j3);
                for (int i11 = 0; arrayList6 != null && i11 < arrayList6.size(); i11++) {
                    if (arrayList6.get(i11) != null && ((a77) arrayList6.get(i11)).Z) {
                        z = true;
                        break;
                    }
                }
                z = false;
                if (g11.a) {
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
                    ed4.b(sb.toString());
                    ed4.b("processDialogsUpdate oldMsgDeleted " + z);
                } else {
                    i = i3;
                }
                if (arrayList6 == null || dialog2.top_message > 0) {
                    if (!z && dialog.top_message <= dialog2.top_message) {
                        if ((arrayList6 == null) == (arrayList5 == null) && (arrayList6 == null || arrayList5 == null || arrayList6.size() == arrayList5.size())) {
                            ik6Var4 = ik6Var13;
                            if (z2 && arrayList5 == null) {
                                j = 0;
                                ef7Var.J(dialog, null, 0L);
                                if (!g11.a) {
                                    ed4.b("processDialogsUpdate new messages are null");
                                }
                                i3 = i + 1;
                                qaaVar = this;
                                j2 = j;
                                l = l2;
                                longSparseIntArray2 = longSparseIntArray;
                                arrayList3 = arrayList4;
                                ik6Var7 = ik6Var;
                                ik6Var8 = ik6Var2;
                                sparseIntArray2 = sparseIntArray;
                                ik6Var9 = ik6Var4;
                            }
                        }
                    }
                    ik6Var11.k(j3, dialog);
                    ik6Var13.k(j3, arrayList5);
                    int i12 = 0;
                    while (arrayList6 != null && i12 < arrayList6.size()) {
                        a77 a77Var2 = (a77) arrayList6.get(i12);
                        if (a77Var2 != null) {
                            i2 = i12;
                            ik6Var5 = ik6Var13;
                            if (a77Var2.k.peer_id.channel_id == 0) {
                                sparseArray.remove(a77Var2.e1());
                                long j5 = a77Var2.k.random_id;
                                if (j5 != 0) {
                                    ik6Var10.l(j5);
                                }
                            }
                        } else {
                            i2 = i12;
                            ik6Var5 = ik6Var13;
                        }
                        i12 = i2 + 1;
                        ik6Var13 = ik6Var5;
                    }
                    ik6Var4 = ik6Var13;
                    if (arrayList5 != null) {
                        int i13 = 0;
                        while (i13 < arrayList5.size()) {
                            a77 a77Var3 = (a77) arrayList5.get(i13);
                            int i14 = 0;
                            while (arrayList6 != null && i14 < arrayList6.size()) {
                                a77 a77Var4 = (a77) arrayList6.get(i14);
                                if (a77Var4 != null) {
                                    arrayList2 = arrayList6;
                                    if (a77Var4.e1() == a77Var3.e1()) {
                                        a77Var3.Z = a77Var4.Z;
                                        break;
                                    }
                                } else {
                                    arrayList2 = arrayList6;
                                }
                                i14++;
                                arrayList6 = arrayList2;
                            }
                            arrayList2 = arrayList6;
                            if (a77Var3 != null && a77Var3.k.peer_id.channel_id == 0) {
                                sparseArray.put(a77Var3.e1(), a77Var3);
                                ef7Var.O = Math.min(ef7Var.O, a77Var3.k.date);
                                long j6 = a77Var3.k.random_id;
                                if (j6 != 0) {
                                    ik6Var10.k(j6, a77Var3);
                                }
                            }
                            i13++;
                            arrayList6 = arrayList2;
                        }
                    }
                    if (y8cVar.u(j3)) {
                        y8cVar.d(j3);
                    }
                    if (z2) {
                        j = 0;
                        ef7Var.J(dialog, null, 0L);
                        if (!g11.a) {
                        }
                        i3 = i + 1;
                        qaaVar = this;
                        j2 = j;
                        l = l2;
                        longSparseIntArray2 = longSparseIntArray;
                        arrayList3 = arrayList4;
                        ik6Var7 = ik6Var;
                        ik6Var8 = ik6Var2;
                        sparseIntArray2 = sparseIntArray;
                        ik6Var9 = ik6Var4;
                    }
                } else {
                    if (z || ef7.D3(arrayList5) > ef7.D3(arrayList6)) {
                        ik6Var11.k(j3, dialog);
                        ik6Var13.k(j3, arrayList5);
                        for (int i15 = 0; i15 < arrayList6.size(); i15++) {
                            a77 a77Var5 = (a77) arrayList6.get(i15);
                            if (a77Var5 != null && a77Var5.k.peer_id.channel_id == 0) {
                                sparseArray.remove(a77Var5.e1());
                            }
                        }
                        if (arrayList5 != null) {
                            for (int i16 = 0; i16 < arrayList5.size(); i16++) {
                                a77 a77Var6 = (a77) arrayList5.get(i16);
                                int i17 = 0;
                                while (true) {
                                    if (i17 >= arrayList6.size()) {
                                        break;
                                    }
                                    a77 a77Var7 = (a77) arrayList6.get(i17);
                                    if (a77Var7 != null && a77Var7.e1() == a77Var6.e1()) {
                                        a77Var6.Z = a77Var7.Z;
                                        break;
                                    }
                                    i17++;
                                }
                                if (a77Var6 != null && a77Var6.k.peer_id.channel_id == 0) {
                                    sparseArray.put(a77Var6.e1(), a77Var6);
                                    ef7Var.O = Math.min(ef7Var.O, a77Var6.k.date);
                                    long j7 = a77Var6.k.random_id;
                                    if (j7 != 0) {
                                        ik6Var10.k(j7, a77Var6);
                                    }
                                }
                            }
                        }
                        for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                            long j8 = ((a77) arrayList6.get(i18)).k.random_id;
                            if (j8 != 0) {
                                ik6Var10.l(j8);
                            }
                        }
                        if (y8cVar.u(j3)) {
                            y8cVar.d(j3);
                        }
                    }
                    ik6Var4 = ik6Var13;
                }
            }
            j = 0;
            i3 = i + 1;
            qaaVar = this;
            j2 = j;
            l = l2;
            longSparseIntArray2 = longSparseIntArray;
            arrayList3 = arrayList4;
            ik6Var7 = ik6Var;
            ik6Var8 = ik6Var2;
            sparseIntArray2 = sparseIntArray;
            ik6Var9 = ik6Var4;
        }
        LongSparseIntArray longSparseIntArray3 = longSparseIntArray2;
        ArrayList arrayList7 = arrayList3;
        arrayList7.clear();
        int m = ik6Var11.m();
        int i19 = 0;
        while (i19 < m) {
            TLRPC.Dialog dialog3 = (TLRPC.Dialog) ik6Var11.n(i19);
            if (ef7Var.u0.h(dialog3.id) >= 0) {
                arrayList = arrayList7;
            } else {
                arrayList = arrayList7;
                arrayList.add(dialog3);
            }
            i19++;
            arrayList7 = arrayList;
        }
        ef7Var.h5(null);
        ef7Var.getNotificationCenter().k(lq7.r, new Object[0]);
        ef7Var.getNotificationsController().J(longSparseIntArray3);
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
                kba kbaVar = (kba) this.c;
                TLObject tLObject = (TLObject) this.d;
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) this.e;
                cv1 cv1Var = (cv1) this.f;
                String str4 = (String) this.h;
                boolean z4 = this.b;
                if (tLObject == null) {
                    jj.n0(cv1Var, str4, false, z4);
                    return;
                }
                if (tLObject instanceof TLRPC.TL_urlAuthResultRequest) {
                    xt7.b(false, kbaVar.currentAccount, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultRequest) tLObject, null, null, null, false, null);
                    return;
                } else if (tLObject instanceof TLRPC.TL_urlAuthResultAccepted) {
                    xt7.b(false, kbaVar.currentAccount, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultAccepted) tLObject, null, null, null, false, null);
                    return;
                } else {
                    if (tLObject instanceof TLRPC.TL_urlAuthResultDefault) {
                        jj.n0(cv1Var, str4, false, z4);
                        return;
                    }
                    return;
                }
            case 1:
                ((CameraController) this.c).lambda$recordVideo$13(this.d, (CameraController.ICameraView) this.e, (File) this.f, this.b, (Runnable) this.h);
                return;
            case 2:
                kj1 kj1Var = (kj1) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                Activity activity = (Activity) this.h;
                boolean z5 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error == null) {
                    twoStepVerificationActivity.s0();
                    twoStepVerificationActivity.finishFragment();
                    if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueWithdrawalUrl) {
                        n01.u(kj1Var.getContext(), ((TLRPC.TL_payments_starsRevenueWithdrawalUrl) tLObject2).url);
                        if (z5) {
                            kj1Var.I(true);
                        }
                    }
                    kj1Var.K();
                    return;
                }
                if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                    if ("SRP_ID_INVALID".equals(tL_error.text)) {
                        ConnectionsManager.getInstance(kj1Var.o0).sendRequest(new TL_account.getPassword(), new xi1((Object) kj1Var, (Object) twoStepVerificationActivity, z5, (byte) 0), 8);
                        return;
                    }
                    twoStepVerificationActivity.s0();
                    twoStepVerificationActivity.finishFragment();
                    e31.e0(tL_error);
                    return;
                }
                twoStepVerificationActivity.s0();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                alertDialog$Builder.a.S = xd6.M0(2131751254, null);
                LinearLayout linearLayout = new LinearLayout(activity);
                linearLayout.setPadding(hl.M(24.0f), hl.M(2.0f), hl.M(24.0f), 0);
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                TextView textView = new TextView(activity);
                int i3 = xrb.j5;
                vsb.X(textView, i3, null);
                textView.setTextSize(1, 16.0f);
                textView.setGravity((xd6.a0 ? 5 : 3) | 48);
                textView.setText(hl.T2(xd6.M0(2131742414, null)));
                linearLayout.addView(textView, rwe.o(-1, -2));
                LinearLayout linearLayout2 = new LinearLayout(activity);
                linearLayout2.setOrientation(0);
                linearLayout.addView(linearLayout2, rwe.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                ImageView imageView = new ImageView(activity);
                imageView.setImageResource(R.drawable.list_circle);
                imageView.setPadding(xd6.a0 ? hl.M(11.0f) : 0, hl.M(9.0f), xd6.a0 ? 0 : hl.M(11.0f), 0);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                vsb.s(imageView, i3, null, mode);
                TextView textView2 = new TextView(activity);
                vsb.X(textView2, i3, null);
                textView2.setTextSize(1, 16.0f);
                textView2.setGravity((xd6.a0 ? 5 : 3) | 48);
                textView2.setText(hl.T2(xd6.M0(2131751257, null)));
                if (xd6.a0) {
                    linearLayout2.addView(textView2, rwe.o(-1, -2));
                    linearLayout2.addView(imageView, rwe.r(-2, -2, 5));
                } else {
                    linearLayout2.addView(imageView, rwe.o(-2, -2));
                    linearLayout2.addView(textView2, rwe.o(-1, -2));
                }
                LinearLayout l = se4.l(activity, 0);
                linearLayout.addView(l, rwe.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                ImageView imageView2 = new ImageView(activity);
                imageView2.setImageResource(R.drawable.list_circle);
                imageView2.setPadding(xd6.a0 ? hl.M(11.0f) : 0, hl.M(9.0f), xd6.a0 ? 0 : hl.M(11.0f), 0);
                vsb.s(imageView2, i3, null, mode);
                TextView textView3 = new TextView(activity);
                vsb.X(textView3, i3, null);
                textView3.setTextSize(1, 16.0f);
                textView3.setGravity((xd6.a0 ? 5 : 3) | 48);
                textView3.setText(hl.T2(xd6.M0(2131751256, null)));
                if (xd6.a0) {
                    l.addView(textView3, rwe.o(-1, -2));
                    i = 5;
                    l.addView(imageView2, rwe.r(-2, -2, 5));
                } else {
                    i = 5;
                    l.addView(imageView2, rwe.o(-2, -2));
                    l.addView(textView3, rwe.o(-1, -2));
                }
                if ("PASSWORD_MISSING".equals(tL_error.text)) {
                    alertDialog$Builder.j(xd6.M0(2131751248, null), new oi1(kj1Var));
                    alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                } else {
                    TextView textView4 = new TextView(activity);
                    vsb.X(textView4, i3, null);
                    textView4.setTextSize(1, 16.0f);
                    jl9.p(textView4, (xd6.a0 ? i : 3) | 48, null, 2131751255);
                    linearLayout.addView(textView4, rwe.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                    alertDialog$Builder.g(xd6.M0(2131747550, null), null);
                }
                twoStepVerificationActivity.showDialog(alertDialog$Builder.a);
                return;
            case 3:
                ((cv1) this.f).X8((fc2) this.c, this.b, (String) this.h, (TLRPC.User[]) this.d, (CharacterStyle) this.e);
                return;
            case 4:
                cv1 cv1Var2 = (cv1) this.f;
                id idVar = (id) this.c;
                boolean[] zArr = (boolean[]) this.d;
                boolean z6 = this.b;
                a77 a77Var = (a77) this.e;
                TLRPC.TL_webPage tL_webPage = (TLRPC.TL_webPage) this.h;
                try {
                    idVar.dismiss();
                } catch (Throwable unused) {
                }
                if (zArr[0]) {
                    return;
                }
                if (z6) {
                    cv1Var2.createArticleViewer(false).L(a77Var, tL_webPage, null, null);
                    return;
                }
                try {
                    hl.s2(a77Var, cv1Var2.getParentActivity(), cv1Var2.Da, false);
                    return;
                } catch (Exception e) {
                    ed4.g(e, true);
                    cv1Var2.E4(a77Var);
                    return;
                }
            case 5:
                z92 z92Var = (z92) this.c;
                TLRPC.TL_channels_toggleUsername tL_channels_toggleUsername = (TLRPC.TL_channels_toggleUsername) this.e;
                TLObject tLObject3 = (TLObject) this.d;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.f;
                boolean z7 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                ba2 ba2Var = z92Var.a;
                ca2 ca2Var = ba2Var.i3;
                ca2Var.Q.remove(tL_channels_toggleUsername.username);
                if (tLObject3 instanceof TLRPC.TL_boolTrue) {
                    ba2Var.C1(tL_username, !z7, false);
                } else if (tL_error2 == null || !"USERNAMES_ACTIVE_TOO_MUCH".equals(tL_error2.text)) {
                    ba2Var.C1(tL_username, z7, true);
                    ca2Var.a0();
                } else {
                    hl.d3(new jc7(z92Var, tL_username, z7, b));
                }
                ca2Var.getMessagesController().H5(ca2Var.Y, tL_username.username, tL_username.active);
                return;
            case 6:
                wv2 wv2Var = (wv2) this.c;
                boolean z8 = this.b;
                ArrayList arrayList = (ArrayList) this.d;
                HashMap hashMap = (HashMap) this.e;
                HashMap hashMap2 = (HashMap) this.f;
                ArrayList arrayList2 = (ArrayList) this.h;
                if (z8) {
                    int size = arrayList.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        TLRPC.User X1 = wv2Var.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i4)).user_id));
                        if (X1 != null && !TextUtils.isEmpty(X1.phone)) {
                            String str5 = X1.phone;
                            tv2 tv2Var = (tv2) hashMap.get(str5.substring(Math.max(0, str5.length() - 7)));
                            if (tv2Var == null) {
                                String a = tv2.a(X1.first_name, X1.last_name);
                                ArrayList arrayList3 = (ArrayList) hashMap2.get(a);
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                    hashMap2.put(a, arrayList3);
                                    arrayList2.add(a);
                                }
                                arrayList3.add(X1);
                            } else if (tv2Var.m == null) {
                                tv2Var.m = X1;
                            }
                        }
                    }
                }
                Collator u = wv2.u();
                Iterator it = hashMap2.values().iterator();
                while (it.hasNext()) {
                    Collections.sort((ArrayList) it.next(), new kn0(u, (byte) 3));
                }
                Collections.sort(arrayList2, new kn0(u, b2));
                hl.d3(new iv2(wv2Var, arrayList2, hashMap, hashMap2));
                return;
            case 7:
                t13 t13Var = (t13) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                d51 d51Var = (d51) this.e;
                boolean z9 = this.b;
                HashSet hashSet = (HashSet) this.f;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.h;
                if (!(tLObject4 instanceof TLRPC.Updates)) {
                    if (!(tLObject4 instanceof TL_phone.groupCall)) {
                        if (tL_error3 != null) {
                            tn8.u(t13Var.F, t13Var.J0, tL_error3, false);
                            return;
                        }
                        return;
                    }
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject4;
                    ef7.s1(t13Var.a).j4(groupcall.users, false);
                    ef7.s1(t13Var.a).c4(groupcall.chats, false);
                    if (LaunchActivity.H1 == null) {
                        t13Var.X1 = false;
                        d51Var.setLoading(false);
                        return;
                    }
                    TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                    TLRPC.GroupCall groupCall = groupcall.call;
                    tL_inputGroupCall.id = groupCall.id;
                    tL_inputGroupCall.access_hash = groupCall.access_hash;
                    t13Var.dismiss();
                    yoc.g(LaunchActivity.H1, t13Var.a, tL_inputGroupCall, z9, groupcall.call, hashSet);
                    return;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject4;
                ef7.s1(t13Var.a).j4(updates.users, false);
                ef7.s1(t13Var.a).c4(updates.chats, false);
                ArrayList y0 = ef7.y0(updates, TL_update.TL_updateGroupCall.class);
                int size2 = y0.size();
                int i5 = 0;
                TLRPC.GroupCall groupCall2 = null;
                while (i5 < size2) {
                    Object obj = y0.get(i5);
                    i5++;
                    groupCall2 = ((TL_update.TL_updateGroupCall) obj).call;
                }
                Utilities.d.c(new mv2((Object) t13Var, (Object) updates, (byte) 10));
                if (groupCall2 == null || LaunchActivity.H1 == null) {
                    t13Var.X1 = false;
                    d51Var.setLoading(false);
                    return;
                }
                TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
                tL_inputGroupCall2.id = groupCall2.id;
                tL_inputGroupCall2.access_hash = groupCall2.access_hash;
                t13Var.dismiss();
                yoc.g(LaunchActivity.H1, t13Var.a, tL_inputGroupCall2, z9, groupCall2, hashSet);
                return;
            case 8:
                ((a34) this.c).I((cq4) this.e, (TLObject) this.d, (TLRPC.StickerSet) this.f, (TLRPC.Document) this.h, this.b, true);
                return;
            case 9:
                jc4 jc4Var = (jc4) this.c;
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
                    if (jc4Var.a1) {
                        try {
                            GZIPInputStream gZIPInputStream = new GZIPInputStream(new FileInputStream(file5));
                            zc4.p(gZIPInputStream, jc4Var.K0);
                            gZIPInputStream.close();
                            file5.delete();
                            file = jc4Var.K0;
                            z = false;
                            try {
                                jc4Var.a1 = false;
                            } catch (ZipException unused2) {
                                file5 = file;
                                jc4Var.a1 = z;
                                if (jc4Var.a1) {
                                }
                            } catch (Throwable th) {
                                th = th;
                                Typeface typeface = hl.a;
                                ed4.g(th, !((th instanceof FileNotFoundException) || (th instanceof EOFException)));
                                if (g11.a) {
                                    ed4.d("unable to ungzip temp = " + file5 + " to final = " + jc4Var.L0);
                                }
                                file5 = file;
                                if (jc4Var.a1) {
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
                    if (jc4Var.a1) {
                        Utilities.d.c(new zb4(jc4Var, b3));
                        return;
                    }
                    if (jc4Var.p0 instanceof TLRPC.TL_theme) {
                        try {
                            E = hl.E(file5, jc4Var.L0);
                        } catch (Exception e2) {
                            ed4.g(e2, true);
                            z2 = false;
                            if (!z2) {
                            }
                            if (z2) {
                            }
                            Utilities.d.c(new ec4(jc4Var, z10, c3 == true ? 1 : 0));
                            return;
                        }
                    } else {
                        try {
                            if (jc4Var.c1 != null) {
                                synchronized (jc4.m1) {
                                    try {
                                        jc4Var.L0 = new File(jc4Var.T0, jc4Var.s);
                                        int i6 = 1;
                                        while (jc4Var.L0.exists()) {
                                            int lastIndexOf = jc4Var.s.lastIndexOf(46);
                                            jc4Var.L0 = new File(jc4Var.T0, lastIndexOf > 0 ? jc4Var.s.substring(0, lastIndexOf) + " (" + i6 + ")" + jc4Var.s.substring(lastIndexOf) : jc4Var.s + " (" + i6 + ")");
                                            i6++;
                                        }
                                    } finally {
                                    }
                                }
                            }
                            E = file5.renameTo(jc4Var.L0);
                        } catch (Exception e3) {
                            ed4.g(e3, true);
                            z2 = false;
                            if (!z2) {
                                try {
                                    z2 = hl.E(file5, jc4Var.L0);
                                    if (z2) {
                                    }
                                } catch (Throwable th3) {
                                    ed4.g(th3, true);
                                }
                            }
                            if (z2) {
                            }
                            Utilities.d.c(new ec4(jc4Var, z10, c3 == true ? 1 : 0));
                            return;
                        }
                    }
                    z2 = E;
                    if (!z2 && jc4Var.m0 == 3) {
                        z2 = hl.E(file5, jc4Var.L0);
                        if (z2) {
                            jc4Var.L0.delete();
                        }
                    }
                    if (z2) {
                        jc4Var.O0 = true;
                        if (jc4Var.c1 != null && jc4Var.L0.exists()) {
                            xc4 xc4Var = jc4Var.g0;
                            wx wxVar = jc4Var.c1;
                            File file6 = jc4Var.L0;
                            kd4 kd4Var = xc4Var.e.d;
                            long j = wxVar.b;
                            int i7 = wxVar.c;
                            byte b4 = wxVar.d;
                            String file7 = file6 != null ? file6.toString() : null;
                            kd4Var.getClass();
                            kd4Var.h(new id4(kd4Var, j, i7, b4, file7, 0));
                        }
                    } else {
                        if (g11.a) {
                            ed4.d("unable to rename temp = " + file5 + " to final = " + jc4Var.L0 + " retry = " + jc4Var.m0);
                        }
                        int i8 = jc4Var.m0 + 1;
                        jc4Var.m0 = i8;
                        if (i8 < 3) {
                            jc4Var.Y = (byte) 1;
                            Utilities.d.d(new ec4(jc4Var, z10, (byte) 0), 200L);
                            return;
                        } else {
                            jc4Var.L0 = file5;
                            jc4Var.O0 = false;
                        }
                    }
                }
                Utilities.d.c(new ec4(jc4Var, z10, c3 == true ? 1 : 0));
                return;
            case 10:
                k27 k27Var = (k27) this.c;
                Pair pair = (Pair) this.d;
                k27Var.b.i.w(((Integer) pair.first).intValue(), (a27) pair.second, (rc6) this.e, (pv6) this.f, (IOException) this.h, this.b);
                return;
            case 11:
                a();
                return;
            case 12:
                np7 np7Var = (np7) this.c;
                v86 v86Var = (v86) this.d;
                boolean z11 = this.b;
                String str6 = (String) this.h;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                if (np7Var.a.getParentActivity() != null) {
                    jw5 L = jw5.L(np7Var.a, v86Var);
                    dy9 e4 = np7Var.e(L);
                    if (z11 && np7Var.a().l4.v0.f) {
                        str = null;
                        r15 = 0;
                        L.b(R.drawable.ic_gram, xd6.M0(2131742640, null), new ip7(np7Var, str6, b2), false);
                    } else {
                        str = null;
                        r15 = 0;
                    }
                    L.b(R.drawable.msg_copy, xd6.M0(2131742795, str), new kp7(np7Var, e4, str6, r15), r15);
                    if (z11) {
                        L.b(R.drawable.msg_search, xd6.M0(2131742513, str), new ip7(np7Var, str6, b3), r15);
                        L.k();
                        if (userArr[r15] != null) {
                            L.j(np7Var.a.getCurrentAccount(), userArr[r15].id, new co7(np7Var, userArr, b3));
                        } else {
                            L.p(13, -1, xd6.M0(2131742841, null));
                        }
                    }
                    np7Var.h(e4, L, v86Var, characterStyle, null);
                    return;
                }
                return;
            case 13:
                sya syaVar = (sya) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                s65 s65Var = (s65) this.f;
                TwoStepVerificationActivity twoStepVerificationActivity2 = (TwoStepVerificationActivity) this.h;
                boolean z12 = this.b;
                TLObject tLObject5 = (TLObject) this.d;
                long j2 = syaVar.S1;
                if (syaVar.getContext() != null) {
                    if (tL_error4 != null && s65Var != null && tL_error4.text.startsWith("TMP_PASSWORD")) {
                        s65Var.a(Boolean.TRUE);
                        return;
                    }
                    if (s65Var != null) {
                        s65Var.a(Boolean.FALSE);
                    }
                    if (tL_error4 != null) {
                        syaVar.Q1(tL_error4, twoStepVerificationActivity2, z12);
                        return;
                    }
                    if (twoStepVerificationActivity2 != null) {
                        twoStepVerificationActivity2.s0();
                        twoStepVerificationActivity2.finishFragment();
                    }
                    if (tLObject5 instanceof TL_stars.starGiftWithdrawalUrl) {
                        n01.w(syaVar.getContext(), ((TL_stars.starGiftWithdrawalUrl) tLObject5).url, false);
                        return;
                    }
                    if (!(tLObject5 instanceof TLRPC.TL_boolTrue)) {
                        if (tLObject5 instanceof TLRPC.TL_boolFalse) {
                            e31.c0("NULL_ERROR");
                            return;
                        }
                        return;
                    }
                    TL_stars.TL_starGiftUnique B1 = syaVar.B1();
                    c D = c.D(syaVar.a);
                    if (B1 != null) {
                        str2 = B1.gift_address;
                        str3 = B1.slug;
                    } else {
                        str2 = null;
                        str3 = null;
                    }
                    s35 s35Var = D.B;
                    hl.r(s35Var);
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
                        hl.e3(s35Var, jArr[i9]);
                    }
                    long e5 = wec.h(syaVar.a).e();
                    e1b.v(syaVar.a, false).M(e5);
                    if (j2 != 0 && j2 != e5) {
                        e1b.v(syaVar.a, false).M(j2);
                    }
                    if (B1 != null && !TextUtils.isEmpty(B1.slug)) {
                        int i10 = syaVar.a;
                        String str7 = B1.slug;
                        HashMap hashMap3 = lw7.a;
                        if (!TextUtils.isEmpty(str7)) {
                            hl.e3(new po1(i10, 0, str7, z3), lw7.c[0]);
                        }
                        hl.d3(new lwa((Object) new zi6((byte) 29), (Object) B1.getDocument(), (Object) xd6.M0(2131750052, null), (byte) (c4 == true ? 1 : 0)));
                    }
                    syaVar.dismiss();
                    return;
                }
                return;
            default:
                cxc cxcVar = (cxc) this.c;
                int[] iArr = (int[]) this.d;
                int[] iArr2 = (int[]) this.e;
                int[] iArr3 = (int[]) this.f;
                int[] iArr4 = (int[]) this.h;
                boolean z13 = this.b;
                hp3 hp3Var = ezc.a;
                int i11 = 0;
                while (true) {
                    int i12 = lq7.J4;
                    if (i11 >= 288) {
                        int i13 = 0;
                        while (i13 < 288) {
                            for (int i14 = i2; i14 < 288; i14++) {
                                iArr4[i14] = iArr3[(i14 * lq7.K4) + i13];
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
                                iArr3[(i15 * lq7.K4) + i13] = ezc.b[i16];
                                i15++;
                                i2 = 0;
                                i12 = lq7.J4;
                            }
                            i13++;
                            i2 = 0;
                            i12 = lq7.J4;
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
                                    int i23 = ((255 - i22) * max2) / lq7.d4;
                                    int i24 = i22 + i23;
                                    int i25 = ((i21 >> 16) & lq7.d4) * i22;
                                    int i26 = i23 * lq7.d4;
                                    c = c2;
                                    i21 = ((((i21 & lq7.d4) * i22) + i26) / i24) | (i24 << 24) | (((i25 + i26) / i24) << 16) | ((((((i21 >> 8) & lq7.d4) * i22) + i26) / i24) << 8);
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
                                Bitmap createBitmap = Bitmap.createBitmap(iArr2, lq7.K4, lq7.K4, Bitmap.Config.ARGB_8888);
                                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 128, 128, true);
                                Bitmap extractAlpha = createScaledBitmap.extractAlpha();
                                bitmap = Bitmap.createBitmap(lq7.F2, lq7.F2, Bitmap.Config.ALPHA_8);
                                Paint paint = new Paint(1);
                                paint.setMaskFilter(new BlurMaskFilter(5.0f, BlurMaskFilter.Blur.NORMAL));
                                new Canvas(bitmap).drawBitmap(extractAlpha, 24.0f, 24.0f, paint);
                                createBitmap.recycle();
                                createScaledBitmap.recycle();
                                extractAlpha.recycle();
                                hl.d3(new kwc(cxcVar, iArr2, bitmap, (byte) 3));
                                return;
                            }
                        }
                        bitmap = null;
                        hl.d3(new kwc(cxcVar, iArr2, bitmap, (byte) 3));
                        return;
                    }
                    int i29 = i11 * lq7.K4;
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

    public /* synthetic */ qaa(cv1 cv1Var, fc2 fc2Var, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        this.a = (byte) 3;
        this.f = cv1Var;
        this.c = fc2Var;
        this.b = z;
        this.h = str;
        this.d = userArr;
        this.e = characterStyle;
    }

    public /* synthetic */ qaa(z92 z92Var, TLRPC.TL_channels_toggleUsername tL_channels_toggleUsername, TLObject tLObject, TLRPC.TL_username tL_username, boolean z, TLRPC.TL_error tL_error) {
        this.a = (byte) 5;
        this.c = z92Var;
        this.e = tL_channels_toggleUsername;
        this.d = tLObject;
        this.f = tL_username;
        this.b = z;
        this.h = tL_error;
    }

    public /* synthetic */ qaa(wv2 wv2Var, boolean z, ArrayList arrayList, HashMap hashMap, HashMap hashMap2, ArrayList arrayList2) {
        this.a = (byte) 6;
        this.c = wv2Var;
        this.b = z;
        this.d = arrayList;
        this.e = hashMap;
        this.f = hashMap2;
        this.h = arrayList2;
    }

    public /* synthetic */ qaa(t13 t13Var, TLObject tLObject, d51 d51Var, boolean z, HashSet hashSet, TLRPC.TL_error tL_error) {
        this.a = (byte) 7;
        this.c = t13Var;
        this.d = tLObject;
        this.e = d51Var;
        this.b = z;
        this.f = hashSet;
        this.h = tL_error;
    }

    public /* synthetic */ qaa(cv1 cv1Var, id idVar, boolean[] zArr, boolean z, a77 a77Var, TLRPC.TL_webPage tL_webPage) {
        this.a = (byte) 4;
        this.f = cv1Var;
        this.c = idVar;
        this.d = zArr;
        this.b = z;
        this.e = a77Var;
        this.h = tL_webPage;
    }

    public /* synthetic */ qaa(np7 np7Var, v86 v86Var, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        this.a = (byte) 12;
        this.c = np7Var;
        this.d = v86Var;
        this.b = z;
        this.h = str;
        this.e = userArr;
        this.f = characterStyle;
    }

    public /* synthetic */ qaa(KeyEvent.Callback callback, TLRPC.TL_error tL_error, Object obj, Object obj2, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.c = callback;
        this.e = tL_error;
        this.f = obj;
        this.h = obj2;
        this.b = z;
        this.d = tLObject;
    }

    public /* synthetic */ qaa(Object obj, Object obj2, Object obj3, Object obj4, Serializable serializable, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = serializable;
        this.b = z;
    }

    public /* synthetic */ qaa(Object obj, Object obj2, Object obj3, Object obj4, boolean z, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = z;
        this.h = obj5;
    }
}
