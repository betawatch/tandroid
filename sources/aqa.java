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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class aqa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ dj9 c;
    public final /* synthetic */ ShortcutInfoCompatSaverImpl d;

    public /* synthetic */ aqa(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, ArrayList arrayList, dj9 dj9Var, byte b) {
        this.a = b;
        this.d = shortcutInfoCompatSaverImpl;
        this.b = arrayList;
        this.c = dj9Var;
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
        xpa xpaVar;
        bc8[] bc8VarArr;
        PersistableBundle persistableBundle;
        byte b = this.a;
        dj9 dj9Var = this.c;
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
                    vb6 vb6Var = (vb6) shortcutInfoCompatSaverImpl.c.remove(str3);
                    if (vb6Var != null) {
                        vb6Var.cancel(false);
                    }
                }
                shortcutInfoCompatSaverImpl.h(dj9Var);
                break;
            default:
                int size2 = arrayList.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    xpa xpaVar2 = (xpa) obj2;
                    Set set = xpaVar2.j;
                    if (set != null && !set.isEmpty()) {
                        IconCompat iconCompat = xpaVar2.h;
                        if (iconCompat != null) {
                            int i3 = iconCompat.i();
                            if (i3 != 1) {
                                if (i3 == 2) {
                                    str = shortcutInfoCompatSaverImpl.a.getResources().getResourceName(iconCompat.g());
                                    str2 = null;
                                    xpaVar = new xpa();
                                    xpaVar.a = xpaVar2.a;
                                    xpaVar.b = xpaVar2.b;
                                    Intent[] intentArr = xpaVar2.c;
                                    xpaVar.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                                    xpaVar.d = xpaVar2.d;
                                    xpaVar.e = xpaVar2.e;
                                    xpaVar.f = xpaVar2.f;
                                    xpaVar.g = xpaVar2.g;
                                    xpaVar.h = xpaVar2.h;
                                    xpaVar.k = xpaVar2.k;
                                    xpaVar.l = xpaVar2.l;
                                    xpaVar.m = xpaVar2.m;
                                    bc8VarArr = xpaVar2.i;
                                    if (bc8VarArr != null) {
                                        xpaVar.i = (bc8[]) Arrays.copyOf(bc8VarArr, bc8VarArr.length);
                                    }
                                    if (xpaVar2.j != null) {
                                        xpaVar.j = new HashSet(xpaVar2.j);
                                    }
                                    persistableBundle = xpaVar2.n;
                                    if (persistableBundle != null) {
                                        xpaVar.n = persistableBundle;
                                    }
                                    xpaVar.h = null;
                                    if (TextUtils.isEmpty(xpaVar.e)) {
                                        of6.i("Shortcut must have a non-empty label");
                                        break;
                                    } else {
                                        Intent[] intentArr2 = xpaVar.c;
                                        if (intentArr2 == null || intentArr2.length == 0) {
                                            of6.i("Shortcut must have an intent");
                                            break;
                                        } else {
                                            eqa eqaVar = new eqa(xpaVar, str, str2);
                                            Bitmap f = str2 != null ? xpaVar2.h.f() : null;
                                            String str4 = xpaVar2.b;
                                            shortcutInfoCompatSaverImpl.b.put(str4, eqaVar);
                                            if (f != null) {
                                                dxd dxdVar = new dxd((Object) shortcutInfoCompatSaverImpl, (Parcelable) f, (Object) str2, (byte) 11);
                                                dj9 dj9Var2 = new dj9();
                                                shortcutInfoCompatSaverImpl.e.submit(new pv4((Object) dj9Var2, (Object) dxdVar, (byte) 14));
                                                vb6 vb6Var2 = (vb6) shortcutInfoCompatSaverImpl.c.put(str4, dj9Var2);
                                                if (vb6Var2 != null) {
                                                    vb6Var2.cancel(false);
                                                }
                                                dj9Var2.b(new wz1(this, str4, dj9Var2, (byte) 3), shortcutInfoCompatSaverImpl.d);
                                            }
                                        }
                                    }
                                } else {
                                    break;
                                }
                            }
                            str2 = new File(shortcutInfoCompatSaverImpl.g, UUID.randomUUID().toString()).getAbsolutePath();
                            str = null;
                            xpaVar = new xpa();
                            xpaVar.a = xpaVar2.a;
                            xpaVar.b = xpaVar2.b;
                            Intent[] intentArr3 = xpaVar2.c;
                            xpaVar.c = (Intent[]) Arrays.copyOf(intentArr3, intentArr3.length);
                            xpaVar.d = xpaVar2.d;
                            xpaVar.e = xpaVar2.e;
                            xpaVar.f = xpaVar2.f;
                            xpaVar.g = xpaVar2.g;
                            xpaVar.h = xpaVar2.h;
                            xpaVar.k = xpaVar2.k;
                            xpaVar.l = xpaVar2.l;
                            xpaVar.m = xpaVar2.m;
                            bc8VarArr = xpaVar2.i;
                            if (bc8VarArr != null) {
                            }
                            if (xpaVar2.j != null) {
                            }
                            persistableBundle = xpaVar2.n;
                            if (persistableBundle != null) {
                            }
                            xpaVar.h = null;
                            if (TextUtils.isEmpty(xpaVar.e)) {
                            }
                        }
                        str = null;
                        str2 = null;
                        xpaVar = new xpa();
                        xpaVar.a = xpaVar2.a;
                        xpaVar.b = xpaVar2.b;
                        Intent[] intentArr32 = xpaVar2.c;
                        xpaVar.c = (Intent[]) Arrays.copyOf(intentArr32, intentArr32.length);
                        xpaVar.d = xpaVar2.d;
                        xpaVar.e = xpaVar2.e;
                        xpaVar.f = xpaVar2.f;
                        xpaVar.g = xpaVar2.g;
                        xpaVar.h = xpaVar2.h;
                        xpaVar.k = xpaVar2.k;
                        xpaVar.l = xpaVar2.l;
                        xpaVar.m = xpaVar2.m;
                        bc8VarArr = xpaVar2.i;
                        if (bc8VarArr != null) {
                        }
                        if (xpaVar2.j != null) {
                        }
                        persistableBundle = xpaVar2.n;
                        if (persistableBundle != null) {
                        }
                        xpaVar.h = null;
                        if (TextUtils.isEmpty(xpaVar.e)) {
                        }
                    }
                }
                shortcutInfoCompatSaverImpl.h(dj9Var);
                break;
        }
    }
}
