// default package

import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class mzb extends n7 {
    public boolean a = false;
    public final /* synthetic */ rzb b;

    public mzb(rzb rzbVar) {
        this.b = rzbVar;
    }

    @Override // n7
    public final void h() {
        rzb rzbVar = this.b;
        byte b = 0;
        if (rzbVar.a.getVisibility() != 0) {
            rzbVar.a.setVisibility(0);
            rzbVar.a.setAlpha(0.0f);
        }
        rzbVar.r.setVisibility(8);
        rzbVar.d.f();
        rzbVar.a.animate().alpha(1.0f).setDuration(150L).setListener(null).start();
        rzbVar.s.animate().alpha(0.0f).setDuration(150L).setListener(new lzb(this, b)).start();
        this.a = false;
    }

    @Override // n7
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        String obj = editTextBoldCursor.getText().toString();
        qzb qzbVar = this.b.e;
        if (qzbVar.e != null) {
            Utilities.g.a(qzbVar.e);
            qzbVar.e = null;
        }
        byte b = 0;
        byte b2 = 1;
        if (TextUtils.isEmpty(obj)) {
            qzbVar.c.clear();
            qzbVar.d.clear();
            qzbVar.f();
            qzbVar.h.r.setVisibility(8);
        } else {
            int i = qzbVar.f + 1;
            qzbVar.f = i;
            dp3 dp3Var = Utilities.g;
            pzb pzbVar = new pzb(qzbVar, obj, i, b);
            qzbVar.e = pzbVar;
            dp3Var.d(pzbVar, 300L);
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
        this.b.a.animate().alpha(0.0f).setDuration(150L).setListener(new lzb(this, b2)).start();
        this.b.e.d.clear();
        this.b.e.c.clear();
        this.b.e.f();
        this.b.s.animate().setListener(null).alpha(1.0f).setDuration(150L).start();
        this.a = true;
    }
}
