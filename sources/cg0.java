// default package

import android.util.Log;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class cg0 implements xy4 {
    public final ArrayList a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public String h;
    public int i;
    public CharSequence j;
    public int k;
    public CharSequence l;
    public ArrayList m;
    public ArrayList n;
    public boolean o;
    public ArrayList p;
    public final az4 q;
    public boolean r;
    public int s;

    public cg0(az4 az4Var) {
        az4Var.H();
        zx4 zx4Var = az4Var.w;
        if (zx4Var != null) {
            zx4Var.b.getClassLoader();
        }
        this.a = new ArrayList();
        this.o = false;
        this.s = -1;
        this.q = az4Var;
    }

    @Override // xy4
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (az4.K(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.g) {
            return true;
        }
        this.q.d.add(this);
        return true;
    }

    public final void b(qz4 qz4Var) {
        this.a.add(qz4Var);
        qz4Var.d = this.b;
        qz4Var.e = this.c;
        qz4Var.f = this.d;
        qz4Var.g = this.e;
    }

    public final void c(int i) {
        if (this.g) {
            if (az4.K(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i);
            }
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                qz4 qz4Var = (qz4) arrayList.get(i2);
                xx4 xx4Var = qz4Var.b;
                if (xx4Var != null) {
                    xx4Var.M += i;
                    if (az4.K(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + qz4Var.b + " to " + qz4Var.b.M);
                    }
                }
            }
        }
    }

    public final void d() {
        ArrayList arrayList = this.a;
        int size = arrayList.size() - 1;
        while (size >= 0) {
            qz4 qz4Var = (qz4) arrayList.get(size);
            if (qz4Var.c) {
                if (qz4Var.a == 8) {
                    qz4Var.c = false;
                    arrayList.remove(size - 1);
                    size--;
                } else {
                    int i = qz4Var.b.S;
                    qz4Var.a = 2;
                    qz4Var.c = false;
                    for (int i2 = size - 1; i2 >= 0; i2--) {
                        qz4 qz4Var2 = (qz4) arrayList.get(i2);
                        if (qz4Var2.c && qz4Var2.b.S == i) {
                            arrayList.remove(i2);
                            size--;
                        }
                    }
                }
            }
            size--;
        }
    }

    public final int e(boolean z, boolean z2) {
        if (this.r) {
            ujd.b("commit already called");
            return 0;
        }
        if (az4.K(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new hr6());
            g("  ", printWriter, true);
            printWriter.close();
        }
        this.r = true;
        boolean z3 = this.g;
        az4 az4Var = this.q;
        if (z3) {
            this.s = az4Var.k.getAndIncrement();
        } else {
            this.s = -1;
        }
        if (z2) {
            az4Var.y(this, z);
        }
        return this.s;
    }

    public final void f(int i, xx4 xx4Var, String str) {
        String str2 = xx4Var.f0;
        if (str2 != null) {
            pz4.c(xx4Var, str2);
        }
        Class<?> cls = xx4Var.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = xx4Var.T;
            if (str3 != null && !str.equals(str3)) {
                StringBuilder sb = new StringBuilder("Can't change tag of fragment ");
                sb.append(xx4Var);
                sb.append(": was ");
                ujd.b(cz6.p(xx4Var.T, " now ", str, sb));
                return;
            }
            xx4Var.T = str;
        }
        if (i != 0) {
            if (i == -1) {
                throw new IllegalArgumentException("Can't add fragment " + xx4Var + " with tag " + str + " to container view with no id");
            }
            int i2 = xx4Var.R;
            if (i2 != 0 && i2 != i) {
                StringBuilder sb2 = new StringBuilder("Can't change container ID of fragment ");
                sb2.append(xx4Var);
                int i3 = xx4Var.R;
                sb2.append(": was ");
                sb2.append(i3);
                sb2.append(" now ");
                sb2.append(i);
                throw new IllegalStateException(sb2.toString());
            }
            xx4Var.R = i;
            xx4Var.S = i;
        }
        b(new qz4(1, xx4Var));
        xx4Var.N = this.q;
    }

    public final void g(String str, PrintWriter printWriter, boolean z) {
        String str2;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.h);
            printWriter.print(" mIndex=");
            printWriter.print(this.s);
            printWriter.print(" mCommitted=");
            printWriter.println(this.r);
            if (this.f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f));
            }
            if (this.b != 0 || this.c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.c));
            }
            if (this.d != 0 || this.e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.e));
            }
            if (this.i != 0 || this.j != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.i));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.j);
            }
            if (this.k != 0 || this.l != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.k));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.l);
            }
        }
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            qz4 qz4Var = (qz4) arrayList.get(i);
            switch (qz4Var.a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + qz4Var.a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(qz4Var.b);
            if (z) {
                if (qz4Var.d != 0 || qz4Var.e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(qz4Var.d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(qz4Var.e));
                }
                if (qz4Var.f != 0 || qz4Var.g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(qz4Var.f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(qz4Var.g));
                }
            }
        }
    }

    public final void h(xx4 xx4Var) {
        az4 az4Var = xx4Var.N;
        if (az4Var == null || az4Var == this.q) {
            b(new qz4(3, xx4Var));
            return;
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + xx4Var.toString() + " is already attached to a FragmentManager.");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.s >= 0) {
            sb.append(" #");
            sb.append(this.s);
        }
        if (this.h != null) {
            sb.append(" ");
            sb.append(this.h);
        }
        sb.append("}");
        return sb.toString();
    }
}
