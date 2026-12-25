// default package

import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class lgc extends p7 {
    public boolean a = false;
    public final /* synthetic */ qgc b;

    public lgc(qgc qgcVar) {
        this.b = qgcVar;
    }

    @Override // p7
    public final void h() {
        qgc qgcVar = this.b;
        byte b = 0;
        if (qgcVar.a.getVisibility() != 0) {
            qgcVar.a.setVisibility(0);
            qgcVar.a.setAlpha(0.0f);
        }
        qgcVar.r.setVisibility(8);
        qgcVar.d.f();
        qgcVar.a.animate().alpha(1.0f).setDuration(150L).setListener(null).start();
        qgcVar.s.animate().alpha(0.0f).setDuration(150L).setListener(new kgc(this, b)).start();
        this.a = false;
    }

    @Override // p7
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        String obj = editTextBoldCursor.getText().toString();
        pgc pgcVar = this.b.e;
        if (pgcVar.e != null) {
            Utilities.g.a(pgcVar.e);
            pgcVar.e = null;
        }
        byte b = 0;
        byte b2 = 1;
        if (TextUtils.isEmpty(obj)) {
            pgcVar.c.clear();
            pgcVar.d.clear();
            pgcVar.f();
            pgcVar.h.r.setVisibility(8);
        } else {
            int i = pgcVar.f + 1;
            pgcVar.f = i;
            nv3 nv3Var = Utilities.g;
            ogc ogcVar = new ogc(pgcVar, obj, i, b);
            pgcVar.e = ogcVar;
            nv3Var.c(ogcVar, 300L);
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
        this.b.a.animate().alpha(0.0f).setDuration(150L).setListener(new kgc(this, b2)).start();
        this.b.e.d.clear();
        this.b.e.c.clear();
        this.b.e.f();
        this.b.s.animate().setListener(null).alpha(1.0f).setDuration(150L).start();
        this.a = true;
    }
}
