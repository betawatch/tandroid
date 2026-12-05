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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public abstract class ae6 extends FrameLayout implements nt7 {
    public boolean E;
    public ka6 F;
    public int G;
    public boolean H;
    public long I;
    public final oo3 J;
    public boolean K;
    public float L;
    public float M;
    public long N;
    public final int O;
    public TLRPC.InputGroupCall P;
    public ie6 Q;
    public long R;
    public long S;
    public boolean T;
    public ArrayList U;
    public boolean V;
    public final jd6 W;
    public final View a;
    public u31 a0;
    public final FrameLayout b;
    public o31 b0;
    public final su c;
    public s31 c0;
    public final g96 d;
    public n31 d0;
    public final wb e;
    public final jd6 e0;
    public final bwb f;
    public ValueAnimator f0;
    public boolean g0;
    public final g96 h;
    public final jd6 h0;
    public final ahc n;
    public final ArrayList r;
    public final ArrayList s;
    public final HashMap w;
    public long x;
    public int y;

    public ae6(Context context, ujb ujbVar, jjb jjbVar, View view, FrameLayout frameLayout) {
        super(context);
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = new HashMap();
        this.G = -1;
        final byte b = 1;
        this.H = true;
        this.J = new oo3((byte) 8);
        int i = nic.t0;
        this.O = i;
        this.U = new ArrayList();
        final kb8 kb8Var = (kb8) this;
        this.W = new jd6(kb8Var, b);
        byte b2 = 2;
        this.e0 = new jd6(kb8Var, b2);
        final byte b3 = 0;
        this.g0 = false;
        this.h0 = new jd6(kb8Var, (byte) 3);
        this.a = view;
        this.b = frameLayout;
        view.setAlpha(0.5f);
        su suVar = new su((byte) 24, context, (Object) kb8Var);
        this.c = suVar;
        suVar.setWillNotDraw(false);
        g96 g96Var = new g96(1, true);
        this.d = g96Var;
        suVar.setLayoutManager(g96Var);
        wb wbVar = new wb(kb8Var, suVar, context, i, new yjc() { // from class: hd6
            @Override // yjc
            public final void a(Object obj, Object obj2) {
                byte b4 = b3;
                int i2 = 0;
                kb8 kb8Var2 = kb8Var;
                ArrayList arrayList = (ArrayList) obj;
                switch (b4) {
                    case 0:
                        ArrayList arrayList2 = kb8Var2.r;
                        ie6 ie6Var = kb8Var2.Q;
                        long m = ie6Var == null ? 0L : ie6Var.m();
                        kb8Var2.I = m;
                        while (i2 < arrayList2.size()) {
                            yd6 yd6Var = (yd6) arrayList2.get(i2);
                            if (yd6Var.b || !yd6Var.e || yd6Var.g >= m) {
                                int i3 = sd6.b;
                                rfc L = rfc.L(sd6.class);
                                L.H = yd6Var;
                                arrayList.add(L);
                            }
                            i2++;
                        }
                        break;
                    default:
                        ArrayList arrayList3 = kb8Var2.s;
                        while (i2 < arrayList3.size()) {
                            zd6 zd6Var = (zd6) arrayList3.get(i2);
                            int i4 = wd6.b;
                            rfc L2 = rfc.L(wd6.class);
                            L2.H = zd6Var;
                            arrayList.add(L2);
                            i2++;
                        }
                        break;
                }
            }
        }, new w73(), (byte) 2);
        this.e = wbVar;
        suVar.setAdapter(wbVar);
        wbVar.r = false;
        suVar.setPadding(pl.M(8.0f), pl.M(7.5f), pl.M(8.0f), pl.M(7.5f));
        suVar.setClipToPadding(false);
        addView(suVar, j0f.d(-1, -1.0f, 87, 0.0f, 0.0f, 0.0f, 34.0f));
        suVar.setOnItemClickListener(new vr(kb8Var, jjbVar, ujbVar, b2));
        ld6 ld6Var = new ld6(kb8Var);
        ld6Var.m = false;
        ld6Var.C = false;
        j63 j63Var = j63.h;
        ld6Var.o(j63Var);
        ld6Var.n(280L);
        ld6Var.D = (byte) 14;
        suVar.setItemAnimator(ld6Var);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.msg_arrowright);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setRotation(90.0f);
        imageView.setBackground(lvb.f0(1090519039, 1, -1));
        imageView.setOnClickListener(new ve5(kb8Var, (byte) 19));
        bwb bwbVar = new bwb(context, null, (byte) 8);
        this.f = bwbVar;
        bwbVar.setWillNotDraw(false);
        g96 g96Var2 = new g96(0, false);
        this.h = g96Var2;
        bwbVar.setLayoutManager(g96Var2);
        ahc ahcVar = new ahc(bwbVar, context, i, 0, false, new yjc() { // from class: hd6
            @Override // yjc
            public final void a(Object obj, Object obj2) {
                byte b4 = b;
                int i2 = 0;
                kb8 kb8Var2 = kb8Var;
                ArrayList arrayList = (ArrayList) obj;
                switch (b4) {
                    case 0:
                        ArrayList arrayList2 = kb8Var2.r;
                        ie6 ie6Var = kb8Var2.Q;
                        long m = ie6Var == null ? 0L : ie6Var.m();
                        kb8Var2.I = m;
                        while (i2 < arrayList2.size()) {
                            yd6 yd6Var = (yd6) arrayList2.get(i2);
                            if (yd6Var.b || !yd6Var.e || yd6Var.g >= m) {
                                int i3 = sd6.b;
                                rfc L = rfc.L(sd6.class);
                                L.H = yd6Var;
                                arrayList.add(L);
                            }
                            i2++;
                        }
                        break;
                    default:
                        ArrayList arrayList3 = kb8Var2.s;
                        while (i2 < arrayList3.size()) {
                            zd6 zd6Var = (zd6) arrayList3.get(i2);
                            int i4 = wd6.b;
                            rfc L2 = rfc.L(wd6.class);
                            L2.H = zd6Var;
                            arrayList.add(L2);
                            i2++;
                        }
                        break;
                }
            }
        }, null);
        this.n = ahcVar;
        bwbVar.setAdapter(ahcVar);
        ahcVar.r = false;
        bwbVar.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        bwbVar.setClipToPadding(false);
        addView(bwbVar, j0f.d(-1, 26.0f, 87, 0.0f, 0.0f, 0.0f, 9.66f));
        bwbVar.setOnItemClickListener(new id6(kb8Var));
        md6 md6Var = new md6();
        md6Var.m = false;
        md6Var.C = false;
        md6Var.o(j63Var);
        md6Var.n(350L);
        bwbVar.setItemAnimator(md6Var);
        t(false);
    }

    private long getDefaultPeerId() {
        TLRPC.Peer defaultSendAs = getDefaultSendAs();
        ie6 ie6Var = this.Q;
        if (ie6Var != null && ie6Var.o()) {
            if (this.Q.s == null ? false : !r1.messages_enabled) {
                return this.N;
            }
        }
        return defaultSendAs == null ? nic.h(this.O).e() : uh3.n(defaultSendAs);
    }

    private int getListViewTop() {
        su suVar = this.c;
        int height = suVar.getHeight();
        for (int i = 0; i < suVar.getChildCount(); i++) {
            height = Math.min(suVar.getChildAt(i).getTop(), height);
        }
        return suVar.getHeight() - height;
    }

    private CharSequence getStarsToastSubtitle() {
        return pl.U2(ag6.H(',', "PaidMessageSentSubtitle", Math.max(0, (int) this.S)));
    }

    private String getStarsToastTitle() {
        return ag6.M0(2131744623, null);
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
        h18 h18Var = ((kb8) this).j0.T1;
        g18 g18Var = h18Var.a;
        g18Var.c(h18Var);
        g18Var.b();
        i();
    }

    public final void b(int i) {
        ArrayList arrayList;
        yd6 yd6Var;
        ArrayList arrayList2;
        boolean z = false;
        int i2 = 0;
        while (true) {
            arrayList = this.r;
            if (i2 >= arrayList.size()) {
                i2 = -1;
                yd6Var = null;
                break;
            } else {
                if (((yd6) arrayList.get(i2)).a == i) {
                    yd6Var = (yd6) arrayList.get(i2);
                    break;
                }
                i2++;
            }
        }
        if (yd6Var != null) {
            if (yd6Var.a < 0 && yd6Var.e) {
                long j = yd6Var.g;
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
                if (((zd6) arrayList2.get(i3)).f.contains(yd6Var)) {
                    ((zd6) arrayList2.get(i3)).f.remove(yd6Var);
                    if (((zd6) arrayList2.get(i3)).f.isEmpty()) {
                        arrayList2.remove(i3);
                        z = true;
                    } else {
                        ((zd6) arrayList2.get(i3)).c();
                        l();
                    }
                } else {
                    i3++;
                }
            }
            arrayList.remove(i2);
            this.e.O(true);
            if (z) {
                ConnectionsManager.getInstance(this.O).getCurrentTime();
                Collections.sort(arrayList2, new b23(this, (byte) 29));
                this.n.O(true);
                s();
                t(true);
            }
        }
    }

    public final td6 c(int i) {
        td6 td6Var;
        yd6 yd6Var;
        int i2 = 0;
        while (true) {
            su suVar = this.c;
            if (i2 >= suVar.getChildCount()) {
                return null;
            }
            View childAt = suVar.getChildAt(i2);
            if ((childAt instanceof td6) && (yd6Var = (td6Var = (td6) childAt).L) != null && yd6Var.a == i) {
                return td6Var;
            }
            i2++;
        }
    }

    public final int d(long j) {
        return ((Integer) Map.-EL.getOrDefault(this.w, Long.valueOf(j), 0)).intValue();
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.I2) {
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
                long n = uh3.n(groupCallMessage.from_id);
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
        su suVar = this.c;
        if (view != suVar) {
            return super.drawChild(canvas, view, j);
        }
        if (suVar.getAlpha() <= 0.0f) {
            return true;
        }
        float max = Math.max(0.0f, this.L - suVar.getTop()) + suVar.getY();
        canvas.saveLayerAlpha(suVar.getX(), suVar.getY(), suVar.getX() + suVar.getWidth(), suVar.getY() + suVar.getHeight(), rt7.d4, 31);
        canvas.save();
        canvas.translate(0.0f, Math.min((suVar.getY() + suVar.getHeight()) - max, getListViewTop()) * (1.0f - suVar.getAlpha()));
        canvas.clipRect(0.0f, max, getWidth(), getHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        RectF rectF = pl.P;
        rectF.set(0.0f, max, getWidth(), pl.M(12.0f) + max);
        oo3 oo3Var = this.J;
        oo3Var.r(canvas, rectF, 1, 1.0f);
        rectF.set(0.0f, (suVar.getY() + suVar.getHeight()) - pl.M(12.0f), getWidth(), suVar.getHeight() + suVar.getBottom());
        oo3Var.r(canvas, rectF, 3, 1.0f);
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
            return j == nic.h(i).e();
        }
        ie6 ie6Var = this.Q;
        if (ie6Var == null || (inputGroupCall = this.P) == null || inputGroupCall.id != ie6Var.j() || (groupCall = this.Q.s) == null || !groupCall.creator) {
            return ne2.w(14, kh7.s1(i).M0(Long.valueOf(-this.N)));
        }
        return true;
    }

    public final Integer f(Long l) {
        this.e0.run();
        this.S = l.longValue();
        u31 I = new c41(this.b, new w73()).I(R.raw.stars_topup, getStarsToastTitle(), getStarsToastSubtitle());
        boolean z = false;
        I.s = false;
        I.k(true);
        this.S = 0L;
        this.T = true;
        int n = n(new TLRPC.TL_textWithEntities(), l.longValue());
        ie6 ie6Var = this.Q;
        long m = ie6Var != null ? ie6Var.m() : 0L;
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
        su suVar = this.c;
        int height = suVar.getHeight();
        for (int i = 0; i < suVar.getChildCount(); i++) {
            height = Math.min(suVar.getChildAt(i).getTop(), height);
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
        ie6 ie6Var = this.Q;
        long m = ie6Var == null ? 0L : ie6Var.m();
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i >= arrayList.size()) {
                return i2;
            }
            yd6 yd6Var = (yd6) arrayList.get(i);
            int i3 = yd6Var.a;
            if (i3 >= 0 && i3 > this.G && (yd6Var.b || !yd6Var.e || yd6Var.g >= m)) {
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
        long e = nic.h(this.O).e();
        TLRPC.Peer defaultSendAs = getDefaultSendAs();
        if (defaultSendAs != null) {
            e = uh3.n(defaultSendAs);
        }
        v73 v73Var = new v73((byte) 1);
        k7b k7bVar = new k7b(getContext(), this.O, this.N, null, null, arrayList, !z, true, e, v73Var);
        kb8 kb8Var = (kb8) this;
        k7bVar.F1 = kb8Var;
        k7bVar.H1 = new id6(kb8Var);
        k7bVar.show();
    }

    public final void k(int i, int i2, boolean z, long j, TLRPC.TL_textWithEntities tL_textWithEntities, long j2, boolean z2) {
        long j3;
        int i3;
        TL_phone.groupCallDonor groupcalldonor;
        zd6 zd6Var;
        boolean z3;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i4 >= arrayList.size()) {
                int i5 = this.O;
                int currentTime = ConnectionsManager.getInstance(i5).getCurrentTime();
                yd6 yd6Var = new yd6();
                yd6Var.d = i;
                yd6Var.b = z;
                yd6Var.c = j;
                yd6Var.f = tL_textWithEntities;
                yd6Var.g = j2;
                yd6Var.a = i2;
                yd6Var.e = TextUtils.isEmpty(tL_textWithEntities.text);
                int b = hk5.b(i5, (int) yd6Var.g, 0);
                long j4 = yd6Var.g;
                long j5 = 0;
                ArrayList arrayList2 = this.s;
                if (j4 <= 0 || b <= 0 || currentTime - yd6Var.d > b) {
                    j3 = 0;
                } else {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= arrayList2.size()) {
                            j3 = j5;
                            zd6Var = null;
                            break;
                        }
                        j3 = j5;
                        if (((zd6) arrayList2.get(i6)).b == j) {
                            zd6Var = (zd6) arrayList2.get(i6);
                            break;
                        } else {
                            i6++;
                            j5 = j3;
                        }
                    }
                    if (zd6Var == null) {
                        zd6Var = new zd6();
                        ArrayList arrayList3 = new ArrayList();
                        zd6Var.f = arrayList3;
                        zd6Var.a = i5;
                        zd6Var.b = j;
                        arrayList3.add(yd6Var);
                        arrayList2.add(0, zd6Var);
                        z3 = true;
                    } else {
                        zd6Var.f.add(yd6Var);
                        this.f.l1();
                        z3 = false;
                    }
                    zd6Var.c();
                    t(true);
                    l();
                    Collections.sort(arrayList2, new b23(this, (byte) 29));
                    if (!z2) {
                        this.n.O(true);
                    }
                    if (z3) {
                        this.h.m0(0);
                    }
                }
                if (!z2 && yd6Var.e) {
                    long j6 = yd6Var.g;
                    if (j6 > j3) {
                        this.R += j6;
                        i();
                    }
                }
                if (yd6Var.a >= 0) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (yd6Var.a < ((yd6) arrayList.get(size)).a) {
                            i3 = size + 1;
                            break;
                        }
                    }
                }
                i3 = 0;
                arrayList.add(i3, yd6Var);
                if (!z2) {
                    if (arrayList.size() > 2000) {
                        arrayList.subList(2000, arrayList.size()).clear();
                    }
                    this.e.O(true);
                }
                if (i3 <= 0 && !z2 && (!this.c.canScrollVertically(1) || yd6Var.a < 0)) {
                    this.d.g1(0, pl.M(100.0f));
                    int i7 = yd6Var.a;
                    if (i7 > 0) {
                        this.G = i7;
                    }
                }
                invalidate();
                kb8 kb8Var = (kb8) this;
                to2 to2Var = kb8Var.j0.R1;
                if (to2Var != null) {
                    to2Var.setCount(kb8Var.getUnreadMessagesCount());
                }
                if (!z2 && i2 > 0 && yd6Var.g > j3) {
                    int i8 = 0;
                    while (true) {
                        if (i8 >= this.U.size()) {
                            groupcalldonor = null;
                            break;
                        } else {
                            if (uh3.n(((TL_phone.groupCallDonor) this.U.get(i8)).peer_id) == yd6Var.c) {
                                groupcalldonor = (TL_phone.groupCallDonor) this.U.get(i8);
                                break;
                            }
                            i8++;
                        }
                    }
                    if (groupcalldonor == null) {
                        groupcalldonor = new TL_phone.groupCallDonor();
                        groupcalldonor.my = nic.h(i5).e() == yd6Var.c;
                        groupcalldonor.peer_id = kh7.s1(i5).y1(yd6Var.c);
                        groupcalldonor.stars = j3;
                        for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                            if (((zd6) arrayList2.get(i9)).b == yd6Var.c) {
                                ((zd6) arrayList2.get(i9)).b();
                                groupcalldonor.stars += ((zd6) arrayList2.get(i9)).d;
                            }
                        }
                        this.U.add(groupcalldonor);
                    }
                    long j7 = groupcalldonor.stars;
                    long j8 = yd6Var.g;
                    long j9 = j7 + j8;
                    groupcalldonor.stars = j9;
                    h((int) j9, (int) j8, yd6Var.c);
                }
                s();
                if (z2) {
                    jd6 jd6Var = this.h0;
                    pl.r(jd6Var);
                    pl.f3(jd6Var, 100L);
                }
                ie6 ie6Var = this.Q;
                if (ie6Var != null) {
                    ie6Var.L = arrayList;
                    ie6Var.M = arrayList2;
                    return;
                }
                return;
            }
            if (((yd6) arrayList.get(i4)).a == i2) {
                return;
            } else {
                i4++;
            }
        }
    }

    public final void l() {
        int i;
        ka6 ka6Var = this.F;
        if (ka6Var != null) {
            pl.r(ka6Var);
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
            zd6 zd6Var = (zd6) obj;
            ArrayList arrayList2 = zd6Var.f;
            int size2 = arrayList2.size();
            int i3 = 0;
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                yd6 yd6Var = (yd6) obj2;
                long j2 = yd6Var.g;
                if (j2 > 0) {
                    i = currentTime;
                    i3 = Math.max(i3, hk5.b(zd6Var.a, (int) j2, 0) + yd6Var.d);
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
        ka6 ka6Var2 = new ka6(this, (byte) 3);
        this.F = ka6Var2;
        pl.f3(ka6Var2, j);
    }

    public final int m(final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final long j2) {
        int i;
        boolean z;
        TL_phone.groupCallDonor groupcalldonor;
        int i2 = this.O;
        final int i3 = nic.h(i2).i();
        final TL_phone.sendGroupCallMessage sendgroupcallmessage = new TL_phone.sendGroupCallMessage();
        sendgroupcallmessage.call = this.P;
        sendgroupcallmessage.message = tL_textWithEntities;
        if (j2 > 0) {
            sendgroupcallmessage.flags |= 1;
            sendgroupcallmessage.allow_paid_stars = j2;
        }
        sendgroupcallmessage.random_id = Utilities.b.nextLong();
        sendgroupcallmessage.flags |= 2;
        sendgroupcallmessage.send_as = kh7.s1(i2).j1(j);
        ConnectionsManager.getInstance(nic.t0).sendRequest(sendgroupcallmessage, new RequestDelegate() { // from class: kd6
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                boolean z2 = tLObject instanceof TLRPC.Updates;
                ae6 ae6Var = ae6.this;
                int i4 = i3;
                if (!z2) {
                    if (tL_error != null) {
                        pl.e3(new xd2(ae6Var, i4, tL_error, j2, j, tL_textWithEntities));
                        return;
                    }
                    return;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                ArrayList z0 = kh7.z0(updates, TL_update.TL_updateMessageID.class);
                int size = z0.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = z0.get(i5);
                    i5++;
                    TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) obj;
                    if (sendgroupcallmessage.random_id == tL_updateMessageID.random_id) {
                        int i6 = tL_updateMessageID.id;
                        ArrayList arrayList = ae6Var.r;
                        int size2 = arrayList.size();
                        int i7 = 0;
                        while (true) {
                            if (i7 < size2) {
                                Object obj2 = arrayList.get(i7);
                                i7++;
                                yd6 yd6Var = (yd6) obj2;
                                if (yd6Var.a == i4) {
                                    yd6Var.a = i6;
                                    break;
                                }
                            }
                        }
                    }
                }
                kh7.s1(ae6Var.O).Z3(updates, false);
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
                groupcalldonor2.peer_id = kh7.s1(i2).y1(j);
                groupcalldonor2.stars = j2;
                this.U.add(groupcalldonor2);
            }
        }
        int currentTime = ConnectionsManager.getInstance(nic.t0).getCurrentTime();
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
        u31 u31Var = this.a0;
        jd6 jd6Var = this.e0;
        byte b = 0;
        if (u31Var == null || !u31Var.m) {
            w73 w73Var = new w73();
            o31 o31Var = new o31(getContext(), w73Var);
            this.b0 = o31Var;
            o31Var.a.f(R.raw.stars_topup, 32, 32, null);
            this.b0.b.setText(getStarsToastTitle());
            s31 s31Var = new s31(w73Var, getContext(), true, false);
            this.c0 = s31Var;
            s31Var.e(ag6.M0(2131744621, null));
            this.c0.b = new jd6((kb8) this, b);
            n31 n31Var = new n31(getContext(), w73Var);
            this.d0 = n31Var;
            n31Var.b = 5000L;
            n31Var.setColor(lvb.v0(lvb.xj, w73Var));
            this.c0.addView(this.d0, j0f.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
            this.c0.e.setPadding(pl.M(12.0f), pl.M(8.0f), pl.M(30.0f), pl.M(8.0f));
            this.b0.setButton(this.c0);
            u31 f = u31.f(this.b, this.b0, -1);
            this.a0 = f;
            f.s = false;
            f.k(true);
            this.a0.w = jd6Var;
        }
        this.S++;
        g(getDefaultPeerId());
        h(getTotalMyStars(), (int) this.S, getDefaultPeerId());
        this.b0.b.setText(getStarsToastTitle());
        this.b0.c.setText(getStarsToastSubtitle());
        this.d0.b = 5000L;
        pl.r(jd6Var);
        pl.f3(jd6Var, 5000L);
        long j = this.S;
        h18 h18Var = ((kb8) this).j0.T1;
        g18 g18Var = h18Var.a;
        g18Var.c(h18Var);
        if (g18Var.s) {
            g18Var.s = false;
            g18Var.a(1.0f, null);
        }
        ArrayList arrayList = g18Var.e;
        while (arrayList.size() > 4) {
            ((u89) arrayList.remove(0)).y(true);
        }
        int[] iArr = g18Var.f;
        u89 u89Var = new u89(iArr[Utilities.c.nextInt(iArr.length)], pl.M(70.0f), pl.M(70.0f));
        u89Var.N(g18Var);
        u89Var.F(true);
        u89Var.G(0);
        u89Var.start();
        arrayList.add(u89Var);
        g18Var.invalidate();
        un unVar = g18Var.c;
        unVar.a();
        unVar.t("+".concat(ag6.E(j, ',')), true, true);
        e18 e18Var = g18Var.d;
        pl.r(e18Var);
        pl.f3(e18Var, 1500L);
        h18Var.getLocationInWindow(h18Var.G);
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - h18Var.E;
        float f2 = h18Var.F;
        if (j2 < 100) {
            h18Var.F = f2 + 0.5f;
        } else {
            h18Var.F = Utilities.i(1.0f - ((j2 - 100) / 200.0f), 1.0f, 0.0f) * f2;
            LaunchActivity.a0((h18Var.getWidth() / 2.0f) + r0[0], (h18Var.getHeight() / 2.0f) + r0[1], Utilities.i(h18Var.F, 0.9f, 0.3f));
            h18Var.F = 0.0f;
            h18Var.E = currentTimeMillis;
        }
        i();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        setAllowTouches(true);
        super.onAttachedToWindow();
        if (this.P != null) {
            jd6 jd6Var = this.W;
            pl.r(jd6Var);
            pl.e3(jd6Var);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.P != null) {
            pl.r(this.W);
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
        int i = rt7.I2;
        int i2 = this.O;
        if (inputGroupCall3 != null) {
            rt7.f(i2).n(this, i);
        }
        this.N = j;
        this.P = inputGroupCall;
        if (inputGroupCall != null) {
            rt7.f(i2).b(this, i);
        }
        if (z) {
            this.e0.run();
            jd6 jd6Var = this.W;
            if (inputGroupCall == null) {
                pl.r(jd6Var);
                return z;
            }
            jd6Var.run();
        }
        return z;
    }

    public final float r() {
        return Math.max(Math.max(0.0f, this.L - r0.getTop()), getListViewContentTop()) + this.c.getY();
    }

    public final void s() {
        xd6 xd6Var;
        zd6 zd6Var;
        td6 td6Var;
        yd6 yd6Var;
        HashMap hashMap = this.w;
        hashMap.clear();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.U;
        if (arrayList2 != null) {
            arrayList.addAll(arrayList2);
        }
        Collections.sort(arrayList, new b23((byte) 28));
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
                hashMap.put(Long.valueOf(uh3.n(groupcalldonor.peer_id)), Integer.valueOf(i3));
            }
        }
        int i6 = 0;
        while (true) {
            su suVar = this.c;
            if (i6 >= suVar.getChildCount()) {
                break;
            }
            View childAt = suVar.getChildAt(i6);
            if ((childAt instanceof td6) && (yd6Var = (td6Var = (td6) childAt).L) != null) {
                int d = d(yd6Var.c);
                yd6 yd6Var2 = td6Var.L;
                if (d != yd6Var2.h) {
                    yd6Var2.h = d;
                    td6Var.set(yd6Var2);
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
            yd6 yd6Var3 = (yd6) arrayList3.get(i7);
            int d2 = d(yd6Var3.c);
            if (d2 != yd6Var3.h) {
                yd6Var3.h = d2;
            }
            i7++;
        }
        int i8 = 0;
        while (true) {
            bwb bwbVar = this.f;
            if (i8 >= bwbVar.getChildCount()) {
                break;
            }
            View childAt2 = bwbVar.getChildAt(i8);
            if ((childAt2 instanceof xd6) && (zd6Var = (xd6Var = (xd6) childAt2).f) != null) {
                int d3 = d(zd6Var.b);
                zd6 zd6Var2 = xd6Var.f;
                if (d3 != zd6Var2.e) {
                    zd6Var2.e = d3;
                    xd6Var.set(zd6Var2);
                }
            }
            i8++;
        }
        while (true) {
            ArrayList arrayList4 = this.s;
            if (i >= arrayList4.size()) {
                return;
            }
            zd6 zd6Var3 = (zd6) arrayList4.get(i);
            int d4 = d(zd6Var3.b);
            if (d4 != zd6Var3.e) {
                zd6Var3.e = d4;
            }
            i++;
        }
    }

    public void setAllowTouches(boolean z) {
        this.H = z;
    }

    public void setLivePlayer(ie6 ie6Var) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        boolean z = this.Q == null;
        this.Q = ie6Var;
        if (!z || ie6Var == null || (arrayList = ie6Var.L) == null || (arrayList2 = ie6Var.M) == null || arrayList == (arrayList3 = this.r) || arrayList2 == (arrayList4 = this.s) || !arrayList3.isEmpty() || !arrayList4.isEmpty()) {
            return;
        }
        arrayList3.addAll(ie6Var.L);
        arrayList4.addAll(ie6Var.M);
        this.e.O(true);
        ConnectionsManager.getInstance(this.O).getCurrentTime();
        Collections.sort(arrayList4, new b23(this, (byte) 29));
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
        bwb bwbVar = this.f;
        su suVar = this.c;
        if (z) {
            ViewPropertyAnimator translationY = suVar.animate().translationY(this.K ? 0.0f : pl.M(35.0f));
            j63 j63Var = j63.h;
            translationY.setInterpolator(j63Var).setUpdateListener(new zb4((Object) this, (byte) 28)).setDuration(420L).start();
            bwbVar.animate().translationY(this.K ? 0.0f : pl.M(35.0f)).alpha(this.K ? 1.0f : 0.0f).setInterpolator(j63Var).setDuration(420L).start();
            return;
        }
        suVar.setTranslationY(!isEmpty ? 0.0f : pl.M(35.0f));
        bwbVar.setTranslationY(this.K ? 0.0f : pl.M(35.0f));
        bwbVar.setAlpha(this.K ? 1.0f : 0.0f);
        invalidate();
    }
}
