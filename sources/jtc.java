// default package

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class jtc extends URLSpan {
    public final c7c a;

    public jtc(String str, c7c c7cVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = c7cVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        m31.r(view.getContext(), Uri.parse(getURL()), true, true);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        c7c c7cVar = this.a;
        if (c7cVar != null) {
            c7cVar.a(textPaint);
        }
        textPaint.setUnderlineText(true);
    }
}
