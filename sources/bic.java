// default package

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class bic extends URLSpan {
    public final owb a;

    public bic(String str, owb owbVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = owbVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        v11.r(view.getContext(), Uri.parse(getURL()), true, true);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        owb owbVar = this.a;
        if (owbVar != null) {
            owbVar.a(textPaint);
        }
        textPaint.setUnderlineText(true);
    }
}
