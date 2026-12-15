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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
        bb7 bb7Var;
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
                k1d.P0(u52Var.J, u52Var.c, u52Var.getContext());
                break;
            case 5:
                fd4 fd4Var = (fd4) obj;
                bd4 bd4Var = fd4Var.P;
                if (bd4Var != null && (bb7Var = fd4Var.Q) != null) {
                    it7 it7Var = (it7) bd4Var;
                    if (it7Var.o3 == 0) {
                        tu7 tu7Var = it7Var.F3.o0;
                        TLRPC.Message message = bb7Var.k;
                        tu7Var.getClass();
                        String g = tu7.g(message);
                        HashSet hashSet = tu7Var.h;
                        if (!hashSet.remove(g)) {
                            hashSet.add(g);
                        }
                        tu7Var.b.a(message);
                        break;
                    }
                }
                break;
            case 6:
                hg5 hg5Var = (hg5) obj;
                eg5 eg5Var = hg5Var.J;
                if (eg5Var != null && (groupCallMessage = hg5Var.I) != null) {
                    ((zd5) eg5Var).a(groupCallMessage);
                    break;
                }
                break;
            case 7:
                ((ActionBarLayout) ((LaunchActivity) obj).N()).R(new PremiumPreviewFragment(0, "gift"));
                break;
            case 8:
                cb6 cb6Var = ((ua6) obj).c;
                mo0.y0(cb6Var.n1, cb6Var.H0, cb6Var.R1, null);
                break;
            case 9:
                ((ym6) obj).p(false);
                break;
            case 10:
                break;
            case 11:
                ((nlb) obj).S1.T();
                break;
            case 12:
                v4d v4dVar = (v4d) obj;
                Activity parentActivity = v4dVar.getParentActivity();
                i = ((e) v4dVar).currentAccount;
                k1d.P0(i, v4dVar.getResourceProvider(), parentActivity);
                break;
            default:
                l5d l5dVar = (l5d) obj;
                Activity parentActivity2 = l5dVar.getParentActivity();
                i2 = ((e) l5dVar).currentAccount;
                k1d.P0(i2, l5dVar.getResourceProvider(), parentActivity2);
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
                textPaint.setColor(eyb.u0(eyb.xi, ((u52) obj).c));
                textPaint.setUnderlineText(false);
                break;
            case 5:
                textPaint.setColor(eyb.u0(eyb.D6, ((fd4) obj).b));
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
                int i = eyb.Rc;
                cb6 cb6Var = ((ua6) obj).c;
                int i2 = cb6.N2;
                textPaint.setColor(eyb.u0(i, cb6Var.H0));
                break;
            case 9:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 10:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                Integer num = ((fu8) obj).l2;
                if (num != null) {
                    textPaint.setColor(num.intValue());
                    break;
                }
                break;
            case 11:
                textPaint.setUnderlineText(false);
                break;
            case 12:
                textPaint.setColor(((v4d) obj).getThemedColor(eyb.xi));
                textPaint.setUnderlineText(false);
                break;
            default:
                textPaint.setColor(((l5d) obj).getThemedColor(eyb.xi));
                textPaint.setUnderlineText(false);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(TextPaint textPaint) {
    }
}
