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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class q30 extends FrameLayout implements ss3, bwb {
    public final int E;
    public final int F;
    public byte G;
    public int H;
    public final RadialProgress2 I;
    public final int J;
    public final SpannableStringBuilder K;
    public final ewb L;
    public boolean a;
    public byte b;
    public int c;
    public int d;
    public final int e;
    public wm f;
    public StaticLayout h;
    public final int n;
    public wm r;
    public StaticLayout s;
    public final ImageView w;
    public ca7 x;
    public boolean y;

    public q30(int i, ewb ewbVar, Activity activity) {
        super(activity);
        this.e = am.M(9.0f);
        this.n = am.M(29.0f);
        int i2 = djc.t0;
        this.E = i2;
        setWillNotDraw(false);
        this.L = ewbVar;
        this.J = i;
        ImageView imageView = new ImageView(activity);
        this.w = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_ab_other);
        hxb.s(imageView, jwb.m6, ewbVar, PorterDuff.Mode.SRC_IN);
        int i3 = jwb.i6;
        byte b = 1;
        pg0 f0 = jwb.f0(jwb.w0(i3, ewbVar), 1, -1);
        dxb M = hxb.M(i3);
        imageView.setBackground(f0);
        hxb.j(imageView, f0, null, M, ewbVar);
        addView(imageView, b1f.d(42, 42.0f, (jh6.a0 ? 3 : 5) | 16, 5.0f, 0.0f, 5.0f, 0.0f));
        imageView.setOnClickListener(new f20(b));
        RadialProgress2 radialProgress2 = new RadialProgress2(this, ewbVar);
        this.I = radialProgress2;
        radialProgress2.g(jwb.Ze, jwb.af, jwb.ld, jwb.md);
        this.F = us3.q(i2).k();
        setFocusable(true);
        if (i == 1) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.K = spannableStringBuilder;
            spannableStringBuilder.setSpan(new wr3(), 0, 1, 0);
        }
    }

    private int getIconForCurrentState() {
        byte b = this.G;
        if (b == 1) {
            return 1;
        }
        if (b == 2) {
            return 2;
        }
        return b == 4 ? 3 : 0;
    }

    private int getMiniIconForCurrentState() {
        int i = this.H;
        if (i < 0) {
            return 4;
        }
        return i == 0 ? 2 : 3;
    }

    @Override // ss3
    public final void C(boolean z) {
        b(true, z);
    }

    @Override // ss3
    public final void O(String str) {
        this.I.o(true, 1.0f);
        b(false, true);
    }

    public final void a() {
        boolean z;
        byte b = this.G;
        int i = this.E;
        RadialProgress2 radialProgress2 = this.I;
        if (b == 0) {
            if (this.H == 0) {
                gf4.H(i).Z(this.x.F0(), this.x, 1, 0);
            }
            MediaController y = MediaController.y();
            ca7 ca7Var = this.x;
            int indexOf = y.S0.indexOf(ca7Var);
            if (indexOf == -1) {
                z = y.R(ca7Var);
            } else {
                y.S(indexOf);
                z = true;
            }
            if (z) {
                if (this.b == 2 && this.H != 1) {
                    this.H = 1;
                    radialProgress2.o(false, 0.0f);
                    radialProgress2.k(getMiniIconForCurrentState(), false, true);
                }
                this.G = (byte) 1;
                radialProgress2.setIcon(getIconForCurrentState(), false, true);
                invalidate();
                return;
            }
            return;
        }
        if (b == 1) {
            if (MediaController.y().Q(this.x, true)) {
                this.G = (byte) 0;
                radialProgress2.setIcon(getIconForCurrentState(), false, true);
                invalidate();
                return;
            }
            return;
        }
        if (b == 2) {
            radialProgress2.o(false, 0.0f);
            gf4.H(i).Z(this.x.F0(), this.x, 1, 0);
            this.G = (byte) 4;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
            return;
        }
        if (b == 4) {
            gf4.H(i).g(this.x.F0());
            this.G = (byte) 2;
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
        int i = this.E;
        if (file == null) {
            gf4.H(i);
            file = gf4.K(this.x.F0());
        }
        if (TextUtils.isEmpty(T0)) {
            return;
        }
        if (file.exists() && file.length() == 0) {
            file.delete();
        }
        boolean exists = file.exists();
        if (!uma.w0 || ((int) ca7.B0(this.x.k)) == 0) {
            this.H = -1;
        } else {
            this.b = exists ? (byte) 1 : (byte) 2;
            exists = true;
        }
        byte b = this.b;
        RadialProgress2 radialProgress2 = this.I;
        if (b == 0) {
            if (exists) {
                us3.q(i).v(this);
                boolean I = MediaController.y().I(this.x);
                if (!I || (I && MediaController.y().H())) {
                    this.G = (byte) 0;
                } else {
                    this.G = (byte) 1;
                }
                radialProgress2.o(z2, 1.0f);
                radialProgress2.setIcon(getIconForCurrentState(), z, z2);
                invalidate();
                return;
            }
            us3.q(i).a(T0, null, this);
            if (gf4.H(i).U(T0)) {
                this.G = (byte) 4;
                Float s = us5.z().s(T0);
                if (s != null) {
                    radialProgress2.o(z2, s.floatValue());
                } else {
                    radialProgress2.o(z2, 0.0f);
                }
                radialProgress2.setIcon(getIconForCurrentState(), z, z2);
            } else {
                this.G = (byte) 2;
                radialProgress2.setIcon(getIconForCurrentState(), z, z2);
            }
            invalidate();
            return;
        }
        radialProgress2.l(jwb.w0(this.x.P3() ? jwb.Ec : jwb.Ze, this.L));
        boolean I2 = MediaController.y().I(this.x);
        if (!I2 || (I2 && MediaController.y().H())) {
            this.G = (byte) 0;
        } else {
            this.G = (byte) 1;
        }
        radialProgress2.setIcon(getIconForCurrentState(), z, z2);
        if (this.b == 1) {
            us3.q(i).v(this);
            this.H = -1;
            radialProgress2.k(getMiniIconForCurrentState(), z, z2);
            return;
        }
        us3.q(i).a(T0, this.x, this);
        if (!gf4.H(i).U(T0)) {
            this.H = 0;
            radialProgress2.k(getMiniIconForCurrentState(), z, z2);
            return;
        }
        this.H = 1;
        radialProgress2.k(getMiniIconForCurrentState(), z, z2);
        Float s2 = us5.z().s(T0);
        if (s2 != null) {
            radialProgress2.o(z2, s2.floatValue());
        } else {
            radialProgress2.o(z2, 0.0f);
        }
    }

    public ca7 getMessageObject() {
        return this.x;
    }

    @Override // ss3
    public int getObserverTag() {
        return this.F;
    }

    @Override // ss3
    public final void h(long j, long j2) {
        this.I.o(true, Math.min(1.0f, j / j2));
        if (this.b != 0) {
            if (this.H != 1) {
                b(false, true);
            }
        } else if (this.G != 4) {
            b(false, true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.I.e();
        this.f = an.update(0, this, this.f, this.h);
        this.r = an.update(0, this, this.r, this.s);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.I.f();
        us3.q(this.E).v(this);
        an.release(this, this.f);
        an.release(this, this.r);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint V0;
        StaticLayout staticLayout = this.h;
        int i = 0;
        ImageView imageView = this.w;
        if (staticLayout != null) {
            canvas.save();
            canvas.translate(am.M(jh6.a0 ? 16.0f : am.C) + ((jh6.a0 && imageView.getVisibility() == 0) ? am.M(32.0f) : 0), this.e);
            this.h.draw(canvas);
            an.drawAnimatedEmojis(canvas, this.h, this.f, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
        }
        StaticLayout staticLayout2 = this.s;
        ewb ewbVar = this.L;
        if (staticLayout2 != null) {
            jwb.g3.setColor(jwb.w0(jwb.z6, ewbVar));
            canvas.save();
            int M = am.M(jh6.a0 ? 16.0f : am.C);
            if (jh6.a0 && imageView.getVisibility() == 0) {
                i = am.M(32.0f);
            }
            canvas.translate(M + i, this.n);
            this.s.draw(canvas);
            an.drawAnimatedEmojis(canvas, this.s, this.r, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
        }
        int w0 = jwb.w0(jwb.Zd, ewbVar);
        RadialProgress2 radialProgress2 = this.I;
        radialProgress2.d = w0;
        radialProgress2.draw(canvas);
        super.onDraw(canvas);
        if (!this.y || (V0 = jwb.V0("paintDivider", ewbVar)) == null) {
            return;
        }
        if (jh6.a0) {
            canvas.drawRect(0.0f, getHeight() - 1, getWidth() - am.M(am.C), getHeight(), V0);
        } else {
            canvas.drawRect(am.M(am.C), getHeight() - 1, getWidth(), getHeight(), V0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.x.J3()) {
            accessibilityNodeInfo.setText(jh6.a0("AccDescrMusicInfo", null, 2131754827, this.x.x1(true), this.x.z1(true)));
            return;
        }
        accessibilityNodeInfo.setText(((Object) this.h.getText()) + ", " + ((Object) this.s.getText()));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ewb ewbVar = this.L;
        this.s = null;
        this.h = null;
        int size = (View.MeasureSpec.getSize(i) - am.M(am.C)) - am.M(48.0f);
        try {
            CharSequence ellipsize = TextUtils.ellipsize(this.x.z1(true).replace('\n', ' '), jwb.f3, Math.min((int) Math.ceil(jwb.f3.measureText(r0)), size), TextUtils.TruncateAt.END);
            CharSequence y1 = am.y1(ellipsize, this.x.a2, ewbVar);
            StaticLayout staticLayout = new StaticLayout(y1 == null ? ellipsize : y1, jwb.f3, size + am.M(4.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.h = staticLayout;
            this.f = an.update(0, this, this.f, staticLayout);
        } catch (Exception e) {
            lf4.g(e, true);
        }
        try {
            CharSequence replace = this.x.x1(true).replace('\n', ' ');
            if (this.J == 1) {
                replace = new SpannableStringBuilder(replace).append(' ').append((CharSequence) this.K).append(' ').append(kk4.c(this.x, true, 2, null));
            }
            CharSequence ellipsize2 = TextUtils.ellipsize(replace, jwb.g3, size, TextUtils.TruncateAt.END);
            CharSequence y12 = am.y1(ellipsize2, this.x.a2, ewbVar);
            StaticLayout staticLayout2 = new StaticLayout(y12 == null ? ellipsize2 : y12, jwb.g3, size + am.M(4.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.s = staticLayout2;
            this.r = an.update(0, this, this.r, staticLayout2);
        } catch (Exception e2) {
            lf4.g(e2, true);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(56.0f), TLObject.FLAG_30));
        int x = jh6.a0 ? xz6.x(8.0f, View.MeasureSpec.getSize(i), am.M(52.0f)) : am.M(8.0f);
        int M = am.M(4.0f) + x;
        this.c = M;
        int M2 = am.M(6.0f);
        this.d = M2;
        this.I.p(M, M2, am.M(48.0f) + x, am.M(50.0f));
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
        int M3 = am.M(36.0f);
        boolean z = true;
        boolean z2 = this.H >= 0 && x >= (M2 = this.c + (M = am.M(27.0f))) && x <= M2 + M3 && y >= (i = this.d + M) && y <= i + M3;
        int action = motionEvent.getAction();
        RadialProgress2 radialProgress2 = this.I;
        if (action == 0) {
            if (z2) {
                this.a = true;
                radialProgress2.n(true, true);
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
                int i2 = this.H;
                int i3 = this.E;
                if (i2 == 0) {
                    this.H = 1;
                    radialProgress2.o(false, 0.0f);
                    gf4.H(i3).Z(this.x.F0(), this.x, 3, 0);
                    radialProgress2.k(getMiniIconForCurrentState(), false, true);
                    invalidate();
                } else if (i2 == 1) {
                    if (MediaController.y().I(this.x)) {
                        MediaController.y().l(true, true, false, false);
                    }
                    this.H = 0;
                    gf4.H(i3).g(this.x.F0());
                    radialProgress2.k(getMiniIconForCurrentState(), false, true);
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
            radialProgress2.n(this.a, true);
        }
        z = false;
        if (motionEvent.getAction() == 3) {
        }
    }

    @Override // bwb
    public final void updateColors() {
        ca7 ca7Var;
        try {
            RadialProgress2 radialProgress2 = this.I;
            if (radialProgress2 == null || (ca7Var = this.x) == null || this.b == 0) {
                return;
            }
            radialProgress2.l(jwb.w0(ca7Var.P3() ? jwb.Ec : jwb.Ze, this.L));
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // ss3
    public final void m(long j, long j2) {
    }
}
