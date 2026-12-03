// default package

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
            k11.u(view.getContext(), url);
        } else {
            k11.r(view.getContext(), Uri.parse("https://t.me/".concat(url.substring(1))), true, true);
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
