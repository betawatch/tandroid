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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class s81 extends e implements uv7 {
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
    public d81 Q;
    public FrameLayout R;
    public View S;
    public int T;
    public int U;
    public int V;
    public fo0 W;
    public fo0 X;
    public int[] Y;
    public float[] Z;
    public q81 a;
    public p81 a0;
    public ov b;
    public f81 b0;
    public ze c;
    public j81 c0;
    public final boolean[] d;
    public ni3 d0;
    public long e;
    public long e0;
    public long f;
    public msa f0;
    public a8 g0;
    public long h;
    public w81 h0;
    public final ArrayList i0;
    public final ArrayList j0;
    public boolean k0;
    public long n;
    public long r;
    public long s;
    public long w;
    public long x;
    public long y;

    public s81() {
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
        if (str == null || og4.k(i) == null) {
            return false;
        }
        return str.contains(og4.k(i).getAbsolutePath());
    }

    public static void l0(d8f d8fVar) {
        Long l = n0;
        if (l != null) {
            d8fVar.a(l);
            if (System.currentTimeMillis() - m0 < 5000) {
                return;
            }
        }
        Utilities.f.b(new gp0(d8fVar, (byte) 3));
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m0(String str, int i, int[] iArr, a81 a81Var) {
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
                    if (a81Var != null) {
                        a81Var.a(Float.valueOf(i2 / r0));
                    }
                } else if (!"drafts".equals(file2.getName())) {
                    m0(rh4.r(str, "/", name), i, iArr, a81Var);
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

    public static void u0(fa2 fa2Var) {
        Long l;
        Long l2 = o0;
        if (l2 == null || (l = p0) == null) {
            Utilities.f.b(new nt0(fa2Var, (byte) 16));
        } else {
            fa2Var.a(l2, l);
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
                msa msaVar = this.f0;
                msaVar.C();
                msaVar.requestLayout();
                msaVar.invalidate();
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
                n81 n81Var = (n81) arrayList.get(i4);
                if (n81Var.a != 11 || n81Var.i || (i3 = n81Var.f) < 0 || !zArr[i3]) {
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
                n81 n81Var2 = (n81) arrayList.get(i5);
                if (n81Var2.a == 11 && !n81Var2.i && (i2 = n81Var2.f) >= 0) {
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
                n81 n81Var3 = (n81) arrayList.get(i7);
                if (n81Var3.a == 11 && n81Var3.i && (i = n81Var3.f) >= 0) {
                    zArr[i] = !w0;
                }
            }
        }
        for (int i8 = 0; i8 < this.b.getChildCount(); i8++) {
            View childAt = this.b.getChildAt(i8);
            if (childAt instanceof ni2) {
                this.b.getClass();
                int U = RecyclerView.U(childAt);
                if (U >= 0) {
                    n81 n81Var4 = (n81) arrayList.get(U);
                    if (n81Var4.a == 11) {
                        int i9 = n81Var4.f;
                        if (i9 < 0) {
                            ((ni2) childAt).c(!w0, true);
                        } else {
                            ((ni2) childAt).c(zArr[i9], true);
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
        d81 d81Var = this.Q;
        boolean z = false;
        if (size <= 0) {
            d81Var.f(false);
            return;
        }
        if (d81Var != null) {
            boolean isEmpty = this.h0.l.isEmpty();
            w81 w81Var = this.h0;
            if (isEmpty) {
                G = ki6.G(w81Var.j.size(), "Files", Integer.valueOf(this.h0.j.size()));
            } else {
                ArrayList arrayList = w81Var.b;
                int size2 = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size2) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    l81 l81Var = (l81) obj;
                    if (this.h0.l.contains(Long.valueOf(l81Var.a))) {
                        i += l81Var.b;
                    }
                }
                int size3 = this.h0.j.size() - i;
                w81 w81Var2 = this.h0;
                G = size3 > 0 ? ss6.o(ki6.G(w81Var2.l.size(), "Chats", Integer.valueOf(this.h0.l.size())), ", ", ki6.G(size3, "Files", Integer.valueOf(size3))) : ki6.G(w81Var2.l.size(), "Chats", Integer.valueOf(this.h0.l.size()));
            }
            String j0 = nm.j0(this.h0.k, false, false);
            mta mtaVar = this.simpleActionBar;
            boolean z2 = ki6.a0;
            mtaVar.B();
            mtaVar.f.c(j0, !z2 && mtaVar.O() && mtaVar.R, true);
            mta mtaVar2 = this.simpleActionBar;
            boolean z3 = ki6.a0;
            mtaVar2.B();
            if (mtaVar2.h == null) {
                if (!TextUtils.isEmpty(G)) {
                    vo voVar = new vo(mtaVar2.getContext(), true, true, true);
                    mtaVar2.h = voVar;
                    voVar.setTextSize(nm.M(14.0f));
                    mtaVar2.h.setTextColor(mtaVar2.t0);
                    mtaVar2.h.setGravity(19);
                    mtaVar2.h.setEllipsizeByGradient(true);
                    mtaVar2.h.b(0.35f, 320L, h63.h);
                    mtaVar2.addView(mtaVar2.h, mtaVar2.indexOfChild(mtaVar2.b), nqh.e(-1, 18, 51));
                    mtaVar2.t();
                }
                this.Q.f(true);
            }
            vo voVar2 = mtaVar2.h;
            boolean z4 = (voVar2 == null || voVar2.getTag() == null) ? false : true;
            mtaVar2.h.c(G, !z3 && mtaVar2.O() && mtaVar2.R, true);
            mtaVar2.h.setTag(TextUtils.isEmpty(G) ? null : 1);
            vo voVar3 = mtaVar2.h;
            if (voVar3 != null && voVar3.getTag() != null) {
                z = true;
            }
            if (z4 != z) {
                mtaVar2.requestLayout();
            }
            this.Q.f(true);
        }
    }

    public final void G0() {
        p81 p81Var = this.a0;
        boolean z = false;
        if (p81Var != null) {
            if (this.O) {
                p81Var.e(-1L, true, new r71[0]);
            } else if (this.K > 0) {
                r71[] r71VarArr = new r71[11];
                int i = 0;
                while (true) {
                    ArrayList arrayList = this.j0;
                    if (i >= arrayList.size()) {
                        break;
                    }
                    n81 n81Var = (n81) arrayList.get(i);
                    if (n81Var.a == 11) {
                        int i2 = n81Var.f;
                        boolean[] zArr = this.d;
                        if (i2 >= 0) {
                            long j = n81Var.g;
                            boolean z2 = zArr[i2];
                            r71 r71Var = new r71();
                            r71Var.c = j;
                            r71Var.b = z2;
                            r71VarArr[i2] = r71Var;
                        } else if (this.P) {
                            long j2 = n81Var.g;
                            boolean z3 = zArr[10];
                            r71 r71Var2 = new r71();
                            r71Var2.c = j2;
                            r71Var2.b = z3;
                            r71VarArr[10] = r71Var2;
                        }
                    }
                    i++;
                }
                if (System.currentTimeMillis() - this.e0 < 80) {
                    this.a0.n.f(true, 0.0f);
                }
                this.a0.e(this.K, true, r71VarArr);
            } else {
                p81Var.e(0L, true, new r71[0]);
            }
        }
        j81 j81Var = this.c0;
        if (j81Var == null || this.O) {
            return;
        }
        s81 s81Var = j81Var.d;
        boolean[] zArr2 = s81Var.d;
        long j3 = (zArr2[0] ? s81Var.y : 0L) + (zArr2[1] ? s81Var.H : 0L) + (zArr2[2] ? s81Var.r : 0L) + (zArr2[3] ? s81Var.x : 0L) + (zArr2[4] ? s81Var.s : 0L) + (zArr2[5] ? s81Var.w : 0L) + (zArr2[6] ? s81Var.J : 0L) + (zArr2[7] ? s81Var.f : 0L) + (zArr2[8] ? s81Var.n : 0L) + (zArr2[9] ? s81Var.I : 0L);
        ArrayList arrayList2 = s81Var.j0;
        int i3 = 0;
        while (true) {
            if (i3 >= arrayList2.size()) {
                z = true;
                break;
            }
            n81 n81Var2 = (n81) arrayList2.get(i3);
            if (n81Var2.a == 11) {
                int i4 = n81Var2.f;
                if (i4 < 0) {
                    i4 = zArr2.length - 1;
                }
                if (!zArr2[i4]) {
                    break;
                }
            }
            i3++;
        }
        j81Var.a(j3, z);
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
        q81 q81Var;
        d81 d81Var;
        msa msaVar;
        w81 w81Var;
        msa msaVar2 = this.f0;
        boolean z3 = msaVar2 != null && msaVar2.i0;
        boolean z4 = (!z || System.currentTimeMillis() - this.e0 >= 80) ? z : false;
        ArrayList arrayList = this.i0;
        arrayList.clear();
        ArrayList arrayList2 = this.j0;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        arrayList2.add(new n81(9, (String) null));
        arrayList2.add(new n81(10, (String) null));
        arrayList2.size();
        if (this.O) {
            arrayList2.add(new n81(12, (String) null));
            arrayList2.add(new n81(12, (String) null));
            arrayList2.add(new n81(12, (String) null));
            arrayList2.add(new n81(12, (String) null));
            arrayList2.add(new n81(12, (String) null));
        } else {
            ArrayList arrayList3 = new ArrayList();
            if (this.y > 0) {
                arrayList3.add(n81.b(0, this.y, ki6.M0(2131748402, null), aje.Uj));
            }
            if (this.H > 0) {
                arrayList3.add(n81.b(1, this.H, ki6.M0(2131748398, null), aje.Qj));
            }
            if (this.r > 0) {
                arrayList3.add(n81.b(2, this.r, ki6.M0(2131748407, null), aje.Rj));
            }
            if (this.x > 0) {
                arrayList3.add(n81.b(3, this.x, ki6.M0(2131748404, null), aje.Yj));
            }
            if (this.s > 0) {
                arrayList3.add(n81.b(4, this.s, ki6.M0(2131748414, null), aje.Vj));
            }
            if (this.w > 0) {
                arrayList3.add(n81.b(5, this.w, ki6.M0(2131748399, null), aje.Sj));
            }
            if (this.J > 0) {
                arrayList3.add(n81.b(6, this.J, ki6.M0(2131748400, null), aje.Wj));
            }
            if (this.f > 0) {
                arrayList3.add(n81.b(7, this.f, ki6.M0(2131748401, null), aje.Zj));
            }
            if (this.n > 0) {
                arrayList3.add(n81.b(8, this.n, ki6.M0(2131748405, null), aje.Yj));
            }
            if (this.I > 0) {
                arrayList3.add(n81.b(9, this.I, ki6.M0(2131748406, null), aje.Tj));
            }
            if (arrayList3.isEmpty()) {
                z2 = false;
                if (z2) {
                    arrayList2.size();
                    arrayList2.add(new n81(13, (String) null));
                    String M0 = ki6.M0(2131744267, null);
                    n81 n81Var = new n81(1);
                    n81Var.e = M0;
                    arrayList2.add(n81Var);
                }
                arrayList2.add(new n81(3, ki6.M0(2131753821, null)));
                arrayList2.add(new n81(0, 0));
                arrayList2.add(new n81(1, 0));
                arrayList2.add(new n81(2, 0));
                arrayList2.add(new n81(3, 0));
                String M02 = ki6.M0(2131748700, null);
                n81 n81Var2 = new n81(1);
                n81Var2.e = M02;
                arrayList2.add(n81Var2);
                if (this.L > 0) {
                    arrayList2.add(new n81(3, ki6.M0(2131748309, null)));
                    arrayList2.add(new n81(14));
                    String M03 = ki6.M0(2131748308, null);
                    n81 n81Var3 = new n81(1);
                    n81Var3.e = M03;
                    arrayList2.add(n81Var3);
                }
                this.V = -1;
                if (z2 && (w81Var = this.h0) != null && !w81Var.h()) {
                    this.V = arrayList2.size();
                    arrayList2.add(new n81(8, (String) null));
                }
                q81Var = this.a;
                if (q81Var != null) {
                    if (z4) {
                        q81Var.E(arrayList, arrayList2);
                    } else {
                        q81Var.f();
                    }
                }
                d81Var = this.Q;
                if (d81Var != null) {
                    d81Var.d();
                }
                msaVar = this.f0;
                if (msaVar == null) {
                    if (z3 && this.V != -1) {
                        msaVar.a();
                    }
                    msa msaVar3 = this.f0;
                    msaVar3.C();
                    msaVar3.requestLayout();
                    msaVar3.invalidate();
                    return;
                }
                return;
            }
            Collections.sort(arrayList3, new ua((byte) 13));
            ((n81) arrayList3.get(arrayList3.size() - 1)).j = true;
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
                    ((n81) arrayList3.get(i3)).i = true;
                    j += ((n81) arrayList3.get(i3)).g;
                    i2 += this.Y[((n81) arrayList3.get(i3)).f];
                }
                this.Y[10] = i2;
                arrayList2.add(n81.b(-1, j, ki6.M0(2131748403, null), aje.Tj));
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
        arrayList2.add(new n81(3, ki6.M0(2131753821, null)));
        arrayList2.add(new n81(0, 0));
        arrayList2.add(new n81(1, 0));
        arrayList2.add(new n81(2, 0));
        arrayList2.add(new n81(3, 0));
        String M022 = ki6.M0(2131748700, null);
        n81 n81Var22 = new n81(1);
        n81Var22.e = M022;
        arrayList2.add(n81Var22);
        if (this.L > 0) {
        }
        this.V = -1;
        if (z2) {
            this.V = arrayList2.size();
            arrayList2.add(new n81(8, (String) null));
        }
        q81Var = this.a;
        if (q81Var != null) {
        }
        d81Var = this.Q;
        if (d81Var != null) {
        }
        msaVar = this.f0;
        if (msaVar == null) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.C6));
        hashSet.add(Integer.valueOf(aje.H6));
        hashSet.add(Integer.valueOf(aje.G6));
        hashSet.add(Integer.valueOf(aje.Ej));
        hashSet.add(Integer.valueOf(aje.F6));
        hashSet.add(Integer.valueOf(aje.v6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackground(null);
        this.simpleActionBar.setTitlesAlpha(0.0f);
        byte b = 0;
        this.simpleActionBar.setBackButtonDrawable(new ff0(false));
        this.simpleActionBar.setTitle(ki6.M0(2131744269, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 15));
        this.simpleActionBar.B().b(1, 0, ki6.M0(2131752592, null), null, 0, null).getTextView().setTextColor(aje.v0(null, aje.xi, false));
        byte b2 = 2;
        byte b3 = 3;
        a8 e = this.simpleActionBar.E().a(2, R.drawable.ic_ab_other).e(3, R.drawable.msg_delete, ki6.M0(2131751999, null));
        this.g0 = e;
        int i = aje.j7;
        e.setIconColor(aje.v0(null, i, false));
        this.g0.setTextColor(aje.v0(null, aje.k7, false));
        this.g0.i(0.12f, i);
        boolean z = y21.a;
        if (this.g0 != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) ki6.M0(2131751999, null));
            this.g0.setText(spannableStringBuilder);
        }
        this.a = new q81(this, context, b);
        msa msaVar = new msa(context);
        this.f0 = msaVar;
        msaVar.setDebugLoggingEnabled(true);
        this.f0.setCommonInsetsManagedExternally(true);
        this.f0.setGeometry(new pp6(this, (byte) 11));
        msa msaVar2 = this.f0;
        this.fragmentView = msaVar2;
        cke.h(aje.U6, null, msaVar2);
        ov ovVar = new ov(b3, context, this);
        this.b = ovVar;
        ovVar.z1();
        this.b.setClipToPadding(false);
        this.b.setVerticalScrollBarEnabled(false);
        ov ovVar2 = this.b;
        msa msaVar3 = this.f0;
        msaVar3.getClass();
        byte b4 = 5;
        ovVar2.setLayoutManager(new ih2((Object) msaVar3, b4));
        this.f0.v(this.b, new x71(this, b2));
        this.b.setAdapter(this.a);
        c81 c81Var = new c81(this);
        c81Var.n(350L);
        h63 h63Var = h63.h;
        c81Var.o(h63Var);
        c81Var.C = false;
        c81Var.m = false;
        this.b.setItemAnimator(c81Var);
        this.b.setOnItemClickListener(new x71(this, b3));
        this.b.l(new x(this, (byte) 12));
        View view = new View(context);
        this.S = view;
        msaVar2.addView(view, nqh.e(-1, 0, 48));
        this.W = new fo0(0, new x71(this, (byte) 4), h63Var, 380L, false);
        this.X = new fo0(1, new x71(this, b4), h63Var, 380L, false);
        H0();
        getBaseSimpleGlass().j(msaVar2, this.b, this.simpleActionBar, this.resourceProvider);
        d81 d81Var = new d81(this, context, this, this.glassEngine, this.f0);
        this.Q = d81Var;
        d81Var.H = true;
        FrameLayout frameLayout = d81Var.c;
        nm.F2(frameLayout);
        frameLayout.setTranslationY(0.0f);
        this.R = frameLayout;
        in0 c = getBaseSimpleGlass().c.c(this.R, null, false);
        c.q(ksg.m(this.resourceProvider));
        c.r(nm.M(9.66f));
        c.s(nm.M(18.0f));
        frameLayout.setBackground(c);
        msa msaVar4 = this.f0;
        d81 d81Var2 = this.Q;
        tff viewPager = d81Var2.getViewPager();
        d81 d81Var3 = this.Q;
        Objects.requireNonNull(d81Var3);
        msaVar4.y(d81Var2, viewPager, new ag0(d81Var3, (byte) 24));
        this.f0.z(this.R);
        this.R.setLayoutParams(nqh.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        this.simpleActionBar.bringToFront();
        this.R.bringToFront();
        this.Q.setDelegate(new u6g(this));
        this.Q.setCacheModel(this.h0);
        getBaseSimpleGlass().p = new ci0(this, new ag0(msaVar2, (byte) 23), b3);
        this.S.setBackground(getBaseSimpleGlass().b(this.S));
        this.simpleActionBar.setBackground(null);
        C0(this.T, this.U);
        return this.fragmentView;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.U4) {
            try {
                ze zeVar = this.c;
                if (zeVar != null) {
                    zeVar.dismiss();
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
            this.c = null;
            if (this.a != null) {
                this.e = xl7.b0(this.currentAccount).T();
                if (this.g0 != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) ki6.M0(2131751999, null));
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
        arrayList.add(new eke(this.b, 16, new Class[]{rhe.class, cva.class, fdb.class, zl5.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.X5));
        arrayList.add(new eke(this.b, 0, new Class[]{fdb.class}, new String[]{"paintFill"}, (Drawable[]) null, (dke) null, aje.Cj));
        int i = aje.s6;
        arrayList.add(new eke(this.b, 0, new Class[]{fdb.class}, new String[]{"calculationgTextView"}, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var, aje.b5));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Qj));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Rj));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Sj));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Tj));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Uj));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Vj));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Wj));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Xj));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return !this.k0 ? super.isLightStatusBar() : nm.B(aje.v0(null, aje.U6, false)) > 0.721f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        msa msaVar;
        return this.Q == null || motionEvent == null || (msaVar = this.f0) == null || !msaVar.c() || this.f0.o(motionEvent.getX(), motionEvent.getY()) || this.Q.getViewPager().b == 0;
    }

    public final void n0(l81 l81Var, cb5[] cb5VarArr, w81 w81Var) {
        byte b;
        m81 m81Var;
        HashSet hashSet;
        long j;
        long j2;
        cb5 cb5Var;
        ze zeVar = new ze(3, null, getParentActivity());
        zeVar.m0 = false;
        zeVar.r(500L);
        HashSet hashSet2 = new HashSet();
        long j3 = this.K;
        int i = 0;
        while (true) {
            b = 8;
            if (i >= 8) {
                break;
            }
            if ((cb5VarArr == null || ((cb5Var = cb5VarArr[i]) != null && cb5Var.b)) && (m81Var = (m81) l81Var.d.get(i)) != null) {
                hashSet2.addAll(m81Var.b);
                hashSet = hashSet2;
                long j4 = l81Var.c;
                long j5 = m81Var.a;
                l81Var.c = j4 - j5;
                this.K -= j5;
                this.M += j5;
                l81Var.d.delete(i);
                if (i == 0) {
                    this.y -= m81Var.a;
                } else if (i == 1) {
                    this.H -= m81Var.a;
                } else if (i == 2) {
                    this.r -= m81Var.a;
                } else if (i == 3) {
                    this.x -= m81Var.a;
                } else if (i == 4) {
                    this.s -= m81Var.a;
                } else if (i == 5) {
                    this.J -= m81Var.a;
                } else {
                    char c = 7;
                    if (i == 7) {
                        int i2 = 0;
                        while (i2 < m81Var.b.size()) {
                            v81 v81Var = (v81) m81Var.b.get(i2);
                            String absolutePath = ((v81) m81Var.b.get(i2)).a.getAbsolutePath();
                            char c2 = B0(6, absolutePath) ? c : (B0(0, absolutePath) || B0(100, absolutePath)) ? (char) 0 : (B0(2, absolutePath) || B0(101, absolutePath)) ? (char) 1 : (char) 6;
                            int i3 = i2;
                            if (c2 == c) {
                                j2 = j3;
                                this.w -= v81Var.c;
                            } else {
                                j2 = j3;
                                if (c2 == 0) {
                                    this.y -= v81Var.c;
                                } else if (c2 == 1) {
                                    this.H -= v81Var.c;
                                } else {
                                    this.f -= v81Var.c;
                                }
                            }
                            i2 = i3 + 1;
                            j3 = j2;
                            c = 7;
                        }
                    } else {
                        j = j3;
                        this.f -= m81Var.a;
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
        if (l81Var.d.size() == 0) {
            this.h0.b.remove(l81Var);
        }
        I0(true);
        if (w81Var != null) {
            Iterator it = w81Var.j.iterator();
            while (it.hasNext()) {
                v81 v81Var2 = (v81) it.next();
                HashSet hashSet4 = hashSet3;
                if (!hashSet4.contains(v81Var2)) {
                    long j7 = this.K;
                    long j8 = v81Var2.c;
                    this.K = j7 - j8;
                    this.M += j8;
                    hashSet4.add(v81Var2);
                    l81Var.b(v81Var2);
                    byte b2 = v81Var2.d;
                    if (b2 == 0) {
                        this.y -= v81Var2.c;
                    } else if (b2 == 1) {
                        this.H -= v81Var2.c;
                    } else if (b2 == 2) {
                        this.r -= v81Var2.c;
                    } else if (b2 == 3) {
                        this.x -= v81Var2.c;
                    } else if (b2 == 4) {
                        this.s -= v81Var2.c;
                    }
                }
                hashSet3 = hashSet4;
            }
        }
        HashSet hashSet5 = hashSet3;
        Iterator it2 = hashSet5.iterator();
        while (it2.hasNext()) {
            v81 v81Var3 = (v81) it2.next();
            w81 w81Var2 = this.h0;
            if (w81Var2.j.remove(v81Var3)) {
                w81Var2.k -= v81Var3.c;
            }
            ArrayList e = w81Var2.e(v81Var3.d);
            if (e != null) {
                e.remove(v81Var3);
            }
        }
        n41 Q = u41.b0(this).Q(R.raw.ic_delete, 36, ki6.a0(null, null, 2131752588, nm.j0(j6 - this.K, false, false)));
        Q.s = false;
        Q.j();
        ArrayList arrayList = new ArrayList(hashSet5);
        bh4 bh4Var = getFileLoader().d;
        bh4Var.getClass();
        bh4Var.i(new b04(bh4Var, arrayList, (byte) 26));
        getFileLoader().c();
        getFileLoader().getClass();
        og4.N.b(new fx0(this, arrayList, zeVar, b));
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
    public final void o0(p pVar, h81 h81Var) {
        boolean[] zArr;
        int i;
        int i2;
        int i3;
        a81 a81Var;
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
        a81 a81Var2 = new a81(pVar, iArr, i10, b);
        xd7 xd7Var = new xd7((Object) pVar, (Object) iArr, i10, currentTimeMillis, (byte) 4);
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
                    a81Var = a81Var2;
                    i = 7;
                    i4 = 0;
                } else if (i11 == 1) {
                    j = j2 + this.H;
                    i4 = i7;
                    i3 = i9;
                    a81Var = a81Var2;
                    i = 7;
                } else {
                    if (i11 == i7) {
                        j = j2 + this.r;
                        i4 = i8;
                        i3 = i9;
                        a81Var = a81Var2;
                        i = 7;
                        i2 = 9;
                        i9 = 1;
                    } else {
                        if (i11 == i8) {
                            j = j2 + this.x;
                            i4 = i8;
                            i3 = i9;
                            a81Var = a81Var2;
                            i = 7;
                            i9 = i7;
                        } else if (i11 == i9) {
                            j = j2 + this.s;
                            i3 = i9;
                            a81Var = a81Var2;
                            i = 7;
                            i2 = 9;
                            i9 = 0;
                            i4 = 1;
                        } else if (i11 == 5) {
                            j = j2 + this.w;
                            i3 = i9;
                            a81Var = a81Var2;
                            i = 7;
                            i4 = 6;
                        } else if (i11 == 6) {
                            j = j2 + this.J;
                            i3 = i9;
                            a81Var = a81Var2;
                            i = 7;
                            i4 = 100;
                        } else {
                            i = 7;
                            if (i11 == 7) {
                                j = j2 + this.f;
                                i4 = i9;
                                i3 = i4;
                                a81Var = a81Var2;
                                i2 = 9;
                                i9 = 5;
                            } else if (i11 == 8) {
                                j = j2 + this.n;
                                i4 = i9;
                                i3 = i4;
                                a81Var = a81Var2;
                            } else {
                                i2 = 9;
                                i3 = i9;
                                a81Var = a81Var2;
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
                        a81Var2 = a81Var;
                    } else {
                        if (i11 == i) {
                            try {
                                file = new File(org.telegram.messenger.a.h(), "rasterized/wallpaper");
                                file.mkdirs();
                            } catch (Exception e) {
                                try {
                                    tg4.g(e, true);
                                    file = null;
                                } catch (Exception e2) {
                                    tg4.g(e2, true);
                                }
                            }
                            m0(file.getAbsolutePath(), 0, null, null);
                        }
                        File R0 = i11 == i2 ? nm.R0() : i4 == 100 ? new File(og4.k(i3), "acache") : og4.k(i4);
                        if (R0 != null) {
                            a81Var2 = a81Var;
                            m0(R0.getAbsolutePath(), i9, null, a81Var2);
                        } else {
                            a81Var2 = a81Var;
                        }
                        iArr[0] = iArr[0] + 1;
                        xd7Var.run();
                        if (i4 == 100) {
                            File k = og4.k(i3);
                            if (k != null) {
                                m0(k.getAbsolutePath(), 3, null, a81Var2);
                            }
                            iArr[0] = iArr[0] + 1;
                            xd7Var.run();
                        }
                        if (i4 == 0) {
                            i5 = 100;
                        } else if (i4 == 2) {
                            i5 = 101;
                        } else {
                            c = 0;
                            i6 = 101;
                            if (i4 == 3) {
                                File k2 = og4.k(5);
                                if (k2 != null) {
                                    m0(k2.getAbsolutePath(), i9, null, a81Var2);
                                }
                                iArr[c] = iArr[c] + 1;
                                xd7Var.run();
                            }
                            if (i11 != i2) {
                                this.I = v0(nm.R0(), 1);
                            } else {
                                if (i4 == i3) {
                                    this.f = v0(og4.k(i3), 5);
                                    this.n = v0(og4.k(i3), i3);
                                } else {
                                    if (i4 == 1) {
                                        this.s = v0(og4.k(1), i9);
                                    } else if (i4 == 6) {
                                        this.w = v0(og4.k(6), i9);
                                    } else if (i4 == 3) {
                                        if (i9 == 1) {
                                            long v0 = v0(og4.k(3), i9);
                                            this.r = v0;
                                            this.r = v0(og4.k(5), i9) + v0;
                                        } else {
                                            long v02 = v0(og4.k(3), i9);
                                            this.x = v02;
                                            this.x = v0(og4.k(5), i9) + v02;
                                        }
                                    } else if (i4 == 0) {
                                        long v03 = v0(og4.k(0), i9);
                                        this.y = v03;
                                        this.y = v0(og4.k(100), i9) + v03;
                                    } else if (i4 == 2) {
                                        long v04 = v0(og4.k(2), i9);
                                        this.H = v04;
                                        this.H = v0(og4.k(i6), i9) + v04;
                                    } else if (i4 == 100) {
                                        i3 = 4;
                                        this.J = v0(new File(og4.k(4), "acache"), i9);
                                        long v05 = v0(og4.k(4), 3);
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
                        File k3 = og4.k(i5);
                        i6 = 101;
                        if (k3 != null) {
                            m0(k3.getAbsolutePath(), i9, null, a81Var2);
                        }
                        c = 0;
                        iArr[0] = iArr[0] + 1;
                        xd7Var.run();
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
            bh4 bh4Var = og4.I(this.currentAccount).d;
            bh4Var.f.clear();
            bh4.j.clear();
            bh4Var.i(new wy3((Object) bh4Var, (byte) 25));
        }
        og4.I(this.currentAccount).j();
        nm.h3(new b81((byte) 0, j2, (uv7) this, (Object) h81Var, z2));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        w81 w81Var = this.h0;
        if (w81Var == null || w81Var.j.isEmpty()) {
            return super.onBackPressed(z);
        }
        if (z) {
            this.h0.d();
            d81 d81Var = this.Q;
            if (d81Var != null) {
                d81Var.f(false);
                this.Q.e();
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        l0 = false;
        getNotificationCenter().b(this, yv7.U4);
        this.e = xl7.b0(this.currentAccount).T();
        Utilities.e.b(new w71(this, (byte) 2));
        this.e0 = System.currentTimeMillis();
        I0(false);
        G0();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, yv7.U4);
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
                a8Var.setIconColor(aje.v0(null, aje.j7, false));
            }
            ni3 ni3Var = this.d0;
            if (ni3Var != null) {
                ni3Var.p0(aje.v0(null, aje.b5, false));
            }
            try {
                a8 a8Var2 = this.g0;
                if (a8Var2 != null) {
                    a8Var2.setTextColor(aje.v0(null, aje.k7, false));
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
        } catch (Exception e2) {
            tg4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        if (f > 0.5f && !this.k0) {
            this.k0 = true;
            yv7.e().k(yv7.A4, new Object[0]);
        }
        super.onTransitionAnimationProgress(z, f);
    }

    public final void p0(boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ki6.M0(2131748410, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) ki6.M0(2131748412, null));
        spannableStringBuilder.append((CharSequence) "\n\n");
        ss6.v("LocalDatabaseClearText2", null, 2131748411, new Object[]{nm.j0(this.e, false, false)}, spannableStringBuilder);
        zeVar.X = spannableStringBuilder;
        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        alertDialog$Builder.j(ki6.M0(2131752592, null), new j61(this, z, (byte) 1));
        showDialog(zeVar);
        TextView textView = (TextView) zeVar.d(-1);
        if (textView != null) {
            cke.X(textView, aje.k7, null);
        }
    }

    public final void q0() {
        if (this.h0.j.size() == 0 || getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ki6.M0(2131752021, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = ki6.M0(2131752018, null);
        alertDialog$Builder.j(ki6.M0(2131752024, null), new x71(this, (byte) 0));
        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        showDialog(zeVar);
        TextView textView = (TextView) zeVar.d(-1);
        if (textView != null) {
            cke.X(textView, aje.k7, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s0(File file, int i, LongSparseArray longSparseArray, w81 w81Var) {
        File[] listFiles;
        if (file == null || (listFiles = file.listFiles()) == null) {
            return;
        }
        for (File file2 : listFiles) {
            if (l0) {
                return;
            }
            if (file2.isDirectory()) {
                s0(file2, i, longSparseArray, w81Var);
            } else if (!file2.getName().equals(".nomedia")) {
                ah4 f = getFileLoader().d.f(file2, null);
                String lowerCase = file2.getName().toLowerCase();
                int i2 = (lowerCase.endsWith(".mp3") || lowerCase.endsWith(".m4a")) ? 3 : i;
                v81 v81Var = new v81(file2);
                long length = file2.length();
                v81Var.c = length;
                byte b = i2;
                if (f != null) {
                    v81Var.b = f.a;
                    v81Var.g = f.b;
                    int i3 = f.c;
                    v81Var.h = i3;
                    b = i2;
                    if (i3 == 23) {
                        b = i2;
                        if (length > 0) {
                            b = 7;
                        }
                    }
                }
                v81Var.d = b;
                long j = v81Var.b;
                if (j != 0) {
                    l81 l81Var = (l81) longSparseArray.get(j, null);
                    l81 l81Var2 = l81Var;
                    if (l81Var == null) {
                        l81 l81Var3 = new l81(v81Var.b);
                        longSparseArray.put(v81Var.b, l81Var3);
                        l81Var2 = l81Var3;
                    }
                    l81Var2.a(v81Var, b);
                }
                if (b != 6) {
                    w81Var.e(b).add(v81Var);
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
            n81 n81Var = (n81) arrayList.get(i2);
            if (n81Var.a == 11 && !n81Var.i && (i = n81Var.f) >= 0) {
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
        og4.I(this.currentAccount).j();
        try {
            zeVar.dismiss();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final void y0(boolean z, long j, h81 h81Var) {
        if (z) {
            xt5.z().f();
        }
        byte b = 1;
        try {
            ze zeVar = this.c;
            if (zeVar != null) {
                zeVar.dismiss();
                this.c = null;
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
        getMediaDataController().D0.b();
        nm.i3(new tu((Object) this, j, (byte) 5), 150L);
        sy6.e0(this.currentAccount).x(true);
        bh4 bh4Var = getFileLoader().d;
        bh4Var.d();
        bh4Var.a.b(new w71(this, b));
        h81Var.run();
    }

    public final void z0(boolean z) {
        if (getParentActivity() == null) {
            return;
        }
        ze zeVar = new ze(3, null, getParentActivity());
        this.c = zeVar;
        zeVar.m0 = false;
        zeVar.r(500L);
        gj7 w1 = gj7.w1(this.currentAccount);
        w1.L1.b();
        w1.H1.b();
        w1.I1.b();
        w1.J1.b();
        w1.K1.b();
        if (z) {
            xl7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new lj7(messagesStorage, (byte) 19));
        } else {
            xl7 messagesStorage2 = getMessagesStorage();
            messagesStorage2.a.b(new lj7(messagesStorage2, (byte) 23));
        }
    }
}
