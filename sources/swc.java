// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class swc implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ swc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((twc) obj).b(!r2.E);
                break;
            case 1:
                exc excVar = ((ixc) obj).c;
                excVar.requestFocus();
                hm.E3(excVar);
                break;
            default:
                m0d m0dVar = (m0d) obj;
                m0dVar.a.c(!r3.b(), true);
                m0dVar.c.setEnabled(m0dVar.a.b());
                m0dVar.c.animate().alpha(m0dVar.a.b() ? 1.0f : 0.5f).start();
                break;
        }
    }
}
