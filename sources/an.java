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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class an implements fn, ci0, fd, mh7, xt2, bq5, w19, ha9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ an(int i, et1 et1Var, zm5 zm5Var, cq5 cq5Var) {
        this.a = (byte) 7;
        this.c = i;
        this.d = et1Var;
        this.b = zm5Var;
        this.e = cq5Var;
    }

    @Override // mh7
    public final void A(boolean z) {
        gk3 gk3Var = (gk3) this.d;
        ArrayList arrayList = (ArrayList) this.b;
        HashSet hashSet = (HashSet) this.e;
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        UndoView v3 = gk3Var.v3();
        int i = this.c;
        if (v3 != null) {
            v3.n(arrayList2, i == 102 ? 27 : 26, null, null, new mh3(gk3Var, i, arrayList2, z, hashSet), null);
        }
        gk3Var.z3(i == 103);
    }

    @Override // bq5
    public final void T(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, boolean z, final TLRPC.VideoSize videoSize) {
        final et1 et1Var = (et1) this.d;
        final zm5 zm5Var = (zm5) this.b;
        final cq5 cq5Var = (cq5) this.e;
        final int i = this.c;
        hl.d3(new Runnable() { // from class: zc8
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
                ConnectionsManager.getInstance(i3).sendRequest(tL_photos_uploadProfilePhoto, new eu0(i3, (Object) photoSize2, (Object) photoSize, (Object) et1Var, (Object) zm5Var, (byte) 9));
                cq5Var.i();
            }
        });
    }

    @Override // w19
    public final void a(gi0 gi0Var, List list) {
        hl.d3(new te((Object) gi0Var, this.d, (Object) list, this.c, this.b, this.e, (byte) 10));
    }

    @Override // xt2
    public final void accept(Object obj) {
        kp kpVar = (kp) this.d;
        ((e27) obj).O(kpVar.b, (a27) kpVar.c, (rc6) this.b, (pv6) this.e, this.c);
    }

    @Override // fn
    public final void b(CharSequence charSequence) {
        hn hnVar = (hn) this.d;
        ArrayList arrayList = (ArrayList) this.b;
        ArrayList arrayList2 = (ArrayList) this.e;
        StaticLayout j = hnVar.j(this.c - ((int) Math.ceil(Math.min(hnVar.d, hnVar.j))), charSequence);
        en enVar = new en(hnVar, j, hnVar.d, arrayList.size());
        en enVar2 = new en(hnVar, j, hnVar.j, arrayList2.size());
        arrayList2.add(enVar);
        arrayList.add(enVar2);
        float f = hnVar.d;
        float f2 = enVar.f;
        hnVar.d = f + f2;
        hnVar.j += f2;
        hnVar.f(enVar);
        hnVar.g(enVar2);
    }

    @Override // ci0
    public final void c(gi0 gi0Var, List list) {
        ArrayList arrayList = (ArrayList) this.b;
        TLRPC.Chat chat = (TLRPC.Chat) this.d;
        ngc ngcVar = (ngc) this.e;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ls8 ls8Var = (ls8) it.next();
            is8 a = ls8Var.a();
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) obj;
                    String str = tL_premiumGiftCodeOption.store_product;
                    if (str != null && str.equals(ls8Var.c)) {
                        tL_premiumGiftCodeOption.amount = (long) (Math.pow(10.0d, di0.h().g(tL_premiumGiftCodeOption.currency)) * (a.b / 1000000.0d));
                        tL_premiumGiftCodeOption.currency = a.c;
                        break;
                    }
                }
            }
        }
        hl.d3(new gn0(chat, this.c, arrayList, ngcVar, (byte) 0));
    }

    @Override // ha9
    public final boolean d(int i, View view) {
        g0a g0aVar = (g0a) this.d;
        e eVar = (e) this.b;
        trb trbVar = (trb) this.e;
        ArrayList arrayList = g0aVar.r;
        if (i >= 0 && i < arrayList.size()) {
            int i2 = this.c;
            if (wec.h(i2).p()) {
                if (!wec.h(i2).p()) {
                    new io8(eVar, 24, true).show();
                    return true;
                }
                e0a e0aVar = ((f0a) view).a;
                if (e0aVar != null) {
                    e0aVar.p();
                }
                d0a d0aVar = (d0a) arrayList.get(i);
                jw5 K = jw5.K(eVar, view);
                K.i = (byte) 3;
                K.b(R.drawable.menu_tag_rename, xd6.M0(TextUtils.isEmpty(d0aVar.c) ? 2131745601 : 2131745589, null), new d66((Object) g0aVar, i2, (Object) d0aVar, (Object) trbVar, (byte) 24), false);
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // bq5
    public final boolean f() {
        return true;
    }

    @Override // bq5
    public final ng8 getCloseIntoObject() {
        return null;
    }

    @Override // bq5
    public final String getInitialSearchString() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fd
    public final void u(id idVar, int i) {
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
                final oe1 oe1Var = (oe1) obj3;
                final TLRPC.TL_username tL_username = (TLRPC.TL_username) obj2;
                View view = (View) obj;
                final boolean z = tL_username.active;
                final String str = tL_username.username;
                final boolean z2 = !z;
                xe1 xe1Var = oe1Var.a;
                long j = xe1Var.y;
                if (j == 0) {
                    TL_account.toggleUsername toggleusername2 = new TL_account.toggleUsername();
                    toggleusername2.username = str;
                    toggleusername2.active = z2;
                    toggleusername = toggleusername2;
                } else {
                    TL_bots.toggleUsername toggleusername3 = new TL_bots.toggleUsername();
                    i2 = ((e) xe1Var).currentAccount;
                    toggleusername3.bot = ef7.s1(i2).o1(j);
                    toggleusername3.username = str;
                    toggleusername3.active = z2;
                    toggleusername = toggleusername3;
                }
                ConnectionsManager connectionsManager = xe1Var.getConnectionsManager();
                final int i4 = this.c;
                connectionsManager.sendRequest(toggleusername, new RequestDelegate() { // from class: me1
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        hl.d3(new ne1(oe1.this, str, tLObject, i4, z2, tL_error, tL_username, z));
                    }
                });
                xe1Var.x.add(tL_username.username);
                ((te1) view).setLoading(true);
                break;
            case 3:
                i23 i23Var = (i23) obj3;
                d51 d51Var = (d51) obj2;
                TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = (TL_phone.getGroupCallStreamRtmpUrl) obj;
                if (!d51Var.R) {
                    d51Var.setLoading(true);
                    getgroupcallstreamrtmpurl.revoke = true;
                    ConnectionsManager.getInstance(i3).sendRequest(getgroupcallstreamrtmpurl, new g23(i23Var, d51Var, b2));
                    break;
                }
                break;
            case 4:
            case 5:
            default:
                yma ymaVar = (yma) obj3;
                a77 a77Var = (a77) obj;
                id[] idVarArr = {new id(3, (trb) obj2, ymaVar.getContext())};
                TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) a77Var.k.media;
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
                tL_messages_editMessage.peer = ef7.s1(i5).j1(ymaVar.m1);
                tL_messages_editMessage.id = a77Var.e1();
                tL_messages_editMessage.flags |= TLObject.FLAG_14;
                hl.e3(new rja(idVarArr, i5, ConnectionsManager.getInstance(i5).sendRequest(tL_messages_editMessage, new lh((Object) ymaVar, (Object) idVarArr, i5, (Object) tL_messages_editMessage, (byte) 9)), b2), 500L);
                break;
            case 6:
                ((PasskeysActivity) obj3).b0((TL_account.Passkey) obj2, (String) obj, i3);
                break;
        }
    }

    @Override // bq5
    public final boolean w() {
        return false;
    }

    public /* synthetic */ an(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = obj2;
        this.e = obj3;
    }

    public /* synthetic */ an(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = i;
        this.e = obj3;
    }

    public /* synthetic */ an(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.e = obj3;
        this.c = i;
    }

    public /* synthetic */ an(ArrayList arrayList, TLRPC.Chat chat, int i, ngc ngcVar) {
        this.a = (byte) 1;
        this.b = arrayList;
        this.d = chat;
        this.c = i;
        this.e = ngcVar;
    }

    @Override // bq5
    public final void G(float f) {
    }

    @Override // bq5
    public final void S() {
    }

    @Override // bq5
    public final void N(boolean z, boolean z2) {
    }
}
