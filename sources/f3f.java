// default package

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class f3f extends URLSpan {
    public final she a;

    public f3f(String str, she sheVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = sheVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        e21.r(view.getContext(), Uri.parse(getURL()), true, true);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        she sheVar = this.a;
        if (sheVar != null) {
            sheVar.a(textPaint);
        }
        textPaint.setUnderlineText(true);
    }
}
