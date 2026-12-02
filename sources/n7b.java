// default package

import android.content.Context;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class n7b extends z6b {
    public wp1 E;
    public final int w;
    public final int x;
    public int y;

    public n7b(Context context, int i, int i2, lg0 lg0Var, int i3) {
        super(context, i2, lg0Var, null);
        this.w = i;
        this.x = i3;
    }

    @Override // z6b
    public final void b(b7b b7bVar) {
        int i;
        if (b7bVar == null || (i = this.y) < 0) {
            return;
        }
        b7bVar.a(this.w, this.x, i, this.E);
    }
}
