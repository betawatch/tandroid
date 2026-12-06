// default package

import android.content.Context;
import android.content.SharedPreferences;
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
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class n59 implements soc, jm9, mp9, dn9, ka4, cnc, t2a, w5a, xr5, OnCompleteListener, oy4, g9, hd8, rg9, OnSuccessListener {
    public final /* synthetic */ byte a;
    public Object b;

    public n59(Context context) {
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
                N();
            }
        } catch (IOException e) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Error creating file in no backup dir: " + e.getMessage());
            }
        }
    }

    @Override // ka4
    public final void B() {
        ((ka4) this.b).B();
    }

    @Override // mp9
    public final void C(np9 np9Var, View view) {
        yn9 yn9Var = (yn9) this.b;
        sy5 K = sy5.K(yn9Var, view);
        K.h0 = true;
        yn9Var.getParentActivity();
        yn9Var.getResourceProvider();
        yn9Var.y0 = bq9.b(K, yn9Var, np9Var, false);
    }

    @Override // t2a
    public final qm6 C0() {
        return null;
    }

    @Override // jm9
    public final ttb D0() {
        switch (this.a) {
            case 5:
                ip9 ip9Var = ((zl9) this.b).P;
                if (ip9Var != null) {
                    return ip9Var.a.getTextSelectionHelper();
                }
                return null;
            default:
                hp9 hp9Var = ((lq9) this.b).O;
                if (hp9Var != null) {
                    return hp9Var.a.getTextSelectionHelper();
                }
                return null;
        }
    }

    @Override // dn9
    public final boolean E(en9 en9Var) {
        return false;
    }

    @Override // mp9
    public final void G() {
        yn9 yn9Var = (yn9) this.b;
        yn9Var.z0(false, true);
        int i = yn9Var.J0;
        yn9Var.C0(i != 2 ? i : 0, true);
    }

    @Override // mp9
    public final sy5 H(View view) {
        return sy5.K((yn9) this.b, view);
    }

    @Override // soc
    public final int I() {
        pe9 pe9Var = (pe9) this.b;
        return pe9Var.n - pe9Var.B();
    }

    @Override // jm9
    public final void I0(CharSequence charSequence) {
        switch (this.a) {
            case 5:
                ip9 ip9Var = ((zl9) this.b).P;
                if (ip9Var != null && charSequence != null && charSequence.length() > 0) {
                    ip9Var.a.B4(charSequence.toString());
                    break;
                }
                break;
            default:
                hp9 hp9Var = ((lq9) this.b).O;
                if (hp9Var != null && charSequence != null && charSequence.length() > 0) {
                    hp9Var.a.B4(charSequence.toString());
                    break;
                }
                break;
        }
    }

    @Override // dn9
    public final void J(CharSequence charSequence) {
        wo9 wo9Var = ((ws9) this.b).F;
        if (wo9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        wo9Var.a.B4(charSequence.toString());
    }

    @Override // mp9
    public final void K() {
        yn9 yn9Var = (yn9) this.b;
        yn9Var.E0();
        hk3 hk3Var = yn9Var.z0;
        if (hk3Var == null) {
            return;
        }
        hk3Var.setLocked(yn9Var.j0());
    }

    @Override // mp9
    public final void L(lp9 lp9Var, View view) {
        yn9 yn9Var = (yn9) this.b;
        sy5 K = sy5.K(yn9Var, view);
        K.h0 = true;
        yn9Var.y0 = bq9.c(K, yn9Var, yn9Var.getParentActivity(), yn9Var.getResourceProvider(), lp9Var, false);
    }

    @Override // jm9
    public final stb L0() {
        switch (this.a) {
            case 5:
                return (zl9) this.b;
            default:
                return (lq9) this.b;
        }
    }

    @Override // dn9
    public final void M(Editable editable) {
        ws9 ws9Var = (ws9) this.b;
        ql0 ql0Var = ws9Var.a;
        if (ql0Var != null) {
            ql0Var.s = true;
            ql0Var.r = ws9Var.r.r2;
        }
        ws9Var.w();
        wo9 wo9Var = ws9Var.F;
        if (wo9Var == null || ws9Var.a == null) {
            return;
        }
        wo9Var.a();
    }

    public final synchronized void N() {
        ((SharedPreferences) this.b).edit().clear().commit();
    }

    public final void O(ou9 ou9Var) {
        j5c j5cVar = (j5c) this.b;
        j5cVar.b = ou9Var;
        Iterator it = ((LinkedList) j5cVar.c).iterator();
        while (it.hasNext()) {
            ((gfd) it.next()).b();
        }
        ((LinkedList) j5cVar.c).clear();
    }

    @Override // soc
    public final View Q(int i) {
        return ((pe9) this.b).q(i);
    }

    @Override // dn9
    public final boolean R(boolean z) {
        return false;
    }

    public final void S(int i) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        View childAt = recyclerView.getChildAt(i);
        if (childAt != null) {
            recyclerView.s(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i);
    }

    @Override // soc
    public final int T(View view) {
        return pe9.v(view) + ((ViewGroup.MarginLayoutParams) ((qe9) view.getLayoutParams())).bottomMargin;
    }

    @Override // jm9
    public final ql0 U0() {
        switch (this.a) {
            case 5:
                return ((zl9) this.b).a;
            default:
                return ((lq9) this.b).a;
        }
    }

    @Override // t2a
    public final qm6 V0() {
        return null;
    }

    @Override // jm9
    public final boolean Z0() {
        switch (this.a) {
            case 5:
                ip9 ip9Var = ((zl9) this.b).P;
                if (ip9Var != null && ip9Var.a.c5()) {
                    break;
                }
                break;
            default:
                hp9 hp9Var = ((lq9) this.b).O;
                if (hp9Var != null && hp9Var.a.c5()) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // mp9
    public final boolean a(float f) {
        yn9 yn9Var = (yn9) this.b;
        FrameLayout frameLayout = yn9Var.w0;
        boolean z = false;
        if (frameLayout != null) {
            frameLayout.getLocationOnScreen(new int[2]);
            if (f >= r3[1]) {
                z = true;
            }
        }
        yn9Var.z0(z, true);
        return z;
    }

    @Override // ka4
    public final p9c a0(int i, int i2) {
        p9c a0 = ((ka4) this.b).a0(i, i2);
        return i2 != 1 ? a0 : new py9(a0);
    }

    @Override // rg9
    public final void accept(Object obj, Object obj2) {
        sgd sgdVar = new sgd((TaskCompletionSource) obj2);
        phd phdVar = (phd) ((vgd) obj).k();
        li0 li0Var = (li0) this.b;
        Parcel e = phdVar.e();
        int i = ahd.a;
        e.writeStrongBinder(sgdVar);
        ahd.c(e, li0Var);
        phdVar.f(e, 1);
    }

    @Override // mp9
    public final void b(kt9 kt9Var, String str) {
        yn9 yn9Var = (yn9) this.b;
        j5c j5cVar = yn9Var.A0;
        if (j5cVar == null) {
            j5cVar = new j5c(new am9(this, (byte) 2), yn9Var.getResourceProvider());
            yn9Var.A0 = j5cVar;
        }
        j5cVar.e(kt9Var, str);
    }

    @Override // mp9
    public final void c(int i) {
        ((yn9) this.b).q0(74, i);
    }

    @Override // jm9, dn9
    public final void d(en9 en9Var) {
        switch (this.a) {
            case 5:
                ip9 ip9Var = ((zl9) this.b).P;
                if (ip9Var != null) {
                    op9 op9Var = ip9Var.a;
                    op9Var.p4(en9Var);
                    op9Var.q3.k(en9Var, true);
                    break;
                }
                break;
            case 6:
            default:
                wo9 wo9Var = ((ws9) this.b).F;
                if (wo9Var != null) {
                    op9 op9Var2 = wo9Var.a;
                    op9Var2.p4(en9Var);
                    op9Var2.q3.k(en9Var, true);
                    break;
                }
                break;
            case 7:
                hp9 hp9Var = ((lq9) this.b).O;
                if (hp9Var != null) {
                    op9 op9Var3 = hp9Var.a;
                    op9Var3.p4(en9Var);
                    op9Var3.q3.k(en9Var, true);
                    break;
                }
                break;
        }
    }

    @Override // mp9
    public final void e() {
        yn9 yn9Var = (yn9) this.b;
        cp9 cp9Var = yn9Var.Q.w3;
        yn9Var.C0((cp9Var != null && cp9Var.w() && yn9Var.Q.L4()) ? 1 : 0, true);
        yn9Var.D0();
        yn9Var.B0();
    }

    @Override // hd8
    public final Object e0(kl9 kl9Var) {
        vz9 vz9Var = (vz9) this.b;
        vz9Var.a = kl9Var;
        return vz9Var;
    }

    @Override // jm9
    public final void e2() {
        switch (this.a) {
            case 5:
                ip9 ip9Var = ((zl9) this.b).P;
                if (ip9Var != null) {
                    ip9Var.a.d4();
                    break;
                }
                break;
            default:
                hp9 hp9Var = ((lq9) this.b).O;
                if (hp9Var != null) {
                    hp9Var.a.d4();
                    break;
                }
                break;
        }
    }

    @Override // mp9
    public final void f() {
        yn9 yn9Var = (yn9) this.b;
        yn9Var.J0 = yn9Var.L0;
        yn9Var.z0(false, false);
        yn9Var.C0(2, true);
    }

    public final void g(ig9 ig9Var) {
        for (int i = 0; i < ig9Var.d; i++) {
            ((HashSet) this.b).add(new mga(((Integer) ig9Var.get(i)).intValue()));
        }
    }

    @Override // jm9
    public final void g1(int i, int i2) {
        co9 co9Var;
        co9 co9Var2;
        switch (this.a) {
            case 5:
                ip9 ip9Var = ((zl9) this.b).P;
                if (ip9Var != null && (co9Var = ip9Var.a.S3) != null) {
                    co9Var.f(i, i2);
                    break;
                }
                break;
            default:
                hp9 hp9Var = ((lq9) this.b).O;
                if (hp9Var != null && (co9Var2 = hp9Var.a.S3) != null) {
                    co9Var2.f(i, i2);
                    break;
                }
                break;
        }
    }

    @Override // w5a
    public final CharSequence getContentDescription() {
        gkc gkcVar;
        pua puaVar = (pua) this.b;
        try {
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(puaVar.s)) {
                sb.append(puaVar.s);
            }
            oua ouaVar = puaVar.r;
            if (ouaVar != null && (gkcVar = ouaVar.e) != null) {
                CharSequence charSequence = (CharSequence) gkcVar.f(0, Integer.valueOf(puaVar.f));
                if (!TextUtils.isEmpty(charSequence)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence);
                }
                CharSequence charSequence2 = (CharSequence) puaVar.r.e.f(-1, Integer.valueOf(puaVar.r.b()));
                CharSequence charSequence3 = (CharSequence) puaVar.r.e.f(1, Integer.valueOf(puaVar.r.a()));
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
            if4.g(th, true);
            return puaVar.s;
        }
    }

    @Override // cnc
    public final boolean h() {
        return ((n5a) this.b).W.i != null;
    }

    @Override // w5a
    public final int h0() {
        oua ouaVar = ((pua) this.b).r;
        if (ouaVar == null) {
            return 0;
        }
        return ouaVar.c != null ? (r0.length - 1) * ouaVar.d : ouaVar.a() - ouaVar.b();
    }

    @Override // dn9
    public final boolean i() {
        ws9 ws9Var = (ws9) this.b;
        wo9 wo9Var = ws9Var.F;
        if (wo9Var == null || ws9Var.a == null) {
            return false;
        }
        return wo9Var.a.c5();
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
    /* JADX WARN: Removed duplicated region for block: B:290:0x05c2 A[Catch: pi2 | pr4 -> 0x0653, TryCatch #4 {pi2 | pr4 -> 0x0653, blocks: (B:287:0x05a8, B:288:0x05be, B:290:0x05c2, B:291:0x05c5, B:293:0x05c9, B:295:0x05d3, B:297:0x05d9, B:302:0x05de), top: B:286:0x05a8 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final uo3 j(fj2 fj2Var) {
        bl4 bl4Var;
        bl4 bl4Var2;
        bl4 bl4Var3;
        float f;
        float f2;
        zj zjVar;
        float f3;
        float f4;
        float f5;
        byte b;
        ml9[] ml9VarArr;
        pi2 pi2Var;
        vk0 vk0Var;
        int i;
        zb3 zb3Var;
        int i2;
        lcf lcfVar;
        uo3 uo3Var;
        ArrayList arrayList;
        String str;
        int i3;
        boolean z;
        double d;
        double abs;
        int i4;
        int i5;
        int i6;
        bu9 bu9Var = (bu9) this.b;
        vk0 vk0Var2 = (vk0) fj2Var.c;
        if (vk0Var2 == null) {
            vk0Var2 = ((f27) fj2Var.b).J();
            fj2Var.c = vk0Var2;
        }
        in6 in6Var = new in6(vk0Var2);
        int i7 = 0;
        dl4 dl4Var = new dl4(vk0Var2, (byte) 0);
        ArrayList arrayList2 = (ArrayList) dl4Var.c;
        int i8 = vk0Var2.b;
        int i9 = vk0Var2.a;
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
                if (vk0Var2.b(i16, i12)) {
                    if (i17 == i14) {
                        i7++;
                    }
                    iArr[i7] = iArr[i7] + i14;
                    i4 = i13;
                } else if (i17 != 0) {
                    i4 = i13;
                    iArr[i7] = iArr[i7] + 1;
                } else if (i7 == i13) {
                    if (!dl4.s(iArr)) {
                        i4 = i13;
                        int i18 = i14;
                        iArr[0] = iArr[2];
                        iArr[i18] = iArr[i15];
                        iArr[2] = iArr[i4];
                        iArr[i15] = i18;
                        iArr[i4] = 0;
                    } else if (dl4Var.w(i12, i16, iArr)) {
                        if (dl4Var.a) {
                            z2 = dl4Var.x();
                            i4 = i13;
                            i5 = 2;
                        } else {
                            if (arrayList2.size() > i14) {
                                int size = arrayList2.size();
                                int i19 = 0;
                                bl4 bl4Var4 = null;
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
                                    bl4 bl4Var5 = (bl4) obj;
                                    int i20 = size;
                                    if (bl4Var5.d >= 2) {
                                        if (bl4Var4 != null) {
                                            dl4Var.a = true;
                                            i5 = 2;
                                            i6 = ((int) (Math.abs(bl4Var4.a - bl4Var5.a) - Math.abs(bl4Var4.b - bl4Var5.b))) / 2;
                                            break;
                                        }
                                        bl4Var4 = bl4Var5;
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
            if (dl4.s(iArr) && dl4Var.w(i12, i9, iArr)) {
                int i21 = iArr[0];
                if (dl4Var.a) {
                    z2 = dl4Var.x();
                }
                i10 = i21;
            }
            i12 += i10;
            c = c2;
            i11 = i15;
            i7 = 0;
        }
        if (arrayList2.size() < i11) {
            throw it7.a();
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            if (((bl4) it.next()).d < 2) {
                it.remove();
            }
        }
        Collections.sort(arrayList2, dl4.e);
        bl4[] bl4VarArr = new bl4[3];
        int i22 = 0;
        double d2 = Double.MAX_VALUE;
        for (int i23 = 2; i22 < arrayList2.size() - i23; i23 = 2) {
            bl4 bl4Var6 = (bl4) arrayList2.get(i22);
            float f6 = bl4Var6.c;
            i22++;
            int i24 = i22;
            while (i24 < arrayList2.size() - 1) {
                bl4 bl4Var7 = (bl4) arrayList2.get(i24);
                double K = dl4.K(bl4Var6, bl4Var7);
                i24++;
                for (int i25 = i24; i25 < arrayList2.size(); i25++) {
                    bl4 bl4Var8 = (bl4) arrayList2.get(i25);
                    if (bl4Var8.c <= 1.4f * f6) {
                        double K2 = dl4.K(bl4Var7, bl4Var8);
                        double K3 = dl4.K(bl4Var6, bl4Var8);
                        if (K < K2) {
                            if (K2 <= K3) {
                                K3 = K2;
                                K2 = K3;
                            } else if (K >= K3) {
                                d = K3;
                                K3 = K;
                                abs = Math.abs(K2 - (d * 2.0d)) + Math.abs(K2 - (K3 * 2.0d));
                                if (abs >= d2) {
                                    bl4VarArr[0] = bl4Var6;
                                    bl4VarArr[1] = bl4Var7;
                                    bl4VarArr[2] = bl4Var8;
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
            throw it7.a();
        }
        float a = ml9.a(bl4VarArr[0], bl4VarArr[1]);
        float a2 = ml9.a(bl4VarArr[1], bl4VarArr[2]);
        float a3 = ml9.a(bl4VarArr[0], bl4VarArr[2]);
        if (a2 >= a && a2 >= a3) {
            bl4Var = bl4VarArr[0];
            bl4Var2 = bl4VarArr[1];
            bl4Var3 = bl4VarArr[2];
        } else if (a3 < a2 || a3 < a) {
            bl4Var = bl4VarArr[2];
            bl4Var2 = bl4VarArr[0];
            bl4Var3 = bl4VarArr[1];
        } else {
            bl4Var = bl4VarArr[1];
            bl4Var2 = bl4VarArr[0];
            bl4Var3 = bl4VarArr[2];
        }
        float f7 = bl4Var.a;
        float f8 = bl4Var.b;
        if (ez6.B(bl4Var2.a, f7, bl4Var3.b - f8, (bl4Var2.b - f8) * (bl4Var3.a - f7)) < 0.0f) {
            bl4 bl4Var9 = bl4Var3;
            bl4Var3 = bl4Var2;
            bl4Var2 = bl4Var9;
        }
        bl4VarArr[0] = bl4Var2;
        bl4VarArr[1] = bl4Var;
        bl4VarArr[2] = bl4Var3;
        float y = in6Var.y(bl4Var, bl4Var3);
        float f9 = bl4Var.a;
        float f10 = bl4Var3.b;
        float f11 = bl4Var3.a;
        float y2 = in6Var.y(bl4Var, bl4Var2);
        float f12 = bl4Var2.b;
        float f13 = bl4Var2.a;
        float f14 = (y2 + y) / 2.0f;
        if (f14 < 1.0f) {
            throw it7.a();
        }
        float a4 = ml9.a(bl4Var, bl4Var3) / f14;
        int i26 = (int) (a4 + (a4 < 0.0f ? -0.5f : 0.5f));
        float a5 = ml9.a(bl4Var, bl4Var2) / f14;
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
        int[] iArr2 = ulc.e;
        if (i30 % 4 != 1) {
            throw pr4.a();
        }
        try {
            ulc c3 = ulc.c((i30 - 17) / 4);
            int i31 = (c3.a << 2) + 10;
            if (c3.b.length > 0) {
                float f15 = (f11 - f9) + f13;
                f2 = f11;
                float f16 = (f10 - f8) + f12;
                float f17 = 1.0f - (3.0f / i31);
                int A = (int) xg4.A(f15, f9, f17, f9);
                int A2 = (int) xg4.A(f16, f8, f17, f8);
                f = f9;
                for (int i32 = 4; i32 <= 16; i32 <<= 1) {
                    try {
                        zjVar = in6Var.a0(f14, i32, A, A2);
                        break;
                    } catch (it7 unused) {
                    }
                }
            } else {
                f = f9;
                f2 = f11;
            }
            zjVar = null;
            float f18 = i30 - 3.5f;
            if (zjVar != null) {
                f3 = zjVar.a;
                f4 = zjVar.b;
                f5 = f18 - 3.0f;
            } else {
                f3 = (f2 - f) + f13;
                f4 = (f10 - f8) + f12;
                f5 = f18;
            }
            float f19 = f4;
            float f20 = bl4Var.a;
            float f21 = bl4Var.b;
            float f22 = bl4Var3.a;
            float f23 = bl4Var3.b;
            float f24 = bl4Var2.a;
            float f25 = bl4Var2.b;
            rd8 a6 = rd8.a(3.5f, 3.5f, f18, 3.5f, f5, f5, 3.5f, f18);
            zj zjVar2 = zjVar;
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
            rd8 a7 = rd8.a(f20, f21, f22, f23, f3, f19, f24, f25);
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
                throw it7.a();
            }
            vk0 vk0Var3 = new vk0(i30, i30);
            int i33 = i30 << 1;
            bl4 bl4Var10 = bl4Var;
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
                bl4 bl4Var11 = bl4Var2;
                int i39 = 0;
                while (i39 < i38) {
                    float f66 = fArr[i39];
                    int i40 = i39 + 1;
                    int i41 = i39;
                    float f67 = fArr[i40];
                    bl4 bl4Var12 = bl4Var3;
                    float g = gu2.g(f63, f67, f62 * f66, f64);
                    fArr[i41] = (((f51 * f67) + (f50 * f66)) + f52) / g;
                    fArr[i40] = (((f67 * f57) + (f66 * f56)) + f58) / g;
                    i39 = i41 + 2;
                    bl4Var3 = bl4Var12;
                }
                bl4 bl4Var13 = bl4Var3;
                int i42 = vk0Var2.b;
                float f68 = f63;
                int i43 = 0;
                boolean z3 = true;
                while (i43 < i38 && z3) {
                    int i44 = (int) fArr[i43];
                    int i45 = i43 + 1;
                    int i46 = i38;
                    int i47 = (int) fArr[i45];
                    int i48 = i43;
                    if (i44 < -1 || i44 > i9 || i47 < -1 || i47 > i42) {
                        throw it7.a();
                    }
                    if (i44 == -1) {
                        fArr[i48] = 0.0f;
                    } else if (i44 == i9) {
                        fArr[i48] = i9 - 1;
                    } else {
                        z = false;
                        if (i47 != -1) {
                            fArr[i45] = 0.0f;
                        } else if (i47 == i42) {
                            fArr[i45] = i42 - 1;
                        } else {
                            z3 = z;
                            i43 = i48 + 2;
                            i38 = i46;
                        }
                        z3 = true;
                        i43 = i48 + 2;
                        i38 = i46;
                    }
                    z = true;
                    if (i47 != -1) {
                    }
                    z3 = true;
                    i43 = i48 + 2;
                    i38 = i46;
                }
                int i49 = i33 - 2;
                boolean z4 = true;
                while (i49 >= 0 && z4) {
                    int i50 = (int) fArr[i49];
                    int i51 = i49 + 1;
                    int i52 = i49;
                    int i53 = (int) fArr[i51];
                    if (i50 < -1 || i50 > i9 || i53 < -1 || i53 > i42) {
                        throw it7.a();
                    }
                    if (i50 == -1) {
                        fArr[i52] = 0.0f;
                    } else if (i50 == i9) {
                        fArr[i52] = i9 - 1;
                    } else {
                        z4 = false;
                        if (i53 != -1) {
                            fArr[i51] = 0.0f;
                        } else if (i53 == i42) {
                            fArr[i51] = i42 - 1;
                        } else {
                            i49 = i52 - 2;
                        }
                        z4 = true;
                        i49 = i52 - 2;
                    }
                    z4 = true;
                    if (i53 != -1) {
                    }
                    z4 = true;
                    i49 = i52 - 2;
                }
                for (int i54 = 0; i54 < i33; i54 += 2) {
                    try {
                        if (vk0Var2.b((int) fArr[i54], (int) fArr[i54 + 1])) {
                            vk0Var3.c(i54 / 2, i34);
                        }
                    } catch (ArrayIndexOutOfBoundsException unused2) {
                        throw it7.a();
                    }
                }
                i34++;
                i30 = i35;
                bl4Var2 = bl4Var11;
                f63 = f68;
                bl4Var3 = bl4Var13;
            }
            bl4 bl4Var14 = bl4Var2;
            bl4 bl4Var15 = bl4Var3;
            if (zjVar2 == null) {
                b = 3;
                ml9VarArr = new ml9[]{bl4Var14, bl4Var10, bl4Var15};
            } else {
                b = 3;
                ml9VarArr = new ml9[]{bl4Var14, bl4Var10, bl4Var15, zjVar2};
            }
            ml9[] ml9VarArr2 = ml9VarArr;
            dl4 dl4Var2 = new dl4(vk0Var3, b);
            try {
                zb3Var = bu9Var.k(dl4Var2);
            } catch (pi2 e) {
                pi2Var = e;
                e = null;
                try {
                    dl4Var2.E();
                    dl4Var2.c = null;
                    dl4Var2.d = null;
                    dl4Var2.a = true;
                    dl4Var2.D();
                    dl4Var2.C();
                    vk0Var = (vk0) dl4Var2.b;
                    i = 0;
                    while (i < vk0Var.a) {
                        int i55 = i + 1;
                        for (int i56 = i55; i56 < vk0Var.b; i56++) {
                            if (vk0Var.b(i, i56) != vk0Var.b(i56, i)) {
                                vk0Var.a(i56, i);
                                vk0Var.a(i, i56);
                            }
                        }
                        i = i55;
                    }
                    zb3 k = bu9Var.k(dl4Var2);
                    k.e = new lcf((byte) 24);
                    zb3Var = k;
                    i2 = zb3Var.f;
                    lcfVar = zb3Var.e;
                    if (lcfVar != null) {
                    }
                    uo3Var = new uo3(zb3Var.a, ml9VarArr2);
                    arrayList = zb3Var.b;
                    if (arrayList != null) {
                    }
                    str = zb3Var.c;
                    if (str != null) {
                    }
                    if (i2 >= 0) {
                        uo3Var.D(ll9.d, Integer.valueOf(i3));
                        uo3Var.D(ll9.e, Integer.valueOf(i2));
                    }
                    uo3Var.D(ll9.c, zb3Var.d);
                    uo3Var.D(ll9.f, "]Q" + ((int) zb3Var.h));
                    return uo3Var;
                } catch (pi2 | pr4 unused3) {
                    if (e != null) {
                        throw e;
                    }
                    throw pi2Var;
                }
            } catch (pr4 e2) {
                e = e2;
                pi2Var = null;
                dl4Var2.E();
                dl4Var2.c = null;
                dl4Var2.d = null;
                dl4Var2.a = true;
                dl4Var2.D();
                dl4Var2.C();
                vk0Var = (vk0) dl4Var2.b;
                i = 0;
                while (i < vk0Var.a) {
                }
                zb3 k2 = bu9Var.k(dl4Var2);
                k2.e = new lcf((byte) 24);
                zb3Var = k2;
                i2 = zb3Var.f;
                lcfVar = zb3Var.e;
                if (lcfVar != null) {
                }
                uo3Var = new uo3(zb3Var.a, ml9VarArr2);
                arrayList = zb3Var.b;
                if (arrayList != null) {
                }
                str = zb3Var.c;
                if (str != null) {
                }
                if (i2 >= 0) {
                }
                uo3Var.D(ll9.c, zb3Var.d);
                uo3Var.D(ll9.f, "]Q" + ((int) zb3Var.h));
                return uo3Var;
            }
            i2 = zb3Var.f;
            lcfVar = zb3Var.e;
            if (lcfVar != null) {
                lcfVar.getClass();
                if (ml9VarArr2.length >= 3) {
                    ml9 ml9Var = ml9VarArr2[0];
                    ml9VarArr2[0] = ml9VarArr2[2];
                    ml9VarArr2[2] = ml9Var;
                }
            }
            uo3Var = new uo3(zb3Var.a, ml9VarArr2);
            arrayList = zb3Var.b;
            if (arrayList != null) {
                uo3Var.D(ll9.a, arrayList);
            }
            str = zb3Var.c;
            if (str != null) {
                uo3Var.D(ll9.b, str);
            }
            if (i2 >= 0 && (i3 = zb3Var.g) >= 0) {
                uo3Var.D(ll9.d, Integer.valueOf(i3));
                uo3Var.D(ll9.e, Integer.valueOf(i2));
            }
            uo3Var.D(ll9.c, zb3Var.d);
            uo3Var.D(ll9.f, "]Q" + ((int) zb3Var.h));
            return uo3Var;
        } catch (IllegalArgumentException unused4) {
            throw pr4.a();
        }
    }

    @Override // ka4
    public final void l0(c6a c6aVar) {
        ((ka4) this.b).l0(c6aVar);
    }

    @Override // dn9
    public final void m(int i, int i2) {
        co9 co9Var;
        ws9 ws9Var = (ws9) this.b;
        wo9 wo9Var = ws9Var.F;
        if (wo9Var == null || ws9Var.a == null || (co9Var = wo9Var.a.S3) == null) {
            return;
        }
        co9Var.f(i, i2);
    }

    @Override // w5a
    public final void n(boolean z, float f) {
        int round;
        pua puaVar = (pua) this.b;
        oua ouaVar = puaVar.r;
        if (ouaVar == null || puaVar.n == null) {
            return;
        }
        if (ouaVar.c != null) {
            double length = f * (r0.length - 1);
            int j = Utilities.j((int) Math.floor(length), puaVar.r.c.length - 1, 0);
            int j2 = Utilities.j((int) Math.ceil(length), puaVar.r.c.length - 1, 0);
            int[] iArr = puaVar.r.c;
            round = Math.round(ul.W1(Math.round(((float) (length - Math.floor(length))) * puaVar.r.d) / puaVar.r.d, iArr[j], iArr[j2]));
        } else {
            round = Math.round(((puaVar.r.a() - puaVar.r.b()) * f) + ouaVar.b());
        }
        int i = puaVar.h;
        if (i != Integer.MIN_VALUE) {
            round = Math.max(round, i);
        }
        int i2 = puaVar.f;
        if (i2 != round) {
            if (puaVar.c(i2) != puaVar.c(round)) {
                ul.Y3(puaVar.e);
            }
            puaVar.f = round;
            puaVar.e(round, true);
            mkc mkcVar = puaVar.n;
            if (mkcVar != null) {
                mkcVar.a(Integer.valueOf(puaVar.f));
            }
        }
    }

    @Override // jm9
    public final void o() {
        switch (this.a) {
            case 5:
                zl9 zl9Var = (zl9) this.b;
                ip9 ip9Var = zl9Var.P;
                if (ip9Var != null) {
                    ip9Var.a.a4(zl9Var.a);
                    break;
                }
                break;
            default:
                lq9 lq9Var = (lq9) this.b;
                hp9 hp9Var = lq9Var.O;
                if (hp9Var != null) {
                    hp9Var.a.a4(lq9Var.a);
                    break;
                }
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        bc1 bc1Var = (bc1) this.b;
        Exception exception = task.getException();
        if (exception != null) {
            bc1Var.resumeWith(new il9(exception));
        } else if (task.isCanceled()) {
            bc1Var.m(null);
        } else {
            bc1Var.resumeWith(task.getResult());
        }
    }

    @Override // mp9
    public final void onContentChanged() {
        yn9 yn9Var = (yn9) this.b;
        if (yn9Var.z0 != null) {
            boolean p3 = yn9Var.Q.p3();
            yn9Var.M0 = p3;
            yn9Var.z0.h(p3);
            yn9Var.z0.invalidate();
        }
        hk3 hk3Var = yn9Var.z0;
        if (hk3Var != null) {
            hk3Var.setLocked(yn9Var.j0());
        }
        Runnable runnable = yn9Var.N0;
        ul.r(runnable);
        ul.f3(runnable, 1000L);
    }

    @Override // oy4
    public final boolean onDown(MotionEvent motionEvent) {
        Scroller scroller = ((jyb) this.b).c;
        if (scroller == null) {
            return true;
        }
        scroller.abortAnimation();
        return true;
    }

    @Override // oy4
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        jyb jybVar = (jyb) this.b;
        Scroller scroller = jybVar.c;
        if (scroller == null) {
            return true;
        }
        scroller.abortAnimation();
        jybVar.c.fling((int) jybVar.Z1, 0, Math.round(-f), Math.round(f2), 0, (int) jybVar.Y1, 0, ConnectionsManager.DEFAULT_DATACENTER_ID);
        jybVar.z0.postInvalidate();
        return true;
    }

    @Override // oy4
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        jyb jybVar = (jyb) this.b;
        Scroller scroller = jybVar.c;
        if (scroller != null) {
            scroller.abortAnimation();
        }
        jybVar.Z1 = Utilities.i(jybVar.Z1 + f, jybVar.Y1, 0.0f);
        jybVar.X0();
        jybVar.z0.invalidate();
        return true;
    }

    @Override // oy4
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        drd drdVar = (drd) this.b;
        drdVar.h = (mha) obj;
        za1 za1Var = drdVar.g;
        if (za1Var != null) {
            za1Var.a();
        }
    }

    @Override // t2a
    public final void p(int i) {
        nla nlaVar = (nla) this.b;
        qla qlaVar = nlaVar.L;
        nlaVar.s = i;
        if (nlaVar.w != i) {
            nlaVar.d.clear();
        }
        int i2 = nlaVar.K;
        if (nlaVar.b() != 0 || nlaVar.e.e() || nlaVar.J) {
            qlaVar.o2.b(i2);
        } else {
            qlaVar.H1.e(false, true);
        }
        nlaVar.f();
        int i3 = qla.P2;
        qlaVar.y0(true);
    }

    @Override // dn9
    public final void q(en9 en9Var, int i, int i2) {
        wo9 wo9Var;
        ttb textSelectionHelper;
        ws9 ws9Var = (ws9) this.b;
        if (ws9Var.H || i == i2 || (wo9Var = ws9Var.F) == null || (textSelectionHelper = wo9Var.a.getTextSelectionHelper()) == null) {
            return;
        }
        if (textSelectionHelper.w() && textSelectionHelper.W == ws9Var) {
            return;
        }
        ws9Var.post(new l01((Object) this, (Object) en9Var, i2, (Object) textSelectionHelper, i, (byte) 5));
    }

    @Override // soc
    public final int r(View view) {
        return pe9.y(view) - ((ViewGroup.MarginLayoutParams) ((qe9) view.getLayoutParams())).topMargin;
    }

    @Override // jm9
    public final void r1() {
        switch (this.a) {
            case 5:
                ip9 ip9Var = ((zl9) this.b).P;
                if (ip9Var != null) {
                    op9 op9Var = ip9Var.a;
                    co9 co9Var = op9Var.S3;
                    if (co9Var != null) {
                        co9Var.g();
                    }
                    op9Var.q3.onContentChanged();
                    break;
                }
                break;
            default:
                hp9 hp9Var = ((lq9) this.b).O;
                if (hp9Var != null) {
                    op9 op9Var2 = hp9Var.a;
                    co9 co9Var2 = op9Var2.S3;
                    if (co9Var2 != null) {
                        co9Var2.g();
                    }
                    op9Var2.q3.onContentChanged();
                    break;
                }
                break;
        }
    }

    @Override // cnc
    public final void s(boolean z, float[] fArr) {
        ((n5a) this.b).W.d(z, fArr);
    }

    @Override // t2a
    public final boolean s1(int i) {
        return i == ((nla) this.b).r;
    }

    @Override // mp9
    public final void u(ql0 ql0Var) {
        yn9 yn9Var = (yn9) this.b;
        if (ql0Var != null && (ql0Var.b instanceof TL_iv.pageBlockMap) && ul.J1(yn9Var)) {
            b32 b32Var = new b32(yn9Var.getParentActivity(), yn9Var, false, false, false, yn9Var.getResourceProvider());
            b32Var.d3 = new esf((byte) 24);
            b32Var.Q0 = true;
            b32Var.B2.setVisibility(8);
            b32Var.v4 = new db8((Object) yn9Var, (Object) ql0Var, (Object) b32Var, (byte) 6);
            b32Var.v0();
            b32Var.show();
        }
    }

    @Override // dn9
    public final boolean w(en9 en9Var) {
        return false;
    }

    @Override // xr5
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        d99 y;
        boolean[] zArr = (boolean[]) this.b;
        if (!z || (y = imageReceiver.y()) == null) {
            return;
        }
        byte b = 0;
        if (zArr[0]) {
            return;
        }
        y.J(0, false, false);
        ul.e3(new gm1(y, b));
        zArr[0] = true;
    }

    @Override // soc
    public final int z() {
        return ((pe9) this.b).F();
    }

    @Override // oy4
    public final void A() {
    }

    @Override // dn9
    public final void F() {
    }

    @Override // mp9
    public final void l() {
    }

    @Override // w5a
    public final void x() {
    }

    @Override // dn9
    public final void P(en9 en9Var) {
    }

    @Override // t2a
    public final void W1(ArrayList arrayList) {
    }

    @Override // oy4
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // xr5
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override // mp9
    public final void v(int i) {
    }

    @Override // xr5
    public final void D(int i, Drawable drawable) {
    }

    @Override // mp9
    public final void k(en9 en9Var, boolean z) {
    }

    public /* synthetic */ n59(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ n59(ugd ugdVar, li0 li0Var) {
        this.a = (byte) 28;
        this.b = li0Var;
    }

    public n59(byte b) {
        this.a = b;
        switch (b) {
            case 12:
                this.b = new HashSet();
                break;
            default:
                this.b = new bu9((byte) 20);
                break;
        }
    }

    public /* synthetic */ n59(byte b, boolean z) {
        this.a = b;
    }
}
