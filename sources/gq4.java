// default package

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class gq4 extends FrameLayout {
    public final vn a;
    public final vn b;

    public gq4(Context context) {
        super(context);
        vn vnVar = new vn(context, true, true, false);
        this.a = vnVar;
        vnVar.setTextSize(pl.M(15.0f));
        vnVar.setTypeface(pl.o());
        int i = wtb.L6;
        uub.U(vnVar, i, null);
        vnVar.setGravity(qf6.a0 ? 5 : 3);
        addView(vnVar, sye.d(-1, 20.0f, (qf6.a0 ? 5 : 3) | 80, 21.0f, 15.0f, 21.0f, 2.0f));
        vn vnVar2 = new vn(context, true, true, true);
        this.b = vnVar2;
        vnVar2.b(0.45f, 250L, k63.h);
        vnVar2.setTextSize(pl.M(15.0f));
        uub.U(vnVar2, i, null);
        vnVar2.setGravity(qf6.a0 ? 3 : 5);
        addView(vnVar2, sye.d(-2, 20.0f, (qf6.a0 ? 3 : 5) | 80, 21.0f, 15.0f, 21.0f, 2.0f));
        WeakHashMap weakHashMap = knc.a;
        new ymc(R.id.tag_accessibility_heading, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
    }

    public final void a(String str, Runnable runnable) {
        boolean z = !qf6.a0;
        vn vnVar = this.b;
        vnVar.c(str, z, true);
        vnVar.setOnClickListener(new cn3(runnable, (byte) 2));
    }

    public final void b(String str, boolean z) {
        boolean z2;
        vn vnVar = this.a;
        if (z) {
            vnVar.a();
            if (!qf6.a0) {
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
