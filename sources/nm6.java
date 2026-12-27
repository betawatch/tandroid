// default package

import android.graphics.Typeface;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class nm6 {
    public int a;
    public long b;
    public int c;
    public long d;
    public int e;
    public ArrayList f;

    public final float a() {
        int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        int i = currentTime;
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            mm6 mm6Var = (mm6) obj;
            if (mm6Var.g > 0) {
                i = Math.min(i, mm6Var.d);
                i2 = Math.max(i2, es5.b(this.a, (int) mm6Var.g, 0) + mm6Var.d);
            }
        }
        Typeface typeface = an.a;
        return (currentTime - i2) / (i - i2);
    }

    public final int b() {
        int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            mm6 mm6Var = (mm6) obj;
            long j = mm6Var.g;
            if (j > 0 && currentTime - mm6Var.d <= es5.b(this.a, (int) j, 0)) {
                i += (int) mm6Var.g;
            }
        }
        this.d = Math.max(this.d, i);
        return i;
    }

    public final void c() {
        int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            mm6 mm6Var = (mm6) obj;
            if (mm6Var.g > 0) {
                currentTime = Math.min(currentTime, mm6Var.d);
            }
        }
        this.c = currentTime;
    }
}
