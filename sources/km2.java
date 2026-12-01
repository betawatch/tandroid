// default package

import android.view.KeyEvent;
import android.view.TextureView;
import org.telegram.SQLite.SQLitePreparedStatement;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class km2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ km2(Object obj, int i, int i2, int i3, byte b) {
        this.a = b;
        this.e = obj;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        int i2 = this.c;
        int i3 = this.b;
        Object obj = this.e;
        switch (b) {
            case 0:
                mm2 mm2Var = (mm2) ((lm2) obj).b;
                ddb ddbVar = mm2Var.n;
                if (ddbVar != null) {
                    if (ddbVar.k0 == i3 && ddbVar.l0 == i2 && ddbVar.Q == i) {
                        return;
                    }
                    ddbVar.k0 = i3;
                    ddbVar.l0 = i2;
                    ddbVar.Q = i;
                    TextureView textureView = mm2Var.e;
                    if (textureView != null) {
                        textureView.requestLayout();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                vi7 vi7Var = (vi7) obj;
                SQLitePreparedStatement sQLitePreparedStatement = null;
                try {
                    try {
                        sQLitePreparedStatement = vi7Var.b.executeFast("REPLACE INTO messages_seq VALUES(?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindInteger(1, i3);
                        sQLitePreparedStatement.bindInteger(2, i2);
                        sQLitePreparedStatement.bindInteger(3, i);
                        sQLitePreparedStatement.step();
                    } catch (Exception e) {
                        vi7Var.p(e, true);
                        if (sQLitePreparedStatement == null) {
                            return;
                        }
                    }
                    sQLitePreparedStatement.dispose();
                    return;
                } catch (Throwable th) {
                    if (sQLitePreparedStatement != null) {
                        sQLitePreparedStatement.dispose();
                    }
                    throw th;
                }
            case 2:
                in9 in9Var = (in9) obj;
                KeyEvent.Callback I4 = in9Var.I4(i3);
                if (I4 instanceof frb) {
                    in9Var.v3.a0(i2, i, (frb) I4);
                    return;
                }
                return;
            default:
                ((ym9) obj).b.E4(i3, i2, i);
                return;
        }
    }
}
