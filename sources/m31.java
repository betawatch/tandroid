// default package

import android.app.Activity;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class m31 extends ClickableSpan {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m31(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        GroupCallMessage groupCallMessage;
        int i;
        int i2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((p31) obj).a.presentFragment(new PremiumPreviewFragment(0, "settings"));
                break;
            case 1:
                hf1 hf1Var = (hf1) obj;
                y01.u(hf1Var.getContext(), "https://fragment.com/username/" + ((if1) hf1Var.N).e.r);
                break;
            case 2:
                ((kg1) obj).finishFragment();
                break;
            case 3:
                ((fv0) obj).run();
                break;
            case 4:
                c52 c52Var = (c52) obj;
                dwc.O0(c52Var.J, c52Var.c, c52Var.getContext());
                break;
            case 5:
                vc5 vc5Var = (vc5) obj;
                sc5 sc5Var = vc5Var.J;
                if (sc5Var != null && (groupCallMessage = vc5Var.I) != null) {
                    ((ma5) sc5Var).a(groupCallMessage);
                    break;
                }
                break;
            case 6:
                ((ActionBarLayout) ((LaunchActivity) obj).N()).S(new PremiumPreviewFragment(0, "gift"));
                break;
            case 7:
                o76 o76Var = ((g76) obj).c;
                on0.y0(o76Var.n1, o76Var.H0, o76Var.R1, null);
                break;
            case 8:
                ((jj6) obj).p(false);
                break;
            case 9:
                break;
            case 10:
                ((lgb) obj).S1.T();
                break;
            case 11:
                pzc pzcVar = (pzc) obj;
                Activity parentActivity = pzcVar.getParentActivity();
                i = ((e) pzcVar).currentAccount;
                dwc.O0(i, pzcVar.getResourceProvider(), parentActivity);
                break;
            default:
                e0d e0dVar = (e0d) obj;
                Activity parentActivity2 = e0dVar.getParentActivity();
                i2 = ((e) e0dVar).currentAccount;
                dwc.O0(i2, e0dVar.getResourceProvider(), parentActivity2);
                break;
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 1:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 2:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 3:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 4:
                textPaint.setColor(etb.v0(etb.Fi, ((c52) obj).c));
                textPaint.setUnderlineText(false);
                break;
            case 5:
                break;
            case 6:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 7:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                int i = etb.Xc;
                o76 o76Var = ((g76) obj).c;
                int i2 = o76.N2;
                textPaint.setColor(etb.v0(i, o76Var.H0));
                break;
            case 8:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 9:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                Integer num = ((bq8) obj).l2;
                if (num != null) {
                    textPaint.setColor(num.intValue());
                    break;
                }
                break;
            case 10:
                textPaint.setUnderlineText(false);
                break;
            case 11:
                textPaint.setColor(((pzc) obj).getThemedColor(etb.Fi));
                textPaint.setUnderlineText(false);
                break;
            default:
                textPaint.setColor(((e0d) obj).getThemedColor(etb.Fi));
                textPaint.setUnderlineText(false);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(TextPaint textPaint) {
    }
}
