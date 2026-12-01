// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.PopupNotificationActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class dt7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ot7 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ dt7(ot7 ot7Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ot7Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ot7 ot7Var = this.b;
                ot7Var.x = this.c;
                Intent intent = new Intent(a.b, (Class<?>) PopupNotificationActivity.class);
                intent.putExtra("force", true);
                intent.putExtra("currentAccount", ot7Var.currentAccount);
                intent.setFlags(268763140);
                a.b.startActivity(intent);
                a.b.sendBroadcast(new Intent("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
                break;
            case 1:
                ot7 ot7Var2 = this.b;
                ArrayList arrayList = this.c;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ot7Var2.w.remove(arrayList.get(i));
                }
                nr7.e().k(nr7.g4, new Object[0]);
                break;
            case 2:
                ot7 ot7Var3 = this.b;
                ArrayList arrayList2 = this.c;
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ot7Var3.w.remove(arrayList2.get(i2));
                }
                nr7.e().k(nr7.g4, new Object[0]);
                break;
            case 3:
                ot7 ot7Var4 = this.b;
                ArrayList arrayList3 = this.c;
                int size3 = arrayList3.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    ot7Var4.w.remove(arrayList3.get(i3));
                }
                nr7.e().k(nr7.g4, new Object[0]);
                break;
            default:
                ot7 ot7Var5 = this.b;
                ArrayList arrayList4 = this.c;
                int size4 = arrayList4.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    ot7Var5.w.remove(arrayList4.get(i4));
                }
                nr7.e().k(nr7.g4, new Object[0]);
                break;
        }
    }
}
