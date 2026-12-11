// default package

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class igc extends URLSpan {
    public final bvb a;

    public igc(String str, bvb bvbVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = bvbVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        v11.r(view.getContext(), Uri.parse(getURL()), true, true);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        bvb bvbVar = this.a;
        if (bvbVar != null) {
            bvbVar.a(textPaint);
        }
        textPaint.setUnderlineText(true);
    }
}
