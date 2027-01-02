// default package

import android.view.KeyEvent;
import android.view.TextureView;
import org.telegram.SQLite.SQLitePreparedStatement;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class tk2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ tk2(Object obj, int i, int i2, int i3, byte b) {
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
                uk2 uk2Var = (uk2) ((bx) obj).b;
                s5b s5bVar = uk2Var.n;
                if (s5bVar != null) {
                    if (s5bVar.k0 == i3 && s5bVar.l0 == i2 && s5bVar.Q == i) {
                        return;
                    }
                    s5bVar.k0 = i3;
                    s5bVar.l0 = i2;
                    s5bVar.Q = i;
                    TextureView textureView = uk2Var.e;
                    if (textureView != null) {
                        textureView.requestLayout();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                hg7 hg7Var = (hg7) obj;
                SQLitePreparedStatement sQLitePreparedStatement = null;
                try {
                    try {
                        sQLitePreparedStatement = hg7Var.b.executeFast("REPLACE INTO messages_seq VALUES(?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindInteger(1, i3);
                        sQLitePreparedStatement.bindInteger(2, i2);
                        sQLitePreparedStatement.bindInteger(3, i);
                        sQLitePreparedStatement.step();
                    } catch (Exception e) {
                        hg7Var.p(e, true);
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
                ni9 ni9Var = (ni9) obj;
                KeyEvent.Callback L4 = ni9Var.L4(i3);
                if (L4 instanceof ete) {
                    ni9Var.y3.a0(i2, i, (ete) L4);
                    return;
                }
                return;
            default:
                ((fi9) obj).b.H4(i3, i2, i);
                return;
        }
    }
}
