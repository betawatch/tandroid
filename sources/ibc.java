// default package

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class ibc extends URLSpan {
    public final boolean a;
    public final spb b;
    public TLObject c;
    public String d;

    public ibc(String str, spb spbVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = false;
        this.b = spbVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(View view) {
        String url = getURL();
        if (!url.startsWith("@")) {
            m11.u(view.getContext(), url);
        } else {
            m11.r(view.getContext(), Uri.parse("https://t.me/".concat(url.substring(1))), true, true);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        int i = textPaint.linkColor;
        int color = textPaint.getColor();
        super.updateDrawState(textPaint);
        spb spbVar = this.b;
        if (spbVar != null) {
            spbVar.a(textPaint);
        }
        textPaint.setUnderlineText(i == color && !this.a);
    }

    public ibc(String str, int i) {
        this(str, (spb) null);
        this.a = true;
    }

    public ibc(String str) {
        this(str, (spb) null);
    }
}
