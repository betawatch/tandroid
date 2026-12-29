// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ave extends n7 {
    public boolean a = false;
    public final /* synthetic */ eve b;

    public ave(eve eveVar) {
        this.b = eveVar;
    }

    @Override // n7
    public final void h() {
        eve eveVar = this.b;
        byte b = 0;
        if (eveVar.a.getVisibility() != 0) {
            eveVar.a.setVisibility(0);
            eveVar.a.setAlpha(0.0f);
        }
        eveVar.r.setVisibility(8);
        eveVar.d.f();
        eveVar.a.animate().alpha(1.0f).setDuration(150L).setListener(null).start();
        eveVar.s.animate().alpha(0.0f).setDuration(150L).setListener(new zue(this, b)).start();
        this.a = false;
    }

    @Override // n7
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        String obj = editTextBoldCursor.getText().toString();
        tha thaVar = this.b.e;
        if (((dve) thaVar.h) != null) {
            Utilities.g.a((dve) thaVar.h);
            thaVar.h = null;
        }
        byte b = 0;
        byte b2 = 1;
        if (TextUtils.isEmpty(obj)) {
            ((ArrayList) thaVar.e).clear();
            ((ArrayList) thaVar.f).clear();
            thaVar.f();
            ((eve) thaVar.n).r.setVisibility(8);
        } else {
            int i = thaVar.d + 1;
            thaVar.d = i;
            js3 js3Var = Utilities.g;
            dve dveVar = new dve(thaVar, obj, i, b);
            thaVar.h = dveVar;
            js3Var.c(dveVar, 300L);
        }
        if (this.a || TextUtils.isEmpty(obj)) {
            if (this.a && TextUtils.isEmpty(obj)) {
                h();
                return;
            }
            return;
        }
        if (this.b.s.getVisibility() != 0) {
            this.b.s.setVisibility(0);
            this.b.s.setAlpha(0.0f);
        }
        this.b.a.animate().alpha(0.0f).setDuration(150L).setListener(new zue(this, b2)).start();
        ((ArrayList) this.b.e.f).clear();
        ((ArrayList) this.b.e.e).clear();
        this.b.e.f();
        this.b.s.animate().setListener(null).alpha(1.0f).setDuration(150L).start();
        this.a = true;
    }
}
