// default package

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class oga extends i79 {
    public final Context c;
    public final byte d;
    public boolean e;
    public final /* synthetic */ yga f;

    /* JADX WARN: Multi-variable type inference failed */
    public oga(yga ygaVar, Context context, int i) {
        this.f = ygaVar;
        this.c = context;
        this.d = i;
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        return true;
    }

    @Override // i79
    public final String F(int i) {
        ArrayList arrayList = this.f.i1[this.d].e;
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
        int measuredHeight = a89Var.getChildAt(0).getMeasuredHeight();
        float e = f * ((e() * measuredHeight) - (a89Var.getMeasuredHeight() - a89Var.getPaddingTop()));
        iArr[0] = (int) (e / measuredHeight);
        iArr[1] = ((int) e) % measuredHeight;
    }

    @Override // i79
    public final void J(a89 a89Var) {
        if (this.e) {
            this.e = false;
            int i = 0;
            for (int i2 = 0; i2 < a89Var.getChildCount() && (i = yga.S(a89Var.getChildAt(i2))) == 0; i2++) {
            }
            if (i == 0) {
                this.f.N(this.d, a89Var, true);
            }
        }
    }

    @Override // i79
    public final void K() {
        this.e = true;
        ega R = this.f.R(this.d);
        if (R != null) {
            yga.t1(R, null, false);
        }
    }

    @Override // d89
    public final int b() {
        pga[] pgaVarArr = this.f.i1;
        byte b = this.d;
        pga pgaVar = pgaVarArr[b];
        if (pgaVar.o) {
            return pgaVar.c();
        }
        if (pgaVar.a.size() == 0 && !pgaVarArr[b].g) {
            return 1;
        }
        if (pgaVarArr[b].a.size() == 0) {
            pga pgaVar2 = pgaVarArr[b];
            boolean[] zArr = pgaVar2.i;
            if ((!zArr[0] || !zArr[1]) && pgaVar2.l) {
                return 0;
            }
        }
        if (pgaVarArr[b].c() != 0) {
            int c = pgaVarArr[b].c();
            pga pgaVar3 = pgaVarArr[b];
            return Math.max(c, pgaVar3.a.size() + pgaVar3.m);
        }
        pga pgaVar4 = pgaVarArr[b];
        int size = pgaVar4.a.size() + pgaVar4.m;
        if (size == 0) {
            return size;
        }
        pga pgaVar5 = pgaVarArr[b];
        boolean[] zArr2 = pgaVar5.i;
        if (zArr2[0] && zArr2[1]) {
            return size;
        }
        int i = pgaVar5.n;
        return i != 0 ? size + i : size + 1;
    }

    @Override // d89
    public final int d(int i) {
        pga[] pgaVarArr = this.f.i1;
        byte b = this.d;
        if (pgaVarArr[b].c.size() == 0 && !pgaVarArr[b].g) {
            return 9;
        }
        pga pgaVar = pgaVarArr[b];
        int i2 = pgaVar.m;
        if (i < i2 || i >= pgaVar.a.size() + i2) {
            return 8;
        }
        return (b == 2 || b == 4) ? 10 : 7;
    }

    @Override // d89
    public final int e() {
        return this.f.i1[this.d].c();
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        yga ygaVar = this.f;
        long j = ygaVar.c1;
        SparseArray[] sparseArrayArr = ygaVar.S0;
        pga pgaVar = ygaVar.i1[this.d];
        ArrayList arrayList = pgaVar.a;
        int i2 = z89Var.f;
        View view = z89Var.a;
        if (i2 == 7) {
            if (view instanceof aea) {
                aea aeaVar = (aea) view;
                n57 n57Var = (n57) arrayList.get(i - pgaVar.m);
                aeaVar.c(n57Var, i != arrayList.size() - 1);
                if (ygaVar.r1) {
                    aeaVar.b(sparseArrayArr[(n57.E0(n57Var.k) > j ? 1 : (n57.E0(n57Var.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(n57Var.j1()) >= 0, !ygaVar.U0);
                    return;
                } else {
                    aeaVar.b(false, !ygaVar.U0);
                    return;
                }
            }
            return;
        }
        if (i2 == 10 && (view instanceof wda)) {
            wda wdaVar = (wda) view;
            n57 n57Var2 = (n57) arrayList.get(i - pgaVar.m);
            wdaVar.g(n57Var2, i != arrayList.size() - 1);
            if (ygaVar.r1) {
                wdaVar.e(sparseArrayArr[(n57.E0(n57Var2.k) > j ? 1 : (n57.E0(n57Var2.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(n57Var2.j1()) >= 0, !ygaVar.U0);
            } else {
                wdaVar.e(false, !ygaVar.U0);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        View view;
        View kh4Var;
        yga ygaVar = this.f;
        fl4 fl4Var = ygaVar.b;
        ArrayList arrayList = ygaVar.x0;
        ave aveVar = ygaVar.u1;
        Context context = this.c;
        if (i != 7) {
            byte b = 3;
            byte b2 = this.d;
            if (i == 8) {
                fl4 fl4Var2 = new fl4(context, aveVar);
                if (b2 == 2) {
                    fl4Var2.setViewType(4);
                } else {
                    fl4Var2.setViewType(3);
                }
                fl4Var2.x = false;
                fl4Var2.setIsSingleCell(true);
                fl4Var2.setGlobalGradientView(fl4Var);
                view = fl4Var2;
            } else {
                if (i == 9) {
                    pj G = yga.G(b2, ygaVar.c1, aveVar, context);
                    G.setLayoutParams(new l89(-1, -1));
                    return new k79(G);
                }
                if (b2 != 4 || arrayList.isEmpty()) {
                    kh4Var = new kh4(this, context, aveVar, b);
                } else {
                    View view2 = (View) arrayList.get(0);
                    arrayList.remove(0);
                    ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
                    kh4Var = view2;
                    if (viewGroup2 != null) {
                        viewGroup2.removeView(view2);
                        kh4Var = view2;
                    }
                }
                wda wdaVar = (wda) kh4Var;
                wdaVar.setGlobalGradientView(fl4Var);
                view = kh4Var;
                if (b2 == 4) {
                    ygaVar.y0.add(wdaVar);
                    view = kh4Var;
                }
            }
        } else {
            aea aeaVar = new aea(0, aveVar, context);
            aeaVar.setGlobalGradientView(fl4Var);
            view = aeaVar;
        }
        return tm6.k(view, view, -1, -2);
    }
}
