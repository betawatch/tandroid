// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.PopupNotificationActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class j48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t48 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ j48(t48 t48Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = t48Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                t48 t48Var = this.b;
                t48Var.x = this.c;
                Intent intent = new Intent(a.b, (Class<?>) PopupNotificationActivity.class);
                intent.putExtra("force", true);
                intent.putExtra("currentAccount", t48Var.currentAccount);
                intent.setFlags(268763140);
                a.b.startActivity(intent);
                a.b.sendBroadcast(new Intent("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
                break;
            case 1:
                t48 t48Var2 = this.b;
                ArrayList arrayList = this.c;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    t48Var2.w.remove(arrayList.get(i));
                }
                v28.e().k(v28.m4, new Object[0]);
                break;
            case 2:
                t48 t48Var3 = this.b;
                ArrayList arrayList2 = this.c;
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    t48Var3.w.remove(arrayList2.get(i2));
                }
                v28.e().k(v28.m4, new Object[0]);
                break;
            case 3:
                t48 t48Var4 = this.b;
                ArrayList arrayList3 = this.c;
                int size3 = arrayList3.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    t48Var4.w.remove(arrayList3.get(i3));
                }
                v28.e().k(v28.m4, new Object[0]);
                break;
            default:
                t48 t48Var5 = this.b;
                ArrayList arrayList4 = this.c;
                int size4 = arrayList4.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    t48Var5.w.remove(arrayList4.get(i4));
                }
                v28.e().k(v28.m4, new Object[0]);
                break;
        }
    }
}
