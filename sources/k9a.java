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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k9a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ k9a(x24 x24Var, xp4 xp4Var, TLObject tLObject, TLRPC.StickerSet stickerSet, TLRPC.Document document, boolean z) {
        this.a = (byte) 8;
        this.c = x24Var;
        this.e = xp4Var;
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
        ej6 ej6Var;
        ej6 ej6Var2;
        SparseIntArray sparseIntArray;
        ej6 ej6Var3;
        boolean z;
        int i;
        ej6 ej6Var4;
        ArrayList arrayList2;
        int i2;
        ej6 ej6Var5;
        long j;
        ej6 ej6Var6;
        k9a k9aVar = this;
        ce7 ce7Var = (ce7) k9aVar.c;
        TLRPC.TL_messages_dialogs tL_messages_dialogs = (TLRPC.TL_messages_dialogs) k9aVar.d;
        ej6 ej6Var7 = (ej6) k9aVar.e;
        ej6 ej6Var8 = (ej6) k9aVar.f;
        LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) k9aVar.h;
        ArrayList arrayList3 = ce7Var.y;
        SparseIntArray sparseIntArray2 = ce7Var.S1;
        ej6 ej6Var9 = ce7Var.S;
        ej6 ej6Var10 = ce7Var.T;
        SparseArray sparseArray = ce7Var.V;
        r7c r7cVar = ce7Var.j4;
        ej6 ej6Var11 = ce7Var.R;
        Long l = 0L;
        long j2 = 0;
        ce7Var.j4(tL_messages_dialogs.users, true);
        ce7Var.c4(tL_messages_dialogs.chats, true);
        int i3 = 0;
        while (i3 < ej6Var7.m()) {
            Long l2 = l;
            long j3 = ej6Var7.j(i3);
            if (g11.a) {
                longSparseIntArray = longSparseIntArray2;
                yc4.b("processDialogsUpdate " + j3);
            } else {
                longSparseIntArray = longSparseIntArray2;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) ej6Var7.n(i3);
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) ej6Var11.f(j3);
            ArrayList arrayList4 = arrayList3;
            ArrayList arrayList5 = (ArrayList) ej6Var8.f(dialog.id);
            boolean z2 = k9aVar.b;
            if (dialog2 == null) {
                if (g11.a) {
                    yc4.b("processDialogsUpdate dialog null");
                }
                ej6Var = ej6Var7;
                sparseIntArray2.put(dialog.folder_id, sparseIntArray2.get(dialog.folder_id, 0) + 1);
                ej6Var11.k(j3, dialog);
                ej6Var9.k(j3, arrayList5);
                if (arrayList5 == null || arrayList5.size() <= 0) {
                    ej6Var2 = ej6Var8;
                    if (z2) {
                        ce7Var.J(dialog, null, j2);
                    }
                    if (g11.a) {
                        yc4.b("processDialogsUpdate new message is null");
                    }
                } else {
                    int i4 = 0;
                    while (i4 < arrayList5.size()) {
                        y57 y57Var = (y57) arrayList5.get(i4);
                        if (y57Var != null) {
                            ej6Var6 = ej6Var8;
                            if (y57Var.k.peer_id.channel_id == j2) {
                                sparseArray.put(y57Var.e1(), y57Var);
                                ce7Var.O = Math.min(ce7Var.O, y57Var.k.date);
                                long j4 = y57Var.k.random_id;
                                if (j4 != j2) {
                                    ej6Var10.k(j4, y57Var);
                                }
                            }
                        } else {
                            ej6Var6 = ej6Var8;
                        }
                        i4++;
                        ej6Var8 = ej6Var6;
                    }
                    ej6Var2 = ej6Var8;
                    if (g11.a) {
                        yc4.b("processDialogsUpdate new message not null");
                    }
                }
                if (r7cVar.u(j3)) {
                    r7cVar.d(j3);
                }
                sparseIntArray = sparseIntArray2;
                ej6Var4 = ej6Var9;
                i = i3;
            } else {
                ej6Var = ej6Var7;
                ej6Var2 = ej6Var8;
                if (g11.a) {
                    yc4.b("processDialogsUpdate dialog not null");
                }
                dialog2.unread_count = dialog.unread_count;
                int i5 = dialog2.unread_mentions_count;
                int i6 = dialog.unread_mentions_count;
                sparseIntArray = sparseIntArray2;
                if (i5 != i6) {
                    dialog2.unread_mentions_count = i6;
                    ej6 ej6Var12 = ej6Var9;
                    if (ce7Var.n0.contains(Long.valueOf(dialog2.id))) {
                        ej6Var3 = ej6Var12;
                        ce7Var.getNotificationCenter().k(ep7.e1, Long.valueOf(dialog2.id), l2, Integer.valueOf(dialog2.unread_mentions_count));
                    } else {
                        ej6Var3 = ej6Var12;
                    }
                } else {
                    ej6Var3 = ej6Var9;
                }
                int i7 = dialog2.unread_reactions_count;
                int i8 = dialog.unread_reactions_count;
                if (i7 != i8) {
                    dialog2.unread_reactions_count = i8;
                    ce7Var.getNotificationCenter().k(ep7.b5, Long.valueOf(dialog2.id), l2, Integer.valueOf(dialog2.unread_reactions_count), null);
                }
                int i9 = dialog2.unread_poll_votes_count;
                int i10 = dialog.unread_poll_votes_count;
                if (i9 != i10) {
                    dialog2.unread_poll_votes_count = i10;
                    ce7Var.getNotificationCenter().k(ep7.c5, Long.valueOf(dialog2.id), l2, Integer.valueOf(dialog2.unread_poll_votes_count), null);
                }
                ej6 ej6Var13 = ej6Var3;
                ArrayList arrayList6 = (ArrayList) ej6Var13.f(j3);
                for (int i11 = 0; arrayList6 != null && i11 < arrayList6.size(); i11++) {
                    if (arrayList6.get(i11) != null && ((y57) arrayList6.get(i11)).Z) {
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
                    yc4.b(sb.toString());
                    yc4.b("processDialogsUpdate oldMsgDeleted " + z);
                } else {
                    i = i3;
                }
                if (arrayList6 == null || dialog2.top_message > 0) {
                    if (!z && dialog.top_message <= dialog2.top_message) {
                        if ((arrayList6 == null) == (arrayList5 == null) && (arrayList6 == null || arrayList5 == null || arrayList6.size() == arrayList5.size())) {
                            ej6Var4 = ej6Var13;
                            if (z2 && arrayList5 == null) {
                                j = 0;
                                ce7Var.J(dialog, null, 0L);
                                if (!g11.a) {
                                    yc4.b("processDialogsUpdate new messages are null");
                                }
                                i3 = i + 1;
                                k9aVar = this;
                                j2 = j;
                                l = l2;
                                longSparseIntArray2 = longSparseIntArray;
                                arrayList3 = arrayList4;
                                ej6Var7 = ej6Var;
                                ej6Var8 = ej6Var2;
                                sparseIntArray2 = sparseIntArray;
                                ej6Var9 = ej6Var4;
                            }
                        }
                    }
                    ej6Var11.k(j3, dialog);
                    ej6Var13.k(j3, arrayList5);
                    int i12 = 0;
                    while (arrayList6 != null && i12 < arrayList6.size()) {
                        y57 y57Var2 = (y57) arrayList6.get(i12);
                        if (y57Var2 != null) {
                            i2 = i12;
                            ej6Var5 = ej6Var13;
                            if (y57Var2.k.peer_id.channel_id == 0) {
                                sparseArray.remove(y57Var2.e1());
                                long j5 = y57Var2.k.random_id;
                                if (j5 != 0) {
                                    ej6Var10.l(j5);
                                }
                            }
                        } else {
                            i2 = i12;
                            ej6Var5 = ej6Var13;
                        }
                        i12 = i2 + 1;
                        ej6Var13 = ej6Var5;
                    }
                    ej6Var4 = ej6Var13;
                    if (arrayList5 != null) {
                        int i13 = 0;
                        while (i13 < arrayList5.size()) {
                            y57 y57Var3 = (y57) arrayList5.get(i13);
                            int i14 = 0;
                            while (arrayList6 != null && i14 < arrayList6.size()) {
                                y57 y57Var4 = (y57) arrayList6.get(i14);
                                if (y57Var4 != null) {
                                    arrayList2 = arrayList6;
                                    if (y57Var4.e1() == y57Var3.e1()) {
                                        y57Var3.Z = y57Var4.Z;
                                        break;
                                    }
                                } else {
                                    arrayList2 = arrayList6;
                                }
                                i14++;
                                arrayList6 = arrayList2;
                            }
                            arrayList2 = arrayList6;
                            if (y57Var3 != null && y57Var3.k.peer_id.channel_id == 0) {
                                sparseArray.put(y57Var3.e1(), y57Var3);
                                ce7Var.O = Math.min(ce7Var.O, y57Var3.k.date);
                                long j6 = y57Var3.k.random_id;
                                if (j6 != 0) {
                                    ej6Var10.k(j6, y57Var3);
                                }
                            }
                            i13++;
                            arrayList6 = arrayList2;
                        }
                    }
                    if (r7cVar.u(j3)) {
                        r7cVar.d(j3);
                    }
                    if (z2) {
                        j = 0;
                        ce7Var.J(dialog, null, 0L);
                        if (!g11.a) {
                        }
                        i3 = i + 1;
                        k9aVar = this;
                        j2 = j;
                        l = l2;
                        longSparseIntArray2 = longSparseIntArray;
                        arrayList3 = arrayList4;
                        ej6Var7 = ej6Var;
                        ej6Var8 = ej6Var2;
                        sparseIntArray2 = sparseIntArray;
                        ej6Var9 = ej6Var4;
                    }
                } else {
                    if (z || ce7.D3(arrayList5) > ce7.D3(arrayList6)) {
                        ej6Var11.k(j3, dialog);
                        ej6Var13.k(j3, arrayList5);
                        for (int i15 = 0; i15 < arrayList6.size(); i15++) {
                            y57 y57Var5 = (y57) arrayList6.get(i15);
                            if (y57Var5 != null && y57Var5.k.peer_id.channel_id == 0) {
                                sparseArray.remove(y57Var5.e1());
                            }
                        }
                        if (arrayList5 != null) {
                            for (int i16 = 0; i16 < arrayList5.size(); i16++) {
                                y57 y57Var6 = (y57) arrayList5.get(i16);
                                int i17 = 0;
                                while (true) {
                                    if (i17 >= arrayList6.size()) {
                                        break;
                                    }
                                    y57 y57Var7 = (y57) arrayList6.get(i17);
                                    if (y57Var7 != null && y57Var7.e1() == y57Var6.e1()) {
                                        y57Var6.Z = y57Var7.Z;
                                        break;
                                    }
                                    i17++;
                                }
                                if (y57Var6 != null && y57Var6.k.peer_id.channel_id == 0) {
                                    sparseArray.put(y57Var6.e1(), y57Var6);
                                    ce7Var.O = Math.min(ce7Var.O, y57Var6.k.date);
                                    long j7 = y57Var6.k.random_id;
                                    if (j7 != 0) {
                                        ej6Var10.k(j7, y57Var6);
                                    }
                                }
                            }
                        }
                        for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                            long j8 = ((y57) arrayList6.get(i18)).k.random_id;
                            if (j8 != 0) {
                                ej6Var10.l(j8);
                            }
                        }
                        if (r7cVar.u(j3)) {
                            r7cVar.d(j3);
                        }
                    }
                    ej6Var4 = ej6Var13;
                }
            }
            j = 0;
            i3 = i + 1;
            k9aVar = this;
            j2 = j;
            l = l2;
            longSparseIntArray2 = longSparseIntArray;
            arrayList3 = arrayList4;
            ej6Var7 = ej6Var;
            ej6Var8 = ej6Var2;
            sparseIntArray2 = sparseIntArray;
            ej6Var9 = ej6Var4;
        }
        LongSparseIntArray longSparseIntArray3 = longSparseIntArray2;
        ArrayList arrayList7 = arrayList3;
        arrayList7.clear();
        int m = ej6Var11.m();
        int i19 = 0;
        while (i19 < m) {
            TLRPC.Dialog dialog3 = (TLRPC.Dialog) ej6Var11.n(i19);
            if (ce7Var.u0.h(dialog3.id) >= 0) {
                arrayList = arrayList7;
            } else {
                arrayList = arrayList7;
                arrayList.add(dialog3);
            }
            i19++;
            arrayList7 = arrayList;
        }
        ce7Var.h5(null);
        ce7Var.getNotificationCenter().k(ep7.r, new Object[0]);
        ce7Var.getNotificationsController().J(longSparseIntArray3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0472 A[Catch: all -> 0x0478, TRY_LEAVE, TryCatch #5 {all -> 0x0478, blocks: (B:198:0x046a, B:200:0x0472), top: B:197:0x046a }] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x047e  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x04c5  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0506  */
    /* JADX WARN: Type inference failed for: r2v75 */
    /* JADX WARN: Type inference failed for: r2v76, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r2v77 */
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
        ?? r2;
        String str;
        String str2;
        String str3;
        Bitmap bitmap;
        char c;
        char c2 = '\b';
        byte b = 5;
        byte b2 = 4;
        boolean z3 = true;
        char c3 = 1;
        char c4 = 1;
        int i2 = 0;
        switch (this.a) {
            case 0:
                eaa eaaVar = (eaa) this.c;
                TLObject tLObject = (TLObject) this.d;
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) this.e;
                cv1 cv1Var = (cv1) this.f;
                String str4 = (String) this.h;
                boolean z4 = this.b;
                if (tLObject == null) {
                    ij.n0(cv1Var, str4, false, z4);
                    return;
                }
                if (tLObject instanceof TLRPC.TL_urlAuthResultRequest) {
                    ps7.b(false, eaaVar.currentAccount, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultRequest) tLObject, null, null, null, false, null);
                    return;
                } else if (tLObject instanceof TLRPC.TL_urlAuthResultAccepted) {
                    ps7.b(false, eaaVar.currentAccount, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultAccepted) tLObject, null, null, null, false, null);
                    return;
                } else {
                    if (tLObject instanceof TLRPC.TL_urlAuthResultDefault) {
                        ij.n0(cv1Var, str4, false, z4);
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
                    twoStepVerificationActivity.r0();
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
                    twoStepVerificationActivity.r0();
                    twoStepVerificationActivity.finishFragment();
                    e31.e0(tL_error);
                    return;
                }
                twoStepVerificationActivity.r0();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                alertDialog$Builder.a.S = sc6.M0(2131751254, null);
                LinearLayout linearLayout = new LinearLayout(activity);
                linearLayout.setPadding(gl.M(24.0f), gl.M(2.0f), gl.M(24.0f), 0);
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                TextView textView = new TextView(activity);
                int i3 = pqb.j5;
                nrb.X(textView, i3, null);
                textView.setTextSize(1, 16.0f);
                textView.setGravity((sc6.a0 ? 5 : 3) | 48);
                textView.setText(gl.T2(sc6.M0(2131742487, null)));
                linearLayout.addView(textView, que.o(-1, -2));
                LinearLayout linearLayout2 = new LinearLayout(activity);
                linearLayout2.setOrientation(0);
                linearLayout.addView(linearLayout2, que.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                ImageView imageView = new ImageView(activity);
                imageView.setImageResource(R.drawable.list_circle);
                imageView.setPadding(sc6.a0 ? gl.M(11.0f) : 0, gl.M(9.0f), sc6.a0 ? 0 : gl.M(11.0f), 0);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                nrb.s(imageView, i3, null, mode);
                TextView textView2 = new TextView(activity);
                nrb.X(textView2, i3, null);
                textView2.setTextSize(1, 16.0f);
                textView2.setGravity((sc6.a0 ? 5 : 3) | 48);
                textView2.setText(gl.T2(sc6.M0(2131751257, null)));
                if (sc6.a0) {
                    linearLayout2.addView(textView2, que.o(-1, -2));
                    linearLayout2.addView(imageView, que.r(-2, -2, 5));
                } else {
                    linearLayout2.addView(imageView, que.o(-2, -2));
                    linearLayout2.addView(textView2, que.o(-1, -2));
                }
                LinearLayout m = ks2.m(activity, 0);
                linearLayout.addView(m, que.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                ImageView imageView2 = new ImageView(activity);
                imageView2.setImageResource(R.drawable.list_circle);
                imageView2.setPadding(sc6.a0 ? gl.M(11.0f) : 0, gl.M(9.0f), sc6.a0 ? 0 : gl.M(11.0f), 0);
                nrb.s(imageView2, i3, null, mode);
                TextView textView3 = new TextView(activity);
                nrb.X(textView3, i3, null);
                textView3.setTextSize(1, 16.0f);
                textView3.setGravity((sc6.a0 ? 5 : 3) | 48);
                textView3.setText(gl.T2(sc6.M0(2131751256, null)));
                if (sc6.a0) {
                    m.addView(textView3, que.o(-1, -2));
                    i = 5;
                    m.addView(imageView2, que.r(-2, -2, 5));
                } else {
                    i = 5;
                    m.addView(imageView2, que.o(-2, -2));
                    m.addView(textView3, que.o(-1, -2));
                }
                if ("PASSWORD_MISSING".equals(tL_error.text)) {
                    alertDialog$Builder.j(sc6.M0(2131751248, null), new oi1(kj1Var));
                    alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                } else {
                    TextView textView4 = new TextView(activity);
                    nrb.X(textView4, i3, null);
                    textView4.setTextSize(1, 16.0f);
                    ck9.q(textView4, (sc6.a0 ? i : 3) | 48, null, 2131751255);
                    linearLayout.addView(textView4, que.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                    alertDialog$Builder.g(sc6.M0(2131747550, null), null);
                }
                twoStepVerificationActivity.showDialog(alertDialog$Builder.a);
                return;
            case 3:
                ((cv1) this.f).Y8((ec2) this.c, this.b, (String) this.h, (TLRPC.User[]) this.d, (CharacterStyle) this.e);
                return;
            case 4:
                cv1 cv1Var2 = (cv1) this.f;
                hd hdVar = (hd) this.c;
                boolean[] zArr = (boolean[]) this.d;
                boolean z6 = this.b;
                y57 y57Var = (y57) this.e;
                TLRPC.TL_webPage tL_webPage = (TLRPC.TL_webPage) this.h;
                try {
                    hdVar.dismiss();
                } catch (Throwable unused) {
                }
                if (zArr[0]) {
                    return;
                }
                if (z6) {
                    cv1Var2.createArticleViewer(false).L(y57Var, tL_webPage, null, null);
                    return;
                }
                try {
                    gl.s2(y57Var, cv1Var2.getParentActivity(), cv1Var2.Ca, false);
                    return;
                } catch (Exception e) {
                    yc4.g(e, true);
                    cv1Var2.E4(y57Var);
                    return;
                }
            case 5:
                y92 y92Var = (y92) this.c;
                TLRPC.TL_channels_toggleUsername tL_channels_toggleUsername = (TLRPC.TL_channels_toggleUsername) this.e;
                TLObject tLObject3 = (TLObject) this.d;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.f;
                boolean z7 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                aa2 aa2Var = y92Var.a;
                ba2 ba2Var = aa2Var.i3;
                ba2Var.Q.remove(tL_channels_toggleUsername.username);
                if (tLObject3 instanceof TLRPC.TL_boolTrue) {
                    aa2Var.C1(tL_username, !z7, false);
                } else if (tL_error2 == null || !"USERNAMES_ACTIVE_TOO_MUCH".equals(tL_error2.text)) {
                    aa2Var.C1(tL_username, z7, true);
                    ba2Var.Z();
                } else {
                    gl.d3(new hb7((Object) y92Var, (Object) tL_username, z7, (byte) 13));
                }
                ba2Var.getMessagesController().H5(ba2Var.Y, tL_username.username, tL_username.active);
                return;
            case 6:
                uv2 uv2Var = (uv2) this.c;
                boolean z8 = this.b;
                ArrayList arrayList = (ArrayList) this.d;
                HashMap hashMap = (HashMap) this.e;
                HashMap hashMap2 = (HashMap) this.f;
                ArrayList arrayList2 = (ArrayList) this.h;
                if (z8) {
                    int size = arrayList.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        TLRPC.User X1 = uv2Var.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i4)).user_id));
                        if (X1 != null && !TextUtils.isEmpty(X1.phone)) {
                            String str5 = X1.phone;
                            rv2 rv2Var = (rv2) hashMap.get(str5.substring(Math.max(0, str5.length() - 7)));
                            if (rv2Var == null) {
                                String a = rv2.a(X1.first_name, X1.last_name);
                                ArrayList arrayList3 = (ArrayList) hashMap2.get(a);
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                    hashMap2.put(a, arrayList3);
                                    arrayList2.add(a);
                                }
                                arrayList3.add(X1);
                            } else if (rv2Var.m == null) {
                                rv2Var.m = X1;
                            }
                        }
                    }
                }
                Collator u = uv2.u();
                Iterator it = hashMap2.values().iterator();
                while (it.hasNext()) {
                    Collections.sort((ArrayList) it.next(), new kn0(u, (byte) 3));
                }
                Collections.sort(arrayList2, new kn0(u, b2));
                gl.d3(new gv2(uv2Var, arrayList2, hashMap, hashMap2));
                return;
            case 7:
                s13 s13Var = (s13) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                d51 d51Var = (d51) this.e;
                boolean z9 = this.b;
                HashSet hashSet = (HashSet) this.f;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.h;
                if (!(tLObject4 instanceof TLRPC.Updates)) {
                    if (!(tLObject4 instanceof TL_phone.groupCall)) {
                        if (tL_error3 != null) {
                            km8.u(s13Var.F, s13Var.J0, tL_error3, false);
                            return;
                        }
                        return;
                    }
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject4;
                    ce7.s1(s13Var.a).j4(groupcall.users, false);
                    ce7.s1(s13Var.a).c4(groupcall.chats, false);
                    if (LaunchActivity.H1 == null) {
                        s13Var.X1 = false;
                        d51Var.setLoading(false);
                        return;
                    }
                    TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                    TLRPC.GroupCall groupCall = groupcall.call;
                    tL_inputGroupCall.id = groupCall.id;
                    tL_inputGroupCall.access_hash = groupCall.access_hash;
                    s13Var.dismiss();
                    pnc.g(LaunchActivity.H1, s13Var.a, tL_inputGroupCall, z9, groupcall.call, hashSet);
                    return;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject4;
                ce7.s1(s13Var.a).j4(updates.users, false);
                ce7.s1(s13Var.a).c4(updates.chats, false);
                ArrayList y0 = ce7.y0(updates, TL_update.TL_updateGroupCall.class);
                int size2 = y0.size();
                int i5 = 0;
                TLRPC.GroupCall groupCall2 = null;
                while (i5 < size2) {
                    Object obj = y0.get(i5);
                    i5++;
                    groupCall2 = ((TL_update.TL_updateGroupCall) obj).call;
                }
                Utilities.d.c(new kv2((Object) s13Var, (Object) updates, (byte) 10));
                if (groupCall2 == null || LaunchActivity.H1 == null) {
                    s13Var.X1 = false;
                    d51Var.setLoading(false);
                    return;
                }
                TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
                tL_inputGroupCall2.id = groupCall2.id;
                tL_inputGroupCall2.access_hash = groupCall2.access_hash;
                s13Var.dismiss();
                pnc.g(LaunchActivity.H1, s13Var.a, tL_inputGroupCall2, z9, groupCall2, hashSet);
                return;
            case 8:
                ((x24) this.c).I((xp4) this.e, (TLObject) this.d, (TLRPC.StickerSet) this.f, (TLRPC.Document) this.h, this.b, true);
                return;
            case 9:
                dc4 dc4Var = (dc4) this.c;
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
                    if (dc4Var.a1) {
                        try {
                            GZIPInputStream gZIPInputStream = new GZIPInputStream(new FileInputStream(file5));
                            tc4.p(gZIPInputStream, dc4Var.K0);
                            gZIPInputStream.close();
                            file5.delete();
                            file = dc4Var.K0;
                            try {
                                dc4Var.a1 = false;
                            } catch (ZipException unused2) {
                                file5 = file;
                                z = false;
                                dc4Var.a1 = z;
                                if (dc4Var.a1) {
                                }
                            } catch (Throwable th) {
                                th = th;
                                Typeface typeface = gl.a;
                                yc4.g(th, !((th instanceof FileNotFoundException) || (th instanceof EOFException)));
                                if (g11.a) {
                                    yc4.d("unable to ungzip temp = " + file5 + " to final = " + dc4Var.L0);
                                }
                                file5 = file;
                                if (dc4Var.a1) {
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
                    if (dc4Var.a1) {
                        Utilities.d.c(new tb4(dc4Var, b));
                        return;
                    }
                    if (dc4Var.p0 instanceof TLRPC.TL_theme) {
                        try {
                            E = gl.E(file5, dc4Var.L0);
                        } catch (Exception e2) {
                            yc4.g(e2, true);
                            z2 = false;
                            if (!z2) {
                            }
                            if (z2) {
                            }
                            Utilities.d.c(new yb4(dc4Var, z10, c3 == true ? 1 : 0));
                            return;
                        }
                    } else {
                        try {
                            if (dc4Var.c1 != null) {
                                synchronized (dc4.m1) {
                                    try {
                                        dc4Var.L0 = new File(dc4Var.T0, dc4Var.s);
                                        int i6 = 1;
                                        while (dc4Var.L0.exists()) {
                                            int lastIndexOf = dc4Var.s.lastIndexOf(46);
                                            dc4Var.L0 = new File(dc4Var.T0, lastIndexOf > 0 ? dc4Var.s.substring(0, lastIndexOf) + " (" + i6 + ")" + dc4Var.s.substring(lastIndexOf) : dc4Var.s + " (" + i6 + ")");
                                            i6++;
                                        }
                                    } finally {
                                    }
                                }
                            }
                            E = file5.renameTo(dc4Var.L0);
                        } catch (Exception e3) {
                            yc4.g(e3, true);
                            z2 = false;
                            if (!z2) {
                                try {
                                    z2 = gl.E(file5, dc4Var.L0);
                                    if (z2) {
                                    }
                                } catch (Throwable th3) {
                                    yc4.g(th3, true);
                                }
                            }
                            if (z2) {
                            }
                            Utilities.d.c(new yb4(dc4Var, z10, c3 == true ? 1 : 0));
                            return;
                        }
                    }
                    z2 = E;
                    if (!z2 && dc4Var.m0 == 3) {
                        z2 = gl.E(file5, dc4Var.L0);
                        if (z2) {
                            dc4Var.L0.delete();
                        }
                    }
                    if (z2) {
                        dc4Var.O0 = true;
                        if (dc4Var.c1 != null && dc4Var.L0.exists()) {
                            rc4 rc4Var = dc4Var.g0;
                            wx wxVar = dc4Var.c1;
                            File file6 = dc4Var.L0;
                            ed4 ed4Var = rc4Var.e.d;
                            long j = wxVar.b;
                            int i7 = wxVar.c;
                            byte b3 = wxVar.d;
                            String file7 = file6 != null ? file6.toString() : null;
                            ed4Var.getClass();
                            ed4Var.h(new cd4(ed4Var, j, i7, b3, file7, 0));
                        }
                    } else {
                        if (g11.a) {
                            yc4.d("unable to rename temp = " + file5 + " to final = " + dc4Var.L0 + " retry = " + dc4Var.m0);
                        }
                        int i8 = dc4Var.m0 + 1;
                        dc4Var.m0 = i8;
                        if (i8 < 3) {
                            dc4Var.Y = (byte) 1;
                            Utilities.d.d(new yb4(dc4Var, z10, (byte) 0), 200L);
                            return;
                        } else {
                            dc4Var.L0 = file5;
                            dc4Var.O0 = false;
                        }
                    }
                }
                Utilities.d.c(new yb4(dc4Var, z10, c3 == true ? 1 : 0));
                return;
            case 10:
                j17 j17Var = (j17) this.c;
                Pair pair = (Pair) this.d;
                j17Var.b.i.w(((Integer) pair.first).intValue(), (z07) pair.second, (nb6) this.e, (nu6) this.f, (IOException) this.h, this.b);
                return;
            case 11:
                a();
                return;
            case 12:
                go7 go7Var = (go7) this.c;
                s76 s76Var = (s76) this.d;
                boolean z11 = this.b;
                String str6 = (String) this.h;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                if (go7Var.a.getParentActivity() != null) {
                    gv5 L = gv5.L(go7Var.a, s76Var);
                    ww9 e4 = go7Var.e(L);
                    if (z11 && go7Var.a().l4.v0.f) {
                        str = null;
                        r2 = 0;
                        L.b(R.drawable.ic_gram, sc6.M0(2131742640, null), new co7(go7Var, str6, b2), false);
                    } else {
                        r2 = 0;
                        str = null;
                    }
                    L.b(R.drawable.msg_copy, sc6.M0(2131742795, str), new do7(go7Var, e4, str6, r2), r2);
                    if (z11) {
                        L.b(R.drawable.msg_search, sc6.M0(2131742586, str), new co7(go7Var, str6, b), r2);
                        L.k();
                        if (userArr[r2] != null) {
                            L.j(go7Var.a.getCurrentAccount(), userArr[r2].id, new an7(go7Var, userArr, b2));
                        } else {
                            L.p(13, -1, sc6.M0(2131742841, null));
                        }
                    }
                    go7Var.h(e4, L, s76Var, characterStyle, null);
                    return;
                }
                return;
            case 13:
                kxa kxaVar = (kxa) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                p55 p55Var = (p55) this.f;
                TwoStepVerificationActivity twoStepVerificationActivity2 = (TwoStepVerificationActivity) this.h;
                boolean z12 = this.b;
                TLObject tLObject5 = (TLObject) this.d;
                long j2 = kxaVar.S1;
                if (kxaVar.getContext() != null) {
                    if (tL_error4 != null && p55Var != null && tL_error4.text.startsWith("TMP_PASSWORD")) {
                        p55Var.a(Boolean.TRUE);
                        return;
                    }
                    if (p55Var != null) {
                        p55Var.a(Boolean.FALSE);
                    }
                    if (tL_error4 != null) {
                        kxaVar.Q1(tL_error4, twoStepVerificationActivity2, z12);
                        return;
                    }
                    if (twoStepVerificationActivity2 != null) {
                        twoStepVerificationActivity2.r0();
                        twoStepVerificationActivity2.finishFragment();
                    }
                    if (tLObject5 instanceof TL_stars.starGiftWithdrawalUrl) {
                        n01.w(kxaVar.getContext(), ((TL_stars.starGiftWithdrawalUrl) tLObject5).url, false);
                        return;
                    }
                    if (!(tLObject5 instanceof TLRPC.TL_boolTrue)) {
                        if (tLObject5 instanceof TLRPC.TL_boolFalse) {
                            e31.c0("NULL_ERROR");
                            return;
                        }
                        return;
                    }
                    TL_stars.TL_starGiftUnique B1 = kxaVar.B1();
                    c C = c.C(kxaVar.a);
                    if (B1 != null) {
                        str2 = B1.gift_address;
                        str3 = B1.slug;
                    } else {
                        str2 = null;
                        str3 = null;
                    }
                    x25 x25Var = C.B;
                    gl.r(x25Var);
                    C.y = str2;
                    C.z = str3;
                    C.A = 0;
                    C.A().d();
                    C.G().g();
                    C.J();
                    int i9 = C.A;
                    long[] jArr = c.U;
                    if (i9 < 7) {
                        C.A = i9 + 1;
                        gl.e3(x25Var, jArr[i9]);
                    }
                    long e5 = pdc.h(kxaVar.a).e();
                    wza.v(kxaVar.a, false).M(e5);
                    if (j2 != 0 && j2 != e5) {
                        wza.v(kxaVar.a, false).M(j2);
                    }
                    if (B1 != null && !TextUtils.isEmpty(B1.slug)) {
                        int i10 = kxaVar.a;
                        String str7 = B1.slug;
                        HashMap hashMap3 = ev7.a;
                        if (!TextUtils.isEmpty(str7)) {
                            gl.e3(new po1(i10, 0, str7, z3), ev7.c[0]);
                        }
                        gl.d3(new dva((Object) new uh6((byte) 29), (Object) B1.getDocument(), (Object) sc6.M0(2131750052, null), (byte) (c4 == true ? 1 : 0)));
                    }
                    kxaVar.dismiss();
                    return;
                }
                return;
            default:
                svc svcVar = (svc) this.c;
                int[] iArr = (int[]) this.d;
                int[] iArr2 = (int[]) this.e;
                int[] iArr3 = (int[]) this.f;
                int[] iArr4 = (int[]) this.h;
                boolean z13 = this.b;
                ep3 ep3Var = mxc.a;
                int i11 = 0;
                while (true) {
                    int i12 = ep7.J4;
                    if (i11 >= 288) {
                        int i13 = 0;
                        while (i13 < 288) {
                            for (int i14 = i2; i14 < 288; i14++) {
                                iArr4[i14] = iArr3[(i14 * ep7.K4) + i13];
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
                                iArr3[(i15 * ep7.K4) + i13] = mxc.b[i16];
                                i15++;
                                i2 = 0;
                                i12 = ep7.J4;
                            }
                            i13++;
                            i2 = 0;
                            i12 = ep7.J4;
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
                                    int i23 = ((255 - i22) * max2) / ep7.d4;
                                    int i24 = i22 + i23;
                                    int i25 = ((i21 >> 16) & ep7.d4) * i22;
                                    int i26 = i23 * ep7.d4;
                                    c = c2;
                                    i21 = ((((i21 & ep7.d4) * i22) + i26) / i24) | (i24 << 24) | (((i25 + i26) / i24) << 16) | ((((((i21 >> 8) & ep7.d4) * i22) + i26) / i24) << 8);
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
                                Bitmap createBitmap = Bitmap.createBitmap(iArr2, ep7.K4, ep7.K4, Bitmap.Config.ARGB_8888);
                                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 128, 128, true);
                                Bitmap extractAlpha = createScaledBitmap.extractAlpha();
                                bitmap = Bitmap.createBitmap(ep7.F2, ep7.F2, Bitmap.Config.ALPHA_8);
                                Paint paint = new Paint(1);
                                paint.setMaskFilter(new BlurMaskFilter(5.0f, BlurMaskFilter.Blur.NORMAL));
                                new Canvas(bitmap).drawBitmap(extractAlpha, 24.0f, 24.0f, paint);
                                createBitmap.recycle();
                                createScaledBitmap.recycle();
                                extractAlpha.recycle();
                                gl.d3(new avc(svcVar, iArr2, bitmap, (byte) 3));
                                return;
                            }
                        }
                        bitmap = null;
                        gl.d3(new avc(svcVar, iArr2, bitmap, (byte) 3));
                        return;
                    }
                    int i29 = i11 * ep7.K4;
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

    public /* synthetic */ k9a(cv1 cv1Var, ec2 ec2Var, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        this.a = (byte) 3;
        this.f = cv1Var;
        this.c = ec2Var;
        this.b = z;
        this.h = str;
        this.d = userArr;
        this.e = characterStyle;
    }

    public /* synthetic */ k9a(y92 y92Var, TLRPC.TL_channels_toggleUsername tL_channels_toggleUsername, TLObject tLObject, TLRPC.TL_username tL_username, boolean z, TLRPC.TL_error tL_error) {
        this.a = (byte) 5;
        this.c = y92Var;
        this.e = tL_channels_toggleUsername;
        this.d = tLObject;
        this.f = tL_username;
        this.b = z;
        this.h = tL_error;
    }

    public /* synthetic */ k9a(uv2 uv2Var, boolean z, ArrayList arrayList, HashMap hashMap, HashMap hashMap2, ArrayList arrayList2) {
        this.a = (byte) 6;
        this.c = uv2Var;
        this.b = z;
        this.d = arrayList;
        this.e = hashMap;
        this.f = hashMap2;
        this.h = arrayList2;
    }

    public /* synthetic */ k9a(s13 s13Var, TLObject tLObject, d51 d51Var, boolean z, HashSet hashSet, TLRPC.TL_error tL_error) {
        this.a = (byte) 7;
        this.c = s13Var;
        this.d = tLObject;
        this.e = d51Var;
        this.b = z;
        this.f = hashSet;
        this.h = tL_error;
    }

    public /* synthetic */ k9a(cv1 cv1Var, hd hdVar, boolean[] zArr, boolean z, y57 y57Var, TLRPC.TL_webPage tL_webPage) {
        this.a = (byte) 4;
        this.f = cv1Var;
        this.c = hdVar;
        this.d = zArr;
        this.b = z;
        this.e = y57Var;
        this.h = tL_webPage;
    }

    public /* synthetic */ k9a(go7 go7Var, s76 s76Var, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        this.a = (byte) 12;
        this.c = go7Var;
        this.d = s76Var;
        this.b = z;
        this.h = str;
        this.e = userArr;
        this.f = characterStyle;
    }

    public /* synthetic */ k9a(KeyEvent.Callback callback, TLRPC.TL_error tL_error, Object obj, Object obj2, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.c = callback;
        this.e = tL_error;
        this.f = obj;
        this.h = obj2;
        this.b = z;
        this.d = tLObject;
    }

    public /* synthetic */ k9a(Object obj, Object obj2, Object obj3, Object obj4, Serializable serializable, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = serializable;
        this.b = z;
    }

    public /* synthetic */ k9a(Object obj, Object obj2, Object obj3, Object obj4, boolean z, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = z;
        this.h = obj5;
    }
}
