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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class o95 implements Runnable {
    public final /* synthetic */ d8f H;
    public final /* synthetic */ rc5 I;
    public final /* synthetic */ byte a;
    public final /* synthetic */ c b;
    public final /* synthetic */ String c;
    public final /* synthetic */ d8f d;
    public final /* synthetic */ TL_wallet.nftItem e;
    public final /* synthetic */ String f;
    public final /* synthetic */ String h;
    public final /* synthetic */ byte[] n;
    public final /* synthetic */ long r;
    public final /* synthetic */ ma5 s;
    public final /* synthetic */ rc5 w;
    public final /* synthetic */ qzc x;
    public final /* synthetic */ String y;

    public /* synthetic */ o95(c cVar, String str, d8f d8fVar, TL_wallet.nftItem nftitem, String str2, String str3, byte[] bArr, long j, ma5 ma5Var, rc5 rc5Var, qzc qzcVar, String str4, d8f d8fVar2, rc5 rc5Var2, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = str;
        this.d = d8fVar;
        this.e = nftitem;
        this.f = str2;
        this.h = str3;
        this.n = bArr;
        this.r = j;
        this.s = ma5Var;
        this.w = rc5Var;
        this.x = qzcVar;
        this.y = str4;
        this.H = d8fVar2;
        this.I = rc5Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                c cVar = this.b;
                String str = this.c;
                d8f d8fVar = this.d;
                o95 o95Var = new o95(cVar, str, d8fVar, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x, this.y, this.H, this.I, (byte) 1);
                if (cVar.Y() && !cVar.X()) {
                    c.V("send " + str + ": asking passcode");
                    e T = LaunchActivity.T();
                    if (T != null) {
                        ai0 ai0Var = new ai0();
                        ai0Var.a = true;
                        boolean[] zArr = {false};
                        da5 da5Var = new da5(zArr, d8fVar);
                        da5Var.Z = new mj4(zArr, o95Var, (byte) 29);
                        T.showAsSheet(da5Var, ai0Var);
                        break;
                    } else {
                        d8fVar.a("PASSCODE_FAILED");
                        break;
                    }
                } else {
                    o95Var.run();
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
                final d8f d8fVar2 = this.d;
                final TL_wallet.nftItem nftitem = this.e;
                final String str3 = this.f;
                final String str4 = this.h;
                final byte[] bArr = this.n;
                final long j = this.r;
                final ma5 ma5Var = this.s;
                final rc5 rc5Var = this.w;
                final qzc qzcVar = this.x;
                final String str5 = this.y;
                final d8f d8fVar3 = this.H;
                final rc5 rc5Var2 = this.I;
                cVar2.H(false, true, true, new w7f() { // from class: r95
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
                    @Override // w7f
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void a(Object obj, Object obj2) {
                        TL_wallet.nftItem nftitem2;
                        b bVar;
                        TL_wallet.nftItem nftitem3;
                        b bVar2;
                        ma5 ma5Var2;
                        xa7 xa7Var;
                        d8f d8fVar4;
                        wyc wycVar;
                        String str6;
                        wyc wycVar2;
                        byte[] bArr2;
                        String textCommentFromBody;
                        int i;
                        String str7;
                        long j2;
                        oa5 oa5Var = (oa5) obj;
                        String str8 = (String) obj2;
                        c cVar3 = c.this;
                        int i2 = cVar3.a;
                        d8f d8fVar5 = d8fVar2;
                        if (str8 != null) {
                            d8fVar5.a(str8);
                            return;
                        }
                        if (oa5Var == null) {
                            d8fVar5.a("NULL_ERROR");
                            return;
                        }
                        if (cVar3.b == null) {
                            d8fVar5.a("NULL_ENGINE");
                            return;
                        }
                        TL_wallet.nftItem nftitem4 = nftitem;
                        if (nftitem4 != null) {
                            if (!c.b(str3, cVar3.A())) {
                                d8fVar5.a("WALLET_CHANGED");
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
                        ma5 ma5Var3 = ma5Var;
                        String str10 = str2;
                        rc5 rc5Var3 = rc5Var;
                        qzc qzcVar2 = qzcVar;
                        if (ma5Var3 != null) {
                            if (ma5Var3.h != null) {
                                TL_wallet.walletTransactionPeerOnchainGift wallettransactionpeeronchaingift = new TL_wallet.walletTransactionPeerOnchainGift();
                                TL_wallet.WalletOnchainGiftAction walletOnchainGiftAction = ma5Var3.h;
                                wallettransactionpeeronchaingift.action = walletOnchainGiftAction;
                                wallettransactionpeeronchaingift.address = e28.a(walletOnchainGiftAction);
                                wallettransaction.peer = wallettransactionpeeronchaingift;
                                wallettransaction.nft = cVar3.i0(ma5Var3.i);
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
                                if (ma5Var3.k != null) {
                                    TL_wallet.walletTransactionPeerStaking wallettransactionpeerstaking = new TL_wallet.walletTransactionPeerStaking();
                                    wallettransactionpeerstaking.action = ma5Var3.k;
                                    wallettransactionpeerstaking.address = str10;
                                    wallettransaction.peer = wallettransactionpeerstaking;
                                    wallettransaction.amount = ma5Var3.l;
                                }
                            }
                            TL_wallet.nftItem nftitem5 = nftitem2;
                            b bVar3 = bVar;
                            mp1 mp1Var = new mp1(cVar3, wallettransaction, nftitem5, bVar3, (byte) 23);
                            long nextLong = Utilities.b.nextLong();
                            wallettransaction.random_id = nextLong;
                            if (ma5Var3 != null && ma5Var3.j && ma5Var3.i != null && (bArr2 = ma5Var3.c) != null) {
                                textCommentFromBody = WalletEngine2.textCommentFromBody(Base64.encodeToString(bArr2, 2));
                                if (!TextUtils.isEmpty(textCommentFromBody)) {
                                    cVar3.U();
                                    if (!cVar3.T.containsKey(textCommentFromBody)) {
                                        cVar3.S.add(textCommentFromBody);
                                    }
                                    cVar3.T.put(textCommentFromBody, ma5Var3.i);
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
                                                ma5Var2 = ma5Var3;
                                                c.p("failed to save top-ups", e);
                                                cVar3.p.add(0, wallettransaction);
                                                if (nftitem3 != null) {
                                                }
                                                bVar2.l();
                                                bVar2.j();
                                                cVar3.g0();
                                                vfa B = vfa.B(i2);
                                                if (qzcVar2 == null) {
                                                }
                                                xa7Var = null;
                                                wallettransaction.localMessageId = xa7Var != null ? 0 : xa7Var.j1();
                                                d8fVar4 = d8fVar3;
                                                if (d8fVar4 != null) {
                                                }
                                                d8fVar5.a(null);
                                                wycVar = cVar3.f;
                                                if (wycVar != null) {
                                                }
                                                str6 = null;
                                                c.V("prepare sending");
                                                TL_wallet.nftItem nftitem6 = nftitem3;
                                                final byte b = 1;
                                                final u95 u95Var = new u95(cVar3, mp1Var, B, xa7Var, wallettransaction, str10, bVar2, nextLong, qzcVar2, ma5Var2);
                                                WalletEngine2 walletEngine2 = cVar3.b;
                                                if (rc5Var3 == null) {
                                                }
                                            }
                                            try {
                                                TL_stars.StarGift starGift = (TL_stars.StarGift) cVar3.T.get(str7);
                                                ArrayList arrayList2 = arrayList;
                                                ma5Var2 = ma5Var3;
                                                try {
                                                    SerializedData serializedData = new SerializedData(starGift.getObjectSize());
                                                    starGift.serializeToStream(serializedData);
                                                    jSONArray.put(new JSONObject().put("comment", str7).put("gift", Base64.encodeToString(serializedData.toByteArray(), 2)));
                                                    serializedData.cleanup();
                                                    bVar3 = bVar2;
                                                    i3 = i;
                                                    arrayList = arrayList2;
                                                    ma5Var3 = ma5Var2;
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    c.p("failed to save top-ups", e);
                                                    cVar3.p.add(0, wallettransaction);
                                                    if (nftitem3 != null) {
                                                    }
                                                    bVar2.l();
                                                    bVar2.j();
                                                    cVar3.g0();
                                                    vfa B2 = vfa.B(i2);
                                                    if (qzcVar2 == null) {
                                                    }
                                                    xa7Var = null;
                                                    wallettransaction.localMessageId = xa7Var != null ? 0 : xa7Var.j1();
                                                    d8fVar4 = d8fVar3;
                                                    if (d8fVar4 != null) {
                                                    }
                                                    d8fVar5.a(null);
                                                    wycVar = cVar3.f;
                                                    if (wycVar != null) {
                                                    }
                                                    str6 = null;
                                                    c.V("prepare sending");
                                                    TL_wallet.nftItem nftitem62 = nftitem3;
                                                    final byte b2 = 1;
                                                    final u95 u95Var2 = new u95(cVar3, mp1Var, B2, xa7Var, wallettransaction, str10, bVar2, nextLong, qzcVar2, ma5Var2);
                                                    WalletEngine2 walletEngine22 = cVar3.b;
                                                    if (rc5Var3 == null) {
                                                    }
                                                }
                                            } catch (Exception e3) {
                                                e = e3;
                                                ma5Var2 = ma5Var3;
                                                c.p("failed to save top-ups", e);
                                                cVar3.p.add(0, wallettransaction);
                                                if (nftitem3 != null) {
                                                }
                                                bVar2.l();
                                                bVar2.j();
                                                cVar3.g0();
                                                vfa B22 = vfa.B(i2);
                                                if (qzcVar2 == null) {
                                                }
                                                xa7Var = null;
                                                wallettransaction.localMessageId = xa7Var != null ? 0 : xa7Var.j1();
                                                d8fVar4 = d8fVar3;
                                                if (d8fVar4 != null) {
                                                }
                                                d8fVar5.a(null);
                                                wycVar = cVar3.f;
                                                if (wycVar != null) {
                                                }
                                                str6 = null;
                                                c.V("prepare sending");
                                                TL_wallet.nftItem nftitem622 = nftitem3;
                                                final byte b22 = 1;
                                                final u95 u95Var22 = new u95(cVar3, mp1Var, B22, xa7Var, wallettransaction, str10, bVar2, nextLong, qzcVar2, ma5Var2);
                                                WalletEngine2 walletEngine222 = cVar3.b;
                                                if (rc5Var3 == null) {
                                                }
                                            }
                                        }
                                        bVar2 = bVar3;
                                        ma5Var2 = ma5Var3;
                                        c.E().getSharedPreferences("gram_wallet_topups" + i2, 0).edit().putString("list", jSONArray.toString()).apply();
                                    } catch (Exception e4) {
                                        e = e4;
                                        nftitem3 = nftitem5;
                                    }
                                    cVar3.p.add(0, wallettransaction);
                                    if (nftitem3 != null) {
                                        ja5 D = cVar3.D();
                                        D.c.add(wallettransaction);
                                        D.k();
                                        D.h();
                                    }
                                    bVar2.l();
                                    bVar2.j();
                                    cVar3.g0();
                                    vfa B222 = vfa.B(i2);
                                    if (qzcVar2 == null && qzcVar2.id != b6f.h(i2).e() && nftitem3 == null) {
                                        String str11 = wallettransaction.comment;
                                        boolean z = wallettransaction.comment_encrypted;
                                        boolean z2 = wallettransaction.comment_encrypted_preparing;
                                        TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                                        int i4 = B222.getUserConfig().i();
                                        tL_messageService.id = i4;
                                        tL_messageService.local_id = i4;
                                        tL_messageService.random_id = nextLong;
                                        tL_messageService.dialog_id = qzcVar2.id;
                                        tL_messageService.out = true;
                                        tL_messageService.unread = true;
                                        tic ticVar = new tic();
                                        tL_messageService.from_id = ticVar;
                                        ticVar.user_id = B222.getUserConfig().e();
                                        tL_messageService.flags |= 256;
                                        tic ticVar2 = new tic();
                                        tL_messageService.peer_id = ticVar2;
                                        ticVar2.user_id = qzcVar2.id;
                                        tL_messageService.date = B222.getConnectionsManager().getCurrentTime();
                                        tL_messageService.send_state = 1;
                                        ucc uccVar = new ucc();
                                        uccVar.amount = j3;
                                        uccVar.peer_address = str10;
                                        uccVar.transaction_id = "";
                                        uccVar.comment = str11;
                                        uccVar.comment_encrypted = z;
                                        uccVar.comment_encrypted_preparing = z2;
                                        tL_messageService.action = uccVar;
                                        B222.getUserConfig().u(false);
                                        xa7 xa7Var2 = new xa7(B222.currentAccount, tL_messageService, false, true);
                                        xa7Var2.Y1 = true;
                                        ArrayList arrayList3 = new ArrayList();
                                        arrayList3.add(tL_messageService);
                                        B222.getMessagesStorage().o1(arrayList3, false, true, false, 0, false, 0, 0L);
                                        B222.getMessagesController().G5(0, qzcVar2.id, ss6.t(xa7Var2));
                                        B222.getNotificationCenter().k(3, new Object[0]);
                                        B222.e0(tL_messageService, false);
                                        xa7Var = xa7Var2;
                                    } else {
                                        xa7Var = null;
                                    }
                                    wallettransaction.localMessageId = xa7Var != null ? 0 : xa7Var.j1();
                                    d8fVar4 = d8fVar3;
                                    if (d8fVar4 != null) {
                                        d8fVar4.a(wallettransaction);
                                    }
                                    d8fVar5.a(null);
                                    wycVar = cVar3.f;
                                    if (wycVar != null && !TextUtils.isEmpty(wycVar.relayer_address)) {
                                        wycVar2 = cVar3.f;
                                        if (wycVar2.available) {
                                            str6 = wycVar2.relayer_address;
                                            c.V("prepare sending");
                                            TL_wallet.nftItem nftitem6222 = nftitem3;
                                            final byte b222 = 1;
                                            final u95 u95Var222 = new u95(cVar3, mp1Var, B222, xa7Var, wallettransaction, str10, bVar2, nextLong, qzcVar2, ma5Var2);
                                            WalletEngine2 walletEngine2222 = cVar3.b;
                                            if (rc5Var3 == null) {
                                                if (nftitem6222 == null) {
                                                    walletEngine2222.prepareSend(oa5Var, str10, j3, str9, bArr3, str6, u95Var222);
                                                    return;
                                                } else {
                                                    final byte b3 = 2;
                                                    walletEngine2222.prepareSendNFT(oa5Var, str10, nftitem6222.address, str9, new w7f() { // from class: v95
                                                        @Override // w7f
                                                        public final void a(Object obj4, Object obj5) {
                                                            byte b4 = b3;
                                                            u95 u95Var3 = u95Var222;
                                                            fce fceVar = (fce) obj4;
                                                            String str12 = (String) obj5;
                                                            switch (b4) {
                                                                case 0:
                                                                    u95Var3.a(fceVar, null, str12);
                                                                    break;
                                                                case 1:
                                                                    u95Var3.a(fceVar, null, str12);
                                                                    break;
                                                                default:
                                                                    u95Var3.a(fceVar, null, str12);
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                            }
                                            rc5 rc5Var4 = rc5Var2;
                                            if (rc5Var4 == null) {
                                                walletEngine2222.prepareTonConnectTransfer(oa5Var, rc5Var3, ss6.n(nextLong, "deposit:"), new w7f() { // from class: v95
                                                    @Override // w7f
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b4 = b222;
                                                        u95 u95Var3 = u95Var222;
                                                        fce fceVar = (fce) obj4;
                                                        String str12 = (String) obj5;
                                                        switch (b4) {
                                                            case 0:
                                                                u95Var3.a(fceVar, null, str12);
                                                                break;
                                                            case 1:
                                                                u95Var3.a(fceVar, null, str12);
                                                                break;
                                                            default:
                                                                u95Var3.a(fceVar, null, str12);
                                                                break;
                                                        }
                                                    }
                                                });
                                                return;
                                            } else {
                                                final byte b4 = 0;
                                                walletEngine2222.prepareTonConnectTransferPair(oa5Var, rc5Var3, rc5Var4, ss6.n(nextLong, "prepared:"), new w7f() { // from class: v95
                                                    @Override // w7f
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b42 = b4;
                                                        u95 u95Var3 = u95Var222;
                                                        fce fceVar = (fce) obj4;
                                                        String str12 = (String) obj5;
                                                        switch (b42) {
                                                            case 0:
                                                                u95Var3.a(fceVar, null, str12);
                                                                break;
                                                            case 1:
                                                                u95Var3.a(fceVar, null, str12);
                                                                break;
                                                            default:
                                                                u95Var3.a(fceVar, null, str12);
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
                                    final u95 u95Var2222 = new u95(cVar3, mp1Var, B222, xa7Var, wallettransaction, str10, bVar2, nextLong, qzcVar2, ma5Var2);
                                    WalletEngine2 walletEngine22222 = cVar3.b;
                                    if (rc5Var3 == null) {
                                    }
                                }
                            }
                            nftitem3 = nftitem5;
                            bVar2 = bVar3;
                            ma5Var2 = ma5Var3;
                            cVar3.p.add(0, wallettransaction);
                            if (nftitem3 != null) {
                            }
                            bVar2.l();
                            bVar2.j();
                            cVar3.g0();
                            vfa B2222 = vfa.B(i2);
                            if (qzcVar2 == null) {
                            }
                            xa7Var = null;
                            wallettransaction.localMessageId = xa7Var != null ? 0 : xa7Var.j1();
                            d8fVar4 = d8fVar3;
                            if (d8fVar4 != null) {
                            }
                            d8fVar5.a(null);
                            wycVar = cVar3.f;
                            if (wycVar != null) {
                                wycVar2 = cVar3.f;
                                if (wycVar2.available) {
                                }
                            }
                            str6 = null;
                            c.V("prepare sending");
                            TL_wallet.nftItem nftitem622222 = nftitem3;
                            final byte b22222 = 1;
                            final u95 u95Var22222 = new u95(cVar3, mp1Var, B2222, xa7Var, wallettransaction, str10, bVar2, nextLong, qzcVar2, ma5Var2);
                            WalletEngine2 walletEngine222222 = cVar3.b;
                            if (rc5Var3 == null) {
                            }
                        } else {
                            nftitem2 = nftitem4;
                            bVar = J;
                        }
                        if (rc5Var3 == null || nftitem2 == null) {
                            wallettransaction.peer = c.i(qzcVar2, str10, str5);
                        } else {
                            TL_wallet.walletTransactionPeerTelegramGift wallettransactionpeertelegramgift = new TL_wallet.walletTransactionPeerTelegramGift();
                            wallettransactionpeertelegramgift.own_profile = qzcVar2 != null && qzcVar2.id == b6f.h(i2).e();
                            wallettransaction.peer = wallettransactionpeertelegramgift;
                        }
                        TL_wallet.nftItem nftitem52 = nftitem2;
                        b bVar32 = bVar;
                        mp1 mp1Var2 = new mp1(cVar3, wallettransaction, nftitem52, bVar32, (byte) 23);
                        long nextLong2 = Utilities.b.nextLong();
                        wallettransaction.random_id = nextLong2;
                        if (ma5Var3 != null) {
                            textCommentFromBody = WalletEngine2.textCommentFromBody(Base64.encodeToString(bArr2, 2));
                            if (!TextUtils.isEmpty(textCommentFromBody)) {
                            }
                        }
                        nftitem3 = nftitem52;
                        bVar2 = bVar32;
                        ma5Var2 = ma5Var3;
                        cVar3.p.add(0, wallettransaction);
                        if (nftitem3 != null) {
                        }
                        bVar2.l();
                        bVar2.j();
                        cVar3.g0();
                        vfa B22222 = vfa.B(i2);
                        if (qzcVar2 == null) {
                        }
                        xa7Var = null;
                        wallettransaction.localMessageId = xa7Var != null ? 0 : xa7Var.j1();
                        d8fVar4 = d8fVar3;
                        if (d8fVar4 != null) {
                        }
                        d8fVar5.a(null);
                        wycVar = cVar3.f;
                        if (wycVar != null) {
                        }
                        str6 = null;
                        c.V("prepare sending");
                        TL_wallet.nftItem nftitem6222222 = nftitem3;
                        final byte b222222 = 1;
                        final u95 u95Var222222 = new u95(cVar3, mp1Var2, B22222, xa7Var, wallettransaction, str10, bVar2, nextLong2, qzcVar2, ma5Var2);
                        WalletEngine2 walletEngine2222222 = cVar3.b;
                        if (rc5Var3 == null) {
                        }
                    }
                });
                break;
        }
    }
}
