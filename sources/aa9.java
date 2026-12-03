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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class aa9 {
    public static aa9 B;
    public static aa9 C;
    public static int D;
    public static long E;
    public boolean A;
    public final int a;
    public final y99 b;
    public final y99 c;
    public final y99 d;
    public final FrameLayout e;
    public final aa9 f;
    public float g;
    public float h;
    public final x99 i;
    public WindowManager k;
    public boolean l;
    public float m;
    public final int n;
    public final long o;
    public final ea9 p;
    public float q;
    public float r;
    public boolean s;
    public final o99 t;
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
    public aa9(Context context, e eVar, q99 q99Var, View view, View view2, float f, float f2, ea9 ea9Var, int i, int i2, boolean z) {
        s87 s87Var;
        Context context2;
        e eVar2;
        View view3;
        ca9 ca9Var;
        long j;
        s87 s87Var2;
        q99 q99Var2;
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
        y99 y99Var;
        y99 y99Var2;
        TLRPC.TL_availableReaction tL_availableReaction;
        ?? r6;
        int i5;
        TLRPC.Document document;
        String m;
        int i6;
        int i7;
        bw1 bw1Var;
        int i8;
        TLRPC.TL_messageReactions tL_messageReactions;
        this.t = null;
        this.z = z;
        boolean z2 = view instanceof ld2;
        if (z2) {
            s87Var = ((ld2) view).getMessageObject();
            this.n = s87Var.e1();
            this.o = s87Var.c1();
        } else if (view instanceof em1) {
            s87Var = ((em1) view).getMessageObject();
            this.n = s87Var.e1();
            this.o = 0L;
        } else {
            this.n = 0;
            this.o = 0L;
            s87Var = null;
        }
        this.p = ea9Var;
        this.a = i2;
        this.v = view;
        ca9 k = z2 ? ((ld2) view).O.k(ea9Var) : view instanceof em1 ? ((em1) view).F0.k(ea9Var) : null;
        if (z && i2 == 2) {
            view3 = view2;
            ca9Var = k;
            j = 0;
            s87Var2 = s87Var;
            q99Var2 = q99Var;
            eVar2 = eVar;
            aa9 aa9Var = new aa9(context, eVar2, q99Var2, view, view3, f, f2, ea9Var, i, 1, true);
            context2 = context;
            this.f = aa9Var;
            C = aa9Var;
        } else {
            context2 = context;
            eVar2 = eVar;
            view3 = view2;
            ca9Var = k;
            j = 0;
            s87Var2 = s87Var;
            q99Var2 = q99Var;
        }
        bw1 bw1Var2 = eVar2 instanceof bw1 ? (bw1) eVar2 : null;
        if (q99Var2 != null) {
            ru ruVar = q99Var2.b;
            int i9 = 0;
            while (true) {
                if (i9 >= ruVar.getChildCount()) {
                    break;
                }
                if ((ruVar.getChildAt(i9) instanceof o99) && ((o99) ruVar.getChildAt(i9)).e.equals(this.p)) {
                    this.t = (o99) ruVar.getChildAt(i9);
                    break;
                }
                i9++;
            }
        }
        int i10 = 1;
        if (i2 == 1) {
            Random random = new Random();
            ArrayList<TLRPC.MessagePeerReaction> arrayList = (s87Var2 == null || (tL_messageReactions = s87Var2.k.reactions) == null) ? null : tL_messageReactions.recent_reactions;
            if (arrayList != null && bw1Var2 != null && bw1Var2.a() < j) {
                int i11 = 0;
                while (i11 < arrayList.size()) {
                    if (this.p.equals(arrayList.get(i11).reaction) && arrayList.get(i11).unread) {
                        oc0 oc0Var = new oc0((rtb) null);
                        i8 = i10;
                        ImageReceiver imageReceiver = new ImageReceiver(null);
                        long B1 = s87.B1(arrayList.get(i11).peer_id);
                        if (B1 < j) {
                            TLRPC.Chat M0 = yg7.s1(i).M0(Long.valueOf(-B1));
                            if (M0 != null) {
                                oc0Var.p(M0);
                                imageReceiver.U(M0, oc0Var, null);
                                z99 z99Var = new z99();
                                z99Var.a = imageReceiver;
                                float f8 = 100.0f;
                                z99Var.e = z00.B(Math.abs(random.nextInt() % 100), 100.0f, 0.1f, 0.3f);
                                z99Var.h = z00.B(Math.abs(random.nextInt() % 100), 100.0f, 0.4f, 0.8f);
                                z99Var.i = (Math.abs(random.nextInt() % 100) * 60) / 100.0f;
                                float f9 = 0.4f;
                                z99Var.b = (int) z00.B(Math.abs(random.nextInt() % 100), 100.0f, 200.0f, 400.0f);
                                float f10 = 0.2f;
                                if (this.x.isEmpty()) {
                                    float f11 = 0.0f;
                                    float f12 = 0.0f;
                                    float f13 = 0.0f;
                                    int i12 = 0;
                                    while (i12 < 10) {
                                        bw1 bw1Var3 = bw1Var2;
                                        float d = my6.d(Math.abs(random.nextInt() % 100), 0.6f, f8, f10);
                                        float d2 = my6.d(Math.abs(random.nextInt() % 100), f9, f8, f10);
                                        float f14 = 2.1474836E9f;
                                        for (int i13 = 0; i13 < this.x.size(); i13++) {
                                            float f15 = ((z99) this.x.get(i13)).f - d;
                                            float f16 = ((z99) this.x.get(i13)).g - d2;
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
                                    z99Var.f = f11;
                                    z99Var.g = f12;
                                } else {
                                    z99Var.f = my6.d(Math.abs(random.nextInt() % 100), 0.6f, 100.0f, 0.2f);
                                    z99Var.g = (Math.abs(random.nextInt() % 100) * 0.4f) / 100.0f;
                                    bw1Var = bw1Var2;
                                }
                                this.x.add(z99Var);
                            }
                            bw1Var = bw1Var2;
                        } else {
                            TLRPC.User X1 = yg7.s1(i).X1(Long.valueOf(B1));
                            if (X1 != null) {
                                oc0Var.q(X1);
                                imageReceiver.U(X1, oc0Var, null);
                                z99 z99Var2 = new z99();
                                z99Var2.a = imageReceiver;
                                float f82 = 100.0f;
                                z99Var2.e = z00.B(Math.abs(random.nextInt() % 100), 100.0f, 0.1f, 0.3f);
                                z99Var2.h = z00.B(Math.abs(random.nextInt() % 100), 100.0f, 0.4f, 0.8f);
                                z99Var2.i = (Math.abs(random.nextInt() % 100) * 60) / 100.0f;
                                float f92 = 0.4f;
                                z99Var2.b = (int) z00.B(Math.abs(random.nextInt() % 100), 100.0f, 200.0f, 400.0f);
                                float f102 = 0.2f;
                                if (this.x.isEmpty()) {
                                }
                                this.x.add(z99Var2);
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
        o99 o99Var = this.t;
        boolean z3 = (o99Var == null && (f == 0.0f || f2 == 0.0f)) ? 0 : i14;
        if (view3 == null) {
            if (o99Var != null) {
                o99Var.getLocationOnScreen(this.j);
                float x = this.j[0] + this.t.b.getX();
                float y = this.j[i14] + this.t.b.getY();
                f3 = this.t.getScaleX() * this.t.b.getWidth();
                view4 = view;
                f4 = x;
                f5 = y;
            } else {
                if (ca9Var != null) {
                    view4 = view;
                    view4.getLocationInWindow(this.j);
                    float f18 = this.j[0];
                    ImageReceiver imageReceiver2 = ca9Var.B;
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
                int M = ol.M((z && lka.j()) ? 60.0f : 34.0f);
                round = (int) ((M * 2.0f) / ol.p);
                i3 = M;
            } else if (i2 != i14) {
                int M2 = ol.M(350.0f);
                Point point = ol.q;
                int round2 = Math.round(Math.min(M2, Math.min(point.x, point.y)) * 0.8f);
                round = (int) (Math.round(Math.min(ol.M(350.0f), Math.min(point.x, point.y)) * 0.7f) / ol.p);
                i3 = round2;
            } else if (z) {
                int M3 = ol.M(lka.j() ? 240.0f : 140.0f);
                round = lka.j() ? (int) ((ol.M(80.0f) * 2.0f) / ol.p) : e();
                i3 = M3;
            } else {
                i3 = ol.M(80.0f);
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
            s87 s87Var3 = s87Var2;
            x99 x99Var = new x99(this, context2, eVar, view5, z, s87Var3, bw1Var4, i4, i2, z3, f20, f4, f5, ea9Var);
            this.i = x99Var;
            y99 y99Var3 = new y99(this, context2);
            this.b = y99Var3;
            y99Var = new y99(this, context2);
            this.c = y99Var;
            y99Var2 = new y99(this, context2);
            this.d = y99Var2;
            tL_availableReaction = ea9Var.f == null ? (TLRPC.TL_availableReaction) gw6.d0(i).r.get(this.p.f) : null;
            if (tL_availableReaction == null) {
                r6 = 0;
                r6 = 0;
                r6 = 0;
                i5 = 1;
                int i18 = 2;
                if (i2 != 2) {
                    if ((i2 == 1 && fc6.e(4112)) || i2 == 0) {
                        if (i2 == 1) {
                            document = tL_availableReaction.around_animation;
                            m = a();
                        } else {
                            document = tL_availableReaction.effect_animation;
                            m = ig4.m(i17, i17, "_");
                        }
                        ImageReceiver imageReceiver3 = y99Var3.getImageReceiver();
                        StringBuilder sb = new StringBuilder();
                        int i19 = D;
                        D = i19 + 1;
                        sb.append(i19);
                        sb.append("_");
                        imageReceiver3.w1 = cn9.l(sb, this.n, "_");
                        y99Var3.j(cr5.b(document), m, null, null, 0, null);
                        y99Var3.getImageReceiver().M(0);
                        y99Var3.getImageReceiver().u0 = false;
                    }
                    if (y99Var3.getImageReceiver().y() != null) {
                        y99Var3.getImageReceiver().y().J(0, false, false);
                        y99Var3.getImageReceiver().y().start();
                    }
                    i18 = 2;
                }
                if (i2 == i18) {
                    TLRPC.Document document2 = z ? tL_availableReaction.select_animation : tL_availableReaction.appear_animation;
                    ImageReceiver imageReceiver4 = y99Var.getImageReceiver();
                    StringBuilder sb2 = new StringBuilder();
                    int i20 = D;
                    D = i20 + 1;
                    sb2.append(i20);
                    sb2.append("_");
                    imageReceiver4.w1 = cn9.l(sb2, this.n, "_");
                    y99Var.j(cr5.b(document2), ig4.m(i15, i15, "_"), null, null, 0, null);
                } else if (i2 == 0) {
                    TLRPC.Document document3 = tL_availableReaction.activate_animation;
                    ImageReceiver imageReceiver5 = y99Var.getImageReceiver();
                    StringBuilder sb3 = new StringBuilder();
                    int i21 = D;
                    D = i21 + 1;
                    sb3.append(i21);
                    sb3.append("_");
                    imageReceiver5.w1 = cn9.l(sb3, this.n, "_");
                    y99Var.j(cr5.b(document3), ig4.m(i15, i15, "_"), null, null, 0, null);
                }
            } else {
                if (ea9Var.g == j) {
                    this.l = true;
                    return;
                }
                if (i2 == 0) {
                    i5 = 1;
                    dm dmVar = new dm(1, i, ea9Var.g);
                    dmVar.o(y99Var);
                    y99Var.I = dmVar;
                    if (y99Var.K) {
                        dmVar.b(y99Var);
                    }
                } else {
                    i5 = 1;
                    if (i2 == 2) {
                        dm dmVar2 = new dm(2, i, ea9Var.g);
                        dmVar2.o(y99Var);
                        y99Var.I = dmVar2;
                        if (y99Var.K) {
                            dmVar2.b(y99Var);
                        }
                    }
                }
                if (i2 == 0 || i2 == i5) {
                    dm dmVar3 = new dm(2, i, ea9Var.g);
                    dmVar3.setColorFilter(new PorterDuffColorFilter(s87Var3 != null ? wtb.v0(s87Var3.P5() ? s87Var3.O3() ? wtb.Jc : wtb.tk : s87Var3.O3() ? wtb.xk : wtb.wk, eVar != null ? eVar.getResourceProvider() : null) : -1, PorterDuff.Mode.SRC_IN));
                    boolean z4 = i2 == 0 ? i5 : 0;
                    y99Var3.J = fm.a(dmVar3, z4, !z4);
                    r6 = 0;
                    x99Var.setClipChildren(false);
                } else {
                    r6 = 0;
                }
            }
            y99Var.getImageReceiver().M(r6);
            y99Var.getImageReceiver().u0 = r6;
            if (y99Var.getImageReceiver().y() != null) {
                if (i2 == 2) {
                    y99Var.getImageReceiver().y().J(y99Var.getImageReceiver().y().e[r6] - i5, r6, r6);
                } else {
                    y99Var.getImageReceiver().y().J(r6, r6, r6);
                    y99Var.getImageReceiver().y().start();
                }
            }
            i6 = i16 - i4;
            i7 = i6 >> 1;
            i6 = i2 == i5 ? i7 : i6;
            frameLayout.addView(y99Var);
            y99Var.getLayoutParams().width = i4;
            y99Var.getLayoutParams().height = i4;
            ((FrameLayout.LayoutParams) y99Var.getLayoutParams()).topMargin = i7;
            ((FrameLayout.LayoutParams) y99Var.getLayoutParams()).leftMargin = i6;
            if (i2 != i5 && !z) {
                if (tL_availableReaction != null) {
                    y99Var2.getImageReceiver().d0(cr5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", null, "webp", tL_availableReaction, 1);
                }
                frameLayout.addView(y99Var2);
                y99Var2.getLayoutParams().width = i4;
                y99Var2.getLayoutParams().height = i4;
                ((FrameLayout.LayoutParams) y99Var2.getLayoutParams()).topMargin = i7;
                ((FrameLayout.LayoutParams) y99Var2.getLayoutParams()).leftMargin = i6;
            }
            x99Var.addView(frameLayout);
            frameLayout.getLayoutParams().width = i16;
            frameLayout.getLayoutParams().height = i16;
            int i22 = -i7;
            ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).topMargin = i22;
            int i23 = -i6;
            ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).leftMargin = i23;
            x99Var.addView(y99Var3);
            y99Var3.getLayoutParams().width = i16;
            y99Var3.getLayoutParams().height = i16;
            y99Var3.getLayoutParams().width = i16;
            y99Var3.getLayoutParams().height = i16;
            ((FrameLayout.LayoutParams) y99Var3.getLayoutParams()).topMargin = i22;
            ((FrameLayout.LayoutParams) y99Var3.getLayoutParams()).leftMargin = i23;
            frameLayout.setPivotX(i6);
            frameLayout.setPivotY(i7);
        }
        view3.getLocationOnScreen(this.j);
        int[] iArr2 = this.j;
        f6 = iArr2[0];
        f7 = iArr2[i14];
        f3 = view3.getScaleX() * view3.getWidth();
        if (view3 instanceof g6a) {
            float f21 = ((g6a) view3).H;
            if (f21 > 0.0f) {
                f3 = view3.getWidth() * ((f21 * 2.0f) + 1.0f);
                f6 = ig4.x(f3, view3.getWidth(), 2.0f, f6);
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
        s87 s87Var32 = s87Var2;
        x99 x99Var2 = new x99(this, context2, eVar, view52, z, s87Var32, bw1Var4, i4, i2, z3, f202, f4, f5, ea9Var);
        this.i = x99Var2;
        y99 y99Var32 = new y99(this, context2);
        this.b = y99Var32;
        y99Var = new y99(this, context2);
        this.c = y99Var;
        y99Var2 = new y99(this, context2);
        this.d = y99Var2;
        if (ea9Var.f == null) {
        }
        if (tL_availableReaction == null) {
        }
        y99Var.getImageReceiver().M(r6);
        y99Var.getImageReceiver().u0 = r6;
        if (y99Var.getImageReceiver().y() != null) {
        }
        i6 = i162 - i4;
        i7 = i6 >> 1;
        if (i2 == i5) {
        }
        frameLayout.addView(y99Var);
        y99Var.getLayoutParams().width = i4;
        y99Var.getLayoutParams().height = i4;
        ((FrameLayout.LayoutParams) y99Var.getLayoutParams()).topMargin = i7;
        ((FrameLayout.LayoutParams) y99Var.getLayoutParams()).leftMargin = i6;
        if (i2 != i5) {
            if (tL_availableReaction != null) {
            }
            frameLayout.addView(y99Var2);
            y99Var2.getLayoutParams().width = i4;
            y99Var2.getLayoutParams().height = i4;
            ((FrameLayout.LayoutParams) y99Var2.getLayoutParams()).topMargin = i7;
            ((FrameLayout.LayoutParams) y99Var2.getLayoutParams()).leftMargin = i6;
        }
        x99Var2.addView(frameLayout);
        frameLayout.getLayoutParams().width = i162;
        frameLayout.getLayoutParams().height = i162;
        int i222 = -i7;
        ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).topMargin = i222;
        int i232 = -i6;
        ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).leftMargin = i232;
        x99Var2.addView(y99Var32);
        y99Var32.getLayoutParams().width = i162;
        y99Var32.getLayoutParams().height = i162;
        y99Var32.getLayoutParams().width = i162;
        y99Var32.getLayoutParams().height = i162;
        ((FrameLayout.LayoutParams) y99Var32.getLayoutParams()).topMargin = i222;
        ((FrameLayout.LayoutParams) y99Var32.getLayoutParams()).leftMargin = i232;
        frameLayout.setPivotX(i6);
        frameLayout.setPivotY(i7);
    }

    public static String a() {
        return e() + "_" + e() + "_nolimit_pcache";
    }

    public static void b(boolean z) {
        int i = 0;
        while (i < 2) {
            aa9 aa9Var = i == 0 ? B : C;
            if (aa9Var != null) {
                if (z) {
                    aa9Var.c();
                } else {
                    aa9Var.l = true;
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
    public static void d(e eVar, q99 q99Var, gg0 gg0Var, View view, float f, float f2, ea9 ea9Var, int i, int i2) {
        if (gg0Var == null || ea9Var == null || eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        boolean z = true;
        if (yg7.e1().getBoolean("view_animations", true)) {
            if (i2 == 2 || i2 == 0) {
                d(eVar, null, gg0Var, view, 0.0f, 0.0f, ea9Var, i, 1);
            }
            aa9 aa9Var = new aa9(eVar.getParentActivity(), eVar, q99Var, gg0Var, view, f, f2, ea9Var, i, i2, false);
            if (i2 == 1) {
                C = aa9Var;
            } else {
                B = aa9Var;
            }
            if (eVar instanceof bw1) {
                bw1 bw1Var = (bw1) eVar;
                if (i2 != 0) {
                }
                m8 m8Var = bw1Var.i9;
                if (m8Var != null) {
                }
            }
            z = false;
            aa9Var.w = z;
            x99 x99Var = aa9Var.i;
            if (z) {
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                layoutParams.height = -1;
                layoutParams.width = -1;
                layoutParams.type = 1000;
                layoutParams.flags = 65816;
                layoutParams.format = -3;
                WindowManager windowManager = eVar.getParentActivity().getWindowManager();
                aa9Var.k = windowManager;
                ol.t3(windowManager, x99Var, layoutParams);
                aa9Var.k.addView(x99Var, layoutParams);
            } else {
                ((FrameLayout) eVar.getParentActivity().getWindow().getDecorView()).addView(x99Var);
            }
            gg0Var.invalidate();
            if (!(gg0Var instanceof ld2) || ((ld2) gg0Var).getCurrentMessagesGroup() == null || gg0Var.getParent() == null) {
                return;
            }
            ((View) gg0Var.getParent()).invalidate();
        }
    }

    public static int e() {
        return (int) ((ol.M(40.0f) * 2.0f) / ol.p);
    }

    public static void f() {
        aa9 aa9Var = B;
        if (aa9Var != null) {
            aa9Var.s = true;
            aa9Var.y = System.currentTimeMillis();
            if (B.a != 0 || System.currentTimeMillis() - E <= 200) {
                return;
            }
            E = System.currentTimeMillis();
            B.v.performHapticFeedback(3);
            return;
        }
        g();
        aa9 aa9Var2 = C;
        if (aa9Var2 != null) {
            View view = aa9Var2.v;
            if (view instanceof ld2) {
                ((ld2) view).O.b(aa9Var2.p);
            } else if (view instanceof em1) {
                ((em1) view).F0.b(aa9Var2.p);
            }
        }
    }

    public static void g() {
        aa9 aa9Var = C;
        if (aa9Var == null || aa9Var.s) {
            return;
        }
        aa9Var.s = true;
        aa9Var.y = System.currentTimeMillis();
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
            x99 x99Var = this.i;
            if (z) {
                this.k.removeView(x99Var);
            } else {
                ol.C2(x99Var);
            }
        } catch (Exception unused) {
        }
    }
}
