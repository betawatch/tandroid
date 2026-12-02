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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class nu extends View implements ks3, yrb {
    public int E;
    public int F;
    public int G;
    public int H;
    public byte I;
    public boolean J;
    public final int K;
    public TL_iv.pageBlockAudio L;
    public TLRPC.Document M;
    public t87 N;
    public final sm5 a;
    public final px b;
    public nw c;
    public nw d;
    public final RadialProgress2 e;
    public final c4a f;
    public boolean h;
    public int n;
    public final int r;
    public int s;
    public String w;
    public nw x;
    public StaticLayout y;

    public nu(Activity activity, sm5 sm5Var, px pxVar) {
        super(activity);
        this.r = ol.M(58.0f);
        this.a = sm5Var;
        this.b = pxVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(this, null);
        this.e = radialProgress2;
        radialProgress2.setCircleRadius(ol.M(24.0f));
        this.K = ms3.q(((o) sm5Var).Y).k();
        c4a c4aVar = new c4a(this);
        this.f = c4aVar;
        c4aVar.h = new m0(this, (byte) 19);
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

    @Override // ks3
    public final void B(boolean z) {
        a(true);
    }

    @Override // ks3
    public final void O(String str) {
        this.e.o(true, 1.0f);
        a(true);
    }

    public final void a(boolean z) {
        int i = ((o) this.a).Y;
        String s = qe4.s(null, this.M);
        qe4.H(i);
        boolean exists = qe4.L(this.M, null, true, true).exists();
        boolean isEmpty = TextUtils.isEmpty(s);
        RadialProgress2 radialProgress2 = this.e;
        if (isEmpty) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        if (exists) {
            ms3.q(i).v(this);
            boolean G = MediaController.y().G(this.N);
            if (!G || (G && MediaController.y().F())) {
                this.I = (byte) 0;
            } else {
                this.I = (byte) 1;
            }
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            ms3.q(i).a(s, null, this);
            if (qe4.H(i).U(s)) {
                this.I = (byte) 3;
                Float s2 = cr5.z().s(s);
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
        t87 t87Var;
        int i;
        if (this.M == null || (t87Var = this.N) == null) {
            return;
        }
        c4a c4aVar = this.f;
        if (!c4aVar.e) {
            c4aVar.g(t87Var.b0);
        }
        if (!MediaController.y().G(this.N)) {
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
        String h0 = ol.h0(i, false, false);
        String str = this.w;
        if (str == null || !str.equals(h0)) {
            this.w = h0;
            TextPaint textPaint = o.g1;
            textPaint.setTextSize(ol.M(16.0f));
            this.y = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        TextPaint textPaint2 = o.g1;
        ((o) this.a).getClass();
        textPaint2.setColor(xtb.w0(null, xtb.G6, false));
        invalidate();
    }

    public t87 getMessageObject() {
        return this.N;
    }

    @Override // ks3
    public int getObserverTag() {
        return this.K;
    }

    @Override // ks3
    public final void h(long j, long j2) {
        this.e.o(true, Math.min(1.0f, j / j2));
        if (this.I != 3) {
            a(true);
        }
    }

    @Override // yrb
    public final void k(ArrayList arrayList) {
        nw nwVar = this.x;
        if (nwVar != null) {
            arrayList.add(nwVar);
        }
        nw nwVar2 = this.c;
        if (nwVar2 != null) {
            arrayList.add(nwVar2);
        }
        nw nwVar3 = this.d;
        if (nwVar3 != null) {
            arrayList.add(nwVar3);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false);
        nw nwVar = this.x;
        if (nwVar != null) {
            nwVar.k(this);
        }
        nw nwVar2 = this.c;
        if (nwVar2 != null) {
            nwVar2.k(this);
        }
        nw nwVar3 = this.d;
        if (nwVar3 != null) {
            nwVar3.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ms3.q(((o) this.a).Y).v(this);
        nw nwVar = this.x;
        if (nwVar != null) {
            nwVar.h(this);
        }
        nw nwVar2 = this.c;
        if (nwVar2 != null) {
            nwVar2.h(this);
        }
        nw nwVar3 = this.d;
        if (nwVar3 != null) {
            nwVar3.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.L == null) {
            return;
        }
        int i = xtb.Ze;
        int i2 = xtb.af;
        int i3 = xtb.ld;
        int i4 = xtb.md;
        RadialProgress2 radialProgress2 = this.e;
        radialProgress2.g(i, i2, i3, i4);
        int i5 = xtb.se;
        sm5 sm5Var = this.a;
        ((o) sm5Var).getClass();
        radialProgress2.d = xtb.u0(i5);
        radialProgress2.draw(canvas);
        canvas.save();
        canvas.translate(this.E, this.F);
        int i6 = xtb.le;
        ((o) sm5Var).getClass();
        int u0 = xtb.u0(i6);
        int i7 = xtb.me;
        ((o) sm5Var).getClass();
        int u02 = xtb.u0(i7);
        int i8 = xtb.oe;
        ((o) sm5Var).getClass();
        int u03 = xtb.u0(i8);
        ((o) sm5Var).getClass();
        int u04 = xtb.u0(i8);
        int i9 = xtb.ne;
        ((o) sm5Var).getClass();
        int u05 = xtb.u0(i9);
        c4a c4aVar = this.f;
        c4aVar.f(u0, u02, u03, u04, u05);
        c4aVar.b(canvas);
        canvas.restore();
        if (this.y != null) {
            canvas.save();
            canvas.translate(ol.M(54.0f) + this.G, ol.M(6.0f) + this.F);
            this.y.draw(canvas);
            canvas.restore();
        }
        int i10 = 0;
        if (this.x != null) {
            canvas.save();
            this.x.s = ol.M(54.0f) + this.G;
            this.x.w = this.F - ol.M(16.0f);
            nw nwVar = this.x;
            canvas.translate(nwVar.s, nwVar.w);
            o.s(sm5Var, canvas, this, 0);
            this.x.d(canvas, this);
            canvas.restore();
            i10 = 1;
        }
        nw nwVar2 = this.c;
        int i11 = this.r;
        if (nwVar2 != null) {
            canvas.save();
            nw nwVar3 = this.c;
            int i12 = this.n;
            nwVar3.s = i12;
            nwVar3.w = i11;
            canvas.translate(i12, i11);
            o.s(sm5Var, canvas, this, i10);
            this.c.d(canvas, this);
            canvas.restore();
            i10++;
        }
        if (this.d != null) {
            canvas.save();
            nw nwVar4 = this.d;
            int i13 = this.n;
            nwVar4.s = i13;
            nwVar4.w = i11 + this.s;
            canvas.translate(i13, i11 + r5);
            o.s(sm5Var, canvas, this, i10);
            this.d.d(canvas, this);
            canvas.restore();
        }
        o.r(canvas, sm5Var, this.L, getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(pf6.M0(2131754869, null));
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
        int M2 = ol.M(54.0f);
        TL_iv.pageBlockAudio pageblockaudio = this.L;
        if (pageblockaudio != null) {
            if (pageblockaudio.level > 0) {
                M = ol.M(18.0f) + ol.M(r0 * 14);
                this.n = M;
            } else {
                M = ol.M(18.0f);
                this.n = M;
            }
            int M3 = (size - M) - ol.M(18.0f);
            int M4 = ol.M(44.0f);
            this.G = ol.M(16.0f);
            int M5 = ol.M(5.0f);
            this.H = M5;
            int i4 = this.G;
            this.e.p(i4, M5, i4 + M4, M5 + M4);
            TL_iv.pageBlockAudio pageblockaudio2 = this.L;
            nw m = o.m(this.a, this, null, pageblockaudio2.caption.text, M3, this.r, pageblockaudio2, this.b);
            this.c = m;
            if (m != null) {
                int height = this.c.d.getHeight() + ol.M(8.0f);
                this.s = height;
                M2 = dn9.w(8.0f, height, M2);
            }
            i3 = M2;
            TL_iv.pageBlockAudio pageblockaudio3 = this.L;
            nw n = o.n(this.a, this, null, pageblockaudio3.caption.credit, M3, this.r + this.s, pageblockaudio3, this.b.H ? g6b.a() : Layout.Alignment.ALIGN_NORMAL, 0, this.b);
            this.d = n;
            if (n != null) {
                i3 += this.d.d.getHeight() + ol.M(4.0f);
            }
            if (!this.h && this.L.level <= 0) {
                i3 += ol.M(8.0f);
            }
            String w1 = this.N.w1(false);
            String y1 = this.N.y1(false);
            int w = dn9.w(50.0f, this.G, M4);
            this.E = w;
            int M6 = (size - w) - ol.M(18.0f);
            if (TextUtils.isEmpty(y1) && TextUtils.isEmpty(w1)) {
                this.x = null;
                this.F = ((M4 - ol.M(30.0f)) / 2) + this.H;
            } else {
                SpannableStringBuilder spannableStringBuilder = (TextUtils.isEmpty(y1) || TextUtils.isEmpty(w1)) ? !TextUtils.isEmpty(y1) ? new SpannableStringBuilder(y1) : new SpannableStringBuilder(w1) : new SpannableStringBuilder(jg4.p(w1, " - ", y1));
                if (!TextUtils.isEmpty(w1)) {
                    spannableStringBuilder.setSpan(new zdc(ol.o()), 0, w1.length(), 18);
                }
                CharSequence ellipsize = TextUtils.ellipsize(spannableStringBuilder, xtb.O2, M6, TextUtils.TruncateAt.END);
                nw nwVar = new nw(this.a);
                this.x = nwVar;
                nwVar.d = new StaticLayout(ellipsize, o.g1, M6, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.x.n = this.L;
                this.F = ol.M(11.0f) + ((M4 - ol.M(30.0f)) / 2) + this.H;
            }
            this.f.h(M6, ol.M(30.0f));
        } else {
            i3 = 1;
        }
        setMeasuredDimension(size, i3);
        b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0066, code lost:
    
        if (r1 <= (ol.M(48.0f) + r0)) goto L23;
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
                if (x >= this.G && x <= ol.M(48.0f) + r2) {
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
                px pxVar = this.b;
                RadialProgress2 radialProgress2 = this.e;
                if (b == 0) {
                    if (pxVar != null && MediaController.y().p0(pxVar.w, this.N, 0L, false, null, 0L)) {
                        this.I = (byte) 1;
                        radialProgress2.setIcon(getIconForCurrentState(), false, true);
                        invalidate();
                    }
                } else if (b == 1) {
                    if (MediaController.y().T(this.N, true)) {
                        this.I = (byte) 0;
                        radialProgress2.setIcon(getIconForCurrentState(), false, true);
                        invalidate();
                    }
                } else if (b == 2) {
                    radialProgress2.o(false, 0.0f);
                    qe4.H(i).Z(this.M, pxVar == null ? null : pxVar.F, 1, 1);
                    this.I = (byte) 3;
                    radialProgress2.setIcon(getIconForCurrentState(), true, true);
                    invalidate();
                } else if (b == 3) {
                    qe4.H(i).g(this.M);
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

    @Override // ks3
    public final void m(long j, long j2) {
    }
}
