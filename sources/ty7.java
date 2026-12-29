// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.PopupNotificationActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class ty7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dz7 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ ty7(dz7 dz7Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = dz7Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                dz7 dz7Var = this.b;
                dz7Var.x = this.c;
                Intent intent = new Intent(a.b, (Class<?>) PopupNotificationActivity.class);
                intent.putExtra("force", true);
                intent.putExtra("currentAccount", dz7Var.currentAccount);
                intent.setFlags(268763140);
                a.b.startActivity(intent);
                a.b.sendBroadcast(new Intent("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
                break;
            case 1:
                dz7 dz7Var2 = this.b;
                ArrayList arrayList = this.c;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    dz7Var2.w.remove(arrayList.get(i));
                }
                ex7.e().k(ex7.m4, new Object[0]);
                break;
            case 2:
                dz7 dz7Var3 = this.b;
                ArrayList arrayList2 = this.c;
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    dz7Var3.w.remove(arrayList2.get(i2));
                }
                ex7.e().k(ex7.m4, new Object[0]);
                break;
            case 3:
                dz7 dz7Var4 = this.b;
                ArrayList arrayList3 = this.c;
                int size3 = arrayList3.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    dz7Var4.w.remove(arrayList3.get(i3));
                }
                ex7.e().k(ex7.m4, new Object[0]);
                break;
            default:
                dz7 dz7Var5 = this.b;
                ArrayList arrayList4 = this.c;
                int size4 = arrayList4.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    dz7Var5.w.remove(arrayList4.get(i4));
                }
                ex7.e().k(ex7.m4, new Object[0]);
                break;
        }
    }
}
