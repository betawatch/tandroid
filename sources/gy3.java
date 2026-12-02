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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class gy3 extends View {
    public final Paint a;
    public final TextPaint b;
    public final ArrayList c;
    public float[] d;
    public ex3 e;
    public final /* synthetic */ iy3 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gy3(iy3 iy3Var, Context context) {
        super(context);
        this.f = iy3Var;
        Paint paint = new Paint(1);
        this.a = paint;
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        paint.setColor(436207615);
        textPaint.setTypeface(gl.o1("fonts/rcondensedbold.ttf"));
        textPaint.setTextSize(gl.O(21.3f));
        textPaint.setColor(-1);
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        boolean z = false;
        setPadding(0, 0, 0, 0);
        if (iy3Var.z0(4)) {
            dy3 dy3Var = new dy3(this, 4, R.drawable.msg_limit_links, ue6.M0(2131744083, null));
            int i = iy3.y1;
            if (!dgc.h(iy3Var.a).p()) {
                Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock3).mutate();
                dy3Var.j = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(etb.p1(0.6f, -1), PorterDuff.Mode.SRC_IN));
                Paint paint2 = new Paint(1);
                dy3Var.n = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            arrayList.add(dy3Var);
        }
        if (iy3Var.z0(0)) {
            arrayList.add(new dy3(this, 0, R.drawable.map_pin3, ue6.M0(2131744082, null)));
        }
        if (iy3Var.z0(5)) {
            k2d k2dVar = l2d.b;
            dy3[] dy3VarArr = {null};
            StringBuilder sb = new StringBuilder();
            sb.append(k2dVar == null ? "🌤" : k2dVar.c);
            sb.append(" ");
            sb.append(k2dVar == null ? l2d.a() ? "24°C" : "72°F" : k2dVar.a());
            CharSequence m = yw3.m(sb.toString(), textPaint.getFontMetricsInt(), false, null, 0);
            CharSequence charSequence = m;
            if (fg7.s1(iy3Var.a).l4.E2.f) {
                charSequence = m;
                charSequence = m;
                if (k1f.d("android.permission.ACCESS_COARSE_LOCATION") && k2dVar == null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("___");
                    spannableStringBuilder.setSpan(new de6(gl.M(68.0f), this), 0, spannableStringBuilder.length(), 33);
                    dy3VarArr[0] = new dy3(this, spannableStringBuilder);
                    k1f.c(R.raw.permission_request_location, 2131747016, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new ra((byte) 10, new ra((byte) 9, new gy1((Object) this, (Object) dy3VarArr, (byte) 15), z), z));
                    charSequence = spannableStringBuilder;
                }
            }
            dy3 dy3Var2 = dy3VarArr[0];
            arrayList.add(dy3Var2 == null ? new dy3(this, charSequence) : dy3Var2);
        }
        if (iy3Var.z0(6)) {
            arrayList.add(new dy3(this, 6, R.drawable.filled_widget_captions, ue6.M0(2131744084, null)));
        }
        if (iy3Var.z0(1)) {
            arrayList.add(new dy3(this, 1, R.drawable.filled_widget_music, ue6.M0(2131744085, null)));
        }
        if (iy3Var.z0(2)) {
            arrayList.add(new dy3(this, 2, R.drawable.filled_premium_camera, ue6.M0(2131744081, null)));
        }
        if (iy3Var.z0(3)) {
            arrayList.add(new fy3(this));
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
                zd4.g(e, true);
            }
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            cy3 cy3Var = (cy3) obj;
            int i4 = cy3Var.e - 1;
            float[] fArr2 = this.d;
            float f = fArr2[i4];
            if (f > 0.0f) {
                fArr2[i4] = f + gl.M(10.0f);
            }
            float[] fArr3 = this.d;
            fArr3[i4] = fArr3[i4] + cy3Var.h.e(false, cy3Var.b);
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            cy3 cy3Var2 = (cy3) obj2;
            cy3Var2.a(canvas, pp1.z((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), this.d[cy3Var2.e - 1], 2.0f, getPaddingLeft()) + cy3Var2.d, nm9.y(48.0f, cy3Var2.e - 1, gl.M(12.0f)));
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
            ((cy3) obj).b(true);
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
            ((cy3) obj).b(false);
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
            cy3 cy3Var = (cy3) obj;
            cy3Var.d = f;
            float M = cy3Var.b + gl.M(10.0f) + f;
            if (M > paddingLeft) {
                i4++;
                cy3Var.d = 0.0f;
                f = cy3Var.b + gl.M(10.0f) + 0.0f;
            } else {
                f = M;
            }
            cy3Var.e = i4;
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
            cy3 cy3Var2 = (cy3) obj2;
            int i6 = cy3Var2.e - 1;
            float[] fArr2 = this.d;
            float f2 = fArr2[i6];
            if (f2 > 0.0f) {
                fArr2[i6] = f2 + gl.M(10.0f);
            }
            float[] fArr3 = this.d;
            fArr3[i6] = fArr3[i6] + cy3Var2.b;
        }
        setMeasuredDimension(size, nm9.y(12.0f, i4 - 1, nm9.y(36.0f, i4, gl.M(24.0f))));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        cy3 cy3Var;
        ex3 ex3Var;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                cy3Var = null;
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            cy3Var = (cy3) obj;
            if (cy3Var.f.contains(motionEvent.getX(), motionEvent.getY())) {
                break;
            }
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            cy3 cy3Var2 = (cy3) obj2;
            if (cy3Var2 != cy3Var) {
                cy3Var2.g.c(false);
            }
        }
        if (cy3Var != null) {
            cy3Var.g.c((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) ? false : true);
        }
        if (motionEvent.getAction() == 1 && cy3Var != null && (ex3Var = this.e) != null) {
            byte b = cy3Var.a;
            iy3 iy3Var = ex3Var.b;
            int i3 = iy3.y1;
            iy3Var.C0(b);
        }
        return cy3Var != null;
    }
}
