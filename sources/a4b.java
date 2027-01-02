// default package

import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public class a4b {
    public int A;
    public boolean D;
    public final boolean E;
    public float G;
    public u51 H;
    public ave J;
    public float K;
    public boolean L;
    public float M;
    public boolean N;
    public float O;
    public float P;
    public l3b Q;
    public View R;
    public int c;
    public i0d d;
    public boolean l;
    public boolean m;
    public byte n;
    public boolean o;
    public boolean p;
    public int q;
    public boolean r;
    public long s;
    public float t;
    public boolean v;
    public boolean w;
    public long x;
    public int y;
    public int z;
    public boolean a = true;
    public boolean b = true;
    public float e = 1.0f;
    public float f = 0.0f;
    public float g = 0.0f;
    public float h = 0.0f;
    public float i = 0.0f;
    public float j = 0.0f;
    public boolean k = true;
    public float u = 1.0f;
    public float B = 1.0f;
    public boolean C = false;
    public final RectF F = new RectF();
    public boolean I = false;

    public a4b(ave aveVar, boolean z) {
        this.E = z;
        this.J = aveVar;
    }

    public final boolean a(View view, MotionEvent motionEvent) {
        pqc pqcVar;
        pqc pqcVar2;
        w8d w8dVar;
        pqc pqcVar3;
        boolean z;
        pqc pqcVar4;
        this.R = view;
        o3b S1 = rd7.w1(yhf.w0).S1();
        boolean z2 = false;
        if (motionEvent.getAction() == 0) {
            if (this.F.contains(motionEvent.getX(), motionEvent.getY())) {
                long j = this.x;
                int i = yhf.w0;
                jlb jlbVar = null;
                if (j > 0) {
                    w8dVar = rd7.w1(i).b2(Long.valueOf(this.x));
                } else {
                    jlbVar = rd7.w1(i).O0(Long.valueOf(-this.x));
                    w8dVar = null;
                }
                if (c(jlbVar, w8dVar)) {
                    z = true;
                } else if (this.r) {
                    z = !S1.h.isEmpty();
                } else {
                    long j2 = this.x;
                    int i2 = yhf.w0;
                    if (j2 <= 0 ? rd7.w1(i2).S1().J(this.x) || (jlbVar != null && !jlbVar.stories_unavailable && (pqcVar3 = jlbVar.stories_max_id) != null && pqcVar3.max_id > 0) : rd7.w1(i2).S1().J(this.x) || (w8dVar != null && !w8dVar.stories_unavailable && (pqcVar4 = w8dVar.stories_max_id) != null && pqcVar4.max_id > 0)) {
                        z2 = true;
                    }
                    z = z2;
                }
                if (this.x != yhf.h(yhf.w0).n && z) {
                    u51 u51Var = this.H;
                    if (u51Var == null) {
                        this.H = new u51(view, 1.5f, 5.0f);
                    } else {
                        u51Var.a = view;
                    }
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    this.H.c(true);
                    this.N = true;
                    this.O = motionEvent.getX();
                    this.P = motionEvent.getY();
                    if (this.I) {
                        l3b l3bVar = this.Q;
                        if (l3bVar != null) {
                            pm.r(l3bVar);
                        }
                        l3b l3bVar2 = new l3b(this, view, (byte) 11);
                        this.Q = l3bVar2;
                        pm.i3(l3bVar2, ViewConfiguration.getLongPressTimeout());
                    }
                }
                return this.N;
            }
        }
        if (motionEvent.getAction() == 2 && this.N) {
            if (Math.abs(this.O - motionEvent.getX()) > pm.e || Math.abs(this.P - motionEvent.getY()) > pm.e) {
                u51 u51Var2 = this.H;
                if (u51Var2 != null) {
                    u51Var2.a = view;
                    u51Var2.c(false);
                }
                l3b l3bVar3 = this.Q;
                if (l3bVar3 != null) {
                    pm.r(l3bVar3);
                }
                view.getParent().requestDisallowInterceptTouchEvent(false);
                this.N = false;
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            u51 u51Var3 = this.H;
            if (u51Var3 != null) {
                u51Var3.a = view;
                u51Var3.c(false);
            }
            if (this.N && motionEvent.getAction() == 1 && !d(this.x)) {
                rd7 w1 = rd7.w1(yhf.w0);
                o3b S12 = w1.S1();
                if (this.r) {
                    f(0L);
                } else if (this.x != yhf.h(yhf.w0).e()) {
                    boolean J = S12.J(this.x);
                    long j3 = this.x;
                    if (J) {
                        f(j3);
                    } else if (j3 > 0) {
                        w8d b2 = w1.b2(Long.valueOf(j3));
                        if (b2 != null && !b2.stories_unavailable && (pqcVar2 = b2.stories_max_id) != null && pqcVar2.max_id > 0) {
                            new pe((byte) 21).D0(this.x, view, this);
                        }
                    } else {
                        jlb O0 = w1.O0(Long.valueOf(-j3));
                        if (O0 != null && !O0.stories_unavailable && (pqcVar = O0.stories_max_id) != null && pqcVar.max_id > 0) {
                            new pe((byte) 21).D0(this.x, view, this);
                        }
                    }
                }
            }
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).requestDisallowInterceptTouchEvent(false);
            }
            this.N = false;
            l3b l3bVar4 = this.Q;
            if (l3bVar4 != null) {
                pm.r(l3bVar4);
            }
        }
        return this.N;
    }

    public final float b() {
        u51 u51Var = this.H;
        if (u51Var == null) {
            return 1.0f;
        }
        return u51Var.a(0.08f);
    }

    public boolean c(jlb jlbVar, w8d w8dVar) {
        return false;
    }

    public boolean d(long j) {
        return false;
    }

    public void f(long j) {
        e R = LaunchActivity.R();
        if (R == null || this.R == null) {
            return;
        }
        R.getOrCreateStoryViewer().getClass();
        ViewParent parent = this.R.getParent();
        R.getOrCreateStoryViewer().H(R.getContext(), j, parent instanceof RecyclerView ? w3b.a((a89) parent) : null);
    }

    public final void g() {
        this.H = null;
        this.N = false;
    }

    public void e() {
    }
}
