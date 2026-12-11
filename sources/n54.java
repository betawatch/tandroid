// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class n54 extends whc {
    public final /* synthetic */ byte o3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n54(Context context, int i, int i2, boolean z, qkc qkcVar, vkc vkcVar, wkc wkcVar, ewb ewbVar, int i3, int i4) {
        super(context, i, i2, z, qkcVar, vkcVar, wkcVar, ewbVar, i3, i4);
        this.o3 = (byte) 4;
    }

    @Override // ye9
    public final boolean B1(View view) {
        switch (this.o3) {
            case 4:
                if (view instanceof rac) {
                    rac racVar = (rac) view;
                    if (racVar.K > 0.0f || racVar.N.d()) {
                        return false;
                    }
                }
                return true;
            default:
                return super.B1(view);
        }
    }

    @Override // ye9
    public final Integer b1(int i) {
        switch (this.o3) {
            case 0:
                ggc G = this.h3.G(i);
                if (G != null && G.d == 2) {
                    break;
                } else {
                    break;
                }
                break;
        }
        return super.b1(i);
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.o3) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (am.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                break;
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (am.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                break;
            case 3:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (am.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n54(Context context, int i, int i2, boolean z, qkc qkcVar, vkc vkcVar, wkc wkcVar, ewb ewbVar, byte b) {
        super(context, i, i2, z, qkcVar, vkcVar, wkcVar, ewbVar);
        this.o3 = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n54(e eVar, qkc qkcVar, vkc vkcVar, wkc wkcVar) {
        super(eVar, qkcVar, vkcVar, wkcVar);
        this.o3 = (byte) 0;
    }
}
