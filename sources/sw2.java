// default package

import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import org.telegram.ui.ContactsActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sw2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ContactsActivity b;

    public /* synthetic */ sw2(ContactsActivity contactsActivity, byte b) {
        this.a = b;
        this.b = contactsActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ContactsActivity contactsActivity = this.b;
        switch (b) {
            case 0:
                contactsActivity.f0 = null;
                break;
            default:
                ob4 ob4Var = contactsActivity.a;
                ob4Var.c(contactsActivity.r ? 0.0f : 1.0f);
                xw2 xw2Var = contactsActivity.b;
                float f = ob4Var.f;
                ArrayList arrayList = xw2Var.O;
                xw2Var.M = f;
                byte b2 = 0;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((x96) arrayList.get(i)).setLetterProgress(f);
                }
                contactsActivity.b.Y(contactsActivity.r ? 1 : 2, false);
                contactsActivity.d.B0(0);
                ViewPropertyAnimator withEndAction = contactsActivity.d.animate().alpha(1.0f).setDuration(220L).setInterpolator(a73.h).withEndAction(new sw2(contactsActivity, b2));
                contactsActivity.f0 = withEndAction;
                withEndAction.start();
                if (contactsActivity.r) {
                    ob4Var.e = (byte) 80;
                    ob4Var.a(1.0f);
                    break;
                }
                break;
        }
    }
}
