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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_toggleUsername;
import org.telegram.tlgen.TLMethod_bots_toggleUsername;
import org.telegram.tlgen.TLMethod_messages_editMessage;
import org.telegram.tlgen.TLMethod_phone_getGroupCallStreamRtmpUrl;
import org.telegram.tlgen.TLMethod_photos_uploadProfilePhoto;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.PasskeysActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ao implements go, lj0, vd, vm7, cw2, uu5, i99, rh9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ao(int i, bu1 bu1Var, tr5 tr5Var, vu5 vu5Var) {
        this.a = (byte) 7;
        this.c = i;
        this.d = bu1Var;
        this.b = tr5Var;
        this.e = vu5Var;
    }

    @Override // uu5
    public final void U(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, boolean z, final TLRPC.VideoSize videoSize) {
        final bu1 bu1Var = (bu1) this.d;
        final tr5 tr5Var = (tr5) this.b;
        final vu5 vu5Var = (vu5) this.e;
        final int i = this.c;
        bm.g3(new Runnable() { // from class: ak8
            @Override // java.lang.Runnable
            public final void run() {
                TLMethod_photos_uploadProfilePhoto tLMethod_photos_uploadProfilePhoto = new TLMethod_photos_uploadProfilePhoto();
                TLRPC.InputFile inputFile3 = TLRPC.InputFile.this;
                if (inputFile3 != null) {
                    tLMethod_photos_uploadProfilePhoto.file = inputFile3;
                    tLMethod_photos_uploadProfilePhoto.flags |= 1;
                }
                TLRPC.InputFile inputFile4 = inputFile2;
                if (inputFile4 != null) {
                    tLMethod_photos_uploadProfilePhoto.video = inputFile4;
                    int i2 = tLMethod_photos_uploadProfilePhoto.flags;
                    tLMethod_photos_uploadProfilePhoto.video_start_ts = d;
                    tLMethod_photos_uploadProfilePhoto.flags = i2 | 6;
                }
                TLRPC.VideoSize videoSize2 = videoSize;
                if (videoSize2 != null) {
                    tLMethod_photos_uploadProfilePhoto.video_emoji_markup = videoSize2;
                    tLMethod_photos_uploadProfilePhoto.flags |= 16;
                }
                int i3 = i;
                ConnectionsManager.getInstance(i3).sendRequest(tLMethod_photos_uploadProfilePhoto, new jv0(i3, photoSize2, photoSize, bu1Var, tr5Var, (byte) 9));
                vu5Var.i();
            }
        });
    }

    @Override // i99
    public final void a(pj0 pj0Var, List list) {
        bm.g3(new of((Object) pj0Var, this.d, (Object) list, this.c, this.b, this.e, (byte) 11));
    }

    @Override // cw2
    public final void accept(Object obj) {
        kq kqVar = (kq) this.d;
        ((j77) obj).O(kqVar.b, (f77) kqVar.c, (qh6) this.b, (t07) this.e, this.c);
    }

    @Override // lj0
    public final void b(pj0 pj0Var, List list) {
        ArrayList arrayList = (ArrayList) this.b;
        TLRPC.Chat chat = (TLRPC.Chat) this.d;
        cqc cqcVar = (cqc) this.e;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            jz8 jz8Var = (jz8) it.next();
            gz8 a = jz8Var.a();
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) obj;
                    String str = tL_premiumGiftCodeOption.store_product;
                    if (str != null && str.equals(jz8Var.c)) {
                        tL_premiumGiftCodeOption.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_premiumGiftCodeOption.currency)) * (a.b / 1000000.0d));
                        tL_premiumGiftCodeOption.currency = a.c;
                        break;
                    }
                }
            }
        }
        bm.g3(new no0(chat, this.c, arrayList, cqcVar, (byte) 0));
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

    @Override // uu5
    public final boolean d() {
        return true;
    }

    @Override // rh9
    public final boolean e(int i, View view) {
        k7a k7aVar = (k7a) this.d;
        e eVar = (e) this.b;
        k0c k0cVar = (k0c) this.e;
        ArrayList arrayList = k7aVar.r;
        if (i >= 0 && i < arrayList.size()) {
            int i2 = this.c;
            if (znc.h(i2).p()) {
                if (!znc.h(i2).p()) {
                    new lv8(eVar, 24, true).show();
                    return true;
                }
                i7a i7aVar = ((j7a) view).a;
                if (i7aVar != null) {
                    i7aVar.q();
                }
                h7a h7aVar = (h7a) arrayList.get(i);
                g16 K = g16.K(eVar, view);
                K.i = (byte) 3;
                K.b(R.drawable.menu_tag_rename, wi6.M0(TextUtils.isEmpty(h7aVar.c) ? 2131745471 : 2131745459, null), new cb6((Object) k7aVar, i2, (Object) h7aVar, (Object) k0cVar, (byte) 26), false);
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // uu5
    public final rn8 getCloseIntoObject() {
        return null;
    }

    @Override // uu5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // vm7
    public final void p(boolean z) {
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
            w3.n(arrayList2, i == 102 ? 27 : 26, null, null, new vj3(om3Var, i, arrayList2, z, hashSet), null);
        }
        om3Var.A3(i == 103);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vd
    public final void u(de deVar, int i) {
        int i2;
        TLMethod_bots_toggleUsername tLMethod_bots_toggleUsername;
        byte b = this.a;
        int i3 = this.c;
        Object obj = this.e;
        Object obj2 = this.b;
        Object obj3 = this.d;
        byte b2 = 1;
        switch (b) {
            case 2:
                wf1 wf1Var = (wf1) obj3;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) obj2;
                View view = (View) obj;
                boolean z = tL_username.active;
                String str = tL_username.username;
                boolean z2 = !z;
                fg1 fg1Var = wf1Var.a;
                long j = fg1Var.y;
                if (j == 0) {
                    TLMethod_account_toggleUsername tLMethod_account_toggleUsername = new TLMethod_account_toggleUsername();
                    tLMethod_account_toggleUsername.username = str;
                    tLMethod_account_toggleUsername.active = z2;
                    tLMethod_bots_toggleUsername = tLMethod_account_toggleUsername;
                } else {
                    TLMethod_bots_toggleUsername tLMethod_bots_toggleUsername2 = new TLMethod_bots_toggleUsername();
                    i2 = ((e) fg1Var).currentAccount;
                    tLMethod_bots_toggleUsername2.bot = pk7.u1(i2).q1(j);
                    tLMethod_bots_toggleUsername2.username = str;
                    tLMethod_bots_toggleUsername2.active = z2;
                    tLMethod_bots_toggleUsername = tLMethod_bots_toggleUsername2;
                }
                fg1Var.getConnectionsManager().sendRequest(tLMethod_bots_toggleUsername, new uf1(wf1Var, str, this.c, z2, tL_username, z));
                fg1Var.x.add(tL_username.username);
                ((bg1) view).setLoading(true);
                break;
            case 3:
                n43 n43Var = (n43) obj3;
                l61 l61Var = (l61) obj2;
                TLMethod_phone_getGroupCallStreamRtmpUrl tLMethod_phone_getGroupCallStreamRtmpUrl = (TLMethod_phone_getGroupCallStreamRtmpUrl) obj;
                if (!l61Var.R) {
                    l61Var.setLoading(true);
                    tLMethod_phone_getGroupCallStreamRtmpUrl.revoke = true;
                    ConnectionsManager.getInstance(i3).sendRequest(tLMethod_phone_getGroupCallStreamRtmpUrl, new l43(n43Var, l61Var, b2));
                    break;
                }
                break;
            case 4:
            case 5:
            default:
                kua kuaVar = (kua) obj3;
                fc7 fc7Var = (fc7) obj;
                de[] deVarArr = {new de(3, (k0c) obj2, kuaVar.getContext())};
                TLMethod_messages_editMessage tLMethod_messages_editMessage = new TLMethod_messages_editMessage();
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) fc7Var.k.media;
                TLRPC.TL_inputMediaPoll tL_inputMediaPoll = new TLRPC.TL_inputMediaPoll();
                TLRPC.TL_poll tL_poll = new TLRPC.TL_poll();
                tL_inputMediaPoll.poll = tL_poll;
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                tL_poll.id = poll.id;
                tL_poll.question = poll.question;
                tL_poll.answers = poll.answers;
                tL_poll.closed = true;
                tLMethod_messages_editMessage.media = tL_inputMediaPoll;
                int i4 = this.c;
                tLMethod_messages_editMessage.peer = pk7.u1(i4).l1(kuaVar.Z0);
                tLMethod_messages_editMessage.id = fc7Var.i1();
                bm.h3(new kra(deVarArr, i4, ConnectionsManager.getInstance(i4).sendRequest(tLMethod_messages_editMessage, new fi((Object) kuaVar, (Object) deVarArr, i4, (Object) tLMethod_messages_editMessage, (byte) 9)), b2), 500L);
                break;
            case 6:
                ((PasskeysActivity) obj3).c0((TL_account.Passkey) obj2, (String) obj, i3);
                break;
        }
    }

    @Override // uu5
    public final boolean x() {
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

    public /* synthetic */ ao(ArrayList arrayList, TLRPC.Chat chat, int i, cqc cqcVar) {
        this.a = (byte) 1;
        this.b = arrayList;
        this.d = chat;
        this.c = i;
        this.e = cqcVar;
    }

    @Override // uu5
    public final void T() {
    }

    @Override // uu5
    public final void I(float f) {
    }

    @Override // uu5
    public final void O(boolean z, boolean z2) {
    }
}
