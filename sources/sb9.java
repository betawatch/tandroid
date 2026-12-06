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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class sb9 {
    public static sb9 B;
    public static sb9 C;
    public static int D;
    public static long E;
    public boolean A;
    public final int a;
    public final qb9 b;
    public final qb9 c;
    public final qb9 d;
    public final FrameLayout e;
    public final sb9 f;
    public float g;
    public float h;
    public final pb9 i;
    public WindowManager k;
    public boolean l;
    public float m;
    public final int n;
    public final long o;
    public final wb9 p;
    public float q;
    public float r;
    public boolean s;
    public final gb9 t;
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
    public sb9(Context context, e eVar, ib9 ib9Var, View view, View view2, float f, float f2, wb9 wb9Var, int i, int i2, boolean z) {
        k97 k97Var;
        Context context2;
        e eVar2;
        View view3;
        ub9 ub9Var;
        long j;
        k97 k97Var2;
        ib9 ib9Var2;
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
        qb9 qb9Var;
        qb9 qb9Var2;
        TLRPC.TL_availableReaction tL_availableReaction;
        ?? r6;
        int i5;
        TLRPC.Document document;
        String m;
        int i6;
        int i7;
        gw1 gw1Var;
        int i8;
        TLRPC.TL_messageReactions tL_messageReactions;
        this.t = null;
        this.z = z;
        boolean z2 = view instanceof qd2;
        if (z2) {
            k97Var = ((qd2) view).getMessageObject();
            this.n = k97Var.f1();
            this.o = k97Var.d1();
        } else if (view instanceof km1) {
            k97Var = ((km1) view).getMessageObject();
            this.n = k97Var.f1();
            this.o = 0L;
        } else {
            this.n = 0;
            this.o = 0L;
            k97Var = null;
        }
        this.p = wb9Var;
        this.a = i2;
        this.v = view;
        ub9 k = z2 ? ((qd2) view).N.k(wb9Var) : view instanceof km1 ? ((km1) view).E0.k(wb9Var) : null;
        if (z && i2 == 2) {
            view3 = view2;
            ub9Var = k;
            j = 0;
            k97Var2 = k97Var;
            ib9Var2 = ib9Var;
            eVar2 = eVar;
            sb9 sb9Var = new sb9(context, eVar2, ib9Var2, view, view3, f, f2, wb9Var, i, 1, true);
            context2 = context;
            this.f = sb9Var;
            C = sb9Var;
        } else {
            context2 = context;
            eVar2 = eVar;
            view3 = view2;
            ub9Var = k;
            j = 0;
            k97Var2 = k97Var;
            ib9Var2 = ib9Var;
        }
        gw1 gw1Var2 = eVar2 instanceof gw1 ? (gw1) eVar2 : null;
        if (ib9Var2 != null) {
            xu xuVar = ib9Var2.b;
            int i9 = 0;
            while (true) {
                if (i9 >= xuVar.getChildCount()) {
                    break;
                }
                if ((xuVar.getChildAt(i9) instanceof gb9) && ((gb9) xuVar.getChildAt(i9)).e.equals(this.p)) {
                    this.t = (gb9) xuVar.getChildAt(i9);
                    break;
                }
                i9++;
            }
        }
        int i10 = 1;
        if (i2 == 1) {
            Random random = new Random();
            ArrayList<TLRPC.MessagePeerReaction> arrayList = (k97Var2 == null || (tL_messageReactions = k97Var2.k.reactions) == null) ? null : tL_messageReactions.recent_reactions;
            if (arrayList != null && gw1Var2 != null && gw1Var2.a() < j) {
                int i11 = 0;
                while (i11 < arrayList.size()) {
                    if (this.p.equals(arrayList.get(i11).reaction) && arrayList.get(i11).unread) {
                        uc0 uc0Var = new uc0((nvb) null);
                        i8 = i10;
                        ImageReceiver imageReceiver = new ImageReceiver(null);
                        long C1 = k97.C1(arrayList.get(i11).peer_id);
                        if (C1 < j) {
                            TLRPC.Chat M0 = qh7.s1(i).M0(Long.valueOf(-C1));
                            if (M0 != null) {
                                uc0Var.p(M0);
                                imageReceiver.U(M0, uc0Var, null);
                                rb9 rb9Var = new rb9();
                                rb9Var.a = imageReceiver;
                                float f8 = 100.0f;
                                rb9Var.e = f10.B(Math.abs(random.nextInt() % 100), 100.0f, 0.1f, 0.3f);
                                rb9Var.h = f10.B(Math.abs(random.nextInt() % 100), 100.0f, 0.4f, 0.8f);
                                rb9Var.i = (Math.abs(random.nextInt() % 100) * 60) / 100.0f;
                                float f9 = 0.4f;
                                rb9Var.b = (int) f10.B(Math.abs(random.nextInt() % 100), 100.0f, 200.0f, 400.0f);
                                float f10 = 0.2f;
                                if (this.x.isEmpty()) {
                                    float f11 = 0.0f;
                                    float f12 = 0.0f;
                                    float f13 = 0.0f;
                                    int i12 = 0;
                                    while (i12 < 10) {
                                        gw1 gw1Var3 = gw1Var2;
                                        float d = ez6.d(Math.abs(random.nextInt() % 100), 0.6f, f8, f10);
                                        float d2 = ez6.d(Math.abs(random.nextInt() % 100), f9, f8, f10);
                                        float f14 = 2.1474836E9f;
                                        for (int i13 = 0; i13 < this.x.size(); i13++) {
                                            float f15 = ((rb9) this.x.get(i13)).f - d;
                                            float f16 = ((rb9) this.x.get(i13)).g - d2;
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
                                        gw1Var2 = gw1Var3;
                                        f8 = 100.0f;
                                        f10 = 0.2f;
                                        f9 = 0.4f;
                                    }
                                    gw1Var = gw1Var2;
                                    rb9Var.f = f11;
                                    rb9Var.g = f12;
                                } else {
                                    rb9Var.f = ez6.d(Math.abs(random.nextInt() % 100), 0.6f, 100.0f, 0.2f);
                                    rb9Var.g = (Math.abs(random.nextInt() % 100) * 0.4f) / 100.0f;
                                    gw1Var = gw1Var2;
                                }
                                this.x.add(rb9Var);
                            }
                            gw1Var = gw1Var2;
                        } else {
                            TLRPC.User X1 = qh7.s1(i).X1(Long.valueOf(C1));
                            if (X1 != null) {
                                uc0Var.q(X1);
                                imageReceiver.U(X1, uc0Var, null);
                                rb9 rb9Var2 = new rb9();
                                rb9Var2.a = imageReceiver;
                                float f82 = 100.0f;
                                rb9Var2.e = f10.B(Math.abs(random.nextInt() % 100), 100.0f, 0.1f, 0.3f);
                                rb9Var2.h = f10.B(Math.abs(random.nextInt() % 100), 100.0f, 0.4f, 0.8f);
                                rb9Var2.i = (Math.abs(random.nextInt() % 100) * 60) / 100.0f;
                                float f92 = 0.4f;
                                rb9Var2.b = (int) f10.B(Math.abs(random.nextInt() % 100), 100.0f, 200.0f, 400.0f);
                                float f102 = 0.2f;
                                if (this.x.isEmpty()) {
                                }
                                this.x.add(rb9Var2);
                            }
                            gw1Var = gw1Var2;
                        }
                    } else {
                        gw1Var = gw1Var2;
                        i8 = i10;
                    }
                    i11++;
                    i10 = i8;
                    gw1Var2 = gw1Var;
                }
            }
        }
        gw1 gw1Var4 = gw1Var2;
        int i14 = i10;
        gb9 gb9Var = this.t;
        boolean z3 = (gb9Var == null && (f == 0.0f || f2 == 0.0f)) ? 0 : i14;
        if (view3 == null) {
            if (gb9Var != null) {
                gb9Var.getLocationOnScreen(this.j);
                float x = this.j[0] + this.t.b.getX();
                float y = this.j[i14] + this.t.b.getY();
                f3 = this.t.getScaleX() * this.t.b.getWidth();
                view4 = view;
                f4 = x;
                f5 = y;
            } else {
                if (ub9Var != null) {
                    view4 = view;
                    view4.getLocationInWindow(this.j);
                    float f18 = this.j[0];
                    ImageReceiver imageReceiver2 = ub9Var.B;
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
                        f7 = iArr[i14] + f2 + (view4 instanceof qd2 ? ((qd2) view4).V : 0);
                    } else {
                        f3 = 0.0f;
                        f4 = f;
                        f5 = f2;
                    }
                }
                f3 = 0.0f;
            }
            if (i2 != 2) {
                int M = ul.M((z && fma.j()) ? 60.0f : 34.0f);
                round = (int) ((M * 2.0f) / ul.p);
                i3 = M;
            } else if (i2 != i14) {
                int M2 = ul.M(350.0f);
                Point point = ul.q;
                int round2 = Math.round(Math.min(M2, Math.min(point.x, point.y)) * 0.8f);
                round = (int) (Math.round(Math.min(ul.M(350.0f), Math.min(point.x, point.y)) * 0.7f) / ul.p);
                i3 = round2;
            } else if (z) {
                int M3 = ul.M(fma.j() ? 240.0f : 140.0f);
                round = fma.j() ? (int) ((ul.M(80.0f) * 2.0f) / ul.p) : e();
                i3 = M3;
            } else {
                i3 = ul.M(80.0f);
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
            k97 k97Var3 = k97Var2;
            pb9 pb9Var = new pb9(this, context2, eVar, view5, z, k97Var3, gw1Var4, i4, i2, z3, f20, f4, f5, wb9Var);
            this.i = pb9Var;
            qb9 qb9Var3 = new qb9(this, context2);
            this.b = qb9Var3;
            qb9Var = new qb9(this, context2);
            this.c = qb9Var;
            qb9Var2 = new qb9(this, context2);
            this.d = qb9Var2;
            tL_availableReaction = wb9Var.f == null ? (TLRPC.TL_availableReaction) yw6.d0(i).r.get(this.p.f) : null;
            if (tL_availableReaction == null) {
                r6 = 0;
                r6 = 0;
                r6 = 0;
                i5 = 1;
                int i18 = 2;
                if (i2 != 2) {
                    if ((i2 == 1 && wc6.e(4112)) || i2 == 0) {
                        if (i2 == 1) {
                            document = tL_availableReaction.around_animation;
                            m = a();
                        } else {
                            document = tL_availableReaction.effect_animation;
                            m = xg4.m(i17, i17, "_");
                        }
                        ImageReceiver imageReceiver3 = qb9Var3.getImageReceiver();
                        StringBuilder sb = new StringBuilder();
                        int i19 = D;
                        D = i19 + 1;
                        sb.append(i19);
                        sb.append("_");
                        imageReceiver3.w1 = to9.l(sb, this.n, "_");
                        qb9Var3.j(sr5.b(document), m, null, null, 0, null);
                        qb9Var3.getImageReceiver().M(0);
                        qb9Var3.getImageReceiver().u0 = false;
                    }
                    if (qb9Var3.getImageReceiver().y() != null) {
                        qb9Var3.getImageReceiver().y().J(0, false, false);
                        qb9Var3.getImageReceiver().y().start();
                    }
                    i18 = 2;
                }
                if (i2 == i18) {
                    TLRPC.Document document2 = z ? tL_availableReaction.select_animation : tL_availableReaction.appear_animation;
                    ImageReceiver imageReceiver4 = qb9Var.getImageReceiver();
                    StringBuilder sb2 = new StringBuilder();
                    int i20 = D;
                    D = i20 + 1;
                    sb2.append(i20);
                    sb2.append("_");
                    imageReceiver4.w1 = to9.l(sb2, this.n, "_");
                    qb9Var.j(sr5.b(document2), xg4.m(i15, i15, "_"), null, null, 0, null);
                } else if (i2 == 0) {
                    TLRPC.Document document3 = tL_availableReaction.activate_animation;
                    ImageReceiver imageReceiver5 = qb9Var.getImageReceiver();
                    StringBuilder sb3 = new StringBuilder();
                    int i21 = D;
                    D = i21 + 1;
                    sb3.append(i21);
                    sb3.append("_");
                    imageReceiver5.w1 = to9.l(sb3, this.n, "_");
                    qb9Var.j(sr5.b(document3), xg4.m(i15, i15, "_"), null, null, 0, null);
                }
            } else {
                if (wb9Var.g == j) {
                    this.l = true;
                    return;
                }
                if (i2 == 0) {
                    i5 = 1;
                    jm jmVar = new jm(1, i, wb9Var.g);
                    jmVar.o(qb9Var);
                    qb9Var.I = jmVar;
                    if (qb9Var.K) {
                        jmVar.b(qb9Var);
                    }
                } else {
                    i5 = 1;
                    if (i2 == 2) {
                        jm jmVar2 = new jm(2, i, wb9Var.g);
                        jmVar2.o(qb9Var);
                        qb9Var.I = jmVar2;
                        if (qb9Var.K) {
                            jmVar2.b(qb9Var);
                        }
                    }
                }
                if (i2 == 0 || i2 == i5) {
                    jm jmVar3 = new jm(2, i, wb9Var.g);
                    jmVar3.setColorFilter(new PorterDuffColorFilter(k97Var3 != null ? svb.w0(k97Var3.Q5() ? k97Var3.P3() ? svb.Jc : svb.rk : k97Var3.P3() ? svb.vk : svb.uk, eVar != null ? eVar.getResourceProvider() : null) : -1, PorterDuff.Mode.SRC_IN));
                    boolean z4 = i2 == 0 ? i5 : 0;
                    qb9Var3.J = lm.a(jmVar3, z4, !z4);
                    r6 = 0;
                    pb9Var.setClipChildren(false);
                } else {
                    r6 = 0;
                }
            }
            qb9Var.getImageReceiver().M(r6);
            qb9Var.getImageReceiver().u0 = r6;
            if (qb9Var.getImageReceiver().y() != null) {
                if (i2 == 2) {
                    qb9Var.getImageReceiver().y().J(qb9Var.getImageReceiver().y().e[r6] - i5, r6, r6);
                } else {
                    qb9Var.getImageReceiver().y().J(r6, r6, r6);
                    qb9Var.getImageReceiver().y().start();
                }
            }
            i6 = i16 - i4;
            i7 = i6 >> 1;
            i6 = i2 == i5 ? i7 : i6;
            frameLayout.addView(qb9Var);
            qb9Var.getLayoutParams().width = i4;
            qb9Var.getLayoutParams().height = i4;
            ((FrameLayout.LayoutParams) qb9Var.getLayoutParams()).topMargin = i7;
            ((FrameLayout.LayoutParams) qb9Var.getLayoutParams()).leftMargin = i6;
            if (i2 != i5 && !z) {
                if (tL_availableReaction != null) {
                    qb9Var2.getImageReceiver().d0(sr5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", null, "webp", tL_availableReaction, 1);
                }
                frameLayout.addView(qb9Var2);
                qb9Var2.getLayoutParams().width = i4;
                qb9Var2.getLayoutParams().height = i4;
                ((FrameLayout.LayoutParams) qb9Var2.getLayoutParams()).topMargin = i7;
                ((FrameLayout.LayoutParams) qb9Var2.getLayoutParams()).leftMargin = i6;
            }
            pb9Var.addView(frameLayout);
            frameLayout.getLayoutParams().width = i16;
            frameLayout.getLayoutParams().height = i16;
            int i22 = -i7;
            ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).topMargin = i22;
            int i23 = -i6;
            ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).leftMargin = i23;
            pb9Var.addView(qb9Var3);
            qb9Var3.getLayoutParams().width = i16;
            qb9Var3.getLayoutParams().height = i16;
            qb9Var3.getLayoutParams().width = i16;
            qb9Var3.getLayoutParams().height = i16;
            ((FrameLayout.LayoutParams) qb9Var3.getLayoutParams()).topMargin = i22;
            ((FrameLayout.LayoutParams) qb9Var3.getLayoutParams()).leftMargin = i23;
            frameLayout.setPivotX(i6);
            frameLayout.setPivotY(i7);
        }
        view3.getLocationOnScreen(this.j);
        int[] iArr2 = this.j;
        f6 = iArr2[0];
        f7 = iArr2[i14];
        f3 = view3.getScaleX() * view3.getWidth();
        if (view3 instanceof a8a) {
            float f21 = ((a8a) view3).H;
            if (f21 > 0.0f) {
                f3 = view3.getWidth() * ((f21 * 2.0f) + 1.0f);
                f6 = xg4.x(f3, view3.getWidth(), 2.0f, f6);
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
        k97 k97Var32 = k97Var2;
        pb9 pb9Var2 = new pb9(this, context2, eVar, view52, z, k97Var32, gw1Var4, i4, i2, z3, f202, f4, f5, wb9Var);
        this.i = pb9Var2;
        qb9 qb9Var32 = new qb9(this, context2);
        this.b = qb9Var32;
        qb9Var = new qb9(this, context2);
        this.c = qb9Var;
        qb9Var2 = new qb9(this, context2);
        this.d = qb9Var2;
        if (wb9Var.f == null) {
        }
        if (tL_availableReaction == null) {
        }
        qb9Var.getImageReceiver().M(r6);
        qb9Var.getImageReceiver().u0 = r6;
        if (qb9Var.getImageReceiver().y() != null) {
        }
        i6 = i162 - i4;
        i7 = i6 >> 1;
        if (i2 == i5) {
        }
        frameLayout.addView(qb9Var);
        qb9Var.getLayoutParams().width = i4;
        qb9Var.getLayoutParams().height = i4;
        ((FrameLayout.LayoutParams) qb9Var.getLayoutParams()).topMargin = i7;
        ((FrameLayout.LayoutParams) qb9Var.getLayoutParams()).leftMargin = i6;
        if (i2 != i5) {
            if (tL_availableReaction != null) {
            }
            frameLayout.addView(qb9Var2);
            qb9Var2.getLayoutParams().width = i4;
            qb9Var2.getLayoutParams().height = i4;
            ((FrameLayout.LayoutParams) qb9Var2.getLayoutParams()).topMargin = i7;
            ((FrameLayout.LayoutParams) qb9Var2.getLayoutParams()).leftMargin = i6;
        }
        pb9Var2.addView(frameLayout);
        frameLayout.getLayoutParams().width = i162;
        frameLayout.getLayoutParams().height = i162;
        int i222 = -i7;
        ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).topMargin = i222;
        int i232 = -i6;
        ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).leftMargin = i232;
        pb9Var2.addView(qb9Var32);
        qb9Var32.getLayoutParams().width = i162;
        qb9Var32.getLayoutParams().height = i162;
        qb9Var32.getLayoutParams().width = i162;
        qb9Var32.getLayoutParams().height = i162;
        ((FrameLayout.LayoutParams) qb9Var32.getLayoutParams()).topMargin = i222;
        ((FrameLayout.LayoutParams) qb9Var32.getLayoutParams()).leftMargin = i232;
        frameLayout.setPivotX(i6);
        frameLayout.setPivotY(i7);
    }

    public static String a() {
        return e() + "_" + e() + "_nolimit_pcache";
    }

    public static void b(boolean z) {
        int i = 0;
        while (i < 2) {
            sb9 sb9Var = i == 0 ? B : C;
            if (sb9Var != null) {
                if (z) {
                    sb9Var.c();
                } else {
                    sb9Var.l = true;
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
    public static void d(e eVar, ib9 ib9Var, mg0 mg0Var, View view, float f, float f2, wb9 wb9Var, int i, int i2) {
        if (mg0Var == null || wb9Var == null || eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        boolean z = true;
        if (qh7.e1().getBoolean("view_animations", true)) {
            if (i2 == 2 || i2 == 0) {
                d(eVar, null, mg0Var, view, 0.0f, 0.0f, wb9Var, i, 1);
            }
            sb9 sb9Var = new sb9(eVar.getParentActivity(), eVar, ib9Var, mg0Var, view, f, f2, wb9Var, i, i2, false);
            if (i2 == 1) {
                C = sb9Var;
            } else {
                B = sb9Var;
            }
            if (eVar instanceof gw1) {
                gw1 gw1Var = (gw1) eVar;
                if (i2 != 0) {
                }
                o8 o8Var = gw1Var.i9;
                if (o8Var != null) {
                }
            }
            z = false;
            sb9Var.w = z;
            pb9 pb9Var = sb9Var.i;
            if (z) {
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                layoutParams.height = -1;
                layoutParams.width = -1;
                layoutParams.type = 1000;
                layoutParams.flags = 65816;
                layoutParams.format = -3;
                WindowManager windowManager = eVar.getParentActivity().getWindowManager();
                sb9Var.k = windowManager;
                ul.u3(windowManager, pb9Var, layoutParams);
                sb9Var.k.addView(pb9Var, layoutParams);
            } else {
                ((FrameLayout) eVar.getParentActivity().getWindow().getDecorView()).addView(pb9Var);
            }
            mg0Var.invalidate();
            if (!(mg0Var instanceof qd2) || ((qd2) mg0Var).getCurrentMessagesGroup() == null || mg0Var.getParent() == null) {
                return;
            }
            ((View) mg0Var.getParent()).invalidate();
        }
    }

    public static int e() {
        return (int) ((ul.M(40.0f) * 2.0f) / ul.p);
    }

    public static void f() {
        sb9 sb9Var = B;
        if (sb9Var != null) {
            sb9Var.s = true;
            sb9Var.y = System.currentTimeMillis();
            if (B.a != 0 || System.currentTimeMillis() - E <= 200) {
                return;
            }
            E = System.currentTimeMillis();
            B.v.performHapticFeedback(3);
            return;
        }
        g();
        sb9 sb9Var2 = C;
        if (sb9Var2 != null) {
            View view = sb9Var2.v;
            if (view instanceof qd2) {
                ((qd2) view).N.b(sb9Var2.p);
            } else if (view instanceof km1) {
                ((km1) view).E0.b(sb9Var2.p);
            }
        }
    }

    public static void g() {
        sb9 sb9Var = C;
        if (sb9Var == null || sb9Var.s) {
            return;
        }
        sb9Var.s = true;
        sb9Var.y = System.currentTimeMillis();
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
            pb9 pb9Var = this.i;
            if (z) {
                this.k.removeView(pb9Var);
            } else {
                ul.D2(pb9Var);
            }
        } catch (Exception unused) {
        }
    }
}
