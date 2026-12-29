// default package

import android.app.Activity;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.m;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class s41 extends ClickableSpan {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s41(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        dc7 dc7Var;
        GroupCallMessage groupCallMessage;
        int i;
        int i2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((v41) obj).a.presentFragment(new PremiumPreviewFragment(0, "settings"));
                break;
            case 1:
                lg1 lg1Var = (lg1) obj;
                f21.u(lg1Var.getContext(), "https://fragment.com/username/" + ((mg1) lg1Var.Q).e.r);
                break;
            case 2:
                ((kh1) obj).finishFragment();
                break;
            case 3:
                ((kw0) obj).run();
                break;
            case 4:
                n52 n52Var = (n52) obj;
                wrf.Y0(n52Var.M, n52Var.c, n52Var.getContext());
                break;
            case 5:
                yd4 yd4Var = (yd4) obj;
                ud4 ud4Var = yd4Var.T;
                if (ud4Var != null && (dc7Var = yd4Var.U) != null) {
                    su7 su7Var = (su7) ud4Var;
                    if (su7Var.q3 == 0) {
                        fw7 fw7Var = su7Var.F3.u0;
                        TLRPC.Message message = dc7Var.k;
                        fw7Var.getClass();
                        String g = fw7.g(message);
                        HashSet hashSet = fw7Var.h;
                        if (!hashSet.remove(g)) {
                            hashSet.add(g);
                        }
                        fw7Var.b.a(message);
                        break;
                    }
                }
                break;
            case 6:
                zg5 zg5Var = (zg5) obj;
                wg5 wg5Var = zg5Var.M;
                if (wg5Var != null && (groupCallMessage = zg5Var.L) != null) {
                    ((zd3) wg5Var).x0(groupCallMessage);
                    break;
                }
                break;
            case 7:
                ((ActionBarLayout) ((LaunchActivity) obj).O()).S(new PremiumPreviewFragment(0, "gift"));
                break;
            case 8:
                kb6 kb6Var = (kb6) ((vc) obj).d;
                bp0.z0(kb6Var.q1, kb6Var.K0, kb6Var.U1, null);
                break;
            case 9:
                ((xn6) obj).q(false);
                break;
            case 10:
                mb8 mb8Var = (mb8) obj;
                f21.u(mb8Var.getParentActivity(), mb8Var.H.privacy_policy_url);
                break;
            case 11:
                m mVar = (m) obj;
                mVar.presentFragment(new i6f(6, mVar.e0));
                break;
            case 12:
                break;
            case 13:
                ((ilb) obj).V1.T();
                break;
            case 14:
                gvf gvfVar = (gvf) obj;
                Activity parentActivity = gvfVar.getParentActivity();
                i = ((e) gvfVar).currentAccount;
                wrf.Y0(i, gvfVar.getResourceProvider(), parentActivity);
                break;
            default:
                xvf xvfVar = (xvf) obj;
                Activity parentActivity2 = xvfVar.getParentActivity();
                i2 = ((e) xvfVar).currentAccount;
                wrf.Y0(i2, xvfVar.getResourceProvider(), parentActivity2);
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
                textPaint.setColor(yle.u0(yle.xi, ((n52) obj).c));
                textPaint.setUnderlineText(false);
                break;
            case 5:
                textPaint.setColor(yle.u0(yle.D6, ((yd4) obj).b));
                textPaint.setUnderlineText(false);
                break;
            case 6:
                break;
            case 7:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 8:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                int i = yle.Rc;
                kb6 kb6Var = (kb6) ((vc) obj).d;
                int i2 = kb6.Q2;
                textPaint.setColor(yle.u0(i, kb6Var.K0));
                break;
            case 9:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 10:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(true);
                textPaint.setTypeface(nm.o());
                break;
            case 11:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 12:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                Integer num = ((pv8) obj).o2;
                if (num != null) {
                    textPaint.setColor(num.intValue());
                    break;
                }
                break;
            case 13:
                textPaint.setUnderlineText(false);
                break;
            case 14:
                textPaint.setColor(((gvf) obj).getThemedColor(yle.xi));
                textPaint.setUnderlineText(false);
                break;
            default:
                textPaint.setColor(((xvf) obj).getThemedColor(yle.xi));
                textPaint.setUnderlineText(false);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(TextPaint textPaint) {
    }
}
