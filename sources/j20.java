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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class j20 extends FrameLayout implements tq3, hqb {
    public final int E;
    public final int F;
    public byte G;
    public int H;
    public final RadialProgress2 I;
    public final int J;
    public final SpannableStringBuilder K;
    public final kqb L;
    public boolean a;
    public byte b;
    public int c;
    public int d;
    public final int e;
    public cm f;
    public StaticLayout h;
    public final int n;
    public cm r;
    public StaticLayout s;
    public final ImageView w;
    public y57 x;
    public boolean y;

    public j20(int i, kqb kqbVar, Activity activity) {
        super(activity);
        this.e = gl.M(9.0f);
        this.n = gl.M(29.0f);
        int i2 = pdc.t0;
        this.E = i2;
        setWillNotDraw(false);
        this.L = kqbVar;
        this.J = i;
        ImageView imageView = new ImageView(activity);
        this.w = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_ab_other);
        nrb.s(imageView, pqb.m6, kqbVar, PorterDuff.Mode.SRC_IN);
        int i3 = pqb.i6;
        byte b = 1;
        hf0 f0 = pqb.f0(pqb.v0(i3, kqbVar), 1, -1);
        jrb M = nrb.M(i3);
        imageView.setBackground(f0);
        nrb.j(imageView, f0, null, M, kqbVar);
        addView(imageView, que.d(42, 42.0f, (sc6.a0 ? 3 : 5) | 16, 5.0f, 0.0f, 5.0f, 0.0f));
        imageView.setOnClickListener(new x00(b));
        RadialProgress2 radialProgress2 = new RadialProgress2(this, kqbVar);
        this.I = radialProgress2;
        radialProgress2.g(pqb.Ze, pqb.af, pqb.ld, pqb.md);
        this.F = vq3.q(i2).k();
        setFocusable(true);
        if (i == 1) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.K = spannableStringBuilder;
            spannableStringBuilder.setSpan(new xp3(), 0, 1, 0);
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

    @Override // tq3
    public final void B(boolean z) {
        b(true, z);
    }

    @Override // tq3
    public final void M(String str) {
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
                tc4.H(i).Y(this.x.F0(), this.x, 1, 0);
            }
            MediaController z2 = MediaController.z();
            y57 y57Var = this.x;
            int indexOf = z2.S0.indexOf(y57Var);
            if (indexOf == -1) {
                z = z2.W(y57Var);
            } else {
                z2.X(indexOf);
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
            if (MediaController.z().V(this.x, true)) {
                this.G = (byte) 0;
                radialProgress2.setIcon(getIconForCurrentState(), false, true);
                invalidate();
                return;
            }
            return;
        }
        if (b == 2) {
            radialProgress2.o(false, 0.0f);
            tc4.H(i).Y(this.x.F0(), this.x, 1, 0);
            this.G = (byte) 4;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
            return;
        }
        if (b == 4) {
            tc4.H(i).g(this.x.F0());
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
        String S0 = this.x.S0();
        if (!TextUtils.isEmpty(this.x.k.attachPath)) {
            file = new File(this.x.k.attachPath);
        }
        file = null;
        int i = this.E;
        if (file == null) {
            tc4.H(i);
            file = tc4.J(this.x.F0());
        }
        if (TextUtils.isEmpty(S0)) {
            return;
        }
        if (file.exists() && file.length() == 0) {
            file.delete();
        }
        boolean exists = file.exists();
        if (!kha.x0 || ((int) y57.B0(this.x.k)) == 0) {
            this.H = -1;
        } else {
            this.b = exists ? (byte) 1 : (byte) 2;
            exists = true;
        }
        byte b = this.b;
        RadialProgress2 radialProgress2 = this.I;
        if (b == 0) {
            if (exists) {
                vq3.q(i).v(this);
                boolean H = MediaController.z().H(this.x);
                if (!H || (H && MediaController.z().G())) {
                    this.G = (byte) 0;
                } else {
                    this.G = (byte) 1;
                }
                radialProgress2.o(z2, 1.0f);
                radialProgress2.setIcon(getIconForCurrentState(), z, z2);
                invalidate();
                return;
            }
            vq3.q(i).a(S0, null, this);
            if (tc4.H(i).T(S0)) {
                this.G = (byte) 4;
                Float s = ho5.z().s(S0);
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
        radialProgress2.l(pqb.v0(this.x.O3() ? pqb.Ec : pqb.Ze, this.L));
        boolean H2 = MediaController.z().H(this.x);
        if (!H2 || (H2 && MediaController.z().G())) {
            this.G = (byte) 0;
        } else {
            this.G = (byte) 1;
        }
        radialProgress2.setIcon(getIconForCurrentState(), z, z2);
        if (this.b == 1) {
            vq3.q(i).v(this);
            this.H = -1;
            radialProgress2.k(getMiniIconForCurrentState(), z, z2);
            return;
        }
        vq3.q(i).a(S0, this.x, this);
        if (!tc4.H(i).T(S0)) {
            this.H = 0;
            radialProgress2.k(getMiniIconForCurrentState(), z, z2);
            return;
        }
        this.H = 1;
        radialProgress2.k(getMiniIconForCurrentState(), z, z2);
        Float s2 = ho5.z().s(S0);
        if (s2 != null) {
            radialProgress2.o(z2, s2.floatValue());
        } else {
            radialProgress2.o(z2, 0.0f);
        }
    }

    public y57 getMessageObject() {
        return this.x;
    }

    @Override // tq3
    public int getObserverTag() {
        return this.F;
    }

    @Override // tq3
    public final void i(long j, long j2) {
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
        this.f = gm.update(0, this, this.f, this.h);
        this.r = gm.update(0, this, this.r, this.s);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.I.f();
        vq3.q(this.E).v(this);
        gm.release(this, this.f);
        gm.release(this, this.r);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint U0;
        StaticLayout staticLayout = this.h;
        int i = 0;
        ImageView imageView = this.w;
        if (staticLayout != null) {
            canvas.save();
            canvas.translate(gl.M(sc6.a0 ? 16.0f : gl.C) + ((sc6.a0 && imageView.getVisibility() == 0) ? gl.M(32.0f) : 0), this.e);
            this.h.draw(canvas);
            gm.drawAnimatedEmojis(canvas, this.h, this.f, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
        }
        StaticLayout staticLayout2 = this.s;
        kqb kqbVar = this.L;
        if (staticLayout2 != null) {
            pqb.g3.setColor(pqb.v0(pqb.z6, kqbVar));
            canvas.save();
            int M = gl.M(sc6.a0 ? 16.0f : gl.C);
            if (sc6.a0 && imageView.getVisibility() == 0) {
                i = gl.M(32.0f);
            }
            canvas.translate(M + i, this.n);
            this.s.draw(canvas);
            gm.drawAnimatedEmojis(canvas, this.s, this.r, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
        }
        int v0 = pqb.v0(pqb.Zd, kqbVar);
        RadialProgress2 radialProgress2 = this.I;
        radialProgress2.d = v0;
        radialProgress2.draw(canvas);
        super.onDraw(canvas);
        if (!this.y || (U0 = pqb.U0("paintDivider", kqbVar)) == null) {
            return;
        }
        if (sc6.a0) {
            canvas.drawRect(0.0f, getHeight() - 1, getWidth() - gl.M(gl.C), getHeight(), U0);
        } else {
            canvas.drawRect(gl.M(gl.C), getHeight() - 1, getWidth(), getHeight(), U0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.x.I3()) {
            accessibilityNodeInfo.setText(sc6.a0("AccDescrMusicInfo", null, 2131754827, this.x.w1(true), this.x.y1(true)));
            return;
        }
        accessibilityNodeInfo.setText(((Object) this.h.getText()) + ", " + ((Object) this.s.getText()));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        kqb kqbVar = this.L;
        this.s = null;
        this.h = null;
        int size = (View.MeasureSpec.getSize(i) - gl.M(gl.C)) - gl.M(48.0f);
        try {
            CharSequence ellipsize = TextUtils.ellipsize(this.x.y1(true).replace('\n', ' '), pqb.f3, Math.min((int) Math.ceil(pqb.f3.measureText(r0)), size), TextUtils.TruncateAt.END);
            CharSequence w1 = gl.w1(ellipsize, this.x.a2, kqbVar);
            StaticLayout staticLayout = new StaticLayout(w1 == null ? ellipsize : w1, pqb.f3, size + gl.M(4.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.h = staticLayout;
            this.f = gm.update(0, this, this.f, staticLayout);
        } catch (Exception e) {
            yc4.g(e, true);
        }
        try {
            CharSequence replace = this.x.w1(true).replace('\n', ' ');
            if (this.J == 1) {
                replace = new SpannableStringBuilder(replace).append(' ').append((CharSequence) this.K).append(' ').append(vh4.c(this.x, true, 2, null));
            }
            CharSequence ellipsize2 = TextUtils.ellipsize(replace, pqb.g3, size, TextUtils.TruncateAt.END);
            CharSequence w12 = gl.w1(ellipsize2, this.x.a2, kqbVar);
            StaticLayout staticLayout2 = new StaticLayout(w12 == null ? ellipsize2 : w12, pqb.g3, size + gl.M(4.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.s = staticLayout2;
            this.r = gm.update(0, this, this.r, staticLayout2);
        } catch (Exception e2) {
            yc4.g(e2, true);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(56.0f), TLObject.FLAG_30));
        int x = sc6.a0 ? uv6.x(8.0f, View.MeasureSpec.getSize(i), gl.M(52.0f)) : gl.M(8.0f);
        int M = gl.M(4.0f) + x;
        this.c = M;
        int M2 = gl.M(6.0f);
        this.d = M2;
        this.I.p(M, M2, gl.M(48.0f) + x, gl.M(50.0f));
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
        int M3 = gl.M(36.0f);
        boolean z = true;
        boolean z2 = this.H >= 0 && x >= (M2 = this.c + (M = gl.M(27.0f))) && x <= M2 + M3 && y >= (i = this.d + M) && y <= i + M3;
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
                    tc4.H(i3).Y(this.x.F0(), this.x, 3, 0);
                    radialProgress2.k(getMiniIconForCurrentState(), false, true);
                    invalidate();
                } else if (i2 == 1) {
                    if (MediaController.z().H(this.x)) {
                        MediaController.z().m(true, true, false, false);
                    }
                    this.H = 0;
                    tc4.H(i3).g(this.x.F0());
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

    @Override // hqb
    public final void updateColors() {
        y57 y57Var;
        try {
            RadialProgress2 radialProgress2 = this.I;
            if (radialProgress2 == null || (y57Var = this.x) == null || this.b == 0) {
                return;
            }
            radialProgress2.l(pqb.v0(y57Var.O3() ? pqb.Ec : pqb.Ze, this.L));
            invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // tq3
    public final void l(long j, long j2) {
    }
}
