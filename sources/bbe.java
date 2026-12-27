// default package

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class bbe extends URLSpan {
    public final xod a;

    public bbe(String str, xod xodVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = xodVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        f31.r(view.getContext(), Uri.parse(getURL()), true, true);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        xod xodVar = this.a;
        if (xodVar != null) {
            xodVar.a(textPaint);
        }
        textPaint.setUnderlineText(true);
    }
}
