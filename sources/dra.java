// default package

import android.net.Uri;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dra implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ dra(g7b g7bVar, boolean[] zArr, vmc vmcVar) {
        this.a = (byte) 22;
        this.b = zArr;
        this.c = vmcVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:213:0x05b3  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x05bd  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b;
        boolean z;
        boolean isEmpty;
        boolean z2;
        String a0;
        TLRPC.Chat M0;
        db7 messageObject;
        TLRPC.TL_messageReactions tL_messageReactions;
        TLRPC.TL_messageReactions tL_messageReactions2;
        Uri build;
        byte b2 = 2;
        int i = 4;
        ArrayList<TLRPC.MessageReactor> arrayList = null;
        int i2 = 0;
        switch (this.a) {
            case 0:
                m41.b0(((era) this.b).f.y1).Q(R.raw.contact_check, 36, ki6.a0(null, null, 2131742293, ((TLRPC.Chat) this.c).title)).k(true);
                break;
            case 1:
                ora oraVar = (ora) this.b;
                String str = (String) this.c;
                if (!oraVar.w.w1[oraVar.r].a.isEmpty() && ((b = oraVar.r) == 1 || b == 4)) {
                    db7 db7Var = (db7) o40.h(1, oraVar.w.w1[b].a);
                    int f1 = db7Var.f1();
                    long B0 = db7.B0(db7Var.k);
                    tsa tsaVar = oraVar.w;
                    oraVar.F(f1, B0, tsaVar.m1 == tsaVar.y1.getUserConfig().e() ? db7Var.Q1() : 0L, str);
                } else if (oraVar.r == 3) {
                    tsa tsaVar2 = oraVar.w;
                    oraVar.F(0, tsaVar2.m1, tsaVar2.G, str);
                }
                byte b3 = oraVar.r;
                if (b3 == 1 || b3 == 4) {
                    ArrayList arrayList2 = new ArrayList(oraVar.w.w1[oraVar.r].a);
                    oraVar.s++;
                    Utilities.g.b(new hq9((Object) oraVar, (Object) str, (Object) arrayList2, (byte) 28));
                    break;
                }
                break;
            case 2:
                ora oraVar2 = (ora) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                tsa tsaVar3 = oraVar2.w;
                boolean z3 = tsaVar3.Y0;
                nra[] nraVarArr = tsaVar3.n0;
                if (z3) {
                    oraVar2.s--;
                    int b4 = oraVar2.b();
                    oraVar2.d = arrayList3;
                    int b5 = oraVar2.b();
                    if (oraVar2.s == 0 || b5 != 0) {
                        tsaVar3.E1(false);
                    }
                    for (int i3 = 0; i3 < nraVarArr.length; i3++) {
                        nra nraVar = nraVarArr[i3];
                        if (nraVar.F == oraVar2.r) {
                            if (oraVar2.s == 0 && b5 == 0) {
                                nraVar.w.d.setText(ki6.M0(2131747813, "NoResult"));
                                nraVarArr[i3].w.f.setVisibility(8);
                                nraVarArr[i3].w.e(false, true);
                            } else if (b4 == 0) {
                                tsaVar3.j(nraVar.h, 0, null);
                            }
                        }
                    }
                    oraVar2.f();
                    break;
                }
                break;
            case 3:
                vua vuaVar = (vua) this.b;
                vuaVar.b = ((TL_account.updateSimBindState) this.c).state;
                vuaVar.c = (int) (System.currentTimeMillis() / 1000);
                break;
            case 4:
                nya nyaVar = (nya) this.b;
                DictationAsr.u0(nyaVar.a, (String) this.c);
                nyaVar.f();
                break;
            case 5:
                oya oyaVar = (oya) this.b;
                nya nyaVar2 = (nya) this.c;
                View view = nyaVar2.v0;
                View view2 = oyaVar.fragmentView;
                if ((view2 instanceof ViewGroup) && view != null) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    r15 r15Var = new r15(oyaVar.getParentActivity(), view, oyaVar.getResourceProvider(), new ppa(oyaVar, (byte) 4));
                    r15Var.M = bm.M(220.0f);
                    r15Var.n = bm.M(292.0f);
                    r15Var.L = 0;
                    r15Var.b0 = true;
                    int u0 = gyb.u0(gyb.A6, oyaVar.getResourceProvider());
                    String A0 = DictationAsr.A0(nyaVar2.I, nyaVar2.a);
                    for (String str2 : nyaVar2.u0) {
                        r15Var.a(new m7(oyaVar.getParentActivity(), zp3.R(str2), null, u0, str2.equals(A0)), 44, new dra((Object) nyaVar2, (Object) str2, (byte) 4));
                    }
                    r15Var.setFocusableInTouchMode(true);
                    r15Var.setOnKeyListener(new iz1(r15Var, (byte) 4));
                    viewGroup.addView(r15Var, new FrameLayout.LayoutParams(-1, -1));
                    r15Var.requestFocus();
                    r15Var.g();
                    break;
                }
                break;
            case 6:
                e eVar = (e) this.b;
                new m0b(eVar.getContext(), eVar.getCurrentAccount(), eVar.getResourceProvider(), (y0) this.c).show();
                break;
            case 7:
                v4b v4bVar = (v4b) this.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.c;
                o40.w(ki6.a0(null, null, 2131749374, tL_starGiftUnique.title + " #" + tL_starGiftUnique.num), v4bVar.j(), R.raw.ic_delete, 36);
                break;
            case 8:
                v4b v4bVar2 = (v4b) this.b;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) this.c;
                gl9 gl9Var = v4bVar2.M2;
                if (gl9Var != null) {
                    v4bVar2.dismiss();
                    TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) v4bVar2.n1();
                    km9 km9Var = gl9Var.a;
                    am9 am9Var = km9Var.d;
                    if (tL_starGiftUnique2 != null && starGiftAttribute != null) {
                        l15 l15Var = km9Var.y;
                        if (l15Var != null) {
                            l15Var.x.q(tL_starGiftUnique2.gift_id);
                            km9Var.y.j();
                        }
                        am9Var.k.clear();
                        am9Var.l.clear();
                        am9Var.m.clear();
                        am9Var.v(null);
                        km9Var.M = null;
                        km9Var.O = null;
                        if (am9Var.m() || !am9Var.k(tL_starGiftUnique2.gift_id)) {
                            km9Var.M = starGiftAttribute;
                            km9Var.N = tL_starGiftUnique2.gift_id;
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(Long.valueOf(tL_starGiftUnique2.gift_id));
                            am9Var.t(arrayList4);
                        } else {
                            if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
                                isEmpty = am9Var.g.isEmpty();
                            } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
                                isEmpty = am9Var.h.isEmpty();
                            } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
                                isEmpty = am9Var.i.isEmpty();
                            } else {
                                z = false;
                                if (z) {
                                    km9Var.M = starGiftAttribute;
                                    km9Var.N = tL_starGiftUnique2.gift_id;
                                    am9Var.r();
                                } else if (!km9Var.b0(starGiftAttribute)) {
                                    am9Var.r();
                                }
                            }
                            z = !isEmpty;
                            if (z) {
                            }
                        }
                        km9Var.B0();
                        break;
                    }
                }
                break;
            case 9:
                Runnable[] runnableArr = (Runnable[]) this.b;
                yy5 yy5Var = (yy5) this.c;
                Runnable runnable = runnableArr[0];
                if (runnable != null) {
                    runnable.run();
                }
                yy5Var.a(0L);
                break;
            case 10:
                v4b v4bVar3 = (v4b) this.b;
                Long l = (Long) this.c;
                String str3 = (l.longValue() >= 0 || (M0 = oj7.s1(v4bVar3.a).M0(Long.valueOf(-l.longValue()))) == null) ? "" : M0.title;
                m41 j = v4bVar3.j();
                if (TextUtils.isEmpty(str3)) {
                    a0 = ki6.M0(2131749372, null);
                    z2 = true;
                } else {
                    z2 = true;
                    a0 = ki6.a0(null, null, 2131749373, str3);
                }
                e41 Q = j.Q(R.raw.contact_check, 36, bm.V2(a0));
                Q.u = z2;
                Q.j();
                break;
            case 11:
                ((v4b) this.b).q2((CharSequence) this.c);
                break;
            case 12:
                v4b v4bVar4 = (v4b) this.b;
                if (((g7b) this.c).e) {
                    v4bVar4.b2.setLoading(false);
                    v4bVar4.h1();
                    break;
                } else {
                    e41 Q2 = v4bVar4.j().Q(R.raw.error, 36, ki6.a0(null, null, 2131743436, "NO_BALANCE"));
                    Q2.u = true;
                    Q2.j();
                    break;
                }
            case 13:
                TextView textView = (TextView) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                int width = (textView.getWidth() - textView.getPaddingLeft()) - textView.getPaddingRight();
                if (width > 0 && (charSequence instanceof Spanned)) {
                    Spanned spanned = (Spanned) charSequence;
                    l61[] l61VarArr = (l61[]) spanned.getSpans(0, spanned.length(), l61.class);
                    float f = width;
                    if (Layout.getDesiredWidth(charSequence, textView.getPaint()) > f) {
                        if (l61VarArr.length == 0) {
                            charSequence = TextUtils.ellipsize(charSequence, textView.getPaint(), f, TextUtils.TruncateAt.END);
                        } else {
                            int max = Math.max(0, spanned.getSpanStart(l61VarArr[0]) - 1);
                            CharSequence subSequence = charSequence.subSequence(0, max);
                            CharSequence subSequence2 = charSequence.subSequence(max, charSequence.length());
                            charSequence = TextUtils.concat(TextUtils.ellipsize(subSequence, textView.getPaint(), Math.max(0.0f, (f - Layout.getDesiredWidth(subSequence2, textView.getPaint())) - bm.M(1.0f)), TextUtils.TruncateAt.END), subSequence2);
                        }
                    }
                    if (!TextUtils.equals(charSequence, textView.getText())) {
                        textView.setText(charSequence);
                        break;
                    }
                }
                break;
            case 14:
                oj7.s1(((v4b) this.b).a).Z3((TLRPC.Updates) ((TLObject) this.c), false);
                break;
            case 15:
                ((v4b) this.b).j().g0((TLRPC.TL_error) this.c, false);
                break;
            case 16:
                v4b v4bVar5 = (v4b) this.b;
                ((boolean[]) this.c)[0] = true;
                v4bVar5.b2.setLoading(false);
                v4bVar5.h1();
                break;
            case 17:
                v4b v4bVar6 = (v4b) this.b;
                m41.b0((gw1) this.c).L(R.raw.gift, ki6.M0(2131744656, null), bm.V2(ki6.a0(null, null, 2131744654, si3.s(v4bVar6.O1))), ki6.M0(2131744655, null), new d1b(v4bVar6, (byte) 15)).k(true);
                break;
            case 18:
                ((v4b) this.b).G1((TL_stars.TL_payments_uniqueStarGift) this.c);
                break;
            case 19:
                de deVar = (de) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                deVar.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    if (tL_error == null || !"STARGIFT_ALREADY_BURNED".equalsIgnoreCase(tL_error.text)) {
                        zu2.u(null, 2131743439, m41.b0(S), R.raw.error, 36);
                        break;
                    } else {
                        zu2.u(null, 2131743438, m41.b0(S), R.raw.fire_on, 36);
                        break;
                    }
                }
                break;
            case 20:
                j5b j5bVar = (j5b) this.b;
                gw1 gw1Var = (gw1) this.c;
                rg0 rg0Var = j5bVar.b;
                if (rg0Var != null) {
                    try {
                        rg0Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    j5bVar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                    rg0 rg0Var2 = j5bVar.b;
                    if (rg0Var2 instanceof yd2) {
                        messageObject = ((yd2) rg0Var2).getPrimaryMessageObject();
                        if (messageObject != null) {
                            TLRPC.Message message = messageObject.k;
                            if (message != null && (tL_messageReactions2 = message.reactions) != null) {
                                arrayList = tL_messageReactions2.top_reactors;
                            }
                        }
                    } else if ((rg0Var2 instanceof lm1) && (messageObject = ((lm1) rg0Var2).getMessageObject()) != null) {
                        TLRPC.Message message2 = messageObject.k;
                        if (message2 != null && (tL_messageReactions = message2.reactions) != null) {
                            arrayList = tL_messageReactions.top_reactors;
                        }
                    }
                    ArrayList<TLRPC.MessageReactor> arrayList5 = arrayList;
                    e7b e7bVar = g7b.v(messageObject.K1, false).B;
                    if (e7bVar != null) {
                        e7bVar.b();
                    }
                    TLRPC.ChatFull chatFull = gw1Var.s8;
                    db7 db7Var2 = messageObject;
                    dab dabVar = new dab(j5bVar.getContext(), gw1Var.getCurrentAccount(), gw1Var.a(), gw1Var, db7Var2, arrayList5, chatFull == null || chatFull.paid_reactions_available, false, 0L, gw1Var.getResourceProvider());
                    db7Var2.f1();
                    rg0 rg0Var3 = j5bVar.b;
                    dabVar.L1 = gw1Var;
                    dabVar.M1 = rg0Var3;
                    dabVar.show();
                    break;
                }
                break;
            case 21:
                TLObject tLObject = (TLObject) this.b;
                kp9 kp9Var = (kp9) this.c;
                if (tLObject instanceof TL_stars.StarGifts) {
                    kp9Var.a((TL_stars.StarGifts) tLObject);
                    break;
                } else {
                    kp9Var.a(null);
                    break;
                }
            case 22:
                boolean[] zArr = (boolean[]) this.b;
                vmc vmcVar = (vmc) this.c;
                if (!zArr[0]) {
                    vmcVar.a("cancelled", 0L);
                    zArr[0] = true;
                    break;
                }
                break;
            case 23:
                x6b x6bVar = (x6b) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                ArrayList arrayList6 = x6bVar.l;
                int i4 = x6bVar.a;
                if (tLObject2 instanceof TL_stars.TL_payments_savedStarGifts) {
                    TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject2;
                    oj7.s1(i4).k4(tL_payments_savedStarGifts.users, false);
                    oj7.s1(i4).d4(tL_payments_savedStarGifts.chats, false);
                    if (tL_payments_savedStarGifts.gifts.size() > 0) {
                        TL_stars.SavedStarGift savedStarGift = tL_payments_savedStarGifts.gifts.get(0);
                        int i5 = 0;
                        while (i5 < arrayList6.size() && ((TL_stars.SavedStarGift) arrayList6.get(i5)).pinned_to_top) {
                            i5++;
                        }
                        arrayList6.add(i5, savedStarGift);
                        uv7.f(i4).k(uv7.J3, Long.valueOf(x6bVar.b), x6bVar);
                        break;
                    }
                }
                break;
            case 24:
                new m41(((vy0[]) this.b)[0].E, (cyb) this.c).Q(R.raw.copy, 36, ki6.M0(2131744507, null)).k(false);
                break;
            case 25:
                dab dabVar2 = (dab) this.b;
                e7b e7bVar2 = (e7b) this.c;
                dabVar2.J1 = true;
                dabVar2.z0(new c7b(e7bVar2, b2));
                bm.g3(new n9b(dabVar2, (byte) 1), 240L);
                break;
            case 26:
                u89 u89Var = (u89) this.b;
                hcb hcbVar = (hcb) this.c;
                pd3 pd3Var = ((jcb) u89Var.b).e;
                pd3Var.getClass();
                gn5 gn5Var = (gn5) pd3Var.b;
                o7f.p(gn5Var.k);
                bv5 bv5Var = hcbVar.e;
                HashSet hashSet = gn5Var.h;
                zu5 listIterator = bv5Var.listIterator(0);
                while (listIterator.hasNext()) {
                    fcb fcbVar = (fcb) listIterator.next();
                    String str4 = fcbVar.a;
                    gcb gcbVar = fcbVar.c;
                    String str5 = fcbVar.b;
                    if (hashSet.contains(str4) && !hashSet.contains(str5)) {
                        yu5 yu5Var = new yu5(i);
                        yu5 yu5Var2 = new yu5(i);
                        bv5 bv5Var2 = gn5Var.d;
                        fv5 fv5Var = gcbVar.c;
                        int size = bv5Var2.size();
                        int i6 = i2;
                        while (i6 < size) {
                            Object obj = bv5Var2.get(i6);
                            i6++;
                            int i7 = i2;
                            co5 co5Var = (co5) obj;
                            Uri uri = (Uri) co5Var.b.get(str4);
                            String str6 = co5Var.a.b;
                            uri.getClass();
                            if (fv5Var.containsKey(str6)) {
                                build = (Uri) fv5Var.get(str6);
                                build.getClass();
                            } else {
                                build = gn5.b(uri, gcbVar).build();
                            }
                            if (build != null) {
                                yu5Var.c(build);
                                yu5Var2.c(uri);
                            }
                            i2 = i7;
                        }
                        int i8 = i2;
                        gn5.d(fcbVar, gn5Var.e, yu5Var, yu5Var2);
                        gn5.d(fcbVar, gn5Var.f, yu5Var, yu5Var2);
                        gn5.d(fcbVar, gn5Var.g, yu5Var, yu5Var2);
                        hashSet.add(str5);
                        ekd ekdVar = gn5Var.b;
                        li9 f2 = yu5Var.f();
                        li9 f3 = yu5Var2.f();
                        HashMap hashMap = ((ie3) ekdVar.a).d;
                        o7f.p(f2.d == f3.d ? 1 : i8);
                        for (int i9 = i8; i9 < f2.d; i9++) {
                            he3 he3Var = (he3) hashMap.get(f3.get(i9));
                            he3Var.getClass();
                            Uri uri2 = (Uri) f2.get(i9);
                            he3Var.a.b.put(str5, uri2);
                            HashMap hashMap2 = he3Var.b;
                            ge3 ge3Var = (ge3) hashMap2.get(uri2);
                            if (ge3Var == null) {
                                hashMap2.put(uri2, new ge3(he3Var.d, uri2, str5));
                            } else {
                                ge3Var.b.add(str5);
                            }
                            hashMap.put(uri2, he3Var);
                        }
                        i2 = i8;
                        i = 4;
                    }
                }
                gn5Var.m = hcbVar.d;
                gn5Var.e(-9223372036854775807L);
                break;
            case 27:
                ldb ldbVar = (ldb) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                ldbVar.H = false;
                idb[] idbVarArr = (idb[]) arrayList7.toArray(new idb[0]);
                ldbVar.I = idbVarArr;
                if (idbVarArr.length > 0) {
                    ldbVar.c0.setScaleX(0.3f);
                    ldbVar.c0.setScaleY(0.3f);
                    ldbVar.c0.setAlpha(0.0f);
                    ldbVar.c0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).setInterpolator(f73.f).start();
                    break;
                }
                break;
            case 28:
                qdb qdbVar = (qdb) this.b;
                TLRPC.Document document = (TLRPC.Document) this.c;
                if (qdbVar.r.documents.isEmpty()) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = qdbVar.r;
                    if (tL_messages_stickerSet.set.thumb_document_id == document.id) {
                        tL_messages_stickerSet.documents.add(document);
                        qdbVar.d(qdbVar.r, qdbVar.f, qdbVar.s);
                        break;
                    }
                }
                break;
            default:
                ((StickersActivity) this.b).s0((qdb) this.c);
                break;
        }
    }

    public /* synthetic */ dra(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
