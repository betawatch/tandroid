// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class lca implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qca b;

    public /* synthetic */ lca(qca qcaVar, byte b) {
        this.a = b;
        this.b = qcaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        qca qcaVar = this.b;
        switch (b) {
            case 0:
                qcaVar.Y1.clear();
                qcaVar.S1.d.b(true);
                qcaVar.e1(true, false);
                break;
            default:
                qcaVar.Z0(false);
                break;
        }
    }
}
