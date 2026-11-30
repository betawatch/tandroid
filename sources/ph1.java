// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.ViewParent;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ph1 extends FrameLayout implements hqb {
    public final kqb a;
    public final frb b;
    public final a66 c;
    public final int d;
    public int e;

    public ph1(int i, kqb kqbVar, Activity activity) {
        super(activity);
        this.d = i;
        this.a = kqbVar;
        frb frbVar = new frb(activity, kqbVar, (byte) 1);
        this.b = frbVar;
        frbVar.setPadding(gl.M(6.0f), gl.M(5.0f), gl.M(6.0f), 0);
        frbVar.setClipToPadding(false);
        frbVar.setAdapter(new nh1(this, activity, kqbVar, i));
        a66 a66Var = new a66();
        this.c = a66Var;
        a66Var.i1(0);
        frbVar.setLayoutManager(a66Var);
        addView(frbVar, que.c(-1.0f, -1));
    }

    public final void a(int i, boolean z) {
        td7 td7Var = ce7.s1(this.d).F3;
        int i2 = 0;
        if (td7Var != null) {
            ArrayList arrayList = td7Var.c;
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    break;
                }
                if (((sd7) arrayList.get(i3)).c == i) {
                    i2 = i3;
                    break;
                }
                i3++;
            }
        }
        if (i2 != this.e) {
            this.e = i2;
            if (!z) {
                this.c.g1(i2, (gl.q.x - gl.M(56.0f)) / 2);
            }
            gl.e0(this.b, new ra((byte) 1, this, z));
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

    @Override // hqb
    public final void updateColors() {
        gl.e0(this.b, new y0(this, ce7.s1(this.d).F3, (byte) 15));
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
