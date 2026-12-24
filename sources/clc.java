// default package

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class clc extends URLSpan {
    public final boolean a;
    public final gzb b;
    public TLObject c;
    public String d;

    public clc(String str, gzb gzbVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = false;
        this.b = gzbVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(View view) {
        String url = getURL();
        if (!url.startsWith("@")) {
            s11.u(view.getContext(), url);
        } else {
            s11.r(view.getContext(), Uri.parse("https://t.me/".concat(url.substring(1))), true, true);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        int i = textPaint.linkColor;
        int color = textPaint.getColor();
        super.updateDrawState(textPaint);
        gzb gzbVar = this.b;
        if (gzbVar != null) {
            gzbVar.a(textPaint);
        }
        textPaint.setUnderlineText(i == color && !this.a);
    }

    public clc(String str, int i) {
        this(str, (gzb) null);
        this.a = true;
    }

    public clc(String str) {
        this(str, (gzb) null);
    }
}
