// default package

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class hr4 extends FrameLayout {
    public final jo a;
    public final jo b;

    public hr4(Context context) {
        super(context);
        jo joVar = new jo(context, true, true, false);
        this.a = joVar;
        joVar.setTextSize(bm.M(15.0f));
        joVar.setTypeface(bm.o());
        int i = vxb.F6;
        xyb.U(joVar, i, null);
        joVar.setGravity(fi6.a0 ? 5 : 3);
        addView(joVar, x2f.d(-1, 20.0f, (fi6.a0 ? 5 : 3) | 80, 21.0f, 15.0f, 21.0f, 2.0f));
        jo joVar2 = new jo(context, true, true, true);
        this.b = joVar2;
        joVar2.b(0.45f, 250L, f73.h);
        joVar2.setTextSize(bm.M(15.0f));
        xyb.U(joVar2, i, null);
        joVar2.setGravity(fi6.a0 ? 3 : 5);
        addView(joVar2, x2f.d(-2, 20.0f, (fi6.a0 ? 3 : 5) | 80, 21.0f, 15.0f, 21.0f, 2.0f));
        WeakHashMap weakHashMap = jrc.a;
        new xqc(R.id.tag_accessibility_heading, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
    }

    public final void a(String str, Runnable runnable) {
        boolean z = !fi6.a0;
        jo joVar = this.b;
        joVar.c(str, z, true);
        joVar.setOnClickListener(new xn3(runnable, (byte) 3));
    }

    public final void b(String str, boolean z) {
        boolean z2;
        jo joVar = this.a;
        if (z) {
            joVar.a();
            if (!fi6.a0) {
                z2 = true;
                joVar.c(str, z2, true);
            }
        }
        z2 = false;
        joVar.c(str, z2, true);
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
