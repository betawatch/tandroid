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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class fm9 {
    public static fm9 B;
    public static fm9 C;
    public static int D;
    public static long E;
    public boolean A;
    public final int a;
    public final dm9 b;
    public final dm9 c;
    public final dm9 d;
    public final FrameLayout e;
    public final fm9 f;
    public float g;
    public float h;
    public final cm9 i;
    public WindowManager k;
    public boolean l;
    public float m;
    public final int n;
    public final long o;
    public final jm9 p;
    public float q;
    public float r;
    public boolean s;
    public final tl9 t;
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
    public fm9(Context context, e eVar, vl9 vl9Var, View view, View view2, float f, float f2, jm9 jm9Var, int i, int i2, boolean z) {
        vh7 vh7Var;
        Context context2;
        e eVar2;
        View view3;
        hm9 hm9Var;
        long j;
        vh7 vh7Var2;
        vl9 vl9Var2;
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
        dm9 dm9Var;
        dm9 dm9Var2;
        TLRPC.TL_availableReaction tL_availableReaction;
        ?? r6;
        int i5;
        TLRPC.Document document;
        String o;
        int i6;
        int i7;
        rx1 rx1Var;
        int i8;
        TLRPC.TL_messageReactions tL_messageReactions;
        this.t = null;
        this.z = z;
        boolean z2 = view instanceof wf2;
        if (z2) {
            vh7Var = ((wf2) view).getMessageObject();
            this.n = vh7Var.i1();
            this.o = vh7Var.g1();
        } else if (view instanceof zn1) {
            vh7Var = ((zn1) view).getMessageObject();
            this.n = vh7Var.i1();
            this.o = 0L;
        } else {
            this.n = 0;
            this.o = 0L;
            vh7Var = null;
        }
        this.p = jm9Var;
        this.a = i2;
        this.v = view;
        hm9 k = z2 ? ((wf2) view).R.k(jm9Var) : view instanceof zn1 ? ((zn1) view).d0.k(jm9Var) : null;
        if (z && i2 == 2) {
            view3 = view2;
            hm9Var = k;
            j = 0;
            vh7Var2 = vh7Var;
            vl9Var2 = vl9Var;
            eVar2 = eVar;
            fm9 fm9Var = new fm9(context, eVar2, vl9Var2, view, view3, f, f2, jm9Var, i, 1, true);
            context2 = context;
            this.f = fm9Var;
            C = fm9Var;
        } else {
            context2 = context;
            eVar2 = eVar;
            view3 = view2;
            hm9Var = k;
            j = 0;
            vh7Var2 = vh7Var;
            vl9Var2 = vl9Var;
        }
        rx1 rx1Var2 = eVar2 instanceof rx1 ? (rx1) eVar2 : null;
        if (vl9Var2 != null) {
            cw cwVar = vl9Var2.b;
            int i9 = 0;
            while (true) {
                if (i9 >= cwVar.getChildCount()) {
                    break;
                }
                if ((cwVar.getChildAt(i9) instanceof tl9) && ((tl9) cwVar.getChildAt(i9)).e.equals(this.p)) {
                    this.t = (tl9) cwVar.getChildAt(i9);
                    break;
                }
                i9++;
            }
        }
        int i10 = 1;
        if (i2 == 1) {
            Random random = new Random();
            ArrayList<TLRPC.MessagePeerReaction> arrayList = (vh7Var2 == null || (tL_messageReactions = vh7Var2.k.reactions) == null) ? null : tL_messageReactions.recent_reactions;
            if (arrayList != null && rx1Var2 != null && rx1Var2.a() < j) {
                int i11 = 0;
                while (i11 < arrayList.size()) {
                    if (this.p.equals(arrayList.get(i11).reaction) && arrayList.get(i11).unread) {
                        je0 je0Var = new je0((krd) null);
                        i8 = i10;
                        ImageReceiver imageReceiver = new ImageReceiver(null);
                        long F1 = vh7.F1(arrayList.get(i11).peer_id);
                        if (F1 < j) {
                            TLRPC.Chat O0 = kq7.w1(i).O0(Long.valueOf(-F1));
                            if (O0 != null) {
                                je0Var.p(O0);
                                imageReceiver.T(O0, je0Var, null);
                                em9 em9Var = new em9();
                                em9Var.a = imageReceiver;
                                float f8 = 100.0f;
                                em9Var.e = w50.B(Math.abs(random.nextInt() % 100), 100.0f, 0.1f, 0.3f);
                                em9Var.h = w50.B(Math.abs(random.nextInt() % 100), 100.0f, 0.4f, 0.8f);
                                em9Var.i = (Math.abs(random.nextInt() % 100) * 60) / 100.0f;
                                float f9 = 0.4f;
                                em9Var.b = (int) w50.B(Math.abs(random.nextInt() % 100), 100.0f, 200.0f, 400.0f);
                                float f10 = 0.2f;
                                if (this.x.isEmpty()) {
                                    float f11 = 0.0f;
                                    float f12 = 0.0f;
                                    float f13 = 0.0f;
                                    int i12 = 0;
                                    while (i12 < 10) {
                                        rx1 rx1Var3 = rx1Var2;
                                        float c = qz6.c(Math.abs(random.nextInt() % 100), 0.6f, f8, f10);
                                        float c2 = qz6.c(Math.abs(random.nextInt() % 100), f9, f8, f10);
                                        float f14 = 2.1474836E9f;
                                        for (int i13 = 0; i13 < this.x.size(); i13++) {
                                            float f15 = ((em9) this.x.get(i13)).f - c;
                                            float f16 = ((em9) this.x.get(i13)).g - c2;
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
                                        rx1Var2 = rx1Var3;
                                        f8 = 100.0f;
                                        f10 = 0.2f;
                                        f9 = 0.4f;
                                    }
                                    rx1Var = rx1Var2;
                                    em9Var.f = f11;
                                    em9Var.g = f12;
                                } else {
                                    em9Var.f = qz6.c(Math.abs(random.nextInt() % 100), 0.6f, 100.0f, 0.2f);
                                    em9Var.g = (Math.abs(random.nextInt() % 100) * 0.4f) / 100.0f;
                                    rx1Var = rx1Var2;
                                }
                                this.x.add(em9Var);
                            }
                            rx1Var = rx1Var2;
                        } else {
                            TLRPC.User b2 = kq7.w1(i).b2(Long.valueOf(F1));
                            if (b2 != null) {
                                je0Var.q(b2);
                                imageReceiver.T(b2, je0Var, null);
                                em9 em9Var2 = new em9();
                                em9Var2.a = imageReceiver;
                                float f82 = 100.0f;
                                em9Var2.e = w50.B(Math.abs(random.nextInt() % 100), 100.0f, 0.1f, 0.3f);
                                em9Var2.h = w50.B(Math.abs(random.nextInt() % 100), 100.0f, 0.4f, 0.8f);
                                em9Var2.i = (Math.abs(random.nextInt() % 100) * 60) / 100.0f;
                                float f92 = 0.4f;
                                em9Var2.b = (int) w50.B(Math.abs(random.nextInt() % 100), 100.0f, 200.0f, 400.0f);
                                float f102 = 0.2f;
                                if (this.x.isEmpty()) {
                                }
                                this.x.add(em9Var2);
                            }
                            rx1Var = rx1Var2;
                        }
                    } else {
                        rx1Var = rx1Var2;
                        i8 = i10;
                    }
                    i11++;
                    i10 = i8;
                    rx1Var2 = rx1Var;
                }
            }
        }
        rx1 rx1Var4 = rx1Var2;
        int i14 = i10;
        tl9 tl9Var = this.t;
        boolean z3 = (tl9Var == null && (f == 0.0f || f2 == 0.0f)) ? 0 : i14;
        if (view3 == null) {
            if (tl9Var != null) {
                tl9Var.getLocationOnScreen(this.j);
                float x = this.j[0] + this.t.b.getX();
                float y = this.j[i14] + this.t.b.getY();
                f3 = this.t.getScaleX() * this.t.b.getWidth();
                view4 = view;
                f4 = x;
                f5 = y;
            } else {
                if (hm9Var != null) {
                    view4 = view;
                    view4.getLocationInWindow(this.j);
                    float f18 = this.j[0];
                    ImageReceiver imageReceiver2 = hm9Var.B;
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
                        f7 = iArr[i14] + f2 + (view4 instanceof wf2 ? ((wf2) view4).c0 : 0);
                    } else {
                        f3 = 0.0f;
                        f4 = f;
                        f5 = f2;
                    }
                }
                f3 = 0.0f;
            }
            if (i2 != 2) {
                int M = an.M((z && pxa.j()) ? 60.0f : 34.0f);
                round = (int) ((M * 2.0f) / an.p);
                i3 = M;
            } else if (i2 != i14) {
                int M2 = an.M(350.0f);
                Point point = an.q;
                int round2 = Math.round(Math.min(M2, Math.min(point.x, point.y)) * 0.8f);
                round = (int) (Math.round(Math.min(an.M(350.0f), Math.min(point.x, point.y)) * 0.7f) / an.p);
                i3 = round2;
            } else if (z) {
                int M3 = an.M(pxa.j() ? 240.0f : 140.0f);
                round = pxa.j() ? (int) ((an.M(80.0f) * 2.0f) / an.p) : e();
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
            vh7 vh7Var3 = vh7Var2;
            cm9 cm9Var = new cm9(this, context2, eVar, view5, z, vh7Var3, rx1Var4, i4, i2, z3, f20, f4, f5, jm9Var);
            this.i = cm9Var;
            dm9 dm9Var3 = new dm9(this, context2);
            this.b = dm9Var3;
            dm9Var = new dm9(this, context2);
            this.c = dm9Var;
            dm9Var2 = new dm9(this, context2);
            this.d = dm9Var2;
            tL_availableReaction = jm9Var.f == null ? (TLRPC.TL_availableReaction) q57.e0(i).r.get(this.p.f) : null;
            if (tL_availableReaction == null) {
                r6 = 0;
                r6 = 0;
                r6 = 0;
                i5 = 1;
                int i18 = 2;
                if (i2 != 2) {
                    if ((i2 == 1 && il6.e(4112)) || i2 == 0) {
                        if (i2 == 1) {
                            document = tL_availableReaction.around_animation;
                            o = a();
                        } else {
                            document = tL_availableReaction.effect_animation;
                            o = kl4.o(i17, i17, "_");
                        }
                        ImageReceiver imageReceiver3 = dm9Var3.getImageReceiver();
                        StringBuilder sb = new StringBuilder();
                        int i19 = D;
                        D = i19 + 1;
                        sb.append(i19);
                        sb.append("_");
                        imageReceiver3.y1 = ayb.j(sb, this.n, "_");
                        dm9Var3.j(oz5.b(document), o, null, null, 0, null);
                        dm9Var3.getImageReceiver().L(0);
                        dm9Var3.getImageReceiver().x0 = false;
                    }
                    if (dm9Var3.getImageReceiver().x() != null) {
                        dm9Var3.getImageReceiver().x().J(0, false, false);
                        dm9Var3.getImageReceiver().x().start();
                    }
                    i18 = 2;
                }
                if (i2 == i18) {
                    TLRPC.Document document2 = z ? tL_availableReaction.select_animation : tL_availableReaction.appear_animation;
                    ImageReceiver imageReceiver4 = dm9Var.getImageReceiver();
                    StringBuilder sb2 = new StringBuilder();
                    int i20 = D;
                    D = i20 + 1;
                    sb2.append(i20);
                    sb2.append("_");
                    imageReceiver4.y1 = ayb.j(sb2, this.n, "_");
                    dm9Var.j(oz5.b(document2), kl4.o(i15, i15, "_"), null, null, 0, null);
                } else if (i2 == 0) {
                    TLRPC.Document document3 = tL_availableReaction.activate_animation;
                    ImageReceiver imageReceiver5 = dm9Var.getImageReceiver();
                    StringBuilder sb3 = new StringBuilder();
                    int i21 = D;
                    D = i21 + 1;
                    sb3.append(i21);
                    sb3.append("_");
                    imageReceiver5.y1 = ayb.j(sb3, this.n, "_");
                    dm9Var.j(oz5.b(document3), kl4.o(i15, i15, "_"), null, null, 0, null);
                }
            } else {
                if (jm9Var.g == j) {
                    this.l = true;
                    return;
                }
                if (i2 == 0) {
                    i5 = 1;
                    pn pnVar = new pn(1, i, jm9Var.g);
                    pnVar.o(dm9Var);
                    dm9Var.L = pnVar;
                    if (dm9Var.N) {
                        pnVar.b(dm9Var);
                    }
                } else {
                    i5 = 1;
                    if (i2 == 2) {
                        pn pnVar2 = new pn(2, i, jm9Var.g);
                        pnVar2.o(dm9Var);
                        dm9Var.L = pnVar2;
                        if (dm9Var.N) {
                            pnVar2.b(dm9Var);
                        }
                    }
                }
                if (i2 == 0 || i2 == i5) {
                    pn pnVar3 = new pn(2, i, jm9Var.g);
                    pnVar3.setColorFilter(new PorterDuffColorFilter(vh7Var3 != null ? ord.u0(vh7Var3.d6() ? vh7Var3.a4() ? ord.Dc : ord.lk : vh7Var3.a4() ? ord.pk : ord.ok, eVar != null ? eVar.getResourceProvider() : null) : -1, PorterDuff.Mode.SRC_IN));
                    boolean z4 = i2 == 0 ? i5 : 0;
                    dm9Var3.M = rn.a(pnVar3, z4, !z4);
                    r6 = 0;
                    cm9Var.setClipChildren(false);
                } else {
                    r6 = 0;
                }
            }
            dm9Var.getImageReceiver().L(r6);
            dm9Var.getImageReceiver().x0 = r6;
            if (dm9Var.getImageReceiver().x() != null) {
                if (i2 == 2) {
                    dm9Var.getImageReceiver().x().J(dm9Var.getImageReceiver().x().e[r6] - i5, r6, r6);
                } else {
                    dm9Var.getImageReceiver().x().J(r6, r6, r6);
                    dm9Var.getImageReceiver().x().start();
                }
            }
            i6 = i16 - i4;
            i7 = i6 >> 1;
            i6 = i2 == i5 ? i7 : i6;
            frameLayout.addView(dm9Var);
            dm9Var.getLayoutParams().width = i4;
            dm9Var.getLayoutParams().height = i4;
            ((FrameLayout.LayoutParams) dm9Var.getLayoutParams()).topMargin = i7;
            ((FrameLayout.LayoutParams) dm9Var.getLayoutParams()).leftMargin = i6;
            if (i2 != i5 && !z) {
                if (tL_availableReaction != null) {
                    dm9Var2.getImageReceiver().c0(oz5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", null, "webp", tL_availableReaction, 1);
                }
                frameLayout.addView(dm9Var2);
                dm9Var2.getLayoutParams().width = i4;
                dm9Var2.getLayoutParams().height = i4;
                ((FrameLayout.LayoutParams) dm9Var2.getLayoutParams()).topMargin = i7;
                ((FrameLayout.LayoutParams) dm9Var2.getLayoutParams()).leftMargin = i6;
            }
            cm9Var.addView(frameLayout);
            frameLayout.getLayoutParams().width = i16;
            frameLayout.getLayoutParams().height = i16;
            int i22 = -i7;
            ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).topMargin = i22;
            int i23 = -i6;
            ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).leftMargin = i23;
            cm9Var.addView(dm9Var3);
            dm9Var3.getLayoutParams().width = i16;
            dm9Var3.getLayoutParams().height = i16;
            dm9Var3.getLayoutParams().width = i16;
            dm9Var3.getLayoutParams().height = i16;
            ((FrameLayout.LayoutParams) dm9Var3.getLayoutParams()).topMargin = i22;
            ((FrameLayout.LayoutParams) dm9Var3.getLayoutParams()).leftMargin = i23;
            frameLayout.setPivotX(i6);
            frameLayout.setPivotY(i7);
        }
        view3.getLocationOnScreen(this.j);
        int[] iArr2 = this.j;
        f6 = iArr2[0];
        f7 = iArr2[i14];
        f3 = view3.getScaleX() * view3.getWidth();
        if (view3 instanceof zia) {
            float f21 = ((zia) view3).I;
            if (f21 > 0.0f) {
                f3 = view3.getWidth() * ((f21 * 2.0f) + 1.0f);
                f6 = kl4.y(f3, view3.getWidth(), 2.0f, f6);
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
        vh7 vh7Var32 = vh7Var2;
        cm9 cm9Var2 = new cm9(this, context2, eVar, view52, z, vh7Var32, rx1Var4, i4, i2, z3, f202, f4, f5, jm9Var);
        this.i = cm9Var2;
        dm9 dm9Var32 = new dm9(this, context2);
        this.b = dm9Var32;
        dm9Var = new dm9(this, context2);
        this.c = dm9Var;
        dm9Var2 = new dm9(this, context2);
        this.d = dm9Var2;
        if (jm9Var.f == null) {
        }
        if (tL_availableReaction == null) {
        }
        dm9Var.getImageReceiver().L(r6);
        dm9Var.getImageReceiver().x0 = r6;
        if (dm9Var.getImageReceiver().x() != null) {
        }
        i6 = i162 - i4;
        i7 = i6 >> 1;
        if (i2 == i5) {
        }
        frameLayout.addView(dm9Var);
        dm9Var.getLayoutParams().width = i4;
        dm9Var.getLayoutParams().height = i4;
        ((FrameLayout.LayoutParams) dm9Var.getLayoutParams()).topMargin = i7;
        ((FrameLayout.LayoutParams) dm9Var.getLayoutParams()).leftMargin = i6;
        if (i2 != i5) {
            if (tL_availableReaction != null) {
            }
            frameLayout.addView(dm9Var2);
            dm9Var2.getLayoutParams().width = i4;
            dm9Var2.getLayoutParams().height = i4;
            ((FrameLayout.LayoutParams) dm9Var2.getLayoutParams()).topMargin = i7;
            ((FrameLayout.LayoutParams) dm9Var2.getLayoutParams()).leftMargin = i6;
        }
        cm9Var2.addView(frameLayout);
        frameLayout.getLayoutParams().width = i162;
        frameLayout.getLayoutParams().height = i162;
        int i222 = -i7;
        ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).topMargin = i222;
        int i232 = -i6;
        ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).leftMargin = i232;
        cm9Var2.addView(dm9Var32);
        dm9Var32.getLayoutParams().width = i162;
        dm9Var32.getLayoutParams().height = i162;
        dm9Var32.getLayoutParams().width = i162;
        dm9Var32.getLayoutParams().height = i162;
        ((FrameLayout.LayoutParams) dm9Var32.getLayoutParams()).topMargin = i222;
        ((FrameLayout.LayoutParams) dm9Var32.getLayoutParams()).leftMargin = i232;
        frameLayout.setPivotX(i6);
        frameLayout.setPivotY(i7);
    }

    public static String a() {
        return e() + "_" + e() + "_nolimit_pcache";
    }

    public static void b(boolean z) {
        int i = 0;
        while (i < 2) {
            fm9 fm9Var = i == 0 ? B : C;
            if (fm9Var != null) {
                if (z) {
                    fm9Var.c();
                } else {
                    fm9Var.l = true;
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
    public static void d(e eVar, vl9 vl9Var, ai0 ai0Var, View view, float f, float f2, jm9 jm9Var, int i, int i2) {
        if (ai0Var == null || jm9Var == null || eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        boolean z = true;
        if (kq7.g1().getBoolean("view_animations", true)) {
            if (i2 == 2 || i2 == 0) {
                d(eVar, null, ai0Var, view, 0.0f, 0.0f, jm9Var, i, 1);
            }
            fm9 fm9Var = new fm9(eVar.getParentActivity(), eVar, vl9Var, ai0Var, view, f, f2, jm9Var, i, i2, false);
            if (i2 == 1) {
                C = fm9Var;
            } else {
                B = fm9Var;
            }
            if (eVar instanceof rx1) {
                rx1 rx1Var = (rx1) eVar;
                if (i2 != 0) {
                }
                o8 o8Var = rx1Var.p9;
                if (o8Var != null) {
                }
            }
            z = false;
            fm9Var.w = z;
            cm9 cm9Var = fm9Var.i;
            if (z) {
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                layoutParams.height = -1;
                layoutParams.width = -1;
                layoutParams.type = 1000;
                layoutParams.flags = 65816;
                layoutParams.format = -3;
                WindowManager windowManager = eVar.getParentActivity().getWindowManager();
                fm9Var.k = windowManager;
                an.x3(windowManager, cm9Var, layoutParams);
                fm9Var.k.addView(cm9Var, layoutParams);
            } else {
                ((FrameLayout) eVar.getParentActivity().getWindow().getDecorView()).addView(cm9Var);
            }
            ai0Var.invalidate();
            if (!(ai0Var instanceof wf2) || ((wf2) ai0Var).getCurrentMessagesGroup() == null || ai0Var.getParent() == null) {
                return;
            }
            ((View) ai0Var.getParent()).invalidate();
        }
    }

    public static int e() {
        return (int) ((an.M(40.0f) * 2.0f) / an.p);
    }

    public static void f() {
        fm9 fm9Var = B;
        if (fm9Var != null) {
            fm9Var.s = true;
            fm9Var.y = System.currentTimeMillis();
            if (B.a != 0 || System.currentTimeMillis() - E <= 200) {
                return;
            }
            E = System.currentTimeMillis();
            B.v.performHapticFeedback(3);
            return;
        }
        g();
        fm9 fm9Var2 = C;
        if (fm9Var2 != null) {
            View view = fm9Var2.v;
            if (view instanceof wf2) {
                ((wf2) view).R.b(fm9Var2.p);
            } else if (view instanceof zn1) {
                ((zn1) view).d0.b(fm9Var2.p);
            }
        }
    }

    public static void g() {
        fm9 fm9Var = C;
        if (fm9Var == null || fm9Var.s) {
            return;
        }
        fm9Var.s = true;
        fm9Var.y = System.currentTimeMillis();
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
            cm9 cm9Var = this.i;
            if (z) {
                this.k.removeView(cm9Var);
            } else {
                an.F2(cm9Var);
            }
        } catch (Exception unused) {
        }
    }
}
