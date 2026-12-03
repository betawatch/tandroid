// default package

import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class v2c extends n7 {
    public boolean a = false;
    public final /* synthetic */ a3c b;

    public v2c(a3c a3cVar) {
        this.b = a3cVar;
    }

    @Override // n7
    public final void h() {
        a3c a3cVar = this.b;
        byte b = 0;
        if (a3cVar.a.getVisibility() != 0) {
            a3cVar.a.setVisibility(0);
            a3cVar.a.setAlpha(0.0f);
        }
        a3cVar.r.setVisibility(8);
        a3cVar.d.f();
        a3cVar.a.animate().alpha(1.0f).setDuration(150L).setListener(null).start();
        a3cVar.s.animate().alpha(0.0f).setDuration(150L).setListener(new u2c(this, b)).start();
        this.a = false;
    }

    @Override // n7
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        String obj = editTextBoldCursor.getText().toString();
        z2c z2cVar = this.b.e;
        if (z2cVar.e != null) {
            Utilities.g.a(z2cVar.e);
            z2cVar.e = null;
        }
        byte b = 0;
        byte b2 = 1;
        if (TextUtils.isEmpty(obj)) {
            z2cVar.c.clear();
            z2cVar.d.clear();
            z2cVar.f();
            z2cVar.h.r.setVisibility(8);
        } else {
            int i = z2cVar.f + 1;
            z2cVar.f = i;
            uq3 uq3Var = Utilities.g;
            y2c y2cVar = new y2c(z2cVar, obj, i, b);
            z2cVar.e = y2cVar;
            uq3Var.d(y2cVar, 300L);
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
        this.b.a.animate().alpha(0.0f).setDuration(150L).setListener(new u2c(this, b2)).start();
        this.b.e.d.clear();
        this.b.e.c.clear();
        this.b.e.f();
        this.b.s.animate().setListener(null).alpha(1.0f).setDuration(150L).start();
        this.a = true;
    }
}
