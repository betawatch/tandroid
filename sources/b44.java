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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class b44 extends View {
    public final Paint a;
    public final TextPaint b;
    public final ArrayList c;
    public float[] d;
    public z24 e;
    public final /* synthetic */ d44 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b44(d44 d44Var, Context context) {
        super(context);
        this.f = d44Var;
        Paint paint = new Paint(1);
        this.a = paint;
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        paint.setColor(436207615);
        textPaint.setTypeface(cn.r1("fonts/rcondensedbold.ttf"));
        textPaint.setTextSize(cn.O(21.3f));
        textPaint.setColor(-1);
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        boolean z = false;
        setPadding(0, 0, 0, 0);
        if (d44Var.A0(4)) {
            y34 y34Var = new y34(this, 4, R.drawable.msg_limit_links, xo6.M0(2131743889, null));
            int i = d44.B1;
            if (!hwc.h(d44Var.a).p()) {
                Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock3).mutate();
                y34Var.j = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(l8c.q1(0.6f, -1), PorterDuff.Mode.SRC_IN));
                Paint paint2 = new Paint(1);
                y34Var.n = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            arrayList.add(y34Var);
        }
        if (d44Var.A0(0)) {
            arrayList.add(new y34(this, 0, R.drawable.map_pin3, xo6.M0(2131743888, null)));
        }
        if (d44Var.A0(5)) {
            tkd tkdVar = ukd.b;
            y34[] y34VarArr = {null};
            StringBuilder sb = new StringBuilder();
            sb.append(tkdVar == null ? "🌤" : tkdVar.c);
            sb.append(" ");
            sb.append(tkdVar == null ? ukd.a() ? "24°C" : "72°F" : tkdVar.a());
            CharSequence m = u24.m(sb.toString(), textPaint.getFontMetricsInt(), false, null, 0);
            CharSequence charSequence = m;
            if (pq7.v1(d44Var.a).r4.K2.f) {
                charSequence = m;
                charSequence = m;
                if (hkf.d("android.permission.ACCESS_COARSE_LOCATION") && tkdVar == null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("___");
                    spannableStringBuilder.setSpan(new go6(cn.M(68.0f), this), 0, spannableStringBuilder.length(), 33);
                    y34VarArr[0] = new y34(this, spannableStringBuilder);
                    hkf.c(R.raw.permission_request_location, 2131746864, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new va((byte) 11, new va((byte) 10, new ww1(this, y34VarArr, (byte) 18), z), z));
                    charSequence = spannableStringBuilder;
                }
            }
            y34 y34Var2 = y34VarArr[0];
            arrayList.add(y34Var2 == null ? new y34(this, charSequence) : y34Var2);
        }
        if (d44Var.A0(6)) {
            arrayList.add(new y34(this, 6, R.drawable.filled_widget_captions, xo6.M0(2131743890, null)));
        }
        if (d44Var.A0(1)) {
            arrayList.add(new y34(this, 1, R.drawable.filled_widget_music, xo6.M0(2131743891, null)));
        }
        if (d44Var.A0(2)) {
            arrayList.add(new y34(this, 2, R.drawable.filled_premium_camera, xo6.M0(2131743887, null)));
        }
        if (d44Var.A0(3)) {
            arrayList.add(new a44(this));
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
                tk4.g(e, true);
            }
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            x34 x34Var = (x34) obj;
            int i4 = x34Var.e - 1;
            float[] fArr2 = this.d;
            float f = fArr2[i4];
            if (f > 0.0f) {
                fArr2[i4] = f + cn.M(10.0f);
            }
            float[] fArr3 = this.d;
            fArr3[i4] = fArr3[i4] + x34Var.h.f(false, x34Var.b);
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            x34 x34Var2 = (x34) obj2;
            x34Var2.a(canvas, ds1.x((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), this.d[x34Var2.e - 1], 2.0f, getPaddingLeft()) + x34Var2.d, dg9.y(48.0f, x34Var2.e - 1, cn.M(12.0f)));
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
            ((x34) obj).b(true);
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
            ((x34) obj).b(false);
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
            x34 x34Var = (x34) obj;
            x34Var.d = f;
            float M = x34Var.b + cn.M(10.0f) + f;
            if (M > paddingLeft) {
                i4++;
                x34Var.d = 0.0f;
                f = x34Var.b + cn.M(10.0f) + 0.0f;
            } else {
                f = M;
            }
            x34Var.e = i4;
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
            x34 x34Var2 = (x34) obj2;
            int i6 = x34Var2.e - 1;
            float[] fArr2 = this.d;
            float f2 = fArr2[i6];
            if (f2 > 0.0f) {
                fArr2[i6] = f2 + cn.M(10.0f);
            }
            float[] fArr3 = this.d;
            fArr3[i6] = fArr3[i6] + x34Var2.b;
        }
        setMeasuredDimension(size, dg9.y(12.0f, i4 - 1, dg9.y(36.0f, i4, cn.M(24.0f))));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        x34 x34Var;
        z24 z24Var;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                x34Var = null;
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            x34Var = (x34) obj;
            if (x34Var.f.contains(motionEvent.getX(), motionEvent.getY())) {
                break;
            }
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            x34 x34Var2 = (x34) obj2;
            if (x34Var2 != x34Var) {
                x34Var2.g.c(false);
            }
        }
        if (x34Var != null) {
            x34Var.g.c((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) ? false : true);
        }
        if (motionEvent.getAction() == 1 && x34Var != null && (z24Var = this.e) != null) {
            byte b = x34Var.a;
            d44 d44Var = z24Var.b;
            int i3 = d44.B1;
            d44Var.D0(b);
        }
        return x34Var != null;
    }
}
