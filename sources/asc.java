// default package

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class asc extends URLSpan {
    public final v5c a;

    public asc(String str, v5c v5cVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = v5cVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        k31.r(view.getContext(), Uri.parse(getURL()), true, true);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        v5c v5cVar = this.a;
        if (v5cVar != null) {
            v5cVar.a(textPaint);
        }
        textPaint.setUnderlineText(true);
    }
}
