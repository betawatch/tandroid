// default package

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class rr3 {
    public final int a;
    public final ArrayList b = new ArrayList();
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public File g;

    public rr3(int i) {
        this.a = i;
        if (this.e || this.f) {
            return;
        }
        this.f = true;
        nr3 nr3Var = new nr3(this, (byte) 0);
        hg7 c0 = hg7.c0(i);
        c0.a.b(new xa7((Object) c0, true, (Object) nr3Var, (byte) 18));
    }

    public final void a(qr3 qr3Var) {
        String str;
        StringBuilder sb;
        long j;
        int i = this.a;
        hg7 c0 = hg7.c0(i);
        StringBuilder sb2 = new StringBuilder("StoryDraft append ");
        sb2.append(qr3Var.a);
        sb2.append(" (edit=");
        sb2.append(qr3Var.G);
        if (qr3Var.G) {
            StringBuilder sb3 = new StringBuilder(", storyId=");
            sb3.append(qr3Var.H);
            sb3.append(", ");
            if (qr3Var.J != 0) {
                sb = new StringBuilder("documentId=");
                j = qr3Var.J;
            } else {
                sb = new StringBuilder("photoId=");
                j = qr3Var.K;
            }
            sb.append(j);
            sb3.append(sb.toString());
            sb3.append(", expireDate=");
            sb3.append(qr3Var.L);
            str = sb3.toString();
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append(", now=");
        sb2.append(System.currentTimeMillis());
        sb2.append(")");
        xc4.b(sb2.toString());
        c0.a.b(new pr3(c0, qr3Var, (byte) 1));
        jq7.f(i).k(jq7.H5, new Object[0]);
    }

    public final void b(s5b s5bVar) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(s5bVar);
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
                s5b s5bVar = (s5b) arrayList.get(i);
                if (s5bVar != null) {
                    StringBuilder sb2 = new StringBuilder("StoryDraft delete ");
                    sb2.append(s5bVar.b);
                    sb2.append(" (edit=");
                    sb2.append(s5bVar.g);
                    if (s5bVar.g) {
                        StringBuilder sb3 = new StringBuilder(", storyId=");
                        sb3.append(s5bVar.f);
                        sb3.append(", ");
                        if (s5bVar.H != 0) {
                            sb = new StringBuilder("documentId=");
                            j = s5bVar.H;
                        } else {
                            sb = new StringBuilder("photoId=");
                            j = s5bVar.I;
                        }
                        sb.append(j);
                        sb3.append(sb.toString());
                        sb3.append(", expireDate=");
                        sb3.append(s5bVar.J);
                        str = sb3.toString();
                    } else {
                        str = "";
                    }
                    sb2.append(str);
                    sb2.append(", now=");
                    sb2.append(System.currentTimeMillis());
                    sb2.append(")");
                    xc4.b(sb2.toString());
                    arrayList2.add(Long.valueOf(s5bVar.b));
                    s5bVar.i(true);
                }
                i++;
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            this.b.removeAll(arrayList);
            int i2 = this.a;
            hg7 c0 = hg7.c0(i2);
            c0.a.b(new q51(c0, arrayList2, b));
            jq7.f(i2).k(jq7.H5, new Object[0]);
        }
    }

    public final void d(s5b s5bVar) {
        if (s5bVar == null) {
            return;
        }
        e(s5bVar);
        ArrayList arrayList = this.b;
        arrayList.remove(s5bVar);
        byte b = 0;
        if (!s5bVar.w) {
            arrayList.add(0, s5bVar);
        }
        qr3 qr3Var = new qr3(s5bVar);
        int i = this.a;
        hg7 c0 = hg7.c0(i);
        c0.a.b(new pr3(c0, qr3Var, b));
        jq7.f(i).k(jq7.H5, new Object[0]);
    }

    public final void e(s5b s5bVar) {
        if (s5bVar == null) {
            return;
        }
        if (s5bVar.b == 0) {
            s5bVar.b = Utilities.b.nextLong();
        }
        s5bVar.d = System.currentTimeMillis();
        s5bVar.c = true;
        boolean z = s5bVar.M;
        File file = s5bVar.L;
        if (z) {
            s5bVar.L = f(file);
        } else if (file != null) {
            File w = s5b.w(this.a, s5bVar.K ? "mp4" : "jpg");
            try {
                pm.E(s5bVar.L, w);
                s5bVar.L = f(w);
                s5bVar.M = true;
            } catch (IOException e) {
                xc4.g(e, true);
            }
        }
        s5bVar.Z0 = f(s5bVar.Z0);
        s5bVar.P0 = f(s5bVar.P0);
        s5bVar.O0 = f(s5bVar.O0);
    }

    public final File f(File file) {
        if (file == null) {
            return null;
        }
        if (this.g == null) {
            File file2 = new File(sc4.B(4), "drafts");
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
