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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public abstract class kg6 extends FrameLayout implements uv7 {
    public boolean H;
    public xy5 I;
    public int J;
    public boolean K;
    public long L;
    public final bl2 M;
    public boolean N;
    public float O;
    public float P;
    public long Q;
    public final int R;
    public h4c S;
    public sg6 T;
    public long U;
    public long V;
    public boolean W;
    public final View a;
    public ArrayList a0;
    public final FrameLayout b;
    public boolean b0;
    public final ov c;
    public final vf6 c0;
    public final tb6 d;
    public n41 d0;
    public final xb e;
    public h41 e0;
    public final qje f;
    public l41 f0;
    public g41 g0;
    public final tb6 h;
    public final vf6 h0;
    public ValueAnimator i0;
    public boolean j0;
    public final vf6 k0;
    public final o4f n;
    public final ArrayList r;
    public final ArrayList s;
    public final HashMap w;
    public long x;
    public int y;

    public kg6(Context context, qkb qkbVar, fkb fkbVar, View view, FrameLayout frameLayout) {
        super(context);
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = new HashMap();
        this.J = -1;
        final byte b = 1;
        this.K = true;
        this.M = new bl2((byte) 17);
        int i = b6f.w0;
        this.R = i;
        this.a0 = new ArrayList();
        final qd8 qd8Var = (qd8) this;
        this.c0 = new vf6(qd8Var, b);
        byte b2 = 2;
        this.h0 = new vf6(qd8Var, b2);
        final byte b3 = 0;
        this.j0 = false;
        this.k0 = new vf6(qd8Var, (byte) 3);
        this.a = view;
        this.b = frameLayout;
        view.setAlpha(0.5f);
        ov ovVar = new ov((byte) 27, context, qd8Var);
        this.c = ovVar;
        ovVar.setWillNotDraw(false);
        tb6 tb6Var = new tb6(1, true);
        this.d = tb6Var;
        ovVar.setLayoutManager(tb6Var);
        xb xbVar = new xb(qd8Var, ovVar, context, i, new w7f() { // from class: sf6
            @Override // w7f
            public final void a(Object obj, Object obj2) {
                byte b4 = b3;
                int i2 = 0;
                qd8 qd8Var2 = qd8Var;
                ArrayList arrayList = (ArrayList) obj;
                switch (b4) {
                    case 0:
                        ArrayList arrayList2 = qd8Var2.r;
                        sg6 sg6Var = qd8Var2.T;
                        long m = sg6Var == null ? 0L : sg6Var.m();
                        qd8Var2.L = m;
                        while (i2 < arrayList2.size()) {
                            ig6 ig6Var = (ig6) arrayList2.get(i2);
                            if (ig6Var.b || !ig6Var.e || ig6Var.g >= m) {
                                int i3 = cg6.b;
                                d3f M = d3f.M(cg6.class);
                                M.H = ig6Var;
                                arrayList.add(M);
                            }
                            i2++;
                        }
                        break;
                    default:
                        ArrayList arrayList3 = qd8Var2.s;
                        while (i2 < arrayList3.size()) {
                            jg6 jg6Var = (jg6) arrayList3.get(i2);
                            int i4 = gg6.b;
                            d3f M2 = d3f.M(gg6.class);
                            M2.H = jg6Var;
                            arrayList.add(M2);
                            i2++;
                        }
                        break;
                }
            }
        }, new x73(), (byte) 2);
        this.e = xbVar;
        ovVar.setAdapter(xbVar);
        xbVar.r = false;
        ovVar.setPadding(nm.M(8.0f), nm.M(7.5f), nm.M(8.0f), nm.M(7.5f));
        ovVar.setClipToPadding(false);
        addView(ovVar, nqh.d(-1, -1.0f, 87, 0.0f, 0.0f, 0.0f, 34.0f));
        ovVar.setOnItemClickListener(new us(qd8Var, fkbVar, qkbVar, b2));
        xf6 xf6Var = new xf6(qd8Var);
        xf6Var.m = false;
        xf6Var.C = false;
        h63 h63Var = h63.h;
        xf6Var.o(h63Var);
        xf6Var.n(280L);
        xf6Var.D = (byte) 14;
        ovVar.setItemAnimator(xf6Var);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.msg_arrowright);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setRotation(90.0f);
        imageView.setBackground(aje.d0(1090519039, 1, -1));
        imageView.setOnClickListener(new s35(qd8Var, (byte) 25));
        qje qjeVar = new qje(context, null, (byte) 8);
        this.f = qjeVar;
        qjeVar.setWillNotDraw(false);
        tb6 tb6Var2 = new tb6(0, false);
        this.h = tb6Var2;
        qjeVar.setLayoutManager(tb6Var2);
        o4f o4fVar = new o4f(qjeVar, context, i, 0, false, new w7f() { // from class: sf6
            @Override // w7f
            public final void a(Object obj, Object obj2) {
                byte b4 = b;
                int i2 = 0;
                qd8 qd8Var2 = qd8Var;
                ArrayList arrayList = (ArrayList) obj;
                switch (b4) {
                    case 0:
                        ArrayList arrayList2 = qd8Var2.r;
                        sg6 sg6Var = qd8Var2.T;
                        long m = sg6Var == null ? 0L : sg6Var.m();
                        qd8Var2.L = m;
                        while (i2 < arrayList2.size()) {
                            ig6 ig6Var = (ig6) arrayList2.get(i2);
                            if (ig6Var.b || !ig6Var.e || ig6Var.g >= m) {
                                int i3 = cg6.b;
                                d3f M = d3f.M(cg6.class);
                                M.H = ig6Var;
                                arrayList.add(M);
                            }
                            i2++;
                        }
                        break;
                    default:
                        ArrayList arrayList3 = qd8Var2.s;
                        while (i2 < arrayList3.size()) {
                            jg6 jg6Var = (jg6) arrayList3.get(i2);
                            int i4 = gg6.b;
                            d3f M2 = d3f.M(gg6.class);
                            M2.H = jg6Var;
                            arrayList.add(M2);
                            i2++;
                        }
                        break;
                }
            }
        }, null);
        this.n = o4fVar;
        qjeVar.setAdapter(o4fVar);
        o4fVar.r = false;
        qjeVar.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        qjeVar.setClipToPadding(false);
        addView(qjeVar, nqh.d(-1, 26.0f, 87, 0.0f, 0.0f, 0.0f, 9.66f));
        qjeVar.setOnItemClickListener(new tf6(qd8Var));
        yf6 yf6Var = new yf6();
        yf6Var.m = false;
        yf6Var.C = false;
        yf6Var.o(h63Var);
        yf6Var.n(350L);
        qjeVar.setItemAnimator(yf6Var);
        t(false);
    }

    private long getDefaultPeerId() {
        cic defaultSendAs = getDefaultSendAs();
        sg6 sg6Var = this.T;
        if (sg6Var != null && sg6Var.o()) {
            if (this.T.s == null ? false : !r1.messages_enabled) {
                return this.Q;
            }
        }
        return defaultSendAs == null ? b6f.h(this.R).e() : fj3.n(defaultSendAs);
    }

    private int getListViewTop() {
        ov ovVar = this.c;
        int height = ovVar.getHeight();
        for (int i = 0; i < ovVar.getChildCount(); i++) {
            height = Math.min(ovVar.getChildAt(i).getTop(), height);
        }
        return ovVar.getHeight() - height;
    }

    private CharSequence getStarsToastSubtitle() {
        return nm.X2(ki6.H(',', "PaidMessageSentSubtitle", Math.max(0, (int) this.V)));
    }

    private String getStarsToastTitle() {
        return ki6.M0(2131744478, null);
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
        w38 w38Var = ((qd8) this).m0.D1;
        v38 v38Var = w38Var.a;
        v38Var.c(w38Var);
        v38Var.b();
        i();
    }

    public final void b(int i) {
        ArrayList arrayList;
        ig6 ig6Var;
        ArrayList arrayList2;
        byte b;
        boolean z = false;
        int i2 = 0;
        while (true) {
            arrayList = this.r;
            if (i2 >= arrayList.size()) {
                i2 = -1;
                ig6Var = null;
                break;
            } else {
                if (((ig6) arrayList.get(i2)).a == i) {
                    ig6Var = (ig6) arrayList.get(i2);
                    break;
                }
                i2++;
            }
        }
        if (ig6Var != null) {
            if (ig6Var.a < 0 && ig6Var.e) {
                long j = ig6Var.g;
                if (j > 0) {
                    this.U -= j;
                    i();
                }
            }
            int i3 = 0;
            while (true) {
                arrayList2 = this.s;
                b = 1;
                if (i3 >= arrayList2.size()) {
                    break;
                }
                if (((jg6) arrayList2.get(i3)).f.contains(ig6Var)) {
                    ((jg6) arrayList2.get(i3)).f.remove(ig6Var);
                    if (((jg6) arrayList2.get(i3)).f.isEmpty()) {
                        arrayList2.remove(i3);
                        z = true;
                    } else {
                        ((jg6) arrayList2.get(i3)).c();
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
                Collections.sort(arrayList2, new uf6(this, b));
                this.n.O(true);
                s();
                t(true);
            }
        }
    }

    public final dg6 c(int i) {
        dg6 dg6Var;
        ig6 ig6Var;
        int i2 = 0;
        while (true) {
            ov ovVar = this.c;
            if (i2 >= ovVar.getChildCount()) {
                return null;
            }
            View childAt = ovVar.getChildAt(i2);
            if ((childAt instanceof dg6) && (ig6Var = (dg6Var = (dg6) childAt).O) != null && ig6Var.a == i) {
                return dg6Var;
            }
            i2++;
        }
    }

    public final int d(long j) {
        return ((Integer) Map.-EL.getOrDefault(this.w, Long.valueOf(j), 0)).intValue();
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.I2) {
            int i3 = 0;
            long longValue = ((Long) objArr[0]).longValue();
            TLObject tLObject = (TLObject) objArr[1];
            boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
            if (tLObject instanceof lvc) {
                lvc lvcVar = (lvc) tLObject;
                h4c h4cVar = this.S;
                if (h4cVar == null || h4cVar.id != longValue) {
                    return;
                }
                b1c b1cVar = lvcVar.message;
                int i4 = b1cVar.date;
                int i5 = b1cVar.id;
                boolean z = b1cVar.from_admin;
                long n = fj3.n(b1cVar.from_id);
                b1c b1cVar2 = lvcVar.message;
                k(i4, i5, z, n, b1cVar2.message, b1cVar2.paid_message_stars, booleanValue);
                return;
            }
            if (tLObject instanceof iuc) {
                iuc iucVar = (iuc) tLObject;
                h4c h4cVar2 = this.S;
                if (h4cVar2 == null || h4cVar2.id != longValue) {
                    return;
                }
                ArrayList<Integer> arrayList = iucVar.messages;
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
        ov ovVar = this.c;
        if (view != ovVar) {
            return super.drawChild(canvas, view, j);
        }
        if (ovVar.getAlpha() <= 0.0f) {
            return true;
        }
        float max = Math.max(0.0f, this.O - ovVar.getTop()) + ovVar.getY();
        canvas.saveLayerAlpha(ovVar.getX(), ovVar.getY(), ovVar.getX() + ovVar.getWidth(), ovVar.getY() + ovVar.getHeight(), yv7.d4, 31);
        canvas.save();
        canvas.translate(0.0f, Math.min((ovVar.getY() + ovVar.getHeight()) - max, getListViewTop()) * (1.0f - ovVar.getAlpha()));
        canvas.clipRect(0.0f, max, getWidth(), getHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        RectF rectF = nm.P;
        rectF.set(0.0f, max, getWidth(), nm.M(12.0f) + max);
        bl2 bl2Var = this.M;
        bl2Var.l(canvas, rectF, 1, 1.0f);
        rectF.set(0.0f, (ovVar.getY() + ovVar.getHeight()) - nm.M(12.0f), getWidth(), ovVar.getHeight() + ovVar.getBottom());
        bl2Var.l(canvas, rectF, 3, 1.0f);
        canvas.restore();
        return drawChild;
    }

    public final boolean e() {
        h4c h4cVar;
        a1c a1cVar;
        if (getDefaultPeerId() < 0 && getDefaultPeerId() != this.Q) {
            return false;
        }
        long j = this.Q;
        int i = this.R;
        if (j >= 0) {
            return j == b6f.h(i).e();
        }
        sg6 sg6Var = this.T;
        if (sg6Var == null || (h4cVar = this.S) == null || h4cVar.id != sg6Var.j() || (a1cVar = this.T.s) == null || !a1cVar.creator) {
            return pe2.w(14, gj7.w1(i).O0(Long.valueOf(-this.Q)));
        }
        return true;
    }

    public final Integer f(Long l) {
        this.h0.run();
        this.V = l.longValue();
        n41 I = new u41(this.b, new x73()).I(R.raw.stars_topup, getStarsToastTitle(), getStarsToastSubtitle());
        boolean z = false;
        I.s = false;
        I.k(true);
        this.V = 0L;
        this.W = true;
        int n = n(new TLRPC.TL_textWithEntities(), l.longValue());
        sg6 sg6Var = this.T;
        long m = sg6Var != null ? sg6Var.m() : 0L;
        if (getDefaultPeerId() == this.Q && e()) {
            z = true;
        }
        return (l.longValue() >= m || z) ? Integer.valueOf(n) : Integer.valueOf(TLObject.FLAG_31);
    }

    public abstract void g(long j);

    public cic getDefaultSendAs() {
        return null;
    }

    public int getListViewContentTop() {
        ov ovVar = this.c;
        int height = ovVar.getHeight();
        for (int i = 0; i < ovVar.getChildCount(); i++) {
            height = Math.min(ovVar.getChildAt(i).getTop(), height);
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
        sg6 sg6Var = this.T;
        long m = sg6Var == null ? 0L : sg6Var.m();
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i >= arrayList.size()) {
                return i2;
            }
            ig6 ig6Var = (ig6) arrayList.get(i);
            int i3 = ig6Var.a;
            if (i3 >= 0 && i3 > this.J && (ig6Var.b || !ig6Var.e || ig6Var.g >= m)) {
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
                ufc ufcVar = new ufc();
                ufcVar.anonymous = groupcalldonor.anonymous;
                ufcVar.my = groupcalldonor.my;
                ufcVar.count = (int) groupcalldonor.stars;
                ufcVar.peer_id = groupcalldonor.peer_id;
                arrayList.add(ufcVar);
            }
        }
        long e = b6f.h(this.R).e();
        cic defaultSendAs = getDefaultSendAs();
        if (defaultSendAs != null) {
            e = fj3.n(defaultSendAs);
        }
        w73 w73Var = new w73((byte) 1);
        j8b j8bVar = new j8b(getContext(), this.R, this.Q, null, null, arrayList, !z, true, e, w73Var);
        qd8 qd8Var = (qd8) this;
        j8bVar.I1 = qd8Var;
        j8bVar.K1 = new tf6(qd8Var);
        j8bVar.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k(int i, int i2, boolean z, long j, TLRPC.TL_textWithEntities tL_textWithEntities, long j2, boolean z2) {
        long j3;
        int i3;
        TL_phone.groupCallDonor groupcalldonor;
        jg6 jg6Var;
        Object[] objArr;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i4 >= arrayList.size()) {
                int i5 = this.R;
                int currentTime = ConnectionsManager.getInstance(i5).getCurrentTime();
                ig6 ig6Var = new ig6();
                ig6Var.d = i;
                ig6Var.b = z;
                ig6Var.c = j;
                ig6Var.f = tL_textWithEntities;
                ig6Var.g = j2;
                ig6Var.a = i2;
                ig6Var.e = TextUtils.isEmpty(tL_textWithEntities.text);
                int b = rm5.b(i5, (int) ig6Var.g, 0);
                long j4 = ig6Var.g;
                long j5 = 0;
                ArrayList arrayList2 = this.s;
                char c = 1;
                if (j4 <= 0 || b <= 0 || currentTime - ig6Var.d > b) {
                    j3 = 0;
                } else {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= arrayList2.size()) {
                            j3 = j5;
                            jg6Var = null;
                            break;
                        }
                        j3 = j5;
                        if (((jg6) arrayList2.get(i6)).b == j) {
                            jg6Var = (jg6) arrayList2.get(i6);
                            break;
                        } else {
                            i6++;
                            j5 = j3;
                        }
                    }
                    if (jg6Var == null) {
                        jg6Var = new jg6();
                        ArrayList arrayList3 = new ArrayList();
                        jg6Var.f = arrayList3;
                        jg6Var.a = i5;
                        jg6Var.b = j;
                        arrayList3.add(ig6Var);
                        arrayList2.add(0, jg6Var);
                        objArr = true;
                    } else {
                        jg6Var.f.add(ig6Var);
                        this.f.n1();
                        objArr = false;
                    }
                    jg6Var.c();
                    t(true);
                    l();
                    Collections.sort(arrayList2, new uf6(this, c == true ? 1 : 0));
                    if (!z2) {
                        this.n.O(true);
                    }
                    if (objArr != false) {
                        this.h.m0(0);
                    }
                }
                if (!z2 && ig6Var.e) {
                    long j6 = ig6Var.g;
                    if (j6 > j3) {
                        this.U += j6;
                        i();
                    }
                }
                if (ig6Var.a >= 0) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (ig6Var.a < ((ig6) arrayList.get(size)).a) {
                            i3 = size + 1;
                            break;
                        }
                    }
                }
                i3 = 0;
                arrayList.add(i3, ig6Var);
                if (!z2) {
                    if (arrayList.size() > 2000) {
                        arrayList.subList(2000, arrayList.size()).clear();
                    }
                    this.e.O(true);
                }
                if (i3 <= 0 && !z2 && (!this.c.canScrollVertically(1) || ig6Var.a < 0)) {
                    this.d.g1(0, nm.M(100.0f));
                    int i7 = ig6Var.a;
                    if (i7 > 0) {
                        this.J = i7;
                    }
                }
                invalidate();
                qd8 qd8Var = (qd8) this;
                yo2 yo2Var = qd8Var.m0.B1;
                if (yo2Var != null) {
                    yo2Var.setCount(qd8Var.getUnreadMessagesCount());
                }
                if (!z2 && i2 > 0 && ig6Var.g > j3) {
                    int i8 = 0;
                    while (true) {
                        if (i8 >= this.a0.size()) {
                            groupcalldonor = null;
                            break;
                        } else {
                            if (fj3.n(((TL_phone.groupCallDonor) this.a0.get(i8)).peer_id) == ig6Var.c) {
                                groupcalldonor = (TL_phone.groupCallDonor) this.a0.get(i8);
                                break;
                            }
                            i8++;
                        }
                    }
                    if (groupcalldonor == null) {
                        groupcalldonor = new TL_phone.groupCallDonor();
                        groupcalldonor.my = b6f.h(i5).e() == ig6Var.c;
                        groupcalldonor.peer_id = gj7.w1(i5).C1(ig6Var.c);
                        groupcalldonor.stars = j3;
                        for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                            if (((jg6) arrayList2.get(i9)).b == ig6Var.c) {
                                ((jg6) arrayList2.get(i9)).b();
                                groupcalldonor.stars += ((jg6) arrayList2.get(i9)).d;
                            }
                        }
                        this.a0.add(groupcalldonor);
                    }
                    long j7 = groupcalldonor.stars;
                    long j8 = ig6Var.g;
                    long j9 = j7 + j8;
                    groupcalldonor.stars = j9;
                    h((int) j9, (int) j8, ig6Var.c);
                }
                s();
                if (z2) {
                    vf6 vf6Var = this.k0;
                    nm.r(vf6Var);
                    nm.i3(vf6Var, 100L);
                }
                sg6 sg6Var = this.T;
                if (sg6Var != null) {
                    sg6Var.O = arrayList;
                    sg6Var.P = arrayList2;
                    return;
                }
                return;
            }
            if (((ig6) arrayList.get(i4)).a == i2) {
                return;
            } else {
                i4++;
            }
        }
    }

    public final void l() {
        int i;
        xy5 xy5Var = this.I;
        if (xy5Var != null) {
            nm.r(xy5Var);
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
            jg6 jg6Var = (jg6) obj;
            ArrayList arrayList2 = jg6Var.f;
            int size2 = arrayList2.size();
            int i3 = 0;
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                ig6 ig6Var = (ig6) obj2;
                long j2 = ig6Var.g;
                if (j2 > 0) {
                    i = currentTime;
                    i3 = Math.max(i3, rm5.b(jg6Var.a, (int) j2, 0) + ig6Var.d);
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
        xy5 xy5Var2 = new xy5(this, (byte) 13);
        this.I = xy5Var2;
        nm.i3(xy5Var2, j);
    }

    public final int m(final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final long j2) {
        int i;
        boolean z;
        TL_phone.groupCallDonor groupcalldonor;
        int i2 = this.R;
        final int i3 = b6f.h(i2).i();
        final t8e t8eVar = new t8e();
        t8eVar.call = this.S;
        t8eVar.message = tL_textWithEntities;
        if (j2 > 0) {
            t8eVar.flags |= 1;
            t8eVar.allow_paid_stars = j2;
        }
        t8eVar.random_id = Utilities.b.nextLong();
        t8eVar.flags |= 2;
        t8eVar.send_as = gj7.w1(i2).n1(j);
        ConnectionsManager.getInstance(b6f.w0).sendRequest(t8eVar, new RequestDelegate() { // from class: wf6
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                boolean z2 = tLObject instanceof ezc;
                kg6 kg6Var = kg6.this;
                int i4 = i3;
                if (!z2) {
                    if (tL_error != null) {
                        nm.h3(new be2(kg6Var, i4, tL_error, j2, j, tL_textWithEntities));
                        return;
                    }
                    return;
                }
                ezc ezcVar = (ezc) tLObject;
                ArrayList A0 = gj7.A0(ezcVar, uvc.class);
                int size = A0.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = A0.get(i5);
                    i5++;
                    uvc uvcVar = (uvc) obj;
                    if (t8eVar.random_id == uvcVar.random_id) {
                        int i6 = uvcVar.id;
                        ArrayList arrayList = kg6Var.r;
                        int size2 = arrayList.size();
                        int i7 = 0;
                        while (true) {
                            if (i7 < size2) {
                                Object obj2 = arrayList.get(i7);
                                i7++;
                                ig6 ig6Var = (ig6) obj2;
                                if (ig6Var.a == i4) {
                                    ig6Var.a = i6;
                                    break;
                                }
                            }
                        }
                    }
                }
                gj7.w1(kg6Var.R).f4(ezcVar, false);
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
                groupcalldonor2.peer_id = gj7.w1(i2).C1(j);
                groupcalldonor2.stars = j2;
                this.a0.add(groupcalldonor2);
            }
        }
        int currentTime = ConnectionsManager.getInstance(b6f.w0).getCurrentTime();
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
        n41 n41Var = this.d0;
        vf6 vf6Var = this.h0;
        byte b = 0;
        if (n41Var == null || !n41Var.m) {
            x73 x73Var = new x73();
            h41 h41Var = new h41(getContext(), x73Var);
            this.e0 = h41Var;
            h41Var.a.f(R.raw.stars_topup, 32, 32, null);
            this.e0.b.setText(getStarsToastTitle());
            l41 l41Var = new l41(x73Var, getContext(), true, false);
            this.f0 = l41Var;
            l41Var.e(ki6.M0(2131744476, null));
            this.f0.b = new vf6((qd8) this, b);
            g41 g41Var = new g41(getContext(), x73Var);
            this.g0 = g41Var;
            g41Var.b = 5000L;
            g41Var.setColor(aje.u0(aje.pj, x73Var));
            this.f0.addView(this.g0, nqh.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
            this.f0.e.setPadding(nm.M(12.0f), nm.M(8.0f), nm.M(30.0f), nm.M(8.0f));
            this.e0.setButton(this.f0);
            n41 f = n41.f(this.b, this.e0, -1);
            this.d0 = f;
            f.s = false;
            f.k(true);
            this.d0.w = vf6Var;
        }
        this.V++;
        g(getDefaultPeerId());
        h(getTotalMyStars(), (int) this.V, getDefaultPeerId());
        this.e0.b.setText(getStarsToastTitle());
        this.e0.c.setText(getStarsToastSubtitle());
        this.g0.b = 5000L;
        nm.r(vf6Var);
        nm.i3(vf6Var, 5000L);
        long j = this.V;
        w38 w38Var = ((qd8) this).m0.D1;
        v38 v38Var = w38Var.a;
        v38Var.c(w38Var);
        if (v38Var.s) {
            v38Var.s = false;
            v38Var.a(1.0f, null);
        }
        ArrayList arrayList = v38Var.e;
        while (arrayList.size() > 4) {
            ((pa9) arrayList.remove(0)).y(true);
        }
        int[] iArr = v38Var.f;
        pa9 pa9Var = new pa9(iArr[Utilities.c.nextInt(iArr.length)], nm.M(70.0f), nm.M(70.0f));
        pa9Var.N(v38Var);
        pa9Var.F(true);
        pa9Var.G(0);
        pa9Var.start();
        arrayList.add(pa9Var);
        v38Var.invalidate();
        uo uoVar = v38Var.c;
        uoVar.a();
        uoVar.t("+".concat(ki6.E(j, ',')), true, true);
        t38 t38Var = v38Var.d;
        nm.r(t38Var);
        nm.i3(t38Var, 1500L);
        w38Var.getLocationInWindow(w38Var.J);
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - w38Var.H;
        float f2 = w38Var.I;
        if (j2 < 100) {
            w38Var.I = f2 + 0.5f;
        } else {
            w38Var.I = Utilities.i(1.0f - ((j2 - 100) / 200.0f), 1.0f, 0.0f) * f2;
            LaunchActivity.b0((w38Var.getWidth() / 2.0f) + r0[0], (w38Var.getHeight() / 2.0f) + r0[1], Utilities.i(w38Var.I, 0.9f, 0.3f));
            w38Var.I = 0.0f;
            w38Var.H = currentTimeMillis;
        }
        i();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        setAllowTouches(true);
        super.onAttachedToWindow();
        if (this.S != null) {
            vf6 vf6Var = this.c0;
            nm.r(vf6Var);
            nm.h3(vf6Var);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.S != null) {
            nm.r(this.c0);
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

    public final boolean q(long j, h4c h4cVar) {
        boolean z;
        h4c h4cVar2 = this.S;
        if ((h4cVar2 == null ? 0L : h4cVar2.id) != (h4cVar != null ? h4cVar.id : 0L)) {
            this.r.clear();
            z = true;
            this.e.O(true);
        } else {
            z = false;
        }
        h4c h4cVar3 = this.S;
        int i = yv7.I2;
        int i2 = this.R;
        if (h4cVar3 != null) {
            yv7.f(i2).n(this, i);
        }
        this.Q = j;
        this.S = h4cVar;
        if (h4cVar != null) {
            yv7.f(i2).b(this, i);
        }
        if (z) {
            this.h0.run();
            vf6 vf6Var = this.c0;
            if (h4cVar == null) {
                nm.r(vf6Var);
                return z;
            }
            vf6Var.run();
        }
        return z;
    }

    public final float r() {
        return Math.max(Math.max(0.0f, this.O - r0.getTop()), getListViewContentTop()) + this.c.getY();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s() {
        hg6 hg6Var;
        jg6 jg6Var;
        dg6 dg6Var;
        ig6 ig6Var;
        HashMap hashMap = this.w;
        hashMap.clear();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.a0;
        if (arrayList2 != null) {
            arrayList.addAll(arrayList2);
        }
        int i = 0;
        Collections.sort(arrayList, new uf6(0 == true ? 1 : 0));
        int size = arrayList.size();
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
                hashMap.put(Long.valueOf(fj3.n(groupcalldonor.peer_id)), Integer.valueOf(i3));
            }
        }
        int i6 = 0;
        while (true) {
            ov ovVar = this.c;
            if (i6 >= ovVar.getChildCount()) {
                break;
            }
            View childAt = ovVar.getChildAt(i6);
            if ((childAt instanceof dg6) && (ig6Var = (dg6Var = (dg6) childAt).O) != null) {
                int d = d(ig6Var.c);
                ig6 ig6Var2 = dg6Var.O;
                if (d != ig6Var2.h) {
                    ig6Var2.h = d;
                    dg6Var.set(ig6Var2);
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
            ig6 ig6Var3 = (ig6) arrayList3.get(i7);
            int d2 = d(ig6Var3.c);
            if (d2 != ig6Var3.h) {
                ig6Var3.h = d2;
            }
            i7++;
        }
        int i8 = 0;
        while (true) {
            qje qjeVar = this.f;
            if (i8 >= qjeVar.getChildCount()) {
                break;
            }
            View childAt2 = qjeVar.getChildAt(i8);
            if ((childAt2 instanceof hg6) && (jg6Var = (hg6Var = (hg6) childAt2).f) != null) {
                int d3 = d(jg6Var.b);
                jg6 jg6Var2 = hg6Var.f;
                if (d3 != jg6Var2.e) {
                    jg6Var2.e = d3;
                    hg6Var.set(jg6Var2);
                }
            }
            i8++;
        }
        while (true) {
            ArrayList arrayList4 = this.s;
            if (i >= arrayList4.size()) {
                return;
            }
            jg6 jg6Var3 = (jg6) arrayList4.get(i);
            int d4 = d(jg6Var3.b);
            if (d4 != jg6Var3.e) {
                jg6Var3.e = d4;
            }
            i++;
        }
    }

    public void setAllowTouches(boolean z) {
        this.K = z;
    }

    public void setLivePlayer(sg6 sg6Var) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        byte b = 1;
        boolean z = this.T == null;
        this.T = sg6Var;
        if (!z || sg6Var == null || (arrayList = sg6Var.O) == null || (arrayList2 = sg6Var.P) == null || arrayList == (arrayList3 = this.r) || arrayList2 == (arrayList4 = this.s) || !arrayList3.isEmpty() || !arrayList4.isEmpty()) {
            return;
        }
        arrayList3.addAll(sg6Var.O);
        arrayList4.addAll(sg6Var.P);
        this.e.O(true);
        ConnectionsManager.getInstance(this.R).getCurrentTime();
        Collections.sort(arrayList4, new uf6(this, b));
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
        qje qjeVar = this.f;
        ov ovVar = this.c;
        if (z) {
            ViewPropertyAnimator translationY = ovVar.animate().translationY(this.N ? 0.0f : nm.M(35.0f));
            h63 h63Var = h63.h;
            translationY.setInterpolator(h63Var).setUpdateListener(new ja6(this, (byte) 3)).setDuration(420L).start();
            qjeVar.animate().translationY(this.N ? 0.0f : nm.M(35.0f)).alpha(this.N ? 1.0f : 0.0f).setInterpolator(h63Var).setDuration(420L).start();
            return;
        }
        ovVar.setTranslationY(!isEmpty ? 0.0f : nm.M(35.0f));
        qjeVar.setTranslationY(this.N ? 0.0f : nm.M(35.0f));
        qjeVar.setAlpha(this.N ? 1.0f : 0.0f);
        invalidate();
    }
}
