// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class os8 extends FrameLayout {
    public final /* synthetic */ byte a = 1;
    public final ps8 b;

    public os8(Context context, iwb iwbVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        addView(linearLayout, k1f.e(-1, -2, 80));
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        lxb.Y(textView, lxb.g(nwb.G6, 100), iwbVar);
        textView.setTextSize(1, 13.0f);
        op9.q(textView, 17, null, 2131743444);
        linearLayout.addView(textView, k1f.t(-1, -2, 0, 16, 17, 17, 16));
        ps8 ps8Var = new ps8(iwbVar, context, false);
        this.b = ps8Var;
        String M0 = kh6.M0(2131743445, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").setSpan(new wo2(0, context.getDrawable(R.drawable.msg_premium_normal)), 0, 1, 0);
        spannableStringBuilder.append((CharSequence) M0);
        ps8Var.f.setText(spannableStringBuilder);
        linearLayout.addView(ps8Var, k1f.t(-1, 48, 0, 16, 0, 16, 16));
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        ns8 ns8Var;
        ns8 ns8Var2;
        switch (this.a) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName("android.widget.Button");
                ps8 ps8Var = this.b;
                CharSequence text = (!ps8Var.r || (ns8Var2 = ps8Var.h) == null) ? null : ns8Var2.getText();
                if (text == null && (ns8Var = ps8Var.f) != null) {
                    text = ns8Var.getText();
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
    public os8(ps8 ps8Var, Context context) {
        super(context);
        this.b = ps8Var;
    }
}
