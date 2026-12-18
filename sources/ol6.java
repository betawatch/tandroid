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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public abstract class ol6 extends FrameLayout implements r18 {
    public boolean H;
    public nd6 I;
    public int J;
    public boolean K;
    public long L;
    public final re3 M;
    public boolean N;
    public float O;
    public float P;
    public long Q;
    public final int R;
    public TLRPC.InputGroupCall S;
    public wl6 T;
    public long U;
    public long V;
    public boolean W;
    public final View a;
    public ArrayList a0;
    public final FrameLayout b;
    public boolean b0;
    public final ev c;
    public final xk6 c0;
    public final ug6 d;
    public w41 d0;
    public final zb e;
    public q41 e0;
    public final a7c f;
    public u41 f0;
    public p41 g0;
    public final ug6 h;
    public final xk6 h0;
    public ValueAnimator i0;
    public boolean j0;
    public final xk6 k0;
    public final ksc n;
    public final ArrayList r;
    public final ArrayList s;
    public final HashMap w;
    public long x;
    public int y;

    public ol6(Context context, kub kubVar, ztb ztbVar, View view, FrameLayout frameLayout) {
        super(context);
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = new HashMap();
        this.J = -1;
        final byte b = 1;
        this.K = true;
        this.M = new re3((byte) 12);
        int i = ztc.w0;
        this.R = i;
        this.a0 = new ArrayList();
        final mk8 mk8Var = (mk8) this;
        this.c0 = new xk6(mk8Var, b);
        byte b2 = 2;
        this.h0 = new xk6(mk8Var, b2);
        final byte b3 = 0;
        this.j0 = false;
        this.k0 = new xk6(mk8Var, (byte) 3);
        this.a = view;
        this.b = frameLayout;
        view.setAlpha(0.5f);
        ev evVar = new ev((byte) 25, context, (Object) mk8Var);
        this.c = evVar;
        evVar.setWillNotDraw(false);
        ug6 ug6Var = new ug6(1, true);
        this.d = ug6Var;
        evVar.setLayoutManager(ug6Var);
        zb zbVar = new zb(mk8Var, evVar, context, i, new rvc() { // from class: vk6
            @Override // rvc
            public final void a(Object obj, Object obj2) {
                byte b4 = b3;
                int i2 = 0;
                mk8 mk8Var2 = mk8Var;
                ArrayList arrayList = (ArrayList) obj;
                switch (b4) {
                    case 0:
                        ArrayList arrayList2 = mk8Var2.r;
                        wl6 wl6Var = mk8Var2.T;
                        long m = wl6Var == null ? 0L : wl6Var.m();
                        mk8Var2.L = m;
                        while (i2 < arrayList2.size()) {
                            ml6 ml6Var = (ml6) arrayList2.get(i2);
                            if (ml6Var.b || !ml6Var.e || ml6Var.g >= m) {
                                int i3 = gl6.b;
                                zqc M = zqc.M(gl6.class);
                                M.H = ml6Var;
                                arrayList.add(M);
                            }
                            i2++;
                        }
                        break;
                    default:
                        ArrayList arrayList3 = mk8Var2.s;
                        while (i2 < arrayList3.size()) {
                            nl6 nl6Var = (nl6) arrayList3.get(i2);
                            int i4 = kl6.b;
                            zqc M2 = zqc.M(kl6.class);
                            M2.H = nl6Var;
                            arrayList.add(M2);
                            i2++;
                        }
                        break;
                }
            }
        }, new y93(), (byte) 2);
        this.e = zbVar;
        evVar.setAdapter(zbVar);
        zbVar.r = false;
        evVar.setPadding(cm.M(8.0f), cm.M(7.5f), cm.M(8.0f), cm.M(7.5f));
        evVar.setClipToPadding(false);
        addView(evVar, zdf.d(-1, -1.0f, 87, 0.0f, 0.0f, 0.0f, 34.0f));
        evVar.setOnItemClickListener(new js(mk8Var, ztbVar, kubVar, b2));
        bl6 bl6Var = new bl6(mk8Var);
        bl6Var.m = false;
        bl6Var.C = false;
        i83 i83Var = i83.h;
        bl6Var.o(i83Var);
        bl6Var.n(280L);
        bl6Var.D = (byte) 14;
        evVar.setItemAnimator(bl6Var);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.msg_arrowright);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setRotation(90.0f);
        imageView.setBackground(j6c.c0(1090519039, 1, -1));
        imageView.setOnClickListener(new ck5(mk8Var, (byte) 23));
        a7c a7cVar = new a7c(context, null, (byte) 8);
        this.f = a7cVar;
        a7cVar.setWillNotDraw(false);
        ug6 ug6Var2 = new ug6(0, false);
        this.h = ug6Var2;
        a7cVar.setLayoutManager(ug6Var2);
        ksc kscVar = new ksc(a7cVar, context, i, 0, false, new rvc() { // from class: vk6
            @Override // rvc
            public final void a(Object obj, Object obj2) {
                byte b4 = b;
                int i2 = 0;
                mk8 mk8Var2 = mk8Var;
                ArrayList arrayList = (ArrayList) obj;
                switch (b4) {
                    case 0:
                        ArrayList arrayList2 = mk8Var2.r;
                        wl6 wl6Var = mk8Var2.T;
                        long m = wl6Var == null ? 0L : wl6Var.m();
                        mk8Var2.L = m;
                        while (i2 < arrayList2.size()) {
                            ml6 ml6Var = (ml6) arrayList2.get(i2);
                            if (ml6Var.b || !ml6Var.e || ml6Var.g >= m) {
                                int i3 = gl6.b;
                                zqc M = zqc.M(gl6.class);
                                M.H = ml6Var;
                                arrayList.add(M);
                            }
                            i2++;
                        }
                        break;
                    default:
                        ArrayList arrayList3 = mk8Var2.s;
                        while (i2 < arrayList3.size()) {
                            nl6 nl6Var = (nl6) arrayList3.get(i2);
                            int i4 = kl6.b;
                            zqc M2 = zqc.M(kl6.class);
                            M2.H = nl6Var;
                            arrayList.add(M2);
                            i2++;
                        }
                        break;
                }
            }
        }, null);
        this.n = kscVar;
        a7cVar.setAdapter(kscVar);
        kscVar.r = false;
        a7cVar.setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
        a7cVar.setClipToPadding(false);
        addView(a7cVar, zdf.d(-1, 26.0f, 87, 0.0f, 0.0f, 0.0f, 9.66f));
        a7cVar.setOnItemClickListener(new wk6(mk8Var));
        cl6 cl6Var = new cl6();
        cl6Var.m = false;
        cl6Var.C = false;
        cl6Var.o(i83Var);
        cl6Var.n(350L);
        a7cVar.setItemAnimator(cl6Var);
        t(false);
    }

    private long getDefaultPeerId() {
        TLRPC.Peer defaultSendAs = getDefaultSendAs();
        wl6 wl6Var = this.T;
        if (wl6Var != null && wl6Var.o()) {
            if (this.T.s == null ? false : !r1.messages_enabled) {
                return this.Q;
            }
        }
        return defaultSendAs == null ? ztc.h(this.R).e() : gl3.n(defaultSendAs);
    }

    private int getListViewTop() {
        ev evVar = this.c;
        int height = evVar.getHeight();
        for (int i = 0; i < evVar.getChildCount(); i++) {
            height = Math.min(evVar.getChildAt(i).getTop(), height);
        }
        return evVar.getHeight() - height;
    }

    private CharSequence getStarsToastSubtitle() {
        return cm.V2(on6.H(',', "PaidMessageSentSubtitle", Math.max(0, (int) this.V)));
    }

    private String getStarsToastTitle() {
        return on6.M0(2131744549, null);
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
        ea8 ea8Var = ((mk8) this).m0.D1;
        da8 da8Var = ea8Var.a;
        da8Var.c(ea8Var);
        da8Var.b();
        i();
    }

    public final void b(int i) {
        ArrayList arrayList;
        ml6 ml6Var;
        ArrayList arrayList2;
        boolean z;
        byte b = 0;
        int i2 = 0;
        while (true) {
            arrayList = this.r;
            if (i2 >= arrayList.size()) {
                i2 = -1;
                ml6Var = null;
                break;
            } else {
                if (((ml6) arrayList.get(i2)).a == i) {
                    ml6Var = (ml6) arrayList.get(i2);
                    break;
                }
                i2++;
            }
        }
        if (ml6Var != null) {
            if (ml6Var.a < 0 && ml6Var.e) {
                long j = ml6Var.g;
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
                if (((nl6) arrayList2.get(i3)).f.contains(ml6Var)) {
                    ((nl6) arrayList2.get(i3)).f.remove(ml6Var);
                    if (((nl6) arrayList2.get(i3)).f.isEmpty()) {
                        arrayList2.remove(i3);
                        z = true;
                    } else {
                        ((nl6) arrayList2.get(i3)).c();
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
                Collections.sort(arrayList2, new al6(this, b));
                this.n.O(true);
                s();
                t(true);
            }
        }
    }

    public final hl6 c(int i) {
        hl6 hl6Var;
        ml6 ml6Var;
        int i2 = 0;
        while (true) {
            ev evVar = this.c;
            if (i2 >= evVar.getChildCount()) {
                return null;
            }
            View childAt = evVar.getChildAt(i2);
            if ((childAt instanceof hl6) && (ml6Var = (hl6Var = (hl6) childAt).O) != null && ml6Var.a == i) {
                return hl6Var;
            }
            i2++;
        }
    }

    public final int d(long j) {
        return ((Integer) Map.-EL.getOrDefault(this.w, Long.valueOf(j), 0)).intValue();
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.I2) {
            int i3 = 0;
            long longValue = ((Long) objArr[0]).longValue();
            TLObject tLObject = (TLObject) objArr[1];
            boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
            if (tLObject instanceof TL_update.TL_updateGroupCallMessage) {
                TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) tLObject;
                TLRPC.InputGroupCall inputGroupCall = this.S;
                if (inputGroupCall == null || inputGroupCall.id != longValue) {
                    return;
                }
                TLRPC.GroupCallMessage groupCallMessage = tL_updateGroupCallMessage.message;
                int i4 = groupCallMessage.date;
                int i5 = groupCallMessage.id;
                boolean z = groupCallMessage.from_admin;
                long n = gl3.n(groupCallMessage.from_id);
                TLRPC.GroupCallMessage groupCallMessage2 = tL_updateGroupCallMessage.message;
                k(i4, i5, z, n, groupCallMessage2.message, groupCallMessage2.paid_message_stars, booleanValue);
                return;
            }
            if (tLObject instanceof TL_update.TL_updateDeleteGroupCallMessages) {
                TL_update.TL_updateDeleteGroupCallMessages tL_updateDeleteGroupCallMessages = (TL_update.TL_updateDeleteGroupCallMessages) tLObject;
                TLRPC.InputGroupCall inputGroupCall2 = this.S;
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
        ev evVar = this.c;
        if (view != evVar) {
            return super.drawChild(canvas, view, j);
        }
        if (evVar.getAlpha() <= 0.0f) {
            return true;
        }
        float max = Math.max(0.0f, this.O - evVar.getTop()) + evVar.getY();
        canvas.saveLayerAlpha(evVar.getX(), evVar.getY(), evVar.getX() + evVar.getWidth(), evVar.getY() + evVar.getHeight(), v18.d4, 31);
        canvas.save();
        canvas.translate(0.0f, Math.min((evVar.getY() + evVar.getHeight()) - max, getListViewTop()) * (1.0f - evVar.getAlpha()));
        canvas.clipRect(0.0f, max, getWidth(), getHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        RectF rectF = cm.P;
        rectF.set(0.0f, max, getWidth(), cm.M(12.0f) + max);
        re3 re3Var = this.M;
        re3Var.n(canvas, rectF, 1, 1.0f);
        rectF.set(0.0f, (evVar.getY() + evVar.getHeight()) - cm.M(12.0f), getWidth(), evVar.getHeight() + evVar.getBottom());
        re3Var.n(canvas, rectF, 3, 1.0f);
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
            return j == ztc.h(i).e();
        }
        wl6 wl6Var = this.T;
        if (wl6Var == null || (inputGroupCall = this.S) == null || inputGroupCall.id != wl6Var.j() || (groupCall = this.T.s) == null || !groupCall.creator) {
            return dg2.w(14, ep7.s1(i).M0(Long.valueOf(-this.Q)));
        }
        return true;
    }

    public final Integer f(Long l) {
        this.h0.run();
        this.V = l.longValue();
        w41 I = new d51(this.b, new y93()).I(R.raw.stars_topup, getStarsToastTitle(), getStarsToastSubtitle());
        boolean z = false;
        I.s = false;
        I.k(true);
        this.V = 0L;
        this.W = true;
        int n = n(new TLRPC.TL_textWithEntities(), l.longValue());
        wl6 wl6Var = this.T;
        long m = wl6Var != null ? wl6Var.m() : 0L;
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
        ev evVar = this.c;
        int height = evVar.getHeight();
        for (int i = 0; i < evVar.getChildCount(); i++) {
            height = Math.min(evVar.getChildAt(i).getTop(), height);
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
        wl6 wl6Var = this.T;
        long m = wl6Var == null ? 0L : wl6Var.m();
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i >= arrayList.size()) {
                return i2;
            }
            ml6 ml6Var = (ml6) arrayList.get(i);
            int i3 = ml6Var.a;
            if (i3 >= 0 && i3 > this.J && (ml6Var.b || !ml6Var.e || ml6Var.g >= m)) {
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
        long e = ztc.h(this.R).e();
        TLRPC.Peer defaultSendAs = getDefaultSendAs();
        if (defaultSendAs != null) {
            e = gl3.n(defaultSendAs);
        }
        x93 x93Var = new x93((byte) 1);
        whb whbVar = new whb(getContext(), this.R, this.Q, null, null, arrayList, !z, true, e, x93Var);
        mk8 mk8Var = (mk8) this;
        whbVar.I1 = mk8Var;
        whbVar.K1 = new wk6(mk8Var);
        whbVar.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k(int i, int i2, boolean z, long j, TLRPC.TL_textWithEntities tL_textWithEntities, long j2, boolean z2) {
        long j3;
        int i3;
        TL_phone.groupCallDonor groupcalldonor;
        nl6 nl6Var;
        Object[] objArr;
        Object[] objArr2 = 0;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i4 >= arrayList.size()) {
                int i5 = this.R;
                int currentTime = ConnectionsManager.getInstance(i5).getCurrentTime();
                ml6 ml6Var = new ml6();
                ml6Var.d = i;
                ml6Var.b = z;
                ml6Var.c = j;
                ml6Var.f = tL_textWithEntities;
                ml6Var.g = j2;
                ml6Var.a = i2;
                ml6Var.e = TextUtils.isEmpty(tL_textWithEntities.text);
                int b = ir5.b(i5, (int) ml6Var.g, 0);
                long j4 = ml6Var.g;
                long j5 = 0;
                ArrayList arrayList2 = this.s;
                if (j4 <= 0 || b <= 0 || currentTime - ml6Var.d > b) {
                    j3 = 0;
                } else {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= arrayList2.size()) {
                            j3 = j5;
                            nl6Var = null;
                            break;
                        }
                        j3 = j5;
                        if (((nl6) arrayList2.get(i6)).b == j) {
                            nl6Var = (nl6) arrayList2.get(i6);
                            break;
                        } else {
                            i6++;
                            j5 = j3;
                        }
                    }
                    if (nl6Var == null) {
                        nl6Var = new nl6();
                        ArrayList arrayList3 = new ArrayList();
                        nl6Var.f = arrayList3;
                        nl6Var.a = i5;
                        nl6Var.b = j;
                        arrayList3.add(ml6Var);
                        arrayList2.add(0, nl6Var);
                        objArr = true;
                    } else {
                        nl6Var.f.add(ml6Var);
                        this.f.m1();
                        objArr = false;
                    }
                    nl6Var.c();
                    t(true);
                    l();
                    Collections.sort(arrayList2, new al6(this, objArr2 == true ? 1 : 0));
                    if (!z2) {
                        this.n.O(true);
                    }
                    if (objArr != false) {
                        this.h.m0(0);
                    }
                }
                if (!z2 && ml6Var.e) {
                    long j6 = ml6Var.g;
                    if (j6 > j3) {
                        this.U += j6;
                        i();
                    }
                }
                if (ml6Var.a >= 0) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (ml6Var.a < ((ml6) arrayList.get(size)).a) {
                            i3 = size + 1;
                            break;
                        }
                    }
                }
                i3 = 0;
                arrayList.add(i3, ml6Var);
                if (!z2) {
                    if (arrayList.size() > 2000) {
                        arrayList.subList(2000, arrayList.size()).clear();
                    }
                    this.e.O(true);
                }
                if (i3 <= 0 && !z2 && (!this.c.canScrollVertically(1) || ml6Var.a < 0)) {
                    this.d.g1(0, cm.M(100.0f));
                    int i7 = ml6Var.a;
                    if (i7 > 0) {
                        this.J = i7;
                    }
                }
                invalidate();
                mk8 mk8Var = (mk8) this;
                sq2 sq2Var = mk8Var.m0.B1;
                if (sq2Var != null) {
                    sq2Var.setCount(mk8Var.getUnreadMessagesCount());
                }
                if (!z2 && i2 > 0 && ml6Var.g > j3) {
                    int i8 = 0;
                    while (true) {
                        if (i8 >= this.a0.size()) {
                            groupcalldonor = null;
                            break;
                        } else {
                            if (gl3.n(((TL_phone.groupCallDonor) this.a0.get(i8)).peer_id) == ml6Var.c) {
                                groupcalldonor = (TL_phone.groupCallDonor) this.a0.get(i8);
                                break;
                            }
                            i8++;
                        }
                    }
                    if (groupcalldonor == null) {
                        groupcalldonor = new TL_phone.groupCallDonor();
                        groupcalldonor.my = ztc.h(i5).e() == ml6Var.c;
                        groupcalldonor.peer_id = ep7.s1(i5).y1(ml6Var.c);
                        groupcalldonor.stars = j3;
                        for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                            if (((nl6) arrayList2.get(i9)).b == ml6Var.c) {
                                ((nl6) arrayList2.get(i9)).b();
                                groupcalldonor.stars += ((nl6) arrayList2.get(i9)).d;
                            }
                        }
                        this.a0.add(groupcalldonor);
                    }
                    long j7 = groupcalldonor.stars;
                    long j8 = ml6Var.g;
                    long j9 = j7 + j8;
                    groupcalldonor.stars = j9;
                    h((int) j9, (int) j8, ml6Var.c);
                }
                s();
                if (z2) {
                    xk6 xk6Var = this.k0;
                    cm.r(xk6Var);
                    cm.g3(xk6Var, 100L);
                }
                wl6 wl6Var = this.T;
                if (wl6Var != null) {
                    wl6Var.O = arrayList;
                    wl6Var.P = arrayList2;
                    return;
                }
                return;
            }
            if (((ml6) arrayList.get(i4)).a == i2) {
                return;
            } else {
                i4++;
            }
        }
    }

    public final void l() {
        int i;
        nd6 nd6Var = this.I;
        if (nd6Var != null) {
            cm.r(nd6Var);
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
            nl6 nl6Var = (nl6) obj;
            ArrayList arrayList2 = nl6Var.f;
            int size2 = arrayList2.size();
            int i3 = 0;
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                ml6 ml6Var = (ml6) obj2;
                long j2 = ml6Var.g;
                if (j2 > 0) {
                    i = currentTime;
                    i3 = Math.max(i3, ir5.b(nl6Var.a, (int) j2, 0) + ml6Var.d);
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
        nd6 nd6Var2 = new nd6(this, (byte) 5);
        this.I = nd6Var2;
        cm.g3(nd6Var2, j);
    }

    public final int m(final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final long j2) {
        int i;
        boolean z;
        TL_phone.groupCallDonor groupcalldonor;
        int i2 = this.R;
        final int i3 = ztc.h(i2).i();
        final TL_phone.sendGroupCallMessage sendgroupcallmessage = new TL_phone.sendGroupCallMessage();
        sendgroupcallmessage.call = this.S;
        sendgroupcallmessage.message = tL_textWithEntities;
        if (j2 > 0) {
            sendgroupcallmessage.flags |= 1;
            sendgroupcallmessage.allow_paid_stars = j2;
        }
        sendgroupcallmessage.random_id = Utilities.b.nextLong();
        sendgroupcallmessage.flags |= 2;
        sendgroupcallmessage.send_as = ep7.s1(i2).j1(j);
        ConnectionsManager.getInstance(ztc.w0).sendRequest(sendgroupcallmessage, new RequestDelegate() { // from class: zk6
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                boolean z2 = tLObject instanceof TLRPC.Updates;
                ol6 ol6Var = ol6.this;
                int i4 = i3;
                if (!z2) {
                    if (tL_error != null) {
                        cm.f3(new of2(ol6Var, i4, tL_error, j2, j, tL_textWithEntities));
                        return;
                    }
                    return;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                ArrayList z0 = ep7.z0(updates, TL_update.TL_updateMessageID.class);
                int size = z0.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = z0.get(i5);
                    i5++;
                    TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) obj;
                    if (sendgroupcallmessage.random_id == tL_updateMessageID.random_id) {
                        int i6 = tL_updateMessageID.id;
                        ArrayList arrayList = ol6Var.r;
                        int size2 = arrayList.size();
                        int i7 = 0;
                        while (true) {
                            if (i7 < size2) {
                                Object obj2 = arrayList.get(i7);
                                i7++;
                                ml6 ml6Var = (ml6) obj2;
                                if (ml6Var.a == i4) {
                                    ml6Var.a = i6;
                                    break;
                                }
                            }
                        }
                    }
                }
                ep7.s1(ol6Var.R).Z3(updates, false);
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
                groupcalldonor2.peer_id = ep7.s1(i2).y1(j);
                groupcalldonor2.stars = j2;
                this.a0.add(groupcalldonor2);
            }
        }
        int currentTime = ConnectionsManager.getInstance(ztc.w0).getCurrentTime();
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
        w41 w41Var = this.d0;
        xk6 xk6Var = this.h0;
        byte b = 0;
        if (w41Var == null || !w41Var.m) {
            y93 y93Var = new y93();
            q41 q41Var = new q41(getContext(), y93Var);
            this.e0 = q41Var;
            q41Var.a.f(R.raw.stars_topup, 32, 32, null);
            this.e0.b.setText(getStarsToastTitle());
            u41 u41Var = new u41(y93Var, getContext(), true, false);
            this.f0 = u41Var;
            u41Var.e(on6.M0(2131744547, null));
            this.f0.b = new xk6((mk8) this, b);
            p41 p41Var = new p41(getContext(), y93Var);
            this.g0 = p41Var;
            p41Var.b = 5000L;
            p41Var.setColor(j6c.u0(j6c.pj, y93Var));
            this.f0.addView(this.g0, zdf.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
            this.f0.e.setPadding(cm.M(12.0f), cm.M(8.0f), cm.M(30.0f), cm.M(8.0f));
            this.e0.setButton(this.f0);
            w41 f = w41.f(this.b, this.e0, -1);
            this.d0 = f;
            f.s = false;
            f.k(true);
            this.d0.w = xk6Var;
        }
        this.V++;
        g(getDefaultPeerId());
        h(getTotalMyStars(), (int) this.V, getDefaultPeerId());
        this.e0.b.setText(getStarsToastTitle());
        this.e0.c.setText(getStarsToastSubtitle());
        this.g0.b = 5000L;
        cm.r(xk6Var);
        cm.g3(xk6Var, 5000L);
        long j = this.V;
        ea8 ea8Var = ((mk8) this).m0.D1;
        da8 da8Var = ea8Var.a;
        da8Var.c(ea8Var);
        if (da8Var.s) {
            da8Var.s = false;
            da8Var.a(1.0f, null);
        }
        ArrayList arrayList = da8Var.e;
        while (arrayList.size() > 4) {
            ((bi9) arrayList.remove(0)).y(true);
        }
        int[] iArr = da8Var.f;
        bi9 bi9Var = new bi9(iArr[Utilities.c.nextInt(iArr.length)], cm.M(70.0f), cm.M(70.0f));
        bi9Var.N(da8Var);
        bi9Var.F(true);
        bi9Var.G(0);
        bi9Var.start();
        arrayList.add(bi9Var);
        da8Var.invalidate();
        jo joVar = da8Var.c;
        joVar.a();
        joVar.t("+".concat(on6.E(j, ',')), true, true);
        ba8 ba8Var = da8Var.d;
        cm.r(ba8Var);
        cm.g3(ba8Var, 1500L);
        ea8Var.getLocationInWindow(ea8Var.J);
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - ea8Var.H;
        float f2 = ea8Var.I;
        if (j2 < 100) {
            ea8Var.I = f2 + 0.5f;
        } else {
            ea8Var.I = Utilities.i(1.0f - ((j2 - 100) / 200.0f), 1.0f, 0.0f) * f2;
            LaunchActivity.a0((ea8Var.getWidth() / 2.0f) + r0[0], (ea8Var.getHeight() / 2.0f) + r0[1], Utilities.i(ea8Var.I, 0.9f, 0.3f));
            ea8Var.I = 0.0f;
            ea8Var.H = currentTimeMillis;
        }
        i();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        setAllowTouches(true);
        super.onAttachedToWindow();
        if (this.S != null) {
            xk6 xk6Var = this.c0;
            cm.r(xk6Var);
            cm.f3(xk6Var);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.S != null) {
            cm.r(this.c0);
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
        int i = v18.I2;
        int i2 = this.R;
        if (inputGroupCall3 != null) {
            v18.f(i2).n(this, i);
        }
        this.Q = j;
        this.S = inputGroupCall;
        if (inputGroupCall != null) {
            v18.f(i2).b(this, i);
        }
        if (z) {
            this.h0.run();
            xk6 xk6Var = this.c0;
            if (inputGroupCall == null) {
                cm.r(xk6Var);
                return z;
            }
            xk6Var.run();
        }
        return z;
    }

    public final float r() {
        return Math.max(Math.max(0.0f, this.O - r0.getTop()), getListViewContentTop()) + this.c.getY();
    }

    public final void s() {
        ll6 ll6Var;
        nl6 nl6Var;
        hl6 hl6Var;
        ml6 ml6Var;
        HashMap hashMap = this.w;
        hashMap.clear();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.a0;
        if (arrayList2 != null) {
            arrayList.addAll(arrayList2);
        }
        Collections.sort(arrayList, new a43((byte) 29));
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
                hashMap.put(Long.valueOf(gl3.n(groupcalldonor.peer_id)), Integer.valueOf(i3));
            }
        }
        int i6 = 0;
        while (true) {
            ev evVar = this.c;
            if (i6 >= evVar.getChildCount()) {
                break;
            }
            View childAt = evVar.getChildAt(i6);
            if ((childAt instanceof hl6) && (ml6Var = (hl6Var = (hl6) childAt).O) != null) {
                int d = d(ml6Var.c);
                ml6 ml6Var2 = hl6Var.O;
                if (d != ml6Var2.h) {
                    ml6Var2.h = d;
                    hl6Var.set(ml6Var2);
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
            ml6 ml6Var3 = (ml6) arrayList3.get(i7);
            int d2 = d(ml6Var3.c);
            if (d2 != ml6Var3.h) {
                ml6Var3.h = d2;
            }
            i7++;
        }
        int i8 = 0;
        while (true) {
            a7c a7cVar = this.f;
            if (i8 >= a7cVar.getChildCount()) {
                break;
            }
            View childAt2 = a7cVar.getChildAt(i8);
            if ((childAt2 instanceof ll6) && (nl6Var = (ll6Var = (ll6) childAt2).f) != null) {
                int d3 = d(nl6Var.b);
                nl6 nl6Var2 = ll6Var.f;
                if (d3 != nl6Var2.e) {
                    nl6Var2.e = d3;
                    ll6Var.set(nl6Var2);
                }
            }
            i8++;
        }
        while (true) {
            ArrayList arrayList4 = this.s;
            if (i >= arrayList4.size()) {
                return;
            }
            nl6 nl6Var3 = (nl6) arrayList4.get(i);
            int d4 = d(nl6Var3.b);
            if (d4 != nl6Var3.e) {
                nl6Var3.e = d4;
            }
            i++;
        }
    }

    public void setAllowTouches(boolean z) {
        this.K = z;
    }

    public void setLivePlayer(wl6 wl6Var) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        byte b = 0;
        boolean z = this.T == null;
        this.T = wl6Var;
        if (!z || wl6Var == null || (arrayList = wl6Var.O) == null || (arrayList2 = wl6Var.P) == null || arrayList == (arrayList3 = this.r) || arrayList2 == (arrayList4 = this.s) || !arrayList3.isEmpty() || !arrayList4.isEmpty()) {
            return;
        }
        arrayList3.addAll(wl6Var.O);
        arrayList4.addAll(wl6Var.P);
        this.e.O(true);
        ConnectionsManager.getInstance(this.R).getCurrentTime();
        Collections.sort(arrayList4, new al6(this, b));
        this.n.O(true);
        t(false);
    }

    public final void t(boolean z) {
        byte b = 1;
        ArrayList arrayList = this.s;
        if (z && this.N == (!arrayList.isEmpty())) {
            return;
        }
        boolean isEmpty = arrayList.isEmpty();
        this.N = !isEmpty;
        a7c a7cVar = this.f;
        ev evVar = this.c;
        if (z) {
            ViewPropertyAnimator translationY = evVar.animate().translationY(this.N ? 0.0f : cm.M(35.0f));
            i83 i83Var = i83.h;
            translationY.setInterpolator(i83Var).setUpdateListener(new yk6(this, b)).setDuration(420L).start();
            a7cVar.animate().translationY(this.N ? 0.0f : cm.M(35.0f)).alpha(this.N ? 1.0f : 0.0f).setInterpolator(i83Var).setDuration(420L).start();
            return;
        }
        evVar.setTranslationY(!isEmpty ? 0.0f : cm.M(35.0f));
        a7cVar.setTranslationY(this.N ? 0.0f : cm.M(35.0f));
        a7cVar.setAlpha(this.N ? 1.0f : 0.0f);
        invalidate();
    }
}
