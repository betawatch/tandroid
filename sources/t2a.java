// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class t2a extends a89 implements u3b {
    public final /* synthetic */ i3a i3;
    public final /* synthetic */ i3a j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2a(i3a i3aVar, Context context, e53 e53Var) {
        super(context, e53Var);
        this.j3 = i3aVar;
        this.i3 = i3aVar;
    }

    @Override // u3b
    public final void a(int[] iArr) {
        iArr[0] = pm.M(this.i3.e);
        iArr[1] = getMeasuredHeight();
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        this.j3.n = View.MeasureSpec.getSize(i2);
        super.onMeasure(i, i2);
    }
}
