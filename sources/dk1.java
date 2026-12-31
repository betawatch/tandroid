// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class dk1 extends LinearLayout {
    public static final /* synthetic */ int H = 0;
    public final int a;
    public final zj1 b;
    public final ck1 c;
    public final ke d;
    public final FrameLayout e;
    public final long f;
    public final mj1 h;
    public String n;
    public final ArrayList r;
    public final ArrayList s;
    public String w;
    public final boolean[] x;
    public final /* synthetic */ gk1 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dk1(gk1 gk1Var, Activity activity, int i, long j, int i2, mj1 mj1Var, wue wueVar) {
        super(activity);
        this.y = gk1Var;
        this.n = "";
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = "";
        this.x = new boolean[]{false, false};
        this.a = i;
        this.f = j;
        this.h = mj1Var;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        zj1 zj1Var = new zj1(this, activity, wueVar, gk1Var);
        this.b = zj1Var;
        ck1 ck1Var = new ck1(this, activity, i, j, i2, wueVar);
        this.c = ck1Var;
        zj1Var.setAdapter(ck1Var);
        trf k = zj1Var.k(-2, true);
        j35 j35Var = gk1Var.g1;
        if (j35Var != null) {
            j35Var.c(zj1Var);
        }
        ke keVar = new ke((byte) 9, activity, this);
        this.d = keVar;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.e = frameLayout;
        frameLayout.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
        k.setWrapContent(true);
        frameLayout.addView(k, g2i.e(-2, 48, 48));
        keVar.addView(frameLayout, g2i.e(-2, -2, 49));
        addView(zj1Var, g2i.o(-1, -1));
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
                lie lieVar = new lie();
                lieVar.ton = true;
                lieVar.peer = gg7.w1(i2).n1(j);
                lieVar.offset = this.n;
                lieVar.limit = this.r.isEmpty() ? 5 : 20;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                final byte b2 = 0;
                connectionsManager.sendRequest(lieVar, new RequestDelegate(this) { // from class: xj1
                    public final /* synthetic */ dk1 b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, final jxb jxbVar) {
                        switch (b2) {
                            case 0:
                                final byte b3 = 1;
                                final dk1 dk1Var = this.b;
                                final int i3 = i;
                                final boolean z = a;
                                final boolean z2 = b;
                                pm.h3(new Runnable() { // from class: yj1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        mj1 mj1Var;
                                        mj1 mj1Var2;
                                        byte b4 = b3;
                                        boolean z3 = z2;
                                        boolean z4 = z;
                                        jxb jxbVar2 = jxbVar;
                                        int i4 = i3;
                                        TLObject tLObject2 = tLObject;
                                        dk1 dk1Var2 = dk1Var;
                                        switch (b4) {
                                            case 0:
                                                int i5 = dk1Var2.a;
                                                if (tLObject2 instanceof trd) {
                                                    trd trdVar = (trd) tLObject2;
                                                    gg7.w1(i5).o4(trdVar.users, false);
                                                    gg7.w1(i5).h4(trdVar.chats, false);
                                                    dk1Var2.s.addAll(trdVar.history);
                                                    dk1Var2.w = trdVar.next_offset;
                                                    dk1Var2.x[i4] = false;
                                                    dk1Var2.d();
                                                } else if (jxbVar2 != null) {
                                                    j41.c0(jxbVar2);
                                                }
                                                if (dk1Var2.a() != z4 && (mj1Var = dk1Var2.h) != null) {
                                                    mj1Var.run();
                                                }
                                                if (dk1Var2.b(i4) != z3) {
                                                    dk1Var2.e();
                                                    break;
                                                }
                                                break;
                                            default:
                                                boolean[] zArr2 = dk1Var2.x;
                                                int i6 = dk1Var2.a;
                                                if (tLObject2 instanceof trd) {
                                                    trd trdVar2 = (trd) tLObject2;
                                                    gg7.w1(i6).o4(trdVar2.users, false);
                                                    gg7.w1(i6).h4(trdVar2.chats, false);
                                                    dk1Var2.r.addAll(trdVar2.history);
                                                    dk1Var2.n = trdVar2.next_offset;
                                                    zArr2[i4] = false;
                                                    dk1Var2.d();
                                                } else if (jxbVar2 != null) {
                                                    dk1Var2.n = null;
                                                    zArr2[i4] = false;
                                                    if (dk1Var2.y.e1) {
                                                        j41.c0(jxbVar2);
                                                    }
                                                }
                                                if (dk1Var2.a() != z4 && (mj1Var2 = dk1Var2.h) != null) {
                                                    mj1Var2.run();
                                                }
                                                if (dk1Var2.b(i4) != z3) {
                                                    dk1Var2.e();
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b4 = 0;
                                final dk1 dk1Var2 = this.b;
                                final int i4 = i;
                                final boolean z3 = a;
                                final boolean z4 = b;
                                pm.h3(new Runnable() { // from class: yj1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        mj1 mj1Var;
                                        mj1 mj1Var2;
                                        byte b42 = b4;
                                        boolean z32 = z4;
                                        boolean z42 = z3;
                                        jxb jxbVar2 = jxbVar;
                                        int i42 = i4;
                                        TLObject tLObject2 = tLObject;
                                        dk1 dk1Var22 = dk1Var2;
                                        switch (b42) {
                                            case 0:
                                                int i5 = dk1Var22.a;
                                                if (tLObject2 instanceof trd) {
                                                    trd trdVar = (trd) tLObject2;
                                                    gg7.w1(i5).o4(trdVar.users, false);
                                                    gg7.w1(i5).h4(trdVar.chats, false);
                                                    dk1Var22.s.addAll(trdVar.history);
                                                    dk1Var22.w = trdVar.next_offset;
                                                    dk1Var22.x[i42] = false;
                                                    dk1Var22.d();
                                                } else if (jxbVar2 != null) {
                                                    j41.c0(jxbVar2);
                                                }
                                                if (dk1Var22.a() != z42 && (mj1Var = dk1Var22.h) != null) {
                                                    mj1Var.run();
                                                }
                                                if (dk1Var22.b(i42) != z32) {
                                                    dk1Var22.e();
                                                    break;
                                                }
                                                break;
                                            default:
                                                boolean[] zArr2 = dk1Var22.x;
                                                int i6 = dk1Var22.a;
                                                if (tLObject2 instanceof trd) {
                                                    trd trdVar2 = (trd) tLObject2;
                                                    gg7.w1(i6).o4(trdVar2.users, false);
                                                    gg7.w1(i6).h4(trdVar2.chats, false);
                                                    dk1Var22.r.addAll(trdVar2.history);
                                                    dk1Var22.n = trdVar2.next_offset;
                                                    zArr2[i42] = false;
                                                    dk1Var22.d();
                                                } else if (jxbVar2 != null) {
                                                    dk1Var22.n = null;
                                                    zArr2[i42] = false;
                                                    if (dk1Var22.y.e1) {
                                                        j41.c0(jxbVar2);
                                                    }
                                                }
                                                if (dk1Var22.a() != z42 && (mj1Var2 = dk1Var22.h) != null) {
                                                    mj1Var2.run();
                                                }
                                                if (dk1Var22.b(i42) != z32) {
                                                    dk1Var22.e();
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
            lie lieVar2 = new lie();
            lieVar2.ton = false;
            lieVar2.peer = gg7.w1(i2).n1(j);
            lieVar2.offset = this.w;
            lieVar2.limit = this.s.isEmpty() ? 5 : 20;
            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i2);
            final byte b3 = 1;
            connectionsManager2.sendRequest(lieVar2, new RequestDelegate(this) { // from class: xj1
                public final /* synthetic */ dk1 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final jxb jxbVar) {
                    switch (b3) {
                        case 0:
                            final byte b32 = 1;
                            final dk1 dk1Var = this.b;
                            final int i3 = i;
                            final boolean z = a;
                            final boolean z2 = b;
                            pm.h3(new Runnable() { // from class: yj1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    mj1 mj1Var;
                                    mj1 mj1Var2;
                                    byte b42 = b32;
                                    boolean z32 = z2;
                                    boolean z42 = z;
                                    jxb jxbVar2 = jxbVar;
                                    int i42 = i3;
                                    TLObject tLObject2 = tLObject;
                                    dk1 dk1Var22 = dk1Var;
                                    switch (b42) {
                                        case 0:
                                            int i5 = dk1Var22.a;
                                            if (tLObject2 instanceof trd) {
                                                trd trdVar = (trd) tLObject2;
                                                gg7.w1(i5).o4(trdVar.users, false);
                                                gg7.w1(i5).h4(trdVar.chats, false);
                                                dk1Var22.s.addAll(trdVar.history);
                                                dk1Var22.w = trdVar.next_offset;
                                                dk1Var22.x[i42] = false;
                                                dk1Var22.d();
                                            } else if (jxbVar2 != null) {
                                                j41.c0(jxbVar2);
                                            }
                                            if (dk1Var22.a() != z42 && (mj1Var = dk1Var22.h) != null) {
                                                mj1Var.run();
                                            }
                                            if (dk1Var22.b(i42) != z32) {
                                                dk1Var22.e();
                                                break;
                                            }
                                            break;
                                        default:
                                            boolean[] zArr2 = dk1Var22.x;
                                            int i6 = dk1Var22.a;
                                            if (tLObject2 instanceof trd) {
                                                trd trdVar2 = (trd) tLObject2;
                                                gg7.w1(i6).o4(trdVar2.users, false);
                                                gg7.w1(i6).h4(trdVar2.chats, false);
                                                dk1Var22.r.addAll(trdVar2.history);
                                                dk1Var22.n = trdVar2.next_offset;
                                                zArr2[i42] = false;
                                                dk1Var22.d();
                                            } else if (jxbVar2 != null) {
                                                dk1Var22.n = null;
                                                zArr2[i42] = false;
                                                if (dk1Var22.y.e1) {
                                                    j41.c0(jxbVar2);
                                                }
                                            }
                                            if (dk1Var22.a() != z42 && (mj1Var2 = dk1Var22.h) != null) {
                                                mj1Var2.run();
                                            }
                                            if (dk1Var22.b(i42) != z32) {
                                                dk1Var22.e();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b4 = 0;
                            final dk1 dk1Var2 = this.b;
                            final int i4 = i;
                            final boolean z3 = a;
                            final boolean z4 = b;
                            pm.h3(new Runnable() { // from class: yj1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    mj1 mj1Var;
                                    mj1 mj1Var2;
                                    byte b42 = b4;
                                    boolean z32 = z4;
                                    boolean z42 = z3;
                                    jxb jxbVar2 = jxbVar;
                                    int i42 = i4;
                                    TLObject tLObject2 = tLObject;
                                    dk1 dk1Var22 = dk1Var2;
                                    switch (b42) {
                                        case 0:
                                            int i5 = dk1Var22.a;
                                            if (tLObject2 instanceof trd) {
                                                trd trdVar = (trd) tLObject2;
                                                gg7.w1(i5).o4(trdVar.users, false);
                                                gg7.w1(i5).h4(trdVar.chats, false);
                                                dk1Var22.s.addAll(trdVar.history);
                                                dk1Var22.w = trdVar.next_offset;
                                                dk1Var22.x[i42] = false;
                                                dk1Var22.d();
                                            } else if (jxbVar2 != null) {
                                                j41.c0(jxbVar2);
                                            }
                                            if (dk1Var22.a() != z42 && (mj1Var = dk1Var22.h) != null) {
                                                mj1Var.run();
                                            }
                                            if (dk1Var22.b(i42) != z32) {
                                                dk1Var22.e();
                                                break;
                                            }
                                            break;
                                        default:
                                            boolean[] zArr2 = dk1Var22.x;
                                            int i6 = dk1Var22.a;
                                            if (tLObject2 instanceof trd) {
                                                trd trdVar2 = (trd) tLObject2;
                                                gg7.w1(i6).o4(trdVar2.users, false);
                                                gg7.w1(i6).h4(trdVar2.chats, false);
                                                dk1Var22.r.addAll(trdVar2.history);
                                                dk1Var22.n = trdVar2.next_offset;
                                                zArr2[i42] = false;
                                                dk1Var22.d();
                                            } else if (jxbVar2 != null) {
                                                dk1Var22.n = null;
                                                zArr2[i42] = false;
                                                if (dk1Var22.y.e1) {
                                                    j41.c0(jxbVar2);
                                                }
                                            }
                                            if (dk1Var22.a() != z42 && (mj1Var2 = dk1Var22.h) != null) {
                                                mj1Var2.run();
                                            }
                                            if (dk1Var22.b(i42) != z32) {
                                                dk1Var22.e();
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
            zj1 zj1Var = this.b;
            if (i >= zj1Var.getViewPages().length) {
                return;
            }
            View view = zj1Var.getViewPages()[i];
            if (view instanceof bk1) {
                bk1 bk1Var = (bk1) view;
                pgf pgfVar = bk1Var.a;
                pgfVar.j3.O(true);
                if (pgfVar.canScrollVertically(1)) {
                    for (int i2 = 0; i2 < pgfVar.getChildCount(); i2++) {
                        if (!(pgfVar.getChildAt(i2) instanceof zm4)) {
                        }
                    }
                }
                bk1Var.e.run();
                break;
            }
            i++;
        }
    }

    public final void e() {
        ck1 ck1Var = this.c;
        ArrayList arrayList = ck1Var.e;
        ArrayList arrayList2 = ck1Var.e;
        int size = arrayList.size();
        zj1 zj1Var = this.b;
        int h = size == 0 ? -1 : ck1Var.h(zj1Var.getCurrentPosition());
        int i = 0;
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            i |= 1 << ck1Var.h(i2);
        }
        ck1Var.i();
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            int h2 = ck1Var.h(i5);
            i3 |= 1 << h2;
            if (h2 == h) {
                i4 = i5;
            }
        }
        if (i == i3) {
            return;
        }
        zj1Var.onTouchEvent(null);
        zj1Var.setPosition(i4);
        zj1Var.I();
        zj1Var.l(false);
        this.y.s();
    }

    public rb9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (currentView instanceof bk1) {
            return ((bk1) currentView).a;
        }
        return null;
    }
}
