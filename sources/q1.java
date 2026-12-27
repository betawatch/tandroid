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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
        p51 b;
        switch (this.a) {
            case 0:
                s1 s1Var = (s1) this.c;
                s1Var.d((ClickableSpan) this.b, s1Var.a, 0.0f);
                break;
            case 1:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (w51.a((th1) this.c)) {
                        w51.j((th1) this.c).j();
                        break;
                    }
                } catch (Exception e) {
                    lk4.g(e, true);
                    return;
                }
                break;
            case 2:
                f31.u(((rh1) this.c).getContext(), "https://fragment.com/username/" + ((String) this.b));
                break;
            case 3:
                yn1 yn1Var = (yn1) this.c;
                if (yn1Var.o0 != null) {
                    yn1Var.Z((CharacterStyle) this.b);
                    break;
                }
                break;
            case 4:
                f31.u(((kd2) this.c).getContext(), "https://fragment.com/username/" + ((String) this.b));
                break;
            case 5:
                CharacterStyle characterStyle = (CharacterStyle) this.b;
                if (!(characterStyle instanceof ze2)) {
                    vf2 vf2Var = ((af2) this.c).a;
                    of2 of2Var = vf2Var.rb;
                    if (of2Var != null) {
                        of2Var.K(vf2Var, characterStyle, false);
                        break;
                    }
                } else {
                    ((ze2) characterStyle).onClick(view);
                    break;
                }
                break;
            case 6:
                ((rz2) this.c).run();
                break;
            case 7:
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                w51 b0 = w51.b0(((m39) this.c).d);
                String M0 = oo6.M0(2131748560, null);
                bqd resourceProvider = ((m39) this.c).d.getResourceProvider();
                b0.getClass();
                if (an.H3()) {
                    w41 w41Var = new w41(b0.X(), resourceProvider);
                    w41Var.g(R.raw.voip_invite, 36, 36, "Wibe", "Circle");
                    w41Var.b.setText(M0);
                    b = b0.b(w41Var, 1500);
                } else {
                    b = new m41();
                }
                b.j();
                break;
            case 8:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (w51.a((jtd) this.c)) {
                        w51.j((jtd) this.c).j();
                        break;
                    }
                } catch (Exception e2) {
                    lk4.g(e2, true);
                    return;
                }
                break;
            case 9:
                URLSpan uRLSpan = (URLSpan) this.b;
                o6e o6eVar = (o6e) this.c;
                fge fgeVar = o6eVar.M1;
                if (fgeVar == null) {
                    e eVar = o6eVar.L1;
                    if (eVar != null) {
                        dl.n0(eVar, uRLSpan.getURL(), false, false);
                        break;
                    }
                } else if (((Boolean) fgeVar.a(uRLSpan)).booleanValue()) {
                    o6eVar.dismiss();
                    break;
                }
                break;
            default:
                an.g((String) this.b);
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
                textPaint.setColor(fqd.u0(fqd.pj, (bqd) obj));
                break;
            case 8:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 9:
                int min = Math.min(textPaint.getAlpha(), (textPaint.getColor() >> 24) & q28.d4);
                if (!(((URLSpan) obj) instanceof dbe)) {
                    textPaint.setUnderlineText(true);
                }
                textPaint.setColor(fqd.v0(null, fqd.e5, false));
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
