// default package

import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class e5c extends p7 {
    public boolean a = false;
    public final /* synthetic */ j5c b;

    public e5c(j5c j5cVar) {
        this.b = j5cVar;
    }

    @Override // p7
    public final void h() {
        j5c j5cVar = this.b;
        byte b = 0;
        if (j5cVar.a.getVisibility() != 0) {
            j5cVar.a.setVisibility(0);
            j5cVar.a.setAlpha(0.0f);
        }
        j5cVar.r.setVisibility(8);
        j5cVar.d.f();
        j5cVar.a.animate().alpha(1.0f).setDuration(150L).setListener(null).start();
        j5cVar.s.animate().alpha(0.0f).setDuration(150L).setListener(new d5c(this, b)).start();
        this.a = false;
    }

    @Override // p7
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        String obj = editTextBoldCursor.getText().toString();
        i5c i5cVar = this.b.e;
        if (i5cVar.e != null) {
            Utilities.g.a(i5cVar.e);
            i5cVar.e = null;
        }
        byte b = 0;
        byte b2 = 1;
        if (TextUtils.isEmpty(obj)) {
            i5cVar.c.clear();
            i5cVar.d.clear();
            i5cVar.f();
            i5cVar.h.r.setVisibility(8);
        } else {
            int i = i5cVar.f + 1;
            i5cVar.f = i;
            cr3 cr3Var = Utilities.g;
            h5c h5cVar = new h5c(i5cVar, obj, i, b);
            i5cVar.e = h5cVar;
            cr3Var.c(h5cVar, 300L);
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
        this.b.a.animate().alpha(0.0f).setDuration(150L).setListener(new d5c(this, b2)).start();
        this.b.e.d.clear();
        this.b.e.c.clear();
        this.b.e.f();
        this.b.s.animate().setListener(null).alpha(1.0f).setDuration(150L).start();
        this.a = true;
    }
}
