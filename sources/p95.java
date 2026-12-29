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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class p95 implements Runnable {
    public final /* synthetic */ ubf H;
    public final /* synthetic */ tc5 I;
    public final /* synthetic */ byte a;
    public final /* synthetic */ c b;
    public final /* synthetic */ String c;
    public final /* synthetic */ ubf d;
    public final /* synthetic */ TL_wallet.nftItem e;
    public final /* synthetic */ String f;
    public final /* synthetic */ String h;
    public final /* synthetic */ byte[] n;
    public final /* synthetic */ long r;
    public final /* synthetic */ na5 s;
    public final /* synthetic */ tc5 w;
    public final /* synthetic */ k2d x;
    public final /* synthetic */ String y;

    public /* synthetic */ p95(c cVar, String str, ubf ubfVar, TL_wallet.nftItem nftitem, String str2, String str3, byte[] bArr, long j, na5 na5Var, tc5 tc5Var, k2d k2dVar, String str4, ubf ubfVar2, tc5 tc5Var2, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = str;
        this.d = ubfVar;
        this.e = nftitem;
        this.f = str2;
        this.h = str3;
        this.n = bArr;
        this.r = j;
        this.s = na5Var;
        this.w = tc5Var;
        this.x = k2dVar;
        this.y = str4;
        this.H = ubfVar2;
        this.I = tc5Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                c cVar = this.b;
                String str = this.c;
                ubf ubfVar = this.d;
                p95 p95Var = new p95(cVar, str, ubfVar, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x, this.y, this.H, this.I, (byte) 1);
                if (cVar.Y() && !cVar.X()) {
                    c.V("send " + str + ": asking passcode");
                    e T = LaunchActivity.T();
                    if (T != null) {
                        ai0 ai0Var = new ai0();
                        ai0Var.a = true;
                        boolean[] zArr = {false};
                        ea5 ea5Var = new ea5(zArr, ubfVar);
                        ea5Var.Z = new nj4(zArr, p95Var, (byte) 29);
                        T.showAsSheet(ea5Var, ai0Var);
                        break;
                    } else {
                        ubfVar.a("PASSCODE_FAILED");
                        break;
                    }
                } else {
                    p95Var.run();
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
                final ubf ubfVar2 = this.d;
                final TL_wallet.nftItem nftitem = this.e;
                final String str3 = this.f;
                final String str4 = this.h;
                final byte[] bArr = this.n;
                final long j = this.r;
                final na5 na5Var = this.s;
                final tc5 tc5Var = this.w;
                final k2d k2dVar = this.x;
                final String str5 = this.y;
                final ubf ubfVar3 = this.H;
                final tc5 tc5Var2 = this.I;
                cVar2.H(false, true, true, new nbf() { // from class: s95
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
                    @Override // nbf
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void a(Object obj, Object obj2) {
                        TL_wallet.nftItem nftitem2;
                        b bVar;
                        TL_wallet.nftItem nftitem3;
                        b bVar2;
                        na5 na5Var2;
                        dc7 dc7Var;
                        ubf ubfVar4;
                        q1d q1dVar;
                        String str6;
                        q1d q1dVar2;
                        byte[] bArr2;
                        String textCommentFromBody;
                        int i;
                        String str7;
                        long j2;
                        pa5 pa5Var = (pa5) obj;
                        String str8 = (String) obj2;
                        c cVar3 = c.this;
                        int i2 = cVar3.a;
                        ubf ubfVar5 = ubfVar2;
                        if (str8 != null) {
                            ubfVar5.a(str8);
                            return;
                        }
                        if (pa5Var == null) {
                            ubfVar5.a("NULL_ERROR");
                            return;
                        }
                        if (cVar3.b == null) {
                            ubfVar5.a("NULL_ENGINE");
                            return;
                        }
                        TL_wallet.nftItem nftitem4 = nftitem;
                        if (nftitem4 != null) {
                            if (!c.b(str3, cVar3.A())) {
                                ubfVar5.a("WALLET_CHANGED");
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
                        na5 na5Var3 = na5Var;
                        String str10 = str2;
                        tc5 tc5Var3 = tc5Var;
                        k2d k2dVar2 = k2dVar;
                        if (na5Var3 != null) {
                            if (na5Var3.h != null) {
                                TL_wallet.walletTransactionPeerOnchainGift wallettransactionpeeronchaingift = new TL_wallet.walletTransactionPeerOnchainGift();
                                TL_wallet.WalletOnchainGiftAction walletOnchainGiftAction = na5Var3.h;
                                wallettransactionpeeronchaingift.action = walletOnchainGiftAction;
                                wallettransactionpeeronchaingift.address = w38.a(walletOnchainGiftAction);
                                wallettransaction.peer = wallettransactionpeeronchaingift;
                                wallettransaction.nft = cVar3.i0(na5Var3.i);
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
                                if (na5Var3.k != null) {
                                    TL_wallet.walletTransactionPeerStaking wallettransactionpeerstaking = new TL_wallet.walletTransactionPeerStaking();
                                    wallettransactionpeerstaking.action = na5Var3.k;
                                    wallettransactionpeerstaking.address = str10;
                                    wallettransaction.peer = wallettransactionpeerstaking;
                                    wallettransaction.amount = na5Var3.l;
                                }
                            }
                            TL_wallet.nftItem nftitem5 = nftitem2;
                            b bVar3 = bVar;
                            qp1 qp1Var = new qp1(cVar3, wallettransaction, nftitem5, bVar3, (byte) 23);
                            long nextLong = Utilities.b.nextLong();
                            wallettransaction.random_id = nextLong;
                            if (na5Var3 != null && na5Var3.j && na5Var3.i != null && (bArr2 = na5Var3.c) != null) {
                                textCommentFromBody = WalletEngine2.textCommentFromBody(Base64.encodeToString(bArr2, 2));
                                if (!TextUtils.isEmpty(textCommentFromBody)) {
                                    cVar3.U();
                                    if (!cVar3.T.containsKey(textCommentFromBody)) {
                                        cVar3.S.add(textCommentFromBody);
                                    }
                                    cVar3.T.put(textCommentFromBody, na5Var3.i);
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
                                                na5Var2 = na5Var3;
                                                c.p("failed to save top-ups", e);
                                                cVar3.p.add(0, wallettransaction);
                                                if (nftitem3 != null) {
                                                }
                                                bVar2.l();
                                                bVar2.j();
                                                cVar3.g0();
                                                oha B = oha.B(i2);
                                                if (k2dVar2 == null) {
                                                }
                                                dc7Var = null;
                                                wallettransaction.localMessageId = dc7Var != null ? 0 : dc7Var.j1();
                                                ubfVar4 = ubfVar3;
                                                if (ubfVar4 != null) {
                                                }
                                                ubfVar5.a(null);
                                                q1dVar = cVar3.f;
                                                if (q1dVar != null) {
                                                }
                                                str6 = null;
                                                c.V("prepare sending");
                                                TL_wallet.nftItem nftitem6 = nftitem3;
                                                final byte b = 1;
                                                final v95 v95Var = new v95(cVar3, qp1Var, B, dc7Var, wallettransaction, str10, bVar2, nextLong, k2dVar2, na5Var2);
                                                WalletEngine2 walletEngine2 = cVar3.b;
                                                if (tc5Var3 == null) {
                                                }
                                            }
                                            try {
                                                TL_stars.StarGift starGift = (TL_stars.StarGift) cVar3.T.get(str7);
                                                ArrayList arrayList2 = arrayList;
                                                na5Var2 = na5Var3;
                                                try {
                                                    SerializedData serializedData = new SerializedData(starGift.getObjectSize());
                                                    starGift.serializeToStream(serializedData);
                                                    jSONArray.put(new JSONObject().put("comment", str7).put("gift", Base64.encodeToString(serializedData.toByteArray(), 2)));
                                                    serializedData.cleanup();
                                                    bVar3 = bVar2;
                                                    i3 = i;
                                                    arrayList = arrayList2;
                                                    na5Var3 = na5Var2;
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    c.p("failed to save top-ups", e);
                                                    cVar3.p.add(0, wallettransaction);
                                                    if (nftitem3 != null) {
                                                    }
                                                    bVar2.l();
                                                    bVar2.j();
                                                    cVar3.g0();
                                                    oha B2 = oha.B(i2);
                                                    if (k2dVar2 == null) {
                                                    }
                                                    dc7Var = null;
                                                    wallettransaction.localMessageId = dc7Var != null ? 0 : dc7Var.j1();
                                                    ubfVar4 = ubfVar3;
                                                    if (ubfVar4 != null) {
                                                    }
                                                    ubfVar5.a(null);
                                                    q1dVar = cVar3.f;
                                                    if (q1dVar != null) {
                                                    }
                                                    str6 = null;
                                                    c.V("prepare sending");
                                                    TL_wallet.nftItem nftitem62 = nftitem3;
                                                    final byte b2 = 1;
                                                    final v95 v95Var2 = new v95(cVar3, qp1Var, B2, dc7Var, wallettransaction, str10, bVar2, nextLong, k2dVar2, na5Var2);
                                                    WalletEngine2 walletEngine22 = cVar3.b;
                                                    if (tc5Var3 == null) {
                                                    }
                                                }
                                            } catch (Exception e3) {
                                                e = e3;
                                                na5Var2 = na5Var3;
                                                c.p("failed to save top-ups", e);
                                                cVar3.p.add(0, wallettransaction);
                                                if (nftitem3 != null) {
                                                }
                                                bVar2.l();
                                                bVar2.j();
                                                cVar3.g0();
                                                oha B22 = oha.B(i2);
                                                if (k2dVar2 == null) {
                                                }
                                                dc7Var = null;
                                                wallettransaction.localMessageId = dc7Var != null ? 0 : dc7Var.j1();
                                                ubfVar4 = ubfVar3;
                                                if (ubfVar4 != null) {
                                                }
                                                ubfVar5.a(null);
                                                q1dVar = cVar3.f;
                                                if (q1dVar != null) {
                                                }
                                                str6 = null;
                                                c.V("prepare sending");
                                                TL_wallet.nftItem nftitem622 = nftitem3;
                                                final byte b22 = 1;
                                                final v95 v95Var22 = new v95(cVar3, qp1Var, B22, dc7Var, wallettransaction, str10, bVar2, nextLong, k2dVar2, na5Var2);
                                                WalletEngine2 walletEngine222 = cVar3.b;
                                                if (tc5Var3 == null) {
                                                }
                                            }
                                        }
                                        bVar2 = bVar3;
                                        na5Var2 = na5Var3;
                                        c.E().getSharedPreferences("gram_wallet_topups" + i2, 0).edit().putString("list", jSONArray.toString()).apply();
                                    } catch (Exception e4) {
                                        e = e4;
                                        nftitem3 = nftitem5;
                                    }
                                    cVar3.p.add(0, wallettransaction);
                                    if (nftitem3 != null) {
                                        ka5 D = cVar3.D();
                                        D.c.add(wallettransaction);
                                        D.k();
                                        D.h();
                                    }
                                    bVar2.l();
                                    bVar2.j();
                                    cVar3.g0();
                                    oha B222 = oha.B(i2);
                                    if (k2dVar2 == null && k2dVar2.id != t9f.h(i2).e() && nftitem3 == null) {
                                        String str11 = wallettransaction.comment;
                                        boolean z = wallettransaction.comment_encrypted;
                                        boolean z2 = wallettransaction.comment_encrypted_preparing;
                                        TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                                        int i4 = B222.getUserConfig().i();
                                        tL_messageService.id = i4;
                                        tL_messageService.local_id = i4;
                                        tL_messageService.random_id = nextLong;
                                        tL_messageService.dialog_id = k2dVar2.id;
                                        tL_messageService.out = true;
                                        tL_messageService.unread = true;
                                        llc llcVar = new llc();
                                        tL_messageService.from_id = llcVar;
                                        llcVar.user_id = B222.getUserConfig().e();
                                        tL_messageService.flags |= 256;
                                        llc llcVar2 = new llc();
                                        tL_messageService.peer_id = llcVar2;
                                        llcVar2.user_id = k2dVar2.id;
                                        tL_messageService.date = B222.getConnectionsManager().getCurrentTime();
                                        tL_messageService.send_state = 1;
                                        mfc mfcVar = new mfc();
                                        mfcVar.amount = j3;
                                        mfcVar.peer_address = str10;
                                        mfcVar.transaction_id = "";
                                        mfcVar.comment = str11;
                                        mfcVar.comment_encrypted = z;
                                        mfcVar.comment_encrypted_preparing = z2;
                                        tL_messageService.action = mfcVar;
                                        B222.getUserConfig().u(false);
                                        dc7 dc7Var2 = new dc7(B222.currentAccount, tL_messageService, false, true);
                                        dc7Var2.Y1 = true;
                                        ArrayList arrayList3 = new ArrayList();
                                        arrayList3.add(tL_messageService);
                                        B222.getMessagesStorage().p1(arrayList3, false, true, false, 0, false, 0, 0L);
                                        B222.getMessagesController().E5(0, k2dVar2.id, zt6.t(dc7Var2));
                                        B222.getNotificationCenter().k(3, new Object[0]);
                                        B222.e0(tL_messageService, false);
                                        dc7Var = dc7Var2;
                                    } else {
                                        dc7Var = null;
                                    }
                                    wallettransaction.localMessageId = dc7Var != null ? 0 : dc7Var.j1();
                                    ubfVar4 = ubfVar3;
                                    if (ubfVar4 != null) {
                                        ubfVar4.a(wallettransaction);
                                    }
                                    ubfVar5.a(null);
                                    q1dVar = cVar3.f;
                                    if (q1dVar != null && !TextUtils.isEmpty(q1dVar.relayer_address)) {
                                        q1dVar2 = cVar3.f;
                                        if (q1dVar2.available) {
                                            str6 = q1dVar2.relayer_address;
                                            c.V("prepare sending");
                                            TL_wallet.nftItem nftitem6222 = nftitem3;
                                            final byte b222 = 1;
                                            final v95 v95Var222 = new v95(cVar3, qp1Var, B222, dc7Var, wallettransaction, str10, bVar2, nextLong, k2dVar2, na5Var2);
                                            WalletEngine2 walletEngine2222 = cVar3.b;
                                            if (tc5Var3 == null) {
                                                if (nftitem6222 == null) {
                                                    walletEngine2222.prepareSend(pa5Var, str10, j3, str9, bArr3, str6, v95Var222);
                                                    return;
                                                } else {
                                                    final byte b3 = 2;
                                                    walletEngine2222.prepareSendNFT(pa5Var, str10, nftitem6222.address, str9, new nbf() { // from class: w95
                                                        @Override // nbf
                                                        public final void a(Object obj4, Object obj5) {
                                                            byte b4 = b3;
                                                            v95 v95Var3 = v95Var222;
                                                            bfe bfeVar = (bfe) obj4;
                                                            String str12 = (String) obj5;
                                                            switch (b4) {
                                                                case 0:
                                                                    v95Var3.a(bfeVar, null, str12);
                                                                    break;
                                                                case 1:
                                                                    v95Var3.a(bfeVar, null, str12);
                                                                    break;
                                                                default:
                                                                    v95Var3.a(bfeVar, null, str12);
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                            }
                                            tc5 tc5Var4 = tc5Var2;
                                            if (tc5Var4 == null) {
                                                walletEngine2222.prepareTonConnectTransfer(pa5Var, tc5Var3, zt6.n(nextLong, "deposit:"), new nbf() { // from class: w95
                                                    @Override // nbf
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b4 = b222;
                                                        v95 v95Var3 = v95Var222;
                                                        bfe bfeVar = (bfe) obj4;
                                                        String str12 = (String) obj5;
                                                        switch (b4) {
                                                            case 0:
                                                                v95Var3.a(bfeVar, null, str12);
                                                                break;
                                                            case 1:
                                                                v95Var3.a(bfeVar, null, str12);
                                                                break;
                                                            default:
                                                                v95Var3.a(bfeVar, null, str12);
                                                                break;
                                                        }
                                                    }
                                                });
                                                return;
                                            } else {
                                                final byte b4 = 0;
                                                walletEngine2222.prepareTonConnectTransferPair(pa5Var, tc5Var3, tc5Var4, zt6.n(nextLong, "prepared:"), new nbf() { // from class: w95
                                                    @Override // nbf
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b42 = b4;
                                                        v95 v95Var3 = v95Var222;
                                                        bfe bfeVar = (bfe) obj4;
                                                        String str12 = (String) obj5;
                                                        switch (b42) {
                                                            case 0:
                                                                v95Var3.a(bfeVar, null, str12);
                                                                break;
                                                            case 1:
                                                                v95Var3.a(bfeVar, null, str12);
                                                                break;
                                                            default:
                                                                v95Var3.a(bfeVar, null, str12);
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
                                    final v95 v95Var2222 = new v95(cVar3, qp1Var, B222, dc7Var, wallettransaction, str10, bVar2, nextLong, k2dVar2, na5Var2);
                                    WalletEngine2 walletEngine22222 = cVar3.b;
                                    if (tc5Var3 == null) {
                                    }
                                }
                            }
                            nftitem3 = nftitem5;
                            bVar2 = bVar3;
                            na5Var2 = na5Var3;
                            cVar3.p.add(0, wallettransaction);
                            if (nftitem3 != null) {
                            }
                            bVar2.l();
                            bVar2.j();
                            cVar3.g0();
                            oha B2222 = oha.B(i2);
                            if (k2dVar2 == null) {
                            }
                            dc7Var = null;
                            wallettransaction.localMessageId = dc7Var != null ? 0 : dc7Var.j1();
                            ubfVar4 = ubfVar3;
                            if (ubfVar4 != null) {
                            }
                            ubfVar5.a(null);
                            q1dVar = cVar3.f;
                            if (q1dVar != null) {
                                q1dVar2 = cVar3.f;
                                if (q1dVar2.available) {
                                }
                            }
                            str6 = null;
                            c.V("prepare sending");
                            TL_wallet.nftItem nftitem622222 = nftitem3;
                            final byte b22222 = 1;
                            final v95 v95Var22222 = new v95(cVar3, qp1Var, B2222, dc7Var, wallettransaction, str10, bVar2, nextLong, k2dVar2, na5Var2);
                            WalletEngine2 walletEngine222222 = cVar3.b;
                            if (tc5Var3 == null) {
                            }
                        } else {
                            nftitem2 = nftitem4;
                            bVar = J;
                        }
                        if (tc5Var3 == null || nftitem2 == null) {
                            wallettransaction.peer = c.i(k2dVar2, str10, str5);
                        } else {
                            TL_wallet.walletTransactionPeerTelegramGift wallettransactionpeertelegramgift = new TL_wallet.walletTransactionPeerTelegramGift();
                            wallettransactionpeertelegramgift.own_profile = k2dVar2 != null && k2dVar2.id == t9f.h(i2).e();
                            wallettransaction.peer = wallettransactionpeertelegramgift;
                        }
                        TL_wallet.nftItem nftitem52 = nftitem2;
                        b bVar32 = bVar;
                        qp1 qp1Var2 = new qp1(cVar3, wallettransaction, nftitem52, bVar32, (byte) 23);
                        long nextLong2 = Utilities.b.nextLong();
                        wallettransaction.random_id = nextLong2;
                        if (na5Var3 != null) {
                            textCommentFromBody = WalletEngine2.textCommentFromBody(Base64.encodeToString(bArr2, 2));
                            if (!TextUtils.isEmpty(textCommentFromBody)) {
                            }
                        }
                        nftitem3 = nftitem52;
                        bVar2 = bVar32;
                        na5Var2 = na5Var3;
                        cVar3.p.add(0, wallettransaction);
                        if (nftitem3 != null) {
                        }
                        bVar2.l();
                        bVar2.j();
                        cVar3.g0();
                        oha B22222 = oha.B(i2);
                        if (k2dVar2 == null) {
                        }
                        dc7Var = null;
                        wallettransaction.localMessageId = dc7Var != null ? 0 : dc7Var.j1();
                        ubfVar4 = ubfVar3;
                        if (ubfVar4 != null) {
                        }
                        ubfVar5.a(null);
                        q1dVar = cVar3.f;
                        if (q1dVar != null) {
                        }
                        str6 = null;
                        c.V("prepare sending");
                        TL_wallet.nftItem nftitem6222222 = nftitem3;
                        final byte b222222 = 1;
                        final v95 v95Var222222 = new v95(cVar3, qp1Var2, B22222, dc7Var, wallettransaction, str10, bVar2, nextLong2, k2dVar2, na5Var2);
                        WalletEngine2 walletEngine2222222 = cVar3.b;
                        if (tc5Var3 == null) {
                        }
                    }
                });
                break;
        }
    }
}
