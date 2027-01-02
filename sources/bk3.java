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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class bk3 extends xv5 {
    public z89 e;
    public boolean f;
    public boolean g;
    public final ck3 h;
    public final /* synthetic */ dk3 i;

    public bk3(dk3 dk3Var, ck3 ck3Var) {
        this.i = dk3Var;
        this.h = ck3Var;
    }

    @Override // xv5
    public final int b(int i, int i2) {
        if (this.g) {
            return 0;
        }
        return super.b(i, i2);
    }

    @Override // xv5
    public final long d(RecyclerView recyclerView, int i, float f, float f2) {
        dk3 dk3Var;
        fg3 fg3Var;
        if (i == 4) {
            return 200L;
        }
        if (i == 8 && (fg3Var = (dk3Var = this.i).c1) != null) {
            pm.i3(new fe(fg3Var, (byte) 1), this.h.y.e);
            dk3Var.c1 = null;
        }
        return super.d(recyclerView, i, f, f2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0141, code lost:
    
        if (yda.m(r14) == 4) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x00e5, code lost:
    
        if (yda.m(r14) != 2) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00be, code lost:
    
        if (yda.m(r8) != 5) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00f9, code lost:
    
        if (r14 == 1) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001d, code lost:
    
        if (((org.telegram.ui.ActionBar.ActionBarLayout) r2).w() == false) goto L8;
     */
    @Override // xv5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int f(RecyclerView recyclerView, z89 z89Var) {
        hm5 hm5Var;
        a aVar;
        int i;
        boolean z;
        int i2;
        krb krbVar;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        hm5 hm5Var2;
        ck3 ck3Var = this.h;
        if (!ck3Var.y.k()) {
            dk3 dk3Var = this.i;
            hm5Var = ((e) dk3Var).parentLayout;
            if (hm5Var != null) {
                hm5Var2 = ((e) dk3Var).parentLayout;
            }
            if (!dk3Var.K3.c() && dk3Var.d3 == 0) {
                if (this.f && this.g) {
                    View view = z89Var.a;
                    if (view instanceof fg3) {
                        ((fg3) view).w = true;
                    }
                    this.f = false;
                    return 0;
                }
                if (!dk3Var.q2 && ck3Var.a() && dk3Var.b1 == null) {
                    View view2 = z89Var.a;
                    if (view2 instanceof fg3) {
                        fg3 fg3Var = (fg3) view2;
                        long dialogId = fg3Var.getDialogId();
                        aVar = ((e) dk3Var).actionBar;
                        if (aVar.E(null)) {
                            krb krbVar2 = (krb) dk3Var.getMessagesController().W.f(dialogId);
                            if (dk3Var.d1 && krbVar2 != null && dk3Var.P3(krbVar2) && !pth.C(dialogId) && !dk3Var.S3(ck3Var)) {
                                fg3 fg3Var2 = (fg3) z89Var.a;
                                dk3Var.c1 = fg3Var2;
                                fwe.h(eve.X5, dk3Var.getResourceProvider(), fg3Var2);
                                this.g = false;
                                return xv5.m(3, 0);
                            }
                        } else {
                            int i9 = dk3Var.W0;
                            try {
                                i9 = ck3Var.d.h;
                            } catch (Exception unused) {
                            }
                            sj3 sj3Var = dk3Var.D0;
                            if (sj3Var != null && sj3Var.getVisibility() == 0) {
                                i8 = ((e) dk3Var).currentAccount;
                            }
                            if (dk3Var.h1) {
                                if (dialogId == dk3Var.getUserConfig().n || dialogId == 777000 || i9 == 7 || i9 == 8) {
                                    i = ((e) dk3Var).currentAccount;
                                }
                                if (dk3Var.getMessagesController().K2(dialogId, false)) {
                                    int i10 = dk3Var.getMessagesController().y2;
                                    int i11 = rd7.A5;
                                }
                                if (dk3Var.b3 == 0) {
                                    i3 = ((e) dk3Var).currentAccount;
                                    if (dialogId >= 0 || !lc2.Y(rd7.w1(i3).O0(Long.valueOf(-dialogId)))) {
                                        i4 = ((e) dk3Var).currentAccount;
                                        if (yda.m(i4) != 3) {
                                            i5 = ((e) dk3Var).currentAccount;
                                            if (yda.m(i5) != 1) {
                                                i6 = ((e) dk3Var).currentAccount;
                                                if (yda.m(i6) != 0) {
                                                    i7 = ((e) dk3Var).currentAccount;
                                                }
                                            }
                                        }
                                    }
                                    if (!dk3Var.K3.c()) {
                                        z = true;
                                        i2 = ((e) dk3Var).currentAccount;
                                        if (yda.m(i2) == 1 && (krbVar = (krb) dk3Var.getMessagesController().W.f(dialogId)) != null && dk3Var.P4(ck3Var, krbVar) && dk3Var.getMessagesController().w2(krbVar)) {
                                            z = false;
                                        }
                                        this.g = false;
                                        this.f = !(z || pth.C(fg3Var.getDialogId())) || (yda.m1 && pth.C(fg3Var.getDialogId()));
                                        fg3Var.setSliding(true);
                                        return xv5.m(0, 4);
                                    }
                                }
                                z = false;
                                i2 = ((e) dk3Var).currentAccount;
                                if (yda.m(i2) == 1) {
                                    z = false;
                                }
                                this.g = false;
                                this.f = !(z || pth.C(fg3Var.getDialogId())) || (yda.m1 && pth.C(fg3Var.getDialogId()));
                                fg3Var.setSliding(true);
                                return xv5.m(0, 4);
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }

    @Override // xv5
    public final float g(float f) {
        return 3500.0f;
    }

    @Override // xv5
    public final float h() {
        return 0.45f;
    }

    @Override // xv5
    public final float i(float f) {
        return Float.MAX_VALUE;
    }

    @Override // xv5
    public final boolean o(RecyclerView recyclerView, z89 z89Var, z89 z89Var2) {
        dk3 dk3Var = this.i;
        ArrayList arrayList = dk3Var.f1;
        View view = z89Var2.a;
        if (view instanceof fg3) {
            long dialogId = ((fg3) view).getDialogId();
            krb krbVar = (krb) dk3Var.getMessagesController().W.f(dialogId);
            if (krbVar != null && dk3Var.P3(krbVar) && !pth.C(dialogId)) {
                int b = z89Var.b();
                int b2 = z89Var2.b();
                ck3 ck3Var = this.h;
                if (ck3Var.a.getItemAnimator() == null) {
                    ck3Var.a.setItemAnimator(ck3Var.y);
                }
                ni3 ni3Var = ck3Var.d;
                dk3 dk3Var2 = ni3Var.V;
                int i = ni3Var.J;
                ArrayList v3 = dk3Var2.v3(i, ni3Var.h, ni3Var.r, false);
                int H = ni3Var.H(b);
                int H2 = ni3Var.H(b2);
                krb krbVar2 = (krb) v3.get(H);
                krb krbVar3 = (krb) v3.get(H2);
                int i2 = ni3Var.h;
                if (i2 == 7 || i2 == 8) {
                    LongSparseIntArray longSparseIntArray = rd7.w1(i).Q[ni3Var.h == 8 ? (char) 1 : (char) 0].j;
                    int i3 = longSparseIntArray.get(krbVar2.id);
                    longSparseIntArray.put(krbVar2.id, longSparseIntArray.get(krbVar3.id));
                    longSparseIntArray.put(krbVar3.id, i3);
                } else {
                    int i4 = krbVar2.pinnedNum;
                    krbVar2.pinnedNum = krbVar3.pinnedNum;
                    krbVar3.pinnedNum = i4;
                }
                Collections.swap(v3, H, H2);
                ni3Var.S(null);
                int i5 = dk3Var.i0[0].s;
                if (i5 != 7 && i5 != 8) {
                    dk3Var.e1 = true;
                    return true;
                }
                xc7 xc7Var = dk3Var.getMessagesController().Q[dk3Var.i0[0].s == 8 ? (char) 1 : (char) 0];
                if (arrayList.contains(xc7Var)) {
                    return true;
                }
                arrayList.add(xc7Var);
                return true;
            }
        }
        return false;
    }

    @Override // xv5
    public final void q(z89 z89Var, int i) {
        if (z89Var != null) {
            this.h.a.j1(false);
        }
        this.e = z89Var;
        if (z89Var != null) {
            View view = z89Var.a;
            if (view instanceof fg3) {
                ((fg3) view).w = false;
            }
        }
    }

    @Override // xv5
    public final void r(z89 z89Var) {
        int i;
        dk3 dk3Var = this.i;
        if (z89Var == null) {
            dk3Var.b1 = null;
            return;
        }
        fg3 fg3Var = (fg3) z89Var.a;
        long dialogId = fg3Var.getDialogId();
        boolean C = pth.C(dialogId);
        ck3 ck3Var = this.h;
        if (C) {
            zj3 zj3Var = ck3Var.a;
            int i2 = zj3.F3;
            zj3Var.L1(false, fg3Var);
            return;
        }
        krb krbVar = (krb) dk3Var.getMessagesController().W.f(dialogId);
        if (krbVar == null) {
            return;
        }
        if (!dk3Var.getMessagesController().K2(dialogId, false) && dk3Var.b3 == 0) {
            i = ((e) dk3Var).currentAccount;
            if (yda.m(i) == 1) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Long.valueOf(dialogId));
                dk3Var.S2 = (krbVar.unread_count > 0 || krbVar.unread_mark) ? 1 : 0;
                dk3Var.S4(arrayList, 101, true, false, null);
                return;
            }
        }
        if (lc2.Y(dk3Var.getMessagesController().O0(Long.valueOf(-dialogId)))) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Long.valueOf(dialogId));
            dk3Var.S4(arrayList2, jq7.v1, true, false, null);
            return;
        }
        dk3Var.b1 = fg3Var;
        kq1 kq1Var = new kq1((Object) this, (Object) krbVar, ck3Var.d.b(), z89Var.b(), (byte) 4);
        dk3Var.c5(true, true);
        if (Utilities.b.nextInt(1000) != 1) {
            kq1Var.run();
            return;
        }
        gy7 gy7Var = dk3Var.a1;
        if (gy7Var == null) {
            zj3 zj3Var2 = ck3Var.a;
            gy7Var = new gy7();
            gy7Var.a = new Paint(1);
            Paint paint = new Paint(1);
            gy7Var.b = paint;
            gy7Var.e = 0L;
            gy7Var.f = new RectF();
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(pm.M(2.0f));
            gy7Var.c = zj3Var2;
            dk3Var.a1 = gy7Var;
        }
        gy7Var.d = kq1Var;
        gy7Var.h = 0.0f;
        gy7Var.g = 0.0f;
        gy7Var.e = System.currentTimeMillis();
        gy7Var.c.invalidate();
    }
}
