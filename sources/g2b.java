// default package

import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class g2b implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TextView b;
    public final /* synthetic */ Object c;

    public /* synthetic */ g2b(TextView textView, Object obj, byte b) {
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
                    nm.h3(new o1b((Object) textView, (Object) charSequence, (byte) 4));
                    break;
                }
                break;
            default:
                od6 od6Var = (od6) textView;
                s61 s61Var = (s61) obj;
                if (od6Var.getLayout() != null && od6Var.getLayout().getLineCount() > 0) {
                    s61Var.setTranslationX(Math.min(0.0f, ((od6Var.getLayout().getLineRight(0) + (od6Var.getPaddingLeft() + od6Var.getLeft())) + nm.M(6.0f)) - s61Var.getLeft()));
                    break;
                }
                break;
        }
    }
}
