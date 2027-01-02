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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ki1 extends FrameLayout implements xue {
    public final int a;
    public final ave b;
    public final ArrayList c;
    public final tve d;
    public final fl4 e;
    public boolean f;
    public final ji1 h;
    public boolean n;
    public xjf r;
    public String s;
    public mbd w;
    public final HashMap x;
    public final HashMap y;

    public ki1(int i, ave aveVar, Activity activity) {
        super(activity);
        this.c = new ArrayList();
        this.x = new HashMap();
        this.y = new HashMap();
        this.a = i;
        this.b = aveVar;
        fl4 fl4Var = new fl4(getContext(), aveVar);
        this.e = fl4Var;
        fl4Var.setViewType(14);
        fl4Var.setVisibility(0);
        addView(fl4Var, f2i.d(-1, 104.0f, 8388611, 16.0f, 13.0f, 16.0f, 6.0f));
        tve tveVar = new tve(activity, aveVar, (byte) 2);
        this.d = tveVar;
        tveVar.setClipToPadding(false);
        tveVar.setPadding(pm.M(16.0f), pm.M(13.0f), pm.M(16.0f), pm.M(6.0f));
        getContext();
        h66 h66Var = new h66();
        h66Var.i1(0);
        tveVar.setLayoutManager(h66Var);
        tveVar.setAlpha(0.0f);
        ji1 ji1Var = new ji1(this, i, aveVar);
        this.h = ji1Var;
        tveVar.setAdapter(ji1Var);
        addView(tveVar, f2i.c(130.0f, -1));
        tveVar.setOnItemClickListener(new t(this, (byte) 9));
        le2 e = le2.e(i);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        e.o(new pe(this, i, (byte) 4), true);
        if (this.n) {
            pm.Y3(fl4Var, false, 1.0f, true, false);
        } else {
            pm.Y3(fl4Var, true, 1.0f, true, false);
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
            ae2 ae2Var = (ae2) arrayList.get(i2);
            if (!TextUtils.equals(this.s, ae2Var.a()) && (!TextUtils.isEmpty(str) || !ae2Var.a.a)) {
                z2 = false;
            }
            ae2Var.d = z2;
            if (z2) {
                i = i2;
            }
            i2++;
        }
        tve tveVar = this.d;
        if (i >= 0 && !z && (tveVar.getLayoutManager() instanceof h66)) {
            ((h66) tveVar.getLayoutManager()).g1(i, (pm.q.x - pm.M(83.0f)) / 2);
        }
        for (int i3 = 0; i3 < tveVar.getChildCount(); i3++) {
            View childAt = tveVar.getChildAt(i3);
            if ((childAt instanceof zxe) && (U = RecyclerView.U(childAt)) >= 0 && U < arrayList.size()) {
                ((zxe) childAt).h(((ae2) arrayList.get(U)).d, true);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    public void setGalleryWallpaper(mbd mbdVar) {
        this.w = mbdVar;
        pm.e0(this.d, new hi1(this, (byte) 1));
        if (this.w != null) {
            ArrayList arrayList = this.c;
            if ((arrayList.isEmpty() || ((ae2) arrayList.get(0)).a.a) && this.f) {
                arrayList.add(0, new ae2(oz3.a(this.a)));
                this.h.f();
            }
        }
    }

    public void setOnEmoticonSelected(xjf xjfVar) {
        this.r = xjfVar;
    }

    public void setWithRemovedStub(boolean z) {
        this.f = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // xue
    public final void updateColors() {
        ji1 ji1Var;
        ave aveVar = this.b;
        ?? a = aveVar != null ? aveVar.a() : eve.I.o();
        int i = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.c;
            if (i >= arrayList.size()) {
                break;
            }
            ae2 ae2Var = (ae2) arrayList.get(i);
            if (ae2Var.c != a) {
                ae2Var.c = a;
                z = true;
            }
            i++;
        }
        tve tveVar = this.d;
        if (tveVar != null) {
            pm.e0(tveVar, new hi1(this, (byte) 0));
            if (!z || (ji1Var = this.h) == null) {
                return;
            }
            ji1Var.f();
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
