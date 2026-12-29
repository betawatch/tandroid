// default package

import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.LruCache;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class eaf {
    public final int a;
    public final LruCache b = new LruCache(100);
    public final HashMap c = new HashMap();

    public eaf(int i) {
        this.a = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final mre a(String str, String str2, ubf ubfVar) {
        lwd lwdVar;
        if (TextUtils.isEmpty(str2)) {
            LruCache lruCache = this.b;
            daf dafVar = (daf) lruCache.get(str);
            if (dafVar != null) {
                long j = dafVar.a;
                if (System.currentTimeMillis() - dafVar.b < 3600000) {
                    ubfVar.a(Long.valueOf(j));
                    ug4.b("resolve username from cache " + str + " " + j);
                    return null;
                }
                lruCache.remove(str);
            }
        }
        HashMap hashMap = this.c;
        ArrayList arrayList = (ArrayList) hashMap.get(str);
        if (arrayList != null) {
            arrayList.add(ubfVar);
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(ubfVar);
        hashMap.put(str, arrayList2);
        Typeface typeface = nm.a;
        try {
            Double.parseDouble(str);
            kwd kwdVar = new kwd();
            kwdVar.phone = str;
            lwdVar = kwdVar;
        } catch (NumberFormatException unused) {
            lwd lwdVar2 = new lwd();
            lwdVar2.username = str;
            if (!TextUtils.isEmpty(str2)) {
                lwdVar2.referer = str2;
            }
            lwdVar = lwdVar2;
        }
        return new mre((Object) this, (Object) str, ConnectionsManager.getInstance(this.a).sendRequest(lwdVar, new sua(this, str, (byte) 26)), (byte) 3);
    }

    public final void b(k2d k2dVar, k2d k2dVar2) {
        String str;
        if (k2dVar == null || k2dVar2 == null || (str = k2dVar.username) == null || TextUtils.equals(str, k2dVar2.username)) {
            return;
        }
        String str2 = k2dVar.username;
        LruCache lruCache = this.b;
        lruCache.remove(str2);
        String str3 = k2dVar2.username;
        if (str3 != null) {
            lruCache.put(str3, new daf(k2dVar2.id));
        }
    }
}
