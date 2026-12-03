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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class dd8 extends FrameLayout {
    public static final Rect f0 = new Rect();
    public boolean E;
    public int F;
    public boolean G;
    public final boolean H;
    public ls6 I;
    public ps6 J;
    public final Paint K;
    public AnimatorSet L;
    public final stb M;
    public fva N;
    public eva O;
    public boolean P;
    public boolean Q;
    public long R;
    public boolean S;
    private Path T;
    public Bitmap U;
    public Float V;
    public float W;
    public final zc8 a;
    public bd8 a0;
    public final a66 b;
    public SpannableString b0;
    public final FrameLayout c;
    public SpannableString c0;
    public final di2 d;
    public int d0;
    public final ImageView e;
    public boolean e0;
    public final TextView f;
    public final ad8 h;
    public AnimatorSet n;
    public boolean r;
    public boolean s;
    public final v58 w;
    public boolean x;
    public cd8 y;

    public dd8(Context context, stb stbVar) {
        super(context);
        this.w = new v58(this, (byte) 9);
        this.H = true;
        this.K = new Paint();
        this.T = new Path();
        this.W = 1.0f;
        this.d0 = -1;
        this.M = stbVar;
        setWillNotDraw(false);
        a66 a66Var = new a66((byte) 8, context, this);
        this.b = a66Var;
        addView(a66Var, tye.c(80.0f, 80));
        zc8 zc8Var = new zc8(this, context);
        this.a = zc8Var;
        zc8Var.setBlurAllowed(true);
        a66Var.addView(zc8Var, tye.c(-1.0f, -1));
        ad8 ad8Var = new ad8(context, (byte) 0);
        ad8Var.b = new RectF();
        this.h = ad8Var;
        ad8Var.setWillNotDraw(false);
        ad8Var.setPadding(ol.M(5.0f), 0, ol.M(5.0f), 0);
        a66Var.addView(ad8Var, tye.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(R.drawable.play_mini_video);
        ad8Var.addView(imageView, tye.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextColor(-1);
        textView.setTypeface(ol.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        ad8Var.addView(textView, tye.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        di2 di2Var = new di2(24, stbVar, context);
        this.d = di2Var;
        di2Var.setDrawBackgroundAsArc(7);
        di2Var.b(xtb.W9, xtb.X9, xtb.V9);
        addView(di2Var, tye.d(26, 26.0f, 51, 52.0f, 4.0f, 0.0f, 0.0f));
        di2Var.setVisibility(0);
        setFocusable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        addView(frameLayout, tye.d(42, 42.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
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
            a66 a66Var = this.b;
            if (z2) {
                this.L = new AnimatorSet();
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(a66Var, (Property<a66, Float>) View.SCALE_X, z ? 0.787f : 1.0f);
                ofFloat.addUpdateListener(new mt7(this, (byte) 6));
                this.L.playTogether(ofFloat, ObjectAnimator.ofFloat(a66Var, (Property<a66, Float>) View.SCALE_Y, z ? 0.787f : 1.0f));
                this.L.setDuration(200L);
                this.L.addListener(new ai4((byte) 20, this, z));
                this.L.start();
            } else {
                a66Var.setScaleX(z ? 0.787f : 1.0f);
                a66Var.setScaleY(z ? 0.787f : 1.0f);
                a();
            }
        }
        ls6 ls6Var = this.I;
        if (ls6Var != null && ls6Var.c() && b()) {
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
            a66 a66Var = this.b;
            a66Var.setScaleX(f);
            a66Var.setScaleY(di2Var.a.q ? 0.787f : 1.0f);
            a();
        }
    }

    public final void d(boolean z, Float f) {
        if (this.P != z) {
            boolean isLaidOut = isLaidOut();
            Bitmap bitmap = this.U;
            zc8 zc8Var = this.a;
            if (isLaidOut) {
                this.U = ol.I3(zc8Var);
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
            zc8Var.setHasBlur(z);
            zc8Var.invalidate();
            if (z) {
                i(z);
            }
        }
    }

    public final void e(ls6 ls6Var, boolean z, boolean z2, boolean z3, boolean z4) {
        bd8 bd8Var;
        ArrayList arrayList;
        boolean z5 = false;
        this.x = false;
        ls6 ls6Var2 = this.I;
        v58 v58Var = this.w;
        if (ls6Var2 != null && ls6Var2 != ls6Var) {
            ArrayList arrayList2 = ls6Var2.a0;
            if (arrayList2 != null) {
                arrayList2.remove(v58Var);
            }
            if (ls6Var2.Z != null && ((arrayList = ls6Var2.a0) == null || arrayList.isEmpty())) {
                ls6.b0.cancelRunnable(ls6Var2.Z);
                ls6Var2.Z = null;
                ls6Var2.X = false;
            }
        }
        this.I = ls6Var;
        this.r = z3;
        this.s = z4;
        if (z4 && ((bd8Var = this.a0) == null || !((h72) ((re1) bd8Var).b).s)) {
            ls6Var.j(v58Var, false);
        }
        ls6 ls6Var3 = this.I;
        boolean z6 = ls6Var3.b;
        ImageView imageView = this.e;
        TextView textView = this.f;
        ad8 ad8Var = this.h;
        zc8 zc8Var = this.a;
        if (z6 && !ls6Var3.d()) {
            zc8Var.r();
            ad8Var.setVisibility(0);
            imageView.setVisibility(0);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = ol.M(13.0f);
            textView.setText(ol.h0(this.I.E, false, false));
        } else if (this.I.c() && b()) {
            ad8Var.setVisibility(0);
            imageView.setVisibility(8);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = ol.M(0.0f);
            textView.setText(pf6.M0(2131745080, null));
        } else {
            imageView.setVisibility(8);
            ad8Var.setVisibility(4);
        }
        ls6 ls6Var4 = this.I;
        String str = ls6Var4.g;
        if (str != null) {
            zc8Var.p(str, null, xtb.R4);
        } else {
            String str2 = ls6Var4.c;
            if (str2 != null) {
                zc8Var.p(str2, null, xtb.R4);
            } else if (ls6Var4.I == null) {
                zc8Var.setImageDrawable(xtb.R4);
            } else if (!ls6Var4.b || ls6Var4.d()) {
                ls6 ls6Var5 = this.I;
                zc8Var.s(ls6Var5.J, ls6Var5.K, true);
                zc8Var.p("thumb://" + this.I.C + ":" + this.I.I, null, xtb.R4);
            } else {
                zc8Var.p("vthumb://" + this.I.C + ":" + this.I.I, null, xtb.R4);
            }
        }
        boolean z7 = z2 && PhotoViewer.Q0(this.I.I);
        zc8Var.getImageReceiver().v0(!z7, true);
        this.d.setAlpha(z7 ? 0.0f : 1.0f);
        ad8Var.setAlpha(z7 ? 0.0f : 1.0f);
        requestLayout();
        setHasSpoiler(ls6Var.M);
        if (ls6Var.c() && b()) {
            z5 = true;
        }
        setHighQuality(z5);
        g(ls6Var.N, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(ps6 ps6Var) {
        zc8 zc8Var;
        this.x = false;
        this.J = ps6Var;
        this.r = false;
        Drawable drawable = this.H ? xtb.R4 : getResources().getDrawable(R.drawable.nophotos);
        TLRPC.PhotoSize photoSize = ps6Var.M;
        zc8 zc8Var2 = this.a;
        if (photoSize != null) {
            zc8Var2.n(dr5.i(photoSize, ps6Var.K), null, drawable, ps6Var);
        } else {
            TLRPC.PhotoSize photoSize2 = ps6Var.L;
            if (photoSize2 != null) {
                zc8Var2.n(dr5.i(photoSize2, ps6Var.K), "80_80", drawable, ps6Var);
            } else {
                String str = ps6Var.c;
                if (str != null) {
                    zc8Var2.p(str, null, drawable);
                } else {
                    if (TextUtils.isEmpty(ps6Var.D)) {
                        TLRPC.Document document = ps6Var.J;
                        if (document != null) {
                            t87.J0(document);
                            TLRPC.VideoSize J0 = t87.J0(ps6Var.J);
                            TLRPC.Document document2 = ps6Var.J;
                            if (J0 != null) {
                                zc8Var2.i(1, -1L, dr5.d(J0, ps6Var.J), dr5.c(qe4.x(document2.thumbs, 90, false, null, false), ps6Var.J), ps6Var, null, "52_52", null);
                                zc8Var = zc8Var2;
                            } else {
                                zc8Var = zc8Var2;
                                zc8Var.n(dr5.c(qe4.x(document2.thumbs, es7.q5, false, null, false), ps6Var.J), null, drawable, ps6Var);
                            }
                        } else {
                            zc8Var = zc8Var2;
                            zc8Var.setImageDrawable(drawable);
                        }
                        boolean Q0 = PhotoViewer.Q0(ps6Var.g());
                        zc8Var.getImageReceiver().v0(!Q0, true);
                        this.d.setAlpha(!Q0 ? 0.0f : 1.0f);
                        this.h.setAlpha(Q0 ? 0.0f : 1.0f);
                        requestLayout();
                        setHasSpoiler(false);
                        setHighQuality(false);
                        g(0L, false);
                    }
                    dr5 g = dr5.g(ps6Var.D);
                    if (ps6Var.H && ps6Var.D.endsWith("mp4")) {
                        g.p = (byte) 2;
                    }
                    zc8Var2.n(g, null, drawable, ps6Var);
                }
            }
        }
        zc8Var = zc8Var2;
        boolean Q02 = PhotoViewer.Q0(ps6Var.g());
        zc8Var.getImageReceiver().v0(!Q02, true);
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
        zc8 zc8Var = this.a;
        zc8Var.setBlurredText(spannableStringBuilder);
        zc8Var.invalidate();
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
        a66 a66Var = this.b;
        if (a66Var.getScaleX() == 1.0f && a66Var.getScaleY() == 1.0f) {
            return 0;
        }
        return lo2.k(xtb.v0(xtb.X9, this.M), this.d0);
    }

    public af0 getImageView() {
        return this.a;
    }

    public ls6 getPhotoEntry() {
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
        ad8 ad8Var = this.h;
        Property property = View.ALPHA;
        animatorSet3.playTogether(ObjectAnimator.ofFloat(ad8Var, (Property<ad8, Float>) property, fArr), ObjectAnimator.ofFloat(di2Var, (Property<di2, Float>) property, z ? 1.0f : 0.0f));
        this.n.addListener(new kb8(this, b));
        this.n.start();
    }

    public final void i(boolean z) {
        zc8 zc8Var;
        a66 a66Var = this.b;
        if (a66Var == null || (zc8Var = this.a) == null || zc8Var.getMeasuredHeight() <= 0 || zc8Var.getMeasuredWidth() <= 0) {
            return;
        }
        eva evaVar = this.O;
        if (z) {
            if (evaVar == null) {
                this.O = eva.e(a66Var);
            }
        } else if (evaVar != null) {
            evaVar.b(this);
            this.O = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        eva evaVar = this.O;
        if (evaVar != null) {
            if (evaVar.i) {
                this.O = eva.e(this);
            } else {
                evaVar.a(this);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        eva evaVar = this.O;
        if (evaVar != null) {
            evaVar.b(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ls6 ls6Var;
        ps6 ps6Var;
        if (this.e0) {
            return;
        }
        if (this.d.a.q || this.b.getScaleX() != 1.0f || (((ls6Var = this.I) != null && PhotoViewer.Q0(ls6Var.I)) || ((ps6Var = this.J) != null && PhotoViewer.Q0(ps6Var.g())))) {
            int v0 = xtb.v0(xtb.X9, this.M);
            Paint paint = this.K;
            paint.setColor(v0);
            zc8 zc8Var = this.a;
            canvas.drawRect(0.0f, 0.0f, zc8Var.getMeasuredWidth(), zc8Var.getMeasuredHeight(), paint);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder();
        ls6 ls6Var = this.I;
        if (ls6Var != null && ls6Var.h() && this.I.d()) {
            sb.append(pf6.M0(2131753947, null));
        } else {
            ls6 ls6Var2 = this.I;
            if (ls6Var2 == null || !ls6Var2.b) {
                sb.append(pf6.M0(2131753933, null));
            } else {
                sb.append(pf6.M0(2131753918, null) + ", " + pf6.z(this.I.E));
            }
        }
        if (this.I != null) {
            sb.append(". ");
            sb.append(pf6.D0().y0().format(this.I.D * 1000));
        }
        accessibilityNodeInfo.setText(sb);
        if (this.d.a.q) {
            accessibilityNodeInfo.setSelected(true);
        }
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_open_photo, pf6.M0(2131747531, null)));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.E) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.F, TLObject.FLAG_30), op8.E(2.0f, this.F, TLObject.FLAG_30));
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

    public void setDelegate(cd8 cd8Var) {
        this.y = cd8Var;
    }

    public void setFastScrollDelegate(bd8 bd8Var) {
        this.a0 = bd8Var;
    }

    public void setHasSpoiler(boolean z) {
        d(z, null);
    }

    public void setHighQuality(boolean z) {
        boolean z2 = z && b();
        if (this.Q != z2) {
            this.Q = z2;
            ls6 ls6Var = this.I;
            if (ls6Var != null) {
                boolean z3 = ls6Var.b;
                ImageView imageView = this.e;
                ad8 ad8Var = this.h;
                TextView textView = this.f;
                if (z3 && !ls6Var.d()) {
                    this.a.r();
                    ad8Var.setVisibility(0);
                    imageView.setVisibility(0);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = ol.M(13.0f);
                    textView.setText(ol.h0(this.I.E, false, false));
                    return;
                }
                if (!this.I.c()) {
                    imageView.setVisibility(8);
                    ad8Var.setVisibility(4);
                } else {
                    ad8Var.setVisibility(0);
                    imageView.setVisibility(8);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = ol.M(0.0f);
                    textView.setText(pf6.M0(2131745080, null));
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
