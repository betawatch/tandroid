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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class gv extends FrameLayout implements pob, dw {
    public final wj5 a;
    public final dx b;
    public bw c;
    public final ev d;
    public final fv e;
    public TL_iv.pageBlockPreformatted f;
    public CharSequence h;
    public boolean n;
    public int r;
    public final Paint s;

    public gv(Activity activity, wj5 wj5Var, dx dxVar) {
        super(activity);
        this.s = new Paint();
        this.a = wj5Var;
        this.b = dxVar;
        ev evVar = new ev(this, activity, wj5Var);
        this.d = evVar;
        evVar.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        addView(evVar, que.c(-2.0f, -1));
        fv fvVar = new fv(this, activity, wj5Var, dxVar);
        this.e = fvVar;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -1);
        int M = gl.M(16.0f);
        layoutParams.rightMargin = M;
        layoutParams.leftMargin = M;
        int M2 = gl.M(12.0f);
        layoutParams.bottomMargin = M2;
        layoutParams.topMargin = M2;
        ep7.i(fvVar);
        evVar.addView(fvVar, layoutParams);
        evVar.setOnScrollChangeListener(new dv(wj5Var, (byte) 0));
        setWillNotDraw(false);
    }

    private static void setDiffMarkerSpans(SpannableString spannableString) {
        int i = 0;
        while (i <= spannableString.length()) {
            int indexOf = TextUtils.indexOf((CharSequence) spannableString, '\n', i);
            if (indexOf < 0) {
                indexOf = spannableString.length();
            }
            int e = hm6.e(i, spannableString);
            if (e == 1) {
                spannableString.setSpan(new ok2(19), i, i + 1, 33);
            } else if (e == 2) {
                spannableString.setSpan(new ok2(20), i, i + 1, 33);
            } else if (e == 3 && indexOf > i) {
                spannableString.setSpan(new ok2(6), i, indexOf, 33);
            }
            i = indexOf + 1;
        }
    }

    public final SpannableString a(CharSequence charSequence, String str) {
        SpannableString spannableString = new SpannableString(charSequence);
        setDiffMarkerSpans(spannableString);
        Pattern pattern = hm6.a;
        char[] cArr = new char[spannableString.length()];
        int i = 0;
        for (int i2 = 0; i2 <= spannableString.length(); i2++) {
            if (i2 >= spannableString.length() || spannableString.charAt(i2) == '\n') {
                int e = hm6.e(i, spannableString);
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
        ef2 ef2Var = new ef2(this, spannableString, (byte) 27);
        bp8 bp8Var = vk2.a;
        if (str2.length() == spannableString.length()) {
            String b = bp8.b(str);
            if (!b.isEmpty() && !str2.isEmpty()) {
                vk2.a.d(str2, b, new w72((Object) spannableString, (Object) ef2Var, (byte) 7));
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

    @Override // dw
    public int getBoundLeft() {
        if (this.c == null) {
            return -1;
        }
        return km8.h(this.a, 18.0f, this.c.k() + gl.M(16.0f));
    }

    @Override // dw
    public int getBoundRight() {
        if (this.c == null) {
            return -1;
        }
        return km8.C(this.a, 18.0f, this.c.l() + gl.M(16.0f));
    }

    @Override // dw
    public int getLastLineBoundRight() {
        if (this.c == null) {
            return -1;
        }
        return km8.C(this.a, 18.0f, this.c.m() + gl.M(16.0f));
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return km8.a(this);
    }

    @Override // android.view.View, xob
    public final void invalidate() {
        this.e.invalidate();
        super.invalidate();
    }

    @Override // pob
    public final void k(ArrayList arrayList) {
        bw bwVar = this.c;
        if (bwVar != null) {
            arrayList.add(bwVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        bw bwVar = this.c;
        if (bwVar != null) {
            bwVar.i(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bw bwVar = this.c;
        if (bwVar != null) {
            bwVar.f(this);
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
            bw bwVar = this.c;
            if (bwVar == null || (staticLayout = bwVar.d) == null) {
                return;
            }
            CharSequence text = staticLayout.getText();
            int top = this.e.getTop() + this.d.getTop();
            int lineCount = staticLayout.getLineCount();
            int i = 0;
            while (i < lineCount) {
                int e = hm6.e(staticLayout.getLineStart(i), text);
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
        bw bwVar = this.c;
        if (bwVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754866, o.g(this.a, this.b, bwVar)));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        ev evVar = this.d;
        evVar.measure(makeMeasureSpec, 0);
        setMeasuredDimension(size, evVar.getMeasuredHeight());
    }

    public void setBlock(TL_iv.pageBlockPreformatted pageblockpreformatted) {
        dx dxVar;
        this.h = null;
        this.f = pageblockpreformatted;
        this.n = true;
        int i = (!pageblockpreformatted.diff || (dxVar = this.b) == null) ? 0 : dxVar.I;
        ev evVar = this.d;
        evVar.setScrollX(i);
        this.n = false;
        evVar.setHorizontalScrollBarEnabled(!pageblockpreformatted.diff);
        evVar.setPadding(0, pageblockpreformatted.continuesPrev ? 0 : gl.M(8.0f), 0, pageblockpreformatted.continuesNext ? 0 : gl.M(8.0f));
        fv fvVar = this.e;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) fvVar.getLayoutParams();
        marginLayoutParams.topMargin = pageblockpreformatted.continuesPrev ? 0 : gl.M(12.0f);
        marginLayoutParams.bottomMargin = pageblockpreformatted.continuesNext ? 0 : gl.M(12.0f);
        fvVar.requestLayout();
    }
}
