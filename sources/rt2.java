// default package

import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import org.telegram.ui.ContactsActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class rt2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ContactsActivity b;

    public /* synthetic */ rt2(ContactsActivity contactsActivity, byte b) {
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
                t84 t84Var = contactsActivity.a;
                t84Var.c(contactsActivity.r ? 0.0f : 1.0f);
                vt2 vt2Var = contactsActivity.b;
                float f = t84Var.f;
                ArrayList arrayList = vt2Var.R;
                vt2Var.P = f;
                byte b2 = 0;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((c46) arrayList.get(i)).setLetterProgress(f);
                }
                contactsActivity.b.Y(contactsActivity.r ? 1 : 2, false);
                contactsActivity.d.B0(0);
                ViewPropertyAnimator withEndAction = contactsActivity.d.animate().alpha(1.0f).setDuration(220L).setInterpolator(q33.h).withEndAction(new rt2(contactsActivity, b2));
                contactsActivity.i0 = withEndAction;
                withEndAction.start();
                if (contactsActivity.r) {
                    t84Var.e = (byte) 80;
                    t84Var.a(1.0f);
                    break;
                }
                break;
        }
    }
}
