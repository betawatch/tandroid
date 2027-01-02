// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class oaf extends ClickableSpan {
    public static final /* synthetic */ int c = 0;
    public final CharacterStyle a;
    public final /* synthetic */ qaf b;

    public oaf(qaf qafVar, CharacterStyle characterStyle) {
        this.b = qafVar;
        this.a = characterStyle;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        String url;
        CharacterStyle characterStyle = this.a;
        boolean z = characterStyle instanceof cff;
        qaf qafVar = this.b;
        if (z) {
            qafVar.C0((cff) characterStyle);
            return;
        }
        if (qafVar.L1 == null || (!(characterStyle instanceof zo4) && ((url = ((URLSpan) characterStyle).getURL()) == null || !(url.startsWith("tel:") || url.startsWith("card:") || url.startsWith("tonaddress:"))))) {
            qafVar.K0((URLSpan) characterStyle, view);
            return;
        }
        gaf gafVar = qafVar.V1;
        if (gafVar == null) {
            e eVar = qafVar.L1;
            gafVar = new gaf(qafVar, eVar, eVar.getResourceProvider(), new d4b(qafVar, (byte) 16));
            qafVar.V1 = gafVar;
        }
        gafVar.O(qafVar.y1, qafVar.X1, qafVar.Y1, characterStyle);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        CharacterStyle characterStyle = this.a;
        if (characterStyle instanceof cff) {
            return;
        }
        int min = Math.min(textPaint.getAlpha(), (textPaint.getColor() >> 24) & jq7.d4);
        characterStyle.updateDrawState(textPaint);
        textPaint.setUnderlineText(false);
        textPaint.setColor(eve.u0(eve.Rc, this.b.K0));
        textPaint.setAlpha(min);
    }
}
