// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class jha implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aqb b;
    public final /* synthetic */ lha c;

    public /* synthetic */ jha(lha lhaVar, aqb aqbVar, byte b) {
        this.a = b;
        this.c = lhaVar;
        this.b = aqbVar;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        byte b = this.a;
        aqb aqbVar = this.b;
        lha lhaVar = this.c;
        switch (b) {
            case 0:
                lhaVar.z0(aqbVar.country);
                break;
            default:
                lhaVar.z0(aqbVar.country);
                break;
        }
        return true;
    }
}
