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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public class ua7 extends Dialog implements as7 {
    public boolean A0;
    public md2 B0;
    public nqb C0;
    public Paint D0;
    public float E;
    public final ja7 F;
    public final pa7 G;
    public final ja7 H;
    public long I;
    public cm J;
    public final qa7 K;
    public final um2 L;
    public final b87 M;
    public final ArrayList N;
    public int O;
    public final bm6 P;
    public md2 Q;
    public int R;
    public wy1 S;
    public final Paint T;
    public c U;
    public mx1 V;
    public d02 W;
    public la7 X;
    public int Y;
    public ViewGroup Z;
    public final Context a;
    public final ka7 a0;
    public final stb b;
    public boolean b0;
    public final int c;
    public float c0;
    public gu5 d;
    public FrameLayout d0;
    public Bitmap e;
    public ma7 e0;
    public BitmapShader f;
    public boolean f0;
    public boolean g0;
    public Paint h;
    public boolean h0;
    public final eva i0;
    public final y25 j0;
    public final jm0 k0;
    public RectF l0;
    public qk4 m0;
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
    public md2 v0;
    public boolean w;
    public float w0;
    public boolean x;
    public float x0;
    public boolean y;
    public final Rect y0;
    public ValueAnimator z0;

    public ua7(Context context, stb stbVar) {
        super(context, R.style.TransparentDialog);
        int i = ygc.t0;
        this.c = i;
        this.d = gu5.e;
        this.N = new ArrayList();
        this.P = new bm6();
        final byte b = 1;
        this.T = new Paint(1);
        this.o0 = new int[2];
        this.r0 = new int[2];
        this.s0 = new float[4];
        final byte b2 = 0;
        this.u0 = false;
        this.y0 = new Rect();
        this.a = context;
        this.b = stbVar;
        pl.T(getWindow());
        ja7 ja7Var = new ja7(this, context, b);
        this.F = ja7Var;
        this.i0 = eva.d(1, ja7Var, ja7Var);
        ja7Var.setOnClickListener(new View.OnClickListener(this) { // from class: ia7
            public final /* synthetic */ ua7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                ua7 ua7Var = this.b;
                switch (b3) {
                    case 0:
                        ua7Var.onBackPressed();
                        break;
                    default:
                        ua7Var.onBackPressed();
                        break;
                }
            }
        });
        ja7Var.getViewTreeObserver().addOnGlobalFocusChangeListener(new e92(this, b));
        y25 y25Var = new y25();
        this.j0 = y25Var;
        jm0 jm0Var = new jm0(y25Var, y25Var, y25Var);
        this.k0 = jm0Var;
        jm0Var.h = new zoc(ja7Var);
        jm0Var.i = ja7Var;
        pa7 pa7Var = new pa7(this, context, stbVar);
        this.G = pa7Var;
        pa7Var.setClipToPadding(false);
        ja7Var.addView(pa7Var, sye.e(-1, -1, es7.D1));
        ap3 ap3Var = new ap3((Object) this, (byte) 18);
        WeakHashMap weakHashMap = knc.a;
        cnc.i(ja7Var, ap3Var);
        qa7 qa7Var = new qa7(this, context, stbVar);
        this.K = qa7Var;
        qa7Var.setOnClickListener(new View.OnClickListener(this) { // from class: ia7
            public final /* synthetic */ ua7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                ua7 ua7Var = this.b;
                switch (b3) {
                    case 0:
                        ua7Var.onBackPressed();
                        break;
                    default:
                        ua7Var.onBackPressed();
                        break;
                }
            }
        });
        qa7Var.setOnItemClickListener(new vj4(this, (byte) 12));
        qa7Var.setOnScrollListener(new hq2(this, (byte) 27));
        qa7Var.setItemAnimator(new sa7(null, qa7Var, stbVar));
        b87 b87Var = new b87(this, (byte) 2);
        this.M = b87Var;
        byte b3 = 10;
        b87Var.O = new bs1(this, b3);
        qa7Var.setLayoutManager(b87Var);
        qa7Var.i(new cs1(b3));
        um2 um2Var = new um2(this, context, stbVar, b);
        this.L = um2Var;
        qa7Var.setAdapter(um2Var);
        qa7Var.setVerticalScrollBarEnabled(false);
        qa7Var.setOverScrollMode(2);
        pa7Var.addView(qa7Var, sye.c(-2.0f, -1));
        ja7 ja7Var2 = new ja7(this, context, b2);
        this.H = ja7Var2;
        ja7Var.addView(ja7Var2, sye.c(-1.0f, -1));
        this.a0 = new ka7(this, ja7Var2, i);
    }

    public final void a(e eVar) {
        a73 a73Var;
        if (this.e0 != null || eVar == null) {
            return;
        }
        int i = this.c;
        ah7.s1(i).E0();
        FrameLayout frameLayout = new FrameLayout(this.a);
        this.d0 = frameLayout;
        frameLayout.setClipChildren(false);
        this.d0.setClipToPadding(false);
        this.d0.setPadding(0, 0, 0, pl.M(24.0f));
        ma7 ma7Var = new ma7(5, this.c, this.b, getContext(), null);
        this.e0 = ma7Var;
        ma7Var.setClipChildren(false);
        this.e0.setClipToPadding(false);
        this.e0.setPadding(pl.M(4.0f), pl.M(22.0f), pl.M(4.0f), pl.M(22.0f));
        this.e0.setDelegate(new na7(this, eVar));
        this.e0.setTop(false);
        this.e0.setClipChildren(false);
        this.e0.setClipToPadding(false);
        this.e0.setVisibility(0);
        this.e0.setHint(qf6.M0(2131754436, null));
        this.e0.setBubbleOffset(pl.M(-25.0f));
        this.e0.setMiniBubblesOffset(pl.M(2.0f));
        this.G.addView(this.d0, sye.d(-2, 300.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        this.d0.addView(this.e0, sye.d(-1, 116.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        this.e0.setScaleY(0.4f);
        this.e0.setScaleX(0.4f);
        this.e0.setAlpha(0.0f);
        TLRPC.messages_AvailableEffects messages_availableeffects = ah7.s1(i).Z4;
        if (messages_availableeffects == null || messages_availableeffects.effects.isEmpty()) {
            es7.f(i).b(this, es7.v3);
        } else {
            u();
        }
        ma7 ma7Var2 = this.e0;
        if (ma7Var2 != null && !ma7Var2.h1) {
            ma7Var2.h1 = true;
            ma7Var2.i1 = true;
            e73 e73Var = ma7Var2.y0;
            if (e73Var != null && (a73Var = e73Var.m) != null && !a73Var.M1) {
                a73Var.M1 = true;
                a73Var.N1 = true;
                v5a v5aVar = a73Var.i0;
                if (v5aVar != null) {
                    v5aVar.invalidate();
                }
                l5a l5aVar = a73Var.j0;
                if (l5aVar != null) {
                    l5aVar.invalidate();
                }
            }
        }
        new o16(this.F, false, new xl3(this, (byte) 29));
    }

    public final void b(int[] iArr) {
        ey eyVar = this.n0;
        if (eyVar == null) {
            this.W.getLocationOnScreen(iArr);
            iArr[0] = a10.A(6.0f, this.W.getWidth() - this.W.l(), iArr[0]);
            return;
        }
        int[] iArr2 = (int[]) eyVar.c;
        otc otcVar = (otc) eyVar.d;
        if (!eyVar.b || (!otcVar.H3 && otcVar.isAttachedToWindow() && !otcVar.l0.isEmpty())) {
            int[] iArr3 = otcVar.I3;
            RectF rectF = otcVar.l0;
            otcVar.getLocationOnScreen(iArr3);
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
        ma7 ma7Var;
        ViewGroup viewGroup;
        ValueAnimator valueAnimator = this.z0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        boolean z2 = z && (viewGroup = this.Z) != null && (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout);
        if (z2) {
            m8.i((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.Z);
        }
        if (!z && (ma7Var = this.e0) != null && this.f0) {
            ma7Var.b();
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
        this.z0.setInterpolator(k63.h);
        this.z0.setDuration(350L);
        this.z0.start();
    }

    public final void d(u87 u87Var) {
        p87 j = j(u87Var);
        if (j == null) {
            e(u87Var);
            return;
        }
        j.a();
        ArrayList arrayList = j.d;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            e((u87) obj);
        }
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.messages_AvailableEffects messages_availableeffects;
        if (i != es7.v3 || (messages_availableeffects = ah7.s1(this.c).Z4) == null || messages_availableeffects.effects.isEmpty()) {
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
        la7 la7Var = this.X;
        if (la7Var != null) {
            la7Var.invalidate();
        }
        d02 d02Var = this.W;
        if (d02Var != null) {
            d02Var.invalidate();
        }
        c(new fa7(this, (byte) 2), false);
        this.F.invalidate();
        es7.f(this.c).n(this, es7.v3);
    }

    public final void e(u87 u87Var) {
        md2 md2Var;
        qa7 qa7Var = this.K;
        if (qa7Var == null) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= qa7Var.getChildCount()) {
                md2Var = null;
                break;
            }
            View childAt = qa7Var.getChildAt(i2);
            if (childAt instanceof md2) {
                md2Var = (md2) childAt;
                if (md2Var.getMessageObject() == u87Var) {
                    break;
                }
            }
            i2++;
        }
        md2 md2Var2 = md2Var;
        int i3 = -1;
        while (true) {
            ArrayList arrayList = this.N;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) == u87Var) {
                i3 = (arrayList.size() - 1) - i;
            }
            i++;
        }
        if (md2Var2 == null) {
            qa7Var.getAdapter().g(i3);
            return;
        }
        u87Var.M1 = true;
        md2Var2.z3(u87Var, md2Var2.getCurrentMessagesGroup(), md2Var2.K2(), md2Var2.L2(), md2Var2.C2(), false);
        qa7Var.getAdapter().g(i3);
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
        eva.f(false);
        eva evaVar = this.i0;
        if (evaVar != null) {
            evaVar.b(this.F);
        }
        super.dismiss();
        es7.f(this.c).n(this, es7.v3);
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
        u87 messageObject;
        if (this.q0 || this.e0 == null) {
            return 0L;
        }
        if (this.l0 != null) {
            this.q0 = true;
            return this.I;
        }
        md2 md2Var = this.Q;
        if (md2Var == null || (messageObject = md2Var.getMessageObject()) == null) {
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

    public final p87 j(u87 u87Var) {
        if (u87Var.d1() == 0) {
            return null;
        }
        p87 p87Var = (p87) this.P.f(u87Var.d1());
        if (p87Var == null || (p87Var.d.size() > 1 && p87Var.d(u87Var) != null)) {
            return p87Var;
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
        b87 b87Var;
        qa7 qa7Var = this.K;
        if (qa7Var == null || qa7Var.getAdapter() == null || (b87Var = this.M) == null) {
            return;
        }
        int b = qa7Var.getAdapter().b();
        b87Var.h1(z ? b > 10 ? b % 10 : 0 : b - 1, pl.M(12.0f), z);
        this.A0 = z;
    }

    public final void o(boolean z, float f) {
        ey eyVar = this.n0;
        if (eyVar != null) {
            otc otcVar = (otc) eyVar.d;
            otcVar.H3 = z;
            otcVar.invalidate();
        } else {
            d02 d02Var = this.W;
            if (d02Var != null) {
                if (z) {
                    f = 0.0f;
                }
                d02Var.setAlpha(f);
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
        ma7 ma7Var = this.e0;
        if (ma7Var == null || ma7Var.getReactionsWindow() == null) {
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
        ja7 ja7Var = this.F;
        setContentView(ja7Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = es7.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 16;
        attributes.flags = i | (-1945959040);
        window.setAttributes(attributes);
        ja7Var.setSystemUiVisibility(256);
        pl.l3(ja7Var, !wtb.I.o());
    }

    public final void p(long j) {
        TLRPC.TL_availableEffect Z0;
        this.I = j;
        boolean i = this.P.i();
        ArrayList arrayList = this.N;
        int size = (i || arrayList.size() < 10) ? 0 : arrayList.size() % 10;
        u87 u87Var = (size < 0 || size >= arrayList.size()) ? null : (u87) arrayList.get(size);
        if (u87Var != null) {
            TLRPC.Message message = u87Var.k;
            message.flags2 |= 4;
            message.effect = j;
        }
        if (this.e0 == null || (Z0 = ah7.s1(this.c).Z0(j)) == null) {
            return;
        }
        this.e0.setSelectedReactionAnimated(ga9.e(Z0));
    }

    public final void q(dy5 dy5Var) {
        int i = wtb.E8;
        stb stbVar = this.b;
        dy5Var.W(wtb.p1(0.06f, wtb.v0(i, stbVar)));
        dy5Var.T(this.k0, h0e.k(stbVar), false);
        ViewGroup viewGroup = dy5Var.F;
        this.Z = viewGroup;
        this.G.addView(viewGroup, sye.c(-2.0f, -2));
    }

    public final void r(ArrayList arrayList) {
        bm6 bm6Var;
        md2 md2Var;
        int i;
        int i2;
        md2 md2Var2;
        ArrayList arrayList2;
        p87 p87Var;
        int i3 = 0;
        while (true) {
            int size = arrayList.size();
            bm6Var = this.P;
            if (i3 >= size) {
                break;
            }
            u87 u87Var = (u87) arrayList.get(i3);
            if (u87Var.A2()) {
                p87 p87Var2 = (p87) bm6Var.f(u87Var.e1());
                if (p87Var2 == null) {
                    p87Var2 = new p87();
                    p87Var2.n = false;
                    long d1 = u87Var.d1();
                    p87Var2.a = d1;
                    bm6Var.k(d1, p87Var2);
                }
                ArrayList arrayList3 = p87Var2.d;
                if (p87Var2.d(u87Var) == null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= arrayList3.size()) {
                            arrayList3.add(u87Var);
                            break;
                        } else if (((u87) arrayList3.get(i4)).f1() != u87Var.f1()) {
                            i4++;
                        }
                    }
                }
            } else if (u87Var.e1() != 0) {
                u87Var.k.grouped_id = 0L;
                u87Var.e = 0L;
            }
            i3++;
        }
        for (int i5 = 0; i5 < bm6Var.m(); i5++) {
            ((p87) bm6Var.n(i5)).a();
        }
        ArrayList arrayList4 = this.N;
        arrayList4.addAll(arrayList);
        int i6 = 0;
        while (i6 < arrayList4.size()) {
            int i7 = this.O;
            u87 u87Var2 = (u87) arrayList4.get(i6);
            if (getContext() == null) {
                i = i6;
                i2 = 0;
            } else {
                md2 md2Var3 = this.B0;
                if (md2Var3 == null) {
                    md2 md2Var4 = new md2(getContext(), this.c, true, null, this.b);
                    this.B0 = md2Var4;
                    md2Var = md2Var4;
                } else {
                    md2Var = md2Var3;
                }
                md2Var.i6 = false;
                md2Var.k6 = false;
                md2Var.l6 = false;
                md2Var.m6 = false;
                md2Var.n6 = false;
                p87 p87Var3 = (p87) bm6Var.f(u87Var2.d1());
                vl vlVar = md2Var.U0;
                vlVar.p0 = true;
                ImageReceiver imageReceiver = md2Var.D7;
                imageReceiver.p0 = true;
                ImageReceiver imageReceiver2 = md2Var.W7;
                imageReceiver2.p0 = true;
                ImageReceiver imageReceiver3 = md2Var.I7;
                imageReceiver3.p0 = true;
                if (p87Var3 != null) {
                    ArrayList arrayList5 = p87Var3.d;
                    if (arrayList5.size() != 1) {
                        if (arrayList5.size() != p87Var3.f.size()) {
                            p87Var3.a();
                        }
                        md2Var.xd = 0;
                        int i8 = 0;
                        i2 = 0;
                        while (i8 < arrayList5.size()) {
                            u87 u87Var3 = (u87) arrayList5.get(i8);
                            m87 d = p87Var3.d(u87Var3);
                            if (d == null || (d.l & 4) == 0) {
                                p87 p87Var4 = p87Var3;
                                md2Var2 = md2Var;
                                arrayList2 = arrayList5;
                                p87Var = p87Var4;
                            } else {
                                md2 md2Var5 = md2Var;
                                arrayList2 = arrayList5;
                                p87Var = p87Var3;
                                md2Var5.y3(u87Var3, p87Var, false, false, false, false);
                                md2Var2 = md2Var5;
                                i2 += md2Var2.e7;
                            }
                            i8++;
                            p87 p87Var5 = p87Var;
                            arrayList5 = arrayList2;
                            md2Var = md2Var2;
                            p87Var3 = p87Var5;
                        }
                        i = i6;
                    }
                }
                i = i6;
                md2Var.y3(u87Var2, p87Var3, false, false, false, false);
                vlVar.p0 = false;
                imageReceiver.p0 = false;
                imageReceiver2.p0 = false;
                imageReceiver3.p0 = false;
                md2Var.T3();
                i2 = md2Var.e7;
            }
            this.O = Math.max(i7, i2);
            i6 = i + 1;
        }
        qa7 qa7Var = this.K;
        qa7Var.getAdapter().f();
        int b = qa7Var.getAdapter().b();
        this.M.h1(b > 10 ? b % 10 : 0, pl.M(12.0f), true);
    }

    public final d02 s(d02 d02Var, boolean z, View.OnClickListener onClickListener) {
        this.W = d02Var;
        la7 la7Var = new la7(this, getContext(), d02Var.d, this.b, d02Var, z);
        this.X = la7Var;
        la7Var.setScaleX(this.W.getScaleX());
        this.X.setScaleY(this.W.getScaleY());
        d02 d02Var2 = this.W;
        la7 la7Var2 = this.X;
        la7Var2.H = d02Var2.H;
        la7Var2.t0 = d02Var2.t0;
        la7Var2.f0.t(d02Var2.f0.i, false, true);
        la7Var2.g0 = d02Var2.g0;
        la7Var2.setEmoji(d02Var2.n.f[0]);
        la7Var2.i(d02Var2.x, d02Var2.w, true);
        la7Var2.S.e(true, d02Var2.S.c);
        la7Var2.F.e(true, d02Var2.F.c);
        int i = d02Var2.L;
        int i2 = d02Var2.M;
        la7Var2.L = i;
        la7Var2.M = i2;
        float f = d02Var2.P;
        float f2 = d02Var2.Q;
        la7Var2.P = f;
        la7Var2.Q = f2;
        this.X.S.e(true, d02Var.S.c);
        this.X.setOnClickListener(onClickListener);
        this.G.addView(this.X, new ViewGroup.LayoutParams(d02Var.getWidth(), d02Var.getHeight()));
        d02 d02Var3 = this.W;
        d02Var.getHeight();
        this.Y = d02Var3.m();
        b(this.r0);
        return this.X;
    }

    @Override // android.app.Dialog
    public final void show() {
        if (pl.M1(getContext())) {
            eva.f(true);
            super.show();
            final float alpha = this.W.getAlpha();
            o(true, alpha);
            wz9.d(new jic() { // from class: ha7
                @Override // jic
                public final void a(Object obj, Object obj2) {
                    ua7 ua7Var = ua7.this;
                    ua7Var.o(false, alpha);
                    ua7Var.e = (Bitmap) obj;
                    Paint paint = new Paint(1);
                    ua7Var.h = paint;
                    Bitmap bitmap = ua7Var.e;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                    ua7Var.f = bitmapShader;
                    paint.setShader(bitmapShader);
                    ua7Var.n = new Matrix();
                    y25 y25Var = ua7Var.j0;
                    y25Var.a((Bitmap) obj2);
                    sl0.d(y25Var, ua7Var.F);
                    ViewGroup viewGroup = ua7Var.Z;
                    if (viewGroup != null) {
                        viewGroup.invalidate();
                    }
                }
            });
            ja7 ja7Var = this.H;
            if (ja7Var != null) {
                ja7Var.bringToFront();
            }
            c(null, true);
        }
    }

    public final void t(long j) {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        this.C0 = j > 0 ? new nqb(f5b.b1(false, qf6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, pl.o()) : null;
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
            u87 u87Var = (u87) arrayList.get(i);
            if (u87Var != null && (message = u87Var.k) != null && (messageMedia = message.media) != null) {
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
        this.e0.animate().scaleY(1.0f).scaleX(1.0f).alpha(1.0f).setDuration(420L).setInterpolator(k63.h).start();
        this.e0.p(false);
    }

    public void m(long j) {
    }
}
