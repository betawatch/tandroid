// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class t24 extends ogf {
    public final /* synthetic */ byte q3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t24(Context context, int i, int i2, boolean z, qjf qjfVar, vjf vjfVar, wjf wjfVar, ave aveVar, int i3, int i4) {
        super(context, i, i2, z, qjfVar, vjfVar, wjfVar, aveVar, i3, i4);
        this.q3 = (byte) 5;
    }

    @Override // a89
    public final boolean C1(View view) {
        switch (this.q3) {
            case 5:
                if (view instanceof c9f) {
                    c9f c9fVar = (c9f) view;
                    if (c9fVar.N > 0.0f || c9fVar.Q.d()) {
                        return false;
                    }
                }
                return true;
            default:
                return super.C1(view);
        }
    }

    @Override // a89
    public final Integer d1(int i) {
        switch (this.q3) {
            case 0:
                zef G = this.j3.G(i);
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

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.View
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
    public /* synthetic */ t24(Context context, int i, int i2, boolean z, qjf qjfVar, vjf vjfVar, wjf wjfVar, ave aveVar, byte b) {
        super(context, i, i2, z, qjfVar, vjfVar, wjfVar, aveVar);
        this.q3 = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t24(e eVar, qjf qjfVar, vjf vjfVar, wjf wjfVar) {
        super(eVar, qjfVar, vjfVar, wjfVar);
        this.q3 = (byte) 0;
    }
}
