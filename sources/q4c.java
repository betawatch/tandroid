// default package

import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class q4c extends p7 {
    public boolean a = false;
    public final /* synthetic */ v4c b;

    public q4c(v4c v4cVar) {
        this.b = v4cVar;
    }

    @Override // p7
    public final void h() {
        v4c v4cVar = this.b;
        byte b = 0;
        if (v4cVar.a.getVisibility() != 0) {
            v4cVar.a.setVisibility(0);
            v4cVar.a.setAlpha(0.0f);
        }
        v4cVar.r.setVisibility(8);
        v4cVar.d.f();
        v4cVar.a.animate().alpha(1.0f).setDuration(150L).setListener(null).start();
        v4cVar.s.animate().alpha(0.0f).setDuration(150L).setListener(new p4c(this, b)).start();
        this.a = false;
    }

    @Override // p7
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        String obj = editTextBoldCursor.getText().toString();
        u4c u4cVar = this.b.e;
        if (u4cVar.e != null) {
            Utilities.g.a(u4cVar.e);
            u4cVar.e = null;
        }
        byte b = 0;
        byte b2 = 1;
        if (TextUtils.isEmpty(obj)) {
            u4cVar.c.clear();
            u4cVar.d.clear();
            u4cVar.f();
            u4cVar.h.r.setVisibility(8);
        } else {
            int i = u4cVar.f + 1;
            u4cVar.f = i;
            ar3 ar3Var = Utilities.g;
            t4c t4cVar = new t4c(u4cVar, obj, i, b);
            u4cVar.e = t4cVar;
            ar3Var.c(t4cVar, 300L);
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
        this.b.a.animate().alpha(0.0f).setDuration(150L).setListener(new p4c(this, b2)).start();
        this.b.e.d.clear();
        this.b.e.c.clear();
        this.b.e.f();
        this.b.s.animate().setListener(null).alpha(1.0f).setDuration(150L).start();
        this.a = true;
    }
}
