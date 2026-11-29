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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class fna implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ mg9 c;
    public final /* synthetic */ ShortcutInfoCompatSaverImpl d;

    public /* synthetic */ fna(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, ArrayList arrayList, mg9 mg9Var, byte b) {
        this.a = b;
        this.d = shortcutInfoCompatSaverImpl;
        this.b = arrayList;
        this.c = mg9Var;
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
        cna cnaVar;
        k98[] k98VarArr;
        PersistableBundle persistableBundle;
        byte b = this.a;
        mg9 mg9Var = this.c;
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
                    v96 v96Var = (v96) shortcutInfoCompatSaverImpl.c.remove(str3);
                    if (v96Var != null) {
                        v96Var.cancel(false);
                    }
                }
                shortcutInfoCompatSaverImpl.h(mg9Var);
                break;
            default:
                int size2 = arrayList.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    cna cnaVar2 = (cna) obj2;
                    Set set = cnaVar2.j;
                    if (set != null && !set.isEmpty()) {
                        IconCompat iconCompat = cnaVar2.h;
                        if (iconCompat != null) {
                            int i3 = iconCompat.i();
                            if (i3 != 1) {
                                if (i3 == 2) {
                                    str = shortcutInfoCompatSaverImpl.a.getResources().getResourceName(iconCompat.g());
                                    str2 = null;
                                    cnaVar = new cna();
                                    cnaVar.a = cnaVar2.a;
                                    cnaVar.b = cnaVar2.b;
                                    Intent[] intentArr = cnaVar2.c;
                                    cnaVar.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                                    cnaVar.d = cnaVar2.d;
                                    cnaVar.e = cnaVar2.e;
                                    cnaVar.f = cnaVar2.f;
                                    cnaVar.g = cnaVar2.g;
                                    cnaVar.h = cnaVar2.h;
                                    cnaVar.k = cnaVar2.k;
                                    cnaVar.l = cnaVar2.l;
                                    cnaVar.m = cnaVar2.m;
                                    k98VarArr = cnaVar2.i;
                                    if (k98VarArr != null) {
                                        cnaVar.i = (k98[]) Arrays.copyOf(k98VarArr, k98VarArr.length);
                                    }
                                    if (cnaVar2.j != null) {
                                        cnaVar.j = new HashSet(cnaVar2.j);
                                    }
                                    persistableBundle = cnaVar2.n;
                                    if (persistableBundle != null) {
                                        cnaVar.n = persistableBundle;
                                    }
                                    cnaVar.h = null;
                                    if (TextUtils.isEmpty(cnaVar.e)) {
                                        no5.i("Shortcut must have a non-empty label");
                                        break;
                                    } else {
                                        Intent[] intentArr2 = cnaVar.c;
                                        if (intentArr2 == null || intentArr2.length == 0) {
                                            no5.i("Shortcut must have an intent");
                                            break;
                                        } else {
                                            ina inaVar = new ina(cnaVar, str, str2);
                                            Bitmap f = str2 != null ? cnaVar2.h.f() : null;
                                            String str4 = cnaVar2.b;
                                            shortcutInfoCompatSaverImpl.b.put(str4, inaVar);
                                            if (f != null) {
                                                ttd ttdVar = new ttd((Object) shortcutInfoCompatSaverImpl, (Parcelable) f, (Object) str2, (byte) 11);
                                                mg9 mg9Var2 = new mg9();
                                                shortcutInfoCompatSaverImpl.e.submit(new zt4((Object) mg9Var2, (Object) ttdVar, (byte) 14));
                                                v96 v96Var2 = (v96) shortcutInfoCompatSaverImpl.c.put(str4, mg9Var2);
                                                if (v96Var2 != null) {
                                                    v96Var2.cancel(false);
                                                }
                                                mg9Var2.b(new uz1((Object) this, (Object) str4, (Object) mg9Var2, (byte) 3), shortcutInfoCompatSaverImpl.d);
                                            }
                                        }
                                    }
                                } else {
                                    break;
                                }
                            }
                            str2 = new File(shortcutInfoCompatSaverImpl.g, UUID.randomUUID().toString()).getAbsolutePath();
                            str = null;
                            cnaVar = new cna();
                            cnaVar.a = cnaVar2.a;
                            cnaVar.b = cnaVar2.b;
                            Intent[] intentArr3 = cnaVar2.c;
                            cnaVar.c = (Intent[]) Arrays.copyOf(intentArr3, intentArr3.length);
                            cnaVar.d = cnaVar2.d;
                            cnaVar.e = cnaVar2.e;
                            cnaVar.f = cnaVar2.f;
                            cnaVar.g = cnaVar2.g;
                            cnaVar.h = cnaVar2.h;
                            cnaVar.k = cnaVar2.k;
                            cnaVar.l = cnaVar2.l;
                            cnaVar.m = cnaVar2.m;
                            k98VarArr = cnaVar2.i;
                            if (k98VarArr != null) {
                            }
                            if (cnaVar2.j != null) {
                            }
                            persistableBundle = cnaVar2.n;
                            if (persistableBundle != null) {
                            }
                            cnaVar.h = null;
                            if (TextUtils.isEmpty(cnaVar.e)) {
                            }
                        }
                        str = null;
                        str2 = null;
                        cnaVar = new cna();
                        cnaVar.a = cnaVar2.a;
                        cnaVar.b = cnaVar2.b;
                        Intent[] intentArr32 = cnaVar2.c;
                        cnaVar.c = (Intent[]) Arrays.copyOf(intentArr32, intentArr32.length);
                        cnaVar.d = cnaVar2.d;
                        cnaVar.e = cnaVar2.e;
                        cnaVar.f = cnaVar2.f;
                        cnaVar.g = cnaVar2.g;
                        cnaVar.h = cnaVar2.h;
                        cnaVar.k = cnaVar2.k;
                        cnaVar.l = cnaVar2.l;
                        cnaVar.m = cnaVar2.m;
                        k98VarArr = cnaVar2.i;
                        if (k98VarArr != null) {
                        }
                        if (cnaVar2.j != null) {
                        }
                        persistableBundle = cnaVar2.n;
                        if (persistableBundle != null) {
                        }
                        cnaVar.h = null;
                        if (TextUtils.isEmpty(cnaVar.e)) {
                        }
                    }
                }
                shortcutInfoCompatSaverImpl.h(mg9Var);
                break;
        }
    }
}
