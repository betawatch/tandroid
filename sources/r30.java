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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class r30 extends FrameLayout implements us3, fwb {
    public final int E;
    public final int F;
    public byte G;
    public int H;
    public final RadialProgress2 I;
    public final int J;
    public final SpannableStringBuilder K;
    public final iwb L;
    public boolean a;
    public byte b;
    public int c;
    public int d;
    public final int e;
    public xm f;
    public StaticLayout h;
    public final int n;
    public xm r;
    public StaticLayout s;
    public final ImageView w;
    public pa7 x;
    public boolean y;

    public r30(int i, iwb iwbVar, Activity activity) {
        super(activity);
        this.e = bm.M(9.0f);
        this.n = bm.M(29.0f);
        int i2 = njc.t0;
        this.E = i2;
        setWillNotDraw(false);
        this.L = iwbVar;
        this.J = i;
        ImageView imageView = new ImageView(activity);
        this.w = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_ab_other);
        lxb.s(imageView, nwb.m6, iwbVar, PorterDuff.Mode.SRC_IN);
        int i3 = nwb.i6;
        byte b = 1;
        pg0 f0 = nwb.f0(nwb.w0(i3, iwbVar), 1, -1);
        hxb M = lxb.M(i3);
        imageView.setBackground(f0);
        lxb.j(imageView, f0, null, M, iwbVar);
        addView(imageView, k1f.d(42, 42.0f, (kh6.a0 ? 3 : 5) | 16, 5.0f, 0.0f, 5.0f, 0.0f));
        imageView.setOnClickListener(new g20(b));
        RadialProgress2 radialProgress2 = new RadialProgress2(this, iwbVar);
        this.I = radialProgress2;
        radialProgress2.g(nwb.Ze, nwb.af, nwb.ld, nwb.md);
        this.F = ws3.q(i2).k();
        setFocusable(true);
        if (i == 1) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.K = spannableStringBuilder;
            spannableStringBuilder.setSpan(new yr3(), 0, 1, 0);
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

    @Override // us3
    public final void C(boolean z) {
        b(true, z);
    }

    @Override // us3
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
                hf4.H(i).Z(this.x.F0(), this.x, 1, 0);
            }
            MediaController z2 = MediaController.z();
            pa7 pa7Var = this.x;
            int indexOf = z2.S0.indexOf(pa7Var);
            if (indexOf == -1) {
                z = z2.V(pa7Var);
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
            hf4.H(i).Z(this.x.F0(), this.x, 1, 0);
            this.G = (byte) 4;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
            return;
        }
        if (b == 4) {
            hf4.H(i).g(this.x.F0());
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
            hf4.H(i);
            file = hf4.K(this.x.F0());
        }
        if (TextUtils.isEmpty(T0)) {
            return;
        }
        if (file.exists() && file.length() == 0) {
            file.delete();
        }
        boolean exists = file.exists();
        if (!bna.w0 || ((int) pa7.B0(this.x.k)) == 0) {
            this.H = -1;
        } else {
            this.b = exists ? (byte) 1 : (byte) 2;
            exists = true;
        }
        byte b = this.b;
        RadialProgress2 radialProgress2 = this.I;
        if (b == 0) {
            if (exists) {
                ws3.q(i).v(this);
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
            ws3.q(i).a(T0, null, this);
            if (hf4.H(i).U(T0)) {
                this.G = (byte) 4;
                Float s = vs5.z().s(T0);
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
        radialProgress2.l(nwb.w0(this.x.P3() ? nwb.Ec : nwb.Ze, this.L));
        boolean H2 = MediaController.z().H(this.x);
        if (!H2 || (H2 && MediaController.z().G())) {
            this.G = (byte) 0;
        } else {
            this.G = (byte) 1;
        }
        radialProgress2.setIcon(getIconForCurrentState(), z, z2);
        if (this.b == 1) {
            ws3.q(i).v(this);
            this.H = -1;
            radialProgress2.k(getMiniIconForCurrentState(), z, z2);
            return;
        }
        ws3.q(i).a(T0, this.x, this);
        if (!hf4.H(i).U(T0)) {
            this.H = 0;
            radialProgress2.k(getMiniIconForCurrentState(), z, z2);
            return;
        }
        this.H = 1;
        radialProgress2.k(getMiniIconForCurrentState(), z, z2);
        Float s2 = vs5.z().s(T0);
        if (s2 != null) {
            radialProgress2.o(z2, s2.floatValue());
        } else {
            radialProgress2.o(z2, 0.0f);
        }
    }

    public pa7 getMessageObject() {
        return this.x;
    }

    @Override // us3
    public int getObserverTag() {
        return this.F;
    }

    @Override // us3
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
        this.f = bn.update(0, this, this.f, this.h);
        this.r = bn.update(0, this, this.r, this.s);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.I.f();
        ws3.q(this.E).v(this);
        bn.release(this, this.f);
        bn.release(this, this.r);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint V0;
        StaticLayout staticLayout = this.h;
        int i = 0;
        ImageView imageView = this.w;
        if (staticLayout != null) {
            canvas.save();
            canvas.translate(bm.M(kh6.a0 ? 16.0f : bm.C) + ((kh6.a0 && imageView.getVisibility() == 0) ? bm.M(32.0f) : 0), this.e);
            this.h.draw(canvas);
            bn.drawAnimatedEmojis(canvas, this.h, this.f, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
        }
        StaticLayout staticLayout2 = this.s;
        iwb iwbVar = this.L;
        if (staticLayout2 != null) {
            nwb.g3.setColor(nwb.w0(nwb.z6, iwbVar));
            canvas.save();
            int M = bm.M(kh6.a0 ? 16.0f : bm.C);
            if (kh6.a0 && imageView.getVisibility() == 0) {
                i = bm.M(32.0f);
            }
            canvas.translate(M + i, this.n);
            this.s.draw(canvas);
            bn.drawAnimatedEmojis(canvas, this.s, this.r, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
        }
        int w0 = nwb.w0(nwb.Zd, iwbVar);
        RadialProgress2 radialProgress2 = this.I;
        radialProgress2.d = w0;
        radialProgress2.draw(canvas);
        super.onDraw(canvas);
        if (!this.y || (V0 = nwb.V0("paintDivider", iwbVar)) == null) {
            return;
        }
        if (kh6.a0) {
            canvas.drawRect(0.0f, getHeight() - 1, getWidth() - bm.M(bm.C), getHeight(), V0);
        } else {
            canvas.drawRect(bm.M(bm.C), getHeight() - 1, getWidth(), getHeight(), V0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.x.J3()) {
            accessibilityNodeInfo.setText(kh6.a0("AccDescrMusicInfo", null, 2131754827, this.x.x1(true), this.x.z1(true)));
            return;
        }
        accessibilityNodeInfo.setText(((Object) this.h.getText()) + ", " + ((Object) this.s.getText()));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        iwb iwbVar = this.L;
        this.s = null;
        this.h = null;
        int size = (View.MeasureSpec.getSize(i) - bm.M(bm.C)) - bm.M(48.0f);
        try {
            CharSequence ellipsize = TextUtils.ellipsize(this.x.z1(true).replace('\n', ' '), nwb.f3, Math.min((int) Math.ceil(nwb.f3.measureText(r0)), size), TextUtils.TruncateAt.END);
            CharSequence y1 = bm.y1(ellipsize, this.x.a2, iwbVar);
            StaticLayout staticLayout = new StaticLayout(y1 == null ? ellipsize : y1, nwb.f3, size + bm.M(4.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.h = staticLayout;
            this.f = bn.update(0, this, this.f, staticLayout);
        } catch (Exception e) {
            mf4.g(e, true);
        }
        try {
            CharSequence replace = this.x.x1(true).replace('\n', ' ');
            if (this.J == 1) {
                replace = new SpannableStringBuilder(replace).append(' ').append((CharSequence) this.K).append(' ').append(kk4.c(this.x, true, 2, null));
            }
            CharSequence ellipsize2 = TextUtils.ellipsize(replace, nwb.g3, size, TextUtils.TruncateAt.END);
            CharSequence y12 = bm.y1(ellipsize2, this.x.a2, iwbVar);
            StaticLayout staticLayout2 = new StaticLayout(y12 == null ? ellipsize2 : y12, nwb.g3, size + bm.M(4.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.s = staticLayout2;
            this.r = bn.update(0, this, this.r, staticLayout2);
        } catch (Exception e2) {
            mf4.g(e2, true);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(56.0f), TLObject.FLAG_30));
        int x = kh6.a0 ? j07.x(8.0f, View.MeasureSpec.getSize(i), bm.M(52.0f)) : bm.M(8.0f);
        int M = bm.M(4.0f) + x;
        this.c = M;
        int M2 = bm.M(6.0f);
        this.d = M2;
        this.I.p(M, M2, bm.M(48.0f) + x, bm.M(50.0f));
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
        int M3 = bm.M(36.0f);
        boolean z = true;
        boolean z2 = this.H >= 0 && x >= (M2 = this.c + (M = bm.M(27.0f))) && x <= M2 + M3 && y >= (i = this.d + M) && y <= i + M3;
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
                    hf4.H(i3).Z(this.x.F0(), this.x, 3, 0);
                    radialProgress2.k(getMiniIconForCurrentState(), false, true);
                    invalidate();
                } else if (i2 == 1) {
                    if (MediaController.z().H(this.x)) {
                        MediaController.z().m(true, true, false, false);
                    }
                    this.H = 0;
                    hf4.H(i3).g(this.x.F0());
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

    @Override // fwb
    public final void updateColors() {
        pa7 pa7Var;
        try {
            RadialProgress2 radialProgress2 = this.I;
            if (radialProgress2 == null || (pa7Var = this.x) == null || this.b == 0) {
                return;
            }
            radialProgress2.l(nwb.w0(pa7Var.P3() ? nwb.Ec : nwb.Ze, this.L));
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // us3
    public final void m(long j, long j2) {
    }
}
