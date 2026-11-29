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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class pi9 extends rh9 implements tqb, bpb, bi9, qr3 {
    public final RadialProgress2 E;
    public final ImageReceiver F;
    public final ai9 G;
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
    public cl9 T;
    public s67 U;
    public TLRPC.Document V;
    public int W;
    public boolean a0;
    public int b0;
    public final int n;
    public final wqb r;
    public final Paint s;
    public final Paint w;
    public final TextPaint x;
    public final TextPaint y;

    public pi9(int i, wqb wqbVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new Paint(1);
        this.x = new TextPaint(1);
        this.y = new TextPaint(1);
        int L = hm.L(10.0f);
        this.I = L;
        int L2 = hm.L(44.0f);
        this.J = L2;
        this.K = hm.L(16.0f);
        this.L = hm.L(16.0f);
        this.W = -1;
        this.b0 = asb.b;
        this.n = i;
        this.r = wqbVar;
        setWillNotDraw(false);
        setMinimumHeight(hm.L(66.0f));
        this.H = sr3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, wqbVar);
        this.E = radialProgress2;
        radialProgress2.setCircleRadius(hm.L(24.0f));
        int i2 = this.K;
        radialProgress2.p(i2, L, i2 + L2, L2 + L);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.F = imageReceiver;
        imageReceiver.A1 = true;
        imageReceiver.q0(hm.L(6.0f));
        ai9 ai9Var = new ai9(context, wqbVar, new e29(this, (byte) 4));
        this.G = ai9Var;
        addView(ai9Var.a, dve.e(-2, -2, 51));
        updateColors();
    }

    @Override // qr3
    public final void A(boolean z) {
        n(true);
    }

    @Override // qr3
    public final void N(String str) {
        this.E.o(true, 1.0f);
        n(true);
    }

    @Override // bi9
    public final boolean a(int i, int i2) {
        return this.G.f(i, i2);
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.lg));
    }

    @Override // bi9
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
        int i3 = asb.b;
        if (i2 != i3) {
            this.b0 = i3;
            try {
                RadialProgress2 radialProgress2 = this.E;
                wqb wqbVar = this.r;
                if (radialProgress2 != null && (i = this.W) >= 0) {
                    radialProgress2.d = brb.v0(i, wqbVar);
                }
                if (this.a0 && (getBackground() instanceof nj9)) {
                    ((nj9) getBackground()).a(brb.v0(brb.d6, wqbVar));
                }
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
        super.draw(canvas);
    }

    @Override // rh9
    public final void e(int i) {
        int L = hm.L(16.0f);
        if (this.N) {
            i = 0;
        }
        int i2 = L + i;
        this.L = i2;
        if (this.M) {
            i2 += hm.L(21.0f);
        }
        this.K = i2;
        int L2 = this.M ? hm.L(31.0f) : this.I;
        int i3 = this.K;
        int i4 = this.J;
        this.E.p(i3, L2, i3 + i4, i4 + L2);
        requestLayout();
    }

    public final void g(TLRPC.Document document) {
        String str;
        n27 n27Var;
        ml0 ml0Var = this.a;
        String str2 = (ml0Var == null || (n27Var = ml0Var.g) == null) ? null : n27Var.e;
        File file = TextUtils.isEmpty(str2) ? null : new File(str2);
        String lowerCase = (document == null || (str = document.mime_type) == null) ? "" : str.toLowerCase();
        boolean z = j() && file != null && file.exists() && (lowerCase.startsWith("image/") || lowerCase.equals("video/mp4"));
        boolean W2 = s67.W2(document);
        this.M = z || W2;
        int L = hm.L(16.0f) + (this.N ? 0 : this.c);
        this.L = L;
        if (this.M) {
            L += hm.L(21.0f);
        }
        this.K = L;
        int L2 = this.M ? hm.L(31.0f) : this.I;
        int i = this.K;
        int i2 = this.J;
        this.E.p(i, L2, i + i2, i2 + L2);
        ImageReceiver imageReceiver = this.F;
        if (z) {
            imageReceiver.i0(this.L, hm.L(10.0f), hm.L(86.0f), hm.L(86.0f));
            imageReceiver.d0(ep5.g(str2), "86_86", null, null, document, 1);
            return;
        }
        if (!W2) {
            imageReceiver.f();
            return;
        }
        TLRPC.PhotoSize w = ad4.w(document.thumbs, op7.q5, false, null, true);
        cl9 cl9Var = this.T;
        s67 s67Var = cl9Var == null ? null : cl9Var.a.q3;
        imageReceiver.i0(this.L, hm.L(10.0f), hm.L(86.0f), hm.L(86.0f));
        ep5 c = w != null ? ep5.c(w, document) : null;
        BitmapDrawable i3 = dp5.i(document.thumbs);
        if (s67Var == null) {
            s67Var = this.U;
        }
        imageReceiver.d0(c, "86_86", i3, null, s67Var, 1);
    }

    @Override // bi9
    public vi9 getCaptionEditText() {
        return this.G.a;
    }

    @Override // qr3
    public int getObserverTag() {
        return this.H;
    }

    @Override // bi9
    public ml0 getRow() {
        return this.a;
    }

    @Override // qr3
    public final void h(long j, long j2) {
        this.E.o(true, j2 <= 0 ? 0.0f : Math.min(1.0f, j / j2));
    }

    public final TLRPC.Document i() {
        n27 n27Var;
        ml0 ml0Var = this.a;
        if (ml0Var == null || (n27Var = ml0Var.g) == null) {
            return null;
        }
        return n27Var.h;
    }

    public final boolean j() {
        n27 n27Var;
        ml0 ml0Var = this.a;
        return (ml0Var == null || (n27Var = ml0Var.g) == null || !n27Var.a()) ? false : true;
    }

    @Override // bpb
    public final void k(ArrayList arrayList) {
        this.G.e(arrayList);
    }

    public final void m() {
        int i;
        float f;
        n27 n27Var;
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
        int max = Math.max(hm.L(40.0f), (((getMeasuredWidth() > 0 ? getMeasuredWidth() : hm.q.x) - (hm.L(f) + i)) - hm.L(16.0f)) - (this.N ? this.c : 0));
        float L = hm.L(15.0f);
        TextPaint textPaint = this.x;
        textPaint.setTextSize(L);
        textPaint.setTypeface(hm.o());
        float L2 = hm.L(13.0f);
        TextPaint textPaint2 = this.y;
        textPaint2.setTextSize(L2);
        String B = ad4.B(i2);
        if (TextUtils.isEmpty(B) && (n27Var = this.a.g) != null && !TextUtils.isEmpty(n27Var.e)) {
            B = new File(this.a.g.e).getName();
        }
        if (B == null) {
            B = "";
        }
        CharSequence ellipsize = TextUtils.ellipsize(B, textPaint, max, TextUtils.TruncateAt.END);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.R = new StaticLayout(ellipsize, textPaint, max, alignment, 1.0f, 0.0f, false);
        long j = i2.size;
        if (j <= 0) {
            n27 n27Var2 = this.a.g;
            j = (n27Var2 == null || TextUtils.isEmpty(n27Var2.e)) ? 0L : new File(this.a.g.e).length();
        }
        this.S = new StaticLayout(hm.i0(j, false, false), textPaint2, max, alignment, 1.0f, 0.0f, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x007a, code lost:
    
        if (r6.exists() == false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(boolean z) {
        File J;
        n27 n27Var;
        boolean z2 = this.M;
        wqb wqbVar = this.r;
        RadialProgress2 radialProgress2 = this.E;
        if (z2) {
            radialProgress2.g(brb.cf, brb.df, brb.ef, brb.ff);
            int i = brb.Yd;
            this.W = i;
            radialProgress2.d = brb.v0(i, wqbVar);
        } else {
            radialProgress2.g(brb.Ze, brb.af, brb.ld, brb.md);
            int i2 = brb.se;
            this.W = i2;
            radialProgress2.d = brb.v0(i2, wqbVar);
        }
        boolean j = j();
        int i3 = this.n;
        if (j) {
            sr3.q(i3).v(this);
            radialProgress2.o(z, this.a.g.f);
            radialProgress2.setIcon(3, false, z);
            return;
        }
        String r = ad4.r(null, i());
        ml0 ml0Var = this.a;
        if (ml0Var != null && (n27Var = ml0Var.g) != null && !TextUtils.isEmpty(n27Var.e)) {
            J = new File(this.a.g.e);
        }
        if (i() == null) {
            J = null;
        } else {
            ad4.G(i3);
            J = ad4.J(i(), null, false, true);
            if (J == null || !J.exists()) {
                ad4.G(i3);
                J = ad4.J(i(), null, true, true);
            }
        }
        if (J != null && J.exists()) {
            sr3.q(i3).v(this);
            this.Q = (byte) 0;
            radialProgress2.setIcon(this.M ? 4 : 5, false, z);
        } else {
            if (TextUtils.isEmpty(r)) {
                return;
            }
            sr3.q(i3).a(r, null, this);
            if (!ad4.G(i3).S(r)) {
                this.Q = (byte) 1;
                radialProgress2.o(z, 0.0f);
                radialProgress2.setIcon(2, false, z);
            } else {
                this.Q = (byte) 2;
                Float s = dp5.z().s(r);
                radialProgress2.o(z, s != null ? s.floatValue() : 0.0f);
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
        cpb textSelectionHelper;
        if (i() != null) {
            boolean z = this.M;
            wqb wqbVar = this.r;
            if (z && !this.F.h(canvas, null)) {
                int v0 = brb.v0(brb.xe, wqbVar);
                Paint paint = this.w;
                paint.setColor(v0);
                canvas.drawRoundRect(this.L, hm.L(10.0f), hm.L(86.0f) + this.L, hm.L(96.0f), hm.L(6.0f), hm.L(6.0f), paint);
            }
            this.E.draw(canvas);
            if (this.M) {
                i = this.L;
                f = 97.0f;
            } else {
                i = this.K;
                f = 54.0f;
            }
            int L = hm.L(f) + i;
            this.x.setColor(brb.v0(brb.ue, wqbVar));
            int L2 = hm.L(12.0f);
            if (this.R != null) {
                canvas.save();
                canvas.translate(L, L2);
                this.R.draw(canvas);
                canvas.restore();
            }
            this.y.setColor(brb.v0(brb.ee, wqbVar));
            StaticLayout staticLayout = this.R;
            int L3 = hm.L(2.0f) + L2 + (staticLayout == null ? 0 : staticLayout.getHeight());
            if (this.S != null) {
                canvas.save();
                canvas.translate(L, L3);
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
            canvas.drawRoundRect(hm.L(8.0f) + (this.N ? 0 : this.c), hm.L(2.0f), (getWidth() - (this.N ? this.c : 0)) - hm.L(8.0f), hm.L(this.M ? 104.0f : 64.0f), hm.L(8.0f), hm.L(8.0f), this.s);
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
        this.G.g(i6, i5, i3 - i, hm.L(this.M ? 106.0f : 66.0f));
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
        setMeasuredDimension(size, hm.L(this.M ? 106.0f : 66.0f) + this.G.h(i4, i3, size));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:78:0x011f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Object[] objArr;
        s67 s67Var;
        if (motionEvent.getX() >= this.L && motionEvent.getX() <= getWidth() - hm.L(12.0f) && motionEvent.getY() >= hm.L(10.0f)) {
            if (motionEvent.getY() <= hm.L(this.M ? 96.0f : 54.0f)) {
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
                            cl9 cl9Var = this.T;
                            if (cl9Var != null) {
                                ml0 ml0Var = this.a;
                                hl9 hl9Var = cl9Var.a;
                                km9 km9Var = (km9) hl9Var.h4.remove(ml0Var.g);
                                if (km9Var != null) {
                                    km9Var.b();
                                }
                                uj9 uj9Var = hl9Var.R3;
                                if (uj9Var != null) {
                                    uj9Var.d();
                                }
                                hl9Var.t3.remove(ml0Var);
                                hl9Var.g3.O(true);
                                uj9 uj9Var2 = hl9Var.R3;
                                if (uj9Var2 != null) {
                                    uj9Var2.h();
                                }
                                hl9Var.p3.onContentChanged();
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
                                if (activity != null && (s67Var = this.U) != null) {
                                    hm.r2(s67Var, activity, this.r, false);
                                }
                            } else {
                                RadialProgress2 radialProgress2 = this.E;
                                int i = this.n;
                                if (b == 1 && i() != null) {
                                    cl9 cl9Var2 = this.T;
                                    s67 s67Var2 = cl9Var2 != null ? cl9Var2.a.q3 : null;
                                    ad4 G = ad4.G(i);
                                    TLRPC.Document i2 = i();
                                    if (s67Var2 == null) {
                                        s67Var2 = this.U;
                                    }
                                    G.X(i2, s67Var2, 1, 1);
                                    this.Q = (byte) 2;
                                    radialProgress2.setIcon(3, true, true);
                                } else if (this.Q == 2 && i() != null) {
                                    ad4.G(i).f(i());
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

    @Override // tqb
    public final void updateColors() {
        this.s.setColor(brb.v0(brb.lg, this.r));
        ai9 ai9Var = this.G;
        if (ai9Var != null) {
            ai9Var.a();
        }
    }

    @Override // qr3
    public final void l(long j, long j2) {
    }
}
