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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class dwb extends FrameLayout implements kvb {
    public final x5a a;
    public final byte b;
    public final TextPaint c;
    public int d;
    public final /* synthetic */ ThemeActivity e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dwb(ThemeActivity themeActivity, Context context) {
        super(context);
        this.e = themeActivity;
        this.b = (byte) 17;
        setWillNotDraw(false);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        textPaint.setTextSize(ul.M(16.0f));
        x5a x5aVar = new x5a(context);
        this.a = x5aVar;
        x5aVar.setReportChanges(true);
        x5aVar.setSeparatorsCount(18);
        x5aVar.setDelegate(new he9(this, (byte) 15));
        x5aVar.setImportantForAccessibility(2);
        addView(x5aVar, n0f.d(-1, 38.0f, 51, 5.0f, 5.0f, 39.0f, 0.0f));
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.Kj));
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int x0 = svb.x0(null, svb.I6, false);
        TextPaint textPaint = this.c;
        textPaint.setColor(x0);
        canvas.drawText(String.valueOf(fma.T0), getMeasuredWidth() - ul.M(39.0f), ul.M(28.0f), textPaint);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.a.getSeekBarAccessibilityDelegate().e(this, accessibilityNodeInfo);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
        this.a.setProgress(fma.T0 / this.b);
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        return super.performAccessibilityAction(i, bundle) || this.a.getSeekBarAccessibilityDelegate().g(this, i, bundle);
    }

    @Override // kvb
    public final void updateColors() {
        x5a x5aVar = this.a;
        if (x5aVar == null) {
            return;
        }
        try {
            int x0 = svb.x0(null, svb.Kj, false);
            if (x0 != this.d) {
                this.d = x0;
                x5aVar.setOuterColor(x0);
            }
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
