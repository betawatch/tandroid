// default package

import android.content.Context;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class p22 extends i4g {
    public final /* synthetic */ byte x;
    public final /* synthetic */ qb9 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p22(rq0 rq0Var, Context context) {
        super(context, 1);
        this.x = (byte) 0;
        this.y = rq0Var;
    }

    @Override // i4g
    public final void a(int i, Object obj) {
        byte b = this.x;
        qb9 qb9Var = this.y;
        switch (b) {
            case 0:
                au2 au2Var = ((q22) ((rq0) qb9Var).f).R;
                if (au2Var != null) {
                    au2Var.accept(obj);
                    break;
                }
                break;
            case 1:
                ((WallpapersListActivity) ((qma) qb9Var).e).N0(this, obj, i);
                break;
            default:
                ((i5g) qb9Var).I.presentFragment(new kxe(obj, null, true));
                break;
        }
    }

    @Override // i4g
    public final boolean b(Object obj, int i) {
        switch (this.x) {
            case 1:
                return ((WallpapersListActivity) ((qma) this.y).e).O0(this, obj, i);
            default:
                return super.b(obj, i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p22(qb9 qb9Var, Context context, byte b) {
        super(context, 5);
        this.x = b;
        this.y = qb9Var;
    }
}
