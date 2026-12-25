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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class cp implements hp, xk0, we, hs7, ly2, h06, ze9, kn9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ cp(int i, wv1 wv1Var, dx5 dx5Var, i06 i06Var) {
        this.a = (byte) 7;
        this.c = i;
        this.d = wv1Var;
        this.b = dx5Var;
        this.e = i06Var;
    }

    @Override // h06
    public final boolean C() {
        return false;
    }

    @Override // ze9
    public final void a(bl0 bl0Var, List list) {
        cn.g3(new pg((Object) bl0Var, this.d, (Object) list, this.c, this.b, this.e, (byte) 11));
    }

    @Override // ly2
    public final void accept(Object obj) {
        lr lrVar = (lr) this.d;
        ((uc7) obj).O(lrVar.b, (qc7) lrVar.c, (on6) this.b, (h67) this.e, this.c);
    }

    @Override // xk0
    public final void b(bl0 bl0Var, List list) {
        ArrayList arrayList = (ArrayList) this.b;
        TLRPC.Chat chat = (TLRPC.Chat) this.d;
        cxc cxcVar = (cxc) this.e;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            c59 c59Var = (c59) it.next();
            z49 a = c59Var.a();
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) obj;
                    String str = tL_premiumGiftCodeOption.store_product;
                    if (str != null && str.equals(c59Var.c)) {
                        tL_premiumGiftCodeOption.amount = (long) (Math.pow(10.0d, yk0.h().g(tL_premiumGiftCodeOption.currency)) * (a.b / 1000000.0d));
                        tL_premiumGiftCodeOption.currency = a.c;
                        break;
                    }
                }
            }
        }
        cn.g3(new eq0(chat, this.c, arrayList, cxcVar, (byte) 0));
    }

    @Override // h06
    public final void b0(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, boolean z, final TLRPC.VideoSize videoSize) {
        final wv1 wv1Var = (wv1) this.d;
        final dx5 dx5Var = (dx5) this.b;
        final i06 i06Var = (i06) this.e;
        final int i = this.c;
        cn.g3(new Runnable() { // from class: pp8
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
                ConnectionsManager.getInstance(i3).sendRequest(tLMethod_photos_uploadProfilePhoto, new zw0(i3, photoSize2, photoSize, wv1Var, dx5Var, (byte) 9));
                i06Var.i();
            }
        });
    }

    @Override // hp
    public final void c(CharSequence charSequence) {
        jp jpVar = (jp) this.d;
        ArrayList arrayList = (ArrayList) this.b;
        ArrayList arrayList2 = (ArrayList) this.e;
        StaticLayout j = jpVar.j(this.c - ((int) Math.ceil(Math.min(jpVar.d, jpVar.j))), charSequence);
        gp gpVar = new gp(jpVar, j, jpVar.d, arrayList.size());
        gp gpVar2 = new gp(jpVar, j, jpVar.j, arrayList2.size());
        arrayList2.add(gpVar);
        arrayList.add(gpVar2);
        float f = jpVar.d;
        float f2 = gpVar.f;
        jpVar.d = f + f2;
        jpVar.j += f2;
        jpVar.f(gpVar);
        jpVar.g(gpVar2);
    }

    @Override // kn9
    public final boolean d(int i, View view) {
        uda udaVar = (uda) this.d;
        e eVar = (e) this.b;
        z6c z6cVar = (z6c) this.e;
        ArrayList arrayList = udaVar.r;
        if (i >= 0 && i < arrayList.size()) {
            int i2 = this.c;
            if (yuc.h(i2).p()) {
                if (!yuc.h(i2).p()) {
                    new a19(eVar, 24, true).show();
                    return true;
                }
                sda sdaVar = ((tda) view).a;
                if (sdaVar != null) {
                    sdaVar.q();
                }
                rda rdaVar = (rda) arrayList.get(i);
                d76 K = d76.K(eVar, view);
                K.i = (byte) 3;
                K.b(R.drawable.menu_tag_rename, uo6.M0(TextUtils.isEmpty(rdaVar.c) ? 2131745443 : 2131745431, null), new bh6((Object) udaVar, i2, (Object) rdaVar, (Object) z6cVar, (byte) 26), false);
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // h06
    public final boolean f() {
        return true;
    }

    @Override // h06
    public final dt8 getCloseIntoObject() {
        return null;
    }

    @Override // h06
    public final String getInitialSearchString() {
        return null;
    }

    @Override // hs7
    public final void p(boolean z) {
        eq3 eq3Var = (eq3) this.d;
        ArrayList arrayList = (ArrayList) this.b;
        HashSet hashSet = (HashSet) this.e;
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        UndoView D3 = eq3Var.D3();
        int i = this.c;
        if (D3 != null) {
            D3.n(arrayList2, i == 102 ? 27 : 26, null, null, new mn3(eq3Var, i, arrayList2, z, hashSet), null);
        }
        eq3Var.H3(i == 103);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // we
    public final void y(ef efVar, int i) {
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
                ph1 ph1Var = (ph1) obj3;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) obj2;
                View view = (View) obj;
                boolean z = tL_username.active;
                String str = tL_username.username;
                boolean z2 = !z;
                yh1 yh1Var = ph1Var.a;
                long j = yh1Var.y;
                if (j == 0) {
                    TLMethod_account_toggleUsername tLMethod_account_toggleUsername = new TLMethod_account_toggleUsername();
                    tLMethod_account_toggleUsername.username = str;
                    tLMethod_account_toggleUsername.active = z2;
                    tLMethod_bots_toggleUsername = tLMethod_account_toggleUsername;
                } else {
                    TLMethod_bots_toggleUsername tLMethod_bots_toggleUsername2 = new TLMethod_bots_toggleUsername();
                    i2 = ((e) yh1Var).currentAccount;
                    tLMethod_bots_toggleUsername2.bot = cq7.w1(i2).s1(j);
                    tLMethod_bots_toggleUsername2.username = str;
                    tLMethod_bots_toggleUsername2.active = z2;
                    tLMethod_bots_toggleUsername = tLMethod_bots_toggleUsername2;
                }
                yh1Var.getConnectionsManager().sendRequest(tLMethod_bots_toggleUsername, new nh1(ph1Var, str, this.c, z2, tL_username, z));
                yh1Var.x.add(tL_username.username);
                ((uh1) view).setLoading(true);
                break;
            case 3:
                w63 w63Var = (w63) obj3;
                d81 d81Var = (d81) obj2;
                TLMethod_phone_getGroupCallStreamRtmpUrl tLMethod_phone_getGroupCallStreamRtmpUrl = (TLMethod_phone_getGroupCallStreamRtmpUrl) obj;
                if (!d81Var.U) {
                    d81Var.setLoading(true);
                    tLMethod_phone_getGroupCallStreamRtmpUrl.revoke = true;
                    ConnectionsManager.getInstance(i3).sendRequest(tLMethod_phone_getGroupCallStreamRtmpUrl, new u63(w63Var, d81Var, b2));
                    break;
                }
                break;
            case 4:
            case 5:
            default:
                a1b a1bVar = (a1b) obj3;
                qh7 qh7Var = (qh7) obj;
                ef[] efVarArr = {new ef(3, (z6c) obj2, a1bVar.getContext())};
                TLMethod_messages_editMessage tLMethod_messages_editMessage = new TLMethod_messages_editMessage();
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) qh7Var.k.media;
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
                tLMethod_messages_editMessage.peer = cq7.w1(i4).n1(a1bVar.c1);
                tLMethod_messages_editMessage.id = qh7Var.i1();
                cn.h3(new bya(efVarArr, i4, ConnectionsManager.getInstance(i4).sendRequest(tLMethod_messages_editMessage, new gj((Object) a1bVar, (Object) efVarArr, i4, (Object) tLMethod_messages_editMessage, (byte) 9)), b2), 500L);
                break;
            case 6:
                ((PasskeysActivity) obj3).j0((TL_account.Passkey) obj2, (String) obj, i3);
                break;
        }
    }

    public /* synthetic */ cp(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = obj2;
        this.e = obj3;
    }

    public /* synthetic */ cp(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = i;
        this.e = obj3;
    }

    public /* synthetic */ cp(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.e = obj3;
        this.c = i;
    }

    public /* synthetic */ cp(ArrayList arrayList, TLRPC.Chat chat, int i, cxc cxcVar) {
        this.a = (byte) 1;
        this.b = arrayList;
        this.d = chat;
        this.c = i;
        this.e = cxcVar;
    }

    @Override // h06
    public final void a0() {
    }

    @Override // h06
    public final void M(float f) {
    }

    @Override // h06
    public final void U(boolean z, boolean z2) {
    }
}
