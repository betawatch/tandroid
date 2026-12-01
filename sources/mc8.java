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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class mc8 extends FrameLayout {
    public static final Rect f0 = new Rect();
    public boolean E;
    public int F;
    public boolean G;
    public final boolean H;
    public sr6 I;
    public wr6 J;
    public final Paint K;
    public AnimatorSet L;
    public final ysb M;
    public lua N;
    public kua O;
    public boolean P;
    public boolean Q;
    public long R;
    public boolean S;
    private Path T;
    public Bitmap U;
    public Float V;
    public float W;
    public final ic8 a;
    public kc8 a0;
    public final g56 b;
    public SpannableString b0;
    public final FrameLayout c;
    public SpannableString c0;
    public final qh2 d;
    public int d0;
    public final ImageView e;
    public boolean e0;
    public final TextView f;
    public final jc8 h;
    public AnimatorSet n;
    public boolean r;
    public boolean s;
    public final a78 w;
    public boolean x;
    public lc8 y;

    public mc8(Context context, ysb ysbVar) {
        super(context);
        this.w = new a78(this, (byte) 7);
        this.H = true;
        this.K = new Paint();
        this.T = new Path();
        this.W = 1.0f;
        this.d0 = -1;
        this.M = ysbVar;
        setWillNotDraw(false);
        g56 g56Var = new g56((byte) 8, context, this);
        this.b = g56Var;
        addView(g56Var, uxe.c(80.0f, 80));
        ic8 ic8Var = new ic8(this, context);
        this.a = ic8Var;
        ic8Var.setBlurAllowed(true);
        g56Var.addView(ic8Var, uxe.c(-1.0f, -1));
        jc8 jc8Var = new jc8(context, (byte) 0);
        jc8Var.b = new RectF();
        this.h = jc8Var;
        jc8Var.setWillNotDraw(false);
        jc8Var.setPadding(gl.M(5.0f), 0, gl.M(5.0f), 0);
        g56Var.addView(jc8Var, uxe.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(R.drawable.play_mini_video);
        jc8Var.addView(imageView, uxe.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextColor(-1);
        textView.setTypeface(gl.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        jc8Var.addView(textView, uxe.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        qh2 qh2Var = new qh2(24, ysbVar, context);
        this.d = qh2Var;
        qh2Var.setDrawBackgroundAsArc(7);
        qh2Var.b(ctb.W9, ctb.X9, ctb.V9);
        addView(qh2Var, uxe.d(26, 26.0f, 51, 52.0f, 4.0f, 0.0f, 0.0f));
        qh2Var.setVisibility(0);
        setFocusable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        addView(frameLayout, uxe.d(42, 42.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        this.F = gl.M(80.0f);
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
            g56 g56Var = this.b;
            if (z2) {
                this.L = new AnimatorSet();
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(g56Var, (Property<g56, Float>) View.SCALE_X, z ? 0.787f : 1.0f);
                ofFloat.addUpdateListener(new vs7(this, (byte) 6));
                this.L.playTogether(ofFloat, ObjectAnimator.ofFloat(g56Var, (Property<g56, Float>) View.SCALE_Y, z ? 0.787f : 1.0f));
                this.L.setDuration(200L);
                this.L.addListener(new fh4((byte) 20, this, z));
                this.L.start();
            } else {
                g56Var.setScaleX(z ? 0.787f : 1.0f);
                g56Var.setScaleY(z ? 0.787f : 1.0f);
                a();
            }
        }
        sr6 sr6Var = this.I;
        if (sr6Var != null && sr6Var.c() && b()) {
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
            qh2 qh2Var = this.d;
            float f = qh2Var.a.q ? 0.787f : 1.0f;
            g56 g56Var = this.b;
            g56Var.setScaleX(f);
            g56Var.setScaleY(qh2Var.a.q ? 0.787f : 1.0f);
            a();
        }
    }

    public final void d(boolean z, Float f) {
        if (this.P != z) {
            boolean isLaidOut = isLaidOut();
            Bitmap bitmap = this.U;
            ic8 ic8Var = this.a;
            if (isLaidOut) {
                this.U = gl.I3(ic8Var);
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
            ic8Var.setHasBlur(z);
            ic8Var.invalidate();
            if (z) {
                i(z);
            }
        }
    }

    public final void e(sr6 sr6Var, boolean z, boolean z2, boolean z3, boolean z4) {
        kc8 kc8Var;
        ArrayList arrayList;
        boolean z5 = false;
        this.x = false;
        sr6 sr6Var2 = this.I;
        a78 a78Var = this.w;
        if (sr6Var2 != null && sr6Var2 != sr6Var) {
            ArrayList arrayList2 = sr6Var2.a0;
            if (arrayList2 != null) {
                arrayList2.remove(a78Var);
            }
            if (sr6Var2.Z != null && ((arrayList = sr6Var2.a0) == null || arrayList.isEmpty())) {
                sr6.b0.cancelRunnable(sr6Var2.Z);
                sr6Var2.Z = null;
                sr6Var2.X = false;
            }
        }
        this.I = sr6Var;
        this.r = z3;
        this.s = z4;
        if (z4 && ((kc8Var = this.a0) == null || !((u62) ((fe1) kc8Var).b).s)) {
            sr6Var.j(a78Var, false);
        }
        sr6 sr6Var3 = this.I;
        boolean z6 = sr6Var3.b;
        ImageView imageView = this.e;
        TextView textView = this.f;
        jc8 jc8Var = this.h;
        ic8 ic8Var = this.a;
        if (z6 && !sr6Var3.d()) {
            ic8Var.r();
            jc8Var.setVisibility(0);
            imageView.setVisibility(0);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = gl.M(13.0f);
            textView.setText(gl.h0(this.I.E, false, false));
        } else if (this.I.c() && b()) {
            jc8Var.setVisibility(0);
            imageView.setVisibility(8);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = gl.M(0.0f);
            textView.setText(ve6.M0(2131745085, null));
        } else {
            imageView.setVisibility(8);
            jc8Var.setVisibility(4);
        }
        sr6 sr6Var4 = this.I;
        String str = sr6Var4.g;
        if (str != null) {
            ic8Var.p(str, null, ctb.R4);
        } else {
            String str2 = sr6Var4.c;
            if (str2 != null) {
                ic8Var.p(str2, null, ctb.R4);
            } else if (sr6Var4.I == null) {
                ic8Var.setImageDrawable(ctb.R4);
            } else if (!sr6Var4.b || sr6Var4.d()) {
                sr6 sr6Var5 = this.I;
                ic8Var.s(sr6Var5.J, sr6Var5.K, true);
                ic8Var.p("thumb://" + this.I.C + ":" + this.I.I, null, ctb.R4);
            } else {
                ic8Var.p("vthumb://" + this.I.C + ":" + this.I.I, null, ctb.R4);
            }
        }
        boolean z7 = z2 && PhotoViewer.Q0(this.I.I);
        ic8Var.getImageReceiver().v0(!z7, true);
        this.d.setAlpha(z7 ? 0.0f : 1.0f);
        jc8Var.setAlpha(z7 ? 0.0f : 1.0f);
        requestLayout();
        setHasSpoiler(sr6Var.M);
        if (sr6Var.c() && b()) {
            z5 = true;
        }
        setHighQuality(z5);
        g(sr6Var.N, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(wr6 wr6Var) {
        ic8 ic8Var;
        this.x = false;
        this.J = wr6Var;
        this.r = false;
        Drawable drawable = this.H ? ctb.R4 : getResources().getDrawable(R.drawable.nophotos);
        TLRPC.PhotoSize photoSize = wr6Var.M;
        ic8 ic8Var2 = this.a;
        if (photoSize != null) {
            ic8Var2.n(jq5.i(photoSize, wr6Var.K), null, drawable, wr6Var);
        } else {
            TLRPC.PhotoSize photoSize2 = wr6Var.L;
            if (photoSize2 != null) {
                ic8Var2.n(jq5.i(photoSize2, wr6Var.K), "80_80", drawable, wr6Var);
            } else {
                String str = wr6Var.c;
                if (str != null) {
                    ic8Var2.p(str, null, drawable);
                } else {
                    if (TextUtils.isEmpty(wr6Var.D)) {
                        TLRPC.Document document = wr6Var.J;
                        if (document != null) {
                            a87.J0(document);
                            TLRPC.VideoSize J0 = a87.J0(wr6Var.J);
                            TLRPC.Document document2 = wr6Var.J;
                            if (J0 != null) {
                                ic8Var2.i(1, -1L, jq5.d(J0, wr6Var.J), jq5.c(vd4.x(document2.thumbs, 90, false, null, false), wr6Var.J), wr6Var, null, "52_52", null);
                                ic8Var = ic8Var2;
                            } else {
                                ic8Var = ic8Var2;
                                ic8Var.n(jq5.c(vd4.x(document2.thumbs, nr7.q5, false, null, false), wr6Var.J), null, drawable, wr6Var);
                            }
                        } else {
                            ic8Var = ic8Var2;
                            ic8Var.setImageDrawable(drawable);
                        }
                        boolean Q0 = PhotoViewer.Q0(wr6Var.g());
                        ic8Var.getImageReceiver().v0(!Q0, true);
                        this.d.setAlpha(!Q0 ? 0.0f : 1.0f);
                        this.h.setAlpha(Q0 ? 0.0f : 1.0f);
                        requestLayout();
                        setHasSpoiler(false);
                        setHighQuality(false);
                        g(0L, false);
                    }
                    jq5 g = jq5.g(wr6Var.D);
                    if (wr6Var.H && wr6Var.D.endsWith("mp4")) {
                        g.p = (byte) 2;
                    }
                    ic8Var2.n(g, null, drawable, wr6Var);
                }
            }
        }
        ic8Var = ic8Var2;
        boolean Q02 = PhotoViewer.Q0(wr6Var.g());
        ic8Var.getImageReceiver().v0(!Q02, true);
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
                zn2 zn2Var = new zn2(R.drawable.star_small_inner, 0);
                zn2Var.I = 0.7f;
                zn2Var.J = 0.7f;
                SpannableString spannableString = this.b0;
                spannableString.setSpan(zn2Var, 0, spannableString.length(), 33);
            }
            spannableStringBuilder.append((CharSequence) this.b0);
            spannableStringBuilder.append((CharSequence) "\u2009");
            if (z) {
                if (this.c0 == null) {
                    this.c0 = new SpannableString("l");
                    zn2 zn2Var2 = new zn2(R.drawable.msg_mini_lock2, 0);
                    SpannableString spannableString2 = this.c0;
                    spannableString2.setSpan(zn2Var2, 0, spannableString2.length(), 33);
                }
                spannableStringBuilder.append((CharSequence) this.c0);
            } else {
                spannableStringBuilder.append((CharSequence) Long.toString(j));
            }
        } else {
            spannableStringBuilder = null;
        }
        ic8 ic8Var = this.a;
        ic8Var.setBlurredText(spannableStringBuilder);
        ic8Var.invalidate();
        this.b.invalidate();
    }

    public qh2 getCheckBox() {
        return this.d;
    }

    public FrameLayout getCheckFrame() {
        return this.c;
    }

    public int getGridSquareColor() {
        if (!this.E || getVisibility() != 0 || getAlpha() != 1.0f || getScaleX() != 1.0f || getScaleY() != 1.0f || getClipToOutline()) {
            return 0;
        }
        g56 g56Var = this.b;
        if (g56Var.getScaleX() == 1.0f && g56Var.getScaleY() == 1.0f) {
            return 0;
        }
        return yn2.k(ctb.v0(ctb.X9, this.M), this.d0);
    }

    public ne0 getImageView() {
        return this.a;
    }

    public sr6 getPhotoEntry() {
        return this.I;
    }

    public float getScale() {
        return this.b.getScaleX();
    }

    public View getVideoInfoContainer() {
        return this.h;
    }

    public final void h(boolean z) {
        qh2 qh2Var = this.d;
        float alpha = qh2Var.getAlpha();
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
        byte b = 1;
        float[] fArr = {z ? 1.0f : 0.0f};
        jc8 jc8Var = this.h;
        Property property = View.ALPHA;
        animatorSet3.playTogether(ObjectAnimator.ofFloat(jc8Var, (Property<jc8, Float>) property, fArr), ObjectAnimator.ofFloat(qh2Var, (Property<qh2, Float>) property, z ? 1.0f : 0.0f));
        this.n.addListener(new ta8(this, b));
        this.n.start();
    }

    public final void i(boolean z) {
        ic8 ic8Var;
        g56 g56Var = this.b;
        if (g56Var == null || (ic8Var = this.a) == null || ic8Var.getMeasuredHeight() <= 0 || ic8Var.getMeasuredWidth() <= 0) {
            return;
        }
        kua kuaVar = this.O;
        if (z) {
            if (kuaVar == null) {
                this.O = kua.e(g56Var);
            }
        } else if (kuaVar != null) {
            kuaVar.b(this);
            this.O = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kua kuaVar = this.O;
        if (kuaVar != null) {
            if (kuaVar.i) {
                this.O = kua.e(this);
            } else {
                kuaVar.a(this);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        kua kuaVar = this.O;
        if (kuaVar != null) {
            kuaVar.b(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        sr6 sr6Var;
        wr6 wr6Var;
        if (this.e0) {
            return;
        }
        if (this.d.a.q || this.b.getScaleX() != 1.0f || (((sr6Var = this.I) != null && PhotoViewer.Q0(sr6Var.I)) || ((wr6Var = this.J) != null && PhotoViewer.Q0(wr6Var.g())))) {
            int v0 = ctb.v0(ctb.X9, this.M);
            Paint paint = this.K;
            paint.setColor(v0);
            ic8 ic8Var = this.a;
            canvas.drawRect(0.0f, 0.0f, ic8Var.getMeasuredWidth(), ic8Var.getMeasuredHeight(), paint);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder();
        sr6 sr6Var = this.I;
        if (sr6Var != null && sr6Var.h() && this.I.d()) {
            sb.append(ve6.M0(2131753947, null));
        } else {
            sr6 sr6Var2 = this.I;
            if (sr6Var2 == null || !sr6Var2.b) {
                sb.append(ve6.M0(2131753933, null));
            } else {
                sb.append(ve6.M0(2131753918, null) + ", " + ve6.z(this.I.E));
            }
        }
        if (this.I != null) {
            sb.append(". ");
            sb.append(ve6.D0().y0().format(this.I.D * 1000));
        }
        accessibilityNodeInfo.setText(sb);
        if (this.d.a.q) {
            accessibilityNodeInfo.setSelected(true);
        }
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_open_photo, ve6.M0(2131747536, null)));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.E) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.F, TLObject.FLAG_30), yo8.E(2.0f, this.F, TLObject.FLAG_30));
            return;
        }
        if (this.G) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(gl.M(80.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M((this.r ? 0 : 6) + 80), TLObject.FLAG_30));
        } else {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(gl.M((this.r ? 0 : 6) + 80), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(80.0f), TLObject.FLAG_30));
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
                this.y.d(this);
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

    public void setDelegate(lc8 lc8Var) {
        this.y = lc8Var;
    }

    public void setFastScrollDelegate(kc8 kc8Var) {
        this.a0 = kc8Var;
    }

    public void setHasSpoiler(boolean z) {
        d(z, null);
    }

    public void setHighQuality(boolean z) {
        boolean z2 = z && b();
        if (this.Q != z2) {
            this.Q = z2;
            sr6 sr6Var = this.I;
            if (sr6Var != null) {
                boolean z3 = sr6Var.b;
                ImageView imageView = this.e;
                jc8 jc8Var = this.h;
                TextView textView = this.f;
                if (z3 && !sr6Var.d()) {
                    this.a.r();
                    jc8Var.setVisibility(0);
                    imageView.setVisibility(0);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = gl.M(13.0f);
                    textView.setText(gl.h0(this.I.E, false, false));
                    return;
                }
                if (!this.I.c()) {
                    imageView.setVisibility(8);
                    jc8Var.setVisibility(4);
                } else {
                    jc8Var.setVisibility(0);
                    imageView.setVisibility(8);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = gl.M(0.0f);
                    textView.setText(ve6.M0(2131745085, null));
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
        qh2 qh2Var = this.d;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) qh2Var.getLayoutParams();
        layoutParams3.gravity = 53;
        layoutParams3.leftMargin = 0;
        int M = gl.M(5.0f);
        layoutParams3.topMargin = M;
        layoutParams3.rightMargin = M;
        qh2Var.setDrawBackgroundAsArc(6);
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
