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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class rta implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ jm9 c;
    public final /* synthetic */ ShortcutInfoCompatSaverImpl d;

    public /* synthetic */ rta(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, ArrayList arrayList, jm9 jm9Var, byte b) {
        this.a = b;
        this.d = shortcutInfoCompatSaverImpl;
        this.b = arrayList;
        this.c = jm9Var;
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
        ota otaVar;
        of8[] of8VarArr;
        PersistableBundle persistableBundle;
        byte b = this.a;
        jm9 jm9Var = this.c;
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
                    le6 le6Var = (le6) shortcutInfoCompatSaverImpl.c.remove(str3);
                    if (le6Var != null) {
                        le6Var.cancel(false);
                    }
                }
                shortcutInfoCompatSaverImpl.h(jm9Var);
                break;
            default:
                int size2 = arrayList.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    ota otaVar2 = (ota) obj2;
                    Set set = otaVar2.j;
                    if (set != null && !set.isEmpty()) {
                        IconCompat iconCompat = otaVar2.h;
                        if (iconCompat != null) {
                            int i3 = iconCompat.i();
                            if (i3 != 1) {
                                if (i3 == 2) {
                                    str = shortcutInfoCompatSaverImpl.a.getResources().getResourceName(iconCompat.g());
                                    str2 = null;
                                    otaVar = new ota();
                                    otaVar.a = otaVar2.a;
                                    otaVar.b = otaVar2.b;
                                    Intent[] intentArr = otaVar2.c;
                                    otaVar.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                                    otaVar.d = otaVar2.d;
                                    otaVar.e = otaVar2.e;
                                    otaVar.f = otaVar2.f;
                                    otaVar.g = otaVar2.g;
                                    otaVar.h = otaVar2.h;
                                    otaVar.k = otaVar2.k;
                                    otaVar.l = otaVar2.l;
                                    otaVar.m = otaVar2.m;
                                    of8VarArr = otaVar2.i;
                                    if (of8VarArr != null) {
                                        otaVar.i = (of8[]) Arrays.copyOf(of8VarArr, of8VarArr.length);
                                    }
                                    if (otaVar2.j != null) {
                                        otaVar.j = new HashSet(otaVar2.j);
                                    }
                                    persistableBundle = otaVar2.n;
                                    if (persistableBundle != null) {
                                        otaVar.n = persistableBundle;
                                    }
                                    otaVar.h = null;
                                    if (TextUtils.isEmpty(otaVar.e)) {
                                        ei6.j("Shortcut must have a non-empty label");
                                        break;
                                    } else {
                                        Intent[] intentArr2 = otaVar.c;
                                        if (intentArr2 == null || intentArr2.length == 0) {
                                            ei6.j("Shortcut must have an intent");
                                            break;
                                        } else {
                                            uta utaVar = new uta(otaVar, str, str2);
                                            Bitmap f = str2 != null ? otaVar2.h.f() : null;
                                            String str4 = otaVar2.b;
                                            shortcutInfoCompatSaverImpl.b.put(str4, utaVar);
                                            if (f != null) {
                                                b1e b1eVar = new b1e((Object) shortcutInfoCompatSaverImpl, (Parcelable) f, (Object) str2, (byte) 11);
                                                jm9 jm9Var2 = new jm9();
                                                shortcutInfoCompatSaverImpl.e.submit(new tw4((Object) jm9Var2, (Object) b1eVar, (byte) 14));
                                                le6 le6Var2 = (le6) shortcutInfoCompatSaverImpl.c.put(str4, jm9Var2);
                                                if (le6Var2 != null) {
                                                    le6Var2.cancel(false);
                                                }
                                                jm9Var2.b(new b02(this, str4, jm9Var2, (byte) 3), shortcutInfoCompatSaverImpl.d);
                                            }
                                        }
                                    }
                                } else {
                                    break;
                                }
                            }
                            str2 = new File(shortcutInfoCompatSaverImpl.g, UUID.randomUUID().toString()).getAbsolutePath();
                            str = null;
                            otaVar = new ota();
                            otaVar.a = otaVar2.a;
                            otaVar.b = otaVar2.b;
                            Intent[] intentArr3 = otaVar2.c;
                            otaVar.c = (Intent[]) Arrays.copyOf(intentArr3, intentArr3.length);
                            otaVar.d = otaVar2.d;
                            otaVar.e = otaVar2.e;
                            otaVar.f = otaVar2.f;
                            otaVar.g = otaVar2.g;
                            otaVar.h = otaVar2.h;
                            otaVar.k = otaVar2.k;
                            otaVar.l = otaVar2.l;
                            otaVar.m = otaVar2.m;
                            of8VarArr = otaVar2.i;
                            if (of8VarArr != null) {
                            }
                            if (otaVar2.j != null) {
                            }
                            persistableBundle = otaVar2.n;
                            if (persistableBundle != null) {
                            }
                            otaVar.h = null;
                            if (TextUtils.isEmpty(otaVar.e)) {
                            }
                        }
                        str = null;
                        str2 = null;
                        otaVar = new ota();
                        otaVar.a = otaVar2.a;
                        otaVar.b = otaVar2.b;
                        Intent[] intentArr32 = otaVar2.c;
                        otaVar.c = (Intent[]) Arrays.copyOf(intentArr32, intentArr32.length);
                        otaVar.d = otaVar2.d;
                        otaVar.e = otaVar2.e;
                        otaVar.f = otaVar2.f;
                        otaVar.g = otaVar2.g;
                        otaVar.h = otaVar2.h;
                        otaVar.k = otaVar2.k;
                        otaVar.l = otaVar2.l;
                        otaVar.m = otaVar2.m;
                        of8VarArr = otaVar2.i;
                        if (of8VarArr != null) {
                        }
                        if (otaVar2.j != null) {
                        }
                        persistableBundle = otaVar2.n;
                        if (persistableBundle != null) {
                        }
                        otaVar.h = null;
                        if (TextUtils.isEmpty(otaVar.e)) {
                        }
                    }
                }
                shortcutInfoCompatSaverImpl.h(jm9Var);
                break;
        }
    }
}
