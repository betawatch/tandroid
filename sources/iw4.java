// default package

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class iw4 extends FrameLayout {
    public final kp a;
    public final kp b;

    public iw4(Context context) {
        super(context);
        kp kpVar = new kp(context, true, true, false);
        this.a = kpVar;
        kpVar.setTextSize(cn.M(15.0f));
        kpVar.setTypeface(cn.o());
        int i = d7c.F6;
        f8c.U(kpVar, i, null);
        kpVar.setGravity(uo6.a0 ? 5 : 3);
        addView(kpVar, eff.d(-1, 20.0f, (uo6.a0 ? 5 : 3) | 80, 21.0f, 15.0f, 21.0f, 2.0f));
        kp kpVar2 = new kp(context, true, true, true);
        this.b = kpVar2;
        kpVar2.b(0.45f, 250L, k93.h);
        kpVar2.setTextSize(cn.M(15.0f));
        f8c.U(kpVar2, i, null);
        kpVar2.setGravity(uo6.a0 ? 3 : 5);
        addView(kpVar2, eff.d(-2, 20.0f, (uo6.a0 ? 3 : 5) | 80, 21.0f, 15.0f, 21.0f, 2.0f));
        WeakHashMap weakHashMap = b3d.a;
        new p2d(R.id.tag_accessibility_heading, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
    }

    public final void a(String str, Runnable runnable) {
        boolean z = !uo6.a0;
        kp kpVar = this.b;
        kpVar.c(str, z, true);
        kpVar.setOnClickListener(new or3(runnable, (byte) 3));
    }

    public final void b(String str, boolean z) {
        boolean z2;
        kp kpVar = this.a;
        if (z) {
            kpVar.a();
            if (!uo6.a0) {
                z2 = true;
                kpVar.c(str, z2, true);
            }
        }
        z2 = false;
        kpVar.c(str, z2, true);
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
