// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Scroller;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public abstract class eda extends View {
    public float H;
    public ArrayList I;
    public ArrayList J;
    public ArrayList K;
    public GradientDrawable L;
    public GestureDetector M;
    public float N;
    public int O;
    public boolean P;
    public ValueAnimator Q;
    public int a;
    public int b;
    public int c;
    public Scroller d;
    public float e;
    public float f;
    public float h;
    public int n;
    public int r;
    public int s;
    public boolean w;
    public int x;
    public float y;

    public static void a(SpannableStringBuilder spannableStringBuilder, vuc vucVar, boolean z) {
        int i = vucVar == null ? 0 : vucVar.views_count;
        if (i > 0) {
            spannableStringBuilder.append("d");
            spannableStringBuilder.setSpan(new to2(R.drawable.msg_views, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
            spannableStringBuilder.append(" ").append((CharSequence) nm.p0(i, 0));
            if (vucVar == null || vucVar.reactions_count <= 0) {
                return;
            }
            spannableStringBuilder.append((CharSequence) (z ? "\n" : "  "));
            spannableStringBuilder.append("d");
            spannableStringBuilder.setSpan(new to2(R.drawable.mini_like_filled, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
            spannableStringBuilder.append(" ").append((CharSequence) nm.p0(vucVar.reactions_count, 0));
        }
    }

    public abstract void b(int i);

    public final void c(int i, boolean z, boolean z2) {
        if ((this.O != i || z2) && getMeasuredHeight() > 0) {
            if (this.O != i) {
                this.O = i;
                b(i);
            }
            this.d.abortAnimation();
            this.P = false;
            ValueAnimator valueAnimator = this.Q;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.Q.cancel();
                this.Q = null;
            }
            if (!z) {
                this.e = (this.s / 2.0f) + ((-getMeasuredWidth()) / 2.0f) + ((r6 + this.n) * i);
                invalidate();
                return;
            }
            float f = (this.s / 2.0f) + ((-getMeasuredWidth()) / 2.0f) + ((r1 + this.n) * i);
            float f2 = this.e;
            if (f == f2) {
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.Q = ofFloat;
            ofFloat.addUpdateListener(new bg0(this, (byte) 11));
            this.Q.addListener(new by8((Object) this, (byte) 21));
            this.Q.setInterpolator(i63.f);
            this.Q.setDuration(200L);
            this.Q.start();
        }
    }

    public final void d() {
        int measuredWidth = getMeasuredWidth();
        int i = this.s;
        this.f = (-(measuredWidth - i)) / 2.0f;
        this.h = ((getMeasuredWidth() - this.s) / 2.0f) + (((this.I.size() * (i + this.n)) - this.n) - getMeasuredWidth());
    }

    public dda getCenteredImageReciever() {
        ArrayList arrayList = this.K;
        for (int i = 0; i < arrayList.size(); i++) {
            if (((dda) arrayList.get(i)).b == this.O) {
                return (dda) arrayList.get(i);
            }
        }
        return null;
    }

    public int getClosestPosition() {
        return this.O;
    }

    public float getFinalHeight() {
        return nm.M(180.0f);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.w = true;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        ArrayList arrayList = this.K;
        super.onDetachedFromWindow();
        this.w = false;
        for (int i = 0; i < arrayList.size(); i++) {
            ((dda) arrayList.get(i)).a.J();
        }
        arrayList.clear();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        float f2;
        float f3;
        ArrayList arrayList;
        float f4;
        float f5;
        int i2;
        float f6;
        dda ddaVar;
        ArrayList arrayList2;
        int i3;
        GradientDrawable gradientDrawable = this.L;
        ArrayList arrayList3 = this.K;
        ArrayList arrayList4 = this.J;
        super.onDraw(canvas);
        if (this.d.computeScrollOffset()) {
            this.e = r5.getCurrX();
            invalidate();
            this.P = true;
        } else if (this.P && (i = this.O) >= 0) {
            c(i, true, true);
        }
        float f7 = 2.0f;
        float measuredWidth = getMeasuredWidth() / 2.0f;
        arrayList4.clear();
        arrayList4.addAll(arrayList3);
        arrayList3.clear();
        int i4 = -1;
        float f8 = 2.1474836E9f;
        int i5 = -1;
        int i6 = 0;
        while (i6 < this.I.size()) {
            float f9 = -this.e;
            float f10 = f9 + ((this.n + r13) * i6);
            float f11 = ((this.s / f7) + f10) - measuredWidth;
            float abs = Math.abs(f11);
            int i7 = this.s;
            if (abs < i7) {
                float abs2 = Math.abs(f11);
                i7 = this.s;
                f = 1.0f;
                f2 = 1.0f - (abs2 / i7);
                f3 = (0.2f * f2) + 1.0f;
            } else {
                f = 1.0f;
                f2 = 0.0f;
                f3 = 1.0f;
            }
            if (i5 == i4 || abs < f8) {
                i5 = i6;
                f8 = abs;
            }
            float d = f11 < 0.0f ? y69.d(f, f2, i7 * 0.1f, f10) : sh4.z(f, f2, i7 * 0.1f, f10);
            if (d > getMeasuredWidth() || this.s + d < 0.0f) {
                arrayList = arrayList4;
                f4 = measuredWidth;
                f5 = f8;
                i2 = i5;
                f6 = 2.0f;
            } else {
                int i8 = 0;
                while (true) {
                    if (i8 >= arrayList4.size()) {
                        ddaVar = new dda(this);
                        ddaVar.a(i6);
                        ddaVar.b = i6;
                        break;
                    } else {
                        if (((dda) arrayList4.get(i8)).b == i6) {
                            ddaVar = (dda) arrayList4.remove(i8);
                            break;
                        }
                        i8++;
                    }
                }
                float f12 = this.s;
                float f13 = f12 * f3;
                float f14 = this.r;
                float f15 = f3 * f14;
                f4 = measuredWidth;
                float y = sh4.y(f13, f12, 2.0f, d);
                float y2 = sh4.y(f15, f14, 2.0f, this.y);
                if (this.H == 0.0f || i6 == (i3 = this.O)) {
                    arrayList2 = arrayList3;
                    arrayList = arrayList4;
                    f5 = f8;
                    i2 = i5;
                    ddaVar.a.g0(y, y2, f13, f15);
                } else {
                    f5 = f8;
                    i2 = i5;
                    arrayList = arrayList4;
                    arrayList2 = arrayList3;
                    ddaVar.a.g0(nm.V1(getMeasuredWidth() * (i6 - i3), y, this.H), nm.V1(this.a, y2, this.H), nm.V1(this.b, f13, this.H), nm.V1(this.c, f15, this.H));
                }
                if (this.H == 1.0f || i6 != this.O) {
                    ImageReceiver imageReceiver = ddaVar.a;
                    imageReceiver.g(canvas);
                    if (ddaVar.c != null) {
                        int A = (int) mob.A(f2, 0.3f, 0.7f, 255.0f);
                        gradientDrawable.setAlpha(A);
                        gradientDrawable.setBounds((int) imageReceiver.O0, (int) (imageReceiver.w() - nm.M(24.0f)), (int) imageReceiver.v(), ((int) imageReceiver.w()) + 2);
                        gradientDrawable.draw(canvas);
                        canvas.save();
                        f6 = 2.0f;
                        canvas.translate(imageReceiver.q() - (this.N / 2.0f), (imageReceiver.w() - nm.M(8.0f)) - ddaVar.c.getHeight());
                        ddaVar.d.setAlpha(A);
                        ddaVar.c.draw(canvas);
                        canvas.restore();
                    } else {
                        f6 = 2.0f;
                    }
                    arrayList3 = arrayList2;
                } else {
                    arrayList3 = arrayList2;
                    f6 = 2.0f;
                }
                arrayList3.add(ddaVar);
            }
            i6++;
            f8 = f5;
            f7 = f6;
            measuredWidth = f4;
            i5 = i2;
            arrayList4 = arrayList;
            i4 = -1;
        }
        ArrayList arrayList5 = arrayList4;
        if (this.Q == null && this.O != i5) {
            this.O = i5;
            b(i5);
        }
        for (int i9 = 0; i9 < arrayList5.size(); i9++) {
            ((dda) arrayList5.get(i9)).a.J();
        }
        arrayList5.clear();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        ArrayList arrayList = this.K;
        super.onMeasure(i, i2);
        this.n = nm.M(8.0f);
        int M = (int) (nm.M(180.0f) / 1.2f);
        this.r = M;
        int i3 = (int) ((M / 16.0f) * 9.0f);
        this.s = i3;
        float M2 = i3 - nm.M(8.0f);
        this.y = ((nm.M(180.0f) - this.r) / 2.0f) + nm.M(20.0f);
        d();
        if (this.x >= 0 && getMeasuredWidth() > 0) {
            this.O = -1;
            c(this.x, false, false);
            this.x = -1;
        }
        if (this.N != M2) {
            this.N = M2;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                ((dda) arrayList.get(i4)).a(((dda) arrayList.get(i4)).b);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        this.M.onTouchEvent(motionEvent);
        if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.d.isFinished() && (i = this.O) >= 0) {
            c(i, true, true);
        }
        return true;
    }

    public void setProgressToOpen(float f) {
        if (this.H == f) {
            return;
        }
        this.H = f;
        invalidate();
    }
}
