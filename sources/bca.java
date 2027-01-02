// default package

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class bca {
    public static final lp3 m = new lp3("ShapeDetector", true);
    public static final double n = 176.7766952966369d;
    public int a;
    public ArrayList b;
    public ArrayList c;
    public boolean d;
    public ik3 e;
    public Context f;
    public SharedPreferences g;
    public boolean h;
    public ArrayList i;
    public AtomicBoolean j;
    public AtomicBoolean k;
    public xba l;

    public static b16 a(ArrayList arrayList) {
        if (arrayList.size() <= 0) {
            return null;
        }
        double d = ((zba) arrayList.get(0)).a;
        double d2 = ((zba) arrayList.get(0)).b;
        b16 b16Var = new b16((byte) 2);
        b16Var.b = d;
        b16Var.c = d2;
        b16Var.d = d;
        b16Var.e = d2;
        for (int i = 1; i < arrayList.size(); i++) {
            zba zbaVar = (zba) arrayList.get(i);
            double d3 = zbaVar.a;
            double d4 = zbaVar.b;
            if (b16Var.b >= d3) {
                b16Var.b = d3;
            }
            if (b16Var.c >= d4) {
                b16Var.c = d4;
            }
            if (b16Var.d <= d3) {
                b16Var.d = d3;
            }
            if (b16Var.e <= d4) {
                b16Var.e = d4;
            }
        }
        return b16Var;
    }

    public static zba b(ArrayList arrayList) {
        zba zbaVar = new zba(0.0d, 0.0d);
        for (int i = 0; i < arrayList.size(); i++) {
            zba zbaVar2 = (zba) arrayList.get(i);
            zbaVar.a += zbaVar2.a;
            zbaVar.b += zbaVar2.b;
        }
        zbaVar.a /= arrayList.size();
        zbaVar.b /= arrayList.size();
        return zbaVar;
    }

    public static double d(ArrayList arrayList, zba zbaVar, ArrayList arrayList2, double d) {
        zba zbaVar2 = zbaVar;
        double cos = Math.cos(d);
        double sin = Math.sin(d);
        int min = Math.min(arrayList.size(), arrayList2.size());
        double d2 = 0.0d;
        int i = 0;
        while (i < min) {
            zba zbaVar3 = (zba) arrayList.get(i);
            zba zbaVar4 = (zba) arrayList2.get(i);
            double d3 = zbaVar3.a;
            double d4 = cos;
            double d5 = zbaVar2.a;
            double d6 = d3 - d5;
            double d7 = zbaVar3.b;
            double d8 = zbaVar2.b;
            double d9 = d7 - d8;
            d2 += zbaVar4.a(((d6 * d4) - (d9 * sin)) + d5, (d9 * d4) + (d6 * sin) + d8);
            i++;
            zbaVar2 = zbaVar;
            cos = d4;
        }
        return d2 / arrayList.size();
    }

    public static int e(int i, ArrayList arrayList) {
        int max = Math.max(1, arrayList.size() / 4);
        while (max < arrayList.size() - 1) {
            zba zbaVar = (zba) arrayList.get(max - 1);
            zba zbaVar2 = (zba) arrayList.get(max);
            int i2 = max + 1;
            zba zbaVar3 = (zba) arrayList.get(i2);
            zbaVar.getClass();
            double a = zbaVar.a(zbaVar2.a, zbaVar2.b);
            double a2 = zbaVar.a(zbaVar3.a, zbaVar3.b);
            double a3 = zbaVar2.a(zbaVar3.a, zbaVar3.b);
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
            zba zbaVar = (zba) arrayList.get(i);
            arrayList2.add(new zba(zbaVar.a, zbaVar.b));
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
        alertDialog$Builder.e(new String[]{"Log all", "Circle", "Rectangle", "Star", "Bubble", "Arrow", "None"}, new bj((Object) this, arrayList, (byte) 12));
        alertDialog$Builder.o();
        this.i = null;
    }
}
