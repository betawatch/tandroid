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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ao implements go, cj0, fe, fh7, tu2, tp5, v09, k99 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ao(int i, bu1 bu1Var, qm5 qm5Var, up5 up5Var) {
        this.a = (byte) 7;
        this.c = i;
        this.d = bu1Var;
        this.b = qm5Var;
        this.e = up5Var;
    }

    @Override // fh7
    public final void A(boolean z) {
        bl3 bl3Var = (bl3) this.d;
        ArrayList arrayList = (ArrayList) this.b;
        HashSet hashSet = (HashSet) this.e;
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        UndoView w3 = bl3Var.w3();
        int i = this.c;
        if (w3 != null) {
            w3.n(arrayList2, i == 102 ? 27 : 26, null, null, new ii3(bl3Var, i, arrayList2, z, hashSet), null);
        }
        bl3Var.A3(i == 103);
    }

    @Override // tp5
    public final void U(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, boolean z, final TLRPC.VideoSize videoSize) {
        final bu1 bu1Var = (bu1) this.d;
        final qm5 qm5Var = (qm5) this.b;
        final up5 up5Var = (up5) this.e;
        final int i = this.c;
        hm.c3(new Runnable() { // from class: bc8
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
                ConnectionsManager.getInstance(i3).sendRequest(tL_photos_uploadProfilePhoto, new ev0(i3, (Object) photoSize2, (Object) photoSize, (Object) bu1Var, (Object) qm5Var, (byte) 9));
                up5Var.i();
            }
        });
    }

    @Override // v09
    public final void a(gj0 gj0Var, List list) {
        hm.c3(new uf((Object) gj0Var, this.d, (Object) list, this.c, this.b, this.e, (byte) 10));
    }

    @Override // tu2
    public final void accept(Object obj) {
        kq kqVar = (kq) this.d;
        ((w17) obj).O(kqVar.b, (s17) kqVar.c, (ic6) this.b, (hv6) this.e, this.c);
    }

    @Override // cj0
    public final void b(gj0 gj0Var, List list) {
        ArrayList arrayList = (ArrayList) this.b;
        TLRPC.Chat chat = (TLRPC.Chat) this.d;
        rfc rfcVar = (rfc) this.e;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            kr8 kr8Var = (kr8) it.next();
            hr8 a = kr8Var.a();
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) obj;
                    String str = tL_premiumGiftCodeOption.store_product;
                    if (str != null && str.equals(kr8Var.c)) {
                        tL_premiumGiftCodeOption.amount = (long) (Math.pow(10.0d, dj0.h().g(tL_premiumGiftCodeOption.currency)) * (a.b / 1000000.0d));
                        tL_premiumGiftCodeOption.currency = a.c;
                        break;
                    }
                }
            }
        }
        hm.c3(new go0(chat, this.c, arrayList, rfcVar, (byte) 0));
    }

    @Override // go
    public final void c(CharSequence charSequence) {
        io ioVar = (io) this.d;
        ArrayList arrayList = (ArrayList) this.b;
        ArrayList arrayList2 = (ArrayList) this.e;
        StaticLayout j = ioVar.j(this.c - ((int) Math.ceil(Math.min(ioVar.d, ioVar.j))), charSequence);
        fo foVar = new fo(ioVar, j, ioVar.d, arrayList.size());
        fo foVar2 = new fo(ioVar, j, ioVar.j, arrayList2.size());
        arrayList2.add(foVar);
        arrayList.add(foVar2);
        float f = ioVar.d;
        float f2 = foVar.f;
        ioVar.d = f + f2;
        ioVar.j += f2;
        ioVar.f(foVar);
        ioVar.g(foVar2);
    }

    @Override // k99
    public final boolean d(int i, View view) {
        iz9 iz9Var = (iz9) this.d;
        e eVar = (e) this.b;
        wqb wqbVar = (wqb) this.e;
        ArrayList arrayList = iz9Var.r;
        if (i >= 0 && i < arrayList.size()) {
            int i2 = this.c;
            if (aec.h(i2).p()) {
                if (!aec.h(i2).p()) {
                    new jn8(eVar, 24, true).show();
                    return true;
                }
                gz9 gz9Var = ((hz9) view).a;
                if (gz9Var != null) {
                    gz9Var.p();
                }
                fz9 fz9Var = (fz9) arrayList.get(i);
                bw5 I = bw5.I(eVar, view);
                I.i = (byte) 3;
                I.b(R.drawable.menu_tag_rename, nd6.M0(TextUtils.isEmpty(fz9Var.c) ? 2131745577 : 2131745565, null), new v56((Object) iz9Var, i2, (Object) fz9Var, (Object) wqbVar, (byte) 25), false);
                I.a0();
                return true;
            }
        }
        return false;
    }

    @Override // tp5
    public final boolean f() {
        return true;
    }

    @Override // tp5
    public final pf8 getCloseIntoObject() {
        return null;
    }

    @Override // tp5
    public final String getInitialSearchString() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fe
    public final void v(ie ieVar, int i) {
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
                final mf1 mf1Var = (mf1) obj3;
                final TLRPC.TL_username tL_username = (TLRPC.TL_username) obj2;
                View view = (View) obj;
                final boolean z = tL_username.active;
                final String str = tL_username.username;
                final boolean z2 = !z;
                vf1 vf1Var = mf1Var.a;
                long j = vf1Var.y;
                if (j == 0) {
                    TL_account.toggleUsername toggleusername2 = new TL_account.toggleUsername();
                    toggleusername2.username = str;
                    toggleusername2.active = z2;
                    toggleusername = toggleusername2;
                } else {
                    TL_bots.toggleUsername toggleusername3 = new TL_bots.toggleUsername();
                    i2 = ((e) vf1Var).currentAccount;
                    toggleusername3.bot = ye7.t1(i2).p1(j);
                    toggleusername3.username = str;
                    toggleusername3.active = z2;
                    toggleusername = toggleusername3;
                }
                ConnectionsManager connectionsManager = vf1Var.getConnectionsManager();
                final int i4 = this.c;
                connectionsManager.sendRequest(toggleusername, new RequestDelegate() { // from class: kf1
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        hm.c3(new lf1(mf1.this, str, tLObject, i4, z2, tL_error, tL_username, z));
                    }
                });
                vf1Var.x.add(tL_username.username);
                ((rf1) view).setLoading(true);
                break;
            case 3:
                e33 e33Var = (e33) obj3;
                c61 c61Var = (c61) obj2;
                TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = (TL_phone.getGroupCallStreamRtmpUrl) obj;
                if (!c61Var.R) {
                    c61Var.setLoading(true);
                    getgroupcallstreamrtmpurl.revoke = true;
                    ConnectionsManager.getInstance(i3).sendRequest(getgroupcallstreamrtmpurl, new c33(e33Var, c61Var, b2));
                    break;
                }
                break;
            case 4:
            case 5:
            default:
                zla zlaVar = (zla) obj3;
                s67 s67Var = (s67) obj;
                ie[] ieVarArr = {new ie(3, (wqb) obj2, zlaVar.getContext())};
                TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) s67Var.k.media;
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
                tL_messages_editMessage.peer = ye7.t1(i5).k1(zlaVar.m1);
                tL_messages_editMessage.id = s67Var.e1();
                tL_messages_editMessage.flags |= TLObject.FLAG_14;
                hm.d3(new sia(ieVarArr, i5, ConnectionsManager.getInstance(i5).sendRequest(tL_messages_editMessage, new li((Object) zlaVar, (Object) ieVarArr, i5, (Object) tL_messages_editMessage, (byte) 9)), b2), 500L);
                break;
            case 6:
                ((PasskeysActivity) obj3).c0((TL_account.Passkey) obj2, (String) obj, i3);
                break;
        }
    }

    @Override // tp5
    public final boolean w() {
        return false;
    }

    public /* synthetic */ ao(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = obj2;
        this.e = obj3;
    }

    public /* synthetic */ ao(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = i;
        this.e = obj3;
    }

    public /* synthetic */ ao(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.e = obj3;
        this.c = i;
    }

    public /* synthetic */ ao(ArrayList arrayList, TLRPC.Chat chat, int i, rfc rfcVar) {
        this.a = (byte) 1;
        this.b = arrayList;
        this.d = chat;
        this.c = i;
        this.e = rfcVar;
    }

    @Override // tp5
    public final void T() {
    }

    @Override // tp5
    public final void H(float f) {
    }

    @Override // tp5
    public final void O(boolean z, boolean z2) {
    }
}
