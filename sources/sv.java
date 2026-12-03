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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class sv extends FrameLayout implements xrb, pw {
    public final rm5 a;
    public final px b;
    public nw c;
    public final qv d;
    public final rv e;
    public TL_iv.pageBlockPreformatted f;
    public CharSequence h;
    public boolean n;
    public int r;
    public final Paint s;

    public sv(Activity activity, rm5 rm5Var, px pxVar) {
        super(activity);
        this.s = new Paint();
        this.a = rm5Var;
        this.b = pxVar;
        qv qvVar = new qv(this, activity, rm5Var);
        this.d = qvVar;
        qvVar.setPadding(0, ol.M(8.0f), 0, ol.M(8.0f));
        addView(qvVar, sye.c(-2.0f, -1));
        rv rvVar = new rv(this, activity, rm5Var, pxVar);
        this.e = rvVar;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -1);
        int M = ol.M(16.0f);
        layoutParams.rightMargin = M;
        layoutParams.leftMargin = M;
        int M2 = ol.M(12.0f);
        layoutParams.bottomMargin = M2;
        layoutParams.topMargin = M2;
        ds7.i(rvVar);
        qvVar.addView(rvVar, layoutParams);
        qvVar.setOnScrollChangeListener(new pv(rm5Var, (byte) 0));
        setWillNotDraw(false);
    }

    private static void setDiffMarkerSpans(SpannableString spannableString) {
        int i = 0;
        while (i <= spannableString.length()) {
            int indexOf = TextUtils.indexOf((CharSequence) spannableString, '\n', i);
            if (indexOf < 0) {
                indexOf = spannableString.length();
            }
            int e = ap6.e(i, spannableString);
            if (e == 1) {
                spannableString.setSpan(new vl2(19), i, i + 1, 33);
            } else if (e == 2) {
                spannableString.setSpan(new vl2(20), i, i + 1, 33);
            } else if (e == 3 && indexOf > i) {
                spannableString.setSpan(new vl2(6), i, indexOf, 33);
            }
            i = indexOf + 1;
        }
    }

    public final SpannableString a(CharSequence charSequence, String str) {
        SpannableString spannableString = new SpannableString(charSequence);
        setDiffMarkerSpans(spannableString);
        Pattern pattern = ap6.a;
        char[] cArr = new char[spannableString.length()];
        int i = 0;
        for (int i2 = 0; i2 <= spannableString.length(); i2++) {
            if (i2 >= spannableString.length() || spannableString.charAt(i2) == '\n') {
                int e = ap6.e(i, spannableString);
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
        lg2 lg2Var = new lg2(this, spannableString, (byte) 27);
        cs8 cs8Var = cm2.a;
        if (str2.length() == spannableString.length()) {
            String b = cs8.b(str);
            if (!b.isEmpty() && !str2.isEmpty()) {
                cm2.a.d(str2, b, new e92((Object) spannableString, (Object) lg2Var, (byte) 7));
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

    @Override // pw
    public int getBoundLeft() {
        if (this.c == null) {
            return -1;
        }
        return np8.h(this.a, 18.0f, this.c.m() + ol.M(16.0f));
    }

    @Override // pw
    public int getBoundRight() {
        if (this.c == null) {
            return -1;
        }
        return np8.C(this.a, 18.0f, this.c.n() + ol.M(16.0f));
    }

    @Override // pw
    public int getLastLineBoundRight() {
        if (this.c == null) {
            return -1;
        }
        return np8.C(this.a, 18.0f, this.c.o() + ol.M(16.0f));
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return np8.a(this);
    }

    @Override // android.view.View, fsb
    public final void invalidate() {
        this.e.invalidate();
        super.invalidate();
    }

    @Override // xrb
    public final void k(ArrayList arrayList) {
        nw nwVar = this.c;
        if (nwVar != null) {
            arrayList.add(nwVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nw nwVar = this.c;
        if (nwVar != null) {
            nwVar.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nw nwVar = this.c;
        if (nwVar != null) {
            nwVar.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        StaticLayout staticLayout;
        TL_iv.pageBlockPreformatted pageblockpreformatted = this.f;
        if (pageblockpreformatted != null) {
            if (!pageblockpreformatted.diff) {
                canvas.drawRect(0.0f, pageblockpreformatted.continuesPrev ? 0.0f : ol.M(8.0f), getMeasuredWidth(), getMeasuredHeight() - (this.f.continuesNext ? 0 : ol.M(8.0f)), o.r1);
                return;
            }
            nw nwVar = this.c;
            if (nwVar == null || (staticLayout = nwVar.d) == null) {
                return;
            }
            CharSequence text = staticLayout.getText();
            int top = this.e.getTop() + this.d.getTop();
            int lineCount = staticLayout.getLineCount();
            int i = 0;
            while (i < lineCount) {
                int e = ap6.e(staticLayout.getLineStart(i), text);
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
        nw nwVar = this.c;
        if (nwVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754866, o.g(this.a, this.b, nwVar)));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        qv qvVar = this.d;
        qvVar.measure(makeMeasureSpec, 0);
        setMeasuredDimension(size, qvVar.getMeasuredHeight());
    }

    public void setBlock(TL_iv.pageBlockPreformatted pageblockpreformatted) {
        px pxVar;
        this.h = null;
        this.f = pageblockpreformatted;
        this.n = true;
        int i = (!pageblockpreformatted.diff || (pxVar = this.b) == null) ? 0 : pxVar.I;
        qv qvVar = this.d;
        qvVar.setScrollX(i);
        this.n = false;
        qvVar.setHorizontalScrollBarEnabled(!pageblockpreformatted.diff);
        qvVar.setPadding(0, pageblockpreformatted.continuesPrev ? 0 : ol.M(8.0f), 0, pageblockpreformatted.continuesNext ? 0 : ol.M(8.0f));
        rv rvVar = this.e;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) rvVar.getLayoutParams();
        marginLayoutParams.topMargin = pageblockpreformatted.continuesPrev ? 0 : ol.M(12.0f);
        marginLayoutParams.bottomMargin = pageblockpreformatted.continuesNext ? 0 : ol.M(12.0f);
        rvVar.requestLayout();
    }
}
