// default package

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class pce extends URLSpan {
    public final boolean a;
    public final gqd b;
    public TLObject c;
    public String d;

    public pce(String str, gqd gqdVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = false;
        this.b = gqdVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(View view) {
        String url = getURL();
        if (!url.startsWith("@")) {
            g31.u(view.getContext(), url);
        } else {
            g31.r(view.getContext(), Uri.parse("https://t.me/".concat(url.substring(1))), true, true);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        int i = textPaint.linkColor;
        int color = textPaint.getColor();
        super.updateDrawState(textPaint);
        gqd gqdVar = this.b;
        if (gqdVar != null) {
            gqdVar.a(textPaint);
        }
        textPaint.setUnderlineText(i == color && !this.a);
    }

    public pce(String str, int i) {
        this(str, (gqd) null);
        this.a = true;
    }

    public pce(String str) {
        this(str, (gqd) null);
    }
}
