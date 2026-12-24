// default package

import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import org.telegram.ui.ContactsActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dz2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ContactsActivity b;

    public /* synthetic */ dz2(ContactsActivity contactsActivity, byte b) {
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
                ig4 ig4Var = contactsActivity.a;
                ig4Var.c(contactsActivity.r ? 0.0f : 1.0f);
                hz2 hz2Var = contactsActivity.b;
                float f = ig4Var.f;
                ArrayList arrayList = hz2Var.R;
                hz2Var.P = f;
                byte b2 = 0;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((yf6) arrayList.get(i)).setLetterProgress(f);
                }
                contactsActivity.b.Y(contactsActivity.r ? 1 : 2, false);
                contactsActivity.d.B0(0);
                ViewPropertyAnimator withEndAction = contactsActivity.d.animate().alpha(1.0f).setDuration(220L).setInterpolator(m93.h).withEndAction(new dz2(contactsActivity, b2));
                contactsActivity.i0 = withEndAction;
                withEndAction.start();
                if (contactsActivity.r) {
                    ig4Var.e = (byte) 80;
                    ig4Var.a(1.0f);
                    break;
                }
                break;
        }
    }
}
