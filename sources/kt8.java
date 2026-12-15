// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class kt8 extends FrameLayout {
    public final /* synthetic */ byte a = 1;
    public final lt8 b;

    public kt8(Context context, cyb cybVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        addView(linearLayout, l3f.e(-1, -2, 80));
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        izb.Y(textView, izb.g(gyb.A6, 100), cybVar);
        textView.setTextSize(1, 13.0f);
        ss9.p(textView, 17, null, 2131743414);
        linearLayout.addView(textView, l3f.t(-1, -2, 0, 16, 17, 17, 16));
        lt8 lt8Var = new lt8(cybVar, context, false);
        this.b = lt8Var;
        String M0 = ki6.M0(2131743415, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").setSpan(new ip2(0, context.getDrawable(R.drawable.msg_premium_normal)), 0, 1, 0);
        spannableStringBuilder.append((CharSequence) M0);
        lt8Var.f.setText(spannableStringBuilder);
        linearLayout.addView(lt8Var, l3f.t(-1, 48, 0, 16, 0, 16, 16));
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        jt8 jt8Var;
        jt8 jt8Var2;
        switch (this.a) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName("android.widget.Button");
                lt8 lt8Var = this.b;
                CharSequence text = (!lt8Var.r || (jt8Var2 = lt8Var.h) == null) ? null : jt8Var2.getText();
                if (text == null && (jt8Var = lt8Var.f) != null) {
                    text = jt8Var.getText();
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
    public kt8(lt8 lt8Var, Context context) {
        super(context);
        this.b = lt8Var;
    }
}
