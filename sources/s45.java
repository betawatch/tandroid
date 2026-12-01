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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class s45 implements Runnable {
    public final /* synthetic */ vhc E;
    public final /* synthetic */ w75 F;
    public final /* synthetic */ byte a;
    public final /* synthetic */ c b;
    public final /* synthetic */ String c;
    public final /* synthetic */ vhc d;
    public final /* synthetic */ TL_wallet.nftItem e;
    public final /* synthetic */ String f;
    public final /* synthetic */ String h;
    public final /* synthetic */ byte[] n;
    public final /* synthetic */ long r;
    public final /* synthetic */ p55 s;
    public final /* synthetic */ w75 w;
    public final /* synthetic */ TLRPC.User x;
    public final /* synthetic */ String y;

    public /* synthetic */ s45(c cVar, String str, vhc vhcVar, TL_wallet.nftItem nftitem, String str2, String str3, byte[] bArr, long j, p55 p55Var, w75 w75Var, TLRPC.User user, String str4, vhc vhcVar2, w75 w75Var2, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = str;
        this.d = vhcVar;
        this.e = nftitem;
        this.f = str2;
        this.h = str3;
        this.n = bArr;
        this.r = j;
        this.s = p55Var;
        this.w = w75Var;
        this.x = user;
        this.y = str4;
        this.E = vhcVar2;
        this.F = w75Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                c cVar = this.b;
                String str = this.c;
                vhc vhcVar = this.d;
                s45 s45Var = new s45(cVar, str, vhcVar, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x, this.y, this.E, this.F, (byte) 1);
                if (cVar.V() && !cVar.U()) {
                    c.S("send " + str + ": asking passcode");
                    e S = LaunchActivity.S();
                    if (S != null) {
                        lg0 lg0Var = new lg0();
                        lg0Var.a = true;
                        boolean[] zArr = {false};
                        g55 g55Var = new g55(zArr, vhcVar);
                        g55Var.W = new nh4(zArr, s45Var, (byte) 16);
                        S.showAsSheet(g55Var, lg0Var);
                        break;
                    } else {
                        vhcVar.a("PASSCODE_FAILED");
                        break;
                    }
                } else {
                    s45Var.run();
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
                final vhc vhcVar2 = this.d;
                final TL_wallet.nftItem nftitem = this.e;
                final String str3 = this.f;
                final String str4 = this.h;
                final byte[] bArr = this.n;
                final long j = this.r;
                final p55 p55Var = this.s;
                final w75 w75Var = this.w;
                final TLRPC.User user = this.x;
                final String str5 = this.y;
                final vhc vhcVar3 = this.E;
                final w75 w75Var2 = this.F;
                cVar2.F(false, true, true, new ohc() { // from class: u45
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
                    @Override // ohc
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void a(Object obj, Object obj2) {
                        TL_wallet.nftItem nftitem2;
                        b bVar;
                        TL_wallet.nftItem nftitem3;
                        b bVar2;
                        p55 p55Var2;
                        z77 z77Var;
                        vhc vhcVar4;
                        TL_update.TL_updateWalletGaslessInfo tL_updateWalletGaslessInfo;
                        String str6;
                        TL_update.TL_updateWalletGaslessInfo tL_updateWalletGaslessInfo2;
                        byte[] bArr2;
                        String textCommentFromBody;
                        int i;
                        String str7;
                        long j2;
                        r55 r55Var = (r55) obj;
                        String str8 = (String) obj2;
                        c cVar3 = c.this;
                        int i2 = cVar3.a;
                        vhc vhcVar5 = vhcVar2;
                        if (str8 != null) {
                            vhcVar5.a(str8);
                            return;
                        }
                        if (r55Var == null) {
                            vhcVar5.a("NULL_ERROR");
                            return;
                        }
                        if (cVar3.b == null) {
                            vhcVar5.a("NULL_ENGINE");
                            return;
                        }
                        TL_wallet.nftItem nftitem4 = nftitem;
                        if (nftitem4 != null) {
                            if (!c.b(str3, cVar3.y())) {
                                vhcVar5.a("WALLET_CHANGED");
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
                        p55 p55Var3 = p55Var;
                        String str10 = str2;
                        w75 w75Var3 = w75Var;
                        TLRPC.User user2 = user;
                        if (p55Var3 != null) {
                            if (p55Var3.h != null) {
                                TL_wallet.walletTransactionPeerOnchainGift wallettransactionpeeronchaingift = new TL_wallet.walletTransactionPeerOnchainGift();
                                TL_wallet.WalletOnchainGiftAction walletOnchainGiftAction = p55Var3.h;
                                wallettransactionpeeronchaingift.action = walletOnchainGiftAction;
                                wallettransactionpeeronchaingift.address = rx7.a(walletOnchainGiftAction);
                                wallettransaction.peer = wallettransactionpeeronchaingift;
                                wallettransaction.nft = cVar3.f0(p55Var3.i);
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
                                if (p55Var3.k != null) {
                                    TL_wallet.walletTransactionPeerStaking wallettransactionpeerstaking = new TL_wallet.walletTransactionPeerStaking();
                                    wallettransactionpeerstaking.action = p55Var3.k;
                                    wallettransactionpeerstaking.address = str10;
                                    wallettransaction.peer = wallettransactionpeerstaking;
                                    wallettransaction.amount = p55Var3.l;
                                }
                            }
                            TL_wallet.nftItem nftitem5 = nftitem2;
                            b bVar3 = bVar;
                            po1 po1Var = new po1(cVar3, wallettransaction, nftitem5, bVar3, (byte) 24);
                            long nextLong = Utilities.b.nextLong();
                            wallettransaction.random_id = nextLong;
                            if (p55Var3 != null && p55Var3.j && p55Var3.i != null && (bArr2 = p55Var3.c) != null) {
                                textCommentFromBody = WalletEngine2.textCommentFromBody(Base64.encodeToString(bArr2, 2));
                                if (!TextUtils.isEmpty(textCommentFromBody)) {
                                    cVar3.R();
                                    if (!cVar3.S.containsKey(textCommentFromBody)) {
                                        cVar3.R.add(textCommentFromBody);
                                    }
                                    cVar3.S.put(textCommentFromBody, p55Var3.i);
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
                                                p55Var2 = p55Var3;
                                                c.n("failed to save top-ups", e);
                                                cVar3.p.add(0, wallettransaction);
                                                if (nftitem3 != null) {
                                                }
                                                bVar2.l();
                                                bVar2.j();
                                                cVar3.d0();
                                                oca B = oca.B(i2);
                                                if (user2 == null) {
                                                }
                                                z77Var = null;
                                                wallettransaction.localMessageId = z77Var != null ? 0 : z77Var.e1();
                                                vhcVar4 = vhcVar3;
                                                if (vhcVar4 != null) {
                                                }
                                                vhcVar5.a(null);
                                                tL_updateWalletGaslessInfo = cVar3.f;
                                                if (tL_updateWalletGaslessInfo != null) {
                                                }
                                                str6 = null;
                                                c.S("prepare sending");
                                                TL_wallet.nftItem nftitem6 = nftitem3;
                                                final byte b = 1;
                                                final z45 z45Var = new z45(cVar3, po1Var, B, z77Var, wallettransaction, str10, bVar2, nextLong, user2, p55Var2);
                                                WalletEngine2 walletEngine2 = cVar3.b;
                                                if (w75Var3 == null) {
                                                }
                                            }
                                            try {
                                                TL_stars.StarGift starGift = (TL_stars.StarGift) cVar3.S.get(str7);
                                                ArrayList arrayList2 = arrayList;
                                                p55Var2 = p55Var3;
                                                try {
                                                    SerializedData serializedData = new SerializedData(starGift.getObjectSize());
                                                    starGift.serializeToStream(serializedData);
                                                    jSONArray.put(new JSONObject().put("comment", str7).put("gift", Base64.encodeToString(serializedData.toByteArray(), 2)));
                                                    serializedData.cleanup();
                                                    bVar3 = bVar2;
                                                    i3 = i;
                                                    arrayList = arrayList2;
                                                    p55Var3 = p55Var2;
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    c.n("failed to save top-ups", e);
                                                    cVar3.p.add(0, wallettransaction);
                                                    if (nftitem3 != null) {
                                                    }
                                                    bVar2.l();
                                                    bVar2.j();
                                                    cVar3.d0();
                                                    oca B2 = oca.B(i2);
                                                    if (user2 == null) {
                                                    }
                                                    z77Var = null;
                                                    wallettransaction.localMessageId = z77Var != null ? 0 : z77Var.e1();
                                                    vhcVar4 = vhcVar3;
                                                    if (vhcVar4 != null) {
                                                    }
                                                    vhcVar5.a(null);
                                                    tL_updateWalletGaslessInfo = cVar3.f;
                                                    if (tL_updateWalletGaslessInfo != null) {
                                                    }
                                                    str6 = null;
                                                    c.S("prepare sending");
                                                    TL_wallet.nftItem nftitem62 = nftitem3;
                                                    final byte b2 = 1;
                                                    final z45 z45Var2 = new z45(cVar3, po1Var, B2, z77Var, wallettransaction, str10, bVar2, nextLong, user2, p55Var2);
                                                    WalletEngine2 walletEngine22 = cVar3.b;
                                                    if (w75Var3 == null) {
                                                    }
                                                }
                                            } catch (Exception e3) {
                                                e = e3;
                                                p55Var2 = p55Var3;
                                                c.n("failed to save top-ups", e);
                                                cVar3.p.add(0, wallettransaction);
                                                if (nftitem3 != null) {
                                                }
                                                bVar2.l();
                                                bVar2.j();
                                                cVar3.d0();
                                                oca B22 = oca.B(i2);
                                                if (user2 == null) {
                                                }
                                                z77Var = null;
                                                wallettransaction.localMessageId = z77Var != null ? 0 : z77Var.e1();
                                                vhcVar4 = vhcVar3;
                                                if (vhcVar4 != null) {
                                                }
                                                vhcVar5.a(null);
                                                tL_updateWalletGaslessInfo = cVar3.f;
                                                if (tL_updateWalletGaslessInfo != null) {
                                                }
                                                str6 = null;
                                                c.S("prepare sending");
                                                TL_wallet.nftItem nftitem622 = nftitem3;
                                                final byte b22 = 1;
                                                final z45 z45Var22 = new z45(cVar3, po1Var, B22, z77Var, wallettransaction, str10, bVar2, nextLong, user2, p55Var2);
                                                WalletEngine2 walletEngine222 = cVar3.b;
                                                if (w75Var3 == null) {
                                                }
                                            }
                                        }
                                        bVar2 = bVar3;
                                        p55Var2 = p55Var3;
                                        c.C().getSharedPreferences("gram_wallet_topups" + i2, 0).edit().putString("list", jSONArray.toString()).apply();
                                    } catch (Exception e4) {
                                        e = e4;
                                        nftitem3 = nftitem5;
                                    }
                                    cVar3.p.add(0, wallettransaction);
                                    if (nftitem3 != null) {
                                        m55 B3 = cVar3.B();
                                        B3.c.add(wallettransaction);
                                        B3.j();
                                        B3.g();
                                    }
                                    bVar2.l();
                                    bVar2.j();
                                    cVar3.d0();
                                    oca B222 = oca.B(i2);
                                    if (user2 == null && user2.id != dgc.h(i2).e() && nftitem3 == null) {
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
                                        z77 z77Var2 = new z77(B222.currentAccount, tL_messageService, false, true);
                                        z77Var2.X1 = true;
                                        ArrayList arrayList3 = new ArrayList();
                                        arrayList3.add(tL_messageService);
                                        B222.getMessagesStorage().k1(arrayList3, false, true, false, 0, false, 0, 0L);
                                        B222.getMessagesController().z5(0, user2.id, nf4.u(z77Var2));
                                        B222.getNotificationCenter().k(3, new Object[0]);
                                        B222.e0(tL_messageService, false);
                                        z77Var = z77Var2;
                                    } else {
                                        z77Var = null;
                                    }
                                    wallettransaction.localMessageId = z77Var != null ? 0 : z77Var.e1();
                                    vhcVar4 = vhcVar3;
                                    if (vhcVar4 != null) {
                                        vhcVar4.a(wallettransaction);
                                    }
                                    vhcVar5.a(null);
                                    tL_updateWalletGaslessInfo = cVar3.f;
                                    if (tL_updateWalletGaslessInfo != null && !TextUtils.isEmpty(tL_updateWalletGaslessInfo.relayer_address)) {
                                        tL_updateWalletGaslessInfo2 = cVar3.f;
                                        if (tL_updateWalletGaslessInfo2.available) {
                                            str6 = tL_updateWalletGaslessInfo2.relayer_address;
                                            c.S("prepare sending");
                                            TL_wallet.nftItem nftitem6222 = nftitem3;
                                            final byte b222 = 1;
                                            final z45 z45Var222 = new z45(cVar3, po1Var, B222, z77Var, wallettransaction, str10, bVar2, nextLong, user2, p55Var2);
                                            WalletEngine2 walletEngine2222 = cVar3.b;
                                            if (w75Var3 == null) {
                                                if (nftitem6222 == null) {
                                                    walletEngine2222.prepareSend(r55Var, str10, j3, str9, bArr3, str6, z45Var222);
                                                    return;
                                                } else {
                                                    final byte b3 = 2;
                                                    walletEngine2222.prepareSendNFT(r55Var, str10, nftitem6222.address, str9, new ohc() { // from class: a55
                                                        @Override // ohc
                                                        public final void a(Object obj4, Object obj5) {
                                                            byte b4 = b3;
                                                            z45 z45Var3 = z45Var222;
                                                            TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj4;
                                                            String str12 = (String) obj5;
                                                            switch (b4) {
                                                                case 0:
                                                                    z45Var3.a(sendtransfer, null, str12);
                                                                    break;
                                                                case 1:
                                                                    z45Var3.a(sendtransfer, null, str12);
                                                                    break;
                                                                default:
                                                                    z45Var3.a(sendtransfer, null, str12);
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                            }
                                            w75 w75Var4 = w75Var2;
                                            if (w75Var4 == null) {
                                                walletEngine2222.prepareTonConnectTransfer(r55Var, w75Var3, rw6.n(nextLong, "deposit:"), new ohc() { // from class: a55
                                                    @Override // ohc
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b4 = b222;
                                                        z45 z45Var3 = z45Var222;
                                                        TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj4;
                                                        String str12 = (String) obj5;
                                                        switch (b4) {
                                                            case 0:
                                                                z45Var3.a(sendtransfer, null, str12);
                                                                break;
                                                            case 1:
                                                                z45Var3.a(sendtransfer, null, str12);
                                                                break;
                                                            default:
                                                                z45Var3.a(sendtransfer, null, str12);
                                                                break;
                                                        }
                                                    }
                                                });
                                                return;
                                            } else {
                                                final byte b4 = 0;
                                                walletEngine2222.prepareTonConnectTransferPair(r55Var, w75Var3, w75Var4, rw6.n(nextLong, "prepared:"), new ohc() { // from class: a55
                                                    @Override // ohc
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b42 = b4;
                                                        z45 z45Var3 = z45Var222;
                                                        TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj4;
                                                        String str12 = (String) obj5;
                                                        switch (b42) {
                                                            case 0:
                                                                z45Var3.a(sendtransfer, null, str12);
                                                                break;
                                                            case 1:
                                                                z45Var3.a(sendtransfer, null, str12);
                                                                break;
                                                            default:
                                                                z45Var3.a(sendtransfer, null, str12);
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
                                    final z45 z45Var2222 = new z45(cVar3, po1Var, B222, z77Var, wallettransaction, str10, bVar2, nextLong, user2, p55Var2);
                                    WalletEngine2 walletEngine22222 = cVar3.b;
                                    if (w75Var3 == null) {
                                    }
                                }
                            }
                            nftitem3 = nftitem5;
                            bVar2 = bVar3;
                            p55Var2 = p55Var3;
                            cVar3.p.add(0, wallettransaction);
                            if (nftitem3 != null) {
                            }
                            bVar2.l();
                            bVar2.j();
                            cVar3.d0();
                            oca B2222 = oca.B(i2);
                            if (user2 == null) {
                            }
                            z77Var = null;
                            wallettransaction.localMessageId = z77Var != null ? 0 : z77Var.e1();
                            vhcVar4 = vhcVar3;
                            if (vhcVar4 != null) {
                            }
                            vhcVar5.a(null);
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
                            final z45 z45Var22222 = new z45(cVar3, po1Var, B2222, z77Var, wallettransaction, str10, bVar2, nextLong, user2, p55Var2);
                            WalletEngine2 walletEngine222222 = cVar3.b;
                            if (w75Var3 == null) {
                            }
                        } else {
                            nftitem2 = nftitem4;
                            bVar = H;
                        }
                        if (w75Var3 == null || nftitem2 == null) {
                            wallettransaction.peer = c.h(user2, str10, str5);
                        } else {
                            TL_wallet.walletTransactionPeerTelegramGift wallettransactionpeertelegramgift = new TL_wallet.walletTransactionPeerTelegramGift();
                            wallettransactionpeertelegramgift.own_profile = user2 != null && user2.id == dgc.h(i2).e();
                            wallettransaction.peer = wallettransactionpeertelegramgift;
                        }
                        TL_wallet.nftItem nftitem52 = nftitem2;
                        b bVar32 = bVar;
                        po1 po1Var2 = new po1(cVar3, wallettransaction, nftitem52, bVar32, (byte) 24);
                        long nextLong2 = Utilities.b.nextLong();
                        wallettransaction.random_id = nextLong2;
                        if (p55Var3 != null) {
                            textCommentFromBody = WalletEngine2.textCommentFromBody(Base64.encodeToString(bArr2, 2));
                            if (!TextUtils.isEmpty(textCommentFromBody)) {
                            }
                        }
                        nftitem3 = nftitem52;
                        bVar2 = bVar32;
                        p55Var2 = p55Var3;
                        cVar3.p.add(0, wallettransaction);
                        if (nftitem3 != null) {
                        }
                        bVar2.l();
                        bVar2.j();
                        cVar3.d0();
                        oca B22222 = oca.B(i2);
                        if (user2 == null) {
                        }
                        z77Var = null;
                        wallettransaction.localMessageId = z77Var != null ? 0 : z77Var.e1();
                        vhcVar4 = vhcVar3;
                        if (vhcVar4 != null) {
                        }
                        vhcVar5.a(null);
                        tL_updateWalletGaslessInfo = cVar3.f;
                        if (tL_updateWalletGaslessInfo != null) {
                        }
                        str6 = null;
                        c.S("prepare sending");
                        TL_wallet.nftItem nftitem6222222 = nftitem3;
                        final byte b222222 = 1;
                        final z45 z45Var222222 = new z45(cVar3, po1Var2, B22222, z77Var, wallettransaction, str10, bVar2, nextLong2, user2, p55Var2);
                        WalletEngine2 walletEngine2222222 = cVar3.b;
                        if (w75Var3 == null) {
                        }
                    }
                });
                break;
        }
    }
}
