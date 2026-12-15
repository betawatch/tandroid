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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class j41 extends ClickableSpan {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j41(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        ab7 ab7Var;
        GroupCallMessage groupCallMessage;
        int i;
        int i2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((m41) obj).a.presentFragment(new PremiumPreviewFragment(0, "settings"));
                break;
            case 1:
                gg1 gg1Var = (gg1) obj;
                v11.u(gg1Var.getContext(), "https://fragment.com/username/" + ((hg1) gg1Var.N).e.r);
                break;
            case 2:
                ((ih1) obj).finishFragment();
                break;
            case 3:
                ((xw0) obj).run();
                break;
            case 4:
                u52 u52Var = (u52) obj;
                i1d.P0(u52Var.J, u52Var.c, u52Var.getContext());
                break;
            case 5:
                ed4 ed4Var = (ed4) obj;
                ad4 ad4Var = ed4Var.P;
                if (ad4Var != null && (ab7Var = ed4Var.Q) != null) {
                    ht7 ht7Var = (ht7) ad4Var;
                    if (ht7Var.o3 == 0) {
                        su7 su7Var = ht7Var.F3.o0;
                        TLRPC.Message message = ab7Var.k;
                        su7Var.getClass();
                        String g = su7.g(message);
                        HashSet hashSet = su7Var.h;
                        if (!hashSet.remove(g)) {
                            hashSet.add(g);
                        }
                        su7Var.b.a(message);
                        break;
                    }
                }
                break;
            case 6:
                gg5 gg5Var = (gg5) obj;
                dg5 dg5Var = gg5Var.J;
                if (dg5Var != null && (groupCallMessage = gg5Var.I) != null) {
                    ((yd5) dg5Var).a(groupCallMessage);
                    break;
                }
                break;
            case 7:
                ((ActionBarLayout) ((LaunchActivity) obj).N()).R(new PremiumPreviewFragment(0, "gift"));
                break;
            case 8:
                bb6 bb6Var = ((ta6) obj).c;
                mo0.y0(bb6Var.n1, bb6Var.H0, bb6Var.R1, null);
                break;
            case 9:
                ((xm6) obj).p(false);
                break;
            case 10:
                break;
            case 11:
                ((klb) obj).S1.T();
                break;
            case 12:
                t4d t4dVar = (t4d) obj;
                Activity parentActivity = t4dVar.getParentActivity();
                i = ((e) t4dVar).currentAccount;
                i1d.P0(i, t4dVar.getResourceProvider(), parentActivity);
                break;
            default:
                j5d j5dVar = (j5d) obj;
                Activity parentActivity2 = j5dVar.getParentActivity();
                i2 = ((e) j5dVar).currentAccount;
                i1d.P0(i2, j5dVar.getResourceProvider(), parentActivity2);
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
                textPaint.setColor(cyb.u0(cyb.xi, ((u52) obj).c));
                textPaint.setUnderlineText(false);
                break;
            case 5:
                textPaint.setColor(cyb.u0(cyb.D6, ((ed4) obj).b));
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
                int i = cyb.Rc;
                bb6 bb6Var = ((ta6) obj).c;
                int i2 = bb6.N2;
                textPaint.setColor(cyb.u0(i, bb6Var.H0));
                break;
            case 9:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 10:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                Integer num = ((eu8) obj).l2;
                if (num != null) {
                    textPaint.setColor(num.intValue());
                    break;
                }
                break;
            case 11:
                textPaint.setUnderlineText(false);
                break;
            case 12:
                textPaint.setColor(((t4d) obj).getThemedColor(cyb.xi));
                textPaint.setUnderlineText(false);
                break;
            default:
                textPaint.setColor(((j5d) obj).getThemedColor(cyb.xi));
                textPaint.setUnderlineText(false);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(TextPaint textPaint) {
    }
}
