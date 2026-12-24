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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class eq3 extends j76 {
    public vp9 e;
    public boolean f;
    public boolean g;
    public final fq3 h;
    public final /* synthetic */ gq3 i;

    public eq3(gq3 gq3Var, fq3 fq3Var) {
        this.i = gq3Var;
        this.h = fq3Var;
    }

    @Override // j76
    public final int b(int i, int i2) {
        if (this.g) {
            return 0;
        }
        return super.b(i, i2);
    }

    @Override // j76
    public final long d(RecyclerView recyclerView, int i, float f, float f2) {
        gq3 gq3Var;
        cm3 cm3Var;
        if (i == 4) {
            return 200L;
        }
        if (i == 8 && (cm3Var = (gq3Var = this.i).c1) != null) {
            cn.h3(new he(cm3Var, (byte) 1), this.h.y.e);
            gq3Var.c1 = null;
        }
        return super.d(recyclerView, i, f, f2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0141, code lost:
    
        if (yxa.m(r14) == 4) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x00e5, code lost:
    
        if (yxa.m(r14) != 2) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00be, code lost:
    
        if (yxa.m(r8) != 5) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00f9, code lost:
    
        if (r14 == 1) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001d, code lost:
    
        if (((org.telegram.ui.ActionBar.ActionBarLayout) r2).w() == false) goto L8;
     */
    @Override // j76
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int f(RecyclerView recyclerView, vp9 vp9Var) {
        hx5 hx5Var;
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
        hx5 hx5Var2;
        fq3 fq3Var = this.h;
        if (!fq3Var.y.k()) {
            gq3 gq3Var = this.i;
            hx5Var = ((e) gq3Var).parentLayout;
            if (hx5Var != null) {
                hx5Var2 = ((e) gq3Var).parentLayout;
            }
            if (!gq3Var.K3.c() && gq3Var.d3 == 0) {
                if (this.f && this.g) {
                    View view = vp9Var.a;
                    if (view instanceof cm3) {
                        ((cm3) view).w = true;
                    }
                    this.f = false;
                    return 0;
                }
                if (!gq3Var.q2 && fq3Var.a() && gq3Var.b1 == null) {
                    View view2 = vp9Var.a;
                    if (view2 instanceof cm3) {
                        cm3 cm3Var = (cm3) view2;
                        long dialogId = cm3Var.getDialogId();
                        aVar = ((e) gq3Var).actionBar;
                        if (aVar.E(null)) {
                            TLRPC.Dialog dialog2 = (TLRPC.Dialog) gq3Var.getMessagesController().W.f(dialogId);
                            if (gq3Var.d1 && dialog2 != null && gq3Var.P3(dialog2) && !km3.C(dialogId) && !gq3Var.S3(fq3Var)) {
                                cm3 cm3Var2 = (cm3) vp9Var.a;
                                gq3Var.c1 = cm3Var2;
                                n9c.h(l8c.X5, gq3Var.getResourceProvider(), cm3Var2);
                                this.g = false;
                                return j76.m(3, 0);
                            }
                        } else {
                            int i9 = gq3Var.W0;
                            try {
                                i9 = fq3Var.d.h;
                            } catch (Exception unused) {
                            }
                            up3 up3Var = gq3Var.D0;
                            if (up3Var != null && up3Var.getVisibility() == 0) {
                                i8 = ((e) gq3Var).currentAccount;
                            }
                            if (gq3Var.h1) {
                                if (dialogId == gq3Var.getUserConfig().n || dialogId == 777000 || i9 == 7 || i9 == 8) {
                                    i = ((e) gq3Var).currentAccount;
                                }
                                if (gq3Var.getMessagesController().J2(dialogId, false)) {
                                    int i10 = gq3Var.getMessagesController().y2;
                                    int i11 = pq7.A5;
                                }
                                if (gq3Var.b3 == 0) {
                                    i3 = ((e) gq3Var).currentAccount;
                                    if (dialogId >= 0 || !hh2.Y(pq7.v1(i3).N0(Long.valueOf(-dialogId)))) {
                                        i4 = ((e) gq3Var).currentAccount;
                                        if (yxa.m(i4) != 3) {
                                            i5 = ((e) gq3Var).currentAccount;
                                            if (yxa.m(i5) != 1) {
                                                i6 = ((e) gq3Var).currentAccount;
                                                if (yxa.m(i6) != 0) {
                                                    i7 = ((e) gq3Var).currentAccount;
                                                }
                                            }
                                        }
                                    }
                                    if (!gq3Var.K3.c()) {
                                        z = true;
                                        i2 = ((e) gq3Var).currentAccount;
                                        if (yxa.m(i2) == 1 && (dialog = (TLRPC.Dialog) gq3Var.getMessagesController().W.f(dialogId)) != null && gq3Var.P4(fq3Var, dialog) && gq3Var.getMessagesController().v2(dialog)) {
                                            z = false;
                                        }
                                        this.g = false;
                                        this.f = !(z || km3.C(cm3Var.getDialogId())) || (yxa.m1 && km3.C(cm3Var.getDialogId()));
                                        cm3Var.setSliding(true);
                                        return j76.m(0, 4);
                                    }
                                }
                                z = false;
                                i2 = ((e) gq3Var).currentAccount;
                                if (yxa.m(i2) == 1) {
                                    z = false;
                                }
                                this.g = false;
                                this.f = !(z || km3.C(cm3Var.getDialogId())) || (yxa.m1 && km3.C(cm3Var.getDialogId()));
                                cm3Var.setSliding(true);
                                return j76.m(0, 4);
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }

    @Override // j76
    public final float g(float f) {
        return 3500.0f;
    }

    @Override // j76
    public final float h() {
        return 0.45f;
    }

    @Override // j76
    public final float i(float f) {
        return Float.MAX_VALUE;
    }

    @Override // j76
    public final boolean o(RecyclerView recyclerView, vp9 vp9Var, vp9 vp9Var2) {
        gq3 gq3Var = this.i;
        ArrayList arrayList = gq3Var.f1;
        View view = vp9Var2.a;
        if (view instanceof cm3) {
            long dialogId = ((cm3) view).getDialogId();
            TLRPC.Dialog dialog = (TLRPC.Dialog) gq3Var.getMessagesController().W.f(dialogId);
            if (dialog != null && gq3Var.P3(dialog) && !km3.C(dialogId)) {
                int b = vp9Var.b();
                int b2 = vp9Var2.b();
                fq3 fq3Var = this.h;
                if (fq3Var.a.getItemAnimator() == null) {
                    fq3Var.a.setItemAnimator(fq3Var.y);
                }
                lo3 lo3Var = fq3Var.d;
                gq3 gq3Var2 = lo3Var.V;
                int i = lo3Var.J;
                ArrayList v3 = gq3Var2.v3(i, lo3Var.h, lo3Var.r, false);
                int H = lo3Var.H(b);
                int H2 = lo3Var.H(b2);
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) v3.get(H);
                TLRPC.Dialog dialog3 = (TLRPC.Dialog) v3.get(H2);
                int i2 = lo3Var.h;
                if (i2 == 7 || i2 == 8) {
                    LongSparseIntArray longSparseIntArray = pq7.v1(i).Q[lo3Var.h == 8 ? (char) 1 : (char) 0].j;
                    int i3 = longSparseIntArray.get(dialog2.id);
                    longSparseIntArray.put(dialog2.id, longSparseIntArray.get(dialog3.id));
                    longSparseIntArray.put(dialog3.id, i3);
                } else {
                    int i4 = dialog2.pinnedNum;
                    dialog2.pinnedNum = dialog3.pinnedNum;
                    dialog3.pinnedNum = i4;
                }
                Collections.swap(v3, H, H2);
                lo3Var.S(null);
                int i5 = gq3Var.i0[0].s;
                if (i5 != 7 && i5 != 8) {
                    gq3Var.e1 = true;
                    return true;
                }
                vp7 vp7Var = gq3Var.getMessagesController().Q[gq3Var.i0[0].s == 8 ? (char) 1 : (char) 0];
                if (arrayList.contains(vp7Var)) {
                    return true;
                }
                arrayList.add(vp7Var);
                return true;
            }
        }
        return false;
    }

    @Override // j76
    public final void q(vp9 vp9Var, int i) {
        if (vp9Var != null) {
            this.h.a.j1(false);
        }
        this.e = vp9Var;
        if (vp9Var != null) {
            View view = vp9Var.a;
            if (view instanceof cm3) {
                ((cm3) view).w = false;
            }
        }
    }

    @Override // j76
    public final void r(vp9 vp9Var) {
        int i;
        gq3 gq3Var = this.i;
        if (vp9Var == null) {
            gq3Var.b1 = null;
            return;
        }
        cm3 cm3Var = (cm3) vp9Var.a;
        long dialogId = cm3Var.getDialogId();
        boolean C = km3.C(dialogId);
        fq3 fq3Var = this.h;
        if (C) {
            cq3 cq3Var = fq3Var.a;
            int i2 = cq3.F3;
            cq3Var.K1(false, cm3Var);
            return;
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) gq3Var.getMessagesController().W.f(dialogId);
        if (dialog == null) {
            return;
        }
        if (!gq3Var.getMessagesController().J2(dialogId, false) && gq3Var.b3 == 0) {
            i = ((e) gq3Var).currentAccount;
            if (yxa.m(i) == 1) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Long.valueOf(dialogId));
                gq3Var.S2 = (dialog.unread_count > 0 || dialog.unread_mark) ? 1 : 0;
                gq3Var.S4(arrayList, 101, true, false, null);
                return;
            }
        }
        if (hh2.Y(gq3Var.getMessagesController().N0(Long.valueOf(-dialogId)))) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Long.valueOf(dialogId));
            gq3Var.S4(arrayList2, j38.v1, true, false, null);
            return;
        }
        gq3Var.b1 = cm3Var;
        at1 at1Var = new at1((Object) this, (Object) dialog, fq3Var.d.b(), vp9Var.b(), (byte) 4);
        gq3Var.c5(true, true);
        if (Utilities.b.nextInt(1000) != 1) {
            at1Var.run();
            return;
        }
        kb8 kb8Var = gq3Var.a1;
        if (kb8Var == null) {
            cq3 cq3Var2 = fq3Var.a;
            kb8Var = new kb8();
            kb8Var.a = new Paint(1);
            Paint paint = new Paint(1);
            kb8Var.b = paint;
            kb8Var.e = 0L;
            kb8Var.f = new RectF();
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(cn.M(2.0f));
            kb8Var.c = cq3Var2;
            gq3Var.a1 = kb8Var;
        }
        kb8Var.d = at1Var;
        kb8Var.h = 0.0f;
        kb8Var.g = 0.0f;
        kb8Var.e = System.currentTimeMillis();
        kb8Var.c.invalidate();
    }
}
