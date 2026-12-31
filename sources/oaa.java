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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class oaa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ oaa(w34 w34Var, fr4 fr4Var, TLObject tLObject, rzc rzcVar, TLRPC.Document document, boolean z) {
        this.a = (byte) 8;
        this.c = w34Var;
        this.e = fr4Var;
        this.d = tLObject;
        this.f = rzcVar;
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
        oaa oaaVar = this;
        gg7 gg7Var = (gg7) oaaVar.c;
        gmd gmdVar = (gmd) oaaVar.d;
        bm6 bm6Var7 = (bm6) oaaVar.e;
        bm6 bm6Var8 = (bm6) oaaVar.f;
        LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) oaaVar.h;
        ArrayList arrayList3 = gg7Var.y;
        SparseIntArray sparseIntArray2 = gg7Var.X1;
        bm6 bm6Var9 = gg7Var.X;
        bm6 bm6Var10 = gg7Var.Y;
        SparseArray sparseArray = gg7Var.a0;
        ecf ecfVar = gg7Var.o4;
        bm6 bm6Var11 = gg7Var.W;
        Long l = 0L;
        long j2 = 0;
        gg7Var.o4(gmdVar.users, true);
        gg7Var.h4(gmdVar.chats, true);
        int i3 = 0;
        while (i3 < bm6Var7.m()) {
            Long l2 = l;
            long j3 = bm6Var7.j(i3);
            if (n21.a) {
                longSparseIntArray = longSparseIntArray2;
                qe4.b("processDialogsUpdate " + j3);
            } else {
                longSparseIntArray = longSparseIntArray2;
            }
            qub qubVar = (qub) bm6Var7.n(i3);
            qub qubVar2 = (qub) bm6Var11.f(j3);
            ArrayList arrayList4 = arrayList3;
            ArrayList arrayList5 = (ArrayList) bm6Var8.f(qubVar.id);
            boolean z2 = oaaVar.b;
            if (qubVar2 == null) {
                if (n21.a) {
                    qe4.b("processDialogsUpdate dialog null");
                }
                bm6Var = bm6Var7;
                sparseIntArray2.put(qubVar.folder_id, sparseIntArray2.get(qubVar.folder_id, 0) + 1);
                bm6Var11.k(j3, qubVar);
                bm6Var9.k(j3, arrayList5);
                if (arrayList5 == null || arrayList5.size() <= 0) {
                    bm6Var2 = bm6Var8;
                    if (z2) {
                        gg7Var.J(qubVar, null, j2);
                    }
                    if (n21.a) {
                        qe4.b("processDialogsUpdate new message is null");
                    }
                } else {
                    int i4 = 0;
                    while (i4 < arrayList5.size()) {
                        z77 z77Var = (z77) arrayList5.get(i4);
                        if (z77Var != null) {
                            bm6Var6 = bm6Var8;
                            if (z77Var.k.peer_id.channel_id == j2) {
                                sparseArray.put(z77Var.j1(), z77Var);
                                gg7Var.R = Math.min(gg7Var.R, z77Var.k.date);
                                long j4 = z77Var.k.random_id;
                                if (j4 != j2) {
                                    bm6Var10.k(j4, z77Var);
                                }
                            }
                        } else {
                            bm6Var6 = bm6Var8;
                        }
                        i4++;
                        bm6Var8 = bm6Var6;
                    }
                    bm6Var2 = bm6Var8;
                    if (n21.a) {
                        qe4.b("processDialogsUpdate new message not null");
                    }
                }
                if (ecfVar.z(j3)) {
                    ecfVar.g(j3);
                }
                sparseIntArray = sparseIntArray2;
                bm6Var4 = bm6Var9;
                i = i3;
            } else {
                bm6Var = bm6Var7;
                bm6Var2 = bm6Var8;
                if (n21.a) {
                    qe4.b("processDialogsUpdate dialog not null");
                }
                qubVar2.unread_count = qubVar.unread_count;
                int i5 = qubVar2.unread_mentions_count;
                int i6 = qubVar.unread_mentions_count;
                sparseIntArray = sparseIntArray2;
                if (i5 != i6) {
                    qubVar2.unread_mentions_count = i6;
                    bm6 bm6Var12 = bm6Var9;
                    if (gg7Var.s0.contains(Long.valueOf(qubVar2.id))) {
                        bm6Var3 = bm6Var12;
                        gg7Var.getNotificationCenter().k(ws7.g1, Long.valueOf(qubVar2.id), l2, Integer.valueOf(qubVar2.unread_mentions_count));
                    } else {
                        bm6Var3 = bm6Var12;
                    }
                } else {
                    bm6Var3 = bm6Var9;
                }
                int i7 = qubVar2.unread_reactions_count;
                int i8 = qubVar.unread_reactions_count;
                if (i7 != i8) {
                    qubVar2.unread_reactions_count = i8;
                    gg7Var.getNotificationCenter().k(ws7.h5, Long.valueOf(qubVar2.id), l2, Integer.valueOf(qubVar2.unread_reactions_count), null);
                }
                int i9 = qubVar2.unread_poll_votes_count;
                int i10 = qubVar.unread_poll_votes_count;
                if (i9 != i10) {
                    qubVar2.unread_poll_votes_count = i10;
                    gg7Var.getNotificationCenter().k(ws7.i5, Long.valueOf(qubVar2.id), l2, Integer.valueOf(qubVar2.unread_poll_votes_count), null);
                }
                bm6 bm6Var13 = bm6Var3;
                ArrayList arrayList6 = (ArrayList) bm6Var13.f(j3);
                for (int i11 = 0; arrayList6 != null && i11 < arrayList6.size(); i11++) {
                    if (arrayList6.get(i11) != null && ((z77) arrayList6.get(i11)).Z) {
                        z = true;
                        break;
                    }
                }
                z = false;
                if (n21.a) {
                    i = i3;
                    StringBuilder sb = new StringBuilder("processDialogsUpdate oldMsgs (count = ");
                    sb.append(arrayList6 == null ? "null" : Integer.valueOf(arrayList6.size()));
                    sb.append(") old top_message = ");
                    sb.append(qubVar2.top_message);
                    sb.append(" new top_message = ");
                    sb.append(qubVar.top_message);
                    sb.append("  unread_count =");
                    sb.append(qubVar2.unread_count);
                    sb.append(" fromCache=");
                    sb.append(z2);
                    qe4.b(sb.toString());
                    qe4.b("processDialogsUpdate oldMsgDeleted " + z);
                } else {
                    i = i3;
                }
                if (arrayList6 == null || qubVar2.top_message > 0) {
                    if (!z && qubVar.top_message <= qubVar2.top_message) {
                        if ((arrayList6 == null) == (arrayList5 == null) && (arrayList6 == null || arrayList5 == null || arrayList6.size() == arrayList5.size())) {
                            bm6Var4 = bm6Var13;
                            if (z2 && arrayList5 == null) {
                                j = 0;
                                gg7Var.J(qubVar, null, 0L);
                                if (!n21.a) {
                                    qe4.b("processDialogsUpdate new messages are null");
                                }
                                i3 = i + 1;
                                oaaVar = this;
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
                    bm6Var11.k(j3, qubVar);
                    bm6Var13.k(j3, arrayList5);
                    int i12 = 0;
                    while (arrayList6 != null && i12 < arrayList6.size()) {
                        z77 z77Var2 = (z77) arrayList6.get(i12);
                        if (z77Var2 != null) {
                            i2 = i12;
                            bm6Var5 = bm6Var13;
                            if (z77Var2.k.peer_id.channel_id == 0) {
                                sparseArray.remove(z77Var2.j1());
                                long j5 = z77Var2.k.random_id;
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
                            z77 z77Var3 = (z77) arrayList5.get(i13);
                            int i14 = 0;
                            while (arrayList6 != null && i14 < arrayList6.size()) {
                                z77 z77Var4 = (z77) arrayList6.get(i14);
                                if (z77Var4 != null) {
                                    arrayList2 = arrayList6;
                                    if (z77Var4.j1() == z77Var3.j1()) {
                                        z77Var3.Z = z77Var4.Z;
                                        break;
                                    }
                                } else {
                                    arrayList2 = arrayList6;
                                }
                                i14++;
                                arrayList6 = arrayList2;
                            }
                            arrayList2 = arrayList6;
                            if (z77Var3 != null && z77Var3.k.peer_id.channel_id == 0) {
                                sparseArray.put(z77Var3.j1(), z77Var3);
                                gg7Var.R = Math.min(gg7Var.R, z77Var3.k.date);
                                long j6 = z77Var3.k.random_id;
                                if (j6 != 0) {
                                    bm6Var10.k(j6, z77Var3);
                                }
                            }
                            i13++;
                            arrayList6 = arrayList2;
                        }
                    }
                    if (ecfVar.z(j3)) {
                        ecfVar.g(j3);
                    }
                    if (z2) {
                        j = 0;
                        gg7Var.J(qubVar, null, 0L);
                        if (!n21.a) {
                        }
                        i3 = i + 1;
                        oaaVar = this;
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
                    if (z || gg7.H3(arrayList5) > gg7.H3(arrayList6)) {
                        bm6Var11.k(j3, qubVar);
                        bm6Var13.k(j3, arrayList5);
                        for (int i15 = 0; i15 < arrayList6.size(); i15++) {
                            z77 z77Var5 = (z77) arrayList6.get(i15);
                            if (z77Var5 != null && z77Var5.k.peer_id.channel_id == 0) {
                                sparseArray.remove(z77Var5.j1());
                            }
                        }
                        if (arrayList5 != null) {
                            for (int i16 = 0; i16 < arrayList5.size(); i16++) {
                                z77 z77Var6 = (z77) arrayList5.get(i16);
                                int i17 = 0;
                                while (true) {
                                    if (i17 >= arrayList6.size()) {
                                        break;
                                    }
                                    z77 z77Var7 = (z77) arrayList6.get(i17);
                                    if (z77Var7 != null && z77Var7.j1() == z77Var6.j1()) {
                                        z77Var6.Z = z77Var7.Z;
                                        break;
                                    }
                                    i17++;
                                }
                                if (z77Var6 != null && z77Var6.k.peer_id.channel_id == 0) {
                                    sparseArray.put(z77Var6.j1(), z77Var6);
                                    gg7Var.R = Math.min(gg7Var.R, z77Var6.k.date);
                                    long j7 = z77Var6.k.random_id;
                                    if (j7 != 0) {
                                        bm6Var10.k(j7, z77Var6);
                                    }
                                }
                            }
                        }
                        for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                            long j8 = ((z77) arrayList6.get(i18)).k.random_id;
                            if (j8 != 0) {
                                bm6Var10.l(j8);
                            }
                        }
                        if (ecfVar.z(j3)) {
                            ecfVar.g(j3);
                        }
                    }
                    bm6Var4 = bm6Var13;
                }
            }
            j = 0;
            i3 = i + 1;
            oaaVar = this;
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
            qub qubVar3 = (qub) bm6Var11.n(i19);
            if (gg7Var.z0.h(qubVar3.id) >= 0) {
                arrayList = arrayList7;
            } else {
                arrayList = arrayList7;
                arrayList.add(qubVar3);
            }
            i19++;
            arrayList7 = arrayList;
        }
        gg7Var.m5(null);
        gg7Var.getNotificationCenter().k(ws7.r, new Object[0]);
        gg7Var.getNotificationsController().M(longSparseIntArray3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x04ce A[Catch: all -> 0x04d4, TRY_LEAVE, TryCatch #4 {all -> 0x04d4, blocks: (B:189:0x04c6, B:191:0x04ce), top: B:188:0x04c6 }] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0520  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0561  */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v19, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v20 */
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
        byte b = 5;
        char c2 = '\b';
        byte b2 = 1;
        int i2 = 0;
        switch (this.a) {
            case 0:
                hba hbaVar = (hba) this.c;
                TLObject tLObject = (TLObject) this.d;
                fee feeVar = (fee) this.e;
                wu1 wu1Var = (wu1) this.f;
                String str4 = (String) this.h;
                boolean z3 = this.b;
                if (tLObject == null) {
                    sk.n0(wu1Var, str4, false, z3);
                    return;
                }
                if (tLObject instanceof r8d) {
                    gw7.b(false, hbaVar.currentAccount, feeVar, (r8d) tLObject, null, null, null, false, null);
                    return;
                } else if (tLObject instanceof p8d) {
                    gw7.b(false, hbaVar.currentAccount, feeVar, (p8d) tLObject, null, null, null, false, null);
                    return;
                } else {
                    if (tLObject instanceof q8d) {
                        sk.n0(wu1Var, str4, false, z3);
                        return;
                    }
                    return;
                }
            case 1:
                ((CameraController) this.c).lambda$recordVideo$13(this.d, (CameraController.ICameraView) this.e, (File) this.f, this.b, (Runnable) this.h);
                return;
            case 2:
                gk1 gk1Var = (gk1) this.c;
                jxb jxbVar = (jxb) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                Activity activity = (Activity) this.h;
                boolean z4 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                if (jxbVar == null) {
                    twoStepVerificationActivity.A0();
                    twoStepVerificationActivity.finishFragment();
                    if (tLObject2 instanceof srd) {
                        j4h.u(gk1Var.getContext(), ((srd) tLObject2).url);
                        if (z4) {
                            gk1Var.I(true);
                        }
                    }
                    gk1Var.K();
                    return;
                }
                if (!"PASSWORD_MISSING".equals(jxbVar.text) && !jxbVar.text.startsWith("PASSWORD_TOO_FRESH_") && !jxbVar.text.startsWith("SESSION_TOO_FRESH_")) {
                    if ("SRP_ID_INVALID".equals(jxbVar.text)) {
                        ConnectionsManager.getInstance(gk1Var.r0).sendRequest(new twd(), new vj1((Object) gk1Var, (Object) twoStepVerificationActivity, z4, (byte) 0), 8);
                        return;
                    }
                    twoStepVerificationActivity.A0();
                    twoStepVerificationActivity.finishFragment();
                    j41.c0(jxbVar);
                    return;
                }
                twoStepVerificationActivity.A0();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                alertDialog$Builder.a.V = rf6.M0(2131751220, null);
                LinearLayout linearLayout = new LinearLayout(activity);
                linearLayout.setPadding(pm.M(24.0f), pm.M(2.0f), pm.M(24.0f), 0);
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                TextView textView = new TextView(activity);
                int i3 = ave.d5;
                bwe.X(textView, i3, null);
                textView.setTextSize(1, 16.0f);
                textView.setGravity((rf6.a0 ? 5 : 3) | 48);
                textView.setText(pm.X2(rf6.M0(2131742173, null)));
                linearLayout.addView(textView, g2i.o(-1, -2));
                LinearLayout linearLayout2 = new LinearLayout(activity);
                linearLayout2.setOrientation(0);
                linearLayout.addView(linearLayout2, g2i.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                ImageView imageView = new ImageView(activity);
                imageView.setImageResource(R.drawable.list_circle);
                imageView.setPadding(rf6.a0 ? pm.M(11.0f) : 0, pm.M(9.0f), rf6.a0 ? 0 : pm.M(11.0f), 0);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                bwe.s(imageView, i3, null, mode);
                TextView textView2 = new TextView(activity);
                bwe.X(textView2, i3, null);
                textView2.setTextSize(1, 16.0f);
                textView2.setGravity((rf6.a0 ? 5 : 3) | 48);
                textView2.setText(pm.X2(rf6.M0(2131751223, null)));
                if (rf6.a0) {
                    linearLayout2.addView(textView2, g2i.o(-1, -2));
                    linearLayout2.addView(imageView, g2i.r(-2, -2, 5));
                } else {
                    linearLayout2.addView(imageView, g2i.o(-2, -2));
                    linearLayout2.addView(textView2, g2i.o(-1, -2));
                }
                LinearLayout n = of4.n(activity, 0);
                linearLayout.addView(n, g2i.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                ImageView imageView2 = new ImageView(activity);
                imageView2.setImageResource(R.drawable.list_circle);
                imageView2.setPadding(rf6.a0 ? pm.M(11.0f) : 0, pm.M(9.0f), rf6.a0 ? 0 : pm.M(11.0f), 0);
                bwe.s(imageView2, i3, null, mode);
                TextView textView3 = new TextView(activity);
                bwe.X(textView3, i3, null);
                textView3.setTextSize(1, 16.0f);
                textView3.setGravity((rf6.a0 ? 5 : 3) | 48);
                textView3.setText(pm.X2(rf6.M0(2131751222, null)));
                if (rf6.a0) {
                    n.addView(textView3, g2i.o(-1, -2));
                    i = 5;
                    n.addView(imageView2, g2i.r(-2, -2, 5));
                } else {
                    i = 5;
                    n.addView(imageView2, g2i.o(-2, -2));
                    n.addView(textView3, g2i.o(-1, -2));
                }
                if ("PASSWORD_MISSING".equals(jxbVar.text)) {
                    alertDialog$Builder.j(rf6.M0(2131751214, null), new uj1(gk1Var));
                    alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                } else {
                    TextView textView4 = new TextView(activity);
                    bwe.X(textView4, i3, null);
                    textView4.setTextSize(1, 16.0f);
                    dd8.o(textView4, (rf6.a0 ? i : 3) | 48, null, 2131751221);
                    linearLayout.addView(textView4, g2i.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                    alertDialog$Builder.g(rf6.M0(2131747363, null), null);
                }
                twoStepVerificationActivity.showDialog(alertDialog$Builder.a);
                return;
            case 3:
                ((wu1) this.f).j9((hc2) this.c, this.b, (String) this.h, (s8d[]) this.d, (CharacterStyle) this.e);
                return;
            case 4:
                wu1 wu1Var2 = (wu1) this.f;
                bf bfVar = (bf) this.c;
                boolean[] zArr = (boolean[]) this.d;
                boolean z5 = this.b;
                z77 z77Var = (z77) this.e;
                edd eddVar = (edd) this.h;
                try {
                    bfVar.dismiss();
                } catch (Throwable unused) {
                }
                if (zArr[0]) {
                    return;
                }
                if (z5) {
                    wu1Var2.createArticleViewer(false).L(z77Var, eddVar, null, null);
                    return;
                }
                try {
                    pm.v2(z77Var, wu1Var2.getParentActivity(), wu1Var2.Na, false);
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    wu1Var2.L4(z77Var);
                    return;
                }
            case 5:
                qf1 qf1Var = (qf1) this.c;
                w3e w3eVar = (w3e) this.e;
                TLObject tLObject3 = (TLObject) this.d;
                sad sadVar = (sad) this.f;
                boolean z6 = this.b;
                jxb jxbVar2 = (jxb) this.h;
                fa2 fa2Var = (fa2) qf1Var.b;
                ga2 ga2Var = fa2Var.l3;
                ga2Var.T.remove(w3eVar.username);
                if (loa.d(flb.b, tLObject3)) {
                    fa2Var.I1(sadVar, !z6, false);
                } else if (jxbVar2 == null || !"USERNAMES_ACTIVE_TOO_MUCH".equals(jxbVar2.text)) {
                    fa2Var.I1(sadVar, z6, true);
                    ga2Var.i0();
                } else {
                    pm.h3(new kd7((Object) qf1Var, (Object) sadVar, z6, (byte) 14));
                }
                ga2Var.getMessagesController().N5(sadVar.username, ga2Var.b0, sadVar.active);
                return;
            case 6:
                uv2 uv2Var = (uv2) this.c;
                boolean z7 = this.b;
                ArrayList arrayList = (ArrayList) this.d;
                HashMap hashMap = (HashMap) this.e;
                HashMap hashMap2 = (HashMap) this.f;
                ArrayList arrayList2 = (ArrayList) this.h;
                if (z7) {
                    int size = arrayList.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        s8d b22 = uv2Var.getMessagesController().b2(Long.valueOf(((jub) arrayList.get(i4)).user_id));
                        if (b22 != null && !TextUtils.isEmpty(b22.phone)) {
                            String str5 = b22.phone;
                            rv2 rv2Var = (rv2) hashMap.get(str5.substring(Math.max(0, str5.length() - 7)));
                            if (rv2Var == null) {
                                String a = rv2.a(b22.first_name, b22.last_name);
                                ArrayList arrayList3 = (ArrayList) hashMap2.get(a);
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                    hashMap2.put(a, arrayList3);
                                    arrayList2.add(a);
                                }
                                arrayList3.add(b22);
                            } else if (rv2Var.m == null) {
                                rv2Var.m = b22;
                            }
                        }
                    }
                }
                Collator u = uv2.u();
                Iterator it = hashMap2.values().iterator();
                while (it.hasNext()) {
                    Collections.sort((ArrayList) it.next(), new cp0(u, (byte) 3));
                }
                Collections.sort(arrayList2, new cp0(u, (byte) 4));
                pm.h3(new gv2(uv2Var, arrayList2, hashMap, hashMap2));
                return;
            case 7:
                r13 r13Var = (r13) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                k61 k61Var = (k61) this.e;
                boolean z8 = this.b;
                HashSet hashSet = (HashSet) this.f;
                jxb jxbVar3 = (jxb) this.h;
                if (!(tLObject4 instanceof g8d)) {
                    if (!(tLObject4 instanceof csd)) {
                        if (jxbVar3 != null) {
                            qp8.v(r13Var.H, r13Var.K0, jxbVar3, false);
                            return;
                        }
                        return;
                    }
                    csd csdVar = (csd) tLObject4;
                    gg7.w1(r13Var.a).o4(csdVar.users, false);
                    gg7.w1(r13Var.a).h4(csdVar.chats, false);
                    if (LaunchActivity.N1 == null) {
                        r13Var.W1 = false;
                        k61Var.setLoading(false);
                        return;
                    }
                    d2c d2cVar = new d2c();
                    tyb tybVar = csdVar.call;
                    d2cVar.id = tybVar.id;
                    d2cVar.access_hash = tybVar.access_hash;
                    r13Var.dismiss();
                    pei.g(LaunchActivity.N1, r13Var.a, d2cVar, z8, csdVar.call, hashSet);
                    return;
                }
                g8d g8dVar = (g8d) tLObject4;
                gg7.w1(r13Var.a).o4(g8dVar.users, false);
                gg7.w1(r13Var.a).h4(g8dVar.chats, false);
                ArrayList z0 = gg7.z0(g8dVar, i4d.class);
                int size2 = z0.size();
                int i5 = 0;
                tyb tybVar2 = null;
                while (i5 < size2) {
                    Object obj = z0.get(i5);
                    i5++;
                    tybVar2 = ((i4d) obj).call;
                }
                Utilities.d.b(new kv2((Object) r13Var, (Object) g8dVar, (byte) 10));
                if (tybVar2 == null || LaunchActivity.N1 == null) {
                    r13Var.W1 = false;
                    k61Var.setLoading(false);
                    return;
                }
                d2c d2cVar2 = new d2c();
                d2cVar2.id = tybVar2.id;
                d2cVar2.access_hash = tybVar2.access_hash;
                r13Var.dismiss();
                pei.g(LaunchActivity.N1, r13Var.a, d2cVar2, z8, tybVar2, hashSet);
                return;
            case 8:
                ((w34) this.c).H((fr4) this.e, (TLObject) this.d, (rzc) this.f, (TLRPC.Document) this.h, this.b, true);
                return;
            case 9:
                wd4 wd4Var = (wd4) this.c;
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
                    if (wd4Var.X0) {
                        try {
                            GZIPInputStream gZIPInputStream = new GZIPInputStream(new FileInputStream(file5));
                            le4.q(gZIPInputStream, wd4Var.H0);
                            gZIPInputStream.close();
                            file5.delete();
                            file = wd4Var.H0;
                            z = false;
                            try {
                                wd4Var.X0 = false;
                            } catch (ZipException unused2) {
                                file5 = file;
                                wd4Var.X0 = z;
                                if (wd4Var.X0) {
                                }
                            } catch (Throwable th) {
                                th = th;
                                Typeface typeface = pm.a;
                                qe4.g(th, !((th instanceof FileNotFoundException) || (th instanceof EOFException)));
                                if (n21.a) {
                                    qe4.d("unable to ungzip temp = " + file5 + " to final = " + wd4Var.I0);
                                }
                                file5 = file;
                                if (wd4Var.X0) {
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
                    if (wd4Var.X0) {
                        Utilities.d.b(new md4(wd4Var, b));
                        return;
                    }
                    if (wd4Var.o0 instanceof c1d) {
                        try {
                            renameTo = pm.E(file5, wd4Var.I0);
                        } catch (Exception e2) {
                            qe4.g(e2, true);
                            z2 = false;
                            if (!z2) {
                                try {
                                    z2 = pm.E(file5, wd4Var.I0);
                                    if (z2) {
                                    }
                                } catch (Throwable th3) {
                                    qe4.g(th3, true);
                                }
                            }
                            if (z2) {
                            }
                            Utilities.d.b(new rd4(wd4Var, z9, b2));
                            return;
                        }
                    } else {
                        try {
                            if (wd4Var.Z0 != null) {
                                synchronized (wd4.j1) {
                                    try {
                                        wd4Var.I0 = new File(wd4Var.Q0, wd4Var.s);
                                        int i6 = 1;
                                        while (wd4Var.I0.exists()) {
                                            int lastIndexOf = wd4Var.s.lastIndexOf(46);
                                            wd4Var.I0 = new File(wd4Var.Q0, lastIndexOf > 0 ? wd4Var.s.substring(0, lastIndexOf) + " (" + i6 + ")" + wd4Var.s.substring(lastIndexOf) : wd4Var.s + " (" + i6 + ")");
                                            i6++;
                                        }
                                    } finally {
                                    }
                                }
                            }
                            renameTo = file5.renameTo(wd4Var.I0);
                        } catch (Exception e3) {
                            qe4.g(e3, true);
                            z2 = false;
                            if (!z2) {
                            }
                            if (z2) {
                            }
                            Utilities.d.b(new rd4(wd4Var, z9, b2));
                            return;
                        }
                    }
                    z2 = renameTo;
                    if (!z2 && wd4Var.l0 == 3) {
                        z2 = pm.E(file5, wd4Var.I0);
                        if (z2) {
                            wd4Var.I0.delete();
                        }
                    }
                    if (z2) {
                        wd4Var.L0 = true;
                        if (wd4Var.Z0 != null && wd4Var.I0.exists()) {
                            je4 je4Var = wd4Var.f0;
                            ez ezVar = wd4Var.Z0;
                            File file6 = wd4Var.I0;
                            ye4 ye4Var = je4Var.e.d;
                            long j = ezVar.b;
                            int i7 = ezVar.c;
                            byte b3 = ezVar.d;
                            String file7 = file6 != null ? file6.toString() : null;
                            ye4Var.getClass();
                            ye4Var.i(new ve4(ye4Var, j, i7, b3, file7, 0));
                        }
                    } else {
                        if (n21.a) {
                            qe4.d("unable to rename temp = " + file5 + " to final = " + wd4Var.I0 + " retry = " + wd4Var.l0);
                        }
                        int i8 = wd4Var.l0 + 1;
                        wd4Var.l0 = i8;
                        if (i8 < 3) {
                            wd4Var.X = (byte) 1;
                            Utilities.d.c(new rd4(wd4Var, z9, (byte) 0), 200L);
                            return;
                        } else {
                            wd4Var.I0 = file5;
                            wd4Var.L0 = false;
                        }
                    }
                }
                Utilities.d.b(new rd4(wd4Var, z9, b2));
                return;
            case 10:
                u37 u37Var = (u37) this.c;
                Pair pair = (Pair) this.d;
                u37Var.b.i.w(((Integer) pair.first).intValue(), (k37) pair.second, (ud6) this.e, (ax6) this.f, (IOException) this.h, this.b);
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
                wue wueVar = (wue) this.f;
                if (!TextUtils.equals(str6, str7) && (!z10 || !hashSet2.contains(str6))) {
                    b2 = 0;
                }
                c8Var.setRightIcon(b2 != 0 ? R.drawable.news_menu_check : 0);
                if (b2 != 0 && c8Var.getRightIcon() != null) {
                    c8Var.getRightIcon().setColorFilter(new PorterDuffColorFilter(ave.u0(ave.A6, wueVar), PorterDuff.Mode.SRC_IN));
                }
                c8Var.setPadding(pm.M(16.0f), 0, pm.M(15.0f), 0);
                return;
            case 13:
                sca scaVar = (sca) this.c;
                aa6 aa6Var = (aa6) this.d;
                boolean z11 = this.b;
                String str8 = (String) this.h;
                s8d[] s8dVarArr = (s8d[]) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                if (((e) scaVar.b).getParentActivity() != null) {
                    wx5 L = wx5.L((e) scaVar.b, aa6Var);
                    ny9 w = scaVar.w(L);
                    if (z11 && scaVar.j().r4.D0.f) {
                        str = null;
                        r13 = 0;
                        L.b(R.drawable.ic_gram, rf6.M0(2131742402, null), new ar7(scaVar, str8, 0 == true ? 1 : 0), false);
                    } else {
                        str = null;
                        r13 = 0;
                    }
                    L.b(R.drawable.msg_copy, rf6.M0(2131742558, str), new zq7(scaVar, w, str8, b2), r13);
                    if (z11) {
                        L.b(R.drawable.msg_search, rf6.M0(2131742272, str), new ar7(scaVar, str8, b2), r13);
                        L.k();
                        if (s8dVarArr[r13] != null) {
                            L.j(((e) scaVar.b).getCurrentAccount(), s8dVarArr[r13].id, new zf7(scaVar, s8dVarArr, (byte) 28));
                        } else {
                            L.p(13, -1, rf6.M0(2131742605, null));
                        }
                    }
                    scaVar.K(w, L, aa6Var, characterStyle, null);
                    return;
                }
                return;
            case 14:
                zxa zxaVar = (zxa) this.c;
                jxb jxbVar4 = (jxb) this.e;
                s95 s95Var = (s95) this.f;
                TwoStepVerificationActivity twoStepVerificationActivity2 = (TwoStepVerificationActivity) this.h;
                boolean z12 = this.b;
                TLObject tLObject5 = (TLObject) this.d;
                long j2 = zxaVar.R1;
                if (zxaVar.getContext() != null) {
                    if (jxbVar4 != null && s95Var != null && jxbVar4.text.startsWith("TMP_PASSWORD")) {
                        s95Var.a(Boolean.TRUE);
                        return;
                    }
                    if (s95Var != null) {
                        s95Var.a(Boolean.FALSE);
                    }
                    if (jxbVar4 != null) {
                        zxaVar.Q1(jxbVar4, twoStepVerificationActivity2, z12);
                        return;
                    }
                    if (twoStepVerificationActivity2 != null) {
                        twoStepVerificationActivity2.A0();
                        twoStepVerificationActivity2.finishFragment();
                    }
                    if (tLObject5 instanceof mrd) {
                        j4h.w(zxaVar.getContext(), ((mrd) tLObject5).url, false);
                        return;
                    }
                    if (!loa.d(flb.b, tLObject5)) {
                        if (loa.d(flb.a, tLObject5)) {
                            j41.d0("NULL_ERROR");
                            return;
                        }
                        return;
                    }
                    nxc B1 = zxaVar.B1();
                    c F = c.F(zxaVar.a);
                    if (B1 != null) {
                        str2 = B1.gift_address;
                        str3 = B1.slug;
                    } else {
                        str2 = null;
                        str3 = null;
                    }
                    r65 r65Var = F.C;
                    pm.r(r65Var);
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
                        pm.i3(r65Var, jArr[i9]);
                    }
                    long e4 = zhf.h(zxaVar.a).e();
                    l0b.v(zxaVar.a, false).M(e4);
                    if (j2 != 0 && j2 != e4) {
                        l0b.v(zxaVar.a, false).M(j2);
                    }
                    if (B1 != null && !TextUtils.isEmpty(B1.slug)) {
                        mz7.z(zxaVar.a, B1.slug, true, null);
                        pm.h3(new lea((Object) new doa((byte) 4), (Object) roe.b(B1), (Object) rf6.M0(2131749979, null), (byte) 18));
                    }
                    zxaVar.dismiss();
                    return;
                }
                return;
            default:
                x1g x1gVar = (x1g) this.c;
                int[] iArr = (int[]) this.d;
                int[] iArr2 = (int[]) this.e;
                int[] iArr3 = (int[]) this.f;
                int[] iArr4 = (int[]) this.h;
                boolean z13 = this.b;
                uq3 uq3Var = v3g.a;
                int i10 = 0;
                while (true) {
                    int i11 = ws7.J4;
                    if (i10 >= 288) {
                        int i12 = 0;
                        while (i12 < 288) {
                            for (int i13 = i2; i13 < 288; i13++) {
                                iArr4[i13] = iArr3[(i13 * ws7.K4) + i12];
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
                                iArr3[(i14 * ws7.K4) + i12] = v3g.b[i15];
                                i14++;
                                i11 = ws7.J4;
                                i2 = 0;
                            }
                            i12++;
                            i11 = ws7.J4;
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
                                    int i22 = ((255 - i21) * max2) / ws7.d4;
                                    int i23 = i21 + i22;
                                    int i24 = ((i20 >> 16) & ws7.d4) * i21;
                                    int i25 = i22 * ws7.d4;
                                    c = c2;
                                    i20 = ((((i20 & ws7.d4) * i21) + i25) / i23) | (i23 << 24) | (((i24 + i25) / i23) << 16) | ((((((i20 >> 8) & ws7.d4) * i21) + i25) / i23) << 8);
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
                                Bitmap createBitmap = Bitmap.createBitmap(iArr2, ws7.K4, ws7.K4, Bitmap.Config.ARGB_8888);
                                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 128, 128, true);
                                Bitmap extractAlpha = createScaledBitmap.extractAlpha();
                                bitmap = Bitmap.createBitmap(ws7.F2, ws7.F2, Bitmap.Config.ALPHA_8);
                                Paint paint = new Paint(1);
                                paint.setMaskFilter(new BlurMaskFilter(5.0f, BlurMaskFilter.Blur.NORMAL));
                                new Canvas(bitmap).drawBitmap(extractAlpha, 24.0f, 24.0f, paint);
                                createBitmap.recycle();
                                createScaledBitmap.recycle();
                                extractAlpha.recycle();
                                pm.h3(new gmf(x1gVar, iArr2, bitmap, (byte) 20));
                                return;
                            }
                        }
                        bitmap = null;
                        pm.h3(new gmf(x1gVar, iArr2, bitmap, (byte) 20));
                        return;
                    }
                    int i28 = i10 * ws7.K4;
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

    public /* synthetic */ oaa(qf1 qf1Var, w3e w3eVar, TLObject tLObject, sad sadVar, boolean z, jxb jxbVar) {
        this.a = (byte) 5;
        this.c = qf1Var;
        this.e = w3eVar;
        this.d = tLObject;
        this.f = sadVar;
        this.b = z;
        this.h = jxbVar;
    }

    public /* synthetic */ oaa(wu1 wu1Var, bf bfVar, boolean[] zArr, boolean z, z77 z77Var, edd eddVar) {
        this.a = (byte) 4;
        this.f = wu1Var;
        this.c = bfVar;
        this.d = zArr;
        this.b = z;
        this.e = z77Var;
        this.h = eddVar;
    }

    public /* synthetic */ oaa(wu1 wu1Var, hc2 hc2Var, boolean z, String str, s8d[] s8dVarArr, CharacterStyle characterStyle) {
        this.a = (byte) 3;
        this.f = wu1Var;
        this.c = hc2Var;
        this.b = z;
        this.h = str;
        this.d = s8dVarArr;
        this.e = characterStyle;
    }

    public /* synthetic */ oaa(uv2 uv2Var, boolean z, ArrayList arrayList, HashMap hashMap, HashMap hashMap2, ArrayList arrayList2) {
        this.a = (byte) 6;
        this.c = uv2Var;
        this.b = z;
        this.d = arrayList;
        this.e = hashMap;
        this.f = hashMap2;
        this.h = arrayList2;
    }

    public /* synthetic */ oaa(r13 r13Var, TLObject tLObject, k61 k61Var, boolean z, HashSet hashSet, jxb jxbVar) {
        this.a = (byte) 7;
        this.c = r13Var;
        this.d = tLObject;
        this.e = k61Var;
        this.b = z;
        this.f = hashSet;
        this.h = jxbVar;
    }

    public /* synthetic */ oaa(byte b, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, boolean z) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = z;
        this.h = obj5;
    }

    public /* synthetic */ oaa(sca scaVar, aa6 aa6Var, boolean z, String str, s8d[] s8dVarArr, CharacterStyle characterStyle) {
        this.a = (byte) 13;
        this.c = scaVar;
        this.d = aa6Var;
        this.b = z;
        this.h = str;
        this.e = s8dVarArr;
        this.f = characterStyle;
    }

    public /* synthetic */ oaa(KeyEvent.Callback callback, jxb jxbVar, Object obj, Object obj2, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.c = callback;
        this.e = jxbVar;
        this.f = obj;
        this.h = obj2;
        this.b = z;
        this.d = tLObject;
    }

    public /* synthetic */ oaa(Object obj, Object obj2, Object obj3, Object obj4, Serializable serializable, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = serializable;
        this.b = z;
    }

    public /* synthetic */ oaa(String str, String str2, boolean z, HashSet hashSet, c8 c8Var, wue wueVar) {
        this.a = (byte) 12;
        this.h = str;
        this.c = str2;
        this.b = z;
        this.d = hashSet;
        this.e = c8Var;
        this.f = wueVar;
    }
}
