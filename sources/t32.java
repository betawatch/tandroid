// default package

import android.content.Context;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class t32 extends owf {
    public final /* synthetic */ byte x;
    public final /* synthetic */ bh9 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t32(zq0 zq0Var, Context context) {
        super(context, 1);
        this.x = (byte) 0;
        this.y = zq0Var;
    }

    @Override // owf
    public final void a(int i, Object obj) {
        byte b = this.x;
        bh9 bh9Var = this.y;
        switch (b) {
            case 0:
                pv2 pv2Var = ((u32) ((zq0) bh9Var).f).R;
                if (pv2Var != null) {
                    pv2Var.accept(obj);
                    break;
                }
                break;
            case 1:
                ((WallpapersListActivity) ((oxf) bh9Var).e).N0(this, obj, i);
                break;
            default:
                ((pxf) bh9Var).I.presentFragment(new ooe(obj, null, true));
                break;
        }
    }

    @Override // owf
    public final boolean b(Object obj, int i) {
        switch (this.x) {
            case 1:
                return ((WallpapersListActivity) ((oxf) this.y).e).O0(this, obj, i);
            default:
                return super.b(obj, i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t32(bh9 bh9Var, Context context, byte b) {
        super(context, 5);
        this.x = b;
        this.y = bh9Var;
    }
}
