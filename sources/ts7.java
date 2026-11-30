// default package

import java.lang.reflect.Modifier;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class ts7 {
    public static final Logger a = Logger.getLogger(ts7.class.getName());
    public static final HashMap b = new HashMap();

    static {
        HashSet hashSet = new HashSet();
        hashSet.add(ga3.class);
        hashSet.add(iu9.class);
        hashSet.add(tf0.class);
        hashSet.add(b84.class);
        hashSet.add(ss7.class);
        hashSet.add(vw8.class);
        hashSet.add(y30.class);
        hashSet.add(c84.class);
        hashSet.add(kt3.class);
        hashSet.add(x93.class);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Class cls = (Class) it.next();
            bf3 bf3Var = (bf3) cls.getAnnotation(bf3.class);
            int[] tags = bf3Var.tags();
            int objectTypeIndication = bf3Var.objectTypeIndication();
            Map map = (Map) b.get(Integer.valueOf(objectTypeIndication));
            if (map == null) {
                map = new HashMap();
            }
            for (int i : tags) {
                map.put(Integer.valueOf(i), cls);
            }
            b.put(Integer.valueOf(objectTypeIndication), map);
        }
    }

    public static tf0 a(int i, ByteBuffer byteBuffer) {
        tf0 iccVar;
        int i2 = wse.i(byteBuffer);
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = b;
        Map map = (Map) hashMap.get(valueOf);
        if (map == null) {
            map = (Map) hashMap.get(-1);
        }
        Class cls = (Class) map.get(Integer.valueOf(i2));
        Logger logger = a;
        if (cls == null || cls.isInterface() || Modifier.isAbstract(cls.getModifiers())) {
            logger.warning("No ObjectDescriptor found for objectTypeIndication " + Integer.toHexString(i) + " and tag " + Integer.toHexString(i2) + " found: " + cls);
            iccVar = new icc();
        } else {
            try {
                iccVar = (tf0) cls.newInstance();
            } catch (Exception e) {
                logger.log(Level.SEVERE, "Couldn't instantiate BaseDescriptor class " + cls + " for objectTypeIndication " + i + " and tag " + i2, (Throwable) e);
                wtb.m(e);
                return null;
            }
        }
        iccVar.a = i2;
        int a2 = wse.a(byteBuffer.get());
        iccVar.b = a2 & ep7.K1;
        int i3 = 1;
        while ((a2 >>> 7) == 1) {
            a2 = wse.a(byteBuffer.get());
            i3++;
            iccVar.b = (iccVar.b << 7) | (a2 & ep7.K1);
        }
        iccVar.c = i3;
        ByteBuffer slice = byteBuffer.slice();
        slice.limit(iccVar.b);
        iccVar.b(slice);
        byteBuffer.position(byteBuffer.position() + iccVar.b);
        return iccVar;
    }
}
