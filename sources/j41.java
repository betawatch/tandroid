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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
        ca7 ca7Var;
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
                cg1 cg1Var = (cg1) obj;
                v11.u(cg1Var.getContext(), "https://fragment.com/username/" + ((dg1) cg1Var.N).e.r);
                break;
            case 2:
                ((fh1) obj).finishFragment();
                break;
            case 3:
                ((xw0) obj).run();
                break;
            case 4:
                u52 u52Var = (u52) obj;
                hzc.P0(u52Var.J, u52Var.c, u52Var.getContext());
                break;
            case 5:
                oc4 oc4Var = (oc4) obj;
                kc4 kc4Var = oc4Var.P;
                if (kc4Var != null && (ca7Var = oc4Var.Q) != null) {
                    hs7 hs7Var = (hs7) kc4Var;
                    if (hs7Var.o3 == 0) {
                        tt7 tt7Var = hs7Var.F3.o0;
                        TLRPC.Message message = ca7Var.k;
                        tt7Var.getClass();
                        String g = tt7.g(message);
                        HashSet hashSet = tt7Var.h;
                        if (!hashSet.remove(g)) {
                            hashSet.add(g);
                        }
                        tt7Var.b.a(message);
                        break;
                    }
                }
                break;
            case 6:
                jf5 jf5Var = (jf5) obj;
                gf5 gf5Var = jf5Var.J;
                if (gf5Var != null && (groupCallMessage = jf5Var.I) != null) {
                    ((bd5) gf5Var).a(groupCallMessage);
                    break;
                }
                break;
            case 7:
                ((ActionBarLayout) ((LaunchActivity) obj).N()).R(new PremiumPreviewFragment(0, "gift"));
                break;
            case 8:
                da6 da6Var = ((v96) obj).c;
                mo0.y0(da6Var.n1, da6Var.H0, da6Var.R1, null);
                break;
            case 9:
                ((zl6) obj).p(false);
                break;
            case 10:
                break;
            case 11:
                ((rjb) obj).S1.T();
                break;
            case 12:
                p2d p2dVar = (p2d) obj;
                Activity parentActivity = p2dVar.getParentActivity();
                i = ((e) p2dVar).currentAccount;
                hzc.P0(i, p2dVar.getResourceProvider(), parentActivity);
                break;
            default:
                g3d g3dVar = (g3d) obj;
                Activity parentActivity2 = g3dVar.getParentActivity();
                i2 = ((e) g3dVar).currentAccount;
                hzc.P0(i2, g3dVar.getResourceProvider(), parentActivity2);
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
                textPaint.setColor(jwb.w0(jwb.Di, ((u52) obj).c));
                textPaint.setUnderlineText(false);
                break;
            case 5:
                textPaint.setColor(jwb.w0(jwb.J6, ((oc4) obj).b));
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
                int i = jwb.Xc;
                da6 da6Var = ((v96) obj).c;
                int i2 = da6.N2;
                textPaint.setColor(jwb.w0(i, da6Var.H0));
                break;
            case 9:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 10:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                Integer num = ((bt8) obj).l2;
                if (num != null) {
                    textPaint.setColor(num.intValue());
                    break;
                }
                break;
            case 11:
                textPaint.setUnderlineText(false);
                break;
            case 12:
                textPaint.setColor(((p2d) obj).getThemedColor(jwb.Di));
                textPaint.setUnderlineText(false);
                break;
            default:
                textPaint.setColor(((g3d) obj).getThemedColor(jwb.Di));
                textPaint.setUnderlineText(false);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(TextPaint textPaint) {
    }
}
