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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ll9 {
    public static ll9 B;
    public static ll9 C;
    public static int D;
    public static long E;
    public boolean A;
    public final int a;
    public final jl9 b;
    public final jl9 c;
    public final jl9 d;
    public final FrameLayout e;
    public final ll9 f;
    public float g;
    public float h;
    public final il9 i;
    public WindowManager k;
    public boolean l;
    public float m;
    public final int n;
    public final long o;
    public final pl9 p;
    public float q;
    public float r;
    public boolean s;
    public final zk9 t;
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
    public ll9(Context context, e eVar, bl9 bl9Var, View view, View view2, float f, float f2, pl9 pl9Var, int i, int i2, boolean z) {
        qh7 qh7Var;
        Context context2;
        e eVar2;
        View view3;
        nl9 nl9Var;
        long j;
        qh7 qh7Var2;
        bl9 bl9Var2;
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
        jl9 jl9Var;
        jl9 jl9Var2;
        TLRPC.TL_availableReaction tL_availableReaction;
        ?? r6;
        int i5;
        TLRPC.Document document;
        String o;
        int i6;
        int i7;
        wx1 wx1Var;
        int i8;
        TLRPC.TL_messageReactions tL_messageReactions;
        this.t = null;
        this.z = z;
        boolean z2 = view instanceof dg2;
        if (z2) {
            qh7Var = ((dg2) view).getMessageObject();
            this.n = qh7Var.i1();
            this.o = qh7Var.g1();
        } else if (view instanceof do1) {
            qh7Var = ((do1) view).getMessageObject();
            this.n = qh7Var.i1();
            this.o = 0L;
        } else {
            this.n = 0;
            this.o = 0L;
            qh7Var = null;
        }
        this.p = pl9Var;
        this.a = i2;
        this.v = view;
        nl9 k = z2 ? ((dg2) view).R.k(pl9Var) : view instanceof do1 ? ((do1) view).d0.k(pl9Var) : null;
        if (z && i2 == 2) {
            view3 = view2;
            nl9Var = k;
            j = 0;
            qh7Var2 = qh7Var;
            bl9Var2 = bl9Var;
            eVar2 = eVar;
            ll9 ll9Var = new ll9(context, eVar2, bl9Var2, view, view3, f, f2, pl9Var, i, 1, true);
            context2 = context;
            this.f = ll9Var;
            C = ll9Var;
        } else {
            context2 = context;
            eVar2 = eVar;
            view3 = view2;
            nl9Var = k;
            j = 0;
            qh7Var2 = qh7Var;
            bl9Var2 = bl9Var;
        }
        wx1 wx1Var2 = eVar2 instanceof wx1 ? (wx1) eVar2 : null;
        if (bl9Var2 != null) {
            ew ewVar = bl9Var2.b;
            int i9 = 0;
            while (true) {
                if (i9 >= ewVar.getChildCount()) {
                    break;
                }
                if ((ewVar.getChildAt(i9) instanceof zk9) && ((zk9) ewVar.getChildAt(i9)).e.equals(this.p)) {
                    this.t = (zk9) ewVar.getChildAt(i9);
                    break;
                }
                i9++;
            }
        }
        int i10 = 1;
        if (i2 == 1) {
            Random random = new Random();
            ArrayList<TLRPC.MessagePeerReaction> arrayList = (qh7Var2 == null || (tL_messageReactions = qh7Var2.k.reactions) == null) ? null : tL_messageReactions.recent_reactions;
            if (arrayList != null && wx1Var2 != null && wx1Var2.a() < j) {
                int i11 = 0;
                while (i11 < arrayList.size()) {
                    if (this.p.equals(arrayList.get(i11).reaction) && arrayList.get(i11).unread) {
                        le0 le0Var = new le0((z6c) null);
                        i8 = i10;
                        ImageReceiver imageReceiver = new ImageReceiver(null);
                        long F1 = qh7.F1(arrayList.get(i11).peer_id);
                        if (F1 < j) {
                            TLRPC.Chat O0 = cq7.w1(i).O0(Long.valueOf(-F1));
                            if (O0 != null) {
                                le0Var.p(O0);
                                imageReceiver.T(O0, le0Var, null);
                                kl9 kl9Var = new kl9();
                                kl9Var.a = imageReceiver;
                                float f8 = 100.0f;
                                kl9Var.e = y50.B(Math.abs(random.nextInt() % 100), 100.0f, 0.1f, 0.3f);
                                kl9Var.h = y50.B(Math.abs(random.nextInt() % 100), 100.0f, 0.4f, 0.8f);
                                kl9Var.i = (Math.abs(random.nextInt() % 100) * 60) / 100.0f;
                                float f9 = 0.4f;
                                kl9Var.b = (int) y50.B(Math.abs(random.nextInt() % 100), 100.0f, 200.0f, 400.0f);
                                float f10 = 0.2f;
                                if (this.x.isEmpty()) {
                                    float f11 = 0.0f;
                                    float f12 = 0.0f;
                                    float f13 = 0.0f;
                                    int i12 = 0;
                                    while (i12 < 10) {
                                        wx1 wx1Var3 = wx1Var2;
                                        float c = jz6.c(Math.abs(random.nextInt() % 100), 0.6f, f8, f10);
                                        float c2 = jz6.c(Math.abs(random.nextInt() % 100), f9, f8, f10);
                                        float f14 = 2.1474836E9f;
                                        for (int i13 = 0; i13 < this.x.size(); i13++) {
                                            float f15 = ((kl9) this.x.get(i13)).f - c;
                                            float f16 = ((kl9) this.x.get(i13)).g - c2;
                                            float f17 = (f16 * f16) + (f15 * f15);
                                            if (f17 < f14) {
                                                f14 = f17;
                                            }
                                        }
                                        if (f14 > f13) {
                                            f12 = c2;
                                            f11 = c;
                                            f13 = f14;
                                        }
                                        i12++;
                                        wx1Var2 = wx1Var3;
                                        f8 = 100.0f;
                                        f10 = 0.2f;
                                        f9 = 0.4f;
                                    }
                                    wx1Var = wx1Var2;
                                    kl9Var.f = f11;
                                    kl9Var.g = f12;
                                } else {
                                    kl9Var.f = jz6.c(Math.abs(random.nextInt() % 100), 0.6f, 100.0f, 0.2f);
                                    kl9Var.g = (Math.abs(random.nextInt() % 100) * 0.4f) / 100.0f;
                                    wx1Var = wx1Var2;
                                }
                                this.x.add(kl9Var);
                            }
                            wx1Var = wx1Var2;
                        } else {
                            TLRPC.User b2 = cq7.w1(i).b2(Long.valueOf(F1));
                            if (b2 != null) {
                                le0Var.q(b2);
                                imageReceiver.T(b2, le0Var, null);
                                kl9 kl9Var2 = new kl9();
                                kl9Var2.a = imageReceiver;
                                float f82 = 100.0f;
                                kl9Var2.e = y50.B(Math.abs(random.nextInt() % 100), 100.0f, 0.1f, 0.3f);
                                kl9Var2.h = y50.B(Math.abs(random.nextInt() % 100), 100.0f, 0.4f, 0.8f);
                                kl9Var2.i = (Math.abs(random.nextInt() % 100) * 60) / 100.0f;
                                float f92 = 0.4f;
                                kl9Var2.b = (int) y50.B(Math.abs(random.nextInt() % 100), 100.0f, 200.0f, 400.0f);
                                float f102 = 0.2f;
                                if (this.x.isEmpty()) {
                                }
                                this.x.add(kl9Var2);
                            }
                            wx1Var = wx1Var2;
                        }
                    } else {
                        wx1Var = wx1Var2;
                        i8 = i10;
                    }
                    i11++;
                    i10 = i8;
                    wx1Var2 = wx1Var;
                }
            }
        }
        wx1 wx1Var4 = wx1Var2;
        int i14 = i10;
        zk9 zk9Var = this.t;
        boolean z3 = (zk9Var == null && (f == 0.0f || f2 == 0.0f)) ? 0 : i14;
        if (view3 == null) {
            if (zk9Var != null) {
                zk9Var.getLocationOnScreen(this.j);
                float x = this.j[0] + this.t.b.getX();
                float y = this.j[i14] + this.t.b.getY();
                f3 = this.t.getScaleX() * this.t.b.getWidth();
                view4 = view;
                f4 = x;
                f5 = y;
            } else {
                if (nl9Var != null) {
                    view4 = view;
                    view4.getLocationInWindow(this.j);
                    float f18 = this.j[0];
                    ImageReceiver imageReceiver2 = nl9Var.B;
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
                        f7 = iArr[i14] + f2 + (view4 instanceof dg2 ? ((dg2) view4).c0 : 0);
                    } else {
                        f3 = 0.0f;
                        f4 = f;
                        f5 = f2;
                    }
                }
                f3 = 0.0f;
            }
            if (i2 != 2) {
                int M = cn.M((z && xwa.j()) ? 60.0f : 34.0f);
                round = (int) ((M * 2.0f) / cn.p);
                i3 = M;
            } else if (i2 != i14) {
                int M2 = cn.M(350.0f);
                Point point = cn.q;
                int round2 = Math.round(Math.min(M2, Math.min(point.x, point.y)) * 0.8f);
                round = (int) (Math.round(Math.min(cn.M(350.0f), Math.min(point.x, point.y)) * 0.7f) / cn.p);
                i3 = round2;
            } else if (z) {
                int M3 = cn.M(xwa.j() ? 240.0f : 140.0f);
                round = xwa.j() ? (int) ((cn.M(80.0f) * 2.0f) / cn.p) : e();
                i3 = M3;
            } else {
                i3 = cn.M(80.0f);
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
            qh7 qh7Var3 = qh7Var2;
            il9 il9Var = new il9(this, context2, eVar, view5, z, qh7Var3, wx1Var4, i4, i2, z3, f20, f4, f5, pl9Var);
            this.i = il9Var;
            jl9 jl9Var3 = new jl9(this, context2);
            this.b = jl9Var3;
            jl9Var = new jl9(this, context2);
            this.c = jl9Var;
            jl9Var2 = new jl9(this, context2);
            this.d = jl9Var2;
            tL_availableReaction = pl9Var.f == null ? (TLRPC.TL_availableReaction) i57.e0(i).r.get(this.p.f) : null;
            if (tL_availableReaction == null) {
                r6 = 0;
                r6 = 0;
                r6 = 0;
                i5 = 1;
                int i18 = 2;
                if (i2 != 2) {
                    if ((i2 == 1 && ml6.e(4112)) || i2 == 0) {
                        if (i2 == 1) {
                            document = tL_availableReaction.around_animation;
                            o = a();
                        } else {
                            document = tL_availableReaction.effect_animation;
                            o = pl4.o(i17, i17, "_");
                        }
                        ImageReceiver imageReceiver3 = jl9Var3.getImageReceiver();
                        StringBuilder sb = new StringBuilder();
                        int i19 = D;
                        D = i19 + 1;
                        sb.append(i19);
                        sb.append("_");
                        imageReceiver3.y1 = bxb.j(sb, this.n, "_");
                        jl9Var3.j(tz5.b(document), o, null, null, 0, null);
                        jl9Var3.getImageReceiver().L(0);
                        jl9Var3.getImageReceiver().x0 = false;
                    }
                    if (jl9Var3.getImageReceiver().x() != null) {
                        jl9Var3.getImageReceiver().x().J(0, false, false);
                        jl9Var3.getImageReceiver().x().start();
                    }
                    i18 = 2;
                }
                if (i2 == i18) {
                    TLRPC.Document document2 = z ? tL_availableReaction.select_animation : tL_availableReaction.appear_animation;
                    ImageReceiver imageReceiver4 = jl9Var.getImageReceiver();
                    StringBuilder sb2 = new StringBuilder();
                    int i20 = D;
                    D = i20 + 1;
                    sb2.append(i20);
                    sb2.append("_");
                    imageReceiver4.y1 = bxb.j(sb2, this.n, "_");
                    jl9Var.j(tz5.b(document2), pl4.o(i15, i15, "_"), null, null, 0, null);
                } else if (i2 == 0) {
                    TLRPC.Document document3 = tL_availableReaction.activate_animation;
                    ImageReceiver imageReceiver5 = jl9Var.getImageReceiver();
                    StringBuilder sb3 = new StringBuilder();
                    int i21 = D;
                    D = i21 + 1;
                    sb3.append(i21);
                    sb3.append("_");
                    imageReceiver5.y1 = bxb.j(sb3, this.n, "_");
                    jl9Var.j(tz5.b(document3), pl4.o(i15, i15, "_"), null, null, 0, null);
                }
            } else {
                if (pl9Var.g == j) {
                    this.l = true;
                    return;
                }
                if (i2 == 0) {
                    i5 = 1;
                    rn rnVar = new rn(1, i, pl9Var.g);
                    rnVar.o(jl9Var);
                    jl9Var.L = rnVar;
                    if (jl9Var.N) {
                        rnVar.b(jl9Var);
                    }
                } else {
                    i5 = 1;
                    if (i2 == 2) {
                        rn rnVar2 = new rn(2, i, pl9Var.g);
                        rnVar2.o(jl9Var);
                        jl9Var.L = rnVar2;
                        if (jl9Var.N) {
                            rnVar2.b(jl9Var);
                        }
                    }
                }
                if (i2 == 0 || i2 == i5) {
                    rn rnVar3 = new rn(2, i, pl9Var.g);
                    rnVar3.setColorFilter(new PorterDuffColorFilter(qh7Var3 != null ? d7c.u0(qh7Var3.d6() ? qh7Var3.a4() ? d7c.Dc : d7c.lk : qh7Var3.a4() ? d7c.pk : d7c.ok, eVar != null ? eVar.getResourceProvider() : null) : -1, PorterDuff.Mode.SRC_IN));
                    boolean z4 = i2 == 0 ? i5 : 0;
                    jl9Var3.M = tn.a(rnVar3, z4, !z4);
                    r6 = 0;
                    il9Var.setClipChildren(false);
                } else {
                    r6 = 0;
                }
            }
            jl9Var.getImageReceiver().L(r6);
            jl9Var.getImageReceiver().x0 = r6;
            if (jl9Var.getImageReceiver().x() != null) {
                if (i2 == 2) {
                    jl9Var.getImageReceiver().x().J(jl9Var.getImageReceiver().x().e[r6] - i5, r6, r6);
                } else {
                    jl9Var.getImageReceiver().x().J(r6, r6, r6);
                    jl9Var.getImageReceiver().x().start();
                }
            }
            i6 = i16 - i4;
            i7 = i6 >> 1;
            i6 = i2 == i5 ? i7 : i6;
            frameLayout.addView(jl9Var);
            jl9Var.getLayoutParams().width = i4;
            jl9Var.getLayoutParams().height = i4;
            ((FrameLayout.LayoutParams) jl9Var.getLayoutParams()).topMargin = i7;
            ((FrameLayout.LayoutParams) jl9Var.getLayoutParams()).leftMargin = i6;
            if (i2 != i5 && !z) {
                if (tL_availableReaction != null) {
                    jl9Var2.getImageReceiver().c0(tz5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", null, "webp", tL_availableReaction, 1);
                }
                frameLayout.addView(jl9Var2);
                jl9Var2.getLayoutParams().width = i4;
                jl9Var2.getLayoutParams().height = i4;
                ((FrameLayout.LayoutParams) jl9Var2.getLayoutParams()).topMargin = i7;
                ((FrameLayout.LayoutParams) jl9Var2.getLayoutParams()).leftMargin = i6;
            }
            il9Var.addView(frameLayout);
            frameLayout.getLayoutParams().width = i16;
            frameLayout.getLayoutParams().height = i16;
            int i22 = -i7;
            ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).topMargin = i22;
            int i23 = -i6;
            ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).leftMargin = i23;
            il9Var.addView(jl9Var3);
            jl9Var3.getLayoutParams().width = i16;
            jl9Var3.getLayoutParams().height = i16;
            jl9Var3.getLayoutParams().width = i16;
            jl9Var3.getLayoutParams().height = i16;
            ((FrameLayout.LayoutParams) jl9Var3.getLayoutParams()).topMargin = i22;
            ((FrameLayout.LayoutParams) jl9Var3.getLayoutParams()).leftMargin = i23;
            frameLayout.setPivotX(i6);
            frameLayout.setPivotY(i7);
        }
        view3.getLocationOnScreen(this.j);
        int[] iArr2 = this.j;
        f6 = iArr2[0];
        f7 = iArr2[i14];
        f3 = view3.getScaleX() * view3.getWidth();
        if (view3 instanceof gia) {
            float f21 = ((gia) view3).I;
            if (f21 > 0.0f) {
                f3 = view3.getWidth() * ((f21 * 2.0f) + 1.0f);
                f6 = pl4.y(f3, view3.getWidth(), 2.0f, f6);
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
        qh7 qh7Var32 = qh7Var2;
        il9 il9Var2 = new il9(this, context2, eVar, view52, z, qh7Var32, wx1Var4, i4, i2, z3, f202, f4, f5, pl9Var);
        this.i = il9Var2;
        jl9 jl9Var32 = new jl9(this, context2);
        this.b = jl9Var32;
        jl9Var = new jl9(this, context2);
        this.c = jl9Var;
        jl9Var2 = new jl9(this, context2);
        this.d = jl9Var2;
        if (pl9Var.f == null) {
        }
        if (tL_availableReaction == null) {
        }
        jl9Var.getImageReceiver().L(r6);
        jl9Var.getImageReceiver().x0 = r6;
        if (jl9Var.getImageReceiver().x() != null) {
        }
        i6 = i162 - i4;
        i7 = i6 >> 1;
        if (i2 == i5) {
        }
        frameLayout.addView(jl9Var);
        jl9Var.getLayoutParams().width = i4;
        jl9Var.getLayoutParams().height = i4;
        ((FrameLayout.LayoutParams) jl9Var.getLayoutParams()).topMargin = i7;
        ((FrameLayout.LayoutParams) jl9Var.getLayoutParams()).leftMargin = i6;
        if (i2 != i5) {
            if (tL_availableReaction != null) {
            }
            frameLayout.addView(jl9Var2);
            jl9Var2.getLayoutParams().width = i4;
            jl9Var2.getLayoutParams().height = i4;
            ((FrameLayout.LayoutParams) jl9Var2.getLayoutParams()).topMargin = i7;
            ((FrameLayout.LayoutParams) jl9Var2.getLayoutParams()).leftMargin = i6;
        }
        il9Var2.addView(frameLayout);
        frameLayout.getLayoutParams().width = i162;
        frameLayout.getLayoutParams().height = i162;
        int i222 = -i7;
        ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).topMargin = i222;
        int i232 = -i6;
        ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).leftMargin = i232;
        il9Var2.addView(jl9Var32);
        jl9Var32.getLayoutParams().width = i162;
        jl9Var32.getLayoutParams().height = i162;
        jl9Var32.getLayoutParams().width = i162;
        jl9Var32.getLayoutParams().height = i162;
        ((FrameLayout.LayoutParams) jl9Var32.getLayoutParams()).topMargin = i222;
        ((FrameLayout.LayoutParams) jl9Var32.getLayoutParams()).leftMargin = i232;
        frameLayout.setPivotX(i6);
        frameLayout.setPivotY(i7);
    }

    public static String a() {
        return e() + "_" + e() + "_nolimit_pcache";
    }

    public static void b(boolean z) {
        int i = 0;
        while (i < 2) {
            ll9 ll9Var = i == 0 ? B : C;
            if (ll9Var != null) {
                if (z) {
                    ll9Var.c();
                } else {
                    ll9Var.l = true;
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
    public static void d(e eVar, bl9 bl9Var, di0 di0Var, View view, float f, float f2, pl9 pl9Var, int i, int i2) {
        if (di0Var == null || pl9Var == null || eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        boolean z = true;
        if (cq7.g1().getBoolean("view_animations", true)) {
            if (i2 == 2 || i2 == 0) {
                d(eVar, null, di0Var, view, 0.0f, 0.0f, pl9Var, i, 1);
            }
            ll9 ll9Var = new ll9(eVar.getParentActivity(), eVar, bl9Var, di0Var, view, f, f2, pl9Var, i, i2, false);
            if (i2 == 1) {
                C = ll9Var;
            } else {
                B = ll9Var;
            }
            if (eVar instanceof wx1) {
                wx1 wx1Var = (wx1) eVar;
                if (i2 != 0) {
                }
                o8 o8Var = wx1Var.o9;
                if (o8Var != null) {
                }
            }
            z = false;
            ll9Var.w = z;
            il9 il9Var = ll9Var.i;
            if (z) {
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                layoutParams.height = -1;
                layoutParams.width = -1;
                layoutParams.type = 1000;
                layoutParams.flags = 65816;
                layoutParams.format = -3;
                WindowManager windowManager = eVar.getParentActivity().getWindowManager();
                ll9Var.k = windowManager;
                cn.w3(windowManager, il9Var, layoutParams);
                ll9Var.k.addView(il9Var, layoutParams);
            } else {
                ((FrameLayout) eVar.getParentActivity().getWindow().getDecorView()).addView(il9Var);
            }
            di0Var.invalidate();
            if (!(di0Var instanceof dg2) || ((dg2) di0Var).getCurrentMessagesGroup() == null || di0Var.getParent() == null) {
                return;
            }
            ((View) di0Var.getParent()).invalidate();
        }
    }

    public static int e() {
        return (int) ((cn.M(40.0f) * 2.0f) / cn.p);
    }

    public static void f() {
        ll9 ll9Var = B;
        if (ll9Var != null) {
            ll9Var.s = true;
            ll9Var.y = System.currentTimeMillis();
            if (B.a != 0 || System.currentTimeMillis() - E <= 200) {
                return;
            }
            E = System.currentTimeMillis();
            B.v.performHapticFeedback(3);
            return;
        }
        g();
        ll9 ll9Var2 = C;
        if (ll9Var2 != null) {
            View view = ll9Var2.v;
            if (view instanceof dg2) {
                ((dg2) view).R.b(ll9Var2.p);
            } else if (view instanceof do1) {
                ((do1) view).d0.b(ll9Var2.p);
            }
        }
    }

    public static void g() {
        ll9 ll9Var = C;
        if (ll9Var == null || ll9Var.s) {
            return;
        }
        ll9Var.s = true;
        ll9Var.y = System.currentTimeMillis();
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
            il9 il9Var = this.i;
            if (z) {
                this.k.removeView(il9Var);
            } else {
                cn.F2(il9Var);
            }
        } catch (Exception unused) {
        }
    }
}
