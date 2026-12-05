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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class jb9 {
    public static jb9 B;
    public static jb9 C;
    public static int D;
    public static long E;
    public boolean A;
    public final int a;
    public final hb9 b;
    public final hb9 c;
    public final hb9 d;
    public final FrameLayout e;
    public final jb9 f;
    public float g;
    public float h;
    public final gb9 i;
    public WindowManager k;
    public boolean l;
    public float m;
    public final int n;
    public final long o;
    public final nb9 p;
    public float q;
    public float r;
    public boolean s;
    public final xa9 t;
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
    public jb9(Context context, e eVar, za9 za9Var, View view, View view2, float f, float f2, nb9 nb9Var, int i, int i2, boolean z) {
        e97 e97Var;
        Context context2;
        e eVar2;
        View view3;
        lb9 lb9Var;
        long j;
        e97 e97Var2;
        za9 za9Var2;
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
        hb9 hb9Var;
        hb9 hb9Var2;
        TLRPC.TL_availableReaction tL_availableReaction;
        ?? r6;
        int i5;
        TLRPC.Document document;
        String n;
        int i6;
        int i7;
        bw1 bw1Var;
        int i8;
        TLRPC.TL_messageReactions tL_messageReactions;
        this.t = null;
        this.z = z;
        boolean z2 = view instanceof ld2;
        if (z2) {
            e97Var = ((ld2) view).getMessageObject();
            this.n = e97Var.f1();
            this.o = e97Var.d1();
        } else if (view instanceof em1) {
            e97Var = ((em1) view).getMessageObject();
            this.n = e97Var.f1();
            this.o = 0L;
        } else {
            this.n = 0;
            this.o = 0L;
            e97Var = null;
        }
        this.p = nb9Var;
        this.a = i2;
        this.v = view;
        lb9 k = z2 ? ((ld2) view).O.k(nb9Var) : view instanceof em1 ? ((em1) view).F0.k(nb9Var) : null;
        if (z && i2 == 2) {
            view3 = view2;
            lb9Var = k;
            j = 0;
            e97Var2 = e97Var;
            za9Var2 = za9Var;
            eVar2 = eVar;
            jb9 jb9Var = new jb9(context, eVar2, za9Var2, view, view3, f, f2, nb9Var, i, 1, true);
            context2 = context;
            this.f = jb9Var;
            C = jb9Var;
        } else {
            context2 = context;
            eVar2 = eVar;
            view3 = view2;
            lb9Var = k;
            j = 0;
            e97Var2 = e97Var;
            za9Var2 = za9Var;
        }
        bw1 bw1Var2 = eVar2 instanceof bw1 ? (bw1) eVar2 : null;
        if (za9Var2 != null) {
            su suVar = za9Var2.b;
            int i9 = 0;
            while (true) {
                if (i9 >= suVar.getChildCount()) {
                    break;
                }
                if ((suVar.getChildAt(i9) instanceof xa9) && ((xa9) suVar.getChildAt(i9)).e.equals(this.p)) {
                    this.t = (xa9) suVar.getChildAt(i9);
                    break;
                }
                i9++;
            }
        }
        int i10 = 1;
        if (i2 == 1) {
            Random random = new Random();
            ArrayList<TLRPC.MessagePeerReaction> arrayList = (e97Var2 == null || (tL_messageReactions = e97Var2.k.reactions) == null) ? null : tL_messageReactions.recent_reactions;
            if (arrayList != null && bw1Var2 != null && bw1Var2.a() < j) {
                int i11 = 0;
                while (i11 < arrayList.size()) {
                    if (this.p.equals(arrayList.get(i11).reaction) && arrayList.get(i11).unread) {
                        pc0 pc0Var = new pc0((hvb) null);
                        i8 = i10;
                        ImageReceiver imageReceiver = new ImageReceiver(null);
                        long C1 = e97.C1(arrayList.get(i11).peer_id);
                        if (C1 < j) {
                            TLRPC.Chat M0 = kh7.s1(i).M0(Long.valueOf(-C1));
                            if (M0 != null) {
                                pc0Var.p(M0);
                                imageReceiver.U(M0, pc0Var, null);
                                ib9 ib9Var = new ib9();
                                ib9Var.a = imageReceiver;
                                float f8 = 100.0f;
                                ib9Var.e = a10.B(Math.abs(random.nextInt() % 100), 100.0f, 0.1f, 0.3f);
                                ib9Var.h = a10.B(Math.abs(random.nextInt() % 100), 100.0f, 0.4f, 0.8f);
                                ib9Var.i = (Math.abs(random.nextInt() % 100) * 60) / 100.0f;
                                float f9 = 0.4f;
                                ib9Var.b = (int) a10.B(Math.abs(random.nextInt() % 100), 100.0f, 200.0f, 400.0f);
                                float f10 = 0.2f;
                                if (this.x.isEmpty()) {
                                    float f11 = 0.0f;
                                    float f12 = 0.0f;
                                    float f13 = 0.0f;
                                    int i12 = 0;
                                    while (i12 < 10) {
                                        bw1 bw1Var3 = bw1Var2;
                                        float d = wx6.d(Math.abs(random.nextInt() % 100), 0.6f, f8, f10);
                                        float d2 = wx6.d(Math.abs(random.nextInt() % 100), f9, f8, f10);
                                        float f14 = 2.1474836E9f;
                                        for (int i13 = 0; i13 < this.x.size(); i13++) {
                                            float f15 = ((ib9) this.x.get(i13)).f - d;
                                            float f16 = ((ib9) this.x.get(i13)).g - d2;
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
                                        bw1Var2 = bw1Var3;
                                        f8 = 100.0f;
                                        f10 = 0.2f;
                                        f9 = 0.4f;
                                    }
                                    bw1Var = bw1Var2;
                                    ib9Var.f = f11;
                                    ib9Var.g = f12;
                                } else {
                                    ib9Var.f = wx6.d(Math.abs(random.nextInt() % 100), 0.6f, 100.0f, 0.2f);
                                    ib9Var.g = (Math.abs(random.nextInt() % 100) * 0.4f) / 100.0f;
                                    bw1Var = bw1Var2;
                                }
                                this.x.add(ib9Var);
                            }
                            bw1Var = bw1Var2;
                        } else {
                            TLRPC.User X1 = kh7.s1(i).X1(Long.valueOf(C1));
                            if (X1 != null) {
                                pc0Var.q(X1);
                                imageReceiver.U(X1, pc0Var, null);
                                ib9 ib9Var2 = new ib9();
                                ib9Var2.a = imageReceiver;
                                float f82 = 100.0f;
                                ib9Var2.e = a10.B(Math.abs(random.nextInt() % 100), 100.0f, 0.1f, 0.3f);
                                ib9Var2.h = a10.B(Math.abs(random.nextInt() % 100), 100.0f, 0.4f, 0.8f);
                                ib9Var2.i = (Math.abs(random.nextInt() % 100) * 60) / 100.0f;
                                float f92 = 0.4f;
                                ib9Var2.b = (int) a10.B(Math.abs(random.nextInt() % 100), 100.0f, 200.0f, 400.0f);
                                float f102 = 0.2f;
                                if (this.x.isEmpty()) {
                                }
                                this.x.add(ib9Var2);
                            }
                            bw1Var = bw1Var2;
                        }
                    } else {
                        bw1Var = bw1Var2;
                        i8 = i10;
                    }
                    i11++;
                    i10 = i8;
                    bw1Var2 = bw1Var;
                }
            }
        }
        bw1 bw1Var4 = bw1Var2;
        int i14 = i10;
        xa9 xa9Var = this.t;
        boolean z3 = (xa9Var == null && (f == 0.0f || f2 == 0.0f)) ? 0 : i14;
        if (view3 == null) {
            if (xa9Var != null) {
                xa9Var.getLocationOnScreen(this.j);
                float x = this.j[0] + this.t.b.getX();
                float y = this.j[i14] + this.t.b.getY();
                f3 = this.t.getScaleX() * this.t.b.getWidth();
                view4 = view;
                f4 = x;
                f5 = y;
            } else {
                if (lb9Var != null) {
                    view4 = view;
                    view4.getLocationInWindow(this.j);
                    float f18 = this.j[0];
                    ImageReceiver imageReceiver2 = lb9Var.B;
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
                        f7 = iArr[i14] + f2 + (view4 instanceof ld2 ? ((ld2) view4).W : 0);
                    } else {
                        f3 = 0.0f;
                        f4 = f;
                        f5 = f2;
                    }
                }
                f3 = 0.0f;
            }
            if (i2 != 2) {
                int M = pl.M((z && tla.j()) ? 60.0f : 34.0f);
                round = (int) ((M * 2.0f) / pl.p);
                i3 = M;
            } else if (i2 != i14) {
                int M2 = pl.M(350.0f);
                Point point = pl.q;
                int round2 = Math.round(Math.min(M2, Math.min(point.x, point.y)) * 0.8f);
                round = (int) (Math.round(Math.min(pl.M(350.0f), Math.min(point.x, point.y)) * 0.7f) / pl.p);
                i3 = round2;
            } else if (z) {
                int M3 = pl.M(tla.j() ? 240.0f : 140.0f);
                round = tla.j() ? (int) ((pl.M(80.0f) * 2.0f) / pl.p) : e();
                i3 = M3;
            } else {
                i3 = pl.M(80.0f);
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
            e97 e97Var3 = e97Var2;
            gb9 gb9Var = new gb9(this, context2, eVar, view5, z, e97Var3, bw1Var4, i4, i2, z3, f20, f4, f5, nb9Var);
            this.i = gb9Var;
            hb9 hb9Var3 = new hb9(this, context2);
            this.b = hb9Var3;
            hb9Var = new hb9(this, context2);
            this.c = hb9Var;
            hb9Var2 = new hb9(this, context2);
            this.d = hb9Var2;
            tL_availableReaction = nb9Var.f == null ? (TLRPC.TL_availableReaction) sw6.d0(i).r.get(this.p.f) : null;
            if (tL_availableReaction == null) {
                r6 = 0;
                r6 = 0;
                r6 = 0;
                i5 = 1;
                int i18 = 2;
                if (i2 != 2) {
                    if ((i2 == 1 && rc6.e(4112)) || i2 == 0) {
                        if (i2 == 1) {
                            document = tL_availableReaction.around_animation;
                            n = a();
                        } else {
                            document = tL_availableReaction.effect_animation;
                            n = tg4.n(i17, i17, "_");
                        }
                        ImageReceiver imageReceiver3 = hb9Var3.getImageReceiver();
                        StringBuilder sb = new StringBuilder();
                        int i19 = D;
                        D = i19 + 1;
                        sb.append(i19);
                        sb.append("_");
                        imageReceiver3.w1 = io9.k(sb, this.n, "_");
                        hb9Var3.j(lr5.b(document), n, null, null, 0, null);
                        hb9Var3.getImageReceiver().M(0);
                        hb9Var3.getImageReceiver().u0 = false;
                    }
                    if (hb9Var3.getImageReceiver().y() != null) {
                        hb9Var3.getImageReceiver().y().J(0, false, false);
                        hb9Var3.getImageReceiver().y().start();
                    }
                    i18 = 2;
                }
                if (i2 == i18) {
                    TLRPC.Document document2 = z ? tL_availableReaction.select_animation : tL_availableReaction.appear_animation;
                    ImageReceiver imageReceiver4 = hb9Var.getImageReceiver();
                    StringBuilder sb2 = new StringBuilder();
                    int i20 = D;
                    D = i20 + 1;
                    sb2.append(i20);
                    sb2.append("_");
                    imageReceiver4.w1 = io9.k(sb2, this.n, "_");
                    hb9Var.j(lr5.b(document2), tg4.n(i15, i15, "_"), null, null, 0, null);
                } else if (i2 == 0) {
                    TLRPC.Document document3 = tL_availableReaction.activate_animation;
                    ImageReceiver imageReceiver5 = hb9Var.getImageReceiver();
                    StringBuilder sb3 = new StringBuilder();
                    int i21 = D;
                    D = i21 + 1;
                    sb3.append(i21);
                    sb3.append("_");
                    imageReceiver5.w1 = io9.k(sb3, this.n, "_");
                    hb9Var.j(lr5.b(document3), tg4.n(i15, i15, "_"), null, null, 0, null);
                }
            } else {
                if (nb9Var.g == j) {
                    this.l = true;
                    return;
                }
                if (i2 == 0) {
                    i5 = 1;
                    em emVar = new em(1, i, nb9Var.g);
                    emVar.o(hb9Var);
                    hb9Var.I = emVar;
                    if (hb9Var.K) {
                        emVar.b(hb9Var);
                    }
                } else {
                    i5 = 1;
                    if (i2 == 2) {
                        em emVar2 = new em(2, i, nb9Var.g);
                        emVar2.o(hb9Var);
                        hb9Var.I = emVar2;
                        if (hb9Var.K) {
                            emVar2.b(hb9Var);
                        }
                    }
                }
                if (i2 == 0 || i2 == i5) {
                    em emVar3 = new em(2, i, nb9Var.g);
                    emVar3.setColorFilter(new PorterDuffColorFilter(e97Var3 != null ? lvb.v0(e97Var3.Q5() ? e97Var3.P3() ? lvb.Jc : lvb.tk : e97Var3.P3() ? lvb.xk : lvb.wk, eVar != null ? eVar.getResourceProvider() : null) : -1, PorterDuff.Mode.SRC_IN));
                    boolean z4 = i2 == 0 ? i5 : 0;
                    hb9Var3.J = gm.a(emVar3, z4, !z4);
                    r6 = 0;
                    gb9Var.setClipChildren(false);
                } else {
                    r6 = 0;
                }
            }
            hb9Var.getImageReceiver().M(r6);
            hb9Var.getImageReceiver().u0 = r6;
            if (hb9Var.getImageReceiver().y() != null) {
                if (i2 == 2) {
                    hb9Var.getImageReceiver().y().J(hb9Var.getImageReceiver().y().e[r6] - i5, r6, r6);
                } else {
                    hb9Var.getImageReceiver().y().J(r6, r6, r6);
                    hb9Var.getImageReceiver().y().start();
                }
            }
            i6 = i16 - i4;
            i7 = i6 >> 1;
            i6 = i2 == i5 ? i7 : i6;
            frameLayout.addView(hb9Var);
            hb9Var.getLayoutParams().width = i4;
            hb9Var.getLayoutParams().height = i4;
            ((FrameLayout.LayoutParams) hb9Var.getLayoutParams()).topMargin = i7;
            ((FrameLayout.LayoutParams) hb9Var.getLayoutParams()).leftMargin = i6;
            if (i2 != i5 && !z) {
                if (tL_availableReaction != null) {
                    hb9Var2.getImageReceiver().d0(lr5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", null, "webp", tL_availableReaction, 1);
                }
                frameLayout.addView(hb9Var2);
                hb9Var2.getLayoutParams().width = i4;
                hb9Var2.getLayoutParams().height = i4;
                ((FrameLayout.LayoutParams) hb9Var2.getLayoutParams()).topMargin = i7;
                ((FrameLayout.LayoutParams) hb9Var2.getLayoutParams()).leftMargin = i6;
            }
            gb9Var.addView(frameLayout);
            frameLayout.getLayoutParams().width = i16;
            frameLayout.getLayoutParams().height = i16;
            int i22 = -i7;
            ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).topMargin = i22;
            int i23 = -i6;
            ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).leftMargin = i23;
            gb9Var.addView(hb9Var3);
            hb9Var3.getLayoutParams().width = i16;
            hb9Var3.getLayoutParams().height = i16;
            hb9Var3.getLayoutParams().width = i16;
            hb9Var3.getLayoutParams().height = i16;
            ((FrameLayout.LayoutParams) hb9Var3.getLayoutParams()).topMargin = i22;
            ((FrameLayout.LayoutParams) hb9Var3.getLayoutParams()).leftMargin = i23;
            frameLayout.setPivotX(i6);
            frameLayout.setPivotY(i7);
        }
        view3.getLocationOnScreen(this.j);
        int[] iArr2 = this.j;
        f6 = iArr2[0];
        f7 = iArr2[i14];
        f3 = view3.getScaleX() * view3.getWidth();
        if (view3 instanceof p7a) {
            float f21 = ((p7a) view3).H;
            if (f21 > 0.0f) {
                f3 = view3.getWidth() * ((f21 * 2.0f) + 1.0f);
                f6 = tg4.y(f3, view3.getWidth(), 2.0f, f6);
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
        e97 e97Var32 = e97Var2;
        gb9 gb9Var2 = new gb9(this, context2, eVar, view52, z, e97Var32, bw1Var4, i4, i2, z3, f202, f4, f5, nb9Var);
        this.i = gb9Var2;
        hb9 hb9Var32 = new hb9(this, context2);
        this.b = hb9Var32;
        hb9Var = new hb9(this, context2);
        this.c = hb9Var;
        hb9Var2 = new hb9(this, context2);
        this.d = hb9Var2;
        if (nb9Var.f == null) {
        }
        if (tL_availableReaction == null) {
        }
        hb9Var.getImageReceiver().M(r6);
        hb9Var.getImageReceiver().u0 = r6;
        if (hb9Var.getImageReceiver().y() != null) {
        }
        i6 = i162 - i4;
        i7 = i6 >> 1;
        if (i2 == i5) {
        }
        frameLayout.addView(hb9Var);
        hb9Var.getLayoutParams().width = i4;
        hb9Var.getLayoutParams().height = i4;
        ((FrameLayout.LayoutParams) hb9Var.getLayoutParams()).topMargin = i7;
        ((FrameLayout.LayoutParams) hb9Var.getLayoutParams()).leftMargin = i6;
        if (i2 != i5) {
            if (tL_availableReaction != null) {
            }
            frameLayout.addView(hb9Var2);
            hb9Var2.getLayoutParams().width = i4;
            hb9Var2.getLayoutParams().height = i4;
            ((FrameLayout.LayoutParams) hb9Var2.getLayoutParams()).topMargin = i7;
            ((FrameLayout.LayoutParams) hb9Var2.getLayoutParams()).leftMargin = i6;
        }
        gb9Var2.addView(frameLayout);
        frameLayout.getLayoutParams().width = i162;
        frameLayout.getLayoutParams().height = i162;
        int i222 = -i7;
        ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).topMargin = i222;
        int i232 = -i6;
        ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).leftMargin = i232;
        gb9Var2.addView(hb9Var32);
        hb9Var32.getLayoutParams().width = i162;
        hb9Var32.getLayoutParams().height = i162;
        hb9Var32.getLayoutParams().width = i162;
        hb9Var32.getLayoutParams().height = i162;
        ((FrameLayout.LayoutParams) hb9Var32.getLayoutParams()).topMargin = i222;
        ((FrameLayout.LayoutParams) hb9Var32.getLayoutParams()).leftMargin = i232;
        frameLayout.setPivotX(i6);
        frameLayout.setPivotY(i7);
    }

    public static String a() {
        return e() + "_" + e() + "_nolimit_pcache";
    }

    public static void b(boolean z) {
        int i = 0;
        while (i < 2) {
            jb9 jb9Var = i == 0 ? B : C;
            if (jb9Var != null) {
                if (z) {
                    jb9Var.c();
                } else {
                    jb9Var.l = true;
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
    public static void d(e eVar, za9 za9Var, hg0 hg0Var, View view, float f, float f2, nb9 nb9Var, int i, int i2) {
        if (hg0Var == null || nb9Var == null || eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        boolean z = true;
        if (kh7.e1().getBoolean("view_animations", true)) {
            if (i2 == 2 || i2 == 0) {
                d(eVar, null, hg0Var, view, 0.0f, 0.0f, nb9Var, i, 1);
            }
            jb9 jb9Var = new jb9(eVar.getParentActivity(), eVar, za9Var, hg0Var, view, f, f2, nb9Var, i, i2, false);
            if (i2 == 1) {
                C = jb9Var;
            } else {
                B = jb9Var;
            }
            if (eVar instanceof bw1) {
                bw1 bw1Var = (bw1) eVar;
                if (i2 != 0) {
                }
                n8 n8Var = bw1Var.i9;
                if (n8Var != null) {
                }
            }
            z = false;
            jb9Var.w = z;
            gb9 gb9Var = jb9Var.i;
            if (z) {
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                layoutParams.height = -1;
                layoutParams.width = -1;
                layoutParams.type = 1000;
                layoutParams.flags = 65816;
                layoutParams.format = -3;
                WindowManager windowManager = eVar.getParentActivity().getWindowManager();
                jb9Var.k = windowManager;
                pl.u3(windowManager, gb9Var, layoutParams);
                jb9Var.k.addView(gb9Var, layoutParams);
            } else {
                ((FrameLayout) eVar.getParentActivity().getWindow().getDecorView()).addView(gb9Var);
            }
            hg0Var.invalidate();
            if (!(hg0Var instanceof ld2) || ((ld2) hg0Var).getCurrentMessagesGroup() == null || hg0Var.getParent() == null) {
                return;
            }
            ((View) hg0Var.getParent()).invalidate();
        }
    }

    public static int e() {
        return (int) ((pl.M(40.0f) * 2.0f) / pl.p);
    }

    public static void f() {
        jb9 jb9Var = B;
        if (jb9Var != null) {
            jb9Var.s = true;
            jb9Var.y = System.currentTimeMillis();
            if (B.a != 0 || System.currentTimeMillis() - E <= 200) {
                return;
            }
            E = System.currentTimeMillis();
            B.v.performHapticFeedback(3);
            return;
        }
        g();
        jb9 jb9Var2 = C;
        if (jb9Var2 != null) {
            View view = jb9Var2.v;
            if (view instanceof ld2) {
                ((ld2) view).O.b(jb9Var2.p);
            } else if (view instanceof em1) {
                ((em1) view).F0.b(jb9Var2.p);
            }
        }
    }

    public static void g() {
        jb9 jb9Var = C;
        if (jb9Var == null || jb9Var.s) {
            return;
        }
        jb9Var.s = true;
        jb9Var.y = System.currentTimeMillis();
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
            gb9 gb9Var = this.i;
            if (z) {
                this.k.removeView(gb9Var);
            } else {
                pl.D2(gb9Var);
            }
        } catch (Exception unused) {
        }
    }
}
