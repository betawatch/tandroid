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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public abstract class og6 extends FrameLayout implements ax7 {
    public boolean H;
    public yy5 I;
    public int J;
    public boolean K;
    public long L;
    public final cl2 M;
    public boolean N;
    public float O;
    public float P;
    public long Q;
    public final int R;
    public y6c S;
    public wg6 T;
    public long U;
    public long V;
    public boolean W;
    public final View a;
    public ArrayList a0;
    public final FrameLayout b;
    public boolean b0;
    public final ov c;
    public final zf6 c0;
    public final xb6 d;
    public o41 d0;
    public final xb e;
    public i41 e0;
    public final ome f;
    public m41 f0;
    public h41 g0;
    public final xb6 h;
    public final zf6 h0;
    public ValueAnimator i0;
    public boolean j0;
    public final zf6 k0;
    public final f8f n;
    public final ArrayList r;
    public final ArrayList s;
    public final HashMap w;
    public long x;
    public int y;

    public og6(Context context, lmb lmbVar, amb ambVar, View view, FrameLayout frameLayout) {
        super(context);
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = new HashMap();
        this.J = -1;
        final byte b = 1;
        this.K = true;
        this.M = new cl2((byte) 17);
        int i = t9f.w0;
        this.R = i;
        this.a0 = new ArrayList();
        final if8 if8Var = (if8) this;
        this.c0 = new zf6(if8Var, b);
        byte b2 = 2;
        this.h0 = new zf6(if8Var, b2);
        final byte b3 = 0;
        this.j0 = false;
        this.k0 = new zf6(if8Var, (byte) 3);
        this.a = view;
        this.b = frameLayout;
        view.setAlpha(0.5f);
        ov ovVar = new ov((byte) 27, context, if8Var);
        this.c = ovVar;
        ovVar.setWillNotDraw(false);
        xb6 xb6Var = new xb6(1, true);
        this.d = xb6Var;
        ovVar.setLayoutManager(xb6Var);
        xb xbVar = new xb(if8Var, ovVar, context, i, new nbf() { // from class: xf6
            @Override // nbf
            public final void a(Object obj, Object obj2) {
                byte b4 = b3;
                int i2 = 0;
                if8 if8Var2 = if8Var;
                ArrayList arrayList = (ArrayList) obj;
                switch (b4) {
                    case 0:
                        ArrayList arrayList2 = if8Var2.r;
                        wg6 wg6Var = if8Var2.T;
                        long m = wg6Var == null ? 0L : wg6Var.m();
                        if8Var2.L = m;
                        while (i2 < arrayList2.size()) {
                            mg6 mg6Var = (mg6) arrayList2.get(i2);
                            if (mg6Var.b || !mg6Var.e || mg6Var.g >= m) {
                                int i3 = gg6.b;
                                v6f M = v6f.M(gg6.class);
                                M.H = mg6Var;
                                arrayList.add(M);
                            }
                            i2++;
                        }
                        break;
                    default:
                        ArrayList arrayList3 = if8Var2.s;
                        while (i2 < arrayList3.size()) {
                            ng6 ng6Var = (ng6) arrayList3.get(i2);
                            int i4 = kg6.b;
                            v6f M2 = v6f.M(kg6.class);
                            M2.H = ng6Var;
                            arrayList.add(M2);
                            i2++;
                        }
                        break;
                }
            }
        }, new y73(), (byte) 2);
        this.e = xbVar;
        ovVar.setAdapter(xbVar);
        xbVar.r = false;
        ovVar.setPadding(nm.M(8.0f), nm.M(7.5f), nm.M(8.0f), nm.M(7.5f));
        ovVar.setClipToPadding(false);
        addView(ovVar, euh.d(-1, -1.0f, 87, 0.0f, 0.0f, 0.0f, 34.0f));
        ovVar.setOnItemClickListener(new us(if8Var, ambVar, lmbVar, b2));
        bg6 bg6Var = new bg6(if8Var);
        bg6Var.m = false;
        bg6Var.C = false;
        i63 i63Var = i63.h;
        bg6Var.o(i63Var);
        bg6Var.n(280L);
        bg6Var.D = (byte) 14;
        ovVar.setItemAnimator(bg6Var);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.msg_arrowright);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setRotation(90.0f);
        imageView.setBackground(yle.d0(1090519039, 1, -1));
        imageView.setOnClickListener(new t35(if8Var, (byte) 25));
        ome omeVar = new ome(context, null, (byte) 8);
        this.f = omeVar;
        omeVar.setWillNotDraw(false);
        xb6 xb6Var2 = new xb6(0, false);
        this.h = xb6Var2;
        omeVar.setLayoutManager(xb6Var2);
        f8f f8fVar = new f8f(omeVar, context, i, 0, false, new nbf() { // from class: xf6
            @Override // nbf
            public final void a(Object obj, Object obj2) {
                byte b4 = b;
                int i2 = 0;
                if8 if8Var2 = if8Var;
                ArrayList arrayList = (ArrayList) obj;
                switch (b4) {
                    case 0:
                        ArrayList arrayList2 = if8Var2.r;
                        wg6 wg6Var = if8Var2.T;
                        long m = wg6Var == null ? 0L : wg6Var.m();
                        if8Var2.L = m;
                        while (i2 < arrayList2.size()) {
                            mg6 mg6Var = (mg6) arrayList2.get(i2);
                            if (mg6Var.b || !mg6Var.e || mg6Var.g >= m) {
                                int i3 = gg6.b;
                                v6f M = v6f.M(gg6.class);
                                M.H = mg6Var;
                                arrayList.add(M);
                            }
                            i2++;
                        }
                        break;
                    default:
                        ArrayList arrayList3 = if8Var2.s;
                        while (i2 < arrayList3.size()) {
                            ng6 ng6Var = (ng6) arrayList3.get(i2);
                            int i4 = kg6.b;
                            v6f M2 = v6f.M(kg6.class);
                            M2.H = ng6Var;
                            arrayList.add(M2);
                            i2++;
                        }
                        break;
                }
            }
        }, null);
        this.n = f8fVar;
        omeVar.setAdapter(f8fVar);
        f8fVar.r = false;
        omeVar.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        omeVar.setClipToPadding(false);
        addView(omeVar, euh.d(-1, 26.0f, 87, 0.0f, 0.0f, 0.0f, 9.66f));
        omeVar.setOnItemClickListener(new yf6(if8Var));
        cg6 cg6Var = new cg6();
        cg6Var.m = false;
        cg6Var.C = false;
        cg6Var.o(i63Var);
        cg6Var.n(350L);
        omeVar.setItemAnimator(cg6Var);
        t(false);
    }

    private long getDefaultPeerId() {
        ukc defaultSendAs = getDefaultSendAs();
        wg6 wg6Var = this.T;
        if (wg6Var != null && wg6Var.o()) {
            if (this.T.s == null ? false : !r1.messages_enabled) {
                return this.Q;
            }
        }
        return defaultSendAs == null ? t9f.h(this.R).e() : gj3.n(defaultSendAs);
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
        return nm.X2(fj6.H(',', "PaidMessageSentSubtitle", Math.max(0, (int) this.V)));
    }

    private String getStarsToastTitle() {
        return fj6.M0(2131744445, null);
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
        p58 p58Var = ((if8) this).m0.D1;
        o58 o58Var = p58Var.a;
        o58Var.c(p58Var);
        o58Var.b();
        i();
    }

    public final void b(int i) {
        ArrayList arrayList;
        mg6 mg6Var;
        ArrayList arrayList2;
        boolean z = false;
        int i2 = 0;
        while (true) {
            arrayList = this.r;
            if (i2 >= arrayList.size()) {
                i2 = -1;
                mg6Var = null;
                break;
            } else {
                if (((mg6) arrayList.get(i2)).a == i) {
                    mg6Var = (mg6) arrayList.get(i2);
                    break;
                }
                i2++;
            }
        }
        if (mg6Var != null) {
            if (mg6Var.a < 0 && mg6Var.e) {
                long j = mg6Var.g;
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
                if (((ng6) arrayList2.get(i3)).f.contains(mg6Var)) {
                    ((ng6) arrayList2.get(i3)).f.remove(mg6Var);
                    if (((ng6) arrayList2.get(i3)).f.isEmpty()) {
                        arrayList2.remove(i3);
                        z = true;
                    } else {
                        ((ng6) arrayList2.get(i3)).c();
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
                Collections.sort(arrayList2, new wf6(this, (byte) 2));
                this.n.O(true);
                s();
                t(true);
            }
        }
    }

    public final hg6 c(int i) {
        hg6 hg6Var;
        mg6 mg6Var;
        int i2 = 0;
        while (true) {
            ov ovVar = this.c;
            if (i2 >= ovVar.getChildCount()) {
                return null;
            }
            View childAt = ovVar.getChildAt(i2);
            if ((childAt instanceof hg6) && (mg6Var = (hg6Var = (hg6) childAt).O) != null && mg6Var.a == i) {
                return hg6Var;
            }
            i2++;
        }
    }

    public final int d(long j) {
        return ((Integer) Map.-EL.getOrDefault(this.w, Long.valueOf(j), 0)).intValue();
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.I2) {
            int i3 = 0;
            long longValue = ((Long) objArr[0]).longValue();
            TLObject tLObject = (TLObject) objArr[1];
            boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
            if (tLObject instanceof eyc) {
                eyc eycVar = (eyc) tLObject;
                y6c y6cVar = this.S;
                if (y6cVar == null || y6cVar.id != longValue) {
                    return;
                }
                s3c s3cVar = eycVar.message;
                int i4 = s3cVar.date;
                int i5 = s3cVar.id;
                boolean z = s3cVar.from_admin;
                long n = gj3.n(s3cVar.from_id);
                s3c s3cVar2 = eycVar.message;
                k(i4, i5, z, n, s3cVar2.message, s3cVar2.paid_message_stars, booleanValue);
                return;
            }
            if (tLObject instanceof axc) {
                axc axcVar = (axc) tLObject;
                y6c y6cVar2 = this.S;
                if (y6cVar2 == null || y6cVar2.id != longValue) {
                    return;
                }
                ArrayList<Integer> arrayList = axcVar.messages;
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
        canvas.saveLayerAlpha(ovVar.getX(), ovVar.getY(), ovVar.getX() + ovVar.getWidth(), ovVar.getY() + ovVar.getHeight(), ex7.d4, 31);
        canvas.save();
        canvas.translate(0.0f, Math.min((ovVar.getY() + ovVar.getHeight()) - max, getListViewTop()) * (1.0f - ovVar.getAlpha()));
        canvas.clipRect(0.0f, max, getWidth(), getHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        RectF rectF = nm.P;
        rectF.set(0.0f, max, getWidth(), nm.M(12.0f) + max);
        cl2 cl2Var = this.M;
        cl2Var.l(canvas, rectF, 1, 1.0f);
        rectF.set(0.0f, (ovVar.getY() + ovVar.getHeight()) - nm.M(12.0f), getWidth(), ovVar.getHeight() + ovVar.getBottom());
        cl2Var.l(canvas, rectF, 3, 1.0f);
        canvas.restore();
        return drawChild;
    }

    public final boolean e() {
        y6c y6cVar;
        r3c r3cVar;
        if (getDefaultPeerId() < 0 && getDefaultPeerId() != this.Q) {
            return false;
        }
        long j = this.Q;
        int i = this.R;
        if (j >= 0) {
            return j == t9f.h(i).e();
        }
        wg6 wg6Var = this.T;
        if (wg6Var == null || (y6cVar = this.S) == null || y6cVar.id != wg6Var.j() || (r3cVar = this.T.s) == null || !r3cVar.creator) {
            return qe2.w(14, mk7.w1(i).O0(Long.valueOf(-this.Q)));
        }
        return true;
    }

    public final Integer f(Long l) {
        this.h0.run();
        this.V = l.longValue();
        o41 I = new v41(this.b, new y73()).I(R.raw.stars_topup, getStarsToastTitle(), getStarsToastSubtitle());
        boolean z = false;
        I.s = false;
        I.k(true);
        this.V = 0L;
        this.W = true;
        int n = n(new TLRPC.TL_textWithEntities(), l.longValue());
        wg6 wg6Var = this.T;
        long m = wg6Var != null ? wg6Var.m() : 0L;
        if (getDefaultPeerId() == this.Q && e()) {
            z = true;
        }
        return (l.longValue() >= m || z) ? Integer.valueOf(n) : Integer.valueOf(TLObject.FLAG_31);
    }

    public abstract void g(long j);

    public ukc getDefaultSendAs() {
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
        wg6 wg6Var = this.T;
        long m = wg6Var == null ? 0L : wg6Var.m();
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i >= arrayList.size()) {
                return i2;
            }
            mg6 mg6Var = (mg6) arrayList.get(i);
            int i3 = mg6Var.a;
            if (i3 >= 0 && i3 > this.J && (mg6Var.b || !mg6Var.e || mg6Var.g >= m)) {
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
                mic micVar = new mic();
                micVar.anonymous = groupcalldonor.anonymous;
                micVar.my = groupcalldonor.my;
                micVar.count = (int) groupcalldonor.stars;
                micVar.peer_id = groupcalldonor.peer_id;
                arrayList.add(micVar);
            }
        }
        long e = t9f.h(this.R).e();
        ukc defaultSendAs = getDefaultSendAs();
        if (defaultSendAs != null) {
            e = gj3.n(defaultSendAs);
        }
        x73 x73Var = new x73((byte) 1);
        cab cabVar = new cab(getContext(), this.R, this.Q, null, null, arrayList, !z, true, e, x73Var);
        if8 if8Var = (if8) this;
        cabVar.I1 = if8Var;
        cabVar.K1 = new yf6(if8Var);
        cabVar.show();
    }

    public final void k(int i, int i2, boolean z, long j, TLRPC.TL_textWithEntities tL_textWithEntities, long j2, boolean z2) {
        long j3;
        int i3;
        TL_phone.groupCallDonor groupcalldonor;
        ng6 ng6Var;
        boolean z3;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i4 >= arrayList.size()) {
                int i5 = this.R;
                int currentTime = ConnectionsManager.getInstance(i5).getCurrentTime();
                mg6 mg6Var = new mg6();
                mg6Var.d = i;
                mg6Var.b = z;
                mg6Var.c = j;
                mg6Var.f = tL_textWithEntities;
                mg6Var.g = j2;
                mg6Var.a = i2;
                mg6Var.e = TextUtils.isEmpty(tL_textWithEntities.text);
                int b = tm5.b(i5, (int) mg6Var.g, 0);
                long j4 = mg6Var.g;
                long j5 = 0;
                ArrayList arrayList2 = this.s;
                if (j4 <= 0 || b <= 0 || currentTime - mg6Var.d > b) {
                    j3 = 0;
                } else {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= arrayList2.size()) {
                            j3 = j5;
                            ng6Var = null;
                            break;
                        }
                        j3 = j5;
                        if (((ng6) arrayList2.get(i6)).b == j) {
                            ng6Var = (ng6) arrayList2.get(i6);
                            break;
                        } else {
                            i6++;
                            j5 = j3;
                        }
                    }
                    if (ng6Var == null) {
                        ng6Var = new ng6();
                        ArrayList arrayList3 = new ArrayList();
                        ng6Var.f = arrayList3;
                        ng6Var.a = i5;
                        ng6Var.b = j;
                        arrayList3.add(mg6Var);
                        arrayList2.add(0, ng6Var);
                        z3 = true;
                    } else {
                        ng6Var.f.add(mg6Var);
                        this.f.n1();
                        z3 = false;
                    }
                    ng6Var.c();
                    t(true);
                    l();
                    Collections.sort(arrayList2, new wf6(this, (byte) 2));
                    if (!z2) {
                        this.n.O(true);
                    }
                    if (z3) {
                        this.h.m0(0);
                    }
                }
                if (!z2 && mg6Var.e) {
                    long j6 = mg6Var.g;
                    if (j6 > j3) {
                        this.U += j6;
                        i();
                    }
                }
                if (mg6Var.a >= 0) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (mg6Var.a < ((mg6) arrayList.get(size)).a) {
                            i3 = size + 1;
                            break;
                        }
                    }
                }
                i3 = 0;
                arrayList.add(i3, mg6Var);
                if (!z2) {
                    if (arrayList.size() > 2000) {
                        arrayList.subList(2000, arrayList.size()).clear();
                    }
                    this.e.O(true);
                }
                if (i3 <= 0 && !z2 && (!this.c.canScrollVertically(1) || mg6Var.a < 0)) {
                    this.d.g1(0, nm.M(100.0f));
                    int i7 = mg6Var.a;
                    if (i7 > 0) {
                        this.J = i7;
                    }
                }
                invalidate();
                if8 if8Var = (if8) this;
                zo2 zo2Var = if8Var.m0.B1;
                if (zo2Var != null) {
                    zo2Var.setCount(if8Var.getUnreadMessagesCount());
                }
                if (!z2 && i2 > 0 && mg6Var.g > j3) {
                    int i8 = 0;
                    while (true) {
                        if (i8 >= this.a0.size()) {
                            groupcalldonor = null;
                            break;
                        } else {
                            if (gj3.n(((TL_phone.groupCallDonor) this.a0.get(i8)).peer_id) == mg6Var.c) {
                                groupcalldonor = (TL_phone.groupCallDonor) this.a0.get(i8);
                                break;
                            }
                            i8++;
                        }
                    }
                    if (groupcalldonor == null) {
                        groupcalldonor = new TL_phone.groupCallDonor();
                        groupcalldonor.my = t9f.h(i5).e() == mg6Var.c;
                        groupcalldonor.peer_id = mk7.w1(i5).C1(mg6Var.c);
                        groupcalldonor.stars = j3;
                        for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                            if (((ng6) arrayList2.get(i9)).b == mg6Var.c) {
                                ((ng6) arrayList2.get(i9)).b();
                                groupcalldonor.stars += ((ng6) arrayList2.get(i9)).d;
                            }
                        }
                        this.a0.add(groupcalldonor);
                    }
                    long j7 = groupcalldonor.stars;
                    long j8 = mg6Var.g;
                    long j9 = j7 + j8;
                    groupcalldonor.stars = j9;
                    h((int) j9, (int) j8, mg6Var.c);
                }
                s();
                if (z2) {
                    zf6 zf6Var = this.k0;
                    nm.r(zf6Var);
                    nm.i3(zf6Var, 100L);
                }
                wg6 wg6Var = this.T;
                if (wg6Var != null) {
                    wg6Var.O = arrayList;
                    wg6Var.P = arrayList2;
                    return;
                }
                return;
            }
            if (((mg6) arrayList.get(i4)).a == i2) {
                return;
            } else {
                i4++;
            }
        }
    }

    public final void l() {
        int i;
        yy5 yy5Var = this.I;
        if (yy5Var != null) {
            nm.r(yy5Var);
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
            ng6 ng6Var = (ng6) obj;
            ArrayList arrayList2 = ng6Var.f;
            int size2 = arrayList2.size();
            int i3 = 0;
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                mg6 mg6Var = (mg6) obj2;
                long j2 = mg6Var.g;
                if (j2 > 0) {
                    i = currentTime;
                    i3 = Math.max(i3, tm5.b(ng6Var.a, (int) j2, 0) + mg6Var.d);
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
        yy5 yy5Var2 = new yy5(this, (byte) 13);
        this.I = yy5Var2;
        nm.i3(yy5Var2, j);
    }

    public final int m(final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final long j2) {
        int i;
        boolean z;
        TL_phone.groupCallDonor groupcalldonor;
        int i2 = this.R;
        final int i3 = t9f.h(i2).i();
        final qbe qbeVar = new qbe();
        qbeVar.call = this.S;
        qbeVar.message = tL_textWithEntities;
        if (j2 > 0) {
            qbeVar.flags |= 1;
            qbeVar.allow_paid_stars = j2;
        }
        qbeVar.random_id = Utilities.b.nextLong();
        qbeVar.flags |= 2;
        qbeVar.send_as = mk7.w1(i2).n1(j);
        ConnectionsManager.getInstance(t9f.w0).sendRequest(qbeVar, new RequestDelegate() { // from class: ag6
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                boolean z2 = tLObject instanceof y1d;
                og6 og6Var = og6.this;
                int i4 = i3;
                if (!z2) {
                    if (tL_error != null) {
                        nm.h3(new ce2(og6Var, i4, tL_error, j2, j, tL_textWithEntities));
                        return;
                    }
                    return;
                }
                y1d y1dVar = (y1d) tLObject;
                ArrayList A0 = mk7.A0(y1dVar, nyc.class);
                int size = A0.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = A0.get(i5);
                    i5++;
                    nyc nycVar = (nyc) obj;
                    if (qbeVar.random_id == nycVar.random_id) {
                        int i6 = nycVar.id;
                        ArrayList arrayList = og6Var.r;
                        int size2 = arrayList.size();
                        int i7 = 0;
                        while (true) {
                            if (i7 < size2) {
                                Object obj2 = arrayList.get(i7);
                                i7++;
                                mg6 mg6Var = (mg6) obj2;
                                if (mg6Var.a == i4) {
                                    mg6Var.a = i6;
                                    break;
                                }
                            }
                        }
                    }
                }
                mk7.w1(og6Var.R).d4(y1dVar, false);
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
                groupcalldonor2.peer_id = mk7.w1(i2).C1(j);
                groupcalldonor2.stars = j2;
                this.a0.add(groupcalldonor2);
            }
        }
        int currentTime = ConnectionsManager.getInstance(t9f.w0).getCurrentTime();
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
        o41 o41Var = this.d0;
        zf6 zf6Var = this.h0;
        byte b = 0;
        if (o41Var == null || !o41Var.m) {
            y73 y73Var = new y73();
            i41 i41Var = new i41(getContext(), y73Var);
            this.e0 = i41Var;
            i41Var.a.f(R.raw.stars_topup, 32, 32, null);
            this.e0.b.setText(getStarsToastTitle());
            m41 m41Var = new m41(y73Var, getContext(), true, false);
            this.f0 = m41Var;
            m41Var.e(fj6.M0(2131744443, null));
            this.f0.b = new zf6((if8) this, b);
            h41 h41Var = new h41(getContext(), y73Var);
            this.g0 = h41Var;
            h41Var.b = 5000L;
            h41Var.setColor(yle.u0(yle.pj, y73Var));
            this.f0.addView(this.g0, euh.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
            this.f0.e.setPadding(nm.M(12.0f), nm.M(8.0f), nm.M(30.0f), nm.M(8.0f));
            this.e0.setButton(this.f0);
            o41 f = o41.f(this.b, this.e0, -1);
            this.d0 = f;
            f.s = false;
            f.k(true);
            this.d0.w = zf6Var;
        }
        this.V++;
        g(getDefaultPeerId());
        h(getTotalMyStars(), (int) this.V, getDefaultPeerId());
        this.e0.b.setText(getStarsToastTitle());
        this.e0.c.setText(getStarsToastSubtitle());
        this.g0.b = 5000L;
        nm.r(zf6Var);
        nm.i3(zf6Var, 5000L);
        long j = this.V;
        p58 p58Var = ((if8) this).m0.D1;
        o58 o58Var = p58Var.a;
        o58Var.c(p58Var);
        if (o58Var.s) {
            o58Var.s = false;
            o58Var.a(1.0f, null);
        }
        ArrayList arrayList = o58Var.e;
        while (arrayList.size() > 4) {
            ((ic9) arrayList.remove(0)).y(true);
        }
        int[] iArr = o58Var.f;
        ic9 ic9Var = new ic9(iArr[Utilities.c.nextInt(iArr.length)], nm.M(70.0f), nm.M(70.0f));
        ic9Var.N(o58Var);
        ic9Var.F(true);
        ic9Var.G(0);
        ic9Var.start();
        arrayList.add(ic9Var);
        o58Var.invalidate();
        uo uoVar = o58Var.c;
        uoVar.a();
        uoVar.t("+".concat(fj6.E(j, ',')), true, true);
        m58 m58Var = o58Var.d;
        nm.r(m58Var);
        nm.i3(m58Var, 1500L);
        p58Var.getLocationInWindow(p58Var.J);
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - p58Var.H;
        float f2 = p58Var.I;
        if (j2 < 100) {
            p58Var.I = f2 + 0.5f;
        } else {
            p58Var.I = Utilities.i(1.0f - ((j2 - 100) / 200.0f), 1.0f, 0.0f) * f2;
            LaunchActivity.b0((p58Var.getWidth() / 2.0f) + r0[0], (p58Var.getHeight() / 2.0f) + r0[1], Utilities.i(p58Var.I, 0.9f, 0.3f));
            p58Var.I = 0.0f;
            p58Var.H = currentTimeMillis;
        }
        i();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        setAllowTouches(true);
        super.onAttachedToWindow();
        if (this.S != null) {
            zf6 zf6Var = this.c0;
            nm.r(zf6Var);
            nm.h3(zf6Var);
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

    public final boolean q(long j, y6c y6cVar) {
        boolean z;
        y6c y6cVar2 = this.S;
        if ((y6cVar2 == null ? 0L : y6cVar2.id) != (y6cVar != null ? y6cVar.id : 0L)) {
            this.r.clear();
            z = true;
            this.e.O(true);
        } else {
            z = false;
        }
        y6c y6cVar3 = this.S;
        int i = ex7.I2;
        int i2 = this.R;
        if (y6cVar3 != null) {
            ex7.f(i2).n(this, i);
        }
        this.Q = j;
        this.S = y6cVar;
        if (y6cVar != null) {
            ex7.f(i2).b(this, i);
        }
        if (z) {
            this.h0.run();
            zf6 zf6Var = this.c0;
            if (y6cVar == null) {
                nm.r(zf6Var);
                return z;
            }
            zf6Var.run();
        }
        return z;
    }

    public final float r() {
        return Math.max(Math.max(0.0f, this.O - r0.getTop()), getListViewContentTop()) + this.c.getY();
    }

    public final void s() {
        lg6 lg6Var;
        ng6 ng6Var;
        hg6 hg6Var;
        mg6 mg6Var;
        HashMap hashMap = this.w;
        hashMap.clear();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.a0;
        if (arrayList2 != null) {
            arrayList.addAll(arrayList2);
        }
        Collections.sort(arrayList, new wf6((byte) 1));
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
                hashMap.put(Long.valueOf(gj3.n(groupcalldonor.peer_id)), Integer.valueOf(i3));
            }
        }
        int i6 = 0;
        while (true) {
            ov ovVar = this.c;
            if (i6 >= ovVar.getChildCount()) {
                break;
            }
            View childAt = ovVar.getChildAt(i6);
            if ((childAt instanceof hg6) && (mg6Var = (hg6Var = (hg6) childAt).O) != null) {
                int d = d(mg6Var.c);
                mg6 mg6Var2 = hg6Var.O;
                if (d != mg6Var2.h) {
                    mg6Var2.h = d;
                    hg6Var.set(mg6Var2);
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
            mg6 mg6Var3 = (mg6) arrayList3.get(i7);
            int d2 = d(mg6Var3.c);
            if (d2 != mg6Var3.h) {
                mg6Var3.h = d2;
            }
            i7++;
        }
        int i8 = 0;
        while (true) {
            ome omeVar = this.f;
            if (i8 >= omeVar.getChildCount()) {
                break;
            }
            View childAt2 = omeVar.getChildAt(i8);
            if ((childAt2 instanceof lg6) && (ng6Var = (lg6Var = (lg6) childAt2).f) != null) {
                int d3 = d(ng6Var.b);
                ng6 ng6Var2 = lg6Var.f;
                if (d3 != ng6Var2.e) {
                    ng6Var2.e = d3;
                    lg6Var.set(ng6Var2);
                }
            }
            i8++;
        }
        while (true) {
            ArrayList arrayList4 = this.s;
            if (i >= arrayList4.size()) {
                return;
            }
            ng6 ng6Var3 = (ng6) arrayList4.get(i);
            int d4 = d(ng6Var3.b);
            if (d4 != ng6Var3.e) {
                ng6Var3.e = d4;
            }
            i++;
        }
    }

    public void setAllowTouches(boolean z) {
        this.K = z;
    }

    public void setLivePlayer(wg6 wg6Var) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        boolean z = this.T == null;
        this.T = wg6Var;
        if (!z || wg6Var == null || (arrayList = wg6Var.O) == null || (arrayList2 = wg6Var.P) == null || arrayList == (arrayList3 = this.r) || arrayList2 == (arrayList4 = this.s) || !arrayList3.isEmpty() || !arrayList4.isEmpty()) {
            return;
        }
        arrayList3.addAll(wg6Var.O);
        arrayList4.addAll(wg6Var.P);
        this.e.O(true);
        ConnectionsManager.getInstance(this.R).getCurrentTime();
        Collections.sort(arrayList4, new wf6(this, (byte) 2));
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
        ome omeVar = this.f;
        ov ovVar = this.c;
        if (z) {
            ViewPropertyAnimator translationY = ovVar.animate().translationY(this.N ? 0.0f : nm.M(35.0f));
            i63 i63Var = i63.h;
            translationY.setInterpolator(i63Var).setUpdateListener(new na6(this, (byte) 3)).setDuration(420L).start();
            omeVar.animate().translationY(this.N ? 0.0f : nm.M(35.0f)).alpha(this.N ? 1.0f : 0.0f).setInterpolator(i63Var).setDuration(420L).start();
            return;
        }
        ovVar.setTranslationY(!isEmpty ? 0.0f : nm.M(35.0f));
        omeVar.setTranslationY(this.N ? 0.0f : nm.M(35.0f));
        omeVar.setAlpha(this.N ? 1.0f : 0.0f);
        invalidate();
    }
}
