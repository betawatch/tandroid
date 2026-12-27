// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class v34 extends View {
    public final Paint a;
    public final TextPaint b;
    public final ArrayList c;
    public float[] d;
    public t24 e;
    public final /* synthetic */ x34 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v34(x34 x34Var, Context context) {
        super(context);
        this.f = x34Var;
        Paint paint = new Paint(1);
        this.a = paint;
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        paint.setColor(436207615);
        textPaint.setTypeface(an.r1("fonts/rcondensedbold.ttf"));
        textPaint.setTextSize(an.O(21.3f));
        textPaint.setColor(-1);
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        boolean z = false;
        setPadding(0, 0, 0, 0);
        if (x34Var.A0(4)) {
            s34 s34Var = new s34(this, 4, R.drawable.msg_limit_links, oo6.M0(2131743892, null));
            int i = x34.B1;
            if (!aee.h(x34Var.a).p()) {
                Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock3).mutate();
                s34Var.j = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(fqd.q1(0.6f, -1), PorterDuff.Mode.SRC_IN));
                Paint paint2 = new Paint(1);
                s34Var.n = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            arrayList.add(s34Var);
        }
        if (x34Var.A0(0)) {
            arrayList.add(new s34(this, 0, R.drawable.map_pin3, oo6.M0(2131743891, null)));
        }
        if (x34Var.A0(5)) {
            l2f l2fVar = m2f.b;
            s34[] s34VarArr = {null};
            StringBuilder sb = new StringBuilder();
            sb.append(l2fVar == null ? "🌤" : l2fVar.c);
            sb.append(" ");
            sb.append(l2fVar == null ? m2f.a() ? "24°C" : "72°F" : l2fVar.a());
            CharSequence m = o24.m(sb.toString(), textPaint.getFontMetricsInt(), false, null, 0);
            CharSequence charSequence = m;
            if (wp7.w1(x34Var.a).r4.L2.f) {
                charSequence = m;
                charSequence = m;
                if (a2h.d("android.permission.ACCESS_COARSE_LOCATION") && l2fVar == null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("___");
                    spannableStringBuilder.setSpan(new xn6(an.M(68.0f), this), 0, spannableStringBuilder.length(), 33);
                    s34VarArr[0] = new s34(this, spannableStringBuilder);
                    a2h.c(R.raw.permission_request_location, 2131746867, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new va((byte) 11, new va((byte) 10, new ow1(this, s34VarArr, (byte) 18), z), z));
                    charSequence = spannableStringBuilder;
                }
            }
            s34 s34Var2 = s34VarArr[0];
            arrayList.add(s34Var2 == null ? new s34(this, charSequence) : s34Var2);
        }
        if (x34Var.A0(6)) {
            arrayList.add(new s34(this, 6, R.drawable.filled_widget_captions, oo6.M0(2131743893, null)));
        }
        if (x34Var.A0(1)) {
            arrayList.add(new s34(this, 1, R.drawable.filled_widget_music, oo6.M0(2131743894, null)));
        }
        if (x34Var.A0(2)) {
            arrayList.add(new s34(this, 2, R.drawable.filled_premium_camera, oo6.M0(2131743890, null)));
        }
        if (x34Var.A0(3)) {
            arrayList.add(new u34(this));
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList = this.c;
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                float[] fArr = this.d;
                if (i2 >= fArr.length) {
                    break;
                }
                fArr[i2] = 0.0f;
                i2++;
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            r34 r34Var = (r34) obj;
            int i4 = r34Var.e - 1;
            float[] fArr2 = this.d;
            float f = fArr2[i4];
            if (f > 0.0f) {
                fArr2[i4] = f + an.M(10.0f);
            }
            float[] fArr3 = this.d;
            fArr3[i4] = fArr3[i4] + r34Var.h.f(false, r34Var.b);
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            r34 r34Var2 = (r34) obj2;
            r34Var2.a(canvas, wr1.x((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), this.d[r34Var2.e - 1], 2.0f, getPaddingLeft()) + r34Var2.d, dd9.x(48.0f, r34Var2.e - 1, an.M(12.0f)));
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((r34) obj).b(true);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((r34) obj).b(false);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        ArrayList arrayList = this.c;
        int size2 = arrayList.size();
        int i3 = 0;
        int i4 = 1;
        float f = 0.0f;
        int i5 = 0;
        while (i5 < size2) {
            Object obj = arrayList.get(i5);
            i5++;
            r34 r34Var = (r34) obj;
            r34Var.d = f;
            float M = r34Var.b + an.M(10.0f) + f;
            if (M > paddingLeft) {
                i4++;
                r34Var.d = 0.0f;
                f = r34Var.b + an.M(10.0f) + 0.0f;
            } else {
                f = M;
            }
            r34Var.e = i4;
        }
        float[] fArr = this.d;
        if (fArr == null || fArr.length != i4) {
            this.d = new float[i4];
        } else {
            Arrays.fill(fArr, 0.0f);
        }
        int size3 = arrayList.size();
        while (i3 < size3) {
            Object obj2 = arrayList.get(i3);
            i3++;
            r34 r34Var2 = (r34) obj2;
            int i6 = r34Var2.e - 1;
            float[] fArr2 = this.d;
            float f2 = fArr2[i6];
            if (f2 > 0.0f) {
                fArr2[i6] = f2 + an.M(10.0f);
            }
            float[] fArr3 = this.d;
            fArr3[i6] = fArr3[i6] + r34Var2.b;
        }
        setMeasuredDimension(size, dd9.x(12.0f, i4 - 1, dd9.x(36.0f, i4, an.M(24.0f))));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        r34 r34Var;
        t24 t24Var;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                r34Var = null;
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            r34Var = (r34) obj;
            if (r34Var.f.contains(motionEvent.getX(), motionEvent.getY())) {
                break;
            }
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            r34 r34Var2 = (r34) obj2;
            if (r34Var2 != r34Var) {
                r34Var2.g.c(false);
            }
        }
        if (r34Var != null) {
            r34Var.g.c((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) ? false : true);
        }
        if (motionEvent.getAction() == 1 && r34Var != null && (t24Var = this.e) != null) {
            byte b = r34Var.a;
            x34 x34Var = t24Var.b;
            int i3 = x34.B1;
            x34Var.D0(b);
        }
        return r34Var != null;
    }
}
