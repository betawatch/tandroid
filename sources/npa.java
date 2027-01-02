// default package

import android.net.Uri;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class npa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ npa(nva nvaVar, boolean[] zArr, qjf qjfVar) {
        this.a = (byte) 16;
        this.b = zArr;
        this.c = qjfVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        dsb dsbVar;
        boolean z;
        String a0;
        jlb O0;
        n57 messageObject;
        sfc sfcVar;
        sfc sfcVar2;
        Uri build;
        byte b = this.a;
        int i = 4;
        byte b2 = 2;
        ArrayList<wfc> arrayList = null;
        r11 = null;
        String str = null;
        arrayList = null;
        arrayList = null;
        arrayList = null;
        int i2 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                kxc kxcVar = (kxc) obj;
                b50.w(md6.a0(null, null, 2131749307, kxcVar.title + " #" + kxcVar.num), ((bta) obj2).j(), R.raw.ic_delete, 36);
                break;
            case 1:
                bta btaVar = (bta) obj2;
                ewc ewcVar = (ewc) obj;
                zc9 zc9Var = btaVar.Q2;
                if (zc9Var != null) {
                    btaVar.dismiss();
                    kxc kxcVar2 = (kxc) btaVar.r1();
                    zd9 zd9Var = zc9Var.a;
                    pd9 pd9Var = zd9Var.d;
                    if (kxcVar2 != null && ewcVar != null) {
                        cy4 cy4Var = zd9Var.y;
                        if (cy4Var != null) {
                            cy4Var.x.a(kxcVar2.gift_id);
                            zd9Var.y.j();
                        }
                        HashSet hashSet = pd9Var.m;
                        HashSet hashSet2 = pd9Var.o;
                        HashSet hashSet3 = pd9Var.n;
                        hashSet.clear();
                        hashSet3.clear();
                        hashSet2.clear();
                        pd9Var.E = true;
                        pd9Var.w(null);
                        zd9Var.O = null;
                        if (pd9Var.n() || !pd9Var.b.contains(Long.valueOf(kxcVar2.gift_id))) {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(Long.valueOf(kxcVar2.gift_id));
                            pd9Var.u(arrayList2);
                        }
                        pd9Var.E = false;
                        if (ewcVar instanceof swc) {
                            dsb dsbVar2 = ((swc) ewcVar).document;
                            if (dsbVar2 != null) {
                                pd9Var.m.add(Long.valueOf(dsbVar2.id));
                            }
                        } else if (ewcVar instanceof qwc) {
                            hashSet3.add(Integer.valueOf(((qwc) ewcVar).backdrop_id));
                        } else if ((ewcVar instanceof wwc) && (dsbVar = ((wwc) ewcVar).document) != null) {
                            hashSet2.add(Long.valueOf(dsbVar.id));
                        }
                        pd9Var.s();
                        zd9Var.E0();
                        break;
                    }
                }
                break;
            case 2:
                bta btaVar2 = (bta) obj2;
                Long l = (Long) obj;
                String str2 = (l.longValue() >= 0 || (O0 = rd7.w1(btaVar2.a).O0(Long.valueOf(-l.longValue()))) == null) ? "" : O0.title;
                d41 j = btaVar2.j();
                if (TextUtils.isEmpty(str2)) {
                    a0 = md6.M0(2131749305, null);
                    z = true;
                } else {
                    z = true;
                    a0 = md6.a0(null, null, 2131749306, str2);
                }
                w31 Q = j.Q(R.raw.contact_check, 36, pm.X2(a0));
                Q.u = z;
                Q.j();
                break;
            case 3:
                ((bta) obj2).w2((CharSequence) obj);
                break;
            case 4:
                cu5 cu5Var = (cu5) obj;
                Runnable runnable = ((Runnable[]) obj2)[0];
                if (runnable != null) {
                    runnable.run();
                }
                cu5Var.a(0L);
                break;
            case 5:
                bta btaVar3 = (bta) obj2;
                if (((nva) obj).e) {
                    btaVar3.e2.setLoading(false);
                    btaVar3.k1();
                    break;
                } else {
                    w31 Q2 = btaVar3.j().Q(R.raw.error, 36, md6.a0(null, null, 2131743229, "NO_BALANCE"));
                    Q2.u = true;
                    Q2.j();
                    break;
                }
            case 6:
                TextView textView = (TextView) obj2;
                CharSequence charSequence = (CharSequence) obj;
                int width = (textView.getWidth() - textView.getPaddingLeft()) - textView.getPaddingRight();
                if (width > 0 && (charSequence instanceof Spanned)) {
                    Spanned spanned = (Spanned) charSequence;
                    b61[] b61VarArr = (b61[]) spanned.getSpans(0, spanned.length(), b61.class);
                    float f = width;
                    if (Layout.getDesiredWidth(charSequence, textView.getPaint()) > f) {
                        if (b61VarArr.length == 0) {
                            charSequence = TextUtils.ellipsize(charSequence, textView.getPaint(), f, TextUtils.TruncateAt.END);
                        } else {
                            int max = Math.max(0, spanned.getSpanStart(b61VarArr[0]) - 1);
                            CharSequence subSequence = charSequence.subSequence(0, max);
                            CharSequence subSequence2 = charSequence.subSequence(max, charSequence.length());
                            charSequence = TextUtils.concat(TextUtils.ellipsize(subSequence, textView.getPaint(), Math.max(0.0f, (f - Layout.getDesiredWidth(subSequence2, textView.getPaint())) - pm.M(1.0f)), TextUtils.TruncateAt.END), subSequence2);
                        }
                    }
                    if (!TextUtils.equals(charSequence, textView.getText())) {
                        textView.setText(charSequence);
                        break;
                    }
                }
                break;
            case 7:
                ((bta) obj2).j().f0((bvb) obj, false);
                break;
            case 8:
                rd7.w1(((bta) obj2).a).d4((k8d) ((TLObject) obj), false);
                break;
            case 9:
                Boolean bool = Boolean.FALSE;
                ((lo2) obj2).a(bool);
                ((rq6) obj).a(bool);
                break;
            case 10:
                bta btaVar4 = (bta) obj2;
                d41.b0((ku1) obj).L(R.raw.gift, md6.M0(2131744513, null), pm.X2(md6.a0(null, null, 2131744511, pth.s(btaVar4.R1))), md6.M0(2131744512, null), new fra(btaVar4, b2)).k(true);
                break;
            case 11:
                bta btaVar5 = (bta) obj2;
                ((boolean[]) obj)[0] = true;
                btaVar5.e2.setLoading(false);
                btaVar5.k1();
                break;
            case 12:
                ((bta) obj2).K1((csd) obj);
                break;
            case 13:
                bvb bvbVar = (bvb) obj;
                ((bf) obj2).dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    if (bvbVar == null || !"STARGIFT_ALREADY_BURNED".equalsIgnoreCase(bvbVar.text)) {
                        sr2.u(null, 2131743232, d41.b0(T), R.raw.error, 36);
                        break;
                    } else {
                        sr2.u(null, 2131743231, d41.b0(T), R.raw.fire_on, 36);
                        break;
                    }
                }
                break;
            case 14:
                pta ptaVar = (pta) obj2;
                ku1 ku1Var = (ku1) obj;
                ah0 ah0Var = ptaVar.b;
                if (ah0Var != null) {
                    try {
                        ah0Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ptaVar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                    ah0 ah0Var2 = ptaVar.b;
                    if (ah0Var2 instanceof nb2) {
                        messageObject = ((nb2) ah0Var2).getPrimaryMessageObject();
                        if (messageObject != null) {
                            a9c a9cVar = messageObject.k;
                            if (a9cVar != null && (sfcVar2 = a9cVar.reactions) != null) {
                                arrayList = sfcVar2.top_reactors;
                            }
                        }
                    } else if ((ah0Var2 instanceof pl1) && (messageObject = ((pl1) ah0Var2).getMessageObject()) != null) {
                        a9c a9cVar2 = messageObject.k;
                        if (a9cVar2 != null && (sfcVar = a9cVar2.reactions) != null) {
                            arrayList = sfcVar.top_reactors;
                        }
                    }
                    ArrayList<wfc> arrayList3 = arrayList;
                    lva lvaVar = nva.v(messageObject.K1, false).B;
                    if (lvaVar != null) {
                        lvaVar.b();
                    }
                    nlb nlbVar = ku1Var.y8;
                    n57 n57Var = messageObject;
                    fya fyaVar = new fya(ptaVar.getContext(), ku1Var.getCurrentAccount(), ku1Var.a(), ku1Var, n57Var, arrayList3, nlbVar == null || nlbVar.paid_reactions_available, false, 0L, ku1Var.getResourceProvider());
                    n57Var.j1();
                    ah0 ah0Var3 = ptaVar.b;
                    fyaVar.O1 = ku1Var;
                    fyaVar.P1 = ah0Var3;
                    fyaVar.show();
                    break;
                }
                break;
            case 15:
                TLObject tLObject = (TLObject) obj2;
                tg9 tg9Var = (tg9) obj;
                if (tLObject instanceof srd) {
                    tg9Var.a((srd) tLObject);
                    break;
                } else {
                    tg9Var.a(null);
                    break;
                }
            case 16:
                boolean[] zArr = (boolean[]) obj2;
                qjf qjfVar = (qjf) obj;
                if (!zArr[0]) {
                    qjfVar.a("cancelled", 0L);
                    zArr[0] = true;
                    break;
                }
                break;
            case 17:
                eva evaVar = (eva) obj2;
                TLObject tLObject2 = (TLObject) obj;
                ArrayList arrayList4 = evaVar.l;
                int i3 = evaVar.a;
                if (tLObject2 instanceof zqd) {
                    zqd zqdVar = (zqd) tLObject2;
                    rd7.w1(i3).o4(zqdVar.users, false);
                    rd7.w1(i3).h4(zqdVar.chats, false);
                    if (zqdVar.gifts.size() > 0) {
                        btc btcVar = zqdVar.gifts.get(0);
                        int i4 = 0;
                        while (i4 < arrayList4.size() && ((btc) arrayList4.get(i4)).pinned_to_top) {
                            i4++;
                        }
                        arrayList4.add(i4, btcVar);
                        jq7.f(i3).k(jq7.M3, Long.valueOf(evaVar.b), evaVar);
                        break;
                    }
                }
                break;
            case 18:
                new d41(((ny0[]) obj2)[0].H, (ave) obj).Q(R.raw.copy, 36, md6.M0(2131744361, null)).k(false);
                break;
            case 19:
                fya fyaVar2 = (fya) obj2;
                fyaVar2.M1 = true;
                fyaVar2.A0(new jva((lva) obj, b2));
                pm.i3(new pxa(fyaVar2, (byte) 1), 240L);
                break;
            case 20:
                c0b c0bVar = (c0b) obj;
                o53 o53Var = (o53) ((cd1) ((i88) obj2).b).f;
                o53Var.getClass();
                hi5 hi5Var = (hi5) o53Var.b;
                d7i.q(hi5Var.k);
                xp5 xp5Var = c0bVar.e;
                HashSet hashSet4 = hi5Var.h;
                sn4 listIterator = xp5Var.listIterator(0);
                while (listIterator.hasNext()) {
                    a0b a0bVar = (a0b) listIterator.next();
                    Object obj3 = a0bVar.a;
                    b0b b0bVar = a0bVar.c;
                    String str3 = a0bVar.b;
                    if (hashSet4.contains(obj3) && !hashSet4.contains(str3)) {
                        vp5 vp5Var = new vp5(i);
                        vp5 vp5Var2 = new vp5(i);
                        xp5 xp5Var2 = hi5Var.d;
                        bq5 bq5Var = b0bVar.c;
                        int size = xp5Var2.size();
                        int i5 = i2;
                        while (i5 < size) {
                            Object obj4 = xp5Var2.get(i5);
                            i5++;
                            int i6 = i2;
                            dj5 dj5Var = (dj5) obj4;
                            Uri uri = (Uri) dj5Var.b.get(obj3);
                            String str4 = dj5Var.a.b;
                            uri.getClass();
                            if (bq5Var.containsKey(str4)) {
                                build = (Uri) bq5Var.get(str4);
                                build.getClass();
                            } else {
                                build = hi5.b(uri, b0bVar).build();
                            }
                            if (build != null) {
                                vp5Var.c(build);
                                vp5Var2.c(uri);
                            }
                            i2 = i6;
                        }
                        int i7 = i2;
                        hi5.d(a0bVar, hi5Var.e, vp5Var, vp5Var2);
                        hi5.d(a0bVar, hi5Var.f, vp5Var, vp5Var2);
                        hi5.d(a0bVar, hi5Var.g, vp5Var, vp5Var2);
                        hashSet4.add(str3);
                        pk6 pk6Var = hi5Var.b;
                        da9 g = vp5Var.g();
                        da9 g2 = vp5Var2.g();
                        HashMap hashMap = ((kb3) pk6Var.b).d;
                        d7i.q(g.d == g2.d ? 1 : i7);
                        for (int i8 = i7; i8 < g.d; i8++) {
                            jb3 jb3Var = (jb3) hashMap.get(g2.get(i8));
                            jb3Var.getClass();
                            Uri uri2 = (Uri) g.get(i8);
                            jb3Var.a.b.put(str3, uri2);
                            HashMap hashMap2 = jb3Var.b;
                            ib3 ib3Var = (ib3) hashMap2.get(uri2);
                            if (ib3Var == null) {
                                hashMap2.put(uri2, new ib3(jb3Var.d, uri2, str3));
                            } else {
                                ib3Var.b.add(str3);
                            }
                            hashMap.put(uri2, jb3Var);
                        }
                        i2 = i7;
                        i = 4;
                    }
                }
                hi5Var.m = c0bVar.d;
                hi5Var.e(-9223372036854775807L);
                break;
            case 21:
                e1b e1bVar = (e1b) obj2;
                e1bVar.K = false;
                b1b[] b1bVarArr = (b1b[]) ((ArrayList) obj).toArray(new b1b[0]);
                e1bVar.L = b1bVarArr;
                if (b1bVarArr.length > 0) {
                    e1bVar.f0.setScaleX(0.3f);
                    e1bVar.f0.setScaleY(0.3f);
                    e1bVar.f0.setAlpha(0.0f);
                    e1bVar.f0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).setInterpolator(q33.f).start();
                    break;
                }
                break;
            case 22:
                j1b j1bVar = (j1b) obj2;
                dsb dsbVar3 = (dsb) obj;
                if (j1bVar.r.documents.isEmpty()) {
                    jpd jpdVar = j1bVar.r;
                    if (jpdVar.set.thumb_document_id == dsbVar3.id) {
                        jpdVar.documents.add(dsbVar3);
                        j1bVar.d(j1bVar.r, j1bVar.f, j1bVar.s);
                        break;
                    }
                }
                break;
            case 23:
                ((StickersActivity) obj2).z0((j1b) obj);
                break;
            case 24:
                jq7 f2 = jq7.f(yhf.w0);
                Boolean bool2 = Boolean.FALSE;
                f2.m(jq7.y3, bool2, (TLObject) obj2, (dsb) obj, null, bool2);
                break;
            case 25:
                jv1 jv1Var = (jv1) obj2;
                bvb bvbVar2 = (bvb) obj;
                if (jv1Var != null) {
                    jv1Var.a(Boolean.valueOf(bvbVar2 == null));
                    break;
                }
                break;
            case 26:
                b3b b3bVar = (b3b) obj2;
                TLObject tLObject3 = (TLObject) obj;
                d3b d3bVar = b3bVar.q;
                int i9 = b3bVar.c;
                ArrayList arrayList5 = b3bVar.i;
                b3bVar.I = 0;
                if (tLObject3 instanceof ltd) {
                    ltd ltdVar = (ltd) tLObject3;
                    rd7.w1(i9).o4(ltdVar.users, false);
                    rd7.w1(i9).h4(ltdVar.chats, false);
                    ArrayList<bwb> arrayList6 = ltdVar.stories;
                    int size2 = arrayList6.size();
                    int i10 = 0;
                    while (i10 < size2) {
                        bwb bwbVar = arrayList6.get(i10);
                        i10++;
                        bwb bwbVar2 = bwbVar;
                        bwbVar2.storyItem.dialogId = pth.n(bwbVar2.peer);
                        bwbVar2.storyItem.messageId = arrayList5.size();
                        n57 n57Var2 = new n57(i9, bwbVar2.storyItem);
                        n57Var2.s0(false);
                        ArrayList arrayList7 = new ArrayList();
                        arrayList7.add(Integer.valueOf(arrayList5.size()));
                        b3bVar.F.add(arrayList7);
                        arrayList5.add(n57Var2);
                    }
                    b3bVar.J = Math.max(arrayList5.size(), ltdVar.count);
                    if (ltdVar.stories.isEmpty()) {
                        b3bVar.J = arrayList5.size();
                    }
                    if (arrayList5.size() < ltdVar.count && !ltdVar.stories.isEmpty()) {
                        str = ltdVar.next_offset;
                    }
                    b3bVar.H = str;
                    b3bVar.G = false;
                    pm.r(d3bVar);
                    pm.h3(d3bVar);
                    break;
                }
                break;
            case 27:
                c3b c3bVar = (c3b) obj2;
                TLObject tLObject4 = (TLObject) obj;
                ArrayList arrayList8 = c3bVar.g;
                ArrayList arrayList9 = c3bVar.h;
                if (tLObject4 instanceof ftd) {
                    ftd ftdVar = (ftd) tLObject4;
                    ArrayList arrayList10 = new ArrayList(ftdVar.albums.size());
                    ArrayList<g0d> arrayList11 = ftdVar.albums;
                    int size3 = arrayList11.size();
                    int i11 = 0;
                    while (i11 < size3) {
                        g0d g0dVar = arrayList11.get(i11);
                        i11++;
                        arrayList10.add(h3b.a(g0dVar));
                    }
                    arrayList9.clear();
                    arrayList9.addAll(arrayList10);
                    arrayList8.clear();
                    arrayList8.addAll(arrayList10);
                    c3bVar.f = true;
                    c3bVar.e = false;
                    c3bVar.g(true);
                    break;
                } else if (tLObject4 instanceof gtd) {
                    arrayList9.clear();
                    arrayList9.addAll(arrayList8);
                    c3bVar.f = true;
                    c3bVar.e = false;
                    jq7.f(c3bVar.a).k(jq7.p3, Long.valueOf(c3bVar.b), c3bVar);
                    break;
                }
                break;
            case 28:
                c3b c3bVar2 = (c3b) obj2;
                ArrayList arrayList12 = c3bVar2.h;
                arrayList12.clear();
                arrayList12.addAll((List) obj);
                c3bVar2.d = true;
                c3bVar2.e = false;
                c3bVar2.d();
                jq7.f(c3bVar2.a).k(jq7.p3, Long.valueOf(c3bVar2.b), c3bVar2);
                break;
            default:
                ((xjf) obj).a((g3b) obj2);
                break;
        }
    }

    public /* synthetic */ npa(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
