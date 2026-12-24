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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class hc8 extends LinearLayout {
    public final yj9[] a;
    public gc8 b;
    public final Paint c;
    public final int d;
    public boolean e;
    public int f;
    public int h;
    public float n;
    public ValueAnimator r;

    /* JADX WARN: Multi-variable type inference failed */
    public hc8(Context context, boolean z) {
        super(context);
        List list = v31.a;
        this.a = new yj9[list.size() + 2];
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
            List list2 = v31.a;
            if (i >= list2.size() + 2) {
                return;
            }
            yj9[] yj9VarArr = this.a;
            Object[] objArr = i == 0;
            Object[] objArr2 = i == list2.size() + 1;
            yj9 yj9Var = new yj9(getContext());
            yj9Var.setPadding(cn.M(objArr != false ? 0.0f : 8.0f), cn.M(8.0f), cn.M(objArr2 != false ? 0.0f : 8.0f), cn.M(8.0f));
            yj9Var.setLayoutParams(mgf.l(1.0f, 0, 40));
            yj9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            yj9VarArr[i2] = yj9Var;
            if (i == 0) {
                this.a[i2].setOnClickListener(new View.OnClickListener(this) { // from class: fc8
                    public final /* synthetic */ hc8 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        hc8 hc8Var = this.b;
                        switch (b3) {
                            case 0:
                                hc8Var.b.a();
                                break;
                            default:
                                hc8Var.b.z();
                                break;
                        }
                    }
                });
            } else if (i > 0 && i <= list2.size()) {
                v31 v31Var = (v31) list2.get(i - 1);
                if (z || !(v31Var instanceof p31)) {
                    this.a[i2].f(v31Var.d(), 28, 28, null);
                    this.a[i2].setOnClickListener(new wf((Object) this, i2, (Object) v31Var, (byte) 11));
                } else {
                    i++;
                }
            } else if (i == list2.size() + 1) {
                this.a[i2].setImageResource(R.drawable.msg_add);
                this.a[i2].setOnClickListener(new View.OnClickListener(this) { // from class: fc8
                    public final /* synthetic */ hc8 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        hc8 hc8Var = this.b;
                        switch (b3) {
                            case 0:
                                hc8Var.b.a();
                                break;
                            default:
                                hc8Var.b.z();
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
            yj9[] yj9VarArr = this.a;
            if (i < yj9VarArr.length) {
                if (this.r == null || this.h != i) {
                    yj9 yj9Var = yj9VarArr[i];
                    if (yj9Var != null) {
                        Drawable drawable = yj9Var.getDrawable();
                        if (drawable instanceof vj9) {
                            vj9 vj9Var = (vj9) drawable;
                            vj9Var.I(0);
                            vj9Var.start();
                        }
                    }
                    ValueAnimator valueAnimator = this.r;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    if (this.f != i) {
                        if (this.e) {
                            this.e = false;
                            cn.P3(yj9VarArr[this.d + 1], R.drawable.msg_add);
                        }
                        this.h = i;
                        this.n = 0.0f;
                        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
                        this.r = duration;
                        duration.setInterpolator(m93.f);
                        this.r.addUpdateListener(new bm6(this, (byte) 11));
                        this.r.addListener(new o58(this, (byte) 2));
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
        yj9[] yj9VarArr = this.a;
        yj9 yj9Var = yj9VarArr[i];
        int i2 = this.h;
        yj9 yj9Var2 = i2 != -1 ? yj9VarArr[i2] : null;
        float f = 0.0f;
        float f2 = yj9Var2 != null ? this.n : 0.0f;
        float f3 = 1.0f;
        if (f2 > 0.25f && f2 < 0.75f) {
            f3 = (f2 <= 0.25f || f2 >= 0.5f) ? rl4.y(0.75f, f2, 0.25f, 1.0f) : (0.5f - f2) / 0.25f;
        }
        float M = (cn.M(3.0f) * f3) + (Math.min((yj9Var.getWidth() - yj9Var.getPaddingLeft()) - yj9Var.getPaddingRight(), (yj9Var.getHeight() - yj9Var.getPaddingTop()) - yj9Var.getPaddingBottom()) / 2.0f) + cn.M(3.0f);
        float width = (yj9Var.getWidth() / 2.0f) + yj9Var.getX();
        int i3 = this.f;
        int i4 = this.d;
        float M2 = (i3 == i4 + 1 ? cn.M(4.0f) : 0.0f) + width;
        float width2 = yj9Var2 != null ? (yj9Var2.getWidth() / 2.0f) + yj9Var2.getX() : 0.0f;
        int i5 = this.h;
        if (i5 != -1 && i5 == i4 + 1) {
            f = cn.M(4.0f);
        }
        canvas.drawCircle(cn.V1(M2, width2 + f, f2), (yj9Var.getHeight() / 2.0f) + yj9Var.getY(), M, this.c);
    }

    public void setDelegate(gc8 gc8Var) {
        this.b = gc8Var;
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
