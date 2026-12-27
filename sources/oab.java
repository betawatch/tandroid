// default package

import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class oab implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TextView b;
    public final /* synthetic */ Object c;

    public /* synthetic */ oab(TextView textView, Object obj, byte b) {
        this.a = b;
        this.b = textView;
        this.c = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.c;
        TextView textView = this.b;
        switch (b) {
            case 0:
                CharSequence charSequence = (CharSequence) obj;
                if (i3 - i != i7 - i5) {
                    an.h3(new uab(textView, charSequence, b2));
                    break;
                }
                break;
            default:
                nj6 nj6Var = (nj6) textView;
                u71 u71Var = (u71) obj;
                if (nj6Var.getLayout() != null && nj6Var.getLayout().getLineCount() > 0) {
                    u71Var.setTranslationX(Math.min(0.0f, ((nj6Var.getLayout().getLineRight(0) + (nj6Var.getPaddingLeft() + nj6Var.getLeft())) + an.M(6.0f)) - u71Var.getLeft()));
                    break;
                }
                break;
        }
    }
}
