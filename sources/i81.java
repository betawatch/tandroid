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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class i81 extends e implements nu7 {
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
    public u71 N;
    public FrameLayout O;
    public View P;
    public int Q;
    public int R;
    public int S;
    public on0 T;
    public on0 U;
    public int[] V;
    public float[] W;
    public f81 X;
    public w71 Y;
    public a81 Z;
    public g81 a;
    public mh3 a0;
    public bv b;
    public long b0;
    public ce c;
    public vsa c0;
    public final boolean[] d;
    public c8 d0;
    public long e;
    public m81 e0;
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

    public i81() {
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

    public static void e0(xkc xkcVar) {
        Long l = k0;
        if (l != null) {
            xkcVar.a(l);
            if (System.currentTimeMillis() - j0 < 5000) {
                return;
            }
        }
        Utilities.f.b(new so0(xkcVar, (byte) 3));
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void f0(String str, int i, int[] iArr, r71 r71Var) {
        File[] listFiles;
        int k02 = k0(i, str);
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
                    if (r71Var != null) {
                        r71Var.a(Float.valueOf(i2 / k02));
                    }
                } else if (!"drafts".equals(file2.getName())) {
                    f0(ah4.p(str, "/", name), i, iArr, r71Var);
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
    public static int k0(int i, String str) {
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
                i2 = file2.isDirectory() ? i2 + k0(i, str + "/" + name) : i2 + 1;
            }
        }
        return i2;
    }

    public static String m0(float f) {
        if (f < 0.001f) {
            return String.format("<%.1f%%", Float.valueOf(0.1f));
        }
        float round = Math.round(f * 100.0f);
        return round <= 0.0f ? String.format("<%d%%", 1) : String.format("%d%%", Integer.valueOf((int) round));
    }

    public static void n0(ia2 ia2Var) {
        Long l;
        Long l2 = l0;
        if (l2 == null || (l = m0) == null) {
            Utilities.f.b(new ct0(ia2Var, (byte) 15));
        } else {
            ia2Var.a(l2, l);
        }
    }

    public static long o0(File file, int i) {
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

    public static boolean u0(int i, String str) {
        if (str == null || gf4.k(i) == null) {
            return false;
        }
        return str.contains(gf4.k(i).getAbsolutePath());
    }

    public final void A0() {
        View view = this.P;
        if (view == null) {
            return;
        }
        on0 on0Var = this.T;
        float f = on0Var == null ? 0.0f : on0Var.e;
        on0 on0Var2 = this.U;
        view.setTranslationY(((-(1.0f - f)) * a.getCurrentActionBarHeight()) - ((1.0f - (on0Var2 != null ? on0Var2.e : 0.0f)) * am.M(44.0f)));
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
    public final void B0(boolean z) {
        boolean z2;
        float[] fArr;
        g81 g81Var;
        u71 u71Var;
        vsa vsaVar;
        m81 m81Var;
        vsa vsaVar2 = this.c0;
        boolean z3 = vsaVar2 != null && vsaVar2.f0;
        boolean z4 = (!z || System.currentTimeMillis() - this.b0 >= 80) ? z : false;
        ArrayList arrayList = this.f0;
        arrayList.clear();
        ArrayList arrayList2 = this.g0;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        arrayList2.add(new e81(9, (String) null));
        arrayList2.add(new e81(10, (String) null));
        arrayList2.size();
        if (this.L) {
            arrayList2.add(new e81(12, (String) null));
            arrayList2.add(new e81(12, (String) null));
            arrayList2.add(new e81(12, (String) null));
            arrayList2.add(new e81(12, (String) null));
            arrayList2.add(new e81(12, (String) null));
        } else {
            ArrayList arrayList3 = new ArrayList();
            if (this.y > 0) {
                arrayList3.add(e81.b(0, this.y, jh6.M0(2131748490, null), jwb.ak));
            }
            if (this.E > 0) {
                arrayList3.add(e81.b(1, this.E, jh6.M0(2131748486, null), jwb.Wj));
            }
            if (this.r > 0) {
                arrayList3.add(e81.b(2, this.r, jh6.M0(2131748495, null), jwb.Xj));
            }
            if (this.x > 0) {
                arrayList3.add(e81.b(3, this.x, jh6.M0(2131748492, null), jwb.ek));
            }
            if (this.s > 0) {
                arrayList3.add(e81.b(4, this.s, jh6.M0(2131748502, null), jwb.bk));
            }
            if (this.w > 0) {
                arrayList3.add(e81.b(5, this.w, jh6.M0(2131748487, null), jwb.Yj));
            }
            if (this.G > 0) {
                arrayList3.add(e81.b(6, this.G, jh6.M0(2131748488, null), jwb.ck));
            }
            if (this.f > 0) {
                arrayList3.add(e81.b(7, this.f, jh6.M0(2131748489, null), jwb.fk));
            }
            if (this.n > 0) {
                arrayList3.add(e81.b(8, this.n, jh6.M0(2131748493, null), jwb.ek));
            }
            if (this.F > 0) {
                arrayList3.add(e81.b(9, this.F, jh6.M0(2131748494, null), jwb.Zj));
            }
            if (arrayList3.isEmpty()) {
                z2 = false;
                if (z2) {
                    arrayList2.size();
                    arrayList2.add(new e81(13, (String) null));
                    String M0 = jh6.M0(2131744390, null);
                    e81 e81Var = new e81(1);
                    e81Var.e = M0;
                    arrayList2.add(e81Var);
                }
                arrayList2.add(new e81(3, jh6.M0(2131753853, null)));
                arrayList2.add(new e81(0, 0));
                arrayList2.add(new e81(1, 0));
                arrayList2.add(new e81(2, 0));
                arrayList2.add(new e81(3, 0));
                String M02 = jh6.M0(2131748788, null);
                e81 e81Var2 = new e81(1);
                e81Var2.e = M02;
                arrayList2.add(e81Var2);
                if (this.I > 0) {
                    arrayList2.add(new e81(3, jh6.M0(2131748397, null)));
                    arrayList2.add(new e81(14));
                    String M03 = jh6.M0(2131748396, null);
                    e81 e81Var3 = new e81(1);
                    e81Var3.e = M03;
                    arrayList2.add(e81Var3);
                }
                this.S = -1;
                if (z2 && (m81Var = this.e0) != null && !m81Var.h()) {
                    this.S = arrayList2.size();
                    arrayList2.add(new e81(8, (String) null));
                }
                g81Var = this.a;
                if (g81Var != null) {
                    if (z4) {
                        g81Var.E(arrayList, arrayList2);
                    } else {
                        g81Var.f();
                    }
                }
                u71Var = this.N;
                if (u71Var != null) {
                    u71Var.d();
                }
                vsaVar = this.c0;
                if (vsaVar == null) {
                    if (z3 && this.S != -1) {
                        vsaVar.a();
                    }
                    vsa vsaVar3 = this.c0;
                    vsaVar3.C();
                    vsaVar3.requestLayout();
                    vsaVar3.invalidate();
                    return;
                }
                return;
            }
            Collections.sort(arrayList3, new va((byte) 13));
            ((e81) arrayList3.get(arrayList3.size() - 1)).j = true;
            if (this.W == null) {
                this.W = new float[11];
            }
            int i = 0;
            while (true) {
                fArr = this.W;
                if (i >= fArr.length) {
                    break;
                }
                fArr[i] = w0(i);
                i++;
            }
            int[] iArr = this.V;
            if (iArr == null) {
                iArr = new int[11];
                this.V = iArr;
            }
            am.d3(fArr, iArr);
            if (arrayList3.size() > 5) {
                arrayList2.addAll(arrayList3.subList(0, 4));
                long j = 0;
                int i2 = 0;
                for (int i3 = 4; i3 < arrayList3.size(); i3++) {
                    ((e81) arrayList3.get(i3)).i = true;
                    j += ((e81) arrayList3.get(i3)).g;
                    i2 += this.V[((e81) arrayList3.get(i3)).f];
                }
                this.V[10] = i2;
                arrayList2.add(e81.b(-1, j, jh6.M0(2131748491, null), jwb.Zj));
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
        arrayList2.add(new e81(3, jh6.M0(2131753853, null)));
        arrayList2.add(new e81(0, 0));
        arrayList2.add(new e81(1, 0));
        arrayList2.add(new e81(2, 0));
        arrayList2.add(new e81(3, 0));
        String M022 = jh6.M0(2131748788, null);
        e81 e81Var22 = new e81(1);
        e81Var22.e = M022;
        arrayList2.add(e81Var22);
        if (this.I > 0) {
        }
        this.S = -1;
        if (z2) {
            this.S = arrayList2.size();
            arrayList2.add(new e81(8, (String) null));
        }
        g81Var = this.a;
        if (g81Var != null) {
        }
        u71Var = this.N;
        if (u71Var != null) {
        }
        vsaVar = this.c0;
        if (vsaVar == null) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.d7));
        hashSet.add(Integer.valueOf(jwb.I6));
        hashSet.add(Integer.valueOf(jwb.N6));
        hashSet.add(Integer.valueOf(jwb.M6));
        hashSet.add(Integer.valueOf(jwb.Kj));
        hashSet.add(Integer.valueOf(jwb.L6));
        hashSet.add(Integer.valueOf(jwb.B6));
        hashSet.add(Integer.valueOf(jwb.t8));
        hashSet.add(Integer.valueOf(jwb.A8));
        hashSet.add(Integer.valueOf(jwb.v8));
        hashSet.add(Integer.valueOf(jwb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackground(null);
        this.simpleActionBar.setTitlesAlpha(0.0f);
        byte b = 0;
        this.simpleActionBar.setBackButtonDrawable(new oe0(false));
        this.simpleActionBar.setTitle(jh6.M0(2131744392, null));
        byte b2 = 15;
        this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, b2));
        this.simpleActionBar.A().b(1, 0, jh6.M0(2131752624, null), null, 0, null).getTextView().setTextColor(jwb.x0(null, jwb.Di, false));
        byte b3 = 2;
        byte b4 = 3;
        c8 e = this.simpleActionBar.D().a(2, R.drawable.ic_ab_other).e(3, R.drawable.msg_delete, jh6.M0(2131752035, null));
        this.d0 = e;
        int i = jwb.p7;
        e.setIconColor(jwb.x0(null, i, false));
        this.d0.setTextColor(jwb.x0(null, jwb.q7, false));
        this.d0.i(0.12f, i);
        boolean z = o21.a;
        if (this.d0 != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) jh6.M0(2131752035, null));
            this.d0.setText(spannableStringBuilder);
        }
        this.a = new g81(this, context, b);
        vsa vsaVar = new vsa(context);
        this.c0 = vsaVar;
        vsaVar.setDebugLoggingEnabled(true);
        this.c0.setCommonInsetsManagedExternally(true);
        this.c0.setGeometry(new ou9(this, b2));
        vsa vsaVar2 = this.c0;
        this.fragmentView = vsaVar2;
        hxb.h(jwb.a7, null, vsaVar2);
        bv bvVar = new bv(b4, context, this);
        this.b = bvVar;
        bvVar.y1();
        this.b.setClipToPadding(false);
        this.b.setVerticalScrollBarEnabled(false);
        bv bvVar2 = this.b;
        vsa vsaVar3 = this.c0;
        vsaVar3.getClass();
        byte b5 = 5;
        bvVar2.setLayoutManager(new mh2((Object) vsaVar3, b5));
        this.c0.v(this.b, new o71(this, b3));
        this.b.setAdapter(this.a);
        t71 t71Var = new t71(this);
        t71Var.n(350L);
        r63 r63Var = r63.h;
        t71Var.o(r63Var);
        t71Var.C = false;
        t71Var.m = false;
        this.b.setItemAnimator(t71Var);
        this.b.setOnItemClickListener(new o71(this, b4));
        this.b.j(new y(this, (byte) 11));
        View view = new View(context);
        this.P = view;
        vsaVar2.addView(view, b1f.e(-1, 0, 48));
        this.T = new on0(0, new o71(this, (byte) 4), r63Var, 380L, false);
        this.U = new on0(1, new o71(this, b5), r63Var, 380L, false);
        A0();
        getBaseSimpleGlass().j(vsaVar2, this.b, this.simpleActionBar, this.resourceProvider);
        u71 u71Var = new u71(this, context, this, this.glassEngine, this.c0);
        this.N = u71Var;
        u71Var.E = true;
        FrameLayout frameLayout = u71Var.c;
        am.E2(frameLayout);
        frameLayout.setTranslationY(0.0f);
        this.O = frameLayout;
        rm0 c = getBaseSimpleGlass().c.c(this.O, null, false);
        c.q(o2e.l(this.resourceProvider));
        c.r(am.M(9.66f));
        c.s(am.M(18.0f));
        frameLayout.setBackground(c);
        vsa vsaVar4 = this.c0;
        u71 u71Var2 = this.N;
        crc viewPager = u71Var2.getViewPager();
        u71 u71Var3 = this.N;
        Objects.requireNonNull(u71Var3);
        vsaVar4.y(u71Var2, viewPager, new mh0(u71Var3, (byte) 22));
        this.c0.z(this.O);
        this.O.setLayoutParams(b1f.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        this.simpleActionBar.bringToFront();
        this.O.bringToFront();
        this.N.setDelegate(new a55(this));
        this.N.setCacheModel(this.e0);
        getBaseSimpleGlass().p = new nh0(this, new mh0(vsaVar2, (byte) 21), b4);
        this.P.setBackground(getBaseSimpleGlass().b(this.P));
        this.simpleActionBar.setBackground(null);
        v0(this.Q, this.R);
        return this.fragmentView;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.Q4) {
            try {
                ce ceVar = this.c;
                if (ceVar != null) {
                    ceVar.dismiss();
                }
            } catch (Exception e) {
                lf4.g(e, true);
            }
            this.c = null;
            if (this.a != null) {
                this.e = zk7.a0(this.currentAccount).S();
                if (this.d0 != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) jh6.M0(2131752035, null));
                    this.d0.setText(spannableStringBuilder);
                }
                B0(true);
            }
        }
    }

    public final void g0(c81 c81Var, v85[] v85VarArr, m81 m81Var) {
        byte b;
        d81 d81Var;
        HashSet hashSet;
        long j;
        long j2;
        v85 v85Var;
        ce ceVar = new ce(3, null, getParentActivity());
        ceVar.j0 = false;
        ceVar.r(500L);
        HashSet hashSet2 = new HashSet();
        long j3 = this.H;
        int i = 0;
        while (true) {
            b = 8;
            if (i >= 8) {
                break;
            }
            if ((v85VarArr == null || ((v85Var = v85VarArr[i]) != null && v85Var.b)) && (d81Var = (d81) c81Var.d.get(i)) != null) {
                hashSet2.addAll(d81Var.b);
                hashSet = hashSet2;
                long j4 = c81Var.c;
                long j5 = d81Var.a;
                c81Var.c = j4 - j5;
                this.H -= j5;
                this.J += j5;
                c81Var.d.delete(i);
                if (i == 0) {
                    this.y -= d81Var.a;
                } else if (i == 1) {
                    this.E -= d81Var.a;
                } else if (i == 2) {
                    this.r -= d81Var.a;
                } else if (i == 3) {
                    this.x -= d81Var.a;
                } else if (i == 4) {
                    this.s -= d81Var.a;
                } else if (i == 5) {
                    this.G -= d81Var.a;
                } else {
                    char c = 7;
                    if (i == 7) {
                        int i2 = 0;
                        while (i2 < d81Var.b.size()) {
                            l81 l81Var = (l81) d81Var.b.get(i2);
                            String absolutePath = ((l81) d81Var.b.get(i2)).a.getAbsolutePath();
                            char c2 = u0(6, absolutePath) ? c : (u0(0, absolutePath) || u0(100, absolutePath)) ? (char) 0 : (u0(2, absolutePath) || u0(101, absolutePath)) ? (char) 1 : (char) 6;
                            int i3 = i2;
                            if (c2 == c) {
                                j2 = j3;
                                this.w -= l81Var.c;
                            } else {
                                j2 = j3;
                                if (c2 == 0) {
                                    this.y -= l81Var.c;
                                } else if (c2 == 1) {
                                    this.E -= l81Var.c;
                                } else {
                                    this.f -= l81Var.c;
                                }
                            }
                            i2 = i3 + 1;
                            j3 = j2;
                            c = 7;
                        }
                    } else {
                        j = j3;
                        this.f -= d81Var.a;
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
        if (c81Var.d.size() == 0) {
            this.e0.b.remove(c81Var);
        }
        B0(true);
        if (m81Var != null) {
            Iterator it = m81Var.j.iterator();
            while (it.hasNext()) {
                l81 l81Var2 = (l81) it.next();
                HashSet hashSet4 = hashSet3;
                if (!hashSet4.contains(l81Var2)) {
                    long j7 = this.H;
                    long j8 = l81Var2.c;
                    this.H = j7 - j8;
                    this.J += j8;
                    hashSet4.add(l81Var2);
                    c81Var.b(l81Var2);
                    byte b2 = l81Var2.d;
                    if (b2 == 0) {
                        this.y -= l81Var2.c;
                    } else if (b2 == 1) {
                        this.E -= l81Var2.c;
                    } else if (b2 == 2) {
                        this.r -= l81Var2.c;
                    } else if (b2 == 3) {
                        this.x -= l81Var2.c;
                    } else if (b2 == 4) {
                        this.s -= l81Var2.c;
                    }
                }
                hashSet3 = hashSet4;
            }
        }
        HashSet hashSet5 = hashSet3;
        Iterator it2 = hashSet5.iterator();
        while (it2.hasNext()) {
            l81 l81Var3 = (l81) it2.next();
            m81 m81Var2 = this.e0;
            if (m81Var2.j.remove(l81Var3)) {
                m81Var2.k -= l81Var3.c;
            }
            ArrayList e = m81Var2.e(l81Var3.d);
            if (e != null) {
                e.remove(l81Var3);
            }
        }
        e41 Q = m41.b0(this).Q(R.raw.ic_delete, 36, jh6.a0(null, null, 2131752620, am.j0(j6 - this.H, false, false)));
        Q.s = false;
        Q.j();
        ArrayList arrayList = new ArrayList(hashSet5);
        sf4 sf4Var = getFileLoader().d;
        sf4Var.getClass();
        sf4Var.i(new g04(sf4Var, arrayList, (byte) 24));
        getFileLoader().c();
        getFileLoader().getClass();
        gf4.K.b(new xw0(this, arrayList, ceVar, b));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        b20 b20Var = new b20(this, (byte) 1);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jxb(this.b, 16, new Class[]{avb.class, eva.class, ndb.class, yk5.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.d6));
        arrayList.add(new jxb(this.b, 0, new Class[]{ndb.class}, new String[]{"paintFill"}, (Drawable[]) null, (ixb) null, jwb.Ij));
        int i = jwb.y6;
        arrayList.add(new jxb(this.b, 0, new Class[]{ndb.class}, new String[]{"calculationgTextView"}, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, jwb.h5));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Wj));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Xj));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Yj));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Zj));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.ak));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.bk));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.ck));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.dk));
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h0(p pVar, y71 y71Var) {
        boolean[] zArr;
        int i;
        int i2;
        int i3;
        r71 r71Var;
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
        r71 r71Var2 = new r71(pVar, iArr, i10, b);
        gd7 gd7Var = new gd7((Object) pVar, (Object) iArr, i10, currentTimeMillis, (byte) 4);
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
                    r71Var = r71Var2;
                    i = 7;
                    i4 = 0;
                } else if (i11 == 1) {
                    j = j2 + this.E;
                    i4 = i7;
                    i3 = i9;
                    r71Var = r71Var2;
                    i = 7;
                } else {
                    if (i11 == i7) {
                        j = j2 + this.r;
                        i4 = i8;
                        i3 = i9;
                        r71Var = r71Var2;
                        i = 7;
                        i2 = 9;
                        i9 = 1;
                    } else {
                        if (i11 == i8) {
                            j = j2 + this.x;
                            i4 = i8;
                            i3 = i9;
                            r71Var = r71Var2;
                            i = 7;
                            i9 = i7;
                        } else if (i11 == i9) {
                            j = j2 + this.s;
                            i3 = i9;
                            r71Var = r71Var2;
                            i = 7;
                            i2 = 9;
                            i9 = 0;
                            i4 = 1;
                        } else if (i11 == 5) {
                            j = j2 + this.w;
                            i3 = i9;
                            r71Var = r71Var2;
                            i = 7;
                            i4 = 6;
                        } else if (i11 == 6) {
                            j = j2 + this.G;
                            i3 = i9;
                            r71Var = r71Var2;
                            i = 7;
                            i4 = 100;
                        } else {
                            i = 7;
                            if (i11 == 7) {
                                j = j2 + this.f;
                                i4 = i9;
                                i3 = i4;
                                r71Var = r71Var2;
                                i2 = 9;
                                i9 = 5;
                            } else if (i11 == 8) {
                                j = j2 + this.n;
                                i4 = i9;
                                i3 = i4;
                                r71Var = r71Var2;
                            } else {
                                i2 = 9;
                                i3 = i9;
                                r71Var = r71Var2;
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
                        r71Var2 = r71Var;
                    } else {
                        if (i11 == i) {
                            try {
                                file = new File(org.telegram.messenger.a.h(), "rasterized/wallpaper");
                                file.mkdirs();
                            } catch (Exception e) {
                                try {
                                    lf4.g(e, true);
                                    file = null;
                                } catch (Exception e2) {
                                    lf4.g(e2, true);
                                }
                            }
                            f0(file.getAbsolutePath(), 0, null, null);
                        }
                        File Q0 = i11 == i2 ? am.Q0() : i4 == 100 ? new File(gf4.k(i3), "acache") : gf4.k(i4);
                        if (Q0 != null) {
                            r71Var2 = r71Var;
                            f0(Q0.getAbsolutePath(), i9, null, r71Var2);
                        } else {
                            r71Var2 = r71Var;
                        }
                        iArr[0] = iArr[0] + 1;
                        gd7Var.run();
                        if (i4 == 100) {
                            File k = gf4.k(i3);
                            if (k != null) {
                                f0(k.getAbsolutePath(), 3, null, r71Var2);
                            }
                            iArr[0] = iArr[0] + 1;
                            gd7Var.run();
                        }
                        if (i4 == 0) {
                            i5 = 100;
                        } else if (i4 == 2) {
                            i5 = 101;
                        } else {
                            c = 0;
                            i6 = 101;
                            if (i4 == 3) {
                                File k2 = gf4.k(5);
                                if (k2 != null) {
                                    f0(k2.getAbsolutePath(), i9, null, r71Var2);
                                }
                                iArr[c] = iArr[c] + 1;
                                gd7Var.run();
                            }
                            if (i11 != i2) {
                                this.F = o0(am.Q0(), 1);
                            } else {
                                if (i4 == i3) {
                                    this.f = o0(gf4.k(i3), 5);
                                    this.n = o0(gf4.k(i3), i3);
                                } else {
                                    if (i4 == 1) {
                                        this.s = o0(gf4.k(1), i9);
                                    } else if (i4 == 6) {
                                        this.w = o0(gf4.k(6), i9);
                                    } else if (i4 == 3) {
                                        if (i9 == 1) {
                                            long o0 = o0(gf4.k(3), i9);
                                            this.r = o0;
                                            this.r = o0(gf4.k(5), i9) + o0;
                                        } else {
                                            long o02 = o0(gf4.k(3), i9);
                                            this.x = o02;
                                            this.x = o0(gf4.k(5), i9) + o02;
                                        }
                                    } else if (i4 == 0) {
                                        long o03 = o0(gf4.k(0), i9);
                                        this.y = o03;
                                        this.y = o0(gf4.k(100), i9) + o03;
                                    } else if (i4 == 2) {
                                        long o04 = o0(gf4.k(2), i9);
                                        this.E = o04;
                                        this.E = o0(gf4.k(i6), i9) + o04;
                                    } else if (i4 == 100) {
                                        i3 = 4;
                                        this.G = o0(new File(gf4.k(4), "acache"), i9);
                                        long o05 = o0(gf4.k(4), 3);
                                        this.h = o05;
                                        this.G += o05;
                                        z2 = true;
                                    }
                                    i3 = 4;
                                }
                                z2 = true;
                                j2 = j;
                                i3 = 4;
                            }
                        }
                        File k3 = gf4.k(i5);
                        i6 = 101;
                        if (k3 != null) {
                            f0(k3.getAbsolutePath(), i9, null, r71Var2);
                        }
                        c = 0;
                        iArr[0] = iArr[0] + 1;
                        gd7Var.run();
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
            sf4 sf4Var = gf4.H(this.currentAccount).d;
            sf4Var.f.clear();
            sf4.j.clear();
            sf4Var.i(new fy3((Object) sf4Var, (byte) 20));
        }
        gf4.H(this.currentAccount).j();
        am.f3(new s71((byte) 0, j2, (nu7) this, (Object) y71Var, z2));
    }

    public final void i0(boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = jh6.M0(2131748498, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) jh6.M0(2131748500, null));
        spannableStringBuilder.append((CharSequence) "\n\n");
        xz6.s("LocalDatabaseClearText2", null, 2131748499, new Object[]{am.j0(this.e, false, false)}, spannableStringBuilder);
        ceVar.U = spannableStringBuilder;
        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        alertDialog$Builder.j(jh6.M0(2131752624, null), new c61((byte) 1, this, z));
        showDialog(ceVar);
        TextView textView = (TextView) ceVar.d(-1);
        if (textView != null) {
            hxb.X(textView, jwb.q7, null);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return !this.h0 ? super.isLightStatusBar() : am.B(jwb.x0(null, jwb.a7, false)) > 0.721f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        vsa vsaVar;
        return this.N == null || motionEvent == null || (vsaVar = this.c0) == null || !vsaVar.c() || this.c0.o(motionEvent.getX(), motionEvent.getY()) || this.N.getViewPager().b == 0;
    }

    public final void j0() {
        if (this.e0.j.size() == 0 || getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = jh6.M0(2131752057, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = jh6.M0(2131752054, null);
        alertDialog$Builder.j(jh6.M0(2131752060, null), new o71(this, (byte) 0));
        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        showDialog(ceVar);
        TextView textView = (TextView) ceVar.d(-1);
        if (textView != null) {
            hxb.X(textView, jwb.q7, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l0(File file, int i, LongSparseArray longSparseArray, m81 m81Var) {
        File[] listFiles;
        if (file == null || (listFiles = file.listFiles()) == null) {
            return;
        }
        for (File file2 : listFiles) {
            if (i0) {
                return;
            }
            if (file2.isDirectory()) {
                l0(file2, i, longSparseArray, m81Var);
            } else if (!file2.getName().equals(".nomedia")) {
                rf4 f = getFileLoader().d.f(file2, null);
                String lowerCase = file2.getName().toLowerCase();
                int i2 = (lowerCase.endsWith(".mp3") || lowerCase.endsWith(".m4a")) ? 3 : i;
                l81 l81Var = new l81(file2);
                long length = file2.length();
                l81Var.c = length;
                byte b = i2;
                if (f != null) {
                    l81Var.b = f.a;
                    l81Var.g = f.b;
                    int i3 = f.c;
                    l81Var.h = i3;
                    b = i2;
                    if (i3 == 23) {
                        b = i2;
                        if (length > 0) {
                            b = 7;
                        }
                    }
                }
                l81Var.d = b;
                long j = l81Var.b;
                if (j != 0) {
                    c81 c81Var = (c81) longSparseArray.get(j, null);
                    c81 c81Var2 = c81Var;
                    if (c81Var == null) {
                        c81 c81Var3 = new c81(l81Var.b);
                        longSparseArray.put(l81Var.b, c81Var3);
                        c81Var2 = c81Var3;
                    }
                    c81Var2.a(l81Var, b);
                }
                if (b != 6) {
                    m81Var.e(b).add(l81Var);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        m81 m81Var = this.e0;
        if (m81Var == null || m81Var.j.isEmpty()) {
            return super.onBackPressed(z);
        }
        if (z) {
            this.e0.d();
            u71 u71Var = this.N;
            if (u71Var != null) {
                u71Var.f(false);
                this.N.e();
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        i0 = false;
        getNotificationCenter().b(this, ru7.Q4);
        this.e = zk7.a0(this.currentAccount).S();
        Utilities.e.b(new n71(this, (byte) 2));
        this.b0 = System.currentTimeMillis();
        B0(false);
        z0();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ru7.Q4);
        try {
            ce ceVar = this.c;
            if (ceVar != null) {
                ceVar.dismiss();
            }
        } catch (Exception unused) {
        }
        this.c = null;
        i0 = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        v0(i2, i4);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        jc0 jc0Var;
        if (i == 4) {
            for (int i2 : iArr) {
                if (i2 != 0) {
                    return;
                }
            }
            if (Build.VERSION.SDK_INT < 30 || (jc0Var = FilesMigrationService.e) == null) {
                return;
            }
            jc0Var.y0();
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
                c8Var.setIconColor(jwb.x0(null, jwb.p7, false));
            }
            mh3 mh3Var = this.a0;
            if (mh3Var != null) {
                mh3Var.o0(jwb.x0(null, jwb.h5, false));
            }
            try {
                c8 c8Var2 = this.d0;
                if (c8Var2 != null) {
                    c8Var2.setTextColor(jwb.x0(null, jwb.q7, false));
                }
            } catch (Exception e) {
                lf4.g(e, true);
            }
        } catch (Exception e2) {
            lf4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        if (f > 0.5f && !this.h0) {
            this.h0 = true;
            ru7.e().k(ru7.w4, new Object[0]);
        }
        super.onTransitionAnimationProgress(z, f);
    }

    public final boolean p0() {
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
            e81 e81Var = (e81) arrayList.get(i2);
            if (e81Var.a == 11 && !e81Var.i && (i = e81Var.f) >= 0) {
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

    public final void q0(ce ceVar) {
        gf4.H(this.currentAccount).j();
        try {
            ceVar.dismiss();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final void r0(boolean z, long j, y71 y71Var) {
        if (z) {
            us5.z().f();
        }
        byte b = 1;
        try {
            ce ceVar = this.c;
            if (ceVar != null) {
                ceVar.dismiss();
                this.c = null;
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
        getMediaDataController().A0.b();
        am.g3(new gu((Object) this, j, (byte) 5), 150L);
        rx6.d0(this.currentAccount).w(true);
        sf4 sf4Var = getFileLoader().d;
        sf4Var.d();
        sf4Var.a.b(new n71(this, b));
        y71Var.run();
    }

    public final void s0(boolean z) {
        if (getParentActivity() == null) {
            return;
        }
        ce ceVar = new ce(3, null, getParentActivity());
        this.c = ceVar;
        ceVar.j0 = false;
        ceVar.r(500L);
        li7 s1 = li7.s1(this.currentAccount);
        s1.I1.b();
        s1.E1.b();
        s1.F1.b();
        s1.G1.b();
        s1.H1.b();
        if (z) {
            zk7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new xi7(messagesStorage, (byte) 18));
        } else {
            zk7 messagesStorage2 = getMessagesStorage();
            messagesStorage2.a.b(new xi7(messagesStorage2, (byte) 22));
        }
    }

    public final /* synthetic */ void t0(float f) {
        this.simpleActionBar.setTitlesAlpha(f);
        A0();
        this.fragmentView.invalidate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(int i, int i2) {
        this.Q = i;
        this.R = i2;
        bv bvVar = this.b;
        if (bvVar != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight() / 2;
            int y = j10.y(48.0f, i, -am.M(8.0f));
            int y2 = j10.y(48.0f, i2, -am.M(8.0f));
            am.y3(bvVar, 0, y, 0, y2);
            bvVar.setPadding(0, (currentActionBarHeight + i) - y, 0, i2 - y2);
            View view = this.P;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.height = am.M(44.0f) + a.getCurrentActionBarHeight() + i;
                this.P.setLayoutParams(layoutParams);
                A0();
            }
            if (this.c0 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
                this.c0.A(-marginLayoutParams.topMargin, -marginLayoutParams.bottomMargin);
                vsa vsaVar = this.c0;
                vsaVar.C();
                vsaVar.requestLayout();
                vsaVar.invalidate();
            }
        }
    }

    public final long w0(int i) {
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

    public final void x0(View view) {
        int i;
        int i2;
        int i3;
        boolean p0 = p0();
        boolean[] zArr = this.d;
        ArrayList arrayList = this.g0;
        if (p0) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                e81 e81Var = (e81) arrayList.get(i4);
                if (e81Var.a != 11 || e81Var.i || (i3 = e81Var.f) < 0 || !zArr[i3]) {
                }
            }
            gy0.E.a();
            if (view != null) {
                am.D3(-3.0f, view, null);
                return;
            }
            return;
        }
        if (this.M) {
            int length = zArr.length;
            boolean[] zArr2 = new boolean[length];
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                e81 e81Var2 = (e81) arrayList.get(i5);
                if (e81Var2.a == 11 && !e81Var2.i && (i2 = e81Var2.f) >= 0) {
                    zArr2[i2] = true;
                }
            }
            for (int i6 = 0; i6 < length; i6++) {
                if (!zArr2[i6]) {
                    zArr[i6] = !p0;
                }
            }
        } else {
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                e81 e81Var3 = (e81) arrayList.get(i7);
                if (e81Var3.a == 11 && e81Var3.i && (i = e81Var3.f) >= 0) {
                    zArr[i] = !p0;
                }
            }
        }
        for (int i8 = 0; i8 < this.b.getChildCount(); i8++) {
            View childAt = this.b.getChildAt(i8);
            if (childAt instanceof ri2) {
                this.b.getClass();
                int S = RecyclerView.S(childAt);
                if (S >= 0) {
                    e81 e81Var4 = (e81) arrayList.get(S);
                    if (e81Var4.a == 11) {
                        int i9 = e81Var4.f;
                        if (i9 < 0) {
                            ((ri2) childAt).c(!p0, true);
                        } else {
                            ((ri2) childAt).c(zArr[i9], true);
                        }
                    }
                }
            }
        }
        z0();
    }

    public final void y0() {
        String G;
        int size = this.e0.j.size();
        u71 u71Var = this.N;
        boolean z = false;
        if (size <= 0) {
            u71Var.f(false);
            return;
        }
        if (u71Var != null) {
            boolean isEmpty = this.e0.l.isEmpty();
            m81 m81Var = this.e0;
            if (isEmpty) {
                G = jh6.G(m81Var.j.size(), "Files", Integer.valueOf(this.e0.j.size()));
            } else {
                ArrayList arrayList = m81Var.b;
                int size2 = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size2) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    c81 c81Var = (c81) obj;
                    if (this.e0.l.contains(Long.valueOf(c81Var.a))) {
                        i += c81Var.b;
                    }
                }
                int size3 = this.e0.j.size() - i;
                m81 m81Var2 = this.e0;
                G = size3 > 0 ? ah4.y(jh6.G(m81Var2.l.size(), "Chats", Integer.valueOf(this.e0.l.size())), ", ", jh6.G(size3, "Files", Integer.valueOf(size3))) : jh6.G(m81Var2.l.size(), "Chats", Integer.valueOf(this.e0.l.size()));
            }
            String j02 = am.j0(this.e0.k, false, false);
            qta qtaVar = this.simpleActionBar;
            boolean z2 = jh6.a0;
            qtaVar.A();
            qtaVar.f.c(j02, !z2 && qtaVar.N() && qtaVar.O, true);
            qta qtaVar2 = this.simpleActionBar;
            boolean z3 = jh6.a0;
            qtaVar2.A();
            if (qtaVar2.h == null) {
                if (!TextUtils.isEmpty(G)) {
                    io ioVar = new io(qtaVar2.getContext(), true, true, true);
                    qtaVar2.h = ioVar;
                    ioVar.setTextSize(am.M(14.0f));
                    qtaVar2.h.setTextColor(qtaVar2.q0);
                    qtaVar2.h.setGravity(19);
                    qtaVar2.h.setEllipsizeByGradient(true);
                    qtaVar2.h.b(0.35f, 320L, r63.h);
                    qtaVar2.addView(qtaVar2.h, qtaVar2.indexOfChild(qtaVar2.b), b1f.e(-1, 18, 51));
                    qtaVar2.s();
                }
                this.N.f(true);
            }
            io ioVar2 = qtaVar2.h;
            boolean z4 = (ioVar2 == null || ioVar2.getTag() == null) ? false : true;
            qtaVar2.h.c(G, !z3 && qtaVar2.N() && qtaVar2.O, true);
            qtaVar2.h.setTag(TextUtils.isEmpty(G) ? null : 1);
            io ioVar3 = qtaVar2.h;
            if (ioVar3 != null && ioVar3.getTag() != null) {
                z = true;
            }
            if (z4 != z) {
                qtaVar2.requestLayout();
            }
            this.N.f(true);
        }
    }

    public final void z0() {
        f81 f81Var = this.X;
        boolean z = false;
        if (f81Var != null) {
            if (this.L) {
                f81Var.e(-1L, true, new h71[0]);
            } else if (this.H > 0) {
                h71[] h71VarArr = new h71[11];
                int i = 0;
                while (true) {
                    ArrayList arrayList = this.g0;
                    if (i >= arrayList.size()) {
                        break;
                    }
                    e81 e81Var = (e81) arrayList.get(i);
                    if (e81Var.a == 11) {
                        int i2 = e81Var.f;
                        boolean[] zArr = this.d;
                        if (i2 >= 0) {
                            long j = e81Var.g;
                            boolean z2 = zArr[i2];
                            h71 h71Var = new h71();
                            h71Var.c = j;
                            h71Var.b = z2;
                            h71VarArr[i2] = h71Var;
                        } else if (this.M) {
                            long j2 = e81Var.g;
                            boolean z3 = zArr[10];
                            h71 h71Var2 = new h71();
                            h71Var2.c = j2;
                            h71Var2.b = z3;
                            h71VarArr[10] = h71Var2;
                        }
                    }
                    i++;
                }
                if (System.currentTimeMillis() - this.b0 < 80) {
                    this.X.n.e(true, 0.0f);
                }
                this.X.e(this.H, true, h71VarArr);
            } else {
                f81Var.e(0L, true, new h71[0]);
            }
        }
        a81 a81Var = this.Z;
        if (a81Var == null || this.L) {
            return;
        }
        i81 i81Var = a81Var.d;
        boolean[] zArr2 = i81Var.d;
        long j3 = (zArr2[0] ? i81Var.y : 0L) + (zArr2[1] ? i81Var.E : 0L) + (zArr2[2] ? i81Var.r : 0L) + (zArr2[3] ? i81Var.x : 0L) + (zArr2[4] ? i81Var.s : 0L) + (zArr2[5] ? i81Var.w : 0L) + (zArr2[6] ? i81Var.G : 0L) + (zArr2[7] ? i81Var.f : 0L) + (zArr2[8] ? i81Var.n : 0L) + (zArr2[9] ? i81Var.F : 0L);
        ArrayList arrayList2 = i81Var.g0;
        int i3 = 0;
        while (true) {
            if (i3 >= arrayList2.size()) {
                z = true;
                break;
            }
            e81 e81Var2 = (e81) arrayList2.get(i3);
            if (e81Var2.a == 11) {
                int i4 = e81Var2.f;
                if (i4 < 0) {
                    i4 = zArr2.length - 1;
                }
                if (!zArr2[i4]) {
                    break;
                }
            }
            i3++;
        }
        a81Var.a(j3, z);
    }
}
