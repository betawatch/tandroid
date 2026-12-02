// default package

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
