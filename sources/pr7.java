// default package

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class pr7 {
    public final IconCompat a;
    public final CharSequence b;
    public final PendingIntent c;
    public boolean d;
    public final Bundle e;
    public ArrayList f;
    public byte g;
    public boolean h;

    public pr7(int i, PendingIntent pendingIntent, String str) {
        IconCompat e = i == 0 ? null : IconCompat.e(null, "", i);
        Bundle bundle = new Bundle();
        this.d = true;
        this.h = true;
        this.a = e;
        this.b = bs7.c(str);
        this.c = pendingIntent;
        this.e = bundle;
        this.f = null;
        this.d = true;
        this.g = (byte) 0;
        this.h = true;
    }

    public final void a(ne9 ne9Var) {
        ArrayList arrayList = this.f;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f = arrayList;
        }
        arrayList.add(ne9Var);
    }

    public final qr7 b() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.f;
        if (arrayList3 != null) {
            int size = arrayList3.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList3.get(i);
                i++;
                ne9 ne9Var = (ne9) obj;
                ne9Var.getClass();
                arrayList2.add(ne9Var);
            }
        }
        if (!arrayList.isEmpty()) {
        }
        return new qr7(this.a, this.b, this.c, this.e, arrayList2.isEmpty() ? null : (ne9[]) arrayList2.toArray(new ne9[arrayList2.size()]), this.d, this.g, this.h);
    }
}
