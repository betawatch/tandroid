// default package

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class fq4 extends FrameLayout {
    public final un a;
    public final un b;

    public fq4(Context context) {
        super(context);
        un unVar = new un(context, true, true, false);
        this.a = unVar;
        unVar.setTextSize(ol.M(15.0f));
        unVar.setTypeface(ol.o());
        int i = xtb.L6;
        vub.U(unVar, i, null);
        unVar.setGravity(pf6.a0 ? 5 : 3);
        addView(unVar, tye.d(-1, 20.0f, (pf6.a0 ? 5 : 3) | 80, 21.0f, 15.0f, 21.0f, 2.0f));
        un unVar2 = new un(context, true, true, true);
        this.b = unVar2;
        unVar2.b(0.45f, 250L, j63.h);
        unVar2.setTextSize(ol.M(15.0f));
        vub.U(unVar2, i, null);
        unVar2.setGravity(pf6.a0 ? 3 : 5);
        addView(unVar2, tye.d(-2, 20.0f, (pf6.a0 ? 3 : 5) | 80, 21.0f, 15.0f, 21.0f, 2.0f));
        WeakHashMap weakHashMap = knc.a;
        new ymc(R.id.tag_accessibility_heading, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
    }

    public final void a(String str, Runnable runnable) {
        boolean z = !pf6.a0;
        un unVar = this.b;
        unVar.c(str, z, true);
        unVar.setOnClickListener(new bn3(runnable, (byte) 2));
    }

    public final void b(String str, boolean z) {
        boolean z2;
        un unVar = this.a;
        if (z) {
            unVar.a();
            if (!pf6.a0) {
                z2 = true;
                unVar.c(str, z2, true);
            }
        }
        z2 = false;
        unVar.c(str, z2, true);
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
