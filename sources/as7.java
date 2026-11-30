// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.PopupNotificationActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class as7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ls7 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ as7(ls7 ls7Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ls7Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ls7 ls7Var = this.b;
                ls7Var.x = this.c;
                Intent intent = new Intent(a.b, (Class<?>) PopupNotificationActivity.class);
                intent.putExtra("force", true);
                intent.putExtra("currentAccount", ls7Var.currentAccount);
                intent.setFlags(268763140);
                a.b.startActivity(intent);
                a.b.sendBroadcast(new Intent("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
                break;
            case 1:
                ls7 ls7Var2 = this.b;
                ArrayList arrayList = this.c;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ls7Var2.w.remove(arrayList.get(i));
                }
                lq7.e().k(lq7.g4, new Object[0]);
                break;
            case 2:
                ls7 ls7Var3 = this.b;
                ArrayList arrayList2 = this.c;
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ls7Var3.w.remove(arrayList2.get(i2));
                }
                lq7.e().k(lq7.g4, new Object[0]);
                break;
            case 3:
                ls7 ls7Var4 = this.b;
                ArrayList arrayList3 = this.c;
                int size3 = arrayList3.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    ls7Var4.w.remove(arrayList3.get(i3));
                }
                lq7.e().k(lq7.g4, new Object[0]);
                break;
            default:
                ls7 ls7Var5 = this.b;
                ArrayList arrayList4 = this.c;
                int size4 = arrayList4.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    ls7Var5.w.remove(arrayList4.get(i4));
                }
                lq7.e().k(lq7.g4, new Object[0]);
                break;
        }
    }
}
