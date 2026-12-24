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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class a61 extends ClickableSpan {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a61(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        fi7 fi7Var;
        GroupCallMessage groupCallMessage;
        int i;
        int i2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((d61) obj).a.presentFragment(new PremiumPreviewFragment(0, "settings"));
                break;
            case 1:
                yh1 yh1Var = (yh1) obj;
                m31.u(yh1Var.getContext(), "https://fragment.com/username/" + ((zh1) yh1Var.Q).e.r);
                break;
            case 2:
                ((aj1) obj).finishFragment();
                break;
            case 3:
                ((ky0) obj).run();
                break;
            case 4:
                t72 t72Var = (t72) obj;
                ied.W0(t72Var.M, t72Var.c, t72Var.getContext());
                break;
            case 5:
                xh4 xh4Var = (xh4) obj;
                th4 th4Var = xh4Var.T;
                if (th4Var != null && (fi7Var = xh4Var.U) != null) {
                    x08 x08Var = (x08) th4Var;
                    if (x08Var.q3 == 0) {
                        j28 j28Var = x08Var.F3.t0;
                        TLRPC.Message message = fi7Var.k;
                        j28Var.getClass();
                        String g = j28.g(message);
                        HashSet hashSet = j28Var.h;
                        if (!hashSet.remove(g)) {
                            hashSet.add(g);
                        }
                        j28Var.b.a(message);
                        break;
                    }
                }
                break;
            case 6:
                km5 km5Var = (km5) obj;
                hm5 hm5Var = km5Var.M;
                if (hm5Var != null && (groupCallMessage = km5Var.L) != null) {
                    ((bk5) hm5Var).a(groupCallMessage);
                    break;
                }
                break;
            case 7:
                ((ActionBarLayout) ((LaunchActivity) obj).O()).S(new PremiumPreviewFragment(0, "gift"));
                break;
            case 8:
                rh6 rh6Var = ((jh6) obj).c;
                cq0.z0(rh6Var.q1, rh6Var.K0, rh6Var.U1, null);
                break;
            case 9:
                ((qt6) obj).p(false);
                break;
            case 10:
                break;
            case 11:
                ((jvb) obj).V1.T();
                break;
            case 12:
                thd thdVar = (thd) obj;
                Activity parentActivity = thdVar.getParentActivity();
                i = ((e) thdVar).currentAccount;
                ied.W0(i, thdVar.getResourceProvider(), parentActivity);
                break;
            default:
                jid jidVar = (jid) obj;
                Activity parentActivity2 = jidVar.getParentActivity();
                i2 = ((e) jidVar).currentAccount;
                ied.W0(i2, jidVar.getResourceProvider(), parentActivity2);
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
                textPaint.setColor(l8c.u0(l8c.xi, ((t72) obj).c));
                textPaint.setUnderlineText(false);
                break;
            case 5:
                textPaint.setColor(l8c.u0(l8c.D6, ((xh4) obj).b));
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
                int i = l8c.Rc;
                rh6 rh6Var = ((jh6) obj).c;
                int i2 = rh6.Q2;
                textPaint.setColor(l8c.u0(i, rh6Var.K0));
                break;
            case 9:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 10:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                Integer num = ((n29) obj).o2;
                if (num != null) {
                    textPaint.setColor(num.intValue());
                    break;
                }
                break;
            case 11:
                textPaint.setUnderlineText(false);
                break;
            case 12:
                textPaint.setColor(((thd) obj).getThemedColor(l8c.xi));
                textPaint.setUnderlineText(false);
                break;
            default:
                textPaint.setColor(((jid) obj).getThemedColor(l8c.xi));
                textPaint.setUnderlineText(false);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(TextPaint textPaint) {
    }
}
