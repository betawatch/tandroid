// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class kca implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ kca(zja zjaVar, TLObject tLObject, Context context) {
        this.a = (byte) 7;
        this.b = zjaVar;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Message message;
        byte b;
        TLRPC.Chat M0;
        t87 messageObject;
        TLRPC.TL_messageReactions tL_messageReactions;
        TLRPC.TL_messageReactions tL_messageReactions2;
        byte b2 = 14;
        byte b3 = 3;
        ArrayList<TLRPC.MessageReactor> arrayList = null;
        switch (this.a) {
            case 0:
                dda ddaVar = (dda) this.b;
                t87 t87Var = (t87) this.c;
                if (t87Var != null && (message = t87Var.k) != null) {
                    message.reqId = 0;
                    if (message.send_state == 3) {
                        message.send_state = 0;
                        ddaVar.getNotificationCenter().k(50, Long.valueOf(t87.B0(t87Var.k)), jg4.t(t87Var));
                        break;
                    }
                }
                break;
            case 1:
                sca scaVar = (sca) this.b;
                String str = (String) this.c;
                uca ucaVar = scaVar.b;
                HashSet hashSet = ucaVar.c;
                hashSet.remove(str);
                dda ddaVar2 = ucaVar.q;
                ddaVar2.getNotificationCenter().k(es7.v1, Long.valueOf(ucaVar.j));
                if (hashSet.isEmpty()) {
                    TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = new TLRPC.TL_messages_startHistoryImport();
                    tL_messages_startHistoryImport.peer = ucaVar.g;
                    tL_messages_startHistoryImport.import_id = ucaVar.k;
                    ddaVar2.getConnectionsManager().sendRequest(tL_messages_startHistoryImport, new tca(ucaVar, tL_messages_startHistoryImport));
                    break;
                }
                break;
            case 2:
                yca ycaVar = (yca) this.b;
                String str2 = (String) this.c;
                HashMap hashMap = ycaVar.a;
                hashMap.remove(str2);
                ycaVar.o.getNotificationCenter().k(es7.w1, ycaVar.e);
                if (hashMap.isEmpty()) {
                    ycaVar.b();
                    break;
                }
                break;
            case 3:
                nda ndaVar = (nda) this.b;
                bw1 bw1Var = (bw1) this.c;
                if (bw1Var != null) {
                    bw1Var.presentFragment(new PremiumPreviewFragment(0, "select_sender"));
                    ndaVar.dismiss();
                    break;
                }
                break;
            case 4:
                ((WindowManager) this.c).removeView(((nda) this.b).B);
                break;
            case 5:
                gha ghaVar = (gha) this.b;
                ol.g((String) this.c);
                b41.b0(ghaVar).k(false).j();
                break;
            case 6:
                ((gha) this.b).g0((TLRPC.TL_attachMenuBot) this.c);
                break;
            case 7:
                zja zjaVar = (zja) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null) {
                    zjaVar.b2 = (TLRPC.TL_exportedMessageLink) tLObject;
                    zjaVar.Q0();
                    if (zjaVar.d2) {
                        zjaVar.A0();
                    }
                }
                zjaVar.c2 = false;
                break;
            case 8:
                ona onaVar = (ona) this.b;
                sw8 sw8Var = (sw8) this.c;
                onaVar.G = null;
                onaVar.H = null;
                sw8Var.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(220L).setListener(new rb9(sw8Var, b2)).start();
                break;
            case 9:
                t2b t2bVar = (t2b) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                t2bVar.e = !t2bVar.e;
                runnableArr[0].run();
                t2bVar.k(true);
                break;
            case 10:
                uoa uoaVar = (uoa) this.b;
                rbb rbbVar = (rbb) this.c;
                ula ulaVar = uoaVar.c0;
                if (ulaVar != null) {
                    int i = rbbVar.a;
                    ulaVar.b.e(i, ulaVar.d.i(i));
                    break;
                }
                break;
            case 11:
                b41.b0(((fna) this.b).f.y1).Q(R.raw.contact_check, 36, pf6.a0(null, null, 2131742380, ((TLRPC.Chat) this.c).title)).k(true);
                break;
            case 12:
                qna qnaVar = (qna) this.b;
                String str3 = (String) this.c;
                if (!qnaVar.w.w1[qnaVar.r].a.isEmpty() && ((b = qnaVar.r) == 1 || b == 4)) {
                    t87 t87Var2 = (t87) z00.g(1, qnaVar.w.w1[b].a);
                    int e1 = t87Var2.e1();
                    long B0 = t87.B0(t87Var2.k);
                    uoa uoaVar2 = qnaVar.w;
                    qnaVar.F(e1, B0, uoaVar2.m1 == uoaVar2.y1.getUserConfig().e() ? t87Var2.P1() : 0L, str3);
                } else if (qnaVar.r == 3) {
                    uoa uoaVar3 = qnaVar.w;
                    qnaVar.F(0, uoaVar3.m1, uoaVar3.G, str3);
                }
                byte b4 = qnaVar.r;
                if (b4 == 1 || b4 == 4) {
                    ArrayList arrayList2 = new ArrayList(qnaVar.w.w1[qnaVar.r].a);
                    qnaVar.s++;
                    Utilities.g.c(new is9((Object) qnaVar, (Object) str3, (Object) arrayList2, (byte) 24));
                    break;
                }
                break;
            case 13:
                qna qnaVar2 = (qna) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                uoa uoaVar4 = qnaVar2.w;
                boolean z = uoaVar4.Y0;
                ona[] onaVarArr = uoaVar4.n0;
                if (z) {
                    qnaVar2.s--;
                    int b5 = qnaVar2.b();
                    qnaVar2.d = arrayList3;
                    int b6 = qnaVar2.b();
                    if (qnaVar2.s == 0 || b6 != 0) {
                        uoaVar4.z1(false);
                    }
                    for (int i2 = 0; i2 < onaVarArr.length; i2++) {
                        ona onaVar2 = onaVarArr[i2];
                        if (onaVar2.F == qnaVar2.r) {
                            if (qnaVar2.s == 0 && b6 == 0) {
                                onaVar2.w.d.setText(pf6.M0(2131747885, "NoResult"));
                                onaVarArr[i2].w.f.setVisibility(8);
                                onaVarArr[i2].w.e(false, true);
                            } else if (b5 == 0) {
                                uoaVar4.i(onaVar2.h, 0, null);
                            }
                        }
                    }
                    qnaVar2.f();
                    break;
                }
                break;
            case 14:
                nua nuaVar = (nua) this.b;
                DictationAsr.k0(nuaVar.a, (String) this.c);
                nuaVar.e();
                break;
            case 15:
                oua ouaVar = (oua) this.b;
                nua nuaVar2 = (nua) this.c;
                View view = nuaVar2.k0;
                View view2 = ouaVar.fragmentView;
                if ((view2 instanceof ViewGroup) && view != null) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    iz4 iz4Var = new iz4(ouaVar.getParentActivity(), view, ouaVar.getResourceProvider(), new xoa(ouaVar, b3));
                    iz4Var.M = ol.M(220.0f);
                    iz4Var.n = ol.M(292.0f);
                    iz4Var.L = 0;
                    iz4Var.b0 = true;
                    int v0 = xtb.v0(xtb.G6, ouaVar.getResourceProvider());
                    String q0 = DictationAsr.q0(nuaVar2.h, nuaVar2.a);
                    for (String str4 : nuaVar2.j0) {
                        iz4Var.a(new k7(ouaVar.getParentActivity(), cp3.R(str4), null, v0, str4.equals(q0)), 44, new kca(nuaVar2, str4, b2));
                    }
                    iz4Var.setFocusableInTouchMode(true);
                    iz4Var.setOnKeyListener(new dz1(iz4Var, (byte) 4));
                    viewGroup.addView(iz4Var, new FrameLayout.LayoutParams(-1, -1));
                    iz4Var.requestFocus();
                    iz4Var.g();
                    break;
                }
                break;
            case 16:
                e eVar = (e) this.b;
                new kwa(eVar.getContext(), eVar.getCurrentAccount(), eVar.getResourceProvider(), (y0) this.c).show();
                break;
            case 17:
                Runnable[] runnableArr2 = (Runnable[]) this.b;
                gw5 gw5Var = (gw5) this.c;
                Runnable runnable = runnableArr2[0];
                if (runnable != null) {
                    runnable.run();
                }
                gw5Var.a(0L);
                break;
            case 18:
                q0b q0bVar = (q0b) this.b;
                Long l = (Long) this.c;
                String str5 = (l.longValue() >= 0 || (M0 = zg7.s1(q0bVar.a).M0(Long.valueOf(-l.longValue()))) == null) ? "" : M0.title;
                t31 Q = q0bVar.j().Q(R.raw.contact_check, 36, ol.T2(TextUtils.isEmpty(str5) ? pf6.M0(2131749397, null) : pf6.a0(null, null, 2131749398, str5)));
                Q.u = true;
                Q.j();
                break;
            case 19:
                q0b q0bVar2 = (q0b) this.b;
                if (((c3b) this.c).e) {
                    q0bVar2.b2.setLoading(false);
                    q0bVar2.g1();
                    break;
                } else {
                    t31 Q2 = q0bVar2.j().Q(R.raw.error, 36, pf6.a0(null, null, 2131743519, "NO_BALANCE"));
                    Q2.u = true;
                    Q2.j();
                    break;
                }
            case 20:
                ((q0b) this.b).j().g0((TLRPC.TL_error) this.c, false);
                break;
            case 21:
                zg7.s1(((q0b) this.b).a).X3((TLRPC.Updates) ((TLObject) this.c), false);
                break;
            case 22:
                q0b q0bVar3 = (q0b) this.b;
                b41.b0((bw1) this.c).L(R.raw.gift, pf6.M0(2131744739, null), ol.T2(pf6.a0(null, null, 2131744737, uh3.s(q0bVar3.O1))), pf6.M0(2131744738, null), new bxa(q0bVar3, (byte) 10)).k(true);
                break;
            case 23:
                q0b q0bVar4 = (q0b) this.b;
                ((boolean[]) this.c)[0] = true;
                q0bVar4.b2.setLoading(false);
                q0bVar4.g1();
                break;
            case 24:
                q0b q0bVar5 = (q0b) this.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.c;
                z00.v(pf6.a0(null, null, 2131749399, tL_starGiftUnique.title + " #" + tL_starGiftUnique.num), q0bVar5.j(), R.raw.ic_delete, 36);
                break;
            case 25:
                ((q0b) this.b).o2((CharSequence) this.c);
                break;
            case 26:
                ((q0b) this.b).E1((TL_stars.TL_payments_uniqueStarGift) this.c);
                break;
            case 27:
                pd pdVar = (pd) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                pdVar.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    if (tL_error == null || !"STARGIFT_ALREADY_BURNED".equalsIgnoreCase(tL_error.text)) {
                        wt2.v(null, 2131743522, b41.b0(S), R.raw.error, 36);
                        break;
                    } else {
                        wt2.v(null, 2131743521, b41.b0(S), R.raw.fire_on, 36);
                        break;
                    }
                }
                break;
            case 28:
                e1b e1bVar = (e1b) this.b;
                bw1 bw1Var2 = (bw1) this.c;
                gg0 gg0Var = e1bVar.b;
                if (gg0Var != null) {
                    try {
                        gg0Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    e1bVar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                    gg0 gg0Var2 = e1bVar.b;
                    if (gg0Var2 instanceof ld2) {
                        messageObject = ((ld2) gg0Var2).getPrimaryMessageObject();
                        if (messageObject != null) {
                            TLRPC.Message message2 = messageObject.k;
                            if (message2 != null && (tL_messageReactions2 = message2.reactions) != null) {
                                arrayList = tL_messageReactions2.top_reactors;
                            }
                        }
                    } else if ((gg0Var2 instanceof em1) && (messageObject = ((em1) gg0Var2).getMessageObject()) != null) {
                        TLRPC.Message message3 = messageObject.k;
                        if (message3 != null && (tL_messageReactions = message3.reactions) != null) {
                            arrayList = tL_messageReactions.top_reactors;
                        }
                    }
                    ArrayList<TLRPC.MessageReactor> arrayList4 = arrayList;
                    a3b a3bVar = c3b.v(messageObject.K1, false).B;
                    if (a3bVar != null) {
                        a3bVar.b();
                    }
                    TLRPC.ChatFull chatFull = bw1Var2.s8;
                    t87 t87Var3 = messageObject;
                    w5b w5bVar = new w5b(e1bVar.getContext(), bw1Var2.getCurrentAccount(), bw1Var2.a(), bw1Var2, t87Var3, arrayList4, chatFull == null || chatFull.paid_reactions_available, false, 0L, bw1Var2.getResourceProvider());
                    t87Var3.e1();
                    gg0 gg0Var3 = e1bVar.b;
                    w5bVar.L1 = bw1Var2;
                    w5bVar.M1 = gg0Var3;
                    w5bVar.show();
                    break;
                }
                break;
            default:
                TLObject tLObject2 = (TLObject) this.b;
                bn9 bn9Var = (bn9) this.c;
                if (tLObject2 instanceof TL_stars.StarGifts) {
                    bn9Var.a((TL_stars.StarGifts) tLObject2);
                    break;
                } else {
                    bn9Var.a(null);
                    break;
                }
        }
    }

    public /* synthetic */ kca(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
