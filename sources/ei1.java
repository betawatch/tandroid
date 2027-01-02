// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.ViewParent;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ei1 extends FrameLayout implements xue {
    public final ave a;
    public final tve b;
    public final h66 c;
    public final int d;
    public int e;

    public ei1(int i, ave aveVar, Activity activity) {
        super(activity);
        this.d = i;
        this.a = aveVar;
        tve tveVar = new tve(activity, aveVar, (byte) 1);
        this.b = tveVar;
        tveVar.setPadding(pm.M(6.0f), pm.M(5.0f), pm.M(6.0f), 0);
        tveVar.setClipToPadding(false);
        tveVar.setAdapter(new ci1(this, activity, aveVar, i));
        h66 h66Var = new h66();
        this.c = h66Var;
        h66Var.i1(0);
        tveVar.setLayoutManager(h66Var);
        addView(tveVar, f2i.c(-1.0f, -1));
    }

    public final void a(int i, boolean z) {
        vz0 vz0Var = rd7.w1(this.d).K3;
        int i2 = 0;
        if (vz0Var != null) {
            ArrayList arrayList = (ArrayList) vz0Var.d;
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    break;
                }
                if (((hd7) arrayList.get(i3)).c == i) {
                    i2 = i3;
                    break;
                }
                i3++;
            }
        }
        if (i2 != this.e) {
            this.e = i2;
            if (!z) {
                this.c.g1(i2, (pm.q.x - pm.M(56.0f)) / 2);
            }
            pm.e0(this.b, new va(this, z, (byte) 1));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (getParent() != null) {
            ViewParent parent = getParent();
            boolean z = true;
            if (!canScrollHorizontally(-1) && !canScrollHorizontally(1)) {
                z = false;
            }
            parent.requestDisallowInterceptTouchEvent(z);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // xue
    public final void updateColors() {
        pm.e0(this.b, new x0(this, rd7.w1(this.d).K3, (byte) 17));
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
