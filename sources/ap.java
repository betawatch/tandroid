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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ap implements fp, uk0, ve, ds7, ey2, b06, ve9, fn9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ap(int i, qv1 qv1Var, ww5 ww5Var, c06 c06Var) {
        this.a = (byte) 7;
        this.c = i;
        this.d = qv1Var;
        this.b = ww5Var;
        this.e = c06Var;
    }

    @Override // b06
    public final boolean A() {
        return false;
    }

    @Override // ve9
    public final void a(yk0 yk0Var, List list) {
        an.h3(new og((Object) yk0Var, this.d, (Object) list, this.c, this.b, this.e, (byte) 11));
    }

    @Override // ey2
    public final void accept(Object obj) {
        jr jrVar = (jr) this.d;
        ((nc7) obj).O(jrVar.b, (jc7) jrVar.c, (in6) this.b, (b67) this.e, this.c);
    }

    @Override // uk0
    public final void b(yk0 yk0Var, List list) {
        ArrayList arrayList = (ArrayList) this.b;
        TLRPC.Chat chat = (TLRPC.Chat) this.d;
        ege egeVar = (ege) this.e;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            x49 x49Var = (x49) it.next();
            u49 a = x49Var.a();
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) obj;
                    String str = tL_premiumGiftCodeOption.store_product;
                    if (str != null && str.equals(x49Var.c)) {
                        tL_premiumGiftCodeOption.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_premiumGiftCodeOption.currency)) * (a.b / 1000000.0d));
                        tL_premiumGiftCodeOption.currency = a.c;
                        break;
                    }
                }
            }
        }
        an.h3(new bq0(chat, this.c, arrayList, egeVar, (byte) 0));
    }

    @Override // b06
    public final void b0(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, boolean z, final TLRPC.VideoSize videoSize) {
        final qv1 qv1Var = (qv1) this.d;
        final ww5 ww5Var = (ww5) this.b;
        final c06 c06Var = (c06) this.e;
        final int i = this.c;
        an.h3(new Runnable() { // from class: kp8
            @Override // java.lang.Runnable
            public final void run() {
                wfd wfdVar = new wfd();
                TLRPC.InputFile inputFile3 = TLRPC.InputFile.this;
                if (inputFile3 != null) {
                    wfdVar.file = inputFile3;
                    wfdVar.flags |= 1;
                }
                TLRPC.InputFile inputFile4 = inputFile2;
                if (inputFile4 != null) {
                    wfdVar.video = inputFile4;
                    int i2 = wfdVar.flags;
                    wfdVar.video_start_ts = d;
                    wfdVar.flags = i2 | 6;
                }
                TLRPC.VideoSize videoSize2 = videoSize;
                if (videoSize2 != null) {
                    wfdVar.video_emoji_markup = videoSize2;
                    wfdVar.flags |= 16;
                }
                int i3 = i;
                ConnectionsManager.getInstance(i3).sendRequest(wfdVar, new vw0(i3, photoSize2, photoSize, qv1Var, ww5Var, (byte) 9));
                c06Var.i();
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

    @Override // fn9
    public final boolean e(int i, View view) {
        nda ndaVar = (nda) this.d;
        e eVar = (e) this.b;
        bqd bqdVar = (bqd) this.e;
        ArrayList arrayList = ndaVar.r;
        if (i >= 0 && i < arrayList.size()) {
            int i2 = this.c;
            if (aee.h(i2).p()) {
                if (!aee.h(i2).p()) {
                    new w09(eVar, 24, true).show();
                    return true;
                }
                lda ldaVar = ((mda) view).a;
                if (ldaVar != null) {
                    ldaVar.q();
                }
                kda kdaVar = (kda) arrayList.get(i);
                w66 K = w66.K(eVar, view);
                K.i = (byte) 3;
                K.b(R.drawable.menu_tag_rename, oo6.M0(TextUtils.isEmpty(kdaVar.c) ? 2131745443 : 2131745431, null), new ug6((Object) ndaVar, i2, (Object) kdaVar, (Object) bqdVar, (byte) 26), false);
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // b06
    public final boolean g() {
        return true;
    }

    @Override // b06
    public final zs8 getCloseIntoObject() {
        return null;
    }

    @Override // b06
    public final String getInitialSearchString() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ve
    public final void o(df dfVar, int i) {
        int i2;
        nwc nwcVar;
        byte b = this.a;
        int i3 = this.c;
        Object obj = this.e;
        Object obj2 = this.b;
        Object obj3 = this.d;
        byte b2 = 1;
        switch (b) {
            case 2:
                lh1 lh1Var = (lh1) obj3;
                uec uecVar = (uec) obj2;
                View view = (View) obj;
                boolean z = uecVar.active;
                String str = uecVar.username;
                boolean z2 = !z;
                th1 th1Var = lh1Var.a;
                long j = th1Var.y;
                if (j == 0) {
                    itc itcVar = new itc();
                    itcVar.username = str;
                    itcVar.active = z2;
                    nwcVar = itcVar;
                } else {
                    nwc nwcVar2 = new nwc();
                    i2 = ((e) th1Var).currentAccount;
                    nwcVar2.bot = wp7.w1(i2).s1(j);
                    nwcVar2.username = str;
                    nwcVar2.active = z2;
                    nwcVar = nwcVar2;
                }
                th1Var.getConnectionsManager().sendRequest(nwcVar, new jh1(lh1Var, str, this.c, z2, uecVar, z));
                th1Var.x.add(uecVar.username);
                ((ph1) view).setLoading(true);
                break;
            case 3:
                p63 p63Var = (p63) obj3;
                y71 y71Var = (y71) obj2;
                ved vedVar = (ved) obj;
                if (!y71Var.U) {
                    y71Var.setLoading(true);
                    vedVar.revoke = true;
                    ConnectionsManager.getInstance(i3).sendRequest(vedVar, new n63(p63Var, y71Var, b2));
                    break;
                }
                break;
            case 4:
            case 5:
            default:
                t0b t0bVar = (t0b) obj3;
                hh7 hh7Var = (hh7) obj;
                df[] dfVarArr = {new df(3, (bqd) obj2, t0bVar.getContext())};
                s3d s3dVar = new s3d();
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) hh7Var.k.media;
                TLRPC.TL_inputMediaPoll tL_inputMediaPoll = new TLRPC.TL_inputMediaPoll();
                TLRPC.TL_poll tL_poll = new TLRPC.TL_poll();
                tL_inputMediaPoll.poll = tL_poll;
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                tL_poll.id = poll.id;
                tL_poll.question = poll.question;
                tL_poll.answers = poll.answers;
                tL_poll.closed = true;
                s3dVar.media = tL_inputMediaPoll;
                int i4 = this.c;
                s3dVar.peer = wp7.w1(i4).n1(t0bVar.c1);
                s3dVar.id = hh7Var.i1();
                an.i3(new txa(dfVarArr, i4, ConnectionsManager.getInstance(i4).sendRequest(s3dVar, new fj((Object) t0bVar, (Object) dfVarArr, i4, (Object) s3dVar, (byte) 9)), b2), 500L);
                break;
            case 6:
                ((PasskeysActivity) obj3).k0((e5c) obj2, (String) obj, i3);
                break;
        }
    }

    @Override // ds7
    public final void p(boolean z) {
        yp3 yp3Var = (yp3) this.d;
        ArrayList arrayList = (ArrayList) this.b;
        HashSet hashSet = (HashSet) this.e;
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        UndoView D3 = yp3Var.D3();
        int i = this.c;
        if (D3 != null) {
            D3.n(arrayList2, i == 102 ? 27 : 26, null, null, new gn3(yp3Var, i, arrayList2, z, hashSet), null);
        }
        yp3Var.H3(i == 103);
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

    public /* synthetic */ ap(ArrayList arrayList, TLRPC.Chat chat, int i, ege egeVar) {
        this.a = (byte) 1;
        this.b = arrayList;
        this.d = chat;
        this.c = i;
        this.e = egeVar;
    }

    @Override // b06
    public final void a0() {
    }

    @Override // b06
    public final void L(float f) {
    }

    @Override // b06
    public final void U(boolean z, boolean z2) {
    }
}
