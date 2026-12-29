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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class t81 extends e implements ax7 {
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
    public e81 Q;
    public FrameLayout R;
    public View S;
    public int T;
    public int U;
    public int V;
    public fo0 W;
    public fo0 X;
    public int[] Y;
    public float[] Z;
    public r81 a;
    public q81 a0;
    public ov b;
    public g81 b0;
    public ze c;
    public k81 c0;
    public final boolean[] d;
    public oi3 d0;
    public long e;
    public long e0;
    public long f;
    public fua f0;
    public a8 g0;
    public long h;
    public x81 h0;
    public final ArrayList i0;
    public final ArrayList j0;
    public boolean k0;
    public long n;
    public long r;
    public long s;
    public long w;
    public long x;
    public long y;

    public t81() {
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
        if (str == null || pg4.k(i) == null) {
            return false;
        }
        return str.contains(pg4.k(i).getAbsolutePath());
    }

    public static void l0(ubf ubfVar) {
        Long l = n0;
        if (l != null) {
            ubfVar.a(l);
            if (System.currentTimeMillis() - m0 < 5000) {
                return;
            }
        }
        Utilities.f.b(new gp0(ubfVar, (byte) 3));
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m0(String str, int i, int[] iArr, b81 b81Var) {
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
                    if (b81Var != null) {
                        b81Var.a(Float.valueOf(i2 / r0));
                    }
                } else if (!"drafts".equals(file2.getName())) {
                    m0(sh4.r(str, "/", name), i, iArr, b81Var);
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

    public static void u0(ga2 ga2Var) {
        Long l;
        Long l2 = o0;
        if (l2 == null || (l = p0) == null) {
            Utilities.f.b(new nt0(ga2Var, (byte) 16));
        } else {
            ga2Var.a(l2, l);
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
        ov ovVar = this.b;
        if (ovVar != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight() / 2;
            int z = h50.z(48.0f, i, -nm.M(8.0f));
            int z2 = h50.z(48.0f, i2, -nm.M(8.0f));
            nm.A3(ovVar, 0, z, 0, z2);
            ovVar.setPadding(0, (currentActionBarHeight + i) - z, 0, i2 - z2);
            View view = this.S;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.height = nm.M(44.0f) + a.getCurrentActionBarHeight() + i;
                this.S.setLayoutParams(layoutParams);
                H0();
            }
            if (this.f0 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
                this.f0.A(-marginLayoutParams.topMargin, -marginLayoutParams.bottomMargin);
                fua fuaVar = this.f0;
                fuaVar.C();
                fuaVar.requestLayout();
                fuaVar.invalidate();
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
                o81 o81Var = (o81) arrayList.get(i4);
                if (o81Var.a != 11 || o81Var.i || (i3 = o81Var.f) < 0 || !zArr[i3]) {
                }
            }
            oy0.H.a();
            if (view != null) {
                nm.F3(-3.0f, view, null);
                return;
            }
            return;
        }
        if (this.P) {
            int length = zArr.length;
            boolean[] zArr2 = new boolean[length];
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                o81 o81Var2 = (o81) arrayList.get(i5);
                if (o81Var2.a == 11 && !o81Var2.i && (i2 = o81Var2.f) >= 0) {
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
                o81 o81Var3 = (o81) arrayList.get(i7);
                if (o81Var3.a == 11 && o81Var3.i && (i = o81Var3.f) >= 0) {
                    zArr[i] = !w0;
                }
            }
        }
        for (int i8 = 0; i8 < this.b.getChildCount(); i8++) {
            View childAt = this.b.getChildAt(i8);
            if (childAt instanceof oi2) {
                this.b.getClass();
                int U = RecyclerView.U(childAt);
                if (U >= 0) {
                    o81 o81Var4 = (o81) arrayList.get(U);
                    if (o81Var4.a == 11) {
                        int i9 = o81Var4.f;
                        if (i9 < 0) {
                            ((oi2) childAt).c(!w0, true);
                        } else {
                            ((oi2) childAt).c(zArr[i9], true);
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
        e81 e81Var = this.Q;
        boolean z = false;
        if (size <= 0) {
            e81Var.f(false);
            return;
        }
        if (e81Var != null) {
            boolean isEmpty = this.h0.l.isEmpty();
            x81 x81Var = this.h0;
            if (isEmpty) {
                G = fj6.G(x81Var.j.size(), "Files", Integer.valueOf(this.h0.j.size()));
            } else {
                ArrayList arrayList = x81Var.b;
                int size2 = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size2) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    m81 m81Var = (m81) obj;
                    if (this.h0.l.contains(Long.valueOf(m81Var.a))) {
                        i += m81Var.b;
                    }
                }
                int size3 = this.h0.j.size() - i;
                x81 x81Var2 = this.h0;
                G = size3 > 0 ? zt6.o(fj6.G(x81Var2.l.size(), "Chats", Integer.valueOf(this.h0.l.size())), ", ", fj6.G(size3, "Files", Integer.valueOf(size3))) : fj6.G(x81Var2.l.size(), "Chats", Integer.valueOf(this.h0.l.size()));
            }
            String j0 = nm.j0(this.h0.k, false, false);
            gva gvaVar = this.simpleActionBar;
            boolean z2 = fj6.a0;
            gvaVar.B();
            gvaVar.f.c(j0, !z2 && gvaVar.O() && gvaVar.R, true);
            gva gvaVar2 = this.simpleActionBar;
            boolean z3 = fj6.a0;
            gvaVar2.B();
            if (gvaVar2.h == null) {
                if (!TextUtils.isEmpty(G)) {
                    vo voVar = new vo(gvaVar2.getContext(), true, true, true);
                    gvaVar2.h = voVar;
                    voVar.setTextSize(nm.M(14.0f));
                    gvaVar2.h.setTextColor(gvaVar2.t0);
                    gvaVar2.h.setGravity(19);
                    gvaVar2.h.setEllipsizeByGradient(true);
                    gvaVar2.h.b(0.35f, 320L, i63.h);
                    gvaVar2.addView(gvaVar2.h, gvaVar2.indexOfChild(gvaVar2.b), euh.e(-1, 18, 51));
                    gvaVar2.t();
                }
                this.Q.f(true);
            }
            vo voVar2 = gvaVar2.h;
            boolean z4 = (voVar2 == null || voVar2.getTag() == null) ? false : true;
            gvaVar2.h.c(G, !z3 && gvaVar2.O() && gvaVar2.R, true);
            gvaVar2.h.setTag(TextUtils.isEmpty(G) ? null : 1);
            vo voVar3 = gvaVar2.h;
            if (voVar3 != null && voVar3.getTag() != null) {
                z = true;
            }
            if (z4 != z) {
                gvaVar2.requestLayout();
            }
            this.Q.f(true);
        }
    }

    public final void G0() {
        q81 q81Var = this.a0;
        boolean z = false;
        if (q81Var != null) {
            if (this.O) {
                q81Var.e(-1L, true, new s71[0]);
            } else if (this.K > 0) {
                s71[] s71VarArr = new s71[11];
                int i = 0;
                while (true) {
                    ArrayList arrayList = this.j0;
                    if (i >= arrayList.size()) {
                        break;
                    }
                    o81 o81Var = (o81) arrayList.get(i);
                    if (o81Var.a == 11) {
                        int i2 = o81Var.f;
                        boolean[] zArr = this.d;
                        if (i2 >= 0) {
                            long j = o81Var.g;
                            boolean z2 = zArr[i2];
                            s71 s71Var = new s71();
                            s71Var.c = j;
                            s71Var.b = z2;
                            s71VarArr[i2] = s71Var;
                        } else if (this.P) {
                            long j2 = o81Var.g;
                            boolean z3 = zArr[10];
                            s71 s71Var2 = new s71();
                            s71Var2.c = j2;
                            s71Var2.b = z3;
                            s71VarArr[10] = s71Var2;
                        }
                    }
                    i++;
                }
                if (System.currentTimeMillis() - this.e0 < 80) {
                    this.a0.n.f(true, 0.0f);
                }
                this.a0.e(this.K, true, s71VarArr);
            } else {
                q81Var.e(0L, true, new s71[0]);
            }
        }
        k81 k81Var = this.c0;
        if (k81Var == null || this.O) {
            return;
        }
        t81 t81Var = k81Var.d;
        boolean[] zArr2 = t81Var.d;
        long j3 = (zArr2[0] ? t81Var.y : 0L) + (zArr2[1] ? t81Var.H : 0L) + (zArr2[2] ? t81Var.r : 0L) + (zArr2[3] ? t81Var.x : 0L) + (zArr2[4] ? t81Var.s : 0L) + (zArr2[5] ? t81Var.w : 0L) + (zArr2[6] ? t81Var.J : 0L) + (zArr2[7] ? t81Var.f : 0L) + (zArr2[8] ? t81Var.n : 0L) + (zArr2[9] ? t81Var.I : 0L);
        ArrayList arrayList2 = t81Var.j0;
        int i3 = 0;
        while (true) {
            if (i3 >= arrayList2.size()) {
                z = true;
                break;
            }
            o81 o81Var2 = (o81) arrayList2.get(i3);
            if (o81Var2.a == 11) {
                int i4 = o81Var2.f;
                if (i4 < 0) {
                    i4 = zArr2.length - 1;
                }
                if (!zArr2[i4]) {
                    break;
                }
            }
            i3++;
        }
        k81Var.a(j3, z);
    }

    public final void H0() {
        View view = this.S;
        if (view == null) {
            return;
        }
        fo0 fo0Var = this.W;
        float f = fo0Var == null ? 0.0f : fo0Var.e;
        fo0 fo0Var2 = this.X;
        view.setTranslationY(((-(1.0f - f)) * a.getCurrentActionBarHeight()) - ((1.0f - (fo0Var2 != null ? fo0Var2.e : 0.0f)) * nm.M(44.0f)));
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
        r81 r81Var;
        e81 e81Var;
        fua fuaVar;
        x81 x81Var;
        fua fuaVar2 = this.f0;
        boolean z3 = fuaVar2 != null && fuaVar2.i0;
        boolean z4 = (!z || System.currentTimeMillis() - this.e0 >= 80) ? z : false;
        ArrayList arrayList = this.i0;
        arrayList.clear();
        ArrayList arrayList2 = this.j0;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        arrayList2.add(new o81(9, (String) null));
        arrayList2.add(new o81(10, (String) null));
        arrayList2.size();
        if (this.O) {
            arrayList2.add(new o81(12, (String) null));
            arrayList2.add(new o81(12, (String) null));
            arrayList2.add(new o81(12, (String) null));
            arrayList2.add(new o81(12, (String) null));
            arrayList2.add(new o81(12, (String) null));
        } else {
            ArrayList arrayList3 = new ArrayList();
            if (this.y > 0) {
                arrayList3.add(o81.b(0, this.y, fj6.M0(2131748399, null), yle.Uj));
            }
            if (this.H > 0) {
                arrayList3.add(o81.b(1, this.H, fj6.M0(2131748365, null), yle.Qj));
            }
            if (this.r > 0) {
                arrayList3.add(o81.b(2, this.r, fj6.M0(2131748404, null), yle.Rj));
            }
            if (this.x > 0) {
                arrayList3.add(o81.b(3, this.x, fj6.M0(2131748401, null), yle.Yj));
            }
            if (this.s > 0) {
                arrayList3.add(o81.b(4, this.s, fj6.M0(2131748411, null), yle.Vj));
            }
            if (this.w > 0) {
                arrayList3.add(o81.b(5, this.w, fj6.M0(2131748396, null), yle.Sj));
            }
            if (this.J > 0) {
                arrayList3.add(o81.b(6, this.J, fj6.M0(2131748397, null), yle.Wj));
            }
            if (this.f > 0) {
                arrayList3.add(o81.b(7, this.f, fj6.M0(2131748398, null), yle.Zj));
            }
            if (this.n > 0) {
                arrayList3.add(o81.b(8, this.n, fj6.M0(2131748402, null), yle.Yj));
            }
            if (this.I > 0) {
                arrayList3.add(o81.b(9, this.I, fj6.M0(2131748403, null), yle.Tj));
            }
            if (arrayList3.isEmpty()) {
                z2 = false;
                if (z2) {
                    arrayList2.size();
                    arrayList2.add(new o81(13, (String) null));
                    String M0 = fj6.M0(2131744234, null);
                    o81 o81Var = new o81(1);
                    o81Var.e = M0;
                    arrayList2.add(o81Var);
                }
                arrayList2.add(new o81(3, fj6.M0(2131753821, null)));
                arrayList2.add(new o81(0, 0));
                arrayList2.add(new o81(1, 0));
                arrayList2.add(new o81(2, 0));
                arrayList2.add(new o81(3, 0));
                String M02 = fj6.M0(2131748700, null);
                o81 o81Var2 = new o81(1);
                o81Var2.e = M02;
                arrayList2.add(o81Var2);
                if (this.L > 0) {
                    arrayList2.add(new o81(3, fj6.M0(2131748276, null)));
                    arrayList2.add(new o81(14));
                    String M03 = fj6.M0(2131748275, null);
                    o81 o81Var3 = new o81(1);
                    o81Var3.e = M03;
                    arrayList2.add(o81Var3);
                }
                this.V = -1;
                if (z2 && (x81Var = this.h0) != null && !x81Var.h()) {
                    this.V = arrayList2.size();
                    arrayList2.add(new o81(8, (String) null));
                }
                r81Var = this.a;
                if (r81Var != null) {
                    if (z4) {
                        r81Var.E(arrayList, arrayList2);
                    } else {
                        r81Var.f();
                    }
                }
                e81Var = this.Q;
                if (e81Var != null) {
                    e81Var.d();
                }
                fuaVar = this.f0;
                if (fuaVar == null) {
                    if (z3 && this.V != -1) {
                        fuaVar.a();
                    }
                    fua fuaVar3 = this.f0;
                    fuaVar3.C();
                    fuaVar3.requestLayout();
                    fuaVar3.invalidate();
                    return;
                }
                return;
            }
            Collections.sort(arrayList3, new ua((byte) 13));
            ((o81) arrayList3.get(arrayList3.size() - 1)).j = true;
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
            nm.f3(fArr, iArr);
            if (arrayList3.size() > 5) {
                arrayList2.addAll(arrayList3.subList(0, 4));
                long j = 0;
                int i2 = 0;
                for (int i3 = 4; i3 < arrayList3.size(); i3++) {
                    ((o81) arrayList3.get(i3)).i = true;
                    j += ((o81) arrayList3.get(i3)).g;
                    i2 += this.Y[((o81) arrayList3.get(i3)).f];
                }
                this.Y[10] = i2;
                arrayList2.add(o81.b(-1, j, fj6.M0(2131748400, null), yle.Tj));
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
        arrayList2.add(new o81(3, fj6.M0(2131753821, null)));
        arrayList2.add(new o81(0, 0));
        arrayList2.add(new o81(1, 0));
        arrayList2.add(new o81(2, 0));
        arrayList2.add(new o81(3, 0));
        String M022 = fj6.M0(2131748700, null);
        o81 o81Var22 = new o81(1);
        o81Var22.e = M022;
        arrayList2.add(o81Var22);
        if (this.L > 0) {
        }
        this.V = -1;
        if (z2) {
            this.V = arrayList2.size();
            arrayList2.add(new o81(8, (String) null));
        }
        r81Var = this.a;
        if (r81Var != null) {
        }
        e81Var = this.Q;
        if (e81Var != null) {
        }
        fuaVar = this.f0;
        if (fuaVar == null) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.C6));
        hashSet.add(Integer.valueOf(yle.H6));
        hashSet.add(Integer.valueOf(yle.G6));
        hashSet.add(Integer.valueOf(yle.Ej));
        hashSet.add(Integer.valueOf(yle.F6));
        hashSet.add(Integer.valueOf(yle.v6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackground(null);
        this.simpleActionBar.setTitlesAlpha(0.0f);
        byte b = 0;
        this.simpleActionBar.setBackButtonDrawable(new ff0(false));
        this.simpleActionBar.setTitle(fj6.M0(2131744236, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 15));
        this.simpleActionBar.B().b(1, 0, fj6.M0(2131752592, null), null, 0, null).getTextView().setTextColor(yle.v0(null, yle.xi, false));
        byte b2 = 2;
        byte b3 = 3;
        a8 e = this.simpleActionBar.E().a(2, R.drawable.ic_ab_other).e(3, R.drawable.msg_delete, fj6.M0(2131751999, null));
        this.g0 = e;
        int i = yle.j7;
        e.setIconColor(yle.v0(null, i, false));
        this.g0.setTextColor(yle.v0(null, yle.k7, false));
        this.g0.i(0.12f, i);
        boolean z = z21.a;
        if (this.g0 != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) fj6.M0(2131751999, null));
            this.g0.setText(spannableStringBuilder);
        }
        this.a = new r81(this, context, b);
        fua fuaVar = new fua(context);
        this.f0 = fuaVar;
        fuaVar.setDebugLoggingEnabled(true);
        this.f0.setCommonInsetsManagedExternally(true);
        this.f0.setGeometry(new kq6(this, (byte) 11));
        fua fuaVar2 = this.f0;
        this.fragmentView = fuaVar2;
        ane.h(yle.U6, null, fuaVar2);
        ov ovVar = new ov(b3, context, this);
        this.b = ovVar;
        ovVar.z1();
        this.b.setClipToPadding(false);
        this.b.setVerticalScrollBarEnabled(false);
        ov ovVar2 = this.b;
        fua fuaVar3 = this.f0;
        fuaVar3.getClass();
        byte b4 = 5;
        ovVar2.setLayoutManager(new jh2((Object) fuaVar3, b4));
        this.f0.v(this.b, new y71(this, b2));
        this.b.setAdapter(this.a);
        d81 d81Var = new d81(this);
        d81Var.n(350L);
        i63 i63Var = i63.h;
        d81Var.o(i63Var);
        d81Var.C = false;
        d81Var.m = false;
        this.b.setItemAnimator(d81Var);
        this.b.setOnItemClickListener(new y71(this, b3));
        this.b.l(new x(this, (byte) 12));
        View view = new View(context);
        this.S = view;
        fuaVar2.addView(view, euh.e(-1, 0, 48));
        this.W = new fo0(0, new y71(this, (byte) 4), i63Var, 380L, false);
        this.X = new fo0(1, new y71(this, b4), i63Var, 380L, false);
        H0();
        getBaseSimpleGlass().j(fuaVar2, this.b, this.simpleActionBar, this.resourceProvider);
        e81 e81Var = new e81(this, context, this, this.glassEngine, this.f0);
        this.Q = e81Var;
        e81Var.H = true;
        FrameLayout frameLayout = e81Var.c;
        nm.F2(frameLayout);
        frameLayout.setTranslationY(0.0f);
        this.R = frameLayout;
        in0 c = getBaseSimpleGlass().c.c(this.R, null, false);
        c.q(awg.m(this.resourceProvider));
        c.r(nm.M(9.66f));
        c.s(nm.M(18.0f));
        frameLayout.setBackground(c);
        fua fuaVar4 = this.f0;
        e81 e81Var2 = this.Q;
        qjf viewPager = e81Var2.getViewPager();
        e81 e81Var3 = this.Q;
        Objects.requireNonNull(e81Var3);
        fuaVar4.y(e81Var2, viewPager, new ag0(e81Var3, (byte) 24));
        this.f0.z(this.R);
        this.R.setLayoutParams(euh.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        this.simpleActionBar.bringToFront();
        this.R.bringToFront();
        this.Q.setDelegate(new oag(this));
        this.Q.setCacheModel(this.h0);
        getBaseSimpleGlass().p = new ci0(this, new ag0(fuaVar2, (byte) 23), b3);
        this.S.setBackground(getBaseSimpleGlass().b(this.S));
        this.simpleActionBar.setBackground(null);
        C0(this.T, this.U);
        return this.fragmentView;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.U4) {
            try {
                ze zeVar = this.c;
                if (zeVar != null) {
                    zeVar.dismiss();
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
            this.c = null;
            if (this.a != null) {
                this.e = cn7.c0(this.currentAccount).U();
                if (this.g0 != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) fj6.M0(2131751999, null));
                    this.g0.setText(spannableStringBuilder);
                }
                I0(true);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        v20 v20Var = new v20(this, (byte) 1);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cne(this.b, 16, new Class[]{nke.class, xwa.class, yeb.class, bm5.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.X5));
        arrayList.add(new cne(this.b, 0, new Class[]{yeb.class}, new String[]{"paintFill"}, (Drawable[]) null, (bne) null, yle.Cj));
        int i = yle.s6;
        arrayList.add(new cne(this.b, 0, new Class[]{yeb.class}, new String[]{"calculationgTextView"}, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var, yle.b5));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Qj));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Rj));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Sj));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Tj));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Uj));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Vj));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Wj));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Xj));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return !this.k0 ? super.isLightStatusBar() : nm.B(yle.v0(null, yle.U6, false)) > 0.721f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        fua fuaVar;
        return this.Q == null || motionEvent == null || (fuaVar = this.f0) == null || !fuaVar.c() || this.f0.o(motionEvent.getX(), motionEvent.getY()) || this.Q.getViewPager().b == 0;
    }

    public final void n0(m81 m81Var, eb5[] eb5VarArr, x81 x81Var) {
        n81 n81Var;
        HashSet hashSet;
        long j;
        long j2;
        eb5 eb5Var;
        ze zeVar = new ze(3, null, getParentActivity());
        zeVar.m0 = false;
        zeVar.r(500L);
        HashSet hashSet2 = new HashSet();
        long j3 = this.K;
        int i = 0;
        while (i < 8) {
            if ((eb5VarArr == null || ((eb5Var = eb5VarArr[i]) != null && eb5Var.b)) && (n81Var = (n81) m81Var.d.get(i)) != null) {
                hashSet2.addAll(n81Var.b);
                hashSet = hashSet2;
                long j4 = m81Var.c;
                long j5 = n81Var.a;
                m81Var.c = j4 - j5;
                this.K -= j5;
                this.M += j5;
                m81Var.d.delete(i);
                if (i == 0) {
                    this.y -= n81Var.a;
                } else if (i == 1) {
                    this.H -= n81Var.a;
                } else if (i == 2) {
                    this.r -= n81Var.a;
                } else if (i == 3) {
                    this.x -= n81Var.a;
                } else if (i == 4) {
                    this.s -= n81Var.a;
                } else if (i == 5) {
                    this.J -= n81Var.a;
                } else {
                    char c = 7;
                    if (i == 7) {
                        int i2 = 0;
                        while (i2 < n81Var.b.size()) {
                            w81 w81Var = (w81) n81Var.b.get(i2);
                            String absolutePath = ((w81) n81Var.b.get(i2)).a.getAbsolutePath();
                            char c2 = B0(6, absolutePath) ? c : (B0(0, absolutePath) || B0(100, absolutePath)) ? (char) 0 : (B0(2, absolutePath) || B0(101, absolutePath)) ? (char) 1 : (char) 6;
                            int i3 = i2;
                            if (c2 == c) {
                                j2 = j3;
                                this.w -= w81Var.c;
                            } else {
                                j2 = j3;
                                if (c2 == 0) {
                                    this.y -= w81Var.c;
                                } else if (c2 == 1) {
                                    this.H -= w81Var.c;
                                } else {
                                    this.f -= w81Var.c;
                                }
                            }
                            i2 = i3 + 1;
                            j3 = j2;
                            c = 7;
                        }
                    } else {
                        j = j3;
                        this.f -= n81Var.a;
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
        if (m81Var.d.size() == 0) {
            this.h0.b.remove(m81Var);
        }
        I0(true);
        if (x81Var != null) {
            Iterator it = x81Var.j.iterator();
            while (it.hasNext()) {
                w81 w81Var2 = (w81) it.next();
                HashSet hashSet4 = hashSet3;
                if (!hashSet4.contains(w81Var2)) {
                    long j7 = this.K;
                    long j8 = w81Var2.c;
                    this.K = j7 - j8;
                    this.M += j8;
                    hashSet4.add(w81Var2);
                    m81Var.b(w81Var2);
                    byte b = w81Var2.d;
                    if (b == 0) {
                        this.y -= w81Var2.c;
                    } else if (b == 1) {
                        this.H -= w81Var2.c;
                    } else if (b == 2) {
                        this.r -= w81Var2.c;
                    } else if (b == 3) {
                        this.x -= w81Var2.c;
                    } else if (b == 4) {
                        this.s -= w81Var2.c;
                    }
                }
                hashSet3 = hashSet4;
            }
        }
        HashSet hashSet5 = hashSet3;
        Iterator it2 = hashSet5.iterator();
        while (it2.hasNext()) {
            w81 w81Var3 = (w81) it2.next();
            x81 x81Var2 = this.h0;
            if (x81Var2.j.remove(w81Var3)) {
                x81Var2.k -= w81Var3.c;
            }
            ArrayList e = x81Var2.e(w81Var3.d);
            if (e != null) {
                e.remove(w81Var3);
            }
        }
        o41 Q = v41.b0(this).Q(R.raw.ic_delete, 36, fj6.a0(null, null, 2131752588, nm.j0(j6 - this.K, false, false)));
        Q.s = false;
        Q.j();
        ArrayList arrayList = new ArrayList(hashSet5);
        ch4 ch4Var = getFileLoader().d;
        ch4Var.getClass();
        ch4Var.i(new c04(ch4Var, arrayList, (byte) 26));
        getFileLoader().c();
        getFileLoader().getClass();
        pg4.N.b(new kw0(this, arrayList, zeVar, (byte) 9));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o0(p pVar, i81 i81Var) {
        boolean[] zArr;
        int i;
        int i2;
        int i3;
        b81 b81Var;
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
        b81 b81Var2 = new b81(pVar, iArr, i10, b);
        ef7 ef7Var = new ef7((Object) pVar, (Object) iArr, i10, currentTimeMillis, (byte) 4);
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
                    b81Var = b81Var2;
                    i = 7;
                    i4 = 0;
                } else if (i11 == 1) {
                    j = j2 + this.H;
                    i4 = i7;
                    i3 = i9;
                    b81Var = b81Var2;
                    i = 7;
                } else {
                    if (i11 == i7) {
                        j = j2 + this.r;
                        i4 = i8;
                        i3 = i9;
                        b81Var = b81Var2;
                        i = 7;
                        i2 = 9;
                        i9 = 1;
                    } else {
                        if (i11 == i8) {
                            j = j2 + this.x;
                            i4 = i8;
                            i3 = i9;
                            b81Var = b81Var2;
                            i = 7;
                            i9 = i7;
                        } else if (i11 == i9) {
                            j = j2 + this.s;
                            i3 = i9;
                            b81Var = b81Var2;
                            i = 7;
                            i2 = 9;
                            i9 = 0;
                            i4 = 1;
                        } else if (i11 == 5) {
                            j = j2 + this.w;
                            i3 = i9;
                            b81Var = b81Var2;
                            i = 7;
                            i4 = 6;
                        } else if (i11 == 6) {
                            j = j2 + this.J;
                            i3 = i9;
                            b81Var = b81Var2;
                            i = 7;
                            i4 = 100;
                        } else {
                            i = 7;
                            if (i11 == 7) {
                                j = j2 + this.f;
                                i4 = i9;
                                i3 = i4;
                                b81Var = b81Var2;
                                i2 = 9;
                                i9 = 5;
                            } else if (i11 == 8) {
                                j = j2 + this.n;
                                i4 = i9;
                                i3 = i4;
                                b81Var = b81Var2;
                            } else {
                                i2 = 9;
                                i3 = i9;
                                b81Var = b81Var2;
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
                        b81Var2 = b81Var;
                    } else {
                        if (i11 == i) {
                            try {
                                file = new File(org.telegram.messenger.a.h(), "rasterized/wallpaper");
                                file.mkdirs();
                            } catch (Exception e) {
                                try {
                                    ug4.g(e, true);
                                    file = null;
                                } catch (Exception e2) {
                                    ug4.g(e2, true);
                                }
                            }
                            m0(file.getAbsolutePath(), 0, null, null);
                        }
                        File R0 = i11 == i2 ? nm.R0() : i4 == 100 ? new File(pg4.k(i3), "acache") : pg4.k(i4);
                        if (R0 != null) {
                            b81Var2 = b81Var;
                            m0(R0.getAbsolutePath(), i9, null, b81Var2);
                        } else {
                            b81Var2 = b81Var;
                        }
                        iArr[0] = iArr[0] + 1;
                        ef7Var.run();
                        if (i4 == 100) {
                            File k = pg4.k(i3);
                            if (k != null) {
                                m0(k.getAbsolutePath(), 3, null, b81Var2);
                            }
                            iArr[0] = iArr[0] + 1;
                            ef7Var.run();
                        }
                        if (i4 == 0) {
                            i5 = 100;
                        } else if (i4 == 2) {
                            i5 = 101;
                        } else {
                            c = 0;
                            i6 = 101;
                            if (i4 == 3) {
                                File k2 = pg4.k(5);
                                if (k2 != null) {
                                    m0(k2.getAbsolutePath(), i9, null, b81Var2);
                                }
                                iArr[c] = iArr[c] + 1;
                                ef7Var.run();
                            }
                            if (i11 != i2) {
                                this.I = v0(nm.R0(), 1);
                            } else {
                                if (i4 == i3) {
                                    this.f = v0(pg4.k(i3), 5);
                                    this.n = v0(pg4.k(i3), i3);
                                } else {
                                    if (i4 == 1) {
                                        this.s = v0(pg4.k(1), i9);
                                    } else if (i4 == 6) {
                                        this.w = v0(pg4.k(6), i9);
                                    } else if (i4 == 3) {
                                        if (i9 == 1) {
                                            long v0 = v0(pg4.k(3), i9);
                                            this.r = v0;
                                            this.r = v0(pg4.k(5), i9) + v0;
                                        } else {
                                            long v02 = v0(pg4.k(3), i9);
                                            this.x = v02;
                                            this.x = v0(pg4.k(5), i9) + v02;
                                        }
                                    } else if (i4 == 0) {
                                        long v03 = v0(pg4.k(0), i9);
                                        this.y = v03;
                                        this.y = v0(pg4.k(100), i9) + v03;
                                    } else if (i4 == 2) {
                                        long v04 = v0(pg4.k(2), i9);
                                        this.H = v04;
                                        this.H = v0(pg4.k(i6), i9) + v04;
                                    } else if (i4 == 100) {
                                        i3 = 4;
                                        this.J = v0(new File(pg4.k(4), "acache"), i9);
                                        long v05 = v0(pg4.k(4), 3);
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
                        File k3 = pg4.k(i5);
                        i6 = 101;
                        if (k3 != null) {
                            m0(k3.getAbsolutePath(), i9, null, b81Var2);
                        }
                        c = 0;
                        iArr[0] = iArr[0] + 1;
                        ef7Var.run();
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
            ch4 ch4Var = pg4.I(this.currentAccount).d;
            ch4Var.f.clear();
            ch4.j.clear();
            ch4Var.i(new xy3((Object) ch4Var, (byte) 25));
        }
        pg4.I(this.currentAccount).j();
        nm.h3(new c81((byte) 0, j2, (ax7) this, (Object) i81Var, z2));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        x81 x81Var = this.h0;
        if (x81Var == null || x81Var.j.isEmpty()) {
            return super.onBackPressed(z);
        }
        if (z) {
            this.h0.d();
            e81 e81Var = this.Q;
            if (e81Var != null) {
                e81Var.f(false);
                this.Q.e();
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        l0 = false;
        getNotificationCenter().b(this, ex7.U4);
        this.e = cn7.c0(this.currentAccount).U();
        Utilities.e.b(new x71(this, (byte) 2));
        this.e0 = System.currentTimeMillis();
        I0(false);
        G0();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ex7.U4);
        try {
            ze zeVar = this.c;
            if (zeVar != null) {
                zeVar.dismiss();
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
        dd0 dd0Var;
        if (i == 4) {
            for (int i2 : iArr) {
                if (i2 != 0) {
                    return;
                }
            }
            if (Build.VERSION.SDK_INT < 30 || (dd0Var = FilesMigrationService.e) == null) {
                return;
            }
            dd0Var.z0();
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
            a8 a8Var = this.g0;
            if (a8Var != null) {
                a8Var.setIconColor(yle.v0(null, yle.j7, false));
            }
            oi3 oi3Var = this.d0;
            if (oi3Var != null) {
                oi3Var.p0(yle.v0(null, yle.b5, false));
            }
            try {
                a8 a8Var2 = this.g0;
                if (a8Var2 != null) {
                    a8Var2.setTextColor(yle.v0(null, yle.k7, false));
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        if (f > 0.5f && !this.k0) {
            this.k0 = true;
            ex7.e().k(ex7.A4, new Object[0]);
        }
        super.onTransitionAnimationProgress(z, f);
    }

    public final void p0(boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = fj6.M0(2131748407, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) fj6.M0(2131748409, null));
        spannableStringBuilder.append((CharSequence) "\n\n");
        zt6.v("LocalDatabaseClearText2", null, 2131748408, new Object[]{nm.j0(this.e, false, false)}, spannableStringBuilder);
        zeVar.X = spannableStringBuilder;
        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        alertDialog$Builder.j(fj6.M0(2131752592, null), new k61(this, z, (byte) 1));
        showDialog(zeVar);
        TextView textView = (TextView) zeVar.d(-1);
        if (textView != null) {
            ane.X(textView, yle.k7, null);
        }
    }

    public final void q0() {
        if (this.h0.j.size() == 0 || getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = fj6.M0(2131752021, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = fj6.M0(2131752018, null);
        alertDialog$Builder.j(fj6.M0(2131752024, null), new y71(this, (byte) 0));
        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        showDialog(zeVar);
        TextView textView = (TextView) zeVar.d(-1);
        if (textView != null) {
            ane.X(textView, yle.k7, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s0(File file, int i, LongSparseArray longSparseArray, x81 x81Var) {
        File[] listFiles;
        if (file == null || (listFiles = file.listFiles()) == null) {
            return;
        }
        for (File file2 : listFiles) {
            if (l0) {
                return;
            }
            if (file2.isDirectory()) {
                s0(file2, i, longSparseArray, x81Var);
            } else if (!file2.getName().equals(".nomedia")) {
                bh4 f = getFileLoader().d.f(file2, null);
                String lowerCase = file2.getName().toLowerCase();
                int i2 = (lowerCase.endsWith(".mp3") || lowerCase.endsWith(".m4a")) ? 3 : i;
                w81 w81Var = new w81(file2);
                long length = file2.length();
                w81Var.c = length;
                byte b = i2;
                if (f != null) {
                    w81Var.b = f.a;
                    w81Var.g = f.b;
                    int i3 = f.c;
                    w81Var.h = i3;
                    b = i2;
                    if (i3 == 23) {
                        b = i2;
                        if (length > 0) {
                            b = 7;
                        }
                    }
                }
                w81Var.d = b;
                long j = w81Var.b;
                if (j != 0) {
                    m81 m81Var = (m81) longSparseArray.get(j, null);
                    m81 m81Var2 = m81Var;
                    if (m81Var == null) {
                        m81 m81Var3 = new m81(w81Var.b);
                        longSparseArray.put(w81Var.b, m81Var3);
                        m81Var2 = m81Var3;
                    }
                    m81Var2.a(w81Var, b);
                }
                if (b != 6) {
                    x81Var.e(b).add(w81Var);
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
            o81 o81Var = (o81) arrayList.get(i2);
            if (o81Var.a == 11 && !o81Var.i && (i = o81Var.f) >= 0) {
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

    public final void x0(ze zeVar) {
        pg4.I(this.currentAccount).j();
        try {
            zeVar.dismiss();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void y0(boolean z, long j, i81 i81Var) {
        if (z) {
            zt5.z().f();
        }
        byte b = 1;
        try {
            ze zeVar = this.c;
            if (zeVar != null) {
                zeVar.dismiss();
                this.c = null;
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
        getMediaDataController().D0.b();
        nm.i3(new tu((Object) this, j, (byte) 5), 150L);
        zz6.e0(this.currentAccount).x(true);
        ch4 ch4Var = getFileLoader().d;
        ch4Var.d();
        ch4Var.a.b(new x71(this, b));
        i81Var.run();
    }

    public final void z0(boolean z) {
        if (getParentActivity() == null) {
            return;
        }
        ze zeVar = new ze(3, null, getParentActivity());
        this.c = zeVar;
        zeVar.m0 = false;
        zeVar.r(500L);
        mk7 w1 = mk7.w1(this.currentAccount);
        w1.L1.b();
        w1.H1.b();
        w1.I1.b();
        w1.J1.b();
        w1.K1.b();
        if (z) {
            cn7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new rk7(messagesStorage, (byte) 19));
        } else {
            cn7 messagesStorage2 = getMessagesStorage();
            messagesStorage2.a.b(new rk7(messagesStorage2, (byte) 23));
        }
    }
}
