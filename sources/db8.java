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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class db8 extends LinearLayout {
    public final ti9[] a;
    public cb8 b;
    public final Paint c;
    public final int d;
    public boolean e;
    public int f;
    public int h;
    public float n;
    public ValueAnimator r;

    /* JADX WARN: Multi-variable type inference failed */
    public db8(Context context, boolean z) {
        super(context);
        List list = o31.a;
        this.a = new ti9[list.size() + 2];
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
            List list2 = o31.a;
            if (i >= list2.size() + 2) {
                return;
            }
            ti9[] ti9VarArr = this.a;
            Object[] objArr = i == 0;
            Object[] objArr2 = i == list2.size() + 1;
            ti9 ti9Var = new ti9(getContext());
            ti9Var.setPadding(an.M(objArr != false ? 0.0f : 8.0f), an.M(8.0f), an.M(objArr2 != false ? 0.0f : 8.0f), an.M(8.0f));
            ti9Var.setLayoutParams(hyg.l(1.0f, 0, 40));
            ti9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            ti9VarArr[i2] = ti9Var;
            if (i == 0) {
                this.a[i2].setOnClickListener(new View.OnClickListener(this) { // from class: bb8
                    public final /* synthetic */ db8 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        db8 db8Var = this.b;
                        switch (b3) {
                            case 0:
                                db8Var.b.a();
                                break;
                            default:
                                db8Var.b.z();
                                break;
                        }
                    }
                });
            } else if (i > 0 && i <= list2.size()) {
                o31 o31Var = (o31) list2.get(i - 1);
                if (z || !(o31Var instanceof i31)) {
                    this.a[i2].f(o31Var.d(), 28, 28, null);
                    this.a[i2].setOnClickListener(new vf((Object) this, i2, (Object) o31Var, (byte) 11));
                } else {
                    i++;
                }
            } else if (i == list2.size() + 1) {
                this.a[i2].setImageResource(R.drawable.msg_add);
                this.a[i2].setOnClickListener(new View.OnClickListener(this) { // from class: bb8
                    public final /* synthetic */ db8 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        db8 db8Var = this.b;
                        switch (b3) {
                            case 0:
                                db8Var.b.a();
                                break;
                            default:
                                db8Var.b.z();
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
            ti9[] ti9VarArr = this.a;
            if (i < ti9VarArr.length) {
                if (this.r == null || this.h != i) {
                    ti9 ti9Var = ti9VarArr[i];
                    if (ti9Var != null) {
                        Drawable drawable = ti9Var.getDrawable();
                        if (drawable instanceof qi9) {
                            qi9 qi9Var = (qi9) drawable;
                            qi9Var.I(0);
                            qi9Var.start();
                        }
                    }
                    ValueAnimator valueAnimator = this.r;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    if (this.f != i) {
                        if (this.e) {
                            this.e = false;
                            an.Q3(ti9VarArr[this.d + 1], R.drawable.msg_add);
                        }
                        this.h = i;
                        this.n = 0.0f;
                        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
                        this.r = duration;
                        duration.setInterpolator(c93.f);
                        this.r.addUpdateListener(new jg6(this, (byte) 12));
                        this.r.addListener(new v48(this, (byte) 2));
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
        ti9[] ti9VarArr = this.a;
        ti9 ti9Var = ti9VarArr[i];
        int i2 = this.h;
        ti9 ti9Var2 = i2 != -1 ? ti9VarArr[i2] : null;
        float f = 0.0f;
        float f2 = ti9Var2 != null ? this.n : 0.0f;
        float f3 = 1.0f;
        if (f2 > 0.25f && f2 < 0.75f) {
            f3 = (f2 <= 0.25f || f2 >= 0.5f) ? jl4.y(0.75f, f2, 0.25f, 1.0f) : (0.5f - f2) / 0.25f;
        }
        float M = (an.M(3.0f) * f3) + (Math.min((ti9Var.getWidth() - ti9Var.getPaddingLeft()) - ti9Var.getPaddingRight(), (ti9Var.getHeight() - ti9Var.getPaddingTop()) - ti9Var.getPaddingBottom()) / 2.0f) + an.M(3.0f);
        float width = (ti9Var.getWidth() / 2.0f) + ti9Var.getX();
        int i3 = this.f;
        int i4 = this.d;
        float M2 = (i3 == i4 + 1 ? an.M(4.0f) : 0.0f) + width;
        float width2 = ti9Var2 != null ? (ti9Var2.getWidth() / 2.0f) + ti9Var2.getX() : 0.0f;
        int i5 = this.h;
        if (i5 != -1 && i5 == i4 + 1) {
            f = an.M(4.0f);
        }
        canvas.drawCircle(an.V1(M2, width2 + f, f2), (ti9Var.getHeight() / 2.0f) + ti9Var.getY(), M, this.c);
    }

    public void setDelegate(cb8 cb8Var) {
        this.b = cb8Var;
    }

    public void setSelectedIndex(int i) {
        this.f = i;
        if (this.e) {
            this.e = false;
            an.Q3(this.a[this.d + 1], R.drawable.msg_add);
        }
        invalidate();
    }
}
