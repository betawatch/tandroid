// default package

import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class obb implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TextView b;
    public final /* synthetic */ Object c;

    public /* synthetic */ obb(TextView textView, Object obj, byte b) {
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
                    an.h3(new jbb((Object) textView, (Object) charSequence, (byte) 3));
                    break;
                }
                break;
            default:
                pj6 pj6Var = (pj6) textView;
                v71 v71Var = (v71) obj;
                if (pj6Var.getLayout() != null && pj6Var.getLayout().getLineCount() > 0) {
                    v71Var.setTranslationX(Math.min(0.0f, ((pj6Var.getLayout().getLineRight(0) + (pj6Var.getPaddingLeft() + pj6Var.getLeft())) + an.M(6.0f)) - v71Var.getLeft()));
                    break;
                }
                break;
        }
    }
}
