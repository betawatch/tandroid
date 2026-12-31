// default package

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class eff extends URLSpan {
    public final boolean a;
    public final qte b;
    public TLObject c;
    public String d;

    public eff(String str, qte qteVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = false;
        this.b = qteVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(View view) {
        String url = getURL();
        if (!url.startsWith("@")) {
            j4h.u(view.getContext(), url);
        } else {
            j4h.r(view.getContext(), Uri.parse("https://t.me/".concat(url.substring(1))), true, true);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        int i = textPaint.linkColor;
        int color = textPaint.getColor();
        super.updateDrawState(textPaint);
        qte qteVar = this.b;
        if (qteVar != null) {
            qteVar.a(textPaint);
        }
        textPaint.setUnderlineText(i == color && !this.a);
    }

    public eff(String str, int i) {
        this(str, (qte) null);
        this.a = true;
    }

    public eff(String str) {
        this(str, (qte) null);
    }
}
