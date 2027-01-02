// default package

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class bff extends URLSpan {
    public final ute a;

    public bff(String str, ute uteVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = uteVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        i4h.r(view.getContext(), Uri.parse(getURL()), true, true);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        ute uteVar = this.a;
        if (uteVar != null) {
            uteVar.a(textPaint);
        }
        textPaint.setUnderlineText(true);
    }
}
