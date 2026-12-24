// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class p19 extends FrameLayout {
    public final /* synthetic */ byte a = 1;
    public final q19 b;

    public p19(Context context, h8c h8cVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        addView(linearLayout, mgf.e(-1, -2, 80));
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        n9c.Y(textView, n9c.g(l8c.A6, 100), h8cVar);
        textView.setTextSize(1, 13.0f);
        dg9.q(textView, 17, null, 2131743302);
        linearLayout.addView(textView, mgf.t(-1, -2, 0, 16, 17, 17, 16));
        q19 q19Var = new q19(h8cVar, context, false);
        this.b = q19Var;
        String M0 = xo6.M0(2131743303, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").setSpan(new pr2(0, context.getDrawable(R.drawable.msg_premium_normal)), 0, 1, 0);
        spannableStringBuilder.append((CharSequence) M0);
        q19Var.n.setText(spannableStringBuilder);
        linearLayout.addView(q19Var, mgf.t(-1, 48, 0, 16, 0, 16, 16));
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        o19 o19Var;
        o19 o19Var2;
        switch (this.a) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName("android.widget.Button");
                q19 q19Var = this.b;
                CharSequence text = (!q19Var.w || (o19Var2 = q19Var.r) == null) ? null : o19Var2.getText();
                if (text == null && (o19Var = q19Var.n) != null) {
                    text = o19Var.getText();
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
    public p19(q19 q19Var, Context context) {
        super(context);
        this.b = q19Var;
    }
}
