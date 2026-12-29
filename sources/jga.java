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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class jga implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ jga(u54 u54Var, tt4 tt4Var, TLObject tLObject, TLRPC.StickerSet stickerSet, TLRPC.Document document, boolean z) {
        this.a = (byte) 8;
        this.c = u54Var;
        this.e = tt4Var;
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
        sp6 sp6Var;
        sp6 sp6Var2;
        SparseIntArray sparseIntArray;
        sp6 sp6Var3;
        boolean z;
        int i;
        sp6 sp6Var4;
        ArrayList arrayList2;
        int i2;
        sp6 sp6Var5;
        long j;
        sp6 sp6Var6;
        jga jgaVar = this;
        mk7 mk7Var = (mk7) jgaVar.c;
        zdd zddVar = (zdd) jgaVar.d;
        sp6 sp6Var7 = (sp6) jgaVar.e;
        sp6 sp6Var8 = (sp6) jgaVar.f;
        LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) jgaVar.h;
        ArrayList arrayList3 = mk7Var.y;
        SparseIntArray sparseIntArray2 = mk7Var.X1;
        sp6 sp6Var9 = mk7Var.X;
        sp6 sp6Var10 = mk7Var.Y;
        SparseArray sparseArray = mk7Var.a0;
        x3f x3fVar = mk7Var.o4;
        sp6 sp6Var11 = mk7Var.W;
        Long l = 0L;
        long j2 = 0;
        mk7Var.o4(zddVar.users, true);
        mk7Var.h4(zddVar.chats, true);
        int i3 = 0;
        while (i3 < sp6Var7.m()) {
            Long l2 = l;
            long j3 = sp6Var7.j(i3);
            if (z21.a) {
                longSparseIntArray = longSparseIntArray2;
                ug4.b("processDialogsUpdate " + j3);
            } else {
                longSparseIntArray = longSparseIntArray2;
            }
            g0c g0cVar = (g0c) sp6Var7.n(i3);
            g0c g0cVar2 = (g0c) sp6Var11.f(j3);
            ArrayList arrayList4 = arrayList3;
            ArrayList arrayList5 = (ArrayList) sp6Var8.f(g0cVar.id);
            boolean z2 = jgaVar.b;
            if (g0cVar2 == null) {
                if (z21.a) {
                    ug4.b("processDialogsUpdate dialog null");
                }
                sp6Var = sp6Var7;
                sparseIntArray2.put(g0cVar.folder_id, sparseIntArray2.get(g0cVar.folder_id, 0) + 1);
                sp6Var11.k(j3, g0cVar);
                sp6Var9.k(j3, arrayList5);
                if (arrayList5 == null || arrayList5.size() <= 0) {
                    sp6Var2 = sp6Var8;
                    if (z2) {
                        mk7Var.J(g0cVar, null, j2);
                    }
                    if (z21.a) {
                        ug4.b("processDialogsUpdate new message is null");
                    }
                } else {
                    int i4 = 0;
                    while (i4 < arrayList5.size()) {
                        dc7 dc7Var = (dc7) arrayList5.get(i4);
                        if (dc7Var != null) {
                            sp6Var6 = sp6Var8;
                            if (dc7Var.k.peer_id.channel_id == j2) {
                                sparseArray.put(dc7Var.j1(), dc7Var);
                                mk7Var.R = Math.min(mk7Var.R, dc7Var.k.date);
                                long j4 = dc7Var.k.random_id;
                                if (j4 != j2) {
                                    sp6Var10.k(j4, dc7Var);
                                }
                            }
                        } else {
                            sp6Var6 = sp6Var8;
                        }
                        i4++;
                        sp6Var8 = sp6Var6;
                    }
                    sp6Var2 = sp6Var8;
                    if (z21.a) {
                        ug4.b("processDialogsUpdate new message not null");
                    }
                }
                if (x3fVar.z(j3)) {
                    x3fVar.g(j3);
                }
                sparseIntArray = sparseIntArray2;
                sp6Var4 = sp6Var9;
                i = i3;
            } else {
                sp6Var = sp6Var7;
                sp6Var2 = sp6Var8;
                if (z21.a) {
                    ug4.b("processDialogsUpdate dialog not null");
                }
                g0cVar2.unread_count = g0cVar.unread_count;
                int i5 = g0cVar2.unread_mentions_count;
                int i6 = g0cVar.unread_mentions_count;
                sparseIntArray = sparseIntArray2;
                if (i5 != i6) {
                    g0cVar2.unread_mentions_count = i6;
                    sp6 sp6Var12 = sp6Var9;
                    if (mk7Var.s0.contains(Long.valueOf(g0cVar2.id))) {
                        sp6Var3 = sp6Var12;
                        mk7Var.getNotificationCenter().k(ex7.g1, Long.valueOf(g0cVar2.id), l2, Integer.valueOf(g0cVar2.unread_mentions_count));
                    } else {
                        sp6Var3 = sp6Var12;
                    }
                } else {
                    sp6Var3 = sp6Var9;
                }
                int i7 = g0cVar2.unread_reactions_count;
                int i8 = g0cVar.unread_reactions_count;
                if (i7 != i8) {
                    g0cVar2.unread_reactions_count = i8;
                    mk7Var.getNotificationCenter().k(ex7.h5, Long.valueOf(g0cVar2.id), l2, Integer.valueOf(g0cVar2.unread_reactions_count), null);
                }
                int i9 = g0cVar2.unread_poll_votes_count;
                int i10 = g0cVar.unread_poll_votes_count;
                if (i9 != i10) {
                    g0cVar2.unread_poll_votes_count = i10;
                    mk7Var.getNotificationCenter().k(ex7.i5, Long.valueOf(g0cVar2.id), l2, Integer.valueOf(g0cVar2.unread_poll_votes_count), null);
                }
                sp6 sp6Var13 = sp6Var3;
                ArrayList arrayList6 = (ArrayList) sp6Var13.f(j3);
                for (int i11 = 0; arrayList6 != null && i11 < arrayList6.size(); i11++) {
                    if (arrayList6.get(i11) != null && ((dc7) arrayList6.get(i11)).Z) {
                        z = true;
                        break;
                    }
                }
                z = false;
                if (z21.a) {
                    i = i3;
                    StringBuilder sb = new StringBuilder("processDialogsUpdate oldMsgs (count = ");
                    sb.append(arrayList6 == null ? "null" : Integer.valueOf(arrayList6.size()));
                    sb.append(") old top_message = ");
                    sb.append(g0cVar2.top_message);
                    sb.append(" new top_message = ");
                    sb.append(g0cVar.top_message);
                    sb.append("  unread_count =");
                    sb.append(g0cVar2.unread_count);
                    sb.append(" fromCache=");
                    sb.append(z2);
                    ug4.b(sb.toString());
                    ug4.b("processDialogsUpdate oldMsgDeleted " + z);
                } else {
                    i = i3;
                }
                if (arrayList6 == null || g0cVar2.top_message > 0) {
                    if (!z && g0cVar.top_message <= g0cVar2.top_message) {
                        if ((arrayList6 == null) == (arrayList5 == null) && (arrayList6 == null || arrayList5 == null || arrayList6.size() == arrayList5.size())) {
                            sp6Var4 = sp6Var13;
                            if (z2 && arrayList5 == null) {
                                j = 0;
                                mk7Var.J(g0cVar, null, 0L);
                                if (!z21.a) {
                                    ug4.b("processDialogsUpdate new messages are null");
                                }
                                i3 = i + 1;
                                jgaVar = this;
                                j2 = j;
                                l = l2;
                                longSparseIntArray2 = longSparseIntArray;
                                arrayList3 = arrayList4;
                                sp6Var7 = sp6Var;
                                sp6Var8 = sp6Var2;
                                sparseIntArray2 = sparseIntArray;
                                sp6Var9 = sp6Var4;
                            }
                        }
                    }
                    sp6Var11.k(j3, g0cVar);
                    sp6Var13.k(j3, arrayList5);
                    int i12 = 0;
                    while (arrayList6 != null && i12 < arrayList6.size()) {
                        dc7 dc7Var2 = (dc7) arrayList6.get(i12);
                        if (dc7Var2 != null) {
                            i2 = i12;
                            sp6Var5 = sp6Var13;
                            if (dc7Var2.k.peer_id.channel_id == 0) {
                                sparseArray.remove(dc7Var2.j1());
                                long j5 = dc7Var2.k.random_id;
                                if (j5 != 0) {
                                    sp6Var10.l(j5);
                                }
                            }
                        } else {
                            i2 = i12;
                            sp6Var5 = sp6Var13;
                        }
                        i12 = i2 + 1;
                        sp6Var13 = sp6Var5;
                    }
                    sp6Var4 = sp6Var13;
                    if (arrayList5 != null) {
                        int i13 = 0;
                        while (i13 < arrayList5.size()) {
                            dc7 dc7Var3 = (dc7) arrayList5.get(i13);
                            int i14 = 0;
                            while (arrayList6 != null && i14 < arrayList6.size()) {
                                dc7 dc7Var4 = (dc7) arrayList6.get(i14);
                                if (dc7Var4 != null) {
                                    arrayList2 = arrayList6;
                                    if (dc7Var4.j1() == dc7Var3.j1()) {
                                        dc7Var3.Z = dc7Var4.Z;
                                        break;
                                    }
                                } else {
                                    arrayList2 = arrayList6;
                                }
                                i14++;
                                arrayList6 = arrayList2;
                            }
                            arrayList2 = arrayList6;
                            if (dc7Var3 != null && dc7Var3.k.peer_id.channel_id == 0) {
                                sparseArray.put(dc7Var3.j1(), dc7Var3);
                                mk7Var.R = Math.min(mk7Var.R, dc7Var3.k.date);
                                long j6 = dc7Var3.k.random_id;
                                if (j6 != 0) {
                                    sp6Var10.k(j6, dc7Var3);
                                }
                            }
                            i13++;
                            arrayList6 = arrayList2;
                        }
                    }
                    if (x3fVar.z(j3)) {
                        x3fVar.g(j3);
                    }
                    if (z2) {
                        j = 0;
                        mk7Var.J(g0cVar, null, 0L);
                        if (!z21.a) {
                        }
                        i3 = i + 1;
                        jgaVar = this;
                        j2 = j;
                        l = l2;
                        longSparseIntArray2 = longSparseIntArray;
                        arrayList3 = arrayList4;
                        sp6Var7 = sp6Var;
                        sp6Var8 = sp6Var2;
                        sparseIntArray2 = sparseIntArray;
                        sp6Var9 = sp6Var4;
                    }
                } else {
                    if (z || mk7.H3(arrayList5) > mk7.H3(arrayList6)) {
                        sp6Var11.k(j3, g0cVar);
                        sp6Var13.k(j3, arrayList5);
                        for (int i15 = 0; i15 < arrayList6.size(); i15++) {
                            dc7 dc7Var5 = (dc7) arrayList6.get(i15);
                            if (dc7Var5 != null && dc7Var5.k.peer_id.channel_id == 0) {
                                sparseArray.remove(dc7Var5.j1());
                            }
                        }
                        if (arrayList5 != null) {
                            for (int i16 = 0; i16 < arrayList5.size(); i16++) {
                                dc7 dc7Var6 = (dc7) arrayList5.get(i16);
                                int i17 = 0;
                                while (true) {
                                    if (i17 >= arrayList6.size()) {
                                        break;
                                    }
                                    dc7 dc7Var7 = (dc7) arrayList6.get(i17);
                                    if (dc7Var7 != null && dc7Var7.j1() == dc7Var6.j1()) {
                                        dc7Var6.Z = dc7Var7.Z;
                                        break;
                                    }
                                    i17++;
                                }
                                if (dc7Var6 != null && dc7Var6.k.peer_id.channel_id == 0) {
                                    sparseArray.put(dc7Var6.j1(), dc7Var6);
                                    mk7Var.R = Math.min(mk7Var.R, dc7Var6.k.date);
                                    long j7 = dc7Var6.k.random_id;
                                    if (j7 != 0) {
                                        sp6Var10.k(j7, dc7Var6);
                                    }
                                }
                            }
                        }
                        for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                            long j8 = ((dc7) arrayList6.get(i18)).k.random_id;
                            if (j8 != 0) {
                                sp6Var10.l(j8);
                            }
                        }
                        if (x3fVar.z(j3)) {
                            x3fVar.g(j3);
                        }
                    }
                    sp6Var4 = sp6Var13;
                }
            }
            j = 0;
            i3 = i + 1;
            jgaVar = this;
            j2 = j;
            l = l2;
            longSparseIntArray2 = longSparseIntArray;
            arrayList3 = arrayList4;
            sp6Var7 = sp6Var;
            sp6Var8 = sp6Var2;
            sparseIntArray2 = sparseIntArray;
            sp6Var9 = sp6Var4;
        }
        LongSparseIntArray longSparseIntArray3 = longSparseIntArray2;
        ArrayList arrayList7 = arrayList3;
        arrayList7.clear();
        int m = sp6Var11.m();
        int i19 = 0;
        while (i19 < m) {
            g0c g0cVar3 = (g0c) sp6Var11.n(i19);
            if (mk7Var.z0.h(g0cVar3.id) >= 0) {
                arrayList = arrayList7;
            } else {
                arrayList = arrayList7;
                arrayList.add(g0cVar3);
            }
            i19++;
            arrayList7 = arrayList;
        }
        mk7Var.m5(null);
        mk7Var.getNotificationCenter().k(ex7.r, new Object[0]);
        mk7Var.getNotificationsController().J(longSparseIntArray3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:180:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x04bd  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x04c9 A[Catch: all -> 0x04cf, TRY_LEAVE, TryCatch #9 {all -> 0x04cf, blocks: (B:189:0x04c1, B:191:0x04c9), top: B:188:0x04c1 }] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x04d5  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x051b  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x055c  */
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
                oha ohaVar = (oha) this.c;
                TLObject tLObject = (TLObject) this.d;
                e5e e5eVar = (e5e) this.e;
                yv1 yv1Var = (yv1) this.f;
                String str4 = (String) this.h;
                boolean z3 = this.b;
                if (tLObject == null) {
                    qk.n0(yv1Var, str4, false, z3);
                    return;
                }
                if (tLObject instanceof j2d) {
                    n08.b(false, ohaVar.currentAccount, e5eVar, (j2d) tLObject, null, null, null, false, null);
                    return;
                } else if (tLObject instanceof h2d) {
                    n08.b(false, ohaVar.currentAccount, e5eVar, (h2d) tLObject, null, null, null, false, null);
                    return;
                } else {
                    if (tLObject instanceof i2d) {
                        qk.n0(yv1Var, str4, false, z3);
                        return;
                    }
                    return;
                }
            case 1:
                ((CameraController) this.c).lambda$recordVideo$13(this.d, (CameraController.ICameraView) this.e, (File) this.f, this.b, (Runnable) this.h);
                return;
            case 2:
                zk1 zk1Var = (zk1) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                Activity activity = (Activity) this.h;
                boolean z4 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error == null) {
                    twoStepVerificationActivity.B0();
                    twoStepVerificationActivity.finishFragment();
                    if (tLObject2 instanceof zid) {
                        f21.u(zk1Var.getContext(), ((zid) tLObject2).url);
                        if (z4) {
                            zk1Var.I(true);
                        }
                    }
                    zk1Var.K();
                    return;
                }
                if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                    if ("SRP_ID_INVALID".equals(tL_error.text)) {
                        ConnectionsManager.getInstance(zk1Var.r0).sendRequest(new rnd(), new mk1((Object) zk1Var, (Object) twoStepVerificationActivity, z4, (byte) 0), 8);
                        return;
                    }
                    twoStepVerificationActivity.B0();
                    twoStepVerificationActivity.finishFragment();
                    v41.e0(tL_error);
                    return;
                }
                twoStepVerificationActivity.B0();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                alertDialog$Builder.a.V = fj6.M0(2131751220, null);
                LinearLayout linearLayout = new LinearLayout(activity);
                linearLayout.setPadding(nm.M(24.0f), nm.M(2.0f), nm.M(24.0f), 0);
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                TextView textView = new TextView(activity);
                int i3 = yle.d5;
                ane.X(textView, i3, null);
                textView.setTextSize(1, 16.0f);
                textView.setGravity((fj6.a0 ? 5 : 3) | 48);
                textView.setText(nm.X2(fj6.M0(2131742175, null)));
                linearLayout.addView(textView, euh.o(-1, -2));
                LinearLayout linearLayout2 = new LinearLayout(activity);
                linearLayout2.setOrientation(0);
                linearLayout.addView(linearLayout2, euh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                ImageView imageView = new ImageView(activity);
                imageView.setImageResource(R.drawable.list_circle);
                imageView.setPadding(fj6.a0 ? nm.M(11.0f) : 0, nm.M(9.0f), fj6.a0 ? 0 : nm.M(11.0f), 0);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                ane.s(imageView, i3, null, mode);
                TextView textView2 = new TextView(activity);
                ane.X(textView2, i3, null);
                textView2.setTextSize(1, 16.0f);
                textView2.setGravity((fj6.a0 ? 5 : 3) | 48);
                textView2.setText(nm.X2(fj6.M0(2131751223, null)));
                if (fj6.a0) {
                    linearLayout2.addView(textView2, euh.o(-1, -2));
                    linearLayout2.addView(imageView, euh.r(-2, -2, 5));
                } else {
                    linearLayout2.addView(imageView, euh.o(-2, -2));
                    linearLayout2.addView(textView2, euh.o(-1, -2));
                }
                LinearLayout m = sh4.m(activity, 0);
                linearLayout.addView(m, euh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                ImageView imageView2 = new ImageView(activity);
                imageView2.setImageResource(R.drawable.list_circle);
                imageView2.setPadding(fj6.a0 ? nm.M(11.0f) : 0, nm.M(9.0f), fj6.a0 ? 0 : nm.M(11.0f), 0);
                ane.s(imageView2, i3, null, mode);
                TextView textView3 = new TextView(activity);
                ane.X(textView3, i3, null);
                textView3.setTextSize(1, 16.0f);
                textView3.setGravity((fj6.a0 ? 5 : 3) | 48);
                textView3.setText(nm.X2(fj6.M0(2131751222, null)));
                if (fj6.a0) {
                    m.addView(textView3, euh.o(-1, -2));
                    i = 5;
                    m.addView(imageView2, euh.r(-2, -2, 5));
                } else {
                    i = 5;
                    m.addView(imageView2, euh.o(-2, -2));
                    m.addView(textView3, euh.o(-1, -2));
                }
                if ("PASSWORD_MISSING".equals(tL_error.text)) {
                    alertDialog$Builder.j(fj6.M0(2131751214, null), new dk1(zk1Var));
                    alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                } else {
                    TextView textView4 = new TextView(activity);
                    ane.X(textView4, i3, null);
                    textView4.setTextSize(1, 16.0f);
                    y69.p(textView4, (fj6.a0 ? i : 3) | 48, null, 2131751221);
                    linearLayout.addView(textView4, euh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                    alertDialog$Builder.g(fj6.M0(2131747363, null), null);
                }
                twoStepVerificationActivity.showDialog(alertDialog$Builder.a);
                return;
            case 3:
                ((yv1) this.f).j9((pd2) this.c, this.b, (String) this.h, (k2d[]) this.d, (CharacterStyle) this.e);
                return;
            case 4:
                yv1 yv1Var2 = (yv1) this.f;
                ze zeVar = (ze) this.c;
                boolean[] zArr = (boolean[]) this.d;
                boolean z5 = this.b;
                dc7 dc7Var = (dc7) this.e;
                e5d e5dVar = (e5d) this.h;
                try {
                    zeVar.dismiss();
                } catch (Throwable unused) {
                }
                if (zArr[0]) {
                    return;
                }
                if (z5) {
                    yv1Var2.createArticleViewer(false).L(dc7Var, e5dVar, null, null);
                    return;
                }
                try {
                    nm.v2(dc7Var, yv1Var2.getParentActivity(), yv1Var2.Na, false);
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    yv1Var2.L4(dc7Var);
                    return;
                }
            case 5:
                mb2 mb2Var = (mb2) this.c;
                uud uudVar = (uud) this.e;
                TLObject tLObject3 = (TLObject) this.d;
                a4d a4dVar = (a4d) this.f;
                boolean z6 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                nb2 nb2Var = mb2Var.a;
                ob2 ob2Var = nb2Var.l3;
                ob2Var.T.remove(uudVar.username);
                if (mob.d(psb.b, tLObject3)) {
                    nb2Var.I1(a4dVar, !z6, false);
                } else if (tL_error2 == null || !"USERNAMES_ACTIVE_TOO_MUCH".equals(tL_error2.text)) {
                    nb2Var.I1(a4dVar, z6, true);
                    ob2Var.j0();
                } else {
                    nm.h3(new lh7((Object) mb2Var, (Object) a4dVar, z6, (byte) 14));
                }
                ob2Var.getMessagesController().N5(a4dVar.username, ob2Var.b0, a4dVar.active);
                return;
            case 6:
                jx2 jx2Var = (jx2) this.c;
                boolean z7 = this.b;
                ArrayList arrayList = (ArrayList) this.d;
                HashMap hashMap = (HashMap) this.e;
                HashMap hashMap2 = (HashMap) this.f;
                ArrayList arrayList2 = (ArrayList) this.h;
                if (z7) {
                    int size = arrayList.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        k2d b22 = jx2Var.getMessagesController().b2(Long.valueOf(((zzb) arrayList.get(i4)).user_id));
                        if (b22 != null && !TextUtils.isEmpty(b22.phone)) {
                            String str5 = b22.phone;
                            gx2 gx2Var = (gx2) hashMap.get(str5.substring(Math.max(0, str5.length() - 7)));
                            if (gx2Var == null) {
                                String a = gx2.a(b22.first_name, b22.last_name);
                                ArrayList arrayList3 = (ArrayList) hashMap2.get(a);
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                    hashMap2.put(a, arrayList3);
                                    arrayList2.add(a);
                                }
                                arrayList3.add(b22);
                            } else if (gx2Var.m == null) {
                                gx2Var.m = b22;
                            }
                        }
                    }
                }
                Collator u = jx2.u();
                Iterator it = hashMap2.values().iterator();
                while (it.hasNext()) {
                    Collections.sort((ArrayList) it.next(), new jp0(u, (byte) 3));
                }
                Collections.sort(arrayList2, new jp0(u, (byte) 4));
                nm.h3(new vw2(jx2Var, arrayList2, hashMap, hashMap2));
                return;
            case 7:
                f33 f33Var = (f33) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                w61 w61Var = (w61) this.e;
                boolean z8 = this.b;
                HashSet hashSet = (HashSet) this.f;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.h;
                if (!(tLObject4 instanceof y1d)) {
                    if (!(tLObject4 instanceof ijd)) {
                        if (tL_error3 != null) {
                            nu8.v(f33Var.H, f33Var.K0, tL_error3, false);
                            return;
                        }
                        return;
                    }
                    ijd ijdVar = (ijd) tLObject4;
                    mk7.w1(f33Var.a).o4(ijdVar.users, false);
                    mk7.w1(f33Var.a).h4(ijdVar.chats, false);
                    if (LaunchActivity.N1 == null) {
                        f33Var.W1 = false;
                        w61Var.setLoading(false);
                        return;
                    }
                    z6c z6cVar = new z6c();
                    r3c r3cVar = ijdVar.call;
                    z6cVar.id = r3cVar.id;
                    z6cVar.access_hash = r3cVar.access_hash;
                    f33Var.dismiss();
                    ulf.g(LaunchActivity.N1, f33Var.a, z6cVar, z8, ijdVar.call, hashSet);
                    return;
                }
                y1d y1dVar = (y1d) tLObject4;
                mk7.w1(f33Var.a).o4(y1dVar.users, false);
                mk7.w1(f33Var.a).h4(y1dVar.chats, false);
                ArrayList z0 = mk7.z0(y1dVar, ayc.class);
                int size2 = z0.size();
                int i5 = 0;
                r3c r3cVar2 = null;
                while (i5 < size2) {
                    Object obj = z0.get(i5);
                    i5++;
                    r3cVar2 = ((ayc) obj).call;
                }
                Utilities.d.b(new zw2((Object) f33Var, (Object) y1dVar, (byte) 10));
                if (r3cVar2 == null || LaunchActivity.N1 == null) {
                    f33Var.W1 = false;
                    w61Var.setLoading(false);
                    return;
                }
                z6c z6cVar2 = new z6c();
                z6cVar2.id = r3cVar2.id;
                z6cVar2.access_hash = r3cVar2.access_hash;
                f33Var.dismiss();
                ulf.g(LaunchActivity.N1, f33Var.a, z6cVar2, z8, r3cVar2, hashSet);
                return;
            case 8:
                ((u54) this.c).I((tt4) this.e, (TLObject) this.d, (TLRPC.StickerSet) this.f, (TLRPC.Document) this.h, this.b, true);
                return;
            case 9:
                ag4 ag4Var = (ag4) this.c;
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
                    if (ag4Var.X0) {
                        try {
                            GZIPInputStream gZIPInputStream = new GZIPInputStream(new FileInputStream(file5));
                            pg4.q(gZIPInputStream, ag4Var.H0);
                            gZIPInputStream.close();
                            file5.delete();
                            file = ag4Var.H0;
                            z = false;
                        } catch (ZipException unused2) {
                            z = false;
                        } catch (Throwable th) {
                            th = th;
                            file = file5;
                        }
                        try {
                            ag4Var.X0 = false;
                        } catch (ZipException unused3) {
                            file5 = file;
                            ag4Var.X0 = z;
                            if (ag4Var.X0) {
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            Typeface typeface = nm.a;
                            ug4.g(th, !((th instanceof FileNotFoundException) || (th instanceof EOFException)));
                            if (z21.a) {
                                ug4.d("unable to ungzip temp = " + file5 + " to final = " + ag4Var.I0);
                            }
                            file5 = file;
                            if (ag4Var.X0) {
                            }
                        }
                        file5 = file;
                    }
                    if (ag4Var.X0) {
                        Utilities.d.b(new qf4(ag4Var, b));
                        return;
                    }
                    if (ag4Var.o0 instanceof TLRPC.TL_theme) {
                        try {
                            renameTo = nm.E(file5, ag4Var.I0);
                        } catch (Exception e2) {
                            ug4.g(e2, true);
                            z2 = false;
                            if (!z2) {
                                try {
                                    z2 = nm.E(file5, ag4Var.I0);
                                    if (z2) {
                                    }
                                } catch (Throwable th3) {
                                    ug4.g(th3, true);
                                }
                            }
                            if (z2) {
                            }
                            Utilities.d.b(new vf4(ag4Var, z9, b2));
                            return;
                        }
                    } else {
                        try {
                            if (ag4Var.Z0 != null) {
                                synchronized (ag4.j1) {
                                    try {
                                        ag4Var.I0 = new File(ag4Var.Q0, ag4Var.s);
                                        int i6 = 1;
                                        while (ag4Var.I0.exists()) {
                                            int lastIndexOf = ag4Var.s.lastIndexOf(46);
                                            ag4Var.I0 = new File(ag4Var.Q0, lastIndexOf > 0 ? ag4Var.s.substring(0, lastIndexOf) + " (" + i6 + ")" + ag4Var.s.substring(lastIndexOf) : ag4Var.s + " (" + i6 + ")");
                                            i6++;
                                        }
                                    } finally {
                                    }
                                }
                            }
                            renameTo = file5.renameTo(ag4Var.I0);
                        } catch (Exception e3) {
                            ug4.g(e3, true);
                            z2 = false;
                            if (!z2) {
                            }
                            if (z2) {
                            }
                            Utilities.d.b(new vf4(ag4Var, z9, b2));
                            return;
                        }
                    }
                    z2 = renameTo;
                    if (!z2 && ag4Var.l0 == 3) {
                        z2 = nm.E(file5, ag4Var.I0);
                        if (z2) {
                            ag4Var.I0.delete();
                        }
                    }
                    if (z2) {
                        ag4Var.L0 = true;
                        if (ag4Var.Z0 != null && ag4Var.I0.exists()) {
                            ng4 ng4Var = ag4Var.f0;
                            iz izVar = ag4Var.Z0;
                            File file6 = ag4Var.I0;
                            ch4 ch4Var = ng4Var.e.d;
                            long j = izVar.b;
                            int i7 = izVar.c;
                            byte b3 = izVar.d;
                            String file7 = file6 != null ? file6.toString() : null;
                            ch4Var.getClass();
                            ch4Var.i(new zg4(ch4Var, j, i7, b3, file7, 0));
                        }
                    } else {
                        if (z21.a) {
                            ug4.d("unable to rename temp = " + file5 + " to final = " + ag4Var.I0 + " retry = " + ag4Var.l0);
                        }
                        int i8 = ag4Var.l0 + 1;
                        ag4Var.l0 = i8;
                        if (i8 < 3) {
                            ag4Var.X = (byte) 1;
                            Utilities.d.c(new vf4(ag4Var, z9, (byte) 0), 200L);
                            return;
                        } else {
                            ag4Var.I0 = file5;
                            ag4Var.L0 = false;
                        }
                    }
                }
                Utilities.d.b(new vf4(ag4Var, z9, b2));
                return;
            case 10:
                r77 r77Var = (r77) this.c;
                Pair pair = (Pair) this.d;
                r77Var.b.i.w(((Integer) pair.first).intValue(), (h77) pair.second, (ih6) this.e, (y07) this.f, (IOException) this.h, this.b);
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
                ule uleVar = (ule) this.f;
                if (!TextUtils.equals(str6, str7) && (!z10 || !hashSet2.contains(str6))) {
                    b2 = 0;
                }
                a8Var.setRightIcon(b2 != 0 ? R.drawable.news_menu_check : 0);
                if (b2 != 0 && a8Var.getRightIcon() != null) {
                    a8Var.getRightIcon().setColorFilter(new PorterDuffColorFilter(yle.u0(yle.A6, uleVar), PorterDuff.Mode.SRC_IN));
                }
                a8Var.setPadding(nm.M(16.0f), 0, nm.M(15.0f), 0);
                return;
            case 13:
                ov7 ov7Var = (ov7) this.c;
                od6 od6Var = (od6) this.d;
                boolean z11 = this.b;
                String str8 = (String) this.h;
                k2d[] k2dVarArr = (k2d[]) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                if (ov7Var.a.getParentActivity() != null) {
                    h16 L = h16.L(ov7Var.a, od6Var);
                    l4a h = ov7Var.h(L);
                    if (z11 && ov7Var.d().r4.D0.f) {
                        str = null;
                        r13 = 0;
                        L.b(R.drawable.ic_gram, fj6.M0(2131742404, null), new hv7(ov7Var, str8, 0 == true ? 1 : 0), false);
                    } else {
                        str = null;
                        r13 = 0;
                    }
                    L.b(R.drawable.msg_copy, fj6.M0(2131742560, str), new gv7(ov7Var, h, str8, (byte) 2), r13);
                    if (z11) {
                        L.b(R.drawable.msg_search, fj6.M0(2131742274, str), new hv7(ov7Var, str8, b2), r13);
                        L.k();
                        if (k2dVarArr[r13] != null) {
                            L.j(ov7Var.a.getCurrentAccount(), k2dVarArr[r13].id, new fk7(ov7Var, k2dVarArr, (byte) 29));
                        } else {
                            L.p(13, -1, fj6.M0(2131742607, null));
                        }
                    }
                    ov7Var.n(h, L, od6Var, characterStyle, null);
                    return;
                }
                return;
            case 14:
                v4b v4bVar = (v4b) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                mc5 mc5Var = (mc5) this.f;
                TwoStepVerificationActivity twoStepVerificationActivity2 = (TwoStepVerificationActivity) this.h;
                boolean z12 = this.b;
                TLObject tLObject5 = (TLObject) this.d;
                long j2 = v4bVar.R1;
                if (v4bVar.getContext() != null) {
                    if (tL_error4 != null && mc5Var != null && tL_error4.text.startsWith("TMP_PASSWORD")) {
                        mc5Var.a(Boolean.TRUE);
                        return;
                    }
                    if (mc5Var != null) {
                        mc5Var.a(Boolean.FALSE);
                    }
                    if (tL_error4 != null) {
                        v4bVar.P1(tL_error4, twoStepVerificationActivity2, z12);
                        return;
                    }
                    if (twoStepVerificationActivity2 != null) {
                        twoStepVerificationActivity2.B0();
                        twoStepVerificationActivity2.finishFragment();
                    }
                    if (tLObject5 instanceof tid) {
                        f21.w(v4bVar.getContext(), ((tid) tLObject5).url, false);
                        return;
                    }
                    if (!mob.d(psb.b, tLObject5)) {
                        if (mob.d(psb.a, tLObject5)) {
                            v41.c0("NULL_ERROR");
                            return;
                        }
                        return;
                    }
                    TL_stars.TL_starGiftUnique A1 = v4bVar.A1();
                    c F = c.F(v4bVar.a);
                    if (A1 != null) {
                        str2 = A1.gift_address;
                        str3 = A1.slug;
                    } else {
                        str2 = null;
                        str3 = null;
                    }
                    m95 m95Var = F.C;
                    nm.r(m95Var);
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
                        nm.i3(m95Var, jArr[i9]);
                    }
                    long e4 = t9f.h(v4bVar.a).e();
                    h7b.v(v4bVar.a, false).M(e4);
                    if (j2 != 0 && j2 != e4) {
                        h7b.v(v4bVar.a, false).M(j2);
                    }
                    if (A1 != null && !TextUtils.isEmpty(A1.slug)) {
                        v38.z(v4bVar.a, A1.slug, true, null);
                        nm.h3(new uka((Object) new uua((byte) 4), (Object) A1.getDocument(), (Object) fj6.M0(2131749979, null), (byte) 18));
                    }
                    v4bVar.dismiss();
                    return;
                }
                return;
            default:
                ztf ztfVar = (ztf) this.c;
                int[] iArr = (int[]) this.d;
                int[] iArr2 = (int[]) this.e;
                int[] iArr3 = (int[]) this.f;
                int[] iArr4 = (int[]) this.h;
                boolean z13 = this.b;
                ks3 ks3Var = bwf.a;
                int i10 = 0;
                while (true) {
                    int i11 = ex7.J4;
                    if (i10 >= 288) {
                        int i12 = 0;
                        while (i12 < 288) {
                            for (int i13 = i2; i13 < 288; i13++) {
                                iArr4[i13] = iArr3[(i13 * ex7.K4) + i12];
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
                                iArr3[(i14 * ex7.K4) + i12] = bwf.b[i15];
                                i14++;
                                i11 = ex7.J4;
                                i2 = 0;
                            }
                            i12++;
                            i11 = ex7.J4;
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
                                    int i22 = ((255 - i21) * max2) / ex7.d4;
                                    int i23 = i21 + i22;
                                    int i24 = ((i20 >> 16) & ex7.d4) * i21;
                                    int i25 = i22 * ex7.d4;
                                    c = c2;
                                    i20 = ((((i20 & ex7.d4) * i21) + i25) / i23) | (i23 << 24) | (((i24 + i25) / i23) << 16) | ((((((i20 >> 8) & ex7.d4) * i21) + i25) / i23) << 8);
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
                                Bitmap createBitmap = Bitmap.createBitmap(iArr2, ex7.K4, ex7.K4, Bitmap.Config.ARGB_8888);
                                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 128, 128, true);
                                Bitmap extractAlpha = createScaledBitmap.extractAlpha();
                                bitmap = Bitmap.createBitmap(ex7.F2, ex7.F2, Bitmap.Config.ALPHA_8);
                                Paint paint = new Paint(1);
                                paint.setMaskFilter(new BlurMaskFilter(5.0f, BlurMaskFilter.Blur.NORMAL));
                                new Canvas(bitmap).drawBitmap(extractAlpha, 24.0f, 24.0f, paint);
                                createBitmap.recycle();
                                createScaledBitmap.recycle();
                                extractAlpha.recycle();
                                nm.h3(new def(ztfVar, iArr2, bitmap, (byte) 20));
                                return;
                            }
                        }
                        bitmap = null;
                        nm.h3(new def(ztfVar, iArr2, bitmap, (byte) 20));
                        return;
                    }
                    int i28 = i10 * ex7.K4;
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

    public /* synthetic */ jga(yv1 yv1Var, ze zeVar, boolean[] zArr, boolean z, dc7 dc7Var, e5d e5dVar) {
        this.a = (byte) 4;
        this.f = yv1Var;
        this.c = zeVar;
        this.d = zArr;
        this.b = z;
        this.e = dc7Var;
        this.h = e5dVar;
    }

    public /* synthetic */ jga(yv1 yv1Var, pd2 pd2Var, boolean z, String str, k2d[] k2dVarArr, CharacterStyle characterStyle) {
        this.a = (byte) 3;
        this.f = yv1Var;
        this.c = pd2Var;
        this.b = z;
        this.h = str;
        this.d = k2dVarArr;
        this.e = characterStyle;
    }

    public /* synthetic */ jga(mb2 mb2Var, uud uudVar, TLObject tLObject, a4d a4dVar, boolean z, TLRPC.TL_error tL_error) {
        this.a = (byte) 5;
        this.c = mb2Var;
        this.e = uudVar;
        this.d = tLObject;
        this.f = a4dVar;
        this.b = z;
        this.h = tL_error;
    }

    public /* synthetic */ jga(jx2 jx2Var, boolean z, ArrayList arrayList, HashMap hashMap, HashMap hashMap2, ArrayList arrayList2) {
        this.a = (byte) 6;
        this.c = jx2Var;
        this.b = z;
        this.d = arrayList;
        this.e = hashMap;
        this.f = hashMap2;
        this.h = arrayList2;
    }

    public /* synthetic */ jga(f33 f33Var, TLObject tLObject, w61 w61Var, boolean z, HashSet hashSet, TLRPC.TL_error tL_error) {
        this.a = (byte) 7;
        this.c = f33Var;
        this.d = tLObject;
        this.e = w61Var;
        this.b = z;
        this.f = hashSet;
        this.h = tL_error;
    }

    public /* synthetic */ jga(byte b, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, boolean z) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = z;
        this.h = obj5;
    }

    public /* synthetic */ jga(ov7 ov7Var, od6 od6Var, boolean z, String str, k2d[] k2dVarArr, CharacterStyle characterStyle) {
        this.a = (byte) 13;
        this.c = ov7Var;
        this.d = od6Var;
        this.b = z;
        this.h = str;
        this.e = k2dVarArr;
        this.f = characterStyle;
    }

    public /* synthetic */ jga(KeyEvent.Callback callback, TLRPC.TL_error tL_error, Object obj, Object obj2, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.c = callback;
        this.e = tL_error;
        this.f = obj;
        this.h = obj2;
        this.b = z;
        this.d = tLObject;
    }

    public /* synthetic */ jga(Object obj, Object obj2, Object obj3, Object obj4, Serializable serializable, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = serializable;
        this.b = z;
    }

    public /* synthetic */ jga(String str, String str2, boolean z, HashSet hashSet, a8 a8Var, ule uleVar) {
        this.a = (byte) 12;
        this.h = str;
        this.c = str2;
        this.b = z;
        this.d = hashSet;
        this.e = a8Var;
        this.f = uleVar;
    }
}
