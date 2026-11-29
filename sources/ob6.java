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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public abstract class ob6 extends FrameLayout implements kp7 {
    public boolean E;
    public z76 F;
    public int G;
    public boolean H;
    public long I;
    public final wn3 J;
    public boolean K;
    public float L;
    public float M;
    public long N;
    public final int O;
    public TLRPC.InputGroupCall P;
    public wb6 Q;
    public long R;
    public long S;
    public boolean T;
    public ArrayList U;
    public boolean V;
    public final ya6 W;
    public final View a;
    public v31 a0;
    public final FrameLayout b;
    public p31 b0;
    public final fv c;
    public t31 c0;
    public final v66 d;
    public o31 d0;
    public final wb e;
    public final ya6 e0;
    public final srb f;
    public ValueAnimator f0;
    public boolean g0;
    public final v66 h;
    public final ya6 h0;
    public final ncc n;
    public final ArrayList r;
    public final ArrayList s;
    public final HashMap w;
    public long x;
    public int y;

    public ob6(Context context, lfb lfbVar, afb afbVar, View view, FrameLayout frameLayout) {
        super(context);
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = new HashMap();
        this.G = -1;
        final byte b = 1;
        this.H = true;
        this.J = new wn3((byte) 8);
        int i = aec.t0;
        this.O = i;
        this.U = new ArrayList();
        final k78 k78Var = (k78) this;
        this.W = new ya6(k78Var, b);
        byte b2 = 2;
        this.e0 = new ya6(k78Var, b2);
        final byte b3 = 0;
        this.g0 = false;
        this.h0 = new ya6(k78Var, (byte) 3);
        this.a = view;
        this.b = frameLayout;
        view.setAlpha(0.5f);
        fv fvVar = new fv((byte) 24, context, (Object) k78Var);
        this.c = fvVar;
        fvVar.setWillNotDraw(false);
        v66 v66Var = new v66(1, true);
        this.d = v66Var;
        fvVar.setLayoutManager(v66Var);
        wb wbVar = new wb(k78Var, fvVar, context, i, new kfc() { // from class: wa6
            @Override // kfc
            public final void a(Object obj, Object obj2) {
                byte b4 = b3;
                int i2 = 0;
                k78 k78Var2 = k78Var;
                ArrayList arrayList = (ArrayList) obj;
                switch (b4) {
                    case 0:
                        ArrayList arrayList2 = k78Var2.r;
                        wb6 wb6Var = k78Var2.Q;
                        long m = wb6Var == null ? 0L : wb6Var.m();
                        k78Var2.I = m;
                        while (i2 < arrayList2.size()) {
                            mb6 mb6Var = (mb6) arrayList2.get(i2);
                            if (mb6Var.b || !mb6Var.e || mb6Var.g >= m) {
                                int i3 = gb6.b;
                                ebc K = ebc.K(gb6.class);
                                K.H = mb6Var;
                                arrayList.add(K);
                            }
                            i2++;
                        }
                        break;
                    default:
                        ArrayList arrayList3 = k78Var2.s;
                        while (i2 < arrayList3.size()) {
                            nb6 nb6Var = (nb6) arrayList3.get(i2);
                            int i4 = kb6.b;
                            ebc K2 = ebc.K(kb6.class);
                            K2.H = nb6Var;
                            arrayList.add(K2);
                            i2++;
                        }
                        break;
                }
            }
        }, new f73(), (byte) 2);
        this.e = wbVar;
        fvVar.setAdapter(wbVar);
        wbVar.r = false;
        fvVar.setPadding(hm.L(8.0f), hm.L(7.5f), hm.L(8.0f), hm.L(7.5f));
        fvVar.setClipToPadding(false);
        addView(fvVar, dve.d(-1, -1.0f, 87, 0.0f, 0.0f, 0.0f, 34.0f));
        fvVar.setOnItemClickListener(new is(k78Var, afbVar, lfbVar, b2));
        ab6 ab6Var = new ab6(k78Var);
        ab6Var.m = false;
        ab6Var.C = false;
        r53 r53Var = r53.h;
        ab6Var.o(r53Var);
        ab6Var.n(280L);
        ab6Var.D = (byte) 14;
        fvVar.setItemAnimator(ab6Var);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.msg_arrowright);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setRotation(90.0f);
        imageView.setBackground(brb.f0(1090519039, 1, -1));
        imageView.setOnClickListener(new fc5(k78Var, (byte) 20));
        srb srbVar = new srb(context, null, (byte) 8);
        this.f = srbVar;
        srbVar.setWillNotDraw(false);
        v66 v66Var2 = new v66(0, false);
        this.h = v66Var2;
        srbVar.setLayoutManager(v66Var2);
        ncc nccVar = new ncc(srbVar, context, i, 0, false, new kfc() { // from class: wa6
            @Override // kfc
            public final void a(Object obj, Object obj2) {
                byte b4 = b;
                int i2 = 0;
                k78 k78Var2 = k78Var;
                ArrayList arrayList = (ArrayList) obj;
                switch (b4) {
                    case 0:
                        ArrayList arrayList2 = k78Var2.r;
                        wb6 wb6Var = k78Var2.Q;
                        long m = wb6Var == null ? 0L : wb6Var.m();
                        k78Var2.I = m;
                        while (i2 < arrayList2.size()) {
                            mb6 mb6Var = (mb6) arrayList2.get(i2);
                            if (mb6Var.b || !mb6Var.e || mb6Var.g >= m) {
                                int i3 = gb6.b;
                                ebc K = ebc.K(gb6.class);
                                K.H = mb6Var;
                                arrayList.add(K);
                            }
                            i2++;
                        }
                        break;
                    default:
                        ArrayList arrayList3 = k78Var2.s;
                        while (i2 < arrayList3.size()) {
                            nb6 nb6Var = (nb6) arrayList3.get(i2);
                            int i4 = kb6.b;
                            ebc K2 = ebc.K(kb6.class);
                            K2.H = nb6Var;
                            arrayList.add(K2);
                            i2++;
                        }
                        break;
                }
            }
        }, null);
        this.n = nccVar;
        srbVar.setAdapter(nccVar);
        nccVar.r = false;
        srbVar.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
        srbVar.setClipToPadding(false);
        addView(srbVar, dve.d(-1, 26.0f, 87, 0.0f, 0.0f, 0.0f, 9.66f));
        srbVar.setOnItemClickListener(new xa6(k78Var));
        bb6 bb6Var = new bb6();
        bb6Var.m = false;
        bb6Var.C = false;
        bb6Var.o(r53Var);
        bb6Var.n(350L);
        srbVar.setItemAnimator(bb6Var);
        t(false);
    }

    private long getDefaultPeerId() {
        TLRPC.Peer defaultSendAs = getDefaultSendAs();
        wb6 wb6Var = this.Q;
        if (wb6Var != null && wb6Var.o()) {
            if (this.Q.s == null ? false : !r1.messages_enabled) {
                return this.N;
            }
        }
        return defaultSendAs == null ? aec.h(this.O).e() : fh3.n(defaultSendAs);
    }

    private int getListViewTop() {
        fv fvVar = this.c;
        int height = fvVar.getHeight();
        for (int i = 0; i < fvVar.getChildCount(); i++) {
            height = Math.min(fvVar.getChildAt(i).getTop(), height);
        }
        return fvVar.getHeight() - height;
    }

    private CharSequence getStarsToastSubtitle() {
        return hm.S2(nd6.H(',', "PaidMessageSentSubtitle", Math.max(0, (int) this.S)));
    }

    private String getStarsToastTitle() {
        return nd6.M0(2131744650, null);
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
        jx7 jx7Var = ((k78) this).j0.P1;
        ix7 ix7Var = jx7Var.a;
        ix7Var.c(jx7Var);
        ix7Var.b();
        i();
    }

    public final void b(int i) {
        ArrayList arrayList;
        mb6 mb6Var;
        ArrayList arrayList2;
        boolean z = false;
        int i2 = 0;
        while (true) {
            arrayList = this.r;
            if (i2 >= arrayList.size()) {
                i2 = -1;
                mb6Var = null;
                break;
            } else {
                if (((mb6) arrayList.get(i2)).a == i) {
                    mb6Var = (mb6) arrayList.get(i2);
                    break;
                }
                i2++;
            }
        }
        if (mb6Var != null) {
            if (mb6Var.a < 0 && mb6Var.e) {
                long j = mb6Var.g;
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
                if (((nb6) arrayList2.get(i3)).f.contains(mb6Var)) {
                    ((nb6) arrayList2.get(i3)).f.remove(mb6Var);
                    if (((nb6) arrayList2.get(i3)).f.isEmpty()) {
                        arrayList2.remove(i3);
                        z = true;
                    } else {
                        ((nb6) arrayList2.get(i3)).c();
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
                Collections.sort(arrayList2, new k13(this, (byte) 29));
                this.n.O(true);
                s();
                t(true);
            }
        }
    }

    public final hb6 c(int i) {
        hb6 hb6Var;
        mb6 mb6Var;
        int i2 = 0;
        while (true) {
            fv fvVar = this.c;
            if (i2 >= fvVar.getChildCount()) {
                return null;
            }
            View childAt = fvVar.getChildAt(i2);
            if ((childAt instanceof hb6) && (mb6Var = (hb6Var = (hb6) childAt).L) != null && mb6Var.a == i) {
                return hb6Var;
            }
            i2++;
        }
    }

    public final int d(long j) {
        return ((Integer) Map.-EL.getOrDefault(this.w, Long.valueOf(j), 0)).intValue();
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.G2) {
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
                long n = fh3.n(groupCallMessage.from_id);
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
        fv fvVar = this.c;
        if (view != fvVar) {
            return super.drawChild(canvas, view, j);
        }
        if (fvVar.getAlpha() <= 0.0f) {
            return true;
        }
        float max = Math.max(0.0f, this.L - fvVar.getTop()) + fvVar.getY();
        canvas.saveLayerAlpha(fvVar.getX(), fvVar.getY(), fvVar.getX() + fvVar.getWidth(), fvVar.getY() + fvVar.getHeight(), op7.d4, 31);
        canvas.save();
        canvas.translate(0.0f, Math.min((fvVar.getY() + fvVar.getHeight()) - max, getListViewTop()) * (1.0f - fvVar.getAlpha()));
        canvas.clipRect(0.0f, max, getWidth(), getHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        RectF rectF = hm.P;
        rectF.set(0.0f, max, getWidth(), hm.L(12.0f) + max);
        wn3 wn3Var = this.J;
        wn3Var.r(canvas, rectF, 1, 1.0f);
        rectF.set(0.0f, (fvVar.getY() + fvVar.getHeight()) - hm.L(12.0f), getWidth(), fvVar.getHeight() + fvVar.getBottom());
        wn3Var.r(canvas, rectF, 3, 1.0f);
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
            return j == aec.h(i).e();
        }
        wb6 wb6Var = this.Q;
        if (wb6Var == null || (inputGroupCall = this.P) == null || inputGroupCall.id != wb6Var.j() || (groupCall = this.Q.s) == null || !groupCall.creator) {
            return de2.w(14, ye7.t1(i).N0(Long.valueOf(-this.N)));
        }
        return true;
    }

    public final Integer f(Long l) {
        this.e0.run();
        this.S = l.longValue();
        v31 I = new d41(this.b, new f73()).I(R.raw.stars_topup, getStarsToastTitle(), getStarsToastSubtitle());
        boolean z = false;
        I.s = false;
        I.k(true);
        this.S = 0L;
        this.T = true;
        int n = n(new TLRPC.TL_textWithEntities(), l.longValue());
        wb6 wb6Var = this.Q;
        long m = wb6Var != null ? wb6Var.m() : 0L;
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
        fv fvVar = this.c;
        int height = fvVar.getHeight();
        for (int i = 0; i < fvVar.getChildCount(); i++) {
            height = Math.min(fvVar.getChildAt(i).getTop(), height);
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
        wb6 wb6Var = this.Q;
        long m = wb6Var == null ? 0L : wb6Var.m();
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i >= arrayList.size()) {
                return i2;
            }
            mb6 mb6Var = (mb6) arrayList.get(i);
            int i3 = mb6Var.a;
            if (i3 >= 0 && i3 > this.G && (mb6Var.b || !mb6Var.e || mb6Var.g >= m)) {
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
        long e = aec.h(this.O).e();
        TLRPC.Peer defaultSendAs = getDefaultSendAs();
        if (defaultSendAs != null) {
            e = fh3.n(defaultSendAs);
        }
        e73 e73Var = new e73((byte) 1);
        y2b y2bVar = new y2b(getContext(), this.O, this.N, null, null, arrayList, !z, true, e, e73Var);
        k78 k78Var = (k78) this;
        y2bVar.J1 = k78Var;
        y2bVar.L1 = new xa6(k78Var);
        y2bVar.show();
    }

    public final void k(int i, int i2, boolean z, long j, TLRPC.TL_textWithEntities tL_textWithEntities, long j2, boolean z2) {
        long j3;
        int i3;
        TL_phone.groupCallDonor groupcalldonor;
        nb6 nb6Var;
        boolean z3;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i4 >= arrayList.size()) {
                int i5 = this.O;
                int currentTime = ConnectionsManager.getInstance(i5).getCurrentTime();
                mb6 mb6Var = new mb6();
                mb6Var.d = i;
                mb6Var.b = z;
                mb6Var.c = j;
                mb6Var.f = tL_textWithEntities;
                mb6Var.g = j2;
                mb6Var.a = i2;
                mb6Var.e = TextUtils.isEmpty(tL_textWithEntities.text);
                int b = xh5.b(i5, (int) mb6Var.g, 0);
                long j4 = mb6Var.g;
                long j5 = 0;
                ArrayList arrayList2 = this.s;
                if (j4 <= 0 || b <= 0 || currentTime - mb6Var.d > b) {
                    j3 = 0;
                } else {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= arrayList2.size()) {
                            j3 = j5;
                            nb6Var = null;
                            break;
                        }
                        j3 = j5;
                        if (((nb6) arrayList2.get(i6)).b == j) {
                            nb6Var = (nb6) arrayList2.get(i6);
                            break;
                        } else {
                            i6++;
                            j5 = j3;
                        }
                    }
                    if (nb6Var == null) {
                        nb6Var = new nb6();
                        ArrayList arrayList3 = new ArrayList();
                        nb6Var.f = arrayList3;
                        nb6Var.a = i5;
                        nb6Var.b = j;
                        arrayList3.add(mb6Var);
                        arrayList2.add(0, nb6Var);
                        z3 = true;
                    } else {
                        nb6Var.f.add(mb6Var);
                        this.f.j1();
                        z3 = false;
                    }
                    nb6Var.c();
                    t(true);
                    l();
                    Collections.sort(arrayList2, new k13(this, (byte) 29));
                    if (!z2) {
                        this.n.O(true);
                    }
                    if (z3) {
                        this.h.m0(0);
                    }
                }
                if (!z2 && mb6Var.e) {
                    long j6 = mb6Var.g;
                    if (j6 > j3) {
                        this.R += j6;
                        i();
                    }
                }
                if (mb6Var.a >= 0) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (mb6Var.a < ((mb6) arrayList.get(size)).a) {
                            i3 = size + 1;
                            break;
                        }
                    }
                }
                i3 = 0;
                arrayList.add(i3, mb6Var);
                if (!z2) {
                    if (arrayList.size() > 2000) {
                        arrayList.subList(2000, arrayList.size()).clear();
                    }
                    this.e.O(true);
                }
                if (i3 <= 0 && !z2 && (!this.c.canScrollVertically(1) || mb6Var.a < 0)) {
                    this.d.g1(0, hm.L(100.0f));
                    int i7 = mb6Var.a;
                    if (i7 > 0) {
                        this.G = i7;
                    }
                }
                invalidate();
                k78 k78Var = (k78) this;
                jo2 jo2Var = k78Var.j0.N1;
                if (jo2Var != null) {
                    jo2Var.setCount(k78Var.getUnreadMessagesCount());
                }
                if (!z2 && i2 > 0 && mb6Var.g > j3) {
                    int i8 = 0;
                    while (true) {
                        if (i8 >= this.U.size()) {
                            groupcalldonor = null;
                            break;
                        } else {
                            if (fh3.n(((TL_phone.groupCallDonor) this.U.get(i8)).peer_id) == mb6Var.c) {
                                groupcalldonor = (TL_phone.groupCallDonor) this.U.get(i8);
                                break;
                            }
                            i8++;
                        }
                    }
                    if (groupcalldonor == null) {
                        groupcalldonor = new TL_phone.groupCallDonor();
                        groupcalldonor.my = aec.h(i5).e() == mb6Var.c;
                        groupcalldonor.peer_id = ye7.t1(i5).z1(mb6Var.c);
                        groupcalldonor.stars = j3;
                        for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                            if (((nb6) arrayList2.get(i9)).b == mb6Var.c) {
                                ((nb6) arrayList2.get(i9)).b();
                                groupcalldonor.stars += ((nb6) arrayList2.get(i9)).d;
                            }
                        }
                        this.U.add(groupcalldonor);
                    }
                    long j7 = groupcalldonor.stars;
                    long j8 = mb6Var.g;
                    long j9 = j7 + j8;
                    groupcalldonor.stars = j9;
                    h((int) j9, (int) j8, mb6Var.c);
                }
                s();
                if (z2) {
                    ya6 ya6Var = this.h0;
                    hm.r(ya6Var);
                    hm.d3(ya6Var, 100L);
                }
                wb6 wb6Var = this.Q;
                if (wb6Var != null) {
                    wb6Var.L = arrayList;
                    wb6Var.M = arrayList2;
                    return;
                }
                return;
            }
            if (((mb6) arrayList.get(i4)).a == i2) {
                return;
            } else {
                i4++;
            }
        }
    }

    public final void l() {
        int i;
        z76 z76Var = this.F;
        if (z76Var != null) {
            hm.r(z76Var);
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
            nb6 nb6Var = (nb6) obj;
            ArrayList arrayList2 = nb6Var.f;
            int size2 = arrayList2.size();
            int i3 = 0;
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                mb6 mb6Var = (mb6) obj2;
                long j2 = mb6Var.g;
                if (j2 > 0) {
                    i = currentTime;
                    i3 = Math.max(i3, xh5.b(nb6Var.a, (int) j2, 0) + mb6Var.d);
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
        z76 z76Var2 = new z76(this, (byte) 3);
        this.F = z76Var2;
        hm.d3(z76Var2, j);
    }

    public final int m(final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final long j2) {
        int i;
        boolean z;
        TL_phone.groupCallDonor groupcalldonor;
        int i2 = this.O;
        final int i3 = aec.h(i2).i();
        final TL_phone.sendGroupCallMessage sendgroupcallmessage = new TL_phone.sendGroupCallMessage();
        sendgroupcallmessage.call = this.P;
        sendgroupcallmessage.message = tL_textWithEntities;
        if (j2 > 0) {
            sendgroupcallmessage.flags |= 1;
            sendgroupcallmessage.allow_paid_stars = j2;
        }
        sendgroupcallmessage.random_id = Utilities.b.nextLong();
        sendgroupcallmessage.flags |= 2;
        sendgroupcallmessage.send_as = ye7.t1(i2).k1(j);
        ConnectionsManager.getInstance(aec.t0).sendRequest(sendgroupcallmessage, new RequestDelegate() { // from class: za6
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                boolean z2 = tLObject instanceof TLRPC.Updates;
                ob6 ob6Var = ob6.this;
                int i4 = i3;
                if (!z2) {
                    if (tL_error != null) {
                        hm.c3(new nd2(ob6Var, i4, tL_error, j2, j, tL_textWithEntities));
                        return;
                    }
                    return;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                ArrayList z0 = ye7.z0(updates, TL_update.TL_updateMessageID.class);
                int size = z0.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = z0.get(i5);
                    i5++;
                    TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) obj;
                    if (sendgroupcallmessage.random_id == tL_updateMessageID.random_id) {
                        int i6 = tL_updateMessageID.id;
                        ArrayList arrayList = ob6Var.r;
                        int size2 = arrayList.size();
                        int i7 = 0;
                        while (true) {
                            if (i7 < size2) {
                                Object obj2 = arrayList.get(i7);
                                i7++;
                                mb6 mb6Var = (mb6) obj2;
                                if (mb6Var.a == i4) {
                                    mb6Var.a = i6;
                                    break;
                                }
                            }
                        }
                    }
                }
                ye7.t1(ob6Var.O).Z3(updates, false);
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
                groupcalldonor2.peer_id = ye7.t1(i2).z1(j);
                groupcalldonor2.stars = j2;
                this.U.add(groupcalldonor2);
            }
        }
        int currentTime = ConnectionsManager.getInstance(aec.t0).getCurrentTime();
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
        v31 v31Var = this.a0;
        ya6 ya6Var = this.e0;
        byte b = 0;
        if (v31Var == null || !v31Var.m) {
            f73 f73Var = new f73();
            p31 p31Var = new p31(getContext(), f73Var);
            this.b0 = p31Var;
            p31Var.a.f(R.raw.stars_topup, 32, 32, null);
            this.b0.b.setText(getStarsToastTitle());
            t31 t31Var = new t31(f73Var, getContext(), true, false);
            this.c0 = t31Var;
            t31Var.e(nd6.M0(2131744648, null));
            this.c0.b = new ya6((k78) this, b);
            o31 o31Var = new o31(getContext(), f73Var);
            this.d0 = o31Var;
            o31Var.b = 5000L;
            o31Var.setColor(brb.v0(brb.xj, f73Var));
            this.c0.addView(this.d0, dve.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
            this.c0.e.setPadding(hm.L(12.0f), hm.L(8.0f), hm.L(30.0f), hm.L(8.0f));
            this.b0.setButton(this.c0);
            v31 f = v31.f(this.b, this.b0, -1);
            this.a0 = f;
            f.s = false;
            f.k(true);
            this.a0.w = ya6Var;
        }
        this.S++;
        g(getDefaultPeerId());
        h(getTotalMyStars(), (int) this.S, getDefaultPeerId());
        this.b0.b.setText(getStarsToastTitle());
        this.b0.c.setText(getStarsToastSubtitle());
        this.d0.b = 5000L;
        hm.r(ya6Var);
        hm.d3(ya6Var, 5000L);
        long j = this.S;
        jx7 jx7Var = ((k78) this).j0.P1;
        ix7 ix7Var = jx7Var.a;
        ix7Var.c(jx7Var);
        if (ix7Var.s) {
            ix7Var.s = false;
            ix7Var.a(1.0f, null);
        }
        ArrayList arrayList = ix7Var.e;
        while (arrayList.size() > 4) {
            ((q49) arrayList.remove(0)).x(true);
        }
        int[] iArr = ix7Var.f;
        q49 q49Var = new q49(iArr[Utilities.c.nextInt(iArr.length)], hm.L(70.0f), hm.L(70.0f));
        q49Var.M(ix7Var);
        q49Var.E(true);
        q49Var.F(0);
        q49Var.start();
        arrayList.add(q49Var);
        ix7Var.invalidate();
        io ioVar = ix7Var.c;
        ioVar.a();
        ioVar.t("+".concat(nd6.E(j, ',')), true, true);
        gx7 gx7Var = ix7Var.d;
        hm.r(gx7Var);
        hm.d3(gx7Var, 1500L);
        jx7Var.getLocationInWindow(jx7Var.G);
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - jx7Var.E;
        float f2 = jx7Var.F;
        if (j2 < 100) {
            jx7Var.F = f2 + 0.5f;
        } else {
            jx7Var.F = Utilities.i(1.0f - ((j2 - 100) / 200.0f), 1.0f, 0.0f) * f2;
            LaunchActivity.a0((jx7Var.getWidth() / 2.0f) + r0[0], (jx7Var.getHeight() / 2.0f) + r0[1], Utilities.i(jx7Var.F, 0.9f, 0.3f));
            jx7Var.F = 0.0f;
            jx7Var.E = currentTimeMillis;
        }
        i();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        setAllowTouches(true);
        super.onAttachedToWindow();
        if (this.P != null) {
            ya6 ya6Var = this.W;
            hm.r(ya6Var);
            hm.c3(ya6Var);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.P != null) {
            hm.r(this.W);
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
        int i = op7.G2;
        int i2 = this.O;
        if (inputGroupCall3 != null) {
            op7.f(i2).n(this, i);
        }
        this.N = j;
        this.P = inputGroupCall;
        if (inputGroupCall != null) {
            op7.f(i2).b(this, i);
        }
        if (z) {
            this.e0.run();
            ya6 ya6Var = this.W;
            if (inputGroupCall == null) {
                hm.r(ya6Var);
                return z;
            }
            ya6Var.run();
        }
        return z;
    }

    public final float r() {
        return Math.max(Math.max(0.0f, this.L - r0.getTop()), getListViewContentTop()) + this.c.getY();
    }

    public final void s() {
        lb6 lb6Var;
        nb6 nb6Var;
        hb6 hb6Var;
        mb6 mb6Var;
        HashMap hashMap = this.w;
        hashMap.clear();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.U;
        if (arrayList2 != null) {
            arrayList.addAll(arrayList2);
        }
        Collections.sort(arrayList, new k13((byte) 28));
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
                hashMap.put(Long.valueOf(fh3.n(groupcalldonor.peer_id)), Integer.valueOf(i3));
            }
        }
        int i6 = 0;
        while (true) {
            fv fvVar = this.c;
            if (i6 >= fvVar.getChildCount()) {
                break;
            }
            View childAt = fvVar.getChildAt(i6);
            if ((childAt instanceof hb6) && (mb6Var = (hb6Var = (hb6) childAt).L) != null) {
                int d = d(mb6Var.c);
                mb6 mb6Var2 = hb6Var.L;
                if (d != mb6Var2.h) {
                    mb6Var2.h = d;
                    hb6Var.set(mb6Var2);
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
            mb6 mb6Var3 = (mb6) arrayList3.get(i7);
            int d2 = d(mb6Var3.c);
            if (d2 != mb6Var3.h) {
                mb6Var3.h = d2;
            }
            i7++;
        }
        int i8 = 0;
        while (true) {
            srb srbVar = this.f;
            if (i8 >= srbVar.getChildCount()) {
                break;
            }
            View childAt2 = srbVar.getChildAt(i8);
            if ((childAt2 instanceof lb6) && (nb6Var = (lb6Var = (lb6) childAt2).f) != null) {
                int d3 = d(nb6Var.b);
                nb6 nb6Var2 = lb6Var.f;
                if (d3 != nb6Var2.e) {
                    nb6Var2.e = d3;
                    lb6Var.set(nb6Var2);
                }
            }
            i8++;
        }
        while (true) {
            ArrayList arrayList4 = this.s;
            if (i >= arrayList4.size()) {
                return;
            }
            nb6 nb6Var3 = (nb6) arrayList4.get(i);
            int d4 = d(nb6Var3.b);
            if (d4 != nb6Var3.e) {
                nb6Var3.e = d4;
            }
            i++;
        }
    }

    public void setAllowTouches(boolean z) {
        this.H = z;
    }

    public void setLivePlayer(wb6 wb6Var) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        boolean z = this.Q == null;
        this.Q = wb6Var;
        if (!z || wb6Var == null || (arrayList = wb6Var.L) == null || (arrayList2 = wb6Var.M) == null || arrayList == (arrayList3 = this.r) || arrayList2 == (arrayList4 = this.s) || !arrayList3.isEmpty() || !arrayList4.isEmpty()) {
            return;
        }
        arrayList3.addAll(wb6Var.L);
        arrayList4.addAll(wb6Var.M);
        this.e.O(true);
        ConnectionsManager.getInstance(this.O).getCurrentTime();
        Collections.sort(arrayList4, new k13(this, (byte) 29));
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
        srb srbVar = this.f;
        fv fvVar = this.c;
        if (z) {
            ViewPropertyAnimator translationY = fvVar.animate().translationY(this.K ? 0.0f : hm.L(35.0f));
            r53 r53Var = r53.h;
            translationY.setInterpolator(r53Var).setUpdateListener(new ah4(this, (byte) 22)).setDuration(420L).start();
            srbVar.animate().translationY(this.K ? 0.0f : hm.L(35.0f)).alpha(this.K ? 1.0f : 0.0f).setInterpolator(r53Var).setDuration(420L).start();
            return;
        }
        fvVar.setTranslationY(!isEmpty ? 0.0f : hm.L(35.0f));
        srbVar.setTranslationY(this.K ? 0.0f : hm.L(35.0f));
        srbVar.setAlpha(this.K ? 1.0f : 0.0f);
        invalidate();
    }
}
