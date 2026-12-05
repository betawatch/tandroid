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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class cz3 extends View {
    public final Paint a;
    public final TextPaint b;
    public final ArrayList c;
    public float[] d;
    public ay3 e;
    public final /* synthetic */ ez3 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cz3(ez3 ez3Var, Context context) {
        super(context);
        this.f = ez3Var;
        Paint paint = new Paint(1);
        this.a = paint;
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        paint.setColor(436207615);
        textPaint.setTypeface(pl.p1("fonts/rcondensedbold.ttf"));
        textPaint.setTextSize(pl.O(21.3f));
        textPaint.setColor(-1);
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        boolean z = false;
        setPadding(0, 0, 0, 0);
        if (ez3Var.z0(4)) {
            zy3 zy3Var = new zy3(this, 4, R.drawable.msg_limit_links, ag6.M0(2131744037, null));
            int i = ez3.y1;
            if (!nic.h(ez3Var.a).p()) {
                Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock3).mutate();
                zy3Var.j = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(lvb.p1(0.6f, -1), PorterDuff.Mode.SRC_IN));
                Paint paint2 = new Paint(1);
                zy3Var.n = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            arrayList.add(zy3Var);
        }
        if (ez3Var.z0(0)) {
            arrayList.add(new zy3(this, 0, R.drawable.map_pin3, ag6.M0(2131744036, null)));
        }
        if (ez3Var.z0(5)) {
            y4d y4dVar = z4d.b;
            zy3[] zy3VarArr = {null};
            StringBuilder sb = new StringBuilder();
            sb.append(y4dVar == null ? "🌤" : y4dVar.c);
            sb.append(" ");
            sb.append(y4dVar == null ? z4d.a() ? "24°C" : "72°F" : y4dVar.a());
            CharSequence m = ux3.m(sb.toString(), textPaint.getFontMetricsInt(), false, null, 0);
            CharSequence charSequence = m;
            if (kh7.s1(ez3Var.a).n4.G2.f) {
                charSequence = m;
                charSequence = m;
                if (d4f.d("android.permission.ACCESS_COARSE_LOCATION") && y4dVar == null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("___");
                    spannableStringBuilder.setSpan(new jf6(pl.M(68.0f), this), 0, spannableStringBuilder.length(), 33);
                    zy3VarArr[0] = new zy3(this, spannableStringBuilder);
                    d4f.c(R.raw.permission_request_location, 2131746976, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new sa((byte) 10, new sa((byte) 9, new ty1((Object) this, (Object) zy3VarArr, (byte) 15), z), z));
                    charSequence = spannableStringBuilder;
                }
            }
            zy3 zy3Var2 = zy3VarArr[0];
            arrayList.add(zy3Var2 == null ? new zy3(this, charSequence) : zy3Var2);
        }
        if (ez3Var.z0(6)) {
            arrayList.add(new zy3(this, 6, R.drawable.filled_widget_captions, ag6.M0(2131744038, null)));
        }
        if (ez3Var.z0(1)) {
            arrayList.add(new zy3(this, 1, R.drawable.filled_widget_music, ag6.M0(2131744039, null)));
        }
        if (ez3Var.z0(2)) {
            arrayList.add(new zy3(this, 2, R.drawable.filled_premium_camera, ag6.M0(2131744035, null)));
        }
        if (ez3Var.z0(3)) {
            arrayList.add(new bz3(this));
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
                ef4.g(e, true);
            }
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            yy3 yy3Var = (yy3) obj;
            int i4 = yy3Var.e - 1;
            float[] fArr2 = this.d;
            float f = fArr2[i4];
            if (f > 0.0f) {
                fArr2[i4] = f + pl.M(10.0f);
            }
            float[] fArr3 = this.d;
            fArr3[i4] = fArr3[i4] + yy3Var.h.e(false, yy3Var.b);
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            yy3 yy3Var2 = (yy3) obj2;
            yy3Var2.a(canvas, cq1.y((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), this.d[yy3Var2.e - 1], 2.0f, getPaddingLeft()) + yy3Var2.d, io9.y(48.0f, yy3Var2.e - 1, pl.M(12.0f)));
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
            ((yy3) obj).b(true);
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
            ((yy3) obj).b(false);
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
            yy3 yy3Var = (yy3) obj;
            yy3Var.d = f;
            float M = yy3Var.b + pl.M(10.0f) + f;
            if (M > paddingLeft) {
                i4++;
                yy3Var.d = 0.0f;
                f = yy3Var.b + pl.M(10.0f) + 0.0f;
            } else {
                f = M;
            }
            yy3Var.e = i4;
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
            yy3 yy3Var2 = (yy3) obj2;
            int i6 = yy3Var2.e - 1;
            float[] fArr2 = this.d;
            float f2 = fArr2[i6];
            if (f2 > 0.0f) {
                fArr2[i6] = f2 + pl.M(10.0f);
            }
            float[] fArr3 = this.d;
            fArr3[i6] = fArr3[i6] + yy3Var2.b;
        }
        setMeasuredDimension(size, io9.y(12.0f, i4 - 1, io9.y(36.0f, i4, pl.M(24.0f))));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        yy3 yy3Var;
        ay3 ay3Var;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                yy3Var = null;
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            yy3Var = (yy3) obj;
            if (yy3Var.f.contains(motionEvent.getX(), motionEvent.getY())) {
                break;
            }
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            yy3 yy3Var2 = (yy3) obj2;
            if (yy3Var2 != yy3Var) {
                yy3Var2.g.c(false);
            }
        }
        if (yy3Var != null) {
            yy3Var.g.c((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) ? false : true);
        }
        if (motionEvent.getAction() == 1 && yy3Var != null && (ay3Var = this.e) != null) {
            byte b = yy3Var.a;
            ez3 ez3Var = ay3Var.b;
            int i3 = ez3.y1;
            ez3Var.C0(b);
        }
        return yy3Var != null;
    }
}
