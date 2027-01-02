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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class cz7 extends LinearLayout {
    public final p39[] a;
    public bz7 b;
    public final Paint c;
    public final int d;
    public boolean e;
    public int f;
    public int h;
    public float n;
    public ValueAnimator r;

    /* JADX WARN: Multi-variable type inference failed */
    public cz7(Context context, boolean z) {
        super(context);
        List list = x11.a;
        this.a = new p39[list.size() + 2];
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
            List list2 = x11.a;
            if (i >= list2.size() + 2) {
                return;
            }
            p39[] p39VarArr = this.a;
            Object[] objArr = i == 0;
            Object[] objArr2 = i == list2.size() + 1;
            p39 p39Var = new p39(getContext());
            p39Var.setPadding(pm.M(objArr != false ? 0.0f : 8.0f), pm.M(8.0f), pm.M(objArr2 != false ? 0.0f : 8.0f), pm.M(8.0f));
            p39Var.setLayoutParams(f2i.l(1.0f, 0, 40));
            p39Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            p39VarArr[i2] = p39Var;
            if (i == 0) {
                this.a[i2].setOnClickListener(new View.OnClickListener(this) { // from class: az7
                    public final /* synthetic */ cz7 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        cz7 cz7Var = this.b;
                        switch (b3) {
                            case 0:
                                cz7Var.b.a();
                                break;
                            default:
                                cz7Var.b.z();
                                break;
                        }
                    }
                });
            } else if (i > 0 && i <= list2.size()) {
                x11 x11Var = (x11) list2.get(i - 1);
                if (z || !(x11Var instanceof r11)) {
                    this.a[i2].f(x11Var.d(), 28, 28, null);
                    this.a[i2].setOnClickListener(new ag((Object) this, i2, (Object) x11Var, (byte) 11));
                } else {
                    i++;
                }
            } else if (i == list2.size() + 1) {
                this.a[i2].setImageResource(R.drawable.msg_add);
                this.a[i2].setOnClickListener(new View.OnClickListener(this) { // from class: az7
                    public final /* synthetic */ cz7 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        cz7 cz7Var = this.b;
                        switch (b3) {
                            case 0:
                                cz7Var.b.a();
                                break;
                            default:
                                cz7Var.b.z();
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
            p39[] p39VarArr = this.a;
            if (i < p39VarArr.length) {
                if (this.r == null || this.h != i) {
                    p39 p39Var = p39VarArr[i];
                    if (p39Var != null) {
                        Drawable drawable = p39Var.getDrawable();
                        if (drawable instanceof n39) {
                            n39 n39Var = (n39) drawable;
                            n39Var.I(0);
                            n39Var.start();
                        }
                    }
                    ValueAnimator valueAnimator = this.r;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    if (this.f != i) {
                        if (this.e) {
                            this.e = false;
                            pm.Q3(p39VarArr[this.d + 1], R.drawable.msg_add);
                        }
                        this.h = i;
                        this.n = 0.0f;
                        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
                        this.r = duration;
                        duration.setInterpolator(q33.f);
                        this.r.addUpdateListener(new x46(this, (byte) 12));
                        this.r.addListener(new rr7(this, (byte) 3));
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
        p39[] p39VarArr = this.a;
        p39 p39Var = p39VarArr[i];
        int i2 = this.h;
        p39 p39Var2 = i2 != -1 ? p39VarArr[i2] : null;
        float f = 0.0f;
        float f2 = p39Var2 != null ? this.n : 0.0f;
        float f3 = 1.0f;
        if (f2 > 0.25f && f2 < 0.75f) {
            f3 = (f2 <= 0.25f || f2 >= 0.5f) ? vd4.z(0.75f, f2, 0.25f, 1.0f) : (0.5f - f2) / 0.25f;
        }
        float M = (pm.M(3.0f) * f3) + (Math.min((p39Var.getWidth() - p39Var.getPaddingLeft()) - p39Var.getPaddingRight(), (p39Var.getHeight() - p39Var.getPaddingTop()) - p39Var.getPaddingBottom()) / 2.0f) + pm.M(3.0f);
        float width = (p39Var.getWidth() / 2.0f) + p39Var.getX();
        int i3 = this.f;
        int i4 = this.d;
        float M2 = (i3 == i4 + 1 ? pm.M(4.0f) : 0.0f) + width;
        float width2 = p39Var2 != null ? (p39Var2.getWidth() / 2.0f) + p39Var2.getX() : 0.0f;
        int i5 = this.h;
        if (i5 != -1 && i5 == i4 + 1) {
            f = pm.M(4.0f);
        }
        canvas.drawCircle(pm.V1(M2, width2 + f, f2), (p39Var.getHeight() / 2.0f) + p39Var.getY(), M, this.c);
    }

    public void setDelegate(bz7 bz7Var) {
        this.b = bz7Var;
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
