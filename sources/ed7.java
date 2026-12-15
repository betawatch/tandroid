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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public class ed7 extends Dialog implements qv7 {
    public boolean A0;
    public yd2 B0;
    public xub C0;
    public Paint D0;
    public float E;
    public final tc7 F;
    public final zc7 G;
    public final tc7 H;
    public long I;
    public om J;
    public final ad7 K;
    public final on2 L;
    public final ka7 M;
    public final ArrayList N;
    public int O;
    public final wo6 P;
    public yd2 Q;
    public int R;
    public az1 S;
    public final Paint T;
    public c U;
    public rx1 V;
    public i02 W;
    public vc7 X;
    public int Y;
    public ViewGroup Z;
    public final Context a;
    public final uc7 a0;
    public final cyb b;
    public boolean b0;
    public final int c;
    public float c0;
    public xw5 d;
    public FrameLayout d0;
    public Bitmap e;
    public wc7 e0;
    public BitmapShader f;
    public boolean f0;
    public boolean g0;
    public Paint h;
    public boolean h0;
    public final eza i0;
    public final k55 j0;
    public final tm0 k0;
    public RectF l0;
    public wl4 m0;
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

    public ed7(Context context, cyb cybVar) {
        super(context, R.style.TransparentDialog);
        int i = ilc.t0;
        this.c = i;
        this.d = xw5.e;
        this.N = new ArrayList();
        this.P = new wo6();
        final byte b = 1;
        this.T = new Paint(1);
        this.o0 = new int[2];
        this.r0 = new int[2];
        this.s0 = new float[4];
        final byte b2 = 0;
        this.u0 = false;
        this.y0 = new Rect();
        this.a = context;
        this.b = cybVar;
        bm.T(getWindow());
        tc7 tc7Var = new tc7(this, context, b);
        this.F = tc7Var;
        this.i0 = eza.d(1, tc7Var, tc7Var);
        tc7Var.setOnClickListener(new View.OnClickListener(this) { // from class: sc7
            public final /* synthetic */ ed7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                ed7 ed7Var = this.b;
                switch (b3) {
                    case 0:
                        ed7Var.onBackPressed();
                        break;
                    default:
                        ed7Var.onBackPressed();
                        break;
                }
            }
        });
        tc7Var.getViewTreeObserver().addOnGlobalFocusChangeListener(new k92(this, b));
        k55 k55Var = new k55();
        this.j0 = k55Var;
        tm0 tm0Var = new tm0(k55Var, k55Var, k55Var);
        this.k0 = tm0Var;
        tm0Var.h = new ktc(tc7Var);
        tm0Var.i = tc7Var;
        zc7 zc7Var = new zc7(this, context, cybVar);
        this.G = zc7Var;
        zc7Var.setClipToPadding(false);
        tc7Var.addView(zc7Var, l3f.e(-1, -1, uv7.D1));
        w64 w64Var = new w64(this);
        WeakHashMap weakHashMap = vrc.a;
        nrc.i(tc7Var, w64Var);
        ad7 ad7Var = new ad7(this, context, cybVar);
        this.K = ad7Var;
        ad7Var.setOnClickListener(new View.OnClickListener(this) { // from class: sc7
            public final /* synthetic */ ed7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                ed7 ed7Var = this.b;
                switch (b3) {
                    case 0:
                        ed7Var.onBackPressed();
                        break;
                    default:
                        ed7Var.onBackPressed();
                        break;
                }
            }
        });
        ad7Var.setOnItemClickListener(new al4(this, (byte) 13));
        ad7Var.setOnScrollListener(new br2(this, (byte) 28));
        ad7Var.setItemAnimator(new cd7(null, ad7Var, cybVar));
        ka7 ka7Var = new ka7(this, (byte) 2);
        this.M = ka7Var;
        byte b3 = 10;
        ka7Var.O = new is1(this, b3);
        ad7Var.setLayoutManager(ka7Var);
        ad7Var.i(new js1(b3));
        on2 on2Var = new on2(this, context, cybVar, b);
        this.L = on2Var;
        ad7Var.setAdapter(on2Var);
        ad7Var.setVerticalScrollBarEnabled(false);
        ad7Var.setOverScrollMode(2);
        zc7Var.addView(ad7Var, l3f.c(-2.0f, -1));
        tc7 tc7Var2 = new tc7(this, context, b2);
        this.H = tc7Var2;
        tc7Var.addView(tc7Var2, l3f.c(-1.0f, -1));
        this.a0 = new uc7(this, tc7Var2, i);
    }

    public final void a(e eVar) {
        v73 v73Var;
        if (this.e0 != null || eVar == null) {
            return;
        }
        int i = this.c;
        oj7.s1(i).E0();
        FrameLayout frameLayout = new FrameLayout(this.a);
        this.d0 = frameLayout;
        frameLayout.setClipChildren(false);
        this.d0.setClipToPadding(false);
        this.d0.setPadding(0, 0, 0, bm.M(24.0f));
        wc7 wc7Var = new wc7(5, this.c, this.b, getContext(), null);
        this.e0 = wc7Var;
        wc7Var.setClipChildren(false);
        this.e0.setClipToPadding(false);
        this.e0.setPadding(bm.M(4.0f), bm.M(22.0f), bm.M(4.0f), bm.M(22.0f));
        this.e0.setDelegate(new xc7(this, eVar));
        this.e0.setTop(false);
        this.e0.setClipChildren(false);
        this.e0.setClipToPadding(false);
        this.e0.setVisibility(0);
        this.e0.setHint(ki6.M0(2131754436, null));
        this.e0.setBubbleOffset(bm.M(-25.0f));
        this.e0.setMiniBubblesOffset(bm.M(2.0f));
        this.G.addView(this.d0, l3f.d(-2, 300.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        this.d0.addView(this.e0, l3f.d(-1, 116.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        this.e0.setScaleY(0.4f);
        this.e0.setScaleX(0.4f);
        this.e0.setAlpha(0.0f);
        TLRPC.messages_AvailableEffects messages_availableeffects = oj7.s1(i).b5;
        if (messages_availableeffects == null || messages_availableeffects.effects.isEmpty()) {
            uv7.f(i).b(this, uv7.x3);
        } else {
            u();
        }
        wc7 wc7Var2 = this.e0;
        byte b = 1;
        if (wc7Var2 != null && !wc7Var2.h1) {
            wc7Var2.h1 = true;
            wc7Var2.i1 = true;
            z73 z73Var = wc7Var2.y0;
            if (z73Var != null && (v73Var = z73Var.m) != null && !v73Var.M1) {
                v73Var.M1 = true;
                v73Var.N1 = true;
                l9a l9aVar = v73Var.i0;
                if (l9aVar != null) {
                    l9aVar.invalidate();
                }
                b9a b9aVar = v73Var.j0;
                if (b9aVar != null) {
                    b9aVar.invalidate();
                }
            }
        }
        new g46(this.F, false, new ob7(this, b));
    }

    public final void b(int[] iArr) {
        oy oyVar = this.n0;
        if (oyVar == null) {
            this.W.getLocationOnScreen(iArr);
            iArr[0] = ds1.k(6.0f, this.W.getWidth() - this.W.l(), iArr[0]);
            return;
        }
        int[] iArr2 = (int[]) oyVar.c;
        ayc aycVar = (ayc) oyVar.d;
        if (!oyVar.b || (!aycVar.L3 && aycVar.isAttachedToWindow() && !aycVar.S1.isEmpty())) {
            int[] iArr3 = aycVar.M3;
            RectF rectF = aycVar.S1;
            aycVar.getLocationOnScreen(iArr3);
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
        wc7 wc7Var;
        ViewGroup viewGroup;
        ValueAnimator valueAnimator = this.z0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        boolean z2 = z && (viewGroup = this.Z) != null && (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout);
        if (z2) {
            o8.i((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.Z);
        }
        if (!z && (wc7Var = this.e0) != null && this.f0) {
            wc7Var.b();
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
        this.z0.setInterpolator(f73.h);
        this.z0.setDuration(350L);
        this.z0.start();
    }

    public final void d(db7 db7Var) {
        ya7 j = j(db7Var);
        if (j == null) {
            e(db7Var);
            return;
        }
        j.a();
        ArrayList arrayList = j.d;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            e((db7) obj);
        }
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.messages_AvailableEffects messages_availableeffects;
        if (i != uv7.x3 || (messages_availableeffects = oj7.s1(this.c).b5) == null || messages_availableeffects.effects.isEmpty()) {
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
        vc7 vc7Var = this.X;
        if (vc7Var != null) {
            vc7Var.invalidate();
        }
        i02 i02Var = this.W;
        if (i02Var != null) {
            i02Var.invalidate();
        }
        c(new pc7(this, (byte) 2), false);
        this.F.invalidate();
        uv7.f(this.c).n(this, uv7.x3);
    }

    public final void e(db7 db7Var) {
        yd2 yd2Var;
        ad7 ad7Var = this.K;
        if (ad7Var == null) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= ad7Var.getChildCount()) {
                yd2Var = null;
                break;
            }
            View childAt = ad7Var.getChildAt(i2);
            if (childAt instanceof yd2) {
                yd2Var = (yd2) childAt;
                if (yd2Var.getMessageObject() == db7Var) {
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
            if (arrayList.get(i) == db7Var) {
                i3 = (arrayList.size() - 1) - i;
            }
            i++;
        }
        if (yd2Var2 == null) {
            ad7Var.getAdapter().g(i3);
            return;
        }
        db7Var.M1 = true;
        yd2Var2.B3(db7Var, yd2Var2.getCurrentMessagesGroup(), yd2Var2.L2(), yd2Var2.M2(), yd2Var2.C2(), false);
        ad7Var.getAdapter().g(i3);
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
        eza.f(false);
        eza ezaVar = this.i0;
        if (ezaVar != null) {
            ezaVar.b(this.F);
        }
        super.dismiss();
        uv7.f(this.c).n(this, uv7.x3);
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
        db7 messageObject;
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

    public final ya7 j(db7 db7Var) {
        if (db7Var.d1() == 0) {
            return null;
        }
        ya7 ya7Var = (ya7) this.P.f(db7Var.d1());
        if (ya7Var == null || (ya7Var.d.size() > 1 && ya7Var.d(db7Var) != null)) {
            return ya7Var;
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
        ka7 ka7Var;
        ad7 ad7Var = this.K;
        if (ad7Var == null || ad7Var.getAdapter() == null || (ka7Var = this.M) == null) {
            return;
        }
        int b = ad7Var.getAdapter().b();
        ka7Var.h1(z ? b > 10 ? b % 10 : 0 : b - 1, bm.M(12.0f), z);
        this.A0 = z;
    }

    public final void o(boolean z, float f) {
        oy oyVar = this.n0;
        if (oyVar != null) {
            ayc aycVar = (ayc) oyVar.d;
            aycVar.L3 = z;
            aycVar.invalidate();
        } else {
            i02 i02Var = this.W;
            if (i02Var != null) {
                if (z) {
                    f = 0.0f;
                }
                i02Var.setAlpha(f);
            }
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        if (this.b0) {
            bm.w1(getCurrentFocus());
            this.b0 = false;
            return;
        }
        wc7 wc7Var = this.e0;
        if (wc7Var == null || wc7Var.getReactionsWindow() == null) {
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
        tc7 tc7Var = this.F;
        setContentView(tc7Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = uv7.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 16;
        attributes.flags = i | (-1945959040);
        window.setAttributes(attributes);
        tc7Var.setSystemUiVisibility(256);
        bm.m3(tc7Var, !gyb.I.o());
    }

    public final void p(long j) {
        TLRPC.TL_availableEffect Z0;
        this.I = j;
        boolean i = this.P.i();
        ArrayList arrayList = this.N;
        int size = (i || arrayList.size() < 10) ? 0 : arrayList.size() % 10;
        db7 db7Var = (size < 0 || size >= arrayList.size()) ? null : (db7) arrayList.get(size);
        if (db7Var != null) {
            TLRPC.Message message = db7Var.k;
            message.flags2 |= 4;
            message.effect = j;
        }
        if (this.e0 == null || (Z0 = oj7.s1(this.c).Z0(j)) == null) {
            return;
        }
        this.e0.setSelectedReactionAnimated(ae9.e(Z0));
    }

    public final void q(v06 v06Var) {
        int i = gyb.y8;
        cyb cybVar = this.b;
        v06Var.W(gyb.p1(0.06f, gyb.u0(i, cybVar)));
        v06Var.T(this.k0, u4e.k(cybVar), false);
        ViewGroup viewGroup = v06Var.H;
        this.Z = viewGroup;
        this.G.addView(viewGroup, l3f.c(-2.0f, -2));
    }

    public final void r(ArrayList arrayList) {
        wo6 wo6Var;
        yd2 yd2Var;
        int i;
        int i2;
        yd2 yd2Var2;
        ArrayList arrayList2;
        ya7 ya7Var;
        int i3 = 0;
        while (true) {
            int size = arrayList.size();
            wo6Var = this.P;
            if (i3 >= size) {
                break;
            }
            db7 db7Var = (db7) arrayList.get(i3);
            if (db7Var.B2()) {
                ya7 ya7Var2 = (ya7) wo6Var.f(db7Var.e1());
                if (ya7Var2 == null) {
                    ya7Var2 = new ya7();
                    ya7Var2.n = false;
                    long d1 = db7Var.d1();
                    ya7Var2.a = d1;
                    wo6Var.k(d1, ya7Var2);
                }
                ArrayList arrayList3 = ya7Var2.d;
                if (ya7Var2.d(db7Var) == null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= arrayList3.size()) {
                            arrayList3.add(db7Var);
                            break;
                        } else if (((db7) arrayList3.get(i4)).f1() != db7Var.f1()) {
                            i4++;
                        }
                    }
                }
            } else if (db7Var.e1() != 0) {
                db7Var.k.grouped_id = 0L;
                db7Var.e = 0L;
            }
            i3++;
        }
        for (int i5 = 0; i5 < wo6Var.m(); i5++) {
            ((ya7) wo6Var.n(i5)).a();
        }
        ArrayList arrayList4 = this.N;
        arrayList4.addAll(arrayList);
        int i6 = 0;
        while (i6 < arrayList4.size()) {
            int i7 = this.O;
            db7 db7Var2 = (db7) arrayList4.get(i6);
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
                ya7 ya7Var3 = (ya7) wo6Var.f(db7Var2.d1());
                hm hmVar = yd2Var.U0;
                hmVar.p0 = true;
                ImageReceiver imageReceiver = yd2Var.F7;
                imageReceiver.p0 = true;
                ImageReceiver imageReceiver2 = yd2Var.Y7;
                imageReceiver2.p0 = true;
                ImageReceiver imageReceiver3 = yd2Var.K7;
                imageReceiver3.p0 = true;
                if (ya7Var3 != null) {
                    ArrayList arrayList5 = ya7Var3.d;
                    if (arrayList5.size() != 1) {
                        if (arrayList5.size() != ya7Var3.f.size()) {
                            ya7Var3.a();
                        }
                        yd2Var.Rd = 0;
                        int i8 = 0;
                        i2 = 0;
                        while (i8 < arrayList5.size()) {
                            db7 db7Var3 = (db7) arrayList5.get(i8);
                            va7 d = ya7Var3.d(db7Var3);
                            if (d == null || (d.l & 4) == 0) {
                                ya7 ya7Var4 = ya7Var3;
                                yd2Var2 = yd2Var;
                                arrayList2 = arrayList5;
                                ya7Var = ya7Var4;
                            } else {
                                yd2 yd2Var5 = yd2Var;
                                arrayList2 = arrayList5;
                                ya7Var = ya7Var3;
                                yd2Var5.A3(db7Var3, ya7Var, false, false, false, false);
                                yd2Var2 = yd2Var5;
                                i2 += yd2Var2.g7;
                            }
                            i8++;
                            ya7 ya7Var5 = ya7Var;
                            arrayList5 = arrayList2;
                            yd2Var = yd2Var2;
                            ya7Var3 = ya7Var5;
                        }
                        i = i6;
                    }
                }
                i = i6;
                yd2Var.A3(db7Var2, ya7Var3, false, false, false, false);
                hmVar.p0 = false;
                imageReceiver.p0 = false;
                imageReceiver2.p0 = false;
                imageReceiver3.p0 = false;
                yd2Var.X3();
                i2 = yd2Var.g7;
            }
            this.O = Math.max(i7, i2);
            i6 = i + 1;
        }
        ad7 ad7Var = this.K;
        ad7Var.getAdapter().f();
        int b = ad7Var.getAdapter().b();
        this.M.h1(b > 10 ? b % 10 : 0, bm.M(12.0f), true);
    }

    public final i02 s(i02 i02Var, boolean z, View.OnClickListener onClickListener) {
        this.W = i02Var;
        vc7 vc7Var = new vc7(this, getContext(), i02Var.d, this.b, i02Var, z);
        this.X = vc7Var;
        vc7Var.setScaleX(this.W.getScaleX());
        this.X.setScaleY(this.W.getScaleY());
        i02 i02Var2 = this.W;
        vc7 vc7Var2 = this.X;
        vc7Var2.H = i02Var2.H;
        vc7Var2.t0 = i02Var2.t0;
        vc7Var2.f0.t(i02Var2.f0.i, false, true);
        vc7Var2.g0 = i02Var2.g0;
        vc7Var2.setEmoji(i02Var2.n.f[0]);
        vc7Var2.i(i02Var2.x, i02Var2.w, true);
        vc7Var2.S.e(true, i02Var2.S.c);
        vc7Var2.F.e(true, i02Var2.F.c);
        int i = i02Var2.L;
        int i2 = i02Var2.M;
        vc7Var2.L = i;
        vc7Var2.M = i2;
        float f = i02Var2.P;
        float f2 = i02Var2.Q;
        vc7Var2.P = f;
        vc7Var2.Q = f2;
        this.X.S.e(true, i02Var.S.c);
        this.X.setOnClickListener(onClickListener);
        this.G.addView(this.X, new ViewGroup.LayoutParams(i02Var.getWidth(), i02Var.getHeight()));
        i02 i02Var3 = this.W;
        i02Var.getHeight();
        this.Y = i02Var3.m();
        b(this.r0);
        return this.X;
    }

    @Override // android.app.Dialog
    public final void show() {
        if (bm.N1(getContext())) {
            eza.f(true);
            super.show();
            final float alpha = this.W.getAlpha();
            o(true, alpha);
            m3a.d(new vmc() { // from class: rc7
                @Override // vmc
                public final void a(Object obj, Object obj2) {
                    ed7 ed7Var = ed7.this;
                    ed7Var.o(false, alpha);
                    ed7Var.e = (Bitmap) obj;
                    Paint paint = new Paint(1);
                    ed7Var.h = paint;
                    Bitmap bitmap = ed7Var.e;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                    ed7Var.f = bitmapShader;
                    paint.setShader(bitmapShader);
                    ed7Var.n = new Matrix();
                    k55 k55Var = ed7Var.j0;
                    k55Var.c((Bitmap) obj2);
                    em0.d(k55Var, ed7Var.F);
                    ViewGroup viewGroup = ed7Var.Z;
                    if (viewGroup != null) {
                        viewGroup.invalidate();
                    }
                }
            });
            tc7 tc7Var = this.H;
            if (tc7Var != null) {
                tc7Var.bringToFront();
            }
            c(null, true);
        }
    }

    public final void t(long j) {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        this.C0 = j > 0 ? new xub(m9b.c1(false, ki6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, bm.o()) : null;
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
            db7 db7Var = (db7) arrayList.get(i);
            if (db7Var != null && (message = db7Var.k) != null && (messageMedia = message.media) != null) {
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
        this.e0.animate().scaleY(1.0f).scaleX(1.0f).alpha(1.0f).setDuration(420L).setInterpolator(f73.h).start();
        this.e0.p(false);
    }

    public void m(long j) {
    }
}
