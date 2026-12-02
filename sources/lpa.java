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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class lpa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ ni9 c;
    public final /* synthetic */ ShortcutInfoCompatSaverImpl d;

    public /* synthetic */ lpa(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, ArrayList arrayList, ni9 ni9Var, byte b) {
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
        ipa ipaVar;
        lb8[] lb8VarArr;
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
                    ipa ipaVar2 = (ipa) obj2;
                    Set set = ipaVar2.j;
                    if (set != null && !set.isEmpty()) {
                        IconCompat iconCompat = ipaVar2.h;
                        if (iconCompat != null) {
                            int i3 = iconCompat.i();
                            if (i3 != 1) {
                                if (i3 == 2) {
                                    str = shortcutInfoCompatSaverImpl.a.getResources().getResourceName(iconCompat.g());
                                    str2 = null;
                                    ipaVar = new ipa();
                                    ipaVar.a = ipaVar2.a;
                                    ipaVar.b = ipaVar2.b;
                                    Intent[] intentArr = ipaVar2.c;
                                    ipaVar.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                                    ipaVar.d = ipaVar2.d;
                                    ipaVar.e = ipaVar2.e;
                                    ipaVar.f = ipaVar2.f;
                                    ipaVar.g = ipaVar2.g;
                                    ipaVar.h = ipaVar2.h;
                                    ipaVar.k = ipaVar2.k;
                                    ipaVar.l = ipaVar2.l;
                                    ipaVar.m = ipaVar2.m;
                                    lb8VarArr = ipaVar2.i;
                                    if (lb8VarArr != null) {
                                        ipaVar.i = (lb8[]) Arrays.copyOf(lb8VarArr, lb8VarArr.length);
                                    }
                                    if (ipaVar2.j != null) {
                                        ipaVar.j = new HashSet(ipaVar2.j);
                                    }
                                    persistableBundle = ipaVar2.n;
                                    if (persistableBundle != null) {
                                        ipaVar.n = persistableBundle;
                                    }
                                    ipaVar.h = null;
                                    if (TextUtils.isEmpty(ipaVar.e)) {
                                        te6.i("Shortcut must have a non-empty label");
                                        break;
                                    } else {
                                        Intent[] intentArr2 = ipaVar.c;
                                        if (intentArr2 == null || intentArr2.length == 0) {
                                            te6.i("Shortcut must have an intent");
                                            break;
                                        } else {
                                            opa opaVar = new opa(ipaVar, str, str2);
                                            Bitmap f = str2 != null ? ipaVar2.h.f() : null;
                                            String str4 = ipaVar2.b;
                                            shortcutInfoCompatSaverImpl.b.put(str4, opaVar);
                                            if (f != null) {
                                                ewd ewdVar = new ewd((Object) shortcutInfoCompatSaverImpl, (Parcelable) f, (Object) str2, (byte) 11);
                                                ni9 ni9Var2 = new ni9();
                                                shortcutInfoCompatSaverImpl.e.submit(new vu4((Object) ni9Var2, (Object) ewdVar, (byte) 14));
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
                            ipaVar = new ipa();
                            ipaVar.a = ipaVar2.a;
                            ipaVar.b = ipaVar2.b;
                            Intent[] intentArr3 = ipaVar2.c;
                            ipaVar.c = (Intent[]) Arrays.copyOf(intentArr3, intentArr3.length);
                            ipaVar.d = ipaVar2.d;
                            ipaVar.e = ipaVar2.e;
                            ipaVar.f = ipaVar2.f;
                            ipaVar.g = ipaVar2.g;
                            ipaVar.h = ipaVar2.h;
                            ipaVar.k = ipaVar2.k;
                            ipaVar.l = ipaVar2.l;
                            ipaVar.m = ipaVar2.m;
                            lb8VarArr = ipaVar2.i;
                            if (lb8VarArr != null) {
                            }
                            if (ipaVar2.j != null) {
                            }
                            persistableBundle = ipaVar2.n;
                            if (persistableBundle != null) {
                            }
                            ipaVar.h = null;
                            if (TextUtils.isEmpty(ipaVar.e)) {
                            }
                        }
                        str = null;
                        str2 = null;
                        ipaVar = new ipa();
                        ipaVar.a = ipaVar2.a;
                        ipaVar.b = ipaVar2.b;
                        Intent[] intentArr32 = ipaVar2.c;
                        ipaVar.c = (Intent[]) Arrays.copyOf(intentArr32, intentArr32.length);
                        ipaVar.d = ipaVar2.d;
                        ipaVar.e = ipaVar2.e;
                        ipaVar.f = ipaVar2.f;
                        ipaVar.g = ipaVar2.g;
                        ipaVar.h = ipaVar2.h;
                        ipaVar.k = ipaVar2.k;
                        ipaVar.l = ipaVar2.l;
                        ipaVar.m = ipaVar2.m;
                        lb8VarArr = ipaVar2.i;
                        if (lb8VarArr != null) {
                        }
                        if (ipaVar2.j != null) {
                        }
                        persistableBundle = ipaVar2.n;
                        if (persistableBundle != null) {
                        }
                        ipaVar.h = null;
                        if (TextUtils.isEmpty(ipaVar.e)) {
                        }
                    }
                }
                shortcutInfoCompatSaverImpl.h(ni9Var);
                break;
        }
    }
}
