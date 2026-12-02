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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class rk9 extends uj9 implements xsb, frb, ek9, qr3 {
    public final RadialProgress2 E;
    public final ImageReceiver F;
    public final dk9 G;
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
    public dn9 T;
    public z77 U;
    public TLRPC.Document V;
    public int W;
    public boolean a0;
    public int b0;
    public final int n;
    public final atb r;
    public final Paint s;
    public final Paint w;
    public final TextPaint x;
    public final TextPaint y;

    public rk9(int i, atb atbVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new Paint(1);
        this.x = new TextPaint(1);
        this.y = new TextPaint(1);
        int M = gl.M(10.0f);
        this.I = M;
        int M2 = gl.M(44.0f);
        this.J = M2;
        this.K = gl.M(16.0f);
        this.L = gl.M(16.0f);
        this.W = -1;
        this.b0 = cub.b;
        this.n = i;
        this.r = atbVar;
        setWillNotDraw(false);
        setMinimumHeight(gl.M(66.0f));
        this.H = sr3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, atbVar);
        this.E = radialProgress2;
        radialProgress2.setCircleRadius(gl.M(24.0f));
        int i2 = this.K;
        radialProgress2.p(i2, M, i2 + M2, M2 + M);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.F = imageReceiver;
        imageReceiver.A1 = true;
        imageReceiver.q0(gl.M(6.0f));
        dk9 dk9Var = new dk9(context, atbVar, new ru8(this, (byte) 6));
        this.G = dk9Var;
        addView(dk9Var.a, vxe.e(-2, -2, 51));
        updateColors();
    }

    @Override // qr3
    public final void B(boolean z) {
        n(true);
    }

    @Override // qr3
    public final void O(String str) {
        this.E.o(true, 1.0f);
        n(true);
    }

    @Override // ek9
    public final boolean a(int i, int i2) {
        return this.G.f(i, i2);
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.lg));
    }

    @Override // ek9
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
        int i3 = cub.b;
        if (i2 != i3) {
            this.b0 = i3;
            try {
                RadialProgress2 radialProgress2 = this.E;
                atb atbVar = this.r;
                if (radialProgress2 != null && (i = this.W) >= 0) {
                    radialProgress2.d = etb.v0(i, atbVar);
                }
                if (this.a0 && (getBackground() instanceof ol9)) {
                    ((ol9) getBackground()).a(etb.v0(etb.d6, atbVar));
                }
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
        super.draw(canvas);
    }

    @Override // uj9
    public final void e(int i) {
        int M = gl.M(16.0f);
        if (this.N) {
            i = 0;
        }
        int i2 = M + i;
        this.L = i2;
        if (this.M) {
            i2 += gl.M(21.0f);
        }
        this.K = i2;
        int M2 = this.M ? gl.M(31.0f) : this.I;
        int i3 = this.K;
        int i4 = this.J;
        this.E.p(i3, M2, i3 + i4, i4 + M2);
        requestLayout();
    }

    public final void g(TLRPC.Document document) {
        String str;
        t37 t37Var;
        xk0 xk0Var = this.a;
        String str2 = (xk0Var == null || (t37Var = xk0Var.g) == null) ? null : t37Var.e;
        File file = TextUtils.isEmpty(str2) ? null : new File(str2);
        String lowerCase = (document == null || (str = document.mime_type) == null) ? "" : str.toLowerCase();
        boolean z = j() && file != null && file.exists() && (lowerCase.startsWith("image/") || lowerCase.equals("video/mp4"));
        boolean W2 = z77.W2(document);
        this.M = z || W2;
        int M = gl.M(16.0f) + (this.N ? 0 : this.c);
        this.L = M;
        if (this.M) {
            M += gl.M(21.0f);
        }
        this.K = M;
        int M2 = this.M ? gl.M(31.0f) : this.I;
        int i = this.K;
        int i2 = this.J;
        this.E.p(i, M2, i + i2, i2 + M2);
        ImageReceiver imageReceiver = this.F;
        if (z) {
            imageReceiver.i0(this.L, gl.M(10.0f), gl.M(86.0f), gl.M(86.0f));
            imageReceiver.d0(iq5.g(str2), "86_86", null, null, document, 1);
            return;
        }
        if (!W2) {
            imageReceiver.f();
            return;
        }
        TLRPC.PhotoSize x = ud4.x(document.thumbs, or7.q5, false, null, true);
        dn9 dn9Var = this.T;
        z77 z77Var = dn9Var == null ? null : dn9Var.a.q3;
        imageReceiver.i0(this.L, gl.M(10.0f), gl.M(86.0f), gl.M(86.0f));
        iq5 c = x != null ? iq5.c(x, document) : null;
        BitmapDrawable i3 = hq5.i(document.thumbs);
        if (z77Var == null) {
            z77Var = this.U;
        }
        imageReceiver.d0(c, "86_86", i3, null, z77Var, 1);
    }

    @Override // ek9
    public xk9 getCaptionEditText() {
        return this.G.a;
    }

    @Override // qr3
    public int getObserverTag() {
        return this.H;
    }

    @Override // ek9
    public xk0 getRow() {
        return this.a;
    }

    @Override // qr3
    public final void h(long j, long j2) {
        this.E.o(true, j2 <= 0 ? 0.0f : Math.min(1.0f, j / j2));
    }

    public final TLRPC.Document i() {
        t37 t37Var;
        xk0 xk0Var = this.a;
        if (xk0Var == null || (t37Var = xk0Var.g) == null) {
            return null;
        }
        return t37Var.h;
    }

    public final boolean j() {
        t37 t37Var;
        xk0 xk0Var = this.a;
        return (xk0Var == null || (t37Var = xk0Var.g) == null || !t37Var.a()) ? false : true;
    }

    @Override // frb
    public final void k(ArrayList arrayList) {
        this.G.e(arrayList);
    }

    public final void m() {
        int i;
        float f;
        t37 t37Var;
        TLRPC.Document i2 = i();
        if (i2 == null) {
            return;
        }
        if (this.M) {
            i = this.L;
            f = 97.0f;
        } else {
            i = this.K;
            f = 54.0f;
        }
        int max = Math.max(gl.M(40.0f), (((getMeasuredWidth() > 0 ? getMeasuredWidth() : gl.q.x) - (gl.M(f) + i)) - gl.M(16.0f)) - (this.N ? this.c : 0));
        float M = gl.M(15.0f);
        TextPaint textPaint = this.x;
        textPaint.setTextSize(M);
        textPaint.setTypeface(gl.o());
        float M2 = gl.M(13.0f);
        TextPaint textPaint2 = this.y;
        textPaint2.setTextSize(M2);
        String C = ud4.C(i2);
        if (TextUtils.isEmpty(C) && (t37Var = this.a.g) != null && !TextUtils.isEmpty(t37Var.e)) {
            C = new File(this.a.g.e).getName();
        }
        if (C == null) {
            C = "";
        }
        CharSequence ellipsize = TextUtils.ellipsize(C, textPaint, max, TextUtils.TruncateAt.END);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.R = new StaticLayout(ellipsize, textPaint, max, alignment, 1.0f, 0.0f, false);
        long j = i2.size;
        if (j <= 0) {
            t37 t37Var2 = this.a.g;
            j = (t37Var2 == null || TextUtils.isEmpty(t37Var2.e)) ? 0L : new File(this.a.g.e).length();
        }
        this.S = new StaticLayout(gl.j0(j, false, false), textPaint2, max, alignment, 1.0f, 0.0f, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x007a, code lost:
    
        if (r6.exists() == false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(boolean z) {
        File L;
        t37 t37Var;
        boolean z2 = this.M;
        atb atbVar = this.r;
        RadialProgress2 radialProgress2 = this.E;
        if (z2) {
            radialProgress2.g(etb.cf, etb.df, etb.ef, etb.ff);
            int i = etb.Yd;
            this.W = i;
            radialProgress2.d = etb.v0(i, atbVar);
        } else {
            radialProgress2.g(etb.Ze, etb.af, etb.ld, etb.md);
            int i2 = etb.se;
            this.W = i2;
            radialProgress2.d = etb.v0(i2, atbVar);
        }
        boolean j = j();
        int i3 = this.n;
        if (j) {
            sr3.q(i3).v(this);
            radialProgress2.o(z, this.a.g.f);
            radialProgress2.setIcon(3, false, z);
            return;
        }
        String s = ud4.s(null, i());
        xk0 xk0Var = this.a;
        if (xk0Var != null && (t37Var = xk0Var.g) != null && !TextUtils.isEmpty(t37Var.e)) {
            L = new File(this.a.g.e);
        }
        if (i() == null) {
            L = null;
        } else {
            ud4.H(i3);
            L = ud4.L(i(), null, false, true);
            if (L == null || !L.exists()) {
                ud4.H(i3);
                L = ud4.L(i(), null, true, true);
            }
        }
        if (L != null && L.exists()) {
            sr3.q(i3).v(this);
            this.Q = (byte) 0;
            radialProgress2.setIcon(this.M ? 4 : 5, false, z);
        } else {
            if (TextUtils.isEmpty(s)) {
                return;
            }
            sr3.q(i3).a(s, null, this);
            if (!ud4.H(i3).U(s)) {
                this.Q = (byte) 1;
                radialProgress2.o(z, 0.0f);
                radialProgress2.setIcon(2, false, z);
            } else {
                this.Q = (byte) 2;
                Float s2 = hq5.z().s(s);
                radialProgress2.o(z, s2 != null ? s2.floatValue() : 0.0f);
                radialProgress2.setIcon(3, true, z);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.O = true;
        this.E.m(this);
        this.F.I();
        n(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.O = false;
        this.F.K();
        sr3.q(this.n).v(this);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        grb textSelectionHelper;
        if (i() != null) {
            boolean z = this.M;
            atb atbVar = this.r;
            if (z && !this.F.h(canvas, null)) {
                int v0 = etb.v0(etb.xe, atbVar);
                Paint paint = this.w;
                paint.setColor(v0);
                canvas.drawRoundRect(this.L, gl.M(10.0f), gl.M(86.0f) + this.L, gl.M(96.0f), gl.M(6.0f), gl.M(6.0f), paint);
            }
            this.E.draw(canvas);
            if (this.M) {
                i = this.L;
                f = 97.0f;
            } else {
                i = this.K;
                f = 54.0f;
            }
            int M = gl.M(f) + i;
            this.x.setColor(etb.v0(etb.ue, atbVar));
            int M2 = gl.M(12.0f);
            if (this.R != null) {
                canvas.save();
                canvas.translate(M, M2);
                this.R.draw(canvas);
                canvas.restore();
            }
            this.y.setColor(etb.v0(etb.ee, atbVar));
            StaticLayout staticLayout = this.R;
            int M3 = gl.M(2.0f) + M2 + (staticLayout == null ? 0 : staticLayout.getHeight());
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
            int S = RecyclerView.S(this);
            if (S <= textSelectionHelper.p0 || S > textSelectionHelper.s0) {
                return;
            }
            canvas.drawRoundRect(gl.M(8.0f) + (this.N ? 0 : this.c), gl.M(2.0f), (getWidth() - (this.N ? this.c : 0)) - gl.M(8.0f), gl.M(this.M ? 104.0f : 64.0f), gl.M(8.0f), gl.M(8.0f), this.s);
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
        this.G.g(i6, i5, i3 - i, gl.M(this.M ? 106.0f : 66.0f));
        m();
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
        setMeasuredDimension(size, gl.M(this.M ? 106.0f : 66.0f) + this.G.h(i4, i3, size));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:78:0x011f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Object[] objArr;
        z77 z77Var;
        if (motionEvent.getX() >= this.L && motionEvent.getX() <= getWidth() - gl.M(12.0f) && motionEvent.getY() >= gl.M(10.0f)) {
            if (motionEvent.getY() <= gl.M(this.M ? 96.0f : 54.0f)) {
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
                        if (j()) {
                            dn9 dn9Var = this.T;
                            if (dn9Var != null) {
                                xk0 xk0Var = this.a;
                                in9 in9Var = dn9Var.a;
                                mo9 mo9Var = (mo9) in9Var.h4.remove(xk0Var.g);
                                if (mo9Var != null) {
                                    mo9Var.b();
                                }
                                vl9 vl9Var = in9Var.R3;
                                if (vl9Var != null) {
                                    vl9Var.d();
                                }
                                in9Var.t3.remove(xk0Var);
                                in9Var.g3.O(true);
                                vl9 vl9Var2 = in9Var.R3;
                                if (vl9Var2 != null) {
                                    vl9Var2.h();
                                }
                                in9Var.p3.onContentChanged();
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
                                if (activity != null && (z77Var = this.U) != null) {
                                    gl.s2(z77Var, activity, this.r, false);
                                }
                            } else {
                                RadialProgress2 radialProgress2 = this.E;
                                int i = this.n;
                                if (b == 1 && i() != null) {
                                    dn9 dn9Var2 = this.T;
                                    z77 z77Var2 = dn9Var2 != null ? dn9Var2.a.q3 : null;
                                    ud4 H = ud4.H(i);
                                    TLRPC.Document i2 = i();
                                    if (z77Var2 == null) {
                                        z77Var2 = this.U;
                                    }
                                    H.Z(i2, z77Var2, 1, 1);
                                    this.Q = (byte) 2;
                                    radialProgress2.setIcon(3, true, true);
                                } else if (this.Q == 2 && i() != null) {
                                    ud4.H(i).g(i());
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

    @Override // xsb
    public final void updateColors() {
        this.s.setColor(etb.v0(etb.lg, this.r));
        dk9 dk9Var = this.G;
        if (dk9Var != null) {
            dk9Var.a();
        }
    }

    @Override // qr3
    public final void l(long j, long j2) {
    }
}
