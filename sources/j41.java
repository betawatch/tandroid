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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
        xa7 xa7Var;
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
                z0d.P0(u52Var.J, u52Var.c, u52Var.getContext());
                break;
            case 5:
                cd4 cd4Var = (cd4) obj;
                yc4 yc4Var = cd4Var.P;
                if (yc4Var != null && (xa7Var = cd4Var.Q) != null) {
                    et7 et7Var = (et7) yc4Var;
                    if (et7Var.o3 == 0) {
                        pu7 pu7Var = et7Var.F3.o0;
                        TLRPC.Message message = xa7Var.k;
                        pu7Var.getClass();
                        String g = pu7.g(message);
                        HashSet hashSet = pu7Var.h;
                        if (!hashSet.remove(g)) {
                            hashSet.add(g);
                        }
                        pu7Var.b.a(message);
                        break;
                    }
                }
                break;
            case 6:
                eg5 eg5Var = (eg5) obj;
                bg5 bg5Var = eg5Var.J;
                if (bg5Var != null && (groupCallMessage = eg5Var.I) != null) {
                    ((wd5) bg5Var).a(groupCallMessage);
                    break;
                }
                break;
            case 7:
                ((ActionBarLayout) ((LaunchActivity) obj).N()).R(new PremiumPreviewFragment(0, "gift"));
                break;
            case 8:
                za6 za6Var = ((ra6) obj).c;
                mo0.y0(za6Var.n1, za6Var.H0, za6Var.R1, null);
                break;
            case 9:
                ((vm6) obj).p(false);
                break;
            case 10:
                break;
            case 11:
                ((dlb) obj).S1.T();
                break;
            case 12:
                j4d j4dVar = (j4d) obj;
                Activity parentActivity = j4dVar.getParentActivity();
                i = ((e) j4dVar).currentAccount;
                z0d.P0(i, j4dVar.getResourceProvider(), parentActivity);
                break;
            default:
                z4d z4dVar = (z4d) obj;
                Activity parentActivity2 = z4dVar.getParentActivity();
                i2 = ((e) z4dVar).currentAccount;
                z0d.P0(i2, z4dVar.getResourceProvider(), parentActivity2);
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
                textPaint.setColor(vxb.u0(vxb.xi, ((u52) obj).c));
                textPaint.setUnderlineText(false);
                break;
            case 5:
                textPaint.setColor(vxb.u0(vxb.D6, ((cd4) obj).b));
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
                int i = vxb.Rc;
                za6 za6Var = ((ra6) obj).c;
                int i2 = za6.N2;
                textPaint.setColor(vxb.u0(i, za6Var.H0));
                break;
            case 9:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 10:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                Integer num = ((bu8) obj).l2;
                if (num != null) {
                    textPaint.setColor(num.intValue());
                    break;
                }
                break;
            case 11:
                textPaint.setUnderlineText(false);
                break;
            case 12:
                textPaint.setColor(((j4d) obj).getThemedColor(vxb.xi));
                textPaint.setUnderlineText(false);
                break;
            default:
                textPaint.setColor(((z4d) obj).getThemedColor(vxb.xi));
                textPaint.setUnderlineText(false);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(TextPaint textPaint) {
    }
}
