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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gl9 {
    public static gl9 B;
    public static gl9 C;
    public static int D;
    public static long E;
    public boolean A;
    public final int a;
    public final el9 b;
    public final el9 c;
    public final el9 d;
    public final FrameLayout e;
    public final gl9 f;
    public float g;
    public float h;
    public final dl9 i;
    public WindowManager k;
    public boolean l;
    public float m;
    public final int n;
    public final long o;
    public final kl9 p;
    public float q;
    public float r;
    public boolean s;
    public final uk9 t;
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
    public gl9(Context context, e eVar, wk9 wk9Var, View view, View view2, float f, float f2, kl9 kl9Var, int i, int i2, boolean z) {
        hh7 hh7Var;
        Context context2;
        e eVar2;
        View view3;
        il9 il9Var;
        long j;
        hh7 hh7Var2;
        wk9 wk9Var2;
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
        el9 el9Var;
        el9 el9Var2;
        TLRPC.TL_availableReaction tL_availableReaction;
        ?? r6;
        int i5;
        TLRPC.Document document;
        String o;
        int i6;
        int i7;
        qx1 qx1Var;
        int i8;
        TLRPC.TL_messageReactions tL_messageReactions;
        this.t = null;
        this.z = z;
        boolean z2 = view instanceof vf2;
        if (z2) {
            hh7Var = ((vf2) view).getMessageObject();
            this.n = hh7Var.i1();
            this.o = hh7Var.g1();
        } else if (view instanceof yn1) {
            hh7Var = ((yn1) view).getMessageObject();
            this.n = hh7Var.i1();
            this.o = 0L;
        } else {
            this.n = 0;
            this.o = 0L;
            hh7Var = null;
        }
        this.p = kl9Var;
        this.a = i2;
        this.v = view;
        il9 k = z2 ? ((vf2) view).R.k(kl9Var) : view instanceof yn1 ? ((yn1) view).d0.k(kl9Var) : null;
        if (z && i2 == 2) {
            view3 = view2;
            il9Var = k;
            j = 0;
            hh7Var2 = hh7Var;
            wk9Var2 = wk9Var;
            eVar2 = eVar;
            gl9 gl9Var = new gl9(context, eVar2, wk9Var2, view, view3, f, f2, kl9Var, i, 1, true);
            context2 = context;
            this.f = gl9Var;
            C = gl9Var;
        } else {
            context2 = context;
            eVar2 = eVar;
            view3 = view2;
            il9Var = k;
            j = 0;
            hh7Var2 = hh7Var;
            wk9Var2 = wk9Var;
        }
        qx1 qx1Var2 = eVar2 instanceof qx1 ? (qx1) eVar2 : null;
        if (wk9Var2 != null) {
            cw cwVar = wk9Var2.b;
            int i9 = 0;
            while (true) {
                if (i9 >= cwVar.getChildCount()) {
                    break;
                }
                if ((cwVar.getChildAt(i9) instanceof uk9) && ((uk9) cwVar.getChildAt(i9)).e.equals(this.p)) {
                    this.t = (uk9) cwVar.getChildAt(i9);
                    break;
                }
                i9++;
            }
        }
        int i10 = 1;
        if (i2 == 1) {
            Random random = new Random();
            ArrayList<TLRPC.MessagePeerReaction> arrayList = (hh7Var2 == null || (tL_messageReactions = hh7Var2.k.reactions) == null) ? null : tL_messageReactions.recent_reactions;
            if (arrayList != null && qx1Var2 != null && qx1Var2.a() < j) {
                int i11 = 0;
                while (i11 < arrayList.size()) {
                    if (this.p.equals(arrayList.get(i11).reaction) && arrayList.get(i11).unread) {
                        je0 je0Var = new je0((bqd) null);
                        i8 = i10;
                        ImageReceiver imageReceiver = new ImageReceiver(null);
                        long F1 = hh7.F1(arrayList.get(i11).peer_id);
                        if (F1 < j) {
                            TLRPC.Chat O0 = wp7.w1(i).O0(Long.valueOf(-F1));
                            if (O0 != null) {
                                je0Var.p(O0);
                                imageReceiver.T(O0, je0Var, null);
                                fl9 fl9Var = new fl9();
                                fl9Var.a = imageReceiver;
                                float f8 = 100.0f;
                                fl9Var.e = w50.B(Math.abs(random.nextInt() % 100), 100.0f, 0.1f, 0.3f);
                                fl9Var.h = w50.B(Math.abs(random.nextInt() % 100), 100.0f, 0.4f, 0.8f);
                                fl9Var.i = (Math.abs(random.nextInt() % 100) * 60) / 100.0f;
                                float f9 = 0.4f;
                                fl9Var.b = (int) w50.B(Math.abs(random.nextInt() % 100), 100.0f, 200.0f, 400.0f);
                                float f10 = 0.2f;
                                if (this.x.isEmpty()) {
                                    float f11 = 0.0f;
                                    float f12 = 0.0f;
                                    float f13 = 0.0f;
                                    int i12 = 0;
                                    while (i12 < 10) {
                                        qx1 qx1Var3 = qx1Var2;
                                        float c = cz6.c(Math.abs(random.nextInt() % 100), 0.6f, f8, f10);
                                        float c2 = cz6.c(Math.abs(random.nextInt() % 100), f9, f8, f10);
                                        float f14 = 2.1474836E9f;
                                        for (int i13 = 0; i13 < this.x.size(); i13++) {
                                            float f15 = ((fl9) this.x.get(i13)).f - c;
                                            float f16 = ((fl9) this.x.get(i13)).g - c2;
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
                                        qx1Var2 = qx1Var3;
                                        f8 = 100.0f;
                                        f10 = 0.2f;
                                        f9 = 0.4f;
                                    }
                                    qx1Var = qx1Var2;
                                    fl9Var.f = f11;
                                    fl9Var.g = f12;
                                } else {
                                    fl9Var.f = cz6.c(Math.abs(random.nextInt() % 100), 0.6f, 100.0f, 0.2f);
                                    fl9Var.g = (Math.abs(random.nextInt() % 100) * 0.4f) / 100.0f;
                                    qx1Var = qx1Var2;
                                }
                                this.x.add(fl9Var);
                            }
                            qx1Var = qx1Var2;
                        } else {
                            TLRPC.User b2 = wp7.w1(i).b2(Long.valueOf(F1));
                            if (b2 != null) {
                                je0Var.q(b2);
                                imageReceiver.T(b2, je0Var, null);
                                fl9 fl9Var2 = new fl9();
                                fl9Var2.a = imageReceiver;
                                float f82 = 100.0f;
                                fl9Var2.e = w50.B(Math.abs(random.nextInt() % 100), 100.0f, 0.1f, 0.3f);
                                fl9Var2.h = w50.B(Math.abs(random.nextInt() % 100), 100.0f, 0.4f, 0.8f);
                                fl9Var2.i = (Math.abs(random.nextInt() % 100) * 60) / 100.0f;
                                float f92 = 0.4f;
                                fl9Var2.b = (int) w50.B(Math.abs(random.nextInt() % 100), 100.0f, 200.0f, 400.0f);
                                float f102 = 0.2f;
                                if (this.x.isEmpty()) {
                                }
                                this.x.add(fl9Var2);
                            }
                            qx1Var = qx1Var2;
                        }
                    } else {
                        qx1Var = qx1Var2;
                        i8 = i10;
                    }
                    i11++;
                    i10 = i8;
                    qx1Var2 = qx1Var;
                }
            }
        }
        qx1 qx1Var4 = qx1Var2;
        int i14 = i10;
        uk9 uk9Var = this.t;
        boolean z3 = (uk9Var == null && (f == 0.0f || f2 == 0.0f)) ? 0 : i14;
        if (view3 == null) {
            if (uk9Var != null) {
                uk9Var.getLocationOnScreen(this.j);
                float x = this.j[0] + this.t.b.getX();
                float y = this.j[i14] + this.t.b.getY();
                f3 = this.t.getScaleX() * this.t.b.getWidth();
                view4 = view;
                f4 = x;
                f5 = y;
            } else {
                if (il9Var != null) {
                    view4 = view;
                    view4.getLocationInWindow(this.j);
                    float f18 = this.j[0];
                    ImageReceiver imageReceiver2 = il9Var.B;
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
                        f7 = iArr[i14] + f2 + (view4 instanceof vf2 ? ((vf2) view4).c0 : 0);
                    } else {
                        f3 = 0.0f;
                        f4 = f;
                        f5 = f2;
                    }
                }
                f3 = 0.0f;
            }
            if (i2 != 2) {
                int M = an.M((z && pwa.j()) ? 60.0f : 34.0f);
                round = (int) ((M * 2.0f) / an.p);
                i3 = M;
            } else if (i2 != i14) {
                int M2 = an.M(350.0f);
                Point point = an.q;
                int round2 = Math.round(Math.min(M2, Math.min(point.x, point.y)) * 0.8f);
                round = (int) (Math.round(Math.min(an.M(350.0f), Math.min(point.x, point.y)) * 0.7f) / an.p);
                i3 = round2;
            } else if (z) {
                int M3 = an.M(pwa.j() ? 240.0f : 140.0f);
                round = pwa.j() ? (int) ((an.M(80.0f) * 2.0f) / an.p) : e();
                i3 = M3;
            } else {
                i3 = an.M(80.0f);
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
            hh7 hh7Var3 = hh7Var2;
            dl9 dl9Var = new dl9(this, context2, eVar, view5, z, hh7Var3, qx1Var4, i4, i2, z3, f20, f4, f5, kl9Var);
            this.i = dl9Var;
            el9 el9Var3 = new el9(this, context2);
            this.b = el9Var3;
            el9Var = new el9(this, context2);
            this.c = el9Var;
            el9Var2 = new el9(this, context2);
            this.d = el9Var2;
            tL_availableReaction = kl9Var.f == null ? (TLRPC.TL_availableReaction) c57.e0(i).r.get(this.p.f) : null;
            if (tL_availableReaction == null) {
                r6 = 0;
                r6 = 0;
                r6 = 0;
                i5 = 1;
                int i18 = 2;
                if (i2 != 2) {
                    if ((i2 == 1 && gl6.e(4112)) || i2 == 0) {
                        if (i2 == 1) {
                            document = tL_availableReaction.around_animation;
                            o = a();
                        } else {
                            document = tL_availableReaction.effect_animation;
                            o = jl4.o(i17, i17, "_");
                        }
                        ImageReceiver imageReceiver3 = el9Var3.getImageReceiver();
                        StringBuilder sb = new StringBuilder();
                        int i19 = D;
                        D = i19 + 1;
                        sb.append(i19);
                        sb.append("_");
                        imageReceiver3.y1 = uwb.j(sb, this.n, "_");
                        el9Var3.j(mz5.b(document), o, null, null, 0, null);
                        el9Var3.getImageReceiver().L(0);
                        el9Var3.getImageReceiver().x0 = false;
                    }
                    if (el9Var3.getImageReceiver().x() != null) {
                        el9Var3.getImageReceiver().x().J(0, false, false);
                        el9Var3.getImageReceiver().x().start();
                    }
                    i18 = 2;
                }
                if (i2 == i18) {
                    TLRPC.Document document2 = z ? tL_availableReaction.select_animation : tL_availableReaction.appear_animation;
                    ImageReceiver imageReceiver4 = el9Var.getImageReceiver();
                    StringBuilder sb2 = new StringBuilder();
                    int i20 = D;
                    D = i20 + 1;
                    sb2.append(i20);
                    sb2.append("_");
                    imageReceiver4.y1 = uwb.j(sb2, this.n, "_");
                    el9Var.j(mz5.b(document2), jl4.o(i15, i15, "_"), null, null, 0, null);
                } else if (i2 == 0) {
                    TLRPC.Document document3 = tL_availableReaction.activate_animation;
                    ImageReceiver imageReceiver5 = el9Var.getImageReceiver();
                    StringBuilder sb3 = new StringBuilder();
                    int i21 = D;
                    D = i21 + 1;
                    sb3.append(i21);
                    sb3.append("_");
                    imageReceiver5.y1 = uwb.j(sb3, this.n, "_");
                    el9Var.j(mz5.b(document3), jl4.o(i15, i15, "_"), null, null, 0, null);
                }
            } else {
                if (kl9Var.g == j) {
                    this.l = true;
                    return;
                }
                if (i2 == 0) {
                    i5 = 1;
                    pn pnVar = new pn(1, i, kl9Var.g);
                    pnVar.o(el9Var);
                    el9Var.L = pnVar;
                    if (el9Var.N) {
                        pnVar.b(el9Var);
                    }
                } else {
                    i5 = 1;
                    if (i2 == 2) {
                        pn pnVar2 = new pn(2, i, kl9Var.g);
                        pnVar2.o(el9Var);
                        el9Var.L = pnVar2;
                        if (el9Var.N) {
                            pnVar2.b(el9Var);
                        }
                    }
                }
                if (i2 == 0 || i2 == i5) {
                    pn pnVar3 = new pn(2, i, kl9Var.g);
                    pnVar3.setColorFilter(new PorterDuffColorFilter(hh7Var3 != null ? fqd.u0(hh7Var3.d6() ? hh7Var3.a4() ? fqd.Dc : fqd.lk : hh7Var3.a4() ? fqd.pk : fqd.ok, eVar != null ? eVar.getResourceProvider() : null) : -1, PorterDuff.Mode.SRC_IN));
                    boolean z4 = i2 == 0 ? i5 : 0;
                    el9Var3.M = rn.a(pnVar3, z4, !z4);
                    r6 = 0;
                    dl9Var.setClipChildren(false);
                } else {
                    r6 = 0;
                }
            }
            el9Var.getImageReceiver().L(r6);
            el9Var.getImageReceiver().x0 = r6;
            if (el9Var.getImageReceiver().x() != null) {
                if (i2 == 2) {
                    el9Var.getImageReceiver().x().J(el9Var.getImageReceiver().x().e[r6] - i5, r6, r6);
                } else {
                    el9Var.getImageReceiver().x().J(r6, r6, r6);
                    el9Var.getImageReceiver().x().start();
                }
            }
            i6 = i16 - i4;
            i7 = i6 >> 1;
            i6 = i2 == i5 ? i7 : i6;
            frameLayout.addView(el9Var);
            el9Var.getLayoutParams().width = i4;
            el9Var.getLayoutParams().height = i4;
            ((FrameLayout.LayoutParams) el9Var.getLayoutParams()).topMargin = i7;
            ((FrameLayout.LayoutParams) el9Var.getLayoutParams()).leftMargin = i6;
            if (i2 != i5 && !z) {
                if (tL_availableReaction != null) {
                    el9Var2.getImageReceiver().c0(mz5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", null, "webp", tL_availableReaction, 1);
                }
                frameLayout.addView(el9Var2);
                el9Var2.getLayoutParams().width = i4;
                el9Var2.getLayoutParams().height = i4;
                ((FrameLayout.LayoutParams) el9Var2.getLayoutParams()).topMargin = i7;
                ((FrameLayout.LayoutParams) el9Var2.getLayoutParams()).leftMargin = i6;
            }
            dl9Var.addView(frameLayout);
            frameLayout.getLayoutParams().width = i16;
            frameLayout.getLayoutParams().height = i16;
            int i22 = -i7;
            ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).topMargin = i22;
            int i23 = -i6;
            ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).leftMargin = i23;
            dl9Var.addView(el9Var3);
            el9Var3.getLayoutParams().width = i16;
            el9Var3.getLayoutParams().height = i16;
            el9Var3.getLayoutParams().width = i16;
            el9Var3.getLayoutParams().height = i16;
            ((FrameLayout.LayoutParams) el9Var3.getLayoutParams()).topMargin = i22;
            ((FrameLayout.LayoutParams) el9Var3.getLayoutParams()).leftMargin = i23;
            frameLayout.setPivotX(i6);
            frameLayout.setPivotY(i7);
        }
        view3.getLocationOnScreen(this.j);
        int[] iArr2 = this.j;
        f6 = iArr2[0];
        f7 = iArr2[i14];
        f3 = view3.getScaleX() * view3.getWidth();
        if (view3 instanceof zha) {
            float f21 = ((zha) view3).I;
            if (f21 > 0.0f) {
                f3 = view3.getWidth() * ((f21 * 2.0f) + 1.0f);
                f6 = jl4.y(f3, view3.getWidth(), 2.0f, f6);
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
        hh7 hh7Var32 = hh7Var2;
        dl9 dl9Var2 = new dl9(this, context2, eVar, view52, z, hh7Var32, qx1Var4, i4, i2, z3, f202, f4, f5, kl9Var);
        this.i = dl9Var2;
        el9 el9Var32 = new el9(this, context2);
        this.b = el9Var32;
        el9Var = new el9(this, context2);
        this.c = el9Var;
        el9Var2 = new el9(this, context2);
        this.d = el9Var2;
        if (kl9Var.f == null) {
        }
        if (tL_availableReaction == null) {
        }
        el9Var.getImageReceiver().L(r6);
        el9Var.getImageReceiver().x0 = r6;
        if (el9Var.getImageReceiver().x() != null) {
        }
        i6 = i162 - i4;
        i7 = i6 >> 1;
        if (i2 == i5) {
        }
        frameLayout.addView(el9Var);
        el9Var.getLayoutParams().width = i4;
        el9Var.getLayoutParams().height = i4;
        ((FrameLayout.LayoutParams) el9Var.getLayoutParams()).topMargin = i7;
        ((FrameLayout.LayoutParams) el9Var.getLayoutParams()).leftMargin = i6;
        if (i2 != i5) {
            if (tL_availableReaction != null) {
            }
            frameLayout.addView(el9Var2);
            el9Var2.getLayoutParams().width = i4;
            el9Var2.getLayoutParams().height = i4;
            ((FrameLayout.LayoutParams) el9Var2.getLayoutParams()).topMargin = i7;
            ((FrameLayout.LayoutParams) el9Var2.getLayoutParams()).leftMargin = i6;
        }
        dl9Var2.addView(frameLayout);
        frameLayout.getLayoutParams().width = i162;
        frameLayout.getLayoutParams().height = i162;
        int i222 = -i7;
        ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).topMargin = i222;
        int i232 = -i6;
        ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).leftMargin = i232;
        dl9Var2.addView(el9Var32);
        el9Var32.getLayoutParams().width = i162;
        el9Var32.getLayoutParams().height = i162;
        el9Var32.getLayoutParams().width = i162;
        el9Var32.getLayoutParams().height = i162;
        ((FrameLayout.LayoutParams) el9Var32.getLayoutParams()).topMargin = i222;
        ((FrameLayout.LayoutParams) el9Var32.getLayoutParams()).leftMargin = i232;
        frameLayout.setPivotX(i6);
        frameLayout.setPivotY(i7);
    }

    public static String a() {
        return e() + "_" + e() + "_nolimit_pcache";
    }

    public static void b(boolean z) {
        int i = 0;
        while (i < 2) {
            gl9 gl9Var = i == 0 ? B : C;
            if (gl9Var != null) {
                if (z) {
                    gl9Var.c();
                } else {
                    gl9Var.l = true;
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
    public static void d(e eVar, wk9 wk9Var, ai0 ai0Var, View view, float f, float f2, kl9 kl9Var, int i, int i2) {
        if (ai0Var == null || kl9Var == null || eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        boolean z = true;
        if (wp7.g1().getBoolean("view_animations", true)) {
            if (i2 == 2 || i2 == 0) {
                d(eVar, null, ai0Var, view, 0.0f, 0.0f, kl9Var, i, 1);
            }
            gl9 gl9Var = new gl9(eVar.getParentActivity(), eVar, wk9Var, ai0Var, view, f, f2, kl9Var, i, i2, false);
            if (i2 == 1) {
                C = gl9Var;
            } else {
                B = gl9Var;
            }
            if (eVar instanceof qx1) {
                qx1 qx1Var = (qx1) eVar;
                if (i2 != 0) {
                }
                o8 o8Var = qx1Var.p9;
                if (o8Var != null) {
                }
            }
            z = false;
            gl9Var.w = z;
            dl9 dl9Var = gl9Var.i;
            if (z) {
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                layoutParams.height = -1;
                layoutParams.width = -1;
                layoutParams.type = 1000;
                layoutParams.flags = 65816;
                layoutParams.format = -3;
                WindowManager windowManager = eVar.getParentActivity().getWindowManager();
                gl9Var.k = windowManager;
                an.x3(windowManager, dl9Var, layoutParams);
                gl9Var.k.addView(dl9Var, layoutParams);
            } else {
                ((FrameLayout) eVar.getParentActivity().getWindow().getDecorView()).addView(dl9Var);
            }
            ai0Var.invalidate();
            if (!(ai0Var instanceof vf2) || ((vf2) ai0Var).getCurrentMessagesGroup() == null || ai0Var.getParent() == null) {
                return;
            }
            ((View) ai0Var.getParent()).invalidate();
        }
    }

    public static int e() {
        return (int) ((an.M(40.0f) * 2.0f) / an.p);
    }

    public static void f() {
        gl9 gl9Var = B;
        if (gl9Var != null) {
            gl9Var.s = true;
            gl9Var.y = System.currentTimeMillis();
            if (B.a != 0 || System.currentTimeMillis() - E <= 200) {
                return;
            }
            E = System.currentTimeMillis();
            B.v.performHapticFeedback(3);
            return;
        }
        g();
        gl9 gl9Var2 = C;
        if (gl9Var2 != null) {
            View view = gl9Var2.v;
            if (view instanceof vf2) {
                ((vf2) view).R.b(gl9Var2.p);
            } else if (view instanceof yn1) {
                ((yn1) view).d0.b(gl9Var2.p);
            }
        }
    }

    public static void g() {
        gl9 gl9Var = C;
        if (gl9Var == null || gl9Var.s) {
            return;
        }
        gl9Var.s = true;
        gl9Var.y = System.currentTimeMillis();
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
            dl9 dl9Var = this.i;
            if (z) {
                this.k.removeView(dl9Var);
            } else {
                an.F2(dl9Var);
            }
        } catch (Exception unused) {
        }
    }
}
