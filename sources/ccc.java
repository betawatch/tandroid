// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ccc extends mf9 {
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

    @Override // mf9
    public final int b() {
        return 2;
    }

    @Override // mf9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return this.e;
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        return i == 0 ? new re9(new bcc(this.c, (byte) 0)) : new re9(this.d);
    }
}
