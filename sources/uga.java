// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class uga extends i79 {
    public final Context c;
    public boolean d;
    public iq2 e;
    public final /* synthetic */ yga f;

    public uga(yga ygaVar, Context context) {
        this.f = ygaVar;
        this.c = context;
    }

    @Override // z79
    public boolean D(z89 z89Var) {
        return false;
    }

    @Override // i79
    public final boolean E(a89 a89Var) {
        yga ygaVar = this.f;
        if (!ygaVar.x0()) {
            int D1 = ygaVar.D1(this);
            int[] iArr = ygaVar.f1;
            int ceil = (int) Math.ceil(e() / (D1 != -1 ? iArr[1] : iArr[0]));
            if (a89Var.getChildCount() != 0 && yga.l1(a89Var) * ceil > a89Var.getMeasuredHeight()) {
                return true;
            }
        }
        return false;
    }

    @Override // i79
    public String F(int i) {
        ArrayList arrayList = this.f.i1[0].e;
        if (arrayList.isEmpty()) {
            return "";
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (i <= ((iga) arrayList.get(i2)).b) {
                return ((iga) arrayList.get(i2)).a;
            }
        }
        return ((iga) b50.g(1, arrayList)).a;
    }

    @Override // i79
    public final void G(a89 a89Var, float f, int[] iArr) {
        int l1 = yga.l1(a89Var);
        yga ygaVar = this.f;
        int D1 = ygaVar.D1(this);
        int[] iArr2 = ygaVar.f1;
        int i = D1 != -1 ? iArr2[1] : iArr2[0];
        int ceil = (int) (Math.ceil(e() / i) * l1);
        int measuredHeight = a89Var.getMeasuredHeight() - a89Var.getPaddingTop();
        if (l1 == 0) {
            iArr[1] = 0;
            iArr[0] = 0;
        } else {
            float f2 = f * (ceil - measuredHeight);
            iArr[0] = ((int) (f2 / l1)) * i;
            iArr[1] = ((int) f2) % l1;
        }
    }

    @Override // i79
    public final float H(a89 a89Var) {
        yga ygaVar = this.f;
        int D1 = ygaVar.D1(this);
        int[] iArr = ygaVar.f1;
        int i = D1 != -1 ? iArr[1] : iArr[0];
        int ceil = (int) Math.ceil(e() / i);
        if (a89Var.getChildCount() == 0) {
            return 0.0f;
        }
        int l1 = yga.l1(a89Var);
        if (RecyclerView.U(a89Var.getChildAt(0)) < 0) {
            return 0.0f;
        }
        return (((r3 / i) * l1) - (r2.getTop() - a89Var.getPaddingTop())) / ((ceil * l1) - (a89Var.getMeasuredHeight() - a89Var.getPaddingTop()));
    }

    @Override // i79
    public void I() {
        this.f.u1(0, true);
    }

    @Override // i79
    public final void J(a89 a89Var) {
        if (this.d) {
            this.d = false;
            int i = 0;
            for (int i2 = 0; i2 < a89Var.getChildCount(); i2++) {
                View childAt = a89Var.getChildAt(i2);
                if (childAt instanceof bha) {
                    i = ((bha) childAt).getMessageId();
                }
                if (i != 0) {
                    break;
                }
            }
            if (i == 0) {
                this.f.N(0, a89Var, true);
            }
        }
    }

    @Override // i79
    public final void K() {
        this.d = true;
        ega R = this.f.R(0);
        if (R != null) {
            yga.t1(R, null, false);
        }
    }

    public int L(int i) {
        return this.f.i1[0].m + i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
    
        if (r0[1] != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (r5[1] != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x007c, code lost:
    
        if (r3[1] != false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0080, code lost:
    
        if (r0.l == false) goto L39;
     */
    @Override // d89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int b() {
        int size;
        yga ygaVar = this.f;
        boolean B = pth.B(ygaVar.c1);
        pga[] pgaVarArr = ygaVar.i1;
        if (B) {
            if (pgaVarArr[0].a.size() != 0 || pgaVarArr[0].g) {
                if (pgaVarArr[0].a.size() == 0) {
                    boolean[] zArr = pgaVarArr[0].i;
                    if (zArr[0]) {
                    }
                    return 0;
                }
                pga pgaVar = pgaVarArr[0];
                size = pgaVar.a.size() + pgaVar.m;
                if (size != 0) {
                    boolean[] zArr2 = pgaVarArr[0].i;
                    if (zArr2[0]) {
                    }
                    return size + 1;
                }
                return size;
            }
            return 1;
        }
        pga pgaVar2 = pgaVarArr[0];
        if (pgaVar2.o) {
            return pgaVar2.c();
        }
        if (pgaVar2.a.size() != 0 || pgaVarArr[0].g) {
            if (pgaVarArr[0].a.size() == 0) {
                pga pgaVar3 = pgaVarArr[0];
                boolean[] zArr3 = pgaVar3.i;
                if (zArr3[0]) {
                }
            }
            if (pgaVarArr[0].c() != 0) {
                int c = pgaVarArr[0].c();
                pga pgaVar4 = pgaVarArr[0];
                return Math.max(c, pgaVar4.a.size() + pgaVar4.m);
            }
            pga pgaVar5 = pgaVarArr[0];
            size = pgaVar5.a.size() + pgaVar5.m;
            if (size == 0) {
                return size;
            }
            pga pgaVar6 = pgaVarArr[0];
            boolean[] zArr4 = pgaVar6.i;
            if (zArr4[0] && zArr4[1]) {
                return size;
            }
            int i = pgaVar6.n;
            if (i != 0) {
                return size + i;
            }
            return size + 1;
        }
        return 1;
    }

    @Override // d89
    public int d(int i) {
        pga[] pgaVarArr = this.f.i1;
        if (!this.d && pgaVarArr[0].a.size() == 0) {
            pga pgaVar = pgaVarArr[0];
            if (!pgaVar.g && pgaVar.l) {
                return 2;
            }
        }
        pga pgaVar2 = pgaVarArr[0];
        int i2 = pgaVar2.m;
        pgaVar2.a.size();
        int i3 = pgaVarArr[0].m;
        return 0;
    }

    @Override // d89
    public int e() {
        return this.f.i1[0].c();
    }

    @Override // d89
    public void t(z89 z89Var, int i) {
        if (z89Var.f == 0) {
            yga ygaVar = this.f;
            pga pgaVar = ygaVar.i1[0];
            ArrayList arrayList = pgaVar.a;
            int i2 = i - pgaVar.m;
            View view = z89Var.a;
            if (view instanceof bha) {
                bha bhaVar = (bha) view;
                int messageId = bhaVar.getMessageId();
                int D1 = ygaVar.D1(this);
                int[] iArr = ygaVar.f1;
                int i3 = D1 != -1 ? iArr[1] : iArr[0];
                if (i2 < 0 || i2 >= arrayList.size()) {
                    bhaVar.k(i3, null, false);
                    bhaVar.j(false, false);
                    return;
                }
                n57 n57Var = (n57) arrayList.get(i2);
                boolean z = n57Var.j1() == messageId;
                if (ygaVar.r1) {
                    bhaVar.j(ygaVar.S0[(n57.E0(n57Var.k) > ygaVar.c1 ? 1 : (n57.E0(n57Var.k) == ygaVar.c1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(n57Var.j1()) >= 0, z);
                } else {
                    bhaVar.j(false, z);
                }
                bhaVar.k(i3, n57Var, false);
            }
        }
    }

    @Override // d89
    public z89 x(ViewGroup viewGroup, int i) {
        yga ygaVar = this.f;
        ave aveVar = ygaVar.u1;
        Context context = this.c;
        if (i != 0 && i != 19) {
            pj G = yga.G(0, ygaVar.c1, aveVar, context);
            G.setLayoutParams(new l89(-1, -1));
            return new k79(G);
        }
        if (this.e == null) {
            this.e = new iq2(viewGroup.getContext(), aveVar);
        }
        bha bhaVar = new bha(context, this.e, ygaVar.k1.getCurrentAccount());
        bhaVar.setSpaced(true);
        if (i == 19) {
            bhaVar.A0 = true;
        }
        bhaVar.setGradientView(ygaVar.b);
        if (ygaVar.D1(this) != -1) {
            bhaVar.h0 = true;
        }
        bhaVar.setLayoutParams(new l89(-1, -2));
        return new k79(bhaVar);
    }
}
