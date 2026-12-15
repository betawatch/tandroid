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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class qd9 {
    public static qd9 B;
    public static qd9 C;
    public static int D;
    public static long E;
    public boolean A;
    public final int a;
    public final od9 b;
    public final od9 c;
    public final od9 d;
    public final FrameLayout e;
    public final qd9 f;
    public float g;
    public float h;
    public final nd9 i;
    public WindowManager k;
    public boolean l;
    public float m;
    public final int n;
    public final long o;
    public final ud9 p;
    public float q;
    public float r;
    public boolean s;
    public final ed9 t;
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
    public qd9(Context context, e eVar, gd9 gd9Var, View view, View view2, float f, float f2, ud9 ud9Var, int i, int i2, boolean z) {
        xa7 xa7Var;
        Context context2;
        e eVar2;
        View view3;
        sd9 sd9Var;
        long j;
        xa7 xa7Var2;
        gd9 gd9Var2;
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
        od9 od9Var;
        od9 od9Var2;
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
        boolean z2 = view instanceof yd2;
        if (z2) {
            xa7Var = ((yd2) view).getMessageObject();
            this.n = xa7Var.f1();
            this.o = xa7Var.d1();
        } else if (view instanceof lm1) {
            xa7Var = ((lm1) view).getMessageObject();
            this.n = xa7Var.f1();
            this.o = 0L;
        } else {
            this.n = 0;
            this.o = 0L;
            xa7Var = null;
        }
        this.p = ud9Var;
        this.a = i2;
        this.v = view;
        sd9 k = z2 ? ((yd2) view).O.k(ud9Var) : view instanceof lm1 ? ((lm1) view).a0.k(ud9Var) : null;
        if (z && i2 == 2) {
            view3 = view2;
            sd9Var = k;
            j = 0;
            xa7Var2 = xa7Var;
            gd9Var2 = gd9Var;
            eVar2 = eVar;
            qd9 qd9Var = new qd9(context, eVar2, gd9Var2, view, view3, f, f2, ud9Var, i, 1, true);
            context2 = context;
            this.f = qd9Var;
            C = qd9Var;
        } else {
            context2 = context;
            eVar2 = eVar;
            view3 = view2;
            sd9Var = k;
            j = 0;
            xa7Var2 = xa7Var;
            gd9Var2 = gd9Var;
        }
        gw1 gw1Var2 = eVar2 instanceof gw1 ? (gw1) eVar2 : null;
        if (gd9Var2 != null) {
            tc9 tc9Var = gd9Var2.b;
            int i9 = 0;
            while (true) {
                if (i9 >= tc9Var.getChildCount()) {
                    break;
                }
                if ((tc9Var.getChildAt(i9) instanceof ed9) && ((ed9) tc9Var.getChildAt(i9)).e.equals(this.p)) {
                    this.t = (ed9) tc9Var.getChildAt(i9);
                    break;
                }
                i9++;
            }
        }
        int i10 = 1;
        if (i2 == 1) {
            Random random = new Random();
            ArrayList<TLRPC.MessagePeerReaction> arrayList = (xa7Var2 == null || (tL_messageReactions = xa7Var2.k.reactions) == null) ? null : tL_messageReactions.recent_reactions;
            if (arrayList != null && gw1Var2 != null && gw1Var2.a() < j) {
                int i11 = 0;
                while (i11 < arrayList.size()) {
                    if (this.p.equals(arrayList.get(i11).reaction) && arrayList.get(i11).unread) {
                        ad0 ad0Var = new ad0((rxb) null);
                        i8 = i10;
                        ImageReceiver imageReceiver = new ImageReceiver(null);
                        long C1 = xa7.C1(arrayList.get(i11).peer_id);
                        if (C1 < j) {
                            TLRPC.Chat M0 = ij7.s1(i).M0(Long.valueOf(-C1));
                            if (M0 != null) {
                                ad0Var.p(M0);
                                imageReceiver.U(M0, ad0Var, null);
                                pd9 pd9Var = new pd9();
                                pd9Var.a = imageReceiver;
                                float f8 = 100.0f;
                                pd9Var.e = o40.B(Math.abs(random.nextInt() % 100), 100.0f, 0.1f, 0.3f);
                                pd9Var.h = o40.B(Math.abs(random.nextInt() % 100), 100.0f, 0.4f, 0.8f);
                                pd9Var.i = (Math.abs(random.nextInt() % 100) * 60) / 100.0f;
                                float f9 = 0.4f;
                                pd9Var.b = (int) o40.B(Math.abs(random.nextInt() % 100), 100.0f, 200.0f, 400.0f);
                                float f10 = 0.2f;
                                if (this.x.isEmpty()) {
                                    float f11 = 0.0f;
                                    float f12 = 0.0f;
                                    float f13 = 0.0f;
                                    int i12 = 0;
                                    while (i12 < 10) {
                                        gw1 gw1Var3 = gw1Var2;
                                        float A = go4.A(Math.abs(random.nextInt() % 100), 0.6f, f8, f10);
                                        float A2 = go4.A(Math.abs(random.nextInt() % 100), f9, f8, f10);
                                        float f14 = 2.1474836E9f;
                                        for (int i13 = 0; i13 < this.x.size(); i13++) {
                                            float f15 = ((pd9) this.x.get(i13)).f - A;
                                            float f16 = ((pd9) this.x.get(i13)).g - A2;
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
                                        gw1Var2 = gw1Var3;
                                        f8 = 100.0f;
                                        f10 = 0.2f;
                                        f9 = 0.4f;
                                    }
                                    gw1Var = gw1Var2;
                                    pd9Var.f = f11;
                                    pd9Var.g = f12;
                                } else {
                                    pd9Var.f = go4.A(Math.abs(random.nextInt() % 100), 0.6f, 100.0f, 0.2f);
                                    pd9Var.g = (Math.abs(random.nextInt() % 100) * 0.4f) / 100.0f;
                                    gw1Var = gw1Var2;
                                }
                                this.x.add(pd9Var);
                            }
                            gw1Var = gw1Var2;
                        } else {
                            TLRPC.User X1 = ij7.s1(i).X1(Long.valueOf(C1));
                            if (X1 != null) {
                                ad0Var.q(X1);
                                imageReceiver.U(X1, ad0Var, null);
                                pd9 pd9Var2 = new pd9();
                                pd9Var2.a = imageReceiver;
                                float f82 = 100.0f;
                                pd9Var2.e = o40.B(Math.abs(random.nextInt() % 100), 100.0f, 0.1f, 0.3f);
                                pd9Var2.h = o40.B(Math.abs(random.nextInt() % 100), 100.0f, 0.4f, 0.8f);
                                pd9Var2.i = (Math.abs(random.nextInt() % 100) * 60) / 100.0f;
                                float f92 = 0.4f;
                                pd9Var2.b = (int) o40.B(Math.abs(random.nextInt() % 100), 100.0f, 200.0f, 400.0f);
                                float f102 = 0.2f;
                                if (this.x.isEmpty()) {
                                }
                                this.x.add(pd9Var2);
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
        ed9 ed9Var = this.t;
        boolean z3 = (ed9Var == null && (f == 0.0f || f2 == 0.0f)) ? 0 : i14;
        if (view3 == null) {
            if (ed9Var != null) {
                ed9Var.getLocationOnScreen(this.j);
                float x = this.j[0] + this.t.b.getX();
                float y = this.j[i14] + this.t.b.getY();
                f3 = this.t.getScaleX() * this.t.b.getWidth();
                view4 = view;
                f4 = x;
                f5 = y;
            } else {
                if (sd9Var != null) {
                    view4 = view;
                    view4.getLocationInWindow(this.j);
                    float f18 = this.j[0];
                    ImageReceiver imageReceiver2 = sd9Var.B;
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
                int M = bm.M((z && doa.j()) ? 60.0f : 34.0f);
                round = (int) ((M * 2.0f) / bm.p);
                i3 = M;
            } else if (i2 != i14) {
                int M2 = bm.M(350.0f);
                Point point = bm.q;
                int round2 = Math.round(Math.min(M2, Math.min(point.x, point.y)) * 0.8f);
                round = (int) (Math.round(Math.min(bm.M(350.0f), Math.min(point.x, point.y)) * 0.7f) / bm.p);
                i3 = round2;
            } else if (z) {
                int M3 = bm.M(doa.j() ? 240.0f : 140.0f);
                round = doa.j() ? (int) ((bm.M(80.0f) * 2.0f) / bm.p) : e();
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
            xa7 xa7Var3 = xa7Var2;
            nd9 nd9Var = new nd9(this, context2, eVar, view5, z, xa7Var3, gw1Var4, i4, i2, z3, f20, f4, f5, ud9Var);
            this.i = nd9Var;
            od9 od9Var3 = new od9(this, context2);
            this.b = od9Var3;
            od9Var = new od9(this, context2);
            this.c = od9Var;
            od9Var2 = new od9(this, context2);
            this.d = od9Var2;
            tL_availableReaction = ud9Var.f == null ? (TLRPC.TL_availableReaction) my6.d0(i).r.get(this.p.f) : null;
            if (tL_availableReaction == null) {
                r6 = 0;
                r6 = 0;
                r6 = 0;
                i5 = 1;
                int i18 = 2;
                if (i2 != 2) {
                    if ((i2 == 1 && we6.e(4112)) || i2 == 0) {
                        if (i2 == 1) {
                            document = tL_availableReaction.around_animation;
                            m = a();
                        } else {
                            document = tL_availableReaction.effect_animation;
                            m = go4.m(i17, i17, "_");
                        }
                        ImageReceiver imageReceiver3 = od9Var3.getImageReceiver();
                        StringBuilder sb = new StringBuilder();
                        int i19 = D;
                        D = i19 + 1;
                        sb.append(i19);
                        sb.append("_");
                        imageReceiver3.w1 = ms9.k(sb, this.n, "_");
                        od9Var3.j(qt5.b(document), m, null, null, 0, null);
                        od9Var3.getImageReceiver().M(0);
                        od9Var3.getImageReceiver().u0 = false;
                    }
                    if (od9Var3.getImageReceiver().y() != null) {
                        od9Var3.getImageReceiver().y().J(0, false, false);
                        od9Var3.getImageReceiver().y().start();
                    }
                    i18 = 2;
                }
                if (i2 == i18) {
                    TLRPC.Document document2 = z ? tL_availableReaction.select_animation : tL_availableReaction.appear_animation;
                    ImageReceiver imageReceiver4 = od9Var.getImageReceiver();
                    StringBuilder sb2 = new StringBuilder();
                    int i20 = D;
                    D = i20 + 1;
                    sb2.append(i20);
                    sb2.append("_");
                    imageReceiver4.w1 = ms9.k(sb2, this.n, "_");
                    od9Var.j(qt5.b(document2), go4.m(i15, i15, "_"), null, null, 0, null);
                } else if (i2 == 0) {
                    TLRPC.Document document3 = tL_availableReaction.activate_animation;
                    ImageReceiver imageReceiver5 = od9Var.getImageReceiver();
                    StringBuilder sb3 = new StringBuilder();
                    int i21 = D;
                    D = i21 + 1;
                    sb3.append(i21);
                    sb3.append("_");
                    imageReceiver5.w1 = ms9.k(sb3, this.n, "_");
                    od9Var.j(qt5.b(document3), go4.m(i15, i15, "_"), null, null, 0, null);
                }
            } else {
                if (ud9Var.g == j) {
                    this.l = true;
                    return;
                }
                if (i2 == 0) {
                    i5 = 1;
                    qm qmVar = new qm(1, i, ud9Var.g);
                    qmVar.o(od9Var);
                    od9Var.I = qmVar;
                    if (od9Var.K) {
                        qmVar.b(od9Var);
                    }
                } else {
                    i5 = 1;
                    if (i2 == 2) {
                        qm qmVar2 = new qm(2, i, ud9Var.g);
                        qmVar2.o(od9Var);
                        od9Var.I = qmVar2;
                        if (od9Var.K) {
                            qmVar2.b(od9Var);
                        }
                    }
                }
                if (i2 == 0 || i2 == i5) {
                    qm qmVar3 = new qm(2, i, ud9Var.g);
                    qmVar3.setColorFilter(new PorterDuffColorFilter(xa7Var3 != null ? vxb.u0(xa7Var3.T5() ? xa7Var3.Q3() ? vxb.Dc : vxb.lk : xa7Var3.Q3() ? vxb.pk : vxb.ok, eVar != null ? eVar.getResourceProvider() : null) : -1, PorterDuff.Mode.SRC_IN));
                    boolean z4 = i2 == 0 ? i5 : 0;
                    od9Var3.J = sm.a(qmVar3, z4, !z4);
                    r6 = 0;
                    nd9Var.setClipChildren(false);
                } else {
                    r6 = 0;
                }
            }
            od9Var.getImageReceiver().M(r6);
            od9Var.getImageReceiver().u0 = r6;
            if (od9Var.getImageReceiver().y() != null) {
                if (i2 == 2) {
                    od9Var.getImageReceiver().y().J(od9Var.getImageReceiver().y().e[r6] - i5, r6, r6);
                } else {
                    od9Var.getImageReceiver().y().J(r6, r6, r6);
                    od9Var.getImageReceiver().y().start();
                }
            }
            i6 = i16 - i4;
            i7 = i6 >> 1;
            i6 = i2 == i5 ? i7 : i6;
            frameLayout.addView(od9Var);
            od9Var.getLayoutParams().width = i4;
            od9Var.getLayoutParams().height = i4;
            ((FrameLayout.LayoutParams) od9Var.getLayoutParams()).topMargin = i7;
            ((FrameLayout.LayoutParams) od9Var.getLayoutParams()).leftMargin = i6;
            if (i2 != i5 && !z) {
                if (tL_availableReaction != null) {
                    od9Var2.getImageReceiver().d0(qt5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", null, "webp", tL_availableReaction, 1);
                }
                frameLayout.addView(od9Var2);
                od9Var2.getLayoutParams().width = i4;
                od9Var2.getLayoutParams().height = i4;
                ((FrameLayout.LayoutParams) od9Var2.getLayoutParams()).topMargin = i7;
                ((FrameLayout.LayoutParams) od9Var2.getLayoutParams()).leftMargin = i6;
            }
            nd9Var.addView(frameLayout);
            frameLayout.getLayoutParams().width = i16;
            frameLayout.getLayoutParams().height = i16;
            int i22 = -i7;
            ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).topMargin = i22;
            int i23 = -i6;
            ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).leftMargin = i23;
            nd9Var.addView(od9Var3);
            od9Var3.getLayoutParams().width = i16;
            od9Var3.getLayoutParams().height = i16;
            od9Var3.getLayoutParams().width = i16;
            od9Var3.getLayoutParams().height = i16;
            ((FrameLayout.LayoutParams) od9Var3.getLayoutParams()).topMargin = i22;
            ((FrameLayout.LayoutParams) od9Var3.getLayoutParams()).leftMargin = i23;
            frameLayout.setPivotX(i6);
            frameLayout.setPivotY(i7);
        }
        view3.getLocationOnScreen(this.j);
        int[] iArr2 = this.j;
        f6 = iArr2[0];
        f7 = iArr2[i14];
        f3 = view3.getScaleX() * view3.getWidth();
        if (view3 instanceof r9a) {
            float f21 = ((r9a) view3).H;
            if (f21 > 0.0f) {
                f3 = view3.getWidth() * ((f21 * 2.0f) + 1.0f);
                f6 = go4.w(f3, view3.getWidth(), 2.0f, f6);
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
        nd9 nd9Var2 = new nd9(this, context2, eVar, view52, z, xa7Var32, gw1Var4, i4, i2, z3, f202, f4, f5, ud9Var);
        this.i = nd9Var2;
        od9 od9Var32 = new od9(this, context2);
        this.b = od9Var32;
        od9Var = new od9(this, context2);
        this.c = od9Var;
        od9Var2 = new od9(this, context2);
        this.d = od9Var2;
        if (ud9Var.f == null) {
        }
        if (tL_availableReaction == null) {
        }
        od9Var.getImageReceiver().M(r6);
        od9Var.getImageReceiver().u0 = r6;
        if (od9Var.getImageReceiver().y() != null) {
        }
        i6 = i162 - i4;
        i7 = i6 >> 1;
        if (i2 == i5) {
        }
        frameLayout.addView(od9Var);
        od9Var.getLayoutParams().width = i4;
        od9Var.getLayoutParams().height = i4;
        ((FrameLayout.LayoutParams) od9Var.getLayoutParams()).topMargin = i7;
        ((FrameLayout.LayoutParams) od9Var.getLayoutParams()).leftMargin = i6;
        if (i2 != i5) {
            if (tL_availableReaction != null) {
            }
            frameLayout.addView(od9Var2);
            od9Var2.getLayoutParams().width = i4;
            od9Var2.getLayoutParams().height = i4;
            ((FrameLayout.LayoutParams) od9Var2.getLayoutParams()).topMargin = i7;
            ((FrameLayout.LayoutParams) od9Var2.getLayoutParams()).leftMargin = i6;
        }
        nd9Var2.addView(frameLayout);
        frameLayout.getLayoutParams().width = i162;
        frameLayout.getLayoutParams().height = i162;
        int i222 = -i7;
        ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).topMargin = i222;
        int i232 = -i6;
        ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).leftMargin = i232;
        nd9Var2.addView(od9Var32);
        od9Var32.getLayoutParams().width = i162;
        od9Var32.getLayoutParams().height = i162;
        od9Var32.getLayoutParams().width = i162;
        od9Var32.getLayoutParams().height = i162;
        ((FrameLayout.LayoutParams) od9Var32.getLayoutParams()).topMargin = i222;
        ((FrameLayout.LayoutParams) od9Var32.getLayoutParams()).leftMargin = i232;
        frameLayout.setPivotX(i6);
        frameLayout.setPivotY(i7);
    }

    public static String a() {
        return e() + "_" + e() + "_nolimit_pcache";
    }

    public static void b(boolean z) {
        int i = 0;
        while (i < 2) {
            qd9 qd9Var = i == 0 ? B : C;
            if (qd9Var != null) {
                if (z) {
                    qd9Var.c();
                } else {
                    qd9Var.l = true;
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
    public static void d(e eVar, gd9 gd9Var, rg0 rg0Var, View view, float f, float f2, ud9 ud9Var, int i, int i2) {
        if (rg0Var == null || ud9Var == null || eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        boolean z = true;
        if (ij7.e1().getBoolean("view_animations", true)) {
            if (i2 == 2 || i2 == 0) {
                d(eVar, null, rg0Var, view, 0.0f, 0.0f, ud9Var, i, 1);
            }
            qd9 qd9Var = new qd9(eVar.getParentActivity(), eVar, gd9Var, rg0Var, view, f, f2, ud9Var, i, i2, false);
            if (i2 == 1) {
                C = qd9Var;
            } else {
                B = qd9Var;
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
            qd9Var.w = z;
            nd9 nd9Var = qd9Var.i;
            if (z) {
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                layoutParams.height = -1;
                layoutParams.width = -1;
                layoutParams.type = 1000;
                layoutParams.flags = 65816;
                layoutParams.format = -3;
                WindowManager windowManager = eVar.getParentActivity().getWindowManager();
                qd9Var.k = windowManager;
                bm.v3(windowManager, nd9Var, layoutParams);
                qd9Var.k.addView(nd9Var, layoutParams);
            } else {
                ((FrameLayout) eVar.getParentActivity().getWindow().getDecorView()).addView(nd9Var);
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
        qd9 qd9Var = B;
        if (qd9Var != null) {
            qd9Var.s = true;
            qd9Var.y = System.currentTimeMillis();
            if (B.a != 0 || System.currentTimeMillis() - E <= 200) {
                return;
            }
            E = System.currentTimeMillis();
            B.v.performHapticFeedback(3);
            return;
        }
        g();
        qd9 qd9Var2 = C;
        if (qd9Var2 != null) {
            View view = qd9Var2.v;
            if (view instanceof yd2) {
                ((yd2) view).O.b(qd9Var2.p);
            } else if (view instanceof lm1) {
                ((lm1) view).a0.b(qd9Var2.p);
            }
        }
    }

    public static void g() {
        qd9 qd9Var = C;
        if (qd9Var == null || qd9Var.s) {
            return;
        }
        qd9Var.s = true;
        qd9Var.y = System.currentTimeMillis();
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
            nd9 nd9Var = this.i;
            if (z) {
                this.k.removeView(nd9Var);
            } else {
                bm.E2(nd9Var);
            }
        } catch (Exception unused) {
        }
    }
}
