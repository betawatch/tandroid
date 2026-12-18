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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ta8 extends LinearLayout {
    public final ei9[] a;
    public sa8 b;
    public final Paint c;
    public final int d;
    public boolean e;
    public int f;
    public int h;
    public float n;
    public ValueAnimator r;

    /* JADX WARN: Multi-variable type inference failed */
    public ta8(Context context, boolean z) {
        super(context);
        List list = v21.a;
        this.a = new ei9[list.size() + 2];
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
            List list2 = v21.a;
            if (i >= list2.size() + 2) {
                return;
            }
            ei9[] ei9VarArr = this.a;
            Object[] objArr = i == 0;
            Object[] objArr2 = i == list2.size() + 1;
            ei9 ei9Var = new ei9(getContext());
            ei9Var.setPadding(cm.M(objArr != false ? 0.0f : 8.0f), cm.M(8.0f), cm.M(objArr2 != false ? 0.0f : 8.0f), cm.M(8.0f));
            ei9Var.setLayoutParams(zdf.l(1.0f, 0, 40));
            ei9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            ei9VarArr[i2] = ei9Var;
            if (i == 0) {
                this.a[i2].setOnClickListener(new View.OnClickListener(this) { // from class: qa8
                    public final /* synthetic */ ta8 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        ta8 ta8Var = this.b;
                        switch (b3) {
                            case 0:
                                ta8Var.b.a();
                                break;
                            default:
                                ta8Var.b.z();
                                break;
                        }
                    }
                });
            } else if (i > 0 && i <= list2.size()) {
                v21 v21Var = (v21) list2.get(i - 1);
                if (z || !(v21Var instanceof p21)) {
                    this.a[i2].f(v21Var.d(), 28, 28, null);
                    this.a[i2].setOnClickListener(new ve((Object) this, i2, (Object) v21Var, (byte) 11));
                } else {
                    i++;
                }
            } else if (i == list2.size() + 1) {
                this.a[i2].setImageResource(R.drawable.msg_add);
                this.a[i2].setOnClickListener(new View.OnClickListener(this) { // from class: qa8
                    public final /* synthetic */ ta8 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        ta8 ta8Var = this.b;
                        switch (b3) {
                            case 0:
                                ta8Var.b.a();
                                break;
                            default:
                                ta8Var.b.z();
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
            ei9[] ei9VarArr = this.a;
            if (i < ei9VarArr.length) {
                if (this.r == null || this.h != i) {
                    ei9 ei9Var = ei9VarArr[i];
                    byte b = 0;
                    if (ei9Var != null) {
                        Drawable drawable = ei9Var.getDrawable();
                        if (drawable instanceof bi9) {
                            bi9 bi9Var = (bi9) drawable;
                            bi9Var.I(0);
                            bi9Var.start();
                        }
                    }
                    ValueAnimator valueAnimator = this.r;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    if (this.f != i) {
                        if (this.e) {
                            this.e = false;
                            cm.O3(ei9VarArr[this.d + 1], R.drawable.msg_add);
                        }
                        this.h = i;
                        this.n = 0.0f;
                        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
                        this.r = duration;
                        duration.setInterpolator(i83.f);
                        this.r.addUpdateListener(new yk6(this, (byte) 10));
                        this.r.addListener(new ra8(this, b));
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
        ei9[] ei9VarArr = this.a;
        ei9 ei9Var = ei9VarArr[i];
        int i2 = this.h;
        ei9 ei9Var2 = i2 != -1 ? ei9VarArr[i2] : null;
        float f = 0.0f;
        float f2 = ei9Var2 != null ? this.n : 0.0f;
        float f3 = 1.0f;
        if (f2 > 0.25f && f2 < 0.75f) {
            f3 = (f2 <= 0.25f || f2 >= 0.5f) ? nk4.y(0.75f, f2, 0.25f, 1.0f) : (0.5f - f2) / 0.25f;
        }
        float M = (cm.M(3.0f) * f3) + (Math.min((ei9Var.getWidth() - ei9Var.getPaddingLeft()) - ei9Var.getPaddingRight(), (ei9Var.getHeight() - ei9Var.getPaddingTop()) - ei9Var.getPaddingBottom()) / 2.0f) + cm.M(3.0f);
        float width = (ei9Var.getWidth() / 2.0f) + ei9Var.getX();
        int i3 = this.f;
        int i4 = this.d;
        float M2 = (i3 == i4 + 1 ? cm.M(4.0f) : 0.0f) + width;
        float width2 = ei9Var2 != null ? (ei9Var2.getWidth() / 2.0f) + ei9Var2.getX() : 0.0f;
        int i5 = this.h;
        if (i5 != -1 && i5 == i4 + 1) {
            f = cm.M(4.0f);
        }
        canvas.drawCircle(cm.U1(M2, width2 + f, f2), (ei9Var.getHeight() / 2.0f) + ei9Var.getY(), M, this.c);
    }

    public void setDelegate(sa8 sa8Var) {
        this.b = sa8Var;
    }

    public void setSelectedIndex(int i) {
        this.f = i;
        if (this.e) {
            this.e = false;
            cm.O3(this.a[this.d + 1], R.drawable.msg_add);
        }
        invalidate();
    }
}
