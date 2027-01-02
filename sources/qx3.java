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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class qx3 extends View {
    public final Paint a;
    public final TextPaint b;
    public final ArrayList c;
    public float[] d;
    public qw3 e;
    public final /* synthetic */ sx3 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qx3(sx3 sx3Var, Context context) {
        super(context);
        this.f = sx3Var;
        Paint paint = new Paint(1);
        this.a = paint;
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        paint.setColor(436207615);
        textPaint.setTypeface(pm.r1("fonts/rcondensedbold.ttf"));
        textPaint.setTextSize(pm.O(21.3f));
        textPaint.setColor(-1);
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        boolean z = false;
        setPadding(0, 0, 0, 0);
        if (sx3Var.A0(4)) {
            nx3 nx3Var = new nx3(this, 4, R.drawable.msg_limit_links, md6.M0(2131743794, null));
            int i = sx3.B1;
            if (!yhf.h(sx3Var.a).p()) {
                Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock3).mutate();
                nx3Var.j = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(eve.q1(0.6f, -1), PorterDuff.Mode.SRC_IN));
                Paint paint2 = new Paint(1);
                nx3Var.n = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            arrayList.add(nx3Var);
        }
        if (sx3Var.A0(0)) {
            arrayList.add(new nx3(this, 0, R.drawable.map_pin3, md6.M0(2131743793, null)));
        }
        if (sx3Var.A0(5)) {
            w5g w5gVar = ofi.b;
            nx3[] nx3VarArr = {null};
            StringBuilder sb = new StringBuilder();
            sb.append(w5gVar == null ? "🌤" : w5gVar.c);
            sb.append(" ");
            sb.append(w5gVar == null ? ofi.a() ? "24°C" : "72°F" : w5gVar.a());
            CharSequence m = lw3.m(sb.toString(), textPaint.getFontMetricsInt(), false, null, 0);
            CharSequence charSequence = m;
            if (rd7.w1(sx3Var.a).r4.N2.f) {
                charSequence = m;
                charSequence = m;
                if (s6i.d("android.permission.ACCESS_COARSE_LOCATION") && w5gVar == null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("___");
                    spannableStringBuilder.setSpan(new hc6(pm.M(68.0f), this), 0, spannableStringBuilder.length(), 33);
                    nx3VarArr[0] = new nx3(this, spannableStringBuilder);
                    s6i.c(R.raw.permission_request_location, 2131746834, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new va(new va(new aw1(this, nx3VarArr, (byte) 17), z, (byte) 10), z, (byte) 11));
                    charSequence = spannableStringBuilder;
                }
            }
            nx3 nx3Var2 = nx3VarArr[0];
            arrayList.add(nx3Var2 == null ? new nx3(this, charSequence) : nx3Var2);
        }
        if (sx3Var.A0(6)) {
            arrayList.add(new nx3(this, 6, R.drawable.filled_widget_captions, md6.M0(2131743795, null)));
        }
        if (sx3Var.A0(1)) {
            arrayList.add(new nx3(this, 1, R.drawable.filled_widget_music, md6.M0(2131743796, null)));
        }
        if (sx3Var.A0(2)) {
            arrayList.add(new nx3(this, 2, R.drawable.filled_premium_camera, md6.M0(2131743792, null)));
        }
        if (sx3Var.A0(3)) {
            arrayList.add(new px3(this));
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
                xc4.g(e, true);
            }
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            mx3 mx3Var = (mx3) obj;
            int i4 = mx3Var.e - 1;
            float[] fArr2 = this.d;
            float f = fArr2[i4];
            if (f > 0.0f) {
                fArr2[i4] = f + pm.M(10.0f);
            }
            float[] fArr3 = this.d;
            fArr3[i4] = fArr3[i4] + mx3Var.h.f(false, mx3Var.b);
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            mx3 mx3Var2 = (mx3) obj2;
            mx3Var2.a(canvas, op1.x((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), this.d[mx3Var2.e - 1], 2.0f, getPaddingLeft()) + mx3Var2.d, s98.w(48.0f, mx3Var2.e - 1, pm.M(12.0f)));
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
            ((mx3) obj).b(true);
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
            ((mx3) obj).b(false);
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
            mx3 mx3Var = (mx3) obj;
            mx3Var.d = f;
            float M = mx3Var.b + pm.M(10.0f) + f;
            if (M > paddingLeft) {
                i4++;
                mx3Var.d = 0.0f;
                f = mx3Var.b + pm.M(10.0f) + 0.0f;
            } else {
                f = M;
            }
            mx3Var.e = i4;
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
            mx3 mx3Var2 = (mx3) obj2;
            int i6 = mx3Var2.e - 1;
            float[] fArr2 = this.d;
            float f2 = fArr2[i6];
            if (f2 > 0.0f) {
                fArr2[i6] = f2 + pm.M(10.0f);
            }
            float[] fArr3 = this.d;
            fArr3[i6] = fArr3[i6] + mx3Var2.b;
        }
        setMeasuredDimension(size, s98.w(12.0f, i4 - 1, s98.w(36.0f, i4, pm.M(24.0f))));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        mx3 mx3Var;
        qw3 qw3Var;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                mx3Var = null;
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            mx3Var = (mx3) obj;
            if (mx3Var.f.contains(motionEvent.getX(), motionEvent.getY())) {
                break;
            }
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            mx3 mx3Var2 = (mx3) obj2;
            if (mx3Var2 != mx3Var) {
                mx3Var2.g.c(false);
            }
        }
        if (mx3Var != null) {
            mx3Var.g.c((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) ? false : true);
        }
        if (motionEvent.getAction() == 1 && mx3Var != null && (qw3Var = this.e) != null) {
            byte b = mx3Var.a;
            sx3 sx3Var = qw3Var.b;
            int i3 = sx3.B1;
            sx3Var.D0(b);
        }
        return mx3Var != null;
    }
}
