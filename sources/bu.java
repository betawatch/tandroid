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
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.RadialProgress2;
import org.telegram.ui.o;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class bu extends View implements tq3, pob {
    public int E;
    public int F;
    public int G;
    public int H;
    public byte I;
    public boolean J;
    public final int K;
    public TL_iv.pageBlockAudio L;
    public TLRPC.Document M;
    public y57 N;
    public final wj5 a;
    public final dx b;
    public bw c;
    public bw d;
    public final RadialProgress2 e;
    public final c1a f;
    public boolean h;
    public int n;
    public final int r;
    public int s;
    public String w;
    public bw x;
    public StaticLayout y;

    public bu(Activity activity, wj5 wj5Var, dx dxVar) {
        super(activity);
        this.r = gl.M(58.0f);
        this.a = wj5Var;
        this.b = dxVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(this, null);
        this.e = radialProgress2;
        radialProgress2.setCircleRadius(gl.M(24.0f));
        this.K = vq3.q(((o) wj5Var).Y).k();
        c1a c1aVar = new c1a(this);
        this.f = c1aVar;
        c1aVar.h = new m0(this, (byte) 19);
    }

    private int getIconForCurrentState() {
        byte b = this.I;
        if (b == 1) {
            return 1;
        }
        if (b == 2) {
            return 2;
        }
        return b == 3 ? 3 : 0;
    }

    @Override // tq3
    public final void B(boolean z) {
        a(true);
    }

    @Override // tq3
    public final void M(String str) {
        this.e.o(true, 1.0f);
        a(true);
    }

    public final void a(boolean z) {
        int i = ((o) this.a).Y;
        String s = tc4.s(null, this.M);
        tc4.H(i);
        boolean exists = tc4.K(this.M, null, true, true).exists();
        boolean isEmpty = TextUtils.isEmpty(s);
        RadialProgress2 radialProgress2 = this.e;
        if (isEmpty) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        if (exists) {
            vq3.q(i).v(this);
            boolean H = MediaController.z().H(this.N);
            if (!H || (H && MediaController.z().G())) {
                this.I = (byte) 0;
            } else {
                this.I = (byte) 1;
            }
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            vq3.q(i).a(s, null, this);
            if (tc4.H(i).T(s)) {
                this.I = (byte) 3;
                Float s2 = ho5.z().s(s);
                if (s2 != null) {
                    radialProgress2.o(z, s2.floatValue());
                } else {
                    radialProgress2.o(z, 0.0f);
                }
                radialProgress2.setIcon(getIconForCurrentState(), true, z);
            } else {
                this.I = (byte) 2;
                radialProgress2.o(z, 0.0f);
                radialProgress2.setIcon(getIconForCurrentState(), false, z);
            }
        }
        b();
    }

    public final void b() {
        y57 y57Var;
        int i;
        if (this.M == null || (y57Var = this.N) == null) {
            return;
        }
        c1a c1aVar = this.f;
        if (!c1aVar.e) {
            c1aVar.g(y57Var.b0);
        }
        if (!MediaController.z().H(this.N)) {
            int i2 = 0;
            while (true) {
                if (i2 >= this.M.attributes.size()) {
                    i = 0;
                    break;
                }
                TLRPC.DocumentAttribute documentAttribute = this.M.attributes.get(i2);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                    i = (int) documentAttribute.duration;
                    break;
                }
                i2++;
            }
        } else {
            i = this.N.i0;
        }
        String h0 = gl.h0(i, false, false);
        String str = this.w;
        if (str == null || !str.equals(h0)) {
            this.w = h0;
            TextPaint textPaint = o.g1;
            textPaint.setTextSize(gl.M(16.0f));
            this.y = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        TextPaint textPaint2 = o.g1;
        ((o) this.a).getClass();
        textPaint2.setColor(pqb.w0(null, pqb.G6, false));
        invalidate();
    }

    public y57 getMessageObject() {
        return this.N;
    }

    @Override // tq3
    public int getObserverTag() {
        return this.K;
    }

    @Override // tq3
    public final void i(long j, long j2) {
        this.e.o(true, Math.min(1.0f, j / j2));
        if (this.I != 3) {
            a(true);
        }
    }

    @Override // pob
    public final void k(ArrayList arrayList) {
        bw bwVar = this.x;
        if (bwVar != null) {
            arrayList.add(bwVar);
        }
        bw bwVar2 = this.c;
        if (bwVar2 != null) {
            arrayList.add(bwVar2);
        }
        bw bwVar3 = this.d;
        if (bwVar3 != null) {
            arrayList.add(bwVar3);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false);
        bw bwVar = this.x;
        if (bwVar != null) {
            bwVar.i(this);
        }
        bw bwVar2 = this.c;
        if (bwVar2 != null) {
            bwVar2.i(this);
        }
        bw bwVar3 = this.d;
        if (bwVar3 != null) {
            bwVar3.i(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        vq3.q(((o) this.a).Y).v(this);
        bw bwVar = this.x;
        if (bwVar != null) {
            bwVar.f(this);
        }
        bw bwVar2 = this.c;
        if (bwVar2 != null) {
            bwVar2.f(this);
        }
        bw bwVar3 = this.d;
        if (bwVar3 != null) {
            bwVar3.f(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.L == null) {
            return;
        }
        int i = pqb.Ze;
        int i2 = pqb.af;
        int i3 = pqb.ld;
        int i4 = pqb.md;
        RadialProgress2 radialProgress2 = this.e;
        radialProgress2.g(i, i2, i3, i4);
        int i5 = pqb.se;
        wj5 wj5Var = this.a;
        ((o) wj5Var).getClass();
        radialProgress2.d = pqb.u0(i5);
        radialProgress2.draw(canvas);
        canvas.save();
        canvas.translate(this.E, this.F);
        int i6 = pqb.le;
        ((o) wj5Var).getClass();
        int u0 = pqb.u0(i6);
        int i7 = pqb.me;
        ((o) wj5Var).getClass();
        int u02 = pqb.u0(i7);
        int i8 = pqb.oe;
        ((o) wj5Var).getClass();
        int u03 = pqb.u0(i8);
        ((o) wj5Var).getClass();
        int u04 = pqb.u0(i8);
        int i9 = pqb.ne;
        ((o) wj5Var).getClass();
        int u05 = pqb.u0(i9);
        c1a c1aVar = this.f;
        c1aVar.f(u0, u02, u03, u04, u05);
        c1aVar.b(canvas);
        canvas.restore();
        if (this.y != null) {
            canvas.save();
            canvas.translate(gl.M(54.0f) + this.G, gl.M(6.0f) + this.F);
            this.y.draw(canvas);
            canvas.restore();
        }
        int i10 = 0;
        if (this.x != null) {
            canvas.save();
            this.x.s = gl.M(54.0f) + this.G;
            this.x.w = this.F - gl.M(16.0f);
            bw bwVar = this.x;
            canvas.translate(bwVar.s, bwVar.w);
            o.s(wj5Var, canvas, this, 0);
            this.x.d(canvas, this);
            canvas.restore();
            i10 = 1;
        }
        bw bwVar2 = this.c;
        int i11 = this.r;
        if (bwVar2 != null) {
            canvas.save();
            bw bwVar3 = this.c;
            int i12 = this.n;
            bwVar3.s = i12;
            bwVar3.w = i11;
            canvas.translate(i12, i11);
            o.s(wj5Var, canvas, this, i10);
            this.c.d(canvas, this);
            canvas.restore();
            i10++;
        }
        if (this.d != null) {
            canvas.save();
            bw bwVar4 = this.d;
            int i13 = this.n;
            bwVar4.s = i13;
            bwVar4.w = i11 + this.s;
            canvas.translate(i13, i11 + r5);
            o.s(wj5Var, canvas, this, i10);
            this.d.d(canvas, this);
            canvas.restore();
        }
        o.r(canvas, wj5Var, this.L, getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(sc6.M0(2131754869, null));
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
        int M2 = gl.M(54.0f);
        TL_iv.pageBlockAudio pageblockaudio = this.L;
        if (pageblockaudio != null) {
            if (pageblockaudio.level > 0) {
                M = gl.M(18.0f) + gl.M(r0 * 14);
                this.n = M;
            } else {
                M = gl.M(18.0f);
                this.n = M;
            }
            int M3 = (size - M) - gl.M(18.0f);
            int M4 = gl.M(44.0f);
            this.G = gl.M(16.0f);
            int M5 = gl.M(5.0f);
            this.H = M5;
            int i4 = this.G;
            this.e.p(i4, M5, i4 + M4, M5 + M4);
            TL_iv.pageBlockAudio pageblockaudio2 = this.L;
            bw m = o.m(this.a, this, null, pageblockaudio2.caption.text, M3, this.r, pageblockaudio2, this.b);
            this.c = m;
            if (m != null) {
                int height = this.c.d.getHeight() + gl.M(8.0f);
                this.s = height;
                M2 = ck9.w(8.0f, height, M2);
            }
            i3 = M2;
            TL_iv.pageBlockAudio pageblockaudio3 = this.L;
            bw n = o.n(this.a, this, null, pageblockaudio3.caption.credit, M3, this.r + this.s, pageblockaudio3, this.b.H ? c3b.a() : Layout.Alignment.ALIGN_NORMAL, 0, this.b);
            this.d = n;
            if (n != null) {
                i3 += this.d.d.getHeight() + gl.M(4.0f);
            }
            if (!this.h && this.L.level <= 0) {
                i3 += gl.M(8.0f);
            }
            String w1 = this.N.w1(false);
            String y1 = this.N.y1(false);
            int w = ck9.w(50.0f, this.G, M4);
            this.E = w;
            int M6 = (size - w) - gl.M(18.0f);
            if (TextUtils.isEmpty(y1) && TextUtils.isEmpty(w1)) {
                this.x = null;
                this.F = ((M4 - gl.M(30.0f)) / 2) + this.H;
            } else {
                SpannableStringBuilder spannableStringBuilder = (TextUtils.isEmpty(y1) || TextUtils.isEmpty(w1)) ? !TextUtils.isEmpty(y1) ? new SpannableStringBuilder(y1) : new SpannableStringBuilder(w1) : new SpannableStringBuilder(me4.p(w1, " - ", y1));
                if (!TextUtils.isEmpty(w1)) {
                    spannableStringBuilder.setSpan(new qac(gl.o()), 0, w1.length(), 18);
                }
                CharSequence ellipsize = TextUtils.ellipsize(spannableStringBuilder, pqb.O2, M6, TextUtils.TruncateAt.END);
                bw bwVar = new bw(this.a);
                this.x = bwVar;
                bwVar.d = new StaticLayout(ellipsize, o.g1, M6, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.x.n = this.L;
                this.F = gl.M(11.0f) + ((M4 - gl.M(30.0f)) / 2) + this.H;
            }
            this.f.h(M6, gl.M(30.0f));
        } else {
            i3 = 1;
        }
        setMeasuredDimension(size, i3);
        b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0066, code lost:
    
        if (r1 <= (gl.M(48.0f) + r0)) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006c, code lost:
    
        r18.J = true;
        invalidate();
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x006a, code lost:
    
        if (r18.I == 0) goto L23;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (this.f.e(motionEvent.getX() - this.E, motionEvent.getY() - this.F, motionEvent.getAction())) {
            if (motionEvent.getAction() == 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            invalidate();
            return true;
        }
        if (motionEvent.getAction() == 0) {
            if (this.I != -1) {
                if (x >= this.G && x <= gl.M(48.0f) + r2) {
                    if (y >= this.H) {
                    }
                }
            }
        } else if (motionEvent.getAction() == 1) {
            if (this.J) {
                this.J = false;
                playSoundEffect(0);
                int i = ((o) this.a).Y;
                byte b = this.I;
                dx dxVar = this.b;
                RadialProgress2 radialProgress2 = this.e;
                if (b == 0) {
                    if (dxVar != null && MediaController.z().r0(dxVar.w, this.N, 0L, false, null, 0L)) {
                        this.I = (byte) 1;
                        radialProgress2.setIcon(getIconForCurrentState(), false, true);
                        invalidate();
                    }
                } else if (b == 1) {
                    if (MediaController.z().V(this.N, true)) {
                        this.I = (byte) 0;
                        radialProgress2.setIcon(getIconForCurrentState(), false, true);
                        invalidate();
                    }
                } else if (b == 2) {
                    radialProgress2.o(false, 0.0f);
                    tc4.H(i).Y(this.M, dxVar == null ? null : dxVar.F, 1, 1);
                    this.I = (byte) 3;
                    radialProgress2.setIcon(getIconForCurrentState(), true, true);
                    invalidate();
                } else if (b == 3) {
                    tc4.H(i).g(this.M);
                    this.I = (byte) 2;
                    radialProgress2.setIcon(getIconForCurrentState(), false, true);
                    invalidate();
                }
                invalidate();
            }
        } else if (motionEvent.getAction() == 3) {
            this.J = false;
        }
        if (!this.J) {
            if (!o.i(this.a, this.b, motionEvent, this, this.c, this.n, this.r)) {
                if (!o.i(this.a, this.b, motionEvent, this, this.d, this.n, this.r + this.s) && !super.onTouchEvent(motionEvent)) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // tq3
    public final void l(long j, long j2) {
    }
}
