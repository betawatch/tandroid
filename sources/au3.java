// default package

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class au3 {
    public final int a;
    public final ArrayList b = new ArrayList();
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public File g;

    public au3(int i) {
        this.a = i;
        if (this.e || this.f) {
            return;
        }
        this.f = true;
        wt3 wt3Var = new wt3(this, (byte) 0);
        am7 a0 = am7.a0(i);
        a0.a.b(new qg7((Object) a0, true, (Object) wt3Var, (byte) 17));
    }

    public final void a(zt3 zt3Var) {
        String str;
        StringBuilder sb;
        long j;
        int i = this.a;
        am7 a0 = am7.a0(i);
        StringBuilder sb2 = new StringBuilder("StoryDraft append ");
        sb2.append(zt3Var.a);
        sb2.append(" (edit=");
        sb2.append(zt3Var.G);
        if (zt3Var.G) {
            StringBuilder sb3 = new StringBuilder(", storyId=");
            sb3.append(zt3Var.H);
            sb3.append(", ");
            if (zt3Var.J != 0) {
                sb = new StringBuilder("documentId=");
                j = zt3Var.J;
            } else {
                sb = new StringBuilder("photoId=");
                j = zt3Var.K;
            }
            sb.append(j);
            sb3.append(sb.toString());
            sb3.append(", expireDate=");
            sb3.append(zt3Var.L);
            str = sb3.toString();
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append(", now=");
        sb2.append(System.currentTimeMillis());
        sb2.append(")");
        cg4.b(sb2.toString());
        a0.a.b(new yt3(a0, zt3Var, (byte) 1));
        sv7.f(i).k(sv7.D5, new Object[0]);
    }

    public final void b(gib gibVar) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(gibVar);
        c(arrayList);
    }

    public final void c(ArrayList arrayList) {
        byte b;
        String str;
        StringBuilder sb;
        long j;
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList();
            int i = 0;
            while (true) {
                b = 1;
                if (i >= arrayList.size()) {
                    break;
                }
                gib gibVar = (gib) arrayList.get(i);
                if (gibVar != null) {
                    StringBuilder sb2 = new StringBuilder("StoryDraft delete ");
                    sb2.append(gibVar.b);
                    sb2.append(" (edit=");
                    sb2.append(gibVar.g);
                    if (gibVar.g) {
                        StringBuilder sb3 = new StringBuilder(", storyId=");
                        sb3.append(gibVar.f);
                        sb3.append(", ");
                        if (gibVar.H != 0) {
                            sb = new StringBuilder("documentId=");
                            j = gibVar.H;
                        } else {
                            sb = new StringBuilder("photoId=");
                            j = gibVar.I;
                        }
                        sb.append(j);
                        sb3.append(sb.toString());
                        sb3.append(", expireDate=");
                        sb3.append(gibVar.J);
                        str = sb3.toString();
                    } else {
                        str = "";
                    }
                    sb2.append(str);
                    sb2.append(", now=");
                    sb2.append(System.currentTimeMillis());
                    sb2.append(")");
                    cg4.b(sb2.toString());
                    arrayList2.add(Long.valueOf(gibVar.b));
                    gibVar.i(true);
                }
                i++;
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            this.b.removeAll(arrayList);
            int i2 = this.a;
            am7 a0 = am7.a0(i2);
            a0.a.b(new z51(a0, arrayList2, b));
            sv7.f(i2).k(sv7.D5, new Object[0]);
        }
    }

    public final void d(gib gibVar) {
        if (gibVar == null) {
            return;
        }
        e(gibVar);
        ArrayList arrayList = this.b;
        arrayList.remove(gibVar);
        byte b = 0;
        if (!gibVar.w) {
            arrayList.add(0, gibVar);
        }
        zt3 zt3Var = new zt3(gibVar);
        int i = this.a;
        am7 a0 = am7.a0(i);
        a0.a.b(new yt3(a0, zt3Var, b));
        sv7.f(i).k(sv7.D5, new Object[0]);
    }

    public final void e(gib gibVar) {
        if (gibVar == null) {
            return;
        }
        if (gibVar.b == 0) {
            gibVar.b = Utilities.b.nextLong();
        }
        gibVar.d = System.currentTimeMillis();
        gibVar.c = true;
        boolean z = gibVar.M;
        File file = gibVar.L;
        if (z) {
            gibVar.L = f(file);
        } else if (file != null) {
            File w = gib.w(this.a, gibVar.K ? "mp4" : "jpg");
            try {
                bm.E(gibVar.L, w);
                gibVar.L = f(w);
                gibVar.M = true;
            } catch (IOException e) {
                cg4.g(e, true);
            }
        }
        gibVar.Z0 = f(gibVar.Z0);
        gibVar.P0 = f(gibVar.P0);
        gibVar.O0 = f(gibVar.O0);
    }

    public final File f(File file) {
        if (file == null) {
            return null;
        }
        if (this.g == null) {
            File file2 = new File(xf4.A(4), "drafts");
            this.g = file2;
            if (!file2.exists()) {
                this.g.mkdir();
            }
        }
        if (!file.getAbsolutePath().startsWith(this.g.getAbsolutePath())) {
            File file3 = new File(this.g, file.getName());
            if (file.renameTo(file3)) {
                return file3;
            }
        }
        return file;
    }
}
