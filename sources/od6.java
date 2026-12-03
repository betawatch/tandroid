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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public abstract class od6 extends FrameLayout implements zr7 {
    public boolean E;
    public pc6 F;
    public int G;
    public boolean H;
    public long I;
    public final no3 J;
    public boolean K;
    public float L;
    public float M;
    public long N;
    public final int O;
    public TLRPC.InputGroupCall P;
    public wd6 Q;
    public long R;
    public long S;
    public boolean T;
    public ArrayList U;
    public boolean V;
    public final yc6 W;
    public final View a;
    public t31 a0;
    public final FrameLayout b;
    public n31 b0;
    public final ru c;
    public r31 c0;
    public final u86 d;
    public m31 d0;
    public final wb e;
    public final yc6 e0;
    public final mub f;
    public ValueAnimator f0;
    public boolean g0;
    public final u86 h;
    public final yc6 h0;
    public final kfc n;
    public final ArrayList r;
    public final ArrayList s;
    public final HashMap w;
    public long x;
    public int y;

    public od6(Context context, gib gibVar, vhb vhbVar, View view, FrameLayout frameLayout) {
        super(context);
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = new HashMap();
        this.G = -1;
        final byte b = 1;
        this.H = true;
        this.J = new no3((byte) 8);
        int i = xgc.t0;
        this.O = i;
        this.U = new ArrayList();
        final aa8 aa8Var = (aa8) this;
        this.W = new yc6(aa8Var, b);
        byte b2 = 2;
        this.e0 = new yc6(aa8Var, b2);
        final byte b3 = 0;
        this.g0 = false;
        this.h0 = new yc6(aa8Var, (byte) 3);
        this.a = view;
        this.b = frameLayout;
        view.setAlpha(0.5f);
        ru ruVar = new ru((byte) 24, context, (Object) aa8Var);
        this.c = ruVar;
        ruVar.setWillNotDraw(false);
        u86 u86Var = new u86(1, true);
        this.d = u86Var;
        ruVar.setLayoutManager(u86Var);
        wb wbVar = new wb(aa8Var, ruVar, context, i, new iic() { // from class: wc6
            @Override // iic
            public final void a(Object obj, Object obj2) {
                byte b4 = b3;
                int i2 = 0;
                aa8 aa8Var2 = aa8Var;
                ArrayList arrayList = (ArrayList) obj;
                switch (b4) {
                    case 0:
                        ArrayList arrayList2 = aa8Var2.r;
                        wd6 wd6Var = aa8Var2.Q;
                        long m = wd6Var == null ? 0L : wd6Var.m();
                        aa8Var2.I = m;
                        while (i2 < arrayList2.size()) {
                            md6 md6Var = (md6) arrayList2.get(i2);
                            if (md6Var.b || !md6Var.e || md6Var.g >= m) {
                                int i3 = gd6.b;
                                bec L = bec.L(gd6.class);
                                L.H = md6Var;
                                arrayList.add(L);
                            }
                            i2++;
                        }
                        break;
                    default:
                        ArrayList arrayList3 = aa8Var2.s;
                        while (i2 < arrayList3.size()) {
                            nd6 nd6Var = (nd6) arrayList3.get(i2);
                            int i4 = kd6.b;
                            bec L2 = bec.L(kd6.class);
                            L2.H = nd6Var;
                            arrayList.add(L2);
                            i2++;
                        }
                        break;
                }
            }
        }, new w73(), (byte) 2);
        this.e = wbVar;
        ruVar.setAdapter(wbVar);
        wbVar.r = false;
        ruVar.setPadding(ol.M(8.0f), ol.M(7.5f), ol.M(8.0f), ol.M(7.5f));
        ruVar.setClipToPadding(false);
        addView(ruVar, sye.d(-1, -1.0f, 87, 0.0f, 0.0f, 0.0f, 34.0f));
        ruVar.setOnItemClickListener(new ur(aa8Var, vhbVar, gibVar, b2));
        ad6 ad6Var = new ad6(aa8Var);
        ad6Var.m = false;
        ad6Var.C = false;
        j63 j63Var = j63.h;
        ad6Var.o(j63Var);
        ad6Var.n(280L);
        ad6Var.D = (byte) 14;
        ruVar.setItemAnimator(ad6Var);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.msg_arrowright);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setRotation(90.0f);
        imageView.setBackground(wtb.f0(1090519039, 1, -1));
        imageView.setOnClickListener(new me5(aa8Var, (byte) 19));
        mub mubVar = new mub(context, null, (byte) 8);
        this.f = mubVar;
        mubVar.setWillNotDraw(false);
        u86 u86Var2 = new u86(0, false);
        this.h = u86Var2;
        mubVar.setLayoutManager(u86Var2);
        kfc kfcVar = new kfc(mubVar, context, i, 0, false, new iic() { // from class: wc6
            @Override // iic
            public final void a(Object obj, Object obj2) {
                byte b4 = b;
                int i2 = 0;
                aa8 aa8Var2 = aa8Var;
                ArrayList arrayList = (ArrayList) obj;
                switch (b4) {
                    case 0:
                        ArrayList arrayList2 = aa8Var2.r;
                        wd6 wd6Var = aa8Var2.Q;
                        long m = wd6Var == null ? 0L : wd6Var.m();
                        aa8Var2.I = m;
                        while (i2 < arrayList2.size()) {
                            md6 md6Var = (md6) arrayList2.get(i2);
                            if (md6Var.b || !md6Var.e || md6Var.g >= m) {
                                int i3 = gd6.b;
                                bec L = bec.L(gd6.class);
                                L.H = md6Var;
                                arrayList.add(L);
                            }
                            i2++;
                        }
                        break;
                    default:
                        ArrayList arrayList3 = aa8Var2.s;
                        while (i2 < arrayList3.size()) {
                            nd6 nd6Var = (nd6) arrayList3.get(i2);
                            int i4 = kd6.b;
                            bec L2 = bec.L(kd6.class);
                            L2.H = nd6Var;
                            arrayList.add(L2);
                            i2++;
                        }
                        break;
                }
            }
        }, null);
        this.n = kfcVar;
        mubVar.setAdapter(kfcVar);
        kfcVar.r = false;
        mubVar.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
        mubVar.setClipToPadding(false);
        addView(mubVar, sye.d(-1, 26.0f, 87, 0.0f, 0.0f, 0.0f, 9.66f));
        mubVar.setOnItemClickListener(new xc6(aa8Var));
        bd6 bd6Var = new bd6();
        bd6Var.m = false;
        bd6Var.C = false;
        bd6Var.o(j63Var);
        bd6Var.n(350L);
        mubVar.setItemAnimator(bd6Var);
        t(false);
    }

    private long getDefaultPeerId() {
        TLRPC.Peer defaultSendAs = getDefaultSendAs();
        wd6 wd6Var = this.Q;
        if (wd6Var != null && wd6Var.o()) {
            if (this.Q.s == null ? false : !r1.messages_enabled) {
                return this.N;
            }
        }
        return defaultSendAs == null ? xgc.h(this.O).e() : uh3.n(defaultSendAs);
    }

    private int getListViewTop() {
        ru ruVar = this.c;
        int height = ruVar.getHeight();
        for (int i = 0; i < ruVar.getChildCount(); i++) {
            height = Math.min(ruVar.getChildAt(i).getTop(), height);
        }
        return ruVar.getHeight() - height;
    }

    private CharSequence getStarsToastSubtitle() {
        return ol.T2(of6.H(',', "PaidMessageSentSubtitle", Math.max(0, (int) this.S)));
    }

    private String getStarsToastTitle() {
        return of6.M0(2131744668, null);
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
        zz7 zz7Var = ((aa8) this).j0.T1;
        yz7 yz7Var = zz7Var.a;
        yz7Var.c(zz7Var);
        yz7Var.b();
        i();
    }

    public final void b(int i) {
        ArrayList arrayList;
        md6 md6Var;
        ArrayList arrayList2;
        boolean z = false;
        int i2 = 0;
        while (true) {
            arrayList = this.r;
            if (i2 >= arrayList.size()) {
                i2 = -1;
                md6Var = null;
                break;
            } else {
                if (((md6) arrayList.get(i2)).a == i) {
                    md6Var = (md6) arrayList.get(i2);
                    break;
                }
                i2++;
            }
        }
        if (md6Var != null) {
            if (md6Var.a < 0 && md6Var.e) {
                long j = md6Var.g;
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
                if (((nd6) arrayList2.get(i3)).f.contains(md6Var)) {
                    ((nd6) arrayList2.get(i3)).f.remove(md6Var);
                    if (((nd6) arrayList2.get(i3)).f.isEmpty()) {
                        arrayList2.remove(i3);
                        z = true;
                    } else {
                        ((nd6) arrayList2.get(i3)).c();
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

    public final hd6 c(int i) {
        hd6 hd6Var;
        md6 md6Var;
        int i2 = 0;
        while (true) {
            ru ruVar = this.c;
            if (i2 >= ruVar.getChildCount()) {
                return null;
            }
            View childAt = ruVar.getChildAt(i2);
            if ((childAt instanceof hd6) && (md6Var = (hd6Var = (hd6) childAt).L) != null && md6Var.a == i) {
                return hd6Var;
            }
            i2++;
        }
    }

    public final int d(long j) {
        return ((Integer) Map.-EL.getOrDefault(this.w, Long.valueOf(j), 0)).intValue();
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.G2) {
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
        ru ruVar = this.c;
        if (view != ruVar) {
            return super.drawChild(canvas, view, j);
        }
        if (ruVar.getAlpha() <= 0.0f) {
            return true;
        }
        float max = Math.max(0.0f, this.L - ruVar.getTop()) + ruVar.getY();
        canvas.saveLayerAlpha(ruVar.getX(), ruVar.getY(), ruVar.getX() + ruVar.getWidth(), ruVar.getY() + ruVar.getHeight(), ds7.d4, 31);
        canvas.save();
        canvas.translate(0.0f, Math.min((ruVar.getY() + ruVar.getHeight()) - max, getListViewTop()) * (1.0f - ruVar.getAlpha()));
        canvas.clipRect(0.0f, max, getWidth(), getHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        RectF rectF = ol.P;
        rectF.set(0.0f, max, getWidth(), ol.M(12.0f) + max);
        no3 no3Var = this.J;
        no3Var.r(canvas, rectF, 1, 1.0f);
        rectF.set(0.0f, (ruVar.getY() + ruVar.getHeight()) - ol.M(12.0f), getWidth(), ruVar.getHeight() + ruVar.getBottom());
        no3Var.r(canvas, rectF, 3, 1.0f);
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
            return j == xgc.h(i).e();
        }
        wd6 wd6Var = this.Q;
        if (wd6Var == null || (inputGroupCall = this.P) == null || inputGroupCall.id != wd6Var.j() || (groupCall = this.Q.s) == null || !groupCall.creator) {
            return ne2.w(14, yg7.s1(i).M0(Long.valueOf(-this.N)));
        }
        return true;
    }

    public final Integer f(Long l) {
        this.e0.run();
        this.S = l.longValue();
        t31 I = new b41(this.b, new w73()).I(R.raw.stars_topup, getStarsToastTitle(), getStarsToastSubtitle());
        boolean z = false;
        I.s = false;
        I.k(true);
        this.S = 0L;
        this.T = true;
        int n = n(new TLRPC.TL_textWithEntities(), l.longValue());
        wd6 wd6Var = this.Q;
        long m = wd6Var != null ? wd6Var.m() : 0L;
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
        ru ruVar = this.c;
        int height = ruVar.getHeight();
        for (int i = 0; i < ruVar.getChildCount(); i++) {
            height = Math.min(ruVar.getChildAt(i).getTop(), height);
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
        wd6 wd6Var = this.Q;
        long m = wd6Var == null ? 0L : wd6Var.m();
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i >= arrayList.size()) {
                return i2;
            }
            md6 md6Var = (md6) arrayList.get(i);
            int i3 = md6Var.a;
            if (i3 >= 0 && i3 > this.G && (md6Var.b || !md6Var.e || md6Var.g >= m)) {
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
        long e = xgc.h(this.O).e();
        TLRPC.Peer defaultSendAs = getDefaultSendAs();
        if (defaultSendAs != null) {
            e = uh3.n(defaultSendAs);
        }
        v73 v73Var = new v73((byte) 1);
        v5b v5bVar = new v5b(getContext(), this.O, this.N, null, null, arrayList, !z, true, e, v73Var);
        aa8 aa8Var = (aa8) this;
        v5bVar.F1 = aa8Var;
        v5bVar.H1 = new xc6(aa8Var);
        v5bVar.show();
    }

    public final void k(int i, int i2, boolean z, long j, TLRPC.TL_textWithEntities tL_textWithEntities, long j2, boolean z2) {
        long j3;
        int i3;
        TL_phone.groupCallDonor groupcalldonor;
        nd6 nd6Var;
        boolean z3;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i4 >= arrayList.size()) {
                int i5 = this.O;
                int currentTime = ConnectionsManager.getInstance(i5).getCurrentTime();
                md6 md6Var = new md6();
                md6Var.d = i;
                md6Var.b = z;
                md6Var.c = j;
                md6Var.f = tL_textWithEntities;
                md6Var.g = j2;
                md6Var.a = i2;
                md6Var.e = TextUtils.isEmpty(tL_textWithEntities.text);
                int b = xj5.b(i5, (int) md6Var.g, 0);
                long j4 = md6Var.g;
                long j5 = 0;
                ArrayList arrayList2 = this.s;
                if (j4 <= 0 || b <= 0 || currentTime - md6Var.d > b) {
                    j3 = 0;
                } else {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= arrayList2.size()) {
                            j3 = j5;
                            nd6Var = null;
                            break;
                        }
                        j3 = j5;
                        if (((nd6) arrayList2.get(i6)).b == j) {
                            nd6Var = (nd6) arrayList2.get(i6);
                            break;
                        } else {
                            i6++;
                            j5 = j3;
                        }
                    }
                    if (nd6Var == null) {
                        nd6Var = new nd6();
                        ArrayList arrayList3 = new ArrayList();
                        nd6Var.f = arrayList3;
                        nd6Var.a = i5;
                        nd6Var.b = j;
                        arrayList3.add(md6Var);
                        arrayList2.add(0, nd6Var);
                        z3 = true;
                    } else {
                        nd6Var.f.add(md6Var);
                        this.f.m1();
                        z3 = false;
                    }
                    nd6Var.c();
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
                if (!z2 && md6Var.e) {
                    long j6 = md6Var.g;
                    if (j6 > j3) {
                        this.R += j6;
                        i();
                    }
                }
                if (md6Var.a >= 0) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (md6Var.a < ((md6) arrayList.get(size)).a) {
                            i3 = size + 1;
                            break;
                        }
                    }
                }
                i3 = 0;
                arrayList.add(i3, md6Var);
                if (!z2) {
                    if (arrayList.size() > 2000) {
                        arrayList.subList(2000, arrayList.size()).clear();
                    }
                    this.e.O(true);
                }
                if (i3 <= 0 && !z2 && (!this.c.canScrollVertically(1) || md6Var.a < 0)) {
                    this.d.g1(0, ol.M(100.0f));
                    int i7 = md6Var.a;
                    if (i7 > 0) {
                        this.G = i7;
                    }
                }
                invalidate();
                aa8 aa8Var = (aa8) this;
                so2 so2Var = aa8Var.j0.R1;
                if (so2Var != null) {
                    so2Var.setCount(aa8Var.getUnreadMessagesCount());
                }
                if (!z2 && i2 > 0 && md6Var.g > j3) {
                    int i8 = 0;
                    while (true) {
                        if (i8 >= this.U.size()) {
                            groupcalldonor = null;
                            break;
                        } else {
                            if (uh3.n(((TL_phone.groupCallDonor) this.U.get(i8)).peer_id) == md6Var.c) {
                                groupcalldonor = (TL_phone.groupCallDonor) this.U.get(i8);
                                break;
                            }
                            i8++;
                        }
                    }
                    if (groupcalldonor == null) {
                        groupcalldonor = new TL_phone.groupCallDonor();
                        groupcalldonor.my = xgc.h(i5).e() == md6Var.c;
                        groupcalldonor.peer_id = yg7.s1(i5).y1(md6Var.c);
                        groupcalldonor.stars = j3;
                        for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                            if (((nd6) arrayList2.get(i9)).b == md6Var.c) {
                                ((nd6) arrayList2.get(i9)).b();
                                groupcalldonor.stars += ((nd6) arrayList2.get(i9)).d;
                            }
                        }
                        this.U.add(groupcalldonor);
                    }
                    long j7 = groupcalldonor.stars;
                    long j8 = md6Var.g;
                    long j9 = j7 + j8;
                    groupcalldonor.stars = j9;
                    h((int) j9, (int) j8, md6Var.c);
                }
                s();
                if (z2) {
                    yc6 yc6Var = this.h0;
                    ol.r(yc6Var);
                    ol.e3(yc6Var, 100L);
                }
                wd6 wd6Var = this.Q;
                if (wd6Var != null) {
                    wd6Var.L = arrayList;
                    wd6Var.M = arrayList2;
                    return;
                }
                return;
            }
            if (((md6) arrayList.get(i4)).a == i2) {
                return;
            } else {
                i4++;
            }
        }
    }

    public final void l() {
        int i;
        pc6 pc6Var = this.F;
        if (pc6Var != null) {
            ol.r(pc6Var);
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
            nd6 nd6Var = (nd6) obj;
            ArrayList arrayList2 = nd6Var.f;
            int size2 = arrayList2.size();
            int i3 = 0;
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                md6 md6Var = (md6) obj2;
                long j2 = md6Var.g;
                if (j2 > 0) {
                    i = currentTime;
                    i3 = Math.max(i3, xj5.b(nd6Var.a, (int) j2, 0) + md6Var.d);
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
        pc6 pc6Var2 = new pc6(this, (byte) 2);
        this.F = pc6Var2;
        ol.e3(pc6Var2, j);
    }

    public final int m(final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final long j2) {
        int i;
        boolean z;
        TL_phone.groupCallDonor groupcalldonor;
        int i2 = this.O;
        final int i3 = xgc.h(i2).i();
        final TL_phone.sendGroupCallMessage sendgroupcallmessage = new TL_phone.sendGroupCallMessage();
        sendgroupcallmessage.call = this.P;
        sendgroupcallmessage.message = tL_textWithEntities;
        if (j2 > 0) {
            sendgroupcallmessage.flags |= 1;
            sendgroupcallmessage.allow_paid_stars = j2;
        }
        sendgroupcallmessage.random_id = Utilities.b.nextLong();
        sendgroupcallmessage.flags |= 2;
        sendgroupcallmessage.send_as = yg7.s1(i2).j1(j);
        ConnectionsManager.getInstance(xgc.t0).sendRequest(sendgroupcallmessage, new RequestDelegate() { // from class: zc6
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                boolean z2 = tLObject instanceof TLRPC.Updates;
                od6 od6Var = od6.this;
                int i4 = i3;
                if (!z2) {
                    if (tL_error != null) {
                        ol.d3(new xd2(od6Var, i4, tL_error, j2, j, tL_textWithEntities));
                        return;
                    }
                    return;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                ArrayList z0 = yg7.z0(updates, TL_update.TL_updateMessageID.class);
                int size = z0.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = z0.get(i5);
                    i5++;
                    TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) obj;
                    if (sendgroupcallmessage.random_id == tL_updateMessageID.random_id) {
                        int i6 = tL_updateMessageID.id;
                        ArrayList arrayList = od6Var.r;
                        int size2 = arrayList.size();
                        int i7 = 0;
                        while (true) {
                            if (i7 < size2) {
                                Object obj2 = arrayList.get(i7);
                                i7++;
                                md6 md6Var = (md6) obj2;
                                if (md6Var.a == i4) {
                                    md6Var.a = i6;
                                    break;
                                }
                            }
                        }
                    }
                }
                yg7.s1(od6Var.O).X3(updates, false);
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
                groupcalldonor2.peer_id = yg7.s1(i2).y1(j);
                groupcalldonor2.stars = j2;
                this.U.add(groupcalldonor2);
            }
        }
        int currentTime = ConnectionsManager.getInstance(xgc.t0).getCurrentTime();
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
        t31 t31Var = this.a0;
        yc6 yc6Var = this.e0;
        byte b = 0;
        if (t31Var == null || !t31Var.m) {
            w73 w73Var = new w73();
            n31 n31Var = new n31(getContext(), w73Var);
            this.b0 = n31Var;
            n31Var.a.f(R.raw.stars_topup, 32, 32, null);
            this.b0.b.setText(getStarsToastTitle());
            r31 r31Var = new r31(w73Var, getContext(), true, false);
            this.c0 = r31Var;
            r31Var.e(of6.M0(2131744666, null));
            this.c0.b = new yc6((aa8) this, b);
            m31 m31Var = new m31(getContext(), w73Var);
            this.d0 = m31Var;
            m31Var.b = 5000L;
            m31Var.setColor(wtb.v0(wtb.xj, w73Var));
            this.c0.addView(this.d0, sye.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
            this.c0.e.setPadding(ol.M(12.0f), ol.M(8.0f), ol.M(30.0f), ol.M(8.0f));
            this.b0.setButton(this.c0);
            t31 f = t31.f(this.b, this.b0, -1);
            this.a0 = f;
            f.s = false;
            f.k(true);
            this.a0.w = yc6Var;
        }
        this.S++;
        g(getDefaultPeerId());
        h(getTotalMyStars(), (int) this.S, getDefaultPeerId());
        this.b0.b.setText(getStarsToastTitle());
        this.b0.c.setText(getStarsToastSubtitle());
        this.d0.b = 5000L;
        ol.r(yc6Var);
        ol.e3(yc6Var, 5000L);
        long j = this.S;
        zz7 zz7Var = ((aa8) this).j0.T1;
        yz7 yz7Var = zz7Var.a;
        yz7Var.c(zz7Var);
        if (yz7Var.s) {
            yz7Var.s = false;
            yz7Var.a(1.0f, null);
        }
        ArrayList arrayList = yz7Var.e;
        while (arrayList.size() > 4) {
            ((k79) arrayList.remove(0)).y(true);
        }
        int[] iArr = yz7Var.f;
        k79 k79Var = new k79(iArr[Utilities.c.nextInt(iArr.length)], ol.M(70.0f), ol.M(70.0f));
        k79Var.N(yz7Var);
        k79Var.F(true);
        k79Var.G(0);
        k79Var.start();
        arrayList.add(k79Var);
        yz7Var.invalidate();
        tn tnVar = yz7Var.c;
        tnVar.a();
        tnVar.t("+".concat(of6.E(j, ',')), true, true);
        wz7 wz7Var = yz7Var.d;
        ol.r(wz7Var);
        ol.e3(wz7Var, 1500L);
        zz7Var.getLocationInWindow(zz7Var.G);
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - zz7Var.E;
        float f2 = zz7Var.F;
        if (j2 < 100) {
            zz7Var.F = f2 + 0.5f;
        } else {
            zz7Var.F = Utilities.i(1.0f - ((j2 - 100) / 200.0f), 1.0f, 0.0f) * f2;
            LaunchActivity.a0((zz7Var.getWidth() / 2.0f) + r0[0], (zz7Var.getHeight() / 2.0f) + r0[1], Utilities.i(zz7Var.F, 0.9f, 0.3f));
            zz7Var.F = 0.0f;
            zz7Var.E = currentTimeMillis;
        }
        i();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        setAllowTouches(true);
        super.onAttachedToWindow();
        if (this.P != null) {
            yc6 yc6Var = this.W;
            ol.r(yc6Var);
            ol.d3(yc6Var);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.P != null) {
            ol.r(this.W);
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
        int i = ds7.G2;
        int i2 = this.O;
        if (inputGroupCall3 != null) {
            ds7.f(i2).n(this, i);
        }
        this.N = j;
        this.P = inputGroupCall;
        if (inputGroupCall != null) {
            ds7.f(i2).b(this, i);
        }
        if (z) {
            this.e0.run();
            yc6 yc6Var = this.W;
            if (inputGroupCall == null) {
                ol.r(yc6Var);
                return z;
            }
            yc6Var.run();
        }
        return z;
    }

    public final float r() {
        return Math.max(Math.max(0.0f, this.L - r0.getTop()), getListViewContentTop()) + this.c.getY();
    }

    public final void s() {
        ld6 ld6Var;
        nd6 nd6Var;
        hd6 hd6Var;
        md6 md6Var;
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
            ru ruVar = this.c;
            if (i6 >= ruVar.getChildCount()) {
                break;
            }
            View childAt = ruVar.getChildAt(i6);
            if ((childAt instanceof hd6) && (md6Var = (hd6Var = (hd6) childAt).L) != null) {
                int d = d(md6Var.c);
                md6 md6Var2 = hd6Var.L;
                if (d != md6Var2.h) {
                    md6Var2.h = d;
                    hd6Var.set(md6Var2);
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
            md6 md6Var3 = (md6) arrayList3.get(i7);
            int d2 = d(md6Var3.c);
            if (d2 != md6Var3.h) {
                md6Var3.h = d2;
            }
            i7++;
        }
        int i8 = 0;
        while (true) {
            mub mubVar = this.f;
            if (i8 >= mubVar.getChildCount()) {
                break;
            }
            View childAt2 = mubVar.getChildAt(i8);
            if ((childAt2 instanceof ld6) && (nd6Var = (ld6Var = (ld6) childAt2).f) != null) {
                int d3 = d(nd6Var.b);
                nd6 nd6Var2 = ld6Var.f;
                if (d3 != nd6Var2.e) {
                    nd6Var2.e = d3;
                    ld6Var.set(nd6Var2);
                }
            }
            i8++;
        }
        while (true) {
            ArrayList arrayList4 = this.s;
            if (i >= arrayList4.size()) {
                return;
            }
            nd6 nd6Var3 = (nd6) arrayList4.get(i);
            int d4 = d(nd6Var3.b);
            if (d4 != nd6Var3.e) {
                nd6Var3.e = d4;
            }
            i++;
        }
    }

    public void setAllowTouches(boolean z) {
        this.H = z;
    }

    public void setLivePlayer(wd6 wd6Var) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        boolean z = this.Q == null;
        this.Q = wd6Var;
        if (!z || wd6Var == null || (arrayList = wd6Var.L) == null || (arrayList2 = wd6Var.M) == null || arrayList == (arrayList3 = this.r) || arrayList2 == (arrayList4 = this.s) || !arrayList3.isEmpty() || !arrayList4.isEmpty()) {
            return;
        }
        arrayList3.addAll(wd6Var.L);
        arrayList4.addAll(wd6Var.M);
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
        mub mubVar = this.f;
        ru ruVar = this.c;
        if (z) {
            ViewPropertyAnimator translationY = ruVar.animate().translationY(this.K ? 0.0f : ol.M(35.0f));
            j63 j63Var = j63.h;
            translationY.setInterpolator(j63Var).setUpdateListener(new xh4((Object) this, (byte) 24)).setDuration(420L).start();
            mubVar.animate().translationY(this.K ? 0.0f : ol.M(35.0f)).alpha(this.K ? 1.0f : 0.0f).setInterpolator(j63Var).setDuration(420L).start();
            return;
        }
        ruVar.setTranslationY(!isEmpty ? 0.0f : ol.M(35.0f));
        mubVar.setTranslationY(this.K ? 0.0f : ol.M(35.0f));
        mubVar.setAlpha(this.K ? 1.0f : 0.0f);
        invalidate();
    }
}
