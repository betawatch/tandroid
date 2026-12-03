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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class o08 extends LinearLayout {
    public final o79[] a;
    public n08 b;
    public final Paint c;
    public final int d;
    public boolean e;
    public int f;
    public int h;
    public float n;
    public ValueAnimator r;

    /* JADX WARN: Multi-variable type inference failed */
    public o08(Context context, boolean z) {
        super(context);
        List list = u11.a;
        this.a = new o79[list.size() + 2];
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
            List list2 = u11.a;
            if (i >= list2.size() + 2) {
                return;
            }
            o79[] o79VarArr = this.a;
            Object[] objArr = i == 0;
            Object[] objArr2 = i == list2.size() + 1;
            o79 o79Var = new o79(getContext());
            o79Var.setPadding(pl.M(objArr != false ? 0.0f : 8.0f), pl.M(8.0f), pl.M(objArr2 != false ? 0.0f : 8.0f), pl.M(8.0f));
            o79Var.setLayoutParams(sye.l(1.0f, 0, 40));
            o79Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            o79VarArr[i2] = o79Var;
            if (i == 0) {
                this.a[i2].setOnClickListener(new View.OnClickListener(this) { // from class: m08
                    public final /* synthetic */ o08 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        o08 o08Var = this.b;
                        switch (b3) {
                            case 0:
                                o08Var.b.a();
                                break;
                            default:
                                o08Var.b.z();
                                break;
                        }
                    }
                });
            } else if (i > 0 && i <= list2.size()) {
                u11 u11Var = (u11) list2.get(i - 1);
                if (z || !(u11Var instanceof o11)) {
                    this.a[i2].f(u11Var.d(), 28, 28, null);
                    this.a[i2].setOnClickListener(new ie((Object) this, i2, (Object) u11Var, (byte) 11));
                } else {
                    i++;
                }
            } else if (i == list2.size() + 1) {
                this.a[i2].setImageResource(R.drawable.msg_add);
                this.a[i2].setOnClickListener(new View.OnClickListener(this) { // from class: m08
                    public final /* synthetic */ o08 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        o08 o08Var = this.b;
                        switch (b3) {
                            case 0:
                                o08Var.b.a();
                                break;
                            default:
                                o08Var.b.z();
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
            o79[] o79VarArr = this.a;
            if (i < o79VarArr.length) {
                if (this.r == null || this.h != i) {
                    o79 o79Var = o79VarArr[i];
                    if (o79Var != null) {
                        Drawable drawable = o79Var.getDrawable();
                        if (drawable instanceof l79) {
                            l79 l79Var = (l79) drawable;
                            l79Var.I(0);
                            l79Var.start();
                        }
                    }
                    ValueAnimator valueAnimator = this.r;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    if (this.f != i) {
                        if (this.e) {
                            this.e = false;
                            pl.N3(o79VarArr[this.d + 1], R.drawable.msg_add);
                        }
                        this.h = i;
                        this.n = 0.0f;
                        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
                        this.r = duration;
                        duration.setInterpolator(k63.f);
                        this.r.addUpdateListener(new mt7(this, (byte) 2));
                        this.r.addListener(new be5((Object) this, (byte) 23));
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
                            post(new dd(childAt, (byte) 3));
                            return true;
                        }
                    } else if (this.f != i) {
                        a(i);
                        post(new dd(childAt, (byte) 3));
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
        o79[] o79VarArr = this.a;
        o79 o79Var = o79VarArr[i];
        int i2 = this.h;
        o79 o79Var2 = i2 != -1 ? o79VarArr[i2] : null;
        float f = 0.0f;
        float f2 = o79Var2 != null ? this.n : 0.0f;
        float f3 = 1.0f;
        if (f2 > 0.25f && f2 < 0.75f) {
            f3 = (f2 <= 0.25f || f2 >= 0.5f) ? en4.w(0.75f, f2, 0.25f, 1.0f) : (0.5f - f2) / 0.25f;
        }
        float M = (pl.M(3.0f) * f3) + (Math.min((o79Var.getWidth() - o79Var.getPaddingLeft()) - o79Var.getPaddingRight(), (o79Var.getHeight() - o79Var.getPaddingTop()) - o79Var.getPaddingBottom()) / 2.0f) + pl.M(3.0f);
        float width = (o79Var.getWidth() / 2.0f) + o79Var.getX();
        int i3 = this.f;
        int i4 = this.d;
        float M2 = (i3 == i4 + 1 ? pl.M(4.0f) : 0.0f) + width;
        float width2 = o79Var2 != null ? (o79Var2.getWidth() / 2.0f) + o79Var2.getX() : 0.0f;
        int i5 = this.h;
        if (i5 != -1 && i5 == i4 + 1) {
            f = pl.M(4.0f);
        }
        canvas.drawCircle(pl.T1(M2, width2 + f, f2), (o79Var.getHeight() / 2.0f) + o79Var.getY(), M, this.c);
    }

    public void setDelegate(n08 n08Var) {
        this.b = n08Var;
    }

    public void setSelectedIndex(int i) {
        this.f = i;
        if (this.e) {
            this.e = false;
            pl.N3(this.a[this.d + 1], R.drawable.msg_add);
        }
        invalidate();
    }
}
