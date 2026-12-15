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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class uta implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ mm9 c;
    public final /* synthetic */ ShortcutInfoCompatSaverImpl d;

    public /* synthetic */ uta(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, ArrayList arrayList, mm9 mm9Var, byte b) {
        this.a = b;
        this.d = shortcutInfoCompatSaverImpl;
        this.b = arrayList;
        this.c = mm9Var;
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
        rta rtaVar;
        rf8[] rf8VarArr;
        PersistableBundle persistableBundle;
        byte b = this.a;
        mm9 mm9Var = this.c;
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
                    ne6 ne6Var = (ne6) shortcutInfoCompatSaverImpl.c.remove(str3);
                    if (ne6Var != null) {
                        ne6Var.cancel(false);
                    }
                }
                shortcutInfoCompatSaverImpl.h(mm9Var);
                break;
            default:
                int size2 = arrayList.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    rta rtaVar2 = (rta) obj2;
                    Set set = rtaVar2.j;
                    if (set != null && !set.isEmpty()) {
                        IconCompat iconCompat = rtaVar2.h;
                        if (iconCompat != null) {
                            int i3 = iconCompat.i();
                            if (i3 != 1) {
                                if (i3 == 2) {
                                    str = shortcutInfoCompatSaverImpl.a.getResources().getResourceName(iconCompat.g());
                                    str2 = null;
                                    rtaVar = new rta();
                                    rtaVar.a = rtaVar2.a;
                                    rtaVar.b = rtaVar2.b;
                                    Intent[] intentArr = rtaVar2.c;
                                    rtaVar.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                                    rtaVar.d = rtaVar2.d;
                                    rtaVar.e = rtaVar2.e;
                                    rtaVar.f = rtaVar2.f;
                                    rtaVar.g = rtaVar2.g;
                                    rtaVar.h = rtaVar2.h;
                                    rtaVar.k = rtaVar2.k;
                                    rtaVar.l = rtaVar2.l;
                                    rtaVar.m = rtaVar2.m;
                                    rf8VarArr = rtaVar2.i;
                                    if (rf8VarArr != null) {
                                        rtaVar.i = (rf8[]) Arrays.copyOf(rf8VarArr, rf8VarArr.length);
                                    }
                                    if (rtaVar2.j != null) {
                                        rtaVar.j = new HashSet(rtaVar2.j);
                                    }
                                    persistableBundle = rtaVar2.n;
                                    if (persistableBundle != null) {
                                        rtaVar.n = persistableBundle;
                                    }
                                    rtaVar.h = null;
                                    if (TextUtils.isEmpty(rtaVar.e)) {
                                        gi6.j("Shortcut must have a non-empty label");
                                        break;
                                    } else {
                                        Intent[] intentArr2 = rtaVar.c;
                                        if (intentArr2 == null || intentArr2.length == 0) {
                                            gi6.j("Shortcut must have an intent");
                                            break;
                                        } else {
                                            xta xtaVar = new xta(rtaVar, str, str2);
                                            Bitmap f = str2 != null ? rtaVar2.h.f() : null;
                                            String str4 = rtaVar2.b;
                                            shortcutInfoCompatSaverImpl.b.put(str4, xtaVar);
                                            if (f != null) {
                                                l1e l1eVar = new l1e((Object) shortcutInfoCompatSaverImpl, (Parcelable) f, (Object) str2, (byte) 11);
                                                mm9 mm9Var2 = new mm9();
                                                shortcutInfoCompatSaverImpl.e.submit(new vw4((Object) mm9Var2, (Object) l1eVar, (byte) 14));
                                                ne6 ne6Var2 = (ne6) shortcutInfoCompatSaverImpl.c.put(str4, mm9Var2);
                                                if (ne6Var2 != null) {
                                                    ne6Var2.cancel(false);
                                                }
                                                mm9Var2.b(new b02(this, str4, mm9Var2, (byte) 3), shortcutInfoCompatSaverImpl.d);
                                            }
                                        }
                                    }
                                } else {
                                    break;
                                }
                            }
                            str2 = new File(shortcutInfoCompatSaverImpl.g, UUID.randomUUID().toString()).getAbsolutePath();
                            str = null;
                            rtaVar = new rta();
                            rtaVar.a = rtaVar2.a;
                            rtaVar.b = rtaVar2.b;
                            Intent[] intentArr3 = rtaVar2.c;
                            rtaVar.c = (Intent[]) Arrays.copyOf(intentArr3, intentArr3.length);
                            rtaVar.d = rtaVar2.d;
                            rtaVar.e = rtaVar2.e;
                            rtaVar.f = rtaVar2.f;
                            rtaVar.g = rtaVar2.g;
                            rtaVar.h = rtaVar2.h;
                            rtaVar.k = rtaVar2.k;
                            rtaVar.l = rtaVar2.l;
                            rtaVar.m = rtaVar2.m;
                            rf8VarArr = rtaVar2.i;
                            if (rf8VarArr != null) {
                            }
                            if (rtaVar2.j != null) {
                            }
                            persistableBundle = rtaVar2.n;
                            if (persistableBundle != null) {
                            }
                            rtaVar.h = null;
                            if (TextUtils.isEmpty(rtaVar.e)) {
                            }
                        }
                        str = null;
                        str2 = null;
                        rtaVar = new rta();
                        rtaVar.a = rtaVar2.a;
                        rtaVar.b = rtaVar2.b;
                        Intent[] intentArr32 = rtaVar2.c;
                        rtaVar.c = (Intent[]) Arrays.copyOf(intentArr32, intentArr32.length);
                        rtaVar.d = rtaVar2.d;
                        rtaVar.e = rtaVar2.e;
                        rtaVar.f = rtaVar2.f;
                        rtaVar.g = rtaVar2.g;
                        rtaVar.h = rtaVar2.h;
                        rtaVar.k = rtaVar2.k;
                        rtaVar.l = rtaVar2.l;
                        rtaVar.m = rtaVar2.m;
                        rf8VarArr = rtaVar2.i;
                        if (rf8VarArr != null) {
                        }
                        if (rtaVar2.j != null) {
                        }
                        persistableBundle = rtaVar2.n;
                        if (persistableBundle != null) {
                        }
                        rtaVar.h = null;
                        if (TextUtils.isEmpty(rtaVar.e)) {
                        }
                    }
                }
                shortcutInfoCompatSaverImpl.h(mm9Var);
                break;
        }
    }
}
