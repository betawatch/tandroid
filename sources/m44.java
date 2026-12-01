// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class m44 extends tec {
    public final /* synthetic */ byte n3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m44(Context context, int i, int i2, boolean z, lhc lhcVar, qhc qhcVar, rhc rhcVar, ysb ysbVar, int i3, int i4) {
        super(context, i, i2, z, lhcVar, qhcVar, rhcVar, ysbVar, i3, i4);
        this.n3 = (byte) 9;
    }

    @Override // tb9
    public final boolean A1(View view) {
        switch (this.n3) {
            case 9:
                if (view instanceof o7c) {
                    o7c o7cVar = (o7c) view;
                    if (o7cVar.K > 0.0f || o7cVar.N.d()) {
                        return false;
                    }
                }
                return true;
            default:
                return super.A1(view);
        }
    }

    @Override // tb9
    public final Integer a1(int i) {
        switch (this.n3) {
            case 0:
                fdc G = this.g3.G(i);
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

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.n3) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (gl.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                break;
            case 2:
            default:
                super.onMeasure(i, i2);
                break;
            case 3:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (gl.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                break;
            case 4:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (gl.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                break;
            case 5:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (gl.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                break;
            case 6:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (gl.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                break;
            case 7:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (gl.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                break;
            case 8:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (gl.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m44(Context context, int i, int i2, boolean z, lhc lhcVar, qhc qhcVar, rhc rhcVar, ysb ysbVar, byte b) {
        super(context, i, i2, z, lhcVar, qhcVar, rhcVar, ysbVar);
        this.n3 = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m44(e eVar, lhc lhcVar, qhc qhcVar, rhc rhcVar, byte b) {
        super(eVar, lhcVar, qhcVar, rhcVar);
        this.n3 = b;
    }
}
