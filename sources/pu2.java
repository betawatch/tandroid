// default package

import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import org.telegram.ui.ContactsActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class pu2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ContactsActivity b;

    public /* synthetic */ pu2(ContactsActivity contactsActivity, byte b) {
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
                la4 la4Var = contactsActivity.a;
                la4Var.c(contactsActivity.r ? 0.0f : 1.0f);
                tu2 tu2Var = contactsActivity.b;
                float f = la4Var.f;
                ArrayList arrayList = tu2Var.R;
                tu2Var.P = f;
                byte b2 = 0;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((h66) arrayList.get(i)).setLetterProgress(f);
                }
                contactsActivity.b.Y(contactsActivity.r ? 1 : 2, false);
                contactsActivity.d.B0(0);
                ViewPropertyAnimator withEndAction = contactsActivity.d.animate().alpha(1.0f).setDuration(220L).setInterpolator(t43.h).withEndAction(new pu2(contactsActivity, b2));
                contactsActivity.i0 = withEndAction;
                withEndAction.start();
                if (contactsActivity.r) {
                    la4Var.e = (byte) 80;
                    la4Var.a(1.0f);
                    break;
                }
                break;
        }
    }
}
