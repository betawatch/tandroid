// default package

import android.content.Context;
import android.graphics.Point;
import android.net.Uri;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_account_updatePasswordSettings;
import org.telegram.tlgen.TLMethod_fragment_assignUsername;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.p;
import org.webrtc.VideoFileRenderer;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pfc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pfc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLObject d2;
        TLObject d22;
        yoc yocVar;
        byte b = 2;
        ArrayList arrayList = null;
        int i = 0;
        int i2 = 0;
        switch (this.a) {
            case 0:
                xw7 xw7Var = (xw7) this.b;
                qfc qfcVar = (qfc) this.c;
                xw7Var.n(qfcVar, xw7.a2);
                xw7Var.n(qfcVar, xw7.b2);
                break;
            case 1:
                qgc qgcVar = (qgc) this.b;
                TLObject tLObject = (TLObject) this.c;
                su9 su9Var = qgcVar.o1;
                qgcVar.h1 = null;
                if (tLObject instanceof TLRPC.TL_messages_translatedRichMessage) {
                    TLRPC.TL_messages_translatedRichMessage tL_messages_translatedRichMessage = (TLRPC.TL_messages_translatedRichMessage) tLObject;
                    if (!tL_messages_translatedRichMessage.result.isEmpty() && tL_messages_translatedRichMessage.result.get(0) != null) {
                        qgcVar.K1 = false;
                        TL_iv.RichMessage richMessage = tL_messages_translatedRichMessage.result.get(0);
                        if (su9Var != null) {
                            su9Var.set(richMessage);
                            qgcVar.D1.D(su9Var);
                            break;
                        }
                    }
                }
                if (qgcVar.K1) {
                    qgcVar.dismiss();
                    xw7.e().k(xw7.X4, 1, wi6.M0(2131743423, null));
                    break;
                } else {
                    m0c.x(null, 2131743423, new j41((FrameLayout) qgcVar.b, qgcVar.H0), null);
                    lgc lgcVar = qgcVar.s1.e;
                    String str = qgcVar.r1;
                    qgcVar.q1 = str;
                    lgcVar.setText(qgc.G0(str, null, null));
                    break;
                }
                break;
            case 2:
                bt1 bt1Var = (bt1) this.b;
                ((o8) this.c).d(true);
                ehc.a(bt1Var.getContext(), bt1Var.d);
                break;
            case 3:
                ((aic) this.c).K(((bt1) this.b).b, false, false);
                break;
            case 4:
                ((TwoStepVerificationActivity) this.b).j0((TLMethod_account_updatePasswordSettings) this.c);
                break;
            case 5:
                ((TwoStepVerificationActivity) this.b).r0((TLRPC.TL_error) this.c);
                break;
            case 6:
                ((TwoStepVerificationActivity) this.b).s0((byte[]) this.c);
                break;
            case 7:
                ((lkc) this.b).n0((String) this.c);
                break;
            case 8:
                lkc lkcVar = (lkc) this.b;
                Runnable runnable = (Runnable) this.c;
                for (ym2 ym2Var : lkcVar.s.f) {
                    ym2Var.E(0.0f);
                }
                runnable.run();
                break;
            case 9:
                UndoView undoView = (UndoView) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i3 = UndoView.j0;
                if (tLObject2 instanceof TLRPC.PaymentReceipt) {
                    undoView.s.presentFragment(new p((TLRPC.PaymentReceipt) tLObject2));
                    break;
                }
                break;
            case 10:
                ((ykc) this.b).E.onClick((jxb) this.c);
                break;
            case 11:
                vmc vmcVar = (vmc) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                wmc wmcVar = vmcVar.g;
                vmcVar.f = -1;
                vmcVar.d = false;
                if (tLObject3 instanceof TL_stars.unlistedStarGifts) {
                    TL_stars.unlistedStarGifts unlistedstargifts = (TL_stars.unlistedStarGifts) tLObject3;
                    pk7.u1(wmcVar.a).m4(unlistedstargifts.users, false);
                    pk7.u1(wmcVar.a).f4(unlistedstargifts.chats, false);
                    ArrayList<TL_stars.StarGift> arrayList2 = unlistedstargifts.gifts;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        TL_stars.StarGift starGift = arrayList2.get(i4);
                        i4++;
                        TL_stars.StarGift starGift2 = starGift;
                        if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                            TL_stars.TL_savedStarGift tL_savedStarGift = new TL_stars.TL_savedStarGift();
                            tL_savedStarGift.gift = starGift2;
                            tL_savedStarGift.name_hidden = true;
                            vmcVar.b.add(tL_savedStarGift);
                        }
                    }
                    String str2 = unlistedstargifts.next_offset;
                    vmcVar.c = str2;
                    vmcVar.e = TextUtils.isEmpty(str2) || unlistedstargifts.gifts.isEmpty();
                } else {
                    vmcVar.e = true;
                }
                wmcVar.S1.O(true);
                bm.h3(new eyb(wmcVar, (byte) 25), 150L);
                break;
            case 12:
                znc zncVar = (znc) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                zncVar.getClass();
                if (tLObject4 != null) {
                    zncVar.q0 = ((TLRPC.TL_defaultHistoryTTL) tLObject4).period / 60;
                    zncVar.getNotificationCenter().k(xw7.A5, new Object[0]);
                    zncVar.r0 = false;
                    zncVar.s0 = System.currentTimeMillis();
                    break;
                }
                break;
            case 13:
                doc docVar = (doc) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                ArrayList arrayList3 = docVar.e;
                ArrayList arrayList4 = docVar.d;
                if (tLObject5 instanceof TLRPC.messages_Chats) {
                    arrayList4.clear();
                    arrayList4.addAll(((TLRPC.messages_Chats) tLObject5).chats);
                }
                pk7.u1(docVar.a).f4(arrayList4, false);
                docVar.c = false;
                docVar.b = true;
                int size2 = arrayList3.size();
                while (i2 < size2) {
                    Object obj = arrayList3.get(i2);
                    i2++;
                    ((Runnable) obj).run();
                }
                arrayList3.clear();
                break;
            case 14:
                toc tocVar = (toc) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                ArrayList arrayList5 = tocVar.a2;
                arrayList5.clear();
                tocVar.m2 = -1;
                if (tLObject6 instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject6;
                    pk7 u1 = pk7.u1(tocVar.a);
                    u1.m4(tL_contacts_found.users, false);
                    u1.f4(tL_contacts_found.chats, false);
                    HashSet hashSet = new HashSet();
                    ArrayList<TLRPC.Peer> arrayList6 = tL_contacts_found.my_results;
                    int size3 = arrayList6.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        TLRPC.Peer peer = arrayList6.get(i5);
                        i5++;
                        long n = qi3.n(peer);
                        if (!hashSet.contains(Long.valueOf(n)) && (d22 = u1.d2(n)) != null) {
                            arrayList5.add(d22);
                            hashSet.add(Long.valueOf(n));
                        }
                    }
                    ArrayList<TLRPC.Peer> arrayList7 = tL_contacts_found.results;
                    int size4 = arrayList7.size();
                    while (i < size4) {
                        TLRPC.Peer peer2 = arrayList7.get(i);
                        i++;
                        long n2 = qi3.n(peer2);
                        if (!hashSet.contains(Long.valueOf(n2)) && (d2 = u1.d2(n2)) != null) {
                            arrayList5.add(d2);
                            hashSet.add(Long.valueOf(n2));
                        }
                    }
                }
                tocVar.c1(true, true);
                break;
            case 15:
                cpc cpcVar = (cpc) this.b;
                cpcVar.a((zoc) this.c);
                if (cpcVar.l && (yocVar = cpcVar.m) != null) {
                    yocVar.run();
                    break;
                }
                break;
            case 16:
                cpc cpcVar2 = (cpc) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                StringBuilder sb = new StringBuilder("@");
                String str3 = cpcVar2.d;
                sb.append(str3);
                String sb2 = sb.toString();
                boolean v = moc.v(tLObject7 instanceof TLRPC.User ? (TLRPC.User) tLObject7 : null);
                if (!cpcVar2.p) {
                    cpcVar2.p = true;
                    int i6 = cpcVar2.b;
                    u85 u85Var = new u85(cpcVar2, v, tLObject7, sb2);
                    TLMethod_fragment_assignUsername tLMethod_fragment_assignUsername = new TLMethod_fragment_assignUsername();
                    tLMethod_fragment_assignUsername.username = str3;
                    tLMethod_fragment_assignUsername.peer = pk7.m1(tLObject7);
                    ConnectionsManager.getInstance(i6).sendRequest(tLMethod_fragment_assignUsername, new v75(u85Var, b), 1024);
                    break;
                }
                break;
            case 17:
                cpc cpcVar3 = (cpc) this.b;
                dpc dpcVar = (dpc) this.c;
                cpcVar3.l = false;
                dpcVar.dismiss();
                break;
            case 18:
                cpc cpcVar4 = (cpc) this.b;
                TL_fragment.TL_assignUsernameResultWallet tL_assignUsernameResultWallet = (TL_fragment.TL_assignUsernameResultWallet) this.c;
                c F = c.F(cpcVar4.b);
                String str4 = "@" + cpcVar4.d;
                long C = F.C();
                long j = tL_assignUsernameResultWallet.amount;
                if (C < j) {
                    cpcVar4.o.t(wi6.a0(null, null, 2131749506, c.t(j, false)), null).j();
                    break;
                } else {
                    h95 h95Var = new h95(tL_assignUsernameResultWallet.nft_address, j, tL_assignUsernameResultWallet.payload, null, 3);
                    F.w0(h95Var, new gr9(cpcVar4, (byte) 29), new dv7((Object) cpcVar4, (Object) h95Var, (Object) str4, (byte) 17), new pfc(cpcVar4, str4, (byte) 19));
                    break;
                }
            case 19:
                cpc cpcVar5 = (cpc) this.b;
                String str5 = (String) this.c;
                pfc pfcVar = cpcVar5.n;
                if (pfcVar != null) {
                    pfcVar.run();
                }
                o40.w(wi6.a0(null, null, 2131750440, str5), epc.k(), R.raw.contact_check, 36);
                break;
            case 20:
                mma mmaVar = (mma) this.b;
                cf6 cf6Var = (cf6) this.c;
                if (mmaVar.a instanceof i2) {
                    cf6Var.cancel(false);
                    break;
                }
                break;
            case 21:
                ((VideoAds) this.b).lambda$showPremium$19((lv8) this.c);
                break;
            case 22:
                ((VideoAds) this.b).lambda$load$0((TLObject) this.c);
                break;
            case 23:
                ((VideoAds) this.b).lambda$show$16((cqc) this.c);
                break;
            case 24:
                uk5.V0((Context) this.b, null, (m83) this.c, null);
                break;
            case 25:
                VideoCapturerDevice.lambda$checkScreenCapturerSize$1((VideoCapturerDevice) this.b, (Point) this.c);
                break;
            case 26:
                ((VideoFileRenderer) this.b).lambda$onFrame$0((VideoFrame) this.c);
                break;
            case 27:
                ((VideoFileRenderer) this.b).lambda$release$2((CountDownLatch) this.c);
                break;
            case 28:
                ctc ctcVar = (ctc) this.b;
                a94 a94Var = (a94) this.c;
                Throwable cause = a94Var.getCause();
                if (!(cause instanceof ju6) || (!cause.toString().contains("av1") && !cause.toString().contains("av01"))) {
                    TextureView textureView = ctcVar.n;
                    if (textureView == null || ((ctcVar.F || !(cause instanceof lu6)) && !(cause instanceof jsb))) {
                        ctcVar.K.onError(ctcVar, a94Var);
                        break;
                    } else {
                        ctcVar.F = true;
                        if (ctcVar.d != null) {
                            ViewGroup viewGroup = (ViewGroup) textureView.getParent();
                            if (viewGroup != null) {
                                int indexOfChild = viewGroup.indexOfChild(ctcVar.n);
                                viewGroup.removeView(ctcVar.n);
                                viewGroup.addView(ctcVar.n, indexOfChild);
                            }
                            xr3 xr3Var = ctcVar.b;
                            if (xr3Var != null) {
                                xr3Var.postRunnable(new hsc(ctcVar, (byte) 3));
                                break;
                            } else {
                                o94 o94Var = ctcVar.d;
                                TextureView textureView2 = ctcVar.n;
                                o94Var.y1();
                                if (textureView2 != null && textureView2 == o94Var.X) {
                                    o94Var.y1();
                                    o94Var.i1();
                                    o94Var.q1(null);
                                    o94Var.f1(0, 0);
                                }
                                ctcVar.d.s1(ctcVar.n);
                                ArrayList arrayList8 = ctcVar.P;
                                if (arrayList8 != null) {
                                    ctcVar.j0(arrayList8, ctcVar.Q);
                                } else {
                                    boolean z = ctcVar.X;
                                    Uri uri = ctcVar.T;
                                    String str6 = ctcVar.V;
                                    if (z) {
                                        ctcVar.k0(uri, str6, ctcVar.U, ctcVar.W);
                                    } else {
                                        ctcVar.i0(uri, str6);
                                    }
                                }
                                ctcVar.g0();
                                break;
                            }
                        }
                    }
                } else {
                    zf4.g(a94Var, true);
                    zf4.d("av1 codec failed, we think this codec is not supported");
                    pk7.e1().edit().putBoolean("unsupport_video/av01", true).commit();
                    HashMap hashMap = ctc.p0;
                    if (hashMap != null) {
                        hashMap.clear();
                    }
                    ArrayList arrayList9 = ctcVar.P;
                    if (arrayList9 != null) {
                        int i7 = 0;
                        while (i7 < arrayList9.size()) {
                            zsc zscVar = (zsc) arrayList9.get(i7);
                            int i8 = 0;
                            while (true) {
                                ArrayList arrayList10 = zscVar.d;
                                if (i8 < arrayList10.size()) {
                                    btc btcVar = (btc) arrayList10.get(i8);
                                    if (!TextUtils.isEmpty(btcVar.m) && !ctc.C0(btcVar.m)) {
                                        arrayList10.remove(i8);
                                        i8--;
                                    }
                                    i8++;
                                } else {
                                    if (arrayList10.isEmpty()) {
                                        arrayList9.remove(i7);
                                        i7--;
                                    }
                                    i7++;
                                }
                            }
                        }
                        arrayList = arrayList9;
                    }
                    ctcVar.P = arrayList;
                    if (arrayList != null) {
                        ctcVar.j0(arrayList, ctcVar.Q);
                        break;
                    }
                }
                break;
            default:
                ((ctc) ((ex9) this.b).f).L.D(true, (float[]) this.c);
                break;
        }
    }
}
