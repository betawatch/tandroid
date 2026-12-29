// default package

import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class t62 extends klh {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public t62(Object[] objArr, Object[] objArr2) {
        this.a = (byte) 0;
        this.b = objArr;
        this.c = objArr2;
    }

    @Override // klh
    public final boolean a(int i, int i2) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                Object obj3 = ((Object[]) obj)[i];
                Object obj4 = ((Object[]) obj2)[i2];
                return obj3 == obj4 || ((obj3 instanceof Integer) && obj3.equals(obj4));
            case 1:
                return ((jn3) ((ln3) obj2).R.get(i)).a == ((jn3) ((ArrayList) obj).get(i2)).a;
            case 2:
            case 3:
                return true;
            case 4:
                return b(i, i2);
            case 5:
                return true;
            default:
                return false;
        }
    }

    @Override // klh
    public final boolean b(int i, int i2) {
        zzb zzbVar;
        String str;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                Object obj3 = ((Object[]) obj2)[i];
                Object obj4 = ((Object[]) obj)[i2];
                if ((obj3 instanceof py4) && (obj4 instanceof py4)) {
                    return ((py4) obj3).d((py4) obj4);
                }
                if (obj3 != obj4) {
                    return (obj3 instanceof Integer) && obj3.equals(obj4);
                }
                return true;
            case 1:
                jn3 jn3Var = (jn3) ((ln3) obj).R.get(i);
                jn3 jn3Var2 = (jn3) ((ArrayList) obj2).get(i2);
                g0c g0cVar = jn3Var.c;
                int i3 = jn3Var.a;
                int i4 = jn3Var2.a;
                g0c g0cVar2 = jn3Var2.c;
                if (i3 == i4) {
                    if (i3 == 0) {
                        if (g0cVar != null && g0cVar2 != null && g0cVar.id == g0cVar2.id && jn3Var.h == jn3Var2.h && jn3Var.f == jn3Var2.f && jn3Var.g == jn3Var2.g) {
                            return true;
                        }
                    } else if (i3 == 14) {
                        if (g0cVar != null && g0cVar2 != null && g0cVar.id == g0cVar2.id && g0cVar.isFolder == g0cVar2.isFolder) {
                            return true;
                        }
                    } else if (i3 == 4) {
                        xnc xncVar = jn3Var.d;
                        if (xncVar != null && jn3Var2.d != null && (str = xncVar.url) != null && str.equals(str)) {
                            return true;
                        }
                    } else if (i3 == 6) {
                        zzb zzbVar2 = jn3Var.e;
                        if (zzbVar2 != null && (zzbVar = jn3Var2.e) != null && zzbVar2.user_id == zzbVar.user_id) {
                            return true;
                        }
                    } else if (i3 == 5) {
                        if (jn3Var.j == jn3Var2.j) {
                            return true;
                        }
                    } else if (i3 != 10) {
                        return true;
                    }
                }
                return false;
            case 2:
                return ((Integer) ((ArrayList) obj2).get(i)).equals(((g44) obj).n.get(i2));
            case 3:
                ni5 ni5Var = (ni5) obj;
                ArrayList arrayList = (ArrayList) obj2;
                if (i >= arrayList.size() || i2 >= ni5Var.e.size()) {
                    return false;
                }
                return ((pe2) arrayList.get(i)).equals(ni5Var.e.get(i2));
            case 4:
                return Objects.equals(((ArrayList) obj2).get(i), ((xg9) obj).n.get(i2));
            case 5:
                return ((Long) ((ArrayList) obj2).get(i)).equals(((qba) obj).z0.get(i2));
            default:
                return ((nye) ((ArrayList) obj2).get(i)).a() == ((nye) ((mye) obj).c.get(i2)).a();
        }
    }

    @Override // klh
    public final int c() {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return ((Object[]) obj).length;
            case 1:
                return ((ArrayList) this.b).size();
            case 2:
                return ((g44) obj).n.size();
            case 3:
                return ((ni5) obj).e.size();
            case 4:
                return ((xg9) obj).n.size();
            case 5:
                return ((qba) obj).z0.size();
            default:
                return ((mye) obj).c.size();
        }
    }

    @Override // klh
    public final int d() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
        }
        return ((ArrayList) obj).size();
    }

    public /* synthetic */ t62(Object obj, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = obj;
        this.b = arrayList;
    }
}
