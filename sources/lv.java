// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;
import org.telegram.ui.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class lv extends View implements js3, zse {
    public int H;
    public int I;
    public int J;
    public int K;
    public byte L;
    public boolean M;
    public final int N;
    public zjc O;
    public TLRPC.Document P;
    public z77 Q;
    public final gm5 a;
    public final iy b;
    public gx c;
    public gx d;
    public final RadialProgress2 e;
    public final r2a f;
    public boolean h;
    public int n;
    public final int r;
    public int s;
    public String w;
    public gx x;
    public StaticLayout y;

    public lv(Activity activity, gm5 gm5Var, iy iyVar) {
        super(activity);
        this.r = pm.M(58.0f);
        this.a = gm5Var;
        this.b = iyVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(this, null);
        this.e = radialProgress2;
        radialProgress2.setCircleRadius(pm.M(24.0f));
        this.N = ls3.q(((l) gm5Var).b0).k();
        r2a r2aVar = new r2a(this);
        this.f = r2aVar;
        r2aVar.h = new l0(this, (byte) 21);
    }

    private int getIconForCurrentState() {
        byte b = this.L;
        if (b == 1) {
            return 1;
        }
        if (b == 2) {
            return 2;
        }
        return b == 3 ? 3 : 0;
    }

    @Override // js3
    public final void G(boolean z) {
        a(true);
    }

    @Override // js3
    public final void S(String str) {
        this.e.n(true, 1.0f);
        a(true);
    }

    public final void a(boolean z) {
        int i = ((l) this.a).b0;
        String t = le4.t(null, this.P);
        le4.I(i);
        boolean exists = le4.M(this.P, null, true, true).exists();
        boolean isEmpty = TextUtils.isEmpty(t);
        RadialProgress2 radialProgress2 = this.e;
        if (isEmpty) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        if (exists) {
            ls3.q(i).v(this);
            boolean H = MediaController.x().H(this.Q);
            if (!H || (H && MediaController.x().G())) {
                this.L = (byte) 0;
            } else {
                this.L = (byte) 1;
            }
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            ls3.q(i).a(t, null, this);
            if (le4.I(i).V(t)) {
                this.L = (byte) 3;
                Float s = sq5.z().s(t);
                if (s != null) {
                    radialProgress2.n(z, s.floatValue());
                } else {
                    radialProgress2.n(z, 0.0f);
                }
                radialProgress2.setIcon(getIconForCurrentState(), true, z);
            } else {
                this.L = (byte) 2;
                radialProgress2.n(z, 0.0f);
                radialProgress2.setIcon(getIconForCurrentState(), false, z);
            }
        }
        b();
    }

    public final void b() {
        z77 z77Var;
        int i;
        if (this.P == null || (z77Var = this.Q) == null) {
            return;
        }
        r2a r2aVar = this.f;
        if (!r2aVar.e) {
            r2aVar.g(z77Var.b0);
        }
        if (!MediaController.x().H(this.Q)) {
            int i2 = 0;
            while (true) {
                if (i2 >= this.P.attributes.size()) {
                    i = 0;
                    break;
                }
                jvb jvbVar = this.P.attributes.get(i2);
                if (jvbVar instanceof TLRPC.TL_documentAttributeAudio) {
                    i = (int) jvbVar.duration;
                    break;
                }
                i2++;
            }
        } else {
            i = this.Q.i0;
        }
        String h0 = pm.h0(i, false, false);
        String str = this.w;
        if (str == null || !str.equals(h0)) {
            this.w = h0;
            TextPaint textPaint = l.j1;
            textPaint.setTextSize(pm.M(16.0f));
            this.y = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        TextPaint textPaint2 = l.j1;
        ((l) this.a).getClass();
        textPaint2.setColor(ave.v0(null, ave.A6, false));
        invalidate();
    }

    @Override // zse
    public final void f(ArrayList arrayList) {
        gx gxVar = this.x;
        if (gxVar != null) {
            arrayList.add(gxVar);
        }
        gx gxVar2 = this.c;
        if (gxVar2 != null) {
            arrayList.add(gxVar2);
        }
        gx gxVar3 = this.d;
        if (gxVar3 != null) {
            arrayList.add(gxVar3);
        }
    }

    public z77 getMessageObject() {
        return this.Q;
    }

    @Override // js3
    public int getObserverTag() {
        return this.N;
    }

    @Override // js3
    public final void i(long j, long j2) {
        this.e.n(true, Math.min(1.0f, j / j2));
        if (this.L != 3) {
            a(true);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false);
        gx gxVar = this.x;
        if (gxVar != null) {
            gxVar.k(this);
        }
        gx gxVar2 = this.c;
        if (gxVar2 != null) {
            gxVar2.k(this);
        }
        gx gxVar3 = this.d;
        if (gxVar3 != null) {
            gxVar3.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ls3.q(((l) this.a).b0).v(this);
        gx gxVar = this.x;
        if (gxVar != null) {
            gxVar.h(this);
        }
        gx gxVar2 = this.c;
        if (gxVar2 != null) {
            gxVar2.h(this);
        }
        gx gxVar3 = this.d;
        if (gxVar3 != null) {
            gxVar3.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.O == null) {
            return;
        }
        int i = ave.Te;
        int i2 = ave.Ue;
        int i3 = ave.fd;
        int i4 = ave.gd;
        RadialProgress2 radialProgress2 = this.e;
        radialProgress2.f(i, i2, i3, i4);
        int i5 = ave.me;
        gm5 gm5Var = this.a;
        ((l) gm5Var).getClass();
        radialProgress2.d = ave.t0(i5);
        radialProgress2.draw(canvas);
        canvas.save();
        canvas.translate(this.H, this.I);
        int i6 = ave.fe;
        ((l) gm5Var).getClass();
        int t0 = ave.t0(i6);
        int i7 = ave.ge;
        ((l) gm5Var).getClass();
        int t02 = ave.t0(i7);
        int i8 = ave.ie;
        ((l) gm5Var).getClass();
        int t03 = ave.t0(i8);
        ((l) gm5Var).getClass();
        int t04 = ave.t0(i8);
        int i9 = ave.he;
        ((l) gm5Var).getClass();
        int t05 = ave.t0(i9);
        r2a r2aVar = this.f;
        r2aVar.f(t0, t02, t03, t04, t05);
        r2aVar.b(canvas);
        canvas.restore();
        if (this.y != null) {
            canvas.save();
            canvas.translate(pm.M(54.0f) + this.J, pm.M(6.0f) + this.I);
            this.y.draw(canvas);
            canvas.restore();
        }
        int i10 = 0;
        if (this.x != null) {
            canvas.save();
            this.x.s = pm.M(54.0f) + this.J;
            this.x.w = this.I - pm.M(16.0f);
            gx gxVar = this.x;
            canvas.translate(gxVar.s, gxVar.w);
            l.s(gm5Var, canvas, this, 0);
            this.x.d(canvas, this);
            canvas.restore();
            i10 = 1;
        }
        gx gxVar2 = this.c;
        int i11 = this.r;
        if (gxVar2 != null) {
            canvas.save();
            gx gxVar3 = this.c;
            int i12 = this.n;
            gxVar3.s = i12;
            gxVar3.w = i11;
            canvas.translate(i12, i11);
            l.s(gm5Var, canvas, this, i10);
            this.c.d(canvas, this);
            canvas.restore();
            i10++;
        }
        if (this.d != null) {
            canvas.save();
            gx gxVar4 = this.d;
            int i13 = this.n;
            gxVar4.s = i13;
            gxVar4.w = i11 + this.s;
            canvas.translate(i13, i11 + r5);
            l.s(gm5Var, canvas, this, i10);
            this.d.d(canvas, this);
            canvas.restore();
        }
        l.r(canvas, gm5Var, this.O, getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(rf6.M0(2131754869, null));
        if (this.x != null) {
            sb.append(", ");
            sb.append(this.x.d.getText());
        }
        if (this.c != null) {
            sb.append(", ");
            sb.append(this.c.d.getText());
        }
        if (this.d != null) {
            sb.append(", ");
            sb.append(this.d.d.getText());
        }
        accessibilityNodeInfo.setText(sb);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int M;
        int size = View.MeasureSpec.getSize(i);
        int M2 = pm.M(54.0f);
        zjc zjcVar = this.O;
        if (zjcVar != null) {
            if (zjcVar.level > 0) {
                M = pm.M(18.0f) + pm.M(r0 * 14);
                this.n = M;
            } else {
                M = pm.M(18.0f);
                this.n = M;
            }
            int M3 = (size - M) - pm.M(18.0f);
            int M4 = pm.M(44.0f);
            this.J = pm.M(16.0f);
            int M5 = pm.M(5.0f);
            this.K = M5;
            int i4 = this.J;
            this.e.o(i4, M5, i4 + M4, M5 + M4);
            zjc zjcVar2 = this.O;
            gx m = l.m(this.a, this, null, zjcVar2.caption.text, M3, this.r, zjcVar2, this.b);
            this.c = m;
            if (m != null) {
                int height = this.c.d.getHeight() + pm.M(8.0f);
                this.s = height;
                M2 = dd8.v(8.0f, height, M2);
            }
            i3 = M2;
            zjc zjcVar3 = this.O;
            gx n = l.n(this.a, this, null, zjcVar3.caption.credit, M3, this.r + this.s, zjcVar3, this.b.K ? o3b.a() : Layout.Alignment.ALIGN_NORMAL, 0, this.b);
            this.d = n;
            if (n != null) {
                i3 += this.d.d.getHeight() + pm.M(4.0f);
            }
            if (!this.h && this.O.level <= 0) {
                i3 += pm.M(8.0f);
            }
            String B1 = this.Q.B1(false);
            String D1 = this.Q.D1(false);
            int v = dd8.v(50.0f, this.J, M4);
            this.H = v;
            int M6 = (size - v) - pm.M(18.0f);
            if (TextUtils.isEmpty(D1) && TextUtils.isEmpty(B1)) {
                this.x = null;
                this.I = ((M4 - pm.M(30.0f)) / 2) + this.K;
            } else {
                SpannableStringBuilder spannableStringBuilder = (TextUtils.isEmpty(D1) || TextUtils.isEmpty(B1)) ? !TextUtils.isEmpty(D1) ? new SpannableStringBuilder(D1) : new SpannableStringBuilder(B1) : new SpannableStringBuilder(of4.s(B1, " - ", D1));
                if (!TextUtils.isEmpty(B1)) {
                    spannableStringBuilder.setSpan(new xef(pm.o()), 0, B1.length(), 18);
                }
                CharSequence ellipsize = TextUtils.ellipsize(spannableStringBuilder, ave.I2, M6, TextUtils.TruncateAt.END);
                gx gxVar = new gx(this.a);
                this.x = gxVar;
                gxVar.d = new StaticLayout(ellipsize, l.j1, M6, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.x.n = this.O;
                this.I = pm.M(11.0f) + ((M4 - pm.M(30.0f)) / 2) + this.K;
            }
            this.f.h(M6, pm.M(30.0f));
        } else {
            i3 = 1;
        }
        setMeasuredDimension(size, i3);
        b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0066, code lost:
    
        if (r1 <= (pm.M(48.0f) + r0)) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006c, code lost:
    
        r18.M = true;
        invalidate();
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x006a, code lost:
    
        if (r18.L == 0) goto L23;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (this.f.e(motionEvent.getX() - this.H, motionEvent.getY() - this.I, motionEvent.getAction())) {
            if (motionEvent.getAction() == 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            invalidate();
            return true;
        }
        if (motionEvent.getAction() == 0) {
            if (this.L != -1) {
                if (x >= this.J && x <= pm.M(48.0f) + r2) {
                    if (y >= this.K) {
                    }
                }
            }
        } else if (motionEvent.getAction() == 1) {
            if (this.M) {
                this.M = false;
                playSoundEffect(0);
                int i = ((l) this.a).b0;
                byte b = this.L;
                iy iyVar = this.b;
                RadialProgress2 radialProgress2 = this.e;
                if (b == 0) {
                    if (iyVar != null && MediaController.x().m0(iyVar.w, this.Q, 0L, false, null, 0L)) {
                        this.L = (byte) 1;
                        radialProgress2.setIcon(getIconForCurrentState(), false, true);
                        invalidate();
                    }
                } else if (b == 1) {
                    if (MediaController.x().P(this.Q, true)) {
                        this.L = (byte) 0;
                        radialProgress2.setIcon(getIconForCurrentState(), false, true);
                        invalidate();
                    }
                } else if (b == 2) {
                    radialProgress2.n(false, 0.0f);
                    le4.I(i).a0(this.P, iyVar == null ? null : iyVar.I, 1, 1);
                    this.L = (byte) 3;
                    radialProgress2.setIcon(getIconForCurrentState(), true, true);
                    invalidate();
                } else if (b == 3) {
                    le4.I(i).g(this.P);
                    this.L = (byte) 2;
                    radialProgress2.setIcon(getIconForCurrentState(), false, true);
                    invalidate();
                }
                invalidate();
            }
        } else if (motionEvent.getAction() == 3) {
            this.M = false;
        }
        if (!this.M) {
            if (!l.i(this.a, this.b, motionEvent, this, this.c, this.n, this.r)) {
                if (!l.i(this.a, this.b, motionEvent, this, this.d, this.n, this.r + this.s) && !super.onTouchEvent(motionEvent)) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // js3
    public final void m(long j, long j2) {
    }
}
