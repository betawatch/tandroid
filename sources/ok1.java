// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_payments_getStarsTransactions;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ok1 extends LinearLayout {
    public static final /* synthetic */ int E = 0;
    public final int a;
    public final kk1 b;
    public final nk1 c;
    public final kd d;
    public final FrameLayout e;
    public final long f;
    public final wj1 h;
    public String n;
    public final ArrayList r;
    public final ArrayList s;
    public String w;
    public final boolean[] x;
    public final /* synthetic */ sk1 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ok1(sk1 sk1Var, Activity activity, int i, long j, int i2, wj1 wj1Var, k0c k0cVar) {
        super(activity);
        this.y = sk1Var;
        this.n = "";
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = "";
        this.x = new boolean[]{false, false};
        this.a = i;
        this.f = j;
        this.h = wj1Var;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        kk1 kk1Var = new kk1(this, activity, k0cVar, sk1Var);
        this.b = kk1Var;
        nk1 nk1Var = new nk1(this, activity, i, j, i2, k0cVar);
        this.c = nk1Var;
        kk1Var.setAdapter(nk1Var);
        nwc n = kk1Var.n(-2, true);
        x45 x45Var = sk1Var.d1;
        if (x45Var != null) {
            x45Var.c(kk1Var);
        }
        kd kdVar = new kd((byte) 8, activity, this);
        this.d = kdVar;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.e = frameLayout;
        frameLayout.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        n.setWrapContent(true);
        frameLayout.addView(n, o6f.e(-2, 48, 48));
        kdVar.addView(frameLayout, o6f.e(-2, -2, 49));
        addView(kk1Var, o6f.o(-1, -1));
        c(1);
        c(0);
    }

    public final boolean a() {
        return (this.r.isEmpty() && this.s.isEmpty()) ? false : true;
    }

    public final boolean b(int i) {
        boolean isEmpty;
        if (i == 1) {
            isEmpty = this.r.isEmpty();
        } else {
            if (i != 0) {
                return false;
            }
            isEmpty = this.s.isEmpty();
        }
        return !isEmpty;
    }

    public final void c(final int i) {
        boolean[] zArr = this.x;
        if (zArr[i]) {
            return;
        }
        final boolean a = a();
        final boolean b = b(i);
        long j = this.f;
        int i2 = this.a;
        if (i == 1) {
            if (this.n != null) {
                zArr[i] = true;
                TLMethod_payments_getStarsTransactions tLMethod_payments_getStarsTransactions = new TLMethod_payments_getStarsTransactions();
                tLMethod_payments_getStarsTransactions.ton = true;
                tLMethod_payments_getStarsTransactions.peer = pk7.u1(i2).l1(j);
                tLMethod_payments_getStarsTransactions.offset = this.n;
                tLMethod_payments_getStarsTransactions.limit = this.r.isEmpty() ? 5 : 20;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                final byte b2 = 0;
                connectionsManager.sendRequest(tLMethod_payments_getStarsTransactions, new RequestDelegate(this) { // from class: ik1
                    public final /* synthetic */ ok1 b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (b2) {
                            case 0:
                                final byte b3 = 1;
                                final ok1 ok1Var = this.b;
                                final int i3 = i;
                                final boolean z = a;
                                final boolean z2 = b;
                                bm.g3(new Runnable() { // from class: jk1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        wj1 wj1Var;
                                        wj1 wj1Var2;
                                        byte b4 = b3;
                                        boolean z3 = z2;
                                        boolean z4 = z;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        int i4 = i3;
                                        TLObject tLObject2 = tLObject;
                                        ok1 ok1Var2 = ok1Var;
                                        switch (b4) {
                                            case 0:
                                                int i5 = ok1Var2.a;
                                                if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                                                    pk7.u1(i5).m4(starsStatus.users, false);
                                                    pk7.u1(i5).f4(starsStatus.chats, false);
                                                    ok1Var2.s.addAll(starsStatus.history);
                                                    ok1Var2.w = starsStatus.next_offset;
                                                    ok1Var2.x[i4] = false;
                                                    ok1Var2.d();
                                                } else if (tL_error2 != null) {
                                                    j41.e0(tL_error2);
                                                }
                                                if (ok1Var2.a() != z4 && (wj1Var = ok1Var2.h) != null) {
                                                    wj1Var.run();
                                                }
                                                if (ok1Var2.b(i4) != z3) {
                                                    ok1Var2.e();
                                                    break;
                                                }
                                                break;
                                            default:
                                                boolean[] zArr2 = ok1Var2.x;
                                                int i6 = ok1Var2.a;
                                                if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                    TL_stars.StarsStatus starsStatus2 = (TL_stars.StarsStatus) tLObject2;
                                                    pk7.u1(i6).m4(starsStatus2.users, false);
                                                    pk7.u1(i6).f4(starsStatus2.chats, false);
                                                    ok1Var2.r.addAll(starsStatus2.history);
                                                    ok1Var2.n = starsStatus2.next_offset;
                                                    zArr2[i4] = false;
                                                    ok1Var2.d();
                                                } else if (tL_error2 != null) {
                                                    ok1Var2.n = null;
                                                    zArr2[i4] = false;
                                                    if (ok1Var2.y.b1) {
                                                        j41.e0(tL_error2);
                                                    }
                                                }
                                                if (ok1Var2.a() != z4 && (wj1Var2 = ok1Var2.h) != null) {
                                                    wj1Var2.run();
                                                }
                                                if (ok1Var2.b(i4) != z3) {
                                                    ok1Var2.e();
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b4 = 0;
                                final ok1 ok1Var2 = this.b;
                                final int i4 = i;
                                final boolean z3 = a;
                                final boolean z4 = b;
                                bm.g3(new Runnable() { // from class: jk1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        wj1 wj1Var;
                                        wj1 wj1Var2;
                                        byte b42 = b4;
                                        boolean z32 = z4;
                                        boolean z42 = z3;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        int i42 = i4;
                                        TLObject tLObject2 = tLObject;
                                        ok1 ok1Var22 = ok1Var2;
                                        switch (b42) {
                                            case 0:
                                                int i5 = ok1Var22.a;
                                                if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                                                    pk7.u1(i5).m4(starsStatus.users, false);
                                                    pk7.u1(i5).f4(starsStatus.chats, false);
                                                    ok1Var22.s.addAll(starsStatus.history);
                                                    ok1Var22.w = starsStatus.next_offset;
                                                    ok1Var22.x[i42] = false;
                                                    ok1Var22.d();
                                                } else if (tL_error2 != null) {
                                                    j41.e0(tL_error2);
                                                }
                                                if (ok1Var22.a() != z42 && (wj1Var = ok1Var22.h) != null) {
                                                    wj1Var.run();
                                                }
                                                if (ok1Var22.b(i42) != z32) {
                                                    ok1Var22.e();
                                                    break;
                                                }
                                                break;
                                            default:
                                                boolean[] zArr2 = ok1Var22.x;
                                                int i6 = ok1Var22.a;
                                                if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                    TL_stars.StarsStatus starsStatus2 = (TL_stars.StarsStatus) tLObject2;
                                                    pk7.u1(i6).m4(starsStatus2.users, false);
                                                    pk7.u1(i6).f4(starsStatus2.chats, false);
                                                    ok1Var22.r.addAll(starsStatus2.history);
                                                    ok1Var22.n = starsStatus2.next_offset;
                                                    zArr2[i42] = false;
                                                    ok1Var22.d();
                                                } else if (tL_error2 != null) {
                                                    ok1Var22.n = null;
                                                    zArr2[i42] = false;
                                                    if (ok1Var22.y.b1) {
                                                        j41.e0(tL_error2);
                                                    }
                                                }
                                                if (ok1Var22.a() != z42 && (wj1Var2 = ok1Var22.h) != null) {
                                                    wj1Var2.run();
                                                }
                                                if (ok1Var22.b(i42) != z32) {
                                                    ok1Var22.e();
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
            return;
        }
        if (i == 0 && this.w != null && this.y.c1) {
            zArr[i] = true;
            TLMethod_payments_getStarsTransactions tLMethod_payments_getStarsTransactions2 = new TLMethod_payments_getStarsTransactions();
            tLMethod_payments_getStarsTransactions2.ton = false;
            tLMethod_payments_getStarsTransactions2.peer = pk7.u1(i2).l1(j);
            tLMethod_payments_getStarsTransactions2.offset = this.w;
            tLMethod_payments_getStarsTransactions2.limit = this.s.isEmpty() ? 5 : 20;
            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i2);
            final byte b3 = 1;
            connectionsManager2.sendRequest(tLMethod_payments_getStarsTransactions2, new RequestDelegate(this) { // from class: ik1
                public final /* synthetic */ ok1 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    switch (b3) {
                        case 0:
                            final byte b32 = 1;
                            final ok1 ok1Var = this.b;
                            final int i3 = i;
                            final boolean z = a;
                            final boolean z2 = b;
                            bm.g3(new Runnable() { // from class: jk1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    wj1 wj1Var;
                                    wj1 wj1Var2;
                                    byte b42 = b32;
                                    boolean z32 = z2;
                                    boolean z42 = z;
                                    TLRPC.TL_error tL_error2 = tL_error;
                                    int i42 = i3;
                                    TLObject tLObject2 = tLObject;
                                    ok1 ok1Var22 = ok1Var;
                                    switch (b42) {
                                        case 0:
                                            int i5 = ok1Var22.a;
                                            if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                                                pk7.u1(i5).m4(starsStatus.users, false);
                                                pk7.u1(i5).f4(starsStatus.chats, false);
                                                ok1Var22.s.addAll(starsStatus.history);
                                                ok1Var22.w = starsStatus.next_offset;
                                                ok1Var22.x[i42] = false;
                                                ok1Var22.d();
                                            } else if (tL_error2 != null) {
                                                j41.e0(tL_error2);
                                            }
                                            if (ok1Var22.a() != z42 && (wj1Var = ok1Var22.h) != null) {
                                                wj1Var.run();
                                            }
                                            if (ok1Var22.b(i42) != z32) {
                                                ok1Var22.e();
                                                break;
                                            }
                                            break;
                                        default:
                                            boolean[] zArr2 = ok1Var22.x;
                                            int i6 = ok1Var22.a;
                                            if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                TL_stars.StarsStatus starsStatus2 = (TL_stars.StarsStatus) tLObject2;
                                                pk7.u1(i6).m4(starsStatus2.users, false);
                                                pk7.u1(i6).f4(starsStatus2.chats, false);
                                                ok1Var22.r.addAll(starsStatus2.history);
                                                ok1Var22.n = starsStatus2.next_offset;
                                                zArr2[i42] = false;
                                                ok1Var22.d();
                                            } else if (tL_error2 != null) {
                                                ok1Var22.n = null;
                                                zArr2[i42] = false;
                                                if (ok1Var22.y.b1) {
                                                    j41.e0(tL_error2);
                                                }
                                            }
                                            if (ok1Var22.a() != z42 && (wj1Var2 = ok1Var22.h) != null) {
                                                wj1Var2.run();
                                            }
                                            if (ok1Var22.b(i42) != z32) {
                                                ok1Var22.e();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b4 = 0;
                            final ok1 ok1Var2 = this.b;
                            final int i4 = i;
                            final boolean z3 = a;
                            final boolean z4 = b;
                            bm.g3(new Runnable() { // from class: jk1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    wj1 wj1Var;
                                    wj1 wj1Var2;
                                    byte b42 = b4;
                                    boolean z32 = z4;
                                    boolean z42 = z3;
                                    TLRPC.TL_error tL_error2 = tL_error;
                                    int i42 = i4;
                                    TLObject tLObject2 = tLObject;
                                    ok1 ok1Var22 = ok1Var2;
                                    switch (b42) {
                                        case 0:
                                            int i5 = ok1Var22.a;
                                            if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                                                pk7.u1(i5).m4(starsStatus.users, false);
                                                pk7.u1(i5).f4(starsStatus.chats, false);
                                                ok1Var22.s.addAll(starsStatus.history);
                                                ok1Var22.w = starsStatus.next_offset;
                                                ok1Var22.x[i42] = false;
                                                ok1Var22.d();
                                            } else if (tL_error2 != null) {
                                                j41.e0(tL_error2);
                                            }
                                            if (ok1Var22.a() != z42 && (wj1Var = ok1Var22.h) != null) {
                                                wj1Var.run();
                                            }
                                            if (ok1Var22.b(i42) != z32) {
                                                ok1Var22.e();
                                                break;
                                            }
                                            break;
                                        default:
                                            boolean[] zArr2 = ok1Var22.x;
                                            int i6 = ok1Var22.a;
                                            if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                TL_stars.StarsStatus starsStatus2 = (TL_stars.StarsStatus) tLObject2;
                                                pk7.u1(i6).m4(starsStatus2.users, false);
                                                pk7.u1(i6).f4(starsStatus2.chats, false);
                                                ok1Var22.r.addAll(starsStatus2.history);
                                                ok1Var22.n = starsStatus2.next_offset;
                                                zArr2[i42] = false;
                                                ok1Var22.d();
                                            } else if (tL_error2 != null) {
                                                ok1Var22.n = null;
                                                zArr2[i42] = false;
                                                if (ok1Var22.y.b1) {
                                                    j41.e0(tL_error2);
                                                }
                                            }
                                            if (ok1Var22.a() != z42 && (wj1Var2 = ok1Var22.h) != null) {
                                                wj1Var2.run();
                                            }
                                            if (ok1Var22.b(i42) != z32) {
                                                ok1Var22.e();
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
            kk1 kk1Var = this.b;
            if (i >= kk1Var.getViewPages().length) {
                return;
            }
            View view = kk1Var.getViewPages()[i];
            if (view instanceof mk1) {
                mk1 mk1Var = (mk1) view;
                pmc pmcVar = mk1Var.a;
                pmcVar.g3.O(true);
                if (pmcVar.canScrollVertically(1)) {
                    for (int i2 = 0; i2 < pmcVar.getChildCount(); i2++) {
                        if (!(pmcVar.getChildAt(i2) instanceof po4)) {
                        }
                    }
                }
                mk1Var.e.run();
                break;
            }
            i++;
        }
    }

    public final void e() {
        nk1 nk1Var = this.c;
        ArrayList arrayList = nk1Var.e;
        ArrayList arrayList2 = nk1Var.e;
        int size = arrayList.size();
        kk1 kk1Var = this.b;
        int h = size == 0 ? -1 : nk1Var.h(kk1Var.getCurrentPosition());
        int i = 0;
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            i |= 1 << nk1Var.h(i2);
        }
        nk1Var.i();
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            int h2 = nk1Var.h(i5);
            i3 |= 1 << h2;
            if (h2 == h) {
                i4 = i5;
            }
        }
        if (i == i3) {
            return;
        }
        kk1Var.onTouchEvent(null);
        kk1Var.setPosition(i4);
        kk1Var.J();
        kk1Var.o(false);
        this.y.s();
    }

    public bi9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (currentView instanceof mk1) {
            return ((mk1) currentView).a;
        }
        return null;
    }
}
