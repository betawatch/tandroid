// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class n6e extends un9 {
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

    @Override // un9
    public final int b() {
        return 2;
    }

    @Override // un9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return this.e;
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        return i == 0 ? new zm9(new m6e(this.c, (byte) 0)) : new zm9(this.d);
    }
}
