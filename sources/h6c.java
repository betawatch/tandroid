// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class h6c extends r99 {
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

    @Override // r99
    public final int b() {
        return 2;
    }

    @Override // r99
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return this.e;
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        return i == 0 ? new v89(new g6c(this.c, (byte) 0)) : new v89(this.d);
    }
}
