// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class m34 extends hcc {
    public final /* synthetic */ byte n3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m34(Context context, int i, int i2, boolean z, zec zecVar, efc efcVar, ffc ffcVar, kqb kqbVar, int i3, int i4) {
        super(context, i, i2, z, zecVar, efcVar, ffcVar, kqbVar, i3, i4);
        this.n3 = (byte) 9;
    }

    @Override // l99
    public final Integer Z0(int i) {
        switch (this.n3) {
            case 0:
                tac G = this.g3.G(i);
                if (G == null || G.d != 2) {
                    return super.Z0(i);
                }
                return 0;
            case 1:
            default:
                return super.Z0(i);
            case 2:
                return 0;
        }
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.View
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

    @Override // l99
    public final boolean x1(View view) {
        switch (this.n3) {
            case 9:
                if (view instanceof c5c) {
                    c5c c5cVar = (c5c) view;
                    if (c5cVar.G > 0.0f || c5cVar.J.d()) {
                        return false;
                    }
                }
                return true;
            default:
                return super.x1(view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m34(Context context, int i, int i2, boolean z, zec zecVar, efc efcVar, ffc ffcVar, kqb kqbVar, byte b) {
        super(context, i, i2, z, zecVar, efcVar, ffcVar, kqbVar);
        this.n3 = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m34(e eVar, zec zecVar, efc efcVar, ffc ffcVar, byte b) {
        super(eVar, zecVar, efcVar, ffcVar);
        this.n3 = b;
    }
}
