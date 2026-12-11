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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class oq8 extends rg0 implements h6a, ss3, bwb {
    public int E;
    public int F;
    public boolean G;
    public StaticLayout H;
    public int I;
    public int J;
    public int K;
    public boolean e;
    public ca7 f;
    public int h;
    public TextPaint n;
    public i6a r;
    public v39 s;
    public int w;
    public int x;
    public byte y;

    @Override // ss3
    public final void C(boolean z) {
        v();
    }

    @Override // ss3
    public final void O(String str) {
        v();
    }

    @Override // h6a
    public final void f(float f) {
        ca7 ca7Var = this.f;
        if (ca7Var == null) {
            return;
        }
        ca7Var.b0 = f;
        MediaController.y().g0(this.f, f);
    }

    public final ca7 getMessageObject() {
        return this.f;
    }

    @Override // ss3
    public int getObserverTag() {
        return this.K;
    }

    @Override // ss3
    public final void h(long j, long j2) {
        this.s.a(Math.min(1.0f, j / j2));
        if (this.y != 3) {
            v();
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        us3.q(this.h).v(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f != null) {
            if (!this.e) {
                requestLayout();
                return;
            }
            Point point = am.q;
            int i = point.y;
            int i2 = point.x;
            if (getParent() instanceof View) {
                View view = (View) getParent();
                int measuredWidth = view.getMeasuredWidth();
                i = view.getMeasuredHeight();
                i2 = measuredWidth;
            }
            jwb.q3.o((int) getY(), i2, i);
            b97 b97Var = jwb.q3;
            int measuredWidth2 = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            if (b97Var != null) {
                b97Var.setBounds(0, 0, measuredWidth2, measuredHeight);
            }
            jwb.q3.draw(canvas);
            if (this.f == null) {
                return;
            }
            canvas.save();
            byte b = this.y;
            if (b == 0 || b == 1) {
                canvas.translate(this.w, this.x);
                this.r.b(canvas);
            } else {
                canvas.translate(am.M(12.0f) + this.w, this.x);
                v39 v39Var = this.s;
                float f = v39Var.e / 2;
                float f2 = v39Var.f / 2.0f;
                canvas.drawRect(0.0f, f - f2, v39Var.d, f2 + f, v39Var.a);
                float f3 = v39Var.e / 2;
                canvas.drawRect(0.0f, f3 - f2, v39Var.c * v39Var.d, f2 + f3, v39Var.b);
            }
            canvas.restore();
            byte b2 = this.y;
            this.n.setColor(-6182221);
            Drawable drawable = jwb.U4[b2][this.G ? 1 : 0];
            int M = am.M(36.0f);
            rg0.s(((M - drawable.getIntrinsicWidth()) / 2) + this.E, ((M - drawable.getIntrinsicHeight()) / 2) + this.F, drawable);
            drawable.draw(canvas);
            canvas.save();
            canvas.translate(this.I, am.M(18.0f));
            this.H.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        v39 v39Var = this.s;
        if (this.f != null) {
            this.w = am.M(54.0f);
            this.E = am.M(10.0f);
            this.I = (getMeasuredWidth() - this.J) - am.M(16.0f);
            this.r.h((getMeasuredWidth() - am.M(70.0f)) - this.J, am.M(30.0f));
            v39Var.d = (getMeasuredWidth() - am.M(94.0f)) - this.J;
            v39Var.e = am.M(30.0f);
            this.x = am.M(13.0f);
            this.F = am.M(10.0f);
            w();
            if (z || !this.e) {
                this.e = true;
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), am.M(56.0f));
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
        boolean e = this.r.e(motionEvent.getX() - this.w, motionEvent.getY() - this.x, motionEvent.getAction());
        if (e) {
            if (motionEvent.getAction() == 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            invalidate();
            return e;
        }
        int M = am.M(36.0f);
        if (motionEvent.getAction() == 0) {
            if (x >= this.E && x <= r5 + M) {
                if (y >= this.F && y <= r0 + M) {
                    this.G = true;
                    invalidate();
                    e = true;
                }
            }
        } else if (this.G) {
            if (motionEvent.getAction() == 1) {
                this.G = false;
                playSoundEffect(0);
                byte b = this.y;
                if (b == 0) {
                    boolean R = MediaController.y().R(this.f);
                    if (!this.f.O3()) {
                        TLRPC.Message message = this.f.k;
                        if (message.media_unread && message.peer_id.channel_id == 0) {
                            li7.s1(this.h).z3(this.f);
                            this.f.k.media_unread = false;
                        }
                    }
                    if (R) {
                        this.y = (byte) 1;
                        invalidate();
                    }
                } else if (b == 1) {
                    if (MediaController.y().Q(this.f, true)) {
                        this.y = (byte) 0;
                        invalidate();
                    }
                } else if (b == 2) {
                    gf4.H(this.h).Z(this.f.F0(), this.f, 1, 0);
                    this.y = (byte) 4;
                    invalidate();
                } else if (b == 3) {
                    gf4.H(this.h).g(this.f.F0());
                    this.y = (byte) 2;
                    invalidate();
                }
                invalidate();
            } else if (motionEvent.getAction() == 3) {
                this.G = false;
                invalidate();
            } else if (motionEvent.getAction() == 2) {
                if (x >= this.E && x <= r3 + M) {
                    if (y >= this.F) {
                    }
                }
                this.G = false;
                invalidate();
            }
        }
        return !e ? super.onTouchEvent(motionEvent) : e;
    }

    public void setMessageObject(ca7 ca7Var) {
        if (this.f != ca7Var) {
            this.h = ca7Var.K1;
            i6a i6aVar = this.r;
            int i = jwb.le;
            int x0 = jwb.x0(null, i, false);
            int x02 = jwb.x0(null, i, false);
            int i2 = jwb.oe;
            i6aVar.f(x0, x02, jwb.x0(null, i2, false), jwb.x0(null, i2, false), jwb.x0(null, jwb.ne, false));
            v39 v39Var = this.s;
            v39Var.a.setColor(-2497813);
            v39Var.b.setColor(-7944712);
            this.f = ca7Var;
            this.e = false;
            requestLayout();
        }
        v();
    }

    @Override // bwb
    public final void updateColors() {
        try {
            i6a i6aVar = this.r;
            if (i6aVar == null || this.f == null) {
                return;
            }
            int i = jwb.le;
            int x0 = jwb.x0(null, i, false);
            int x02 = jwb.x0(null, i, false);
            int i2 = jwb.oe;
            i6aVar.f(x0, x02, jwb.x0(null, i2, false), jwb.x0(null, i2, false), jwb.x0(null, jwb.ne, false));
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final void v() {
        v39 v39Var = this.s;
        String T0 = this.f.T0();
        gf4.H(this.h);
        boolean exists = gf4.O(this.f.k, false, true).exists();
        int i = this.h;
        if (exists) {
            us3.q(i).v(this);
            boolean I = MediaController.y().I(this.f);
            if (!I || (I && MediaController.y().H())) {
                this.y = (byte) 0;
            } else {
                this.y = (byte) 1;
            }
            v39Var.a(0.0f);
        } else {
            us3.q(i).a(T0, null, this);
            if (gf4.H(this.h).U(T0)) {
                this.y = (byte) 3;
                Float s = us5.z().s(T0);
                if (s != null) {
                    v39Var.a(s.floatValue());
                } else {
                    v39Var.a(0.0f);
                }
            } else {
                this.y = (byte) 2;
                v39Var.a(0.0f);
            }
        }
        w();
    }

    public final void w() {
        int i;
        TextPaint textPaint = this.n;
        ca7 ca7Var = this.f;
        if (ca7Var == null) {
            return;
        }
        i6a i6aVar = this.r;
        if (!i6aVar.e) {
            i6aVar.g(ca7Var.b0);
        }
        if (!MediaController.y().I(this.f)) {
            int i2 = 0;
            while (true) {
                if (i2 >= this.f.F0().attributes.size()) {
                    i = 0;
                    break;
                }
                TLRPC.DocumentAttribute documentAttribute = this.f.F0().attributes.get(i2);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                    i = (int) documentAttribute.duration;
                    break;
                }
                i2++;
            }
        } else {
            i = this.f.i0;
        }
        String h0 = am.h0(i, true, false);
        this.J = (int) Math.ceil(textPaint.measureText(h0));
        this.H = new StaticLayout(h0, textPaint, this.J, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        invalidate();
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // h6a
    public final void g(float f) {
    }

    @Override // ss3
    public final void m(long j, long j2) {
    }
}
