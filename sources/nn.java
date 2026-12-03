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
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.PasskeysActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nn implements sn, aj0, nd, gj7, lv2, tr5, r39, cc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ nn(int i, eu1 eu1Var, so5 so5Var, ur5 ur5Var) {
        this.a = (byte) 7;
        this.c = i;
        this.d = eu1Var;
        this.b = so5Var;
        this.e = ur5Var;
    }

    @Override // tr5
    public final void V(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, boolean z, final TLRPC.VideoSize videoSize) {
        final eu1 eu1Var = (eu1) this.d;
        final so5 so5Var = (so5) this.b;
        final ur5 ur5Var = (ur5) this.e;
        final int i = this.c;
        pl.e3(new Runnable() { // from class: te8
            @Override // java.lang.Runnable
            public final void run() {
                TLRPC.TL_photos_uploadProfilePhoto tL_photos_uploadProfilePhoto = new TLRPC.TL_photos_uploadProfilePhoto();
                TLRPC.InputFile inputFile3 = TLRPC.InputFile.this;
                if (inputFile3 != null) {
                    tL_photos_uploadProfilePhoto.file = inputFile3;
                    tL_photos_uploadProfilePhoto.flags |= 1;
                }
                TLRPC.InputFile inputFile4 = inputFile2;
                if (inputFile4 != null) {
                    tL_photos_uploadProfilePhoto.video = inputFile4;
                    int i2 = tL_photos_uploadProfilePhoto.flags;
                    tL_photos_uploadProfilePhoto.video_start_ts = d;
                    tL_photos_uploadProfilePhoto.flags = i2 | 6;
                }
                TLRPC.VideoSize videoSize2 = videoSize;
                if (videoSize2 != null) {
                    tL_photos_uploadProfilePhoto.video_emoji_markup = videoSize2;
                    tL_photos_uploadProfilePhoto.flags |= 16;
                }
                int i3 = i;
                ConnectionsManager.getInstance(i3).sendRequest(tL_photos_uploadProfilePhoto, new dv0(i3, (Object) photoSize2, (Object) photoSize, (Object) eu1Var, (Object) so5Var, (byte) 9));
                ur5Var.i();
            }
        });
    }

    @Override // r39
    public final void a(fj0 fj0Var, List list) {
        pl.e3(new bf((Object) fj0Var, this.d, (Object) list, this.c, this.b, this.e, (byte) 10));
    }

    @Override // lv2
    public final void accept(Object obj) {
        xp xpVar = (xp) this.d;
        ((x37) obj).O(xpVar.b, (t37) xpVar.c, (ke6) this.b, (hx6) this.e, this.c);
    }

    @Override // sn
    public final void b(CharSequence charSequence) {
        un unVar = (un) this.d;
        ArrayList arrayList = (ArrayList) this.b;
        ArrayList arrayList2 = (ArrayList) this.e;
        StaticLayout j = unVar.j(this.c - ((int) Math.ceil(Math.min(unVar.d, unVar.j))), charSequence);
        rn rnVar = new rn(unVar, j, unVar.d, arrayList.size());
        rn rnVar2 = new rn(unVar, j, unVar.j, arrayList2.size());
        arrayList2.add(rnVar);
        arrayList.add(rnVar2);
        float f = unVar.d;
        float f2 = rnVar.f;
        unVar.d = f + f2;
        unVar.j += f2;
        unVar.f(rnVar);
        unVar.g(rnVar2);
    }

    @Override // cc9
    public final boolean c(int i, View view) {
        a2a a2aVar = (a2a) this.d;
        e eVar = (e) this.b;
        stb stbVar = (stb) this.e;
        ArrayList arrayList = a2aVar.r;
        if (i >= 0 && i < arrayList.size()) {
            int i2 = this.c;
            if (ygc.h(i2).p()) {
                if (!ygc.h(i2).p()) {
                    new dq8(eVar, 24, true).show();
                    return true;
                }
                y1a y1aVar = ((z1a) view).a;
                if (y1aVar != null) {
                    y1aVar.p();
                }
                x1a x1aVar = (x1a) arrayList.get(i);
                dy5 K = dy5.K(eVar, view);
                K.i = (byte) 3;
                K.b(R.drawable.menu_tag_rename, qf6.M0(TextUtils.isEmpty(x1aVar.c) ? 2131745594 : 2131745582, null), new w76((Object) a2aVar, i2, (Object) x1aVar, (Object) stbVar, (byte) 25), false);
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // tr5
    public final boolean d() {
        return true;
    }

    @Override // aj0
    public final void f(fj0 fj0Var, List list) {
        ArrayList arrayList = (ArrayList) this.b;
        TLRPC.Chat chat = (TLRPC.Chat) this.d;
        qic qicVar = (qic) this.e;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            gu8 gu8Var = (gu8) it.next();
            cu8 a = gu8Var.a();
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) obj;
                    String str = tL_premiumGiftCodeOption.store_product;
                    if (str != null && str.equals(gu8Var.c)) {
                        tL_premiumGiftCodeOption.amount = (long) (Math.pow(10.0d, bj0.h().g(tL_premiumGiftCodeOption.currency)) * (a.b / 1000000.0d));
                        tL_premiumGiftCodeOption.currency = a.c;
                        break;
                    }
                }
            }
        }
        pl.e3(new eo0(chat, this.c, arrayList, qicVar, (byte) 0));
    }

    @Override // tr5
    public final ii8 getCloseIntoObject() {
        return null;
    }

    @Override // tr5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // gj7
    public final void i(boolean z) {
        sl3 sl3Var = (sl3) this.d;
        ArrayList arrayList = (ArrayList) this.b;
        HashSet hashSet = (HashSet) this.e;
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        UndoView w3 = sl3Var.w3();
        int i = this.c;
        if (w3 != null) {
            w3.n(arrayList2, i == 102 ? 27 : 26, null, null, new zi3(sl3Var, i, arrayList2, z, hashSet), null);
        }
        sl3Var.A3(i == 103);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nd
    public final void n(qd qdVar, int i) {
        int i2;
        TL_bots.toggleUsername toggleusername;
        byte b = this.a;
        int i3 = this.c;
        Object obj = this.e;
        Object obj2 = this.b;
        Object obj3 = this.d;
        byte b2 = 1;
        switch (b) {
            case 2:
                final of1 of1Var = (of1) obj3;
                final TLRPC.TL_username tL_username = (TLRPC.TL_username) obj2;
                View view = (View) obj;
                final boolean z = tL_username.active;
                final String str = tL_username.username;
                final boolean z2 = !z;
                xf1 xf1Var = of1Var.a;
                long j = xf1Var.y;
                if (j == 0) {
                    TL_account.toggleUsername toggleusername2 = new TL_account.toggleUsername();
                    toggleusername2.username = str;
                    toggleusername2.active = z2;
                    toggleusername = toggleusername2;
                } else {
                    TL_bots.toggleUsername toggleusername3 = new TL_bots.toggleUsername();
                    i2 = ((e) xf1Var).currentAccount;
                    toggleusername3.bot = ah7.s1(i2).o1(j);
                    toggleusername3.username = str;
                    toggleusername3.active = z2;
                    toggleusername = toggleusername3;
                }
                ConnectionsManager connectionsManager = xf1Var.getConnectionsManager();
                final int i4 = this.c;
                connectionsManager.sendRequest(toggleusername, new RequestDelegate() { // from class: mf1
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        pl.e3(new nf1(of1.this, str, tLObject, i4, z2, tL_error, tL_username, z));
                    }
                });
                xf1Var.x.add(tL_username.username);
                ((tf1) view).setLoading(true);
                break;
            case 3:
                w33 w33Var = (w33) obj3;
                b61 b61Var = (b61) obj2;
                TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = (TL_phone.getGroupCallStreamRtmpUrl) obj;
                if (!b61Var.R) {
                    b61Var.setLoading(true);
                    getgroupcallstreamrtmpurl.revoke = true;
                    ConnectionsManager.getInstance(i3).sendRequest(getgroupcallstreamrtmpurl, new u33(w33Var, b61Var, b2));
                    break;
                }
                break;
            case 4:
            case 5:
            default:
                uoa uoaVar = (uoa) obj3;
                u87 u87Var = (u87) obj;
                qd[] qdVarArr = {new qd(3, (stb) obj2, uoaVar.getContext())};
                TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) u87Var.k.media;
                TLRPC.TL_inputMediaPoll tL_inputMediaPoll = new TLRPC.TL_inputMediaPoll();
                TLRPC.TL_poll tL_poll = new TLRPC.TL_poll();
                tL_inputMediaPoll.poll = tL_poll;
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                tL_poll.id = poll.id;
                tL_poll.question = poll.question;
                tL_poll.answers = poll.answers;
                tL_poll.closed = true;
                tL_messages_editMessage.media = tL_inputMediaPoll;
                int i5 = this.c;
                tL_messages_editMessage.peer = ah7.s1(i5).j1(uoaVar.m1);
                tL_messages_editMessage.id = u87Var.f1();
                tL_messages_editMessage.flags |= TLObject.FLAG_14;
                pl.f3(new ola(qdVarArr, i5, ConnectionsManager.getInstance(i5).sendRequest(tL_messages_editMessage, new th((Object) uoaVar, (Object) qdVarArr, i5, (Object) tL_messages_editMessage, (byte) 9)), b2), 500L);
                break;
            case 6:
                ((PasskeysActivity) obj3).c0((TL_account.Passkey) obj2, (String) obj, i3);
                break;
        }
    }

    @Override // tr5
    public final boolean x() {
        return false;
    }

    public /* synthetic */ nn(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = obj2;
        this.e = obj3;
    }

    public /* synthetic */ nn(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = i;
        this.e = obj3;
    }

    public /* synthetic */ nn(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.e = obj3;
        this.c = i;
    }

    public /* synthetic */ nn(ArrayList arrayList, TLRPC.Chat chat, int i, qic qicVar) {
        this.a = (byte) 1;
        this.b = arrayList;
        this.d = chat;
        this.c = i;
        this.e = qicVar;
    }

    @Override // tr5
    public final void J(float f) {
    }

    @Override // tr5
    public final void U() {
    }

    @Override // tr5
    public final void P(boolean z, boolean z2) {
    }
}
