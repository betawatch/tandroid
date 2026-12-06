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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class e41 extends ClickableSpan {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e41(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        k97 k97Var;
        GroupCallMessage groupCallMessage;
        int i;
        int i2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((h41) obj).a.presentFragment(new PremiumPreviewFragment(0, "settings"));
                break;
            case 1:
                ag1 ag1Var = (ag1) obj;
                q11.u(ag1Var.getContext(), "https://fragment.com/username/" + ((bg1) ag1Var.N).e.r);
                break;
            case 2:
                ((dh1) obj).finishFragment();
                break;
            case 3:
                ((xv0) obj).run();
                break;
            case 4:
                u52 u52Var = (u52) obj;
                wyc.O0(u52Var.J, u52Var.c, u52Var.getContext());
                break;
            case 5:
                mc4 mc4Var = (mc4) obj;
                ic4 ic4Var = mc4Var.P;
                if (ic4Var != null && (k97Var = mc4Var.Q) != null) {
                    mr7 mr7Var = (mr7) ic4Var;
                    if (mr7Var.o3 == 0) {
                        at7 at7Var = mr7Var.F3.o0;
                        TLRPC.Message message = k97Var.k;
                        at7Var.getClass();
                        String g = at7.g(message);
                        HashSet hashSet = at7Var.h;
                        if (!hashSet.remove(g)) {
                            hashSet.add(g);
                        }
                        at7Var.b.a(message);
                        break;
                    }
                }
                break;
            case 6:
                fe5 fe5Var = (fe5) obj;
                ce5 ce5Var = fe5Var.J;
                if (ce5Var != null && (groupCallMessage = fe5Var.I) != null) {
                    ((wb5) ce5Var).a(groupCallMessage);
                    break;
                }
                break;
            case 7:
                ((ActionBarLayout) ((LaunchActivity) obj).N()).S(new PremiumPreviewFragment(0, "gift"));
                break;
            case 8:
                z86 z86Var = ((r86) obj).c;
                go0.y0(z86Var.n1, z86Var.H0, z86Var.R1, null);
                break;
            case 9:
                ((uk6) obj).p(false);
                break;
            case 10:
                break;
            case 11:
                ((ajb) obj).S1.T();
                break;
            case 12:
                e2d e2dVar = (e2d) obj;
                Activity parentActivity = e2dVar.getParentActivity();
                i = ((e) e2dVar).currentAccount;
                wyc.O0(i, e2dVar.getResourceProvider(), parentActivity);
                break;
            default:
                u2d u2dVar = (u2d) obj;
                Activity parentActivity2 = u2dVar.getParentActivity();
                i2 = ((e) u2dVar).currentAccount;
                wyc.O0(i2, u2dVar.getResourceProvider(), parentActivity2);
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
                textPaint.setColor(svb.w0(svb.Di, ((u52) obj).c));
                textPaint.setUnderlineText(false);
                break;
            case 5:
                textPaint.setColor(svb.w0(svb.J6, ((mc4) obj).b));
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
                int i = svb.Xc;
                z86 z86Var = ((r86) obj).c;
                int i2 = z86.N2;
                textPaint.setColor(svb.w0(i, z86Var.H0));
                break;
            case 9:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 10:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                Integer num = ((gs8) obj).l2;
                if (num != null) {
                    textPaint.setColor(num.intValue());
                    break;
                }
                break;
            case 11:
                textPaint.setUnderlineText(false);
                break;
            case 12:
                textPaint.setColor(((e2d) obj).getThemedColor(svb.Di));
                textPaint.setUnderlineText(false);
                break;
            default:
                textPaint.setColor(((u2d) obj).getThemedColor(svb.Di));
                textPaint.setUnderlineText(false);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(TextPaint textPaint) {
    }
}
