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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class dx extends FrameLayout implements ppd, ay {
    public final zu5 a;
    public final bz b;
    public yx c;
    public final bx d;
    public final cx e;
    public TL_iv.pageBlockPreformatted f;
    public CharSequence h;
    public boolean n;
    public int r;
    public final Paint s;

    public dx(Activity activity, zu5 zu5Var, bz bzVar) {
        super(activity);
        this.s = new Paint();
        this.a = zu5Var;
        this.b = bzVar;
        bx bxVar = new bx(this, activity, zu5Var);
        this.d = bxVar;
        bxVar.setPadding(0, an.M(8.0f), 0, an.M(8.0f));
        addView(bxVar, tzg.c(-2.0f, -1));
        cx cxVar = new cx(this, activity, zu5Var, bzVar);
        this.e = cxVar;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -1);
        int M = an.M(16.0f);
        layoutParams.rightMargin = M;
        layoutParams.leftMargin = M;
        int M2 = an.M(12.0f);
        layoutParams.bottomMargin = M2;
        layoutParams.topMargin = M2;
        e38.i(cxVar);
        bxVar.addView(cxVar, layoutParams);
        bxVar.setOnScrollChangeListener(new ax(zu5Var, (byte) 0));
        setWillNotDraw(false);
    }

    private static void setDiffMarkerSpans(SpannableString spannableString) {
        int i = 0;
        while (i <= spannableString.length()) {
            int indexOf = TextUtils.indexOf((CharSequence) spannableString, '\n', i);
            if (indexOf < 0) {
                indexOf = spannableString.length();
            }
            int e = uy6.e(i, spannableString);
            if (e == 1) {
                spannableString.setSpan(new no2(19), i, i + 1, 33);
            } else if (e == 2) {
                spannableString.setSpan(new no2(20), i, i + 1, 33);
            } else if (e == 3 && indexOf > i) {
                spannableString.setSpan(new no2(6), i, indexOf, 33);
            }
            i = indexOf + 1;
        }
    }

    public final SpannableString a(CharSequence charSequence, String str) {
        SpannableString spannableString = new SpannableString(charSequence);
        setDiffMarkerSpans(spannableString);
        Pattern pattern = uy6.a;
        char[] cArr = new char[spannableString.length()];
        int i = 0;
        for (int i2 = 0; i2 <= spannableString.length(); i2++) {
            if (i2 >= spannableString.length() || spannableString.charAt(i2) == '\n') {
                int e = uy6.e(i, spannableString);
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
        aj2 aj2Var = new aj2(this, spannableString, (byte) 29);
        x39 x39Var = uo2.a;
        if (str2.length() == spannableString.length()) {
            String b = x39.b(str);
            if (!b.isEmpty() && !str2.isEmpty()) {
                uo2.a.e(str2, b, new eb2((Object) spannableString, (Object) aj2Var, (byte) 7));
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

    @Override // ppd
    public final void g(ArrayList arrayList) {
        yx yxVar = this.c;
        if (yxVar != null) {
            arrayList.add(yxVar);
        }
    }

    @Override // ay
    public int getBoundLeft() {
        if (this.c == null) {
            return -1;
        }
        return g19.i(this.a, 18.0f, this.c.m() + an.M(16.0f));
    }

    @Override // ay
    public int getBoundRight() {
        if (this.c == null) {
            return -1;
        }
        return g19.D(this.a, 18.0f, this.c.n() + an.M(16.0f));
    }

    @Override // ay
    public int getLastLineBoundRight() {
        if (this.c == null) {
            return -1;
        }
        return g19.D(this.a, 18.0f, this.c.o() + an.M(16.0f));
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return g19.a(this);
    }

    @Override // android.view.View, xpd
    public final void invalidate() {
        this.e.invalidate();
        super.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yx yxVar = this.c;
        if (yxVar != null) {
            yxVar.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yx yxVar = this.c;
        if (yxVar != null) {
            yxVar.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        StaticLayout staticLayout;
        TL_iv.pageBlockPreformatted pageblockpreformatted = this.f;
        if (pageblockpreformatted != null) {
            if (!pageblockpreformatted.diff) {
                canvas.drawRect(0.0f, pageblockpreformatted.continuesPrev ? 0.0f : an.M(8.0f), getMeasuredWidth(), getMeasuredHeight() - (this.f.continuesNext ? 0 : an.M(8.0f)), o.u1);
                return;
            }
            yx yxVar = this.c;
            if (yxVar == null || (staticLayout = yxVar.d) == null) {
                return;
            }
            CharSequence text = staticLayout.getText();
            int top = this.e.getTop() + this.d.getTop();
            int lineCount = staticLayout.getLineCount();
            int i = 0;
            while (i < lineCount) {
                int e = uy6.e(staticLayout.getLineStart(i), text);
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
        yx yxVar = this.c;
        if (yxVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754866, o.g(this.a, this.b, yxVar)));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        bx bxVar = this.d;
        bxVar.measure(makeMeasureSpec, 0);
        setMeasuredDimension(size, bxVar.getMeasuredHeight());
    }

    public void setBlock(TL_iv.pageBlockPreformatted pageblockpreformatted) {
        bz bzVar;
        this.h = null;
        this.f = pageblockpreformatted;
        this.n = true;
        int i = (!pageblockpreformatted.diff || (bzVar = this.b) == null) ? 0 : bzVar.L;
        bx bxVar = this.d;
        bxVar.setScrollX(i);
        this.n = false;
        bxVar.setHorizontalScrollBarEnabled(!pageblockpreformatted.diff);
        bxVar.setPadding(0, pageblockpreformatted.continuesPrev ? 0 : an.M(8.0f), 0, pageblockpreformatted.continuesNext ? 0 : an.M(8.0f));
        cx cxVar = this.e;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) cxVar.getLayoutParams();
        marginLayoutParams.topMargin = pageblockpreformatted.continuesPrev ? 0 : an.M(12.0f);
        marginLayoutParams.bottomMargin = pageblockpreformatted.continuesNext ? 0 : an.M(12.0f);
        cxVar.requestLayout();
    }
}
