// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class m19 extends FrameLayout {
    public final /* synthetic */ byte a = 1;
    public final n19 b;

    public m19(Context context, krd krdVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        addView(linearLayout, tzg.e(-1, -2, 80));
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        qsd.Y(textView, qsd.g(ord.A6, 100), krdVar);
        textView.setTextSize(1, 13.0f);
        de9.p(textView, 17, null, 2131743305);
        linearLayout.addView(textView, tzg.t(-1, -2, 0, 16, 17, 17, 16));
        n19 n19Var = new n19(krdVar, context, false);
        this.b = n19Var;
        String M0 = qo6.M0(2131743306, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").setSpan(new hr2(0, context.getDrawable(R.drawable.msg_premium_normal)), 0, 1, 0);
        spannableStringBuilder.append((CharSequence) M0);
        n19Var.n.setText(spannableStringBuilder);
        linearLayout.addView(n19Var, tzg.t(-1, 48, 0, 16, 0, 16, 16));
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        l19 l19Var;
        l19 l19Var2;
        switch (this.a) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName("android.widget.Button");
                n19 n19Var = this.b;
                CharSequence text = (!n19Var.w || (l19Var2 = n19Var.r) == null) ? null : l19Var2.getText();
                if (text == null && (l19Var = n19Var.n) != null) {
                    text = l19Var.getText();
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
    public m19(n19 n19Var, Context context) {
        super(context);
        this.b = n19Var;
    }
}
