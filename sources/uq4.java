// default package

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class uq4 extends FrameLayout {
    public final io a;
    public final io b;

    public uq4(Context context) {
        super(context);
        io ioVar = new io(context, true, true, false);
        this.a = ioVar;
        ioVar.setTextSize(am.M(15.0f));
        ioVar.setTypeface(am.o());
        int i = jwb.L6;
        hxb.U(ioVar, i, null);
        ioVar.setGravity(jh6.a0 ? 5 : 3);
        addView(ioVar, b1f.d(-1, 20.0f, (jh6.a0 ? 5 : 3) | 80, 21.0f, 15.0f, 21.0f, 2.0f));
        io ioVar2 = new io(context, true, true, true);
        this.b = ioVar2;
        ioVar2.b(0.45f, 250L, r63.h);
        ioVar2.setTextSize(am.M(15.0f));
        hxb.U(ioVar2, i, null);
        ioVar2.setGravity(jh6.a0 ? 3 : 5);
        addView(ioVar2, b1f.d(-2, 20.0f, (jh6.a0 ? 3 : 5) | 80, 21.0f, 15.0f, 21.0f, 2.0f));
        WeakHashMap weakHashMap = qpc.a;
        new epc(R.id.tag_accessibility_heading, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
    }

    public final void a(String str, Runnable runnable) {
        boolean z = !jh6.a0;
        io ioVar = this.b;
        ioVar.c(str, z, true);
        ioVar.setOnClickListener(new kn3(runnable, (byte) 3));
    }

    public final void b(String str, boolean z) {
        boolean z2;
        io ioVar = this.a;
        if (z) {
            ioVar.a();
            if (!jh6.a0) {
                z2 = true;
                ioVar.c(str, z2, true);
            }
        }
        z2 = false;
        ioVar.c(str, z2, true);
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
