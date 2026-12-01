// default package

import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class nn8 extends tf0 implements k3a, rr3, vsb {
    public byte E;
    public int F;
    public int G;
    public boolean H;
    public StaticLayout I;
    public int J;
    public int K;
    public int L;
    public boolean f;
    public a87 h;
    public int n;
    public TextPaint r;
    public l3a s;
    public n09 w;
    public int x;
    public int y;

    @Override // rr3
    public final void B(boolean z) {
        w();
    }

    @Override // rr3
    public final void N(String str) {
        w();
    }

    @Override // k3a
    public final void g(float f) {
        a87 a87Var = this.h;
        if (a87Var == null) {
            return;
        }
        a87Var.b0 = f;
        MediaController.z().k0(this.h, f);
    }

    public final a87 getMessageObject() {
        return this.h;
    }

    @Override // rr3
    public int getObserverTag() {
        return this.L;
    }

    @Override // rr3
    public final void h(long j, long j2) {
        this.w.a(Math.min(1.0f, j / j2));
        if (this.E != 3) {
            w();
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tr3.q(this.n).v(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.h != null) {
            if (!this.f) {
                requestLayout();
                return;
            }
            Point point = gl.q;
            int i = point.y;
            int i2 = point.x;
            if (getParent() instanceof View) {
                View view = (View) getParent();
                int measuredWidth = view.getMeasuredWidth();
                i = view.getMeasuredHeight();
                i2 = measuredWidth;
            }
            ctb.q3.o((int) getY(), i2, i);
            z67 z67Var = ctb.q3;
            int measuredWidth2 = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            if (z67Var != null) {
                z67Var.setBounds(0, 0, measuredWidth2, measuredHeight);
            }
            ctb.q3.draw(canvas);
            if (this.h == null) {
                return;
            }
            canvas.save();
            byte b = this.E;
            if (b == 0 || b == 1) {
                canvas.translate(this.x, this.y);
                this.s.b(canvas);
            } else {
                canvas.translate(gl.M(12.0f) + this.x, this.y);
                n09 n09Var = this.w;
                float f = n09Var.e / 2;
                float f2 = n09Var.f / 2.0f;
                canvas.drawRect(0.0f, f - f2, n09Var.d, f2 + f, n09Var.a);
                float f3 = n09Var.e / 2;
                canvas.drawRect(0.0f, f3 - f2, n09Var.c * n09Var.d, f2 + f3, n09Var.b);
            }
            canvas.restore();
            byte b2 = this.E;
            this.r.setColor(-6182221);
            Drawable drawable = ctb.U4[b2][this.H ? 1 : 0];
            int M = gl.M(36.0f);
            tf0.s(((M - drawable.getIntrinsicWidth()) / 2) + this.F, ((M - drawable.getIntrinsicHeight()) / 2) + this.G, drawable);
            drawable.draw(canvas);
            canvas.save();
            canvas.translate(this.J, gl.M(18.0f));
            this.I.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        n09 n09Var = this.w;
        if (this.h != null) {
            this.x = gl.M(54.0f);
            this.F = gl.M(10.0f);
            this.J = (getMeasuredWidth() - this.K) - gl.M(16.0f);
            this.s.h((getMeasuredWidth() - gl.M(70.0f)) - this.K, gl.M(30.0f));
            n09Var.d = (getMeasuredWidth() - gl.M(94.0f)) - this.K;
            n09Var.e = gl.M(30.0f);
            this.y = gl.M(13.0f);
            this.G = gl.M(10.0f);
            x();
            if (z || !this.f) {
                this.f = true;
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), gl.M(56.0f));
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x0129, code lost:
    
        if (r1 <= (r0 + r4)) goto L58;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        boolean e = this.s.e(motionEvent.getX() - this.x, motionEvent.getY() - this.y, motionEvent.getAction());
        if (e) {
            if (motionEvent.getAction() == 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            invalidate();
            return e;
        }
        int M = gl.M(36.0f);
        if (motionEvent.getAction() == 0) {
            if (x >= this.F && x <= r5 + M) {
                if (y >= this.G && y <= r0 + M) {
                    this.H = true;
                    invalidate();
                    e = true;
                }
            }
        } else if (this.H) {
            if (motionEvent.getAction() == 1) {
                this.H = false;
                playSoundEffect(0);
                byte b = this.E;
                if (b == 0) {
                    boolean V = MediaController.z().V(this.h);
                    if (!this.h.N3()) {
                        TLRPC.Message message = this.h.k;
                        if (message.media_unread && message.peer_id.channel_id == 0) {
                            fg7.s1(this.n).z3(this.h);
                            this.h.k.media_unread = false;
                        }
                    }
                    if (V) {
                        this.E = (byte) 1;
                        invalidate();
                    }
                } else if (b == 1) {
                    if (MediaController.z().U(this.h, true)) {
                        this.E = (byte) 0;
                        invalidate();
                    }
                } else if (b == 2) {
                    vd4.H(this.n).Z(this.h.F0(), this.h, 1, 0);
                    this.E = (byte) 4;
                    invalidate();
                } else if (b == 3) {
                    vd4.H(this.n).g(this.h.F0());
                    this.E = (byte) 2;
                    invalidate();
                }
                invalidate();
            } else if (motionEvent.getAction() == 3) {
                this.H = false;
                invalidate();
            } else if (motionEvent.getAction() == 2) {
                if (x >= this.F && x <= r3 + M) {
                    if (y >= this.G) {
                    }
                }
                this.H = false;
                invalidate();
            }
        }
        return !e ? super.onTouchEvent(motionEvent) : e;
    }

    public void setMessageObject(a87 a87Var) {
        if (this.h != a87Var) {
            this.n = a87Var.K1;
            l3a l3aVar = this.s;
            int i = ctb.le;
            int w0 = ctb.w0(null, i, false);
            int w02 = ctb.w0(null, i, false);
            int i2 = ctb.oe;
            l3aVar.f(w0, w02, ctb.w0(null, i2, false), ctb.w0(null, i2, false), ctb.w0(null, ctb.ne, false));
            n09 n09Var = this.w;
            n09Var.a.setColor(-2497813);
            n09Var.b.setColor(-7944712);
            this.h = a87Var;
            this.f = false;
            requestLayout();
        }
        w();
    }

    @Override // vsb
    public final void updateColors() {
        try {
            l3a l3aVar = this.s;
            if (l3aVar == null || this.h == null) {
                return;
            }
            int i = ctb.le;
            int w0 = ctb.w0(null, i, false);
            int w02 = ctb.w0(null, i, false);
            int i2 = ctb.oe;
            l3aVar.f(w0, w02, ctb.w0(null, i2, false), ctb.w0(null, i2, false), ctb.w0(null, ctb.ne, false));
            invalidate();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    public final void w() {
        n09 n09Var = this.w;
        String S0 = this.h.S0();
        vd4.H(this.n);
        boolean exists = vd4.O(this.h.k, false, true).exists();
        int i = this.n;
        if (exists) {
            tr3.q(i).v(this);
            boolean H = MediaController.z().H(this.h);
            if (!H || (H && MediaController.z().G())) {
                this.E = (byte) 0;
            } else {
                this.E = (byte) 1;
            }
            n09Var.a(0.0f);
        } else {
            tr3.q(i).a(S0, null, this);
            if (vd4.H(this.n).U(S0)) {
                this.E = (byte) 3;
                Float s = iq5.z().s(S0);
                if (s != null) {
                    n09Var.a(s.floatValue());
                } else {
                    n09Var.a(0.0f);
                }
            } else {
                this.E = (byte) 2;
                n09Var.a(0.0f);
            }
        }
        x();
    }

    public final void x() {
        int i;
        TextPaint textPaint = this.r;
        a87 a87Var = this.h;
        if (a87Var == null) {
            return;
        }
        l3a l3aVar = this.s;
        if (!l3aVar.e) {
            l3aVar.g(a87Var.b0);
        }
        if (!MediaController.z().H(this.h)) {
            int i2 = 0;
            while (true) {
                if (i2 >= this.h.F0().attributes.size()) {
                    i = 0;
                    break;
                }
                TLRPC.DocumentAttribute documentAttribute = this.h.F0().attributes.get(i2);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                    i = (int) documentAttribute.duration;
                    break;
                }
                i2++;
            }
        } else {
            i = this.h.i0;
        }
        String h0 = gl.h0(i, true, false);
        this.K = (int) Math.ceil(textPaint.measureText(h0));
        this.I = new StaticLayout(h0, textPaint, this.K, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        invalidate();
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // k3a
    public final void i(float f) {
    }

    @Override // rr3
    public final void l(long j, long j2) {
    }
}
