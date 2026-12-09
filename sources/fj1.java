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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class fj1 extends FrameLayout implements fwb {
    public final int a;
    public final iwb b;
    public final ArrayList c;
    public final dxb d;
    public final bo4 e;
    public boolean f;
    public final dj1 h;
    public boolean n;
    public glc r;
    public String s;
    public TLRPC.WallPaper w;
    public final HashMap x;
    public final HashMap y;

    public fj1(int i, iwb iwbVar, Activity activity) {
        super(activity);
        this.c = new ArrayList();
        this.x = new HashMap();
        this.y = new HashMap();
        this.a = i;
        this.b = iwbVar;
        bo4 bo4Var = new bo4(getContext(), iwbVar);
        this.e = bo4Var;
        bo4Var.setViewType(14);
        bo4Var.setVisibility(0);
        addView(bo4Var, k1f.d(-1, 104.0f, 8388611, 16.0f, 13.0f, 16.0f, 6.0f));
        dxb dxbVar = new dxb(activity, iwbVar, (byte) 2);
        this.d = dxbVar;
        dxbVar.setClipToPadding(false);
        dxbVar.setPadding(bm.M(16.0f), bm.M(13.0f), bm.M(16.0f), bm.M(6.0f));
        getContext();
        ra6 ra6Var = new ra6();
        ra6Var.i1(0);
        dxbVar.setLayoutManager(ra6Var);
        dxbVar.setAlpha(0.0f);
        dj1 dj1Var = new dj1(this, i, iwbVar);
        this.h = dj1Var;
        dxbVar.setAdapter(dj1Var);
        addView(dxbVar, k1f.c(130.0f, -1));
        dxbVar.setOnItemClickListener(new u(this, (byte) 8));
        zg2 e = zg2.e(i);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        e.o(new ej1(this, i), true);
        if (this.n) {
            bm.W3(bo4Var, false, 1.0f, true, false);
        } else {
            bm.W3(bo4Var, true, 1.0f, true, false);
        }
    }

    public final void a(String str, boolean z) {
        ArrayList arrayList;
        int S;
        this.s = str;
        int i = -1;
        int i2 = 0;
        while (true) {
            arrayList = this.c;
            boolean z2 = true;
            if (i2 >= arrayList.size()) {
                break;
            }
            mg2 mg2Var = (mg2) arrayList.get(i2);
            if (!TextUtils.equals(this.s, mg2Var.a()) && (!TextUtils.isEmpty(str) || !mg2Var.a.a)) {
                z2 = false;
            }
            mg2Var.d = z2;
            if (z2) {
                i = i2;
            }
            i2++;
        }
        dxb dxbVar = this.d;
        if (i >= 0 && !z && (dxbVar.getLayoutManager() instanceof ra6)) {
            ((ra6) dxbVar.getLayoutManager()).g1(i, (bm.q.x - bm.M(83.0f)) / 2);
        }
        for (int i3 = 0; i3 < dxbVar.getChildCount(); i3++) {
            View childAt = dxbVar.getChildAt(i3);
            if ((childAt instanceof ozb) && (S = RecyclerView.S(childAt)) >= 0 && S < arrayList.size()) {
                ((ozb) childAt).h(((mg2) arrayList.get(S)).d, true);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    public void setGalleryWallpaper(TLRPC.WallPaper wallPaper) {
        this.w = wallPaper;
        bm.e0(this.d, new bj1(this, (byte) 1));
        if (this.w != null) {
            ArrayList arrayList = this.c;
            if ((arrayList.isEmpty() || ((mg2) arrayList.get(0)).a.a) && this.f) {
                arrayList.add(0, new mg2(r14.a(this.a)));
                this.h.f();
            }
        }
    }

    public void setOnEmoticonSelected(glc glcVar) {
        this.r = glcVar;
    }

    public void setWithRemovedStub(boolean z) {
        this.f = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // fwb
    public final void updateColors() {
        dj1 dj1Var;
        iwb iwbVar = this.b;
        ?? b = iwbVar != null ? iwbVar.b() : nwb.I.o();
        byte b2 = 0;
        int i = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.c;
            if (i >= arrayList.size()) {
                break;
            }
            mg2 mg2Var = (mg2) arrayList.get(i);
            if (mg2Var.c != b) {
                mg2Var.c = b;
                z = true;
            }
            i++;
        }
        dxb dxbVar = this.d;
        if (dxbVar != null) {
            bm.e0(dxbVar, new bj1(this, b2));
            if (!z || (dj1Var = this.h) == null) {
                return;
            }
            dj1Var.f();
        }
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
