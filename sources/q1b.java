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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class q1b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ nt9 c;
    public final /* synthetic */ ShortcutInfoCompatSaverImpl d;

    public /* synthetic */ q1b(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, ArrayList arrayList, nt9 nt9Var, byte b) {
        this.a = b;
        this.d = shortcutInfoCompatSaverImpl;
        this.b = arrayList;
        this.c = nt9Var;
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
        n1b n1bVar;
        km8[] km8VarArr;
        PersistableBundle persistableBundle;
        byte b = this.a;
        nt9 nt9Var = this.c;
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
                    uj6 uj6Var = (uj6) shortcutInfoCompatSaverImpl.c.remove(str3);
                    if (uj6Var != null) {
                        uj6Var.cancel(false);
                    }
                }
                shortcutInfoCompatSaverImpl.h(nt9Var);
                break;
            default:
                int size2 = arrayList.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    n1b n1bVar2 = (n1b) obj2;
                    Set set = n1bVar2.j;
                    if (set != null && !set.isEmpty()) {
                        IconCompat iconCompat = n1bVar2.h;
                        if (iconCompat != null) {
                            int i3 = iconCompat.i();
                            if (i3 != 1) {
                                if (i3 == 2) {
                                    str = shortcutInfoCompatSaverImpl.a.getResources().getResourceName(iconCompat.g());
                                    str2 = null;
                                    n1bVar = new n1b();
                                    n1bVar.a = n1bVar2.a;
                                    n1bVar.b = n1bVar2.b;
                                    Intent[] intentArr = n1bVar2.c;
                                    n1bVar.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                                    n1bVar.d = n1bVar2.d;
                                    n1bVar.e = n1bVar2.e;
                                    n1bVar.f = n1bVar2.f;
                                    n1bVar.g = n1bVar2.g;
                                    n1bVar.h = n1bVar2.h;
                                    n1bVar.k = n1bVar2.k;
                                    n1bVar.l = n1bVar2.l;
                                    n1bVar.m = n1bVar2.m;
                                    km8VarArr = n1bVar2.i;
                                    if (km8VarArr != null) {
                                        n1bVar.i = (km8[]) Arrays.copyOf(km8VarArr, km8VarArr.length);
                                    }
                                    if (n1bVar2.j != null) {
                                        n1bVar.j = new HashSet(n1bVar2.j);
                                    }
                                    persistableBundle = n1bVar2.n;
                                    if (persistableBundle != null) {
                                        n1bVar.n = persistableBundle;
                                    }
                                    n1bVar.h = null;
                                    if (TextUtils.isEmpty(n1bVar.e)) {
                                        nn6.k("Shortcut must have a non-empty label");
                                        break;
                                    } else {
                                        Intent[] intentArr2 = n1bVar.c;
                                        if (intentArr2 == null || intentArr2.length == 0) {
                                            nn6.k("Shortcut must have an intent");
                                            break;
                                        } else {
                                            t1b t1bVar = new t1b(n1bVar, str, str2);
                                            Bitmap f = str2 != null ? n1bVar2.h.f() : null;
                                            String str4 = n1bVar2.b;
                                            shortcutInfoCompatSaverImpl.b.put(str4, t1bVar);
                                            if (f != null) {
                                                a15 a15Var = new a15((Object) shortcutInfoCompatSaverImpl, (Parcelable) f, (Object) str2, (byte) 14);
                                                nt9 nt9Var2 = new nt9();
                                                shortcutInfoCompatSaverImpl.e.submit(new vbe((Object) nt9Var2, (Object) a15Var, (byte) 12));
                                                uj6 uj6Var2 = (uj6) shortcutInfoCompatSaverImpl.c.put(str4, nt9Var2);
                                                if (uj6Var2 != null) {
                                                    uj6Var2.cancel(false);
                                                }
                                                nt9Var2.b(new z02(this, str4, nt9Var2, (byte) 3), shortcutInfoCompatSaverImpl.d);
                                            }
                                        }
                                    }
                                } else {
                                    break;
                                }
                            }
                            str2 = new File(shortcutInfoCompatSaverImpl.g, UUID.randomUUID().toString()).getAbsolutePath();
                            str = null;
                            n1bVar = new n1b();
                            n1bVar.a = n1bVar2.a;
                            n1bVar.b = n1bVar2.b;
                            Intent[] intentArr3 = n1bVar2.c;
                            n1bVar.c = (Intent[]) Arrays.copyOf(intentArr3, intentArr3.length);
                            n1bVar.d = n1bVar2.d;
                            n1bVar.e = n1bVar2.e;
                            n1bVar.f = n1bVar2.f;
                            n1bVar.g = n1bVar2.g;
                            n1bVar.h = n1bVar2.h;
                            n1bVar.k = n1bVar2.k;
                            n1bVar.l = n1bVar2.l;
                            n1bVar.m = n1bVar2.m;
                            km8VarArr = n1bVar2.i;
                            if (km8VarArr != null) {
                            }
                            if (n1bVar2.j != null) {
                            }
                            persistableBundle = n1bVar2.n;
                            if (persistableBundle != null) {
                            }
                            n1bVar.h = null;
                            if (TextUtils.isEmpty(n1bVar.e)) {
                            }
                        }
                        str = null;
                        str2 = null;
                        n1bVar = new n1b();
                        n1bVar.a = n1bVar2.a;
                        n1bVar.b = n1bVar2.b;
                        Intent[] intentArr32 = n1bVar2.c;
                        n1bVar.c = (Intent[]) Arrays.copyOf(intentArr32, intentArr32.length);
                        n1bVar.d = n1bVar2.d;
                        n1bVar.e = n1bVar2.e;
                        n1bVar.f = n1bVar2.f;
                        n1bVar.g = n1bVar2.g;
                        n1bVar.h = n1bVar2.h;
                        n1bVar.k = n1bVar2.k;
                        n1bVar.l = n1bVar2.l;
                        n1bVar.m = n1bVar2.m;
                        km8VarArr = n1bVar2.i;
                        if (km8VarArr != null) {
                        }
                        if (n1bVar2.j != null) {
                        }
                        persistableBundle = n1bVar2.n;
                        if (persistableBundle != null) {
                        }
                        n1bVar.h = null;
                        if (TextUtils.isEmpty(n1bVar.e)) {
                        }
                    }
                }
                shortcutInfoCompatSaverImpl.h(nt9Var);
                break;
        }
    }
}
