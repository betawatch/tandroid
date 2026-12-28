// default package

import android.content.Context;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class s32 extends usf {
    public final /* synthetic */ byte x;
    public final /* synthetic */ jf9 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s32(zq0 zq0Var, Context context) {
        super(context, 1);
        this.x = (byte) 0;
        this.y = zq0Var;
    }

    @Override // usf
    public final void a(int i, Object obj) {
        byte b = this.x;
        jf9 jf9Var = this.y;
        switch (b) {
            case 0:
                ov2 ov2Var = ((t32) ((zq0) jf9Var).f).R;
                if (ov2Var != null) {
                    ov2Var.accept(obj);
                    break;
                }
                break;
            case 1:
                ((WallpapersListActivity) ((stf) jf9Var).e).N0(this, obj, i);
                break;
            default:
                ((ttf) jf9Var).I.presentFragment(new ple(obj, null, true));
                break;
        }
    }

    @Override // usf
    public final boolean b(Object obj, int i) {
        switch (this.x) {
            case 1:
                return ((WallpapersListActivity) ((stf) this.y).e).O0(this, obj, i);
            default:
                return super.b(obj, i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s32(jf9 jf9Var, Context context, byte b) {
        super(context, 5);
        this.x = b;
        this.y = jf9Var;
    }
}
