// default package

import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class si1 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wi1 b;

    public /* synthetic */ si1(wi1 wi1Var, byte b) {
        this.a = b;
        this.b = wi1Var;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        wi1 wi1Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                if (view instanceof wwb) {
                    view.setBackgroundColor(wtb.v0(wtb.i5, wi1Var.b));
                    break;
                }
                break;
            default:
                if (view instanceof wwb) {
                    wwb wwbVar = (wwb) view;
                    wwbVar.setFallbackWallpaper(wwbVar.H.a.b ? null : wi1Var.w);
                    break;
                }
                break;
        }
    }
}
