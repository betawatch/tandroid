// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import java.util.List;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class n08 extends LinearLayout {
    public final n79[] a;
    public m08 b;
    public final Paint c;
    public final int d;
    public boolean e;
    public int f;
    public int h;
    public float n;
    public ValueAnimator r;

    /* JADX WARN: Multi-variable type inference failed */
    public n08(Context context, boolean z) {
        super(context);
        List list = t11.a;
        this.a = new n79[list.size() + 2];
        final byte b = 1;
        Paint paint = new Paint(1);
        this.c = paint;
        this.f = 1;
        this.h = -1;
        this.n = 0.0f;
        final byte b2 = 0;
        setOrientation(0);
        setGravity(16);
        setWillNotDraw(false);
        setClipToPadding(false);
        paint.setColor(822083583);
        this.d = list.size() - (!z ? 1 : 0);
        int i = 0;
        int i2 = 0;
        while (true) {
            List list2 = t11.a;
            if (i >= list2.size() + 2) {
                return;
            }
            n79[] n79VarArr = this.a;
            Object[] objArr = i == 0;
            Object[] objArr2 = i == list2.size() + 1;
            n79 n79Var = new n79(getContext());
            n79Var.setPadding(ol.M(objArr != false ? 0.0f : 8.0f), ol.M(8.0f), ol.M(objArr2 != false ? 0.0f : 8.0f), ol.M(8.0f));
            n79Var.setLayoutParams(sye.l(1.0f, 0, 40));
            n79Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            n79VarArr[i2] = n79Var;
            if (i == 0) {
                this.a[i2].setOnClickListener(new View.OnClickListener(this) { // from class: l08
                    public final /* synthetic */ n08 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        n08 n08Var = this.b;
                        switch (b3) {
                            case 0:
                                n08Var.b.a();
                                break;
                            default:
                                n08Var.b.z();
                                break;
                        }
                    }
                });
            } else if (i > 0 && i <= list2.size()) {
                t11 t11Var = (t11) list2.get(i - 1);
                if (z || !(t11Var instanceof n11)) {
                    this.a[i2].f(t11Var.d(), 28, 28, null);
                    this.a[i2].setOnClickListener(new he((Object) this, i2, (Object) t11Var, (byte) 11));
                } else {
                    i++;
                }
            } else if (i == list2.size() + 1) {
                this.a[i2].setImageResource(R.drawable.msg_add);
                this.a[i2].setOnClickListener(new View.OnClickListener(this) { // from class: l08
                    public final /* synthetic */ n08 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        n08 n08Var = this.b;
                        switch (b3) {
                            case 0:
                                n08Var.b.a();
                                break;
                            default:
                                n08Var.b.z();
                                break;
                        }
                    }
                });
            }
            addView(this.a[i2]);
            i2++;
            i++;
        }
    }

    public final void a(int i) {
        if (i >= 0) {
            n79[] n79VarArr = this.a;
            if (i < n79VarArr.length) {
                if (this.r == null || this.h != i) {
                    n79 n79Var = n79VarArr[i];
                    if (n79Var != null) {
                        Drawable drawable = n79Var.getDrawable();
                        if (drawable instanceof k79) {
                            k79 k79Var = (k79) drawable;
                            k79Var.I(0);
                            k79Var.start();
                        }
                    }
                    ValueAnimator valueAnimator = this.r;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    if (this.f != i) {
                        if (this.e) {
                            this.e = false;
                            ol.M3(n79VarArr[this.d + 1], R.drawable.msg_add);
                        }
                        this.h = i;
                        this.n = 0.0f;
                        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
                        this.r = duration;
                        duration.setInterpolator(j63.f);
                        this.r.addUpdateListener(new lt7(this, (byte) 2));
                        this.r.addListener(new zd5((Object) this, (byte) 23));
                        this.r.start();
                    }
                }
            }
        }
    }

    public final void b(int i) {
        a(i);
        this.b.w().i(i - 1, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2 || motionEvent.getAction() == 1) {
            float x = motionEvent.getX();
            motionEvent.getY();
            for (int i = 1; i < getChildCount() - 1; i++) {
                View childAt = getChildAt(i);
                if (x >= childAt.getLeft() && x <= childAt.getRight()) {
                    if (this.r != null) {
                        if (this.h != i) {
                            a(i);
                            post(new cd(childAt, (byte) 3));
                            return true;
                        }
                    } else if (this.f != i) {
                        a(i);
                        post(new cd(childAt, (byte) 3));
                        return true;
                    }
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = this.f;
        n79[] n79VarArr = this.a;
        n79 n79Var = n79VarArr[i];
        int i2 = this.h;
        n79 n79Var2 = i2 != -1 ? n79VarArr[i2] : null;
        float f = 0.0f;
        float f2 = n79Var2 != null ? this.n : 0.0f;
        float f3 = 1.0f;
        if (f2 > 0.25f && f2 < 0.75f) {
            f3 = (f2 <= 0.25f || f2 >= 0.5f) ? ig4.x(0.75f, f2, 0.25f, 1.0f) : (0.5f - f2) / 0.25f;
        }
        float M = (ol.M(3.0f) * f3) + (Math.min((n79Var.getWidth() - n79Var.getPaddingLeft()) - n79Var.getPaddingRight(), (n79Var.getHeight() - n79Var.getPaddingTop()) - n79Var.getPaddingBottom()) / 2.0f) + ol.M(3.0f);
        float width = (n79Var.getWidth() / 2.0f) + n79Var.getX();
        int i3 = this.f;
        int i4 = this.d;
        float M2 = (i3 == i4 + 1 ? ol.M(4.0f) : 0.0f) + width;
        float width2 = n79Var2 != null ? (n79Var2.getWidth() / 2.0f) + n79Var2.getX() : 0.0f;
        int i5 = this.h;
        if (i5 != -1 && i5 == i4 + 1) {
            f = ol.M(4.0f);
        }
        canvas.drawCircle(ol.S1(M2, width2 + f, f2), (n79Var.getHeight() / 2.0f) + n79Var.getY(), M, this.c);
    }

    public void setDelegate(m08 m08Var) {
        this.b = m08Var;
    }

    public void setSelectedIndex(int i) {
        this.f = i;
        if (this.e) {
            this.e = false;
            ol.M3(this.a[this.d + 1], R.drawable.msg_add);
        }
        invalidate();
    }
}
