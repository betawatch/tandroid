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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class iub extends FrameLayout implements ptb {
    public final f4a a;
    public final byte b;
    public final TextPaint c;
    public int d;
    public final /* synthetic */ ThemeActivity e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iub(ThemeActivity themeActivity, Context context) {
        super(context);
        this.e = themeActivity;
        this.b = (byte) 17;
        setWillNotDraw(false);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        textPaint.setTextSize(ol.M(16.0f));
        f4a f4aVar = new f4a(context);
        this.a = f4aVar;
        f4aVar.setReportChanges(true);
        f4aVar.setSeparatorsCount(18);
        f4aVar.setDelegate(new v59(this, (byte) 15));
        f4aVar.setImportantForAccessibility(2);
        addView(f4aVar, tye.d(-1, 38.0f, 51, 5.0f, 5.0f, 39.0f, 0.0f));
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.Mj));
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int w0 = xtb.w0(null, xtb.I6, false);
        TextPaint textPaint = this.c;
        textPaint.setColor(w0);
        canvas.drawText(String.valueOf(mka.T0), getMeasuredWidth() - ol.M(39.0f), ol.M(28.0f), textPaint);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.a.getSeekBarAccessibilityDelegate().e(this, accessibilityNodeInfo);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
        this.a.setProgress(mka.T0 / this.b);
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        return super.performAccessibilityAction(i, bundle) || this.a.getSeekBarAccessibilityDelegate().g(this, i, bundle);
    }

    @Override // ptb
    public final void updateColors() {
        f4a f4aVar = this.a;
        if (f4aVar == null) {
            return;
        }
        try {
            int w0 = xtb.w0(null, xtb.Mj, false);
            if (w0 != this.d) {
                this.d = w0;
                f4aVar.setOuterColor(w0);
            }
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
