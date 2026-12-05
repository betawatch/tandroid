// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class h54 extends fhc {
    public final /* synthetic */ byte n3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h54(Context context, int i, int i2, boolean z, yjc yjcVar, dkc dkcVar, ekc ekcVar, hvb hvbVar, int i3, int i4) {
        super(context, i, i2, z, yjcVar, dkcVar, ekcVar, hvbVar, i3, i4);
        this.n3 = (byte) 9;
    }

    @Override // td9
    public final boolean A1(View view) {
        switch (this.n3) {
            case 9:
                if (view instanceof x9c) {
                    x9c x9cVar = (x9c) view;
                    if (x9cVar.K > 0.0f || x9cVar.N.d()) {
                        return false;
                    }
                }
                return true;
            default:
                return super.A1(view);
        }
    }

    @Override // td9
    public final Integer a1(int i) {
        switch (this.n3) {
            case 0:
                rfc G = this.g3.G(i);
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

    @Override // td9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.n3) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (pl.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                break;
            case 2:
            default:
                super.onMeasure(i, i2);
                break;
            case 3:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (pl.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                break;
            case 4:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (pl.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                break;
            case 5:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (pl.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                break;
            case 6:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (pl.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                break;
            case 7:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (pl.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                break;
            case 8:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (pl.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h54(Context context, int i, int i2, boolean z, yjc yjcVar, dkc dkcVar, ekc ekcVar, hvb hvbVar, byte b) {
        super(context, i, i2, z, yjcVar, dkcVar, ekcVar, hvbVar);
        this.n3 = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h54(e eVar, yjc yjcVar, dkc dkcVar, ekc ekcVar, byte b) {
        super(eVar, yjcVar, dkcVar, ekcVar);
        this.n3 = b;
    }
}
