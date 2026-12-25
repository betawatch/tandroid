// default package

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class csc extends URLSpan {
    public final boolean a;
    public final v5c b;
    public TLObject c;
    public String d;

    public csc(String str, v5c v5cVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = false;
        this.b = v5cVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(View view) {
        String url = getURL();
        if (!url.startsWith("@")) {
            k31.u(view.getContext(), url);
        } else {
            k31.r(view.getContext(), Uri.parse("https://t.me/".concat(url.substring(1))), true, true);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        int i = textPaint.linkColor;
        int color = textPaint.getColor();
        super.updateDrawState(textPaint);
        v5c v5cVar = this.b;
        if (v5cVar != null) {
            v5cVar.a(textPaint);
        }
        textPaint.setUnderlineText(i == color && !this.a);
    }

    public csc(String str, int i) {
        this(str, (v5c) null);
        this.a = true;
    }

    public csc(String str) {
        this(str, (v5c) null);
    }
}
