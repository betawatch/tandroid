// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class of8 extends FrameLayout {
    public static final Rect f0 = new Rect();
    public boolean E;
    public int F;
    public boolean G;
    public final boolean H;
    public vt6 I;
    public zt6 J;
    public final Paint K;
    public AnimatorSet L;
    public final ewb M;
    public qxa N;
    public pxa O;
    public boolean P;
    public boolean Q;
    public long R;
    public boolean S;
    private Path T;
    public Bitmap U;
    public Float V;
    public float W;
    public final kf8 a;
    public mf8 a0;
    public final u76 b;
    public SpannableString b0;
    public final FrameLayout c;
    public SpannableString c0;
    public final mi2 d;
    public int d0;
    public final ImageView e;
    public boolean e0;
    public final TextView f;
    public final lf8 h;
    public AnimatorSet n;
    public boolean r;
    public boolean s;
    public final w48 w;
    public boolean x;
    public nf8 y;

    public of8(Context context, ewb ewbVar) {
        super(context);
        this.w = new w48(this, (byte) 16);
        this.H = true;
        this.K = new Paint();
        this.T = new Path();
        this.W = 1.0f;
        this.d0 = -1;
        this.M = ewbVar;
        setWillNotDraw(false);
        u76 u76Var = new u76((byte) 8, context, this);
        this.b = u76Var;
        addView(u76Var, b1f.c(80.0f, 80));
        kf8 kf8Var = new kf8(this, context);
        this.a = kf8Var;
        kf8Var.setBlurAllowed(true);
        u76Var.addView(kf8Var, b1f.c(-1.0f, -1));
        lf8 lf8Var = new lf8(context, (byte) 0);
        lf8Var.b = new RectF();
        this.h = lf8Var;
        lf8Var.setWillNotDraw(false);
        lf8Var.setPadding(am.M(5.0f), 0, am.M(5.0f), 0);
        u76Var.addView(lf8Var, b1f.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(R.drawable.play_mini_video);
        lf8Var.addView(imageView, b1f.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextColor(-1);
        textView.setTypeface(am.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        lf8Var.addView(textView, b1f.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        mi2 mi2Var = new mi2(24, ewbVar, context);
        this.d = mi2Var;
        mi2Var.setDrawBackgroundAsArc(7);
        mi2Var.b(jwb.W9, jwb.X9, jwb.V9);
        addView(mi2Var, b1f.d(26, 26.0f, 51, 52.0f, 4.0f, 0.0f, 0.0f));
        mi2Var.setVisibility(0);
        setFocusable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        addView(frameLayout, b1f.d(42, 42.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        this.F = am.M(80.0f);
    }

    public final void a() {
        if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    public final boolean b() {
        return this.d.a.q;
    }

    public final void c(int i, boolean z, boolean z2) {
        this.d.a.f(i, z, z2);
        boolean z3 = false;
        if (this.E) {
            AnimatorSet animatorSet = this.L;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.L = null;
            }
            u76 u76Var = this.b;
            if (z2) {
                this.L = new AnimatorSet();
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(u76Var, (Property<u76, Float>) View.SCALE_X, z ? 0.787f : 1.0f);
                ofFloat.addUpdateListener(new ue6(this, (byte) 12));
                this.L.playTogether(ofFloat, ObjectAnimator.ofFloat(u76Var, (Property<u76, Float>) View.SCALE_Y, z ? 0.787f : 1.0f));
                this.L.setDuration(200L);
                this.L.addListener(new ri4((byte) 20, this, z));
                this.L.start();
            } else {
                u76Var.setScaleX(z ? 0.787f : 1.0f);
                u76Var.setScaleY(z ? 0.787f : 1.0f);
                a();
            }
        }
        vt6 vt6Var = this.I;
        if (vt6Var != null && vt6Var.c() && b()) {
            z3 = true;
        }
        setHighQuality(z3);
    }

    @Override // android.view.View
    public final void clearAnimation() {
        super.clearAnimation();
        AnimatorSet animatorSet = this.L;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.L = null;
            mi2 mi2Var = this.d;
            float f = mi2Var.a.q ? 0.787f : 1.0f;
            u76 u76Var = this.b;
            u76Var.setScaleX(f);
            u76Var.setScaleY(mi2Var.a.q ? 0.787f : 1.0f);
            a();
        }
    }

    public final void d(boolean z, Float f) {
        if (this.P != z) {
            boolean isLaidOut = isLaidOut();
            Bitmap bitmap = this.U;
            kf8 kf8Var = this.a;
            if (isLaidOut) {
                this.U = am.K3(kf8Var);
                if (bitmap != null) {
                    bitmap.recycle();
                }
                this.W = 0.0f;
            } else {
                if (bitmap != null) {
                    bitmap.recycle();
                    this.U = null;
                }
                this.W = 1.0f;
            }
            this.P = z;
            this.V = f;
            kf8Var.setHasBlur(z);
            kf8Var.invalidate();
            if (z) {
                i(z);
            }
        }
    }

    public final void e(vt6 vt6Var, boolean z, boolean z2, boolean z3, boolean z4) {
        mf8 mf8Var;
        ArrayList arrayList;
        boolean z5 = false;
        this.x = false;
        vt6 vt6Var2 = this.I;
        w48 w48Var = this.w;
        if (vt6Var2 != null && vt6Var2 != vt6Var) {
            ArrayList arrayList2 = vt6Var2.a0;
            if (arrayList2 != null) {
                arrayList2.remove(w48Var);
            }
            if (vt6Var2.Z != null && ((arrayList = vt6Var2.a0) == null || arrayList.isEmpty())) {
                vt6.b0.cancelRunnable(vt6Var2.Z);
                vt6Var2.Z = null;
                vt6Var2.X = false;
            }
        }
        this.I = vt6Var;
        this.r = z3;
        this.s = z4;
        if (z4 && ((mf8Var = this.a0) == null || !((n72) ((bf1) mf8Var).b).s)) {
            vt6Var.j(w48Var, false);
        }
        vt6 vt6Var3 = this.I;
        boolean z6 = vt6Var3.b;
        ImageView imageView = this.e;
        TextView textView = this.f;
        lf8 lf8Var = this.h;
        kf8 kf8Var = this.a;
        if (z6 && !vt6Var3.d()) {
            kf8Var.r();
            lf8Var.setVisibility(0);
            imageView.setVisibility(0);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = am.M(13.0f);
            textView.setText(am.h0(this.I.E, false, false));
        } else if (this.I.c() && b()) {
            lf8Var.setVisibility(0);
            imageView.setVisibility(8);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = am.M(0.0f);
            textView.setText(jh6.M0(2131745015, null));
        } else {
            imageView.setVisibility(8);
            lf8Var.setVisibility(4);
        }
        vt6 vt6Var4 = this.I;
        String str = vt6Var4.g;
        if (str != null) {
            kf8Var.p(str, null, jwb.R4);
        } else {
            String str2 = vt6Var4.c;
            if (str2 != null) {
                kf8Var.p(str2, null, jwb.R4);
            } else if (vt6Var4.I == null) {
                kf8Var.setImageDrawable(jwb.R4);
            } else if (!vt6Var4.b || vt6Var4.d()) {
                vt6 vt6Var5 = this.I;
                kf8Var.s(vt6Var5.J, vt6Var5.K, true);
                kf8Var.p("thumb://" + this.I.C + ":" + this.I.I, null, jwb.R4);
            } else {
                kf8Var.p("vthumb://" + this.I.C + ":" + this.I.I, null, jwb.R4);
            }
        }
        boolean z7 = z2 && PhotoViewer.Q0(this.I.I);
        kf8Var.getImageReceiver().v0(!z7, true);
        this.d.setAlpha(z7 ? 0.0f : 1.0f);
        lf8Var.setAlpha(z7 ? 0.0f : 1.0f);
        requestLayout();
        setHasSpoiler(vt6Var.M);
        if (vt6Var.c() && b()) {
            z5 = true;
        }
        setHighQuality(z5);
        g(vt6Var.N, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(zt6 zt6Var) {
        kf8 kf8Var;
        this.x = false;
        this.J = zt6Var;
        this.r = false;
        Drawable drawable = this.H ? jwb.R4 : getResources().getDrawable(R.drawable.nophotos);
        TLRPC.PhotoSize photoSize = zt6Var.M;
        kf8 kf8Var2 = this.a;
        if (photoSize != null) {
            kf8Var2.n(vs5.i(photoSize, zt6Var.K), null, drawable, zt6Var);
        } else {
            TLRPC.PhotoSize photoSize2 = zt6Var.L;
            if (photoSize2 != null) {
                kf8Var2.n(vs5.i(photoSize2, zt6Var.K), "80_80", drawable, zt6Var);
            } else {
                String str = zt6Var.c;
                if (str != null) {
                    kf8Var2.p(str, null, drawable);
                } else {
                    if (TextUtils.isEmpty(zt6Var.D)) {
                        TLRPC.Document document = zt6Var.J;
                        if (document != null) {
                            ca7.K0(document);
                            TLRPC.VideoSize K0 = ca7.K0(zt6Var.J);
                            TLRPC.Document document2 = zt6Var.J;
                            if (K0 != null) {
                                kf8Var2.i(1, -1L, vs5.d(K0, zt6Var.J), vs5.c(gf4.x(document2.thumbs, 90, false, null, false), zt6Var.J), zt6Var, null, "52_52", null);
                                kf8Var = kf8Var2;
                            } else {
                                kf8Var = kf8Var2;
                                kf8Var.n(vs5.c(gf4.x(document2.thumbs, ru7.q5, false, null, false), zt6Var.J), null, drawable, zt6Var);
                            }
                        } else {
                            kf8Var = kf8Var2;
                            kf8Var.setImageDrawable(drawable);
                        }
                        boolean Q0 = PhotoViewer.Q0(zt6Var.g());
                        kf8Var.getImageReceiver().v0(!Q0, true);
                        this.d.setAlpha(!Q0 ? 0.0f : 1.0f);
                        this.h.setAlpha(Q0 ? 0.0f : 1.0f);
                        requestLayout();
                        setHasSpoiler(false);
                        setHighQuality(false);
                        g(0L, false);
                    }
                    vs5 g = vs5.g(zt6Var.D);
                    if (zt6Var.H && zt6Var.D.endsWith("mp4")) {
                        g.p = (byte) 2;
                    }
                    kf8Var2.n(g, null, drawable, zt6Var);
                }
            }
        }
        kf8Var = kf8Var2;
        boolean Q02 = PhotoViewer.Q0(zt6Var.g());
        kf8Var.getImageReceiver().v0(!Q02, true);
        this.d.setAlpha(!Q02 ? 0.0f : 1.0f);
        this.h.setAlpha(Q02 ? 0.0f : 1.0f);
        requestLayout();
        setHasSpoiler(false);
        setHighQuality(false);
        g(0L, false);
    }

    public final void g(long j, boolean z) {
        SpannableStringBuilder spannableStringBuilder;
        if (z == this.S && j == this.R) {
            return;
        }
        this.R = j;
        this.S = z;
        if (j > 0) {
            spannableStringBuilder = new SpannableStringBuilder();
            if (this.b0 == null) {
                this.b0 = new SpannableString("⭐");
                wo2 wo2Var = new wo2(R.drawable.star_small_inner, 0);
                wo2Var.I = 0.7f;
                wo2Var.J = 0.7f;
                SpannableString spannableString = this.b0;
                spannableString.setSpan(wo2Var, 0, spannableString.length(), 33);
            }
            spannableStringBuilder.append((CharSequence) this.b0);
            spannableStringBuilder.append((CharSequence) "\u2009");
            if (z) {
                if (this.c0 == null) {
                    this.c0 = new SpannableString("l");
                    wo2 wo2Var2 = new wo2(R.drawable.msg_mini_lock2, 0);
                    SpannableString spannableString2 = this.c0;
                    spannableString2.setSpan(wo2Var2, 0, spannableString2.length(), 33);
                }
                spannableStringBuilder.append((CharSequence) this.c0);
            } else {
                spannableStringBuilder.append((CharSequence) Long.toString(j));
            }
        } else {
            spannableStringBuilder = null;
        }
        kf8 kf8Var = this.a;
        kf8Var.setBlurredText(spannableStringBuilder);
        kf8Var.invalidate();
        this.b.invalidate();
    }

    public mi2 getCheckBox() {
        return this.d;
    }

    public FrameLayout getCheckFrame() {
        return this.c;
    }

    public int getGridSquareColor() {
        if (!this.E || getVisibility() != 0 || getAlpha() != 1.0f || getScaleX() != 1.0f || getScaleY() != 1.0f || getClipToOutline()) {
            return 0;
        }
        u76 u76Var = this.b;
        if (u76Var.getScaleX() == 1.0f && u76Var.getScaleY() == 1.0f) {
            return 0;
        }
        return vo2.k(jwb.w0(jwb.X9, this.M), this.d0);
    }

    public lf0 getImageView() {
        return this.a;
    }

    public vt6 getPhotoEntry() {
        return this.I;
    }

    public float getScale() {
        return this.b.getScaleX();
    }

    public View getVideoInfoContainer() {
        return this.h;
    }

    public final void h(boolean z) {
        mi2 mi2Var = this.d;
        float alpha = mi2Var.getAlpha();
        if (z) {
            if (alpha == 1.0f) {
                return;
            }
        } else if (alpha == 0.0f) {
            return;
        }
        AnimatorSet animatorSet = this.n;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.n = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.n = animatorSet2;
        animatorSet2.setInterpolator(new DecelerateInterpolator());
        this.n.setDuration(180L);
        AnimatorSet animatorSet3 = this.n;
        float[] fArr = {z ? 1.0f : 0.0f};
        lf8 lf8Var = this.h;
        Property property = View.ALPHA;
        animatorSet3.playTogether(ObjectAnimator.ofFloat(lf8Var, (Property<lf8, Float>) property, fArr), ObjectAnimator.ofFloat(mi2Var, (Property<mi2, Float>) property, z ? 1.0f : 0.0f));
        this.n.addListener(new j48(this, (byte) 7));
        this.n.start();
    }

    public final void i(boolean z) {
        kf8 kf8Var;
        u76 u76Var = this.b;
        if (u76Var == null || (kf8Var = this.a) == null || kf8Var.getMeasuredHeight() <= 0 || kf8Var.getMeasuredWidth() <= 0) {
            return;
        }
        pxa pxaVar = this.O;
        if (z) {
            if (pxaVar == null) {
                this.O = pxa.e(u76Var);
            }
        } else if (pxaVar != null) {
            pxaVar.b(this);
            this.O = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        pxa pxaVar = this.O;
        if (pxaVar != null) {
            if (pxaVar.i) {
                this.O = pxa.e(this);
            } else {
                pxaVar.a(this);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pxa pxaVar = this.O;
        if (pxaVar != null) {
            pxaVar.b(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        vt6 vt6Var;
        zt6 zt6Var;
        if (this.e0) {
            return;
        }
        if (this.d.a.q || this.b.getScaleX() != 1.0f || (((vt6Var = this.I) != null && PhotoViewer.Q0(vt6Var.I)) || ((zt6Var = this.J) != null && PhotoViewer.Q0(zt6Var.g())))) {
            int w0 = jwb.w0(jwb.X9, this.M);
            Paint paint = this.K;
            paint.setColor(w0);
            kf8 kf8Var = this.a;
            canvas.drawRect(0.0f, 0.0f, kf8Var.getMeasuredWidth(), kf8Var.getMeasuredHeight(), paint);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder();
        vt6 vt6Var = this.I;
        if (vt6Var != null && vt6Var.h() && this.I.d()) {
            sb.append(jh6.M0(2131753947, null));
        } else {
            vt6 vt6Var2 = this.I;
            if (vt6Var2 == null || !vt6Var2.b) {
                sb.append(jh6.M0(2131753933, null));
            } else {
                sb.append(jh6.M0(2131753918, null) + ", " + jh6.z(this.I.E));
            }
        }
        if (this.I != null) {
            sb.append(". ");
            sb.append(jh6.D0().y0().format(this.I.D * 1000));
        }
        accessibilityNodeInfo.setText(sb);
        if (this.d.a.q) {
            accessibilityNodeInfo.setSelected(true);
        }
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_open_photo, jh6.M0(2131747475, null)));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.E) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.F, TLObject.FLAG_30), zr8.B(2.0f, this.F, TLObject.FLAG_30));
            return;
        }
        if (this.G) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(am.M(80.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M((this.r ? 0 : 6) + 80), TLObject.FLAG_30));
        } else {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(am.M((this.r ? 0 : 6) + 80), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(80.0f), TLObject.FLAG_30));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0078 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0073  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        FrameLayout frameLayout = this.c;
        Rect rect = f0;
        frameLayout.getHitRect(rect);
        boolean z = true;
        if (motionEvent.getAction() == 0) {
            if (rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                this.x = true;
                invalidate();
                return z ? super.onTouchEvent(motionEvent) : z;
            }
        } else if (this.x) {
            if (motionEvent.getAction() == 1) {
                getParent().requestDisallowInterceptTouchEvent(true);
                this.x = false;
                playSoundEffect(0);
                sendAccessibilityEvent(1);
                this.y.c(this);
                invalidate();
            } else if (motionEvent.getAction() == 3) {
                this.x = false;
                invalidate();
            } else if (motionEvent.getAction() == 2 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                this.x = false;
                invalidate();
            }
        }
        z = false;
        if (z) {
        }
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        if (i == R.id.acc_action_open_photo) {
            View view = (View) getParent();
            view.dispatchTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 0, getLeft(), (getHeight() + getTop()) - 1, 0));
            view.dispatchTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 1, getLeft(), (getHeight() + getTop()) - 1, 0));
        }
        return super.performAccessibilityAction(i, bundle);
    }

    public void setDelegate(nf8 nf8Var) {
        this.y = nf8Var;
    }

    public void setFastScrollDelegate(mf8 mf8Var) {
        this.a0 = mf8Var;
    }

    public void setHasSpoiler(boolean z) {
        d(z, null);
    }

    public void setHighQuality(boolean z) {
        boolean z2 = z && b();
        if (this.Q != z2) {
            this.Q = z2;
            vt6 vt6Var = this.I;
            if (vt6Var != null) {
                boolean z3 = vt6Var.b;
                ImageView imageView = this.e;
                lf8 lf8Var = this.h;
                TextView textView = this.f;
                if (z3 && !vt6Var.d()) {
                    this.a.r();
                    lf8Var.setVisibility(0);
                    imageView.setVisibility(0);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = am.M(13.0f);
                    textView.setText(am.h0(this.I.E, false, false));
                    return;
                }
                if (!this.I.c()) {
                    imageView.setVisibility(8);
                    lf8Var.setVisibility(4);
                } else {
                    lf8Var.setVisibility(0);
                    imageView.setVisibility(8);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = am.M(0.0f);
                    textView.setText(jh6.M0(2131745015, null));
                }
            }
        }
    }

    public void setIsVertical(boolean z) {
        this.G = z;
    }

    public void setItemSize(int i) {
        this.F = i;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        int i2 = this.F;
        layoutParams.height = i2;
        layoutParams.width = i2;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        layoutParams2.gravity = 53;
        layoutParams2.leftMargin = 0;
        mi2 mi2Var = this.d;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) mi2Var.getLayoutParams();
        layoutParams3.gravity = 53;
        layoutParams3.leftMargin = 0;
        int M = am.M(5.0f);
        layoutParams3.topMargin = M;
        layoutParams3.rightMargin = M;
        mi2Var.setDrawBackgroundAsArc(6);
        this.E = true;
    }

    public void setNum(int i) {
        this.d.setNum(i);
    }

    public void setOnCheckClickListener(View.OnClickListener onClickListener) {
        this.c.setOnClickListener(onClickListener);
    }

    public void setSquareFilledByGrid(boolean z) {
        if (this.e0 != z) {
            this.e0 = z;
            invalidate();
            this.a.invalidate();
        }
    }

    public void setUnderColor(int i) {
        if (this.d0 != i) {
            this.d0 = i;
            this.a.invalidate();
        }
    }
}
