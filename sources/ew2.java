// default package

import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import org.telegram.ui.ContactsActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ew2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ContactsActivity b;

    public /* synthetic */ ew2(ContactsActivity contactsActivity, byte b) {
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
                mc4 mc4Var = contactsActivity.a;
                mc4Var.c(contactsActivity.r ? 0.0f : 1.0f);
                iw2 iw2Var = contactsActivity.b;
                float f = mc4Var.f;
                ArrayList arrayList = iw2Var.R;
                iw2Var.P = f;
                byte b2 = 0;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((s96) arrayList.get(i)).setLetterProgress(f);
                }
                contactsActivity.b.Y(contactsActivity.r ? 1 : 2, false);
                contactsActivity.d.B0(0);
                ViewPropertyAnimator withEndAction = contactsActivity.d.animate().alpha(1.0f).setDuration(220L).setInterpolator(i63.h).withEndAction(new ew2(contactsActivity, b2));
                contactsActivity.i0 = withEndAction;
                withEndAction.start();
                if (contactsActivity.r) {
                    mc4Var.e = (byte) 80;
                    mc4Var.a(1.0f);
                    break;
                }
                break;
        }
    }
}
