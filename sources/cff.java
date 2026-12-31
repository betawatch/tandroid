// default package

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class cff extends URLSpan {
    public final qte a;

    public cff(String str, qte qteVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = qteVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        j4h.r(view.getContext(), Uri.parse(getURL()), true, true);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        qte qteVar = this.a;
        if (qteVar != null) {
            qteVar.a(textPaint);
        }
        textPaint.setUnderlineText(true);
    }
}
