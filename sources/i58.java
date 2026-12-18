// default package

import java.lang.reflect.Modifier;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class i58 {
    public static final Logger a = Logger.getLogger(i58.class.getName());
    public static final HashMap b = new HashMap();

    static {
        HashSet hashSet = new HashSet();
        hashSet.add(ce3.class);
        hashSet.add(l8a.class);
        hashSet.add(mh0.class);
        hashSet.add(be4.class);
        hashSet.add(h58.class);
        hashSet.add(pa9.class);
        hashSet.add(s50.class);
        hashSet.add(ce4.class);
        hashSet.add(oy3.class);
        hashSet.add(td3.class);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Class cls = (Class) it.next();
            ck3 ck3Var = (ck3) cls.getAnnotation(ck3.class);
            int[] tags = ck3Var.tags();
            int objectTypeIndication = ck3Var.objectTypeIndication();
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

    public static mh0 a(int i, ByteBuffer byteBuffer) {
        mh0 rscVar;
        int i2 = dcf.i(byteBuffer);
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
            rscVar = new rsc();
        } else {
            try {
                rscVar = (mh0) cls.newInstance();
            } catch (Exception e) {
                logger.log(Level.SEVERE, "Couldn't instantiate BaseDescriptor class " + cls + " for objectTypeIndication " + i + " and tag " + i2, (Throwable) e);
                nhc.n(e);
                return null;
            }
        }
        rscVar.a = i2;
        int a2 = dcf.a(byteBuffer.get());
        rscVar.b = a2 & v18.K1;
        int i3 = 1;
        while ((a2 >>> 7) == 1) {
            a2 = dcf.a(byteBuffer.get());
            i3++;
            rscVar.b = (rscVar.b << 7) | (a2 & v18.K1);
        }
        rscVar.c = i3;
        ByteBuffer slice = byteBuffer.slice();
        slice.limit(rscVar.b);
        rscVar.b(slice);
        byteBuffer.position(byteBuffer.position() + rscVar.b);
        return rscVar;
    }
}
