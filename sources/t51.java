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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class t51 extends ClickableSpan {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t51(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        hh7 hh7Var;
        GroupCallMessage groupCallMessage;
        int i;
        int i2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((w51) obj).a.presentFragment(new PremiumPreviewFragment(0, "settings"));
                break;
            case 1:
                rh1 rh1Var = (rh1) obj;
                f31.u(rh1Var.getContext(), "https://fragment.com/username/" + ((sh1) rh1Var.Q).e.r);
                break;
            case 2:
                ((ti1) obj).finishFragment();
                break;
            case 3:
                ((fy0) obj).run();
                break;
            case 4:
                l72 l72Var = (l72) obj;
                bwe.Y0(l72Var.M, l72Var.c, l72Var.getContext());
                break;
            case 5:
                ph4 ph4Var = (ph4) obj;
                lh4 lh4Var = ph4Var.T;
                if (lh4Var != null && (hh7Var = ph4Var.U) != null) {
                    f08 f08Var = (f08) lh4Var;
                    if (f08Var.q3 == 0) {
                        q18 q18Var = f08Var.F3.u0;
                        TLRPC.Message message = hh7Var.k;
                        q18Var.getClass();
                        String g = q18.g(message);
                        HashSet hashSet = q18Var.h;
                        if (!hashSet.remove(g)) {
                            hashSet.add(g);
                        }
                        q18Var.b.a(message);
                        break;
                    }
                }
                break;
            case 6:
                zl5 zl5Var = (zl5) obj;
                wl5 wl5Var = zl5Var.M;
                if (wl5Var != null && (groupCallMessage = zl5Var.L) != null) {
                    ((qj5) wl5Var).a(groupCallMessage);
                    break;
                }
                break;
            case 7:
                ((ActionBarLayout) ((LaunchActivity) obj).O()).S(new PremiumPreviewFragment(0, "gift"));
                break;
            case 8:
                ih6 ih6Var = ((ah6) obj).c;
                yp0.z0(ih6Var.q1, ih6Var.K0, ih6Var.U1, null);
                break;
            case 9:
                ((ht6) obj).p(false);
                break;
            case 10:
                break;
            case 11:
                ((dub) obj).V1.T();
                break;
            case 12:
                nze nzeVar = (nze) obj;
                Activity parentActivity = nzeVar.getParentActivity();
                i = ((e) nzeVar).currentAccount;
                bwe.Y0(i, nzeVar.getResourceProvider(), parentActivity);
                break;
            default:
                c0f c0fVar = (c0f) obj;
                Activity parentActivity2 = c0fVar.getParentActivity();
                i2 = ((e) c0fVar).currentAccount;
                bwe.Y0(i2, c0fVar.getResourceProvider(), parentActivity2);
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
                textPaint.setColor(fqd.u0(fqd.xi, ((l72) obj).c));
                textPaint.setUnderlineText(false);
                break;
            case 5:
                textPaint.setColor(fqd.u0(fqd.D6, ((ph4) obj).b));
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
                int i = fqd.Rc;
                ih6 ih6Var = ((ah6) obj).c;
                int i2 = ih6.Q2;
                textPaint.setColor(fqd.u0(i, ih6Var.K0));
                break;
            case 9:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 10:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                Integer num = ((j19) obj).o2;
                if (num != null) {
                    textPaint.setColor(num.intValue());
                    break;
                }
                break;
            case 11:
                textPaint.setUnderlineText(false);
                break;
            case 12:
                textPaint.setColor(((nze) obj).getThemedColor(fqd.xi));
                textPaint.setUnderlineText(false);
                break;
            default:
                textPaint.setColor(((c0f) obj).getThemedColor(fqd.xi));
                textPaint.setUnderlineText(false);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(TextPaint textPaint) {
    }
}
