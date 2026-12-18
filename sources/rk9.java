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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class rk9 {
    public static rk9 B;
    public static rk9 C;
    public static int D;
    public static long E;
    public boolean A;
    public final int a;
    public final pk9 b;
    public final pk9 c;
    public final pk9 d;
    public final FrameLayout e;
    public final rk9 f;
    public float g;
    public float h;
    public final ok9 i;
    public WindowManager k;
    public boolean l;
    public float m;
    public final int n;
    public final long o;
    public final vk9 p;
    public float q;
    public float r;
    public boolean s;
    public final fk9 t;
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
    public rk9(Context context, e eVar, hk9 hk9Var, View view, View view2, float f, float f2, vk9 vk9Var, int i, int i2, boolean z) {
        ug7 ug7Var;
        Context context2;
        e eVar2;
        View view3;
        tk9 tk9Var;
        long j;
        ug7 ug7Var2;
        hk9 hk9Var2;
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
        pk9 pk9Var;
        pk9 pk9Var2;
        TLRPC.TL_availableReaction tL_availableReaction;
        ?? r6;
        int i5;
        TLRPC.Document document;
        String o;
        int i6;
        int i7;
        zw1 zw1Var;
        int i8;
        TLRPC.TL_messageReactions tL_messageReactions;
        this.t = null;
        this.z = z;
        boolean z2 = view instanceof bf2;
        if (z2) {
            ug7Var = ((bf2) view).getMessageObject();
            this.n = ug7Var.f1();
            this.o = ug7Var.d1();
        } else if (view instanceof hn1) {
            ug7Var = ((hn1) view).getMessageObject();
            this.n = ug7Var.f1();
            this.o = 0L;
        } else {
            this.n = 0;
            this.o = 0L;
            ug7Var = null;
        }
        this.p = vk9Var;
        this.a = i2;
        this.v = view;
        tk9 k = z2 ? ((bf2) view).R.k(vk9Var) : view instanceof hn1 ? ((hn1) view).d0.k(vk9Var) : null;
        if (z && i2 == 2) {
            view3 = view2;
            tk9Var = k;
            j = 0;
            ug7Var2 = ug7Var;
            hk9Var2 = hk9Var;
            eVar2 = eVar;
            rk9 rk9Var = new rk9(context, eVar2, hk9Var2, view, view3, f, f2, vk9Var, i, 1, true);
            context2 = context;
            this.f = rk9Var;
            C = rk9Var;
        } else {
            context2 = context;
            eVar2 = eVar;
            view3 = view2;
            tk9Var = k;
            j = 0;
            ug7Var2 = ug7Var;
            hk9Var2 = hk9Var;
        }
        zw1 zw1Var2 = eVar2 instanceof zw1 ? (zw1) eVar2 : null;
        if (hk9Var2 != null) {
            ev evVar = hk9Var2.b;
            int i9 = 0;
            while (true) {
                if (i9 >= evVar.getChildCount()) {
                    break;
                }
                if ((evVar.getChildAt(i9) instanceof fk9) && ((fk9) evVar.getChildAt(i9)).e.equals(this.p)) {
                    this.t = (fk9) evVar.getChildAt(i9);
                    break;
                }
                i9++;
            }
        }
        int i10 = 1;
        if (i2 == 1) {
            Random random = new Random();
            ArrayList<TLRPC.MessagePeerReaction> arrayList = (ug7Var2 == null || (tL_messageReactions = ug7Var2.k.reactions) == null) ? null : tL_messageReactions.recent_reactions;
            if (arrayList != null && zw1Var2 != null && zw1Var2.a() < j) {
                int i11 = 0;
                while (i11 < arrayList.size()) {
                    if (this.p.equals(arrayList.get(i11).reaction) && arrayList.get(i11).unread) {
                        ld0 ld0Var = new ld0((f6c) null);
                        i8 = i10;
                        ImageReceiver imageReceiver = new ImageReceiver(null);
                        long C1 = ug7.C1(arrayList.get(i11).peer_id);
                        if (C1 < j) {
                            TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(-C1));
                            if (M0 != null) {
                                ld0Var.p(M0);
                                imageReceiver.T(M0, ld0Var, null);
                                qk9 qk9Var = new qk9();
                                qk9Var.a = imageReceiver;
                                float f8 = 100.0f;
                                qk9Var.e = y40.B(Math.abs(random.nextInt() % 100), 100.0f, 0.1f, 0.3f);
                                qk9Var.h = y40.B(Math.abs(random.nextInt() % 100), 100.0f, 0.4f, 0.8f);
                                qk9Var.i = (Math.abs(random.nextInt() % 100) * 60) / 100.0f;
                                float f9 = 0.4f;
                                qk9Var.b = (int) y40.B(Math.abs(random.nextInt() % 100), 100.0f, 200.0f, 400.0f);
                                float f10 = 0.2f;
                                if (this.x.isEmpty()) {
                                    float f11 = 0.0f;
                                    float f12 = 0.0f;
                                    float f13 = 0.0f;
                                    int i12 = 0;
                                    while (i12 < 10) {
                                        zw1 zw1Var3 = zw1Var2;
                                        float b = ny6.b(Math.abs(random.nextInt() % 100), 0.6f, f8, f10);
                                        float b2 = ny6.b(Math.abs(random.nextInt() % 100), f9, f8, f10);
                                        float f14 = 2.1474836E9f;
                                        for (int i13 = 0; i13 < this.x.size(); i13++) {
                                            float f15 = ((qk9) this.x.get(i13)).f - b;
                                            float f16 = ((qk9) this.x.get(i13)).g - b2;
                                            float f17 = (f16 * f16) + (f15 * f15);
                                            if (f17 < f14) {
                                                f14 = f17;
                                            }
                                        }
                                        if (f14 > f13) {
                                            f12 = b2;
                                            f11 = b;
                                            f13 = f14;
                                        }
                                        i12++;
                                        zw1Var2 = zw1Var3;
                                        f8 = 100.0f;
                                        f10 = 0.2f;
                                        f9 = 0.4f;
                                    }
                                    zw1Var = zw1Var2;
                                    qk9Var.f = f11;
                                    qk9Var.g = f12;
                                } else {
                                    qk9Var.f = ny6.b(Math.abs(random.nextInt() % 100), 0.6f, 100.0f, 0.2f);
                                    qk9Var.g = (Math.abs(random.nextInt() % 100) * 0.4f) / 100.0f;
                                    zw1Var = zw1Var2;
                                }
                                this.x.add(qk9Var);
                            }
                            zw1Var = zw1Var2;
                        } else {
                            TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(C1));
                            if (X1 != null) {
                                ld0Var.q(X1);
                                imageReceiver.T(X1, ld0Var, null);
                                qk9 qk9Var2 = new qk9();
                                qk9Var2.a = imageReceiver;
                                float f82 = 100.0f;
                                qk9Var2.e = y40.B(Math.abs(random.nextInt() % 100), 100.0f, 0.1f, 0.3f);
                                qk9Var2.h = y40.B(Math.abs(random.nextInt() % 100), 100.0f, 0.4f, 0.8f);
                                qk9Var2.i = (Math.abs(random.nextInt() % 100) * 60) / 100.0f;
                                float f92 = 0.4f;
                                qk9Var2.b = (int) y40.B(Math.abs(random.nextInt() % 100), 100.0f, 200.0f, 400.0f);
                                float f102 = 0.2f;
                                if (this.x.isEmpty()) {
                                }
                                this.x.add(qk9Var2);
                            }
                            zw1Var = zw1Var2;
                        }
                    } else {
                        zw1Var = zw1Var2;
                        i8 = i10;
                    }
                    i11++;
                    i10 = i8;
                    zw1Var2 = zw1Var;
                }
            }
        }
        zw1 zw1Var4 = zw1Var2;
        int i14 = i10;
        fk9 fk9Var = this.t;
        boolean z3 = (fk9Var == null && (f == 0.0f || f2 == 0.0f)) ? 0 : i14;
        if (view3 == null) {
            if (fk9Var != null) {
                fk9Var.getLocationOnScreen(this.j);
                float x = this.j[0] + this.t.b.getX();
                float y = this.j[i14] + this.t.b.getY();
                f3 = this.t.getScaleX() * this.t.b.getWidth();
                view4 = view;
                f4 = x;
                f5 = y;
            } else {
                if (tk9Var != null) {
                    view4 = view;
                    view4.getLocationInWindow(this.j);
                    float f18 = this.j[0];
                    ImageReceiver imageReceiver2 = tk9Var.B;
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
                        f7 = iArr[i14] + f2 + (view4 instanceof bf2 ? ((bf2) view4).c0 : 0);
                    } else {
                        f3 = 0.0f;
                        f4 = f;
                        f5 = f2;
                    }
                }
                f3 = 0.0f;
            }
            if (i2 != 2) {
                int M = cm.M((z && hwa.j()) ? 60.0f : 34.0f);
                round = (int) ((M * 2.0f) / cm.p);
                i3 = M;
            } else if (i2 != i14) {
                int M2 = cm.M(350.0f);
                Point point = cm.q;
                int round2 = Math.round(Math.min(M2, Math.min(point.x, point.y)) * 0.8f);
                round = (int) (Math.round(Math.min(cm.M(350.0f), Math.min(point.x, point.y)) * 0.7f) / cm.p);
                i3 = round2;
            } else if (z) {
                int M3 = cm.M(hwa.j() ? 240.0f : 140.0f);
                round = hwa.j() ? (int) ((cm.M(80.0f) * 2.0f) / cm.p) : e();
                i3 = M3;
            } else {
                i3 = cm.M(80.0f);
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
            ug7 ug7Var3 = ug7Var2;
            ok9 ok9Var = new ok9(this, context2, eVar, view5, z, ug7Var3, zw1Var4, i4, i2, z3, f20, f4, f5, vk9Var);
            this.i = ok9Var;
            pk9 pk9Var3 = new pk9(this, context2);
            this.b = pk9Var3;
            pk9Var = new pk9(this, context2);
            this.c = pk9Var;
            pk9Var2 = new pk9(this, context2);
            this.d = pk9Var2;
            tL_availableReaction = vk9Var.f == null ? (TLRPC.TL_availableReaction) l47.d0(i).r.get(this.p.f) : null;
            if (tL_availableReaction == null) {
                r6 = 0;
                r6 = 0;
                r6 = 0;
                i5 = 1;
                int i18 = 2;
                if (i2 != 2) {
                    if ((i2 == 1 && fk6.e(4112)) || i2 == 0) {
                        if (i2 == 1) {
                            document = tL_availableReaction.around_animation;
                            o = a();
                        } else {
                            document = tL_availableReaction.effect_animation;
                            o = nk4.o(i17, i17, "_");
                        }
                        ImageReceiver imageReceiver3 = pk9Var3.getImageReceiver();
                        StringBuilder sb = new StringBuilder();
                        int i19 = D;
                        D = i19 + 1;
                        sb.append(i19);
                        sb.append("_");
                        imageReceiver3.y1 = cyb.h(sb, this.n, "_");
                        pk9Var3.j(qy5.b(document), o, null, null, 0, null);
                        pk9Var3.getImageReceiver().L(0);
                        pk9Var3.getImageReceiver().x0 = false;
                    }
                    if (pk9Var3.getImageReceiver().x() != null) {
                        pk9Var3.getImageReceiver().x().J(0, false, false);
                        pk9Var3.getImageReceiver().x().start();
                    }
                    i18 = 2;
                }
                if (i2 == i18) {
                    TLRPC.Document document2 = z ? tL_availableReaction.select_animation : tL_availableReaction.appear_animation;
                    ImageReceiver imageReceiver4 = pk9Var.getImageReceiver();
                    StringBuilder sb2 = new StringBuilder();
                    int i20 = D;
                    D = i20 + 1;
                    sb2.append(i20);
                    sb2.append("_");
                    imageReceiver4.y1 = cyb.h(sb2, this.n, "_");
                    pk9Var.j(qy5.b(document2), nk4.o(i15, i15, "_"), null, null, 0, null);
                } else if (i2 == 0) {
                    TLRPC.Document document3 = tL_availableReaction.activate_animation;
                    ImageReceiver imageReceiver5 = pk9Var.getImageReceiver();
                    StringBuilder sb3 = new StringBuilder();
                    int i21 = D;
                    D = i21 + 1;
                    sb3.append(i21);
                    sb3.append("_");
                    imageReceiver5.y1 = cyb.h(sb3, this.n, "_");
                    pk9Var.j(qy5.b(document3), nk4.o(i15, i15, "_"), null, null, 0, null);
                }
            } else {
                if (vk9Var.g == j) {
                    this.l = true;
                    return;
                }
                if (i2 == 0) {
                    i5 = 1;
                    rm rmVar = new rm(1, i, vk9Var.g);
                    rmVar.o(pk9Var);
                    pk9Var.L = rmVar;
                    if (pk9Var.N) {
                        rmVar.b(pk9Var);
                    }
                } else {
                    i5 = 1;
                    if (i2 == 2) {
                        rm rmVar2 = new rm(2, i, vk9Var.g);
                        rmVar2.o(pk9Var);
                        pk9Var.L = rmVar2;
                        if (pk9Var.N) {
                            rmVar2.b(pk9Var);
                        }
                    }
                }
                if (i2 == 0 || i2 == i5) {
                    rm rmVar3 = new rm(2, i, vk9Var.g);
                    rmVar3.setColorFilter(new PorterDuffColorFilter(ug7Var3 != null ? j6c.u0(ug7Var3.W5() ? ug7Var3.T3() ? j6c.Dc : j6c.lk : ug7Var3.T3() ? j6c.pk : j6c.ok, eVar != null ? eVar.getResourceProvider() : null) : -1, PorterDuff.Mode.SRC_IN));
                    boolean z4 = i2 == 0 ? i5 : 0;
                    pk9Var3.M = tm.a(rmVar3, z4, !z4);
                    r6 = 0;
                    ok9Var.setClipChildren(false);
                } else {
                    r6 = 0;
                }
            }
            pk9Var.getImageReceiver().L(r6);
            pk9Var.getImageReceiver().x0 = r6;
            if (pk9Var.getImageReceiver().x() != null) {
                if (i2 == 2) {
                    pk9Var.getImageReceiver().x().J(pk9Var.getImageReceiver().x().e[r6] - i5, r6, r6);
                } else {
                    pk9Var.getImageReceiver().x().J(r6, r6, r6);
                    pk9Var.getImageReceiver().x().start();
                }
            }
            i6 = i16 - i4;
            i7 = i6 >> 1;
            i6 = i2 == i5 ? i7 : i6;
            frameLayout.addView(pk9Var);
            pk9Var.getLayoutParams().width = i4;
            pk9Var.getLayoutParams().height = i4;
            ((FrameLayout.LayoutParams) pk9Var.getLayoutParams()).topMargin = i7;
            ((FrameLayout.LayoutParams) pk9Var.getLayoutParams()).leftMargin = i6;
            if (i2 != i5 && !z) {
                if (tL_availableReaction != null) {
                    pk9Var2.getImageReceiver().c0(qy5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", null, "webp", tL_availableReaction, 1);
                }
                frameLayout.addView(pk9Var2);
                pk9Var2.getLayoutParams().width = i4;
                pk9Var2.getLayoutParams().height = i4;
                ((FrameLayout.LayoutParams) pk9Var2.getLayoutParams()).topMargin = i7;
                ((FrameLayout.LayoutParams) pk9Var2.getLayoutParams()).leftMargin = i6;
            }
            ok9Var.addView(frameLayout);
            frameLayout.getLayoutParams().width = i16;
            frameLayout.getLayoutParams().height = i16;
            int i22 = -i7;
            ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).topMargin = i22;
            int i23 = -i6;
            ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).leftMargin = i23;
            ok9Var.addView(pk9Var3);
            pk9Var3.getLayoutParams().width = i16;
            pk9Var3.getLayoutParams().height = i16;
            pk9Var3.getLayoutParams().width = i16;
            pk9Var3.getLayoutParams().height = i16;
            ((FrameLayout.LayoutParams) pk9Var3.getLayoutParams()).topMargin = i22;
            ((FrameLayout.LayoutParams) pk9Var3.getLayoutParams()).leftMargin = i23;
            frameLayout.setPivotX(i6);
            frameLayout.setPivotY(i7);
        }
        view3.getLocationOnScreen(this.j);
        int[] iArr2 = this.j;
        f6 = iArr2[0];
        f7 = iArr2[i14];
        f3 = view3.getScaleX() * view3.getWidth();
        if (view3 instanceof rha) {
            float f21 = ((rha) view3).I;
            if (f21 > 0.0f) {
                f3 = view3.getWidth() * ((f21 * 2.0f) + 1.0f);
                f6 = nk4.y(f3, view3.getWidth(), 2.0f, f6);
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
        ug7 ug7Var32 = ug7Var2;
        ok9 ok9Var2 = new ok9(this, context2, eVar, view52, z, ug7Var32, zw1Var4, i4, i2, z3, f202, f4, f5, vk9Var);
        this.i = ok9Var2;
        pk9 pk9Var32 = new pk9(this, context2);
        this.b = pk9Var32;
        pk9Var = new pk9(this, context2);
        this.c = pk9Var;
        pk9Var2 = new pk9(this, context2);
        this.d = pk9Var2;
        if (vk9Var.f == null) {
        }
        if (tL_availableReaction == null) {
        }
        pk9Var.getImageReceiver().L(r6);
        pk9Var.getImageReceiver().x0 = r6;
        if (pk9Var.getImageReceiver().x() != null) {
        }
        i6 = i162 - i4;
        i7 = i6 >> 1;
        if (i2 == i5) {
        }
        frameLayout.addView(pk9Var);
        pk9Var.getLayoutParams().width = i4;
        pk9Var.getLayoutParams().height = i4;
        ((FrameLayout.LayoutParams) pk9Var.getLayoutParams()).topMargin = i7;
        ((FrameLayout.LayoutParams) pk9Var.getLayoutParams()).leftMargin = i6;
        if (i2 != i5) {
            if (tL_availableReaction != null) {
            }
            frameLayout.addView(pk9Var2);
            pk9Var2.getLayoutParams().width = i4;
            pk9Var2.getLayoutParams().height = i4;
            ((FrameLayout.LayoutParams) pk9Var2.getLayoutParams()).topMargin = i7;
            ((FrameLayout.LayoutParams) pk9Var2.getLayoutParams()).leftMargin = i6;
        }
        ok9Var2.addView(frameLayout);
        frameLayout.getLayoutParams().width = i162;
        frameLayout.getLayoutParams().height = i162;
        int i222 = -i7;
        ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).topMargin = i222;
        int i232 = -i6;
        ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).leftMargin = i232;
        ok9Var2.addView(pk9Var32);
        pk9Var32.getLayoutParams().width = i162;
        pk9Var32.getLayoutParams().height = i162;
        pk9Var32.getLayoutParams().width = i162;
        pk9Var32.getLayoutParams().height = i162;
        ((FrameLayout.LayoutParams) pk9Var32.getLayoutParams()).topMargin = i222;
        ((FrameLayout.LayoutParams) pk9Var32.getLayoutParams()).leftMargin = i232;
        frameLayout.setPivotX(i6);
        frameLayout.setPivotY(i7);
    }

    public static String a() {
        return e() + "_" + e() + "_nolimit_pcache";
    }

    public static void b(boolean z) {
        int i = 0;
        while (i < 2) {
            rk9 rk9Var = i == 0 ? B : C;
            if (rk9Var != null) {
                if (z) {
                    rk9Var.c();
                } else {
                    rk9Var.l = true;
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
    public static void d(e eVar, hk9 hk9Var, ch0 ch0Var, View view, float f, float f2, vk9 vk9Var, int i, int i2) {
        if (ch0Var == null || vk9Var == null || eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        boolean z = true;
        if (ep7.e1().getBoolean("view_animations", true)) {
            if (i2 == 2 || i2 == 0) {
                d(eVar, null, ch0Var, view, 0.0f, 0.0f, vk9Var, i, 1);
            }
            rk9 rk9Var = new rk9(eVar.getParentActivity(), eVar, hk9Var, ch0Var, view, f, f2, vk9Var, i, i2, false);
            if (i2 == 1) {
                C = rk9Var;
            } else {
                B = rk9Var;
            }
            if (eVar instanceof zw1) {
                zw1 zw1Var = (zw1) eVar;
                if (i2 != 0) {
                }
                o8 o8Var = zw1Var.m9;
                if (o8Var != null) {
                }
            }
            z = false;
            rk9Var.w = z;
            ok9 ok9Var = rk9Var.i;
            if (z) {
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                layoutParams.height = -1;
                layoutParams.width = -1;
                layoutParams.type = 1000;
                layoutParams.flags = 65816;
                layoutParams.format = -3;
                WindowManager windowManager = eVar.getParentActivity().getWindowManager();
                rk9Var.k = windowManager;
                cm.v3(windowManager, ok9Var, layoutParams);
                rk9Var.k.addView(ok9Var, layoutParams);
            } else {
                ((FrameLayout) eVar.getParentActivity().getWindow().getDecorView()).addView(ok9Var);
            }
            ch0Var.invalidate();
            if (!(ch0Var instanceof bf2) || ((bf2) ch0Var).getCurrentMessagesGroup() == null || ch0Var.getParent() == null) {
                return;
            }
            ((View) ch0Var.getParent()).invalidate();
        }
    }

    public static int e() {
        return (int) ((cm.M(40.0f) * 2.0f) / cm.p);
    }

    public static void f() {
        rk9 rk9Var = B;
        if (rk9Var != null) {
            rk9Var.s = true;
            rk9Var.y = System.currentTimeMillis();
            if (B.a != 0 || System.currentTimeMillis() - E <= 200) {
                return;
            }
            E = System.currentTimeMillis();
            B.v.performHapticFeedback(3);
            return;
        }
        g();
        rk9 rk9Var2 = C;
        if (rk9Var2 != null) {
            View view = rk9Var2.v;
            if (view instanceof bf2) {
                ((bf2) view).R.b(rk9Var2.p);
            } else if (view instanceof hn1) {
                ((hn1) view).d0.b(rk9Var2.p);
            }
        }
    }

    public static void g() {
        rk9 rk9Var = C;
        if (rk9Var == null || rk9Var.s) {
            return;
        }
        rk9Var.s = true;
        rk9Var.y = System.currentTimeMillis();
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
            ok9 ok9Var = this.i;
            if (z) {
                this.k.removeView(ok9Var);
            } else {
                cm.E2(ok9Var);
            }
        } catch (Exception unused) {
        }
    }
}
