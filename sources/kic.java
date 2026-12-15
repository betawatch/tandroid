// default package

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public class kic extends URLSpan {
    public final boolean a;
    public final vwb b;
    public TLObject c;
    public String d;

    public kic(String str, vwb vwbVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = false;
        this.b = vwbVar;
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
        vwb vwbVar = this.b;
        if (vwbVar != null) {
            vwbVar.a(textPaint);
        }
        textPaint.setUnderlineText(i == color && !this.a);
    }

    public kic(String str, int i) {
        this(str, (vwb) null);
        this.a = true;
    }

    public kic(String str) {
        this(str, (vwb) null);
    }
}
