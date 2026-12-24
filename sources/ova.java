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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ova implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ mo9 c;
    public final /* synthetic */ ShortcutInfoCompatSaverImpl d;

    public /* synthetic */ ova(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, ArrayList arrayList, mo9 mo9Var, byte b) {
        this.a = b;
        this.d = shortcutInfoCompatSaverImpl;
        this.b = arrayList;
        this.c = mo9Var;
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
        lva lvaVar;
        ih8[] ih8VarArr;
        PersistableBundle persistableBundle;
        byte b = this.a;
        mo9 mo9Var = this.c;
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
                    cf6 cf6Var = (cf6) shortcutInfoCompatSaverImpl.c.remove(str3);
                    if (cf6Var != null) {
                        cf6Var.cancel(false);
                    }
                }
                shortcutInfoCompatSaverImpl.h(mo9Var);
                break;
            default:
                int size2 = arrayList.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    lva lvaVar2 = (lva) obj2;
                    Set set = lvaVar2.j;
                    if (set != null && !set.isEmpty()) {
                        IconCompat iconCompat = lvaVar2.h;
                        if (iconCompat != null) {
                            int i3 = iconCompat.i();
                            if (i3 != 1) {
                                if (i3 == 2) {
                                    str = shortcutInfoCompatSaverImpl.a.getResources().getResourceName(iconCompat.g());
                                    str2 = null;
                                    lvaVar = new lva();
                                    lvaVar.a = lvaVar2.a;
                                    lvaVar.b = lvaVar2.b;
                                    Intent[] intentArr = lvaVar2.c;
                                    lvaVar.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                                    lvaVar.d = lvaVar2.d;
                                    lvaVar.e = lvaVar2.e;
                                    lvaVar.f = lvaVar2.f;
                                    lvaVar.g = lvaVar2.g;
                                    lvaVar.h = lvaVar2.h;
                                    lvaVar.k = lvaVar2.k;
                                    lvaVar.l = lvaVar2.l;
                                    lvaVar.m = lvaVar2.m;
                                    ih8VarArr = lvaVar2.i;
                                    if (ih8VarArr != null) {
                                        lvaVar.i = (ih8[]) Arrays.copyOf(ih8VarArr, ih8VarArr.length);
                                    }
                                    if (lvaVar2.j != null) {
                                        lvaVar.j = new HashSet(lvaVar2.j);
                                    }
                                    persistableBundle = lvaVar2.n;
                                    if (persistableBundle != null) {
                                        lvaVar.n = persistableBundle;
                                    }
                                    lvaVar.h = null;
                                    if (TextUtils.isEmpty(lvaVar.e)) {
                                        vi6.i("Shortcut must have a non-empty label");
                                        break;
                                    } else {
                                        Intent[] intentArr2 = lvaVar.c;
                                        if (intentArr2 == null || intentArr2.length == 0) {
                                            vi6.i("Shortcut must have an intent");
                                            break;
                                        } else {
                                            rva rvaVar = new rva(lvaVar, str, str2);
                                            Bitmap f = str2 != null ? lvaVar2.h.f() : null;
                                            String str4 = lvaVar2.b;
                                            shortcutInfoCompatSaverImpl.b.put(str4, rvaVar);
                                            if (f != null) {
                                                y4e y4eVar = new y4e((Object) shortcutInfoCompatSaverImpl, (Parcelable) f, (Object) str2, (byte) 11);
                                                mo9 mo9Var2 = new mo9();
                                                shortcutInfoCompatSaverImpl.e.submit(new dx4((Object) mo9Var2, (Object) y4eVar, (byte) 14));
                                                cf6 cf6Var2 = (cf6) shortcutInfoCompatSaverImpl.c.put(str4, mo9Var2);
                                                if (cf6Var2 != null) {
                                                    cf6Var2.cancel(false);
                                                }
                                                mo9Var2.b(new uz1(this, str4, mo9Var2, (byte) 3), shortcutInfoCompatSaverImpl.d);
                                            }
                                        }
                                    }
                                } else {
                                    break;
                                }
                            }
                            str2 = new File(shortcutInfoCompatSaverImpl.g, UUID.randomUUID().toString()).getAbsolutePath();
                            str = null;
                            lvaVar = new lva();
                            lvaVar.a = lvaVar2.a;
                            lvaVar.b = lvaVar2.b;
                            Intent[] intentArr3 = lvaVar2.c;
                            lvaVar.c = (Intent[]) Arrays.copyOf(intentArr3, intentArr3.length);
                            lvaVar.d = lvaVar2.d;
                            lvaVar.e = lvaVar2.e;
                            lvaVar.f = lvaVar2.f;
                            lvaVar.g = lvaVar2.g;
                            lvaVar.h = lvaVar2.h;
                            lvaVar.k = lvaVar2.k;
                            lvaVar.l = lvaVar2.l;
                            lvaVar.m = lvaVar2.m;
                            ih8VarArr = lvaVar2.i;
                            if (ih8VarArr != null) {
                            }
                            if (lvaVar2.j != null) {
                            }
                            persistableBundle = lvaVar2.n;
                            if (persistableBundle != null) {
                            }
                            lvaVar.h = null;
                            if (TextUtils.isEmpty(lvaVar.e)) {
                            }
                        }
                        str = null;
                        str2 = null;
                        lvaVar = new lva();
                        lvaVar.a = lvaVar2.a;
                        lvaVar.b = lvaVar2.b;
                        Intent[] intentArr32 = lvaVar2.c;
                        lvaVar.c = (Intent[]) Arrays.copyOf(intentArr32, intentArr32.length);
                        lvaVar.d = lvaVar2.d;
                        lvaVar.e = lvaVar2.e;
                        lvaVar.f = lvaVar2.f;
                        lvaVar.g = lvaVar2.g;
                        lvaVar.h = lvaVar2.h;
                        lvaVar.k = lvaVar2.k;
                        lvaVar.l = lvaVar2.l;
                        lvaVar.m = lvaVar2.m;
                        ih8VarArr = lvaVar2.i;
                        if (ih8VarArr != null) {
                        }
                        if (lvaVar2.j != null) {
                        }
                        persistableBundle = lvaVar2.n;
                        if (persistableBundle != null) {
                        }
                        lvaVar.h = null;
                        if (TextUtils.isEmpty(lvaVar.e)) {
                        }
                    }
                }
                shortcutInfoCompatSaverImpl.h(mo9Var);
                break;
        }
    }
}
