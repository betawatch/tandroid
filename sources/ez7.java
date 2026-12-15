// default package

import java.lang.reflect.Modifier;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class ez7 {
    public static final Logger a = Logger.getLogger(ez7.class.getName());
    public static final HashMap b = new HashMap();

    static {
        HashSet hashSet = new HashSet();
        hashSet.add(sc3.class);
        hashSet.add(v0a.class);
        hashSet.add(bh0.class);
        hashSet.add(qa4.class);
        hashSet.add(dz7.class);
        hashSet.add(u39.class);
        hashSet.add(h50.class);
        hashSet.add(ra4.class);
        hashSet.add(aw3.class);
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
        bh0 xjcVar;
        int i2 = g1f.i(byteBuffer);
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
            xjcVar = new xjc();
        } else {
            try {
                xjcVar = (bh0) cls.newInstance();
            } catch (Exception e) {
                logger.log(Level.SEVERE, "Couldn't instantiate BaseDescriptor class " + cls + " for objectTypeIndication " + i + " and tag " + i2, (Throwable) e);
                prb.c(e);
                return null;
            }
        }
        xjcVar.a = i2;
        int a2 = g1f.a(byteBuffer.get());
        xjcVar.b = a2 & rv7.K1;
        int i3 = 1;
        while ((a2 >>> 7) == 1) {
            a2 = g1f.a(byteBuffer.get());
            i3++;
            xjcVar.b = (xjcVar.b << 7) | (a2 & rv7.K1);
        }
        xjcVar.c = i3;
        ByteBuffer slice = byteBuffer.slice();
        slice.limit(xjcVar.b);
        xjcVar.b(slice);
        byteBuffer.position(byteBuffer.position() + xjcVar.b);
        return xjcVar;
    }
}
