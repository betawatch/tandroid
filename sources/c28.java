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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class c28 extends LinearLayout {
    public final g99[] a;
    public b28 b;
    public final Paint c;
    public final int d;
    public boolean e;
    public int f;
    public int h;
    public float n;
    public ValueAnimator r;

    /* JADX WARN: Multi-variable type inference failed */
    public c28(Context context, boolean z) {
        super(context);
        List list = z11.a;
        this.a = new g99[list.size() + 2];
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
            List list2 = z11.a;
            if (i >= list2.size() + 2) {
                return;
            }
            g99[] g99VarArr = this.a;
            Object[] objArr = i == 0;
            Object[] objArr2 = i == list2.size() + 1;
            g99 g99Var = new g99(getContext());
            g99Var.setPadding(ul.M(objArr != false ? 0.0f : 8.0f), ul.M(8.0f), ul.M(objArr2 != false ? 0.0f : 8.0f), ul.M(8.0f));
            g99Var.setLayoutParams(n0f.l(1.0f, 0, 40));
            g99Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            g99VarArr[i2] = g99Var;
            if (i == 0) {
                this.a[i2].setOnClickListener(new View.OnClickListener(this) { // from class: a28
                    public final /* synthetic */ c28 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        c28 c28Var = this.b;
                        switch (b3) {
                            case 0:
                                c28Var.b.a();
                                break;
                            default:
                                c28Var.b.z();
                                break;
                        }
                    }
                });
            } else if (i > 0 && i <= list2.size()) {
                z11 z11Var = (z11) list2.get(i - 1);
                if (z || !(z11Var instanceof t11)) {
                    this.a[i2].f(z11Var.d(), 28, 28, null);
                    this.a[i2].setOnClickListener(new oe((Object) this, i2, (Object) z11Var, (byte) 11));
                } else {
                    i++;
                }
            } else if (i == list2.size() + 1) {
                this.a[i2].setImageResource(R.drawable.msg_add);
                this.a[i2].setOnClickListener(new View.OnClickListener(this) { // from class: a28
                    public final /* synthetic */ c28 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        c28 c28Var = this.b;
                        switch (b3) {
                            case 0:
                                c28Var.b.a();
                                break;
                            default:
                                c28Var.b.z();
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
            g99[] g99VarArr = this.a;
            if (i < g99VarArr.length) {
                if (this.r == null || this.h != i) {
                    g99 g99Var = g99VarArr[i];
                    if (g99Var != null) {
                        Drawable drawable = g99Var.getDrawable();
                        if (drawable instanceof d99) {
                            d99 d99Var = (d99) drawable;
                            d99Var.I(0);
                            d99Var.start();
                        }
                    }
                    ValueAnimator valueAnimator = this.r;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    if (this.f != i) {
                        if (this.e) {
                            this.e = false;
                            ul.N3(g99VarArr[this.d + 1], R.drawable.msg_add);
                        }
                        this.h = i;
                        this.n = 0.0f;
                        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
                        this.r = duration;
                        duration.setInterpolator(n63.f);
                        this.r.addUpdateListener(new ud6(this, (byte) 6));
                        this.r.addListener(new xw4((Object) this, (byte) 27));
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
                            post(new gd(childAt, (byte) 3));
                            return true;
                        }
                    } else if (this.f != i) {
                        a(i);
                        post(new gd(childAt, (byte) 3));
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
        g99[] g99VarArr = this.a;
        g99 g99Var = g99VarArr[i];
        int i2 = this.h;
        g99 g99Var2 = i2 != -1 ? g99VarArr[i2] : null;
        float f = 0.0f;
        float f2 = g99Var2 != null ? this.n : 0.0f;
        float f3 = 1.0f;
        if (f2 > 0.25f && f2 < 0.75f) {
            f3 = (f2 <= 0.25f || f2 >= 0.5f) ? xg4.x(0.75f, f2, 0.25f, 1.0f) : (0.5f - f2) / 0.25f;
        }
        float M = (ul.M(3.0f) * f3) + (Math.min((g99Var.getWidth() - g99Var.getPaddingLeft()) - g99Var.getPaddingRight(), (g99Var.getHeight() - g99Var.getPaddingTop()) - g99Var.getPaddingBottom()) / 2.0f) + ul.M(3.0f);
        float width = (g99Var.getWidth() / 2.0f) + g99Var.getX();
        int i3 = this.f;
        int i4 = this.d;
        float M2 = (i3 == i4 + 1 ? ul.M(4.0f) : 0.0f) + width;
        float width2 = g99Var2 != null ? (g99Var2.getWidth() / 2.0f) + g99Var2.getX() : 0.0f;
        int i5 = this.h;
        if (i5 != -1 && i5 == i4 + 1) {
            f = ul.M(4.0f);
        }
        canvas.drawCircle(ul.T1(M2, width2 + f, f2), (g99Var.getHeight() / 2.0f) + g99Var.getY(), M, this.c);
    }

    public void setDelegate(b28 b28Var) {
        this.b = b28Var;
    }

    public void setSelectedIndex(int i) {
        this.f = i;
        if (this.e) {
            this.e = false;
            ul.N3(this.a[this.d + 1], R.drawable.msg_add);
        }
        invalidate();
    }
}
