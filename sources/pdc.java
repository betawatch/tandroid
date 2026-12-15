// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class pdc extends fg9 {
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

    @Override // fg9
    public final int b() {
        return 2;
    }

    @Override // fg9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return this.e;
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        return i == 0 ? new kf9(new odc(this.c, (byte) 0)) : new kf9(this.d);
    }
}
