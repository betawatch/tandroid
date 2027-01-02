// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
        w31 b;
        switch (this.a) {
            case 0:
                s1 s1Var = (s1) this.c;
                s1Var.d((ClickableSpan) this.b, s1Var.a, 0.0f);
                break;
            case 1:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (d41.a((sf1) this.c)) {
                        d41.j((sf1) this.c).j();
                        break;
                    }
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
                break;
            case 2:
                i4h.u(((qf1) this.c).getContext(), "https://fragment.com/username/" + ((String) this.b));
                break;
            case 3:
                pl1 pl1Var = (pl1) this.c;
                if (pl1Var.o0 != null) {
                    pl1Var.X((CharacterStyle) this.b);
                    break;
                }
                break;
            case 4:
                i4h.u(((i92) this.c).getContext(), "https://fragment.com/username/" + ((String) this.b));
                break;
            case 5:
                CharacterStyle characterStyle = (CharacterStyle) this.b;
                if (!(characterStyle instanceof ra2)) {
                    nb2 nb2Var = ((sa2) this.c).a;
                    gb2 gb2Var = nb2Var.Eb;
                    if (gb2Var != null) {
                        gb2Var.d0(nb2Var, characterStyle, false);
                        break;
                    }
                } else {
                    ((ra2) characterStyle).onClick(view);
                    break;
                }
                break;
            case 6:
                ((mu2) this.c).run();
                break;
            case 7:
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                d41 b0 = d41.b0(((qp8) this.c).d);
                String M0 = md6.M0(2131748557, null);
                ave resourceProvider = ((qp8) this.c).d.getResourceProvider();
                b0.getClass();
                if (pm.H3()) {
                    e31 e31Var = new e31(b0.X(), resourceProvider);
                    e31Var.g(R.raw.voip_invite, 36, 36, "Wibe", "Circle");
                    e31Var.b.setText(M0);
                    b = b0.b(e31Var, 1500);
                } else {
                    b = new v21();
                }
                b.j();
                break;
            case 8:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (d41.a((yxe) this.c)) {
                        d41.j((yxe) this.c).j();
                        break;
                    }
                } catch (Exception e2) {
                    xc4.g(e2, true);
                    return;
                }
                break;
            default:
                pm.g((String) this.b);
                ((Runnable) this.c).run();
                break;
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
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
                textPaint.setColor(eve.u0(eve.pj, (ave) this.b));
                break;
            case 8:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 9:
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
