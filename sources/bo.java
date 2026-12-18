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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bo implements ho, xj0, wd, jr7, kx2, ez5, ge9, rm9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ bo(int i, av1 av1Var, aw5 aw5Var, fz5 fz5Var) {
        this.a = (byte) 7;
        this.c = i;
        this.d = av1Var;
        this.b = aw5Var;
        this.e = fz5Var;
    }

    @Override // ez5
    public final boolean A() {
        return false;
    }

    @Override // ge9
    public final void a(bk0 bk0Var, List list) {
        cm.f3(new pf((Object) bk0Var, this.d, (Object) list, this.c, this.b, this.e, (byte) 10));
    }

    @Override // kx2
    public final void accept(Object obj) {
        lq lqVar = (lq) this.d;
        ((wb7) obj).O(lqVar.b, (sb7) lqVar.c, (im6) this.b, (k57) this.e, this.c);
    }

    @Override // xj0
    public final void b(bk0 bk0Var, List list) {
        ArrayList arrayList = (ArrayList) this.b;
        TLRPC.Chat chat = (TLRPC.Chat) this.d;
        yvc yvcVar = (yvc) this.e;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            n49 n49Var = (n49) it.next();
            j49 a = n49Var.a();
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) obj;
                    String str = tL_premiumGiftCodeOption.store_product;
                    if (str != null && str.equals(n49Var.c)) {
                        tL_premiumGiftCodeOption.amount = (long) (Math.pow(10.0d, yj0.h().g(tL_premiumGiftCodeOption.currency)) * (a.b / 1000000.0d));
                        tL_premiumGiftCodeOption.currency = a.c;
                        break;
                    }
                }
            }
        }
        cm.f3(new fp0(chat, this.c, arrayList, yvcVar, (byte) 0));
    }

    @Override // ez5
    public final void b0(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, boolean z, final TLRPC.VideoSize videoSize) {
        final av1 av1Var = (av1) this.d;
        final aw5 aw5Var = (aw5) this.b;
        final fz5 fz5Var = (fz5) this.e;
        final int i = this.c;
        cm.f3(new Runnable() { // from class: bp8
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
                ConnectionsManager.getInstance(i3).sendRequest(tL_photos_uploadProfilePhoto, new bw0(i3, (Object) photoSize2, (Object) photoSize, (Object) av1Var, (Object) aw5Var, (byte) 9));
                fz5Var.i();
            }
        });
    }

    @Override // ho
    public final void c(CharSequence charSequence) {
        jo joVar = (jo) this.d;
        ArrayList arrayList = (ArrayList) this.b;
        ArrayList arrayList2 = (ArrayList) this.e;
        StaticLayout j = joVar.j(this.c - ((int) Math.ceil(Math.min(joVar.d, joVar.j))), charSequence);
        go goVar = new go(joVar, j, joVar.d, arrayList.size());
        go goVar2 = new go(joVar, j, joVar.j, arrayList2.size());
        arrayList2.add(goVar);
        arrayList.add(goVar2);
        float f = joVar.d;
        float f2 = goVar.f;
        joVar.d = f + f2;
        joVar.j += f2;
        joVar.f(goVar);
        joVar.g(goVar2);
    }

    @Override // rm9
    public final boolean d(int i, View view) {
        fda fdaVar = (fda) this.d;
        e eVar = (e) this.b;
        f6c f6cVar = (f6c) this.e;
        ArrayList arrayList = fdaVar.r;
        if (i >= 0 && i < arrayList.size()) {
            int i2 = this.c;
            if (ztc.h(i2).p()) {
                if (!ztc.h(i2).p()) {
                    new m09(eVar, 24, true).show();
                    return true;
                }
                dda ddaVar = ((eda) view).a;
                if (ddaVar != null) {
                    ddaVar.q();
                }
                cda cdaVar = (cda) arrayList.get(i);
                y56 K = y56.K(eVar, view);
                K.i = (byte) 3;
                K.b(R.drawable.menu_tag_rename, on6.M0(TextUtils.isEmpty(cdaVar.c) ? 2131745485 : 2131745473, null), new uf6((Object) fdaVar, i2, (Object) cdaVar, (Object) f6cVar, (byte) 28), false);
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // ez5
    public final boolean f() {
        return true;
    }

    @Override // ez5
    public final qs8 getCloseIntoObject() {
        return null;
    }

    @Override // ez5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // jr7
    public final void m(boolean z) {
        bp3 bp3Var = (bp3) this.d;
        ArrayList arrayList = (ArrayList) this.b;
        HashSet hashSet = (HashSet) this.e;
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        UndoView D3 = bp3Var.D3();
        int i = this.c;
        if (D3 != null) {
            D3.n(arrayList2, i == 102 ? 27 : 26, null, null, new jm3(bp3Var, i, arrayList2, z, hashSet), null);
        }
        bp3Var.H3(i == 103);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // wd
    public final void p(ee eeVar, int i) {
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
                final tg1 tg1Var = (tg1) obj3;
                final TLRPC.TL_username tL_username = (TLRPC.TL_username) obj2;
                View view = (View) obj;
                final boolean z = tL_username.active;
                final String str = tL_username.username;
                final boolean z2 = !z;
                ch1 ch1Var = tg1Var.a;
                long j = ch1Var.y;
                if (j == 0) {
                    TL_account.toggleUsername toggleusername2 = new TL_account.toggleUsername();
                    toggleusername2.username = str;
                    toggleusername2.active = z2;
                    toggleusername = toggleusername2;
                } else {
                    TL_bots.toggleUsername toggleusername3 = new TL_bots.toggleUsername();
                    i2 = ((e) ch1Var).currentAccount;
                    toggleusername3.bot = ep7.s1(i2).o1(j);
                    toggleusername3.username = str;
                    toggleusername3.active = z2;
                    toggleusername = toggleusername3;
                }
                ConnectionsManager connectionsManager = ch1Var.getConnectionsManager();
                final int i4 = this.c;
                connectionsManager.sendRequest(toggleusername, new RequestDelegate() { // from class: rg1
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        cm.f3(new sg1(tg1.this, str, tLObject, i4, z2, tL_error, tL_username, z));
                    }
                });
                ch1Var.x.add(tL_username.username);
                ((yg1) view).setLoading(true);
                break;
            case 3:
                v53 v53Var = (v53) obj3;
                f71 f71Var = (f71) obj2;
                TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = (TL_phone.getGroupCallStreamRtmpUrl) obj;
                if (!f71Var.U) {
                    f71Var.setLoading(true);
                    getgroupcallstreamrtmpurl.revoke = true;
                    ConnectionsManager.getInstance(i3).sendRequest(getgroupcallstreamrtmpurl, new t53(v53Var, f71Var, b2));
                    break;
                }
                break;
            case 4:
            case 5:
            default:
                m0b m0bVar = (m0b) obj3;
                ug7 ug7Var = (ug7) obj;
                ee[] eeVarArr = {new ee(3, (f6c) obj2, m0bVar.getContext())};
                TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) ug7Var.k.media;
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
                tL_messages_editMessage.peer = ep7.s1(i5).j1(m0bVar.a1);
                tL_messages_editMessage.id = ug7Var.f1();
                tL_messages_editMessage.flags |= TLObject.FLAG_14;
                cm.g3(new kxa(eeVarArr, i5, ConnectionsManager.getInstance(i5).sendRequest(tL_messages_editMessage, new gi((Object) m0bVar, (Object) eeVarArr, i5, (Object) tL_messages_editMessage, (byte) 9)), b2), 500L);
                break;
            case 6:
                ((PasskeysActivity) obj3).j0((TL_account.Passkey) obj2, (String) obj, i3);
                break;
        }
    }

    public /* synthetic */ bo(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = obj2;
        this.e = obj3;
    }

    public /* synthetic */ bo(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = i;
        this.e = obj3;
    }

    public /* synthetic */ bo(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.e = obj3;
        this.c = i;
    }

    public /* synthetic */ bo(ArrayList arrayList, TLRPC.Chat chat, int i, yvc yvcVar) {
        this.a = (byte) 1;
        this.b = arrayList;
        this.d = chat;
        this.c = i;
        this.e = yvcVar;
    }

    @Override // ez5
    public final void a0() {
    }

    @Override // ez5
    public final void M(float f) {
    }

    @Override // ez5
    public final void U(boolean z, boolean z2) {
    }
}
