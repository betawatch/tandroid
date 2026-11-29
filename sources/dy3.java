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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class dy3 extends View {
    public final Paint a;
    public final TextPaint b;
    public final ArrayList c;
    public float[] d;
    public ax3 e;
    public final /* synthetic */ fy3 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dy3(fy3 fy3Var, Context context) {
        super(context);
        this.f = fy3Var;
        Paint paint = new Paint(1);
        this.a = paint;
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        paint.setColor(436207615);
        textPaint.setTypeface(hm.n1("fonts/rcondensedbold.ttf"));
        textPaint.setTextSize(hm.N(21.3f));
        textPaint.setColor(-1);
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        boolean z = false;
        setPadding(0, 0, 0, 0);
        if (fy3Var.F0(4)) {
            ay3 ay3Var = new ay3(this, 4, R.drawable.msg_limit_links, nd6.M0(2131744064, null));
            int i = fy3.C1;
            if (!aec.h(fy3Var.a).p()) {
                Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock3).mutate();
                ay3Var.j = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(brb.p1(0.6f, -1), PorterDuff.Mode.SRC_IN));
                Paint paint2 = new Paint(1);
                ay3Var.n = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            arrayList.add(ay3Var);
        }
        if (fy3Var.F0(0)) {
            arrayList.add(new ay3(this, 0, R.drawable.map_pin3, nd6.M0(2131744063, null)));
        }
        if (fy3Var.F0(5)) {
            a0d a0dVar = b0d.b;
            ay3[] ay3VarArr = {null};
            StringBuilder sb = new StringBuilder();
            sb.append(a0dVar == null ? "🌤" : a0dVar.c);
            sb.append(" ");
            sb.append(a0dVar == null ? b0d.a() ? "24°C" : "72°F" : a0dVar.a());
            CharSequence m = uw3.m(sb.toString(), textPaint.getFontMetricsInt(), false, null, 0);
            CharSequence charSequence = m;
            if (ye7.t1(fy3Var.a).m4.D2.f) {
                charSequence = m;
                charSequence = m;
                if (wye.d("android.permission.ACCESS_COARSE_LOCATION") && a0dVar == null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("___");
                    spannableStringBuilder.setSpan(new xc6(hm.L(68.0f), this), 0, spannableStringBuilder.length(), 33);
                    ay3VarArr[0] = new ay3(this, spannableStringBuilder);
                    wye.c(R.raw.permission_request_location, 2131746997, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new sa((byte) 10, new sa((byte) 9, new ox1((Object) this, (Object) ay3VarArr, (byte) 16), z), z));
                    charSequence = spannableStringBuilder;
                }
            }
            ay3 ay3Var2 = ay3VarArr[0];
            arrayList.add(ay3Var2 == null ? new ay3(this, charSequence) : ay3Var2);
        }
        if (fy3Var.F0(6)) {
            arrayList.add(new ay3(this, 6, R.drawable.filled_widget_captions, nd6.M0(2131744065, null)));
        }
        if (fy3Var.F0(1)) {
            arrayList.add(new ay3(this, 1, R.drawable.filled_widget_music, nd6.M0(2131744066, null)));
        }
        if (fy3Var.F0(2)) {
            arrayList.add(new ay3(this, 2, R.drawable.filled_premium_camera, nd6.M0(2131744062, null)));
        }
        if (fy3Var.F0(3)) {
            arrayList.add(new cy3(this));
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
                fd4.g(e, true);
            }
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            zx3 zx3Var = (zx3) obj;
            int i4 = zx3Var.e - 1;
            float[] fArr2 = this.d;
            float f = fArr2[i4];
            if (f > 0.0f) {
                fArr2[i4] = f + hm.L(10.0f);
            }
            float[] fArr3 = this.d;
            fArr3[i4] = fArr3[i4] + zx3Var.h.e(false, zx3Var.b);
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            zx3 zx3Var2 = (zx3) obj2;
            zx3Var2.a(canvas, bq1.z((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), this.d[zx3Var2.e - 1], 2.0f, getPaddingLeft()) + zx3Var2.d, mk9.y(48.0f, zx3Var2.e - 1, hm.L(12.0f)));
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
            ((zx3) obj).b(true);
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
            ((zx3) obj).b(false);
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
            zx3 zx3Var = (zx3) obj;
            zx3Var.d = f;
            float L = zx3Var.b + hm.L(10.0f) + f;
            if (L > paddingLeft) {
                i4++;
                zx3Var.d = 0.0f;
                f = zx3Var.b + hm.L(10.0f) + 0.0f;
            } else {
                f = L;
            }
            zx3Var.e = i4;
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
            zx3 zx3Var2 = (zx3) obj2;
            int i6 = zx3Var2.e - 1;
            float[] fArr2 = this.d;
            float f2 = fArr2[i6];
            if (f2 > 0.0f) {
                fArr2[i6] = f2 + hm.L(10.0f);
            }
            float[] fArr3 = this.d;
            fArr3[i6] = fArr3[i6] + zx3Var2.b;
        }
        setMeasuredDimension(size, mk9.y(12.0f, i4 - 1, mk9.y(36.0f, i4, hm.L(24.0f))));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        zx3 zx3Var;
        ax3 ax3Var;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                zx3Var = null;
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            zx3Var = (zx3) obj;
            if (zx3Var.f.contains(motionEvent.getX(), motionEvent.getY())) {
                break;
            }
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            zx3 zx3Var2 = (zx3) obj2;
            if (zx3Var2 != zx3Var) {
                zx3Var2.g.c(false);
            }
        }
        if (zx3Var != null) {
            zx3Var.g.c((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) ? false : true);
        }
        if (motionEvent.getAction() == 1 && zx3Var != null && (ax3Var = this.e) != null) {
            byte b = zx3Var.a;
            fy3 fy3Var = ax3Var.b;
            int i3 = fy3.C1;
            fy3Var.I0(b);
        }
        return zx3Var != null;
    }
}
