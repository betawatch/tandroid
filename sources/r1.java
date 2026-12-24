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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
        b41 b;
        switch (this.a) {
            case 0:
                t1 t1Var = (t1) this.c;
                t1Var.d((ClickableSpan) this.b, t1Var.a, 0.0f);
                break;
            case 1:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (j41.a((fg1) this.c)) {
                        j41.j((fg1) this.c).j();
                        break;
                    }
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
                break;
            case 2:
                s11.u(((dg1) this.c).getContext(), "https://fragment.com/username/" + ((String) this.b));
                break;
            case 3:
                im1 im1Var = (im1) this.c;
                if (im1Var.l0 != null) {
                    im1Var.a0((CharacterStyle) this.b);
                    break;
                }
                break;
            case 4:
                s11.u(((nb2) this.c).getContext(), "https://fragment.com/username/" + ((String) this.b));
                break;
            case 5:
                CharacterStyle characterStyle = (CharacterStyle) this.b;
                if (!(characterStyle instanceof dd2)) {
                    yd2 yd2Var = ((ed2) this.c).a;
                    rd2 rd2Var = yd2Var.kb;
                    if (rd2Var != null) {
                        rd2Var.O(yd2Var, characterStyle, false);
                        break;
                    }
                } else {
                    ((dd2) characterStyle).onClick(view);
                    break;
                }
                break;
            case 6:
                ((qy2) this.c).run();
                break;
            case 7:
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                j41 b0 = j41.b0(((ay8) this.c).d);
                String M0 = wi6.M0(2131748590, null);
                k0c resourceProvider = ((ay8) this.c).d.getResourceProvider();
                b0.getClass();
                if (bm.G3()) {
                    i31 i31Var = new i31(b0.X(), resourceProvider);
                    i31Var.g(R.raw.voip_invite, 36, 36, "Wibe", "Circle");
                    i31Var.b.setText(M0);
                    b = b0.b(i31Var, 1500);
                } else {
                    b = new y21();
                }
                b.j();
                break;
            case 8:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (j41.a((t3c) this.c)) {
                        j41.j((t3c) this.c).j();
                        break;
                    }
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
                break;
            case 9:
                URLSpan uRLSpan = (URLSpan) this.b;
                qgc qgcVar = (qgc) this.c;
                dqc dqcVar = qgcVar.J1;
                if (dqcVar == null) {
                    e eVar = qgcVar.I1;
                    if (eVar != null) {
                        dk.n0(eVar, uRLSpan.getURL(), false, false);
                        break;
                    }
                } else if (((Boolean) dqcVar.a(uRLSpan)).booleanValue()) {
                    qgcVar.dismiss();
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
                textPaint.setColor(p0c.u0(p0c.pj, (k0c) obj));
                break;
            case 8:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 9:
                int min = Math.min(textPaint.getAlpha(), (textPaint.getColor() >> 24) & xw7.d4);
                if (!(((URLSpan) obj) instanceof clc)) {
                    textPaint.setUnderlineText(true);
                }
                textPaint.setColor(p0c.v0(null, p0c.e5, false));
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
