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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class nyb extends FrameLayout implements vxb {
    public final s7a a;
    public final byte b;
    public final TextPaint c;
    public int d;
    public final /* synthetic */ ThemeActivity e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nyb(ThemeActivity themeActivity, Context context) {
        super(context);
        this.e = themeActivity;
        this.b = (byte) 17;
        setWillNotDraw(false);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        textPaint.setTextSize(bm.M(16.0f));
        s7a s7aVar = new s7a(context);
        this.a = s7aVar;
        s7aVar.setReportChanges(true);
        s7aVar.setSeparatorsCount(18);
        s7aVar.setDelegate(new r89(this, (byte) 16));
        s7aVar.setImportantForAccessibility(2);
        addView(s7aVar, h3f.d(-1, 38.0f, 51, 5.0f, 5.0f, 39.0f, 0.0f));
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.Ej));
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int v0 = cyb.v0(null, cyb.C6, false);
        TextPaint textPaint = this.c;
        textPaint.setColor(v0);
        canvas.drawText(String.valueOf(goa.U0), getMeasuredWidth() - bm.M(39.0f), bm.M(28.0f), textPaint);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.a.getSeekBarAccessibilityDelegate().e(this, accessibilityNodeInfo);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
        this.a.setProgress(goa.U0 / this.b);
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        return super.performAccessibilityAction(i, bundle) || this.a.getSeekBarAccessibilityDelegate().g(this, i, bundle);
    }

    @Override // vxb
    public final void updateColors() {
        s7a s7aVar = this.a;
        if (s7aVar == null) {
            return;
        }
        try {
            int v0 = cyb.v0(null, cyb.Ej, false);
            if (v0 != this.d) {
                this.d = v0;
                s7aVar.setOuterColor(v0);
            }
            invalidate();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }
}
