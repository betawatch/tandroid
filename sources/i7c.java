// default package

import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class i7c extends p7 {
    public boolean a = false;
    public final /* synthetic */ n7c b;

    public i7c(n7c n7cVar) {
        this.b = n7cVar;
    }

    @Override // p7
    public final void h() {
        n7c n7cVar = this.b;
        byte b = 0;
        if (n7cVar.a.getVisibility() != 0) {
            n7cVar.a.setVisibility(0);
            n7cVar.a.setAlpha(0.0f);
        }
        n7cVar.r.setVisibility(8);
        n7cVar.d.f();
        n7cVar.a.animate().alpha(1.0f).setDuration(150L).setListener(null).start();
        n7cVar.s.animate().alpha(0.0f).setDuration(150L).setListener(new h7c(this, b)).start();
        this.a = false;
    }

    @Override // p7
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        String obj = editTextBoldCursor.getText().toString();
        m7c m7cVar = this.b.e;
        if (m7cVar.e != null) {
            Utilities.g.a(m7cVar.e);
            m7cVar.e = null;
        }
        byte b = 0;
        byte b2 = 1;
        if (TextUtils.isEmpty(obj)) {
            m7cVar.c.clear();
            m7cVar.d.clear();
            m7cVar.f();
            m7cVar.h.r.setVisibility(8);
        } else {
            int i = m7cVar.f + 1;
            m7cVar.f = i;
            tr3 tr3Var = Utilities.g;
            l7c l7cVar = new l7c(m7cVar, obj, i, b);
            m7cVar.e = l7cVar;
            tr3Var.c(l7cVar, 300L);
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
        this.b.a.animate().alpha(0.0f).setDuration(150L).setListener(new h7c(this, b2)).start();
        this.b.e.d.clear();
        this.b.e.c.clear();
        this.b.e.f();
        this.b.s.animate().setListener(null).alpha(1.0f).setDuration(150L).start();
        this.a = true;
    }
}
