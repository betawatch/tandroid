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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
        fc7 fc7Var;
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
                dg1 dg1Var = (dg1) obj;
                s11.u(dg1Var.getContext(), "https://fragment.com/username/" + ((eg1) dg1Var.N).e.r);
                break;
            case 2:
                ((fh1) obj).finishFragment();
                break;
            case 3:
                ((tw0) obj).run();
                break;
            case 4:
                o52 o52Var = (o52) obj;
                s4d.P0(o52Var.J, o52Var.c, o52Var.getContext());
                break;
            case 5:
                cd4 cd4Var = (cd4) obj;
                yc4 yc4Var = cd4Var.Q;
                if (yc4Var != null && (fc7Var = cd4Var.R) != null) {
                    nu7 nu7Var = (nu7) yc4Var;
                    if (nu7Var.n3 == 0) {
                        yv7 yv7Var = nu7Var.C3.q0;
                        TLRPC.Message message = fc7Var.k;
                        yv7Var.getClass();
                        String g = yv7.g(message);
                        HashSet hashSet = yv7Var.h;
                        if (!hashSet.remove(g)) {
                            hashSet.add(g);
                        }
                        yv7Var.b.a(message);
                        break;
                    }
                }
                break;
            case 6:
                vg5 vg5Var = (vg5) obj;
                sg5 sg5Var = vg5Var.J;
                if (sg5Var != null && (groupCallMessage = vg5Var.I) != null) {
                    ((le5) sg5Var).a(groupCallMessage);
                    break;
                }
                break;
            case 7:
                ((ActionBarLayout) ((LaunchActivity) obj).O()).R(new PremiumPreviewFragment(0, "gift"));
                break;
            case 8:
                qb6 qb6Var = ((ib6) obj).c;
                ko0.z0(qb6Var.n1, qb6Var.H0, qb6Var.R1, null);
                break;
            case 9:
                ((nn6) obj).p(false);
                break;
            case 10:
                break;
            case 11:
                ((onb) obj).S1.T();
                break;
            case 12:
                e8d e8dVar = (e8d) obj;
                Activity parentActivity = e8dVar.getParentActivity();
                i = ((e) e8dVar).currentAccount;
                s4d.P0(i, e8dVar.getResourceProvider(), parentActivity);
                break;
            default:
                u8d u8dVar = (u8d) obj;
                Activity parentActivity2 = u8dVar.getParentActivity();
                i2 = ((e) u8dVar).currentAccount;
                s4d.P0(i2, u8dVar.getResourceProvider(), parentActivity2);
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
                textPaint.setColor(p0c.u0(p0c.xi, ((o52) obj).c));
                textPaint.setUnderlineText(false);
                break;
            case 5:
                textPaint.setColor(p0c.u0(p0c.D6, ((cd4) obj).b));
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
                int i = p0c.Rc;
                qb6 qb6Var = ((ib6) obj).c;
                int i2 = qb6.N2;
                textPaint.setColor(p0c.u0(i, qb6Var.H0));
                break;
            case 9:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 10:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                Integer num = ((yv8) obj).l2;
                if (num != null) {
                    textPaint.setColor(num.intValue());
                    break;
                }
                break;
            case 11:
                textPaint.setUnderlineText(false);
                break;
            case 12:
                textPaint.setColor(((e8d) obj).getThemedColor(p0c.xi));
                textPaint.setUnderlineText(false);
                break;
            default:
                textPaint.setColor(((u8d) obj).getThemedColor(p0c.xi));
                textPaint.setUnderlineText(false);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(TextPaint textPaint) {
    }
}
