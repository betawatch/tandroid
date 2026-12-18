// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.io.File;
import java.util.HashSet;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class a40 extends FrameLayout implements zv3, c6c {
    public final int H;
    public final int I;
    public byte J;
    public int K;
    public final RadialProgress2 L;
    public final int M;
    public final SpannableStringBuilder N;
    public final f6c O;
    public boolean a;
    public byte b;
    public int c;
    public int d;
    public final int e;
    public ym f;
    public StaticLayout h;
    public final int n;
    public ym r;
    public StaticLayout s;
    public final ImageView w;
    public ug7 x;
    public boolean y;

    public a40(int i, f6c f6cVar, Activity activity) {
        super(activity);
        this.e = cm.M(9.0f);
        this.n = cm.M(29.0f);
        int i2 = ztc.w0;
        this.H = i2;
        setWillNotDraw(false);
        this.O = f6cVar;
        this.M = i;
        ImageView imageView = new ImageView(activity);
        this.w = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_ab_other);
        m7c.s(imageView, j6c.g6, f6cVar, PorterDuff.Mode.SRC_IN);
        int i3 = j6c.c6;
        byte b = 1;
        w2a c0 = j6c.c0(j6c.u0(i3, f6cVar), 1, -1);
        i7c M = m7c.M(i3);
        imageView.setBackground(c0);
        m7c.j(imageView, c0, null, M, f6cVar);
        addView(imageView, zdf.d(42, 42.0f, (on6.a0 ? 3 : 5) | 16, 5.0f, 0.0f, 5.0f, 0.0f));
        imageView.setOnClickListener(new p20(b));
        RadialProgress2 radialProgress2 = new RadialProgress2(this, f6cVar);
        this.L = radialProgress2;
        radialProgress2.f(j6c.Te, j6c.Ue, j6c.fd, j6c.gd);
        this.I = bw3.q(i2).k();
        setFocusable(true);
        if (i == 1) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.N = spannableStringBuilder;
            spannableStringBuilder.setSpan(new dv3(), 0, 1, 0);
        }
    }

    private int getIconForCurrentState() {
        byte b = this.J;
        if (b == 1) {
            return 1;
        }
        if (b == 2) {
            return 2;
        }
        return b == 4 ? 3 : 0;
    }

    private int getMiniIconForCurrentState() {
        int i = this.K;
        if (i < 0) {
            return 4;
        }
        return i == 0 ? 2 : 3;
    }

    @Override // zv3
    public final void F(boolean z) {
        b(true, z);
    }

    @Override // zv3
    public final void S(String str) {
        this.L.n(true, 1.0f);
        b(false, true);
    }

    public final void a() {
        boolean z;
        byte b = this.J;
        int i = this.H;
        RadialProgress2 radialProgress2 = this.L;
        if (b == 0) {
            if (this.K == 0) {
                kj4.H(i).Z(this.x.F0(), this.x, 1, 0);
            }
            MediaController x = MediaController.x();
            ug7 ug7Var = this.x;
            int indexOf = x.V0.indexOf(ug7Var);
            if (indexOf == -1) {
                z = x.Q(ug7Var);
            } else {
                x.R(indexOf);
                z = true;
            }
            if (z) {
                if (this.b == 2 && this.K != 1) {
                    this.K = 1;
                    radialProgress2.n(false, 0.0f);
                    radialProgress2.j(getMiniIconForCurrentState(), false, true);
                }
                this.J = (byte) 1;
                radialProgress2.setIcon(getIconForCurrentState(), false, true);
                invalidate();
                return;
            }
            return;
        }
        if (b == 1) {
            if (MediaController.x().P(this.x, true)) {
                this.J = (byte) 0;
                radialProgress2.setIcon(getIconForCurrentState(), false, true);
                invalidate();
                return;
            }
            return;
        }
        if (b == 2) {
            radialProgress2.n(false, 0.0f);
            kj4.H(i).Z(this.x.F0(), this.x, 1, 0);
            this.J = (byte) 4;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
            return;
        }
        if (b == 4) {
            kj4.H(i).g(this.x.F0());
            this.J = (byte) 2;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0022, code lost:
    
        if (r1.exists() == false) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(boolean z, boolean z2) {
        File file;
        String T0 = this.x.T0();
        if (!TextUtils.isEmpty(this.x.k.attachPath)) {
            file = new File(this.x.k.attachPath);
        }
        file = null;
        int i = this.H;
        if (file == null) {
            kj4.H(i);
            file = kj4.K(this.x.F0());
        }
        if (TextUtils.isEmpty(T0)) {
            return;
        }
        if (file.exists() && file.length() == 0) {
            file.delete();
        }
        boolean exists = file.exists();
        if (!hwa.w0 || ((int) ug7.B0(this.x.k)) == 0) {
            this.K = -1;
        } else {
            this.b = exists ? (byte) 1 : (byte) 2;
            exists = true;
        }
        byte b = this.b;
        RadialProgress2 radialProgress2 = this.L;
        if (b == 0) {
            if (exists) {
                bw3.q(i).v(this);
                boolean H = MediaController.x().H(this.x);
                if (!H || (H && MediaController.x().G())) {
                    this.J = (byte) 0;
                } else {
                    this.J = (byte) 1;
                }
                radialProgress2.n(z2, 1.0f);
                radialProgress2.setIcon(getIconForCurrentState(), z, z2);
                invalidate();
                return;
            }
            bw3.q(i).a(T0, null, this);
            if (kj4.H(i).U(T0)) {
                this.J = (byte) 4;
                Float s = py5.z().s(T0);
                if (s != null) {
                    radialProgress2.n(z2, s.floatValue());
                } else {
                    radialProgress2.n(z2, 0.0f);
                }
                radialProgress2.setIcon(getIconForCurrentState(), z, z2);
            } else {
                this.J = (byte) 2;
                radialProgress2.setIcon(getIconForCurrentState(), z, z2);
            }
            invalidate();
            return;
        }
        radialProgress2.k(j6c.u0(this.x.T3() ? j6c.yc : j6c.Te, this.O));
        boolean H2 = MediaController.x().H(this.x);
        if (!H2 || (H2 && MediaController.x().G())) {
            this.J = (byte) 0;
        } else {
            this.J = (byte) 1;
        }
        radialProgress2.setIcon(getIconForCurrentState(), z, z2);
        if (this.b == 1) {
            bw3.q(i).v(this);
            this.K = -1;
            radialProgress2.j(getMiniIconForCurrentState(), z, z2);
            return;
        }
        bw3.q(i).a(T0, this.x, this);
        if (!kj4.H(i).U(T0)) {
            this.K = 0;
            radialProgress2.j(getMiniIconForCurrentState(), z, z2);
            return;
        }
        this.K = 1;
        radialProgress2.j(getMiniIconForCurrentState(), z, z2);
        Float s2 = py5.z().s(T0);
        if (s2 != null) {
            radialProgress2.n(z2, s2.floatValue());
        } else {
            radialProgress2.n(z2, 0.0f);
        }
    }

    public ug7 getMessageObject() {
        return this.x;
    }

    @Override // zv3
    public int getObserverTag() {
        return this.I;
    }

    @Override // zv3
    public final void i(long j, long j2) {
        this.L.n(true, Math.min(1.0f, j / j2));
        if (this.b != 0) {
            if (this.K != 1) {
                b(false, true);
            }
        } else if (this.J != 4) {
            b(false, true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.L.d();
        this.f = cn.update(0, this, this.f, this.h);
        this.r = cn.update(0, this, this.r, this.s);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.L.e();
        bw3.q(this.H).v(this);
        cn.release(this, this.f);
        cn.release(this, this.r);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint T0;
        StaticLayout staticLayout = this.h;
        int i = 0;
        ImageView imageView = this.w;
        if (staticLayout != null) {
            canvas.save();
            canvas.translate(cm.M(on6.a0 ? 16.0f : cm.C) + ((on6.a0 && imageView.getVisibility() == 0) ? cm.M(32.0f) : 0), this.e);
            this.h.draw(canvas);
            cn.drawAnimatedEmojis(canvas, this.h, this.f, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
        }
        StaticLayout staticLayout2 = this.s;
        f6c f6cVar = this.O;
        if (staticLayout2 != null) {
            j6c.a3.setColor(j6c.u0(j6c.t6, f6cVar));
            canvas.save();
            int M = cm.M(on6.a0 ? 16.0f : cm.C);
            if (on6.a0 && imageView.getVisibility() == 0) {
                i = cm.M(32.0f);
            }
            canvas.translate(M + i, this.n);
            this.s.draw(canvas);
            cn.drawAnimatedEmojis(canvas, this.s, this.r, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
        }
        int u0 = j6c.u0(j6c.Td, f6cVar);
        RadialProgress2 radialProgress2 = this.L;
        radialProgress2.d = u0;
        radialProgress2.draw(canvas);
        super.onDraw(canvas);
        if (!this.y || (T0 = j6c.T0(f6cVar)) == null) {
            return;
        }
        if (on6.a0) {
            canvas.drawRect(0.0f, getHeight() - 1, getWidth() - cm.M(cm.C), getHeight(), T0);
        } else {
            canvas.drawRect(cm.M(cm.C), getHeight() - 1, getWidth(), getHeight(), T0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.x.N3()) {
            accessibilityNodeInfo.setText(on6.a0("AccDescrMusicInfo", null, 2131754827, this.x.x1(true), this.x.z1(true)));
            return;
        }
        accessibilityNodeInfo.setText(((Object) this.h.getText()) + ", " + ((Object) this.s.getText()));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        f6c f6cVar = this.O;
        this.s = null;
        this.h = null;
        int size = (View.MeasureSpec.getSize(i) - cm.M(cm.C)) - cm.M(48.0f);
        try {
            CharSequence ellipsize = TextUtils.ellipsize(this.x.z1(true).replace('\n', ' '), j6c.Z2, Math.min((int) Math.ceil(j6c.Z2.measureText(r0)), size), TextUtils.TruncateAt.END);
            CharSequence y1 = cm.y1(ellipsize, this.x.a2, f6cVar);
            StaticLayout staticLayout = new StaticLayout(y1 == null ? ellipsize : y1, j6c.Z2, size + cm.M(4.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.h = staticLayout;
            this.f = cn.update(0, this, this.f, staticLayout);
        } catch (Exception e) {
            pj4.g(e, true);
        }
        try {
            CharSequence replace = this.x.x1(true).replace('\n', ' ');
            if (this.M == 1) {
                replace = new SpannableStringBuilder(replace).append(' ').append((CharSequence) this.N).append(' ').append(po4.c(this.x, true, 2, null));
            }
            CharSequence ellipsize2 = TextUtils.ellipsize(replace, j6c.a3, size, TextUtils.TruncateAt.END);
            CharSequence y12 = cm.y1(ellipsize2, this.x.a2, f6cVar);
            StaticLayout staticLayout2 = new StaticLayout(y12 == null ? ellipsize2 : y12, j6c.a3, size + cm.M(4.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.s = staticLayout2;
            this.r = cn.update(0, this, this.r, staticLayout2);
        } catch (Exception e2) {
            pj4.g(e2, true);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(56.0f), TLObject.FLAG_30));
        int y = on6.a0 ? ny6.y(8.0f, View.MeasureSpec.getSize(i), cm.M(52.0f)) : cm.M(8.0f);
        int M = cm.M(4.0f) + y;
        this.c = M;
        int M2 = cm.M(6.0f);
        this.d = M2;
        this.L.o(M, M2, cm.M(48.0f) + y, cm.M(50.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00dd A[RETURN] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int M;
        int M2;
        int i;
        if (this.x == null) {
            return super.onTouchEvent(motionEvent);
        }
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int M3 = cm.M(36.0f);
        boolean z = true;
        boolean z2 = this.K >= 0 && x >= (M2 = this.c + (M = cm.M(27.0f))) && x <= M2 + M3 && y >= (i = this.d + M) && y <= i + M3;
        int action = motionEvent.getAction();
        RadialProgress2 radialProgress2 = this.L;
        if (action == 0) {
            if (z2) {
                this.a = true;
                radialProgress2.m(true, true);
                invalidate();
                if (motionEvent.getAction() == 3) {
                    return z;
                }
                this.a = false;
                return false;
            }
        } else if (this.a) {
            if (motionEvent.getAction() == 1) {
                this.a = false;
                playSoundEffect(0);
                int i2 = this.K;
                int i3 = this.H;
                if (i2 == 0) {
                    this.K = 1;
                    radialProgress2.n(false, 0.0f);
                    kj4.H(i3).Z(this.x.F0(), this.x, 3, 0);
                    radialProgress2.j(getMiniIconForCurrentState(), false, true);
                    invalidate();
                } else if (i2 == 1) {
                    if (MediaController.x().H(this.x)) {
                        MediaController.x().l(true, true, false, false);
                    }
                    this.K = 0;
                    kj4.H(i3).g(this.x.F0());
                    radialProgress2.j(getMiniIconForCurrentState(), false, true);
                    invalidate();
                }
                invalidate();
            } else if (motionEvent.getAction() == 3) {
                this.a = false;
                invalidate();
            } else if (motionEvent.getAction() == 2 && !z2) {
                this.a = false;
                invalidate();
            }
            radialProgress2.m(this.a, true);
        }
        z = false;
        if (motionEvent.getAction() == 3) {
        }
    }

    @Override // c6c
    public final void updateColors() {
        ug7 ug7Var;
        try {
            RadialProgress2 radialProgress2 = this.L;
            if (radialProgress2 == null || (ug7Var = this.x) == null || this.b == 0) {
                return;
            }
            radialProgress2.k(j6c.u0(ug7Var.T3() ? j6c.yc : j6c.Te, this.O));
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // zv3
    public final void n(long j, long j2) {
    }
}
