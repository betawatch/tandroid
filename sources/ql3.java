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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ql3 extends gy5 {
    public pd9 e;
    public boolean f;
    public boolean g;
    public final rl3 h;
    public final /* synthetic */ sl3 i;

    public ql3(sl3 sl3Var, rl3 rl3Var) {
        this.i = sl3Var;
        this.h = rl3Var;
    }

    @Override // gy5
    public final int b(int i, int i2) {
        if (this.g) {
            return 0;
        }
        return super.b(i, i2);
    }

    @Override // gy5
    public final long d(RecyclerView recyclerView, int i, float f, float f2) {
        sl3 sl3Var;
        nh3 nh3Var;
        if (i == 4) {
            return 200L;
        }
        if (i == 8 && (nh3Var = (sl3Var = this.i).Z0) != null) {
            pl.f3(new dd(nh3Var, (byte) 1), this.h.y.e);
            sl3Var.Z0 = null;
        }
        return super.d(recyclerView, i, f, f2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0141, code lost:
    
        if (mka.m(r14) == 4) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x00e5, code lost:
    
        if (mka.m(r14) != 2) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00be, code lost:
    
        if (mka.m(r8) != 5) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00f9, code lost:
    
        if (r14 == 1) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001d, code lost:
    
        if (((org.telegram.ui.ActionBar.ActionBarLayout) r2).w() == false) goto L8;
     */
    @Override // gy5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int f(RecyclerView recyclerView, pd9 pd9Var) {
        so5 so5Var;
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
        so5 so5Var2;
        rl3 rl3Var = this.h;
        if (!rl3Var.y.k()) {
            sl3 sl3Var = this.i;
            so5Var = ((e) sl3Var).parentLayout;
            if (so5Var != null) {
                so5Var2 = ((e) sl3Var).parentLayout;
            }
            if (!sl3Var.H3.c() && sl3Var.a3 == 0) {
                if (this.f && this.g) {
                    View view = pd9Var.a;
                    if (view instanceof nh3) {
                        ((nh3) view).x = true;
                    }
                    this.f = false;
                    return 0;
                }
                if (!sl3Var.n2 && rl3Var.a() && sl3Var.Y0 == null) {
                    View view2 = pd9Var.a;
                    if (view2 instanceof nh3) {
                        nh3 nh3Var = (nh3) view2;
                        long dialogId = nh3Var.getDialogId();
                        aVar = ((e) sl3Var).actionBar;
                        if (aVar.C(null)) {
                            TLRPC.Dialog dialog2 = (TLRPC.Dialog) sl3Var.getMessagesController().T.f(dialogId);
                            if (sl3Var.a1 && dialog2 != null && sl3Var.H3(dialog2) && !vh3.C(dialogId) && !sl3Var.K3(rl3Var)) {
                                nh3 nh3Var2 = (nh3) pd9Var.a;
                                sl3Var.Z0 = nh3Var2;
                                uub.h(wtb.d6, sl3Var.getResourceProvider(), nh3Var2);
                                this.g = false;
                                return gy5.m(3, 0);
                            }
                        } else {
                            int i9 = sl3Var.T0;
                            try {
                                i9 = rl3Var.d.h;
                            } catch (Exception unused) {
                            }
                            gl3 gl3Var = sl3Var.A0;
                            if (gl3Var != null && gl3Var.getVisibility() == 0) {
                                i8 = ((e) sl3Var).currentAccount;
                            }
                            if (sl3Var.e1) {
                                if (dialogId == sl3Var.getUserConfig().n || dialogId == 777000 || i9 == 7 || i9 == 8) {
                                    i = ((e) sl3Var).currentAccount;
                                }
                                if (sl3Var.getMessagesController().G2(dialogId, false)) {
                                    int i10 = sl3Var.getMessagesController().v2;
                                    int i11 = ah7.u5;
                                }
                                if (sl3Var.Y2 == 0) {
                                    i3 = ((e) sl3Var).currentAccount;
                                    if (dialogId >= 0 || !oe2.Y(ah7.s1(i3).M0(Long.valueOf(-dialogId)))) {
                                        i4 = ((e) sl3Var).currentAccount;
                                        if (mka.m(i4) != 3) {
                                            i5 = ((e) sl3Var).currentAccount;
                                            if (mka.m(i5) != 1) {
                                                i6 = ((e) sl3Var).currentAccount;
                                                if (mka.m(i6) != 0) {
                                                    i7 = ((e) sl3Var).currentAccount;
                                                }
                                            }
                                        }
                                    }
                                    if (!sl3Var.H3.c()) {
                                        z = true;
                                        i2 = ((e) sl3Var).currentAccount;
                                        if (mka.m(i2) == 1 && (dialog = (TLRPC.Dialog) sl3Var.getMessagesController().T.f(dialogId)) != null && sl3Var.H4(rl3Var, dialog) && sl3Var.getMessagesController().s2(dialog)) {
                                            z = false;
                                        }
                                        this.g = false;
                                        this.f = !(z || vh3.C(nh3Var.getDialogId())) || (mka.l1 && vh3.C(nh3Var.getDialogId()));
                                        nh3Var.setSliding(true);
                                        return gy5.m(0, 4);
                                    }
                                }
                                z = false;
                                i2 = ((e) sl3Var).currentAccount;
                                if (mka.m(i2) == 1) {
                                    z = false;
                                }
                                this.g = false;
                                this.f = !(z || vh3.C(nh3Var.getDialogId())) || (mka.l1 && vh3.C(nh3Var.getDialogId()));
                                nh3Var.setSliding(true);
                                return gy5.m(0, 4);
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }

    @Override // gy5
    public final float g(float f) {
        return 3500.0f;
    }

    @Override // gy5
    public final float h() {
        return 0.45f;
    }

    @Override // gy5
    public final float i(float f) {
        return Float.MAX_VALUE;
    }

    @Override // gy5
    public final boolean o(RecyclerView recyclerView, pd9 pd9Var, pd9 pd9Var2) {
        sl3 sl3Var = this.i;
        ArrayList arrayList = sl3Var.c1;
        View view = pd9Var2.a;
        if (view instanceof nh3) {
            long dialogId = ((nh3) view).getDialogId();
            TLRPC.Dialog dialog = (TLRPC.Dialog) sl3Var.getMessagesController().T.f(dialogId);
            if (dialog != null && sl3Var.H3(dialog) && !vh3.C(dialogId)) {
                int b = pd9Var.b();
                int b2 = pd9Var2.b();
                rl3 rl3Var = this.h;
                if (rl3Var.a.getItemAnimator() == null) {
                    rl3Var.a.setItemAnimator(rl3Var.y);
                }
                xj3 xj3Var = rl3Var.d;
                sl3 sl3Var2 = xj3Var.S;
                int i = xj3Var.G;
                ArrayList o3 = sl3Var2.o3(i, xj3Var.h, xj3Var.r, false);
                int H = xj3Var.H(b);
                int H2 = xj3Var.H(b2);
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) o3.get(H);
                TLRPC.Dialog dialog3 = (TLRPC.Dialog) o3.get(H2);
                int i2 = xj3Var.h;
                if (i2 == 7 || i2 == 8) {
                    LongSparseIntArray longSparseIntArray = ah7.s1(i).N[xj3Var.h == 8 ? (char) 1 : (char) 0].j;
                    int i3 = longSparseIntArray.get(dialog2.id);
                    longSparseIntArray.put(dialog2.id, longSparseIntArray.get(dialog3.id));
                    longSparseIntArray.put(dialog3.id, i3);
                } else {
                    int i4 = dialog2.pinnedNum;
                    dialog2.pinnedNum = dialog3.pinnedNum;
                    dialog3.pinnedNum = i4;
                }
                Collections.swap(o3, H, H2);
                xj3Var.S(null);
                int i5 = sl3Var.f0[0].s;
                if (i5 != 7 && i5 != 8) {
                    sl3Var.b1 = true;
                    return true;
                }
                gg7 gg7Var = sl3Var.getMessagesController().N[sl3Var.f0[0].s == 8 ? (char) 1 : (char) 0];
                if (arrayList.contains(gg7Var)) {
                    return true;
                }
                arrayList.add(gg7Var);
                return true;
            }
        }
        return false;
    }

    @Override // gy5
    public final void q(pd9 pd9Var, int i) {
        if (pd9Var != null) {
            this.h.a.i1(false);
        }
        this.e = pd9Var;
        if (pd9Var != null) {
            View view = pd9Var.a;
            if (view instanceof nh3) {
                ((nh3) view).x = false;
            }
        }
    }

    @Override // gy5
    public final void r(pd9 pd9Var) {
        int i;
        sl3 sl3Var = this.i;
        if (pd9Var == null) {
            sl3Var.Y0 = null;
            return;
        }
        nh3 nh3Var = (nh3) pd9Var.a;
        long dialogId = nh3Var.getDialogId();
        boolean C = vh3.C(dialogId);
        rl3 rl3Var = this.h;
        if (C) {
            ol3 ol3Var = rl3Var.a;
            int i2 = ol3.C3;
            ol3Var.J1(false, nh3Var);
            return;
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) sl3Var.getMessagesController().T.f(dialogId);
        if (dialog == null) {
            return;
        }
        if (!sl3Var.getMessagesController().G2(dialogId, false) && sl3Var.Y2 == 0) {
            i = ((e) sl3Var).currentAccount;
            if (mka.m(i) == 1) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Long.valueOf(dialogId));
                sl3Var.P2 = (dialog.unread_count > 0 || dialog.unread_mark) ? 1 : 0;
                sl3Var.K4(arrayList, 101, true, false, null);
                return;
            }
        }
        if (oe2.Y(sl3Var.getMessagesController().M0(Long.valueOf(-dialogId)))) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Long.valueOf(dialogId));
            sl3Var.K4(arrayList2, es7.v1, true, false, null);
            return;
        }
        sl3Var.Y0 = nh3Var;
        cr1 cr1Var = new cr1((Object) this, (Object) dialog, rl3Var.d.b(), pd9Var.b(), (byte) 4);
        sl3Var.U4(true, true);
        if (Utilities.b.nextInt(1000) != 1) {
            cr1Var.run();
            return;
        }
        qz7 qz7Var = sl3Var.X0;
        if (qz7Var == null) {
            ol3 ol3Var2 = rl3Var.a;
            qz7Var = new qz7();
            qz7Var.a = new Paint(1);
            Paint paint = new Paint(1);
            qz7Var.b = paint;
            qz7Var.e = 0L;
            qz7Var.f = new RectF();
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(pl.M(2.0f));
            qz7Var.c = ol3Var2;
            sl3Var.X0 = qz7Var;
        }
        qz7Var.d = cr1Var;
        qz7Var.h = 0.0f;
        qz7Var.g = 0.0f;
        qz7Var.e = System.currentTimeMillis();
        qz7Var.c.invalidate();
    }
}
