// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class m09 extends FrameLayout {
    public final /* synthetic */ byte a = 1;
    public final n09 b;

    public m09(Context context, bqd bqdVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        addView(linearLayout, hyg.e(-1, -2, 80));
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        hrd.Y(textView, hrd.g(fqd.A6, 100), bqdVar);
        textView.setTextSize(1, 13.0f);
        dd9.p(textView, 17, null, 2131743305);
        linearLayout.addView(textView, hyg.t(-1, -2, 0, 16, 17, 17, 16));
        n09 n09Var = new n09(bqdVar, context, false);
        this.b = n09Var;
        String M0 = oo6.M0(2131743306, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").setSpan(new gr2(0, context.getDrawable(R.drawable.msg_premium_normal)), 0, 1, 0);
        spannableStringBuilder.append((CharSequence) M0);
        n09Var.n.setText(spannableStringBuilder);
        linearLayout.addView(n09Var, hyg.t(-1, 48, 0, 16, 0, 16, 16));
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        l09 l09Var;
        l09 l09Var2;
        switch (this.a) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName("android.widget.Button");
                n09 n09Var = this.b;
                CharSequence text = (!n09Var.w || (l09Var2 = n09Var.r) == null) ? null : l09Var2.getText();
                if (text == null && (l09Var = n09Var.n) != null) {
                    text = l09Var.getText();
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
    public m09(n09 n09Var, Context context) {
        super(context);
        this.b = n09Var;
    }
}
