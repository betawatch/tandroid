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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ii1 extends FrameLayout implements vsb {
    public final int a;
    public final ysb b;
    public final ArrayList c;
    public final stb d;
    public final sm4 e;
    public boolean f;
    public final gi1 h;
    public boolean n;
    public shc r;
    public String s;
    public TLRPC.WallPaper w;
    public final HashMap x;
    public final HashMap y;

    public ii1(int i, ysb ysbVar, Activity activity) {
        super(activity);
        this.c = new ArrayList();
        this.x = new HashMap();
        this.y = new HashMap();
        this.a = i;
        this.b = ysbVar;
        sm4 sm4Var = new sm4(getContext(), ysbVar);
        this.e = sm4Var;
        sm4Var.setViewType(14);
        sm4Var.setVisibility(0);
        addView(sm4Var, uxe.d(-1, 104.0f, 8388611, 16.0f, 13.0f, 16.0f, 6.0f));
        stb stbVar = new stb(activity, ysbVar, (byte) 2);
        this.d = stbVar;
        stbVar.setClipToPadding(false);
        stbVar.setPadding(gl.M(16.0f), gl.M(13.0f), gl.M(16.0f), gl.M(6.0f));
        getContext();
        b86 b86Var = new b86();
        b86Var.i1(0);
        stbVar.setLayoutManager(b86Var);
        stbVar.setAlpha(0.0f);
        gi1 gi1Var = new gi1(this, i, ysbVar);
        this.h = gi1Var;
        stbVar.setAdapter(gi1Var);
        addView(stbVar, uxe.c(130.0f, -1));
        stbVar.setOnItemClickListener(new u(this, (byte) 8));
        dg2 e = dg2.e(i);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        e.o(new hi1(this, i), true);
        if (this.n) {
            gl.U3(sm4Var, false, 1.0f, true, false);
        } else {
            gl.U3(sm4Var, true, 1.0f, true, false);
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
            qf2 qf2Var = (qf2) arrayList.get(i2);
            if (!TextUtils.equals(this.s, qf2Var.a()) && (!TextUtils.isEmpty(str) || !qf2Var.a.a)) {
                z2 = false;
            }
            qf2Var.d = z2;
            if (z2) {
                i = i2;
            }
            i2++;
        }
        stb stbVar = this.d;
        if (i >= 0 && !z && (stbVar.getLayoutManager() instanceof b86)) {
            ((b86) stbVar.getLayoutManager()).g1(i, (gl.q.x - gl.M(83.0f)) / 2);
        }
        for (int i3 = 0; i3 < stbVar.getChildCount(); i3++) {
            View childAt = stbVar.getChildAt(i3);
            if ((childAt instanceof cwb) && (S = RecyclerView.S(childAt)) >= 0 && S < arrayList.size()) {
                ((cwb) childAt).h(((qf2) arrayList.get(S)).d, true);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    public void setGalleryWallpaper(TLRPC.WallPaper wallPaper) {
        this.w = wallPaper;
        gl.e0(this.d, new ei1(this, (byte) 1));
        if (this.w != null) {
            ArrayList arrayList = this.c;
            if ((arrayList.isEmpty() || ((qf2) arrayList.get(0)).a.a) && this.f) {
                arrayList.add(0, new qf2(n04.a(this.a)));
                this.h.f();
            }
        }
    }

    public void setOnEmoticonSelected(shc shcVar) {
        this.r = shcVar;
    }

    public void setWithRemovedStub(boolean z) {
        this.f = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // vsb
    public final void updateColors() {
        gi1 gi1Var;
        ysb ysbVar = this.b;
        ?? b = ysbVar != null ? ysbVar.b() : ctb.I.o();
        byte b2 = 0;
        int i = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.c;
            if (i >= arrayList.size()) {
                break;
            }
            qf2 qf2Var = (qf2) arrayList.get(i);
            if (qf2Var.c != b) {
                qf2Var.c = b;
                z = true;
            }
            i++;
        }
        stb stbVar = this.d;
        if (stbVar != null) {
            gl.e0(stbVar, new ei1(this, b2));
            if (!z || (gi1Var = this.h) == null) {
                return;
            }
            gi1Var.f();
        }
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
