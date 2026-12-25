// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class q09 extends FrameLayout {
    public final /* synthetic */ byte a = 1;
    public final r09 b;

    public q09(Context context, z6c z6cVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        addView(linearLayout, eff.e(-1, -2, 80));
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        f8c.Y(textView, f8c.g(d7c.A6, 100), z6cVar);
        textView.setTextSize(1, 13.0f);
        hd9.p(textView, 17, null, 2131743305);
        linearLayout.addView(textView, eff.t(-1, -2, 0, 16, 17, 17, 16));
        r09 r09Var = new r09(z6cVar, context, false);
        this.b = r09Var;
        String M0 = uo6.M0(2131743306, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").setSpan(new nr2(0, context.getDrawable(R.drawable.msg_premium_normal)), 0, 1, 0);
        spannableStringBuilder.append((CharSequence) M0);
        r09Var.n.setText(spannableStringBuilder);
        linearLayout.addView(r09Var, eff.t(-1, 48, 0, 16, 0, 16, 16));
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        p09 p09Var;
        p09 p09Var2;
        switch (this.a) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName("android.widget.Button");
                r09 r09Var = this.b;
                CharSequence text = (!r09Var.w || (p09Var2 = r09Var.r) == null) ? null : p09Var2.getText();
                if (text == null && (p09Var = r09Var.n) != null) {
                    text = p09Var.getText();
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
    public q09(r09 r09Var, Context context) {
        super(context);
        this.b = r09Var;
    }
}
