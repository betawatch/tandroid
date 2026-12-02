// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class tp8 extends FrameLayout {
    public final /* synthetic */ byte a = 1;
    public final up8 b;

    public tp8(Context context, stb stbVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        addView(linearLayout, tye.e(-1, -2, 80));
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        vub.Y(textView, vub.g(xtb.G6, 100), stbVar);
        textView.setTextSize(1, 13.0f);
        dn9.q(textView, 17, null, 2131743497);
        linearLayout.addView(textView, tye.t(-1, -2, 0, 16, 17, 17, 16));
        up8 up8Var = new up8(stbVar, context, false);
        this.b = up8Var;
        String M0 = pf6.M0(2131743498, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").setSpan(new mo2(0, context.getDrawable(R.drawable.msg_premium_normal)), 0, 1, 0);
        spannableStringBuilder.append((CharSequence) M0);
        up8Var.f.setText(spannableStringBuilder);
        linearLayout.addView(up8Var, tye.t(-1, 48, 0, 16, 0, 16, 16));
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        sp8 sp8Var;
        sp8 sp8Var2;
        switch (this.a) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName("android.widget.Button");
                up8 up8Var = this.b;
                CharSequence text = (!up8Var.r || (sp8Var2 = up8Var.h) == null) ? null : sp8Var2.getText();
                if (text == null && (sp8Var = up8Var.f) != null) {
                    text = sp8Var.getText();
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
    public tp8(up8 up8Var, Context context) {
        super(context);
        this.b = up8Var;
    }
}
