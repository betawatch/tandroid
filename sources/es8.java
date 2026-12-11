// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class es8 extends FrameLayout {
    public final /* synthetic */ byte a = 1;
    public final fs8 b;

    public es8(Context context, ewb ewbVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        addView(linearLayout, b1f.e(-1, -2, 80));
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        hxb.Y(textView, hxb.g(jwb.G6, 100), ewbVar);
        textView.setTextSize(1, 13.0f);
        gp9.q(textView, 17, null, 2131743430);
        linearLayout.addView(textView, b1f.t(-1, -2, 0, 16, 17, 17, 16));
        fs8 fs8Var = new fs8(ewbVar, context, false);
        this.b = fs8Var;
        String M0 = jh6.M0(2131743431, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").setSpan(new wo2(0, context.getDrawable(R.drawable.msg_premium_normal)), 0, 1, 0);
        spannableStringBuilder.append((CharSequence) M0);
        fs8Var.f.setText(spannableStringBuilder);
        linearLayout.addView(fs8Var, b1f.t(-1, 48, 0, 16, 0, 16, 16));
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        ds8 ds8Var;
        ds8 ds8Var2;
        switch (this.a) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName("android.widget.Button");
                fs8 fs8Var = this.b;
                CharSequence text = (!fs8Var.r || (ds8Var2 = fs8Var.h) == null) ? null : ds8Var2.getText();
                if (text == null && (ds8Var = fs8Var.f) != null) {
                    text = ds8Var.getText();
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
    public es8(fs8 fs8Var, Context context) {
        super(context);
        this.b = fs8Var;
    }
}
