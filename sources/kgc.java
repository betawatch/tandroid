// default package

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class kgc extends URLSpan {
    public final boolean a;
    public final bvb b;
    public TLObject c;
    public String d;

    public kgc(String str, bvb bvbVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = false;
        this.b = bvbVar;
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
        bvb bvbVar = this.b;
        if (bvbVar != null) {
            bvbVar.a(textPaint);
        }
        textPaint.setUnderlineText(i == color && !this.a);
    }

    public kgc(String str, int i) {
        this(str, (bvb) null);
        this.a = true;
    }

    public kgc(String str) {
        this(str, (bvb) null);
    }
}
