// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class pt0 extends cqa {
    public final /* synthetic */ byte a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pt0(Context context, fo5 fo5Var, byte b) {
        super(context, fo5Var);
        this.a0 = b;
    }

    @Override // cqa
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

    @Override // cqa
    public final boolean I() {
        switch (this.a0) {
            case 0:
                return false;
            default:
                return super.I();
        }
    }

    @Override // cqa
    public final boolean Q() {
        switch (this.a0) {
            case 0:
                return false;
            default:
                return super.Q();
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
