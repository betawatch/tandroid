// default package

import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ls2 {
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
    public final a17 a;
    public final n8a b;
    public final pi8 c;
    public final pi8 d;
    public final Bundle e;
    public final Bundle f;
    public final aj8 g;
    public final xp5 h;
    public final xp5 i;
    public final MediaSession.Token j;
    public final da9 k;

    static {
        String str = ojf.a;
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

    public ls2(a17 a17Var, xp5 xp5Var, xp5 xp5Var2, da9 da9Var, n8a n8aVar, pi8 pi8Var, pi8 pi8Var2, Bundle bundle, Bundle bundle2, aj8 aj8Var, MediaSession.Token token) {
        this.a = a17Var;
        this.h = xp5Var;
        this.i = xp5Var2;
        this.k = da9Var;
        this.b = n8aVar;
        this.c = pi8Var;
        this.d = pi8Var2;
        this.e = bundle;
        this.f = bundle2;
        this.g = aj8Var;
        this.j = token;
    }

    public final Bundle a(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt(l, 1011001300);
        bundle.putBinder(m, this.a);
        bundle.putParcelable(n, null);
        xp5 xp5Var = this.h;
        boolean isEmpty = xp5Var.isEmpty();
        String str = o;
        if (!isEmpty) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(xp5Var.size());
            int size = xp5Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = xp5Var.get(i2);
                i2++;
                arrayList.add(((om2) obj).j(i));
            }
            bundle.putParcelableArrayList(str, arrayList);
        }
        xp5 xp5Var2 = this.i;
        if (!xp5Var2.isEmpty()) {
            if (i >= 7) {
                ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(xp5Var2.size());
                int size2 = xp5Var2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = xp5Var2.get(i3);
                    i3++;
                    arrayList2.add(((om2) obj2).j(i));
                }
                bundle.putParcelableArrayList(p, arrayList2);
            } else {
                da9 f = om2.f(xp5Var2);
                ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>(f.d);
                sn4 listIterator = f.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList3.add(((om2) listIterator.next()).j(i));
                }
                bundle.putParcelableArrayList(str, arrayList3);
            }
        }
        da9 da9Var = this.k;
        if (!da9Var.isEmpty()) {
            ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>(da9Var.d);
            sn4 listIterator2 = da9Var.listIterator(0);
            while (listIterator2.hasNext()) {
                arrayList4.add(((om2) listIterator2.next()).j(i));
            }
            bundle.putParcelableArrayList(q, arrayList4);
        }
        n8a n8aVar = this.b;
        n8aVar.getClass();
        Bundle bundle2 = new Bundle();
        ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>();
        ugf it = n8aVar.a.iterator();
        while (it.hasNext()) {
            arrayList5.add(((m8a) it.next()).a());
        }
        bundle2.putParcelableArrayList(n8a.c, arrayList5);
        bundle.putBundle(r, bundle2);
        String str2 = s;
        pi8 pi8Var = this.c;
        bundle.putBundle(str2, pi8Var.b());
        String str3 = t;
        pi8 pi8Var2 = this.d;
        bundle.putBundle(str3, pi8Var2.b());
        bundle.putBundle(u, this.e);
        bundle.putBundle(v, this.f);
        bundle.putBundle(w, this.g.e(c4i.a(pi8Var, pi8Var2), false, false).f(i));
        bundle.putInt(x, 10);
        MediaSession.Token token = this.j;
        if (token != null) {
            bundle.putParcelable(y, token);
        }
        return bundle;
    }
}
