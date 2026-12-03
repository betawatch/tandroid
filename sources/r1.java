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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
        t31 b;
        switch (this.a) {
            case 0:
                t1 t1Var = (t1) this.c;
                t1Var.d((ClickableSpan) this.b, t1Var.a, 0.0f);
                break;
            case 1:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (b41.a((wf1) this.c)) {
                        b41.j((wf1) this.c).j();
                        break;
                    }
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
                break;
            case 2:
                k11.u(((uf1) this.c).getContext(), "https://fragment.com/username/" + ((String) this.b));
                break;
            case 3:
                em1 em1Var = (em1) this.c;
                if (em1Var.g1 != null) {
                    em1Var.e0((CharacterStyle) this.b);
                    break;
                }
                break;
            case 4:
                k11.u(((db2) this.c).getContext(), "https://fragment.com/username/" + ((String) this.b));
                break;
            case 5:
                CharacterStyle characterStyle = (CharacterStyle) this.b;
                if (!(characterStyle instanceof rc2)) {
                    ld2 ld2Var = ((sc2) this.c).a;
                    fd2 fd2Var = ld2Var.ib;
                    if (fd2Var != null) {
                        fd2Var.L(ld2Var, characterStyle, false);
                        break;
                    }
                } else {
                    ((rc2) characterStyle).onClick(view);
                    break;
                }
                break;
            case 6:
                ((yw2) this.c).run();
                break;
            case 7:
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                b41 b0 = b41.b0(((ts8) this.c).d);
                String M0 = of6.M0(2131748664, null);
                rtb resourceProvider = ((ts8) this.c).d.getResourceProvider();
                b0.getClass();
                if (ol.D3()) {
                    a31 a31Var = new a31(b0.X(), resourceProvider);
                    a31Var.g(R.raw.voip_invite, 36, 36, "Wibe", "Circle");
                    a31Var.b.setText(M0);
                    b = b0.b(a31Var, 1500);
                } else {
                    b = new q21();
                }
                b.j();
                break;
            case 8:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (b41.a((uwb) this.c)) {
                        b41.j((uwb) this.c).j();
                        break;
                    }
                } catch (Exception e2) {
                    ue4.g(e2, true);
                    return;
                }
                break;
            case 9:
                URLSpan uRLSpan = (URLSpan) this.b;
                o9c o9cVar = (o9c) this.c;
                qic qicVar = o9cVar.J1;
                if (qicVar == null) {
                    e eVar = o9cVar.I1;
                    if (eVar != null) {
                        qj.n0(eVar, uRLSpan.getURL(), false, false);
                        break;
                    }
                } else if (((Boolean) qicVar.a(uRLSpan)).booleanValue()) {
                    o9cVar.dismiss();
                    break;
                }
                break;
            default:
                ol.g((String) this.b);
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
                textPaint.setColor(wtb.v0(wtb.xj, (rtb) obj));
                break;
            case 8:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 9:
                int min = Math.min(textPaint.getAlpha(), (textPaint.getColor() >> 24) & ds7.d4);
                if (!(((URLSpan) obj) instanceof fec)) {
                    textPaint.setUnderlineText(true);
                }
                textPaint.setColor(wtb.w0(null, wtb.k5, false));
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
