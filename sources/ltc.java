// default package

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class ltc extends URLSpan {
    public final boolean a;
    public final c7c b;
    public TLObject c;
    public String d;

    public ltc(String str, c7c c7cVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = false;
        this.b = c7cVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(View view) {
        String url = getURL();
        if (!url.startsWith("@")) {
            m31.u(view.getContext(), url);
        } else {
            m31.r(view.getContext(), Uri.parse("https://t.me/".concat(url.substring(1))), true, true);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        int i = textPaint.linkColor;
        int color = textPaint.getColor();
        super.updateDrawState(textPaint);
        c7c c7cVar = this.b;
        if (c7cVar != null) {
            c7cVar.a(textPaint);
        }
        textPaint.setUnderlineText(i == color && !this.a);
    }

    public ltc(String str, int i) {
        this(str, (c7c) null);
        this.a = true;
    }

    public ltc(String str) {
        this(str, (c7c) null);
    }
}
