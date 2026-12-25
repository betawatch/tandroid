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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class aw extends View implements ex3, e5c {
    public int H;
    public int I;
    public int J;
    public int K;
    public byte L;
    public boolean M;
    public final int N;
    public TL_iv.pageBlockAudio O;
    public TLRPC.Document P;
    public qh7 Q;
    public final ev5 a;
    public final dz b;
    public ay c;
    public ay d;
    public final RadialProgress2 e;
    public final aga f;
    public boolean h;
    public int n;
    public final int r;
    public int s;
    public String w;
    public ay x;
    public StaticLayout y;

    public aw(Activity activity, ev5 ev5Var, dz dzVar) {
        super(activity);
        this.r = cn.M(58.0f);
        this.a = ev5Var;
        this.b = dzVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(this, null);
        this.e = radialProgress2;
        radialProgress2.setCircleRadius(cn.M(24.0f));
        this.N = gx3.q(((o) ev5Var).b0).k();
        aga agaVar = new aga(this);
        this.f = agaVar;
        agaVar.h = new l0(this, (byte) 21);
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

    @Override // ex3
    public final void G(boolean z) {
        a(true);
    }

    @Override // ex3
    public final void S(String str) {
        this.e.n(true, 1.0f);
        a(true);
    }

    public final void a(boolean z) {
        int i = ((o) this.a).b0;
        String t = mk4.t(null, this.P);
        mk4.I(i);
        boolean exists = mk4.M(this.P, null, true, true).exists();
        boolean isEmpty = TextUtils.isEmpty(t);
        RadialProgress2 radialProgress2 = this.e;
        if (isEmpty) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        if (exists) {
            gx3.q(i).v(this);
            boolean H = MediaController.x().H(this.Q);
            if (!H || (H && MediaController.x().G())) {
                this.L = (byte) 0;
            } else {
                this.L = (byte) 1;
            }
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            gx3.q(i).a(t, null, this);
            if (mk4.I(i).V(t)) {
                this.L = (byte) 3;
                Float s = sz5.z().s(t);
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
        qh7 qh7Var;
        int i;
        if (this.P == null || (qh7Var = this.Q) == null) {
            return;
        }
        aga agaVar = this.f;
        if (!agaVar.e) {
            agaVar.g(qh7Var.b0);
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
        String h0 = cn.h0(i, false, false);
        String str = this.w;
        if (str == null || !str.equals(h0)) {
            this.w = h0;
            TextPaint textPaint = o.j1;
            textPaint.setTextSize(cn.M(16.0f));
            this.y = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        TextPaint textPaint2 = o.j1;
        ((o) this.a).getClass();
        textPaint2.setColor(d7c.v0(null, d7c.A6, false));
        invalidate();
    }

    @Override // e5c
    public final void g(ArrayList arrayList) {
        ay ayVar = this.x;
        if (ayVar != null) {
            arrayList.add(ayVar);
        }
        ay ayVar2 = this.c;
        if (ayVar2 != null) {
            arrayList.add(ayVar2);
        }
        ay ayVar3 = this.d;
        if (ayVar3 != null) {
            arrayList.add(ayVar3);
        }
    }

    public qh7 getMessageObject() {
        return this.Q;
    }

    @Override // ex3
    public int getObserverTag() {
        return this.N;
    }

    @Override // ex3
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
        ay ayVar = this.x;
        if (ayVar != null) {
            ayVar.k(this);
        }
        ay ayVar2 = this.c;
        if (ayVar2 != null) {
            ayVar2.k(this);
        }
        ay ayVar3 = this.d;
        if (ayVar3 != null) {
            ayVar3.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gx3.q(((o) this.a).b0).v(this);
        ay ayVar = this.x;
        if (ayVar != null) {
            ayVar.h(this);
        }
        ay ayVar2 = this.c;
        if (ayVar2 != null) {
            ayVar2.h(this);
        }
        ay ayVar3 = this.d;
        if (ayVar3 != null) {
            ayVar3.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.O == null) {
            return;
        }
        int i = d7c.Te;
        int i2 = d7c.Ue;
        int i3 = d7c.fd;
        int i4 = d7c.gd;
        RadialProgress2 radialProgress2 = this.e;
        radialProgress2.f(i, i2, i3, i4);
        int i5 = d7c.me;
        ev5 ev5Var = this.a;
        ((o) ev5Var).getClass();
        radialProgress2.d = d7c.t0(i5);
        radialProgress2.draw(canvas);
        canvas.save();
        canvas.translate(this.H, this.I);
        int i6 = d7c.fe;
        ((o) ev5Var).getClass();
        int t0 = d7c.t0(i6);
        int i7 = d7c.ge;
        ((o) ev5Var).getClass();
        int t02 = d7c.t0(i7);
        int i8 = d7c.ie;
        ((o) ev5Var).getClass();
        int t03 = d7c.t0(i8);
        ((o) ev5Var).getClass();
        int t04 = d7c.t0(i8);
        int i9 = d7c.he;
        ((o) ev5Var).getClass();
        int t05 = d7c.t0(i9);
        aga agaVar = this.f;
        agaVar.f(t0, t02, t03, t04, t05);
        agaVar.b(canvas);
        canvas.restore();
        if (this.y != null) {
            canvas.save();
            canvas.translate(cn.M(54.0f) + this.J, cn.M(6.0f) + this.I);
            this.y.draw(canvas);
            canvas.restore();
        }
        int i10 = 0;
        if (this.x != null) {
            canvas.save();
            this.x.s = cn.M(54.0f) + this.J;
            this.x.w = this.I - cn.M(16.0f);
            ay ayVar = this.x;
            canvas.translate(ayVar.s, ayVar.w);
            o.s(ev5Var, canvas, this, 0);
            this.x.d(canvas, this);
            canvas.restore();
            i10 = 1;
        }
        ay ayVar2 = this.c;
        int i11 = this.r;
        if (ayVar2 != null) {
            canvas.save();
            ay ayVar3 = this.c;
            int i12 = this.n;
            ayVar3.s = i12;
            ayVar3.w = i11;
            canvas.translate(i12, i11);
            o.s(ev5Var, canvas, this, i10);
            this.c.d(canvas, this);
            canvas.restore();
            i10++;
        }
        if (this.d != null) {
            canvas.save();
            ay ayVar4 = this.d;
            int i13 = this.n;
            ayVar4.s = i13;
            ayVar4.w = i11 + this.s;
            canvas.translate(i13, i11 + r5);
            o.s(ev5Var, canvas, this, i10);
            this.d.d(canvas, this);
            canvas.restore();
        }
        o.r(canvas, ev5Var, this.O, getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(uo6.M0(2131754869, null));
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
        int M2 = cn.M(54.0f);
        TL_iv.pageBlockAudio pageblockaudio = this.O;
        if (pageblockaudio != null) {
            if (pageblockaudio.level > 0) {
                M = cn.M(18.0f) + cn.M(r0 * 14);
                this.n = M;
            } else {
                M = cn.M(18.0f);
                this.n = M;
            }
            int M3 = (size - M) - cn.M(18.0f);
            int M4 = cn.M(44.0f);
            this.J = cn.M(16.0f);
            int M5 = cn.M(5.0f);
            this.K = M5;
            int i4 = this.J;
            this.e.o(i4, M5, i4 + M4, M5 + M4);
            TL_iv.pageBlockAudio pageblockaudio2 = this.O;
            ay m = o.m(this.a, this, null, pageblockaudio2.caption.text, M3, this.r, pageblockaudio2, this.b);
            this.c = m;
            if (m != null) {
                int height = this.c.d.getHeight() + cn.M(8.0f);
                this.s = height;
                M2 = hd9.v(8.0f, height, M2);
            }
            i3 = M2;
            TL_iv.pageBlockAudio pageblockaudio3 = this.O;
            ay n = o.n(this.a, this, null, pageblockaudio3.caption.credit, M3, this.r + this.s, pageblockaudio3, this.b.K ? fjb.a() : Layout.Alignment.ALIGN_NORMAL, 0, this.b);
            this.d = n;
            if (n != null) {
                i3 += this.d.d.getHeight() + cn.M(4.0f);
            }
            if (!this.h && this.O.level <= 0) {
                i3 += cn.M(8.0f);
            }
            String A1 = this.Q.A1(false);
            String C1 = this.Q.C1(false);
            int v = hd9.v(50.0f, this.J, M4);
            this.H = v;
            int M6 = (size - v) - cn.M(18.0f);
            if (TextUtils.isEmpty(C1) && TextUtils.isEmpty(A1)) {
                this.x = null;
                this.I = ((M4 - cn.M(30.0f)) / 2) + this.K;
            } else {
                SpannableStringBuilder spannableStringBuilder = (TextUtils.isEmpty(C1) || TextUtils.isEmpty(A1)) ? !TextUtils.isEmpty(C1) ? new SpannableStringBuilder(C1) : new SpannableStringBuilder(A1) : new SpannableStringBuilder(pl4.r(A1, " - ", C1));
                if (!TextUtils.isEmpty(A1)) {
                    spannableStringBuilder.setSpan(new vrc(cn.o()), 0, A1.length(), 18);
                }
                CharSequence ellipsize = TextUtils.ellipsize(spannableStringBuilder, d7c.I2, M6, TextUtils.TruncateAt.END);
                ay ayVar = new ay(this.a);
                this.x = ayVar;
                ayVar.d = new StaticLayout(ellipsize, o.j1, M6, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.x.n = this.O;
                this.I = cn.M(11.0f) + ((M4 - cn.M(30.0f)) / 2) + this.K;
            }
            this.f.h(M6, cn.M(30.0f));
        } else {
            i3 = 1;
        }
        setMeasuredDimension(size, i3);
        b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0066, code lost:
    
        if (r1 <= (cn.M(48.0f) + r0)) goto L23;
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
                if (x >= this.J && x <= cn.M(48.0f) + r2) {
                    if (y >= this.K) {
                    }
                }
            }
        } else if (motionEvent.getAction() == 1) {
            if (this.M) {
                this.M = false;
                playSoundEffect(0);
                int i = ((o) this.a).b0;
                byte b = this.L;
                dz dzVar = this.b;
                RadialProgress2 radialProgress2 = this.e;
                if (b == 0) {
                    if (dzVar != null && MediaController.x().m0(dzVar.w, this.Q, 0L, false, null, 0L)) {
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
                    mk4.I(i).a0(this.P, dzVar == null ? null : dzVar.I, 1, 1);
                    this.L = (byte) 3;
                    radialProgress2.setIcon(getIconForCurrentState(), true, true);
                    invalidate();
                } else if (b == 3) {
                    mk4.I(i).g(this.P);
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
            if (!o.i(this.a, this.b, motionEvent, this, this.c, this.n, this.r)) {
                if (!o.i(this.a, this.b, motionEvent, this, this.d, this.n, this.r + this.s) && !super.onTouchEvent(motionEvent)) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // ex3
    public final void n(long j, long j2) {
    }
}
