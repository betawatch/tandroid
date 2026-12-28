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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class r41 extends ClickableSpan {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ r41(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        xa7 xa7Var;
        GroupCallMessage groupCallMessage;
        int i;
        int i2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((u41) obj).a.presentFragment(new PremiumPreviewFragment(0, "settings"));
                break;
            case 1:
                kg1 kg1Var = (kg1) obj;
                e21.u(kg1Var.getContext(), "https://fragment.com/username/" + ((lg1) kg1Var.Q).e.r);
                break;
            case 2:
                ((jh1) obj).finishFragment();
                break;
            case 3:
                ((fx0) obj).run();
                break;
            case 4:
                m52 m52Var = (m52) obj;
                cof.Y0(m52Var.M, m52Var.c, m52Var.getContext());
                break;
            case 5:
                xd4 xd4Var = (xd4) obj;
                td4 td4Var = xd4Var.T;
                if (td4Var != null && (xa7Var = xd4Var.U) != null) {
                    nt7 nt7Var = (nt7) td4Var;
                    if (nt7Var.q3 == 0) {
                        zu7 zu7Var = nt7Var.F3.u0;
                        TLRPC.Message message = xa7Var.k;
                        zu7Var.getClass();
                        String g = zu7.g(message);
                        HashSet hashSet = zu7Var.h;
                        if (!hashSet.remove(g)) {
                            hashSet.add(g);
                        }
                        zu7Var.b.a(message);
                        break;
                    }
                }
                break;
            case 6:
                xg5 xg5Var = (xg5) obj;
                ug5 ug5Var = xg5Var.M;
                if (ug5Var != null && (groupCallMessage = xg5Var.L) != null) {
                    ((yd3) ug5Var).y0(groupCallMessage);
                    break;
                }
                break;
            case 7:
                ((ActionBarLayout) ((LaunchActivity) obj).O()).S(new PremiumPreviewFragment(0, "gift"));
                break;
            case 8:
                gb6 gb6Var = (gb6) ((vc) obj).d;
                bp0.z0(gb6Var.q1, gb6Var.K0, gb6Var.U1, null);
                break;
            case 9:
                ((bn6) obj).q(false);
                break;
            case 10:
                u98 u98Var = (u98) obj;
                e21.u(u98Var.getParentActivity(), u98Var.H.privacy_policy_url);
                break;
            case 11:
                m mVar = (m) obj;
                mVar.presentFragment(new q2f(6, mVar.e0));
                break;
            case 12:
                break;
            case 13:
                ((njb) obj).V1.T();
                break;
            case 14:
                nrf nrfVar = (nrf) obj;
                Activity parentActivity = nrfVar.getParentActivity();
                i = ((e) nrfVar).currentAccount;
                cof.Y0(i, nrfVar.getResourceProvider(), parentActivity);
                break;
            default:
                dsf dsfVar = (dsf) obj;
                Activity parentActivity2 = dsfVar.getParentActivity();
                i2 = ((e) dsfVar).currentAccount;
                cof.Y0(i2, dsfVar.getResourceProvider(), parentActivity2);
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
                textPaint.setColor(aje.u0(aje.xi, ((m52) obj).c));
                textPaint.setUnderlineText(false);
                break;
            case 5:
                textPaint.setColor(aje.u0(aje.D6, ((xd4) obj).b));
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
                int i = aje.Rc;
                gb6 gb6Var = (gb6) ((vc) obj).d;
                int i2 = gb6.Q2;
                textPaint.setColor(aje.u0(i, gb6Var.K0));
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
                Integer num = ((xt8) obj).o2;
                if (num != null) {
                    textPaint.setColor(num.intValue());
                    break;
                }
                break;
            case 13:
                textPaint.setUnderlineText(false);
                break;
            case 14:
                textPaint.setColor(((nrf) obj).getThemedColor(aje.xi));
                textPaint.setUnderlineText(false);
                break;
            default:
                textPaint.setColor(((dsf) obj).getThemedColor(aje.xi));
                textPaint.setUnderlineText(false);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(TextPaint textPaint) {
    }
}
