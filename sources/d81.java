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
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class d81 extends e implements ut7 {
    public static volatile boolean i0 = false;
    public static long j0;
    public static Long k0;
    public static Long l0;
    public static Long m0;
    public long E;
    public long F;
    public long G;
    public long H;
    public long I;
    public long J;
    public final long K;
    public boolean L;
    public boolean M;
    public p71 N;
    public FrameLayout O;
    public View P;
    public int Q;
    public int R;
    public int S;
    public in0 T;
    public in0 U;
    public int[] V;
    public float[] W;
    public a81 X;
    public r71 Y;
    public v71 Z;
    public b81 a;
    public hh3 a0;
    public xu b;
    public long b0;
    public wd c;
    public gsa c0;
    public final boolean[] d;
    public c8 d0;
    public long e;
    public h81 e0;
    public long f;
    public final ArrayList f0;
    public final ArrayList g0;
    public long h;
    public boolean h0;
    public long n;
    public long r;
    public long s;
    public long w;
    public long x;
    public long y;

    public d81() {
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
        this.E = -1L;
        this.F = -1L;
        this.G = -1L;
        this.H = -1L;
        this.I = -1L;
        this.J = -1L;
        this.K = -1L;
        this.L = true;
        this.M = true;
        this.S = -1;
        this.f0 = new ArrayList();
        this.g0 = new ArrayList();
    }

    public static void d0(mkc mkcVar) {
        Long l = k0;
        if (l != null) {
            mkcVar.a(l);
            if (System.currentTimeMillis() - j0 < 5000) {
                return;
            }
        }
        Utilities.f.b(new mo0(mkcVar, (byte) 3));
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void e0(String str, int i, int[] iArr, m71 m71Var) {
        File[] listFiles;
        int j02 = j0(i, str);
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
                    if (m71Var != null) {
                        m71Var.a(Float.valueOf(i2 / j02));
                    }
                } else if (!"drafts".equals(file2.getName())) {
                    e0(xg4.p(str, "/", name), i, iArr, m71Var);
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
    public static int j0(int i, String str) {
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
                i2 = file2.isDirectory() ? i2 + j0(i, str + "/" + name) : i2 + 1;
            }
        }
        return i2;
    }

    public static String l0(float f) {
        if (f < 0.001f) {
            return String.format("<%.1f%%", Float.valueOf(0.1f));
        }
        float round = Math.round(f * 100.0f);
        return round <= 0.0f ? String.format("<%d%%", 1) : String.format("%d%%", Integer.valueOf((int) round));
    }

    public static void m0(ga2 ga2Var) {
        Long l;
        Long l2 = l0;
        if (l2 == null || (l = m0) == null) {
            Utilities.f.b(new ys0(ga2Var, (byte) 14));
        } else {
            ga2Var.a(l2, l);
        }
    }

    public static long n0(File file, int i) {
        if (file == null || i0) {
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

    public static boolean t0(int i, String str) {
        if (str == null || df4.k(i) == null) {
            return false;
        }
        return str.contains(df4.k(i).getAbsolutePath());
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
    public final void A0(boolean z) {
        boolean z2;
        float[] fArr;
        b81 b81Var;
        p71 p71Var;
        gsa gsaVar;
        h81 h81Var;
        gsa gsaVar2 = this.c0;
        boolean z3 = gsaVar2 != null && gsaVar2.f0;
        boolean z4 = (!z || System.currentTimeMillis() - this.b0 >= 80) ? z : false;
        ArrayList arrayList = this.f0;
        arrayList.clear();
        ArrayList arrayList2 = this.g0;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        arrayList2.add(new z71(9, (String) null));
        arrayList2.add(new z71(10, (String) null));
        arrayList2.size();
        if (this.L) {
            arrayList2.add(new z71(12, (String) null));
            arrayList2.add(new z71(12, (String) null));
            arrayList2.add(new z71(12, (String) null));
            arrayList2.add(new z71(12, (String) null));
            arrayList2.add(new z71(12, (String) null));
        } else {
            ArrayList arrayList3 = new ArrayList();
            if (this.y > 0) {
                arrayList3.add(z71.b(0, this.y, fg6.M0(2131748507, null), svb.ak));
            }
            if (this.E > 0) {
                arrayList3.add(z71.b(1, this.E, fg6.M0(2131748503, null), svb.Wj));
            }
            if (this.r > 0) {
                arrayList3.add(z71.b(2, this.r, fg6.M0(2131748512, null), svb.Xj));
            }
            if (this.x > 0) {
                arrayList3.add(z71.b(3, this.x, fg6.M0(2131748509, null), svb.ek));
            }
            if (this.s > 0) {
                arrayList3.add(z71.b(4, this.s, fg6.M0(2131748519, null), svb.bk));
            }
            if (this.w > 0) {
                arrayList3.add(z71.b(5, this.w, fg6.M0(2131748504, null), svb.Yj));
            }
            if (this.G > 0) {
                arrayList3.add(z71.b(6, this.G, fg6.M0(2131748505, null), svb.ck));
            }
            if (this.f > 0) {
                arrayList3.add(z71.b(7, this.f, fg6.M0(2131748506, null), svb.fk));
            }
            if (this.n > 0) {
                arrayList3.add(z71.b(8, this.n, fg6.M0(2131748510, null), svb.ek));
            }
            if (this.F > 0) {
                arrayList3.add(z71.b(9, this.F, fg6.M0(2131748511, null), svb.Zj));
            }
            if (arrayList3.isEmpty()) {
                z2 = false;
                if (z2) {
                    arrayList2.size();
                    arrayList2.add(new z71(13, (String) null));
                    String M0 = fg6.M0(2131744413, null);
                    z71 z71Var = new z71(1);
                    z71Var.e = M0;
                    arrayList2.add(z71Var);
                }
                arrayList2.add(new z71(3, fg6.M0(2131753852, null)));
                arrayList2.add(new z71(0, 0));
                arrayList2.add(new z71(1, 0));
                arrayList2.add(new z71(2, 0));
                arrayList2.add(new z71(3, 0));
                String M02 = fg6.M0(2131748805, null);
                z71 z71Var2 = new z71(1);
                z71Var2.e = M02;
                arrayList2.add(z71Var2);
                if (this.I > 0) {
                    arrayList2.add(new z71(3, fg6.M0(2131748414, null)));
                    arrayList2.add(new z71(14));
                    String M03 = fg6.M0(2131748413, null);
                    z71 z71Var3 = new z71(1);
                    z71Var3.e = M03;
                    arrayList2.add(z71Var3);
                }
                this.S = -1;
                if (z2 && (h81Var = this.e0) != null && !h81Var.h()) {
                    this.S = arrayList2.size();
                    arrayList2.add(new z71(8, (String) null));
                }
                b81Var = this.a;
                if (b81Var != null) {
                    if (z4) {
                        b81Var.E(arrayList, arrayList2);
                    } else {
                        b81Var.f();
                    }
                }
                p71Var = this.N;
                if (p71Var != null) {
                    p71Var.d();
                }
                gsaVar = this.c0;
                if (gsaVar == null) {
                    if (z3 && this.S != -1) {
                        gsaVar.a();
                    }
                    gsa gsaVar3 = this.c0;
                    gsaVar3.C();
                    gsaVar3.requestLayout();
                    gsaVar3.invalidate();
                    return;
                }
                return;
            }
            Collections.sort(arrayList3, new va((byte) 13));
            ((z71) arrayList3.get(arrayList3.size() - 1)).j = true;
            if (this.W == null) {
                this.W = new float[11];
            }
            int i = 0;
            while (true) {
                fArr = this.W;
                if (i >= fArr.length) {
                    break;
                }
                fArr[i] = v0(i);
                i++;
            }
            int[] iArr = this.V;
            if (iArr == null) {
                iArr = new int[11];
                this.V = iArr;
            }
            ul.c3(fArr, iArr);
            if (arrayList3.size() > 5) {
                arrayList2.addAll(arrayList3.subList(0, 4));
                long j = 0;
                int i2 = 0;
                for (int i3 = 4; i3 < arrayList3.size(); i3++) {
                    ((z71) arrayList3.get(i3)).i = true;
                    j += ((z71) arrayList3.get(i3)).g;
                    i2 += this.V[((z71) arrayList3.get(i3)).f];
                }
                this.V[10] = i2;
                arrayList2.add(z71.b(-1, j, fg6.M0(2131748508, null), svb.Zj));
                if (!this.M) {
                    arrayList2.addAll(arrayList3.subList(4, arrayList3.size()));
                }
            } else {
                arrayList2.addAll(arrayList3);
            }
        }
        z2 = true;
        if (z2) {
        }
        arrayList2.add(new z71(3, fg6.M0(2131753852, null)));
        arrayList2.add(new z71(0, 0));
        arrayList2.add(new z71(1, 0));
        arrayList2.add(new z71(2, 0));
        arrayList2.add(new z71(3, 0));
        String M022 = fg6.M0(2131748805, null);
        z71 z71Var22 = new z71(1);
        z71Var22.e = M022;
        arrayList2.add(z71Var22);
        if (this.I > 0) {
        }
        this.S = -1;
        if (z2) {
            this.S = arrayList2.size();
            arrayList2.add(new z71(8, (String) null));
        }
        b81Var = this.a;
        if (b81Var != null) {
        }
        p71Var = this.N;
        if (p71Var != null) {
        }
        gsaVar = this.c0;
        if (gsaVar == null) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.I6));
        hashSet.add(Integer.valueOf(svb.N6));
        hashSet.add(Integer.valueOf(svb.M6));
        hashSet.add(Integer.valueOf(svb.Kj));
        hashSet.add(Integer.valueOf(svb.L6));
        hashSet.add(Integer.valueOf(svb.B6));
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.v8));
        hashSet.add(Integer.valueOf(svb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackground(null);
        this.simpleActionBar.setTitlesAlpha(0.0f);
        byte b = 0;
        this.simpleActionBar.setBackButtonDrawable(new je0(false));
        this.simpleActionBar.setTitle(fg6.M0(2131744415, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 14));
        this.simpleActionBar.A().b(1, 0, fg6.M0(2131752623, null), null, 0, null).getTextView().setTextColor(svb.x0(null, svb.Di, false));
        byte b2 = 2;
        byte b3 = 3;
        c8 e = this.simpleActionBar.D().a(2, R.drawable.ic_ab_other).e(3, R.drawable.msg_delete, fg6.M0(2131752034, null));
        this.d0 = e;
        int i = svb.p7;
        e.setIconColor(svb.x0(null, i, false));
        this.d0.setTextColor(svb.x0(null, svb.q7, false));
        this.d0.i(0.12f, i);
        boolean z = j21.a;
        if (this.d0 != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) fg6.M0(2131752034, null));
            this.d0.setText(spannableStringBuilder);
        }
        this.a = new b81(this, context, b);
        gsa gsaVar = new gsa(context);
        this.c0 = gsaVar;
        gsaVar.setDebugLoggingEnabled(true);
        this.c0.setCommonInsetsManagedExternally(true);
        this.c0.setGeometry(new mhd(this));
        gsa gsaVar2 = this.c0;
        this.fragmentView = gsaVar2;
        qwb.h(svb.a7, null, gsaVar2);
        xu xuVar = new xu(b3, context, this);
        this.b = xuVar;
        xuVar.y1();
        this.b.setClipToPadding(false);
        this.b.setVerticalScrollBarEnabled(false);
        xu xuVar2 = this.b;
        gsa gsaVar3 = this.c0;
        gsaVar3.getClass();
        byte b4 = 5;
        xuVar2.setLayoutManager(new jh2((Object) gsaVar3, b4));
        this.c0.v(this.b, new j71(this, b2));
        this.b.setAdapter(this.a);
        o71 o71Var = new o71(this);
        o71Var.n(350L);
        n63 n63Var = n63.h;
        o71Var.o(n63Var);
        o71Var.C = false;
        o71Var.m = false;
        this.b.setItemAnimator(o71Var);
        this.b.setOnItemClickListener(new j71(this, b3));
        byte b5 = 11;
        this.b.j(new y(this, b5));
        View view = new View(context);
        this.P = view;
        gsaVar2.addView(view, n0f.e(-1, 0, 48));
        this.T = new in0(0, new j71(this, (byte) 4), n63Var, 380L, false);
        this.U = new in0(1, new j71(this, b4), n63Var, 380L, false);
        z0();
        getBaseSimpleGlass().j(gsaVar2, this.b, this.simpleActionBar, this.resourceProvider);
        p71 p71Var = new p71(this, context, this, this.glassEngine, this.c0);
        this.N = p71Var;
        p71Var.E = true;
        FrameLayout frameLayout = p71Var.c;
        ul.D2(frameLayout);
        frameLayout.setTranslationY(0.0f);
        this.O = frameLayout;
        lm0 c = getBaseSimpleGlass().c.c(this.O, null, false);
        c.q(c2e.l(this.resourceProvider));
        c.r(ul.M(9.66f));
        c.s(ul.M(18.0f));
        frameLayout.setBackground(c);
        gsa gsaVar4 = this.c0;
        p71 p71Var2 = this.N;
        tqc viewPager = p71Var2.getViewPager();
        p71 p71Var3 = this.N;
        Objects.requireNonNull(p71Var3);
        gsaVar4.y(p71Var2, viewPager, new wh0(p71Var3, (byte) 21));
        this.c0.z(this.O);
        this.O.setLayoutParams(n0f.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        this.simpleActionBar.bringToFront();
        this.O.bringToFront();
        this.N.setDelegate(new bu9(this, b5));
        this.N.setCacheModel(this.e0);
        getBaseSimpleGlass().o = new gh0(this, new wh0(gsaVar2, (byte) 20), b3);
        this.P.setBackground(getBaseSimpleGlass().b(this.P));
        this.simpleActionBar.setBackground(null);
        u0(this.Q, this.R);
        return this.fragmentView;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.Q4) {
            try {
                wd wdVar = this.c;
                if (wdVar != null) {
                    wdVar.dismiss();
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
            this.c = null;
            if (this.a != null) {
                this.e = gk7.a0(this.currentAccount).S();
                if (this.d0 != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) fg6.M0(2131752034, null));
                    this.d0.setText(spannableStringBuilder);
                }
                A0(true);
            }
        }
    }

    public final void f0(x71 x71Var, r75[] r75VarArr, h81 h81Var) {
        y71 y71Var;
        HashSet hashSet;
        long j;
        long j2;
        r75 r75Var;
        wd wdVar = new wd(3, null, getParentActivity());
        wdVar.j0 = false;
        wdVar.t(500L);
        HashSet hashSet2 = new HashSet();
        long j3 = this.H;
        int i = 0;
        while (i < 8) {
            if ((r75VarArr == null || ((r75Var = r75VarArr[i]) != null && r75Var.b)) && (y71Var = (y71) x71Var.d.get(i)) != null) {
                hashSet2.addAll(y71Var.b);
                hashSet = hashSet2;
                long j4 = x71Var.c;
                long j5 = y71Var.a;
                x71Var.c = j4 - j5;
                this.H -= j5;
                this.J += j5;
                x71Var.d.delete(i);
                if (i == 0) {
                    this.y -= y71Var.a;
                } else if (i == 1) {
                    this.E -= y71Var.a;
                } else if (i == 2) {
                    this.r -= y71Var.a;
                } else if (i == 3) {
                    this.x -= y71Var.a;
                } else if (i == 4) {
                    this.s -= y71Var.a;
                } else if (i == 5) {
                    this.G -= y71Var.a;
                } else {
                    char c = 7;
                    if (i == 7) {
                        int i2 = 0;
                        while (i2 < y71Var.b.size()) {
                            g81 g81Var = (g81) y71Var.b.get(i2);
                            String absolutePath = ((g81) y71Var.b.get(i2)).a.getAbsolutePath();
                            char c2 = t0(6, absolutePath) ? c : (t0(0, absolutePath) || t0(100, absolutePath)) ? (char) 0 : (t0(2, absolutePath) || t0(101, absolutePath)) ? (char) 1 : (char) 6;
                            int i3 = i2;
                            if (c2 == c) {
                                j2 = j3;
                                this.w -= g81Var.c;
                            } else {
                                j2 = j3;
                                if (c2 == 0) {
                                    this.y -= g81Var.c;
                                } else if (c2 == 1) {
                                    this.E -= g81Var.c;
                                } else {
                                    this.f -= g81Var.c;
                                }
                            }
                            i2 = i3 + 1;
                            j3 = j2;
                            c = 7;
                        }
                    } else {
                        j = j3;
                        this.f -= y71Var.a;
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
        if (x71Var.d.size() == 0) {
            this.e0.b.remove(x71Var);
        }
        A0(true);
        if (h81Var != null) {
            Iterator it = h81Var.j.iterator();
            while (it.hasNext()) {
                g81 g81Var2 = (g81) it.next();
                HashSet hashSet4 = hashSet3;
                if (!hashSet4.contains(g81Var2)) {
                    long j7 = this.H;
                    long j8 = g81Var2.c;
                    this.H = j7 - j8;
                    this.J += j8;
                    hashSet4.add(g81Var2);
                    x71Var.b(g81Var2);
                    byte b = g81Var2.d;
                    if (b == 0) {
                        this.y -= g81Var2.c;
                    } else if (b == 1) {
                        this.E -= g81Var2.c;
                    } else if (b == 2) {
                        this.r -= g81Var2.c;
                    } else if (b == 3) {
                        this.x -= g81Var2.c;
                    } else if (b == 4) {
                        this.s -= g81Var2.c;
                    }
                }
                hashSet3 = hashSet4;
            }
        }
        HashSet hashSet5 = hashSet3;
        Iterator it2 = hashSet5.iterator();
        while (it2.hasNext()) {
            g81 g81Var3 = (g81) it2.next();
            h81 h81Var2 = this.e0;
            if (h81Var2.j.remove(g81Var3)) {
                h81Var2.k -= g81Var3.c;
            }
            ArrayList e = h81Var2.e(g81Var3.d);
            if (e != null) {
                e.remove(g81Var3);
            }
        }
        z31 Q = h41.b0(this).Q(R.raw.ic_delete, 36, fg6.a0(null, null, 2131752619, ul.j0(j6 - this.H, false, false)));
        Q.s = false;
        Q.j();
        ArrayList arrayList = new ArrayList(hashSet5);
        pf4 pf4Var = getFileLoader().d;
        pf4Var.getClass();
        pf4Var.i(new h24(pf4Var, arrayList, (byte) 23));
        getFileLoader().c();
        getFileLoader().getClass();
        df4.K.b(new xv0(this, arrayList, wdVar, (byte) 9));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g0(p pVar, t71 t71Var) {
        boolean[] zArr;
        int i;
        int i2;
        int i3;
        m71 m71Var;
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
        m71 m71Var2 = new m71(pVar, iArr, i10, b);
        nc7 nc7Var = new nc7((Object) pVar, (Object) iArr, i10, currentTimeMillis, (byte) 4);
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
                    m71Var = m71Var2;
                    i = 7;
                    i4 = 0;
                } else if (i11 == 1) {
                    j = j2 + this.E;
                    i4 = i7;
                    i3 = i9;
                    m71Var = m71Var2;
                    i = 7;
                } else {
                    if (i11 == i7) {
                        j = j2 + this.r;
                        i4 = i8;
                        i3 = i9;
                        m71Var = m71Var2;
                        i = 7;
                        i2 = 9;
                        i9 = 1;
                    } else {
                        if (i11 == i8) {
                            j = j2 + this.x;
                            i4 = i8;
                            i3 = i9;
                            m71Var = m71Var2;
                            i = 7;
                            i9 = i7;
                        } else if (i11 == i9) {
                            j = j2 + this.s;
                            i3 = i9;
                            m71Var = m71Var2;
                            i = 7;
                            i2 = 9;
                            i9 = 0;
                            i4 = 1;
                        } else if (i11 == 5) {
                            j = j2 + this.w;
                            i3 = i9;
                            m71Var = m71Var2;
                            i = 7;
                            i4 = 6;
                        } else if (i11 == 6) {
                            j = j2 + this.G;
                            i3 = i9;
                            m71Var = m71Var2;
                            i = 7;
                            i4 = 100;
                        } else {
                            i = 7;
                            if (i11 == 7) {
                                j = j2 + this.f;
                                i4 = i9;
                                i3 = i4;
                                m71Var = m71Var2;
                                i2 = 9;
                                i9 = 5;
                            } else if (i11 == 8) {
                                j = j2 + this.n;
                                i4 = i9;
                                i3 = i4;
                                m71Var = m71Var2;
                            } else {
                                i2 = 9;
                                i3 = i9;
                                m71Var = m71Var2;
                                if (i11 == 9) {
                                    i9 = 1;
                                    j = j2 + this.F;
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
                        m71Var2 = m71Var;
                    } else {
                        if (i11 == i) {
                            try {
                                file = new File(a.h(), "rasterized/wallpaper");
                                file.mkdirs();
                            } catch (Exception e) {
                                try {
                                    if4.g(e, true);
                                    file = null;
                                } catch (Exception e2) {
                                    if4.g(e2, true);
                                }
                            }
                            e0(file.getAbsolutePath(), 0, null, null);
                        }
                        File P0 = i11 == i2 ? ul.P0() : i4 == 100 ? new File(df4.k(i3), "acache") : df4.k(i4);
                        if (P0 != null) {
                            m71Var2 = m71Var;
                            e0(P0.getAbsolutePath(), i9, null, m71Var2);
                        } else {
                            m71Var2 = m71Var;
                        }
                        iArr[0] = iArr[0] + 1;
                        nc7Var.run();
                        if (i4 == 100) {
                            File k = df4.k(i3);
                            if (k != null) {
                                e0(k.getAbsolutePath(), 3, null, m71Var2);
                            }
                            iArr[0] = iArr[0] + 1;
                            nc7Var.run();
                        }
                        if (i4 == 0) {
                            i5 = 100;
                        } else if (i4 == 2) {
                            i5 = 101;
                        } else {
                            c = 0;
                            i6 = 101;
                            if (i4 == 3) {
                                File k2 = df4.k(5);
                                if (k2 != null) {
                                    e0(k2.getAbsolutePath(), i9, null, m71Var2);
                                }
                                iArr[c] = iArr[c] + 1;
                                nc7Var.run();
                            }
                            if (i11 != i2) {
                                this.F = n0(ul.P0(), 1);
                            } else {
                                if (i4 == i3) {
                                    this.f = n0(df4.k(i3), 5);
                                    this.n = n0(df4.k(i3), i3);
                                } else {
                                    if (i4 == 1) {
                                        this.s = n0(df4.k(1), i9);
                                    } else if (i4 == 6) {
                                        this.w = n0(df4.k(6), i9);
                                    } else if (i4 == 3) {
                                        if (i9 == 1) {
                                            long n0 = n0(df4.k(3), i9);
                                            this.r = n0;
                                            this.r = n0(df4.k(5), i9) + n0;
                                        } else {
                                            long n02 = n0(df4.k(3), i9);
                                            this.x = n02;
                                            this.x = n0(df4.k(5), i9) + n02;
                                        }
                                    } else if (i4 == 0) {
                                        long n03 = n0(df4.k(0), i9);
                                        this.y = n03;
                                        this.y = n0(df4.k(100), i9) + n03;
                                    } else if (i4 == 2) {
                                        long n04 = n0(df4.k(2), i9);
                                        this.E = n04;
                                        this.E = n0(df4.k(i6), i9) + n04;
                                    } else if (i4 == 100) {
                                        i3 = 4;
                                        this.G = n0(new File(df4.k(4), "acache"), i9);
                                        long n05 = n0(df4.k(4), 3);
                                        this.h = n05;
                                        this.G += n05;
                                        z2 = true;
                                    }
                                    i3 = 4;
                                }
                                z2 = true;
                                j2 = j;
                                i3 = 4;
                            }
                        }
                        File k3 = df4.k(i5);
                        i6 = 101;
                        if (k3 != null) {
                            e0(k3.getAbsolutePath(), i9, null, m71Var2);
                        }
                        c = 0;
                        iArr[0] = iArr[0] + 1;
                        nc7Var.run();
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
        long j3 = this.f + this.n + this.F + this.E + this.s + this.y + this.r + this.x + this.G + this.w;
        k0 = Long.valueOf(j3);
        this.H = j3;
        j0 = System.currentTimeMillis();
        Arrays.fill(zArr2, true);
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockSizeLong = statFs.getBlockSizeLong();
        long availableBlocksLong = statFs.getAvailableBlocksLong();
        this.I = statFs.getBlockCountLong() * blockSizeLong;
        this.J = availableBlocksLong * blockSizeLong;
        if (z) {
            pf4 pf4Var = df4.H(this.currentAccount).d;
            pf4Var.f.clear();
            pf4.j.clear();
            pf4Var.i(new dy3((Object) pf4Var, (byte) 20));
        }
        df4.H(this.currentAccount).j();
        ul.e3(new n71((byte) 0, j2, (ut7) this, (Object) t71Var, z2));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        x10 x10Var = new x10(this, (byte) 1);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new swb(this.b, 16, new Class[]{iub.class, nua.class, xcb.class, vj5.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.d6));
        arrayList.add(new swb(this.b, 0, new Class[]{xcb.class}, new String[]{"paintFill"}, (Drawable[]) null, (rwb) null, svb.Ij));
        int i = svb.y6;
        arrayList.add(new swb(this.b, 0, new Class[]{xcb.class}, new String[]{"calculationgTextView"}, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, x10Var, svb.h5));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Wj));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Xj));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Yj));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Zj));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.ak));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.bk));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.ck));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.dk));
        return arrayList;
    }

    public final void h0(boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = fg6.M0(2131748515, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) fg6.M0(2131748517, null));
        spannableStringBuilder.append((CharSequence) "\n\n");
        ez6.s("LocalDatabaseClearText2", null, 2131748516, new Object[]{ul.j0(this.e, false, false)}, spannableStringBuilder);
        wdVar.U = spannableStringBuilder;
        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        alertDialog$Builder.j(fg6.M0(2131752623, null), new x51((byte) 1, this, z));
        showDialog(wdVar);
        TextView textView = (TextView) wdVar.f(-1);
        if (textView != null) {
            qwb.X(textView, svb.q7, null);
        }
    }

    public final void i0() {
        if (this.e0.j.size() == 0 || getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = fg6.M0(2131752056, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        wdVar.U = fg6.M0(2131752053, null);
        alertDialog$Builder.j(fg6.M0(2131752059, null), new j71(this, (byte) 0));
        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        showDialog(wdVar);
        TextView textView = (TextView) wdVar.f(-1);
        if (textView != null) {
            qwb.X(textView, svb.q7, null);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return !this.h0 ? super.isLightStatusBar() : ul.B(svb.x0(null, svb.a7, false)) > 0.721f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        gsa gsaVar;
        return this.N == null || motionEvent == null || (gsaVar = this.c0) == null || !gsaVar.c() || this.c0.o(motionEvent.getX(), motionEvent.getY()) || this.N.getViewPager().b == 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k0(File file, int i, LongSparseArray longSparseArray, h81 h81Var) {
        File[] listFiles;
        if (file == null || (listFiles = file.listFiles()) == null) {
            return;
        }
        for (File file2 : listFiles) {
            if (i0) {
                return;
            }
            if (file2.isDirectory()) {
                k0(file2, i, longSparseArray, h81Var);
            } else if (!file2.getName().equals(".nomedia")) {
                of4 f = getFileLoader().d.f(file2, null);
                String lowerCase = file2.getName().toLowerCase();
                int i2 = (lowerCase.endsWith(".mp3") || lowerCase.endsWith(".m4a")) ? 3 : i;
                g81 g81Var = new g81(file2);
                long length = file2.length();
                g81Var.c = length;
                byte b = i2;
                if (f != null) {
                    g81Var.b = f.a;
                    g81Var.g = f.b;
                    int i3 = f.c;
                    g81Var.h = i3;
                    b = i2;
                    if (i3 == 23) {
                        b = i2;
                        if (length > 0) {
                            b = 7;
                        }
                    }
                }
                g81Var.d = b;
                long j = g81Var.b;
                if (j != 0) {
                    x71 x71Var = (x71) longSparseArray.get(j, null);
                    x71 x71Var2 = x71Var;
                    if (x71Var == null) {
                        x71 x71Var3 = new x71(g81Var.b);
                        longSparseArray.put(g81Var.b, x71Var3);
                        x71Var2 = x71Var3;
                    }
                    x71Var2.a(g81Var, b);
                }
                if (b != 6) {
                    h81Var.e(b).add(g81Var);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    public final boolean o0() {
        int i;
        boolean[] zArr = this.d;
        int length = zArr.length;
        boolean[] zArr2 = new boolean[length];
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.g0;
            if (i2 >= arrayList.size()) {
                break;
            }
            z71 z71Var = (z71) arrayList.get(i2);
            if (z71Var.a == 11 && !z71Var.i && (i = z71Var.f) >= 0) {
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

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        h81 h81Var = this.e0;
        if (h81Var == null || h81Var.j.isEmpty()) {
            return super.onBackPressed(z);
        }
        if (z) {
            this.e0.d();
            p71 p71Var = this.N;
            if (p71Var != null) {
                p71Var.f(false);
                this.N.e();
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        i0 = false;
        getNotificationCenter().b(this, yt7.Q4);
        this.e = gk7.a0(this.currentAccount).S();
        Utilities.e.b(new i71(this, (byte) 2));
        this.b0 = System.currentTimeMillis();
        A0(false);
        y0();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, yt7.Q4);
        try {
            wd wdVar = this.c;
            if (wdVar != null) {
                wdVar.dismiss();
            }
        } catch (Exception unused) {
        }
        this.c = null;
        i0 = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        u0(i2, i4);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        dc0 dc0Var;
        if (i == 4) {
            for (int i2 : iArr) {
                if (i2 != 0) {
                    return;
                }
            }
            if (Build.VERSION.SDK_INT < 30 || (dc0Var = FilesMigrationService.e) == null) {
                return;
            }
            dc0Var.y0();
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
            c8 c8Var = this.d0;
            if (c8Var != null) {
                c8Var.setIconColor(svb.x0(null, svb.p7, false));
            }
            hh3 hh3Var = this.a0;
            if (hh3Var != null) {
                hh3Var.o0(svb.x0(null, svb.h5, false));
            }
            try {
                c8 c8Var2 = this.d0;
                if (c8Var2 != null) {
                    c8Var2.setTextColor(svb.x0(null, svb.q7, false));
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
        } catch (Exception e2) {
            if4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        if (f > 0.5f && !this.h0) {
            this.h0 = true;
            yt7.e().k(yt7.w4, new Object[0]);
        }
        super.onTransitionAnimationProgress(z, f);
    }

    public final void p0(wd wdVar) {
        df4.H(this.currentAccount).j();
        try {
            wdVar.dismiss();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final void q0(boolean z, long j, t71 t71Var) {
        if (z) {
            rr5.z().f();
        }
        byte b = 1;
        try {
            wd wdVar = this.c;
            if (wdVar != null) {
                wdVar.dismiss();
                this.c = null;
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
        getMediaDataController().A0.b();
        ul.f3(new bu((Object) this, j, (byte) 5), 150L);
        yw6.d0(this.currentAccount).w(true);
        pf4 pf4Var = getFileLoader().d;
        pf4Var.d();
        pf4Var.a.b(new i71(this, b));
        t71Var.run();
    }

    public final void r0(boolean z) {
        if (getParentActivity() == null) {
            return;
        }
        wd wdVar = new wd(3, null, getParentActivity());
        this.c = wdVar;
        wdVar.j0 = false;
        wdVar.t(500L);
        qh7 s1 = qh7.s1(this.currentAccount);
        s1.I1.b();
        s1.E1.b();
        s1.F1.b();
        s1.G1.b();
        s1.H1.b();
        if (z) {
            gk7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new di7(messagesStorage, (byte) 18));
        } else {
            gk7 messagesStorage2 = getMessagesStorage();
            messagesStorage2.a.b(new di7(messagesStorage2, (byte) 22));
        }
    }

    public final /* synthetic */ void s0(float f) {
        this.simpleActionBar.setTitlesAlpha(f);
        z0();
        this.fragmentView.invalidate();
    }

    public final void u0(int i, int i2) {
        this.Q = i;
        this.R = i2;
        xu xuVar = this.b;
        if (xuVar != null) {
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2;
            int y = f10.y(48.0f, i, -ul.M(8.0f));
            int y2 = f10.y(48.0f, i2, -ul.M(8.0f));
            ul.x3(xuVar, 0, y, 0, y2);
            xuVar.setPadding(0, (currentActionBarHeight + i) - y, 0, i2 - y2);
            View view = this.P;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.height = ul.M(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i;
                this.P.setLayoutParams(layoutParams);
                z0();
            }
            if (this.c0 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
                this.c0.A(-marginLayoutParams.topMargin, -marginLayoutParams.bottomMargin);
                gsa gsaVar = this.c0;
                gsaVar.C();
                gsaVar.requestLayout();
                gsaVar.invalidate();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final long v0(int i) {
        switch (i) {
            case 0:
                return this.y;
            case 1:
                return this.E;
            case 2:
                return this.r;
            case 3:
                return this.x;
            case 4:
                return this.s;
            case 5:
                return this.w;
            case 6:
                return this.G;
            case 7:
                return this.f;
            case 8:
                return this.n;
            case 9:
                return this.F;
            default:
                return 0L;
        }
    }

    public final void w0(View view) {
        int i;
        int i2;
        int i3;
        boolean o0 = o0();
        boolean[] zArr = this.d;
        ArrayList arrayList = this.g0;
        if (o0) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                z71 z71Var = (z71) arrayList.get(i4);
                if (z71Var.a != 11 || z71Var.i || (i3 = z71Var.f) < 0 || !zArr[i3]) {
                }
            }
            by0.E.a();
            if (view != null) {
                ul.C3(-3.0f, view, null);
                return;
            }
            return;
        }
        if (this.M) {
            int length = zArr.length;
            boolean[] zArr2 = new boolean[length];
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                z71 z71Var2 = (z71) arrayList.get(i5);
                if (z71Var2.a == 11 && !z71Var2.i && (i2 = z71Var2.f) >= 0) {
                    zArr2[i2] = true;
                }
            }
            for (int i6 = 0; i6 < length; i6++) {
                if (!zArr2[i6]) {
                    zArr[i6] = !o0;
                }
            }
        } else {
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                z71 z71Var3 = (z71) arrayList.get(i7);
                if (z71Var3.a == 11 && z71Var3.i && (i = z71Var3.f) >= 0) {
                    zArr[i] = !o0;
                }
            }
        }
        for (int i8 = 0; i8 < this.b.getChildCount(); i8++) {
            View childAt = this.b.getChildAt(i8);
            if (childAt instanceof ni2) {
                this.b.getClass();
                int S = RecyclerView.S(childAt);
                if (S >= 0) {
                    z71 z71Var4 = (z71) arrayList.get(S);
                    if (z71Var4.a == 11) {
                        int i9 = z71Var4.f;
                        if (i9 < 0) {
                            ((ni2) childAt).c(!o0, true);
                        } else {
                            ((ni2) childAt).c(zArr[i9], true);
                        }
                    }
                }
            }
        }
        y0();
    }

    public final void x0() {
        String G;
        int size = this.e0.j.size();
        p71 p71Var = this.N;
        boolean z = false;
        if (size <= 0) {
            p71Var.f(false);
            return;
        }
        if (p71Var != null) {
            boolean isEmpty = this.e0.l.isEmpty();
            h81 h81Var = this.e0;
            if (isEmpty) {
                G = fg6.G(h81Var.j.size(), "Files", Integer.valueOf(this.e0.j.size()));
            } else {
                ArrayList arrayList = h81Var.b;
                int size2 = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size2) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    x71 x71Var = (x71) obj;
                    if (this.e0.l.contains(Long.valueOf(x71Var.a))) {
                        i += x71Var.b;
                    }
                }
                int size3 = this.e0.j.size() - i;
                h81 h81Var2 = this.e0;
                G = size3 > 0 ? xg4.y(fg6.G(h81Var2.l.size(), "Chats", Integer.valueOf(this.e0.l.size())), ", ", fg6.G(size3, "Files", Integer.valueOf(size3))) : fg6.G(h81Var2.l.size(), "Chats", Integer.valueOf(this.e0.l.size()));
            }
            String j02 = ul.j0(this.e0.k, false, false);
            ata ataVar = this.simpleActionBar;
            boolean z2 = fg6.a0;
            ataVar.A();
            ataVar.f.c(j02, !z2 && ataVar.N() && ataVar.O, true);
            ata ataVar2 = this.simpleActionBar;
            boolean z3 = fg6.a0;
            ataVar2.A();
            if (ataVar2.h == null) {
                if (!TextUtils.isEmpty(G)) {
                    ao aoVar = new ao(ataVar2.getContext(), true, true, true);
                    ataVar2.h = aoVar;
                    aoVar.setTextSize(ul.M(14.0f));
                    ataVar2.h.setTextColor(ataVar2.q0);
                    ataVar2.h.setGravity(19);
                    ataVar2.h.setEllipsizeByGradient(true);
                    ataVar2.h.b(0.35f, 320L, n63.h);
                    ataVar2.addView(ataVar2.h, ataVar2.indexOfChild(ataVar2.b), n0f.e(-1, 18, 51));
                    ataVar2.s();
                }
                this.N.f(true);
            }
            ao aoVar2 = ataVar2.h;
            boolean z4 = (aoVar2 == null || aoVar2.getTag() == null) ? false : true;
            ataVar2.h.c(G, !z3 && ataVar2.N() && ataVar2.O, true);
            ataVar2.h.setTag(TextUtils.isEmpty(G) ? null : 1);
            ao aoVar3 = ataVar2.h;
            if (aoVar3 != null && aoVar3.getTag() != null) {
                z = true;
            }
            if (z4 != z) {
                ataVar2.requestLayout();
            }
            this.N.f(true);
        }
    }

    public final void y0() {
        a81 a81Var = this.X;
        boolean z = false;
        if (a81Var != null) {
            if (this.L) {
                a81Var.e(-1L, true, new c71[0]);
            } else if (this.H > 0) {
                c71[] c71VarArr = new c71[11];
                int i = 0;
                while (true) {
                    ArrayList arrayList = this.g0;
                    if (i >= arrayList.size()) {
                        break;
                    }
                    z71 z71Var = (z71) arrayList.get(i);
                    if (z71Var.a == 11) {
                        int i2 = z71Var.f;
                        boolean[] zArr = this.d;
                        if (i2 >= 0) {
                            long j = z71Var.g;
                            boolean z2 = zArr[i2];
                            c71 c71Var = new c71();
                            c71Var.c = j;
                            c71Var.b = z2;
                            c71VarArr[i2] = c71Var;
                        } else if (this.M) {
                            long j2 = z71Var.g;
                            boolean z3 = zArr[10];
                            c71 c71Var2 = new c71();
                            c71Var2.c = j2;
                            c71Var2.b = z3;
                            c71VarArr[10] = c71Var2;
                        }
                    }
                    i++;
                }
                if (System.currentTimeMillis() - this.b0 < 80) {
                    this.X.n.e(true, 0.0f);
                }
                this.X.e(this.H, true, c71VarArr);
            } else {
                a81Var.e(0L, true, new c71[0]);
            }
        }
        v71 v71Var = this.Z;
        if (v71Var == null || this.L) {
            return;
        }
        d81 d81Var = v71Var.d;
        boolean[] zArr2 = d81Var.d;
        long j3 = (zArr2[0] ? d81Var.y : 0L) + (zArr2[1] ? d81Var.E : 0L) + (zArr2[2] ? d81Var.r : 0L) + (zArr2[3] ? d81Var.x : 0L) + (zArr2[4] ? d81Var.s : 0L) + (zArr2[5] ? d81Var.w : 0L) + (zArr2[6] ? d81Var.G : 0L) + (zArr2[7] ? d81Var.f : 0L) + (zArr2[8] ? d81Var.n : 0L) + (zArr2[9] ? d81Var.F : 0L);
        ArrayList arrayList2 = d81Var.g0;
        int i3 = 0;
        while (true) {
            if (i3 >= arrayList2.size()) {
                z = true;
                break;
            }
            z71 z71Var2 = (z71) arrayList2.get(i3);
            if (z71Var2.a == 11) {
                int i4 = z71Var2.f;
                if (i4 < 0) {
                    i4 = zArr2.length - 1;
                }
                if (!zArr2[i4]) {
                    break;
                }
            }
            i3++;
        }
        v71Var.a(j3, z);
    }

    public final void z0() {
        View view = this.P;
        if (view == null) {
            return;
        }
        in0 in0Var = this.T;
        float f = in0Var == null ? 0.0f : in0Var.e;
        in0 in0Var2 = this.U;
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - (in0Var2 != null ? in0Var2.e : 0.0f)) * ul.M(44.0f)));
    }
}
