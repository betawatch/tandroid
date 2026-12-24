// default package

import java.util.NoSuchElementException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class k1f {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(jq4 jq4Var, oz2 oz2Var) {
        ar4 ar4Var;
        int i;
        kf3 kf3Var;
        mj9 mj9Var;
        j1 e;
        zq4 zq4Var;
        Object obj;
        if (oz2Var instanceof ar4) {
            ar4Var = (ar4) oz2Var;
            int i2 = ar4Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ar4Var.d = i2 - TLObject.FLAG_31;
                Object obj2 = ar4Var.c;
                i = ar4Var.d;
                kf3Var = hud.c;
                if (i != 0) {
                    jcf.b(obj2);
                    mj9 mj9Var2 = new mj9();
                    mj9Var2.a = kf3Var;
                    zq4 zq4Var2 = new zq4(mj9Var2, (byte) 0);
                    try {
                        ar4Var.a = mj9Var2;
                        ar4Var.b = zq4Var2;
                        ar4Var.d = 1;
                        Object e2 = jq4Var.e(zq4Var2, ar4Var);
                        Object obj3 = j03.a;
                        if (e2 == obj3) {
                            return obj3;
                        }
                        mj9Var = mj9Var2;
                    } catch (j1 e3) {
                        mj9Var = mj9Var2;
                        e = e3;
                        zq4Var = zq4Var2;
                        if (e.a != zq4Var) {
                            throw e;
                        }
                        obj = mj9Var.a;
                        if (obj == kf3Var) {
                        }
                    }
                } else {
                    if (i != 1) {
                        cub.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    zq4Var = ar4Var.b;
                    mj9Var = ar4Var.a;
                    try {
                        jcf.b(obj2);
                    } catch (j1 e4) {
                        e = e4;
                        if (e.a != zq4Var) {
                        }
                        obj = mj9Var.a;
                        if (obj == kf3Var) {
                        }
                    }
                }
                obj = mj9Var.a;
                if (obj == kf3Var) {
                    return obj;
                }
                throw new NoSuchElementException("Expected at least one element");
            }
        }
        ar4Var = new ar4(oz2Var);
        Object obj22 = ar4Var.c;
        i = ar4Var.d;
        kf3Var = hud.c;
        if (i != 0) {
        }
        obj = mj9Var.a;
        if (obj == kf3Var) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(jq4 jq4Var, oz2 oz2Var) {
        br4 br4Var;
        int i;
        mj9 mj9Var;
        j1 e;
        zq4 zq4Var;
        if (oz2Var instanceof br4) {
            br4Var = (br4) oz2Var;
            int i2 = br4Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                br4Var.d = i2 - TLObject.FLAG_31;
                Object obj = br4Var.c;
                i = br4Var.d;
                if (i != 0) {
                    jcf.b(obj);
                    mj9 mj9Var2 = new mj9();
                    zq4 zq4Var2 = new zq4(mj9Var2, (byte) 1);
                    try {
                        br4Var.a = mj9Var2;
                        br4Var.b = zq4Var2;
                        br4Var.d = 1;
                        Object e2 = jq4Var.e(zq4Var2, br4Var);
                        Object obj2 = j03.a;
                        if (e2 == obj2) {
                            return obj2;
                        }
                        mj9Var = mj9Var2;
                    } catch (j1 e3) {
                        mj9Var = mj9Var2;
                        e = e3;
                        zq4Var = zq4Var2;
                        if (e.a != zq4Var) {
                        }
                        return mj9Var.a;
                    }
                } else {
                    if (i != 1) {
                        cub.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    zq4Var = br4Var.b;
                    mj9Var = br4Var.a;
                    try {
                        jcf.b(obj);
                    } catch (j1 e4) {
                        e = e4;
                        if (e.a != zq4Var) {
                            throw e;
                        }
                        return mj9Var.a;
                    }
                }
                return mj9Var.a;
            }
        }
        br4Var = new br4(oz2Var);
        Object obj3 = br4Var.c;
        i = br4Var.d;
        if (i != 0) {
        }
        return mj9Var.a;
    }
}
