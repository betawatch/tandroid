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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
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
        z31 b;
        switch (this.a) {
            case 0:
                t1 t1Var = (t1) this.c;
                t1Var.d((ClickableSpan) this.b, t1Var.a, 0.0f);
                break;
            case 1:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (h41.a((cg1) this.c)) {
                        h41.j((cg1) this.c).j();
                        break;
                    }
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
                break;
            case 2:
                q11.u(((ag1) this.c).getContext(), "https://fragment.com/username/" + ((String) this.b));
                break;
            case 3:
                km1 km1Var = (km1) this.c;
                if (km1Var.f1 != null) {
                    km1Var.d0((CharacterStyle) this.b);
                    break;
                }
                break;
            case 4:
                q11.u(((ib2) this.c).getContext(), "https://fragment.com/username/" + ((String) this.b));
                break;
            case 5:
                CharacterStyle characterStyle = (CharacterStyle) this.b;
                if (!(characterStyle instanceof wc2)) {
                    qd2 qd2Var = ((xc2) this.c).a;
                    kd2 kd2Var = qd2Var.hb;
                    if (kd2Var != null) {
                        kd2Var.K(qd2Var, characterStyle, false);
                        break;
                    }
                } else {
                    ((wc2) characterStyle).onClick(view);
                    break;
                }
                break;
            case 6:
                ((dx2) this.c).run();
                break;
            case 7:
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                h41 b0 = h41.b0(((ku8) this.c).d);
                String M0 = fg6.M0(2131748665, null);
                nvb resourceProvider = ((ku8) this.c).d.getResourceProvider();
                b0.getClass();
                if (ul.E3()) {
                    g31 g31Var = new g31(b0.X(), resourceProvider);
                    g31Var.g(R.raw.voip_invite, 36, 36, "Wibe", "Circle");
                    g31Var.b.setText(M0);
                    b = b0.b(g31Var, 1500);
                } else {
                    b = new w21();
                }
                b.j();
                break;
            case 8:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (h41.a((syb) this.c)) {
                        h41.j((syb) this.c).j();
                        break;
                    }
                } catch (Exception e2) {
                    if4.g(e2, true);
                    return;
                }
                break;
            case 9:
                URLSpan uRLSpan = (URLSpan) this.b;
                jbc jbcVar = (jbc) this.c;
                nkc nkcVar = jbcVar.J1;
                if (nkcVar == null) {
                    e eVar = jbcVar.I1;
                    if (eVar != null) {
                        xj.n0(eVar, uRLSpan.getURL(), false, false);
                        break;
                    }
                } else if (((Boolean) nkcVar.a(uRLSpan)).booleanValue()) {
                    jbcVar.dismiss();
                    break;
                }
                break;
            default:
                ul.g((String) this.b);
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
                textPaint.setColor(svb.w0(svb.vj, (nvb) obj));
                break;
            case 8:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 9:
                int min = Math.min(textPaint.getAlpha(), (textPaint.getColor() >> 24) & yt7.d4);
                if (!(((URLSpan) obj) instanceof cgc)) {
                    textPaint.setUnderlineText(true);
                }
                textPaint.setColor(svb.x0(null, svb.k5, false));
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
