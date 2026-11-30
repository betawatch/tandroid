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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
        w21 b;
        switch (this.a) {
            case 0:
                t1 t1Var = (t1) this.c;
                t1Var.d((ClickableSpan) this.b, t1Var.a, 0.0f);
                break;
            case 1:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (e31.a((xe1) this.c)) {
                        e31.j((xe1) this.c).j();
                        break;
                    }
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
                break;
            case 2:
                n01.u(((ve1) this.c).getContext(), "https://fragment.com/username/" + ((String) this.b));
                break;
            case 3:
                fl1 fl1Var = (fl1) this.c;
                if (fl1Var.g1 != null) {
                    fl1Var.e0((CharacterStyle) this.b);
                    break;
                }
                break;
            case 4:
                n01.u(((w92) this.c).getContext(), "https://fragment.com/username/" + ((String) this.b));
                break;
            case 5:
                CharacterStyle characterStyle = (CharacterStyle) this.b;
                if (!(characterStyle instanceof mb2)) {
                    fc2 fc2Var = ((nb2) this.c).a;
                    zb2 zb2Var = fc2Var.fb;
                    if (zb2Var != null) {
                        zb2Var.L(fc2Var, characterStyle, false);
                        break;
                    }
                } else {
                    ((mb2) characterStyle).onClick(view);
                    break;
                }
                break;
            case 6:
                ((mv2) this.c).run();
                break;
            case 7:
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                e31 b0 = e31.b0(((zq8) this.c).d);
                String M0 = xd6.M0(2131748667, null);
                trb resourceProvider = ((zq8) this.c).d.getResourceProvider();
                b0.getClass();
                if (hl.D3()) {
                    d21 d21Var = new d21(b0.X(), resourceProvider);
                    d21Var.g(R.raw.voip_invite, 36, 36, "Wibe", "Circle");
                    d21Var.b.setText(M0);
                    b = b0.b(d21Var, 1500);
                } else {
                    b = new t11();
                }
                b.j();
                break;
            case 8:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (e31.a((vub) this.c)) {
                        e31.j((vub) this.c).j();
                        break;
                    }
                } catch (Exception e2) {
                    ed4.g(e2, true);
                    return;
                }
                break;
            case 9:
                URLSpan uRLSpan = (URLSpan) this.b;
                p7c p7cVar = (p7c) this.c;
                ogc ogcVar = p7cVar.N1;
                if (ogcVar == null) {
                    e eVar = p7cVar.M1;
                    if (eVar != null) {
                        jj.n0(eVar, uRLSpan.getURL(), false, false);
                        break;
                    }
                } else if (((Boolean) ogcVar.a(uRLSpan)).booleanValue()) {
                    p7cVar.dismiss();
                    break;
                }
                break;
            default:
                hl.g((String) this.b);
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
                textPaint.setColor(xrb.v0(xrb.xj, (trb) obj));
                break;
            case 8:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 9:
                int min = Math.min(textPaint.getAlpha(), (textPaint.getColor() >> 24) & lq7.d4);
                if (!(((URLSpan) obj) instanceof ecc)) {
                    textPaint.setUnderlineText(true);
                }
                textPaint.setColor(xrb.w0(null, xrb.k5, false));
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
