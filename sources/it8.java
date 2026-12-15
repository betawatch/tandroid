// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class it8 extends FrameLayout {
    public final /* synthetic */ byte a = 1;
    public final jt8 b;

    public it8(Context context, ayb aybVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        addView(linearLayout, j3f.e(-1, -2, 80));
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        gzb.Y(textView, gzb.g(eyb.A6, 100), aybVar);
        textView.setTextSize(1, 13.0f);
        qs9.p(textView, 17, null, 2131743414);
        linearLayout.addView(textView, j3f.t(-1, -2, 0, 16, 17, 17, 16));
        jt8 jt8Var = new jt8(aybVar, context, false);
        this.b = jt8Var;
        String M0 = ii6.M0(2131743415, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").setSpan(new ip2(0, context.getDrawable(R.drawable.msg_premium_normal)), 0, 1, 0);
        spannableStringBuilder.append((CharSequence) M0);
        jt8Var.f.setText(spannableStringBuilder);
        linearLayout.addView(jt8Var, j3f.t(-1, 48, 0, 16, 0, 16, 16));
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        ht8 ht8Var;
        ht8 ht8Var2;
        switch (this.a) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName("android.widget.Button");
                jt8 jt8Var = this.b;
                CharSequence text = (!jt8Var.r || (ht8Var2 = jt8Var.h) == null) ? null : ht8Var2.getText();
                if (text == null && (ht8Var = jt8Var.f) != null) {
                    text = ht8Var.getText();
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
    public it8(jt8 jt8Var, Context context) {
        super(context);
        this.b = jt8Var;
    }
}
