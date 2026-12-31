// default package

import android.content.Context;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Random;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class l99 {
    public static l99 B;
    public static l99 C;
    public static int D;
    public static long E;
    public boolean A;
    public final int a;
    public final j99 b;
    public final j99 c;
    public final j99 d;
    public final FrameLayout e;
    public final l99 f;
    public float g;
    public float h;
    public final i99 i;
    public WindowManager k;
    public boolean l;
    public float m;
    public final int n;
    public final long o;
    public final p99 p;
    public float q;
    public float r;
    public boolean s;
    public final a99 t;
    public boolean u;
    public final View v;
    public boolean w;
    public long y;
    public boolean z;
    public final int[] j = new int[2];
    public final ArrayList x = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0641  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x067c  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x06a4  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x051b  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0485  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0203  */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Type inference failed for: r6v86 */
    /* JADX WARN: Type inference failed for: r6v87 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public l99(Context context, e eVar, c99 c99Var, View view, View view2, float f, float f2, p99 p99Var, int i, int i2, boolean z) {
        z77 z77Var;
        Context context2;
        e eVar2;
        View view3;
        n99 n99Var;
        long j;
        z77 z77Var2;
        c99 c99Var2;
        View view4;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        int round;
        int i3;
        int i4;
        FrameLayout frameLayout;
        j99 j99Var;
        j99 j99Var2;
        blb blbVar;
        ?? r6;
        int i5;
        TLRPC.Document document;
        String p;
        int i6;
        int i7;
        wu1 wu1Var;
        int i8;
        ygc ygcVar;
        this.t = null;
        this.z = z;
        boolean z2 = view instanceof hc2;
        if (z2) {
            z77Var = ((hc2) view).getMessageObject();
            this.n = z77Var.j1();
            this.o = z77Var.h1();
        } else if (view instanceof wl1) {
            z77Var = ((wl1) view).getMessageObject();
            this.n = z77Var.j1();
            this.o = 0L;
        } else {
            this.n = 0;
            this.o = 0L;
            z77Var = null;
        }
        this.p = p99Var;
        this.a = i2;
        this.v = view;
        n99 k = z2 ? ((hc2) view).R.k(p99Var) : view instanceof wl1 ? ((wl1) view).d0.k(p99Var) : null;
        if (z && i2 == 2) {
            view3 = view2;
            n99Var = k;
            j = 0;
            z77Var2 = z77Var;
            c99Var2 = c99Var;
            eVar2 = eVar;
            l99 l99Var = new l99(context, eVar2, c99Var2, view, view3, f, f2, p99Var, i, 1, true);
            context2 = context;
            this.f = l99Var;
            C = l99Var;
        } else {
            context2 = context;
            eVar2 = eVar;
            view3 = view2;
            n99Var = k;
            j = 0;
            z77Var2 = z77Var;
            c99Var2 = c99Var;
        }
        wu1 wu1Var2 = eVar2 instanceof wu1 ? (wu1) eVar2 : null;
        if (c99Var2 != null) {
            u98 u98Var = c99Var2.b;
            int i9 = 0;
            while (true) {
                if (i9 >= u98Var.getChildCount()) {
                    break;
                }
                if ((u98Var.getChildAt(i9) instanceof a99) && ((a99) u98Var.getChildAt(i9)).e.equals(this.p)) {
                    this.t = (a99) u98Var.getChildAt(i9);
                    break;
                }
                i9++;
            }
        }
        int i10 = 1;
        if (i2 == 1) {
            Random random = new Random();
            ArrayList<rgc> arrayList = (z77Var2 == null || (ygcVar = z77Var2.k.reactions) == null) ? null : ygcVar.recent_reactions;
            if (arrayList != null && wu1Var2 != null && wu1Var2.a() < j) {
                int i11 = 0;
                while (i11 < arrayList.size()) {
                    if (this.p.equals(arrayList.get(i11).reaction) && arrayList.get(i11).unread) {
                        nd0 nd0Var = new nd0((wue) null);
                        i8 = i10;
                        ImageReceiver imageReceiver = new ImageReceiver(null);
                        long G1 = z77.G1(arrayList.get(i11).peer_id);
                        if (G1 < j) {
                            iqb O0 = gg7.w1(i).O0(Long.valueOf(-G1));
                            if (O0 != null) {
                                nd0Var.o(O0);
                                imageReceiver.S(O0, nd0Var, null);
                                k99 k99Var = new k99();
                                k99Var.a = imageReceiver;
                                float f8 = 100.0f;
                                k99Var.e = c50.B(Math.abs(random.nextInt() % 100), 100.0f, 0.1f, 0.3f);
                                k99Var.h = c50.B(Math.abs(random.nextInt() % 100), 100.0f, 0.4f, 0.8f);
                                k99Var.i = (Math.abs(random.nextInt() % 100) * 60) / 100.0f;
                                float f9 = 0.4f;
                                k99Var.b = (int) c50.B(Math.abs(random.nextInt() % 100), 100.0f, 200.0f, 400.0f);
                                float f10 = 0.2f;
                                if (this.x.isEmpty()) {
                                    float f11 = 0.0f;
                                    float f12 = 0.0f;
                                    float f13 = 0.0f;
                                    int i12 = 0;
                                    while (i12 < 10) {
                                        wu1 wu1Var3 = wu1Var2;
                                        float e = zo6.e(Math.abs(random.nextInt() % 100), 0.6f, f8, f10);
                                        float e2 = zo6.e(Math.abs(random.nextInt() % 100), f9, f8, f10);
                                        float f14 = 2.1474836E9f;
                                        for (int i13 = 0; i13 < this.x.size(); i13++) {
                                            float f15 = ((k99) this.x.get(i13)).f - e;
                                            float f16 = ((k99) this.x.get(i13)).g - e2;
                                            float f17 = (f16 * f16) + (f15 * f15);
                                            if (f17 < f14) {
                                                f14 = f17;
                                            }
                                        }
                                        if (f14 > f13) {
                                            f12 = e2;
                                            f11 = e;
                                            f13 = f14;
                                        }
                                        i12++;
                                        wu1Var2 = wu1Var3;
                                        f8 = 100.0f;
                                        f10 = 0.2f;
                                        f9 = 0.4f;
                                    }
                                    wu1Var = wu1Var2;
                                    k99Var.f = f11;
                                    k99Var.g = f12;
                                } else {
                                    k99Var.f = zo6.e(Math.abs(random.nextInt() % 100), 0.6f, 100.0f, 0.2f);
                                    k99Var.g = (Math.abs(random.nextInt() % 100) * 0.4f) / 100.0f;
                                    wu1Var = wu1Var2;
                                }
                                this.x.add(k99Var);
                            }
                            wu1Var = wu1Var2;
                        } else {
                            s8d b2 = gg7.w1(i).b2(Long.valueOf(G1));
                            if (b2 != null) {
                                nd0Var.p(b2);
                                imageReceiver.S(b2, nd0Var, null);
                                k99 k99Var2 = new k99();
                                k99Var2.a = imageReceiver;
                                float f82 = 100.0f;
                                k99Var2.e = c50.B(Math.abs(random.nextInt() % 100), 100.0f, 0.1f, 0.3f);
                                k99Var2.h = c50.B(Math.abs(random.nextInt() % 100), 100.0f, 0.4f, 0.8f);
                                k99Var2.i = (Math.abs(random.nextInt() % 100) * 60) / 100.0f;
                                float f92 = 0.4f;
                                k99Var2.b = (int) c50.B(Math.abs(random.nextInt() % 100), 100.0f, 200.0f, 400.0f);
                                float f102 = 0.2f;
                                if (this.x.isEmpty()) {
                                }
                                this.x.add(k99Var2);
                            }
                            wu1Var = wu1Var2;
                        }
                    } else {
                        wu1Var = wu1Var2;
                        i8 = i10;
                    }
                    i11++;
                    i10 = i8;
                    wu1Var2 = wu1Var;
                }
            }
        }
        wu1 wu1Var4 = wu1Var2;
        int i14 = i10;
        a99 a99Var = this.t;
        boolean z3 = (a99Var == null && (f == 0.0f || f2 == 0.0f)) ? 0 : i14;
        if (view3 == null) {
            if (a99Var != null) {
                a99Var.getLocationOnScreen(this.j);
                float x = this.j[0] + this.t.b.getX();
                float y = this.j[i14] + this.t.b.getY();
                f3 = this.t.getScaleX() * this.t.b.getWidth();
                view4 = view;
                f4 = x;
                f5 = y;
            } else {
                if (n99Var != null) {
                    view4 = view;
                    view4.getLocationInWindow(this.j);
                    float f18 = this.j[0];
                    ImageReceiver imageReceiver2 = n99Var.B;
                    f6 = f18 + (imageReceiver2 == null ? 0.0f : imageReceiver2.O0);
                    f7 = r3[i14] + (imageReceiver2 == null ? 0.0f : imageReceiver2.P0);
                    if (imageReceiver2 != null) {
                        f3 = imageReceiver2.R0;
                    }
                } else {
                    view4 = view;
                    if (view4 != null) {
                        ((View) view4.getParent()).getLocationInWindow(this.j);
                        int[] iArr = this.j;
                        f6 = iArr[0] + f;
                        f7 = iArr[i14] + f2 + (view4 instanceof hc2 ? ((hc2) view4).c0 : 0);
                    } else {
                        f3 = 0.0f;
                        f4 = f;
                        f5 = f2;
                    }
                }
                f3 = 0.0f;
            }
            if (i2 != 2) {
                int M = pm.M((z && oia.j()) ? 60.0f : 34.0f);
                round = (int) ((M * 2.0f) / pm.p);
                i3 = M;
            } else if (i2 != i14) {
                int M2 = pm.M(350.0f);
                Point point = pm.q;
                int round2 = Math.round(Math.min(M2, Math.min(point.x, point.y)) * 0.8f);
                round = (int) (Math.round(Math.min(pm.M(350.0f), Math.min(point.x, point.y)) * 0.7f) / pm.p);
                i3 = round2;
            } else if (z) {
                int M3 = pm.M(oia.j() ? 240.0f : 140.0f);
                round = oia.j() ? (int) ((pm.M(80.0f) * 2.0f) / pm.p) : e();
                i3 = M3;
            } else {
                i3 = pm.M(80.0f);
                round = e();
            }
            float f19 = f3;
            i4 = i3 >> 1;
            int i15 = round >> 1;
            float f20 = f19 / i4;
            this.g = 0.0f;
            this.h = 0.0f;
            frameLayout = new FrameLayout(context2);
            this.e = frameLayout;
            int i16 = i3;
            int i17 = round;
            View view5 = view4;
            z77 z77Var3 = z77Var2;
            i99 i99Var = new i99(this, context2, eVar, view5, z, z77Var3, wu1Var4, i4, i2, z3, f20, f4, f5, p99Var);
            this.i = i99Var;
            j99 j99Var3 = new j99(this, context2);
            this.b = j99Var3;
            j99Var = new j99(this, context2);
            this.c = j99Var;
            j99Var2 = new j99(this, context2);
            this.d = j99Var2;
            blbVar = p99Var.f == null ? (blb) cw6.e0(i).r.get(this.p.f) : null;
            if (blbVar == null) {
                r6 = 0;
                r6 = 0;
                r6 = 0;
                i5 = 1;
                int i18 = 2;
                if (i2 != 2) {
                    if ((i2 == 1 && a3i.e(4112)) || i2 == 0) {
                        if (i2 == 1) {
                            document = blbVar.around_animation;
                            p = a();
                        } else {
                            document = blbVar.effect_animation;
                            p = of4.p(i17, i17, "_");
                        }
                        ImageReceiver imageReceiver3 = j99Var3.getImageReceiver();
                        StringBuilder sb = new StringBuilder();
                        int i19 = D;
                        D = i19 + 1;
                        sb.append(i19);
                        sb.append("_");
                        imageReceiver3.y1 = loa.l(sb, this.n, "_");
                        j99Var3.j(tq5.c(document), p, null, null, 0, null);
                        j99Var3.getImageReceiver().L(0);
                        j99Var3.getImageReceiver().x0 = false;
                    }
                    if (j99Var3.getImageReceiver().x() != null) {
                        j99Var3.getImageReceiver().x().J(0, false, false);
                        j99Var3.getImageReceiver().x().start();
                    }
                    i18 = 2;
                }
                if (i2 == i18) {
                    TLRPC.Document document2 = z ? blbVar.select_animation : blbVar.appear_animation;
                    ImageReceiver imageReceiver4 = j99Var.getImageReceiver();
                    StringBuilder sb2 = new StringBuilder();
                    int i20 = D;
                    D = i20 + 1;
                    sb2.append(i20);
                    sb2.append("_");
                    imageReceiver4.y1 = loa.l(sb2, this.n, "_");
                    j99Var.j(tq5.c(document2), of4.p(i15, i15, "_"), null, null, 0, null);
                } else if (i2 == 0) {
                    TLRPC.Document document3 = blbVar.activate_animation;
                    ImageReceiver imageReceiver5 = j99Var.getImageReceiver();
                    StringBuilder sb3 = new StringBuilder();
                    int i21 = D;
                    D = i21 + 1;
                    sb3.append(i21);
                    sb3.append("_");
                    imageReceiver5.y1 = loa.l(sb3, this.n, "_");
                    j99Var.j(tq5.c(document3), of4.p(i15, i15, "_"), null, null, 0, null);
                }
            } else {
                if (p99Var.g == j) {
                    this.l = true;
                    return;
                }
                if (i2 == 0) {
                    i5 = 1;
                    en enVar = new en(1, i, p99Var.g);
                    enVar.o(j99Var);
                    j99Var.L = enVar;
                    if (j99Var.N) {
                        enVar.b(j99Var);
                    }
                } else {
                    i5 = 1;
                    if (i2 == 2) {
                        en enVar2 = new en(2, i, p99Var.g);
                        enVar2.o(j99Var);
                        j99Var.L = enVar2;
                        if (j99Var.N) {
                            enVar2.b(j99Var);
                        }
                    }
                }
                if (i2 == 0 || i2 == i5) {
                    en enVar3 = new en(2, i, p99Var.g);
                    enVar3.setColorFilter(new PorterDuffColorFilter(z77Var3 != null ? ave.u0(z77Var3.f6() ? z77Var3.c4() ? ave.Dc : ave.lk : z77Var3.c4() ? ave.pk : ave.ok, eVar != null ? eVar.getResourceProvider() : null) : -1, PorterDuff.Mode.SRC_IN));
                    boolean z4 = i2 == 0 ? i5 : 0;
                    j99Var3.M = gn.a(enVar3, z4, !z4);
                    r6 = 0;
                    i99Var.setClipChildren(false);
                } else {
                    r6 = 0;
                }
            }
            j99Var.getImageReceiver().L(r6);
            j99Var.getImageReceiver().x0 = r6;
            if (j99Var.getImageReceiver().x() != null) {
                if (i2 == 2) {
                    j99Var.getImageReceiver().x().J(j99Var.getImageReceiver().x().e[r6] - i5, r6, r6);
                } else {
                    j99Var.getImageReceiver().x().J(r6, r6, r6);
                    j99Var.getImageReceiver().x().start();
                }
            }
            i6 = i16 - i4;
            i7 = i6 >> 1;
            i6 = i2 == i5 ? i7 : i6;
            frameLayout.addView(j99Var);
            j99Var.getLayoutParams().width = i4;
            j99Var.getLayoutParams().height = i4;
            ((FrameLayout.LayoutParams) j99Var.getLayoutParams()).topMargin = i7;
            ((FrameLayout.LayoutParams) j99Var.getLayoutParams()).leftMargin = i6;
            if (i2 != i5 && !z) {
                if (blbVar != null) {
                    j99Var2.getImageReceiver().b0(tq5.c(blbVar.center_icon), "40_40_lastreactframe", null, "webp", blbVar, 1);
                }
                frameLayout.addView(j99Var2);
                j99Var2.getLayoutParams().width = i4;
                j99Var2.getLayoutParams().height = i4;
                ((FrameLayout.LayoutParams) j99Var2.getLayoutParams()).topMargin = i7;
                ((FrameLayout.LayoutParams) j99Var2.getLayoutParams()).leftMargin = i6;
            }
            i99Var.addView(frameLayout);
            frameLayout.getLayoutParams().width = i16;
            frameLayout.getLayoutParams().height = i16;
            int i22 = -i7;
            ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).topMargin = i22;
            int i23 = -i6;
            ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).leftMargin = i23;
            i99Var.addView(j99Var3);
            j99Var3.getLayoutParams().width = i16;
            j99Var3.getLayoutParams().height = i16;
            j99Var3.getLayoutParams().width = i16;
            j99Var3.getLayoutParams().height = i16;
            ((FrameLayout.LayoutParams) j99Var3.getLayoutParams()).topMargin = i22;
            ((FrameLayout.LayoutParams) j99Var3.getLayoutParams()).leftMargin = i23;
            frameLayout.setPivotX(i6);
            frameLayout.setPivotY(i7);
        }
        view3.getLocationOnScreen(this.j);
        int[] iArr2 = this.j;
        f6 = iArr2[0];
        f7 = iArr2[i14];
        f3 = view3.getScaleX() * view3.getWidth();
        if (view3 instanceof z4a) {
            float f21 = ((z4a) view3).I;
            if (f21 > 0.0f) {
                f3 = view3.getWidth() * ((f21 * 2.0f) + 1.0f);
                f6 = of4.z(f3, view3.getWidth(), 2.0f, f6);
                f7 -= f3 - view3.getWidth();
            }
        }
        view4 = view;
        f5 = f7;
        f4 = f6;
        if (i2 != 2) {
        }
        float f192 = f3;
        i4 = i3 >> 1;
        int i152 = round >> 1;
        float f202 = f192 / i4;
        this.g = 0.0f;
        this.h = 0.0f;
        frameLayout = new FrameLayout(context2);
        this.e = frameLayout;
        int i162 = i3;
        int i172 = round;
        View view52 = view4;
        z77 z77Var32 = z77Var2;
        i99 i99Var2 = new i99(this, context2, eVar, view52, z, z77Var32, wu1Var4, i4, i2, z3, f202, f4, f5, p99Var);
        this.i = i99Var2;
        j99 j99Var32 = new j99(this, context2);
        this.b = j99Var32;
        j99Var = new j99(this, context2);
        this.c = j99Var;
        j99Var2 = new j99(this, context2);
        this.d = j99Var2;
        if (p99Var.f == null) {
        }
        if (blbVar == null) {
        }
        j99Var.getImageReceiver().L(r6);
        j99Var.getImageReceiver().x0 = r6;
        if (j99Var.getImageReceiver().x() != null) {
        }
        i6 = i162 - i4;
        i7 = i6 >> 1;
        if (i2 == i5) {
        }
        frameLayout.addView(j99Var);
        j99Var.getLayoutParams().width = i4;
        j99Var.getLayoutParams().height = i4;
        ((FrameLayout.LayoutParams) j99Var.getLayoutParams()).topMargin = i7;
        ((FrameLayout.LayoutParams) j99Var.getLayoutParams()).leftMargin = i6;
        if (i2 != i5) {
            if (blbVar != null) {
            }
            frameLayout.addView(j99Var2);
            j99Var2.getLayoutParams().width = i4;
            j99Var2.getLayoutParams().height = i4;
            ((FrameLayout.LayoutParams) j99Var2.getLayoutParams()).topMargin = i7;
            ((FrameLayout.LayoutParams) j99Var2.getLayoutParams()).leftMargin = i6;
        }
        i99Var2.addView(frameLayout);
        frameLayout.getLayoutParams().width = i162;
        frameLayout.getLayoutParams().height = i162;
        int i222 = -i7;
        ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).topMargin = i222;
        int i232 = -i6;
        ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).leftMargin = i232;
        i99Var2.addView(j99Var32);
        j99Var32.getLayoutParams().width = i162;
        j99Var32.getLayoutParams().height = i162;
        j99Var32.getLayoutParams().width = i162;
        j99Var32.getLayoutParams().height = i162;
        ((FrameLayout.LayoutParams) j99Var32.getLayoutParams()).topMargin = i222;
        ((FrameLayout.LayoutParams) j99Var32.getLayoutParams()).leftMargin = i232;
        frameLayout.setPivotX(i6);
        frameLayout.setPivotY(i7);
    }

    public static String a() {
        return e() + "_" + e() + "_nolimit_pcache";
    }

    public static void b(boolean z) {
        int i = 0;
        while (i < 2) {
            l99 l99Var = i == 0 ? B : C;
            if (l99Var != null) {
                if (z) {
                    l99Var.c();
                } else {
                    l99Var.l = true;
                }
            }
            i++;
        }
        C = null;
        B = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x005a, code lost:
    
        if (r22 != 2) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0064, code lost:
    
        if (r1.isShowing() == false) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void d(e eVar, c99 c99Var, bh0 bh0Var, View view, float f, float f2, p99 p99Var, int i, int i2) {
        if (bh0Var == null || p99Var == null || eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        boolean z = true;
        if (gg7.g1().getBoolean("view_animations", true)) {
            if (i2 == 2 || i2 == 0) {
                d(eVar, null, bh0Var, view, 0.0f, 0.0f, p99Var, i, 1);
            }
            l99 l99Var = new l99(eVar.getParentActivity(), eVar, c99Var, bh0Var, view, f, f2, p99Var, i, i2, false);
            if (i2 == 1) {
                C = l99Var;
            } else {
                B = l99Var;
            }
            if (eVar instanceof wu1) {
                wu1 wu1Var = (wu1) eVar;
                if (i2 != 0) {
                }
                o8 o8Var = wu1Var.p9;
                if (o8Var != null) {
                }
            }
            z = false;
            l99Var.w = z;
            i99 i99Var = l99Var.i;
            if (z) {
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                layoutParams.height = -1;
                layoutParams.width = -1;
                layoutParams.type = 1000;
                layoutParams.flags = 65816;
                layoutParams.format = -3;
                WindowManager windowManager = eVar.getParentActivity().getWindowManager();
                l99Var.k = windowManager;
                pm.x3(windowManager, i99Var, layoutParams);
                l99Var.k.addView(i99Var, layoutParams);
            } else {
                ((FrameLayout) eVar.getParentActivity().getWindow().getDecorView()).addView(i99Var);
            }
            bh0Var.invalidate();
            if (!(bh0Var instanceof hc2) || ((hc2) bh0Var).getCurrentMessagesGroup() == null || bh0Var.getParent() == null) {
                return;
            }
            ((View) bh0Var.getParent()).invalidate();
        }
    }

    public static int e() {
        return (int) ((pm.M(40.0f) * 2.0f) / pm.p);
    }

    public static void f() {
        l99 l99Var = B;
        if (l99Var != null) {
            l99Var.s = true;
            l99Var.y = System.currentTimeMillis();
            if (B.a != 0 || System.currentTimeMillis() - E <= 200) {
                return;
            }
            E = System.currentTimeMillis();
            B.v.performHapticFeedback(3);
            return;
        }
        g();
        l99 l99Var2 = C;
        if (l99Var2 != null) {
            View view = l99Var2.v;
            if (view instanceof hc2) {
                ((hc2) view).R.b(l99Var2.p);
            } else if (view instanceof wl1) {
                ((wl1) view).d0.b(l99Var2.p);
            }
        }
    }

    public static void g() {
        l99 l99Var = C;
        if (l99Var == null || l99Var.s) {
            return;
        }
        l99Var.s = true;
        l99Var.y = System.currentTimeMillis();
        if (C.a != 1 || System.currentTimeMillis() - E <= 200) {
            return;
        }
        E = System.currentTimeMillis();
        View view = C.v;
        if (view != null) {
            view.performHapticFeedback(3);
        }
    }

    public final void c() {
        try {
            boolean z = this.w;
            i99 i99Var = this.i;
            if (z) {
                this.k.removeView(i99Var);
            } else {
                pm.F2(i99Var);
            }
        } catch (Exception unused) {
        }
    }
}
