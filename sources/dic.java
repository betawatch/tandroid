// default package

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class dic extends URLSpan {
    public final boolean a;
    public final owb b;
    public TLObject c;
    public String d;

    public dic(String str, owb owbVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = false;
        this.b = owbVar;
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
        owb owbVar = this.b;
        if (owbVar != null) {
            owbVar.a(textPaint);
        }
        textPaint.setUnderlineText(i == color && !this.a);
    }

    public dic(String str, int i) {
        this(str, (owb) null);
        this.a = true;
    }

    public dic(String str) {
        this(str, (owb) null);
    }
}
