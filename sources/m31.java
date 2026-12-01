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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
                cwc.N0(c52Var.J, c52Var.c, c52Var.getContext());
                break;
            case 5:
                wc5 wc5Var = (wc5) obj;
                tc5 tc5Var = wc5Var.J;
                if (tc5Var != null && (groupCallMessage = wc5Var.I) != null) {
                    ((na5) tc5Var).a(groupCallMessage);
                    break;
                }
                break;
            case 6:
                ((ActionBarLayout) ((LaunchActivity) obj).N()).S(new PremiumPreviewFragment(0, "gift"));
                break;
            case 7:
                p76 p76Var = ((h76) obj).c;
                on0.y0(p76Var.n1, p76Var.H0, p76Var.R1, null);
                break;
            case 8:
                ((kj6) obj).p(false);
                break;
            case 9:
                break;
            case 10:
                ((kgb) obj).S1.T();
                break;
            case 11:
                nzc nzcVar = (nzc) obj;
                Activity parentActivity = nzcVar.getParentActivity();
                i = ((e) nzcVar).currentAccount;
                cwc.N0(i, nzcVar.getResourceProvider(), parentActivity);
                break;
            default:
                d0d d0dVar = (d0d) obj;
                Activity parentActivity2 = d0dVar.getParentActivity();
                i2 = ((e) d0dVar).currentAccount;
                cwc.N0(i2, d0dVar.getResourceProvider(), parentActivity2);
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
                textPaint.setColor(ctb.v0(ctb.Fi, ((c52) obj).c));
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
                int i = ctb.Xc;
                p76 p76Var = ((h76) obj).c;
                int i2 = p76.N2;
                textPaint.setColor(ctb.v0(i, p76Var.H0));
                break;
            case 8:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 9:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                Integer num = ((aq8) obj).l2;
                if (num != null) {
                    textPaint.setColor(num.intValue());
                    break;
                }
                break;
            case 10:
                textPaint.setUnderlineText(false);
                break;
            case 11:
                textPaint.setColor(((nzc) obj).getThemedColor(ctb.Fi));
                textPaint.setUnderlineText(false);
                break;
            default:
                textPaint.setColor(((d0d) obj).getThemedColor(ctb.Fi));
                textPaint.setUnderlineText(false);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(TextPaint textPaint) {
    }
}
