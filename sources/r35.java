// default package

import android.os.Environment;
import android.provider.MediaStore;
import java.util.ArrayList;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class r35 {
    public static volatile r35 n;
    public static final fl2 o = new fl2((byte) 2);
    public final s35 b;
    public n35 d;
    public boolean e;
    public boolean f;
    public boolean i;
    public boolean j;
    public final i11 l;
    public volatile boolean m;
    public final jv3 a = new jv3("galleryStore", 10);
    public final ArrayList c = new ArrayList();
    public int g = -1;
    public final ArrayList h = new ArrayList();
    public final ap4 k = new ap4(this, 18);

    public r35() {
        String str;
        i11 i11Var = new i11();
        i11Var.a = -1L;
        i11Var.b = -4611686018427387904L;
        this.l = i11Var;
        try {
            str = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath() + "/Camera/";
        } catch (Exception e) {
            lk4.g(e, true);
            str = null;
        }
        this.b = new s35(new yc7(a.b), new m35(oo6.M0(2131754252, null), oo6.M0(2131754245, null), oo6.M0(2131754240, null), oo6.M0(2131748830, null), o), str);
    }

    public static r35 a() {
        r35 r35Var;
        r35 r35Var2 = n;
        if (r35Var2 != null) {
            return r35Var2;
        }
        synchronized (r35.class) {
            r35Var = n;
            if (r35Var == null) {
                r35Var = new r35();
                n = r35Var;
            }
        }
        return r35Var;
    }

    public final void b(int i) {
        int i2 = 1;
        this.e = true;
        if (!this.j) {
            this.j = true;
            l93 l93Var = new l93(this, (byte) 1);
            try {
                a.b.getContentResolver().registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, true, l93Var);
                a.b.getContentResolver().registerContentObserver(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, l93Var);
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
        if (this.d == null && !this.f) {
            i2 = 2;
        }
        d(i2, i);
    }

    public final void c(q35 q35Var) {
        this.c.remove(q35Var);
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
        this.a.postRunnable(new ek7((Object) this, i, (Object) this.d, this.c.toArray(new q35[0]), (Object) iArr, (byte) 15));
    }
}
