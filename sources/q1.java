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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class q1 extends ClickableSpan {
    public final /* synthetic */ byte a;
    public final Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ q1(byte b, String str, e eVar) {
        this.a = b;
        this.c = eVar;
        this.b = str;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        n41 b;
        switch (this.a) {
            case 0:
                s1 s1Var = (s1) this.c;
                s1Var.d((ClickableSpan) this.b, s1Var.a, 0.0f);
                break;
            case 1:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (u41.a((mg1) this.c)) {
                        u41.j((mg1) this.c).j();
                        break;
                    }
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
                break;
            case 2:
                e21.u(((kg1) this.c).getContext(), "https://fragment.com/username/" + ((String) this.b));
                break;
            case 3:
                om1 om1Var = (om1) this.c;
                if (om1Var.o0 != null) {
                    om1Var.b0((CharacterStyle) this.b);
                    break;
                }
                break;
            case 4:
                e21.u(((ib2) this.c).getContext(), "https://fragment.com/username/" + ((String) this.b));
                break;
            case 5:
                CharacterStyle characterStyle = (CharacterStyle) this.b;
                if (!(characterStyle instanceof sc2)) {
                    od2 od2Var = ((tc2) this.c).a;
                    hd2 hd2Var = od2Var.rb;
                    if (hd2Var != null) {
                        hd2Var.K(od2Var, characterStyle, false);
                        break;
                    }
                } else {
                    ((sc2) characterStyle).onClick(view);
                    break;
                }
                break;
            case 6:
                ((yw2) this.c).run();
                break;
            case 7:
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                u41 b0 = u41.b0(((aw8) this.c).d);
                String M0 = ki6.M0(2131748560, null);
                wie resourceProvider = ((aw8) this.c).d.getResourceProvider();
                b0.getClass();
                if (nm.H3()) {
                    u31 u31Var = new u31(b0.X(), resourceProvider);
                    u31Var.g(R.raw.voip_invite, 36, 36, "Wibe", "Circle");
                    u31Var.b.setText(M0);
                    b = b0.b(u31Var, 1500);
                } else {
                    b = new l31();
                }
                b.j();
                break;
            case 8:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (u41.a((zle) this.c)) {
                        u41.j((zle) this.c).j();
                        break;
                    }
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    return;
                }
                break;
            case 9:
                URLSpan uRLSpan = (URLSpan) this.b;
                yye yyeVar = (yye) this.c;
                e8f e8fVar = yyeVar.M1;
                if (e8fVar == null) {
                    e eVar = yyeVar.L1;
                    if (eVar != null) {
                        qk.n0(eVar, uRLSpan.getURL(), false, false);
                        break;
                    }
                } else if (((Boolean) e8fVar.a(uRLSpan)).booleanValue()) {
                    yyeVar.dismiss();
                    break;
                }
                break;
            default:
                nm.g((String) this.b);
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
                textPaint.setColor(aje.u0(aje.pj, (wie) obj));
                break;
            case 8:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 9:
                int min = Math.min(textPaint.getAlpha(), (textPaint.getColor() >> 24) & yv7.d4);
                if (!(((URLSpan) obj) instanceof h3f)) {
                    textPaint.setUnderlineText(true);
                }
                textPaint.setColor(aje.v0(null, aje.e5, false));
                textPaint.setAlpha(min);
                break;
            case 10:
                textPaint.setUnderlineText(false);
                break;
        }
    }

    public /* synthetic */ q1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ q1(Object obj, Runnable runnable, byte b) {
        this.a = b;
        this.b = obj;
        this.c = runnable;
    }
}
