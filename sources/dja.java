// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class dja implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ isb b;
    public final /* synthetic */ fja c;

    public /* synthetic */ dja(fja fjaVar, isb isbVar, byte b) {
        this.a = b;
        this.c = fjaVar;
        this.b = isbVar;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        byte b = this.a;
        isb isbVar = this.b;
        fja fjaVar = this.c;
        switch (b) {
            case 0:
                fjaVar.z0(isbVar.country);
                break;
            default:
                fjaVar.z0(isbVar.country);
                break;
        }
        return true;
    }
}
