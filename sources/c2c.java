// default package

import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class c2c extends n7 {
    public boolean a = false;
    public final /* synthetic */ h2c b;

    public c2c(h2c h2cVar) {
        this.b = h2cVar;
    }

    @Override // n7
    public final void h() {
        h2c h2cVar = this.b;
        byte b = 0;
        if (h2cVar.a.getVisibility() != 0) {
            h2cVar.a.setVisibility(0);
            h2cVar.a.setAlpha(0.0f);
        }
        h2cVar.r.setVisibility(8);
        h2cVar.d.f();
        h2cVar.a.animate().alpha(1.0f).setDuration(150L).setListener(null).start();
        h2cVar.s.animate().alpha(0.0f).setDuration(150L).setListener(new b2c(this, b)).start();
        this.a = false;
    }

    @Override // n7
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        String obj = editTextBoldCursor.getText().toString();
        g2c g2cVar = this.b.e;
        if (g2cVar.e != null) {
            Utilities.g.a(g2cVar.e);
            g2cVar.e = null;
        }
        byte b = 0;
        byte b2 = 1;
        if (TextUtils.isEmpty(obj)) {
            g2cVar.c.clear();
            g2cVar.d.clear();
            g2cVar.f();
            g2cVar.h.r.setVisibility(8);
        } else {
            int i = g2cVar.f + 1;
            g2cVar.f = i;
            zp3 zp3Var = Utilities.g;
            f2c f2cVar = new f2c(g2cVar, obj, i, b);
            g2cVar.e = f2cVar;
            zp3Var.d(f2cVar, 300L);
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
        this.b.a.animate().alpha(0.0f).setDuration(150L).setListener(new b2c(this, b2)).start();
        this.b.e.d.clear();
        this.b.e.c.clear();
        this.b.e.f();
        this.b.s.animate().setListener(null).alpha(1.0f).setDuration(150L).start();
        this.a = true;
    }
}
