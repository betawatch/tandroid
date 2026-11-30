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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ib8 extends FrameLayout {
    public static final Rect d0 = new Rect();
    public boolean E;
    public int F;
    public boolean G;
    public final boolean H;
    public uq6 I;
    public yq6 J;
    public final Paint K;
    public AnimatorSet L;
    public final trb M;
    public hta N;
    public gta O;
    public boolean P;
    public boolean Q;
    public long R;
    public boolean S;
    private Path T;
    public Bitmap U;
    public Float V;
    public float W;
    public final eb8 a;
    public gb8 a0;
    public final i46 b;
    public SpannableString b0;
    public final FrameLayout c;
    public SpannableString c0;
    public final yg2 d;
    public final ImageView e;
    public final TextView f;
    public final fb8 h;
    public AnimatorSet n;
    public boolean r;
    public boolean s;
    public final a68 w;
    public boolean x;
    public hb8 y;

    public ib8(Context context, trb trbVar) {
        super(context);
        this.w = new a68(this, (byte) 6);
        this.H = true;
        this.K = new Paint();
        this.T = new Path();
        this.W = 1.0f;
        this.M = trbVar;
        setWillNotDraw(false);
        i46 i46Var = new i46((byte) 8, context, this);
        this.b = i46Var;
        addView(i46Var, rwe.c(80.0f, 80));
        eb8 eb8Var = new eb8(this, context);
        this.a = eb8Var;
        eb8Var.setBlurAllowed(true);
        i46Var.addView(eb8Var, rwe.c(-1.0f, -1));
        fb8 fb8Var = new fb8(context, (byte) 0);
        fb8Var.b = new RectF();
        this.h = fb8Var;
        fb8Var.setWillNotDraw(false);
        fb8Var.setPadding(hl.M(5.0f), 0, hl.M(5.0f), 0);
        i46Var.addView(fb8Var, rwe.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(R.drawable.play_mini_video);
        fb8Var.addView(imageView, rwe.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextColor(-1);
        textView.setTypeface(hl.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        fb8Var.addView(textView, rwe.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        yg2 yg2Var = new yg2(24, trbVar, context);
        this.d = yg2Var;
        yg2Var.setDrawBackgroundAsArc(7);
        yg2Var.b(xrb.W9, xrb.X9, xrb.V9);
        addView(yg2Var, rwe.d(26, 26.0f, 51, 52.0f, 4.0f, 0.0f, 0.0f));
        yg2Var.setVisibility(0);
        setFocusable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        addView(frameLayout, rwe.d(42, 42.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        this.F = hl.M(80.0f);
    }

    public final boolean a() {
        return this.d.a.q;
    }

    public final void b(int i, boolean z, boolean z2) {
        this.d.a.f(i, z, z2);
        boolean z3 = false;
        if (this.E) {
            AnimatorSet animatorSet = this.L;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.L = null;
            }
            i46 i46Var = this.b;
            if (z2) {
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.L = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(i46Var, (Property<i46, Float>) View.SCALE_X, z ? 0.787f : 1.0f), ObjectAnimator.ofFloat(i46Var, (Property<i46, Float>) View.SCALE_Y, z ? 0.787f : 1.0f));
                this.L.setDuration(200L);
                this.L.addListener(new jg4((byte) 20, this, z));
                this.L.start();
            } else {
                i46Var.setScaleX(z ? 0.787f : 1.0f);
                i46Var.setScaleY(z ? 0.787f : 1.0f);
            }
        }
        uq6 uq6Var = this.I;
        if (uq6Var != null && uq6Var.c() && a()) {
            z3 = true;
        }
        setHighQuality(z3);
    }

    public final void c(boolean z, Float f) {
        if (this.P != z) {
            boolean isLaidOut = isLaidOut();
            Bitmap bitmap = this.U;
            eb8 eb8Var = this.a;
            if (isLaidOut) {
                this.U = hl.I3(eb8Var);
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
            eb8Var.setHasBlur(z);
            eb8Var.invalidate();
            if (z) {
                h(z);
            }
        }
    }

    @Override // android.view.View
    public final void clearAnimation() {
        super.clearAnimation();
        AnimatorSet animatorSet = this.L;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.L = null;
            yg2 yg2Var = this.d;
            float f = yg2Var.a.q ? 0.787f : 1.0f;
            i46 i46Var = this.b;
            i46Var.setScaleX(f);
            i46Var.setScaleY(yg2Var.a.q ? 0.787f : 1.0f);
        }
    }

    public final void d(uq6 uq6Var, boolean z, boolean z2, boolean z3, boolean z4) {
        gb8 gb8Var;
        ArrayList arrayList;
        boolean z5 = false;
        this.x = false;
        uq6 uq6Var2 = this.I;
        a68 a68Var = this.w;
        if (uq6Var2 != null && uq6Var2 != uq6Var) {
            ArrayList arrayList2 = uq6Var2.a0;
            if (arrayList2 != null) {
                arrayList2.remove(a68Var);
            }
            if (uq6Var2.Z != null && ((arrayList = uq6Var2.a0) == null || arrayList.isEmpty())) {
                uq6.b0.cancelRunnable(uq6Var2.Z);
                uq6Var2.Z = null;
                uq6Var2.X = false;
            }
        }
        this.I = uq6Var;
        this.r = z3;
        this.s = z4;
        if (z4 && ((gb8Var = this.a0) == null || !((b62) ((ce1) gb8Var).b).s)) {
            uq6Var.j(a68Var, false);
        }
        uq6 uq6Var3 = this.I;
        boolean z6 = uq6Var3.b;
        ImageView imageView = this.e;
        TextView textView = this.f;
        fb8 fb8Var = this.h;
        eb8 eb8Var = this.a;
        if (z6 && !uq6Var3.d()) {
            eb8Var.r();
            fb8Var.setVisibility(0);
            imageView.setVisibility(0);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = hl.M(13.0f);
            textView.setText(hl.h0(this.I.E, false, false));
        } else if (this.I.c() && a()) {
            fb8Var.setVisibility(0);
            imageView.setVisibility(8);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = hl.M(0.0f);
            textView.setText(xd6.M0(2131745085, null));
        } else {
            imageView.setVisibility(8);
            fb8Var.setVisibility(4);
        }
        uq6 uq6Var4 = this.I;
        String str = uq6Var4.g;
        if (str != null) {
            eb8Var.p(str, null, xrb.R4);
        } else {
            String str2 = uq6Var4.c;
            if (str2 != null) {
                eb8Var.p(str2, null, xrb.R4);
            } else if (uq6Var4.I == null) {
                eb8Var.setImageDrawable(xrb.R4);
            } else if (!uq6Var4.b || uq6Var4.d()) {
                uq6 uq6Var5 = this.I;
                eb8Var.s(uq6Var5.J, uq6Var5.K, true);
                eb8Var.p("thumb://" + this.I.C + ":" + this.I.I, null, xrb.R4);
            } else {
                eb8Var.p("vthumb://" + this.I.C + ":" + this.I.I, null, xrb.R4);
            }
        }
        boolean z7 = z2 && PhotoViewer.Q0(this.I.I);
        eb8Var.getImageReceiver().v0(!z7, true);
        this.d.setAlpha(z7 ? 0.0f : 1.0f);
        fb8Var.setAlpha(z7 ? 0.0f : 1.0f);
        requestLayout();
        setHasSpoiler(uq6Var.M);
        if (uq6Var.c() && a()) {
            z5 = true;
        }
        setHighQuality(z5);
        f(uq6Var.N, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(yq6 yq6Var) {
        eb8 eb8Var;
        this.x = false;
        this.J = yq6Var;
        this.r = false;
        Drawable drawable = this.H ? xrb.R4 : getResources().getDrawable(R.drawable.nophotos);
        TLRPC.PhotoSize photoSize = yq6Var.M;
        eb8 eb8Var2 = this.a;
        if (photoSize != null) {
            eb8Var2.n(mp5.i(photoSize, yq6Var.K), null, drawable, yq6Var);
        } else {
            TLRPC.PhotoSize photoSize2 = yq6Var.L;
            if (photoSize2 != null) {
                eb8Var2.n(mp5.i(photoSize2, yq6Var.K), "80_80", drawable, yq6Var);
            } else {
                String str = yq6Var.c;
                if (str != null) {
                    eb8Var2.p(str, null, drawable);
                } else {
                    if (TextUtils.isEmpty(yq6Var.D)) {
                        TLRPC.Document document = yq6Var.J;
                        if (document != null) {
                            a77.J0(document);
                            TLRPC.VideoSize J0 = a77.J0(yq6Var.J);
                            TLRPC.Document document2 = yq6Var.J;
                            if (J0 != null) {
                                eb8Var2.i(1, -1L, mp5.d(J0, yq6Var.J), mp5.c(zc4.x(document2.thumbs, 90, false, null, false), yq6Var.J), yq6Var, null, "52_52", null);
                                eb8Var = eb8Var2;
                            } else {
                                eb8Var = eb8Var2;
                                eb8Var.n(mp5.c(zc4.x(document2.thumbs, lq7.q5, false, null, false), yq6Var.J), null, drawable, yq6Var);
                            }
                        } else {
                            eb8Var = eb8Var2;
                            eb8Var.setImageDrawable(drawable);
                        }
                        boolean Q0 = PhotoViewer.Q0(yq6Var.g());
                        eb8Var.getImageReceiver().v0(!Q0, true);
                        this.d.setAlpha(!Q0 ? 0.0f : 1.0f);
                        this.h.setAlpha(Q0 ? 0.0f : 1.0f);
                        requestLayout();
                        setHasSpoiler(false);
                        setHighQuality(false);
                        f(0L, false);
                    }
                    mp5 g = mp5.g(yq6Var.D);
                    if (yq6Var.H && yq6Var.D.endsWith("mp4")) {
                        g.p = (byte) 2;
                    }
                    eb8Var2.n(g, null, drawable, yq6Var);
                }
            }
        }
        eb8Var = eb8Var2;
        boolean Q02 = PhotoViewer.Q0(yq6Var.g());
        eb8Var.getImageReceiver().v0(!Q02, true);
        this.d.setAlpha(!Q02 ? 0.0f : 1.0f);
        this.h.setAlpha(Q02 ? 0.0f : 1.0f);
        requestLayout();
        setHasSpoiler(false);
        setHighQuality(false);
        f(0L, false);
    }

    public final void f(long j, boolean z) {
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
                gn2 gn2Var = new gn2(R.drawable.star_small_inner, 0);
                gn2Var.I = 0.7f;
                gn2Var.J = 0.7f;
                SpannableString spannableString = this.b0;
                spannableString.setSpan(gn2Var, 0, spannableString.length(), 33);
            }
            spannableStringBuilder.append((CharSequence) this.b0);
            spannableStringBuilder.append((CharSequence) "\u2009");
            if (z) {
                if (this.c0 == null) {
                    this.c0 = new SpannableString("l");
                    gn2 gn2Var2 = new gn2(R.drawable.msg_mini_lock2, 0);
                    SpannableString spannableString2 = this.c0;
                    spannableString2.setSpan(gn2Var2, 0, spannableString2.length(), 33);
                }
                spannableStringBuilder.append((CharSequence) this.c0);
            } else {
                spannableStringBuilder.append((CharSequence) Long.toString(j));
            }
        } else {
            spannableStringBuilder = null;
        }
        eb8 eb8Var = this.a;
        eb8Var.setBlurredText(spannableStringBuilder);
        eb8Var.invalidate();
        this.b.invalidate();
    }

    public final void g(boolean z) {
        yg2 yg2Var = this.d;
        float alpha = yg2Var.getAlpha();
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
        fb8 fb8Var = this.h;
        Property property = View.ALPHA;
        animatorSet3.playTogether(ObjectAnimator.ofFloat(fb8Var, (Property<fb8, Float>) property, fArr), ObjectAnimator.ofFloat(yg2Var, (Property<yg2, Float>) property, z ? 1.0f : 0.0f));
        this.n.addListener(new cf5((Object) this, (byte) 29));
        this.n.start();
    }

    public yg2 getCheckBox() {
        return this.d;
    }

    public FrameLayout getCheckFrame() {
        return this.c;
    }

    public de0 getImageView() {
        return this.a;
    }

    public uq6 getPhotoEntry() {
        return this.I;
    }

    public float getScale() {
        return this.b.getScaleX();
    }

    public View getVideoInfoContainer() {
        return this.h;
    }

    public final void h(boolean z) {
        eb8 eb8Var;
        i46 i46Var = this.b;
        if (i46Var == null || (eb8Var = this.a) == null || eb8Var.getMeasuredHeight() <= 0 || eb8Var.getMeasuredWidth() <= 0) {
            return;
        }
        gta gtaVar = this.O;
        if (z) {
            if (gtaVar == null) {
                this.O = gta.e(i46Var);
            }
        } else if (gtaVar != null) {
            gtaVar.b(this);
            this.O = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gta gtaVar = this.O;
        if (gtaVar != null) {
            if (gtaVar.i) {
                this.O = gta.e(this);
            } else {
                gtaVar.a(this);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gta gtaVar = this.O;
        if (gtaVar != null) {
            gtaVar.b(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        uq6 uq6Var;
        yq6 yq6Var;
        boolean z = this.d.a.q;
        eb8 eb8Var = this.a;
        if (!z && this.b.getScaleX() == 1.0f && eb8Var.getImageReceiver().E() && eb8Var.getImageReceiver().i1 == 1.0f && (((uq6Var = this.I) == null || !PhotoViewer.Q0(uq6Var.I)) && ((yq6Var = this.J) == null || !PhotoViewer.Q0(yq6Var.g())))) {
            return;
        }
        int v0 = xrb.v0(xrb.X9, this.M);
        Paint paint = this.K;
        paint.setColor(v0);
        canvas.drawRect(0.0f, 0.0f, eb8Var.getMeasuredWidth(), eb8Var.getMeasuredHeight(), paint);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder();
        uq6 uq6Var = this.I;
        if (uq6Var != null && uq6Var.h() && this.I.d()) {
            sb.append(xd6.M0(2131753947, null));
        } else {
            uq6 uq6Var2 = this.I;
            if (uq6Var2 == null || !uq6Var2.b) {
                sb.append(xd6.M0(2131753933, null));
            } else {
                sb.append(xd6.M0(2131753918, null) + ", " + xd6.z(this.I.E));
            }
        }
        if (this.I != null) {
            sb.append(". ");
            sb.append(xd6.D0().y0().format(this.I.D * 1000));
        }
        accessibilityNodeInfo.setText(sb);
        if (this.d.a.q) {
            accessibilityNodeInfo.setSelected(true);
        }
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_open_photo, xd6.M0(2131747536, null)));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.E) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.F, TLObject.FLAG_30), tn8.E(2.0f, this.F, TLObject.FLAG_30));
            return;
        }
        if (this.G) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(hl.M(80.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M((this.r ? 0 : 6) + 80), TLObject.FLAG_30));
        } else {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(hl.M((this.r ? 0 : 6) + 80), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(80.0f), TLObject.FLAG_30));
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
        Rect rect = d0;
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

    public void setDelegate(hb8 hb8Var) {
        this.y = hb8Var;
    }

    public void setFastScrollDelegate(gb8 gb8Var) {
        this.a0 = gb8Var;
    }

    public void setHasSpoiler(boolean z) {
        c(z, null);
    }

    public void setHighQuality(boolean z) {
        boolean z2 = z && a();
        if (this.Q != z2) {
            this.Q = z2;
            uq6 uq6Var = this.I;
            if (uq6Var != null) {
                boolean z3 = uq6Var.b;
                ImageView imageView = this.e;
                fb8 fb8Var = this.h;
                TextView textView = this.f;
                if (z3 && !uq6Var.d()) {
                    this.a.r();
                    fb8Var.setVisibility(0);
                    imageView.setVisibility(0);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = hl.M(13.0f);
                    textView.setText(hl.h0(this.I.E, false, false));
                    return;
                }
                if (!this.I.c()) {
                    imageView.setVisibility(8);
                    fb8Var.setVisibility(4);
                } else {
                    fb8Var.setVisibility(0);
                    imageView.setVisibility(8);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = hl.M(0.0f);
                    textView.setText(xd6.M0(2131745085, null));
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
        yg2 yg2Var = this.d;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) yg2Var.getLayoutParams();
        layoutParams3.gravity = 53;
        layoutParams3.leftMargin = 0;
        int M = hl.M(5.0f);
        layoutParams3.topMargin = M;
        layoutParams3.rightMargin = M;
        yg2Var.setDrawBackgroundAsArc(6);
        this.E = true;
    }

    public void setNum(int i) {
        this.d.setNum(i);
    }

    public void setOnCheckClickListener(View.OnClickListener onClickListener) {
        this.c.setOnClickListener(onClickListener);
    }
}
