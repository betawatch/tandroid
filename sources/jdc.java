// default package

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class jdc extends URLSpan {
    public final boolean a;
    public final urb b;
    public TLObject c;
    public String d;

    public jdc(String str, urb urbVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = false;
        this.b = urbVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(View view) {
        String url = getURL();
        if (!url.startsWith("@")) {
            y01.u(view.getContext(), url);
        } else {
            y01.r(view.getContext(), Uri.parse("https://t.me/".concat(url.substring(1))), true, true);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        int i = textPaint.linkColor;
        int color = textPaint.getColor();
        super.updateDrawState(textPaint);
        urb urbVar = this.b;
        if (urbVar != null) {
            urbVar.a(textPaint);
        }
        textPaint.setUnderlineText(i == color && !this.a);
    }

    public jdc(String str, int i) {
        this(str, (urb) null);
        this.a = true;
    }

    public jdc(String str) {
        this(str, (urb) null);
    }
}
