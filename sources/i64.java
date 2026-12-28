// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class i64 extends t4f {
    public final /* synthetic */ byte q3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i64(Context context, int i, int i2, boolean z, w7f w7fVar, b8f b8fVar, c8f c8fVar, wie wieVar, int i3, int i4) {
        super(context, i, i2, z, w7fVar, b8fVar, c8fVar, wieVar, i3, i4);
        this.q3 = (byte) 5;
    }

    @Override // kf9
    public final boolean C1(View view) {
        switch (this.q3) {
            case 5:
                if (view instanceof oxe) {
                    oxe oxeVar = (oxe) view;
                    if (oxeVar.N > 0.0f || oxeVar.Q.d()) {
                        return false;
                    }
                }
                return true;
            default:
                return super.C1(view);
        }
    }

    @Override // kf9
    public final Integer d1(int i) {
        switch (this.q3) {
            case 0:
                d3f G = this.j3.G(i);
                if (G == null || G.d != 2) {
                    return super.d1(i);
                }
                return 0;
            case 1:
                return 0;
            default:
                return super.d1(i);
        }
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.q3) {
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (nm.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                break;
            case 3:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (nm.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                break;
            case 4:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (nm.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i64(Context context, int i, int i2, boolean z, w7f w7fVar, b8f b8fVar, c8f c8fVar, wie wieVar, byte b) {
        super(context, i, i2, z, w7fVar, b8fVar, c8fVar, wieVar);
        this.q3 = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i64(e eVar, w7f w7fVar, b8f b8fVar, c8f c8fVar) {
        super(eVar, w7fVar, b8fVar, c8fVar);
        this.q3 = (byte) 0;
    }
}
