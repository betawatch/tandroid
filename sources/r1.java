// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class r1 extends ClickableSpan {
    public final /* synthetic */ byte a;
    public final Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ r1(byte b, String str, e eVar) {
        this.a = b;
        this.c = eVar;
        this.b = str;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        e41 b;
        switch (this.a) {
            case 0:
                t1 t1Var = (t1) this.c;
                t1Var.d((ClickableSpan) this.b, t1Var.a, 0.0f);
                break;
            case 1:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (m41.a((ig1) this.c)) {
                        m41.j((ig1) this.c).j();
                        break;
                    }
                } catch (Exception e) {
                    bg4.g(e, true);
                    return;
                }
                break;
            case 2:
                v11.u(((gg1) this.c).getContext(), "https://fragment.com/username/" + ((String) this.b));
                break;
            case 3:
                lm1 lm1Var = (lm1) this.c;
                if (lm1Var.l0 != null) {
                    lm1Var.b0((CharacterStyle) this.b);
                    break;
                }
                break;
            case 4:
                v11.u(((ob2) this.c).getContext(), "https://fragment.com/username/" + ((String) this.b));
                break;
            case 5:
                CharacterStyle characterStyle = (CharacterStyle) this.b;
                if (!(characterStyle instanceof ed2)) {
                    yd2 yd2Var = ((fd2) this.c).a;
                    sd2 sd2Var = yd2Var.kb;
                    if (sd2Var != null) {
                        sd2Var.Q(yd2Var, characterStyle, false);
                        break;
                    }
                } else {
                    ((ed2) characterStyle).onClick(view);
                    break;
                }
                break;
            case 6:
                ((ty2) this.c).run();
                break;
            case 7:
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                m41 b0 = m41.b0(((iw8) this.c).d);
                String M0 = hi6.M0(2131748639, null);
                yxb resourceProvider = ((iw8) this.c).d.getResourceProvider();
                b0.getClass();
                if (bm.F3()) {
                    l31 l31Var = new l31(b0.X(), resourceProvider);
                    l31Var.g(R.raw.voip_invite, 36, 36, "Wibe", "Circle");
                    l31Var.b.setText(M0);
                    b = b0.b(l31Var, 1500);
                } else {
                    b = new b31();
                }
                b.j();
                break;
            case 8:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (m41.a((f1c) this.c)) {
                        m41.j((f1c) this.c).j();
                        break;
                    }
                } catch (Exception e2) {
                    bg4.g(e2, true);
                    return;
                }
                break;
            case 9:
                URLSpan uRLSpan = (URLSpan) this.b;
                xdc xdcVar = (xdc) this.c;
                ymc ymcVar = xdcVar.J1;
                if (ymcVar == null) {
                    e eVar = xdcVar.I1;
                    if (eVar != null) {
                        dk.n0(eVar, uRLSpan.getURL(), false, false);
                        break;
                    }
                } else if (((Boolean) ymcVar.a(uRLSpan)).booleanValue()) {
                    xdcVar.dismiss();
                    break;
                }
                break;
            default:
                bm.g((String) this.b);
                ((Runnable) this.c).run();
                break;
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 2:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 3:
            case 5:
            case 7:
            default:
                super.updateDrawState(textPaint);
                break;
            case 4:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 6:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                textPaint.setColor(cyb.u0(cyb.pj, (yxb) obj));
                break;
            case 8:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 9:
                int min = Math.min(textPaint.getAlpha(), (textPaint.getColor() >> 24) & rv7.d4);
                if (!(((URLSpan) obj) instanceof kic)) {
                    textPaint.setUnderlineText(true);
                }
                textPaint.setColor(cyb.v0(null, cyb.e5, false));
                textPaint.setAlpha(min);
                break;
            case 10:
                textPaint.setUnderlineText(false);
                break;
        }
    }

    public /* synthetic */ r1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ r1(Object obj, Runnable runnable, byte b) {
        this.a = b;
        this.b = obj;
        this.c = runnable;
    }
}
