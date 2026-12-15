// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.PopupNotificationActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class cx7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mx7 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ cx7(mx7 mx7Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = mx7Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                mx7 mx7Var = this.b;
                mx7Var.x = this.c;
                Intent intent = new Intent(a.b, (Class<?>) PopupNotificationActivity.class);
                intent.putExtra("force", true);
                intent.putExtra("currentAccount", mx7Var.currentAccount);
                intent.setFlags(268763140);
                a.b.startActivity(intent);
                a.b.sendBroadcast(new Intent("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
                break;
            case 1:
                mx7 mx7Var2 = this.b;
                ArrayList arrayList = this.c;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    mx7Var2.w.remove(arrayList.get(i));
                }
                ov7.e().k(ov7.i4, new Object[0]);
                break;
            case 2:
                mx7 mx7Var3 = this.b;
                ArrayList arrayList2 = this.c;
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    mx7Var3.w.remove(arrayList2.get(i2));
                }
                ov7.e().k(ov7.i4, new Object[0]);
                break;
            case 3:
                mx7 mx7Var4 = this.b;
                ArrayList arrayList3 = this.c;
                int size3 = arrayList3.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    mx7Var4.w.remove(arrayList3.get(i3));
                }
                ov7.e().k(ov7.i4, new Object[0]);
                break;
            default:
                mx7 mx7Var5 = this.b;
                ArrayList arrayList4 = this.c;
                int size4 = arrayList4.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    mx7Var5.w.remove(arrayList4.get(i4));
                }
                ov7.e().k(ov7.i4, new Object[0]);
                break;
        }
    }
}
