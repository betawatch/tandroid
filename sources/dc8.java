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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class dc8 extends LinearLayout {
    public final tj9[] a;
    public cc8 b;
    public final Paint c;
    public final int d;
    public boolean e;
    public int f;
    public int h;
    public float n;
    public ValueAnimator r;

    /* JADX WARN: Multi-variable type inference failed */
    public dc8(Context context, boolean z) {
        super(context);
        List list = p31.a;
        this.a = new tj9[list.size() + 2];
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
            List list2 = p31.a;
            if (i >= list2.size() + 2) {
                return;
            }
            tj9[] tj9VarArr = this.a;
            Object[] objArr = i == 0;
            Object[] objArr2 = i == list2.size() + 1;
            tj9 tj9Var = new tj9(getContext());
            tj9Var.setPadding(an.M(objArr != false ? 0.0f : 8.0f), an.M(8.0f), an.M(objArr2 != false ? 0.0f : 8.0f), an.M(8.0f));
            tj9Var.setLayoutParams(tzg.l(1.0f, 0, 40));
            tj9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            tj9VarArr[i2] = tj9Var;
            if (i == 0) {
                this.a[i2].setOnClickListener(new View.OnClickListener(this) { // from class: bc8
                    public final /* synthetic */ dc8 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        dc8 dc8Var = this.b;
                        switch (b3) {
                            case 0:
                                dc8Var.b.a();
                                break;
                            default:
                                dc8Var.b.z();
                                break;
                        }
                    }
                });
            } else if (i > 0 && i <= list2.size()) {
                p31 p31Var = (p31) list2.get(i - 1);
                if (z || !(p31Var instanceof j31)) {
                    this.a[i2].f(p31Var.d(), 28, 28, null);
                    this.a[i2].setOnClickListener(new vf((Object) this, i2, (Object) p31Var, (byte) 11));
                } else {
                    i++;
                }
            } else if (i == list2.size() + 1) {
                this.a[i2].setImageResource(R.drawable.msg_add);
                this.a[i2].setOnClickListener(new View.OnClickListener(this) { // from class: bc8
                    public final /* synthetic */ dc8 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        dc8 dc8Var = this.b;
                        switch (b3) {
                            case 0:
                                dc8Var.b.a();
                                break;
                            default:
                                dc8Var.b.z();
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
            tj9[] tj9VarArr = this.a;
            if (i < tj9VarArr.length) {
                if (this.r == null || this.h != i) {
                    tj9 tj9Var = tj9VarArr[i];
                    if (tj9Var != null) {
                        Drawable drawable = tj9Var.getDrawable();
                        if (drawable instanceof qj9) {
                            qj9 qj9Var = (qj9) drawable;
                            qj9Var.I(0);
                            qj9Var.start();
                        }
                    }
                    ValueAnimator valueAnimator = this.r;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    if (this.f != i) {
                        if (this.e) {
                            this.e = false;
                            an.Q3(tj9VarArr[this.d + 1], R.drawable.msg_add);
                        }
                        this.h = i;
                        this.n = 0.0f;
                        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
                        this.r = duration;
                        duration.setInterpolator(d93.f);
                        this.r.addUpdateListener(new lg6(this, (byte) 12));
                        this.r.addListener(new j58(this, (byte) 2));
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
        tj9[] tj9VarArr = this.a;
        tj9 tj9Var = tj9VarArr[i];
        int i2 = this.h;
        tj9 tj9Var2 = i2 != -1 ? tj9VarArr[i2] : null;
        float f = 0.0f;
        float f2 = tj9Var2 != null ? this.n : 0.0f;
        float f3 = 1.0f;
        if (f2 > 0.25f && f2 < 0.75f) {
            f3 = (f2 <= 0.25f || f2 >= 0.5f) ? kl4.y(0.75f, f2, 0.25f, 1.0f) : (0.5f - f2) / 0.25f;
        }
        float M = (an.M(3.0f) * f3) + (Math.min((tj9Var.getWidth() - tj9Var.getPaddingLeft()) - tj9Var.getPaddingRight(), (tj9Var.getHeight() - tj9Var.getPaddingTop()) - tj9Var.getPaddingBottom()) / 2.0f) + an.M(3.0f);
        float width = (tj9Var.getWidth() / 2.0f) + tj9Var.getX();
        int i3 = this.f;
        int i4 = this.d;
        float M2 = (i3 == i4 + 1 ? an.M(4.0f) : 0.0f) + width;
        float width2 = tj9Var2 != null ? (tj9Var2.getWidth() / 2.0f) + tj9Var2.getX() : 0.0f;
        int i5 = this.h;
        if (i5 != -1 && i5 == i4 + 1) {
            f = an.M(4.0f);
        }
        canvas.drawCircle(an.V1(M2, width2 + f, f2), (tj9Var.getHeight() / 2.0f) + tj9Var.getY(), M, this.c);
    }

    public void setDelegate(cc8 cc8Var) {
        this.b = cc8Var;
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
