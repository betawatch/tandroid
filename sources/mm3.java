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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class mm3 extends v06 {
    public eh9 e;
    public boolean f;
    public boolean g;
    public final nm3 h;
    public final /* synthetic */ om3 i;

    public mm3(om3 om3Var, nm3 nm3Var) {
        this.i = om3Var;
        this.h = nm3Var;
    }

    @Override // v06
    public final int b(int i, int i2) {
        if (this.g) {
            return 0;
        }
        return super.b(i, i2);
    }

    @Override // v06
    public final long d(RecyclerView recyclerView, int i, float f, float f2) {
        om3 om3Var;
        ki3 ki3Var;
        if (i == 4) {
            return 200L;
        }
        if (i == 8 && (ki3Var = (om3Var = this.i).Z0) != null) {
            bm.g3(new gd(ki3Var, (byte) 1), this.h.y.e);
            om3Var.Z0 = null;
        }
        return super.d(recyclerView, i, f, f2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0141, code lost:
    
        if (goa.m(r14) == 4) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x00e5, code lost:
    
        if (goa.m(r14) != 2) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00be, code lost:
    
        if (goa.m(r8) != 5) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00f9, code lost:
    
        if (r14 == 1) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001d, code lost:
    
        if (((org.telegram.ui.ActionBar.ActionBarLayout) r2).v() == false) goto L8;
     */
    @Override // v06
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int f(RecyclerView recyclerView, eh9 eh9Var) {
        fr5 fr5Var;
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
        fr5 fr5Var2;
        nm3 nm3Var = this.h;
        if (!nm3Var.y.k()) {
            om3 om3Var = this.i;
            fr5Var = ((e) om3Var).parentLayout;
            if (fr5Var != null) {
                fr5Var2 = ((e) om3Var).parentLayout;
            }
            if (!om3Var.H3.c() && om3Var.a3 == 0) {
                if (this.f && this.g) {
                    View view = eh9Var.a;
                    if (view instanceof ki3) {
                        ((ki3) view).w = true;
                    }
                    this.f = false;
                    return 0;
                }
                if (!om3Var.n2 && nm3Var.a() && om3Var.Y0 == null) {
                    View view2 = eh9Var.a;
                    if (view2 instanceof ki3) {
                        ki3 ki3Var = (ki3) view2;
                        long dialogId = ki3Var.getDialogId();
                        aVar = ((e) om3Var).actionBar;
                        if (aVar.D(null)) {
                            TLRPC.Dialog dialog2 = (TLRPC.Dialog) om3Var.getMessagesController().T.f(dialogId);
                            if (om3Var.a1 && dialog2 != null && om3Var.I3(dialog2) && !si3.C(dialogId) && !om3Var.L3(nm3Var)) {
                                ki3 ki3Var2 = (ki3) eh9Var.a;
                                om3Var.Z0 = ki3Var2;
                                ezb.h(cyb.X5, om3Var.getResourceProvider(), ki3Var2);
                                this.g = false;
                                return v06.m(3, 0);
                            }
                        } else {
                            int i9 = om3Var.T0;
                            try {
                                i9 = nm3Var.d.h;
                            } catch (Exception unused) {
                            }
                            cm3 cm3Var = om3Var.A0;
                            if (cm3Var != null && cm3Var.getVisibility() == 0) {
                                i8 = ((e) om3Var).currentAccount;
                            }
                            if (om3Var.e1) {
                                if (dialogId == om3Var.getUserConfig().n || dialogId == 777000 || i9 == 7 || i9 == 8) {
                                    i = ((e) om3Var).currentAccount;
                                }
                                if (om3Var.getMessagesController().G2(dialogId, false)) {
                                    int i10 = om3Var.getMessagesController().v2;
                                    int i11 = lj7.w5;
                                }
                                if (om3Var.Y2 == 0) {
                                    i3 = ((e) om3Var).currentAccount;
                                    if (dialogId >= 0 || !bf2.Y(lj7.s1(i3).M0(Long.valueOf(-dialogId)))) {
                                        i4 = ((e) om3Var).currentAccount;
                                        if (goa.m(i4) != 3) {
                                            i5 = ((e) om3Var).currentAccount;
                                            if (goa.m(i5) != 1) {
                                                i6 = ((e) om3Var).currentAccount;
                                                if (goa.m(i6) != 0) {
                                                    i7 = ((e) om3Var).currentAccount;
                                                }
                                            }
                                        }
                                    }
                                    if (!om3Var.H3.c()) {
                                        z = true;
                                        i2 = ((e) om3Var).currentAccount;
                                        if (goa.m(i2) == 1 && (dialog = (TLRPC.Dialog) om3Var.getMessagesController().T.f(dialogId)) != null && om3Var.I4(nm3Var, dialog) && om3Var.getMessagesController().s2(dialog)) {
                                            z = false;
                                        }
                                        this.g = false;
                                        this.f = !(z || si3.C(ki3Var.getDialogId())) || (goa.m1 && si3.C(ki3Var.getDialogId()));
                                        ki3Var.setSliding(true);
                                        return v06.m(0, 4);
                                    }
                                }
                                z = false;
                                i2 = ((e) om3Var).currentAccount;
                                if (goa.m(i2) == 1) {
                                    z = false;
                                }
                                this.g = false;
                                this.f = !(z || si3.C(ki3Var.getDialogId())) || (goa.m1 && si3.C(ki3Var.getDialogId()));
                                ki3Var.setSliding(true);
                                return v06.m(0, 4);
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }

    @Override // v06
    public final float g(float f) {
        return 3500.0f;
    }

    @Override // v06
    public final float h() {
        return 0.45f;
    }

    @Override // v06
    public final float i(float f) {
        return Float.MAX_VALUE;
    }

    @Override // v06
    public final boolean o(RecyclerView recyclerView, eh9 eh9Var, eh9 eh9Var2) {
        om3 om3Var = this.i;
        ArrayList arrayList = om3Var.c1;
        View view = eh9Var2.a;
        if (view instanceof ki3) {
            long dialogId = ((ki3) view).getDialogId();
            TLRPC.Dialog dialog = (TLRPC.Dialog) om3Var.getMessagesController().T.f(dialogId);
            if (dialog != null && om3Var.I3(dialog) && !si3.C(dialogId)) {
                int b = eh9Var.b();
                int b2 = eh9Var2.b();
                nm3 nm3Var = this.h;
                if (nm3Var.a.getItemAnimator() == null) {
                    nm3Var.a.setItemAnimator(nm3Var.y);
                }
                tk3 tk3Var = nm3Var.d;
                om3 om3Var2 = tk3Var.S;
                int i = tk3Var.G;
                ArrayList o3 = om3Var2.o3(i, tk3Var.h, tk3Var.r, false);
                int H = tk3Var.H(b);
                int H2 = tk3Var.H(b2);
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) o3.get(H);
                TLRPC.Dialog dialog3 = (TLRPC.Dialog) o3.get(H2);
                int i2 = tk3Var.h;
                if (i2 == 7 || i2 == 8) {
                    LongSparseIntArray longSparseIntArray = lj7.s1(i).N[tk3Var.h == 8 ? (char) 1 : (char) 0].j;
                    int i3 = longSparseIntArray.get(dialog2.id);
                    longSparseIntArray.put(dialog2.id, longSparseIntArray.get(dialog3.id));
                    longSparseIntArray.put(dialog3.id, i3);
                } else {
                    int i4 = dialog2.pinnedNum;
                    dialog2.pinnedNum = dialog3.pinnedNum;
                    dialog3.pinnedNum = i4;
                }
                Collections.swap(o3, H, H2);
                tk3Var.S(null);
                int i5 = om3Var.f0[0].s;
                if (i5 != 7 && i5 != 8) {
                    om3Var.b1 = true;
                    return true;
                }
                qi7 qi7Var = om3Var.getMessagesController().N[om3Var.f0[0].s == 8 ? (char) 1 : (char) 0];
                if (arrayList.contains(qi7Var)) {
                    return true;
                }
                arrayList.add(qi7Var);
                return true;
            }
        }
        return false;
    }

    @Override // v06
    public final void q(eh9 eh9Var, int i) {
        if (eh9Var != null) {
            this.h.a.i1(false);
        }
        this.e = eh9Var;
        if (eh9Var != null) {
            View view = eh9Var.a;
            if (view instanceof ki3) {
                ((ki3) view).w = false;
            }
        }
    }

    @Override // v06
    public final void r(eh9 eh9Var) {
        int i;
        om3 om3Var = this.i;
        if (eh9Var == null) {
            om3Var.Y0 = null;
            return;
        }
        ki3 ki3Var = (ki3) eh9Var.a;
        long dialogId = ki3Var.getDialogId();
        boolean C = si3.C(dialogId);
        nm3 nm3Var = this.h;
        if (C) {
            km3 km3Var = nm3Var.a;
            int i2 = km3.D3;
            km3Var.J1(false, ki3Var);
            return;
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) om3Var.getMessagesController().T.f(dialogId);
        if (dialog == null) {
            return;
        }
        if (!om3Var.getMessagesController().G2(dialogId, false) && om3Var.Y2 == 0) {
            i = ((e) om3Var).currentAccount;
            if (goa.m(i) == 1) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Long.valueOf(dialogId));
                om3Var.P2 = (dialog.unread_count > 0 || dialog.unread_mark) ? 1 : 0;
                om3Var.L4(arrayList, 101, true, false, null);
                return;
            }
        }
        if (bf2.Y(om3Var.getMessagesController().M0(Long.valueOf(-dialogId)))) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Long.valueOf(dialogId));
            om3Var.L4(arrayList2, rv7.v1, true, false, null);
            return;
        }
        om3Var.Y0 = ki3Var;
        ir1 ir1Var = new ir1((Object) this, (Object) dialog, nm3Var.d.b(), eh9Var.b(), (byte) 4);
        om3Var.V4(true, true);
        if (Utilities.b.nextInt(1000) != 1) {
            ir1Var.run();
            return;
        }
        e38 e38Var = om3Var.X0;
        if (e38Var == null) {
            km3 km3Var2 = nm3Var.a;
            e38Var = new e38();
            e38Var.a = new Paint(1);
            Paint paint = new Paint(1);
            e38Var.b = paint;
            e38Var.e = 0L;
            e38Var.f = new RectF();
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(bm.M(2.0f));
            e38Var.c = km3Var2;
            om3Var.X0 = e38Var;
        }
        e38Var.d = ir1Var;
        e38Var.h = 0.0f;
        e38Var.g = 0.0f;
        e38Var.e = System.currentTimeMillis();
        e38Var.c.invalidate();
    }
}
