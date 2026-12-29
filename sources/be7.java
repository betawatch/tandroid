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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class be7 extends Dialog implements ax7 {
    public float A0;
    public final Rect B0;
    public ValueAnimator C0;
    public boolean D0;
    public pd2 E0;
    public mie F0;
    public Paint G0;
    public float H;
    public final pd7 I;
    public final vd7 J;
    public final pd7 K;
    public long L;
    public an M;
    public final wd7 N;
    public final xm2 O;
    public final kb7 P;
    public final ArrayList Q;
    public int R;
    public final sp6 S;
    public pd2 T;
    public int U;
    public vy1 V;
    public final Paint W;
    public d X;
    public lx1 Y;
    public f02 Z;
    public final Context a;
    public rd7 a0;
    public final ule b;
    public int b0;
    public final int c;
    public ViewGroup c0;
    public ex5 d;
    public final qd7 d0;
    public Bitmap e;
    public boolean e0;
    public BitmapShader f;
    public float f0;
    public FrameLayout g0;
    public Paint h;
    public sd7 h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public final jza l0;
    public final z65 m0;
    public Matrix n;
    public final kn0 n0;
    public RectF o0;
    public tm4 p0;
    public cz q0;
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
    public pd2 y0;
    public float z0;

    public be7(Context context, ule uleVar) {
        super(context, R.style.TransparentDialog);
        int i = t9f.w0;
        this.c = i;
        this.d = ex5.e;
        this.Q = new ArrayList();
        this.S = new sp6();
        final byte b = 1;
        this.W = new Paint(1);
        this.r0 = new int[2];
        this.u0 = new int[2];
        this.v0 = new float[4];
        final byte b2 = 0;
        this.x0 = false;
        this.B0 = new Rect();
        this.a = context;
        this.b = uleVar;
        nm.T(getWindow());
        pd7 pd7Var = new pd7(this, context, b);
        this.I = pd7Var;
        this.l0 = jza.d(1, pd7Var, pd7Var);
        pd7Var.setOnClickListener(new View.OnClickListener(this) { // from class: od7
            public final /* synthetic */ be7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                be7 be7Var = this.b;
                switch (b3) {
                    case 0:
                        be7Var.onBackPressed();
                        break;
                    default:
                        be7Var.onBackPressed();
                        break;
                }
            }
        });
        pd7Var.getViewTreeObserver().addOnGlobalFocusChangeListener(new e92(this, b));
        z65 z65Var = new z65();
        this.m0 = z65Var;
        kn0 kn0Var = new kn0(z65Var, z65Var, z65Var);
        this.n0 = kn0Var;
        kn0Var.h = new tjf(pd7Var);
        kn0Var.i = pd7Var;
        vd7 vd7Var = new vd7(this, context, uleVar);
        this.J = vd7Var;
        vd7Var.setClipToPadding(false);
        pd7Var.addView(vd7Var, euh.e(-1, -1, ex7.D1));
        cf3 cf3Var = new cf3((Object) this, (byte) 24);
        WeakHashMap weakHashMap = cif.a;
        uhf.i(pd7Var, cf3Var);
        wd7 wd7Var = new wd7(this, context, uleVar);
        this.N = wd7Var;
        wd7Var.setOnClickListener(new View.OnClickListener(this) { // from class: od7
            public final /* synthetic */ be7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                be7 be7Var = this.b;
                switch (b3) {
                    case 0:
                        be7Var.onBackPressed();
                        break;
                    default:
                        be7Var.onBackPressed();
                        break;
                }
            }
        });
        wd7Var.setOnItemClickListener(new el4(this, (byte) 14));
        wd7Var.setOnScrollListener(new xd7(this, b2));
        wd7Var.setItemAnimator(new zd7(null, wd7Var, uleVar));
        kb7 kb7Var = new kb7(this, (byte) 2);
        this.P = kb7Var;
        kb7Var.O = new ts0(this, (byte) 12);
        wd7Var.setLayoutManager(kb7Var);
        wd7Var.i(new uj3((byte) 10));
        xm2 xm2Var = new xm2(this, context, uleVar, b);
        this.O = xm2Var;
        wd7Var.setAdapter(xm2Var);
        wd7Var.setVerticalScrollBarEnabled(false);
        wd7Var.setOverScrollMode(2);
        vd7Var.addView(wd7Var, euh.c(-2.0f, -1));
        pd7 pd7Var2 = new pd7(this, context, b2);
        this.K = pd7Var2;
        pd7Var.addView(pd7Var2, euh.c(-1.0f, -1));
        this.d0 = new qd7(this, pd7Var2, i);
    }

    public final void a(e eVar) {
        y63 y63Var;
        if (this.h0 != null || eVar == null) {
            return;
        }
        int i = this.c;
        mk7.w1(i).G0();
        FrameLayout frameLayout = new FrameLayout(this.a);
        this.g0 = frameLayout;
        frameLayout.setClipChildren(false);
        this.g0.setClipToPadding(false);
        this.g0.setPadding(0, 0, 0, nm.M(24.0f));
        sd7 sd7Var = new sd7(5, this.c, this.b, getContext(), null);
        this.h0 = sd7Var;
        sd7Var.setClipChildren(false);
        this.h0.setClipToPadding(false);
        this.h0.setPadding(nm.M(4.0f), nm.M(22.0f), nm.M(4.0f), nm.M(22.0f));
        this.h0.setDelegate(new td7(this, eVar));
        this.h0.setTop(false);
        this.h0.setClipChildren(false);
        this.h0.setClipToPadding(false);
        this.h0.setVisibility(0);
        this.h0.setHint(fj6.M0(2131754436, null));
        this.h0.setBubbleOffset(nm.M(-25.0f));
        this.h0.setMiniBubblesOffset(nm.M(2.0f));
        this.J.addView(this.g0, euh.d(-2, 300.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        this.g0.addView(this.h0, euh.d(-1, 116.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        this.h0.setScaleY(0.4f);
        this.h0.setScaleX(0.4f);
        this.h0.setAlpha(0.0f);
        wcd wcdVar = mk7.w1(i).f5;
        if (wcdVar == null || wcdVar.effects.isEmpty()) {
            ex7.f(i).b(this, ex7.A3);
        } else {
            u();
        }
        sd7 sd7Var2 = this.h0;
        if (sd7Var2 != null && !sd7Var2.k1) {
            sd7Var2.k1 = true;
            sd7Var2.l1 = true;
            c73 c73Var = sd7Var2.B0;
            if (c73Var != null && (y63Var = c73Var.m) != null && !y63Var.P1) {
                y63Var.P1 = true;
                y63Var.Q1 = true;
                oaa oaaVar = y63Var.l0;
                if (oaaVar != null) {
                    oaaVar.invalidate();
                }
                eaa eaaVar = y63Var.m0;
                if (eaaVar != null) {
                    eaaVar.invalidate();
                }
            }
        }
        new o46(this.I, false, new mc7(this, (byte) 1));
    }

    public final void b(int[] iArr) {
        cz czVar = this.q0;
        if (czVar == null) {
            this.Z.getLocationOnScreen(iArr);
            iArr[0] = oq1.h(6.0f, this.Z.getWidth() - this.Z.l(), iArr[0]);
            return;
        }
        int[] iArr2 = (int[]) czVar.c;
        iof iofVar = (iof) czVar.d;
        if (!czVar.b || (!iofVar.O3 && iofVar.isAttachedToWindow() && !iofVar.V1.isEmpty())) {
            int[] iArr3 = iofVar.P3;
            RectF rectF = iofVar.V1;
            iofVar.getLocationOnScreen(iArr3);
            iArr2[0] = (int) (rectF.centerX() + iArr3[0]);
            iArr2[1] = (int) (rectF.centerY() + iArr3[1]);
            czVar.b = true;
        }
        int i = iArr2[0];
        int[] iArr4 = this.r0;
        iArr4[0] = i;
        iArr4[1] = iArr2[1];
        iArr[0] = nm.M(22.0f) + ((i - this.Z.l()) - nm.M(6.0f));
        iArr[1] = nm.M(22.0f) + (iArr4[1] - this.Z.getHeight());
    }

    public final void c(Runnable runnable, boolean z) {
        sd7 sd7Var;
        ViewGroup viewGroup;
        ValueAnimator valueAnimator = this.C0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        boolean z2 = z && (viewGroup = this.c0) != null && (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout);
        if (z2) {
            m8.i((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c0);
        }
        if (!z && (sd7Var = this.h0) != null && this.i0) {
            sd7Var.b();
            if (this.h0.getReactionsWindow() != null && this.h0.getReactionsWindow().a != null) {
                this.h0.getReactionsWindow().a.animate().alpha(0.0f).setDuration(180L).start();
            }
            this.h0.animate().alpha(0.01f).translationY(-nm.M(12.0f)).scaleX(0.6f).scaleY(0.6f).setDuration(180L).start();
        }
        this.w = true;
        this.s = !z;
        this.N.invalidate();
        this.x = true;
        this.y = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.H, z ? 1.0f : 0.0f);
        this.C0 = ofFloat;
        ofFloat.addUpdateListener(new e40(this, z2, (byte) 6));
        this.C0.addListener(new w5(this, z, z2, runnable));
        this.C0.setInterpolator(i63.h);
        this.C0.setDuration(350L);
        this.C0.start();
    }

    public final void d(dc7 dc7Var) {
        xb7 j = j(dc7Var);
        if (j == null) {
            e(dc7Var);
            return;
        }
        j.a();
        ArrayList arrayList = j.d;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            e((dc7) obj);
        }
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wcd wcdVar;
        if (i != ex7.A3 || (wcdVar = mk7.w1(this.c).f5) == null || wcdVar.effects.isEmpty()) {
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
        rd7 rd7Var = this.a0;
        if (rd7Var != null) {
            rd7Var.invalidate();
        }
        f02 f02Var = this.Z;
        if (f02Var != null) {
            f02Var.invalidate();
        }
        c(new ld7(this, (byte) 2), false);
        this.I.invalidate();
        ex7.f(this.c).n(this, ex7.A3);
    }

    public final void e(dc7 dc7Var) {
        pd2 pd2Var;
        wd7 wd7Var = this.N;
        if (wd7Var == null) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= wd7Var.getChildCount()) {
                pd2Var = null;
                break;
            }
            View childAt = wd7Var.getChildAt(i2);
            if (childAt instanceof pd2) {
                pd2Var = (pd2) childAt;
                if (pd2Var.getMessageObject() == dc7Var) {
                    break;
                }
            }
            i2++;
        }
        pd2 pd2Var2 = pd2Var;
        int i3 = -1;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) == dc7Var) {
                i3 = (arrayList.size() - 1) - i;
            }
            i++;
        }
        if (pd2Var2 == null) {
            wd7Var.getAdapter().g(i3);
            return;
        }
        dc7Var.M1 = true;
        pd2Var2.O3(dc7Var, pd2Var2.getCurrentMessagesGroup(), pd2Var2.X2(), pd2Var2.Y2(), pd2Var2.O2());
        wd7Var.getAdapter().g(i3);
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
        jza.f(false);
        jza jzaVar = this.l0;
        if (jzaVar != null) {
            jzaVar.b(this.I);
        }
        super.dismiss();
        ex7.f(this.c).n(this, ex7.A3);
    }

    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        if (this.F0 == null || this.G0 == null) {
            return;
        }
        float f5 = (f + f3) / 2.0f;
        float f6 = (f2 + f4) / 2.0f;
        float M = nm.M(28.0f) + this.F0.c;
        float M2 = nm.M(32.0f);
        RectF rectF = nm.P;
        float f7 = M / 2.0f;
        float f8 = f5 - f7;
        float f9 = M2 / 2.0f;
        rectF.set(f8, f6 - f9, f5 + f7, f6 + f9);
        canvas.save();
        canvas.drawRoundRect(rectF, f9, f9, this.G0);
        this.F0.c(f8 + nm.M(14.0f), f6, 1.0f, -1, canvas);
        canvas.restore();
    }

    public final long i() {
        dc7 messageObject;
        if (this.t0 || this.h0 == null) {
            return 0L;
        }
        if (this.o0 != null) {
            this.t0 = true;
            return this.L;
        }
        pd2 pd2Var = this.T;
        if (pd2Var == null || (messageObject = pd2Var.getMessageObject()) == null) {
            return 0L;
        }
        TLRPC.Message message = messageObject.k;
        if ((message.flags2 & 4) == 0) {
            return 0L;
        }
        this.t0 = true;
        return message.effect;
    }

    @Override // android.app.Dialog
    public final boolean isShowing() {
        return !this.x0;
    }

    public final xb7 j(dc7 dc7Var) {
        if (dc7Var.h1() == 0) {
            return null;
        }
        xb7 xb7Var = (xb7) this.S.f(dc7Var.h1());
        if (xb7Var == null || (xb7Var.d.size() > 1 && xb7Var.e(dc7Var) != null)) {
            return xb7Var;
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
        kb7 kb7Var;
        wd7 wd7Var = this.N;
        if (wd7Var == null || wd7Var.getAdapter() == null || (kb7Var = this.P) == null) {
            return;
        }
        int b = wd7Var.getAdapter().b();
        kb7Var.h1(z ? b > 10 ? b % 10 : 0 : b - 1, nm.M(12.0f), z);
        this.D0 = z;
    }

    public final void o(boolean z, float f) {
        cz czVar = this.q0;
        if (czVar != null) {
            iof iofVar = (iof) czVar.d;
            iofVar.O3 = z;
            iofVar.invalidate();
        } else {
            f02 f02Var = this.Z;
            if (f02Var != null) {
                if (z) {
                    f = 0.0f;
                }
                f02Var.setAlpha(f);
            }
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        if (this.e0) {
            nm.x1(getCurrentFocus());
            this.e0 = false;
            return;
        }
        sd7 sd7Var = this.h0;
        if (sd7Var == null || sd7Var.getReactionsWindow() == null) {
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
        pd7 pd7Var = this.I;
        setContentView(pd7Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = ex7.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 16;
        attributes.flags = i | (-1945959040);
        window.setAttributes(attributes);
        pd7Var.setSystemUiVisibility(256);
        nm.o3(pd7Var, !yle.I.o());
    }

    public final void p(long j) {
        ksb b1;
        this.L = j;
        boolean i = this.S.i();
        ArrayList arrayList = this.Q;
        int size = (i || arrayList.size() < 10) ? 0 : arrayList.size() % 10;
        dc7 dc7Var = (size < 0 || size >= arrayList.size()) ? null : (dc7) arrayList.get(size);
        if (dc7Var != null) {
            TLRPC.Message message = dc7Var.k;
            message.flags2 |= 4;
            message.effect = j;
        }
        if (this.h0 == null || (b1 = mk7.w1(this.c).b1(j)) == null) {
            return;
        }
        this.h0.setSelectedReactionAnimated(af9.d(b1));
    }

    public final void q(h16 h16Var) {
        int i = yle.y8;
        ule uleVar = this.b;
        h16Var.W(yle.q1(0.06f, yle.u0(i, uleVar)));
        h16Var.T(this.n0, awg.k(uleVar), false);
        ViewGroup viewGroup = h16Var.H;
        this.c0 = viewGroup;
        this.J.addView(viewGroup, euh.c(-2.0f, -2));
    }

    public final void r(ArrayList arrayList) {
        sp6 sp6Var;
        pd2 pd2Var;
        int i;
        int i2;
        pd2 pd2Var2;
        ArrayList arrayList2;
        xb7 xb7Var;
        int i3 = 0;
        while (true) {
            int size = arrayList.size();
            sp6Var = this.S;
            if (i3 >= size) {
                break;
            }
            dc7 dc7Var = (dc7) arrayList.get(i3);
            if (dc7Var.L2()) {
                xb7 xb7Var2 = (xb7) sp6Var.f(dc7Var.i1());
                if (xb7Var2 == null) {
                    xb7Var2 = new xb7();
                    xb7Var2.n = false;
                    long h1 = dc7Var.h1();
                    xb7Var2.a = h1;
                    sp6Var.k(h1, xb7Var2);
                }
                ArrayList arrayList3 = xb7Var2.d;
                if (xb7Var2.e(dc7Var) == null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= arrayList3.size()) {
                            arrayList3.add(dc7Var);
                            break;
                        } else if (((dc7) arrayList3.get(i4)).j1() != dc7Var.j1()) {
                            i4++;
                        }
                    }
                }
            } else if (dc7Var.i1() != 0) {
                dc7Var.k.grouped_id = 0L;
                dc7Var.e = 0L;
            }
            i3++;
        }
        for (int i5 = 0; i5 < sp6Var.m(); i5++) {
            ((xb7) sp6Var.n(i5)).a();
        }
        ArrayList arrayList4 = this.Q;
        arrayList4.addAll(arrayList);
        int i6 = 0;
        while (i6 < arrayList4.size()) {
            int i7 = this.R;
            dc7 dc7Var2 = (dc7) arrayList4.get(i6);
            if (getContext() == null) {
                i = i6;
                i2 = 0;
            } else {
                pd2 pd2Var3 = this.E0;
                if (pd2Var3 == null) {
                    pd2 pd2Var4 = new pd2(getContext(), this.c, true, null, this.b);
                    this.E0 = pd2Var4;
                    pd2Var = pd2Var4;
                } else {
                    pd2Var = pd2Var3;
                }
                pd2Var.l6 = false;
                pd2Var.n6 = false;
                pd2Var.o6 = false;
                pd2Var.p6 = false;
                pd2Var.q6 = false;
                xb7 xb7Var3 = (xb7) sp6Var.f(dc7Var2.h1());
                dd2 dd2Var = pd2Var.X0;
                dd2Var.s0 = true;
                dd2 dd2Var2 = pd2Var.I7;
                dd2Var2.s0 = true;
                ImageReceiver imageReceiver = pd2Var.b8;
                imageReceiver.s0 = true;
                ImageReceiver imageReceiver2 = pd2Var.N7;
                imageReceiver2.s0 = true;
                if (xb7Var3 != null) {
                    ArrayList arrayList5 = xb7Var3.d;
                    if (arrayList5.size() != 1) {
                        if (arrayList5.size() != xb7Var3.f.size()) {
                            xb7Var3.a();
                        }
                        pd2Var.we = 0;
                        int i8 = 0;
                        i2 = 0;
                        while (i8 < arrayList5.size()) {
                            dc7 dc7Var3 = (dc7) arrayList5.get(i8);
                            ub7 e = xb7Var3.e(dc7Var3);
                            if (e == null || (e.l & 4) == 0) {
                                xb7 xb7Var4 = xb7Var3;
                                pd2Var2 = pd2Var;
                                arrayList2 = arrayList5;
                                xb7Var = xb7Var4;
                            } else {
                                pd2 pd2Var5 = pd2Var;
                                arrayList2 = arrayList5;
                                xb7Var = xb7Var3;
                                pd2Var5.N3(dc7Var3, xb7Var, false, false, false, false);
                                pd2Var2 = pd2Var5;
                                i2 += pd2Var2.j7;
                            }
                            i8++;
                            xb7 xb7Var5 = xb7Var;
                            arrayList5 = arrayList2;
                            pd2Var = pd2Var2;
                            xb7Var3 = xb7Var5;
                        }
                        i = i6;
                    }
                }
                i = i6;
                pd2Var.N3(dc7Var2, xb7Var3, false, false, false, false);
                dd2Var.s0 = false;
                dd2Var2.s0 = false;
                imageReceiver.s0 = false;
                imageReceiver2.s0 = false;
                pd2Var.n4();
                i2 = pd2Var.j7;
            }
            this.R = Math.max(i7, i2);
            i6 = i + 1;
        }
        wd7 wd7Var = this.N;
        wd7Var.getAdapter().f();
        int b = wd7Var.getAdapter().b();
        this.P.h1(b > 10 ? b % 10 : 0, nm.M(12.0f), true);
    }

    public final f02 s(f02 f02Var, boolean z, View.OnClickListener onClickListener) {
        this.Z = f02Var;
        rd7 rd7Var = new rd7(this, getContext(), f02Var.d, this.b, f02Var, z);
        this.a0 = rd7Var;
        rd7Var.setScaleX(this.Z.getScaleX());
        this.a0.setScaleY(this.Z.getScaleY());
        f02 f02Var2 = this.Z;
        rd7 rd7Var2 = this.a0;
        rd7Var2.K = f02Var2.K;
        rd7Var2.w0 = f02Var2.w0;
        rd7Var2.i0.t(f02Var2.i0.i, false, true);
        rd7Var2.j0 = f02Var2.j0;
        rd7Var2.setEmoji(f02Var2.n.f[0]);
        rd7Var2.i(f02Var2.x, f02Var2.w, true);
        rd7Var2.V.f(true, f02Var2.V.c);
        rd7Var2.I.f(true, f02Var2.I.c);
        int i = f02Var2.O;
        int i2 = f02Var2.P;
        rd7Var2.O = i;
        rd7Var2.P = i2;
        float f = f02Var2.S;
        float f2 = f02Var2.T;
        rd7Var2.S = f;
        rd7Var2.T = f2;
        this.a0.V.f(true, f02Var.V.c);
        this.a0.setOnClickListener(onClickListener);
        this.J.addView(this.a0, new ViewGroup.LayoutParams(f02Var.getWidth(), f02Var.getHeight()));
        f02 f02Var3 = this.Z;
        f02Var.getHeight();
        this.b0 = f02Var3.m();
        b(this.u0);
        return this.a0;
    }

    @Override // android.app.Dialog
    public final void show() {
        if (nm.O1(getContext())) {
            jza.f(true);
            super.show();
            final float alpha = this.Z.getAlpha();
            o(true, alpha);
            l4a.d(new nbf() { // from class: nd7
                @Override // nbf
                public final void a(Object obj, Object obj2) {
                    be7 be7Var = be7.this;
                    be7Var.o(false, alpha);
                    be7Var.e = (Bitmap) obj;
                    Paint paint = new Paint(1);
                    be7Var.h = paint;
                    Bitmap bitmap = be7Var.e;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                    be7Var.f = bitmapShader;
                    paint.setShader(bitmapShader);
                    be7Var.n = new Matrix();
                    z65 z65Var = be7Var.m0;
                    z65Var.b((Bitmap) obj2);
                    vm0.d(z65Var, be7Var.I);
                    ViewGroup viewGroup = be7Var.c0;
                    if (viewGroup != null) {
                        viewGroup.invalidate();
                    }
                }
            });
            pd7 pd7Var = this.K;
            if (pd7Var != null) {
                pd7Var.bringToFront();
            }
            c(null, true);
        }
    }

    public final void t(long j) {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        this.F0 = j > 0 ? new mie(l9b.j1(false, fj6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, nm.o()) : null;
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
            dc7 dc7Var = (dc7) arrayList.get(i);
            if (dc7Var != null && (message = dc7Var.k) != null && (messageMedia = message.media) != null) {
                messageMedia.spoiler = j > 0;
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
        this.h0.animate().scaleY(1.0f).scaleX(1.0f).alpha(1.0f).setDuration(420L).setInterpolator(i63.h).start();
        this.h0.p(false);
    }

    public void m(long j) {
    }
}
