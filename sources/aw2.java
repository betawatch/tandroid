// default package

import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import org.telegram.ui.ContactsActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class aw2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ContactsActivity b;

    public /* synthetic */ aw2(ContactsActivity contactsActivity, byte b) {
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
                ua4 ua4Var = contactsActivity.a;
                ua4Var.c(contactsActivity.r ? 0.0f : 1.0f);
                fw2 fw2Var = contactsActivity.b;
                float f = ua4Var.f;
                ArrayList arrayList = fw2Var.O;
                fw2Var.M = f;
                byte b2 = 0;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((q66) arrayList.get(i)).setLetterProgress(f);
                }
                contactsActivity.b.Y(contactsActivity.r ? 1 : 2, false);
                contactsActivity.d.z0(0);
                ViewPropertyAnimator withEndAction = contactsActivity.d.animate().alpha(1.0f).setDuration(220L).setInterpolator(j63.h).withEndAction(new aw2(contactsActivity, b2));
                contactsActivity.f0 = withEndAction;
                withEndAction.start();
                if (contactsActivity.r) {
                    ua4Var.e = (byte) 80;
                    ua4Var.a(1.0f);
                    break;
                }
                break;
        }
    }
}
