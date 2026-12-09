// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class p54 extends gic {
    public final /* synthetic */ byte o3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p54(Context context, int i, int i2, boolean z, zkc zkcVar, elc elcVar, flc flcVar, iwb iwbVar, int i3, int i4) {
        super(context, i, i2, z, zkcVar, elcVar, flcVar, iwbVar, i3, i4);
        this.o3 = (byte) 4;
    }

    @Override // hf9
    public final boolean B1(View view) {
        switch (this.o3) {
            case 4:
                if (view instanceof xac) {
                    xac xacVar = (xac) view;
                    if (xacVar.K > 0.0f || xacVar.N.d()) {
                        return false;
                    }
                }
                return true;
            default:
                return super.B1(view);
        }
    }

    @Override // hf9
    public final Integer b1(int i) {
        switch (this.o3) {
            case 0:
                sgc G = this.h3.G(i);
                if (G != null && G.d == 2) {
                    break;
                } else {
                    break;
                }
                break;
        }
        return super.b1(i);
    }

    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.o3) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (bm.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                break;
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (bm.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                break;
            case 3:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (bm.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p54(Context context, int i, int i2, boolean z, zkc zkcVar, elc elcVar, flc flcVar, iwb iwbVar, byte b) {
        super(context, i, i2, z, zkcVar, elcVar, flcVar, iwbVar);
        this.o3 = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p54(e eVar, zkc zkcVar, elc elcVar, flc flcVar) {
        super(eVar, zkcVar, elcVar, flcVar);
        this.o3 = (byte) 0;
    }
}
