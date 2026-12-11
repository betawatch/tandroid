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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
                    if (m41.a((eg1) this.c)) {
                        m41.j((eg1) this.c).j();
                        break;
                    }
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
                break;
            case 2:
                v11.u(((cg1) this.c).getContext(), "https://fragment.com/username/" + ((String) this.b));
                break;
            case 3:
                mm1 mm1Var = (mm1) this.c;
                if (mm1Var.f1 != null) {
                    mm1Var.c0((CharacterStyle) this.b);
                    break;
                }
                break;
            case 4:
                v11.u(((lb2) this.c).getContext(), "https://fragment.com/username/" + ((String) this.b));
                break;
            case 5:
                CharacterStyle characterStyle = (CharacterStyle) this.b;
                if (!(characterStyle instanceof zc2)) {
                    td2 td2Var = ((ad2) this.c).a;
                    nd2 nd2Var = td2Var.hb;
                    if (nd2Var != null) {
                        nd2Var.L(td2Var, characterStyle, false);
                        break;
                    }
                } else {
                    ((zc2) characterStyle).onClick(view);
                    break;
                }
                break;
            case 6:
                ((gx2) this.c).run();
                break;
            case 7:
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                m41 b0 = m41.b0(((gv8) this.c).d);
                String M0 = jh6.M0(2131748648, null);
                ewb resourceProvider = ((gv8) this.c).d.getResourceProvider();
                b0.getClass();
                if (am.F3()) {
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
                    if (m41.a((hzb) this.c)) {
                        m41.j((hzb) this.c).j();
                        break;
                    }
                } catch (Exception e2) {
                    lf4.g(e2, true);
                    return;
                }
                break;
            case 9:
                URLSpan uRLSpan = (URLSpan) this.b;
                xbc xbcVar = (xbc) this.c;
                ykc ykcVar = xbcVar.J1;
                if (ykcVar == null) {
                    e eVar = xbcVar.I1;
                    if (eVar != null) {
                        ck.n0(eVar, uRLSpan.getURL(), false, false);
                        break;
                    }
                } else if (((Boolean) ykcVar.a(uRLSpan)).booleanValue()) {
                    xbcVar.dismiss();
                    break;
                }
                break;
            default:
                am.g((String) this.b);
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
                textPaint.setColor(jwb.w0(jwb.vj, (ewb) obj));
                break;
            case 8:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 9:
                int min = Math.min(textPaint.getAlpha(), (textPaint.getColor() >> 24) & ru7.d4);
                if (!(((URLSpan) obj) instanceof kgc)) {
                    textPaint.setUnderlineText(true);
                }
                textPaint.setColor(jwb.x0(null, jwb.k5, false));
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
