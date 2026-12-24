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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class rf9 {
    public static rf9 B;
    public static rf9 C;
    public static int D;
    public static long E;
    public boolean A;
    public final int a;
    public final pf9 b;
    public final pf9 c;
    public final pf9 d;
    public final FrameLayout e;
    public final rf9 f;
    public float g;
    public float h;
    public final of9 i;
    public WindowManager k;
    public boolean l;
    public float m;
    public final int n;
    public final long o;
    public final vf9 p;
    public float q;
    public float r;
    public boolean s;
    public final ff9 t;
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
    public rf9(Context context, e eVar, hf9 hf9Var, View view, View view2, float f, float f2, vf9 vf9Var, int i, int i2, boolean z) {
        fc7 fc7Var;
        Context context2;
        e eVar2;
        View view3;
        tf9 tf9Var;
        long j;
        fc7 fc7Var2;
        hf9 hf9Var2;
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
        pf9 pf9Var;
        pf9 pf9Var2;
        TLRPC.TL_availableReaction tL_availableReaction;
        ?? r6;
        int i5;
        TLRPC.Document document;
        String m;
        int i6;
        int i7;
        zv1 zv1Var;
        int i8;
        TLRPC.TL_messageReactions tL_messageReactions;
        this.t = null;
        this.z = z;
        boolean z2 = view instanceof yd2;
        if (z2) {
            fc7Var = ((yd2) view).getMessageObject();
            this.n = fc7Var.i1();
            this.o = fc7Var.g1();
        } else if (view instanceof im1) {
            fc7Var = ((im1) view).getMessageObject();
            this.n = fc7Var.i1();
            this.o = 0L;
        } else {
            this.n = 0;
            this.o = 0L;
            fc7Var = null;
        }
        this.p = vf9Var;
        this.a = i2;
        this.v = view;
        tf9 k = z2 ? ((yd2) view).O.k(vf9Var) : view instanceof im1 ? ((im1) view).a0.k(vf9Var) : null;
        if (z && i2 == 2) {
            view3 = view2;
            tf9Var = k;
            j = 0;
            fc7Var2 = fc7Var;
            hf9Var2 = hf9Var;
            eVar2 = eVar;
            rf9 rf9Var = new rf9(context, eVar2, hf9Var2, view, view3, f, f2, vf9Var, i, 1, true);
            context2 = context;
            this.f = rf9Var;
            C = rf9Var;
        } else {
            context2 = context;
            eVar2 = eVar;
            view3 = view2;
            tf9Var = k;
            j = 0;
            fc7Var2 = fc7Var;
            hf9Var2 = hf9Var;
        }
        zv1 zv1Var2 = eVar2 instanceof zv1 ? (zv1) eVar2 : null;
        if (hf9Var2 != null) {
            cv cvVar = hf9Var2.b;
            int i9 = 0;
            while (true) {
                if (i9 >= cvVar.getChildCount()) {
                    break;
                }
                if ((cvVar.getChildAt(i9) instanceof ff9) && ((ff9) cvVar.getChildAt(i9)).e.equals(this.p)) {
                    this.t = (ff9) cvVar.getChildAt(i9);
                    break;
                }
                i9++;
            }
        }
        int i10 = 1;
        if (i2 == 1) {
            Random random = new Random();
            ArrayList<TLRPC.MessagePeerReaction> arrayList = (fc7Var2 == null || (tL_messageReactions = fc7Var2.k.reactions) == null) ? null : tL_messageReactions.recent_reactions;
            if (arrayList != null && zv1Var2 != null && zv1Var2.a() < j) {
                int i11 = 0;
                while (i11 < arrayList.size()) {
                    if (this.p.equals(arrayList.get(i11).reaction) && arrayList.get(i11).unread) {
                        ad0 ad0Var = new ad0((k0c) null);
                        i8 = i10;
                        ImageReceiver imageReceiver = new ImageReceiver(null);
                        long F1 = fc7.F1(arrayList.get(i11).peer_id);
                        if (F1 < j) {
                            TLRPC.Chat M0 = pk7.u1(i).M0(Long.valueOf(-F1));
                            if (M0 != null) {
                                ad0Var.p(M0);
                                imageReceiver.S(M0, ad0Var, null);
                                qf9 qf9Var = new qf9();
                                qf9Var.a = imageReceiver;
                                float f8 = 100.0f;
                                qf9Var.e = o40.B(Math.abs(random.nextInt() % 100), 100.0f, 0.1f, 0.3f);
                                qf9Var.h = o40.B(Math.abs(random.nextInt() % 100), 100.0f, 0.4f, 0.8f);
                                qf9Var.i = (Math.abs(random.nextInt() % 100) * 60) / 100.0f;
                                float f9 = 0.4f;
                                qf9Var.b = (int) o40.B(Math.abs(random.nextInt() % 100), 100.0f, 200.0f, 400.0f);
                                float f10 = 0.2f;
                                if (this.x.isEmpty()) {
                                    float f11 = 0.0f;
                                    float f12 = 0.0f;
                                    float f13 = 0.0f;
                                    int i12 = 0;
                                    while (i12 < 10) {
                                        zv1 zv1Var3 = zv1Var2;
                                        float A = ho4.A(Math.abs(random.nextInt() % 100), 0.6f, f8, f10);
                                        float A2 = ho4.A(Math.abs(random.nextInt() % 100), f9, f8, f10);
                                        float f14 = 2.1474836E9f;
                                        for (int i13 = 0; i13 < this.x.size(); i13++) {
                                            float f15 = ((qf9) this.x.get(i13)).f - A;
                                            float f16 = ((qf9) this.x.get(i13)).g - A2;
                                            float f17 = (f16 * f16) + (f15 * f15);
                                            if (f17 < f14) {
                                                f14 = f17;
                                            }
                                        }
                                        if (f14 > f13) {
                                            f12 = A2;
                                            f11 = A;
                                            f13 = f14;
                                        }
                                        i12++;
                                        zv1Var2 = zv1Var3;
                                        f8 = 100.0f;
                                        f10 = 0.2f;
                                        f9 = 0.4f;
                                    }
                                    zv1Var = zv1Var2;
                                    qf9Var.f = f11;
                                    qf9Var.g = f12;
                                } else {
                                    qf9Var.f = ho4.A(Math.abs(random.nextInt() % 100), 0.6f, 100.0f, 0.2f);
                                    qf9Var.g = (Math.abs(random.nextInt() % 100) * 0.4f) / 100.0f;
                                    zv1Var = zv1Var2;
                                }
                                this.x.add(qf9Var);
                            }
                            zv1Var = zv1Var2;
                        } else {
                            TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(F1));
                            if (Z1 != null) {
                                ad0Var.q(Z1);
                                imageReceiver.S(Z1, ad0Var, null);
                                qf9 qf9Var2 = new qf9();
                                qf9Var2.a = imageReceiver;
                                float f82 = 100.0f;
                                qf9Var2.e = o40.B(Math.abs(random.nextInt() % 100), 100.0f, 0.1f, 0.3f);
                                qf9Var2.h = o40.B(Math.abs(random.nextInt() % 100), 100.0f, 0.4f, 0.8f);
                                qf9Var2.i = (Math.abs(random.nextInt() % 100) * 60) / 100.0f;
                                float f92 = 0.4f;
                                qf9Var2.b = (int) o40.B(Math.abs(random.nextInt() % 100), 100.0f, 200.0f, 400.0f);
                                float f102 = 0.2f;
                                if (this.x.isEmpty()) {
                                }
                                this.x.add(qf9Var2);
                            }
                            zv1Var = zv1Var2;
                        }
                    } else {
                        zv1Var = zv1Var2;
                        i8 = i10;
                    }
                    i11++;
                    i10 = i8;
                    zv1Var2 = zv1Var;
                }
            }
        }
        zv1 zv1Var4 = zv1Var2;
        int i14 = i10;
        ff9 ff9Var = this.t;
        boolean z3 = (ff9Var == null && (f == 0.0f || f2 == 0.0f)) ? 0 : i14;
        if (view3 == null) {
            if (ff9Var != null) {
                ff9Var.getLocationOnScreen(this.j);
                float x = this.j[0] + this.t.b.getX();
                float y = this.j[i14] + this.t.b.getY();
                f3 = this.t.getScaleX() * this.t.b.getWidth();
                view4 = view;
                f4 = x;
                f5 = y;
            } else {
                if (tf9Var != null) {
                    view4 = view;
                    view4.getLocationInWindow(this.j);
                    float f18 = this.j[0];
                    ImageReceiver imageReceiver2 = tf9Var.B;
                    f6 = f18 + (imageReceiver2 == null ? 0.0f : imageReceiver2.L0);
                    f7 = r3[i14] + (imageReceiver2 == null ? 0.0f : imageReceiver2.M0);
                    if (imageReceiver2 != null) {
                        f3 = imageReceiver2.O0;
                    }
                } else {
                    view4 = view;
                    if (view4 != null) {
                        ((View) view4.getParent()).getLocationInWindow(this.j);
                        int[] iArr = this.j;
                        f6 = iArr[0] + f;
                        f7 = iArr[i14] + f2 + (view4 instanceof yd2 ? ((yd2) view4).W : 0);
                    } else {
                        f3 = 0.0f;
                        f4 = f;
                        f5 = f2;
                    }
                }
                f3 = 0.0f;
            }
            if (i2 != 2) {
                int M = bm.M((z && hqa.j()) ? 60.0f : 34.0f);
                round = (int) ((M * 2.0f) / bm.p);
                i3 = M;
            } else if (i2 != i14) {
                int M2 = bm.M(350.0f);
                Point point = bm.q;
                int round2 = Math.round(Math.min(M2, Math.min(point.x, point.y)) * 0.8f);
                round = (int) (Math.round(Math.min(bm.M(350.0f), Math.min(point.x, point.y)) * 0.7f) / bm.p);
                i3 = round2;
            } else if (z) {
                int M3 = bm.M(hqa.j() ? 240.0f : 140.0f);
                round = hqa.j() ? (int) ((bm.M(80.0f) * 2.0f) / bm.p) : e();
                i3 = M3;
            } else {
                i3 = bm.M(80.0f);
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
            fc7 fc7Var3 = fc7Var2;
            of9 of9Var = new of9(this, context2, eVar, view5, z, fc7Var3, zv1Var4, i4, i2, z3, f20, f4, f5, vf9Var);
            this.i = of9Var;
            pf9 pf9Var3 = new pf9(this, context2);
            this.b = pf9Var3;
            pf9Var = new pf9(this, context2);
            this.c = pf9Var;
            pf9Var2 = new pf9(this, context2);
            this.d = pf9Var2;
            tL_availableReaction = vf9Var.f == null ? (TLRPC.TL_availableReaction) uz6.e0(i).r.get(this.p.f) : null;
            if (tL_availableReaction == null) {
                r6 = 0;
                r6 = 0;
                r6 = 0;
                i5 = 1;
                int i18 = 2;
                if (i2 != 2) {
                    if ((i2 == 1 && nf6.e(4112)) || i2 == 0) {
                        if (i2 == 1) {
                            document = tL_availableReaction.around_animation;
                            m = a();
                        } else {
                            document = tL_availableReaction.effect_animation;
                            m = ho4.m(i17, i17, "_");
                        }
                        ImageReceiver imageReceiver3 = pf9Var3.getImageReceiver();
                        StringBuilder sb = new StringBuilder();
                        int i19 = D;
                        D = i19 + 1;
                        sb.append(i19);
                        sb.append("_");
                        imageReceiver3.v1 = nu9.l(sb, this.n, "_");
                        pf9Var3.j(gu5.b(document), m, null, null, 0, null);
                        pf9Var3.getImageReceiver().L(0);
                        pf9Var3.getImageReceiver().u0 = false;
                    }
                    if (pf9Var3.getImageReceiver().x() != null) {
                        pf9Var3.getImageReceiver().x().J(0, false, false);
                        pf9Var3.getImageReceiver().x().start();
                    }
                    i18 = 2;
                }
                if (i2 == i18) {
                    TLRPC.Document document2 = z ? tL_availableReaction.select_animation : tL_availableReaction.appear_animation;
                    ImageReceiver imageReceiver4 = pf9Var.getImageReceiver();
                    StringBuilder sb2 = new StringBuilder();
                    int i20 = D;
                    D = i20 + 1;
                    sb2.append(i20);
                    sb2.append("_");
                    imageReceiver4.v1 = nu9.l(sb2, this.n, "_");
                    pf9Var.j(gu5.b(document2), ho4.m(i15, i15, "_"), null, null, 0, null);
                } else if (i2 == 0) {
                    TLRPC.Document document3 = tL_availableReaction.activate_animation;
                    ImageReceiver imageReceiver5 = pf9Var.getImageReceiver();
                    StringBuilder sb3 = new StringBuilder();
                    int i21 = D;
                    D = i21 + 1;
                    sb3.append(i21);
                    sb3.append("_");
                    imageReceiver5.v1 = nu9.l(sb3, this.n, "_");
                    pf9Var.j(gu5.b(document3), ho4.m(i15, i15, "_"), null, null, 0, null);
                }
            } else {
                if (vf9Var.g == j) {
                    this.l = true;
                    return;
                }
                if (i2 == 0) {
                    i5 = 1;
                    qm qmVar = new qm(1, i, vf9Var.g);
                    qmVar.o(pf9Var);
                    pf9Var.I = qmVar;
                    if (pf9Var.K) {
                        qmVar.b(pf9Var);
                    }
                } else {
                    i5 = 1;
                    if (i2 == 2) {
                        qm qmVar2 = new qm(2, i, vf9Var.g);
                        qmVar2.o(pf9Var);
                        pf9Var.I = qmVar2;
                        if (pf9Var.K) {
                            qmVar2.b(pf9Var);
                        }
                    }
                }
                if (i2 == 0 || i2 == i5) {
                    qm qmVar3 = new qm(2, i, vf9Var.g);
                    qmVar3.setColorFilter(new PorterDuffColorFilter(fc7Var3 != null ? p0c.u0(fc7Var3.b6() ? fc7Var3.Y3() ? p0c.Dc : p0c.lk : fc7Var3.Y3() ? p0c.pk : p0c.ok, eVar != null ? eVar.getResourceProvider() : null) : -1, PorterDuff.Mode.SRC_IN));
                    boolean z4 = i2 == 0 ? i5 : 0;
                    pf9Var3.J = sm.a(qmVar3, z4, !z4);
                    r6 = 0;
                    of9Var.setClipChildren(false);
                } else {
                    r6 = 0;
                }
            }
            pf9Var.getImageReceiver().L(r6);
            pf9Var.getImageReceiver().u0 = r6;
            if (pf9Var.getImageReceiver().x() != null) {
                if (i2 == 2) {
                    pf9Var.getImageReceiver().x().J(pf9Var.getImageReceiver().x().e[r6] - i5, r6, r6);
                } else {
                    pf9Var.getImageReceiver().x().J(r6, r6, r6);
                    pf9Var.getImageReceiver().x().start();
                }
            }
            i6 = i16 - i4;
            i7 = i6 >> 1;
            i6 = i2 == i5 ? i7 : i6;
            frameLayout.addView(pf9Var);
            pf9Var.getLayoutParams().width = i4;
            pf9Var.getLayoutParams().height = i4;
            ((FrameLayout.LayoutParams) pf9Var.getLayoutParams()).topMargin = i7;
            ((FrameLayout.LayoutParams) pf9Var.getLayoutParams()).leftMargin = i6;
            if (i2 != i5 && !z) {
                if (tL_availableReaction != null) {
                    pf9Var2.getImageReceiver().b0(gu5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", null, "webp", tL_availableReaction, 1);
                }
                frameLayout.addView(pf9Var2);
                pf9Var2.getLayoutParams().width = i4;
                pf9Var2.getLayoutParams().height = i4;
                ((FrameLayout.LayoutParams) pf9Var2.getLayoutParams()).topMargin = i7;
                ((FrameLayout.LayoutParams) pf9Var2.getLayoutParams()).leftMargin = i6;
            }
            of9Var.addView(frameLayout);
            frameLayout.getLayoutParams().width = i16;
            frameLayout.getLayoutParams().height = i16;
            int i22 = -i7;
            ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).topMargin = i22;
            int i23 = -i6;
            ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).leftMargin = i23;
            of9Var.addView(pf9Var3);
            pf9Var3.getLayoutParams().width = i16;
            pf9Var3.getLayoutParams().height = i16;
            pf9Var3.getLayoutParams().width = i16;
            pf9Var3.getLayoutParams().height = i16;
            ((FrameLayout.LayoutParams) pf9Var3.getLayoutParams()).topMargin = i22;
            ((FrameLayout.LayoutParams) pf9Var3.getLayoutParams()).leftMargin = i23;
            frameLayout.setPivotX(i6);
            frameLayout.setPivotY(i7);
        }
        view3.getLocationOnScreen(this.j);
        int[] iArr2 = this.j;
        f6 = iArr2[0];
        f7 = iArr2[i14];
        f3 = view3.getScaleX() * view3.getWidth();
        if (view3 instanceof sba) {
            float f21 = ((sba) view3).F;
            if (f21 > 0.0f) {
                f3 = view3.getWidth() * ((f21 * 2.0f) + 1.0f);
                f6 = ho4.y(f3, view3.getWidth(), 2.0f, f6);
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
        fc7 fc7Var32 = fc7Var2;
        of9 of9Var2 = new of9(this, context2, eVar, view52, z, fc7Var32, zv1Var4, i4, i2, z3, f202, f4, f5, vf9Var);
        this.i = of9Var2;
        pf9 pf9Var32 = new pf9(this, context2);
        this.b = pf9Var32;
        pf9Var = new pf9(this, context2);
        this.c = pf9Var;
        pf9Var2 = new pf9(this, context2);
        this.d = pf9Var2;
        if (vf9Var.f == null) {
        }
        if (tL_availableReaction == null) {
        }
        pf9Var.getImageReceiver().L(r6);
        pf9Var.getImageReceiver().u0 = r6;
        if (pf9Var.getImageReceiver().x() != null) {
        }
        i6 = i162 - i4;
        i7 = i6 >> 1;
        if (i2 == i5) {
        }
        frameLayout.addView(pf9Var);
        pf9Var.getLayoutParams().width = i4;
        pf9Var.getLayoutParams().height = i4;
        ((FrameLayout.LayoutParams) pf9Var.getLayoutParams()).topMargin = i7;
        ((FrameLayout.LayoutParams) pf9Var.getLayoutParams()).leftMargin = i6;
        if (i2 != i5) {
            if (tL_availableReaction != null) {
            }
            frameLayout.addView(pf9Var2);
            pf9Var2.getLayoutParams().width = i4;
            pf9Var2.getLayoutParams().height = i4;
            ((FrameLayout.LayoutParams) pf9Var2.getLayoutParams()).topMargin = i7;
            ((FrameLayout.LayoutParams) pf9Var2.getLayoutParams()).leftMargin = i6;
        }
        of9Var2.addView(frameLayout);
        frameLayout.getLayoutParams().width = i162;
        frameLayout.getLayoutParams().height = i162;
        int i222 = -i7;
        ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).topMargin = i222;
        int i232 = -i6;
        ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).leftMargin = i232;
        of9Var2.addView(pf9Var32);
        pf9Var32.getLayoutParams().width = i162;
        pf9Var32.getLayoutParams().height = i162;
        pf9Var32.getLayoutParams().width = i162;
        pf9Var32.getLayoutParams().height = i162;
        ((FrameLayout.LayoutParams) pf9Var32.getLayoutParams()).topMargin = i222;
        ((FrameLayout.LayoutParams) pf9Var32.getLayoutParams()).leftMargin = i232;
        frameLayout.setPivotX(i6);
        frameLayout.setPivotY(i7);
    }

    public static String a() {
        return e() + "_" + e() + "_nolimit_pcache";
    }

    public static void b(boolean z) {
        int i = 0;
        while (i < 2) {
            rf9 rf9Var = i == 0 ? B : C;
            if (rf9Var != null) {
                if (z) {
                    rf9Var.c();
                } else {
                    rf9Var.l = true;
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
    public static void d(e eVar, hf9 hf9Var, rg0 rg0Var, View view, float f, float f2, vf9 vf9Var, int i, int i2) {
        if (rg0Var == null || vf9Var == null || eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        boolean z = true;
        if (pk7.e1().getBoolean("view_animations", true)) {
            if (i2 == 2 || i2 == 0) {
                d(eVar, null, rg0Var, view, 0.0f, 0.0f, vf9Var, i, 1);
            }
            rf9 rf9Var = new rf9(eVar.getParentActivity(), eVar, hf9Var, rg0Var, view, f, f2, vf9Var, i, i2, false);
            if (i2 == 1) {
                C = rf9Var;
            } else {
                B = rf9Var;
            }
            if (eVar instanceof zv1) {
                zv1 zv1Var = (zv1) eVar;
                if (i2 != 0) {
                }
                o8 o8Var = zv1Var.k9;
                if (o8Var != null) {
                }
            }
            z = false;
            rf9Var.w = z;
            of9 of9Var = rf9Var.i;
            if (z) {
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                layoutParams.height = -1;
                layoutParams.width = -1;
                layoutParams.type = 1000;
                layoutParams.flags = 65816;
                layoutParams.format = -3;
                WindowManager windowManager = eVar.getParentActivity().getWindowManager();
                rf9Var.k = windowManager;
                bm.w3(windowManager, of9Var, layoutParams);
                rf9Var.k.addView(of9Var, layoutParams);
            } else {
                ((FrameLayout) eVar.getParentActivity().getWindow().getDecorView()).addView(of9Var);
            }
            rg0Var.invalidate();
            if (!(rg0Var instanceof yd2) || ((yd2) rg0Var).getCurrentMessagesGroup() == null || rg0Var.getParent() == null) {
                return;
            }
            ((View) rg0Var.getParent()).invalidate();
        }
    }

    public static int e() {
        return (int) ((bm.M(40.0f) * 2.0f) / bm.p);
    }

    public static void f() {
        rf9 rf9Var = B;
        if (rf9Var != null) {
            rf9Var.s = true;
            rf9Var.y = System.currentTimeMillis();
            if (B.a != 0 || System.currentTimeMillis() - E <= 200) {
                return;
            }
            E = System.currentTimeMillis();
            B.v.performHapticFeedback(3);
            return;
        }
        g();
        rf9 rf9Var2 = C;
        if (rf9Var2 != null) {
            View view = rf9Var2.v;
            if (view instanceof yd2) {
                ((yd2) view).O.b(rf9Var2.p);
            } else if (view instanceof im1) {
                ((im1) view).a0.b(rf9Var2.p);
            }
        }
    }

    public static void g() {
        rf9 rf9Var = C;
        if (rf9Var == null || rf9Var.s) {
            return;
        }
        rf9Var.s = true;
        rf9Var.y = System.currentTimeMillis();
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
            of9 of9Var = this.i;
            if (z) {
                this.k.removeView(of9Var);
            } else {
                bm.F2(of9Var);
            }
        } catch (Exception unused) {
        }
    }
}
