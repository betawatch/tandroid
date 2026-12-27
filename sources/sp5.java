// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class sp5 extends lfe {
    public final rp5 M1;
    public int N1;
    public final TLRPC.Chat O1;
    public final TLRPC.ChatFull P1;
    public final ArrayList Q1;
    public final ArrayList R1;
    public boolean S1;
    public final dv6 T1;
    public final dv6 U1;
    public boolean V1;
    public boolean W1;
    public final dv6 X1;
    public final HashSet Y1;
    public ri5 Z1;
    public boolean a2;
    public int b2;
    public int c2;
    public int d2;
    public int e2;
    public int f2;
    public int g2;
    public int h2;
    public int i2;
    public int j2;
    public int k2;

    public sp5(Context context, int i, TLRPC.Chat chat, TLRPC.ChatFull chatFull, dv6 dv6Var, HashSet hashSet) {
        super(i, null, context);
        this.Q1 = new ArrayList();
        this.R1 = new ArrayList();
        this.T1 = new dv6();
        this.U1 = new dv6();
        this.r0 = (byte) 75;
        this.O1 = chat;
        this.P1 = chatFull;
        this.X1 = dv6Var;
        this.Y1 = hashSet;
        this.m1.setOnItemClickListener(new to4(this, (byte) 7));
        rp5 rp5Var = new rp5(this, context);
        this.M1 = rp5Var;
        this.n1 = rp5Var;
        uca ucaVar = this.m1;
        op5 op5Var = new op5(this, context);
        this.o1 = op5Var;
        ucaVar.setAdapter(op5Var);
        if (!this.V1) {
            this.S1 = false;
            J0();
        }
        K0();
        D0(0.0f);
    }

    @Override // lfe
    public final void A0(MotionEvent motionEvent, n7 n7Var) {
        nl5 nl5Var = this.Z1.a;
        if (nl5Var.p2) {
            return;
        }
        if (motionEvent.getX() <= n7Var.getLeft() || motionEvent.getX() >= n7Var.getRight() || motionEvent.getY() <= n7Var.getTop() || motionEvent.getY() >= n7Var.getBottom()) {
            nl5Var.g1(nl5Var.x3, null, n7Var, false);
        } else {
            nl5Var.g1(nl5Var.x3, null, n7Var, true);
        }
    }

    @Override // lfe
    public final void C0(String str) {
        rp5 rp5Var = this.M1;
        pca pcaVar = rp5Var.d;
        sp5 sp5Var = rp5Var.x;
        pp5 pp5Var = rp5Var.e;
        if (pp5Var != null) {
            an.r(pp5Var);
            rp5Var.e = null;
        }
        pcaVar.f(null, null);
        TLRPC.Chat chat = sp5Var.O1;
        uca ucaVar = sp5Var.m1;
        pcaVar.g(null, true, false, true, false, chat.id, false, 2, -1);
        if (TextUtils.isEmpty(str)) {
            rp5Var.n = -1;
            return;
        }
        sp5Var.s1.e(true, true);
        ucaVar.a2 = false;
        ucaVar.b2 = false;
        rp5Var.f();
        ucaVar.a2 = true;
        ucaVar.b2 = false;
        rp5Var.h = true;
        int i = rp5Var.n + 1;
        rp5Var.n = i;
        pp5 pp5Var2 = new pp5(rp5Var, str, i, (byte) 0);
        rp5Var.e = pp5Var2;
        an.i3(pp5Var2, 300L);
        un9 adapter = ucaVar.getAdapter();
        on9 on9Var = sp5Var.n1;
        if (adapter != on9Var) {
            ucaVar.setAdapter(on9Var);
        }
    }

    @Override // lfe
    public final void G0() {
        this.B1 = fqd.yh;
        this.C1 = fqd.Ng;
        this.D1 = fqd.Og;
        this.E1 = fqd.ch;
        this.F1 = fqd.Wg;
        this.G1 = fqd.Xg;
        this.H1 = fqd.Ug;
        this.I1 = fqd.ah;
        this.J1 = fqd.Vg;
    }

    public final void I0() {
        if (this.a2) {
            ArrayList arrayList = a03.r(this.a).i0;
            ArrayList arrayList2 = this.R1;
            arrayList2.addAll(arrayList);
            long j = aee.h(this.a).n;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                TLObject tLObject = (TLObject) arrayList2.get(i);
                if (tLObject instanceof TLRPC.TL_contact) {
                    long j2 = ((TLRPC.TL_contact) tLObject).user_id;
                    if (j2 == j || this.X1.h(j2) >= 0 || this.Y1.contains(Long.valueOf(j2))) {
                        arrayList2.remove(i);
                        i--;
                        size--;
                    }
                }
                i++;
            }
            Collections.sort(arrayList2, new cz2(wp7.w1(this.a), ConnectionsManager.getInstance(this.a).getCurrentTime(), (byte) 2));
        }
    }

    public final void J0() {
        dv6 dv6Var;
        TLRPC.Chat chat = this.O1;
        boolean T = xg2.T(chat);
        TLRPC.ChatFull chatFull = this.P1;
        if (T) {
            this.V1 = true;
            ilb ilbVar = this.s1;
            if (ilbVar != null) {
                ilbVar.e(true, false);
            }
            on9 on9Var = this.o1;
            if (on9Var != null) {
                on9Var.f();
            }
            oxc oxcVar = new oxc();
            oxcVar.channel = wp7.k1(chat);
            if (chatFull != null && chatFull.participants_count <= 200) {
                oxcVar.filter = new TLRPC.TL_channelParticipantsRecent();
            } else if (this.S1) {
                oxcVar.filter = new TLRPC.TL_channelParticipantsRecent();
            } else {
                this.N1 = 2;
                oxcVar.filter = new TLRPC.TL_channelParticipantsContacts();
                this.S1 = true;
                J0();
            }
            oxcVar.filter.q = "";
            oxcVar.offset = 0;
            oxcVar.limit = q28.d3;
            ConnectionsManager.getInstance(this.a).sendRequest(oxcVar, new k34(this, oxcVar, (byte) 12));
            return;
        }
        this.V1 = false;
        ArrayList arrayList = this.Q1;
        arrayList.clear();
        this.R1.clear();
        dv6 dv6Var2 = this.T1;
        dv6Var2.b();
        this.U1.b();
        if (chatFull != null) {
            long j = aee.h(this.a).n;
            int size = chatFull.participants.participants.size();
            for (int i = 0; i < size; i++) {
                TLRPC.ChatParticipant chatParticipant = chatFull.participants.participants.get(i);
                long j2 = chatParticipant.user_id;
                if (j2 != j && ((dv6Var = this.X1) == null || dv6Var.h(j2) < 0)) {
                    TLRPC.User b2 = wp7.w1(this.a).b2(Long.valueOf(chatParticipant.user_id));
                    if (!nee.z(b2) && !b2.bot) {
                        arrayList.add(chatParticipant);
                        dv6Var2.k(chatParticipant.user_id, chatParticipant);
                    }
                }
            }
            if (arrayList.isEmpty()) {
                this.a2 = true;
                I0();
            }
        }
        K0();
        on9 on9Var2 = this.o1;
        if (on9Var2 != null) {
            on9Var2.f();
        }
    }

    public final void K0() {
        this.b2 = -1;
        this.d2 = -1;
        this.e2 = -1;
        this.f2 = -1;
        this.g2 = -1;
        this.h2 = -1;
        this.i2 = -1;
        this.c2 = -1;
        boolean z = true;
        this.k2 = 1;
        TLRPC.Chat chat = this.O1;
        if (xg2.t0(chat) || xg2.y(3, chat)) {
            int i = this.k2;
            this.k2 = i + 1;
            this.b2 = i;
        }
        if (!this.V1 || this.W1) {
            ArrayList arrayList = this.R1;
            if (arrayList.isEmpty()) {
                z = false;
            } else {
                int i2 = this.k2;
                int i3 = i2 + 1;
                this.k2 = i3;
                this.f2 = i2;
                this.g2 = i3;
                int size = arrayList.size() + i3;
                this.k2 = size;
                this.h2 = size;
            }
            ArrayList arrayList2 = this.Q1;
            if (!arrayList2.isEmpty()) {
                if (z) {
                    int i4 = this.k2;
                    this.k2 = i4 + 1;
                    this.i2 = i4;
                }
                int i5 = this.k2;
                this.d2 = i5;
                int size2 = arrayList2.size() + i5;
                this.k2 = size2;
                this.e2 = size2;
            }
        }
        if (this.V1) {
            int i6 = this.k2;
            this.k2 = i6 + 1;
            this.j2 = i6;
        }
        int i7 = this.k2;
        this.k2 = i7 + 1;
        this.c2 = i7;
    }
}
