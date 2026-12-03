// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class g54 extends pfc {
    public final /* synthetic */ byte n3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g54(Context context, int i, int i2, boolean z, iic iicVar, nic nicVar, oic oicVar, rtb rtbVar, int i3, int i4) {
        super(context, i, i2, z, iicVar, nicVar, oicVar, rtbVar, i3, i4);
        this.n3 = (byte) 9;
    }

    @Override // lc9
    public final boolean B1(View view) {
        switch (this.n3) {
            case 9:
                if (view instanceof i8c) {
                    i8c i8cVar = (i8c) view;
                    if (i8cVar.K > 0.0f || i8cVar.N.d()) {
                        return false;
                    }
                }
                return true;
            default:
                return super.B1(view);
        }
    }

    @Override // lc9
    public final Integer a1(int i) {
        switch (this.n3) {
            case 0:
                bec G = this.g3.G(i);
                if (G == null || G.d != 2) {
                    return super.a1(i);
                }
                return 0;
            case 1:
            default:
                return super.a1(i);
            case 2:
                return 0;
        }
    }

    @Override // lc9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.n3) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (ol.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                break;
            case 2:
            default:
                super.onMeasure(i, i2);
                break;
            case 3:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (ol.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                break;
            case 4:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (ol.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                break;
            case 5:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (ol.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                break;
            case 6:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (ol.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                break;
            case 7:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (ol.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                break;
            case 8:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (ol.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g54(Context context, int i, int i2, boolean z, iic iicVar, nic nicVar, oic oicVar, rtb rtbVar, byte b) {
        super(context, i, i2, z, iicVar, nicVar, oicVar, rtbVar);
        this.n3 = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g54(e eVar, iic iicVar, nic nicVar, oic oicVar, byte b) {
        super(eVar, iicVar, nicVar, oicVar);
        this.n3 = b;
    }
}
