// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.PopupNotificationActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c58 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ s48(c58 c58Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = c58Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                c58 c58Var = this.b;
                c58Var.x = this.c;
                Intent intent = new Intent(a.b, (Class<?>) PopupNotificationActivity.class);
                intent.putExtra("force", true);
                intent.putExtra("currentAccount", c58Var.currentAccount);
                intent.setFlags(268763140);
                a.b.startActivity(intent);
                a.b.sendBroadcast(new Intent("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
                break;
            case 1:
                c58 c58Var2 = this.b;
                ArrayList arrayList = this.c;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    c58Var2.w.remove(arrayList.get(i));
                }
                e38.e().k(e38.m4, new Object[0]);
                break;
            case 2:
                c58 c58Var3 = this.b;
                ArrayList arrayList2 = this.c;
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    c58Var3.w.remove(arrayList2.get(i2));
                }
                e38.e().k(e38.m4, new Object[0]);
                break;
            case 3:
                c58 c58Var4 = this.b;
                ArrayList arrayList3 = this.c;
                int size3 = arrayList3.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    c58Var4.w.remove(arrayList3.get(i3));
                }
                e38.e().k(e38.m4, new Object[0]);
                break;
            default:
                c58 c58Var5 = this.b;
                ArrayList arrayList4 = this.c;
                int size4 = arrayList4.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    c58Var5.w.remove(arrayList4.get(i4));
                }
                e38.e().k(e38.m4, new Object[0]);
                break;
        }
    }
}
