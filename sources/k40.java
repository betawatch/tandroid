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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class k40 extends FrameLayout implements zt3, rle {
    public final int H;
    public final int I;
    public byte J;
    public int K;
    public final RadialProgress2 L;
    public final int M;
    public final SpannableStringBuilder N;
    public final ule O;
    public boolean a;
    public byte b;
    public int c;
    public int d;
    public final int e;
    public jn f;
    public StaticLayout h;
    public final int n;
    public jn r;
    public StaticLayout s;
    public final ImageView w;
    public dc7 x;
    public boolean y;

    public k40(int i, ule uleVar, Activity activity) {
        super(activity);
        this.e = nm.M(9.0f);
        this.n = nm.M(29.0f);
        int i2 = t9f.w0;
        this.H = i2;
        setWillNotDraw(false);
        this.O = uleVar;
        this.M = i;
        ImageView imageView = new ImageView(activity);
        this.w = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_ab_other);
        ane.s(imageView, yle.g6, uleVar, PorterDuff.Mode.SRC_IN);
        int i3 = yle.c6;
        byte b = 1;
        qw9 d0 = yle.d0(yle.u0(i3, uleVar), 1, -1);
        wme M = ane.M(i3);
        imageView.setBackground(d0);
        ane.j(imageView, d0, null, M, uleVar);
        addView(imageView, euh.d(42, 42.0f, (fj6.a0 ? 3 : 5) | 16, 5.0f, 0.0f, 5.0f, 0.0f));
        imageView.setOnClickListener(new z20(b));
        RadialProgress2 radialProgress2 = new RadialProgress2(this, uleVar);
        this.L = radialProgress2;
        radialProgress2.f(yle.Te, yle.Ue, yle.fd, yle.gd);
        this.I = bu3.q(i2).k();
        setFocusable(true);
        if (i == 1) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.N = spannableStringBuilder;
            spannableStringBuilder.setSpan(new dt3(), 0, 1, 0);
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

    @Override // zt3
    public final void H(boolean z) {
        b(true, z);
    }

    @Override // zt3
    public final void T(String str) {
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
                pg4.I(i).a0(this.x.I0(), this.x, 1, 0);
            }
            MediaController x = MediaController.x();
            dc7 dc7Var = this.x;
            int indexOf = x.V0.indexOf(dc7Var);
            if (indexOf == -1) {
                z = x.Q(dc7Var);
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
            pg4.I(i).a0(this.x.I0(), this.x, 1, 0);
            this.J = (byte) 4;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
            return;
        }
        if (b == 4) {
            pg4.I(i).g(this.x.I0());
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
        String W0 = this.x.W0();
        if (!TextUtils.isEmpty(this.x.k.attachPath)) {
            file = new File(this.x.k.attachPath);
        }
        file = null;
        int i = this.H;
        if (file == null) {
            pg4.I(i);
            file = pg4.L(this.x.I0());
        }
        if (TextUtils.isEmpty(W0)) {
            return;
        }
        if (file.exists() && file.length() == 0) {
            file.delete();
        }
        boolean exists = file.exists();
        if (!apa.v0 || ((int) dc7.E0(this.x.k)) == 0) {
            this.K = -1;
        } else {
            this.b = exists ? (byte) 1 : (byte) 2;
            exists = true;
        }
        byte b = this.b;
        RadialProgress2 radialProgress2 = this.L;
        if (b == 0) {
            if (exists) {
                bu3.q(i).v(this);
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
            bu3.q(i).a(W0, null, this);
            if (pg4.I(i).V(W0)) {
                this.J = (byte) 4;
                Float s = zt5.z().s(W0);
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
        radialProgress2.k(yle.u0(this.x.c4() ? yle.yc : yle.Te, this.O));
        boolean H2 = MediaController.x().H(this.x);
        if (!H2 || (H2 && MediaController.x().G())) {
            this.J = (byte) 0;
        } else {
            this.J = (byte) 1;
        }
        radialProgress2.setIcon(getIconForCurrentState(), z, z2);
        if (this.b == 1) {
            bu3.q(i).v(this);
            this.K = -1;
            radialProgress2.j(getMiniIconForCurrentState(), z, z2);
            return;
        }
        bu3.q(i).a(W0, this.x, this);
        if (!pg4.I(i).V(W0)) {
            this.K = 0;
            radialProgress2.j(getMiniIconForCurrentState(), z, z2);
            return;
        }
        this.K = 1;
        radialProgress2.j(getMiniIconForCurrentState(), z, z2);
        Float s2 = zt5.z().s(W0);
        if (s2 != null) {
            radialProgress2.n(z2, s2.floatValue());
        } else {
            radialProgress2.n(z2, 0.0f);
        }
    }

    public dc7 getMessageObject() {
        return this.x;
    }

    @Override // zt3
    public int getObserverTag() {
        return this.I;
    }

    @Override // zt3
    public final void j(long j, long j2) {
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
        this.f = nn.update(0, this, this.f, this.h);
        this.r = nn.update(0, this, this.r, this.s);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.L.e();
        bu3.q(this.H).v(this);
        nn.release(this, this.f);
        nn.release(this, this.r);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint V0;
        StaticLayout staticLayout = this.h;
        int i = 0;
        ImageView imageView = this.w;
        if (staticLayout != null) {
            canvas.save();
            canvas.translate(nm.M(fj6.a0 ? 16.0f : nm.C) + ((fj6.a0 && imageView.getVisibility() == 0) ? nm.M(32.0f) : 0), this.e);
            this.h.draw(canvas);
            nn.drawAnimatedEmojis(canvas, this.h, this.f, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
        }
        StaticLayout staticLayout2 = this.s;
        ule uleVar = this.O;
        if (staticLayout2 != null) {
            yle.a3.setColor(yle.u0(yle.t6, uleVar));
            canvas.save();
            int M = nm.M(fj6.a0 ? 16.0f : nm.C);
            if (fj6.a0 && imageView.getVisibility() == 0) {
                i = nm.M(32.0f);
            }
            canvas.translate(M + i, this.n);
            this.s.draw(canvas);
            nn.drawAnimatedEmojis(canvas, this.s, this.r, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
        }
        int u0 = yle.u0(yle.Td, uleVar);
        RadialProgress2 radialProgress2 = this.L;
        radialProgress2.d = u0;
        radialProgress2.draw(canvas);
        super.onDraw(canvas);
        if (!this.y || (V0 = yle.V0(uleVar)) == null) {
            return;
        }
        if (fj6.a0) {
            canvas.drawRect(0.0f, getHeight() - 1, getWidth() - nm.M(nm.C), getHeight(), V0);
        } else {
            canvas.drawRect(nm.M(nm.C), getHeight() - 1, getWidth(), getHeight(), V0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.x.W3()) {
            accessibilityNodeInfo.setText(fj6.a0("AccDescrMusicInfo", null, 2131754827, this.x.B1(true), this.x.D1(true)));
            return;
        }
        accessibilityNodeInfo.setText(((Object) this.h.getText()) + ", " + ((Object) this.s.getText()));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ule uleVar = this.O;
        this.s = null;
        this.h = null;
        int size = (View.MeasureSpec.getSize(i) - nm.M(nm.C)) - nm.M(48.0f);
        try {
            CharSequence ellipsize = TextUtils.ellipsize(this.x.D1(true).replace('\n', ' '), yle.Z2, Math.min((int) Math.ceil(yle.Z2.measureText(r0)), size), TextUtils.TruncateAt.END);
            CharSequence z1 = nm.z1(ellipsize, this.x.b2, uleVar);
            StaticLayout staticLayout = new StaticLayout(z1 == null ? ellipsize : z1, yle.Z2, size + nm.M(4.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.h = staticLayout;
            this.f = nn.update(0, this, this.f, staticLayout);
        } catch (Exception e) {
            ug4.g(e, true);
        }
        try {
            CharSequence replace = this.x.B1(true).replace('\n', ' ');
            if (this.M == 1) {
                replace = new SpannableStringBuilder(replace).append(' ').append((CharSequence) this.N).append(' ').append(vl4.c(this.x, true, 2, null));
            }
            CharSequence ellipsize2 = TextUtils.ellipsize(replace, yle.a3, size, TextUtils.TruncateAt.END);
            CharSequence z12 = nm.z1(ellipsize2, this.x.b2, uleVar);
            StaticLayout staticLayout2 = new StaticLayout(z12 == null ? ellipsize2 : z12, yle.a3, size + nm.M(4.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.s = staticLayout2;
            this.r = nn.update(0, this, this.r, staticLayout2);
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(56.0f), TLObject.FLAG_30));
        int A = fj6.a0 ? zt6.A(8.0f, View.MeasureSpec.getSize(i), nm.M(52.0f)) : nm.M(8.0f);
        int M = nm.M(4.0f) + A;
        this.c = M;
        int M2 = nm.M(6.0f);
        this.d = M2;
        this.L.o(M, M2, nm.M(48.0f) + A, nm.M(50.0f));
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
        int M3 = nm.M(36.0f);
        boolean z = true;
        boolean z2 = this.K >= 0 && x >= (M2 = this.c + (M = nm.M(27.0f))) && x <= M2 + M3 && y >= (i = this.d + M) && y <= i + M3;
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
                    pg4.I(i3).a0(this.x.I0(), this.x, 3, 0);
                    radialProgress2.j(getMiniIconForCurrentState(), false, true);
                    invalidate();
                } else if (i2 == 1) {
                    if (MediaController.x().H(this.x)) {
                        MediaController.x().l(true, true, false, false);
                    }
                    this.K = 0;
                    pg4.I(i3).g(this.x.I0());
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

    @Override // rle
    public final void updateColors() {
        dc7 dc7Var;
        try {
            RadialProgress2 radialProgress2 = this.L;
            if (radialProgress2 == null || (dc7Var = this.x) == null || this.b == 0) {
                return;
            }
            radialProgress2.k(yle.u0(dc7Var.c4() ? yle.yc : yle.Te, this.O));
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // zt3
    public final void n(long j, long j2) {
    }
}
