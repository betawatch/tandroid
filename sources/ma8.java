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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ma8 extends FrameLayout {
    public static final Rect d0 = new Rect();
    public boolean E;
    public int F;
    public boolean G;
    public final boolean H;
    public lq6 I;
    public pq6 J;
    public final Paint K;
    public AnimatorSet L;
    public final wqb M;
    public isa N;
    public hsa O;
    public boolean P;
    public boolean Q;
    public long R;
    public boolean S;
    private Path T;
    public Bitmap U;
    public Float V;
    public float W;
    public final ia8 a;
    public ka8 a0;
    public final a46 b;
    public SpannableString b0;
    public final FrameLayout c;
    public SpannableString c0;
    public final vh2 d;
    public final ImageView e;
    public final TextView f;
    public final ja8 h;
    public AnimatorSet n;
    public boolean r;
    public boolean s;
    public final z48 w;
    public boolean x;
    public la8 y;

    public ma8(Context context, wqb wqbVar) {
        super(context);
        this.w = new z48(this, (byte) 7);
        this.H = true;
        this.K = new Paint();
        this.T = new Path();
        this.W = 1.0f;
        this.M = wqbVar;
        setWillNotDraw(false);
        a46 a46Var = new a46((byte) 8, context, this);
        this.b = a46Var;
        addView(a46Var, dve.c(80.0f, 80));
        ia8 ia8Var = new ia8(this, context);
        this.a = ia8Var;
        ia8Var.setBlurAllowed(true);
        a46Var.addView(ia8Var, dve.c(-1.0f, -1));
        ja8 ja8Var = new ja8(context, (byte) 0);
        ja8Var.b = new RectF();
        this.h = ja8Var;
        ja8Var.setWillNotDraw(false);
        ja8Var.setPadding(hm.L(5.0f), 0, hm.L(5.0f), 0);
        a46Var.addView(ja8Var, dve.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(R.drawable.play_mini_video);
        ja8Var.addView(imageView, dve.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextColor(-1);
        textView.setTypeface(hm.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        ja8Var.addView(textView, dve.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        vh2 vh2Var = new vh2(24, wqbVar, context);
        this.d = vh2Var;
        vh2Var.setDrawBackgroundAsArc(7);
        vh2Var.b(brb.W9, brb.X9, brb.V9);
        addView(vh2Var, dve.d(26, 26.0f, 51, 52.0f, 4.0f, 0.0f, 0.0f));
        vh2Var.setVisibility(0);
        setFocusable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        addView(frameLayout, dve.d(42, 42.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        this.F = hm.L(80.0f);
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
            a46 a46Var = this.b;
            if (z2) {
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.L = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(a46Var, (Property<a46, Float>) View.SCALE_X, z ? 0.787f : 1.0f), ObjectAnimator.ofFloat(a46Var, (Property<a46, Float>) View.SCALE_Y, z ? 0.787f : 1.0f));
                this.L.setDuration(200L);
                this.L.addListener(new kg4((byte) 20, this, z));
                this.L.start();
            } else {
                a46Var.setScaleX(z ? 0.787f : 1.0f);
                a46Var.setScaleY(z ? 0.787f : 1.0f);
            }
        }
        lq6 lq6Var = this.I;
        if (lq6Var != null && lq6Var.c() && a()) {
            z3 = true;
        }
        setHighQuality(z3);
    }

    public final void c(boolean z, Float f) {
        if (this.P != z) {
            boolean isLaidOut = isLaidOut();
            Bitmap bitmap = this.U;
            ia8 ia8Var = this.a;
            if (isLaidOut) {
                this.U = hm.H3(ia8Var);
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
            ia8Var.setHasBlur(z);
            ia8Var.invalidate();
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
            vh2 vh2Var = this.d;
            float f = vh2Var.a.q ? 0.787f : 1.0f;
            a46 a46Var = this.b;
            a46Var.setScaleX(f);
            a46Var.setScaleY(vh2Var.a.q ? 0.787f : 1.0f);
        }
    }

    public final void d(lq6 lq6Var, boolean z, boolean z2, boolean z3, boolean z4) {
        ka8 ka8Var;
        ArrayList arrayList;
        boolean z5 = false;
        this.x = false;
        lq6 lq6Var2 = this.I;
        z48 z48Var = this.w;
        if (lq6Var2 != null && lq6Var2 != lq6Var) {
            ArrayList arrayList2 = lq6Var2.a0;
            if (arrayList2 != null) {
                arrayList2.remove(z48Var);
            }
            if (lq6Var2.Z != null && ((arrayList = lq6Var2.a0) == null || arrayList.isEmpty())) {
                lq6.b0.cancelRunnable(lq6Var2.Z);
                lq6Var2.Z = null;
                lq6Var2.X = false;
            }
        }
        this.I = lq6Var;
        this.r = z3;
        this.s = z4;
        if (z4 && ((ka8Var = this.a0) == null || !((x62) ((yc1) ka8Var).b).s)) {
            lq6Var.j(z48Var, false);
        }
        lq6 lq6Var3 = this.I;
        boolean z6 = lq6Var3.b;
        ImageView imageView = this.e;
        TextView textView = this.f;
        ja8 ja8Var = this.h;
        ia8 ia8Var = this.a;
        if (z6 && !lq6Var3.d()) {
            ia8Var.r();
            ja8Var.setVisibility(0);
            imageView.setVisibility(0);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = hm.L(13.0f);
            textView.setText(hm.g0(this.I.E, false, false));
        } else if (this.I.c() && a()) {
            ja8Var.setVisibility(0);
            imageView.setVisibility(8);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = hm.L(0.0f);
            textView.setText(nd6.M0(2131745061, null));
        } else {
            imageView.setVisibility(8);
            ja8Var.setVisibility(4);
        }
        lq6 lq6Var4 = this.I;
        String str = lq6Var4.g;
        if (str != null) {
            ia8Var.p(str, null, brb.R4);
        } else {
            String str2 = lq6Var4.c;
            if (str2 != null) {
                ia8Var.p(str2, null, brb.R4);
            } else if (lq6Var4.I == null) {
                ia8Var.setImageDrawable(brb.R4);
            } else if (!lq6Var4.b || lq6Var4.d()) {
                lq6 lq6Var5 = this.I;
                ia8Var.s(lq6Var5.J, lq6Var5.K, true);
                ia8Var.p("thumb://" + this.I.C + ":" + this.I.I, null, brb.R4);
            } else {
                ia8Var.p("vthumb://" + this.I.C + ":" + this.I.I, null, brb.R4);
            }
        }
        boolean z7 = z2 && PhotoViewer.Q0(this.I.I);
        ia8Var.getImageReceiver().v0(!z7, true);
        this.d.setAlpha(z7 ? 0.0f : 1.0f);
        ja8Var.setAlpha(z7 ? 0.0f : 1.0f);
        requestLayout();
        setHasSpoiler(lq6Var.M);
        if (lq6Var.c() && a()) {
            z5 = true;
        }
        setHighQuality(z5);
        f(lq6Var.N, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(pq6 pq6Var) {
        ia8 ia8Var;
        this.x = false;
        this.J = pq6Var;
        this.r = false;
        Drawable drawable = this.H ? brb.R4 : getResources().getDrawable(R.drawable.nophotos);
        TLRPC.PhotoSize photoSize = pq6Var.M;
        ia8 ia8Var2 = this.a;
        if (photoSize != null) {
            ia8Var2.n(ep5.i(photoSize, pq6Var.K), null, drawable, pq6Var);
        } else {
            TLRPC.PhotoSize photoSize2 = pq6Var.L;
            if (photoSize2 != null) {
                ia8Var2.n(ep5.i(photoSize2, pq6Var.K), "80_80", drawable, pq6Var);
            } else {
                String str = pq6Var.c;
                if (str != null) {
                    ia8Var2.p(str, null, drawable);
                } else {
                    if (TextUtils.isEmpty(pq6Var.D)) {
                        TLRPC.Document document = pq6Var.J;
                        if (document != null) {
                            s67.J0(document);
                            TLRPC.VideoSize J0 = s67.J0(pq6Var.J);
                            TLRPC.Document document2 = pq6Var.J;
                            if (J0 != null) {
                                ia8Var2.i(1, -1L, ep5.d(J0, pq6Var.J), ep5.c(ad4.w(document2.thumbs, 90, false, null, false), pq6Var.J), pq6Var, null, "52_52", null);
                                ia8Var = ia8Var2;
                            } else {
                                ia8Var = ia8Var2;
                                ia8Var.n(ep5.c(ad4.w(document2.thumbs, op7.q5, false, null, false), pq6Var.J), null, drawable, pq6Var);
                            }
                        } else {
                            ia8Var = ia8Var2;
                            ia8Var.setImageDrawable(drawable);
                        }
                        boolean Q0 = PhotoViewer.Q0(pq6Var.g());
                        ia8Var.getImageReceiver().v0(!Q0, true);
                        this.d.setAlpha(!Q0 ? 0.0f : 1.0f);
                        this.h.setAlpha(Q0 ? 0.0f : 1.0f);
                        requestLayout();
                        setHasSpoiler(false);
                        setHighQuality(false);
                        f(0L, false);
                    }
                    ep5 g = ep5.g(pq6Var.D);
                    if (pq6Var.H && pq6Var.D.endsWith("mp4")) {
                        g.p = (byte) 2;
                    }
                    ia8Var2.n(g, null, drawable, pq6Var);
                }
            }
        }
        ia8Var = ia8Var2;
        boolean Q02 = PhotoViewer.Q0(pq6Var.g());
        ia8Var.getImageReceiver().v0(!Q02, true);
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
                do2 do2Var = new do2(R.drawable.star_small_inner, 0);
                do2Var.I = 0.7f;
                do2Var.J = 0.7f;
                SpannableString spannableString = this.b0;
                spannableString.setSpan(do2Var, 0, spannableString.length(), 33);
            }
            spannableStringBuilder.append((CharSequence) this.b0);
            spannableStringBuilder.append((CharSequence) "\u2009");
            if (z) {
                if (this.c0 == null) {
                    this.c0 = new SpannableString("l");
                    do2 do2Var2 = new do2(R.drawable.msg_mini_lock2, 0);
                    SpannableString spannableString2 = this.c0;
                    spannableString2.setSpan(do2Var2, 0, spannableString2.length(), 33);
                }
                spannableStringBuilder.append((CharSequence) this.c0);
            } else {
                spannableStringBuilder.append((CharSequence) Long.toString(j));
            }
        } else {
            spannableStringBuilder = null;
        }
        ia8 ia8Var = this.a;
        ia8Var.setBlurredText(spannableStringBuilder);
        ia8Var.invalidate();
        this.b.invalidate();
    }

    public final void g(boolean z) {
        vh2 vh2Var = this.d;
        float alpha = vh2Var.getAlpha();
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
        ja8 ja8Var = this.h;
        Property property = View.ALPHA;
        animatorSet3.playTogether(ObjectAnimator.ofFloat(ja8Var, (Property<ja8, Float>) property, fArr), ObjectAnimator.ofFloat(vh2Var, (Property<vh2, Float>) property, z ? 1.0f : 0.0f));
        this.n.addListener(new t88(this, b));
        this.n.start();
    }

    public vh2 getCheckBox() {
        return this.d;
    }

    public FrameLayout getCheckFrame() {
        return this.c;
    }

    public df0 getImageView() {
        return this.a;
    }

    public lq6 getPhotoEntry() {
        return this.I;
    }

    public float getScale() {
        return this.b.getScaleX();
    }

    public View getVideoInfoContainer() {
        return this.h;
    }

    public final void h(boolean z) {
        ia8 ia8Var;
        a46 a46Var = this.b;
        if (a46Var == null || (ia8Var = this.a) == null || ia8Var.getMeasuredHeight() <= 0 || ia8Var.getMeasuredWidth() <= 0) {
            return;
        }
        hsa hsaVar = this.O;
        if (z) {
            if (hsaVar == null) {
                this.O = hsa.e(a46Var);
            }
        } else if (hsaVar != null) {
            hsaVar.b(this);
            this.O = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        hsa hsaVar = this.O;
        if (hsaVar != null) {
            if (hsaVar.i) {
                this.O = hsa.e(this);
            } else {
                hsaVar.a(this);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        hsa hsaVar = this.O;
        if (hsaVar != null) {
            hsaVar.b(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        lq6 lq6Var;
        pq6 pq6Var;
        boolean z = this.d.a.q;
        ia8 ia8Var = this.a;
        if (!z && this.b.getScaleX() == 1.0f && ia8Var.getImageReceiver().E() && ia8Var.getImageReceiver().i1 == 1.0f && (((lq6Var = this.I) == null || !PhotoViewer.Q0(lq6Var.I)) && ((pq6Var = this.J) == null || !PhotoViewer.Q0(pq6Var.g())))) {
            return;
        }
        int v0 = brb.v0(brb.X9, this.M);
        Paint paint = this.K;
        paint.setColor(v0);
        canvas.drawRect(0.0f, 0.0f, ia8Var.getMeasuredWidth(), ia8Var.getMeasuredHeight(), paint);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder();
        lq6 lq6Var = this.I;
        if (lq6Var != null && lq6Var.h() && this.I.d()) {
            sb.append(nd6.M0(2131753923, null));
        } else {
            lq6 lq6Var2 = this.I;
            if (lq6Var2 == null || !lq6Var2.b) {
                sb.append(nd6.M0(2131753909, null));
            } else {
                sb.append(nd6.M0(2131753894, null) + ", " + nd6.z(this.I.E));
            }
        }
        if (this.I != null) {
            sb.append(". ");
            sb.append(nd6.D0().y0().format(this.I.D * 1000));
        }
        accessibilityNodeInfo.setText(sb);
        if (this.d.a.q) {
            accessibilityNodeInfo.setSelected(true);
        }
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_open_photo, nd6.M0(2131747512, null)));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.E) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.F, TLObject.FLAG_30), um8.E(2.0f, this.F, TLObject.FLAG_30));
            return;
        }
        if (this.G) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(hm.L(80.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L((this.r ? 0 : 6) + 80), TLObject.FLAG_30));
        } else {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(hm.L((this.r ? 0 : 6) + 80), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(80.0f), TLObject.FLAG_30));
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
                this.y.e(this);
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

    public void setDelegate(la8 la8Var) {
        this.y = la8Var;
    }

    public void setFastScrollDelegate(ka8 ka8Var) {
        this.a0 = ka8Var;
    }

    public void setHasSpoiler(boolean z) {
        c(z, null);
    }

    public void setHighQuality(boolean z) {
        boolean z2 = z && a();
        if (this.Q != z2) {
            this.Q = z2;
            lq6 lq6Var = this.I;
            if (lq6Var != null) {
                boolean z3 = lq6Var.b;
                ImageView imageView = this.e;
                ja8 ja8Var = this.h;
                TextView textView = this.f;
                if (z3 && !lq6Var.d()) {
                    this.a.r();
                    ja8Var.setVisibility(0);
                    imageView.setVisibility(0);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = hm.L(13.0f);
                    textView.setText(hm.g0(this.I.E, false, false));
                    return;
                }
                if (!this.I.c()) {
                    imageView.setVisibility(8);
                    ja8Var.setVisibility(4);
                } else {
                    ja8Var.setVisibility(0);
                    imageView.setVisibility(8);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = hm.L(0.0f);
                    textView.setText(nd6.M0(2131745061, null));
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
        vh2 vh2Var = this.d;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) vh2Var.getLayoutParams();
        layoutParams3.gravity = 53;
        layoutParams3.leftMargin = 0;
        int L = hm.L(5.0f);
        layoutParams3.topMargin = L;
        layoutParams3.rightMargin = L;
        vh2Var.setDrawBackgroundAsArc(6);
        this.E = true;
    }

    public void setNum(int i) {
        this.d.setNum(i);
    }

    public void setOnCheckClickListener(View.OnClickListener onClickListener) {
        this.c.setOnClickListener(onClickListener);
    }
}
