// default package

import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import org.telegram.ui.ContactsActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ay2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ContactsActivity b;

    public /* synthetic */ ay2(ContactsActivity contactsActivity, byte b) {
        this.a = b;
        this.b = contactsActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ContactsActivity contactsActivity = this.b;
        switch (b) {
            case 0:
                contactsActivity.i0 = null;
                break;
            default:
                ef4 ef4Var = contactsActivity.a;
                ef4Var.c(contactsActivity.r ? 0.0f : 1.0f);
                ey2 ey2Var = contactsActivity.b;
                float f = ef4Var.f;
                ArrayList arrayList = ey2Var.R;
                ey2Var.P = f;
                byte b2 = 0;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((pe6) arrayList.get(i)).setLetterProgress(f);
                }
                contactsActivity.b.Y(contactsActivity.r ? 1 : 2, false);
                contactsActivity.d.B0(0);
                ViewPropertyAnimator withEndAction = contactsActivity.d.animate().alpha(1.0f).setDuration(220L).setInterpolator(i83.h).withEndAction(new ay2(contactsActivity, b2));
                contactsActivity.i0 = withEndAction;
                withEndAction.start();
                if (contactsActivity.r) {
                    ef4Var.e = (byte) 80;
                    ef4Var.a(1.0f);
                    break;
                }
                break;
        }
    }
}
