// default package

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class h3f extends URLSpan {
    public final boolean a;
    public final she b;
    public TLObject c;
    public String d;

    public h3f(String str, she sheVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = false;
        this.b = sheVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(View view) {
        String url = getURL();
        if (!url.startsWith("@")) {
            e21.u(view.getContext(), url);
        } else {
            e21.r(view.getContext(), Uri.parse("https://t.me/".concat(url.substring(1))), true, true);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        int i = textPaint.linkColor;
        int color = textPaint.getColor();
        super.updateDrawState(textPaint);
        she sheVar = this.b;
        if (sheVar != null) {
            sheVar.a(textPaint);
        }
        textPaint.setUnderlineText(i == color && !this.a);
    }

    public h3f(String str, int i) {
        this(str, (she) null);
        this.a = true;
    }

    public h3f(String str) {
        this(str, (she) null);
    }
}
