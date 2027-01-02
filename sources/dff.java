// default package

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class dff extends URLSpan {
    public final boolean a;
    public final ute b;
    public TLObject c;
    public String d;

    public dff(String str, ute uteVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = false;
        this.b = uteVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(View view) {
        String url = getURL();
        if (!url.startsWith("@")) {
            i4h.u(view.getContext(), url);
        } else {
            i4h.r(view.getContext(), Uri.parse("https://t.me/".concat(url.substring(1))), true, true);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        int i = textPaint.linkColor;
        int color = textPaint.getColor();
        super.updateDrawState(textPaint);
        ute uteVar = this.b;
        if (uteVar != null) {
            uteVar.a(textPaint);
        }
        textPaint.setUnderlineText(i == color && !this.a);
    }

    public dff(String str, int i) {
        this(str, (ute) null);
        this.a = true;
    }

    public dff(String str) {
        this(str, (ute) null);
    }
}
