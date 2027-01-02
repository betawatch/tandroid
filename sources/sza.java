// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class sza extends gza {
    public jp1 H;
    public final int w;
    public final int x;
    public int y;

    public sza(Context context, int i, int i2, fh0 fh0Var, int i3) {
        super(context, i2, fh0Var, null);
        this.w = i;
        this.x = i3;
    }

    @Override // gza
    public final void b(hza hzaVar) {
        int i;
        if (hzaVar == null || (i = this.y) < 0) {
            return;
        }
        hzaVar.a(this.w, this.x, i, this.H);
    }
}
