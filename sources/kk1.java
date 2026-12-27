// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.ViewParent;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class kk1 extends FrameLayout implements ypd {
    public final bqd a;
    public final vqd b;
    public final vh6 c;
    public final int d;
    public int e;

    public kk1(int i, bqd bqdVar, Activity activity) {
        super(activity);
        this.d = i;
        this.a = bqdVar;
        vqd vqdVar = new vqd(activity, bqdVar, (byte) 1);
        this.b = vqdVar;
        vqdVar.setPadding(an.M(6.0f), an.M(5.0f), an.M(6.0f), 0);
        vqdVar.setClipToPadding(false);
        vqdVar.setAdapter(new ik1(this, activity, bqdVar, i));
        vh6 vh6Var = new vh6();
        this.c = vh6Var;
        vh6Var.i1(0);
        vqdVar.setLayoutManager(vh6Var);
        addView(vqdVar, hyg.c(-1.0f, -1));
    }

    public final void a(int i, boolean z) {
        np7 np7Var = wp7.w1(this.d).K3;
        int i2 = 0;
        if (np7Var != null) {
            ArrayList arrayList = np7Var.c;
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    break;
                }
                if (((mp7) arrayList.get(i3)).c == i) {
                    i2 = i3;
                    break;
                }
                i3++;
            }
        }
        if (i2 != this.e) {
            this.e = i2;
            if (!z) {
                this.c.g1(i2, (an.q.x - an.M(56.0f)) / 2);
            }
            an.e0(this.b, new va((byte) 1, this, z));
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

    @Override // ypd
    public final void updateColors() {
        an.e0(this.b, new x0(this, wp7.w1(this.d).K3, (byte) 17));
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
