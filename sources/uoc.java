// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class uoc extends zo9 {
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

    @Override // zo9
    public final int b() {
        return 2;
    }

    @Override // zo9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return this.e;
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        return i == 0 ? new eo9(new toc(this.c, (byte) 0)) : new eo9(this.d);
    }
}
