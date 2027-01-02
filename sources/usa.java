// default package

import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class usa implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xsa b;

    public /* synthetic */ usa(xsa xsaVar, byte b) {
        this.a = b;
        this.b = xsaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        View.OnClickListener onClickListener;
        byte b = this.a;
        xsa xsaVar = this.b;
        switch (b) {
            case 0:
                CharSequence text = xsaVar.w.getText();
                if (text instanceof Spanned) {
                    ClickableSpan[] clickableSpanArr = (ClickableSpan[]) ((Spanned) text).getSpans(0, text.length(), ClickableSpan.class);
                    if (clickableSpanArr.length > 0) {
                        clickableSpanArr[0].onClick(view);
                        break;
                    }
                }
                break;
            default:
                if (xsaVar.T.getVisibility() == 0 && (onClickListener = xsaVar.e0) != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
        }
    }
}
