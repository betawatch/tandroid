// default package

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class po4 extends FrameLayout {
    public final in a;
    public final in b;

    public po4(Context context) {
        super(context);
        in inVar = new in(context, true, true, false);
        this.a = inVar;
        inVar.setTextSize(hl.M(15.0f));
        inVar.setTypeface(hl.o());
        int i = xrb.L6;
        vsb.U(inVar, i, null);
        inVar.setGravity(xd6.a0 ? 5 : 3);
        addView(inVar, rwe.d(-1, 20.0f, (xd6.a0 ? 5 : 3) | 80, 21.0f, 15.0f, 21.0f, 2.0f));
        in inVar2 = new in(context, true, true, true);
        this.b = inVar2;
        inVar2.b(0.45f, 250L, v43.h);
        inVar2.setTextSize(hl.M(15.0f));
        vsb.U(inVar2, i, null);
        inVar2.setGravity(xd6.a0 ? 3 : 5);
        addView(inVar2, rwe.d(-2, 20.0f, (xd6.a0 ? 3 : 5) | 80, 21.0f, 15.0f, 21.0f, 2.0f));
        WeakHashMap weakHashMap = hlc.a;
        new vkc(R.id.tag_accessibility_heading, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
    }

    public final void a(String str, Runnable runnable) {
        boolean z = !xd6.a0;
        in inVar = this.b;
        inVar.c(str, z, true);
        inVar.setOnClickListener(new ql3(runnable, (byte) 2));
    }

    public final void b(String str, boolean z) {
        boolean z2;
        in inVar = this.a;
        if (z) {
            inVar.a();
            if (!xd6.a0) {
                z2 = true;
                inVar.c(str, z2, true);
            }
        }
        z2 = false;
        inVar.c(str, z2, true);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setText(this.a.getText());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }
}
