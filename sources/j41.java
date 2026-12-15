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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
        db7 db7Var;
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
                m1d.P0(u52Var.J, u52Var.c, u52Var.getContext());
                break;
            case 5:
                fd4 fd4Var = (fd4) obj;
                bd4 bd4Var = fd4Var.P;
                if (bd4Var != null && (db7Var = fd4Var.Q) != null) {
                    kt7 kt7Var = (kt7) bd4Var;
                    if (kt7Var.o3 == 0) {
                        vu7 vu7Var = kt7Var.F3.o0;
                        TLRPC.Message message = db7Var.k;
                        vu7Var.getClass();
                        String g = vu7.g(message);
                        HashSet hashSet = vu7Var.h;
                        if (!hashSet.remove(g)) {
                            hashSet.add(g);
                        }
                        vu7Var.b.a(message);
                        break;
                    }
                }
                break;
            case 6:
                jg5 jg5Var = (jg5) obj;
                gg5 gg5Var = jg5Var.J;
                if (gg5Var != null && (groupCallMessage = jg5Var.I) != null) {
                    ((be5) gg5Var).a(groupCallMessage);
                    break;
                }
                break;
            case 7:
                ((ActionBarLayout) ((LaunchActivity) obj).N()).R(new PremiumPreviewFragment(0, "gift"));
                break;
            case 8:
                eb6 eb6Var = ((wa6) obj).c;
                mo0.y0(eb6Var.n1, eb6Var.H0, eb6Var.R1, null);
                break;
            case 9:
                ((an6) obj).p(false);
                break;
            case 10:
                break;
            case 11:
                ((plb) obj).S1.T();
                break;
            case 12:
                x4d x4dVar = (x4d) obj;
                Activity parentActivity = x4dVar.getParentActivity();
                i = ((e) x4dVar).currentAccount;
                m1d.P0(i, x4dVar.getResourceProvider(), parentActivity);
                break;
            default:
                n5d n5dVar = (n5d) obj;
                Activity parentActivity2 = n5dVar.getParentActivity();
                i2 = ((e) n5dVar).currentAccount;
                m1d.P0(i2, n5dVar.getResourceProvider(), parentActivity2);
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
                textPaint.setColor(gyb.u0(gyb.xi, ((u52) obj).c));
                textPaint.setUnderlineText(false);
                break;
            case 5:
                textPaint.setColor(gyb.u0(gyb.D6, ((fd4) obj).b));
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
                int i = gyb.Rc;
                eb6 eb6Var = ((wa6) obj).c;
                int i2 = eb6.N2;
                textPaint.setColor(gyb.u0(i, eb6Var.H0));
                break;
            case 9:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 10:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                Integer num = ((hu8) obj).l2;
                if (num != null) {
                    textPaint.setColor(num.intValue());
                    break;
                }
                break;
            case 11:
                textPaint.setUnderlineText(false);
                break;
            case 12:
                textPaint.setColor(((x4d) obj).getThemedColor(gyb.xi));
                textPaint.setUnderlineText(false);
                break;
            default:
                textPaint.setColor(((n5d) obj).getThemedColor(gyb.xi));
                textPaint.setUnderlineText(false);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(TextPaint textPaint) {
    }
}
