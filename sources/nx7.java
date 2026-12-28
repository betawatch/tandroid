// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.PopupNotificationActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class nx7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xx7 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ nx7(xx7 xx7Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = xx7Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                xx7 xx7Var = this.b;
                xx7Var.x = this.c;
                Intent intent = new Intent(a.b, (Class<?>) PopupNotificationActivity.class);
                intent.putExtra("force", true);
                intent.putExtra("currentAccount", xx7Var.currentAccount);
                intent.setFlags(268763140);
                a.b.startActivity(intent);
                a.b.sendBroadcast(new Intent("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
                break;
            case 1:
                xx7 xx7Var2 = this.b;
                ArrayList arrayList = this.c;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    xx7Var2.w.remove(arrayList.get(i));
                }
                yv7.e().k(yv7.m4, new Object[0]);
                break;
            case 2:
                xx7 xx7Var3 = this.b;
                ArrayList arrayList2 = this.c;
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    xx7Var3.w.remove(arrayList2.get(i2));
                }
                yv7.e().k(yv7.m4, new Object[0]);
                break;
            case 3:
                xx7 xx7Var4 = this.b;
                ArrayList arrayList3 = this.c;
                int size3 = arrayList3.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    xx7Var4.w.remove(arrayList3.get(i3));
                }
                yv7.e().k(yv7.m4, new Object[0]);
                break;
            default:
                xx7 xx7Var5 = this.b;
                ArrayList arrayList4 = this.c;
                int size4 = arrayList4.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    xx7Var5.w.remove(arrayList4.get(i4));
                }
                yv7.e().k(yv7.m4, new Object[0]);
                break;
        }
    }
}
