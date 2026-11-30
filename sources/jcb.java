// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jcb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ocb b;

    public /* synthetic */ jcb(ocb ocbVar, byte b) {
        this.a = b;
        this.b = ocbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ocb ocbVar = this.b;
        switch (b) {
            case 0:
                ocbVar.a1();
                break;
            default:
                ocbVar.d1();
                break;
        }
    }
}
