// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class qm8 extends FrameLayout {
    public final /* synthetic */ byte a = 1;
    public final rm8 b;

    public qm8(Context context, kqb kqbVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        addView(linearLayout, que.e(-1, -2, 80));
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        nrb.Y(textView, nrb.g(pqb.G6, 100), kqbVar);
        textView.setTextSize(1, 13.0f);
        ck9.q(textView, 17, null, 2131743503);
        linearLayout.addView(textView, que.t(-1, -2, 0, 16, 17, 17, 16));
        rm8 rm8Var = new rm8(kqbVar, context, false);
        this.b = rm8Var;
        String M0 = sc6.M0(2131743504, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").setSpan(new fn2(0, context.getDrawable(R.drawable.msg_premium_normal)), 0, 1, 0);
        spannableStringBuilder.append((CharSequence) M0);
        rm8Var.f.setText(spannableStringBuilder);
        linearLayout.addView(rm8Var, que.t(-1, 48, 0, 16, 0, 16, 16));
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        pm8 pm8Var;
        pm8 pm8Var2;
        switch (this.a) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName("android.widget.Button");
                rm8 rm8Var = this.b;
                CharSequence text = (!rm8Var.r || (pm8Var2 = rm8Var.h) == null) ? null : pm8Var2.getText();
                if (text == null && (pm8Var = rm8Var.f) != null) {
                    text = pm8Var.getText();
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
    public qm8(rm8 rm8Var, Context context) {
        super(context);
        this.b = rm8Var;
    }
}
