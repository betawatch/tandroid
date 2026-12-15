// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class et8 extends FrameLayout {
    public final /* synthetic */ byte a = 1;
    public final ft8 b;

    public et8(Context context, rxb rxbVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        addView(linearLayout, x2f.e(-1, -2, 80));
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        xyb.Y(textView, xyb.g(vxb.A6, 100), rxbVar);
        textView.setTextSize(1, 13.0f);
        ms9.p(textView, 17, null, 2131743414);
        linearLayout.addView(textView, x2f.t(-1, -2, 0, 16, 17, 17, 16));
        ft8 ft8Var = new ft8(rxbVar, context, false);
        this.b = ft8Var;
        String M0 = fi6.M0(2131743415, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").setSpan(new ip2(0, context.getDrawable(R.drawable.msg_premium_normal)), 0, 1, 0);
        spannableStringBuilder.append((CharSequence) M0);
        ft8Var.f.setText(spannableStringBuilder);
        linearLayout.addView(ft8Var, x2f.t(-1, 48, 0, 16, 0, 16, 16));
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        dt8 dt8Var;
        dt8 dt8Var2;
        switch (this.a) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName("android.widget.Button");
                ft8 ft8Var = this.b;
                CharSequence text = (!ft8Var.r || (dt8Var2 = ft8Var.h) == null) ? null : dt8Var2.getText();
                if (text == null && (dt8Var = ft8Var.f) != null) {
                    text = dt8Var.getText();
                }
                if (text != null) {
                    accessibilityNodeInfo.setText(text);
                    if (getContentDescription() == null) {
                        accessibilityNodeInfo.setContentDescription(text);
                        break;
                    }
                }
                break;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public et8(ft8 ft8Var, Context context) {
        super(context);
        this.b = ft8Var;
    }
}
