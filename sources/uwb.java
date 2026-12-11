// default package

import android.content.Context;
import android.graphics.Canvas;
import android.os.Bundle;
import android.text.TextPaint;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class uwb extends FrameLayout implements bwb {
    public final l6a a;
    public final byte b;
    public final TextPaint c;
    public int d;
    public final /* synthetic */ ThemeActivity e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uwb(ThemeActivity themeActivity, Context context) {
        super(context);
        this.e = themeActivity;
        this.b = (byte) 17;
        setWillNotDraw(false);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        textPaint.setTextSize(am.M(16.0f));
        l6a l6aVar = new l6a(context);
        this.a = l6aVar;
        l6aVar.setReportChanges(true);
        l6aVar.setSeparatorsCount(18);
        l6aVar.setDelegate(new fu8(this, (byte) 20));
        l6aVar.setImportantForAccessibility(2);
        addView(l6aVar, b1f.d(-1, 38.0f, 51, 5.0f, 5.0f, 39.0f, 0.0f));
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.Kj));
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int x0 = jwb.x0(null, jwb.I6, false);
        TextPaint textPaint = this.c;
        textPaint.setColor(x0);
        canvas.drawText(String.valueOf(uma.T0), getMeasuredWidth() - am.M(39.0f), am.M(28.0f), textPaint);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.a.getSeekBarAccessibilityDelegate().e(this, accessibilityNodeInfo);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
        this.a.setProgress(uma.T0 / this.b);
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        return super.performAccessibilityAction(i, bundle) || this.a.getSeekBarAccessibilityDelegate().g(this, i, bundle);
    }

    @Override // bwb
    public final void updateColors() {
        l6a l6aVar = this.a;
        if (l6aVar == null) {
            return;
        }
        try {
            int x0 = jwb.x0(null, jwb.Kj, false);
            if (x0 != this.d) {
                this.d = x0;
                l6aVar.setOuterColor(x0);
            }
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}
