// default package

import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ria implements tu3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ as7 c;
    public final /* synthetic */ View d;

    public /* synthetic */ ria(as7 as7Var, View view, int[] iArr, byte b) {
        this.a = b;
        this.c = as7Var;
        this.d = view;
        this.b = iArr;
    }

    @Override // tu3
    public final void a(nva nvaVar, float f, float f2) {
        byte b = this.a;
        int[] iArr = this.b;
        View view = this.d;
        as7 as7Var = this.c;
        switch (b) {
            case 0:
                ((zja) as7Var).F0((cka) view, iArr, f / 1000.0f);
                break;
            default:
                ((hja) as7Var).d.F0(view, iArr, f / 1000.0f);
                break;
        }
    }
}
