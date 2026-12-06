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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class kb7 extends Dialog implements ut7 {
    public boolean A0;
    public qd2 B0;
    public hsb C0;
    public Paint D0;
    public float E;
    public final za7 F;
    public final fb7 G;
    public final za7 H;
    public long I;
    public hm J;
    public final gb7 K;
    public final xm2 L;
    public final r87 M;
    public final ArrayList N;
    public int O;
    public final qm6 P;
    public qd2 Q;
    public int R;
    public az1 S;
    public final Paint T;
    public c U;
    public qx1 V;
    public h02 W;
    public bb7 X;
    public int Y;
    public ViewGroup Z;
    public final Context a;
    public final ab7 a0;
    public final nvb b;
    public boolean b0;
    public final int c;
    public float c0;
    public uu5 d;
    public FrameLayout d0;
    public Bitmap e;
    public cb7 e0;
    public BitmapShader f;
    public boolean f0;
    public boolean g0;
    public Paint h;
    public boolean h0;
    public final zwa i0;
    public final m35 j0;
    public final nm0 k0;
    public RectF l0;
    public dl4 m0;
    public Matrix n;
    public jy n0;
    public final int[] o0;
    public boolean p0;
    public boolean q0;
    public boolean r;
    public final int[] r0;
    public boolean s;
    public final float[] s0;
    public boolean t0;
    public boolean u0;
    public qd2 v0;
    public boolean w;
    public float w0;
    public boolean x;
    public float x0;
    public boolean y;
    public final Rect y0;
    public ValueAnimator z0;

    public kb7(Context context, nvb nvbVar) {
        super(context, R.style.TransparentDialog);
        int i = uic.t0;
        this.c = i;
        this.d = uu5.e;
        this.N = new ArrayList();
        this.P = new qm6();
        final byte b = 1;
        this.T = new Paint(1);
        this.o0 = new int[2];
        this.r0 = new int[2];
        this.s0 = new float[4];
        final byte b2 = 0;
        this.u0 = false;
        this.y0 = new Rect();
        this.a = context;
        this.b = nvbVar;
        ul.T(getWindow());
        za7 za7Var = new za7(this, context, b);
        this.F = za7Var;
        this.i0 = zwa.d(1, za7Var, za7Var);
        za7Var.setOnClickListener(new View.OnClickListener(this) { // from class: ya7
            public final /* synthetic */ kb7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                kb7 kb7Var = this.b;
                switch (b3) {
                    case 0:
                        kb7Var.onBackPressed();
                        break;
                    default:
                        kb7Var.onBackPressed();
                        break;
                }
            }
        });
        za7Var.getViewTreeObserver().addOnGlobalFocusChangeListener(new i92(this, b));
        m35 m35Var = new m35();
        this.j0 = m35Var;
        nm0 nm0Var = new nm0(m35Var, m35Var, m35Var);
        this.k0 = nm0Var;
        nm0Var.h = new wqc(za7Var);
        nm0Var.i = za7Var;
        fb7 fb7Var = new fb7(this, context, nvbVar);
        this.G = fb7Var;
        fb7Var.setClipToPadding(false);
        za7Var.addView(fb7Var, n0f.e(-1, -1, yt7.D1));
        pm4 pm4Var = new pm4(this);
        WeakHashMap weakHashMap = gpc.a;
        yoc.i(za7Var, pm4Var);
        gb7 gb7Var = new gb7(this, context, nvbVar);
        this.K = gb7Var;
        gb7Var.setOnClickListener(new View.OnClickListener(this) { // from class: ya7
            public final /* synthetic */ kb7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                kb7 kb7Var = this.b;
                switch (b3) {
                    case 0:
                        kb7Var.onBackPressed();
                        break;
                    default:
                        kb7Var.onBackPressed();
                        break;
                }
            }
        });
        gb7Var.setOnItemClickListener(new hk4(this, (byte) 12));
        gb7Var.setOnScrollListener(new lq2(this, (byte) 27));
        gb7Var.setItemAnimator(new ib7(null, gb7Var, nvbVar));
        r87 r87Var = new r87(this, (byte) 2);
        this.M = r87Var;
        byte b3 = 10;
        r87Var.O = new gs1(this, b3);
        gb7Var.setLayoutManager(r87Var);
        gb7Var.i(new hs1(b3));
        xm2 xm2Var = new xm2(this, context, nvbVar, b);
        this.L = xm2Var;
        gb7Var.setAdapter(xm2Var);
        gb7Var.setVerticalScrollBarEnabled(false);
        gb7Var.setOverScrollMode(2);
        fb7Var.addView(gb7Var, n0f.c(-2.0f, -1));
        za7 za7Var2 = new za7(this, context, b2);
        this.H = za7Var2;
        za7Var.addView(za7Var2, n0f.c(-1.0f, -1));
        this.a0 = new ab7(this, za7Var2, i);
    }

    public final void a(e eVar) {
        d73 d73Var;
        if (this.e0 != null || eVar == null) {
            return;
        }
        int i = this.c;
        qh7.s1(i).E0();
        FrameLayout frameLayout = new FrameLayout(this.a);
        this.d0 = frameLayout;
        frameLayout.setClipChildren(false);
        this.d0.setClipToPadding(false);
        this.d0.setPadding(0, 0, 0, ul.M(24.0f));
        cb7 cb7Var = new cb7(5, this.c, this.b, getContext(), null);
        this.e0 = cb7Var;
        cb7Var.setClipChildren(false);
        this.e0.setClipToPadding(false);
        this.e0.setPadding(ul.M(4.0f), ul.M(22.0f), ul.M(4.0f), ul.M(22.0f));
        this.e0.setDelegate(new db7(this, eVar));
        this.e0.setTop(false);
        this.e0.setClipChildren(false);
        this.e0.setClipToPadding(false);
        this.e0.setVisibility(0);
        this.e0.setHint(fg6.M0(2131754436, null));
        this.e0.setBubbleOffset(ul.M(-25.0f));
        this.e0.setMiniBubblesOffset(ul.M(2.0f));
        this.G.addView(this.d0, n0f.d(-2, 300.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        this.d0.addView(this.e0, n0f.d(-1, 116.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        this.e0.setScaleY(0.4f);
        this.e0.setScaleX(0.4f);
        this.e0.setAlpha(0.0f);
        TLRPC.messages_AvailableEffects messages_availableeffects = qh7.s1(i).b5;
        if (messages_availableeffects == null || messages_availableeffects.effects.isEmpty()) {
            yt7.f(i).b(this, yt7.x3);
        } else {
            u();
        }
        cb7 cb7Var2 = this.e0;
        if (cb7Var2 != null && !cb7Var2.h1) {
            cb7Var2.h1 = true;
            cb7Var2.i1 = true;
            h73 h73Var = cb7Var2.y0;
            if (h73Var != null && (d73Var = h73Var.m) != null && !d73Var.M1) {
                d73Var.M1 = true;
                d73Var.N1 = true;
                o7a o7aVar = d73Var.i0;
                if (o7aVar != null) {
                    o7aVar.invalidate();
                }
                e7a e7aVar = d73Var.j0;
                if (e7aVar != null) {
                    e7aVar.invalidate();
                }
            }
        }
        new c26(this.F, false, new cm3(this, (byte) 29));
    }

    public final void b(int[] iArr) {
        jy jyVar = this.n0;
        if (jyVar == null) {
            this.W.getLocationOnScreen(iArr);
            iArr[0] = f10.A(6.0f, this.W.getWidth() - this.W.l(), iArr[0]);
            return;
        }
        int[] iArr2 = (int[]) jyVar.c;
        kvc kvcVar = (kvc) jyVar.d;
        if (!jyVar.b || (!kvcVar.H3 && kvcVar.isAttachedToWindow() && !kvcVar.l0.isEmpty())) {
            int[] iArr3 = kvcVar.I3;
            RectF rectF = kvcVar.l0;
            kvcVar.getLocationOnScreen(iArr3);
            iArr2[0] = (int) (rectF.centerX() + iArr3[0]);
            iArr2[1] = (int) (rectF.centerY() + iArr3[1]);
            jyVar.b = true;
        }
        int i = iArr2[0];
        int[] iArr4 = this.o0;
        iArr4[0] = i;
        iArr4[1] = iArr2[1];
        iArr[0] = ul.M(22.0f) + ((i - this.W.l()) - ul.M(6.0f));
        iArr[1] = ul.M(22.0f) + (iArr4[1] - this.W.getHeight());
    }

    public final void c(Runnable runnable, boolean z) {
        cb7 cb7Var;
        ViewGroup viewGroup;
        ValueAnimator valueAnimator = this.z0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        boolean z2 = z && (viewGroup = this.Z) != null && (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout);
        if (z2) {
            o8.i((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.Z);
        }
        if (!z && (cb7Var = this.e0) != null && this.f0) {
            cb7Var.b();
            if (this.e0.getReactionsWindow() != null && this.e0.getReactionsWindow().a != null) {
                this.e0.getReactionsWindow().a.animate().alpha(0.0f).setDuration(180L).start();
            }
            this.e0.animate().alpha(0.01f).translationY(-ul.M(12.0f)).scaleX(0.6f).scaleY(0.6f).setDuration(180L).start();
        }
        this.w = true;
        this.s = !z;
        this.K.invalidate();
        this.x = true;
        this.y = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E, z ? 1.0f : 0.0f);
        this.z0 = ofFloat;
        ofFloat.addUpdateListener(new g30((byte) 6, this, z2));
        this.z0.addListener(new x5(this, z, z2, runnable));
        this.z0.setInterpolator(n63.h);
        this.z0.setDuration(350L);
        this.z0.start();
    }

    public final void d(k97 k97Var) {
        f97 j = j(k97Var);
        if (j == null) {
            e(k97Var);
            return;
        }
        j.a();
        ArrayList arrayList = j.d;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            e((k97) obj);
        }
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.messages_AvailableEffects messages_availableeffects;
        if (i != yt7.x3 || (messages_availableeffects = qh7.s1(this.c).b5) == null || messages_availableeffects.effects.isEmpty()) {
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
        bb7 bb7Var = this.X;
        if (bb7Var != null) {
            bb7Var.invalidate();
        }
        h02 h02Var = this.W;
        if (h02Var != null) {
            h02Var.invalidate();
        }
        c(new va7(this, (byte) 2), false);
        this.F.invalidate();
        yt7.f(this.c).n(this, yt7.x3);
    }

    public final void e(k97 k97Var) {
        qd2 qd2Var;
        gb7 gb7Var = this.K;
        if (gb7Var == null) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= gb7Var.getChildCount()) {
                qd2Var = null;
                break;
            }
            View childAt = gb7Var.getChildAt(i2);
            if (childAt instanceof qd2) {
                qd2Var = (qd2) childAt;
                if (qd2Var.getMessageObject() == k97Var) {
                    break;
                }
            }
            i2++;
        }
        qd2 qd2Var2 = qd2Var;
        int i3 = -1;
        while (true) {
            ArrayList arrayList = this.N;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) == k97Var) {
                i3 = (arrayList.size() - 1) - i;
            }
            i++;
        }
        if (qd2Var2 == null) {
            gb7Var.getAdapter().g(i3);
            return;
        }
        k97Var.M1 = true;
        qd2Var2.w3(k97Var, qd2Var2.getCurrentMessagesGroup(), qd2Var2.I2(), qd2Var2.J2(), qd2Var2.A2(), false);
        gb7Var.getAdapter().g(i3);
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
        zwa.f(false);
        zwa zwaVar = this.i0;
        if (zwaVar != null) {
            zwaVar.b(this.F);
        }
        super.dismiss();
        yt7.f(this.c).n(this, yt7.x3);
    }

    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        if (this.C0 == null || this.D0 == null) {
            return;
        }
        float f5 = (f + f3) / 2.0f;
        float f6 = (f2 + f4) / 2.0f;
        float M = ul.M(28.0f) + this.C0.c;
        float M2 = ul.M(32.0f);
        RectF rectF = ul.P;
        float f7 = M / 2.0f;
        float f8 = f5 - f7;
        float f9 = M2 / 2.0f;
        rectF.set(f8, f6 - f9, f5 + f7, f6 + f9);
        canvas.save();
        canvas.drawRoundRect(rectF, f9, f9, this.D0);
        this.C0.c(f8 + ul.M(14.0f), f6, 1.0f, -1, canvas);
        canvas.restore();
    }

    public final long i() {
        k97 messageObject;
        if (this.q0 || this.e0 == null) {
            return 0L;
        }
        if (this.l0 != null) {
            this.q0 = true;
            return this.I;
        }
        qd2 qd2Var = this.Q;
        if (qd2Var == null || (messageObject = qd2Var.getMessageObject()) == null) {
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

    public final f97 j(k97 k97Var) {
        if (k97Var.d1() == 0) {
            return null;
        }
        f97 f97Var = (f97) this.P.f(k97Var.d1());
        if (f97Var == null || (f97Var.d.size() > 1 && f97Var.d(k97Var) != null)) {
            return f97Var;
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
        r87 r87Var;
        gb7 gb7Var = this.K;
        if (gb7Var == null || gb7Var.getAdapter() == null || (r87Var = this.M) == null) {
            return;
        }
        int b = gb7Var.getAdapter().b();
        r87Var.h1(z ? b > 10 ? b % 10 : 0 : b - 1, ul.M(12.0f), z);
        this.A0 = z;
    }

    public final void o(boolean z, float f) {
        jy jyVar = this.n0;
        if (jyVar != null) {
            kvc kvcVar = (kvc) jyVar.d;
            kvcVar.H3 = z;
            kvcVar.invalidate();
        } else {
            h02 h02Var = this.W;
            if (h02Var != null) {
                if (z) {
                    f = 0.0f;
                }
                h02Var.setAlpha(f);
            }
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        if (this.b0) {
            ul.v1(getCurrentFocus());
            this.b0 = false;
            return;
        }
        cb7 cb7Var = this.e0;
        if (cb7Var == null || cb7Var.getReactionsWindow() == null) {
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
        za7 za7Var = this.F;
        setContentView(za7Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = yt7.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 16;
        attributes.flags = i | (-1945959040);
        window.setAttributes(attributes);
        za7Var.setSystemUiVisibility(256);
        ul.l3(za7Var, !svb.I.o());
    }

    public final void p(long j) {
        TLRPC.TL_availableEffect Z0;
        this.I = j;
        boolean i = this.P.i();
        ArrayList arrayList = this.N;
        int size = (i || arrayList.size() < 10) ? 0 : arrayList.size() % 10;
        k97 k97Var = (size < 0 || size >= arrayList.size()) ? null : (k97) arrayList.get(size);
        if (k97Var != null) {
            TLRPC.Message message = k97Var.k;
            message.flags2 |= 4;
            message.effect = j;
        }
        if (this.e0 == null || (Z0 = qh7.s1(this.c).Z0(j)) == null) {
            return;
        }
        this.e0.setSelectedReactionAnimated(wb9.e(Z0));
    }

    public final void q(sy5 sy5Var) {
        int i = svb.E8;
        nvb nvbVar = this.b;
        sy5Var.W(svb.r1(0.06f, svb.w0(i, nvbVar)));
        sy5Var.T(this.k0, c2e.k(nvbVar), false);
        ViewGroup viewGroup = sy5Var.H;
        this.Z = viewGroup;
        this.G.addView(viewGroup, n0f.c(-2.0f, -2));
    }

    public final void r(ArrayList arrayList) {
        qm6 qm6Var;
        qd2 qd2Var;
        int i;
        int i2;
        qd2 qd2Var2;
        ArrayList arrayList2;
        f97 f97Var;
        int i3 = 0;
        while (true) {
            int size = arrayList.size();
            qm6Var = this.P;
            if (i3 >= size) {
                break;
            }
            k97 k97Var = (k97) arrayList.get(i3);
            if (k97Var.A2()) {
                f97 f97Var2 = (f97) qm6Var.f(k97Var.e1());
                if (f97Var2 == null) {
                    f97Var2 = new f97();
                    f97Var2.n = false;
                    long d1 = k97Var.d1();
                    f97Var2.a = d1;
                    qm6Var.k(d1, f97Var2);
                }
                ArrayList arrayList3 = f97Var2.d;
                if (f97Var2.d(k97Var) == null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= arrayList3.size()) {
                            arrayList3.add(k97Var);
                            break;
                        } else if (((k97) arrayList3.get(i4)).f1() != k97Var.f1()) {
                            i4++;
                        }
                    }
                }
            } else if (k97Var.e1() != 0) {
                k97Var.k.grouped_id = 0L;
                k97Var.e = 0L;
            }
            i3++;
        }
        for (int i5 = 0; i5 < qm6Var.m(); i5++) {
            ((f97) qm6Var.n(i5)).a();
        }
        ArrayList arrayList4 = this.N;
        arrayList4.addAll(arrayList);
        int i6 = 0;
        while (i6 < arrayList4.size()) {
            int i7 = this.O;
            k97 k97Var2 = (k97) arrayList4.get(i6);
            if (getContext() == null) {
                i = i6;
                i2 = 0;
            } else {
                qd2 qd2Var3 = this.B0;
                if (qd2Var3 == null) {
                    qd2 qd2Var4 = new qd2(getContext(), this.c, true, null, this.b);
                    this.B0 = qd2Var4;
                    qd2Var = qd2Var4;
                } else {
                    qd2Var = qd2Var3;
                }
                qd2Var.h6 = false;
                qd2Var.j6 = false;
                qd2Var.k6 = false;
                qd2Var.l6 = false;
                qd2Var.m6 = false;
                f97 f97Var3 = (f97) qm6Var.f(k97Var2.d1());
                am amVar = qd2Var.T0;
                amVar.p0 = true;
                ImageReceiver imageReceiver = qd2Var.C7;
                imageReceiver.p0 = true;
                ImageReceiver imageReceiver2 = qd2Var.V7;
                imageReceiver2.p0 = true;
                ImageReceiver imageReceiver3 = qd2Var.H7;
                imageReceiver3.p0 = true;
                if (f97Var3 != null) {
                    ArrayList arrayList5 = f97Var3.d;
                    if (arrayList5.size() != 1) {
                        if (arrayList5.size() != f97Var3.f.size()) {
                            f97Var3.a();
                        }
                        qd2Var.vd = 0;
                        int i8 = 0;
                        i2 = 0;
                        while (i8 < arrayList5.size()) {
                            k97 k97Var3 = (k97) arrayList5.get(i8);
                            c97 d = f97Var3.d(k97Var3);
                            if (d == null || (d.l & 4) == 0) {
                                f97 f97Var4 = f97Var3;
                                qd2Var2 = qd2Var;
                                arrayList2 = arrayList5;
                                f97Var = f97Var4;
                            } else {
                                qd2 qd2Var5 = qd2Var;
                                arrayList2 = arrayList5;
                                f97Var = f97Var3;
                                qd2Var5.v3(k97Var3, f97Var, false, false, false, false);
                                qd2Var2 = qd2Var5;
                                i2 += qd2Var2.d7;
                            }
                            i8++;
                            f97 f97Var5 = f97Var;
                            arrayList5 = arrayList2;
                            qd2Var = qd2Var2;
                            f97Var3 = f97Var5;
                        }
                        i = i6;
                    }
                }
                i = i6;
                qd2Var.v3(k97Var2, f97Var3, false, false, false, false);
                amVar.p0 = false;
                imageReceiver.p0 = false;
                imageReceiver2.p0 = false;
                imageReceiver3.p0 = false;
                qd2Var.Q3();
                i2 = qd2Var.d7;
            }
            this.O = Math.max(i7, i2);
            i6 = i + 1;
        }
        gb7 gb7Var = this.K;
        gb7Var.getAdapter().f();
        int b = gb7Var.getAdapter().b();
        this.M.h1(b > 10 ? b % 10 : 0, ul.M(12.0f), true);
    }

    public final h02 s(h02 h02Var, boolean z, View.OnClickListener onClickListener) {
        this.W = h02Var;
        bb7 bb7Var = new bb7(this, getContext(), h02Var.d, this.b, h02Var, z);
        this.X = bb7Var;
        bb7Var.setScaleX(this.W.getScaleX());
        this.X.setScaleY(this.W.getScaleY());
        h02 h02Var2 = this.W;
        bb7 bb7Var2 = this.X;
        bb7Var2.H = h02Var2.H;
        bb7Var2.t0 = h02Var2.t0;
        bb7Var2.f0.t(h02Var2.f0.i, false, true);
        bb7Var2.g0 = h02Var2.g0;
        bb7Var2.setEmoji(h02Var2.n.f[0]);
        bb7Var2.i(h02Var2.x, h02Var2.w, true);
        bb7Var2.S.e(true, h02Var2.S.c);
        bb7Var2.F.e(true, h02Var2.F.c);
        int i = h02Var2.L;
        int i2 = h02Var2.M;
        bb7Var2.L = i;
        bb7Var2.M = i2;
        float f = h02Var2.P;
        float f2 = h02Var2.Q;
        bb7Var2.P = f;
        bb7Var2.Q = f2;
        this.X.S.e(true, h02Var.S.c);
        this.X.setOnClickListener(onClickListener);
        this.G.addView(this.X, new ViewGroup.LayoutParams(h02Var.getWidth(), h02Var.getHeight()));
        h02 h02Var3 = this.W;
        h02Var.getHeight();
        this.Y = h02Var3.m();
        b(this.r0);
        return this.X;
    }

    @Override // android.app.Dialog
    public final void show() {
        if (ul.M1(getContext())) {
            zwa.f(true);
            super.show();
            final float alpha = this.W.getAlpha();
            o(true, alpha);
            o1a.d(new fkc() { // from class: xa7
                @Override // fkc
                public final void a(Object obj, Object obj2) {
                    kb7 kb7Var = kb7.this;
                    kb7Var.o(false, alpha);
                    kb7Var.e = (Bitmap) obj;
                    Paint paint = new Paint(1);
                    kb7Var.h = paint;
                    Bitmap bitmap = kb7Var.e;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                    kb7Var.f = bitmapShader;
                    paint.setShader(bitmapShader);
                    kb7Var.n = new Matrix();
                    m35 m35Var = kb7Var.j0;
                    m35Var.b((Bitmap) obj2);
                    yl0.d(m35Var, kb7Var.F);
                    ViewGroup viewGroup = kb7Var.Z;
                    if (viewGroup != null) {
                        viewGroup.invalidate();
                    }
                }
            });
            za7 za7Var = this.H;
            if (za7Var != null) {
                za7Var.bringToFront();
            }
            c(null, true);
        }
    }

    public final void t(long j) {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        this.C0 = j > 0 ? new hsb(c7b.b1(false, fg6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, ul.o()) : null;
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
            k97 k97Var = (k97) arrayList.get(i);
            if (k97Var != null && (message = k97Var.k) != null && (messageMedia = message.media) != null) {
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
        this.e0.animate().scaleY(1.0f).scaleX(1.0f).alpha(1.0f).setDuration(420L).setInterpolator(n63.h).start();
        this.e0.p(false);
    }

    public void m(long j) {
    }
}
