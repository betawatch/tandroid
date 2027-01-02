// default package

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class lra extends ClickableSpan {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ lra(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        byte b = this.a;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((bta) obj).Z1(j);
                break;
            case 1:
                ((bta) obj).Z1(j);
                break;
            default:
                ((ny0[]) obj)[0].dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(ku1.ra(j));
                    break;
                }
                break;
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
            case 0:
                textPaint.setColor(textPaint.linkColor);
                break;
            case 1:
                textPaint.setColor(textPaint.linkColor);
                break;
            default:
                textPaint.setUnderlineText(false);
                break;
        }
    }
}
