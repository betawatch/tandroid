// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class lka extends t99 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public int e;
    public final /* synthetic */ zla f;

    public lka(zla zlaVar, Context context) {
        this.f = zlaVar;
        this.c = context;
        E(false);
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return true;
    }

    public final void E(boolean z) {
        zla zlaVar = this.f;
        long j = zlaVar.m1;
        e eVar = zlaVar.y1;
        if (eVar != null) {
            if (fh3.y(j)) {
                TLRPC.Chat N0 = ye7.t1(eVar.getCurrentAccount()).N0(Long.valueOf(-j));
                if (N0 == null || !de2.V(N0)) {
                    return;
                }
            } else if (ye7.t1(eVar.getCurrentAccount()).Y1(Long.valueOf(j)) == null) {
                return;
            }
            ae7 M0 = ye7.t1(eVar.getCurrentAccount()).M0(j);
            ArrayList arrayList = this.d;
            arrayList.clear();
            int i = 0;
            if (M0 != null) {
                ArrayList arrayList2 = M0.b;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    TLObject tLObject = (TLObject) arrayList2.get(i2);
                    if ((tLObject instanceof TLRPC.Chat) && de2.r0((TLRPC.Chat) tLObject)) {
                        arrayList.add(tLObject);
                    } else {
                        arrayList.add(tLObject);
                    }
                }
            }
            if (!arrayList.isEmpty() && !aec.h(eVar.getCurrentAccount()).p()) {
                i = M0.c;
            }
            this.e = i;
            if (z) {
                f();
            }
        }
    }

    @Override // aa9
    public final int b() {
        return this.d.size();
    }

    @Override // aa9
    public final int d(int i) {
        return (this.e <= 0 || i != this.d.size() + (-1)) ? 17 : 18;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        rx8 rx8Var;
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        if (i2 == 17) {
            if (!(view instanceof rx8)) {
                return;
            } else {
                rx8Var = (rx8) view;
            }
        } else if (i2 != 18) {
            rx8Var = null;
        } else if (!(view instanceof xka)) {
            return;
        } else {
            rx8Var = ((xka) view).b;
        }
        rx8 rx8Var2 = rx8Var;
        if (rx8Var2 != null) {
            ArrayList arrayList = this.d;
            rx8Var2.z(arrayList.get(i), null, null, null, false, false);
            rx8Var2.N = i != arrayList.size() - 1;
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View rx8Var;
        zla zlaVar = this.f;
        if (i == 18) {
            e eVar = zlaVar.y1;
            rx8Var = new xka(eVar == null ? aec.t0 : eVar.getCurrentAccount(), this.c, zlaVar.m1 > 0, zlaVar.I1, new xy9(this, (byte) 25));
        } else {
            rx8Var = new rx8(this.c, zlaVar.I1);
        }
        rx8Var.setLayoutParams(new ja9(-1, -2));
        return new e99(rx8Var);
    }
}
