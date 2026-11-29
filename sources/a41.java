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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class a41 extends ClickableSpan {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a41(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        GroupCallMessage groupCallMessage;
        int i;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((d41) obj).a.presentFragment(new PremiumPreviewFragment(0, "settings"));
                break;
            case 1:
                tf1 tf1Var = (tf1) obj;
                m11.u(tf1Var.getContext(), "https://fragment.com/username/" + ((uf1) tf1Var.N).e.r);
                break;
            case 2:
                ((wg1) obj).finishFragment();
                break;
            case 3:
                ((tv0) obj).run();
                break;
            case 4:
                i52 i52Var = (i52) obj;
                ytc.L0(i52Var.n, i52Var.a, i52Var.getContext());
                break;
            case 5:
                pb5 pb5Var = (pb5) obj;
                mb5 mb5Var = pb5Var.J;
                if (mb5Var != null && (groupCallMessage = pb5Var.I) != null) {
                    ((g95) mb5Var).a(groupCallMessage);
                    break;
                }
                break;
            case 6:
                ((ActionBarLayout) ((LaunchActivity) obj).N()).S(new PremiumPreviewFragment(0, "gift"));
                break;
            case 7:
                j66 j66Var = ((b66) obj).c;
                do0.E0(j66Var.r1, j66Var.J0, j66Var.V1, null);
                break;
            case 8:
                ((di6) obj).p(false);
                break;
            case 9:
                break;
            case 10:
                ((ieb) obj).S1.T();
                break;
            default:
                jxc jxcVar = (jxc) obj;
                Activity parentActivity = jxcVar.getParentActivity();
                i = ((e) jxcVar).currentAccount;
                ytc.L0(i, jxcVar.getResourceProvider(), parentActivity);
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
                textPaint.setColor(brb.v0(brb.Fi, ((i52) obj).a));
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
                int i = brb.Xc;
                j66 j66Var = ((b66) obj).c;
                int i2 = j66.R2;
                textPaint.setColor(brb.v0(i, j66Var.J0));
                break;
            case 8:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 9:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                Integer num = ((wn8) obj).p2;
                if (num != null) {
                    textPaint.setColor(num.intValue());
                    break;
                }
                break;
            case 10:
                textPaint.setUnderlineText(false);
                break;
            default:
                textPaint.setColor(((jxc) obj).getThemedColor(brb.Fi));
                textPaint.setUnderlineText(false);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(TextPaint textPaint) {
    }
}
