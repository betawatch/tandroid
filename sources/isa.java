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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class isa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ gl9 c;
    public final /* synthetic */ ShortcutInfoCompatSaverImpl d;

    public /* synthetic */ isa(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, ArrayList arrayList, gl9 gl9Var, byte b) {
        this.a = b;
        this.d = shortcutInfoCompatSaverImpl;
        this.b = arrayList;
        this.c = gl9Var;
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
        fsa fsaVar;
        me8[] me8VarArr;
        PersistableBundle persistableBundle;
        byte b = this.a;
        gl9 gl9Var = this.c;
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
                    pd6 pd6Var = (pd6) shortcutInfoCompatSaverImpl.c.remove(str3);
                    if (pd6Var != null) {
                        pd6Var.cancel(false);
                    }
                }
                shortcutInfoCompatSaverImpl.h(gl9Var);
                break;
            default:
                int size2 = arrayList.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    fsa fsaVar2 = (fsa) obj2;
                    Set set = fsaVar2.j;
                    if (set != null && !set.isEmpty()) {
                        IconCompat iconCompat = fsaVar2.h;
                        if (iconCompat != null) {
                            int i3 = iconCompat.i();
                            if (i3 != 1) {
                                if (i3 == 2) {
                                    str = shortcutInfoCompatSaverImpl.a.getResources().getResourceName(iconCompat.g());
                                    str2 = null;
                                    fsaVar = new fsa();
                                    fsaVar.a = fsaVar2.a;
                                    fsaVar.b = fsaVar2.b;
                                    Intent[] intentArr = fsaVar2.c;
                                    fsaVar.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                                    fsaVar.d = fsaVar2.d;
                                    fsaVar.e = fsaVar2.e;
                                    fsaVar.f = fsaVar2.f;
                                    fsaVar.g = fsaVar2.g;
                                    fsaVar.h = fsaVar2.h;
                                    fsaVar.k = fsaVar2.k;
                                    fsaVar.l = fsaVar2.l;
                                    fsaVar.m = fsaVar2.m;
                                    me8VarArr = fsaVar2.i;
                                    if (me8VarArr != null) {
                                        fsaVar.i = (me8[]) Arrays.copyOf(me8VarArr, me8VarArr.length);
                                    }
                                    if (fsaVar2.j != null) {
                                        fsaVar.j = new HashSet(fsaVar2.j);
                                    }
                                    persistableBundle = fsaVar2.n;
                                    if (persistableBundle != null) {
                                        fsaVar.n = persistableBundle;
                                    }
                                    fsaVar.h = null;
                                    if (TextUtils.isEmpty(fsaVar.e)) {
                                        ih6.i("Shortcut must have a non-empty label");
                                        break;
                                    } else {
                                        Intent[] intentArr2 = fsaVar.c;
                                        if (intentArr2 == null || intentArr2.length == 0) {
                                            ih6.i("Shortcut must have an intent");
                                            break;
                                        } else {
                                            lsa lsaVar = new lsa(fsaVar, str, str2);
                                            Bitmap f = str2 != null ? fsaVar2.h.f() : null;
                                            String str4 = fsaVar2.b;
                                            shortcutInfoCompatSaverImpl.b.put(str4, lsaVar);
                                            if (f != null) {
                                                jzd jzdVar = new jzd((Object) shortcutInfoCompatSaverImpl, (Parcelable) f, (Object) str2, (byte) 11);
                                                gl9 gl9Var2 = new gl9();
                                                shortcutInfoCompatSaverImpl.e.submit(new gw4((Object) gl9Var2, (Object) jzdVar, (byte) 14));
                                                pd6 pd6Var2 = (pd6) shortcutInfoCompatSaverImpl.c.put(str4, gl9Var2);
                                                if (pd6Var2 != null) {
                                                    pd6Var2.cancel(false);
                                                }
                                                gl9Var2.b(new b02(this, str4, gl9Var2, (byte) 3), shortcutInfoCompatSaverImpl.d);
                                            }
                                        }
                                    }
                                } else {
                                    break;
                                }
                            }
                            str2 = new File(shortcutInfoCompatSaverImpl.g, UUID.randomUUID().toString()).getAbsolutePath();
                            str = null;
                            fsaVar = new fsa();
                            fsaVar.a = fsaVar2.a;
                            fsaVar.b = fsaVar2.b;
                            Intent[] intentArr3 = fsaVar2.c;
                            fsaVar.c = (Intent[]) Arrays.copyOf(intentArr3, intentArr3.length);
                            fsaVar.d = fsaVar2.d;
                            fsaVar.e = fsaVar2.e;
                            fsaVar.f = fsaVar2.f;
                            fsaVar.g = fsaVar2.g;
                            fsaVar.h = fsaVar2.h;
                            fsaVar.k = fsaVar2.k;
                            fsaVar.l = fsaVar2.l;
                            fsaVar.m = fsaVar2.m;
                            me8VarArr = fsaVar2.i;
                            if (me8VarArr != null) {
                            }
                            if (fsaVar2.j != null) {
                            }
                            persistableBundle = fsaVar2.n;
                            if (persistableBundle != null) {
                            }
                            fsaVar.h = null;
                            if (TextUtils.isEmpty(fsaVar.e)) {
                            }
                        }
                        str = null;
                        str2 = null;
                        fsaVar = new fsa();
                        fsaVar.a = fsaVar2.a;
                        fsaVar.b = fsaVar2.b;
                        Intent[] intentArr32 = fsaVar2.c;
                        fsaVar.c = (Intent[]) Arrays.copyOf(intentArr32, intentArr32.length);
                        fsaVar.d = fsaVar2.d;
                        fsaVar.e = fsaVar2.e;
                        fsaVar.f = fsaVar2.f;
                        fsaVar.g = fsaVar2.g;
                        fsaVar.h = fsaVar2.h;
                        fsaVar.k = fsaVar2.k;
                        fsaVar.l = fsaVar2.l;
                        fsaVar.m = fsaVar2.m;
                        me8VarArr = fsaVar2.i;
                        if (me8VarArr != null) {
                        }
                        if (fsaVar2.j != null) {
                        }
                        persistableBundle = fsaVar2.n;
                        if (persistableBundle != null) {
                        }
                        fsaVar.h = null;
                        if (TextUtils.isEmpty(fsaVar.e)) {
                        }
                    }
                }
                shortcutInfoCompatSaverImpl.h(gl9Var);
                break;
        }
    }
}
