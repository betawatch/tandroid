// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class iw6 {
    public final re3 a;

    public iw6(lod lodVar, nod nodVar, xz8 xz8Var) {
        this.a = new re3((Object) lodVar, (Object) nodVar, (Object) xz8Var, (byte) 20);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int a(re3 re3Var, Object obj, Object obj2) {
        int i;
        int size;
        int h;
        nod nodVar;
        int size2;
        int h2;
        lod lodVar = (lod) re3Var.b;
        int i2 = gi4.c;
        int i3 = 1;
        int g = mo2.g(1);
        mod modVar = pod.d;
        if (lodVar == modVar) {
            g <<= 1;
        }
        switch (lodVar.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                i = 8;
                int i4 = i + g;
                nodVar = (nod) re3Var.c;
                int g2 = mo2.g(2);
                if (nodVar == modVar) {
                    g2 <<= 1;
                }
                switch (nodVar.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        i3 = 8;
                        break;
                    case 1:
                        ((Float) obj2).getClass();
                        i3 = 4;
                        break;
                    case 2:
                        i3 = mo2.i(((Long) obj2).longValue());
                        break;
                    case 3:
                        i3 = mo2.i(((Long) obj2).longValue());
                        break;
                    case 4:
                        i3 = mo2.i(((Integer) obj2).intValue());
                        break;
                    case 5:
                        ((Long) obj2).getClass();
                        i3 = 8;
                        break;
                    case 6:
                        ((Integer) obj2).getClass();
                        i3 = 4;
                        break;
                    case 7:
                        ((Boolean) obj2).getClass();
                        break;
                    case 8:
                        if (obj2 instanceof q71) {
                            size2 = ((q71) obj2).size();
                            h2 = mo2.h(size2);
                            i3 = h2 + size2;
                            break;
                        } else {
                            i3 = mo2.f((String) obj2);
                        }
                    case 9:
                        i3 = ((d35) ((p3) obj2)).a(null);
                        break;
                    case 10:
                        size2 = ((d35) ((p3) obj2)).a(null);
                        h2 = mo2.h(size2);
                        i3 = h2 + size2;
                        break;
                    case 11:
                        if (obj2 instanceof q71) {
                            size2 = ((q71) obj2).size();
                            h2 = mo2.h(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            h2 = mo2.h(size2);
                        }
                        i3 = h2 + size2;
                        break;
                    case 12:
                        i3 = mo2.h(((Integer) obj2).intValue());
                        break;
                    case 13:
                        i3 = mo2.i(((Integer) obj2).intValue());
                        break;
                    case 14:
                        ((Integer) obj2).getClass();
                        i3 = 4;
                        break;
                    case 15:
                        ((Long) obj2).getClass();
                        i3 = 8;
                        break;
                    case 16:
                        int intValue = ((Integer) obj2).intValue();
                        i3 = mo2.h((intValue << 1) ^ (intValue >> 31));
                        break;
                    case 17:
                        long longValue = ((Long) obj2).longValue();
                        i3 = mo2.i((longValue << 1) ^ (longValue >> 63));
                        break;
                    default:
                        cq4.i("There is no way to get here, but the compiler thinks otherwise.");
                        break;
                }
            case 1:
                ((Float) obj).getClass();
                i = 4;
                int i42 = i + g;
                nodVar = (nod) re3Var.c;
                int g22 = mo2.g(2);
                if (nodVar == modVar) {
                }
                switch (nodVar.ordinal()) {
                }
            case 2:
                i = mo2.i(((Long) obj).longValue());
                int i422 = i + g;
                nodVar = (nod) re3Var.c;
                int g222 = mo2.g(2);
                if (nodVar == modVar) {
                }
                switch (nodVar.ordinal()) {
                }
            case 3:
                i = mo2.i(((Long) obj).longValue());
                int i4222 = i + g;
                nodVar = (nod) re3Var.c;
                int g2222 = mo2.g(2);
                if (nodVar == modVar) {
                }
                switch (nodVar.ordinal()) {
                }
            case 4:
                i = mo2.i(((Integer) obj).intValue());
                int i42222 = i + g;
                nodVar = (nod) re3Var.c;
                int g22222 = mo2.g(2);
                if (nodVar == modVar) {
                }
                switch (nodVar.ordinal()) {
                }
            case 5:
                ((Long) obj).getClass();
                i = 8;
                int i422222 = i + g;
                nodVar = (nod) re3Var.c;
                int g222222 = mo2.g(2);
                if (nodVar == modVar) {
                }
                switch (nodVar.ordinal()) {
                }
            case 6:
                ((Integer) obj).getClass();
                i = 4;
                int i4222222 = i + g;
                nodVar = (nod) re3Var.c;
                int g2222222 = mo2.g(2);
                if (nodVar == modVar) {
                }
                switch (nodVar.ordinal()) {
                }
            case 7:
                ((Boolean) obj).getClass();
                i = 1;
                int i42222222 = i + g;
                nodVar = (nod) re3Var.c;
                int g22222222 = mo2.g(2);
                if (nodVar == modVar) {
                }
                switch (nodVar.ordinal()) {
                }
            case 8:
                if (obj instanceof q71) {
                    size = ((q71) obj).size();
                    h = mo2.h(size);
                    i = size + h;
                    int i422222222 = i + g;
                    nodVar = (nod) re3Var.c;
                    int g222222222 = mo2.g(2);
                    if (nodVar == modVar) {
                    }
                    switch (nodVar.ordinal()) {
                    }
                } else {
                    i = mo2.f((String) obj);
                    int i4222222222 = i + g;
                    nodVar = (nod) re3Var.c;
                    int g2222222222 = mo2.g(2);
                    if (nodVar == modVar) {
                    }
                    switch (nodVar.ordinal()) {
                    }
                }
            case 9:
                i = ((d35) ((p3) obj)).a(null);
                int i42222222222 = i + g;
                nodVar = (nod) re3Var.c;
                int g22222222222 = mo2.g(2);
                if (nodVar == modVar) {
                }
                switch (nodVar.ordinal()) {
                }
            case 10:
                size = ((d35) ((p3) obj)).a(null);
                h = mo2.h(size);
                i = size + h;
                int i422222222222 = i + g;
                nodVar = (nod) re3Var.c;
                int g222222222222 = mo2.g(2);
                if (nodVar == modVar) {
                }
                switch (nodVar.ordinal()) {
                }
            case 11:
                if (obj instanceof q71) {
                    size = ((q71) obj).size();
                    h = mo2.h(size);
                } else {
                    size = ((byte[]) obj).length;
                    h = mo2.h(size);
                }
                i = size + h;
                int i4222222222222 = i + g;
                nodVar = (nod) re3Var.c;
                int g2222222222222 = mo2.g(2);
                if (nodVar == modVar) {
                }
                switch (nodVar.ordinal()) {
                }
            case 12:
                i = mo2.h(((Integer) obj).intValue());
                int i42222222222222 = i + g;
                nodVar = (nod) re3Var.c;
                int g22222222222222 = mo2.g(2);
                if (nodVar == modVar) {
                }
                switch (nodVar.ordinal()) {
                }
            case 13:
                i = mo2.i(((Integer) obj).intValue());
                int i422222222222222 = i + g;
                nodVar = (nod) re3Var.c;
                int g222222222222222 = mo2.g(2);
                if (nodVar == modVar) {
                }
                switch (nodVar.ordinal()) {
                }
            case 14:
                ((Integer) obj).getClass();
                i = 4;
                int i4222222222222222 = i + g;
                nodVar = (nod) re3Var.c;
                int g2222222222222222 = mo2.g(2);
                if (nodVar == modVar) {
                }
                switch (nodVar.ordinal()) {
                }
            case 15:
                ((Long) obj).getClass();
                i = 8;
                int i42222222222222222 = i + g;
                nodVar = (nod) re3Var.c;
                int g22222222222222222 = mo2.g(2);
                if (nodVar == modVar) {
                }
                switch (nodVar.ordinal()) {
                }
            case 16:
                int intValue2 = ((Integer) obj).intValue();
                i = mo2.h((intValue2 << 1) ^ (intValue2 >> 31));
                int i422222222222222222 = i + g;
                nodVar = (nod) re3Var.c;
                int g222222222222222222 = mo2.g(2);
                if (nodVar == modVar) {
                }
                switch (nodVar.ordinal()) {
                }
            case 17:
                long longValue2 = ((Long) obj).longValue();
                i = mo2.i((longValue2 << 1) ^ (longValue2 >> 63));
                int i4222222222222222222 = i + g;
                nodVar = (nod) re3Var.c;
                int g2222222222222222222 = mo2.g(2);
                if (nodVar == modVar) {
                }
                switch (nodVar.ordinal()) {
                }
            default:
                cq4.i("There is no way to get here, but the compiler thinks otherwise.");
                break;
        }
        return 0;
    }
}
