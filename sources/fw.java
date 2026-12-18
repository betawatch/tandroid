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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class fw extends FrameLayout implements j4c, cx {
    public final bu5 a;
    public final dy b;
    public ax c;
    public final dw d;
    public final ew e;
    public TL_iv.pageBlockPreformatted f;
    public CharSequence h;
    public boolean n;
    public int r;
    public final Paint s;

    public fw(Activity activity, bu5 bu5Var, dy dyVar) {
        super(activity);
        this.s = new Paint();
        this.a = bu5Var;
        this.b = dyVar;
        dw dwVar = new dw(this, activity, bu5Var);
        this.d = dwVar;
        dwVar.setPadding(0, cm.M(8.0f), 0, cm.M(8.0f));
        addView(dwVar, zdf.c(-2.0f, -1));
        ew ewVar = new ew(this, activity, bu5Var, dyVar);
        this.e = ewVar;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -1);
        int M = cm.M(16.0f);
        layoutParams.rightMargin = M;
        layoutParams.leftMargin = M;
        int M2 = cm.M(12.0f);
        layoutParams.bottomMargin = M2;
        layoutParams.topMargin = M2;
        v18.i(ewVar);
        dwVar.addView(ewVar, layoutParams);
        dwVar.setOnScrollChangeListener(new cw(bu5Var, (byte) 0));
        setWillNotDraw(false);
    }

    private static void setDiffMarkerSpans(SpannableString spannableString) {
        int i = 0;
        while (i <= spannableString.length()) {
            int indexOf = TextUtils.indexOf((CharSequence) spannableString, '\n', i);
            if (indexOf < 0) {
                indexOf = spannableString.length();
            }
            int e = rx6.e(i, spannableString);
            if (e == 1) {
                spannableString.setSpan(new tn2(19), i, i + 1, 33);
            } else if (e == 2) {
                spannableString.setSpan(new tn2(20), i, i + 1, 33);
            } else if (e == 3 && indexOf > i) {
                spannableString.setSpan(new tn2(6), i, indexOf, 33);
            }
            i = indexOf + 1;
        }
    }

    public final SpannableString a(CharSequence charSequence, String str) {
        SpannableString spannableString = new SpannableString(charSequence);
        setDiffMarkerSpans(spannableString);
        Pattern pattern = rx6.a;
        char[] cArr = new char[spannableString.length()];
        int i = 0;
        for (int i2 = 0; i2 <= spannableString.length(); i2++) {
            if (i2 >= spannableString.length() || spannableString.charAt(i2) == '\n') {
                int e = rx6.e(i, spannableString);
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
        fi2 fi2Var = new fi2(this, spannableString, (byte) 28);
        p29 p29Var = ao2.a;
        if (str2.length() == spannableString.length()) {
            String b = p29.b(str);
            if (!b.isEmpty() && !str2.isEmpty()) {
                ao2.a.d(str2, b, new oa2((Object) spannableString, (Object) fi2Var, (byte) 7));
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

    @Override // cx
    public int getBoundLeft() {
        if (this.c == null) {
            return -1;
        }
        return wz8.h(this.a, 18.0f, this.c.m() + cm.M(16.0f));
    }

    @Override // cx
    public int getBoundRight() {
        if (this.c == null) {
            return -1;
        }
        return wz8.D(this.a, 18.0f, this.c.n() + cm.M(16.0f));
    }

    @Override // cx
    public int getLastLineBoundRight() {
        if (this.c == null) {
            return -1;
        }
        return wz8.D(this.a, 18.0f, this.c.o() + cm.M(16.0f));
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return wz8.a(this);
    }

    @Override // android.view.View, r4c
    public final void invalidate() {
        this.e.invalidate();
        super.invalidate();
    }

    @Override // j4c
    public final void j(ArrayList arrayList) {
        ax axVar = this.c;
        if (axVar != null) {
            arrayList.add(axVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ax axVar = this.c;
        if (axVar != null) {
            axVar.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ax axVar = this.c;
        if (axVar != null) {
            axVar.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        StaticLayout staticLayout;
        TL_iv.pageBlockPreformatted pageblockpreformatted = this.f;
        if (pageblockpreformatted != null) {
            if (!pageblockpreformatted.diff) {
                canvas.drawRect(0.0f, pageblockpreformatted.continuesPrev ? 0.0f : cm.M(8.0f), getMeasuredWidth(), getMeasuredHeight() - (this.f.continuesNext ? 0 : cm.M(8.0f)), o.u1);
                return;
            }
            ax axVar = this.c;
            if (axVar == null || (staticLayout = axVar.d) == null) {
                return;
            }
            CharSequence text = staticLayout.getText();
            int top = this.e.getTop() + this.d.getTop();
            int lineCount = staticLayout.getLineCount();
            int i = 0;
            while (i < lineCount) {
                int e = rx6.e(staticLayout.getLineStart(i), text);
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
        ax axVar = this.c;
        if (axVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754866, o.g(this.a, this.b, axVar)));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        dw dwVar = this.d;
        dwVar.measure(makeMeasureSpec, 0);
        setMeasuredDimension(size, dwVar.getMeasuredHeight());
    }

    public void setBlock(TL_iv.pageBlockPreformatted pageblockpreformatted) {
        dy dyVar;
        this.h = null;
        this.f = pageblockpreformatted;
        this.n = true;
        int i = (!pageblockpreformatted.diff || (dyVar = this.b) == null) ? 0 : dyVar.L;
        dw dwVar = this.d;
        dwVar.setScrollX(i);
        this.n = false;
        dwVar.setHorizontalScrollBarEnabled(!pageblockpreformatted.diff);
        dwVar.setPadding(0, pageblockpreformatted.continuesPrev ? 0 : cm.M(8.0f), 0, pageblockpreformatted.continuesNext ? 0 : cm.M(8.0f));
        ew ewVar = this.e;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ewVar.getLayoutParams();
        marginLayoutParams.topMargin = pageblockpreformatted.continuesPrev ? 0 : cm.M(12.0f);
        marginLayoutParams.bottomMargin = pageblockpreformatted.continuesNext ? 0 : cm.M(12.0f);
        ewVar.requestLayout();
    }
}
