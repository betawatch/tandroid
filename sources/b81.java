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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class b81 extends e implements fq7 {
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
    public m71 Q;
    public FrameLayout R;
    public View S;
    public int T;
    public int U;
    public int V;
    public wn0 W;
    public wn0 X;
    public int[] Y;
    public float[] Z;
    public z71 a;
    public y71 a0;
    public pv b;
    public o71 b0;
    public bf c;
    public s71 c0;
    public final boolean[] d;
    public vf3 d0;
    public long e;
    public long e0;
    public long f;
    public ria f0;
    public c8 g0;
    public long h;
    public f81 h0;
    public final ArrayList i0;
    public final ArrayList j0;
    public boolean k0;
    public long n;
    public long r;
    public long s;
    public long w;
    public long x;
    public long y;

    public b81() {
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
        if (str == null || sc4.k(i) == null) {
            return false;
        }
        return str.contains(sc4.k(i).getAbsolutePath());
    }

    public static void j0(xjf xjfVar) {
        Long l = n0;
        if (l != null) {
            xjfVar.a(l);
            if (System.currentTimeMillis() - m0 < 5000) {
                return;
            }
        }
        Utilities.f.b(new xo0(xjfVar, (byte) 3));
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void k0(String str, int i, int[] iArr, j71 j71Var) {
        File[] listFiles;
        int r0 = r0(i, str);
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
                    if (j71Var != null) {
                        j71Var.a(Float.valueOf(i2 / r0));
                    }
                } else if (!"drafts".equals(file2.getName())) {
                    k0(vd4.s(str, "/", name), i, iArr, j71Var);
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
    public static int r0(int i, String str) {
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
                i2 = file2.isDirectory() ? i2 + r0(i, str + "/" + name) : i2 + 1;
            }
        }
        return i2;
    }

    public static String t0(float f) {
        if (f < 0.001f) {
            return String.format("<%.1f%%", Float.valueOf(0.1f));
        }
        float round = Math.round(f * 100.0f);
        return round <= 0.0f ? String.format("<%d%%", 1) : String.format("%d%%", Integer.valueOf((int) round));
    }

    public static void u0(i82 i82Var) {
        Long l;
        Long l2 = o0;
        if (l2 == null || (l = p0) == null) {
            Utilities.f.b(new zs0(i82Var, (byte) 16));
        } else {
            i82Var.a(l2, l);
        }
    }

    public static long v0(File file, int i) {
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
        pv pvVar = this.b;
        if (pvVar != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight() / 2;
            int z = b50.z(48.0f, i, -pm.M(8.0f));
            int z2 = b50.z(48.0f, i2, -pm.M(8.0f));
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
                ria riaVar = this.f0;
                riaVar.C();
                riaVar.requestLayout();
                riaVar.invalidate();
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
                w71 w71Var = (w71) arrayList.get(i4);
                if (w71Var.a != 11 || w71Var.i || (i3 = w71Var.f) < 0 || !zArr[i3]) {
                }
            }
            yx0.H.a();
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
                w71 w71Var2 = (w71) arrayList.get(i5);
                if (w71Var2.a == 11 && !w71Var2.i && (i2 = w71Var2.f) >= 0) {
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
                w71 w71Var3 = (w71) arrayList.get(i7);
                if (w71Var3.a == 11 && w71Var3.i && (i = w71Var3.f) >= 0) {
                    zArr[i] = !w0;
                }
            }
        }
        for (int i8 = 0; i8 < this.b.getChildCount(); i8++) {
            View childAt = this.b.getChildAt(i8);
            if (childAt instanceof gg2) {
                this.b.getClass();
                int U = RecyclerView.U(childAt);
                if (U >= 0) {
                    w71 w71Var4 = (w71) arrayList.get(U);
                    if (w71Var4.a == 11) {
                        int i9 = w71Var4.f;
                        if (i9 < 0) {
                            ((gg2) childAt).c(!w0, true);
                        } else {
                            ((gg2) childAt).c(zArr[i9], true);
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
        m71 m71Var = this.Q;
        boolean z = false;
        if (size <= 0) {
            m71Var.f(false);
            return;
        }
        if (m71Var != null) {
            boolean isEmpty = this.h0.l.isEmpty();
            f81 f81Var = this.h0;
            if (isEmpty) {
                G = md6.G(f81Var.j.size(), "Files", Integer.valueOf(this.h0.j.size()));
            } else {
                ArrayList arrayList = f81Var.b;
                int size2 = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size2) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    u71 u71Var = (u71) obj;
                    if (this.h0.l.contains(Long.valueOf(u71Var.a))) {
                        i += u71Var.b;
                    }
                }
                int size3 = this.h0.j.size() - i;
                f81 f81Var2 = this.h0;
                G = size3 > 0 ? tm6.p(md6.G(f81Var2.l.size(), "Chats", Integer.valueOf(this.h0.l.size())), ", ", md6.G(size3, "Files", Integer.valueOf(size3))) : md6.G(f81Var2.l.size(), "Chats", Integer.valueOf(this.h0.l.size()));
            }
            String j0 = pm.j0(this.h0.k, false, false);
            sja sjaVar = this.simpleActionBar;
            boolean z2 = md6.a0;
            sjaVar.B();
            sjaVar.f.c(j0, !z2 && sjaVar.O() && sjaVar.R, true);
            sja sjaVar2 = this.simpleActionBar;
            boolean z3 = md6.a0;
            sjaVar2.B();
            if (sjaVar2.h == null) {
                if (!TextUtils.isEmpty(G)) {
                    xo xoVar = new xo(sjaVar2.getContext(), true, true, true);
                    sjaVar2.h = xoVar;
                    xoVar.setTextSize(pm.M(14.0f));
                    sjaVar2.h.setTextColor(sjaVar2.t0);
                    sjaVar2.h.setGravity(19);
                    sjaVar2.h.setEllipsizeByGradient(true);
                    sjaVar2.h.b(0.35f, 320L, q33.h);
                    sjaVar2.addView(sjaVar2.h, sjaVar2.indexOfChild(sjaVar2.b), f2i.e(-1, 18, 51));
                    sjaVar2.t();
                }
                this.Q.f(true);
            }
            xo xoVar2 = sjaVar2.h;
            boolean z4 = (xoVar2 == null || xoVar2.getTag() == null) ? false : true;
            sjaVar2.h.c(G, !z3 && sjaVar2.O() && sjaVar2.R, true);
            sjaVar2.h.setTag(TextUtils.isEmpty(G) ? null : 1);
            xo xoVar3 = sjaVar2.h;
            if (xoVar3 != null && xoVar3.getTag() != null) {
                z = true;
            }
            if (z4 != z) {
                sjaVar2.requestLayout();
            }
            this.Q.f(true);
        }
    }

    public final void G0() {
        y71 y71Var = this.a0;
        boolean z = false;
        if (y71Var != null) {
            if (this.O) {
                y71Var.e(-1L, true, new a71[0]);
            } else if (this.K > 0) {
                a71[] a71VarArr = new a71[11];
                int i = 0;
                while (true) {
                    ArrayList arrayList = this.j0;
                    if (i >= arrayList.size()) {
                        break;
                    }
                    w71 w71Var = (w71) arrayList.get(i);
                    if (w71Var.a == 11) {
                        int i2 = w71Var.f;
                        boolean[] zArr = this.d;
                        if (i2 >= 0) {
                            long j = w71Var.g;
                            boolean z2 = zArr[i2];
                            a71 a71Var = new a71();
                            a71Var.c = j;
                            a71Var.b = z2;
                            a71VarArr[i2] = a71Var;
                        } else if (this.P) {
                            long j2 = w71Var.g;
                            boolean z3 = zArr[10];
                            a71 a71Var2 = new a71();
                            a71Var2.c = j2;
                            a71Var2.b = z3;
                            a71VarArr[10] = a71Var2;
                        }
                    }
                    i++;
                }
                if (System.currentTimeMillis() - this.e0 < 80) {
                    this.a0.n.f(true, 0.0f);
                }
                this.a0.e(this.K, true, a71VarArr);
            } else {
                y71Var.e(0L, true, new a71[0]);
            }
        }
        s71 s71Var = this.c0;
        if (s71Var == null || this.O) {
            return;
        }
        b81 b81Var = s71Var.d;
        boolean[] zArr2 = b81Var.d;
        long j3 = (zArr2[0] ? b81Var.y : 0L) + (zArr2[1] ? b81Var.H : 0L) + (zArr2[2] ? b81Var.r : 0L) + (zArr2[3] ? b81Var.x : 0L) + (zArr2[4] ? b81Var.s : 0L) + (zArr2[5] ? b81Var.w : 0L) + (zArr2[6] ? b81Var.J : 0L) + (zArr2[7] ? b81Var.f : 0L) + (zArr2[8] ? b81Var.n : 0L) + (zArr2[9] ? b81Var.I : 0L);
        ArrayList arrayList2 = b81Var.j0;
        int i3 = 0;
        while (true) {
            if (i3 >= arrayList2.size()) {
                z = true;
                break;
            }
            w71 w71Var2 = (w71) arrayList2.get(i3);
            if (w71Var2.a == 11) {
                int i4 = w71Var2.f;
                if (i4 < 0) {
                    i4 = zArr2.length - 1;
                }
                if (!zArr2[i4]) {
                    break;
                }
            }
            i3++;
        }
        s71Var.a(j3, z);
    }

    public final void H0() {
        View view = this.S;
        if (view == null) {
            return;
        }
        wn0 wn0Var = this.W;
        float f = wn0Var == null ? 0.0f : wn0Var.e;
        wn0 wn0Var2 = this.X;
        view.setTranslationY(((-(1.0f - f)) * a.getCurrentActionBarHeight()) - ((1.0f - (wn0Var2 != null ? wn0Var2.e : 0.0f)) * pm.M(44.0f)));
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
        z71 z71Var;
        m71 m71Var;
        ria riaVar;
        f81 f81Var;
        ria riaVar2 = this.f0;
        boolean z3 = riaVar2 != null && riaVar2.i0;
        boolean z4 = (!z || System.currentTimeMillis() - this.e0 >= 80) ? z : false;
        ArrayList arrayList = this.i0;
        arrayList.clear();
        ArrayList arrayList2 = this.j0;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        arrayList2.add(new w71(9, (String) null));
        arrayList2.add(new w71(10, (String) null));
        arrayList2.size();
        if (this.O) {
            arrayList2.add(new w71(12, (String) null));
            arrayList2.add(new w71(12, (String) null));
            arrayList2.add(new w71(12, (String) null));
            arrayList2.add(new w71(12, (String) null));
            arrayList2.add(new w71(12, (String) null));
        } else {
            ArrayList arrayList3 = new ArrayList();
            if (this.y > 0) {
                arrayList3.add(w71.b(0, this.y, md6.M0(2131748399, null), eve.Uj));
            }
            if (this.H > 0) {
                arrayList3.add(w71.b(1, this.H, md6.M0(2131748365, null), eve.Qj));
            }
            if (this.r > 0) {
                arrayList3.add(w71.b(2, this.r, md6.M0(2131748404, null), eve.Rj));
            }
            if (this.x > 0) {
                arrayList3.add(w71.b(3, this.x, md6.M0(2131748401, null), eve.Yj));
            }
            if (this.s > 0) {
                arrayList3.add(w71.b(4, this.s, md6.M0(2131748411, null), eve.Vj));
            }
            if (this.w > 0) {
                arrayList3.add(w71.b(5, this.w, md6.M0(2131748396, null), eve.Sj));
            }
            if (this.J > 0) {
                arrayList3.add(w71.b(6, this.J, md6.M0(2131748397, null), eve.Wj));
            }
            if (this.f > 0) {
                arrayList3.add(w71.b(7, this.f, md6.M0(2131748398, null), eve.Zj));
            }
            if (this.n > 0) {
                arrayList3.add(w71.b(8, this.n, md6.M0(2131748402, null), eve.Yj));
            }
            if (this.I > 0) {
                arrayList3.add(w71.b(9, this.I, md6.M0(2131748403, null), eve.Tj));
            }
            if (arrayList3.isEmpty()) {
                z2 = false;
                if (z2) {
                    arrayList2.size();
                    arrayList2.add(new w71(13, (String) null));
                    String M0 = md6.M0(2131744197, null);
                    w71 w71Var = new w71(1);
                    w71Var.e = M0;
                    arrayList2.add(w71Var);
                }
                arrayList2.add(new w71(3, md6.M0(2131753821, null)));
                arrayList2.add(new w71(0, 0));
                arrayList2.add(new w71(1, 0));
                arrayList2.add(new w71(2, 0));
                arrayList2.add(new w71(3, 0));
                String M02 = md6.M0(2131748700, null);
                w71 w71Var2 = new w71(1);
                w71Var2.e = M02;
                arrayList2.add(w71Var2);
                if (this.L > 0) {
                    arrayList2.add(new w71(3, md6.M0(2131748276, null)));
                    arrayList2.add(new w71(14));
                    String M03 = md6.M0(2131748275, null);
                    w71 w71Var3 = new w71(1);
                    w71Var3.e = M03;
                    arrayList2.add(w71Var3);
                }
                this.V = -1;
                if (z2 && (f81Var = this.h0) != null && !f81Var.h()) {
                    this.V = arrayList2.size();
                    arrayList2.add(new w71(8, (String) null));
                }
                z71Var = this.a;
                if (z71Var != null) {
                    if (z4) {
                        z71Var.E(arrayList, arrayList2);
                    } else {
                        z71Var.f();
                    }
                }
                m71Var = this.Q;
                if (m71Var != null) {
                    m71Var.d();
                }
                riaVar = this.f0;
                if (riaVar == null) {
                    if (z3 && this.V != -1) {
                        riaVar.a();
                    }
                    ria riaVar3 = this.f0;
                    riaVar3.C();
                    riaVar3.requestLayout();
                    riaVar3.invalidate();
                    return;
                }
                return;
            }
            Collections.sort(arrayList3, new wa((byte) 13));
            ((w71) arrayList3.get(arrayList3.size() - 1)).j = true;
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
            pm.f3(fArr, iArr);
            if (arrayList3.size() > 5) {
                arrayList2.addAll(arrayList3.subList(0, 4));
                long j = 0;
                int i2 = 0;
                for (int i3 = 4; i3 < arrayList3.size(); i3++) {
                    ((w71) arrayList3.get(i3)).i = true;
                    j += ((w71) arrayList3.get(i3)).g;
                    i2 += this.Y[((w71) arrayList3.get(i3)).f];
                }
                this.Y[10] = i2;
                arrayList2.add(w71.b(-1, j, md6.M0(2131748400, null), eve.Tj));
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
        arrayList2.add(new w71(3, md6.M0(2131753821, null)));
        arrayList2.add(new w71(0, 0));
        arrayList2.add(new w71(1, 0));
        arrayList2.add(new w71(2, 0));
        arrayList2.add(new w71(3, 0));
        String M022 = md6.M0(2131748700, null);
        w71 w71Var22 = new w71(1);
        w71Var22.e = M022;
        arrayList2.add(w71Var22);
        if (this.L > 0) {
        }
        this.V = -1;
        if (z2) {
            this.V = arrayList2.size();
            arrayList2.add(new w71(8, (String) null));
        }
        z71Var = this.a;
        if (z71Var != null) {
        }
        m71Var = this.Q;
        if (m71Var != null) {
        }
        riaVar = this.f0;
        if (riaVar == null) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eve.X6));
        hashSet.add(Integer.valueOf(eve.C6));
        hashSet.add(Integer.valueOf(eve.H6));
        hashSet.add(Integer.valueOf(eve.G6));
        hashSet.add(Integer.valueOf(eve.Ej));
        hashSet.add(Integer.valueOf(eve.F6));
        hashSet.add(Integer.valueOf(eve.v6));
        hashSet.add(Integer.valueOf(eve.n8));
        hashSet.add(Integer.valueOf(eve.u8));
        hashSet.add(Integer.valueOf(eve.p8));
        hashSet.add(Integer.valueOf(eve.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackground(null);
        this.simpleActionBar.setTitlesAlpha(0.0f);
        byte b = 0;
        this.simpleActionBar.setBackButtonDrawable(new ye0(false));
        this.simpleActionBar.setTitle(md6.M0(2131744199, null));
        byte b2 = 15;
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, b2));
        this.simpleActionBar.B().b(1, 0, md6.M0(2131752592, null), null, 0, null).getTextView().setTextColor(eve.v0(null, eve.xi, false));
        byte b3 = 2;
        byte b4 = 3;
        c8 e = this.simpleActionBar.E().a(2, R.drawable.ic_ab_other).e(3, R.drawable.msg_delete, md6.M0(2131751999, null));
        this.g0 = e;
        int i = eve.j7;
        e.setIconColor(eve.v0(null, i, false));
        this.g0.setTextColor(eve.v0(null, eve.k7, false));
        this.g0.i(0.12f, i);
        boolean z = i21.a;
        if (this.g0 != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) md6.M0(2131751999, null));
            this.g0.setText(spannableStringBuilder);
        }
        this.a = new z71(this, context, b);
        ria riaVar = new ria(context);
        this.f0 = riaVar;
        riaVar.setDebugLoggingEnabled(true);
        this.f0.setCommonInsetsManagedExternally(true);
        byte b5 = 12;
        this.f0.setGeometry(new yhg(this, b5));
        ria riaVar2 = this.f0;
        this.fragmentView = riaVar2;
        fwe.h(eve.U6, null, riaVar2);
        pv pvVar = new pv(b4, context, this);
        this.b = pvVar;
        pvVar.z1();
        this.b.setClipToPadding(false);
        this.b.setVerticalScrollBarEnabled(false);
        pv pvVar2 = this.b;
        ria riaVar3 = this.f0;
        riaVar3.getClass();
        byte b6 = 5;
        pvVar2.setLayoutManager(new bf2((Object) riaVar3, b6));
        this.f0.v(this.b, new g71(this, b3));
        this.b.setAdapter(this.a);
        l71 l71Var = new l71(this);
        l71Var.n(350L);
        q33 q33Var = q33.h;
        l71Var.o(q33Var);
        l71Var.C = false;
        l71Var.m = false;
        this.b.setItemAnimator(l71Var);
        this.b.setOnItemClickListener(new g71(this, b4));
        this.b.l(new x(this, b5));
        View view = new View(context);
        this.S = view;
        riaVar2.addView(view, f2i.e(-1, 0, 48));
        this.W = new wn0(0, new g71(this, (byte) 4), q33Var, 380L, false);
        this.X = new wn0(1, new g71(this, b6), q33Var, 380L, false);
        H0();
        getBaseSimpleGlass().j(riaVar2, this.b, this.simpleActionBar, this.resourceProvider);
        m71 m71Var = new m71(this, context, this, this.glassEngine, this.f0);
        this.Q = m71Var;
        m71Var.H = true;
        FrameLayout frameLayout = m71Var.c;
        pm.F2(frameLayout);
        frameLayout.setTranslationY(0.0f);
        this.R = frameLayout;
        zm0 c = getBaseSimpleGlass().c.c(this.R, null, false);
        c.q(n3h.m(this.resourceProvider));
        c.r(pm.M(9.66f));
        c.s(pm.M(18.0f));
        frameLayout.setBackground(c);
        ria riaVar4 = this.f0;
        m71 m71Var2 = this.Q;
        srf viewPager = m71Var2.getViewPager();
        m71 m71Var3 = this.Q;
        Objects.requireNonNull(m71Var3);
        riaVar4.y(m71Var2, viewPager, new tf0(m71Var3, (byte) 24));
        this.f0.z(this.R);
        this.R.setLayoutParams(f2i.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        this.simpleActionBar.bringToFront();
        this.R.bringToFront();
        this.Q.setDelegate(new mm9(this, b2));
        this.Q.setCacheModel(this.h0);
        getBaseSimpleGlass().p = new vh0(this, new tf0(riaVar2, (byte) 23), b4);
        this.S.setBackground(getBaseSimpleGlass().b(this.S));
        this.simpleActionBar.setBackground(null);
        C0(this.T, this.U);
        return this.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.U4) {
            try {
                bf bfVar = this.c;
                if (bfVar != null) {
                    bfVar.dismiss();
                }
            } catch (Exception e) {
                xc4.g(e, true);
            }
            this.c = null;
            if (this.a != null) {
                this.e = hg7.c0(this.currentAccount).U();
                if (this.g0 != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) md6.M0(2131751999, null));
                    this.g0.setText(spannableStringBuilder);
                }
                I0(true);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        p20 p20Var = new p20(this, (byte) 1);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new hwe(this.b, 16, new Class[]{tte.class, jla.class, q2b.class, bh5.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.X5));
        arrayList.add(new hwe(this.b, 0, new Class[]{q2b.class}, new String[]{"paintFill"}, (Drawable[]) null, (gwe) null, eve.Cj));
        int i = eve.s6;
        arrayList.add(new hwe(this.b, 0, new Class[]{q2b.class}, new String[]{"calculationgTextView"}, (Drawable[]) null, (gwe) null, i));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, p20Var, eve.b5));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Qj));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Rj));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Sj));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Tj));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Uj));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Vj));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Wj));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Xj));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return !this.k0 ? super.isLightStatusBar() : pm.B(eve.v0(null, eve.U6, false)) > 0.721f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        ria riaVar;
        return this.Q == null || motionEvent == null || (riaVar = this.f0) == null || !riaVar.c() || this.f0.o(motionEvent.getX(), motionEvent.getY()) || this.Q.getViewPager().b == 0;
    }

    public final void l0(u71 u71Var, o65[] o65VarArr, f81 f81Var) {
        v71 v71Var;
        HashSet hashSet;
        long j;
        long j2;
        o65 o65Var;
        bf bfVar = new bf(3, null, getParentActivity());
        bfVar.m0 = false;
        bfVar.r(500L);
        HashSet hashSet2 = new HashSet();
        long j3 = this.K;
        int i = 0;
        while (i < 8) {
            if ((o65VarArr == null || ((o65Var = o65VarArr[i]) != null && o65Var.b)) && (v71Var = (v71) u71Var.d.get(i)) != null) {
                hashSet2.addAll(v71Var.b);
                hashSet = hashSet2;
                long j4 = u71Var.c;
                long j5 = v71Var.a;
                u71Var.c = j4 - j5;
                this.K -= j5;
                this.M += j5;
                u71Var.d.delete(i);
                if (i == 0) {
                    this.y -= v71Var.a;
                } else if (i == 1) {
                    this.H -= v71Var.a;
                } else if (i == 2) {
                    this.r -= v71Var.a;
                } else if (i == 3) {
                    this.x -= v71Var.a;
                } else if (i == 4) {
                    this.s -= v71Var.a;
                } else if (i == 5) {
                    this.J -= v71Var.a;
                } else {
                    char c = 7;
                    if (i == 7) {
                        int i2 = 0;
                        while (i2 < v71Var.b.size()) {
                            e81 e81Var = (e81) v71Var.b.get(i2);
                            String absolutePath = ((e81) v71Var.b.get(i2)).a.getAbsolutePath();
                            char c2 = B0(6, absolutePath) ? c : (B0(0, absolutePath) || B0(100, absolutePath)) ? (char) 0 : (B0(2, absolutePath) || B0(101, absolutePath)) ? (char) 1 : (char) 6;
                            int i3 = i2;
                            if (c2 == c) {
                                j2 = j3;
                                this.w -= e81Var.c;
                            } else {
                                j2 = j3;
                                if (c2 == 0) {
                                    this.y -= e81Var.c;
                                } else if (c2 == 1) {
                                    this.H -= e81Var.c;
                                } else {
                                    this.f -= e81Var.c;
                                }
                            }
                            i2 = i3 + 1;
                            j3 = j2;
                            c = 7;
                        }
                    } else {
                        j = j3;
                        this.f -= v71Var.a;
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
        if (u71Var.d.size() == 0) {
            this.h0.b.remove(u71Var);
        }
        I0(true);
        if (f81Var != null) {
            Iterator it = f81Var.j.iterator();
            while (it.hasNext()) {
                e81 e81Var2 = (e81) it.next();
                HashSet hashSet4 = hashSet3;
                if (!hashSet4.contains(e81Var2)) {
                    long j7 = this.K;
                    long j8 = e81Var2.c;
                    this.K = j7 - j8;
                    this.M += j8;
                    hashSet4.add(e81Var2);
                    u71Var.b(e81Var2);
                    byte b = e81Var2.d;
                    if (b == 0) {
                        this.y -= e81Var2.c;
                    } else if (b == 1) {
                        this.H -= e81Var2.c;
                    } else if (b == 2) {
                        this.r -= e81Var2.c;
                    } else if (b == 3) {
                        this.x -= e81Var2.c;
                    } else if (b == 4) {
                        this.s -= e81Var2.c;
                    }
                }
                hashSet3 = hashSet4;
            }
        }
        HashSet hashSet5 = hashSet3;
        Iterator it2 = hashSet5.iterator();
        while (it2.hasNext()) {
            e81 e81Var3 = (e81) it2.next();
            f81 f81Var2 = this.h0;
            if (f81Var2.j.remove(e81Var3)) {
                f81Var2.k -= e81Var3.c;
            }
            ArrayList e = f81Var2.e(e81Var3.d);
            if (e != null) {
                e.remove(e81Var3);
            }
        }
        w31 Q = d41.b0(this).Q(R.raw.ic_delete, 36, md6.a0(null, null, 2131752588, pm.j0(j6 - this.K, false, false)));
        Q.s = false;
        Q.j();
        ArrayList arrayList = new ArrayList(hashSet5);
        fd4 fd4Var = getFileLoader().d;
        fd4Var.getClass();
        fd4Var.i(new yw3(fd4Var, arrayList, (byte) 26));
        getFileLoader().c();
        getFileLoader().getClass();
        sc4.N.b(new vv0(this, arrayList, bfVar, (byte) 9));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m0(p pVar, q71 q71Var) {
        boolean[] zArr;
        int i;
        int i2;
        int i3;
        j71 j71Var;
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
        j71 j71Var2 = new j71(pVar, iArr, i10, b);
        o87 o87Var = new o87((Object) pVar, (Object) iArr, i10, currentTimeMillis, (byte) 4);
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
                    j71Var = j71Var2;
                    i = 7;
                    i4 = 0;
                } else if (i11 == 1) {
                    j = j2 + this.H;
                    i4 = i7;
                    i3 = i9;
                    j71Var = j71Var2;
                    i = 7;
                } else {
                    if (i11 == i7) {
                        j = j2 + this.r;
                        i4 = i8;
                        i3 = i9;
                        j71Var = j71Var2;
                        i = 7;
                        i2 = 9;
                        i9 = 1;
                    } else {
                        if (i11 == i8) {
                            j = j2 + this.x;
                            i4 = i8;
                            i3 = i9;
                            j71Var = j71Var2;
                            i = 7;
                            i9 = i7;
                        } else if (i11 == i9) {
                            j = j2 + this.s;
                            i3 = i9;
                            j71Var = j71Var2;
                            i = 7;
                            i2 = 9;
                            i9 = 0;
                            i4 = 1;
                        } else if (i11 == 5) {
                            j = j2 + this.w;
                            i3 = i9;
                            j71Var = j71Var2;
                            i = 7;
                            i4 = 6;
                        } else if (i11 == 6) {
                            j = j2 + this.J;
                            i3 = i9;
                            j71Var = j71Var2;
                            i = 7;
                            i4 = 100;
                        } else {
                            i = 7;
                            if (i11 == 7) {
                                j = j2 + this.f;
                                i4 = i9;
                                i3 = i4;
                                j71Var = j71Var2;
                                i2 = 9;
                                i9 = 5;
                            } else if (i11 == 8) {
                                j = j2 + this.n;
                                i4 = i9;
                                i3 = i4;
                                j71Var = j71Var2;
                            } else {
                                i2 = 9;
                                i3 = i9;
                                j71Var = j71Var2;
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
                        j71Var2 = j71Var;
                    } else {
                        if (i11 == i) {
                            try {
                                file = new File(org.telegram.messenger.a.h(), "rasterized/wallpaper");
                                file.mkdirs();
                            } catch (Exception e) {
                                try {
                                    xc4.g(e, true);
                                    file = null;
                                } catch (Exception e2) {
                                    xc4.g(e2, true);
                                }
                            }
                            k0(file.getAbsolutePath(), 0, null, null);
                        }
                        File R0 = i11 == i2 ? pm.R0() : i4 == 100 ? new File(sc4.k(i3), "acache") : sc4.k(i4);
                        if (R0 != null) {
                            j71Var2 = j71Var;
                            k0(R0.getAbsolutePath(), i9, null, j71Var2);
                        } else {
                            j71Var2 = j71Var;
                        }
                        iArr[0] = iArr[0] + 1;
                        o87Var.run();
                        if (i4 == 100) {
                            File k = sc4.k(i3);
                            if (k != null) {
                                k0(k.getAbsolutePath(), 3, null, j71Var2);
                            }
                            iArr[0] = iArr[0] + 1;
                            o87Var.run();
                        }
                        if (i4 == 0) {
                            i5 = 100;
                        } else if (i4 == 2) {
                            i5 = 101;
                        } else {
                            c = 0;
                            i6 = 101;
                            if (i4 == 3) {
                                File k2 = sc4.k(5);
                                if (k2 != null) {
                                    k0(k2.getAbsolutePath(), i9, null, j71Var2);
                                }
                                iArr[c] = iArr[c] + 1;
                                o87Var.run();
                            }
                            if (i11 != i2) {
                                this.I = v0(pm.R0(), 1);
                            } else {
                                if (i4 == i3) {
                                    this.f = v0(sc4.k(i3), 5);
                                    this.n = v0(sc4.k(i3), i3);
                                } else {
                                    if (i4 == 1) {
                                        this.s = v0(sc4.k(1), i9);
                                    } else if (i4 == 6) {
                                        this.w = v0(sc4.k(6), i9);
                                    } else if (i4 == 3) {
                                        if (i9 == 1) {
                                            long v0 = v0(sc4.k(3), i9);
                                            this.r = v0;
                                            this.r = v0(sc4.k(5), i9) + v0;
                                        } else {
                                            long v02 = v0(sc4.k(3), i9);
                                            this.x = v02;
                                            this.x = v0(sc4.k(5), i9) + v02;
                                        }
                                    } else if (i4 == 0) {
                                        long v03 = v0(sc4.k(0), i9);
                                        this.y = v03;
                                        this.y = v0(sc4.k(100), i9) + v03;
                                    } else if (i4 == 2) {
                                        long v04 = v0(sc4.k(2), i9);
                                        this.H = v04;
                                        this.H = v0(sc4.k(i6), i9) + v04;
                                    } else if (i4 == 100) {
                                        i3 = 4;
                                        this.J = v0(new File(sc4.k(4), "acache"), i9);
                                        long v05 = v0(sc4.k(4), 3);
                                        this.h = v05;
                                        this.J += v05;
                                        z2 = true;
                                    }
                                    i3 = 4;
                                }
                                z2 = true;
                                j2 = j;
                                i3 = 4;
                            }
                        }
                        File k3 = sc4.k(i5);
                        i6 = 101;
                        if (k3 != null) {
                            k0(k3.getAbsolutePath(), i9, null, j71Var2);
                        }
                        c = 0;
                        iArr[0] = iArr[0] + 1;
                        o87Var.run();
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
            fd4 fd4Var = sc4.I(this.currentAccount).d;
            fd4Var.f.clear();
            fd4.j.clear();
            fd4Var.i(new mw3((Object) fd4Var, (byte) 22));
        }
        sc4.I(this.currentAccount).j();
        pm.h3(new k71((byte) 0, j2, (fq7) this, (Object) q71Var, z2));
    }

    public final void n0(boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = md6.M0(2131748407, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) md6.M0(2131748409, null));
        spannableStringBuilder.append((CharSequence) "\n\n");
        tm6.w("LocalDatabaseClearText2", null, 2131748408, new Object[]{pm.j0(this.e, false, false)}, spannableStringBuilder);
        bfVar.X = spannableStringBuilder;
        alertDialog$Builder.g(md6.M0(2131752532, null), null);
        alertDialog$Builder.j(md6.M0(2131752592, null), new s51(this, z, (byte) 1));
        showDialog(bfVar);
        TextView textView = (TextView) bfVar.d(-1);
        if (textView != null) {
            fwe.X(textView, eve.k7, null);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        f81 f81Var = this.h0;
        if (f81Var == null || f81Var.j.isEmpty()) {
            return super.onBackPressed(z);
        }
        if (z) {
            this.h0.d();
            m71 m71Var = this.Q;
            if (m71Var != null) {
                m71Var.f(false);
                this.Q.e();
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        l0 = false;
        getNotificationCenter().b(this, jq7.U4);
        this.e = hg7.c0(this.currentAccount).U();
        Utilities.e.b(new f71(this, (byte) 2));
        this.e0 = System.currentTimeMillis();
        I0(false);
        G0();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, jq7.U4);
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
        C0(i2, i4);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        xc0 xc0Var;
        if (i == 4) {
            for (int i2 : iArr) {
                if (i2 != 0) {
                    return;
                }
            }
            if (Build.VERSION.SDK_INT < 30 || (xc0Var = FilesMigrationService.e) == null) {
                return;
            }
            xc0Var.z0();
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
                c8Var.setIconColor(eve.v0(null, eve.j7, false));
            }
            vf3 vf3Var = this.d0;
            if (vf3Var != null) {
                vf3Var.p0(eve.v0(null, eve.b5, false));
            }
            try {
                c8 c8Var2 = this.g0;
                if (c8Var2 != null) {
                    c8Var2.setTextColor(eve.v0(null, eve.k7, false));
                }
            } catch (Exception e) {
                xc4.g(e, true);
            }
        } catch (Exception e2) {
            xc4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        if (f > 0.5f && !this.k0) {
            this.k0 = true;
            jq7.e().k(jq7.A4, new Object[0]);
        }
        super.onTransitionAnimationProgress(z, f);
    }

    public final void p0() {
        if (this.h0.j.size() == 0 || getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = md6.M0(2131752021, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = md6.M0(2131752018, null);
        alertDialog$Builder.j(md6.M0(2131752024, null), new g71(this, (byte) 0));
        alertDialog$Builder.g(md6.M0(2131752532, null), null);
        showDialog(bfVar);
        TextView textView = (TextView) bfVar.d(-1);
        if (textView != null) {
            fwe.X(textView, eve.k7, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s0(File file, int i, LongSparseArray longSparseArray, f81 f81Var) {
        File[] listFiles;
        if (file == null || (listFiles = file.listFiles()) == null) {
            return;
        }
        for (File file2 : listFiles) {
            if (l0) {
                return;
            }
            if (file2.isDirectory()) {
                s0(file2, i, longSparseArray, f81Var);
            } else if (!file2.getName().equals(".nomedia")) {
                ed4 f = getFileLoader().d.f(file2, null);
                String lowerCase = file2.getName().toLowerCase();
                int i2 = (lowerCase.endsWith(".mp3") || lowerCase.endsWith(".m4a")) ? 3 : i;
                e81 e81Var = new e81(file2);
                long length = file2.length();
                e81Var.c = length;
                byte b = i2;
                if (f != null) {
                    e81Var.b = f.a;
                    e81Var.g = f.b;
                    int i3 = f.c;
                    e81Var.h = i3;
                    b = i2;
                    if (i3 == 23) {
                        b = i2;
                        if (length > 0) {
                            b = 7;
                        }
                    }
                }
                e81Var.d = b;
                long j = e81Var.b;
                if (j != 0) {
                    u71 u71Var = (u71) longSparseArray.get(j, null);
                    u71 u71Var2 = u71Var;
                    if (u71Var == null) {
                        u71 u71Var3 = new u71(e81Var.b);
                        longSparseArray.put(e81Var.b, u71Var3);
                        u71Var2 = u71Var3;
                    }
                    u71Var2.a(e81Var, b);
                }
                if (b != 6) {
                    f81Var.e(b).add(e81Var);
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
            w71 w71Var = (w71) arrayList.get(i2);
            if (w71Var.a == 11 && !w71Var.i && (i = w71Var.f) >= 0) {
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

    public final void x0(bf bfVar) {
        sc4.I(this.currentAccount).j();
        try {
            bfVar.dismiss();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public final void y0(boolean z, long j, q71 q71Var) {
        if (z) {
            uo5.z().f();
        }
        byte b = 1;
        try {
            bf bfVar = this.c;
            if (bfVar != null) {
                bfVar.dismiss();
                this.c = null;
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
        getMediaDataController().D0.b();
        pm.i3(new uu((Object) this, j, (byte) 5), 150L);
        ut6.e0(this.currentAccount).x(true);
        fd4 fd4Var = getFileLoader().d;
        fd4Var.d();
        fd4Var.a.b(new f71(this, b));
        q71Var.run();
    }

    public final void z0(boolean z) {
        if (getParentActivity() == null) {
            return;
        }
        bf bfVar = new bf(3, null, getParentActivity());
        this.c = bfVar;
        bfVar.m0 = false;
        bfVar.r(500L);
        rd7 w1 = rd7.w1(this.currentAccount);
        w1.L1.b();
        w1.H1.b();
        w1.I1.b();
        w1.J1.b();
        w1.K1.b();
        if (z) {
            hg7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new de7(messagesStorage, (byte) 19));
        } else {
            hg7 messagesStorage2 = getMessagesStorage();
            messagesStorage2.a.b(new de7(messagesStorage2, (byte) 23));
        }
    }
}
