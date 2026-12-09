// default package

import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s0b implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TextView b;
    public final /* synthetic */ Object c;

    public /* synthetic */ s0b(TextView textView, Object obj, byte b) {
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
                    bm.f3(new fqa((Object) textView, (Object) charSequence, (byte) 10));
                    break;
                }
                break;
            default:
                ic6 ic6Var = (ic6) textView;
                h61 h61Var = (h61) obj;
                if (ic6Var.getLayout() != null && ic6Var.getLayout().getLineCount() > 0) {
                    h61Var.setTranslationX(Math.min(0.0f, ((ic6Var.getLayout().getLineRight(0) + (ic6Var.getPaddingLeft() + ic6Var.getLeft())) + bm.M(6.0f)) - h61Var.getLeft()));
                    break;
                }
                break;
        }
    }
}
