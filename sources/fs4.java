// default package

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class fs4 extends FrameLayout {
    public final vo a;
    public final vo b;

    public fs4(Context context) {
        super(context);
        vo voVar = new vo(context, true, true, false);
        this.a = voVar;
        voVar.setTextSize(nm.M(15.0f));
        voVar.setTypeface(nm.o());
        int i = aje.F6;
        cke.U(voVar, i, null);
        voVar.setGravity(ki6.a0 ? 5 : 3);
        addView(voVar, nqh.d(-1, 20.0f, (ki6.a0 ? 5 : 3) | 80, 21.0f, 15.0f, 21.0f, 2.0f));
        vo voVar2 = new vo(context, true, true, true);
        this.b = voVar2;
        voVar2.b(0.45f, 250L, h63.h);
        voVar2.setTextSize(nm.M(15.0f));
        cke.U(voVar2, i, null);
        voVar2.setGravity(ki6.a0 ? 3 : 5);
        addView(voVar2, nqh.d(-2, 20.0f, (ki6.a0 ? 3 : 5) | 80, 21.0f, 15.0f, 21.0f, 2.0f));
        WeakHashMap weakHashMap = fef.a;
        new tdf(R.id.tag_accessibility_heading, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
    }

    public final void a(String str, Runnable runnable) {
        boolean z = !ki6.a0;
        vo voVar = this.b;
        voVar.c(str, z, true);
        voVar.setOnClickListener(new jo3(runnable, (byte) 3));
    }

    public final void b(String str, boolean z) {
        boolean z2;
        vo voVar = this.a;
        if (z) {
            voVar.a();
            if (!ki6.a0) {
                z2 = true;
                voVar.c(str, z2, true);
            }
        }
        z2 = false;
        voVar.c(str, z2, true);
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
