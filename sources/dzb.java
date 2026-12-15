// default package

import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.IdentityHashMap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class dzb implements fw2 {
    public final IdentityHashMap a = new IdentityHashMap();
    public boolean b;
    public boolean c;
    public HashSet d;
    public boolean e;

    public final void a() {
        this.a.clear();
        this.d = null;
        this.e = false;
    }

    @Override // fw2
    public final void accept(Object obj) {
        b((View) obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(View view) {
        wg9 recycledViewPool;
        if (view == 0 || this.a.put(view, Boolean.TRUE) != null) {
            return;
        }
        int i = 0;
        if (this.c) {
            HashSet hashSet = this.d;
            if (view instanceof vxb) {
                ((vxb) view).addColorKeys(hashSet);
            }
            zyb o = ezb.o(view, false);
            if (o != null) {
                for (int i2 = 0; i2 < 6; i2++) {
                    yyb yybVar = o.a[i2];
                    if (yybVar != null) {
                        ezb.f(yybVar, hashSet);
                    }
                }
                if (o.b != null) {
                    for (int i3 = 0; i3 < o.b.size(); i3++) {
                        ezb.f((yyb) o.b.get(i3), hashSet);
                    }
                }
                if (o.c != null) {
                    for (int i4 = 0; i4 < o.c.size(); i4++) {
                        ezb.f((yyb) o.c.get(i4), hashSet);
                    }
                }
                yyb yybVar2 = o.e;
                if (yybVar2 != null) {
                    ezb.f(yybVar2, hashSet);
                }
                yyb yybVar3 = o.f;
                if (yybVar3 != null) {
                    ezb.f(yybVar3, hashSet);
                }
            }
        } else {
            if (view instanceof vxb) {
                try {
                    ((vxb) view).updateColors();
                } catch (Exception e) {
                    bg4.g(e, true);
                }
            }
            try {
                ezb.a0(view);
            } catch (Exception e2) {
                bg4.g(e2, true);
            }
            Drawable background = view.getBackground();
            if (background instanceof vxb) {
                try {
                    ((vxb) background).updateColors();
                } catch (Exception e3) {
                    bg4.g(e3, true);
                }
                background.invalidateSelf();
            }
            Drawable foreground = view.getForeground();
            if (foreground instanceof vxb) {
                try {
                    ((vxb) foreground).updateColors();
                } catch (Exception e4) {
                    bg4.g(e4, true);
                }
                foreground.invalidateSelf();
            }
            view.invalidate();
        }
        if (!(view instanceof RecyclerView)) {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                while (i < viewGroup.getChildCount()) {
                    b(viewGroup.getChildAt(i));
                    i++;
                }
                return;
            }
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        boolean z = this.b;
        for (int i5 = 0; i5 < recyclerView.getChildCount(); i5++) {
            b(recyclerView.getChildAt(i5));
        }
        for (int i6 = 0; i6 < recyclerView.getHiddenChildCount(); i6++) {
            b(recyclerView.Y(i6));
        }
        for (int i7 = 0; i7 < recyclerView.getAttachedScrapChildCount(); i7++) {
            b(recyclerView.Q(i7));
        }
        for (int i8 = 0; i8 < recyclerView.getCachedChildCount(); i8++) {
            b(recyclerView.R(i8));
        }
        if (!z || (recycledViewPool = recyclerView.getRecycledViewPool()) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        SparseArray sparseArray = recycledViewPool.a;
        for (int i9 = 0; i9 < sparseArray.size(); i9++) {
            ArrayList arrayList2 = ((vg9) sparseArray.valueAt(i9)).a;
            for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                arrayList.add(((eh9) arrayList2.get(i10)).a);
            }
        }
        while (i < arrayList.size()) {
            b((View) arrayList.get(i));
            i++;
        }
    }
}
