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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ty7 extends LinearLayout {
    public final s59[] a;
    public sy7 b;
    public final Paint c;
    public final int d;
    public boolean e;
    public int f;
    public int h;
    public float n;
    public ValueAnimator r;

    /* JADX WARN: Multi-variable type inference failed */
    public ty7(Context context, boolean z) {
        super(context);
        List list = w01.a;
        this.a = new s59[list.size() + 2];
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
            List list2 = w01.a;
            if (i >= list2.size() + 2) {
                return;
            }
            s59[] s59VarArr = this.a;
            Object[] objArr = i == 0;
            Object[] objArr2 = i == list2.size() + 1;
            s59 s59Var = new s59(getContext());
            s59Var.setPadding(hl.M(objArr != false ? 0.0f : 8.0f), hl.M(8.0f), hl.M(objArr2 != false ? 0.0f : 8.0f), hl.M(8.0f));
            s59Var.setLayoutParams(rwe.l(1.0f, 0, 40));
            s59Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            s59VarArr[i2] = s59Var;
            if (i == 0) {
                this.a[i2].setOnClickListener(new View.OnClickListener(this) { // from class: ry7
                    public final /* synthetic */ ty7 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        ty7 ty7Var = this.b;
                        switch (b3) {
                            case 0:
                                ty7Var.b.a();
                                break;
                            default:
                                ty7Var.b.z();
                                break;
                        }
                    }
                });
            } else if (i > 0 && i <= list2.size()) {
                w01 w01Var = (w01) list2.get(i - 1);
                if (z || !(w01Var instanceof q01)) {
                    this.a[i2].f(w01Var.d(), 28, 28, null);
                    this.a[i2].setOnClickListener(new ae((Object) this, i2, (Object) w01Var, (byte) 11));
                } else {
                    i++;
                }
            } else if (i == list2.size() + 1) {
                this.a[i2].setImageResource(R.drawable.msg_add);
                this.a[i2].setOnClickListener(new View.OnClickListener(this) { // from class: ry7
                    public final /* synthetic */ ty7 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        ty7 ty7Var = this.b;
                        switch (b3) {
                            case 0:
                                ty7Var.b.a();
                                break;
                            default:
                                ty7Var.b.z();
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
            s59[] s59VarArr = this.a;
            if (i < s59VarArr.length) {
                if (this.r == null || this.h != i) {
                    s59 s59Var = s59VarArr[i];
                    if (s59Var != null) {
                        Drawable drawable = s59Var.getDrawable();
                        if (drawable instanceof p59) {
                            p59 p59Var = (p59) drawable;
                            p59Var.H(0);
                            p59Var.start();
                        }
                    }
                    ValueAnimator valueAnimator = this.r;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    if (this.f != i) {
                        if (this.e) {
                            this.e = false;
                            hl.M3(s59VarArr[this.d + 1], R.drawable.msg_add);
                        }
                        this.h = i;
                        this.n = 0.0f;
                        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
                        this.r = duration;
                        duration.setInterpolator(v43.f);
                        this.r.addUpdateListener(new gi4((Object) this, (byte) 29));
                        this.r.addListener(new cf5((Object) this, (byte) 21));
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
                            post(new vc(childAt, (byte) 3));
                            return true;
                        }
                    } else if (this.f != i) {
                        a(i);
                        post(new vc(childAt, (byte) 3));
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
        s59[] s59VarArr = this.a;
        s59 s59Var = s59VarArr[i];
        int i2 = this.h;
        s59 s59Var2 = i2 != -1 ? s59VarArr[i2] : null;
        float f = 0.0f;
        float f2 = s59Var2 != null ? this.n : 0.0f;
        float f3 = 1.0f;
        if (f2 > 0.25f && f2 < 0.75f) {
            f3 = (f2 <= 0.25f || f2 >= 0.5f) ? se4.y(0.75f, f2, 0.25f, 1.0f) : (0.5f - f2) / 0.25f;
        }
        float M = (hl.M(3.0f) * f3) + (Math.min((s59Var.getWidth() - s59Var.getPaddingLeft()) - s59Var.getPaddingRight(), (s59Var.getHeight() - s59Var.getPaddingTop()) - s59Var.getPaddingBottom()) / 2.0f) + hl.M(3.0f);
        float width = (s59Var.getWidth() / 2.0f) + s59Var.getX();
        int i3 = this.f;
        int i4 = this.d;
        float M2 = (i3 == i4 + 1 ? hl.M(4.0f) : 0.0f) + width;
        float width2 = s59Var2 != null ? (s59Var2.getWidth() / 2.0f) + s59Var2.getX() : 0.0f;
        int i5 = this.h;
        if (i5 != -1 && i5 == i4 + 1) {
            f = hl.M(4.0f);
        }
        canvas.drawCircle(hl.S1(M2, width2 + f, f2), (s59Var.getHeight() / 2.0f) + s59Var.getY(), M, this.c);
    }

    public void setDelegate(sy7 sy7Var) {
        this.b = sy7Var;
    }

    public void setSelectedIndex(int i) {
        this.f = i;
        if (this.e) {
            this.e = false;
            hl.M3(this.a[this.d + 1], R.drawable.msg_add);
        }
        invalidate();
    }
}
