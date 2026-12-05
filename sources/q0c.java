// default package

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;
import org.webrtc.VideoFileRenderer;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q0c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ q0c(x8c x8cVar, ArrayList arrayList, sc scVar) {
        this.a = (byte) 5;
        this.b = x8cVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLObject b2;
        TLObject b22;
        int i = 0;
        switch (this.a) {
            case 0:
                y0c y0cVar = (y0c) this.b;
                pl.g(e97.h0(((TLRPC.TodoItem) this.c).title, false));
                y0cVar.b(true);
                break;
            case 1:
                e6c e6cVar = (e6c) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                HashSet hashSet = new HashSet();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    zj7 zj7Var = (zj7) arrayList.get(i2);
                    long j = -zj7Var.a;
                    lm6 lm6Var = (lm6) e6cVar.b.f(j);
                    if (lm6Var != null) {
                        lm6Var.l(zj7Var.b);
                    }
                    ArrayList arrayList2 = (ArrayList) e6cVar.a.f(j);
                    if (arrayList2 != null) {
                        int i3 = 0;
                        while (true) {
                            if (i3 >= arrayList2.size()) {
                                break;
                            }
                            if ((e6cVar.getMessagesController().B2(zj7Var.a) ? uh3.n(((TLRPC.TL_forumTopic) arrayList2.get(i3)).from_id) : ((TLRPC.TL_forumTopic) arrayList2.get(i3)).id) == zj7Var.b) {
                                arrayList2.remove(i3);
                                e6cVar.getNotificationCenter().k(rt7.A1, Long.valueOf(-j), Long.valueOf(zj7Var.b));
                                hashSet.add(Long.valueOf(j));
                            } else {
                                i3++;
                            }
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    e6cVar.y(((Long) it.next()).longValue(), true);
                }
                break;
            case 2:
                m6c m6cVar = (m6c) this.b;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) this.c;
                Bundle bundle = new Bundle();
                f7c f7cVar = m6cVar.b;
                bundle.putLong("dialog_id", -f7cVar.a);
                bundle.putLong("topic_id", tL_forumTopic.id);
                f7cVar.presentFragment(new r19(bundle, null));
                break;
            case 3:
                b7c b7cVar = (b7c) this.b;
                String str = (String) this.c;
                ArrayList arrayList3 = b7cVar.f0;
                f7c f7cVar2 = b7cVar.w0;
                String lowerCase = str.trim().toLowerCase();
                ArrayList arrayList4 = new ArrayList();
                int i4 = 0;
                while (true) {
                    ArrayList arrayList5 = f7cVar2.b;
                    if (i4 >= arrayList5.size()) {
                        arrayList3.clear();
                        arrayList3.addAll(arrayList4);
                        b7cVar.M();
                        if (!arrayList3.isEmpty()) {
                            b7cVar.o0 = false;
                            b7cVar.r0.b(0);
                        }
                        b7cVar.K(str);
                        break;
                    } else {
                        if (((x6c) arrayList5.get(i4)).c != null && ((x6c) arrayList5.get(i4)).c.title.toLowerCase().contains(lowerCase)) {
                            arrayList4.add(((x6c) arrayList5.get(i4)).c);
                            ((x6c) arrayList5.get(i4)).c.searchQuery = lowerCase;
                        }
                        i4++;
                    }
                }
                break;
            case 4:
                h7c h7cVar = (h7c) this.b;
                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) this.c;
                l7c l7cVar = h7cVar.b.a;
                l7cVar.e.remove(Integer.valueOf(tL_forumTopic2.id));
                l7cVar.a0();
                break;
            case 5:
                x8c x8cVar = (x8c) this.b;
                kh7.s1(x8cVar.e).j4.d((ArrayList) this.c, -x8cVar.f);
                break;
            case 6:
                kh7.s1(((x8c) this.b).e).e3(0, ((TLRPC.Updates) this.c).chats.get(0).id, true);
                break;
            case 7:
                fd2 fd2Var = (fd2) this.b;
                TLRPC.TL_messages_transcribedAudio tL_messages_transcribedAudio = (TLRPC.TL_messages_transcribedAudio) this.c;
                if (fd2Var != null) {
                    fd2Var.Y(tL_messages_transcribedAudio.trial_remains_num > 0 ? 1 : 2);
                    break;
                }
                break;
            case 8:
                rt7 rt7Var = (rt7) this.b;
                dac dacVar = (dac) this.c;
                rt7Var.n(dacVar, rt7.a2);
                rt7Var.n(dacVar, rt7.b2);
                break;
            case 9:
                dbc dbcVar = (dbc) this.b;
                TLObject tLObject = (TLObject) this.c;
                nq9 nq9Var = dbcVar.o1;
                dbcVar.h1 = null;
                if (tLObject instanceof TLRPC.TL_messages_translatedRichMessage) {
                    TLRPC.TL_messages_translatedRichMessage tL_messages_translatedRichMessage = (TLRPC.TL_messages_translatedRichMessage) tLObject;
                    if (!tL_messages_translatedRichMessage.result.isEmpty() && tL_messages_translatedRichMessage.result.get(0) != null) {
                        dbcVar.K1 = false;
                        TL_iv.RichMessage richMessage = tL_messages_translatedRichMessage.result.get(0);
                        if (nq9Var != null) {
                            nq9Var.set(richMessage);
                            dbcVar.D1.D(nq9Var);
                            break;
                        }
                    }
                }
                if (dbcVar.K1) {
                    dbcVar.dismiss();
                    rt7.e().k(rt7.U4, 1, ag6.M0(2131743542, null));
                    break;
                } else {
                    wub.y(null, 2131743542, new c41((FrameLayout) dbcVar.b, dbcVar.H0), null);
                    yac yacVar = dbcVar.s1.e;
                    String str2 = dbcVar.r1;
                    dbcVar.q1 = str2;
                    yacVar.setText(dbc.F0(str2, null, null));
                    break;
                }
                break;
            case 10:
                at1 at1Var = (at1) this.b;
                ((n8) this.c).d(true);
                rbc.a(at1Var.getContext(), at1Var.d);
                break;
            case 11:
                ((ncc) this.c).K(((at1) this.b).b, false, false);
                break;
            case 12:
                ((TwoStepVerificationActivity) this.b).r0((byte[]) this.c);
                break;
            case 13:
                ((TwoStepVerificationActivity) this.b).q0((TLRPC.TL_error) this.c);
                break;
            case 14:
                ((TwoStepVerificationActivity) this.b).j0((TL_account.updatePasswordSettings) this.c);
                break;
            case 15:
                ((efc) this.b).t0((String) this.c);
                break;
            case 16:
                efc efcVar = (efc) this.b;
                Runnable runnable = (Runnable) this.c;
                em2[] em2VarArr = efcVar.x.f;
                int length = em2VarArr.length;
                while (i < length) {
                    em2VarArr[i].E(0.0f);
                    i++;
                }
                runnable.run();
                break;
            case 17:
                UndoView undoView = (UndoView) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i5 = UndoView.j0;
                if (tLObject2 instanceof TLRPC.PaymentReceipt) {
                    undoView.s.presentFragment(new p((TLRPC.PaymentReceipt) tLObject2));
                    break;
                }
                break;
            case 18:
                ((rfc) this.b).E.onClick((gsb) this.c);
                break;
            case 19:
                nic nicVar = (nic) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                nicVar.getClass();
                if (tLObject3 != null) {
                    nicVar.q0 = ((TLRPC.TL_defaultHistoryTTL) tLObject3).period / 60;
                    nicVar.getNotificationCenter().k(rt7.x5, new Object[0]);
                    nicVar.r0 = false;
                    nicVar.s0 = System.currentTimeMillis();
                    break;
                }
                break;
            case 20:
                ric ricVar = (ric) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                ArrayList arrayList6 = ricVar.e;
                ArrayList arrayList7 = ricVar.d;
                if (tLObject4 instanceof TLRPC.messages_Chats) {
                    arrayList7.clear();
                    arrayList7.addAll(((TLRPC.messages_Chats) tLObject4).chats);
                }
                kh7.s1(ricVar.a).d4(arrayList7, false);
                ricVar.c = false;
                ricVar.b = true;
                int size = arrayList6.size();
                while (i < size) {
                    Object obj = arrayList6.get(i);
                    i++;
                    ((Runnable) obj).run();
                }
                arrayList6.clear();
                break;
            case 21:
                ijc ijcVar = (ijc) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                ArrayList arrayList8 = ijcVar.a2;
                arrayList8.clear();
                ijcVar.m2 = -1;
                if (tLObject5 instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject5;
                    kh7 s1 = kh7.s1(ijcVar.a);
                    s1.k4(tL_contacts_found.users, false);
                    s1.d4(tL_contacts_found.chats, false);
                    HashSet hashSet2 = new HashSet();
                    ArrayList<TLRPC.Peer> arrayList9 = tL_contacts_found.my_results;
                    int size2 = arrayList9.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        TLRPC.Peer peer = arrayList9.get(i6);
                        i6++;
                        long n = uh3.n(peer);
                        if (!hashSet2.contains(Long.valueOf(n)) && (b22 = s1.b2(n)) != null) {
                            arrayList8.add(b22);
                            hashSet2.add(Long.valueOf(n));
                        }
                    }
                    ArrayList<TLRPC.Peer> arrayList10 = tL_contacts_found.results;
                    int size3 = arrayList10.size();
                    while (i < size3) {
                        TLRPC.Peer peer2 = arrayList10.get(i);
                        i++;
                        long n2 = uh3.n(peer2);
                        if (!hashSet2.contains(Long.valueOf(n2)) && (b2 = s1.b2(n2)) != null) {
                            arrayList8.add(b2);
                            hashSet2.add(Long.valueOf(n2));
                        }
                    }
                }
                ijcVar.b1(true, true);
                break;
            case 22:
                aia aiaVar = (aia) this.b;
                gc6 gc6Var = (gc6) this.c;
                if (aiaVar.a instanceof i2) {
                    gc6Var.cancel(false);
                    break;
                }
                break;
            case 23:
                ((VideoAds) this.b).lambda$showPremium$19((mr8) this.c);
                break;
            case 24:
                ((VideoAds) this.b).lambda$load$0((TLObject) this.c);
                break;
            case 25:
                ((VideoAds) this.b).lambda$show$16((fkc) this.c);
                break;
            case 26:
                ai5.U0((Context) this.b, null, (v73) this.c, null);
                break;
            case 27:
                VideoCapturerDevice.lambda$checkScreenCapturerSize$1((VideoCapturerDevice) this.b, (Point) this.c);
                break;
            case 28:
                ((VideoFileRenderer) this.b).lambda$onFrame$0((VideoFrame) this.c);
                break;
            default:
                ((VideoFileRenderer) this.b).lambda$release$2((CountDownLatch) this.c);
                break;
        }
    }

    public /* synthetic */ q0c(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
