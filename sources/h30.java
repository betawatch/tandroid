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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class h30 extends FrameLayout implements ls3, ptb {
    public final int E;
    public final int F;
    public byte G;
    public int H;
    public final RadialProgress2 I;
    public final int J;
    public final SpannableStringBuilder K;
    public final stb L;
    public boolean a;
    public byte b;
    public int c;
    public int d;
    public final int e;
    public lm f;
    public StaticLayout h;
    public final int n;
    public lm r;
    public StaticLayout s;
    public final ImageView w;
    public u87 x;
    public boolean y;

    public h30(int i, stb stbVar, Activity activity) {
        super(activity);
        this.e = pl.M(9.0f);
        this.n = pl.M(29.0f);
        int i2 = ygc.t0;
        this.E = i2;
        setWillNotDraw(false);
        this.L = stbVar;
        this.J = i;
        ImageView imageView = new ImageView(activity);
        this.w = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_ab_other);
        uub.s(imageView, wtb.m6, stbVar, PorterDuff.Mode.SRC_IN);
        int i3 = wtb.i6;
        byte b = 1;
        fg0 f0 = wtb.f0(wtb.v0(i3, stbVar), 1, -1);
        qub M = uub.M(i3);
        imageView.setBackground(f0);
        uub.j(imageView, f0, null, M, stbVar);
        addView(imageView, sye.d(42, 42.0f, (qf6.a0 ? 3 : 5) | 16, 5.0f, 0.0f, 5.0f, 0.0f));
        imageView.setOnClickListener(new w10(b));
        RadialProgress2 radialProgress2 = new RadialProgress2(this, stbVar);
        this.I = radialProgress2;
        radialProgress2.g(wtb.Ze, wtb.af, wtb.ld, wtb.md);
        this.F = ns3.q(i2).k();
        setFocusable(true);
        if (i == 1) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.K = spannableStringBuilder;
            spannableStringBuilder.setSpan(new pr3(), 0, 1, 0);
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

    @Override // ls3
    public final void B(boolean z) {
        b(true, z);
    }

    @Override // ls3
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
                qe4.H(i).Z(this.x.F0(), this.x, 1, 0);
            }
            MediaController z2 = MediaController.z();
            u87 u87Var = this.x;
            int indexOf = z2.S0.indexOf(u87Var);
            if (indexOf == -1) {
                z = z2.V(u87Var);
            } else {
                z2.W(indexOf);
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
            if (MediaController.z().U(this.x, true)) {
                this.G = (byte) 0;
                radialProgress2.setIcon(getIconForCurrentState(), false, true);
                invalidate();
                return;
            }
            return;
        }
        if (b == 2) {
            radialProgress2.o(false, 0.0f);
            qe4.H(i).Z(this.x.F0(), this.x, 1, 0);
            this.G = (byte) 4;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
            return;
        }
        if (b == 4) {
            qe4.H(i).g(this.x.F0());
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
            qe4.H(i);
            file = qe4.J(this.x.F0());
        }
        if (TextUtils.isEmpty(T0)) {
            return;
        }
        if (file.exists() && file.length() == 0) {
            file.delete();
        }
        boolean exists = file.exists();
        if (!mka.w0 || ((int) u87.B0(this.x.k)) == 0) {
            this.H = -1;
        } else {
            this.b = exists ? (byte) 1 : (byte) 2;
            exists = true;
        }
        byte b = this.b;
        RadialProgress2 radialProgress2 = this.I;
        if (b == 0) {
            if (exists) {
                ns3.q(i).v(this);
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
            ns3.q(i).a(T0, null, this);
            if (qe4.H(i).U(T0)) {
                this.G = (byte) 4;
                Float s = dr5.z().s(T0);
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
        radialProgress2.l(wtb.v0(this.x.P3() ? wtb.Ec : wtb.Ze, this.L));
        boolean H2 = MediaController.z().H(this.x);
        if (!H2 || (H2 && MediaController.z().G())) {
            this.G = (byte) 0;
        } else {
            this.G = (byte) 1;
        }
        radialProgress2.setIcon(getIconForCurrentState(), z, z2);
        if (this.b == 1) {
            ns3.q(i).v(this);
            this.H = -1;
            radialProgress2.k(getMiniIconForCurrentState(), z, z2);
            return;
        }
        ns3.q(i).a(T0, this.x, this);
        if (!qe4.H(i).U(T0)) {
            this.H = 0;
            radialProgress2.k(getMiniIconForCurrentState(), z, z2);
            return;
        }
        this.H = 1;
        radialProgress2.k(getMiniIconForCurrentState(), z, z2);
        Float s2 = dr5.z().s(T0);
        if (s2 != null) {
            radialProgress2.o(z2, s2.floatValue());
        } else {
            radialProgress2.o(z2, 0.0f);
        }
    }

    public u87 getMessageObject() {
        return this.x;
    }

    @Override // ls3
    public int getObserverTag() {
        return this.F;
    }

    @Override // ls3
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
        this.f = pm.update(0, this, this.f, this.h);
        this.r = pm.update(0, this, this.r, this.s);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.I.f();
        ns3.q(this.E).v(this);
        pm.release(this, this.f);
        pm.release(this, this.r);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint U0;
        StaticLayout staticLayout = this.h;
        int i = 0;
        ImageView imageView = this.w;
        if (staticLayout != null) {
            canvas.save();
            canvas.translate(pl.M(qf6.a0 ? 16.0f : pl.C) + ((qf6.a0 && imageView.getVisibility() == 0) ? pl.M(32.0f) : 0), this.e);
            this.h.draw(canvas);
            pm.drawAnimatedEmojis(canvas, this.h, this.f, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
        }
        StaticLayout staticLayout2 = this.s;
        stb stbVar = this.L;
        if (staticLayout2 != null) {
            wtb.g3.setColor(wtb.v0(wtb.z6, stbVar));
            canvas.save();
            int M = pl.M(qf6.a0 ? 16.0f : pl.C);
            if (qf6.a0 && imageView.getVisibility() == 0) {
                i = pl.M(32.0f);
            }
            canvas.translate(M + i, this.n);
            this.s.draw(canvas);
            pm.drawAnimatedEmojis(canvas, this.s, this.r, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
        }
        int v0 = wtb.v0(wtb.Zd, stbVar);
        RadialProgress2 radialProgress2 = this.I;
        radialProgress2.d = v0;
        radialProgress2.draw(canvas);
        super.onDraw(canvas);
        if (!this.y || (U0 = wtb.U0("paintDivider", stbVar)) == null) {
            return;
        }
        if (qf6.a0) {
            canvas.drawRect(0.0f, getHeight() - 1, getWidth() - pl.M(pl.C), getHeight(), U0);
        } else {
            canvas.drawRect(pl.M(pl.C), getHeight() - 1, getWidth(), getHeight(), U0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.x.J3()) {
            accessibilityNodeInfo.setText(qf6.a0("AccDescrMusicInfo", null, 2131754827, this.x.x1(true), this.x.z1(true)));
            return;
        }
        accessibilityNodeInfo.setText(((Object) this.h.getText()) + ", " + ((Object) this.s.getText()));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        stb stbVar = this.L;
        this.s = null;
        this.h = null;
        int size = (View.MeasureSpec.getSize(i) - pl.M(pl.C)) - pl.M(48.0f);
        try {
            CharSequence ellipsize = TextUtils.ellipsize(this.x.z1(true).replace('\n', ' '), wtb.f3, Math.min((int) Math.ceil(wtb.f3.measureText(r0)), size), TextUtils.TruncateAt.END);
            CharSequence x1 = pl.x1(ellipsize, this.x.a2, stbVar);
            StaticLayout staticLayout = new StaticLayout(x1 == null ? ellipsize : x1, wtb.f3, size + pl.M(4.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.h = staticLayout;
            this.f = pm.update(0, this, this.f, staticLayout);
        } catch (Exception e) {
            ve4.g(e, true);
        }
        try {
            CharSequence replace = this.x.x1(true).replace('\n', ' ');
            if (this.J == 1) {
                replace = new SpannableStringBuilder(replace).append(' ').append((CharSequence) this.K).append(' ').append(uj4.c(this.x, true, 2, null));
            }
            CharSequence ellipsize2 = TextUtils.ellipsize(replace, wtb.g3, size, TextUtils.TruncateAt.END);
            CharSequence x12 = pl.x1(ellipsize2, this.x.a2, stbVar);
            StaticLayout staticLayout2 = new StaticLayout(x12 == null ? ellipsize2 : x12, wtb.g3, size + pl.M(4.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.s = staticLayout2;
            this.r = pm.update(0, this, this.r, staticLayout2);
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(56.0f), TLObject.FLAG_30));
        int x = qf6.a0 ? x07.x(8.0f, View.MeasureSpec.getSize(i), pl.M(52.0f)) : pl.M(8.0f);
        int M = pl.M(4.0f) + x;
        this.c = M;
        int M2 = pl.M(6.0f);
        this.d = M2;
        this.I.p(M, M2, pl.M(48.0f) + x, pl.M(50.0f));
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
        int M3 = pl.M(36.0f);
        boolean z = true;
        boolean z2 = this.H >= 0 && x >= (M2 = this.c + (M = pl.M(27.0f))) && x <= M2 + M3 && y >= (i = this.d + M) && y <= i + M3;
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
                    qe4.H(i3).Z(this.x.F0(), this.x, 3, 0);
                    radialProgress2.k(getMiniIconForCurrentState(), false, true);
                    invalidate();
                } else if (i2 == 1) {
                    if (MediaController.z().H(this.x)) {
                        MediaController.z().m(true, true, false, false);
                    }
                    this.H = 0;
                    qe4.H(i3).g(this.x.F0());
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

    @Override // ptb
    public final void updateColors() {
        u87 u87Var;
        try {
            RadialProgress2 radialProgress2 = this.I;
            if (radialProgress2 == null || (u87Var = this.x) == null || this.b == 0) {
                return;
            }
            radialProgress2.l(wtb.v0(u87Var.P3() ? wtb.Ec : wtb.Ze, this.L));
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // ls3
    public final void m(long j, long j2) {
    }
}
