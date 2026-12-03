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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class dd8 extends FrameLayout {
    public static final Rect f0 = new Rect();
    public boolean E;
    public int F;
    public boolean G;
    public final boolean H;
    public ms6 I;
    public qs6 J;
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
    public final b66 b;
    public SpannableString b0;
    public final FrameLayout c;
    public SpannableString c0;
    public final ei2 d;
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
        b66 b66Var = new b66((byte) 8, context, this);
        this.b = b66Var;
        addView(b66Var, sye.c(80.0f, 80));
        zc8 zc8Var = new zc8(this, context);
        this.a = zc8Var;
        zc8Var.setBlurAllowed(true);
        b66Var.addView(zc8Var, sye.c(-1.0f, -1));
        ad8 ad8Var = new ad8(context, (byte) 0);
        ad8Var.b = new RectF();
        this.h = ad8Var;
        ad8Var.setWillNotDraw(false);
        ad8Var.setPadding(pl.M(5.0f), 0, pl.M(5.0f), 0);
        b66Var.addView(ad8Var, sye.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(R.drawable.play_mini_video);
        ad8Var.addView(imageView, sye.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextColor(-1);
        textView.setTypeface(pl.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        ad8Var.addView(textView, sye.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        ei2 ei2Var = new ei2(24, stbVar, context);
        this.d = ei2Var;
        ei2Var.setDrawBackgroundAsArc(7);
        ei2Var.b(wtb.W9, wtb.X9, wtb.V9);
        addView(ei2Var, sye.d(26, 26.0f, 51, 52.0f, 4.0f, 0.0f, 0.0f));
        ei2Var.setVisibility(0);
        setFocusable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        addView(frameLayout, sye.d(42, 42.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        this.F = pl.M(80.0f);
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
            b66 b66Var = this.b;
            if (z2) {
                this.L = new AnimatorSet();
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(b66Var, (Property<b66, Float>) View.SCALE_X, z ? 0.787f : 1.0f);
                ofFloat.addUpdateListener(new mt7(this, (byte) 6));
                this.L.playTogether(ofFloat, ObjectAnimator.ofFloat(b66Var, (Property<b66, Float>) View.SCALE_Y, z ? 0.787f : 1.0f));
                this.L.setDuration(200L);
                this.L.addListener(new ai4((byte) 20, this, z));
                this.L.start();
            } else {
                b66Var.setScaleX(z ? 0.787f : 1.0f);
                b66Var.setScaleY(z ? 0.787f : 1.0f);
                a();
            }
        }
        ms6 ms6Var = this.I;
        if (ms6Var != null && ms6Var.c() && b()) {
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
            ei2 ei2Var = this.d;
            float f = ei2Var.a.q ? 0.787f : 1.0f;
            b66 b66Var = this.b;
            b66Var.setScaleX(f);
            b66Var.setScaleY(ei2Var.a.q ? 0.787f : 1.0f);
            a();
        }
    }

    public final void d(boolean z, Float f) {
        if (this.P != z) {
            boolean isLaidOut = isLaidOut();
            Bitmap bitmap = this.U;
            zc8 zc8Var = this.a;
            if (isLaidOut) {
                this.U = pl.J3(zc8Var);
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

    public final void e(ms6 ms6Var, boolean z, boolean z2, boolean z3, boolean z4) {
        bd8 bd8Var;
        ArrayList arrayList;
        boolean z5 = false;
        this.x = false;
        ms6 ms6Var2 = this.I;
        v58 v58Var = this.w;
        if (ms6Var2 != null && ms6Var2 != ms6Var) {
            ArrayList arrayList2 = ms6Var2.a0;
            if (arrayList2 != null) {
                arrayList2.remove(v58Var);
            }
            if (ms6Var2.Z != null && ((arrayList = ms6Var2.a0) == null || arrayList.isEmpty())) {
                ms6.b0.cancelRunnable(ms6Var2.Z);
                ms6Var2.Z = null;
                ms6Var2.X = false;
            }
        }
        this.I = ms6Var;
        this.r = z3;
        this.s = z4;
        if (z4 && ((bd8Var = this.a0) == null || !((i72) ((se1) bd8Var).b).s)) {
            ms6Var.j(v58Var, false);
        }
        ms6 ms6Var3 = this.I;
        boolean z6 = ms6Var3.b;
        ImageView imageView = this.e;
        TextView textView = this.f;
        ad8 ad8Var = this.h;
        zc8 zc8Var = this.a;
        if (z6 && !ms6Var3.d()) {
            zc8Var.r();
            ad8Var.setVisibility(0);
            imageView.setVisibility(0);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = pl.M(13.0f);
            textView.setText(pl.h0(this.I.E, false, false));
        } else if (this.I.c() && b()) {
            ad8Var.setVisibility(0);
            imageView.setVisibility(8);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = pl.M(0.0f);
            textView.setText(qf6.M0(2131745077, null));
        } else {
            imageView.setVisibility(8);
            ad8Var.setVisibility(4);
        }
        ms6 ms6Var4 = this.I;
        String str = ms6Var4.g;
        if (str != null) {
            zc8Var.p(str, null, wtb.R4);
        } else {
            String str2 = ms6Var4.c;
            if (str2 != null) {
                zc8Var.p(str2, null, wtb.R4);
            } else if (ms6Var4.I == null) {
                zc8Var.setImageDrawable(wtb.R4);
            } else if (!ms6Var4.b || ms6Var4.d()) {
                ms6 ms6Var5 = this.I;
                zc8Var.s(ms6Var5.J, ms6Var5.K, true);
                zc8Var.p("thumb://" + this.I.C + ":" + this.I.I, null, wtb.R4);
            } else {
                zc8Var.p("vthumb://" + this.I.C + ":" + this.I.I, null, wtb.R4);
            }
        }
        boolean z7 = z2 && PhotoViewer.Q0(this.I.I);
        zc8Var.getImageReceiver().v0(!z7, true);
        this.d.setAlpha(z7 ? 0.0f : 1.0f);
        ad8Var.setAlpha(z7 ? 0.0f : 1.0f);
        requestLayout();
        setHasSpoiler(ms6Var.M);
        if (ms6Var.c() && b()) {
            z5 = true;
        }
        setHighQuality(z5);
        g(ms6Var.N, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(qs6 qs6Var) {
        zc8 zc8Var;
        this.x = false;
        this.J = qs6Var;
        this.r = false;
        Drawable drawable = this.H ? wtb.R4 : getResources().getDrawable(R.drawable.nophotos);
        TLRPC.PhotoSize photoSize = qs6Var.M;
        zc8 zc8Var2 = this.a;
        if (photoSize != null) {
            zc8Var2.n(er5.i(photoSize, qs6Var.K), null, drawable, qs6Var);
        } else {
            TLRPC.PhotoSize photoSize2 = qs6Var.L;
            if (photoSize2 != null) {
                zc8Var2.n(er5.i(photoSize2, qs6Var.K), "80_80", drawable, qs6Var);
            } else {
                String str = qs6Var.c;
                if (str != null) {
                    zc8Var2.p(str, null, drawable);
                } else {
                    if (TextUtils.isEmpty(qs6Var.D)) {
                        TLRPC.Document document = qs6Var.J;
                        if (document != null) {
                            u87.K0(document);
                            TLRPC.VideoSize K0 = u87.K0(qs6Var.J);
                            TLRPC.Document document2 = qs6Var.J;
                            if (K0 != null) {
                                zc8Var2.i(1, -1L, er5.d(K0, qs6Var.J), er5.c(qe4.x(document2.thumbs, 90, false, null, false), qs6Var.J), qs6Var, null, "52_52", null);
                                zc8Var = zc8Var2;
                            } else {
                                zc8Var = zc8Var2;
                                zc8Var.n(er5.c(qe4.x(document2.thumbs, es7.q5, false, null, false), qs6Var.J), null, drawable, qs6Var);
                            }
                        } else {
                            zc8Var = zc8Var2;
                            zc8Var.setImageDrawable(drawable);
                        }
                        boolean Q0 = PhotoViewer.Q0(qs6Var.g());
                        zc8Var.getImageReceiver().v0(!Q0, true);
                        this.d.setAlpha(!Q0 ? 0.0f : 1.0f);
                        this.h.setAlpha(Q0 ? 0.0f : 1.0f);
                        requestLayout();
                        setHasSpoiler(false);
                        setHighQuality(false);
                        g(0L, false);
                    }
                    er5 g = er5.g(qs6Var.D);
                    if (qs6Var.H && qs6Var.D.endsWith("mp4")) {
                        g.p = (byte) 2;
                    }
                    zc8Var2.n(g, null, drawable, qs6Var);
                }
            }
        }
        zc8Var = zc8Var2;
        boolean Q02 = PhotoViewer.Q0(qs6Var.g());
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
                no2 no2Var = new no2(R.drawable.star_small_inner, 0);
                no2Var.I = 0.7f;
                no2Var.J = 0.7f;
                SpannableString spannableString = this.b0;
                spannableString.setSpan(no2Var, 0, spannableString.length(), 33);
            }
            spannableStringBuilder.append((CharSequence) this.b0);
            spannableStringBuilder.append((CharSequence) "\u2009");
            if (z) {
                if (this.c0 == null) {
                    this.c0 = new SpannableString("l");
                    no2 no2Var2 = new no2(R.drawable.msg_mini_lock2, 0);
                    SpannableString spannableString2 = this.c0;
                    spannableString2.setSpan(no2Var2, 0, spannableString2.length(), 33);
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

    public ei2 getCheckBox() {
        return this.d;
    }

    public FrameLayout getCheckFrame() {
        return this.c;
    }

    public int getGridSquareColor() {
        if (!this.E || getVisibility() != 0 || getAlpha() != 1.0f || getScaleX() != 1.0f || getScaleY() != 1.0f || getClipToOutline()) {
            return 0;
        }
        b66 b66Var = this.b;
        if (b66Var.getScaleX() == 1.0f && b66Var.getScaleY() == 1.0f) {
            return 0;
        }
        return mo2.k(wtb.v0(wtb.X9, this.M), this.d0);
    }

    public bf0 getImageView() {
        return this.a;
    }

    public ms6 getPhotoEntry() {
        return this.I;
    }

    public float getScale() {
        return this.b.getScaleX();
    }

    public View getVideoInfoContainer() {
        return this.h;
    }

    public final void h(boolean z) {
        ei2 ei2Var = this.d;
        float alpha = ei2Var.getAlpha();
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
        animatorSet3.playTogether(ObjectAnimator.ofFloat(ad8Var, (Property<ad8, Float>) property, fArr), ObjectAnimator.ofFloat(ei2Var, (Property<ei2, Float>) property, z ? 1.0f : 0.0f));
        this.n.addListener(new kb8(this, b));
        this.n.start();
    }

    public final void i(boolean z) {
        zc8 zc8Var;
        b66 b66Var = this.b;
        if (b66Var == null || (zc8Var = this.a) == null || zc8Var.getMeasuredHeight() <= 0 || zc8Var.getMeasuredWidth() <= 0) {
            return;
        }
        eva evaVar = this.O;
        if (z) {
            if (evaVar == null) {
                this.O = eva.e(b66Var);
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
        ms6 ms6Var;
        qs6 qs6Var;
        if (this.e0) {
            return;
        }
        if (this.d.a.q || this.b.getScaleX() != 1.0f || (((ms6Var = this.I) != null && PhotoViewer.Q0(ms6Var.I)) || ((qs6Var = this.J) != null && PhotoViewer.Q0(qs6Var.g())))) {
            int v0 = wtb.v0(wtb.X9, this.M);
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
        ms6 ms6Var = this.I;
        if (ms6Var != null && ms6Var.h() && this.I.d()) {
            sb.append(qf6.M0(2131753947, null));
        } else {
            ms6 ms6Var2 = this.I;
            if (ms6Var2 == null || !ms6Var2.b) {
                sb.append(qf6.M0(2131753933, null));
            } else {
                sb.append(qf6.M0(2131753918, null) + ", " + qf6.z(this.I.E));
            }
        }
        if (this.I != null) {
            sb.append(". ");
            sb.append(qf6.D0().y0().format(this.I.D * 1000));
        }
        accessibilityNodeInfo.setText(sb);
        if (this.d.a.q) {
            accessibilityNodeInfo.setSelected(true);
        }
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_open_photo, qf6.M0(2131747531, null)));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.E) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.F, TLObject.FLAG_30), op8.E(2.0f, this.F, TLObject.FLAG_30));
            return;
        }
        if (this.G) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(pl.M(80.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M((this.r ? 0 : 6) + 80), TLObject.FLAG_30));
        } else {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(pl.M((this.r ? 0 : 6) + 80), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(80.0f), TLObject.FLAG_30));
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
            ms6 ms6Var = this.I;
            if (ms6Var != null) {
                boolean z3 = ms6Var.b;
                ImageView imageView = this.e;
                ad8 ad8Var = this.h;
                TextView textView = this.f;
                if (z3 && !ms6Var.d()) {
                    this.a.r();
                    ad8Var.setVisibility(0);
                    imageView.setVisibility(0);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = pl.M(13.0f);
                    textView.setText(pl.h0(this.I.E, false, false));
                    return;
                }
                if (!this.I.c()) {
                    imageView.setVisibility(8);
                    ad8Var.setVisibility(4);
                } else {
                    ad8Var.setVisibility(0);
                    imageView.setVisibility(8);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = pl.M(0.0f);
                    textView.setText(qf6.M0(2131745077, null));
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
        ei2 ei2Var = this.d;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) ei2Var.getLayoutParams();
        layoutParams3.gravity = 53;
        layoutParams3.leftMargin = 0;
        int M = pl.M(5.0f);
        layoutParams3.topMargin = M;
        layoutParams3.rightMargin = M;
        ei2Var.setDrawBackgroundAsArc(6);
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
