// default package

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class dbe extends URLSpan {
    public final boolean a;
    public final xod b;
    public TLObject c;
    public String d;

    public dbe(String str, xod xodVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = false;
        this.b = xodVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(View view) {
        String url = getURL();
        if (!url.startsWith("@")) {
            f31.u(view.getContext(), url);
        } else {
            f31.r(view.getContext(), Uri.parse("https://t.me/".concat(url.substring(1))), true, true);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        int i = textPaint.linkColor;
        int color = textPaint.getColor();
        super.updateDrawState(textPaint);
        xod xodVar = this.b;
        if (xodVar != null) {
            xodVar.a(textPaint);
        }
        textPaint.setUnderlineText(i == color && !this.a);
    }

    public dbe(String str, int i) {
        this(str, (xod) null);
        this.a = true;
    }

    public dbe(String str) {
        this(str, (xod) null);
    }
}
