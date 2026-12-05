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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class pl3 extends qy5 {
    public ue9 e;
    public boolean f;
    public boolean g;
    public final ql3 h;
    public final /* synthetic */ rl3 i;

    public pl3(rl3 rl3Var, ql3 ql3Var) {
        this.i = rl3Var;
        this.h = ql3Var;
    }

    @Override // qy5
    public final int b(int i, int i2) {
        if (this.g) {
            return 0;
        }
        return super.b(i, i2);
    }

    @Override // qy5
    public final long d(RecyclerView recyclerView, int i, float f, float f2) {
        rl3 rl3Var;
        mh3 mh3Var;
        if (i == 4) {
            return 200L;
        }
        if (i == 8 && (mh3Var = (rl3Var = this.i).Z0) != null) {
            pl.f3(new dd(mh3Var, (byte) 1), this.h.y.e);
            rl3Var.Z0 = null;
        }
        return super.d(recyclerView, i, f, f2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0141, code lost:
    
        if (tla.m(r14) == 4) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x00e5, code lost:
    
        if (tla.m(r14) != 2) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00be, code lost:
    
        if (tla.m(r8) != 5) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00f9, code lost:
    
        if (r14 == 1) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001d, code lost:
    
        if (((org.telegram.ui.ActionBar.ActionBarLayout) r2).w() == false) goto L8;
     */
    @Override // qy5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int f(RecyclerView recyclerView, ue9 ue9Var) {
        zo5 zo5Var;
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
        zo5 zo5Var2;
        ql3 ql3Var = this.h;
        if (!ql3Var.y.k()) {
            rl3 rl3Var = this.i;
            zo5Var = ((e) rl3Var).parentLayout;
            if (zo5Var != null) {
                zo5Var2 = ((e) rl3Var).parentLayout;
            }
            if (!rl3Var.H3.c() && rl3Var.a3 == 0) {
                if (this.f && this.g) {
                    View view = ue9Var.a;
                    if (view instanceof mh3) {
                        ((mh3) view).x = true;
                    }
                    this.f = false;
                    return 0;
                }
                if (!rl3Var.n2 && ql3Var.a() && rl3Var.Y0 == null) {
                    View view2 = ue9Var.a;
                    if (view2 instanceof mh3) {
                        mh3 mh3Var = (mh3) view2;
                        long dialogId = mh3Var.getDialogId();
                        aVar = ((e) rl3Var).actionBar;
                        if (aVar.D(null)) {
                            TLRPC.Dialog dialog2 = (TLRPC.Dialog) rl3Var.getMessagesController().T.f(dialogId);
                            if (rl3Var.a1 && dialog2 != null && rl3Var.H3(dialog2) && !uh3.C(dialogId) && !rl3Var.K3(ql3Var)) {
                                mh3 mh3Var2 = (mh3) ue9Var.a;
                                rl3Var.Z0 = mh3Var2;
                                jwb.h(lvb.d6, rl3Var.getResourceProvider(), mh3Var2);
                                this.g = false;
                                return qy5.m(3, 0);
                            }
                        } else {
                            int i9 = rl3Var.T0;
                            try {
                                i9 = ql3Var.d.h;
                            } catch (Exception unused) {
                            }
                            fl3 fl3Var = rl3Var.A0;
                            if (fl3Var != null && fl3Var.getVisibility() == 0) {
                                i8 = ((e) rl3Var).currentAccount;
                            }
                            if (rl3Var.e1) {
                                if (dialogId == rl3Var.getUserConfig().n || dialogId == 777000 || i9 == 7 || i9 == 8) {
                                    i = ((e) rl3Var).currentAccount;
                                }
                                if (rl3Var.getMessagesController().G2(dialogId, false)) {
                                    int i10 = rl3Var.getMessagesController().v2;
                                    int i11 = kh7.u5;
                                }
                                if (rl3Var.Y2 == 0) {
                                    i3 = ((e) rl3Var).currentAccount;
                                    if (dialogId >= 0 || !ne2.Y(kh7.s1(i3).M0(Long.valueOf(-dialogId)))) {
                                        i4 = ((e) rl3Var).currentAccount;
                                        if (tla.m(i4) != 3) {
                                            i5 = ((e) rl3Var).currentAccount;
                                            if (tla.m(i5) != 1) {
                                                i6 = ((e) rl3Var).currentAccount;
                                                if (tla.m(i6) != 0) {
                                                    i7 = ((e) rl3Var).currentAccount;
                                                }
                                            }
                                        }
                                    }
                                    if (!rl3Var.H3.c()) {
                                        z = true;
                                        i2 = ((e) rl3Var).currentAccount;
                                        if (tla.m(i2) == 1 && (dialog = (TLRPC.Dialog) rl3Var.getMessagesController().T.f(dialogId)) != null && rl3Var.H4(ql3Var, dialog) && rl3Var.getMessagesController().s2(dialog)) {
                                            z = false;
                                        }
                                        this.g = false;
                                        this.f = !(z || uh3.C(mh3Var.getDialogId())) || (tla.l1 && uh3.C(mh3Var.getDialogId()));
                                        mh3Var.setSliding(true);
                                        return qy5.m(0, 4);
                                    }
                                }
                                z = false;
                                i2 = ((e) rl3Var).currentAccount;
                                if (tla.m(i2) == 1) {
                                    z = false;
                                }
                                this.g = false;
                                this.f = !(z || uh3.C(mh3Var.getDialogId())) || (tla.l1 && uh3.C(mh3Var.getDialogId()));
                                mh3Var.setSliding(true);
                                return qy5.m(0, 4);
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }

    @Override // qy5
    public final float g(float f) {
        return 3500.0f;
    }

    @Override // qy5
    public final float h() {
        return 0.45f;
    }

    @Override // qy5
    public final float i(float f) {
        return Float.MAX_VALUE;
    }

    @Override // qy5
    public final boolean o(RecyclerView recyclerView, ue9 ue9Var, ue9 ue9Var2) {
        rl3 rl3Var = this.i;
        ArrayList arrayList = rl3Var.c1;
        View view = ue9Var2.a;
        if (view instanceof mh3) {
            long dialogId = ((mh3) view).getDialogId();
            TLRPC.Dialog dialog = (TLRPC.Dialog) rl3Var.getMessagesController().T.f(dialogId);
            if (dialog != null && rl3Var.H3(dialog) && !uh3.C(dialogId)) {
                int b = ue9Var.b();
                int b2 = ue9Var2.b();
                ql3 ql3Var = this.h;
                if (ql3Var.a.getItemAnimator() == null) {
                    ql3Var.a.setItemAnimator(ql3Var.y);
                }
                wj3 wj3Var = ql3Var.d;
                rl3 rl3Var2 = wj3Var.S;
                int i = wj3Var.G;
                ArrayList o3 = rl3Var2.o3(i, wj3Var.h, wj3Var.r, false);
                int H = wj3Var.H(b);
                int H2 = wj3Var.H(b2);
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) o3.get(H);
                TLRPC.Dialog dialog3 = (TLRPC.Dialog) o3.get(H2);
                int i2 = wj3Var.h;
                if (i2 == 7 || i2 == 8) {
                    LongSparseIntArray longSparseIntArray = kh7.s1(i).N[wj3Var.h == 8 ? (char) 1 : (char) 0].j;
                    int i3 = longSparseIntArray.get(dialog2.id);
                    longSparseIntArray.put(dialog2.id, longSparseIntArray.get(dialog3.id));
                    longSparseIntArray.put(dialog3.id, i3);
                } else {
                    int i4 = dialog2.pinnedNum;
                    dialog2.pinnedNum = dialog3.pinnedNum;
                    dialog3.pinnedNum = i4;
                }
                Collections.swap(o3, H, H2);
                wj3Var.S(null);
                int i5 = rl3Var.f0[0].s;
                if (i5 != 7 && i5 != 8) {
                    rl3Var.b1 = true;
                    return true;
                }
                qg7 qg7Var = rl3Var.getMessagesController().N[rl3Var.f0[0].s == 8 ? (char) 1 : (char) 0];
                if (arrayList.contains(qg7Var)) {
                    return true;
                }
                arrayList.add(qg7Var);
                return true;
            }
        }
        return false;
    }

    @Override // qy5
    public final void q(ue9 ue9Var, int i) {
        if (ue9Var != null) {
            this.h.a.h1(false);
        }
        this.e = ue9Var;
        if (ue9Var != null) {
            View view = ue9Var.a;
            if (view instanceof mh3) {
                ((mh3) view).x = false;
            }
        }
    }

    @Override // qy5
    public final void r(ue9 ue9Var) {
        int i;
        rl3 rl3Var = this.i;
        if (ue9Var == null) {
            rl3Var.Y0 = null;
            return;
        }
        mh3 mh3Var = (mh3) ue9Var.a;
        long dialogId = mh3Var.getDialogId();
        boolean C = uh3.C(dialogId);
        ql3 ql3Var = this.h;
        if (C) {
            nl3 nl3Var = ql3Var.a;
            int i2 = nl3.C3;
            nl3Var.I1(false, mh3Var);
            return;
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) rl3Var.getMessagesController().T.f(dialogId);
        if (dialog == null) {
            return;
        }
        if (!rl3Var.getMessagesController().G2(dialogId, false) && rl3Var.Y2 == 0) {
            i = ((e) rl3Var).currentAccount;
            if (tla.m(i) == 1) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Long.valueOf(dialogId));
                rl3Var.P2 = (dialog.unread_count > 0 || dialog.unread_mark) ? 1 : 0;
                rl3Var.K4(arrayList, 101, true, false, null);
                return;
            }
        }
        if (ne2.Y(rl3Var.getMessagesController().M0(Long.valueOf(-dialogId)))) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Long.valueOf(dialogId));
            rl3Var.K4(arrayList2, rt7.v1, true, false, null);
            return;
        }
        rl3Var.Y0 = mh3Var;
        br1 br1Var = new br1((Object) this, (Object) dialog, ql3Var.d.b(), ue9Var.b(), (byte) 4);
        rl3Var.U4(true, true);
        if (Utilities.b.nextInt(1000) != 1) {
            br1Var.run();
            return;
        }
        x08 x08Var = rl3Var.X0;
        if (x08Var == null) {
            nl3 nl3Var2 = ql3Var.a;
            x08Var = new x08();
            x08Var.a = new Paint(1);
            Paint paint = new Paint(1);
            x08Var.b = paint;
            x08Var.e = 0L;
            x08Var.f = new RectF();
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(pl.M(2.0f));
            x08Var.c = nl3Var2;
            rl3Var.X0 = x08Var;
        }
        x08Var.d = br1Var;
        x08Var.h = 0.0f;
        x08Var.g = 0.0f;
        x08Var.e = System.currentTimeMillis();
        x08Var.c.invalidate();
    }
}
