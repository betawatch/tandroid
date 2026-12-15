// default package

import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k4b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p4b b;

    public /* synthetic */ k4b(p4b p4bVar, byte b) {
        this.a = b;
        this.b = p4bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        View.OnClickListener onClickListener;
        byte b = this.a;
        p4b p4bVar = this.b;
        switch (b) {
            case 0:
                CharSequence text = p4bVar.w.getText();
                if (text instanceof Spanned) {
                    ClickableSpan[] clickableSpanArr = (ClickableSpan[]) ((Spanned) text).getSpans(0, text.length(), ClickableSpan.class);
                    if (clickableSpanArr.length > 0) {
                        clickableSpanArr[0].onClick(view);
                        break;
                    }
                }
                break;
            default:
                if (p4bVar.Q.getVisibility() == 0 && (onClickListener = p4bVar.b0) != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
        }
    }
}
