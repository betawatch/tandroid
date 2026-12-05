// default package

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class oq4 extends FrameLayout {
    public final vn a;
    public final vn b;

    public oq4(Context context) {
        super(context);
        vn vnVar = new vn(context, true, true, false);
        this.a = vnVar;
        vnVar.setTextSize(pl.M(15.0f));
        vnVar.setTypeface(pl.o());
        int i = lvb.L6;
        jwb.U(vnVar, i, null);
        vnVar.setGravity(ag6.a0 ? 5 : 3);
        addView(vnVar, j0f.d(-1, 20.0f, (ag6.a0 ? 5 : 3) | 80, 21.0f, 15.0f, 21.0f, 2.0f));
        vn vnVar2 = new vn(context, true, true, true);
        this.b = vnVar2;
        vnVar2.b(0.45f, 250L, j63.h);
        vnVar2.setTextSize(pl.M(15.0f));
        jwb.U(vnVar2, i, null);
        vnVar2.setGravity(ag6.a0 ? 3 : 5);
        addView(vnVar2, j0f.d(-2, 20.0f, (ag6.a0 ? 3 : 5) | 80, 21.0f, 15.0f, 21.0f, 2.0f));
        WeakHashMap weakHashMap = zoc.a;
        new noc(R.id.tag_accessibility_heading, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
    }

    public final void a(String str, Runnable runnable) {
        boolean z = !ag6.a0;
        vn vnVar = this.b;
        vnVar.c(str, z, true);
        vnVar.setOnClickListener(new bn3(runnable, (byte) 3));
    }

    public final void b(String str, boolean z) {
        boolean z2;
        vn vnVar = this.a;
        if (z) {
            vnVar.a();
            if (!ag6.a0) {
                z2 = true;
                vnVar.c(str, z2, true);
            }
        }
        z2 = false;
        vnVar.c(str, z2, true);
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
