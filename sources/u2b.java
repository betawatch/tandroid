// default package

import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class u2b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y2b b;

    public /* synthetic */ u2b(y2b y2bVar, byte b) {
        this.a = b;
        this.b = y2bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        View.OnClickListener onClickListener;
        byte b = this.a;
        y2b y2bVar = this.b;
        switch (b) {
            case 0:
                CharSequence text = y2bVar.w.getText();
                if (text instanceof Spanned) {
                    ClickableSpan[] clickableSpanArr = (ClickableSpan[]) ((Spanned) text).getSpans(0, text.length(), ClickableSpan.class);
                    if (clickableSpanArr.length > 0) {
                        clickableSpanArr[0].onClick(view);
                        break;
                    }
                }
                break;
            default:
                if (y2bVar.T.getVisibility() == 0 && (onClickListener = y2bVar.e0) != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
        }
    }
}
