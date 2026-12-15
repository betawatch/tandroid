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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class aga implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ aga(p54 p54Var, xs4 xs4Var, TLObject tLObject, TLRPC.StickerSet stickerSet, TLRPC.Document document, boolean z) {
        this.a = (byte) 8;
        this.c = p54Var;
        this.e = xs4Var;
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
        wo6 wo6Var;
        wo6 wo6Var2;
        SparseIntArray sparseIntArray;
        wo6 wo6Var3;
        boolean z;
        int i;
        wo6 wo6Var4;
        ArrayList arrayList2;
        int i2;
        wo6 wo6Var5;
        long j;
        wo6 wo6Var6;
        aga agaVar = this;
        oj7 oj7Var = (oj7) agaVar.c;
        TLRPC.TL_messages_dialogs tL_messages_dialogs = (TLRPC.TL_messages_dialogs) agaVar.d;
        wo6 wo6Var7 = (wo6) agaVar.e;
        wo6 wo6Var8 = (wo6) agaVar.f;
        LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) agaVar.h;
        ArrayList arrayList3 = oj7Var.y;
        SparseIntArray sparseIntArray2 = oj7Var.U1;
        wo6 wo6Var9 = oj7Var.U;
        wo6 wo6Var10 = oj7Var.V;
        SparseArray sparseArray = oj7Var.X;
        lfc lfcVar = oj7Var.l4;
        wo6 wo6Var11 = oj7Var.T;
        Long l = 0L;
        long j2 = 0;
        oj7Var.k4(tL_messages_dialogs.users, true);
        oj7Var.d4(tL_messages_dialogs.chats, true);
        int i3 = 0;
        while (i3 < wo6Var7.m()) {
            Long l2 = l;
            long j3 = wo6Var7.j(i3);
            if (o21.a) {
                longSparseIntArray = longSparseIntArray2;
                cg4.b("processDialogsUpdate " + j3);
            } else {
                longSparseIntArray = longSparseIntArray2;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) wo6Var7.n(i3);
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) wo6Var11.f(j3);
            ArrayList arrayList4 = arrayList3;
            ArrayList arrayList5 = (ArrayList) wo6Var8.f(dialog.id);
            boolean z2 = agaVar.b;
            if (dialog2 == null) {
                if (o21.a) {
                    cg4.b("processDialogsUpdate dialog null");
                }
                wo6Var = wo6Var7;
                sparseIntArray2.put(dialog.folder_id, sparseIntArray2.get(dialog.folder_id, 0) + 1);
                wo6Var11.k(j3, dialog);
                wo6Var9.k(j3, arrayList5);
                if (arrayList5 == null || arrayList5.size() <= 0) {
                    wo6Var2 = wo6Var8;
                    if (z2) {
                        oj7Var.J(dialog, null, j2);
                    }
                    if (o21.a) {
                        cg4.b("processDialogsUpdate new message is null");
                    }
                } else {
                    int i4 = 0;
                    while (i4 < arrayList5.size()) {
                        db7 db7Var = (db7) arrayList5.get(i4);
                        if (db7Var != null) {
                            wo6Var6 = wo6Var8;
                            if (db7Var.k.peer_id.channel_id == j2) {
                                sparseArray.put(db7Var.f1(), db7Var);
                                oj7Var.O = Math.min(oj7Var.O, db7Var.k.date);
                                long j4 = db7Var.k.random_id;
                                if (j4 != j2) {
                                    wo6Var10.k(j4, db7Var);
                                }
                            }
                        } else {
                            wo6Var6 = wo6Var8;
                        }
                        i4++;
                        wo6Var8 = wo6Var6;
                    }
                    wo6Var2 = wo6Var8;
                    if (o21.a) {
                        cg4.b("processDialogsUpdate new message not null");
                    }
                }
                if (lfcVar.v(j3)) {
                    lfcVar.e(j3);
                }
                sparseIntArray = sparseIntArray2;
                wo6Var4 = wo6Var9;
                i = i3;
            } else {
                wo6Var = wo6Var7;
                wo6Var2 = wo6Var8;
                if (o21.a) {
                    cg4.b("processDialogsUpdate dialog not null");
                }
                dialog2.unread_count = dialog.unread_count;
                int i5 = dialog2.unread_mentions_count;
                int i6 = dialog.unread_mentions_count;
                sparseIntArray = sparseIntArray2;
                if (i5 != i6) {
                    dialog2.unread_mentions_count = i6;
                    wo6 wo6Var12 = wo6Var9;
                    if (oj7Var.p0.contains(Long.valueOf(dialog2.id))) {
                        wo6Var3 = wo6Var12;
                        oj7Var.getNotificationCenter().k(uv7.g1, Long.valueOf(dialog2.id), l2, Integer.valueOf(dialog2.unread_mentions_count));
                    } else {
                        wo6Var3 = wo6Var12;
                    }
                } else {
                    wo6Var3 = wo6Var9;
                }
                int i7 = dialog2.unread_reactions_count;
                int i8 = dialog.unread_reactions_count;
                if (i7 != i8) {
                    dialog2.unread_reactions_count = i8;
                    oj7Var.getNotificationCenter().k(uv7.d5, Long.valueOf(dialog2.id), l2, Integer.valueOf(dialog2.unread_reactions_count), null);
                }
                int i9 = dialog2.unread_poll_votes_count;
                int i10 = dialog.unread_poll_votes_count;
                if (i9 != i10) {
                    dialog2.unread_poll_votes_count = i10;
                    oj7Var.getNotificationCenter().k(uv7.e5, Long.valueOf(dialog2.id), l2, Integer.valueOf(dialog2.unread_poll_votes_count), null);
                }
                wo6 wo6Var13 = wo6Var3;
                ArrayList arrayList6 = (ArrayList) wo6Var13.f(j3);
                for (int i11 = 0; arrayList6 != null && i11 < arrayList6.size(); i11++) {
                    if (arrayList6.get(i11) != null && ((db7) arrayList6.get(i11)).Z) {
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
                    cg4.b(sb.toString());
                    cg4.b("processDialogsUpdate oldMsgDeleted " + z);
                } else {
                    i = i3;
                }
                if (arrayList6 == null || dialog2.top_message > 0) {
                    if (!z && dialog.top_message <= dialog2.top_message) {
                        if ((arrayList6 == null) == (arrayList5 == null) && (arrayList6 == null || arrayList5 == null || arrayList6.size() == arrayList5.size())) {
                            wo6Var4 = wo6Var13;
                            if (z2 && arrayList5 == null) {
                                j = 0;
                                oj7Var.J(dialog, null, 0L);
                                if (!o21.a) {
                                    cg4.b("processDialogsUpdate new messages are null");
                                }
                                i3 = i + 1;
                                agaVar = this;
                                j2 = j;
                                l = l2;
                                longSparseIntArray2 = longSparseIntArray;
                                arrayList3 = arrayList4;
                                wo6Var7 = wo6Var;
                                wo6Var8 = wo6Var2;
                                sparseIntArray2 = sparseIntArray;
                                wo6Var9 = wo6Var4;
                            }
                        }
                    }
                    wo6Var11.k(j3, dialog);
                    wo6Var13.k(j3, arrayList5);
                    int i12 = 0;
                    while (arrayList6 != null && i12 < arrayList6.size()) {
                        db7 db7Var2 = (db7) arrayList6.get(i12);
                        if (db7Var2 != null) {
                            i2 = i12;
                            wo6Var5 = wo6Var13;
                            if (db7Var2.k.peer_id.channel_id == 0) {
                                sparseArray.remove(db7Var2.f1());
                                long j5 = db7Var2.k.random_id;
                                if (j5 != 0) {
                                    wo6Var10.l(j5);
                                }
                            }
                        } else {
                            i2 = i12;
                            wo6Var5 = wo6Var13;
                        }
                        i12 = i2 + 1;
                        wo6Var13 = wo6Var5;
                    }
                    wo6Var4 = wo6Var13;
                    if (arrayList5 != null) {
                        int i13 = 0;
                        while (i13 < arrayList5.size()) {
                            db7 db7Var3 = (db7) arrayList5.get(i13);
                            int i14 = 0;
                            while (arrayList6 != null && i14 < arrayList6.size()) {
                                db7 db7Var4 = (db7) arrayList6.get(i14);
                                if (db7Var4 != null) {
                                    arrayList2 = arrayList6;
                                    if (db7Var4.f1() == db7Var3.f1()) {
                                        db7Var3.Z = db7Var4.Z;
                                        break;
                                    }
                                } else {
                                    arrayList2 = arrayList6;
                                }
                                i14++;
                                arrayList6 = arrayList2;
                            }
                            arrayList2 = arrayList6;
                            if (db7Var3 != null && db7Var3.k.peer_id.channel_id == 0) {
                                sparseArray.put(db7Var3.f1(), db7Var3);
                                oj7Var.O = Math.min(oj7Var.O, db7Var3.k.date);
                                long j6 = db7Var3.k.random_id;
                                if (j6 != 0) {
                                    wo6Var10.k(j6, db7Var3);
                                }
                            }
                            i13++;
                            arrayList6 = arrayList2;
                        }
                    }
                    if (lfcVar.v(j3)) {
                        lfcVar.e(j3);
                    }
                    if (z2) {
                        j = 0;
                        oj7Var.J(dialog, null, 0L);
                        if (!o21.a) {
                        }
                        i3 = i + 1;
                        agaVar = this;
                        j2 = j;
                        l = l2;
                        longSparseIntArray2 = longSparseIntArray;
                        arrayList3 = arrayList4;
                        wo6Var7 = wo6Var;
                        wo6Var8 = wo6Var2;
                        sparseIntArray2 = sparseIntArray;
                        wo6Var9 = wo6Var4;
                    }
                } else {
                    if (z || oj7.E3(arrayList5) > oj7.E3(arrayList6)) {
                        wo6Var11.k(j3, dialog);
                        wo6Var13.k(j3, arrayList5);
                        for (int i15 = 0; i15 < arrayList6.size(); i15++) {
                            db7 db7Var5 = (db7) arrayList6.get(i15);
                            if (db7Var5 != null && db7Var5.k.peer_id.channel_id == 0) {
                                sparseArray.remove(db7Var5.f1());
                            }
                        }
                        if (arrayList5 != null) {
                            for (int i16 = 0; i16 < arrayList5.size(); i16++) {
                                db7 db7Var6 = (db7) arrayList5.get(i16);
                                int i17 = 0;
                                while (true) {
                                    if (i17 >= arrayList6.size()) {
                                        break;
                                    }
                                    db7 db7Var7 = (db7) arrayList6.get(i17);
                                    if (db7Var7 != null && db7Var7.f1() == db7Var6.f1()) {
                                        db7Var6.Z = db7Var7.Z;
                                        break;
                                    }
                                    i17++;
                                }
                                if (db7Var6 != null && db7Var6.k.peer_id.channel_id == 0) {
                                    sparseArray.put(db7Var6.f1(), db7Var6);
                                    oj7Var.O = Math.min(oj7Var.O, db7Var6.k.date);
                                    long j7 = db7Var6.k.random_id;
                                    if (j7 != 0) {
                                        wo6Var10.k(j7, db7Var6);
                                    }
                                }
                            }
                        }
                        for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                            long j8 = ((db7) arrayList6.get(i18)).k.random_id;
                            if (j8 != 0) {
                                wo6Var10.l(j8);
                            }
                        }
                        if (lfcVar.v(j3)) {
                            lfcVar.e(j3);
                        }
                    }
                    wo6Var4 = wo6Var13;
                }
            }
            j = 0;
            i3 = i + 1;
            agaVar = this;
            j2 = j;
            l = l2;
            longSparseIntArray2 = longSparseIntArray;
            arrayList3 = arrayList4;
            wo6Var7 = wo6Var;
            wo6Var8 = wo6Var2;
            sparseIntArray2 = sparseIntArray;
            wo6Var9 = wo6Var4;
        }
        LongSparseIntArray longSparseIntArray3 = longSparseIntArray2;
        ArrayList arrayList7 = arrayList3;
        arrayList7.clear();
        int m = wo6Var11.m();
        int i19 = 0;
        while (i19 < m) {
            TLRPC.Dialog dialog3 = (TLRPC.Dialog) wo6Var11.n(i19);
            if (oj7Var.w0.h(dialog3.id) >= 0) {
                arrayList = arrayList7;
            } else {
                arrayList = arrayList7;
                arrayList.add(dialog3);
            }
            i19++;
            arrayList7 = arrayList;
        }
        oj7Var.i5(null);
        oj7Var.getNotificationCenter().k(uv7.r, new Object[0]);
        oj7Var.getNotificationsController().J(longSparseIntArray3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x04d2 A[Catch: all -> 0x04d8, TRY_LEAVE, TryCatch #6 {all -> 0x04d8, blocks: (B:215:0x04ca, B:217:0x04d2), top: B:214:0x04ca }] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0524  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0565  */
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
        boolean E;
        boolean z2;
        String str;
        ?? r15;
        String str2;
        String str3;
        Bitmap bitmap;
        byte b;
        byte b2 = 13;
        byte b3 = 4;
        byte b4 = 3;
        byte b5 = 5;
        byte b6 = 8;
        boolean z3 = true;
        z3 = true;
        int i2 = 0;
        switch (this.a) {
            case 0:
                tga tgaVar = (tga) this.c;
                TLObject tLObject = (TLObject) this.d;
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) this.e;
                gw1 gw1Var = (gw1) this.f;
                String str4 = (String) this.h;
                boolean z4 = this.b;
                if (tLObject == null) {
                    dk.n0(gw1Var, str4, false, z4);
                    return;
                }
                if (tLObject instanceof TLRPC.TL_urlAuthResultRequest) {
                    dz7.b(false, tgaVar.currentAccount, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultRequest) tLObject, null, null, null, false, null);
                    return;
                } else if (tLObject instanceof TLRPC.TL_urlAuthResultAccepted) {
                    dz7.b(false, tgaVar.currentAccount, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultAccepted) tLObject, null, null, null, false, null);
                    return;
                } else {
                    if (tLObject instanceof TLRPC.TL_urlAuthResultDefault) {
                        dk.n0(gw1Var, str4, false, z4);
                        return;
                    }
                    return;
                }
            case 1:
                ((CameraController) this.c).lambda$recordVideo$13(this.d, (CameraController.ICameraView) this.e, (File) this.f, this.b, (Runnable) this.h);
                return;
            case 2:
                vk1 vk1Var = (vk1) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                Activity activity = (Activity) this.h;
                boolean z5 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error == null) {
                    twoStepVerificationActivity.u0();
                    twoStepVerificationActivity.finishFragment();
                    if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueWithdrawalUrl) {
                        v11.u(vk1Var.getContext(), ((TLRPC.TL_payments_starsRevenueWithdrawalUrl) tLObject2).url);
                        if (z5) {
                            vk1Var.I(true);
                        }
                    }
                    vk1Var.K();
                    return;
                }
                if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                    if ("SRP_ID_INVALID".equals(tL_error.text)) {
                        ConnectionsManager.getInstance(vk1Var.o0).sendRequest(new TL_account.getPassword(), new ik1((Object) vk1Var, (Object) twoStepVerificationActivity, z5, (byte) 0), 8);
                        return;
                    }
                    twoStepVerificationActivity.u0();
                    twoStepVerificationActivity.finishFragment();
                    m41.e0(tL_error);
                    return;
                }
                twoStepVerificationActivity.u0();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                alertDialog$Builder.a.S = ki6.M0(2131751256, null);
                LinearLayout linearLayout = new LinearLayout(activity);
                linearLayout.setPadding(bm.M(24.0f), bm.M(2.0f), bm.M(24.0f), 0);
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                TextView textView = new TextView(activity);
                int i3 = gyb.d5;
                izb.X(textView, i3, null);
                textView.setTextSize(1, 16.0f);
                textView.setGravity((ki6.a0 ? 5 : 3) | 48);
                textView.setText(bm.V2(ki6.M0(2131742321, null)));
                linearLayout.addView(textView, l3f.o(-1, -2));
                LinearLayout linearLayout2 = new LinearLayout(activity);
                linearLayout2.setOrientation(0);
                linearLayout.addView(linearLayout2, l3f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                ImageView imageView = new ImageView(activity);
                imageView.setImageResource(R.drawable.list_circle);
                imageView.setPadding(ki6.a0 ? bm.M(11.0f) : 0, bm.M(9.0f), ki6.a0 ? 0 : bm.M(11.0f), 0);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                izb.s(imageView, i3, null, mode);
                TextView textView2 = new TextView(activity);
                izb.X(textView2, i3, null);
                textView2.setTextSize(1, 16.0f);
                textView2.setGravity((ki6.a0 ? 5 : 3) | 48);
                textView2.setText(bm.V2(ki6.M0(2131751259, null)));
                if (ki6.a0) {
                    linearLayout2.addView(textView2, l3f.o(-1, -2));
                    linearLayout2.addView(imageView, l3f.r(-2, -2, 5));
                } else {
                    linearLayout2.addView(imageView, l3f.o(-2, -2));
                    linearLayout2.addView(textView2, l3f.o(-1, -2));
                }
                LinearLayout k = zu2.k(activity, 0);
                linearLayout.addView(k, l3f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                ImageView imageView2 = new ImageView(activity);
                imageView2.setImageResource(R.drawable.list_circle);
                imageView2.setPadding(ki6.a0 ? bm.M(11.0f) : 0, bm.M(9.0f), ki6.a0 ? 0 : bm.M(11.0f), 0);
                izb.s(imageView2, i3, null, mode);
                TextView textView3 = new TextView(activity);
                izb.X(textView3, i3, null);
                textView3.setTextSize(1, 16.0f);
                textView3.setGravity((ki6.a0 ? 5 : 3) | 48);
                textView3.setText(bm.V2(ki6.M0(2131751258, null)));
                if (ki6.a0) {
                    k.addView(textView3, l3f.o(-1, -2));
                    i = 5;
                    k.addView(imageView2, l3f.r(-2, -2, 5));
                } else {
                    i = 5;
                    k.addView(imageView2, l3f.o(-2, -2));
                    k.addView(textView3, l3f.o(-1, -2));
                }
                if ("PASSWORD_MISSING".equals(tL_error.text)) {
                    alertDialog$Builder.j(ki6.M0(2131751250, null), new yj1(vk1Var));
                    alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                } else {
                    TextView textView4 = new TextView(activity);
                    izb.X(textView4, i3, null);
                    textView4.setTextSize(1, 16.0f);
                    ss9.p(textView4, (ki6.a0 ? i : 3) | 48, null, 2131751257);
                    linearLayout.addView(textView4, l3f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                    alertDialog$Builder.g(ki6.M0(2131747473, null), null);
                }
                twoStepVerificationActivity.showDialog(alertDialog$Builder.a);
                return;
            case 3:
                ((gw1) this.f).V8((yd2) this.c, this.b, (String) this.h, (TLRPC.User[]) this.d, (CharacterStyle) this.e);
                return;
            case 4:
                gw1 gw1Var2 = (gw1) this.f;
                de deVar = (de) this.c;
                boolean[] zArr = (boolean[]) this.d;
                boolean z6 = this.b;
                db7 db7Var = (db7) this.e;
                TLRPC.TL_webPage tL_webPage = (TLRPC.TL_webPage) this.h;
                try {
                    deVar.dismiss();
                } catch (Throwable unused) {
                }
                if (zArr[0]) {
                    return;
                }
                if (z6) {
                    gw1Var2.createArticleViewer(false).L(db7Var, tL_webPage, null, null);
                    return;
                }
                try {
                    bm.u2(db7Var, gw1Var2.getParentActivity(), gw1Var2.Ga, false);
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
                    gw1Var2.E4(db7Var);
                    return;
                }
            case 5:
                rb2 rb2Var = (rb2) this.c;
                TLRPC.TL_channels_toggleUsername tL_channels_toggleUsername = (TLRPC.TL_channels_toggleUsername) this.e;
                TLObject tLObject3 = (TLObject) this.d;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.f;
                boolean z7 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                tb2 tb2Var = rb2Var.a;
                ub2 ub2Var = tb2Var.j3;
                ub2Var.Q.remove(tL_channels_toggleUsername.username);
                if (tLObject3 instanceof TLRPC.TL_boolTrue) {
                    tb2Var.G1(tL_username, !z7, false);
                } else if (tL_error2 == null || !"USERNAMES_ACTIVE_TOO_MUCH".equals(tL_error2.text)) {
                    tb2Var.G1(tL_username, z7, true);
                    ub2Var.c0();
                } else {
                    bm.f3(new sg7(rb2Var, tL_username, z7, b2));
                }
                ub2Var.getMessagesController().J5(tL_username.username, ub2Var.Y, tL_username.active);
                return;
            case 6:
                by2 by2Var = (by2) this.c;
                boolean z8 = this.b;
                ArrayList arrayList = (ArrayList) this.d;
                HashMap hashMap = (HashMap) this.e;
                HashMap hashMap2 = (HashMap) this.f;
                ArrayList arrayList2 = (ArrayList) this.h;
                if (z8) {
                    int size = arrayList.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        TLRPC.User X1 = by2Var.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i4)).user_id));
                        if (X1 != null && !TextUtils.isEmpty(X1.phone)) {
                            String str5 = X1.phone;
                            yx2 yx2Var = (yx2) hashMap.get(str5.substring(Math.max(0, str5.length() - 7)));
                            if (yx2Var == null) {
                                String a = yx2.a(X1.first_name, X1.last_name);
                                ArrayList arrayList3 = (ArrayList) hashMap2.get(a);
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                    hashMap2.put(a, arrayList3);
                                    arrayList2.add(a);
                                }
                                arrayList3.add(X1);
                            } else if (yx2Var.m == null) {
                                yx2Var.m = X1;
                            }
                        }
                    }
                }
                Collator u = by2.u();
                Iterator it = hashMap2.values().iterator();
                while (it.hasNext()) {
                    Collections.sort((ArrayList) it.next(), new to0(u, b4));
                }
                Collections.sort(arrayList2, new to0(u, b3));
                bm.f3(new px2(by2Var, arrayList2, hashMap, hashMap2));
                return;
            case 7:
                c43 c43Var = (c43) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                o61 o61Var = (o61) this.e;
                boolean z9 = this.b;
                HashSet hashSet = (HashSet) this.f;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.h;
                if (!(tLObject4 instanceof TLRPC.Updates)) {
                    if (!(tLObject4 instanceof TL_phone.groupCall)) {
                        if (tL_error3 != null) {
                            ft8.v(c43Var.E, c43Var.H0, tL_error3, false);
                            return;
                        }
                        return;
                    }
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject4;
                    oj7.s1(c43Var.a).k4(groupcall.users, false);
                    oj7.s1(c43Var.a).d4(groupcall.chats, false);
                    if (LaunchActivity.I1 == null) {
                        c43Var.T1 = false;
                        o61Var.setLoading(false);
                        return;
                    }
                    TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                    TLRPC.GroupCall groupCall = groupcall.call;
                    tL_inputGroupCall.id = groupCall.id;
                    tL_inputGroupCall.access_hash = groupCall.access_hash;
                    c43Var.dismiss();
                    lvc.g(LaunchActivity.I1, c43Var.a, tL_inputGroupCall, z9, groupcall.call, hashSet);
                    return;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject4;
                oj7.s1(c43Var.a).k4(updates.users, false);
                oj7.s1(c43Var.a).d4(updates.chats, false);
                ArrayList y0 = oj7.y0(updates, TL_update.TL_updateGroupCall.class);
                int size2 = y0.size();
                int i5 = 0;
                TLRPC.GroupCall groupCall2 = null;
                while (i5 < size2) {
                    Object obj = y0.get(i5);
                    i5++;
                    groupCall2 = ((TL_update.TL_updateGroupCall) obj).call;
                }
                Utilities.d.b(new ty2((Object) c43Var, (Object) updates, (byte) 8));
                if (groupCall2 == null || LaunchActivity.I1 == null) {
                    c43Var.T1 = false;
                    o61Var.setLoading(false);
                    return;
                }
                TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
                tL_inputGroupCall2.id = groupCall2.id;
                tL_inputGroupCall2.access_hash = groupCall2.access_hash;
                c43Var.dismiss();
                lvc.g(LaunchActivity.I1, c43Var.a, tL_inputGroupCall2, z9, groupCall2, hashSet);
                return;
            case 8:
                ((p54) this.c).J((xs4) this.e, (TLObject) this.d, (TLRPC.StickerSet) this.f, (TLRPC.Document) this.h, this.b, true);
                return;
            case 9:
                hf4 hf4Var = (hf4) this.c;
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
                    if (hf4Var.a1) {
                        try {
                            GZIPInputStream gZIPInputStream = new GZIPInputStream(new FileInputStream(file5));
                            xf4.p(gZIPInputStream, hf4Var.K0);
                            gZIPInputStream.close();
                            file5.delete();
                            file = hf4Var.K0;
                            z = false;
                            try {
                                hf4Var.a1 = false;
                            } catch (ZipException unused2) {
                                file5 = file;
                                hf4Var.a1 = z;
                                if (hf4Var.a1) {
                                }
                            } catch (Throwable th) {
                                th = th;
                                Typeface typeface = bm.a;
                                cg4.g(th, !((th instanceof FileNotFoundException) || (th instanceof EOFException)));
                                if (o21.a) {
                                    cg4.d("unable to ungzip temp = " + file5 + " to final = " + hf4Var.L0);
                                }
                                file5 = file;
                                if (hf4Var.a1) {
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
                    if (hf4Var.a1) {
                        Utilities.d.b(new xe4(hf4Var, b5));
                        return;
                    }
                    if (hf4Var.p0 instanceof TLRPC.TL_theme) {
                        try {
                            E = bm.E(file5, hf4Var.L0);
                        } catch (Exception e2) {
                            cg4.g(e2, true);
                            z2 = false;
                            if (!z2) {
                            }
                            if (z2) {
                            }
                            Utilities.d.b(new cf4(hf4Var, z10, z3 ? (byte) 1 : (byte) 0));
                            return;
                        }
                    } else {
                        try {
                            if (hf4Var.c1 != null) {
                                synchronized (hf4.m1) {
                                    try {
                                        hf4Var.L0 = new File(hf4Var.T0, hf4Var.s);
                                        int i6 = 1;
                                        while (hf4Var.L0.exists()) {
                                            int lastIndexOf = hf4Var.s.lastIndexOf(46);
                                            hf4Var.L0 = new File(hf4Var.T0, lastIndexOf > 0 ? hf4Var.s.substring(0, lastIndexOf) + " (" + i6 + ")" + hf4Var.s.substring(lastIndexOf) : hf4Var.s + " (" + i6 + ")");
                                            i6++;
                                        }
                                    } finally {
                                    }
                                }
                            }
                            E = file5.renameTo(hf4Var.L0);
                        } catch (Exception e3) {
                            cg4.g(e3, true);
                            z2 = false;
                            if (!z2) {
                                try {
                                    z2 = bm.E(file5, hf4Var.L0);
                                    if (z2) {
                                    }
                                } catch (Throwable th3) {
                                    cg4.g(th3, true);
                                }
                            }
                            if (z2) {
                            }
                            Utilities.d.b(new cf4(hf4Var, z10, z3 ? (byte) 1 : (byte) 0));
                            return;
                        }
                    }
                    z2 = E;
                    if (!z2 && hf4Var.m0 == 3) {
                        z2 = bm.E(file5, hf4Var.L0);
                        if (z2) {
                            hf4Var.L0.delete();
                        }
                    }
                    if (z2) {
                        hf4Var.O0 = true;
                        if (hf4Var.c1 != null && hf4Var.L0.exists()) {
                            vf4 vf4Var = hf4Var.g0;
                            uy uyVar = hf4Var.c1;
                            File file6 = hf4Var.L0;
                            jg4 jg4Var = vf4Var.e.d;
                            long j = uyVar.b;
                            int i7 = uyVar.c;
                            byte b7 = uyVar.d;
                            String file7 = file6 != null ? file6.toString() : null;
                            jg4Var.getClass();
                            jg4Var.i(new gg4(jg4Var, j, i7, b7, file7, 0));
                        }
                    } else {
                        if (o21.a) {
                            cg4.d("unable to rename temp = " + file5 + " to final = " + hf4Var.L0 + " retry = " + hf4Var.m0);
                        }
                        int i8 = hf4Var.m0 + 1;
                        hf4Var.m0 = i8;
                        if (i8 < 3) {
                            hf4Var.Y = (byte) 1;
                            Utilities.d.c(new cf4(hf4Var, z10, (byte) 0), 200L);
                            return;
                        } else {
                            hf4Var.L0 = file5;
                            hf4Var.O0 = false;
                        }
                    }
                }
                Utilities.d.b(new cf4(hf4Var, z10, z3 ? (byte) 1 : (byte) 0));
                return;
            case 10:
                m67 m67Var = (m67) this.c;
                Pair pair = (Pair) this.d;
                m67Var.b.i.w(((Integer) pair.first).intValue(), (c67) pair.second, (eh6) this.e, (rz6) this.f, (IOException) this.h, this.b);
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
                cyb cybVar = (cyb) this.f;
                if (!TextUtils.equals(str6, str7) && (!z11 || !hashSet2.contains(str6))) {
                    z3 = false;
                }
                c8Var.setRightIcon(z3 ? R.drawable.news_menu_check : 0);
                if (z3 && c8Var.getRightIcon() != null) {
                    c8Var.getRightIcon().setColorFilter(new PorterDuffColorFilter(gyb.u0(gyb.A6, cybVar), PorterDuff.Mode.SRC_IN));
                }
                c8Var.setPadding(bm.M(16.0f), 0, bm.M(15.0f), 0);
                return;
            case 13:
                eu7 eu7Var = (eu7) this.c;
                id6 id6Var = (id6) this.d;
                boolean z12 = this.b;
                String str8 = (String) this.h;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                if (eu7Var.a.getParentActivity() != null) {
                    v06 L = v06.L(eu7Var.a, id6Var);
                    m3a e4 = eu7Var.e(L);
                    if (z12 && eu7Var.a().n4.w0.f) {
                        str = null;
                        r15 = 0;
                        L.b(R.drawable.ic_gram, ki6.M0(2131742550, null), new zt7(eu7Var, str8, b3), false);
                    } else {
                        str = null;
                        r15 = 0;
                    }
                    L.b(R.drawable.msg_copy, ki6.M0(2131742705, str), new bu7(eu7Var, e4, str8, r15), r15);
                    if (z12) {
                        L.b(R.drawable.msg_search, ki6.M0(2131742420, str), new zt7(eu7Var, str8, b5), r15);
                        L.k();
                        if (userArr[r15] != null) {
                            L.j(eu7Var.a.getCurrentAccount(), userArr[r15].id, new il7(eu7Var, userArr, (byte) 14));
                        } else {
                            L.p(13, -1, ki6.M0(2131742751, null));
                        }
                    }
                    eu7Var.h(e4, L, id6Var, characterStyle, null);
                    return;
                }
                return;
            case 14:
                v4b v4bVar = (v4b) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                ab5 ab5Var = (ab5) this.f;
                TwoStepVerificationActivity twoStepVerificationActivity2 = (TwoStepVerificationActivity) this.h;
                boolean z13 = this.b;
                TLObject tLObject5 = (TLObject) this.d;
                long j2 = v4bVar.O1;
                if (v4bVar.getContext() != null) {
                    if (tL_error4 != null && ab5Var != null && tL_error4.text.startsWith("TMP_PASSWORD")) {
                        ab5Var.a(Boolean.TRUE);
                        return;
                    }
                    if (ab5Var != null) {
                        ab5Var.a(Boolean.FALSE);
                    }
                    if (tL_error4 != null) {
                        v4bVar.M1(tL_error4, twoStepVerificationActivity2, z13);
                        return;
                    }
                    if (twoStepVerificationActivity2 != null) {
                        twoStepVerificationActivity2.u0();
                        twoStepVerificationActivity2.finishFragment();
                    }
                    if (tLObject5 instanceof TL_stars.starGiftWithdrawalUrl) {
                        v11.w(v4bVar.getContext(), ((TL_stars.starGiftWithdrawalUrl) tLObject5).url, false);
                        return;
                    }
                    if (!(tLObject5 instanceof TLRPC.TL_boolTrue)) {
                        if (tLObject5 instanceof TLRPC.TL_boolFalse) {
                            m41.c0("NULL_ERROR");
                            return;
                        }
                        return;
                    }
                    TL_stars.TL_starGiftUnique x1 = v4bVar.x1();
                    c D = c.D(v4bVar.a);
                    if (x1 != null) {
                        str2 = x1.gift_address;
                        str3 = x1.slug;
                    } else {
                        str2 = null;
                        str3 = null;
                    }
                    y75 y75Var = D.C;
                    bm.r(y75Var);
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
                        bm.g3(y75Var, jArr[i9]);
                    }
                    long e5 = ilc.h(v4bVar.a).e();
                    g7b.v(v4bVar.a, false).M(e5);
                    if (j2 != 0 && j2 != e5) {
                        g7b.v(v4bVar.a, false).M(j2);
                    }
                    if (x1 != null && !TextUtils.isEmpty(x1.slug)) {
                        int i10 = v4bVar.a;
                        String str9 = x1.slug;
                        HashMap hashMap3 = y18.a;
                        if (!TextUtils.isEmpty(str9)) {
                            bm.g3(new up1(i10, 0, str9, z3), y18.c[0]);
                        }
                        bm.f3(new mza((Object) new jxa((byte) 2), (Object) x1.getDocument(), (Object) ki6.M0(2131750050, null), (byte) 6));
                    }
                    v4bVar.dismiss();
                    return;
                }
                return;
            default:
                q3d q3dVar = (q3d) this.c;
                int[] iArr = (int[]) this.d;
                int[] iArr2 = (int[]) this.e;
                int[] iArr3 = (int[]) this.f;
                int[] iArr4 = (int[]) this.h;
                boolean z14 = this.b;
                ur3 ur3Var = r5d.a;
                int i11 = 0;
                while (true) {
                    int i12 = uv7.J4;
                    if (i11 >= 288) {
                        int i13 = 0;
                        while (i13 < 288) {
                            for (int i14 = i2; i14 < 288; i14++) {
                                iArr4[i14] = iArr3[(i14 * uv7.K4) + i13];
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
                                iArr3[(i15 * uv7.K4) + i13] = r5d.b[i16];
                                i15++;
                                i12 = uv7.J4;
                                i2 = 0;
                            }
                            i13++;
                            i12 = uv7.J4;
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
                                    int i23 = ((255 - i22) * max2) / uv7.d4;
                                    int i24 = i22 + i23;
                                    int i25 = ((i21 >> 16) & uv7.d4) * i22;
                                    int i26 = i23 * uv7.d4;
                                    b = b6;
                                    i21 = ((((i21 & uv7.d4) * i22) + i26) / i24) | (i24 << 24) | (((i25 + i26) / i24) << 16) | ((((((i21 >> 8) & uv7.d4) * i22) + i26) / i24) << 8);
                                    iArr2[i20] = i21;
                                    i20++;
                                    b6 = b;
                                }
                            }
                            b = b6;
                            iArr2[i20] = i21;
                            i20++;
                            b6 = b;
                        }
                        byte b8 = b6;
                        if (z14) {
                            int i27 = 0;
                            for (int i28 = 0; i28 < 82944; i28 += 7) {
                                if ((iArr2[i28] >>> 24) > 0) {
                                    i27++;
                                }
                            }
                            if (i27 > 592) {
                                Bitmap createBitmap = Bitmap.createBitmap(iArr2, uv7.K4, uv7.K4, Bitmap.Config.ARGB_8888);
                                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 128, 128, true);
                                Bitmap extractAlpha = createScaledBitmap.extractAlpha();
                                bitmap = Bitmap.createBitmap(uv7.F2, uv7.F2, Bitmap.Config.ALPHA_8);
                                Paint paint = new Paint(1);
                                paint.setMaskFilter(new BlurMaskFilter(5.0f, BlurMaskFilter.Blur.NORMAL));
                                new Canvas(bitmap).drawBitmap(extractAlpha, 24.0f, 24.0f, paint);
                                createBitmap.recycle();
                                createScaledBitmap.recycle();
                                extractAlpha.recycle();
                                bm.f3(new f0d(q3dVar, iArr2, bitmap, b8));
                                return;
                            }
                        }
                        bitmap = null;
                        bm.f3(new f0d(q3dVar, iArr2, bitmap, b8));
                        return;
                    }
                    int i29 = i11 * uv7.K4;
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

    public /* synthetic */ aga(gw1 gw1Var, yd2 yd2Var, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        this.a = (byte) 3;
        this.f = gw1Var;
        this.c = yd2Var;
        this.b = z;
        this.h = str;
        this.d = userArr;
        this.e = characterStyle;
    }

    public /* synthetic */ aga(rb2 rb2Var, TLRPC.TL_channels_toggleUsername tL_channels_toggleUsername, TLObject tLObject, TLRPC.TL_username tL_username, boolean z, TLRPC.TL_error tL_error) {
        this.a = (byte) 5;
        this.c = rb2Var;
        this.e = tL_channels_toggleUsername;
        this.d = tLObject;
        this.f = tL_username;
        this.b = z;
        this.h = tL_error;
    }

    public /* synthetic */ aga(by2 by2Var, boolean z, ArrayList arrayList, HashMap hashMap, HashMap hashMap2, ArrayList arrayList2) {
        this.a = (byte) 6;
        this.c = by2Var;
        this.b = z;
        this.d = arrayList;
        this.e = hashMap;
        this.f = hashMap2;
        this.h = arrayList2;
    }

    public /* synthetic */ aga(c43 c43Var, TLObject tLObject, o61 o61Var, boolean z, HashSet hashSet, TLRPC.TL_error tL_error) {
        this.a = (byte) 7;
        this.c = c43Var;
        this.d = tLObject;
        this.e = o61Var;
        this.b = z;
        this.f = hashSet;
        this.h = tL_error;
    }

    public /* synthetic */ aga(gw1 gw1Var, de deVar, boolean[] zArr, boolean z, db7 db7Var, TLRPC.TL_webPage tL_webPage) {
        this.a = (byte) 4;
        this.f = gw1Var;
        this.c = deVar;
        this.d = zArr;
        this.b = z;
        this.e = db7Var;
        this.h = tL_webPage;
    }

    public /* synthetic */ aga(eu7 eu7Var, id6 id6Var, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        this.a = (byte) 13;
        this.c = eu7Var;
        this.d = id6Var;
        this.b = z;
        this.h = str;
        this.e = userArr;
        this.f = characterStyle;
    }

    public /* synthetic */ aga(KeyEvent.Callback callback, TLRPC.TL_error tL_error, Object obj, Object obj2, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.c = callback;
        this.e = tL_error;
        this.f = obj;
        this.h = obj2;
        this.b = z;
        this.d = tLObject;
    }

    public /* synthetic */ aga(Object obj, Object obj2, Object obj3, Object obj4, Serializable serializable, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = serializable;
        this.b = z;
    }

    public /* synthetic */ aga(Object obj, Object obj2, Object obj3, Object obj4, boolean z, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = z;
        this.h = obj5;
    }

    public /* synthetic */ aga(String str, String str2, boolean z, HashSet hashSet, c8 c8Var, cyb cybVar) {
        this.a = (byte) 12;
        this.h = str;
        this.c = str2;
        this.b = z;
        this.d = hashSet;
        this.e = c8Var;
        this.f = cybVar;
    }
}
