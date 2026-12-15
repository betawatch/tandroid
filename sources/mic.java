// default package

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class mic extends URLSpan {
    public final boolean a;
    public final xwb b;
    public TLObject c;
    public String d;

    public mic(String str, xwb xwbVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = false;
        this.b = xwbVar;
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
        xwb xwbVar = this.b;
        if (xwbVar != null) {
            xwbVar.a(textPaint);
        }
        textPaint.setUnderlineText(i == color && !this.a);
    }

    public mic(String str, int i) {
        this(str, (xwb) null);
        this.a = true;
    }

    public mic(String str) {
        this(str, (xwb) null);
    }
}
