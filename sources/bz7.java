// default package

import java.lang.reflect.Modifier;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class bz7 {
    public static final Logger a = Logger.getLogger(bz7.class.getName());
    public static final HashMap b = new HashMap();

    static {
        HashSet hashSet = new HashSet();
        hashSet.add(sc3.class);
        hashSet.add(s0a.class);
        hashSet.add(bh0.class);
        hashSet.add(oa4.class);
        hashSet.add(az7.class);
        hashSet.add(r39.class);
        hashSet.add(h50.class);
        hashSet.add(pa4.class);
        hashSet.add(yv3.class);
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
        bh0 qjcVar;
        int i2 = w0f.i(byteBuffer);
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
            qjcVar = new qjc();
        } else {
            try {
                qjcVar = (bh0) cls.newInstance();
            } catch (Exception e) {
                logger.log(Level.SEVERE, "Couldn't instantiate BaseDescriptor class " + cls + " for objectTypeIndication " + i + " and tag " + i2, (Throwable) e);
                irb.c(e);
                return null;
            }
        }
        qjcVar.a = i2;
        int a2 = w0f.a(byteBuffer.get());
        qjcVar.b = a2 & ov7.K1;
        int i3 = 1;
        while ((a2 >>> 7) == 1) {
            a2 = w0f.a(byteBuffer.get());
            i3++;
            qjcVar.b = (qjcVar.b << 7) | (a2 & ov7.K1);
        }
        qjcVar.c = i3;
        ByteBuffer slice = byteBuffer.slice();
        slice.limit(qjcVar.b);
        qjcVar.b(slice);
        byteBuffer.position(byteBuffer.position() + qjcVar.b);
        return qjcVar;
    }
}
