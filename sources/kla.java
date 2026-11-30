// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class kla extends qa9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public int e;
    public final /* synthetic */ yma f;

    public kla(yma ymaVar, Context context) {
        this.f = ymaVar;
        this.c = context;
        E(false);
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return true;
    }

    public final void E(boolean z) {
        yma ymaVar = this.f;
        long j = ymaVar.m1;
        e eVar = ymaVar.y1;
        if (eVar != null) {
            if (ig3.y(j)) {
                TLRPC.Chat M0 = ef7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j));
                if (M0 == null || !gd2.V(M0)) {
                    return;
                }
            } else if (ef7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j)) == null) {
                return;
            }
            ge7 L0 = ef7.s1(eVar.getCurrentAccount()).L0(j);
            ArrayList arrayList = this.d;
            arrayList.clear();
            int i = 0;
            if (L0 != null) {
                ArrayList arrayList2 = L0.b;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    TLObject tLObject = (TLObject) arrayList2.get(i2);
                    if ((tLObject instanceof TLRPC.Chat) && gd2.r0((TLRPC.Chat) tLObject)) {
                        arrayList.add(tLObject);
                    } else {
                        arrayList.add(tLObject);
                    }
                }
            }
            if (!arrayList.isEmpty() && !wec.h(eVar.getCurrentAccount()).p()) {
                i = L0.c;
            }
            this.e = i;
            if (z) {
                f();
            }
        }
    }

    @Override // xa9
    public final int b() {
        return this.d.size();
    }

    @Override // xa9
    public final int d(int i) {
        return (this.e <= 0 || i != this.d.size() + (-1)) ? 17 : 18;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        qy8 qy8Var;
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        if (i2 == 17) {
            if (!(view instanceof qy8)) {
                return;
            } else {
                qy8Var = (qy8) view;
            }
        } else if (i2 != 18) {
            qy8Var = null;
        } else if (!(view instanceof wla)) {
            return;
        } else {
            qy8Var = ((wla) view).b;
        }
        qy8 qy8Var2 = qy8Var;
        if (qy8Var2 != null) {
            ArrayList arrayList = this.d;
            qy8Var2.z(arrayList.get(i), null, null, null, false, false);
            qy8Var2.N = i != arrayList.size() - 1;
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View qy8Var;
        yma ymaVar = this.f;
        if (i == 18) {
            e eVar = ymaVar.y1;
            qy8Var = new wla(eVar == null ? wec.t0 : eVar.getCurrentAccount(), this.c, ymaVar.m1 > 0, ymaVar.I1, new q0a(this, (byte) 24));
        } else {
            qy8Var = new qy8(this.c, ymaVar.I1);
        }
        qy8Var.setLayoutParams(new gb9(-1, -2));
        return new ba9(qy8Var);
    }
}
