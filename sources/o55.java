// default package

import android.text.TextUtils;
import android.util.Base64;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class o55 implements Runnable {
    public final /* synthetic */ qic E;
    public final /* synthetic */ s85 F;
    public final /* synthetic */ byte a;
    public final /* synthetic */ c b;
    public final /* synthetic */ String c;
    public final /* synthetic */ qic d;
    public final /* synthetic */ TL_wallet.nftItem e;
    public final /* synthetic */ String f;
    public final /* synthetic */ String h;
    public final /* synthetic */ byte[] n;
    public final /* synthetic */ long r;
    public final /* synthetic */ l65 s;
    public final /* synthetic */ s85 w;
    public final /* synthetic */ TLRPC.User x;
    public final /* synthetic */ String y;

    public /* synthetic */ o55(c cVar, String str, qic qicVar, TL_wallet.nftItem nftitem, String str2, String str3, byte[] bArr, long j, l65 l65Var, s85 s85Var, TLRPC.User user, String str4, qic qicVar2, s85 s85Var2, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = str;
        this.d = qicVar;
        this.e = nftitem;
        this.f = str2;
        this.h = str3;
        this.n = bArr;
        this.r = j;
        this.s = l65Var;
        this.w = s85Var;
        this.x = user;
        this.y = str4;
        this.E = qicVar2;
        this.F = s85Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                c cVar = this.b;
                String str = this.c;
                qic qicVar = this.d;
                o55 o55Var = new o55(cVar, str, qicVar, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x, this.y, this.E, this.F, (byte) 1);
                if (cVar.V() && !cVar.U()) {
                    c.S("send " + str + ": asking passcode");
                    e S = LaunchActivity.S();
                    if (S != null) {
                        zg0 zg0Var = new zg0();
                        zg0Var.a = true;
                        boolean[] zArr = {false};
                        c65 c65Var = new c65(zArr, qicVar);
                        c65Var.W = new ji4(zArr, o55Var, (byte) 16);
                        S.showAsSheet(c65Var, zg0Var);
                        break;
                    } else {
                        qicVar.a("PASSCODE_FAILED");
                        break;
                    }
                } else {
                    o55Var.run();
                    break;
                }
                break;
            default:
                StringBuilder sb = new StringBuilder("send ");
                final String str2 = this.c;
                sb.append(str2);
                sb.append(": ready, get secret phrase");
                c.S(sb.toString());
                final c cVar2 = this.b;
                final qic qicVar2 = this.d;
                final TL_wallet.nftItem nftitem = this.e;
                final String str3 = this.f;
                final String str4 = this.h;
                final byte[] bArr = this.n;
                final long j = this.r;
                final l65 l65Var = this.s;
                final s85 s85Var = this.w;
                final TLRPC.User user = this.x;
                final String str5 = this.y;
                final qic qicVar3 = this.E;
                final s85 s85Var2 = this.F;
                cVar2.F(false, true, true, new jic() { // from class: q55
                    /* JADX WARN: Removed duplicated region for block: B:103:0x0305  */
                    /* JADX WARN: Removed duplicated region for block: B:46:0x013a  */
                    /* JADX WARN: Removed duplicated region for block: B:69:0x0218  */
                    /* JADX WARN: Removed duplicated region for block: B:72:0x0236  */
                    /* JADX WARN: Removed duplicated region for block: B:77:0x0303  */
                    /* JADX WARN: Removed duplicated region for block: B:80:0x0311  */
                    /* JADX WARN: Removed duplicated region for block: B:83:0x031c  */
                    /* JADX WARN: Removed duplicated region for block: B:87:0x032a  */
                    /* JADX WARN: Removed duplicated region for block: B:90:0x034c  */
                    /* JADX WARN: Removed duplicated region for block: B:96:0x037a  */
                    @Override // jic
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void a(Object obj, Object obj2) {
                        TL_wallet.nftItem nftitem2;
                        b bVar;
                        TL_wallet.nftItem nftitem3;
                        b bVar2;
                        l65 l65Var2;
                        u87 u87Var;
                        qic qicVar4;
                        TL_update.TL_updateWalletGaslessInfo tL_updateWalletGaslessInfo;
                        String str6;
                        TL_update.TL_updateWalletGaslessInfo tL_updateWalletGaslessInfo2;
                        byte[] bArr2;
                        String textCommentFromBody;
                        int i;
                        String str7;
                        long j2;
                        n65 n65Var = (n65) obj;
                        String str8 = (String) obj2;
                        c cVar3 = c.this;
                        int i2 = cVar3.a;
                        qic qicVar5 = qicVar2;
                        if (str8 != null) {
                            qicVar5.a(str8);
                            return;
                        }
                        if (n65Var == null) {
                            qicVar5.a("NULL_ERROR");
                            return;
                        }
                        if (cVar3.b == null) {
                            qicVar5.a("NULL_ENGINE");
                            return;
                        }
                        TL_wallet.nftItem nftitem4 = nftitem;
                        if (nftitem4 != null) {
                            if (!c.b(str3, cVar3.y())) {
                                qicVar5.a("WALLET_CHANGED");
                                return;
                            }
                        }
                        b H = cVar3.H();
                        TL_wallet.walletTransaction wallettransaction = new TL_wallet.walletTransaction();
                        wallettransaction.incoming = false;
                        wallettransaction.pending = true;
                        String str9 = str4;
                        wallettransaction.comment = str9;
                        wallettransaction.comment_encrypted = false;
                        byte[] bArr3 = bArr;
                        wallettransaction.comment_encrypted_preparing = (nftitem4 != null || bArr3 == null || TextUtils.isEmpty(str9)) ? false : true;
                        wallettransaction.date = ConnectionsManager.getInstance(i2).getCurrentTime();
                        long j3 = j;
                        wallettransaction.amount = j3;
                        wallettransaction.nft = nftitem4;
                        l65 l65Var3 = l65Var;
                        String str10 = str2;
                        s85 s85Var3 = s85Var;
                        TLRPC.User user2 = user;
                        if (l65Var3 != null) {
                            if (l65Var3.h != null) {
                                TL_wallet.walletTransactionPeerOnchainGift wallettransactionpeeronchaingift = new TL_wallet.walletTransactionPeerOnchainGift();
                                TL_wallet.WalletOnchainGiftAction walletOnchainGiftAction = l65Var3.h;
                                wallettransactionpeeronchaingift.action = walletOnchainGiftAction;
                                wallettransactionpeeronchaingift.address = hy7.a(walletOnchainGiftAction);
                                wallettransaction.peer = wallettransactionpeeronchaingift;
                                wallettransaction.nft = cVar3.f0(l65Var3.i);
                                TL_wallet.WalletOnchainGiftAction walletOnchainGiftAction2 = wallettransactionpeeronchaingift.action;
                                if ((walletOnchainGiftAction2 instanceof TL_wallet.walletOnchainGiftActionOfferAccept) || (walletOnchainGiftAction2 instanceof TL_wallet.walletOnchainGiftActionOfferCancel)) {
                                    nftitem2 = nftitem4;
                                    bVar = H;
                                    j2 = 0;
                                } else {
                                    nftitem2 = nftitem4;
                                    bVar = H;
                                    j2 = -Math.abs(j3);
                                }
                                wallettransaction.amount = j2;
                            } else {
                                nftitem2 = nftitem4;
                                bVar = H;
                                if (l65Var3.k != null) {
                                    TL_wallet.walletTransactionPeerStaking wallettransactionpeerstaking = new TL_wallet.walletTransactionPeerStaking();
                                    wallettransactionpeerstaking.action = l65Var3.k;
                                    wallettransactionpeerstaking.address = str10;
                                    wallettransaction.peer = wallettransactionpeerstaking;
                                    wallettransaction.amount = l65Var3.l;
                                }
                            }
                            TL_wallet.nftItem nftitem5 = nftitem2;
                            b bVar3 = bVar;
                            ep1 ep1Var = new ep1(cVar3, wallettransaction, nftitem5, bVar3, (byte) 24);
                            long nextLong = Utilities.b.nextLong();
                            wallettransaction.random_id = nextLong;
                            if (l65Var3 != null && l65Var3.j && l65Var3.i != null && (bArr2 = l65Var3.c) != null) {
                                textCommentFromBody = WalletEngine2.textCommentFromBody(Base64.encodeToString(bArr2, 2));
                                if (!TextUtils.isEmpty(textCommentFromBody)) {
                                    cVar3.R();
                                    if (!cVar3.S.containsKey(textCommentFromBody)) {
                                        cVar3.R.add(textCommentFromBody);
                                    }
                                    cVar3.S.put(textCommentFromBody, l65Var3.i);
                                    while (cVar3.R.size() > 50) {
                                        cVar3.S.remove(cVar3.R.remove(0));
                                    }
                                    try {
                                        JSONArray jSONArray = new JSONArray();
                                        ArrayList arrayList = cVar3.R;
                                        int size = arrayList.size();
                                        nftitem3 = nftitem5;
                                        int i3 = 0;
                                        while (i3 < size) {
                                            try {
                                                Object obj3 = arrayList.get(i3);
                                                i = i3 + 1;
                                                str7 = (String) obj3;
                                                bVar2 = bVar3;
                                            } catch (Exception e) {
                                                e = e;
                                                bVar2 = bVar3;
                                                l65Var2 = l65Var3;
                                                c.n("failed to save top-ups", e);
                                                cVar3.p.add(0, wallettransaction);
                                                if (nftitem3 != null) {
                                                }
                                                bVar2.l();
                                                bVar2.j();
                                                cVar3.d0();
                                                dda B = dda.B(i2);
                                                if (user2 == null) {
                                                }
                                                u87Var = null;
                                                wallettransaction.localMessageId = u87Var != null ? 0 : u87Var.f1();
                                                qicVar4 = qicVar3;
                                                if (qicVar4 != null) {
                                                }
                                                qicVar5.a(null);
                                                tL_updateWalletGaslessInfo = cVar3.f;
                                                if (tL_updateWalletGaslessInfo != null) {
                                                }
                                                str6 = null;
                                                c.S("prepare sending");
                                                TL_wallet.nftItem nftitem6 = nftitem3;
                                                final byte b = 1;
                                                final v55 v55Var = new v55(cVar3, ep1Var, B, u87Var, wallettransaction, str10, bVar2, nextLong, user2, l65Var2);
                                                WalletEngine2 walletEngine2 = cVar3.b;
                                                if (s85Var3 == null) {
                                                }
                                            }
                                            try {
                                                TL_stars.StarGift starGift = (TL_stars.StarGift) cVar3.S.get(str7);
                                                ArrayList arrayList2 = arrayList;
                                                l65Var2 = l65Var3;
                                                try {
                                                    SerializedData serializedData = new SerializedData(starGift.getObjectSize());
                                                    starGift.serializeToStream(serializedData);
                                                    jSONArray.put(new JSONObject().put("comment", str7).put("gift", Base64.encodeToString(serializedData.toByteArray(), 2)));
                                                    serializedData.cleanup();
                                                    bVar3 = bVar2;
                                                    i3 = i;
                                                    arrayList = arrayList2;
                                                    l65Var3 = l65Var2;
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    c.n("failed to save top-ups", e);
                                                    cVar3.p.add(0, wallettransaction);
                                                    if (nftitem3 != null) {
                                                    }
                                                    bVar2.l();
                                                    bVar2.j();
                                                    cVar3.d0();
                                                    dda B2 = dda.B(i2);
                                                    if (user2 == null) {
                                                    }
                                                    u87Var = null;
                                                    wallettransaction.localMessageId = u87Var != null ? 0 : u87Var.f1();
                                                    qicVar4 = qicVar3;
                                                    if (qicVar4 != null) {
                                                    }
                                                    qicVar5.a(null);
                                                    tL_updateWalletGaslessInfo = cVar3.f;
                                                    if (tL_updateWalletGaslessInfo != null) {
                                                    }
                                                    str6 = null;
                                                    c.S("prepare sending");
                                                    TL_wallet.nftItem nftitem62 = nftitem3;
                                                    final byte b2 = 1;
                                                    final v55 v55Var2 = new v55(cVar3, ep1Var, B2, u87Var, wallettransaction, str10, bVar2, nextLong, user2, l65Var2);
                                                    WalletEngine2 walletEngine22 = cVar3.b;
                                                    if (s85Var3 == null) {
                                                    }
                                                }
                                            } catch (Exception e3) {
                                                e = e3;
                                                l65Var2 = l65Var3;
                                                c.n("failed to save top-ups", e);
                                                cVar3.p.add(0, wallettransaction);
                                                if (nftitem3 != null) {
                                                }
                                                bVar2.l();
                                                bVar2.j();
                                                cVar3.d0();
                                                dda B22 = dda.B(i2);
                                                if (user2 == null) {
                                                }
                                                u87Var = null;
                                                wallettransaction.localMessageId = u87Var != null ? 0 : u87Var.f1();
                                                qicVar4 = qicVar3;
                                                if (qicVar4 != null) {
                                                }
                                                qicVar5.a(null);
                                                tL_updateWalletGaslessInfo = cVar3.f;
                                                if (tL_updateWalletGaslessInfo != null) {
                                                }
                                                str6 = null;
                                                c.S("prepare sending");
                                                TL_wallet.nftItem nftitem622 = nftitem3;
                                                final byte b22 = 1;
                                                final v55 v55Var22 = new v55(cVar3, ep1Var, B22, u87Var, wallettransaction, str10, bVar2, nextLong, user2, l65Var2);
                                                WalletEngine2 walletEngine222 = cVar3.b;
                                                if (s85Var3 == null) {
                                                }
                                            }
                                        }
                                        bVar2 = bVar3;
                                        l65Var2 = l65Var3;
                                        c.C().getSharedPreferences("gram_wallet_topups" + i2, 0).edit().putString("list", jSONArray.toString()).apply();
                                    } catch (Exception e4) {
                                        e = e4;
                                        nftitem3 = nftitem5;
                                    }
                                    cVar3.p.add(0, wallettransaction);
                                    if (nftitem3 != null) {
                                        i65 B3 = cVar3.B();
                                        B3.c.add(wallettransaction);
                                        B3.j();
                                        B3.g();
                                    }
                                    bVar2.l();
                                    bVar2.j();
                                    cVar3.d0();
                                    dda B222 = dda.B(i2);
                                    if (user2 == null && user2.id != ygc.h(i2).e() && nftitem3 == null) {
                                        String str11 = wallettransaction.comment;
                                        boolean z = wallettransaction.comment_encrypted;
                                        boolean z2 = wallettransaction.comment_encrypted_preparing;
                                        TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                                        int i4 = B222.getUserConfig().i();
                                        tL_messageService.id = i4;
                                        tL_messageService.local_id = i4;
                                        tL_messageService.random_id = nextLong;
                                        tL_messageService.dialog_id = user2.id;
                                        tL_messageService.out = true;
                                        tL_messageService.unread = true;
                                        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                        tL_messageService.from_id = tL_peerUser;
                                        tL_peerUser.user_id = B222.getUserConfig().e();
                                        tL_messageService.flags |= 256;
                                        TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                                        tL_messageService.peer_id = tL_peerUser2;
                                        tL_peerUser2.user_id = user2.id;
                                        tL_messageService.date = B222.getConnectionsManager().getCurrentTime();
                                        tL_messageService.send_state = 1;
                                        TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = new TLRPC.TL_messageActionGramTransfer();
                                        tL_messageActionGramTransfer.amount = j3;
                                        tL_messageActionGramTransfer.peer_address = str10;
                                        tL_messageActionGramTransfer.transaction_id = "";
                                        tL_messageActionGramTransfer.comment = str11;
                                        tL_messageActionGramTransfer.comment_encrypted = z;
                                        tL_messageActionGramTransfer.comment_encrypted_preparing = z2;
                                        tL_messageService.action = tL_messageActionGramTransfer;
                                        B222.getUserConfig().u(false);
                                        u87 u87Var2 = new u87(B222.currentAccount, tL_messageService, false, true);
                                        u87Var2.X1 = true;
                                        ArrayList arrayList3 = new ArrayList();
                                        arrayList3.add(tL_messageService);
                                        B222.getMessagesStorage().l1(arrayList3, false, true, false, 0, false, 0, 0L);
                                        B222.getMessagesController().A5(0, user2.id, en4.t(u87Var2));
                                        B222.getNotificationCenter().k(3, new Object[0]);
                                        B222.e0(tL_messageService, false);
                                        u87Var = u87Var2;
                                    } else {
                                        u87Var = null;
                                    }
                                    wallettransaction.localMessageId = u87Var != null ? 0 : u87Var.f1();
                                    qicVar4 = qicVar3;
                                    if (qicVar4 != null) {
                                        qicVar4.a(wallettransaction);
                                    }
                                    qicVar5.a(null);
                                    tL_updateWalletGaslessInfo = cVar3.f;
                                    if (tL_updateWalletGaslessInfo != null && !TextUtils.isEmpty(tL_updateWalletGaslessInfo.relayer_address)) {
                                        tL_updateWalletGaslessInfo2 = cVar3.f;
                                        if (tL_updateWalletGaslessInfo2.available) {
                                            str6 = tL_updateWalletGaslessInfo2.relayer_address;
                                            c.S("prepare sending");
                                            TL_wallet.nftItem nftitem6222 = nftitem3;
                                            final byte b222 = 1;
                                            final v55 v55Var222 = new v55(cVar3, ep1Var, B222, u87Var, wallettransaction, str10, bVar2, nextLong, user2, l65Var2);
                                            WalletEngine2 walletEngine2222 = cVar3.b;
                                            if (s85Var3 == null) {
                                                if (nftitem6222 == null) {
                                                    walletEngine2222.prepareSend(n65Var, str10, j3, str9, bArr3, str6, v55Var222);
                                                    return;
                                                } else {
                                                    final byte b3 = 2;
                                                    walletEngine2222.prepareSendNFT(n65Var, str10, nftitem6222.address, str9, new jic() { // from class: w55
                                                        @Override // jic
                                                        public final void a(Object obj4, Object obj5) {
                                                            byte b4 = b3;
                                                            v55 v55Var3 = v55Var222;
                                                            TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj4;
                                                            String str12 = (String) obj5;
                                                            switch (b4) {
                                                                case 0:
                                                                    v55Var3.a(sendtransfer, null, str12);
                                                                    break;
                                                                case 1:
                                                                    v55Var3.a(sendtransfer, null, str12);
                                                                    break;
                                                                default:
                                                                    v55Var3.a(sendtransfer, null, str12);
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                            }
                                            s85 s85Var4 = s85Var2;
                                            if (s85Var4 == null) {
                                                walletEngine2222.prepareTonConnectTransfer(n65Var, s85Var3, x07.n(nextLong, "deposit:"), new jic() { // from class: w55
                                                    @Override // jic
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b4 = b222;
                                                        v55 v55Var3 = v55Var222;
                                                        TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj4;
                                                        String str12 = (String) obj5;
                                                        switch (b4) {
                                                            case 0:
                                                                v55Var3.a(sendtransfer, null, str12);
                                                                break;
                                                            case 1:
                                                                v55Var3.a(sendtransfer, null, str12);
                                                                break;
                                                            default:
                                                                v55Var3.a(sendtransfer, null, str12);
                                                                break;
                                                        }
                                                    }
                                                });
                                                return;
                                            } else {
                                                final byte b4 = 0;
                                                walletEngine2222.prepareTonConnectTransferPair(n65Var, s85Var3, s85Var4, x07.n(nextLong, "prepared:"), new jic() { // from class: w55
                                                    @Override // jic
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b42 = b4;
                                                        v55 v55Var3 = v55Var222;
                                                        TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj4;
                                                        String str12 = (String) obj5;
                                                        switch (b42) {
                                                            case 0:
                                                                v55Var3.a(sendtransfer, null, str12);
                                                                break;
                                                            case 1:
                                                                v55Var3.a(sendtransfer, null, str12);
                                                                break;
                                                            default:
                                                                v55Var3.a(sendtransfer, null, str12);
                                                                break;
                                                        }
                                                    }
                                                });
                                                return;
                                            }
                                        }
                                    }
                                    str6 = null;
                                    c.S("prepare sending");
                                    TL_wallet.nftItem nftitem62222 = nftitem3;
                                    final byte b2222 = 1;
                                    final v55 v55Var2222 = new v55(cVar3, ep1Var, B222, u87Var, wallettransaction, str10, bVar2, nextLong, user2, l65Var2);
                                    WalletEngine2 walletEngine22222 = cVar3.b;
                                    if (s85Var3 == null) {
                                    }
                                }
                            }
                            nftitem3 = nftitem5;
                            bVar2 = bVar3;
                            l65Var2 = l65Var3;
                            cVar3.p.add(0, wallettransaction);
                            if (nftitem3 != null) {
                            }
                            bVar2.l();
                            bVar2.j();
                            cVar3.d0();
                            dda B2222 = dda.B(i2);
                            if (user2 == null) {
                            }
                            u87Var = null;
                            wallettransaction.localMessageId = u87Var != null ? 0 : u87Var.f1();
                            qicVar4 = qicVar3;
                            if (qicVar4 != null) {
                            }
                            qicVar5.a(null);
                            tL_updateWalletGaslessInfo = cVar3.f;
                            if (tL_updateWalletGaslessInfo != null) {
                                tL_updateWalletGaslessInfo2 = cVar3.f;
                                if (tL_updateWalletGaslessInfo2.available) {
                                }
                            }
                            str6 = null;
                            c.S("prepare sending");
                            TL_wallet.nftItem nftitem622222 = nftitem3;
                            final byte b22222 = 1;
                            final v55 v55Var22222 = new v55(cVar3, ep1Var, B2222, u87Var, wallettransaction, str10, bVar2, nextLong, user2, l65Var2);
                            WalletEngine2 walletEngine222222 = cVar3.b;
                            if (s85Var3 == null) {
                            }
                        } else {
                            nftitem2 = nftitem4;
                            bVar = H;
                        }
                        if (s85Var3 == null || nftitem2 == null) {
                            wallettransaction.peer = c.h(user2, str10, str5);
                        } else {
                            TL_wallet.walletTransactionPeerTelegramGift wallettransactionpeertelegramgift = new TL_wallet.walletTransactionPeerTelegramGift();
                            wallettransactionpeertelegramgift.own_profile = user2 != null && user2.id == ygc.h(i2).e();
                            wallettransaction.peer = wallettransactionpeertelegramgift;
                        }
                        TL_wallet.nftItem nftitem52 = nftitem2;
                        b bVar32 = bVar;
                        ep1 ep1Var2 = new ep1(cVar3, wallettransaction, nftitem52, bVar32, (byte) 24);
                        long nextLong2 = Utilities.b.nextLong();
                        wallettransaction.random_id = nextLong2;
                        if (l65Var3 != null) {
                            textCommentFromBody = WalletEngine2.textCommentFromBody(Base64.encodeToString(bArr2, 2));
                            if (!TextUtils.isEmpty(textCommentFromBody)) {
                            }
                        }
                        nftitem3 = nftitem52;
                        bVar2 = bVar32;
                        l65Var2 = l65Var3;
                        cVar3.p.add(0, wallettransaction);
                        if (nftitem3 != null) {
                        }
                        bVar2.l();
                        bVar2.j();
                        cVar3.d0();
                        dda B22222 = dda.B(i2);
                        if (user2 == null) {
                        }
                        u87Var = null;
                        wallettransaction.localMessageId = u87Var != null ? 0 : u87Var.f1();
                        qicVar4 = qicVar3;
                        if (qicVar4 != null) {
                        }
                        qicVar5.a(null);
                        tL_updateWalletGaslessInfo = cVar3.f;
                        if (tL_updateWalletGaslessInfo != null) {
                        }
                        str6 = null;
                        c.S("prepare sending");
                        TL_wallet.nftItem nftitem6222222 = nftitem3;
                        final byte b222222 = 1;
                        final v55 v55Var222222 = new v55(cVar3, ep1Var2, B22222, u87Var, wallettransaction, str10, bVar2, nextLong2, user2, l65Var2);
                        WalletEngine2 walletEngine2222222 = cVar3.b;
                        if (s85Var3 == null) {
                        }
                    }
                });
                break;
        }
    }
}
