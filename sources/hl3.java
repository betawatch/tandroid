// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class hl3 extends zx5 {
    public rc9 e;
    public boolean f;
    public boolean g;
    public final il3 h;
    public final /* synthetic */ jl3 i;

    public hl3(jl3 jl3Var, il3 il3Var) {
        this.i = jl3Var;
        this.h = il3Var;
    }

    @Override // zx5
    public final int b(int i, int i2) {
        if (this.g) {
            return 0;
        }
        return super.b(i, i2);
    }

    @Override // zx5
    public final long d(RecyclerView recyclerView, int i, float f, float f2) {
        jl3 jl3Var;
        hh3 hh3Var;
        if (i == 4) {
            return 200L;
        }
        if (i == 8 && (hh3Var = (jl3Var = this.i).c1) != null) {
            pm.i3(new fe(hh3Var, (byte) 1), this.h.y.e);
            jl3Var.c1 = null;
        }
        return super.d(recyclerView, i, f, f2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0141, code lost:
    
        if (oia.m(r14) == 4) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x00e5, code lost:
    
        if (oia.m(r14) != 2) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00be, code lost:
    
        if (oia.m(r8) != 5) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00f9, code lost:
    
        if (r14 == 1) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001d, code lost:
    
        if (((org.telegram.ui.ActionBar.ActionBarLayout) r2).w() == false) goto L8;
     */
    @Override // zx5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int f(RecyclerView recyclerView, rc9 rc9Var) {
        fo5 fo5Var;
        a aVar;
        int i;
        boolean z;
        int i2;
        qub qubVar;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        fo5 fo5Var2;
        il3 il3Var = this.h;
        if (!il3Var.y.k()) {
            jl3 jl3Var = this.i;
            fo5Var = ((e) jl3Var).parentLayout;
            if (fo5Var != null) {
                fo5Var2 = ((e) jl3Var).parentLayout;
            }
            if (!jl3Var.K3.c() && jl3Var.d3 == 0) {
                if (this.f && this.g) {
                    View view = rc9Var.a;
                    if (view instanceof hh3) {
                        ((hh3) view).w = true;
                    }
                    this.f = false;
                    return 0;
                }
                if (!jl3Var.q2 && il3Var.a() && jl3Var.b1 == null) {
                    View view2 = rc9Var.a;
                    if (view2 instanceof hh3) {
                        hh3 hh3Var = (hh3) view2;
                        long dialogId = hh3Var.getDialogId();
                        aVar = ((e) jl3Var).actionBar;
                        if (aVar.E(null)) {
                            qub qubVar2 = (qub) jl3Var.getMessagesController().W.f(dialogId);
                            if (jl3Var.d1 && qubVar2 != null && jl3Var.P3(qubVar2) && !nth.C(dialogId) && !jl3Var.S3(il3Var)) {
                                hh3 hh3Var2 = (hh3) rc9Var.a;
                                jl3Var.c1 = hh3Var2;
                                bwe.h(ave.X5, jl3Var.getResourceProvider(), hh3Var2);
                                this.g = false;
                                return zx5.m(3, 0);
                            }
                        } else {
                            int i9 = jl3Var.W0;
                            try {
                                i9 = il3Var.d.h;
                            } catch (Exception unused) {
                            }
                            yk3 yk3Var = jl3Var.D0;
                            if (yk3Var != null && yk3Var.getVisibility() == 0) {
                                i8 = ((e) jl3Var).currentAccount;
                            }
                            if (jl3Var.h1) {
                                if (dialogId == jl3Var.getUserConfig().n || dialogId == 777000 || i9 == 7 || i9 == 8) {
                                    i = ((e) jl3Var).currentAccount;
                                }
                                if (jl3Var.getMessagesController().K2(dialogId, false)) {
                                    int i10 = jl3Var.getMessagesController().y2;
                                    int i11 = gg7.A5;
                                }
                                if (jl3Var.b3 == 0) {
                                    i3 = ((e) jl3Var).currentAccount;
                                    if (dialogId >= 0 || !gd2.Y(gg7.w1(i3).O0(Long.valueOf(-dialogId)))) {
                                        i4 = ((e) jl3Var).currentAccount;
                                        if (oia.m(i4) != 3) {
                                            i5 = ((e) jl3Var).currentAccount;
                                            if (oia.m(i5) != 1) {
                                                i6 = ((e) jl3Var).currentAccount;
                                                if (oia.m(i6) != 0) {
                                                    i7 = ((e) jl3Var).currentAccount;
                                                }
                                            }
                                        }
                                    }
                                    if (!jl3Var.K3.c()) {
                                        z = true;
                                        i2 = ((e) jl3Var).currentAccount;
                                        if (oia.m(i2) == 1 && (qubVar = (qub) jl3Var.getMessagesController().W.f(dialogId)) != null && jl3Var.P4(il3Var, qubVar) && jl3Var.getMessagesController().w2(qubVar)) {
                                            z = false;
                                        }
                                        this.g = false;
                                        this.f = !(z || nth.C(hh3Var.getDialogId())) || (oia.m1 && nth.C(hh3Var.getDialogId()));
                                        hh3Var.setSliding(true);
                                        return zx5.m(0, 4);
                                    }
                                }
                                z = false;
                                i2 = ((e) jl3Var).currentAccount;
                                if (oia.m(i2) == 1) {
                                    z = false;
                                }
                                this.g = false;
                                this.f = !(z || nth.C(hh3Var.getDialogId())) || (oia.m1 && nth.C(hh3Var.getDialogId()));
                                hh3Var.setSliding(true);
                                return zx5.m(0, 4);
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }

    @Override // zx5
    public final float g(float f) {
        return 3500.0f;
    }

    @Override // zx5
    public final float h() {
        return 0.45f;
    }

    @Override // zx5
    public final float i(float f) {
        return Float.MAX_VALUE;
    }

    @Override // zx5
    public final boolean o(RecyclerView recyclerView, rc9 rc9Var, rc9 rc9Var2) {
        jl3 jl3Var = this.i;
        ArrayList arrayList = jl3Var.f1;
        View view = rc9Var2.a;
        if (view instanceof hh3) {
            long dialogId = ((hh3) view).getDialogId();
            qub qubVar = (qub) jl3Var.getMessagesController().W.f(dialogId);
            if (qubVar != null && jl3Var.P3(qubVar) && !nth.C(dialogId)) {
                int b = rc9Var.b();
                int b2 = rc9Var2.b();
                il3 il3Var = this.h;
                if (il3Var.a.getItemAnimator() == null) {
                    il3Var.a.setItemAnimator(il3Var.y);
                }
                rj3 rj3Var = il3Var.d;
                jl3 jl3Var2 = rj3Var.V;
                int i = rj3Var.J;
                ArrayList v3 = jl3Var2.v3(i, rj3Var.h, rj3Var.r, false);
                int H = rj3Var.H(b);
                int H2 = rj3Var.H(b2);
                qub qubVar2 = (qub) v3.get(H);
                qub qubVar3 = (qub) v3.get(H2);
                int i2 = rj3Var.h;
                if (i2 == 7 || i2 == 8) {
                    LongSparseIntArray longSparseIntArray = gg7.w1(i).Q[rj3Var.h == 8 ? (char) 1 : (char) 0].j;
                    int i3 = longSparseIntArray.get(qubVar2.id);
                    longSparseIntArray.put(qubVar2.id, longSparseIntArray.get(qubVar3.id));
                    longSparseIntArray.put(qubVar3.id, i3);
                } else {
                    int i4 = qubVar2.pinnedNum;
                    qubVar2.pinnedNum = qubVar3.pinnedNum;
                    qubVar3.pinnedNum = i4;
                }
                Collections.swap(v3, H, H2);
                rj3Var.S(null);
                int i5 = jl3Var.i0[0].s;
                if (i5 != 7 && i5 != 8) {
                    jl3Var.e1 = true;
                    return true;
                }
                mf7 mf7Var = jl3Var.getMessagesController().Q[jl3Var.i0[0].s == 8 ? (char) 1 : (char) 0];
                if (arrayList.contains(mf7Var)) {
                    return true;
                }
                arrayList.add(mf7Var);
                return true;
            }
        }
        return false;
    }

    @Override // zx5
    public final void q(rc9 rc9Var, int i) {
        if (rc9Var != null) {
            this.h.a.j1(false);
        }
        this.e = rc9Var;
        if (rc9Var != null) {
            View view = rc9Var.a;
            if (view instanceof hh3) {
                ((hh3) view).w = false;
            }
        }
    }

    @Override // zx5
    public final void r(rc9 rc9Var) {
        int i;
        jl3 jl3Var = this.i;
        if (rc9Var == null) {
            jl3Var.b1 = null;
            return;
        }
        hh3 hh3Var = (hh3) rc9Var.a;
        long dialogId = hh3Var.getDialogId();
        boolean C = nth.C(dialogId);
        il3 il3Var = this.h;
        if (C) {
            fl3 fl3Var = il3Var.a;
            int i2 = fl3.F3;
            fl3Var.L1(false, hh3Var);
            return;
        }
        qub qubVar = (qub) jl3Var.getMessagesController().W.f(dialogId);
        if (qubVar == null) {
            return;
        }
        if (!jl3Var.getMessagesController().K2(dialogId, false) && jl3Var.b3 == 0) {
            i = ((e) jl3Var).currentAccount;
            if (oia.m(i) == 1) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Long.valueOf(dialogId));
                jl3Var.S2 = (qubVar.unread_count > 0 || qubVar.unread_mark) ? 1 : 0;
                jl3Var.S4(arrayList, 101, true, false, null);
                return;
            }
        }
        if (gd2.Y(jl3Var.getMessagesController().O0(Long.valueOf(-dialogId)))) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Long.valueOf(dialogId));
            jl3Var.S4(arrayList2, ws7.v1, true, false, null);
            return;
        }
        jl3Var.b1 = hh3Var;
        rq1 rq1Var = new rq1((Object) this, (Object) qubVar, il3Var.d.b(), rc9Var.b(), (byte) 4);
        jl3Var.c5(true, true);
        if (Utilities.b.nextInt(1000) != 1) {
            rq1Var.run();
            return;
        }
        w08 w08Var = jl3Var.a1;
        if (w08Var == null) {
            fl3 fl3Var2 = il3Var.a;
            w08Var = new w08();
            w08Var.a = new Paint(1);
            Paint paint = new Paint(1);
            w08Var.b = paint;
            w08Var.e = 0L;
            w08Var.f = new RectF();
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(pm.M(2.0f));
            w08Var.c = fl3Var2;
            jl3Var.a1 = w08Var;
        }
        w08Var.d = rq1Var;
        w08Var.h = 0.0f;
        w08Var.g = 0.0f;
        w08Var.e = System.currentTimeMillis();
        w08Var.c.invalidate();
    }
}
