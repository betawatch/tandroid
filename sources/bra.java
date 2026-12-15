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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bra implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ bra(e7b e7bVar, boolean[] zArr, smc smcVar) {
        this.a = (byte) 22;
        this.b = zArr;
        this.c = smcVar;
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
        bb7 messageObject;
        TLRPC.TL_messageReactions tL_messageReactions;
        TLRPC.TL_messageReactions tL_messageReactions2;
        Uri build;
        byte b2 = 2;
        int i = 4;
        ArrayList<TLRPC.MessageReactor> arrayList = null;
        int i2 = 0;
        switch (this.a) {
            case 0:
                m41.b0(((cra) this.b).f.y1).Q(R.raw.contact_check, 36, ii6.a0(null, null, 2131742293, ((TLRPC.Chat) this.c).title)).k(true);
                break;
            case 1:
                mra mraVar = (mra) this.b;
                String str = (String) this.c;
                if (!mraVar.w.w1[mraVar.r].a.isEmpty() && ((b = mraVar.r) == 1 || b == 4)) {
                    bb7 bb7Var = (bb7) o40.h(1, mraVar.w.w1[b].a);
                    int f1 = bb7Var.f1();
                    long B0 = bb7.B0(bb7Var.k);
                    rsa rsaVar = mraVar.w;
                    mraVar.F(f1, B0, rsaVar.m1 == rsaVar.y1.getUserConfig().e() ? bb7Var.Q1() : 0L, str);
                } else if (mraVar.r == 3) {
                    rsa rsaVar2 = mraVar.w;
                    mraVar.F(0, rsaVar2.m1, rsaVar2.G, str);
                }
                byte b3 = mraVar.r;
                if (b3 == 1 || b3 == 4) {
                    ArrayList arrayList2 = new ArrayList(mraVar.w.w1[mraVar.r].a);
                    mraVar.s++;
                    Utilities.g.b(new fq9((Object) mraVar, (Object) str, (Object) arrayList2, (byte) 28));
                    break;
                }
                break;
            case 2:
                mra mraVar2 = (mra) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                rsa rsaVar3 = mraVar2.w;
                boolean z3 = rsaVar3.Y0;
                lra[] lraVarArr = rsaVar3.n0;
                if (z3) {
                    mraVar2.s--;
                    int b4 = mraVar2.b();
                    mraVar2.d = arrayList3;
                    int b5 = mraVar2.b();
                    if (mraVar2.s == 0 || b5 != 0) {
                        rsaVar3.E1(false);
                    }
                    for (int i3 = 0; i3 < lraVarArr.length; i3++) {
                        lra lraVar = lraVarArr[i3];
                        if (lraVar.F == mraVar2.r) {
                            if (mraVar2.s == 0 && b5 == 0) {
                                lraVar.w.d.setText(ii6.M0(2131747813, "NoResult"));
                                lraVarArr[i3].w.f.setVisibility(8);
                                lraVarArr[i3].w.e(false, true);
                            } else if (b4 == 0) {
                                rsaVar3.j(lraVar.h, 0, null);
                            }
                        }
                    }
                    mraVar2.f();
                    break;
                }
                break;
            case 3:
                tua tuaVar = (tua) this.b;
                tuaVar.b = ((TL_account.updateSimBindState) this.c).state;
                tuaVar.c = (int) (System.currentTimeMillis() / 1000);
                break;
            case 4:
                lya lyaVar = (lya) this.b;
                DictationAsr.u0(lyaVar.a, (String) this.c);
                lyaVar.f();
                break;
            case 5:
                mya myaVar = (mya) this.b;
                lya lyaVar2 = (lya) this.c;
                View view = lyaVar2.v0;
                View view2 = myaVar.fragmentView;
                if ((view2 instanceof ViewGroup) && view != null) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    p15 p15Var = new p15(myaVar.getParentActivity(), view, myaVar.getResourceProvider(), new npa(myaVar, (byte) 4));
                    p15Var.M = bm.M(220.0f);
                    p15Var.n = bm.M(292.0f);
                    p15Var.L = 0;
                    p15Var.b0 = true;
                    int u0 = eyb.u0(eyb.A6, myaVar.getResourceProvider());
                    String A0 = DictationAsr.A0(lyaVar2.I, lyaVar2.a);
                    for (String str2 : lyaVar2.u0) {
                        p15Var.a(new m7(myaVar.getParentActivity(), zp3.R(str2), null, u0, str2.equals(A0)), 44, new bra((Object) lyaVar2, (Object) str2, (byte) 4));
                    }
                    p15Var.setFocusableInTouchMode(true);
                    p15Var.setOnKeyListener(new iz1(p15Var, (byte) 4));
                    viewGroup.addView(p15Var, new FrameLayout.LayoutParams(-1, -1));
                    p15Var.requestFocus();
                    p15Var.g();
                    break;
                }
                break;
            case 6:
                e eVar = (e) this.b;
                new k0b(eVar.getContext(), eVar.getCurrentAccount(), eVar.getResourceProvider(), (y0) this.c).show();
                break;
            case 7:
                t4b t4bVar = (t4b) this.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.c;
                o40.w(ii6.a0(null, null, 2131749374, tL_starGiftUnique.title + " #" + tL_starGiftUnique.num), t4bVar.j(), R.raw.ic_delete, 36);
                break;
            case 8:
                t4b t4bVar2 = (t4b) this.b;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) this.c;
                el9 el9Var = t4bVar2.M2;
                if (el9Var != null) {
                    t4bVar2.dismiss();
                    TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) t4bVar2.n1();
                    im9 im9Var = el9Var.a;
                    yl9 yl9Var = im9Var.d;
                    if (tL_starGiftUnique2 != null && starGiftAttribute != null) {
                        j15 j15Var = im9Var.y;
                        if (j15Var != null) {
                            j15Var.x.q(tL_starGiftUnique2.gift_id);
                            im9Var.y.j();
                        }
                        yl9Var.k.clear();
                        yl9Var.l.clear();
                        yl9Var.m.clear();
                        yl9Var.v(null);
                        im9Var.M = null;
                        im9Var.O = null;
                        if (yl9Var.m() || !yl9Var.k(tL_starGiftUnique2.gift_id)) {
                            im9Var.M = starGiftAttribute;
                            im9Var.N = tL_starGiftUnique2.gift_id;
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(Long.valueOf(tL_starGiftUnique2.gift_id));
                            yl9Var.t(arrayList4);
                        } else {
                            if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
                                isEmpty = yl9Var.g.isEmpty();
                            } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
                                isEmpty = yl9Var.h.isEmpty();
                            } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
                                isEmpty = yl9Var.i.isEmpty();
                            } else {
                                z = false;
                                if (z) {
                                    im9Var.M = starGiftAttribute;
                                    im9Var.N = tL_starGiftUnique2.gift_id;
                                    yl9Var.r();
                                } else if (!im9Var.b0(starGiftAttribute)) {
                                    yl9Var.r();
                                }
                            }
                            z = !isEmpty;
                            if (z) {
                            }
                        }
                        im9Var.B0();
                        break;
                    }
                }
                break;
            case 9:
                Runnable[] runnableArr = (Runnable[]) this.b;
                wy5 wy5Var = (wy5) this.c;
                Runnable runnable = runnableArr[0];
                if (runnable != null) {
                    runnable.run();
                }
                wy5Var.a(0L);
                break;
            case 10:
                t4b t4bVar3 = (t4b) this.b;
                Long l = (Long) this.c;
                String str3 = (l.longValue() >= 0 || (M0 = mj7.s1(t4bVar3.a).M0(Long.valueOf(-l.longValue()))) == null) ? "" : M0.title;
                m41 j = t4bVar3.j();
                if (TextUtils.isEmpty(str3)) {
                    a0 = ii6.M0(2131749372, null);
                    z2 = true;
                } else {
                    z2 = true;
                    a0 = ii6.a0(null, null, 2131749373, str3);
                }
                e41 Q = j.Q(R.raw.contact_check, 36, bm.V2(a0));
                Q.u = z2;
                Q.j();
                break;
            case 11:
                ((t4b) this.b).q2((CharSequence) this.c);
                break;
            case 12:
                t4b t4bVar4 = (t4b) this.b;
                if (((e7b) this.c).e) {
                    t4bVar4.b2.setLoading(false);
                    t4bVar4.h1();
                    break;
                } else {
                    e41 Q2 = t4bVar4.j().Q(R.raw.error, 36, ii6.a0(null, null, 2131743436, "NO_BALANCE"));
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
                mj7.s1(((t4b) this.b).a).Z3((TLRPC.Updates) ((TLObject) this.c), false);
                break;
            case 15:
                ((t4b) this.b).j().g0((TLRPC.TL_error) this.c, false);
                break;
            case 16:
                t4b t4bVar5 = (t4b) this.b;
                ((boolean[]) this.c)[0] = true;
                t4bVar5.b2.setLoading(false);
                t4bVar5.h1();
                break;
            case 17:
                t4b t4bVar6 = (t4b) this.b;
                m41.b0((gw1) this.c).L(R.raw.gift, ii6.M0(2131744656, null), bm.V2(ii6.a0(null, null, 2131744654, si3.s(t4bVar6.O1))), ii6.M0(2131744655, null), new b1b(t4bVar6, (byte) 15)).k(true);
                break;
            case 18:
                ((t4b) this.b).G1((TL_stars.TL_payments_uniqueStarGift) this.c);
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
                h5b h5bVar = (h5b) this.b;
                gw1 gw1Var = (gw1) this.c;
                rg0 rg0Var = h5bVar.b;
                if (rg0Var != null) {
                    try {
                        rg0Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    h5bVar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                    rg0 rg0Var2 = h5bVar.b;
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
                    c7b c7bVar = e7b.v(messageObject.K1, false).B;
                    if (c7bVar != null) {
                        c7bVar.b();
                    }
                    TLRPC.ChatFull chatFull = gw1Var.s8;
                    bb7 bb7Var2 = messageObject;
                    bab babVar = new bab(h5bVar.getContext(), gw1Var.getCurrentAccount(), gw1Var.a(), gw1Var, bb7Var2, arrayList5, chatFull == null || chatFull.paid_reactions_available, false, 0L, gw1Var.getResourceProvider());
                    bb7Var2.f1();
                    rg0 rg0Var3 = h5bVar.b;
                    babVar.L1 = gw1Var;
                    babVar.M1 = rg0Var3;
                    babVar.show();
                    break;
                }
                break;
            case 21:
                TLObject tLObject = (TLObject) this.b;
                ip9 ip9Var = (ip9) this.c;
                if (tLObject instanceof TL_stars.StarGifts) {
                    ip9Var.a((TL_stars.StarGifts) tLObject);
                    break;
                } else {
                    ip9Var.a(null);
                    break;
                }
            case 22:
                boolean[] zArr = (boolean[]) this.b;
                smc smcVar = (smc) this.c;
                if (!zArr[0]) {
                    smcVar.a("cancelled", 0L);
                    zArr[0] = true;
                    break;
                }
                break;
            case 23:
                v6b v6bVar = (v6b) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                ArrayList arrayList6 = v6bVar.l;
                int i4 = v6bVar.a;
                if (tLObject2 instanceof TL_stars.TL_payments_savedStarGifts) {
                    TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject2;
                    mj7.s1(i4).k4(tL_payments_savedStarGifts.users, false);
                    mj7.s1(i4).d4(tL_payments_savedStarGifts.chats, false);
                    if (tL_payments_savedStarGifts.gifts.size() > 0) {
                        TL_stars.SavedStarGift savedStarGift = tL_payments_savedStarGifts.gifts.get(0);
                        int i5 = 0;
                        while (i5 < arrayList6.size() && ((TL_stars.SavedStarGift) arrayList6.get(i5)).pinned_to_top) {
                            i5++;
                        }
                        arrayList6.add(i5, savedStarGift);
                        sv7.f(i4).k(sv7.J3, Long.valueOf(v6bVar.b), v6bVar);
                        break;
                    }
                }
                break;
            case 24:
                new m41(((vy0[]) this.b)[0].E, (ayb) this.c).Q(R.raw.copy, 36, ii6.M0(2131744507, null)).k(false);
                break;
            case 25:
                bab babVar2 = (bab) this.b;
                c7b c7bVar2 = (c7b) this.c;
                babVar2.J1 = true;
                babVar2.z0(new a7b(c7bVar2, b2));
                bm.g3(new l9b(babVar2, (byte) 1), 240L);
                break;
            case 26:
                s89 s89Var = (s89) this.b;
                fcb fcbVar = (fcb) this.c;
                pd3 pd3Var = ((hcb) s89Var.b).e;
                pd3Var.getClass();
                en5 en5Var = (en5) pd3Var.b;
                m7f.p(en5Var.k);
                zu5 zu5Var = fcbVar.e;
                HashSet hashSet = en5Var.h;
                xu5 listIterator = zu5Var.listIterator(0);
                while (listIterator.hasNext()) {
                    dcb dcbVar = (dcb) listIterator.next();
                    String str4 = dcbVar.a;
                    ecb ecbVar = dcbVar.c;
                    String str5 = dcbVar.b;
                    if (hashSet.contains(str4) && !hashSet.contains(str5)) {
                        wu5 wu5Var = new wu5(i);
                        wu5 wu5Var2 = new wu5(i);
                        zu5 zu5Var2 = en5Var.d;
                        dv5 dv5Var = ecbVar.c;
                        int size = zu5Var2.size();
                        int i6 = i2;
                        while (i6 < size) {
                            Object obj = zu5Var2.get(i6);
                            i6++;
                            int i7 = i2;
                            ao5 ao5Var = (ao5) obj;
                            Uri uri = (Uri) ao5Var.b.get(str4);
                            String str6 = ao5Var.a.b;
                            uri.getClass();
                            if (dv5Var.containsKey(str6)) {
                                build = (Uri) dv5Var.get(str6);
                                build.getClass();
                            } else {
                                build = en5.b(uri, ecbVar).build();
                            }
                            if (build != null) {
                                wu5Var.c(build);
                                wu5Var2.c(uri);
                            }
                            i2 = i7;
                        }
                        int i8 = i2;
                        en5.d(dcbVar, en5Var.e, wu5Var, wu5Var2);
                        en5.d(dcbVar, en5Var.f, wu5Var, wu5Var2);
                        en5.d(dcbVar, en5Var.g, wu5Var, wu5Var2);
                        hashSet.add(str5);
                        ckd ckdVar = en5Var.b;
                        ji9 f2 = wu5Var.f();
                        ji9 f3 = wu5Var2.f();
                        HashMap hashMap = ((ie3) ckdVar.a).d;
                        m7f.p(f2.d == f3.d ? 1 : i8);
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
                en5Var.m = fcbVar.d;
                en5Var.e(-9223372036854775807L);
                break;
            case 27:
                jdb jdbVar = (jdb) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                jdbVar.H = false;
                gdb[] gdbVarArr = (gdb[]) arrayList7.toArray(new gdb[0]);
                jdbVar.I = gdbVarArr;
                if (gdbVarArr.length > 0) {
                    jdbVar.c0.setScaleX(0.3f);
                    jdbVar.c0.setScaleY(0.3f);
                    jdbVar.c0.setAlpha(0.0f);
                    jdbVar.c0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).setInterpolator(f73.f).start();
                    break;
                }
                break;
            case 28:
                odb odbVar = (odb) this.b;
                TLRPC.Document document = (TLRPC.Document) this.c;
                if (odbVar.r.documents.isEmpty()) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = odbVar.r;
                    if (tL_messages_stickerSet.set.thumb_document_id == document.id) {
                        tL_messages_stickerSet.documents.add(document);
                        odbVar.d(odbVar.r, odbVar.f, odbVar.s);
                        break;
                    }
                }
                break;
            default:
                ((StickersActivity) this.b).s0((odb) this.c);
                break;
        }
    }

    public /* synthetic */ bra(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
