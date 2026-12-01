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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class kpa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ ni9 c;
    public final /* synthetic */ ShortcutInfoCompatSaverImpl d;

    public /* synthetic */ kpa(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, ArrayList arrayList, ni9 ni9Var, byte b) {
        this.a = b;
        this.d = shortcutInfoCompatSaverImpl;
        this.b = arrayList;
        this.c = ni9Var;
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
        hpa hpaVar;
        kb8[] kb8VarArr;
        PersistableBundle persistableBundle;
        byte b = this.a;
        ni9 ni9Var = this.c;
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
                    bb6 bb6Var = (bb6) shortcutInfoCompatSaverImpl.c.remove(str3);
                    if (bb6Var != null) {
                        bb6Var.cancel(false);
                    }
                }
                shortcutInfoCompatSaverImpl.h(ni9Var);
                break;
            default:
                int size2 = arrayList.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    hpa hpaVar2 = (hpa) obj2;
                    Set set = hpaVar2.j;
                    if (set != null && !set.isEmpty()) {
                        IconCompat iconCompat = hpaVar2.h;
                        if (iconCompat != null) {
                            int i3 = iconCompat.i();
                            if (i3 != 1) {
                                if (i3 == 2) {
                                    str = shortcutInfoCompatSaverImpl.a.getResources().getResourceName(iconCompat.g());
                                    str2 = null;
                                    hpaVar = new hpa();
                                    hpaVar.a = hpaVar2.a;
                                    hpaVar.b = hpaVar2.b;
                                    Intent[] intentArr = hpaVar2.c;
                                    hpaVar.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                                    hpaVar.d = hpaVar2.d;
                                    hpaVar.e = hpaVar2.e;
                                    hpaVar.f = hpaVar2.f;
                                    hpaVar.g = hpaVar2.g;
                                    hpaVar.h = hpaVar2.h;
                                    hpaVar.k = hpaVar2.k;
                                    hpaVar.l = hpaVar2.l;
                                    hpaVar.m = hpaVar2.m;
                                    kb8VarArr = hpaVar2.i;
                                    if (kb8VarArr != null) {
                                        hpaVar.i = (kb8[]) Arrays.copyOf(kb8VarArr, kb8VarArr.length);
                                    }
                                    if (hpaVar2.j != null) {
                                        hpaVar.j = new HashSet(hpaVar2.j);
                                    }
                                    persistableBundle = hpaVar2.n;
                                    if (persistableBundle != null) {
                                        hpaVar.n = persistableBundle;
                                    }
                                    hpaVar.h = null;
                                    if (TextUtils.isEmpty(hpaVar.e)) {
                                        ue6.j("Shortcut must have a non-empty label");
                                        break;
                                    } else {
                                        Intent[] intentArr2 = hpaVar.c;
                                        if (intentArr2 == null || intentArr2.length == 0) {
                                            ue6.j("Shortcut must have an intent");
                                            break;
                                        } else {
                                            npa npaVar = new npa(hpaVar, str, str2);
                                            Bitmap f = str2 != null ? hpaVar2.h.f() : null;
                                            String str4 = hpaVar2.b;
                                            shortcutInfoCompatSaverImpl.b.put(str4, npaVar);
                                            if (f != null) {
                                                dwd dwdVar = new dwd((Object) shortcutInfoCompatSaverImpl, (Parcelable) f, (Object) str2, (byte) 11);
                                                ni9 ni9Var2 = new ni9();
                                                shortcutInfoCompatSaverImpl.e.submit(new wu4((Object) ni9Var2, (Object) dwdVar, (byte) 14));
                                                bb6 bb6Var2 = (bb6) shortcutInfoCompatSaverImpl.c.put(str4, ni9Var2);
                                                if (bb6Var2 != null) {
                                                    bb6Var2.cancel(false);
                                                }
                                                ni9Var2.b(new jz1(this, str4, ni9Var2, (byte) 3), shortcutInfoCompatSaverImpl.d);
                                            }
                                        }
                                    }
                                } else {
                                    break;
                                }
                            }
                            str2 = new File(shortcutInfoCompatSaverImpl.g, UUID.randomUUID().toString()).getAbsolutePath();
                            str = null;
                            hpaVar = new hpa();
                            hpaVar.a = hpaVar2.a;
                            hpaVar.b = hpaVar2.b;
                            Intent[] intentArr3 = hpaVar2.c;
                            hpaVar.c = (Intent[]) Arrays.copyOf(intentArr3, intentArr3.length);
                            hpaVar.d = hpaVar2.d;
                            hpaVar.e = hpaVar2.e;
                            hpaVar.f = hpaVar2.f;
                            hpaVar.g = hpaVar2.g;
                            hpaVar.h = hpaVar2.h;
                            hpaVar.k = hpaVar2.k;
                            hpaVar.l = hpaVar2.l;
                            hpaVar.m = hpaVar2.m;
                            kb8VarArr = hpaVar2.i;
                            if (kb8VarArr != null) {
                            }
                            if (hpaVar2.j != null) {
                            }
                            persistableBundle = hpaVar2.n;
                            if (persistableBundle != null) {
                            }
                            hpaVar.h = null;
                            if (TextUtils.isEmpty(hpaVar.e)) {
                            }
                        }
                        str = null;
                        str2 = null;
                        hpaVar = new hpa();
                        hpaVar.a = hpaVar2.a;
                        hpaVar.b = hpaVar2.b;
                        Intent[] intentArr32 = hpaVar2.c;
                        hpaVar.c = (Intent[]) Arrays.copyOf(intentArr32, intentArr32.length);
                        hpaVar.d = hpaVar2.d;
                        hpaVar.e = hpaVar2.e;
                        hpaVar.f = hpaVar2.f;
                        hpaVar.g = hpaVar2.g;
                        hpaVar.h = hpaVar2.h;
                        hpaVar.k = hpaVar2.k;
                        hpaVar.l = hpaVar2.l;
                        hpaVar.m = hpaVar2.m;
                        kb8VarArr = hpaVar2.i;
                        if (kb8VarArr != null) {
                        }
                        if (hpaVar2.j != null) {
                        }
                        persistableBundle = hpaVar2.n;
                        if (persistableBundle != null) {
                        }
                        hpaVar.h = null;
                        if (TextUtils.isEmpty(hpaVar.e)) {
                        }
                    }
                }
                shortcutInfoCompatSaverImpl.h(ni9Var);
                break;
        }
    }
}
