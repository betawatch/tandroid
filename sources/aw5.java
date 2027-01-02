// default package

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class aw5 implements Iterable {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public aw5(HashMap hashMap) {
        this.a = (byte) 1;
        this.b = new HashMap();
        this.c = new ArrayList();
        String str = (String) hashMap.get("cookie");
        if (str != null) {
            for (String str2 : str.split(";")) {
                String[] split = str2.trim().split("=");
                if (split.length == 2) {
                    ((HashMap) this.b).put(split[0], split[1]);
                }
            }
        }
    }

    public final void c() {
        Iterator it = ((ArrayList) this.c).iterator();
        if (it.hasNext()) {
            throw tm6.m(it);
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Iterator it = ((AbstractCollection) obj).iterator();
                xl8 xl8Var = (xl8) this.c;
                it.getClass();
                return new bw5(it, xl8Var);
            default:
                return ((HashMap) obj).keySet().iterator();
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                Iterator it = iterator();
                StringBuilder sb = new StringBuilder("[");
                boolean z = true;
                while (it.hasNext()) {
                    if (!z) {
                        sb.append(", ");
                    }
                    sb.append(it.next());
                    z = false;
                }
                sb.append(']');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public aw5(AbstractCollection abstractCollection, xl8 xl8Var) {
        this.a = (byte) 0;
        this.b = abstractCollection;
        this.c = xl8Var;
    }
}
