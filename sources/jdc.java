// default package

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
