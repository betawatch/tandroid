// default package

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public class ldc extends URLSpan {
    public final boolean a;
    public final wrb b;
    public TLObject c;
    public String d;

    public ldc(String str, wrb wrbVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = false;
        this.b = wrbVar;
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
        wrb wrbVar = this.b;
        if (wrbVar != null) {
            wrbVar.a(textPaint);
        }
        textPaint.setUnderlineText(i == color && !this.a);
    }

    public ldc(String str, int i) {
        this(str, (wrb) null);
        this.a = true;
    }

    public ldc(String str) {
        this(str, (wrb) null);
    }
}
