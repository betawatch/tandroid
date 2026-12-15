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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ud9 {
    public static ud9 B;
    public static ud9 C;
    public static int D;
    public static long E;
    public boolean A;
    public final int a;
    public final sd9 b;
    public final sd9 c;
    public final sd9 d;
    public final FrameLayout e;
    public final ud9 f;
    public float g;
    public float h;
    public final rd9 i;
    public WindowManager k;
    public boolean l;
    public float m;
    public final int n;
    public final long o;
    public final yd9 p;
    public float q;
    public float r;
    public boolean s;
    public final id9 t;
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
    public ud9(Context context, e eVar, kd9 kd9Var, View view, View view2, float f, float f2, yd9 yd9Var, int i, int i2, boolean z) {
        bb7 bb7Var;
        Context context2;
        e eVar2;
        View view3;
        wd9 wd9Var;
        long j;
        bb7 bb7Var2;
        kd9 kd9Var2;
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
        sd9 sd9Var;
        sd9 sd9Var2;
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
            bb7Var = ((yd2) view).getMessageObject();
            this.n = bb7Var.f1();
            this.o = bb7Var.d1();
        } else if (view instanceof lm1) {
            bb7Var = ((lm1) view).getMessageObject();
            this.n = bb7Var.f1();
            this.o = 0L;
        } else {
            this.n = 0;
            this.o = 0L;
            bb7Var = null;
        }
        this.p = yd9Var;
        this.a = i2;
        this.v = view;
        wd9 k = z2 ? ((yd2) view).O.k(yd9Var) : view instanceof lm1 ? ((lm1) view).a0.k(yd9Var) : null;
        if (z && i2 == 2) {
            view3 = view2;
            wd9Var = k;
            j = 0;
            bb7Var2 = bb7Var;
            kd9Var2 = kd9Var;
            eVar2 = eVar;
            ud9 ud9Var = new ud9(context, eVar2, kd9Var2, view, view3, f, f2, yd9Var, i, 1, true);
            context2 = context;
            this.f = ud9Var;
            C = ud9Var;
        } else {
            context2 = context;
            eVar2 = eVar;
            view3 = view2;
            wd9Var = k;
            j = 0;
            bb7Var2 = bb7Var;
            kd9Var2 = kd9Var;
        }
        gw1 gw1Var2 = eVar2 instanceof gw1 ? (gw1) eVar2 : null;
        if (kd9Var2 != null) {
            xc9 xc9Var = kd9Var2.b;
            int i9 = 0;
            while (true) {
                if (i9 >= xc9Var.getChildCount()) {
                    break;
                }
                if ((xc9Var.getChildAt(i9) instanceof id9) && ((id9) xc9Var.getChildAt(i9)).e.equals(this.p)) {
                    this.t = (id9) xc9Var.getChildAt(i9);
                    break;
                }
                i9++;
            }
        }
        int i10 = 1;
        if (i2 == 1) {
            Random random = new Random();
            ArrayList<TLRPC.MessagePeerReaction> arrayList = (bb7Var2 == null || (tL_messageReactions = bb7Var2.k.reactions) == null) ? null : tL_messageReactions.recent_reactions;
            if (arrayList != null && gw1Var2 != null && gw1Var2.a() < j) {
                int i11 = 0;
                while (i11 < arrayList.size()) {
                    if (this.p.equals(arrayList.get(i11).reaction) && arrayList.get(i11).unread) {
                        ad0 ad0Var = new ad0((ayb) null);
                        i8 = i10;
                        ImageReceiver imageReceiver = new ImageReceiver(null);
                        long C1 = bb7.C1(arrayList.get(i11).peer_id);
                        if (C1 < j) {
                            TLRPC.Chat M0 = mj7.s1(i).M0(Long.valueOf(-C1));
                            if (M0 != null) {
                                ad0Var.p(M0);
                                imageReceiver.U(M0, ad0Var, null);
                                td9 td9Var = new td9();
                                td9Var.a = imageReceiver;
                                float f8 = 100.0f;
                                td9Var.e = o40.B(Math.abs(random.nextInt() % 100), 100.0f, 0.1f, 0.3f);
                                td9Var.h = o40.B(Math.abs(random.nextInt() % 100), 100.0f, 0.4f, 0.8f);
                                td9Var.i = (Math.abs(random.nextInt() % 100) * 60) / 100.0f;
                                float f9 = 0.4f;
                                td9Var.b = (int) o40.B(Math.abs(random.nextInt() % 100), 100.0f, 200.0f, 400.0f);
                                float f10 = 0.2f;
                                if (this.x.isEmpty()) {
                                    float f11 = 0.0f;
                                    float f12 = 0.0f;
                                    float f13 = 0.0f;
                                    int i12 = 0;
                                    while (i12 < 10) {
                                        gw1 gw1Var3 = gw1Var2;
                                        float A = jo4.A(Math.abs(random.nextInt() % 100), 0.6f, f8, f10);
                                        float A2 = jo4.A(Math.abs(random.nextInt() % 100), f9, f8, f10);
                                        float f14 = 2.1474836E9f;
                                        for (int i13 = 0; i13 < this.x.size(); i13++) {
                                            float f15 = ((td9) this.x.get(i13)).f - A;
                                            float f16 = ((td9) this.x.get(i13)).g - A2;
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
                                    td9Var.f = f11;
                                    td9Var.g = f12;
                                } else {
                                    td9Var.f = jo4.A(Math.abs(random.nextInt() % 100), 0.6f, 100.0f, 0.2f);
                                    td9Var.g = (Math.abs(random.nextInt() % 100) * 0.4f) / 100.0f;
                                    gw1Var = gw1Var2;
                                }
                                this.x.add(td9Var);
                            }
                            gw1Var = gw1Var2;
                        } else {
                            TLRPC.User X1 = mj7.s1(i).X1(Long.valueOf(C1));
                            if (X1 != null) {
                                ad0Var.q(X1);
                                imageReceiver.U(X1, ad0Var, null);
                                td9 td9Var2 = new td9();
                                td9Var2.a = imageReceiver;
                                float f82 = 100.0f;
                                td9Var2.e = o40.B(Math.abs(random.nextInt() % 100), 100.0f, 0.1f, 0.3f);
                                td9Var2.h = o40.B(Math.abs(random.nextInt() % 100), 100.0f, 0.4f, 0.8f);
                                td9Var2.i = (Math.abs(random.nextInt() % 100) * 60) / 100.0f;
                                float f92 = 0.4f;
                                td9Var2.b = (int) o40.B(Math.abs(random.nextInt() % 100), 100.0f, 200.0f, 400.0f);
                                float f102 = 0.2f;
                                if (this.x.isEmpty()) {
                                }
                                this.x.add(td9Var2);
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
        id9 id9Var = this.t;
        boolean z3 = (id9Var == null && (f == 0.0f || f2 == 0.0f)) ? 0 : i14;
        if (view3 == null) {
            if (id9Var != null) {
                id9Var.getLocationOnScreen(this.j);
                float x = this.j[0] + this.t.b.getX();
                float y = this.j[i14] + this.t.b.getY();
                f3 = this.t.getScaleX() * this.t.b.getWidth();
                view4 = view;
                f4 = x;
                f5 = y;
            } else {
                if (wd9Var != null) {
                    view4 = view;
                    view4.getLocationInWindow(this.j);
                    float f18 = this.j[0];
                    ImageReceiver imageReceiver2 = wd9Var.B;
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
                int M = bm.M((z && hoa.j()) ? 60.0f : 34.0f);
                round = (int) ((M * 2.0f) / bm.p);
                i3 = M;
            } else if (i2 != i14) {
                int M2 = bm.M(350.0f);
                Point point = bm.q;
                int round2 = Math.round(Math.min(M2, Math.min(point.x, point.y)) * 0.8f);
                round = (int) (Math.round(Math.min(bm.M(350.0f), Math.min(point.x, point.y)) * 0.7f) / bm.p);
                i3 = round2;
            } else if (z) {
                int M3 = bm.M(hoa.j() ? 240.0f : 140.0f);
                round = hoa.j() ? (int) ((bm.M(80.0f) * 2.0f) / bm.p) : e();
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
            bb7 bb7Var3 = bb7Var2;
            rd9 rd9Var = new rd9(this, context2, eVar, view5, z, bb7Var3, gw1Var4, i4, i2, z3, f20, f4, f5, yd9Var);
            this.i = rd9Var;
            sd9 sd9Var3 = new sd9(this, context2);
            this.b = sd9Var3;
            sd9Var = new sd9(this, context2);
            this.c = sd9Var;
            sd9Var2 = new sd9(this, context2);
            this.d = sd9Var2;
            tL_availableReaction = yd9Var.f == null ? (TLRPC.TL_availableReaction) qy6.d0(i).r.get(this.p.f) : null;
            if (tL_availableReaction == null) {
                r6 = 0;
                r6 = 0;
                r6 = 0;
                i5 = 1;
                int i18 = 2;
                if (i2 != 2) {
                    if ((i2 == 1 && ze6.e(4112)) || i2 == 0) {
                        if (i2 == 1) {
                            document = tL_availableReaction.around_animation;
                            m = a();
                        } else {
                            document = tL_availableReaction.effect_animation;
                            m = jo4.m(i17, i17, "_");
                        }
                        ImageReceiver imageReceiver3 = sd9Var3.getImageReceiver();
                        StringBuilder sb = new StringBuilder();
                        int i19 = D;
                        D = i19 + 1;
                        sb.append(i19);
                        sb.append("_");
                        imageReceiver3.w1 = qs9.k(sb, this.n, "_");
                        sd9Var3.j(tt5.b(document), m, null, null, 0, null);
                        sd9Var3.getImageReceiver().M(0);
                        sd9Var3.getImageReceiver().u0 = false;
                    }
                    if (sd9Var3.getImageReceiver().y() != null) {
                        sd9Var3.getImageReceiver().y().J(0, false, false);
                        sd9Var3.getImageReceiver().y().start();
                    }
                    i18 = 2;
                }
                if (i2 == i18) {
                    TLRPC.Document document2 = z ? tL_availableReaction.select_animation : tL_availableReaction.appear_animation;
                    ImageReceiver imageReceiver4 = sd9Var.getImageReceiver();
                    StringBuilder sb2 = new StringBuilder();
                    int i20 = D;
                    D = i20 + 1;
                    sb2.append(i20);
                    sb2.append("_");
                    imageReceiver4.w1 = qs9.k(sb2, this.n, "_");
                    sd9Var.j(tt5.b(document2), jo4.m(i15, i15, "_"), null, null, 0, null);
                } else if (i2 == 0) {
                    TLRPC.Document document3 = tL_availableReaction.activate_animation;
                    ImageReceiver imageReceiver5 = sd9Var.getImageReceiver();
                    StringBuilder sb3 = new StringBuilder();
                    int i21 = D;
                    D = i21 + 1;
                    sb3.append(i21);
                    sb3.append("_");
                    imageReceiver5.w1 = qs9.k(sb3, this.n, "_");
                    sd9Var.j(tt5.b(document3), jo4.m(i15, i15, "_"), null, null, 0, null);
                }
            } else {
                if (yd9Var.g == j) {
                    this.l = true;
                    return;
                }
                if (i2 == 0) {
                    i5 = 1;
                    qm qmVar = new qm(1, i, yd9Var.g);
                    qmVar.o(sd9Var);
                    sd9Var.I = qmVar;
                    if (sd9Var.K) {
                        qmVar.b(sd9Var);
                    }
                } else {
                    i5 = 1;
                    if (i2 == 2) {
                        qm qmVar2 = new qm(2, i, yd9Var.g);
                        qmVar2.o(sd9Var);
                        sd9Var.I = qmVar2;
                        if (sd9Var.K) {
                            qmVar2.b(sd9Var);
                        }
                    }
                }
                if (i2 == 0 || i2 == i5) {
                    qm qmVar3 = new qm(2, i, yd9Var.g);
                    qmVar3.setColorFilter(new PorterDuffColorFilter(bb7Var3 != null ? eyb.u0(bb7Var3.T5() ? bb7Var3.Q3() ? eyb.Dc : eyb.lk : bb7Var3.Q3() ? eyb.pk : eyb.ok, eVar != null ? eVar.getResourceProvider() : null) : -1, PorterDuff.Mode.SRC_IN));
                    boolean z4 = i2 == 0 ? i5 : 0;
                    sd9Var3.J = sm.a(qmVar3, z4, !z4);
                    r6 = 0;
                    rd9Var.setClipChildren(false);
                } else {
                    r6 = 0;
                }
            }
            sd9Var.getImageReceiver().M(r6);
            sd9Var.getImageReceiver().u0 = r6;
            if (sd9Var.getImageReceiver().y() != null) {
                if (i2 == 2) {
                    sd9Var.getImageReceiver().y().J(sd9Var.getImageReceiver().y().e[r6] - i5, r6, r6);
                } else {
                    sd9Var.getImageReceiver().y().J(r6, r6, r6);
                    sd9Var.getImageReceiver().y().start();
                }
            }
            i6 = i16 - i4;
            i7 = i6 >> 1;
            i6 = i2 == i5 ? i7 : i6;
            frameLayout.addView(sd9Var);
            sd9Var.getLayoutParams().width = i4;
            sd9Var.getLayoutParams().height = i4;
            ((FrameLayout.LayoutParams) sd9Var.getLayoutParams()).topMargin = i7;
            ((FrameLayout.LayoutParams) sd9Var.getLayoutParams()).leftMargin = i6;
            if (i2 != i5 && !z) {
                if (tL_availableReaction != null) {
                    sd9Var2.getImageReceiver().d0(tt5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", null, "webp", tL_availableReaction, 1);
                }
                frameLayout.addView(sd9Var2);
                sd9Var2.getLayoutParams().width = i4;
                sd9Var2.getLayoutParams().height = i4;
                ((FrameLayout.LayoutParams) sd9Var2.getLayoutParams()).topMargin = i7;
                ((FrameLayout.LayoutParams) sd9Var2.getLayoutParams()).leftMargin = i6;
            }
            rd9Var.addView(frameLayout);
            frameLayout.getLayoutParams().width = i16;
            frameLayout.getLayoutParams().height = i16;
            int i22 = -i7;
            ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).topMargin = i22;
            int i23 = -i6;
            ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).leftMargin = i23;
            rd9Var.addView(sd9Var3);
            sd9Var3.getLayoutParams().width = i16;
            sd9Var3.getLayoutParams().height = i16;
            sd9Var3.getLayoutParams().width = i16;
            sd9Var3.getLayoutParams().height = i16;
            ((FrameLayout.LayoutParams) sd9Var3.getLayoutParams()).topMargin = i22;
            ((FrameLayout.LayoutParams) sd9Var3.getLayoutParams()).leftMargin = i23;
            frameLayout.setPivotX(i6);
            frameLayout.setPivotY(i7);
        }
        view3.getLocationOnScreen(this.j);
        int[] iArr2 = this.j;
        f6 = iArr2[0];
        f7 = iArr2[i14];
        f3 = view3.getScaleX() * view3.getWidth();
        if (view3 instanceof v9a) {
            float f21 = ((v9a) view3).H;
            if (f21 > 0.0f) {
                f3 = view3.getWidth() * ((f21 * 2.0f) + 1.0f);
                f6 = jo4.w(f3, view3.getWidth(), 2.0f, f6);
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
        bb7 bb7Var32 = bb7Var2;
        rd9 rd9Var2 = new rd9(this, context2, eVar, view52, z, bb7Var32, gw1Var4, i4, i2, z3, f202, f4, f5, yd9Var);
        this.i = rd9Var2;
        sd9 sd9Var32 = new sd9(this, context2);
        this.b = sd9Var32;
        sd9Var = new sd9(this, context2);
        this.c = sd9Var;
        sd9Var2 = new sd9(this, context2);
        this.d = sd9Var2;
        if (yd9Var.f == null) {
        }
        if (tL_availableReaction == null) {
        }
        sd9Var.getImageReceiver().M(r6);
        sd9Var.getImageReceiver().u0 = r6;
        if (sd9Var.getImageReceiver().y() != null) {
        }
        i6 = i162 - i4;
        i7 = i6 >> 1;
        if (i2 == i5) {
        }
        frameLayout.addView(sd9Var);
        sd9Var.getLayoutParams().width = i4;
        sd9Var.getLayoutParams().height = i4;
        ((FrameLayout.LayoutParams) sd9Var.getLayoutParams()).topMargin = i7;
        ((FrameLayout.LayoutParams) sd9Var.getLayoutParams()).leftMargin = i6;
        if (i2 != i5) {
            if (tL_availableReaction != null) {
            }
            frameLayout.addView(sd9Var2);
            sd9Var2.getLayoutParams().width = i4;
            sd9Var2.getLayoutParams().height = i4;
            ((FrameLayout.LayoutParams) sd9Var2.getLayoutParams()).topMargin = i7;
            ((FrameLayout.LayoutParams) sd9Var2.getLayoutParams()).leftMargin = i6;
        }
        rd9Var2.addView(frameLayout);
        frameLayout.getLayoutParams().width = i162;
        frameLayout.getLayoutParams().height = i162;
        int i222 = -i7;
        ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).topMargin = i222;
        int i232 = -i6;
        ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).leftMargin = i232;
        rd9Var2.addView(sd9Var32);
        sd9Var32.getLayoutParams().width = i162;
        sd9Var32.getLayoutParams().height = i162;
        sd9Var32.getLayoutParams().width = i162;
        sd9Var32.getLayoutParams().height = i162;
        ((FrameLayout.LayoutParams) sd9Var32.getLayoutParams()).topMargin = i222;
        ((FrameLayout.LayoutParams) sd9Var32.getLayoutParams()).leftMargin = i232;
        frameLayout.setPivotX(i6);
        frameLayout.setPivotY(i7);
    }

    public static String a() {
        return e() + "_" + e() + "_nolimit_pcache";
    }

    public static void b(boolean z) {
        int i = 0;
        while (i < 2) {
            ud9 ud9Var = i == 0 ? B : C;
            if (ud9Var != null) {
                if (z) {
                    ud9Var.c();
                } else {
                    ud9Var.l = true;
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
    public static void d(e eVar, kd9 kd9Var, rg0 rg0Var, View view, float f, float f2, yd9 yd9Var, int i, int i2) {
        if (rg0Var == null || yd9Var == null || eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        boolean z = true;
        if (mj7.e1().getBoolean("view_animations", true)) {
            if (i2 == 2 || i2 == 0) {
                d(eVar, null, rg0Var, view, 0.0f, 0.0f, yd9Var, i, 1);
            }
            ud9 ud9Var = new ud9(eVar.getParentActivity(), eVar, kd9Var, rg0Var, view, f, f2, yd9Var, i, i2, false);
            if (i2 == 1) {
                C = ud9Var;
            } else {
                B = ud9Var;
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
            ud9Var.w = z;
            rd9 rd9Var = ud9Var.i;
            if (z) {
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                layoutParams.height = -1;
                layoutParams.width = -1;
                layoutParams.type = 1000;
                layoutParams.flags = 65816;
                layoutParams.format = -3;
                WindowManager windowManager = eVar.getParentActivity().getWindowManager();
                ud9Var.k = windowManager;
                bm.v3(windowManager, rd9Var, layoutParams);
                ud9Var.k.addView(rd9Var, layoutParams);
            } else {
                ((FrameLayout) eVar.getParentActivity().getWindow().getDecorView()).addView(rd9Var);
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
        ud9 ud9Var = B;
        if (ud9Var != null) {
            ud9Var.s = true;
            ud9Var.y = System.currentTimeMillis();
            if (B.a != 0 || System.currentTimeMillis() - E <= 200) {
                return;
            }
            E = System.currentTimeMillis();
            B.v.performHapticFeedback(3);
            return;
        }
        g();
        ud9 ud9Var2 = C;
        if (ud9Var2 != null) {
            View view = ud9Var2.v;
            if (view instanceof yd2) {
                ((yd2) view).O.b(ud9Var2.p);
            } else if (view instanceof lm1) {
                ((lm1) view).a0.b(ud9Var2.p);
            }
        }
    }

    public static void g() {
        ud9 ud9Var = C;
        if (ud9Var == null || ud9Var.s) {
            return;
        }
        ud9Var.s = true;
        ud9Var.y = System.currentTimeMillis();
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
            rd9 rd9Var = this.i;
            if (z) {
                this.k.removeView(rd9Var);
            } else {
                bm.E2(rd9Var);
            }
        } catch (Exception unused) {
        }
    }
}
