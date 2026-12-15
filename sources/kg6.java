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
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public abstract class kg6 extends FrameLayout implements qv7 {
    public boolean E;
    public g76 F;
    public int G;
    public boolean H;
    public long I;
    public final lp3 J;
    public boolean K;
    public float L;
    public float M;
    public long N;
    public final int O;
    public TLRPC.InputGroupCall P;
    public sg6 Q;
    public long R;
    public long S;
    public boolean T;
    public ArrayList U;
    public boolean V;
    public final tf6 W;
    public final View a;
    public e41 a0;
    public final FrameLayout b;
    public y31 b0;
    public final cv c;
    public c41 c0;
    public final qb6 d;
    public x31 d0;
    public final zb e;
    public final tf6 e0;
    public final wyb f;
    public ValueAnimator f0;
    public boolean g0;
    public final qb6 h;
    public final tf6 h0;
    public final vjc n;
    public final ArrayList r;
    public final ArrayList s;
    public final HashMap w;
    public long x;
    public int y;

    public kg6(Context context, smb smbVar, hmb hmbVar, View view, FrameLayout frameLayout) {
        super(context);
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = new HashMap();
        this.G = -1;
        final byte b = 1;
        this.H = true;
        this.J = new lp3((byte) 8);
        int i = ilc.t0;
        this.O = i;
        this.U = new ArrayList();
        final vd8 vd8Var = (vd8) this;
        this.W = new tf6(vd8Var, b);
        byte b2 = 2;
        this.e0 = new tf6(vd8Var, b2);
        final byte b3 = 0;
        this.g0 = false;
        this.h0 = new tf6(vd8Var, (byte) 3);
        this.a = view;
        this.b = frameLayout;
        view.setAlpha(0.5f);
        cv cvVar = new cv((byte) 26, context, (Object) vd8Var);
        this.c = cvVar;
        cvVar.setWillNotDraw(false);
        qb6 qb6Var = new qb6(1, true);
        this.d = qb6Var;
        cvVar.setLayoutManager(qb6Var);
        zb zbVar = new zb(vd8Var, cvVar, context, i, new vmc() { // from class: rf6
            @Override // vmc
            public final void a(Object obj, Object obj2) {
                byte b4 = b3;
                int i2 = 0;
                vd8 vd8Var2 = vd8Var;
                ArrayList arrayList = (ArrayList) obj;
                switch (b4) {
                    case 0:
                        ArrayList arrayList2 = vd8Var2.r;
                        sg6 sg6Var = vd8Var2.Q;
                        long m = sg6Var == null ? 0L : sg6Var.m();
                        vd8Var2.I = m;
                        while (i2 < arrayList2.size()) {
                            ig6 ig6Var = (ig6) arrayList2.get(i2);
                            if (ig6Var.b || !ig6Var.e || ig6Var.g >= m) {
                                int i3 = cg6.b;
                                kic M = kic.M(cg6.class);
                                M.H = ig6Var;
                                arrayList.add(M);
                            }
                            i2++;
                        }
                        break;
                    default:
                        ArrayList arrayList3 = vd8Var2.s;
                        while (i2 < arrayList3.size()) {
                            jg6 jg6Var = (jg6) arrayList3.get(i2);
                            int i4 = gg6.b;
                            kic M2 = kic.M(gg6.class);
                            M2.H = jg6Var;
                            arrayList.add(M2);
                            i2++;
                        }
                        break;
                }
            }
        }, new s83(), (byte) 2);
        this.e = zbVar;
        cvVar.setAdapter(zbVar);
        zbVar.r = false;
        cvVar.setPadding(bm.M(8.0f), bm.M(7.5f), bm.M(8.0f), bm.M(7.5f));
        cvVar.setClipToPadding(false);
        addView(cvVar, l3f.d(-1, -1.0f, 87, 0.0f, 0.0f, 0.0f, 34.0f));
        cvVar.setOnItemClickListener(new is(vd8Var, hmbVar, smbVar, b2));
        xf6 xf6Var = new xf6(vd8Var);
        xf6Var.m = false;
        xf6Var.C = false;
        f73 f73Var = f73.h;
        xf6Var.o(f73Var);
        xf6Var.n(280L);
        xf6Var.D = (byte) 14;
        cvVar.setItemAnimator(xf6Var);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.msg_arrowright);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setRotation(90.0f);
        imageView.setBackground(gyb.c0(1090519039, 1, -1));
        imageView.setOnClickListener(new tg5(vd8Var, (byte) 22));
        wyb wybVar = new wyb(context, null, (byte) 8);
        this.f = wybVar;
        wybVar.setWillNotDraw(false);
        qb6 qb6Var2 = new qb6(0, false);
        this.h = qb6Var2;
        wybVar.setLayoutManager(qb6Var2);
        vjc vjcVar = new vjc(wybVar, context, i, 0, false, new vmc() { // from class: rf6
            @Override // vmc
            public final void a(Object obj, Object obj2) {
                byte b4 = b;
                int i2 = 0;
                vd8 vd8Var2 = vd8Var;
                ArrayList arrayList = (ArrayList) obj;
                switch (b4) {
                    case 0:
                        ArrayList arrayList2 = vd8Var2.r;
                        sg6 sg6Var = vd8Var2.Q;
                        long m = sg6Var == null ? 0L : sg6Var.m();
                        vd8Var2.I = m;
                        while (i2 < arrayList2.size()) {
                            ig6 ig6Var = (ig6) arrayList2.get(i2);
                            if (ig6Var.b || !ig6Var.e || ig6Var.g >= m) {
                                int i3 = cg6.b;
                                kic M = kic.M(cg6.class);
                                M.H = ig6Var;
                                arrayList.add(M);
                            }
                            i2++;
                        }
                        break;
                    default:
                        ArrayList arrayList3 = vd8Var2.s;
                        while (i2 < arrayList3.size()) {
                            jg6 jg6Var = (jg6) arrayList3.get(i2);
                            int i4 = gg6.b;
                            kic M2 = kic.M(gg6.class);
                            M2.H = jg6Var;
                            arrayList.add(M2);
                            i2++;
                        }
                        break;
                }
            }
        }, null);
        this.n = vjcVar;
        wybVar.setAdapter(vjcVar);
        vjcVar.r = false;
        wybVar.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        wybVar.setClipToPadding(false);
        addView(wybVar, l3f.d(-1, 26.0f, 87, 0.0f, 0.0f, 0.0f, 9.66f));
        wybVar.setOnItemClickListener(new sf6(vd8Var));
        yf6 yf6Var = new yf6();
        yf6Var.m = false;
        yf6Var.C = false;
        yf6Var.o(f73Var);
        yf6Var.n(350L);
        wybVar.setItemAnimator(yf6Var);
        t(false);
    }

    private long getDefaultPeerId() {
        TLRPC.Peer defaultSendAs = getDefaultSendAs();
        sg6 sg6Var = this.Q;
        if (sg6Var != null && sg6Var.o()) {
            if (this.Q.s == null ? false : !r1.messages_enabled) {
                return this.N;
            }
        }
        return defaultSendAs == null ? ilc.h(this.O).e() : si3.n(defaultSendAs);
    }

    private int getListViewTop() {
        cv cvVar = this.c;
        int height = cvVar.getHeight();
        for (int i = 0; i < cvVar.getChildCount(); i++) {
            height = Math.min(cvVar.getChildAt(i).getTop(), height);
        }
        return cvVar.getHeight() - height;
    }

    private CharSequence getStarsToastSubtitle() {
        return bm.V2(ki6.H(',', "PaidMessageSentSubtitle", Math.max(0, (int) this.S)));
    }

    private String getStarsToastTitle() {
        return ki6.M0(2131744585, null);
    }

    private int getTotalMyStars() {
        int i = (int) this.S;
        for (int i2 = 0; i2 < this.U.size(); i2++) {
            if (((TL_phone.groupCallDonor) this.U.get(i2)).my) {
                i = (int) (i + ((TL_phone.groupCallDonor) this.U.get(i2)).stars);
            }
        }
        return i;
    }

    public final void a() {
        this.S = 0L;
        g(getDefaultPeerId());
        r38 r38Var = ((vd8) this).j0.A1;
        q38 q38Var = r38Var.a;
        q38Var.c(r38Var);
        q38Var.b();
        i();
    }

    public final void b(int i) {
        ArrayList arrayList;
        ig6 ig6Var;
        ArrayList arrayList2;
        boolean z;
        byte b = 0;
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
                    this.R -= j;
                    i();
                }
            }
            int i3 = 0;
            while (true) {
                arrayList2 = this.s;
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
            z = false;
            arrayList.remove(i2);
            this.e.O(true);
            if (z) {
                ConnectionsManager.getInstance(this.O).getCurrentTime();
                Collections.sort(arrayList2, new wf6(this, b));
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
            cv cvVar = this.c;
            if (i2 >= cvVar.getChildCount()) {
                return null;
            }
            View childAt = cvVar.getChildAt(i2);
            if ((childAt instanceof dg6) && (ig6Var = (dg6Var = (dg6) childAt).L) != null && ig6Var.a == i) {
                return dg6Var;
            }
            i2++;
        }
    }

    public final int d(long j) {
        return ((Integer) Map.-EL.getOrDefault(this.w, Long.valueOf(j), 0)).intValue();
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.I2) {
            int i3 = 0;
            long longValue = ((Long) objArr[0]).longValue();
            TLObject tLObject = (TLObject) objArr[1];
            boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
            if (tLObject instanceof TL_update.TL_updateGroupCallMessage) {
                TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) tLObject;
                TLRPC.InputGroupCall inputGroupCall = this.P;
                if (inputGroupCall == null || inputGroupCall.id != longValue) {
                    return;
                }
                TLRPC.GroupCallMessage groupCallMessage = tL_updateGroupCallMessage.message;
                int i4 = groupCallMessage.date;
                int i5 = groupCallMessage.id;
                boolean z = groupCallMessage.from_admin;
                long n = si3.n(groupCallMessage.from_id);
                TLRPC.GroupCallMessage groupCallMessage2 = tL_updateGroupCallMessage.message;
                k(i4, i5, z, n, groupCallMessage2.message, groupCallMessage2.paid_message_stars, booleanValue);
                return;
            }
            if (tLObject instanceof TL_update.TL_updateDeleteGroupCallMessages) {
                TL_update.TL_updateDeleteGroupCallMessages tL_updateDeleteGroupCallMessages = (TL_update.TL_updateDeleteGroupCallMessages) tLObject;
                TLRPC.InputGroupCall inputGroupCall2 = this.P;
                if (inputGroupCall2 == null || inputGroupCall2.id != longValue) {
                    return;
                }
                ArrayList<Integer> arrayList = tL_updateDeleteGroupCallMessages.messages;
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
        if (!this.H) {
            return false;
        }
        if (motionEvent.getAction() != 0 || motionEvent.getY() >= r()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        cv cvVar = this.c;
        if (view != cvVar) {
            return super.drawChild(canvas, view, j);
        }
        if (cvVar.getAlpha() <= 0.0f) {
            return true;
        }
        float max = Math.max(0.0f, this.L - cvVar.getTop()) + cvVar.getY();
        canvas.saveLayerAlpha(cvVar.getX(), cvVar.getY(), cvVar.getX() + cvVar.getWidth(), cvVar.getY() + cvVar.getHeight(), uv7.d4, 31);
        canvas.save();
        canvas.translate(0.0f, Math.min((cvVar.getY() + cvVar.getHeight()) - max, getListViewTop()) * (1.0f - cvVar.getAlpha()));
        canvas.clipRect(0.0f, max, getWidth(), getHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        RectF rectF = bm.P;
        rectF.set(0.0f, max, getWidth(), bm.M(12.0f) + max);
        lp3 lp3Var = this.J;
        lp3Var.q(canvas, rectF, 1, 1.0f);
        rectF.set(0.0f, (cvVar.getY() + cvVar.getHeight()) - bm.M(12.0f), getWidth(), cvVar.getHeight() + cvVar.getBottom());
        lp3Var.q(canvas, rectF, 3, 1.0f);
        canvas.restore();
        return drawChild;
    }

    public final boolean e() {
        TLRPC.InputGroupCall inputGroupCall;
        TLRPC.GroupCall groupCall;
        if (getDefaultPeerId() < 0 && getDefaultPeerId() != this.N) {
            return false;
        }
        long j = this.N;
        int i = this.O;
        if (j >= 0) {
            return j == ilc.h(i).e();
        }
        sg6 sg6Var = this.Q;
        if (sg6Var == null || (inputGroupCall = this.P) == null || inputGroupCall.id != sg6Var.j() || (groupCall = this.Q.s) == null || !groupCall.creator) {
            return bf2.w(14, oj7.s1(i).M0(Long.valueOf(-this.N)));
        }
        return true;
    }

    public final Integer f(Long l) {
        this.e0.run();
        this.S = l.longValue();
        e41 I = new m41(this.b, new s83()).I(R.raw.stars_topup, getStarsToastTitle(), getStarsToastSubtitle());
        boolean z = false;
        I.s = false;
        I.k(true);
        this.S = 0L;
        this.T = true;
        int n = n(new TLRPC.TL_textWithEntities(), l.longValue());
        sg6 sg6Var = this.Q;
        long m = sg6Var != null ? sg6Var.m() : 0L;
        if (getDefaultPeerId() == this.N && e()) {
            z = true;
        }
        return (l.longValue() >= m || z) ? Integer.valueOf(n) : Integer.valueOf(TLObject.FLAG_31);
    }

    public abstract void g(long j);

    public TLRPC.Peer getDefaultSendAs() {
        return null;
    }

    public int getListViewContentTop() {
        cv cvVar = this.c;
        int height = cvVar.getHeight();
        for (int i = 0; i < cvVar.getChildCount(); i++) {
            height = Math.min(cvVar.getChildAt(i).getTop(), height);
        }
        return height;
    }

    public int getMessagesCount() {
        return this.r.size();
    }

    public long getStarsCount() {
        return this.R + this.S;
    }

    public int getUnreadMessagesCount() {
        int i = 0;
        if (this.G < 0) {
            return 0;
        }
        sg6 sg6Var = this.Q;
        long m = sg6Var == null ? 0L : sg6Var.m();
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i >= arrayList.size()) {
                return i2;
            }
            ig6 ig6Var = (ig6) arrayList.get(i);
            int i3 = ig6Var.a;
            if (i3 >= 0 && i3 > this.G && (ig6Var.b || !ig6Var.e || ig6Var.g >= m)) {
                i2++;
            }
            i++;
        }
    }

    public abstract void h(int i, int i2, long j);

    public abstract void i();

    public final void j(boolean z) {
        this.e0.run();
        ArrayList arrayList = new ArrayList();
        if (this.U != null) {
            for (int i = 0; i < this.U.size(); i++) {
                TL_phone.groupCallDonor groupcalldonor = (TL_phone.groupCallDonor) this.U.get(i);
                TLRPC.TL_messageReactor tL_messageReactor = new TLRPC.TL_messageReactor();
                tL_messageReactor.anonymous = groupcalldonor.anonymous;
                tL_messageReactor.my = groupcalldonor.my;
                tL_messageReactor.count = (int) groupcalldonor.stars;
                tL_messageReactor.peer_id = groupcalldonor.peer_id;
                arrayList.add(tL_messageReactor);
            }
        }
        long e = ilc.h(this.O).e();
        TLRPC.Peer defaultSendAs = getDefaultSendAs();
        if (defaultSendAs != null) {
            e = si3.n(defaultSendAs);
        }
        r83 r83Var = new r83((byte) 1);
        dab dabVar = new dab(getContext(), this.O, this.N, null, null, arrayList, !z, true, e, r83Var);
        vd8 vd8Var = (vd8) this;
        dabVar.F1 = vd8Var;
        dabVar.H1 = new sf6(vd8Var);
        dabVar.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k(int i, int i2, boolean z, long j, TLRPC.TL_textWithEntities tL_textWithEntities, long j2, boolean z2) {
        long j3;
        int i3;
        TL_phone.groupCallDonor groupcalldonor;
        jg6 jg6Var;
        Object[] objArr;
        Object[] objArr2 = 0;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i4 >= arrayList.size()) {
                int i5 = this.O;
                int currentTime = ConnectionsManager.getInstance(i5).getCurrentTime();
                ig6 ig6Var = new ig6();
                ig6Var.d = i;
                ig6Var.b = z;
                ig6Var.c = j;
                ig6Var.f = tL_textWithEntities;
                ig6Var.g = j2;
                ig6Var.a = i2;
                ig6Var.e = TextUtils.isEmpty(tL_textWithEntities.text);
                int b = qm5.b(i5, (int) ig6Var.g, 0);
                long j4 = ig6Var.g;
                long j5 = 0;
                ArrayList arrayList2 = this.s;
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
                        this.f.m1();
                        objArr = false;
                    }
                    jg6Var.c();
                    t(true);
                    l();
                    Collections.sort(arrayList2, new wf6(this, objArr2 == true ? 1 : 0));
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
                        this.R += j6;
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
                    this.d.g1(0, bm.M(100.0f));
                    int i7 = ig6Var.a;
                    if (i7 > 0) {
                        this.G = i7;
                    }
                }
                invalidate();
                vd8 vd8Var = (vd8) this;
                op2 op2Var = vd8Var.j0.y1;
                if (op2Var != null) {
                    op2Var.setCount(vd8Var.getUnreadMessagesCount());
                }
                if (!z2 && i2 > 0 && ig6Var.g > j3) {
                    int i8 = 0;
                    while (true) {
                        if (i8 >= this.U.size()) {
                            groupcalldonor = null;
                            break;
                        } else {
                            if (si3.n(((TL_phone.groupCallDonor) this.U.get(i8)).peer_id) == ig6Var.c) {
                                groupcalldonor = (TL_phone.groupCallDonor) this.U.get(i8);
                                break;
                            }
                            i8++;
                        }
                    }
                    if (groupcalldonor == null) {
                        groupcalldonor = new TL_phone.groupCallDonor();
                        groupcalldonor.my = ilc.h(i5).e() == ig6Var.c;
                        groupcalldonor.peer_id = oj7.s1(i5).y1(ig6Var.c);
                        groupcalldonor.stars = j3;
                        for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                            if (((jg6) arrayList2.get(i9)).b == ig6Var.c) {
                                ((jg6) arrayList2.get(i9)).b();
                                groupcalldonor.stars += ((jg6) arrayList2.get(i9)).d;
                            }
                        }
                        this.U.add(groupcalldonor);
                    }
                    long j7 = groupcalldonor.stars;
                    long j8 = ig6Var.g;
                    long j9 = j7 + j8;
                    groupcalldonor.stars = j9;
                    h((int) j9, (int) j8, ig6Var.c);
                }
                s();
                if (z2) {
                    tf6 tf6Var = this.h0;
                    bm.r(tf6Var);
                    bm.g3(tf6Var, 100L);
                }
                sg6 sg6Var = this.Q;
                if (sg6Var != null) {
                    sg6Var.L = arrayList;
                    sg6Var.M = arrayList2;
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
        g76 g76Var = this.F;
        if (g76Var != null) {
            bm.r(g76Var);
            this.F = null;
        }
        int currentTime = ConnectionsManager.getInstance(this.O).getCurrentTime();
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
                    i3 = Math.max(i3, qm5.b(jg6Var.a, (int) j2, 0) + ig6Var.d);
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
        g76 g76Var2 = new g76(this, (byte) 6);
        this.F = g76Var2;
        bm.g3(g76Var2, j);
    }

    public final int m(final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final long j2) {
        int i;
        boolean z;
        TL_phone.groupCallDonor groupcalldonor;
        int i2 = this.O;
        final int i3 = ilc.h(i2).i();
        final TL_phone.sendGroupCallMessage sendgroupcallmessage = new TL_phone.sendGroupCallMessage();
        sendgroupcallmessage.call = this.P;
        sendgroupcallmessage.message = tL_textWithEntities;
        if (j2 > 0) {
            sendgroupcallmessage.flags |= 1;
            sendgroupcallmessage.allow_paid_stars = j2;
        }
        sendgroupcallmessage.random_id = Utilities.b.nextLong();
        sendgroupcallmessage.flags |= 2;
        sendgroupcallmessage.send_as = oj7.s1(i2).j1(j);
        ConnectionsManager.getInstance(ilc.t0).sendRequest(sendgroupcallmessage, new RequestDelegate() { // from class: uf6
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                boolean z2 = tLObject instanceof TLRPC.Updates;
                kg6 kg6Var = kg6.this;
                int i4 = i3;
                if (!z2) {
                    if (tL_error != null) {
                        bm.f3(new le2(kg6Var, i4, tL_error, j2, j, tL_textWithEntities));
                        return;
                    }
                    return;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                ArrayList z0 = oj7.z0(updates, TL_update.TL_updateMessageID.class);
                int size = z0.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = z0.get(i5);
                    i5++;
                    TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) obj;
                    if (sendgroupcallmessage.random_id == tL_updateMessageID.random_id) {
                        int i6 = tL_updateMessageID.id;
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
                oj7.s1(kg6Var.O).Z3(updates, false);
            }
        });
        if (this.U != null && j2 > 0) {
            int i4 = 0;
            while (true) {
                if (i4 >= this.U.size()) {
                    groupcalldonor = null;
                    break;
                }
                if (((TL_phone.groupCallDonor) this.U.get(i4)).my) {
                    groupcalldonor = (TL_phone.groupCallDonor) this.U.get(i4);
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
                groupcalldonor2.peer_id = oj7.s1(i2).y1(j);
                groupcalldonor2.stars = j2;
                this.U.add(groupcalldonor2);
            }
        }
        int currentTime = ConnectionsManager.getInstance(ilc.t0).getCurrentTime();
        if (j == this.N || e()) {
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
        e41 e41Var = this.a0;
        tf6 tf6Var = this.e0;
        byte b = 0;
        if (e41Var == null || !e41Var.m) {
            s83 s83Var = new s83();
            y31 y31Var = new y31(getContext(), s83Var);
            this.b0 = y31Var;
            y31Var.a.f(R.raw.stars_topup, 32, 32, null);
            this.b0.b.setText(getStarsToastTitle());
            c41 c41Var = new c41(s83Var, getContext(), true, false);
            this.c0 = c41Var;
            c41Var.e(ki6.M0(2131744583, null));
            this.c0.b = new tf6((vd8) this, b);
            x31 x31Var = new x31(getContext(), s83Var);
            this.d0 = x31Var;
            x31Var.b = 5000L;
            x31Var.setColor(gyb.u0(gyb.pj, s83Var));
            this.c0.addView(this.d0, l3f.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
            this.c0.e.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(30.0f), bm.M(8.0f));
            this.b0.setButton(this.c0);
            e41 f = e41.f(this.b, this.b0, -1);
            this.a0 = f;
            f.s = false;
            f.k(true);
            this.a0.w = tf6Var;
        }
        this.S++;
        g(getDefaultPeerId());
        h(getTotalMyStars(), (int) this.S, getDefaultPeerId());
        this.b0.b.setText(getStarsToastTitle());
        this.b0.c.setText(getStarsToastSubtitle());
        this.d0.b = 5000L;
        bm.r(tf6Var);
        bm.g3(tf6Var, 5000L);
        long j = this.S;
        r38 r38Var = ((vd8) this).j0.A1;
        q38 q38Var = r38Var.a;
        q38Var.c(r38Var);
        if (q38Var.s) {
            q38Var.s = false;
            q38Var.a(1.0f, null);
        }
        ArrayList arrayList = q38Var.e;
        while (arrayList.size() > 4) {
            ((gb9) arrayList.remove(0)).y(true);
        }
        int[] iArr = q38Var.f;
        gb9 gb9Var = new gb9(iArr[Utilities.c.nextInt(iArr.length)], bm.M(70.0f), bm.M(70.0f));
        gb9Var.N(q38Var);
        gb9Var.F(true);
        gb9Var.G(0);
        gb9Var.start();
        arrayList.add(gb9Var);
        q38Var.invalidate();
        io ioVar = q38Var.c;
        ioVar.a();
        ioVar.t("+".concat(ki6.E(j, ',')), true, true);
        o38 o38Var = q38Var.d;
        bm.r(o38Var);
        bm.g3(o38Var, 1500L);
        r38Var.getLocationInWindow(r38Var.G);
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - r38Var.E;
        float f2 = r38Var.F;
        if (j2 < 100) {
            r38Var.F = f2 + 0.5f;
        } else {
            r38Var.F = Utilities.i(1.0f - ((j2 - 100) / 200.0f), 1.0f, 0.0f) * f2;
            LaunchActivity.a0((r38Var.getWidth() / 2.0f) + r0[0], (r38Var.getHeight() / 2.0f) + r0[1], Utilities.i(r38Var.F, 0.9f, 0.3f));
            r38Var.F = 0.0f;
            r38Var.E = currentTimeMillis;
        }
        i();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        setAllowTouches(true);
        super.onAttachedToWindow();
        if (this.P != null) {
            tf6 tf6Var = this.W;
            bm.r(tf6Var);
            bm.f3(tf6Var);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.P != null) {
            bm.r(this.W);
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
        TLRPC.InputGroupCall inputGroupCall2 = this.P;
        if ((inputGroupCall2 == null ? 0L : inputGroupCall2.id) != (inputGroupCall != null ? inputGroupCall.id : 0L)) {
            this.r.clear();
            z = true;
            this.e.O(true);
        } else {
            z = false;
        }
        TLRPC.InputGroupCall inputGroupCall3 = this.P;
        int i = uv7.I2;
        int i2 = this.O;
        if (inputGroupCall3 != null) {
            uv7.f(i2).n(this, i);
        }
        this.N = j;
        this.P = inputGroupCall;
        if (inputGroupCall != null) {
            uv7.f(i2).b(this, i);
        }
        if (z) {
            this.e0.run();
            tf6 tf6Var = this.W;
            if (inputGroupCall == null) {
                bm.r(tf6Var);
                return z;
            }
            tf6Var.run();
        }
        return z;
    }

    public final float r() {
        return Math.max(Math.max(0.0f, this.L - r0.getTop()), getListViewContentTop()) + this.c.getY();
    }

    public final void s() {
        hg6 hg6Var;
        jg6 jg6Var;
        dg6 dg6Var;
        ig6 ig6Var;
        HashMap hashMap = this.w;
        hashMap.clear();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.U;
        if (arrayList2 != null) {
            arrayList.addAll(arrayList2);
        }
        Collections.sort(arrayList, new v23((byte) 29));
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
                hashMap.put(Long.valueOf(si3.n(groupcalldonor.peer_id)), Integer.valueOf(i3));
            }
        }
        int i6 = 0;
        while (true) {
            cv cvVar = this.c;
            if (i6 >= cvVar.getChildCount()) {
                break;
            }
            View childAt = cvVar.getChildAt(i6);
            if ((childAt instanceof dg6) && (ig6Var = (dg6Var = (dg6) childAt).L) != null) {
                int d = d(ig6Var.c);
                ig6 ig6Var2 = dg6Var.L;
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
            wyb wybVar = this.f;
            if (i8 >= wybVar.getChildCount()) {
                break;
            }
            View childAt2 = wybVar.getChildAt(i8);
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
        this.H = z;
    }

    public void setLivePlayer(sg6 sg6Var) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        byte b = 0;
        boolean z = this.Q == null;
        this.Q = sg6Var;
        if (!z || sg6Var == null || (arrayList = sg6Var.L) == null || (arrayList2 = sg6Var.M) == null || arrayList == (arrayList3 = this.r) || arrayList2 == (arrayList4 = this.s) || !arrayList3.isEmpty() || !arrayList4.isEmpty()) {
            return;
        }
        arrayList3.addAll(sg6Var.L);
        arrayList4.addAll(sg6Var.M);
        this.e.O(true);
        ConnectionsManager.getInstance(this.O).getCurrentTime();
        Collections.sort(arrayList4, new wf6(this, b));
        this.n.O(true);
        t(false);
    }

    public final void t(boolean z) {
        ArrayList arrayList = this.s;
        if (z && this.K == (!arrayList.isEmpty())) {
            return;
        }
        boolean isEmpty = arrayList.isEmpty();
        this.K = !isEmpty;
        wyb wybVar = this.f;
        cv cvVar = this.c;
        if (z) {
            ViewPropertyAnimator translationY = cvVar.animate().translationY(this.K ? 0.0f : bm.M(35.0f));
            f73 f73Var = f73.h;
            translationY.setInterpolator(f73Var).setUpdateListener(new vf6(this, (byte) 0)).setDuration(420L).start();
            wybVar.animate().translationY(this.K ? 0.0f : bm.M(35.0f)).alpha(this.K ? 1.0f : 0.0f).setInterpolator(f73Var).setDuration(420L).start();
            return;
        }
        cvVar.setTranslationY(!isEmpty ? 0.0f : bm.M(35.0f));
        wybVar.setTranslationY(this.K ? 0.0f : bm.M(35.0f));
        wybVar.setAlpha(this.K ? 1.0f : 0.0f);
        invalidate();
    }
}
