// default package

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class cgc extends URLSpan {
    public final boolean a;
    public final jub b;
    public TLObject c;
    public String d;

    public cgc(String str, jub jubVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = false;
        this.b = jubVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(View view) {
        String url = getURL();
        if (!url.startsWith("@")) {
            q11.u(view.getContext(), url);
        } else {
            q11.r(view.getContext(), Uri.parse("https://t.me/".concat(url.substring(1))), true, true);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        int i = textPaint.linkColor;
        int color = textPaint.getColor();
        super.updateDrawState(textPaint);
        jub jubVar = this.b;
        if (jubVar != null) {
            jubVar.a(textPaint);
        }
        textPaint.setUnderlineText(i == color && !this.a);
    }

    public cgc(String str, int i) {
        this(str, (jub) null);
        this.a = true;
    }

    public cgc(String str) {
        this(str, (jub) null);
    }
}
