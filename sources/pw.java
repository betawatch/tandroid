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
import org.telegram.ui.l;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class pw extends FrameLayout implements bhe, mx {
    public final kp5 a;
    public final my b;
    public kx c;
    public final nw d;
    public final ow e;
    public TL_iv.pageBlockPreformatted f;
    public CharSequence h;
    public boolean n;
    public int r;
    public final Paint s;

    public pw(Activity activity, kp5 kp5Var, my myVar) {
        super(activity);
        this.s = new Paint();
        this.a = kp5Var;
        this.b = myVar;
        nw nwVar = new nw(this, activity, kp5Var);
        this.d = nwVar;
        nwVar.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
        addView(nwVar, nqh.c(-2.0f, -1));
        ow owVar = new ow(this, activity, kp5Var, myVar);
        this.e = owVar;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -1);
        int M = nm.M(16.0f);
        layoutParams.rightMargin = M;
        layoutParams.leftMargin = M;
        int M2 = nm.M(12.0f);
        layoutParams.bottomMargin = M2;
        layoutParams.topMargin = M2;
        yv7.i(owVar);
        nwVar.addView(owVar, layoutParams);
        nwVar.setOnScrollChangeListener(new mw(kp5Var, (byte) 0));
        setWillNotDraw(false);
    }

    private static void setDiffMarkerSpans(SpannableString spannableString) {
        int i = 0;
        while (i <= spannableString.length()) {
            int indexOf = TextUtils.indexOf((CharSequence) spannableString, '\n', i);
            if (indexOf < 0) {
                indexOf = spannableString.length();
            }
            int e = wr6.e(i, spannableString);
            if (e == 1) {
                spannableString.setSpan(new yl2(19), i, i + 1, 33);
            } else if (e == 2) {
                spannableString.setSpan(new yl2(20), i, i + 1, 33);
            } else if (e == 3 && indexOf > i) {
                spannableString.setSpan(new yl2(6), i, indexOf, 33);
            }
            i = indexOf + 1;
        }
    }

    public final SpannableString a(CharSequence charSequence, String str) {
        SpannableString spannableString = new SpannableString(charSequence);
        setDiffMarkerSpans(spannableString);
        Pattern pattern = wr6.a;
        char[] cArr = new char[spannableString.length()];
        int i = 0;
        for (int i2 = 0; i2 <= spannableString.length(); i2++) {
            if (i2 >= spannableString.length() || spannableString.charAt(i2) == '\n') {
                int e = wr6.e(i, spannableString);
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
        og2 og2Var = new og2(this, spannableString, (byte) 29);
        kv8 kv8Var = fm2.a;
        if (str2.length() == spannableString.length()) {
            String b = kv8.b(str);
            if (!b.isEmpty() && !str2.isEmpty()) {
                fm2.a.e(str2, b, new e92((Object) spannableString, (Object) og2Var, (byte) 7));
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

    @Override // mx
    public int getBoundLeft() {
        if (this.c == null) {
            return -1;
        }
        return vs8.i(this.a, 18.0f, this.c.m() + nm.M(16.0f));
    }

    @Override // mx
    public int getBoundRight() {
        if (this.c == null) {
            return -1;
        }
        return vs8.D(this.a, 18.0f, this.c.n() + nm.M(16.0f));
    }

    @Override // mx
    public int getLastLineBoundRight() {
        if (this.c == null) {
            return -1;
        }
        return vs8.D(this.a, 18.0f, this.c.o() + nm.M(16.0f));
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return vs8.a(this);
    }

    @Override // bhe
    public final void h(ArrayList arrayList) {
        kx kxVar = this.c;
        if (kxVar != null) {
            arrayList.add(kxVar);
        }
    }

    @Override // android.view.View, jhe
    public final void invalidate() {
        this.e.invalidate();
        super.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kx kxVar = this.c;
        if (kxVar != null) {
            kxVar.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        kx kxVar = this.c;
        if (kxVar != null) {
            kxVar.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        StaticLayout staticLayout;
        TL_iv.pageBlockPreformatted pageblockpreformatted = this.f;
        if (pageblockpreformatted != null) {
            if (!pageblockpreformatted.diff) {
                canvas.drawRect(0.0f, pageblockpreformatted.continuesPrev ? 0.0f : nm.M(8.0f), getMeasuredWidth(), getMeasuredHeight() - (this.f.continuesNext ? 0 : nm.M(8.0f)), l.u1);
                return;
            }
            kx kxVar = this.c;
            if (kxVar == null || (staticLayout = kxVar.d) == null) {
                return;
            }
            CharSequence text = staticLayout.getText();
            int top = this.e.getTop() + this.d.getTop();
            int lineCount = staticLayout.getLineCount();
            int i = 0;
            while (i < lineCount) {
                int e = wr6.e(staticLayout.getLineStart(i), text);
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
        kx kxVar = this.c;
        if (kxVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(l.f(2131754866, l.g(this.a, this.b, kxVar)));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        nw nwVar = this.d;
        nwVar.measure(makeMeasureSpec, 0);
        setMeasuredDimension(size, nwVar.getMeasuredHeight());
    }

    public void setBlock(TL_iv.pageBlockPreformatted pageblockpreformatted) {
        my myVar;
        this.h = null;
        this.f = pageblockpreformatted;
        this.n = true;
        int i = (!pageblockpreformatted.diff || (myVar = this.b) == null) ? 0 : myVar.L;
        nw nwVar = this.d;
        nwVar.setScrollX(i);
        this.n = false;
        nwVar.setHorizontalScrollBarEnabled(!pageblockpreformatted.diff);
        nwVar.setPadding(0, pageblockpreformatted.continuesPrev ? 0 : nm.M(8.0f), 0, pageblockpreformatted.continuesNext ? 0 : nm.M(8.0f));
        ow owVar = this.e;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) owVar.getLayoutParams();
        marginLayoutParams.topMargin = pageblockpreformatted.continuesPrev ? 0 : nm.M(12.0f);
        marginLayoutParams.bottomMargin = pageblockpreformatted.continuesNext ? 0 : nm.M(12.0f);
        owVar.requestLayout();
    }
}
