// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.PopupNotificationActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class e48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o48 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ e48(o48 o48Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = o48Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                o48 o48Var = this.b;
                o48Var.x = this.c;
                Intent intent = new Intent(a.b, (Class<?>) PopupNotificationActivity.class);
                intent.putExtra("force", true);
                intent.putExtra("currentAccount", o48Var.currentAccount);
                intent.setFlags(268763140);
                a.b.startActivity(intent);
                a.b.sendBroadcast(new Intent("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
                break;
            case 1:
                o48 o48Var2 = this.b;
                ArrayList arrayList = this.c;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    o48Var2.w.remove(arrayList.get(i));
                }
                q28.e().k(q28.m4, new Object[0]);
                break;
            case 2:
                o48 o48Var3 = this.b;
                ArrayList arrayList2 = this.c;
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    o48Var3.w.remove(arrayList2.get(i2));
                }
                q28.e().k(q28.m4, new Object[0]);
                break;
            case 3:
                o48 o48Var4 = this.b;
                ArrayList arrayList3 = this.c;
                int size3 = arrayList3.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    o48Var4.w.remove(arrayList3.get(i3));
                }
                q28.e().k(q28.m4, new Object[0]);
                break;
            default:
                o48 o48Var5 = this.b;
                ArrayList arrayList4 = this.c;
                int size4 = arrayList4.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    o48Var5.w.remove(arrayList4.get(i4));
                }
                q28.e().k(q28.m4, new Object[0]);
                break;
        }
    }
}
