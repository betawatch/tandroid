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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class em1 extends LinearLayout {
    public static final /* synthetic */ int H = 0;
    public final int a;
    public final am1 b;
    public final dm1 c;
    public final me d;
    public final FrameLayout e;
    public final long f;
    public final nl1 h;
    public String n;
    public final ArrayList r;
    public final ArrayList s;
    public String w;
    public final boolean[] x;
    public final /* synthetic */ im1 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public em1(im1 im1Var, Activity activity, int i, long j, int i2, nl1 nl1Var, bqd bqdVar) {
        super(activity);
        this.y = im1Var;
        this.n = "";
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = "";
        this.x = new boolean[]{false, false};
        this.a = i;
        this.f = j;
        this.h = nl1Var;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        am1 am1Var = new am1(this, activity, bqdVar, im1Var);
        this.b = am1Var;
        dm1 dm1Var = new dm1(this, activity, i, j, i2, bqdVar);
        this.c = dm1Var;
        am1Var.setAdapter(dm1Var);
        pne k = am1Var.k(-2, true);
        da5 da5Var = im1Var.g1;
        if (da5Var != null) {
            da5Var.c(am1Var);
        }
        me meVar = new me((byte) 8, activity, this);
        this.d = meVar;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.e = frameLayout;
        frameLayout.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
        k.setWrapContent(true);
        frameLayout.addView(k, hyg.e(-2, 48, 48));
        meVar.addView(frameLayout, hyg.e(-2, -2, 49));
        addView(am1Var, hyg.o(-1, -1));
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
                fdd fddVar = new fdd();
                fddVar.ton = true;
                fddVar.peer = wp7.w1(i2).n1(j);
                fddVar.offset = this.n;
                fddVar.limit = this.r.isEmpty() ? 5 : 20;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                final byte b2 = 0;
                connectionsManager.sendRequest(fddVar, new RequestDelegate(this) { // from class: yl1
                    public final /* synthetic */ em1 b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (b2) {
                            case 0:
                                final byte b3 = 1;
                                final em1 em1Var = this.b;
                                final int i3 = i;
                                final boolean z = a;
                                final boolean z2 = b;
                                an.h3(new Runnable() { // from class: zl1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        nl1 nl1Var;
                                        nl1 nl1Var2;
                                        byte b4 = b3;
                                        boolean z3 = z2;
                                        boolean z4 = z;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        int i4 = i3;
                                        TLObject tLObject2 = tLObject;
                                        em1 em1Var2 = em1Var;
                                        switch (b4) {
                                            case 0:
                                                int i5 = em1Var2.a;
                                                if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                                                    wp7.w1(i5).q4(starsStatus.users, false);
                                                    wp7.w1(i5).j4(starsStatus.chats, false);
                                                    em1Var2.s.addAll(starsStatus.history);
                                                    em1Var2.w = starsStatus.next_offset;
                                                    em1Var2.x[i4] = false;
                                                    em1Var2.d();
                                                } else if (tL_error2 != null) {
                                                    w51.e0(tL_error2);
                                                }
                                                if (em1Var2.a() != z4 && (nl1Var = em1Var2.h) != null) {
                                                    nl1Var.run();
                                                }
                                                if (em1Var2.b(i4) != z3) {
                                                    em1Var2.e();
                                                    break;
                                                }
                                                break;
                                            default:
                                                boolean[] zArr2 = em1Var2.x;
                                                int i6 = em1Var2.a;
                                                if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                    TL_stars.StarsStatus starsStatus2 = (TL_stars.StarsStatus) tLObject2;
                                                    wp7.w1(i6).q4(starsStatus2.users, false);
                                                    wp7.w1(i6).j4(starsStatus2.chats, false);
                                                    em1Var2.r.addAll(starsStatus2.history);
                                                    em1Var2.n = starsStatus2.next_offset;
                                                    zArr2[i4] = false;
                                                    em1Var2.d();
                                                } else if (tL_error2 != null) {
                                                    em1Var2.n = null;
                                                    zArr2[i4] = false;
                                                    if (em1Var2.y.e1) {
                                                        w51.e0(tL_error2);
                                                    }
                                                }
                                                if (em1Var2.a() != z4 && (nl1Var2 = em1Var2.h) != null) {
                                                    nl1Var2.run();
                                                }
                                                if (em1Var2.b(i4) != z3) {
                                                    em1Var2.e();
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b4 = 0;
                                final em1 em1Var2 = this.b;
                                final int i4 = i;
                                final boolean z3 = a;
                                final boolean z4 = b;
                                an.h3(new Runnable() { // from class: zl1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        nl1 nl1Var;
                                        nl1 nl1Var2;
                                        byte b42 = b4;
                                        boolean z32 = z4;
                                        boolean z42 = z3;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        int i42 = i4;
                                        TLObject tLObject2 = tLObject;
                                        em1 em1Var22 = em1Var2;
                                        switch (b42) {
                                            case 0:
                                                int i5 = em1Var22.a;
                                                if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                                                    wp7.w1(i5).q4(starsStatus.users, false);
                                                    wp7.w1(i5).j4(starsStatus.chats, false);
                                                    em1Var22.s.addAll(starsStatus.history);
                                                    em1Var22.w = starsStatus.next_offset;
                                                    em1Var22.x[i42] = false;
                                                    em1Var22.d();
                                                } else if (tL_error2 != null) {
                                                    w51.e0(tL_error2);
                                                }
                                                if (em1Var22.a() != z42 && (nl1Var = em1Var22.h) != null) {
                                                    nl1Var.run();
                                                }
                                                if (em1Var22.b(i42) != z32) {
                                                    em1Var22.e();
                                                    break;
                                                }
                                                break;
                                            default:
                                                boolean[] zArr2 = em1Var22.x;
                                                int i6 = em1Var22.a;
                                                if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                    TL_stars.StarsStatus starsStatus2 = (TL_stars.StarsStatus) tLObject2;
                                                    wp7.w1(i6).q4(starsStatus2.users, false);
                                                    wp7.w1(i6).j4(starsStatus2.chats, false);
                                                    em1Var22.r.addAll(starsStatus2.history);
                                                    em1Var22.n = starsStatus2.next_offset;
                                                    zArr2[i42] = false;
                                                    em1Var22.d();
                                                } else if (tL_error2 != null) {
                                                    em1Var22.n = null;
                                                    zArr2[i42] = false;
                                                    if (em1Var22.y.e1) {
                                                        w51.e0(tL_error2);
                                                    }
                                                }
                                                if (em1Var22.a() != z42 && (nl1Var2 = em1Var22.h) != null) {
                                                    nl1Var2.run();
                                                }
                                                if (em1Var22.b(i42) != z32) {
                                                    em1Var22.e();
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
        if (i == 0 && this.w != null && this.y.f1) {
            zArr[i] = true;
            fdd fddVar2 = new fdd();
            fddVar2.ton = false;
            fddVar2.peer = wp7.w1(i2).n1(j);
            fddVar2.offset = this.w;
            fddVar2.limit = this.s.isEmpty() ? 5 : 20;
            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i2);
            final byte b3 = 1;
            connectionsManager2.sendRequest(fddVar2, new RequestDelegate(this) { // from class: yl1
                public final /* synthetic */ em1 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    switch (b3) {
                        case 0:
                            final byte b32 = 1;
                            final em1 em1Var = this.b;
                            final int i3 = i;
                            final boolean z = a;
                            final boolean z2 = b;
                            an.h3(new Runnable() { // from class: zl1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    nl1 nl1Var;
                                    nl1 nl1Var2;
                                    byte b42 = b32;
                                    boolean z32 = z2;
                                    boolean z42 = z;
                                    TLRPC.TL_error tL_error2 = tL_error;
                                    int i42 = i3;
                                    TLObject tLObject2 = tLObject;
                                    em1 em1Var22 = em1Var;
                                    switch (b42) {
                                        case 0:
                                            int i5 = em1Var22.a;
                                            if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                                                wp7.w1(i5).q4(starsStatus.users, false);
                                                wp7.w1(i5).j4(starsStatus.chats, false);
                                                em1Var22.s.addAll(starsStatus.history);
                                                em1Var22.w = starsStatus.next_offset;
                                                em1Var22.x[i42] = false;
                                                em1Var22.d();
                                            } else if (tL_error2 != null) {
                                                w51.e0(tL_error2);
                                            }
                                            if (em1Var22.a() != z42 && (nl1Var = em1Var22.h) != null) {
                                                nl1Var.run();
                                            }
                                            if (em1Var22.b(i42) != z32) {
                                                em1Var22.e();
                                                break;
                                            }
                                            break;
                                        default:
                                            boolean[] zArr2 = em1Var22.x;
                                            int i6 = em1Var22.a;
                                            if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                TL_stars.StarsStatus starsStatus2 = (TL_stars.StarsStatus) tLObject2;
                                                wp7.w1(i6).q4(starsStatus2.users, false);
                                                wp7.w1(i6).j4(starsStatus2.chats, false);
                                                em1Var22.r.addAll(starsStatus2.history);
                                                em1Var22.n = starsStatus2.next_offset;
                                                zArr2[i42] = false;
                                                em1Var22.d();
                                            } else if (tL_error2 != null) {
                                                em1Var22.n = null;
                                                zArr2[i42] = false;
                                                if (em1Var22.y.e1) {
                                                    w51.e0(tL_error2);
                                                }
                                            }
                                            if (em1Var22.a() != z42 && (nl1Var2 = em1Var22.h) != null) {
                                                nl1Var2.run();
                                            }
                                            if (em1Var22.b(i42) != z32) {
                                                em1Var22.e();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b4 = 0;
                            final em1 em1Var2 = this.b;
                            final int i4 = i;
                            final boolean z3 = a;
                            final boolean z4 = b;
                            an.h3(new Runnable() { // from class: zl1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    nl1 nl1Var;
                                    nl1 nl1Var2;
                                    byte b42 = b4;
                                    boolean z32 = z4;
                                    boolean z42 = z3;
                                    TLRPC.TL_error tL_error2 = tL_error;
                                    int i42 = i4;
                                    TLObject tLObject2 = tLObject;
                                    em1 em1Var22 = em1Var2;
                                    switch (b42) {
                                        case 0:
                                            int i5 = em1Var22.a;
                                            if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                                                wp7.w1(i5).q4(starsStatus.users, false);
                                                wp7.w1(i5).j4(starsStatus.chats, false);
                                                em1Var22.s.addAll(starsStatus.history);
                                                em1Var22.w = starsStatus.next_offset;
                                                em1Var22.x[i42] = false;
                                                em1Var22.d();
                                            } else if (tL_error2 != null) {
                                                w51.e0(tL_error2);
                                            }
                                            if (em1Var22.a() != z42 && (nl1Var = em1Var22.h) != null) {
                                                nl1Var.run();
                                            }
                                            if (em1Var22.b(i42) != z32) {
                                                em1Var22.e();
                                                break;
                                            }
                                            break;
                                        default:
                                            boolean[] zArr2 = em1Var22.x;
                                            int i6 = em1Var22.a;
                                            if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                TL_stars.StarsStatus starsStatus2 = (TL_stars.StarsStatus) tLObject2;
                                                wp7.w1(i6).q4(starsStatus2.users, false);
                                                wp7.w1(i6).j4(starsStatus2.chats, false);
                                                em1Var22.r.addAll(starsStatus2.history);
                                                em1Var22.n = starsStatus2.next_offset;
                                                zArr2[i42] = false;
                                                em1Var22.d();
                                            } else if (tL_error2 != null) {
                                                em1Var22.n = null;
                                                zArr2[i42] = false;
                                                if (em1Var22.y.e1) {
                                                    w51.e0(tL_error2);
                                                }
                                            }
                                            if (em1Var22.a() != z42 && (nl1Var2 = em1Var22.h) != null) {
                                                nl1Var2.run();
                                            }
                                            if (em1Var22.b(i42) != z32) {
                                                em1Var22.e();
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
            am1 am1Var = this.b;
            if (i >= am1Var.getViewPages().length) {
                return;
            }
            View view = am1Var.getViewPages()[i];
            if (view instanceof cm1) {
                cm1 cm1Var = (cm1) view;
                qce qceVar = cm1Var.a;
                qceVar.j3.O(true);
                if (qceVar.canScrollVertically(1)) {
                    for (int i2 = 0; i2 < qceVar.getChildCount(); i2++) {
                        if (!(qceVar.getChildAt(i2) instanceof ht4)) {
                        }
                    }
                }
                cm1Var.e.run();
                break;
            }
            i++;
        }
    }

    public final void e() {
        dm1 dm1Var = this.c;
        ArrayList arrayList = dm1Var.e;
        ArrayList arrayList2 = dm1Var.e;
        int size = arrayList.size();
        am1 am1Var = this.b;
        int h = size == 0 ? -1 : dm1Var.h(am1Var.getCurrentPosition());
        int i = 0;
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            i |= 1 << dm1Var.h(i2);
        }
        dm1Var.i();
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            int h2 = dm1Var.h(i5);
            i3 |= 1 << h2;
            if (h2 == h) {
                i4 = i5;
            }
        }
        if (i == i3) {
            return;
        }
        am1Var.onTouchEvent(null);
        am1Var.setPosition(i4);
        am1Var.J();
        am1Var.m(false);
        this.y.s();
    }

    public pn9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (currentView instanceof cm1) {
            return ((cm1) currentView).a;
        }
        return null;
    }
}
