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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class mm3 extends j16 {
    public cj9 e;
    public boolean f;
    public boolean g;
    public final nm3 h;
    public final /* synthetic */ om3 i;

    public mm3(om3 om3Var, nm3 nm3Var) {
        this.i = om3Var;
        this.h = nm3Var;
    }

    @Override // j16
    public final int b(int i, int i2) {
        if (this.g) {
            return 0;
        }
        return super.b(i, i2);
    }

    @Override // j16
    public final long d(RecyclerView recyclerView, int i, float f, float f2) {
        om3 om3Var;
        ii3 ii3Var;
        if (i == 4) {
            return 200L;
        }
        if (i == 8 && (ii3Var = (om3Var = this.i).Z0) != null) {
            bm.h3(new gd(ii3Var, (byte) 1), this.h.y.e);
            om3Var.Z0 = null;
        }
        return super.d(recyclerView, i, f, f2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0141, code lost:
    
        if (hqa.m(r14) == 4) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x00e5, code lost:
    
        if (hqa.m(r14) != 2) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00be, code lost:
    
        if (hqa.m(r8) != 5) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00f9, code lost:
    
        if (r14 == 1) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001d, code lost:
    
        if (((org.telegram.ui.ActionBar.ActionBarLayout) r2).v() == false) goto L8;
     */
    @Override // j16
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int f(RecyclerView recyclerView, cj9 cj9Var) {
        tr5 tr5Var;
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
        tr5 tr5Var2;
        nm3 nm3Var = this.h;
        if (!nm3Var.y.k()) {
            om3 om3Var = this.i;
            tr5Var = ((e) om3Var).parentLayout;
            if (tr5Var != null) {
                tr5Var2 = ((e) om3Var).parentLayout;
            }
            if (!om3Var.H3.c() && om3Var.a3 == 0) {
                if (this.f && this.g) {
                    View view = cj9Var.a;
                    if (view instanceof ii3) {
                        ((ii3) view).w = true;
                    }
                    this.f = false;
                    return 0;
                }
                if (!om3Var.n2 && nm3Var.a() && om3Var.Y0 == null) {
                    View view2 = cj9Var.a;
                    if (view2 instanceof ii3) {
                        ii3 ii3Var = (ii3) view2;
                        long dialogId = ii3Var.getDialogId();
                        aVar = ((e) om3Var).actionBar;
                        if (aVar.D(null)) {
                            TLRPC.Dialog dialog2 = (TLRPC.Dialog) om3Var.getMessagesController().T.f(dialogId);
                            if (om3Var.a1 && dialog2 != null && om3Var.I3(dialog2) && !qi3.C(dialogId) && !om3Var.L3(nm3Var)) {
                                ii3 ii3Var2 = (ii3) cj9Var.a;
                                om3Var.Z0 = ii3Var2;
                                r1c.h(p0c.X5, om3Var.getResourceProvider(), ii3Var2);
                                this.g = false;
                                return j16.m(3, 0);
                            }
                        } else {
                            int i9 = om3Var.T0;
                            try {
                                i9 = nm3Var.d.h;
                            } catch (Exception unused) {
                            }
                            bm3 bm3Var = om3Var.A0;
                            if (bm3Var != null && bm3Var.getVisibility() == 0) {
                                i8 = ((e) om3Var).currentAccount;
                            }
                            if (om3Var.e1) {
                                if (dialogId == om3Var.getUserConfig().n || dialogId == 777000 || i9 == 7 || i9 == 8) {
                                    i = ((e) om3Var).currentAccount;
                                }
                                if (om3Var.getMessagesController().H2(dialogId, false)) {
                                    int i10 = om3Var.getMessagesController().v2;
                                    int i11 = pk7.w5;
                                }
                                if (om3Var.Y2 == 0) {
                                    i3 = ((e) om3Var).currentAccount;
                                    if (dialogId >= 0 || !bf2.Y(pk7.u1(i3).M0(Long.valueOf(-dialogId)))) {
                                        i4 = ((e) om3Var).currentAccount;
                                        if (hqa.m(i4) != 3) {
                                            i5 = ((e) om3Var).currentAccount;
                                            if (hqa.m(i5) != 1) {
                                                i6 = ((e) om3Var).currentAccount;
                                                if (hqa.m(i6) != 0) {
                                                    i7 = ((e) om3Var).currentAccount;
                                                }
                                            }
                                        }
                                    }
                                    if (!om3Var.H3.c()) {
                                        z = true;
                                        i2 = ((e) om3Var).currentAccount;
                                        if (hqa.m(i2) == 1 && (dialog = (TLRPC.Dialog) om3Var.getMessagesController().T.f(dialogId)) != null && om3Var.I4(nm3Var, dialog) && om3Var.getMessagesController().u2(dialog)) {
                                            z = false;
                                        }
                                        this.g = false;
                                        this.f = !(z || qi3.C(ii3Var.getDialogId())) || (hqa.n1 && qi3.C(ii3Var.getDialogId()));
                                        ii3Var.setSliding(true);
                                        return j16.m(0, 4);
                                    }
                                }
                                z = false;
                                i2 = ((e) om3Var).currentAccount;
                                if (hqa.m(i2) == 1) {
                                    z = false;
                                }
                                this.g = false;
                                this.f = !(z || qi3.C(ii3Var.getDialogId())) || (hqa.n1 && qi3.C(ii3Var.getDialogId()));
                                ii3Var.setSliding(true);
                                return j16.m(0, 4);
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }

    @Override // j16
    public final float g(float f) {
        return 3500.0f;
    }

    @Override // j16
    public final float h() {
        return 0.45f;
    }

    @Override // j16
    public final float i(float f) {
        return Float.MAX_VALUE;
    }

    @Override // j16
    public final boolean o(RecyclerView recyclerView, cj9 cj9Var, cj9 cj9Var2) {
        om3 om3Var = this.i;
        ArrayList arrayList = om3Var.c1;
        View view = cj9Var2.a;
        if (view instanceof ii3) {
            long dialogId = ((ii3) view).getDialogId();
            TLRPC.Dialog dialog = (TLRPC.Dialog) om3Var.getMessagesController().T.f(dialogId);
            if (dialog != null && om3Var.I3(dialog) && !qi3.C(dialogId)) {
                int b = cj9Var.b();
                int b2 = cj9Var2.b();
                nm3 nm3Var = this.h;
                if (nm3Var.a.getItemAnimator() == null) {
                    nm3Var.a.setItemAnimator(nm3Var.y);
                }
                sk3 sk3Var = nm3Var.d;
                om3 om3Var2 = sk3Var.S;
                int i = sk3Var.G;
                ArrayList o3 = om3Var2.o3(i, sk3Var.h, sk3Var.r, false);
                int H = sk3Var.H(b);
                int H2 = sk3Var.H(b2);
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) o3.get(H);
                TLRPC.Dialog dialog3 = (TLRPC.Dialog) o3.get(H2);
                int i2 = sk3Var.h;
                if (i2 == 7 || i2 == 8) {
                    LongSparseIntArray longSparseIntArray = pk7.u1(i).N[sk3Var.h == 8 ? (char) 1 : (char) 0].j;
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
                int i5 = om3Var.f0[0].s;
                if (i5 != 7 && i5 != 8) {
                    om3Var.b1 = true;
                    return true;
                }
                vj7 vj7Var = om3Var.getMessagesController().N[om3Var.f0[0].s == 8 ? (char) 1 : (char) 0];
                if (arrayList.contains(vj7Var)) {
                    return true;
                }
                arrayList.add(vj7Var);
                return true;
            }
        }
        return false;
    }

    @Override // j16
    public final void q(cj9 cj9Var, int i) {
        if (cj9Var != null) {
            this.h.a.j1(false);
        }
        this.e = cj9Var;
        if (cj9Var != null) {
            View view = cj9Var.a;
            if (view instanceof ii3) {
                ((ii3) view).w = false;
            }
        }
    }

    @Override // j16
    public final void r(cj9 cj9Var) {
        int i;
        om3 om3Var = this.i;
        if (cj9Var == null) {
            om3Var.Y0 = null;
            return;
        }
        ii3 ii3Var = (ii3) cj9Var.a;
        long dialogId = ii3Var.getDialogId();
        boolean C = qi3.C(dialogId);
        nm3 nm3Var = this.h;
        if (C) {
            km3 km3Var = nm3Var.a;
            int i2 = km3.C3;
            km3Var.K1(false, ii3Var);
            return;
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) om3Var.getMessagesController().T.f(dialogId);
        if (dialog == null) {
            return;
        }
        if (!om3Var.getMessagesController().H2(dialogId, false) && om3Var.Y2 == 0) {
            i = ((e) om3Var).currentAccount;
            if (hqa.m(i) == 1) {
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
            om3Var.L4(arrayList2, xw7.v1, true, false, null);
            return;
        }
        om3Var.Y0 = ii3Var;
        cr1 cr1Var = new cr1(this, dialog, nm3Var.d.b(), cj9Var.b(), (byte) 4);
        om3Var.V4(true, true);
        if (Utilities.b.nextInt(1000) != 1) {
            cr1Var.run();
            return;
        }
        w48 w48Var = om3Var.X0;
        if (w48Var == null) {
            km3 km3Var2 = nm3Var.a;
            w48Var = new w48();
            w48Var.a = new Paint(1);
            Paint paint = new Paint(1);
            w48Var.b = paint;
            w48Var.e = 0L;
            w48Var.f = new RectF();
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(bm.M(2.0f));
            w48Var.c = km3Var2;
            om3Var.X0 = w48Var;
        }
        w48Var.d = cr1Var;
        w48Var.h = 0.0f;
        w48Var.g = 0.0f;
        w48Var.e = System.currentTimeMillis();
        w48Var.c.invalidate();
    }
}
