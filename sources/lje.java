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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class lje extends FrameLayout implements tie {
    public final a7a a;
    public final byte b;
    public final TextPaint c;
    public int d;
    public final /* synthetic */ ThemeActivity e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lje(ThemeActivity themeActivity, Context context) {
        super(context);
        this.e = themeActivity;
        this.b = (byte) 17;
        setWillNotDraw(false);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        textPaint.setTextSize(nm.M(16.0f));
        a7a a7aVar = new a7a(context);
        this.a = a7aVar;
        a7aVar.setReportChanges(true);
        a7aVar.setSeparatorsCount(18);
        a7aVar.setDelegate(new q19(this, (byte) 19));
        a7aVar.setImportantForAccessibility(2);
        addView(a7aVar, nqh.d(-1, 38.0f, 51, 5.0f, 5.0f, 39.0f, 0.0f));
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.Ej));
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int v0 = aje.v0(null, aje.C6, false);
        TextPaint textPaint = this.c;
        textPaint.setColor(v0);
        canvas.drawText(String.valueOf(fna.U0), getMeasuredWidth() - nm.M(39.0f), nm.M(28.0f), textPaint);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.a.getSeekBarAccessibilityDelegate().e(this, accessibilityNodeInfo);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
        this.a.setProgress(fna.U0 / this.b);
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        return super.performAccessibilityAction(i, bundle) || this.a.getSeekBarAccessibilityDelegate().g(this, i, bundle);
    }

    @Override // tie
    public final void updateColors() {
        a7a a7aVar = this.a;
        if (a7aVar == null) {
            return;
        }
        try {
            int v0 = aje.v0(null, aje.Ej, false);
            if (v0 != this.d) {
                this.d = v0;
                a7aVar.setOuterColor(v0);
            }
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}
