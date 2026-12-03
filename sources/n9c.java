// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class n9c extends rc9 {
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

    @Override // rc9
    public final int b() {
        return 2;
    }

    @Override // rc9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return this.e;
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        return i == 0 ? new vb9(new m9c(this.c, (byte) 0)) : new vb9(this.d);
    }
}
