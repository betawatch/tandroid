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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class i38 extends LinearLayout {
    public final la9[] a;
    public h38 b;
    public final Paint c;
    public final int d;
    public boolean e;
    public int f;
    public int h;
    public float n;
    public ValueAnimator r;

    /* JADX WARN: Multi-variable type inference failed */
    public i38(Context context, boolean z) {
        super(context);
        List list = e21.a;
        this.a = new la9[list.size() + 2];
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
            List list2 = e21.a;
            if (i >= list2.size() + 2) {
                return;
            }
            la9[] la9VarArr = this.a;
            Object[] objArr = i == 0;
            Object[] objArr2 = i == list2.size() + 1;
            la9 la9Var = new la9(getContext());
            la9Var.setPadding(bm.M(objArr != false ? 0.0f : 8.0f), bm.M(8.0f), bm.M(objArr2 != false ? 0.0f : 8.0f), bm.M(8.0f));
            la9Var.setLayoutParams(k1f.l(1.0f, 0, 40));
            la9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            la9VarArr[i2] = la9Var;
            if (i == 0) {
                this.a[i2].setOnClickListener(new View.OnClickListener(this) { // from class: g38
                    public final /* synthetic */ i38 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        i38 i38Var = this.b;
                        switch (b3) {
                            case 0:
                                i38Var.b.a();
                                break;
                            default:
                                i38Var.b.z();
                                break;
                        }
                    }
                });
            } else if (i > 0 && i <= list2.size()) {
                e21 e21Var = (e21) list2.get(i - 1);
                if (z || !(e21Var instanceof y11)) {
                    this.a[i2].f(e21Var.d(), 28, 28, null);
                    this.a[i2].setOnClickListener(new ue((Object) this, i2, (Object) e21Var, (byte) 11));
                } else {
                    i++;
                }
            } else if (i == list2.size() + 1) {
                this.a[i2].setImageResource(R.drawable.msg_add);
                this.a[i2].setOnClickListener(new View.OnClickListener(this) { // from class: g38
                    public final /* synthetic */ i38 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        i38 i38Var = this.b;
                        switch (b3) {
                            case 0:
                                i38Var.b.a();
                                break;
                            default:
                                i38Var.b.z();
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
            la9[] la9VarArr = this.a;
            if (i < la9VarArr.length) {
                if (this.r == null || this.h != i) {
                    la9 la9Var = la9VarArr[i];
                    if (la9Var != null) {
                        Drawable drawable = la9Var.getDrawable();
                        if (drawable instanceof ia9) {
                            ia9 ia9Var = (ia9) drawable;
                            ia9Var.I(0);
                            ia9Var.start();
                        }
                    }
                    ValueAnimator valueAnimator = this.r;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    if (this.f != i) {
                        if (this.e) {
                            this.e = false;
                            bm.O3(la9VarArr[this.d + 1], R.drawable.msg_add);
                        }
                        this.h = i;
                        this.n = 0.0f;
                        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
                        this.r = duration;
                        duration.setInterpolator(t63.f);
                        this.r.addUpdateListener(new oe6(this, (byte) 10));
                        this.r.addListener(new cx4((Object) this, (byte) 29));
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
        la9[] la9VarArr = this.a;
        la9 la9Var = la9VarArr[i];
        int i2 = this.h;
        la9 la9Var2 = i2 != -1 ? la9VarArr[i2] : null;
        float f = 0.0f;
        float f2 = la9Var2 != null ? this.n : 0.0f;
        float f3 = 1.0f;
        if (f2 > 0.25f && f2 < 0.75f) {
            f3 = (f2 <= 0.25f || f2 >= 0.5f) ? bh4.x(0.75f, f2, 0.25f, 1.0f) : (0.5f - f2) / 0.25f;
        }
        float M = (bm.M(3.0f) * f3) + (Math.min((la9Var.getWidth() - la9Var.getPaddingLeft()) - la9Var.getPaddingRight(), (la9Var.getHeight() - la9Var.getPaddingTop()) - la9Var.getPaddingBottom()) / 2.0f) + bm.M(3.0f);
        float width = (la9Var.getWidth() / 2.0f) + la9Var.getX();
        int i3 = this.f;
        int i4 = this.d;
        float M2 = (i3 == i4 + 1 ? bm.M(4.0f) : 0.0f) + width;
        float width2 = la9Var2 != null ? (la9Var2.getWidth() / 2.0f) + la9Var2.getX() : 0.0f;
        int i5 = this.h;
        if (i5 != -1 && i5 == i4 + 1) {
            f = bm.M(4.0f);
        }
        canvas.drawCircle(bm.U1(M2, width2 + f, f2), (la9Var.getHeight() / 2.0f) + la9Var.getY(), M, this.c);
    }

    public void setDelegate(h38 h38Var) {
        this.b = h38Var;
    }

    public void setSelectedIndex(int i) {
        this.f = i;
        if (this.e) {
            this.e = false;
            bm.O3(this.a[this.d + 1], R.drawable.msg_add);
        }
        invalidate();
    }
}
