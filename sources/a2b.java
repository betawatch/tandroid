// default package

import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a2b implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TextView b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a2b(TextView textView, Object obj, byte b) {
        this.a = b;
        this.b = textView;
        this.c = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        byte b = this.a;
        Object obj = this.c;
        TextView textView = this.b;
        switch (b) {
            case 0:
                CharSequence charSequence = (CharSequence) obj;
                if (i3 - i != i7 - i5) {
                    bm.f3(new bra((Object) textView, (Object) charSequence, (byte) 13));
                    break;
                }
                break;
            default:
                gd6 gd6Var = (gd6) textView;
                k61 k61Var = (k61) obj;
                if (gd6Var.getLayout() != null && gd6Var.getLayout().getLineCount() > 0) {
                    k61Var.setTranslationX(Math.min(0.0f, ((gd6Var.getLayout().getLineRight(0) + (gd6Var.getPaddingLeft() + gd6Var.getLeft())) + bm.M(6.0f)) - k61Var.getLeft()));
                    break;
                }
                break;
        }
    }
}
