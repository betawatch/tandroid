// default package

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class eb7 extends Dialog implements nt7 {
    public boolean A0;
    public ld2 B0;
    public asb C0;
    public Paint D0;
    public float E;
    public final ta7 F;
    public final za7 G;
    public final ta7 H;
    public long I;
    public cm J;
    public final ab7 K;
    public final tm2 L;
    public final l87 M;
    public final ArrayList N;
    public int O;
    public final lm6 P;
    public ld2 Q;
    public int R;
    public vy1 S;
    public final Paint T;
    public c U;
    public lx1 V;
    public c02 W;
    public va7 X;
    public int Y;
    public ViewGroup Z;
    public final Context a;
    public final ua7 a0;
    public final hvb b;
    public boolean b0;
    public final int c;
    public float c0;
    public nu5 d;
    public FrameLayout d0;
    public Bitmap e;
    public wa7 e0;
    public BitmapShader f;
    public boolean f0;
    public boolean g0;
    public Paint h;
    public boolean h0;
    public final rwa i0;
    public final g35 j0;
    public final jm0 k0;
    public RectF l0;
    public bl4 m0;
    public Matrix n;
    public ey n0;
    public final int[] o0;
    public boolean p0;
    public boolean q0;
    public boolean r;
    public final int[] r0;
    public boolean s;
    public final float[] s0;
    public boolean t0;
    public boolean u0;
    public ld2 v0;
    public boolean w;
    public float w0;
    public boolean x;
    public float x0;
    public boolean y;
    public final Rect y0;
    public ValueAnimator z0;

    public eb7(Context context, hvb hvbVar) {
        super(context, R.style.TransparentDialog);
        int i = nic.t0;
        this.c = i;
        this.d = nu5.e;
        this.N = new ArrayList();
        this.P = new lm6();
        final byte b = 1;
        this.T = new Paint(1);
        this.o0 = new int[2];
        this.r0 = new int[2];
        this.s0 = new float[4];
        final byte b2 = 0;
        this.u0 = false;
        this.y0 = new Rect();
        this.a = context;
        this.b = hvbVar;
        pl.T(getWindow());
        ta7 ta7Var = new ta7(this, context, b);
        this.F = ta7Var;
        this.i0 = rwa.d(1, ta7Var, ta7Var);
        ta7Var.setOnClickListener(new View.OnClickListener(this) { // from class: sa7
            public final /* synthetic */ eb7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                eb7 eb7Var = this.b;
                switch (b3) {
                    case 0:
                        eb7Var.onBackPressed();
                        break;
                    default:
                        eb7Var.onBackPressed();
                        break;
                }
            }
        });
        ta7Var.getViewTreeObserver().addOnGlobalFocusChangeListener(new d92(this, b));
        g35 g35Var = new g35();
        this.j0 = g35Var;
        jm0 jm0Var = new jm0(g35Var, g35Var, g35Var);
        this.k0 = jm0Var;
        jm0Var.h = new pqc(ta7Var);
        jm0Var.i = ta7Var;
        za7 za7Var = new za7(this, context, hvbVar);
        this.G = za7Var;
        za7Var.setClipToPadding(false);
        ta7Var.addView(za7Var, j0f.e(-1, -1, rt7.D1));
        ap3 ap3Var = new ap3(this);
        WeakHashMap weakHashMap = zoc.a;
        roc.i(ta7Var, ap3Var);
        ab7 ab7Var = new ab7(this, context, hvbVar);
        this.K = ab7Var;
        ab7Var.setOnClickListener(new View.OnClickListener(this) { // from class: sa7
            public final /* synthetic */ eb7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                eb7 eb7Var = this.b;
                switch (b3) {
                    case 0:
                        eb7Var.onBackPressed();
                        break;
                    default:
                        eb7Var.onBackPressed();
                        break;
                }
            }
        });
        ab7Var.setOnItemClickListener(new fk4(this, (byte) 12));
        ab7Var.setOnScrollListener(new hq2(this, (byte) 27));
        ab7Var.setItemAnimator(new cb7(null, ab7Var, hvbVar));
        l87 l87Var = new l87(this, (byte) 2);
        this.M = l87Var;
        byte b3 = 10;
        l87Var.O = new as1(this, b3);
        ab7Var.setLayoutManager(l87Var);
        ab7Var.i(new bs1(b3));
        tm2 tm2Var = new tm2(this, context, hvbVar, b);
        this.L = tm2Var;
        ab7Var.setAdapter(tm2Var);
        ab7Var.setVerticalScrollBarEnabled(false);
        ab7Var.setOverScrollMode(2);
        za7Var.addView(ab7Var, j0f.c(-2.0f, -1));
        ta7 ta7Var2 = new ta7(this, context, b2);
        this.H = ta7Var2;
        ta7Var.addView(ta7Var2, j0f.c(-1.0f, -1));
        this.a0 = new ua7(this, ta7Var2, i);
    }

    public final void a(e eVar) {
        z63 z63Var;
        if (this.e0 != null || eVar == null) {
            return;
        }
        int i = this.c;
        kh7.s1(i).E0();
        FrameLayout frameLayout = new FrameLayout(this.a);
        this.d0 = frameLayout;
        frameLayout.setClipChildren(false);
        this.d0.setClipToPadding(false);
        this.d0.setPadding(0, 0, 0, pl.M(24.0f));
        wa7 wa7Var = new wa7(5, this.c, this.b, getContext(), null);
        this.e0 = wa7Var;
        wa7Var.setClipChildren(false);
        this.e0.setClipToPadding(false);
        this.e0.setPadding(pl.M(4.0f), pl.M(22.0f), pl.M(4.0f), pl.M(22.0f));
        this.e0.setDelegate(new xa7(this, eVar));
        this.e0.setTop(false);
        this.e0.setClipChildren(false);
        this.e0.setClipToPadding(false);
        this.e0.setVisibility(0);
        this.e0.setHint(ag6.M0(2131754436, null));
        this.e0.setBubbleOffset(pl.M(-25.0f));
        this.e0.setMiniBubblesOffset(pl.M(2.0f));
        this.G.addView(this.d0, j0f.d(-2, 300.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        this.d0.addView(this.e0, j0f.d(-1, 116.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        this.e0.setScaleY(0.4f);
        this.e0.setScaleX(0.4f);
        this.e0.setAlpha(0.0f);
        TLRPC.messages_AvailableEffects messages_availableeffects = kh7.s1(i).Z4;
        if (messages_availableeffects == null || messages_availableeffects.effects.isEmpty()) {
            rt7.f(i).b(this, rt7.x3);
        } else {
            u();
        }
        wa7 wa7Var2 = this.e0;
        if (wa7Var2 != null && !wa7Var2.h1) {
            wa7Var2.h1 = true;
            wa7Var2.i1 = true;
            d73 d73Var = wa7Var2.y0;
            if (d73Var != null && (z63Var = d73Var.m) != null && !z63Var.M1) {
                z63Var.M1 = true;
                z63Var.N1 = true;
                d7a d7aVar = z63Var.i0;
                if (d7aVar != null) {
                    d7aVar.invalidate();
                }
                t6a t6aVar = z63Var.j0;
                if (t6aVar != null) {
                    t6aVar.invalidate();
                }
            }
        }
        new x16(this.F, false, new wl3(this, (byte) 29));
    }

    public final void b(int[] iArr) {
        ey eyVar = this.n0;
        if (eyVar == null) {
            this.W.getLocationOnScreen(iArr);
            iArr[0] = a10.A(6.0f, this.W.getWidth() - this.W.l(), iArr[0]);
            return;
        }
        int[] iArr2 = (int[]) eyVar.c;
        dvc dvcVar = (dvc) eyVar.d;
        if (!eyVar.b || (!dvcVar.H3 && dvcVar.isAttachedToWindow() && !dvcVar.l0.isEmpty())) {
            int[] iArr3 = dvcVar.I3;
            RectF rectF = dvcVar.l0;
            dvcVar.getLocationOnScreen(iArr3);
            iArr2[0] = (int) (rectF.centerX() + iArr3[0]);
            iArr2[1] = (int) (rectF.centerY() + iArr3[1]);
            eyVar.b = true;
        }
        int i = iArr2[0];
        int[] iArr4 = this.o0;
        iArr4[0] = i;
        iArr4[1] = iArr2[1];
        iArr[0] = pl.M(22.0f) + ((i - this.W.l()) - pl.M(6.0f));
        iArr[1] = pl.M(22.0f) + (iArr4[1] - this.W.getHeight());
    }

    public final void c(Runnable runnable, boolean z) {
        wa7 wa7Var;
        ViewGroup viewGroup;
        ValueAnimator valueAnimator = this.z0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        boolean z2 = z && (viewGroup = this.Z) != null && (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout);
        if (z2) {
            n8.i((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.Z);
        }
        if (!z && (wa7Var = this.e0) != null && this.f0) {
            wa7Var.b();
            if (this.e0.getReactionsWindow() != null && this.e0.getReactionsWindow().a != null) {
                this.e0.getReactionsWindow().a.animate().alpha(0.0f).setDuration(180L).start();
            }
            this.e0.animate().alpha(0.01f).translationY(-pl.M(12.0f)).scaleX(0.6f).scaleY(0.6f).setDuration(180L).start();
        }
        this.w = true;
        this.s = !z;
        this.K.invalidate();
        this.x = true;
        this.y = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E, z ? 1.0f : 0.0f);
        this.z0 = ofFloat;
        ofFloat.addUpdateListener(new b30((byte) 6, this, z2));
        this.z0.addListener(new x5(this, z, z2, runnable));
        this.z0.setInterpolator(j63.h);
        this.z0.setDuration(350L);
        this.z0.start();
    }

    public final void d(e97 e97Var) {
        z87 j = j(e97Var);
        if (j == null) {
            e(e97Var);
            return;
        }
        j.a();
        ArrayList arrayList = j.d;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            e((e97) obj);
        }
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.messages_AvailableEffects messages_availableeffects;
        if (i != rt7.x3 || (messages_availableeffects = kh7.s1(this.c).Z4) == null || messages_availableeffects.effects.isEmpty()) {
            return;
        }
        u();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        if (this.u0) {
            return;
        }
        this.u0 = true;
        va7 va7Var = this.X;
        if (va7Var != null) {
            va7Var.invalidate();
        }
        c02 c02Var = this.W;
        if (c02Var != null) {
            c02Var.invalidate();
        }
        c(new pa7(this, (byte) 2), false);
        this.F.invalidate();
        rt7.f(this.c).n(this, rt7.x3);
    }

    public final void e(e97 e97Var) {
        ld2 ld2Var;
        ab7 ab7Var = this.K;
        if (ab7Var == null) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= ab7Var.getChildCount()) {
                ld2Var = null;
                break;
            }
            View childAt = ab7Var.getChildAt(i2);
            if (childAt instanceof ld2) {
                ld2Var = (ld2) childAt;
                if (ld2Var.getMessageObject() == e97Var) {
                    break;
                }
            }
            i2++;
        }
        ld2 ld2Var2 = ld2Var;
        int i3 = -1;
        while (true) {
            ArrayList arrayList = this.N;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) == e97Var) {
                i3 = (arrayList.size() - 1) - i;
            }
            i++;
        }
        if (ld2Var2 == null) {
            ab7Var.getAdapter().g(i3);
            return;
        }
        e97Var.M1 = true;
        ld2Var2.z3(e97Var, ld2Var2.getCurrentMessagesGroup(), ld2Var2.K2(), ld2Var2.L2(), ld2Var2.C2(), false);
        ab7Var.getAdapter().g(i3);
    }

    public final void f(boolean z) {
        this.r = z;
        dismiss();
    }

    public final void g() {
        if (this.u0) {
            return;
        }
        this.u0 = true;
        rwa.f(false);
        rwa rwaVar = this.i0;
        if (rwaVar != null) {
            rwaVar.b(this.F);
        }
        super.dismiss();
        rt7.f(this.c).n(this, rt7.x3);
    }

    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        if (this.C0 == null || this.D0 == null) {
            return;
        }
        float f5 = (f + f3) / 2.0f;
        float f6 = (f2 + f4) / 2.0f;
        float M = pl.M(28.0f) + this.C0.c;
        float M2 = pl.M(32.0f);
        RectF rectF = pl.P;
        float f7 = M / 2.0f;
        float f8 = f5 - f7;
        float f9 = M2 / 2.0f;
        rectF.set(f8, f6 - f9, f5 + f7, f6 + f9);
        canvas.save();
        canvas.drawRoundRect(rectF, f9, f9, this.D0);
        this.C0.c(f8 + pl.M(14.0f), f6, 1.0f, -1, canvas);
        canvas.restore();
    }

    public final long i() {
        e97 messageObject;
        if (this.q0 || this.e0 == null) {
            return 0L;
        }
        if (this.l0 != null) {
            this.q0 = true;
            return this.I;
        }
        ld2 ld2Var = this.Q;
        if (ld2Var == null || (messageObject = ld2Var.getMessageObject()) == null) {
            return 0L;
        }
        TLRPC.Message message = messageObject.k;
        if ((message.flags2 & 4) == 0) {
            return 0L;
        }
        this.q0 = true;
        return message.effect;
    }

    @Override // android.app.Dialog
    public final boolean isShowing() {
        return !this.u0;
    }

    public final z87 j(e97 e97Var) {
        if (e97Var.d1() == 0) {
            return null;
        }
        z87 z87Var = (z87) this.P.f(e97Var.d1());
        if (z87Var == null || (z87Var.d.size() > 1 && z87Var.d(e97Var) != null)) {
            return z87Var;
        }
        return null;
    }

    public final /* synthetic */ void k() {
        super.dismiss();
    }

    public final /* synthetic */ void l() {
        super.dismiss();
    }

    public final void n(boolean z) {
        l87 l87Var;
        ab7 ab7Var = this.K;
        if (ab7Var == null || ab7Var.getAdapter() == null || (l87Var = this.M) == null) {
            return;
        }
        int b = ab7Var.getAdapter().b();
        l87Var.h1(z ? b > 10 ? b % 10 : 0 : b - 1, pl.M(12.0f), z);
        this.A0 = z;
    }

    public final void o(boolean z, float f) {
        ey eyVar = this.n0;
        if (eyVar != null) {
            dvc dvcVar = (dvc) eyVar.d;
            dvcVar.H3 = z;
            dvcVar.invalidate();
        } else {
            c02 c02Var = this.W;
            if (c02Var != null) {
                if (z) {
                    f = 0.0f;
                }
                c02Var.setAlpha(f);
            }
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        if (this.b0) {
            pl.v1(getCurrentFocus());
            this.b0 = false;
            return;
        }
        wa7 wa7Var = this.e0;
        if (wa7Var == null || wa7Var.getReactionsWindow() == null) {
            this.q0 = true;
            super.onBackPressed();
        } else {
            if (this.e0.getReactionsWindow().D) {
                return;
            }
            this.e0.getReactionsWindow().d();
        }
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        ta7 ta7Var = this.F;
        setContentView(ta7Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = rt7.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 16;
        attributes.flags = i | (-1945959040);
        window.setAttributes(attributes);
        ta7Var.setSystemUiVisibility(256);
        pl.l3(ta7Var, !lvb.I.o());
    }

    public final void p(long j) {
        TLRPC.TL_availableEffect Z0;
        this.I = j;
        boolean i = this.P.i();
        ArrayList arrayList = this.N;
        int size = (i || arrayList.size() < 10) ? 0 : arrayList.size() % 10;
        e97 e97Var = (size < 0 || size >= arrayList.size()) ? null : (e97) arrayList.get(size);
        if (e97Var != null) {
            TLRPC.Message message = e97Var.k;
            message.flags2 |= 4;
            message.effect = j;
        }
        if (this.e0 == null || (Z0 = kh7.s1(this.c).Z0(j)) == null) {
            return;
        }
        this.e0.setSelectedReactionAnimated(nb9.e(Z0));
    }

    public final void q(ny5 ny5Var) {
        int i = lvb.E8;
        hvb hvbVar = this.b;
        ny5Var.W(lvb.p1(0.06f, lvb.v0(i, hvbVar)));
        ny5Var.T(this.k0, x1e.k(hvbVar), false);
        ViewGroup viewGroup = ny5Var.G;
        this.Z = viewGroup;
        this.G.addView(viewGroup, j0f.c(-2.0f, -2));
    }

    public final void r(ArrayList arrayList) {
        lm6 lm6Var;
        ld2 ld2Var;
        int i;
        int i2;
        ld2 ld2Var2;
        ArrayList arrayList2;
        z87 z87Var;
        int i3 = 0;
        while (true) {
            int size = arrayList.size();
            lm6Var = this.P;
            if (i3 >= size) {
                break;
            }
            e97 e97Var = (e97) arrayList.get(i3);
            if (e97Var.A2()) {
                z87 z87Var2 = (z87) lm6Var.f(e97Var.e1());
                if (z87Var2 == null) {
                    z87Var2 = new z87();
                    z87Var2.n = false;
                    long d1 = e97Var.d1();
                    z87Var2.a = d1;
                    lm6Var.k(d1, z87Var2);
                }
                ArrayList arrayList3 = z87Var2.d;
                if (z87Var2.d(e97Var) == null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= arrayList3.size()) {
                            arrayList3.add(e97Var);
                            break;
                        } else if (((e97) arrayList3.get(i4)).f1() != e97Var.f1()) {
                            i4++;
                        }
                    }
                }
            } else if (e97Var.e1() != 0) {
                e97Var.k.grouped_id = 0L;
                e97Var.e = 0L;
            }
            i3++;
        }
        for (int i5 = 0; i5 < lm6Var.m(); i5++) {
            ((z87) lm6Var.n(i5)).a();
        }
        ArrayList arrayList4 = this.N;
        arrayList4.addAll(arrayList);
        int i6 = 0;
        while (i6 < arrayList4.size()) {
            int i7 = this.O;
            e97 e97Var2 = (e97) arrayList4.get(i6);
            if (getContext() == null) {
                i = i6;
                i2 = 0;
            } else {
                ld2 ld2Var3 = this.B0;
                if (ld2Var3 == null) {
                    ld2 ld2Var4 = new ld2(getContext(), this.c, true, null, this.b);
                    this.B0 = ld2Var4;
                    ld2Var = ld2Var4;
                } else {
                    ld2Var = ld2Var3;
                }
                ld2Var.i6 = false;
                ld2Var.k6 = false;
                ld2Var.l6 = false;
                ld2Var.m6 = false;
                ld2Var.n6 = false;
                z87 z87Var3 = (z87) lm6Var.f(e97Var2.d1());
                vl vlVar = ld2Var.U0;
                vlVar.p0 = true;
                ImageReceiver imageReceiver = ld2Var.D7;
                imageReceiver.p0 = true;
                ImageReceiver imageReceiver2 = ld2Var.W7;
                imageReceiver2.p0 = true;
                ImageReceiver imageReceiver3 = ld2Var.I7;
                imageReceiver3.p0 = true;
                if (z87Var3 != null) {
                    ArrayList arrayList5 = z87Var3.d;
                    if (arrayList5.size() != 1) {
                        if (arrayList5.size() != z87Var3.f.size()) {
                            z87Var3.a();
                        }
                        ld2Var.xd = 0;
                        int i8 = 0;
                        i2 = 0;
                        while (i8 < arrayList5.size()) {
                            e97 e97Var3 = (e97) arrayList5.get(i8);
                            w87 d = z87Var3.d(e97Var3);
                            if (d == null || (d.l & 4) == 0) {
                                z87 z87Var4 = z87Var3;
                                ld2Var2 = ld2Var;
                                arrayList2 = arrayList5;
                                z87Var = z87Var4;
                            } else {
                                ld2 ld2Var5 = ld2Var;
                                arrayList2 = arrayList5;
                                z87Var = z87Var3;
                                ld2Var5.y3(e97Var3, z87Var, false, false, false, false);
                                ld2Var2 = ld2Var5;
                                i2 += ld2Var2.e7;
                            }
                            i8++;
                            z87 z87Var5 = z87Var;
                            arrayList5 = arrayList2;
                            ld2Var = ld2Var2;
                            z87Var3 = z87Var5;
                        }
                        i = i6;
                    }
                }
                i = i6;
                ld2Var.y3(e97Var2, z87Var3, false, false, false, false);
                vlVar.p0 = false;
                imageReceiver.p0 = false;
                imageReceiver2.p0 = false;
                imageReceiver3.p0 = false;
                ld2Var.T3();
                i2 = ld2Var.e7;
            }
            this.O = Math.max(i7, i2);
            i6 = i + 1;
        }
        ab7 ab7Var = this.K;
        ab7Var.getAdapter().f();
        int b = ab7Var.getAdapter().b();
        this.M.h1(b > 10 ? b % 10 : 0, pl.M(12.0f), true);
    }

    public final c02 s(c02 c02Var, boolean z, View.OnClickListener onClickListener) {
        this.W = c02Var;
        va7 va7Var = new va7(this, getContext(), c02Var.d, this.b, c02Var, z);
        this.X = va7Var;
        va7Var.setScaleX(this.W.getScaleX());
        this.X.setScaleY(this.W.getScaleY());
        c02 c02Var2 = this.W;
        va7 va7Var2 = this.X;
        va7Var2.H = c02Var2.H;
        va7Var2.t0 = c02Var2.t0;
        va7Var2.f0.t(c02Var2.f0.i, false, true);
        va7Var2.g0 = c02Var2.g0;
        va7Var2.setEmoji(c02Var2.n.f[0]);
        va7Var2.i(c02Var2.x, c02Var2.w, true);
        va7Var2.S.e(true, c02Var2.S.c);
        va7Var2.F.e(true, c02Var2.F.c);
        int i = c02Var2.L;
        int i2 = c02Var2.M;
        va7Var2.L = i;
        va7Var2.M = i2;
        float f = c02Var2.P;
        float f2 = c02Var2.Q;
        va7Var2.P = f;
        va7Var2.Q = f2;
        this.X.S.e(true, c02Var.S.c);
        this.X.setOnClickListener(onClickListener);
        this.G.addView(this.X, new ViewGroup.LayoutParams(c02Var.getWidth(), c02Var.getHeight()));
        c02 c02Var3 = this.W;
        c02Var.getHeight();
        this.Y = c02Var3.m();
        b(this.r0);
        return this.X;
    }

    @Override // android.app.Dialog
    public final void show() {
        if (pl.M1(getContext())) {
            rwa.f(true);
            super.show();
            final float alpha = this.W.getAlpha();
            o(true, alpha);
            d1a.d(new yjc() { // from class: ra7
                @Override // yjc
                public final void a(Object obj, Object obj2) {
                    eb7 eb7Var = eb7.this;
                    eb7Var.o(false, alpha);
                    eb7Var.e = (Bitmap) obj;
                    Paint paint = new Paint(1);
                    eb7Var.h = paint;
                    Bitmap bitmap = eb7Var.e;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                    eb7Var.f = bitmapShader;
                    paint.setShader(bitmapShader);
                    eb7Var.n = new Matrix();
                    g35 g35Var = eb7Var.j0;
                    g35Var.a((Bitmap) obj2);
                    sl0.d(g35Var, eb7Var.F);
                    ViewGroup viewGroup = eb7Var.Z;
                    if (viewGroup != null) {
                        viewGroup.invalidate();
                    }
                }
            });
            ta7 ta7Var = this.H;
            if (ta7Var != null) {
                ta7Var.bringToFront();
            }
            c(null, true);
        }
    }

    public final void t(long j) {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        this.C0 = j > 0 ? new asb(t6b.b1(false, ag6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, pl.o()) : null;
        if (this.D0 == null) {
            Paint paint = new Paint(1);
            this.D0 = paint;
            paint.setColor(TLObject.FLAG_30);
        }
        this.K.invalidate();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.N;
            if (i >= arrayList.size()) {
                this.L.f();
                return;
            }
            e97 e97Var = (e97) arrayList.get(i);
            if (e97Var != null && (message = e97Var.k) != null && (messageMedia = message.media) != null) {
                messageMedia.spoiler = j > 0;
            }
            i++;
        }
    }

    public final void u() {
        if (this.f0) {
            return;
        }
        this.g0 = false;
        this.f0 = true;
        this.e0.m(null, null, true);
        this.e0.animate().scaleY(1.0f).scaleX(1.0f).alpha(1.0f).setDuration(420L).setInterpolator(j63.h).start();
        this.e0.p(false);
    }

    public void m(long j) {
    }
}
