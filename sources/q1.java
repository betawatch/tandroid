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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
        q51 b;
        switch (this.a) {
            case 0:
                s1 s1Var = (s1) this.c;
                s1Var.d((ClickableSpan) this.b, s1Var.a, 0.0f);
                break;
            case 1:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (x51.a((uh1) this.c)) {
                        x51.j((uh1) this.c).j();
                        break;
                    }
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
                break;
            case 2:
                g31.u(((sh1) this.c).getContext(), "https://fragment.com/username/" + ((String) this.b));
                break;
            case 3:
                zn1 zn1Var = (zn1) this.c;
                if (zn1Var.o0 != null) {
                    zn1Var.Z((CharacterStyle) this.b);
                    break;
                }
                break;
            case 4:
                g31.u(((ld2) this.c).getContext(), "https://fragment.com/username/" + ((String) this.b));
                break;
            case 5:
                CharacterStyle characterStyle = (CharacterStyle) this.b;
                if (!(characterStyle instanceof af2)) {
                    wf2 wf2Var = ((bf2) this.c).a;
                    pf2 pf2Var = wf2Var.rb;
                    if (pf2Var != null) {
                        pf2Var.K(wf2Var, characterStyle, false);
                        break;
                    }
                } else {
                    ((af2) characterStyle).onClick(view);
                    break;
                }
                break;
            case 6:
                ((sz2) this.c).run();
                break;
            case 7:
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                x51 b0 = x51.b0(((m49) this.c).d);
                String M0 = qo6.M0(2131748560, null);
                krd resourceProvider = ((m49) this.c).d.getResourceProvider();
                b0.getClass();
                if (an.H3()) {
                    x41 x41Var = new x41(b0.X(), resourceProvider);
                    x41Var.g(R.raw.voip_invite, 36, 36, "Wibe", "Circle");
                    x41Var.b.setText(M0);
                    b = b0.b(x41Var, 1500);
                } else {
                    b = new n41();
                }
                b.j();
                break;
            case 8:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (x51.a((tud) this.c)) {
                        x51.j((tud) this.c).j();
                        break;
                    }
                } catch (Exception e2) {
                    mk4.g(e2, true);
                    return;
                }
                break;
            case 9:
                URLSpan uRLSpan = (URLSpan) this.b;
                a8e a8eVar = (a8e) this.c;
                rhe rheVar = a8eVar.M1;
                if (rheVar == null) {
                    e eVar = a8eVar.L1;
                    if (eVar != null) {
                        dl.n0(eVar, uRLSpan.getURL(), false, false);
                        break;
                    }
                } else if (((Boolean) rheVar.a(uRLSpan)).booleanValue()) {
                    a8eVar.dismiss();
                    break;
                }
                break;
            default:
                an.g((String) this.b);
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
                textPaint.setColor(ord.u0(ord.pj, (krd) obj));
                break;
            case 8:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 9:
                int min = Math.min(textPaint.getAlpha(), (textPaint.getColor() >> 24) & e38.d4);
                if (!(((URLSpan) obj) instanceof pce)) {
                    textPaint.setUnderlineText(true);
                }
                textPaint.setColor(ord.v0(null, ord.e5, false));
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
