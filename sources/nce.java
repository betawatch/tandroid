// default package

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class nce extends URLSpan {
    public final gqd a;

    public nce(String str, gqd gqdVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = gqdVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        g31.r(view.getContext(), Uri.parse(getURL()), true, true);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        gqd gqdVar = this.a;
        if (gqdVar != null) {
            gqdVar.a(textPaint);
        }
        textPaint.setUnderlineText(true);
    }
}
