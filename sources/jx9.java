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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class jx9 extends mw9 implements e8c, l6c, ww9, gx3 {
    public final RadialProgress2 H;
    public final ImageReceiver I;
    public final vw9 J;
    public final int K;
    public final int L;
    public final int M;
    public int N;
    public int O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public byte T;
    public StaticLayout U;
    public StaticLayout V;
    public wz9 W;
    public fi7 a0;
    public TLRPC.Document b0;
    public int c0;
    public boolean d0;
    public int e0;
    public final int n;
    public final h8c r;
    public final Paint s;
    public final Paint w;
    public final TextPaint x;
    public final TextPaint y;

    public jx9(int i, h8c h8cVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new Paint(1);
        this.x = new TextPaint(1);
        this.y = new TextPaint(1);
        int M = cn.M(10.0f);
        this.L = M;
        int M2 = cn.M(44.0f);
        this.M = M2;
        this.N = cn.M(16.0f);
        this.O = cn.M(16.0f);
        this.c0 = -1;
        this.e0 = n9c.b;
        this.n = i;
        this.r = h8cVar;
        setWillNotDraw(false);
        setMinimumHeight(cn.M(66.0f));
        this.K = ix3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, h8cVar);
        this.H = radialProgress2;
        radialProgress2.setCircleRadius(cn.M(24.0f));
        int i2 = this.N;
        radialProgress2.o(i2, M, i2 + M2, M2 + M);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.I = imageReceiver;
        imageReceiver.C1 = true;
        imageReceiver.p0(cn.M(6.0f));
        vw9 vw9Var = new vw9(context, h8cVar, new r39(this, (byte) 7));
        this.J = vw9Var;
        addView(vw9Var.a, mgf.e(-2, -2, 51));
        updateColors();
    }

    @Override // gx3
    public final void G(boolean z) {
        m(true);
    }

    @Override // gx3
    public final void S(String str) {
        this.H.n(true, 1.0f);
        m(true);
    }

    @Override // ww9
    public final boolean a(int i, int i2) {
        return this.J.f(i, i2);
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.fg));
    }

    @Override // ww9
    public final void b() {
        this.J.i();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.J.c(canvas);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i;
        int i2 = this.e0;
        int i3 = n9c.b;
        if (i2 != i3) {
            this.e0 = i3;
            try {
                RadialProgress2 radialProgress2 = this.H;
                h8c h8cVar = this.r;
                if (radialProgress2 != null && (i = this.c0) >= 0) {
                    radialProgress2.d = l8c.u0(i, h8cVar);
                }
                if (this.d0 && (getBackground() instanceof iy9)) {
                    ((iy9) getBackground()).a(l8c.u0(l8c.X5, h8cVar));
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
        super.draw(canvas);
    }

    @Override // mw9
    public final void e(int i) {
        int M = cn.M(16.0f);
        if (this.Q) {
            i = 0;
        }
        int i2 = M + i;
        this.O = i2;
        if (this.P) {
            i2 += cn.M(21.0f);
        }
        this.N = i2;
        int M2 = this.P ? cn.M(31.0f) : this.L;
        int i3 = this.N;
        int i4 = this.M;
        this.H.o(i3, M2, i3 + i4, i4 + M2);
        requestLayout();
    }

    @Override // l6c
    public final void g(ArrayList arrayList) {
        this.J.e(arrayList);
    }

    @Override // ww9
    public px9 getCaptionEditText() {
        return this.J.a;
    }

    @Override // gx3
    public int getObserverTag() {
        return this.K;
    }

    @Override // ww9
    public nn0 getRow() {
        return this.a;
    }

    public final void h(TLRPC.Document document) {
        String str;
        ae7 ae7Var;
        nn0 nn0Var = this.a;
        String str2 = (nn0Var == null || (ae7Var = nn0Var.g) == null) ? null : ae7Var.e;
        File file = TextUtils.isEmpty(str2) ? null : new File(str2);
        String lowerCase = (document == null || (str = document.mime_type) == null) ? "" : str.toLowerCase();
        boolean z = k() && file != null && file.exists() && (lowerCase.startsWith("image/") || lowerCase.equals("video/mp4"));
        boolean i3 = fi7.i3(document);
        this.P = z || i3;
        int M = cn.M(16.0f) + (this.Q ? 0 : this.c);
        this.O = M;
        if (this.P) {
            M += cn.M(21.0f);
        }
        this.N = M;
        int M2 = this.P ? cn.M(31.0f) : this.L;
        int i = this.N;
        int i2 = this.M;
        this.H.o(i, M2, i + i2, i2 + M2);
        ImageReceiver imageReceiver = this.I;
        if (z) {
            imageReceiver.h0(this.O, cn.M(10.0f), cn.M(86.0f), cn.M(86.0f));
            imageReceiver.c0(xz5.g(str2), "86_86", null, null, document, 1);
            return;
        }
        if (!i3) {
            imageReceiver.f();
            return;
        }
        TLRPC.PhotoSize y = ok4.y(document.thumbs, j38.q5, false, null, true);
        wz9 wz9Var = this.W;
        fi7 fi7Var = wz9Var == null ? null : wz9Var.a.t3;
        imageReceiver.h0(this.O, cn.M(10.0f), cn.M(86.0f), cn.M(86.0f));
        xz5 c = y != null ? xz5.c(y, document) : null;
        BitmapDrawable i4 = wz5.i(document.thumbs);
        if (fi7Var == null) {
            fi7Var = this.a0;
        }
        imageReceiver.c0(c, "86_86", i4, null, fi7Var, 1);
    }

    @Override // gx3
    public final void i(long j, long j2) {
        this.H.n(true, j2 <= 0 ? 0.0f : Math.min(1.0f, j / j2));
    }

    public final TLRPC.Document j() {
        ae7 ae7Var;
        nn0 nn0Var = this.a;
        if (nn0Var == null || (ae7Var = nn0Var.g) == null) {
            return null;
        }
        return ae7Var.h;
    }

    public final boolean k() {
        ae7 ae7Var;
        nn0 nn0Var = this.a;
        return (nn0Var == null || (ae7Var = nn0Var.g) == null || !ae7Var.a()) ? false : true;
    }

    public final void l() {
        int i;
        float f;
        ae7 ae7Var;
        TLRPC.Document j = j();
        if (j == null) {
            return;
        }
        if (this.P) {
            i = this.O;
            f = 97.0f;
        } else {
            i = this.N;
            f = 54.0f;
        }
        int max = Math.max(cn.M(40.0f), (((getMeasuredWidth() > 0 ? getMeasuredWidth() : cn.q.x) - (cn.M(f) + i)) - cn.M(16.0f)) - (this.Q ? this.c : 0));
        float M = cn.M(15.0f);
        TextPaint textPaint = this.x;
        textPaint.setTextSize(M);
        textPaint.setTypeface(cn.o());
        float M2 = cn.M(13.0f);
        TextPaint textPaint2 = this.y;
        textPaint2.setTextSize(M2);
        String D = ok4.D(j);
        if (TextUtils.isEmpty(D) && (ae7Var = this.a.g) != null && !TextUtils.isEmpty(ae7Var.e)) {
            D = new File(this.a.g.e).getName();
        }
        if (D == null) {
            D = "";
        }
        CharSequence ellipsize = TextUtils.ellipsize(D, textPaint, max, TextUtils.TruncateAt.END);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.U = new StaticLayout(ellipsize, textPaint, max, alignment, 1.0f, 0.0f, false);
        long j2 = j.size;
        if (j2 <= 0) {
            ae7 ae7Var2 = this.a.g;
            j2 = (ae7Var2 == null || TextUtils.isEmpty(ae7Var2.e)) ? 0L : new File(this.a.g.e).length();
        }
        this.V = new StaticLayout(cn.j0(j2, false, false), textPaint2, max, alignment, 1.0f, 0.0f, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x007a, code lost:
    
        if (r6.exists() == false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(boolean z) {
        File M;
        ae7 ae7Var;
        boolean z2 = this.P;
        h8c h8cVar = this.r;
        RadialProgress2 radialProgress2 = this.H;
        if (z2) {
            radialProgress2.f(l8c.We, l8c.Xe, l8c.Ye, l8c.Ze);
            int i = l8c.Sd;
            this.c0 = i;
            radialProgress2.d = l8c.u0(i, h8cVar);
        } else {
            radialProgress2.f(l8c.Te, l8c.Ue, l8c.fd, l8c.gd);
            int i2 = l8c.me;
            this.c0 = i2;
            radialProgress2.d = l8c.u0(i2, h8cVar);
        }
        boolean k = k();
        int i3 = this.n;
        if (k) {
            ix3.q(i3).v(this);
            radialProgress2.n(z, this.a.g.f);
            radialProgress2.setIcon(3, false, z);
            return;
        }
        String t = ok4.t(null, j());
        nn0 nn0Var = this.a;
        if (nn0Var != null && (ae7Var = nn0Var.g) != null && !TextUtils.isEmpty(ae7Var.e)) {
            M = new File(this.a.g.e);
        }
        if (j() == null) {
            M = null;
        } else {
            ok4.I(i3);
            M = ok4.M(j(), null, false, true);
            if (M == null || !M.exists()) {
                ok4.I(i3);
                M = ok4.M(j(), null, true, true);
            }
        }
        if (M != null && M.exists()) {
            ix3.q(i3).v(this);
            this.T = (byte) 0;
            radialProgress2.setIcon(this.P ? 4 : 5, false, z);
        } else {
            if (TextUtils.isEmpty(t)) {
                return;
            }
            ix3.q(i3).a(t, null, this);
            if (!ok4.I(i3).V(t)) {
                this.T = (byte) 1;
                radialProgress2.n(z, 0.0f);
                radialProgress2.setIcon(2, false, z);
            } else {
                this.T = (byte) 2;
                Float s = wz5.z().s(t);
                radialProgress2.n(z, s != null ? s.floatValue() : 0.0f);
                radialProgress2.setIcon(3, true, z);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.R = true;
        this.H.l(this);
        this.I.H();
        m(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.R = false;
        this.I.J();
        ix3.q(this.n).v(this);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        m6c textSelectionHelper;
        if (j() != null) {
            boolean z = this.P;
            h8c h8cVar = this.r;
            if (z && !this.I.g(canvas)) {
                int u0 = l8c.u0(l8c.re, h8cVar);
                Paint paint = this.w;
                paint.setColor(u0);
                canvas.drawRoundRect(this.O, cn.M(10.0f), cn.M(86.0f) + this.O, cn.M(96.0f), cn.M(6.0f), cn.M(6.0f), paint);
            }
            this.H.draw(canvas);
            if (this.P) {
                i = this.O;
                f = 97.0f;
            } else {
                i = this.N;
                f = 54.0f;
            }
            int M = cn.M(f) + i;
            this.x.setColor(l8c.u0(l8c.oe, h8cVar));
            int M2 = cn.M(12.0f);
            if (this.U != null) {
                canvas.save();
                canvas.translate(M, M2);
                this.U.draw(canvas);
                canvas.restore();
            }
            this.y.setColor(l8c.u0(l8c.Yd, h8cVar));
            StaticLayout staticLayout = this.U;
            int M3 = cn.M(2.0f) + M2 + (staticLayout == null ? 0 : staticLayout.getHeight());
            if (this.V != null) {
                canvas.save();
                canvas.translate(M, M3);
                this.V.draw(canvas);
                canvas.restore();
            }
            if (this.W == null || !(getParent() instanceof RecyclerView) || (textSelectionHelper = this.W.a.getTextSelectionHelper()) == null || !textSelectionHelper.w()) {
                return;
            }
            ((RecyclerView) getParent()).getClass();
            int U = RecyclerView.U(this);
            if (U <= textSelectionHelper.p0 || U > textSelectionHelper.s0) {
                return;
            }
            canvas.drawRoundRect(cn.M(8.0f) + (this.Q ? 0 : this.c), cn.M(2.0f), (getWidth() - (this.Q ? this.c : 0)) - cn.M(8.0f), cn.M(this.P ? 104.0f : 64.0f), cn.M(8.0f), cn.M(8.0f), this.s);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2 = this.Q;
        int i5 = this.c;
        int i6 = 0;
        if (!z2) {
            i6 = i5;
            i5 = 0;
        }
        this.J.g(i6, i5, i3 - i, cn.M(this.P ? 106.0f : 66.0f));
        l();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        boolean z = this.Q;
        int i3 = this.c;
        int i4 = 0;
        if (!z) {
            i4 = i3;
            i3 = 0;
        }
        setMeasuredDimension(size, cn.M(this.P ? 106.0f : 66.0f) + this.J.h(i4, i3, size));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:78:0x011f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Object[] objArr;
        fi7 fi7Var;
        if (motionEvent.getX() >= this.O && motionEvent.getX() <= getWidth() - cn.M(12.0f) && motionEvent.getY() >= cn.M(10.0f)) {
            if (motionEvent.getY() <= cn.M(this.P ? 96.0f : 54.0f)) {
                objArr = true;
                if (motionEvent.getActionMasked() != 0 && objArr == true) {
                    this.S = true;
                    return true;
                }
                if (motionEvent.getActionMasked() == 1 || !this.S) {
                    if (motionEvent.getActionMasked() == 3) {
                        this.S = false;
                    }
                    if (this.S && !super.onTouchEvent(motionEvent)) {
                        return false;
                    }
                } else {
                    this.S = false;
                    if (objArr != false) {
                        playSoundEffect(0);
                        if (k()) {
                            wz9 wz9Var = this.W;
                            if (wz9Var != null) {
                                nn0 nn0Var = this.a;
                                b0a b0aVar = wz9Var.a;
                                e1a e1aVar = (e1a) b0aVar.k4.remove(nn0Var.g);
                                if (e1aVar != null) {
                                    e1aVar.b();
                                }
                                py9 py9Var = b0aVar.U3;
                                if (py9Var != null) {
                                    py9Var.d();
                                }
                                b0aVar.w3.remove(nn0Var);
                                b0aVar.j3.O(true);
                                py9 py9Var2 = b0aVar.U3;
                                if (py9Var2 != null) {
                                    py9Var2.h();
                                }
                                b0aVar.s3.onContentChanged();
                            }
                        } else {
                            byte b = this.T;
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
                                if (activity != null && (fi7Var = this.a0) != null) {
                                    cn.v2(fi7Var, activity, this.r, false);
                                }
                            } else {
                                RadialProgress2 radialProgress2 = this.H;
                                int i = this.n;
                                if (b == 1 && j() != null) {
                                    wz9 wz9Var2 = this.W;
                                    fi7 fi7Var2 = wz9Var2 != null ? wz9Var2.a.t3 : null;
                                    ok4 I = ok4.I(i);
                                    TLRPC.Document j = j();
                                    if (fi7Var2 == null) {
                                        fi7Var2 = this.a0;
                                    }
                                    I.a0(j, fi7Var2, 1, 1);
                                    this.T = (byte) 2;
                                    radialProgress2.setIcon(3, true, true);
                                } else if (this.T == 2 && j() != null) {
                                    ok4.I(i).g(j());
                                    this.T = (byte) 1;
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
        if (this.S) {
        }
        return true;
    }

    @Override // e8c
    public final void updateColors() {
        this.s.setColor(l8c.u0(l8c.fg, this.r));
        vw9 vw9Var = this.J;
        if (vw9Var != null) {
            vw9Var.a();
        }
    }

    @Override // gx3
    public final void n(long j, long j2) {
    }
}
