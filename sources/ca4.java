// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ca4 extends ptc {
    public final /* synthetic */ byte q3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ca4(Context context, int i, int i2, boolean z, vwc vwcVar, axc axcVar, bxc bxcVar, z6c z6cVar, int i3, int i4) {
        super(context, i, i2, z, vwcVar, axcVar, bxcVar, z6cVar, i3, i4);
        this.q3 = (byte) 4;
    }

    @Override // un9
    public final boolean C1(View view) {
        switch (this.q3) {
            case 4:
                if (view instanceof amc) {
                    amc amcVar = (amc) view;
                    if (amcVar.N > 0.0f || amcVar.Q.d()) {
                        return false;
                    }
                }
                return true;
            default:
                return super.C1(view);
        }
    }

    @Override // un9
    public final Integer d1(int i) {
        switch (this.q3) {
            case 0:
                yrc G = this.j3.G(i);
                if (G != null && G.d == 2) {
                    break;
                } else {
                    break;
                }
                break;
        }
        return super.d1(i);
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.q3) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (cn.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                break;
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (cn.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                break;
            case 3:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (cn.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ca4(Context context, int i, int i2, boolean z, vwc vwcVar, axc axcVar, bxc bxcVar, z6c z6cVar, byte b) {
        super(context, i, i2, z, vwcVar, axcVar, bxcVar, z6cVar);
        this.q3 = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ca4(e eVar, vwc vwcVar, axc axcVar, bxc bxcVar) {
        super(eVar, vwcVar, axcVar, bxcVar);
        this.q3 = (byte) 0;
    }
}
