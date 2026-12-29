// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class tu8 extends FrameLayout {
    public final /* synthetic */ byte a = 1;
    public final uu8 b;

    public tu8(Context context, ule uleVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        addView(linearLayout, euh.e(-1, -2, 80));
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        ane.Y(textView, ane.g(yle.A6, 100), uleVar);
        textView.setTextSize(1, 13.0f);
        y69.p(textView, 17, null, 2131743271);
        linearLayout.addView(textView, euh.t(-1, -2, 0, 16, 17, 17, 16));
        uu8 uu8Var = new uu8(uleVar, context, false);
        this.b = uu8Var;
        String M0 = fj6.M0(2131743272, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").setSpan(new to2(0, context.getDrawable(R.drawable.msg_premium_normal)), 0, 1, 0);
        spannableStringBuilder.append((CharSequence) M0);
        uu8Var.n.setText(spannableStringBuilder);
        linearLayout.addView(uu8Var, euh.t(-1, 48, 0, 16, 0, 16, 16));
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        su8 su8Var;
        su8 su8Var2;
        switch (this.a) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName("android.widget.Button");
                uu8 uu8Var = this.b;
                CharSequence text = (!uu8Var.w || (su8Var2 = uu8Var.r) == null) ? null : su8Var2.getText();
                if (text == null && (su8Var = uu8Var.n) != null) {
                    text = su8Var.getText();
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
    public tu8(uu8 uu8Var, Context context) {
        super(context);
        this.b = uu8Var;
    }
}
