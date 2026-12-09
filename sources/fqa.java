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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fqa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fqa(s5b s5bVar, boolean[] zArr, zkc zkcVar) {
        this.a = (byte) 21;
        this.b = zArr;
        this.c = zkcVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:217:0x060b  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0615  */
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
        pa7 messageObject;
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
                gqa gqaVar = (gqa) this.b;
                String str = (String) this.c;
                if (!gqaVar.w.w1[gqaVar.r].a.isEmpty() && ((b = gqaVar.r) == 1 || b == 4)) {
                    pa7 pa7Var = (pa7) k10.g(1, gqaVar.w.w1[b].a);
                    int f1 = pa7Var.f1();
                    long B0 = pa7.B0(pa7Var.k);
                    kra kraVar = gqaVar.w;
                    gqaVar.F(f1, B0, kraVar.m1 == kraVar.y1.getUserConfig().e() ? pa7Var.Q1() : 0L, str);
                } else if (gqaVar.r == 3) {
                    kra kraVar2 = gqaVar.w;
                    gqaVar.F(0, kraVar2.m1, kraVar2.G, str);
                }
                byte b4 = gqaVar.r;
                if (b4 == 1 || b4 == 4) {
                    ArrayList arrayList2 = new ArrayList(gqaVar.w.w1[gqaVar.r].a);
                    gqaVar.s++;
                    Utilities.g.b(new zt9(gqaVar, str, arrayList2, (byte) 25));
                    break;
                }
                break;
            case 1:
                gqa gqaVar2 = (gqa) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                kra kraVar3 = gqaVar2.w;
                boolean z3 = kraVar3.Y0;
                eqa[] eqaVarArr = kraVar3.n0;
                if (z3) {
                    gqaVar2.s--;
                    int b5 = gqaVar2.b();
                    gqaVar2.d = arrayList3;
                    int b6 = gqaVar2.b();
                    if (gqaVar2.s == 0 || b6 != 0) {
                        kraVar3.E1(false);
                    }
                    for (int i3 = 0; i3 < eqaVarArr.length; i3++) {
                        eqa eqaVar = eqaVarArr[i3];
                        if (eqaVar.F == gqaVar2.r) {
                            if (gqaVar2.s == 0 && b6 == 0) {
                                eqaVar.w.d.setText(kh6.M0(2131747837, "NoResult"));
                                eqaVarArr[i3].w.f.setVisibility(8);
                                eqaVarArr[i3].w.e(false, true);
                            } else if (b5 == 0) {
                                kraVar3.j(eqaVar.h, 0, null);
                            }
                        }
                    }
                    gqaVar2.f();
                    break;
                }
                break;
            case 2:
                ota otaVar = (ota) this.b;
                otaVar.b = ((TL_account.updateSimBindState) this.c).state;
                otaVar.c = (int) (System.currentTimeMillis() / 1000);
                break;
            case 3:
                exa exaVar = (exa) this.b;
                DictationAsr.p0(exaVar.a, (String) this.c);
                exaVar.e();
                break;
            case 4:
                fxa fxaVar = (fxa) this.b;
                exa exaVar2 = (exa) this.c;
                View view = exaVar2.k0;
                View view2 = fxaVar.fragmentView;
                if ((view2 instanceof ViewGroup) && view != null) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    w05 w05Var = new w05(fxaVar.getParentActivity(), view, fxaVar.getResourceProvider(), new hoa(fxaVar, (byte) 4));
                    w05Var.M = bm.M(220.0f);
                    w05Var.n = bm.M(292.0f);
                    w05Var.L = 0;
                    w05Var.b0 = true;
                    int w0 = nwb.w0(nwb.G6, fxaVar.getResourceProvider());
                    String v0 = DictationAsr.v0(exaVar2.h, exaVar2.a);
                    for (String str2 : exaVar2.j0) {
                        w05Var.a(new m7(fxaVar.getParentActivity(), lp3.R(str2), null, w0, str2.equals(v0)), 44, new fqa(exaVar2, str2, b2));
                    }
                    w05Var.setFocusableInTouchMode(true);
                    w05Var.setOnKeyListener(new nz1(w05Var, (byte) 4));
                    viewGroup.addView(w05Var, new FrameLayout.LayoutParams(-1, -1));
                    w05Var.requestFocus();
                    w05Var.g();
                    break;
                }
                break;
            case 5:
                e eVar = (e) this.b;
                new cza(eVar.getContext(), eVar.getCurrentAccount(), eVar.getResourceProvider(), (y0) this.c).show();
                break;
            case 6:
                h3b h3bVar = (h3b) this.b;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) this.c;
                ik9 ik9Var = h3bVar.J2;
                if (ik9Var != null) {
                    h3bVar.dismiss();
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) h3bVar.m1();
                    jl9 jl9Var = ik9Var.a;
                    al9 al9Var = jl9Var.d;
                    if (tL_starGiftUnique != null && starGiftAttribute != null) {
                        q05 q05Var = jl9Var.w;
                        if (q05Var != null) {
                            q05Var.x.a(tL_starGiftUnique.gift_id);
                            jl9Var.w.j();
                        }
                        al9Var.k.clear();
                        al9Var.l.clear();
                        al9Var.m.clear();
                        al9Var.w(null);
                        jl9Var.M = null;
                        if (al9Var.n() || !al9Var.k(tL_starGiftUnique.gift_id)) {
                            jl9Var.M = starGiftAttribute;
                            jl9Var.N = tL_starGiftUnique.gift_id;
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(Long.valueOf(tL_starGiftUnique.gift_id));
                            al9Var.u(arrayList4);
                        } else {
                            if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
                                isEmpty = al9Var.g.isEmpty();
                            } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
                                isEmpty = al9Var.h.isEmpty();
                            } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
                                isEmpty = al9Var.i.isEmpty();
                            } else {
                                z = false;
                                if (z) {
                                    jl9Var.M = starGiftAttribute;
                                    jl9Var.N = tL_starGiftUnique.gift_id;
                                    al9Var.s();
                                } else if (!jl9Var.Z(starGiftAttribute)) {
                                    al9Var.s();
                                }
                            }
                            z = !isEmpty;
                            if (z) {
                            }
                        }
                        jl9Var.w0();
                        break;
                    }
                }
                break;
            case 7:
                h3b h3bVar2 = (h3b) this.b;
                Long l = (Long) this.c;
                String str3 = (l.longValue() >= 0 || (M0 = xi7.s1(h3bVar2.a).M0(Long.valueOf(-l.longValue()))) == null) ? "" : M0.title;
                m41 j = h3bVar2.j();
                if (TextUtils.isEmpty(str3)) {
                    a0 = kh6.M0(2131749389, null);
                    z2 = true;
                } else {
                    z2 = true;
                    a0 = kh6.a0(null, null, 2131749390, str3);
                }
                e41 Q = j.Q(R.raw.contact_check, 36, bm.V2(a0));
                Q.u = z2;
                Q.j();
                break;
            case 8:
                Runnable[] runnableArr = (Runnable[]) this.b;
                zx5 zx5Var = (zx5) this.c;
                Runnable runnable = runnableArr[0];
                if (runnable != null) {
                    runnable.run();
                }
                zx5Var.a(0L);
                break;
            case 9:
                h3b h3bVar3 = (h3b) this.b;
                if (((s5b) this.c).e) {
                    h3bVar3.b2.setLoading(false);
                    h3bVar3.g1();
                    break;
                } else {
                    e41 Q2 = h3bVar3.j().Q(R.raw.error, 36, kh6.a0(null, null, 2131743466, "NO_BALANCE"));
                    Q2.u = true;
                    Q2.j();
                    break;
                }
            case 10:
                TextView textView = (TextView) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                int width = (textView.getWidth() - textView.getPaddingLeft()) - textView.getPaddingRight();
                if (width > 0 && (charSequence instanceof Spanned)) {
                    Spanned spanned = (Spanned) charSequence;
                    i61[] i61VarArr = (i61[]) spanned.getSpans(0, spanned.length(), i61.class);
                    float f = width;
                    if (Layout.getDesiredWidth(charSequence, textView.getPaint()) > f) {
                        if (i61VarArr.length == 0) {
                            charSequence = TextUtils.ellipsize(charSequence, textView.getPaint(), f, TextUtils.TruncateAt.END);
                        } else {
                            int max = Math.max(0, spanned.getSpanStart(i61VarArr[0]) - 1);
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
            case 11:
                ((h3b) this.b).j().g0((TLRPC.TL_error) this.c, false);
                break;
            case 12:
                xi7.s1(((h3b) this.b).a).Z3((TLRPC.Updates) ((TLObject) this.c), false);
                break;
            case 13:
                h3b h3bVar4 = (h3b) this.b;
                ((boolean[]) this.c)[0] = true;
                h3bVar4.b2.setLoading(false);
                h3bVar4.g1();
                break;
            case 14:
                h3b h3bVar5 = (h3b) this.b;
                m41.b0((kw1) this.c).L(R.raw.gift, kh6.M0(2131744686, null), bm.V2(kh6.a0(null, null, 2131744684, gi3.s(h3bVar5.O1))), kh6.M0(2131744685, null), new h1b(h3bVar5, (byte) 0)).k(true);
                break;
            case 15:
                h3b h3bVar6 = (h3b) this.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.c;
                k10.v(kh6.a0(null, null, 2131749391, tL_starGiftUnique2.title + " #" + tL_starGiftUnique2.num), h3bVar6.j(), R.raw.ic_delete, 36);
                break;
            case 16:
                ((h3b) this.b).E1((TL_stars.TL_payments_uniqueStarGift) this.c);
                break;
            case 17:
                de deVar = (de) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                deVar.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    if (tL_error == null || !"STARGIFT_ALREADY_BURNED".equalsIgnoreCase(tL_error.text)) {
                        lu2.u(null, 2131743469, m41.b0(S), R.raw.error, 36);
                        break;
                    } else {
                        lu2.u(null, 2131743468, m41.b0(S), R.raw.fire_on, 36);
                        break;
                    }
                }
                break;
            case 18:
                ((h3b) this.b).p2((CharSequence) this.c);
                break;
            case 19:
                v3b v3bVar = (v3b) this.b;
                kw1 kw1Var = (kw1) this.c;
                rg0 rg0Var = v3bVar.b;
                if (rg0Var != null) {
                    try {
                        rg0Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    v3bVar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                    rg0 rg0Var2 = v3bVar.b;
                    if (rg0Var2 instanceof vd2) {
                        messageObject = ((vd2) rg0Var2).getPrimaryMessageObject();
                        if (messageObject != null) {
                            TLRPC.Message message = messageObject.k;
                            if (message != null && (tL_messageReactions2 = message.reactions) != null) {
                                arrayList = tL_messageReactions2.top_reactors;
                            }
                        }
                    } else if ((rg0Var2 instanceof pm1) && (messageObject = ((pm1) rg0Var2).getMessageObject()) != null) {
                        TLRPC.Message message2 = messageObject.k;
                        if (message2 != null && (tL_messageReactions = message2.reactions) != null) {
                            arrayList = tL_messageReactions.top_reactors;
                        }
                    }
                    ArrayList<TLRPC.MessageReactor> arrayList5 = arrayList;
                    q5b q5bVar = s5b.v(messageObject.K1, false).B;
                    if (q5bVar != null) {
                        q5bVar.b();
                    }
                    TLRPC.ChatFull chatFull = kw1Var.s8;
                    pa7 pa7Var2 = messageObject;
                    p8b p8bVar = new p8b(v3bVar.getContext(), kw1Var.getCurrentAccount(), kw1Var.a(), kw1Var, pa7Var2, arrayList5, chatFull == null || chatFull.paid_reactions_available, false, 0L, kw1Var.getResourceProvider());
                    pa7Var2.f1();
                    rg0 rg0Var3 = v3bVar.b;
                    p8bVar.L1 = kw1Var;
                    p8bVar.M1 = rg0Var3;
                    p8bVar.show();
                    break;
                }
                break;
            case 20:
                TLObject tLObject = (TLObject) this.b;
                xx9 xx9Var = (xx9) this.c;
                if (tLObject instanceof TL_stars.StarGifts) {
                    xx9Var.a((TL_stars.StarGifts) tLObject);
                    break;
                } else {
                    xx9Var.a(null);
                    break;
                }
            case 21:
                boolean[] zArr = (boolean[]) this.b;
                zkc zkcVar = (zkc) this.c;
                if (!zArr[0]) {
                    zkcVar.a("cancelled", 0L);
                    zArr[0] = true;
                    break;
                }
                break;
            case 22:
                j5b j5bVar = (j5b) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                ArrayList arrayList6 = j5bVar.l;
                int i4 = j5bVar.a;
                if (tLObject2 instanceof TL_stars.TL_payments_savedStarGifts) {
                    TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject2;
                    xi7.s1(i4).k4(tL_payments_savedStarGifts.users, false);
                    xi7.s1(i4).d4(tL_payments_savedStarGifts.chats, false);
                    if (tL_payments_savedStarGifts.gifts.size() > 0) {
                        TL_stars.SavedStarGift savedStarGift = tL_payments_savedStarGifts.gifts.get(0);
                        int i5 = 0;
                        while (i5 < arrayList6.size() && ((TL_stars.SavedStarGift) arrayList6.get(i5)).pinned_to_top) {
                            i5++;
                        }
                        arrayList6.add(i5, savedStarGift);
                        dv7.f(i4).k(dv7.J3, Long.valueOf(j5bVar.b), j5bVar);
                        break;
                    }
                }
                break;
            case 23:
                new m41(((vy0[]) this.b)[0].E, (iwb) this.c).Q(R.raw.copy, 36, kh6.M0(2131744537, null)).k(false);
                break;
            case 24:
                p8b p8bVar2 = (p8b) this.b;
                q5b q5bVar2 = (q5b) this.c;
                p8bVar2.J1 = true;
                p8bVar2.z0(new o5b(q5bVar2, b3));
                bm.g3(new z7b(p8bVar2, (byte) 1), 240L);
                break;
            case 25:
                n19 n19Var = (n19) this.b;
                tab tabVar = (tab) this.c;
                tm4 tm4Var = ((vab) n19Var.b).e;
                tm4Var.getClass();
                hm5 hm5Var = (hm5) tm4Var.b;
                p5f.p(hm5Var.k);
                cu5 cu5Var = tabVar.e;
                HashSet hashSet = hm5Var.h;
                au5 listIterator = cu5Var.listIterator(0);
                while (listIterator.hasNext()) {
                    rab rabVar = (rab) listIterator.next();
                    String str4 = rabVar.a;
                    sab sabVar = rabVar.c;
                    String str5 = rabVar.b;
                    if (hashSet.contains(str4) && !hashSet.contains(str5)) {
                        zt5 zt5Var = new zt5(i);
                        zt5 zt5Var2 = new zt5(i);
                        cu5 cu5Var2 = hm5Var.d;
                        gu5 gu5Var = sabVar.c;
                        int size = cu5Var2.size();
                        int i6 = i2;
                        while (i6 < size) {
                            Object obj = cu5Var2.get(i6);
                            i6++;
                            int i7 = i2;
                            dn5 dn5Var = (dn5) obj;
                            Uri uri = (Uri) dn5Var.b.get(str4);
                            String str6 = dn5Var.a.b;
                            uri.getClass();
                            if (gu5Var.containsKey(str6)) {
                                build = (Uri) gu5Var.get(str6);
                                build.getClass();
                            } else {
                                build = hm5.b(uri, sabVar).build();
                            }
                            if (build != null) {
                                zt5Var.c(build);
                                zt5Var2.c(uri);
                            }
                            i2 = i7;
                        }
                        int i8 = i2;
                        hm5.d(rabVar, hm5Var.e, zt5Var, zt5Var2);
                        hm5.d(rabVar, hm5Var.f, zt5Var, zt5Var2);
                        hm5.d(rabVar, hm5Var.g, zt5Var, zt5Var2);
                        hashSet.add(str5);
                        a55 a55Var = hm5Var.b;
                        mh9 f2 = zt5Var.f();
                        mh9 f3 = zt5Var2.f();
                        HashMap hashMap = ((wd3) a55Var.b).d;
                        p5f.p(f2.d == f3.d ? 1 : i8);
                        for (int i9 = i8; i9 < f2.d; i9++) {
                            vd3 vd3Var = (vd3) hashMap.get(f3.get(i9));
                            vd3Var.getClass();
                            Uri uri2 = (Uri) f2.get(i9);
                            vd3Var.a.b.put(str5, uri2);
                            HashMap hashMap2 = vd3Var.b;
                            ud3 ud3Var = (ud3) hashMap2.get(uri2);
                            if (ud3Var == null) {
                                hashMap2.put(uri2, new ud3(vd3Var.d, uri2, str5));
                            } else {
                                ud3Var.b.add(str5);
                            }
                            hashMap.put(uri2, vd3Var);
                        }
                        i2 = i8;
                        i = 4;
                    }
                }
                hm5Var.m = tabVar.d;
                hm5Var.e(-9223372036854775807L);
                break;
            case 26:
                wbb wbbVar = (wbb) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                wbbVar.H = false;
                tbb[] tbbVarArr = (tbb[]) arrayList7.toArray(new tbb[0]);
                wbbVar.I = tbbVarArr;
                if (tbbVarArr.length > 0) {
                    wbbVar.c0.setScaleX(0.3f);
                    wbbVar.c0.setScaleY(0.3f);
                    wbbVar.c0.setAlpha(0.0f);
                    wbbVar.c0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).setInterpolator(t63.f).start();
                    break;
                }
                break;
            case 27:
                bcb bcbVar = (bcb) this.b;
                TLRPC.Document document = (TLRPC.Document) this.c;
                if (bcbVar.r.documents.isEmpty()) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = bcbVar.r;
                    if (tL_messages_stickerSet.set.thumb_document_id == document.id) {
                        tL_messages_stickerSet.documents.add(document);
                        bcbVar.d(bcbVar.r, bcbVar.f, bcbVar.s);
                        break;
                    }
                }
                break;
            case 28:
                ((StickersActivity) this.b).r0((bcb) this.c);
                break;
            default:
                TLObject tLObject3 = (TLObject) this.b;
                TLRPC.Document document2 = (TLRPC.Document) this.c;
                dv7 f4 = dv7.f(njc.t0);
                Boolean bool = Boolean.FALSE;
                f4.m(dv7.v3, bool, tLObject3, document2, null, bool);
                break;
        }
    }

    public /* synthetic */ fqa(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
