// default package

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class lp4 extends FrameLayout {
    public final hn a;
    public final hn b;

    public lp4(Context context) {
        super(context);
        hn hnVar = new hn(context, true, true, false);
        this.a = hnVar;
        hnVar.setTextSize(gl.M(15.0f));
        hnVar.setTypeface(gl.o());
        int i = etb.L6;
        cub.U(hnVar, i, null);
        hnVar.setGravity(ue6.a0 ? 5 : 3);
        addView(hnVar, vxe.d(-1, 20.0f, (ue6.a0 ? 5 : 3) | 80, 21.0f, 15.0f, 21.0f, 2.0f));
        hn hnVar2 = new hn(context, true, true, true);
        this.b = hnVar2;
        hnVar2.b(0.45f, 250L, q53.h);
        hnVar2.setTextSize(gl.M(15.0f));
        cub.U(hnVar2, i, null);
        hnVar2.setGravity(ue6.a0 ? 3 : 5);
        addView(hnVar2, vxe.d(-2, 20.0f, (ue6.a0 ? 3 : 5) | 80, 21.0f, 15.0f, 21.0f, 2.0f));
        WeakHashMap weakHashMap = pmc.a;
        new dmc(R.id.tag_accessibility_heading, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
    }

    public final void a(String str, Runnable runnable) {
        boolean z = !ue6.a0;
        hn hnVar = this.b;
        hnVar.c(str, z, true);
        hnVar.setOnClickListener(new im3(runnable, (byte) 2));
    }

    public final void b(String str, boolean z) {
        boolean z2;
        hn hnVar = this.a;
        if (z) {
            hnVar.a();
            if (!ue6.a0) {
                z2 = true;
                hnVar.c(str, z2, true);
            }
        }
        z2 = false;
        hnVar.c(str, z2, true);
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
