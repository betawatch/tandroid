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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class h77 extends Dialog implements fq7 {
    public float A0;
    public final Rect B0;
    public ValueAnimator C0;
    public boolean D0;
    public nb2 E0;
    public tre F0;
    public Paint G0;
    public float H;
    public final x67 I;
    public final c77 J;
    public final x67 K;
    public long L;
    public cn M;
    public final d77 N;
    public final ok2 O;
    public final qv P;
    public final ArrayList Q;
    public int R;
    public final xj6 S;
    public nb2 T;
    public int U;
    public hx1 V;
    public final Paint W;
    public d X;
    public xv1 Y;
    public oy1 Z;
    public final Context a;
    public z67 a0;
    public final ave b;
    public int b0;
    public final int c;
    public ViewGroup c0;
    public wr5 d;
    public final y67 d0;
    public Bitmap e;
    public boolean e0;
    public BitmapShader f;
    public float f0;
    public FrameLayout g0;
    public Paint h;
    public a77 h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public final vna l0;
    public final j25 m0;
    public Matrix n;
    public final bn0 n0;
    public RectF o0;
    public mi4 p0;
    public xy q0;
    public boolean r;
    public final int[] r0;
    public boolean s;
    public boolean s0;
    public boolean t0;
    public final int[] u0;
    public final float[] v0;
    public boolean w;
    public boolean w0;
    public boolean x;
    public boolean x0;
    public boolean y;
    public nb2 y0;
    public float z0;

    public h77(Context context, ave aveVar) {
        super(context, R.style.TransparentDialog);
        int i = yhf.w0;
        this.c = i;
        this.d = wr5.e;
        this.Q = new ArrayList();
        this.S = new xj6();
        final byte b = 1;
        this.W = new Paint(1);
        this.r0 = new int[2];
        this.u0 = new int[2];
        this.v0 = new float[4];
        final byte b2 = 0;
        this.x0 = false;
        this.B0 = new Rect();
        this.a = context;
        this.b = aveVar;
        pm.T(getWindow());
        x67 x67Var = new x67(this, context, b);
        this.I = x67Var;
        this.l0 = vna.d(1, x67Var, x67Var);
        x67Var.setOnClickListener(new View.OnClickListener(this) { // from class: w67
            public final /* synthetic */ h77 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                h77 h77Var = this.b;
                switch (b3) {
                    case 0:
                        h77Var.onBackPressed();
                        break;
                    default:
                        h77Var.onBackPressed();
                        break;
                }
            }
        });
        x67Var.getViewTreeObserver().addOnGlobalFocusChangeListener(new h72(this, b));
        j25 j25Var = new j25();
        this.m0 = j25Var;
        bn0 bn0Var = new bn0(j25Var, j25Var, j25Var);
        this.n0 = bn0Var;
        bn0Var.h = new vrf(x67Var);
        bn0Var.i = x67Var;
        c77 c77Var = new c77(this, context, aveVar);
        this.J = c77Var;
        c77Var.setClipToPadding(false);
        x67Var.addView(c77Var, f2i.e(-1, -1, jq7.D1));
        byte b3 = 3;
        mq6 mq6Var = new mq6(this, b3);
        WeakHashMap weakHashMap = eqf.a;
        wpf.i(x67Var, mq6Var);
        d77 d77Var = new d77(this, context, aveVar);
        this.N = d77Var;
        d77Var.setOnClickListener(new View.OnClickListener(this) { // from class: w67
            public final /* synthetic */ h77 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b;
                h77 h77Var = this.b;
                switch (b32) {
                    case 0:
                        h77Var.onBackPressed();
                        break;
                    default:
                        h77Var.onBackPressed();
                        break;
                }
            }
        });
        byte b4 = 14;
        d77Var.setOnItemClickListener(new ah4(this, b4));
        d77Var.setOnScrollListener(new d67(this, b));
        d77Var.setItemAnimator(new f77(null, d77Var, aveVar));
        qv qvVar = new qv(this, b3);
        this.P = qvVar;
        qvVar.O = new rv(this, b4);
        d77Var.setLayoutManager(qvVar);
        d77Var.i(new ah3((byte) 10));
        ok2 ok2Var = new ok2(this, context, aveVar, b);
        this.O = ok2Var;
        d77Var.setAdapter(ok2Var);
        d77Var.setVerticalScrollBarEnabled(false);
        d77Var.setOverScrollMode(2);
        c77Var.addView(d77Var, f2i.c(-2.0f, -1));
        x67 x67Var2 = new x67(this, context, b2);
        this.K = x67Var2;
        x67Var.addView(x67Var2, f2i.c(-1.0f, -1));
        this.d0 = new y67(this, x67Var2, i);
    }

    public final void a(e eVar) {
        wh1 wh1Var;
        if (this.h0 != null || eVar == null) {
            return;
        }
        int i = this.c;
        rd7.w1(i).G0();
        FrameLayout frameLayout = new FrameLayout(this.a);
        this.g0 = frameLayout;
        frameLayout.setClipChildren(false);
        this.g0.setClipToPadding(false);
        this.g0.setPadding(0, 0, 0, pm.M(24.0f));
        a77 a77Var = new a77(5, this.c, this.b, getContext(), null);
        this.h0 = a77Var;
        a77Var.setClipChildren(false);
        this.h0.setClipToPadding(false);
        this.h0.setPadding(pm.M(4.0f), pm.M(22.0f), pm.M(4.0f), pm.M(22.0f));
        this.h0.setDelegate(new cu3(this, eVar, (byte) 21));
        this.h0.setTop(false);
        this.h0.setClipChildren(false);
        this.h0.setClipToPadding(false);
        this.h0.setVisibility(0);
        this.h0.setHint(md6.M0(2131754436, null));
        this.h0.setBubbleOffset(pm.M(-25.0f));
        this.h0.setMiniBubblesOffset(pm.M(2.0f));
        this.J.addView(this.g0, f2i.d(-2, 300.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        this.g0.addView(this.h0, f2i.d(-1, 116.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        this.h0.setScaleY(0.4f);
        this.h0.setScaleX(0.4f);
        this.h0.setAlpha(0.0f);
        gld gldVar = rd7.w1(i).f5;
        if (gldVar == null || gldVar.effects.isEmpty()) {
            jq7.f(i).b(this, jq7.A3);
        } else {
            u();
        }
        a77 a77Var2 = this.h0;
        byte b = 1;
        if (a77Var2 != null && !a77Var2.k1) {
            a77Var2.k1 = true;
            a77Var2.l1 = true;
            j43 j43Var = a77Var2.B0;
            if (j43Var != null && (wh1Var = j43Var.m) != null && !wh1Var.P1) {
                wh1Var.P1 = true;
                wh1Var.Q1 = true;
                c0a c0aVar = wh1Var.l0;
                if (c0aVar != null) {
                    c0aVar.invalidate();
                }
                tz9 tz9Var = wh1Var.m0;
                if (tz9Var != null) {
                    tz9Var.invalidate();
                }
            }
        }
        new bz5(this.I, false, new w57(this, b));
    }

    public final void b(int[] iArr) {
        xy xyVar = this.q0;
        if (xyVar == null) {
            this.Z.getLocationOnScreen(iArr);
            iArr[0] = op1.h(6.0f, this.Z.getWidth() - this.Z.l(), iArr[0]);
            return;
        }
        int[] iArr2 = (int[]) xyVar.c;
        jwf jwfVar = (jwf) xyVar.d;
        if (!xyVar.b || (!jwfVar.O3 && jwfVar.isAttachedToWindow() && !jwfVar.V1.isEmpty())) {
            int[] iArr3 = jwfVar.P3;
            RectF rectF = jwfVar.V1;
            jwfVar.getLocationOnScreen(iArr3);
            iArr2[0] = (int) (rectF.centerX() + iArr3[0]);
            iArr2[1] = (int) (rectF.centerY() + iArr3[1]);
            xyVar.b = true;
        }
        int i = iArr2[0];
        int[] iArr4 = this.r0;
        iArr4[0] = i;
        iArr4[1] = iArr2[1];
        iArr[0] = pm.M(22.0f) + ((i - this.Z.l()) - pm.M(6.0f));
        iArr[1] = pm.M(22.0f) + (iArr4[1] - this.Z.getHeight());
    }

    public final void c(Runnable runnable, boolean z) {
        a77 a77Var;
        ViewGroup viewGroup;
        ValueAnimator valueAnimator = this.C0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        boolean z2 = z && (viewGroup = this.c0) != null && (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout);
        if (z2) {
            o8.i((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c0);
        }
        if (!z && (a77Var = this.h0) != null && this.i0) {
            a77Var.b();
            if (this.h0.getReactionsWindow() != null && this.h0.getReactionsWindow().a != null) {
                this.h0.getReactionsWindow().a.animate().alpha(0.0f).setDuration(180L).start();
            }
            this.h0.animate().alpha(0.01f).translationY(-pm.M(12.0f)).scaleX(0.6f).scaleY(0.6f).setDuration(180L).start();
        }
        this.w = true;
        this.s = !z;
        this.N.invalidate();
        this.x = true;
        this.y = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.H, z ? 1.0f : 0.0f);
        this.C0 = ofFloat;
        ofFloat.addUpdateListener(new y30(this, z2, (byte) 6));
        this.C0.addListener(new y5(this, z, z2, runnable));
        this.C0.setInterpolator(q33.h);
        this.C0.setDuration(350L);
        this.C0.start();
    }

    public final void d(n57 n57Var) {
        i57 j = j(n57Var);
        if (j == null) {
            e(n57Var);
            return;
        }
        j.a();
        ArrayList arrayList = j.d;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            e((n57) obj);
        }
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        gld gldVar;
        if (i != jq7.A3 || (gldVar = rd7.w1(this.c).f5) == null || gldVar.effects.isEmpty()) {
            return;
        }
        u();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        if (this.x0) {
            return;
        }
        this.x0 = true;
        z67 z67Var = this.a0;
        if (z67Var != null) {
            z67Var.invalidate();
        }
        oy1 oy1Var = this.Z;
        if (oy1Var != null) {
            oy1Var.invalidate();
        }
        c(new t67(this, (byte) 2), false);
        this.I.invalidate();
        jq7.f(this.c).n(this, jq7.A3);
    }

    public final void e(n57 n57Var) {
        nb2 nb2Var;
        d77 d77Var = this.N;
        if (d77Var == null) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= d77Var.getChildCount()) {
                nb2Var = null;
                break;
            }
            View childAt = d77Var.getChildAt(i2);
            if (childAt instanceof nb2) {
                nb2Var = (nb2) childAt;
                if (nb2Var.getMessageObject() == n57Var) {
                    break;
                }
            }
            i2++;
        }
        nb2 nb2Var2 = nb2Var;
        int i3 = -1;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) == n57Var) {
                i3 = (arrayList.size() - 1) - i;
            }
            i++;
        }
        if (nb2Var2 == null) {
            d77Var.getAdapter().g(i3);
            return;
        }
        n57Var.M1 = true;
        nb2Var2.O3(n57Var, nb2Var2.getCurrentMessagesGroup(), nb2Var2.X2(), nb2Var2.Y2(), nb2Var2.O2());
        d77Var.getAdapter().g(i3);
    }

    public final void f(boolean z) {
        this.r = z;
        dismiss();
    }

    public final void g() {
        if (this.x0) {
            return;
        }
        this.x0 = true;
        vna.f(false);
        vna vnaVar = this.l0;
        if (vnaVar != null) {
            vnaVar.b(this.I);
        }
        super.dismiss();
        jq7.f(this.c).n(this, jq7.A3);
    }

    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        if (this.F0 == null || this.G0 == null) {
            return;
        }
        float f5 = (f + f3) / 2.0f;
        float f6 = (f2 + f4) / 2.0f;
        float M = pm.M(28.0f) + this.F0.c;
        float M2 = pm.M(32.0f);
        RectF rectF = pm.P;
        float f7 = M / 2.0f;
        float f8 = f5 - f7;
        float f9 = M2 / 2.0f;
        rectF.set(f8, f6 - f9, f5 + f7, f6 + f9);
        canvas.save();
        canvas.drawRoundRect(rectF, f9, f9, this.G0);
        this.F0.c(f8 + pm.M(14.0f), f6, 1.0f, -1, canvas);
        canvas.restore();
    }

    public final long i() {
        n57 messageObject;
        if (this.t0 || this.h0 == null) {
            return 0L;
        }
        if (this.o0 != null) {
            this.t0 = true;
            return this.L;
        }
        nb2 nb2Var = this.T;
        if (nb2Var == null || (messageObject = nb2Var.getMessageObject()) == null) {
            return 0L;
        }
        a9c a9cVar = messageObject.k;
        if ((a9cVar.flags2 & 4) == 0) {
            return 0L;
        }
        this.t0 = true;
        return a9cVar.effect;
    }

    @Override // android.app.Dialog
    public final boolean isShowing() {
        return !this.x0;
    }

    public final i57 j(n57 n57Var) {
        if (n57Var.h1() == 0) {
            return null;
        }
        i57 i57Var = (i57) this.S.f(n57Var.h1());
        if (i57Var == null || (i57Var.d.size() > 1 && i57Var.e(n57Var) != null)) {
            return i57Var;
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
        qv qvVar;
        d77 d77Var = this.N;
        if (d77Var == null || d77Var.getAdapter() == null || (qvVar = this.P) == null) {
            return;
        }
        int b = d77Var.getAdapter().b();
        qvVar.h1(z ? b > 10 ? b % 10 : 0 : b - 1, pm.M(12.0f), z);
        this.D0 = z;
    }

    public final void o(boolean z, float f) {
        xy xyVar = this.q0;
        if (xyVar != null) {
            jwf jwfVar = (jwf) xyVar.d;
            jwfVar.O3 = z;
            jwfVar.invalidate();
        } else {
            oy1 oy1Var = this.Z;
            if (oy1Var != null) {
                if (z) {
                    f = 0.0f;
                }
                oy1Var.setAlpha(f);
            }
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        if (this.e0) {
            pm.x1(getCurrentFocus());
            this.e0 = false;
            return;
        }
        a77 a77Var = this.h0;
        if (a77Var == null || a77Var.getReactionsWindow() == null) {
            this.t0 = true;
            super.onBackPressed();
        } else {
            if (this.h0.getReactionsWindow().D) {
                return;
            }
            this.h0.getReactionsWindow().d();
        }
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        x67 x67Var = this.I;
        setContentView(x67Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = jq7.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 16;
        attributes.flags = i | (-1945959040);
        window.setAttributes(attributes);
        x67Var.setSystemUiVisibility(256);
        pm.o3(x67Var, !eve.I.o());
    }

    public final void p(long j) {
        sfb b1;
        this.L = j;
        boolean i = this.S.i();
        ArrayList arrayList = this.Q;
        int size = (i || arrayList.size() < 10) ? 0 : arrayList.size() % 10;
        n57 n57Var = (size < 0 || size >= arrayList.size()) ? null : (n57) arrayList.get(size);
        if (n57Var != null) {
            a9c a9cVar = n57Var.k;
            a9cVar.flags2 |= 4;
            a9cVar.effect = j;
        }
        if (this.h0 == null || (b1 = rd7.w1(this.c).b1(j)) == null) {
            return;
        }
        this.h0.setSelectedReactionAnimated(a69.d(b1));
    }

    public final void q(uv5 uv5Var) {
        int i = eve.y8;
        ave aveVar = this.b;
        uv5Var.W(eve.q1(0.06f, eve.u0(i, aveVar)));
        uv5Var.T(this.n0, n3h.k(aveVar), false);
        ViewGroup viewGroup = uv5Var.H;
        this.c0 = viewGroup;
        this.J.addView(viewGroup, f2i.c(-2.0f, -2));
    }

    public final void r(ArrayList arrayList) {
        xj6 xj6Var;
        nb2 nb2Var;
        int i;
        int i2;
        nb2 nb2Var2;
        ArrayList arrayList2;
        i57 i57Var;
        int i3 = 0;
        while (true) {
            int size = arrayList.size();
            xj6Var = this.S;
            if (i3 >= size) {
                break;
            }
            n57 n57Var = (n57) arrayList.get(i3);
            if (n57Var.L2()) {
                i57 i57Var2 = (i57) xj6Var.f(n57Var.i1());
                if (i57Var2 == null) {
                    i57Var2 = new i57();
                    i57Var2.n = false;
                    long h1 = n57Var.h1();
                    i57Var2.a = h1;
                    xj6Var.k(h1, i57Var2);
                }
                ArrayList arrayList3 = i57Var2.d;
                if (i57Var2.e(n57Var) == null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= arrayList3.size()) {
                            arrayList3.add(n57Var);
                            break;
                        } else if (((n57) arrayList3.get(i4)).j1() != n57Var.j1()) {
                            i4++;
                        }
                    }
                }
            } else if (n57Var.i1() != 0) {
                n57Var.k.grouped_id = 0L;
                n57Var.e = 0L;
            }
            i3++;
        }
        for (int i5 = 0; i5 < xj6Var.m(); i5++) {
            ((i57) xj6Var.n(i5)).a();
        }
        ArrayList arrayList4 = this.Q;
        arrayList4.addAll(arrayList);
        int i6 = 0;
        while (i6 < arrayList4.size()) {
            int i7 = this.R;
            n57 n57Var2 = (n57) arrayList4.get(i6);
            if (getContext() == null) {
                i = i6;
                i2 = 0;
            } else {
                nb2 nb2Var3 = this.E0;
                if (nb2Var3 == null) {
                    nb2 nb2Var4 = new nb2(getContext(), this.c, true, null, this.b);
                    this.E0 = nb2Var4;
                    nb2Var = nb2Var4;
                } else {
                    nb2Var = nb2Var3;
                }
                nb2Var.l6 = false;
                nb2Var.n6 = false;
                nb2Var.o6 = false;
                nb2Var.p6 = false;
                nb2Var.q6 = false;
                i57 i57Var3 = (i57) xj6Var.f(n57Var2.h1());
                bb2 bb2Var = nb2Var.X0;
                bb2Var.s0 = true;
                bb2 bb2Var2 = nb2Var.I7;
                bb2Var2.s0 = true;
                ImageReceiver imageReceiver = nb2Var.b8;
                imageReceiver.s0 = true;
                ImageReceiver imageReceiver2 = nb2Var.N7;
                imageReceiver2.s0 = true;
                if (i57Var3 != null) {
                    ArrayList arrayList5 = i57Var3.d;
                    if (arrayList5.size() != 1) {
                        if (arrayList5.size() != i57Var3.f.size()) {
                            i57Var3.a();
                        }
                        nb2Var.we = 0;
                        int i8 = 0;
                        i2 = 0;
                        while (i8 < arrayList5.size()) {
                            n57 n57Var3 = (n57) arrayList5.get(i8);
                            f57 e = i57Var3.e(n57Var3);
                            if (e == null || (e.l & 4) == 0) {
                                i57 i57Var4 = i57Var3;
                                nb2Var2 = nb2Var;
                                arrayList2 = arrayList5;
                                i57Var = i57Var4;
                            } else {
                                nb2 nb2Var5 = nb2Var;
                                arrayList2 = arrayList5;
                                i57Var = i57Var3;
                                nb2Var5.N3(n57Var3, i57Var, false, false, false, false);
                                nb2Var2 = nb2Var5;
                                i2 += nb2Var2.j7;
                            }
                            i8++;
                            i57 i57Var5 = i57Var;
                            arrayList5 = arrayList2;
                            nb2Var = nb2Var2;
                            i57Var3 = i57Var5;
                        }
                        i = i6;
                    }
                }
                i = i6;
                nb2Var.N3(n57Var2, i57Var3, false, false, false, false);
                bb2Var.s0 = false;
                bb2Var2.s0 = false;
                imageReceiver.s0 = false;
                imageReceiver2.s0 = false;
                nb2Var.n4();
                i2 = nb2Var.j7;
            }
            this.R = Math.max(i7, i2);
            i6 = i + 1;
        }
        d77 d77Var = this.N;
        d77Var.getAdapter().f();
        int b = d77Var.getAdapter().b();
        this.P.h1(b > 10 ? b % 10 : 0, pm.M(12.0f), true);
    }

    public final oy1 s(oy1 oy1Var, boolean z, View.OnClickListener onClickListener) {
        this.Z = oy1Var;
        z67 z67Var = new z67(this, getContext(), oy1Var.d, this.b, oy1Var, z);
        this.a0 = z67Var;
        z67Var.setScaleX(this.Z.getScaleX());
        this.a0.setScaleY(this.Z.getScaleY());
        oy1 oy1Var2 = this.Z;
        z67 z67Var2 = this.a0;
        z67Var2.K = oy1Var2.K;
        z67Var2.w0 = oy1Var2.w0;
        z67Var2.i0.t(oy1Var2.i0.i, false, true);
        z67Var2.j0 = oy1Var2.j0;
        z67Var2.setEmoji(oy1Var2.n.f[0]);
        z67Var2.i(oy1Var2.x, oy1Var2.w, true);
        z67Var2.V.f(true, oy1Var2.V.c);
        z67Var2.I.f(true, oy1Var2.I.c);
        int i = oy1Var2.O;
        int i2 = oy1Var2.P;
        z67Var2.O = i;
        z67Var2.P = i2;
        float f = oy1Var2.S;
        float f2 = oy1Var2.T;
        z67Var2.S = f;
        z67Var2.T = f2;
        this.a0.V.f(true, oy1Var.V.c);
        this.a0.setOnClickListener(onClickListener);
        this.J.addView(this.a0, new ViewGroup.LayoutParams(oy1Var.getWidth(), oy1Var.getHeight()));
        oy1 oy1Var3 = this.Z;
        oy1Var.getHeight();
        this.b0 = oy1Var3.m();
        b(this.u0);
        return this.a0;
    }

    @Override // android.app.Dialog
    public final void show() {
        if (pm.O1(getContext())) {
            vna.f(true);
            super.show();
            final float alpha = this.Z.getAlpha();
            o(true, alpha);
            fu9.d(new qjf() { // from class: v67
                @Override // qjf
                public final void a(Object obj, Object obj2) {
                    h77 h77Var = h77.this;
                    h77Var.o(false, alpha);
                    h77Var.e = (Bitmap) obj;
                    Paint paint = new Paint(1);
                    h77Var.h = paint;
                    Bitmap bitmap = h77Var.e;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                    h77Var.f = bitmapShader;
                    paint.setShader(bitmapShader);
                    h77Var.n = new Matrix();
                    j25 j25Var = h77Var.m0;
                    j25Var.b((Bitmap) obj2);
                    mm0.d(j25Var, h77Var.I);
                    ViewGroup viewGroup = h77Var.c0;
                    if (viewGroup != null) {
                        viewGroup.invalidate();
                    }
                }
            });
            x67 x67Var = this.K;
            if (x67Var != null) {
                x67Var.bringToFront();
            }
            c(null, true);
        }
    }

    public final void t(long j) {
        a9c a9cVar;
        fec fecVar;
        this.F0 = j > 0 ? new tre(oxa.j1(false, md6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, pm.o()) : null;
        if (this.G0 == null) {
            Paint paint = new Paint(1);
            this.G0 = paint;
            paint.setColor(TLObject.FLAG_30);
        }
        this.N.invalidate();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                this.O.f();
                return;
            }
            n57 n57Var = (n57) arrayList.get(i);
            if (n57Var != null && (a9cVar = n57Var.k) != null && (fecVar = a9cVar.media) != null) {
                fecVar.spoiler = j > 0;
            }
            i++;
        }
    }

    public final void u() {
        if (this.i0) {
            return;
        }
        this.j0 = false;
        this.i0 = true;
        this.h0.m(null, null, true);
        this.h0.animate().scaleY(1.0f).scaleX(1.0f).alpha(1.0f).setDuration(420L).setInterpolator(q33.h).start();
        this.h0.p(false);
    }

    public void m(long j) {
    }
}
