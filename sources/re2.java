// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class re2 extends tn9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public qe2 f;
    public final /* synthetic */ se2 h;

    public re2(se2 se2Var, Context context) {
        this.h = se2Var;
        this.c = context;
    }

    @Override // zn9
    public final void A(vo9 vo9Var) {
        View view = vo9Var.a;
        if (view instanceof ww6) {
            ((ww6) view).a();
        }
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return vo9Var.f != 1;
    }

    public final void E(ArrayList arrayList, ArrayList arrayList2) {
        se2 se2Var = this.h;
        if (se2Var.R) {
            this.d = arrayList;
            this.e = arrayList2;
            if (se2Var.b.getAdapter() == se2Var.e) {
                se2Var.d.c();
            }
            super.f();
        }
    }

    public final void F(String str) {
        if (this.f != null) {
            Utilities.g.a(this.f);
            this.f = null;
        }
        if (TextUtils.isEmpty(str)) {
            this.d.clear();
            this.e.clear();
            super.f();
        } else {
            nv3 nv3Var = Utilities.g;
            qe2 qe2Var = new qe2(this, str, (byte) 0);
            this.f = qe2Var;
            nv3Var.c(qe2Var, 300L);
        }
    }

    @Override // zn9
    public final int b() {
        return this.d.size();
    }

    @Override // zn9
    public final int d(int i) {
        return 0;
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        TLRPC.Chat chat = (TLRPC.Chat) this.d.get(i);
        String K = fh2.K(chat, false);
        CharSequence charSequence = (CharSequence) this.e.get(i);
        CharSequence charSequence2 = null;
        if (charSequence != null && !TextUtils.isEmpty(K)) {
            if (charSequence.toString().startsWith("@" + K)) {
                charSequence2 = charSequence;
                charSequence = null;
            }
        }
        ww6 ww6Var = (ww6) vo9Var.a;
        ww6Var.setTag(Integer.valueOf(i));
        ww6Var.c(chat, charSequence, charSequence2, false);
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        ww6 ww6Var = new ww6(6, 2, null, this.c, false);
        f8c.h(d7c.X5, null, ww6Var);
        return new en9(ww6Var);
    }
}
