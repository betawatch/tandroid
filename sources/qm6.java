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
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public abstract class qm6 extends FrameLayout implements a38 {
    public boolean H;
    public m46 I;
    public int J;
    public boolean K;
    public long L;
    public final t63 M;
    public boolean N;
    public float O;
    public float P;
    public long Q;
    public final int R;
    public TLRPC.InputGroupCall S;
    public ym6 T;
    public long U;
    public long V;
    public boolean W;
    public final View a;
    public ArrayList a0;
    public final FrameLayout b;
    public boolean b0;
    public final cw c;
    public final am6 c0;
    public final xh6 d;
    public q51 d0;
    public final zb e;
    public k51 e0;
    public final esd f;
    public o51 f0;
    public j51 g0;
    public final xh6 h;
    public final am6 h0;
    public ValueAnimator i0;
    public boolean j0;
    public final am6 k0;
    public final wde n;
    public final ArrayList r;
    public final ArrayList s;
    public final HashMap w;
    public long x;
    public int y;

    public qm6(Context context, ewb ewbVar, tvb tvbVar, View view, FrameLayout frameLayout) {
        super(context);
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = new HashMap();
        this.J = -1;
        final byte b = 1;
        this.K = true;
        this.M = new t63((byte) 13);
        int i = mfe.w0;
        this.R = i;
        this.a0 = new ArrayList();
        final tl8 tl8Var = (tl8) this;
        this.c0 = new am6(tl8Var, b);
        byte b2 = 2;
        this.h0 = new am6(tl8Var, b2);
        final byte b3 = 0;
        this.j0 = false;
        this.k0 = new am6(tl8Var, (byte) 3);
        this.a = view;
        this.b = frameLayout;
        view.setAlpha(0.5f);
        cw cwVar = new cw((byte) 25, context, tl8Var);
        this.c = cwVar;
        cwVar.setWillNotDraw(false);
        xh6 xh6Var = new xh6(1, true);
        this.d = xh6Var;
        cwVar.setLayoutManager(xh6Var);
        zb zbVar = new zb(tl8Var, cwVar, context, i, new jhe() { // from class: yl6
            @Override // jhe
            public final void a(Object obj, Object obj2) {
                byte b4 = b3;
                int i2 = 0;
                tl8 tl8Var2 = tl8Var;
                ArrayList arrayList = (ArrayList) obj;
                switch (b4) {
                    case 0:
                        ArrayList arrayList2 = tl8Var2.r;
                        ym6 ym6Var = tl8Var2.T;
                        long m = ym6Var == null ? 0L : ym6Var.m();
                        tl8Var2.L = m;
                        while (i2 < arrayList2.size()) {
                            om6 om6Var = (om6) arrayList2.get(i2);
                            if (om6Var.b || !om6Var.e || om6Var.g >= m) {
                                int i3 = im6.b;
                                lce M = lce.M(im6.class);
                                M.H = om6Var;
                                arrayList.add(M);
                            }
                            i2++;
                        }
                        break;
                    default:
                        ArrayList arrayList3 = tl8Var2.s;
                        while (i2 < arrayList3.size()) {
                            pm6 pm6Var = (pm6) arrayList3.get(i2);
                            int i4 = mm6.b;
                            lce M2 = lce.M(mm6.class);
                            M2.H = pm6Var;
                            arrayList.add(M2);
                            i2++;
                        }
                        break;
                }
            }
        }, new ua3(), (byte) 2);
        this.e = zbVar;
        cwVar.setAdapter(zbVar);
        zbVar.r = false;
        cwVar.setPadding(an.M(8.0f), an.M(7.5f), an.M(8.0f), an.M(7.5f));
        cwVar.setClipToPadding(false);
        addView(cwVar, tzg.d(-1, -1.0f, 87, 0.0f, 0.0f, 0.0f, 34.0f));
        cwVar.setOnItemClickListener(new ht(tl8Var, tvbVar, ewbVar, b2));
        dm6 dm6Var = new dm6(tl8Var);
        dm6Var.m = false;
        dm6Var.C = false;
        d93 d93Var = d93.h;
        dm6Var.o(d93Var);
        dm6Var.n(280L);
        dm6Var.D = (byte) 14;
        cwVar.setItemAnimator(dm6Var);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.msg_arrowright);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setRotation(90.0f);
        imageView.setBackground(ord.d0(1090519039, 1, -1));
        imageView.setOnClickListener(new t75(tl8Var, (byte) 25));
        esd esdVar = new esd(context, null, (byte) 8);
        this.f = esdVar;
        esdVar.setWillNotDraw(false);
        xh6 xh6Var2 = new xh6(0, false);
        this.h = xh6Var2;
        esdVar.setLayoutManager(xh6Var2);
        wde wdeVar = new wde(esdVar, context, i, 0, false, new jhe() { // from class: yl6
            @Override // jhe
            public final void a(Object obj, Object obj2) {
                byte b4 = b;
                int i2 = 0;
                tl8 tl8Var2 = tl8Var;
                ArrayList arrayList = (ArrayList) obj;
                switch (b4) {
                    case 0:
                        ArrayList arrayList2 = tl8Var2.r;
                        ym6 ym6Var = tl8Var2.T;
                        long m = ym6Var == null ? 0L : ym6Var.m();
                        tl8Var2.L = m;
                        while (i2 < arrayList2.size()) {
                            om6 om6Var = (om6) arrayList2.get(i2);
                            if (om6Var.b || !om6Var.e || om6Var.g >= m) {
                                int i3 = im6.b;
                                lce M = lce.M(im6.class);
                                M.H = om6Var;
                                arrayList.add(M);
                            }
                            i2++;
                        }
                        break;
                    default:
                        ArrayList arrayList3 = tl8Var2.s;
                        while (i2 < arrayList3.size()) {
                            pm6 pm6Var = (pm6) arrayList3.get(i2);
                            int i4 = mm6.b;
                            lce M2 = lce.M(mm6.class);
                            M2.H = pm6Var;
                            arrayList.add(M2);
                            i2++;
                        }
                        break;
                }
            }
        }, null);
        this.n = wdeVar;
        esdVar.setAdapter(wdeVar);
        wdeVar.r = false;
        esdVar.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        esdVar.setClipToPadding(false);
        addView(esdVar, tzg.d(-1, 26.0f, 87, 0.0f, 0.0f, 0.0f, 9.66f));
        esdVar.setOnItemClickListener(new zl6(tl8Var));
        em6 em6Var = new em6();
        em6Var.m = false;
        em6Var.C = false;
        em6Var.o(d93Var);
        em6Var.n(350L);
        esdVar.setItemAnimator(em6Var);
        t(false);
    }

    private long getDefaultPeerId() {
        TLRPC.Peer defaultSendAs = getDefaultSendAs();
        ym6 ym6Var = this.T;
        if (ym6Var != null && ym6Var.o()) {
            if (this.T.s == null ? false : !r1.messages_enabled) {
                return this.Q;
            }
        }
        return defaultSendAs == null ? mfe.h(this.R).e() : dm3.n(defaultSendAs);
    }

    private int getListViewTop() {
        cw cwVar = this.c;
        int height = cwVar.getHeight();
        for (int i = 0; i < cwVar.getChildCount(); i++) {
            height = Math.min(cwVar.getChildAt(i).getTop(), height);
        }
        return cwVar.getHeight() - height;
    }

    private CharSequence getStarsToastSubtitle() {
        return an.X2(qo6.H(',', "PaidMessageSentSubtitle", Math.max(0, (int) this.V)));
    }

    private String getStarsToastTitle() {
        return qo6.M0(2131744478, null);
    }

    private int getTotalMyStars() {
        int i = (int) this.V;
        for (int i2 = 0; i2 < this.a0.size(); i2++) {
            if (((TL_phone.groupCallDonor) this.a0.get(i2)).my) {
                i = (int) (i + ((TL_phone.groupCallDonor) this.a0.get(i2)).stars);
            }
        }
        return i;
    }

    public final void a() {
        this.V = 0L;
        g(getDefaultPeerId());
        pb8 pb8Var = ((tl8) this).m0.D1;
        ob8 ob8Var = pb8Var.a;
        ob8Var.c(pb8Var);
        ob8Var.b();
        i();
    }

    public final void b(int i) {
        ArrayList arrayList;
        om6 om6Var;
        ArrayList arrayList2;
        boolean z;
        byte b = 0;
        int i2 = 0;
        while (true) {
            arrayList = this.r;
            if (i2 >= arrayList.size()) {
                i2 = -1;
                om6Var = null;
                break;
            } else {
                if (((om6) arrayList.get(i2)).a == i) {
                    om6Var = (om6) arrayList.get(i2);
                    break;
                }
                i2++;
            }
        }
        if (om6Var != null) {
            if (om6Var.a < 0 && om6Var.e) {
                long j = om6Var.g;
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
                if (((pm6) arrayList2.get(i3)).f.contains(om6Var)) {
                    ((pm6) arrayList2.get(i3)).f.remove(om6Var);
                    if (((pm6) arrayList2.get(i3)).f.isEmpty()) {
                        arrayList2.remove(i3);
                        z = true;
                    } else {
                        ((pm6) arrayList2.get(i3)).c();
                        l();
                    }
                } else {
                    i3++;
                }
            }
            z = false;
            arrayList.remove(i2);
            this.e.O(true);
            if (z) {
                ConnectionsManager.getInstance(this.R).getCurrentTime();
                Collections.sort(arrayList2, new cm6(this, b));
                this.n.O(true);
                s();
                t(true);
            }
        }
    }

    public final jm6 c(int i) {
        jm6 jm6Var;
        om6 om6Var;
        int i2 = 0;
        while (true) {
            cw cwVar = this.c;
            if (i2 >= cwVar.getChildCount()) {
                return null;
            }
            View childAt = cwVar.getChildAt(i2);
            if ((childAt instanceof jm6) && (om6Var = (jm6Var = (jm6) childAt).O) != null && om6Var.a == i) {
                return jm6Var;
            }
            i2++;
        }
    }

    public final int d(long j) {
        return ((Integer) Map.-EL.getOrDefault(this.w, Long.valueOf(j), 0)).intValue();
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.I2) {
            int i3 = 0;
            long longValue = ((Long) objArr[0]).longValue();
            TLObject tLObject = (TLObject) objArr[1];
            boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
            if (tLObject instanceof jcc) {
                jcc jccVar = (jcc) tLObject;
                TLRPC.InputGroupCall inputGroupCall = this.S;
                if (inputGroupCall == null || inputGroupCall.id != longValue) {
                    return;
                }
                k3c k3cVar = jccVar.message;
                int i4 = k3cVar.date;
                int i5 = k3cVar.id;
                boolean z = k3cVar.from_admin;
                long n = dm3.n(k3cVar.from_id);
                k3c k3cVar2 = jccVar.message;
                k(i4, i5, z, n, k3cVar2.message, k3cVar2.paid_message_stars, booleanValue);
                return;
            }
            if (tLObject instanceof gbc) {
                gbc gbcVar = (gbc) tLObject;
                TLRPC.InputGroupCall inputGroupCall2 = this.S;
                if (inputGroupCall2 == null || inputGroupCall2.id != longValue) {
                    return;
                }
                ArrayList<Integer> arrayList = gbcVar.messages;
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
        cw cwVar = this.c;
        if (view != cwVar) {
            return super.drawChild(canvas, view, j);
        }
        if (cwVar.getAlpha() <= 0.0f) {
            return true;
        }
        float max = Math.max(0.0f, this.O - cwVar.getTop()) + cwVar.getY();
        canvas.saveLayerAlpha(cwVar.getX(), cwVar.getY(), cwVar.getX() + cwVar.getWidth(), cwVar.getY() + cwVar.getHeight(), e38.d4, 31);
        canvas.save();
        canvas.translate(0.0f, Math.min((cwVar.getY() + cwVar.getHeight()) - max, getListViewTop()) * (1.0f - cwVar.getAlpha()));
        canvas.clipRect(0.0f, max, getWidth(), getHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        RectF rectF = an.P;
        rectF.set(0.0f, max, getWidth(), an.M(12.0f) + max);
        t63 t63Var = this.M;
        t63Var.l(canvas, rectF, 1, 1.0f);
        rectF.set(0.0f, (cwVar.getY() + cwVar.getHeight()) - an.M(12.0f), getWidth(), cwVar.getHeight() + cwVar.getBottom());
        t63Var.l(canvas, rectF, 3, 1.0f);
        canvas.restore();
        return drawChild;
    }

    public final boolean e() {
        TLRPC.InputGroupCall inputGroupCall;
        TLRPC.GroupCall groupCall;
        if (getDefaultPeerId() < 0 && getDefaultPeerId() != this.Q) {
            return false;
        }
        long j = this.Q;
        int i = this.R;
        if (j >= 0) {
            return j == mfe.h(i).e();
        }
        ym6 ym6Var = this.T;
        if (ym6Var == null || (inputGroupCall = this.S) == null || inputGroupCall.id != ym6Var.j() || (groupCall = this.T.s) == null || !groupCall.creator) {
            return yg2.w(14, kq7.w1(i).O0(Long.valueOf(-this.Q)));
        }
        return true;
    }

    public final Integer f(Long l) {
        this.h0.run();
        this.V = l.longValue();
        q51 I = new x51(this.b, new ua3()).I(R.raw.stars_topup, getStarsToastTitle(), getStarsToastSubtitle());
        boolean z = false;
        I.s = false;
        I.k(true);
        this.V = 0L;
        this.W = true;
        int n = n(new TLRPC.TL_textWithEntities(), l.longValue());
        ym6 ym6Var = this.T;
        long m = ym6Var != null ? ym6Var.m() : 0L;
        if (getDefaultPeerId() == this.Q && e()) {
            z = true;
        }
        return (l.longValue() >= m || z) ? Integer.valueOf(n) : Integer.valueOf(TLObject.FLAG_31);
    }

    public abstract void g(long j);

    public TLRPC.Peer getDefaultSendAs() {
        return null;
    }

    public int getListViewContentTop() {
        cw cwVar = this.c;
        int height = cwVar.getHeight();
        for (int i = 0; i < cwVar.getChildCount(); i++) {
            height = Math.min(cwVar.getChildAt(i).getTop(), height);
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
        ym6 ym6Var = this.T;
        long m = ym6Var == null ? 0L : ym6Var.m();
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i >= arrayList.size()) {
                return i2;
            }
            om6 om6Var = (om6) arrayList.get(i);
            int i3 = om6Var.a;
            if (i3 >= 0 && i3 > this.J && (om6Var.b || !om6Var.e || om6Var.g >= m)) {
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
                TL_phone.groupCallDonor groupcalldonor = (TL_phone.groupCallDonor) this.a0.get(i);
                TLRPC.TL_messageReactor tL_messageReactor = new TLRPC.TL_messageReactor();
                tL_messageReactor.anonymous = groupcalldonor.anonymous;
                tL_messageReactor.my = groupcalldonor.my;
                tL_messageReactor.count = (int) groupcalldonor.stars;
                tL_messageReactor.peer_id = groupcalldonor.peer_id;
                arrayList.add(tL_messageReactor);
            }
        }
        long e = mfe.h(this.R).e();
        TLRPC.Peer defaultSendAs = getDefaultSendAs();
        if (defaultSendAs != null) {
            e = dm3.n(defaultSendAs);
        }
        ta3 ta3Var = new ta3((byte) 1);
        njb njbVar = new njb(getContext(), this.R, this.Q, null, null, arrayList, !z, true, e, ta3Var);
        tl8 tl8Var = (tl8) this;
        njbVar.I1 = tl8Var;
        njbVar.K1 = new zl6(tl8Var);
        njbVar.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k(int i, int i2, boolean z, long j, TLRPC.TL_textWithEntities tL_textWithEntities, long j2, boolean z2) {
        long j3;
        int i3;
        TL_phone.groupCallDonor groupcalldonor;
        pm6 pm6Var;
        Object[] objArr;
        Object[] objArr2 = 0;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i4 >= arrayList.size()) {
                int i5 = this.R;
                int currentTime = ConnectionsManager.getInstance(i5).getCurrentTime();
                om6 om6Var = new om6();
                om6Var.d = i;
                om6Var.b = z;
                om6Var.c = j;
                om6Var.f = tL_textWithEntities;
                om6Var.g = j2;
                om6Var.a = i2;
                om6Var.e = TextUtils.isEmpty(tL_textWithEntities.text);
                int b = gs5.b(i5, (int) om6Var.g, 0);
                long j4 = om6Var.g;
                long j5 = 0;
                ArrayList arrayList2 = this.s;
                if (j4 <= 0 || b <= 0 || currentTime - om6Var.d > b) {
                    j3 = 0;
                } else {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= arrayList2.size()) {
                            j3 = j5;
                            pm6Var = null;
                            break;
                        }
                        j3 = j5;
                        if (((pm6) arrayList2.get(i6)).b == j) {
                            pm6Var = (pm6) arrayList2.get(i6);
                            break;
                        } else {
                            i6++;
                            j5 = j3;
                        }
                    }
                    if (pm6Var == null) {
                        pm6Var = new pm6();
                        ArrayList arrayList3 = new ArrayList();
                        pm6Var.f = arrayList3;
                        pm6Var.a = i5;
                        pm6Var.b = j;
                        arrayList3.add(om6Var);
                        arrayList2.add(0, pm6Var);
                        objArr = true;
                    } else {
                        pm6Var.f.add(om6Var);
                        this.f.n1();
                        objArr = false;
                    }
                    pm6Var.c();
                    t(true);
                    l();
                    Collections.sort(arrayList2, new cm6(this, objArr2 == true ? 1 : 0));
                    if (!z2) {
                        this.n.O(true);
                    }
                    if (objArr != false) {
                        this.h.m0(0);
                    }
                }
                if (!z2 && om6Var.e) {
                    long j6 = om6Var.g;
                    if (j6 > j3) {
                        this.U += j6;
                        i();
                    }
                }
                if (om6Var.a >= 0) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (om6Var.a < ((om6) arrayList.get(size)).a) {
                            i3 = size + 1;
                            break;
                        }
                    }
                }
                i3 = 0;
                arrayList.add(i3, om6Var);
                if (!z2) {
                    if (arrayList.size() > 2000) {
                        arrayList.subList(2000, arrayList.size()).clear();
                    }
                    this.e.O(true);
                }
                if (i3 <= 0 && !z2 && (!this.c.canScrollVertically(1) || om6Var.a < 0)) {
                    this.d.g1(0, an.M(100.0f));
                    int i7 = om6Var.a;
                    if (i7 > 0) {
                        this.J = i7;
                    }
                }
                invalidate();
                tl8 tl8Var = (tl8) this;
                nr2 nr2Var = tl8Var.m0.B1;
                if (nr2Var != null) {
                    nr2Var.setCount(tl8Var.getUnreadMessagesCount());
                }
                if (!z2 && i2 > 0 && om6Var.g > j3) {
                    int i8 = 0;
                    while (true) {
                        if (i8 >= this.a0.size()) {
                            groupcalldonor = null;
                            break;
                        } else {
                            if (dm3.n(((TL_phone.groupCallDonor) this.a0.get(i8)).peer_id) == om6Var.c) {
                                groupcalldonor = (TL_phone.groupCallDonor) this.a0.get(i8);
                                break;
                            }
                            i8++;
                        }
                    }
                    if (groupcalldonor == null) {
                        groupcalldonor = new TL_phone.groupCallDonor();
                        groupcalldonor.my = mfe.h(i5).e() == om6Var.c;
                        groupcalldonor.peer_id = kq7.w1(i5).C1(om6Var.c);
                        groupcalldonor.stars = j3;
                        for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                            if (((pm6) arrayList2.get(i9)).b == om6Var.c) {
                                ((pm6) arrayList2.get(i9)).b();
                                groupcalldonor.stars += ((pm6) arrayList2.get(i9)).d;
                            }
                        }
                        this.a0.add(groupcalldonor);
                    }
                    long j7 = groupcalldonor.stars;
                    long j8 = om6Var.g;
                    long j9 = j7 + j8;
                    groupcalldonor.stars = j9;
                    h((int) j9, (int) j8, om6Var.c);
                }
                s();
                if (z2) {
                    am6 am6Var = this.k0;
                    an.r(am6Var);
                    an.i3(am6Var, 100L);
                }
                ym6 ym6Var = this.T;
                if (ym6Var != null) {
                    ym6Var.O = arrayList;
                    ym6Var.P = arrayList2;
                    return;
                }
                return;
            }
            if (((om6) arrayList.get(i4)).a == i2) {
                return;
            } else {
                i4++;
            }
        }
    }

    public final void l() {
        int i;
        m46 m46Var = this.I;
        if (m46Var != null) {
            an.r(m46Var);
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
            pm6 pm6Var = (pm6) obj;
            ArrayList arrayList2 = pm6Var.f;
            int size2 = arrayList2.size();
            int i3 = 0;
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                om6 om6Var = (om6) obj2;
                long j2 = om6Var.g;
                if (j2 > 0) {
                    i = currentTime;
                    i3 = Math.max(i3, gs5.b(pm6Var.a, (int) j2, 0) + om6Var.d);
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
        m46 m46Var2 = new m46(this, (byte) 11);
        this.I = m46Var2;
        an.i3(m46Var2, j);
    }

    public final int m(final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final long j2) {
        int i;
        boolean z;
        TL_phone.groupCallDonor groupcalldonor;
        int i2 = this.R;
        final int i3 = mfe.h(i2).i();
        final vgd vgdVar = new vgd();
        vgdVar.call = this.S;
        vgdVar.message = tL_textWithEntities;
        if (j2 > 0) {
            vgdVar.flags |= 1;
            vgdVar.allow_paid_stars = j2;
        }
        vgdVar.random_id = Utilities.b.nextLong();
        vgdVar.flags |= 2;
        vgdVar.send_as = kq7.w1(i2).n1(j);
        ConnectionsManager.getInstance(mfe.w0).sendRequest(vgdVar, new RequestDelegate() { // from class: bm6
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                boolean z2 = tLObject instanceof TLRPC.Updates;
                qm6 qm6Var = qm6.this;
                int i4 = i3;
                if (!z2) {
                    if (tL_error != null) {
                        an.h3(new jg2(qm6Var, i4, tL_error, j2, j, tL_textWithEntities));
                        return;
                    }
                    return;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                ArrayList A0 = kq7.A0(updates, scc.class);
                int size = A0.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = A0.get(i5);
                    i5++;
                    scc sccVar = (scc) obj;
                    if (vgdVar.random_id == sccVar.random_id) {
                        int i6 = sccVar.id;
                        ArrayList arrayList = qm6Var.r;
                        int size2 = arrayList.size();
                        int i7 = 0;
                        while (true) {
                            if (i7 < size2) {
                                Object obj2 = arrayList.get(i7);
                                i7++;
                                om6 om6Var = (om6) obj2;
                                if (om6Var.a == i4) {
                                    om6Var.a = i6;
                                    break;
                                }
                            }
                        }
                    }
                }
                kq7.w1(qm6Var.R).f4(updates, false);
            }
        });
        if (this.a0 != null && j2 > 0) {
            int i4 = 0;
            while (true) {
                if (i4 >= this.a0.size()) {
                    groupcalldonor = null;
                    break;
                }
                if (((TL_phone.groupCallDonor) this.a0.get(i4)).my) {
                    groupcalldonor = (TL_phone.groupCallDonor) this.a0.get(i4);
                    break;
                }
                i4++;
            }
            if (groupcalldonor != null) {
                groupcalldonor.stars += j2;
            } else {
                TL_phone.groupCallDonor groupcalldonor2 = new TL_phone.groupCallDonor();
                groupcalldonor2.my = true;
                groupcalldonor2.anonymous = false;
                groupcalldonor2.peer_id = kq7.w1(i2).C1(j);
                groupcalldonor2.stars = j2;
                this.a0.add(groupcalldonor2);
            }
        }
        int currentTime = ConnectionsManager.getInstance(mfe.w0).getCurrentTime();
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
        q51 q51Var = this.d0;
        am6 am6Var = this.h0;
        byte b = 0;
        if (q51Var == null || !q51Var.m) {
            ua3 ua3Var = new ua3();
            k51 k51Var = new k51(getContext(), ua3Var);
            this.e0 = k51Var;
            k51Var.a.f(R.raw.stars_topup, 32, 32, null);
            this.e0.b.setText(getStarsToastTitle());
            o51 o51Var = new o51(ua3Var, getContext(), true, false);
            this.f0 = o51Var;
            o51Var.e(qo6.M0(2131744476, null));
            this.f0.b = new am6((tl8) this, b);
            j51 j51Var = new j51(getContext(), ua3Var);
            this.g0 = j51Var;
            j51Var.b = 5000L;
            j51Var.setColor(ord.u0(ord.pj, ua3Var));
            this.f0.addView(this.g0, tzg.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
            this.f0.e.setPadding(an.M(12.0f), an.M(8.0f), an.M(30.0f), an.M(8.0f));
            this.e0.setButton(this.f0);
            q51 f = q51.f(this.b, this.e0, -1);
            this.d0 = f;
            f.s = false;
            f.k(true);
            this.d0.w = am6Var;
        }
        this.V++;
        g(getDefaultPeerId());
        h(getTotalMyStars(), (int) this.V, getDefaultPeerId());
        this.e0.b.setText(getStarsToastTitle());
        this.e0.c.setText(getStarsToastSubtitle());
        this.g0.b = 5000L;
        an.r(am6Var);
        an.i3(am6Var, 5000L);
        long j = this.V;
        pb8 pb8Var = ((tl8) this).m0.D1;
        ob8 ob8Var = pb8Var.a;
        ob8Var.c(pb8Var);
        if (ob8Var.s) {
            ob8Var.s = false;
            ob8Var.a(1.0f, null);
        }
        ArrayList arrayList = ob8Var.e;
        while (arrayList.size() > 4) {
            ((qj9) arrayList.remove(0)).y(true);
        }
        int[] iArr = ob8Var.f;
        qj9 qj9Var = new qj9(iArr[Utilities.c.nextInt(iArr.length)], an.M(70.0f), an.M(70.0f));
        qj9Var.N(ob8Var);
        qj9Var.F(true);
        qj9Var.G(0);
        qj9Var.start();
        arrayList.add(qj9Var);
        ob8Var.invalidate();
        hp hpVar = ob8Var.c;
        hpVar.a();
        hpVar.t("+".concat(qo6.E(j, ',')), true, true);
        mb8 mb8Var = ob8Var.d;
        an.r(mb8Var);
        an.i3(mb8Var, 1500L);
        pb8Var.getLocationInWindow(pb8Var.J);
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - pb8Var.H;
        float f2 = pb8Var.I;
        if (j2 < 100) {
            pb8Var.I = f2 + 0.5f;
        } else {
            pb8Var.I = Utilities.i(1.0f - ((j2 - 100) / 200.0f), 1.0f, 0.0f) * f2;
            LaunchActivity.b0((pb8Var.getWidth() / 2.0f) + r0[0], (pb8Var.getHeight() / 2.0f) + r0[1], Utilities.i(pb8Var.I, 0.9f, 0.3f));
            pb8Var.I = 0.0f;
            pb8Var.H = currentTimeMillis;
        }
        i();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        setAllowTouches(true);
        super.onAttachedToWindow();
        if (this.S != null) {
            am6 am6Var = this.c0;
            an.r(am6Var);
            an.h3(am6Var);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.S != null) {
            an.r(this.c0);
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

    public final boolean q(long j, TLRPC.InputGroupCall inputGroupCall) {
        boolean z;
        TLRPC.InputGroupCall inputGroupCall2 = this.S;
        if ((inputGroupCall2 == null ? 0L : inputGroupCall2.id) != (inputGroupCall != null ? inputGroupCall.id : 0L)) {
            this.r.clear();
            z = true;
            this.e.O(true);
        } else {
            z = false;
        }
        TLRPC.InputGroupCall inputGroupCall3 = this.S;
        int i = e38.I2;
        int i2 = this.R;
        if (inputGroupCall3 != null) {
            e38.f(i2).n(this, i);
        }
        this.Q = j;
        this.S = inputGroupCall;
        if (inputGroupCall != null) {
            e38.f(i2).b(this, i);
        }
        if (z) {
            this.h0.run();
            am6 am6Var = this.c0;
            if (inputGroupCall == null) {
                an.r(am6Var);
                return z;
            }
            am6Var.run();
        }
        return z;
    }

    public final float r() {
        return Math.max(Math.max(0.0f, this.O - r0.getTop()), getListViewContentTop()) + this.c.getY();
    }

    public final void s() {
        nm6 nm6Var;
        pm6 pm6Var;
        jm6 jm6Var;
        om6 om6Var;
        HashMap hashMap = this.w;
        hashMap.clear();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.a0;
        if (arrayList2 != null) {
            arrayList.addAll(arrayList2);
        }
        Collections.sort(arrayList, new v43((byte) 29));
        int size = arrayList.size();
        int i = 0;
        int i2 = TLObject.FLAG_31;
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            TL_phone.groupCallDonor groupcalldonor = (TL_phone.groupCallDonor) obj;
            int i5 = (int) groupcalldonor.stars;
            if (i5 != i2) {
                i3++;
                i2 = i5;
            }
            if (i3 > 3) {
                break;
            } else {
                hashMap.put(Long.valueOf(dm3.n(groupcalldonor.peer_id)), Integer.valueOf(i3));
            }
        }
        int i6 = 0;
        while (true) {
            cw cwVar = this.c;
            if (i6 >= cwVar.getChildCount()) {
                break;
            }
            View childAt = cwVar.getChildAt(i6);
            if ((childAt instanceof jm6) && (om6Var = (jm6Var = (jm6) childAt).O) != null) {
                int d = d(om6Var.c);
                om6 om6Var2 = jm6Var.O;
                if (d != om6Var2.h) {
                    om6Var2.h = d;
                    jm6Var.set(om6Var2);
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
            om6 om6Var3 = (om6) arrayList3.get(i7);
            int d2 = d(om6Var3.c);
            if (d2 != om6Var3.h) {
                om6Var3.h = d2;
            }
            i7++;
        }
        int i8 = 0;
        while (true) {
            esd esdVar = this.f;
            if (i8 >= esdVar.getChildCount()) {
                break;
            }
            View childAt2 = esdVar.getChildAt(i8);
            if ((childAt2 instanceof nm6) && (pm6Var = (nm6Var = (nm6) childAt2).f) != null) {
                int d3 = d(pm6Var.b);
                pm6 pm6Var2 = nm6Var.f;
                if (d3 != pm6Var2.e) {
                    pm6Var2.e = d3;
                    nm6Var.set(pm6Var2);
                }
            }
            i8++;
        }
        while (true) {
            ArrayList arrayList4 = this.s;
            if (i >= arrayList4.size()) {
                return;
            }
            pm6 pm6Var3 = (pm6) arrayList4.get(i);
            int d4 = d(pm6Var3.b);
            if (d4 != pm6Var3.e) {
                pm6Var3.e = d4;
            }
            i++;
        }
    }

    public void setAllowTouches(boolean z) {
        this.K = z;
    }

    public void setLivePlayer(ym6 ym6Var) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        byte b = 0;
        boolean z = this.T == null;
        this.T = ym6Var;
        if (!z || ym6Var == null || (arrayList = ym6Var.O) == null || (arrayList2 = ym6Var.P) == null || arrayList == (arrayList3 = this.r) || arrayList2 == (arrayList4 = this.s) || !arrayList3.isEmpty() || !arrayList4.isEmpty()) {
            return;
        }
        arrayList3.addAll(ym6Var.O);
        arrayList4.addAll(ym6Var.P);
        this.e.O(true);
        ConnectionsManager.getInstance(this.R).getCurrentTime();
        Collections.sort(arrayList4, new cm6(this, b));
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
        esd esdVar = this.f;
        cw cwVar = this.c;
        if (z) {
            ViewPropertyAnimator translationY = cwVar.animate().translationY(this.N ? 0.0f : an.M(35.0f));
            d93 d93Var = d93.h;
            translationY.setInterpolator(d93Var).setUpdateListener(new lg6(this, (byte) 3)).setDuration(420L).start();
            esdVar.animate().translationY(this.N ? 0.0f : an.M(35.0f)).alpha(this.N ? 1.0f : 0.0f).setInterpolator(d93Var).setDuration(420L).start();
            return;
        }
        cwVar.setTranslationY(!isEmpty ? 0.0f : an.M(35.0f));
        esdVar.setTranslationY(this.N ? 0.0f : an.M(35.0f));
        esdVar.setAlpha(this.N ? 1.0f : 0.0f);
        invalidate();
    }
}
