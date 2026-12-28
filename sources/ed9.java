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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ed9 {
    public static ed9 B;
    public static ed9 C;
    public static int D;
    public static long E;
    public boolean A;
    public final int a;
    public final cd9 b;
    public final cd9 c;
    public final cd9 d;
    public final FrameLayout e;
    public final ed9 f;
    public float g;
    public float h;
    public final bd9 i;
    public WindowManager k;
    public boolean l;
    public float m;
    public final int n;
    public final long o;
    public final id9 p;
    public float q;
    public float r;
    public boolean s;
    public final tc9 t;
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
    public ed9(Context context, e eVar, vc9 vc9Var, View view, View view2, float f, float f2, id9 id9Var, int i, int i2, boolean z) {
        xa7 xa7Var;
        Context context2;
        e eVar2;
        View view3;
        gd9 gd9Var;
        long j;
        xa7 xa7Var2;
        vc9 vc9Var2;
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
        cd9 cd9Var;
        cd9 cd9Var2;
        dqb dqbVar;
        ?? r6;
        int i5;
        TLRPC.Document document;
        String o;
        int i6;
        int i7;
        yv1 yv1Var;
        int i8;
        qfc qfcVar;
        this.t = null;
        this.z = z;
        boolean z2 = view instanceof od2;
        if (z2) {
            xa7Var = ((od2) view).getMessageObject();
            this.n = xa7Var.j1();
            this.o = xa7Var.h1();
        } else if (view instanceof om1) {
            xa7Var = ((om1) view).getMessageObject();
            this.n = xa7Var.j1();
            this.o = 0L;
        } else {
            this.n = 0;
            this.o = 0L;
            xa7Var = null;
        }
        this.p = id9Var;
        this.a = i2;
        this.v = view;
        gd9 k = z2 ? ((od2) view).R.k(id9Var) : view instanceof om1 ? ((om1) view).d0.k(id9Var) : null;
        if (z && i2 == 2) {
            view3 = view2;
            gd9Var = k;
            j = 0;
            xa7Var2 = xa7Var;
            vc9Var2 = vc9Var;
            eVar2 = eVar;
            ed9 ed9Var = new ed9(context, eVar2, vc9Var2, view, view3, f, f2, id9Var, i, 1, true);
            context2 = context;
            this.f = ed9Var;
            C = ed9Var;
        } else {
            context2 = context;
            eVar2 = eVar;
            view3 = view2;
            gd9Var = k;
            j = 0;
            xa7Var2 = xa7Var;
            vc9Var2 = vc9Var;
        }
        yv1 yv1Var2 = eVar2 instanceof yv1 ? (yv1) eVar2 : null;
        if (vc9Var2 != null) {
            sc8 sc8Var = vc9Var2.b;
            int i9 = 0;
            while (true) {
                if (i9 >= sc8Var.getChildCount()) {
                    break;
                }
                if ((sc8Var.getChildAt(i9) instanceof tc9) && ((tc9) sc8Var.getChildAt(i9)).e.equals(this.p)) {
                    this.t = (tc9) sc8Var.getChildAt(i9);
                    break;
                }
                i9++;
            }
        }
        int i10 = 1;
        if (i2 == 1) {
            Random random = new Random();
            ArrayList<kfc> arrayList = (xa7Var2 == null || (qfcVar = xa7Var2.k.reactions) == null) ? null : qfcVar.recent_reactions;
            if (arrayList != null && yv1Var2 != null && yv1Var2.a() < j) {
                int i11 = 0;
                while (i11 < arrayList.size()) {
                    if (this.p.equals(arrayList.get(i11).reaction) && arrayList.get(i11).unread) {
                        sd0 sd0Var = new sd0((wie) null);
                        i8 = i10;
                        ImageReceiver imageReceiver = new ImageReceiver(null);
                        long G1 = xa7.G1(arrayList.get(i11).peer_id);
                        if (G1 < j) {
                            tub O0 = gj7.w1(i).O0(Long.valueOf(-G1));
                            if (O0 != null) {
                                sd0Var.o(O0);
                                imageReceiver.S(O0, sd0Var, null);
                                dd9 dd9Var = new dd9();
                                dd9Var.a = imageReceiver;
                                float f8 = 100.0f;
                                dd9Var.e = h50.B(Math.abs(random.nextInt() % 100), 100.0f, 0.1f, 0.3f);
                                dd9Var.h = h50.B(Math.abs(random.nextInt() % 100), 100.0f, 0.4f, 0.8f);
                                dd9Var.i = (Math.abs(random.nextInt() % 100) * 60) / 100.0f;
                                float f9 = 0.4f;
                                dd9Var.b = (int) h50.B(Math.abs(random.nextInt() % 100), 100.0f, 200.0f, 400.0f);
                                float f10 = 0.2f;
                                if (this.x.isEmpty()) {
                                    float f11 = 0.0f;
                                    float f12 = 0.0f;
                                    float f13 = 0.0f;
                                    int i12 = 0;
                                    while (i12 < 10) {
                                        yv1 yv1Var3 = yv1Var2;
                                        float d = ss6.d(Math.abs(random.nextInt() % 100), 0.6f, f8, f10);
                                        float d2 = ss6.d(Math.abs(random.nextInt() % 100), f9, f8, f10);
                                        float f14 = 2.1474836E9f;
                                        for (int i13 = 0; i13 < this.x.size(); i13++) {
                                            float f15 = ((dd9) this.x.get(i13)).f - d;
                                            float f16 = ((dd9) this.x.get(i13)).g - d2;
                                            float f17 = (f16 * f16) + (f15 * f15);
                                            if (f17 < f14) {
                                                f14 = f17;
                                            }
                                        }
                                        if (f14 > f13) {
                                            f12 = d2;
                                            f11 = d;
                                            f13 = f14;
                                        }
                                        i12++;
                                        yv1Var2 = yv1Var3;
                                        f8 = 100.0f;
                                        f10 = 0.2f;
                                        f9 = 0.4f;
                                    }
                                    yv1Var = yv1Var2;
                                    dd9Var.f = f11;
                                    dd9Var.g = f12;
                                } else {
                                    dd9Var.f = ss6.d(Math.abs(random.nextInt() % 100), 0.6f, 100.0f, 0.2f);
                                    dd9Var.g = (Math.abs(random.nextInt() % 100) * 0.4f) / 100.0f;
                                    yv1Var = yv1Var2;
                                }
                                this.x.add(dd9Var);
                            }
                            yv1Var = yv1Var2;
                        } else {
                            qzc b2 = gj7.w1(i).b2(Long.valueOf(G1));
                            if (b2 != null) {
                                sd0Var.p(b2);
                                imageReceiver.S(b2, sd0Var, null);
                                dd9 dd9Var2 = new dd9();
                                dd9Var2.a = imageReceiver;
                                float f82 = 100.0f;
                                dd9Var2.e = h50.B(Math.abs(random.nextInt() % 100), 100.0f, 0.1f, 0.3f);
                                dd9Var2.h = h50.B(Math.abs(random.nextInt() % 100), 100.0f, 0.4f, 0.8f);
                                dd9Var2.i = (Math.abs(random.nextInt() % 100) * 60) / 100.0f;
                                float f92 = 0.4f;
                                dd9Var2.b = (int) h50.B(Math.abs(random.nextInt() % 100), 100.0f, 200.0f, 400.0f);
                                float f102 = 0.2f;
                                if (this.x.isEmpty()) {
                                }
                                this.x.add(dd9Var2);
                            }
                            yv1Var = yv1Var2;
                        }
                    } else {
                        yv1Var = yv1Var2;
                        i8 = i10;
                    }
                    i11++;
                    i10 = i8;
                    yv1Var2 = yv1Var;
                }
            }
        }
        yv1 yv1Var4 = yv1Var2;
        int i14 = i10;
        tc9 tc9Var = this.t;
        boolean z3 = (tc9Var == null && (f == 0.0f || f2 == 0.0f)) ? 0 : i14;
        if (view3 == null) {
            if (tc9Var != null) {
                tc9Var.getLocationOnScreen(this.j);
                float x = this.j[0] + this.t.b.getX();
                float y = this.j[i14] + this.t.b.getY();
                f3 = this.t.getScaleX() * this.t.b.getWidth();
                view4 = view;
                f4 = x;
                f5 = y;
            } else {
                if (gd9Var != null) {
                    view4 = view;
                    view4.getLocationInWindow(this.j);
                    float f18 = this.j[0];
                    ImageReceiver imageReceiver2 = gd9Var.B;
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
                        f7 = iArr[i14] + f2 + (view4 instanceof od2 ? ((od2) view4).c0 : 0);
                    } else {
                        f3 = 0.0f;
                        f4 = f;
                        f5 = f2;
                    }
                }
                f3 = 0.0f;
            }
            if (i2 != 2) {
                int M = nm.M((z && fna.j()) ? 60.0f : 34.0f);
                round = (int) ((M * 2.0f) / nm.p);
                i3 = M;
            } else if (i2 != i14) {
                int M2 = nm.M(350.0f);
                Point point = nm.q;
                int round2 = Math.round(Math.min(M2, Math.min(point.x, point.y)) * 0.8f);
                round = (int) (Math.round(Math.min(nm.M(350.0f), Math.min(point.x, point.y)) * 0.7f) / nm.p);
                i3 = round2;
            } else if (z) {
                int M3 = nm.M(fna.j() ? 240.0f : 140.0f);
                round = fna.j() ? (int) ((nm.M(80.0f) * 2.0f) / nm.p) : e();
                i3 = M3;
            } else {
                i3 = nm.M(80.0f);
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
            xa7 xa7Var3 = xa7Var2;
            bd9 bd9Var = new bd9(this, context2, eVar, view5, z, xa7Var3, yv1Var4, i4, i2, z3, f20, f4, f5, id9Var);
            this.i = bd9Var;
            cd9 cd9Var3 = new cd9(this, context2);
            this.b = cd9Var3;
            cd9Var = new cd9(this, context2);
            this.c = cd9Var;
            cd9Var2 = new cd9(this, context2);
            this.d = cd9Var2;
            dqbVar = id9Var.f == null ? (dqb) sy6.e0(i).r.get(this.p.f) : null;
            if (dqbVar == null) {
                r6 = 0;
                r6 = 0;
                r6 = 0;
                i5 = 1;
                int i18 = 2;
                if (i2 != 2) {
                    if ((i2 == 1 && crh.e(4112)) || i2 == 0) {
                        if (i2 == 1) {
                            document = dqbVar.around_animation;
                            o = a();
                        } else {
                            document = dqbVar.effect_animation;
                            o = rh4.o(i17, i17, "_");
                        }
                        ImageReceiver imageReceiver3 = cd9Var3.getImageReceiver();
                        StringBuilder sb = new StringBuilder();
                        int i19 = D;
                        D = i19 + 1;
                        sb.append(i19);
                        sb.append("_");
                        imageReceiver3.y1 = emb.k(sb, this.n, "_");
                        cd9Var3.i(yt5.b(document), o, null, null, 0, null);
                        cd9Var3.getImageReceiver().L(0);
                        cd9Var3.getImageReceiver().x0 = false;
                    }
                    if (cd9Var3.getImageReceiver().x() != null) {
                        cd9Var3.getImageReceiver().x().J(0, false, false);
                        cd9Var3.getImageReceiver().x().start();
                    }
                    i18 = 2;
                }
                if (i2 == i18) {
                    TLRPC.Document document2 = z ? dqbVar.select_animation : dqbVar.appear_animation;
                    ImageReceiver imageReceiver4 = cd9Var.getImageReceiver();
                    StringBuilder sb2 = new StringBuilder();
                    int i20 = D;
                    D = i20 + 1;
                    sb2.append(i20);
                    sb2.append("_");
                    imageReceiver4.y1 = emb.k(sb2, this.n, "_");
                    cd9Var.i(yt5.b(document2), rh4.o(i15, i15, "_"), null, null, 0, null);
                } else if (i2 == 0) {
                    TLRPC.Document document3 = dqbVar.activate_animation;
                    ImageReceiver imageReceiver5 = cd9Var.getImageReceiver();
                    StringBuilder sb3 = new StringBuilder();
                    int i21 = D;
                    D = i21 + 1;
                    sb3.append(i21);
                    sb3.append("_");
                    imageReceiver5.y1 = emb.k(sb3, this.n, "_");
                    cd9Var.i(yt5.b(document3), rh4.o(i15, i15, "_"), null, null, 0, null);
                }
            } else {
                if (id9Var.g == j) {
                    this.l = true;
                    return;
                }
                if (i2 == 0) {
                    i5 = 1;
                    cn cnVar = new cn(1, i, id9Var.g);
                    cnVar.o(cd9Var);
                    cd9Var.L = cnVar;
                    if (cd9Var.N) {
                        cnVar.b(cd9Var);
                    }
                } else {
                    i5 = 1;
                    if (i2 == 2) {
                        cn cnVar2 = new cn(2, i, id9Var.g);
                        cnVar2.o(cd9Var);
                        cd9Var.L = cnVar2;
                        if (cd9Var.N) {
                            cnVar2.b(cd9Var);
                        }
                    }
                }
                if (i2 == 0 || i2 == i5) {
                    cn cnVar3 = new cn(2, i, id9Var.g);
                    cnVar3.setColorFilter(new PorterDuffColorFilter(xa7Var3 != null ? aje.u0(xa7Var3.e6() ? xa7Var3.b4() ? aje.Dc : aje.lk : xa7Var3.b4() ? aje.pk : aje.ok, eVar != null ? eVar.getResourceProvider() : null) : -1, PorterDuff.Mode.SRC_IN));
                    boolean z4 = i2 == 0 ? i5 : 0;
                    cd9Var3.M = en.a(cnVar3, z4, !z4);
                    r6 = 0;
                    bd9Var.setClipChildren(false);
                } else {
                    r6 = 0;
                }
            }
            cd9Var.getImageReceiver().L(r6);
            cd9Var.getImageReceiver().x0 = r6;
            if (cd9Var.getImageReceiver().x() != null) {
                if (i2 == 2) {
                    cd9Var.getImageReceiver().x().J(cd9Var.getImageReceiver().x().e[r6] - i5, r6, r6);
                } else {
                    cd9Var.getImageReceiver().x().J(r6, r6, r6);
                    cd9Var.getImageReceiver().x().start();
                }
            }
            i6 = i16 - i4;
            i7 = i6 >> 1;
            i6 = i2 == i5 ? i7 : i6;
            frameLayout.addView(cd9Var);
            cd9Var.getLayoutParams().width = i4;
            cd9Var.getLayoutParams().height = i4;
            ((FrameLayout.LayoutParams) cd9Var.getLayoutParams()).topMargin = i7;
            ((FrameLayout.LayoutParams) cd9Var.getLayoutParams()).leftMargin = i6;
            if (i2 != i5 && !z) {
                if (dqbVar != null) {
                    cd9Var2.getImageReceiver().b0(yt5.b(dqbVar.center_icon), "40_40_lastreactframe", null, "webp", dqbVar, 1);
                }
                frameLayout.addView(cd9Var2);
                cd9Var2.getLayoutParams().width = i4;
                cd9Var2.getLayoutParams().height = i4;
                ((FrameLayout.LayoutParams) cd9Var2.getLayoutParams()).topMargin = i7;
                ((FrameLayout.LayoutParams) cd9Var2.getLayoutParams()).leftMargin = i6;
            }
            bd9Var.addView(frameLayout);
            frameLayout.getLayoutParams().width = i16;
            frameLayout.getLayoutParams().height = i16;
            int i22 = -i7;
            ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).topMargin = i22;
            int i23 = -i6;
            ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).leftMargin = i23;
            bd9Var.addView(cd9Var3);
            cd9Var3.getLayoutParams().width = i16;
            cd9Var3.getLayoutParams().height = i16;
            cd9Var3.getLayoutParams().width = i16;
            cd9Var3.getLayoutParams().height = i16;
            ((FrameLayout.LayoutParams) cd9Var3.getLayoutParams()).topMargin = i22;
            ((FrameLayout.LayoutParams) cd9Var3.getLayoutParams()).leftMargin = i23;
            frameLayout.setPivotX(i6);
            frameLayout.setPivotY(i7);
        }
        view3.getLocationOnScreen(this.j);
        int[] iArr2 = this.j;
        f6 = iArr2[0];
        f7 = iArr2[i14];
        f3 = view3.getScaleX() * view3.getWidth();
        if (view3 instanceof f9a) {
            float f21 = ((f9a) view3).I;
            if (f21 > 0.0f) {
                f3 = view3.getWidth() * ((f21 * 2.0f) + 1.0f);
                f6 = rh4.y(f3, view3.getWidth(), 2.0f, f6);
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
        xa7 xa7Var32 = xa7Var2;
        bd9 bd9Var2 = new bd9(this, context2, eVar, view52, z, xa7Var32, yv1Var4, i4, i2, z3, f202, f4, f5, id9Var);
        this.i = bd9Var2;
        cd9 cd9Var32 = new cd9(this, context2);
        this.b = cd9Var32;
        cd9Var = new cd9(this, context2);
        this.c = cd9Var;
        cd9Var2 = new cd9(this, context2);
        this.d = cd9Var2;
        if (id9Var.f == null) {
        }
        if (dqbVar == null) {
        }
        cd9Var.getImageReceiver().L(r6);
        cd9Var.getImageReceiver().x0 = r6;
        if (cd9Var.getImageReceiver().x() != null) {
        }
        i6 = i162 - i4;
        i7 = i6 >> 1;
        if (i2 == i5) {
        }
        frameLayout.addView(cd9Var);
        cd9Var.getLayoutParams().width = i4;
        cd9Var.getLayoutParams().height = i4;
        ((FrameLayout.LayoutParams) cd9Var.getLayoutParams()).topMargin = i7;
        ((FrameLayout.LayoutParams) cd9Var.getLayoutParams()).leftMargin = i6;
        if (i2 != i5) {
            if (dqbVar != null) {
            }
            frameLayout.addView(cd9Var2);
            cd9Var2.getLayoutParams().width = i4;
            cd9Var2.getLayoutParams().height = i4;
            ((FrameLayout.LayoutParams) cd9Var2.getLayoutParams()).topMargin = i7;
            ((FrameLayout.LayoutParams) cd9Var2.getLayoutParams()).leftMargin = i6;
        }
        bd9Var2.addView(frameLayout);
        frameLayout.getLayoutParams().width = i162;
        frameLayout.getLayoutParams().height = i162;
        int i222 = -i7;
        ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).topMargin = i222;
        int i232 = -i6;
        ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).leftMargin = i232;
        bd9Var2.addView(cd9Var32);
        cd9Var32.getLayoutParams().width = i162;
        cd9Var32.getLayoutParams().height = i162;
        cd9Var32.getLayoutParams().width = i162;
        cd9Var32.getLayoutParams().height = i162;
        ((FrameLayout.LayoutParams) cd9Var32.getLayoutParams()).topMargin = i222;
        ((FrameLayout.LayoutParams) cd9Var32.getLayoutParams()).leftMargin = i232;
        frameLayout.setPivotX(i6);
        frameLayout.setPivotY(i7);
    }

    public static String a() {
        return e() + "_" + e() + "_nolimit_pcache";
    }

    public static void b(boolean z) {
        int i = 0;
        while (i < 2) {
            ed9 ed9Var = i == 0 ? B : C;
            if (ed9Var != null) {
                if (z) {
                    ed9Var.c();
                } else {
                    ed9Var.l = true;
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
    public static void d(e eVar, vc9 vc9Var, hh0 hh0Var, View view, float f, float f2, id9 id9Var, int i, int i2) {
        if (hh0Var == null || id9Var == null || eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        boolean z = true;
        if (gj7.g1().getBoolean("view_animations", true)) {
            if (i2 == 2 || i2 == 0) {
                d(eVar, null, hh0Var, view, 0.0f, 0.0f, id9Var, i, 1);
            }
            ed9 ed9Var = new ed9(eVar.getParentActivity(), eVar, vc9Var, hh0Var, view, f, f2, id9Var, i, i2, false);
            if (i2 == 1) {
                C = ed9Var;
            } else {
                B = ed9Var;
            }
            if (eVar instanceof yv1) {
                yv1 yv1Var = (yv1) eVar;
                if (i2 != 0) {
                }
                m8 m8Var = yv1Var.p9;
                if (m8Var != null) {
                }
            }
            z = false;
            ed9Var.w = z;
            bd9 bd9Var = ed9Var.i;
            if (z) {
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                layoutParams.height = -1;
                layoutParams.width = -1;
                layoutParams.type = 1000;
                layoutParams.flags = 65816;
                layoutParams.format = -3;
                WindowManager windowManager = eVar.getParentActivity().getWindowManager();
                ed9Var.k = windowManager;
                nm.x3(windowManager, bd9Var, layoutParams);
                ed9Var.k.addView(bd9Var, layoutParams);
            } else {
                ((FrameLayout) eVar.getParentActivity().getWindow().getDecorView()).addView(bd9Var);
            }
            hh0Var.invalidate();
            if (!(hh0Var instanceof od2) || ((od2) hh0Var).getCurrentMessagesGroup() == null || hh0Var.getParent() == null) {
                return;
            }
            ((View) hh0Var.getParent()).invalidate();
        }
    }

    public static int e() {
        return (int) ((nm.M(40.0f) * 2.0f) / nm.p);
    }

    public static void f() {
        ed9 ed9Var = B;
        if (ed9Var != null) {
            ed9Var.s = true;
            ed9Var.y = System.currentTimeMillis();
            if (B.a != 0 || System.currentTimeMillis() - E <= 200) {
                return;
            }
            E = System.currentTimeMillis();
            B.v.performHapticFeedback(3);
            return;
        }
        g();
        ed9 ed9Var2 = C;
        if (ed9Var2 != null) {
            View view = ed9Var2.v;
            if (view instanceof od2) {
                ((od2) view).R.b(ed9Var2.p);
            } else if (view instanceof om1) {
                ((om1) view).d0.b(ed9Var2.p);
            }
        }
    }

    public static void g() {
        ed9 ed9Var = C;
        if (ed9Var == null || ed9Var.s) {
            return;
        }
        ed9Var.s = true;
        ed9Var.y = System.currentTimeMillis();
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
            bd9 bd9Var = this.i;
            if (z) {
                this.k.removeView(bd9Var);
            } else {
                nm.F2(bd9Var);
            }
        } catch (Exception unused) {
        }
    }
}
