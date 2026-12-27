// default package

import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class mzd extends p7 {
    public boolean a = false;
    public final /* synthetic */ rzd b;

    public mzd(rzd rzdVar) {
        this.b = rzdVar;
    }

    @Override // p7
    public final void h() {
        rzd rzdVar = this.b;
        byte b = 0;
        if (rzdVar.a.getVisibility() != 0) {
            rzdVar.a.setVisibility(0);
            rzdVar.a.setAlpha(0.0f);
        }
        rzdVar.r.setVisibility(8);
        rzdVar.d.f();
        rzdVar.a.animate().alpha(1.0f).setDuration(150L).setListener(null).start();
        rzdVar.s.animate().alpha(0.0f).setDuration(150L).setListener(new lzd(this, b)).start();
        this.a = false;
    }

    @Override // p7
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        String obj = editTextBoldCursor.getText().toString();
        qzd qzdVar = this.b.e;
        if (qzdVar.e != null) {
            Utilities.g.a(qzdVar.e);
            qzdVar.e = null;
        }
        byte b = 0;
        byte b2 = 1;
        if (TextUtils.isEmpty(obj)) {
            qzdVar.c.clear();
            qzdVar.d.clear();
            qzdVar.f();
            qzdVar.h.r.setVisibility(8);
        } else {
            int i = qzdVar.f + 1;
            qzdVar.f = i;
            iv3 iv3Var = Utilities.g;
            pzd pzdVar = new pzd(qzdVar, obj, i, b);
            qzdVar.e = pzdVar;
            iv3Var.c(pzdVar, 300L);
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
        this.b.a.animate().alpha(0.0f).setDuration(150L).setListener(new lzd(this, b2)).start();
        this.b.e.d.clear();
        this.b.e.c.clear();
        this.b.e.f();
        this.b.s.animate().setListener(null).alpha(1.0f).setDuration(150L).start();
        this.a = true;
    }
}
