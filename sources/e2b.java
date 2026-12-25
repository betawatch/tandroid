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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class e2b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ eu9 c;
    public final /* synthetic */ ShortcutInfoCompatSaverImpl d;

    public /* synthetic */ e2b(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, ArrayList arrayList, eu9 eu9Var, byte b) {
        this.a = b;
        this.d = shortcutInfoCompatSaverImpl;
        this.b = arrayList;
        this.c = eu9Var;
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
        b2b b2bVar;
        wm8[] wm8VarArr;
        PersistableBundle persistableBundle;
        byte b = this.a;
        eu9 eu9Var = this.c;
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
                    bl6 bl6Var = (bl6) shortcutInfoCompatSaverImpl.c.remove(str3);
                    if (bl6Var != null) {
                        bl6Var.cancel(false);
                    }
                }
                shortcutInfoCompatSaverImpl.h(eu9Var);
                break;
            default:
                int size2 = arrayList.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    b2b b2bVar2 = (b2b) obj2;
                    Set set = b2bVar2.j;
                    if (set != null && !set.isEmpty()) {
                        IconCompat iconCompat = b2bVar2.h;
                        if (iconCompat != null) {
                            int i3 = iconCompat.i();
                            if (i3 != 1) {
                                if (i3 == 2) {
                                    str = shortcutInfoCompatSaverImpl.a.getResources().getResourceName(iconCompat.g());
                                    str2 = null;
                                    b2bVar = new b2b();
                                    b2bVar.a = b2bVar2.a;
                                    b2bVar.b = b2bVar2.b;
                                    Intent[] intentArr = b2bVar2.c;
                                    b2bVar.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                                    b2bVar.d = b2bVar2.d;
                                    b2bVar.e = b2bVar2.e;
                                    b2bVar.f = b2bVar2.f;
                                    b2bVar.g = b2bVar2.g;
                                    b2bVar.h = b2bVar2.h;
                                    b2bVar.k = b2bVar2.k;
                                    b2bVar.l = b2bVar2.l;
                                    b2bVar.m = b2bVar2.m;
                                    wm8VarArr = b2bVar2.i;
                                    if (wm8VarArr != null) {
                                        b2bVar.i = (wm8[]) Arrays.copyOf(wm8VarArr, wm8VarArr.length);
                                    }
                                    if (b2bVar2.j != null) {
                                        b2bVar.j = new HashSet(b2bVar2.j);
                                    }
                                    persistableBundle = b2bVar2.n;
                                    if (persistableBundle != null) {
                                        b2bVar.n = persistableBundle;
                                    }
                                    b2bVar.h = null;
                                    if (TextUtils.isEmpty(b2bVar.e)) {
                                        to6.k("Shortcut must have a non-empty label");
                                        break;
                                    } else {
                                        Intent[] intentArr2 = b2bVar.c;
                                        if (intentArr2 == null || intentArr2.length == 0) {
                                            to6.k("Shortcut must have an intent");
                                            break;
                                        } else {
                                            h2b h2bVar = new h2b(b2bVar, str, str2);
                                            Bitmap f = str2 != null ? b2bVar2.h.f() : null;
                                            String str4 = b2bVar2.b;
                                            shortcutInfoCompatSaverImpl.b.put(str4, h2bVar);
                                            if (f != null) {
                                                d25 d25Var = new d25((Object) shortcutInfoCompatSaverImpl, (Parcelable) f, (Object) str2, (byte) 14);
                                                eu9 eu9Var2 = new eu9();
                                                shortcutInfoCompatSaverImpl.e.submit(new dde((Object) eu9Var2, (Object) d25Var, (byte) 12));
                                                bl6 bl6Var2 = (bl6) shortcutInfoCompatSaverImpl.c.put(str4, eu9Var2);
                                                if (bl6Var2 != null) {
                                                    bl6Var2.cancel(false);
                                                }
                                                eu9Var2.b(new v12(this, str4, eu9Var2, (byte) 3), shortcutInfoCompatSaverImpl.d);
                                            }
                                        }
                                    }
                                } else {
                                    break;
                                }
                            }
                            str2 = new File(shortcutInfoCompatSaverImpl.g, UUID.randomUUID().toString()).getAbsolutePath();
                            str = null;
                            b2bVar = new b2b();
                            b2bVar.a = b2bVar2.a;
                            b2bVar.b = b2bVar2.b;
                            Intent[] intentArr3 = b2bVar2.c;
                            b2bVar.c = (Intent[]) Arrays.copyOf(intentArr3, intentArr3.length);
                            b2bVar.d = b2bVar2.d;
                            b2bVar.e = b2bVar2.e;
                            b2bVar.f = b2bVar2.f;
                            b2bVar.g = b2bVar2.g;
                            b2bVar.h = b2bVar2.h;
                            b2bVar.k = b2bVar2.k;
                            b2bVar.l = b2bVar2.l;
                            b2bVar.m = b2bVar2.m;
                            wm8VarArr = b2bVar2.i;
                            if (wm8VarArr != null) {
                            }
                            if (b2bVar2.j != null) {
                            }
                            persistableBundle = b2bVar2.n;
                            if (persistableBundle != null) {
                            }
                            b2bVar.h = null;
                            if (TextUtils.isEmpty(b2bVar.e)) {
                            }
                        }
                        str = null;
                        str2 = null;
                        b2bVar = new b2b();
                        b2bVar.a = b2bVar2.a;
                        b2bVar.b = b2bVar2.b;
                        Intent[] intentArr32 = b2bVar2.c;
                        b2bVar.c = (Intent[]) Arrays.copyOf(intentArr32, intentArr32.length);
                        b2bVar.d = b2bVar2.d;
                        b2bVar.e = b2bVar2.e;
                        b2bVar.f = b2bVar2.f;
                        b2bVar.g = b2bVar2.g;
                        b2bVar.h = b2bVar2.h;
                        b2bVar.k = b2bVar2.k;
                        b2bVar.l = b2bVar2.l;
                        b2bVar.m = b2bVar2.m;
                        wm8VarArr = b2bVar2.i;
                        if (wm8VarArr != null) {
                        }
                        if (b2bVar2.j != null) {
                        }
                        persistableBundle = b2bVar2.n;
                        if (persistableBundle != null) {
                        }
                        b2bVar.h = null;
                        if (TextUtils.isEmpty(b2bVar.e)) {
                        }
                    }
                }
                shortcutInfoCompatSaverImpl.h(eu9Var);
                break;
        }
    }
}
