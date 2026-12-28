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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class qea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ qea(t54 t54Var, st4 st4Var, TLObject tLObject, TLRPC.StickerSet stickerSet, TLRPC.Document document, boolean z) {
        this.a = (byte) 8;
        this.c = t54Var;
        this.e = st4Var;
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
        xo6 xo6Var;
        xo6 xo6Var2;
        SparseIntArray sparseIntArray;
        xo6 xo6Var3;
        boolean z;
        int i;
        xo6 xo6Var4;
        ArrayList arrayList2;
        int i2;
        xo6 xo6Var5;
        long j;
        xo6 xo6Var6;
        qea qeaVar = this;
        gj7 gj7Var = (gj7) qeaVar.c;
        fbd fbdVar = (fbd) qeaVar.d;
        xo6 xo6Var7 = (xo6) qeaVar.e;
        xo6 xo6Var8 = (xo6) qeaVar.f;
        LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) qeaVar.h;
        ArrayList arrayList3 = gj7Var.y;
        SparseIntArray sparseIntArray2 = gj7Var.X1;
        xo6 xo6Var9 = gj7Var.X;
        xo6 xo6Var10 = gj7Var.Y;
        SparseArray sparseArray = gj7Var.a0;
        i0f i0fVar = gj7Var.o4;
        xo6 xo6Var11 = gj7Var.W;
        Long l = 0L;
        long j2 = 0;
        gj7Var.q4(fbdVar.users, true);
        gj7Var.j4(fbdVar.chats, true);
        int i3 = 0;
        while (i3 < xo6Var7.m()) {
            Long l2 = l;
            long j3 = xo6Var7.j(i3);
            if (y21.a) {
                longSparseIntArray = longSparseIntArray2;
                tg4.b("processDialogsUpdate " + j3);
            } else {
                longSparseIntArray = longSparseIntArray2;
            }
            yxb yxbVar = (yxb) xo6Var7.n(i3);
            yxb yxbVar2 = (yxb) xo6Var11.f(j3);
            ArrayList arrayList4 = arrayList3;
            ArrayList arrayList5 = (ArrayList) xo6Var8.f(yxbVar.id);
            boolean z2 = qeaVar.b;
            if (yxbVar2 == null) {
                if (y21.a) {
                    tg4.b("processDialogsUpdate dialog null");
                }
                xo6Var = xo6Var7;
                sparseIntArray2.put(yxbVar.folder_id, sparseIntArray2.get(yxbVar.folder_id, 0) + 1);
                xo6Var11.k(j3, yxbVar);
                xo6Var9.k(j3, arrayList5);
                if (arrayList5 == null || arrayList5.size() <= 0) {
                    xo6Var2 = xo6Var8;
                    if (z2) {
                        gj7Var.J(yxbVar, null, j2);
                    }
                    if (y21.a) {
                        tg4.b("processDialogsUpdate new message is null");
                    }
                } else {
                    int i4 = 0;
                    while (i4 < arrayList5.size()) {
                        xa7 xa7Var = (xa7) arrayList5.get(i4);
                        if (xa7Var != null) {
                            xo6Var6 = xo6Var8;
                            if (xa7Var.k.peer_id.channel_id == j2) {
                                sparseArray.put(xa7Var.j1(), xa7Var);
                                gj7Var.R = Math.min(gj7Var.R, xa7Var.k.date);
                                long j4 = xa7Var.k.random_id;
                                if (j4 != j2) {
                                    xo6Var10.k(j4, xa7Var);
                                }
                            }
                        } else {
                            xo6Var6 = xo6Var8;
                        }
                        i4++;
                        xo6Var8 = xo6Var6;
                    }
                    xo6Var2 = xo6Var8;
                    if (y21.a) {
                        tg4.b("processDialogsUpdate new message not null");
                    }
                }
                if (i0fVar.w(j3)) {
                    i0fVar.e(j3);
                }
                sparseIntArray = sparseIntArray2;
                xo6Var4 = xo6Var9;
                i = i3;
            } else {
                xo6Var = xo6Var7;
                xo6Var2 = xo6Var8;
                if (y21.a) {
                    tg4.b("processDialogsUpdate dialog not null");
                }
                yxbVar2.unread_count = yxbVar.unread_count;
                int i5 = yxbVar2.unread_mentions_count;
                int i6 = yxbVar.unread_mentions_count;
                sparseIntArray = sparseIntArray2;
                if (i5 != i6) {
                    yxbVar2.unread_mentions_count = i6;
                    xo6 xo6Var12 = xo6Var9;
                    if (gj7Var.s0.contains(Long.valueOf(yxbVar2.id))) {
                        xo6Var3 = xo6Var12;
                        gj7Var.getNotificationCenter().k(yv7.g1, Long.valueOf(yxbVar2.id), l2, Integer.valueOf(yxbVar2.unread_mentions_count));
                    } else {
                        xo6Var3 = xo6Var12;
                    }
                } else {
                    xo6Var3 = xo6Var9;
                }
                int i7 = yxbVar2.unread_reactions_count;
                int i8 = yxbVar.unread_reactions_count;
                if (i7 != i8) {
                    yxbVar2.unread_reactions_count = i8;
                    gj7Var.getNotificationCenter().k(yv7.h5, Long.valueOf(yxbVar2.id), l2, Integer.valueOf(yxbVar2.unread_reactions_count), null);
                }
                int i9 = yxbVar2.unread_poll_votes_count;
                int i10 = yxbVar.unread_poll_votes_count;
                if (i9 != i10) {
                    yxbVar2.unread_poll_votes_count = i10;
                    gj7Var.getNotificationCenter().k(yv7.i5, Long.valueOf(yxbVar2.id), l2, Integer.valueOf(yxbVar2.unread_poll_votes_count), null);
                }
                xo6 xo6Var13 = xo6Var3;
                ArrayList arrayList6 = (ArrayList) xo6Var13.f(j3);
                for (int i11 = 0; arrayList6 != null && i11 < arrayList6.size(); i11++) {
                    if (arrayList6.get(i11) != null && ((xa7) arrayList6.get(i11)).Z) {
                        z = true;
                        break;
                    }
                }
                z = false;
                if (y21.a) {
                    i = i3;
                    StringBuilder sb = new StringBuilder("processDialogsUpdate oldMsgs (count = ");
                    sb.append(arrayList6 == null ? "null" : Integer.valueOf(arrayList6.size()));
                    sb.append(") old top_message = ");
                    sb.append(yxbVar2.top_message);
                    sb.append(" new top_message = ");
                    sb.append(yxbVar.top_message);
                    sb.append("  unread_count =");
                    sb.append(yxbVar2.unread_count);
                    sb.append(" fromCache=");
                    sb.append(z2);
                    tg4.b(sb.toString());
                    tg4.b("processDialogsUpdate oldMsgDeleted " + z);
                } else {
                    i = i3;
                }
                if (arrayList6 == null || yxbVar2.top_message > 0) {
                    if (!z && yxbVar.top_message <= yxbVar2.top_message) {
                        if ((arrayList6 == null) == (arrayList5 == null) && (arrayList6 == null || arrayList5 == null || arrayList6.size() == arrayList5.size())) {
                            xo6Var4 = xo6Var13;
                            if (z2 && arrayList5 == null) {
                                j = 0;
                                gj7Var.J(yxbVar, null, 0L);
                                if (!y21.a) {
                                    tg4.b("processDialogsUpdate new messages are null");
                                }
                                i3 = i + 1;
                                qeaVar = this;
                                j2 = j;
                                l = l2;
                                longSparseIntArray2 = longSparseIntArray;
                                arrayList3 = arrayList4;
                                xo6Var7 = xo6Var;
                                xo6Var8 = xo6Var2;
                                sparseIntArray2 = sparseIntArray;
                                xo6Var9 = xo6Var4;
                            }
                        }
                    }
                    xo6Var11.k(j3, yxbVar);
                    xo6Var13.k(j3, arrayList5);
                    int i12 = 0;
                    while (arrayList6 != null && i12 < arrayList6.size()) {
                        xa7 xa7Var2 = (xa7) arrayList6.get(i12);
                        if (xa7Var2 != null) {
                            i2 = i12;
                            xo6Var5 = xo6Var13;
                            if (xa7Var2.k.peer_id.channel_id == 0) {
                                sparseArray.remove(xa7Var2.j1());
                                long j5 = xa7Var2.k.random_id;
                                if (j5 != 0) {
                                    xo6Var10.l(j5);
                                }
                            }
                        } else {
                            i2 = i12;
                            xo6Var5 = xo6Var13;
                        }
                        i12 = i2 + 1;
                        xo6Var13 = xo6Var5;
                    }
                    xo6Var4 = xo6Var13;
                    if (arrayList5 != null) {
                        int i13 = 0;
                        while (i13 < arrayList5.size()) {
                            xa7 xa7Var3 = (xa7) arrayList5.get(i13);
                            int i14 = 0;
                            while (arrayList6 != null && i14 < arrayList6.size()) {
                                xa7 xa7Var4 = (xa7) arrayList6.get(i14);
                                if (xa7Var4 != null) {
                                    arrayList2 = arrayList6;
                                    if (xa7Var4.j1() == xa7Var3.j1()) {
                                        xa7Var3.Z = xa7Var4.Z;
                                        break;
                                    }
                                } else {
                                    arrayList2 = arrayList6;
                                }
                                i14++;
                                arrayList6 = arrayList2;
                            }
                            arrayList2 = arrayList6;
                            if (xa7Var3 != null && xa7Var3.k.peer_id.channel_id == 0) {
                                sparseArray.put(xa7Var3.j1(), xa7Var3);
                                gj7Var.R = Math.min(gj7Var.R, xa7Var3.k.date);
                                long j6 = xa7Var3.k.random_id;
                                if (j6 != 0) {
                                    xo6Var10.k(j6, xa7Var3);
                                }
                            }
                            i13++;
                            arrayList6 = arrayList2;
                        }
                    }
                    if (i0fVar.w(j3)) {
                        i0fVar.e(j3);
                    }
                    if (z2) {
                        j = 0;
                        gj7Var.J(yxbVar, null, 0L);
                        if (!y21.a) {
                        }
                        i3 = i + 1;
                        qeaVar = this;
                        j2 = j;
                        l = l2;
                        longSparseIntArray2 = longSparseIntArray;
                        arrayList3 = arrayList4;
                        xo6Var7 = xo6Var;
                        xo6Var8 = xo6Var2;
                        sparseIntArray2 = sparseIntArray;
                        xo6Var9 = xo6Var4;
                    }
                } else {
                    if (z || gj7.J3(arrayList5) > gj7.J3(arrayList6)) {
                        xo6Var11.k(j3, yxbVar);
                        xo6Var13.k(j3, arrayList5);
                        for (int i15 = 0; i15 < arrayList6.size(); i15++) {
                            xa7 xa7Var5 = (xa7) arrayList6.get(i15);
                            if (xa7Var5 != null && xa7Var5.k.peer_id.channel_id == 0) {
                                sparseArray.remove(xa7Var5.j1());
                            }
                        }
                        if (arrayList5 != null) {
                            for (int i16 = 0; i16 < arrayList5.size(); i16++) {
                                xa7 xa7Var6 = (xa7) arrayList5.get(i16);
                                int i17 = 0;
                                while (true) {
                                    if (i17 >= arrayList6.size()) {
                                        break;
                                    }
                                    xa7 xa7Var7 = (xa7) arrayList6.get(i17);
                                    if (xa7Var7 != null && xa7Var7.j1() == xa7Var6.j1()) {
                                        xa7Var6.Z = xa7Var7.Z;
                                        break;
                                    }
                                    i17++;
                                }
                                if (xa7Var6 != null && xa7Var6.k.peer_id.channel_id == 0) {
                                    sparseArray.put(xa7Var6.j1(), xa7Var6);
                                    gj7Var.R = Math.min(gj7Var.R, xa7Var6.k.date);
                                    long j7 = xa7Var6.k.random_id;
                                    if (j7 != 0) {
                                        xo6Var10.k(j7, xa7Var6);
                                    }
                                }
                            }
                        }
                        for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                            long j8 = ((xa7) arrayList6.get(i18)).k.random_id;
                            if (j8 != 0) {
                                xo6Var10.l(j8);
                            }
                        }
                        if (i0fVar.w(j3)) {
                            i0fVar.e(j3);
                        }
                    }
                    xo6Var4 = xo6Var13;
                }
            }
            j = 0;
            i3 = i + 1;
            qeaVar = this;
            j2 = j;
            l = l2;
            longSparseIntArray2 = longSparseIntArray;
            arrayList3 = arrayList4;
            xo6Var7 = xo6Var;
            xo6Var8 = xo6Var2;
            sparseIntArray2 = sparseIntArray;
            xo6Var9 = xo6Var4;
        }
        LongSparseIntArray longSparseIntArray3 = longSparseIntArray2;
        ArrayList arrayList7 = arrayList3;
        arrayList7.clear();
        int m = xo6Var11.m();
        int i19 = 0;
        while (i19 < m) {
            yxb yxbVar3 = (yxb) xo6Var11.n(i19);
            if (gj7Var.z0.h(yxbVar3.id) >= 0) {
                arrayList = arrayList7;
            } else {
                arrayList = arrayList7;
                arrayList.add(yxbVar3);
            }
            i19++;
            arrayList7 = arrayList;
        }
        gj7Var.o5(null);
        gj7Var.getNotificationCenter().k(yv7.r, new Object[0]);
        gj7Var.getNotificationsController().J(longSparseIntArray3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x04c1  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x04cd A[Catch: all -> 0x04d3, TRY_LEAVE, TryCatch #4 {all -> 0x04d3, blocks: (B:189:0x04c5, B:191:0x04cd), top: B:188:0x04c5 }] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x051f  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0560  */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v22, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r12v23 */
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
        ?? r12;
        String str2;
        String str3;
        Bitmap bitmap;
        char c;
        byte b = 5;
        char c2 = '\b';
        byte b2 = 1;
        int i2 = 0;
        switch (this.a) {
            case 0:
                vfa vfaVar = (vfa) this.c;
                TLObject tLObject = (TLObject) this.d;
                h2e h2eVar = (h2e) this.e;
                yv1 yv1Var = (yv1) this.f;
                String str4 = (String) this.h;
                boolean z3 = this.b;
                if (tLObject == null) {
                    qk.n0(yv1Var, str4, false, z3);
                    return;
                }
                if (tLObject instanceof pzc) {
                    hz7.b(false, vfaVar.currentAccount, h2eVar, (pzc) tLObject, null, null, null, false, null);
                    return;
                } else if (tLObject instanceof nzc) {
                    hz7.b(false, vfaVar.currentAccount, h2eVar, (nzc) tLObject, null, null, null, false, null);
                    return;
                } else {
                    if (tLObject instanceof ozc) {
                        qk.n0(yv1Var, str4, false, z3);
                        return;
                    }
                    return;
                }
            case 1:
                ((CameraController) this.c).lambda$recordVideo$13(this.d, (CameraController.ICameraView) this.e, (File) this.f, this.b, (Runnable) this.h);
                return;
            case 2:
                yk1 yk1Var = (yk1) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                Activity activity = (Activity) this.h;
                boolean z4 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error == null) {
                    twoStepVerificationActivity.B0();
                    twoStepVerificationActivity.finishFragment();
                    if (tLObject2 instanceof fgd) {
                        e21.u(yk1Var.getContext(), ((fgd) tLObject2).url);
                        if (z4) {
                            yk1Var.I(true);
                        }
                    }
                    yk1Var.K();
                    return;
                }
                if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                    if ("SRP_ID_INVALID".equals(tL_error.text)) {
                        ConnectionsManager.getInstance(yk1Var.r0).sendRequest(new wkd(), new lk1((Object) yk1Var, (Object) twoStepVerificationActivity, z4, (byte) 0), 8);
                        return;
                    }
                    twoStepVerificationActivity.B0();
                    twoStepVerificationActivity.finishFragment();
                    u41.e0(tL_error);
                    return;
                }
                twoStepVerificationActivity.B0();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                alertDialog$Builder.a.V = ki6.M0(2131751220, null);
                LinearLayout linearLayout = new LinearLayout(activity);
                linearLayout.setPadding(nm.M(24.0f), nm.M(2.0f), nm.M(24.0f), 0);
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                TextView textView = new TextView(activity);
                int i3 = aje.d5;
                cke.X(textView, i3, null);
                textView.setTextSize(1, 16.0f);
                textView.setGravity((ki6.a0 ? 5 : 3) | 48);
                textView.setText(nm.X2(ki6.M0(2131742210, null)));
                linearLayout.addView(textView, nqh.o(-1, -2));
                LinearLayout linearLayout2 = new LinearLayout(activity);
                linearLayout2.setOrientation(0);
                linearLayout.addView(linearLayout2, nqh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                ImageView imageView = new ImageView(activity);
                imageView.setImageResource(R.drawable.list_circle);
                imageView.setPadding(ki6.a0 ? nm.M(11.0f) : 0, nm.M(9.0f), ki6.a0 ? 0 : nm.M(11.0f), 0);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                cke.s(imageView, i3, null, mode);
                TextView textView2 = new TextView(activity);
                cke.X(textView2, i3, null);
                textView2.setTextSize(1, 16.0f);
                textView2.setGravity((ki6.a0 ? 5 : 3) | 48);
                textView2.setText(nm.X2(ki6.M0(2131751223, null)));
                if (ki6.a0) {
                    linearLayout2.addView(textView2, nqh.o(-1, -2));
                    linearLayout2.addView(imageView, nqh.r(-2, -2, 5));
                } else {
                    linearLayout2.addView(imageView, nqh.o(-2, -2));
                    linearLayout2.addView(textView2, nqh.o(-1, -2));
                }
                LinearLayout m = rh4.m(activity, 0);
                linearLayout.addView(m, nqh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                ImageView imageView2 = new ImageView(activity);
                imageView2.setImageResource(R.drawable.list_circle);
                imageView2.setPadding(ki6.a0 ? nm.M(11.0f) : 0, nm.M(9.0f), ki6.a0 ? 0 : nm.M(11.0f), 0);
                cke.s(imageView2, i3, null, mode);
                TextView textView3 = new TextView(activity);
                cke.X(textView3, i3, null);
                textView3.setTextSize(1, 16.0f);
                textView3.setGravity((ki6.a0 ? 5 : 3) | 48);
                textView3.setText(nm.X2(ki6.M0(2131751222, null)));
                if (ki6.a0) {
                    m.addView(textView3, nqh.o(-1, -2));
                    i = 5;
                    m.addView(imageView2, nqh.r(-2, -2, 5));
                } else {
                    i = 5;
                    m.addView(imageView2, nqh.o(-2, -2));
                    m.addView(textView3, nqh.o(-1, -2));
                }
                if ("PASSWORD_MISSING".equals(tL_error.text)) {
                    alertDialog$Builder.j(ki6.M0(2131751214, null), new ck1(yk1Var));
                    alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                } else {
                    TextView textView4 = new TextView(activity);
                    cke.X(textView4, i3, null);
                    textView4.setTextSize(1, 16.0f);
                    g59.p(textView4, (ki6.a0 ? i : 3) | 48, null, 2131751221);
                    linearLayout.addView(textView4, nqh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                    alertDialog$Builder.g(ki6.M0(2131747396, null), null);
                }
                twoStepVerificationActivity.showDialog(alertDialog$Builder.a);
                return;
            case 3:
                ((yv1) this.f).j9((od2) this.c, this.b, (String) this.h, (qzc[]) this.d, (CharacterStyle) this.e);
                return;
            case 4:
                yv1 yv1Var2 = (yv1) this.f;
                ze zeVar = (ze) this.c;
                boolean[] zArr = (boolean[]) this.d;
                boolean z5 = this.b;
                xa7 xa7Var = (xa7) this.e;
                k2d k2dVar = (k2d) this.h;
                try {
                    zeVar.dismiss();
                } catch (Throwable unused) {
                }
                if (zArr[0]) {
                    return;
                }
                if (z5) {
                    yv1Var2.createArticleViewer(false).L(xa7Var, k2dVar, null, null);
                    return;
                }
                try {
                    nm.v2(xa7Var, yv1Var2.getParentActivity(), yv1Var2.Na, false);
                    return;
                } catch (Exception e) {
                    tg4.g(e, true);
                    yv1Var2.L4(xa7Var);
                    return;
                }
            case 5:
                lb2 lb2Var = (lb2) this.c;
                zrd zrdVar = (zrd) this.e;
                TLObject tLObject3 = (TLObject) this.d;
                g1d g1dVar = (g1d) this.f;
                boolean z6 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                mb2 mb2Var = lb2Var.a;
                nb2 nb2Var = mb2Var.l3;
                nb2Var.T.remove(zrdVar.username);
                if (emb.d(hqb.b, tLObject3)) {
                    mb2Var.I1(g1dVar, !z6, false);
                } else if (tL_error2 == null || !"USERNAMES_ACTIVE_TOO_MUCH".equals(tL_error2.text)) {
                    mb2Var.I1(g1dVar, z6, true);
                    nb2Var.j0();
                } else {
                    nm.h3(new eg7((Object) lb2Var, (Object) g1dVar, z6, (byte) 14));
                }
                nb2Var.getMessagesController().P5(g1dVar.username, nb2Var.b0, g1dVar.active);
                return;
            case 6:
                hx2 hx2Var = (hx2) this.c;
                boolean z7 = this.b;
                ArrayList arrayList = (ArrayList) this.d;
                HashMap hashMap = (HashMap) this.e;
                HashMap hashMap2 = (HashMap) this.f;
                ArrayList arrayList2 = (ArrayList) this.h;
                if (z7) {
                    int size = arrayList.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        qzc b22 = hx2Var.getMessagesController().b2(Long.valueOf(((rxb) arrayList.get(i4)).user_id));
                        if (b22 != null && !TextUtils.isEmpty(b22.phone)) {
                            String str5 = b22.phone;
                            ex2 ex2Var = (ex2) hashMap.get(str5.substring(Math.max(0, str5.length() - 7)));
                            if (ex2Var == null) {
                                String a = ex2.a(b22.first_name, b22.last_name);
                                ArrayList arrayList3 = (ArrayList) hashMap2.get(a);
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                    hashMap2.put(a, arrayList3);
                                    arrayList2.add(a);
                                }
                                arrayList3.add(b22);
                            } else if (ex2Var.m == null) {
                                ex2Var.m = b22;
                            }
                        }
                    }
                }
                Collator u = hx2.u();
                Iterator it = hashMap2.values().iterator();
                while (it.hasNext()) {
                    Collections.sort((ArrayList) it.next(), new jp0(u, (byte) 3));
                }
                Collections.sort(arrayList2, new jp0(u, (byte) 4));
                nm.h3(new uw2(hx2Var, arrayList2, hashMap, hashMap2));
                return;
            case 7:
                e33 e33Var = (e33) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                v61 v61Var = (v61) this.e;
                boolean z8 = this.b;
                HashSet hashSet = (HashSet) this.f;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.h;
                if (!(tLObject4 instanceof ezc)) {
                    if (!(tLObject4 instanceof ogd)) {
                        if (tL_error3 != null) {
                            vs8.v(e33Var.H, e33Var.K0, tL_error3, false);
                            return;
                        }
                        return;
                    }
                    ogd ogdVar = (ogd) tLObject4;
                    gj7.w1(e33Var.a).q4(ogdVar.users, false);
                    gj7.w1(e33Var.a).j4(ogdVar.chats, false);
                    if (LaunchActivity.N1 == null) {
                        e33Var.W1 = false;
                        v61Var.setLoading(false);
                        return;
                    }
                    i4c i4cVar = new i4c();
                    a1c a1cVar = ogdVar.call;
                    i4cVar.id = a1cVar.id;
                    i4cVar.access_hash = a1cVar.access_hash;
                    e33Var.dismiss();
                    yhf.g(LaunchActivity.N1, e33Var.a, i4cVar, z8, ogdVar.call, hashSet);
                    return;
                }
                ezc ezcVar = (ezc) tLObject4;
                gj7.w1(e33Var.a).q4(ezcVar.users, false);
                gj7.w1(e33Var.a).j4(ezcVar.chats, false);
                ArrayList z0 = gj7.z0(ezcVar, hvc.class);
                int size2 = z0.size();
                int i5 = 0;
                a1c a1cVar2 = null;
                while (i5 < size2) {
                    Object obj = z0.get(i5);
                    i5++;
                    a1cVar2 = ((hvc) obj).call;
                }
                Utilities.d.b(new yw2((Object) e33Var, (Object) ezcVar, (byte) 10));
                if (a1cVar2 == null || LaunchActivity.N1 == null) {
                    e33Var.W1 = false;
                    v61Var.setLoading(false);
                    return;
                }
                i4c i4cVar2 = new i4c();
                i4cVar2.id = a1cVar2.id;
                i4cVar2.access_hash = a1cVar2.access_hash;
                e33Var.dismiss();
                yhf.g(LaunchActivity.N1, e33Var.a, i4cVar2, z8, a1cVar2, hashSet);
                return;
            case 8:
                ((t54) this.c).I((st4) this.e, (TLObject) this.d, (TLRPC.StickerSet) this.f, (TLRPC.Document) this.h, this.b, true);
                return;
            case 9:
                zf4 zf4Var = (zf4) this.c;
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
                    if (zf4Var.X0) {
                        try {
                            GZIPInputStream gZIPInputStream = new GZIPInputStream(new FileInputStream(file5));
                            og4.q(gZIPInputStream, zf4Var.H0);
                            gZIPInputStream.close();
                            file5.delete();
                            file = zf4Var.H0;
                            z = false;
                            try {
                                zf4Var.X0 = false;
                            } catch (ZipException unused2) {
                                file5 = file;
                                zf4Var.X0 = z;
                                if (zf4Var.X0) {
                                }
                            } catch (Throwable th) {
                                th = th;
                                Typeface typeface = nm.a;
                                tg4.g(th, !((th instanceof FileNotFoundException) || (th instanceof EOFException)));
                                if (y21.a) {
                                    tg4.d("unable to ungzip temp = " + file5 + " to final = " + zf4Var.I0);
                                }
                                file5 = file;
                                if (zf4Var.X0) {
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
                    if (zf4Var.X0) {
                        Utilities.d.b(new pf4(zf4Var, b));
                        return;
                    }
                    if (zf4Var.o0 instanceof TLRPC.TL_theme) {
                        try {
                            renameTo = nm.E(file5, zf4Var.I0);
                        } catch (Exception e2) {
                            tg4.g(e2, true);
                            z2 = false;
                            if (!z2) {
                                try {
                                    z2 = nm.E(file5, zf4Var.I0);
                                    if (z2) {
                                    }
                                } catch (Throwable th3) {
                                    tg4.g(th3, true);
                                }
                            }
                            if (z2) {
                            }
                            Utilities.d.b(new uf4(zf4Var, z9, b2));
                            return;
                        }
                    } else {
                        try {
                            if (zf4Var.Z0 != null) {
                                synchronized (zf4.j1) {
                                    try {
                                        zf4Var.I0 = new File(zf4Var.Q0, zf4Var.s);
                                        int i6 = 1;
                                        while (zf4Var.I0.exists()) {
                                            int lastIndexOf = zf4Var.s.lastIndexOf(46);
                                            zf4Var.I0 = new File(zf4Var.Q0, lastIndexOf > 0 ? zf4Var.s.substring(0, lastIndexOf) + " (" + i6 + ")" + zf4Var.s.substring(lastIndexOf) : zf4Var.s + " (" + i6 + ")");
                                            i6++;
                                        }
                                    } finally {
                                    }
                                }
                            }
                            renameTo = file5.renameTo(zf4Var.I0);
                        } catch (Exception e3) {
                            tg4.g(e3, true);
                            z2 = false;
                            if (!z2) {
                            }
                            if (z2) {
                            }
                            Utilities.d.b(new uf4(zf4Var, z9, b2));
                            return;
                        }
                    }
                    z2 = renameTo;
                    if (!z2 && zf4Var.l0 == 3) {
                        z2 = nm.E(file5, zf4Var.I0);
                        if (z2) {
                            zf4Var.I0.delete();
                        }
                    }
                    if (z2) {
                        zf4Var.L0 = true;
                        if (zf4Var.Z0 != null && zf4Var.I0.exists()) {
                            mg4 mg4Var = zf4Var.f0;
                            iz izVar = zf4Var.Z0;
                            File file6 = zf4Var.I0;
                            bh4 bh4Var = mg4Var.e.d;
                            long j = izVar.b;
                            int i7 = izVar.c;
                            byte b3 = izVar.d;
                            String file7 = file6 != null ? file6.toString() : null;
                            bh4Var.getClass();
                            bh4Var.i(new yg4(bh4Var, j, i7, b3, file7, 0));
                        }
                    } else {
                        if (y21.a) {
                            tg4.d("unable to rename temp = " + file5 + " to final = " + zf4Var.I0 + " retry = " + zf4Var.l0);
                        }
                        int i8 = zf4Var.l0 + 1;
                        zf4Var.l0 = i8;
                        if (i8 < 3) {
                            zf4Var.X = (byte) 1;
                            Utilities.d.c(new uf4(zf4Var, z9, (byte) 0), 200L);
                            return;
                        } else {
                            zf4Var.I0 = file5;
                            zf4Var.L0 = false;
                        }
                    }
                }
                Utilities.d.b(new uf4(zf4Var, z9, b2));
                return;
            case 10:
                k67 k67Var = (k67) this.c;
                Pair pair = (Pair) this.d;
                k67Var.b.i.w(((Integer) pair.first).intValue(), (a67) pair.second, (eh6) this.e, (rz6) this.f, (IOException) this.h, this.b);
                return;
            case 11:
                a();
                return;
            case 12:
                String str6 = (String) this.h;
                String str7 = (String) this.c;
                boolean z10 = this.b;
                HashSet hashSet2 = (HashSet) this.d;
                a8 a8Var = (a8) this.e;
                wie wieVar = (wie) this.f;
                if (!TextUtils.equals(str6, str7) && (!z10 || !hashSet2.contains(str6))) {
                    b2 = 0;
                }
                a8Var.setRightIcon(b2 != 0 ? R.drawable.news_menu_check : 0);
                if (b2 != 0 && a8Var.getRightIcon() != null) {
                    a8Var.getRightIcon().setColorFilter(new PorterDuffColorFilter(aje.u0(aje.A6, wieVar), PorterDuff.Mode.SRC_IN));
                }
                a8Var.setPadding(nm.M(16.0f), 0, nm.M(15.0f), 0);
                return;
            case 13:
                gu7 gu7Var = (gu7) this.c;
                kd6 kd6Var = (kd6) this.d;
                boolean z11 = this.b;
                String str8 = (String) this.h;
                qzc[] qzcVarArr = (qzc[]) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                if (gu7Var.a.getParentActivity() != null) {
                    g16 L = g16.L(gu7Var.a, kd6Var);
                    q2a e4 = gu7Var.e(L);
                    if (z11 && gu7Var.a().r4.C0.f) {
                        str = null;
                        r12 = 0;
                        L.b(R.drawable.ic_gram, ki6.M0(2131742439, null), new bu7(gu7Var, str8, 0 == true ? 1 : 0), false);
                    } else {
                        str = null;
                        r12 = 0;
                    }
                    L.b(R.drawable.msg_copy, ki6.M0(2131742595, str), new du7(gu7Var, e4, str8, r12), r12);
                    if (z11) {
                        L.b(R.drawable.msg_search, ki6.M0(2131742309, str), new bu7(gu7Var, str8, (byte) 6), r12);
                        L.k();
                        if (qzcVarArr[r12] != null) {
                            L.j(gu7Var.a.getCurrentAccount(), qzcVarArr[r12].id, new yj7(gu7Var, qzcVarArr, (byte) 28));
                        } else {
                            L.p(13, -1, ki6.M0(2131742642, null));
                        }
                    }
                    gu7Var.h(e4, L, kd6Var, characterStyle, null);
                    return;
                }
                return;
            case 14:
                byte b4 = 16;
                c3b c3bVar = (c3b) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                kc5 kc5Var = (kc5) this.f;
                TwoStepVerificationActivity twoStepVerificationActivity2 = (TwoStepVerificationActivity) this.h;
                boolean z12 = this.b;
                TLObject tLObject5 = (TLObject) this.d;
                long j2 = c3bVar.R1;
                if (c3bVar.getContext() != null) {
                    if (tL_error4 != null && kc5Var != null && tL_error4.text.startsWith("TMP_PASSWORD")) {
                        kc5Var.a(Boolean.TRUE);
                        return;
                    }
                    if (kc5Var != null) {
                        kc5Var.a(Boolean.FALSE);
                    }
                    if (tL_error4 != null) {
                        c3bVar.P1(tL_error4, twoStepVerificationActivity2, z12);
                        return;
                    }
                    if (twoStepVerificationActivity2 != null) {
                        twoStepVerificationActivity2.B0();
                        twoStepVerificationActivity2.finishFragment();
                    }
                    if (tLObject5 instanceof zfd) {
                        e21.w(c3bVar.getContext(), ((zfd) tLObject5).url, false);
                        return;
                    }
                    if (!emb.d(hqb.b, tLObject5)) {
                        if (emb.d(hqb.a, tLObject5)) {
                            u41.c0("NULL_ERROR");
                            return;
                        }
                        return;
                    }
                    TL_stars.TL_starGiftUnique A1 = c3bVar.A1();
                    c F = c.F(c3bVar.a);
                    if (A1 != null) {
                        str2 = A1.gift_address;
                        str3 = A1.slug;
                    } else {
                        str2 = null;
                        str3 = null;
                    }
                    l95 l95Var = F.C;
                    nm.r(l95Var);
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
                        nm.i3(l95Var, jArr[i9]);
                    }
                    long e5 = b6f.h(c3bVar.a).e();
                    o5b.v(c3bVar.a, false).M(e5);
                    if (j2 != 0 && j2 != e5) {
                        o5b.v(c3bVar.a, false).M(j2);
                    }
                    if (A1 != null && !TextUtils.isEmpty(A1.slug)) {
                        d28.z(c3bVar.a, A1.slug, true, null);
                        nm.h3(new xna(new u0b((byte) 0), A1.getDocument(), ki6.M0(2131749979, null), b4));
                    }
                    c3bVar.dismiss();
                    return;
                }
                return;
            default:
                gqf gqfVar = (gqf) this.c;
                int[] iArr = (int[]) this.d;
                int[] iArr2 = (int[]) this.e;
                int[] iArr3 = (int[]) this.f;
                int[] iArr4 = (int[]) this.h;
                boolean z13 = this.b;
                js3 js3Var = hsf.a;
                int i10 = 0;
                while (true) {
                    int i11 = yv7.J4;
                    if (i10 >= 288) {
                        int i12 = 0;
                        while (i12 < 288) {
                            for (int i13 = i2; i13 < 288; i13++) {
                                iArr4[i13] = iArr3[(i13 * yv7.K4) + i12];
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
                                iArr3[(i14 * yv7.K4) + i12] = hsf.b[i15];
                                i14++;
                                i2 = 0;
                                i11 = yv7.J4;
                            }
                            i12++;
                            i2 = 0;
                            i11 = yv7.J4;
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
                                    int i22 = ((255 - i21) * max2) / yv7.d4;
                                    int i23 = i21 + i22;
                                    int i24 = ((i20 >> 16) & yv7.d4) * i21;
                                    int i25 = i22 * yv7.d4;
                                    c = c2;
                                    i20 = ((((i20 & yv7.d4) * i21) + i25) / i23) | (i23 << 24) | (((i24 + i25) / i23) << 16) | ((((((i20 >> 8) & yv7.d4) * i21) + i25) / i23) << 8);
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
                                Bitmap createBitmap = Bitmap.createBitmap(iArr2, yv7.K4, yv7.K4, Bitmap.Config.ARGB_8888);
                                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 128, 128, true);
                                Bitmap extractAlpha = createScaledBitmap.extractAlpha();
                                bitmap = Bitmap.createBitmap(yv7.F2, yv7.F2, Bitmap.Config.ALPHA_8);
                                Paint paint = new Paint(1);
                                paint.setMaskFilter(new BlurMaskFilter(5.0f, BlurMaskFilter.Blur.NORMAL));
                                new Canvas(bitmap).drawBitmap(extractAlpha, 24.0f, 24.0f, paint);
                                createBitmap.recycle();
                                createScaledBitmap.recycle();
                                extractAlpha.recycle();
                                nm.h3(new ocf(gqfVar, iArr2, bitmap, (byte) 18));
                                return;
                            }
                        }
                        bitmap = null;
                        nm.h3(new ocf(gqfVar, iArr2, bitmap, (byte) 18));
                        return;
                    }
                    int i28 = i10 * yv7.K4;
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

    public /* synthetic */ qea(yv1 yv1Var, ze zeVar, boolean[] zArr, boolean z, xa7 xa7Var, k2d k2dVar) {
        this.a = (byte) 4;
        this.f = yv1Var;
        this.c = zeVar;
        this.d = zArr;
        this.b = z;
        this.e = xa7Var;
        this.h = k2dVar;
    }

    public /* synthetic */ qea(yv1 yv1Var, od2 od2Var, boolean z, String str, qzc[] qzcVarArr, CharacterStyle characterStyle) {
        this.a = (byte) 3;
        this.f = yv1Var;
        this.c = od2Var;
        this.b = z;
        this.h = str;
        this.d = qzcVarArr;
        this.e = characterStyle;
    }

    public /* synthetic */ qea(lb2 lb2Var, zrd zrdVar, TLObject tLObject, g1d g1dVar, boolean z, TLRPC.TL_error tL_error) {
        this.a = (byte) 5;
        this.c = lb2Var;
        this.e = zrdVar;
        this.d = tLObject;
        this.f = g1dVar;
        this.b = z;
        this.h = tL_error;
    }

    public /* synthetic */ qea(hx2 hx2Var, boolean z, ArrayList arrayList, HashMap hashMap, HashMap hashMap2, ArrayList arrayList2) {
        this.a = (byte) 6;
        this.c = hx2Var;
        this.b = z;
        this.d = arrayList;
        this.e = hashMap;
        this.f = hashMap2;
        this.h = arrayList2;
    }

    public /* synthetic */ qea(e33 e33Var, TLObject tLObject, v61 v61Var, boolean z, HashSet hashSet, TLRPC.TL_error tL_error) {
        this.a = (byte) 7;
        this.c = e33Var;
        this.d = tLObject;
        this.e = v61Var;
        this.b = z;
        this.f = hashSet;
        this.h = tL_error;
    }

    public /* synthetic */ qea(byte b, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, boolean z) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = z;
        this.h = obj5;
    }

    public /* synthetic */ qea(gu7 gu7Var, kd6 kd6Var, boolean z, String str, qzc[] qzcVarArr, CharacterStyle characterStyle) {
        this.a = (byte) 13;
        this.c = gu7Var;
        this.d = kd6Var;
        this.b = z;
        this.h = str;
        this.e = qzcVarArr;
        this.f = characterStyle;
    }

    public /* synthetic */ qea(KeyEvent.Callback callback, TLRPC.TL_error tL_error, Object obj, Object obj2, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.c = callback;
        this.e = tL_error;
        this.f = obj;
        this.h = obj2;
        this.b = z;
        this.d = tLObject;
    }

    public /* synthetic */ qea(Object obj, Object obj2, Object obj3, Object obj4, Serializable serializable, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = serializable;
        this.b = z;
    }

    public /* synthetic */ qea(String str, String str2, boolean z, HashSet hashSet, a8 a8Var, wie wieVar) {
        this.a = (byte) 12;
        this.h = str;
        this.c = str2;
        this.b = z;
        this.d = hashSet;
        this.e = a8Var;
        this.f = wieVar;
    }
}
