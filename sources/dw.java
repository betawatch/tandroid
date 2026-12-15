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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class dw extends FrameLayout implements gwb, ax {
    public final hp5 a;
    public final ay b;
    public yw c;
    public final bw d;
    public final cw e;
    public TL_iv.pageBlockPreformatted f;
    public CharSequence h;
    public boolean n;
    public int r;
    public final Paint s;

    public dw(Activity activity, hp5 hp5Var, ay ayVar) {
        super(activity);
        this.s = new Paint();
        this.a = hp5Var;
        this.b = ayVar;
        bw bwVar = new bw(this, activity, hp5Var);
        this.d = bwVar;
        bwVar.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        addView(bwVar, j3f.c(-2.0f, -1));
        cw cwVar = new cw(this, activity, hp5Var, ayVar);
        this.e = cwVar;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -1);
        int M = bm.M(16.0f);
        layoutParams.rightMargin = M;
        layoutParams.leftMargin = M;
        int M2 = bm.M(12.0f);
        layoutParams.bottomMargin = M2;
        layoutParams.topMargin = M2;
        sv7.i(cwVar);
        bwVar.addView(cwVar, layoutParams);
        bwVar.setOnScrollChangeListener(new aw(hp5Var, (byte) 0));
        setWillNotDraw(false);
    }

    private static void setDiffMarkerSpans(SpannableString spannableString) {
        int i = 0;
        while (i <= spannableString.length()) {
            int indexOf = TextUtils.indexOf((CharSequence) spannableString, '\n', i);
            if (indexOf < 0) {
                indexOf = spannableString.length();
            }
            int e = vr6.e(i, spannableString);
            if (e == 1) {
                spannableString.setSpan(new qm2(19), i, i + 1, 33);
            } else if (e == 2) {
                spannableString.setSpan(new qm2(20), i, i + 1, 33);
            } else if (e == 3 && indexOf > i) {
                spannableString.setSpan(new qm2(6), i, indexOf, 33);
            }
            i = indexOf + 1;
        }
    }

    public final SpannableString a(CharSequence charSequence, String str) {
        SpannableString spannableString = new SpannableString(charSequence);
        setDiffMarkerSpans(spannableString);
        Pattern pattern = vr6.a;
        char[] cArr = new char[spannableString.length()];
        int i = 0;
        for (int i2 = 0; i2 <= spannableString.length(); i2++) {
            if (i2 >= spannableString.length() || spannableString.charAt(i2) == '\n') {
                int e = vr6.e(i, spannableString);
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
        ch2 ch2Var = new ch2(this, spannableString, (byte) 28);
        uv8 uv8Var = xm2.a;
        if (str2.length() == spannableString.length()) {
            String b = uv8.b(str);
            if (!b.isEmpty() && !str2.isEmpty()) {
                xm2.a.d(str2, b, new l92((Object) spannableString, (Object) ch2Var, (byte) 7));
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

    @Override // ax
    public int getBoundLeft() {
        if (this.c == null) {
            return -1;
        }
        return dt8.h(this.a, 18.0f, this.c.m() + bm.M(16.0f));
    }

    @Override // ax
    public int getBoundRight() {
        if (this.c == null) {
            return -1;
        }
        return dt8.D(this.a, 18.0f, this.c.n() + bm.M(16.0f));
    }

    @Override // ax
    public int getLastLineBoundRight() {
        if (this.c == null) {
            return -1;
        }
        return dt8.D(this.a, 18.0f, this.c.o() + bm.M(16.0f));
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return dt8.a(this);
    }

    @Override // android.view.View, owb
    public final void invalidate() {
        this.e.invalidate();
        super.invalidate();
    }

    @Override // gwb
    public final void j(ArrayList arrayList) {
        yw ywVar = this.c;
        if (ywVar != null) {
            arrayList.add(ywVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yw ywVar = this.c;
        if (ywVar != null) {
            ywVar.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yw ywVar = this.c;
        if (ywVar != null) {
            ywVar.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        StaticLayout staticLayout;
        TL_iv.pageBlockPreformatted pageblockpreformatted = this.f;
        if (pageblockpreformatted != null) {
            if (!pageblockpreformatted.diff) {
                canvas.drawRect(0.0f, pageblockpreformatted.continuesPrev ? 0.0f : bm.M(8.0f), getMeasuredWidth(), getMeasuredHeight() - (this.f.continuesNext ? 0 : bm.M(8.0f)), o.r1);
                return;
            }
            yw ywVar = this.c;
            if (ywVar == null || (staticLayout = ywVar.d) == null) {
                return;
            }
            CharSequence text = staticLayout.getText();
            int top = this.e.getTop() + this.d.getTop();
            int lineCount = staticLayout.getLineCount();
            int i = 0;
            while (i < lineCount) {
                int e = vr6.e(staticLayout.getLineStart(i), text);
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
        yw ywVar = this.c;
        if (ywVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754866, o.g(this.a, this.b, ywVar)));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        bw bwVar = this.d;
        bwVar.measure(makeMeasureSpec, 0);
        setMeasuredDimension(size, bwVar.getMeasuredHeight());
    }

    public void setBlock(TL_iv.pageBlockPreformatted pageblockpreformatted) {
        ay ayVar;
        this.h = null;
        this.f = pageblockpreformatted;
        this.n = true;
        int i = (!pageblockpreformatted.diff || (ayVar = this.b) == null) ? 0 : ayVar.I;
        bw bwVar = this.d;
        bwVar.setScrollX(i);
        this.n = false;
        bwVar.setHorizontalScrollBarEnabled(!pageblockpreformatted.diff);
        bwVar.setPadding(0, pageblockpreformatted.continuesPrev ? 0 : bm.M(8.0f), 0, pageblockpreformatted.continuesNext ? 0 : bm.M(8.0f));
        cw cwVar = this.e;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) cwVar.getLayoutParams();
        marginLayoutParams.topMargin = pageblockpreformatted.continuesPrev ? 0 : bm.M(12.0f);
        marginLayoutParams.bottomMargin = pageblockpreformatted.continuesNext ? 0 : bm.M(12.0f);
        cwVar.requestLayout();
    }
}
