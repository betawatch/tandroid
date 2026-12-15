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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class g48 extends LinearLayout {
    public final jb9[] a;
    public f48 b;
    public final Paint c;
    public final int d;
    public boolean e;
    public int f;
    public int h;
    public float n;
    public ValueAnimator r;

    /* JADX WARN: Multi-variable type inference failed */
    public g48(Context context, boolean z) {
        super(context);
        List list = e21.a;
        this.a = new jb9[list.size() + 2];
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
            jb9[] jb9VarArr = this.a;
            Object[] objArr = i == 0;
            Object[] objArr2 = i == list2.size() + 1;
            jb9 jb9Var = new jb9(getContext());
            jb9Var.setPadding(bm.M(objArr != false ? 0.0f : 8.0f), bm.M(8.0f), bm.M(objArr2 != false ? 0.0f : 8.0f), bm.M(8.0f));
            jb9Var.setLayoutParams(l3f.l(1.0f, 0, 40));
            jb9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            jb9VarArr[i2] = jb9Var;
            if (i == 0) {
                this.a[i2].setOnClickListener(new View.OnClickListener(this) { // from class: d48
                    public final /* synthetic */ g48 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        g48 g48Var = this.b;
                        switch (b3) {
                            case 0:
                                g48Var.b.a();
                                break;
                            default:
                                g48Var.b.z();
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
                this.a[i2].setOnClickListener(new View.OnClickListener(this) { // from class: d48
                    public final /* synthetic */ g48 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        g48 g48Var = this.b;
                        switch (b3) {
                            case 0:
                                g48Var.b.a();
                                break;
                            default:
                                g48Var.b.z();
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
            jb9[] jb9VarArr = this.a;
            if (i < jb9VarArr.length) {
                if (this.r == null || this.h != i) {
                    jb9 jb9Var = jb9VarArr[i];
                    byte b = 0;
                    if (jb9Var != null) {
                        Drawable drawable = jb9Var.getDrawable();
                        if (drawable instanceof gb9) {
                            gb9 gb9Var = (gb9) drawable;
                            gb9Var.I(0);
                            gb9Var.start();
                        }
                    }
                    ValueAnimator valueAnimator = this.r;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    if (this.f != i) {
                        if (this.e) {
                            this.e = false;
                            bm.O3(jb9VarArr[this.d + 1], R.drawable.msg_add);
                        }
                        this.h = i;
                        this.n = 0.0f;
                        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
                        this.r = duration;
                        duration.setInterpolator(f73.f);
                        this.r.addUpdateListener(new vf6(this, (byte) 9));
                        this.r.addListener(new e48(this, b));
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
        jb9[] jb9VarArr = this.a;
        jb9 jb9Var = jb9VarArr[i];
        int i2 = this.h;
        jb9 jb9Var2 = i2 != -1 ? jb9VarArr[i2] : null;
        float f = 0.0f;
        float f2 = jb9Var2 != null ? this.n : 0.0f;
        float f3 = 1.0f;
        if (f2 > 0.25f && f2 < 0.75f) {
            f3 = (f2 <= 0.25f || f2 >= 0.5f) ? jo4.w(0.75f, f2, 0.25f, 1.0f) : (0.5f - f2) / 0.25f;
        }
        float M = (bm.M(3.0f) * f3) + (Math.min((jb9Var.getWidth() - jb9Var.getPaddingLeft()) - jb9Var.getPaddingRight(), (jb9Var.getHeight() - jb9Var.getPaddingTop()) - jb9Var.getPaddingBottom()) / 2.0f) + bm.M(3.0f);
        float width = (jb9Var.getWidth() / 2.0f) + jb9Var.getX();
        int i3 = this.f;
        int i4 = this.d;
        float M2 = (i3 == i4 + 1 ? bm.M(4.0f) : 0.0f) + width;
        float width2 = jb9Var2 != null ? (jb9Var2.getWidth() / 2.0f) + jb9Var2.getX() : 0.0f;
        int i5 = this.h;
        if (i5 != -1 && i5 == i4 + 1) {
            f = bm.M(4.0f);
        }
        canvas.drawCircle(bm.U1(M2, width2 + f, f2), (jb9Var.getHeight() / 2.0f) + jb9Var.getY(), M, this.c);
    }

    public void setDelegate(f48 f48Var) {
        this.b = f48Var;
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
