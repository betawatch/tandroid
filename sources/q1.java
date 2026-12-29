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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
        o41 b;
        switch (this.a) {
            case 0:
                s1 s1Var = (s1) this.c;
                s1Var.d((ClickableSpan) this.b, s1Var.a, 0.0f);
                break;
            case 1:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (v41.a((ng1) this.c)) {
                        v41.j((ng1) this.c).j();
                        break;
                    }
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
                break;
            case 2:
                f21.u(((lg1) this.c).getContext(), "https://fragment.com/username/" + ((String) this.b));
                break;
            case 3:
                pm1 pm1Var = (pm1) this.c;
                if (pm1Var.o0 != null) {
                    pm1Var.b0((CharacterStyle) this.b);
                    break;
                }
                break;
            case 4:
                f21.u(((jb2) this.c).getContext(), "https://fragment.com/username/" + ((String) this.b));
                break;
            case 5:
                CharacterStyle characterStyle = (CharacterStyle) this.b;
                if (!(characterStyle instanceof tc2)) {
                    pd2 pd2Var = ((uc2) this.c).a;
                    id2 id2Var = pd2Var.Eb;
                    if (id2Var != null) {
                        id2Var.K(pd2Var, characterStyle, false);
                        break;
                    }
                } else {
                    ((tc2) characterStyle).onClick(view);
                    break;
                }
                break;
            case 6:
                ((zw2) this.c).run();
                break;
            case 7:
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                v41 b0 = v41.b0(((sx8) this.c).d);
                String M0 = fj6.M0(2131748557, null);
                ule resourceProvider = ((sx8) this.c).d.getResourceProvider();
                b0.getClass();
                if (nm.H3()) {
                    v31 v31Var = new v31(b0.X(), resourceProvider);
                    v31Var.g(R.raw.voip_invite, 36, 36, "Wibe", "Circle");
                    v31Var.b.setText(M0);
                    b = b0.b(v31Var, 1500);
                } else {
                    b = new m31();
                }
                b.j();
                break;
            case 8:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (v41.a((yoe) this.c)) {
                        v41.j((yoe) this.c).j();
                        break;
                    }
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    return;
                }
                break;
            default:
                nm.g((String) this.b);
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
                textPaint.setColor(yle.u0(yle.pj, (ule) this.b));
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
