// default package

import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class p7f extends WindowInsetsAnimation$Callback {
    public final f7f a;
    public List b;
    public ArrayList c;
    public final HashMap d;

    public p7f(f7f f7fVar) {
        super(0);
        this.d = new HashMap();
        this.a = f7fVar;
    }

    public final s7f a(WindowInsetsAnimation windowInsetsAnimation) {
        HashMap hashMap = this.d;
        s7f s7fVar = (s7f) hashMap.get(windowInsetsAnimation);
        if (s7fVar == null) {
            s7fVar = new s7f(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                s7fVar.a = new q7f(windowInsetsAnimation);
            }
            hashMap.put(windowInsetsAnimation, s7fVar);
        }
        return s7fVar;
    }

    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        this.a.b(a(windowInsetsAnimation));
        this.d.remove(windowInsetsAnimation);
    }

    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        this.a.c(a(windowInsetsAnimation));
    }

    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.c = arrayList2;
            this.b = DesugarCollections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation windowInsetsAnimation = (WindowInsetsAnimation) list.get(size);
            s7f a = a(windowInsetsAnimation);
            a.a.d(windowInsetsAnimation.getFraction());
            this.c.add(a);
        }
        h8f h = h8f.h(null, windowInsets);
        this.a.d(h, this.b);
        return h.g();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        y4b e = this.a.e(a(windowInsetsAnimation), new y4b(bounds));
        e.getClass();
        ii3.d();
        return ii3.a(((r26) e.b).d(), ((r26) e.c).d());
    }
}
