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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class fk7 extends Dialog implements f38 {
    public float A0;
    public final Rect B0;
    public ValueAnimator C0;
    public boolean D0;
    public eg2 E0;
    public z4c F0;
    public Paint G0;
    public float H;
    public final uj7 I;
    public final ak7 J;
    public final uj7 K;
    public long L;
    public pn M;
    public final bk7 N;
    public final tp2 O;
    public final mh7 P;
    public final ArrayList Q;
    public int R;
    public final mv6 S;
    public eg2 T;
    public int U;
    public w02 V;
    public final Paint W;
    public c X;
    public mz1 Y;
    public g22 Z;
    public final Context a;
    public wj7 a0;
    public final h8c b;
    public int b0;
    public final int c;
    public ViewGroup c0;
    public b36 d;
    public final vj7 d0;
    public Bitmap e;
    public boolean e0;
    public BitmapShader f;
    public float f0;
    public FrameLayout g0;
    public Paint h;
    public xj7 h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public final x8b l0;
    public final gb5 m0;
    public Matrix n;
    public final ko0 n0;
    public RectF o0;
    public vq4 p0;
    public tz q0;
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
    public eg2 y0;
    public float z0;

    public fk7(Context context, h8c h8cVar) {
        super(context, R.style.TransparentDialog);
        int i = hwc.w0;
        this.c = i;
        this.d = b36.e;
        this.Q = new ArrayList();
        this.S = new mv6();
        final byte b = 1;
        this.W = new Paint(1);
        this.r0 = new int[2];
        this.u0 = new int[2];
        this.v0 = new float[4];
        final byte b2 = 0;
        this.x0 = false;
        this.B0 = new Rect();
        this.a = context;
        this.b = h8cVar;
        cn.T(getWindow());
        uj7 uj7Var = new uj7(this, context, b);
        this.I = uj7Var;
        this.l0 = x8b.d(1, uj7Var, uj7Var);
        uj7Var.setOnClickListener(new View.OnClickListener(this) { // from class: tj7
            public final /* synthetic */ fk7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                fk7 fk7Var = this.b;
                switch (b3) {
                    case 0:
                        fk7Var.onBackPressed();
                        break;
                    default:
                        fk7Var.onBackPressed();
                        break;
                }
            }
        });
        uj7Var.getViewTreeObserver().addOnGlobalFocusChangeListener(new kb2(this, b));
        gb5 gb5Var = new gb5();
        this.m0 = gb5Var;
        ko0 ko0Var = new ko0(gb5Var, gb5Var, gb5Var);
        this.n0 = ko0Var;
        ko0Var.h = new c6d(uj7Var);
        ko0Var.i = uj7Var;
        ak7 ak7Var = new ak7(this, context, h8cVar);
        this.J = ak7Var;
        ak7Var.setClipToPadding(false);
        uj7Var.addView(ak7Var, mgf.e(-1, -1, j38.D1));
        oo4 oo4Var = new oo4((Object) this, (byte) 19);
        WeakHashMap weakHashMap = m4d.a;
        e4d.i(uj7Var, oo4Var);
        bk7 bk7Var = new bk7(this, context, h8cVar);
        this.N = bk7Var;
        bk7Var.setOnClickListener(new View.OnClickListener(this) { // from class: tj7
            public final /* synthetic */ fk7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                fk7 fk7Var = this.b;
                switch (b3) {
                    case 0:
                        fk7Var.onBackPressed();
                        break;
                    default:
                        fk7Var.onBackPressed();
                        break;
                }
            }
        });
        bk7Var.setOnItemClickListener(new ep4(this, (byte) 14));
        bk7Var.setOnScrollListener(new bt2(this, (byte) 29));
        bk7Var.setItemAnimator(new dk7(null, bk7Var, h8cVar));
        mh7 mh7Var = new mh7(this, (byte) 2);
        this.P = mh7Var;
        mh7Var.O = new wt0(this, (byte) 11);
        bk7Var.setLayoutManager(mh7Var);
        bk7Var.i(new ym3((byte) 9));
        tp2 tp2Var = new tp2(this, context, h8cVar, b);
        this.O = tp2Var;
        bk7Var.setAdapter(tp2Var);
        bk7Var.setVerticalScrollBarEnabled(false);
        bk7Var.setOverScrollMode(2);
        ak7Var.addView(bk7Var, mgf.c(-2.0f, -1));
        uj7 uj7Var2 = new uj7(this, context, b2);
        this.K = uj7Var2;
        uj7Var.addView(uj7Var2, mgf.c(-1.0f, -1));
        this.d0 = new vj7(this, uj7Var2, i);
    }

    public final void a(e eVar) {
        ca3 ca3Var;
        if (this.h0 != null || eVar == null) {
            return;
        }
        int i = this.c;
        pq7.v1(i).F0();
        FrameLayout frameLayout = new FrameLayout(this.a);
        this.g0 = frameLayout;
        frameLayout.setClipChildren(false);
        this.g0.setClipToPadding(false);
        this.g0.setPadding(0, 0, 0, cn.M(24.0f));
        xj7 xj7Var = new xj7(5, this.c, this.b, getContext(), null);
        this.h0 = xj7Var;
        xj7Var.setClipChildren(false);
        this.h0.setClipToPadding(false);
        this.h0.setPadding(cn.M(4.0f), cn.M(22.0f), cn.M(4.0f), cn.M(22.0f));
        this.h0.setDelegate(new yj7(this, eVar));
        this.h0.setTop(false);
        this.h0.setClipChildren(false);
        this.h0.setClipToPadding(false);
        this.h0.setVisibility(0);
        this.h0.setHint(xo6.M0(2131754436, null));
        this.h0.setBubbleOffset(cn.M(-25.0f));
        this.h0.setMiniBubblesOffset(cn.M(2.0f));
        this.J.addView(this.g0, mgf.d(-2, 300.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        this.g0.addView(this.h0, mgf.d(-1, 116.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        this.h0.setScaleY(0.4f);
        this.h0.setScaleX(0.4f);
        this.h0.setAlpha(0.0f);
        TLRPC.messages_AvailableEffects messages_availableeffects = pq7.v1(i).f5;
        if (messages_availableeffects == null || messages_availableeffects.effects.isEmpty()) {
            j38.f(i).b(this, j38.A3);
        } else {
            u();
        }
        xj7 xj7Var2 = this.h0;
        if (xj7Var2 != null && !xj7Var2.k1) {
            xj7Var2.k1 = true;
            xj7Var2.l1 = true;
            ga3 ga3Var = xj7Var2.B0;
            if (ga3Var != null && (ca3Var = ga3Var.m) != null && !ca3Var.P1) {
                ca3Var.P1 = true;
                ca3Var.Q1 = true;
                via viaVar = ca3Var.l0;
                if (viaVar != null) {
                    viaVar.invalidate();
                }
                kia kiaVar = ca3Var.m0;
                if (kiaVar != null) {
                    kiaVar.invalidate();
                }
            }
        }
        new sa6(this.I, false, new sj7(this, (byte) 0));
    }

    public final void b(int[] iArr) {
        tz tzVar = this.q0;
        if (tzVar == null) {
            this.Z.getLocationOnScreen(iArr);
            iArr[0] = ds1.h(6.0f, this.Z.getWidth() - this.Z.l(), iArr[0]);
            return;
        }
        int[] iArr2 = (int[]) tzVar.c;
        vad vadVar = (vad) tzVar.d;
        if (!tzVar.b || (!vadVar.O3 && vadVar.isAttachedToWindow() && !vadVar.V1.isEmpty())) {
            int[] iArr3 = vadVar.P3;
            RectF rectF = vadVar.V1;
            vadVar.getLocationOnScreen(iArr3);
            iArr2[0] = (int) (rectF.centerX() + iArr3[0]);
            iArr2[1] = (int) (rectF.centerY() + iArr3[1]);
            tzVar.b = true;
        }
        int i = iArr2[0];
        int[] iArr4 = this.r0;
        iArr4[0] = i;
        iArr4[1] = iArr2[1];
        iArr[0] = cn.M(22.0f) + ((i - this.Z.l()) - cn.M(6.0f));
        iArr[1] = cn.M(22.0f) + (iArr4[1] - this.Z.getHeight());
    }

    public final void c(Runnable runnable, boolean z) {
        xj7 xj7Var;
        ViewGroup viewGroup;
        ValueAnimator valueAnimator = this.C0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        boolean z2 = z && (viewGroup = this.c0) != null && (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout);
        if (z2) {
            o8.i((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c0);
        }
        if (!z && (xj7Var = this.h0) != null && this.i0) {
            xj7Var.b();
            if (this.h0.getReactionsWindow() != null && this.h0.getReactionsWindow().a != null) {
                this.h0.getReactionsWindow().a.animate().alpha(0.0f).setDuration(180L).start();
            }
            this.h0.animate().alpha(0.01f).translationY(-cn.M(12.0f)).scaleX(0.6f).scaleY(0.6f).setDuration(180L).start();
        }
        this.w = true;
        this.s = !z;
        this.N.invalidate();
        this.x = true;
        this.y = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.H, z ? 1.0f : 0.0f);
        this.C0 = ofFloat;
        ofFloat.addUpdateListener(new v40((byte) 6, this, z2));
        this.C0.addListener(new x5(this, z, z2, runnable));
        this.C0.setInterpolator(m93.h);
        this.C0.setDuration(350L);
        this.C0.start();
    }

    public final void d(fi7 fi7Var) {
        ai7 j = j(fi7Var);
        if (j == null) {
            e(fi7Var);
            return;
        }
        j.a();
        ArrayList arrayList = j.d;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            e((fi7) obj);
        }
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.messages_AvailableEffects messages_availableeffects;
        if (i != j38.A3 || (messages_availableeffects = pq7.v1(this.c).f5) == null || messages_availableeffects.effects.isEmpty()) {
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
        wj7 wj7Var = this.a0;
        if (wj7Var != null) {
            wj7Var.invalidate();
        }
        g22 g22Var = this.Z;
        if (g22Var != null) {
            g22Var.invalidate();
        }
        c(new pj7(this, (byte) 2), false);
        this.I.invalidate();
        j38.f(this.c).n(this, j38.A3);
    }

    public final void e(fi7 fi7Var) {
        eg2 eg2Var;
        bk7 bk7Var = this.N;
        if (bk7Var == null) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= bk7Var.getChildCount()) {
                eg2Var = null;
                break;
            }
            View childAt = bk7Var.getChildAt(i2);
            if (childAt instanceof eg2) {
                eg2Var = (eg2) childAt;
                if (eg2Var.getMessageObject() == fi7Var) {
                    break;
                }
            }
            i2++;
        }
        eg2 eg2Var2 = eg2Var;
        int i3 = -1;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) == fi7Var) {
                i3 = (arrayList.size() - 1) - i;
            }
            i++;
        }
        if (eg2Var2 == null) {
            bk7Var.getAdapter().g(i3);
            return;
        }
        fi7Var.M1 = true;
        eg2Var2.L3(fi7Var, eg2Var2.getCurrentMessagesGroup(), eg2Var2.U2(), eg2Var2.V2(), eg2Var2.L2());
        bk7Var.getAdapter().g(i3);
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
        x8b.f(false);
        x8b x8bVar = this.l0;
        if (x8bVar != null) {
            x8bVar.b(this.I);
        }
        super.dismiss();
        j38.f(this.c).n(this, j38.A3);
    }

    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        if (this.F0 == null || this.G0 == null) {
            return;
        }
        float f5 = (f + f3) / 2.0f;
        float f6 = (f2 + f4) / 2.0f;
        float M = cn.M(28.0f) + this.F0.c;
        float M2 = cn.M(32.0f);
        RectF rectF = cn.P;
        float f7 = M / 2.0f;
        float f8 = f5 - f7;
        float f9 = M2 / 2.0f;
        rectF.set(f8, f6 - f9, f5 + f7, f6 + f9);
        canvas.save();
        canvas.drawRoundRect(rectF, f9, f9, this.G0);
        this.F0.c(f8 + cn.M(14.0f), f6, 1.0f, -1, canvas);
        canvas.restore();
    }

    public final long i() {
        fi7 messageObject;
        if (this.t0 || this.h0 == null) {
            return 0L;
        }
        if (this.o0 != null) {
            this.t0 = true;
            return this.L;
        }
        eg2 eg2Var = this.T;
        if (eg2Var == null || (messageObject = eg2Var.getMessageObject()) == null) {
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

    public final ai7 j(fi7 fi7Var) {
        if (fi7Var.g1() == 0) {
            return null;
        }
        ai7 ai7Var = (ai7) this.S.f(fi7Var.g1());
        if (ai7Var == null || (ai7Var.d.size() > 1 && ai7Var.e(fi7Var) != null)) {
            return ai7Var;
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
        mh7 mh7Var;
        bk7 bk7Var = this.N;
        if (bk7Var == null || bk7Var.getAdapter() == null || (mh7Var = this.P) == null) {
            return;
        }
        int b = bk7Var.getAdapter().b();
        mh7Var.h1(z ? b > 10 ? b % 10 : 0 : b - 1, cn.M(12.0f), z);
        this.D0 = z;
    }

    public final void o(boolean z, float f) {
        tz tzVar = this.q0;
        if (tzVar != null) {
            vad vadVar = (vad) tzVar.d;
            vadVar.O3 = z;
            vadVar.invalidate();
        } else {
            g22 g22Var = this.Z;
            if (g22Var != null) {
                if (z) {
                    f = 0.0f;
                }
                g22Var.setAlpha(f);
            }
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        if (this.e0) {
            cn.x1(getCurrentFocus());
            this.e0 = false;
            return;
        }
        xj7 xj7Var = this.h0;
        if (xj7Var == null || xj7Var.getReactionsWindow() == null) {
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
        uj7 uj7Var = this.I;
        setContentView(uj7Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = j38.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 16;
        attributes.flags = i | (-1945959040);
        window.setAttributes(attributes);
        uj7Var.setSystemUiVisibility(256);
        cn.n3(uj7Var, !l8c.I.o());
    }

    public final void p(long j) {
        TLRPC.TL_availableEffect a1;
        this.L = j;
        boolean i = this.S.i();
        ArrayList arrayList = this.Q;
        int size = (i || arrayList.size() < 10) ? 0 : arrayList.size() % 10;
        fi7 fi7Var = (size < 0 || size >= arrayList.size()) ? null : (fi7) arrayList.get(size);
        if (fi7Var != null) {
            TLRPC.Message message = fi7Var.k;
            message.flags2 |= 4;
            message.effect = j;
        }
        if (this.h0 == null || (a1 = pq7.v1(this.c).a1(j)) == null) {
            return;
        }
        this.h0.setSelectedReactionAnimated(pm9.e(a1));
    }

    public final void q(g76 g76Var) {
        int i = l8c.y8;
        h8c h8cVar = this.b;
        g76Var.W(l8c.q1(0.06f, l8c.u0(i, h8cVar)));
        g76Var.T(this.n0, fie.k(h8cVar), false);
        ViewGroup viewGroup = g76Var.H;
        this.c0 = viewGroup;
        this.J.addView(viewGroup, mgf.c(-2.0f, -2));
    }

    public final void r(ArrayList arrayList) {
        mv6 mv6Var;
        eg2 eg2Var;
        int i;
        int i2;
        eg2 eg2Var2;
        ArrayList arrayList2;
        ai7 ai7Var;
        int i3 = 0;
        while (true) {
            int size = arrayList.size();
            mv6Var = this.S;
            if (i3 >= size) {
                break;
            }
            fi7 fi7Var = (fi7) arrayList.get(i3);
            if (fi7Var.J2()) {
                ai7 ai7Var2 = (ai7) mv6Var.f(fi7Var.h1());
                if (ai7Var2 == null) {
                    ai7Var2 = new ai7();
                    ai7Var2.n = false;
                    long g1 = fi7Var.g1();
                    ai7Var2.a = g1;
                    mv6Var.k(g1, ai7Var2);
                }
                ArrayList arrayList3 = ai7Var2.d;
                if (ai7Var2.e(fi7Var) == null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= arrayList3.size()) {
                            arrayList3.add(fi7Var);
                            break;
                        } else if (((fi7) arrayList3.get(i4)).i1() != fi7Var.i1()) {
                            i4++;
                        }
                    }
                }
            } else if (fi7Var.h1() != 0) {
                fi7Var.k.grouped_id = 0L;
                fi7Var.e = 0L;
            }
            i3++;
        }
        for (int i5 = 0; i5 < mv6Var.m(); i5++) {
            ((ai7) mv6Var.n(i5)).a();
        }
        ArrayList arrayList4 = this.Q;
        arrayList4.addAll(arrayList);
        int i6 = 0;
        while (i6 < arrayList4.size()) {
            int i7 = this.R;
            fi7 fi7Var2 = (fi7) arrayList4.get(i6);
            if (getContext() == null) {
                i = i6;
                i2 = 0;
            } else {
                eg2 eg2Var3 = this.E0;
                if (eg2Var3 == null) {
                    eg2 eg2Var4 = new eg2(getContext(), this.c, true, null, this.b);
                    this.E0 = eg2Var4;
                    eg2Var = eg2Var4;
                } else {
                    eg2Var = eg2Var3;
                }
                eg2Var.l6 = false;
                eg2Var.n6 = false;
                eg2Var.o6 = false;
                eg2Var.p6 = false;
                eg2Var.q6 = false;
                ai7 ai7Var3 = (ai7) mv6Var.f(fi7Var2.g1());
                sf2 sf2Var = eg2Var.X0;
                sf2Var.s0 = true;
                sf2 sf2Var2 = eg2Var.I7;
                sf2Var2.s0 = true;
                ImageReceiver imageReceiver = eg2Var.b8;
                imageReceiver.s0 = true;
                ImageReceiver imageReceiver2 = eg2Var.N7;
                imageReceiver2.s0 = true;
                if (ai7Var3 != null) {
                    ArrayList arrayList5 = ai7Var3.d;
                    if (arrayList5.size() != 1) {
                        if (arrayList5.size() != ai7Var3.f.size()) {
                            ai7Var3.a();
                        }
                        eg2Var.ie = 0;
                        int i8 = 0;
                        i2 = 0;
                        while (i8 < arrayList5.size()) {
                            fi7 fi7Var3 = (fi7) arrayList5.get(i8);
                            xh7 e = ai7Var3.e(fi7Var3);
                            if (e == null || (e.l & 4) == 0) {
                                ai7 ai7Var4 = ai7Var3;
                                eg2Var2 = eg2Var;
                                arrayList2 = arrayList5;
                                ai7Var = ai7Var4;
                            } else {
                                eg2 eg2Var5 = eg2Var;
                                arrayList2 = arrayList5;
                                ai7Var = ai7Var3;
                                eg2Var5.K3(fi7Var3, ai7Var, false, false, false, false);
                                eg2Var2 = eg2Var5;
                                i2 += eg2Var2.j7;
                            }
                            i8++;
                            ai7 ai7Var5 = ai7Var;
                            arrayList5 = arrayList2;
                            eg2Var = eg2Var2;
                            ai7Var3 = ai7Var5;
                        }
                        i = i6;
                    }
                }
                i = i6;
                eg2Var.K3(fi7Var2, ai7Var3, false, false, false, false);
                sf2Var.s0 = false;
                sf2Var2.s0 = false;
                imageReceiver.s0 = false;
                imageReceiver2.s0 = false;
                eg2Var.i4();
                i2 = eg2Var.j7;
            }
            this.R = Math.max(i7, i2);
            i6 = i + 1;
        }
        bk7 bk7Var = this.N;
        bk7Var.getAdapter().f();
        int b = bk7Var.getAdapter().b();
        this.P.h1(b > 10 ? b % 10 : 0, cn.M(12.0f), true);
    }

    public final g22 s(g22 g22Var, boolean z, View.OnClickListener onClickListener) {
        this.Z = g22Var;
        wj7 wj7Var = new wj7(this, getContext(), g22Var.d, this.b, g22Var, z);
        this.a0 = wj7Var;
        wj7Var.setScaleX(this.Z.getScaleX());
        this.a0.setScaleY(this.Z.getScaleY());
        g22 g22Var2 = this.Z;
        wj7 wj7Var2 = this.a0;
        wj7Var2.K = g22Var2.K;
        wj7Var2.w0 = g22Var2.w0;
        wj7Var2.i0.t(g22Var2.i0.i, false, true);
        wj7Var2.j0 = g22Var2.j0;
        wj7Var2.setEmoji(g22Var2.n.f[0]);
        wj7Var2.i(g22Var2.x, g22Var2.w, true);
        wj7Var2.V.f(true, g22Var2.V.c);
        wj7Var2.I.f(true, g22Var2.I.c);
        int i = g22Var2.O;
        int i2 = g22Var2.P;
        wj7Var2.O = i;
        wj7Var2.P = i2;
        float f = g22Var2.S;
        float f2 = g22Var2.T;
        wj7Var2.S = f;
        wj7Var2.T = f2;
        this.a0.V.f(true, g22Var.V.c);
        this.a0.setOnClickListener(onClickListener);
        this.J.addView(this.a0, new ViewGroup.LayoutParams(g22Var.getWidth(), g22Var.getHeight()));
        g22 g22Var3 = this.Z;
        g22Var.getHeight();
        this.b0 = g22Var3.m();
        b(this.u0);
        return this.a0;
    }

    @Override // android.app.Dialog
    public final void show() {
        if (cn.O1(getContext())) {
            x8b.f(true);
            super.show();
            final float alpha = this.Z.getAlpha();
            o(true, alpha);
            qca.d(new dyc() { // from class: rj7
                @Override // dyc
                public final void a(Object obj, Object obj2) {
                    fk7 fk7Var = fk7.this;
                    fk7Var.o(false, alpha);
                    fk7Var.e = (Bitmap) obj;
                    Paint paint = new Paint(1);
                    fk7Var.h = paint;
                    Bitmap bitmap = fk7Var.e;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                    fk7Var.f = bitmapShader;
                    paint.setShader(bitmapShader);
                    fk7Var.n = new Matrix();
                    gb5 gb5Var = fk7Var.m0;
                    gb5Var.b((Bitmap) obj2);
                    vn0.d(gb5Var, fk7Var.I);
                    ViewGroup viewGroup = fk7Var.c0;
                    if (viewGroup != null) {
                        viewGroup.invalidate();
                    }
                }
            });
            uj7 uj7Var = this.K;
            if (uj7Var != null) {
                uj7Var.bringToFront();
            }
            c(null, true);
        }
    }

    public final void t(long j) {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        this.F0 = j > 0 ? new z4c(djb.j1(false, xo6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, cn.o()) : null;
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
            fi7 fi7Var = (fi7) arrayList.get(i);
            if (fi7Var != null && (message = fi7Var.k) != null && (messageMedia = message.media) != null) {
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
        this.h0.animate().scaleY(1.0f).scaleX(1.0f).alpha(1.0f).setDuration(420L).setInterpolator(m93.h).start();
        this.h0.p(false);
    }

    public void m(long j) {
    }
}
