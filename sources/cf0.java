// default package

import android.util.Log;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class cf0 implements rq4 {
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
    public final uq4 q;
    public boolean r;
    public int s;

    public cf0(uq4 uq4Var) {
        uq4Var.H();
        up4 up4Var = uq4Var.w;
        if (up4Var != null) {
            up4Var.b.getClassLoader();
        }
        this.a = new ArrayList();
        this.o = false;
        this.s = -1;
        this.q = uq4Var;
    }

    @Override // rq4
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (uq4.K(2)) {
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

    public final void b(kr4 kr4Var) {
        this.a.add(kr4Var);
        kr4Var.d = this.b;
        kr4Var.e = this.c;
        kr4Var.f = this.d;
        kr4Var.g = this.e;
    }

    public final void c(int i) {
        if (this.g) {
            if (uq4.K(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i);
            }
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                kr4 kr4Var = (kr4) arrayList.get(i2);
                sp4 sp4Var = kr4Var.b;
                if (sp4Var != null) {
                    sp4Var.M += i;
                    if (uq4.K(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + kr4Var.b + " to " + kr4Var.b.M);
                    }
                }
            }
        }
    }

    public final void d() {
        ArrayList arrayList = this.a;
        int size = arrayList.size() - 1;
        while (size >= 0) {
            kr4 kr4Var = (kr4) arrayList.get(size);
            if (kr4Var.c) {
                if (kr4Var.a == 8) {
                    kr4Var.c = false;
                    arrayList.remove(size - 1);
                    size--;
                } else {
                    int i = kr4Var.b.S;
                    kr4Var.a = 2;
                    kr4Var.c = false;
                    for (int i2 = size - 1; i2 >= 0; i2--) {
                        kr4 kr4Var2 = (kr4) arrayList.get(i2);
                        if (kr4Var2.c && kr4Var2.b.S == i) {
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
            fce.b("commit already called");
            return 0;
        }
        if (uq4.K(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new bg6());
            g("  ", printWriter, true);
            printWriter.close();
        }
        this.r = true;
        boolean z3 = this.g;
        uq4 uq4Var = this.q;
        if (z3) {
            this.s = uq4Var.k.getAndIncrement();
        } else {
            this.s = -1;
        }
        if (z2) {
            uq4Var.y(this, z);
        }
        return this.s;
    }

    public final void f(int i, sp4 sp4Var, String str) {
        String str2 = sp4Var.f0;
        if (str2 != null) {
            jr4.c(sp4Var, str2);
        }
        Class<?> cls = sp4Var.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = sp4Var.T;
            if (str3 != null && !str.equals(str3)) {
                StringBuilder sb = new StringBuilder("Can't change tag of fragment ");
                sb.append(sp4Var);
                sb.append(": was ");
                fce.b(tm6.r(sp4Var.T, " now ", str, sb));
                return;
            }
            sp4Var.T = str;
        }
        if (i != 0) {
            if (i == -1) {
                throw new IllegalArgumentException("Can't add fragment " + sp4Var + " with tag " + str + " to container view with no id");
            }
            int i2 = sp4Var.R;
            if (i2 != 0 && i2 != i) {
                StringBuilder sb2 = new StringBuilder("Can't change container ID of fragment ");
                sb2.append(sp4Var);
                int i3 = sp4Var.R;
                sb2.append(": was ");
                sb2.append(i3);
                sb2.append(" now ");
                sb2.append(i);
                throw new IllegalStateException(sb2.toString());
            }
            sp4Var.R = i;
            sp4Var.S = i;
        }
        b(new kr4(1, sp4Var));
        sp4Var.N = this.q;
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
            kr4 kr4Var = (kr4) arrayList.get(i);
            switch (kr4Var.a) {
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
                    str2 = "cmd=" + kr4Var.a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(kr4Var.b);
            if (z) {
                if (kr4Var.d != 0 || kr4Var.e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(kr4Var.d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(kr4Var.e));
                }
                if (kr4Var.f != 0 || kr4Var.g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(kr4Var.f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(kr4Var.g));
                }
            }
        }
    }

    public final void h(sp4 sp4Var) {
        uq4 uq4Var = sp4Var.N;
        if (uq4Var == null || uq4Var == this.q) {
            b(new kr4(3, sp4Var));
            return;
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + sp4Var.toString() + " is already attached to a FragmentManager.");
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
