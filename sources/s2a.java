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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public abstract class s2a extends View {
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

    public static void a(SpannableStringBuilder spannableStringBuilder, c1d c1dVar, boolean z) {
        int i = c1dVar == null ? 0 : c1dVar.views_count;
        if (i > 0) {
            spannableStringBuilder.append("d");
            spannableStringBuilder.setSpan(new jm2(R.drawable.msg_views, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
            spannableStringBuilder.append(" ").append((CharSequence) pm.p0(i, 0));
            if (c1dVar == null || c1dVar.reactions_count <= 0) {
                return;
            }
            spannableStringBuilder.append((CharSequence) (z ? "\n" : "  "));
            spannableStringBuilder.append("d");
            spannableStringBuilder.setSpan(new jm2(R.drawable.mini_like_filled, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
            spannableStringBuilder.append(" ").append((CharSequence) pm.p0(c1dVar.reactions_count, 0));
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
            ofFloat.addUpdateListener(new uf0(this, (byte) 11));
            this.Q.addListener(new yp8((Object) this, (byte) 21));
            this.Q.setInterpolator(q33.f);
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

    public r2a getCenteredImageReciever() {
        ArrayList arrayList = this.K;
        for (int i = 0; i < arrayList.size(); i++) {
            if (((r2a) arrayList.get(i)).b == this.O) {
                return (r2a) arrayList.get(i);
            }
        }
        return null;
    }

    public int getClosestPosition() {
        return this.O;
    }

    public float getFinalHeight() {
        return pm.M(180.0f);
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
            ((r2a) arrayList.get(i)).a.J();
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
        r2a r2aVar;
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
            float t = f11 < 0.0f ? s98.t(f, f2, i7 * 0.1f, f10) : vd4.A(f, f2, i7 * 0.1f, f10);
            if (t > getMeasuredWidth() || this.s + t < 0.0f) {
                arrayList = arrayList4;
                f4 = measuredWidth;
                f5 = f8;
                i2 = i5;
                f6 = 2.0f;
            } else {
                int i8 = 0;
                while (true) {
                    if (i8 >= arrayList4.size()) {
                        r2aVar = new r2a(this);
                        r2aVar.a(i6);
                        r2aVar.b = i6;
                        break;
                    } else {
                        if (((r2a) arrayList4.get(i8)).b == i6) {
                            r2aVar = (r2a) arrayList4.remove(i8);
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
                float z = vd4.z(f13, f12, 2.0f, t);
                float z2 = vd4.z(f15, f14, 2.0f, this.y);
                if (this.H == 0.0f || i6 == (i3 = this.O)) {
                    arrayList2 = arrayList3;
                    arrayList = arrayList4;
                    f5 = f8;
                    i2 = i5;
                    r2aVar.a.g0(z, z2, f13, f15);
                } else {
                    f5 = f8;
                    i2 = i5;
                    arrayList = arrayList4;
                    arrayList2 = arrayList3;
                    r2aVar.a.g0(pm.V1(getMeasuredWidth() * (i6 - i3), z, this.H), pm.V1(this.a, z2, this.H), pm.V1(this.b, f13, this.H), pm.V1(this.c, f15, this.H));
                }
                if (this.H == 1.0f || i6 != this.O) {
                    ImageReceiver imageReceiver = r2aVar.a;
                    imageReceiver.g(canvas);
                    if (r2aVar.c != null) {
                        int z3 = (int) dja.z(f2, 0.3f, 0.7f, 255.0f);
                        gradientDrawable.setAlpha(z3);
                        gradientDrawable.setBounds((int) imageReceiver.O0, (int) (imageReceiver.w() - pm.M(24.0f)), (int) imageReceiver.v(), ((int) imageReceiver.w()) + 2);
                        gradientDrawable.draw(canvas);
                        canvas.save();
                        f6 = 2.0f;
                        canvas.translate(imageReceiver.q() - (this.N / 2.0f), (imageReceiver.w() - pm.M(8.0f)) - r2aVar.c.getHeight());
                        r2aVar.d.setAlpha(z3);
                        r2aVar.c.draw(canvas);
                        canvas.restore();
                    } else {
                        f6 = 2.0f;
                    }
                    arrayList3 = arrayList2;
                } else {
                    arrayList3 = arrayList2;
                    f6 = 2.0f;
                }
                arrayList3.add(r2aVar);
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
            ((r2a) arrayList5.get(i9)).a.J();
        }
        arrayList5.clear();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        ArrayList arrayList = this.K;
        super.onMeasure(i, i2);
        this.n = pm.M(8.0f);
        int M = (int) (pm.M(180.0f) / 1.2f);
        this.r = M;
        int i3 = (int) ((M / 16.0f) * 9.0f);
        this.s = i3;
        float M2 = i3 - pm.M(8.0f);
        this.y = ((pm.M(180.0f) - this.r) / 2.0f) + pm.M(20.0f);
        d();
        if (this.x >= 0 && getMeasuredWidth() > 0) {
            this.O = -1;
            c(this.x, false, false);
            this.x = -1;
        }
        if (this.N != M2) {
            this.N = M2;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                ((r2a) arrayList.get(i4)).a(((r2a) arrayList.get(i4)).b);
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
