// default package

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ht3 {
    public final int a;
    public final ArrayList b = new ArrayList();
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public File g;

    public ht3(int i) {
        this.a = i;
        if (this.e || this.f) {
            return;
        }
        this.f = true;
        dt3 dt3Var = new dt3(this, (byte) 0);
        gk7 a0 = gk7.a0(i);
        a0.a.b(new we7((Object) a0, true, (Object) dt3Var, (byte) 17));
    }

    public final void a(gt3 gt3Var) {
        String str;
        StringBuilder sb;
        long j;
        int i = this.a;
        gk7 a0 = gk7.a0(i);
        StringBuilder sb2 = new StringBuilder("StoryDraft append ");
        sb2.append(gt3Var.a);
        sb2.append(" (edit=");
        sb2.append(gt3Var.G);
        if (gt3Var.G) {
            StringBuilder sb3 = new StringBuilder(", storyId=");
            sb3.append(gt3Var.H);
            sb3.append(", ");
            if (gt3Var.J != 0) {
                sb = new StringBuilder("documentId=");
                j = gt3Var.J;
            } else {
                sb = new StringBuilder("photoId=");
                j = gt3Var.K;
            }
            sb.append(j);
            sb3.append(sb.toString());
            sb3.append(", expireDate=");
            sb3.append(gt3Var.L);
            str = sb3.toString();
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append(", now=");
        sb2.append(System.currentTimeMillis());
        sb2.append(")");
        if4.b(sb2.toString());
        a0.a.b(new ft3(a0, gt3Var, (byte) 1));
        yt7.f(i).k(yt7.D5, new Object[0]);
    }

    public final void b(ufb ufbVar) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(ufbVar);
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
                ufb ufbVar = (ufb) arrayList.get(i);
                if (ufbVar != null) {
                    StringBuilder sb2 = new StringBuilder("StoryDraft delete ");
                    sb2.append(ufbVar.b);
                    sb2.append(" (edit=");
                    sb2.append(ufbVar.g);
                    if (ufbVar.g) {
                        StringBuilder sb3 = new StringBuilder(", storyId=");
                        sb3.append(ufbVar.f);
                        sb3.append(", ");
                        if (ufbVar.H != 0) {
                            sb = new StringBuilder("documentId=");
                            j = ufbVar.H;
                        } else {
                            sb = new StringBuilder("photoId=");
                            j = ufbVar.I;
                        }
                        sb.append(j);
                        sb3.append(sb.toString());
                        sb3.append(", expireDate=");
                        sb3.append(ufbVar.J);
                        str = sb3.toString();
                    } else {
                        str = "";
                    }
                    sb2.append(str);
                    sb2.append(", now=");
                    sb2.append(System.currentTimeMillis());
                    sb2.append(")");
                    if4.b(sb2.toString());
                    arrayList2.add(Long.valueOf(ufbVar.b));
                    ufbVar.i(true);
                }
                i++;
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            this.b.removeAll(arrayList);
            int i2 = this.a;
            gk7 a0 = gk7.a0(i2);
            a0.a.b(new u51(a0, arrayList2, b));
            yt7.f(i2).k(yt7.D5, new Object[0]);
        }
    }

    public final void d(ufb ufbVar) {
        if (ufbVar == null) {
            return;
        }
        e(ufbVar);
        ArrayList arrayList = this.b;
        arrayList.remove(ufbVar);
        byte b = 0;
        if (!ufbVar.w) {
            arrayList.add(0, ufbVar);
        }
        gt3 gt3Var = new gt3(ufbVar);
        int i = this.a;
        gk7 a0 = gk7.a0(i);
        a0.a.b(new ft3(a0, gt3Var, b));
        yt7.f(i).k(yt7.D5, new Object[0]);
    }

    public final void e(ufb ufbVar) {
        if (ufbVar == null) {
            return;
        }
        if (ufbVar.b == 0) {
            ufbVar.b = Utilities.b.nextLong();
        }
        ufbVar.d = System.currentTimeMillis();
        ufbVar.c = true;
        boolean z = ufbVar.M;
        File file = ufbVar.L;
        if (z) {
            ufbVar.L = f(file);
        } else if (file != null) {
            File w = ufb.w(this.a, ufbVar.K ? "mp4" : "jpg");
            try {
                ul.E(ufbVar.L, w);
                ufbVar.L = f(w);
                ufbVar.M = true;
            } catch (IOException e) {
                if4.g(e, true);
            }
        }
        ufbVar.Z0 = f(ufbVar.Z0);
        ufbVar.P0 = f(ufbVar.P0);
        ufbVar.O0 = f(ufbVar.O0);
    }

    public final File f(File file) {
        if (file == null) {
            return null;
        }
        if (this.g == null) {
            File file2 = new File(df4.A(4), "drafts");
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
