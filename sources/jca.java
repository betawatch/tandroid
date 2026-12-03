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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jca implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jca(yja yjaVar, TLObject tLObject, Context context) {
        this.a = (byte) 7;
        this.b = yjaVar;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Message message;
        byte b;
        TLRPC.Chat M0;
        s87 messageObject;
        TLRPC.TL_messageReactions tL_messageReactions;
        TLRPC.TL_messageReactions tL_messageReactions2;
        byte b2 = 14;
        byte b3 = 3;
        ArrayList<TLRPC.MessageReactor> arrayList = null;
        switch (this.a) {
            case 0:
                cda cdaVar = (cda) this.b;
                s87 s87Var = (s87) this.c;
                if (s87Var != null && (message = s87Var.k) != null) {
                    message.reqId = 0;
                    if (message.send_state == 3) {
                        message.send_state = 0;
                        cdaVar.getNotificationCenter().k(50, Long.valueOf(s87.B0(s87Var.k)), ig4.t(s87Var));
                        break;
                    }
                }
                break;
            case 1:
                rca rcaVar = (rca) this.b;
                String str = (String) this.c;
                tca tcaVar = rcaVar.b;
                HashSet hashSet = tcaVar.c;
                hashSet.remove(str);
                cda cdaVar2 = tcaVar.q;
                cdaVar2.getNotificationCenter().k(ds7.v1, Long.valueOf(tcaVar.j));
                if (hashSet.isEmpty()) {
                    TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = new TLRPC.TL_messages_startHistoryImport();
                    tL_messages_startHistoryImport.peer = tcaVar.g;
                    tL_messages_startHistoryImport.import_id = tcaVar.k;
                    cdaVar2.getConnectionsManager().sendRequest(tL_messages_startHistoryImport, new sca(tcaVar, tL_messages_startHistoryImport));
                    break;
                }
                break;
            case 2:
                xca xcaVar = (xca) this.b;
                String str2 = (String) this.c;
                HashMap hashMap = xcaVar.a;
                hashMap.remove(str2);
                xcaVar.o.getNotificationCenter().k(ds7.w1, xcaVar.e);
                if (hashMap.isEmpty()) {
                    xcaVar.b();
                    break;
                }
                break;
            case 3:
                mda mdaVar = (mda) this.b;
                bw1 bw1Var = (bw1) this.c;
                if (bw1Var != null) {
                    bw1Var.presentFragment(new PremiumPreviewFragment(0, "select_sender"));
                    mdaVar.dismiss();
                    break;
                }
                break;
            case 4:
                ((WindowManager) this.c).removeView(((mda) this.b).B);
                break;
            case 5:
                fha fhaVar = (fha) this.b;
                ol.g((String) this.c);
                b41.b0(fhaVar).k(false).j();
                break;
            case 6:
                ((fha) this.b).g0((TLRPC.TL_attachMenuBot) this.c);
                break;
            case 7:
                yja yjaVar = (yja) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null) {
                    yjaVar.b2 = (TLRPC.TL_exportedMessageLink) tLObject;
                    yjaVar.Q0();
                    if (yjaVar.d2) {
                        yjaVar.A0();
                    }
                }
                yjaVar.c2 = false;
                break;
            case 8:
                nna nnaVar = (nna) this.b;
                rw8 rw8Var = (rw8) this.c;
                nnaVar.G = null;
                nnaVar.H = null;
                rw8Var.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(220L).setListener(new qb9(rw8Var, b2)).start();
                break;
            case 9:
                s2b s2bVar = (s2b) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                s2bVar.e = !s2bVar.e;
                runnableArr[0].run();
                s2bVar.k(true);
                break;
            case 10:
                toa toaVar = (toa) this.b;
                qbb qbbVar = (qbb) this.c;
                tla tlaVar = toaVar.c0;
                if (tlaVar != null) {
                    int i = qbbVar.a;
                    tlaVar.b.e(i, tlaVar.d.i(i));
                    break;
                }
                break;
            case 11:
                b41.b0(((ena) this.b).f.y1).Q(R.raw.contact_check, 36, of6.a0(null, null, 2131742380, ((TLRPC.Chat) this.c).title)).k(true);
                break;
            case 12:
                pna pnaVar = (pna) this.b;
                String str3 = (String) this.c;
                if (!pnaVar.w.w1[pnaVar.r].a.isEmpty() && ((b = pnaVar.r) == 1 || b == 4)) {
                    s87 s87Var2 = (s87) z00.g(1, pnaVar.w.w1[b].a);
                    int e1 = s87Var2.e1();
                    long B0 = s87.B0(s87Var2.k);
                    toa toaVar2 = pnaVar.w;
                    pnaVar.F(e1, B0, toaVar2.m1 == toaVar2.y1.getUserConfig().e() ? s87Var2.P1() : 0L, str3);
                } else if (pnaVar.r == 3) {
                    toa toaVar3 = pnaVar.w;
                    pnaVar.F(0, toaVar3.m1, toaVar3.G, str3);
                }
                byte b4 = pnaVar.r;
                if (b4 == 1 || b4 == 4) {
                    ArrayList arrayList2 = new ArrayList(pnaVar.w.w1[pnaVar.r].a);
                    pnaVar.s++;
                    Utilities.g.c(new hs9((Object) pnaVar, (Object) str3, (Object) arrayList2, (byte) 24));
                    break;
                }
                break;
            case 13:
                pna pnaVar2 = (pna) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                toa toaVar4 = pnaVar2.w;
                boolean z = toaVar4.Y0;
                nna[] nnaVarArr = toaVar4.n0;
                if (z) {
                    pnaVar2.s--;
                    int b5 = pnaVar2.b();
                    pnaVar2.d = arrayList3;
                    int b6 = pnaVar2.b();
                    if (pnaVar2.s == 0 || b6 != 0) {
                        toaVar4.z1(false);
                    }
                    for (int i2 = 0; i2 < nnaVarArr.length; i2++) {
                        nna nnaVar2 = nnaVarArr[i2];
                        if (nnaVar2.F == pnaVar2.r) {
                            if (pnaVar2.s == 0 && b6 == 0) {
                                nnaVar2.w.d.setText(of6.M0(2131747885, "NoResult"));
                                nnaVarArr[i2].w.f.setVisibility(8);
                                nnaVarArr[i2].w.e(false, true);
                            } else if (b5 == 0) {
                                toaVar4.i(nnaVar2.h, 0, null);
                            }
                        }
                    }
                    pnaVar2.f();
                    break;
                }
                break;
            case 14:
                mua muaVar = (mua) this.b;
                DictationAsr.k0(muaVar.a, (String) this.c);
                muaVar.e();
                break;
            case 15:
                nua nuaVar = (nua) this.b;
                mua muaVar2 = (mua) this.c;
                View view = muaVar2.k0;
                View view2 = nuaVar.fragmentView;
                if ((view2 instanceof ViewGroup) && view != null) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    hz4 hz4Var = new hz4(nuaVar.getParentActivity(), view, nuaVar.getResourceProvider(), new woa(nuaVar, b3));
                    hz4Var.M = ol.M(220.0f);
                    hz4Var.n = ol.M(292.0f);
                    hz4Var.L = 0;
                    hz4Var.b0 = true;
                    int v0 = wtb.v0(wtb.G6, nuaVar.getResourceProvider());
                    String q0 = DictationAsr.q0(muaVar2.h, muaVar2.a);
                    for (String str4 : muaVar2.j0) {
                        hz4Var.a(new k7(nuaVar.getParentActivity(), cp3.R(str4), null, v0, str4.equals(q0)), 44, new jca(muaVar2, str4, b2));
                    }
                    hz4Var.setFocusableInTouchMode(true);
                    hz4Var.setOnKeyListener(new dz1(hz4Var, (byte) 4));
                    viewGroup.addView(hz4Var, new FrameLayout.LayoutParams(-1, -1));
                    hz4Var.requestFocus();
                    hz4Var.g();
                    break;
                }
                break;
            case 16:
                e eVar = (e) this.b;
                new jwa(eVar.getContext(), eVar.getCurrentAccount(), eVar.getResourceProvider(), (y0) this.c).show();
                break;
            case 17:
                Runnable[] runnableArr2 = (Runnable[]) this.b;
                fw5 fw5Var = (fw5) this.c;
                Runnable runnable = runnableArr2[0];
                if (runnable != null) {
                    runnable.run();
                }
                fw5Var.a(0L);
                break;
            case 18:
                p0b p0bVar = (p0b) this.b;
                Long l = (Long) this.c;
                String str5 = (l.longValue() >= 0 || (M0 = yg7.s1(p0bVar.a).M0(Long.valueOf(-l.longValue()))) == null) ? "" : M0.title;
                t31 Q = p0bVar.j().Q(R.raw.contact_check, 36, ol.T2(TextUtils.isEmpty(str5) ? of6.M0(2131749397, null) : of6.a0(null, null, 2131749398, str5)));
                Q.u = true;
                Q.j();
                break;
            case 19:
                p0b p0bVar2 = (p0b) this.b;
                if (((b3b) this.c).e) {
                    p0bVar2.b2.setLoading(false);
                    p0bVar2.g1();
                    break;
                } else {
                    t31 Q2 = p0bVar2.j().Q(R.raw.error, 36, of6.a0(null, null, 2131743519, "NO_BALANCE"));
                    Q2.u = true;
                    Q2.j();
                    break;
                }
            case 20:
                ((p0b) this.b).j().g0((TLRPC.TL_error) this.c, false);
                break;
            case 21:
                yg7.s1(((p0b) this.b).a).X3((TLRPC.Updates) ((TLObject) this.c), false);
                break;
            case 22:
                p0b p0bVar3 = (p0b) this.b;
                b41.b0((bw1) this.c).L(R.raw.gift, of6.M0(2131744739, null), ol.T2(of6.a0(null, null, 2131744737, uh3.s(p0bVar3.O1))), of6.M0(2131744738, null), new axa(p0bVar3, (byte) 10)).k(true);
                break;
            case 23:
                p0b p0bVar4 = (p0b) this.b;
                ((boolean[]) this.c)[0] = true;
                p0bVar4.b2.setLoading(false);
                p0bVar4.g1();
                break;
            case 24:
                p0b p0bVar5 = (p0b) this.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.c;
                z00.v(of6.a0(null, null, 2131749399, tL_starGiftUnique.title + " #" + tL_starGiftUnique.num), p0bVar5.j(), R.raw.ic_delete, 36);
                break;
            case 25:
                ((p0b) this.b).o2((CharSequence) this.c);
                break;
            case 26:
                ((p0b) this.b).E1((TL_stars.TL_payments_uniqueStarGift) this.c);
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
                d1b d1bVar = (d1b) this.b;
                bw1 bw1Var2 = (bw1) this.c;
                gg0 gg0Var = d1bVar.b;
                if (gg0Var != null) {
                    try {
                        gg0Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    d1bVar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                    gg0 gg0Var2 = d1bVar.b;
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
                    z2b z2bVar = b3b.v(messageObject.K1, false).B;
                    if (z2bVar != null) {
                        z2bVar.b();
                    }
                    TLRPC.ChatFull chatFull = bw1Var2.s8;
                    s87 s87Var3 = messageObject;
                    v5b v5bVar = new v5b(d1bVar.getContext(), bw1Var2.getCurrentAccount(), bw1Var2.a(), bw1Var2, s87Var3, arrayList4, chatFull == null || chatFull.paid_reactions_available, false, 0L, bw1Var2.getResourceProvider());
                    s87Var3.e1();
                    gg0 gg0Var3 = d1bVar.b;
                    v5bVar.L1 = bw1Var2;
                    v5bVar.M1 = gg0Var3;
                    v5bVar.show();
                    break;
                }
                break;
            default:
                TLObject tLObject2 = (TLObject) this.b;
                an9 an9Var = (an9) this.c;
                if (tLObject2 instanceof TL_stars.StarGifts) {
                    an9Var.a((TL_stars.StarGifts) tLObject2);
                    break;
                } else {
                    an9Var.a(null);
                    break;
                }
        }
    }

    public /* synthetic */ jca(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
