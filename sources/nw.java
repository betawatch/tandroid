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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class nw extends FrameLayout implements zse, ix {
    public final gm5 a;
    public final iy b;
    public gx c;
    public final mw d;
    public final bd e;
    public llc f;
    public CharSequence h;
    public boolean n;
    public int r;
    public final Paint s;

    public nw(Activity activity, gm5 gm5Var, iy iyVar) {
        super(activity);
        this.s = new Paint();
        this.a = gm5Var;
        this.b = iyVar;
        byte b = 0;
        mw mwVar = new mw(this, activity, gm5Var, b);
        this.d = mwVar;
        mwVar.setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
        addView(mwVar, g2i.c(-2.0f, -1));
        bd bdVar = new bd(this, activity, gm5Var, iyVar);
        this.e = bdVar;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -1);
        int M = pm.M(16.0f);
        layoutParams.rightMargin = M;
        layoutParams.leftMargin = M;
        int M2 = pm.M(12.0f);
        layoutParams.bottomMargin = M2;
        layoutParams.topMargin = M2;
        ws7.i(bdVar);
        mwVar.addView(bdVar, layoutParams);
        mwVar.setOnScrollChangeListener(new lw(gm5Var, b));
        setWillNotDraw(false);
    }

    private static void setDiffMarkerSpans(SpannableString spannableString) {
        int i = 0;
        while (i <= spannableString.length()) {
            int indexOf = TextUtils.indexOf((CharSequence) spannableString, '\n', i);
            if (indexOf < 0) {
                indexOf = spannableString.length();
            }
            int e = ip6.e(i, spannableString);
            if (e == 1) {
                spannableString.setSpan(new mk2(19), i, i + 1, 33);
            } else if (e == 2) {
                spannableString.setSpan(new mk2(20), i, i + 1, 33);
            } else if (e == 3 && indexOf > i) {
                spannableString.setSpan(new mk2(6), i, indexOf, 33);
            }
            i = indexOf + 1;
        }
    }

    public final SpannableString a(CharSequence charSequence, String str) {
        SpannableString spannableString = new SpannableString(charSequence);
        setDiffMarkerSpans(spannableString);
        Pattern pattern = ip6.a;
        char[] cArr = new char[spannableString.length()];
        int i = 0;
        for (int i2 = 0; i2 <= spannableString.length(); i2++) {
            if (i2 >= spannableString.length() || spannableString.charAt(i2) == '\n') {
                int e = ip6.e(i, spannableString);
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
        cf2 cf2Var = new cf2(this, spannableString, (byte) 29);
        fs8 fs8Var = tk2.a;
        if (str2.length() == spannableString.length()) {
            String b = fs8.b(str);
            if (!b.isEmpty() && !str2.isEmpty()) {
                tk2.a.e(str2, b, new y72((Object) spannableString, (Object) cf2Var, (byte) 7));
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

    @Override // zse
    public final void f(ArrayList arrayList) {
        gx gxVar = this.c;
        if (gxVar != null) {
            arrayList.add(gxVar);
        }
    }

    @Override // ix
    public int getBoundLeft() {
        if (this.c == null) {
            return -1;
        }
        return qp8.i(this.a, 18.0f, this.c.m() + pm.M(16.0f));
    }

    @Override // ix
    public int getBoundRight() {
        if (this.c == null) {
            return -1;
        }
        return qp8.D(this.a, 18.0f, this.c.n() + pm.M(16.0f));
    }

    @Override // ix
    public int getLastLineBoundRight() {
        if (this.c == null) {
            return -1;
        }
        return qp8.D(this.a, 18.0f, this.c.o() + pm.M(16.0f));
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return qp8.a(this);
    }

    @Override // android.view.View, hte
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
            gxVar.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        StaticLayout staticLayout;
        llc llcVar = this.f;
        if (llcVar != null) {
            if (!llcVar.diff) {
                canvas.drawRect(0.0f, llcVar.continuesPrev ? 0.0f : pm.M(8.0f), getMeasuredWidth(), getMeasuredHeight() - (this.f.continuesNext ? 0 : pm.M(8.0f)), l.u1);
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
                int e = ip6.e(staticLayout.getLineStart(i), text);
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

    public void setBlock(llc llcVar) {
        iy iyVar;
        this.h = null;
        this.f = llcVar;
        this.n = true;
        int i = (!llcVar.diff || (iyVar = this.b) == null) ? 0 : iyVar.L;
        mw mwVar = this.d;
        mwVar.setScrollX(i);
        this.n = false;
        mwVar.setHorizontalScrollBarEnabled(!llcVar.diff);
        mwVar.setPadding(0, llcVar.continuesPrev ? 0 : pm.M(8.0f), 0, llcVar.continuesNext ? 0 : pm.M(8.0f));
        bd bdVar = this.e;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) bdVar.getLayoutParams();
        marginLayoutParams.topMargin = llcVar.continuesPrev ? 0 : pm.M(12.0f);
        marginLayoutParams.bottomMargin = llcVar.continuesNext ? 0 : pm.M(12.0f);
        bdVar.requestLayout();
    }
}
