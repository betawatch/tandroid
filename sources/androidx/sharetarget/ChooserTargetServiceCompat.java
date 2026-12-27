package androidx.sharetarget;

import android.content.ComponentName;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Bundle;
import android.service.chooser.ChooserTarget;
import android.service.chooser.ChooserTargetService;
import android.util.Log;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class ChooserTargetServiceCompat extends ChooserTargetService {
    @Override // android.service.chooser.ChooserTargetService
    public final List onGetChooserTargets(ComponentName componentName, IntentFilter intentFilter) {
        IconCompat iconCompat;
        Context applicationContext = getApplicationContext();
        if (onf.a == null) {
            synchronized (onf.b) {
                if (onf.a == null) {
                    onf.a = onf.c(applicationContext);
                }
            }
        }
        ArrayList arrayList = onf.a;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            hwa hwaVar = (hwa) obj;
            if (hwaVar.b.equals(componentName.getClassName())) {
                gwa[] gwaVarArr = hwaVar.a;
                int length = gwaVarArr.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    }
                    if (intentFilter.hasDataType(gwaVarArr[i2].a)) {
                        arrayList2.add(hwaVar);
                        break;
                    }
                    i2++;
                }
            }
        }
        if (arrayList2.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = ShortcutInfoCompatSaverImpl.getInstance(applicationContext);
        try {
            List<u1b> b = shortcutInfoCompatSaverImpl.b();
            if (b == null || b.isEmpty()) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList3 = new ArrayList();
            for (u1b u1bVar : b) {
                int size2 = arrayList2.size();
                int i3 = 0;
                while (true) {
                    if (i3 < size2) {
                        Object obj2 = arrayList2.get(i3);
                        i3++;
                        hwa hwaVar2 = (hwa) obj2;
                        if (u1bVar.j.containsAll(Arrays.asList(hwaVar2.c))) {
                            arrayList3.add(new ml2(u1bVar, new ComponentName(applicationContext.getPackageName(), hwaVar2.b)));
                            break;
                        }
                    }
                }
            }
            if (arrayList3.isEmpty()) {
                return new ArrayList();
            }
            Collections.sort(arrayList3);
            ArrayList arrayList4 = new ArrayList();
            int i4 = ((ml2) arrayList3.get(0)).a.m;
            int size3 = arrayList3.size();
            float f = 1.0f;
            int i5 = i4;
            int i6 = 0;
            while (i6 < size3) {
                int i7 = i6 + 1;
                ml2 ml2Var = (ml2) arrayList3.get(i6);
                u1b u1bVar2 = ml2Var.a;
                try {
                    iconCompat = shortcutInfoCompatSaverImpl.g(u1bVar2.b);
                } catch (Exception e) {
                    Log.e("ChooserServiceCompat", "Failed to retrieve shortcut icon: ", e);
                    iconCompat = null;
                }
                Bundle bundle = new Bundle();
                bundle.putString("android.intent.extra.shortcut.ID", u1bVar2.b);
                int i8 = u1bVar2.m;
                if (i5 != i8) {
                    f -= 0.01f;
                    i5 = i8;
                }
                float f2 = f;
                arrayList4.add(new ChooserTarget(u1bVar2.e, iconCompat != null ? svg.a(iconCompat, null) : null, f2, ml2Var.b, bundle));
                i6 = i7;
                f = f2;
            }
            return arrayList4;
        } catch (Exception e2) {
            Log.e("ChooserServiceCompat", "Failed to retrieve shortcuts: ", e2);
            return Collections.EMPTY_LIST;
        }
    }
}
