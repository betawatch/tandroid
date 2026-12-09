// default package

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Parcelable;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class qsa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ ol9 c;
    public final /* synthetic */ ShortcutInfoCompatSaverImpl d;

    public /* synthetic */ qsa(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, ArrayList arrayList, ol9 ol9Var, byte b) {
        this.a = b;
        this.d = shortcutInfoCompatSaverImpl;
        this.b = arrayList;
        this.c = ol9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0035, code lost:
    
        if (r9 != 5) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0117 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        String str2;
        nsa nsaVar;
        ve8[] ve8VarArr;
        PersistableBundle persistableBundle;
        byte b = this.a;
        ol9 ol9Var = this.c;
        ArrayList arrayList = this.b;
        ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = this.d;
        switch (b) {
            case 0:
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    String str3 = (String) obj;
                    shortcutInfoCompatSaverImpl.b.remove(str3);
                    qd6 qd6Var = (qd6) shortcutInfoCompatSaverImpl.c.remove(str3);
                    if (qd6Var != null) {
                        qd6Var.cancel(false);
                    }
                }
                shortcutInfoCompatSaverImpl.h(ol9Var);
                break;
            default:
                int size2 = arrayList.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    nsa nsaVar2 = (nsa) obj2;
                    Set set = nsaVar2.j;
                    if (set != null && !set.isEmpty()) {
                        IconCompat iconCompat = nsaVar2.h;
                        if (iconCompat != null) {
                            int i3 = iconCompat.i();
                            if (i3 != 1) {
                                if (i3 == 2) {
                                    str = shortcutInfoCompatSaverImpl.a.getResources().getResourceName(iconCompat.g());
                                    str2 = null;
                                    nsaVar = new nsa();
                                    nsaVar.a = nsaVar2.a;
                                    nsaVar.b = nsaVar2.b;
                                    Intent[] intentArr = nsaVar2.c;
                                    nsaVar.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                                    nsaVar.d = nsaVar2.d;
                                    nsaVar.e = nsaVar2.e;
                                    nsaVar.f = nsaVar2.f;
                                    nsaVar.g = nsaVar2.g;
                                    nsaVar.h = nsaVar2.h;
                                    nsaVar.k = nsaVar2.k;
                                    nsaVar.l = nsaVar2.l;
                                    nsaVar.m = nsaVar2.m;
                                    ve8VarArr = nsaVar2.i;
                                    if (ve8VarArr != null) {
                                        nsaVar.i = (ve8[]) Arrays.copyOf(ve8VarArr, ve8VarArr.length);
                                    }
                                    if (nsaVar2.j != null) {
                                        nsaVar.j = new HashSet(nsaVar2.j);
                                    }
                                    persistableBundle = nsaVar2.n;
                                    if (persistableBundle != null) {
                                        nsaVar.n = persistableBundle;
                                    }
                                    nsaVar.h = null;
                                    if (TextUtils.isEmpty(nsaVar.e)) {
                                        jh6.j("Shortcut must have a non-empty label");
                                        break;
                                    } else {
                                        Intent[] intentArr2 = nsaVar.c;
                                        if (intentArr2 == null || intentArr2.length == 0) {
                                            jh6.j("Shortcut must have an intent");
                                            break;
                                        } else {
                                            tsa tsaVar = new tsa(nsaVar, str, str2);
                                            Bitmap f = str2 != null ? nsaVar2.h.f() : null;
                                            String str4 = nsaVar2.b;
                                            shortcutInfoCompatSaverImpl.b.put(str4, tsaVar);
                                            if (f != null) {
                                                qzd qzdVar = new qzd((Object) shortcutInfoCompatSaverImpl, (Parcelable) f, (Object) str2, (byte) 11);
                                                ol9 ol9Var2 = new ol9();
                                                shortcutInfoCompatSaverImpl.e.submit(new iw4((Object) ol9Var2, (Object) qzdVar, (byte) 14));
                                                qd6 qd6Var2 = (qd6) shortcutInfoCompatSaverImpl.c.put(str4, ol9Var2);
                                                if (qd6Var2 != null) {
                                                    qd6Var2.cancel(false);
                                                }
                                                ol9Var2.b(new f02(this, str4, ol9Var2, (byte) 3), shortcutInfoCompatSaverImpl.d);
                                            }
                                        }
                                    }
                                } else {
                                    break;
                                }
                            }
                            str2 = new File(shortcutInfoCompatSaverImpl.g, UUID.randomUUID().toString()).getAbsolutePath();
                            str = null;
                            nsaVar = new nsa();
                            nsaVar.a = nsaVar2.a;
                            nsaVar.b = nsaVar2.b;
                            Intent[] intentArr3 = nsaVar2.c;
                            nsaVar.c = (Intent[]) Arrays.copyOf(intentArr3, intentArr3.length);
                            nsaVar.d = nsaVar2.d;
                            nsaVar.e = nsaVar2.e;
                            nsaVar.f = nsaVar2.f;
                            nsaVar.g = nsaVar2.g;
                            nsaVar.h = nsaVar2.h;
                            nsaVar.k = nsaVar2.k;
                            nsaVar.l = nsaVar2.l;
                            nsaVar.m = nsaVar2.m;
                            ve8VarArr = nsaVar2.i;
                            if (ve8VarArr != null) {
                            }
                            if (nsaVar2.j != null) {
                            }
                            persistableBundle = nsaVar2.n;
                            if (persistableBundle != null) {
                            }
                            nsaVar.h = null;
                            if (TextUtils.isEmpty(nsaVar.e)) {
                            }
                        }
                        str = null;
                        str2 = null;
                        nsaVar = new nsa();
                        nsaVar.a = nsaVar2.a;
                        nsaVar.b = nsaVar2.b;
                        Intent[] intentArr32 = nsaVar2.c;
                        nsaVar.c = (Intent[]) Arrays.copyOf(intentArr32, intentArr32.length);
                        nsaVar.d = nsaVar2.d;
                        nsaVar.e = nsaVar2.e;
                        nsaVar.f = nsaVar2.f;
                        nsaVar.g = nsaVar2.g;
                        nsaVar.h = nsaVar2.h;
                        nsaVar.k = nsaVar2.k;
                        nsaVar.l = nsaVar2.l;
                        nsaVar.m = nsaVar2.m;
                        ve8VarArr = nsaVar2.i;
                        if (ve8VarArr != null) {
                        }
                        if (nsaVar2.j != null) {
                        }
                        persistableBundle = nsaVar2.n;
                        if (persistableBundle != null) {
                        }
                        nsaVar.h = null;
                        if (TextUtils.isEmpty(nsaVar.e)) {
                        }
                    }
                }
                shortcutInfoCompatSaverImpl.h(ol9Var);
                break;
        }
    }
}
