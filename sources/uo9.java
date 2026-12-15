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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class uo9 extends xn9 implements zxb, iwb, ho9, jt3 {
    public final RadialProgress2 E;
    public final ImageReceiver F;
    public final go9 G;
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
    public hr9 T;
    public db7 U;
    public TLRPC.Document V;
    public int W;
    public boolean a0;
    public int b0;
    public final int n;
    public final cyb r;
    public final Paint s;
    public final Paint w;
    public final TextPaint x;
    public final TextPaint y;

    public uo9(int i, cyb cybVar, Context context) {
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
        this.b0 = izb.b;
        this.n = i;
        this.r = cybVar;
        setWillNotDraw(false);
        setMinimumHeight(bm.M(66.0f));
        this.H = lt3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, cybVar);
        this.E = radialProgress2;
        radialProgress2.setCircleRadius(bm.M(24.0f));
        int i2 = this.K;
        radialProgress2.o(i2, M, i2 + M2, M2 + M);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.F = imageReceiver;
        imageReceiver.A1 = true;
        imageReceiver.q0(bm.M(6.0f));
        go9 go9Var = new go9(context, cybVar, new c09(this, (byte) 6));
        this.G = go9Var;
        addView(go9Var.a, l3f.e(-2, -2, 51));
        updateColors();
    }

    @Override // jt3
    public final void C(boolean z) {
        n(true);
    }

    @Override // jt3
    public final void O(String str) {
        this.E.n(true, 1.0f);
        n(true);
    }

    @Override // ho9
    public final boolean a(int i, int i2) {
        return this.G.f(i, i2);
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.fg));
    }

    @Override // ho9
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
        int i3 = izb.b;
        if (i2 != i3) {
            this.b0 = i3;
            try {
                RadialProgress2 radialProgress2 = this.E;
                cyb cybVar = this.r;
                if (radialProgress2 != null && (i = this.W) >= 0) {
                    radialProgress2.d = gyb.u0(i, cybVar);
                }
                if (this.a0 && (getBackground() instanceof tp9)) {
                    ((tp9) getBackground()).a(gyb.u0(gyb.X5, cybVar));
                }
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
        super.draw(canvas);
    }

    @Override // xn9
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
        x67 x67Var;
        wl0 wl0Var = this.a;
        String str2 = (wl0Var == null || (x67Var = wl0Var.g) == null) ? null : x67Var.e;
        File file = TextUtils.isEmpty(str2) ? null : new File(str2);
        String lowerCase = (document == null || (str = document.mime_type) == null) ? "" : str.toLowerCase();
        boolean z = k() && file != null && file.exists() && (lowerCase.startsWith("image/") || lowerCase.equals("video/mp4"));
        boolean Y2 = db7.Y2(document);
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
            imageReceiver.d0(vt5.g(str2), "86_86", null, null, document, 1);
            return;
        }
        if (!Y2) {
            imageReceiver.f();
            return;
        }
        TLRPC.PhotoSize x = xf4.x(document.thumbs, uv7.q5, false, null, true);
        hr9 hr9Var = this.T;
        db7 db7Var = hr9Var == null ? null : hr9Var.a.r3;
        imageReceiver.i0(this.L, bm.M(10.0f), bm.M(86.0f), bm.M(86.0f));
        vt5 c = x != null ? vt5.c(x, document) : null;
        BitmapDrawable i3 = ut5.i(document.thumbs);
        if (db7Var == null) {
            db7Var = this.U;
        }
        imageReceiver.d0(c, "86_86", i3, null, db7Var, 1);
    }

    @Override // ho9
    public bp9 getCaptionEditText() {
        return this.G.a;
    }

    @Override // jt3
    public int getObserverTag() {
        return this.H;
    }

    @Override // ho9
    public wl0 getRow() {
        return this.a;
    }

    public final TLRPC.Document h() {
        x67 x67Var;
        wl0 wl0Var = this.a;
        if (wl0Var == null || (x67Var = wl0Var.g) == null) {
            return null;
        }
        return x67Var.h;
    }

    @Override // jt3
    public final void i(long j, long j2) {
        this.E.n(true, j2 <= 0 ? 0.0f : Math.min(1.0f, j / j2));
    }

    @Override // iwb
    public final void j(ArrayList arrayList) {
        this.G.e(arrayList);
    }

    public final boolean k() {
        x67 x67Var;
        wl0 wl0Var = this.a;
        return (wl0Var == null || (x67Var = wl0Var.g) == null || !x67Var.a()) ? false : true;
    }

    public final void l() {
        int i;
        float f;
        x67 x67Var;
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
        String C = xf4.C(h);
        if (TextUtils.isEmpty(C) && (x67Var = this.a.g) != null && !TextUtils.isEmpty(x67Var.e)) {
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
            x67 x67Var2 = this.a.g;
            j = (x67Var2 == null || TextUtils.isEmpty(x67Var2.e)) ? 0L : new File(this.a.g.e).length();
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
        x67 x67Var;
        boolean z2 = this.M;
        cyb cybVar = this.r;
        RadialProgress2 radialProgress2 = this.E;
        if (z2) {
            radialProgress2.f(gyb.We, gyb.Xe, gyb.Ye, gyb.Ze);
            int i = gyb.Sd;
            this.W = i;
            radialProgress2.d = gyb.u0(i, cybVar);
        } else {
            radialProgress2.f(gyb.Te, gyb.Ue, gyb.fd, gyb.gd);
            int i2 = gyb.me;
            this.W = i2;
            radialProgress2.d = gyb.u0(i2, cybVar);
        }
        boolean k = k();
        int i3 = this.n;
        if (k) {
            lt3.q(i3).v(this);
            radialProgress2.n(z, this.a.g.f);
            radialProgress2.setIcon(3, false, z);
            return;
        }
        String s = xf4.s(null, h());
        wl0 wl0Var = this.a;
        if (wl0Var != null && (x67Var = wl0Var.g) != null && !TextUtils.isEmpty(x67Var.e)) {
            L = new File(this.a.g.e);
        }
        if (h() == null) {
            L = null;
        } else {
            xf4.H(i3);
            L = xf4.L(h(), null, false, true);
            if (L == null || !L.exists()) {
                xf4.H(i3);
                L = xf4.L(h(), null, true, true);
            }
        }
        if (L != null && L.exists()) {
            lt3.q(i3).v(this);
            this.Q = (byte) 0;
            radialProgress2.setIcon(this.M ? 4 : 5, false, z);
        } else {
            if (TextUtils.isEmpty(s)) {
                return;
            }
            lt3.q(i3).a(s, null, this);
            if (!xf4.H(i3).U(s)) {
                this.Q = (byte) 1;
                radialProgress2.n(z, 0.0f);
                radialProgress2.setIcon(2, false, z);
            } else {
                this.Q = (byte) 2;
                Float s2 = ut5.z().s(s);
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
        lt3.q(this.n).v(this);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        jwb textSelectionHelper;
        if (h() != null) {
            boolean z = this.M;
            cyb cybVar = this.r;
            if (z && !this.F.h(canvas, null)) {
                int u0 = gyb.u0(gyb.re, cybVar);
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
            this.x.setColor(gyb.u0(gyb.oe, cybVar));
            int M2 = bm.M(12.0f);
            if (this.R != null) {
                canvas.save();
                canvas.translate(M, M2);
                this.R.draw(canvas);
                canvas.restore();
            }
            this.y.setColor(gyb.u0(gyb.Yd, cybVar));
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
        db7 db7Var;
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
                            hr9 hr9Var = this.T;
                            if (hr9Var != null) {
                                wl0 wl0Var = this.a;
                                mr9 mr9Var = hr9Var.a;
                                ps9 ps9Var = (ps9) mr9Var.i4.remove(wl0Var.g);
                                if (ps9Var != null) {
                                    ps9Var.b();
                                }
                                aq9 aq9Var = mr9Var.S3;
                                if (aq9Var != null) {
                                    aq9Var.d();
                                }
                                mr9Var.u3.remove(wl0Var);
                                mr9Var.h3.O(true);
                                aq9 aq9Var2 = mr9Var.S3;
                                if (aq9Var2 != null) {
                                    aq9Var2.h();
                                }
                                mr9Var.q3.onContentChanged();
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
                                if (activity != null && (db7Var = this.U) != null) {
                                    bm.u2(db7Var, activity, this.r, false);
                                }
                            } else {
                                RadialProgress2 radialProgress2 = this.E;
                                int i = this.n;
                                if (b == 1 && h() != null) {
                                    hr9 hr9Var2 = this.T;
                                    db7 db7Var2 = hr9Var2 != null ? hr9Var2.a.r3 : null;
                                    xf4 H = xf4.H(i);
                                    TLRPC.Document h = h();
                                    if (db7Var2 == null) {
                                        db7Var2 = this.U;
                                    }
                                    H.Z(h, db7Var2, 1, 1);
                                    this.Q = (byte) 2;
                                    radialProgress2.setIcon(3, true, true);
                                } else if (this.Q == 2 && h() != null) {
                                    xf4.H(i).g(h());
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

    @Override // zxb
    public final void updateColors() {
        this.s.setColor(gyb.u0(gyb.fg, this.r));
        go9 go9Var = this.G;
        if (go9Var != null) {
            go9Var.a();
        }
    }

    @Override // jt3
    public final void m(long j, long j2) {
    }
}
