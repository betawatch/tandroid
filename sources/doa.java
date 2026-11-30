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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class doa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ jh9 c;
    public final /* synthetic */ ShortcutInfoCompatSaverImpl d;

    public /* synthetic */ doa(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, ArrayList arrayList, jh9 jh9Var, byte b) {
        this.a = b;
        this.d = shortcutInfoCompatSaverImpl;
        this.b = arrayList;
        this.c = jh9Var;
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
        aoa aoaVar;
        ga8[] ga8VarArr;
        PersistableBundle persistableBundle;
        byte b = this.a;
        jh9 jh9Var = this.c;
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
                    da6 da6Var = (da6) shortcutInfoCompatSaverImpl.c.remove(str3);
                    if (da6Var != null) {
                        da6Var.cancel(false);
                    }
                }
                shortcutInfoCompatSaverImpl.h(jh9Var);
                break;
            default:
                int size2 = arrayList.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    aoa aoaVar2 = (aoa) obj2;
                    Set set = aoaVar2.j;
                    if (set != null && !set.isEmpty()) {
                        IconCompat iconCompat = aoaVar2.h;
                        if (iconCompat != null) {
                            int i3 = iconCompat.i();
                            if (i3 != 1) {
                                if (i3 == 2) {
                                    str = shortcutInfoCompatSaverImpl.a.getResources().getResourceName(iconCompat.g());
                                    str2 = null;
                                    aoaVar = new aoa();
                                    aoaVar.a = aoaVar2.a;
                                    aoaVar.b = aoaVar2.b;
                                    Intent[] intentArr = aoaVar2.c;
                                    aoaVar.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                                    aoaVar.d = aoaVar2.d;
                                    aoaVar.e = aoaVar2.e;
                                    aoaVar.f = aoaVar2.f;
                                    aoaVar.g = aoaVar2.g;
                                    aoaVar.h = aoaVar2.h;
                                    aoaVar.k = aoaVar2.k;
                                    aoaVar.l = aoaVar2.l;
                                    aoaVar.m = aoaVar2.m;
                                    ga8VarArr = aoaVar2.i;
                                    if (ga8VarArr != null) {
                                        aoaVar.i = (ga8[]) Arrays.copyOf(ga8VarArr, ga8VarArr.length);
                                    }
                                    if (aoaVar2.j != null) {
                                        aoaVar.j = new HashSet(aoaVar2.j);
                                    }
                                    persistableBundle = aoaVar2.n;
                                    if (persistableBundle != null) {
                                        aoaVar.n = persistableBundle;
                                    }
                                    aoaVar.h = null;
                                    if (TextUtils.isEmpty(aoaVar.e)) {
                                        wd6.i("Shortcut must have a non-empty label");
                                        break;
                                    } else {
                                        Intent[] intentArr2 = aoaVar.c;
                                        if (intentArr2 == null || intentArr2.length == 0) {
                                            wd6.i("Shortcut must have an intent");
                                            break;
                                        } else {
                                            goa goaVar = new goa(aoaVar, str, str2);
                                            Bitmap f = str2 != null ? aoaVar2.h.f() : null;
                                            String str4 = aoaVar2.b;
                                            shortcutInfoCompatSaverImpl.b.put(str4, goaVar);
                                            if (f != null) {
                                                avd avdVar = new avd((Object) shortcutInfoCompatSaverImpl, (Parcelable) f, (Object) str2, (byte) 11);
                                                jh9 jh9Var2 = new jh9();
                                                shortcutInfoCompatSaverImpl.e.submit(new zt4((Object) jh9Var2, (Object) avdVar, (byte) 14));
                                                da6 da6Var2 = (da6) shortcutInfoCompatSaverImpl.c.put(str4, jh9Var2);
                                                if (da6Var2 != null) {
                                                    da6Var2.cancel(false);
                                                }
                                                jh9Var2.b(new xy1((Object) this, (Object) str4, (Object) jh9Var2, (byte) 3), shortcutInfoCompatSaverImpl.d);
                                            }
                                        }
                                    }
                                } else {
                                    break;
                                }
                            }
                            str2 = new File(shortcutInfoCompatSaverImpl.g, UUID.randomUUID().toString()).getAbsolutePath();
                            str = null;
                            aoaVar = new aoa();
                            aoaVar.a = aoaVar2.a;
                            aoaVar.b = aoaVar2.b;
                            Intent[] intentArr3 = aoaVar2.c;
                            aoaVar.c = (Intent[]) Arrays.copyOf(intentArr3, intentArr3.length);
                            aoaVar.d = aoaVar2.d;
                            aoaVar.e = aoaVar2.e;
                            aoaVar.f = aoaVar2.f;
                            aoaVar.g = aoaVar2.g;
                            aoaVar.h = aoaVar2.h;
                            aoaVar.k = aoaVar2.k;
                            aoaVar.l = aoaVar2.l;
                            aoaVar.m = aoaVar2.m;
                            ga8VarArr = aoaVar2.i;
                            if (ga8VarArr != null) {
                            }
                            if (aoaVar2.j != null) {
                            }
                            persistableBundle = aoaVar2.n;
                            if (persistableBundle != null) {
                            }
                            aoaVar.h = null;
                            if (TextUtils.isEmpty(aoaVar.e)) {
                            }
                        }
                        str = null;
                        str2 = null;
                        aoaVar = new aoa();
                        aoaVar.a = aoaVar2.a;
                        aoaVar.b = aoaVar2.b;
                        Intent[] intentArr32 = aoaVar2.c;
                        aoaVar.c = (Intent[]) Arrays.copyOf(intentArr32, intentArr32.length);
                        aoaVar.d = aoaVar2.d;
                        aoaVar.e = aoaVar2.e;
                        aoaVar.f = aoaVar2.f;
                        aoaVar.g = aoaVar2.g;
                        aoaVar.h = aoaVar2.h;
                        aoaVar.k = aoaVar2.k;
                        aoaVar.l = aoaVar2.l;
                        aoaVar.m = aoaVar2.m;
                        ga8VarArr = aoaVar2.i;
                        if (ga8VarArr != null) {
                        }
                        if (aoaVar2.j != null) {
                        }
                        persistableBundle = aoaVar2.n;
                        if (persistableBundle != null) {
                        }
                        aoaVar.h = null;
                        if (TextUtils.isEmpty(aoaVar.e)) {
                        }
                    }
                }
                shortcutInfoCompatSaverImpl.h(jh9Var);
                break;
        }
    }
}
