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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ara implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ara(d7b d7bVar, boolean[] zArr, qmc qmcVar) {
        this.a = (byte) 22;
        this.b = zArr;
        this.c = qmcVar;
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
        ab7 messageObject;
        TLRPC.TL_messageReactions tL_messageReactions;
        TLRPC.TL_messageReactions tL_messageReactions2;
        Uri build;
        byte b2 = 2;
        int i = 4;
        ArrayList<TLRPC.MessageReactor> arrayList = null;
        int i2 = 0;
        switch (this.a) {
            case 0:
                m41.b0(((bra) this.b).f.y1).Q(R.raw.contact_check, 36, hi6.a0(null, null, 2131742293, ((TLRPC.Chat) this.c).title)).k(true);
                break;
            case 1:
                lra lraVar = (lra) this.b;
                String str = (String) this.c;
                if (!lraVar.w.w1[lraVar.r].a.isEmpty() && ((b = lraVar.r) == 1 || b == 4)) {
                    ab7 ab7Var = (ab7) o40.h(1, lraVar.w.w1[b].a);
                    int f1 = ab7Var.f1();
                    long B0 = ab7.B0(ab7Var.k);
                    qsa qsaVar = lraVar.w;
                    lraVar.F(f1, B0, qsaVar.m1 == qsaVar.y1.getUserConfig().e() ? ab7Var.Q1() : 0L, str);
                } else if (lraVar.r == 3) {
                    qsa qsaVar2 = lraVar.w;
                    lraVar.F(0, qsaVar2.m1, qsaVar2.G, str);
                }
                byte b3 = lraVar.r;
                if (b3 == 1 || b3 == 4) {
                    ArrayList arrayList2 = new ArrayList(lraVar.w.w1[lraVar.r].a);
                    lraVar.s++;
                    Utilities.g.b(new eq9((Object) lraVar, (Object) str, (Object) arrayList2, (byte) 28));
                    break;
                }
                break;
            case 2:
                lra lraVar2 = (lra) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                qsa qsaVar3 = lraVar2.w;
                boolean z3 = qsaVar3.Y0;
                kra[] kraVarArr = qsaVar3.n0;
                if (z3) {
                    lraVar2.s--;
                    int b4 = lraVar2.b();
                    lraVar2.d = arrayList3;
                    int b5 = lraVar2.b();
                    if (lraVar2.s == 0 || b5 != 0) {
                        qsaVar3.E1(false);
                    }
                    for (int i3 = 0; i3 < kraVarArr.length; i3++) {
                        kra kraVar = kraVarArr[i3];
                        if (kraVar.F == lraVar2.r) {
                            if (lraVar2.s == 0 && b5 == 0) {
                                kraVar.w.d.setText(hi6.M0(2131747813, "NoResult"));
                                kraVarArr[i3].w.f.setVisibility(8);
                                kraVarArr[i3].w.e(false, true);
                            } else if (b4 == 0) {
                                qsaVar3.j(kraVar.h, 0, null);
                            }
                        }
                    }
                    lraVar2.f();
                    break;
                }
                break;
            case 3:
                sua suaVar = (sua) this.b;
                suaVar.b = ((TL_account.updateSimBindState) this.c).state;
                suaVar.c = (int) (System.currentTimeMillis() / 1000);
                break;
            case 4:
                kya kyaVar = (kya) this.b;
                DictationAsr.t0(kyaVar.a, (String) this.c);
                kyaVar.f();
                break;
            case 5:
                lya lyaVar = (lya) this.b;
                kya kyaVar2 = (kya) this.c;
                View view = kyaVar2.v0;
                View view2 = lyaVar.fragmentView;
                if ((view2 instanceof ViewGroup) && view != null) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    o15 o15Var = new o15(lyaVar.getParentActivity(), view, lyaVar.getResourceProvider(), new mpa(lyaVar, (byte) 4));
                    o15Var.M = bm.M(220.0f);
                    o15Var.n = bm.M(292.0f);
                    o15Var.L = 0;
                    o15Var.b0 = true;
                    int u0 = cyb.u0(cyb.A6, lyaVar.getResourceProvider());
                    String z0 = DictationAsr.z0(kyaVar2.I, kyaVar2.a);
                    for (String str2 : kyaVar2.u0) {
                        o15Var.a(new m7(lyaVar.getParentActivity(), zp3.R(str2), null, u0, str2.equals(z0)), 44, new ara((Object) kyaVar2, (Object) str2, (byte) 4));
                    }
                    o15Var.setFocusableInTouchMode(true);
                    o15Var.setOnKeyListener(new iz1(o15Var, (byte) 4));
                    viewGroup.addView(o15Var, new FrameLayout.LayoutParams(-1, -1));
                    o15Var.requestFocus();
                    o15Var.g();
                    break;
                }
                break;
            case 6:
                e eVar = (e) this.b;
                new j0b(eVar.getContext(), eVar.getCurrentAccount(), eVar.getResourceProvider(), (y0) this.c).show();
                break;
            case 7:
                s4b s4bVar = (s4b) this.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.c;
                o40.w(hi6.a0(null, null, 2131749374, tL_starGiftUnique.title + " #" + tL_starGiftUnique.num), s4bVar.j(), R.raw.ic_delete, 36);
                break;
            case 8:
                s4b s4bVar2 = (s4b) this.b;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) this.c;
                dl9 dl9Var = s4bVar2.M2;
                if (dl9Var != null) {
                    s4bVar2.dismiss();
                    TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) s4bVar2.n1();
                    hm9 hm9Var = dl9Var.a;
                    xl9 xl9Var = hm9Var.d;
                    if (tL_starGiftUnique2 != null && starGiftAttribute != null) {
                        i15 i15Var = hm9Var.y;
                        if (i15Var != null) {
                            i15Var.x.q(tL_starGiftUnique2.gift_id);
                            hm9Var.y.j();
                        }
                        xl9Var.k.clear();
                        xl9Var.l.clear();
                        xl9Var.m.clear();
                        xl9Var.v(null);
                        hm9Var.M = null;
                        hm9Var.O = null;
                        if (xl9Var.m() || !xl9Var.k(tL_starGiftUnique2.gift_id)) {
                            hm9Var.M = starGiftAttribute;
                            hm9Var.N = tL_starGiftUnique2.gift_id;
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(Long.valueOf(tL_starGiftUnique2.gift_id));
                            xl9Var.t(arrayList4);
                        } else {
                            if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
                                isEmpty = xl9Var.g.isEmpty();
                            } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
                                isEmpty = xl9Var.h.isEmpty();
                            } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
                                isEmpty = xl9Var.i.isEmpty();
                            } else {
                                z = false;
                                if (z) {
                                    hm9Var.M = starGiftAttribute;
                                    hm9Var.N = tL_starGiftUnique2.gift_id;
                                    xl9Var.r();
                                } else if (!hm9Var.b0(starGiftAttribute)) {
                                    xl9Var.r();
                                }
                            }
                            z = !isEmpty;
                            if (z) {
                            }
                        }
                        hm9Var.B0();
                        break;
                    }
                }
                break;
            case 9:
                Runnable[] runnableArr = (Runnable[]) this.b;
                vy5 vy5Var = (vy5) this.c;
                Runnable runnable = runnableArr[0];
                if (runnable != null) {
                    runnable.run();
                }
                vy5Var.a(0L);
                break;
            case 10:
                s4b s4bVar3 = (s4b) this.b;
                Long l = (Long) this.c;
                String str3 = (l.longValue() >= 0 || (M0 = lj7.s1(s4bVar3.a).M0(Long.valueOf(-l.longValue()))) == null) ? "" : M0.title;
                m41 j = s4bVar3.j();
                if (TextUtils.isEmpty(str3)) {
                    a0 = hi6.M0(2131749372, null);
                    z2 = true;
                } else {
                    z2 = true;
                    a0 = hi6.a0(null, null, 2131749373, str3);
                }
                e41 Q = j.Q(R.raw.contact_check, 36, bm.V2(a0));
                Q.u = z2;
                Q.j();
                break;
            case 11:
                ((s4b) this.b).q2((CharSequence) this.c);
                break;
            case 12:
                s4b s4bVar4 = (s4b) this.b;
                if (((d7b) this.c).e) {
                    s4bVar4.b2.setLoading(false);
                    s4bVar4.h1();
                    break;
                } else {
                    e41 Q2 = s4bVar4.j().Q(R.raw.error, 36, hi6.a0(null, null, 2131743436, "NO_BALANCE"));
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
                lj7.s1(((s4b) this.b).a).Z3((TLRPC.Updates) ((TLObject) this.c), false);
                break;
            case 15:
                ((s4b) this.b).j().g0((TLRPC.TL_error) this.c, false);
                break;
            case 16:
                s4b s4bVar5 = (s4b) this.b;
                ((boolean[]) this.c)[0] = true;
                s4bVar5.b2.setLoading(false);
                s4bVar5.h1();
                break;
            case 17:
                s4b s4bVar6 = (s4b) this.b;
                m41.b0((gw1) this.c).L(R.raw.gift, hi6.M0(2131744656, null), bm.V2(hi6.a0(null, null, 2131744654, si3.s(s4bVar6.O1))), hi6.M0(2131744655, null), new a1b(s4bVar6, (byte) 15)).k(true);
                break;
            case 18:
                ((s4b) this.b).G1((TL_stars.TL_payments_uniqueStarGift) this.c);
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
                g5b g5bVar = (g5b) this.b;
                gw1 gw1Var = (gw1) this.c;
                rg0 rg0Var = g5bVar.b;
                if (rg0Var != null) {
                    try {
                        rg0Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    g5bVar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                    rg0 rg0Var2 = g5bVar.b;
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
                    b7b b7bVar = d7b.v(messageObject.K1, false).B;
                    if (b7bVar != null) {
                        b7bVar.b();
                    }
                    TLRPC.ChatFull chatFull = gw1Var.s8;
                    ab7 ab7Var2 = messageObject;
                    aab aabVar = new aab(g5bVar.getContext(), gw1Var.getCurrentAccount(), gw1Var.a(), gw1Var, ab7Var2, arrayList5, chatFull == null || chatFull.paid_reactions_available, false, 0L, gw1Var.getResourceProvider());
                    ab7Var2.f1();
                    rg0 rg0Var3 = g5bVar.b;
                    aabVar.L1 = gw1Var;
                    aabVar.M1 = rg0Var3;
                    aabVar.show();
                    break;
                }
                break;
            case 21:
                TLObject tLObject = (TLObject) this.b;
                hp9 hp9Var = (hp9) this.c;
                if (tLObject instanceof TL_stars.StarGifts) {
                    hp9Var.a((TL_stars.StarGifts) tLObject);
                    break;
                } else {
                    hp9Var.a(null);
                    break;
                }
            case 22:
                boolean[] zArr = (boolean[]) this.b;
                qmc qmcVar = (qmc) this.c;
                if (!zArr[0]) {
                    qmcVar.a("cancelled", 0L);
                    zArr[0] = true;
                    break;
                }
                break;
            case 23:
                u6b u6bVar = (u6b) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                ArrayList arrayList6 = u6bVar.l;
                int i4 = u6bVar.a;
                if (tLObject2 instanceof TL_stars.TL_payments_savedStarGifts) {
                    TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject2;
                    lj7.s1(i4).k4(tL_payments_savedStarGifts.users, false);
                    lj7.s1(i4).d4(tL_payments_savedStarGifts.chats, false);
                    if (tL_payments_savedStarGifts.gifts.size() > 0) {
                        TL_stars.SavedStarGift savedStarGift = tL_payments_savedStarGifts.gifts.get(0);
                        int i5 = 0;
                        while (i5 < arrayList6.size() && ((TL_stars.SavedStarGift) arrayList6.get(i5)).pinned_to_top) {
                            i5++;
                        }
                        arrayList6.add(i5, savedStarGift);
                        rv7.f(i4).k(rv7.J3, Long.valueOf(u6bVar.b), u6bVar);
                        break;
                    }
                }
                break;
            case 24:
                new m41(((vy0[]) this.b)[0].E, (yxb) this.c).Q(R.raw.copy, 36, hi6.M0(2131744507, null)).k(false);
                break;
            case 25:
                aab aabVar2 = (aab) this.b;
                b7b b7bVar2 = (b7b) this.c;
                aabVar2.J1 = true;
                aabVar2.z0(new z6b(b7bVar2, b2));
                bm.g3(new k9b(aabVar2, (byte) 1), 240L);
                break;
            case 26:
                r89 r89Var = (r89) this.b;
                ecb ecbVar = (ecb) this.c;
                pd3 pd3Var = ((gcb) r89Var.b).e;
                pd3Var.getClass();
                dn5 dn5Var = (dn5) pd3Var.b;
                k7f.p(dn5Var.k);
                yu5 yu5Var = ecbVar.e;
                HashSet hashSet = dn5Var.h;
                wu5 listIterator = yu5Var.listIterator(0);
                while (listIterator.hasNext()) {
                    ccb ccbVar = (ccb) listIterator.next();
                    String str4 = ccbVar.a;
                    dcb dcbVar = ccbVar.c;
                    String str5 = ccbVar.b;
                    if (hashSet.contains(str4) && !hashSet.contains(str5)) {
                        vu5 vu5Var = new vu5(i);
                        vu5 vu5Var2 = new vu5(i);
                        yu5 yu5Var2 = dn5Var.d;
                        cv5 cv5Var = dcbVar.c;
                        int size = yu5Var2.size();
                        int i6 = i2;
                        while (i6 < size) {
                            Object obj = yu5Var2.get(i6);
                            i6++;
                            int i7 = i2;
                            zn5 zn5Var = (zn5) obj;
                            Uri uri = (Uri) zn5Var.b.get(str4);
                            String str6 = zn5Var.a.b;
                            uri.getClass();
                            if (cv5Var.containsKey(str6)) {
                                build = (Uri) cv5Var.get(str6);
                                build.getClass();
                            } else {
                                build = dn5.b(uri, dcbVar).build();
                            }
                            if (build != null) {
                                vu5Var.c(build);
                                vu5Var2.c(uri);
                            }
                            i2 = i7;
                        }
                        int i8 = i2;
                        dn5.d(ccbVar, dn5Var.e, vu5Var, vu5Var2);
                        dn5.d(ccbVar, dn5Var.f, vu5Var, vu5Var2);
                        dn5.d(ccbVar, dn5Var.g, vu5Var, vu5Var2);
                        hashSet.add(str5);
                        akd akdVar = dn5Var.b;
                        ii9 f2 = vu5Var.f();
                        ii9 f3 = vu5Var2.f();
                        HashMap hashMap = ((ie3) akdVar.a).d;
                        k7f.p(f2.d == f3.d ? 1 : i8);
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
                dn5Var.m = ecbVar.d;
                dn5Var.e(-9223372036854775807L);
                break;
            case 27:
                idb idbVar = (idb) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                idbVar.H = false;
                fdb[] fdbVarArr = (fdb[]) arrayList7.toArray(new fdb[0]);
                idbVar.I = fdbVarArr;
                if (fdbVarArr.length > 0) {
                    idbVar.c0.setScaleX(0.3f);
                    idbVar.c0.setScaleY(0.3f);
                    idbVar.c0.setAlpha(0.0f);
                    idbVar.c0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).setInterpolator(f73.f).start();
                    break;
                }
                break;
            case 28:
                ndb ndbVar = (ndb) this.b;
                TLRPC.Document document = (TLRPC.Document) this.c;
                if (ndbVar.r.documents.isEmpty()) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = ndbVar.r;
                    if (tL_messages_stickerSet.set.thumb_document_id == document.id) {
                        tL_messages_stickerSet.documents.add(document);
                        ndbVar.d(ndbVar.r, ndbVar.f, ndbVar.s);
                        break;
                    }
                }
                break;
            default:
                ((StickersActivity) this.b).s0((ndb) this.c);
                break;
        }
    }

    public /* synthetic */ ara(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
