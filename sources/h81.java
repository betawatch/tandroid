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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class h81 extends e implements ss7 {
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
    public s71 Q;
    public FrameLayout R;
    public View S;
    public int T;
    public int U;
    public int V;
    public zn0 W;
    public zn0 X;
    public int[] Y;
    public float[] Z;
    public f81 a;
    public e81 a0;
    public pv b;
    public u71 b0;
    public bf c;
    public y71 c0;
    public final boolean[] d;
    public xg3 d0;
    public long e;
    public long e0;
    public long f;
    public ona f0;
    public c8 g0;
    public long h;
    public l81 h0;
    public final ArrayList i0;
    public final ArrayList j0;
    public boolean k0;
    public long n;
    public long r;
    public long s;
    public long w;
    public long x;
    public long y;

    public h81() {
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

    public static boolean A0(int i, String str) {
        if (str == null || le4.k(i) == null) {
            return false;
        }
        return str.contains(le4.k(i).getAbsolutePath());
    }

    public static void k0(yjf yjfVar) {
        Long l = n0;
        if (l != null) {
            yjfVar.a(l);
            if (System.currentTimeMillis() - m0 < 5000) {
                return;
            }
        }
        Utilities.f.b(new ap0(yjfVar, (byte) 3));
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void l0(String str, int i, int[] iArr, p71 p71Var) {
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
                    if (p71Var != null) {
                        p71Var.a(Float.valueOf(i2 / q0));
                    }
                } else if (!"drafts".equals(file2.getName())) {
                    l0(of4.s(str, "/", name), i, iArr, p71Var);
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

    public static void t0(z82 z82Var) {
        Long l;
        Long l2 = o0;
        if (l2 == null || (l = p0) == null) {
            Utilities.f.b(new ct0(z82Var, (byte) 16));
        } else {
            z82Var.a(l2, l);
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

    public final void B0(int i, int i2) {
        this.T = i;
        this.U = i2;
        pv pvVar = this.b;
        if (pvVar != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight() / 2;
            int z = c50.z(48.0f, i, -pm.M(8.0f));
            int z2 = c50.z(48.0f, i2, -pm.M(8.0f));
            pm.A3(pvVar, 0, z, 0, z2);
            pvVar.setPadding(0, (currentActionBarHeight + i) - z, 0, i2 - z2);
            View view = this.S;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.height = pm.M(44.0f) + a.getCurrentActionBarHeight() + i;
                this.S.setLayoutParams(layoutParams);
                H0();
            }
            if (this.f0 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
                this.f0.A(-marginLayoutParams.topMargin, -marginLayoutParams.bottomMargin);
                ona onaVar = this.f0;
                onaVar.C();
                onaVar.requestLayout();
                onaVar.invalidate();
            }
        }
    }

    public final long C0(int i) {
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

    public final void D0(View view) {
        int i;
        int i2;
        int i3;
        boolean v0 = v0();
        boolean[] zArr = this.d;
        ArrayList arrayList = this.j0;
        if (v0) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                c81 c81Var = (c81) arrayList.get(i4);
                if (c81Var.a != 11 || c81Var.i || (i3 = c81Var.f) < 0 || !zArr[i3]) {
                }
            }
            dy0.H.a();
            if (view != null) {
                pm.F3(-3.0f, view, null);
                return;
            }
            return;
        }
        if (this.P) {
            int length = zArr.length;
            boolean[] zArr2 = new boolean[length];
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                c81 c81Var2 = (c81) arrayList.get(i5);
                if (c81Var2.a == 11 && !c81Var2.i && (i2 = c81Var2.f) >= 0) {
                    zArr2[i2] = true;
                }
            }
            for (int i6 = 0; i6 < length; i6++) {
                if (!zArr2[i6]) {
                    zArr[i6] = !v0;
                }
            }
        } else {
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                c81 c81Var3 = (c81) arrayList.get(i7);
                if (c81Var3.a == 11 && c81Var3.i && (i = c81Var3.f) >= 0) {
                    zArr[i] = !v0;
                }
            }
        }
        for (int i8 = 0; i8 < this.b.getChildCount(); i8++) {
            View childAt = this.b.getChildAt(i8);
            if (childAt instanceof bh2) {
                this.b.getClass();
                int U = RecyclerView.U(childAt);
                if (U >= 0) {
                    c81 c81Var4 = (c81) arrayList.get(U);
                    if (c81Var4.a == 11) {
                        int i9 = c81Var4.f;
                        if (i9 < 0) {
                            ((bh2) childAt).c(!v0, true);
                        } else {
                            ((bh2) childAt).c(zArr[i9], true);
                        }
                    }
                }
            }
        }
        F0();
    }

    public final void E0() {
        String G;
        int size = this.h0.j.size();
        s71 s71Var = this.Q;
        boolean z = false;
        if (size <= 0) {
            s71Var.f(false);
            return;
        }
        if (s71Var != null) {
            boolean isEmpty = this.h0.l.isEmpty();
            l81 l81Var = this.h0;
            if (isEmpty) {
                G = rf6.G(l81Var.j.size(), "Files", Integer.valueOf(this.h0.j.size()));
            } else {
                ArrayList arrayList = l81Var.b;
                int size2 = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size2) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    a81 a81Var = (a81) obj;
                    if (this.h0.l.contains(Long.valueOf(a81Var.a))) {
                        i += a81Var.b;
                    }
                }
                int size3 = this.h0.j.size() - i;
                l81 l81Var2 = this.h0;
                G = size3 > 0 ? zo6.o(rf6.G(l81Var2.l.size(), "Chats", Integer.valueOf(this.h0.l.size())), ", ", rf6.G(size3, "Files", Integer.valueOf(size3))) : rf6.G(l81Var2.l.size(), "Chats", Integer.valueOf(this.h0.l.size()));
            }
            String j0 = pm.j0(this.h0.k, false, false);
            poa poaVar = this.simpleActionBar;
            boolean z2 = rf6.a0;
            poaVar.B();
            poaVar.f.c(j0, !z2 && poaVar.N() && poaVar.R, true);
            poa poaVar2 = this.simpleActionBar;
            boolean z3 = rf6.a0;
            poaVar2.B();
            if (poaVar2.h == null) {
                if (!TextUtils.isEmpty(G)) {
                    xo xoVar = new xo(poaVar2.getContext(), true, true, true);
                    poaVar2.h = xoVar;
                    xoVar.setTextSize(pm.M(14.0f));
                    poaVar2.h.setTextColor(poaVar2.t0);
                    poaVar2.h.setGravity(19);
                    poaVar2.h.setEllipsizeByGradient(true);
                    poaVar2.h.b(0.35f, 320L, t43.h);
                    poaVar2.addView(poaVar2.h, poaVar2.indexOfChild(poaVar2.b), g2i.e(-1, 18, 51));
                    poaVar2.t();
                }
                this.Q.f(true);
            }
            xo xoVar2 = poaVar2.h;
            boolean z4 = (xoVar2 == null || xoVar2.getTag() == null) ? false : true;
            poaVar2.h.c(G, !z3 && poaVar2.N() && poaVar2.R, true);
            poaVar2.h.setTag(TextUtils.isEmpty(G) ? null : 1);
            xo xoVar3 = poaVar2.h;
            if (xoVar3 != null && xoVar3.getTag() != null) {
                z = true;
            }
            if (z4 != z) {
                poaVar2.requestLayout();
            }
            this.Q.f(true);
        }
    }

    public final void F0() {
        e81 e81Var = this.a0;
        boolean z = false;
        if (e81Var != null) {
            if (this.O) {
                e81Var.e(-1L, true, new g71[0]);
            } else if (this.K > 0) {
                g71[] g71VarArr = new g71[11];
                int i = 0;
                while (true) {
                    ArrayList arrayList = this.j0;
                    if (i >= arrayList.size()) {
                        break;
                    }
                    c81 c81Var = (c81) arrayList.get(i);
                    if (c81Var.a == 11) {
                        int i2 = c81Var.f;
                        boolean[] zArr = this.d;
                        if (i2 >= 0) {
                            long j = c81Var.g;
                            boolean z2 = zArr[i2];
                            g71 g71Var = new g71();
                            g71Var.c = j;
                            g71Var.b = z2;
                            g71VarArr[i2] = g71Var;
                        } else if (this.P) {
                            long j2 = c81Var.g;
                            boolean z3 = zArr[10];
                            g71 g71Var2 = new g71();
                            g71Var2.c = j2;
                            g71Var2.b = z3;
                            g71VarArr[10] = g71Var2;
                        }
                    }
                    i++;
                }
                if (System.currentTimeMillis() - this.e0 < 80) {
                    this.a0.n.f(true, 0.0f);
                }
                this.a0.e(this.K, true, g71VarArr);
            } else {
                e81Var.e(0L, true, new g71[0]);
            }
        }
        y71 y71Var = this.c0;
        if (y71Var == null || this.O) {
            return;
        }
        h81 h81Var = y71Var.d;
        boolean[] zArr2 = h81Var.d;
        long j3 = (zArr2[0] ? h81Var.y : 0L) + (zArr2[1] ? h81Var.H : 0L) + (zArr2[2] ? h81Var.r : 0L) + (zArr2[3] ? h81Var.x : 0L) + (zArr2[4] ? h81Var.s : 0L) + (zArr2[5] ? h81Var.w : 0L) + (zArr2[6] ? h81Var.J : 0L) + (zArr2[7] ? h81Var.f : 0L) + (zArr2[8] ? h81Var.n : 0L) + (zArr2[9] ? h81Var.I : 0L);
        ArrayList arrayList2 = h81Var.j0;
        int i3 = 0;
        while (true) {
            if (i3 >= arrayList2.size()) {
                z = true;
                break;
            }
            c81 c81Var2 = (c81) arrayList2.get(i3);
            if (c81Var2.a == 11) {
                int i4 = c81Var2.f;
                if (i4 < 0) {
                    i4 = zArr2.length - 1;
                }
                if (!zArr2[i4]) {
                    break;
                }
            }
            i3++;
        }
        y71Var.a(j3, z);
    }

    public final void H0() {
        View view = this.S;
        if (view == null) {
            return;
        }
        zn0 zn0Var = this.W;
        float f = zn0Var == null ? 0.0f : zn0Var.e;
        zn0 zn0Var2 = this.X;
        view.setTranslationY(((-(1.0f - f)) * a.getCurrentActionBarHeight()) - ((1.0f - (zn0Var2 != null ? zn0Var2.e : 0.0f)) * pm.M(44.0f)));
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
        f81 f81Var;
        s71 s71Var;
        ona onaVar;
        l81 l81Var;
        ona onaVar2 = this.f0;
        boolean z3 = onaVar2 != null && onaVar2.i0;
        boolean z4 = (!z || System.currentTimeMillis() - this.e0 >= 80) ? z : false;
        ArrayList arrayList = this.i0;
        arrayList.clear();
        ArrayList arrayList2 = this.j0;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        arrayList2.add(new c81(9, (String) null));
        arrayList2.add(new c81(10, (String) null));
        arrayList2.size();
        if (this.O) {
            arrayList2.add(new c81(12, (String) null));
            arrayList2.add(new c81(12, (String) null));
            arrayList2.add(new c81(12, (String) null));
            arrayList2.add(new c81(12, (String) null));
            arrayList2.add(new c81(12, (String) null));
        } else {
            ArrayList arrayList3 = new ArrayList();
            if (this.y > 0) {
                arrayList3.add(c81.b(0, this.y, rf6.M0(2131748399, null), ave.Uj));
            }
            if (this.H > 0) {
                arrayList3.add(c81.b(1, this.H, rf6.M0(2131748365, null), ave.Qj));
            }
            if (this.r > 0) {
                arrayList3.add(c81.b(2, this.r, rf6.M0(2131748404, null), ave.Rj));
            }
            if (this.x > 0) {
                arrayList3.add(c81.b(3, this.x, rf6.M0(2131748401, null), ave.Yj));
            }
            if (this.s > 0) {
                arrayList3.add(c81.b(4, this.s, rf6.M0(2131748411, null), ave.Vj));
            }
            if (this.w > 0) {
                arrayList3.add(c81.b(5, this.w, rf6.M0(2131748396, null), ave.Sj));
            }
            if (this.J > 0) {
                arrayList3.add(c81.b(6, this.J, rf6.M0(2131748397, null), ave.Wj));
            }
            if (this.f > 0) {
                arrayList3.add(c81.b(7, this.f, rf6.M0(2131748398, null), ave.Zj));
            }
            if (this.n > 0) {
                arrayList3.add(c81.b(8, this.n, rf6.M0(2131748402, null), ave.Yj));
            }
            if (this.I > 0) {
                arrayList3.add(c81.b(9, this.I, rf6.M0(2131748403, null), ave.Tj));
            }
            if (arrayList3.isEmpty()) {
                z2 = false;
                if (z2) {
                    arrayList2.size();
                    arrayList2.add(new c81(13, (String) null));
                    String M0 = rf6.M0(2131744232, null);
                    c81 c81Var = new c81(1);
                    c81Var.e = M0;
                    arrayList2.add(c81Var);
                }
                arrayList2.add(new c81(3, rf6.M0(2131753821, null)));
                arrayList2.add(new c81(0, 0));
                arrayList2.add(new c81(1, 0));
                arrayList2.add(new c81(2, 0));
                arrayList2.add(new c81(3, 0));
                String M02 = rf6.M0(2131748700, null);
                c81 c81Var2 = new c81(1);
                c81Var2.e = M02;
                arrayList2.add(c81Var2);
                if (this.L > 0) {
                    arrayList2.add(new c81(3, rf6.M0(2131748276, null)));
                    arrayList2.add(new c81(14));
                    String M03 = rf6.M0(2131748275, null);
                    c81 c81Var3 = new c81(1);
                    c81Var3.e = M03;
                    arrayList2.add(c81Var3);
                }
                this.V = -1;
                if (z2 && (l81Var = this.h0) != null && !l81Var.h()) {
                    this.V = arrayList2.size();
                    arrayList2.add(new c81(8, (String) null));
                }
                f81Var = this.a;
                if (f81Var != null) {
                    if (z4) {
                        f81Var.E(arrayList, arrayList2);
                    } else {
                        f81Var.f();
                    }
                }
                s71Var = this.Q;
                if (s71Var != null) {
                    s71Var.d();
                }
                onaVar = this.f0;
                if (onaVar == null) {
                    if (z3 && this.V != -1) {
                        onaVar.a();
                    }
                    ona onaVar3 = this.f0;
                    onaVar3.C();
                    onaVar3.requestLayout();
                    onaVar3.invalidate();
                    return;
                }
                return;
            }
            Collections.sort(arrayList3, new wa((byte) 13));
            ((c81) arrayList3.get(arrayList3.size() - 1)).j = true;
            if (this.Z == null) {
                this.Z = new float[11];
            }
            int i = 0;
            while (true) {
                fArr = this.Z;
                if (i >= fArr.length) {
                    break;
                }
                fArr[i] = C0(i);
                i++;
            }
            int[] iArr = this.Y;
            if (iArr == null) {
                iArr = new int[11];
                this.Y = iArr;
            }
            pm.f3(fArr, iArr);
            if (arrayList3.size() > 5) {
                arrayList2.addAll(arrayList3.subList(0, 4));
                long j = 0;
                int i2 = 0;
                for (int i3 = 4; i3 < arrayList3.size(); i3++) {
                    ((c81) arrayList3.get(i3)).i = true;
                    j += ((c81) arrayList3.get(i3)).g;
                    i2 += this.Y[((c81) arrayList3.get(i3)).f];
                }
                this.Y[10] = i2;
                arrayList2.add(c81.b(-1, j, rf6.M0(2131748400, null), ave.Tj));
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
        arrayList2.add(new c81(3, rf6.M0(2131753821, null)));
        arrayList2.add(new c81(0, 0));
        arrayList2.add(new c81(1, 0));
        arrayList2.add(new c81(2, 0));
        arrayList2.add(new c81(3, 0));
        String M022 = rf6.M0(2131748700, null);
        c81 c81Var22 = new c81(1);
        c81Var22.e = M022;
        arrayList2.add(c81Var22);
        if (this.L > 0) {
        }
        this.V = -1;
        if (z2) {
            this.V = arrayList2.size();
            arrayList2.add(new c81(8, (String) null));
        }
        f81Var = this.a;
        if (f81Var != null) {
        }
        s71Var = this.Q;
        if (s71Var != null) {
        }
        onaVar = this.f0;
        if (onaVar == null) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.C6));
        hashSet.add(Integer.valueOf(ave.H6));
        hashSet.add(Integer.valueOf(ave.G6));
        hashSet.add(Integer.valueOf(ave.Ej));
        hashSet.add(Integer.valueOf(ave.F6));
        hashSet.add(Integer.valueOf(ave.v6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackground(null);
        this.simpleActionBar.setTitlesAlpha(0.0f);
        byte b = 0;
        this.simpleActionBar.setBackButtonDrawable(new ze0(false));
        this.simpleActionBar.setTitle(rf6.M0(2131744234, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 15));
        this.simpleActionBar.B().b(1, 0, rf6.M0(2131752592, null), null, 0, null).getTextView().setTextColor(ave.v0(null, ave.xi, false));
        byte b2 = 2;
        byte b3 = 3;
        c8 e = this.simpleActionBar.E().a(2, R.drawable.ic_ab_other).e(3, R.drawable.msg_delete, rf6.M0(2131751999, null));
        this.g0 = e;
        int i = ave.j7;
        e.setIconColor(ave.v0(null, i, false));
        this.g0.setTextColor(ave.v0(null, ave.k7, false));
        this.g0.i(0.12f, i);
        boolean z = n21.a;
        if (this.g0 != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) rf6.M0(2131751999, null));
            this.g0.setText(spannableStringBuilder);
        }
        this.a = new f81(this, context, b);
        ona onaVar = new ona(context);
        this.f0 = onaVar;
        onaVar.setDebugLoggingEnabled(true);
        this.f0.setCommonInsetsManagedExternally(true);
        this.f0.setGeometry(new tm6(this, (byte) 11));
        ona onaVar2 = this.f0;
        this.fragmentView = onaVar2;
        bwe.h(ave.U6, null, onaVar2);
        pv pvVar = new pv(b3, context, this);
        this.b = pvVar;
        pvVar.z1();
        this.b.setClipToPadding(false);
        this.b.setVerticalScrollBarEnabled(false);
        pv pvVar2 = this.b;
        ona onaVar3 = this.f0;
        onaVar3.getClass();
        byte b4 = 5;
        pvVar2.setLayoutManager(new wf2((Object) onaVar3, b4));
        this.f0.v(this.b, new m71(this, b2));
        this.b.setAdapter(this.a);
        r71 r71Var = new r71(this);
        r71Var.n(350L);
        t43 t43Var = t43.h;
        r71Var.o(t43Var);
        r71Var.C = false;
        r71Var.m = false;
        this.b.setItemAnimator(r71Var);
        this.b.setOnItemClickListener(new m71(this, b3));
        this.b.l(new x(this, (byte) 12));
        View view = new View(context);
        this.S = view;
        onaVar2.addView(view, g2i.e(-1, 0, 48));
        this.W = new zn0(0, new m71(this, (byte) 4), t43Var, 380L, false);
        this.X = new zn0(1, new m71(this, b4), t43Var, 380L, false);
        H0();
        getBaseSimpleGlass().j(onaVar2, this.b, this.simpleActionBar, this.resourceProvider);
        s71 s71Var = new s71(this, context, this, this.glassEngine, this.f0);
        this.Q = s71Var;
        s71Var.H = true;
        FrameLayout frameLayout = s71Var.c;
        pm.F2(frameLayout);
        frameLayout.setTranslationY(0.0f);
        this.R = frameLayout;
        cn0 c = getBaseSimpleGlass().c.c(this.R, null, false);
        c.q(u3h.m(this.resourceProvider));
        c.r(pm.M(9.66f));
        c.s(pm.M(18.0f));
        frameLayout.setBackground(c);
        ona onaVar4 = this.f0;
        s71 s71Var2 = this.Q;
        urf viewPager = s71Var2.getViewPager();
        s71 s71Var3 = this.Q;
        Objects.requireNonNull(s71Var3);
        onaVar4.y(s71Var2, viewPager, new uf0(s71Var3, (byte) 24));
        this.f0.z(this.R);
        this.R.setLayoutParams(g2i.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        this.simpleActionBar.bringToFront();
        this.R.bringToFront();
        this.Q.setDelegate(new dig(this));
        this.Q.setCacheModel(this.h0);
        getBaseSimpleGlass().p = new wh0(this, new uf0(onaVar2, (byte) 23), b3);
        this.S.setBackground(getBaseSimpleGlass().b(this.S));
        this.simpleActionBar.setBackground(null);
        B0(this.T, this.U);
        return this.fragmentView;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.U4) {
            try {
                bf bfVar = this.c;
                if (bfVar != null) {
                    bfVar.dismiss();
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
            this.c = null;
            if (this.a != null) {
                this.e = wi7.c0(this.currentAccount).U();
                if (this.g0 != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) rf6.M0(2131751999, null));
                    this.g0.setText(spannableStringBuilder);
                }
                I0(true);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        q20 q20Var = new q20(this, (byte) 1);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dwe(this.b, 16, new Class[]{pte.class, fqa.class, v7b.class, xi5.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.X5));
        arrayList.add(new dwe(this.b, 0, new Class[]{v7b.class}, new String[]{"paintFill"}, (Drawable[]) null, (cwe) null, ave.Cj));
        int i = ave.s6;
        arrayList.add(new dwe(this.b, 0, new Class[]{v7b.class}, new String[]{"calculationgTextView"}, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, q20Var, ave.b5));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Qj));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Rj));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Sj));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Tj));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Uj));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Vj));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Wj));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Xj));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return !this.k0 ? super.isLightStatusBar() : pm.B(ave.v0(null, ave.U6, false)) > 0.721f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        ona onaVar;
        return this.Q == null || motionEvent == null || (onaVar = this.f0) == null || !onaVar.c() || this.f0.o(motionEvent.getX(), motionEvent.getY()) || this.Q.getViewPager().b == 0;
    }

    public final void m0(a81 a81Var, k85[] k85VarArr, l81 l81Var) {
        b81 b81Var;
        HashSet hashSet;
        long j;
        long j2;
        k85 k85Var;
        bf bfVar = new bf(3, null, getParentActivity());
        bfVar.m0 = false;
        bfVar.r(500L);
        HashSet hashSet2 = new HashSet();
        long j3 = this.K;
        int i = 0;
        while (i < 8) {
            if ((k85VarArr == null || ((k85Var = k85VarArr[i]) != null && k85Var.b)) && (b81Var = (b81) a81Var.d.get(i)) != null) {
                hashSet2.addAll(b81Var.b);
                hashSet = hashSet2;
                long j4 = a81Var.c;
                long j5 = b81Var.a;
                a81Var.c = j4 - j5;
                this.K -= j5;
                this.M += j5;
                a81Var.d.delete(i);
                if (i == 0) {
                    this.y -= b81Var.a;
                } else if (i == 1) {
                    this.H -= b81Var.a;
                } else if (i == 2) {
                    this.r -= b81Var.a;
                } else if (i == 3) {
                    this.x -= b81Var.a;
                } else if (i == 4) {
                    this.s -= b81Var.a;
                } else if (i == 5) {
                    this.J -= b81Var.a;
                } else {
                    char c = 7;
                    if (i == 7) {
                        int i2 = 0;
                        while (i2 < b81Var.b.size()) {
                            k81 k81Var = (k81) b81Var.b.get(i2);
                            String absolutePath = ((k81) b81Var.b.get(i2)).a.getAbsolutePath();
                            char c2 = A0(6, absolutePath) ? c : (A0(0, absolutePath) || A0(100, absolutePath)) ? (char) 0 : (A0(2, absolutePath) || A0(101, absolutePath)) ? (char) 1 : (char) 6;
                            int i3 = i2;
                            if (c2 == c) {
                                j2 = j3;
                                this.w -= k81Var.c;
                            } else {
                                j2 = j3;
                                if (c2 == 0) {
                                    this.y -= k81Var.c;
                                } else if (c2 == 1) {
                                    this.H -= k81Var.c;
                                } else {
                                    this.f -= k81Var.c;
                                }
                            }
                            i2 = i3 + 1;
                            j3 = j2;
                            c = 7;
                        }
                    } else {
                        j = j3;
                        this.f -= b81Var.a;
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
        if (a81Var.d.size() == 0) {
            this.h0.b.remove(a81Var);
        }
        I0(true);
        if (l81Var != null) {
            Iterator it = l81Var.j.iterator();
            while (it.hasNext()) {
                k81 k81Var2 = (k81) it.next();
                HashSet hashSet4 = hashSet3;
                if (!hashSet4.contains(k81Var2)) {
                    long j7 = this.K;
                    long j8 = k81Var2.c;
                    this.K = j7 - j8;
                    this.M += j8;
                    hashSet4.add(k81Var2);
                    a81Var.b(k81Var2);
                    byte b = k81Var2.d;
                    if (b == 0) {
                        this.y -= k81Var2.c;
                    } else if (b == 1) {
                        this.H -= k81Var2.c;
                    } else if (b == 2) {
                        this.r -= k81Var2.c;
                    } else if (b == 3) {
                        this.x -= k81Var2.c;
                    } else if (b == 4) {
                        this.s -= k81Var2.c;
                    }
                }
                hashSet3 = hashSet4;
            }
        }
        HashSet hashSet5 = hashSet3;
        Iterator it2 = hashSet5.iterator();
        while (it2.hasNext()) {
            k81 k81Var3 = (k81) it2.next();
            l81 l81Var2 = this.h0;
            if (l81Var2.j.remove(k81Var3)) {
                l81Var2.k -= k81Var3.c;
            }
            ArrayList e = l81Var2.e(k81Var3.d);
            if (e != null) {
                e.remove(k81Var3);
            }
        }
        c41 Q = j41.b0(this).Q(R.raw.ic_delete, 36, rf6.a0(null, null, 2131752588, pm.j0(j6 - this.K, false, false)));
        Q.s = false;
        Q.j();
        ArrayList arrayList = new ArrayList(hashSet5);
        ye4 ye4Var = getFileLoader().d;
        ye4Var.getClass();
        ye4Var.i(new ly3(ye4Var, arrayList, (byte) 26));
        getFileLoader().c();
        getFileLoader().getClass();
        le4.N.b(new zv0(this, arrayList, bfVar, (byte) 9));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n0(p pVar, w71 w71Var) {
        boolean[] zArr;
        int i;
        int i2;
        int i3;
        p71 p71Var;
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
        p71 p71Var2 = new p71(pVar, iArr, i10, b);
        bb7 bb7Var = new bb7((Object) pVar, (Object) iArr, i10, currentTimeMillis, (byte) 4);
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
                    p71Var = p71Var2;
                    i = 7;
                    i4 = 0;
                } else if (i11 == 1) {
                    j = j2 + this.H;
                    i4 = i7;
                    i3 = i9;
                    p71Var = p71Var2;
                    i = 7;
                } else {
                    if (i11 == i7) {
                        j = j2 + this.r;
                        i4 = i8;
                        i3 = i9;
                        p71Var = p71Var2;
                        i = 7;
                        i2 = 9;
                        i9 = 1;
                    } else {
                        if (i11 == i8) {
                            j = j2 + this.x;
                            i4 = i8;
                            i3 = i9;
                            p71Var = p71Var2;
                            i = 7;
                            i9 = i7;
                        } else if (i11 == i9) {
                            j = j2 + this.s;
                            i3 = i9;
                            p71Var = p71Var2;
                            i = 7;
                            i2 = 9;
                            i9 = 0;
                            i4 = 1;
                        } else if (i11 == 5) {
                            j = j2 + this.w;
                            i3 = i9;
                            p71Var = p71Var2;
                            i = 7;
                            i4 = 6;
                        } else if (i11 == 6) {
                            j = j2 + this.J;
                            i3 = i9;
                            p71Var = p71Var2;
                            i = 7;
                            i4 = 100;
                        } else {
                            i = 7;
                            if (i11 == 7) {
                                j = j2 + this.f;
                                i4 = i9;
                                i3 = i4;
                                p71Var = p71Var2;
                                i2 = 9;
                                i9 = 5;
                            } else if (i11 == 8) {
                                j = j2 + this.n;
                                i4 = i9;
                                i3 = i4;
                                p71Var = p71Var2;
                            } else {
                                i2 = 9;
                                i3 = i9;
                                p71Var = p71Var2;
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
                        p71Var2 = p71Var;
                    } else {
                        if (i11 == i) {
                            try {
                                file = new File(org.telegram.messenger.a.h(), "rasterized/wallpaper");
                                file.mkdirs();
                            } catch (Exception e) {
                                try {
                                    qe4.g(e, true);
                                    file = null;
                                } catch (Exception e2) {
                                    qe4.g(e2, true);
                                }
                            }
                            l0(file.getAbsolutePath(), 0, null, null);
                        }
                        File R0 = i11 == i2 ? pm.R0() : i4 == 100 ? new File(le4.k(i3), "acache") : le4.k(i4);
                        if (R0 != null) {
                            p71Var2 = p71Var;
                            l0(R0.getAbsolutePath(), i9, null, p71Var2);
                        } else {
                            p71Var2 = p71Var;
                        }
                        iArr[0] = iArr[0] + 1;
                        bb7Var.run();
                        if (i4 == 100) {
                            File k = le4.k(i3);
                            if (k != null) {
                                l0(k.getAbsolutePath(), 3, null, p71Var2);
                            }
                            iArr[0] = iArr[0] + 1;
                            bb7Var.run();
                        }
                        if (i4 == 0) {
                            i5 = 100;
                        } else if (i4 == 2) {
                            i5 = 101;
                        } else {
                            c = 0;
                            i6 = 101;
                            if (i4 == 3) {
                                File k2 = le4.k(5);
                                if (k2 != null) {
                                    l0(k2.getAbsolutePath(), i9, null, p71Var2);
                                }
                                iArr[c] = iArr[c] + 1;
                                bb7Var.run();
                            }
                            if (i11 != i2) {
                                this.I = u0(pm.R0(), 1);
                            } else {
                                if (i4 == i3) {
                                    this.f = u0(le4.k(i3), 5);
                                    this.n = u0(le4.k(i3), i3);
                                } else {
                                    if (i4 == 1) {
                                        this.s = u0(le4.k(1), i9);
                                    } else if (i4 == 6) {
                                        this.w = u0(le4.k(6), i9);
                                    } else if (i4 == 3) {
                                        if (i9 == 1) {
                                            long u0 = u0(le4.k(3), i9);
                                            this.r = u0;
                                            this.r = u0(le4.k(5), i9) + u0;
                                        } else {
                                            long u02 = u0(le4.k(3), i9);
                                            this.x = u02;
                                            this.x = u0(le4.k(5), i9) + u02;
                                        }
                                    } else if (i4 == 0) {
                                        long u03 = u0(le4.k(0), i9);
                                        this.y = u03;
                                        this.y = u0(le4.k(100), i9) + u03;
                                    } else if (i4 == 2) {
                                        long u04 = u0(le4.k(2), i9);
                                        this.H = u04;
                                        this.H = u0(le4.k(i6), i9) + u04;
                                    } else if (i4 == 100) {
                                        i3 = 4;
                                        this.J = u0(new File(le4.k(4), "acache"), i9);
                                        long u05 = u0(le4.k(4), 3);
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
                        File k3 = le4.k(i5);
                        i6 = 101;
                        if (k3 != null) {
                            l0(k3.getAbsolutePath(), i9, null, p71Var2);
                        }
                        c = 0;
                        iArr[0] = iArr[0] + 1;
                        bb7Var.run();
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
            ye4 ye4Var = le4.I(this.currentAccount).d;
            ye4Var.f.clear();
            ye4.j.clear();
            ye4Var.i(new xx3((Object) ye4Var, (byte) 22));
        }
        le4.I(this.currentAccount).j();
        pm.h3(new q71((byte) 0, j2, (ss7) this, (Object) w71Var, z2));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    public final void o0(boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = rf6.M0(2131748407, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) rf6.M0(2131748409, null));
        spannableStringBuilder.append((CharSequence) "\n\n");
        zo6.v("LocalDatabaseClearText2", null, 2131748408, new Object[]{pm.j0(this.e, false, false)}, spannableStringBuilder);
        bfVar.X = spannableStringBuilder;
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        alertDialog$Builder.j(rf6.M0(2131752592, null), new y51(this, z, (byte) 1));
        showDialog(bfVar);
        TextView textView = (TextView) bfVar.d(-1);
        if (textView != null) {
            bwe.X(textView, ave.k7, null);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        l81 l81Var = this.h0;
        if (l81Var == null || l81Var.j.isEmpty()) {
            return super.onBackPressed(z);
        }
        if (z) {
            this.h0.d();
            s71 s71Var = this.Q;
            if (s71Var != null) {
                s71Var.f(false);
                this.Q.e();
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        l0 = false;
        getNotificationCenter().b(this, ws7.U4);
        this.e = wi7.c0(this.currentAccount).U();
        Utilities.e.b(new l71(this, (byte) 2));
        this.e0 = System.currentTimeMillis();
        I0(false);
        F0();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ws7.U4);
        try {
            bf bfVar = this.c;
            if (bfVar != null) {
                bfVar.dismiss();
            }
        } catch (Exception unused) {
        }
        this.c = null;
        l0 = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        B0(i2, i4);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        yc0 yc0Var;
        if (i == 4) {
            for (int i2 : iArr) {
                if (i2 != 0) {
                    return;
                }
            }
            if (Build.VERSION.SDK_INT < 30 || (yc0Var = FilesMigrationService.e) == null) {
                return;
            }
            yc0Var.y0();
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
                c8Var.setIconColor(ave.v0(null, ave.j7, false));
            }
            xg3 xg3Var = this.d0;
            if (xg3Var != null) {
                xg3Var.o0(ave.v0(null, ave.b5, false));
            }
            try {
                c8 c8Var2 = this.g0;
                if (c8Var2 != null) {
                    c8Var2.setTextColor(ave.v0(null, ave.k7, false));
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        if (f > 0.5f && !this.k0) {
            this.k0 = true;
            ws7.e().k(ws7.A4, new Object[0]);
        }
        super.onTransitionAnimationProgress(z, f);
    }

    public final void p0() {
        if (this.h0.j.size() == 0 || getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = rf6.M0(2131752021, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = rf6.M0(2131752018, null);
        alertDialog$Builder.j(rf6.M0(2131752024, null), new m71(this, (byte) 0));
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        showDialog(bfVar);
        TextView textView = (TextView) bfVar.d(-1);
        if (textView != null) {
            bwe.X(textView, ave.k7, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r0(File file, int i, LongSparseArray longSparseArray, l81 l81Var) {
        File[] listFiles;
        if (file == null || (listFiles = file.listFiles()) == null) {
            return;
        }
        for (File file2 : listFiles) {
            if (l0) {
                return;
            }
            if (file2.isDirectory()) {
                r0(file2, i, longSparseArray, l81Var);
            } else if (!file2.getName().equals(".nomedia")) {
                xe4 f = getFileLoader().d.f(file2, null);
                String lowerCase = file2.getName().toLowerCase();
                int i2 = (lowerCase.endsWith(".mp3") || lowerCase.endsWith(".m4a")) ? 3 : i;
                k81 k81Var = new k81(file2);
                long length = file2.length();
                k81Var.c = length;
                byte b = i2;
                if (f != null) {
                    k81Var.b = f.a;
                    k81Var.g = f.b;
                    int i3 = f.c;
                    k81Var.h = i3;
                    b = i2;
                    if (i3 == 23) {
                        b = i2;
                        if (length > 0) {
                            b = 7;
                        }
                    }
                }
                k81Var.d = b;
                long j = k81Var.b;
                if (j != 0) {
                    a81 a81Var = (a81) longSparseArray.get(j, null);
                    a81 a81Var2 = a81Var;
                    if (a81Var == null) {
                        a81 a81Var3 = new a81(k81Var.b);
                        longSparseArray.put(k81Var.b, a81Var3);
                        a81Var2 = a81Var3;
                    }
                    a81Var2.a(k81Var, b);
                }
                if (b != 6) {
                    l81Var.e(b).add(k81Var);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final boolean v0() {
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
            c81 c81Var = (c81) arrayList.get(i2);
            if (c81Var.a == 11 && !c81Var.i && (i = c81Var.f) >= 0) {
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

    public final void w0(bf bfVar) {
        le4.I(this.currentAccount).j();
        try {
            bfVar.dismiss();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void x0(boolean z, long j, w71 w71Var) {
        if (z) {
            sq5.z().f();
        }
        byte b = 1;
        try {
            bf bfVar = this.c;
            if (bfVar != null) {
                bfVar.dismiss();
                this.c = null;
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
        getMediaDataController().D0.b();
        pm.i3(new uu((Object) this, j, (byte) 5), 150L);
        cw6.e0(this.currentAccount).x(true);
        ye4 ye4Var = getFileLoader().d;
        ye4Var.d();
        ye4Var.a.b(new l71(this, b));
        w71Var.run();
    }

    public final void y0(boolean z) {
        if (getParentActivity() == null) {
            return;
        }
        bf bfVar = new bf(3, null, getParentActivity());
        this.c = bfVar;
        bfVar.m0 = false;
        bfVar.r(500L);
        gg7 w1 = gg7.w1(this.currentAccount);
        w1.L1.b();
        w1.H1.b();
        w1.I1.b();
        w1.J1.b();
        w1.K1.b();
        if (z) {
            wi7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new sg7(messagesStorage, (byte) 19));
        } else {
            wi7 messagesStorage2 = getMessagesStorage();
            messagesStorage2.a.b(new sg7(messagesStorage2, (byte) 23));
        }
    }

    public final /* synthetic */ void z0(float f) {
        this.simpleActionBar.setTitlesAlpha(f);
        H0();
        this.fragmentView.invalidate();
    }
}
