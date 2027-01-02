// default package

import android.os.Environment;
import android.provider.MediaStore;
import java.util.ArrayList;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class iv4 {
    public static volatile iv4 n;
    public static final mg2 o = new mg2((byte) 2);
    public final jv4 b;
    public ev4 d;
    public boolean e;
    public boolean f;
    public boolean i;
    public boolean j;
    public final rz0 l;
    public volatile boolean m;
    public final lp3 a = new lp3("galleryStore", 10);
    public final ArrayList c = new ArrayList();
    public int g = -1;
    public final ArrayList h = new ArrayList();
    public final sh4 k = new sh4(this, 17);

    public iv4() {
        String str;
        rz0 rz0Var = new rz0();
        rz0Var.a = -1L;
        rz0Var.b = -4611686018427387904L;
        this.l = rz0Var;
        try {
            str = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath() + "/Camera/";
        } catch (Exception e) {
            xc4.g(e, true);
            str = null;
        }
        this.b = new jv4(new r17(a.b), new dv4(md6.M0(2131754252, null), md6.M0(2131754245, null), md6.M0(2131754240, null), md6.M0(2131748830, null), o), str);
    }

    public static iv4 a() {
        iv4 iv4Var;
        iv4 iv4Var2 = n;
        if (iv4Var2 != null) {
            return iv4Var2;
        }
        synchronized (iv4.class) {
            iv4Var = n;
            if (iv4Var == null) {
                iv4Var = new iv4();
                n = iv4Var;
            }
        }
        return iv4Var;
    }

    public final void b(int i) {
        int i2 = 1;
        this.e = true;
        if (!this.j) {
            this.j = true;
            z33 z33Var = new z33(this, (byte) 1);
            try {
                a.b.getContentResolver().registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, true, z33Var);
                a.b.getContentResolver().registerContentObserver(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, z33Var);
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
        if (this.d == null && !this.f) {
            i2 = 2;
        }
        d(i2, i);
    }

    public final void c(hv4 hv4Var) {
        this.c.remove(hv4Var);
    }

    public final void d(int i, int i2) {
        if (i2 != 0) {
            Integer valueOf = Integer.valueOf(i2);
            ArrayList arrayList = this.h;
            if (!arrayList.contains(valueOf)) {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        this.g = Math.max(this.g, i);
        if (this.f) {
            return;
        }
        e();
    }

    public final void e() {
        int i = this.g;
        if (i < 0) {
            return;
        }
        this.g = -1;
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int[] iArr = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = ((Integer) arrayList.get(i2)).intValue();
        }
        arrayList.clear();
        this.f = true;
        this.a.postRunnable(new h87((Object) this, i, (Object) this.d, this.c.toArray(new hv4[0]), (Object) iArr, (byte) 15));
    }
}
