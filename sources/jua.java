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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class jua implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jua(l0b l0bVar, boolean[] zArr, rjf rjfVar) {
        this.a = (byte) 16;
        this.b = zArr;
        this.c = rjfVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.util.AbstractCollection, java.util.List, vr5] */
    /* JADX WARN: Type inference failed for: r4v21, types: [wd9] */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24, types: [int] */
    /* JADX WARN: Type inference failed for: r5v25, types: [wd9] */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18, types: [int] */
    /* JADX WARN: Type inference failed for: r6v27 */
    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Document document;
        boolean z;
        String a0;
        iqb O0;
        z77 messageObject;
        ygc ygcVar;
        ygc ygcVar2;
        Uri build;
        byte b = this.a;
        int i = 4;
        byte b2 = 2;
        ArrayList<dhc> arrayList = null;
        r11 = null;
        String str = null;
        arrayList = null;
        arrayList = null;
        arrayList = null;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                nxc nxcVar = (nxc) obj;
                c50.w(rf6.a0(null, null, 2131749307, nxcVar.title + " #" + nxcVar.num), ((zxa) obj2).j(), R.raw.ic_delete, 36);
                break;
            case 1:
                zxa zxaVar = (zxa) obj2;
                hwc hwcVar = (hwc) obj;
                sg9 sg9Var = zxaVar.Q2;
                if (sg9Var != null) {
                    zxaVar.dismiss();
                    nxc nxcVar2 = (nxc) zxaVar.r1();
                    uh9 uh9Var = sg9Var.a;
                    kh9 kh9Var = uh9Var.d;
                    if (nxcVar2 != null && hwcVar != null) {
                        xz4 xz4Var = uh9Var.y;
                        if (xz4Var != null) {
                            xz4Var.x.a(nxcVar2.gift_id);
                            uh9Var.y.j();
                        }
                        HashSet hashSet = kh9Var.m;
                        HashSet hashSet2 = kh9Var.o;
                        HashSet hashSet3 = kh9Var.n;
                        hashSet.clear();
                        hashSet3.clear();
                        hashSet2.clear();
                        kh9Var.E = true;
                        kh9Var.w(null);
                        uh9Var.O = null;
                        if (kh9Var.n() || !kh9Var.b.contains(Long.valueOf(nxcVar2.gift_id))) {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(Long.valueOf(nxcVar2.gift_id));
                            kh9Var.u(arrayList2);
                        }
                        kh9Var.E = false;
                        if (hwcVar instanceof vwc) {
                            TLRPC.Document document2 = ((vwc) hwcVar).document;
                            if (document2 != null) {
                                kh9Var.m.add(Long.valueOf(document2.id));
                            }
                        } else if (hwcVar instanceof twc) {
                            hashSet3.add(Integer.valueOf(((twc) hwcVar).backdrop_id));
                        } else if ((hwcVar instanceof zwc) && (document = ((zwc) hwcVar).document) != null) {
                            hashSet2.add(Long.valueOf(document.id));
                        }
                        kh9Var.s();
                        uh9Var.D0();
                        break;
                    }
                }
                break;
            case 2:
                zxa zxaVar2 = (zxa) obj2;
                Long l = (Long) obj;
                String str2 = (l.longValue() >= 0 || (O0 = gg7.w1(zxaVar2.a).O0(Long.valueOf(-l.longValue()))) == null) ? "" : O0.title;
                j41 j = zxaVar2.j();
                if (TextUtils.isEmpty(str2)) {
                    a0 = rf6.M0(2131749305, null);
                    z = true;
                } else {
                    z = true;
                    a0 = rf6.a0(null, null, 2131749306, str2);
                }
                c41 Q = j.Q(R.raw.contact_check, 36, pm.X2(a0));
                Q.u = z;
                Q.j();
                break;
            case 3:
                ((zxa) obj2).w2((CharSequence) obj);
                break;
            case 4:
                ew5 ew5Var = (ew5) obj;
                Runnable runnable = ((Runnable[]) obj2)[0];
                if (runnable != null) {
                    runnable.run();
                }
                ew5Var.a(0L);
                break;
            case 5:
                zxa zxaVar3 = (zxa) obj2;
                if (((l0b) obj).e) {
                    zxaVar3.e2.setLoading(false);
                    zxaVar3.k1();
                    break;
                } else {
                    c41 Q2 = zxaVar3.j().Q(R.raw.error, 36, rf6.a0(null, null, 2131743291, "NO_BALANCE"));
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
                    h61[] h61VarArr = (h61[]) spanned.getSpans(0, spanned.length(), h61.class);
                    float f = width;
                    if (Layout.getDesiredWidth(charSequence, textView.getPaint()) > f) {
                        if (h61VarArr.length == 0) {
                            charSequence = TextUtils.ellipsize(charSequence, textView.getPaint(), f, TextUtils.TruncateAt.END);
                        } else {
                            int max = Math.max(0, spanned.getSpanStart(h61VarArr[0]) - 1);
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
                ((zxa) obj2).j().f0((jxb) obj, false);
                break;
            case 8:
                gg7.w1(((zxa) obj2).a).d4((g8d) ((TLObject) obj), false);
                break;
            case 9:
                Boolean bool = Boolean.FALSE;
                ((hp2) obj2).a(bool);
                ((av6) obj).a(bool);
                break;
            case 10:
                zxa zxaVar4 = (zxa) obj2;
                j41.b0((wu1) obj).L(R.raw.gift, rf6.M0(2131744514, null), pm.X2(rf6.a0(null, null, 2131744512, nth.s(zxaVar4.R1))), rf6.M0(2131744513, null), new bwa(zxaVar4, (byte) 1)).k(true);
                break;
            case 11:
                zxa zxaVar5 = (zxa) obj2;
                ((boolean[]) obj)[0] = true;
                zxaVar5.e2.setLoading(false);
                zxaVar5.k1();
                break;
            case 12:
                ((zxa) obj2).K1((xrd) obj);
                break;
            case 13:
                jxb jxbVar = (jxb) obj;
                ((bf) obj2).dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    if (jxbVar == null || !"STARGIFT_ALREADY_BURNED".equalsIgnoreCase(jxbVar.text)) {
                        os2.v(null, 2131743294, j41.b0(T), R.raw.error, 36);
                        break;
                    } else {
                        os2.v(null, 2131743293, j41.b0(T), R.raw.fire_on, 36);
                        break;
                    }
                }
                break;
            case 14:
                nya nyaVar = (nya) obj2;
                wu1 wu1Var = (wu1) obj;
                bh0 bh0Var = nyaVar.b;
                if (bh0Var != null) {
                    try {
                        bh0Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    nyaVar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                    bh0 bh0Var2 = nyaVar.b;
                    if (bh0Var2 instanceof hc2) {
                        messageObject = ((hc2) bh0Var2).getPrimaryMessageObject();
                        if (messageObject != null) {
                            fac facVar = messageObject.k;
                            if (facVar != null && (ygcVar2 = facVar.reactions) != null) {
                                arrayList = ygcVar2.top_reactors;
                            }
                        }
                    } else if ((bh0Var2 instanceof wl1) && (messageObject = ((wl1) bh0Var2).getMessageObject()) != null) {
                        fac facVar2 = messageObject.k;
                        if (facVar2 != null && (ygcVar = facVar2.reactions) != null) {
                            arrayList = ygcVar.top_reactors;
                        }
                    }
                    ArrayList<dhc> arrayList3 = arrayList;
                    j0b j0bVar = l0b.v(messageObject.K1, false).B;
                    if (j0bVar != null) {
                        j0bVar.b();
                    }
                    lqb lqbVar = wu1Var.y8;
                    z77 z77Var = messageObject;
                    e3b e3bVar = new e3b(nyaVar.getContext(), wu1Var.getCurrentAccount(), wu1Var.a(), wu1Var, z77Var, arrayList3, lqbVar == null || lqbVar.paid_reactions_available, false, 0L, wu1Var.getResourceProvider());
                    z77Var.j1();
                    bh0 bh0Var3 = nyaVar.b;
                    e3bVar.O1 = wu1Var;
                    e3bVar.P1 = bh0Var3;
                    e3bVar.show();
                    break;
                }
                break;
            case 15:
                TLObject tLObject = (TLObject) obj2;
                pk9 pk9Var = (pk9) obj;
                if (tLObject instanceof nrd) {
                    pk9Var.a((nrd) tLObject);
                    break;
                } else {
                    pk9Var.a(null);
                    break;
                }
            case 16:
                boolean[] zArr = (boolean[]) obj2;
                rjf rjfVar = (rjf) obj;
                if (!zArr[0]) {
                    rjfVar.a("cancelled", 0L);
                    zArr[0] = true;
                    break;
                }
                break;
            case 17:
                c0b c0bVar = (c0b) obj2;
                TLObject tLObject2 = (TLObject) obj;
                ArrayList arrayList4 = c0bVar.l;
                int i2 = c0bVar.a;
                if (tLObject2 instanceof uqd) {
                    uqd uqdVar = (uqd) tLObject2;
                    gg7.w1(i2).o4(uqdVar.users, false);
                    gg7.w1(i2).h4(uqdVar.chats, false);
                    if (uqdVar.gifts.size() > 0) {
                        etc etcVar = uqdVar.gifts.get(0);
                        int i3 = 0;
                        while (i3 < arrayList4.size() && ((etc) arrayList4.get(i3)).pinned_to_top) {
                            i3++;
                        }
                        arrayList4.add(i3, etcVar);
                        ws7.f(i2).k(ws7.M3, Long.valueOf(c0bVar.b), c0bVar);
                        break;
                    }
                }
                break;
            case 18:
                new j41(((sy0[]) obj2)[0].H, (wue) obj).Q(R.raw.copy, 36, rf6.M0(2131744365, null)).k(false);
                break;
            case 19:
                e3b e3bVar2 = (e3b) obj2;
                e3bVar2.M1 = true;
                e3bVar2.z0(new h0b((j0b) obj, b2));
                pm.i3(new o2b(e3bVar2, (byte) 1), 240L);
                break;
            case 20:
                c5b c5bVar = (c5b) obj;
                b93 b93Var = (b93) ((id1) ((m59) obj2).b).f;
                b93Var.getClass();
                fk5 fk5Var = (fk5) b93Var.a;
                a7i.q(fk5Var.k);
                vr5 vr5Var = c5bVar.e;
                HashSet hashSet4 = fk5Var.h;
                mp4 listIterator = vr5Var.listIterator(0);
                while (listIterator.hasNext()) {
                    a5b a5bVar = (a5b) listIterator.next();
                    String str3 = a5bVar.a;
                    b5b b5bVar = a5bVar.c;
                    String str4 = a5bVar.b;
                    if (hashSet4.contains(str3) && !hashSet4.contains(str4)) {
                        tr5 tr5Var = new tr5(i);
                        tr5 tr5Var2 = new tr5(i);
                        ?? r10 = fk5Var.d;
                        zr5 zr5Var = b5bVar.c;
                        int size = r10.size();
                        ?? r5 = r12;
                        while (r5 < size) {
                            Object obj3 = r10.get(r5);
                            int i4 = r5 + 1;
                            boolean z2 = r12;
                            bl5 bl5Var = (bl5) obj3;
                            Uri uri = (Uri) bl5Var.b.get(str3);
                            String str5 = bl5Var.a.b;
                            uri.getClass();
                            if (zr5Var.containsKey(str5)) {
                                build = (Uri) zr5Var.get(str5);
                                build.getClass();
                            } else {
                                build = fk5.b(uri, b5bVar).build();
                            }
                            if (build != null) {
                                tr5Var.c(build);
                                tr5Var2.c(uri);
                            }
                            r12 = z2;
                            r5 = i4;
                        }
                        boolean z3 = r12;
                        fk5.d(a5bVar, fk5Var.e, tr5Var, tr5Var2);
                        fk5.d(a5bVar, fk5Var.f, tr5Var, tr5Var2);
                        fk5.d(a5bVar, fk5Var.g, tr5Var, tr5Var2);
                        hashSet4.add(str4);
                        b93 b93Var2 = fk5Var.b;
                        ?? g = tr5Var.g();
                        ?? g2 = tr5Var2.g();
                        HashMap hashMap = ((oc3) b93Var2.a).d;
                        a7i.q(g.d == g2.d ? true : z3);
                        for (?? r6 = z3; r6 < g.d; r6++) {
                            nc3 nc3Var = (nc3) hashMap.get(g2.get(r6));
                            nc3Var.getClass();
                            Uri uri2 = (Uri) g.get(r6);
                            nc3Var.a.b.put(str4, uri2);
                            HashMap hashMap2 = nc3Var.b;
                            mc3 mc3Var = (mc3) hashMap2.get(uri2);
                            if (mc3Var == null) {
                                hashMap2.put(uri2, new mc3(nc3Var.d, uri2, str4));
                            } else {
                                mc3Var.b.add(str4);
                            }
                            hashMap.put(uri2, nc3Var);
                        }
                        r12 = z3;
                        i = 4;
                    }
                }
                fk5Var.m = c5bVar.d;
                fk5Var.e(-9223372036854775807L);
                break;
            case 21:
                e6b e6bVar = (e6b) obj2;
                e6bVar.K = false;
                b6b[] b6bVarArr = (b6b[]) ((ArrayList) obj).toArray(new b6b[0]);
                e6bVar.L = b6bVarArr;
                if (b6bVarArr.length > 0) {
                    e6bVar.f0.setScaleX(0.3f);
                    e6bVar.f0.setScaleY(0.3f);
                    e6bVar.f0.setAlpha(0.0f);
                    e6bVar.f0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).setInterpolator(t43.f).start();
                    break;
                }
                break;
            case 22:
                j6b j6bVar = (j6b) obj2;
                TLRPC.Document document3 = (TLRPC.Document) obj;
                if (j6bVar.r.documents.isEmpty()) {
                    dpd dpdVar = j6bVar.r;
                    if (dpdVar.set.thumb_document_id == document3.id) {
                        dpdVar.documents.add(document3);
                        j6bVar.d(j6bVar.r, j6bVar.f, j6bVar.s);
                        break;
                    }
                }
                break;
            case 23:
                ((StickersActivity) obj2).y0((j6b) obj);
                break;
            case 24:
                ws7 f2 = ws7.f(zhf.w0);
                Boolean bool2 = Boolean.FALSE;
                f2.m(ws7.y3, bool2, (TLObject) obj2, (TLRPC.Document) obj, null, bool2);
                break;
            case 25:
                vv1 vv1Var = (vv1) obj2;
                jxb jxbVar2 = (jxb) obj;
                if (vv1Var != null) {
                    vv1Var.a(Boolean.valueOf(jxbVar2 == null));
                    break;
                }
                break;
            case 26:
                g8b g8bVar = (g8b) obj2;
                TLObject tLObject3 = (TLObject) obj;
                i8b i8bVar = g8bVar.q;
                int i5 = g8bVar.c;
                ArrayList arrayList5 = g8bVar.i;
                g8bVar.I = 0;
                if (tLObject3 instanceof gtd) {
                    gtd gtdVar = (gtd) tLObject3;
                    gg7.w1(i5).o4(gtdVar.users, false);
                    gg7.w1(i5).h4(gtdVar.chats, false);
                    ArrayList<jyb> arrayList6 = gtdVar.stories;
                    int size2 = arrayList6.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        jyb jybVar = arrayList6.get(i6);
                        i6++;
                        jyb jybVar2 = jybVar;
                        jybVar2.storyItem.dialogId = nth.n(jybVar2.peer);
                        jybVar2.storyItem.messageId = arrayList5.size();
                        z77 z77Var2 = new z77(i5, jybVar2.storyItem);
                        z77Var2.s0(false);
                        ArrayList arrayList7 = new ArrayList();
                        arrayList7.add(Integer.valueOf(arrayList5.size()));
                        g8bVar.F.add(arrayList7);
                        arrayList5.add(z77Var2);
                    }
                    g8bVar.J = Math.max(arrayList5.size(), gtdVar.count);
                    if (gtdVar.stories.isEmpty()) {
                        g8bVar.J = arrayList5.size();
                    }
                    if (arrayList5.size() < gtdVar.count && !gtdVar.stories.isEmpty()) {
                        str = gtdVar.next_offset;
                    }
                    g8bVar.H = str;
                    g8bVar.G = false;
                    pm.r(i8bVar);
                    pm.h3(i8bVar);
                    break;
                }
                break;
            case 27:
                h8b h8bVar = (h8b) obj2;
                TLObject tLObject4 = (TLObject) obj;
                ArrayList arrayList8 = h8bVar.g;
                ArrayList arrayList9 = h8bVar.h;
                if (tLObject4 instanceof zsd) {
                    zsd zsdVar = (zsd) tLObject4;
                    ArrayList arrayList10 = new ArrayList(zsdVar.albums.size());
                    ArrayList<c0d> arrayList11 = zsdVar.albums;
                    int size3 = arrayList11.size();
                    int i7 = 0;
                    while (i7 < size3) {
                        c0d c0dVar = arrayList11.get(i7);
                        i7++;
                        arrayList10.add(m8b.a(c0dVar));
                    }
                    arrayList9.clear();
                    arrayList9.addAll(arrayList10);
                    arrayList8.clear();
                    arrayList8.addAll(arrayList10);
                    h8bVar.f = true;
                    h8bVar.e = false;
                    h8bVar.g(true);
                    break;
                } else if (tLObject4 instanceof atd) {
                    arrayList9.clear();
                    arrayList9.addAll(arrayList8);
                    h8bVar.f = true;
                    h8bVar.e = false;
                    ws7.f(h8bVar.a).k(ws7.p3, Long.valueOf(h8bVar.b), h8bVar);
                    break;
                }
                break;
            case 28:
                h8b h8bVar2 = (h8b) obj2;
                ArrayList arrayList12 = h8bVar2.h;
                arrayList12.clear();
                arrayList12.addAll((List) obj);
                h8bVar2.d = true;
                h8bVar2.e = false;
                h8bVar2.d();
                ws7.f(h8bVar2.a).k(ws7.p3, Long.valueOf(h8bVar2.b), h8bVar2);
                break;
            default:
                ((yjf) obj).a((l8b) obj2);
                break;
        }
    }

    public /* synthetic */ jua(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
