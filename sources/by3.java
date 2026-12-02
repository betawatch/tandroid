// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class by3 extends ooc {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ cz3 c;

    public by3(cz3 cz3Var, boolean z, Context context) {
        this.c = cz3Var;
        this.a = z;
        this.b = context;
    }

    @Override // ooc
    public final void b(View view, int i, int i2) {
        my3 my3Var = (my3) view;
        if (this.a) {
            i = 1;
        }
        my3Var.a(i);
    }

    @Override // ooc
    public final View d(int i) {
        Context context = this.b;
        cz3 cz3Var = this.c;
        return i == 1 ? new ly3(cz3Var, context) : new ry3(cz3Var, context);
    }

    @Override // ooc
    public final int e() {
        return this.a ? 1 : 3;
    }

    @Override // ooc
    public final int h(int i) {
        return (i == 0 || i == 1) ? 0 : 1;
    }
}
