// default package

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class iic extends URLSpan {
    public final vwb a;

    public iic(String str, vwb vwbVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = vwbVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        v11.r(view.getContext(), Uri.parse(getURL()), true, true);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        vwb vwbVar = this.a;
        if (vwbVar != null) {
            vwbVar.a(textPaint);
        }
        textPaint.setUnderlineText(true);
    }
}
