// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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
        c41 b;
        switch (this.a) {
            case 0:
                s1 s1Var = (s1) this.c;
                s1Var.d((ClickableSpan) this.b, s1Var.a, 0.0f);
                break;
            case 1:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (j41.a((yf1) this.c)) {
                        j41.j((yf1) this.c).j();
                        break;
                    }
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
                break;
            case 2:
                j4h.u(((wf1) this.c).getContext(), "https://fragment.com/username/" + ((String) this.b));
                break;
            case 3:
                wl1 wl1Var = (wl1) this.c;
                if (wl1Var.o0 != null) {
                    wl1Var.Z((CharacterStyle) this.b);
                    break;
                }
                break;
            case 4:
                j4h.u(((ca2) this.c).getContext(), "https://fragment.com/username/" + ((String) this.b));
                break;
            case 5:
                CharacterStyle characterStyle = (CharacterStyle) this.b;
                if (!(characterStyle instanceof lb2)) {
                    hc2 hc2Var = ((mb2) this.c).a;
                    ac2 ac2Var = hc2Var.Eb;
                    if (ac2Var != null) {
                        ac2Var.J(hc2Var, characterStyle, false);
                        break;
                    }
                } else {
                    ((lb2) characterStyle).onClick(view);
                    break;
                }
                break;
            case 6:
                ((kv2) this.c).run();
                break;
            case 7:
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                j41 b0 = j41.b0(((ts8) this.c).d);
                String M0 = rf6.M0(2131748557, null);
                wue resourceProvider = ((ts8) this.c).d.getResourceProvider();
                b0.getClass();
                if (pm.H3()) {
                    j31 j31Var = new j31(b0.X(), resourceProvider);
                    j31Var.g(R.raw.voip_invite, 36, 36, "Wibe", "Circle");
                    j31Var.b.setText(M0);
                    b = b0.b(j31Var, 1500);
                } else {
                    b = new a31();
                }
                b.j();
                break;
            case 8:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (j41.a((uxe) this.c)) {
                        j41.j((uxe) this.c).j();
                        break;
                    }
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
                break;
            default:
                pm.g((String) this.b);
                ((Runnable) this.c).run();
                break;
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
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
                textPaint.setColor(ave.u0(ave.pj, (wue) this.b));
                break;
            case 8:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 9:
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
