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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hra implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hra(a7b a7bVar, boolean[] zArr, jmc jmcVar) {
        this.a = (byte) 21;
        this.b = zArr;
        this.c = jmcVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:215:0x05d8  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x05e2  */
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
        xa7 messageObject;
        TLRPC.TL_messageReactions tL_messageReactions;
        TLRPC.TL_messageReactions tL_messageReactions2;
        Uri build;
        byte b2 = 3;
        byte b3 = 2;
        int i = 4;
        ArrayList<TLRPC.MessageReactor> arrayList = null;
        int i2 = 0;
        switch (this.a) {
            case 0:
                ira iraVar = (ira) this.b;
                String str = (String) this.c;
                if (!iraVar.w.w1[iraVar.r].a.isEmpty() && ((b = iraVar.r) == 1 || b == 4)) {
                    xa7 xa7Var = (xa7) o40.h(1, iraVar.w.w1[b].a);
                    int f1 = xa7Var.f1();
                    long B0 = xa7.B0(xa7Var.k);
                    nsa nsaVar = iraVar.w;
                    iraVar.F(f1, B0, nsaVar.m1 == nsaVar.y1.getUserConfig().e() ? xa7Var.Q1() : 0L, str);
                } else if (iraVar.r == 3) {
                    nsa nsaVar2 = iraVar.w;
                    iraVar.F(0, nsaVar2.m1, nsaVar2.G, str);
                }
                byte b4 = iraVar.r;
                if (b4 == 1 || b4 == 4) {
                    ArrayList arrayList2 = new ArrayList(iraVar.w.w1[iraVar.r].a);
                    iraVar.s++;
                    Utilities.g.b(new aq9((Object) iraVar, (Object) str, (Object) arrayList2, (byte) 28));
                    break;
                }
                break;
            case 1:
                ira iraVar2 = (ira) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                nsa nsaVar3 = iraVar2.w;
                boolean z3 = nsaVar3.Y0;
                gra[] graVarArr = nsaVar3.n0;
                if (z3) {
                    iraVar2.s--;
                    int b5 = iraVar2.b();
                    iraVar2.d = arrayList3;
                    int b6 = iraVar2.b();
                    if (iraVar2.s == 0 || b6 != 0) {
                        nsaVar3.E1(false);
                    }
                    for (int i3 = 0; i3 < graVarArr.length; i3++) {
                        gra graVar = graVarArr[i3];
                        if (graVar.F == iraVar2.r) {
                            if (iraVar2.s == 0 && b6 == 0) {
                                graVar.w.d.setText(fi6.M0(2131747813, "NoResult"));
                                graVarArr[i3].w.f.setVisibility(8);
                                graVarArr[i3].w.e(false, true);
                            } else if (b5 == 0) {
                                nsaVar3.j(graVar.h, 0, null);
                            }
                        }
                    }
                    iraVar2.f();
                    break;
                }
                break;
            case 2:
                pua puaVar = (pua) this.b;
                puaVar.b = ((TL_account.updateSimBindState) this.c).state;
                puaVar.c = (int) (System.currentTimeMillis() / 1000);
                break;
            case 3:
                hya hyaVar = (hya) this.b;
                DictationAsr.r0(hyaVar.a, (String) this.c);
                hyaVar.e();
                break;
            case 4:
                iya iyaVar = (iya) this.b;
                hya hyaVar2 = (hya) this.c;
                View view = hyaVar2.k0;
                View view2 = iyaVar.fragmentView;
                if ((view2 instanceof ViewGroup) && view != null) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    m15 m15Var = new m15(iyaVar.getParentActivity(), view, iyaVar.getResourceProvider(), new jpa(iyaVar, (byte) 4));
                    m15Var.M = bm.M(220.0f);
                    m15Var.n = bm.M(292.0f);
                    m15Var.L = 0;
                    m15Var.b0 = true;
                    int u0 = vxb.u0(vxb.A6, iyaVar.getResourceProvider());
                    String x0 = DictationAsr.x0(hyaVar2.h, hyaVar2.a);
                    for (String str2 : hyaVar2.j0) {
                        m15Var.a(new m7(iyaVar.getParentActivity(), xp3.R(str2), null, u0, str2.equals(x0)), 44, new hra(hyaVar2, str2, b2));
                    }
                    m15Var.setFocusableInTouchMode(true);
                    m15Var.setOnKeyListener(new iz1(m15Var, (byte) 4));
                    viewGroup.addView(m15Var, new FrameLayout.LayoutParams(-1, -1));
                    m15Var.requestFocus();
                    m15Var.g();
                    break;
                }
                break;
            case 5:
                e eVar = (e) this.b;
                new g0b(eVar.getContext(), eVar.getCurrentAccount(), eVar.getResourceProvider(), (y0) this.c).show();
                break;
            case 6:
                p4b p4bVar = (p4b) this.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.c;
                o40.w(fi6.a0(null, null, 2131749374, tL_starGiftUnique.title + " #" + tL_starGiftUnique.num), p4bVar.j(), R.raw.ic_delete, 36);
                break;
            case 7:
                p4b p4bVar2 = (p4b) this.b;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) this.c;
                al9 al9Var = p4bVar2.M2;
                if (al9Var != null) {
                    p4bVar2.dismiss();
                    TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) p4bVar2.n1();
                    em9 em9Var = al9Var.a;
                    ul9 ul9Var = em9Var.d;
                    if (tL_starGiftUnique2 != null && starGiftAttribute != null) {
                        g15 g15Var = em9Var.y;
                        if (g15Var != null) {
                            g15Var.x.q(tL_starGiftUnique2.gift_id);
                            em9Var.y.j();
                        }
                        ul9Var.k.clear();
                        ul9Var.l.clear();
                        ul9Var.m.clear();
                        ul9Var.v(null);
                        em9Var.M = null;
                        em9Var.O = null;
                        if (ul9Var.m() || !ul9Var.k(tL_starGiftUnique2.gift_id)) {
                            em9Var.M = starGiftAttribute;
                            em9Var.N = tL_starGiftUnique2.gift_id;
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(Long.valueOf(tL_starGiftUnique2.gift_id));
                            ul9Var.t(arrayList4);
                        } else {
                            if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
                                isEmpty = ul9Var.g.isEmpty();
                            } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
                                isEmpty = ul9Var.h.isEmpty();
                            } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
                                isEmpty = ul9Var.i.isEmpty();
                            } else {
                                z = false;
                                if (z) {
                                    em9Var.M = starGiftAttribute;
                                    em9Var.N = tL_starGiftUnique2.gift_id;
                                    ul9Var.r();
                                } else if (!em9Var.b0(starGiftAttribute)) {
                                    ul9Var.r();
                                }
                            }
                            z = !isEmpty;
                            if (z) {
                            }
                        }
                        em9Var.B0();
                        break;
                    }
                }
                break;
            case 8:
                Runnable[] runnableArr = (Runnable[]) this.b;
                ty5 ty5Var = (ty5) this.c;
                Runnable runnable = runnableArr[0];
                if (runnable != null) {
                    runnable.run();
                }
                ty5Var.a(0L);
                break;
            case 9:
                p4b p4bVar3 = (p4b) this.b;
                Long l = (Long) this.c;
                String str3 = (l.longValue() >= 0 || (M0 = ij7.s1(p4bVar3.a).M0(Long.valueOf(-l.longValue()))) == null) ? "" : M0.title;
                m41 j = p4bVar3.j();
                if (TextUtils.isEmpty(str3)) {
                    a0 = fi6.M0(2131749372, null);
                    z2 = true;
                } else {
                    z2 = true;
                    a0 = fi6.a0(null, null, 2131749373, str3);
                }
                e41 Q = j.Q(R.raw.contact_check, 36, bm.V2(a0));
                Q.u = z2;
                Q.j();
                break;
            case 10:
                ((p4b) this.b).q2((CharSequence) this.c);
                break;
            case 11:
                p4b p4bVar4 = (p4b) this.b;
                if (((a7b) this.c).e) {
                    p4bVar4.b2.setLoading(false);
                    p4bVar4.h1();
                    break;
                } else {
                    e41 Q2 = p4bVar4.j().Q(R.raw.error, 36, fi6.a0(null, null, 2131743436, "NO_BALANCE"));
                    Q2.u = true;
                    Q2.j();
                    break;
                }
            case 12:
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
            case 13:
                ij7.s1(((p4b) this.b).a).Z3((TLRPC.Updates) ((TLObject) this.c), false);
                break;
            case 14:
                ((p4b) this.b).j().g0((TLRPC.TL_error) this.c, false);
                break;
            case 15:
                p4b p4bVar5 = (p4b) this.b;
                ((boolean[]) this.c)[0] = true;
                p4bVar5.b2.setLoading(false);
                p4bVar5.h1();
                break;
            case 16:
                p4b p4bVar6 = (p4b) this.b;
                m41.b0((gw1) this.c).L(R.raw.gift, fi6.M0(2131744656, null), bm.V2(fi6.a0(null, null, 2131744654, ri3.s(p4bVar6.O1))), fi6.M0(2131744655, null), new x0b(p4bVar6, (byte) 15)).k(true);
                break;
            case 17:
                ((p4b) this.b).G1((TL_stars.TL_payments_uniqueStarGift) this.c);
                break;
            case 18:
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
            case 19:
                d5b d5bVar = (d5b) this.b;
                gw1 gw1Var = (gw1) this.c;
                rg0 rg0Var = d5bVar.b;
                if (rg0Var != null) {
                    try {
                        rg0Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    d5bVar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                    rg0 rg0Var2 = d5bVar.b;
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
                    y6b y6bVar = a7b.v(messageObject.K1, false).B;
                    if (y6bVar != null) {
                        y6bVar.b();
                    }
                    TLRPC.ChatFull chatFull = gw1Var.s8;
                    xa7 xa7Var2 = messageObject;
                    x9b x9bVar = new x9b(d5bVar.getContext(), gw1Var.getCurrentAccount(), gw1Var.a(), gw1Var, xa7Var2, arrayList5, chatFull == null || chatFull.paid_reactions_available, false, 0L, gw1Var.getResourceProvider());
                    xa7Var2.f1();
                    rg0 rg0Var3 = d5bVar.b;
                    x9bVar.L1 = gw1Var;
                    x9bVar.M1 = rg0Var3;
                    x9bVar.show();
                    break;
                }
                break;
            case 20:
                TLObject tLObject = (TLObject) this.b;
                kq9 kq9Var = (kq9) this.c;
                if (tLObject instanceof TL_stars.StarGifts) {
                    kq9Var.a((TL_stars.StarGifts) tLObject);
                    break;
                } else {
                    kq9Var.a(null);
                    break;
                }
            case 21:
                boolean[] zArr = (boolean[]) this.b;
                jmc jmcVar = (jmc) this.c;
                if (!zArr[0]) {
                    jmcVar.a("cancelled", 0L);
                    zArr[0] = true;
                    break;
                }
                break;
            case 22:
                r6b r6bVar = (r6b) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                ArrayList arrayList6 = r6bVar.l;
                int i4 = r6bVar.a;
                if (tLObject2 instanceof TL_stars.TL_payments_savedStarGifts) {
                    TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject2;
                    ij7.s1(i4).k4(tL_payments_savedStarGifts.users, false);
                    ij7.s1(i4).d4(tL_payments_savedStarGifts.chats, false);
                    if (tL_payments_savedStarGifts.gifts.size() > 0) {
                        TL_stars.SavedStarGift savedStarGift = tL_payments_savedStarGifts.gifts.get(0);
                        int i5 = 0;
                        while (i5 < arrayList6.size() && ((TL_stars.SavedStarGift) arrayList6.get(i5)).pinned_to_top) {
                            i5++;
                        }
                        arrayList6.add(i5, savedStarGift);
                        ov7.f(i4).k(ov7.J3, Long.valueOf(r6bVar.b), r6bVar);
                        break;
                    }
                }
                break;
            case 23:
                new m41(((vy0[]) this.b)[0].E, (rxb) this.c).Q(R.raw.copy, 36, fi6.M0(2131744507, null)).k(false);
                break;
            case 24:
                x9b x9bVar2 = (x9b) this.b;
                y6b y6bVar2 = (y6b) this.c;
                x9bVar2.J1 = true;
                x9bVar2.z0(new w6b(y6bVar2, b3));
                bm.g3(new h9b(x9bVar2, (byte) 1), 240L);
                break;
            case 25:
                o89 o89Var = (o89) this.b;
                bcb bcbVar = (bcb) this.c;
                pd3 pd3Var = ((dcb) o89Var.b).e;
                pd3Var.getClass();
                bn5 bn5Var = (bn5) pd3Var.b;
                a7f.p(bn5Var.k);
                wu5 wu5Var = bcbVar.e;
                HashSet hashSet = bn5Var.h;
                uu5 listIterator = wu5Var.listIterator(0);
                while (listIterator.hasNext()) {
                    zbb zbbVar = (zbb) listIterator.next();
                    String str4 = zbbVar.a;
                    acb acbVar = zbbVar.c;
                    String str5 = zbbVar.b;
                    if (hashSet.contains(str4) && !hashSet.contains(str5)) {
                        tu5 tu5Var = new tu5(i);
                        tu5 tu5Var2 = new tu5(i);
                        wu5 wu5Var2 = bn5Var.d;
                        av5 av5Var = acbVar.c;
                        int size = wu5Var2.size();
                        int i6 = i2;
                        while (i6 < size) {
                            Object obj = wu5Var2.get(i6);
                            i6++;
                            int i7 = i2;
                            xn5 xn5Var = (xn5) obj;
                            Uri uri = (Uri) xn5Var.b.get(str4);
                            String str6 = xn5Var.a.b;
                            uri.getClass();
                            if (av5Var.containsKey(str6)) {
                                build = (Uri) av5Var.get(str6);
                                build.getClass();
                            } else {
                                build = bn5.b(uri, acbVar).build();
                            }
                            if (build != null) {
                                tu5Var.c(build);
                                tu5Var2.c(uri);
                            }
                            i2 = i7;
                        }
                        int i8 = i2;
                        bn5.d(zbbVar, bn5Var.e, tu5Var, tu5Var2);
                        bn5.d(zbbVar, bn5Var.f, tu5Var, tu5Var2);
                        bn5.d(zbbVar, bn5Var.g, tu5Var, tu5Var2);
                        hashSet.add(str5);
                        rjd rjdVar = bn5Var.b;
                        fi9 f2 = tu5Var.f();
                        fi9 f3 = tu5Var2.f();
                        HashMap hashMap = ((ie3) rjdVar.a).d;
                        a7f.p(f2.d == f3.d ? 1 : i8);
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
                bn5Var.m = bcbVar.d;
                bn5Var.e(-9223372036854775807L);
                break;
            case 26:
                fdb fdbVar = (fdb) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                fdbVar.H = false;
                cdb[] cdbVarArr = (cdb[]) arrayList7.toArray(new cdb[0]);
                fdbVar.I = cdbVarArr;
                if (cdbVarArr.length > 0) {
                    fdbVar.c0.setScaleX(0.3f);
                    fdbVar.c0.setScaleY(0.3f);
                    fdbVar.c0.setAlpha(0.0f);
                    fdbVar.c0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).setInterpolator(f73.f).start();
                    break;
                }
                break;
            case 27:
                kdb kdbVar = (kdb) this.b;
                TLRPC.Document document = (TLRPC.Document) this.c;
                if (kdbVar.r.documents.isEmpty()) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = kdbVar.r;
                    if (tL_messages_stickerSet.set.thumb_document_id == document.id) {
                        tL_messages_stickerSet.documents.add(document);
                        kdbVar.d(kdbVar.r, kdbVar.f, kdbVar.s);
                        break;
                    }
                }
                break;
            case 28:
                ((StickersActivity) this.b).s0((kdb) this.c);
                break;
            default:
                TLObject tLObject3 = (TLObject) this.b;
                TLRPC.Document document2 = (TLRPC.Document) this.c;
                ov7 f4 = ov7.f(wkc.t0);
                Boolean bool = Boolean.FALSE;
                f4.m(ov7.v3, bool, tLObject3, document2, null, bool);
                break;
        }
    }

    public /* synthetic */ hra(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
