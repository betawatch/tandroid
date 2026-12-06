// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.ViewParent;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ui1 extends FrameLayout implements kvb {
    public final nvb a;
    public final iwb b;
    public final l96 c;
    public final int d;
    public int e;

    public ui1(int i, nvb nvbVar, Activity activity) {
        super(activity);
        this.d = i;
        this.a = nvbVar;
        iwb iwbVar = new iwb(activity, nvbVar, (byte) 1);
        this.b = iwbVar;
        iwbVar.setPadding(ul.M(6.0f), ul.M(5.0f), ul.M(6.0f), 0);
        iwbVar.setClipToPadding(false);
        iwbVar.setAdapter(new si1(this, activity, nvbVar, i));
        l96 l96Var = new l96();
        this.c = l96Var;
        l96Var.i1(0);
        iwbVar.setLayoutManager(l96Var);
        addView(iwbVar, n0f.c(-1.0f, -1));
    }

    public final void a(int i, boolean z) {
        hh7 hh7Var = qh7.s1(this.d).H3;
        int i2 = 0;
        if (hh7Var != null) {
            ArrayList arrayList = hh7Var.c;
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    break;
                }
                if (((gh7) arrayList.get(i3)).c == i) {
                    i2 = i3;
                    break;
                }
                i3++;
            }
        }
        if (i2 != this.e) {
            this.e = i2;
            if (!z) {
                this.c.g1(i2, (ul.q.x - ul.M(56.0f)) / 2);
            }
            ul.e0(this.b, new ua((byte) 1, this, z));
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

    @Override // kvb
    public final void updateColors() {
        ul.e0(this.b, new y0(this, qh7.s1(this.d).H3, (byte) 15));
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}
