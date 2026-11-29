// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class naa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ naa(e0b e0bVar, boolean[] zArr, kfc kfcVar) {
        this.a = (byte) 26;
        this.b = zArr;
        this.c = kfcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        TLRPC.Chat N0;
        s67 messageObject;
        TLRPC.TL_messageReactions tL_messageReactions;
        TLRPC.TL_messageReactions tL_messageReactions2;
        byte b2 = 2;
        ArrayList<TLRPC.MessageReactor> arrayList = null;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                ((WindowManager) this.c).removeView(((uaa) this.b).B);
                break;
            case 1:
                mea meaVar = (mea) this.b;
                hm.g((String) this.c);
                d41.b0(meaVar).k(false).j();
                break;
            case 2:
                ((mea) this.b).g0((TLRPC.TL_attachMenuBot) this.c);
                break;
            case 3:
                dha dhaVar = (dha) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null) {
                    dhaVar.f2 = (TLRPC.TL_exportedMessageLink) tLObject;
                    dhaVar.W0();
                    if (dhaVar.h2) {
                        dhaVar.G0();
                    }
                }
                dhaVar.g2 = false;
                break;
            case 4:
                uka ukaVar = (uka) this.b;
                xt8 xt8Var = (xt8) this.c;
                ukaVar.G = null;
                ukaVar.H = null;
                xt8Var.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(220L).setListener(new z89((Object) xt8Var, (byte) 14)).start();
                break;
            case 5:
                vza vzaVar = (vza) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                vzaVar.e = !vzaVar.e;
                runnableArr[0].run();
                vzaVar.k(true);
                break;
            case 6:
                zla zlaVar = (zla) this.b;
                t8b t8bVar = (t8b) this.c;
                aja ajaVar = zlaVar.c0;
                if (ajaVar != null) {
                    int i = t8bVar.a;
                    ajaVar.b.e(i, ajaVar.d.i(i));
                    break;
                }
                break;
            case 7:
                d41.b0(((lka) this.b).f.y1).Q(R.raw.contact_check, 36, nd6.a0(null, null, 2131742435, ((TLRPC.Chat) this.c).title)).k(true);
                break;
            case 8:
                wka wkaVar = (wka) this.b;
                String str = (String) this.c;
                if (!wkaVar.w.w1[wkaVar.r].a.isEmpty() && ((b = wkaVar.r) == 1 || b == 4)) {
                    s67 s67Var = (s67) b10.g(1, wkaVar.w.w1[b].a);
                    int e1 = s67Var.e1();
                    long B0 = s67.B0(s67Var.k);
                    zla zlaVar2 = wkaVar.w;
                    wkaVar.F(e1, B0, zlaVar2.m1 == zlaVar2.y1.getUserConfig().e() ? s67Var.P1() : 0L, str);
                } else if (wkaVar.r == 3) {
                    zla zlaVar3 = wkaVar.w;
                    wkaVar.F(0, zlaVar3.m1, zlaVar3.G, str);
                }
                byte b4 = wkaVar.r;
                if (b4 == 1 || b4 == 4) {
                    ArrayList arrayList2 = new ArrayList(wkaVar.w.w1[wkaVar.r].a);
                    wkaVar.s++;
                    Utilities.g.c(new cu9((Object) wkaVar, (Object) str, (Object) arrayList2, (byte) 18));
                    break;
                }
                break;
            case 9:
                wka wkaVar2 = (wka) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                zla zlaVar4 = wkaVar2.w;
                boolean z = zlaVar4.Y0;
                uka[] ukaVarArr = zlaVar4.n0;
                if (z) {
                    wkaVar2.s--;
                    int b5 = wkaVar2.b();
                    wkaVar2.d = arrayList3;
                    int b6 = wkaVar2.b();
                    if (wkaVar2.s == 0 || b6 != 0) {
                        zlaVar4.z1(false);
                    }
                    for (int i2 = 0; i2 < ukaVarArr.length; i2++) {
                        uka ukaVar2 = ukaVarArr[i2];
                        if (ukaVar2.F == wkaVar2.r) {
                            if (wkaVar2.s == 0 && b6 == 0) {
                                ukaVar2.w.d.setText(nd6.M0(2131747866, "NoResult"));
                                ukaVarArr[i2].w.f.setVisibility(8);
                                ukaVarArr[i2].w.e(false, true);
                            } else if (b5 == 0) {
                                zlaVar4.i(ukaVar2.h, 0, null);
                            }
                        }
                    }
                    wkaVar2.f();
                    break;
                }
                break;
            case 10:
                rra rraVar = (rra) this.b;
                qra qraVar = (qra) this.c;
                View view = qraVar.h0;
                View view2 = rraVar.fragmentView;
                if ((view2 instanceof ViewGroup) && view != null) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    rx4 rx4Var = new rx4(rraVar.getParentActivity(), view, rraVar.getResourceProvider(), new eha(rraVar, (byte) 6));
                    rx4Var.M = hm.L(220.0f);
                    rx4Var.n = hm.L(292.0f);
                    rx4Var.L = 0;
                    rx4Var.b0 = true;
                    int v0 = brb.v0(brb.G6, rraVar.getResourceProvider());
                    String i0 = DictationAsr.i0(qraVar.h, qraVar.a);
                    for (String str2 : qraVar.g0) {
                        rx4Var.a(new k7(rraVar.getParentActivity(), io3.R(str2), null, v0, str2.equals(i0)), 44, new naa((Object) qraVar, (Object) str2, (byte) 11));
                    }
                    rx4Var.setFocusableInTouchMode(true);
                    rx4Var.setOnKeyListener(new cz1(rx4Var, (byte) 4));
                    viewGroup.addView(rx4Var, new FrameLayout.LayoutParams(-1, -1));
                    rx4Var.requestFocus();
                    rx4Var.g();
                    break;
                }
                break;
            case 11:
                qra qraVar2 = (qra) this.b;
                DictationAsr.d0(qraVar2.a, (String) this.c);
                qraVar2.e();
                break;
            case 12:
                e eVar = (e) this.b;
                new nta(eVar.getContext(), eVar.getCurrentAccount(), eVar.getResourceProvider(), (y0) this.c).show();
                break;
            case 13:
                Runnable[] runnableArr2 = (Runnable[]) this.b;
                fu5 fu5Var = (fu5) this.c;
                Runnable runnable = runnableArr2[0];
                if (runnable != null) {
                    runnable.run();
                }
                fu5Var.a(0L);
                break;
            case 14:
                sxa sxaVar = (sxa) this.b;
                Long l = (Long) this.c;
                String str3 = (l.longValue() >= 0 || (N0 = ye7.t1(sxaVar.a).N0(Long.valueOf(-l.longValue()))) == null) ? "" : N0.title;
                v31 Q = sxaVar.j().Q(R.raw.contact_check, 36, hm.S2(TextUtils.isEmpty(str3) ? nd6.M0(2131749373, null) : nd6.a0(null, null, 2131749374, str3)));
                Q.u = true;
                Q.j();
                break;
            case 15:
                sxa sxaVar2 = (sxa) this.b;
                if (((e0b) this.c).e) {
                    sxaVar2.f2.setLoading(false);
                    sxaVar2.m1();
                    break;
                } else {
                    v31 Q2 = sxaVar2.j().Q(R.raw.error, 36, nd6.a0(null, null, 2131743501, "NO_BALANCE"));
                    Q2.u = true;
                    Q2.j();
                    break;
                }
            case 16:
                ((sxa) this.b).j().g0((TLRPC.TL_error) this.c, false);
                break;
            case 17:
                ye7.t1(((sxa) this.b).a).Z3((TLRPC.Updates) ((TLObject) this.c), false);
                break;
            case 18:
                sxa sxaVar3 = (sxa) this.b;
                d41.b0((zv1) this.c).L(R.raw.gift, nd6.M0(2131744721, null), hm.S2(nd6.a0(null, null, 2131744719, fh3.s(sxaVar3.S1))), nd6.M0(2131744720, null), new eua(sxaVar3, (byte) 10)).k(true);
                break;
            case 19:
                sxa sxaVar4 = (sxa) this.b;
                ((boolean[]) this.c)[0] = true;
                sxaVar4.f2.setLoading(false);
                sxaVar4.m1();
                break;
            case 20:
                sxa sxaVar5 = (sxa) this.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.c;
                b10.v(nd6.a0(null, null, 2131749375, tL_starGiftUnique.title + " #" + tL_starGiftUnique.num), sxaVar5.j(), R.raw.ic_delete, 36);
                break;
            case 21:
                ((sxa) this.b).u2((CharSequence) this.c);
                break;
            case 22:
                ((sxa) this.b).K1((TL_stars.TL_payments_uniqueStarGift) this.c);
                break;
            case 23:
                ie ieVar = (ie) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                ieVar.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    if (tL_error == null || !"STARGIFT_ALREADY_BURNED".equalsIgnoreCase(tL_error.text)) {
                        ht2.v(null, 2131743504, d41.b0(S), R.raw.error, 36);
                        break;
                    } else {
                        ht2.v(null, 2131743503, d41.b0(S), R.raw.fire_on, 36);
                        break;
                    }
                }
                break;
            case 24:
                gya gyaVar = (gya) this.b;
                zv1 zv1Var = (zv1) this.c;
                jg0 jg0Var = gyaVar.b;
                if (jg0Var != null) {
                    try {
                        jg0Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    gyaVar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                    jg0 jg0Var2 = gyaVar.b;
                    if (jg0Var2 instanceof bd2) {
                        messageObject = ((bd2) jg0Var2).getPrimaryMessageObject();
                        if (messageObject != null) {
                            TLRPC.Message message = messageObject.k;
                            if (message != null && (tL_messageReactions2 = message.reactions) != null) {
                                arrayList = tL_messageReactions2.top_reactors;
                            }
                        }
                    } else if ((jg0Var2 instanceof dm1) && (messageObject = ((dm1) jg0Var2).getMessageObject()) != null) {
                        TLRPC.Message message2 = messageObject.k;
                        if (message2 != null && (tL_messageReactions = message2.reactions) != null) {
                            arrayList = tL_messageReactions.top_reactors;
                        }
                    }
                    ArrayList<TLRPC.MessageReactor> arrayList4 = arrayList;
                    c0b c0bVar = e0b.v(messageObject.K1, false).B;
                    if (c0bVar != null) {
                        c0bVar.b();
                    }
                    TLRPC.ChatFull chatFull = zv1Var.r8;
                    s67 s67Var2 = messageObject;
                    y2b y2bVar = new y2b(gyaVar.getContext(), zv1Var.getCurrentAccount(), zv1Var.a(), zv1Var, s67Var2, arrayList4, chatFull == null || chatFull.paid_reactions_available, false, 0L, zv1Var.getResourceProvider());
                    s67Var2.e1();
                    jg0 jg0Var3 = gyaVar.b;
                    y2bVar.P1 = zv1Var;
                    y2bVar.Q1 = jg0Var3;
                    y2bVar.show();
                    break;
                }
                break;
            case 25:
                TLObject tLObject2 = (TLObject) this.b;
                kk9 kk9Var = (kk9) this.c;
                if (tLObject2 instanceof TL_stars.StarGifts) {
                    kk9Var.a((TL_stars.StarGifts) tLObject2);
                    break;
                } else {
                    kk9Var.a(null);
                    break;
                }
            case 26:
                boolean[] zArr = (boolean[]) this.b;
                kfc kfcVar = (kfc) this.c;
                if (!zArr[0]) {
                    kfcVar.a("cancelled", 0L);
                    zArr[0] = true;
                    break;
                }
                break;
            case 27:
                vza vzaVar2 = (vza) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                ArrayList arrayList5 = vzaVar2.l;
                int i3 = vzaVar2.a;
                if (tLObject3 instanceof TL_stars.TL_payments_savedStarGifts) {
                    TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject3;
                    ye7.t1(i3).k4(tL_payments_savedStarGifts.users, false);
                    ye7.t1(i3).d4(tL_payments_savedStarGifts.chats, false);
                    if (tL_payments_savedStarGifts.gifts.size() > 0) {
                        TL_stars.SavedStarGift savedStarGift = tL_payments_savedStarGifts.gifts.get(0);
                        int i4 = 0;
                        while (i4 < arrayList5.size() && ((TL_stars.SavedStarGift) arrayList5.get(i4)).pinned_to_top) {
                            i4++;
                        }
                        arrayList5.add(i4, savedStarGift);
                        op7.f(i3).k(op7.H3, Long.valueOf(vzaVar2.b), vzaVar2);
                        break;
                    }
                }
                break;
            case 28:
                new d41(((my0[]) this.b)[0].F, (wqb) this.c).Q(R.raw.copy, 36, nd6.M0(2131744572, null)).k(false);
                break;
            default:
                y2b y2bVar2 = (y2b) this.b;
                c0b c0bVar2 = (c0b) this.c;
                y2bVar2.N1 = true;
                y2bVar2.F0(new a0b(c0bVar2, b2));
                hm.d3(new i2b(y2bVar2, b3), 240L);
                break;
        }
    }

    public /* synthetic */ naa(dha dhaVar, TLObject tLObject, Context context) {
        this.a = (byte) 3;
        this.b = dhaVar;
        this.c = tLObject;
    }

    public /* synthetic */ naa(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
