// default package

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class drc extends URLSpan {
    public final boolean a;
    public final a5c b;
    public TLObject c;
    public String d;

    public drc(String str, a5c a5cVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = false;
        this.b = a5cVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(View view) {
        String url = getURL();
        if (!url.startsWith("@")) {
            l21.u(view.getContext(), url);
        } else {
            l21.r(view.getContext(), Uri.parse("https://t.me/".concat(url.substring(1))), true, true);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        int i = textPaint.linkColor;
        int color = textPaint.getColor();
        super.updateDrawState(textPaint);
        a5c a5cVar = this.b;
        if (a5cVar != null) {
            a5cVar.a(textPaint);
        }
        textPaint.setUnderlineText(i == color && !this.a);
    }

    public drc(String str, int i) {
        this(str, (a5c) null);
        this.a = true;
    }

    public drc(String str) {
        this(str, (a5c) null);
    }
}
