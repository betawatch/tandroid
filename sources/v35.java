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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class v35 implements Runnable {
    public final /* synthetic */ rfc E;
    public final /* synthetic */ r65 F;
    public final /* synthetic */ byte a;
    public final /* synthetic */ c b;
    public final /* synthetic */ String c;
    public final /* synthetic */ rfc d;
    public final /* synthetic */ TL_wallet.nftItem e;
    public final /* synthetic */ String f;
    public final /* synthetic */ String h;
    public final /* synthetic */ byte[] n;
    public final /* synthetic */ long r;
    public final /* synthetic */ t45 s;
    public final /* synthetic */ r65 w;
    public final /* synthetic */ TLRPC.User x;
    public final /* synthetic */ String y;

    public /* synthetic */ v35(c cVar, String str, rfc rfcVar, TL_wallet.nftItem nftitem, String str2, String str3, byte[] bArr, long j, t45 t45Var, r65 r65Var, TLRPC.User user, String str4, rfc rfcVar2, r65 r65Var2, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = str;
        this.d = rfcVar;
        this.e = nftitem;
        this.f = str2;
        this.h = str3;
        this.n = bArr;
        this.r = j;
        this.s = t45Var;
        this.w = r65Var;
        this.x = user;
        this.y = str4;
        this.E = rfcVar2;
        this.F = r65Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                c cVar = this.b;
                String str = this.c;
                rfc rfcVar = this.d;
                v35 v35Var = new v35(cVar, str, rfcVar, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x, this.y, this.E, this.F, (byte) 1);
                if (cVar.S() && !cVar.R()) {
                    c.P("send " + str + ": asking passcode");
                    e S = LaunchActivity.S();
                    if (S != null) {
                        ch0 ch0Var = new ch0();
                        ch0Var.a = true;
                        boolean[] zArr = {false};
                        k45 k45Var = new k45(zArr, rfcVar);
                        k45Var.W = new vf4(zArr, v35Var, (byte) 18);
                        S.showAsSheet(k45Var, ch0Var);
                        break;
                    } else {
                        rfcVar.a("PASSCODE_FAILED");
                        break;
                    }
                } else {
                    v35Var.run();
                    break;
                }
                break;
            default:
                StringBuilder sb = new StringBuilder("send ");
                final String str2 = this.c;
                sb.append(str2);
                sb.append(": ready, get secret phrase");
                c.P(sb.toString());
                final c cVar2 = this.b;
                final rfc rfcVar2 = this.d;
                final TL_wallet.nftItem nftitem = this.e;
                final String str3 = this.f;
                final String str4 = this.h;
                final byte[] bArr = this.n;
                final long j = this.r;
                final t45 t45Var = this.s;
                final r65 r65Var = this.w;
                final TLRPC.User user = this.x;
                final String str5 = this.y;
                final rfc rfcVar3 = this.E;
                final r65 r65Var2 = this.F;
                cVar2.E(false, true, true, new kfc() { // from class: x35
                    /* JADX WARN: Removed duplicated region for block: B:103:0x02ec  */
                    /* JADX WARN: Removed duplicated region for block: B:69:0x01ff  */
                    /* JADX WARN: Removed duplicated region for block: B:72:0x021d  */
                    /* JADX WARN: Removed duplicated region for block: B:77:0x02ea  */
                    /* JADX WARN: Removed duplicated region for block: B:80:0x02f8  */
                    /* JADX WARN: Removed duplicated region for block: B:83:0x0303  */
                    /* JADX WARN: Removed duplicated region for block: B:87:0x0311  */
                    /* JADX WARN: Removed duplicated region for block: B:90:0x0333  */
                    /* JADX WARN: Removed duplicated region for block: B:96:0x0361  */
                    @Override // kfc
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void a(Object obj, Object obj2) {
                        TL_wallet.nftItem nftitem2;
                        b bVar;
                        TL_wallet.nftItem nftitem3;
                        b bVar2;
                        t45 t45Var2;
                        s67 s67Var;
                        rfc rfcVar4;
                        TL_update.TL_updateWalletGaslessInfo tL_updateWalletGaslessInfo;
                        String str6;
                        TL_update.TL_updateWalletGaslessInfo tL_updateWalletGaslessInfo2;
                        byte[] bArr2;
                        TL_stars.StarGift starGift;
                        ArrayList arrayList;
                        long j2;
                        v45 v45Var = (v45) obj;
                        String str7 = (String) obj2;
                        c cVar3 = c.this;
                        int i = cVar3.a;
                        rfc rfcVar5 = rfcVar2;
                        if (str7 != null) {
                            rfcVar5.a(str7);
                            return;
                        }
                        if (v45Var == null) {
                            rfcVar5.a("NULL_ERROR");
                            return;
                        }
                        if (cVar3.b == null) {
                            rfcVar5.a("NULL_ENGINE");
                            return;
                        }
                        TL_wallet.nftItem nftitem4 = nftitem;
                        if (nftitem4 != null) {
                            if (!c.b(str3, cVar3.x())) {
                                rfcVar5.a("WALLET_CHANGED");
                                return;
                            }
                        }
                        b G = cVar3.G();
                        TL_wallet.walletTransaction wallettransaction = new TL_wallet.walletTransaction();
                        wallettransaction.incoming = false;
                        wallettransaction.pending = true;
                        String str8 = str4;
                        wallettransaction.comment = str8;
                        wallettransaction.comment_encrypted = false;
                        byte[] bArr3 = bArr;
                        wallettransaction.comment_encrypted_preparing = (nftitem4 != null || bArr3 == null || TextUtils.isEmpty(str8)) ? false : true;
                        wallettransaction.date = ConnectionsManager.getInstance(i).getCurrentTime();
                        long j3 = j;
                        wallettransaction.amount = j3;
                        wallettransaction.nft = nftitem4;
                        t45 t45Var3 = t45Var;
                        r65 r65Var3 = r65Var;
                        TLRPC.User user2 = user;
                        String str9 = str2;
                        if (t45Var3 == null || t45Var3.h == null) {
                            nftitem2 = nftitem4;
                            bVar = G;
                            if (r65Var3 == null || nftitem2 == null) {
                                wallettransaction.peer = c.h(user2, str9, str5);
                            } else {
                                TL_wallet.walletTransactionPeerTelegramGift wallettransactionpeertelegramgift = new TL_wallet.walletTransactionPeerTelegramGift();
                                wallettransactionpeertelegramgift.own_profile = user2 != null && user2.id == aec.h(i).e();
                                wallettransaction.peer = wallettransactionpeertelegramgift;
                            }
                        } else {
                            TL_wallet.walletTransactionPeerOnchainGift wallettransactionpeeronchaingift = new TL_wallet.walletTransactionPeerOnchainGift();
                            TL_wallet.WalletOnchainGiftAction walletOnchainGiftAction = t45Var3.h;
                            wallettransactionpeeronchaingift.action = walletOnchainGiftAction;
                            wallettransactionpeeronchaingift.address = ov7.a(walletOnchainGiftAction);
                            wallettransaction.peer = wallettransactionpeeronchaingift;
                            wallettransaction.nft = cVar3.c0(t45Var3.i);
                            TL_wallet.WalletOnchainGiftAction walletOnchainGiftAction2 = wallettransactionpeeronchaingift.action;
                            if ((walletOnchainGiftAction2 instanceof TL_wallet.walletOnchainGiftActionOfferAccept) || (walletOnchainGiftAction2 instanceof TL_wallet.walletOnchainGiftActionOfferCancel)) {
                                nftitem2 = nftitem4;
                                bVar = G;
                                j2 = 0;
                            } else {
                                nftitem2 = nftitem4;
                                bVar = G;
                                j2 = -Math.abs(j3);
                            }
                            wallettransaction.amount = j2;
                        }
                        TL_wallet.nftItem nftitem5 = nftitem2;
                        b bVar3 = bVar;
                        bp1 bp1Var = new bp1(cVar3, wallettransaction, nftitem5, bVar3, (byte) 24);
                        long nextLong = Utilities.b.nextLong();
                        wallettransaction.random_id = nextLong;
                        if (t45Var3 != null && t45Var3.j && t45Var3.i != null && (bArr2 = t45Var3.c) != null) {
                            String textCommentFromBody = WalletEngine2.textCommentFromBody(Base64.encodeToString(bArr2, 2));
                            if (!TextUtils.isEmpty(textCommentFromBody)) {
                                cVar3.O();
                                if (!cVar3.S.containsKey(textCommentFromBody)) {
                                    cVar3.R.add(textCommentFromBody);
                                }
                                cVar3.S.put(textCommentFromBody, t45Var3.i);
                                while (cVar3.R.size() > 50) {
                                    cVar3.S.remove(cVar3.R.remove(0));
                                }
                                try {
                                    JSONArray jSONArray = new JSONArray();
                                    ArrayList arrayList2 = cVar3.R;
                                    int size = arrayList2.size();
                                    nftitem3 = nftitem5;
                                    int i2 = 0;
                                    while (i2 < size) {
                                        try {
                                            Object obj3 = arrayList2.get(i2);
                                            int i3 = i2 + 1;
                                            String str10 = (String) obj3;
                                            bVar2 = bVar3;
                                            try {
                                                starGift = (TL_stars.StarGift) cVar3.S.get(str10);
                                                arrayList = arrayList2;
                                                t45Var2 = t45Var3;
                                            } catch (Exception e) {
                                                e = e;
                                                t45Var2 = t45Var3;
                                                c.n("failed to save top-ups", e);
                                                cVar3.p.add(0, wallettransaction);
                                                if (nftitem3 != null) {
                                                }
                                                bVar2.k();
                                                bVar2.i();
                                                cVar3.a0();
                                                jaa B = jaa.B(i);
                                                if (user2 == null) {
                                                }
                                                s67Var = null;
                                                wallettransaction.localMessageId = s67Var == null ? 0 : s67Var.e1();
                                                rfcVar4 = rfcVar3;
                                                if (rfcVar4 != null) {
                                                }
                                                rfcVar5.a(null);
                                                tL_updateWalletGaslessInfo = cVar3.f;
                                                if (tL_updateWalletGaslessInfo != null) {
                                                }
                                                str6 = null;
                                                c.P("prepare sending");
                                                TL_wallet.nftItem nftitem6 = nftitem3;
                                                final byte b = 1;
                                                final e45 e45Var = new e45(cVar3, bp1Var, B, s67Var, wallettransaction, str9, bVar2, nextLong, user2, t45Var2);
                                                WalletEngine2 walletEngine2 = cVar3.b;
                                                if (r65Var3 != null) {
                                                }
                                            }
                                            try {
                                                SerializedData serializedData = new SerializedData(starGift.getObjectSize());
                                                starGift.serializeToStream(serializedData);
                                                jSONArray.put(new JSONObject().put("comment", str10).put("gift", Base64.encodeToString(serializedData.toByteArray(), 2)));
                                                serializedData.cleanup();
                                                bVar3 = bVar2;
                                                i2 = i3;
                                                arrayList2 = arrayList;
                                                t45Var3 = t45Var2;
                                            } catch (Exception e2) {
                                                e = e2;
                                                c.n("failed to save top-ups", e);
                                                cVar3.p.add(0, wallettransaction);
                                                if (nftitem3 != null) {
                                                }
                                                bVar2.k();
                                                bVar2.i();
                                                cVar3.a0();
                                                jaa B2 = jaa.B(i);
                                                if (user2 == null) {
                                                }
                                                s67Var = null;
                                                wallettransaction.localMessageId = s67Var == null ? 0 : s67Var.e1();
                                                rfcVar4 = rfcVar3;
                                                if (rfcVar4 != null) {
                                                }
                                                rfcVar5.a(null);
                                                tL_updateWalletGaslessInfo = cVar3.f;
                                                if (tL_updateWalletGaslessInfo != null) {
                                                }
                                                str6 = null;
                                                c.P("prepare sending");
                                                TL_wallet.nftItem nftitem62 = nftitem3;
                                                final byte b2 = 1;
                                                final e45 e45Var2 = new e45(cVar3, bp1Var, B2, s67Var, wallettransaction, str9, bVar2, nextLong, user2, t45Var2);
                                                WalletEngine2 walletEngine22 = cVar3.b;
                                                if (r65Var3 != null) {
                                                }
                                            }
                                        } catch (Exception e3) {
                                            e = e3;
                                            bVar2 = bVar3;
                                            t45Var2 = t45Var3;
                                            c.n("failed to save top-ups", e);
                                            cVar3.p.add(0, wallettransaction);
                                            if (nftitem3 != null) {
                                            }
                                            bVar2.k();
                                            bVar2.i();
                                            cVar3.a0();
                                            jaa B22 = jaa.B(i);
                                            if (user2 == null) {
                                            }
                                            s67Var = null;
                                            wallettransaction.localMessageId = s67Var == null ? 0 : s67Var.e1();
                                            rfcVar4 = rfcVar3;
                                            if (rfcVar4 != null) {
                                            }
                                            rfcVar5.a(null);
                                            tL_updateWalletGaslessInfo = cVar3.f;
                                            if (tL_updateWalletGaslessInfo != null) {
                                            }
                                            str6 = null;
                                            c.P("prepare sending");
                                            TL_wallet.nftItem nftitem622 = nftitem3;
                                            final byte b22 = 1;
                                            final e45 e45Var22 = new e45(cVar3, bp1Var, B22, s67Var, wallettransaction, str9, bVar2, nextLong, user2, t45Var2);
                                            WalletEngine2 walletEngine222 = cVar3.b;
                                            if (r65Var3 != null) {
                                            }
                                        }
                                    }
                                    bVar2 = bVar3;
                                    t45Var2 = t45Var3;
                                    c.B().getSharedPreferences("gram_wallet_topups" + i, 0).edit().putString("list", jSONArray.toString()).apply();
                                } catch (Exception e4) {
                                    e = e4;
                                    nftitem3 = nftitem5;
                                }
                                cVar3.p.add(0, wallettransaction);
                                if (nftitem3 != null) {
                                    q45 A = cVar3.A();
                                    A.c.add(wallettransaction);
                                    A.j();
                                    A.g();
                                }
                                bVar2.k();
                                bVar2.i();
                                cVar3.a0();
                                jaa B222 = jaa.B(i);
                                if (user2 == null && user2.id != aec.h(i).e() && nftitem3 == null) {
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
                                    tL_messageActionGramTransfer.peer_address = str9;
                                    tL_messageActionGramTransfer.transaction_id = "";
                                    tL_messageActionGramTransfer.comment = str11;
                                    tL_messageActionGramTransfer.comment_encrypted = z;
                                    tL_messageActionGramTransfer.comment_encrypted_preparing = z2;
                                    tL_messageService.action = tL_messageActionGramTransfer;
                                    B222.getUserConfig().u(false);
                                    s67 s67Var2 = new s67(B222.currentAccount, tL_messageService, false, true);
                                    s67Var2.X1 = true;
                                    ArrayList arrayList3 = new ArrayList();
                                    arrayList3.add(tL_messageService);
                                    B222.getMessagesStorage().k1(arrayList3, false, true, false, 0, false, 0, 0L);
                                    B222.getMessagesController().A5(0, user2.id, te4.t(s67Var2));
                                    B222.getNotificationCenter().k(3, new Object[0]);
                                    B222.e0(tL_messageService, false);
                                    s67Var = s67Var2;
                                } else {
                                    s67Var = null;
                                }
                                wallettransaction.localMessageId = s67Var == null ? 0 : s67Var.e1();
                                rfcVar4 = rfcVar3;
                                if (rfcVar4 != null) {
                                    rfcVar4.a(wallettransaction);
                                }
                                rfcVar5.a(null);
                                tL_updateWalletGaslessInfo = cVar3.f;
                                if (tL_updateWalletGaslessInfo != null && !TextUtils.isEmpty(tL_updateWalletGaslessInfo.relayer_address)) {
                                    tL_updateWalletGaslessInfo2 = cVar3.f;
                                    if (tL_updateWalletGaslessInfo2.available) {
                                        str6 = tL_updateWalletGaslessInfo2.relayer_address;
                                        c.P("prepare sending");
                                        TL_wallet.nftItem nftitem6222 = nftitem3;
                                        final byte b222 = 1;
                                        final e45 e45Var222 = new e45(cVar3, bp1Var, B222, s67Var, wallettransaction, str9, bVar2, nextLong, user2, t45Var2);
                                        WalletEngine2 walletEngine2222 = cVar3.b;
                                        if (r65Var3 != null) {
                                            if (nftitem6222 == null) {
                                                walletEngine2222.prepareSend(v45Var, str9, j3, str8, bArr3, str6, e45Var222);
                                                return;
                                            } else {
                                                final byte b3 = 2;
                                                walletEngine2222.prepareSendNFT(v45Var, str9, nftitem6222.address, str8, new kfc() { // from class: f45
                                                    @Override // kfc
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b4 = b3;
                                                        e45 e45Var3 = e45Var222;
                                                        TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj4;
                                                        String str12 = (String) obj5;
                                                        switch (b4) {
                                                            case 0:
                                                                e45Var3.a(sendtransfer, null, str12);
                                                                break;
                                                            case 1:
                                                                e45Var3.a(sendtransfer, null, str12);
                                                                break;
                                                            default:
                                                                e45Var3.a(sendtransfer, null, str12);
                                                                break;
                                                        }
                                                    }
                                                });
                                                return;
                                            }
                                        }
                                        r65 r65Var4 = r65Var2;
                                        if (r65Var4 == null) {
                                            walletEngine2222.prepareTonConnectTransfer(v45Var, r65Var3, ow6.n(nextLong, "deposit:"), new kfc() { // from class: f45
                                                @Override // kfc
                                                public final void a(Object obj4, Object obj5) {
                                                    byte b4 = b222;
                                                    e45 e45Var3 = e45Var222;
                                                    TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj4;
                                                    String str12 = (String) obj5;
                                                    switch (b4) {
                                                        case 0:
                                                            e45Var3.a(sendtransfer, null, str12);
                                                            break;
                                                        case 1:
                                                            e45Var3.a(sendtransfer, null, str12);
                                                            break;
                                                        default:
                                                            e45Var3.a(sendtransfer, null, str12);
                                                            break;
                                                    }
                                                }
                                            });
                                            return;
                                        } else {
                                            final byte b4 = 0;
                                            walletEngine2222.prepareTonConnectTransferPair(v45Var, r65Var3, r65Var4, ow6.n(nextLong, "prepared:"), new kfc() { // from class: f45
                                                @Override // kfc
                                                public final void a(Object obj4, Object obj5) {
                                                    byte b42 = b4;
                                                    e45 e45Var3 = e45Var222;
                                                    TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj4;
                                                    String str12 = (String) obj5;
                                                    switch (b42) {
                                                        case 0:
                                                            e45Var3.a(sendtransfer, null, str12);
                                                            break;
                                                        case 1:
                                                            e45Var3.a(sendtransfer, null, str12);
                                                            break;
                                                        default:
                                                            e45Var3.a(sendtransfer, null, str12);
                                                            break;
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                    }
                                }
                                str6 = null;
                                c.P("prepare sending");
                                TL_wallet.nftItem nftitem62222 = nftitem3;
                                final byte b2222 = 1;
                                final e45 e45Var2222 = new e45(cVar3, bp1Var, B222, s67Var, wallettransaction, str9, bVar2, nextLong, user2, t45Var2);
                                WalletEngine2 walletEngine22222 = cVar3.b;
                                if (r65Var3 != null) {
                                }
                            }
                        }
                        nftitem3 = nftitem5;
                        bVar2 = bVar3;
                        t45Var2 = t45Var3;
                        cVar3.p.add(0, wallettransaction);
                        if (nftitem3 != null) {
                        }
                        bVar2.k();
                        bVar2.i();
                        cVar3.a0();
                        jaa B2222 = jaa.B(i);
                        if (user2 == null) {
                        }
                        s67Var = null;
                        wallettransaction.localMessageId = s67Var == null ? 0 : s67Var.e1();
                        rfcVar4 = rfcVar3;
                        if (rfcVar4 != null) {
                        }
                        rfcVar5.a(null);
                        tL_updateWalletGaslessInfo = cVar3.f;
                        if (tL_updateWalletGaslessInfo != null) {
                            tL_updateWalletGaslessInfo2 = cVar3.f;
                            if (tL_updateWalletGaslessInfo2.available) {
                            }
                        }
                        str6 = null;
                        c.P("prepare sending");
                        TL_wallet.nftItem nftitem622222 = nftitem3;
                        final byte b22222 = 1;
                        final e45 e45Var22222 = new e45(cVar3, bp1Var, B2222, s67Var, wallettransaction, str9, bVar2, nextLong, user2, t45Var2);
                        WalletEngine2 walletEngine222222 = cVar3.b;
                        if (r65Var3 != null) {
                        }
                    }
                });
                break;
        }
    }
}
