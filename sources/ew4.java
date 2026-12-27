// default package

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ew4 extends FrameLayout {
    public final ip a;
    public final ip b;

    public ew4(Context context) {
        super(context);
        ip ipVar = new ip(context, true, true, false);
        this.a = ipVar;
        ipVar.setTextSize(an.M(15.0f));
        ipVar.setTypeface(an.o());
        int i = ord.F6;
        qsd.U(ipVar, i, null);
        ipVar.setGravity(qo6.a0 ? 5 : 3);
        addView(ipVar, tzg.d(-1, 20.0f, (qo6.a0 ? 5 : 3) | 80, 21.0f, 15.0f, 21.0f, 2.0f));
        ip ipVar2 = new ip(context, true, true, true);
        this.b = ipVar2;
        ipVar2.b(0.45f, 250L, d93.h);
        ipVar2.setTextSize(an.M(15.0f));
        qsd.U(ipVar2, i, null);
        ipVar2.setGravity(qo6.a0 ? 3 : 5);
        addView(ipVar2, tzg.d(-2, 20.0f, (qo6.a0 ? 3 : 5) | 80, 21.0f, 15.0f, 21.0f, 2.0f));
        WeakHashMap weakHashMap = sne.a;
        new gne(R.id.tag_accessibility_heading, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
    }

    public final void a(String str, Runnable runnable) {
        boolean z = !qo6.a0;
        ip ipVar = this.b;
        ipVar.c(str, z, true);
        ipVar.setOnClickListener(new jr3(runnable, (byte) 3));
    }

    public final void b(String str, boolean z) {
        boolean z2;
        ip ipVar = this.a;
        if (z) {
            ipVar.a();
            if (!qo6.a0) {
                z2 = true;
                ipVar.c(str, z2, true);
            }
        }
        z2 = false;
        ipVar.c(str, z2, true);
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
