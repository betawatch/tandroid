// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class u42 extends ii0 {
    public final /* synthetic */ byte H;
    public final /* synthetic */ ss7 I;
    public final Context x;
    public final wue y;

    public u42(wue wueVar, Context context, boolean z, boolean z2) {
        super(z, z2);
        this.x = context;
        this.y = wueVar;
        new zm4(context, null).setIsSingleCell(true);
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        return true;
    }

    public final mgc H(int i) {
        int i2;
        ArrayList arrayList = this.f;
        if (arrayList.isEmpty() || i - 1 < 0 || i2 >= arrayList.size()) {
            return null;
        }
        return (mgc) arrayList.get(i2);
    }

    @Override // vb9
    public final int b() {
        ArrayList arrayList = this.f;
        return arrayList.isEmpty() ? this.w ? 3 : 0 : arrayList.size() + 1;
    }

    @Override // vb9
    public final int d(int i) {
        return (i != 0 || this.f.isEmpty()) ? 0 : 1;
    }

    @Override // vb9
    public final void f() {
        byte b = this.H;
        ss7 ss7Var = this.I;
        switch (b) {
            case 0:
                x42 x42Var = (x42) ss7Var;
                u42 u42Var = x42Var.l0;
                woa woaVar = x42Var.Q;
                if (woaVar != null) {
                    woaVar.setShowSearchProgress(u42Var.w);
                }
                TextView textView = x42Var.P;
                if (textView != null) {
                    textView.setText(rf6.a0(null, null, 2131747701, u42Var.h));
                }
                super.f();
                break;
            default:
                vg6 vg6Var = (vg6) ss7Var;
                woa woaVar2 = vg6Var.r;
                if (woaVar2 != null) {
                    woaVar2.setShowSearchProgress(vg6Var.W.w);
                }
                TextView textView2 = vg6Var.n;
                if (textView2 != null) {
                    textView2.setText(rf6.a0(null, null, 2131747701, vg6Var.W.h));
                }
                super.f();
                break;
        }
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        int i2 = rc9Var.f;
        View view = rc9Var.a;
        if (i2 == 0) {
            mgc H = H(i);
            ((yg6) view).a(H, H != null ? 2 : i, i != b() - 1, false);
        } else if (i2 == 1) {
            ((qa5) view).setText(rf6.M0(2131748358, null));
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        wue wueVar = this.y;
        Context context = this.x;
        return new bb9(i == 0 ? new yg6(context, wueVar) : new qa5(context, wueVar));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public u42(x42 x42Var, Context context, wue wueVar, boolean z) {
        this(wueVar, context, z, false);
        this.H = (byte) 0;
        this.I = x42Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public u42(vg6 vg6Var, Context context, wue wueVar, boolean z) {
        this(wueVar, context, false, z);
        this.H = (byte) 1;
        this.I = vg6Var;
    }
}
