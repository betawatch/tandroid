// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class a4f extends p7 {
    public boolean a = false;
    public final /* synthetic */ e4f b;

    public a4f(e4f e4fVar) {
        this.b = e4fVar;
    }

    @Override // p7
    public final void h() {
        e4f e4fVar = this.b;
        byte b = 0;
        if (e4fVar.a.getVisibility() != 0) {
            e4fVar.a.setVisibility(0);
            e4fVar.a.setAlpha(0.0f);
        }
        e4fVar.r.setVisibility(8);
        e4fVar.d.f();
        e4fVar.a.animate().alpha(1.0f).setDuration(150L).setListener(null).start();
        e4fVar.s.animate().alpha(0.0f).setDuration(150L).setListener(new z3f(this, b)).start();
        this.a = false;
    }

    @Override // p7
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        String obj = editTextBoldCursor.getText().toString();
        z6a z6aVar = this.b.e;
        if (((d4f) z6aVar.h) != null) {
            Utilities.g.a((d4f) z6aVar.h);
            z6aVar.h = null;
        }
        byte b = 0;
        byte b2 = 1;
        if (TextUtils.isEmpty(obj)) {
            ((ArrayList) z6aVar.e).clear();
            ((ArrayList) z6aVar.f).clear();
            z6aVar.f();
            ((e4f) z6aVar.n).r.setVisibility(8);
        } else {
            int i = z6aVar.d + 1;
            z6aVar.d = i;
            kp3 kp3Var = Utilities.g;
            d4f d4fVar = new d4f(z6aVar, obj, i, b);
            z6aVar.h = d4fVar;
            kp3Var.c(d4fVar, 300L);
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
        this.b.a.animate().alpha(0.0f).setDuration(150L).setListener(new z3f(this, b2)).start();
        ((ArrayList) this.b.e.f).clear();
        ((ArrayList) this.b.e.e).clear();
        this.b.e.f();
        this.b.s.animate().setListener(null).alpha(1.0f).setDuration(150L).start();
        this.a = true;
    }
}
