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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class nub extends FrameLayout implements ptb {
    public final pwb a;
    public final f4a b;
    public final uqb c;
    public final byte d;
    public final byte e;
    public final TextPaint f;
    public int h;
    public int n;
    public final /* synthetic */ ThemeActivity r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nub(ThemeActivity themeActivity, Context context) {
        super(context);
        so5 so5Var;
        this.r = themeActivity;
        this.d = (byte) 12;
        this.e = (byte) 30;
        setWillNotDraw(false);
        TextPaint textPaint = new TextPaint(1);
        this.f = textPaint;
        textPaint.setTextSize(pl.M(16.0f));
        f4a f4aVar = new f4a(context);
        this.b = f4aVar;
        f4aVar.setReportChanges(true);
        f4aVar.setSeparatorsCount(19);
        f4aVar.setDelegate(new yc9(this, (byte) 15));
        f4aVar.setImportantForAccessibility(2);
        addView(f4aVar, sye.d(-1, 38.0f, 51, 5.0f, 5.0f, 39.0f, 0.0f));
        boolean z = e21.a;
        uqb uqbVar = new uqb(context);
        this.c = uqbVar;
        uqbVar.setBackground(wtb.L0(false));
        uqbVar.f(qf6.M0(2131751789, null), mka.C0, false);
        uqbVar.setOnClickListener(new gya(this, (byte) 16));
        so5Var = ((e) themeActivity).parentLayout;
        pwb pwbVar = new pwb(context, so5Var, 0);
        this.a = pwbVar;
        pwbVar.setImportantForAccessibility(4);
        addView(pwbVar, sye.d(-1, -2.0f, 51, 0.0f, 53.0f, 0.0f, 0.0f));
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.Mj));
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
        this.b.invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int w0 = wtb.w0(null, wtb.I6, false);
        TextPaint textPaint = this.f;
        textPaint.setColor(w0);
        canvas.drawText(String.valueOf(mka.R0), getMeasuredWidth() - pl.M(39.0f), pl.M(28.0f), textPaint);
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
            int i3 = mka.R0;
            byte b = this.d;
            this.b.setProgress((i3 - b) / (this.e - b));
            this.h = size;
        }
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        return super.performAccessibilityAction(i, bundle) || this.b.getSeekBarAccessibilityDelegate().g(this, i, bundle);
    }

    @Override // ptb
    public final void updateColors() {
        f4a f4aVar = this.b;
        if (f4aVar == null) {
            return;
        }
        try {
            int w0 = wtb.w0(null, wtb.Mj, false);
            if (w0 != this.n) {
                this.n = w0;
                f4aVar.setOuterColor(w0);
            }
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
