// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.PopupNotificationActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class cr7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nr7 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ cr7(nr7 nr7Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = nr7Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                nr7 nr7Var = this.b;
                nr7Var.x = this.c;
                Intent intent = new Intent(a.b, (Class<?>) PopupNotificationActivity.class);
                intent.putExtra("force", true);
                intent.putExtra("currentAccount", nr7Var.currentAccount);
                intent.setFlags(268763140);
                a.b.startActivity(intent);
                a.b.sendBroadcast(new Intent("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
                break;
            case 1:
                nr7 nr7Var2 = this.b;
                ArrayList arrayList = this.c;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    nr7Var2.w.remove(arrayList.get(i));
                }
                op7.e().k(op7.g4, new Object[0]);
                break;
            case 2:
                nr7 nr7Var3 = this.b;
                ArrayList arrayList2 = this.c;
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    nr7Var3.w.remove(arrayList2.get(i2));
                }
                op7.e().k(op7.g4, new Object[0]);
                break;
            case 3:
                nr7 nr7Var4 = this.b;
                ArrayList arrayList3 = this.c;
                int size3 = arrayList3.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    nr7Var4.w.remove(arrayList3.get(i3));
                }
                op7.e().k(op7.g4, new Object[0]);
                break;
            default:
                nr7 nr7Var5 = this.b;
                ArrayList arrayList4 = this.c;
                int size4 = arrayList4.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    nr7Var5.w.remove(arrayList4.get(i4));
                }
                op7.e().k(op7.g4, new Object[0]);
                break;
        }
    }
}
