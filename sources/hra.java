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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class hra implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ jk9 c;
    public final /* synthetic */ ShortcutInfoCompatSaverImpl d;

    public /* synthetic */ hra(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, ArrayList arrayList, jk9 jk9Var, byte b) {
        this.a = b;
        this.d = shortcutInfoCompatSaverImpl;
        this.b = arrayList;
        this.c = jk9Var;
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
        era eraVar;
        jd8[] jd8VarArr;
        PersistableBundle persistableBundle;
        byte b = this.a;
        jk9 jk9Var = this.c;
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
                    gc6 gc6Var = (gc6) shortcutInfoCompatSaverImpl.c.remove(str3);
                    if (gc6Var != null) {
                        gc6Var.cancel(false);
                    }
                }
                shortcutInfoCompatSaverImpl.h(jk9Var);
                break;
            default:
                int size2 = arrayList.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    era eraVar2 = (era) obj2;
                    Set set = eraVar2.j;
                    if (set != null && !set.isEmpty()) {
                        IconCompat iconCompat = eraVar2.h;
                        if (iconCompat != null) {
                            int i3 = iconCompat.i();
                            if (i3 != 1) {
                                if (i3 == 2) {
                                    str = shortcutInfoCompatSaverImpl.a.getResources().getResourceName(iconCompat.g());
                                    str2 = null;
                                    eraVar = new era();
                                    eraVar.a = eraVar2.a;
                                    eraVar.b = eraVar2.b;
                                    Intent[] intentArr = eraVar2.c;
                                    eraVar.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                                    eraVar.d = eraVar2.d;
                                    eraVar.e = eraVar2.e;
                                    eraVar.f = eraVar2.f;
                                    eraVar.g = eraVar2.g;
                                    eraVar.h = eraVar2.h;
                                    eraVar.k = eraVar2.k;
                                    eraVar.l = eraVar2.l;
                                    eraVar.m = eraVar2.m;
                                    jd8VarArr = eraVar2.i;
                                    if (jd8VarArr != null) {
                                        eraVar.i = (jd8[]) Arrays.copyOf(jd8VarArr, jd8VarArr.length);
                                    }
                                    if (eraVar2.j != null) {
                                        eraVar.j = new HashSet(eraVar2.j);
                                    }
                                    persistableBundle = eraVar2.n;
                                    if (persistableBundle != null) {
                                        eraVar.n = persistableBundle;
                                    }
                                    eraVar.h = null;
                                    if (TextUtils.isEmpty(eraVar.e)) {
                                        zf6.i("Shortcut must have a non-empty label");
                                        break;
                                    } else {
                                        Intent[] intentArr2 = eraVar.c;
                                        if (intentArr2 == null || intentArr2.length == 0) {
                                            zf6.i("Shortcut must have an intent");
                                            break;
                                        } else {
                                            kra kraVar = new kra(eraVar, str, str2);
                                            Bitmap f = str2 != null ? eraVar2.h.f() : null;
                                            String str4 = eraVar2.b;
                                            shortcutInfoCompatSaverImpl.b.put(str4, kraVar);
                                            if (f != null) {
                                                syd sydVar = new syd((Object) shortcutInfoCompatSaverImpl, (Parcelable) f, (Object) str2, (byte) 11);
                                                jk9 jk9Var2 = new jk9();
                                                shortcutInfoCompatSaverImpl.e.submit(new yv4((Object) jk9Var2, (Object) sydVar, (byte) 14));
                                                gc6 gc6Var2 = (gc6) shortcutInfoCompatSaverImpl.c.put(str4, jk9Var2);
                                                if (gc6Var2 != null) {
                                                    gc6Var2.cancel(false);
                                                }
                                                jk9Var2.b(new wz1(this, str4, jk9Var2, (byte) 3), shortcutInfoCompatSaverImpl.d);
                                            }
                                        }
                                    }
                                } else {
                                    break;
                                }
                            }
                            str2 = new File(shortcutInfoCompatSaverImpl.g, UUID.randomUUID().toString()).getAbsolutePath();
                            str = null;
                            eraVar = new era();
                            eraVar.a = eraVar2.a;
                            eraVar.b = eraVar2.b;
                            Intent[] intentArr3 = eraVar2.c;
                            eraVar.c = (Intent[]) Arrays.copyOf(intentArr3, intentArr3.length);
                            eraVar.d = eraVar2.d;
                            eraVar.e = eraVar2.e;
                            eraVar.f = eraVar2.f;
                            eraVar.g = eraVar2.g;
                            eraVar.h = eraVar2.h;
                            eraVar.k = eraVar2.k;
                            eraVar.l = eraVar2.l;
                            eraVar.m = eraVar2.m;
                            jd8VarArr = eraVar2.i;
                            if (jd8VarArr != null) {
                            }
                            if (eraVar2.j != null) {
                            }
                            persistableBundle = eraVar2.n;
                            if (persistableBundle != null) {
                            }
                            eraVar.h = null;
                            if (TextUtils.isEmpty(eraVar.e)) {
                            }
                        }
                        str = null;
                        str2 = null;
                        eraVar = new era();
                        eraVar.a = eraVar2.a;
                        eraVar.b = eraVar2.b;
                        Intent[] intentArr32 = eraVar2.c;
                        eraVar.c = (Intent[]) Arrays.copyOf(intentArr32, intentArr32.length);
                        eraVar.d = eraVar2.d;
                        eraVar.e = eraVar2.e;
                        eraVar.f = eraVar2.f;
                        eraVar.g = eraVar2.g;
                        eraVar.h = eraVar2.h;
                        eraVar.k = eraVar2.k;
                        eraVar.l = eraVar2.l;
                        eraVar.m = eraVar2.m;
                        jd8VarArr = eraVar2.i;
                        if (jd8VarArr != null) {
                        }
                        if (eraVar2.j != null) {
                        }
                        persistableBundle = eraVar2.n;
                        if (persistableBundle != null) {
                        }
                        eraVar.h = null;
                        if (TextUtils.isEmpty(eraVar.e)) {
                        }
                    }
                }
                shortcutInfoCompatSaverImpl.h(jk9Var);
                break;
        }
    }
}
