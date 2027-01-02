// default package

import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class uag extends WindowInsetsAnimation$Callback {
    public final jag a;
    public List b;
    public ArrayList c;
    public final HashMap d;

    public uag(jag jagVar) {
        super(0);
        this.d = new HashMap();
        this.a = jagVar;
    }

    public final xag a(WindowInsetsAnimation windowInsetsAnimation) {
        HashMap hashMap = this.d;
        xag xagVar = (xag) hashMap.get(windowInsetsAnimation);
        if (xagVar == null) {
            xagVar = new xag(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                xagVar.a = new vag(windowInsetsAnimation);
            }
            hashMap.put(windowInsetsAnimation, xagVar);
        }
        return xagVar;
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
            xag a = a(windowInsetsAnimation);
            a.a.d(windowInsetsAnimation.getFraction());
            this.c.add(a);
        }
        mbg h = mbg.h(null, windowInsets);
        this.a.d(h, this.b);
        return h.g();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        lq8 e = this.a.e(a(windowInsetsAnimation), new lq8(bounds));
        e.getClass();
        uc3.d();
        return uc3.a(((wr5) e.b).d(), ((wr5) e.c).d());
    }
}
