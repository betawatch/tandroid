// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class aec extends lg9 {
    public Context c;
    public View d;
    public int e;

    public final void D(View view) {
        if (this.d == view) {
            return;
        }
        this.e++;
        this.d = view;
        g(1);
    }

    @Override // lg9
    public final int b() {
        return 2;
    }

    @Override // lg9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return this.e;
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        return i == 0 ? new qf9(new zdc(this.c, (byte) 0)) : new qf9(this.d);
    }
}
