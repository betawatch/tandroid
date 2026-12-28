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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class t04 extends View {
    public final Paint a;
    public final TextPaint b;
    public final ArrayList c;
    public float[] d;
    public sz3 e;
    public final /* synthetic */ v04 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t04(v04 v04Var, Context context) {
        super(context);
        this.f = v04Var;
        Paint paint = new Paint(1);
        this.a = paint;
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        paint.setColor(436207615);
        textPaint.setTypeface(nm.r1("fonts/rcondensedbold.ttf"));
        textPaint.setTextSize(nm.O(21.3f));
        textPaint.setColor(-1);
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        boolean z = false;
        setPadding(0, 0, 0, 0);
        if (v04Var.A0(4)) {
            q04 q04Var = new q04(this, 4, R.drawable.msg_limit_links, ki6.M0(2131743892, null));
            int i = v04.B1;
            if (!b6f.h(v04Var.a).p()) {
                Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock3).mutate();
                q04Var.j = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(aje.q1(0.6f, -1), PorterDuff.Mode.SRC_IN));
                Paint paint2 = new Paint(1);
                q04Var.n = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            arrayList.add(q04Var);
        }
        if (v04Var.A0(0)) {
            arrayList.add(new q04(this, 0, R.drawable.map_pin3, ki6.M0(2131743891, null)));
        }
        if (v04Var.A0(5)) {
            kuf kufVar = luf.b;
            q04[] q04VarArr = {null};
            StringBuilder sb = new StringBuilder();
            sb.append(kufVar == null ? "🌤" : kufVar.c);
            sb.append(" ");
            sb.append(kufVar == null ? luf.a() ? "24°C" : "72°F" : kufVar.a());
            CharSequence m = nz3.m(sb.toString(), textPaint.getFontMetricsInt(), false, null, 0);
            CharSequence charSequence = m;
            if (gj7.w1(v04Var.a).r4.L2.f) {
                charSequence = m;
                charSequence = m;
                if (nuh.d("android.permission.ACCESS_COARSE_LOCATION") && kufVar == null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("___");
                    spannableStringBuilder.setSpan(new th6(nm.M(68.0f), this), 0, spannableStringBuilder.length(), 33);
                    q04VarArr[0] = new q04(this, spannableStringBuilder);
                    nuh.c(R.raw.permission_request_location, 2131746867, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new ta(new ta(new av1(this, q04VarArr, (byte) 18), z, (byte) 10), z, (byte) 11));
                    charSequence = spannableStringBuilder;
                }
            }
            q04 q04Var2 = q04VarArr[0];
            arrayList.add(q04Var2 == null ? new q04(this, charSequence) : q04Var2);
        }
        if (v04Var.A0(6)) {
            arrayList.add(new q04(this, 6, R.drawable.filled_widget_captions, ki6.M0(2131743893, null)));
        }
        if (v04Var.A0(1)) {
            arrayList.add(new q04(this, 1, R.drawable.filled_widget_music, ki6.M0(2131743894, null)));
        }
        if (v04Var.A0(2)) {
            arrayList.add(new q04(this, 2, R.drawable.filled_premium_camera, ki6.M0(2131743890, null)));
        }
        if (v04Var.A0(3)) {
            arrayList.add(new s04(this));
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
                tg4.g(e, true);
            }
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            p04 p04Var = (p04) obj;
            int i4 = p04Var.e - 1;
            float[] fArr2 = this.d;
            float f = fArr2[i4];
            if (f > 0.0f) {
                fArr2[i4] = f + nm.M(10.0f);
            }
            float[] fArr3 = this.d;
            fArr3[i4] = fArr3[i4] + p04Var.h.f(false, p04Var.b);
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            p04 p04Var2 = (p04) obj2;
            p04Var2.a(canvas, mq1.x((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), this.d[p04Var2.e - 1], 2.0f, getPaddingLeft()) + p04Var2.d, g59.x(48.0f, p04Var2.e - 1, nm.M(12.0f)));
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
            ((p04) obj).b(true);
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
            ((p04) obj).b(false);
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
            p04 p04Var = (p04) obj;
            p04Var.d = f;
            float M = p04Var.b + nm.M(10.0f) + f;
            if (M > paddingLeft) {
                i4++;
                p04Var.d = 0.0f;
                f = p04Var.b + nm.M(10.0f) + 0.0f;
            } else {
                f = M;
            }
            p04Var.e = i4;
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
            p04 p04Var2 = (p04) obj2;
            int i6 = p04Var2.e - 1;
            float[] fArr2 = this.d;
            float f2 = fArr2[i6];
            if (f2 > 0.0f) {
                fArr2[i6] = f2 + nm.M(10.0f);
            }
            float[] fArr3 = this.d;
            fArr3[i6] = fArr3[i6] + p04Var2.b;
        }
        setMeasuredDimension(size, g59.x(12.0f, i4 - 1, g59.x(36.0f, i4, nm.M(24.0f))));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        p04 p04Var;
        sz3 sz3Var;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                p04Var = null;
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            p04Var = (p04) obj;
            if (p04Var.f.contains(motionEvent.getX(), motionEvent.getY())) {
                break;
            }
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            p04 p04Var2 = (p04) obj2;
            if (p04Var2 != p04Var) {
                p04Var2.g.c(false);
            }
        }
        if (p04Var != null) {
            p04Var.g.c((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) ? false : true);
        }
        if (motionEvent.getAction() == 1 && p04Var != null && (sz3Var = this.e) != null) {
            byte b = p04Var.a;
            v04 v04Var = sz3Var.b;
            int i3 = v04.B1;
            v04Var.D0(b);
        }
        return p04Var != null;
    }
}
