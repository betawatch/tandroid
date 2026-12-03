// default package

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public class gec extends URLSpan {
    public final boolean a;
    public final psb b;
    public TLObject c;
    public String d;

    public gec(String str, psb psbVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = false;
        this.b = psbVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(View view) {
        String url = getURL();
        if (!url.startsWith("@")) {
            l11.u(view.getContext(), url);
        } else {
            l11.r(view.getContext(), Uri.parse("https://t.me/".concat(url.substring(1))), true, true);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        int i = textPaint.linkColor;
        int color = textPaint.getColor();
        super.updateDrawState(textPaint);
        psb psbVar = this.b;
        if (psbVar != null) {
            psbVar.a(textPaint);
        }
        textPaint.setUnderlineText(i == color && !this.a);
    }

    public gec(String str, int i) {
        this(str, (psb) null);
        this.a = true;
    }

    public gec(String str) {
        this(str, (psb) null);
    }
}
