// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class bt8 extends FrameLayout {
    public final /* synthetic */ byte a = 1;
    public final ct8 b;

    public bt8(Context context, wie wieVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        addView(linearLayout, nqh.e(-1, -2, 80));
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        cke.Y(textView, cke.g(aje.A6, 100), wieVar);
        textView.setTextSize(1, 13.0f);
        g59.p(textView, 17, null, 2131743305);
        linearLayout.addView(textView, nqh.t(-1, -2, 0, 16, 17, 17, 16));
        ct8 ct8Var = new ct8(wieVar, context, false);
        this.b = ct8Var;
        String M0 = ki6.M0(2131743306, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").setSpan(new so2(0, context.getDrawable(R.drawable.msg_premium_normal)), 0, 1, 0);
        spannableStringBuilder.append((CharSequence) M0);
        ct8Var.n.setText(spannableStringBuilder);
        linearLayout.addView(ct8Var, nqh.t(-1, 48, 0, 16, 0, 16, 16));
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        at8 at8Var;
        at8 at8Var2;
        switch (this.a) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName("android.widget.Button");
                ct8 ct8Var = this.b;
                CharSequence text = (!ct8Var.w || (at8Var2 = ct8Var.r) == null) ? null : at8Var2.getText();
                if (text == null && (at8Var = ct8Var.n) != null) {
                    text = at8Var.getText();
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
    public bt8(ct8 ct8Var, Context context) {
        super(context);
        this.b = ct8Var;
    }
}
