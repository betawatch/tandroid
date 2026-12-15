// default package

import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g4b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l4b b;

    public /* synthetic */ g4b(l4b l4bVar, byte b) {
        this.a = b;
        this.b = l4bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        View.OnClickListener onClickListener;
        byte b = this.a;
        l4b l4bVar = this.b;
        switch (b) {
            case 0:
                CharSequence text = l4bVar.w.getText();
                if (text instanceof Spanned) {
                    ClickableSpan[] clickableSpanArr = (ClickableSpan[]) ((Spanned) text).getSpans(0, text.length(), ClickableSpan.class);
                    if (clickableSpanArr.length > 0) {
                        clickableSpanArr[0].onClick(view);
                        break;
                    }
                }
                break;
            default:
                if (l4bVar.Q.getVisibility() == 0 && (onClickListener = l4bVar.b0) != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
        }
    }
}
