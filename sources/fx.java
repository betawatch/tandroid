// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class fx extends FrameLayout implements l6c, dy {
    public final iv5 a;
    public final dz b;
    public ay c;
    public final dx d;
    public final ex e;
    public TL_iv.pageBlockPreformatted f;
    public CharSequence h;
    public boolean n;
    public int r;
    public final Paint s;

    public fx(Activity activity, iv5 iv5Var, dz dzVar) {
        super(activity);
        this.s = new Paint();
        this.a = iv5Var;
        this.b = dzVar;
        dx dxVar = new dx(this, activity, iv5Var);
        this.d = dxVar;
        dxVar.setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
        addView(dxVar, mgf.c(-2.0f, -1));
        ex exVar = new ex(this, activity, iv5Var, dzVar);
        this.e = exVar;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -1);
        int M = cn.M(16.0f);
        layoutParams.rightMargin = M;
        layoutParams.leftMargin = M;
        int M2 = cn.M(12.0f);
        layoutParams.bottomMargin = M2;
        layoutParams.topMargin = M2;
        j38.i(exVar);
        dxVar.addView(exVar, layoutParams);
        dxVar.setOnScrollChangeListener(new cx(iv5Var, (byte) 0));
        setWillNotDraw(false);
    }

    private static void setDiffMarkerSpans(SpannableString spannableString) {
        int i = 0;
        while (i <= spannableString.length()) {
            int indexOf = TextUtils.indexOf((CharSequence) spannableString, '\n', i);
            if (indexOf < 0) {
                indexOf = spannableString.length();
            }
            int e = bz6.e(i, spannableString);
            if (e == 1) {
                spannableString.setSpan(new vo2(19), i, i + 1, 33);
            } else if (e == 2) {
                spannableString.setSpan(new vo2(20), i, i + 1, 33);
            } else if (e == 3 && indexOf > i) {
                spannableString.setSpan(new vo2(6), i, indexOf, 33);
            }
            i = indexOf + 1;
        }
    }

    public final SpannableString a(CharSequence charSequence, String str) {
        SpannableString spannableString = new SpannableString(charSequence);
        setDiffMarkerSpans(spannableString);
        Pattern pattern = bz6.a;
        char[] cArr = new char[spannableString.length()];
        int i = 0;
        for (int i2 = 0; i2 <= spannableString.length(); i2++) {
            if (i2 >= spannableString.length() || spannableString.charAt(i2) == '\n') {
                int e = bz6.e(i, spannableString);
                int i3 = i;
                while (i3 < i2) {
                    cArr[i3] = (e == 3 || i3 == i) ? ' ' : spannableString.charAt(i3);
                    i3++;
                }
                if (i2 < spannableString.length()) {
                    cArr[i2] = '\n';
                }
                i = i2 + 1;
            }
        }
        String str2 = new String(cArr);
        jj2 jj2Var = new jj2(this, spannableString, (byte) 29);
        c49 c49Var = cp2.a;
        if (str2.length() == spannableString.length()) {
            String b = c49.b(str);
            if (!b.isEmpty() && !str2.isEmpty()) {
                cp2.a.e(str2, b, new lb2((Object) spannableString, (Object) jj2Var, (byte) 7));
            }
        }
        return spannableString;
    }

    public final /* synthetic */ void b(SpannableString spannableString) {
        setDiffMarkerSpans(spannableString);
        if (this.h == spannableString) {
            this.e.requestLayout();
            invalidate();
        }
    }

    @Override // l6c
    public final void g(ArrayList arrayList) {
        ay ayVar = this.c;
        if (ayVar != null) {
            arrayList.add(ayVar);
        }
    }

    @Override // dy
    public int getBoundLeft() {
        if (this.c == null) {
            return -1;
        }
        return j19.i(this.a, 18.0f, this.c.m() + cn.M(16.0f));
    }

    @Override // dy
    public int getBoundRight() {
        if (this.c == null) {
            return -1;
        }
        return j19.D(this.a, 18.0f, this.c.n() + cn.M(16.0f));
    }

    @Override // dy
    public int getLastLineBoundRight() {
        if (this.c == null) {
            return -1;
        }
        return j19.D(this.a, 18.0f, this.c.o() + cn.M(16.0f));
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return j19.a(this);
    }

    @Override // android.view.View, t6c
    public final void invalidate() {
        this.e.invalidate();
        super.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ay ayVar = this.c;
        if (ayVar != null) {
            ayVar.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ay ayVar = this.c;
        if (ayVar != null) {
            ayVar.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        StaticLayout staticLayout;
        TL_iv.pageBlockPreformatted pageblockpreformatted = this.f;
        if (pageblockpreformatted != null) {
            if (!pageblockpreformatted.diff) {
                canvas.drawRect(0.0f, pageblockpreformatted.continuesPrev ? 0.0f : cn.M(8.0f), getMeasuredWidth(), getMeasuredHeight() - (this.f.continuesNext ? 0 : cn.M(8.0f)), o.u1);
                return;
            }
            ay ayVar = this.c;
            if (ayVar == null || (staticLayout = ayVar.d) == null) {
                return;
            }
            CharSequence text = staticLayout.getText();
            int top = this.e.getTop() + this.d.getTop();
            int lineCount = staticLayout.getLineCount();
            int i = 0;
            while (i < lineCount) {
                int e = bz6.e(staticLayout.getLineStart(i), text);
                Paint paint = this.s;
                if (e == 1) {
                    paint.setColor(640993113);
                } else if (e == 2) {
                    paint.setColor(654261040);
                } else {
                    i++;
                }
                canvas.drawRect(0.0f, staticLayout.getLineTop(i) + top, getMeasuredWidth(), staticLayout.getLineBottom(i) + top + (i == lineCount + (-1) ? this.r : 0), paint);
                i++;
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(false);
        accessibilityNodeInfo.setLongClickable(false);
        ay ayVar = this.c;
        if (ayVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754866, o.g(this.a, this.b, ayVar)));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        dx dxVar = this.d;
        dxVar.measure(makeMeasureSpec, 0);
        setMeasuredDimension(size, dxVar.getMeasuredHeight());
    }

    public void setBlock(TL_iv.pageBlockPreformatted pageblockpreformatted) {
        dz dzVar;
        this.h = null;
        this.f = pageblockpreformatted;
        this.n = true;
        int i = (!pageblockpreformatted.diff || (dzVar = this.b) == null) ? 0 : dzVar.L;
        dx dxVar = this.d;
        dxVar.setScrollX(i);
        this.n = false;
        dxVar.setHorizontalScrollBarEnabled(!pageblockpreformatted.diff);
        dxVar.setPadding(0, pageblockpreformatted.continuesPrev ? 0 : cn.M(8.0f), 0, pageblockpreformatted.continuesNext ? 0 : cn.M(8.0f));
        ex exVar = this.e;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) exVar.getLayoutParams();
        marginLayoutParams.topMargin = pageblockpreformatted.continuesPrev ? 0 : cn.M(12.0f);
        marginLayoutParams.bottomMargin = pageblockpreformatted.continuesNext ? 0 : cn.M(12.0f);
        exVar.requestLayout();
    }
}
