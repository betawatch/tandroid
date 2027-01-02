// default package

import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ah implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ah(int i, int[] iArr, y06 y06Var) {
        this.a = (byte) 1;
        this.b = i;
        this.c = iArr;
        this.d = y06Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        byte b2 = 1;
        switch (b) {
            case 0:
                hm1 hm1Var = (hm1) obj;
                for (int i2 : (int[]) obj2) {
                    if (i2 != 0) {
                        ConnectionsManager.getInstance(i).cancelRequest(i2, true);
                    }
                }
                if (hm1Var != null) {
                    hm1Var.run();
                    break;
                }
                break;
            case 1:
                y06 y06Var = (y06) obj;
                String str = LaunchActivity.I1;
                ConnectionsManager.getInstance(i).cancelRequest(((int[]) obj2)[0], true);
                if (y06Var != null) {
                    y06Var.run();
                    break;
                }
                break;
            case 2:
                ((rd7) obj2).getConnectionsManager().cancelRequest(i, true);
                ((e) obj).setVisibleDialog(null);
                break;
            default:
                yif yifVar = (yif) obj;
                ((boolean[]) obj2)[0] = true;
                int i3 = yifVar.b;
                ConnectionsManager.getInstance(i3).cancelRequest(i, true);
                pr4 pr4Var = yifVar.c;
                String str2 = yifVar.d;
                c0 c0Var = new c0(pr4Var, i3, b2);
                t6e t6eVar = new t6e();
                bzb bzbVar = new bzb();
                bzbVar.username = str2;
                t6eVar.collectible = bzbVar;
                ConnectionsManager.getInstance(i3).sendRequest(t6eVar, new l45(c0Var, (byte) 2));
                break;
        }
    }

    public /* synthetic */ ah(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ ah(boolean[] zArr, yif yifVar, int i) {
        this.a = (byte) 3;
        this.c = zArr;
        this.d = yifVar;
        this.b = i;
    }
}
