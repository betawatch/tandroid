// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.PopupNotificationActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class fv7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qv7 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ fv7(qv7 qv7Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = qv7Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                qv7 qv7Var = this.b;
                qv7Var.x = this.c;
                Intent intent = new Intent(a.b, (Class<?>) PopupNotificationActivity.class);
                intent.putExtra("force", true);
                intent.putExtra("currentAccount", qv7Var.currentAccount);
                intent.setFlags(268763140);
                a.b.startActivity(intent);
                a.b.sendBroadcast(new Intent("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
                break;
            case 1:
                qv7 qv7Var2 = this.b;
                ArrayList arrayList = this.c;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    qv7Var2.w.remove(arrayList.get(i));
                }
                rt7.e().k(rt7.i4, new Object[0]);
                break;
            case 2:
                qv7 qv7Var3 = this.b;
                ArrayList arrayList2 = this.c;
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    qv7Var3.w.remove(arrayList2.get(i2));
                }
                rt7.e().k(rt7.i4, new Object[0]);
                break;
            case 3:
                qv7 qv7Var4 = this.b;
                ArrayList arrayList3 = this.c;
                int size3 = arrayList3.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    qv7Var4.w.remove(arrayList3.get(i3));
                }
                rt7.e().k(rt7.i4, new Object[0]);
                break;
            default:
                qv7 qv7Var5 = this.b;
                ArrayList arrayList4 = this.c;
                int size4 = arrayList4.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    qv7Var5.w.remove(arrayList4.get(i4));
                }
                rt7.e().k(rt7.i4, new Object[0]);
                break;
        }
    }
}
