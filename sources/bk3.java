// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class bk3 extends jv5 {
    public na9 e;
    public boolean f;
    public boolean g;
    public final ck3 h;
    public final /* synthetic */ dk3 i;

    public bk3(dk3 dk3Var, ck3 ck3Var) {
        this.i = dk3Var;
        this.h = ck3Var;
    }

    @Override // jv5
    public final int b(int i, int i2) {
        if (this.g) {
            return 0;
        }
        return super.b(i, i2);
    }

    @Override // jv5
    public final long d(RecyclerView recyclerView, int i, float f, float f2) {
        dk3 dk3Var;
        xf3 xf3Var;
        if (i == 4) {
            return 200L;
        }
        if (i == 8 && (xf3Var = (dk3Var = this.i).Z0) != null) {
            gl.e3(new uc(xf3Var, (byte) 1), this.h.y.e);
            dk3Var.Z0 = null;
        }
        return super.d(recyclerView, i, f, f2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0141, code lost:
    
        if (kha.m(r14) == 4) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x00e5, code lost:
    
        if (kha.m(r14) != 2) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00be, code lost:
    
        if (kha.m(r8) != 5) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00f9, code lost:
    
        if (r14 == 1) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001d, code lost:
    
        if (((org.telegram.ui.ActionBar.ActionBarLayout) r2).w() == false) goto L8;
     */
    @Override // jv5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int f(RecyclerView recyclerView, na9 na9Var) {
        vl5 vl5Var;
        a aVar;
        int i;
        boolean z;
        int i2;
        TLRPC.Dialog dialog;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        vl5 vl5Var2;
        ck3 ck3Var = this.h;
        if (!ck3Var.y.k()) {
            dk3 dk3Var = this.i;
            vl5Var = ((e) dk3Var).parentLayout;
            if (vl5Var != null) {
                vl5Var2 = ((e) dk3Var).parentLayout;
            }
            if (!dk3Var.H3.c() && dk3Var.a3 == 0) {
                if (this.f && this.g) {
                    View view = na9Var.a;
                    if (view instanceof xf3) {
                        ((xf3) view).x = true;
                    }
                    this.f = false;
                    return 0;
                }
                if (!dk3Var.n2 && ck3Var.a() && dk3Var.Y0 == null) {
                    View view2 = na9Var.a;
                    if (view2 instanceof xf3) {
                        xf3 xf3Var = (xf3) view2;
                        long dialogId = xf3Var.getDialogId();
                        aVar = ((e) dk3Var).actionBar;
                        if (aVar.A(null)) {
                            TLRPC.Dialog dialog2 = (TLRPC.Dialog) dk3Var.getMessagesController().R.f(dialogId);
                            if (dk3Var.a1 && dialog2 != null && dk3Var.G3(dialog2) && !fg3.C(dialogId) && !dk3Var.J3(ck3Var)) {
                                xf3 xf3Var2 = (xf3) na9Var.a;
                                dk3Var.Z0 = xf3Var2;
                                nrb.h(pqb.d6, dk3Var.getResourceProvider(), xf3Var2);
                                this.g = false;
                                return jv5.m(3, 0);
                            }
                        } else {
                            int i9 = dk3Var.T0;
                            try {
                                i9 = ck3Var.d.h;
                            } catch (Exception unused) {
                            }
                            rj3 rj3Var = dk3Var.A0;
                            if (rj3Var != null && rj3Var.getVisibility() == 0) {
                                i8 = ((e) dk3Var).currentAccount;
                            }
                            if (dk3Var.e1) {
                                if (dialogId == dk3Var.getUserConfig().n || dialogId == 777000 || i9 == 7 || i9 == 8) {
                                    i = ((e) dk3Var).currentAccount;
                                }
                                if (dk3Var.getMessagesController().G2(dialogId, false)) {
                                    int i10 = dk3Var.getMessagesController().t2;
                                    int i11 = ce7.s5;
                                }
                                if (dk3Var.Y2 == 0) {
                                    i3 = ((e) dk3Var).currentAccount;
                                    if (dialogId >= 0 || !fd2.Y(ce7.s1(i3).M0(Long.valueOf(-dialogId)))) {
                                        i4 = ((e) dk3Var).currentAccount;
                                        if (kha.m(i4) != 3) {
                                            i5 = ((e) dk3Var).currentAccount;
                                            if (kha.m(i5) != 1) {
                                                i6 = ((e) dk3Var).currentAccount;
                                                if (kha.m(i6) != 0) {
                                                    i7 = ((e) dk3Var).currentAccount;
                                                }
                                            }
                                        }
                                    }
                                    if (!dk3Var.H3.c()) {
                                        z = true;
                                        i2 = ((e) dk3Var).currentAccount;
                                        if (kha.m(i2) == 1 && (dialog = (TLRPC.Dialog) dk3Var.getMessagesController().R.f(dialogId)) != null && dk3Var.G4(ck3Var, dialog) && dk3Var.getMessagesController().s2(dialog)) {
                                            z = false;
                                        }
                                        this.g = false;
                                        this.f = !(z || fg3.C(xf3Var.getDialogId())) || (kha.m1 && fg3.C(xf3Var.getDialogId()));
                                        xf3Var.setSliding(true);
                                        return jv5.m(0, 4);
                                    }
                                }
                                z = false;
                                i2 = ((e) dk3Var).currentAccount;
                                if (kha.m(i2) == 1) {
                                    z = false;
                                }
                                this.g = false;
                                this.f = !(z || fg3.C(xf3Var.getDialogId())) || (kha.m1 && fg3.C(xf3Var.getDialogId()));
                                xf3Var.setSliding(true);
                                return jv5.m(0, 4);
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }

    @Override // jv5
    public final float g(float f) {
        return 3500.0f;
    }

    @Override // jv5
    public final float h() {
        return 0.45f;
    }

    @Override // jv5
    public final float i(float f) {
        return Float.MAX_VALUE;
    }

    @Override // jv5
    public final boolean o(RecyclerView recyclerView, na9 na9Var, na9 na9Var2) {
        dk3 dk3Var = this.i;
        ArrayList arrayList = dk3Var.c1;
        View view = na9Var2.a;
        if (view instanceof xf3) {
            long dialogId = ((xf3) view).getDialogId();
            TLRPC.Dialog dialog = (TLRPC.Dialog) dk3Var.getMessagesController().R.f(dialogId);
            if (dialog != null && dk3Var.G3(dialog) && !fg3.C(dialogId)) {
                int b = na9Var.b();
                int b2 = na9Var2.b();
                ck3 ck3Var = this.h;
                if (ck3Var.a.getItemAnimator() == null) {
                    ck3Var.a.setItemAnimator(ck3Var.y);
                }
                hi3 hi3Var = ck3Var.d;
                dk3 dk3Var2 = hi3Var.S;
                int i = hi3Var.G;
                ArrayList n3 = dk3Var2.n3(i, hi3Var.h, hi3Var.r, false);
                int H = hi3Var.H(b);
                int H2 = hi3Var.H(b2);
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) n3.get(H);
                TLRPC.Dialog dialog3 = (TLRPC.Dialog) n3.get(H2);
                int i2 = hi3Var.h;
                if (i2 == 7 || i2 == 8) {
                    LongSparseIntArray longSparseIntArray = ce7.s1(i).N[hi3Var.h == 8 ? (char) 1 : (char) 0].j;
                    int i3 = longSparseIntArray.get(dialog2.id);
                    longSparseIntArray.put(dialog2.id, longSparseIntArray.get(dialog3.id));
                    longSparseIntArray.put(dialog3.id, i3);
                } else {
                    int i4 = dialog2.pinnedNum;
                    dialog2.pinnedNum = dialog3.pinnedNum;
                    dialog3.pinnedNum = i4;
                }
                Collections.swap(n3, H, H2);
                hi3Var.S(null);
                int i5 = dk3Var.f0[0].s;
                if (i5 != 7 && i5 != 8) {
                    dk3Var.b1 = true;
                    return true;
                }
                id7 id7Var = dk3Var.getMessagesController().N[dk3Var.f0[0].s == 8 ? (char) 1 : (char) 0];
                if (arrayList.contains(id7Var)) {
                    return true;
                }
                arrayList.add(id7Var);
                return true;
            }
        }
        return false;
    }

    @Override // jv5
    public final void q(na9 na9Var, int i) {
        if (na9Var != null) {
            this.h.a.h1(false);
        }
        this.e = na9Var;
        if (na9Var != null) {
            View view = na9Var.a;
            if (view instanceof xf3) {
                ((xf3) view).x = false;
            }
        }
    }

    @Override // jv5
    public final void r(na9 na9Var) {
        int i;
        dk3 dk3Var = this.i;
        if (na9Var == null) {
            dk3Var.Y0 = null;
            return;
        }
        xf3 xf3Var = (xf3) na9Var.a;
        long dialogId = xf3Var.getDialogId();
        boolean C = fg3.C(dialogId);
        ck3 ck3Var = this.h;
        if (C) {
            zj3 zj3Var = ck3Var.a;
            int i2 = zj3.C3;
            zj3Var.F1(false, xf3Var);
            return;
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) dk3Var.getMessagesController().R.f(dialogId);
        if (dialog == null) {
            return;
        }
        if (!dk3Var.getMessagesController().G2(dialogId, false) && dk3Var.Y2 == 0) {
            i = ((e) dk3Var).currentAccount;
            if (kha.m(i) == 1) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Long.valueOf(dialogId));
                dk3Var.P2 = (dialog.unread_count > 0 || dialog.unread_mark) ? 1 : 0;
                dk3Var.J4(arrayList, 101, true, false, null);
                return;
            }
        }
        if (fd2.Y(dk3Var.getMessagesController().M0(Long.valueOf(-dialogId)))) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Long.valueOf(dialogId));
            dk3Var.J4(arrayList2, ep7.v1, true, false, null);
            return;
        }
        dk3Var.Y0 = xf3Var;
        cq1 cq1Var = new cq1((Object) this, (Object) dialog, ck3Var.d.b(), na9Var.b(), (byte) 4);
        dk3Var.T4(true, true);
        if (Utilities.b.nextInt(1000) != 1) {
            cq1Var.run();
            return;
        }
        ow7 ow7Var = dk3Var.X0;
        if (ow7Var == null) {
            zj3 zj3Var2 = ck3Var.a;
            ow7Var = new ow7();
            ow7Var.a = new Paint(1);
            Paint paint = new Paint(1);
            ow7Var.b = paint;
            ow7Var.e = 0L;
            ow7Var.f = new RectF();
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(gl.M(2.0f));
            ow7Var.c = zj3Var2;
            dk3Var.X0 = ow7Var;
        }
        ow7Var.d = cq1Var;
        ow7Var.h = 0.0f;
        ow7Var.g = 0.0f;
        ow7Var.e = System.currentTimeMillis();
        ow7Var.c.invalidate();
    }
}
