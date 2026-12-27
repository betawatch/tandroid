// default package

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class oua {
    public static final jv3 m = new jv3("ShapeDetector", true);
    public static final double n = 176.7766952966369d;
    public int a;
    public ArrayList b;
    public ArrayList c;
    public boolean d;
    public dq3 e;
    public Context f;
    public SharedPreferences g;
    public boolean h;
    public ArrayList i;
    public AtomicBoolean j;
    public AtomicBoolean k;
    public lua l;

    public static jc6 a(ArrayList arrayList) {
        if (arrayList.size() <= 0) {
            return null;
        }
        double d = ((mua) arrayList.get(0)).a;
        double d2 = ((mua) arrayList.get(0)).b;
        jc6 jc6Var = new jc6((byte) 2);
        jc6Var.b = d;
        jc6Var.c = d2;
        jc6Var.d = d;
        jc6Var.e = d2;
        for (int i = 1; i < arrayList.size(); i++) {
            mua muaVar = (mua) arrayList.get(i);
            double d3 = muaVar.a;
            double d4 = muaVar.b;
            if (jc6Var.b >= d3) {
                jc6Var.b = d3;
            }
            if (jc6Var.c >= d4) {
                jc6Var.c = d4;
            }
            if (jc6Var.d <= d3) {
                jc6Var.d = d3;
            }
            if (jc6Var.e <= d4) {
                jc6Var.e = d4;
            }
        }
        return jc6Var;
    }

    public static mua b(ArrayList arrayList) {
        mua muaVar = new mua(0.0d, 0.0d);
        for (int i = 0; i < arrayList.size(); i++) {
            mua muaVar2 = (mua) arrayList.get(i);
            muaVar.a += muaVar2.a;
            muaVar.b += muaVar2.b;
        }
        muaVar.a /= arrayList.size();
        muaVar.b /= arrayList.size();
        return muaVar;
    }

    public static double d(ArrayList arrayList, mua muaVar, ArrayList arrayList2, double d) {
        mua muaVar2 = muaVar;
        double cos = Math.cos(d);
        double sin = Math.sin(d);
        int min = Math.min(arrayList.size(), arrayList2.size());
        double d2 = 0.0d;
        int i = 0;
        while (i < min) {
            mua muaVar3 = (mua) arrayList.get(i);
            mua muaVar4 = (mua) arrayList2.get(i);
            double d3 = muaVar3.a;
            double d4 = cos;
            double d5 = muaVar2.a;
            double d6 = d3 - d5;
            double d7 = muaVar3.b;
            double d8 = muaVar2.b;
            double d9 = d7 - d8;
            d2 += muaVar4.a(((d6 * d4) - (d9 * sin)) + d5, (d9 * d4) + (d6 * sin) + d8);
            i++;
            muaVar2 = muaVar;
            cos = d4;
        }
        return d2 / arrayList.size();
    }

    public static int e(int i, ArrayList arrayList) {
        int max = Math.max(1, arrayList.size() / 4);
        while (max < arrayList.size() - 1) {
            mua muaVar = (mua) arrayList.get(max - 1);
            mua muaVar2 = (mua) arrayList.get(max);
            int i2 = max + 1;
            mua muaVar3 = (mua) arrayList.get(i2);
            muaVar.getClass();
            double a = muaVar.a(muaVar2.a, muaVar2.b);
            double a2 = muaVar.a(muaVar3.a, muaVar3.b);
            double a3 = muaVar2.a(muaVar3.a, muaVar3.b);
            if ((Math.acos((((a2 * a2) + (a * a)) - (a3 * a3)) / ((a * 2.0d) * a2)) / 3.141592653589793d) * 180.0d > 18.0d) {
                if (i <= 0) {
                    return max;
                }
                i--;
            }
            max = i2;
        }
        return -1;
    }

    public static ArrayList f(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            mua muaVar = (mua) arrayList.get(i);
            arrayList2.add(new mua(muaVar.a, muaVar.b));
        }
        return arrayList2;
    }

    public final void c() {
        ArrayList arrayList;
        synchronized (this) {
            this.b.clear();
        }
        m.cancelRunnable(this.l);
        this.k.set(false);
        this.d = false;
        if (!this.h || (arrayList = this.i) == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.f);
        alertDialog$Builder.a.V = "Shape?";
        alertDialog$Builder.e(new String[]{"Log all", "Circle", "Rectangle", "Star", "Bubble", "Arrow", "None"}, new ij((Object) this, arrayList, (byte) 12));
        alertDialog$Builder.o();
        this.i = null;
    }
}
