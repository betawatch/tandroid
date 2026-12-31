// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import j$.util.Map;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public abstract class ad6 extends FrameLayout implements ss7 {
    public boolean H;
    public zv5 I;
    public int J;
    public boolean K;
    public long L;
    public final oh2 M;
    public boolean N;
    public float O;
    public float P;
    public long Q;
    public final int R;
    public c2c S;
    public id6 T;
    public long U;
    public long V;
    public boolean W;
    public final View a;
    public ArrayList a0;
    public final FrameLayout b;
    public boolean b0;
    public final pv c;
    public final lc6 c0;
    public final l86 d;
    public c41 d0;
    public final zb e;
    public w31 e0;
    public final pve f;
    public a41 f0;
    public v31 g0;
    public final l86 h;
    public final lc6 h0;
    public ValueAnimator i0;
    public boolean j0;
    public final lc6 k0;
    public final kgf n;
    public final ArrayList r;
    public final ArrayList s;
    public final HashMap w;
    public long x;
    public int y;

    public ad6(Context context, efb efbVar, ueb uebVar, View view, FrameLayout frameLayout) {
        super(context);
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = new HashMap();
        this.J = -1;
        final byte b = 1;
        this.K = true;
        this.M = new oh2((byte) 20);
        int i = zhf.w0;
        this.R = i;
        this.a0 = new ArrayList();
        final ra8 ra8Var = (ra8) this;
        this.c0 = new lc6(ra8Var, b);
        byte b2 = 2;
        this.h0 = new lc6(ra8Var, b2);
        final byte b3 = 0;
        this.j0 = false;
        this.k0 = new lc6(ra8Var, (byte) 3);
        this.a = view;
        this.b = frameLayout;
        view.setAlpha(0.5f);
        pv pvVar = new pv((byte) 27, context, ra8Var);
        this.c = pvVar;
        pvVar.setWillNotDraw(false);
        l86 l86Var = new l86(1, true);
        this.d = l86Var;
        pvVar.setLayoutManager(l86Var);
        zb zbVar = new zb(ra8Var, pvVar, context, i, new rjf() { // from class: jc6
            @Override // rjf
            public final void a(Object obj, Object obj2) {
                byte b4 = b3;
                int i2 = 0;
                ra8 ra8Var2 = ra8Var;
                ArrayList arrayList = (ArrayList) obj;
                switch (b4) {
                    case 0:
                        ArrayList arrayList2 = ra8Var2.r;
                        id6 id6Var = ra8Var2.T;
                        long m = id6Var == null ? 0L : id6Var.m();
                        ra8Var2.L = m;
                        while (i2 < arrayList2.size()) {
                            yc6 yc6Var = (yc6) arrayList2.get(i2);
                            if (yc6Var.b || !yc6Var.e || yc6Var.g >= m) {
                                int i3 = sc6.b;
                                aff M = aff.M(sc6.class);
                                M.H = yc6Var;
                                arrayList.add(M);
                            }
                            i2++;
                        }
                        break;
                    default:
                        ArrayList arrayList3 = ra8Var2.s;
                        while (i2 < arrayList3.size()) {
                            zc6 zc6Var = (zc6) arrayList3.get(i2);
                            int i4 = wc6.b;
                            aff M2 = aff.M(wc6.class);
                            M2.H = zc6Var;
                            arrayList.add(M2);
                            i2++;
                        }
                        break;
                }
            }
        }, new j63(), (byte) 2);
        this.e = zbVar;
        pvVar.setAdapter(zbVar);
        zbVar.r = false;
        pvVar.setPadding(pm.M(8.0f), pm.M(7.5f), pm.M(8.0f), pm.M(7.5f));
        pvVar.setClipToPadding(false);
        addView(pvVar, g2i.d(-1, -1.0f, 87, 0.0f, 0.0f, 0.0f, 34.0f));
        pvVar.setOnItemClickListener(new ws(ra8Var, uebVar, efbVar, b2));
        nc6 nc6Var = new nc6(ra8Var);
        nc6Var.m = false;
        nc6Var.C = false;
        t43 t43Var = t43.h;
        nc6Var.o(t43Var);
        nc6Var.n(280L);
        nc6Var.D = (byte) 14;
        pvVar.setItemAnimator(nc6Var);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.msg_arrowright);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setRotation(90.0f);
        imageView.setBackground(ave.d0(1090519039, 1, -1));
        imageView.setOnClickListener(new c15(ra8Var, (byte) 25));
        pve pveVar = new pve(context, null, (byte) 8);
        this.f = pveVar;
        pveVar.setWillNotDraw(false);
        l86 l86Var2 = new l86(0, false);
        this.h = l86Var2;
        pveVar.setLayoutManager(l86Var2);
        kgf kgfVar = new kgf(pveVar, context, i, 0, false, new rjf() { // from class: jc6
            @Override // rjf
            public final void a(Object obj, Object obj2) {
                byte b4 = b;
                int i2 = 0;
                ra8 ra8Var2 = ra8Var;
                ArrayList arrayList = (ArrayList) obj;
                switch (b4) {
                    case 0:
                        ArrayList arrayList2 = ra8Var2.r;
                        id6 id6Var = ra8Var2.T;
                        long m = id6Var == null ? 0L : id6Var.m();
                        ra8Var2.L = m;
                        while (i2 < arrayList2.size()) {
                            yc6 yc6Var = (yc6) arrayList2.get(i2);
                            if (yc6Var.b || !yc6Var.e || yc6Var.g >= m) {
                                int i3 = sc6.b;
                                aff M = aff.M(sc6.class);
                                M.H = yc6Var;
                                arrayList.add(M);
                            }
                            i2++;
                        }
                        break;
                    default:
                        ArrayList arrayList3 = ra8Var2.s;
                        while (i2 < arrayList3.size()) {
                            zc6 zc6Var = (zc6) arrayList3.get(i2);
                            int i4 = wc6.b;
                            aff M2 = aff.M(wc6.class);
                            M2.H = zc6Var;
                            arrayList.add(M2);
                            i2++;
                        }
                        break;
                }
            }
        }, null);
        this.n = kgfVar;
        pveVar.setAdapter(kgfVar);
        kgfVar.r = false;
        pveVar.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        pveVar.setClipToPadding(false);
        addView(pveVar, g2i.d(-1, 26.0f, 87, 0.0f, 0.0f, 0.0f, 9.66f));
        pveVar.setOnItemClickListener(new kc6(ra8Var));
        oc6 oc6Var = new oc6();
        oc6Var.m = false;
        oc6Var.C = false;
        oc6Var.o(t43Var);
        oc6Var.n(350L);
        pveVar.setItemAnimator(oc6Var);
        t(false);
    }

    private long getDefaultPeerId() {
        bnc defaultSendAs = getDefaultSendAs();
        id6 id6Var = this.T;
        if (id6Var != null && id6Var.o()) {
            if (this.T.s == null ? false : !r1.messages_enabled) {
                return this.Q;
            }
        }
        return defaultSendAs == null ? zhf.h(this.R).e() : nth.n(defaultSendAs);
    }

    private int getListViewTop() {
        pv pvVar = this.c;
        int height = pvVar.getHeight();
        for (int i = 0; i < pvVar.getChildCount(); i++) {
            height = Math.min(pvVar.getChildAt(i).getTop(), height);
        }
        return pvVar.getHeight() - height;
    }

    private CharSequence getStarsToastSubtitle() {
        return pm.X2(rf6.H(',', "PaidMessageSentSubtitle", Math.max(0, (int) this.V)));
    }

    private String getStarsToastTitle() {
        return rf6.M0(2131744443, null);
    }

    private int getTotalMyStars() {
        int i = (int) this.V;
        for (int i2 = 0; i2 < this.a0.size(); i2++) {
            if (((uyb) this.a0.get(i2)).my) {
                i = (int) (i + ((uyb) this.a0.get(i2)).stars);
            }
        }
        return i;
    }

    public final void a() {
        this.V = 0L;
        g(getDefaultPeerId());
        f18 f18Var = ((ra8) this).m0.D1;
        e18 e18Var = f18Var.a;
        e18Var.c(f18Var);
        e18Var.b();
        i();
    }

    public final void b(int i) {
        ArrayList arrayList;
        yc6 yc6Var;
        ArrayList arrayList2;
        boolean z = false;
        int i2 = 0;
        while (true) {
            arrayList = this.r;
            if (i2 >= arrayList.size()) {
                i2 = -1;
                yc6Var = null;
                break;
            } else {
                if (((yc6) arrayList.get(i2)).a == i) {
                    yc6Var = (yc6) arrayList.get(i2);
                    break;
                }
                i2++;
            }
        }
        if (yc6Var != null) {
            if (yc6Var.a < 0 && yc6Var.e) {
                long j = yc6Var.g;
                if (j > 0) {
                    this.U -= j;
                    i();
                }
            }
            int i3 = 0;
            while (true) {
                arrayList2 = this.s;
                if (i3 >= arrayList2.size()) {
                    break;
                }
                if (((zc6) arrayList2.get(i3)).f.contains(yc6Var)) {
                    ((zc6) arrayList2.get(i3)).f.remove(yc6Var);
                    if (((zc6) arrayList2.get(i3)).f.isEmpty()) {
                        arrayList2.remove(i3);
                        z = true;
                    } else {
                        ((zc6) arrayList2.get(i3)).c();
                        l();
                    }
                } else {
                    i3++;
                }
            }
            arrayList.remove(i2);
            this.e.O(true);
            if (z) {
                ConnectionsManager.getInstance(this.R).getCurrentTime();
                Collections.sort(arrayList2, new ic6(this, (byte) 2));
                this.n.O(true);
                s();
                t(true);
            }
        }
    }

    public final tc6 c(int i) {
        tc6 tc6Var;
        yc6 yc6Var;
        int i2 = 0;
        while (true) {
            pv pvVar = this.c;
            if (i2 >= pvVar.getChildCount()) {
                return null;
            }
            View childAt = pvVar.getChildAt(i2);
            if ((childAt instanceof tc6) && (yc6Var = (tc6Var = (tc6) childAt).O) != null && yc6Var.a == i) {
                return tc6Var;
            }
            i2++;
        }
    }

    public final int d(long j) {
        return ((Integer) Map.-EL.getOrDefault(this.w, Long.valueOf(j), 0)).intValue();
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.I2) {
            int i3 = 0;
            long longValue = ((Long) objArr[0]).longValue();
            TLObject tLObject = (TLObject) objArr[1];
            boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
            if (tLObject instanceof m4d) {
                m4d m4dVar = (m4d) tLObject;
                c2c c2cVar = this.S;
                if (c2cVar == null || c2cVar.id != longValue) {
                    return;
                }
                vyb vybVar = m4dVar.message;
                int i4 = vybVar.date;
                int i5 = vybVar.id;
                boolean z = vybVar.from_admin;
                long n = nth.n(vybVar.from_id);
                vyb vybVar2 = m4dVar.message;
                k(i4, i5, z, n, vybVar2.message, vybVar2.paid_message_stars, booleanValue);
                return;
            }
            if (tLObject instanceof j3d) {
                j3d j3dVar = (j3d) tLObject;
                c2c c2cVar2 = this.S;
                if (c2cVar2 == null || c2cVar2.id != longValue) {
                    return;
                }
                ArrayList<Integer> arrayList = j3dVar.messages;
                int size = arrayList.size();
                while (i3 < size) {
                    Integer num = arrayList.get(i3);
                    i3++;
                    b(num.intValue());
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.K) {
            return false;
        }
        if (motionEvent.getAction() != 0 || motionEvent.getY() >= r()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        pv pvVar = this.c;
        if (view != pvVar) {
            return super.drawChild(canvas, view, j);
        }
        if (pvVar.getAlpha() <= 0.0f) {
            return true;
        }
        float max = Math.max(0.0f, this.O - pvVar.getTop()) + pvVar.getY();
        canvas.saveLayerAlpha(pvVar.getX(), pvVar.getY(), pvVar.getX() + pvVar.getWidth(), pvVar.getY() + pvVar.getHeight(), ws7.d4, 31);
        canvas.save();
        canvas.translate(0.0f, Math.min((pvVar.getY() + pvVar.getHeight()) - max, getListViewTop()) * (1.0f - pvVar.getAlpha()));
        canvas.clipRect(0.0f, max, getWidth(), getHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        RectF rectF = pm.P;
        rectF.set(0.0f, max, getWidth(), pm.M(12.0f) + max);
        oh2 oh2Var = this.M;
        oh2Var.l(canvas, rectF, 1, 1.0f);
        rectF.set(0.0f, (pvVar.getY() + pvVar.getHeight()) - pm.M(12.0f), getWidth(), pvVar.getHeight() + pvVar.getBottom());
        oh2Var.l(canvas, rectF, 3, 1.0f);
        canvas.restore();
        return drawChild;
    }

    public final boolean e() {
        c2c c2cVar;
        tyb tybVar;
        if (getDefaultPeerId() < 0 && getDefaultPeerId() != this.Q) {
            return false;
        }
        long j = this.Q;
        int i = this.R;
        if (j >= 0) {
            return j == zhf.h(i).e();
        }
        id6 id6Var = this.T;
        if (id6Var == null || (c2cVar = this.S) == null || c2cVar.id != id6Var.j() || (tybVar = this.T.s) == null || !tybVar.creator) {
            return gd2.w(14, gg7.w1(i).O0(Long.valueOf(-this.Q)));
        }
        return true;
    }

    public final Integer f(Long l) {
        this.h0.run();
        this.V = l.longValue();
        c41 I = new j41(this.b, new j63()).I(R.raw.stars_topup, getStarsToastTitle(), getStarsToastSubtitle());
        boolean z = false;
        I.s = false;
        I.k(true);
        this.V = 0L;
        this.W = true;
        int n = n(new TLRPC.TL_textWithEntities(), l.longValue());
        id6 id6Var = this.T;
        long m = id6Var != null ? id6Var.m() : 0L;
        if (getDefaultPeerId() == this.Q && e()) {
            z = true;
        }
        return (l.longValue() >= m || z) ? Integer.valueOf(n) : Integer.valueOf(TLObject.FLAG_31);
    }

    public abstract void g(long j);

    public bnc getDefaultSendAs() {
        return null;
    }

    public int getListViewContentTop() {
        pv pvVar = this.c;
        int height = pvVar.getHeight();
        for (int i = 0; i < pvVar.getChildCount(); i++) {
            height = Math.min(pvVar.getChildAt(i).getTop(), height);
        }
        return height;
    }

    public int getMessagesCount() {
        return this.r.size();
    }

    public long getStarsCount() {
        return this.U + this.V;
    }

    public int getUnreadMessagesCount() {
        int i = 0;
        if (this.J < 0) {
            return 0;
        }
        id6 id6Var = this.T;
        long m = id6Var == null ? 0L : id6Var.m();
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i >= arrayList.size()) {
                return i2;
            }
            yc6 yc6Var = (yc6) arrayList.get(i);
            int i3 = yc6Var.a;
            if (i3 >= 0 && i3 > this.J && (yc6Var.b || !yc6Var.e || yc6Var.g >= m)) {
                i2++;
            }
            i++;
        }
    }

    public abstract void h(int i, int i2, long j);

    public abstract void i();

    public final void j(boolean z) {
        this.h0.run();
        ArrayList arrayList = new ArrayList();
        if (this.a0 != null) {
            for (int i = 0; i < this.a0.size(); i++) {
                uyb uybVar = (uyb) this.a0.get(i);
                ehc ehcVar = new ehc();
                ehcVar.anonymous = uybVar.anonymous;
                ehcVar.my = uybVar.my;
                ehcVar.count = (int) uybVar.stars;
                ehcVar.peer_id = uybVar.peer_id;
                arrayList.add(ehcVar);
            }
        }
        long e = zhf.h(this.R).e();
        bnc defaultSendAs = getDefaultSendAs();
        if (defaultSendAs != null) {
            e = nth.n(defaultSendAs);
        }
        i63 i63Var = new i63((byte) 1);
        e3b e3bVar = new e3b(getContext(), this.R, this.Q, null, null, arrayList, !z, true, e, i63Var);
        ra8 ra8Var = (ra8) this;
        e3bVar.I1 = ra8Var;
        e3bVar.K1 = new kc6(ra8Var);
        e3bVar.show();
    }

    public final void k(int i, int i2, boolean z, long j, TLRPC.TL_textWithEntities tL_textWithEntities, long j2, boolean z2) {
        long j3;
        int i3;
        uyb uybVar;
        zc6 zc6Var;
        boolean z3;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i4 >= arrayList.size()) {
                int i5 = this.R;
                int currentTime = ConnectionsManager.getInstance(i5).getCurrentTime();
                yc6 yc6Var = new yc6();
                yc6Var.d = i;
                yc6Var.b = z;
                yc6Var.c = j;
                yc6Var.f = tL_textWithEntities;
                yc6Var.g = j2;
                yc6Var.a = i2;
                yc6Var.e = TextUtils.isEmpty(tL_textWithEntities.text);
                int b = pj5.b(i5, (int) yc6Var.g, 0);
                long j4 = yc6Var.g;
                long j5 = 0;
                ArrayList arrayList2 = this.s;
                if (j4 <= 0 || b <= 0 || currentTime - yc6Var.d > b) {
                    j3 = 0;
                } else {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= arrayList2.size()) {
                            j3 = j5;
                            zc6Var = null;
                            break;
                        }
                        j3 = j5;
                        if (((zc6) arrayList2.get(i6)).b == j) {
                            zc6Var = (zc6) arrayList2.get(i6);
                            break;
                        } else {
                            i6++;
                            j5 = j3;
                        }
                    }
                    if (zc6Var == null) {
                        zc6Var = new zc6();
                        ArrayList arrayList3 = new ArrayList();
                        zc6Var.f = arrayList3;
                        zc6Var.a = i5;
                        zc6Var.b = j;
                        arrayList3.add(yc6Var);
                        arrayList2.add(0, zc6Var);
                        z3 = true;
                    } else {
                        zc6Var.f.add(yc6Var);
                        this.f.n1();
                        z3 = false;
                    }
                    zc6Var.c();
                    t(true);
                    l();
                    Collections.sort(arrayList2, new ic6(this, (byte) 2));
                    if (!z2) {
                        this.n.O(true);
                    }
                    if (z3) {
                        this.h.m0(0);
                    }
                }
                if (!z2 && yc6Var.e) {
                    long j6 = yc6Var.g;
                    if (j6 > j3) {
                        this.U += j6;
                        i();
                    }
                }
                if (yc6Var.a >= 0) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (yc6Var.a < ((yc6) arrayList.get(size)).a) {
                            i3 = size + 1;
                            break;
                        }
                    }
                }
                i3 = 0;
                arrayList.add(i3, yc6Var);
                if (!z2) {
                    if (arrayList.size() > 2000) {
                        arrayList.subList(2000, arrayList.size()).clear();
                    }
                    this.e.O(true);
                }
                if (i3 <= 0 && !z2 && (!this.c.canScrollVertically(1) || yc6Var.a < 0)) {
                    this.d.g1(0, pm.M(100.0f));
                    int i7 = yc6Var.a;
                    if (i7 > 0) {
                        this.J = i7;
                    }
                }
                invalidate();
                ra8 ra8Var = (ra8) this;
                ln2 ln2Var = ra8Var.m0.B1;
                if (ln2Var != null) {
                    ln2Var.setCount(ra8Var.getUnreadMessagesCount());
                }
                if (!z2 && i2 > 0 && yc6Var.g > j3) {
                    int i8 = 0;
                    while (true) {
                        if (i8 >= this.a0.size()) {
                            uybVar = null;
                            break;
                        } else {
                            if (nth.n(((uyb) this.a0.get(i8)).peer_id) == yc6Var.c) {
                                uybVar = (uyb) this.a0.get(i8);
                                break;
                            }
                            i8++;
                        }
                    }
                    if (uybVar == null) {
                        uybVar = new uyb();
                        uybVar.my = zhf.h(i5).e() == yc6Var.c;
                        uybVar.peer_id = gg7.w1(i5).C1(yc6Var.c);
                        uybVar.stars = j3;
                        for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                            if (((zc6) arrayList2.get(i9)).b == yc6Var.c) {
                                ((zc6) arrayList2.get(i9)).b();
                                uybVar.stars += ((zc6) arrayList2.get(i9)).d;
                            }
                        }
                        this.a0.add(uybVar);
                    }
                    long j7 = uybVar.stars;
                    long j8 = yc6Var.g;
                    long j9 = j7 + j8;
                    uybVar.stars = j9;
                    h((int) j9, (int) j8, yc6Var.c);
                }
                s();
                if (z2) {
                    lc6 lc6Var = this.k0;
                    pm.r(lc6Var);
                    pm.i3(lc6Var, 100L);
                }
                id6 id6Var = this.T;
                if (id6Var != null) {
                    id6Var.O = arrayList;
                    id6Var.P = arrayList2;
                    return;
                }
                return;
            }
            if (((yc6) arrayList.get(i4)).a == i2) {
                return;
            } else {
                i4++;
            }
        }
    }

    public final void l() {
        int i;
        zv5 zv5Var = this.I;
        if (zv5Var != null) {
            pm.r(zv5Var);
            this.I = null;
        }
        int currentTime = ConnectionsManager.getInstance(this.R).getCurrentTime();
        ArrayList arrayList = this.s;
        int size = arrayList.size();
        int i2 = 0;
        long j = Long.MAX_VALUE;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            zc6 zc6Var = (zc6) obj;
            ArrayList arrayList2 = zc6Var.f;
            int size2 = arrayList2.size();
            int i3 = 0;
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                yc6 yc6Var = (yc6) obj2;
                long j2 = yc6Var.g;
                if (j2 > 0) {
                    i = currentTime;
                    i3 = Math.max(i3, pj5.b(zc6Var.a, (int) j2, 0) + yc6Var.d);
                } else {
                    i = currentTime;
                }
                currentTime = i;
            }
            j = Math.min(j, Math.max(0, i3 - r18) * 1000);
            currentTime = currentTime;
        }
        if (j >= Long.MAX_VALUE) {
            return;
        }
        zv5 zv5Var2 = new zv5(this, (byte) 10);
        this.I = zv5Var2;
        pm.i3(zv5Var2, j);
    }

    public final int m(final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final long j2) {
        int i;
        boolean z;
        uyb uybVar;
        int i2 = this.R;
        final int i3 = zhf.h(i2).i();
        final rke rkeVar = new rke();
        rkeVar.call = this.S;
        rkeVar.message = tL_textWithEntities;
        if (j2 > 0) {
            rkeVar.flags |= 1;
            rkeVar.allow_paid_stars = j2;
        }
        rkeVar.random_id = Utilities.b.nextLong();
        rkeVar.flags |= 2;
        rkeVar.send_as = gg7.w1(i2).n1(j);
        ConnectionsManager.getInstance(zhf.w0).sendRequest(rkeVar, new RequestDelegate() { // from class: mc6
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, jxb jxbVar) {
                boolean z2 = tLObject instanceof g8d;
                ad6 ad6Var = ad6.this;
                int i4 = i3;
                if (!z2) {
                    if (jxbVar != null) {
                        pm.h3(new sc2(ad6Var, i4, jxbVar, j2, j, tL_textWithEntities));
                        return;
                    }
                    return;
                }
                g8d g8dVar = (g8d) tLObject;
                ArrayList A0 = gg7.A0(g8dVar, v4d.class);
                int size = A0.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = A0.get(i5);
                    i5++;
                    v4d v4dVar = (v4d) obj;
                    if (rkeVar.random_id == v4dVar.random_id) {
                        int i6 = v4dVar.id;
                        ArrayList arrayList = ad6Var.r;
                        int size2 = arrayList.size();
                        int i7 = 0;
                        while (true) {
                            if (i7 < size2) {
                                Object obj2 = arrayList.get(i7);
                                i7++;
                                yc6 yc6Var = (yc6) obj2;
                                if (yc6Var.a == i4) {
                                    yc6Var.a = i6;
                                    break;
                                }
                            }
                        }
                    }
                }
                gg7.w1(ad6Var.R).d4(g8dVar, false);
            }
        });
        if (this.a0 != null && j2 > 0) {
            int i4 = 0;
            while (true) {
                if (i4 >= this.a0.size()) {
                    uybVar = null;
                    break;
                }
                if (((uyb) this.a0.get(i4)).my) {
                    uybVar = (uyb) this.a0.get(i4);
                    break;
                }
                i4++;
            }
            if (uybVar != null) {
                uybVar.stars += j2;
            } else {
                uyb uybVar2 = new uyb();
                uybVar2.my = true;
                uybVar2.anonymous = false;
                uybVar2.peer_id = gg7.w1(i2).C1(j);
                uybVar2.stars = j2;
                this.a0.add(uybVar2);
            }
        }
        int currentTime = ConnectionsManager.getInstance(zhf.w0).getCurrentTime();
        if (j == this.Q || e()) {
            i = i3;
            z = true;
        } else {
            i = i3;
            z = false;
        }
        k(currentTime, i, z, j, tL_textWithEntities, j2, false);
        int i5 = i;
        p(false, true);
        return i5;
    }

    public final int n(TLRPC.TL_textWithEntities tL_textWithEntities, long j) {
        return m(getDefaultPeerId(), tL_textWithEntities, j);
    }

    public final void o() {
        c41 c41Var = this.d0;
        lc6 lc6Var = this.h0;
        byte b = 0;
        if (c41Var == null || !c41Var.m) {
            j63 j63Var = new j63();
            w31 w31Var = new w31(getContext(), j63Var);
            this.e0 = w31Var;
            w31Var.a.f(R.raw.stars_topup, 32, 32, null);
            this.e0.b.setText(getStarsToastTitle());
            a41 a41Var = new a41(j63Var, getContext(), true, false);
            this.f0 = a41Var;
            a41Var.e(rf6.M0(2131744441, null));
            this.f0.b = new lc6((ra8) this, b);
            v31 v31Var = new v31(getContext(), j63Var);
            this.g0 = v31Var;
            v31Var.b = 5000L;
            v31Var.setColor(ave.u0(ave.pj, j63Var));
            this.f0.addView(this.g0, g2i.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
            this.f0.e.setPadding(pm.M(12.0f), pm.M(8.0f), pm.M(30.0f), pm.M(8.0f));
            this.e0.setButton(this.f0);
            c41 f = c41.f(this.b, this.e0, -1);
            this.d0 = f;
            f.s = false;
            f.k(true);
            this.d0.w = lc6Var;
        }
        this.V++;
        g(getDefaultPeerId());
        h(getTotalMyStars(), (int) this.V, getDefaultPeerId());
        this.e0.b.setText(getStarsToastTitle());
        this.e0.c.setText(getStarsToastSubtitle());
        this.g0.b = 5000L;
        pm.r(lc6Var);
        pm.i3(lc6Var, 5000L);
        long j = this.V;
        f18 f18Var = ((ra8) this).m0.D1;
        e18 e18Var = f18Var.a;
        e18Var.c(f18Var);
        if (e18Var.s) {
            e18Var.s = false;
            e18Var.a(1.0f, null);
        }
        ArrayList arrayList = e18Var.e;
        while (arrayList.size() > 4) {
            ((a79) arrayList.remove(0)).y(true);
        }
        int[] iArr = e18Var.f;
        a79 a79Var = new a79(iArr[Utilities.c.nextInt(iArr.length)], pm.M(70.0f), pm.M(70.0f));
        a79Var.N(e18Var);
        a79Var.F(true);
        a79Var.G(0);
        a79Var.start();
        arrayList.add(a79Var);
        e18Var.invalidate();
        wo woVar = e18Var.c;
        woVar.a();
        woVar.t("+".concat(rf6.E(j, ',')), true, true);
        c18 c18Var = e18Var.d;
        pm.r(c18Var);
        pm.i3(c18Var, 1500L);
        f18Var.getLocationInWindow(f18Var.J);
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - f18Var.H;
        float f2 = f18Var.I;
        if (j2 < 100) {
            f18Var.I = f2 + 0.5f;
        } else {
            f18Var.I = Utilities.i(1.0f - ((j2 - 100) / 200.0f), 1.0f, 0.0f) * f2;
            LaunchActivity.b0((f18Var.getWidth() / 2.0f) + r0[0], (f18Var.getHeight() / 2.0f) + r0[1], Utilities.i(f18Var.I, 0.9f, 0.3f));
            f18Var.I = 0.0f;
            f18Var.H = currentTimeMillis;
        }
        i();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        setAllowTouches(true);
        super.onAttachedToWindow();
        if (this.S != null) {
            lc6 lc6Var = this.c0;
            pm.r(lc6Var);
            pm.h3(lc6Var);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.S != null) {
            pm.r(this.c0);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || motionEvent.getY() >= r()) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || motionEvent.getY() >= r()) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    public abstract void p(boolean z, boolean z2);

    public final boolean q(long j, c2c c2cVar) {
        boolean z;
        c2c c2cVar2 = this.S;
        if ((c2cVar2 == null ? 0L : c2cVar2.id) != (c2cVar != null ? c2cVar.id : 0L)) {
            this.r.clear();
            z = true;
            this.e.O(true);
        } else {
            z = false;
        }
        c2c c2cVar3 = this.S;
        int i = ws7.I2;
        int i2 = this.R;
        if (c2cVar3 != null) {
            ws7.f(i2).n(this, i);
        }
        this.Q = j;
        this.S = c2cVar;
        if (c2cVar != null) {
            ws7.f(i2).b(this, i);
        }
        if (z) {
            this.h0.run();
            lc6 lc6Var = this.c0;
            if (c2cVar == null) {
                pm.r(lc6Var);
                return z;
            }
            lc6Var.run();
        }
        return z;
    }

    public final float r() {
        return Math.max(Math.max(0.0f, this.O - r0.getTop()), getListViewContentTop()) + this.c.getY();
    }

    public final void s() {
        xc6 xc6Var;
        zc6 zc6Var;
        tc6 tc6Var;
        yc6 yc6Var;
        HashMap hashMap = this.w;
        hashMap.clear();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.a0;
        if (arrayList2 != null) {
            arrayList.addAll(arrayList2);
        }
        Collections.sort(arrayList, new ic6((byte) 1));
        int size = arrayList.size();
        int i = 0;
        int i2 = TLObject.FLAG_31;
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            uyb uybVar = (uyb) obj;
            int i5 = (int) uybVar.stars;
            if (i5 != i2) {
                i3++;
                i2 = i5;
            }
            if (i3 > 3) {
                break;
            } else {
                hashMap.put(Long.valueOf(nth.n(uybVar.peer_id)), Integer.valueOf(i3));
            }
        }
        int i6 = 0;
        while (true) {
            pv pvVar = this.c;
            if (i6 >= pvVar.getChildCount()) {
                break;
            }
            View childAt = pvVar.getChildAt(i6);
            if ((childAt instanceof tc6) && (yc6Var = (tc6Var = (tc6) childAt).O) != null) {
                int d = d(yc6Var.c);
                yc6 yc6Var2 = tc6Var.O;
                if (d != yc6Var2.h) {
                    yc6Var2.h = d;
                    tc6Var.set(yc6Var2);
                }
            }
            i6++;
        }
        int i7 = 0;
        while (true) {
            ArrayList arrayList3 = this.r;
            if (i7 >= arrayList3.size()) {
                break;
            }
            yc6 yc6Var3 = (yc6) arrayList3.get(i7);
            int d2 = d(yc6Var3.c);
            if (d2 != yc6Var3.h) {
                yc6Var3.h = d2;
            }
            i7++;
        }
        int i8 = 0;
        while (true) {
            pve pveVar = this.f;
            if (i8 >= pveVar.getChildCount()) {
                break;
            }
            View childAt2 = pveVar.getChildAt(i8);
            if ((childAt2 instanceof xc6) && (zc6Var = (xc6Var = (xc6) childAt2).f) != null) {
                int d3 = d(zc6Var.b);
                zc6 zc6Var2 = xc6Var.f;
                if (d3 != zc6Var2.e) {
                    zc6Var2.e = d3;
                    xc6Var.set(zc6Var2);
                }
            }
            i8++;
        }
        while (true) {
            ArrayList arrayList4 = this.s;
            if (i >= arrayList4.size()) {
                return;
            }
            zc6 zc6Var3 = (zc6) arrayList4.get(i);
            int d4 = d(zc6Var3.b);
            if (d4 != zc6Var3.e) {
                zc6Var3.e = d4;
            }
            i++;
        }
    }

    public void setAllowTouches(boolean z) {
        this.K = z;
    }

    public void setLivePlayer(id6 id6Var) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        boolean z = this.T == null;
        this.T = id6Var;
        if (!z || id6Var == null || (arrayList = id6Var.O) == null || (arrayList2 = id6Var.P) == null || arrayList == (arrayList3 = this.r) || arrayList2 == (arrayList4 = this.s) || !arrayList3.isEmpty() || !arrayList4.isEmpty()) {
            return;
        }
        arrayList3.addAll(id6Var.O);
        arrayList4.addAll(id6Var.P);
        this.e.O(true);
        ConnectionsManager.getInstance(this.R).getCurrentTime();
        Collections.sort(arrayList4, new ic6(this, (byte) 2));
        this.n.O(true);
        t(false);
    }

    public final void t(boolean z) {
        ArrayList arrayList = this.s;
        if (z && this.N == (!arrayList.isEmpty())) {
            return;
        }
        boolean isEmpty = arrayList.isEmpty();
        this.N = !isEmpty;
        pve pveVar = this.f;
        pv pvVar = this.c;
        if (z) {
            ViewPropertyAnimator translationY = pvVar.animate().translationY(this.N ? 0.0f : pm.M(35.0f));
            t43 t43Var = t43.h;
            translationY.setInterpolator(t43Var).setUpdateListener(new c76(this, (byte) 3)).setDuration(420L).start();
            pveVar.animate().translationY(this.N ? 0.0f : pm.M(35.0f)).alpha(this.N ? 1.0f : 0.0f).setInterpolator(t43Var).setDuration(420L).start();
            return;
        }
        pvVar.setTranslationY(!isEmpty ? 0.0f : pm.M(35.0f));
        pveVar.setTranslationY(this.N ? 0.0f : pm.M(35.0f));
        pveVar.setAlpha(this.N ? 1.0f : 0.0f);
        invalidate();
    }
}
