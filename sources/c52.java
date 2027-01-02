// default package

import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class c52 extends yth {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public c52(Object[] objArr, Object[] objArr2) {
        this.a = (byte) 0;
        this.b = objArr;
        this.c = objArr2;
    }

    @Override // yth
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
                return ((mk3) ((ok3) obj2).R.get(i)).a == ((mk3) ((ArrayList) obj).get(i2)).a;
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

    @Override // yth
    public final boolean b(int i, int i2) {
        ppb ppbVar;
        String str;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                Object obj3 = ((Object[]) obj2)[i];
                Object obj4 = ((Object[]) obj)[i2];
                if ((obj3 instanceof fu4) && (obj4 instanceof fu4)) {
                    return ((fu4) obj3).d((fu4) obj4);
                }
                if (obj3 != obj4) {
                    return (obj3 instanceof Integer) && obj3.equals(obj4);
                }
                return true;
            case 1:
                mk3 mk3Var = (mk3) ((ok3) obj).R.get(i);
                mk3 mk3Var2 = (mk3) ((ArrayList) obj2).get(i2);
                krb krbVar = mk3Var.c;
                int i3 = mk3Var.a;
                int i4 = mk3Var2.a;
                krb krbVar2 = mk3Var2.c;
                if (i3 == i4) {
                    if (i3 == 0) {
                        if (krbVar != null && krbVar2 != null && krbVar.id == krbVar2.id && mk3Var.h == mk3Var2.h && mk3Var.f == mk3Var2.f && mk3Var.g == mk3Var2.g) {
                            return true;
                        }
                    } else if (i3 == 14) {
                        if (krbVar != null && krbVar2 != null && krbVar.id == krbVar2.id && krbVar.isFolder == krbVar2.isFolder) {
                            return true;
                        }
                    } else if (i3 == 4) {
                        jqc jqcVar = mk3Var.d;
                        if (jqcVar != null && mk3Var2.d != null && (str = jqcVar.url) != null && str.equals(str)) {
                            return true;
                        }
                    } else if (i3 == 6) {
                        ppb ppbVar2 = mk3Var.e;
                        if (ppbVar2 != null && (ppbVar = mk3Var2.e) != null && ppbVar2.user_id == ppbVar.user_id) {
                            return true;
                        }
                    } else if (i3 == 5) {
                        if (mk3Var.j == mk3Var2.j) {
                            return true;
                        }
                    } else if (i3 != 10) {
                        return true;
                    }
                }
                return false;
            case 2:
                return ((Integer) ((ArrayList) obj2).get(i)).equals(((u04) obj).n.get(i2));
            case 3:
                sd5 sd5Var = (sd5) obj;
                ArrayList arrayList = (ArrayList) obj2;
                if (i >= arrayList.size() || i2 >= sd5Var.e.size()) {
                    return false;
                }
                return ((kc2) arrayList.get(i)).equals(sd5Var.e.get(i2));
            case 4:
                return Objects.equals(((ArrayList) obj2).get(i), ((v79) obj).n.get(i2));
            case 5:
                return ((Long) ((ArrayList) obj2).get(i)).equals(((d1a) obj).z0.get(i2));
            default:
                return ((z6f) ((ArrayList) obj2).get(i)).a() == ((z6f) ((ArrayList) ((oq0) obj).d).get(i2)).a();
        }
    }

    @Override // yth
    public final int c() {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return ((Object[]) obj).length;
            case 1:
                return ((ArrayList) this.b).size();
            case 2:
                return ((u04) obj).n.size();
            case 3:
                return ((sd5) obj).e.size();
            case 4:
                return ((v79) obj).n.size();
            case 5:
                return ((d1a) obj).z0.size();
            default:
                return ((ArrayList) ((oq0) obj).d).size();
        }
    }

    @Override // yth
    public final int d() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
        }
        return ((ArrayList) obj).size();
    }

    public /* synthetic */ c52(Object obj, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = obj;
        this.b = arrayList;
    }
}
