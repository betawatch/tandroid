// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class au0 extends uwa {
    public final /* synthetic */ byte a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ au0(Context context, lr5 lr5Var, byte b) {
        super(context, lr5Var);
        this.a0 = b;
    }

    @Override // uwa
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

    @Override // uwa
    public final boolean I() {
        switch (this.a0) {
            case 0:
                return false;
            default:
                return super.I();
        }
    }

    @Override // uwa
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
