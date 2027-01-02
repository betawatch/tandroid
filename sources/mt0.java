// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class mt0 extends gla {
    public final /* synthetic */ byte a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mt0(Context context, hm5 hm5Var, byte b) {
        super(context, hm5Var);
        this.a0 = b;
    }

    @Override // gla
    public final boolean H() {
        switch (this.a0) {
            case 0:
            case 1:
            case 2:
                return false;
            default:
                return super.H();
        }
    }

    @Override // gla
    public final boolean I() {
        switch (this.a0) {
            case 0:
                return false;
            default:
                return super.I();
        }
    }

    @Override // gla
    public final boolean P() {
        switch (this.a0) {
            case 0:
                return false;
            default:
                return super.P();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a0) {
            case 3:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
                break;
            case 4:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }
}
