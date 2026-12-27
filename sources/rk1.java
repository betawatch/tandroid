// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class rk1 extends FrameLayout implements ypd {
    public final int a;
    public final bqd b;
    public final ArrayList c;
    public final vqd d;
    public final ht4 e;
    public boolean f;
    public final pk1 h;
    public boolean n;
    public ege r;
    public String s;
    public TLRPC.WallPaper w;
    public final HashMap x;
    public final HashMap y;

    public rk1(int i, bqd bqdVar, Activity activity) {
        super(activity);
        this.c = new ArrayList();
        this.x = new HashMap();
        this.y = new HashMap();
        this.a = i;
        this.b = bqdVar;
        ht4 ht4Var = new ht4(getContext(), bqdVar);
        this.e = ht4Var;
        ht4Var.setViewType(14);
        ht4Var.setVisibility(0);
        addView(ht4Var, hyg.d(-1, 104.0f, 8388611, 16.0f, 13.0f, 16.0f, 6.0f));
        vqd vqdVar = new vqd(activity, bqdVar, (byte) 2);
        this.d = vqdVar;
        vqdVar.setClipToPadding(false);
        vqdVar.setPadding(an.M(16.0f), an.M(13.0f), an.M(16.0f), an.M(6.0f));
        getContext();
        vh6 vh6Var = new vh6();
        vh6Var.i1(0);
        vqdVar.setLayoutManager(vh6Var);
        vqdVar.setAlpha(0.0f);
        pk1 pk1Var = new pk1(this, i, bqdVar);
        this.h = pk1Var;
        vqdVar.setAdapter(pk1Var);
        addView(vqdVar, hyg.c(130.0f, -1));
        vqdVar.setOnItemClickListener(new t(this, (byte) 9));
        ej2 e = ej2.e(i);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        e.o(new qk1(this, i), true);
        if (this.n) {
            an.Y3(ht4Var, false, 1.0f, true, false);
        } else {
            an.Y3(ht4Var, true, 1.0f, true, false);
        }
    }

    public final void a(String str, boolean z) {
        ArrayList arrayList;
        int U;
        this.s = str;
        int i = -1;
        int i2 = 0;
        while (true) {
            arrayList = this.c;
            boolean z2 = true;
            if (i2 >= arrayList.size()) {
                break;
            }
            ri2 ri2Var = (ri2) arrayList.get(i2);
            if (!TextUtils.equals(this.s, ri2Var.a()) && (!TextUtils.isEmpty(str) || !ri2Var.a.a)) {
                z2 = false;
            }
            ri2Var.d = z2;
            if (z2) {
                i = i2;
            }
            i2++;
        }
        vqd vqdVar = this.d;
        if (i >= 0 && !z && (vqdVar.getLayoutManager() instanceof vh6)) {
            ((vh6) vqdVar.getLayoutManager()).g1(i, (an.q.x - an.M(83.0f)) / 2);
        }
        for (int i3 = 0; i3 < vqdVar.getChildCount(); i3++) {
            View childAt = vqdVar.getChildAt(i3);
            if ((childAt instanceof mtd) && (U = RecyclerView.U(childAt)) >= 0 && U < arrayList.size()) {
                ((mtd) childAt).h(((ri2) arrayList.get(U)).d, true);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    public void setGalleryWallpaper(TLRPC.WallPaper wallPaper) {
        this.w = wallPaper;
        an.e0(this.d, new nk1(this, (byte) 1));
        if (this.w != null) {
            ArrayList arrayList = this.c;
            if ((arrayList.isEmpty() || ((ri2) arrayList.get(0)).a.a) && this.f) {
                arrayList.add(0, new ri2(a64.a(this.a)));
                this.h.f();
            }
        }
    }

    public void setOnEmoticonSelected(ege egeVar) {
        this.r = egeVar;
    }

    public void setWithRemovedStub(boolean z) {
        this.f = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // ypd
    public final void updateColors() {
        pk1 pk1Var;
        bqd bqdVar = this.b;
        ?? a = bqdVar != null ? bqdVar.a() : fqd.I.o();
        byte b = 0;
        int i = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.c;
            if (i >= arrayList.size()) {
                break;
            }
            ri2 ri2Var = (ri2) arrayList.get(i);
            if (ri2Var.c != a) {
                ri2Var.c = a;
                z = true;
            }
            i++;
        }
        vqd vqdVar = this.d;
        if (vqdVar != null) {
            an.e0(vqdVar, new nk1(this, b));
            if (!z || (pk1Var = this.h) == null) {
                return;
            }
            pk1Var.f();
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
