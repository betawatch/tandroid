// default package

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class jdc extends URLSpan {
    public final wrb a;

    public jdc(String str, wrb wrbVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = wrbVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        y01.r(view.getContext(), Uri.parse(getURL()), true, true);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        wrb wrbVar = this.a;
        if (wrbVar != null) {
            wrbVar.a(textPaint);
        }
        textPaint.setUnderlineText(true);
    }
}
