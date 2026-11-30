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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ek3 extends mw5 {
    public ub9 e;
    public boolean f;
    public boolean g;
    public final fk3 h;
    public final /* synthetic */ gk3 i;

    public ek3(gk3 gk3Var, fk3 fk3Var) {
        this.i = gk3Var;
        this.h = fk3Var;
    }

    @Override // mw5
    public final int b(int i, int i2) {
        if (this.g) {
            return 0;
        }
        return super.b(i, i2);
    }

    @Override // mw5
    public final long d(RecyclerView recyclerView, int i, float f, float f2) {
        gk3 gk3Var;
        ag3 ag3Var;
        if (i == 4) {
            return 200L;
        }
        if (i == 8 && (ag3Var = (gk3Var = this.i).Z0) != null) {
            hl.e3(new vc(ag3Var, (byte) 1), this.h.y.e);
            gk3Var.Z0 = null;
        }
        return super.d(recyclerView, i, f, f2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0141, code lost:
    
        if (qia.m(r14) == 4) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x00e5, code lost:
    
        if (qia.m(r14) != 2) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00be, code lost:
    
        if (qia.m(r8) != 5) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00f9, code lost:
    
        if (r14 == 1) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001d, code lost:
    
        if (((org.telegram.ui.ActionBar.ActionBarLayout) r2).w() == false) goto L8;
     */
    @Override // mw5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int f(RecyclerView recyclerView, ub9 ub9Var) {
        zm5 zm5Var;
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
        zm5 zm5Var2;
        fk3 fk3Var = this.h;
        if (!fk3Var.y.k()) {
            gk3 gk3Var = this.i;
            zm5Var = ((e) gk3Var).parentLayout;
            if (zm5Var != null) {
                zm5Var2 = ((e) gk3Var).parentLayout;
            }
            if (!gk3Var.H3.c() && gk3Var.a3 == 0) {
                if (this.f && this.g) {
                    View view = ub9Var.a;
                    if (view instanceof ag3) {
                        ((ag3) view).x = true;
                    }
                    this.f = false;
                    return 0;
                }
                if (!gk3Var.n2 && fk3Var.a() && gk3Var.Y0 == null) {
                    View view2 = ub9Var.a;
                    if (view2 instanceof ag3) {
                        ag3 ag3Var = (ag3) view2;
                        long dialogId = ag3Var.getDialogId();
                        aVar = ((e) gk3Var).actionBar;
                        if (aVar.z(null)) {
                            TLRPC.Dialog dialog2 = (TLRPC.Dialog) gk3Var.getMessagesController().R.f(dialogId);
                            if (gk3Var.a1 && dialog2 != null && gk3Var.G3(dialog2) && !ig3.C(dialogId) && !gk3Var.J3(fk3Var)) {
                                ag3 ag3Var2 = (ag3) ub9Var.a;
                                gk3Var.Z0 = ag3Var2;
                                vsb.h(xrb.d6, gk3Var.getResourceProvider(), ag3Var2);
                                this.g = false;
                                return mw5.m(3, 0);
                            }
                        } else {
                            int i9 = gk3Var.T0;
                            try {
                                i9 = fk3Var.d.h;
                            } catch (Exception unused) {
                            }
                            tj3 tj3Var = gk3Var.A0;
                            if (tj3Var != null && tj3Var.getVisibility() == 0) {
                                i8 = ((e) gk3Var).currentAccount;
                            }
                            if (gk3Var.e1) {
                                if (dialogId == gk3Var.getUserConfig().n || dialogId == 777000 || i9 == 7 || i9 == 8) {
                                    i = ((e) gk3Var).currentAccount;
                                }
                                if (gk3Var.getMessagesController().G2(dialogId, false)) {
                                    int i10 = gk3Var.getMessagesController().t2;
                                    int i11 = ef7.s5;
                                }
                                if (gk3Var.Y2 == 0) {
                                    i3 = ((e) gk3Var).currentAccount;
                                    if (dialogId >= 0 || !gd2.Y(ef7.s1(i3).M0(Long.valueOf(-dialogId)))) {
                                        i4 = ((e) gk3Var).currentAccount;
                                        if (qia.m(i4) != 3) {
                                            i5 = ((e) gk3Var).currentAccount;
                                            if (qia.m(i5) != 1) {
                                                i6 = ((e) gk3Var).currentAccount;
                                                if (qia.m(i6) != 0) {
                                                    i7 = ((e) gk3Var).currentAccount;
                                                }
                                            }
                                        }
                                    }
                                    if (!gk3Var.H3.c()) {
                                        z = true;
                                        i2 = ((e) gk3Var).currentAccount;
                                        if (qia.m(i2) == 1 && (dialog = (TLRPC.Dialog) gk3Var.getMessagesController().R.f(dialogId)) != null && gk3Var.G4(fk3Var, dialog) && gk3Var.getMessagesController().s2(dialog)) {
                                            z = false;
                                        }
                                        this.g = false;
                                        this.f = !(z || ig3.C(ag3Var.getDialogId())) || (qia.m1 && ig3.C(ag3Var.getDialogId()));
                                        ag3Var.setSliding(true);
                                        return mw5.m(0, 4);
                                    }
                                }
                                z = false;
                                i2 = ((e) gk3Var).currentAccount;
                                if (qia.m(i2) == 1) {
                                    z = false;
                                }
                                this.g = false;
                                this.f = !(z || ig3.C(ag3Var.getDialogId())) || (qia.m1 && ig3.C(ag3Var.getDialogId()));
                                ag3Var.setSliding(true);
                                return mw5.m(0, 4);
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }

    @Override // mw5
    public final float g(float f) {
        return 3500.0f;
    }

    @Override // mw5
    public final float h() {
        return 0.45f;
    }

    @Override // mw5
    public final float i(float f) {
        return Float.MAX_VALUE;
    }

    @Override // mw5
    public final boolean o(RecyclerView recyclerView, ub9 ub9Var, ub9 ub9Var2) {
        gk3 gk3Var = this.i;
        ArrayList arrayList = gk3Var.c1;
        View view = ub9Var2.a;
        if (view instanceof ag3) {
            long dialogId = ((ag3) view).getDialogId();
            TLRPC.Dialog dialog = (TLRPC.Dialog) gk3Var.getMessagesController().R.f(dialogId);
            if (dialog != null && gk3Var.G3(dialog) && !ig3.C(dialogId)) {
                int b = ub9Var.b();
                int b2 = ub9Var2.b();
                fk3 fk3Var = this.h;
                if (fk3Var.a.getItemAnimator() == null) {
                    fk3Var.a.setItemAnimator(fk3Var.y);
                }
                ki3 ki3Var = fk3Var.d;
                gk3 gk3Var2 = ki3Var.S;
                int i = ki3Var.G;
                ArrayList n3 = gk3Var2.n3(i, ki3Var.h, ki3Var.r, false);
                int H = ki3Var.H(b);
                int H2 = ki3Var.H(b2);
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) n3.get(H);
                TLRPC.Dialog dialog3 = (TLRPC.Dialog) n3.get(H2);
                int i2 = ki3Var.h;
                if (i2 == 7 || i2 == 8) {
                    LongSparseIntArray longSparseIntArray = ef7.s1(i).N[ki3Var.h == 8 ? (char) 1 : (char) 0].j;
                    int i3 = longSparseIntArray.get(dialog2.id);
                    longSparseIntArray.put(dialog2.id, longSparseIntArray.get(dialog3.id));
                    longSparseIntArray.put(dialog3.id, i3);
                } else {
                    int i4 = dialog2.pinnedNum;
                    dialog2.pinnedNum = dialog3.pinnedNum;
                    dialog3.pinnedNum = i4;
                }
                Collections.swap(n3, H, H2);
                ki3Var.S(null);
                int i5 = gk3Var.f0[0].s;
                if (i5 != 7 && i5 != 8) {
                    gk3Var.b1 = true;
                    return true;
                }
                ke7 ke7Var = gk3Var.getMessagesController().N[gk3Var.f0[0].s == 8 ? (char) 1 : (char) 0];
                if (arrayList.contains(ke7Var)) {
                    return true;
                }
                arrayList.add(ke7Var);
                return true;
            }
        }
        return false;
    }

    @Override // mw5
    public final void q(ub9 ub9Var, int i) {
        if (ub9Var != null) {
            this.h.a.h1(false);
        }
        this.e = ub9Var;
        if (ub9Var != null) {
            View view = ub9Var.a;
            if (view instanceof ag3) {
                ((ag3) view).x = false;
            }
        }
    }

    @Override // mw5
    public final void r(ub9 ub9Var) {
        int i;
        gk3 gk3Var = this.i;
        if (ub9Var == null) {
            gk3Var.Y0 = null;
            return;
        }
        ag3 ag3Var = (ag3) ub9Var.a;
        long dialogId = ag3Var.getDialogId();
        boolean C = ig3.C(dialogId);
        fk3 fk3Var = this.h;
        if (C) {
            ck3 ck3Var = fk3Var.a;
            int i2 = ck3.C3;
            ck3Var.F1(false, ag3Var);
            return;
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) gk3Var.getMessagesController().R.f(dialogId);
        if (dialog == null) {
            return;
        }
        if (!gk3Var.getMessagesController().G2(dialogId, false) && gk3Var.Y2 == 0) {
            i = ((e) gk3Var).currentAccount;
            if (qia.m(i) == 1) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Long.valueOf(dialogId));
                gk3Var.P2 = (dialog.unread_count > 0 || dialog.unread_mark) ? 1 : 0;
                gk3Var.J4(arrayList, 101, true, false, null);
                return;
            }
        }
        if (gd2.Y(gk3Var.getMessagesController().M0(Long.valueOf(-dialogId)))) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Long.valueOf(dialogId));
            gk3Var.J4(arrayList2, lq7.v1, true, false, null);
            return;
        }
        gk3Var.Y0 = ag3Var;
        cq1 cq1Var = new cq1((Object) this, (Object) dialog, fk3Var.d.b(), ub9Var.b(), (byte) 4);
        gk3Var.T4(true, true);
        if (Utilities.b.nextInt(1000) != 1) {
            cq1Var.run();
            return;
        }
        vx7 vx7Var = gk3Var.X0;
        if (vx7Var == null) {
            ck3 ck3Var2 = fk3Var.a;
            vx7Var = new vx7();
            vx7Var.a = new Paint(1);
            Paint paint = new Paint(1);
            vx7Var.b = paint;
            vx7Var.e = 0L;
            vx7Var.f = new RectF();
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(hl.M(2.0f));
            vx7Var.c = ck3Var2;
            gk3Var.X0 = vx7Var;
        }
        vx7Var.d = cq1Var;
        vx7Var.h = 0.0f;
        vx7Var.g = 0.0f;
        vx7Var.e = System.currentTimeMillis();
        vx7Var.c.invalidate();
    }
}
