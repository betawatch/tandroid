// default package

import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class nx2 {
    public static final String l;
    public static final String m;
    public static final String n;
    public static final String o;
    public static final String p;
    public static final String q;
    public static final String r;
    public static final String s;
    public static final String t;
    public static final String u;
    public static final String v;
    public static final String w;
    public static final String x;
    public static final String y;
    public final gc7 a;
    public final xqa b;
    public final vv8 c;
    public final vv8 d;
    public final Bundle e;
    public final Bundle f;
    public final gw8 g;
    public final r06 h;
    public final r06 i;
    public final MediaSession.Token j;
    public final up9 k;

    static {
        String str = ufe.a;
        l = "0";
        m = "1";
        n = "2";
        o = "9";
        p = "e";
        q = "d";
        r = "3";
        s = "4";
        t = "5";
        u = "6";
        v = "b";
        w = "7";
        x = "8";
        y = "c";
    }

    public nx2(gc7 gc7Var, r06 r06Var, r06 r06Var2, up9 up9Var, xqa xqaVar, vv8 vv8Var, vv8 vv8Var2, Bundle bundle, Bundle bundle2, gw8 gw8Var, MediaSession.Token token) {
        this.a = gc7Var;
        this.h = r06Var;
        this.i = r06Var2;
        this.k = up9Var;
        this.b = xqaVar;
        this.c = vv8Var;
        this.d = vv8Var2;
        this.e = bundle;
        this.f = bundle2;
        this.g = gw8Var;
        this.j = token;
    }

    public final Bundle a(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt(l, 1011001300);
        bundle.putBinder(m, this.a);
        bundle.putParcelable(n, null);
        r06 r06Var = this.h;
        boolean isEmpty = r06Var.isEmpty();
        String str = o;
        if (!isEmpty) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(r06Var.size());
            int size = r06Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = r06Var.get(i2);
                i2++;
                arrayList.add(((lr2) obj).j(i));
            }
            bundle.putParcelableArrayList(str, arrayList);
        }
        r06 r06Var2 = this.i;
        if (!r06Var2.isEmpty()) {
            if (i >= 7) {
                ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(r06Var2.size());
                int size2 = r06Var2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = r06Var2.get(i3);
                    i3++;
                    arrayList2.add(((lr2) obj2).j(i));
                }
                bundle.putParcelableArrayList(p, arrayList2);
            } else {
                up9 f = lr2.f(r06Var2);
                ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>(f.d);
                uv4 listIterator = f.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList3.add(((lr2) listIterator.next()).j(i));
                }
                bundle.putParcelableArrayList(str, arrayList3);
            }
        }
        up9 up9Var = this.k;
        if (!up9Var.isEmpty()) {
            ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>(up9Var.d);
            uv4 listIterator2 = up9Var.listIterator(0);
            while (listIterator2.hasNext()) {
                arrayList4.add(((lr2) listIterator2.next()).j(i));
            }
            bundle.putParcelableArrayList(q, arrayList4);
        }
        xqa xqaVar = this.b;
        xqaVar.getClass();
        Bundle bundle2 = new Bundle();
        ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>();
        xce it = xqaVar.a.iterator();
        while (it.hasNext()) {
            arrayList5.add(((wqa) it.next()).a());
        }
        bundle2.putParcelableArrayList(xqa.c, arrayList5);
        bundle.putBundle(r, bundle2);
        String str2 = s;
        vv8 vv8Var = this.c;
        bundle.putBundle(str2, vv8Var.b());
        String str3 = t;
        vv8 vv8Var2 = this.d;
        bundle.putBundle(str3, vv8Var2.b());
        bundle.putBundle(u, this.e);
        bundle.putBundle(v, this.f);
        bundle.putBundle(w, this.g.e(xzg.a(vv8Var, vv8Var2), false, false).f(i));
        bundle.putInt(x, 10);
        MediaSession.Token token = this.j;
        if (token != null) {
            bundle.putParcelable(y, token);
        }
        return bundle;
    }
}
