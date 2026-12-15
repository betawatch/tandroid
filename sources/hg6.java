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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public abstract class hg6 extends FrameLayout implements nv7 {
    public boolean E;
    public f86 F;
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
    public pg6 Q;
    public long R;
    public long S;
    public boolean T;
    public ArrayList U;
    public boolean V;
    public final qf6 W;
    public final View a;
    public e41 a0;
    public final FrameLayout b;
    public y31 b0;
    public final cv c;
    public c41 c0;
    public final nb6 d;
    public x31 d0;
    public final zb e;
    public final qf6 e0;
    public final syb f;
    public ValueAnimator f0;
    public boolean g0;
    public final nb6 h;
    public final qf6 h0;
    public final rjc n;
    public final ArrayList r;
    public final ArrayList s;
    public final HashMap w;
    public long x;
    public int y;

    public hg6(Context context, nmb nmbVar, cmb cmbVar, View view, FrameLayout frameLayout) {
        super(context);
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = new HashMap();
        this.G = -1;
        final byte b = 1;
        this.H = true;
        this.J = new lp3((byte) 8);
        int i = dlc.t0;
        this.O = i;
        this.U = new ArrayList();
        final sd8 sd8Var = (sd8) this;
        this.W = new qf6(sd8Var, b);
        byte b2 = 2;
        this.e0 = new qf6(sd8Var, b2);
        final byte b3 = 0;
        this.g0 = false;
        this.h0 = new qf6(sd8Var, (byte) 3);
        this.a = view;
        this.b = frameLayout;
        view.setAlpha(0.5f);
        cv cvVar = new cv((byte) 26, context, (Object) sd8Var);
        this.c = cvVar;
        cvVar.setWillNotDraw(false);
        nb6 nb6Var = new nb6(1, true);
        this.d = nb6Var;
        cvVar.setLayoutManager(nb6Var);
        zb zbVar = new zb(sd8Var, cvVar, context, i, new qmc() { // from class: of6
            @Override // qmc
            public final void a(Object obj, Object obj2) {
                byte b4 = b3;
                int i2 = 0;
                sd8 sd8Var2 = sd8Var;
                ArrayList arrayList = (ArrayList) obj;
                switch (b4) {
                    case 0:
                        ArrayList arrayList2 = sd8Var2.r;
                        pg6 pg6Var = sd8Var2.Q;
                        long m = pg6Var == null ? 0L : pg6Var.m();
                        sd8Var2.I = m;
                        while (i2 < arrayList2.size()) {
                            fg6 fg6Var = (fg6) arrayList2.get(i2);
                            if (fg6Var.b || !fg6Var.e || fg6Var.g >= m) {
                                int i3 = zf6.b;
                                gic M = gic.M(zf6.class);
                                M.H = fg6Var;
                                arrayList.add(M);
                            }
                            i2++;
                        }
                        break;
                    default:
                        ArrayList arrayList3 = sd8Var2.s;
                        while (i2 < arrayList3.size()) {
                            gg6 gg6Var = (gg6) arrayList3.get(i2);
                            int i4 = dg6.b;
                            gic M2 = gic.M(dg6.class);
                            M2.H = gg6Var;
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
        addView(cvVar, h3f.d(-1, -1.0f, 87, 0.0f, 0.0f, 0.0f, 34.0f));
        cvVar.setOnItemClickListener(new is(sd8Var, cmbVar, nmbVar, b2));
        uf6 uf6Var = new uf6(sd8Var);
        uf6Var.m = false;
        uf6Var.C = false;
        f73 f73Var = f73.h;
        uf6Var.o(f73Var);
        uf6Var.n(280L);
        uf6Var.D = (byte) 14;
        cvVar.setItemAnimator(uf6Var);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.msg_arrowright);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setRotation(90.0f);
        imageView.setBackground(cyb.c0(1090519039, 1, -1));
        imageView.setOnClickListener(new qg5(sd8Var, (byte) 22));
        syb sybVar = new syb(context, null, (byte) 8);
        this.f = sybVar;
        sybVar.setWillNotDraw(false);
        nb6 nb6Var2 = new nb6(0, false);
        this.h = nb6Var2;
        sybVar.setLayoutManager(nb6Var2);
        rjc rjcVar = new rjc(sybVar, context, i, 0, false, new qmc() { // from class: of6
            @Override // qmc
            public final void a(Object obj, Object obj2) {
                byte b4 = b;
                int i2 = 0;
                sd8 sd8Var2 = sd8Var;
                ArrayList arrayList = (ArrayList) obj;
                switch (b4) {
                    case 0:
                        ArrayList arrayList2 = sd8Var2.r;
                        pg6 pg6Var = sd8Var2.Q;
                        long m = pg6Var == null ? 0L : pg6Var.m();
                        sd8Var2.I = m;
                        while (i2 < arrayList2.size()) {
                            fg6 fg6Var = (fg6) arrayList2.get(i2);
                            if (fg6Var.b || !fg6Var.e || fg6Var.g >= m) {
                                int i3 = zf6.b;
                                gic M = gic.M(zf6.class);
                                M.H = fg6Var;
                                arrayList.add(M);
                            }
                            i2++;
                        }
                        break;
                    default:
                        ArrayList arrayList3 = sd8Var2.s;
                        while (i2 < arrayList3.size()) {
                            gg6 gg6Var = (gg6) arrayList3.get(i2);
                            int i4 = dg6.b;
                            gic M2 = gic.M(dg6.class);
                            M2.H = gg6Var;
                            arrayList.add(M2);
                            i2++;
                        }
                        break;
                }
            }
        }, null);
        this.n = rjcVar;
        sybVar.setAdapter(rjcVar);
        rjcVar.r = false;
        sybVar.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        sybVar.setClipToPadding(false);
        addView(sybVar, h3f.d(-1, 26.0f, 87, 0.0f, 0.0f, 0.0f, 9.66f));
        sybVar.setOnItemClickListener(new pf6(sd8Var));
        vf6 vf6Var = new vf6();
        vf6Var.m = false;
        vf6Var.C = false;
        vf6Var.o(f73Var);
        vf6Var.n(350L);
        sybVar.setItemAnimator(vf6Var);
        t(false);
    }

    private long getDefaultPeerId() {
        TLRPC.Peer defaultSendAs = getDefaultSendAs();
        pg6 pg6Var = this.Q;
        if (pg6Var != null && pg6Var.o()) {
            if (this.Q.s == null ? false : !r1.messages_enabled) {
                return this.N;
            }
        }
        return defaultSendAs == null ? dlc.h(this.O).e() : si3.n(defaultSendAs);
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
        return bm.V2(hi6.H(',', "PaidMessageSentSubtitle", Math.max(0, (int) this.S)));
    }

    private String getStarsToastTitle() {
        return hi6.M0(2131744585, null);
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
        o38 o38Var = ((sd8) this).j0.A1;
        n38 n38Var = o38Var.a;
        n38Var.c(o38Var);
        n38Var.b();
        i();
    }

    public final void b(int i) {
        ArrayList arrayList;
        fg6 fg6Var;
        ArrayList arrayList2;
        boolean z;
        byte b = 0;
        int i2 = 0;
        while (true) {
            arrayList = this.r;
            if (i2 >= arrayList.size()) {
                i2 = -1;
                fg6Var = null;
                break;
            } else {
                if (((fg6) arrayList.get(i2)).a == i) {
                    fg6Var = (fg6) arrayList.get(i2);
                    break;
                }
                i2++;
            }
        }
        if (fg6Var != null) {
            if (fg6Var.a < 0 && fg6Var.e) {
                long j = fg6Var.g;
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
                if (((gg6) arrayList2.get(i3)).f.contains(fg6Var)) {
                    ((gg6) arrayList2.get(i3)).f.remove(fg6Var);
                    if (((gg6) arrayList2.get(i3)).f.isEmpty()) {
                        arrayList2.remove(i3);
                        z = true;
                    } else {
                        ((gg6) arrayList2.get(i3)).c();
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
                Collections.sort(arrayList2, new tf6(this, b));
                this.n.O(true);
                s();
                t(true);
            }
        }
    }

    public final ag6 c(int i) {
        ag6 ag6Var;
        fg6 fg6Var;
        int i2 = 0;
        while (true) {
            cv cvVar = this.c;
            if (i2 >= cvVar.getChildCount()) {
                return null;
            }
            View childAt = cvVar.getChildAt(i2);
            if ((childAt instanceof ag6) && (fg6Var = (ag6Var = (ag6) childAt).L) != null && fg6Var.a == i) {
                return ag6Var;
            }
            i2++;
        }
    }

    public final int d(long j) {
        return ((Integer) Map.-EL.getOrDefault(this.w, Long.valueOf(j), 0)).intValue();
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rv7.I2) {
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
        canvas.saveLayerAlpha(cvVar.getX(), cvVar.getY(), cvVar.getX() + cvVar.getWidth(), cvVar.getY() + cvVar.getHeight(), rv7.d4, 31);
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
            return j == dlc.h(i).e();
        }
        pg6 pg6Var = this.Q;
        if (pg6Var == null || (inputGroupCall = this.P) == null || inputGroupCall.id != pg6Var.j() || (groupCall = this.Q.s) == null || !groupCall.creator) {
            return bf2.w(14, lj7.s1(i).M0(Long.valueOf(-this.N)));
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
        pg6 pg6Var = this.Q;
        long m = pg6Var != null ? pg6Var.m() : 0L;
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
        pg6 pg6Var = this.Q;
        long m = pg6Var == null ? 0L : pg6Var.m();
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i >= arrayList.size()) {
                return i2;
            }
            fg6 fg6Var = (fg6) arrayList.get(i);
            int i3 = fg6Var.a;
            if (i3 >= 0 && i3 > this.G && (fg6Var.b || !fg6Var.e || fg6Var.g >= m)) {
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
        long e = dlc.h(this.O).e();
        TLRPC.Peer defaultSendAs = getDefaultSendAs();
        if (defaultSendAs != null) {
            e = si3.n(defaultSendAs);
        }
        r83 r83Var = new r83((byte) 1);
        aab aabVar = new aab(getContext(), this.O, this.N, null, null, arrayList, !z, true, e, r83Var);
        sd8 sd8Var = (sd8) this;
        aabVar.F1 = sd8Var;
        aabVar.H1 = new pf6(sd8Var);
        aabVar.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k(int i, int i2, boolean z, long j, TLRPC.TL_textWithEntities tL_textWithEntities, long j2, boolean z2) {
        long j3;
        int i3;
        TL_phone.groupCallDonor groupcalldonor;
        gg6 gg6Var;
        Object[] objArr;
        Object[] objArr2 = 0;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i4 >= arrayList.size()) {
                int i5 = this.O;
                int currentTime = ConnectionsManager.getInstance(i5).getCurrentTime();
                fg6 fg6Var = new fg6();
                fg6Var.d = i;
                fg6Var.b = z;
                fg6Var.c = j;
                fg6Var.f = tL_textWithEntities;
                fg6Var.g = j2;
                fg6Var.a = i2;
                fg6Var.e = TextUtils.isEmpty(tL_textWithEntities.text);
                int b = nm5.b(i5, (int) fg6Var.g, 0);
                long j4 = fg6Var.g;
                long j5 = 0;
                ArrayList arrayList2 = this.s;
                if (j4 <= 0 || b <= 0 || currentTime - fg6Var.d > b) {
                    j3 = 0;
                } else {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= arrayList2.size()) {
                            j3 = j5;
                            gg6Var = null;
                            break;
                        }
                        j3 = j5;
                        if (((gg6) arrayList2.get(i6)).b == j) {
                            gg6Var = (gg6) arrayList2.get(i6);
                            break;
                        } else {
                            i6++;
                            j5 = j3;
                        }
                    }
                    if (gg6Var == null) {
                        gg6Var = new gg6();
                        ArrayList arrayList3 = new ArrayList();
                        gg6Var.f = arrayList3;
                        gg6Var.a = i5;
                        gg6Var.b = j;
                        arrayList3.add(fg6Var);
                        arrayList2.add(0, gg6Var);
                        objArr = true;
                    } else {
                        gg6Var.f.add(fg6Var);
                        this.f.m1();
                        objArr = false;
                    }
                    gg6Var.c();
                    t(true);
                    l();
                    Collections.sort(arrayList2, new tf6(this, objArr2 == true ? 1 : 0));
                    if (!z2) {
                        this.n.O(true);
                    }
                    if (objArr != false) {
                        this.h.m0(0);
                    }
                }
                if (!z2 && fg6Var.e) {
                    long j6 = fg6Var.g;
                    if (j6 > j3) {
                        this.R += j6;
                        i();
                    }
                }
                if (fg6Var.a >= 0) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (fg6Var.a < ((fg6) arrayList.get(size)).a) {
                            i3 = size + 1;
                            break;
                        }
                    }
                }
                i3 = 0;
                arrayList.add(i3, fg6Var);
                if (!z2) {
                    if (arrayList.size() > 2000) {
                        arrayList.subList(2000, arrayList.size()).clear();
                    }
                    this.e.O(true);
                }
                if (i3 <= 0 && !z2 && (!this.c.canScrollVertically(1) || fg6Var.a < 0)) {
                    this.d.g1(0, bm.M(100.0f));
                    int i7 = fg6Var.a;
                    if (i7 > 0) {
                        this.G = i7;
                    }
                }
                invalidate();
                sd8 sd8Var = (sd8) this;
                op2 op2Var = sd8Var.j0.y1;
                if (op2Var != null) {
                    op2Var.setCount(sd8Var.getUnreadMessagesCount());
                }
                if (!z2 && i2 > 0 && fg6Var.g > j3) {
                    int i8 = 0;
                    while (true) {
                        if (i8 >= this.U.size()) {
                            groupcalldonor = null;
                            break;
                        } else {
                            if (si3.n(((TL_phone.groupCallDonor) this.U.get(i8)).peer_id) == fg6Var.c) {
                                groupcalldonor = (TL_phone.groupCallDonor) this.U.get(i8);
                                break;
                            }
                            i8++;
                        }
                    }
                    if (groupcalldonor == null) {
                        groupcalldonor = new TL_phone.groupCallDonor();
                        groupcalldonor.my = dlc.h(i5).e() == fg6Var.c;
                        groupcalldonor.peer_id = lj7.s1(i5).y1(fg6Var.c);
                        groupcalldonor.stars = j3;
                        for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                            if (((gg6) arrayList2.get(i9)).b == fg6Var.c) {
                                ((gg6) arrayList2.get(i9)).b();
                                groupcalldonor.stars += ((gg6) arrayList2.get(i9)).d;
                            }
                        }
                        this.U.add(groupcalldonor);
                    }
                    long j7 = groupcalldonor.stars;
                    long j8 = fg6Var.g;
                    long j9 = j7 + j8;
                    groupcalldonor.stars = j9;
                    h((int) j9, (int) j8, fg6Var.c);
                }
                s();
                if (z2) {
                    qf6 qf6Var = this.h0;
                    bm.r(qf6Var);
                    bm.g3(qf6Var, 100L);
                }
                pg6 pg6Var = this.Q;
                if (pg6Var != null) {
                    pg6Var.L = arrayList;
                    pg6Var.M = arrayList2;
                    return;
                }
                return;
            }
            if (((fg6) arrayList.get(i4)).a == i2) {
                return;
            } else {
                i4++;
            }
        }
    }

    public final void l() {
        int i;
        f86 f86Var = this.F;
        if (f86Var != null) {
            bm.r(f86Var);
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
            gg6 gg6Var = (gg6) obj;
            ArrayList arrayList2 = gg6Var.f;
            int size2 = arrayList2.size();
            int i3 = 0;
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                fg6 fg6Var = (fg6) obj2;
                long j2 = fg6Var.g;
                if (j2 > 0) {
                    i = currentTime;
                    i3 = Math.max(i3, nm5.b(gg6Var.a, (int) j2, 0) + fg6Var.d);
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
        f86 f86Var2 = new f86(this, (byte) 5);
        this.F = f86Var2;
        bm.g3(f86Var2, j);
    }

    public final int m(final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final long j2) {
        int i;
        boolean z;
        TL_phone.groupCallDonor groupcalldonor;
        int i2 = this.O;
        final int i3 = dlc.h(i2).i();
        final TL_phone.sendGroupCallMessage sendgroupcallmessage = new TL_phone.sendGroupCallMessage();
        sendgroupcallmessage.call = this.P;
        sendgroupcallmessage.message = tL_textWithEntities;
        if (j2 > 0) {
            sendgroupcallmessage.flags |= 1;
            sendgroupcallmessage.allow_paid_stars = j2;
        }
        sendgroupcallmessage.random_id = Utilities.b.nextLong();
        sendgroupcallmessage.flags |= 2;
        sendgroupcallmessage.send_as = lj7.s1(i2).j1(j);
        ConnectionsManager.getInstance(dlc.t0).sendRequest(sendgroupcallmessage, new RequestDelegate() { // from class: rf6
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                boolean z2 = tLObject instanceof TLRPC.Updates;
                hg6 hg6Var = hg6.this;
                int i4 = i3;
                if (!z2) {
                    if (tL_error != null) {
                        bm.f3(new le2(hg6Var, i4, tL_error, j2, j, tL_textWithEntities));
                        return;
                    }
                    return;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                ArrayList z0 = lj7.z0(updates, TL_update.TL_updateMessageID.class);
                int size = z0.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = z0.get(i5);
                    i5++;
                    TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) obj;
                    if (sendgroupcallmessage.random_id == tL_updateMessageID.random_id) {
                        int i6 = tL_updateMessageID.id;
                        ArrayList arrayList = hg6Var.r;
                        int size2 = arrayList.size();
                        int i7 = 0;
                        while (true) {
                            if (i7 < size2) {
                                Object obj2 = arrayList.get(i7);
                                i7++;
                                fg6 fg6Var = (fg6) obj2;
                                if (fg6Var.a == i4) {
                                    fg6Var.a = i6;
                                    break;
                                }
                            }
                        }
                    }
                }
                lj7.s1(hg6Var.O).Z3(updates, false);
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
                groupcalldonor2.peer_id = lj7.s1(i2).y1(j);
                groupcalldonor2.stars = j2;
                this.U.add(groupcalldonor2);
            }
        }
        int currentTime = ConnectionsManager.getInstance(dlc.t0).getCurrentTime();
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
        qf6 qf6Var = this.e0;
        byte b = 0;
        if (e41Var == null || !e41Var.m) {
            s83 s83Var = new s83();
            y31 y31Var = new y31(getContext(), s83Var);
            this.b0 = y31Var;
            y31Var.a.f(R.raw.stars_topup, 32, 32, null);
            this.b0.b.setText(getStarsToastTitle());
            c41 c41Var = new c41(s83Var, getContext(), true, false);
            this.c0 = c41Var;
            c41Var.e(hi6.M0(2131744583, null));
            this.c0.b = new qf6((sd8) this, b);
            x31 x31Var = new x31(getContext(), s83Var);
            this.d0 = x31Var;
            x31Var.b = 5000L;
            x31Var.setColor(cyb.u0(cyb.pj, s83Var));
            this.c0.addView(this.d0, h3f.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
            this.c0.e.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(30.0f), bm.M(8.0f));
            this.b0.setButton(this.c0);
            e41 f = e41.f(this.b, this.b0, -1);
            this.a0 = f;
            f.s = false;
            f.k(true);
            this.a0.w = qf6Var;
        }
        this.S++;
        g(getDefaultPeerId());
        h(getTotalMyStars(), (int) this.S, getDefaultPeerId());
        this.b0.b.setText(getStarsToastTitle());
        this.b0.c.setText(getStarsToastSubtitle());
        this.d0.b = 5000L;
        bm.r(qf6Var);
        bm.g3(qf6Var, 5000L);
        long j = this.S;
        o38 o38Var = ((sd8) this).j0.A1;
        n38 n38Var = o38Var.a;
        n38Var.c(o38Var);
        if (n38Var.s) {
            n38Var.s = false;
            n38Var.a(1.0f, null);
        }
        ArrayList arrayList = n38Var.e;
        while (arrayList.size() > 4) {
            ((db9) arrayList.remove(0)).y(true);
        }
        int[] iArr = n38Var.f;
        db9 db9Var = new db9(iArr[Utilities.c.nextInt(iArr.length)], bm.M(70.0f), bm.M(70.0f));
        db9Var.N(n38Var);
        db9Var.F(true);
        db9Var.G(0);
        db9Var.start();
        arrayList.add(db9Var);
        n38Var.invalidate();
        io ioVar = n38Var.c;
        ioVar.a();
        ioVar.t("+".concat(hi6.E(j, ',')), true, true);
        l38 l38Var = n38Var.d;
        bm.r(l38Var);
        bm.g3(l38Var, 1500L);
        o38Var.getLocationInWindow(o38Var.G);
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - o38Var.E;
        float f2 = o38Var.F;
        if (j2 < 100) {
            o38Var.F = f2 + 0.5f;
        } else {
            o38Var.F = Utilities.i(1.0f - ((j2 - 100) / 200.0f), 1.0f, 0.0f) * f2;
            LaunchActivity.a0((o38Var.getWidth() / 2.0f) + r0[0], (o38Var.getHeight() / 2.0f) + r0[1], Utilities.i(o38Var.F, 0.9f, 0.3f));
            o38Var.F = 0.0f;
            o38Var.E = currentTimeMillis;
        }
        i();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        setAllowTouches(true);
        super.onAttachedToWindow();
        if (this.P != null) {
            qf6 qf6Var = this.W;
            bm.r(qf6Var);
            bm.f3(qf6Var);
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
        int i = rv7.I2;
        int i2 = this.O;
        if (inputGroupCall3 != null) {
            rv7.f(i2).n(this, i);
        }
        this.N = j;
        this.P = inputGroupCall;
        if (inputGroupCall != null) {
            rv7.f(i2).b(this, i);
        }
        if (z) {
            this.e0.run();
            qf6 qf6Var = this.W;
            if (inputGroupCall == null) {
                bm.r(qf6Var);
                return z;
            }
            qf6Var.run();
        }
        return z;
    }

    public final float r() {
        return Math.max(Math.max(0.0f, this.L - r0.getTop()), getListViewContentTop()) + this.c.getY();
    }

    public final void s() {
        eg6 eg6Var;
        gg6 gg6Var;
        ag6 ag6Var;
        fg6 fg6Var;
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
            if ((childAt instanceof ag6) && (fg6Var = (ag6Var = (ag6) childAt).L) != null) {
                int d = d(fg6Var.c);
                fg6 fg6Var2 = ag6Var.L;
                if (d != fg6Var2.h) {
                    fg6Var2.h = d;
                    ag6Var.set(fg6Var2);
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
            fg6 fg6Var3 = (fg6) arrayList3.get(i7);
            int d2 = d(fg6Var3.c);
            if (d2 != fg6Var3.h) {
                fg6Var3.h = d2;
            }
            i7++;
        }
        int i8 = 0;
        while (true) {
            syb sybVar = this.f;
            if (i8 >= sybVar.getChildCount()) {
                break;
            }
            View childAt2 = sybVar.getChildAt(i8);
            if ((childAt2 instanceof eg6) && (gg6Var = (eg6Var = (eg6) childAt2).f) != null) {
                int d3 = d(gg6Var.b);
                gg6 gg6Var2 = eg6Var.f;
                if (d3 != gg6Var2.e) {
                    gg6Var2.e = d3;
                    eg6Var.set(gg6Var2);
                }
            }
            i8++;
        }
        while (true) {
            ArrayList arrayList4 = this.s;
            if (i >= arrayList4.size()) {
                return;
            }
            gg6 gg6Var3 = (gg6) arrayList4.get(i);
            int d4 = d(gg6Var3.b);
            if (d4 != gg6Var3.e) {
                gg6Var3.e = d4;
            }
            i++;
        }
    }

    public void setAllowTouches(boolean z) {
        this.H = z;
    }

    public void setLivePlayer(pg6 pg6Var) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        byte b = 0;
        boolean z = this.Q == null;
        this.Q = pg6Var;
        if (!z || pg6Var == null || (arrayList = pg6Var.L) == null || (arrayList2 = pg6Var.M) == null || arrayList == (arrayList3 = this.r) || arrayList2 == (arrayList4 = this.s) || !arrayList3.isEmpty() || !arrayList4.isEmpty()) {
            return;
        }
        arrayList3.addAll(pg6Var.L);
        arrayList4.addAll(pg6Var.M);
        this.e.O(true);
        ConnectionsManager.getInstance(this.O).getCurrentTime();
        Collections.sort(arrayList4, new tf6(this, b));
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
        syb sybVar = this.f;
        cv cvVar = this.c;
        if (z) {
            ViewPropertyAnimator translationY = cvVar.animate().translationY(this.K ? 0.0f : bm.M(35.0f));
            f73 f73Var = f73.h;
            translationY.setInterpolator(f73Var).setUpdateListener(new sf6(this, (byte) 0)).setDuration(420L).start();
            sybVar.animate().translationY(this.K ? 0.0f : bm.M(35.0f)).alpha(this.K ? 1.0f : 0.0f).setInterpolator(f73Var).setDuration(420L).start();
            return;
        }
        cvVar.setTranslationY(!isEmpty ? 0.0f : bm.M(35.0f));
        sybVar.setTranslationY(this.K ? 0.0f : bm.M(35.0f));
        sybVar.setAlpha(this.K ? 1.0f : 0.0f);
        invalidate();
    }
}
