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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class j30 extends FrameLayout implements qr3, tqb {
    public final int E;
    public final int F;
    public byte G;
    public int H;
    public final RadialProgress2 I;
    public final int J;
    public final SpannableStringBuilder K;
    public final wqb L;
    public boolean a;
    public byte b;
    public int c;
    public int d;
    public final int e;
    public dn f;
    public StaticLayout h;
    public final int n;
    public dn r;
    public StaticLayout s;
    public final ImageView w;
    public s67 x;
    public boolean y;

    public j30(int i, wqb wqbVar, Activity activity) {
        super(activity);
        this.e = hm.L(9.0f);
        this.n = hm.L(29.0f);
        int i2 = aec.t0;
        this.E = i2;
        setWillNotDraw(false);
        this.L = wqbVar;
        this.J = i;
        ImageView imageView = new ImageView(activity);
        this.w = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_ab_other);
        asb.s(imageView, brb.m6, wqbVar, PorterDuff.Mode.SRC_IN);
        int i3 = brb.i6;
        byte b = 1;
        hg0 f0 = brb.f0(brb.v0(i3, wqbVar), 1, -1);
        wrb M = asb.M(i3);
        imageView.setBackground(f0);
        asb.j(imageView, f0, null, M, wqbVar);
        addView(imageView, dve.d(42, 42.0f, (nd6.a0 ? 3 : 5) | 16, 5.0f, 0.0f, 5.0f, 0.0f));
        imageView.setOnClickListener(new x10(b));
        RadialProgress2 radialProgress2 = new RadialProgress2(this, wqbVar);
        this.I = radialProgress2;
        radialProgress2.g(brb.Ze, brb.af, brb.ld, brb.md);
        this.F = sr3.q(i2).k();
        setFocusable(true);
        if (i == 1) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.K = spannableStringBuilder;
            spannableStringBuilder.setSpan(new uq3(), 0, 1, 0);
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

    @Override // qr3
    public final void A(boolean z) {
        b(true, z);
    }

    @Override // qr3
    public final void N(String str) {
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
                ad4.G(i).X(this.x.F0(), this.x, 1, 0);
            }
            MediaController z2 = MediaController.z();
            s67 s67Var = this.x;
            int indexOf = z2.S0.indexOf(s67Var);
            if (indexOf == -1) {
                z = z2.V(s67Var);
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
            ad4.G(i).X(this.x.F0(), this.x, 1, 0);
            this.G = (byte) 4;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
            return;
        }
        if (b == 4) {
            ad4.G(i).f(this.x.F0());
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
            ad4.G(i);
            file = ad4.I(this.x.F0());
        }
        if (TextUtils.isEmpty(S0)) {
            return;
        }
        if (file.exists() && file.length() == 0) {
            file.delete();
        }
        boolean exists = file.exists();
        if (!rha.x0 || ((int) s67.B0(this.x.k)) == 0) {
            this.H = -1;
        } else {
            this.b = exists ? (byte) 1 : (byte) 2;
            exists = true;
        }
        byte b = this.b;
        RadialProgress2 radialProgress2 = this.I;
        if (b == 0) {
            if (exists) {
                sr3.q(i).v(this);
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
            sr3.q(i).a(S0, null, this);
            if (ad4.G(i).S(S0)) {
                this.G = (byte) 4;
                Float s = dp5.z().s(S0);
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
        radialProgress2.l(brb.v0(this.x.O3() ? brb.Ec : brb.Ze, this.L));
        boolean H2 = MediaController.z().H(this.x);
        if (!H2 || (H2 && MediaController.z().G())) {
            this.G = (byte) 0;
        } else {
            this.G = (byte) 1;
        }
        radialProgress2.setIcon(getIconForCurrentState(), z, z2);
        if (this.b == 1) {
            sr3.q(i).v(this);
            this.H = -1;
            radialProgress2.k(getMiniIconForCurrentState(), z, z2);
            return;
        }
        sr3.q(i).a(S0, this.x, this);
        if (!ad4.G(i).S(S0)) {
            this.H = 0;
            radialProgress2.k(getMiniIconForCurrentState(), z, z2);
            return;
        }
        this.H = 1;
        radialProgress2.k(getMiniIconForCurrentState(), z, z2);
        Float s2 = dp5.z().s(S0);
        if (s2 != null) {
            radialProgress2.o(z2, s2.floatValue());
        } else {
            radialProgress2.o(z2, 0.0f);
        }
    }

    public s67 getMessageObject() {
        return this.x;
    }

    @Override // qr3
    public int getObserverTag() {
        return this.F;
    }

    @Override // qr3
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
        this.f = hn.update(0, this, this.f, this.h);
        this.r = hn.update(0, this, this.r, this.s);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.I.f();
        sr3.q(this.E).v(this);
        hn.release(this, this.f);
        hn.release(this, this.r);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint U0;
        StaticLayout staticLayout = this.h;
        int i = 0;
        ImageView imageView = this.w;
        if (staticLayout != null) {
            canvas.save();
            canvas.translate(hm.L(nd6.a0 ? 16.0f : hm.C) + ((nd6.a0 && imageView.getVisibility() == 0) ? hm.L(32.0f) : 0), this.e);
            this.h.draw(canvas);
            hn.drawAnimatedEmojis(canvas, this.h, this.f, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
        }
        StaticLayout staticLayout2 = this.s;
        wqb wqbVar = this.L;
        if (staticLayout2 != null) {
            brb.g3.setColor(brb.v0(brb.z6, wqbVar));
            canvas.save();
            int L = hm.L(nd6.a0 ? 16.0f : hm.C);
            if (nd6.a0 && imageView.getVisibility() == 0) {
                i = hm.L(32.0f);
            }
            canvas.translate(L + i, this.n);
            this.s.draw(canvas);
            hn.drawAnimatedEmojis(canvas, this.s, this.r, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
        }
        int v0 = brb.v0(brb.Zd, wqbVar);
        RadialProgress2 radialProgress2 = this.I;
        radialProgress2.d = v0;
        radialProgress2.draw(canvas);
        super.onDraw(canvas);
        if (!this.y || (U0 = brb.U0("paintDivider", wqbVar)) == null) {
            return;
        }
        if (nd6.a0) {
            canvas.drawRect(0.0f, getHeight() - 1, getWidth() - hm.L(hm.C), getHeight(), U0);
        } else {
            canvas.drawRect(hm.L(hm.C), getHeight() - 1, getWidth(), getHeight(), U0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.x.I3()) {
            accessibilityNodeInfo.setText(nd6.a0("AccDescrMusicInfo", null, 2131754827, this.x.w1(true), this.x.y1(true)));
            return;
        }
        accessibilityNodeInfo.setText(((Object) this.h.getText()) + ", " + ((Object) this.s.getText()));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        wqb wqbVar = this.L;
        this.s = null;
        this.h = null;
        int size = (View.MeasureSpec.getSize(i) - hm.L(hm.C)) - hm.L(48.0f);
        try {
            CharSequence ellipsize = TextUtils.ellipsize(this.x.y1(true).replace('\n', ' '), brb.f3, Math.min((int) Math.ceil(brb.f3.measureText(r0)), size), TextUtils.TruncateAt.END);
            CharSequence v1 = hm.v1(ellipsize, this.x.a2, wqbVar);
            StaticLayout staticLayout = new StaticLayout(v1 == null ? ellipsize : v1, brb.f3, size + hm.L(4.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.h = staticLayout;
            this.f = hn.update(0, this, this.f, staticLayout);
        } catch (Exception e) {
            fd4.g(e, true);
        }
        try {
            CharSequence replace = this.x.w1(true).replace('\n', ' ');
            if (this.J == 1) {
                replace = new SpannableStringBuilder(replace).append(' ').append((CharSequence) this.K).append(' ').append(fi4.c(this.x, true, 2, null));
            }
            CharSequence ellipsize2 = TextUtils.ellipsize(replace, brb.g3, size, TextUtils.TruncateAt.END);
            CharSequence v12 = hm.v1(ellipsize2, this.x.a2, wqbVar);
            StaticLayout staticLayout2 = new StaticLayout(v12 == null ? ellipsize2 : v12, brb.g3, size + hm.L(4.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.s = staticLayout2;
            this.r = hn.update(0, this, this.r, staticLayout2);
        } catch (Exception e2) {
            fd4.g(e2, true);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(56.0f), TLObject.FLAG_30));
        int x = nd6.a0 ? ow6.x(8.0f, View.MeasureSpec.getSize(i), hm.L(52.0f)) : hm.L(8.0f);
        int L = hm.L(4.0f) + x;
        this.c = L;
        int L2 = hm.L(6.0f);
        this.d = L2;
        this.I.p(L, L2, hm.L(48.0f) + x, hm.L(50.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00dd A[RETURN] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int L;
        int L2;
        int i;
        if (this.x == null) {
            return super.onTouchEvent(motionEvent);
        }
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int L3 = hm.L(36.0f);
        boolean z = true;
        boolean z2 = this.H >= 0 && x >= (L2 = this.c + (L = hm.L(27.0f))) && x <= L2 + L3 && y >= (i = this.d + L) && y <= i + L3;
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
                    ad4.G(i3).X(this.x.F0(), this.x, 3, 0);
                    radialProgress2.k(getMiniIconForCurrentState(), false, true);
                    invalidate();
                } else if (i2 == 1) {
                    if (MediaController.z().H(this.x)) {
                        MediaController.z().m(true, true, false, false);
                    }
                    this.H = 0;
                    ad4.G(i3).f(this.x.F0());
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

    @Override // tqb
    public final void updateColors() {
        s67 s67Var;
        try {
            RadialProgress2 radialProgress2 = this.I;
            if (radialProgress2 == null || (s67Var = this.x) == null || this.b == 0) {
                return;
            }
            radialProgress2.l(brb.v0(s67Var.O3() ? brb.Ec : brb.Ze, this.L));
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // qr3
    public final void l(long j, long j2) {
    }
}
