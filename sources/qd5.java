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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qd5 implements Runnable {
    public final /* synthetic */ ege H;
    public final /* synthetic */ tg5 I;
    public final /* synthetic */ byte a;
    public final /* synthetic */ c b;
    public final /* synthetic */ String c;
    public final /* synthetic */ ege d;
    public final /* synthetic */ TL_wallet.nftItem e;
    public final /* synthetic */ String f;
    public final /* synthetic */ String h;
    public final /* synthetic */ byte[] n;
    public final /* synthetic */ long r;
    public final /* synthetic */ oe5 s;
    public final /* synthetic */ tg5 w;
    public final /* synthetic */ TLRPC.User x;
    public final /* synthetic */ String y;

    public /* synthetic */ qd5(c cVar, String str, ege egeVar, TL_wallet.nftItem nftitem, String str2, String str3, byte[] bArr, long j, oe5 oe5Var, tg5 tg5Var, TLRPC.User user, String str4, ege egeVar2, tg5 tg5Var2, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = str;
        this.d = egeVar;
        this.e = nftitem;
        this.f = str2;
        this.h = str3;
        this.n = bArr;
        this.r = j;
        this.s = oe5Var;
        this.w = tg5Var;
        this.x = user;
        this.y = str4;
        this.H = egeVar2;
        this.I = tg5Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                c cVar = this.b;
                String str = this.c;
                ege egeVar = this.d;
                qd5 qd5Var = new qd5(cVar, str, egeVar, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x, this.y, this.H, this.I, (byte) 1);
                if (cVar.Y() && !cVar.X()) {
                    c.V("send " + str + ": asking passcode");
                    e T = LaunchActivity.T();
                    if (T != null) {
                        ti0 ti0Var = new ti0();
                        ti0Var.a = true;
                        boolean[] zArr = {false};
                        fe5 fe5Var = new fe5(zArr, egeVar);
                        fe5Var.Z = new dn4(zArr, qd5Var, (byte) 29);
                        T.showAsSheet(fe5Var, ti0Var);
                        break;
                    } else {
                        egeVar.a("PASSCODE_FAILED");
                        break;
                    }
                } else {
                    qd5Var.run();
                    break;
                }
                break;
            default:
                StringBuilder sb = new StringBuilder("send ");
                final String str2 = this.c;
                sb.append(str2);
                sb.append(": ready, get secret phrase");
                c.V(sb.toString());
                final c cVar2 = this.b;
                final ege egeVar2 = this.d;
                final TL_wallet.nftItem nftitem = this.e;
                final String str3 = this.f;
                final String str4 = this.h;
                final byte[] bArr = this.n;
                final long j = this.r;
                final oe5 oe5Var = this.s;
                final tg5 tg5Var = this.w;
                final TLRPC.User user = this.x;
                final String str5 = this.y;
                final ege egeVar3 = this.H;
                final tg5 tg5Var2 = this.I;
                cVar2.H(false, true, true, new xfe() { // from class: sd5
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
                    @Override // xfe
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void a(Object obj, Object obj2) {
                        TL_wallet.nftItem nftitem2;
                        b bVar;
                        TL_wallet.nftItem nftitem3;
                        b bVar2;
                        oe5 oe5Var2;
                        hh7 hh7Var;
                        ege egeVar4;
                        mec mecVar;
                        String str6;
                        mec mecVar2;
                        byte[] bArr2;
                        String textCommentFromBody;
                        int i;
                        String str7;
                        long j2;
                        qe5 qe5Var = (qe5) obj;
                        String str8 = (String) obj2;
                        c cVar3 = c.this;
                        int i2 = cVar3.a;
                        ege egeVar5 = egeVar2;
                        if (str8 != null) {
                            egeVar5.a(str8);
                            return;
                        }
                        if (qe5Var == null) {
                            egeVar5.a("NULL_ERROR");
                            return;
                        }
                        if (cVar3.b == null) {
                            egeVar5.a("NULL_ENGINE");
                            return;
                        }
                        TL_wallet.nftItem nftitem4 = nftitem;
                        if (nftitem4 != null) {
                            if (!c.b(str3, cVar3.A())) {
                                egeVar5.a("WALLET_CHANGED");
                                return;
                            }
                        }
                        b J = cVar3.J();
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
                        oe5 oe5Var3 = oe5Var;
                        String str10 = str2;
                        tg5 tg5Var3 = tg5Var;
                        TLRPC.User user2 = user;
                        if (oe5Var3 != null) {
                            if (oe5Var3.h != null) {
                                TL_wallet.walletTransactionPeerOnchainGift wallettransactionpeeronchaingift = new TL_wallet.walletTransactionPeerOnchainGift();
                                TL_wallet.WalletOnchainGiftAction walletOnchainGiftAction = oe5Var3.h;
                                wallettransactionpeeronchaingift.action = walletOnchainGiftAction;
                                wallettransactionpeeronchaingift.address = x88.a(walletOnchainGiftAction);
                                wallettransaction.peer = wallettransactionpeeronchaingift;
                                wallettransaction.nft = cVar3.i0(oe5Var3.i);
                                TL_wallet.WalletOnchainGiftAction walletOnchainGiftAction2 = wallettransactionpeeronchaingift.action;
                                if ((walletOnchainGiftAction2 instanceof TL_wallet.walletOnchainGiftActionOfferAccept) || (walletOnchainGiftAction2 instanceof TL_wallet.walletOnchainGiftActionOfferCancel)) {
                                    nftitem2 = nftitem4;
                                    bVar = J;
                                    j2 = 0;
                                } else {
                                    nftitem2 = nftitem4;
                                    bVar = J;
                                    j2 = -Math.abs(j3);
                                }
                                wallettransaction.amount = j2;
                            } else {
                                nftitem2 = nftitem4;
                                bVar = J;
                                if (oe5Var3.k != null) {
                                    TL_wallet.walletTransactionPeerStaking wallettransactionpeerstaking = new TL_wallet.walletTransactionPeerStaking();
                                    wallettransactionpeerstaking.action = oe5Var3.k;
                                    wallettransactionpeerstaking.address = str10;
                                    wallettransaction.peer = wallettransactionpeerstaking;
                                    wallettransaction.amount = oe5Var3.l;
                                }
                            }
                            TL_wallet.nftItem nftitem5 = nftitem2;
                            b bVar3 = bVar;
                            wq1 wq1Var = new wq1(cVar3, wallettransaction, nftitem5, bVar3, (byte) 23);
                            long nextLong = Utilities.b.nextLong();
                            wallettransaction.random_id = nextLong;
                            if (oe5Var3 != null && oe5Var3.j && oe5Var3.i != null && (bArr2 = oe5Var3.c) != null) {
                                textCommentFromBody = WalletEngine2.textCommentFromBody(Base64.encodeToString(bArr2, 2));
                                if (!TextUtils.isEmpty(textCommentFromBody)) {
                                    cVar3.U();
                                    if (!cVar3.T.containsKey(textCommentFromBody)) {
                                        cVar3.S.add(textCommentFromBody);
                                    }
                                    cVar3.T.put(textCommentFromBody, oe5Var3.i);
                                    while (cVar3.S.size() > 50) {
                                        cVar3.T.remove(cVar3.S.remove(0));
                                    }
                                    try {
                                        JSONArray jSONArray = new JSONArray();
                                        ArrayList arrayList = cVar3.S;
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
                                                oe5Var2 = oe5Var3;
                                                c.p("failed to save top-ups", e);
                                                cVar3.p.add(0, wallettransaction);
                                                if (nftitem3 != null) {
                                                }
                                                bVar2.l();
                                                bVar2.j();
                                                cVar3.g0();
                                                xoa B = xoa.B(i2);
                                                if (user2 == null) {
                                                }
                                                hh7Var = null;
                                                wallettransaction.localMessageId = hh7Var != null ? 0 : hh7Var.i1();
                                                egeVar4 = egeVar3;
                                                if (egeVar4 != null) {
                                                }
                                                egeVar5.a(null);
                                                mecVar = cVar3.f;
                                                if (mecVar != null) {
                                                }
                                                str6 = null;
                                                c.V("prepare sending");
                                                TL_wallet.nftItem nftitem6 = nftitem3;
                                                final byte b = 1;
                                                final wd5 wd5Var = new wd5(cVar3, wq1Var, B, hh7Var, wallettransaction, str10, bVar2, nextLong, user2, oe5Var2);
                                                WalletEngine2 walletEngine2 = cVar3.b;
                                                if (tg5Var3 == null) {
                                                }
                                            }
                                            try {
                                                TL_stars.StarGift starGift = (TL_stars.StarGift) cVar3.T.get(str7);
                                                ArrayList arrayList2 = arrayList;
                                                oe5Var2 = oe5Var3;
                                                try {
                                                    SerializedData serializedData = new SerializedData(starGift.getObjectSize());
                                                    starGift.serializeToStream(serializedData);
                                                    jSONArray.put(new JSONObject().put("comment", str7).put("gift", Base64.encodeToString(serializedData.toByteArray(), 2)));
                                                    serializedData.cleanup();
                                                    bVar3 = bVar2;
                                                    i3 = i;
                                                    arrayList = arrayList2;
                                                    oe5Var3 = oe5Var2;
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    c.p("failed to save top-ups", e);
                                                    cVar3.p.add(0, wallettransaction);
                                                    if (nftitem3 != null) {
                                                    }
                                                    bVar2.l();
                                                    bVar2.j();
                                                    cVar3.g0();
                                                    xoa B2 = xoa.B(i2);
                                                    if (user2 == null) {
                                                    }
                                                    hh7Var = null;
                                                    wallettransaction.localMessageId = hh7Var != null ? 0 : hh7Var.i1();
                                                    egeVar4 = egeVar3;
                                                    if (egeVar4 != null) {
                                                    }
                                                    egeVar5.a(null);
                                                    mecVar = cVar3.f;
                                                    if (mecVar != null) {
                                                    }
                                                    str6 = null;
                                                    c.V("prepare sending");
                                                    TL_wallet.nftItem nftitem62 = nftitem3;
                                                    final byte b2 = 1;
                                                    final wd5 wd5Var2 = new wd5(cVar3, wq1Var, B2, hh7Var, wallettransaction, str10, bVar2, nextLong, user2, oe5Var2);
                                                    WalletEngine2 walletEngine22 = cVar3.b;
                                                    if (tg5Var3 == null) {
                                                    }
                                                }
                                            } catch (Exception e3) {
                                                e = e3;
                                                oe5Var2 = oe5Var3;
                                                c.p("failed to save top-ups", e);
                                                cVar3.p.add(0, wallettransaction);
                                                if (nftitem3 != null) {
                                                }
                                                bVar2.l();
                                                bVar2.j();
                                                cVar3.g0();
                                                xoa B22 = xoa.B(i2);
                                                if (user2 == null) {
                                                }
                                                hh7Var = null;
                                                wallettransaction.localMessageId = hh7Var != null ? 0 : hh7Var.i1();
                                                egeVar4 = egeVar3;
                                                if (egeVar4 != null) {
                                                }
                                                egeVar5.a(null);
                                                mecVar = cVar3.f;
                                                if (mecVar != null) {
                                                }
                                                str6 = null;
                                                c.V("prepare sending");
                                                TL_wallet.nftItem nftitem622 = nftitem3;
                                                final byte b22 = 1;
                                                final wd5 wd5Var22 = new wd5(cVar3, wq1Var, B22, hh7Var, wallettransaction, str10, bVar2, nextLong, user2, oe5Var2);
                                                WalletEngine2 walletEngine222 = cVar3.b;
                                                if (tg5Var3 == null) {
                                                }
                                            }
                                        }
                                        bVar2 = bVar3;
                                        oe5Var2 = oe5Var3;
                                        c.E().getSharedPreferences("gram_wallet_topups" + i2, 0).edit().putString("list", jSONArray.toString()).apply();
                                    } catch (Exception e4) {
                                        e = e4;
                                        nftitem3 = nftitem5;
                                    }
                                    cVar3.p.add(0, wallettransaction);
                                    if (nftitem3 != null) {
                                        le5 D = cVar3.D();
                                        D.c.add(wallettransaction);
                                        D.k();
                                        D.h();
                                    }
                                    bVar2.l();
                                    bVar2.j();
                                    cVar3.g0();
                                    xoa B222 = xoa.B(i2);
                                    if (user2 == null && user2.id != aee.h(i2).e() && nftitem3 == null) {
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
                                        hh7 hh7Var2 = new hh7(B222.currentAccount, tL_messageService, false, true);
                                        hh7Var2.Y1 = true;
                                        ArrayList arrayList3 = new ArrayList();
                                        arrayList3.add(tL_messageService);
                                        B222.getMessagesStorage().o1(arrayList3, false, true, false, 0, false, 0, 0L);
                                        B222.getMessagesController().G5(0, user2.id, cz6.s(hh7Var2));
                                        B222.getNotificationCenter().k(3, new Object[0]);
                                        B222.e0(tL_messageService, false);
                                        hh7Var = hh7Var2;
                                    } else {
                                        hh7Var = null;
                                    }
                                    wallettransaction.localMessageId = hh7Var != null ? 0 : hh7Var.i1();
                                    egeVar4 = egeVar3;
                                    if (egeVar4 != null) {
                                        egeVar4.a(wallettransaction);
                                    }
                                    egeVar5.a(null);
                                    mecVar = cVar3.f;
                                    if (mecVar != null && !TextUtils.isEmpty(mecVar.relayer_address)) {
                                        mecVar2 = cVar3.f;
                                        if (mecVar2.available) {
                                            str6 = mecVar2.relayer_address;
                                            c.V("prepare sending");
                                            TL_wallet.nftItem nftitem6222 = nftitem3;
                                            final byte b222 = 1;
                                            final wd5 wd5Var222 = new wd5(cVar3, wq1Var, B222, hh7Var, wallettransaction, str10, bVar2, nextLong, user2, oe5Var2);
                                            WalletEngine2 walletEngine2222 = cVar3.b;
                                            if (tg5Var3 == null) {
                                                if (nftitem6222 == null) {
                                                    walletEngine2222.prepareSend(qe5Var, str10, j3, str9, bArr3, str6, wd5Var222);
                                                    return;
                                                } else {
                                                    final byte b3 = 2;
                                                    walletEngine2222.prepareSendNFT(qe5Var, str10, nftitem6222.address, str9, new xfe() { // from class: xd5
                                                        @Override // xfe
                                                        public final void a(Object obj4, Object obj5) {
                                                            byte b4 = b3;
                                                            wd5 wd5Var3 = wd5Var222;
                                                            bjd bjdVar = (bjd) obj4;
                                                            String str12 = (String) obj5;
                                                            switch (b4) {
                                                                case 0:
                                                                    wd5Var3.a(bjdVar, null, str12);
                                                                    break;
                                                                case 1:
                                                                    wd5Var3.a(bjdVar, null, str12);
                                                                    break;
                                                                default:
                                                                    wd5Var3.a(bjdVar, null, str12);
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                            }
                                            tg5 tg5Var4 = tg5Var2;
                                            if (tg5Var4 == null) {
                                                walletEngine2222.prepareTonConnectTransfer(qe5Var, tg5Var3, cz6.m(nextLong, "deposit:"), new xfe() { // from class: xd5
                                                    @Override // xfe
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b4 = b222;
                                                        wd5 wd5Var3 = wd5Var222;
                                                        bjd bjdVar = (bjd) obj4;
                                                        String str12 = (String) obj5;
                                                        switch (b4) {
                                                            case 0:
                                                                wd5Var3.a(bjdVar, null, str12);
                                                                break;
                                                            case 1:
                                                                wd5Var3.a(bjdVar, null, str12);
                                                                break;
                                                            default:
                                                                wd5Var3.a(bjdVar, null, str12);
                                                                break;
                                                        }
                                                    }
                                                });
                                                return;
                                            } else {
                                                final byte b4 = 0;
                                                walletEngine2222.prepareTonConnectTransferPair(qe5Var, tg5Var3, tg5Var4, cz6.m(nextLong, "prepared:"), new xfe() { // from class: xd5
                                                    @Override // xfe
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b42 = b4;
                                                        wd5 wd5Var3 = wd5Var222;
                                                        bjd bjdVar = (bjd) obj4;
                                                        String str12 = (String) obj5;
                                                        switch (b42) {
                                                            case 0:
                                                                wd5Var3.a(bjdVar, null, str12);
                                                                break;
                                                            case 1:
                                                                wd5Var3.a(bjdVar, null, str12);
                                                                break;
                                                            default:
                                                                wd5Var3.a(bjdVar, null, str12);
                                                                break;
                                                        }
                                                    }
                                                });
                                                return;
                                            }
                                        }
                                    }
                                    str6 = null;
                                    c.V("prepare sending");
                                    TL_wallet.nftItem nftitem62222 = nftitem3;
                                    final byte b2222 = 1;
                                    final wd5 wd5Var2222 = new wd5(cVar3, wq1Var, B222, hh7Var, wallettransaction, str10, bVar2, nextLong, user2, oe5Var2);
                                    WalletEngine2 walletEngine22222 = cVar3.b;
                                    if (tg5Var3 == null) {
                                    }
                                }
                            }
                            nftitem3 = nftitem5;
                            bVar2 = bVar3;
                            oe5Var2 = oe5Var3;
                            cVar3.p.add(0, wallettransaction);
                            if (nftitem3 != null) {
                            }
                            bVar2.l();
                            bVar2.j();
                            cVar3.g0();
                            xoa B2222 = xoa.B(i2);
                            if (user2 == null) {
                            }
                            hh7Var = null;
                            wallettransaction.localMessageId = hh7Var != null ? 0 : hh7Var.i1();
                            egeVar4 = egeVar3;
                            if (egeVar4 != null) {
                            }
                            egeVar5.a(null);
                            mecVar = cVar3.f;
                            if (mecVar != null) {
                                mecVar2 = cVar3.f;
                                if (mecVar2.available) {
                                }
                            }
                            str6 = null;
                            c.V("prepare sending");
                            TL_wallet.nftItem nftitem622222 = nftitem3;
                            final byte b22222 = 1;
                            final wd5 wd5Var22222 = new wd5(cVar3, wq1Var, B2222, hh7Var, wallettransaction, str10, bVar2, nextLong, user2, oe5Var2);
                            WalletEngine2 walletEngine222222 = cVar3.b;
                            if (tg5Var3 == null) {
                            }
                        } else {
                            nftitem2 = nftitem4;
                            bVar = J;
                        }
                        if (tg5Var3 == null || nftitem2 == null) {
                            wallettransaction.peer = c.i(user2, str10, str5);
                        } else {
                            TL_wallet.walletTransactionPeerTelegramGift wallettransactionpeertelegramgift = new TL_wallet.walletTransactionPeerTelegramGift();
                            wallettransactionpeertelegramgift.own_profile = user2 != null && user2.id == aee.h(i2).e();
                            wallettransaction.peer = wallettransactionpeertelegramgift;
                        }
                        TL_wallet.nftItem nftitem52 = nftitem2;
                        b bVar32 = bVar;
                        wq1 wq1Var2 = new wq1(cVar3, wallettransaction, nftitem52, bVar32, (byte) 23);
                        long nextLong2 = Utilities.b.nextLong();
                        wallettransaction.random_id = nextLong2;
                        if (oe5Var3 != null) {
                            textCommentFromBody = WalletEngine2.textCommentFromBody(Base64.encodeToString(bArr2, 2));
                            if (!TextUtils.isEmpty(textCommentFromBody)) {
                            }
                        }
                        nftitem3 = nftitem52;
                        bVar2 = bVar32;
                        oe5Var2 = oe5Var3;
                        cVar3.p.add(0, wallettransaction);
                        if (nftitem3 != null) {
                        }
                        bVar2.l();
                        bVar2.j();
                        cVar3.g0();
                        xoa B22222 = xoa.B(i2);
                        if (user2 == null) {
                        }
                        hh7Var = null;
                        wallettransaction.localMessageId = hh7Var != null ? 0 : hh7Var.i1();
                        egeVar4 = egeVar3;
                        if (egeVar4 != null) {
                        }
                        egeVar5.a(null);
                        mecVar = cVar3.f;
                        if (mecVar != null) {
                        }
                        str6 = null;
                        c.V("prepare sending");
                        TL_wallet.nftItem nftitem6222222 = nftitem3;
                        final byte b222222 = 1;
                        final wd5 wd5Var222222 = new wd5(cVar3, wq1Var2, B22222, hh7Var, wallettransaction, str10, bVar2, nextLong2, user2, oe5Var2);
                        WalletEngine2 walletEngine2222222 = cVar3.b;
                        if (tg5Var3 == null) {
                        }
                    }
                });
                break;
        }
    }
}
