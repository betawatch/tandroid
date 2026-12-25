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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class cq3 extends g76 {
    public vo9 e;
    public boolean f;
    public boolean g;
    public final dq3 h;
    public final /* synthetic */ eq3 i;

    public cq3(eq3 eq3Var, dq3 dq3Var) {
        this.i = eq3Var;
        this.h = dq3Var;
    }

    @Override // g76
    public final int b(int i, int i2) {
        if (this.g) {
            return 0;
        }
        return super.b(i, i2);
    }

    @Override // g76
    public final long d(RecyclerView recyclerView, int i, float f, float f2) {
        eq3 eq3Var;
        am3 am3Var;
        if (i == 4) {
            return 200L;
        }
        if (i == 8 && (am3Var = (eq3Var = this.i).c1) != null) {
            cn.h3(new he(am3Var, (byte) 1), this.h.y.e);
            eq3Var.c1 = null;
        }
        return super.d(recyclerView, i, f, f2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0141, code lost:
    
        if (xwa.m(r14) == 4) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x00e5, code lost:
    
        if (xwa.m(r14) != 2) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00be, code lost:
    
        if (xwa.m(r8) != 5) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00f9, code lost:
    
        if (r14 == 1) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001d, code lost:
    
        if (((org.telegram.ui.ActionBar.ActionBarLayout) r2).w() == false) goto L8;
     */
    @Override // g76
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int f(RecyclerView recyclerView, vo9 vo9Var) {
        dx5 dx5Var;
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
        dx5 dx5Var2;
        dq3 dq3Var = this.h;
        if (!dq3Var.y.k()) {
            eq3 eq3Var = this.i;
            dx5Var = ((e) eq3Var).parentLayout;
            if (dx5Var != null) {
                dx5Var2 = ((e) eq3Var).parentLayout;
            }
            if (!eq3Var.K3.c() && eq3Var.d3 == 0) {
                if (this.f && this.g) {
                    View view = vo9Var.a;
                    if (view instanceof am3) {
                        ((am3) view).w = true;
                    }
                    this.f = false;
                    return 0;
                }
                if (!eq3Var.q2 && dq3Var.a() && eq3Var.b1 == null) {
                    View view2 = vo9Var.a;
                    if (view2 instanceof am3) {
                        am3 am3Var = (am3) view2;
                        long dialogId = am3Var.getDialogId();
                        aVar = ((e) eq3Var).actionBar;
                        if (aVar.F(null)) {
                            TLRPC.Dialog dialog2 = (TLRPC.Dialog) eq3Var.getMessagesController().W.f(dialogId);
                            if (eq3Var.d1 && dialog2 != null && eq3Var.P3(dialog2) && !im3.C(dialogId) && !eq3Var.S3(dq3Var)) {
                                am3 am3Var2 = (am3) vo9Var.a;
                                eq3Var.c1 = am3Var2;
                                f8c.h(d7c.X5, eq3Var.getResourceProvider(), am3Var2);
                                this.g = false;
                                return g76.m(3, 0);
                            }
                        } else {
                            int i9 = eq3Var.W0;
                            try {
                                i9 = dq3Var.d.h;
                            } catch (Exception unused) {
                            }
                            sp3 sp3Var = eq3Var.D0;
                            if (sp3Var != null && sp3Var.getVisibility() == 0) {
                                i8 = ((e) eq3Var).currentAccount;
                            }
                            if (eq3Var.h1) {
                                if (dialogId == eq3Var.getUserConfig().n || dialogId == 777000 || i9 == 7 || i9 == 8) {
                                    i = ((e) eq3Var).currentAccount;
                                }
                                if (eq3Var.getMessagesController().K2(dialogId, false)) {
                                    int i10 = eq3Var.getMessagesController().y2;
                                    int i11 = cq7.A5;
                                }
                                if (eq3Var.b3 == 0) {
                                    i3 = ((e) eq3Var).currentAccount;
                                    if (dialogId >= 0 || !fh2.Y(cq7.w1(i3).O0(Long.valueOf(-dialogId)))) {
                                        i4 = ((e) eq3Var).currentAccount;
                                        if (xwa.m(i4) != 3) {
                                            i5 = ((e) eq3Var).currentAccount;
                                            if (xwa.m(i5) != 1) {
                                                i6 = ((e) eq3Var).currentAccount;
                                                if (xwa.m(i6) != 0) {
                                                    i7 = ((e) eq3Var).currentAccount;
                                                }
                                            }
                                        }
                                    }
                                    if (!eq3Var.K3.c()) {
                                        z = true;
                                        i2 = ((e) eq3Var).currentAccount;
                                        if (xwa.m(i2) == 1 && (dialog = (TLRPC.Dialog) eq3Var.getMessagesController().W.f(dialogId)) != null && eq3Var.P4(dq3Var, dialog) && eq3Var.getMessagesController().w2(dialog)) {
                                            z = false;
                                        }
                                        this.g = false;
                                        this.f = !(z || im3.C(am3Var.getDialogId())) || (xwa.m1 && im3.C(am3Var.getDialogId()));
                                        am3Var.setSliding(true);
                                        return g76.m(0, 4);
                                    }
                                }
                                z = false;
                                i2 = ((e) eq3Var).currentAccount;
                                if (xwa.m(i2) == 1) {
                                    z = false;
                                }
                                this.g = false;
                                this.f = !(z || im3.C(am3Var.getDialogId())) || (xwa.m1 && im3.C(am3Var.getDialogId()));
                                am3Var.setSliding(true);
                                return g76.m(0, 4);
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }

    @Override // g76
    public final float g(float f) {
        return 3500.0f;
    }

    @Override // g76
    public final float h() {
        return 0.45f;
    }

    @Override // g76
    public final float i(float f) {
        return Float.MAX_VALUE;
    }

    @Override // g76
    public final boolean o(RecyclerView recyclerView, vo9 vo9Var, vo9 vo9Var2) {
        eq3 eq3Var = this.i;
        ArrayList arrayList = eq3Var.f1;
        View view = vo9Var2.a;
        if (view instanceof am3) {
            long dialogId = ((am3) view).getDialogId();
            TLRPC.Dialog dialog = (TLRPC.Dialog) eq3Var.getMessagesController().W.f(dialogId);
            if (dialog != null && eq3Var.P3(dialog) && !im3.C(dialogId)) {
                int b = vo9Var.b();
                int b2 = vo9Var2.b();
                dq3 dq3Var = this.h;
                if (dq3Var.a.getItemAnimator() == null) {
                    dq3Var.a.setItemAnimator(dq3Var.y);
                }
                jo3 jo3Var = dq3Var.d;
                eq3 eq3Var2 = jo3Var.V;
                int i = jo3Var.J;
                ArrayList v3 = eq3Var2.v3(i, jo3Var.h, jo3Var.r, false);
                int H = jo3Var.H(b);
                int H2 = jo3Var.H(b2);
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) v3.get(H);
                TLRPC.Dialog dialog3 = (TLRPC.Dialog) v3.get(H2);
                int i2 = jo3Var.h;
                if (i2 == 7 || i2 == 8) {
                    LongSparseIntArray longSparseIntArray = cq7.w1(i).Q[jo3Var.h == 8 ? (char) 1 : (char) 0].j;
                    int i3 = longSparseIntArray.get(dialog2.id);
                    longSparseIntArray.put(dialog2.id, longSparseIntArray.get(dialog3.id));
                    longSparseIntArray.put(dialog3.id, i3);
                } else {
                    int i4 = dialog2.pinnedNum;
                    dialog2.pinnedNum = dialog3.pinnedNum;
                    dialog3.pinnedNum = i4;
                }
                Collections.swap(v3, H, H2);
                jo3Var.S(null);
                int i5 = eq3Var.i0[0].s;
                if (i5 != 7 && i5 != 8) {
                    eq3Var.e1 = true;
                    return true;
                }
                ip7 ip7Var = eq3Var.getMessagesController().Q[eq3Var.i0[0].s == 8 ? (char) 1 : (char) 0];
                if (arrayList.contains(ip7Var)) {
                    return true;
                }
                arrayList.add(ip7Var);
                return true;
            }
        }
        return false;
    }

    @Override // g76
    public final void q(vo9 vo9Var, int i) {
        if (vo9Var != null) {
            this.h.a.j1(false);
        }
        this.e = vo9Var;
        if (vo9Var != null) {
            View view = vo9Var.a;
            if (view instanceof am3) {
                ((am3) view).w = false;
            }
        }
    }

    @Override // g76
    public final void r(vo9 vo9Var) {
        int i;
        eq3 eq3Var = this.i;
        if (vo9Var == null) {
            eq3Var.b1 = null;
            return;
        }
        am3 am3Var = (am3) vo9Var.a;
        long dialogId = am3Var.getDialogId();
        boolean C = im3.C(dialogId);
        dq3 dq3Var = this.h;
        if (C) {
            aq3 aq3Var = dq3Var.a;
            int i2 = aq3.F3;
            aq3Var.L1(false, am3Var);
            return;
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) eq3Var.getMessagesController().W.f(dialogId);
        if (dialog == null) {
            return;
        }
        if (!eq3Var.getMessagesController().K2(dialogId, false) && eq3Var.b3 == 0) {
            i = ((e) eq3Var).currentAccount;
            if (xwa.m(i) == 1) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Long.valueOf(dialogId));
                eq3Var.S2 = (dialog.unread_count > 0 || dialog.unread_mark) ? 1 : 0;
                eq3Var.S4(arrayList, 101, true, false, null);
                return;
            }
        }
        if (fh2.Y(eq3Var.getMessagesController().O0(Long.valueOf(-dialogId)))) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Long.valueOf(dialogId));
            eq3Var.S4(arrayList2, v28.v1, true, false, null);
            return;
        }
        eq3Var.b1 = am3Var;
        ys1 ys1Var = new ys1((Object) this, (Object) dialog, dq3Var.d.b(), vo9Var.b(), (byte) 4);
        eq3Var.c5(true, true);
        if (Utilities.b.nextInt(1000) != 1) {
            ys1Var.run();
            return;
        }
        la8 la8Var = eq3Var.a1;
        if (la8Var == null) {
            aq3 aq3Var2 = dq3Var.a;
            la8Var = new la8();
            la8Var.a = new Paint(1);
            Paint paint = new Paint(1);
            la8Var.b = paint;
            la8Var.e = 0L;
            la8Var.f = new RectF();
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(cn.M(2.0f));
            la8Var.c = aq3Var2;
            eq3Var.a1 = la8Var;
        }
        la8Var.d = ys1Var;
        la8Var.h = 0.0f;
        la8Var.g = 0.0f;
        la8Var.e = System.currentTimeMillis();
        la8Var.c.invalidate();
    }
}
