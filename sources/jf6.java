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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public abstract class jf6 extends FrameLayout implements nu7 {
    public boolean E;
    public s76 F;
    public int G;
    public boolean H;
    public long I;
    public final wo3 J;
    public boolean K;
    public float L;
    public float M;
    public long N;
    public final int O;
    public TLRPC.InputGroupCall P;
    public rf6 Q;
    public long R;
    public long S;
    public boolean T;
    public ArrayList U;
    public boolean V;
    public final se6 W;
    public final View a;
    public e41 a0;
    public final FrameLayout b;
    public y31 b0;
    public final bv c;
    public c41 c0;
    public final pa6 d;
    public x31 d0;
    public final yb e;
    public final se6 e0;
    public final zwb f;
    public ValueAnimator f0;
    public boolean g0;
    public final pa6 h;
    public final se6 h0;
    public final rhc n;
    public final ArrayList r;
    public final ArrayList s;
    public final HashMap w;
    public long x;
    public int y;

    public jf6(Context context, ukb ukbVar, jkb jkbVar, View view, FrameLayout frameLayout) {
        super(context);
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = new HashMap();
        this.G = -1;
        final byte b = 1;
        this.H = true;
        this.J = new wo3((byte) 8);
        int i = djc.t0;
        this.O = i;
        this.U = new ArrayList();
        final nc8 nc8Var = (nc8) this;
        this.W = new se6(nc8Var, b);
        byte b2 = 2;
        this.e0 = new se6(nc8Var, b2);
        final byte b3 = 0;
        this.g0 = false;
        this.h0 = new se6(nc8Var, (byte) 3);
        this.a = view;
        this.b = frameLayout;
        view.setAlpha(0.5f);
        bv bvVar = new bv((byte) 25, context, (Object) nc8Var);
        this.c = bvVar;
        bvVar.setWillNotDraw(false);
        pa6 pa6Var = new pa6(1, true);
        this.d = pa6Var;
        bvVar.setLayoutManager(pa6Var);
        yb ybVar = new yb(nc8Var, bvVar, context, i, new qkc() { // from class: qe6
            @Override // qkc
            public final void a(Object obj, Object obj2) {
                byte b4 = b3;
                int i2 = 0;
                nc8 nc8Var2 = nc8Var;
                ArrayList arrayList = (ArrayList) obj;
                switch (b4) {
                    case 0:
                        ArrayList arrayList2 = nc8Var2.r;
                        rf6 rf6Var = nc8Var2.Q;
                        long m = rf6Var == null ? 0L : rf6Var.m();
                        nc8Var2.I = m;
                        while (i2 < arrayList2.size()) {
                            hf6 hf6Var = (hf6) arrayList2.get(i2);
                            if (hf6Var.b || !hf6Var.e || hf6Var.g >= m) {
                                int i3 = bf6.b;
                                ggc L = ggc.L(bf6.class);
                                L.H = hf6Var;
                                arrayList.add(L);
                            }
                            i2++;
                        }
                        break;
                    default:
                        ArrayList arrayList3 = nc8Var2.s;
                        while (i2 < arrayList3.size()) {
                            if6 if6Var = (if6) arrayList3.get(i2);
                            int i4 = ff6.b;
                            ggc L2 = ggc.L(ff6.class);
                            L2.H = if6Var;
                            arrayList.add(L2);
                            i2++;
                        }
                        break;
                }
            }
        }, new e83(), (byte) 2);
        this.e = ybVar;
        bvVar.setAdapter(ybVar);
        ybVar.r = false;
        bvVar.setPadding(am.M(8.0f), am.M(7.5f), am.M(8.0f), am.M(7.5f));
        bvVar.setClipToPadding(false);
        addView(bvVar, b1f.d(-1, -1.0f, 87, 0.0f, 0.0f, 0.0f, 34.0f));
        bvVar.setOnItemClickListener(new hs(nc8Var, jkbVar, ukbVar, b2));
        we6 we6Var = new we6(nc8Var);
        we6Var.m = false;
        we6Var.C = false;
        r63 r63Var = r63.h;
        we6Var.o(r63Var);
        we6Var.n(280L);
        we6Var.D = (byte) 14;
        bvVar.setItemAnimator(we6Var);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.msg_arrowright);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setRotation(90.0f);
        imageView.setBackground(jwb.f0(1090519039, 1, -1));
        imageView.setOnClickListener(new tf5(nc8Var, (byte) 22));
        zwb zwbVar = new zwb(context, null, (byte) 8);
        this.f = zwbVar;
        zwbVar.setWillNotDraw(false);
        pa6 pa6Var2 = new pa6(0, false);
        this.h = pa6Var2;
        zwbVar.setLayoutManager(pa6Var2);
        rhc rhcVar = new rhc(zwbVar, context, i, 0, false, new qkc() { // from class: qe6
            @Override // qkc
            public final void a(Object obj, Object obj2) {
                byte b4 = b;
                int i2 = 0;
                nc8 nc8Var2 = nc8Var;
                ArrayList arrayList = (ArrayList) obj;
                switch (b4) {
                    case 0:
                        ArrayList arrayList2 = nc8Var2.r;
                        rf6 rf6Var = nc8Var2.Q;
                        long m = rf6Var == null ? 0L : rf6Var.m();
                        nc8Var2.I = m;
                        while (i2 < arrayList2.size()) {
                            hf6 hf6Var = (hf6) arrayList2.get(i2);
                            if (hf6Var.b || !hf6Var.e || hf6Var.g >= m) {
                                int i3 = bf6.b;
                                ggc L = ggc.L(bf6.class);
                                L.H = hf6Var;
                                arrayList.add(L);
                            }
                            i2++;
                        }
                        break;
                    default:
                        ArrayList arrayList3 = nc8Var2.s;
                        while (i2 < arrayList3.size()) {
                            if6 if6Var = (if6) arrayList3.get(i2);
                            int i4 = ff6.b;
                            ggc L2 = ggc.L(ff6.class);
                            L2.H = if6Var;
                            arrayList.add(L2);
                            i2++;
                        }
                        break;
                }
            }
        }, null);
        this.n = rhcVar;
        zwbVar.setAdapter(rhcVar);
        rhcVar.r = false;
        zwbVar.setPadding(am.M(8.0f), 0, am.M(8.0f), 0);
        zwbVar.setClipToPadding(false);
        addView(zwbVar, b1f.d(-1, 26.0f, 87, 0.0f, 0.0f, 0.0f, 9.66f));
        zwbVar.setOnItemClickListener(new re6(nc8Var));
        xe6 xe6Var = new xe6();
        xe6Var.m = false;
        xe6Var.C = false;
        xe6Var.o(r63Var);
        xe6Var.n(350L);
        zwbVar.setItemAnimator(xe6Var);
        t(false);
    }

    private long getDefaultPeerId() {
        TLRPC.Peer defaultSendAs = getDefaultSendAs();
        rf6 rf6Var = this.Q;
        if (rf6Var != null && rf6Var.o()) {
            if (this.Q.s == null ? false : !r1.messages_enabled) {
                return this.N;
            }
        }
        return defaultSendAs == null ? djc.h(this.O).e() : fi3.n(defaultSendAs);
    }

    private int getListViewTop() {
        bv bvVar = this.c;
        int height = bvVar.getHeight();
        for (int i = 0; i < bvVar.getChildCount(); i++) {
            height = Math.min(bvVar.getChildAt(i).getTop(), height);
        }
        return bvVar.getHeight() - height;
    }

    private CharSequence getStarsToastSubtitle() {
        return am.V2(jh6.H(',', "PaidMessageSentSubtitle", Math.max(0, (int) this.S)));
    }

    private String getStarsToastTitle() {
        return jh6.M0(2131744601, null);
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
        i28 i28Var = ((nc8) this).j0.z1;
        h28 h28Var = i28Var.a;
        h28Var.c(i28Var);
        h28Var.b();
        i();
    }

    public final void b(int i) {
        ArrayList arrayList;
        hf6 hf6Var;
        ArrayList arrayList2;
        boolean z;
        byte b = 0;
        int i2 = 0;
        while (true) {
            arrayList = this.r;
            if (i2 >= arrayList.size()) {
                i2 = -1;
                hf6Var = null;
                break;
            } else {
                if (((hf6) arrayList.get(i2)).a == i) {
                    hf6Var = (hf6) arrayList.get(i2);
                    break;
                }
                i2++;
            }
        }
        if (hf6Var != null) {
            if (hf6Var.a < 0 && hf6Var.e) {
                long j = hf6Var.g;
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
                if (((if6) arrayList2.get(i3)).f.contains(hf6Var)) {
                    ((if6) arrayList2.get(i3)).f.remove(hf6Var);
                    if (((if6) arrayList2.get(i3)).f.isEmpty()) {
                        arrayList2.remove(i3);
                        z = true;
                    } else {
                        ((if6) arrayList2.get(i3)).c();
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
                Collections.sort(arrayList2, new ve6(this, b));
                this.n.O(true);
                s();
                t(true);
            }
        }
    }

    public final cf6 c(int i) {
        cf6 cf6Var;
        hf6 hf6Var;
        int i2 = 0;
        while (true) {
            bv bvVar = this.c;
            if (i2 >= bvVar.getChildCount()) {
                return null;
            }
            View childAt = bvVar.getChildAt(i2);
            if ((childAt instanceof cf6) && (hf6Var = (cf6Var = (cf6) childAt).L) != null && hf6Var.a == i) {
                return cf6Var;
            }
            i2++;
        }
    }

    public final int d(long j) {
        return ((Integer) Map.-EL.getOrDefault(this.w, Long.valueOf(j), 0)).intValue();
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.I2) {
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
                long n = fi3.n(groupCallMessage.from_id);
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
        bv bvVar = this.c;
        if (view != bvVar) {
            return super.drawChild(canvas, view, j);
        }
        if (bvVar.getAlpha() <= 0.0f) {
            return true;
        }
        float max = Math.max(0.0f, this.L - bvVar.getTop()) + bvVar.getY();
        canvas.saveLayerAlpha(bvVar.getX(), bvVar.getY(), bvVar.getX() + bvVar.getWidth(), bvVar.getY() + bvVar.getHeight(), ru7.d4, 31);
        canvas.save();
        canvas.translate(0.0f, Math.min((bvVar.getY() + bvVar.getHeight()) - max, getListViewTop()) * (1.0f - bvVar.getAlpha()));
        canvas.clipRect(0.0f, max, getWidth(), getHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        RectF rectF = am.P;
        rectF.set(0.0f, max, getWidth(), am.M(12.0f) + max);
        wo3 wo3Var = this.J;
        wo3Var.r(canvas, rectF, 1, 1.0f);
        rectF.set(0.0f, (bvVar.getY() + bvVar.getHeight()) - am.M(12.0f), getWidth(), bvVar.getHeight() + bvVar.getBottom());
        wo3Var.r(canvas, rectF, 3, 1.0f);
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
            return j == djc.h(i).e();
        }
        rf6 rf6Var = this.Q;
        if (rf6Var == null || (inputGroupCall = this.P) == null || inputGroupCall.id != rf6Var.j() || (groupCall = this.Q.s) == null || !groupCall.creator) {
            return ve2.w(14, li7.s1(i).M0(Long.valueOf(-this.N)));
        }
        return true;
    }

    public final Integer f(Long l) {
        this.e0.run();
        this.S = l.longValue();
        e41 I = new m41(this.b, new e83()).I(R.raw.stars_topup, getStarsToastTitle(), getStarsToastSubtitle());
        boolean z = false;
        I.s = false;
        I.k(true);
        this.S = 0L;
        this.T = true;
        int n = n(new TLRPC.TL_textWithEntities(), l.longValue());
        rf6 rf6Var = this.Q;
        long m = rf6Var != null ? rf6Var.m() : 0L;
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
        bv bvVar = this.c;
        int height = bvVar.getHeight();
        for (int i = 0; i < bvVar.getChildCount(); i++) {
            height = Math.min(bvVar.getChildAt(i).getTop(), height);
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
        rf6 rf6Var = this.Q;
        long m = rf6Var == null ? 0L : rf6Var.m();
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i >= arrayList.size()) {
                return i2;
            }
            hf6 hf6Var = (hf6) arrayList.get(i);
            int i3 = hf6Var.a;
            if (i3 >= 0 && i3 > this.G && (hf6Var.b || !hf6Var.e || hf6Var.g >= m)) {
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
        long e = djc.h(this.O).e();
        TLRPC.Peer defaultSendAs = getDefaultSendAs();
        if (defaultSendAs != null) {
            e = fi3.n(defaultSendAs);
        }
        d83 d83Var = new d83((byte) 1);
        k8b k8bVar = new k8b(getContext(), this.O, this.N, null, null, arrayList, !z, true, e, d83Var);
        nc8 nc8Var = (nc8) this;
        k8bVar.F1 = nc8Var;
        k8bVar.H1 = new re6(nc8Var);
        k8bVar.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k(int i, int i2, boolean z, long j, TLRPC.TL_textWithEntities tL_textWithEntities, long j2, boolean z2) {
        long j3;
        int i3;
        TL_phone.groupCallDonor groupcalldonor;
        if6 if6Var;
        Object[] objArr;
        Object[] objArr2 = 0;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i4 >= arrayList.size()) {
                int i5 = this.O;
                int currentTime = ConnectionsManager.getInstance(i5).getCurrentTime();
                hf6 hf6Var = new hf6();
                hf6Var.d = i;
                hf6Var.b = z;
                hf6Var.c = j;
                hf6Var.f = tL_textWithEntities;
                hf6Var.g = j2;
                hf6Var.a = i2;
                hf6Var.e = TextUtils.isEmpty(tL_textWithEntities.text);
                int b = ql5.b(i5, (int) hf6Var.g, 0);
                long j4 = hf6Var.g;
                long j5 = 0;
                ArrayList arrayList2 = this.s;
                if (j4 <= 0 || b <= 0 || currentTime - hf6Var.d > b) {
                    j3 = 0;
                } else {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= arrayList2.size()) {
                            j3 = j5;
                            if6Var = null;
                            break;
                        }
                        j3 = j5;
                        if (((if6) arrayList2.get(i6)).b == j) {
                            if6Var = (if6) arrayList2.get(i6);
                            break;
                        } else {
                            i6++;
                            j5 = j3;
                        }
                    }
                    if (if6Var == null) {
                        if6Var = new if6();
                        ArrayList arrayList3 = new ArrayList();
                        if6Var.f = arrayList3;
                        if6Var.a = i5;
                        if6Var.b = j;
                        arrayList3.add(hf6Var);
                        arrayList2.add(0, if6Var);
                        objArr = true;
                    } else {
                        if6Var.f.add(hf6Var);
                        this.f.m1();
                        objArr = false;
                    }
                    if6Var.c();
                    t(true);
                    l();
                    Collections.sort(arrayList2, new ve6(this, objArr2 == true ? 1 : 0));
                    if (!z2) {
                        this.n.O(true);
                    }
                    if (objArr != false) {
                        this.h.m0(0);
                    }
                }
                if (!z2 && hf6Var.e) {
                    long j6 = hf6Var.g;
                    if (j6 > j3) {
                        this.R += j6;
                        i();
                    }
                }
                if (hf6Var.a >= 0) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (hf6Var.a < ((hf6) arrayList.get(size)).a) {
                            i3 = size + 1;
                            break;
                        }
                    }
                }
                i3 = 0;
                arrayList.add(i3, hf6Var);
                if (!z2) {
                    if (arrayList.size() > 2000) {
                        arrayList.subList(2000, arrayList.size()).clear();
                    }
                    this.e.O(true);
                }
                if (i3 <= 0 && !z2 && (!this.c.canScrollVertically(1) || hf6Var.a < 0)) {
                    this.d.g1(0, am.M(100.0f));
                    int i7 = hf6Var.a;
                    if (i7 > 0) {
                        this.G = i7;
                    }
                }
                invalidate();
                nc8 nc8Var = (nc8) this;
                cp2 cp2Var = nc8Var.j0.x1;
                if (cp2Var != null) {
                    cp2Var.setCount(nc8Var.getUnreadMessagesCount());
                }
                if (!z2 && i2 > 0 && hf6Var.g > j3) {
                    int i8 = 0;
                    while (true) {
                        if (i8 >= this.U.size()) {
                            groupcalldonor = null;
                            break;
                        } else {
                            if (fi3.n(((TL_phone.groupCallDonor) this.U.get(i8)).peer_id) == hf6Var.c) {
                                groupcalldonor = (TL_phone.groupCallDonor) this.U.get(i8);
                                break;
                            }
                            i8++;
                        }
                    }
                    if (groupcalldonor == null) {
                        groupcalldonor = new TL_phone.groupCallDonor();
                        groupcalldonor.my = djc.h(i5).e() == hf6Var.c;
                        groupcalldonor.peer_id = li7.s1(i5).y1(hf6Var.c);
                        groupcalldonor.stars = j3;
                        for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                            if (((if6) arrayList2.get(i9)).b == hf6Var.c) {
                                ((if6) arrayList2.get(i9)).b();
                                groupcalldonor.stars += ((if6) arrayList2.get(i9)).d;
                            }
                        }
                        this.U.add(groupcalldonor);
                    }
                    long j7 = groupcalldonor.stars;
                    long j8 = hf6Var.g;
                    long j9 = j7 + j8;
                    groupcalldonor.stars = j9;
                    h((int) j9, (int) j8, hf6Var.c);
                }
                s();
                if (z2) {
                    se6 se6Var = this.h0;
                    am.r(se6Var);
                    am.g3(se6Var, 100L);
                }
                rf6 rf6Var = this.Q;
                if (rf6Var != null) {
                    rf6Var.L = arrayList;
                    rf6Var.M = arrayList2;
                    return;
                }
                return;
            }
            if (((hf6) arrayList.get(i4)).a == i2) {
                return;
            } else {
                i4++;
            }
        }
    }

    public final void l() {
        int i;
        s76 s76Var = this.F;
        if (s76Var != null) {
            am.r(s76Var);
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
            if6 if6Var = (if6) obj;
            ArrayList arrayList2 = if6Var.f;
            int size2 = arrayList2.size();
            int i3 = 0;
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                hf6 hf6Var = (hf6) obj2;
                long j2 = hf6Var.g;
                if (j2 > 0) {
                    i = currentTime;
                    i3 = Math.max(i3, ql5.b(if6Var.a, (int) j2, 0) + hf6Var.d);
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
        s76 s76Var2 = new s76(this, (byte) 5);
        this.F = s76Var2;
        am.g3(s76Var2, j);
    }

    public final int m(final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final long j2) {
        int i;
        boolean z;
        TL_phone.groupCallDonor groupcalldonor;
        int i2 = this.O;
        final int i3 = djc.h(i2).i();
        final TL_phone.sendGroupCallMessage sendgroupcallmessage = new TL_phone.sendGroupCallMessage();
        sendgroupcallmessage.call = this.P;
        sendgroupcallmessage.message = tL_textWithEntities;
        if (j2 > 0) {
            sendgroupcallmessage.flags |= 1;
            sendgroupcallmessage.allow_paid_stars = j2;
        }
        sendgroupcallmessage.random_id = Utilities.b.nextLong();
        sendgroupcallmessage.flags |= 2;
        sendgroupcallmessage.send_as = li7.s1(i2).j1(j);
        ConnectionsManager.getInstance(djc.t0).sendRequest(sendgroupcallmessage, new RequestDelegate() { // from class: te6
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                boolean z2 = tLObject instanceof TLRPC.Updates;
                jf6 jf6Var = jf6.this;
                int i4 = i3;
                if (!z2) {
                    if (tL_error != null) {
                        am.f3(new fe2(jf6Var, i4, tL_error, j2, j, tL_textWithEntities));
                        return;
                    }
                    return;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                ArrayList z0 = li7.z0(updates, TL_update.TL_updateMessageID.class);
                int size = z0.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = z0.get(i5);
                    i5++;
                    TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) obj;
                    if (sendgroupcallmessage.random_id == tL_updateMessageID.random_id) {
                        int i6 = tL_updateMessageID.id;
                        ArrayList arrayList = jf6Var.r;
                        int size2 = arrayList.size();
                        int i7 = 0;
                        while (true) {
                            if (i7 < size2) {
                                Object obj2 = arrayList.get(i7);
                                i7++;
                                hf6 hf6Var = (hf6) obj2;
                                if (hf6Var.a == i4) {
                                    hf6Var.a = i6;
                                    break;
                                }
                            }
                        }
                    }
                }
                li7.s1(jf6Var.O).Z3(updates, false);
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
                groupcalldonor2.peer_id = li7.s1(i2).y1(j);
                groupcalldonor2.stars = j2;
                this.U.add(groupcalldonor2);
            }
        }
        int currentTime = ConnectionsManager.getInstance(djc.t0).getCurrentTime();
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
        se6 se6Var = this.e0;
        byte b = 0;
        if (e41Var == null || !e41Var.m) {
            e83 e83Var = new e83();
            y31 y31Var = new y31(getContext(), e83Var);
            this.b0 = y31Var;
            y31Var.a.f(R.raw.stars_topup, 32, 32, null);
            this.b0.b.setText(getStarsToastTitle());
            c41 c41Var = new c41(e83Var, getContext(), true, false);
            this.c0 = c41Var;
            c41Var.e(jh6.M0(2131744599, null));
            this.c0.b = new se6((nc8) this, b);
            x31 x31Var = new x31(getContext(), e83Var);
            this.d0 = x31Var;
            x31Var.b = 5000L;
            x31Var.setColor(jwb.w0(jwb.vj, e83Var));
            this.c0.addView(this.d0, b1f.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
            this.c0.e.setPadding(am.M(12.0f), am.M(8.0f), am.M(30.0f), am.M(8.0f));
            this.b0.setButton(this.c0);
            e41 f = e41.f(this.b, this.b0, -1);
            this.a0 = f;
            f.s = false;
            f.k(true);
            this.a0.w = se6Var;
        }
        this.S++;
        g(getDefaultPeerId());
        h(getTotalMyStars(), (int) this.S, getDefaultPeerId());
        this.b0.b.setText(getStarsToastTitle());
        this.b0.c.setText(getStarsToastSubtitle());
        this.d0.b = 5000L;
        am.r(se6Var);
        am.g3(se6Var, 5000L);
        long j = this.S;
        i28 i28Var = ((nc8) this).j0.z1;
        h28 h28Var = i28Var.a;
        h28Var.c(i28Var);
        if (h28Var.s) {
            h28Var.s = false;
            h28Var.a(1.0f, null);
        }
        ArrayList arrayList = h28Var.e;
        while (arrayList.size() > 4) {
            ((z99) arrayList.remove(0)).y(true);
        }
        int[] iArr = h28Var.f;
        z99 z99Var = new z99(iArr[Utilities.c.nextInt(iArr.length)], am.M(70.0f), am.M(70.0f));
        z99Var.N(h28Var);
        z99Var.F(true);
        z99Var.G(0);
        z99Var.start();
        arrayList.add(z99Var);
        h28Var.invalidate();
        ho hoVar = h28Var.c;
        hoVar.a();
        hoVar.t("+".concat(jh6.E(j, ',')), true, true);
        f28 f28Var = h28Var.d;
        am.r(f28Var);
        am.g3(f28Var, 1500L);
        i28Var.getLocationInWindow(i28Var.G);
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - i28Var.E;
        float f2 = i28Var.F;
        if (j2 < 100) {
            i28Var.F = f2 + 0.5f;
        } else {
            i28Var.F = Utilities.i(1.0f - ((j2 - 100) / 200.0f), 1.0f, 0.0f) * f2;
            LaunchActivity.a0((i28Var.getWidth() / 2.0f) + r0[0], (i28Var.getHeight() / 2.0f) + r0[1], Utilities.i(i28Var.F, 0.9f, 0.3f));
            i28Var.F = 0.0f;
            i28Var.E = currentTimeMillis;
        }
        i();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        setAllowTouches(true);
        super.onAttachedToWindow();
        if (this.P != null) {
            se6 se6Var = this.W;
            am.r(se6Var);
            am.f3(se6Var);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.P != null) {
            am.r(this.W);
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
        int i = ru7.I2;
        int i2 = this.O;
        if (inputGroupCall3 != null) {
            ru7.f(i2).n(this, i);
        }
        this.N = j;
        this.P = inputGroupCall;
        if (inputGroupCall != null) {
            ru7.f(i2).b(this, i);
        }
        if (z) {
            this.e0.run();
            se6 se6Var = this.W;
            if (inputGroupCall == null) {
                am.r(se6Var);
                return z;
            }
            se6Var.run();
        }
        return z;
    }

    public final float r() {
        return Math.max(Math.max(0.0f, this.L - r0.getTop()), getListViewContentTop()) + this.c.getY();
    }

    public final void s() {
        gf6 gf6Var;
        if6 if6Var;
        cf6 cf6Var;
        hf6 hf6Var;
        HashMap hashMap = this.w;
        hashMap.clear();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.U;
        if (arrayList2 != null) {
            arrayList.addAll(arrayList2);
        }
        Collections.sort(arrayList, new j23((byte) 29));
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
                hashMap.put(Long.valueOf(fi3.n(groupcalldonor.peer_id)), Integer.valueOf(i3));
            }
        }
        int i6 = 0;
        while (true) {
            bv bvVar = this.c;
            if (i6 >= bvVar.getChildCount()) {
                break;
            }
            View childAt = bvVar.getChildAt(i6);
            if ((childAt instanceof cf6) && (hf6Var = (cf6Var = (cf6) childAt).L) != null) {
                int d = d(hf6Var.c);
                hf6 hf6Var2 = cf6Var.L;
                if (d != hf6Var2.h) {
                    hf6Var2.h = d;
                    cf6Var.set(hf6Var2);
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
            hf6 hf6Var3 = (hf6) arrayList3.get(i7);
            int d2 = d(hf6Var3.c);
            if (d2 != hf6Var3.h) {
                hf6Var3.h = d2;
            }
            i7++;
        }
        int i8 = 0;
        while (true) {
            zwb zwbVar = this.f;
            if (i8 >= zwbVar.getChildCount()) {
                break;
            }
            View childAt2 = zwbVar.getChildAt(i8);
            if ((childAt2 instanceof gf6) && (if6Var = (gf6Var = (gf6) childAt2).f) != null) {
                int d3 = d(if6Var.b);
                if6 if6Var2 = gf6Var.f;
                if (d3 != if6Var2.e) {
                    if6Var2.e = d3;
                    gf6Var.set(if6Var2);
                }
            }
            i8++;
        }
        while (true) {
            ArrayList arrayList4 = this.s;
            if (i >= arrayList4.size()) {
                return;
            }
            if6 if6Var3 = (if6) arrayList4.get(i);
            int d4 = d(if6Var3.b);
            if (d4 != if6Var3.e) {
                if6Var3.e = d4;
            }
            i++;
        }
    }

    public void setAllowTouches(boolean z) {
        this.H = z;
    }

    public void setLivePlayer(rf6 rf6Var) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        byte b = 0;
        boolean z = this.Q == null;
        this.Q = rf6Var;
        if (!z || rf6Var == null || (arrayList = rf6Var.L) == null || (arrayList2 = rf6Var.M) == null || arrayList == (arrayList3 = this.r) || arrayList2 == (arrayList4 = this.s) || !arrayList3.isEmpty() || !arrayList4.isEmpty()) {
            return;
        }
        arrayList3.addAll(rf6Var.L);
        arrayList4.addAll(rf6Var.M);
        this.e.O(true);
        ConnectionsManager.getInstance(this.O).getCurrentTime();
        Collections.sort(arrayList4, new ve6(this, b));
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
        zwb zwbVar = this.f;
        bv bvVar = this.c;
        if (z) {
            ViewPropertyAnimator translationY = bvVar.animate().translationY(this.K ? 0.0f : am.M(35.0f));
            r63 r63Var = r63.h;
            translationY.setInterpolator(r63Var).setUpdateListener(new ue6(this, (byte) 0)).setDuration(420L).start();
            zwbVar.animate().translationY(this.K ? 0.0f : am.M(35.0f)).alpha(this.K ? 1.0f : 0.0f).setInterpolator(r63Var).setDuration(420L).start();
            return;
        }
        bvVar.setTranslationY(!isEmpty ? 0.0f : am.M(35.0f));
        zwbVar.setTranslationY(this.K ? 0.0f : am.M(35.0f));
        zwbVar.setAlpha(this.K ? 1.0f : 0.0f);
        invalidate();
    }
}
