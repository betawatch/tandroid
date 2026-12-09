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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
                    if (m41.a((gg1) this.c)) {
                        m41.j((gg1) this.c).j();
                        break;
                    }
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
                break;
            case 2:
                v11.u(((eg1) this.c).getContext(), "https://fragment.com/username/" + ((String) this.b));
                break;
            case 3:
                pm1 pm1Var = (pm1) this.c;
                if (pm1Var.f1 != null) {
                    pm1Var.c0((CharacterStyle) this.b);
                    break;
                }
                break;
            case 4:
                v11.u(((nb2) this.c).getContext(), "https://fragment.com/username/" + ((String) this.b));
                break;
            case 5:
                CharacterStyle characterStyle = (CharacterStyle) this.b;
                if (!(characterStyle instanceof bd2)) {
                    vd2 vd2Var = ((cd2) this.c).a;
                    pd2 pd2Var = vd2Var.hb;
                    if (pd2Var != null) {
                        pd2Var.L(vd2Var, characterStyle, false);
                        break;
                    }
                } else {
                    ((bd2) characterStyle).onClick(view);
                    break;
                }
                break;
            case 6:
                ((ix2) this.c).run();
                break;
            case 7:
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                m41 b0 = m41.b0(((pv8) this.c).d);
                String M0 = kh6.M0(2131748656, null);
                iwb resourceProvider = ((pv8) this.c).d.getResourceProvider();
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
                    if (m41.a((mzb) this.c)) {
                        m41.j((mzb) this.c).j();
                        break;
                    }
                } catch (Exception e2) {
                    mf4.g(e2, true);
                    return;
                }
                break;
            case 9:
                URLSpan uRLSpan = (URLSpan) this.b;
                dcc dccVar = (dcc) this.c;
                hlc hlcVar = dccVar.J1;
                if (hlcVar == null) {
                    e eVar = dccVar.I1;
                    if (eVar != null) {
                        dk.n0(eVar, uRLSpan.getURL(), false, false);
                        break;
                    }
                } else if (((Boolean) hlcVar.a(uRLSpan)).booleanValue()) {
                    dccVar.dismiss();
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
                textPaint.setColor(nwb.w0(nwb.vj, (iwb) obj));
                break;
            case 8:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 9:
                int min = Math.min(textPaint.getAlpha(), (textPaint.getColor() >> 24) & dv7.d4);
                if (!(((URLSpan) obj) instanceof wgc)) {
                    textPaint.setUnderlineText(true);
                }
                textPaint.setColor(nwb.x0(null, nwb.k5, false));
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
