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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
        int i2;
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
                zuc.N0(m42Var.n, m42Var.a, m42Var.getContext());
                break;
            case 5:
                yb5 yb5Var = (yb5) obj;
                vb5 vb5Var = yb5Var.J;
                if (vb5Var != null && (groupCallMessage = yb5Var.I) != null) {
                    ((p95) vb5Var).a(groupCallMessage);
                    break;
                }
                break;
            case 6:
                ((ActionBarLayout) ((LaunchActivity) obj).N()).S(new PremiumPreviewFragment(0, "gift"));
                break;
            case 7:
                s66 s66Var = ((k66) obj).c;
                dn0.E0(s66Var.r1, s66Var.J0, s66Var.V1, null);
                break;
            case 8:
                ((mi6) obj).p(false);
                break;
            case 9:
                break;
            case 10:
                ((gfb) obj).S1.T();
                break;
            case 11:
                kyc kycVar = (kyc) obj;
                Activity parentActivity = kycVar.getParentActivity();
                i = ((e) kycVar).currentAccount;
                zuc.N0(i, kycVar.getResourceProvider(), parentActivity);
                break;
            default:
                azc azcVar = (azc) obj;
                Activity parentActivity2 = azcVar.getParentActivity();
                i2 = ((e) azcVar).currentAccount;
                zuc.N0(i2, azcVar.getResourceProvider(), parentActivity2);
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
                textPaint.setColor(xrb.v0(xrb.Fi, ((m42) obj).a));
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
                int i = xrb.Xc;
                s66 s66Var = ((k66) obj).c;
                int i2 = s66.R2;
                textPaint.setColor(xrb.v0(i, s66Var.J0));
                break;
            case 8:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 9:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                Integer num = ((wo8) obj).p2;
                if (num != null) {
                    textPaint.setColor(num.intValue());
                    break;
                }
                break;
            case 10:
                textPaint.setUnderlineText(false);
                break;
            case 11:
                textPaint.setColor(((kyc) obj).getThemedColor(xrb.Fi));
                textPaint.setUnderlineText(false);
                break;
            default:
                textPaint.setColor(((azc) obj).getThemedColor(xrb.Fi));
                textPaint.setUnderlineText(false);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(TextPaint textPaint) {
    }
}
