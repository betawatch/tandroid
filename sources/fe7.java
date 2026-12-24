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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class fe7 extends Dialog implements tw7 {
    public boolean A0;
    public yd2 B0;
    public dxb C0;
    public Paint D0;
    public float E;
    public final ud7 F;
    public final ae7 G;
    public final ud7 H;
    public long I;
    public om J;
    public final be7 K;
    public final mn2 L;
    public final mb7 M;
    public final ArrayList N;
    public int O;
    public final kp6 P;
    public yd2 Q;
    public int R;
    public ty1 S;
    public final Paint T;
    public c U;
    public kx1 V;
    public b02 W;
    public wd7 X;
    public int Y;
    public ViewGroup Z;
    public final Context a;
    public final vd7 a0;
    public final k0c b;
    public boolean b0;
    public final int c;
    public float c0;
    public hx5 d;
    public FrameLayout d0;
    public Bitmap e;
    public xd7 e0;
    public BitmapShader f;
    public boolean f0;
    public boolean g0;
    public Paint h;
    public boolean h0;
    public final c1b i0;
    public final t55 j0;
    public final sm0 k0;
    public RectF l0;
    public sl4 m0;
    public Matrix n;
    public oy n0;
    public final int[] o0;
    public boolean p0;
    public boolean q0;
    public boolean r;
    public final int[] r0;
    public boolean s;
    public final float[] s0;
    public boolean t0;
    public boolean u0;
    public yd2 v0;
    public boolean w;
    public float w0;
    public boolean x;
    public float x0;
    public boolean y;
    public final Rect y0;
    public ValueAnimator z0;

    public fe7(Context context, k0c k0cVar) {
        super(context, R.style.TransparentDialog);
        int i = znc.t0;
        this.c = i;
        this.d = hx5.e;
        this.N = new ArrayList();
        this.P = new kp6();
        final byte b = 1;
        this.T = new Paint(1);
        this.o0 = new int[2];
        this.r0 = new int[2];
        this.s0 = new float[4];
        final byte b2 = 0;
        this.u0 = false;
        this.y0 = new Rect();
        this.a = context;
        this.b = k0cVar;
        bm.T(getWindow());
        ud7 ud7Var = new ud7(this, context, b);
        this.F = ud7Var;
        this.i0 = c1b.d(1, ud7Var, ud7Var);
        ud7Var.setOnClickListener(new View.OnClickListener(this) { // from class: td7
            public final /* synthetic */ fe7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                fe7 fe7Var = this.b;
                switch (b3) {
                    case 0:
                        fe7Var.onBackPressed();
                        break;
                    default:
                        fe7Var.onBackPressed();
                        break;
                }
            }
        });
        ud7Var.getViewTreeObserver().addOnGlobalFocusChangeListener(new f92(this, b));
        t55 t55Var = new t55();
        this.j0 = t55Var;
        sm0 sm0Var = new sm0(t55Var, t55Var, t55Var);
        this.k0 = sm0Var;
        sm0Var.h = new rwc(ud7Var);
        sm0Var.i = ud7Var;
        ae7 ae7Var = new ae7(this, context, k0cVar);
        this.G = ae7Var;
        ae7Var.setClipToPadding(false);
        ud7Var.addView(ae7Var, o6f.e(-1, -1, xw7.D1));
        zd3 zd3Var = new zd3(this);
        WeakHashMap weakHashMap = cvc.a;
        uuc.i(ud7Var, zd3Var);
        be7 be7Var = new be7(this, context, k0cVar);
        this.K = be7Var;
        be7Var.setOnClickListener(new View.OnClickListener(this) { // from class: td7
            public final /* synthetic */ fe7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                fe7 fe7Var = this.b;
                switch (b3) {
                    case 0:
                        fe7Var.onBackPressed();
                        break;
                    default:
                        fe7Var.onBackPressed();
                        break;
                }
            }
        });
        be7Var.setOnItemClickListener(new wk4(this, (byte) 13));
        be7Var.setOnScrollListener(new zq2(this, (byte) 28));
        be7Var.setItemAnimator(new de7(null, be7Var, k0cVar));
        mb7 mb7Var = new mb7(this, (byte) 2);
        this.M = mb7Var;
        mb7Var.O = new es0(this, (byte) 11);
        be7Var.setLayoutManager(mb7Var);
        be7Var.i(new ej3((byte) 9));
        mn2 mn2Var = new mn2(this, context, k0cVar, b);
        this.L = mn2Var;
        be7Var.setAdapter(mn2Var);
        be7Var.setVerticalScrollBarEnabled(false);
        be7Var.setOverScrollMode(2);
        ae7Var.addView(be7Var, o6f.c(-2.0f, -1));
        ud7 ud7Var2 = new ud7(this, context, b2);
        this.H = ud7Var2;
        ud7Var.addView(ud7Var2, o6f.c(-1.0f, -1));
        this.a0 = new vd7(this, ud7Var2, i);
    }

    public final void a(e eVar) {
        q73 q73Var;
        if (this.e0 != null || eVar == null) {
            return;
        }
        int i = this.c;
        pk7.u1(i).E0();
        FrameLayout frameLayout = new FrameLayout(this.a);
        this.d0 = frameLayout;
        frameLayout.setClipChildren(false);
        this.d0.setClipToPadding(false);
        this.d0.setPadding(0, 0, 0, bm.M(24.0f));
        xd7 xd7Var = new xd7(5, this.c, this.b, getContext(), null);
        this.e0 = xd7Var;
        xd7Var.setClipChildren(false);
        this.e0.setClipToPadding(false);
        this.e0.setPadding(bm.M(4.0f), bm.M(22.0f), bm.M(4.0f), bm.M(22.0f));
        this.e0.setDelegate(new yd7(this, eVar));
        this.e0.setTop(false);
        this.e0.setClipChildren(false);
        this.e0.setClipToPadding(false);
        this.e0.setVisibility(0);
        this.e0.setHint(wi6.M0(2131754436, null));
        this.e0.setBubbleOffset(bm.M(-25.0f));
        this.e0.setMiniBubblesOffset(bm.M(2.0f));
        this.G.addView(this.d0, o6f.d(-2, 300.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        this.d0.addView(this.e0, o6f.d(-1, 116.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        this.e0.setScaleY(0.4f);
        this.e0.setScaleX(0.4f);
        this.e0.setAlpha(0.0f);
        TLRPC.messages_AvailableEffects messages_availableeffects = pk7.u1(i).b5;
        if (messages_availableeffects == null || messages_availableeffects.effects.isEmpty()) {
            xw7.f(i).b(this, xw7.A3);
        } else {
            u();
        }
        xd7 xd7Var2 = this.e0;
        byte b = 1;
        if (xd7Var2 != null && !xd7Var2.h1) {
            xd7Var2.h1 = true;
            xd7Var2.i1 = true;
            u73 u73Var = xd7Var2.y0;
            if (u73Var != null && (q73Var = u73Var.m) != null && !q73Var.M1) {
                q73Var.M1 = true;
                q73Var.N1 = true;
                gba gbaVar = q73Var.i0;
                if (gbaVar != null) {
                    gbaVar.invalidate();
                }
                waa waaVar = q73Var.j0;
                if (waaVar != null) {
                    waaVar.invalidate();
                }
            }
        }
        new r46(this.F, false, new qc7(this, b));
    }

    public final void b(int[] iArr) {
        oy oyVar = this.n0;
        if (oyVar == null) {
            this.W.getLocationOnScreen(iArr);
            iArr[0] = xr1.k(6.0f, this.W.getWidth() - this.W.l(), iArr[0]);
            return;
        }
        int[] iArr2 = (int[]) oyVar.c;
        h1d h1dVar = (h1d) oyVar.d;
        if (!oyVar.b || (!h1dVar.L3 && h1dVar.isAttachedToWindow() && !h1dVar.S1.isEmpty())) {
            int[] iArr3 = h1dVar.M3;
            RectF rectF = h1dVar.S1;
            h1dVar.getLocationOnScreen(iArr3);
            iArr2[0] = (int) (rectF.centerX() + iArr3[0]);
            iArr2[1] = (int) (rectF.centerY() + iArr3[1]);
            oyVar.b = true;
        }
        int i = iArr2[0];
        int[] iArr4 = this.o0;
        iArr4[0] = i;
        iArr4[1] = iArr2[1];
        iArr[0] = bm.M(22.0f) + ((i - this.W.l()) - bm.M(6.0f));
        iArr[1] = bm.M(22.0f) + (iArr4[1] - this.W.getHeight());
    }

    public final void c(Runnable runnable, boolean z) {
        xd7 xd7Var;
        ViewGroup viewGroup;
        ValueAnimator valueAnimator = this.z0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        boolean z2 = z && (viewGroup = this.Z) != null && (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout);
        if (z2) {
            o8.i((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.Z);
        }
        if (!z && (xd7Var = this.e0) != null && this.f0) {
            xd7Var.b();
            if (this.e0.getReactionsWindow() != null && this.e0.getReactionsWindow().a != null) {
                this.e0.getReactionsWindow().a.animate().alpha(0.0f).setDuration(180L).start();
            }
            this.e0.animate().alpha(0.01f).translationY(-bm.M(12.0f)).scaleX(0.6f).scaleY(0.6f).setDuration(180L).start();
        }
        this.w = true;
        this.s = !z;
        this.K.invalidate();
        this.x = true;
        this.y = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E, z ? 1.0f : 0.0f);
        this.z0 = ofFloat;
        ofFloat.addUpdateListener(new k30((byte) 6, this, z2));
        this.z0.addListener(new x5(this, z, z2, runnable));
        this.z0.setInterpolator(a73.h);
        this.z0.setDuration(350L);
        this.z0.start();
    }

    public final void d(fc7 fc7Var) {
        ac7 j = j(fc7Var);
        if (j == null) {
            e(fc7Var);
            return;
        }
        j.a();
        ArrayList arrayList = j.d;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            e((fc7) obj);
        }
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.messages_AvailableEffects messages_availableeffects;
        if (i != xw7.A3 || (messages_availableeffects = pk7.u1(this.c).b5) == null || messages_availableeffects.effects.isEmpty()) {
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
        wd7 wd7Var = this.X;
        if (wd7Var != null) {
            wd7Var.invalidate();
        }
        b02 b02Var = this.W;
        if (b02Var != null) {
            b02Var.invalidate();
        }
        c(new qd7(this, (byte) 2), false);
        this.F.invalidate();
        xw7.f(this.c).n(this, xw7.A3);
    }

    public final void e(fc7 fc7Var) {
        yd2 yd2Var;
        be7 be7Var = this.K;
        if (be7Var == null) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= be7Var.getChildCount()) {
                yd2Var = null;
                break;
            }
            View childAt = be7Var.getChildAt(i2);
            if (childAt instanceof yd2) {
                yd2Var = (yd2) childAt;
                if (yd2Var.getMessageObject() == fc7Var) {
                    break;
                }
            }
            i2++;
        }
        yd2 yd2Var2 = yd2Var;
        int i3 = -1;
        while (true) {
            ArrayList arrayList = this.N;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) == fc7Var) {
                i3 = (arrayList.size() - 1) - i;
            }
            i++;
        }
        if (yd2Var2 == null) {
            be7Var.getAdapter().g(i3);
            return;
        }
        fc7Var.M1 = true;
        yd2Var2.K3(fc7Var, yd2Var2.getCurrentMessagesGroup(), yd2Var2.U2(), yd2Var2.V2(), yd2Var2.L2());
        be7Var.getAdapter().g(i3);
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
        c1b.f(false);
        c1b c1bVar = this.i0;
        if (c1bVar != null) {
            c1bVar.b(this.F);
        }
        super.dismiss();
        xw7.f(this.c).n(this, xw7.A3);
    }

    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        if (this.C0 == null || this.D0 == null) {
            return;
        }
        float f5 = (f + f3) / 2.0f;
        float f6 = (f2 + f4) / 2.0f;
        float M = bm.M(28.0f) + this.C0.c;
        float M2 = bm.M(32.0f);
        RectF rectF = bm.P;
        float f7 = M / 2.0f;
        float f8 = f5 - f7;
        float f9 = M2 / 2.0f;
        rectF.set(f8, f6 - f9, f5 + f7, f6 + f9);
        canvas.save();
        canvas.drawRoundRect(rectF, f9, f9, this.D0);
        this.C0.c(f8 + bm.M(14.0f), f6, 1.0f, -1, canvas);
        canvas.restore();
    }

    public final long i() {
        fc7 messageObject;
        if (this.q0 || this.e0 == null) {
            return 0L;
        }
        if (this.l0 != null) {
            this.q0 = true;
            return this.I;
        }
        yd2 yd2Var = this.Q;
        if (yd2Var == null || (messageObject = yd2Var.getMessageObject()) == null) {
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

    public final ac7 j(fc7 fc7Var) {
        if (fc7Var.g1() == 0) {
            return null;
        }
        ac7 ac7Var = (ac7) this.P.f(fc7Var.g1());
        if (ac7Var == null || (ac7Var.d.size() > 1 && ac7Var.e(fc7Var) != null)) {
            return ac7Var;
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
        mb7 mb7Var;
        be7 be7Var = this.K;
        if (be7Var == null || be7Var.getAdapter() == null || (mb7Var = this.M) == null) {
            return;
        }
        int b = be7Var.getAdapter().b();
        mb7Var.h1(z ? b > 10 ? b % 10 : 0 : b - 1, bm.M(12.0f), z);
        this.A0 = z;
    }

    public final void o(boolean z, float f) {
        oy oyVar = this.n0;
        if (oyVar != null) {
            h1d h1dVar = (h1d) oyVar.d;
            h1dVar.L3 = z;
            h1dVar.invalidate();
        } else {
            b02 b02Var = this.W;
            if (b02Var != null) {
                if (z) {
                    f = 0.0f;
                }
                b02Var.setAlpha(f);
            }
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        if (this.b0) {
            bm.x1(getCurrentFocus());
            this.b0 = false;
            return;
        }
        xd7 xd7Var = this.e0;
        if (xd7Var == null || xd7Var.getReactionsWindow() == null) {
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
        ud7 ud7Var = this.F;
        setContentView(ud7Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = xw7.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 16;
        attributes.flags = i | (-1945959040);
        window.setAttributes(attributes);
        ud7Var.setSystemUiVisibility(256);
        bm.n3(ud7Var, !p0c.I.o());
    }

    public final void p(long j) {
        TLRPC.TL_availableEffect Z0;
        this.I = j;
        boolean i = this.P.i();
        ArrayList arrayList = this.N;
        int size = (i || arrayList.size() < 10) ? 0 : arrayList.size() % 10;
        fc7 fc7Var = (size < 0 || size >= arrayList.size()) ? null : (fc7) arrayList.get(size);
        if (fc7Var != null) {
            TLRPC.Message message = fc7Var.k;
            message.flags2 |= 4;
            message.effect = j;
        }
        if (this.e0 == null || (Z0 = pk7.u1(this.c).Z0(j)) == null) {
            return;
        }
        this.e0.setSelectedReactionAnimated(vf9.e(Z0));
    }

    public final void q(g16 g16Var) {
        int i = p0c.y8;
        k0c k0cVar = this.b;
        g16Var.W(p0c.p1(0.06f, p0c.u0(i, k0cVar)));
        g16Var.T(this.k0, v7e.k(k0cVar), false);
        ViewGroup viewGroup = g16Var.H;
        this.Z = viewGroup;
        this.G.addView(viewGroup, o6f.c(-2.0f, -2));
    }

    public final void r(ArrayList arrayList) {
        kp6 kp6Var;
        yd2 yd2Var;
        int i;
        int i2;
        yd2 yd2Var2;
        ArrayList arrayList2;
        ac7 ac7Var;
        int i3 = 0;
        while (true) {
            int size = arrayList.size();
            kp6Var = this.P;
            if (i3 >= size) {
                break;
            }
            fc7 fc7Var = (fc7) arrayList.get(i3);
            if (fc7Var.F2()) {
                ac7 ac7Var2 = (ac7) kp6Var.f(fc7Var.h1());
                if (ac7Var2 == null) {
                    ac7Var2 = new ac7();
                    ac7Var2.n = false;
                    long g1 = fc7Var.g1();
                    ac7Var2.a = g1;
                    kp6Var.k(g1, ac7Var2);
                }
                ArrayList arrayList3 = ac7Var2.d;
                if (ac7Var2.e(fc7Var) == null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= arrayList3.size()) {
                            arrayList3.add(fc7Var);
                            break;
                        } else if (((fc7) arrayList3.get(i4)).i1() != fc7Var.i1()) {
                            i4++;
                        }
                    }
                }
            } else if (fc7Var.h1() != 0) {
                fc7Var.k.grouped_id = 0L;
                fc7Var.e = 0L;
            }
            i3++;
        }
        for (int i5 = 0; i5 < kp6Var.m(); i5++) {
            ((ac7) kp6Var.n(i5)).a();
        }
        ArrayList arrayList4 = this.N;
        arrayList4.addAll(arrayList);
        int i6 = 0;
        while (i6 < arrayList4.size()) {
            int i7 = this.O;
            fc7 fc7Var2 = (fc7) arrayList4.get(i6);
            if (getContext() == null) {
                i = i6;
                i2 = 0;
            } else {
                yd2 yd2Var3 = this.B0;
                if (yd2Var3 == null) {
                    yd2 yd2Var4 = new yd2(getContext(), this.c, true, null, this.b);
                    this.B0 = yd2Var4;
                    yd2Var = yd2Var4;
                } else {
                    yd2Var = yd2Var3;
                }
                yd2Var.i6 = false;
                yd2Var.k6 = false;
                yd2Var.l6 = false;
                yd2Var.m6 = false;
                yd2Var.n6 = false;
                ac7 ac7Var3 = (ac7) kp6Var.f(fc7Var2.g1());
                hm hmVar = yd2Var.U0;
                hmVar.p0 = true;
                ImageReceiver imageReceiver = yd2Var.F7;
                imageReceiver.p0 = true;
                ImageReceiver imageReceiver2 = yd2Var.Y7;
                imageReceiver2.p0 = true;
                ImageReceiver imageReceiver3 = yd2Var.K7;
                imageReceiver3.p0 = true;
                if (ac7Var3 != null) {
                    ArrayList arrayList5 = ac7Var3.d;
                    if (arrayList5.size() != 1) {
                        if (arrayList5.size() != ac7Var3.f.size()) {
                            ac7Var3.a();
                        }
                        yd2Var.Zd = 0;
                        int i8 = 0;
                        i2 = 0;
                        while (i8 < arrayList5.size()) {
                            fc7 fc7Var3 = (fc7) arrayList5.get(i8);
                            xb7 e = ac7Var3.e(fc7Var3);
                            if (e == null || (e.l & 4) == 0) {
                                ac7 ac7Var4 = ac7Var3;
                                yd2Var2 = yd2Var;
                                arrayList2 = arrayList5;
                                ac7Var = ac7Var4;
                            } else {
                                yd2 yd2Var5 = yd2Var;
                                arrayList2 = arrayList5;
                                ac7Var = ac7Var3;
                                yd2Var5.J3(fc7Var3, ac7Var, false, false, false, false);
                                yd2Var2 = yd2Var5;
                                i2 += yd2Var2.g7;
                            }
                            i8++;
                            ac7 ac7Var5 = ac7Var;
                            arrayList5 = arrayList2;
                            yd2Var = yd2Var2;
                            ac7Var3 = ac7Var5;
                        }
                        i = i6;
                    }
                }
                i = i6;
                yd2Var.J3(fc7Var2, ac7Var3, false, false, false, false);
                hmVar.p0 = false;
                imageReceiver.p0 = false;
                imageReceiver2.p0 = false;
                imageReceiver3.p0 = false;
                yd2Var.h4();
                i2 = yd2Var.g7;
            }
            this.O = Math.max(i7, i2);
            i6 = i + 1;
        }
        be7 be7Var = this.K;
        be7Var.getAdapter().f();
        int b = be7Var.getAdapter().b();
        this.M.h1(b > 10 ? b % 10 : 0, bm.M(12.0f), true);
    }

    public final b02 s(b02 b02Var, boolean z, View.OnClickListener onClickListener) {
        this.W = b02Var;
        wd7 wd7Var = new wd7(this, getContext(), b02Var.d, this.b, b02Var, z);
        this.X = wd7Var;
        wd7Var.setScaleX(this.W.getScaleX());
        this.X.setScaleY(this.W.getScaleY());
        b02 b02Var2 = this.W;
        wd7 wd7Var2 = this.X;
        wd7Var2.H = b02Var2.H;
        wd7Var2.t0 = b02Var2.t0;
        wd7Var2.f0.t(b02Var2.f0.i, false, true);
        wd7Var2.g0 = b02Var2.g0;
        wd7Var2.setEmoji(b02Var2.n.f[0]);
        wd7Var2.i(b02Var2.x, b02Var2.w, true);
        wd7Var2.S.f(true, b02Var2.S.c);
        wd7Var2.F.f(true, b02Var2.F.c);
        int i = b02Var2.L;
        int i2 = b02Var2.M;
        wd7Var2.L = i;
        wd7Var2.M = i2;
        float f = b02Var2.P;
        float f2 = b02Var2.Q;
        wd7Var2.P = f;
        wd7Var2.Q = f2;
        this.X.S.f(true, b02Var.S.c);
        this.X.setOnClickListener(onClickListener);
        this.G.addView(this.X, new ViewGroup.LayoutParams(b02Var.getWidth(), b02Var.getHeight()));
        b02 b02Var3 = this.W;
        b02Var.getHeight();
        this.Y = b02Var3.m();
        b(this.r0);
        return this.X;
    }

    @Override // android.app.Dialog
    public final void show() {
        if (bm.O1(getContext())) {
            c1b.f(true);
            super.show();
            final float alpha = this.W.getAlpha();
            o(true, alpha);
            g5a.d(new vpc() { // from class: sd7
                @Override // vpc
                public final void a(Object obj, Object obj2) {
                    fe7 fe7Var = fe7.this;
                    fe7Var.o(false, alpha);
                    fe7Var.e = (Bitmap) obj;
                    Paint paint = new Paint(1);
                    fe7Var.h = paint;
                    Bitmap bitmap = fe7Var.e;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                    fe7Var.f = bitmapShader;
                    paint.setShader(bitmapShader);
                    fe7Var.n = new Matrix();
                    t55 t55Var = fe7Var.j0;
                    t55Var.b((Bitmap) obj2);
                    dm0.d(t55Var, fe7Var.F);
                    ViewGroup viewGroup = fe7Var.Z;
                    if (viewGroup != null) {
                        viewGroup.invalidate();
                    }
                }
            });
            ud7 ud7Var = this.H;
            if (ud7Var != null) {
                ud7Var.bringToFront();
            }
            c(null, true);
        }
    }

    public final void t(long j) {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        this.C0 = j > 0 ? new dxb(fbb.c1(false, wi6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, bm.o()) : null;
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
            fc7 fc7Var = (fc7) arrayList.get(i);
            if (fc7Var != null && (message = fc7Var.k) != null && (messageMedia = message.media) != null) {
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
        this.e0.animate().scaleY(1.0f).scaleX(1.0f).alpha(1.0f).setDuration(420L).setInterpolator(a73.h).start();
        this.e0.p(false);
    }

    public void m(long j) {
    }
}
