// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class mkb extends uo9 {
    public int i3;
    public final /* synthetic */ llb j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mkb(llb llbVar, Context context) {
        super(context, null);
        this.j3 = llbVar;
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        rkb rkbVar;
        super.onMeasure(i, i2);
        if (this.i3 != getMeasuredHeight() && (rkbVar = this.j3.a0) != null) {
            rkbVar.f();
        }
        this.i3 = getMeasuredHeight();
    }
}
