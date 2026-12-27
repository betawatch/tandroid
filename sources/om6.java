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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public abstract class om6 extends FrameLayout implements m28 {
    public boolean H;
    public k46 I;
    public int J;
    public boolean K;
    public long L;
    public final s63 M;
    public boolean N;
    public float O;
    public float P;
    public long Q;
    public final int R;
    public TLRPC.InputGroupCall S;
    public wm6 T;
    public long U;
    public long V;
    public boolean W;
    public final View a;
    public ArrayList a0;
    public final FrameLayout b;
    public boolean b0;
    public final cw c;
    public final yl6 c0;
    public final vh6 d;
    public p51 d0;
    public final zb e;
    public j51 e0;
    public final vqd f;
    public n51 f0;
    public i51 g0;
    public final vh6 h;
    public final yl6 h0;
    public ValueAnimator i0;
    public boolean j0;
    public final yl6 k0;
    public final kce n;
    public final ArrayList r;
    public final ArrayList s;
    public final HashMap w;
    public long x;
    public int y;

    public om6(Context context, gvb gvbVar, vub vubVar, View view, FrameLayout frameLayout) {
        super(context);
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = new HashMap();
        this.J = -1;
        final byte b = 1;
        this.K = true;
        this.M = new s63((byte) 13);
        int i = aee.w0;
        this.R = i;
        this.a0 = new ArrayList();
        final tk8 tk8Var = (tk8) this;
        this.c0 = new yl6(tk8Var, b);
        byte b2 = 2;
        this.h0 = new yl6(tk8Var, b2);
        final byte b3 = 0;
        this.j0 = false;
        this.k0 = new yl6(tk8Var, (byte) 3);
        this.a = view;
        this.b = frameLayout;
        view.setAlpha(0.5f);
        cw cwVar = new cw((byte) 25, context, tk8Var);
        this.c = cwVar;
        cwVar.setWillNotDraw(false);
        vh6 vh6Var = new vh6(1, true);
        this.d = vh6Var;
        cwVar.setLayoutManager(vh6Var);
        zb zbVar = new zb(tk8Var, cwVar, context, i, new xfe() { // from class: wl6
            @Override // xfe
            public final void a(Object obj, Object obj2) {
                byte b4 = b3;
                int i2 = 0;
                tk8 tk8Var2 = tk8Var;
                ArrayList arrayList = (ArrayList) obj;
                switch (b4) {
                    case 0:
                        ArrayList arrayList2 = tk8Var2.r;
                        wm6 wm6Var = tk8Var2.T;
                        long m = wm6Var == null ? 0L : wm6Var.m();
                        tk8Var2.L = m;
                        while (i2 < arrayList2.size()) {
                            mm6 mm6Var = (mm6) arrayList2.get(i2);
                            if (mm6Var.b || !mm6Var.e || mm6Var.g >= m) {
                                int i3 = gm6.b;
                                zae M = zae.M(gm6.class);
                                M.H = mm6Var;
                                arrayList.add(M);
                            }
                            i2++;
                        }
                        break;
                    default:
                        ArrayList arrayList3 = tk8Var2.s;
                        while (i2 < arrayList3.size()) {
                            nm6 nm6Var = (nm6) arrayList3.get(i2);
                            int i4 = km6.b;
                            zae M2 = zae.M(km6.class);
                            M2.H = nm6Var;
                            arrayList.add(M2);
                            i2++;
                        }
                        break;
                }
            }
        }, new ta3(), (byte) 2);
        this.e = zbVar;
        cwVar.setAdapter(zbVar);
        zbVar.r = false;
        cwVar.setPadding(an.M(8.0f), an.M(7.5f), an.M(8.0f), an.M(7.5f));
        cwVar.setClipToPadding(false);
        addView(cwVar, hyg.d(-1, -1.0f, 87, 0.0f, 0.0f, 0.0f, 34.0f));
        cwVar.setOnItemClickListener(new ht(tk8Var, vubVar, gvbVar, b2));
        bm6 bm6Var = new bm6(tk8Var);
        bm6Var.m = false;
        bm6Var.C = false;
        c93 c93Var = c93.h;
        bm6Var.o(c93Var);
        bm6Var.n(280L);
        bm6Var.D = (byte) 14;
        cwVar.setItemAnimator(bm6Var);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.msg_arrowright);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setRotation(90.0f);
        imageView.setBackground(fqd.d0(1090519039, 1, -1));
        imageView.setOnClickListener(new s75(tk8Var, (byte) 25));
        vqd vqdVar = new vqd(context, null, (byte) 8);
        this.f = vqdVar;
        vqdVar.setWillNotDraw(false);
        vh6 vh6Var2 = new vh6(0, false);
        this.h = vh6Var2;
        vqdVar.setLayoutManager(vh6Var2);
        kce kceVar = new kce(vqdVar, context, i, 0, false, new xfe() { // from class: wl6
            @Override // xfe
            public final void a(Object obj, Object obj2) {
                byte b4 = b;
                int i2 = 0;
                tk8 tk8Var2 = tk8Var;
                ArrayList arrayList = (ArrayList) obj;
                switch (b4) {
                    case 0:
                        ArrayList arrayList2 = tk8Var2.r;
                        wm6 wm6Var = tk8Var2.T;
                        long m = wm6Var == null ? 0L : wm6Var.m();
                        tk8Var2.L = m;
                        while (i2 < arrayList2.size()) {
                            mm6 mm6Var = (mm6) arrayList2.get(i2);
                            if (mm6Var.b || !mm6Var.e || mm6Var.g >= m) {
                                int i3 = gm6.b;
                                zae M = zae.M(gm6.class);
                                M.H = mm6Var;
                                arrayList.add(M);
                            }
                            i2++;
                        }
                        break;
                    default:
                        ArrayList arrayList3 = tk8Var2.s;
                        while (i2 < arrayList3.size()) {
                            nm6 nm6Var = (nm6) arrayList3.get(i2);
                            int i4 = km6.b;
                            zae M2 = zae.M(km6.class);
                            M2.H = nm6Var;
                            arrayList.add(M2);
                            i2++;
                        }
                        break;
                }
            }
        }, null);
        this.n = kceVar;
        vqdVar.setAdapter(kceVar);
        kceVar.r = false;
        vqdVar.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        vqdVar.setClipToPadding(false);
        addView(vqdVar, hyg.d(-1, 26.0f, 87, 0.0f, 0.0f, 0.0f, 9.66f));
        vqdVar.setOnItemClickListener(new xl6(tk8Var));
        cm6 cm6Var = new cm6();
        cm6Var.m = false;
        cm6Var.C = false;
        cm6Var.o(c93Var);
        cm6Var.n(350L);
        vqdVar.setItemAnimator(cm6Var);
        t(false);
    }

    private long getDefaultPeerId() {
        TLRPC.Peer defaultSendAs = getDefaultSendAs();
        wm6 wm6Var = this.T;
        if (wm6Var != null && wm6Var.o()) {
            if (this.T.s == null ? false : !r1.messages_enabled) {
                return this.Q;
            }
        }
        return defaultSendAs == null ? aee.h(this.R).e() : cm3.n(defaultSendAs);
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
        return an.X2(oo6.H(',', "PaidMessageSentSubtitle", Math.max(0, (int) this.V)));
    }

    private String getStarsToastTitle() {
        return oo6.M0(2131744478, null);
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
        pa8 pa8Var = ((tk8) this).m0.D1;
        oa8 oa8Var = pa8Var.a;
        oa8Var.c(pa8Var);
        oa8Var.b();
        i();
    }

    public final void b(int i) {
        ArrayList arrayList;
        mm6 mm6Var;
        ArrayList arrayList2;
        boolean z;
        byte b = 0;
        int i2 = 0;
        while (true) {
            arrayList = this.r;
            if (i2 >= arrayList.size()) {
                i2 = -1;
                mm6Var = null;
                break;
            } else {
                if (((mm6) arrayList.get(i2)).a == i) {
                    mm6Var = (mm6) arrayList.get(i2);
                    break;
                }
                i2++;
            }
        }
        if (mm6Var != null) {
            if (mm6Var.a < 0 && mm6Var.e) {
                long j = mm6Var.g;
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
                if (((nm6) arrayList2.get(i3)).f.contains(mm6Var)) {
                    ((nm6) arrayList2.get(i3)).f.remove(mm6Var);
                    if (((nm6) arrayList2.get(i3)).f.isEmpty()) {
                        arrayList2.remove(i3);
                        z = true;
                    } else {
                        ((nm6) arrayList2.get(i3)).c();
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
                Collections.sort(arrayList2, new am6(this, b));
                this.n.O(true);
                s();
                t(true);
            }
        }
    }

    public final hm6 c(int i) {
        hm6 hm6Var;
        mm6 mm6Var;
        int i2 = 0;
        while (true) {
            cw cwVar = this.c;
            if (i2 >= cwVar.getChildCount()) {
                return null;
            }
            View childAt = cwVar.getChildAt(i2);
            if ((childAt instanceof hm6) && (mm6Var = (hm6Var = (hm6) childAt).O) != null && mm6Var.a == i) {
                return hm6Var;
            }
            i2++;
        }
    }

    public final int d(long j) {
        return ((Integer) Map.-EL.getOrDefault(this.w, Long.valueOf(j), 0)).intValue();
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.I2) {
            int i3 = 0;
            long longValue = ((Long) objArr[0]).longValue();
            TLObject tLObject = (TLObject) objArr[1];
            boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
            if (tLObject instanceof bbc) {
                bbc bbcVar = (bbc) tLObject;
                TLRPC.InputGroupCall inputGroupCall = this.S;
                if (inputGroupCall == null || inputGroupCall.id != longValue) {
                    return;
                }
                d2c d2cVar = bbcVar.message;
                int i4 = d2cVar.date;
                int i5 = d2cVar.id;
                boolean z = d2cVar.from_admin;
                long n = cm3.n(d2cVar.from_id);
                d2c d2cVar2 = bbcVar.message;
                k(i4, i5, z, n, d2cVar2.message, d2cVar2.paid_message_stars, booleanValue);
                return;
            }
            if (tLObject instanceof y9c) {
                y9c y9cVar = (y9c) tLObject;
                TLRPC.InputGroupCall inputGroupCall2 = this.S;
                if (inputGroupCall2 == null || inputGroupCall2.id != longValue) {
                    return;
                }
                ArrayList<Integer> arrayList = y9cVar.messages;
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
        canvas.saveLayerAlpha(cwVar.getX(), cwVar.getY(), cwVar.getX() + cwVar.getWidth(), cwVar.getY() + cwVar.getHeight(), q28.d4, 31);
        canvas.save();
        canvas.translate(0.0f, Math.min((cwVar.getY() + cwVar.getHeight()) - max, getListViewTop()) * (1.0f - cwVar.getAlpha()));
        canvas.clipRect(0.0f, max, getWidth(), getHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        RectF rectF = an.P;
        rectF.set(0.0f, max, getWidth(), an.M(12.0f) + max);
        s63 s63Var = this.M;
        s63Var.l(canvas, rectF, 1, 1.0f);
        rectF.set(0.0f, (cwVar.getY() + cwVar.getHeight()) - an.M(12.0f), getWidth(), cwVar.getHeight() + cwVar.getBottom());
        s63Var.l(canvas, rectF, 3, 1.0f);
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
            return j == aee.h(i).e();
        }
        wm6 wm6Var = this.T;
        if (wm6Var == null || (inputGroupCall = this.S) == null || inputGroupCall.id != wm6Var.j() || (groupCall = this.T.s) == null || !groupCall.creator) {
            return xg2.w(14, wp7.w1(i).O0(Long.valueOf(-this.Q)));
        }
        return true;
    }

    public final Integer f(Long l) {
        this.h0.run();
        this.V = l.longValue();
        p51 I = new w51(this.b, new ta3()).I(R.raw.stars_topup, getStarsToastTitle(), getStarsToastSubtitle());
        boolean z = false;
        I.s = false;
        I.k(true);
        this.V = 0L;
        this.W = true;
        int n = n(new TLRPC.TL_textWithEntities(), l.longValue());
        wm6 wm6Var = this.T;
        long m = wm6Var != null ? wm6Var.m() : 0L;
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
        wm6 wm6Var = this.T;
        long m = wm6Var == null ? 0L : wm6Var.m();
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i >= arrayList.size()) {
                return i2;
            }
            mm6 mm6Var = (mm6) arrayList.get(i);
            int i3 = mm6Var.a;
            if (i3 >= 0 && i3 > this.J && (mm6Var.b || !mm6Var.e || mm6Var.g >= m)) {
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
        long e = aee.h(this.R).e();
        TLRPC.Peer defaultSendAs = getDefaultSendAs();
        if (defaultSendAs != null) {
            e = cm3.n(defaultSendAs);
        }
        sa3 sa3Var = new sa3((byte) 1);
        oib oibVar = new oib(getContext(), this.R, this.Q, null, null, arrayList, !z, true, e, sa3Var);
        tk8 tk8Var = (tk8) this;
        oibVar.I1 = tk8Var;
        oibVar.K1 = new xl6(tk8Var);
        oibVar.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k(int i, int i2, boolean z, long j, TLRPC.TL_textWithEntities tL_textWithEntities, long j2, boolean z2) {
        long j3;
        int i3;
        TL_phone.groupCallDonor groupcalldonor;
        nm6 nm6Var;
        Object[] objArr;
        Object[] objArr2 = 0;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i4 >= arrayList.size()) {
                int i5 = this.R;
                int currentTime = ConnectionsManager.getInstance(i5).getCurrentTime();
                mm6 mm6Var = new mm6();
                mm6Var.d = i;
                mm6Var.b = z;
                mm6Var.c = j;
                mm6Var.f = tL_textWithEntities;
                mm6Var.g = j2;
                mm6Var.a = i2;
                mm6Var.e = TextUtils.isEmpty(tL_textWithEntities.text);
                int b = es5.b(i5, (int) mm6Var.g, 0);
                long j4 = mm6Var.g;
                long j5 = 0;
                ArrayList arrayList2 = this.s;
                if (j4 <= 0 || b <= 0 || currentTime - mm6Var.d > b) {
                    j3 = 0;
                } else {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= arrayList2.size()) {
                            j3 = j5;
                            nm6Var = null;
                            break;
                        }
                        j3 = j5;
                        if (((nm6) arrayList2.get(i6)).b == j) {
                            nm6Var = (nm6) arrayList2.get(i6);
                            break;
                        } else {
                            i6++;
                            j5 = j3;
                        }
                    }
                    if (nm6Var == null) {
                        nm6Var = new nm6();
                        ArrayList arrayList3 = new ArrayList();
                        nm6Var.f = arrayList3;
                        nm6Var.a = i5;
                        nm6Var.b = j;
                        arrayList3.add(mm6Var);
                        arrayList2.add(0, nm6Var);
                        objArr = true;
                    } else {
                        nm6Var.f.add(mm6Var);
                        this.f.n1();
                        objArr = false;
                    }
                    nm6Var.c();
                    t(true);
                    l();
                    Collections.sort(arrayList2, new am6(this, objArr2 == true ? 1 : 0));
                    if (!z2) {
                        this.n.O(true);
                    }
                    if (objArr != false) {
                        this.h.m0(0);
                    }
                }
                if (!z2 && mm6Var.e) {
                    long j6 = mm6Var.g;
                    if (j6 > j3) {
                        this.U += j6;
                        i();
                    }
                }
                if (mm6Var.a >= 0) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (mm6Var.a < ((mm6) arrayList.get(size)).a) {
                            i3 = size + 1;
                            break;
                        }
                    }
                }
                i3 = 0;
                arrayList.add(i3, mm6Var);
                if (!z2) {
                    if (arrayList.size() > 2000) {
                        arrayList.subList(2000, arrayList.size()).clear();
                    }
                    this.e.O(true);
                }
                if (i3 <= 0 && !z2 && (!this.c.canScrollVertically(1) || mm6Var.a < 0)) {
                    this.d.g1(0, an.M(100.0f));
                    int i7 = mm6Var.a;
                    if (i7 > 0) {
                        this.J = i7;
                    }
                }
                invalidate();
                tk8 tk8Var = (tk8) this;
                mr2 mr2Var = tk8Var.m0.B1;
                if (mr2Var != null) {
                    mr2Var.setCount(tk8Var.getUnreadMessagesCount());
                }
                if (!z2 && i2 > 0 && mm6Var.g > j3) {
                    int i8 = 0;
                    while (true) {
                        if (i8 >= this.a0.size()) {
                            groupcalldonor = null;
                            break;
                        } else {
                            if (cm3.n(((TL_phone.groupCallDonor) this.a0.get(i8)).peer_id) == mm6Var.c) {
                                groupcalldonor = (TL_phone.groupCallDonor) this.a0.get(i8);
                                break;
                            }
                            i8++;
                        }
                    }
                    if (groupcalldonor == null) {
                        groupcalldonor = new TL_phone.groupCallDonor();
                        groupcalldonor.my = aee.h(i5).e() == mm6Var.c;
                        groupcalldonor.peer_id = wp7.w1(i5).C1(mm6Var.c);
                        groupcalldonor.stars = j3;
                        for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                            if (((nm6) arrayList2.get(i9)).b == mm6Var.c) {
                                ((nm6) arrayList2.get(i9)).b();
                                groupcalldonor.stars += ((nm6) arrayList2.get(i9)).d;
                            }
                        }
                        this.a0.add(groupcalldonor);
                    }
                    long j7 = groupcalldonor.stars;
                    long j8 = mm6Var.g;
                    long j9 = j7 + j8;
                    groupcalldonor.stars = j9;
                    h((int) j9, (int) j8, mm6Var.c);
                }
                s();
                if (z2) {
                    yl6 yl6Var = this.k0;
                    an.r(yl6Var);
                    an.i3(yl6Var, 100L);
                }
                wm6 wm6Var = this.T;
                if (wm6Var != null) {
                    wm6Var.O = arrayList;
                    wm6Var.P = arrayList2;
                    return;
                }
                return;
            }
            if (((mm6) arrayList.get(i4)).a == i2) {
                return;
            } else {
                i4++;
            }
        }
    }

    public final void l() {
        int i;
        k46 k46Var = this.I;
        if (k46Var != null) {
            an.r(k46Var);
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
            nm6 nm6Var = (nm6) obj;
            ArrayList arrayList2 = nm6Var.f;
            int size2 = arrayList2.size();
            int i3 = 0;
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                mm6 mm6Var = (mm6) obj2;
                long j2 = mm6Var.g;
                if (j2 > 0) {
                    i = currentTime;
                    i3 = Math.max(i3, es5.b(nm6Var.a, (int) j2, 0) + mm6Var.d);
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
        k46 k46Var2 = new k46(this, (byte) 11);
        this.I = k46Var2;
        an.i3(k46Var2, j);
    }

    public final int m(final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final long j2) {
        int i;
        boolean z;
        TL_phone.groupCallDonor groupcalldonor;
        int i2 = this.R;
        final int i3 = aee.h(i2).i();
        final lfd lfdVar = new lfd();
        lfdVar.call = this.S;
        lfdVar.message = tL_textWithEntities;
        if (j2 > 0) {
            lfdVar.flags |= 1;
            lfdVar.allow_paid_stars = j2;
        }
        lfdVar.random_id = Utilities.b.nextLong();
        lfdVar.flags |= 2;
        lfdVar.send_as = wp7.w1(i2).n1(j);
        ConnectionsManager.getInstance(aee.w0).sendRequest(lfdVar, new RequestDelegate() { // from class: zl6
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                boolean z2 = tLObject instanceof TLRPC.Updates;
                om6 om6Var = om6.this;
                int i4 = i3;
                if (!z2) {
                    if (tL_error != null) {
                        an.h3(new ig2(om6Var, i4, tL_error, j2, j, tL_textWithEntities));
                        return;
                    }
                    return;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                ArrayList A0 = wp7.A0(updates, kbc.class);
                int size = A0.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = A0.get(i5);
                    i5++;
                    kbc kbcVar = (kbc) obj;
                    if (lfdVar.random_id == kbcVar.random_id) {
                        int i6 = kbcVar.id;
                        ArrayList arrayList = om6Var.r;
                        int size2 = arrayList.size();
                        int i7 = 0;
                        while (true) {
                            if (i7 < size2) {
                                Object obj2 = arrayList.get(i7);
                                i7++;
                                mm6 mm6Var = (mm6) obj2;
                                if (mm6Var.a == i4) {
                                    mm6Var.a = i6;
                                    break;
                                }
                            }
                        }
                    }
                }
                wp7.w1(om6Var.R).f4(updates, false);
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
                groupcalldonor2.peer_id = wp7.w1(i2).C1(j);
                groupcalldonor2.stars = j2;
                this.a0.add(groupcalldonor2);
            }
        }
        int currentTime = ConnectionsManager.getInstance(aee.w0).getCurrentTime();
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
        p51 p51Var = this.d0;
        yl6 yl6Var = this.h0;
        byte b = 0;
        if (p51Var == null || !p51Var.m) {
            ta3 ta3Var = new ta3();
            j51 j51Var = new j51(getContext(), ta3Var);
            this.e0 = j51Var;
            j51Var.a.f(R.raw.stars_topup, 32, 32, null);
            this.e0.b.setText(getStarsToastTitle());
            n51 n51Var = new n51(ta3Var, getContext(), true, false);
            this.f0 = n51Var;
            n51Var.e(oo6.M0(2131744476, null));
            this.f0.b = new yl6((tk8) this, b);
            i51 i51Var = new i51(getContext(), ta3Var);
            this.g0 = i51Var;
            i51Var.b = 5000L;
            i51Var.setColor(fqd.u0(fqd.pj, ta3Var));
            this.f0.addView(this.g0, hyg.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
            this.f0.e.setPadding(an.M(12.0f), an.M(8.0f), an.M(30.0f), an.M(8.0f));
            this.e0.setButton(this.f0);
            p51 f = p51.f(this.b, this.e0, -1);
            this.d0 = f;
            f.s = false;
            f.k(true);
            this.d0.w = yl6Var;
        }
        this.V++;
        g(getDefaultPeerId());
        h(getTotalMyStars(), (int) this.V, getDefaultPeerId());
        this.e0.b.setText(getStarsToastTitle());
        this.e0.c.setText(getStarsToastSubtitle());
        this.g0.b = 5000L;
        an.r(yl6Var);
        an.i3(yl6Var, 5000L);
        long j = this.V;
        pa8 pa8Var = ((tk8) this).m0.D1;
        oa8 oa8Var = pa8Var.a;
        oa8Var.c(pa8Var);
        if (oa8Var.s) {
            oa8Var.s = false;
            oa8Var.a(1.0f, null);
        }
        ArrayList arrayList = oa8Var.e;
        while (arrayList.size() > 4) {
            ((qi9) arrayList.remove(0)).y(true);
        }
        int[] iArr = oa8Var.f;
        qi9 qi9Var = new qi9(iArr[Utilities.c.nextInt(iArr.length)], an.M(70.0f), an.M(70.0f));
        qi9Var.N(oa8Var);
        qi9Var.F(true);
        qi9Var.G(0);
        qi9Var.start();
        arrayList.add(qi9Var);
        oa8Var.invalidate();
        hp hpVar = oa8Var.c;
        hpVar.a();
        hpVar.t("+".concat(oo6.E(j, ',')), true, true);
        ma8 ma8Var = oa8Var.d;
        an.r(ma8Var);
        an.i3(ma8Var, 1500L);
        pa8Var.getLocationInWindow(pa8Var.J);
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - pa8Var.H;
        float f2 = pa8Var.I;
        if (j2 < 100) {
            pa8Var.I = f2 + 0.5f;
        } else {
            pa8Var.I = Utilities.i(1.0f - ((j2 - 100) / 200.0f), 1.0f, 0.0f) * f2;
            LaunchActivity.b0((pa8Var.getWidth() / 2.0f) + r0[0], (pa8Var.getHeight() / 2.0f) + r0[1], Utilities.i(pa8Var.I, 0.9f, 0.3f));
            pa8Var.I = 0.0f;
            pa8Var.H = currentTimeMillis;
        }
        i();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        setAllowTouches(true);
        super.onAttachedToWindow();
        if (this.S != null) {
            yl6 yl6Var = this.c0;
            an.r(yl6Var);
            an.h3(yl6Var);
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
        int i = q28.I2;
        int i2 = this.R;
        if (inputGroupCall3 != null) {
            q28.f(i2).n(this, i);
        }
        this.Q = j;
        this.S = inputGroupCall;
        if (inputGroupCall != null) {
            q28.f(i2).b(this, i);
        }
        if (z) {
            this.h0.run();
            yl6 yl6Var = this.c0;
            if (inputGroupCall == null) {
                an.r(yl6Var);
                return z;
            }
            yl6Var.run();
        }
        return z;
    }

    public final float r() {
        return Math.max(Math.max(0.0f, this.O - r0.getTop()), getListViewContentTop()) + this.c.getY();
    }

    public final void s() {
        lm6 lm6Var;
        nm6 nm6Var;
        hm6 hm6Var;
        mm6 mm6Var;
        HashMap hashMap = this.w;
        hashMap.clear();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.a0;
        if (arrayList2 != null) {
            arrayList.addAll(arrayList2);
        }
        Collections.sort(arrayList, new u43((byte) 29));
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
                hashMap.put(Long.valueOf(cm3.n(groupcalldonor.peer_id)), Integer.valueOf(i3));
            }
        }
        int i6 = 0;
        while (true) {
            cw cwVar = this.c;
            if (i6 >= cwVar.getChildCount()) {
                break;
            }
            View childAt = cwVar.getChildAt(i6);
            if ((childAt instanceof hm6) && (mm6Var = (hm6Var = (hm6) childAt).O) != null) {
                int d = d(mm6Var.c);
                mm6 mm6Var2 = hm6Var.O;
                if (d != mm6Var2.h) {
                    mm6Var2.h = d;
                    hm6Var.set(mm6Var2);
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
            mm6 mm6Var3 = (mm6) arrayList3.get(i7);
            int d2 = d(mm6Var3.c);
            if (d2 != mm6Var3.h) {
                mm6Var3.h = d2;
            }
            i7++;
        }
        int i8 = 0;
        while (true) {
            vqd vqdVar = this.f;
            if (i8 >= vqdVar.getChildCount()) {
                break;
            }
            View childAt2 = vqdVar.getChildAt(i8);
            if ((childAt2 instanceof lm6) && (nm6Var = (lm6Var = (lm6) childAt2).f) != null) {
                int d3 = d(nm6Var.b);
                nm6 nm6Var2 = lm6Var.f;
                if (d3 != nm6Var2.e) {
                    nm6Var2.e = d3;
                    lm6Var.set(nm6Var2);
                }
            }
            i8++;
        }
        while (true) {
            ArrayList arrayList4 = this.s;
            if (i >= arrayList4.size()) {
                return;
            }
            nm6 nm6Var3 = (nm6) arrayList4.get(i);
            int d4 = d(nm6Var3.b);
            if (d4 != nm6Var3.e) {
                nm6Var3.e = d4;
            }
            i++;
        }
    }

    public void setAllowTouches(boolean z) {
        this.K = z;
    }

    public void setLivePlayer(wm6 wm6Var) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        byte b = 0;
        boolean z = this.T == null;
        this.T = wm6Var;
        if (!z || wm6Var == null || (arrayList = wm6Var.O) == null || (arrayList2 = wm6Var.P) == null || arrayList == (arrayList3 = this.r) || arrayList2 == (arrayList4 = this.s) || !arrayList3.isEmpty() || !arrayList4.isEmpty()) {
            return;
        }
        arrayList3.addAll(wm6Var.O);
        arrayList4.addAll(wm6Var.P);
        this.e.O(true);
        ConnectionsManager.getInstance(this.R).getCurrentTime();
        Collections.sort(arrayList4, new am6(this, b));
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
        vqd vqdVar = this.f;
        cw cwVar = this.c;
        if (z) {
            ViewPropertyAnimator translationY = cwVar.animate().translationY(this.N ? 0.0f : an.M(35.0f));
            c93 c93Var = c93.h;
            translationY.setInterpolator(c93Var).setUpdateListener(new jg6(this, (byte) 3)).setDuration(420L).start();
            vqdVar.animate().translationY(this.N ? 0.0f : an.M(35.0f)).alpha(this.N ? 1.0f : 0.0f).setInterpolator(c93Var).setDuration(420L).start();
            return;
        }
        cwVar.setTranslationY(!isEmpty ? 0.0f : an.M(35.0f));
        vqdVar.setTranslationY(this.N ? 0.0f : an.M(35.0f));
        vqdVar.setAlpha(this.N ? 1.0f : 0.0f);
        invalidate();
    }
}
