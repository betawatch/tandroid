// default package

import java.lang.reflect.Modifier;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class fz7 {
    public static final Logger a = Logger.getLogger(fz7.class.getName());
    public static final HashMap b = new HashMap();

    static {
        HashSet hashSet = new HashSet();
        hashSet.add(sc3.class);
        hashSet.add(w0a.class);
        hashSet.add(bh0.class);
        hashSet.add(ra4.class);
        hashSet.add(ez7.class);
        hashSet.add(v39.class);
        hashSet.add(h50.class);
        hashSet.add(sa4.class);
        hashSet.add(bw3.class);
        hashSet.add(jc3.class);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Class cls = (Class) it.next();
            nh3 nh3Var = (nh3) cls.getAnnotation(nh3.class);
            int[] tags = nh3Var.tags();
            int objectTypeIndication = nh3Var.objectTypeIndication();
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

    public static bh0 a(int i, ByteBuffer byteBuffer) {
        bh0 zjcVar;
        int i2 = i1f.i(byteBuffer);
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
            zjcVar = new zjc();
        } else {
            try {
                zjcVar = (bh0) cls.newInstance();
            } catch (Exception e) {
                logger.log(Level.SEVERE, "Couldn't instantiate BaseDescriptor class " + cls + " for objectTypeIndication " + i + " and tag " + i2, (Throwable) e);
                trb.c(e);
                return null;
            }
        }
        zjcVar.a = i2;
        int a2 = i1f.a(byteBuffer.get());
        zjcVar.b = a2 & sv7.K1;
        int i3 = 1;
        while ((a2 >>> 7) == 1) {
            a2 = i1f.a(byteBuffer.get());
            i3++;
            zjcVar.b = (zjcVar.b << 7) | (a2 & sv7.K1);
        }
        zjcVar.c = i3;
        ByteBuffer slice = byteBuffer.slice();
        slice.limit(zjcVar.b);
        zjcVar.b(slice);
        byteBuffer.position(byteBuffer.position() + zjcVar.b);
        return zjcVar;
    }
}
