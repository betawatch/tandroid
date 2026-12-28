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
import org.telegram.ui.l;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class kv extends View implements yt3, bhe {
    public int H;
    public int I;
    public int J;
    public int K;
    public byte L;
    public boolean M;
    public final int N;
    public TL_iv.pageBlockAudio O;
    public TLRPC.Document P;
    public xa7 Q;
    public final kp5 a;
    public final my b;
    public kx c;
    public kx d;
    public final RadialProgress2 e;
    public final x6a f;
    public boolean h;
    public int n;
    public final int r;
    public int s;
    public String w;
    public kx x;
    public StaticLayout y;

    public kv(Activity activity, kp5 kp5Var, my myVar) {
        super(activity);
        this.r = nm.M(58.0f);
        this.a = kp5Var;
        this.b = myVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(this, null);
        this.e = radialProgress2;
        radialProgress2.setCircleRadius(nm.M(24.0f));
        this.N = au3.q(((l) kp5Var).b0).k();
        x6a x6aVar = new x6a(this);
        this.f = x6aVar;
        x6aVar.h = new l0(this, (byte) 21);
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

    @Override // yt3
    public final void H(boolean z) {
        a(true);
    }

    @Override // yt3
    public final void T(String str) {
        this.e.n(true, 1.0f);
        a(true);
    }

    public final void a(boolean z) {
        int i = ((l) this.a).b0;
        String t = og4.t(null, this.P);
        og4.I(i);
        boolean exists = og4.M(this.P, null, true, true).exists();
        boolean isEmpty = TextUtils.isEmpty(t);
        RadialProgress2 radialProgress2 = this.e;
        if (isEmpty) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        if (exists) {
            au3.q(i).v(this);
            boolean H = MediaController.x().H(this.Q);
            if (!H || (H && MediaController.x().G())) {
                this.L = (byte) 0;
            } else {
                this.L = (byte) 1;
            }
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            au3.q(i).a(t, null, this);
            if (og4.I(i).V(t)) {
                this.L = (byte) 3;
                Float s = xt5.z().s(t);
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
        xa7 xa7Var;
        int i;
        if (this.P == null || (xa7Var = this.Q) == null) {
            return;
        }
        x6a x6aVar = this.f;
        if (!x6aVar.e) {
            x6aVar.g(xa7Var.b0);
        }
        if (!MediaController.x().H(this.Q)) {
            int i2 = 0;
            while (true) {
                if (i2 >= this.P.attributes.size()) {
                    i = 0;
                    break;
                }
                TLRPC.DocumentAttribute documentAttribute = this.P.attributes.get(i2);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                    i = (int) documentAttribute.duration;
                    break;
                }
                i2++;
            }
        } else {
            i = this.Q.i0;
        }
        String h0 = nm.h0(i, false, false);
        String str = this.w;
        if (str == null || !str.equals(h0)) {
            this.w = h0;
            TextPaint textPaint = l.j1;
            textPaint.setTextSize(nm.M(16.0f));
            this.y = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        TextPaint textPaint2 = l.j1;
        ((l) this.a).getClass();
        textPaint2.setColor(aje.v0(null, aje.A6, false));
        invalidate();
    }

    public xa7 getMessageObject() {
        return this.Q;
    }

    @Override // yt3
    public int getObserverTag() {
        return this.N;
    }

    @Override // bhe
    public final void h(ArrayList arrayList) {
        kx kxVar = this.x;
        if (kxVar != null) {
            arrayList.add(kxVar);
        }
        kx kxVar2 = this.c;
        if (kxVar2 != null) {
            arrayList.add(kxVar2);
        }
        kx kxVar3 = this.d;
        if (kxVar3 != null) {
            arrayList.add(kxVar3);
        }
    }

    @Override // yt3
    public final void j(long j, long j2) {
        this.e.n(true, Math.min(1.0f, j / j2));
        if (this.L != 3) {
            a(true);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false);
        kx kxVar = this.x;
        if (kxVar != null) {
            kxVar.k(this);
        }
        kx kxVar2 = this.c;
        if (kxVar2 != null) {
            kxVar2.k(this);
        }
        kx kxVar3 = this.d;
        if (kxVar3 != null) {
            kxVar3.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        au3.q(((l) this.a).b0).v(this);
        kx kxVar = this.x;
        if (kxVar != null) {
            kxVar.h(this);
        }
        kx kxVar2 = this.c;
        if (kxVar2 != null) {
            kxVar2.h(this);
        }
        kx kxVar3 = this.d;
        if (kxVar3 != null) {
            kxVar3.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.O == null) {
            return;
        }
        int i = aje.Te;
        int i2 = aje.Ue;
        int i3 = aje.fd;
        int i4 = aje.gd;
        RadialProgress2 radialProgress2 = this.e;
        radialProgress2.f(i, i2, i3, i4);
        int i5 = aje.me;
        kp5 kp5Var = this.a;
        ((l) kp5Var).getClass();
        radialProgress2.d = aje.t0(i5);
        radialProgress2.draw(canvas);
        canvas.save();
        canvas.translate(this.H, this.I);
        int i6 = aje.fe;
        ((l) kp5Var).getClass();
        int t0 = aje.t0(i6);
        int i7 = aje.ge;
        ((l) kp5Var).getClass();
        int t02 = aje.t0(i7);
        int i8 = aje.ie;
        ((l) kp5Var).getClass();
        int t03 = aje.t0(i8);
        ((l) kp5Var).getClass();
        int t04 = aje.t0(i8);
        int i9 = aje.he;
        ((l) kp5Var).getClass();
        int t05 = aje.t0(i9);
        x6a x6aVar = this.f;
        x6aVar.f(t0, t02, t03, t04, t05);
        x6aVar.b(canvas);
        canvas.restore();
        if (this.y != null) {
            canvas.save();
            canvas.translate(nm.M(54.0f) + this.J, nm.M(6.0f) + this.I);
            this.y.draw(canvas);
            canvas.restore();
        }
        int i10 = 0;
        if (this.x != null) {
            canvas.save();
            this.x.s = nm.M(54.0f) + this.J;
            this.x.w = this.I - nm.M(16.0f);
            kx kxVar = this.x;
            canvas.translate(kxVar.s, kxVar.w);
            l.s(kp5Var, canvas, this, 0);
            this.x.d(canvas, this);
            canvas.restore();
            i10 = 1;
        }
        kx kxVar2 = this.c;
        int i11 = this.r;
        if (kxVar2 != null) {
            canvas.save();
            kx kxVar3 = this.c;
            int i12 = this.n;
            kxVar3.s = i12;
            kxVar3.w = i11;
            canvas.translate(i12, i11);
            l.s(kp5Var, canvas, this, i10);
            this.c.d(canvas, this);
            canvas.restore();
            i10++;
        }
        if (this.d != null) {
            canvas.save();
            kx kxVar4 = this.d;
            int i13 = this.n;
            kxVar4.s = i13;
            kxVar4.w = i11 + this.s;
            canvas.translate(i13, i11 + r5);
            l.s(kp5Var, canvas, this, i10);
            this.d.d(canvas, this);
            canvas.restore();
        }
        l.r(canvas, kp5Var, this.O, getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(ki6.M0(2131754869, null));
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
        int M2 = nm.M(54.0f);
        TL_iv.pageBlockAudio pageblockaudio = this.O;
        if (pageblockaudio != null) {
            if (pageblockaudio.level > 0) {
                M = nm.M(18.0f) + nm.M(r0 * 14);
                this.n = M;
            } else {
                M = nm.M(18.0f);
                this.n = M;
            }
            int M3 = (size - M) - nm.M(18.0f);
            int M4 = nm.M(44.0f);
            this.J = nm.M(16.0f);
            int M5 = nm.M(5.0f);
            this.K = M5;
            int i4 = this.J;
            this.e.o(i4, M5, i4 + M4, M5 + M4);
            TL_iv.pageBlockAudio pageblockaudio2 = this.O;
            kx m = l.m(this.a, this, null, pageblockaudio2.caption.text, M3, this.r, pageblockaudio2, this.b);
            this.c = m;
            if (m != null) {
                int height = this.c.d.getHeight() + nm.M(8.0f);
                this.s = height;
                M2 = g59.v(8.0f, height, M2);
            }
            i3 = M2;
            TL_iv.pageBlockAudio pageblockaudio3 = this.O;
            kx n = l.n(this.a, this, null, pageblockaudio3.caption.credit, M3, this.r + this.s, pageblockaudio3, this.b.K ? t8b.a() : Layout.Alignment.ALIGN_NORMAL, 0, this.b);
            this.d = n;
            if (n != null) {
                i3 += this.d.d.getHeight() + nm.M(4.0f);
            }
            if (!this.h && this.O.level <= 0) {
                i3 += nm.M(8.0f);
            }
            String B1 = this.Q.B1(false);
            String D1 = this.Q.D1(false);
            int v = g59.v(50.0f, this.J, M4);
            this.H = v;
            int M6 = (size - v) - nm.M(18.0f);
            if (TextUtils.isEmpty(D1) && TextUtils.isEmpty(B1)) {
                this.x = null;
                this.I = ((M4 - nm.M(30.0f)) / 2) + this.K;
            } else {
                SpannableStringBuilder spannableStringBuilder = (TextUtils.isEmpty(D1) || TextUtils.isEmpty(B1)) ? !TextUtils.isEmpty(D1) ? new SpannableStringBuilder(D1) : new SpannableStringBuilder(B1) : new SpannableStringBuilder(rh4.r(B1, " - ", D1));
                if (!TextUtils.isEmpty(B1)) {
                    spannableStringBuilder.setSpan(new a3f(nm.o()), 0, B1.length(), 18);
                }
                CharSequence ellipsize = TextUtils.ellipsize(spannableStringBuilder, aje.I2, M6, TextUtils.TruncateAt.END);
                kx kxVar = new kx(this.a);
                this.x = kxVar;
                kxVar.d = new StaticLayout(ellipsize, l.j1, M6, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.x.n = this.O;
                this.I = nm.M(11.0f) + ((M4 - nm.M(30.0f)) / 2) + this.K;
            }
            this.f.h(M6, nm.M(30.0f));
        } else {
            i3 = 1;
        }
        setMeasuredDimension(size, i3);
        b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0066, code lost:
    
        if (r1 <= (nm.M(48.0f) + r0)) goto L23;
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
                if (x >= this.J && x <= nm.M(48.0f) + r2) {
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
                my myVar = this.b;
                RadialProgress2 radialProgress2 = this.e;
                if (b == 0) {
                    if (myVar != null && MediaController.x().m0(myVar.w, this.Q, 0L, false, null, 0L)) {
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
                    og4.I(i).a0(this.P, myVar == null ? null : myVar.I, 1, 1);
                    this.L = (byte) 3;
                    radialProgress2.setIcon(getIconForCurrentState(), true, true);
                    invalidate();
                } else if (b == 3) {
                    og4.I(i).g(this.P);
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

    @Override // yt3
    public final void n(long j, long j2) {
    }
}
