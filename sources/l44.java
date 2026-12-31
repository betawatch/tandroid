// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class l44 extends pgf {
    public final /* synthetic */ byte q3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l44(Context context, int i, int i2, boolean z, rjf rjfVar, wjf wjfVar, xjf xjfVar, wue wueVar, int i3, int i4) {
        super(context, i, i2, z, rjfVar, wjfVar, xjfVar, wueVar, i3, i4);
        this.q3 = (byte) 5;
    }

    @Override // rb9
    public final boolean C1(View view) {
        switch (this.q3) {
            case 5:
                if (view instanceof b9f) {
                    b9f b9fVar = (b9f) view;
                    if (b9fVar.N > 0.0f || b9fVar.Q.d()) {
                        return false;
                    }
                }
                return true;
            default:
                return super.C1(view);
        }
    }

    @Override // rb9
    public final Integer d1(int i) {
        switch (this.q3) {
            case 0:
                aff G = this.j3.G(i);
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

    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.q3) {
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (pm.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                break;
            case 3:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (pm.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                break;
            case 4:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (pm.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l44(Context context, int i, int i2, boolean z, rjf rjfVar, wjf wjfVar, xjf xjfVar, wue wueVar, byte b) {
        super(context, i, i2, z, rjfVar, wjfVar, xjfVar, wueVar);
        this.q3 = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l44(e eVar, rjf rjfVar, wjf wjfVar, xjf xjfVar) {
        super(eVar, rjfVar, wjfVar, xjfVar);
        this.q3 = (byte) 0;
    }
}
