// default package

import android.graphics.drawable.Drawable;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class io5 {
    public final /* synthetic */ uo5 A;
    public Runnable b;
    public boolean c;
    public String d;
    public String e;
    public String f;
    public String g;
    public cy9 h;
    public vo5 i;
    public Object j;
    public long k;
    public byte l;
    public int m;
    public int n;
    public int o;
    public File p;
    public File q;
    public File r;
    public ho5 s;
    public po5 t;
    public jo5 u;
    public boolean a = true;
    public final ArrayList v = new ArrayList();
    public final ArrayList w = new ArrayList();
    public final ArrayList x = new ArrayList();
    public final ArrayList y = new ArrayList();
    public final ArrayList z = new ArrayList();

    public io5(uo5 uo5Var) {
        this.A = uo5Var;
    }

    public final void a(ImageReceiver imageReceiver, String str, String str2, int i, int i2) {
        ArrayList arrayList = this.v;
        int indexOf = arrayList.indexOf(imageReceiver);
        ArrayList arrayList2 = this.w;
        if (indexOf >= 0 && Objects.equals(((ImageReceiver) arrayList.get(indexOf)).U, str)) {
            arrayList2.set(indexOf, Integer.valueOf(i2));
            return;
        }
        arrayList.add(imageReceiver);
        arrayList2.add(Integer.valueOf(i2));
        this.x.add(str);
        this.y.add(str2);
        this.z.add(Integer.valueOf(i));
        this.A.k.put(imageReceiver.z(i), this);
    }

    public final void b(ImageReceiver imageReceiver) {
        ArrayList arrayList;
        int i = this.m;
        int i2 = 0;
        while (true) {
            int size = this.v.size();
            arrayList = this.v;
            if (i2 >= size) {
                break;
            }
            ImageReceiver imageReceiver2 = (ImageReceiver) arrayList.get(i2);
            if (imageReceiver2 == null || imageReceiver2 == imageReceiver) {
                this.v.remove(i2);
                this.w.remove(i2);
                this.x.remove(i2);
                this.y.remove(i2);
                i = ((Integer) this.z.remove(i2)).intValue();
                if (imageReceiver2 != null) {
                    this.A.k.remove(imageReceiver2.z(i));
                }
                i2--;
            }
            i2++;
        }
        if (arrayList.isEmpty()) {
            if (this.i != null && !this.A.w.containsKey(this.d)) {
                vo5 vo5Var = this.i;
                if (vo5Var.f != null) {
                    sc4.I(this.o).e(null, null, null, this.i.f, this.g, null);
                } else if (vo5Var.i != null) {
                    sc4.I(this.o).g(this.i.i);
                } else if (vo5Var.h != null) {
                    sc4.I(this.o).e(null, this.i.h, null, null, null, null);
                } else if (vo5Var.v != null) {
                    sc4.I(this.o).e(null, null, this.i.v, null, null, null);
                }
            }
            jo5 jo5Var = this.u;
            if (jo5Var != null) {
                uo5 uo5Var = this.A;
                if (i == 1) {
                    uo5Var.q.a(jo5Var);
                } else {
                    ((np3) uo5Var.p.b).remove(jo5Var);
                    bw2 bw2Var = this.A.p;
                    Runnable runnable = this.b;
                    if (runnable == null) {
                        bw2Var.getClass();
                    } else {
                        ((np3) bw2Var.b).remove(runnable);
                    }
                }
                jo5 jo5Var2 = this.u;
                synchronized (jo5Var2.b) {
                    try {
                        jo5Var2.d = true;
                        Thread thread = jo5Var2.a;
                        if (thread != null) {
                            thread.interrupt();
                        }
                    } catch (Exception unused) {
                    }
                }
                this.u = null;
            }
            po5 po5Var = this.t;
            if (po5Var != null) {
                this.A.n.remove(po5Var);
                this.t.cancel(true);
                this.t = null;
            }
            ho5 ho5Var = this.s;
            if (ho5Var != null) {
                this.A.o.remove(ho5Var);
                this.s.cancel(true);
                this.s = null;
            }
            String str = this.e;
            if (str != null) {
                this.A.g.remove(str);
            }
            String str2 = this.e;
            if (str2 != null) {
                this.A.h.remove(str2);
            }
            String str3 = this.d;
            if (str3 != null) {
                this.A.i.remove(str3);
                this.A.j.remove(uo5.j(this.d));
            }
        }
    }

    public final void c(Drawable drawable, String str) {
        io5 io5Var;
        uo5 uo5Var;
        ArrayList arrayList = this.w;
        ArrayList arrayList2 = this.v;
        if (drawable != null) {
            io5Var = this;
            pm.h3(new xy4((Object) io5Var, (Object) drawable, (Object) new ArrayList(arrayList2), (Object) new ArrayList(arrayList), (Object) str, (byte) 9));
        } else {
            io5Var = this;
        }
        int i = 0;
        while (true) {
            int size = arrayList2.size();
            uo5Var = io5Var.A;
            if (i >= size) {
                break;
            }
            uo5Var.k.remove(((ImageReceiver) arrayList2.get(i)).z(io5Var.m));
            i++;
        }
        arrayList2.clear();
        arrayList.clear();
        String str2 = io5Var.e;
        if (str2 != null) {
            uo5Var.g.remove(str2);
        }
        String str3 = io5Var.e;
        if (str3 != null) {
            uo5Var.h.remove(str3);
        }
        String str4 = io5Var.d;
        if (str4 != null) {
            uo5Var.i.remove(str4);
            uo5Var.j.remove(uo5.j(io5Var.d));
        }
    }
}
