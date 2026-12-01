// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class l44 extends vec {
    public final /* synthetic */ byte n3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l44(Context context, int i, int i2, boolean z, ohc ohcVar, thc thcVar, uhc uhcVar, atb atbVar, int i3, int i4) {
        super(context, i, i2, z, ohcVar, thcVar, uhcVar, atbVar, i3, i4);
        this.n3 = (byte) 9;
    }

    @Override // ub9
    public final boolean A1(View view) {
        switch (this.n3) {
            case 9:
                if (view instanceof q7c) {
                    q7c q7cVar = (q7c) view;
                    if (q7cVar.K > 0.0f || q7cVar.N.d()) {
                        return false;
                    }
                }
                return true;
            default:
                return super.A1(view);
        }
    }

    @Override // ub9
    public final Integer a1(int i) {
        switch (this.n3) {
            case 0:
                hdc G = this.g3.G(i);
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

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.View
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
    public /* synthetic */ l44(Context context, int i, int i2, boolean z, ohc ohcVar, thc thcVar, uhc uhcVar, atb atbVar, byte b) {
        super(context, i, i2, z, ohcVar, thcVar, uhcVar, atbVar);
        this.n3 = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l44(e eVar, ohc ohcVar, thc thcVar, uhc uhcVar, byte b) {
        super(eVar, ohcVar, thcVar, uhcVar);
        this.n3 = b;
    }
}
