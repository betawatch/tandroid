// default package

import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class e7c extends p7 {
    public boolean a = false;
    public final /* synthetic */ j7c b;

    public e7c(j7c j7cVar) {
        this.b = j7cVar;
    }

    @Override // p7
    public final void h() {
        j7c j7cVar = this.b;
        byte b = 0;
        if (j7cVar.a.getVisibility() != 0) {
            j7cVar.a.setVisibility(0);
            j7cVar.a.setAlpha(0.0f);
        }
        j7cVar.r.setVisibility(8);
        j7cVar.d.f();
        j7cVar.a.animate().alpha(1.0f).setDuration(150L).setListener(null).start();
        j7cVar.s.animate().alpha(0.0f).setDuration(150L).setListener(new d7c(this, b)).start();
        this.a = false;
    }

    @Override // p7
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        String obj = editTextBoldCursor.getText().toString();
        i7c i7cVar = this.b.e;
        if (i7cVar.e != null) {
            Utilities.g.a(i7cVar.e);
            i7cVar.e = null;
        }
        byte b = 0;
        byte b2 = 1;
        if (TextUtils.isEmpty(obj)) {
            i7cVar.c.clear();
            i7cVar.d.clear();
            i7cVar.f();
            i7cVar.h.r.setVisibility(8);
        } else {
            int i = i7cVar.f + 1;
            i7cVar.f = i;
            sr3 sr3Var = Utilities.g;
            h7c h7cVar = new h7c(i7cVar, obj, i, b);
            i7cVar.e = h7cVar;
            sr3Var.c(h7cVar, 300L);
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
        this.b.a.animate().alpha(0.0f).setDuration(150L).setListener(new d7c(this, b2)).start();
        this.b.e.d.clear();
        this.b.e.c.clear();
        this.b.e.f();
        this.b.s.animate().setListener(null).alpha(1.0f).setDuration(150L).start();
        this.a = true;
    }
}
