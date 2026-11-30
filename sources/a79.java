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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class a79 {
    public static a79 B;
    public static a79 C;
    public static int D;
    public static long E;
    public boolean A;
    public final int a;
    public final y69 b;
    public final y69 c;
    public final y69 d;
    public final FrameLayout e;
    public final a79 f;
    public float g;
    public float h;
    public final x69 i;
    public WindowManager k;
    public boolean l;
    public float m;
    public final int n;
    public final long o;
    public final e79 p;
    public float q;
    public float r;
    public boolean s;
    public final o69 t;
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
    public a79(Context context, e eVar, q69 q69Var, View view, View view2, float f, float f2, e79 e79Var, int i, int i2, boolean z) {
        y57 y57Var;
        Context context2;
        e eVar2;
        View view3;
        c79 c79Var;
        long j;
        y57 y57Var2;
        q69 q69Var2;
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
        y69 y69Var;
        y69 y69Var2;
        TLRPC.TL_availableReaction tL_availableReaction;
        ?? r6;
        int i5;
        TLRPC.Document document;
        String m;
        int i6;
        int i7;
        cv1 cv1Var;
        int i8;
        TLRPC.TL_messageReactions tL_messageReactions;
        this.t = null;
        this.z = z;
        boolean z2 = view instanceof ec2;
        if (z2) {
            y57Var = ((ec2) view).getMessageObject();
            this.n = y57Var.e1();
            this.o = y57Var.c1();
        } else if (view instanceof fl1) {
            y57Var = ((fl1) view).getMessageObject();
            this.n = y57Var.e1();
            this.o = 0L;
        } else {
            this.n = 0;
            this.o = 0L;
            y57Var = null;
        }
        this.p = e79Var;
        this.a = i2;
        this.v = view;
        c79 k = z2 ? ((ec2) view).O.k(e79Var) : view instanceof fl1 ? ((fl1) view).F0.k(e79Var) : null;
        if (z && i2 == 2) {
            view3 = view2;
            c79Var = k;
            j = 0;
            y57Var2 = y57Var;
            q69Var2 = q69Var;
            eVar2 = eVar;
            a79 a79Var = new a79(context, eVar2, q69Var2, view, view3, f, f2, e79Var, i, 1, true);
            context2 = context;
            this.f = a79Var;
            C = a79Var;
        } else {
            context2 = context;
            eVar2 = eVar;
            view3 = view2;
            c79Var = k;
            j = 0;
            y57Var2 = y57Var;
            q69Var2 = q69Var;
        }
        cv1 cv1Var2 = eVar2 instanceof cv1 ? (cv1) eVar2 : null;
        if (q69Var2 != null) {
            fu fuVar = q69Var2.b;
            int i9 = 0;
            while (true) {
                if (i9 >= fuVar.getChildCount()) {
                    break;
                }
                if ((fuVar.getChildAt(i9) instanceof o69) && ((o69) fuVar.getChildAt(i9)).e.equals(this.p)) {
                    this.t = (o69) fuVar.getChildAt(i9);
                    break;
                }
                i9++;
            }
        }
        int i10 = 1;
        if (i2 == 1) {
            Random random = new Random();
            ArrayList<TLRPC.MessagePeerReaction> arrayList = (y57Var2 == null || (tL_messageReactions = y57Var2.k.reactions) == null) ? null : tL_messageReactions.recent_reactions;
            if (arrayList != null && cv1Var2 != null && cv1Var2.a() < j) {
                int i11 = 0;
                while (i11 < arrayList.size()) {
                    if (this.p.equals(arrayList.get(i11).reaction) && arrayList.get(i11).unread) {
                        rb0 rb0Var = new rb0((kqb) null);
                        i8 = i10;
                        ImageReceiver imageReceiver = new ImageReceiver(null);
                        long B1 = y57.B1(arrayList.get(i11).peer_id);
                        if (B1 < j) {
                            TLRPC.Chat M0 = ce7.s1(i).M0(Long.valueOf(-B1));
                            if (M0 != null) {
                                rb0Var.p(M0);
                                imageReceiver.U(M0, rb0Var, null);
                                z69 z69Var = new z69();
                                z69Var.a = imageReceiver;
                                float f8 = 100.0f;
                                z69Var.e = b00.B(Math.abs(random.nextInt() % 100), 100.0f, 0.1f, 0.3f);
                                z69Var.h = b00.B(Math.abs(random.nextInt() % 100), 100.0f, 0.4f, 0.8f);
                                z69Var.i = (Math.abs(random.nextInt() % 100) * 60) / 100.0f;
                                float f9 = 0.4f;
                                z69Var.b = (int) b00.B(Math.abs(random.nextInt() % 100), 100.0f, 200.0f, 400.0f);
                                float f10 = 0.2f;
                                if (this.x.isEmpty()) {
                                    float f11 = 0.0f;
                                    float f12 = 0.0f;
                                    float f13 = 0.0f;
                                    int i12 = 0;
                                    while (i12 < 10) {
                                        cv1 cv1Var3 = cv1Var2;
                                        float d = uv6.d(Math.abs(random.nextInt() % 100), 0.6f, f8, f10);
                                        float d2 = uv6.d(Math.abs(random.nextInt() % 100), f9, f8, f10);
                                        float f14 = 2.1474836E9f;
                                        for (int i13 = 0; i13 < this.x.size(); i13++) {
                                            float f15 = ((z69) this.x.get(i13)).f - d;
                                            float f16 = ((z69) this.x.get(i13)).g - d2;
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
                                        cv1Var2 = cv1Var3;
                                        f8 = 100.0f;
                                        f10 = 0.2f;
                                        f9 = 0.4f;
                                    }
                                    cv1Var = cv1Var2;
                                    z69Var.f = f11;
                                    z69Var.g = f12;
                                } else {
                                    z69Var.f = uv6.d(Math.abs(random.nextInt() % 100), 0.6f, 100.0f, 0.2f);
                                    z69Var.g = (Math.abs(random.nextInt() % 100) * 0.4f) / 100.0f;
                                    cv1Var = cv1Var2;
                                }
                                this.x.add(z69Var);
                            }
                            cv1Var = cv1Var2;
                        } else {
                            TLRPC.User X1 = ce7.s1(i).X1(Long.valueOf(B1));
                            if (X1 != null) {
                                rb0Var.q(X1);
                                imageReceiver.U(X1, rb0Var, null);
                                z69 z69Var2 = new z69();
                                z69Var2.a = imageReceiver;
                                float f82 = 100.0f;
                                z69Var2.e = b00.B(Math.abs(random.nextInt() % 100), 100.0f, 0.1f, 0.3f);
                                z69Var2.h = b00.B(Math.abs(random.nextInt() % 100), 100.0f, 0.4f, 0.8f);
                                z69Var2.i = (Math.abs(random.nextInt() % 100) * 60) / 100.0f;
                                float f92 = 0.4f;
                                z69Var2.b = (int) b00.B(Math.abs(random.nextInt() % 100), 100.0f, 200.0f, 400.0f);
                                float f102 = 0.2f;
                                if (this.x.isEmpty()) {
                                }
                                this.x.add(z69Var2);
                            }
                            cv1Var = cv1Var2;
                        }
                    } else {
                        cv1Var = cv1Var2;
                        i8 = i10;
                    }
                    i11++;
                    i10 = i8;
                    cv1Var2 = cv1Var;
                }
            }
        }
        cv1 cv1Var4 = cv1Var2;
        int i14 = i10;
        o69 o69Var = this.t;
        boolean z3 = (o69Var == null && (f == 0.0f || f2 == 0.0f)) ? 0 : i14;
        if (view3 == null) {
            if (o69Var != null) {
                o69Var.getLocationOnScreen(this.j);
                float x = this.j[0] + this.t.b.getX();
                float y = this.j[i14] + this.t.b.getY();
                f3 = this.t.getScaleX() * this.t.b.getWidth();
                view4 = view;
                f4 = x;
                f5 = y;
            } else {
                if (c79Var != null) {
                    view4 = view;
                    view4.getLocationInWindow(this.j);
                    float f18 = this.j[0];
                    ImageReceiver imageReceiver2 = c79Var.B;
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
                        f7 = iArr[i14] + f2 + (view4 instanceof ec2 ? ((ec2) view4).W : 0);
                    } else {
                        f3 = 0.0f;
                        f4 = f;
                        f5 = f2;
                    }
                }
                f3 = 0.0f;
            }
            if (i2 != 2) {
                int M = gl.M((z && kha.j()) ? 60.0f : 34.0f);
                round = (int) ((M * 2.0f) / gl.p);
                i3 = M;
            } else if (i2 != i14) {
                int M2 = gl.M(350.0f);
                Point point = gl.q;
                int round2 = Math.round(Math.min(M2, Math.min(point.x, point.y)) * 0.8f);
                round = (int) (Math.round(Math.min(gl.M(350.0f), Math.min(point.x, point.y)) * 0.7f) / gl.p);
                i3 = round2;
            } else if (z) {
                int M3 = gl.M(kha.j() ? 240.0f : 140.0f);
                round = kha.j() ? (int) ((gl.M(80.0f) * 2.0f) / gl.p) : e();
                i3 = M3;
            } else {
                i3 = gl.M(80.0f);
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
            y57 y57Var3 = y57Var2;
            x69 x69Var = new x69(this, context2, eVar, view5, z, y57Var3, cv1Var4, i4, i2, z3, f20, f4, f5, e79Var);
            this.i = x69Var;
            y69 y69Var3 = new y69(this, context2);
            this.b = y69Var3;
            y69Var = new y69(this, context2);
            this.c = y69Var;
            y69Var2 = new y69(this, context2);
            this.d = y69Var2;
            tL_availableReaction = e79Var.f == null ? (TLRPC.TL_availableReaction) ot6.d0(i).r.get(this.p.f) : null;
            if (tL_availableReaction == null) {
                r6 = 0;
                r6 = 0;
                r6 = 0;
                i5 = 1;
                int i18 = 2;
                if (i2 != 2) {
                    if ((i2 == 1 && l96.e(4112)) || i2 == 0) {
                        if (i2 == 1) {
                            document = tL_availableReaction.around_animation;
                            m = a();
                        } else {
                            document = tL_availableReaction.effect_animation;
                            m = me4.m(i17, i17, "_");
                        }
                        ImageReceiver imageReceiver3 = y69Var3.getImageReceiver();
                        StringBuilder sb = new StringBuilder();
                        int i19 = D;
                        D = i19 + 1;
                        sb.append(i19);
                        sb.append("_");
                        imageReceiver3.w1 = ck9.l(sb, this.n, "_");
                        y69Var3.j(io5.b(document), m, null, null, 0, null);
                        y69Var3.getImageReceiver().M(0);
                        y69Var3.getImageReceiver().u0 = false;
                    }
                    if (y69Var3.getImageReceiver().y() != null) {
                        y69Var3.getImageReceiver().y().I(0, false, false);
                        y69Var3.getImageReceiver().y().start();
                    }
                    i18 = 2;
                }
                if (i2 == i18) {
                    TLRPC.Document document2 = z ? tL_availableReaction.select_animation : tL_availableReaction.appear_animation;
                    ImageReceiver imageReceiver4 = y69Var.getImageReceiver();
                    StringBuilder sb2 = new StringBuilder();
                    int i20 = D;
                    D = i20 + 1;
                    sb2.append(i20);
                    sb2.append("_");
                    imageReceiver4.w1 = ck9.l(sb2, this.n, "_");
                    y69Var.j(io5.b(document2), me4.m(i15, i15, "_"), null, null, 0, null);
                } else if (i2 == 0) {
                    TLRPC.Document document3 = tL_availableReaction.activate_animation;
                    ImageReceiver imageReceiver5 = y69Var.getImageReceiver();
                    StringBuilder sb3 = new StringBuilder();
                    int i21 = D;
                    D = i21 + 1;
                    sb3.append(i21);
                    sb3.append("_");
                    imageReceiver5.w1 = ck9.l(sb3, this.n, "_");
                    y69Var.j(io5.b(document3), me4.m(i15, i15, "_"), null, null, 0, null);
                }
            } else {
                if (e79Var.g == j) {
                    this.l = true;
                    return;
                }
                if (i2 == 0) {
                    i5 = 1;
                    vl vlVar = new vl(1, i, e79Var.g);
                    vlVar.o(y69Var);
                    y69Var.I = vlVar;
                    if (y69Var.K) {
                        vlVar.b(y69Var);
                    }
                } else {
                    i5 = 1;
                    if (i2 == 2) {
                        vl vlVar2 = new vl(2, i, e79Var.g);
                        vlVar2.o(y69Var);
                        y69Var.I = vlVar2;
                        if (y69Var.K) {
                            vlVar2.b(y69Var);
                        }
                    }
                }
                if (i2 == 0 || i2 == i5) {
                    vl vlVar3 = new vl(2, i, e79Var.g);
                    vlVar3.setColorFilter(new PorterDuffColorFilter(y57Var3 != null ? pqb.v0(y57Var3.O5() ? y57Var3.O3() ? pqb.Jc : pqb.tk : y57Var3.O3() ? pqb.xk : pqb.wk, eVar != null ? eVar.getResourceProvider() : null) : -1, PorterDuff.Mode.SRC_IN));
                    boolean z4 = i2 == 0 ? i5 : 0;
                    y69Var3.J = xl.a(vlVar3, z4, !z4);
                    r6 = 0;
                    x69Var.setClipChildren(false);
                } else {
                    r6 = 0;
                }
            }
            y69Var.getImageReceiver().M(r6);
            y69Var.getImageReceiver().u0 = r6;
            if (y69Var.getImageReceiver().y() != null) {
                if (i2 == 2) {
                    y69Var.getImageReceiver().y().I(y69Var.getImageReceiver().y().e[r6] - i5, r6, r6);
                } else {
                    y69Var.getImageReceiver().y().I(r6, r6, r6);
                    y69Var.getImageReceiver().y().start();
                }
            }
            i6 = i16 - i4;
            i7 = i6 >> 1;
            i6 = i2 == i5 ? i7 : i6;
            frameLayout.addView(y69Var);
            y69Var.getLayoutParams().width = i4;
            y69Var.getLayoutParams().height = i4;
            ((FrameLayout.LayoutParams) y69Var.getLayoutParams()).topMargin = i7;
            ((FrameLayout.LayoutParams) y69Var.getLayoutParams()).leftMargin = i6;
            if (i2 != i5 && !z) {
                if (tL_availableReaction != null) {
                    y69Var2.getImageReceiver().d0(io5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", null, "webp", tL_availableReaction, 1);
                }
                frameLayout.addView(y69Var2);
                y69Var2.getLayoutParams().width = i4;
                y69Var2.getLayoutParams().height = i4;
                ((FrameLayout.LayoutParams) y69Var2.getLayoutParams()).topMargin = i7;
                ((FrameLayout.LayoutParams) y69Var2.getLayoutParams()).leftMargin = i6;
            }
            x69Var.addView(frameLayout);
            frameLayout.getLayoutParams().width = i16;
            frameLayout.getLayoutParams().height = i16;
            int i22 = -i7;
            ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).topMargin = i22;
            int i23 = -i6;
            ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).leftMargin = i23;
            x69Var.addView(y69Var3);
            y69Var3.getLayoutParams().width = i16;
            y69Var3.getLayoutParams().height = i16;
            y69Var3.getLayoutParams().width = i16;
            y69Var3.getLayoutParams().height = i16;
            ((FrameLayout.LayoutParams) y69Var3.getLayoutParams()).topMargin = i22;
            ((FrameLayout.LayoutParams) y69Var3.getLayoutParams()).leftMargin = i23;
            frameLayout.setPivotX(i6);
            frameLayout.setPivotY(i7);
        }
        view3.getLocationOnScreen(this.j);
        int[] iArr2 = this.j;
        f6 = iArr2[0];
        f7 = iArr2[i14];
        f3 = view3.getScaleX() * view3.getWidth();
        if (view3 instanceof h3a) {
            float f21 = ((h3a) view3).H;
            if (f21 > 0.0f) {
                f3 = view3.getWidth() * ((f21 * 2.0f) + 1.0f);
                f6 = me4.x(f3, view3.getWidth(), 2.0f, f6);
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
        y57 y57Var32 = y57Var2;
        x69 x69Var2 = new x69(this, context2, eVar, view52, z, y57Var32, cv1Var4, i4, i2, z3, f202, f4, f5, e79Var);
        this.i = x69Var2;
        y69 y69Var32 = new y69(this, context2);
        this.b = y69Var32;
        y69Var = new y69(this, context2);
        this.c = y69Var;
        y69Var2 = new y69(this, context2);
        this.d = y69Var2;
        if (e79Var.f == null) {
        }
        if (tL_availableReaction == null) {
        }
        y69Var.getImageReceiver().M(r6);
        y69Var.getImageReceiver().u0 = r6;
        if (y69Var.getImageReceiver().y() != null) {
        }
        i6 = i162 - i4;
        i7 = i6 >> 1;
        if (i2 == i5) {
        }
        frameLayout.addView(y69Var);
        y69Var.getLayoutParams().width = i4;
        y69Var.getLayoutParams().height = i4;
        ((FrameLayout.LayoutParams) y69Var.getLayoutParams()).topMargin = i7;
        ((FrameLayout.LayoutParams) y69Var.getLayoutParams()).leftMargin = i6;
        if (i2 != i5) {
            if (tL_availableReaction != null) {
            }
            frameLayout.addView(y69Var2);
            y69Var2.getLayoutParams().width = i4;
            y69Var2.getLayoutParams().height = i4;
            ((FrameLayout.LayoutParams) y69Var2.getLayoutParams()).topMargin = i7;
            ((FrameLayout.LayoutParams) y69Var2.getLayoutParams()).leftMargin = i6;
        }
        x69Var2.addView(frameLayout);
        frameLayout.getLayoutParams().width = i162;
        frameLayout.getLayoutParams().height = i162;
        int i222 = -i7;
        ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).topMargin = i222;
        int i232 = -i6;
        ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).leftMargin = i232;
        x69Var2.addView(y69Var32);
        y69Var32.getLayoutParams().width = i162;
        y69Var32.getLayoutParams().height = i162;
        y69Var32.getLayoutParams().width = i162;
        y69Var32.getLayoutParams().height = i162;
        ((FrameLayout.LayoutParams) y69Var32.getLayoutParams()).topMargin = i222;
        ((FrameLayout.LayoutParams) y69Var32.getLayoutParams()).leftMargin = i232;
        frameLayout.setPivotX(i6);
        frameLayout.setPivotY(i7);
    }

    public static String a() {
        return e() + "_" + e() + "_nolimit_pcache";
    }

    public static void b(boolean z) {
        int i = 0;
        while (i < 2) {
            a79 a79Var = i == 0 ? B : C;
            if (a79Var != null) {
                if (z) {
                    a79Var.c();
                } else {
                    a79Var.l = true;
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
    public static void d(e eVar, q69 q69Var, jf0 jf0Var, View view, float f, float f2, e79 e79Var, int i, int i2) {
        if (jf0Var == null || e79Var == null || eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        boolean z = true;
        if (ce7.e1().getBoolean("view_animations", true)) {
            if (i2 == 2 || i2 == 0) {
                d(eVar, null, jf0Var, view, 0.0f, 0.0f, e79Var, i, 1);
            }
            a79 a79Var = new a79(eVar.getParentActivity(), eVar, q69Var, jf0Var, view, f, f2, e79Var, i, i2, false);
            if (i2 == 1) {
                C = a79Var;
            } else {
                B = a79Var;
            }
            if (eVar instanceof cv1) {
                cv1 cv1Var = (cv1) eVar;
                if (i2 != 0) {
                }
                m8 m8Var = cv1Var.h9;
                if (m8Var != null) {
                }
            }
            z = false;
            a79Var.w = z;
            x69 x69Var = a79Var.i;
            if (z) {
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                layoutParams.height = -1;
                layoutParams.width = -1;
                layoutParams.type = 1000;
                layoutParams.flags = 65816;
                layoutParams.format = -3;
                WindowManager windowManager = eVar.getParentActivity().getWindowManager();
                a79Var.k = windowManager;
                gl.t3(windowManager, x69Var, layoutParams);
                a79Var.k.addView(x69Var, layoutParams);
            } else {
                ((FrameLayout) eVar.getParentActivity().getWindow().getDecorView()).addView(x69Var);
            }
            jf0Var.invalidate();
            if (!(jf0Var instanceof ec2) || ((ec2) jf0Var).getCurrentMessagesGroup() == null || jf0Var.getParent() == null) {
                return;
            }
            ((View) jf0Var.getParent()).invalidate();
        }
    }

    public static int e() {
        return (int) ((gl.M(40.0f) * 2.0f) / gl.p);
    }

    public static void f() {
        a79 a79Var = B;
        if (a79Var != null) {
            a79Var.s = true;
            a79Var.y = System.currentTimeMillis();
            if (B.a != 0 || System.currentTimeMillis() - E <= 200) {
                return;
            }
            E = System.currentTimeMillis();
            B.v.performHapticFeedback(3);
            return;
        }
        g();
        a79 a79Var2 = C;
        if (a79Var2 != null) {
            View view = a79Var2.v;
            if (view instanceof ec2) {
                ((ec2) view).O.b(a79Var2.p);
            } else if (view instanceof fl1) {
                ((fl1) view).F0.b(a79Var2.p);
            }
        }
    }

    public static void g() {
        a79 a79Var = C;
        if (a79Var == null || a79Var.s) {
            return;
        }
        a79Var.s = true;
        a79Var.y = System.currentTimeMillis();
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
            x69 x69Var = this.i;
            if (z) {
                this.k.removeView(x69Var);
            } else {
                gl.C2(x69Var);
            }
        } catch (Exception unused) {
        }
    }
}
