// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h6a implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l6a b;

    public /* synthetic */ h6a(l6a l6aVar, byte b) {
        this.a = b;
        this.b = l6aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        l6a l6aVar = this.b;
        switch (b) {
            case 0:
                l6aVar.Z1.clear();
                l6aVar.T1.d.b(true);
                l6aVar.j1(true, false);
                break;
            default:
                l6aVar.e1(false);
                break;
        }
    }
}
