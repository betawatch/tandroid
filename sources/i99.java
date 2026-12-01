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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class i99 {
    public static i99 B;
    public static i99 C;
    public static int D;
    public static long E;
    public boolean A;
    public final int a;
    public final g99 b;
    public final g99 c;
    public final g99 d;
    public final FrameLayout e;
    public final i99 f;
    public float g;
    public float h;
    public final f99 i;
    public WindowManager k;
    public boolean l;
    public float m;
    public final int n;
    public final long o;
    public final m99 p;
    public float q;
    public float r;
    public boolean s;
    public final w89 t;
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
    public i99(Context context, e eVar, y89 y89Var, View view, View view2, float f, float f2, m99 m99Var, int i, int i2, boolean z) {
        a87 a87Var;
        Context context2;
        e eVar2;
        View view3;
        k99 k99Var;
        long j;
        a87 a87Var2;
        y89 y89Var2;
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
        g99 g99Var;
        g99 g99Var2;
        TLRPC.TL_availableReaction tL_availableReaction;
        ?? r6;
        int i5;
        TLRPC.Document document;
        String n;
        int i6;
        int i7;
        ov1 ov1Var;
        int i8;
        TLRPC.TL_messageReactions tL_messageReactions;
        this.t = null;
        this.z = z;
        boolean z2 = view instanceof yc2;
        if (z2) {
            a87Var = ((yc2) view).getMessageObject();
            this.n = a87Var.e1();
            this.o = a87Var.c1();
        } else if (view instanceof rl1) {
            a87Var = ((rl1) view).getMessageObject();
            this.n = a87Var.e1();
            this.o = 0L;
        } else {
            this.n = 0;
            this.o = 0L;
            a87Var = null;
        }
        this.p = m99Var;
        this.a = i2;
        this.v = view;
        k99 k = z2 ? ((yc2) view).O.k(m99Var) : view instanceof rl1 ? ((rl1) view).F0.k(m99Var) : null;
        if (z && i2 == 2) {
            view3 = view2;
            k99Var = k;
            j = 0;
            a87Var2 = a87Var;
            y89Var2 = y89Var;
            eVar2 = eVar;
            i99 i99Var = new i99(context, eVar2, y89Var2, view, view3, f, f2, m99Var, i, 1, true);
            context2 = context;
            this.f = i99Var;
            C = i99Var;
        } else {
            context2 = context;
            eVar2 = eVar;
            view3 = view2;
            k99Var = k;
            j = 0;
            a87Var2 = a87Var;
            y89Var2 = y89Var;
        }
        ov1 ov1Var2 = eVar2 instanceof ov1 ? (ov1) eVar2 : null;
        if (y89Var2 != null) {
            eu euVar = y89Var2.b;
            int i9 = 0;
            while (true) {
                if (i9 >= euVar.getChildCount()) {
                    break;
                }
                if ((euVar.getChildAt(i9) instanceof w89) && ((w89) euVar.getChildAt(i9)).e.equals(this.p)) {
                    this.t = (w89) euVar.getChildAt(i9);
                    break;
                }
                i9++;
            }
        }
        int i10 = 1;
        if (i2 == 1) {
            Random random = new Random();
            ArrayList<TLRPC.MessagePeerReaction> arrayList = (a87Var2 == null || (tL_messageReactions = a87Var2.k.reactions) == null) ? null : tL_messageReactions.recent_reactions;
            if (arrayList != null && ov1Var2 != null && ov1Var2.a() < j) {
                int i11 = 0;
                while (i11 < arrayList.size()) {
                    if (this.p.equals(arrayList.get(i11).reaction) && arrayList.get(i11).unread) {
                        bc0 bc0Var = new bc0((ysb) null);
                        i8 = i10;
                        ImageReceiver imageReceiver = new ImageReceiver(null);
                        long B1 = a87.B1(arrayList.get(i11).peer_id);
                        if (B1 < j) {
                            TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(-B1));
                            if (M0 != null) {
                                bc0Var.p(M0);
                                imageReceiver.U(M0, bc0Var, null);
                                h99 h99Var = new h99();
                                h99Var.a = imageReceiver;
                                float f8 = 100.0f;
                                h99Var.e = m00.B(Math.abs(random.nextInt() % 100), 100.0f, 0.1f, 0.3f);
                                h99Var.h = m00.B(Math.abs(random.nextInt() % 100), 100.0f, 0.4f, 0.8f);
                                h99Var.i = (Math.abs(random.nextInt() % 100) * 60) / 100.0f;
                                float f9 = 0.4f;
                                h99Var.b = (int) m00.B(Math.abs(random.nextInt() % 100), 100.0f, 200.0f, 400.0f);
                                float f10 = 0.2f;
                                if (this.x.isEmpty()) {
                                    float f11 = 0.0f;
                                    float f12 = 0.0f;
                                    float f13 = 0.0f;
                                    int i12 = 0;
                                    while (i12 < 10) {
                                        ov1 ov1Var3 = ov1Var2;
                                        float d = sw6.d(Math.abs(random.nextInt() % 100), 0.6f, f8, f10);
                                        float d2 = sw6.d(Math.abs(random.nextInt() % 100), f9, f8, f10);
                                        float f14 = 2.1474836E9f;
                                        for (int i13 = 0; i13 < this.x.size(); i13++) {
                                            float f15 = ((h99) this.x.get(i13)).f - d;
                                            float f16 = ((h99) this.x.get(i13)).g - d2;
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
                                        ov1Var2 = ov1Var3;
                                        f8 = 100.0f;
                                        f10 = 0.2f;
                                        f9 = 0.4f;
                                    }
                                    ov1Var = ov1Var2;
                                    h99Var.f = f11;
                                    h99Var.g = f12;
                                } else {
                                    h99Var.f = sw6.d(Math.abs(random.nextInt() % 100), 0.6f, 100.0f, 0.2f);
                                    h99Var.g = (Math.abs(random.nextInt() % 100) * 0.4f) / 100.0f;
                                    ov1Var = ov1Var2;
                                }
                                this.x.add(h99Var);
                            }
                            ov1Var = ov1Var2;
                        } else {
                            TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(B1));
                            if (X1 != null) {
                                bc0Var.q(X1);
                                imageReceiver.U(X1, bc0Var, null);
                                h99 h99Var2 = new h99();
                                h99Var2.a = imageReceiver;
                                float f82 = 100.0f;
                                h99Var2.e = m00.B(Math.abs(random.nextInt() % 100), 100.0f, 0.1f, 0.3f);
                                h99Var2.h = m00.B(Math.abs(random.nextInt() % 100), 100.0f, 0.4f, 0.8f);
                                h99Var2.i = (Math.abs(random.nextInt() % 100) * 60) / 100.0f;
                                float f92 = 0.4f;
                                h99Var2.b = (int) m00.B(Math.abs(random.nextInt() % 100), 100.0f, 200.0f, 400.0f);
                                float f102 = 0.2f;
                                if (this.x.isEmpty()) {
                                }
                                this.x.add(h99Var2);
                            }
                            ov1Var = ov1Var2;
                        }
                    } else {
                        ov1Var = ov1Var2;
                        i8 = i10;
                    }
                    i11++;
                    i10 = i8;
                    ov1Var2 = ov1Var;
                }
            }
        }
        ov1 ov1Var4 = ov1Var2;
        int i14 = i10;
        w89 w89Var = this.t;
        boolean z3 = (w89Var == null && (f == 0.0f || f2 == 0.0f)) ? 0 : i14;
        if (view3 == null) {
            if (w89Var != null) {
                w89Var.getLocationOnScreen(this.j);
                float x = this.j[0] + this.t.b.getX();
                float y = this.j[i14] + this.t.b.getY();
                f3 = this.t.getScaleX() * this.t.b.getWidth();
                view4 = view;
                f4 = x;
                f5 = y;
            } else {
                if (k99Var != null) {
                    view4 = view;
                    view4.getLocationInWindow(this.j);
                    float f18 = this.j[0];
                    ImageReceiver imageReceiver2 = k99Var.B;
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
                        f7 = iArr[i14] + f2 + (view4 instanceof yc2 ? ((yc2) view4).W : 0);
                    } else {
                        f3 = 0.0f;
                        f4 = f;
                        f5 = f2;
                    }
                }
                f3 = 0.0f;
            }
            if (i2 != 2) {
                int M = gl.M((z && vja.j()) ? 60.0f : 34.0f);
                round = (int) ((M * 2.0f) / gl.p);
                i3 = M;
            } else if (i2 != i14) {
                int M2 = gl.M(350.0f);
                Point point = gl.q;
                int round2 = Math.round(Math.min(M2, Math.min(point.x, point.y)) * 0.8f);
                round = (int) (Math.round(Math.min(gl.M(350.0f), Math.min(point.x, point.y)) * 0.7f) / gl.p);
                i3 = round2;
            } else if (z) {
                int M3 = gl.M(vja.j() ? 240.0f : 140.0f);
                round = vja.j() ? (int) ((gl.M(80.0f) * 2.0f) / gl.p) : e();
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
            a87 a87Var3 = a87Var2;
            f99 f99Var = new f99(this, context2, eVar, view5, z, a87Var3, ov1Var4, i4, i2, z3, f20, f4, f5, m99Var);
            this.i = f99Var;
            g99 g99Var3 = new g99(this, context2);
            this.b = g99Var3;
            g99Var = new g99(this, context2);
            this.c = g99Var;
            g99Var2 = new g99(this, context2);
            this.d = g99Var2;
            tL_availableReaction = m99Var.f == null ? (TLRPC.TL_availableReaction) ov6.d0(i).r.get(this.p.f) : null;
            if (tL_availableReaction == null) {
                r6 = 0;
                r6 = 0;
                r6 = 0;
                i5 = 1;
                int i18 = 2;
                if (i2 != 2) {
                    if ((i2 == 1 && mb6.e(4112)) || i2 == 0) {
                        if (i2 == 1) {
                            document = tL_availableReaction.around_animation;
                            n = a();
                        } else {
                            document = tL_availableReaction.effect_animation;
                            n = of4.n(i17, i17, "_");
                        }
                        ImageReceiver imageReceiver3 = g99Var3.getImageReceiver();
                        StringBuilder sb = new StringBuilder();
                        int i19 = D;
                        D = i19 + 1;
                        sb.append(i19);
                        sb.append("_");
                        imageReceiver3.w1 = mm9.k(sb, this.n, "_");
                        g99Var3.j(jq5.b(document), n, null, null, 0, null);
                        g99Var3.getImageReceiver().M(0);
                        g99Var3.getImageReceiver().u0 = false;
                    }
                    if (g99Var3.getImageReceiver().y() != null) {
                        g99Var3.getImageReceiver().y().I(0, false, false);
                        g99Var3.getImageReceiver().y().start();
                    }
                    i18 = 2;
                }
                if (i2 == i18) {
                    TLRPC.Document document2 = z ? tL_availableReaction.select_animation : tL_availableReaction.appear_animation;
                    ImageReceiver imageReceiver4 = g99Var.getImageReceiver();
                    StringBuilder sb2 = new StringBuilder();
                    int i20 = D;
                    D = i20 + 1;
                    sb2.append(i20);
                    sb2.append("_");
                    imageReceiver4.w1 = mm9.k(sb2, this.n, "_");
                    g99Var.j(jq5.b(document2), of4.n(i15, i15, "_"), null, null, 0, null);
                } else if (i2 == 0) {
                    TLRPC.Document document3 = tL_availableReaction.activate_animation;
                    ImageReceiver imageReceiver5 = g99Var.getImageReceiver();
                    StringBuilder sb3 = new StringBuilder();
                    int i21 = D;
                    D = i21 + 1;
                    sb3.append(i21);
                    sb3.append("_");
                    imageReceiver5.w1 = mm9.k(sb3, this.n, "_");
                    g99Var.j(jq5.b(document3), of4.n(i15, i15, "_"), null, null, 0, null);
                }
            } else {
                if (m99Var.g == j) {
                    this.l = true;
                    return;
                }
                if (i2 == 0) {
                    i5 = 1;
                    vl vlVar = new vl(1, i, m99Var.g);
                    vlVar.o(g99Var);
                    g99Var.I = vlVar;
                    if (g99Var.K) {
                        vlVar.b(g99Var);
                    }
                } else {
                    i5 = 1;
                    if (i2 == 2) {
                        vl vlVar2 = new vl(2, i, m99Var.g);
                        vlVar2.o(g99Var);
                        g99Var.I = vlVar2;
                        if (g99Var.K) {
                            vlVar2.b(g99Var);
                        }
                    }
                }
                if (i2 == 0 || i2 == i5) {
                    vl vlVar3 = new vl(2, i, m99Var.g);
                    vlVar3.setColorFilter(new PorterDuffColorFilter(a87Var3 != null ? ctb.v0(a87Var3.O5() ? a87Var3.O3() ? ctb.Jc : ctb.tk : a87Var3.O3() ? ctb.xk : ctb.wk, eVar != null ? eVar.getResourceProvider() : null) : -1, PorterDuff.Mode.SRC_IN));
                    boolean z4 = i2 == 0 ? i5 : 0;
                    g99Var3.J = xl.a(vlVar3, z4, !z4);
                    r6 = 0;
                    f99Var.setClipChildren(false);
                } else {
                    r6 = 0;
                }
            }
            g99Var.getImageReceiver().M(r6);
            g99Var.getImageReceiver().u0 = r6;
            if (g99Var.getImageReceiver().y() != null) {
                if (i2 == 2) {
                    g99Var.getImageReceiver().y().I(g99Var.getImageReceiver().y().e[r6] - i5, r6, r6);
                } else {
                    g99Var.getImageReceiver().y().I(r6, r6, r6);
                    g99Var.getImageReceiver().y().start();
                }
            }
            i6 = i16 - i4;
            i7 = i6 >> 1;
            i6 = i2 == i5 ? i7 : i6;
            frameLayout.addView(g99Var);
            g99Var.getLayoutParams().width = i4;
            g99Var.getLayoutParams().height = i4;
            ((FrameLayout.LayoutParams) g99Var.getLayoutParams()).topMargin = i7;
            ((FrameLayout.LayoutParams) g99Var.getLayoutParams()).leftMargin = i6;
            if (i2 != i5 && !z) {
                if (tL_availableReaction != null) {
                    g99Var2.getImageReceiver().d0(jq5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", null, "webp", tL_availableReaction, 1);
                }
                frameLayout.addView(g99Var2);
                g99Var2.getLayoutParams().width = i4;
                g99Var2.getLayoutParams().height = i4;
                ((FrameLayout.LayoutParams) g99Var2.getLayoutParams()).topMargin = i7;
                ((FrameLayout.LayoutParams) g99Var2.getLayoutParams()).leftMargin = i6;
            }
            f99Var.addView(frameLayout);
            frameLayout.getLayoutParams().width = i16;
            frameLayout.getLayoutParams().height = i16;
            int i22 = -i7;
            ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).topMargin = i22;
            int i23 = -i6;
            ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).leftMargin = i23;
            f99Var.addView(g99Var3);
            g99Var3.getLayoutParams().width = i16;
            g99Var3.getLayoutParams().height = i16;
            g99Var3.getLayoutParams().width = i16;
            g99Var3.getLayoutParams().height = i16;
            ((FrameLayout.LayoutParams) g99Var3.getLayoutParams()).topMargin = i22;
            ((FrameLayout.LayoutParams) g99Var3.getLayoutParams()).leftMargin = i23;
            frameLayout.setPivotX(i6);
            frameLayout.setPivotY(i7);
        }
        view3.getLocationOnScreen(this.j);
        int[] iArr2 = this.j;
        f6 = iArr2[0];
        f7 = iArr2[i14];
        f3 = view3.getScaleX() * view3.getWidth();
        if (view3 instanceof q5a) {
            float f21 = ((q5a) view3).H;
            if (f21 > 0.0f) {
                f3 = view3.getWidth() * ((f21 * 2.0f) + 1.0f);
                f6 = of4.y(f3, view3.getWidth(), 2.0f, f6);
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
        a87 a87Var32 = a87Var2;
        f99 f99Var2 = new f99(this, context2, eVar, view52, z, a87Var32, ov1Var4, i4, i2, z3, f202, f4, f5, m99Var);
        this.i = f99Var2;
        g99 g99Var32 = new g99(this, context2);
        this.b = g99Var32;
        g99Var = new g99(this, context2);
        this.c = g99Var;
        g99Var2 = new g99(this, context2);
        this.d = g99Var2;
        if (m99Var.f == null) {
        }
        if (tL_availableReaction == null) {
        }
        g99Var.getImageReceiver().M(r6);
        g99Var.getImageReceiver().u0 = r6;
        if (g99Var.getImageReceiver().y() != null) {
        }
        i6 = i162 - i4;
        i7 = i6 >> 1;
        if (i2 == i5) {
        }
        frameLayout.addView(g99Var);
        g99Var.getLayoutParams().width = i4;
        g99Var.getLayoutParams().height = i4;
        ((FrameLayout.LayoutParams) g99Var.getLayoutParams()).topMargin = i7;
        ((FrameLayout.LayoutParams) g99Var.getLayoutParams()).leftMargin = i6;
        if (i2 != i5) {
            if (tL_availableReaction != null) {
            }
            frameLayout.addView(g99Var2);
            g99Var2.getLayoutParams().width = i4;
            g99Var2.getLayoutParams().height = i4;
            ((FrameLayout.LayoutParams) g99Var2.getLayoutParams()).topMargin = i7;
            ((FrameLayout.LayoutParams) g99Var2.getLayoutParams()).leftMargin = i6;
        }
        f99Var2.addView(frameLayout);
        frameLayout.getLayoutParams().width = i162;
        frameLayout.getLayoutParams().height = i162;
        int i222 = -i7;
        ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).topMargin = i222;
        int i232 = -i6;
        ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).leftMargin = i232;
        f99Var2.addView(g99Var32);
        g99Var32.getLayoutParams().width = i162;
        g99Var32.getLayoutParams().height = i162;
        g99Var32.getLayoutParams().width = i162;
        g99Var32.getLayoutParams().height = i162;
        ((FrameLayout.LayoutParams) g99Var32.getLayoutParams()).topMargin = i222;
        ((FrameLayout.LayoutParams) g99Var32.getLayoutParams()).leftMargin = i232;
        frameLayout.setPivotX(i6);
        frameLayout.setPivotY(i7);
    }

    public static String a() {
        return e() + "_" + e() + "_nolimit_pcache";
    }

    public static void b(boolean z) {
        int i = 0;
        while (i < 2) {
            i99 i99Var = i == 0 ? B : C;
            if (i99Var != null) {
                if (z) {
                    i99Var.c();
                } else {
                    i99Var.l = true;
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
    public static void d(e eVar, y89 y89Var, tf0 tf0Var, View view, float f, float f2, m99 m99Var, int i, int i2) {
        if (tf0Var == null || m99Var == null || eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        boolean z = true;
        if (fg7.e1().getBoolean("view_animations", true)) {
            if (i2 == 2 || i2 == 0) {
                d(eVar, null, tf0Var, view, 0.0f, 0.0f, m99Var, i, 1);
            }
            i99 i99Var = new i99(eVar.getParentActivity(), eVar, y89Var, tf0Var, view, f, f2, m99Var, i, i2, false);
            if (i2 == 1) {
                C = i99Var;
            } else {
                B = i99Var;
            }
            if (eVar instanceof ov1) {
                ov1 ov1Var = (ov1) eVar;
                if (i2 != 0) {
                }
                m8 m8Var = ov1Var.i9;
                if (m8Var != null) {
                }
            }
            z = false;
            i99Var.w = z;
            f99 f99Var = i99Var.i;
            if (z) {
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                layoutParams.height = -1;
                layoutParams.width = -1;
                layoutParams.type = 1000;
                layoutParams.flags = 65816;
                layoutParams.format = -3;
                WindowManager windowManager = eVar.getParentActivity().getWindowManager();
                i99Var.k = windowManager;
                gl.t3(windowManager, f99Var, layoutParams);
                i99Var.k.addView(f99Var, layoutParams);
            } else {
                ((FrameLayout) eVar.getParentActivity().getWindow().getDecorView()).addView(f99Var);
            }
            tf0Var.invalidate();
            if (!(tf0Var instanceof yc2) || ((yc2) tf0Var).getCurrentMessagesGroup() == null || tf0Var.getParent() == null) {
                return;
            }
            ((View) tf0Var.getParent()).invalidate();
        }
    }

    public static int e() {
        return (int) ((gl.M(40.0f) * 2.0f) / gl.p);
    }

    public static void f() {
        i99 i99Var = B;
        if (i99Var != null) {
            i99Var.s = true;
            i99Var.y = System.currentTimeMillis();
            if (B.a != 0 || System.currentTimeMillis() - E <= 200) {
                return;
            }
            E = System.currentTimeMillis();
            B.v.performHapticFeedback(3);
            return;
        }
        g();
        i99 i99Var2 = C;
        if (i99Var2 != null) {
            View view = i99Var2.v;
            if (view instanceof yc2) {
                ((yc2) view).O.b(i99Var2.p);
            } else if (view instanceof rl1) {
                ((rl1) view).F0.b(i99Var2.p);
            }
        }
    }

    public static void g() {
        i99 i99Var = C;
        if (i99Var == null || i99Var.s) {
            return;
        }
        i99Var.s = true;
        i99Var.y = System.currentTimeMillis();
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
            f99 f99Var = this.i;
            if (z) {
                this.k.removeView(f99Var);
            } else {
                gl.C2(f99Var);
            }
        } catch (Exception unused) {
        }
    }
}
