// default package

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class qx3 {
    public final int a;
    public final ArrayList b = new ArrayList();
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public File g;

    public qx3(int i) {
        this.a = i;
        if (this.e || this.f) {
            return;
        }
        this.f = true;
        mx3 mx3Var = new mx3(this, (byte) 0);
        ms7 b0 = ms7.b0(i);
        b0.a.b(new an7((Object) b0, true, (Object) mx3Var, (byte) 18));
    }

    public final void a(px3 px3Var) {
        String str;
        StringBuilder sb;
        long j;
        int i = this.a;
        ms7 b0 = ms7.b0(i);
        StringBuilder sb2 = new StringBuilder("StoryDraft append ");
        sb2.append(px3Var.a);
        sb2.append(" (edit=");
        sb2.append(px3Var.G);
        if (px3Var.G) {
            StringBuilder sb3 = new StringBuilder(", storyId=");
            sb3.append(px3Var.H);
            sb3.append(", ");
            if (px3Var.J != 0) {
                sb = new StringBuilder("documentId=");
                j = px3Var.J;
            } else {
                sb = new StringBuilder("photoId=");
                j = px3Var.K;
            }
            sb.append(j);
            sb3.append(sb.toString());
            sb3.append(", expireDate=");
            sb3.append(px3Var.L);
            str = sb3.toString();
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append(", now=");
        sb2.append(System.currentTimeMillis());
        sb2.append(")");
        lk4.b(sb2.toString());
        b0.a.b(new ox3(b0, px3Var, (byte) 1));
        q28.f(i).k(q28.H5, new Object[0]);
    }

    public final void b(vqb vqbVar) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(vqbVar);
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
                vqb vqbVar = (vqb) arrayList.get(i);
                if (vqbVar != null) {
                    StringBuilder sb2 = new StringBuilder("StoryDraft delete ");
                    sb2.append(vqbVar.b);
                    sb2.append(" (edit=");
                    sb2.append(vqbVar.g);
                    if (vqbVar.g) {
                        StringBuilder sb3 = new StringBuilder(", storyId=");
                        sb3.append(vqbVar.f);
                        sb3.append(", ");
                        if (vqbVar.H != 0) {
                            sb = new StringBuilder("documentId=");
                            j = vqbVar.H;
                        } else {
                            sb = new StringBuilder("photoId=");
                            j = vqbVar.I;
                        }
                        sb.append(j);
                        sb3.append(sb.toString());
                        sb3.append(", expireDate=");
                        sb3.append(vqbVar.J);
                        str = sb3.toString();
                    } else {
                        str = "";
                    }
                    sb2.append(str);
                    sb2.append(", now=");
                    sb2.append(System.currentTimeMillis());
                    sb2.append(")");
                    lk4.b(sb2.toString());
                    arrayList2.add(Long.valueOf(vqbVar.b));
                    vqbVar.i(true);
                }
                i++;
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            this.b.removeAll(arrayList);
            int i2 = this.a;
            ms7 b0 = ms7.b0(i2);
            b0.a.b(new j71(b0, arrayList2, b));
            q28.f(i2).k(q28.H5, new Object[0]);
        }
    }

    public final void d(vqb vqbVar) {
        if (vqbVar == null) {
            return;
        }
        e(vqbVar);
        ArrayList arrayList = this.b;
        arrayList.remove(vqbVar);
        byte b = 0;
        if (!vqbVar.w) {
            arrayList.add(0, vqbVar);
        }
        px3 px3Var = new px3(vqbVar);
        int i = this.a;
        ms7 b0 = ms7.b0(i);
        b0.a.b(new ox3(b0, px3Var, b));
        q28.f(i).k(q28.H5, new Object[0]);
    }

    public final void e(vqb vqbVar) {
        if (vqbVar == null) {
            return;
        }
        if (vqbVar.b == 0) {
            vqbVar.b = Utilities.b.nextLong();
        }
        vqbVar.d = System.currentTimeMillis();
        vqbVar.c = true;
        boolean z = vqbVar.M;
        File file = vqbVar.L;
        if (z) {
            vqbVar.L = f(file);
        } else if (file != null) {
            File w = vqb.w(this.a, vqbVar.K ? "mp4" : "jpg");
            try {
                an.E(vqbVar.L, w);
                vqbVar.L = f(w);
                vqbVar.M = true;
            } catch (IOException e) {
                lk4.g(e, true);
            }
        }
        vqbVar.Z0 = f(vqbVar.Z0);
        vqbVar.P0 = f(vqbVar.P0);
        vqbVar.O0 = f(vqbVar.O0);
    }

    public final File f(File file) {
        if (file == null) {
            return null;
        }
        if (this.g == null) {
            File file2 = new File(gk4.B(4), "drafts");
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
