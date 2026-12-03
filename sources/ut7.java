// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.PopupNotificationActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class ut7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fu7 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ ut7(fu7 fu7Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = fu7Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                fu7 fu7Var = this.b;
                fu7Var.x = this.c;
                Intent intent = new Intent(a.b, (Class<?>) PopupNotificationActivity.class);
                intent.putExtra("force", true);
                intent.putExtra("currentAccount", fu7Var.currentAccount);
                intent.setFlags(268763140);
                a.b.startActivity(intent);
                a.b.sendBroadcast(new Intent("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
                break;
            case 1:
                fu7 fu7Var2 = this.b;
                ArrayList arrayList = this.c;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    fu7Var2.w.remove(arrayList.get(i));
                }
                es7.e().k(es7.g4, new Object[0]);
                break;
            case 2:
                fu7 fu7Var3 = this.b;
                ArrayList arrayList2 = this.c;
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    fu7Var3.w.remove(arrayList2.get(i2));
                }
                es7.e().k(es7.g4, new Object[0]);
                break;
            case 3:
                fu7 fu7Var4 = this.b;
                ArrayList arrayList3 = this.c;
                int size3 = arrayList3.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    fu7Var4.w.remove(arrayList3.get(i3));
                }
                es7.e().k(es7.g4, new Object[0]);
                break;
            default:
                fu7 fu7Var5 = this.b;
                ArrayList arrayList4 = this.c;
                int size4 = arrayList4.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    fu7Var5.w.remove(arrayList4.get(i4));
                }
                es7.e().k(es7.g4, new Object[0]);
                break;
        }
    }
}
