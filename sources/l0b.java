// default package

import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class l0b implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TextView b;
    public final /* synthetic */ Object c;

    public /* synthetic */ l0b(TextView textView, Object obj, byte b) {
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
                    nm.h3(new mda((Object) textView, (Object) charSequence, (byte) 29));
                    break;
                }
                break;
            default:
                kd6 kd6Var = (kd6) textView;
                r61 r61Var = (r61) obj;
                if (kd6Var.getLayout() != null && kd6Var.getLayout().getLineCount() > 0) {
                    r61Var.setTranslationX(Math.min(0.0f, ((kd6Var.getLayout().getLineRight(0) + (kd6Var.getPaddingLeft() + kd6Var.getLeft())) + nm.M(6.0f)) - r61Var.getLeft()));
                    break;
                }
                break;
        }
    }
}
