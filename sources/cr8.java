// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class cr8 extends FrameLayout {
    public final /* synthetic */ byte a = 1;
    public final dr8 b;

    public cr8(Context context, hvb hvbVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        addView(linearLayout, j0f.e(-1, -2, 80));
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        jwb.Y(textView, jwb.g(lvb.G6, 100), hvbVar);
        textView.setTextSize(1, 13.0f);
        io9.p(textView, 17, null, 2131743452);
        linearLayout.addView(textView, j0f.t(-1, -2, 0, 16, 17, 17, 16));
        dr8 dr8Var = new dr8(hvbVar, context, false);
        this.b = dr8Var;
        String M0 = ag6.M0(2131743453, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").setSpan(new no2(0, context.getDrawable(R.drawable.msg_premium_normal)), 0, 1, 0);
        spannableStringBuilder.append((CharSequence) M0);
        dr8Var.f.setText(spannableStringBuilder);
        linearLayout.addView(dr8Var, j0f.t(-1, 48, 0, 16, 0, 16, 16));
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        br8 br8Var;
        br8 br8Var2;
        switch (this.a) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName("android.widget.Button");
                dr8 dr8Var = this.b;
                CharSequence text = (!dr8Var.r || (br8Var2 = dr8Var.h) == null) ? null : br8Var2.getText();
                if (text == null && (br8Var = dr8Var.f) != null) {
                    text = br8Var.getText();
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
    public cr8(dr8 dr8Var, Context context) {
        super(context);
        this.b = dr8Var;
    }
}
