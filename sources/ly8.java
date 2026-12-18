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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ly8 extends ch0 implements ifa, zv3, c6c {
    public int H;
    public int I;
    public boolean J;
    public StaticLayout K;
    public int L;
    public int M;
    public int N;
    public boolean e;
    public ug7 f;
    public int h;
    public TextPaint n;
    public jfa r;
    public vb9 s;
    public int w;
    public int x;
    public byte y;

    @Override // zv3
    public final void F(boolean z) {
        v();
    }

    @Override // zv3
    public final void S(String str) {
        v();
    }

    @Override // ifa
    public final void e(float f) {
        ug7 ug7Var = this.f;
        if (ug7Var == null) {
            return;
        }
        ug7Var.b0 = f;
        MediaController.x().f0(this.f, f);
    }

    public final ug7 getMessageObject() {
        return this.f;
    }

    @Override // zv3
    public int getObserverTag() {
        return this.N;
    }

    @Override // zv3
    public final void i(long j, long j2) {
        this.s.a(Math.min(1.0f, j / j2));
        if (this.y != 3) {
            v();
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bw3.q(this.h).v(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f != null) {
            if (!this.e) {
                requestLayout();
                return;
            }
            Point point = cm.q;
            int i = point.y;
            int i2 = point.x;
            if (getParent() instanceof View) {
                View view = (View) getParent();
                int measuredWidth = view.getMeasuredWidth();
                i = view.getMeasuredHeight();
                i2 = measuredWidth;
            }
            j6c.k3.p((int) getY(), i2, i);
            sf7 sf7Var = j6c.k3;
            int measuredWidth2 = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            if (sf7Var != null) {
                sf7Var.setBounds(0, 0, measuredWidth2, measuredHeight);
            }
            j6c.k3.draw(canvas);
            if (this.f == null) {
                return;
            }
            canvas.save();
            byte b = this.y;
            if (b == 0 || b == 1) {
                canvas.translate(this.w, this.x);
                this.r.b(canvas);
            } else {
                canvas.translate(cm.M(12.0f) + this.w, this.x);
                vb9 vb9Var = this.s;
                float f = vb9Var.e / 2;
                float f2 = vb9Var.f / 2.0f;
                canvas.drawRect(0.0f, f - f2, vb9Var.d, f2 + f, vb9Var.a);
                float f3 = vb9Var.e / 2;
                canvas.drawRect(0.0f, f3 - f2, vb9Var.c * vb9Var.d, f2 + f3, vb9Var.b);
            }
            canvas.restore();
            byte b2 = this.y;
            this.n.setColor(-6182221);
            Drawable drawable = j6c.O4[b2][this.J ? 1 : 0];
            int M = cm.M(36.0f);
            ch0.r(((M - drawable.getIntrinsicWidth()) / 2) + this.H, ((M - drawable.getIntrinsicHeight()) / 2) + this.I, drawable);
            drawable.draw(canvas);
            canvas.save();
            canvas.translate(this.L, cm.M(18.0f));
            this.K.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        vb9 vb9Var = this.s;
        if (this.f != null) {
            this.w = cm.M(54.0f);
            this.H = cm.M(10.0f);
            this.L = (getMeasuredWidth() - this.M) - cm.M(16.0f);
            this.r.h((getMeasuredWidth() - cm.M(70.0f)) - this.M, cm.M(30.0f));
            vb9Var.d = (getMeasuredWidth() - cm.M(94.0f)) - this.M;
            vb9Var.e = cm.M(30.0f);
            this.x = cm.M(13.0f);
            this.I = cm.M(10.0f);
            w();
            if (z || !this.e) {
                this.e = true;
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), cm.M(56.0f));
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
        int M = cm.M(36.0f);
        if (motionEvent.getAction() == 0) {
            if (x >= this.H && x <= r5 + M) {
                if (y >= this.I && y <= r0 + M) {
                    this.J = true;
                    invalidate();
                    e = true;
                }
            }
        } else if (this.J) {
            if (motionEvent.getAction() == 1) {
                this.J = false;
                playSoundEffect(0);
                byte b = this.y;
                if (b == 0) {
                    boolean Q = MediaController.x().Q(this.f);
                    if (!this.f.S3()) {
                        TLRPC.Message message = this.f.k;
                        if (message.media_unread && message.peer_id.channel_id == 0) {
                            ep7.s1(this.h).z3(this.f);
                            this.f.k.media_unread = false;
                        }
                    }
                    if (Q) {
                        this.y = (byte) 1;
                        invalidate();
                    }
                } else if (b == 1) {
                    if (MediaController.x().P(this.f, true)) {
                        this.y = (byte) 0;
                        invalidate();
                    }
                } else if (b == 2) {
                    kj4.H(this.h).Z(this.f.F0(), this.f, 1, 0);
                    this.y = (byte) 4;
                    invalidate();
                } else if (b == 3) {
                    kj4.H(this.h).g(this.f.F0());
                    this.y = (byte) 2;
                    invalidate();
                }
                invalidate();
            } else if (motionEvent.getAction() == 3) {
                this.J = false;
                invalidate();
            } else if (motionEvent.getAction() == 2) {
                if (x >= this.H && x <= r3 + M) {
                    if (y >= this.I) {
                    }
                }
                this.J = false;
                invalidate();
            }
        }
        return !e ? super.onTouchEvent(motionEvent) : e;
    }

    public void setMessageObject(ug7 ug7Var) {
        if (this.f != ug7Var) {
            this.h = ug7Var.K1;
            jfa jfaVar = this.r;
            int i = j6c.fe;
            int v0 = j6c.v0(null, i, false);
            int v02 = j6c.v0(null, i, false);
            int i2 = j6c.ie;
            jfaVar.f(v0, v02, j6c.v0(null, i2, false), j6c.v0(null, i2, false), j6c.v0(null, j6c.he, false));
            vb9 vb9Var = this.s;
            vb9Var.a.setColor(-2497813);
            vb9Var.b.setColor(-7944712);
            this.f = ug7Var;
            this.e = false;
            requestLayout();
        }
        v();
    }

    @Override // c6c
    public final void updateColors() {
        try {
            jfa jfaVar = this.r;
            if (jfaVar == null || this.f == null) {
                return;
            }
            int i = j6c.fe;
            int v0 = j6c.v0(null, i, false);
            int v02 = j6c.v0(null, i, false);
            int i2 = j6c.ie;
            jfaVar.f(v0, v02, j6c.v0(null, i2, false), j6c.v0(null, i2, false), j6c.v0(null, j6c.he, false));
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void v() {
        vb9 vb9Var = this.s;
        String T0 = this.f.T0();
        kj4.H(this.h);
        boolean exists = kj4.O(this.f.k, false, true).exists();
        int i = this.h;
        if (exists) {
            bw3.q(i).v(this);
            boolean H = MediaController.x().H(this.f);
            if (!H || (H && MediaController.x().G())) {
                this.y = (byte) 0;
            } else {
                this.y = (byte) 1;
            }
            vb9Var.a(0.0f);
        } else {
            bw3.q(i).a(T0, null, this);
            if (kj4.H(this.h).U(T0)) {
                this.y = (byte) 3;
                Float s = py5.z().s(T0);
                if (s != null) {
                    vb9Var.a(s.floatValue());
                } else {
                    vb9Var.a(0.0f);
                }
            } else {
                this.y = (byte) 2;
                vb9Var.a(0.0f);
            }
        }
        w();
    }

    public final void w() {
        int i;
        TextPaint textPaint = this.n;
        ug7 ug7Var = this.f;
        if (ug7Var == null) {
            return;
        }
        jfa jfaVar = this.r;
        if (!jfaVar.e) {
            jfaVar.g(ug7Var.b0);
        }
        if (!MediaController.x().H(this.f)) {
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
        String h0 = cm.h0(i, true, false);
        this.M = (int) Math.ceil(textPaint.measureText(h0));
        this.K = new StaticLayout(h0, textPaint, this.M, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        invalidate();
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // ifa
    public final void g(float f) {
    }

    @Override // zv3
    public final void n(long j, long j2) {
    }
}
