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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class u51 extends ClickableSpan {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u51(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        vh7 vh7Var;
        GroupCallMessage groupCallMessage;
        int i;
        int i2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((x51) obj).a.presentFragment(new PremiumPreviewFragment(0, "settings"));
                break;
            case 1:
                sh1 sh1Var = (sh1) obj;
                g31.u(sh1Var.getContext(), "https://fragment.com/username/" + ((th1) sh1Var.Q).e.r);
                break;
            case 2:
                ((ui1) obj).finishFragment();
                break;
            case 3:
                ((fy0) obj).run();
                break;
            case 4:
                m72 m72Var = (m72) obj;
                pxe.Y0(m72Var.M, m72Var.c, m72Var.getContext());
                break;
            case 5:
                qh4 qh4Var = (qh4) obj;
                mh4 mh4Var = qh4Var.T;
                if (mh4Var != null && (vh7Var = qh4Var.U) != null) {
                    t08 t08Var = (t08) mh4Var;
                    if (t08Var.q3 == 0) {
                        e28 e28Var = t08Var.F3.u0;
                        TLRPC.Message message = vh7Var.k;
                        e28Var.getClass();
                        String g = e28.g(message);
                        HashSet hashSet = e28Var.h;
                        if (!hashSet.remove(g)) {
                            hashSet.add(g);
                        }
                        e28Var.b.a(message);
                        break;
                    }
                }
                break;
            case 6:
                bm5 bm5Var = (bm5) obj;
                yl5 yl5Var = bm5Var.M;
                if (yl5Var != null && (groupCallMessage = bm5Var.L) != null) {
                    ((sj5) yl5Var).a(groupCallMessage);
                    break;
                }
                break;
            case 7:
                ((ActionBarLayout) ((LaunchActivity) obj).O()).S(new PremiumPreviewFragment(0, "gift"));
                break;
            case 8:
                kh6 kh6Var = ((ch6) obj).c;
                yp0.z0(kh6Var.q1, kh6Var.K0, kh6Var.U1, null);
                break;
            case 9:
                ((jt6) obj).p(false);
                break;
            case 10:
                break;
            case 11:
                ((cvb) obj).V1.T();
                break;
            case 12:
                c1f c1fVar = (c1f) obj;
                Activity parentActivity = c1fVar.getParentActivity();
                i = ((e) c1fVar).currentAccount;
                pxe.Y0(i, c1fVar.getResourceProvider(), parentActivity);
                break;
            default:
                r1f r1fVar = (r1f) obj;
                Activity parentActivity2 = r1fVar.getParentActivity();
                i2 = ((e) r1fVar).currentAccount;
                pxe.Y0(i2, r1fVar.getResourceProvider(), parentActivity2);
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
                textPaint.setColor(ord.u0(ord.xi, ((m72) obj).c));
                textPaint.setUnderlineText(false);
                break;
            case 5:
                textPaint.setColor(ord.u0(ord.D6, ((qh4) obj).b));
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
                int i = ord.Rc;
                kh6 kh6Var = ((ch6) obj).c;
                int i2 = kh6.Q2;
                textPaint.setColor(ord.u0(i, kh6Var.K0));
                break;
            case 9:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 10:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                Integer num = ((j29) obj).o2;
                if (num != null) {
                    textPaint.setColor(num.intValue());
                    break;
                }
                break;
            case 11:
                textPaint.setUnderlineText(false);
                break;
            case 12:
                textPaint.setColor(((c1f) obj).getThemedColor(ord.xi));
                textPaint.setUnderlineText(false);
                break;
            default:
                textPaint.setColor(((r1f) obj).getThemedColor(ord.xi));
                textPaint.setUnderlineText(false);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(TextPaint textPaint) {
    }
}
