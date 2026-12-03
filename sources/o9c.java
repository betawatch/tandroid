// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class o9c extends sc9 {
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

    @Override // sc9
    public final int b() {
        return 2;
    }

    @Override // sc9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return this.e;
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        return i == 0 ? new wb9(new n9c(this.c, (byte) 0)) : new wb9(this.d);
    }
}
