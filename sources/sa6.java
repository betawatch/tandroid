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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public abstract class sa6 extends FrameLayout implements ap7 {
    public boolean E;
    public ib5 F;
    public int G;
    public boolean H;
    public long I;
    public final zm3 J;
    public boolean K;
    public float L;
    public float M;
    public long N;
    public final int O;
    public TLRPC.InputGroupCall P;
    public ab6 Q;
    public long R;
    public long S;
    public boolean T;
    public ArrayList U;
    public boolean V;
    public final da6 W;
    public final View a;
    public w21 a0;
    public final FrameLayout b;
    public q21 b0;
    public final fu c;
    public u21 c0;
    public final a66 d;
    public p21 d0;
    public final vb e;
    public final da6 e0;
    public final frb f;
    public ValueAnimator f0;
    public boolean g0;
    public final a66 h;
    public final da6 h0;
    public final ccc n;
    public final ArrayList r;
    public final ArrayList s;
    public final HashMap w;
    public long x;
    public int y;

    public sa6(Context context, cfb cfbVar, reb rebVar, View view, FrameLayout frameLayout) {
        super(context);
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = new HashMap();
        this.G = -1;
        final byte b = 1;
        this.H = true;
        this.J = new zm3((byte) 7);
        int i = pdc.t0;
        this.O = i;
        this.U = new ArrayList();
        final a78 a78Var = (a78) this;
        this.W = new da6(a78Var, b);
        byte b2 = 2;
        this.e0 = new da6(a78Var, b2);
        final byte b3 = 0;
        this.g0 = false;
        this.h0 = new da6(a78Var, (byte) 3);
        this.a = view;
        this.b = frameLayout;
        view.setAlpha(0.5f);
        fu fuVar = new fu((byte) 24, context, (Object) a78Var);
        this.c = fuVar;
        fuVar.setWillNotDraw(false);
        a66 a66Var = new a66(1, true);
        this.d = a66Var;
        fuVar.setLayoutManager(a66Var);
        vb vbVar = new vb(a78Var, fuVar, context, i, new zec() { // from class: ba6
            @Override // zec
            public final void a(Object obj, Object obj2) {
                byte b4 = b3;
                int i2 = 0;
                a78 a78Var2 = a78Var;
                ArrayList arrayList = (ArrayList) obj;
                switch (b4) {
                    case 0:
                        ArrayList arrayList2 = a78Var2.r;
                        ab6 ab6Var = a78Var2.Q;
                        long m = ab6Var == null ? 0L : ab6Var.m();
                        a78Var2.I = m;
                        while (i2 < arrayList2.size()) {
                            qa6 qa6Var = (qa6) arrayList2.get(i2);
                            if (qa6Var.b || !qa6Var.e || qa6Var.g >= m) {
                                int i3 = ka6.b;
                                tac K = tac.K(ka6.class);
                                K.H = qa6Var;
                                arrayList.add(K);
                            }
                            i2++;
                        }
                        break;
                    default:
                        ArrayList arrayList3 = a78Var2.s;
                        while (i2 < arrayList3.size()) {
                            ra6 ra6Var = (ra6) arrayList3.get(i2);
                            int i4 = oa6.b;
                            tac K2 = tac.K(oa6.class);
                            K2.H = ra6Var;
                            arrayList.add(K2);
                            i2++;
                        }
                        break;
                }
            }
        }, new g63(), (byte) 2);
        this.e = vbVar;
        fuVar.setAdapter(vbVar);
        vbVar.r = false;
        fuVar.setPadding(gl.M(8.0f), gl.M(7.5f), gl.M(8.0f), gl.M(7.5f));
        fuVar.setClipToPadding(false);
        addView(fuVar, que.d(-1, -1.0f, 87, 0.0f, 0.0f, 0.0f, 34.0f));
        fuVar.setOnItemClickListener(new ir(a78Var, rebVar, cfbVar, b2));
        fa6 fa6Var = new fa6(a78Var);
        fa6Var.m = false;
        fa6Var.C = false;
        t43 t43Var = t43.h;
        fa6Var.o(t43Var);
        fa6Var.n(280L);
        fa6Var.D = (byte) 14;
        fuVar.setItemAnimator(fa6Var);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.msg_arrowright);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setRotation(90.0f);
        imageView.setBackground(pqb.f0(1090519039, 1, -1));
        imageView.setOnClickListener(new qb5(a78Var, (byte) 19));
        frb frbVar = new frb(context, null, (byte) 8);
        this.f = frbVar;
        frbVar.setWillNotDraw(false);
        a66 a66Var2 = new a66(0, false);
        this.h = a66Var2;
        frbVar.setLayoutManager(a66Var2);
        ccc cccVar = new ccc(frbVar, context, i, 0, false, new zec() { // from class: ba6
            @Override // zec
            public final void a(Object obj, Object obj2) {
                byte b4 = b;
                int i2 = 0;
                a78 a78Var2 = a78Var;
                ArrayList arrayList = (ArrayList) obj;
                switch (b4) {
                    case 0:
                        ArrayList arrayList2 = a78Var2.r;
                        ab6 ab6Var = a78Var2.Q;
                        long m = ab6Var == null ? 0L : ab6Var.m();
                        a78Var2.I = m;
                        while (i2 < arrayList2.size()) {
                            qa6 qa6Var = (qa6) arrayList2.get(i2);
                            if (qa6Var.b || !qa6Var.e || qa6Var.g >= m) {
                                int i3 = ka6.b;
                                tac K = tac.K(ka6.class);
                                K.H = qa6Var;
                                arrayList.add(K);
                            }
                            i2++;
                        }
                        break;
                    default:
                        ArrayList arrayList3 = a78Var2.s;
                        while (i2 < arrayList3.size()) {
                            ra6 ra6Var = (ra6) arrayList3.get(i2);
                            int i4 = oa6.b;
                            tac K2 = tac.K(oa6.class);
                            K2.H = ra6Var;
                            arrayList.add(K2);
                            i2++;
                        }
                        break;
                }
            }
        }, null);
        this.n = cccVar;
        frbVar.setAdapter(cccVar);
        cccVar.r = false;
        frbVar.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        frbVar.setClipToPadding(false);
        addView(frbVar, que.d(-1, 26.0f, 87, 0.0f, 0.0f, 0.0f, 9.66f));
        frbVar.setOnItemClickListener(new ca6(a78Var));
        ga6 ga6Var = new ga6();
        ga6Var.m = false;
        ga6Var.C = false;
        ga6Var.o(t43Var);
        ga6Var.n(350L);
        frbVar.setItemAnimator(ga6Var);
        t(false);
    }

    private long getDefaultPeerId() {
        TLRPC.Peer defaultSendAs = getDefaultSendAs();
        ab6 ab6Var = this.Q;
        if (ab6Var != null && ab6Var.o()) {
            if (this.Q.s == null ? false : !r1.messages_enabled) {
                return this.N;
            }
        }
        return defaultSendAs == null ? pdc.h(this.O).e() : fg3.n(defaultSendAs);
    }

    private int getListViewTop() {
        fu fuVar = this.c;
        int height = fuVar.getHeight();
        for (int i = 0; i < fuVar.getChildCount(); i++) {
            height = Math.min(fuVar.getChildAt(i).getTop(), height);
        }
        return fuVar.getHeight() - height;
    }

    private CharSequence getStarsToastSubtitle() {
        return gl.T2(sc6.H(',', "PaidMessageSentSubtitle", Math.max(0, (int) this.S)));
    }

    private String getStarsToastTitle() {
        return sc6.M0(2131744674, null);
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
        yw7 yw7Var = ((a78) this).j0.J1;
        xw7 xw7Var = yw7Var.a;
        xw7Var.c(yw7Var);
        xw7Var.b();
        i();
    }

    public final void b(int i) {
        ArrayList arrayList;
        qa6 qa6Var;
        ArrayList arrayList2;
        boolean z = false;
        int i2 = 0;
        while (true) {
            arrayList = this.r;
            if (i2 >= arrayList.size()) {
                i2 = -1;
                qa6Var = null;
                break;
            } else {
                if (((qa6) arrayList.get(i2)).a == i) {
                    qa6Var = (qa6) arrayList.get(i2);
                    break;
                }
                i2++;
            }
        }
        if (qa6Var != null) {
            if (qa6Var.a < 0 && qa6Var.e) {
                long j = qa6Var.g;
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
                if (((ra6) arrayList2.get(i3)).f.contains(qa6Var)) {
                    ((ra6) arrayList2.get(i3)).f.remove(qa6Var);
                    if (((ra6) arrayList2.get(i3)).f.isEmpty()) {
                        arrayList2.remove(i3);
                        z = true;
                    } else {
                        ((ra6) arrayList2.get(i3)).c();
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
                Collections.sort(arrayList2, new o03(this, (byte) 27));
                this.n.O(true);
                s();
                t(true);
            }
        }
    }

    public final la6 c(int i) {
        la6 la6Var;
        qa6 qa6Var;
        int i2 = 0;
        while (true) {
            fu fuVar = this.c;
            if (i2 >= fuVar.getChildCount()) {
                return null;
            }
            View childAt = fuVar.getChildAt(i2);
            if ((childAt instanceof la6) && (qa6Var = (la6Var = (la6) childAt).L) != null && qa6Var.a == i) {
                return la6Var;
            }
            i2++;
        }
    }

    public final int d(long j) {
        return ((Integer) Map.-EL.getOrDefault(this.w, Long.valueOf(j), 0)).intValue();
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.H2) {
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
                long n = fg3.n(groupCallMessage.from_id);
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
        fu fuVar = this.c;
        if (view != fuVar) {
            return super.drawChild(canvas, view, j);
        }
        if (fuVar.getAlpha() <= 0.0f) {
            return true;
        }
        float max = Math.max(0.0f, this.L - fuVar.getTop()) + fuVar.getY();
        canvas.saveLayerAlpha(fuVar.getX(), fuVar.getY(), fuVar.getX() + fuVar.getWidth(), fuVar.getY() + fuVar.getHeight(), ep7.d4, 31);
        canvas.save();
        canvas.translate(0.0f, Math.min((fuVar.getY() + fuVar.getHeight()) - max, getListViewTop()) * (1.0f - fuVar.getAlpha()));
        canvas.clipRect(0.0f, max, getWidth(), getHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        RectF rectF = gl.P;
        rectF.set(0.0f, max, getWidth(), gl.M(12.0f) + max);
        zm3 zm3Var = this.J;
        zm3Var.r(canvas, rectF, 1, 1.0f);
        rectF.set(0.0f, (fuVar.getY() + fuVar.getHeight()) - gl.M(12.0f), getWidth(), fuVar.getHeight() + fuVar.getBottom());
        zm3Var.r(canvas, rectF, 3, 1.0f);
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
            return j == pdc.h(i).e();
        }
        ab6 ab6Var = this.Q;
        if (ab6Var == null || (inputGroupCall = this.P) == null || inputGroupCall.id != ab6Var.j() || (groupCall = this.Q.s) == null || !groupCall.creator) {
            return fd2.w(14, ce7.s1(i).M0(Long.valueOf(-this.N)));
        }
        return true;
    }

    public final Integer f(Long l) {
        this.e0.run();
        this.S = l.longValue();
        w21 I = new e31(this.b, new g63()).I(R.raw.stars_topup, getStarsToastTitle(), getStarsToastSubtitle());
        boolean z = false;
        I.s = false;
        I.k(true);
        this.S = 0L;
        this.T = true;
        int n = n(new TLRPC.TL_textWithEntities(), l.longValue());
        ab6 ab6Var = this.Q;
        long m = ab6Var != null ? ab6Var.m() : 0L;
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
        fu fuVar = this.c;
        int height = fuVar.getHeight();
        for (int i = 0; i < fuVar.getChildCount(); i++) {
            height = Math.min(fuVar.getChildAt(i).getTop(), height);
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
        ab6 ab6Var = this.Q;
        long m = ab6Var == null ? 0L : ab6Var.m();
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i >= arrayList.size()) {
                return i2;
            }
            qa6 qa6Var = (qa6) arrayList.get(i);
            int i3 = qa6Var.a;
            if (i3 >= 0 && i3 > this.G && (qa6Var.b || !qa6Var.e || qa6Var.g >= m)) {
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
        long e = pdc.h(this.O).e();
        TLRPC.Peer defaultSendAs = getDefaultSendAs();
        if (defaultSendAs != null) {
            e = fg3.n(defaultSendAs);
        }
        f63 f63Var = new f63((byte) 1);
        s2b s2bVar = new s2b(getContext(), this.O, this.N, null, null, arrayList, !z, true, e, f63Var);
        a78 a78Var = (a78) this;
        s2bVar.J1 = a78Var;
        s2bVar.L1 = new ca6(a78Var);
        s2bVar.show();
    }

    public final void k(int i, int i2, boolean z, long j, TLRPC.TL_textWithEntities tL_textWithEntities, long j2, boolean z2) {
        long j3;
        int i3;
        TL_phone.groupCallDonor groupcalldonor;
        ra6 ra6Var;
        boolean z3;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i4 >= arrayList.size()) {
                int i5 = this.O;
                int currentTime = ConnectionsManager.getInstance(i5).getCurrentTime();
                qa6 qa6Var = new qa6();
                qa6Var.d = i;
                qa6Var.b = z;
                qa6Var.c = j;
                qa6Var.f = tL_textWithEntities;
                qa6Var.g = j2;
                qa6Var.a = i2;
                qa6Var.e = TextUtils.isEmpty(tL_textWithEntities.text);
                int b = ch5.b(i5, (int) qa6Var.g, 0);
                long j4 = qa6Var.g;
                long j5 = 0;
                ArrayList arrayList2 = this.s;
                if (j4 <= 0 || b <= 0 || currentTime - qa6Var.d > b) {
                    j3 = 0;
                } else {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= arrayList2.size()) {
                            j3 = j5;
                            ra6Var = null;
                            break;
                        }
                        j3 = j5;
                        if (((ra6) arrayList2.get(i6)).b == j) {
                            ra6Var = (ra6) arrayList2.get(i6);
                            break;
                        } else {
                            i6++;
                            j5 = j3;
                        }
                    }
                    if (ra6Var == null) {
                        ra6Var = new ra6();
                        ArrayList arrayList3 = new ArrayList();
                        ra6Var.f = arrayList3;
                        ra6Var.a = i5;
                        ra6Var.b = j;
                        arrayList3.add(qa6Var);
                        arrayList2.add(0, ra6Var);
                        z3 = true;
                    } else {
                        ra6Var.f.add(qa6Var);
                        this.f.k1();
                        z3 = false;
                    }
                    ra6Var.c();
                    t(true);
                    l();
                    Collections.sort(arrayList2, new o03(this, (byte) 27));
                    if (!z2) {
                        this.n.O(true);
                    }
                    if (z3) {
                        this.h.m0(0);
                    }
                }
                if (!z2 && qa6Var.e) {
                    long j6 = qa6Var.g;
                    if (j6 > j3) {
                        this.R += j6;
                        i();
                    }
                }
                if (qa6Var.a >= 0) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (qa6Var.a < ((qa6) arrayList.get(size)).a) {
                            i3 = size + 1;
                            break;
                        }
                    }
                }
                i3 = 0;
                arrayList.add(i3, qa6Var);
                if (!z2) {
                    if (arrayList.size() > 2000) {
                        arrayList.subList(2000, arrayList.size()).clear();
                    }
                    this.e.O(true);
                }
                if (i3 <= 0 && !z2 && (!this.c.canScrollVertically(1) || qa6Var.a < 0)) {
                    this.d.g1(0, gl.M(100.0f));
                    int i7 = qa6Var.a;
                    if (i7 > 0) {
                        this.G = i7;
                    }
                }
                invalidate();
                a78 a78Var = (a78) this;
                mn2 mn2Var = a78Var.j0.H1;
                if (mn2Var != null) {
                    mn2Var.setCount(a78Var.getUnreadMessagesCount());
                }
                if (!z2 && i2 > 0 && qa6Var.g > j3) {
                    int i8 = 0;
                    while (true) {
                        if (i8 >= this.U.size()) {
                            groupcalldonor = null;
                            break;
                        } else {
                            if (fg3.n(((TL_phone.groupCallDonor) this.U.get(i8)).peer_id) == qa6Var.c) {
                                groupcalldonor = (TL_phone.groupCallDonor) this.U.get(i8);
                                break;
                            }
                            i8++;
                        }
                    }
                    if (groupcalldonor == null) {
                        groupcalldonor = new TL_phone.groupCallDonor();
                        groupcalldonor.my = pdc.h(i5).e() == qa6Var.c;
                        groupcalldonor.peer_id = ce7.s1(i5).y1(qa6Var.c);
                        groupcalldonor.stars = j3;
                        for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                            if (((ra6) arrayList2.get(i9)).b == qa6Var.c) {
                                ((ra6) arrayList2.get(i9)).b();
                                groupcalldonor.stars += ((ra6) arrayList2.get(i9)).d;
                            }
                        }
                        this.U.add(groupcalldonor);
                    }
                    long j7 = groupcalldonor.stars;
                    long j8 = qa6Var.g;
                    long j9 = j7 + j8;
                    groupcalldonor.stars = j9;
                    h((int) j9, (int) j8, qa6Var.c);
                }
                s();
                if (z2) {
                    da6 da6Var = this.h0;
                    gl.r(da6Var);
                    gl.e3(da6Var, 100L);
                }
                ab6 ab6Var = this.Q;
                if (ab6Var != null) {
                    ab6Var.L = arrayList;
                    ab6Var.M = arrayList2;
                    return;
                }
                return;
            }
            if (((qa6) arrayList.get(i4)).a == i2) {
                return;
            } else {
                i4++;
            }
        }
    }

    public final void l() {
        int i;
        ib5 ib5Var = this.F;
        if (ib5Var != null) {
            gl.r(ib5Var);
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
            ra6 ra6Var = (ra6) obj;
            ArrayList arrayList2 = ra6Var.f;
            int size2 = arrayList2.size();
            int i3 = 0;
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                qa6 qa6Var = (qa6) obj2;
                long j2 = qa6Var.g;
                if (j2 > 0) {
                    i = currentTime;
                    i3 = Math.max(i3, ch5.b(ra6Var.a, (int) j2, 0) + qa6Var.d);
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
        ib5 ib5Var2 = new ib5(this, (byte) 28);
        this.F = ib5Var2;
        gl.e3(ib5Var2, j);
    }

    public final int m(final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final long j2) {
        int i;
        boolean z;
        TL_phone.groupCallDonor groupcalldonor;
        int i2 = this.O;
        final int i3 = pdc.h(i2).i();
        final TL_phone.sendGroupCallMessage sendgroupcallmessage = new TL_phone.sendGroupCallMessage();
        sendgroupcallmessage.call = this.P;
        sendgroupcallmessage.message = tL_textWithEntities;
        if (j2 > 0) {
            sendgroupcallmessage.flags |= 1;
            sendgroupcallmessage.allow_paid_stars = j2;
        }
        sendgroupcallmessage.random_id = Utilities.b.nextLong();
        sendgroupcallmessage.flags |= 2;
        sendgroupcallmessage.send_as = ce7.s1(i2).j1(j);
        ConnectionsManager.getInstance(pdc.t0).sendRequest(sendgroupcallmessage, new RequestDelegate() { // from class: ea6
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                boolean z2 = tLObject instanceof TLRPC.Updates;
                sa6 sa6Var = sa6.this;
                int i4 = i3;
                if (!z2) {
                    if (tL_error != null) {
                        gl.d3(new qc2(sa6Var, i4, tL_error, j2, j, tL_textWithEntities));
                        return;
                    }
                    return;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                ArrayList z0 = ce7.z0(updates, TL_update.TL_updateMessageID.class);
                int size = z0.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = z0.get(i5);
                    i5++;
                    TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) obj;
                    if (sendgroupcallmessage.random_id == tL_updateMessageID.random_id) {
                        int i6 = tL_updateMessageID.id;
                        ArrayList arrayList = sa6Var.r;
                        int size2 = arrayList.size();
                        int i7 = 0;
                        while (true) {
                            if (i7 < size2) {
                                Object obj2 = arrayList.get(i7);
                                i7++;
                                qa6 qa6Var = (qa6) obj2;
                                if (qa6Var.a == i4) {
                                    qa6Var.a = i6;
                                    break;
                                }
                            }
                        }
                    }
                }
                ce7.s1(sa6Var.O).Y3(updates, false);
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
                groupcalldonor2.peer_id = ce7.s1(i2).y1(j);
                groupcalldonor2.stars = j2;
                this.U.add(groupcalldonor2);
            }
        }
        int currentTime = ConnectionsManager.getInstance(pdc.t0).getCurrentTime();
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
        w21 w21Var = this.a0;
        da6 da6Var = this.e0;
        byte b = 0;
        if (w21Var == null || !w21Var.m) {
            g63 g63Var = new g63();
            q21 q21Var = new q21(getContext(), g63Var);
            this.b0 = q21Var;
            q21Var.a.f(R.raw.stars_topup, 32, 32, null);
            this.b0.b.setText(getStarsToastTitle());
            u21 u21Var = new u21(g63Var, getContext(), true, false);
            this.c0 = u21Var;
            u21Var.e(sc6.M0(2131744672, null));
            this.c0.b = new da6((a78) this, b);
            p21 p21Var = new p21(getContext(), g63Var);
            this.d0 = p21Var;
            p21Var.b = 5000L;
            p21Var.setColor(pqb.v0(pqb.xj, g63Var));
            this.c0.addView(this.d0, que.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
            this.c0.e.setPadding(gl.M(12.0f), gl.M(8.0f), gl.M(30.0f), gl.M(8.0f));
            this.b0.setButton(this.c0);
            w21 f = w21.f(this.b, this.b0, -1);
            this.a0 = f;
            f.s = false;
            f.k(true);
            this.a0.w = da6Var;
        }
        this.S++;
        g(getDefaultPeerId());
        h(getTotalMyStars(), (int) this.S, getDefaultPeerId());
        this.b0.b.setText(getStarsToastTitle());
        this.b0.c.setText(getStarsToastSubtitle());
        this.d0.b = 5000L;
        gl.r(da6Var);
        gl.e3(da6Var, 5000L);
        long j = this.S;
        yw7 yw7Var = ((a78) this).j0.J1;
        xw7 xw7Var = yw7Var.a;
        xw7Var.c(yw7Var);
        if (xw7Var.s) {
            xw7Var.s = false;
            xw7Var.a(1.0f, null);
        }
        ArrayList arrayList = xw7Var.e;
        while (arrayList.size() > 4) {
            ((j49) arrayList.remove(0)).x(true);
        }
        int[] iArr = xw7Var.f;
        j49 j49Var = new j49(iArr[Utilities.c.nextInt(iArr.length)], gl.M(70.0f), gl.M(70.0f));
        j49Var.M(xw7Var);
        j49Var.E(true);
        j49Var.F(0);
        j49Var.start();
        arrayList.add(j49Var);
        xw7Var.invalidate();
        gn gnVar = xw7Var.c;
        gnVar.a();
        gnVar.t("+".concat(sc6.E(j, ',')), true, true);
        vw7 vw7Var = xw7Var.d;
        gl.r(vw7Var);
        gl.e3(vw7Var, 1500L);
        yw7Var.getLocationInWindow(yw7Var.G);
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - yw7Var.E;
        float f2 = yw7Var.F;
        if (j2 < 100) {
            yw7Var.F = f2 + 0.5f;
        } else {
            yw7Var.F = Utilities.i(1.0f - ((j2 - 100) / 200.0f), 1.0f, 0.0f) * f2;
            LaunchActivity.a0((yw7Var.getWidth() / 2.0f) + r0[0], (yw7Var.getHeight() / 2.0f) + r0[1], Utilities.i(yw7Var.F, 0.9f, 0.3f));
            yw7Var.F = 0.0f;
            yw7Var.E = currentTimeMillis;
        }
        i();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        setAllowTouches(true);
        super.onAttachedToWindow();
        if (this.P != null) {
            da6 da6Var = this.W;
            gl.r(da6Var);
            gl.d3(da6Var);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.P != null) {
            gl.r(this.W);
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
        int i = ep7.H2;
        int i2 = this.O;
        if (inputGroupCall3 != null) {
            ep7.f(i2).n(this, i);
        }
        this.N = j;
        this.P = inputGroupCall;
        if (inputGroupCall != null) {
            ep7.f(i2).b(this, i);
        }
        if (z) {
            this.e0.run();
            da6 da6Var = this.W;
            if (inputGroupCall == null) {
                gl.r(da6Var);
                return z;
            }
            da6Var.run();
        }
        return z;
    }

    public final float r() {
        return Math.max(Math.max(0.0f, this.L - r0.getTop()), getListViewContentTop()) + this.c.getY();
    }

    public final void s() {
        pa6 pa6Var;
        ra6 ra6Var;
        la6 la6Var;
        qa6 qa6Var;
        HashMap hashMap = this.w;
        hashMap.clear();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.U;
        if (arrayList2 != null) {
            arrayList.addAll(arrayList2);
        }
        Collections.sort(arrayList, new o03((byte) 26));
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
                hashMap.put(Long.valueOf(fg3.n(groupcalldonor.peer_id)), Integer.valueOf(i3));
            }
        }
        int i6 = 0;
        while (true) {
            fu fuVar = this.c;
            if (i6 >= fuVar.getChildCount()) {
                break;
            }
            View childAt = fuVar.getChildAt(i6);
            if ((childAt instanceof la6) && (qa6Var = (la6Var = (la6) childAt).L) != null) {
                int d = d(qa6Var.c);
                qa6 qa6Var2 = la6Var.L;
                if (d != qa6Var2.h) {
                    qa6Var2.h = d;
                    la6Var.set(qa6Var2);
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
            qa6 qa6Var3 = (qa6) arrayList3.get(i7);
            int d2 = d(qa6Var3.c);
            if (d2 != qa6Var3.h) {
                qa6Var3.h = d2;
            }
            i7++;
        }
        int i8 = 0;
        while (true) {
            frb frbVar = this.f;
            if (i8 >= frbVar.getChildCount()) {
                break;
            }
            View childAt2 = frbVar.getChildAt(i8);
            if ((childAt2 instanceof pa6) && (ra6Var = (pa6Var = (pa6) childAt2).f) != null) {
                int d3 = d(ra6Var.b);
                ra6 ra6Var2 = pa6Var.f;
                if (d3 != ra6Var2.e) {
                    ra6Var2.e = d3;
                    pa6Var.set(ra6Var2);
                }
            }
            i8++;
        }
        while (true) {
            ArrayList arrayList4 = this.s;
            if (i >= arrayList4.size()) {
                return;
            }
            ra6 ra6Var3 = (ra6) arrayList4.get(i);
            int d4 = d(ra6Var3.b);
            if (d4 != ra6Var3.e) {
                ra6Var3.e = d4;
            }
            i++;
        }
    }

    public void setAllowTouches(boolean z) {
        this.H = z;
    }

    public void setLivePlayer(ab6 ab6Var) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        boolean z = this.Q == null;
        this.Q = ab6Var;
        if (!z || ab6Var == null || (arrayList = ab6Var.L) == null || (arrayList2 = ab6Var.M) == null || arrayList == (arrayList3 = this.r) || arrayList2 == (arrayList4 = this.s) || !arrayList3.isEmpty() || !arrayList4.isEmpty()) {
            return;
        }
        arrayList3.addAll(ab6Var.L);
        arrayList4.addAll(ab6Var.M);
        this.e.O(true);
        ConnectionsManager.getInstance(this.O).getCurrentTime();
        Collections.sort(arrayList4, new o03(this, (byte) 27));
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
        frb frbVar = this.f;
        fu fuVar = this.c;
        if (z) {
            ViewPropertyAnimator translationY = fuVar.animate().translationY(this.K ? 0.0f : gl.M(35.0f));
            t43 t43Var = t43.h;
            translationY.setInterpolator(t43Var).setUpdateListener(new zh4((Object) this, (byte) 21)).setDuration(420L).start();
            frbVar.animate().translationY(this.K ? 0.0f : gl.M(35.0f)).alpha(this.K ? 1.0f : 0.0f).setInterpolator(t43Var).setDuration(420L).start();
            return;
        }
        fuVar.setTranslationY(!isEmpty ? 0.0f : gl.M(35.0f));
        frbVar.setTranslationY(this.K ? 0.0f : gl.M(35.0f));
        frbVar.setAlpha(this.K ? 1.0f : 0.0f);
        invalidate();
    }
}
