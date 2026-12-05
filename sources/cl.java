// default package

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class cl extends ClickableSpan {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public cl(qd[] qdVarArr, Context context, String str) {
        this.a = (byte) 2;
        this.b = qdVarArr;
        this.d = context;
        this.c = str;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                vi0 vi0Var = (vi0) this.b;
                if (vi0Var != null) {
                    vi0Var.run();
                }
                l11.u(a.b, (String) this.c);
                break;
            case 1:
                ((an5) this.b).a((qx) this.c, (atb) this.d);
                break;
            default:
                qd qdVar = ((qd[]) this.b)[0];
                if (qdVar != null) {
                    qdVar.dismiss();
                }
                l11.u((Context) this.d, "https://t.me/" + ((String) this.c));
                break;
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
            case 0:
                textPaint.setColor(lvb.v0(lvb.Xc, (hvb) this.d));
                textPaint.setUnderlineText(false);
                break;
            case 1:
            default:
                super.updateDrawState(textPaint);
                break;
            case 2:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
        }
    }

    public /* synthetic */ cl(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
