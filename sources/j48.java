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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class j48 extends LinearLayout {
    public final sa9[] a;
    public i48 b;
    public final Paint c;
    public final int d;
    public boolean e;
    public int f;
    public int h;
    public float n;
    public ValueAnimator r;

    /* JADX WARN: Multi-variable type inference failed */
    public j48(Context context, boolean z) {
        super(context);
        List list = n21.a;
        this.a = new sa9[list.size() + 2];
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
            List list2 = n21.a;
            if (i >= list2.size() + 2) {
                return;
            }
            sa9[] sa9VarArr = this.a;
            Object[] objArr = i == 0;
            Object[] objArr2 = i == list2.size() + 1;
            sa9 sa9Var = new sa9(getContext());
            sa9Var.setPadding(nm.M(objArr != false ? 0.0f : 8.0f), nm.M(8.0f), nm.M(objArr2 != false ? 0.0f : 8.0f), nm.M(8.0f));
            sa9Var.setLayoutParams(nqh.l(1.0f, 0, 40));
            sa9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            sa9VarArr[i2] = sa9Var;
            if (i == 0) {
                this.a[i2].setOnClickListener(new View.OnClickListener(this) { // from class: h48
                    public final /* synthetic */ j48 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        j48 j48Var = this.b;
                        switch (b3) {
                            case 0:
                                j48Var.b.a();
                                break;
                            default:
                                j48Var.b.z();
                                break;
                        }
                    }
                });
            } else if (i > 0 && i <= list2.size()) {
                n21 n21Var = (n21) list2.get(i - 1);
                if (z || !(n21Var instanceof h21)) {
                    this.a[i2].f(n21Var.d(), 28, 28, null);
                    this.a[i2].setOnClickListener(new yf((Object) this, i2, (Object) n21Var, (byte) 11));
                } else {
                    i++;
                }
            } else if (i == list2.size() + 1) {
                this.a[i2].setImageResource(R.drawable.msg_add);
                this.a[i2].setOnClickListener(new View.OnClickListener(this) { // from class: h48
                    public final /* synthetic */ j48 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        j48 j48Var = this.b;
                        switch (b3) {
                            case 0:
                                j48Var.b.a();
                                break;
                            default:
                                j48Var.b.z();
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
            sa9[] sa9VarArr = this.a;
            if (i < sa9VarArr.length) {
                if (this.r == null || this.h != i) {
                    sa9 sa9Var = sa9VarArr[i];
                    if (sa9Var != null) {
                        Drawable drawable = sa9Var.getDrawable();
                        if (drawable instanceof pa9) {
                            pa9 pa9Var = (pa9) drawable;
                            pa9Var.I(0);
                            pa9Var.start();
                        }
                    }
                    ValueAnimator valueAnimator = this.r;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    if (this.f != i) {
                        if (this.e) {
                            this.e = false;
                            nm.Q3(sa9VarArr[this.d + 1], R.drawable.msg_add);
                        }
                        this.h = i;
                        this.n = 0.0f;
                        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
                        this.r = duration;
                        duration.setInterpolator(h63.f);
                        this.r.addUpdateListener(new ja6(this, (byte) 12));
                        this.r.addListener(new gx7(this, (byte) 3));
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
                            post(new de(childAt, (byte) 3));
                            return true;
                        }
                    } else if (this.f != i) {
                        a(i);
                        post(new de(childAt, (byte) 3));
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
        sa9[] sa9VarArr = this.a;
        sa9 sa9Var = sa9VarArr[i];
        int i2 = this.h;
        sa9 sa9Var2 = i2 != -1 ? sa9VarArr[i2] : null;
        float f = 0.0f;
        float f2 = sa9Var2 != null ? this.n : 0.0f;
        float f3 = 1.0f;
        if (f2 > 0.25f && f2 < 0.75f) {
            f3 = (f2 <= 0.25f || f2 >= 0.5f) ? rh4.y(0.75f, f2, 0.25f, 1.0f) : (0.5f - f2) / 0.25f;
        }
        float M = (nm.M(3.0f) * f3) + (Math.min((sa9Var.getWidth() - sa9Var.getPaddingLeft()) - sa9Var.getPaddingRight(), (sa9Var.getHeight() - sa9Var.getPaddingTop()) - sa9Var.getPaddingBottom()) / 2.0f) + nm.M(3.0f);
        float width = (sa9Var.getWidth() / 2.0f) + sa9Var.getX();
        int i3 = this.f;
        int i4 = this.d;
        float M2 = (i3 == i4 + 1 ? nm.M(4.0f) : 0.0f) + width;
        float width2 = sa9Var2 != null ? (sa9Var2.getWidth() / 2.0f) + sa9Var2.getX() : 0.0f;
        int i5 = this.h;
        if (i5 != -1 && i5 == i4 + 1) {
            f = nm.M(4.0f);
        }
        canvas.drawCircle(nm.V1(M2, width2 + f, f2), (sa9Var.getHeight() / 2.0f) + sa9Var.getY(), M, this.c);
    }

    public void setDelegate(i48 i48Var) {
        this.b = i48Var;
    }

    public void setSelectedIndex(int i) {
        this.f = i;
        if (this.e) {
            this.e = false;
            nm.Q3(this.a[this.d + 1], R.drawable.msg_add);
        }
        invalidate();
    }
}
