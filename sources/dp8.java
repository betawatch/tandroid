// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class dp8 extends FrameLayout {
    public final /* synthetic */ byte a = 1;
    public final ep8 b;

    public dp8(Context context, ysb ysbVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        addView(linearLayout, uxe.e(-1, -2, 80));
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        aub.Y(textView, aub.g(ctb.G6, 100), ysbVar);
        textView.setTextSize(1, 13.0f);
        mm9.p(textView, 17, null, 2131743503);
        linearLayout.addView(textView, uxe.t(-1, -2, 0, 16, 17, 17, 16));
        ep8 ep8Var = new ep8(ysbVar, context, false);
        this.b = ep8Var;
        String M0 = ve6.M0(2131743504, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").setSpan(new zn2(0, context.getDrawable(R.drawable.msg_premium_normal)), 0, 1, 0);
        spannableStringBuilder.append((CharSequence) M0);
        ep8Var.f.setText(spannableStringBuilder);
        linearLayout.addView(ep8Var, uxe.t(-1, 48, 0, 16, 0, 16, 16));
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        cp8 cp8Var;
        cp8 cp8Var2;
        switch (this.a) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName("android.widget.Button");
                ep8 ep8Var = this.b;
                CharSequence text = (!ep8Var.r || (cp8Var2 = ep8Var.h) == null) ? null : cp8Var2.getText();
                if (text == null && (cp8Var = ep8Var.f) != null) {
                    text = cp8Var.getText();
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
    public dp8(ep8 ep8Var, Context context) {
        super(context);
        this.b = ep8Var;
    }
}
