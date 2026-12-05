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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class le8 extends FrameLayout {
    public static final Rect f0 = new Rect();
    public boolean E;
    public int F;
    public boolean G;
    public final boolean H;
    public ws6 I;
    public at6 J;
    public final Paint K;
    public AnimatorSet L;
    public final hvb M;
    public swa N;
    public rwa O;
    public boolean P;
    public boolean Q;
    public long R;
    public boolean S;
    private Path T;
    public Bitmap U;
    public Float V;
    public float W;
    public final he8 a;
    public je8 a0;
    public final k66 b;
    public SpannableString b0;
    public final FrameLayout c;
    public SpannableString c0;
    public final di2 d;
    public int d0;
    public final ImageView e;
    public boolean e0;
    public final TextView f;
    public final ie8 h;
    public AnimatorSet n;
    public boolean r;
    public boolean s;
    public final s58 w;
    public boolean x;
    public ke8 y;

    public le8(Context context, hvb hvbVar) {
        super(context);
        this.w = new s58(this, (byte) 13);
        this.H = true;
        this.K = new Paint();
        this.T = new Path();
        this.W = 1.0f;
        this.d0 = -1;
        this.M = hvbVar;
        setWillNotDraw(false);
        k66 k66Var = new k66((byte) 8, context, this);
        this.b = k66Var;
        addView(k66Var, j0f.c(80.0f, 80));
        he8 he8Var = new he8(this, context);
        this.a = he8Var;
        he8Var.setBlurAllowed(true);
        k66Var.addView(he8Var, j0f.c(-1.0f, -1));
        ie8 ie8Var = new ie8(context, (byte) 0);
        ie8Var.b = new RectF();
        this.h = ie8Var;
        ie8Var.setWillNotDraw(false);
        ie8Var.setPadding(pl.M(5.0f), 0, pl.M(5.0f), 0);
        k66Var.addView(ie8Var, j0f.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(R.drawable.play_mini_video);
        ie8Var.addView(imageView, j0f.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextColor(-1);
        textView.setTypeface(pl.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        ie8Var.addView(textView, j0f.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        di2 di2Var = new di2(24, hvbVar, context);
        this.d = di2Var;
        di2Var.setDrawBackgroundAsArc(7);
        di2Var.b(lvb.W9, lvb.X9, lvb.V9);
        addView(di2Var, j0f.d(26, 26.0f, 51, 52.0f, 4.0f, 0.0f, 0.0f));
        di2Var.setVisibility(0);
        setFocusable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        addView(frameLayout, j0f.d(42, 42.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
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
            k66 k66Var = this.b;
            if (z2) {
                this.L = new AnimatorSet();
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(k66Var, (Property<k66, Float>) View.SCALE_X, z ? 0.787f : 1.0f);
                ofFloat.addUpdateListener(new pd6(this, (byte) 10));
                this.L.playTogether(ofFloat, ObjectAnimator.ofFloat(k66Var, (Property<k66, Float>) View.SCALE_Y, z ? 0.787f : 1.0f));
                this.L.setDuration(200L);
                this.L.addListener(new ki4((byte) 20, this, z));
                this.L.start();
            } else {
                k66Var.setScaleX(z ? 0.787f : 1.0f);
                k66Var.setScaleY(z ? 0.787f : 1.0f);
                a();
            }
        }
        ws6 ws6Var = this.I;
        if (ws6Var != null && ws6Var.c() && b()) {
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
            k66 k66Var = this.b;
            k66Var.setScaleX(f);
            k66Var.setScaleY(di2Var.a.q ? 0.787f : 1.0f);
            a();
        }
    }

    public final void d(boolean z, Float f) {
        if (this.P != z) {
            boolean isLaidOut = isLaidOut();
            Bitmap bitmap = this.U;
            he8 he8Var = this.a;
            if (isLaidOut) {
                this.U = pl.J3(he8Var);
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
            he8Var.setHasBlur(z);
            he8Var.invalidate();
            if (z) {
                i(z);
            }
        }
    }

    public final void e(ws6 ws6Var, boolean z, boolean z2, boolean z3, boolean z4) {
        je8 je8Var;
        ArrayList arrayList;
        boolean z5 = false;
        this.x = false;
        ws6 ws6Var2 = this.I;
        s58 s58Var = this.w;
        if (ws6Var2 != null && ws6Var2 != ws6Var) {
            ArrayList arrayList2 = ws6Var2.a0;
            if (arrayList2 != null) {
                arrayList2.remove(s58Var);
            }
            if (ws6Var2.Z != null && ((arrayList = ws6Var2.a0) == null || arrayList.isEmpty())) {
                ws6.b0.cancelRunnable(ws6Var2.Z);
                ws6Var2.Z = null;
                ws6Var2.X = false;
            }
        }
        this.I = ws6Var;
        this.r = z3;
        this.s = z4;
        if (z4 && ((je8Var = this.a0) == null || !((h72) ((se1) je8Var).b).s)) {
            ws6Var.j(s58Var, false);
        }
        ws6 ws6Var3 = this.I;
        boolean z6 = ws6Var3.b;
        ImageView imageView = this.e;
        TextView textView = this.f;
        ie8 ie8Var = this.h;
        he8 he8Var = this.a;
        if (z6 && !ws6Var3.d()) {
            he8Var.r();
            ie8Var.setVisibility(0);
            imageView.setVisibility(0);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = pl.M(13.0f);
            textView.setText(pl.h0(this.I.E, false, false));
        } else if (this.I.c() && b()) {
            ie8Var.setVisibility(0);
            imageView.setVisibility(8);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = pl.M(0.0f);
            textView.setText(ag6.M0(2131745037, null));
        } else {
            imageView.setVisibility(8);
            ie8Var.setVisibility(4);
        }
        ws6 ws6Var4 = this.I;
        String str = ws6Var4.g;
        if (str != null) {
            he8Var.p(str, null, lvb.R4);
        } else {
            String str2 = ws6Var4.c;
            if (str2 != null) {
                he8Var.p(str2, null, lvb.R4);
            } else if (ws6Var4.I == null) {
                he8Var.setImageDrawable(lvb.R4);
            } else if (!ws6Var4.b || ws6Var4.d()) {
                ws6 ws6Var5 = this.I;
                he8Var.s(ws6Var5.J, ws6Var5.K, true);
                he8Var.p("thumb://" + this.I.C + ":" + this.I.I, null, lvb.R4);
            } else {
                he8Var.p("vthumb://" + this.I.C + ":" + this.I.I, null, lvb.R4);
            }
        }
        boolean z7 = z2 && PhotoViewer.Q0(this.I.I);
        he8Var.getImageReceiver().v0(!z7, true);
        this.d.setAlpha(z7 ? 0.0f : 1.0f);
        ie8Var.setAlpha(z7 ? 0.0f : 1.0f);
        requestLayout();
        setHasSpoiler(ws6Var.M);
        if (ws6Var.c() && b()) {
            z5 = true;
        }
        setHighQuality(z5);
        g(ws6Var.N, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(at6 at6Var) {
        he8 he8Var;
        this.x = false;
        this.J = at6Var;
        this.r = false;
        Drawable drawable = this.H ? lvb.R4 : getResources().getDrawable(R.drawable.nophotos);
        TLRPC.PhotoSize photoSize = at6Var.M;
        he8 he8Var2 = this.a;
        if (photoSize != null) {
            he8Var2.n(lr5.i(photoSize, at6Var.K), null, drawable, at6Var);
        } else {
            TLRPC.PhotoSize photoSize2 = at6Var.L;
            if (photoSize2 != null) {
                he8Var2.n(lr5.i(photoSize2, at6Var.K), "80_80", drawable, at6Var);
            } else {
                String str = at6Var.c;
                if (str != null) {
                    he8Var2.p(str, null, drawable);
                } else {
                    if (TextUtils.isEmpty(at6Var.D)) {
                        TLRPC.Document document = at6Var.J;
                        if (document != null) {
                            e97.K0(document);
                            TLRPC.VideoSize K0 = e97.K0(at6Var.J);
                            TLRPC.Document document2 = at6Var.J;
                            if (K0 != null) {
                                he8Var2.h(1, -1L, lr5.d(K0, at6Var.J), lr5.c(ze4.x(document2.thumbs, 90, false, null, false), at6Var.J), at6Var, null, "52_52", null);
                                he8Var = he8Var2;
                            } else {
                                he8Var = he8Var2;
                                he8Var.n(lr5.c(ze4.x(document2.thumbs, rt7.q5, false, null, false), at6Var.J), null, drawable, at6Var);
                            }
                        } else {
                            he8Var = he8Var2;
                            he8Var.setImageDrawable(drawable);
                        }
                        boolean Q0 = PhotoViewer.Q0(at6Var.g());
                        he8Var.getImageReceiver().v0(!Q0, true);
                        this.d.setAlpha(!Q0 ? 0.0f : 1.0f);
                        this.h.setAlpha(Q0 ? 0.0f : 1.0f);
                        requestLayout();
                        setHasSpoiler(false);
                        setHighQuality(false);
                        g(0L, false);
                    }
                    lr5 g = lr5.g(at6Var.D);
                    if (at6Var.H && at6Var.D.endsWith("mp4")) {
                        g.p = (byte) 2;
                    }
                    he8Var2.n(g, null, drawable, at6Var);
                }
            }
        }
        he8Var = he8Var2;
        boolean Q02 = PhotoViewer.Q0(at6Var.g());
        he8Var.getImageReceiver().v0(!Q02, true);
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
        he8 he8Var = this.a;
        he8Var.setBlurredText(spannableStringBuilder);
        he8Var.invalidate();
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
        k66 k66Var = this.b;
        if (k66Var.getScaleX() == 1.0f && k66Var.getScaleY() == 1.0f) {
            return 0;
        }
        return mo2.k(lvb.v0(lvb.X9, this.M), this.d0);
    }

    public bf0 getImageView() {
        return this.a;
    }

    public ws6 getPhotoEntry() {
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
        float[] fArr = {z ? 1.0f : 0.0f};
        ie8 ie8Var = this.h;
        Property property = View.ALPHA;
        animatorSet3.playTogether(ObjectAnimator.ofFloat(ie8Var, (Property<ie8, Float>) property, fArr), ObjectAnimator.ofFloat(di2Var, (Property<di2, Float>) property, z ? 1.0f : 0.0f));
        this.n.addListener(new e58(this, (byte) 5));
        this.n.start();
    }

    public final void i(boolean z) {
        he8 he8Var;
        k66 k66Var = this.b;
        if (k66Var == null || (he8Var = this.a) == null || he8Var.getMeasuredHeight() <= 0 || he8Var.getMeasuredWidth() <= 0) {
            return;
        }
        rwa rwaVar = this.O;
        if (z) {
            if (rwaVar == null) {
                this.O = rwa.e(k66Var);
            }
        } else if (rwaVar != null) {
            rwaVar.b(this);
            this.O = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rwa rwaVar = this.O;
        if (rwaVar != null) {
            if (rwaVar.i) {
                this.O = rwa.e(this);
            } else {
                rwaVar.a(this);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rwa rwaVar = this.O;
        if (rwaVar != null) {
            rwaVar.b(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ws6 ws6Var;
        at6 at6Var;
        if (this.e0) {
            return;
        }
        if (this.d.a.q || this.b.getScaleX() != 1.0f || (((ws6Var = this.I) != null && PhotoViewer.Q0(ws6Var.I)) || ((at6Var = this.J) != null && PhotoViewer.Q0(at6Var.g())))) {
            int v0 = lvb.v0(lvb.X9, this.M);
            Paint paint = this.K;
            paint.setColor(v0);
            he8 he8Var = this.a;
            canvas.drawRect(0.0f, 0.0f, he8Var.getMeasuredWidth(), he8Var.getMeasuredHeight(), paint);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder();
        ws6 ws6Var = this.I;
        if (ws6Var != null && ws6Var.h() && this.I.d()) {
            sb.append(ag6.M0(2131753947, null));
        } else {
            ws6 ws6Var2 = this.I;
            if (ws6Var2 == null || !ws6Var2.b) {
                sb.append(ag6.M0(2131753933, null));
            } else {
                sb.append(ag6.M0(2131753918, null) + ", " + ag6.z(this.I.E));
            }
        }
        if (this.I != null) {
            sb.append(". ");
            sb.append(ag6.D0().y0().format(this.I.D * 1000));
        }
        accessibilityNodeInfo.setText(sb);
        if (this.d.a.q) {
            accessibilityNodeInfo.setSelected(true);
        }
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_open_photo, ag6.M0(2131747491, null)));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.E) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.F, TLObject.FLAG_30), xq8.E(2.0f, this.F, TLObject.FLAG_30));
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

    public void setDelegate(ke8 ke8Var) {
        this.y = ke8Var;
    }

    public void setFastScrollDelegate(je8 je8Var) {
        this.a0 = je8Var;
    }

    public void setHasSpoiler(boolean z) {
        d(z, null);
    }

    public void setHighQuality(boolean z) {
        boolean z2 = z && b();
        if (this.Q != z2) {
            this.Q = z2;
            ws6 ws6Var = this.I;
            if (ws6Var != null) {
                boolean z3 = ws6Var.b;
                ImageView imageView = this.e;
                ie8 ie8Var = this.h;
                TextView textView = this.f;
                if (z3 && !ws6Var.d()) {
                    this.a.r();
                    ie8Var.setVisibility(0);
                    imageView.setVisibility(0);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = pl.M(13.0f);
                    textView.setText(pl.h0(this.I.E, false, false));
                    return;
                }
                if (!this.I.c()) {
                    imageView.setVisibility(8);
                    ie8Var.setVisibility(4);
                } else {
                    ie8Var.setVisibility(0);
                    imageView.setVisibility(8);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = pl.M(0.0f);
                    textView.setText(ag6.M0(2131745037, null));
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
        int M = pl.M(5.0f);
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
