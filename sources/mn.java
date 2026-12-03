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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class mn implements rn, zi0, md, gj7, kv2, sr5, r39, cc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ mn(int i, du1 du1Var, ro5 ro5Var, tr5 tr5Var) {
        this.a = (byte) 7;
        this.c = i;
        this.d = du1Var;
        this.b = ro5Var;
        this.e = tr5Var;
    }

    @Override // sr5
    public final void V(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, boolean z, final TLRPC.VideoSize videoSize) {
        final du1 du1Var = (du1) this.d;
        final ro5 ro5Var = (ro5) this.b;
        final tr5 tr5Var = (tr5) this.e;
        final int i = this.c;
        ol.d3(new Runnable() { // from class: te8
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
                ConnectionsManager.getInstance(i3).sendRequest(tL_photos_uploadProfilePhoto, new cv0(i3, (Object) photoSize2, (Object) photoSize, (Object) du1Var, (Object) ro5Var, (byte) 9));
                tr5Var.i();
            }
        });
    }

    @Override // r39
    public final void a(ej0 ej0Var, List list) {
        ol.d3(new af((Object) ej0Var, this.d, (Object) list, this.c, this.b, this.e, (byte) 10));
    }

    @Override // kv2
    public final void accept(Object obj) {
        wp wpVar = (wp) this.d;
        ((w37) obj).O(wpVar.b, (s37) wpVar.c, (je6) this.b, (gx6) this.e, this.c);
    }

    @Override // rn
    public final void b(CharSequence charSequence) {
        tn tnVar = (tn) this.d;
        ArrayList arrayList = (ArrayList) this.b;
        ArrayList arrayList2 = (ArrayList) this.e;
        StaticLayout j = tnVar.j(this.c - ((int) Math.ceil(Math.min(tnVar.d, tnVar.j))), charSequence);
        qn qnVar = new qn(tnVar, j, tnVar.d, arrayList.size());
        qn qnVar2 = new qn(tnVar, j, tnVar.j, arrayList2.size());
        arrayList2.add(qnVar);
        arrayList.add(qnVar2);
        float f = tnVar.d;
        float f2 = qnVar.f;
        tnVar.d = f + f2;
        tnVar.j += f2;
        tnVar.f(qnVar);
        tnVar.g(qnVar2);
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
                cy5 K = cy5.K(eVar, view);
                K.i = (byte) 3;
                K.b(R.drawable.menu_tag_rename, pf6.M0(TextUtils.isEmpty(x1aVar.c) ? 2131745596 : 2131745584, null), new v76((Object) a2aVar, i2, (Object) x1aVar, (Object) stbVar, (byte) 25), false);
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // sr5
    public final boolean d() {
        return true;
    }

    @Override // zi0
    public final void f(ej0 ej0Var, List list) {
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
                        tL_premiumGiftCodeOption.amount = (long) (Math.pow(10.0d, aj0.h().g(tL_premiumGiftCodeOption.currency)) * (a.b / 1000000.0d));
                        tL_premiumGiftCodeOption.currency = a.c;
                        break;
                    }
                }
            }
        }
        ol.d3(new do0(chat, this.c, arrayList, qicVar, (byte) 0));
    }

    @Override // sr5
    public final ii8 getCloseIntoObject() {
        return null;
    }

    @Override // sr5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // gj7
    public final void i(boolean z) {
        rl3 rl3Var = (rl3) this.d;
        ArrayList arrayList = (ArrayList) this.b;
        HashSet hashSet = (HashSet) this.e;
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        UndoView w3 = rl3Var.w3();
        int i = this.c;
        if (w3 != null) {
            w3.n(arrayList2, i == 102 ? 27 : 26, null, null, new yi3(rl3Var, i, arrayList2, z, hashSet), null);
        }
        rl3Var.A3(i == 103);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // md
    public final void n(pd pdVar, int i) {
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
                final nf1 nf1Var = (nf1) obj3;
                final TLRPC.TL_username tL_username = (TLRPC.TL_username) obj2;
                View view = (View) obj;
                final boolean z = tL_username.active;
                final String str = tL_username.username;
                final boolean z2 = !z;
                wf1 wf1Var = nf1Var.a;
                long j = wf1Var.y;
                if (j == 0) {
                    TL_account.toggleUsername toggleusername2 = new TL_account.toggleUsername();
                    toggleusername2.username = str;
                    toggleusername2.active = z2;
                    toggleusername = toggleusername2;
                } else {
                    TL_bots.toggleUsername toggleusername3 = new TL_bots.toggleUsername();
                    i2 = ((e) wf1Var).currentAccount;
                    toggleusername3.bot = zg7.s1(i2).o1(j);
                    toggleusername3.username = str;
                    toggleusername3.active = z2;
                    toggleusername = toggleusername3;
                }
                ConnectionsManager connectionsManager = wf1Var.getConnectionsManager();
                final int i4 = this.c;
                connectionsManager.sendRequest(toggleusername, new RequestDelegate() { // from class: lf1
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        ol.d3(new mf1(nf1.this, str, tLObject, i4, z2, tL_error, tL_username, z));
                    }
                });
                wf1Var.x.add(tL_username.username);
                ((sf1) view).setLoading(true);
                break;
            case 3:
                v33 v33Var = (v33) obj3;
                a61 a61Var = (a61) obj2;
                TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = (TL_phone.getGroupCallStreamRtmpUrl) obj;
                if (!a61Var.R) {
                    a61Var.setLoading(true);
                    getgroupcallstreamrtmpurl.revoke = true;
                    ConnectionsManager.getInstance(i3).sendRequest(getgroupcallstreamrtmpurl, new t33(v33Var, a61Var, b2));
                    break;
                }
                break;
            case 4:
            case 5:
            default:
                uoa uoaVar = (uoa) obj3;
                t87 t87Var = (t87) obj;
                pd[] pdVarArr = {new pd(3, (stb) obj2, uoaVar.getContext())};
                TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) t87Var.k.media;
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
                tL_messages_editMessage.peer = zg7.s1(i5).j1(uoaVar.m1);
                tL_messages_editMessage.id = t87Var.e1();
                tL_messages_editMessage.flags |= TLObject.FLAG_14;
                ol.e3(new mla(pdVarArr, i5, ConnectionsManager.getInstance(i5).sendRequest(tL_messages_editMessage, new sh((Object) uoaVar, (Object) pdVarArr, i5, (Object) tL_messages_editMessage, (byte) 9)), b2), 500L);
                break;
            case 6:
                ((PasskeysActivity) obj3).c0((TL_account.Passkey) obj2, (String) obj, i3);
                break;
        }
    }

    @Override // sr5
    public final boolean x() {
        return false;
    }

    public /* synthetic */ mn(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = obj2;
        this.e = obj3;
    }

    public /* synthetic */ mn(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = i;
        this.e = obj3;
    }

    public /* synthetic */ mn(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.e = obj3;
        this.c = i;
    }

    public /* synthetic */ mn(ArrayList arrayList, TLRPC.Chat chat, int i, qic qicVar) {
        this.a = (byte) 1;
        this.b = arrayList;
        this.d = chat;
        this.c = i;
        this.e = qicVar;
    }

    @Override // sr5
    public final void J(float f) {
    }

    @Override // sr5
    public final void U() {
    }

    @Override // sr5
    public final void P(boolean z, boolean z2) {
    }
}
