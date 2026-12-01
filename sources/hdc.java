// default package

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class hdc extends URLSpan {
    public final urb a;

    public hdc(String str, urb urbVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = urbVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        y01.r(view.getContext(), Uri.parse(getURL()), true, true);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        urb urbVar = this.a;
        if (urbVar != null) {
            urbVar.a(textPaint);
        }
        textPaint.setUnderlineText(true);
    }
}
