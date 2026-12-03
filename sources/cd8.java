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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class cd8 extends FrameLayout {
    public static final Rect f0 = new Rect();
    public boolean E;
    public int F;
    public boolean G;
    public final boolean H;
    public ks6 I;
    public os6 J;
    public final Paint K;
    public AnimatorSet L;
    public final rtb M;
    public eva N;
    public dva O;
    public boolean P;
    public boolean Q;
    public long R;
    public boolean S;
    private Path T;
    public Bitmap U;
    public Float V;
    public float W;
    public final yc8 a;
    public ad8 a0;
    public final z56 b;
    public SpannableString b0;
    public final FrameLayout c;
    public SpannableString c0;
    public final di2 d;
    public int d0;
    public final ImageView e;
    public boolean e0;
    public final TextView f;
    public final zc8 h;
    public AnimatorSet n;
    public boolean r;
    public boolean s;
    public final u58 w;
    public boolean x;
    public bd8 y;

    public cd8(Context context, rtb rtbVar) {
        super(context);
        this.w = new u58(this, (byte) 9);
        this.H = true;
        this.K = new Paint();
        this.T = new Path();
        this.W = 1.0f;
        this.d0 = -1;
        this.M = rtbVar;
        setWillNotDraw(false);
        z56 z56Var = new z56((byte) 8, context, this);
        this.b = z56Var;
        addView(z56Var, sye.c(80.0f, 80));
        yc8 yc8Var = new yc8(this, context);
        this.a = yc8Var;
        yc8Var.setBlurAllowed(true);
        z56Var.addView(yc8Var, sye.c(-1.0f, -1));
        zc8 zc8Var = new zc8(context, (byte) 0);
        zc8Var.b = new RectF();
        this.h = zc8Var;
        zc8Var.setWillNotDraw(false);
        zc8Var.setPadding(ol.M(5.0f), 0, ol.M(5.0f), 0);
        z56Var.addView(zc8Var, sye.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(R.drawable.play_mini_video);
        zc8Var.addView(imageView, sye.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextColor(-1);
        textView.setTypeface(ol.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        zc8Var.addView(textView, sye.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        di2 di2Var = new di2(24, rtbVar, context);
        this.d = di2Var;
        di2Var.setDrawBackgroundAsArc(7);
        di2Var.b(wtb.W9, wtb.X9, wtb.V9);
        addView(di2Var, sye.d(26, 26.0f, 51, 52.0f, 4.0f, 0.0f, 0.0f));
        di2Var.setVisibility(0);
        setFocusable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        addView(frameLayout, sye.d(42, 42.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        this.F = ol.M(80.0f);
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
            z56 z56Var = this.b;
            if (z2) {
                this.L = new AnimatorSet();
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(z56Var, (Property<z56, Float>) View.SCALE_X, z ? 0.787f : 1.0f);
                ofFloat.addUpdateListener(new lt7(this, (byte) 6));
                this.L.playTogether(ofFloat, ObjectAnimator.ofFloat(z56Var, (Property<z56, Float>) View.SCALE_Y, z ? 0.787f : 1.0f));
                this.L.setDuration(200L);
                this.L.addListener(new zh4((byte) 20, this, z));
                this.L.start();
            } else {
                z56Var.setScaleX(z ? 0.787f : 1.0f);
                z56Var.setScaleY(z ? 0.787f : 1.0f);
                a();
            }
        }
        ks6 ks6Var = this.I;
        if (ks6Var != null && ks6Var.c() && b()) {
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
            di2 di2Var = this.d;
            float f = di2Var.a.q ? 0.787f : 1.0f;
            z56 z56Var = this.b;
            z56Var.setScaleX(f);
            z56Var.setScaleY(di2Var.a.q ? 0.787f : 1.0f);
            a();
        }
    }

    public final void d(boolean z, Float f) {
        if (this.P != z) {
            boolean isLaidOut = isLaidOut();
            Bitmap bitmap = this.U;
            yc8 yc8Var = this.a;
            if (isLaidOut) {
                this.U = ol.I3(yc8Var);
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
            yc8Var.setHasBlur(z);
            yc8Var.invalidate();
            if (z) {
                i(z);
            }
        }
    }

    public final void e(ks6 ks6Var, boolean z, boolean z2, boolean z3, boolean z4) {
        ad8 ad8Var;
        ArrayList arrayList;
        boolean z5 = false;
        this.x = false;
        ks6 ks6Var2 = this.I;
        u58 u58Var = this.w;
        if (ks6Var2 != null && ks6Var2 != ks6Var) {
            ArrayList arrayList2 = ks6Var2.a0;
            if (arrayList2 != null) {
                arrayList2.remove(u58Var);
            }
            if (ks6Var2.Z != null && ((arrayList = ks6Var2.a0) == null || arrayList.isEmpty())) {
                ks6.b0.cancelRunnable(ks6Var2.Z);
                ks6Var2.Z = null;
                ks6Var2.X = false;
            }
        }
        this.I = ks6Var;
        this.r = z3;
        this.s = z4;
        if (z4 && ((ad8Var = this.a0) == null || !((h72) ((re1) ad8Var).b).s)) {
            ks6Var.j(u58Var, false);
        }
        ks6 ks6Var3 = this.I;
        boolean z6 = ks6Var3.b;
        ImageView imageView = this.e;
        TextView textView = this.f;
        zc8 zc8Var = this.h;
        yc8 yc8Var = this.a;
        if (z6 && !ks6Var3.d()) {
            yc8Var.r();
            zc8Var.setVisibility(0);
            imageView.setVisibility(0);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = ol.M(13.0f);
            textView.setText(ol.h0(this.I.E, false, false));
        } else if (this.I.c() && b()) {
            zc8Var.setVisibility(0);
            imageView.setVisibility(8);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = ol.M(0.0f);
            textView.setText(of6.M0(2131745080, null));
        } else {
            imageView.setVisibility(8);
            zc8Var.setVisibility(4);
        }
        ks6 ks6Var4 = this.I;
        String str = ks6Var4.g;
        if (str != null) {
            yc8Var.p(str, null, wtb.R4);
        } else {
            String str2 = ks6Var4.c;
            if (str2 != null) {
                yc8Var.p(str2, null, wtb.R4);
            } else if (ks6Var4.I == null) {
                yc8Var.setImageDrawable(wtb.R4);
            } else if (!ks6Var4.b || ks6Var4.d()) {
                ks6 ks6Var5 = this.I;
                yc8Var.s(ks6Var5.J, ks6Var5.K, true);
                yc8Var.p("thumb://" + this.I.C + ":" + this.I.I, null, wtb.R4);
            } else {
                yc8Var.p("vthumb://" + this.I.C + ":" + this.I.I, null, wtb.R4);
            }
        }
        boolean z7 = z2 && PhotoViewer.Q0(this.I.I);
        yc8Var.getImageReceiver().v0(!z7, true);
        this.d.setAlpha(z7 ? 0.0f : 1.0f);
        zc8Var.setAlpha(z7 ? 0.0f : 1.0f);
        requestLayout();
        setHasSpoiler(ks6Var.M);
        if (ks6Var.c() && b()) {
            z5 = true;
        }
        setHighQuality(z5);
        g(ks6Var.N, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(os6 os6Var) {
        yc8 yc8Var;
        this.x = false;
        this.J = os6Var;
        this.r = false;
        Drawable drawable = this.H ? wtb.R4 : getResources().getDrawable(R.drawable.nophotos);
        TLRPC.PhotoSize photoSize = os6Var.M;
        yc8 yc8Var2 = this.a;
        if (photoSize != null) {
            yc8Var2.n(cr5.i(photoSize, os6Var.K), null, drawable, os6Var);
        } else {
            TLRPC.PhotoSize photoSize2 = os6Var.L;
            if (photoSize2 != null) {
                yc8Var2.n(cr5.i(photoSize2, os6Var.K), "80_80", drawable, os6Var);
            } else {
                String str = os6Var.c;
                if (str != null) {
                    yc8Var2.p(str, null, drawable);
                } else {
                    if (TextUtils.isEmpty(os6Var.D)) {
                        TLRPC.Document document = os6Var.J;
                        if (document != null) {
                            s87.J0(document);
                            TLRPC.VideoSize J0 = s87.J0(os6Var.J);
                            TLRPC.Document document2 = os6Var.J;
                            if (J0 != null) {
                                yc8Var2.i(1, -1L, cr5.d(J0, os6Var.J), cr5.c(pe4.x(document2.thumbs, 90, false, null, false), os6Var.J), os6Var, null, "52_52", null);
                                yc8Var = yc8Var2;
                            } else {
                                yc8Var = yc8Var2;
                                yc8Var.n(cr5.c(pe4.x(document2.thumbs, ds7.q5, false, null, false), os6Var.J), null, drawable, os6Var);
                            }
                        } else {
                            yc8Var = yc8Var2;
                            yc8Var.setImageDrawable(drawable);
                        }
                        boolean Q0 = PhotoViewer.Q0(os6Var.g());
                        yc8Var.getImageReceiver().v0(!Q0, true);
                        this.d.setAlpha(!Q0 ? 0.0f : 1.0f);
                        this.h.setAlpha(Q0 ? 0.0f : 1.0f);
                        requestLayout();
                        setHasSpoiler(false);
                        setHighQuality(false);
                        g(0L, false);
                    }
                    cr5 g = cr5.g(os6Var.D);
                    if (os6Var.H && os6Var.D.endsWith("mp4")) {
                        g.p = (byte) 2;
                    }
                    yc8Var2.n(g, null, drawable, os6Var);
                }
            }
        }
        yc8Var = yc8Var2;
        boolean Q02 = PhotoViewer.Q0(os6Var.g());
        yc8Var.getImageReceiver().v0(!Q02, true);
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
                mo2 mo2Var = new mo2(R.drawable.star_small_inner, 0);
                mo2Var.I = 0.7f;
                mo2Var.J = 0.7f;
                SpannableString spannableString = this.b0;
                spannableString.setSpan(mo2Var, 0, spannableString.length(), 33);
            }
            spannableStringBuilder.append((CharSequence) this.b0);
            spannableStringBuilder.append((CharSequence) "\u2009");
            if (z) {
                if (this.c0 == null) {
                    this.c0 = new SpannableString("l");
                    mo2 mo2Var2 = new mo2(R.drawable.msg_mini_lock2, 0);
                    SpannableString spannableString2 = this.c0;
                    spannableString2.setSpan(mo2Var2, 0, spannableString2.length(), 33);
                }
                spannableStringBuilder.append((CharSequence) this.c0);
            } else {
                spannableStringBuilder.append((CharSequence) Long.toString(j));
            }
        } else {
            spannableStringBuilder = null;
        }
        yc8 yc8Var = this.a;
        yc8Var.setBlurredText(spannableStringBuilder);
        yc8Var.invalidate();
        this.b.invalidate();
    }

    public di2 getCheckBox() {
        return this.d;
    }

    public FrameLayout getCheckFrame() {
        return this.c;
    }

    public int getGridSquareColor() {
        if (!this.E || getVisibility() != 0 || getAlpha() != 1.0f || getScaleX() != 1.0f || getScaleY() != 1.0f || getClipToOutline()) {
            return 0;
        }
        z56 z56Var = this.b;
        if (z56Var.getScaleX() == 1.0f && z56Var.getScaleY() == 1.0f) {
            return 0;
        }
        return lo2.k(wtb.v0(wtb.X9, this.M), this.d0);
    }

    public af0 getImageView() {
        return this.a;
    }

    public ks6 getPhotoEntry() {
        return this.I;
    }

    public float getScale() {
        return this.b.getScaleX();
    }

    public View getVideoInfoContainer() {
        return this.h;
    }

    public final void h(boolean z) {
        di2 di2Var = this.d;
        float alpha = di2Var.getAlpha();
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
        zc8 zc8Var = this.h;
        Property property = View.ALPHA;
        animatorSet3.playTogether(ObjectAnimator.ofFloat(zc8Var, (Property<zc8, Float>) property, fArr), ObjectAnimator.ofFloat(di2Var, (Property<di2, Float>) property, z ? 1.0f : 0.0f));
        this.n.addListener(new jb8(this, b));
        this.n.start();
    }

    public final void i(boolean z) {
        yc8 yc8Var;
        z56 z56Var = this.b;
        if (z56Var == null || (yc8Var = this.a) == null || yc8Var.getMeasuredHeight() <= 0 || yc8Var.getMeasuredWidth() <= 0) {
            return;
        }
        dva dvaVar = this.O;
        if (z) {
            if (dvaVar == null) {
                this.O = dva.e(z56Var);
            }
        } else if (dvaVar != null) {
            dvaVar.b(this);
            this.O = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        dva dvaVar = this.O;
        if (dvaVar != null) {
            if (dvaVar.i) {
                this.O = dva.e(this);
            } else {
                dvaVar.a(this);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dva dvaVar = this.O;
        if (dvaVar != null) {
            dvaVar.b(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ks6 ks6Var;
        os6 os6Var;
        if (this.e0) {
            return;
        }
        if (this.d.a.q || this.b.getScaleX() != 1.0f || (((ks6Var = this.I) != null && PhotoViewer.Q0(ks6Var.I)) || ((os6Var = this.J) != null && PhotoViewer.Q0(os6Var.g())))) {
            int v0 = wtb.v0(wtb.X9, this.M);
            Paint paint = this.K;
            paint.setColor(v0);
            yc8 yc8Var = this.a;
            canvas.drawRect(0.0f, 0.0f, yc8Var.getMeasuredWidth(), yc8Var.getMeasuredHeight(), paint);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder();
        ks6 ks6Var = this.I;
        if (ks6Var != null && ks6Var.h() && this.I.d()) {
            sb.append(of6.M0(2131753947, null));
        } else {
            ks6 ks6Var2 = this.I;
            if (ks6Var2 == null || !ks6Var2.b) {
                sb.append(of6.M0(2131753933, null));
            } else {
                sb.append(of6.M0(2131753918, null) + ", " + of6.z(this.I.E));
            }
        }
        if (this.I != null) {
            sb.append(". ");
            sb.append(of6.D0().y0().format(this.I.D * 1000));
        }
        accessibilityNodeInfo.setText(sb);
        if (this.d.a.q) {
            accessibilityNodeInfo.setSelected(true);
        }
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_open_photo, of6.M0(2131747531, null)));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.E) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.F, TLObject.FLAG_30), np8.E(2.0f, this.F, TLObject.FLAG_30));
            return;
        }
        if (this.G) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(ol.M(80.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M((this.r ? 0 : 6) + 80), TLObject.FLAG_30));
        } else {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(ol.M((this.r ? 0 : 6) + 80), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(80.0f), TLObject.FLAG_30));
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

    public void setDelegate(bd8 bd8Var) {
        this.y = bd8Var;
    }

    public void setFastScrollDelegate(ad8 ad8Var) {
        this.a0 = ad8Var;
    }

    public void setHasSpoiler(boolean z) {
        d(z, null);
    }

    public void setHighQuality(boolean z) {
        boolean z2 = z && b();
        if (this.Q != z2) {
            this.Q = z2;
            ks6 ks6Var = this.I;
            if (ks6Var != null) {
                boolean z3 = ks6Var.b;
                ImageView imageView = this.e;
                zc8 zc8Var = this.h;
                TextView textView = this.f;
                if (z3 && !ks6Var.d()) {
                    this.a.r();
                    zc8Var.setVisibility(0);
                    imageView.setVisibility(0);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = ol.M(13.0f);
                    textView.setText(ol.h0(this.I.E, false, false));
                    return;
                }
                if (!this.I.c()) {
                    imageView.setVisibility(8);
                    zc8Var.setVisibility(4);
                } else {
                    zc8Var.setVisibility(0);
                    imageView.setVisibility(8);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = ol.M(0.0f);
                    textView.setText(of6.M0(2131745080, null));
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
        di2 di2Var = this.d;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) di2Var.getLayoutParams();
        layoutParams3.gravity = 53;
        layoutParams3.leftMargin = 0;
        int M = ol.M(5.0f);
        layoutParams3.topMargin = M;
        layoutParams3.rightMargin = M;
        di2Var.setDrawBackgroundAsArc(6);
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
