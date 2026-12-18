// default package

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class brc extends URLSpan {
    public final a5c a;

    public brc(String str, a5c a5cVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = a5cVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        l21.r(view.getContext(), Uri.parse(getURL()), true, true);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        a5c a5cVar = this.a;
        if (a5cVar != null) {
            a5cVar.a(textPaint);
        }
        textPaint.setUnderlineText(true);
    }
}
