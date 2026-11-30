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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class b31 extends ClickableSpan {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b31(Object obj, byte b) {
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
                ((e31) obj).a.presentFragment(new PremiumPreviewFragment(0, "settings"));
                break;
            case 1:
                ve1 ve1Var = (ve1) obj;
                n01.u(ve1Var.getContext(), "https://fragment.com/username/" + ((we1) ve1Var.N).e.r);
                break;
            case 2:
                ((yf1) obj).finishFragment();
                break;
            case 3:
                ((tu0) obj).run();
                break;
            case 4:
                m42 m42Var = (m42) obj;
                otc.K0(m42Var.n, m42Var.a, m42Var.getContext());
                break;
            case 5:
                ta5 ta5Var = (ta5) obj;
                qa5 qa5Var = ta5Var.J;
                if (qa5Var != null && (groupCallMessage = ta5Var.I) != null) {
                    ((l85) qa5Var).a(groupCallMessage);
                    break;
                }
                break;
            case 6:
                ((ActionBarLayout) ((LaunchActivity) obj).N()).S(new PremiumPreviewFragment(0, "gift"));
                break;
            case 7:
                o56 o56Var = ((g56) obj).c;
                dn0.E0(o56Var.r1, o56Var.J0, o56Var.V1, null);
                break;
            case 8:
                ((hh6) obj).p(false);
                break;
            case 9:
                break;
            case 10:
                ((zdb) obj).S1.T();
                break;
            default:
                zwc zwcVar = (zwc) obj;
                Activity parentActivity = zwcVar.getParentActivity();
                i = ((e) zwcVar).currentAccount;
                otc.K0(i, zwcVar.getResourceProvider(), parentActivity);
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
                textPaint.setColor(pqb.v0(pqb.Fi, ((m42) obj).a));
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
                int i = pqb.Xc;
                o56 o56Var = ((g56) obj).c;
                int i2 = o56.R2;
                textPaint.setColor(pqb.v0(i, o56Var.J0));
                break;
            case 8:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 9:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                Integer num = ((on8) obj).p2;
                if (num != null) {
                    textPaint.setColor(num.intValue());
                    break;
                }
                break;
            case 10:
                textPaint.setUnderlineText(false);
                break;
            default:
                textPaint.setColor(((zwc) obj).getThemedColor(pqb.Fi));
                textPaint.setUnderlineText(false);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(TextPaint textPaint) {
    }
}
