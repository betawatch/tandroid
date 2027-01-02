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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class d6a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ d6a(d24 d24Var, lp4 lp4Var, TLObject tLObject, uzc uzcVar, dsb dsbVar, boolean z) {
        this.a = (byte) 8;
        this.c = d24Var;
        this.e = lp4Var;
        this.d = tLObject;
        this.f = uzcVar;
        this.h = dsbVar;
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
        xj6 xj6Var;
        xj6 xj6Var2;
        SparseIntArray sparseIntArray;
        xj6 xj6Var3;
        boolean z;
        int i;
        xj6 xj6Var4;
        ArrayList arrayList2;
        int i2;
        xj6 xj6Var5;
        long j;
        xj6 xj6Var6;
        d6a d6aVar = this;
        rd7 rd7Var = (rd7) d6aVar.c;
        lmd lmdVar = (lmd) d6aVar.d;
        xj6 xj6Var7 = (xj6) d6aVar.e;
        xj6 xj6Var8 = (xj6) d6aVar.f;
        LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) d6aVar.h;
        ArrayList arrayList3 = rd7Var.y;
        SparseIntArray sparseIntArray2 = rd7Var.X1;
        xj6 xj6Var9 = rd7Var.X;
        xj6 xj6Var10 = rd7Var.Y;
        SparseArray sparseArray = rd7Var.a0;
        fcf fcfVar = rd7Var.o4;
        xj6 xj6Var11 = rd7Var.W;
        Long l = 0L;
        long j2 = 0;
        rd7Var.o4(lmdVar.users, true);
        rd7Var.h4(lmdVar.chats, true);
        int i3 = 0;
        while (i3 < xj6Var7.m()) {
            Long l2 = l;
            long j3 = xj6Var7.j(i3);
            if (i21.a) {
                longSparseIntArray = longSparseIntArray2;
                xc4.b("processDialogsUpdate " + j3);
            } else {
                longSparseIntArray = longSparseIntArray2;
            }
            krb krbVar = (krb) xj6Var7.n(i3);
            krb krbVar2 = (krb) xj6Var11.f(j3);
            ArrayList arrayList4 = arrayList3;
            ArrayList arrayList5 = (ArrayList) xj6Var8.f(krbVar.id);
            boolean z2 = d6aVar.b;
            if (krbVar2 == null) {
                if (i21.a) {
                    xc4.b("processDialogsUpdate dialog null");
                }
                xj6Var = xj6Var7;
                sparseIntArray2.put(krbVar.folder_id, sparseIntArray2.get(krbVar.folder_id, 0) + 1);
                xj6Var11.k(j3, krbVar);
                xj6Var9.k(j3, arrayList5);
                if (arrayList5 == null || arrayList5.size() <= 0) {
                    xj6Var2 = xj6Var8;
                    if (z2) {
                        rd7Var.J(krbVar, null, j2);
                    }
                    if (i21.a) {
                        xc4.b("processDialogsUpdate new message is null");
                    }
                } else {
                    int i4 = 0;
                    while (i4 < arrayList5.size()) {
                        n57 n57Var = (n57) arrayList5.get(i4);
                        if (n57Var != null) {
                            xj6Var6 = xj6Var8;
                            if (n57Var.k.peer_id.channel_id == j2) {
                                sparseArray.put(n57Var.j1(), n57Var);
                                rd7Var.R = Math.min(rd7Var.R, n57Var.k.date);
                                long j4 = n57Var.k.random_id;
                                if (j4 != j2) {
                                    xj6Var10.k(j4, n57Var);
                                }
                            }
                        } else {
                            xj6Var6 = xj6Var8;
                        }
                        i4++;
                        xj6Var8 = xj6Var6;
                    }
                    xj6Var2 = xj6Var8;
                    if (i21.a) {
                        xc4.b("processDialogsUpdate new message not null");
                    }
                }
                if (fcfVar.z(j3)) {
                    fcfVar.g(j3);
                }
                sparseIntArray = sparseIntArray2;
                xj6Var4 = xj6Var9;
                i = i3;
            } else {
                xj6Var = xj6Var7;
                xj6Var2 = xj6Var8;
                if (i21.a) {
                    xc4.b("processDialogsUpdate dialog not null");
                }
                krbVar2.unread_count = krbVar.unread_count;
                int i5 = krbVar2.unread_mentions_count;
                int i6 = krbVar.unread_mentions_count;
                sparseIntArray = sparseIntArray2;
                if (i5 != i6) {
                    krbVar2.unread_mentions_count = i6;
                    xj6 xj6Var12 = xj6Var9;
                    if (rd7Var.s0.contains(Long.valueOf(krbVar2.id))) {
                        xj6Var3 = xj6Var12;
                        rd7Var.getNotificationCenter().k(jq7.g1, Long.valueOf(krbVar2.id), l2, Integer.valueOf(krbVar2.unread_mentions_count));
                    } else {
                        xj6Var3 = xj6Var12;
                    }
                } else {
                    xj6Var3 = xj6Var9;
                }
                int i7 = krbVar2.unread_reactions_count;
                int i8 = krbVar.unread_reactions_count;
                if (i7 != i8) {
                    krbVar2.unread_reactions_count = i8;
                    rd7Var.getNotificationCenter().k(jq7.h5, Long.valueOf(krbVar2.id), l2, Integer.valueOf(krbVar2.unread_reactions_count), null);
                }
                int i9 = krbVar2.unread_poll_votes_count;
                int i10 = krbVar.unread_poll_votes_count;
                if (i9 != i10) {
                    krbVar2.unread_poll_votes_count = i10;
                    rd7Var.getNotificationCenter().k(jq7.i5, Long.valueOf(krbVar2.id), l2, Integer.valueOf(krbVar2.unread_poll_votes_count), null);
                }
                xj6 xj6Var13 = xj6Var3;
                ArrayList arrayList6 = (ArrayList) xj6Var13.f(j3);
                for (int i11 = 0; arrayList6 != null && i11 < arrayList6.size(); i11++) {
                    if (arrayList6.get(i11) != null && ((n57) arrayList6.get(i11)).Z) {
                        z = true;
                        break;
                    }
                }
                z = false;
                if (i21.a) {
                    i = i3;
                    StringBuilder sb = new StringBuilder("processDialogsUpdate oldMsgs (count = ");
                    sb.append(arrayList6 == null ? "null" : Integer.valueOf(arrayList6.size()));
                    sb.append(") old top_message = ");
                    sb.append(krbVar2.top_message);
                    sb.append(" new top_message = ");
                    sb.append(krbVar.top_message);
                    sb.append("  unread_count =");
                    sb.append(krbVar2.unread_count);
                    sb.append(" fromCache=");
                    sb.append(z2);
                    xc4.b(sb.toString());
                    xc4.b("processDialogsUpdate oldMsgDeleted " + z);
                } else {
                    i = i3;
                }
                if (arrayList6 == null || krbVar2.top_message > 0) {
                    if (!z && krbVar.top_message <= krbVar2.top_message) {
                        if ((arrayList6 == null) == (arrayList5 == null) && (arrayList6 == null || arrayList5 == null || arrayList6.size() == arrayList5.size())) {
                            xj6Var4 = xj6Var13;
                            if (z2 && arrayList5 == null) {
                                j = 0;
                                rd7Var.J(krbVar, null, 0L);
                                if (!i21.a) {
                                    xc4.b("processDialogsUpdate new messages are null");
                                }
                                i3 = i + 1;
                                d6aVar = this;
                                j2 = j;
                                l = l2;
                                longSparseIntArray2 = longSparseIntArray;
                                arrayList3 = arrayList4;
                                xj6Var7 = xj6Var;
                                xj6Var8 = xj6Var2;
                                sparseIntArray2 = sparseIntArray;
                                xj6Var9 = xj6Var4;
                            }
                        }
                    }
                    xj6Var11.k(j3, krbVar);
                    xj6Var13.k(j3, arrayList5);
                    int i12 = 0;
                    while (arrayList6 != null && i12 < arrayList6.size()) {
                        n57 n57Var2 = (n57) arrayList6.get(i12);
                        if (n57Var2 != null) {
                            i2 = i12;
                            xj6Var5 = xj6Var13;
                            if (n57Var2.k.peer_id.channel_id == 0) {
                                sparseArray.remove(n57Var2.j1());
                                long j5 = n57Var2.k.random_id;
                                if (j5 != 0) {
                                    xj6Var10.l(j5);
                                }
                            }
                        } else {
                            i2 = i12;
                            xj6Var5 = xj6Var13;
                        }
                        i12 = i2 + 1;
                        xj6Var13 = xj6Var5;
                    }
                    xj6Var4 = xj6Var13;
                    if (arrayList5 != null) {
                        int i13 = 0;
                        while (i13 < arrayList5.size()) {
                            n57 n57Var3 = (n57) arrayList5.get(i13);
                            int i14 = 0;
                            while (arrayList6 != null && i14 < arrayList6.size()) {
                                n57 n57Var4 = (n57) arrayList6.get(i14);
                                if (n57Var4 != null) {
                                    arrayList2 = arrayList6;
                                    if (n57Var4.j1() == n57Var3.j1()) {
                                        n57Var3.Z = n57Var4.Z;
                                        break;
                                    }
                                } else {
                                    arrayList2 = arrayList6;
                                }
                                i14++;
                                arrayList6 = arrayList2;
                            }
                            arrayList2 = arrayList6;
                            if (n57Var3 != null && n57Var3.k.peer_id.channel_id == 0) {
                                sparseArray.put(n57Var3.j1(), n57Var3);
                                rd7Var.R = Math.min(rd7Var.R, n57Var3.k.date);
                                long j6 = n57Var3.k.random_id;
                                if (j6 != 0) {
                                    xj6Var10.k(j6, n57Var3);
                                }
                            }
                            i13++;
                            arrayList6 = arrayList2;
                        }
                    }
                    if (fcfVar.z(j3)) {
                        fcfVar.g(j3);
                    }
                    if (z2) {
                        j = 0;
                        rd7Var.J(krbVar, null, 0L);
                        if (!i21.a) {
                        }
                        i3 = i + 1;
                        d6aVar = this;
                        j2 = j;
                        l = l2;
                        longSparseIntArray2 = longSparseIntArray;
                        arrayList3 = arrayList4;
                        xj6Var7 = xj6Var;
                        xj6Var8 = xj6Var2;
                        sparseIntArray2 = sparseIntArray;
                        xj6Var9 = xj6Var4;
                    }
                } else {
                    if (z || rd7.H3(arrayList5) > rd7.H3(arrayList6)) {
                        xj6Var11.k(j3, krbVar);
                        xj6Var13.k(j3, arrayList5);
                        for (int i15 = 0; i15 < arrayList6.size(); i15++) {
                            n57 n57Var5 = (n57) arrayList6.get(i15);
                            if (n57Var5 != null && n57Var5.k.peer_id.channel_id == 0) {
                                sparseArray.remove(n57Var5.j1());
                            }
                        }
                        if (arrayList5 != null) {
                            for (int i16 = 0; i16 < arrayList5.size(); i16++) {
                                n57 n57Var6 = (n57) arrayList5.get(i16);
                                int i17 = 0;
                                while (true) {
                                    if (i17 >= arrayList6.size()) {
                                        break;
                                    }
                                    n57 n57Var7 = (n57) arrayList6.get(i17);
                                    if (n57Var7 != null && n57Var7.j1() == n57Var6.j1()) {
                                        n57Var6.Z = n57Var7.Z;
                                        break;
                                    }
                                    i17++;
                                }
                                if (n57Var6 != null && n57Var6.k.peer_id.channel_id == 0) {
                                    sparseArray.put(n57Var6.j1(), n57Var6);
                                    rd7Var.R = Math.min(rd7Var.R, n57Var6.k.date);
                                    long j7 = n57Var6.k.random_id;
                                    if (j7 != 0) {
                                        xj6Var10.k(j7, n57Var6);
                                    }
                                }
                            }
                        }
                        for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                            long j8 = ((n57) arrayList6.get(i18)).k.random_id;
                            if (j8 != 0) {
                                xj6Var10.l(j8);
                            }
                        }
                        if (fcfVar.z(j3)) {
                            fcfVar.g(j3);
                        }
                    }
                    xj6Var4 = xj6Var13;
                }
            }
            j = 0;
            i3 = i + 1;
            d6aVar = this;
            j2 = j;
            l = l2;
            longSparseIntArray2 = longSparseIntArray;
            arrayList3 = arrayList4;
            xj6Var7 = xj6Var;
            xj6Var8 = xj6Var2;
            sparseIntArray2 = sparseIntArray;
            xj6Var9 = xj6Var4;
        }
        LongSparseIntArray longSparseIntArray3 = longSparseIntArray2;
        ArrayList arrayList7 = arrayList3;
        arrayList7.clear();
        int m = xj6Var11.m();
        int i19 = 0;
        while (i19 < m) {
            krb krbVar3 = (krb) xj6Var11.n(i19);
            if (rd7Var.z0.h(krbVar3.id) >= 0) {
                arrayList = arrayList7;
            } else {
                arrayList = arrayList7;
                arrayList.add(krbVar3);
            }
            i19++;
            arrayList7 = arrayList;
        }
        rd7Var.m5(null);
        rd7Var.getNotificationCenter().k(jq7.r, new Object[0]);
        rd7Var.getNotificationsController().O(longSparseIntArray3);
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
                u6a u6aVar = (u6a) this.c;
                TLObject tLObject = (TLObject) this.d;
                lee leeVar = (lee) this.e;
                ku1 ku1Var = (ku1) this.f;
                String str4 = (String) this.h;
                boolean z3 = this.b;
                if (tLObject == null) {
                    sk.n0(ku1Var, str4, false, z3);
                    return;
                }
                if (tLObject instanceof v8d) {
                    q5i.b(false, u6aVar.currentAccount, leeVar, (v8d) tLObject, null, null, null, false, null);
                    return;
                } else if (tLObject instanceof t8d) {
                    q5i.b(false, u6aVar.currentAccount, leeVar, (t8d) tLObject, null, null, null, false, null);
                    return;
                } else {
                    if (tLObject instanceof u8d) {
                        sk.n0(ku1Var, str4, false, z3);
                        return;
                    }
                    return;
                }
            case 1:
                ((CameraController) this.c).lambda$recordVideo$13(this.d, (CameraController.ICameraView) this.e, (File) this.f, this.b, (Runnable) this.h);
                return;
            case 2:
                zj1 zj1Var = (zj1) this.c;
                bvb bvbVar = (bvb) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                Activity activity = (Activity) this.h;
                boolean z4 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                if (bvbVar == null) {
                    twoStepVerificationActivity.B0();
                    twoStepVerificationActivity.finishFragment();
                    if (tLObject2 instanceof xrd) {
                        i4h.u(zj1Var.getContext(), ((xrd) tLObject2).url);
                        if (z4) {
                            zj1Var.I(true);
                        }
                    }
                    zj1Var.K();
                    return;
                }
                if (!"PASSWORD_MISSING".equals(bvbVar.text) && !bvbVar.text.startsWith("PASSWORD_TOO_FRESH_") && !bvbVar.text.startsWith("SESSION_TOO_FRESH_")) {
                    if ("SRP_ID_INVALID".equals(bvbVar.text)) {
                        ConnectionsManager.getInstance(zj1Var.r0).sendRequest(new ywd(), new oj1((Object) zj1Var, (Object) twoStepVerificationActivity, z4, (byte) 0), 8);
                        return;
                    }
                    twoStepVerificationActivity.B0();
                    twoStepVerificationActivity.finishFragment();
                    d41.c0(bvbVar);
                    return;
                }
                twoStepVerificationActivity.B0();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                alertDialog$Builder.a.V = md6.M0(2131751220, null);
                LinearLayout linearLayout = new LinearLayout(activity);
                linearLayout.setPadding(pm.M(24.0f), pm.M(2.0f), pm.M(24.0f), 0);
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                TextView textView = new TextView(activity);
                int i3 = eve.d5;
                fwe.X(textView, i3, null);
                textView.setTextSize(1, 16.0f);
                textView.setGravity((md6.a0 ? 5 : 3) | 48);
                textView.setText(pm.X2(md6.M0(2131742111, null)));
                linearLayout.addView(textView, f2i.o(-1, -2));
                LinearLayout linearLayout2 = new LinearLayout(activity);
                linearLayout2.setOrientation(0);
                linearLayout.addView(linearLayout2, f2i.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                ImageView imageView = new ImageView(activity);
                imageView.setImageResource(R.drawable.list_circle);
                imageView.setPadding(md6.a0 ? pm.M(11.0f) : 0, pm.M(9.0f), md6.a0 ? 0 : pm.M(11.0f), 0);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                fwe.s(imageView, i3, null, mode);
                TextView textView2 = new TextView(activity);
                fwe.X(textView2, i3, null);
                textView2.setTextSize(1, 16.0f);
                textView2.setGravity((md6.a0 ? 5 : 3) | 48);
                textView2.setText(pm.X2(md6.M0(2131751223, null)));
                if (md6.a0) {
                    linearLayout2.addView(textView2, f2i.o(-1, -2));
                    linearLayout2.addView(imageView, f2i.r(-2, -2, 5));
                } else {
                    linearLayout2.addView(imageView, f2i.o(-2, -2));
                    linearLayout2.addView(textView2, f2i.o(-1, -2));
                }
                LinearLayout n = vd4.n(activity, 0);
                linearLayout.addView(n, f2i.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                ImageView imageView2 = new ImageView(activity);
                imageView2.setImageResource(R.drawable.list_circle);
                imageView2.setPadding(md6.a0 ? pm.M(11.0f) : 0, pm.M(9.0f), md6.a0 ? 0 : pm.M(11.0f), 0);
                fwe.s(imageView2, i3, null, mode);
                TextView textView3 = new TextView(activity);
                fwe.X(textView3, i3, null);
                textView3.setTextSize(1, 16.0f);
                textView3.setGravity((md6.a0 ? 5 : 3) | 48);
                textView3.setText(pm.X2(md6.M0(2131751222, null)));
                if (md6.a0) {
                    n.addView(textView3, f2i.o(-1, -2));
                    i = 5;
                    n.addView(imageView2, f2i.r(-2, -2, 5));
                } else {
                    i = 5;
                    n.addView(imageView2, f2i.o(-2, -2));
                    n.addView(textView3, f2i.o(-1, -2));
                }
                if ("PASSWORD_MISSING".equals(bvbVar.text)) {
                    alertDialog$Builder.j(md6.M0(2131751214, null), new nj1(zj1Var));
                    alertDialog$Builder.g(md6.M0(2131752532, null), null);
                } else {
                    TextView textView4 = new TextView(activity);
                    fwe.X(textView4, i3, null);
                    textView4.setTextSize(1, 16.0f);
                    s98.o(textView4, (md6.a0 ? i : 3) | 48, null, 2131751221);
                    linearLayout.addView(textView4, f2i.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                    alertDialog$Builder.g(md6.M0(2131747363, null), null);
                }
                twoStepVerificationActivity.showDialog(alertDialog$Builder.a);
                return;
            case 3:
                ((ku1) this.f).j9((nb2) this.c, this.b, (String) this.h, (w8d[]) this.d, (CharacterStyle) this.e);
                return;
            case 4:
                ku1 ku1Var2 = (ku1) this.f;
                bf bfVar = (bf) this.c;
                boolean[] zArr = (boolean[]) this.d;
                boolean z5 = this.b;
                n57 n57Var = (n57) this.e;
                hdd hddVar = (hdd) this.h;
                try {
                    bfVar.dismiss();
                } catch (Throwable unused) {
                }
                if (zArr[0]) {
                    return;
                }
                if (z5) {
                    ku1Var2.createArticleViewer(false).L(n57Var, hddVar, null, null);
                    return;
                }
                try {
                    pm.v2(n57Var, ku1Var2.getParentActivity(), ku1Var2.Na, false);
                    return;
                } catch (Exception e) {
                    xc4.g(e, true);
                    ku1Var2.L4(n57Var);
                    return;
                }
            case 5:
                kf1 kf1Var = (kf1) this.c;
                b4e b4eVar = (b4e) this.e;
                TLObject tLObject3 = (TLObject) this.d;
                wad wadVar = (wad) this.f;
                boolean z6 = this.b;
                bvb bvbVar2 = (bvb) this.h;
                l92 l92Var = (l92) kf1Var.b;
                m92 m92Var = l92Var.l3;
                m92Var.T.remove(b4eVar.username);
                if (dja.b(xfb.b, tLObject3)) {
                    l92Var.I1(wadVar, !z6, false);
                } else if (bvbVar2 == null || !"USERNAMES_ACTIVE_TOO_MUCH".equals(bvbVar2.text)) {
                    l92Var.I1(wadVar, z6, true);
                    m92Var.h0();
                } else {
                    pm.h3(new xa7((Object) kf1Var, (Object) wadVar, z6, (byte) 14));
                }
                m92Var.getMessagesController().N5(wadVar.username, m92Var.b0, wadVar.active);
                return;
            case 6:
                wu2 wu2Var = (wu2) this.c;
                boolean z7 = this.b;
                ArrayList arrayList = (ArrayList) this.d;
                HashMap hashMap = (HashMap) this.e;
                HashMap hashMap2 = (HashMap) this.f;
                ArrayList arrayList2 = (ArrayList) this.h;
                if (z7) {
                    int size = arrayList.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        w8d b22 = wu2Var.getMessagesController().b2(Long.valueOf(((ppb) arrayList.get(i4)).user_id));
                        if (b22 != null && !TextUtils.isEmpty(b22.phone)) {
                            String str5 = b22.phone;
                            tu2 tu2Var = (tu2) hashMap.get(str5.substring(Math.max(0, str5.length() - 7)));
                            if (tu2Var == null) {
                                String a = tu2.a(b22.first_name, b22.last_name);
                                ArrayList arrayList3 = (ArrayList) hashMap2.get(a);
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                    hashMap2.put(a, arrayList3);
                                    arrayList2.add(a);
                                }
                                arrayList3.add(b22);
                            } else if (tu2Var.m == null) {
                                tu2Var.m = b22;
                            }
                        }
                    }
                }
                Collator u = wu2.u();
                Iterator it = hashMap2.values().iterator();
                while (it.hasNext()) {
                    Collections.sort((ArrayList) it.next(), new zo0(u, (byte) 3));
                }
                Collections.sort(arrayList2, new zo0(u, (byte) 4));
                pm.h3(new iu2(wu2Var, arrayList2, hashMap, hashMap2));
                return;
            case 7:
                o03 o03Var = (o03) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                e61 e61Var = (e61) this.e;
                boolean z8 = this.b;
                HashSet hashSet = (HashSet) this.f;
                bvb bvbVar3 = (bvb) this.h;
                if (!(tLObject4 instanceof k8d)) {
                    if (!(tLObject4 instanceof hsd)) {
                        if (bvbVar3 != null) {
                            qm8.v(o03Var.H, o03Var.K0, bvbVar3, false);
                            return;
                        }
                        return;
                    }
                    hsd hsdVar = (hsd) tLObject4;
                    rd7.w1(o03Var.a).o4(hsdVar.users, false);
                    rd7.w1(o03Var.a).h4(hsdVar.chats, false);
                    if (LaunchActivity.N1 == null) {
                        o03Var.W1 = false;
                        e61Var.setLoading(false);
                        return;
                    }
                    k0c k0cVar = new k0c();
                    lwb lwbVar = hsdVar.call;
                    k0cVar.id = lwbVar.id;
                    k0cVar.access_hash = lwbVar.access_hash;
                    o03Var.dismiss();
                    efi.g(LaunchActivity.N1, o03Var.a, k0cVar, z8, hsdVar.call, hashSet);
                    return;
                }
                k8d k8dVar = (k8d) tLObject4;
                rd7.w1(o03Var.a).o4(k8dVar.users, false);
                rd7.w1(o03Var.a).h4(k8dVar.chats, false);
                ArrayList z0 = rd7.z0(k8dVar, m4d.class);
                int size2 = z0.size();
                int i5 = 0;
                lwb lwbVar2 = null;
                while (i5 < size2) {
                    Object obj = z0.get(i5);
                    i5++;
                    lwbVar2 = ((m4d) obj).call;
                }
                Utilities.d.b(new mu2((Object) o03Var, (Object) k8dVar, (byte) 10));
                if (lwbVar2 == null || LaunchActivity.N1 == null) {
                    o03Var.W1 = false;
                    e61Var.setLoading(false);
                    return;
                }
                k0c k0cVar2 = new k0c();
                k0cVar2.id = lwbVar2.id;
                k0cVar2.access_hash = lwbVar2.access_hash;
                o03Var.dismiss();
                efi.g(LaunchActivity.N1, o03Var.a, k0cVar2, z8, lwbVar2, hashSet);
                return;
            case 8:
                ((d24) this.c).H((lp4) this.e, (TLObject) this.d, (uzc) this.f, (dsb) this.h, this.b, true);
                return;
            case 9:
                dc4 dc4Var = (dc4) this.c;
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
                    if (dc4Var.X0) {
                        try {
                            GZIPInputStream gZIPInputStream = new GZIPInputStream(new FileInputStream(file5));
                            sc4.q(gZIPInputStream, dc4Var.H0);
                            gZIPInputStream.close();
                            file5.delete();
                            file = dc4Var.H0;
                            z = false;
                            try {
                                dc4Var.X0 = false;
                            } catch (ZipException unused2) {
                                file5 = file;
                                dc4Var.X0 = z;
                                if (dc4Var.X0) {
                                }
                            } catch (Throwable th) {
                                th = th;
                                Typeface typeface = pm.a;
                                xc4.g(th, !((th instanceof FileNotFoundException) || (th instanceof EOFException)));
                                if (i21.a) {
                                    xc4.d("unable to ungzip temp = " + file5 + " to final = " + dc4Var.I0);
                                }
                                file5 = file;
                                if (dc4Var.X0) {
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
                    if (dc4Var.X0) {
                        Utilities.d.b(new tb4(dc4Var, b));
                        return;
                    }
                    if (dc4Var.o0 instanceof i1d) {
                        try {
                            renameTo = pm.E(file5, dc4Var.I0);
                        } catch (Exception e2) {
                            xc4.g(e2, true);
                            z2 = false;
                            if (!z2) {
                                try {
                                    z2 = pm.E(file5, dc4Var.I0);
                                    if (z2) {
                                    }
                                } catch (Throwable th3) {
                                    xc4.g(th3, true);
                                }
                            }
                            if (z2) {
                            }
                            Utilities.d.b(new yb4(dc4Var, z9, b2));
                            return;
                        }
                    } else {
                        try {
                            if (dc4Var.Z0 != null) {
                                synchronized (dc4.j1) {
                                    try {
                                        dc4Var.I0 = new File(dc4Var.Q0, dc4Var.s);
                                        int i6 = 1;
                                        while (dc4Var.I0.exists()) {
                                            int lastIndexOf = dc4Var.s.lastIndexOf(46);
                                            dc4Var.I0 = new File(dc4Var.Q0, lastIndexOf > 0 ? dc4Var.s.substring(0, lastIndexOf) + " (" + i6 + ")" + dc4Var.s.substring(lastIndexOf) : dc4Var.s + " (" + i6 + ")");
                                            i6++;
                                        }
                                    } finally {
                                    }
                                }
                            }
                            renameTo = file5.renameTo(dc4Var.I0);
                        } catch (Exception e3) {
                            xc4.g(e3, true);
                            z2 = false;
                            if (!z2) {
                            }
                            if (z2) {
                            }
                            Utilities.d.b(new yb4(dc4Var, z9, b2));
                            return;
                        }
                    }
                    z2 = renameTo;
                    if (!z2 && dc4Var.l0 == 3) {
                        z2 = pm.E(file5, dc4Var.I0);
                        if (z2) {
                            dc4Var.I0.delete();
                        }
                    }
                    if (z2) {
                        dc4Var.L0 = true;
                        if (dc4Var.Z0 != null && dc4Var.I0.exists()) {
                            qc4 qc4Var = dc4Var.f0;
                            dz dzVar = dc4Var.Z0;
                            File file6 = dc4Var.I0;
                            fd4 fd4Var = qc4Var.e.d;
                            long j = dzVar.b;
                            int i7 = dzVar.c;
                            byte b3 = dzVar.d;
                            String file7 = file6 != null ? file6.toString() : null;
                            fd4Var.getClass();
                            fd4Var.i(new cd4(fd4Var, j, i7, b3, file7, 0));
                        }
                    } else {
                        if (i21.a) {
                            xc4.d("unable to rename temp = " + file5 + " to final = " + dc4Var.I0 + " retry = " + dc4Var.l0);
                        }
                        int i8 = dc4Var.l0 + 1;
                        dc4Var.l0 = i8;
                        if (i8 < 3) {
                            dc4Var.X = (byte) 1;
                            Utilities.d.c(new yb4(dc4Var, z9, (byte) 0), 200L);
                            return;
                        } else {
                            dc4Var.I0 = file5;
                            dc4Var.L0 = false;
                        }
                    }
                }
                Utilities.d.b(new yb4(dc4Var, z9, b2));
                return;
            case 10:
                m17 m17Var = (m17) this.c;
                Pair pair = (Pair) this.d;
                m17Var.b.i.w(((Integer) pair.first).intValue(), (c17) pair.second, (sb6) this.e, (tu6) this.f, (IOException) this.h, this.b);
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
                ave aveVar = (ave) this.f;
                if (!TextUtils.equals(str6, str7) && (!z10 || !hashSet2.contains(str6))) {
                    b2 = 0;
                }
                c8Var.setRightIcon(b2 != 0 ? R.drawable.news_menu_check : 0);
                if (b2 != 0 && c8Var.getRightIcon() != null) {
                    c8Var.getRightIcon().setColorFilter(new PorterDuffColorFilter(eve.u0(eve.A6, aveVar), PorterDuff.Mode.SRC_IN));
                }
                c8Var.setPadding(pm.M(16.0f), 0, pm.M(15.0f), 0);
                return;
            case 13:
                m7g m7gVar = (m7g) this.c;
                x76 x76Var = (x76) this.d;
                boolean z11 = this.b;
                String str8 = (String) this.h;
                w8d[] w8dVarArr = (w8d[]) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                if (((e) m7gVar.b).getParentActivity() != null) {
                    uv5 L = uv5.L((e) m7gVar.b, x76Var);
                    fu9 L2 = m7gVar.L(L);
                    if (z11 && m7gVar.s().r4.D0.f) {
                        str = null;
                        r13 = 0;
                        L.b(R.drawable.ic_gram, md6.M0(2131742340, null), new no7(m7gVar, str8, 0 == true ? 1 : 0), false);
                    } else {
                        str = null;
                        r13 = 0;
                    }
                    L.b(R.drawable.msg_copy, md6.M0(2131742496, str), new mo7(m7gVar, L2, str8, b2), r13);
                    if (z11) {
                        L.b(R.drawable.msg_search, md6.M0(2131742210, str), new no7(m7gVar, str8, b2), r13);
                        L.k();
                        if (w8dVarArr[r13] != null) {
                            L.j(((e) m7gVar.b).getCurrentAccount(), w8dVarArr[r13].id, new kd7(m7gVar, w8dVarArr, (byte) 28));
                        } else {
                            L.p(13, -1, md6.M0(2131742543, null));
                        }
                    }
                    m7gVar.j0(L2, L, x76Var, characterStyle, null);
                    return;
                }
                return;
            case 14:
                bta btaVar = (bta) this.c;
                bvb bvbVar4 = (bvb) this.e;
                w75 w75Var = (w75) this.f;
                TwoStepVerificationActivity twoStepVerificationActivity2 = (TwoStepVerificationActivity) this.h;
                boolean z12 = this.b;
                TLObject tLObject5 = (TLObject) this.d;
                long j2 = btaVar.R1;
                if (btaVar.getContext() != null) {
                    if (bvbVar4 != null && w75Var != null && bvbVar4.text.startsWith("TMP_PASSWORD")) {
                        w75Var.a(Boolean.TRUE);
                        return;
                    }
                    if (w75Var != null) {
                        w75Var.a(Boolean.FALSE);
                    }
                    if (bvbVar4 != null) {
                        btaVar.Q1(bvbVar4, twoStepVerificationActivity2, z12);
                        return;
                    }
                    if (twoStepVerificationActivity2 != null) {
                        twoStepVerificationActivity2.B0();
                        twoStepVerificationActivity2.finishFragment();
                    }
                    if (tLObject5 instanceof rrd) {
                        i4h.w(btaVar.getContext(), ((rrd) tLObject5).url, false);
                        return;
                    }
                    if (!dja.b(xfb.b, tLObject5)) {
                        if (dja.b(xfb.a, tLObject5)) {
                            d41.d0("NULL_ERROR");
                            return;
                        }
                        return;
                    }
                    kxc B1 = btaVar.B1();
                    c F = c.F(btaVar.a);
                    if (B1 != null) {
                        str2 = B1.gift_address;
                        str3 = B1.slug;
                    } else {
                        str2 = null;
                        str3 = null;
                    }
                    v45 v45Var = F.C;
                    pm.r(v45Var);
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
                        pm.i3(v45Var, jArr[i9]);
                    }
                    long e4 = yhf.h(btaVar.a).e();
                    nva.v(btaVar.a, false).M(e4);
                    if (j2 != 0 && j2 != e4) {
                        nva.v(btaVar.a, false).M(j2);
                    }
                    if (B1 != null && !TextUtils.isEmpty(B1.slug)) {
                        ww7.z(btaVar.a, B1.slug, true, null);
                        pm.h3(new y9a((Object) new hja((byte) 4), (Object) vci.b(B1), (Object) md6.M0(2131749979, null), (byte) 17));
                    }
                    btaVar.dismiss();
                    return;
                }
                return;
            default:
                t1g t1gVar = (t1g) this.c;
                int[] iArr = (int[]) this.d;
                int[] iArr2 = (int[]) this.e;
                int[] iArr3 = (int[]) this.f;
                int[] iArr4 = (int[]) this.h;
                boolean z13 = this.b;
                lp3 lp3Var = s3g.a;
                int i10 = 0;
                while (true) {
                    int i11 = jq7.J4;
                    if (i10 >= 288) {
                        int i12 = 0;
                        while (i12 < 288) {
                            for (int i13 = i2; i13 < 288; i13++) {
                                iArr4[i13] = iArr3[(i13 * jq7.K4) + i12];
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
                                iArr3[(i14 * jq7.K4) + i12] = s3g.b[i15];
                                i14++;
                                i11 = jq7.J4;
                                i2 = 0;
                            }
                            i12++;
                            i11 = jq7.J4;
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
                                    int i22 = ((255 - i21) * max2) / jq7.d4;
                                    int i23 = i21 + i22;
                                    int i24 = ((i20 >> 16) & jq7.d4) * i21;
                                    int i25 = i22 * jq7.d4;
                                    c = c2;
                                    i20 = ((((i20 & jq7.d4) * i21) + i25) / i23) | (i23 << 24) | (((i24 + i25) / i23) << 16) | ((((((i20 >> 8) & jq7.d4) * i21) + i25) / i23) << 8);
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
                                Bitmap createBitmap = Bitmap.createBitmap(iArr2, jq7.K4, jq7.K4, Bitmap.Config.ARGB_8888);
                                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 128, 128, true);
                                Bitmap extractAlpha = createScaledBitmap.extractAlpha();
                                bitmap = Bitmap.createBitmap(jq7.F2, jq7.F2, Bitmap.Config.ALPHA_8);
                                Paint paint = new Paint(1);
                                paint.setMaskFilter(new BlurMaskFilter(5.0f, BlurMaskFilter.Blur.NORMAL));
                                new Canvas(bitmap).drawBitmap(extractAlpha, 24.0f, 24.0f, paint);
                                createBitmap.recycle();
                                createScaledBitmap.recycle();
                                extractAlpha.recycle();
                                pm.h3(new gmf(t1gVar, iArr2, bitmap, (byte) 20));
                                return;
                            }
                        }
                        bitmap = null;
                        pm.h3(new gmf(t1gVar, iArr2, bitmap, (byte) 20));
                        return;
                    }
                    int i28 = i10 * jq7.K4;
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

    public /* synthetic */ d6a(kf1 kf1Var, b4e b4eVar, TLObject tLObject, wad wadVar, boolean z, bvb bvbVar) {
        this.a = (byte) 5;
        this.c = kf1Var;
        this.e = b4eVar;
        this.d = tLObject;
        this.f = wadVar;
        this.b = z;
        this.h = bvbVar;
    }

    public /* synthetic */ d6a(ku1 ku1Var, bf bfVar, boolean[] zArr, boolean z, n57 n57Var, hdd hddVar) {
        this.a = (byte) 4;
        this.f = ku1Var;
        this.c = bfVar;
        this.d = zArr;
        this.b = z;
        this.e = n57Var;
        this.h = hddVar;
    }

    public /* synthetic */ d6a(ku1 ku1Var, nb2 nb2Var, boolean z, String str, w8d[] w8dVarArr, CharacterStyle characterStyle) {
        this.a = (byte) 3;
        this.f = ku1Var;
        this.c = nb2Var;
        this.b = z;
        this.h = str;
        this.d = w8dVarArr;
        this.e = characterStyle;
    }

    public /* synthetic */ d6a(wu2 wu2Var, boolean z, ArrayList arrayList, HashMap hashMap, HashMap hashMap2, ArrayList arrayList2) {
        this.a = (byte) 6;
        this.c = wu2Var;
        this.b = z;
        this.d = arrayList;
        this.e = hashMap;
        this.f = hashMap2;
        this.h = arrayList2;
    }

    public /* synthetic */ d6a(o03 o03Var, TLObject tLObject, e61 e61Var, boolean z, HashSet hashSet, bvb bvbVar) {
        this.a = (byte) 7;
        this.c = o03Var;
        this.d = tLObject;
        this.e = e61Var;
        this.b = z;
        this.f = hashSet;
        this.h = bvbVar;
    }

    public /* synthetic */ d6a(byte b, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, boolean z) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = z;
        this.h = obj5;
    }

    public /* synthetic */ d6a(m7g m7gVar, x76 x76Var, boolean z, String str, w8d[] w8dVarArr, CharacterStyle characterStyle) {
        this.a = (byte) 13;
        this.c = m7gVar;
        this.d = x76Var;
        this.b = z;
        this.h = str;
        this.e = w8dVarArr;
        this.f = characterStyle;
    }

    public /* synthetic */ d6a(KeyEvent.Callback callback, bvb bvbVar, Object obj, Object obj2, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.c = callback;
        this.e = bvbVar;
        this.f = obj;
        this.h = obj2;
        this.b = z;
        this.d = tLObject;
    }

    public /* synthetic */ d6a(Object obj, Object obj2, Object obj3, Object obj4, Serializable serializable, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = serializable;
        this.b = z;
    }

    public /* synthetic */ d6a(String str, String str2, boolean z, HashSet hashSet, c8 c8Var, ave aveVar) {
        this.a = (byte) 12;
        this.h = str;
        this.c = str2;
        this.b = z;
        this.d = hashSet;
        this.e = c8Var;
        this.f = aveVar;
    }
}
