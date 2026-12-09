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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class exb extends FrameLayout implements fwb {
    public final gzb a;
    public final r6a b;
    public final ktb c;
    public final byte d;
    public final byte e;
    public final TextPaint f;
    public int h;
    public int n;
    public final /* synthetic */ ThemeActivity r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public exb(ThemeActivity themeActivity, Context context) {
        super(context);
        jq5 jq5Var;
        this.r = themeActivity;
        this.d = (byte) 12;
        this.e = (byte) 30;
        setWillNotDraw(false);
        TextPaint textPaint = new TextPaint(1);
        this.f = textPaint;
        textPaint.setTextSize(bm.M(16.0f));
        r6a r6aVar = new r6a(context);
        this.b = r6aVar;
        r6aVar.setReportChanges(true);
        r6aVar.setSeparatorsCount(19);
        r6aVar.setDelegate(new dk9(this, (byte) 14));
        r6aVar.setImportantForAccessibility(2);
        addView(r6aVar, k1f.d(-1, 38.0f, 51, 5.0f, 5.0f, 39.0f, 0.0f));
        boolean z = o21.a;
        ktb ktbVar = new ktb(context);
        this.c = ktbVar;
        ktbVar.setBackground(nwb.M0(false));
        ktbVar.f(kh6.M0(2131751790, null), bna.C0, false);
        ktbVar.setOnClickListener(new lra(this, (byte) 20));
        jq5Var = ((e) themeActivity).parentLayout;
        gzb gzbVar = new gzb(context, jq5Var, 0);
        this.a = gzbVar;
        gzbVar.setImportantForAccessibility(4);
        addView(gzbVar, k1f.d(-1, -2.0f, 51, 0.0f, 53.0f, 0.0f, 0.0f));
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.Kj));
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
        this.b.invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int x0 = nwb.x0(null, nwb.I6, false);
        TextPaint textPaint = this.f;
        textPaint.setColor(x0);
        canvas.drawText(String.valueOf(bna.R0), getMeasuredWidth() - bm.M(39.0f), bm.M(28.0f), textPaint);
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
            int i3 = bna.R0;
            byte b = this.d;
            this.b.setProgress((i3 - b) / (this.e - b));
            this.h = size;
        }
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        return super.performAccessibilityAction(i, bundle) || this.b.getSeekBarAccessibilityDelegate().g(this, i, bundle);
    }

    @Override // fwb
    public final void updateColors() {
        r6a r6aVar = this.b;
        if (r6aVar == null) {
            return;
        }
        try {
            int x0 = nwb.x0(null, nwb.Kj, false);
            if (x0 != this.n) {
                this.n = x0;
                r6aVar.setOuterColor(x0);
            }
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}
