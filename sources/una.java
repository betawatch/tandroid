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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class una implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ una(i84 i84Var, tw4 tw4Var, TLObject tLObject, TLRPC.StickerSet stickerSet, TLRPC.Document document, boolean z) {
        this.a = (byte) 8;
        this.c = i84Var;
        this.e = tw4Var;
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
        cu6 cu6Var;
        cu6 cu6Var2;
        SparseIntArray sparseIntArray;
        cu6 cu6Var3;
        boolean z;
        int i;
        cu6 cu6Var4;
        ArrayList arrayList2;
        int i2;
        cu6 cu6Var5;
        long j;
        cu6 cu6Var6;
        una unaVar = this;
        ep7 ep7Var = (ep7) unaVar.c;
        TLRPC.TL_messages_dialogs tL_messages_dialogs = (TLRPC.TL_messages_dialogs) unaVar.d;
        cu6 cu6Var7 = (cu6) unaVar.e;
        cu6 cu6Var8 = (cu6) unaVar.f;
        LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) unaVar.h;
        ArrayList arrayList3 = ep7Var.y;
        SparseIntArray sparseIntArray2 = ep7Var.X1;
        cu6 cu6Var9 = ep7Var.X;
        cu6 cu6Var10 = ep7Var.Y;
        SparseArray sparseArray = ep7Var.a0;
        boc bocVar = ep7Var.o4;
        cu6 cu6Var11 = ep7Var.W;
        Long l = 0L;
        long j2 = 0;
        ep7Var.k4(tL_messages_dialogs.users, true);
        ep7Var.d4(tL_messages_dialogs.chats, true);
        int i3 = 0;
        while (i3 < cu6Var7.m()) {
            Long l2 = l;
            long j3 = cu6Var7.j(i3);
            if (g31.a) {
                longSparseIntArray = longSparseIntArray2;
                pj4.b("processDialogsUpdate " + j3);
            } else {
                longSparseIntArray = longSparseIntArray2;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) cu6Var7.n(i3);
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) cu6Var11.f(j3);
            ArrayList arrayList4 = arrayList3;
            ArrayList arrayList5 = (ArrayList) cu6Var8.f(dialog.id);
            boolean z2 = unaVar.b;
            if (dialog2 == null) {
                if (g31.a) {
                    pj4.b("processDialogsUpdate dialog null");
                }
                cu6Var = cu6Var7;
                sparseIntArray2.put(dialog.folder_id, sparseIntArray2.get(dialog.folder_id, 0) + 1);
                cu6Var11.k(j3, dialog);
                cu6Var9.k(j3, arrayList5);
                if (arrayList5 == null || arrayList5.size() <= 0) {
                    cu6Var2 = cu6Var8;
                    if (z2) {
                        ep7Var.J(dialog, null, j2);
                    }
                    if (g31.a) {
                        pj4.b("processDialogsUpdate new message is null");
                    }
                } else {
                    int i4 = 0;
                    while (i4 < arrayList5.size()) {
                        ug7 ug7Var = (ug7) arrayList5.get(i4);
                        if (ug7Var != null) {
                            cu6Var6 = cu6Var8;
                            if (ug7Var.k.peer_id.channel_id == j2) {
                                sparseArray.put(ug7Var.f1(), ug7Var);
                                ep7Var.R = Math.min(ep7Var.R, ug7Var.k.date);
                                long j4 = ug7Var.k.random_id;
                                if (j4 != j2) {
                                    cu6Var10.k(j4, ug7Var);
                                }
                            }
                        } else {
                            cu6Var6 = cu6Var8;
                        }
                        i4++;
                        cu6Var8 = cu6Var6;
                    }
                    cu6Var2 = cu6Var8;
                    if (g31.a) {
                        pj4.b("processDialogsUpdate new message not null");
                    }
                }
                if (bocVar.v(j3)) {
                    bocVar.e(j3);
                }
                sparseIntArray = sparseIntArray2;
                cu6Var4 = cu6Var9;
                i = i3;
            } else {
                cu6Var = cu6Var7;
                cu6Var2 = cu6Var8;
                if (g31.a) {
                    pj4.b("processDialogsUpdate dialog not null");
                }
                dialog2.unread_count = dialog.unread_count;
                int i5 = dialog2.unread_mentions_count;
                int i6 = dialog.unread_mentions_count;
                sparseIntArray = sparseIntArray2;
                if (i5 != i6) {
                    dialog2.unread_mentions_count = i6;
                    cu6 cu6Var12 = cu6Var9;
                    if (ep7Var.s0.contains(Long.valueOf(dialog2.id))) {
                        cu6Var3 = cu6Var12;
                        ep7Var.getNotificationCenter().k(v18.g1, Long.valueOf(dialog2.id), l2, Integer.valueOf(dialog2.unread_mentions_count));
                    } else {
                        cu6Var3 = cu6Var12;
                    }
                } else {
                    cu6Var3 = cu6Var9;
                }
                int i7 = dialog2.unread_reactions_count;
                int i8 = dialog.unread_reactions_count;
                if (i7 != i8) {
                    dialog2.unread_reactions_count = i8;
                    ep7Var.getNotificationCenter().k(v18.d5, Long.valueOf(dialog2.id), l2, Integer.valueOf(dialog2.unread_reactions_count), null);
                }
                int i9 = dialog2.unread_poll_votes_count;
                int i10 = dialog.unread_poll_votes_count;
                if (i9 != i10) {
                    dialog2.unread_poll_votes_count = i10;
                    ep7Var.getNotificationCenter().k(v18.e5, Long.valueOf(dialog2.id), l2, Integer.valueOf(dialog2.unread_poll_votes_count), null);
                }
                cu6 cu6Var13 = cu6Var3;
                ArrayList arrayList6 = (ArrayList) cu6Var13.f(j3);
                for (int i11 = 0; arrayList6 != null && i11 < arrayList6.size(); i11++) {
                    if (arrayList6.get(i11) != null && ((ug7) arrayList6.get(i11)).Z) {
                        z = true;
                        break;
                    }
                }
                z = false;
                if (g31.a) {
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
                    pj4.b(sb.toString());
                    pj4.b("processDialogsUpdate oldMsgDeleted " + z);
                } else {
                    i = i3;
                }
                if (arrayList6 == null || dialog2.top_message > 0) {
                    if (!z && dialog.top_message <= dialog2.top_message) {
                        if ((arrayList6 == null) == (arrayList5 == null) && (arrayList6 == null || arrayList5 == null || arrayList6.size() == arrayList5.size())) {
                            cu6Var4 = cu6Var13;
                            if (z2 && arrayList5 == null) {
                                j = 0;
                                ep7Var.J(dialog, null, 0L);
                                if (!g31.a) {
                                    pj4.b("processDialogsUpdate new messages are null");
                                }
                                i3 = i + 1;
                                unaVar = this;
                                j2 = j;
                                l = l2;
                                longSparseIntArray2 = longSparseIntArray;
                                arrayList3 = arrayList4;
                                cu6Var7 = cu6Var;
                                cu6Var8 = cu6Var2;
                                sparseIntArray2 = sparseIntArray;
                                cu6Var9 = cu6Var4;
                            }
                        }
                    }
                    cu6Var11.k(j3, dialog);
                    cu6Var13.k(j3, arrayList5);
                    int i12 = 0;
                    while (arrayList6 != null && i12 < arrayList6.size()) {
                        ug7 ug7Var2 = (ug7) arrayList6.get(i12);
                        if (ug7Var2 != null) {
                            i2 = i12;
                            cu6Var5 = cu6Var13;
                            if (ug7Var2.k.peer_id.channel_id == 0) {
                                sparseArray.remove(ug7Var2.f1());
                                long j5 = ug7Var2.k.random_id;
                                if (j5 != 0) {
                                    cu6Var10.l(j5);
                                }
                            }
                        } else {
                            i2 = i12;
                            cu6Var5 = cu6Var13;
                        }
                        i12 = i2 + 1;
                        cu6Var13 = cu6Var5;
                    }
                    cu6Var4 = cu6Var13;
                    if (arrayList5 != null) {
                        int i13 = 0;
                        while (i13 < arrayList5.size()) {
                            ug7 ug7Var3 = (ug7) arrayList5.get(i13);
                            int i14 = 0;
                            while (arrayList6 != null && i14 < arrayList6.size()) {
                                ug7 ug7Var4 = (ug7) arrayList6.get(i14);
                                if (ug7Var4 != null) {
                                    arrayList2 = arrayList6;
                                    if (ug7Var4.f1() == ug7Var3.f1()) {
                                        ug7Var3.Z = ug7Var4.Z;
                                        break;
                                    }
                                } else {
                                    arrayList2 = arrayList6;
                                }
                                i14++;
                                arrayList6 = arrayList2;
                            }
                            arrayList2 = arrayList6;
                            if (ug7Var3 != null && ug7Var3.k.peer_id.channel_id == 0) {
                                sparseArray.put(ug7Var3.f1(), ug7Var3);
                                ep7Var.R = Math.min(ep7Var.R, ug7Var3.k.date);
                                long j6 = ug7Var3.k.random_id;
                                if (j6 != 0) {
                                    cu6Var10.k(j6, ug7Var3);
                                }
                            }
                            i13++;
                            arrayList6 = arrayList2;
                        }
                    }
                    if (bocVar.v(j3)) {
                        bocVar.e(j3);
                    }
                    if (z2) {
                        j = 0;
                        ep7Var.J(dialog, null, 0L);
                        if (!g31.a) {
                        }
                        i3 = i + 1;
                        unaVar = this;
                        j2 = j;
                        l = l2;
                        longSparseIntArray2 = longSparseIntArray;
                        arrayList3 = arrayList4;
                        cu6Var7 = cu6Var;
                        cu6Var8 = cu6Var2;
                        sparseIntArray2 = sparseIntArray;
                        cu6Var9 = cu6Var4;
                    }
                } else {
                    if (z || ep7.E3(arrayList5) > ep7.E3(arrayList6)) {
                        cu6Var11.k(j3, dialog);
                        cu6Var13.k(j3, arrayList5);
                        for (int i15 = 0; i15 < arrayList6.size(); i15++) {
                            ug7 ug7Var5 = (ug7) arrayList6.get(i15);
                            if (ug7Var5 != null && ug7Var5.k.peer_id.channel_id == 0) {
                                sparseArray.remove(ug7Var5.f1());
                            }
                        }
                        if (arrayList5 != null) {
                            for (int i16 = 0; i16 < arrayList5.size(); i16++) {
                                ug7 ug7Var6 = (ug7) arrayList5.get(i16);
                                int i17 = 0;
                                while (true) {
                                    if (i17 >= arrayList6.size()) {
                                        break;
                                    }
                                    ug7 ug7Var7 = (ug7) arrayList6.get(i17);
                                    if (ug7Var7 != null && ug7Var7.f1() == ug7Var6.f1()) {
                                        ug7Var6.Z = ug7Var7.Z;
                                        break;
                                    }
                                    i17++;
                                }
                                if (ug7Var6 != null && ug7Var6.k.peer_id.channel_id == 0) {
                                    sparseArray.put(ug7Var6.f1(), ug7Var6);
                                    ep7Var.R = Math.min(ep7Var.R, ug7Var6.k.date);
                                    long j7 = ug7Var6.k.random_id;
                                    if (j7 != 0) {
                                        cu6Var10.k(j7, ug7Var6);
                                    }
                                }
                            }
                        }
                        for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                            long j8 = ((ug7) arrayList6.get(i18)).k.random_id;
                            if (j8 != 0) {
                                cu6Var10.l(j8);
                            }
                        }
                        if (bocVar.v(j3)) {
                            bocVar.e(j3);
                        }
                    }
                    cu6Var4 = cu6Var13;
                }
            }
            j = 0;
            i3 = i + 1;
            unaVar = this;
            j2 = j;
            l = l2;
            longSparseIntArray2 = longSparseIntArray;
            arrayList3 = arrayList4;
            cu6Var7 = cu6Var;
            cu6Var8 = cu6Var2;
            sparseIntArray2 = sparseIntArray;
            cu6Var9 = cu6Var4;
        }
        LongSparseIntArray longSparseIntArray3 = longSparseIntArray2;
        ArrayList arrayList7 = arrayList3;
        arrayList7.clear();
        int m = cu6Var11.m();
        int i19 = 0;
        while (i19 < m) {
            TLRPC.Dialog dialog3 = (TLRPC.Dialog) cu6Var11.n(i19);
            if (ep7Var.z0.h(dialog3.id) >= 0) {
                arrayList = arrayList7;
            } else {
                arrayList = arrayList7;
                arrayList.add(dialog3);
            }
            i19++;
            arrayList7 = arrayList;
        }
        ep7Var.i5(null);
        ep7Var.getNotificationCenter().k(v18.r, new Object[0]);
        ep7Var.getNotificationsController().J(longSparseIntArray3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x04d1  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x04dd A[Catch: all -> 0x04e3, TRY_LEAVE, TryCatch #3 {all -> 0x04e3, blocks: (B:191:0x04d5, B:193:0x04dd), top: B:190:0x04d5 }] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0570  */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r13v7 */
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
        ?? r13;
        String str2;
        String str3;
        Bitmap bitmap;
        char c;
        byte b = 4;
        byte b2 = 9;
        char c2 = '\b';
        byte b3 = 3;
        byte b4 = 5;
        boolean z3 = true;
        z3 = true;
        int i2 = 0;
        switch (this.a) {
            case 0:
                noa noaVar = (noa) this.c;
                TLObject tLObject = (TLObject) this.d;
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) this.e;
                zw1 zw1Var = (zw1) this.f;
                String str4 = (String) this.h;
                boolean z4 = this.b;
                if (tLObject == null) {
                    ek.n0(zw1Var, str4, false, z4);
                    return;
                }
                if (tLObject instanceof TLRPC.TL_urlAuthResultRequest) {
                    e58.b(false, noaVar.currentAccount, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultRequest) tLObject, null, null, null, false, null);
                    return;
                } else if (tLObject instanceof TLRPC.TL_urlAuthResultAccepted) {
                    e58.b(false, noaVar.currentAccount, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultAccepted) tLObject, null, null, null, false, null);
                    return;
                } else {
                    if (tLObject instanceof TLRPC.TL_urlAuthResultDefault) {
                        ek.n0(zw1Var, str4, false, z4);
                        return;
                    }
                    return;
                }
            case 1:
                ((CameraController) this.c).lambda$recordVideo$13(this.d, (CameraController.ICameraView) this.e, (File) this.f, this.b, (Runnable) this.h);
                return;
            case 2:
                rl1 rl1Var = (rl1) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                Activity activity = (Activity) this.h;
                boolean z5 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error == null) {
                    twoStepVerificationActivity.B0();
                    twoStepVerificationActivity.finishFragment();
                    if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueWithdrawalUrl) {
                        l21.u(rl1Var.getContext(), ((TLRPC.TL_payments_starsRevenueWithdrawalUrl) tLObject2).url);
                        if (z5) {
                            rl1Var.I(true);
                        }
                    }
                    rl1Var.K();
                    return;
                }
                if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                    if ("SRP_ID_INVALID".equals(tL_error.text)) {
                        ConnectionsManager.getInstance(rl1Var.r0).sendRequest(new TL_account.getPassword(), new el1((Object) rl1Var, (Object) twoStepVerificationActivity, z5, (byte) 0), 8);
                        return;
                    }
                    twoStepVerificationActivity.B0();
                    twoStepVerificationActivity.finishFragment();
                    d51.e0(tL_error);
                    return;
                }
                twoStepVerificationActivity.B0();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                alertDialog$Builder.a.V = on6.M0(2131751256, null);
                LinearLayout linearLayout = new LinearLayout(activity);
                linearLayout.setPadding(cm.M(24.0f), cm.M(2.0f), cm.M(24.0f), 0);
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                TextView textView = new TextView(activity);
                int i3 = j6c.d5;
                m7c.X(textView, i3, null);
                textView.setTextSize(1, 16.0f);
                textView.setGravity((on6.a0 ? 5 : 3) | 48);
                textView.setText(cm.V2(on6.M0(2131742283, null)));
                linearLayout.addView(textView, zdf.o(-1, -2));
                LinearLayout linearLayout2 = new LinearLayout(activity);
                linearLayout2.setOrientation(0);
                linearLayout.addView(linearLayout2, zdf.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                ImageView imageView = new ImageView(activity);
                imageView.setImageResource(R.drawable.list_circle);
                imageView.setPadding(on6.a0 ? cm.M(11.0f) : 0, cm.M(9.0f), on6.a0 ? 0 : cm.M(11.0f), 0);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                m7c.s(imageView, i3, null, mode);
                TextView textView2 = new TextView(activity);
                m7c.X(textView2, i3, null);
                textView2.setTextSize(1, 16.0f);
                textView2.setGravity((on6.a0 ? 5 : 3) | 48);
                textView2.setText(cm.V2(on6.M0(2131751259, null)));
                if (on6.a0) {
                    linearLayout2.addView(textView2, zdf.o(-1, -2));
                    linearLayout2.addView(imageView, zdf.r(-2, -2, 5));
                } else {
                    linearLayout2.addView(imageView, zdf.o(-2, -2));
                    linearLayout2.addView(textView2, zdf.o(-1, -2));
                }
                LinearLayout m = nk4.m(activity, 0);
                linearLayout.addView(m, zdf.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                ImageView imageView2 = new ImageView(activity);
                imageView2.setImageResource(R.drawable.list_circle);
                imageView2.setPadding(on6.a0 ? cm.M(11.0f) : 0, cm.M(9.0f), on6.a0 ? 0 : cm.M(11.0f), 0);
                m7c.s(imageView2, i3, null, mode);
                TextView textView3 = new TextView(activity);
                m7c.X(textView3, i3, null);
                textView3.setTextSize(1, 16.0f);
                textView3.setGravity((on6.a0 ? 5 : 3) | 48);
                textView3.setText(cm.V2(on6.M0(2131751258, null)));
                if (on6.a0) {
                    m.addView(textView3, zdf.o(-1, -2));
                    i = 5;
                    m.addView(imageView2, zdf.r(-2, -2, 5));
                } else {
                    i = 5;
                    m.addView(imageView2, zdf.o(-2, -2));
                    m.addView(textView3, zdf.o(-1, -2));
                }
                if ("PASSWORD_MISSING".equals(tL_error.text)) {
                    alertDialog$Builder.j(on6.M0(2131751250, null), new uk1(rl1Var));
                    alertDialog$Builder.g(on6.M0(2131752564, null), null);
                } else {
                    TextView textView4 = new TextView(activity);
                    m7c.X(textView4, i3, null);
                    textView4.setTextSize(1, 16.0f);
                    le9.q(textView4, (on6.a0 ? i : 3) | 48, null, 2131751257);
                    linearLayout.addView(textView4, zdf.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                    alertDialog$Builder.g(on6.M0(2131747437, null), null);
                }
                twoStepVerificationActivity.showDialog(alertDialog$Builder.a);
                return;
            case 3:
                ((zw1) this.f).c9((bf2) this.c, this.b, (String) this.h, (TLRPC.User[]) this.d, (CharacterStyle) this.e);
                return;
            case 4:
                zw1 zw1Var2 = (zw1) this.f;
                ee eeVar = (ee) this.c;
                boolean[] zArr = (boolean[]) this.d;
                boolean z6 = this.b;
                ug7 ug7Var = (ug7) this.e;
                TLRPC.TL_webPage tL_webPage = (TLRPC.TL_webPage) this.h;
                try {
                    eeVar.dismiss();
                } catch (Throwable unused) {
                }
                if (zArr[0]) {
                    return;
                }
                if (z6) {
                    zw1Var2.createArticleViewer(false).L(ug7Var, tL_webPage, null, null);
                    return;
                }
                try {
                    cm.u2(ug7Var, zw1Var2.getParentActivity(), zw1Var2.Ka, false);
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    zw1Var2.L4(ug7Var);
                    return;
                }
            case 5:
                uc2 uc2Var = (uc2) this.c;
                TLRPC.TL_channels_toggleUsername tL_channels_toggleUsername = (TLRPC.TL_channels_toggleUsername) this.e;
                TLObject tLObject3 = (TLObject) this.d;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.f;
                boolean z7 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                wc2 wc2Var = uc2Var.a;
                xc2 xc2Var = wc2Var.m3;
                xc2Var.T.remove(tL_channels_toggleUsername.username);
                if (tLObject3 instanceof TLRPC.TL_boolTrue) {
                    wc2Var.G1(tL_username, !z7, false);
                } else if (tL_error2 == null || !"USERNAMES_ACTIVE_TOO_MUCH".equals(tL_error2.text)) {
                    wc2Var.G1(tL_username, z7, true);
                    xc2Var.i0();
                } else {
                    cm.f3(new hm7((Object) uc2Var, (Object) tL_username, z7, (byte) 14));
                }
                xc2Var.getMessagesController().J5(tL_username.username, xc2Var.b0, tL_username.active);
                return;
            case 6:
                gz2 gz2Var = (gz2) this.c;
                boolean z8 = this.b;
                ArrayList arrayList = (ArrayList) this.d;
                HashMap hashMap = (HashMap) this.e;
                HashMap hashMap2 = (HashMap) this.f;
                ArrayList arrayList2 = (ArrayList) this.h;
                if (z8) {
                    int size = arrayList.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        TLRPC.User X1 = gz2Var.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i4)).user_id));
                        if (X1 != null && !TextUtils.isEmpty(X1.phone)) {
                            String str5 = X1.phone;
                            dz2 dz2Var = (dz2) hashMap.get(str5.substring(Math.max(0, str5.length() - 7)));
                            if (dz2Var == null) {
                                String a = dz2.a(X1.first_name, X1.last_name);
                                ArrayList arrayList3 = (ArrayList) hashMap2.get(a);
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                    hashMap2.put(a, arrayList3);
                                    arrayList2.add(a);
                                }
                                arrayList3.add(X1);
                            } else if (dz2Var.m == null) {
                                dz2Var.m = X1;
                            }
                        }
                    }
                }
                Collator u = gz2.u();
                Iterator it = hashMap2.values().iterator();
                while (it.hasNext()) {
                    Collections.sort((ArrayList) it.next(), new jp0(u, b3));
                }
                Collections.sort(arrayList2, new jp0(u, b));
                cm.f3(new ty2(gz2Var, arrayList2, hashMap, hashMap2));
                return;
            case 7:
                g53 g53Var = (g53) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                f71 f71Var = (f71) this.e;
                boolean z9 = this.b;
                HashSet hashSet = (HashSet) this.f;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.h;
                if (!(tLObject4 instanceof TLRPC.Updates)) {
                    if (!(tLObject4 instanceof TL_phone.groupCall)) {
                        if (tL_error3 != null) {
                            wz8.v(g53Var.H, g53Var.K0, tL_error3, false);
                            return;
                        }
                        return;
                    }
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject4;
                    ep7.s1(g53Var.a).k4(groupcall.users, false);
                    ep7.s1(g53Var.a).d4(groupcall.chats, false);
                    if (LaunchActivity.L1 == null) {
                        g53Var.W1 = false;
                        f71Var.setLoading(false);
                        return;
                    }
                    TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                    TLRPC.GroupCall groupCall = groupcall.call;
                    tL_inputGroupCall.id = groupCall.id;
                    tL_inputGroupCall.access_hash = groupCall.access_hash;
                    g53Var.dismiss();
                    u5d.g(LaunchActivity.L1, g53Var.a, tL_inputGroupCall, z9, groupcall.call, hashSet);
                    return;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject4;
                ep7.s1(g53Var.a).k4(updates.users, false);
                ep7.s1(g53Var.a).d4(updates.chats, false);
                ArrayList y0 = ep7.y0(updates, TL_update.TL_updateGroupCall.class);
                int size2 = y0.size();
                int i5 = 0;
                TLRPC.GroupCall groupCall2 = null;
                while (i5 < size2) {
                    Object obj = y0.get(i5);
                    i5++;
                    groupCall2 = ((TL_update.TL_updateGroupCall) obj).call;
                }
                Utilities.d.b(new xy2(g53Var, updates, b2));
                if (groupCall2 == null || LaunchActivity.L1 == null) {
                    g53Var.W1 = false;
                    f71Var.setLoading(false);
                    return;
                }
                TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
                tL_inputGroupCall2.id = groupCall2.id;
                tL_inputGroupCall2.access_hash = groupCall2.access_hash;
                g53Var.dismiss();
                u5d.g(LaunchActivity.L1, g53Var.a, tL_inputGroupCall2, z9, groupCall2, hashSet);
                return;
            case 8:
                ((i84) this.c).H((tw4) this.e, (TLObject) this.d, (TLRPC.StickerSet) this.f, (TLRPC.Document) this.h, this.b, true);
                return;
            case 9:
                ui4 ui4Var = (ui4) this.c;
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
                    if (ui4Var.a1) {
                        try {
                            GZIPInputStream gZIPInputStream = new GZIPInputStream(new FileInputStream(file5));
                            kj4.p(gZIPInputStream, ui4Var.K0);
                            gZIPInputStream.close();
                            file5.delete();
                            file = ui4Var.K0;
                            try {
                                ui4Var.a1 = false;
                            } catch (ZipException unused2) {
                                file5 = file;
                                z = false;
                                ui4Var.a1 = z;
                                if (ui4Var.a1) {
                                }
                            } catch (Throwable th) {
                                th = th;
                                Typeface typeface = cm.a;
                                pj4.g(th, !((th instanceof FileNotFoundException) || (th instanceof EOFException)));
                                if (g31.a) {
                                    pj4.d("unable to ungzip temp = " + file5 + " to final = " + ui4Var.L0);
                                }
                                file5 = file;
                                if (ui4Var.a1) {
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
                    if (ui4Var.a1) {
                        Utilities.d.b(new ki4(ui4Var, b4));
                        return;
                    }
                    if (ui4Var.p0 instanceof TLRPC.TL_theme) {
                        try {
                            renameTo = cm.E(file5, ui4Var.L0);
                        } catch (Exception e2) {
                            pj4.g(e2, true);
                            z2 = false;
                            if (!z2) {
                                try {
                                    z2 = cm.E(file5, ui4Var.L0);
                                    if (z2) {
                                    }
                                } catch (Throwable th3) {
                                    pj4.g(th3, true);
                                }
                            }
                            if (z2) {
                            }
                            Utilities.d.b(new pi4(ui4Var, z10, z3 ? (byte) 1 : (byte) 0));
                            return;
                        }
                    } else {
                        try {
                            if (ui4Var.c1 != null) {
                                synchronized (ui4.m1) {
                                    try {
                                        ui4Var.L0 = new File(ui4Var.T0, ui4Var.s);
                                        int i6 = 1;
                                        while (ui4Var.L0.exists()) {
                                            int lastIndexOf = ui4Var.s.lastIndexOf(46);
                                            ui4Var.L0 = new File(ui4Var.T0, lastIndexOf > 0 ? ui4Var.s.substring(0, lastIndexOf) + " (" + i6 + ")" + ui4Var.s.substring(lastIndexOf) : ui4Var.s + " (" + i6 + ")");
                                            i6++;
                                        }
                                    } finally {
                                    }
                                }
                            }
                            renameTo = file5.renameTo(ui4Var.L0);
                        } catch (Exception e3) {
                            pj4.g(e3, true);
                            z2 = false;
                            if (!z2) {
                            }
                            if (z2) {
                            }
                            Utilities.d.b(new pi4(ui4Var, z10, z3 ? (byte) 1 : (byte) 0));
                            return;
                        }
                    }
                    z2 = renameTo;
                    if (!z2 && ui4Var.m0 == 3) {
                        z2 = cm.E(file5, ui4Var.L0);
                        if (z2) {
                            ui4Var.L0.delete();
                        }
                    }
                    if (z2) {
                        ui4Var.O0 = true;
                        if (ui4Var.c1 != null && ui4Var.L0.exists()) {
                            ij4 ij4Var = ui4Var.g0;
                            zy zyVar = ui4Var.c1;
                            File file6 = ui4Var.L0;
                            xj4 xj4Var = ij4Var.e.d;
                            long j = zyVar.b;
                            int i7 = zyVar.c;
                            byte b5 = zyVar.d;
                            String file7 = file6 != null ? file6.toString() : null;
                            xj4Var.getClass();
                            xj4Var.i(new uj4(xj4Var, j, i7, b5, file7, 0));
                        }
                    } else {
                        if (g31.a) {
                            pj4.d("unable to rename temp = " + file5 + " to final = " + ui4Var.L0 + " retry = " + ui4Var.m0);
                        }
                        int i8 = ui4Var.m0 + 1;
                        ui4Var.m0 = i8;
                        if (i8 < 3) {
                            ui4Var.Y = (byte) 1;
                            Utilities.d.c(new pi4(ui4Var, z10, (byte) 0), 200L);
                            return;
                        } else {
                            ui4Var.L0 = file5;
                            ui4Var.O0 = false;
                        }
                    }
                }
                Utilities.d.b(new pi4(ui4Var, z10, z3 ? (byte) 1 : (byte) 0));
                return;
            case 10:
                cc7 cc7Var = (cc7) this.c;
                Pair pair = (Pair) this.d;
                cc7Var.b.i.x(((Integer) pair.first).intValue(), (sb7) pair.second, (im6) this.e, (k57) this.f, (IOException) this.h, this.b);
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
                f6c f6cVar = (f6c) this.f;
                if (!TextUtils.equals(str6, str7) && (!z11 || !hashSet2.contains(str6))) {
                    z3 = false;
                }
                c8Var.setRightIcon(z3 ? R.drawable.news_menu_check : 0);
                if (z3 && c8Var.getRightIcon() != null) {
                    c8Var.getRightIcon().setColorFilter(new PorterDuffColorFilter(j6c.u0(j6c.A6, f6cVar), PorterDuff.Mode.SRC_IN));
                }
                c8Var.setPadding(cm.M(16.0f), 0, cm.M(15.0f), 0);
                return;
            case 13:
                byte b6 = 24;
                e08 e08Var = (e08) this.c;
                mi6 mi6Var = (mi6) this.d;
                boolean z12 = this.b;
                String str8 = (String) this.h;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                if (e08Var.a.getParentActivity() != null) {
                    y56 L = y56.L(e08Var.a, mi6Var);
                    cba e4 = e08Var.e(L);
                    if (z12 && e08Var.a().q4.x0.f) {
                        str = null;
                        r13 = 0;
                        L.b(R.drawable.ic_gram, on6.M0(2131742512, null), new zz7(e08Var, str8, b), false);
                    } else {
                        str = null;
                        r13 = 0;
                    }
                    L.b(R.drawable.msg_copy, on6.M0(2131742668, str), new b08(e08Var, e4, str8, r13), r13);
                    if (z12) {
                        L.b(R.drawable.msg_search, on6.M0(2131742382, str), new zz7(e08Var, str8, b4), r13);
                        L.k();
                        if (userArr[r13] != null) {
                            L.j(e08Var.a.getCurrentAccount(), userArr[r13].id, new dq7(e08Var, userArr, b6));
                        } else {
                            L.p(13, -1, on6.M0(2131742715, null));
                        }
                    }
                    e08Var.h(e4, L, mi6Var, characterStyle, null);
                    return;
                }
                return;
            case 14:
                pcb pcbVar = (pcb) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                of5 of5Var = (of5) this.f;
                TwoStepVerificationActivity twoStepVerificationActivity2 = (TwoStepVerificationActivity) this.h;
                boolean z13 = this.b;
                TLObject tLObject5 = (TLObject) this.d;
                long j2 = pcbVar.R1;
                if (pcbVar.getContext() != null) {
                    if (tL_error4 != null && of5Var != null && tL_error4.text.startsWith("TMP_PASSWORD")) {
                        of5Var.a(Boolean.TRUE);
                        return;
                    }
                    if (of5Var != null) {
                        of5Var.a(Boolean.FALSE);
                    }
                    if (tL_error4 != null) {
                        pcbVar.N1(tL_error4, twoStepVerificationActivity2, z13);
                        return;
                    }
                    if (twoStepVerificationActivity2 != null) {
                        twoStepVerificationActivity2.B0();
                        twoStepVerificationActivity2.finishFragment();
                    }
                    if (tLObject5 instanceof TL_stars.starGiftWithdrawalUrl) {
                        l21.w(pcbVar.getContext(), ((TL_stars.starGiftWithdrawalUrl) tLObject5).url, false);
                        return;
                    }
                    if (!(tLObject5 instanceof TLRPC.TL_boolTrue)) {
                        if (tLObject5 instanceof TLRPC.TL_boolFalse) {
                            d51.c0("NULL_ERROR");
                            return;
                        }
                        return;
                    }
                    TL_stars.TL_starGiftUnique y1 = pcbVar.y1();
                    c D = c.D(pcbVar.a);
                    if (y1 != null) {
                        str2 = y1.gift_address;
                        str3 = y1.slug;
                    } else {
                        str2 = null;
                        str3 = null;
                    }
                    mc5 mc5Var = D.C;
                    cm.r(mc5Var);
                    D.z = str2;
                    D.A = str3;
                    D.B = 0;
                    D.B().d();
                    D.H().h();
                    D.M();
                    int i9 = D.B;
                    long[] jArr = c.V;
                    if (i9 < 7) {
                        D.B = i9 + 1;
                        cm.g3(mc5Var, jArr[i9]);
                    }
                    long e5 = ztc.h(pcbVar.a).e();
                    afb.v(pcbVar.a, false).M(e5);
                    if (j2 != 0 && j2 != e5) {
                        afb.v(pcbVar.a, false).M(j2);
                    }
                    if (y1 != null && !TextUtils.isEmpty(y1.slug)) {
                        int i10 = pcbVar.a;
                        String str9 = y1.slug;
                        HashMap hashMap3 = j88.a;
                        if (!TextUtils.isEmpty(str9)) {
                            cm.g3(new pq1(i10, 0, str9, z3), j88.c[0]);
                        }
                        cm.f3(new eza(new f5b((byte) 1), y1.getDocument(), on6.M0(2131750026, null), b2));
                    }
                    pcbVar.dismiss();
                    return;
                }
                return;
            default:
                ydd yddVar = (ydd) this.c;
                int[] iArr = (int[]) this.d;
                int[] iArr2 = (int[]) this.e;
                int[] iArr3 = (int[]) this.f;
                int[] iArr4 = (int[]) this.h;
                boolean z14 = this.b;
                ju3 ju3Var = zfd.a;
                int i11 = 0;
                while (true) {
                    int i12 = v18.J4;
                    if (i11 >= 288) {
                        int i13 = 0;
                        while (i13 < 288) {
                            for (int i14 = i2; i14 < 288; i14++) {
                                iArr4[i14] = iArr3[(i14 * v18.K4) + i13];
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
                                iArr3[(i15 * v18.K4) + i13] = zfd.b[i16];
                                i15++;
                                i12 = v18.J4;
                                i2 = 0;
                            }
                            i13++;
                            i12 = v18.J4;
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
                                    int i23 = ((255 - i22) * max2) / v18.d4;
                                    int i24 = i22 + i23;
                                    int i25 = ((i21 >> 16) & v18.d4) * i22;
                                    int i26 = i23 * v18.d4;
                                    c = c2;
                                    i21 = ((((i21 & v18.d4) * i22) + i26) / i24) | (i24 << 24) | (((i25 + i26) / i24) << 16) | ((((((i21 >> 8) & v18.d4) * i22) + i26) / i24) << 8);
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
                                Bitmap createBitmap = Bitmap.createBitmap(iArr2, v18.K4, v18.K4, Bitmap.Config.ARGB_8888);
                                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 128, 128, true);
                                Bitmap extractAlpha = createScaledBitmap.extractAlpha();
                                bitmap = Bitmap.createBitmap(v18.F2, v18.F2, Bitmap.Config.ALPHA_8);
                                Paint paint = new Paint(1);
                                paint.setMaskFilter(new BlurMaskFilter(5.0f, BlurMaskFilter.Blur.NORMAL));
                                new Canvas(bitmap).drawBitmap(extractAlpha, 24.0f, 24.0f, paint);
                                createBitmap.recycle();
                                createScaledBitmap.recycle();
                                extractAlpha.recycle();
                                cm.f3(new i4d(yddVar, iArr2, bitmap));
                                return;
                            }
                        }
                        bitmap = null;
                        cm.f3(new i4d(yddVar, iArr2, bitmap));
                        return;
                    }
                    int i29 = i11 * v18.K4;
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

    public /* synthetic */ una(zw1 zw1Var, ee eeVar, boolean[] zArr, boolean z, ug7 ug7Var, TLRPC.TL_webPage tL_webPage) {
        this.a = (byte) 4;
        this.f = zw1Var;
        this.c = eeVar;
        this.d = zArr;
        this.b = z;
        this.e = ug7Var;
        this.h = tL_webPage;
    }

    public /* synthetic */ una(zw1 zw1Var, bf2 bf2Var, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        this.a = (byte) 3;
        this.f = zw1Var;
        this.c = bf2Var;
        this.b = z;
        this.h = str;
        this.d = userArr;
        this.e = characterStyle;
    }

    public /* synthetic */ una(uc2 uc2Var, TLRPC.TL_channels_toggleUsername tL_channels_toggleUsername, TLObject tLObject, TLRPC.TL_username tL_username, boolean z, TLRPC.TL_error tL_error) {
        this.a = (byte) 5;
        this.c = uc2Var;
        this.e = tL_channels_toggleUsername;
        this.d = tLObject;
        this.f = tL_username;
        this.b = z;
        this.h = tL_error;
    }

    public /* synthetic */ una(gz2 gz2Var, boolean z, ArrayList arrayList, HashMap hashMap, HashMap hashMap2, ArrayList arrayList2) {
        this.a = (byte) 6;
        this.c = gz2Var;
        this.b = z;
        this.d = arrayList;
        this.e = hashMap;
        this.f = hashMap2;
        this.h = arrayList2;
    }

    public /* synthetic */ una(g53 g53Var, TLObject tLObject, f71 f71Var, boolean z, HashSet hashSet, TLRPC.TL_error tL_error) {
        this.a = (byte) 7;
        this.c = g53Var;
        this.d = tLObject;
        this.e = f71Var;
        this.b = z;
        this.f = hashSet;
        this.h = tL_error;
    }

    public /* synthetic */ una(byte b, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, boolean z) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = z;
        this.h = obj5;
    }

    public /* synthetic */ una(e08 e08Var, mi6 mi6Var, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        this.a = (byte) 13;
        this.c = e08Var;
        this.d = mi6Var;
        this.b = z;
        this.h = str;
        this.e = userArr;
        this.f = characterStyle;
    }

    public /* synthetic */ una(KeyEvent.Callback callback, TLRPC.TL_error tL_error, Object obj, Object obj2, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.c = callback;
        this.e = tL_error;
        this.f = obj;
        this.h = obj2;
        this.b = z;
        this.d = tLObject;
    }

    public /* synthetic */ una(Object obj, Object obj2, Object obj3, Object obj4, Serializable serializable, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = serializable;
        this.b = z;
    }

    public /* synthetic */ una(String str, String str2, boolean z, HashSet hashSet, c8 c8Var, f6c f6cVar) {
        this.a = (byte) 12;
        this.h = str;
        this.c = str2;
        this.b = z;
        this.d = hashSet;
        this.e = c8Var;
        this.f = f6cVar;
    }
}
