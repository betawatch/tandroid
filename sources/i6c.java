// default package

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class i6c implements View.OnClickListener {
    public final /* synthetic */ pd7 a;
    public final /* synthetic */ zv1 b;
    public final /* synthetic */ bi9 c;
    public final /* synthetic */ LinearLayout d;
    public final /* synthetic */ g16 e;
    public final /* synthetic */ g16 f;
    public final /* synthetic */ m6c h;

    public i6c(m6c m6cVar, pd7 pd7Var, zv1 zv1Var, bi9 bi9Var, LinearLayout linearLayout, g16 g16Var, g16 g16Var2) {
        this.h = m6cVar;
        this.a = pd7Var;
        this.b = zv1Var;
        this.c = bi9Var;
        this.d = linearLayout;
        this.e = g16Var;
        this.f = g16Var2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        pd7 pd7Var = this.a;
        ArrayList arrayList = pd7Var.b;
        ArrayList arrayList2 = pd7Var.c;
        if (arrayList2.isEmpty()) {
            return;
        }
        int size = arrayList2.size();
        m6c m6cVar = this.h;
        zv1 zv1Var = this.b;
        if (size == 1 && (arrayList.size() <= 0 || ((Integer) arrayList.get(0)).intValue() <= 0)) {
            TLObject tLObject = (TLObject) arrayList2.get(0);
            if (tLObject == null) {
                return;
            }
            Bundle bundle = new Bundle();
            if (tLObject instanceof TLRPC.User) {
                bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
            } else if (tLObject instanceof TLRPC.Chat) {
                bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
            }
            zv1Var.presentFragment(new ProfileActivity(bundle, null));
            m6cVar.b(false);
            return;
        }
        if (hqa.Z0 > 0 && zv1Var.n1.getKeyboardHeight() < bm.M(20.0f)) {
            b41 t = new j41(u21.a(m6cVar.getContext()), m6cVar.a).t(bm.W2(wi6.M0(2131748157, null)), null);
            zv1Var.D1 = t;
            t.j = 4000;
            t.j();
            hqa.Q(hqa.Z0 - 1);
        }
        bi9 bi9Var = this.c;
        bi9Var.requestLayout();
        this.d.requestLayout();
        bi9Var.getAdapter().f();
        this.e.N(this.f);
    }
}
