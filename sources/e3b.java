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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class e3b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ ev9 c;
    public final /* synthetic */ ShortcutInfoCompatSaverImpl d;

    public /* synthetic */ e3b(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, ArrayList arrayList, ev9 ev9Var, byte b) {
        this.a = b;
        this.d = shortcutInfoCompatSaverImpl;
        this.b = arrayList;
        this.c = ev9Var;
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
        b3b b3bVar;
        wn8[] wn8VarArr;
        PersistableBundle persistableBundle;
        byte b = this.a;
        ev9 ev9Var = this.c;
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
                    dl6 dl6Var = (dl6) shortcutInfoCompatSaverImpl.c.remove(str3);
                    if (dl6Var != null) {
                        dl6Var.cancel(false);
                    }
                }
                shortcutInfoCompatSaverImpl.h(ev9Var);
                break;
            default:
                int size2 = arrayList.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    b3b b3bVar2 = (b3b) obj2;
                    Set set = b3bVar2.j;
                    if (set != null && !set.isEmpty()) {
                        IconCompat iconCompat = b3bVar2.h;
                        if (iconCompat != null) {
                            int i3 = iconCompat.i();
                            if (i3 != 1) {
                                if (i3 == 2) {
                                    str = shortcutInfoCompatSaverImpl.a.getResources().getResourceName(iconCompat.g());
                                    str2 = null;
                                    b3bVar = new b3b();
                                    b3bVar.a = b3bVar2.a;
                                    b3bVar.b = b3bVar2.b;
                                    Intent[] intentArr = b3bVar2.c;
                                    b3bVar.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                                    b3bVar.d = b3bVar2.d;
                                    b3bVar.e = b3bVar2.e;
                                    b3bVar.f = b3bVar2.f;
                                    b3bVar.g = b3bVar2.g;
                                    b3bVar.h = b3bVar2.h;
                                    b3bVar.k = b3bVar2.k;
                                    b3bVar.l = b3bVar2.l;
                                    b3bVar.m = b3bVar2.m;
                                    wn8VarArr = b3bVar2.i;
                                    if (wn8VarArr != null) {
                                        b3bVar.i = (wn8[]) Arrays.copyOf(wn8VarArr, wn8VarArr.length);
                                    }
                                    if (b3bVar2.j != null) {
                                        b3bVar.j = new HashSet(b3bVar2.j);
                                    }
                                    persistableBundle = b3bVar2.n;
                                    if (persistableBundle != null) {
                                        b3bVar.n = persistableBundle;
                                    }
                                    b3bVar.h = null;
                                    if (TextUtils.isEmpty(b3bVar.e)) {
                                        wo6.j("Shortcut must have a non-empty label");
                                        break;
                                    } else {
                                        Intent[] intentArr2 = b3bVar.c;
                                        if (intentArr2 == null || intentArr2.length == 0) {
                                            wo6.j("Shortcut must have an intent");
                                            break;
                                        } else {
                                            h3b h3bVar = new h3b(b3bVar, str, str2);
                                            Bitmap f = str2 != null ? b3bVar2.h.f() : null;
                                            String str4 = b3bVar2.b;
                                            shortcutInfoCompatSaverImpl.b.put(str4, h3bVar);
                                            if (f != null) {
                                                f25 f25Var = new f25((Object) shortcutInfoCompatSaverImpl, (Parcelable) f, (Object) str2, (byte) 14);
                                                ev9 ev9Var2 = new ev9();
                                                shortcutInfoCompatSaverImpl.e.submit(new mee((Object) ev9Var2, (Object) f25Var, (byte) 12));
                                                dl6 dl6Var2 = (dl6) shortcutInfoCompatSaverImpl.c.put(str4, ev9Var2);
                                                if (dl6Var2 != null) {
                                                    dl6Var2.cancel(false);
                                                }
                                                ev9Var2.b(new x12(this, str4, ev9Var2, (byte) 3), shortcutInfoCompatSaverImpl.d);
                                            }
                                        }
                                    }
                                } else {
                                    break;
                                }
                            }
                            str2 = new File(shortcutInfoCompatSaverImpl.g, UUID.randomUUID().toString()).getAbsolutePath();
                            str = null;
                            b3bVar = new b3b();
                            b3bVar.a = b3bVar2.a;
                            b3bVar.b = b3bVar2.b;
                            Intent[] intentArr3 = b3bVar2.c;
                            b3bVar.c = (Intent[]) Arrays.copyOf(intentArr3, intentArr3.length);
                            b3bVar.d = b3bVar2.d;
                            b3bVar.e = b3bVar2.e;
                            b3bVar.f = b3bVar2.f;
                            b3bVar.g = b3bVar2.g;
                            b3bVar.h = b3bVar2.h;
                            b3bVar.k = b3bVar2.k;
                            b3bVar.l = b3bVar2.l;
                            b3bVar.m = b3bVar2.m;
                            wn8VarArr = b3bVar2.i;
                            if (wn8VarArr != null) {
                            }
                            if (b3bVar2.j != null) {
                            }
                            persistableBundle = b3bVar2.n;
                            if (persistableBundle != null) {
                            }
                            b3bVar.h = null;
                            if (TextUtils.isEmpty(b3bVar.e)) {
                            }
                        }
                        str = null;
                        str2 = null;
                        b3bVar = new b3b();
                        b3bVar.a = b3bVar2.a;
                        b3bVar.b = b3bVar2.b;
                        Intent[] intentArr32 = b3bVar2.c;
                        b3bVar.c = (Intent[]) Arrays.copyOf(intentArr32, intentArr32.length);
                        b3bVar.d = b3bVar2.d;
                        b3bVar.e = b3bVar2.e;
                        b3bVar.f = b3bVar2.f;
                        b3bVar.g = b3bVar2.g;
                        b3bVar.h = b3bVar2.h;
                        b3bVar.k = b3bVar2.k;
                        b3bVar.l = b3bVar2.l;
                        b3bVar.m = b3bVar2.m;
                        wn8VarArr = b3bVar2.i;
                        if (wn8VarArr != null) {
                        }
                        if (b3bVar2.j != null) {
                        }
                        persistableBundle = b3bVar2.n;
                        if (persistableBundle != null) {
                        }
                        b3bVar.h = null;
                        if (TextUtils.isEmpty(b3bVar.e)) {
                        }
                    }
                }
                shortcutInfoCompatSaverImpl.h(ev9Var);
                break;
        }
    }
}
