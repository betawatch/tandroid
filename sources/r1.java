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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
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
        v31 b;
        switch (this.a) {
            case 0:
                t1 t1Var = (t1) this.c;
                t1Var.d((ClickableSpan) this.b, t1Var.a, 0.0f);
                break;
            case 1:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (d41.a((vf1) this.c)) {
                        d41.j((vf1) this.c).j();
                        break;
                    }
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
                break;
            case 2:
                m11.u(((tf1) this.c).getContext(), "https://fragment.com/username/" + ((String) this.b));
                break;
            case 3:
                dm1 dm1Var = (dm1) this.c;
                if (dm1Var.g1 != null) {
                    dm1Var.e0((CharacterStyle) this.b);
                    break;
                }
                break;
            case 4:
                m11.u(((sa2) this.c).getContext(), "https://fragment.com/username/" + ((String) this.b));
                break;
            case 5:
                CharacterStyle characterStyle = (CharacterStyle) this.b;
                if (!(characterStyle instanceof ic2)) {
                    bd2 bd2Var = ((jc2) this.c).a;
                    vc2 vc2Var = bd2Var.fb;
                    if (vc2Var != null) {
                        vc2Var.L(bd2Var, characterStyle, false);
                        break;
                    }
                } else {
                    ((ic2) characterStyle).onClick(view);
                    break;
                }
                break;
            case 6:
                ((hw2) this.c).run();
                break;
            case 7:
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                d41 b0 = d41.b0(((zp8) this.c).d);
                String M0 = nd6.M0(2131748643, null);
                wqb resourceProvider = ((zp8) this.c).d.getResourceProvider();
                b0.getClass();
                if (hm.C3()) {
                    c31 c31Var = new c31(b0.X(), resourceProvider);
                    c31Var.g(R.raw.voip_invite, 36, 36, "Wibe", "Circle");
                    c31Var.b.setText(M0);
                    b = b0.b(c31Var, 1500);
                } else {
                    b = new s21();
                }
                b.j();
                break;
            case 8:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (d41.a((aub) this.c)) {
                        d41.j((aub) this.c).j();
                        break;
                    }
                } catch (Exception e2) {
                    fd4.g(e2, true);
                    return;
                }
                break;
            case 9:
                URLSpan uRLSpan = (URLSpan) this.b;
                s6c s6cVar = (s6c) this.c;
                sfc sfcVar = s6cVar.N1;
                if (sfcVar == null) {
                    e eVar = s6cVar.M1;
                    if (eVar != null) {
                        jk.n0(eVar, uRLSpan.getURL(), false, false);
                        break;
                    }
                } else if (((Boolean) sfcVar.a(uRLSpan)).booleanValue()) {
                    s6cVar.dismiss();
                    break;
                }
                break;
            default:
                hm.g((String) this.b);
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
                textPaint.setColor(brb.v0(brb.xj, (wqb) obj));
                break;
            case 8:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 9:
                int min = Math.min(textPaint.getAlpha(), (textPaint.getColor() >> 24) & op7.d4);
                if (!(((URLSpan) obj) instanceof ibc)) {
                    textPaint.setUnderlineText(true);
                }
                textPaint.setColor(brb.w0(null, brb.k5, false));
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
