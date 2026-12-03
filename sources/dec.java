// default package

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class dec extends URLSpan {
    public final osb a;

    public dec(String str, osb osbVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = osbVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        k11.r(view.getContext(), Uri.parse(getURL()), true, true);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        osb osbVar = this.a;
        if (osbVar != null) {
            osbVar.a(textPaint);
        }
        textPaint.setUnderlineText(true);
    }
}
