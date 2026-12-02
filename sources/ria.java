// default package

import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ria implements su3 {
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

    @Override // su3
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
