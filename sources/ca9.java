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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ca9 {
    public static ca9 B;
    public static ca9 C;
    public static int D;
    public static long E;
    public boolean A;
    public final int a;
    public final aa9 b;
    public final aa9 c;
    public final aa9 d;
    public final FrameLayout e;
    public final ca9 f;
    public float g;
    public float h;
    public final z99 i;
    public WindowManager k;
    public boolean l;
    public float m;
    public final int n;
    public final long o;
    public final ga9 p;
    public float q;
    public float r;
    public boolean s;
    public final q99 t;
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
    public ca9(Context context, e eVar, s99 s99Var, View view, View view2, float f, float f2, ga9 ga9Var, int i, int i2, boolean z) {
        u87 u87Var;
        Context context2;
        e eVar2;
        View view3;
        ea9 ea9Var;
        long j;
        u87 u87Var2;
        s99 s99Var2;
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
        aa9 aa9Var;
        aa9 aa9Var2;
        TLRPC.TL_availableReaction tL_availableReaction;
        ?? r6;
        int i5;
        TLRPC.Document document;
        String m;
        int i6;
        int i7;
        cw1 cw1Var;
        int i8;
        TLRPC.TL_messageReactions tL_messageReactions;
        this.t = null;
        this.z = z;
        boolean z2 = view instanceof md2;
        if (z2) {
            u87Var = ((md2) view).getMessageObject();
            this.n = u87Var.f1();
            this.o = u87Var.d1();
        } else if (view instanceof fm1) {
            u87Var = ((fm1) view).getMessageObject();
            this.n = u87Var.f1();
            this.o = 0L;
        } else {
            this.n = 0;
            this.o = 0L;
            u87Var = null;
        }
        this.p = ga9Var;
        this.a = i2;
        this.v = view;
        ea9 k = z2 ? ((md2) view).O.k(ga9Var) : view instanceof fm1 ? ((fm1) view).F0.k(ga9Var) : null;
        if (z && i2 == 2) {
            view3 = view2;
            ea9Var = k;
            j = 0;
            u87Var2 = u87Var;
            s99Var2 = s99Var;
            eVar2 = eVar;
            ca9 ca9Var = new ca9(context, eVar2, s99Var2, view, view3, f, f2, ga9Var, i, 1, true);
            context2 = context;
            this.f = ca9Var;
            C = ca9Var;
        } else {
            context2 = context;
            eVar2 = eVar;
            view3 = view2;
            ea9Var = k;
            j = 0;
            u87Var2 = u87Var;
            s99Var2 = s99Var;
        }
        cw1 cw1Var2 = eVar2 instanceof cw1 ? (cw1) eVar2 : null;
        if (s99Var2 != null) {
            su suVar = s99Var2.b;
            int i9 = 0;
            while (true) {
                if (i9 >= suVar.getChildCount()) {
                    break;
                }
                if ((suVar.getChildAt(i9) instanceof q99) && ((q99) suVar.getChildAt(i9)).e.equals(this.p)) {
                    this.t = (q99) suVar.getChildAt(i9);
                    break;
                }
                i9++;
            }
        }
        int i10 = 1;
        if (i2 == 1) {
            Random random = new Random();
            ArrayList<TLRPC.MessagePeerReaction> arrayList = (u87Var2 == null || (tL_messageReactions = u87Var2.k.reactions) == null) ? null : tL_messageReactions.recent_reactions;
            if (arrayList != null && cw1Var2 != null && cw1Var2.a() < j) {
                int i11 = 0;
                while (i11 < arrayList.size()) {
                    if (this.p.equals(arrayList.get(i11).reaction) && arrayList.get(i11).unread) {
                        pc0 pc0Var = new pc0((stb) null);
                        i8 = i10;
                        ImageReceiver imageReceiver = new ImageReceiver(null);
                        long C1 = u87.C1(arrayList.get(i11).peer_id);
                        if (C1 < j) {
                            TLRPC.Chat M0 = ah7.s1(i).M0(Long.valueOf(-C1));
                            if (M0 != null) {
                                pc0Var.p(M0);
                                imageReceiver.U(M0, pc0Var, null);
                                ba9 ba9Var = new ba9();
                                ba9Var.a = imageReceiver;
                                float f8 = 100.0f;
                                ba9Var.e = a10.B(Math.abs(random.nextInt() % 100), 100.0f, 0.1f, 0.3f);
                                ba9Var.h = a10.B(Math.abs(random.nextInt() % 100), 100.0f, 0.4f, 0.8f);
                                ba9Var.i = (Math.abs(random.nextInt() % 100) * 60) / 100.0f;
                                float f9 = 0.4f;
                                ba9Var.b = (int) a10.B(Math.abs(random.nextInt() % 100), 100.0f, 200.0f, 400.0f);
                                float f10 = 0.2f;
                                if (this.x.isEmpty()) {
                                    float f11 = 0.0f;
                                    float f12 = 0.0f;
                                    float f13 = 0.0f;
                                    int i12 = 0;
                                    while (i12 < 10) {
                                        cw1 cw1Var3 = cw1Var2;
                                        float A = en4.A(Math.abs(random.nextInt() % 100), 0.6f, f8, f10);
                                        float A2 = en4.A(Math.abs(random.nextInt() % 100), f9, f8, f10);
                                        float f14 = 2.1474836E9f;
                                        for (int i13 = 0; i13 < this.x.size(); i13++) {
                                            float f15 = ((ba9) this.x.get(i13)).f - A;
                                            float f16 = ((ba9) this.x.get(i13)).g - A2;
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
                                        cw1Var2 = cw1Var3;
                                        f8 = 100.0f;
                                        f10 = 0.2f;
                                        f9 = 0.4f;
                                    }
                                    cw1Var = cw1Var2;
                                    ba9Var.f = f11;
                                    ba9Var.g = f12;
                                } else {
                                    ba9Var.f = en4.A(Math.abs(random.nextInt() % 100), 0.6f, 100.0f, 0.2f);
                                    ba9Var.g = (Math.abs(random.nextInt() % 100) * 0.4f) / 100.0f;
                                    cw1Var = cw1Var2;
                                }
                                this.x.add(ba9Var);
                            }
                            cw1Var = cw1Var2;
                        } else {
                            TLRPC.User X1 = ah7.s1(i).X1(Long.valueOf(C1));
                            if (X1 != null) {
                                pc0Var.q(X1);
                                imageReceiver.U(X1, pc0Var, null);
                                ba9 ba9Var2 = new ba9();
                                ba9Var2.a = imageReceiver;
                                float f82 = 100.0f;
                                ba9Var2.e = a10.B(Math.abs(random.nextInt() % 100), 100.0f, 0.1f, 0.3f);
                                ba9Var2.h = a10.B(Math.abs(random.nextInt() % 100), 100.0f, 0.4f, 0.8f);
                                ba9Var2.i = (Math.abs(random.nextInt() % 100) * 60) / 100.0f;
                                float f92 = 0.4f;
                                ba9Var2.b = (int) a10.B(Math.abs(random.nextInt() % 100), 100.0f, 200.0f, 400.0f);
                                float f102 = 0.2f;
                                if (this.x.isEmpty()) {
                                }
                                this.x.add(ba9Var2);
                            }
                            cw1Var = cw1Var2;
                        }
                    } else {
                        cw1Var = cw1Var2;
                        i8 = i10;
                    }
                    i11++;
                    i10 = i8;
                    cw1Var2 = cw1Var;
                }
            }
        }
        cw1 cw1Var4 = cw1Var2;
        int i14 = i10;
        q99 q99Var = this.t;
        boolean z3 = (q99Var == null && (f == 0.0f || f2 == 0.0f)) ? 0 : i14;
        if (view3 == null) {
            if (q99Var != null) {
                q99Var.getLocationOnScreen(this.j);
                float x = this.j[0] + this.t.b.getX();
                float y = this.j[i14] + this.t.b.getY();
                f3 = this.t.getScaleX() * this.t.b.getWidth();
                view4 = view;
                f4 = x;
                f5 = y;
            } else {
                if (ea9Var != null) {
                    view4 = view;
                    view4.getLocationInWindow(this.j);
                    float f18 = this.j[0];
                    ImageReceiver imageReceiver2 = ea9Var.B;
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
                        f7 = iArr[i14] + f2 + (view4 instanceof md2 ? ((md2) view4).W : 0);
                    } else {
                        f3 = 0.0f;
                        f4 = f;
                        f5 = f2;
                    }
                }
                f3 = 0.0f;
            }
            if (i2 != 2) {
                int M = pl.M((z && mka.j()) ? 60.0f : 34.0f);
                round = (int) ((M * 2.0f) / pl.p);
                i3 = M;
            } else if (i2 != i14) {
                int M2 = pl.M(350.0f);
                Point point = pl.q;
                int round2 = Math.round(Math.min(M2, Math.min(point.x, point.y)) * 0.8f);
                round = (int) (Math.round(Math.min(pl.M(350.0f), Math.min(point.x, point.y)) * 0.7f) / pl.p);
                i3 = round2;
            } else if (z) {
                int M3 = pl.M(mka.j() ? 240.0f : 140.0f);
                round = mka.j() ? (int) ((pl.M(80.0f) * 2.0f) / pl.p) : e();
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
            u87 u87Var3 = u87Var2;
            z99 z99Var = new z99(this, context2, eVar, view5, z, u87Var3, cw1Var4, i4, i2, z3, f20, f4, f5, ga9Var);
            this.i = z99Var;
            aa9 aa9Var3 = new aa9(this, context2);
            this.b = aa9Var3;
            aa9Var = new aa9(this, context2);
            this.c = aa9Var;
            aa9Var2 = new aa9(this, context2);
            this.d = aa9Var2;
            tL_availableReaction = ga9Var.f == null ? (TLRPC.TL_availableReaction) iw6.d0(i).r.get(this.p.f) : null;
            if (tL_availableReaction == null) {
                r6 = 0;
                r6 = 0;
                r6 = 0;
                i5 = 1;
                int i18 = 2;
                if (i2 != 2) {
                    if ((i2 == 1 && hc6.e(4112)) || i2 == 0) {
                        if (i2 == 1) {
                            document = tL_availableReaction.around_animation;
                            m = a();
                        } else {
                            document = tL_availableReaction.effect_animation;
                            m = en4.m(i17, i17, "_");
                        }
                        ImageReceiver imageReceiver3 = aa9Var3.getImageReceiver();
                        StringBuilder sb = new StringBuilder();
                        int i19 = D;
                        D = i19 + 1;
                        sb.append(i19);
                        sb.append("_");
                        imageReceiver3.w1 = ep9.k(sb, this.n, "_");
                        aa9Var3.j(er5.b(document), m, null, null, 0, null);
                        aa9Var3.getImageReceiver().M(0);
                        aa9Var3.getImageReceiver().u0 = false;
                    }
                    if (aa9Var3.getImageReceiver().y() != null) {
                        aa9Var3.getImageReceiver().y().J(0, false, false);
                        aa9Var3.getImageReceiver().y().start();
                    }
                    i18 = 2;
                }
                if (i2 == i18) {
                    TLRPC.Document document2 = z ? tL_availableReaction.select_animation : tL_availableReaction.appear_animation;
                    ImageReceiver imageReceiver4 = aa9Var.getImageReceiver();
                    StringBuilder sb2 = new StringBuilder();
                    int i20 = D;
                    D = i20 + 1;
                    sb2.append(i20);
                    sb2.append("_");
                    imageReceiver4.w1 = ep9.k(sb2, this.n, "_");
                    aa9Var.j(er5.b(document2), en4.m(i15, i15, "_"), null, null, 0, null);
                } else if (i2 == 0) {
                    TLRPC.Document document3 = tL_availableReaction.activate_animation;
                    ImageReceiver imageReceiver5 = aa9Var.getImageReceiver();
                    StringBuilder sb3 = new StringBuilder();
                    int i21 = D;
                    D = i21 + 1;
                    sb3.append(i21);
                    sb3.append("_");
                    imageReceiver5.w1 = ep9.k(sb3, this.n, "_");
                    aa9Var.j(er5.b(document3), en4.m(i15, i15, "_"), null, null, 0, null);
                }
            } else {
                if (ga9Var.g == j) {
                    this.l = true;
                    return;
                }
                if (i2 == 0) {
                    i5 = 1;
                    em emVar = new em(1, i, ga9Var.g);
                    emVar.o(aa9Var);
                    aa9Var.I = emVar;
                    if (aa9Var.K) {
                        emVar.b(aa9Var);
                    }
                } else {
                    i5 = 1;
                    if (i2 == 2) {
                        em emVar2 = new em(2, i, ga9Var.g);
                        emVar2.o(aa9Var);
                        aa9Var.I = emVar2;
                        if (aa9Var.K) {
                            emVar2.b(aa9Var);
                        }
                    }
                }
                if (i2 == 0 || i2 == i5) {
                    em emVar3 = new em(2, i, ga9Var.g);
                    emVar3.setColorFilter(new PorterDuffColorFilter(u87Var3 != null ? wtb.v0(u87Var3.Q5() ? u87Var3.P3() ? wtb.Jc : wtb.tk : u87Var3.P3() ? wtb.xk : wtb.wk, eVar != null ? eVar.getResourceProvider() : null) : -1, PorterDuff.Mode.SRC_IN));
                    boolean z4 = i2 == 0 ? i5 : 0;
                    aa9Var3.J = gm.a(emVar3, z4, !z4);
                    r6 = 0;
                    z99Var.setClipChildren(false);
                } else {
                    r6 = 0;
                }
            }
            aa9Var.getImageReceiver().M(r6);
            aa9Var.getImageReceiver().u0 = r6;
            if (aa9Var.getImageReceiver().y() != null) {
                if (i2 == 2) {
                    aa9Var.getImageReceiver().y().J(aa9Var.getImageReceiver().y().e[r6] - i5, r6, r6);
                } else {
                    aa9Var.getImageReceiver().y().J(r6, r6, r6);
                    aa9Var.getImageReceiver().y().start();
                }
            }
            i6 = i16 - i4;
            i7 = i6 >> 1;
            i6 = i2 == i5 ? i7 : i6;
            frameLayout.addView(aa9Var);
            aa9Var.getLayoutParams().width = i4;
            aa9Var.getLayoutParams().height = i4;
            ((FrameLayout.LayoutParams) aa9Var.getLayoutParams()).topMargin = i7;
            ((FrameLayout.LayoutParams) aa9Var.getLayoutParams()).leftMargin = i6;
            if (i2 != i5 && !z) {
                if (tL_availableReaction != null) {
                    aa9Var2.getImageReceiver().d0(er5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", null, "webp", tL_availableReaction, 1);
                }
                frameLayout.addView(aa9Var2);
                aa9Var2.getLayoutParams().width = i4;
                aa9Var2.getLayoutParams().height = i4;
                ((FrameLayout.LayoutParams) aa9Var2.getLayoutParams()).topMargin = i7;
                ((FrameLayout.LayoutParams) aa9Var2.getLayoutParams()).leftMargin = i6;
            }
            z99Var.addView(frameLayout);
            frameLayout.getLayoutParams().width = i16;
            frameLayout.getLayoutParams().height = i16;
            int i22 = -i7;
            ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).topMargin = i22;
            int i23 = -i6;
            ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).leftMargin = i23;
            z99Var.addView(aa9Var3);
            aa9Var3.getLayoutParams().width = i16;
            aa9Var3.getLayoutParams().height = i16;
            aa9Var3.getLayoutParams().width = i16;
            aa9Var3.getLayoutParams().height = i16;
            ((FrameLayout.LayoutParams) aa9Var3.getLayoutParams()).topMargin = i22;
            ((FrameLayout.LayoutParams) aa9Var3.getLayoutParams()).leftMargin = i23;
            frameLayout.setPivotX(i6);
            frameLayout.setPivotY(i7);
        }
        view3.getLocationOnScreen(this.j);
        int[] iArr2 = this.j;
        f6 = iArr2[0];
        f7 = iArr2[i14];
        f3 = view3.getScaleX() * view3.getWidth();
        if (view3 instanceof h6a) {
            float f21 = ((h6a) view3).H;
            if (f21 > 0.0f) {
                f3 = view3.getWidth() * ((f21 * 2.0f) + 1.0f);
                f6 = en4.w(f3, view3.getWidth(), 2.0f, f6);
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
        u87 u87Var32 = u87Var2;
        z99 z99Var2 = new z99(this, context2, eVar, view52, z, u87Var32, cw1Var4, i4, i2, z3, f202, f4, f5, ga9Var);
        this.i = z99Var2;
        aa9 aa9Var32 = new aa9(this, context2);
        this.b = aa9Var32;
        aa9Var = new aa9(this, context2);
        this.c = aa9Var;
        aa9Var2 = new aa9(this, context2);
        this.d = aa9Var2;
        if (ga9Var.f == null) {
        }
        if (tL_availableReaction == null) {
        }
        aa9Var.getImageReceiver().M(r6);
        aa9Var.getImageReceiver().u0 = r6;
        if (aa9Var.getImageReceiver().y() != null) {
        }
        i6 = i162 - i4;
        i7 = i6 >> 1;
        if (i2 == i5) {
        }
        frameLayout.addView(aa9Var);
        aa9Var.getLayoutParams().width = i4;
        aa9Var.getLayoutParams().height = i4;
        ((FrameLayout.LayoutParams) aa9Var.getLayoutParams()).topMargin = i7;
        ((FrameLayout.LayoutParams) aa9Var.getLayoutParams()).leftMargin = i6;
        if (i2 != i5) {
            if (tL_availableReaction != null) {
            }
            frameLayout.addView(aa9Var2);
            aa9Var2.getLayoutParams().width = i4;
            aa9Var2.getLayoutParams().height = i4;
            ((FrameLayout.LayoutParams) aa9Var2.getLayoutParams()).topMargin = i7;
            ((FrameLayout.LayoutParams) aa9Var2.getLayoutParams()).leftMargin = i6;
        }
        z99Var2.addView(frameLayout);
        frameLayout.getLayoutParams().width = i162;
        frameLayout.getLayoutParams().height = i162;
        int i222 = -i7;
        ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).topMargin = i222;
        int i232 = -i6;
        ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).leftMargin = i232;
        z99Var2.addView(aa9Var32);
        aa9Var32.getLayoutParams().width = i162;
        aa9Var32.getLayoutParams().height = i162;
        aa9Var32.getLayoutParams().width = i162;
        aa9Var32.getLayoutParams().height = i162;
        ((FrameLayout.LayoutParams) aa9Var32.getLayoutParams()).topMargin = i222;
        ((FrameLayout.LayoutParams) aa9Var32.getLayoutParams()).leftMargin = i232;
        frameLayout.setPivotX(i6);
        frameLayout.setPivotY(i7);
    }

    public static String a() {
        return e() + "_" + e() + "_nolimit_pcache";
    }

    public static void b(boolean z) {
        int i = 0;
        while (i < 2) {
            ca9 ca9Var = i == 0 ? B : C;
            if (ca9Var != null) {
                if (z) {
                    ca9Var.c();
                } else {
                    ca9Var.l = true;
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
    public static void d(e eVar, s99 s99Var, hg0 hg0Var, View view, float f, float f2, ga9 ga9Var, int i, int i2) {
        if (hg0Var == null || ga9Var == null || eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        boolean z = true;
        if (ah7.e1().getBoolean("view_animations", true)) {
            if (i2 == 2 || i2 == 0) {
                d(eVar, null, hg0Var, view, 0.0f, 0.0f, ga9Var, i, 1);
            }
            ca9 ca9Var = new ca9(eVar.getParentActivity(), eVar, s99Var, hg0Var, view, f, f2, ga9Var, i, i2, false);
            if (i2 == 1) {
                C = ca9Var;
            } else {
                B = ca9Var;
            }
            if (eVar instanceof cw1) {
                cw1 cw1Var = (cw1) eVar;
                if (i2 != 0) {
                }
                m8 m8Var = cw1Var.i9;
                if (m8Var != null) {
                }
            }
            z = false;
            ca9Var.w = z;
            z99 z99Var = ca9Var.i;
            if (z) {
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                layoutParams.height = -1;
                layoutParams.width = -1;
                layoutParams.type = 1000;
                layoutParams.flags = 65816;
                layoutParams.format = -3;
                WindowManager windowManager = eVar.getParentActivity().getWindowManager();
                ca9Var.k = windowManager;
                pl.u3(windowManager, z99Var, layoutParams);
                ca9Var.k.addView(z99Var, layoutParams);
            } else {
                ((FrameLayout) eVar.getParentActivity().getWindow().getDecorView()).addView(z99Var);
            }
            hg0Var.invalidate();
            if (!(hg0Var instanceof md2) || ((md2) hg0Var).getCurrentMessagesGroup() == null || hg0Var.getParent() == null) {
                return;
            }
            ((View) hg0Var.getParent()).invalidate();
        }
    }

    public static int e() {
        return (int) ((pl.M(40.0f) * 2.0f) / pl.p);
    }

    public static void f() {
        ca9 ca9Var = B;
        if (ca9Var != null) {
            ca9Var.s = true;
            ca9Var.y = System.currentTimeMillis();
            if (B.a != 0 || System.currentTimeMillis() - E <= 200) {
                return;
            }
            E = System.currentTimeMillis();
            B.v.performHapticFeedback(3);
            return;
        }
        g();
        ca9 ca9Var2 = C;
        if (ca9Var2 != null) {
            View view = ca9Var2.v;
            if (view instanceof md2) {
                ((md2) view).O.b(ca9Var2.p);
            } else if (view instanceof fm1) {
                ((fm1) view).F0.b(ca9Var2.p);
            }
        }
    }

    public static void g() {
        ca9 ca9Var = C;
        if (ca9Var == null || ca9Var.s) {
            return;
        }
        ca9Var.s = true;
        ca9Var.y = System.currentTimeMillis();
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
            z99 z99Var = this.i;
            if (z) {
                this.k.removeView(z99Var);
            } else {
                pl.D2(z99Var);
            }
        } catch (Exception unused) {
        }
    }
}
