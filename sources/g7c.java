// default package

import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class g7c extends p7 {
    public boolean a = false;
    public final /* synthetic */ l7c b;

    public g7c(l7c l7cVar) {
        this.b = l7cVar;
    }

    @Override // p7
    public final void h() {
        l7c l7cVar = this.b;
        byte b = 0;
        if (l7cVar.a.getVisibility() != 0) {
            l7cVar.a.setVisibility(0);
            l7cVar.a.setAlpha(0.0f);
        }
        l7cVar.r.setVisibility(8);
        l7cVar.d.f();
        l7cVar.a.animate().alpha(1.0f).setDuration(150L).setListener(null).start();
        l7cVar.s.animate().alpha(0.0f).setDuration(150L).setListener(new f7c(this, b)).start();
        this.a = false;
    }

    @Override // p7
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        String obj = editTextBoldCursor.getText().toString();
        k7c k7cVar = this.b.e;
        if (k7cVar.e != null) {
            Utilities.g.a(k7cVar.e);
            k7cVar.e = null;
        }
        byte b = 0;
        byte b2 = 1;
        if (TextUtils.isEmpty(obj)) {
            k7cVar.c.clear();
            k7cVar.d.clear();
            k7cVar.f();
            k7cVar.h.r.setVisibility(8);
        } else {
            int i = k7cVar.f + 1;
            k7cVar.f = i;
            tr3 tr3Var = Utilities.g;
            j7c j7cVar = new j7c(k7cVar, obj, i, b);
            k7cVar.e = j7cVar;
            tr3Var.c(j7cVar, 300L);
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
        this.b.a.animate().alpha(0.0f).setDuration(150L).setListener(new f7c(this, b2)).start();
        this.b.e.d.clear();
        this.b.e.c.clear();
        this.b.e.f();
        this.b.s.animate().setListener(null).alpha(1.0f).setDuration(150L).start();
        this.a = true;
    }
}
