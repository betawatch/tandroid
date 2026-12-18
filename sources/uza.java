// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class uza extends bf2 {
    public final /* synthetic */ byte qe = 1;

    public /* synthetic */ uza(Context context, int i) {
        super(context, i);
    }

    @Override // bf2
    public final int getParentWidth() {
        int i;
        int M;
        switch (this.qe) {
            case 1:
                if (getMeasuredWidth() != 0) {
                    i = getMeasuredWidth();
                    M = cm.M(24.0f);
                } else {
                    i = cm.q.x;
                    M = cm.M(24.0f);
                }
                return i - M;
            default:
                return super.getParentWidth();
        }
    }

    @Override // android.view.View
    public final boolean isPressed() {
        byte b = this.qe;
        return false;
    }

    public /* synthetic */ uza(Context context, int i, boolean z, p97 p97Var, f6c f6cVar) {
        super(context, i, z, p97Var, f6cVar);
    }
}
