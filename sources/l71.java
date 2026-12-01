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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class l71 extends e implements jr7 {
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
    public x61 N;
    public FrameLayout O;
    public View P;
    public int Q;
    public int R;
    public int S;
    public qm0 T;
    public qm0 U;
    public int[] V;
    public float[] W;
    public i71 X;
    public z61 Y;
    public d71 Z;
    public j71 a;
    public ig3 a0;
    public eu b;
    public long b0;
    public hd c;
    public wpa c0;
    public final boolean[] d;
    public a8 d0;
    public long e;
    public p71 e0;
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

    public l71() {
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

    public static void c0(shc shcVar) {
        Long l = k0;
        if (l != null) {
            shcVar.a(l);
            if (System.currentTimeMillis() - j0 < 5000) {
                return;
            }
        }
        Utilities.f.c(new un0(shcVar, (byte) 3));
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void d0(String str, int i, int[] iArr, u61 u61Var) {
        File[] listFiles;
        int i02 = i0(i, str);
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
                    if (u61Var != null) {
                        u61Var.a(Float.valueOf(i2 / i02));
                    }
                } else if (!"drafts".equals(file2.getName())) {
                    d0(of4.q(str, "/", name), i, iArr, u61Var);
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
    public static int i0(int i, String str) {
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
                i2 = file2.isDirectory() ? i2 + i0(i, str + "/" + name) : i2 + 1;
            }
        }
        return i2;
    }

    public static String k0(float f) {
        if (f < 0.001f) {
            return String.format("<%.1f%%", Float.valueOf(0.1f));
        }
        float round = Math.round(f * 100.0f);
        return round <= 0.0f ? String.format("<%d%%", 1) : String.format("%d%%", Integer.valueOf((int) round));
    }

    public static void l0(o92 o92Var) {
        Long l;
        Long l2 = l0;
        if (l2 == null || (l = m0) == null) {
            Utilities.f.c(new gs0(o92Var, (byte) 14));
        } else {
            o92Var.a(l2, l);
        }
    }

    public static long m0(File file, int i) {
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

    public static boolean s0(int i, String str) {
        if (str == null || vd4.k(i) == null) {
            return false;
        }
        return str.contains(vd4.k(i).getAbsolutePath());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ctb.d7));
        hashSet.add(Integer.valueOf(ctb.I6));
        hashSet.add(Integer.valueOf(ctb.N6));
        hashSet.add(Integer.valueOf(ctb.M6));
        hashSet.add(Integer.valueOf(ctb.Mj));
        hashSet.add(Integer.valueOf(ctb.L6));
        hashSet.add(Integer.valueOf(ctb.B6));
        hashSet.add(Integer.valueOf(ctb.t8));
        hashSet.add(Integer.valueOf(ctb.A8));
        hashSet.add(Integer.valueOf(ctb.v8));
        hashSet.add(Integer.valueOf(ctb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackground(null);
        this.simpleActionBar.setTitlesAlpha(0.0f);
        byte b = 0;
        this.simpleActionBar.setBackButtonDrawable(new qd0(false));
        this.simpleActionBar.setTitle(ve6.M0(2131744465, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 14));
        this.simpleActionBar.A().b(1, 0, ve6.M0(2131752622, null), null, 0, null).getTextView().setTextColor(ctb.w0(null, ctb.Fi, false));
        byte b2 = 2;
        byte b3 = 3;
        a8 e = this.simpleActionBar.F().a(2, R.drawable.ic_ab_other).e(3, R.drawable.msg_delete, ve6.M0(2131752033, null));
        this.d0 = e;
        int i = ctb.p7;
        e.setIconColor(ctb.w0(null, i, false));
        this.d0.setTextColor(ctb.w0(null, ctb.q7, false));
        this.d0.h(0.12f, i);
        boolean z = r11.a;
        if (this.d0 != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) ve6.M0(2131752033, null));
            this.d0.setText(spannableStringBuilder);
        }
        this.a = new j71(this, context, b);
        wpa wpaVar = new wpa(context);
        this.c0 = wpaVar;
        wpaVar.setDebugLoggingEnabled(true);
        this.c0.setCommonInsetsManagedExternally(true);
        this.c0.setGeometry(new tr9((Object) this, (byte) 12));
        wpa wpaVar2 = this.c0;
        this.fragmentView = wpaVar2;
        aub.h(ctb.a7, null, wpaVar2);
        eu euVar = new eu(b3, context, this);
        this.b = euVar;
        euVar.x1();
        this.b.setClipToPadding(false);
        this.b.setVerticalScrollBarEnabled(false);
        eu euVar2 = this.b;
        wpa wpaVar3 = this.c0;
        wpaVar3.getClass();
        byte b4 = 5;
        euVar2.setLayoutManager(new rg2((Object) wpaVar3, b4));
        this.c0.v(this.b, new r61(this, b2));
        this.b.setAdapter(this.a);
        w61 w61Var = new w61(this);
        w61Var.n(350L);
        q53 q53Var = q53.h;
        w61Var.o(q53Var);
        w61Var.C = false;
        w61Var.m = false;
        this.b.setItemAnimator(w61Var);
        this.b.setOnItemClickListener(new r61(this, b3));
        this.b.j(new y(this, (byte) 11));
        View view = new View(context);
        this.P = view;
        wpaVar2.addView(view, uxe.e(-1, 0, 48));
        this.T = new qm0(0, new r61(this, (byte) 4), q53Var, 380L, false);
        this.U = new qm0(1, new r61(this, b4), q53Var, 380L, false);
        y0();
        getBaseSimpleGlass().j(wpaVar2, this.b, this.simpleActionBar, this.resourceProvider);
        x61 x61Var = new x61(this, context, this, this.glassEngine, this.c0);
        this.N = x61Var;
        x61Var.E = true;
        FrameLayout frameLayout = x61Var.c;
        gl.C2(frameLayout);
        frameLayout.setTranslationY(0.0f);
        this.O = frameLayout;
        ul0 c = getBaseSimpleGlass().c.c(this.O, null, false);
        c.q(hzd.l(this.resourceProvider));
        c.r(gl.M(9.66f));
        c.s(gl.M(18.0f));
        frameLayout.setBackground(c);
        wpa wpaVar4 = this.c0;
        x61 x61Var2 = this.N;
        xnc viewPager = x61Var2.getViewPager();
        x61 x61Var3 = this.N;
        Objects.requireNonNull(x61Var3);
        wpaVar4.y(x61Var2, viewPager, new ng0(x61Var3, (byte) 22));
        this.c0.z(this.O);
        this.O.setLayoutParams(uxe.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        this.simpleActionBar.bringToFront();
        this.O.bringToFront();
        this.N.setDelegate(new m25(this));
        this.N.setCacheModel(this.e0);
        getBaseSimpleGlass().o = new og0(this, new ng0(wpaVar2, (byte) 21), b3);
        this.P.setBackground(getBaseSimpleGlass().b(this.P));
        this.simpleActionBar.setBackground(null);
        t0(this.Q, this.R);
        return this.fragmentView;
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.O4) {
            try {
                hd hdVar = this.c;
                if (hdVar != null) {
                    hdVar.dismiss();
                }
            } catch (Exception e) {
                ae4.g(e, true);
            }
            this.c = null;
            if (this.a != null) {
                this.e = vi7.a0(this.currentAccount).S();
                if (this.d0 != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) ve6.M0(2131752033, null));
                    this.d0.setText(spannableStringBuilder);
                }
                z0(true);
            }
        }
    }

    public final void e0(f71 f71Var, i65[] i65VarArr, p71 p71Var) {
        g71 g71Var;
        HashSet hashSet;
        long j;
        long j2;
        i65 i65Var;
        hd hdVar = new hd(3, null, getParentActivity());
        hdVar.j0 = false;
        hdVar.q(500L);
        HashSet hashSet2 = new HashSet();
        long j3 = this.H;
        int i = 0;
        while (i < 8) {
            if ((i65VarArr == null || ((i65Var = i65VarArr[i]) != null && i65Var.b)) && (g71Var = (g71) f71Var.d.get(i)) != null) {
                hashSet2.addAll(g71Var.b);
                hashSet = hashSet2;
                long j4 = f71Var.c;
                long j5 = g71Var.a;
                f71Var.c = j4 - j5;
                this.H -= j5;
                this.J += j5;
                f71Var.d.delete(i);
                if (i == 0) {
                    this.y -= g71Var.a;
                } else if (i == 1) {
                    this.E -= g71Var.a;
                } else if (i == 2) {
                    this.r -= g71Var.a;
                } else if (i == 3) {
                    this.x -= g71Var.a;
                } else if (i == 4) {
                    this.s -= g71Var.a;
                } else if (i == 5) {
                    this.G -= g71Var.a;
                } else {
                    char c = 7;
                    if (i == 7) {
                        int i2 = 0;
                        while (i2 < g71Var.b.size()) {
                            o71 o71Var = (o71) g71Var.b.get(i2);
                            String absolutePath = ((o71) g71Var.b.get(i2)).a.getAbsolutePath();
                            char c2 = s0(6, absolutePath) ? c : (s0(0, absolutePath) || s0(100, absolutePath)) ? (char) 0 : (s0(2, absolutePath) || s0(101, absolutePath)) ? (char) 1 : (char) 6;
                            int i3 = i2;
                            if (c2 == c) {
                                j2 = j3;
                                this.w -= o71Var.c;
                            } else {
                                j2 = j3;
                                if (c2 == 0) {
                                    this.y -= o71Var.c;
                                } else if (c2 == 1) {
                                    this.E -= o71Var.c;
                                } else {
                                    this.f -= o71Var.c;
                                }
                            }
                            i2 = i3 + 1;
                            j3 = j2;
                            c = 7;
                        }
                    } else {
                        j = j3;
                        this.f -= g71Var.a;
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
        if (f71Var.d.size() == 0) {
            this.e0.b.remove(f71Var);
        }
        z0(true);
        if (p71Var != null) {
            Iterator it = p71Var.j.iterator();
            while (it.hasNext()) {
                o71 o71Var2 = (o71) it.next();
                HashSet hashSet4 = hashSet3;
                if (!hashSet4.contains(o71Var2)) {
                    long j7 = this.H;
                    long j8 = o71Var2.c;
                    this.H = j7 - j8;
                    this.J += j8;
                    hashSet4.add(o71Var2);
                    f71Var.b(o71Var2);
                    byte b = o71Var2.d;
                    if (b == 0) {
                        this.y -= o71Var2.c;
                    } else if (b == 1) {
                        this.E -= o71Var2.c;
                    } else if (b == 2) {
                        this.r -= o71Var2.c;
                    } else if (b == 3) {
                        this.x -= o71Var2.c;
                    } else if (b == 4) {
                        this.s -= o71Var2.c;
                    }
                }
                hashSet3 = hashSet4;
            }
        }
        HashSet hashSet5 = hashSet3;
        Iterator it2 = hashSet5.iterator();
        while (it2.hasNext()) {
            o71 o71Var3 = (o71) it2.next();
            p71 p71Var2 = this.e0;
            if (p71Var2.j.remove(o71Var3)) {
                p71Var2.k -= o71Var3.c;
            }
            ArrayList e = p71Var2.e(o71Var3.d);
            if (e != null) {
                e.remove(o71Var3);
            }
        }
        h31 Q = p31.b0(this).Q(R.raw.ic_delete, 36, ve6.a0(null, null, 2131752618, gl.j0(j6 - this.H, false, false)));
        Q.s = false;
        Q.j();
        ArrayList arrayList = new ArrayList(hashSet5);
        ge4 ge4Var = getFileLoader().d;
        ge4Var.getClass();
        ge4Var.h(new i14(ge4Var, arrayList, (byte) 21));
        getFileLoader().c();
        getFileLoader().getClass();
        vd4.K.c(new fv0(this, arrayList, hdVar, (byte) 9));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f0(p pVar, b71 b71Var) {
        boolean[] zArr;
        int i;
        int i2;
        int i3;
        u61 u61Var;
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
        u61 u61Var2 = new u61(pVar, iArr, i10, b);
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
                    u61Var = u61Var2;
                    i = 7;
                    i4 = 0;
                } else if (i11 == 1) {
                    j = j2 + this.E;
                    i4 = i7;
                    i3 = i9;
                    u61Var = u61Var2;
                    i = 7;
                } else {
                    if (i11 == i7) {
                        j = j2 + this.r;
                        i4 = i8;
                        i3 = i9;
                        u61Var = u61Var2;
                        i = 7;
                        i2 = 9;
                        i9 = 1;
                    } else {
                        if (i11 == i8) {
                            j = j2 + this.x;
                            i4 = i8;
                            i3 = i9;
                            u61Var = u61Var2;
                            i = 7;
                            i9 = i7;
                        } else if (i11 == i9) {
                            j = j2 + this.s;
                            i3 = i9;
                            u61Var = u61Var2;
                            i = 7;
                            i2 = 9;
                            i9 = 0;
                            i4 = 1;
                        } else if (i11 == 5) {
                            j = j2 + this.w;
                            i3 = i9;
                            u61Var = u61Var2;
                            i = 7;
                            i4 = 6;
                        } else if (i11 == 6) {
                            j = j2 + this.G;
                            i3 = i9;
                            u61Var = u61Var2;
                            i = 7;
                            i4 = 100;
                        } else {
                            i = 7;
                            if (i11 == 7) {
                                j = j2 + this.f;
                                i4 = i9;
                                i3 = i4;
                                u61Var = u61Var2;
                                i2 = 9;
                                i9 = 5;
                            } else if (i11 == 8) {
                                j = j2 + this.n;
                                i4 = i9;
                                i3 = i4;
                                u61Var = u61Var2;
                            } else {
                                i2 = 9;
                                i3 = i9;
                                u61Var = u61Var2;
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
                        u61Var2 = u61Var;
                    } else {
                        if (i11 == i) {
                            try {
                                file = new File(a.h(), "rasterized/wallpaper");
                                file.mkdirs();
                            } catch (Exception e) {
                                try {
                                    ae4.g(e, true);
                                    file = null;
                                } catch (Exception e2) {
                                    ae4.g(e2, true);
                                }
                            }
                            d0(file.getAbsolutePath(), 0, null, null);
                        }
                        File P0 = i11 == i2 ? gl.P0() : i4 == 100 ? new File(vd4.k(i3), "acache") : vd4.k(i4);
                        if (P0 != null) {
                            u61Var2 = u61Var;
                            d0(P0.getAbsolutePath(), i9, null, u61Var2);
                        } else {
                            u61Var2 = u61Var;
                        }
                        iArr[0] = iArr[0] + 1;
                        bb7Var.run();
                        if (i4 == 100) {
                            File k = vd4.k(i3);
                            if (k != null) {
                                d0(k.getAbsolutePath(), 3, null, u61Var2);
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
                                File k2 = vd4.k(5);
                                if (k2 != null) {
                                    d0(k2.getAbsolutePath(), i9, null, u61Var2);
                                }
                                iArr[c] = iArr[c] + 1;
                                bb7Var.run();
                            }
                            if (i11 != i2) {
                                this.F = m0(gl.P0(), 1);
                            } else {
                                if (i4 == i3) {
                                    this.f = m0(vd4.k(i3), 5);
                                    this.n = m0(vd4.k(i3), i3);
                                } else {
                                    if (i4 == 1) {
                                        this.s = m0(vd4.k(1), i9);
                                    } else if (i4 == 6) {
                                        this.w = m0(vd4.k(6), i9);
                                    } else if (i4 == 3) {
                                        if (i9 == 1) {
                                            long m02 = m0(vd4.k(3), i9);
                                            this.r = m02;
                                            this.r = m0(vd4.k(5), i9) + m02;
                                        } else {
                                            long m03 = m0(vd4.k(3), i9);
                                            this.x = m03;
                                            this.x = m0(vd4.k(5), i9) + m03;
                                        }
                                    } else if (i4 == 0) {
                                        long m04 = m0(vd4.k(0), i9);
                                        this.y = m04;
                                        this.y = m0(vd4.k(100), i9) + m04;
                                    } else if (i4 == 2) {
                                        long m05 = m0(vd4.k(2), i9);
                                        this.E = m05;
                                        this.E = m0(vd4.k(i6), i9) + m05;
                                    } else if (i4 == 100) {
                                        i3 = 4;
                                        this.G = m0(new File(vd4.k(4), "acache"), i9);
                                        long m06 = m0(vd4.k(4), 3);
                                        this.h = m06;
                                        this.G += m06;
                                        z2 = true;
                                    }
                                    i3 = 4;
                                }
                                z2 = true;
                                j2 = j;
                                i3 = 4;
                            }
                        }
                        File k3 = vd4.k(i5);
                        i6 = 101;
                        if (k3 != null) {
                            d0(k3.getAbsolutePath(), i9, null, u61Var2);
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
            ge4 ge4Var = vd4.H(this.currentAccount).d;
            ge4Var.f.clear();
            ge4Var.h(new px3((Object) ge4Var, (byte) 18));
        }
        vd4.H(this.currentAccount).j();
        gl.d3(new v61((byte) 0, j2, (jr7) this, (Object) b71Var, z2));
    }

    public final void g0(boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ve6.M0(2131748517, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) ve6.M0(2131748519, null));
        spannableStringBuilder.append((CharSequence) "\n\n");
        sw6.t("LocalDatabaseClearText2", null, 2131748518, new Object[]{gl.j0(this.e, false, false)}, spannableStringBuilder);
        hdVar.U = spannableStringBuilder;
        alertDialog$Builder.g(ve6.M0(2131752562, null), null);
        alertDialog$Builder.j(ve6.M0(2131752622, null), new f51((byte) 1, this, z));
        showDialog(hdVar);
        TextView textView = (TextView) hdVar.c(-1);
        if (textView != null) {
            aub.X(textView, ctb.q7, null);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        e10 e10Var = new e10(this, (byte) 1);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cub(this.b, 16, new Class[]{trb.class, yra.class, fab.class, mi5.class}, (Paint) null, (Drawable[]) null, (bub) null, ctb.d6));
        arrayList.add(new cub(this.b, 0, new Class[]{fab.class}, new String[]{"paintFill"}, (Drawable[]) null, (bub) null, ctb.Kj));
        int i = ctb.y6;
        arrayList.add(new cub(this.b, 0, new Class[]{fab.class}, new String[]{"calculationgTextView"}, (Drawable[]) null, (bub) null, i));
        arrayList.add(new cub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, i));
        arrayList.add(new cub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, e10Var, ctb.h5));
        arrayList.add(new cub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.Yj));
        arrayList.add(new cub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.Zj));
        arrayList.add(new cub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.ak));
        arrayList.add(new cub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.bk));
        arrayList.add(new cub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.ck));
        arrayList.add(new cub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.dk));
        arrayList.add(new cub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.ek));
        arrayList.add(new cub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.fk));
        return arrayList;
    }

    public final void h0() {
        if (this.e0.j.size() == 0 || getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ve6.M0(2131752055, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = ve6.M0(2131752052, null);
        alertDialog$Builder.j(ve6.M0(2131752058, null), new r61(this, (byte) 0));
        alertDialog$Builder.g(ve6.M0(2131752562, null), null);
        showDialog(hdVar);
        TextView textView = (TextView) hdVar.c(-1);
        if (textView != null) {
            aub.X(textView, ctb.q7, null);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return !this.h0 ? super.isLightStatusBar() : gl.B(ctb.w0(null, ctb.a7, false)) > 0.721f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        wpa wpaVar;
        return this.N == null || motionEvent == null || (wpaVar = this.c0) == null || !wpaVar.c() || this.c0.o(motionEvent.getX(), motionEvent.getY()) || this.N.getViewPager().b == 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j0(File file, int i, LongSparseArray longSparseArray, p71 p71Var) {
        File[] listFiles;
        if (file == null || (listFiles = file.listFiles()) == null) {
            return;
        }
        for (File file2 : listFiles) {
            if (i0) {
                return;
            }
            if (file2.isDirectory()) {
                j0(file2, i, longSparseArray, p71Var);
            } else if (!file2.getName().equals(".nomedia")) {
                fe4 e = getFileLoader().d.e(file2, null);
                String lowerCase = file2.getName().toLowerCase();
                int i2 = (lowerCase.endsWith(".mp3") || lowerCase.endsWith(".m4a")) ? 3 : i;
                o71 o71Var = new o71(file2);
                long length = file2.length();
                o71Var.c = length;
                byte b = i2;
                if (e != null) {
                    o71Var.b = e.a;
                    o71Var.g = e.b;
                    int i3 = e.c;
                    o71Var.h = i3;
                    b = i2;
                    if (i3 == 23) {
                        b = i2;
                        if (length > 0) {
                            b = 7;
                        }
                    }
                }
                o71Var.d = b;
                long j = o71Var.b;
                if (j != 0) {
                    f71 f71Var = (f71) longSparseArray.get(j, null);
                    f71 f71Var2 = f71Var;
                    if (f71Var == null) {
                        f71 f71Var3 = new f71(o71Var.b);
                        longSparseArray.put(o71Var.b, f71Var3);
                        f71Var2 = f71Var3;
                    }
                    f71Var2.a(o71Var, b);
                }
                if (b != 6) {
                    p71Var.e(b).add(o71Var);
                }
            }
        }
    }

    public final boolean n0() {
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
            h71 h71Var = (h71) arrayList.get(i2);
            if (h71Var.a == 11 && !h71Var.i && (i = h71Var.f) >= 0) {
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
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    public final void o0(hd hdVar) {
        vd4.H(this.currentAccount).j();
        try {
            hdVar.dismiss();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        p71 p71Var = this.e0;
        if (p71Var == null || p71Var.j.isEmpty()) {
            return super.onBackPressed(z);
        }
        if (z) {
            this.e0.d();
            x61 x61Var = this.N;
            if (x61Var != null) {
                x61Var.f(false);
                this.N.e();
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        i0 = false;
        getNotificationCenter().b(this, nr7.O4);
        this.e = vi7.a0(this.currentAccount).S();
        Utilities.e.c(new q61(this, (byte) 2));
        this.b0 = System.currentTimeMillis();
        z0(false);
        x0();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, nr7.O4);
        try {
            hd hdVar = this.c;
            if (hdVar != null) {
                hdVar.dismiss();
            }
        } catch (Exception unused) {
        }
        this.c = null;
        i0 = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        t0(i2, i4);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        kb0 kb0Var;
        if (i == 4) {
            for (int i2 : iArr) {
                if (i2 != 0) {
                    return;
                }
            }
            if (Build.VERSION.SDK_INT < 30 || (kb0Var = FilesMigrationService.e) == null) {
                return;
            }
            kb0Var.y0();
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
            a8 a8Var = this.d0;
            if (a8Var != null) {
                a8Var.setIconColor(ctb.w0(null, ctb.p7, false));
            }
            ig3 ig3Var = this.a0;
            if (ig3Var != null) {
                ig3Var.o0(ctb.w0(null, ctb.h5, false));
            }
            try {
                a8 a8Var2 = this.d0;
                if (a8Var2 != null) {
                    a8Var2.setTextColor(ctb.w0(null, ctb.q7, false));
                }
            } catch (Exception e) {
                ae4.g(e, true);
            }
        } catch (Exception e2) {
            ae4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        if (f > 0.5f && !this.h0) {
            this.h0 = true;
            nr7.e().k(nr7.u4, new Object[0]);
        }
        super.onTransitionAnimationProgress(z, f);
    }

    public final void p0(boolean z, long j, b71 b71Var) {
        if (z) {
            iq5.z().f();
        }
        byte b = 1;
        try {
            hd hdVar = this.c;
            if (hdVar != null) {
                hdVar.dismiss();
                this.c = null;
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
        getMediaDataController().A0.b();
        gl.e3(new ht((Object) this, j, (byte) 5), 150L);
        ov6.d0(this.currentAccount).w(true);
        ge4 ge4Var = getFileLoader().d;
        ge4Var.d();
        ge4Var.a.c(new q61(this, b));
        b71Var.run();
    }

    public final void q0(boolean z) {
        if (getParentActivity() == null) {
            return;
        }
        hd hdVar = new hd(3, null, getParentActivity());
        this.c = hdVar;
        hdVar.j0 = false;
        hdVar.q(500L);
        fg7 s1 = fg7.s1(this.currentAccount);
        s1.G1.b();
        s1.C1.b();
        s1.D1.b();
        s1.E1.b();
        s1.F1.b();
        if (z) {
            vi7 messagesStorage = getMessagesStorage();
            messagesStorage.a.c(new sg7(messagesStorage, (byte) 17));
        } else {
            vi7 messagesStorage2 = getMessagesStorage();
            messagesStorage2.a.c(new sg7(messagesStorage2, (byte) 21));
        }
    }

    public final /* synthetic */ void r0(float f) {
        this.simpleActionBar.setTitlesAlpha(f);
        y0();
        this.fragmentView.invalidate();
    }

    public final void t0(int i, int i2) {
        this.Q = i;
        this.R = i2;
        eu euVar = this.b;
        if (euVar != null) {
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2;
            int y = m00.y(48.0f, i, -gl.M(8.0f));
            int y2 = m00.y(48.0f, i2, -gl.M(8.0f));
            gl.w3(euVar, 0, y, 0, y2);
            euVar.setPadding(0, (currentActionBarHeight + i) - y, 0, i2 - y2);
            View view = this.P;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.height = gl.M(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i;
                this.P.setLayoutParams(layoutParams);
                y0();
            }
            if (this.c0 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
                this.c0.A(-marginLayoutParams.topMargin, -marginLayoutParams.bottomMargin);
                wpa wpaVar = this.c0;
                wpaVar.C();
                wpaVar.requestLayout();
                wpaVar.invalidate();
            }
        }
    }

    public final long u0(int i) {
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

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(View view) {
        int i;
        int i2;
        int i3;
        boolean n0 = n0();
        boolean[] zArr = this.d;
        ArrayList arrayList = this.g0;
        if (n0) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                h71 h71Var = (h71) arrayList.get(i4);
                if (h71Var.a != 11 || h71Var.i || (i3 = h71Var.f) < 0 || !zArr[i3]) {
                }
            }
            jx0.E.a();
            if (view != null) {
                gl.B3(-3.0f, view, null);
                return;
            }
            return;
        }
        if (this.M) {
            int length = zArr.length;
            boolean[] zArr2 = new boolean[length];
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                h71 h71Var2 = (h71) arrayList.get(i5);
                if (h71Var2.a == 11 && !h71Var2.i && (i2 = h71Var2.f) >= 0) {
                    zArr2[i2] = true;
                }
            }
            for (int i6 = 0; i6 < length; i6++) {
                if (!zArr2[i6]) {
                    zArr[i6] = !n0;
                }
            }
        } else {
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                h71 h71Var3 = (h71) arrayList.get(i7);
                if (h71Var3.a == 11 && h71Var3.i && (i = h71Var3.f) >= 0) {
                    zArr[i] = !n0;
                }
            }
        }
        for (int i8 = 0; i8 < this.b.getChildCount(); i8++) {
            View childAt = this.b.getChildAt(i8);
            if (childAt instanceof vh2) {
                this.b.getClass();
                int S = RecyclerView.S(childAt);
                if (S >= 0) {
                    h71 h71Var4 = (h71) arrayList.get(S);
                    if (h71Var4.a == 11) {
                        int i9 = h71Var4.f;
                        if (i9 < 0) {
                            ((vh2) childAt).c(!n0, true);
                        } else {
                            ((vh2) childAt).c(zArr[i9], true);
                        }
                    }
                }
            }
        }
        x0();
    }

    public final void w0() {
        String G;
        int size = this.e0.j.size();
        x61 x61Var = this.N;
        boolean z = false;
        if (size <= 0) {
            x61Var.f(false);
            return;
        }
        if (x61Var != null) {
            boolean isEmpty = this.e0.l.isEmpty();
            p71 p71Var = this.e0;
            if (isEmpty) {
                G = ve6.G(p71Var.j.size(), "Files", Integer.valueOf(this.e0.j.size()));
            } else {
                ArrayList arrayList = p71Var.b;
                int size2 = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size2) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    f71 f71Var = (f71) obj;
                    if (this.e0.l.contains(Long.valueOf(f71Var.a))) {
                        i += f71Var.b;
                    }
                }
                int size3 = this.e0.j.size() - i;
                p71 p71Var2 = this.e0;
                G = size3 > 0 ? sw6.o(ve6.G(p71Var2.l.size(), "Chats", Integer.valueOf(this.e0.l.size())), ", ", ve6.G(size3, "Files", Integer.valueOf(size3))) : ve6.G(p71Var2.l.size(), "Chats", Integer.valueOf(this.e0.l.size()));
            }
            String j02 = gl.j0(this.e0.k, false, false);
            kqa kqaVar = this.simpleActionBar;
            boolean z2 = ve6.a0;
            kqaVar.A();
            kqaVar.f.c(j02, !z2 && kqaVar.O() && kqaVar.O, true);
            kqa kqaVar2 = this.simpleActionBar;
            boolean z3 = ve6.a0;
            kqaVar2.A();
            if (kqaVar2.h == null) {
                if (!TextUtils.isEmpty(G)) {
                    hn hnVar = new hn(kqaVar2.getContext(), true, true, true);
                    kqaVar2.h = hnVar;
                    hnVar.setTextSize(gl.M(14.0f));
                    kqaVar2.h.setTextColor(kqaVar2.q0);
                    kqaVar2.h.setGravity(19);
                    kqaVar2.h.setEllipsizeByGradient(true);
                    kqaVar2.h.b(0.35f, 320L, q53.h);
                    kqaVar2.addView(kqaVar2.h, kqaVar2.indexOfChild(kqaVar2.b), uxe.e(-1, 18, 51));
                    kqaVar2.r();
                }
                this.N.f(true);
            }
            hn hnVar2 = kqaVar2.h;
            boolean z4 = (hnVar2 == null || hnVar2.getTag() == null) ? false : true;
            kqaVar2.h.c(G, !z3 && kqaVar2.O() && kqaVar2.O, true);
            kqaVar2.h.setTag(TextUtils.isEmpty(G) ? null : 1);
            hn hnVar3 = kqaVar2.h;
            if (hnVar3 != null && hnVar3.getTag() != null) {
                z = true;
            }
            if (z4 != z) {
                kqaVar2.requestLayout();
            }
            this.N.f(true);
        }
    }

    public final void x0() {
        i71 i71Var = this.X;
        boolean z = false;
        if (i71Var != null) {
            if (this.L) {
                i71Var.e(-1L, true, new k61[0]);
            } else if (this.H > 0) {
                k61[] k61VarArr = new k61[11];
                int i = 0;
                while (true) {
                    ArrayList arrayList = this.g0;
                    if (i >= arrayList.size()) {
                        break;
                    }
                    h71 h71Var = (h71) arrayList.get(i);
                    if (h71Var.a == 11) {
                        int i2 = h71Var.f;
                        boolean[] zArr = this.d;
                        if (i2 >= 0) {
                            long j = h71Var.g;
                            boolean z2 = zArr[i2];
                            k61 k61Var = new k61();
                            k61Var.c = j;
                            k61Var.b = z2;
                            k61VarArr[i2] = k61Var;
                        } else if (this.M) {
                            long j2 = h71Var.g;
                            boolean z3 = zArr[10];
                            k61 k61Var2 = new k61();
                            k61Var2.c = j2;
                            k61Var2.b = z3;
                            k61VarArr[10] = k61Var2;
                        }
                    }
                    i++;
                }
                if (System.currentTimeMillis() - this.b0 < 80) {
                    this.X.n.e(true, 0.0f);
                }
                this.X.e(this.H, true, k61VarArr);
            } else {
                i71Var.e(0L, true, new k61[0]);
            }
        }
        d71 d71Var = this.Z;
        if (d71Var == null || this.L) {
            return;
        }
        l71 l71Var = d71Var.d;
        boolean[] zArr2 = l71Var.d;
        long j3 = (zArr2[0] ? l71Var.y : 0L) + (zArr2[1] ? l71Var.E : 0L) + (zArr2[2] ? l71Var.r : 0L) + (zArr2[3] ? l71Var.x : 0L) + (zArr2[4] ? l71Var.s : 0L) + (zArr2[5] ? l71Var.w : 0L) + (zArr2[6] ? l71Var.G : 0L) + (zArr2[7] ? l71Var.f : 0L) + (zArr2[8] ? l71Var.n : 0L) + (zArr2[9] ? l71Var.F : 0L);
        ArrayList arrayList2 = l71Var.g0;
        int i3 = 0;
        while (true) {
            if (i3 >= arrayList2.size()) {
                z = true;
                break;
            }
            h71 h71Var2 = (h71) arrayList2.get(i3);
            if (h71Var2.a == 11) {
                int i4 = h71Var2.f;
                if (i4 < 0) {
                    i4 = zArr2.length - 1;
                }
                if (!zArr2[i4]) {
                    break;
                }
            }
            i3++;
        }
        d71Var.a(j3, z);
    }

    public final void y0() {
        View view = this.P;
        if (view == null) {
            return;
        }
        qm0 qm0Var = this.T;
        float f = qm0Var == null ? 0.0f : qm0Var.e;
        qm0 qm0Var2 = this.U;
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - (qm0Var2 != null ? qm0Var2.e : 0.0f)) * gl.M(44.0f)));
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
    public final void z0(boolean z) {
        boolean z2;
        float[] fArr;
        j71 j71Var;
        x61 x61Var;
        wpa wpaVar;
        p71 p71Var;
        wpa wpaVar2 = this.c0;
        boolean z3 = wpaVar2 != null && wpaVar2.f0;
        boolean z4 = (!z || System.currentTimeMillis() - this.b0 >= 80) ? z : false;
        ArrayList arrayList = this.f0;
        arrayList.clear();
        ArrayList arrayList2 = this.g0;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        arrayList2.add(new h71(9, (String) null));
        arrayList2.add(new h71(10, (String) null));
        arrayList2.size();
        if (this.L) {
            arrayList2.add(new h71(12, (String) null));
            arrayList2.add(new h71(12, (String) null));
            arrayList2.add(new h71(12, (String) null));
            arrayList2.add(new h71(12, (String) null));
            arrayList2.add(new h71(12, (String) null));
        } else {
            ArrayList arrayList3 = new ArrayList();
            if (this.y > 0) {
                arrayList3.add(h71.b(0, this.y, ve6.M0(2131748509, null), ctb.ck));
            }
            if (this.E > 0) {
                arrayList3.add(h71.b(1, this.E, ve6.M0(2131748505, null), ctb.Yj));
            }
            if (this.r > 0) {
                arrayList3.add(h71.b(2, this.r, ve6.M0(2131748514, null), ctb.Zj));
            }
            if (this.x > 0) {
                arrayList3.add(h71.b(3, this.x, ve6.M0(2131748511, null), ctb.gk));
            }
            if (this.s > 0) {
                arrayList3.add(h71.b(4, this.s, ve6.M0(2131748521, null), ctb.dk));
            }
            if (this.w > 0) {
                arrayList3.add(h71.b(5, this.w, ve6.M0(2131748506, null), ctb.ak));
            }
            if (this.G > 0) {
                arrayList3.add(h71.b(6, this.G, ve6.M0(2131748507, null), ctb.ek));
            }
            if (this.f > 0) {
                arrayList3.add(h71.b(7, this.f, ve6.M0(2131748508, null), ctb.hk));
            }
            if (this.n > 0) {
                arrayList3.add(h71.b(8, this.n, ve6.M0(2131748512, null), ctb.gk));
            }
            if (this.F > 0) {
                arrayList3.add(h71.b(9, this.F, ve6.M0(2131748513, null), ctb.bk));
            }
            if (arrayList3.isEmpty()) {
                z2 = false;
                if (z2) {
                    arrayList2.size();
                    arrayList2.add(new h71(13, (String) null));
                    String M0 = ve6.M0(2131744463, null);
                    h71 h71Var = new h71(1);
                    h71Var.e = M0;
                    arrayList2.add(h71Var);
                }
                arrayList2.add(new h71(3, ve6.M0(2131753852, null)));
                arrayList2.add(new h71(0, 0));
                arrayList2.add(new h71(1, 0));
                arrayList2.add(new h71(2, 0));
                arrayList2.add(new h71(3, 0));
                String M02 = ve6.M0(2131748804, null);
                h71 h71Var2 = new h71(1);
                h71Var2.e = M02;
                arrayList2.add(h71Var2);
                if (this.I > 0) {
                    arrayList2.add(new h71(3, ve6.M0(2131748416, null)));
                    arrayList2.add(new h71(14));
                    String M03 = ve6.M0(2131748415, null);
                    h71 h71Var3 = new h71(1);
                    h71Var3.e = M03;
                    arrayList2.add(h71Var3);
                }
                this.S = -1;
                if (z2 && (p71Var = this.e0) != null && !p71Var.h()) {
                    this.S = arrayList2.size();
                    arrayList2.add(new h71(8, (String) null));
                }
                j71Var = this.a;
                if (j71Var != null) {
                    if (z4) {
                        j71Var.E(arrayList, arrayList2);
                    } else {
                        j71Var.f();
                    }
                }
                x61Var = this.N;
                if (x61Var != null) {
                    x61Var.d();
                }
                wpaVar = this.c0;
                if (wpaVar == null) {
                    if (z3 && this.S != -1) {
                        wpaVar.a();
                    }
                    wpa wpaVar3 = this.c0;
                    wpaVar3.C();
                    wpaVar3.requestLayout();
                    wpaVar3.invalidate();
                    return;
                }
                return;
            }
            Collections.sort(arrayList3, new sa((byte) 13));
            ((h71) arrayList3.get(arrayList3.size() - 1)).j = true;
            if (this.W == null) {
                this.W = new float[11];
            }
            int i = 0;
            while (true) {
                fArr = this.W;
                if (i >= fArr.length) {
                    break;
                }
                fArr[i] = u0(i);
                i++;
            }
            int[] iArr = this.V;
            if (iArr == null) {
                iArr = new int[11];
                this.V = iArr;
            }
            gl.b3(fArr, iArr);
            if (arrayList3.size() > 5) {
                arrayList2.addAll(arrayList3.subList(0, 4));
                long j = 0;
                int i2 = 0;
                for (int i3 = 4; i3 < arrayList3.size(); i3++) {
                    ((h71) arrayList3.get(i3)).i = true;
                    j += ((h71) arrayList3.get(i3)).g;
                    i2 += this.V[((h71) arrayList3.get(i3)).f];
                }
                this.V[10] = i2;
                arrayList2.add(h71.b(-1, j, ve6.M0(2131748510, null), ctb.bk));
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
        arrayList2.add(new h71(3, ve6.M0(2131753852, null)));
        arrayList2.add(new h71(0, 0));
        arrayList2.add(new h71(1, 0));
        arrayList2.add(new h71(2, 0));
        arrayList2.add(new h71(3, 0));
        String M022 = ve6.M0(2131748804, null);
        h71 h71Var22 = new h71(1);
        h71Var22.e = M022;
        arrayList2.add(h71Var22);
        if (this.I > 0) {
        }
        this.S = -1;
        if (z2) {
            this.S = arrayList2.size();
            arrayList2.add(new h71(8, (String) null));
        }
        j71Var = this.a;
        if (j71Var != null) {
        }
        x61Var = this.N;
        if (x61Var != null) {
        }
        wpaVar = this.c0;
        if (wpaVar == null) {
        }
    }
}
