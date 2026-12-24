// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class bv8 extends FrameLayout {
    public final /* synthetic */ byte a = 1;
    public final cv8 b;

    public bv8(Context context, k0c k0cVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        addView(linearLayout, n6f.e(-1, -2, 80));
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        r1c.Y(textView, r1c.g(p0c.A6, 100), k0cVar);
        textView.setTextSize(1, 13.0f);
        nu9.q(textView, 17, null, 2131743333);
        linearLayout.addView(textView, n6f.t(-1, -2, 0, 16, 17, 17, 16));
        cv8 cv8Var = new cv8(k0cVar, context, false);
        this.b = cv8Var;
        String M0 = wi6.M0(2131743334, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").setSpan(new gp2(0, context.getDrawable(R.drawable.msg_premium_normal)), 0, 1, 0);
        spannableStringBuilder.append((CharSequence) M0);
        cv8Var.n.setText(spannableStringBuilder);
        linearLayout.addView(cv8Var, n6f.t(-1, 48, 0, 16, 0, 16, 16));
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        av8 av8Var;
        av8 av8Var2;
        switch (this.a) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName("android.widget.Button");
                cv8 cv8Var = this.b;
                CharSequence text = (!cv8Var.w || (av8Var2 = cv8Var.r) == null) ? null : av8Var2.getText();
                if (text == null && (av8Var = cv8Var.n) != null) {
                    text = av8Var.getText();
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
    public bv8(cv8 cv8Var, Context context) {
        super(context);
        this.b = cv8Var;
    }
}
