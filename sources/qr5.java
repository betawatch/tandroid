// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class qr5 extends FrameLayout {
    public final ac a;
    public final ImageView b;
    public View c;
    public AnimatorSet d;
    public Runnable e;
    public final byte f;
    public final boolean h;
    public float n;
    public float r;
    public int s;
    public long w;
    public boolean x;
    Path y;

    /* JADX WARN: Multi-variable type inference failed */
    public qr5(int i, f6c f6cVar, Context context, boolean z) {
        super(context);
        int i2;
        this.w = 2000L;
        this.f = i;
        this.h = z;
        ac acVar = new ac(context, (byte) 18);
        this.a = acVar;
        int i3 = j6c.ag;
        m7c.X(acVar, i3, f6cVar);
        acVar.setTextSize(1, 14.0f);
        acVar.setMaxLines(2);
        if (i == 7 || i == 8 || i == 9) {
            acVar.setMaxWidth(cm.M(310.0f));
        } else if (i == 4) {
            acVar.setMaxWidth(cm.M(280.0f));
        } else {
            acVar.setMaxWidth(cm.M(250.0f));
        }
        if (i == 3) {
            acVar.setGravity(19);
            int M = cm.M(5.0f);
            i2 = j6c.bg;
            ShapeDrawable Y = j6c.Y(M, j6c.u0(i2, f6cVar));
            i7c M2 = m7c.M(i2);
            acVar.setBackground(Y);
            m7c.j(acVar, Y, M2, null, f6cVar);
            acVar.setPadding(cm.M(10.0f), 0, cm.M(10.0f), 0);
            addView(acVar, zdf.d(-2, 30.0f, 51, 0.0f, z ? 6.0f : 0.0f, 0.0f, z ? 0.0f : 6.0f));
        } else {
            acVar.setGravity(51);
            int M3 = cm.M(10.0f);
            i2 = j6c.bg;
            ShapeDrawable Y2 = j6c.Y(M3, j6c.u0(i2, f6cVar));
            i7c M4 = m7c.M(i2);
            acVar.setBackground(Y2);
            m7c.j(acVar, Y2, M4, null, f6cVar);
            acVar.setPadding(cm.M(i == 0 ? 54.0f : 12.0f), cm.M(9.0f), cm.M(12.0f), cm.M(10.0f));
            addView(acVar, zdf.d(-2, -2.0f, 51, 0.0f, z ? 6.0f : 0.0f, 0.0f, z ? 0.0f : 6.0f));
        }
        if (i == 0) {
            acVar.setText(on6.M0(2131753748, null));
            ImageView imageView = new ImageView(context);
            imageView.setImageResource(R.drawable.tooltip_sound);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            m7c.s(imageView, i3, f6cVar, PorterDuff.Mode.MULTIPLY);
            addView(imageView, zdf.d(38, 34.0f, 51, 7.0f, 7.0f, 0.0f, 0.0f));
        }
        ImageView imageView2 = new ImageView(context);
        this.b = imageView2;
        imageView2.setImageResource(z ? R.drawable.tooltip_arrow_up : R.drawable.tooltip_arrow);
        m7c.s(imageView2, i2, f6cVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView2, zdf.d(14, 6.0f, (z ? 48 : 80) | 3, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a() {
        if (getTag() == null) {
            return;
        }
        setTag(null);
        Runnable runnable = this.e;
        if (runnable != null) {
            cm.r(runnable);
            this.e = null;
        }
        AnimatorSet animatorSet = this.d;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.d = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.d = animatorSet2;
        boolean z = this.x;
        byte b = 1;
        Property property = View.ALPHA;
        if (z) {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(this, (Property<qr5, Float>) property, 1.0f, 0.0f), ObjectAnimator.ofFloat(this, (Property<qr5, Float>) View.SCALE_Y, 1.0f, 0.5f), ObjectAnimator.ofFloat(this, (Property<qr5, Float>) View.SCALE_X, 1.0f, 0.5f));
            this.d.setDuration(150L);
            this.d.setInterpolator(i83.f);
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(this, (Property<qr5, Float>) property, 0.0f));
            this.d.setDuration(300L);
        }
        this.d.addListener(new mr5(this, b));
        this.d.start();
    }

    public final void b() {
        ac acVar = this.a;
        m7c.q(acVar);
        ImageView imageView = this.b;
        m7c.q(imageView);
        acVar.setTextColor(-1);
        imageView.setColorFilter(new PorterDuffColorFilter(-366530760, PorterDuff.Mode.MULTIPLY));
        byte b = this.f;
        acVar.setBackground(j6c.Y(cm.M((b == 7 || b == 8) ? 6.0f : 3.0f), -366530760));
    }

    public final void c(View view) {
        if (this.c == view || getTag() != null) {
            if (getTag() != null) {
                d(view);
                return;
            }
            return;
        }
        Runnable runnable = this.e;
        if (runnable != null) {
            cm.r(runnable);
            this.e = null;
        }
        d(view);
        this.c = view;
        AnimatorSet animatorSet = this.d;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.d = null;
        }
        setTag(1);
        byte b = 0;
        setVisibility(0);
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.d = animatorSet2;
        boolean z = this.x;
        Property property = View.ALPHA;
        if (z) {
            ImageView imageView = this.b;
            setPivotX((imageView.getMeasuredWidth() / 2.0f) + imageView.getX());
            setPivotY((imageView.getMeasuredHeight() / 2.0f) + imageView.getY());
            this.d.playTogether(ObjectAnimator.ofFloat(this, (Property<qr5, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this, (Property<qr5, Float>) View.SCALE_Y, 0.5f, 1.0f), ObjectAnimator.ofFloat(this, (Property<qr5, Float>) View.SCALE_X, 0.5f, 1.0f));
            this.d.setDuration(350L);
            this.d.setInterpolator(i83.h);
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(this, (Property<qr5, Float>) property, 0.0f, 1.0f));
            this.d.setDuration(300L);
        }
        this.d.addListener(new mr5(this, b));
        this.d.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0135, code lost:
    
        if (r3 < 0) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0151, code lost:
    
        r7 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x014f, code lost:
    
        if (r3 >= 0) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(View view) {
        int measuredWidth;
        int i;
        int i2;
        int measuredWidth2;
        Point point = cm.q;
        measure(View.MeasureSpec.makeMeasureSpec(point.x, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.x, TLObject.FLAG_31));
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int M = iArr[1] - cm.M(4.0f);
        boolean z = this.h;
        byte b = this.f;
        if (b == 4) {
            M += cm.M(4.0f);
        } else if (b == 6 && z) {
            M = le9.w(10.0f, getMeasuredHeight() + view.getMeasuredHeight(), M);
        } else {
            if (b != 7) {
                if (b == 8) {
                    if (!z) {
                        M -= cm.M(10.0f);
                    }
                }
            }
            M = le9.w(8.0f, getMeasuredHeight() + view.getMeasuredHeight(), M);
        }
        int i3 = 0;
        if (b != 8 || !z) {
            measuredWidth = b == 3 ? iArr[0] : (view.getMeasuredWidth() / 2) + iArr[0];
        } else if (view instanceof t3b) {
            t3b t3bVar = (t3b) view;
            Drawable rightDrawable = t3bVar.getRightDrawable();
            measuredWidth = (iArr[0] + (rightDrawable != null ? rightDrawable.getBounds().centerX() : t3bVar.getTextWidth() / 2)) - cm.M(8.0f);
        } else {
            measuredWidth = view instanceof TextView ? (((TextView) view).getMeasuredWidth() + iArr[0]) - cm.M(16.5f) : iArr[0];
        }
        View view2 = (View) getParent();
        view2.getLocationInWindow(iArr);
        int i4 = measuredWidth - iArr[0];
        int i5 = (M - iArr[1]) - this.s;
        int measuredWidth3 = view2.getMeasuredWidth();
        if (!z || b == 6 || b == 7 || b == 8) {
            float f = this.r;
            float measuredHeight = i5 - getMeasuredHeight();
            this.n = measuredHeight;
            setTranslationY(f + measuredHeight);
        } else {
            float f2 = this.r;
            float M2 = cm.M(44.0f);
            this.n = M2;
            setTranslationY(f2 + M2);
        }
        if (getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            i = ((ViewGroup.MarginLayoutParams) getLayoutParams()).leftMargin;
            i2 = ((ViewGroup.MarginLayoutParams) getLayoutParams()).rightMargin;
        } else {
            i = 0;
            i2 = 0;
        }
        ImageView imageView = this.b;
        if (b == 8 && !z) {
            i3 = (((measuredWidth3 - i) - i2) - getMeasuredWidth()) / 2;
        } else if (i4 > view2.getMeasuredWidth() / 2) {
            if (b == 3) {
                measuredWidth2 = (int) (measuredWidth3 - (getMeasuredWidth() * 1.5f));
            } else {
                i3 = (measuredWidth3 - getMeasuredWidth()) - (i2 + i);
            }
        } else if (b == 3) {
            measuredWidth2 = (i4 - (getMeasuredWidth() / 2)) - imageView.getMeasuredWidth();
        }
        setTranslationX(i3);
        float measuredWidth4 = (i4 - (i + i3)) - (imageView.getMeasuredWidth() / 2.0f);
        if (b == 7) {
            measuredWidth4 += cm.M(2.0f);
        }
        imageView.setTranslationX(measuredWidth4);
        if (i4 > view2.getMeasuredWidth() / 2) {
            if (measuredWidth4 < cm.M(10.0f)) {
                float M3 = measuredWidth4 - cm.M(10.0f);
                setTranslationX(getTranslationX() + M3);
                imageView.setTranslationX(measuredWidth4 - M3);
                return;
            }
            return;
        }
        if (measuredWidth4 > getMeasuredWidth() - cm.M(24.0f)) {
            float measuredWidth5 = (measuredWidth4 - getMeasuredWidth()) + cm.M(24.0f);
            setTranslationX(measuredWidth5);
            imageView.setTranslationX(measuredWidth4 - measuredWidth5);
        } else if (measuredWidth4 < cm.M(10.0f)) {
            float M4 = measuredWidth4 - cm.M(10.0f);
            setTranslationX(getTranslationX() + M4);
            imageView.setTranslationX(measuredWidth4 - M4);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    public float getBaseTranslationY() {
        return this.n;
    }

    public bf2 getMessageCell() {
        return null;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    public void setBottomOffset(int i) {
        this.s = i;
    }

    public void setExtraTranslationY(float f) {
        this.r = f;
        setTranslationY(f + this.n);
    }

    public void setOverrideText(String str) {
        this.a.setText(str);
    }

    public void setShowingDuration(long j) {
        this.w = j;
    }

    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
    }

    public void setUseScale(boolean z) {
        this.x = z;
    }

    public void setVisibleListener(nr5 nr5Var) {
    }

    public qr5(Context context, int i) {
        this(i, null, context, false);
    }
}
