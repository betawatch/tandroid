// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class i44 extends scc {
    public final /* synthetic */ byte n3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i44(Context context, int i, int i2, boolean z, kfc kfcVar, pfc pfcVar, qfc qfcVar, wqb wqbVar, int i3, int i4) {
        super(context, i, i2, z, kfcVar, pfcVar, qfcVar, wqbVar, i3, i4);
        this.n3 = (byte) 9;
    }

    @Override // u99
    public final Integer Y0(int i) {
        switch (this.n3) {
            case 0:
                ebc G = this.g3.G(i);
                if (G == null || G.d != 2) {
                    return super.Y0(i);
                }
                return 0;
            case 1:
            default:
                return super.Y0(i);
            case 2:
                return 0;
        }
    }

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.n3) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (hm.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                break;
            case 2:
            default:
                super.onMeasure(i, i2);
                break;
            case 3:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (hm.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                break;
            case 4:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (hm.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                break;
            case 5:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (hm.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                break;
            case 6:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (hm.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                break;
            case 7:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (hm.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                break;
            case 8:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (hm.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                break;
        }
    }

    @Override // u99
    public final boolean w1(View view) {
        switch (this.n3) {
            case 9:
                if (view instanceof m5c) {
                    m5c m5cVar = (m5c) view;
                    if (m5cVar.G > 0.0f || m5cVar.J.d()) {
                        return false;
                    }
                }
                return true;
            default:
                return super.w1(view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i44(Context context, int i, int i2, boolean z, kfc kfcVar, pfc pfcVar, qfc qfcVar, wqb wqbVar, byte b) {
        super(context, i, i2, z, kfcVar, pfcVar, qfcVar, wqbVar);
        this.n3 = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i44(e eVar, kfc kfcVar, pfc pfcVar, qfc qfcVar, byte b) {
        super(eVar, kfcVar, pfcVar, qfcVar);
        this.n3 = b;
    }
}
