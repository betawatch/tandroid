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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ao implements go, lj0, vd, tl7, ew2, ku5, o79, wf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ao(int i, iu1 iu1Var, ir5 ir5Var, lu5 lu5Var) {
        this.a = (byte) 7;
        this.c = i;
        this.d = iu1Var;
        this.b = ir5Var;
        this.e = lu5Var;
    }

    @Override // ku5
    public final void V(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, boolean z, final TLRPC.VideoSize videoSize) {
        final iu1 iu1Var = (iu1) this.d;
        final ir5 ir5Var = (ir5) this.b;
        final lu5 lu5Var = (lu5) this.e;
        final int i = this.c;
        bm.f3(new Runnable() { // from class: li8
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
                ConnectionsManager.getInstance(i3).sendRequest(tL_photos_uploadProfilePhoto, new nv0(i3, (Object) photoSize2, (Object) photoSize, (Object) iu1Var, (Object) ir5Var, (byte) 9));
                lu5Var.i();
            }
        });
    }

    @Override // o79
    public final void a(qj0 qj0Var, List list) {
        bm.f3(new of((Object) qj0Var, this.d, (Object) list, this.c, this.b, this.e, (byte) 10));
    }

    @Override // ew2
    public final void accept(Object obj) {
        kq kqVar = (kq) this.d;
        ((g67) obj).O(kqVar.b, (c67) kqVar.c, (eh6) this.b, (rz6) this.e, this.c);
    }

    @Override // lj0
    public final void b(qj0 qj0Var, List list) {
        ArrayList arrayList = (ArrayList) this.b;
        TLRPC.Chat chat = (TLRPC.Chat) this.d;
        cnc cncVar = (cnc) this.e;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ux8 ux8Var = (ux8) it.next();
            rx8 a = ux8Var.a();
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) obj;
                    String str = tL_premiumGiftCodeOption.store_product;
                    if (str != null && str.equals(ux8Var.c)) {
                        tL_premiumGiftCodeOption.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_premiumGiftCodeOption.currency)) * (a.b / 1000000.0d));
                        tL_premiumGiftCodeOption.currency = a.c;
                        break;
                    }
                }
            }
        }
        bm.f3(new po0(chat, this.c, arrayList, cncVar, (byte) 0));
    }

    @Override // wf9
    public final boolean c(int i, View view) {
        o5a o5aVar = (o5a) this.d;
        e eVar = (e) this.b;
        cyb cybVar = (cyb) this.e;
        ArrayList arrayList = o5aVar.r;
        if (i >= 0 && i < arrayList.size()) {
            int i2 = this.c;
            if (ilc.h(i2).p()) {
                if (!ilc.h(i2).p()) {
                    new ut8(eVar, 24, true).show();
                    return true;
                }
                m5a m5aVar = ((n5a) view).a;
                if (m5aVar != null) {
                    m5aVar.q();
                }
                l5a l5aVar = (l5a) arrayList.get(i);
                v06 K = v06.K(eVar, view);
                K.i = (byte) 3;
                K.b(R.drawable.menu_tag_rename, ki6.M0(TextUtils.isEmpty(l5aVar.c) ? 2131745521 : 2131745509, null), new qa6((Object) o5aVar, i2, (Object) l5aVar, (Object) cybVar, (byte) 28), false);
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // go
    public final void d(CharSequence charSequence) {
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

    @Override // ku5
    public final boolean e() {
        return true;
    }

    @Override // ku5
    public final bm8 getCloseIntoObject() {
        return null;
    }

    @Override // ku5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // tl7
    public final void n(boolean z) {
        om3 om3Var = (om3) this.d;
        ArrayList arrayList = (ArrayList) this.b;
        HashSet hashSet = (HashSet) this.e;
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        UndoView w3 = om3Var.w3();
        int i = this.c;
        if (w3 != null) {
            w3.n(arrayList2, i == 102 ? 27 : 26, null, null, new wj3(om3Var, i, arrayList2, z, hashSet), null);
        }
        om3Var.A3(i == 103);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vd
    public final void o(de deVar, int i) {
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
                final zf1 zf1Var = (zf1) obj3;
                final TLRPC.TL_username tL_username = (TLRPC.TL_username) obj2;
                View view = (View) obj;
                final boolean z = tL_username.active;
                final String str = tL_username.username;
                final boolean z2 = !z;
                ig1 ig1Var = zf1Var.a;
                long j = ig1Var.y;
                if (j == 0) {
                    TL_account.toggleUsername toggleusername2 = new TL_account.toggleUsername();
                    toggleusername2.username = str;
                    toggleusername2.active = z2;
                    toggleusername = toggleusername2;
                } else {
                    TL_bots.toggleUsername toggleusername3 = new TL_bots.toggleUsername();
                    i2 = ((e) ig1Var).currentAccount;
                    toggleusername3.bot = oj7.s1(i2).o1(j);
                    toggleusername3.username = str;
                    toggleusername3.active = z2;
                    toggleusername = toggleusername3;
                }
                ConnectionsManager connectionsManager = ig1Var.getConnectionsManager();
                final int i4 = this.c;
                connectionsManager.sendRequest(toggleusername, new RequestDelegate() { // from class: xf1
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        bm.f3(new yf1(zf1.this, str, tLObject, i4, z2, tL_error, tL_username, z));
                    }
                });
                ig1Var.x.add(tL_username.username);
                ((eg1) view).setLoading(true);
                break;
            case 3:
                r43 r43Var = (r43) obj3;
                o61 o61Var = (o61) obj2;
                TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = (TL_phone.getGroupCallStreamRtmpUrl) obj;
                if (!o61Var.R) {
                    o61Var.setLoading(true);
                    getgroupcallstreamrtmpurl.revoke = true;
                    ConnectionsManager.getInstance(i3).sendRequest(getgroupcallstreamrtmpurl, new p43(r43Var, o61Var, b2));
                    break;
                }
                break;
            case 4:
            case 5:
            default:
                tsa tsaVar = (tsa) obj3;
                db7 db7Var = (db7) obj;
                de[] deVarArr = {new de(3, (cyb) obj2, tsaVar.getContext())};
                TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) db7Var.k.media;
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
                tL_messages_editMessage.peer = oj7.s1(i5).j1(tsaVar.m1);
                tL_messages_editMessage.id = db7Var.f1();
                tL_messages_editMessage.flags |= TLObject.FLAG_14;
                bm.g3(new lpa(deVarArr, i5, ConnectionsManager.getInstance(i5).sendRequest(tL_messages_editMessage, new fi((Object) tsaVar, (Object) deVarArr, i5, (Object) tL_messages_editMessage, (byte) 9)), b2), 500L);
                break;
            case 6:
                ((PasskeysActivity) obj3).d0((TL_account.Passkey) obj2, (String) obj, i3);
                break;
        }
    }

    @Override // ku5
    public final boolean y() {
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

    public /* synthetic */ ao(ArrayList arrayList, TLRPC.Chat chat, int i, cnc cncVar) {
        this.a = (byte) 1;
        this.b = arrayList;
        this.d = chat;
        this.c = i;
        this.e = cncVar;
    }

    @Override // ku5
    public final void J(float f) {
    }

    @Override // ku5
    public final void U() {
    }

    @Override // ku5
    public final void P(boolean z, boolean z2) {
    }
}
