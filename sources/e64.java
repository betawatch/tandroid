// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class e64 extends yjc {
    public final /* synthetic */ byte o3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e64(Context context, int i, int i2, boolean z, smc smcVar, xmc xmcVar, ymc ymcVar, ayb aybVar, int i3, int i4) {
        super(context, i, i2, z, smcVar, xmcVar, ymcVar, aybVar, i3, i4);
        this.o3 = (byte) 4;
    }

    @Override // eg9
    public final boolean B1(View view) {
        switch (this.o3) {
            case 4:
                if (view instanceof tcc) {
                    tcc tccVar = (tcc) view;
                    if (tccVar.K > 0.0f || tccVar.N.d()) {
                        return false;
                    }
                }
                return true;
            default:
                return super.B1(view);
        }
    }

    @Override // eg9
    public final Integer c1(int i) {
        switch (this.o3) {
            case 0:
                iic G = this.h3.G(i);
                if (G != null && G.d == 2) {
                    break;
                } else {
                    break;
                }
                break;
        }
        return super.c1(i);
    }

    @Override // eg9, androidx.recyclerview.widget.RecyclerView, android.view.View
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
    public /* synthetic */ e64(Context context, int i, int i2, boolean z, smc smcVar, xmc xmcVar, ymc ymcVar, ayb aybVar, byte b) {
        super(context, i, i2, z, smcVar, xmcVar, ymcVar, aybVar);
        this.o3 = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e64(e eVar, smc smcVar, xmc xmcVar, ymc ymcVar) {
        super(eVar, smcVar, xmcVar, ymcVar);
        this.o3 = (byte) 0;
    }
}
