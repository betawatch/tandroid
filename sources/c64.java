// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class c64 extends pmc {
    public final /* synthetic */ byte n3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c64(Context context, int i, int i2, boolean z, vpc vpcVar, aqc aqcVar, bqc bqcVar, k0c k0cVar, int i3, int i4) {
        super(context, i, i2, z, vpcVar, aqcVar, bqcVar, k0cVar, i3, i4);
        this.n3 = (byte) 4;
    }

    @Override // bi9
    public final boolean C1(View view) {
        switch (this.n3) {
            case 4:
                if (view instanceof jfc) {
                    jfc jfcVar = (jfc) view;
                    if (jfcVar.K > 0.0f || jfcVar.N.d()) {
                        return false;
                    }
                }
                return true;
            default:
                return super.C1(view);
        }
    }

    @Override // bi9
    public final Integer d1(int i) {
        switch (this.n3) {
            case 0:
                ykc G = this.g3.G(i);
                if (G != null && G.d == 2) {
                    break;
                } else {
                    break;
                }
                break;
        }
        return super.d1(i);
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.n3) {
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
    public /* synthetic */ c64(Context context, int i, int i2, boolean z, vpc vpcVar, aqc aqcVar, bqc bqcVar, k0c k0cVar, byte b) {
        super(context, i, i2, z, vpcVar, aqcVar, bqcVar, k0cVar);
        this.n3 = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c64(e eVar, vpc vpcVar, aqc aqcVar, bqc bqcVar) {
        super(eVar, vpcVar, aqcVar, bqcVar);
        this.n3 = (byte) 0;
    }
}
