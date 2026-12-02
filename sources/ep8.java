// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class ep8 extends FrameLayout {
    public final /* synthetic */ byte a = 1;
    public final fp8 b;

    public ep8(Context context, atb atbVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        addView(linearLayout, vxe.e(-1, -2, 80));
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        cub.Y(textView, cub.g(etb.G6, 100), atbVar);
        textView.setTextSize(1, 13.0f);
        nm9.p(textView, 17, null, 2131743498);
        linearLayout.addView(textView, vxe.t(-1, -2, 0, 16, 17, 17, 16));
        fp8 fp8Var = new fp8(atbVar, context, false);
        this.b = fp8Var;
        String M0 = ue6.M0(2131743499, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").setSpan(new zn2(0, context.getDrawable(R.drawable.msg_premium_normal)), 0, 1, 0);
        spannableStringBuilder.append((CharSequence) M0);
        fp8Var.f.setText(spannableStringBuilder);
        linearLayout.addView(fp8Var, vxe.t(-1, 48, 0, 16, 0, 16, 16));
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        dp8 dp8Var;
        dp8 dp8Var2;
        switch (this.a) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName("android.widget.Button");
                fp8 fp8Var = this.b;
                CharSequence text = (!fp8Var.r || (dp8Var2 = fp8Var.h) == null) ? null : dp8Var2.getText();
                if (text == null && (dp8Var = fp8Var.f) != null) {
                    text = dp8Var.getText();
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
    public ep8(fp8 fp8Var, Context context) {
        super(context);
        this.b = fp8Var;
    }
}
