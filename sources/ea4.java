// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ea4 extends yuc {
    public final /* synthetic */ byte q3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ea4(Context context, int i, int i2, boolean z, dyc dycVar, iyc iycVar, jyc jycVar, h8c h8cVar, int i3, int i4) {
        super(context, i, i2, z, dycVar, iycVar, jycVar, h8cVar, i3, i4);
        this.q3 = (byte) 4;
    }

    @Override // uo9
    public final boolean C1(View view) {
        switch (this.q3) {
            case 4:
                if (view instanceof inc) {
                    inc incVar = (inc) view;
                    if (incVar.N > 0.0f || incVar.Q.d()) {
                        return false;
                    }
                }
                return true;
            default:
                return super.C1(view);
        }
    }

    @Override // uo9
    public final Integer d1(int i) {
        switch (this.q3) {
            case 0:
                htc G = this.j3.G(i);
                if (G != null && G.d == 2) {
                    break;
                } else {
                    break;
                }
                break;
        }
        return super.d1(i);
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.View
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
    public /* synthetic */ ea4(Context context, int i, int i2, boolean z, dyc dycVar, iyc iycVar, jyc jycVar, h8c h8cVar, byte b) {
        super(context, i, i2, z, dycVar, iycVar, jycVar, h8cVar);
        this.q3 = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ea4(e eVar, dyc dycVar, iyc iycVar, jyc jycVar) {
        super(eVar, dycVar, iycVar, jycVar);
        this.q3 = (byte) 0;
    }
}
