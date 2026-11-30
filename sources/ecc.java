// default package

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class ecc extends URLSpan {
    public final boolean a;
    public final pqb b;
    public TLObject c;
    public String d;

    public ecc(String str, pqb pqbVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = false;
        this.b = pqbVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(View view) {
        String url = getURL();
        if (!url.startsWith("@")) {
            n01.u(view.getContext(), url);
        } else {
            n01.r(view.getContext(), Uri.parse("https://t.me/".concat(url.substring(1))), true, true);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        int i = textPaint.linkColor;
        int color = textPaint.getColor();
        super.updateDrawState(textPaint);
        pqb pqbVar = this.b;
        if (pqbVar != null) {
            pqbVar.a(textPaint);
        }
        textPaint.setUnderlineText(i == color && !this.a);
    }

    public ecc(String str, int i) {
        this(str, (pqb) null);
        this.a = true;
    }

    public ecc(String str) {
        this(str, (pqb) null);
    }
}
