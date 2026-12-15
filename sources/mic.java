// default package

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class mic extends URLSpan {
    public final zwb a;

    public mic(String str, zwb zwbVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = zwbVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        v11.r(view.getContext(), Uri.parse(getURL()), true, true);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        zwb zwbVar = this.a;
        if (zwbVar != null) {
            zwbVar.a(textPaint);
        }
        textPaint.setUnderlineText(true);
    }
}
