// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ua2 extends qa9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public ta2 f;
    public final /* synthetic */ va2 h;

    public ua2(va2 va2Var, Context context) {
        this.h = va2Var;
        this.c = context;
    }

    @Override // xa9
    public final void A(ub9 ub9Var) {
        View view = ub9Var.a;
        if (view instanceof ul6) {
            ((ul6) view).a();
        }
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return ub9Var.f != 1;
    }

    public final void E(ArrayList arrayList, ArrayList arrayList2) {
        va2 va2Var = this.h;
        if (va2Var.O) {
            this.d = arrayList;
            this.e = arrayList2;
            if (va2Var.b.getAdapter() == va2Var.e) {
                va2Var.d.c();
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
            gp3 gp3Var = Utilities.g;
            ta2 ta2Var = new ta2(this, str, (byte) 0);
            this.f = ta2Var;
            gp3Var.d(ta2Var, 300L);
        }
    }

    @Override // xa9
    public final int b() {
        return this.d.size();
    }

    @Override // xa9
    public final int d(int i) {
        return 0;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        TLRPC.Chat chat = (TLRPC.Chat) this.d.get(i);
        String K = gd2.K(chat, false);
        CharSequence charSequence = (CharSequence) this.e.get(i);
        CharSequence charSequence2 = null;
        if (charSequence != null && !TextUtils.isEmpty(K)) {
            if (charSequence.toString().startsWith("@" + K)) {
                charSequence2 = charSequence;
                charSequence = null;
            }
        }
        ul6 ul6Var = (ul6) ub9Var.a;
        ul6Var.setTag(Integer.valueOf(i));
        ul6Var.c(chat, charSequence, charSequence2, false);
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        ul6 ul6Var = new ul6(this.c, 6, 2, false, null);
        vsb.h(xrb.d6, null, ul6Var);
        return new ba9(ul6Var);
    }
}
