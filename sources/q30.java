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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class q30 extends FrameLayout implements jt3, zxb {
    public final int E;
    public final int F;
    public byte G;
    public int H;
    public final RadialProgress2 I;
    public final int J;
    public final SpannableStringBuilder K;
    public final cyb L;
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
    public db7 x;
    public boolean y;

    public q30(int i, cyb cybVar, Activity activity) {
        super(activity);
        this.e = bm.M(9.0f);
        this.n = bm.M(29.0f);
        int i2 = ilc.t0;
        this.E = i2;
        setWillNotDraw(false);
        this.L = cybVar;
        this.J = i;
        ImageView imageView = new ImageView(activity);
        this.w = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_ab_other);
        izb.s(imageView, gyb.g6, cybVar, PorterDuff.Mode.SRC_IN);
        int i3 = gyb.c6;
        byte b = 1;
        zv9 c0 = gyb.c0(gyb.u0(i3, cybVar), 1, -1);
        ezb M = izb.M(i3);
        imageView.setBackground(c0);
        izb.j(imageView, c0, null, M, cybVar);
        addView(imageView, l3f.d(42, 42.0f, (ki6.a0 ? 3 : 5) | 16, 5.0f, 0.0f, 5.0f, 0.0f));
        imageView.setOnClickListener(new f20(b));
        RadialProgress2 radialProgress2 = new RadialProgress2(this, cybVar);
        this.I = radialProgress2;
        radialProgress2.f(gyb.Te, gyb.Ue, gyb.fd, gyb.gd);
        this.F = lt3.q(i2).k();
        setFocusable(true);
        if (i == 1) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.K = spannableStringBuilder;
            spannableStringBuilder.setSpan(new ns3(), 0, 1, 0);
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

    @Override // jt3
    public final void C(boolean z) {
        b(true, z);
    }

    @Override // jt3
    public final void O(String str) {
        this.I.n(true, 1.0f);
        b(false, true);
    }

    public final void a() {
        boolean z;
        byte b = this.G;
        int i = this.E;
        RadialProgress2 radialProgress2 = this.I;
        if (b == 0) {
            if (this.H == 0) {
                xf4.H(i).Z(this.x.F0(), this.x, 1, 0);
            }
            MediaController y = MediaController.y();
            db7 db7Var = this.x;
            int indexOf = y.S0.indexOf(db7Var);
            if (indexOf == -1) {
                z = y.Q(db7Var);
            } else {
                y.R(indexOf);
                z = true;
            }
            if (z) {
                if (this.b == 2 && this.H != 1) {
                    this.H = 1;
                    radialProgress2.n(false, 0.0f);
                    radialProgress2.j(getMiniIconForCurrentState(), false, true);
                }
                this.G = (byte) 1;
                radialProgress2.setIcon(getIconForCurrentState(), false, true);
                invalidate();
                return;
            }
            return;
        }
        if (b == 1) {
            if (MediaController.y().P(this.x, true)) {
                this.G = (byte) 0;
                radialProgress2.setIcon(getIconForCurrentState(), false, true);
                invalidate();
                return;
            }
            return;
        }
        if (b == 2) {
            radialProgress2.n(false, 0.0f);
            xf4.H(i).Z(this.x.F0(), this.x, 1, 0);
            this.G = (byte) 4;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
            return;
        }
        if (b == 4) {
            xf4.H(i).g(this.x.F0());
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
            xf4.H(i);
            file = xf4.K(this.x.F0());
        }
        if (TextUtils.isEmpty(T0)) {
            return;
        }
        if (file.exists() && file.length() == 0) {
            file.delete();
        }
        boolean exists = file.exists();
        if (!joa.w0 || ((int) db7.B0(this.x.k)) == 0) {
            this.H = -1;
        } else {
            this.b = exists ? (byte) 1 : (byte) 2;
            exists = true;
        }
        byte b = this.b;
        RadialProgress2 radialProgress2 = this.I;
        if (b == 0) {
            if (exists) {
                lt3.q(i).v(this);
                boolean H = MediaController.y().H(this.x);
                if (!H || (H && MediaController.y().G())) {
                    this.G = (byte) 0;
                } else {
                    this.G = (byte) 1;
                }
                radialProgress2.n(z2, 1.0f);
                radialProgress2.setIcon(getIconForCurrentState(), z, z2);
                invalidate();
                return;
            }
            lt3.q(i).a(T0, null, this);
            if (xf4.H(i).U(T0)) {
                this.G = (byte) 4;
                Float s = ut5.z().s(T0);
                if (s != null) {
                    radialProgress2.n(z2, s.floatValue());
                } else {
                    radialProgress2.n(z2, 0.0f);
                }
                radialProgress2.setIcon(getIconForCurrentState(), z, z2);
            } else {
                this.G = (byte) 2;
                radialProgress2.setIcon(getIconForCurrentState(), z, z2);
            }
            invalidate();
            return;
        }
        radialProgress2.k(gyb.u0(this.x.Q3() ? gyb.yc : gyb.Te, this.L));
        boolean H2 = MediaController.y().H(this.x);
        if (!H2 || (H2 && MediaController.y().G())) {
            this.G = (byte) 0;
        } else {
            this.G = (byte) 1;
        }
        radialProgress2.setIcon(getIconForCurrentState(), z, z2);
        if (this.b == 1) {
            lt3.q(i).v(this);
            this.H = -1;
            radialProgress2.j(getMiniIconForCurrentState(), z, z2);
            return;
        }
        lt3.q(i).a(T0, this.x, this);
        if (!xf4.H(i).U(T0)) {
            this.H = 0;
            radialProgress2.j(getMiniIconForCurrentState(), z, z2);
            return;
        }
        this.H = 1;
        radialProgress2.j(getMiniIconForCurrentState(), z, z2);
        Float s2 = ut5.z().s(T0);
        if (s2 != null) {
            radialProgress2.n(z2, s2.floatValue());
        } else {
            radialProgress2.n(z2, 0.0f);
        }
    }

    public db7 getMessageObject() {
        return this.x;
    }

    @Override // jt3
    public int getObserverTag() {
        return this.F;
    }

    @Override // jt3
    public final void i(long j, long j2) {
        this.I.n(true, Math.min(1.0f, j / j2));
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
        this.I.d();
        this.f = bn.update(0, this, this.f, this.h);
        this.r = bn.update(0, this, this.r, this.s);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.I.e();
        lt3.q(this.E).v(this);
        bn.release(this, this.f);
        bn.release(this, this.r);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint T0;
        StaticLayout staticLayout = this.h;
        int i = 0;
        ImageView imageView = this.w;
        if (staticLayout != null) {
            canvas.save();
            canvas.translate(bm.M(ki6.a0 ? 16.0f : bm.C) + ((ki6.a0 && imageView.getVisibility() == 0) ? bm.M(32.0f) : 0), this.e);
            this.h.draw(canvas);
            bn.drawAnimatedEmojis(canvas, this.h, this.f, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
        }
        StaticLayout staticLayout2 = this.s;
        cyb cybVar = this.L;
        if (staticLayout2 != null) {
            gyb.a3.setColor(gyb.u0(gyb.t6, cybVar));
            canvas.save();
            int M = bm.M(ki6.a0 ? 16.0f : bm.C);
            if (ki6.a0 && imageView.getVisibility() == 0) {
                i = bm.M(32.0f);
            }
            canvas.translate(M + i, this.n);
            this.s.draw(canvas);
            bn.drawAnimatedEmojis(canvas, this.s, this.r, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
        }
        int u0 = gyb.u0(gyb.Td, cybVar);
        RadialProgress2 radialProgress2 = this.I;
        radialProgress2.d = u0;
        radialProgress2.draw(canvas);
        super.onDraw(canvas);
        if (!this.y || (T0 = gyb.T0(cybVar)) == null) {
            return;
        }
        if (ki6.a0) {
            canvas.drawRect(0.0f, getHeight() - 1, getWidth() - bm.M(bm.C), getHeight(), T0);
        } else {
            canvas.drawRect(bm.M(bm.C), getHeight() - 1, getWidth(), getHeight(), T0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.x.K3()) {
            accessibilityNodeInfo.setText(ki6.a0("AccDescrMusicInfo", null, 2131754827, this.x.x1(true), this.x.z1(true)));
            return;
        }
        accessibilityNodeInfo.setText(((Object) this.h.getText()) + ", " + ((Object) this.s.getText()));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        cyb cybVar = this.L;
        this.s = null;
        this.h = null;
        int size = (View.MeasureSpec.getSize(i) - bm.M(bm.C)) - bm.M(48.0f);
        try {
            CharSequence ellipsize = TextUtils.ellipsize(this.x.z1(true).replace('\n', ' '), gyb.Z2, Math.min((int) Math.ceil(gyb.Z2.measureText(r0)), size), TextUtils.TruncateAt.END);
            CharSequence y1 = bm.y1(ellipsize, this.x.a2, cybVar);
            StaticLayout staticLayout = new StaticLayout(y1 == null ? ellipsize : y1, gyb.Z2, size + bm.M(4.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.h = staticLayout;
            this.f = bn.update(0, this, this.f, staticLayout);
        } catch (Exception e) {
            cg4.g(e, true);
        }
        try {
            CharSequence replace = this.x.x1(true).replace('\n', ' ');
            if (this.J == 1) {
                replace = new SpannableStringBuilder(replace).append(' ').append((CharSequence) this.K).append(' ').append(zk4.c(this.x, true, 2, null));
            }
            CharSequence ellipsize2 = TextUtils.ellipsize(replace, gyb.a3, size, TextUtils.TruncateAt.END);
            CharSequence y12 = bm.y1(ellipsize2, this.x.a2, cybVar);
            StaticLayout staticLayout2 = new StaticLayout(y12 == null ? ellipsize2 : y12, gyb.a3, size + bm.M(4.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.s = staticLayout2;
            this.r = bn.update(0, this, this.r, staticLayout2);
        } catch (Exception e2) {
            cg4.g(e2, true);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(56.0f), TLObject.FLAG_30));
        int x = ki6.a0 ? g37.x(8.0f, View.MeasureSpec.getSize(i), bm.M(52.0f)) : bm.M(8.0f);
        int M = bm.M(4.0f) + x;
        this.c = M;
        int M2 = bm.M(6.0f);
        this.d = M2;
        this.I.o(M, M2, bm.M(48.0f) + x, bm.M(50.0f));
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
                int i2 = this.H;
                int i3 = this.E;
                if (i2 == 0) {
                    this.H = 1;
                    radialProgress2.n(false, 0.0f);
                    xf4.H(i3).Z(this.x.F0(), this.x, 3, 0);
                    radialProgress2.j(getMiniIconForCurrentState(), false, true);
                    invalidate();
                } else if (i2 == 1) {
                    if (MediaController.y().H(this.x)) {
                        MediaController.y().l(true, true, false, false);
                    }
                    this.H = 0;
                    xf4.H(i3).g(this.x.F0());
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

    @Override // zxb
    public final void updateColors() {
        db7 db7Var;
        try {
            RadialProgress2 radialProgress2 = this.I;
            if (radialProgress2 == null || (db7Var = this.x) == null || this.b == 0) {
                return;
            }
            radialProgress2.k(gyb.u0(db7Var.Q3() ? gyb.yc : gyb.Te, this.L));
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // jt3
    public final void m(long j, long j2) {
    }
}
