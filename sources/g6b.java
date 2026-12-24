// default package

import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class g6b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k6b b;

    public /* synthetic */ g6b(k6b k6bVar, byte b) {
        this.a = b;
        this.b = k6bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        View.OnClickListener onClickListener;
        byte b = this.a;
        k6b k6bVar = this.b;
        switch (b) {
            case 0:
                CharSequence text = k6bVar.w.getText();
                if (text instanceof Spanned) {
                    ClickableSpan[] clickableSpanArr = (ClickableSpan[]) ((Spanned) text).getSpans(0, text.length(), ClickableSpan.class);
                    if (clickableSpanArr.length > 0) {
                        clickableSpanArr[0].onClick(view);
                        break;
                    }
                }
                break;
            default:
                if (k6bVar.Q.getVisibility() == 0 && (onClickListener = k6bVar.b0) != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
        }
    }
}
