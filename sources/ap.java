// default package

import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.PasskeysActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ap implements fp, uk0, ve, rs7, fy2, d06, vf9, eo9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ap(int i, rv1 rv1Var, yw5 yw5Var, e06 e06Var) {
        this.a = (byte) 7;
        this.c = i;
        this.d = rv1Var;
        this.b = yw5Var;
        this.e = e06Var;
    }

    @Override // d06
    public final boolean A() {
        return false;
    }

    @Override // vf9
    public final void a(yk0 yk0Var, List list) {
        an.h3(new og((Object) yk0Var, this.d, (Object) list, this.c, this.b, this.e, (byte) 11));
    }

    @Override // fy2
    public final void accept(Object obj) {
        jr jrVar = (jr) this.d;
        ((bd7) obj).O(jrVar.b, (xc7) jrVar.c, (kn6) this.b, (p67) this.e, this.c);
    }

    @Override // uk0
    public final void b(yk0 yk0Var, List list) {
        ArrayList arrayList = (ArrayList) this.b;
        TLRPC.Chat chat = (TLRPC.Chat) this.d;
        qhe qheVar = (qhe) this.e;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            w59 w59Var = (w59) it.next();
            t59 a = w59Var.a();
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) obj;
                    String str = tL_premiumGiftCodeOption.store_product;
                    if (str != null && str.equals(w59Var.c)) {
                        tL_premiumGiftCodeOption.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_premiumGiftCodeOption.currency)) * (a.b / 1000000.0d));
                        tL_premiumGiftCodeOption.currency = a.c;
                        break;
                    }
                }
            }
        }
        an.h3(new bq0(chat, this.c, arrayList, qheVar, (byte) 0));
    }

    @Override // d06
    public final void b0(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, boolean z, final TLRPC.VideoSize videoSize) {
        final rv1 rv1Var = (rv1) this.d;
        final yw5 yw5Var = (yw5) this.b;
        final e06 e06Var = (e06) this.e;
        final int i = this.c;
        an.h3(new Runnable() { // from class: kq8
            @Override // java.lang.Runnable
            public final void run() {
                ghd ghdVar = new ghd();
                TLRPC.InputFile inputFile3 = TLRPC.InputFile.this;
                if (inputFile3 != null) {
                    ghdVar.file = inputFile3;
                    ghdVar.flags |= 1;
                }
                TLRPC.InputFile inputFile4 = inputFile2;
                if (inputFile4 != null) {
                    ghdVar.video = inputFile4;
                    int i2 = ghdVar.flags;
                    ghdVar.video_start_ts = d;
                    ghdVar.flags = i2 | 6;
                }
                TLRPC.VideoSize videoSize2 = videoSize;
                if (videoSize2 != null) {
                    ghdVar.video_emoji_markup = videoSize2;
                    ghdVar.flags |= 16;
                }
                int i3 = i;
                ConnectionsManager.getInstance(i3).sendRequest(ghdVar, new vw0(i3, photoSize2, photoSize, rv1Var, yw5Var, (byte) 9));
                e06Var.i();
            }
        });
    }

    @Override // fp
    public final void c(CharSequence charSequence) {
        hp hpVar = (hp) this.d;
        ArrayList arrayList = (ArrayList) this.b;
        ArrayList arrayList2 = (ArrayList) this.e;
        StaticLayout j = hpVar.j(this.c - ((int) Math.ceil(Math.min(hpVar.d, hpVar.j))), charSequence);
        ep epVar = new ep(hpVar, j, hpVar.d, arrayList.size());
        ep epVar2 = new ep(hpVar, j, hpVar.j, arrayList2.size());
        arrayList2.add(epVar);
        arrayList.add(epVar2);
        float f = hpVar.d;
        float f2 = epVar.f;
        hpVar.d = f + f2;
        hpVar.j += f2;
        hpVar.f(epVar);
        hpVar.g(epVar2);
    }

    @Override // eo9
    public final boolean e(int i, View view) {
        mea meaVar = (mea) this.d;
        e eVar = (e) this.b;
        krd krdVar = (krd) this.e;
        ArrayList arrayList = meaVar.r;
        if (i >= 0 && i < arrayList.size()) {
            int i2 = this.c;
            if (mfe.h(i2).p()) {
                if (!mfe.h(i2).p()) {
                    new w19(eVar, 24, true).show();
                    return true;
                }
                kea keaVar = ((lea) view).a;
                if (keaVar != null) {
                    keaVar.q();
                }
                jea jeaVar = (jea) arrayList.get(i);
                y66 K = y66.K(eVar, view);
                K.i = (byte) 3;
                K.b(R.drawable.menu_tag_rename, qo6.M0(TextUtils.isEmpty(jeaVar.c) ? 2131745443 : 2131745431, null), new wg6((Object) meaVar, i2, (Object) jeaVar, (Object) krdVar, (byte) 26), false);
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // d06
    public final boolean g() {
        return true;
    }

    @Override // d06
    public final zt8 getCloseIntoObject() {
        return null;
    }

    @Override // d06
    public final String getInitialSearchString() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ve
    public final void o(df dfVar, int i) {
        int i2;
        vxc vxcVar;
        byte b = this.a;
        int i3 = this.c;
        Object obj = this.e;
        Object obj2 = this.b;
        Object obj3 = this.d;
        byte b2 = 1;
        switch (b) {
            case 2:
                mh1 mh1Var = (mh1) obj3;
                cgc cgcVar = (cgc) obj2;
                View view = (View) obj;
                boolean z = cgcVar.active;
                String str = cgcVar.username;
                boolean z2 = !z;
                uh1 uh1Var = mh1Var.a;
                long j = uh1Var.y;
                if (j == 0) {
                    quc qucVar = new quc();
                    qucVar.username = str;
                    qucVar.active = z2;
                    vxcVar = qucVar;
                } else {
                    vxc vxcVar2 = new vxc();
                    i2 = ((e) uh1Var).currentAccount;
                    vxcVar2.bot = kq7.w1(i2).s1(j);
                    vxcVar2.username = str;
                    vxcVar2.active = z2;
                    vxcVar = vxcVar2;
                }
                uh1Var.getConnectionsManager().sendRequest(vxcVar, new kh1(mh1Var, str, this.c, z2, cgcVar, z));
                uh1Var.x.add(cgcVar.username);
                ((qh1) view).setLoading(true);
                break;
            case 3:
                q63 q63Var = (q63) obj3;
                z71 z71Var = (z71) obj2;
                fgd fgdVar = (fgd) obj;
                if (!z71Var.U) {
                    z71Var.setLoading(true);
                    fgdVar.revoke = true;
                    ConnectionsManager.getInstance(i3).sendRequest(fgdVar, new o63(q63Var, z71Var, b2));
                    break;
                }
                break;
            case 4:
            case 5:
            default:
                s1b s1bVar = (s1b) obj3;
                vh7 vh7Var = (vh7) obj;
                df[] dfVarArr = {new df(3, (krd) obj2, s1bVar.getContext())};
                a5d a5dVar = new a5d();
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) vh7Var.k.media;
                TLRPC.TL_inputMediaPoll tL_inputMediaPoll = new TLRPC.TL_inputMediaPoll();
                TLRPC.TL_poll tL_poll = new TLRPC.TL_poll();
                tL_inputMediaPoll.poll = tL_poll;
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                tL_poll.id = poll.id;
                tL_poll.question = poll.question;
                tL_poll.answers = poll.answers;
                tL_poll.closed = true;
                a5dVar.media = tL_inputMediaPoll;
                int i4 = this.c;
                a5dVar.peer = kq7.w1(i4).n1(s1bVar.c1);
                a5dVar.id = vh7Var.i1();
                an.i3(new sya(dfVarArr, i4, ConnectionsManager.getInstance(i4).sendRequest(a5dVar, new fj((Object) s1bVar, (Object) dfVarArr, i4, (Object) a5dVar, (byte) 9)), b2), 500L);
                break;
            case 6:
                ((PasskeysActivity) obj3).k0((m6c) obj2, (String) obj, i3);
                break;
        }
    }

    @Override // rs7
    public final void p(boolean z) {
        zp3 zp3Var = (zp3) this.d;
        ArrayList arrayList = (ArrayList) this.b;
        HashSet hashSet = (HashSet) this.e;
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        UndoView D3 = zp3Var.D3();
        int i = this.c;
        if (D3 != null) {
            D3.n(arrayList2, i == 102 ? 27 : 26, null, null, new hn3(zp3Var, i, arrayList2, z, hashSet), null);
        }
        zp3Var.H3(i == 103);
    }

    public /* synthetic */ ap(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = obj2;
        this.e = obj3;
    }

    public /* synthetic */ ap(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = i;
        this.e = obj3;
    }

    public /* synthetic */ ap(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.e = obj3;
        this.c = i;
    }

    public /* synthetic */ ap(ArrayList arrayList, TLRPC.Chat chat, int i, qhe qheVar) {
        this.a = (byte) 1;
        this.b = arrayList;
        this.d = chat;
        this.c = i;
        this.e = qheVar;
    }

    @Override // d06
    public final void a0() {
    }

    @Override // d06
    public final void L(float f) {
    }

    @Override // d06
    public final void U(boolean z, boolean z2) {
    }
}
