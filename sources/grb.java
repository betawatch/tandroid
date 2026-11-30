// default package

import android.content.Context;
import android.graphics.Canvas;
import android.os.Bundle;
import android.text.TextPaint;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class grb extends FrameLayout implements hqb {
    public final itb a;
    public final f1a b;
    public final lnb c;
    public final byte d;
    public final byte e;
    public final TextPaint f;
    public int h;
    public int n;
    public final /* synthetic */ ThemeActivity r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public grb(ThemeActivity themeActivity, Context context) {
        super(context);
        vl5 vl5Var;
        this.r = themeActivity;
        this.d = (byte) 12;
        this.e = (byte) 30;
        setWillNotDraw(false);
        TextPaint textPaint = new TextPaint(1);
        this.f = textPaint;
        textPaint.setTextSize(gl.M(16.0f));
        f1a f1aVar = new f1a(context);
        this.b = f1aVar;
        f1aVar.setReportChanges(true);
        f1aVar.setSeparatorsCount(19);
        f1aVar.setDelegate(new us8(this, (byte) 21));
        f1aVar.setImportantForAccessibility(2);
        addView(f1aVar, que.d(-1, 38.0f, 51, 5.0f, 5.0f, 39.0f, 0.0f));
        boolean z = g11.a;
        lnb lnbVar = new lnb(context);
        this.c = lnbVar;
        lnbVar.setBackground(pqb.L0(false));
        lnbVar.f(sc6.M0(2131751789, null), kha.D0, false);
        lnbVar.setOnClickListener(new ava(this, (byte) 16));
        vl5Var = ((e) themeActivity).parentLayout;
        itb itbVar = new itb(context, vl5Var, 0);
        this.a = itbVar;
        itbVar.setImportantForAccessibility(4);
        addView(itbVar, que.d(-1, -2.0f, 51, 0.0f, 53.0f, 0.0f, 0.0f));
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.Mj));
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
        this.b.invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int w0 = pqb.w0(null, pqb.I6, false);
        TextPaint textPaint = this.f;
        textPaint.setColor(w0);
        canvas.drawText(String.valueOf(kha.S0), getMeasuredWidth() - gl.M(39.0f), gl.M(28.0f), textPaint);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.b.getSeekBarAccessibilityDelegate().e(this, accessibilityNodeInfo);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        if (this.h != size) {
            int i3 = kha.S0;
            byte b = this.d;
            this.b.setProgress((i3 - b) / (this.e - b));
            this.h = size;
        }
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        return super.performAccessibilityAction(i, bundle) || this.b.getSeekBarAccessibilityDelegate().g(this, i, bundle);
    }

    @Override // hqb
    public final void updateColors() {
        f1a f1aVar = this.b;
        if (f1aVar == null) {
            return;
        }
        try {
            int w0 = pqb.w0(null, pqb.Mj, false);
            if (w0 != this.n) {
                this.n = w0;
                f1aVar.setOuterColor(w0);
            }
            invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
