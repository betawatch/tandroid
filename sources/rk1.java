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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class rk1 extends LinearLayout {
    public static final /* synthetic */ int y = 0;
    public final int a;
    public final nk1 b;
    public final qk1 c;
    public final kd d;
    public final long e;
    public final zj1 f;
    public String h;
    public final ArrayList n;
    public final ArrayList r;
    public String s;
    public final boolean[] w;
    public final /* synthetic */ vk1 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rk1(vk1 vk1Var, Activity activity, int i, long j, int i2, zj1 zj1Var, iwb iwbVar) {
        super(activity);
        this.x = vk1Var;
        this.h = "";
        this.n = new ArrayList();
        this.r = new ArrayList();
        this.s = "";
        this.w = new boolean[]{false, false};
        this.a = i;
        this.e = j;
        this.f = zj1Var;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        nk1 nk1Var = new nk1(this, activity, iwbVar, vk1Var);
        this.b = nk1Var;
        qk1 qk1Var = new qk1(this, activity, i, j, i2, iwbVar);
        this.c = qk1Var;
        nk1Var.setAdapter(qk1Var);
        lrc k = nk1Var.k(-2, true);
        y35 y35Var = vk1Var.d1;
        if (y35Var != null) {
            y35Var.c(nk1Var);
        }
        kd kdVar = new kd((byte) 8, activity, this);
        this.d = kdVar;
        kdVar.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        kdVar.addView(k, k1f.e(-1, 48, 48));
        addView(nk1Var, k1f.o(-1, -1));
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
        vk1 vk1Var = this.x;
        int i2 = this.a;
        if (i == 1) {
            if (this.h == null || !vk1Var.b1) {
                return;
            }
            zArr[i] = true;
            TL_stars.TL_payments_getStarsTransactions tL_payments_getStarsTransactions = new TL_stars.TL_payments_getStarsTransactions();
            tL_payments_getStarsTransactions.ton = true;
            tL_payments_getStarsTransactions.peer = xi7.s1(i2).j1(j);
            tL_payments_getStarsTransactions.offset = this.h;
            tL_payments_getStarsTransactions.limit = this.n.isEmpty() ? 5 : 20;
            final byte b2 = 0;
            ConnectionsManager.getInstance(i2).sendRequest(tL_payments_getStarsTransactions, new RequestDelegate(this) { // from class: lk1
                public final /* synthetic */ rk1 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    switch (b2) {
                        case 0:
                            final byte b3 = 1;
                            final rk1 rk1Var = this.b;
                            final int i3 = i;
                            final boolean z = a;
                            final boolean z2 = b;
                            bm.f3(new Runnable() { // from class: mk1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    zj1 zj1Var;
                                    zj1 zj1Var2;
                                    byte b4 = b3;
                                    boolean z3 = z2;
                                    boolean z4 = z;
                                    TLRPC.TL_error tL_error2 = tL_error;
                                    int i4 = i3;
                                    TLObject tLObject2 = tLObject;
                                    rk1 rk1Var2 = rk1Var;
                                    switch (b4) {
                                        case 0:
                                            int i5 = rk1Var2.a;
                                            if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                                                xi7.s1(i5).k4(starsStatus.users, false);
                                                xi7.s1(i5).d4(starsStatus.chats, false);
                                                rk1Var2.r.addAll(starsStatus.history);
                                                rk1Var2.s = starsStatus.next_offset;
                                                rk1Var2.w[i4] = false;
                                                rk1Var2.d();
                                            } else if (tL_error2 != null) {
                                                m41.e0(tL_error2);
                                            }
                                            if (rk1Var2.a() != z4 && (zj1Var = rk1Var2.f) != null) {
                                                zj1Var.run();
                                            }
                                            if (rk1Var2.b(i4) != z3) {
                                                rk1Var2.e();
                                                break;
                                            }
                                            break;
                                        default:
                                            int i6 = rk1Var2.a;
                                            if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                TL_stars.StarsStatus starsStatus2 = (TL_stars.StarsStatus) tLObject2;
                                                xi7.s1(i6).k4(starsStatus2.users, false);
                                                xi7.s1(i6).d4(starsStatus2.chats, false);
                                                rk1Var2.n.addAll(starsStatus2.history);
                                                rk1Var2.h = starsStatus2.next_offset;
                                                rk1Var2.w[i4] = false;
                                                rk1Var2.d();
                                            } else if (tL_error2 != null) {
                                                m41.e0(tL_error2);
                                            }
                                            if (rk1Var2.a() != z4 && (zj1Var2 = rk1Var2.f) != null) {
                                                zj1Var2.run();
                                            }
                                            if (rk1Var2.b(i4) != z3) {
                                                rk1Var2.e();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b4 = 0;
                            final rk1 rk1Var2 = this.b;
                            final int i4 = i;
                            final boolean z3 = a;
                            final boolean z4 = b;
                            bm.f3(new Runnable() { // from class: mk1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    zj1 zj1Var;
                                    zj1 zj1Var2;
                                    byte b42 = b4;
                                    boolean z32 = z4;
                                    boolean z42 = z3;
                                    TLRPC.TL_error tL_error2 = tL_error;
                                    int i42 = i4;
                                    TLObject tLObject2 = tLObject;
                                    rk1 rk1Var22 = rk1Var2;
                                    switch (b42) {
                                        case 0:
                                            int i5 = rk1Var22.a;
                                            if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                                                xi7.s1(i5).k4(starsStatus.users, false);
                                                xi7.s1(i5).d4(starsStatus.chats, false);
                                                rk1Var22.r.addAll(starsStatus.history);
                                                rk1Var22.s = starsStatus.next_offset;
                                                rk1Var22.w[i42] = false;
                                                rk1Var22.d();
                                            } else if (tL_error2 != null) {
                                                m41.e0(tL_error2);
                                            }
                                            if (rk1Var22.a() != z42 && (zj1Var = rk1Var22.f) != null) {
                                                zj1Var.run();
                                            }
                                            if (rk1Var22.b(i42) != z32) {
                                                rk1Var22.e();
                                                break;
                                            }
                                            break;
                                        default:
                                            int i6 = rk1Var22.a;
                                            if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                TL_stars.StarsStatus starsStatus2 = (TL_stars.StarsStatus) tLObject2;
                                                xi7.s1(i6).k4(starsStatus2.users, false);
                                                xi7.s1(i6).d4(starsStatus2.chats, false);
                                                rk1Var22.n.addAll(starsStatus2.history);
                                                rk1Var22.h = starsStatus2.next_offset;
                                                rk1Var22.w[i42] = false;
                                                rk1Var22.d();
                                            } else if (tL_error2 != null) {
                                                m41.e0(tL_error2);
                                            }
                                            if (rk1Var22.a() != z42 && (zj1Var2 = rk1Var22.f) != null) {
                                                zj1Var2.run();
                                            }
                                            if (rk1Var22.b(i42) != z32) {
                                                rk1Var22.e();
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
        if (i == 0 && this.s != null && vk1Var.c1) {
            zArr[i] = true;
            TL_stars.TL_payments_getStarsTransactions tL_payments_getStarsTransactions2 = new TL_stars.TL_payments_getStarsTransactions();
            tL_payments_getStarsTransactions2.ton = false;
            tL_payments_getStarsTransactions2.peer = xi7.s1(i2).j1(j);
            tL_payments_getStarsTransactions2.offset = this.s;
            tL_payments_getStarsTransactions2.limit = this.r.isEmpty() ? 5 : 20;
            final byte b3 = 1;
            ConnectionsManager.getInstance(i2).sendRequest(tL_payments_getStarsTransactions2, new RequestDelegate(this) { // from class: lk1
                public final /* synthetic */ rk1 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    switch (b3) {
                        case 0:
                            final byte b32 = 1;
                            final rk1 rk1Var = this.b;
                            final int i3 = i;
                            final boolean z = a;
                            final boolean z2 = b;
                            bm.f3(new Runnable() { // from class: mk1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    zj1 zj1Var;
                                    zj1 zj1Var2;
                                    byte b42 = b32;
                                    boolean z32 = z2;
                                    boolean z42 = z;
                                    TLRPC.TL_error tL_error2 = tL_error;
                                    int i42 = i3;
                                    TLObject tLObject2 = tLObject;
                                    rk1 rk1Var22 = rk1Var;
                                    switch (b42) {
                                        case 0:
                                            int i5 = rk1Var22.a;
                                            if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                                                xi7.s1(i5).k4(starsStatus.users, false);
                                                xi7.s1(i5).d4(starsStatus.chats, false);
                                                rk1Var22.r.addAll(starsStatus.history);
                                                rk1Var22.s = starsStatus.next_offset;
                                                rk1Var22.w[i42] = false;
                                                rk1Var22.d();
                                            } else if (tL_error2 != null) {
                                                m41.e0(tL_error2);
                                            }
                                            if (rk1Var22.a() != z42 && (zj1Var = rk1Var22.f) != null) {
                                                zj1Var.run();
                                            }
                                            if (rk1Var22.b(i42) != z32) {
                                                rk1Var22.e();
                                                break;
                                            }
                                            break;
                                        default:
                                            int i6 = rk1Var22.a;
                                            if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                TL_stars.StarsStatus starsStatus2 = (TL_stars.StarsStatus) tLObject2;
                                                xi7.s1(i6).k4(starsStatus2.users, false);
                                                xi7.s1(i6).d4(starsStatus2.chats, false);
                                                rk1Var22.n.addAll(starsStatus2.history);
                                                rk1Var22.h = starsStatus2.next_offset;
                                                rk1Var22.w[i42] = false;
                                                rk1Var22.d();
                                            } else if (tL_error2 != null) {
                                                m41.e0(tL_error2);
                                            }
                                            if (rk1Var22.a() != z42 && (zj1Var2 = rk1Var22.f) != null) {
                                                zj1Var2.run();
                                            }
                                            if (rk1Var22.b(i42) != z32) {
                                                rk1Var22.e();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b4 = 0;
                            final rk1 rk1Var2 = this.b;
                            final int i4 = i;
                            final boolean z3 = a;
                            final boolean z4 = b;
                            bm.f3(new Runnable() { // from class: mk1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    zj1 zj1Var;
                                    zj1 zj1Var2;
                                    byte b42 = b4;
                                    boolean z32 = z4;
                                    boolean z42 = z3;
                                    TLRPC.TL_error tL_error2 = tL_error;
                                    int i42 = i4;
                                    TLObject tLObject2 = tLObject;
                                    rk1 rk1Var22 = rk1Var2;
                                    switch (b42) {
                                        case 0:
                                            int i5 = rk1Var22.a;
                                            if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                                                xi7.s1(i5).k4(starsStatus.users, false);
                                                xi7.s1(i5).d4(starsStatus.chats, false);
                                                rk1Var22.r.addAll(starsStatus.history);
                                                rk1Var22.s = starsStatus.next_offset;
                                                rk1Var22.w[i42] = false;
                                                rk1Var22.d();
                                            } else if (tL_error2 != null) {
                                                m41.e0(tL_error2);
                                            }
                                            if (rk1Var22.a() != z42 && (zj1Var = rk1Var22.f) != null) {
                                                zj1Var.run();
                                            }
                                            if (rk1Var22.b(i42) != z32) {
                                                rk1Var22.e();
                                                break;
                                            }
                                            break;
                                        default:
                                            int i6 = rk1Var22.a;
                                            if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                TL_stars.StarsStatus starsStatus2 = (TL_stars.StarsStatus) tLObject2;
                                                xi7.s1(i6).k4(starsStatus2.users, false);
                                                xi7.s1(i6).d4(starsStatus2.chats, false);
                                                rk1Var22.n.addAll(starsStatus2.history);
                                                rk1Var22.h = starsStatus2.next_offset;
                                                rk1Var22.w[i42] = false;
                                                rk1Var22.d();
                                            } else if (tL_error2 != null) {
                                                m41.e0(tL_error2);
                                            }
                                            if (rk1Var22.a() != z42 && (zj1Var2 = rk1Var22.f) != null) {
                                                zj1Var2.run();
                                            }
                                            if (rk1Var22.b(i42) != z32) {
                                                rk1Var22.e();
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
            nk1 nk1Var = this.b;
            if (i >= nk1Var.getViewPages().length) {
                return;
            }
            View view = nk1Var.getViewPages()[i];
            if (view instanceof pk1) {
                pk1 pk1Var = (pk1) view;
                gic gicVar = pk1Var.a;
                gicVar.h3.O(true);
                if (gicVar.canScrollVertically(1)) {
                    for (int i2 = 0; i2 < gicVar.getChildCount(); i2++) {
                        if (!(gicVar.getChildAt(i2) instanceof bo4)) {
                        }
                    }
                }
                pk1Var.e.run();
                break;
            }
            i++;
        }
    }

    public final void e() {
        qk1 qk1Var = this.c;
        ArrayList arrayList = qk1Var.e;
        ArrayList arrayList2 = qk1Var.e;
        int size = arrayList.size();
        nk1 nk1Var = this.b;
        int h = size == 0 ? -1 : qk1Var.h(nk1Var.getCurrentPosition());
        int i = 0;
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            i |= 1 << qk1Var.h(i2);
        }
        qk1Var.i();
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            int h2 = qk1Var.h(i5);
            i3 |= 1 << h2;
            if (h2 == h) {
                i4 = i5;
            }
        }
        if (i == i3) {
            return;
        }
        nk1Var.onTouchEvent(null);
        nk1Var.setPosition(i4);
        nk1Var.J();
        nk1Var.l(false);
        this.x.s();
    }

    public hf9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (currentView instanceof pk1) {
            return ((pk1) currentView).a;
        }
        return null;
    }
}
