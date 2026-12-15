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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class lm3 extends t06 {
    public bh9 e;
    public boolean f;
    public boolean g;
    public final mm3 h;
    public final /* synthetic */ nm3 i;

    public lm3(nm3 nm3Var, mm3 mm3Var) {
        this.i = nm3Var;
        this.h = mm3Var;
    }

    @Override // t06
    public final int b(int i, int i2) {
        if (this.g) {
            return 0;
        }
        return super.b(i, i2);
    }

    @Override // t06
    public final long d(RecyclerView recyclerView, int i, float f, float f2) {
        nm3 nm3Var;
        ji3 ji3Var;
        if (i == 4) {
            return 200L;
        }
        if (i == 8 && (ji3Var = (nm3Var = this.i).Z0) != null) {
            bm.g3(new gd(ji3Var, (byte) 1), this.h.y.e);
            nm3Var.Z0 = null;
        }
        return super.d(recyclerView, i, f, f2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0141, code lost:
    
        if (doa.m(r14) == 4) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x00e5, code lost:
    
        if (doa.m(r14) != 2) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00be, code lost:
    
        if (doa.m(r8) != 5) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00f9, code lost:
    
        if (r14 == 1) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001d, code lost:
    
        if (((org.telegram.ui.ActionBar.ActionBarLayout) r2).v() == false) goto L8;
     */
    @Override // t06
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int f(RecyclerView recyclerView, bh9 bh9Var) {
        dr5 dr5Var;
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
        dr5 dr5Var2;
        mm3 mm3Var = this.h;
        if (!mm3Var.y.k()) {
            nm3 nm3Var = this.i;
            dr5Var = ((e) nm3Var).parentLayout;
            if (dr5Var != null) {
                dr5Var2 = ((e) nm3Var).parentLayout;
            }
            if (!nm3Var.H3.c() && nm3Var.a3 == 0) {
                if (this.f && this.g) {
                    View view = bh9Var.a;
                    if (view instanceof ji3) {
                        ((ji3) view).w = true;
                    }
                    this.f = false;
                    return 0;
                }
                if (!nm3Var.n2 && mm3Var.a() && nm3Var.Y0 == null) {
                    View view2 = bh9Var.a;
                    if (view2 instanceof ji3) {
                        ji3 ji3Var = (ji3) view2;
                        long dialogId = ji3Var.getDialogId();
                        aVar = ((e) nm3Var).actionBar;
                        if (aVar.D(null)) {
                            TLRPC.Dialog dialog2 = (TLRPC.Dialog) nm3Var.getMessagesController().T.f(dialogId);
                            if (nm3Var.a1 && dialog2 != null && nm3Var.I3(dialog2) && !ri3.C(dialogId) && !nm3Var.L3(mm3Var)) {
                                ji3 ji3Var2 = (ji3) bh9Var.a;
                                nm3Var.Z0 = ji3Var2;
                                xyb.h(vxb.X5, nm3Var.getResourceProvider(), ji3Var2);
                                this.g = false;
                                return t06.m(3, 0);
                            }
                        } else {
                            int i9 = nm3Var.T0;
                            try {
                                i9 = mm3Var.d.h;
                            } catch (Exception unused) {
                            }
                            bm3 bm3Var = nm3Var.A0;
                            if (bm3Var != null && bm3Var.getVisibility() == 0) {
                                i8 = ((e) nm3Var).currentAccount;
                            }
                            if (nm3Var.e1) {
                                if (dialogId == nm3Var.getUserConfig().n || dialogId == 777000 || i9 == 7 || i9 == 8) {
                                    i = ((e) nm3Var).currentAccount;
                                }
                                if (nm3Var.getMessagesController().G2(dialogId, false)) {
                                    int i10 = nm3Var.getMessagesController().v2;
                                    int i11 = ij7.w5;
                                }
                                if (nm3Var.Y2 == 0) {
                                    i3 = ((e) nm3Var).currentAccount;
                                    if (dialogId >= 0 || !bf2.Y(ij7.s1(i3).M0(Long.valueOf(-dialogId)))) {
                                        i4 = ((e) nm3Var).currentAccount;
                                        if (doa.m(i4) != 3) {
                                            i5 = ((e) nm3Var).currentAccount;
                                            if (doa.m(i5) != 1) {
                                                i6 = ((e) nm3Var).currentAccount;
                                                if (doa.m(i6) != 0) {
                                                    i7 = ((e) nm3Var).currentAccount;
                                                }
                                            }
                                        }
                                    }
                                    if (!nm3Var.H3.c()) {
                                        z = true;
                                        i2 = ((e) nm3Var).currentAccount;
                                        if (doa.m(i2) == 1 && (dialog = (TLRPC.Dialog) nm3Var.getMessagesController().T.f(dialogId)) != null && nm3Var.I4(mm3Var, dialog) && nm3Var.getMessagesController().s2(dialog)) {
                                            z = false;
                                        }
                                        this.g = false;
                                        this.f = !(z || ri3.C(ji3Var.getDialogId())) || (doa.m1 && ri3.C(ji3Var.getDialogId()));
                                        ji3Var.setSliding(true);
                                        return t06.m(0, 4);
                                    }
                                }
                                z = false;
                                i2 = ((e) nm3Var).currentAccount;
                                if (doa.m(i2) == 1) {
                                    z = false;
                                }
                                this.g = false;
                                this.f = !(z || ri3.C(ji3Var.getDialogId())) || (doa.m1 && ri3.C(ji3Var.getDialogId()));
                                ji3Var.setSliding(true);
                                return t06.m(0, 4);
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }

    @Override // t06
    public final float g(float f) {
        return 3500.0f;
    }

    @Override // t06
    public final float h() {
        return 0.45f;
    }

    @Override // t06
    public final float i(float f) {
        return Float.MAX_VALUE;
    }

    @Override // t06
    public final boolean o(RecyclerView recyclerView, bh9 bh9Var, bh9 bh9Var2) {
        nm3 nm3Var = this.i;
        ArrayList arrayList = nm3Var.c1;
        View view = bh9Var2.a;
        if (view instanceof ji3) {
            long dialogId = ((ji3) view).getDialogId();
            TLRPC.Dialog dialog = (TLRPC.Dialog) nm3Var.getMessagesController().T.f(dialogId);
            if (dialog != null && nm3Var.I3(dialog) && !ri3.C(dialogId)) {
                int b = bh9Var.b();
                int b2 = bh9Var2.b();
                mm3 mm3Var = this.h;
                if (mm3Var.a.getItemAnimator() == null) {
                    mm3Var.a.setItemAnimator(mm3Var.y);
                }
                sk3 sk3Var = mm3Var.d;
                nm3 nm3Var2 = sk3Var.S;
                int i = sk3Var.G;
                ArrayList o3 = nm3Var2.o3(i, sk3Var.h, sk3Var.r, false);
                int H = sk3Var.H(b);
                int H2 = sk3Var.H(b2);
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) o3.get(H);
                TLRPC.Dialog dialog3 = (TLRPC.Dialog) o3.get(H2);
                int i2 = sk3Var.h;
                if (i2 == 7 || i2 == 8) {
                    LongSparseIntArray longSparseIntArray = ij7.s1(i).N[sk3Var.h == 8 ? (char) 1 : (char) 0].j;
                    int i3 = longSparseIntArray.get(dialog2.id);
                    longSparseIntArray.put(dialog2.id, longSparseIntArray.get(dialog3.id));
                    longSparseIntArray.put(dialog3.id, i3);
                } else {
                    int i4 = dialog2.pinnedNum;
                    dialog2.pinnedNum = dialog3.pinnedNum;
                    dialog3.pinnedNum = i4;
                }
                Collections.swap(o3, H, H2);
                sk3Var.S(null);
                int i5 = nm3Var.f0[0].s;
                if (i5 != 7 && i5 != 8) {
                    nm3Var.b1 = true;
                    return true;
                }
                ni7 ni7Var = nm3Var.getMessagesController().N[nm3Var.f0[0].s == 8 ? (char) 1 : (char) 0];
                if (arrayList.contains(ni7Var)) {
                    return true;
                }
                arrayList.add(ni7Var);
                return true;
            }
        }
        return false;
    }

    @Override // t06
    public final void q(bh9 bh9Var, int i) {
        if (bh9Var != null) {
            this.h.a.i1(false);
        }
        this.e = bh9Var;
        if (bh9Var != null) {
            View view = bh9Var.a;
            if (view instanceof ji3) {
                ((ji3) view).w = false;
            }
        }
    }

    @Override // t06
    public final void r(bh9 bh9Var) {
        int i;
        nm3 nm3Var = this.i;
        if (bh9Var == null) {
            nm3Var.Y0 = null;
            return;
        }
        ji3 ji3Var = (ji3) bh9Var.a;
        long dialogId = ji3Var.getDialogId();
        boolean C = ri3.C(dialogId);
        mm3 mm3Var = this.h;
        if (C) {
            jm3 jm3Var = mm3Var.a;
            int i2 = jm3.D3;
            jm3Var.J1(false, ji3Var);
            return;
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) nm3Var.getMessagesController().T.f(dialogId);
        if (dialog == null) {
            return;
        }
        if (!nm3Var.getMessagesController().G2(dialogId, false) && nm3Var.Y2 == 0) {
            i = ((e) nm3Var).currentAccount;
            if (doa.m(i) == 1) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Long.valueOf(dialogId));
                nm3Var.P2 = (dialog.unread_count > 0 || dialog.unread_mark) ? 1 : 0;
                nm3Var.L4(arrayList, 101, true, false, null);
                return;
            }
        }
        if (bf2.Y(nm3Var.getMessagesController().M0(Long.valueOf(-dialogId)))) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Long.valueOf(dialogId));
            nm3Var.L4(arrayList2, ov7.v1, true, false, null);
            return;
        }
        nm3Var.Y0 = ji3Var;
        ir1 ir1Var = new ir1((Object) this, (Object) dialog, mm3Var.d.b(), bh9Var.b(), (byte) 4);
        nm3Var.V4(true, true);
        if (Utilities.b.nextInt(1000) != 1) {
            ir1Var.run();
            return;
        }
        a38 a38Var = nm3Var.X0;
        if (a38Var == null) {
            jm3 jm3Var2 = mm3Var.a;
            a38Var = new a38();
            a38Var.a = new Paint(1);
            Paint paint = new Paint(1);
            a38Var.b = paint;
            a38Var.e = 0L;
            a38Var.f = new RectF();
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(bm.M(2.0f));
            a38Var.c = jm3Var2;
            nm3Var.X0 = a38Var;
        }
        a38Var.d = ir1Var;
        a38Var.h = 0.0f;
        a38Var.g = 0.0f;
        a38Var.e = System.currentTimeMillis();
        a38Var.c.invalidate();
    }
}
