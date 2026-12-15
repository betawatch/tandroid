// default package

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public class oic extends URLSpan {
    public final boolean a;
    public final zwb b;
    public TLObject c;
    public String d;

    public oic(String str, zwb zwbVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = false;
        this.b = zwbVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(View view) {
        String url = getURL();
        if (!url.startsWith("@")) {
            v11.u(view.getContext(), url);
        } else {
            v11.r(view.getContext(), Uri.parse("https://t.me/".concat(url.substring(1))), true, true);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        int i = textPaint.linkColor;
        int color = textPaint.getColor();
        super.updateDrawState(textPaint);
        zwb zwbVar = this.b;
        if (zwbVar != null) {
            zwbVar.a(textPaint);
        }
        textPaint.setUnderlineText(i == color && !this.a);
    }

    public oic(String str, int i) {
        this(str, (zwb) null);
        this.a = true;
    }

    public oic(String str) {
        this(str, (zwb) null);
    }
}
