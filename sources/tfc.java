// default package

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class tfc extends URLSpan {
    public final cub a;

    public tfc(String str, cub cubVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = cubVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        l11.r(view.getContext(), Uri.parse(getURL()), true, true);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        cub cubVar = this.a;
        if (cubVar != null) {
            cubVar.a(textPaint);
        }
        textPaint.setUnderlineText(true);
    }
}
