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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class fv extends FrameLayout implements drb, cw {
    public final yl5 a;
    public final cx b;
    public aw c;
    public final dv d;
    public final ev e;
    public TL_iv.pageBlockPreformatted f;
    public CharSequence h;
    public boolean n;
    public int r;
    public final Paint s;

    public fv(Activity activity, yl5 yl5Var, cx cxVar) {
        super(activity);
        this.s = new Paint();
        this.a = yl5Var;
        this.b = cxVar;
        dv dvVar = new dv(this, activity, yl5Var);
        this.d = dvVar;
        dvVar.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        addView(dvVar, uxe.c(-2.0f, -1));
        ev evVar = new ev(this, activity, yl5Var, cxVar);
        this.e = evVar;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -1);
        int M = gl.M(16.0f);
        layoutParams.rightMargin = M;
        layoutParams.leftMargin = M;
        int M2 = gl.M(12.0f);
        layoutParams.bottomMargin = M2;
        layoutParams.topMargin = M2;
        nr7.i(evVar);
        dvVar.addView(evVar, layoutParams);
        dvVar.setOnScrollChangeListener(new cv(yl5Var, (byte) 0));
        setWillNotDraw(false);
    }

    private static void setDiffMarkerSpans(SpannableString spannableString) {
        int i = 0;
        while (i <= spannableString.length()) {
            int indexOf = TextUtils.indexOf((CharSequence) spannableString, '\n', i);
            if (indexOf < 0) {
                indexOf = spannableString.length();
            }
            int e = io6.e(i, spannableString);
            if (e == 1) {
                spannableString.setSpan(new il2(19), i, i + 1, 33);
            } else if (e == 2) {
                spannableString.setSpan(new il2(20), i, i + 1, 33);
            } else if (e == 3 && indexOf > i) {
                spannableString.setSpan(new il2(6), i, indexOf, 33);
            }
            i = indexOf + 1;
        }
    }

    public final SpannableString a(CharSequence charSequence, String str) {
        SpannableString spannableString = new SpannableString(charSequence);
        setDiffMarkerSpans(spannableString);
        Pattern pattern = io6.a;
        char[] cArr = new char[spannableString.length()];
        int i = 0;
        for (int i2 = 0; i2 <= spannableString.length(); i2++) {
            if (i2 >= spannableString.length() || spannableString.charAt(i2) == '\n') {
                int e = io6.e(i, spannableString);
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
        yf2 yf2Var = new yf2(this, spannableString, (byte) 27);
        nr8 nr8Var = pl2.a;
        if (str2.length() == spannableString.length()) {
            String b = nr8.b(str);
            if (!b.isEmpty() && !str2.isEmpty()) {
                pl2.a.d(str2, b, new r82((Object) spannableString, (Object) yf2Var, (byte) 7));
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

    @Override // cw
    public int getBoundLeft() {
        if (this.c == null) {
            return -1;
        }
        return yo8.h(this.a, 18.0f, this.c.m() + gl.M(16.0f));
    }

    @Override // cw
    public int getBoundRight() {
        if (this.c == null) {
            return -1;
        }
        return yo8.C(this.a, 18.0f, this.c.n() + gl.M(16.0f));
    }

    @Override // cw
    public int getLastLineBoundRight() {
        if (this.c == null) {
            return -1;
        }
        return yo8.C(this.a, 18.0f, this.c.o() + gl.M(16.0f));
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return yo8.a(this);
    }

    @Override // android.view.View, lrb
    public final void invalidate() {
        this.e.invalidate();
        super.invalidate();
    }

    @Override // drb
    public final void k(ArrayList arrayList) {
        aw awVar = this.c;
        if (awVar != null) {
            arrayList.add(awVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        aw awVar = this.c;
        if (awVar != null) {
            awVar.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        aw awVar = this.c;
        if (awVar != null) {
            awVar.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        StaticLayout staticLayout;
        TL_iv.pageBlockPreformatted pageblockpreformatted = this.f;
        if (pageblockpreformatted != null) {
            if (!pageblockpreformatted.diff) {
                canvas.drawRect(0.0f, pageblockpreformatted.continuesPrev ? 0.0f : gl.M(8.0f), getMeasuredWidth(), getMeasuredHeight() - (this.f.continuesNext ? 0 : gl.M(8.0f)), o.r1);
                return;
            }
            aw awVar = this.c;
            if (awVar == null || (staticLayout = awVar.d) == null) {
                return;
            }
            CharSequence text = staticLayout.getText();
            int top = this.e.getTop() + this.d.getTop();
            int lineCount = staticLayout.getLineCount();
            int i = 0;
            while (i < lineCount) {
                int e = io6.e(staticLayout.getLineStart(i), text);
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
        aw awVar = this.c;
        if (awVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754866, o.g(this.a, this.b, awVar)));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        dv dvVar = this.d;
        dvVar.measure(makeMeasureSpec, 0);
        setMeasuredDimension(size, dvVar.getMeasuredHeight());
    }

    public void setBlock(TL_iv.pageBlockPreformatted pageblockpreformatted) {
        cx cxVar;
        this.h = null;
        this.f = pageblockpreformatted;
        this.n = true;
        int i = (!pageblockpreformatted.diff || (cxVar = this.b) == null) ? 0 : cxVar.I;
        dv dvVar = this.d;
        dvVar.setScrollX(i);
        this.n = false;
        dvVar.setHorizontalScrollBarEnabled(!pageblockpreformatted.diff);
        dvVar.setPadding(0, pageblockpreformatted.continuesPrev ? 0 : gl.M(8.0f), 0, pageblockpreformatted.continuesNext ? 0 : gl.M(8.0f));
        ev evVar = this.e;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) evVar.getLayoutParams();
        marginLayoutParams.topMargin = pageblockpreformatted.continuesPrev ? 0 : gl.M(12.0f);
        marginLayoutParams.bottomMargin = pageblockpreformatted.continuesNext ? 0 : gl.M(12.0f);
        evVar.requestLayout();
    }
}
