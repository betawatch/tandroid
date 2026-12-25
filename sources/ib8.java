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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ib8 extends LinearLayout {
    public final yi9[] a;
    public hb8 b;
    public final Paint c;
    public final int d;
    public boolean e;
    public int f;
    public int h;
    public float n;
    public ValueAnimator r;

    /* JADX WARN: Multi-variable type inference failed */
    public ib8(Context context, boolean z) {
        super(context);
        List list = t31.a;
        this.a = new yi9[list.size() + 2];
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
            List list2 = t31.a;
            if (i >= list2.size() + 2) {
                return;
            }
            yi9[] yi9VarArr = this.a;
            Object[] objArr = i == 0;
            Object[] objArr2 = i == list2.size() + 1;
            yi9 yi9Var = new yi9(getContext());
            yi9Var.setPadding(cn.M(objArr != false ? 0.0f : 8.0f), cn.M(8.0f), cn.M(objArr2 != false ? 0.0f : 8.0f), cn.M(8.0f));
            yi9Var.setLayoutParams(eff.l(1.0f, 0, 40));
            yi9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            yi9VarArr[i2] = yi9Var;
            if (i == 0) {
                this.a[i2].setOnClickListener(new View.OnClickListener(this) { // from class: gb8
                    public final /* synthetic */ ib8 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        ib8 ib8Var = this.b;
                        switch (b3) {
                            case 0:
                                ib8Var.b.a();
                                break;
                            default:
                                ib8Var.b.z();
                                break;
                        }
                    }
                });
            } else if (i > 0 && i <= list2.size()) {
                t31 t31Var = (t31) list2.get(i - 1);
                if (z || !(t31Var instanceof n31)) {
                    this.a[i2].f(t31Var.d(), 28, 28, null);
                    this.a[i2].setOnClickListener(new wf((Object) this, i2, (Object) t31Var, (byte) 11));
                } else {
                    i++;
                }
            } else if (i == list2.size() + 1) {
                this.a[i2].setImageResource(R.drawable.msg_add);
                this.a[i2].setOnClickListener(new View.OnClickListener(this) { // from class: gb8
                    public final /* synthetic */ ib8 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        ib8 ib8Var = this.b;
                        switch (b3) {
                            case 0:
                                ib8Var.b.a();
                                break;
                            default:
                                ib8Var.b.z();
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
            yi9[] yi9VarArr = this.a;
            if (i < yi9VarArr.length) {
                if (this.r == null || this.h != i) {
                    yi9 yi9Var = yi9VarArr[i];
                    if (yi9Var != null) {
                        Drawable drawable = yi9Var.getDrawable();
                        if (drawable instanceof vi9) {
                            vi9 vi9Var = (vi9) drawable;
                            vi9Var.I(0);
                            vi9Var.start();
                        }
                    }
                    ValueAnimator valueAnimator = this.r;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    if (this.f != i) {
                        if (this.e) {
                            this.e = false;
                            cn.P3(yi9VarArr[this.d + 1], R.drawable.msg_add);
                        }
                        this.h = i;
                        this.n = 0.0f;
                        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
                        this.r = duration;
                        duration.setInterpolator(k93.f);
                        this.r.addUpdateListener(new qg6(this, (byte) 12));
                        this.r.addListener(new a58(this, (byte) 2));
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
                            post(new he(childAt, (byte) 3));
                            return true;
                        }
                    } else if (this.f != i) {
                        a(i);
                        post(new he(childAt, (byte) 3));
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
        yi9[] yi9VarArr = this.a;
        yi9 yi9Var = yi9VarArr[i];
        int i2 = this.h;
        yi9 yi9Var2 = i2 != -1 ? yi9VarArr[i2] : null;
        float f = 0.0f;
        float f2 = yi9Var2 != null ? this.n : 0.0f;
        float f3 = 1.0f;
        if (f2 > 0.25f && f2 < 0.75f) {
            f3 = (f2 <= 0.25f || f2 >= 0.5f) ? pl4.y(0.75f, f2, 0.25f, 1.0f) : (0.5f - f2) / 0.25f;
        }
        float M = (cn.M(3.0f) * f3) + (Math.min((yi9Var.getWidth() - yi9Var.getPaddingLeft()) - yi9Var.getPaddingRight(), (yi9Var.getHeight() - yi9Var.getPaddingTop()) - yi9Var.getPaddingBottom()) / 2.0f) + cn.M(3.0f);
        float width = (yi9Var.getWidth() / 2.0f) + yi9Var.getX();
        int i3 = this.f;
        int i4 = this.d;
        float M2 = (i3 == i4 + 1 ? cn.M(4.0f) : 0.0f) + width;
        float width2 = yi9Var2 != null ? (yi9Var2.getWidth() / 2.0f) + yi9Var2.getX() : 0.0f;
        int i5 = this.h;
        if (i5 != -1 && i5 == i4 + 1) {
            f = cn.M(4.0f);
        }
        canvas.drawCircle(cn.V1(M2, width2 + f, f2), (yi9Var.getHeight() / 2.0f) + yi9Var.getY(), M, this.c);
    }

    public void setDelegate(hb8 hb8Var) {
        this.b = hb8Var;
    }

    public void setSelectedIndex(int i) {
        this.f = i;
        if (this.e) {
            this.e = false;
            cn.P3(this.a[this.d + 1], R.drawable.msg_add);
        }
        invalidate();
    }
}
