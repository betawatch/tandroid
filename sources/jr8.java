// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class jr8 extends FrameLayout {
    public final /* synthetic */ byte a = 1;
    public final kr8 b;

    public jr8(Context context, nvb nvbVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        addView(linearLayout, n0f.e(-1, -2, 80));
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        qwb.Y(textView, qwb.g(svb.G6, 100), nvbVar);
        textView.setTextSize(1, 13.0f);
        to9.q(textView, 17, null, 2131743453);
        linearLayout.addView(textView, n0f.t(-1, -2, 0, 16, 17, 17, 16));
        kr8 kr8Var = new kr8(nvbVar, context, false);
        this.b = kr8Var;
        String M0 = fg6.M0(2131743454, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").setSpan(new ro2(0, context.getDrawable(R.drawable.msg_premium_normal)), 0, 1, 0);
        spannableStringBuilder.append((CharSequence) M0);
        kr8Var.f.setText(spannableStringBuilder);
        linearLayout.addView(kr8Var, n0f.t(-1, 48, 0, 16, 0, 16, 16));
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        ir8 ir8Var;
        ir8 ir8Var2;
        switch (this.a) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName("android.widget.Button");
                kr8 kr8Var = this.b;
                CharSequence text = (!kr8Var.r || (ir8Var2 = kr8Var.h) == null) ? null : ir8Var2.getText();
                if (text == null && (ir8Var = kr8Var.f) != null) {
                    text = ir8Var.getText();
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
    public jr8(kr8 kr8Var, Context context) {
        super(context);
        this.b = kr8Var;
    }
}
