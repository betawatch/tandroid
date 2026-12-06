// default package

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class qq4 extends FrameLayout {
    public final ao a;
    public final ao b;

    public qq4(Context context) {
        super(context);
        ao aoVar = new ao(context, true, true, false);
        this.a = aoVar;
        aoVar.setTextSize(ul.M(15.0f));
        aoVar.setTypeface(ul.o());
        int i = svb.L6;
        qwb.U(aoVar, i, null);
        aoVar.setGravity(fg6.a0 ? 5 : 3);
        addView(aoVar, n0f.d(-1, 20.0f, (fg6.a0 ? 5 : 3) | 80, 21.0f, 15.0f, 21.0f, 2.0f));
        ao aoVar2 = new ao(context, true, true, true);
        this.b = aoVar2;
        aoVar2.b(0.45f, 250L, n63.h);
        aoVar2.setTextSize(ul.M(15.0f));
        qwb.U(aoVar2, i, null);
        aoVar2.setGravity(fg6.a0 ? 3 : 5);
        addView(aoVar2, n0f.d(-2, 20.0f, (fg6.a0 ? 3 : 5) | 80, 21.0f, 15.0f, 21.0f, 2.0f));
        WeakHashMap weakHashMap = gpc.a;
        new uoc(R.id.tag_accessibility_heading, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
    }

    public final void a(String str, Runnable runnable) {
        boolean z = !fg6.a0;
        ao aoVar = this.b;
        aoVar.c(str, z, true);
        aoVar.setOnClickListener(new hn3(runnable, (byte) 3));
    }

    public final void b(String str, boolean z) {
        boolean z2;
        ao aoVar = this.a;
        if (z) {
            aoVar.a();
            if (!fg6.a0) {
                z2 = true;
                aoVar.c(str, z2, true);
            }
        }
        z2 = false;
        aoVar.c(str, z2, true);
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
