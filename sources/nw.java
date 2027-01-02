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
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class nw extends FrameLayout implements ete, ix {
    public final ik5 a;
    public final hy b;
    public gx c;
    public final mw d;
    public final bd e;
    public dkc f;
    public CharSequence h;
    public boolean n;
    public int r;
    public final Paint s;

    public nw(Activity activity, ik5 ik5Var, hy hyVar) {
        super(activity);
        this.s = new Paint();
        this.a = ik5Var;
        this.b = hyVar;
        byte b = 0;
        mw mwVar = new mw(this, activity, ik5Var, b);
        this.d = mwVar;
        mwVar.setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
        addView(mwVar, f2i.c(-2.0f, -1));
        bd bdVar = new bd(this, activity, ik5Var, hyVar);
        this.e = bdVar;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -1);
        int M = pm.M(16.0f);
        layoutParams.rightMargin = M;
        layoutParams.leftMargin = M;
        int M2 = pm.M(12.0f);
        layoutParams.bottomMargin = M2;
        layoutParams.topMargin = M2;
        jq7.i(bdVar);
        mwVar.addView(bdVar, layoutParams);
        mwVar.setOnScrollChangeListener(new lw(ik5Var, b));
        setWillNotDraw(false);
    }

    private static void setDiffMarkerSpans(SpannableString spannableString) {
        int i = 0;
        while (i <= spannableString.length()) {
            int indexOf = TextUtils.indexOf((CharSequence) spannableString, '\n', i);
            if (indexOf < 0) {
                indexOf = spannableString.length();
            }
            int e = cn6.e(i, spannableString);
            if (e == 1) {
                spannableString.setSpan(new qj2(19), i, i + 1, 33);
            } else if (e == 2) {
                spannableString.setSpan(new qj2(20), i, i + 1, 33);
            } else if (e == 3 && indexOf > i) {
                spannableString.setSpan(new qj2(6), i, indexOf, 33);
            }
            i = indexOf + 1;
        }
    }

    public final SpannableString a(CharSequence charSequence, String str) {
        SpannableString spannableString = new SpannableString(charSequence);
        setDiffMarkerSpans(spannableString);
        Pattern pattern = cn6.a;
        char[] cArr = new char[spannableString.length()];
        int i = 0;
        for (int i2 = 0; i2 <= spannableString.length(); i2++) {
            if (i2 >= spannableString.length() || spannableString.charAt(i2) == '\n') {
                int e = cn6.e(i, spannableString);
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
        he2 he2Var = new he2(this, spannableString, (byte) 29);
        cp8 cp8Var = xj2.a;
        if (str2.length() == spannableString.length()) {
            String b = cp8.b(str);
            if (!b.isEmpty() && !str2.isEmpty()) {
                xj2.a.e(str2, b, new i72((Object) spannableString, (Object) he2Var, (byte) 7));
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

    @Override // ix
    public int getBoundLeft() {
        if (this.c == null) {
            return -1;
        }
        return qm8.i(this.a, 18.0f, this.c.m() + pm.M(16.0f));
    }

    @Override // ix
    public int getBoundRight() {
        if (this.c == null) {
            return -1;
        }
        return qm8.D(this.a, 18.0f, this.c.n() + pm.M(16.0f));
    }

    @Override // ix
    public int getLastLineBoundRight() {
        if (this.c == null) {
            return -1;
        }
        return qm8.D(this.a, 18.0f, this.c.o() + pm.M(16.0f));
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return qm8.a(this);
    }

    @Override // ete
    public final void i(ArrayList arrayList) {
        gx gxVar = this.c;
        if (gxVar != null) {
            arrayList.add(gxVar);
        }
    }

    @Override // android.view.View, lte
    public final void invalidate() {
        this.e.invalidate();
        super.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gx gxVar = this.c;
        if (gxVar != null) {
            gxVar.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gx gxVar = this.c;
        if (gxVar != null) {
            gxVar.f(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        StaticLayout staticLayout;
        dkc dkcVar = this.f;
        if (dkcVar != null) {
            if (!dkcVar.diff) {
                canvas.drawRect(0.0f, dkcVar.continuesPrev ? 0.0f : pm.M(8.0f), getMeasuredWidth(), getMeasuredHeight() - (this.f.continuesNext ? 0 : pm.M(8.0f)), l.u1);
                return;
            }
            gx gxVar = this.c;
            if (gxVar == null || (staticLayout = gxVar.d) == null) {
                return;
            }
            CharSequence text = staticLayout.getText();
            int top = this.e.getTop() + this.d.getTop();
            int lineCount = staticLayout.getLineCount();
            int i = 0;
            while (i < lineCount) {
                int e = cn6.e(staticLayout.getLineStart(i), text);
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
        gx gxVar = this.c;
        if (gxVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(l.f(2131754866, l.g(this.a, this.b, gxVar)));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        mw mwVar = this.d;
        mwVar.measure(makeMeasureSpec, 0);
        setMeasuredDimension(size, mwVar.getMeasuredHeight());
    }

    public void setBlock(dkc dkcVar) {
        hy hyVar;
        this.h = null;
        this.f = dkcVar;
        this.n = true;
        int i = (!dkcVar.diff || (hyVar = this.b) == null) ? 0 : hyVar.L;
        mw mwVar = this.d;
        mwVar.setScrollX(i);
        this.n = false;
        mwVar.setHorizontalScrollBarEnabled(!dkcVar.diff);
        mwVar.setPadding(0, dkcVar.continuesPrev ? 0 : pm.M(8.0f), 0, dkcVar.continuesNext ? 0 : pm.M(8.0f));
        bd bdVar = this.e;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) bdVar.getLayoutParams();
        marginLayoutParams.topMargin = dkcVar.continuesPrev ? 0 : pm.M(12.0f);
        marginLayoutParams.bottomMargin = dkcVar.continuesNext ? 0 : pm.M(12.0f);
        bdVar.requestLayout();
    }
}
