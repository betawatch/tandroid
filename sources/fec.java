// default package

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class fec extends URLSpan {
    public final boolean a;
    public final osb b;
    public TLObject c;
    public String d;

    public fec(String str, osb osbVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = false;
        this.b = osbVar;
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
        osb osbVar = this.b;
        if (osbVar != null) {
            osbVar.a(textPaint);
        }
        textPaint.setUnderlineText(i == color && !this.a);
    }

    public fec(String str, int i) {
        this(str, (osb) null);
        this.a = true;
    }

    public fec(String str) {
        this(str, (osb) null);
    }
}
