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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class fk1 extends LinearLayout {
    public static final /* synthetic */ int y = 0;
    public final int a;
    public final bk1 b;
    public final ek1 c;
    public final hd d;
    public final long e;
    public final oj1 f;
    public String h;
    public final ArrayList n;
    public final ArrayList r;
    public String s;
    public final boolean[] w;
    public final /* synthetic */ jk1 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fk1(jk1 jk1Var, Activity activity, int i, long j, int i2, oj1 oj1Var, hvb hvbVar) {
        super(activity);
        this.x = jk1Var;
        this.h = "";
        this.n = new ArrayList();
        this.r = new ArrayList();
        this.s = "";
        this.w = new boolean[]{false, false};
        this.a = i;
        this.e = j;
        this.f = oj1Var;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        bk1 bk1Var = new bk1(this, activity, hvbVar, jk1Var);
        this.b = bk1Var;
        ek1 ek1Var = new ek1(this, activity, i, j, i2, hvbVar);
        this.c = ek1Var;
        bk1Var.setAdapter(ek1Var);
        lqc k = bk1Var.k(-2, true);
        n25 n25Var = jk1Var.d1;
        if (n25Var != null) {
            n25Var.c(bk1Var);
        }
        hd hdVar = new hd((byte) 8, activity, this);
        this.d = hdVar;
        hdVar.setPadding(pl.M(4.0f), pl.M(4.0f), pl.M(4.0f), pl.M(4.0f));
        hdVar.addView(k, j0f.e(-1, 48, 48));
        addView(bk1Var, j0f.o(-1, -1));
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
        jk1 jk1Var = this.x;
        int i2 = this.a;
        if (i == 1) {
            if (this.h == null || !jk1Var.b1) {
                return;
            }
            zArr[i] = true;
            TL_stars.TL_payments_getStarsTransactions tL_payments_getStarsTransactions = new TL_stars.TL_payments_getStarsTransactions();
            tL_payments_getStarsTransactions.ton = true;
            tL_payments_getStarsTransactions.peer = kh7.s1(i2).j1(j);
            tL_payments_getStarsTransactions.offset = this.h;
            tL_payments_getStarsTransactions.limit = this.n.isEmpty() ? 5 : 20;
            final byte b2 = 0;
            ConnectionsManager.getInstance(i2).sendRequest(tL_payments_getStarsTransactions, new RequestDelegate(this) { // from class: zj1
                public final /* synthetic */ fk1 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    switch (b2) {
                        case 0:
                            final byte b3 = 1;
                            final fk1 fk1Var = this.b;
                            final int i3 = i;
                            final boolean z = a;
                            final boolean z2 = b;
                            pl.e3(new Runnable() { // from class: ak1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    oj1 oj1Var;
                                    oj1 oj1Var2;
                                    byte b4 = b3;
                                    boolean z3 = z2;
                                    boolean z4 = z;
                                    TLRPC.TL_error tL_error2 = tL_error;
                                    int i4 = i3;
                                    TLObject tLObject2 = tLObject;
                                    fk1 fk1Var2 = fk1Var;
                                    switch (b4) {
                                        case 0:
                                            int i5 = fk1Var2.a;
                                            if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                                                kh7.s1(i5).k4(starsStatus.users, false);
                                                kh7.s1(i5).d4(starsStatus.chats, false);
                                                fk1Var2.r.addAll(starsStatus.history);
                                                fk1Var2.s = starsStatus.next_offset;
                                                fk1Var2.w[i4] = false;
                                                fk1Var2.d();
                                            } else if (tL_error2 != null) {
                                                c41.e0(tL_error2);
                                            }
                                            if (fk1Var2.a() != z4 && (oj1Var = fk1Var2.f) != null) {
                                                oj1Var.run();
                                            }
                                            if (fk1Var2.b(i4) != z3) {
                                                fk1Var2.e();
                                                break;
                                            }
                                            break;
                                        default:
                                            int i6 = fk1Var2.a;
                                            if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                TL_stars.StarsStatus starsStatus2 = (TL_stars.StarsStatus) tLObject2;
                                                kh7.s1(i6).k4(starsStatus2.users, false);
                                                kh7.s1(i6).d4(starsStatus2.chats, false);
                                                fk1Var2.n.addAll(starsStatus2.history);
                                                fk1Var2.h = starsStatus2.next_offset;
                                                fk1Var2.w[i4] = false;
                                                fk1Var2.d();
                                            } else if (tL_error2 != null) {
                                                c41.e0(tL_error2);
                                            }
                                            if (fk1Var2.a() != z4 && (oj1Var2 = fk1Var2.f) != null) {
                                                oj1Var2.run();
                                            }
                                            if (fk1Var2.b(i4) != z3) {
                                                fk1Var2.e();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b4 = 0;
                            final fk1 fk1Var2 = this.b;
                            final int i4 = i;
                            final boolean z3 = a;
                            final boolean z4 = b;
                            pl.e3(new Runnable() { // from class: ak1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    oj1 oj1Var;
                                    oj1 oj1Var2;
                                    byte b42 = b4;
                                    boolean z32 = z4;
                                    boolean z42 = z3;
                                    TLRPC.TL_error tL_error2 = tL_error;
                                    int i42 = i4;
                                    TLObject tLObject2 = tLObject;
                                    fk1 fk1Var22 = fk1Var2;
                                    switch (b42) {
                                        case 0:
                                            int i5 = fk1Var22.a;
                                            if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                                                kh7.s1(i5).k4(starsStatus.users, false);
                                                kh7.s1(i5).d4(starsStatus.chats, false);
                                                fk1Var22.r.addAll(starsStatus.history);
                                                fk1Var22.s = starsStatus.next_offset;
                                                fk1Var22.w[i42] = false;
                                                fk1Var22.d();
                                            } else if (tL_error2 != null) {
                                                c41.e0(tL_error2);
                                            }
                                            if (fk1Var22.a() != z42 && (oj1Var = fk1Var22.f) != null) {
                                                oj1Var.run();
                                            }
                                            if (fk1Var22.b(i42) != z32) {
                                                fk1Var22.e();
                                                break;
                                            }
                                            break;
                                        default:
                                            int i6 = fk1Var22.a;
                                            if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                TL_stars.StarsStatus starsStatus2 = (TL_stars.StarsStatus) tLObject2;
                                                kh7.s1(i6).k4(starsStatus2.users, false);
                                                kh7.s1(i6).d4(starsStatus2.chats, false);
                                                fk1Var22.n.addAll(starsStatus2.history);
                                                fk1Var22.h = starsStatus2.next_offset;
                                                fk1Var22.w[i42] = false;
                                                fk1Var22.d();
                                            } else if (tL_error2 != null) {
                                                c41.e0(tL_error2);
                                            }
                                            if (fk1Var22.a() != z42 && (oj1Var2 = fk1Var22.f) != null) {
                                                oj1Var2.run();
                                            }
                                            if (fk1Var22.b(i42) != z32) {
                                                fk1Var22.e();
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
        if (i == 0 && this.s != null && jk1Var.c1) {
            zArr[i] = true;
            TL_stars.TL_payments_getStarsTransactions tL_payments_getStarsTransactions2 = new TL_stars.TL_payments_getStarsTransactions();
            tL_payments_getStarsTransactions2.ton = false;
            tL_payments_getStarsTransactions2.peer = kh7.s1(i2).j1(j);
            tL_payments_getStarsTransactions2.offset = this.s;
            tL_payments_getStarsTransactions2.limit = this.r.isEmpty() ? 5 : 20;
            final byte b3 = 1;
            ConnectionsManager.getInstance(i2).sendRequest(tL_payments_getStarsTransactions2, new RequestDelegate(this) { // from class: zj1
                public final /* synthetic */ fk1 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    switch (b3) {
                        case 0:
                            final byte b32 = 1;
                            final fk1 fk1Var = this.b;
                            final int i3 = i;
                            final boolean z = a;
                            final boolean z2 = b;
                            pl.e3(new Runnable() { // from class: ak1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    oj1 oj1Var;
                                    oj1 oj1Var2;
                                    byte b42 = b32;
                                    boolean z32 = z2;
                                    boolean z42 = z;
                                    TLRPC.TL_error tL_error2 = tL_error;
                                    int i42 = i3;
                                    TLObject tLObject2 = tLObject;
                                    fk1 fk1Var22 = fk1Var;
                                    switch (b42) {
                                        case 0:
                                            int i5 = fk1Var22.a;
                                            if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                                                kh7.s1(i5).k4(starsStatus.users, false);
                                                kh7.s1(i5).d4(starsStatus.chats, false);
                                                fk1Var22.r.addAll(starsStatus.history);
                                                fk1Var22.s = starsStatus.next_offset;
                                                fk1Var22.w[i42] = false;
                                                fk1Var22.d();
                                            } else if (tL_error2 != null) {
                                                c41.e0(tL_error2);
                                            }
                                            if (fk1Var22.a() != z42 && (oj1Var = fk1Var22.f) != null) {
                                                oj1Var.run();
                                            }
                                            if (fk1Var22.b(i42) != z32) {
                                                fk1Var22.e();
                                                break;
                                            }
                                            break;
                                        default:
                                            int i6 = fk1Var22.a;
                                            if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                TL_stars.StarsStatus starsStatus2 = (TL_stars.StarsStatus) tLObject2;
                                                kh7.s1(i6).k4(starsStatus2.users, false);
                                                kh7.s1(i6).d4(starsStatus2.chats, false);
                                                fk1Var22.n.addAll(starsStatus2.history);
                                                fk1Var22.h = starsStatus2.next_offset;
                                                fk1Var22.w[i42] = false;
                                                fk1Var22.d();
                                            } else if (tL_error2 != null) {
                                                c41.e0(tL_error2);
                                            }
                                            if (fk1Var22.a() != z42 && (oj1Var2 = fk1Var22.f) != null) {
                                                oj1Var2.run();
                                            }
                                            if (fk1Var22.b(i42) != z32) {
                                                fk1Var22.e();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b4 = 0;
                            final fk1 fk1Var2 = this.b;
                            final int i4 = i;
                            final boolean z3 = a;
                            final boolean z4 = b;
                            pl.e3(new Runnable() { // from class: ak1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    oj1 oj1Var;
                                    oj1 oj1Var2;
                                    byte b42 = b4;
                                    boolean z32 = z4;
                                    boolean z42 = z3;
                                    TLRPC.TL_error tL_error2 = tL_error;
                                    int i42 = i4;
                                    TLObject tLObject2 = tLObject;
                                    fk1 fk1Var22 = fk1Var2;
                                    switch (b42) {
                                        case 0:
                                            int i5 = fk1Var22.a;
                                            if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                                                kh7.s1(i5).k4(starsStatus.users, false);
                                                kh7.s1(i5).d4(starsStatus.chats, false);
                                                fk1Var22.r.addAll(starsStatus.history);
                                                fk1Var22.s = starsStatus.next_offset;
                                                fk1Var22.w[i42] = false;
                                                fk1Var22.d();
                                            } else if (tL_error2 != null) {
                                                c41.e0(tL_error2);
                                            }
                                            if (fk1Var22.a() != z42 && (oj1Var = fk1Var22.f) != null) {
                                                oj1Var.run();
                                            }
                                            if (fk1Var22.b(i42) != z32) {
                                                fk1Var22.e();
                                                break;
                                            }
                                            break;
                                        default:
                                            int i6 = fk1Var22.a;
                                            if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                TL_stars.StarsStatus starsStatus2 = (TL_stars.StarsStatus) tLObject2;
                                                kh7.s1(i6).k4(starsStatus2.users, false);
                                                kh7.s1(i6).d4(starsStatus2.chats, false);
                                                fk1Var22.n.addAll(starsStatus2.history);
                                                fk1Var22.h = starsStatus2.next_offset;
                                                fk1Var22.w[i42] = false;
                                                fk1Var22.d();
                                            } else if (tL_error2 != null) {
                                                c41.e0(tL_error2);
                                            }
                                            if (fk1Var22.a() != z42 && (oj1Var2 = fk1Var22.f) != null) {
                                                oj1Var2.run();
                                            }
                                            if (fk1Var22.b(i42) != z32) {
                                                fk1Var22.e();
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
            bk1 bk1Var = this.b;
            if (i >= bk1Var.getViewPages().length) {
                return;
            }
            View view = bk1Var.getViewPages()[i];
            if (view instanceof dk1) {
                dk1 dk1Var = (dk1) view;
                fhc fhcVar = dk1Var.a;
                fhcVar.g3.O(true);
                if (fhcVar.canScrollVertically(1)) {
                    for (int i2 = 0; i2 < fhcVar.getChildCount(); i2++) {
                        if (!(fhcVar.getChildAt(i2) instanceof vn4)) {
                        }
                    }
                }
                dk1Var.e.run();
                break;
            }
            i++;
        }
    }

    public final void e() {
        ek1 ek1Var = this.c;
        ArrayList arrayList = ek1Var.e;
        ArrayList arrayList2 = ek1Var.e;
        int size = arrayList.size();
        bk1 bk1Var = this.b;
        int h = size == 0 ? -1 : ek1Var.h(bk1Var.getCurrentPosition());
        int i = 0;
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            i |= 1 << ek1Var.h(i2);
        }
        ek1Var.i();
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            int h2 = ek1Var.h(i5);
            i3 |= 1 << h2;
            if (h2 == h) {
                i4 = i5;
            }
        }
        if (i == i3) {
            return;
        }
        bk1Var.onTouchEvent(null);
        bk1Var.setPosition(i4);
        bk1Var.I();
        bk1Var.l(false);
        this.x.s();
    }

    public td9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (currentView instanceof dk1) {
            return ((dk1) currentView).a;
        }
        return null;
    }
}
