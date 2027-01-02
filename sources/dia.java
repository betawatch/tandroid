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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class dia implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ ee9 c;
    public final /* synthetic */ ShortcutInfoCompatSaverImpl d;

    public /* synthetic */ dia(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, ArrayList arrayList, ee9 ee9Var, byte b) {
        this.a = b;
        this.d = shortcutInfoCompatSaverImpl;
        this.b = arrayList;
        this.c = ee9Var;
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
        aia aiaVar;
        t98[] t98VarArr;
        PersistableBundle persistableBundle;
        byte b = this.a;
        ee9 ee9Var = this.c;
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
                    f96 f96Var = (f96) shortcutInfoCompatSaverImpl.c.remove(str3);
                    if (f96Var != null) {
                        f96Var.cancel(false);
                    }
                }
                shortcutInfoCompatSaverImpl.h(ee9Var);
                break;
            default:
                int size2 = arrayList.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    aia aiaVar2 = (aia) obj2;
                    Set set = aiaVar2.j;
                    if (set != null && !set.isEmpty()) {
                        IconCompat iconCompat = aiaVar2.h;
                        if (iconCompat != null) {
                            int i3 = iconCompat.i();
                            if (i3 != 1) {
                                if (i3 == 2) {
                                    str = shortcutInfoCompatSaverImpl.a.getResources().getResourceName(iconCompat.g());
                                    str2 = null;
                                    aiaVar = new aia();
                                    aiaVar.a = aiaVar2.a;
                                    aiaVar.b = aiaVar2.b;
                                    Intent[] intentArr = aiaVar2.c;
                                    aiaVar.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                                    aiaVar.d = aiaVar2.d;
                                    aiaVar.e = aiaVar2.e;
                                    aiaVar.f = aiaVar2.f;
                                    aiaVar.g = aiaVar2.g;
                                    aiaVar.h = aiaVar2.h;
                                    aiaVar.k = aiaVar2.k;
                                    aiaVar.l = aiaVar2.l;
                                    aiaVar.m = aiaVar2.m;
                                    t98VarArr = aiaVar2.i;
                                    if (t98VarArr != null) {
                                        aiaVar.i = (t98[]) Arrays.copyOf(t98VarArr, t98VarArr.length);
                                    }
                                    if (aiaVar2.j != null) {
                                        aiaVar.j = new HashSet(aiaVar2.j);
                                    }
                                    persistableBundle = aiaVar2.n;
                                    if (persistableBundle != null) {
                                        aiaVar.n = persistableBundle;
                                    }
                                    aiaVar.h = null;
                                    if (TextUtils.isEmpty(aiaVar.e)) {
                                        ld6.l("Shortcut must have a non-empty label");
                                        break;
                                    } else {
                                        Intent[] intentArr2 = aiaVar.c;
                                        if (intentArr2 == null || intentArr2.length == 0) {
                                            ld6.l("Shortcut must have an intent");
                                            break;
                                        } else {
                                            gia giaVar = new gia(aiaVar, str, str2);
                                            Bitmap f = str2 != null ? aiaVar2.h.f() : null;
                                            String str4 = aiaVar2.b;
                                            shortcutInfoCompatSaverImpl.b.put(str4, giaVar);
                                            if (f != null) {
                                                qt4 qt4Var = new qt4((Object) shortcutInfoCompatSaverImpl, (Parcelable) f, (Object) str2, (byte) 14);
                                                ee9 ee9Var2 = new ee9();
                                                shortcutInfoCompatSaverImpl.e.submit(new azg((Object) ee9Var2, (Object) qt4Var, (byte) 12));
                                                f96 f96Var2 = (f96) shortcutInfoCompatSaverImpl.c.put(str4, ee9Var2);
                                                if (f96Var2 != null) {
                                                    f96Var2.cancel(false);
                                                }
                                                ee9Var2.b(new gy1(this, str4, ee9Var2, (byte) 3), shortcutInfoCompatSaverImpl.d);
                                            }
                                        }
                                    }
                                } else {
                                    break;
                                }
                            }
                            str2 = new File(shortcutInfoCompatSaverImpl.g, UUID.randomUUID().toString()).getAbsolutePath();
                            str = null;
                            aiaVar = new aia();
                            aiaVar.a = aiaVar2.a;
                            aiaVar.b = aiaVar2.b;
                            Intent[] intentArr3 = aiaVar2.c;
                            aiaVar.c = (Intent[]) Arrays.copyOf(intentArr3, intentArr3.length);
                            aiaVar.d = aiaVar2.d;
                            aiaVar.e = aiaVar2.e;
                            aiaVar.f = aiaVar2.f;
                            aiaVar.g = aiaVar2.g;
                            aiaVar.h = aiaVar2.h;
                            aiaVar.k = aiaVar2.k;
                            aiaVar.l = aiaVar2.l;
                            aiaVar.m = aiaVar2.m;
                            t98VarArr = aiaVar2.i;
                            if (t98VarArr != null) {
                            }
                            if (aiaVar2.j != null) {
                            }
                            persistableBundle = aiaVar2.n;
                            if (persistableBundle != null) {
                            }
                            aiaVar.h = null;
                            if (TextUtils.isEmpty(aiaVar.e)) {
                            }
                        }
                        str = null;
                        str2 = null;
                        aiaVar = new aia();
                        aiaVar.a = aiaVar2.a;
                        aiaVar.b = aiaVar2.b;
                        Intent[] intentArr32 = aiaVar2.c;
                        aiaVar.c = (Intent[]) Arrays.copyOf(intentArr32, intentArr32.length);
                        aiaVar.d = aiaVar2.d;
                        aiaVar.e = aiaVar2.e;
                        aiaVar.f = aiaVar2.f;
                        aiaVar.g = aiaVar2.g;
                        aiaVar.h = aiaVar2.h;
                        aiaVar.k = aiaVar2.k;
                        aiaVar.l = aiaVar2.l;
                        aiaVar.m = aiaVar2.m;
                        t98VarArr = aiaVar2.i;
                        if (t98VarArr != null) {
                        }
                        if (aiaVar2.j != null) {
                        }
                        persistableBundle = aiaVar2.n;
                        if (persistableBundle != null) {
                        }
                        aiaVar.h = null;
                        if (TextUtils.isEmpty(aiaVar.e)) {
                        }
                    }
                }
                shortcutInfoCompatSaverImpl.h(ee9Var);
                break;
        }
    }
}
