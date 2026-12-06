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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ura implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ uk9 c;
    public final /* synthetic */ ShortcutInfoCompatSaverImpl d;

    public /* synthetic */ ura(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, ArrayList arrayList, uk9 uk9Var, byte b) {
        this.a = b;
        this.d = shortcutInfoCompatSaverImpl;
        this.b = arrayList;
        this.c = uk9Var;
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
        rra rraVar;
        qd8[] qd8VarArr;
        PersistableBundle persistableBundle;
        byte b = this.a;
        uk9 uk9Var = this.c;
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
                    lc6 lc6Var = (lc6) shortcutInfoCompatSaverImpl.c.remove(str3);
                    if (lc6Var != null) {
                        lc6Var.cancel(false);
                    }
                }
                shortcutInfoCompatSaverImpl.h(uk9Var);
                break;
            default:
                int size2 = arrayList.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    rra rraVar2 = (rra) obj2;
                    Set set = rraVar2.j;
                    if (set != null && !set.isEmpty()) {
                        IconCompat iconCompat = rraVar2.h;
                        if (iconCompat != null) {
                            int i3 = iconCompat.i();
                            if (i3 != 1) {
                                if (i3 == 2) {
                                    str = shortcutInfoCompatSaverImpl.a.getResources().getResourceName(iconCompat.g());
                                    str2 = null;
                                    rraVar = new rra();
                                    rraVar.a = rraVar2.a;
                                    rraVar.b = rraVar2.b;
                                    Intent[] intentArr = rraVar2.c;
                                    rraVar.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                                    rraVar.d = rraVar2.d;
                                    rraVar.e = rraVar2.e;
                                    rraVar.f = rraVar2.f;
                                    rraVar.g = rraVar2.g;
                                    rraVar.h = rraVar2.h;
                                    rraVar.k = rraVar2.k;
                                    rraVar.l = rraVar2.l;
                                    rraVar.m = rraVar2.m;
                                    qd8VarArr = rraVar2.i;
                                    if (qd8VarArr != null) {
                                        rraVar.i = (qd8[]) Arrays.copyOf(qd8VarArr, qd8VarArr.length);
                                    }
                                    if (rraVar2.j != null) {
                                        rraVar.j = new HashSet(rraVar2.j);
                                    }
                                    persistableBundle = rraVar2.n;
                                    if (persistableBundle != null) {
                                        rraVar.n = persistableBundle;
                                    }
                                    rraVar.h = null;
                                    if (TextUtils.isEmpty(rraVar.e)) {
                                        eg6.i("Shortcut must have a non-empty label");
                                        break;
                                    } else {
                                        Intent[] intentArr2 = rraVar.c;
                                        if (intentArr2 == null || intentArr2.length == 0) {
                                            eg6.i("Shortcut must have an intent");
                                            break;
                                        } else {
                                            xra xraVar = new xra(rraVar, str, str2);
                                            Bitmap f = str2 != null ? rraVar2.h.f() : null;
                                            String str4 = rraVar2.b;
                                            shortcutInfoCompatSaverImpl.b.put(str4, xraVar);
                                            if (f != null) {
                                                xyd xydVar = new xyd((Object) shortcutInfoCompatSaverImpl, (Parcelable) f, (Object) str2, (byte) 11);
                                                uk9 uk9Var2 = new uk9();
                                                shortcutInfoCompatSaverImpl.e.submit(new dw4((Object) uk9Var2, (Object) xydVar, (byte) 14));
                                                lc6 lc6Var2 = (lc6) shortcutInfoCompatSaverImpl.c.put(str4, uk9Var2);
                                                if (lc6Var2 != null) {
                                                    lc6Var2.cancel(false);
                                                }
                                                uk9Var2.b(new b02(this, str4, uk9Var2, (byte) 3), shortcutInfoCompatSaverImpl.d);
                                            }
                                        }
                                    }
                                } else {
                                    break;
                                }
                            }
                            str2 = new File(shortcutInfoCompatSaverImpl.g, UUID.randomUUID().toString()).getAbsolutePath();
                            str = null;
                            rraVar = new rra();
                            rraVar.a = rraVar2.a;
                            rraVar.b = rraVar2.b;
                            Intent[] intentArr3 = rraVar2.c;
                            rraVar.c = (Intent[]) Arrays.copyOf(intentArr3, intentArr3.length);
                            rraVar.d = rraVar2.d;
                            rraVar.e = rraVar2.e;
                            rraVar.f = rraVar2.f;
                            rraVar.g = rraVar2.g;
                            rraVar.h = rraVar2.h;
                            rraVar.k = rraVar2.k;
                            rraVar.l = rraVar2.l;
                            rraVar.m = rraVar2.m;
                            qd8VarArr = rraVar2.i;
                            if (qd8VarArr != null) {
                            }
                            if (rraVar2.j != null) {
                            }
                            persistableBundle = rraVar2.n;
                            if (persistableBundle != null) {
                            }
                            rraVar.h = null;
                            if (TextUtils.isEmpty(rraVar.e)) {
                            }
                        }
                        str = null;
                        str2 = null;
                        rraVar = new rra();
                        rraVar.a = rraVar2.a;
                        rraVar.b = rraVar2.b;
                        Intent[] intentArr32 = rraVar2.c;
                        rraVar.c = (Intent[]) Arrays.copyOf(intentArr32, intentArr32.length);
                        rraVar.d = rraVar2.d;
                        rraVar.e = rraVar2.e;
                        rraVar.f = rraVar2.f;
                        rraVar.g = rraVar2.g;
                        rraVar.h = rraVar2.h;
                        rraVar.k = rraVar2.k;
                        rraVar.l = rraVar2.l;
                        rraVar.m = rraVar2.m;
                        qd8VarArr = rraVar2.i;
                        if (qd8VarArr != null) {
                        }
                        if (rraVar2.j != null) {
                        }
                        persistableBundle = rraVar2.n;
                        if (persistableBundle != null) {
                        }
                        rraVar.h = null;
                        if (TextUtils.isEmpty(rraVar.e)) {
                        }
                    }
                }
                shortcutInfoCompatSaverImpl.h(uk9Var);
                break;
        }
    }
}
