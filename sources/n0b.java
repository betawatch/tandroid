// default package

import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class n0b implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TextView b;
    public final /* synthetic */ Object c;

    public /* synthetic */ n0b(TextView textView, Object obj, byte b) {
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
                    am.f3(new zpa((Object) textView, (Object) charSequence, (byte) 10));
                    break;
                }
                break;
            default:
                hc6 hc6Var = (hc6) textView;
                h61 h61Var = (h61) obj;
                if (hc6Var.getLayout() != null && hc6Var.getLayout().getLineCount() > 0) {
                    h61Var.setTranslationX(Math.min(0.0f, ((hc6Var.getLayout().getLineRight(0) + (hc6Var.getPaddingLeft() + hc6Var.getLeft())) + am.M(6.0f)) - h61Var.getLeft()));
                    break;
                }
                break;
        }
    }
}
