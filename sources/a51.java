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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class a51 extends ClickableSpan {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a51(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        ug7 ug7Var;
        GroupCallMessage groupCallMessage;
        int i;
        int i2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((d51) obj).a.presentFragment(new PremiumPreviewFragment(0, "settings"));
                break;
            case 1:
                ah1 ah1Var = (ah1) obj;
                l21.u(ah1Var.getContext(), "https://fragment.com/username/" + ((bh1) ah1Var.Q).e.r);
                break;
            case 2:
                ((ci1) obj).finishFragment();
                break;
            case 3:
                ((lx0) obj).run();
                break;
            case 4:
                w62 w62Var = (w62) obj;
                vbd.W0(w62Var.M, w62Var.c, w62Var.getContext());
                break;
            case 5:
                tg4 tg4Var = (tg4) obj;
                pg4 pg4Var = tg4Var.S;
                if (pg4Var != null && (ug7Var = tg4Var.T) != null) {
                    kz7 kz7Var = (kz7) pg4Var;
                    if (kz7Var.r3 == 0) {
                        v08 v08Var = kz7Var.I3.r0;
                        TLRPC.Message message = ug7Var.k;
                        v08Var.getClass();
                        String g = v08.g(message);
                        HashSet hashSet = v08Var.h;
                        if (!hashSet.remove(g)) {
                            hashSet.add(g);
                        }
                        v08Var.b.a(message);
                        break;
                    }
                }
                break;
            case 6:
                dl5 dl5Var = (dl5) obj;
                al5 al5Var = dl5Var.M;
                if (al5Var != null && (groupCallMessage = dl5Var.L) != null) {
                    ((ui5) al5Var).a(groupCallMessage);
                    break;
                }
                break;
            case 7:
                ((ActionBarLayout) ((LaunchActivity) obj).N()).R(new PremiumPreviewFragment(0, "gift"));
                break;
            case 8:
                ig6 ig6Var = ((ag6) obj).c;
                cp0.x0(ig6Var.q1, ig6Var.K0, ig6Var.U1, null);
                break;
            case 9:
                ((fs6) obj).p(false);
                break;
            case 10:
                break;
            case 11:
                ((htb) obj).V1.T();
                break;
            case 12:
                ffd ffdVar = (ffd) obj;
                Activity parentActivity = ffdVar.getParentActivity();
                i = ((e) ffdVar).currentAccount;
                vbd.W0(i, ffdVar.getResourceProvider(), parentActivity);
                break;
            default:
                vfd vfdVar = (vfd) obj;
                Activity parentActivity2 = vfdVar.getParentActivity();
                i2 = ((e) vfdVar).currentAccount;
                vbd.W0(i2, vfdVar.getResourceProvider(), parentActivity2);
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
                textPaint.setColor(j6c.u0(j6c.xi, ((w62) obj).c));
                textPaint.setUnderlineText(false);
                break;
            case 5:
                textPaint.setColor(j6c.u0(j6c.D6, ((tg4) obj).b));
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
                int i = j6c.Rc;
                ig6 ig6Var = ((ag6) obj).c;
                int i2 = ig6.Q2;
                textPaint.setColor(j6c.u0(i, ig6Var.K0));
                break;
            case 9:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 10:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                Integer num = ((z09) obj).o2;
                if (num != null) {
                    textPaint.setColor(num.intValue());
                    break;
                }
                break;
            case 11:
                textPaint.setUnderlineText(false);
                break;
            case 12:
                textPaint.setColor(((ffd) obj).getThemedColor(j6c.xi));
                textPaint.setUnderlineText(false);
                break;
            default:
                textPaint.setColor(((vfd) obj).getThemedColor(j6c.xi));
                textPaint.setUnderlineText(false);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(TextPaint textPaint) {
    }
}
