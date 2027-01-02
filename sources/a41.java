// default package

import android.app.Activity;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.m;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
        n57 n57Var;
        GroupCallMessage groupCallMessage;
        int i;
        int i2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((d41) obj).a.presentFragment(new PremiumPreviewFragment(0, "settings"));
                break;
            case 1:
                qf1 qf1Var = (qf1) obj;
                i4h.u(qf1Var.getContext(), "https://fragment.com/username/" + ((rf1) qf1Var.Q).e.r);
                break;
            case 2:
                ((pg1) obj).finishFragment();
                break;
            case 3:
                ((vv0) obj).run();
                break;
            case 4:
                w32 w32Var = (w32) obj;
                szf.Y0(w32Var.M, w32Var.c, w32Var.getContext());
                break;
            case 5:
                ea4 ea4Var = (ea4) obj;
                ba4 ba4Var = ea4Var.T;
                if (ba4Var != null && (n57Var = ea4Var.U) != null) {
                    zn7 zn7Var = (zn7) ba4Var;
                    if (zn7Var.q3 == 0) {
                        jp7 jp7Var = zn7Var.F3.u0;
                        a9c a9cVar = n57Var.k;
                        jp7Var.getClass();
                        String g = jp7.g(a9cVar);
                        HashSet hashSet = jp7Var.h;
                        if (!hashSet.remove(g)) {
                            hashSet.add(g);
                        }
                        jp7Var.b.a(a9cVar);
                        break;
                    }
                }
                break;
            case 6:
                gc5 gc5Var = (gc5) obj;
                dc5 dc5Var = gc5Var.M;
                if (dc5Var != null && (groupCallMessage = gc5Var.L) != null) {
                    ((o53) dc5Var).g0(groupCallMessage);
                    break;
                }
                break;
            case 7:
                ((ActionBarLayout) ((LaunchActivity) obj).O()).S(new PremiumPreviewFragment(0, "gift"));
                break;
            case 8:
                u56 u56Var = (u56) ((xc) obj).d;
                ro0.z0(u56Var.q1, u56Var.K0, u56Var.U1, null);
                break;
            case 9:
                ((bi6) obj).p(false);
                break;
            case 10:
                i48 i48Var = (i48) obj;
                i4h.u(i48Var.getParentActivity(), i48Var.H.privacy_policy_url);
                break;
            case 11:
                m mVar = (m) obj;
                mVar.presentFragment(new mef(6, mVar.e0));
                break;
            case 12:
                break;
            case 13:
                ((uva) obj).run();
                break;
            case 14:
                ((v8b) obj).V1.T();
                break;
            case 15:
                b3g b3gVar = (b3g) obj;
                Activity parentActivity = b3gVar.getParentActivity();
                i = ((e) b3gVar).currentAccount;
                szf.Y0(i, b3gVar.getResourceProvider(), parentActivity);
                break;
            default:
                q3g q3gVar = (q3g) obj;
                Activity parentActivity2 = q3gVar.getParentActivity();
                i2 = ((e) q3gVar).currentAccount;
                szf.Y0(i2, q3gVar.getResourceProvider(), parentActivity2);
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
                textPaint.setColor(eve.u0(eve.xi, ((w32) obj).c));
                textPaint.setUnderlineText(false);
                break;
            case 5:
                textPaint.setColor(eve.u0(eve.D6, ((ea4) obj).b));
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
                int i = eve.Rc;
                u56 u56Var = (u56) ((xc) obj).d;
                int i2 = u56.Q2;
                textPaint.setColor(eve.u0(i, u56Var.K0));
                break;
            case 9:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 10:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(true);
                textPaint.setTypeface(pm.o());
                break;
            case 11:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 12:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                Integer num = ((sn8) obj).o2;
                if (num != null) {
                    textPaint.setColor(num.intValue());
                    break;
                }
                break;
            case 13:
                textPaint.setUnderlineText(false);
                break;
            case 14:
                textPaint.setUnderlineText(false);
                break;
            case 15:
                textPaint.setColor(((b3g) obj).getThemedColor(eve.xi));
                textPaint.setUnderlineText(false);
                break;
            default:
                textPaint.setColor(((q3g) obj).getThemedColor(eve.xi));
                textPaint.setUnderlineText(false);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(TextPaint textPaint) {
    }
}
