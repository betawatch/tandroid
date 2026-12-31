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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class s18 extends LinearLayout {
    public final d79[] a;
    public r18 b;
    public final Paint c;
    public final int d;
    public boolean e;
    public int f;
    public int h;
    public float n;
    public ValueAnimator r;

    /* JADX WARN: Multi-variable type inference failed */
    public s18(Context context, boolean z) {
        super(context);
        List list = c21.a;
        this.a = new d79[list.size() + 2];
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
            List list2 = c21.a;
            if (i >= list2.size() + 2) {
                return;
            }
            d79[] d79VarArr = this.a;
            Object[] objArr = i == 0;
            Object[] objArr2 = i == list2.size() + 1;
            d79 d79Var = new d79(getContext());
            d79Var.setPadding(pm.M(objArr != false ? 0.0f : 8.0f), pm.M(8.0f), pm.M(objArr2 != false ? 0.0f : 8.0f), pm.M(8.0f));
            d79Var.setLayoutParams(g2i.l(1.0f, 0, 40));
            d79Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            d79VarArr[i2] = d79Var;
            if (i == 0) {
                this.a[i2].setOnClickListener(new View.OnClickListener(this) { // from class: q18
                    public final /* synthetic */ s18 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        s18 s18Var = this.b;
                        switch (b3) {
                            case 0:
                                s18Var.b.a();
                                break;
                            default:
                                s18Var.b.z();
                                break;
                        }
                    }
                });
            } else if (i > 0 && i <= list2.size()) {
                c21 c21Var = (c21) list2.get(i - 1);
                if (z || !(c21Var instanceof w11)) {
                    this.a[i2].f(c21Var.d(), 28, 28, null);
                    this.a[i2].setOnClickListener(new ag((Object) this, i2, (Object) c21Var, (byte) 11));
                } else {
                    i++;
                }
            } else if (i == list2.size() + 1) {
                this.a[i2].setImageResource(R.drawable.msg_add);
                this.a[i2].setOnClickListener(new View.OnClickListener(this) { // from class: q18
                    public final /* synthetic */ s18 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        s18 s18Var = this.b;
                        switch (b3) {
                            case 0:
                                s18Var.b.a();
                                break;
                            default:
                                s18Var.b.z();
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
            d79[] d79VarArr = this.a;
            if (i < d79VarArr.length) {
                if (this.r == null || this.h != i) {
                    d79 d79Var = d79VarArr[i];
                    if (d79Var != null) {
                        Drawable drawable = d79Var.getDrawable();
                        if (drawable instanceof a79) {
                            a79 a79Var = (a79) drawable;
                            a79Var.I(0);
                            a79Var.start();
                        }
                    }
                    ValueAnimator valueAnimator = this.r;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    if (this.f != i) {
                        if (this.e) {
                            this.e = false;
                            pm.Q3(d79VarArr[this.d + 1], R.drawable.msg_add);
                        }
                        this.h = i;
                        this.n = 0.0f;
                        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
                        this.r = duration;
                        duration.setInterpolator(t43.f);
                        this.r.addUpdateListener(new c76(this, (byte) 12));
                        this.r.addListener(new eu7(this, (byte) 3));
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
                            post(new fe(childAt, (byte) 3));
                            return true;
                        }
                    } else if (this.f != i) {
                        a(i);
                        post(new fe(childAt, (byte) 3));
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
        d79[] d79VarArr = this.a;
        d79 d79Var = d79VarArr[i];
        int i2 = this.h;
        d79 d79Var2 = i2 != -1 ? d79VarArr[i2] : null;
        float f = 0.0f;
        float f2 = d79Var2 != null ? this.n : 0.0f;
        float f3 = 1.0f;
        if (f2 > 0.25f && f2 < 0.75f) {
            f3 = (f2 <= 0.25f || f2 >= 0.5f) ? of4.z(0.75f, f2, 0.25f, 1.0f) : (0.5f - f2) / 0.25f;
        }
        float M = (pm.M(3.0f) * f3) + (Math.min((d79Var.getWidth() - d79Var.getPaddingLeft()) - d79Var.getPaddingRight(), (d79Var.getHeight() - d79Var.getPaddingTop()) - d79Var.getPaddingBottom()) / 2.0f) + pm.M(3.0f);
        float width = (d79Var.getWidth() / 2.0f) + d79Var.getX();
        int i3 = this.f;
        int i4 = this.d;
        float M2 = (i3 == i4 + 1 ? pm.M(4.0f) : 0.0f) + width;
        float width2 = d79Var2 != null ? (d79Var2.getWidth() / 2.0f) + d79Var2.getX() : 0.0f;
        int i5 = this.h;
        if (i5 != -1 && i5 == i4 + 1) {
            f = pm.M(4.0f);
        }
        canvas.drawCircle(pm.V1(M2, width2 + f, f2), (d79Var.getHeight() / 2.0f) + d79Var.getY(), M, this.c);
    }

    public void setDelegate(r18 r18Var) {
        this.b = r18Var;
    }

    public void setSelectedIndex(int i) {
        this.f = i;
        if (this.e) {
            this.e = false;
            pm.Q3(this.a[this.d + 1], R.drawable.msg_add);
        }
        invalidate();
    }
}
