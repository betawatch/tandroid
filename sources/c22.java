// default package

import android.content.Context;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class c22 extends f4g {
    public final /* synthetic */ byte x;
    public final /* synthetic */ z79 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c22(oq0 oq0Var, Context context) {
        super(context, 1);
        this.x = (byte) 0;
        this.y = oq0Var;
    }

    @Override // f4g
    public final void a(int i, Object obj) {
        byte b = this.x;
        z79 z79Var = this.y;
        switch (b) {
            case 0:
                dt2 dt2Var = ((d22) ((oq0) z79Var).f).R;
                if (dt2Var != null) {
                    dt2Var.accept(obj);
                    break;
                }
                break;
            case 1:
                ((WallpapersListActivity) ((aaa) z79Var).e).N0(this, obj, i);
                break;
            default:
                ((d5g) z79Var).I.presentFragment(new oxe(obj, null, true));
                break;
        }
    }

    @Override // f4g
    public final boolean b(Object obj, int i) {
        switch (this.x) {
            case 1:
                return ((WallpapersListActivity) ((aaa) this.y).e).O0(this, obj, i);
            default:
                return super.b(obj, i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c22(z79 z79Var, Context context, byte b) {
        super(context, 5);
        this.x = b;
        this.y = z79Var;
    }
}
