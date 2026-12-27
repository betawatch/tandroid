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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class hj7 extends Dialog implements m28 {
    public float A0;
    public final Rect B0;
    public ValueAnimator C0;
    public boolean D0;
    public vf2 E0;
    public vmd F0;
    public Paint G0;
    public float H;
    public final wi7 I;
    public final cj7 J;
    public final wi7 K;
    public long L;
    public nn M;
    public final dj7 N;
    public final kp2 O;
    public final og7 P;
    public final ArrayList Q;
    public int R;
    public final dv6 S;
    public vf2 T;
    public int U;
    public o02 V;
    public final Paint W;
    public d X;
    public ez1 Y;
    public y12 Z;
    public final Context a;
    public yi7 a0;
    public final bqd b;
    public int b0;
    public final int c;
    public ViewGroup c0;
    public r26 d;
    public final xi7 d0;
    public Bitmap e;
    public boolean e0;
    public BitmapShader f;
    public float f0;
    public FrameLayout g0;
    public Paint h;
    public zi7 h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public final r7b l0;
    public final za5 m0;
    public Matrix n;
    public final go0 n0;
    public RectF o0;
    public lq4 p0;
    public rz q0;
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
    public vf2 y0;
    public float z0;

    public hj7(Context context, bqd bqdVar) {
        super(context, R.style.TransparentDialog);
        int i = aee.w0;
        this.c = i;
        this.d = r26.e;
        this.Q = new ArrayList();
        this.S = new dv6();
        final byte b = 1;
        this.W = new Paint(1);
        this.r0 = new int[2];
        this.u0 = new int[2];
        this.v0 = new float[4];
        final byte b2 = 0;
        this.x0 = false;
        this.B0 = new Rect();
        this.a = context;
        this.b = bqdVar;
        an.T(getWindow());
        wi7 wi7Var = new wi7(this, context, b);
        this.I = wi7Var;
        this.l0 = r7b.d(1, wi7Var, wi7Var);
        wi7Var.setOnClickListener(new View.OnClickListener(this) { // from class: vi7
            public final /* synthetic */ hj7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                hj7 hj7Var = this.b;
                switch (b3) {
                    case 0:
                        hj7Var.onBackPressed();
                        break;
                    default:
                        hj7Var.onBackPressed();
                        break;
                }
            }
        });
        wi7Var.getViewTreeObserver().addOnGlobalFocusChangeListener(new cb2(this, b));
        za5 za5Var = new za5();
        this.m0 = za5Var;
        go0 go0Var = new go0(za5Var, za5Var, za5Var);
        this.n0 = go0Var;
        go0Var.h = new tne(wi7Var);
        go0Var.i = wi7Var;
        cj7 cj7Var = new cj7(this, context, bqdVar);
        this.J = cj7Var;
        cj7Var.setClipToPadding(false);
        wi7Var.addView(cj7Var, hyg.e(-1, -1, q28.D1));
        gk3 gk3Var = new gk3((Object) this, (byte) 25);
        WeakHashMap weakHashMap = dme.a;
        vle.i(wi7Var, gk3Var);
        dj7 dj7Var = new dj7(this, context, bqdVar);
        this.N = dj7Var;
        dj7Var.setOnClickListener(new View.OnClickListener(this) { // from class: vi7
            public final /* synthetic */ hj7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                hj7 hj7Var = this.b;
                switch (b3) {
                    case 0:
                        hj7Var.onBackPressed();
                        break;
                    default:
                        hj7Var.onBackPressed();
                        break;
                }
            }
        });
        dj7Var.setOnItemClickListener(new to4(this, (byte) 14));
        dj7Var.setOnScrollListener(new ss2(this, (byte) 29));
        dj7Var.setItemAnimator(new fj7(null, dj7Var, bqdVar));
        og7 og7Var = new og7(this, (byte) 2);
        this.P = og7Var;
        og7Var.O = new rt0(this, (byte) 11);
        dj7Var.setLayoutManager(og7Var);
        dj7Var.i(new qm3((byte) 9));
        kp2 kp2Var = new kp2(this, context, bqdVar, b);
        this.O = kp2Var;
        dj7Var.setAdapter(kp2Var);
        dj7Var.setVerticalScrollBarEnabled(false);
        dj7Var.setOverScrollMode(2);
        cj7Var.addView(dj7Var, hyg.c(-2.0f, -1));
        wi7 wi7Var2 = new wi7(this, context, b2);
        this.K = wi7Var2;
        wi7Var.addView(wi7Var2, hyg.c(-1.0f, -1));
        this.d0 = new xi7(this, wi7Var2, i);
    }

    public final void a(e eVar) {
        s93 s93Var;
        if (this.h0 != null || eVar == null) {
            return;
        }
        int i = this.c;
        wp7.w1(i).G0();
        FrameLayout frameLayout = new FrameLayout(this.a);
        this.g0 = frameLayout;
        frameLayout.setClipChildren(false);
        this.g0.setClipToPadding(false);
        this.g0.setPadding(0, 0, 0, an.M(24.0f));
        zi7 zi7Var = new zi7(5, this.c, this.b, getContext(), null);
        this.h0 = zi7Var;
        zi7Var.setClipChildren(false);
        this.h0.setClipToPadding(false);
        this.h0.setPadding(an.M(4.0f), an.M(22.0f), an.M(4.0f), an.M(22.0f));
        this.h0.setDelegate(new aj7(this, eVar));
        this.h0.setTop(false);
        this.h0.setClipChildren(false);
        this.h0.setClipToPadding(false);
        this.h0.setVisibility(0);
        this.h0.setHint(oo6.M0(2131754436, null));
        this.h0.setBubbleOffset(an.M(-25.0f));
        this.h0.setMiniBubblesOffset(an.M(2.0f));
        this.J.addView(this.g0, hyg.d(-2, 300.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        this.g0.addView(this.h0, hyg.d(-1, 116.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        this.h0.setScaleY(0.4f);
        this.h0.setScaleX(0.4f);
        this.h0.setAlpha(0.0f);
        TLRPC.messages_AvailableEffects messages_availableeffects = wp7.w1(i).f5;
        if (messages_availableeffects == null || messages_availableeffects.effects.isEmpty()) {
            q28.f(i).b(this, q28.A3);
        } else {
            u();
        }
        zi7 zi7Var2 = this.h0;
        byte b = 1;
        if (zi7Var2 != null && !zi7Var2.k1) {
            zi7Var2.k1 = true;
            zi7Var2.l1 = true;
            w93 w93Var = zi7Var2.B0;
            if (w93Var != null && (s93Var = w93Var.m) != null && !s93Var.P1) {
                s93Var.P1 = true;
                s93Var.Q1 = true;
                nha nhaVar = s93Var.l0;
                if (nhaVar != null) {
                    nhaVar.invalidate();
                }
                dha dhaVar = s93Var.m0;
                if (dhaVar != null) {
                    dhaVar.invalidate();
                }
            }
        }
        new ia6(this.I, false, new sh7(this, b));
    }

    public final void b(int[] iArr) {
        rz rzVar = this.q0;
        if (rzVar == null) {
            this.Z.getLocationOnScreen(iArr);
            iArr[0] = wr1.h(6.0f, this.Z.getWidth() - this.Z.l(), iArr[0]);
            return;
        }
        int[] iArr2 = (int[]) rzVar.c;
        mse mseVar = (mse) rzVar.d;
        if (!rzVar.b || (!mseVar.O3 && mseVar.isAttachedToWindow() && !mseVar.V1.isEmpty())) {
            int[] iArr3 = mseVar.P3;
            RectF rectF = mseVar.V1;
            mseVar.getLocationOnScreen(iArr3);
            iArr2[0] = (int) (rectF.centerX() + iArr3[0]);
            iArr2[1] = (int) (rectF.centerY() + iArr3[1]);
            rzVar.b = true;
        }
        int i = iArr2[0];
        int[] iArr4 = this.r0;
        iArr4[0] = i;
        iArr4[1] = iArr2[1];
        iArr[0] = an.M(22.0f) + ((i - this.Z.l()) - an.M(6.0f));
        iArr[1] = an.M(22.0f) + (iArr4[1] - this.Z.getHeight());
    }

    public final void c(Runnable runnable, boolean z) {
        zi7 zi7Var;
        ViewGroup viewGroup;
        ValueAnimator valueAnimator = this.C0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        boolean z2 = z && (viewGroup = this.c0) != null && (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout);
        if (z2) {
            o8.i((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c0);
        }
        if (!z && (zi7Var = this.h0) != null && this.i0) {
            zi7Var.b();
            if (this.h0.getReactionsWindow() != null && this.h0.getReactionsWindow().a != null) {
                this.h0.getReactionsWindow().a.animate().alpha(0.0f).setDuration(180L).start();
            }
            this.h0.animate().alpha(0.01f).translationY(-an.M(12.0f)).scaleX(0.6f).scaleY(0.6f).setDuration(180L).start();
        }
        this.w = true;
        this.s = !z;
        this.N.invalidate();
        this.x = true;
        this.y = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.H, z ? 1.0f : 0.0f);
        this.C0 = ofFloat;
        ofFloat.addUpdateListener(new t40((byte) 6, this, z2));
        this.C0.addListener(new x5(this, z, z2, runnable));
        this.C0.setInterpolator(c93.h);
        this.C0.setDuration(350L);
        this.C0.start();
    }

    public final void d(hh7 hh7Var) {
        ch7 j = j(hh7Var);
        if (j == null) {
            e(hh7Var);
            return;
        }
        j.a();
        ArrayList arrayList = j.d;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            e((hh7) obj);
        }
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.messages_AvailableEffects messages_availableeffects;
        if (i != q28.A3 || (messages_availableeffects = wp7.w1(this.c).f5) == null || messages_availableeffects.effects.isEmpty()) {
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
        yi7 yi7Var = this.a0;
        if (yi7Var != null) {
            yi7Var.invalidate();
        }
        y12 y12Var = this.Z;
        if (y12Var != null) {
            y12Var.invalidate();
        }
        c(new si7(this, (byte) 2), false);
        this.I.invalidate();
        q28.f(this.c).n(this, q28.A3);
    }

    public final void e(hh7 hh7Var) {
        vf2 vf2Var;
        dj7 dj7Var = this.N;
        if (dj7Var == null) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= dj7Var.getChildCount()) {
                vf2Var = null;
                break;
            }
            View childAt = dj7Var.getChildAt(i2);
            if (childAt instanceof vf2) {
                vf2Var = (vf2) childAt;
                if (vf2Var.getMessageObject() == hh7Var) {
                    break;
                }
            }
            i2++;
        }
        vf2 vf2Var2 = vf2Var;
        int i3 = -1;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) == hh7Var) {
                i3 = (arrayList.size() - 1) - i;
            }
            i++;
        }
        if (vf2Var2 == null) {
            dj7Var.getAdapter().g(i3);
            return;
        }
        hh7Var.M1 = true;
        vf2Var2.M3(hh7Var, vf2Var2.getCurrentMessagesGroup(), vf2Var2.V2(), vf2Var2.W2(), vf2Var2.M2());
        dj7Var.getAdapter().g(i3);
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
        r7b.f(false);
        r7b r7bVar = this.l0;
        if (r7bVar != null) {
            r7bVar.b(this.I);
        }
        super.dismiss();
        q28.f(this.c).n(this, q28.A3);
    }

    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        if (this.F0 == null || this.G0 == null) {
            return;
        }
        float f5 = (f + f3) / 2.0f;
        float f6 = (f2 + f4) / 2.0f;
        float M = an.M(28.0f) + this.F0.c;
        float M2 = an.M(32.0f);
        RectF rectF = an.P;
        float f7 = M / 2.0f;
        float f8 = f5 - f7;
        float f9 = M2 / 2.0f;
        rectF.set(f8, f6 - f9, f5 + f7, f6 + f9);
        canvas.save();
        canvas.drawRoundRect(rectF, f9, f9, this.G0);
        this.F0.c(f8 + an.M(14.0f), f6, 1.0f, -1, canvas);
        canvas.restore();
    }

    public final long i() {
        hh7 messageObject;
        if (this.t0 || this.h0 == null) {
            return 0L;
        }
        if (this.o0 != null) {
            this.t0 = true;
            return this.L;
        }
        vf2 vf2Var = this.T;
        if (vf2Var == null || (messageObject = vf2Var.getMessageObject()) == null) {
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

    public final ch7 j(hh7 hh7Var) {
        if (hh7Var.g1() == 0) {
            return null;
        }
        ch7 ch7Var = (ch7) this.S.f(hh7Var.g1());
        if (ch7Var == null || (ch7Var.d.size() > 1 && ch7Var.e(hh7Var) != null)) {
            return ch7Var;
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
        og7 og7Var;
        dj7 dj7Var = this.N;
        if (dj7Var == null || dj7Var.getAdapter() == null || (og7Var = this.P) == null) {
            return;
        }
        int b = dj7Var.getAdapter().b();
        og7Var.h1(z ? b > 10 ? b % 10 : 0 : b - 1, an.M(12.0f), z);
        this.D0 = z;
    }

    public final void o(boolean z, float f) {
        rz rzVar = this.q0;
        if (rzVar != null) {
            mse mseVar = (mse) rzVar.d;
            mseVar.O3 = z;
            mseVar.invalidate();
        } else {
            y12 y12Var = this.Z;
            if (y12Var != null) {
                if (z) {
                    f = 0.0f;
                }
                y12Var.setAlpha(f);
            }
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        if (this.e0) {
            an.x1(getCurrentFocus());
            this.e0 = false;
            return;
        }
        zi7 zi7Var = this.h0;
        if (zi7Var == null || zi7Var.getReactionsWindow() == null) {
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
        wi7 wi7Var = this.I;
        setContentView(wi7Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = q28.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 16;
        attributes.flags = i | (-1945959040);
        window.setAttributes(attributes);
        wi7Var.setSystemUiVisibility(256);
        an.o3(wi7Var, !fqd.I.o());
    }

    public final void p(long j) {
        TLRPC.TL_availableEffect b1;
        this.L = j;
        boolean i = this.S.i();
        ArrayList arrayList = this.Q;
        int size = (i || arrayList.size() < 10) ? 0 : arrayList.size() % 10;
        hh7 hh7Var = (size < 0 || size >= arrayList.size()) ? null : (hh7) arrayList.get(size);
        if (hh7Var != null) {
            TLRPC.Message message = hh7Var.k;
            message.flags2 |= 4;
            message.effect = j;
        }
        if (this.h0 == null || (b1 = wp7.w1(this.c).b1(j)) == null) {
            return;
        }
        this.h0.setSelectedReactionAnimated(kl9.e(b1));
    }

    public final void q(w66 w66Var) {
        int i = fqd.y8;
        bqd bqdVar = this.b;
        w66Var.W(fqd.q1(0.06f, fqd.u0(i, bqdVar)));
        w66Var.T(this.n0, d0g.k(bqdVar), false);
        ViewGroup viewGroup = w66Var.H;
        this.c0 = viewGroup;
        this.J.addView(viewGroup, hyg.c(-2.0f, -2));
    }

    public final void r(ArrayList arrayList) {
        dv6 dv6Var;
        vf2 vf2Var;
        int i;
        int i2;
        vf2 vf2Var2;
        ArrayList arrayList2;
        ch7 ch7Var;
        int i3 = 0;
        while (true) {
            int size = arrayList.size();
            dv6Var = this.S;
            if (i3 >= size) {
                break;
            }
            hh7 hh7Var = (hh7) arrayList.get(i3);
            if (hh7Var.J2()) {
                ch7 ch7Var2 = (ch7) dv6Var.f(hh7Var.h1());
                if (ch7Var2 == null) {
                    ch7Var2 = new ch7();
                    ch7Var2.n = false;
                    long g1 = hh7Var.g1();
                    ch7Var2.a = g1;
                    dv6Var.k(g1, ch7Var2);
                }
                ArrayList arrayList3 = ch7Var2.d;
                if (ch7Var2.e(hh7Var) == null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= arrayList3.size()) {
                            arrayList3.add(hh7Var);
                            break;
                        } else if (((hh7) arrayList3.get(i4)).i1() != hh7Var.i1()) {
                            i4++;
                        }
                    }
                }
            } else if (hh7Var.h1() != 0) {
                hh7Var.k.grouped_id = 0L;
                hh7Var.e = 0L;
            }
            i3++;
        }
        for (int i5 = 0; i5 < dv6Var.m(); i5++) {
            ((ch7) dv6Var.n(i5)).a();
        }
        ArrayList arrayList4 = this.Q;
        arrayList4.addAll(arrayList);
        int i6 = 0;
        while (i6 < arrayList4.size()) {
            int i7 = this.R;
            hh7 hh7Var2 = (hh7) arrayList4.get(i6);
            if (getContext() == null) {
                i = i6;
                i2 = 0;
            } else {
                vf2 vf2Var3 = this.E0;
                if (vf2Var3 == null) {
                    vf2 vf2Var4 = new vf2(getContext(), this.c, true, null, this.b);
                    this.E0 = vf2Var4;
                    vf2Var = vf2Var4;
                } else {
                    vf2Var = vf2Var3;
                }
                vf2Var.l6 = false;
                vf2Var.n6 = false;
                vf2Var.o6 = false;
                vf2Var.p6 = false;
                vf2Var.q6 = false;
                ch7 ch7Var3 = (ch7) dv6Var.f(hh7Var2.g1());
                jf2 jf2Var = vf2Var.X0;
                jf2Var.s0 = true;
                jf2 jf2Var2 = vf2Var.I7;
                jf2Var2.s0 = true;
                ImageReceiver imageReceiver = vf2Var.b8;
                imageReceiver.s0 = true;
                ImageReceiver imageReceiver2 = vf2Var.N7;
                imageReceiver2.s0 = true;
                if (ch7Var3 != null) {
                    ArrayList arrayList5 = ch7Var3.d;
                    if (arrayList5.size() != 1) {
                        if (arrayList5.size() != ch7Var3.f.size()) {
                            ch7Var3.a();
                        }
                        vf2Var.ie = 0;
                        int i8 = 0;
                        i2 = 0;
                        while (i8 < arrayList5.size()) {
                            hh7 hh7Var3 = (hh7) arrayList5.get(i8);
                            zg7 e = ch7Var3.e(hh7Var3);
                            if (e == null || (e.l & 4) == 0) {
                                ch7 ch7Var4 = ch7Var3;
                                vf2Var2 = vf2Var;
                                arrayList2 = arrayList5;
                                ch7Var = ch7Var4;
                            } else {
                                vf2 vf2Var5 = vf2Var;
                                arrayList2 = arrayList5;
                                ch7Var = ch7Var3;
                                vf2Var5.L3(hh7Var3, ch7Var, false, false, false, false);
                                vf2Var2 = vf2Var5;
                                i2 += vf2Var2.j7;
                            }
                            i8++;
                            ch7 ch7Var5 = ch7Var;
                            arrayList5 = arrayList2;
                            vf2Var = vf2Var2;
                            ch7Var3 = ch7Var5;
                        }
                        i = i6;
                    }
                }
                i = i6;
                vf2Var.L3(hh7Var2, ch7Var3, false, false, false, false);
                jf2Var.s0 = false;
                jf2Var2.s0 = false;
                imageReceiver.s0 = false;
                imageReceiver2.s0 = false;
                vf2Var.j4();
                i2 = vf2Var.j7;
            }
            this.R = Math.max(i7, i2);
            i6 = i + 1;
        }
        dj7 dj7Var = this.N;
        dj7Var.getAdapter().f();
        int b = dj7Var.getAdapter().b();
        this.P.h1(b > 10 ? b % 10 : 0, an.M(12.0f), true);
    }

    public final y12 s(y12 y12Var, boolean z, View.OnClickListener onClickListener) {
        this.Z = y12Var;
        yi7 yi7Var = new yi7(this, getContext(), y12Var.d, this.b, y12Var, z);
        this.a0 = yi7Var;
        yi7Var.setScaleX(this.Z.getScaleX());
        this.a0.setScaleY(this.Z.getScaleY());
        y12 y12Var2 = this.Z;
        yi7 yi7Var2 = this.a0;
        yi7Var2.K = y12Var2.K;
        yi7Var2.w0 = y12Var2.w0;
        yi7Var2.i0.t(y12Var2.i0.i, false, true);
        yi7Var2.j0 = y12Var2.j0;
        yi7Var2.setEmoji(y12Var2.n.f[0]);
        yi7Var2.i(y12Var2.x, y12Var2.w, true);
        yi7Var2.V.f(true, y12Var2.V.c);
        yi7Var2.I.f(true, y12Var2.I.c);
        int i = y12Var2.O;
        int i2 = y12Var2.P;
        yi7Var2.O = i;
        yi7Var2.P = i2;
        float f = y12Var2.S;
        float f2 = y12Var2.T;
        yi7Var2.S = f;
        yi7Var2.T = f2;
        this.a0.V.f(true, y12Var.V.c);
        this.a0.setOnClickListener(onClickListener);
        this.J.addView(this.a0, new ViewGroup.LayoutParams(y12Var.getWidth(), y12Var.getHeight()));
        y12 y12Var3 = this.Z;
        y12Var.getHeight();
        this.b0 = y12Var3.m();
        b(this.u0);
        return this.a0;
    }

    @Override // android.app.Dialog
    public final void show() {
        if (an.O1(getContext())) {
            r7b.f(true);
            super.show();
            final float alpha = this.Z.getAlpha();
            o(true, alpha);
            jba.d(new xfe() { // from class: ui7
                @Override // xfe
                public final void a(Object obj, Object obj2) {
                    hj7 hj7Var = hj7.this;
                    hj7Var.o(false, alpha);
                    hj7Var.e = (Bitmap) obj;
                    Paint paint = new Paint(1);
                    hj7Var.h = paint;
                    Bitmap bitmap = hj7Var.e;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                    hj7Var.f = bitmapShader;
                    paint.setShader(bitmapShader);
                    hj7Var.n = new Matrix();
                    za5 za5Var = hj7Var.m0;
                    za5Var.b((Bitmap) obj2);
                    rn0.d(za5Var, hj7Var.I);
                    ViewGroup viewGroup = hj7Var.c0;
                    if (viewGroup != null) {
                        viewGroup.invalidate();
                    }
                }
            });
            wi7 wi7Var = this.K;
            if (wi7Var != null) {
                wi7Var.bringToFront();
            }
            c(null, true);
        }
    }

    public final void t(long j) {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        this.F0 = j > 0 ? new vmd(xhb.j1(false, oo6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, an.o()) : null;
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
            hh7 hh7Var = (hh7) arrayList.get(i);
            if (hh7Var != null && (message = hh7Var.k) != null && (messageMedia = message.media) != null) {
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
        this.h0.animate().scaleY(1.0f).scaleX(1.0f).alpha(1.0f).setDuration(420L).setInterpolator(c93.h).start();
        this.h0.p(false);
    }

    public void m(long j) {
    }
}
