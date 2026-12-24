// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.FilesMigrationService;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class da1 extends e implements f38 {
    public static volatile boolean l0 = false;
    public static long m0;
    public static Long n0;
    public static Long o0;
    public static Long p0;
    public long H;
    public long I;
    public long J;
    public long K;
    public long L;
    public long M;
    public final long N;
    public boolean O;
    public boolean P;
    public o91 Q;
    public FrameLayout R;
    public View S;
    public int T;
    public int U;
    public int V;
    public fp0 W;
    public fp0 X;
    public int[] Y;
    public float[] Z;
    public ba1 a;
    public aa1 a0;
    public ew b;
    public q91 b0;
    public ef c;
    public u91 c0;
    public final boolean[] d;
    public rl3 d0;
    public long e;
    public long e0;
    public long f;
    public s3b f0;
    public c8 g0;
    public long h;
    public ha1 h0;
    public final ArrayList i0;
    public final ArrayList j0;
    public boolean k0;
    public long n;
    public long r;
    public long s;
    public long w;
    public long x;
    public long y;

    public da1() {
        super(null);
        this.d = new boolean[]{true, true, true, true, true, true, true, true, true, true, true};
        this.e = -1L;
        this.f = -1L;
        this.h = -1L;
        this.n = -1L;
        this.r = -1L;
        this.s = -1L;
        this.w = -1L;
        this.x = -1L;
        this.y = -1L;
        this.H = -1L;
        this.I = -1L;
        this.J = -1L;
        this.K = -1L;
        this.L = -1L;
        this.M = -1L;
        this.N = -1L;
        this.O = true;
        this.P = true;
        this.V = -1;
        this.i0 = new ArrayList();
        this.j0 = new ArrayList();
    }

    public static boolean B0(int i, String str) {
        if (str == null || ok4.k(i) == null) {
            return false;
        }
        return str.contains(ok4.k(i).getAbsolutePath());
    }

    public static void k0(kyc kycVar) {
        Long l = n0;
        if (l != null) {
            kycVar.a(l);
            if (System.currentTimeMillis() - m0 < 5000) {
                return;
            }
        }
        Utilities.f.b(new iq0(kycVar, (byte) 3));
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void l0(String str, int i, int[] iArr, l91 l91Var) {
        File[] listFiles;
        int q0 = q0(i, str);
        if (iArr == null) {
            iArr = new int[]{0};
        }
        File file = new File(str);
        if (!file.exists() || (listFiles = file.listFiles()) == null) {
            return;
        }
        for (File file2 : listFiles) {
            String name = file2.getName();
            if (!".".equals(name)) {
                if (i > 0 && name.length() >= 4) {
                    String lowerCase = name.toLowerCase();
                    boolean z = lowerCase.endsWith(".mp3") || lowerCase.endsWith(".m4a");
                    boolean z2 = lowerCase.endsWith(".tgs") || lowerCase.endsWith(".webm");
                    boolean z3 = lowerCase.endsWith(".tmp") || lowerCase.endsWith(".temp") || lowerCase.endsWith(".preload");
                    if (z) {
                        if (i == 1) {
                        }
                        if (z2) {
                            if (i == 3) {
                            }
                            if (z3) {
                            }
                        } else {
                            if (i == 5) {
                            }
                            if (z3) {
                                if (i == 4) {
                                }
                            } else if (i == 5) {
                            }
                        }
                    } else {
                        if (i == 2) {
                        }
                        if (z2) {
                        }
                    }
                }
                if (!file2.isDirectory()) {
                    file2.delete();
                    int i2 = iArr[0] + 1;
                    iArr[0] = i2;
                    if (l91Var != null) {
                        l91Var.a(Float.valueOf(i2 / q0));
                    }
                } else if (!"drafts".equals(file2.getName())) {
                    l0(rl4.r(str, "/", name), i, iArr, l91Var);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int q0(int i, String str) {
        File[] listFiles;
        File file = new File(str);
        if (!file.exists() || (listFiles = file.listFiles()) == null) {
            return 0;
        }
        int i2 = 0;
        for (File file2 : listFiles) {
            String name = file2.getName();
            if (!".".equals(name)) {
                if (i > 0 && name.length() >= 4) {
                    String lowerCase = name.toLowerCase();
                    boolean z = lowerCase.endsWith(".mp3") || lowerCase.endsWith(".m4a");
                    boolean z2 = lowerCase.endsWith(".tgs") || lowerCase.endsWith(".webm");
                    boolean z3 = lowerCase.endsWith(".tmp") || lowerCase.endsWith(".temp") || lowerCase.endsWith(".preload");
                    if (z) {
                        if (i == 1) {
                        }
                        if (z2) {
                            if (i == 3) {
                            }
                            if (z3) {
                            }
                        } else {
                            if (i == 5) {
                            }
                            if (z3) {
                                if (i == 4) {
                                }
                            } else if (i == 5) {
                            }
                        }
                    } else {
                        if (i == 2) {
                        }
                        if (z2) {
                        }
                    }
                }
                i2 = file2.isDirectory() ? i2 + q0(i, str + "/" + name) : i2 + 1;
            }
        }
        return i2;
    }

    public static String s0(float f) {
        if (f < 0.001f) {
            return String.format("<%.1f%%", Float.valueOf(0.1f));
        }
        float round = Math.round(f * 100.0f);
        return round <= 0.0f ? String.format("<%d%%", 1) : String.format("%d%%", Integer.valueOf((int) round));
    }

    public static void t0(pc2 pc2Var) {
        Long l;
        Long l2 = o0;
        if (l2 == null || (l = p0) == null) {
            Utilities.f.b(new qu0(pc2Var, (byte) 16));
        } else {
            pc2Var.a(l2, l);
        }
    }

    public static long u0(File file, int i) {
        if (file == null || l0) {
            return 0L;
        }
        if (file.isDirectory()) {
            return Utilities.getDirSize(file.getAbsolutePath(), i, false);
        }
        if (file.isFile()) {
            return file.length();
        }
        return 0L;
    }

    public final /* synthetic */ void A0(float f) {
        this.simpleActionBar.setTitlesAlpha(f);
        H0();
        this.fragmentView.invalidate();
    }

    public final void C0(int i, int i2) {
        this.T = i;
        this.U = i2;
        ew ewVar = this.b;
        if (ewVar != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight() / 2;
            int z = y50.z(48.0f, i, -cn.M(8.0f));
            int z2 = y50.z(48.0f, i2, -cn.M(8.0f));
            cn.z3(ewVar, 0, z, 0, z2);
            ewVar.setPadding(0, (currentActionBarHeight + i) - z, 0, i2 - z2);
            View view = this.S;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.height = cn.M(44.0f) + a.getCurrentActionBarHeight() + i;
                this.S.setLayoutParams(layoutParams);
                H0();
            }
            if (this.f0 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
                this.f0.A(-marginLayoutParams.topMargin, -marginLayoutParams.bottomMargin);
                s3b s3bVar = this.f0;
                s3bVar.C();
                s3bVar.requestLayout();
                s3bVar.invalidate();
            }
        }
    }

    public final long D0(int i) {
        switch (i) {
            case 0:
                return this.y;
            case 1:
                return this.H;
            case 2:
                return this.r;
            case 3:
                return this.x;
            case 4:
                return this.s;
            case 5:
                return this.w;
            case 6:
                return this.J;
            case 7:
                return this.f;
            case 8:
                return this.n;
            case 9:
                return this.I;
            default:
                return 0L;
        }
    }

    public final void E0(View view) {
        int i;
        int i2;
        int i3;
        boolean w0 = w0();
        boolean[] zArr = this.d;
        ArrayList arrayList = this.j0;
        if (w0) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                y91 y91Var = (y91) arrayList.get(i4);
                if (y91Var.a != 11 || y91Var.i || (i3 = y91Var.f) < 0 || !zArr[i3]) {
                }
            }
            tz0.H.a();
            if (view != null) {
                cn.E3(-3.0f, view, null);
                return;
            }
            return;
        }
        if (this.P) {
            int length = zArr.length;
            boolean[] zArr2 = new boolean[length];
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                y91 y91Var2 = (y91) arrayList.get(i5);
                if (y91Var2.a == 11 && !y91Var2.i && (i2 = y91Var2.f) >= 0) {
                    zArr2[i2] = true;
                }
            }
            for (int i6 = 0; i6 < length; i6++) {
                if (!zArr2[i6]) {
                    zArr[i6] = !w0;
                }
            }
        } else {
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                y91 y91Var3 = (y91) arrayList.get(i7);
                if (y91Var3.a == 11 && y91Var3.i && (i = y91Var3.f) >= 0) {
                    zArr[i] = !w0;
                }
            }
        }
        for (int i8 = 0; i8 < this.b.getChildCount(); i8++) {
            View childAt = this.b.getChildAt(i8);
            if (childAt instanceof jl2) {
                this.b.getClass();
                int U = RecyclerView.U(childAt);
                if (U >= 0) {
                    y91 y91Var4 = (y91) arrayList.get(U);
                    if (y91Var4.a == 11) {
                        int i9 = y91Var4.f;
                        if (i9 < 0) {
                            ((jl2) childAt).c(!w0, true);
                        } else {
                            ((jl2) childAt).c(zArr[i9], true);
                        }
                    }
                }
            }
        }
        G0();
    }

    public final void F0() {
        String G;
        int size = this.h0.j.size();
        o91 o91Var = this.Q;
        boolean z = false;
        if (size <= 0) {
            o91Var.f(false);
            return;
        }
        if (o91Var != null) {
            boolean isEmpty = this.h0.l.isEmpty();
            ha1 ha1Var = this.h0;
            if (isEmpty) {
                G = xo6.G(ha1Var.j.size(), "Files", Integer.valueOf(this.h0.j.size()));
            } else {
                ArrayList arrayList = ha1Var.b;
                int size2 = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size2) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    w91 w91Var = (w91) obj;
                    if (this.h0.l.contains(Long.valueOf(w91Var.a))) {
                        i += w91Var.b;
                    }
                }
                int size3 = this.h0.j.size() - i;
                ha1 ha1Var2 = this.h0;
                G = size3 > 0 ? yz6.m(xo6.G(ha1Var2.l.size(), "Chats", Integer.valueOf(this.h0.l.size())), ", ", xo6.G(size3, "Files", Integer.valueOf(size3))) : xo6.G(ha1Var2.l.size(), "Chats", Integer.valueOf(this.h0.l.size()));
            }
            String j0 = cn.j0(this.h0.k, false, false);
            v4b v4bVar = this.simpleActionBar;
            boolean z2 = xo6.a0;
            v4bVar.B();
            v4bVar.f.c(j0, !z2 && v4bVar.N() && v4bVar.R, true);
            v4b v4bVar2 = this.simpleActionBar;
            boolean z3 = xo6.a0;
            v4bVar2.B();
            if (v4bVar2.h == null) {
                if (!TextUtils.isEmpty(G)) {
                    kp kpVar = new kp(v4bVar2.getContext(), true, true, true);
                    v4bVar2.h = kpVar;
                    kpVar.setTextSize(cn.M(14.0f));
                    v4bVar2.h.setTextColor(v4bVar2.t0);
                    v4bVar2.h.setGravity(19);
                    v4bVar2.h.setEllipsizeByGradient(true);
                    v4bVar2.h.b(0.35f, 320L, m93.h);
                    v4bVar2.addView(v4bVar2.h, v4bVar2.indexOfChild(v4bVar2.b), mgf.e(-1, 18, 51));
                    v4bVar2.s();
                }
                this.Q.f(true);
            }
            kp kpVar2 = v4bVar2.h;
            boolean z4 = (kpVar2 == null || kpVar2.getTag() == null) ? false : true;
            v4bVar2.h.c(G, !z3 && v4bVar2.N() && v4bVar2.R, true);
            v4bVar2.h.setTag(TextUtils.isEmpty(G) ? null : 1);
            kp kpVar3 = v4bVar2.h;
            if (kpVar3 != null && kpVar3.getTag() != null) {
                z = true;
            }
            if (z4 != z) {
                v4bVar2.requestLayout();
            }
            this.Q.f(true);
        }
    }

    public final void G0() {
        aa1 aa1Var = this.a0;
        boolean z = false;
        if (aa1Var != null) {
            if (this.O) {
                aa1Var.e(-1L, true, new b91[0]);
            } else if (this.K > 0) {
                b91[] b91VarArr = new b91[11];
                int i = 0;
                while (true) {
                    ArrayList arrayList = this.j0;
                    if (i >= arrayList.size()) {
                        break;
                    }
                    y91 y91Var = (y91) arrayList.get(i);
                    if (y91Var.a == 11) {
                        int i2 = y91Var.f;
                        boolean[] zArr = this.d;
                        if (i2 >= 0) {
                            long j = y91Var.g;
                            boolean z2 = zArr[i2];
                            b91 b91Var = new b91();
                            b91Var.c = j;
                            b91Var.b = z2;
                            b91VarArr[i2] = b91Var;
                        } else if (this.P) {
                            long j2 = y91Var.g;
                            boolean z3 = zArr[10];
                            b91 b91Var2 = new b91();
                            b91Var2.c = j2;
                            b91Var2.b = z3;
                            b91VarArr[10] = b91Var2;
                        }
                    }
                    i++;
                }
                if (System.currentTimeMillis() - this.e0 < 80) {
                    this.a0.n.f(true, 0.0f);
                }
                this.a0.e(this.K, true, b91VarArr);
            } else {
                aa1Var.e(0L, true, new b91[0]);
            }
        }
        u91 u91Var = this.c0;
        if (u91Var == null || this.O) {
            return;
        }
        da1 da1Var = u91Var.d;
        boolean[] zArr2 = da1Var.d;
        long j3 = (zArr2[0] ? da1Var.y : 0L) + (zArr2[1] ? da1Var.H : 0L) + (zArr2[2] ? da1Var.r : 0L) + (zArr2[3] ? da1Var.x : 0L) + (zArr2[4] ? da1Var.s : 0L) + (zArr2[5] ? da1Var.w : 0L) + (zArr2[6] ? da1Var.J : 0L) + (zArr2[7] ? da1Var.f : 0L) + (zArr2[8] ? da1Var.n : 0L) + (zArr2[9] ? da1Var.I : 0L);
        ArrayList arrayList2 = da1Var.j0;
        int i3 = 0;
        while (true) {
            if (i3 >= arrayList2.size()) {
                z = true;
                break;
            }
            y91 y91Var2 = (y91) arrayList2.get(i3);
            if (y91Var2.a == 11) {
                int i4 = y91Var2.f;
                if (i4 < 0) {
                    i4 = zArr2.length - 1;
                }
                if (!zArr2[i4]) {
                    break;
                }
            }
            i3++;
        }
        u91Var.a(j3, z);
    }

    public final void H0() {
        View view = this.S;
        if (view == null) {
            return;
        }
        fp0 fp0Var = this.W;
        float f = fp0Var == null ? 0.0f : fp0Var.e;
        fp0 fp0Var2 = this.X;
        view.setTranslationY(((-(1.0f - f)) * a.getCurrentActionBarHeight()) - ((1.0f - (fp0Var2 != null ? fp0Var2.e : 0.0f)) * cn.M(44.0f)));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I0(boolean z) {
        boolean z2;
        float[] fArr;
        ba1 ba1Var;
        o91 o91Var;
        s3b s3bVar;
        ha1 ha1Var;
        s3b s3bVar2 = this.f0;
        boolean z3 = s3bVar2 != null && s3bVar2.i0;
        boolean z4 = (!z || System.currentTimeMillis() - this.e0 >= 80) ? z : false;
        ArrayList arrayList = this.i0;
        arrayList.clear();
        ArrayList arrayList2 = this.j0;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        arrayList2.add(new y91(9, (String) null));
        arrayList2.add(new y91(10, (String) null));
        arrayList2.size();
        if (this.O) {
            arrayList2.add(new y91(12, (String) null));
            arrayList2.add(new y91(12, (String) null));
            arrayList2.add(new y91(12, (String) null));
            arrayList2.add(new y91(12, (String) null));
            arrayList2.add(new y91(12, (String) null));
        } else {
            ArrayList arrayList3 = new ArrayList();
            if (this.y > 0) {
                arrayList3.add(y91.b(0, this.y, xo6.M0(2131748399, null), l8c.Uj));
            }
            if (this.H > 0) {
                arrayList3.add(y91.b(1, this.H, xo6.M0(2131748395, null), l8c.Qj));
            }
            if (this.r > 0) {
                arrayList3.add(y91.b(2, this.r, xo6.M0(2131748404, null), l8c.Rj));
            }
            if (this.x > 0) {
                arrayList3.add(y91.b(3, this.x, xo6.M0(2131748401, null), l8c.Yj));
            }
            if (this.s > 0) {
                arrayList3.add(y91.b(4, this.s, xo6.M0(2131748411, null), l8c.Vj));
            }
            if (this.w > 0) {
                arrayList3.add(y91.b(5, this.w, xo6.M0(2131748396, null), l8c.Sj));
            }
            if (this.J > 0) {
                arrayList3.add(y91.b(6, this.J, xo6.M0(2131748397, null), l8c.Wj));
            }
            if (this.f > 0) {
                arrayList3.add(y91.b(7, this.f, xo6.M0(2131748398, null), l8c.Zj));
            }
            if (this.n > 0) {
                arrayList3.add(y91.b(8, this.n, xo6.M0(2131748402, null), l8c.Yj));
            }
            if (this.I > 0) {
                arrayList3.add(y91.b(9, this.I, xo6.M0(2131748403, null), l8c.Tj));
            }
            if (arrayList3.isEmpty()) {
                z2 = false;
                if (z2) {
                    arrayList2.size();
                    arrayList2.add(new y91(13, (String) null));
                    String M0 = xo6.M0(2131744264, null);
                    y91 y91Var = new y91(1);
                    y91Var.e = M0;
                    arrayList2.add(y91Var);
                }
                arrayList2.add(new y91(3, xo6.M0(2131753821, null)));
                arrayList2.add(new y91(0, 0));
                arrayList2.add(new y91(1, 0));
                arrayList2.add(new y91(2, 0));
                arrayList2.add(new y91(3, 0));
                String M02 = xo6.M0(2131748697, null);
                y91 y91Var2 = new y91(1);
                y91Var2.e = M02;
                arrayList2.add(y91Var2);
                if (this.L > 0) {
                    arrayList2.add(new y91(3, xo6.M0(2131748306, null)));
                    arrayList2.add(new y91(14));
                    String M03 = xo6.M0(2131748305, null);
                    y91 y91Var3 = new y91(1);
                    y91Var3.e = M03;
                    arrayList2.add(y91Var3);
                }
                this.V = -1;
                if (z2 && (ha1Var = this.h0) != null && !ha1Var.h()) {
                    this.V = arrayList2.size();
                    arrayList2.add(new y91(8, (String) null));
                }
                ba1Var = this.a;
                if (ba1Var != null) {
                    if (z4) {
                        ba1Var.E(arrayList, arrayList2);
                    } else {
                        ba1Var.f();
                    }
                }
                o91Var = this.Q;
                if (o91Var != null) {
                    o91Var.d();
                }
                s3bVar = this.f0;
                if (s3bVar == null) {
                    if (z3 && this.V != -1) {
                        s3bVar.a();
                    }
                    s3b s3bVar3 = this.f0;
                    s3bVar3.C();
                    s3bVar3.requestLayout();
                    s3bVar3.invalidate();
                    return;
                }
                return;
            }
            Collections.sort(arrayList3, new wa((byte) 13));
            ((y91) arrayList3.get(arrayList3.size() - 1)).j = true;
            if (this.Z == null) {
                this.Z = new float[11];
            }
            int i = 0;
            while (true) {
                fArr = this.Z;
                if (i >= fArr.length) {
                    break;
                }
                fArr[i] = D0(i);
                i++;
            }
            int[] iArr = this.Y;
            if (iArr == null) {
                iArr = new int[11];
                this.Y = iArr;
            }
            cn.e3(fArr, iArr);
            if (arrayList3.size() > 5) {
                arrayList2.addAll(arrayList3.subList(0, 4));
                long j = 0;
                int i2 = 0;
                for (int i3 = 4; i3 < arrayList3.size(); i3++) {
                    ((y91) arrayList3.get(i3)).i = true;
                    j += ((y91) arrayList3.get(i3)).g;
                    i2 += this.Y[((y91) arrayList3.get(i3)).f];
                }
                this.Y[10] = i2;
                arrayList2.add(y91.b(-1, j, xo6.M0(2131748400, null), l8c.Tj));
                if (!this.P) {
                    arrayList2.addAll(arrayList3.subList(4, arrayList3.size()));
                }
            } else {
                arrayList2.addAll(arrayList3);
            }
        }
        z2 = true;
        if (z2) {
        }
        arrayList2.add(new y91(3, xo6.M0(2131753821, null)));
        arrayList2.add(new y91(0, 0));
        arrayList2.add(new y91(1, 0));
        arrayList2.add(new y91(2, 0));
        arrayList2.add(new y91(3, 0));
        String M022 = xo6.M0(2131748697, null);
        y91 y91Var22 = new y91(1);
        y91Var22.e = M022;
        arrayList2.add(y91Var22);
        if (this.L > 0) {
        }
        this.V = -1;
        if (z2) {
            this.V = arrayList2.size();
            arrayList2.add(new y91(8, (String) null));
        }
        ba1Var = this.a;
        if (ba1Var != null) {
        }
        o91Var = this.Q;
        if (o91Var != null) {
        }
        s3bVar = this.f0;
        if (s3bVar == null) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.X6));
        hashSet.add(Integer.valueOf(l8c.C6));
        hashSet.add(Integer.valueOf(l8c.H6));
        hashSet.add(Integer.valueOf(l8c.G6));
        hashSet.add(Integer.valueOf(l8c.Ej));
        hashSet.add(Integer.valueOf(l8c.F6));
        hashSet.add(Integer.valueOf(l8c.v6));
        hashSet.add(Integer.valueOf(l8c.n8));
        hashSet.add(Integer.valueOf(l8c.u8));
        hashSet.add(Integer.valueOf(l8c.p8));
        hashSet.add(Integer.valueOf(l8c.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackground(null);
        this.simpleActionBar.setTitlesAlpha(0.0f);
        byte b = 0;
        this.simpleActionBar.setBackButtonDrawable(new ag0(false));
        this.simpleActionBar.setTitle(xo6.M0(2131744266, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 15));
        this.simpleActionBar.B().b(1, 0, xo6.M0(2131752592, null), null, 0, null).getTextView().setTextColor(l8c.v0(null, l8c.xi, false));
        byte b2 = 2;
        byte b3 = 3;
        c8 e = this.simpleActionBar.E().a(2, R.drawable.ic_ab_other).e(3, R.drawable.msg_delete, xo6.M0(2131751999, null));
        this.g0 = e;
        int i = l8c.j7;
        e.setIconColor(l8c.v0(null, i, false));
        this.g0.setTextColor(l8c.v0(null, l8c.k7, false));
        this.g0.i(0.12f, i);
        boolean z = g41.a;
        if (this.g0 != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) xo6.M0(2131751999, null));
            this.g0.setText(spannableStringBuilder);
        }
        this.a = new ba1(this, context, b);
        s3b s3bVar = new s3b(context);
        this.f0 = s3bVar;
        s3bVar.setDebugLoggingEnabled(true);
        this.f0.setCommonInsetsManagedExternally(true);
        this.f0.setGeometry(new n4a((Object) this, (byte) 14));
        s3b s3bVar2 = this.f0;
        this.fragmentView = s3bVar2;
        n9c.h(l8c.U6, null, s3bVar2);
        ew ewVar = new ew(b3, context, this);
        this.b = ewVar;
        ewVar.z1();
        this.b.setClipToPadding(false);
        this.b.setVerticalScrollBarEnabled(false);
        ew ewVar2 = this.b;
        s3b s3bVar3 = this.f0;
        s3bVar3.getClass();
        byte b4 = 5;
        ewVar2.setLayoutManager(new dk2((Object) s3bVar3, b4));
        this.f0.v(this.b, new i91(this, b2));
        this.b.setAdapter(this.a);
        n91 n91Var = new n91(this);
        n91Var.n(350L);
        m93 m93Var = m93.h;
        n91Var.o(m93Var);
        n91Var.C = false;
        n91Var.m = false;
        this.b.setItemAnimator(n91Var);
        this.b.setOnItemClickListener(new i91(this, b3));
        this.b.l(new x(this, (byte) 12));
        View view = new View(context);
        this.S = view;
        s3bVar2.addView(view, mgf.e(-1, 0, 48));
        this.W = new fp0(0, new i91(this, (byte) 4), m93Var, 380L, false);
        this.X = new fp0(1, new i91(this, b4), m93Var, 380L, false);
        H0();
        getBaseSimpleGlass().j(s3bVar2, this.b, this.simpleActionBar, this.resourceProvider);
        o91 o91Var = new o91(this, context, this, this.glassEngine, this.f0);
        this.Q = o91Var;
        o91Var.H = true;
        FrameLayout frameLayout = o91Var.c;
        cn.F2(frameLayout);
        frameLayout.setTranslationY(0.0f);
        this.R = frameLayout;
        io0 c = getBaseSimpleGlass().c.c(this.R, null, false);
        c.q(fie.m(this.resourceProvider));
        c.r(cn.M(9.66f));
        c.s(cn.M(18.0f));
        frameLayout.setBackground(c);
        s3b s3bVar4 = this.f0;
        o91 o91Var2 = this.Q;
        z5d viewPager = o91Var2.getViewPager();
        o91 o91Var3 = this.Q;
        Objects.requireNonNull(o91Var3);
        s3bVar4.y(o91Var2, viewPager, new wg0(o91Var3, (byte) 24));
        this.f0.z(this.R);
        this.R.setLayoutParams(mgf.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        this.simpleActionBar.bringToFront();
        this.R.bringToFront();
        this.Q.setDelegate(new qb5(this));
        this.Q.setCacheModel(this.h0);
        getBaseSimpleGlass().p = new yi0(this, new wg0(s3bVar2, (byte) 23), b3);
        this.S.setBackground(getBaseSimpleGlass().b(this.S));
        this.simpleActionBar.setBackground(null);
        C0(this.T, this.U);
        return this.fragmentView;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.U4) {
            try {
                ef efVar = this.c;
                if (efVar != null) {
                    efVar.dismiss();
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
            this.c = null;
            if (this.a != null) {
                this.e = et7.a0(this.currentAccount).S();
                if (this.g0 != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) xo6.M0(2131751999, null));
                    this.g0.setText(spannableStringBuilder);
                }
                I0(true);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        m30 m30Var = new m30(this, (byte) 1);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new p9c(this.b, 16, new Class[]{b7c.class, l6b.class, vob.class, xr5.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.X5));
        arrayList.add(new p9c(this.b, 0, new Class[]{vob.class}, new String[]{"paintFill"}, (Drawable[]) null, (o9c) null, l8c.Cj));
        int i = l8c.s6;
        arrayList.add(new p9c(this.b, 0, new Class[]{vob.class}, new String[]{"calculationgTextView"}, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var, l8c.b5));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Qj));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Rj));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Sj));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Tj));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Uj));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Vj));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Wj));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Xj));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return !this.k0 ? super.isLightStatusBar() : cn.B(l8c.v0(null, l8c.U6, false)) > 0.721f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        s3b s3bVar;
        return this.Q == null || motionEvent == null || (s3bVar = this.f0) == null || !s3bVar.c() || this.f0.o(motionEvent.getX(), motionEvent.getY()) || this.Q.getViewPager().b == 0;
    }

    public final void m0(w91 w91Var, of5[] of5VarArr, ha1 ha1Var) {
        byte b;
        x91 x91Var;
        HashSet hashSet;
        long j;
        long j2;
        of5 of5Var;
        ef efVar = new ef(3, null, getParentActivity());
        efVar.m0 = false;
        efVar.r(500L);
        HashSet hashSet2 = new HashSet();
        long j3 = this.K;
        int i = 0;
        while (true) {
            b = 8;
            if (i >= 8) {
                break;
            }
            if ((of5VarArr == null || ((of5Var = of5VarArr[i]) != null && of5Var.b)) && (x91Var = (x91) w91Var.d.get(i)) != null) {
                hashSet2.addAll(x91Var.b);
                hashSet = hashSet2;
                long j4 = w91Var.c;
                long j5 = x91Var.a;
                w91Var.c = j4 - j5;
                this.K -= j5;
                this.M += j5;
                w91Var.d.delete(i);
                if (i == 0) {
                    this.y -= x91Var.a;
                } else if (i == 1) {
                    this.H -= x91Var.a;
                } else if (i == 2) {
                    this.r -= x91Var.a;
                } else if (i == 3) {
                    this.x -= x91Var.a;
                } else if (i == 4) {
                    this.s -= x91Var.a;
                } else if (i == 5) {
                    this.J -= x91Var.a;
                } else {
                    char c = 7;
                    if (i == 7) {
                        int i2 = 0;
                        while (i2 < x91Var.b.size()) {
                            ga1 ga1Var = (ga1) x91Var.b.get(i2);
                            String absolutePath = ((ga1) x91Var.b.get(i2)).a.getAbsolutePath();
                            char c2 = B0(6, absolutePath) ? c : (B0(0, absolutePath) || B0(100, absolutePath)) ? (char) 0 : (B0(2, absolutePath) || B0(101, absolutePath)) ? (char) 1 : (char) 6;
                            int i3 = i2;
                            if (c2 == c) {
                                j2 = j3;
                                this.w -= ga1Var.c;
                            } else {
                                j2 = j3;
                                if (c2 == 0) {
                                    this.y -= ga1Var.c;
                                } else if (c2 == 1) {
                                    this.H -= ga1Var.c;
                                } else {
                                    this.f -= ga1Var.c;
                                }
                            }
                            i2 = i3 + 1;
                            j3 = j2;
                            c = 7;
                        }
                    } else {
                        j = j3;
                        this.f -= x91Var.a;
                        i++;
                        hashSet2 = hashSet;
                        j3 = j;
                    }
                }
            } else {
                hashSet = hashSet2;
            }
            j = j3;
            i++;
            hashSet2 = hashSet;
            j3 = j;
        }
        HashSet hashSet3 = hashSet2;
        long j6 = j3;
        if (w91Var.d.size() == 0) {
            this.h0.b.remove(w91Var);
        }
        I0(true);
        if (ha1Var != null) {
            Iterator it = ha1Var.j.iterator();
            while (it.hasNext()) {
                ga1 ga1Var2 = (ga1) it.next();
                HashSet hashSet4 = hashSet3;
                if (!hashSet4.contains(ga1Var2)) {
                    long j7 = this.K;
                    long j8 = ga1Var2.c;
                    this.K = j7 - j8;
                    this.M += j8;
                    hashSet4.add(ga1Var2);
                    w91Var.b(ga1Var2);
                    byte b2 = ga1Var2.d;
                    if (b2 == 0) {
                        this.y -= ga1Var2.c;
                    } else if (b2 == 1) {
                        this.H -= ga1Var2.c;
                    } else if (b2 == 2) {
                        this.r -= ga1Var2.c;
                    } else if (b2 == 3) {
                        this.x -= ga1Var2.c;
                    } else if (b2 == 4) {
                        this.s -= ga1Var2.c;
                    }
                }
                hashSet3 = hashSet4;
            }
        }
        HashSet hashSet5 = hashSet3;
        Iterator it2 = hashSet5.iterator();
        while (it2.hasNext()) {
            ga1 ga1Var3 = (ga1) it2.next();
            ha1 ha1Var2 = this.h0;
            if (ha1Var2.j.remove(ga1Var3)) {
                ha1Var2.k -= ga1Var3.c;
            }
            ArrayList e = ha1Var2.e(ga1Var3.d);
            if (e != null) {
                e.remove(ga1Var3);
            }
        }
        w51 Q = d61.b0(this).Q(R.raw.ic_delete, 36, xo6.a0(null, null, 2131752588, cn.j0(j6 - this.K, false, false)));
        Q.s = false;
        Q.j();
        ArrayList arrayList = new ArrayList(hashSet5);
        bl4 bl4Var = getFileLoader().d;
        bl4Var.getClass();
        bl4Var.i(new j34(bl4Var, arrayList, (byte) 26));
        getFileLoader().c();
        getFileLoader().getClass();
        ok4.N.b(new ky0(this, arrayList, efVar, b));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n0(o oVar, s91 s91Var) {
        boolean[] zArr;
        int i;
        int i2;
        int i3;
        l91 l91Var;
        long j;
        int i4;
        int i5;
        int i6;
        char c;
        File file;
        byte b = 0;
        int[] iArr = {0};
        boolean[] zArr2 = this.d;
        int i7 = 2;
        int i8 = 3;
        int i9 = 4;
        int i10 = (zArr2[0] ? 2 : 0) + (zArr2[1] ? 2 : 0) + (zArr2[2] ? 2 : 0) + (zArr2[3] ? 2 : 0) + (zArr2[4] ? 1 : 0) + (zArr2[5] ? 2 : 0) + (zArr2[6] ? 1 : 0) + (zArr2[7] ? 1 : 0) + (zArr2[8] ? 1 : 0) + (zArr2[9] ? 1 : 0);
        long currentTimeMillis = System.currentTimeMillis();
        l91 l91Var2 = new l91(oVar, iArr, i10, b);
        ll7 ll7Var = new ll7((Object) oVar, (Object) iArr, i10, currentTimeMillis, (byte) 4);
        long j2 = 0;
        boolean z = true;
        int i11 = 0;
        boolean z2 = false;
        while (i11 < 10) {
            if (zArr2[i11]) {
                zArr = zArr2;
                if (i11 == 0) {
                    j = j2 + this.y;
                    i3 = i9;
                    l91Var = l91Var2;
                    i = 7;
                    i4 = 0;
                } else if (i11 == 1) {
                    j = j2 + this.H;
                    i4 = i7;
                    i3 = i9;
                    l91Var = l91Var2;
                    i = 7;
                } else {
                    if (i11 == i7) {
                        j = j2 + this.r;
                        i4 = i8;
                        i3 = i9;
                        l91Var = l91Var2;
                        i = 7;
                        i2 = 9;
                        i9 = 1;
                    } else {
                        if (i11 == i8) {
                            j = j2 + this.x;
                            i4 = i8;
                            i3 = i9;
                            l91Var = l91Var2;
                            i = 7;
                            i9 = i7;
                        } else if (i11 == i9) {
                            j = j2 + this.s;
                            i3 = i9;
                            l91Var = l91Var2;
                            i = 7;
                            i2 = 9;
                            i9 = 0;
                            i4 = 1;
                        } else if (i11 == 5) {
                            j = j2 + this.w;
                            i3 = i9;
                            l91Var = l91Var2;
                            i = 7;
                            i4 = 6;
                        } else if (i11 == 6) {
                            j = j2 + this.J;
                            i3 = i9;
                            l91Var = l91Var2;
                            i = 7;
                            i4 = 100;
                        } else {
                            i = 7;
                            if (i11 == 7) {
                                j = j2 + this.f;
                                i4 = i9;
                                i3 = i4;
                                l91Var = l91Var2;
                                i2 = 9;
                                i9 = 5;
                            } else if (i11 == 8) {
                                j = j2 + this.n;
                                i4 = i9;
                                i3 = i4;
                                l91Var = l91Var2;
                            } else {
                                i2 = 9;
                                i3 = i9;
                                l91Var = l91Var2;
                                if (i11 == 9) {
                                    i9 = 1;
                                    j = j2 + this.I;
                                    i4 = 0;
                                } else {
                                    j = j2;
                                    i9 = 0;
                                    i4 = -1;
                                }
                            }
                        }
                        i2 = 9;
                    }
                    if (i4 != -1) {
                        l91Var2 = l91Var;
                    } else {
                        if (i11 == i) {
                            try {
                                file = new File(org.telegram.messenger.a.h(), "rasterized/wallpaper");
                                file.mkdirs();
                            } catch (Exception e) {
                                try {
                                    tk4.g(e, true);
                                    file = null;
                                } catch (Exception e2) {
                                    tk4.g(e2, true);
                                }
                            }
                            l0(file.getAbsolutePath(), 0, null, null);
                        }
                        File R0 = i11 == i2 ? cn.R0() : i4 == 100 ? new File(ok4.k(i3), "acache") : ok4.k(i4);
                        if (R0 != null) {
                            l91Var2 = l91Var;
                            l0(R0.getAbsolutePath(), i9, null, l91Var2);
                        } else {
                            l91Var2 = l91Var;
                        }
                        iArr[0] = iArr[0] + 1;
                        ll7Var.run();
                        if (i4 == 100) {
                            File k = ok4.k(i3);
                            if (k != null) {
                                l0(k.getAbsolutePath(), 3, null, l91Var2);
                            }
                            iArr[0] = iArr[0] + 1;
                            ll7Var.run();
                        }
                        if (i4 == 0) {
                            i5 = 100;
                        } else if (i4 == 2) {
                            i5 = 101;
                        } else {
                            c = 0;
                            i6 = 101;
                            if (i4 == 3) {
                                File k2 = ok4.k(5);
                                if (k2 != null) {
                                    l0(k2.getAbsolutePath(), i9, null, l91Var2);
                                }
                                iArr[c] = iArr[c] + 1;
                                ll7Var.run();
                            }
                            if (i11 != i2) {
                                this.I = u0(cn.R0(), 1);
                            } else {
                                if (i4 == i3) {
                                    this.f = u0(ok4.k(i3), 5);
                                    this.n = u0(ok4.k(i3), i3);
                                } else {
                                    if (i4 == 1) {
                                        this.s = u0(ok4.k(1), i9);
                                    } else if (i4 == 6) {
                                        this.w = u0(ok4.k(6), i9);
                                    } else if (i4 == 3) {
                                        if (i9 == 1) {
                                            long u0 = u0(ok4.k(3), i9);
                                            this.r = u0;
                                            this.r = u0(ok4.k(5), i9) + u0;
                                        } else {
                                            long u02 = u0(ok4.k(3), i9);
                                            this.x = u02;
                                            this.x = u0(ok4.k(5), i9) + u02;
                                        }
                                    } else if (i4 == 0) {
                                        long u03 = u0(ok4.k(0), i9);
                                        this.y = u03;
                                        this.y = u0(ok4.k(100), i9) + u03;
                                    } else if (i4 == 2) {
                                        long u04 = u0(ok4.k(2), i9);
                                        this.H = u04;
                                        this.H = u0(ok4.k(i6), i9) + u04;
                                    } else if (i4 == 100) {
                                        i3 = 4;
                                        this.J = u0(new File(ok4.k(4), "acache"), i9);
                                        long u05 = u0(ok4.k(4), 3);
                                        this.h = u05;
                                        this.J += u05;
                                        z2 = true;
                                    }
                                    i3 = 4;
                                }
                                z2 = true;
                                j2 = j;
                                i3 = 4;
                            }
                        }
                        File k3 = ok4.k(i5);
                        i6 = 101;
                        if (k3 != null) {
                            l0(k3.getAbsolutePath(), i9, null, l91Var2);
                        }
                        c = 0;
                        iArr[0] = iArr[0] + 1;
                        ll7Var.run();
                        if (i4 == 3) {
                        }
                        if (i11 != i2) {
                        }
                    }
                    j2 = j;
                }
                i2 = 9;
                i9 = 0;
                if (i4 != -1) {
                }
                j2 = j;
            } else {
                zArr = zArr2;
                i3 = i9;
                z = false;
            }
            i11++;
            i9 = i3;
            zArr2 = zArr;
            i7 = 2;
            i8 = 3;
        }
        long j3 = this.f + this.n + this.I + this.H + this.s + this.y + this.r + this.x + this.J + this.w;
        n0 = Long.valueOf(j3);
        this.K = j3;
        m0 = System.currentTimeMillis();
        Arrays.fill(zArr2, true);
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockSizeLong = statFs.getBlockSizeLong();
        long availableBlocksLong = statFs.getAvailableBlocksLong();
        this.L = statFs.getBlockCountLong() * blockSizeLong;
        this.M = availableBlocksLong * blockSizeLong;
        if (z) {
            bl4 bl4Var = ok4.I(this.currentAccount).d;
            bl4Var.f.clear();
            bl4.j.clear();
            bl4Var.i(new j24((Object) bl4Var, (byte) 24));
        }
        ok4.I(this.currentAccount).j();
        cn.g3(new m91((byte) 0, j2, (f38) this, (Object) s91Var, z2));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    public final void o0(boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = xo6.M0(2131748407, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) xo6.M0(2131748409, null));
        spannableStringBuilder.append((CharSequence) "\n\n");
        yz6.t("LocalDatabaseClearText2", null, 2131748408, new Object[]{cn.j0(this.e, false, false)}, spannableStringBuilder);
        efVar.X = spannableStringBuilder;
        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        alertDialog$Builder.j(xo6.M0(2131752592, null), new t71((byte) 1, this, z));
        showDialog(efVar);
        TextView textView = (TextView) efVar.d(-1);
        if (textView != null) {
            n9c.X(textView, l8c.k7, null);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        ha1 ha1Var = this.h0;
        if (ha1Var == null || ha1Var.j.isEmpty()) {
            return super.onBackPressed(z);
        }
        if (z) {
            this.h0.d();
            o91 o91Var = this.Q;
            if (o91Var != null) {
                o91Var.f(false);
                this.Q.e();
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        l0 = false;
        getNotificationCenter().b(this, j38.U4);
        this.e = et7.a0(this.currentAccount).S();
        Utilities.e.b(new h91(this, (byte) 2));
        this.e0 = System.currentTimeMillis();
        I0(false);
        G0();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, j38.U4);
        try {
            ef efVar = this.c;
            if (efVar != null) {
                efVar.dismiss();
            }
        } catch (Exception unused) {
        }
        this.c = null;
        l0 = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        C0(i2, i4);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        vd0 vd0Var;
        if (i == 4) {
            for (int i2 : iArr) {
                if (i2 != 0) {
                    return;
                }
            }
            if (Build.VERSION.SDK_INT < 30 || (vd0Var = FilesMigrationService.e) == null) {
                return;
            }
            vd0Var.z0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        this.a.f();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            c8 c8Var = this.g0;
            if (c8Var != null) {
                c8Var.setIconColor(l8c.v0(null, l8c.j7, false));
            }
            rl3 rl3Var = this.d0;
            if (rl3Var != null) {
                rl3Var.o0(l8c.v0(null, l8c.b5, false));
            }
            try {
                c8 c8Var2 = this.g0;
                if (c8Var2 != null) {
                    c8Var2.setTextColor(l8c.v0(null, l8c.k7, false));
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
        } catch (Exception e2) {
            tk4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        if (f > 0.5f && !this.k0) {
            this.k0 = true;
            j38.e().k(j38.A4, new Object[0]);
        }
        super.onTransitionAnimationProgress(z, f);
    }

    public final void p0() {
        if (this.h0.j.size() == 0 || getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = xo6.M0(2131752021, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = xo6.M0(2131752018, null);
        alertDialog$Builder.j(xo6.M0(2131752024, null), new i91(this, (byte) 0));
        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        showDialog(efVar);
        TextView textView = (TextView) efVar.d(-1);
        if (textView != null) {
            n9c.X(textView, l8c.k7, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r0(File file, int i, LongSparseArray longSparseArray, ha1 ha1Var) {
        File[] listFiles;
        if (file == null || (listFiles = file.listFiles()) == null) {
            return;
        }
        for (File file2 : listFiles) {
            if (l0) {
                return;
            }
            if (file2.isDirectory()) {
                r0(file2, i, longSparseArray, ha1Var);
            } else if (!file2.getName().equals(".nomedia")) {
                al4 f = getFileLoader().d.f(file2, null);
                String lowerCase = file2.getName().toLowerCase();
                int i2 = (lowerCase.endsWith(".mp3") || lowerCase.endsWith(".m4a")) ? 3 : i;
                ga1 ga1Var = new ga1(file2);
                long length = file2.length();
                ga1Var.c = length;
                byte b = i2;
                if (f != null) {
                    ga1Var.b = f.a;
                    ga1Var.g = f.b;
                    int i3 = f.c;
                    ga1Var.h = i3;
                    b = i2;
                    if (i3 == 23) {
                        b = i2;
                        if (length > 0) {
                            b = 7;
                        }
                    }
                }
                ga1Var.d = b;
                long j = ga1Var.b;
                if (j != 0) {
                    w91 w91Var = (w91) longSparseArray.get(j, null);
                    w91 w91Var2 = w91Var;
                    if (w91Var == null) {
                        w91 w91Var3 = new w91(ga1Var.b);
                        longSparseArray.put(ga1Var.b, w91Var3);
                        w91Var2 = w91Var3;
                    }
                    w91Var2.a(ga1Var, b);
                }
                if (b != 6) {
                    ha1Var.e(b).add(ga1Var);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final boolean w0() {
        int i;
        boolean[] zArr = this.d;
        int length = zArr.length;
        boolean[] zArr2 = new boolean[length];
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.j0;
            if (i2 >= arrayList.size()) {
                break;
            }
            y91 y91Var = (y91) arrayList.get(i2);
            if (y91Var.a == 11 && !y91Var.i && (i = y91Var.f) >= 0) {
                zArr2[i] = true;
            }
            i2++;
        }
        for (int i3 = 0; i3 < length; i3++) {
            if (!zArr2[i3] && !zArr[i3]) {
                return false;
            }
        }
        return true;
    }

    public final void x0(ef efVar) {
        ok4.I(this.currentAccount).j();
        try {
            efVar.dismiss();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public final void y0(boolean z, long j, s91 s91Var) {
        if (z) {
            wz5.z().f();
        }
        byte b = 1;
        try {
            ef efVar = this.c;
            if (efVar != null) {
                efVar.dismiss();
                this.c = null;
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
        getMediaDataController().D0.b();
        cn.h3(new jv((Object) this, j, (byte) 5), 150L);
        x57.e0(this.currentAccount).x(true);
        bl4 bl4Var = getFileLoader().d;
        bl4Var.d();
        bl4Var.a.b(new h91(this, b));
        s91Var.run();
    }

    public final void z0(boolean z) {
        if (getParentActivity() == null) {
            return;
        }
        ef efVar = new ef(3, null, getParentActivity());
        this.c = efVar;
        efVar.m0 = false;
        efVar.r(500L);
        pq7 v1 = pq7.v1(this.currentAccount);
        v1.L1.b();
        v1.H1.b();
        v1.I1.b();
        v1.J1.b();
        v1.K1.b();
        if (z) {
            et7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new cr7(messagesStorage, (byte) 19));
        } else {
            et7 messagesStorage2 = getMessagesStorage();
            messagesStorage2.a.b(new cr7(messagesStorage2, (byte) 23));
        }
    }
}
