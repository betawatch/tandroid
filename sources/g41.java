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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class g41 extends ClickableSpan {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g41(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        z77 z77Var;
        GroupCallMessage groupCallMessage;
        int i;
        int i2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((j41) obj).a.presentFragment(new PremiumPreviewFragment(0, "settings"));
                break;
            case 1:
                wf1 wf1Var = (wf1) obj;
                j4h.u(wf1Var.getContext(), "https://fragment.com/username/" + ((xf1) wf1Var.Q).e.r);
                break;
            case 2:
                ((vg1) obj).finishFragment();
                break;
            case 3:
                ((zv0) obj).run();
                break;
            case 4:
                j42 j42Var = (j42) obj;
                wzf.Y0(j42Var.M, j42Var.c, j42Var.getContext());
                break;
            case 5:
                xb4 xb4Var = (xb4) obj;
                tb4 tb4Var = xb4Var.T;
                if (tb4Var != null && (z77Var = xb4Var.U) != null) {
                    mq7 mq7Var = (mq7) tb4Var;
                    if (mq7Var.q3 == 0) {
                        xr7 xr7Var = mq7Var.F3.u0;
                        fac facVar = z77Var.k;
                        xr7Var.getClass();
                        String g = xr7.g(facVar);
                        HashSet hashSet = xr7Var.h;
                        if (!hashSet.remove(g)) {
                            hashSet.add(g);
                        }
                        xr7Var.b.a(facVar);
                        break;
                    }
                }
                break;
            case 6:
                ce5 ce5Var = (ce5) obj;
                zd5 zd5Var = ce5Var.M;
                if (zd5Var != null && (groupCallMessage = ce5Var.L) != null) {
                    ((b93) zd5Var).C(groupCallMessage);
                    break;
                }
                break;
            case 7:
                ((ActionBarLayout) ((LaunchActivity) obj).O()).S(new PremiumPreviewFragment(0, "gift"));
                break;
            case 8:
                z76 z76Var = (z76) ((xc) obj).d;
                uo0.y0(z76Var.q1, z76Var.K0, z76Var.U1, null);
                break;
            case 9:
                ((gk6) obj).p(false);
                break;
            case 10:
                x68 x68Var = (x68) obj;
                j4h.u(x68Var.getParentActivity(), x68Var.H.privacy_policy_url);
                break;
            case 11:
                m mVar = (m) obj;
                mVar.presentFragment(new nef(6, mVar.e0));
                break;
            case 12:
                break;
            case 13:
                ((s0b) obj).run();
                break;
            case 14:
                ((eeb) obj).V1.T();
                break;
            case 15:
                e3g e3gVar = (e3g) obj;
                Activity parentActivity = e3gVar.getParentActivity();
                i = ((e) e3gVar).currentAccount;
                wzf.Y0(i, e3gVar.getResourceProvider(), parentActivity);
                break;
            default:
                t3g t3gVar = (t3g) obj;
                Activity parentActivity2 = t3gVar.getParentActivity();
                i2 = ((e) t3gVar).currentAccount;
                wzf.Y0(i2, t3gVar.getResourceProvider(), parentActivity2);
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
                textPaint.setColor(ave.u0(ave.xi, ((j42) obj).c));
                textPaint.setUnderlineText(false);
                break;
            case 5:
                textPaint.setColor(ave.u0(ave.D6, ((xb4) obj).b));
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
                int i = ave.Rc;
                z76 z76Var = (z76) ((xc) obj).d;
                int i2 = z76.Q2;
                textPaint.setColor(ave.u0(i, z76Var.K0));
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
                Integer num = ((sq8) obj).o2;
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
                textPaint.setColor(((e3g) obj).getThemedColor(ave.xi));
                textPaint.setUnderlineText(false);
                break;
            default:
                textPaint.setColor(((t3g) obj).getThemedColor(ave.xi));
                textPaint.setUnderlineText(false);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(TextPaint textPaint) {
    }
}
