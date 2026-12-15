// default package

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class oo9 extends rn9 implements oxb, xvb, bo9, gt3 {
    public final RadialProgress2 E;
    public final ImageReceiver F;
    public final ao9 G;
    public final int H;
    public final int I;
    public final int J;
    public int K;
    public int L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public byte Q;
    public StaticLayout R;
    public StaticLayout S;
    public br9 T;
    public xa7 U;
    public TLRPC.Document V;
    public int W;
    public boolean a0;
    public int b0;
    public final int n;
    public final rxb r;
    public final Paint s;
    public final Paint w;
    public final TextPaint x;
    public final TextPaint y;

    public oo9(int i, rxb rxbVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new Paint(1);
        this.x = new TextPaint(1);
        this.y = new TextPaint(1);
        int M = bm.M(10.0f);
        this.I = M;
        int M2 = bm.M(44.0f);
        this.J = M2;
        this.K = bm.M(16.0f);
        this.L = bm.M(16.0f);
        this.W = -1;
        this.b0 = xyb.b;
        this.n = i;
        this.r = rxbVar;
        setWillNotDraw(false);
        setMinimumHeight(bm.M(66.0f));
        this.H = it3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, rxbVar);
        this.E = radialProgress2;
        radialProgress2.setCircleRadius(bm.M(24.0f));
        int i2 = this.K;
        radialProgress2.o(i2, M, i2 + M2, M2 + M);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.F = imageReceiver;
        imageReceiver.A1 = true;
        imageReceiver.q0(bm.M(6.0f));
        ao9 ao9Var = new ao9(context, rxbVar, new uz8(this, (byte) 6));
        this.G = ao9Var;
        addView(ao9Var.a, x2f.e(-2, -2, 51));
        updateColors();
    }

    @Override // gt3
    public final void C(boolean z) {
        n(true);
    }

    @Override // gt3
    public final void O(String str) {
        this.E.n(true, 1.0f);
        n(true);
    }

    @Override // bo9
    public final boolean a(int i, int i2) {
        return this.G.f(i, i2);
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.fg));
    }

    @Override // bo9
    public final void b() {
        this.G.i();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.G.c(canvas);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i;
        int i2 = this.b0;
        int i3 = xyb.b;
        if (i2 != i3) {
            this.b0 = i3;
            try {
                RadialProgress2 radialProgress2 = this.E;
                rxb rxbVar = this.r;
                if (radialProgress2 != null && (i = this.W) >= 0) {
                    radialProgress2.d = vxb.u0(i, rxbVar);
                }
                if (this.a0 && (getBackground() instanceof mp9)) {
                    ((mp9) getBackground()).a(vxb.u0(vxb.X5, rxbVar));
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
        super.draw(canvas);
    }

    @Override // rn9
    public final void e(int i) {
        int M = bm.M(16.0f);
        if (this.N) {
            i = 0;
        }
        int i2 = M + i;
        this.L = i2;
        if (this.M) {
            i2 += bm.M(21.0f);
        }
        this.K = i2;
        int M2 = this.M ? bm.M(31.0f) : this.I;
        int i3 = this.K;
        int i4 = this.J;
        this.E.o(i3, M2, i3 + i4, i4 + M2);
        requestLayout();
    }

    public final void g(TLRPC.Document document) {
        String str;
        r67 r67Var;
        wl0 wl0Var = this.a;
        String str2 = (wl0Var == null || (r67Var = wl0Var.g) == null) ? null : r67Var.e;
        File file = TextUtils.isEmpty(str2) ? null : new File(str2);
        String lowerCase = (document == null || (str = document.mime_type) == null) ? "" : str.toLowerCase();
        boolean z = k() && file != null && file.exists() && (lowerCase.startsWith("image/") || lowerCase.equals("video/mp4"));
        boolean Y2 = xa7.Y2(document);
        this.M = z || Y2;
        int M = bm.M(16.0f) + (this.N ? 0 : this.c);
        this.L = M;
        if (this.M) {
            M += bm.M(21.0f);
        }
        this.K = M;
        int M2 = this.M ? bm.M(31.0f) : this.I;
        int i = this.K;
        int i2 = this.J;
        this.E.o(i, M2, i + i2, i2 + M2);
        ImageReceiver imageReceiver = this.F;
        if (z) {
            imageReceiver.i0(this.L, bm.M(10.0f), bm.M(86.0f), bm.M(86.0f));
            imageReceiver.d0(qt5.g(str2), "86_86", null, null, document, 1);
            return;
        }
        if (!Y2) {
            imageReceiver.f();
            return;
        }
        TLRPC.PhotoSize x = uf4.x(document.thumbs, ov7.q5, false, null, true);
        br9 br9Var = this.T;
        xa7 xa7Var = br9Var == null ? null : br9Var.a.r3;
        imageReceiver.i0(this.L, bm.M(10.0f), bm.M(86.0f), bm.M(86.0f));
        qt5 c = x != null ? qt5.c(x, document) : null;
        BitmapDrawable i3 = pt5.i(document.thumbs);
        if (xa7Var == null) {
            xa7Var = this.U;
        }
        imageReceiver.d0(c, "86_86", i3, null, xa7Var, 1);
    }

    @Override // bo9
    public vo9 getCaptionEditText() {
        return this.G.a;
    }

    @Override // gt3
    public int getObserverTag() {
        return this.H;
    }

    @Override // bo9
    public wl0 getRow() {
        return this.a;
    }

    public final TLRPC.Document h() {
        r67 r67Var;
        wl0 wl0Var = this.a;
        if (wl0Var == null || (r67Var = wl0Var.g) == null) {
            return null;
        }
        return r67Var.h;
    }

    @Override // gt3
    public final void i(long j, long j2) {
        this.E.n(true, j2 <= 0 ? 0.0f : Math.min(1.0f, j / j2));
    }

    @Override // xvb
    public final void j(ArrayList arrayList) {
        this.G.e(arrayList);
    }

    public final boolean k() {
        r67 r67Var;
        wl0 wl0Var = this.a;
        return (wl0Var == null || (r67Var = wl0Var.g) == null || !r67Var.a()) ? false : true;
    }

    public final void l() {
        int i;
        float f;
        r67 r67Var;
        TLRPC.Document h = h();
        if (h == null) {
            return;
        }
        if (this.M) {
            i = this.L;
            f = 97.0f;
        } else {
            i = this.K;
            f = 54.0f;
        }
        int max = Math.max(bm.M(40.0f), (((getMeasuredWidth() > 0 ? getMeasuredWidth() : bm.q.x) - (bm.M(f) + i)) - bm.M(16.0f)) - (this.N ? this.c : 0));
        float M = bm.M(15.0f);
        TextPaint textPaint = this.x;
        textPaint.setTextSize(M);
        textPaint.setTypeface(bm.o());
        float M2 = bm.M(13.0f);
        TextPaint textPaint2 = this.y;
        textPaint2.setTextSize(M2);
        String C = uf4.C(h);
        if (TextUtils.isEmpty(C) && (r67Var = this.a.g) != null && !TextUtils.isEmpty(r67Var.e)) {
            C = new File(this.a.g.e).getName();
        }
        if (C == null) {
            C = "";
        }
        CharSequence ellipsize = TextUtils.ellipsize(C, textPaint, max, TextUtils.TruncateAt.END);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.R = new StaticLayout(ellipsize, textPaint, max, alignment, 1.0f, 0.0f, false);
        long j = h.size;
        if (j <= 0) {
            r67 r67Var2 = this.a.g;
            j = (r67Var2 == null || TextUtils.isEmpty(r67Var2.e)) ? 0L : new File(this.a.g.e).length();
        }
        this.S = new StaticLayout(bm.j0(j, false, false), textPaint2, max, alignment, 1.0f, 0.0f, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x007a, code lost:
    
        if (r6.exists() == false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(boolean z) {
        File L;
        r67 r67Var;
        boolean z2 = this.M;
        rxb rxbVar = this.r;
        RadialProgress2 radialProgress2 = this.E;
        if (z2) {
            radialProgress2.f(vxb.We, vxb.Xe, vxb.Ye, vxb.Ze);
            int i = vxb.Sd;
            this.W = i;
            radialProgress2.d = vxb.u0(i, rxbVar);
        } else {
            radialProgress2.f(vxb.Te, vxb.Ue, vxb.fd, vxb.gd);
            int i2 = vxb.me;
            this.W = i2;
            radialProgress2.d = vxb.u0(i2, rxbVar);
        }
        boolean k = k();
        int i3 = this.n;
        if (k) {
            it3.q(i3).v(this);
            radialProgress2.n(z, this.a.g.f);
            radialProgress2.setIcon(3, false, z);
            return;
        }
        String s = uf4.s(null, h());
        wl0 wl0Var = this.a;
        if (wl0Var != null && (r67Var = wl0Var.g) != null && !TextUtils.isEmpty(r67Var.e)) {
            L = new File(this.a.g.e);
        }
        if (h() == null) {
            L = null;
        } else {
            uf4.H(i3);
            L = uf4.L(h(), null, false, true);
            if (L == null || !L.exists()) {
                uf4.H(i3);
                L = uf4.L(h(), null, true, true);
            }
        }
        if (L != null && L.exists()) {
            it3.q(i3).v(this);
            this.Q = (byte) 0;
            radialProgress2.setIcon(this.M ? 4 : 5, false, z);
        } else {
            if (TextUtils.isEmpty(s)) {
                return;
            }
            it3.q(i3).a(s, null, this);
            if (!uf4.H(i3).U(s)) {
                this.Q = (byte) 1;
                radialProgress2.n(z, 0.0f);
                radialProgress2.setIcon(2, false, z);
            } else {
                this.Q = (byte) 2;
                Float s2 = pt5.z().s(s);
                radialProgress2.n(z, s2 != null ? s2.floatValue() : 0.0f);
                radialProgress2.setIcon(3, true, z);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.O = true;
        this.E.l(this);
        this.F.I();
        n(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.O = false;
        this.F.K();
        it3.q(this.n).v(this);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        yvb textSelectionHelper;
        if (h() != null) {
            boolean z = this.M;
            rxb rxbVar = this.r;
            if (z && !this.F.h(canvas, null)) {
                int u0 = vxb.u0(vxb.re, rxbVar);
                Paint paint = this.w;
                paint.setColor(u0);
                canvas.drawRoundRect(this.L, bm.M(10.0f), bm.M(86.0f) + this.L, bm.M(96.0f), bm.M(6.0f), bm.M(6.0f), paint);
            }
            this.E.draw(canvas);
            if (this.M) {
                i = this.L;
                f = 97.0f;
            } else {
                i = this.K;
                f = 54.0f;
            }
            int M = bm.M(f) + i;
            this.x.setColor(vxb.u0(vxb.oe, rxbVar));
            int M2 = bm.M(12.0f);
            if (this.R != null) {
                canvas.save();
                canvas.translate(M, M2);
                this.R.draw(canvas);
                canvas.restore();
            }
            this.y.setColor(vxb.u0(vxb.Yd, rxbVar));
            StaticLayout staticLayout = this.R;
            int M3 = bm.M(2.0f) + M2 + (staticLayout == null ? 0 : staticLayout.getHeight());
            if (this.S != null) {
                canvas.save();
                canvas.translate(M, M3);
                this.S.draw(canvas);
                canvas.restore();
            }
            if (this.T == null || !(getParent() instanceof RecyclerView) || (textSelectionHelper = this.T.a.getTextSelectionHelper()) == null || !textSelectionHelper.w()) {
                return;
            }
            ((RecyclerView) getParent()).getClass();
            int T = RecyclerView.T(this);
            if (T <= textSelectionHelper.p0 || T > textSelectionHelper.s0) {
                return;
            }
            canvas.drawRoundRect(bm.M(8.0f) + (this.N ? 0 : this.c), bm.M(2.0f), (getWidth() - (this.N ? this.c : 0)) - bm.M(8.0f), bm.M(this.M ? 104.0f : 64.0f), bm.M(8.0f), bm.M(8.0f), this.s);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2 = this.N;
        int i5 = this.c;
        int i6 = 0;
        if (!z2) {
            i6 = i5;
            i5 = 0;
        }
        this.G.g(i6, i5, i3 - i, bm.M(this.M ? 106.0f : 66.0f));
        l();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        boolean z = this.N;
        int i3 = this.c;
        int i4 = 0;
        if (!z) {
            i4 = i3;
            i3 = 0;
        }
        setMeasuredDimension(size, bm.M(this.M ? 106.0f : 66.0f) + this.G.h(i4, i3, size));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:78:0x011f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Object[] objArr;
        xa7 xa7Var;
        if (motionEvent.getX() >= this.L && motionEvent.getX() <= getWidth() - bm.M(12.0f) && motionEvent.getY() >= bm.M(10.0f)) {
            if (motionEvent.getY() <= bm.M(this.M ? 96.0f : 54.0f)) {
                objArr = true;
                if (motionEvent.getActionMasked() != 0 && objArr == true) {
                    this.P = true;
                    return true;
                }
                if (motionEvent.getActionMasked() == 1 || !this.P) {
                    if (motionEvent.getActionMasked() == 3) {
                        this.P = false;
                    }
                    if (this.P && !super.onTouchEvent(motionEvent)) {
                        return false;
                    }
                } else {
                    this.P = false;
                    if (objArr != false) {
                        playSoundEffect(0);
                        if (k()) {
                            br9 br9Var = this.T;
                            if (br9Var != null) {
                                wl0 wl0Var = this.a;
                                gr9 gr9Var = br9Var.a;
                                js9 js9Var = (js9) gr9Var.i4.remove(wl0Var.g);
                                if (js9Var != null) {
                                    js9Var.b();
                                }
                                tp9 tp9Var = gr9Var.S3;
                                if (tp9Var != null) {
                                    tp9Var.d();
                                }
                                gr9Var.u3.remove(wl0Var);
                                gr9Var.h3.O(true);
                                tp9 tp9Var2 = gr9Var.S3;
                                if (tp9Var2 != null) {
                                    tp9Var2.h();
                                }
                                gr9Var.q3.onContentChanged();
                            }
                        } else {
                            byte b = this.Q;
                            Activity activity = null;
                            if (b == 0) {
                                Context context = getContext();
                                while (true) {
                                    if (context instanceof ContextWrapper) {
                                        if (context instanceof Activity) {
                                            activity = (Activity) context;
                                            break;
                                        }
                                        context = ((ContextWrapper) context).getBaseContext();
                                    } else if (context instanceof Activity) {
                                        activity = (Activity) context;
                                    }
                                }
                                if (activity != null && (xa7Var = this.U) != null) {
                                    bm.u2(xa7Var, activity, this.r, false);
                                }
                            } else {
                                RadialProgress2 radialProgress2 = this.E;
                                int i = this.n;
                                if (b == 1 && h() != null) {
                                    br9 br9Var2 = this.T;
                                    xa7 xa7Var2 = br9Var2 != null ? br9Var2.a.r3 : null;
                                    uf4 H = uf4.H(i);
                                    TLRPC.Document h = h();
                                    if (xa7Var2 == null) {
                                        xa7Var2 = this.U;
                                    }
                                    H.Z(h, xa7Var2, 1, 1);
                                    this.Q = (byte) 2;
                                    radialProgress2.setIcon(3, true, true);
                                } else if (this.Q == 2 && h() != null) {
                                    uf4.H(i).g(h());
                                    this.Q = (byte) 1;
                                    radialProgress2.setIcon(2, false, true);
                                }
                            }
                        }
                        invalidate();
                        return true;
                    }
                }
                return true;
            }
        }
        objArr = false;
        if (motionEvent.getActionMasked() != 0) {
        }
        if (motionEvent.getActionMasked() == 1) {
        }
        if (motionEvent.getActionMasked() == 3) {
        }
        if (this.P) {
        }
        return true;
    }

    @Override // oxb
    public final void updateColors() {
        this.s.setColor(vxb.u0(vxb.fg, this.r));
        ao9 ao9Var = this.G;
        if (ao9Var != null) {
            ao9Var.a();
        }
    }

    @Override // gt3
    public final void m(long j, long j2) {
    }
}
