// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class gw8 implements w70, wmc, sk9, wn9, ml9, ha4, glc, b1a, e4a, ir5, OnCompleteListener, zx4, e9, sb8, cf9, OnSuccessListener {
    public final /* synthetic */ byte a;
    public Object b;

    public gw8(Context context) {
        boolean isEmpty;
        this.a = (byte) 17;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.android.gms.appid", 0);
        this.b = sharedPreferences;
        File file = new File(context.getNoBackupFilesDir(), "com.google.android.gms.appid-no-backup");
        if (file.exists()) {
            return;
        }
        try {
            if (file.createNewFile()) {
                synchronized (this) {
                    isEmpty = sharedPreferences.getAll().isEmpty();
                }
                if (isEmpty) {
                    return;
                }
                Log.i("FirebaseMessaging", "App restored, clearing state");
                k();
            }
        } catch (IOException e) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Error creating file in no backup dir: " + e.getMessage());
            }
        }
    }

    @Override // wmc
    public final int A() {
        return ((ad9) this.b).F();
    }

    @Override // ha4
    public final void B() {
        ((ha4) this.b).B();
    }

    @Override // sk9
    public final void B1() {
        switch (this.a) {
            case 6:
                sn9 sn9Var = ((ik9) this.b).P;
                if (sn9Var != null) {
                    yn9 yn9Var = sn9Var.a;
                    lm9 lm9Var = yn9Var.R3;
                    if (lm9Var != null) {
                        lm9Var.g();
                    }
                    yn9Var.p3.onContentChanged();
                    break;
                }
                break;
            default:
                rn9 rn9Var = ((vo9) this.b).O;
                if (rn9Var != null) {
                    yn9 yn9Var2 = rn9Var.a;
                    lm9 lm9Var2 = yn9Var2.R3;
                    if (lm9Var2 != null) {
                        lm9Var2.g();
                    }
                    yn9Var2.p3.onContentChanged();
                    break;
                }
                break;
        }
    }

    @Override // b1a
    public final boolean C1(int i) {
        return i == ((wja) this.b).r;
    }

    @Override // sb8
    public final Object D(tj9 tj9Var) {
        dy9 dy9Var = (dy9) this.b;
        dy9Var.a = tj9Var;
        return dy9Var;
    }

    @Override // b1a
    public final am6 D0() {
        return null;
    }

    @Override // ir5
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        l79 y;
        boolean[] zArr = (boolean[]) this.b;
        if (!z || (y = imageReceiver.y()) == null) {
            return;
        }
        byte b = 0;
        if (zArr[0]) {
            return;
        }
        y.I(0, false, false);
        ol.d3(new am1(y, b));
        zArr[0] = true;
    }

    @Override // sk9
    public final zrb E0() {
        switch (this.a) {
            case 6:
                sn9 sn9Var = ((ik9) this.b).P;
                if (sn9Var != null) {
                    return sn9Var.a.getTextSelectionHelper();
                }
                return null;
            default:
                rn9 rn9Var = ((vo9) this.b).O;
                if (rn9Var != null) {
                    return rn9Var.a.getTextSelectionHelper();
                }
                return null;
        }
    }

    @Override // ml9
    public final boolean F(nl9 nl9Var) {
        return false;
    }

    @Override // wn9
    public final void I() {
        hm9 hm9Var = (hm9) this.b;
        hm9Var.z0(false, true);
        int i = hm9Var.J0;
        hm9Var.C0(i != 2 ? i : 0, true);
    }

    @Override // wn9
    public final cy5 J(View view) {
        return cy5.K((hm9) this.b, view);
    }

    @Override // wmc
    public final int K() {
        ad9 ad9Var = (ad9) this.b;
        return ad9Var.n - ad9Var.B();
    }

    @Override // wn9
    public final void L() {
        hm9 hm9Var = (hm9) this.b;
        hm9Var.E0();
        bk3 bk3Var = hm9Var.z0;
        if (bk3Var == null) {
            return;
        }
        bk3Var.setLocked(hm9Var.j0());
    }

    @Override // sk9
    public final void L0(CharSequence charSequence) {
        switch (this.a) {
            case 6:
                sn9 sn9Var = ((ik9) this.b).P;
                if (sn9Var != null && charSequence != null && charSequence.length() > 0) {
                    sn9Var.a.B4(charSequence.toString());
                    break;
                }
                break;
            default:
                rn9 rn9Var = ((vo9) this.b).O;
                if (rn9Var != null && charSequence != null && charSequence.length() > 0) {
                    rn9Var.a.B4(charSequence.toString());
                    break;
                }
                break;
        }
    }

    @Override // ml9
    public final void M(CharSequence charSequence) {
        gn9 gn9Var = ((hr9) this.b).F;
        if (gn9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        gn9Var.a.B4(charSequence.toString());
    }

    @Override // w70
    public final void N(int i, int i2) {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        RectF rectF = ProfileActivity.Z6;
        long a = profileActivity.a();
        profileActivity.getMessagesController().U4(i, a);
        if (profileActivity.w2 == null && profileActivity.v2 == null) {
            return;
        }
        UndoView undoView = profileActivity.M;
        TLRPC.User X1 = profileActivity.getMessagesController().X1(Long.valueOf(a));
        TLRPC.UserFull userFull = profileActivity.w2;
        undoView.k(a, i2, X1, Integer.valueOf(userFull != null ? userFull.ttl_period : profileActivity.v2.ttl_period), null, null);
    }

    @Override // ml9
    public final void O(Editable editable) {
        hr9 hr9Var = (hr9) this.b;
        jl0 jl0Var = hr9Var.a;
        if (jl0Var != null) {
            jl0Var.s = true;
            jl0Var.r = hr9Var.r.r2;
        }
        hr9Var.w();
        gn9 gn9Var = hr9Var.F;
        if (gn9Var == null || hr9Var.a == null) {
            return;
        }
        gn9Var.a();
    }

    @Override // w70
    public final void Q() {
        ((ProfileActivity) this.b).presentFragment(new t70());
        dismiss();
    }

    @Override // wmc
    public final View R(int i) {
        return ((ad9) this.b).q(i);
    }

    @Override // ml9
    public final boolean S(boolean z) {
        return false;
    }

    @Override // sk9
    public final yrb S0() {
        switch (this.a) {
            case 6:
                return (ik9) this.b;
            default:
                return (vo9) this.b;
        }
    }

    @Override // wmc
    public final int T(View view) {
        return ad9.v(view) + ((ViewGroup.MarginLayoutParams) ((bd9) view.getLayoutParams())).bottomMargin;
    }

    @Override // wn9
    public final void U(vn9 vn9Var, View view) {
        hm9 hm9Var = (hm9) this.b;
        cy5 K = cy5.K(hm9Var, view);
        K.b0 = true;
        hm9Var.y0 = lo9.c(K, hm9Var, hm9Var.getParentActivity(), hm9Var.getResourceProvider(), vn9Var, false);
    }

    public final void V(int i) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        View childAt = recyclerView.getChildAt(i);
        if (childAt != null) {
            recyclerView.s(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i);
    }

    @Override // sk9
    public final jl0 Y0() {
        switch (this.a) {
            case 6:
                return ((ik9) this.b).a;
            default:
                return ((vo9) this.b).a;
        }
    }

    @Override // wn9
    public final boolean a(float f) {
        hm9 hm9Var = (hm9) this.b;
        FrameLayout frameLayout = hm9Var.w0;
        boolean z = false;
        if (frameLayout != null) {
            frameLayout.getLocationOnScreen(new int[2]);
            if (f >= r3[1]) {
                z = true;
            }
        }
        hm9Var.z0(z, true);
        return z;
    }

    @Override // b1a
    public final am6 a1() {
        return null;
    }

    @Override // cf9
    public final void accept(Object obj, Object obj2) {
        yed yedVar = new yed((TaskCompletionSource) obj2);
        vfd vfdVar = (vfd) ((bfd) obj).k();
        fi0 fi0Var = (fi0) this.b;
        Parcel e = vfdVar.e();
        int i = gfd.a;
        e.writeStrongBinder(yedVar);
        gfd.c(e, fi0Var);
        vfdVar.f(e, 1);
    }

    @Override // wn9
    public final void b(ur9 ur9Var, String str) {
        hm9 hm9Var = (hm9) this.b;
        o3c o3cVar = hm9Var.A0;
        if (o3cVar == null) {
            o3cVar = new o3c(new jk9(this, (byte) 2), hm9Var.getResourceProvider());
            hm9Var.A0 = o3cVar;
        }
        o3cVar.e(ur9Var, str);
    }

    @Override // wn9
    public final void c(int i) {
        ((hm9) this.b).q0(74, i);
    }

    @Override // wn9
    public final void d() {
        hm9 hm9Var = (hm9) this.b;
        mn9 mn9Var = hm9Var.Q.v3;
        hm9Var.C0((mn9Var != null && mn9Var.w() && hm9Var.Q.L4()) ? 1 : 0, true);
        hm9Var.D0();
        hm9Var.B0();
    }

    @Override // sk9
    public final boolean d1() {
        switch (this.a) {
            case 6:
                sn9 sn9Var = ((ik9) this.b).P;
                if (sn9Var != null && sn9Var.a.c5()) {
                    break;
                }
                break;
            default:
                rn9 rn9Var = ((vo9) this.b).O;
                if (rn9Var != null && rn9Var.a.c5()) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // w70
    public final void dismiss() {
        ((ProfileActivity) this.b).T0.U(null, null);
    }

    @Override // sk9, ml9
    public final void e(nl9 nl9Var) {
        switch (this.a) {
            case 6:
                sn9 sn9Var = ((ik9) this.b).P;
                if (sn9Var != null) {
                    yn9 yn9Var = sn9Var.a;
                    yn9Var.p4(nl9Var);
                    yn9Var.p3.g(nl9Var, true);
                    break;
                }
                break;
            case 7:
            default:
                gn9 gn9Var = ((hr9) this.b).F;
                if (gn9Var != null) {
                    yn9 yn9Var2 = gn9Var.a;
                    yn9Var2.p4(nl9Var);
                    yn9Var2.p3.g(nl9Var, true);
                    break;
                }
                break;
            case 8:
                rn9 rn9Var = ((vo9) this.b).O;
                if (rn9Var != null) {
                    yn9 yn9Var3 = rn9Var.a;
                    yn9Var3.p4(nl9Var);
                    yn9Var3.p3.g(nl9Var, true);
                    break;
                }
                break;
        }
    }

    @Override // ha4
    public final v7c e0(int i, int i2) {
        v7c e0 = ((ha4) this.b).e0(i, i2);
        return i2 != 1 ? e0 : new ww9(e0);
    }

    @Override // wn9
    public final void f() {
        hm9 hm9Var = (hm9) this.b;
        hm9Var.J0 = hm9Var.L0;
        hm9Var.z0(false, false);
        hm9Var.C0(2, true);
    }

    @Override // sk9
    public final void f2() {
        switch (this.a) {
            case 6:
                sn9 sn9Var = ((ik9) this.b).P;
                if (sn9Var != null) {
                    sn9Var.a.d4();
                    break;
                }
                break;
            default:
                rn9 rn9Var = ((vo9) this.b).O;
                if (rn9Var != null) {
                    rn9Var.a.d4();
                    break;
                }
                break;
        }
    }

    @Override // e4a
    public final CharSequence getContentDescription() {
        kic kicVar;
        usa usaVar = (usa) this.b;
        try {
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(usaVar.s)) {
                sb.append(usaVar.s);
            }
            tsa tsaVar = usaVar.r;
            if (tsaVar != null && (kicVar = tsaVar.e) != null) {
                CharSequence charSequence = (CharSequence) kicVar.g(0, Integer.valueOf(usaVar.f));
                if (!TextUtils.isEmpty(charSequence)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence);
                }
                CharSequence charSequence2 = (CharSequence) usaVar.r.e.g(-1, Integer.valueOf(usaVar.r.b()));
                CharSequence charSequence3 = (CharSequence) usaVar.r.e.g(1, Integer.valueOf(usaVar.r.a()));
                if (!TextUtils.isEmpty(charSequence2) && !TextUtils.isEmpty(charSequence3)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence2);
                    sb.append(" – ");
                    sb.append(charSequence3);
                }
            }
            if (sb.length() > 0) {
                return sb.toString();
            }
            return null;
        } catch (Throwable th) {
            ve4.g(th, true);
            return usaVar.s;
        }
    }

    @Override // ml9
    public final boolean h() {
        hr9 hr9Var = (hr9) this.b;
        gn9 gn9Var = hr9Var.F;
        if (gn9Var == null || hr9Var.a == null) {
            return false;
        }
        return gn9Var.a.c5();
    }

    @Override // glc
    public final boolean i() {
        return ((v3a) this.b).W.i != null;
    }

    @Override // e4a
    public final int i0() {
        tsa tsaVar = ((usa) this.b).r;
        if (tsaVar == null) {
            return 0;
        }
        return tsaVar.c != null ? (r0.length - 1) * tsaVar.d : tsaVar.a() - tsaVar.b();
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0227 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x04ee  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0533  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x05f2  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0610  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0619  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0620  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x05c2 A[Catch: er4 | ki2 -> 0x0653, TryCatch #0 {er4 | ki2 -> 0x0653, blocks: (B:287:0x05a8, B:288:0x05be, B:290:0x05c2, B:291:0x05c5, B:293:0x05c9, B:295:0x05d3, B:297:0x05d9, B:302:0x05de), top: B:286:0x05a8 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final no3 j(aj2 aj2Var) {
        ok4 ok4Var;
        ok4 ok4Var2;
        ok4 ok4Var3;
        float f;
        float f2;
        sj sjVar;
        float f3;
        float f4;
        float f5;
        byte b;
        vj9[] vj9VarArr;
        ki2 ki2Var;
        er4 e;
        pk0 pk0Var;
        int i;
        ub3 ub3Var;
        int i2;
        raf rafVar;
        no3 no3Var;
        ArrayList arrayList;
        String str;
        int i3;
        boolean z;
        double d;
        double abs;
        int i4;
        int i5;
        int i6;
        uu2 uu2Var = (uu2) this.b;
        pk0 pk0Var2 = (pk0) aj2Var.c;
        if (pk0Var2 == null) {
            pk0Var2 = ((o17) aj2Var.b).J();
            aj2Var.c = pk0Var2;
        }
        sfd sfdVar = new sfd(pk0Var2);
        int i7 = 0;
        qk4 qk4Var = new qk4(pk0Var2, (byte) 0);
        ArrayList arrayList2 = (ArrayList) qk4Var.c;
        int i8 = pk0Var2.b;
        int i9 = pk0Var2.a;
        int i10 = (i8 * 3) / 388;
        int i11 = 3;
        if (i10 < 3) {
            i10 = 3;
        }
        char c = 5;
        int[] iArr = new int[5];
        int i12 = i10 - 1;
        boolean z2 = false;
        while (true) {
            int i13 = 4;
            char c2 = c;
            int i14 = 1;
            if (i12 >= i8 || z2) {
                break;
            }
            Arrays.fill(iArr, i7);
            int i15 = i11;
            int i16 = i7;
            while (i16 < i9) {
                int i17 = i7 & 1;
                if (pk0Var2.b(i16, i12)) {
                    if (i17 == i14) {
                        i7++;
                    }
                    iArr[i7] = iArr[i7] + i14;
                    i4 = i13;
                } else if (i17 != 0) {
                    i4 = i13;
                    iArr[i7] = iArr[i7] + 1;
                } else if (i7 == i13) {
                    if (!qk4.r(iArr)) {
                        i4 = i13;
                        int i18 = i14;
                        iArr[0] = iArr[2];
                        iArr[i18] = iArr[i15];
                        iArr[2] = iArr[i4];
                        iArr[i15] = i18;
                        iArr[i4] = 0;
                    } else if (qk4Var.w(i12, i16, iArr)) {
                        if (qk4Var.a) {
                            z2 = qk4Var.x();
                            i4 = i13;
                            i5 = 2;
                        } else {
                            if (arrayList2.size() > i14) {
                                int size = arrayList2.size();
                                int i19 = 0;
                                ok4 ok4Var4 = null;
                                while (true) {
                                    if (i19 >= size) {
                                        i4 = i13;
                                        i5 = 2;
                                        i6 = 0;
                                        break;
                                    }
                                    Object obj = arrayList2.get(i19);
                                    i19++;
                                    i4 = i13;
                                    ok4 ok4Var5 = (ok4) obj;
                                    int i20 = size;
                                    if (ok4Var5.d >= 2) {
                                        if (ok4Var4 != null) {
                                            qk4Var.a = true;
                                            i5 = 2;
                                            i6 = ((int) (Math.abs(ok4Var4.a - ok4Var5.a) - Math.abs(ok4Var4.b - ok4Var5.b))) / 2;
                                            break;
                                        }
                                        ok4Var4 = ok4Var5;
                                    }
                                    i13 = i4;
                                    size = i20;
                                }
                            } else {
                                i4 = i13;
                                i6 = 0;
                                i5 = 2;
                            }
                            if (i6 > iArr[i5]) {
                                i12 += (i6 - r8) - 2;
                                i16 = i9 - 1;
                            }
                        }
                        i7 = 0;
                        Arrays.fill(iArr, 0);
                        i10 = i5;
                    } else {
                        i4 = i13;
                        iArr[0] = iArr[2];
                        iArr[1] = iArr[i15];
                        iArr[2] = iArr[i4];
                        iArr[i15] = 1;
                        iArr[i4] = 0;
                    }
                    i7 = i15;
                } else {
                    i4 = i13;
                    i7++;
                    iArr[i7] = iArr[i7] + 1;
                }
                i16++;
                i13 = i4;
                i14 = 1;
            }
            if (qk4.r(iArr) && qk4Var.w(i12, i9, iArr)) {
                int i21 = iArr[0];
                if (qk4Var.a) {
                    z2 = qk4Var.x();
                }
                i10 = i21;
            }
            i12 += i10;
            c = c2;
            i11 = i15;
            i7 = 0;
        }
        if (arrayList2.size() < i11) {
            throw or7.a();
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            if (((ok4) it.next()).d < 2) {
                it.remove();
            }
        }
        Collections.sort(arrayList2, qk4.e);
        ok4[] ok4VarArr = new ok4[3];
        int i22 = 0;
        double d2 = Double.MAX_VALUE;
        for (int i23 = 2; i22 < arrayList2.size() - i23; i23 = 2) {
            ok4 ok4Var6 = (ok4) arrayList2.get(i22);
            float f6 = ok4Var6.c;
            i22++;
            int i24 = i22;
            while (i24 < arrayList2.size() - 1) {
                ok4 ok4Var7 = (ok4) arrayList2.get(i24);
                double K = qk4.K(ok4Var6, ok4Var7);
                i24++;
                for (int i25 = i24; i25 < arrayList2.size(); i25++) {
                    ok4 ok4Var8 = (ok4) arrayList2.get(i25);
                    if (ok4Var8.c <= 1.4f * f6) {
                        double K2 = qk4.K(ok4Var7, ok4Var8);
                        double K3 = qk4.K(ok4Var6, ok4Var8);
                        if (K < K2) {
                            if (K2 <= K3) {
                                K3 = K2;
                                K2 = K3;
                            } else if (K >= K3) {
                                d = K3;
                                K3 = K;
                                abs = Math.abs(K2 - (d * 2.0d)) + Math.abs(K2 - (K3 * 2.0d));
                                if (abs >= d2) {
                                    ok4VarArr[0] = ok4Var6;
                                    ok4VarArr[1] = ok4Var7;
                                    ok4VarArr[2] = ok4Var8;
                                    d2 = abs;
                                }
                            }
                            d = K;
                            abs = Math.abs(K2 - (d * 2.0d)) + Math.abs(K2 - (K3 * 2.0d));
                            if (abs >= d2) {
                            }
                        } else {
                            if (K2 < K3) {
                                d = K2;
                                if (K < K3) {
                                    K2 = K3;
                                    K3 = K;
                                    abs = Math.abs(K2 - (d * 2.0d)) + Math.abs(K2 - (K3 * 2.0d));
                                    if (abs >= d2) {
                                    }
                                }
                            } else {
                                d = K3;
                                K3 = K2;
                            }
                            K2 = K;
                            abs = Math.abs(K2 - (d * 2.0d)) + Math.abs(K2 - (K3 * 2.0d));
                            if (abs >= d2) {
                            }
                        }
                    }
                }
            }
        }
        if (d2 == Double.MAX_VALUE) {
            throw or7.a();
        }
        float a = vj9.a(ok4VarArr[0], ok4VarArr[1]);
        float a2 = vj9.a(ok4VarArr[1], ok4VarArr[2]);
        float a3 = vj9.a(ok4VarArr[0], ok4VarArr[2]);
        if (a2 >= a && a2 >= a3) {
            ok4Var = ok4VarArr[0];
            ok4Var2 = ok4VarArr[1];
            ok4Var3 = ok4VarArr[2];
        } else if (a3 < a2 || a3 < a) {
            ok4Var = ok4VarArr[2];
            ok4Var2 = ok4VarArr[0];
            ok4Var3 = ok4VarArr[1];
        } else {
            ok4Var = ok4VarArr[1];
            ok4Var2 = ok4VarArr[0];
            ok4Var3 = ok4VarArr[2];
        }
        float f7 = ok4Var.a;
        float f8 = ok4Var.b;
        if (ny6.B(ok4Var2.a, f7, ok4Var3.b - f8, (ok4Var2.b - f8) * (ok4Var3.a - f7)) < 0.0f) {
            ok4 ok4Var9 = ok4Var3;
            ok4Var3 = ok4Var2;
            ok4Var2 = ok4Var9;
        }
        ok4VarArr[0] = ok4Var2;
        ok4VarArr[1] = ok4Var;
        ok4VarArr[2] = ok4Var3;
        float H0 = sfdVar.H0(ok4Var, ok4Var3);
        float f9 = ok4Var.a;
        float f10 = ok4Var3.b;
        float f11 = ok4Var3.a;
        float H02 = sfdVar.H0(ok4Var, ok4Var2);
        float f12 = ok4Var2.b;
        float f13 = ok4Var2.a;
        float f14 = (H02 + H0) / 2.0f;
        if (f14 < 1.0f) {
            throw or7.a();
        }
        float a4 = vj9.a(ok4Var, ok4Var3) / f14;
        int i26 = (int) (a4 + (a4 < 0.0f ? -0.5f : 0.5f));
        float a5 = vj9.a(ok4Var, ok4Var2) / f14;
        int i27 = (((int) (a5 + (a5 >= 0.0f ? 0.5f : -0.5f))) + i26) / 2;
        int i28 = i27 + 7;
        int i29 = i28 & 3;
        if (i29 == 0) {
            i28 = i27 + 8;
        } else if (i29 == 2) {
            i28 = i27 + 6;
        } else if (i29 == 3) {
            i28 = i27 + 5;
        }
        int i30 = i28;
        int[] iArr2 = yjc.e;
        if (i30 % 4 != 1) {
            throw er4.a();
        }
        try {
            yjc c3 = yjc.c((i30 - 17) / 4);
            int i31 = (c3.a << 2) + 10;
            if (c3.b.length > 0) {
                float f15 = (f11 - f9) + f13;
                f2 = f11;
                float f16 = (f10 - f8) + f12;
                float f17 = 1.0f - (3.0f / i31);
                int A = (int) jg4.A(f15, f9, f17, f9);
                int A2 = (int) jg4.A(f16, f8, f17, f8);
                f = f9;
                for (int i32 = 4; i32 <= 16; i32 <<= 1) {
                    try {
                        sjVar = sfdVar.L0(f14, i32, A, A2);
                        break;
                    } catch (or7 unused) {
                    }
                }
            } else {
                f = f9;
                f2 = f11;
            }
            sjVar = null;
            float f18 = i30 - 3.5f;
            if (sjVar != null) {
                f3 = sjVar.a;
                f4 = sjVar.b;
                f5 = f18 - 3.0f;
            } else {
                f3 = (f2 - f) + f13;
                f4 = (f10 - f8) + f12;
                f5 = f18;
            }
            float f19 = f4;
            float f20 = ok4Var.a;
            float f21 = ok4Var.b;
            float f22 = ok4Var3.a;
            float f23 = ok4Var3.b;
            float f24 = ok4Var2.a;
            float f25 = ok4Var2.b;
            cc8 a6 = cc8.a(3.5f, 3.5f, f18, 3.5f, f5, f5, 3.5f, f18);
            sj sjVar2 = sjVar;
            float f26 = a6.e;
            float f27 = a6.i;
            float f28 = f26 * f27;
            float f29 = a6.f;
            float f30 = a6.h;
            float f31 = f28 - (f29 * f30);
            float f32 = a6.g;
            float f33 = f29 * f32;
            float f34 = a6.d;
            float f35 = f33 - (f34 * f27);
            float f36 = (f34 * f30) - (f26 * f32);
            float f37 = a6.c;
            float f38 = f37 * f30;
            float f39 = a6.b;
            float f40 = f38 - (f39 * f27);
            float f41 = a6.a;
            float f42 = (f27 * f41) - (f37 * f32);
            float f43 = (f32 * f39) - (f30 * f41);
            float f44 = (f39 * f29) - (f37 * f26);
            float f45 = (f37 * f34) - (f29 * f41);
            float f46 = (f41 * f26) - (f39 * f34);
            cc8 a7 = cc8.a(f20, f21, f22, f23, f3, f19, f24, f25);
            float f47 = a7.a;
            float f48 = a7.d;
            float f49 = a7.g;
            float f50 = (f49 * f44) + (f48 * f40) + (f47 * f31);
            float f51 = (f49 * f45) + (f48 * f42) + (f47 * f35);
            float f52 = (f49 * f46) + (f48 * f43) + (f47 * f36);
            float f53 = a7.b;
            float f54 = a7.e;
            float f55 = a7.h;
            float f56 = (f55 * f44) + (f54 * f40) + (f53 * f31);
            float f57 = (f55 * f45) + (f54 * f42) + (f53 * f35);
            float f58 = (f55 * f46) + (f54 * f43) + (f53 * f36);
            float f59 = a7.c;
            float f60 = a7.f;
            float f61 = a7.i;
            float f62 = (f44 * f61) + (f40 * f60) + (f31 * f59);
            float f63 = (f45 * f61) + (f42 * f60) + (f35 * f59);
            float f64 = (f61 * f46) + (f60 * f43) + (f59 * f36);
            if (i30 <= 0 || i30 <= 0) {
                throw or7.a();
            }
            pk0 pk0Var3 = new pk0(i30, i30);
            int i33 = i30 << 1;
            ok4 ok4Var10 = ok4Var;
            float[] fArr = new float[i33];
            int i34 = 0;
            while (i34 < i30) {
                int i35 = i30;
                float f65 = i34 + 0.5f;
                int i36 = 0;
                while (i36 < i33) {
                    int i37 = i36;
                    fArr[i37] = (i37 / 2) + 0.5f;
                    fArr[i37 + 1] = f65;
                    i36 = i37 + 2;
                }
                int i38 = i33 - 1;
                ok4 ok4Var11 = ok4Var2;
                int i39 = 0;
                while (i39 < i38) {
                    float f66 = fArr[i39];
                    int i40 = i39 + 1;
                    int i41 = i39;
                    float f67 = fArr[i40];
                    ok4 ok4Var12 = ok4Var3;
                    float i42 = wt2.i(f63, f67, f62 * f66, f64);
                    fArr[i41] = (((f51 * f67) + (f50 * f66)) + f52) / i42;
                    fArr[i40] = (((f67 * f57) + (f66 * f56)) + f58) / i42;
                    i39 = i41 + 2;
                    ok4Var3 = ok4Var12;
                }
                ok4 ok4Var13 = ok4Var3;
                int i43 = pk0Var2.b;
                float f68 = f63;
                int i44 = 0;
                boolean z3 = true;
                while (i44 < i38 && z3) {
                    int i45 = (int) fArr[i44];
                    int i46 = i44 + 1;
                    int i47 = i38;
                    int i48 = (int) fArr[i46];
                    int i49 = i44;
                    if (i45 < -1 || i45 > i9 || i48 < -1 || i48 > i43) {
                        throw or7.a();
                    }
                    if (i45 == -1) {
                        fArr[i49] = 0.0f;
                    } else if (i45 == i9) {
                        fArr[i49] = i9 - 1;
                    } else {
                        z = false;
                        if (i48 != -1) {
                            fArr[i46] = 0.0f;
                        } else if (i48 == i43) {
                            fArr[i46] = i43 - 1;
                        } else {
                            z3 = z;
                            i44 = i49 + 2;
                            i38 = i47;
                        }
                        z3 = true;
                        i44 = i49 + 2;
                        i38 = i47;
                    }
                    z = true;
                    if (i48 != -1) {
                    }
                    z3 = true;
                    i44 = i49 + 2;
                    i38 = i47;
                }
                int i50 = i33 - 2;
                boolean z4 = true;
                while (i50 >= 0 && z4) {
                    int i51 = (int) fArr[i50];
                    int i52 = i50 + 1;
                    int i53 = i50;
                    int i54 = (int) fArr[i52];
                    if (i51 < -1 || i51 > i9 || i54 < -1 || i54 > i43) {
                        throw or7.a();
                    }
                    if (i51 == -1) {
                        fArr[i53] = 0.0f;
                    } else if (i51 == i9) {
                        fArr[i53] = i9 - 1;
                    } else {
                        z4 = false;
                        if (i54 != -1) {
                            fArr[i52] = 0.0f;
                        } else if (i54 == i43) {
                            fArr[i52] = i43 - 1;
                        } else {
                            i50 = i53 - 2;
                        }
                        z4 = true;
                        i50 = i53 - 2;
                    }
                    z4 = true;
                    if (i54 != -1) {
                    }
                    z4 = true;
                    i50 = i53 - 2;
                }
                for (int i55 = 0; i55 < i33; i55 += 2) {
                    try {
                        if (pk0Var2.b((int) fArr[i55], (int) fArr[i55 + 1])) {
                            pk0Var3.c(i55 / 2, i34);
                        }
                    } catch (ArrayIndexOutOfBoundsException unused2) {
                        throw or7.a();
                    }
                }
                i34++;
                i30 = i35;
                ok4Var2 = ok4Var11;
                f63 = f68;
                ok4Var3 = ok4Var13;
            }
            ok4 ok4Var14 = ok4Var2;
            ok4 ok4Var15 = ok4Var3;
            if (sjVar2 == null) {
                b = 3;
                vj9VarArr = new vj9[]{ok4Var14, ok4Var10, ok4Var15};
            } else {
                b = 3;
                vj9VarArr = new vj9[]{ok4Var14, ok4Var10, ok4Var15, sjVar2};
            }
            vj9[] vj9VarArr2 = vj9VarArr;
            qk4 qk4Var2 = new qk4(pk0Var3, b);
            try {
                ub3Var = uu2Var.F(qk4Var2);
            } catch (er4 e2) {
                e = e2;
                ki2Var = null;
                try {
                    qk4Var2.E();
                    qk4Var2.c = null;
                    qk4Var2.d = null;
                    qk4Var2.a = true;
                    qk4Var2.D();
                    qk4Var2.C();
                    pk0Var = (pk0) qk4Var2.b;
                    i = 0;
                    while (i < pk0Var.a) {
                        int i56 = i + 1;
                        for (int i57 = i56; i57 < pk0Var.b; i57++) {
                            if (pk0Var.b(i, i57) != pk0Var.b(i57, i)) {
                                pk0Var.a(i57, i);
                                pk0Var.a(i, i57);
                            }
                        }
                        i = i56;
                    }
                    ub3 F = uu2Var.F(qk4Var2);
                    F.e = new raf((byte) 24);
                    ub3Var = F;
                    i2 = ub3Var.f;
                    rafVar = ub3Var.e;
                    if (rafVar != null) {
                    }
                    no3Var = new no3(ub3Var.a, vj9VarArr2);
                    arrayList = ub3Var.b;
                    if (arrayList != null) {
                    }
                    str = ub3Var.c;
                    if (str != null) {
                    }
                    if (i2 >= 0) {
                        no3Var.E(uj9.d, Integer.valueOf(i3));
                        no3Var.E(uj9.e, Integer.valueOf(i2));
                    }
                    no3Var.E(uj9.c, ub3Var.d);
                    no3Var.E(uj9.f, "]Q" + ((int) ub3Var.h));
                    return no3Var;
                } catch (er4 | ki2 unused3) {
                    if (e != null) {
                        throw e;
                    }
                    throw ki2Var;
                }
            } catch (ki2 e3) {
                ki2Var = e3;
                e = null;
                qk4Var2.E();
                qk4Var2.c = null;
                qk4Var2.d = null;
                qk4Var2.a = true;
                qk4Var2.D();
                qk4Var2.C();
                pk0Var = (pk0) qk4Var2.b;
                i = 0;
                while (i < pk0Var.a) {
                }
                ub3 F2 = uu2Var.F(qk4Var2);
                F2.e = new raf((byte) 24);
                ub3Var = F2;
                i2 = ub3Var.f;
                rafVar = ub3Var.e;
                if (rafVar != null) {
                }
                no3Var = new no3(ub3Var.a, vj9VarArr2);
                arrayList = ub3Var.b;
                if (arrayList != null) {
                }
                str = ub3Var.c;
                if (str != null) {
                }
                if (i2 >= 0) {
                }
                no3Var.E(uj9.c, ub3Var.d);
                no3Var.E(uj9.f, "]Q" + ((int) ub3Var.h));
                return no3Var;
            }
            i2 = ub3Var.f;
            rafVar = ub3Var.e;
            if (rafVar != null) {
                rafVar.getClass();
                if (vj9VarArr2.length >= 3) {
                    vj9 vj9Var = vj9VarArr2[0];
                    vj9VarArr2[0] = vj9VarArr2[2];
                    vj9VarArr2[2] = vj9Var;
                }
            }
            no3Var = new no3(ub3Var.a, vj9VarArr2);
            arrayList = ub3Var.b;
            if (arrayList != null) {
                no3Var.E(uj9.a, arrayList);
            }
            str = ub3Var.c;
            if (str != null) {
                no3Var.E(uj9.b, str);
            }
            if (i2 >= 0 && (i3 = ub3Var.g) >= 0) {
                no3Var.E(uj9.d, Integer.valueOf(i3));
                no3Var.E(uj9.e, Integer.valueOf(i2));
            }
            no3Var.E(uj9.c, ub3Var.d);
            no3Var.E(uj9.f, "]Q" + ((int) ub3Var.h));
            return no3Var;
        } catch (IllegalArgumentException unused4) {
            throw er4.a();
        }
    }

    public final synchronized void k() {
        ((SharedPreferences) this.b).edit().clear().commit();
    }

    @Override // wn9
    public final void m(jl0 jl0Var) {
        hm9 hm9Var = (hm9) this.b;
        if (jl0Var != null && (jl0Var.b instanceof TL_iv.pageBlockMap) && ol.I1(hm9Var)) {
            w22 w22Var = new w22(hm9Var.getParentActivity(), hm9Var, false, false, false, hm9Var.getResourceProvider());
            w22Var.d3 = new kqf((byte) 24);
            w22Var.Q0 = true;
            w22Var.B2.setVisibility(8);
            w22Var.v4 = new o98((Object) hm9Var, (Object) jl0Var, (Object) w22Var, (byte) 6);
            w22Var.v0();
            w22Var.show();
        }
    }

    @Override // ha4
    public final void m0(k4a k4aVar) {
        ((ha4) this.b).m0(k4aVar);
    }

    @Override // e4a
    public final void n(boolean z, float f) {
        int round;
        usa usaVar = (usa) this.b;
        tsa tsaVar = usaVar.r;
        if (tsaVar == null || usaVar.n == null) {
            return;
        }
        if (tsaVar.c != null) {
            double length = f * (r0.length - 1);
            int j = Utilities.j((int) Math.floor(length), usaVar.r.c.length - 1, 0);
            int j2 = Utilities.j((int) Math.ceil(length), usaVar.r.c.length - 1, 0);
            int[] iArr = usaVar.r.c;
            round = Math.round(ol.V1(Math.round(((float) (length - Math.floor(length))) * usaVar.r.d) / usaVar.r.d, iArr[j], iArr[j2]));
        } else {
            round = Math.round(((usaVar.r.a() - usaVar.r.b()) * f) + tsaVar.b());
        }
        int i = usaVar.h;
        if (i != Integer.MIN_VALUE) {
            round = Math.max(round, i);
        }
        int i2 = usaVar.f;
        if (i2 != round) {
            if (usaVar.c(i2) != usaVar.c(round)) {
                ol.X3(usaVar.e);
            }
            usaVar.f = round;
            usaVar.e(round, true);
            qic qicVar = usaVar.n;
            if (qicVar != null) {
                qicVar.a(Integer.valueOf(usaVar.f));
            }
        }
    }

    @Override // b1a
    public final void o(int i) {
        wja wjaVar = (wja) this.b;
        zja zjaVar = wjaVar.L;
        wjaVar.s = i;
        if (wjaVar.w != i) {
            wjaVar.d.clear();
        }
        int i2 = wjaVar.K;
        if (wjaVar.b() != 0 || wjaVar.e.e() || wjaVar.J) {
            zjaVar.o2.b(i2);
        } else {
            zjaVar.H1.e(false, true);
        }
        wjaVar.f();
        int i3 = zja.P2;
        zjaVar.y0(true);
    }

    @Override // sk9
    public final void o1(int i, int i2) {
        lm9 lm9Var;
        lm9 lm9Var2;
        switch (this.a) {
            case 6:
                sn9 sn9Var = ((ik9) this.b).P;
                if (sn9Var != null && (lm9Var = sn9Var.a.R3) != null) {
                    lm9Var.f(i, i2);
                    break;
                }
                break;
            default:
                rn9 rn9Var = ((vo9) this.b).O;
                if (rn9Var != null && (lm9Var2 = rn9Var.a.R3) != null) {
                    lm9Var2.f(i, i2);
                    break;
                }
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        vb1 vb1Var = (vb1) this.b;
        Exception exception = task.getException();
        if (exception != null) {
            vb1Var.resumeWith(new rj9(exception));
        } else if (task.isCanceled()) {
            vb1Var.m(null);
        } else {
            vb1Var.resumeWith(task.getResult());
        }
    }

    @Override // wn9
    public final void onContentChanged() {
        hm9 hm9Var = (hm9) this.b;
        if (hm9Var.z0 != null) {
            boolean p3 = hm9Var.Q.p3();
            hm9Var.M0 = p3;
            hm9Var.z0.h(p3);
            hm9Var.z0.invalidate();
        }
        bk3 bk3Var = hm9Var.z0;
        if (bk3Var != null) {
            bk3Var.setLocked(hm9Var.j0());
        }
        Runnable runnable = hm9Var.N0;
        ol.r(runnable);
        ol.e3(runnable, 1000L);
    }

    @Override // zx4
    public final boolean onDown(MotionEvent motionEvent) {
        Scroller scroller = ((nwb) this.b).c;
        if (scroller == null) {
            return true;
        }
        scroller.abortAnimation();
        return true;
    }

    @Override // zx4
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        nwb nwbVar = (nwb) this.b;
        Scroller scroller = nwbVar.c;
        if (scroller == null) {
            return true;
        }
        scroller.abortAnimation();
        nwbVar.c.fling((int) nwbVar.Z1, 0, Math.round(-f), Math.round(f2), 0, (int) nwbVar.Y1, 0, ConnectionsManager.DEFAULT_DATACENTER_ID);
        nwbVar.z0.postInvalidate();
        return true;
    }

    @Override // zx4
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        nwb nwbVar = (nwb) this.b;
        Scroller scroller = nwbVar.c;
        if (scroller != null) {
            scroller.abortAnimation();
        }
        nwbVar.Z1 = Utilities.i(nwbVar.Z1 + f, nwbVar.Y1, 0.0f);
        nwbVar.X0();
        nwbVar.z0.invalidate();
        return true;
    }

    @Override // zx4
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        jpd jpdVar = (jpd) this.b;
        jpdVar.h = (ufa) obj;
        ta1 ta1Var = jpdVar.g;
        if (ta1Var != null) {
            ta1Var.a();
        }
    }

    @Override // ml9
    public final void p(int i, int i2) {
        lm9 lm9Var;
        hr9 hr9Var = (hr9) this.b;
        gn9 gn9Var = hr9Var.F;
        if (gn9Var == null || hr9Var.a == null || (lm9Var = gn9Var.a.R3) == null) {
            return;
        }
        lm9Var.f(i, i2);
    }

    @Override // sk9
    public final void q() {
        switch (this.a) {
            case 6:
                ik9 ik9Var = (ik9) this.b;
                sn9 sn9Var = ik9Var.P;
                if (sn9Var != null) {
                    sn9Var.a.a4(ik9Var.a);
                    break;
                }
                break;
            default:
                vo9 vo9Var = (vo9) this.b;
                rn9 rn9Var = vo9Var.O;
                if (rn9Var != null) {
                    rn9Var.a.a4(vo9Var.a);
                    break;
                }
                break;
        }
    }

    @Override // wmc
    public final int r(View view) {
        return ad9.y(view) - ((ViewGroup.MarginLayoutParams) ((bd9) view.getLayoutParams())).topMargin;
    }

    @Override // ml9
    public final void s(nl9 nl9Var, int i, int i2) {
        gn9 gn9Var;
        zrb textSelectionHelper;
        hr9 hr9Var = (hr9) this.b;
        if (hr9Var.H || i == i2 || (gn9Var = hr9Var.F) == null || (textSelectionHelper = gn9Var.a.getTextSelectionHelper()) == null) {
            return;
        }
        if (textSelectionHelper.w() && textSelectionHelper.W == hr9Var) {
            return;
        }
        hr9Var.post(new f01((Object) this, (Object) nl9Var, i2, (Object) textSelectionHelper, i, (byte) 5));
    }

    @Override // glc
    public final void t(boolean z, float[] fArr) {
        ((v3a) this.b).W.d(z, fArr);
    }

    @Override // wn9
    public final void v(xn9 xn9Var, View view) {
        hm9 hm9Var = (hm9) this.b;
        cy5 K = cy5.K(hm9Var, view);
        K.b0 = true;
        hm9Var.getParentActivity();
        hm9Var.getResourceProvider();
        hm9Var.y0 = lo9.b(K, hm9Var, xn9Var, false);
    }

    public final void y(ys9 ys9Var) {
        o3c o3cVar = (o3c) this.b;
        o3cVar.b = ys9Var;
        Iterator it = ((LinkedList) o3cVar.c).iterator();
        while (it.hasNext()) {
            ((mdd) it.next()).b();
        }
        ((LinkedList) o3cVar.c).clear();
    }

    @Override // ml9
    public final boolean z(nl9 nl9Var) {
        return false;
    }

    @Override // zx4
    public final void C() {
    }

    @Override // ml9
    public final void G() {
    }

    @Override // wn9
    public final void l() {
    }

    @Override // e4a
    public final void x() {
    }

    @Override // ml9
    public final void P(nl9 nl9Var) {
    }

    @Override // b1a
    public final void X1(ArrayList arrayList) {
    }

    @Override // zx4
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // wn9
    public final void u(int i) {
    }

    @Override // ir5
    public final void w(ImageReceiver imageReceiver) {
    }

    @Override // ir5
    public final void H(int i, Drawable drawable) {
    }

    @Override // wn9
    public final void g(nl9 nl9Var, boolean z) {
    }

    public /* synthetic */ gw8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ gw8(afd afdVar, fi0 fi0Var) {
        this.a = (byte) 27;
        this.b = fi0Var;
    }

    public gw8() {
        this.a = (byte) 1;
        this.b = new uu2((byte) 21);
    }

    public /* synthetic */ gw8(byte b) {
        this.a = b;
    }
}
