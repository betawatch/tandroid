// default package

import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.LruCache;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class mee {
    public final int a;
    public final LruCache b = new LruCache(100);
    public final HashMap c = new HashMap();

    public mee(int i) {
        this.a = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ktd a(String str, String str2, ege egeVar) {
        f0d f0dVar;
        if (TextUtils.isEmpty(str2)) {
            LruCache lruCache = this.b;
            lee leeVar = (lee) lruCache.get(str);
            if (leeVar != null) {
                long j = leeVar.a;
                if (System.currentTimeMillis() - leeVar.b < 3600000) {
                    egeVar.a(Long.valueOf(j));
                    lk4.b("resolve username from cache " + str + " " + j);
                    return null;
                }
                lruCache.remove(str);
            }
        }
        HashMap hashMap = this.c;
        ArrayList arrayList = (ArrayList) hashMap.get(str);
        if (arrayList != null) {
            arrayList.add(egeVar);
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(egeVar);
        hashMap.put(str, arrayList2);
        Typeface typeface = an.a;
        try {
            Double.parseDouble(str);
            e0d e0dVar = new e0d();
            e0dVar.phone = str;
            f0dVar = e0dVar;
        } catch (NumberFormatException unused) {
            f0d f0dVar2 = new f0d();
            f0dVar2.username = str;
            if (!TextUtils.isEmpty(str2)) {
                f0dVar2.referer = str2;
            }
            f0dVar = f0dVar2;
        }
        return new ktd((Object) this, (Object) str, ConnectionsManager.getInstance(this.a).sendRequest(f0dVar, new z2b(this, str, (byte) 25)), (byte) 4);
    }

    public final void b(TLRPC.User user, TLRPC.User user2) {
        String str;
        if (user == null || user2 == null || (str = user.username) == null || TextUtils.equals(str, user2.username)) {
            return;
        }
        String str2 = user.username;
        LruCache lruCache = this.b;
        lruCache.remove(str2);
        String str3 = user2.username;
        if (str3 != null) {
            lruCache.put(str3, new lee(user2.id));
        }
    }
}
