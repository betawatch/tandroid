// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class naf extends ClickableSpan {
    public static final /* synthetic */ int c = 0;
    public final CharacterStyle a;
    public final /* synthetic */ paf b;

    public naf(paf pafVar, CharacterStyle characterStyle) {
        this.b = pafVar;
        this.a = characterStyle;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        String url;
        CharacterStyle characterStyle = this.a;
        boolean z = characterStyle instanceof dff;
        paf pafVar = this.b;
        if (z) {
            pafVar.B0((dff) characterStyle);
            return;
        }
        if (pafVar.L1 == null || (!(characterStyle instanceof tq4) && ((url = ((URLSpan) characterStyle).getURL()) == null || !(url.startsWith("tel:") || url.startsWith("card:") || url.startsWith("tonaddress:"))))) {
            pafVar.K0((URLSpan) characterStyle, view);
            return;
        }
        faf fafVar = pafVar.V1;
        if (fafVar == null) {
            e eVar = pafVar.L1;
            fafVar = new faf(pafVar, eVar, eVar.getResourceProvider(), new i9b(pafVar, (byte) 16));
            pafVar.V1 = fafVar;
        }
        fafVar.z(pafVar.y1, pafVar.X1, pafVar.Y1, characterStyle);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        CharacterStyle characterStyle = this.a;
        if (characterStyle instanceof dff) {
            return;
        }
        int min = Math.min(textPaint.getAlpha(), (textPaint.getColor() >> 24) & ws7.d4);
        characterStyle.updateDrawState(textPaint);
        textPaint.setUnderlineText(false);
        textPaint.setColor(ave.u0(ave.Rc, this.b.K0));
        textPaint.setAlpha(min);
    }
}
