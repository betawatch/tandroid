// default package

import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class pfc extends p7 {
    public boolean a = false;
    public final /* synthetic */ ufc b;

    public pfc(ufc ufcVar) {
        this.b = ufcVar;
    }

    @Override // p7
    public final void h() {
        ufc ufcVar = this.b;
        byte b = 0;
        if (ufcVar.a.getVisibility() != 0) {
            ufcVar.a.setVisibility(0);
            ufcVar.a.setAlpha(0.0f);
        }
        ufcVar.r.setVisibility(8);
        ufcVar.d.f();
        ufcVar.a.animate().alpha(1.0f).setDuration(150L).setListener(null).start();
        ufcVar.s.animate().alpha(0.0f).setDuration(150L).setListener(new ofc(this, b)).start();
        this.a = false;
    }

    @Override // p7
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        String obj = editTextBoldCursor.getText().toString();
        tfc tfcVar = this.b.e;
        if (tfcVar.e != null) {
            Utilities.g.a(tfcVar.e);
            tfcVar.e = null;
        }
        byte b = 0;
        byte b2 = 1;
        if (TextUtils.isEmpty(obj)) {
            tfcVar.c.clear();
            tfcVar.d.clear();
            tfcVar.f();
            tfcVar.h.r.setVisibility(8);
        } else {
            int i = tfcVar.f + 1;
            tfcVar.f = i;
            iu3 iu3Var = Utilities.g;
            sfc sfcVar = new sfc(tfcVar, obj, i, b);
            tfcVar.e = sfcVar;
            iu3Var.c(sfcVar, 300L);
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
        this.b.a.animate().alpha(0.0f).setDuration(150L).setListener(new ofc(this, b2)).start();
        this.b.e.d.clear();
        this.b.e.c.clear();
        this.b.e.f();
        this.b.s.animate().setListener(null).alpha(1.0f).setDuration(150L).start();
        this.a = true;
    }
}
