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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class c68 extends LinearLayout {
    public final lc9[] a;
    public b68 b;
    public final Paint c;
    public final int d;
    public boolean e;
    public int f;
    public int h;
    public float n;
    public ValueAnimator r;

    /* JADX WARN: Multi-variable type inference failed */
    public c68(Context context, boolean z) {
        super(context);
        List list = o21.a;
        this.a = new lc9[list.size() + 2];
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
            List list2 = o21.a;
            if (i >= list2.size() + 2) {
                return;
            }
            lc9[] lc9VarArr = this.a;
            Object[] objArr = i == 0;
            Object[] objArr2 = i == list2.size() + 1;
            lc9 lc9Var = new lc9(getContext());
            lc9Var.setPadding(nm.M(objArr != false ? 0.0f : 8.0f), nm.M(8.0f), nm.M(objArr2 != false ? 0.0f : 8.0f), nm.M(8.0f));
            lc9Var.setLayoutParams(euh.l(1.0f, 0, 40));
            lc9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            lc9VarArr[i2] = lc9Var;
            if (i == 0) {
                this.a[i2].setOnClickListener(new View.OnClickListener(this) { // from class: a68
                    public final /* synthetic */ c68 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        c68 c68Var = this.b;
                        switch (b3) {
                            case 0:
                                c68Var.b.a();
                                break;
                            default:
                                c68Var.b.z();
                                break;
                        }
                    }
                });
            } else if (i > 0 && i <= list2.size()) {
                o21 o21Var = (o21) list2.get(i - 1);
                if (z || !(o21Var instanceof i21)) {
                    this.a[i2].f(o21Var.d(), 28, 28, null);
                    this.a[i2].setOnClickListener(new yf((Object) this, i2, (Object) o21Var, (byte) 11));
                } else {
                    i++;
                }
            } else if (i == list2.size() + 1) {
                this.a[i2].setImageResource(R.drawable.msg_add);
                this.a[i2].setOnClickListener(new View.OnClickListener(this) { // from class: a68
                    public final /* synthetic */ c68 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        c68 c68Var = this.b;
                        switch (b3) {
                            case 0:
                                c68Var.b.a();
                                break;
                            default:
                                c68Var.b.z();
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
            lc9[] lc9VarArr = this.a;
            if (i < lc9VarArr.length) {
                if (this.r == null || this.h != i) {
                    lc9 lc9Var = lc9VarArr[i];
                    if (lc9Var != null) {
                        Drawable drawable = lc9Var.getDrawable();
                        if (drawable instanceof ic9) {
                            ic9 ic9Var = (ic9) drawable;
                            ic9Var.I(0);
                            ic9Var.start();
                        }
                    }
                    ValueAnimator valueAnimator = this.r;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    if (this.f != i) {
                        if (this.e) {
                            this.e = false;
                            nm.Q3(lc9VarArr[this.d + 1], R.drawable.msg_add);
                        }
                        this.h = i;
                        this.n = 0.0f;
                        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
                        this.r = duration;
                        duration.setInterpolator(i63.f);
                        this.r.addUpdateListener(new na6(this, (byte) 12));
                        this.r.addListener(new my7(this, (byte) 3));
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
        lc9[] lc9VarArr = this.a;
        lc9 lc9Var = lc9VarArr[i];
        int i2 = this.h;
        lc9 lc9Var2 = i2 != -1 ? lc9VarArr[i2] : null;
        float f = 0.0f;
        float f2 = lc9Var2 != null ? this.n : 0.0f;
        float f3 = 1.0f;
        if (f2 > 0.25f && f2 < 0.75f) {
            f3 = (f2 <= 0.25f || f2 >= 0.5f) ? sh4.y(0.75f, f2, 0.25f, 1.0f) : (0.5f - f2) / 0.25f;
        }
        float M = (nm.M(3.0f) * f3) + (Math.min((lc9Var.getWidth() - lc9Var.getPaddingLeft()) - lc9Var.getPaddingRight(), (lc9Var.getHeight() - lc9Var.getPaddingTop()) - lc9Var.getPaddingBottom()) / 2.0f) + nm.M(3.0f);
        float width = (lc9Var.getWidth() / 2.0f) + lc9Var.getX();
        int i3 = this.f;
        int i4 = this.d;
        float M2 = (i3 == i4 + 1 ? nm.M(4.0f) : 0.0f) + width;
        float width2 = lc9Var2 != null ? (lc9Var2.getWidth() / 2.0f) + lc9Var2.getX() : 0.0f;
        int i5 = this.h;
        if (i5 != -1 && i5 == i4 + 1) {
            f = nm.M(4.0f);
        }
        canvas.drawCircle(nm.V1(M2, width2 + f, f2), (lc9Var.getHeight() / 2.0f) + lc9Var.getY(), M, this.c);
    }

    public void setDelegate(b68 b68Var) {
        this.b = b68Var;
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
