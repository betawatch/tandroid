// default package

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class kw4 extends FrameLayout {
    public final kp a;
    public final kp b;

    public kw4(Context context) {
        super(context);
        kp kpVar = new kp(context, true, true, false);
        this.a = kpVar;
        kpVar.setTextSize(cn.M(15.0f));
        kpVar.setTypeface(cn.o());
        int i = l8c.F6;
        n9c.U(kpVar, i, null);
        kpVar.setGravity(xo6.a0 ? 5 : 3);
        addView(kpVar, mgf.d(-1, 20.0f, (xo6.a0 ? 5 : 3) | 80, 21.0f, 15.0f, 21.0f, 2.0f));
        kp kpVar2 = new kp(context, true, true, true);
        this.b = kpVar2;
        kpVar2.b(0.45f, 250L, m93.h);
        kpVar2.setTextSize(cn.M(15.0f));
        n9c.U(kpVar2, i, null);
        kpVar2.setGravity(xo6.a0 ? 3 : 5);
        addView(kpVar2, mgf.d(-2, 20.0f, (xo6.a0 ? 3 : 5) | 80, 21.0f, 15.0f, 21.0f, 2.0f));
        WeakHashMap weakHashMap = m4d.a;
        new a4d(R.id.tag_accessibility_heading, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
    }

    public final void a(String str, Runnable runnable) {
        boolean z = !xo6.a0;
        kp kpVar = this.b;
        kpVar.c(str, z, true);
        kpVar.setOnClickListener(new qr3(runnable, (byte) 3));
    }

    public final void b(String str, boolean z) {
        boolean z2;
        kp kpVar = this.a;
        if (z) {
            kpVar.a();
            if (!xo6.a0) {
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
