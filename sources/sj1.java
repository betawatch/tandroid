// default package

import android.app.Activity;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class sj1 extends LinearLayout {
    public static final /* synthetic */ int y = 0;
    public final int a;
    public final oj1 b;
    public final rj1 c;
    public final yc d;
    public final long e;
    public final bj1 f;
    public String h;
    public final ArrayList n;
    public final ArrayList r;
    public String s;
    public final boolean[] w;
    public final /* synthetic */ wj1 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sj1(wj1 wj1Var, Activity activity, int i, long j, int i2, bj1 bj1Var, atb atbVar) {
        super(activity);
        this.x = wj1Var;
        this.h = "";
        this.n = new ArrayList();
        this.r = new ArrayList();
        this.s = "";
        this.w = new boolean[]{false, false};
        this.a = i;
        this.e = j;
        this.f = bj1Var;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        oj1 oj1Var = new oj1(this, activity, atbVar, wj1Var);
        this.b = oj1Var;
        rj1 rj1Var = new rj1(this, activity, i, j, i2, atbVar);
        this.c = rj1Var;
        oj1Var.setAdapter(rj1Var);
        aoc k = oj1Var.k(-2, true);
        j15 j15Var = wj1Var.d1;
        if (j15Var != null) {
            j15Var.c(oj1Var);
        }
        yc ycVar = new yc((byte) 8, activity, this);
        this.d = ycVar;
        ycVar.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
        ycVar.addView(k, vxe.e(-1, 48, 48));
        addView(oj1Var, vxe.o(-1, -1));
        c(1);
        c(0);
    }

    public final boolean a() {
        return (this.n.isEmpty() && this.r.isEmpty()) ? false : true;
    }

    public final boolean b(int i) {
        boolean isEmpty;
        if (i == 1) {
            isEmpty = this.n.isEmpty();
        } else {
            if (i != 0) {
                return false;
            }
            isEmpty = this.r.isEmpty();
        }
        return !isEmpty;
    }

    public final void c(final int i) {
        boolean[] zArr = this.w;
        if (zArr[i]) {
            return;
        }
        final boolean a = a();
        final boolean b = b(i);
        long j = this.e;
        wj1 wj1Var = this.x;
        int i2 = this.a;
        if (i == 1) {
            if (this.h == null || !wj1Var.b1) {
                return;
            }
            zArr[i] = true;
            TL_stars.TL_payments_getStarsTransactions tL_payments_getStarsTransactions = new TL_stars.TL_payments_getStarsTransactions();
            tL_payments_getStarsTransactions.ton = true;
            tL_payments_getStarsTransactions.peer = fg7.s1(i2).j1(j);
            tL_payments_getStarsTransactions.offset = this.h;
            tL_payments_getStarsTransactions.limit = this.n.isEmpty() ? 5 : 20;
            final byte b2 = 0;
            ConnectionsManager.getInstance(i2).sendRequest(tL_payments_getStarsTransactions, new RequestDelegate(this) { // from class: mj1
                public final /* synthetic */ sj1 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    switch (b2) {
                        case 0:
                            final byte b3 = 1;
                            final sj1 sj1Var = this.b;
                            final int i3 = i;
                            final boolean z = a;
                            final boolean z2 = b;
                            gl.d3(new Runnable() { // from class: nj1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    bj1 bj1Var;
                                    bj1 bj1Var2;
                                    byte b4 = b3;
                                    boolean z3 = z2;
                                    boolean z4 = z;
                                    TLRPC.TL_error tL_error2 = tL_error;
                                    int i4 = i3;
                                    TLObject tLObject2 = tLObject;
                                    sj1 sj1Var2 = sj1Var;
                                    switch (b4) {
                                        case 0:
                                            int i5 = sj1Var2.a;
                                            if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                                                fg7.s1(i5).j4(starsStatus.users, false);
                                                fg7.s1(i5).c4(starsStatus.chats, false);
                                                sj1Var2.r.addAll(starsStatus.history);
                                                sj1Var2.s = starsStatus.next_offset;
                                                sj1Var2.w[i4] = false;
                                                sj1Var2.d();
                                            } else if (tL_error2 != null) {
                                                p31.e0(tL_error2);
                                            }
                                            if (sj1Var2.a() != z4 && (bj1Var = sj1Var2.f) != null) {
                                                bj1Var.run();
                                            }
                                            if (sj1Var2.b(i4) != z3) {
                                                sj1Var2.e();
                                                break;
                                            }
                                            break;
                                        default:
                                            int i6 = sj1Var2.a;
                                            if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                TL_stars.StarsStatus starsStatus2 = (TL_stars.StarsStatus) tLObject2;
                                                fg7.s1(i6).j4(starsStatus2.users, false);
                                                fg7.s1(i6).c4(starsStatus2.chats, false);
                                                sj1Var2.n.addAll(starsStatus2.history);
                                                sj1Var2.h = starsStatus2.next_offset;
                                                sj1Var2.w[i4] = false;
                                                sj1Var2.d();
                                            } else if (tL_error2 != null) {
                                                p31.e0(tL_error2);
                                            }
                                            if (sj1Var2.a() != z4 && (bj1Var2 = sj1Var2.f) != null) {
                                                bj1Var2.run();
                                            }
                                            if (sj1Var2.b(i4) != z3) {
                                                sj1Var2.e();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b4 = 0;
                            final sj1 sj1Var2 = this.b;
                            final int i4 = i;
                            final boolean z3 = a;
                            final boolean z4 = b;
                            gl.d3(new Runnable() { // from class: nj1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    bj1 bj1Var;
                                    bj1 bj1Var2;
                                    byte b42 = b4;
                                    boolean z32 = z4;
                                    boolean z42 = z3;
                                    TLRPC.TL_error tL_error2 = tL_error;
                                    int i42 = i4;
                                    TLObject tLObject2 = tLObject;
                                    sj1 sj1Var22 = sj1Var2;
                                    switch (b42) {
                                        case 0:
                                            int i5 = sj1Var22.a;
                                            if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                                                fg7.s1(i5).j4(starsStatus.users, false);
                                                fg7.s1(i5).c4(starsStatus.chats, false);
                                                sj1Var22.r.addAll(starsStatus.history);
                                                sj1Var22.s = starsStatus.next_offset;
                                                sj1Var22.w[i42] = false;
                                                sj1Var22.d();
                                            } else if (tL_error2 != null) {
                                                p31.e0(tL_error2);
                                            }
                                            if (sj1Var22.a() != z42 && (bj1Var = sj1Var22.f) != null) {
                                                bj1Var.run();
                                            }
                                            if (sj1Var22.b(i42) != z32) {
                                                sj1Var22.e();
                                                break;
                                            }
                                            break;
                                        default:
                                            int i6 = sj1Var22.a;
                                            if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                TL_stars.StarsStatus starsStatus2 = (TL_stars.StarsStatus) tLObject2;
                                                fg7.s1(i6).j4(starsStatus2.users, false);
                                                fg7.s1(i6).c4(starsStatus2.chats, false);
                                                sj1Var22.n.addAll(starsStatus2.history);
                                                sj1Var22.h = starsStatus2.next_offset;
                                                sj1Var22.w[i42] = false;
                                                sj1Var22.d();
                                            } else if (tL_error2 != null) {
                                                p31.e0(tL_error2);
                                            }
                                            if (sj1Var22.a() != z42 && (bj1Var2 = sj1Var22.f) != null) {
                                                bj1Var2.run();
                                            }
                                            if (sj1Var22.b(i42) != z32) {
                                                sj1Var22.e();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                    }
                }
            });
            return;
        }
        if (i == 0 && this.s != null && wj1Var.c1) {
            zArr[i] = true;
            TL_stars.TL_payments_getStarsTransactions tL_payments_getStarsTransactions2 = new TL_stars.TL_payments_getStarsTransactions();
            tL_payments_getStarsTransactions2.ton = false;
            tL_payments_getStarsTransactions2.peer = fg7.s1(i2).j1(j);
            tL_payments_getStarsTransactions2.offset = this.s;
            tL_payments_getStarsTransactions2.limit = this.r.isEmpty() ? 5 : 20;
            final byte b3 = 1;
            ConnectionsManager.getInstance(i2).sendRequest(tL_payments_getStarsTransactions2, new RequestDelegate(this) { // from class: mj1
                public final /* synthetic */ sj1 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    switch (b3) {
                        case 0:
                            final byte b32 = 1;
                            final sj1 sj1Var = this.b;
                            final int i3 = i;
                            final boolean z = a;
                            final boolean z2 = b;
                            gl.d3(new Runnable() { // from class: nj1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    bj1 bj1Var;
                                    bj1 bj1Var2;
                                    byte b42 = b32;
                                    boolean z32 = z2;
                                    boolean z42 = z;
                                    TLRPC.TL_error tL_error2 = tL_error;
                                    int i42 = i3;
                                    TLObject tLObject2 = tLObject;
                                    sj1 sj1Var22 = sj1Var;
                                    switch (b42) {
                                        case 0:
                                            int i5 = sj1Var22.a;
                                            if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                                                fg7.s1(i5).j4(starsStatus.users, false);
                                                fg7.s1(i5).c4(starsStatus.chats, false);
                                                sj1Var22.r.addAll(starsStatus.history);
                                                sj1Var22.s = starsStatus.next_offset;
                                                sj1Var22.w[i42] = false;
                                                sj1Var22.d();
                                            } else if (tL_error2 != null) {
                                                p31.e0(tL_error2);
                                            }
                                            if (sj1Var22.a() != z42 && (bj1Var = sj1Var22.f) != null) {
                                                bj1Var.run();
                                            }
                                            if (sj1Var22.b(i42) != z32) {
                                                sj1Var22.e();
                                                break;
                                            }
                                            break;
                                        default:
                                            int i6 = sj1Var22.a;
                                            if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                TL_stars.StarsStatus starsStatus2 = (TL_stars.StarsStatus) tLObject2;
                                                fg7.s1(i6).j4(starsStatus2.users, false);
                                                fg7.s1(i6).c4(starsStatus2.chats, false);
                                                sj1Var22.n.addAll(starsStatus2.history);
                                                sj1Var22.h = starsStatus2.next_offset;
                                                sj1Var22.w[i42] = false;
                                                sj1Var22.d();
                                            } else if (tL_error2 != null) {
                                                p31.e0(tL_error2);
                                            }
                                            if (sj1Var22.a() != z42 && (bj1Var2 = sj1Var22.f) != null) {
                                                bj1Var2.run();
                                            }
                                            if (sj1Var22.b(i42) != z32) {
                                                sj1Var22.e();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b4 = 0;
                            final sj1 sj1Var2 = this.b;
                            final int i4 = i;
                            final boolean z3 = a;
                            final boolean z4 = b;
                            gl.d3(new Runnable() { // from class: nj1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    bj1 bj1Var;
                                    bj1 bj1Var2;
                                    byte b42 = b4;
                                    boolean z32 = z4;
                                    boolean z42 = z3;
                                    TLRPC.TL_error tL_error2 = tL_error;
                                    int i42 = i4;
                                    TLObject tLObject2 = tLObject;
                                    sj1 sj1Var22 = sj1Var2;
                                    switch (b42) {
                                        case 0:
                                            int i5 = sj1Var22.a;
                                            if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                                                fg7.s1(i5).j4(starsStatus.users, false);
                                                fg7.s1(i5).c4(starsStatus.chats, false);
                                                sj1Var22.r.addAll(starsStatus.history);
                                                sj1Var22.s = starsStatus.next_offset;
                                                sj1Var22.w[i42] = false;
                                                sj1Var22.d();
                                            } else if (tL_error2 != null) {
                                                p31.e0(tL_error2);
                                            }
                                            if (sj1Var22.a() != z42 && (bj1Var = sj1Var22.f) != null) {
                                                bj1Var.run();
                                            }
                                            if (sj1Var22.b(i42) != z32) {
                                                sj1Var22.e();
                                                break;
                                            }
                                            break;
                                        default:
                                            int i6 = sj1Var22.a;
                                            if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                TL_stars.StarsStatus starsStatus2 = (TL_stars.StarsStatus) tLObject2;
                                                fg7.s1(i6).j4(starsStatus2.users, false);
                                                fg7.s1(i6).c4(starsStatus2.chats, false);
                                                sj1Var22.n.addAll(starsStatus2.history);
                                                sj1Var22.h = starsStatus2.next_offset;
                                                sj1Var22.w[i42] = false;
                                                sj1Var22.d();
                                            } else if (tL_error2 != null) {
                                                p31.e0(tL_error2);
                                            }
                                            if (sj1Var22.a() != z42 && (bj1Var2 = sj1Var22.f) != null) {
                                                bj1Var2.run();
                                            }
                                            if (sj1Var22.b(i42) != z32) {
                                                sj1Var22.e();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                    }
                }
            });
        }
    }

    public final void d() {
        int i = 0;
        while (true) {
            oj1 oj1Var = this.b;
            if (i >= oj1Var.getViewPages().length) {
                return;
            }
            View view = oj1Var.getViewPages()[i];
            if (view instanceof qj1) {
                qj1 qj1Var = (qj1) view;
                vec vecVar = qj1Var.a;
                vecVar.g3.O(true);
                if (vecVar.canScrollVertically(1)) {
                    for (int i2 = 0; i2 < vecVar.getChildCount(); i2++) {
                        if (!(vecVar.getChildAt(i2) instanceof rm4)) {
                        }
                    }
                }
                qj1Var.e.run();
                break;
            }
            i++;
        }
    }

    public final void e() {
        rj1 rj1Var = this.c;
        ArrayList arrayList = rj1Var.e;
        ArrayList arrayList2 = rj1Var.e;
        int size = arrayList.size();
        oj1 oj1Var = this.b;
        int h = size == 0 ? -1 : rj1Var.h(oj1Var.getCurrentPosition());
        int i = 0;
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            i |= 1 << rj1Var.h(i2);
        }
        rj1Var.i();
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            int h2 = rj1Var.h(i5);
            i3 |= 1 << h2;
            if (h2 == h) {
                i4 = i5;
            }
        }
        if (i == i3) {
            return;
        }
        oj1Var.onTouchEvent(null);
        oj1Var.setPosition(i4);
        oj1Var.J();
        oj1Var.l(false);
        this.x.s();
    }

    public ub9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (currentView instanceof qj1) {
            return ((qj1) currentView).a;
        }
        return null;
    }
}
