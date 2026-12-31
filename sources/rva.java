// default package

import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class rva implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TextView b;
    public final /* synthetic */ Object c;

    public /* synthetic */ rva(TextView textView, Object obj, byte b) {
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
                    pm.h3(new jua((Object) textView, (Object) charSequence, (byte) 6));
                    break;
                }
                break;
            default:
                aa6 aa6Var = (aa6) textView;
                g61 g61Var = (g61) obj;
                if (aa6Var.getLayout() != null && aa6Var.getLayout().getLineCount() > 0) {
                    g61Var.setTranslationX(Math.min(0.0f, ((aa6Var.getLayout().getLineRight(0) + (aa6Var.getPaddingLeft() + aa6Var.getLeft())) + pm.M(6.0f)) - g61Var.getLeft()));
                    break;
                }
                break;
        }
    }
}
