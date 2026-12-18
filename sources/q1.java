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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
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
        w41 b;
        switch (this.a) {
            case 0:
                s1 s1Var = (s1) this.c;
                s1Var.d((ClickableSpan) this.b, s1Var.a, 0.0f);
                break;
            case 1:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (d51.a((ch1) this.c)) {
                        d51.j((ch1) this.c).j();
                        break;
                    }
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
                break;
            case 2:
                l21.u(((ah1) this.c).getContext(), "https://fragment.com/username/" + ((String) this.b));
                break;
            case 3:
                hn1 hn1Var = (hn1) this.c;
                if (hn1Var.o0 != null) {
                    hn1Var.a0((CharacterStyle) this.b);
                    break;
                }
                break;
            case 4:
                l21.u(((rc2) this.c).getContext(), "https://fragment.com/username/" + ((String) this.b));
                break;
            case 5:
                CharacterStyle characterStyle = (CharacterStyle) this.b;
                if (!(characterStyle instanceof he2)) {
                    bf2 bf2Var = ((ie2) this.c).a;
                    ve2 ve2Var = bf2Var.rb;
                    if (ve2Var != null) {
                        ve2Var.J(bf2Var, characterStyle, false);
                        break;
                    }
                } else {
                    ((he2) characterStyle).onClick(view);
                    break;
                }
                break;
            case 6:
                ((xy2) this.c).run();
                break;
            case 7:
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                d51 b0 = d51.b0(((d39) this.c).d);
                String M0 = on6.M0(2131748603, null);
                f6c resourceProvider = ((d39) this.c).d.getResourceProvider();
                b0.getClass();
                if (cm.F3()) {
                    d41 d41Var = new d41(b0.X(), resourceProvider);
                    d41Var.g(R.raw.voip_invite, 36, 36, "Wibe", "Circle");
                    d41Var.b.setText(M0);
                    b = b0.b(d41Var, 1500);
                } else {
                    b = new t31();
                }
                b.j();
                break;
            case 8:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (d51.a((o9c) this.c)) {
                        d51.j((o9c) this.c).j();
                        break;
                    }
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    return;
                }
                break;
            case 9:
                URLSpan uRLSpan = (URLSpan) this.b;
                rmc rmcVar = (rmc) this.c;
                zvc zvcVar = rmcVar.M1;
                if (zvcVar == null) {
                    e eVar = rmcVar.L1;
                    if (eVar != null) {
                        ek.n0(eVar, uRLSpan.getURL(), false, false);
                        break;
                    }
                } else if (((Boolean) zvcVar.a(uRLSpan)).booleanValue()) {
                    rmcVar.dismiss();
                    break;
                }
                break;
            default:
                cm.g((String) this.b);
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
                textPaint.setColor(j6c.u0(j6c.pj, (f6c) obj));
                break;
            case 8:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 9:
                int min = Math.min(textPaint.getAlpha(), (textPaint.getColor() >> 24) & v18.d4);
                if (!(((URLSpan) obj) instanceof drc)) {
                    textPaint.setUnderlineText(true);
                }
                textPaint.setColor(j6c.v0(null, j6c.e5, false));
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
