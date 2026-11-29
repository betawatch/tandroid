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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class h79 {
    public static h79 B;
    public static h79 C;
    public static int D;
    public static long E;
    public boolean A;
    public final int a;
    public final f79 b;
    public final f79 c;
    public final f79 d;
    public final FrameLayout e;
    public final h79 f;
    public float g;
    public float h;
    public final e79 i;
    public WindowManager k;
    public boolean l;
    public float m;
    public final int n;
    public final long o;
    public final l79 p;
    public float q;
    public float r;
    public boolean s;
    public final v69 t;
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
    public h79(Context context, e eVar, x69 x69Var, View view, View view2, float f, float f2, l79 l79Var, int i, int i2, boolean z) {
        s67 s67Var;
        Context context2;
        e eVar2;
        View view3;
        j79 j79Var;
        long j;
        s67 s67Var2;
        x69 x69Var2;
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
        f79 f79Var;
        f79 f79Var2;
        TLRPC.TL_availableReaction tL_availableReaction;
        ?? r6;
        int i5;
        TLRPC.Document document;
        String m;
        int i6;
        int i7;
        zv1 zv1Var;
        int i8;
        TLRPC.TL_messageReactions tL_messageReactions;
        this.t = null;
        this.z = z;
        boolean z2 = view instanceof bd2;
        if (z2) {
            s67Var = ((bd2) view).getMessageObject();
            this.n = s67Var.e1();
            this.o = s67Var.c1();
        } else if (view instanceof dm1) {
            s67Var = ((dm1) view).getMessageObject();
            this.n = s67Var.e1();
            this.o = 0L;
        } else {
            this.n = 0;
            this.o = 0L;
            s67Var = null;
        }
        this.p = l79Var;
        this.a = i2;
        this.v = view;
        j79 k = z2 ? ((bd2) view).O.k(l79Var) : view instanceof dm1 ? ((dm1) view).F0.k(l79Var) : null;
        if (z && i2 == 2) {
            view3 = view2;
            j79Var = k;
            j = 0;
            s67Var2 = s67Var;
            x69Var2 = x69Var;
            eVar2 = eVar;
            h79 h79Var = new h79(context, eVar2, x69Var2, view, view3, f, f2, l79Var, i, 1, true);
            context2 = context;
            this.f = h79Var;
            C = h79Var;
        } else {
            context2 = context;
            eVar2 = eVar;
            view3 = view2;
            j79Var = k;
            j = 0;
            s67Var2 = s67Var;
            x69Var2 = x69Var;
        }
        zv1 zv1Var2 = eVar2 instanceof zv1 ? (zv1) eVar2 : null;
        if (x69Var2 != null) {
            fv fvVar = x69Var2.b;
            int i9 = 0;
            while (true) {
                if (i9 >= fvVar.getChildCount()) {
                    break;
                }
                if ((fvVar.getChildAt(i9) instanceof v69) && ((v69) fvVar.getChildAt(i9)).e.equals(this.p)) {
                    this.t = (v69) fvVar.getChildAt(i9);
                    break;
                }
                i9++;
            }
        }
        int i10 = 1;
        if (i2 == 1) {
            Random random = new Random();
            ArrayList<TLRPC.MessagePeerReaction> arrayList = (s67Var2 == null || (tL_messageReactions = s67Var2.k.reactions) == null) ? null : tL_messageReactions.recent_reactions;
            if (arrayList != null && zv1Var2 != null && zv1Var2.a() < j) {
                int i11 = 0;
                while (i11 < arrayList.size()) {
                    if (this.p.equals(arrayList.get(i11).reaction) && arrayList.get(i11).unread) {
                        rc0 rc0Var = new rc0((wqb) null);
                        i8 = i10;
                        ImageReceiver imageReceiver = new ImageReceiver(null);
                        long B1 = s67.B1(arrayList.get(i11).peer_id);
                        if (B1 < j) {
                            TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(-B1));
                            if (N0 != null) {
                                rc0Var.p(N0);
                                imageReceiver.U(N0, rc0Var, null);
                                g79 g79Var = new g79();
                                g79Var.a = imageReceiver;
                                float f8 = 100.0f;
                                g79Var.e = b10.B(Math.abs(random.nextInt() % 100), 100.0f, 0.1f, 0.3f);
                                g79Var.h = b10.B(Math.abs(random.nextInt() % 100), 100.0f, 0.4f, 0.8f);
                                g79Var.i = (Math.abs(random.nextInt() % 100) * 60) / 100.0f;
                                float f9 = 0.4f;
                                g79Var.b = (int) b10.B(Math.abs(random.nextInt() % 100), 100.0f, 200.0f, 400.0f);
                                float f10 = 0.2f;
                                if (this.x.isEmpty()) {
                                    float f11 = 0.0f;
                                    float f12 = 0.0f;
                                    float f13 = 0.0f;
                                    int i12 = 0;
                                    while (i12 < 10) {
                                        zv1 zv1Var3 = zv1Var2;
                                        float d = ow6.d(Math.abs(random.nextInt() % 100), 0.6f, f8, f10);
                                        float d2 = ow6.d(Math.abs(random.nextInt() % 100), f9, f8, f10);
                                        float f14 = 2.1474836E9f;
                                        for (int i13 = 0; i13 < this.x.size(); i13++) {
                                            float f15 = ((g79) this.x.get(i13)).f - d;
                                            float f16 = ((g79) this.x.get(i13)).g - d2;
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
                                        zv1Var2 = zv1Var3;
                                        f8 = 100.0f;
                                        f10 = 0.2f;
                                        f9 = 0.4f;
                                    }
                                    zv1Var = zv1Var2;
                                    g79Var.f = f11;
                                    g79Var.g = f12;
                                } else {
                                    g79Var.f = ow6.d(Math.abs(random.nextInt() % 100), 0.6f, 100.0f, 0.2f);
                                    g79Var.g = (Math.abs(random.nextInt() % 100) * 0.4f) / 100.0f;
                                    zv1Var = zv1Var2;
                                }
                                this.x.add(g79Var);
                            }
                            zv1Var = zv1Var2;
                        } else {
                            TLRPC.User Y1 = ye7.t1(i).Y1(Long.valueOf(B1));
                            if (Y1 != null) {
                                rc0Var.q(Y1);
                                imageReceiver.U(Y1, rc0Var, null);
                                g79 g79Var2 = new g79();
                                g79Var2.a = imageReceiver;
                                float f82 = 100.0f;
                                g79Var2.e = b10.B(Math.abs(random.nextInt() % 100), 100.0f, 0.1f, 0.3f);
                                g79Var2.h = b10.B(Math.abs(random.nextInt() % 100), 100.0f, 0.4f, 0.8f);
                                g79Var2.i = (Math.abs(random.nextInt() % 100) * 60) / 100.0f;
                                float f92 = 0.4f;
                                g79Var2.b = (int) b10.B(Math.abs(random.nextInt() % 100), 100.0f, 200.0f, 400.0f);
                                float f102 = 0.2f;
                                if (this.x.isEmpty()) {
                                }
                                this.x.add(g79Var2);
                            }
                            zv1Var = zv1Var2;
                        }
                    } else {
                        zv1Var = zv1Var2;
                        i8 = i10;
                    }
                    i11++;
                    i10 = i8;
                    zv1Var2 = zv1Var;
                }
            }
        }
        zv1 zv1Var4 = zv1Var2;
        int i14 = i10;
        v69 v69Var = this.t;
        boolean z3 = (v69Var == null && (f == 0.0f || f2 == 0.0f)) ? 0 : i14;
        if (view3 == null) {
            if (v69Var != null) {
                v69Var.getLocationOnScreen(this.j);
                float x = this.j[0] + this.t.b.getX();
                float y = this.j[i14] + this.t.b.getY();
                f3 = this.t.getScaleX() * this.t.b.getWidth();
                view4 = view;
                f4 = x;
                f5 = y;
            } else {
                if (j79Var != null) {
                    view4 = view;
                    view4.getLocationInWindow(this.j);
                    float f18 = this.j[0];
                    ImageReceiver imageReceiver2 = j79Var.B;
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
                        f7 = iArr[i14] + f2 + (view4 instanceof bd2 ? ((bd2) view4).W : 0);
                    } else {
                        f3 = 0.0f;
                        f4 = f;
                        f5 = f2;
                    }
                }
                f3 = 0.0f;
            }
            if (i2 != 2) {
                int L = hm.L((z && rha.j()) ? 60.0f : 34.0f);
                round = (int) ((L * 2.0f) / hm.p);
                i3 = L;
            } else if (i2 != i14) {
                int L2 = hm.L(350.0f);
                Point point = hm.q;
                int round2 = Math.round(Math.min(L2, Math.min(point.x, point.y)) * 0.8f);
                round = (int) (Math.round(Math.min(hm.L(350.0f), Math.min(point.x, point.y)) * 0.7f) / hm.p);
                i3 = round2;
            } else if (z) {
                int L3 = hm.L(rha.j() ? 240.0f : 140.0f);
                round = rha.j() ? (int) ((hm.L(80.0f) * 2.0f) / hm.p) : e();
                i3 = L3;
            } else {
                i3 = hm.L(80.0f);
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
            s67 s67Var3 = s67Var2;
            e79 e79Var = new e79(this, context2, eVar, view5, z, s67Var3, zv1Var4, i4, i2, z3, f20, f4, f5, l79Var);
            this.i = e79Var;
            f79 f79Var3 = new f79(this, context2);
            this.b = f79Var3;
            f79Var = new f79(this, context2);
            this.c = f79Var;
            f79Var2 = new f79(this, context2);
            this.d = f79Var2;
            tL_availableReaction = l79Var.f == null ? (TLRPC.TL_availableReaction) iu6.d0(i).r.get(this.p.f) : null;
            if (tL_availableReaction == null) {
                r6 = 0;
                r6 = 0;
                r6 = 0;
                i5 = 1;
                int i18 = 2;
                if (i2 != 2) {
                    if ((i2 == 1 && ga6.e(4112)) || i2 == 0) {
                        if (i2 == 1) {
                            document = tL_availableReaction.around_animation;
                            m = a();
                        } else {
                            document = tL_availableReaction.effect_animation;
                            m = te4.m(i17, i17, "_");
                        }
                        ImageReceiver imageReceiver3 = f79Var3.getImageReceiver();
                        StringBuilder sb = new StringBuilder();
                        int i19 = D;
                        D = i19 + 1;
                        sb.append(i19);
                        sb.append("_");
                        imageReceiver3.w1 = mk9.l(sb, this.n, "_");
                        f79Var3.j(ep5.b(document), m, null, null, 0, null);
                        f79Var3.getImageReceiver().M(0);
                        f79Var3.getImageReceiver().u0 = false;
                    }
                    if (f79Var3.getImageReceiver().y() != null) {
                        f79Var3.getImageReceiver().y().I(0, false, false);
                        f79Var3.getImageReceiver().y().start();
                    }
                    i18 = 2;
                }
                if (i2 == i18) {
                    TLRPC.Document document2 = z ? tL_availableReaction.select_animation : tL_availableReaction.appear_animation;
                    ImageReceiver imageReceiver4 = f79Var.getImageReceiver();
                    StringBuilder sb2 = new StringBuilder();
                    int i20 = D;
                    D = i20 + 1;
                    sb2.append(i20);
                    sb2.append("_");
                    imageReceiver4.w1 = mk9.l(sb2, this.n, "_");
                    f79Var.j(ep5.b(document2), te4.m(i15, i15, "_"), null, null, 0, null);
                } else if (i2 == 0) {
                    TLRPC.Document document3 = tL_availableReaction.activate_animation;
                    ImageReceiver imageReceiver5 = f79Var.getImageReceiver();
                    StringBuilder sb3 = new StringBuilder();
                    int i21 = D;
                    D = i21 + 1;
                    sb3.append(i21);
                    sb3.append("_");
                    imageReceiver5.w1 = mk9.l(sb3, this.n, "_");
                    f79Var.j(ep5.b(document3), te4.m(i15, i15, "_"), null, null, 0, null);
                }
            } else {
                if (l79Var.g == j) {
                    this.l = true;
                    return;
                }
                if (i2 == 0) {
                    i5 = 1;
                    wm wmVar = new wm(1, i, l79Var.g);
                    wmVar.o(f79Var);
                    f79Var.I = wmVar;
                    if (f79Var.K) {
                        wmVar.b(f79Var);
                    }
                } else {
                    i5 = 1;
                    if (i2 == 2) {
                        wm wmVar2 = new wm(2, i, l79Var.g);
                        wmVar2.o(f79Var);
                        f79Var.I = wmVar2;
                        if (f79Var.K) {
                            wmVar2.b(f79Var);
                        }
                    }
                }
                if (i2 == 0 || i2 == i5) {
                    wm wmVar3 = new wm(2, i, l79Var.g);
                    wmVar3.setColorFilter(new PorterDuffColorFilter(s67Var3 != null ? brb.v0(s67Var3.O5() ? s67Var3.O3() ? brb.Jc : brb.tk : s67Var3.O3() ? brb.xk : brb.wk, eVar != null ? eVar.getResourceProvider() : null) : -1, PorterDuff.Mode.SRC_IN));
                    boolean z4 = i2 == 0 ? i5 : 0;
                    f79Var3.J = ym.a(wmVar3, z4, !z4);
                    r6 = 0;
                    e79Var.setClipChildren(false);
                } else {
                    r6 = 0;
                }
            }
            f79Var.getImageReceiver().M(r6);
            f79Var.getImageReceiver().u0 = r6;
            if (f79Var.getImageReceiver().y() != null) {
                if (i2 == 2) {
                    f79Var.getImageReceiver().y().I(f79Var.getImageReceiver().y().e[r6] - i5, r6, r6);
                } else {
                    f79Var.getImageReceiver().y().I(r6, r6, r6);
                    f79Var.getImageReceiver().y().start();
                }
            }
            i6 = i16 - i4;
            i7 = i6 >> 1;
            i6 = i2 == i5 ? i7 : i6;
            frameLayout.addView(f79Var);
            f79Var.getLayoutParams().width = i4;
            f79Var.getLayoutParams().height = i4;
            ((FrameLayout.LayoutParams) f79Var.getLayoutParams()).topMargin = i7;
            ((FrameLayout.LayoutParams) f79Var.getLayoutParams()).leftMargin = i6;
            if (i2 != i5 && !z) {
                if (tL_availableReaction != null) {
                    f79Var2.getImageReceiver().d0(ep5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", null, "webp", tL_availableReaction, 1);
                }
                frameLayout.addView(f79Var2);
                f79Var2.getLayoutParams().width = i4;
                f79Var2.getLayoutParams().height = i4;
                ((FrameLayout.LayoutParams) f79Var2.getLayoutParams()).topMargin = i7;
                ((FrameLayout.LayoutParams) f79Var2.getLayoutParams()).leftMargin = i6;
            }
            e79Var.addView(frameLayout);
            frameLayout.getLayoutParams().width = i16;
            frameLayout.getLayoutParams().height = i16;
            int i22 = -i7;
            ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).topMargin = i22;
            int i23 = -i6;
            ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).leftMargin = i23;
            e79Var.addView(f79Var3);
            f79Var3.getLayoutParams().width = i16;
            f79Var3.getLayoutParams().height = i16;
            f79Var3.getLayoutParams().width = i16;
            f79Var3.getLayoutParams().height = i16;
            ((FrameLayout.LayoutParams) f79Var3.getLayoutParams()).topMargin = i22;
            ((FrameLayout.LayoutParams) f79Var3.getLayoutParams()).leftMargin = i23;
            frameLayout.setPivotX(i6);
            frameLayout.setPivotY(i7);
        }
        view3.getLocationOnScreen(this.j);
        int[] iArr2 = this.j;
        f6 = iArr2[0];
        f7 = iArr2[i14];
        f3 = view3.getScaleX() * view3.getWidth();
        if (view3 instanceof p3a) {
            float f21 = ((p3a) view3).H;
            if (f21 > 0.0f) {
                f3 = view3.getWidth() * ((f21 * 2.0f) + 1.0f);
                f6 = te4.x(f3, view3.getWidth(), 2.0f, f6);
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
        s67 s67Var32 = s67Var2;
        e79 e79Var2 = new e79(this, context2, eVar, view52, z, s67Var32, zv1Var4, i4, i2, z3, f202, f4, f5, l79Var);
        this.i = e79Var2;
        f79 f79Var32 = new f79(this, context2);
        this.b = f79Var32;
        f79Var = new f79(this, context2);
        this.c = f79Var;
        f79Var2 = new f79(this, context2);
        this.d = f79Var2;
        if (l79Var.f == null) {
        }
        if (tL_availableReaction == null) {
        }
        f79Var.getImageReceiver().M(r6);
        f79Var.getImageReceiver().u0 = r6;
        if (f79Var.getImageReceiver().y() != null) {
        }
        i6 = i162 - i4;
        i7 = i6 >> 1;
        if (i2 == i5) {
        }
        frameLayout.addView(f79Var);
        f79Var.getLayoutParams().width = i4;
        f79Var.getLayoutParams().height = i4;
        ((FrameLayout.LayoutParams) f79Var.getLayoutParams()).topMargin = i7;
        ((FrameLayout.LayoutParams) f79Var.getLayoutParams()).leftMargin = i6;
        if (i2 != i5) {
            if (tL_availableReaction != null) {
            }
            frameLayout.addView(f79Var2);
            f79Var2.getLayoutParams().width = i4;
            f79Var2.getLayoutParams().height = i4;
            ((FrameLayout.LayoutParams) f79Var2.getLayoutParams()).topMargin = i7;
            ((FrameLayout.LayoutParams) f79Var2.getLayoutParams()).leftMargin = i6;
        }
        e79Var2.addView(frameLayout);
        frameLayout.getLayoutParams().width = i162;
        frameLayout.getLayoutParams().height = i162;
        int i222 = -i7;
        ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).topMargin = i222;
        int i232 = -i6;
        ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).leftMargin = i232;
        e79Var2.addView(f79Var32);
        f79Var32.getLayoutParams().width = i162;
        f79Var32.getLayoutParams().height = i162;
        f79Var32.getLayoutParams().width = i162;
        f79Var32.getLayoutParams().height = i162;
        ((FrameLayout.LayoutParams) f79Var32.getLayoutParams()).topMargin = i222;
        ((FrameLayout.LayoutParams) f79Var32.getLayoutParams()).leftMargin = i232;
        frameLayout.setPivotX(i6);
        frameLayout.setPivotY(i7);
    }

    public static String a() {
        return e() + "_" + e() + "_nolimit_pcache";
    }

    public static void b(boolean z) {
        int i = 0;
        while (i < 2) {
            h79 h79Var = i == 0 ? B : C;
            if (h79Var != null) {
                if (z) {
                    h79Var.c();
                } else {
                    h79Var.l = true;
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
    public static void d(e eVar, x69 x69Var, jg0 jg0Var, View view, float f, float f2, l79 l79Var, int i, int i2) {
        if (jg0Var == null || l79Var == null || eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        boolean z = true;
        if (ye7.f1().getBoolean("view_animations", true)) {
            if (i2 == 2 || i2 == 0) {
                d(eVar, null, jg0Var, view, 0.0f, 0.0f, l79Var, i, 1);
            }
            h79 h79Var = new h79(eVar.getParentActivity(), eVar, x69Var, jg0Var, view, f, f2, l79Var, i, i2, false);
            if (i2 == 1) {
                C = h79Var;
            } else {
                B = h79Var;
            }
            if (eVar instanceof zv1) {
                zv1 zv1Var = (zv1) eVar;
                if (i2 != 0) {
                }
                m8 m8Var = zv1Var.h9;
                if (m8Var != null) {
                }
            }
            z = false;
            h79Var.w = z;
            e79 e79Var = h79Var.i;
            if (z) {
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                layoutParams.height = -1;
                layoutParams.width = -1;
                layoutParams.type = 1000;
                layoutParams.flags = 65816;
                layoutParams.format = -3;
                WindowManager windowManager = eVar.getParentActivity().getWindowManager();
                h79Var.k = windowManager;
                hm.s3(windowManager, e79Var, layoutParams);
                h79Var.k.addView(e79Var, layoutParams);
            } else {
                ((FrameLayout) eVar.getParentActivity().getWindow().getDecorView()).addView(e79Var);
            }
            jg0Var.invalidate();
            if (!(jg0Var instanceof bd2) || ((bd2) jg0Var).getCurrentMessagesGroup() == null || jg0Var.getParent() == null) {
                return;
            }
            ((View) jg0Var.getParent()).invalidate();
        }
    }

    public static int e() {
        return (int) ((hm.L(40.0f) * 2.0f) / hm.p);
    }

    public static void f() {
        h79 h79Var = B;
        if (h79Var != null) {
            h79Var.s = true;
            h79Var.y = System.currentTimeMillis();
            if (B.a != 0 || System.currentTimeMillis() - E <= 200) {
                return;
            }
            E = System.currentTimeMillis();
            B.v.performHapticFeedback(3);
            return;
        }
        g();
        h79 h79Var2 = C;
        if (h79Var2 != null) {
            View view = h79Var2.v;
            if (view instanceof bd2) {
                ((bd2) view).O.b(h79Var2.p);
            } else if (view instanceof dm1) {
                ((dm1) view).F0.b(h79Var2.p);
            }
        }
    }

    public static void g() {
        h79 h79Var = C;
        if (h79Var == null || h79Var.s) {
            return;
        }
        h79Var.s = true;
        h79Var.y = System.currentTimeMillis();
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
            e79 e79Var = this.i;
            if (z) {
                this.k.removeView(e79Var);
            } else {
                hm.B2(e79Var);
            }
        } catch (Exception unused) {
        }
    }
}
