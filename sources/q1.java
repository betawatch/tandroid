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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
        u51 b;
        switch (this.a) {
            case 0:
                s1 s1Var = (s1) this.c;
                s1Var.d((ClickableSpan) this.b, s1Var.a, 0.0f);
                break;
            case 1:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (b61.a((yh1) this.c)) {
                        b61.j((yh1) this.c).j();
                        break;
                    }
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
                break;
            case 2:
                k31.u(((wh1) this.c).getContext(), "https://fragment.com/username/" + ((String) this.b));
                break;
            case 3:
                do1 do1Var = (do1) this.c;
                if (do1Var.o0 != null) {
                    do1Var.Z((CharacterStyle) this.b);
                    break;
                }
                break;
            case 4:
                k31.u(((rd2) this.c).getContext(), "https://fragment.com/username/" + ((String) this.b));
                break;
            case 5:
                CharacterStyle characterStyle = (CharacterStyle) this.b;
                if (!(characterStyle instanceof hf2)) {
                    dg2 dg2Var = ((if2) this.c).a;
                    wf2 wf2Var = dg2Var.rb;
                    if (wf2Var != null) {
                        wf2Var.H(dg2Var, characterStyle, false);
                        break;
                    }
                } else {
                    ((hf2) characterStyle).onClick(view);
                    break;
                }
                break;
            case 6:
                ((yz2) this.c).run();
                break;
            case 7:
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                b61 b0 = b61.b0(((r39) this.c).d);
                String M0 = uo6.M0(2131748560, null);
                z6c resourceProvider = ((r39) this.c).d.getResourceProvider();
                b0.getClass();
                if (cn.G3()) {
                    b51 b51Var = new b51(b0.X(), resourceProvider);
                    b51Var.g(R.raw.voip_invite, 36, 36, "Wibe", "Circle");
                    b51Var.b.setText(M0);
                    b = b0.b(b51Var, 1500);
                } else {
                    b = new r41();
                }
                b.j();
                break;
            case 8:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (b61.a((hac) this.c)) {
                        b61.j((hac) this.c).j();
                        break;
                    }
                } catch (Exception e2) {
                    rk4.g(e2, true);
                    return;
                }
                break;
            case 9:
                URLSpan uRLSpan = (URLSpan) this.b;
                onc oncVar = (onc) this.c;
                dxc dxcVar = oncVar.M1;
                if (dxcVar == null) {
                    e eVar = oncVar.L1;
                    if (eVar != null) {
                        el.n0(eVar, uRLSpan.getURL(), false, false);
                        break;
                    }
                } else if (((Boolean) dxcVar.a(uRLSpan)).booleanValue()) {
                    oncVar.dismiss();
                    break;
                }
                break;
            default:
                cn.g((String) this.b);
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
                textPaint.setColor(d7c.u0(d7c.pj, (z6c) obj));
                break;
            case 8:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 9:
                int min = Math.min(textPaint.getAlpha(), (textPaint.getColor() >> 24) & v28.d4);
                if (!(((URLSpan) obj) instanceof csc)) {
                    textPaint.setUnderlineText(true);
                }
                textPaint.setColor(d7c.v0(null, d7c.e5, false));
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
