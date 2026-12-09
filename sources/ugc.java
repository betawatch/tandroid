// default package

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ugc extends URLSpan {
    public final fvb a;

    public ugc(String str, fvb fvbVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = fvbVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        v11.r(view.getContext(), Uri.parse(getURL()), true, true);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        fvb fvbVar = this.a;
        if (fvbVar != null) {
            fvbVar.a(textPaint);
        }
        textPaint.setUnderlineText(true);
    }
}
