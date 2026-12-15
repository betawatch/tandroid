// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class b64 extends pjc {
    public final /* synthetic */ byte o3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b64(Context context, int i, int i2, boolean z, jmc jmcVar, omc omcVar, pmc pmcVar, rxb rxbVar, int i3, int i4) {
        super(context, i, i2, z, jmcVar, omcVar, pmcVar, rxbVar, i3, i4);
        this.o3 = (byte) 4;
    }

    @Override // ag9
    public final boolean B1(View view) {
        switch (this.o3) {
            case 4:
                if (view instanceof kcc) {
                    kcc kccVar = (kcc) view;
                    if (kccVar.K > 0.0f || kccVar.N.d()) {
                        return false;
                    }
                }
                return true;
            default:
                return super.B1(view);
        }
    }

    @Override // ag9
    public final Integer c1(int i) {
        switch (this.o3) {
            case 0:
                zhc G = this.h3.G(i);
                if (G != null && G.d == 2) {
                    break;
                } else {
                    break;
                }
                break;
        }
        return super.c1(i);
    }

    @Override // ag9, androidx.recyclerview.widget.RecyclerView, android.view.View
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
    public /* synthetic */ b64(Context context, int i, int i2, boolean z, jmc jmcVar, omc omcVar, pmc pmcVar, rxb rxbVar, byte b) {
        super(context, i, i2, z, jmcVar, omcVar, pmcVar, rxbVar);
        this.o3 = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b64(e eVar, jmc jmcVar, omc omcVar, pmc pmcVar) {
        super(eVar, jmcVar, omcVar, pmcVar);
        this.o3 = (byte) 0;
    }
}
