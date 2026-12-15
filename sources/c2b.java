// default package

import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c2b implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TextView b;
    public final /* synthetic */ Object c;

    public /* synthetic */ c2b(TextView textView, Object obj, byte b) {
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
                    bm.f3(new dra((Object) textView, (Object) charSequence, (byte) 13));
                    break;
                }
                break;
            default:
                id6 id6Var = (id6) textView;
                k61 k61Var = (k61) obj;
                if (id6Var.getLayout() != null && id6Var.getLayout().getLineCount() > 0) {
                    k61Var.setTranslationX(Math.min(0.0f, ((id6Var.getLayout().getLineRight(0) + (id6Var.getPaddingLeft() + id6Var.getLeft())) + bm.M(6.0f)) - k61Var.getLeft()));
                    break;
                }
                break;
        }
    }
}
