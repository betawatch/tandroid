// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.PopupNotificationActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class gx7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qx7 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ gx7(qx7 qx7Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = qx7Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                qx7 qx7Var = this.b;
                qx7Var.x = this.c;
                Intent intent = new Intent(a.b, (Class<?>) PopupNotificationActivity.class);
                intent.putExtra("force", true);
                intent.putExtra("currentAccount", qx7Var.currentAccount);
                intent.setFlags(268763140);
                a.b.startActivity(intent);
                a.b.sendBroadcast(new Intent("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
                break;
            case 1:
                qx7 qx7Var2 = this.b;
                ArrayList arrayList = this.c;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    qx7Var2.w.remove(arrayList.get(i));
                }
                sv7.e().k(sv7.i4, new Object[0]);
                break;
            case 2:
                qx7 qx7Var3 = this.b;
                ArrayList arrayList2 = this.c;
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    qx7Var3.w.remove(arrayList2.get(i2));
                }
                sv7.e().k(sv7.i4, new Object[0]);
                break;
            case 3:
                qx7 qx7Var4 = this.b;
                ArrayList arrayList3 = this.c;
                int size3 = arrayList3.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    qx7Var4.w.remove(arrayList3.get(i3));
                }
                sv7.e().k(sv7.i4, new Object[0]);
                break;
            default:
                qx7 qx7Var5 = this.b;
                ArrayList arrayList4 = this.c;
                int size4 = arrayList4.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    qx7Var5.w.remove(arrayList4.get(i4));
                }
                sv7.e().k(sv7.i4, new Object[0]);
                break;
        }
    }
}
