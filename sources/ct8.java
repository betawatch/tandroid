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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ct8 extends hh0 implements r8a, zt3, rle {
    public int H;
    public int I;
    public boolean J;
    public StaticLayout K;
    public int L;
    public int M;
    public int N;
    public boolean e;
    public dc7 f;
    public int h;
    public TextPaint n;
    public s8a r;
    public e69 s;
    public int w;
    public int x;
    public byte y;

    @Override // zt3
    public final void H(boolean z) {
        u();
    }

    @Override // zt3
    public final void T(String str) {
        u();
    }

    @Override // r8a
    public final void g(float f) {
        dc7 dc7Var = this.f;
        if (dc7Var == null) {
            return;
        }
        dc7Var.b0 = f;
        MediaController.x().f0(this.f, f);
    }

    public final dc7 getMessageObject() {
        return this.f;
    }

    @Override // zt3
    public int getObserverTag() {
        return this.N;
    }

    @Override // zt3
    public final void j(long j, long j2) {
        this.s.a(Math.min(1.0f, j / j2));
        if (this.y != 3) {
            u();
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bu3.q(this.h).v(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f != null) {
            if (!this.e) {
                requestLayout();
                return;
            }
            Point point = nm.q;
            int i = point.y;
            int i2 = point.x;
            if (getParent() instanceof View) {
                View view = (View) getParent();
                int measuredWidth = view.getMeasuredWidth();
                i = view.getMeasuredHeight();
                i2 = measuredWidth;
            }
            yle.k3.o((int) getY(), i2, i);
            db7 db7Var = yle.k3;
            int measuredWidth2 = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            if (db7Var != null) {
                db7Var.setBounds(0, 0, measuredWidth2, measuredHeight);
            }
            yle.k3.draw(canvas);
            if (this.f == null) {
                return;
            }
            canvas.save();
            byte b = this.y;
            if (b == 0 || b == 1) {
                canvas.translate(this.w, this.x);
                this.r.b(canvas);
            } else {
                canvas.translate(nm.M(12.0f) + this.w, this.x);
                e69 e69Var = this.s;
                float f = e69Var.e / 2;
                float f2 = e69Var.f / 2.0f;
                canvas.drawRect(0.0f, f - f2, e69Var.d, f2 + f, e69Var.a);
                float f3 = e69Var.e / 2;
                canvas.drawRect(0.0f, f3 - f2, e69Var.c * e69Var.d, f2 + f3, e69Var.b);
            }
            canvas.restore();
            byte b2 = this.y;
            this.n.setColor(-6182221);
            Drawable drawable = yle.O4[b2][this.J ? 1 : 0];
            int M = nm.M(36.0f);
            hh0.r(((M - drawable.getIntrinsicWidth()) / 2) + this.H, ((M - drawable.getIntrinsicHeight()) / 2) + this.I, drawable);
            drawable.draw(canvas);
            canvas.save();
            canvas.translate(this.L, nm.M(18.0f));
            this.K.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        e69 e69Var = this.s;
        if (this.f != null) {
            this.w = nm.M(54.0f);
            this.H = nm.M(10.0f);
            this.L = (getMeasuredWidth() - this.M) - nm.M(16.0f);
            this.r.h((getMeasuredWidth() - nm.M(70.0f)) - this.M, nm.M(30.0f));
            e69Var.d = (getMeasuredWidth() - nm.M(94.0f)) - this.M;
            e69Var.e = nm.M(30.0f);
            this.x = nm.M(13.0f);
            this.I = nm.M(10.0f);
            v();
            if (z || !this.e) {
                this.e = true;
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), nm.M(56.0f));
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
        int M = nm.M(36.0f);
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
                    if (!this.f.b4()) {
                        TLRPC.Message message = this.f.k;
                        if (message.media_unread && message.peer_id.channel_id == 0) {
                            mk7.w1(this.h).C3(this.f);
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
                    pg4.I(this.h).a0(this.f.I0(), this.f, 1, 0);
                    this.y = (byte) 4;
                    invalidate();
                } else if (b == 3) {
                    pg4.I(this.h).g(this.f.I0());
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

    public void setMessageObject(dc7 dc7Var) {
        if (this.f != dc7Var) {
            this.h = dc7Var.K1;
            s8a s8aVar = this.r;
            int i = yle.fe;
            int v0 = yle.v0(null, i, false);
            int v02 = yle.v0(null, i, false);
            int i2 = yle.ie;
            s8aVar.f(v0, v02, yle.v0(null, i2, false), yle.v0(null, i2, false), yle.v0(null, yle.he, false));
            e69 e69Var = this.s;
            e69Var.a.setColor(-2497813);
            e69Var.b.setColor(-7944712);
            this.f = dc7Var;
            this.e = false;
            requestLayout();
        }
        u();
    }

    public final void u() {
        e69 e69Var = this.s;
        String W0 = this.f.W0();
        pg4.I(this.h);
        boolean exists = pg4.P(this.f.k, false, true).exists();
        int i = this.h;
        if (exists) {
            bu3.q(i).v(this);
            boolean H = MediaController.x().H(this.f);
            if (!H || (H && MediaController.x().G())) {
                this.y = (byte) 0;
            } else {
                this.y = (byte) 1;
            }
            e69Var.a(0.0f);
        } else {
            bu3.q(i).a(W0, null, this);
            if (pg4.I(this.h).V(W0)) {
                this.y = (byte) 3;
                Float s = zt5.z().s(W0);
                if (s != null) {
                    e69Var.a(s.floatValue());
                } else {
                    e69Var.a(0.0f);
                }
            } else {
                this.y = (byte) 2;
                e69Var.a(0.0f);
            }
        }
        v();
    }

    @Override // rle
    public final void updateColors() {
        try {
            s8a s8aVar = this.r;
            if (s8aVar == null || this.f == null) {
                return;
            }
            int i = yle.fe;
            int v0 = yle.v0(null, i, false);
            int v02 = yle.v0(null, i, false);
            int i2 = yle.ie;
            s8aVar.f(v0, v02, yle.v0(null, i2, false), yle.v0(null, i2, false), yle.v0(null, yle.he, false));
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void v() {
        int i;
        TextPaint textPaint = this.n;
        dc7 dc7Var = this.f;
        if (dc7Var == null) {
            return;
        }
        s8a s8aVar = this.r;
        if (!s8aVar.e) {
            s8aVar.g(dc7Var.b0);
        }
        if (!MediaController.x().H(this.f)) {
            int i2 = 0;
            while (true) {
                if (i2 >= this.f.I0().attributes.size()) {
                    i = 0;
                    break;
                }
                u0c u0cVar = this.f.I0().attributes.get(i2);
                if (u0cVar instanceof TLRPC.TL_documentAttributeAudio) {
                    i = (int) u0cVar.duration;
                    break;
                }
                i2++;
            }
        } else {
            i = this.f.i0;
        }
        String h0 = nm.h0(i, true, false);
        this.M = (int) Math.ceil(textPaint.measureText(h0));
        this.K = new StaticLayout(h0, textPaint, this.M, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        invalidate();
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // r8a
    public final void i(float f) {
    }

    @Override // zt3
    public final void n(long j, long j2) {
    }
}
