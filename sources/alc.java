// default package

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class alc extends URLSpan {
    public final gzb a;

    public alc(String str, gzb gzbVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = gzbVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        s11.r(view.getContext(), Uri.parse(getURL()), true, true);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        gzb gzbVar = this.a;
        if (gzbVar != null) {
            gzbVar.a(textPaint);
        }
        textPaint.setUnderlineText(true);
    }
}
