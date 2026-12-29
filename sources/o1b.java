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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class o1b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ o1b(h7b h7bVar, boolean[] zArr, nbf nbfVar) {
        this.a = (byte) 16;
        this.b = zArr;
        this.c = nbfVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Document document;
        boolean z;
        String a0;
        bxb O0;
        dc7 messageObject;
        iic iicVar;
        iic iicVar2;
        Uri build;
        byte b = this.a;
        int i = 4;
        byte b2 = 3;
        byte b3 = 2;
        ArrayList<lic> arrayList = null;
        r12 = null;
        String str = null;
        arrayList = null;
        arrayList = null;
        arrayList = null;
        int i2 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                v4b v4bVar = (v4b) obj2;
                xrc xrcVar = (xrc) obj;
                em9 em9Var = v4bVar.Q2;
                if (em9Var != null) {
                    v4bVar.dismiss();
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) v4bVar.q1();
                    hn9 hn9Var = em9Var.a;
                    xm9 xm9Var = hn9Var.d;
                    if (tL_starGiftUnique != null && xrcVar != null) {
                        n25 n25Var = hn9Var.y;
                        if (n25Var != null) {
                            n25Var.x.a(tL_starGiftUnique.gift_id);
                            hn9Var.y.j();
                        }
                        HashSet hashSet = xm9Var.m;
                        HashSet hashSet2 = xm9Var.o;
                        HashSet hashSet3 = xm9Var.n;
                        hashSet.clear();
                        hashSet3.clear();
                        hashSet2.clear();
                        xm9Var.E = true;
                        xm9Var.w(null);
                        hn9Var.O = null;
                        if (xm9Var.n() || !xm9Var.b.contains(Long.valueOf(tL_starGiftUnique.gift_id))) {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(Long.valueOf(tL_starGiftUnique.gift_id));
                            xm9Var.u(arrayList2);
                        }
                        xm9Var.E = false;
                        if (xrcVar instanceof lsc) {
                            TLRPC.Document document2 = ((lsc) xrcVar).document;
                            if (document2 != null) {
                                xm9Var.m.add(Long.valueOf(document2.id));
                            }
                        } else if (xrcVar instanceof jsc) {
                            hashSet3.add(Integer.valueOf(((jsc) xrcVar).backdrop_id));
                        } else if ((xrcVar instanceof psc) && (document = ((psc) xrcVar).document) != null) {
                            hashSet2.add(Long.valueOf(document.id));
                        }
                        xm9Var.s();
                        hn9Var.E0();
                        break;
                    }
                }
                break;
            case 1:
                v4b v4bVar2 = (v4b) obj2;
                Long l = (Long) obj;
                String str2 = (l.longValue() >= 0 || (O0 = mk7.w1(v4bVar2.a).O0(Long.valueOf(-l.longValue()))) == null) ? "" : O0.title;
                v41 i3 = v4bVar2.i();
                if (TextUtils.isEmpty(str2)) {
                    a0 = fj6.M0(2131749305, null);
                    z = true;
                } else {
                    z = true;
                    a0 = fj6.a0(null, null, 2131749306, str2);
                }
                o41 Q = i3.Q(R.raw.contact_check, 36, nm.X2(a0));
                Q.u = z;
                Q.j();
                break;
            case 2:
                pz5 pz5Var = (pz5) obj;
                Runnable runnable = ((Runnable[]) obj2)[0];
                if (runnable != null) {
                    runnable.run();
                }
                pz5Var.a(0L);
                break;
            case 3:
                v4b v4bVar3 = (v4b) obj2;
                if (((h7b) obj).e) {
                    v4bVar3.e2.setLoading(false);
                    v4bVar3.k1();
                    break;
                } else {
                    o41 Q2 = v4bVar3.i().Q(R.raw.error, 36, fj6.a0(null, null, 2131743293, "NO_BALANCE"));
                    Q2.u = true;
                    Q2.j();
                    break;
                }
            case 4:
                TextView textView = (TextView) obj2;
                CharSequence charSequence = (CharSequence) obj;
                int width = (textView.getWidth() - textView.getPaddingLeft()) - textView.getPaddingRight();
                if (width > 0 && (charSequence instanceof Spanned)) {
                    Spanned spanned = (Spanned) charSequence;
                    t61[] t61VarArr = (t61[]) spanned.getSpans(0, spanned.length(), t61.class);
                    float f = width;
                    if (Layout.getDesiredWidth(charSequence, textView.getPaint()) > f) {
                        if (t61VarArr.length == 0) {
                            charSequence = TextUtils.ellipsize(charSequence, textView.getPaint(), f, TextUtils.TruncateAt.END);
                        } else {
                            int max = Math.max(0, spanned.getSpanStart(t61VarArr[0]) - 1);
                            CharSequence subSequence = charSequence.subSequence(0, max);
                            CharSequence subSequence2 = charSequence.subSequence(max, charSequence.length());
                            charSequence = TextUtils.concat(TextUtils.ellipsize(subSequence, textView.getPaint(), Math.max(0.0f, (f - Layout.getDesiredWidth(subSequence2, textView.getPaint())) - nm.M(1.0f)), TextUtils.TruncateAt.END), subSequence2);
                        }
                    }
                    if (!TextUtils.equals(charSequence, textView.getText())) {
                        textView.setText(charSequence);
                        break;
                    }
                }
                break;
            case 5:
                Boolean bool = Boolean.FALSE;
                ((wq2) obj2).a(bool);
                ((wy6) obj).a(bool);
                break;
            case 6:
                ((v4b) obj2).i().g0((TLRPC.TL_error) obj, false);
                break;
            case 7:
                mk7.w1(((v4b) obj2).a).d4((y1d) ((TLObject) obj), false);
                break;
            case 8:
                v4b v4bVar4 = (v4b) obj2;
                v41.b0((yv1) obj).L(R.raw.gift, fj6.M0(2131744516, null), nm.X2(fj6.a0(null, null, 2131744514, gj3.s(v4bVar4.R1))), fj6.M0(2131744515, null), new p2b(v4bVar4, b2)).k(true);
                break;
            case 9:
                v4b v4bVar5 = (v4b) obj2;
                ((boolean[]) obj)[0] = true;
                v4bVar5.e2.setLoading(false);
                v4bVar5.k1();
                break;
            case 10:
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) obj;
                h50.w(fj6.a0(null, null, 2131749307, tL_starGiftUnique2.title + " #" + tL_starGiftUnique2.num), ((v4b) obj2).i(), R.raw.ic_delete, 36);
                break;
            case 11:
                ((v4b) obj2).v2((CharSequence) obj);
                break;
            case 12:
                ((v4b) obj2).J1((djd) obj);
                break;
            case 13:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((ze) obj2).dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    if (tL_error == null || !"STARGIFT_ALREADY_BURNED".equalsIgnoreCase(tL_error.text)) {
                        eu2.v(null, 2131743296, v41.b0(T), R.raw.error, 36);
                        break;
                    } else {
                        eu2.v(null, 2131743295, v41.b0(T), R.raw.fire_on, 36);
                        break;
                    }
                }
                break;
            case 14:
                j5b j5bVar = (j5b) obj2;
                yv1 yv1Var = (yv1) obj;
                hh0 hh0Var = j5bVar.b;
                if (hh0Var != null) {
                    try {
                        hh0Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    j5bVar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                    hh0 hh0Var2 = j5bVar.b;
                    if (hh0Var2 instanceof pd2) {
                        messageObject = ((pd2) hh0Var2).getPrimaryMessageObject();
                        if (messageObject != null) {
                            TLRPC.Message message = messageObject.k;
                            if (message != null && (iicVar2 = message.reactions) != null) {
                                arrayList = iicVar2.top_reactors;
                            }
                        }
                    } else if ((hh0Var2 instanceof pm1) && (messageObject = ((pm1) hh0Var2).getMessageObject()) != null) {
                        TLRPC.Message message2 = messageObject.k;
                        if (message2 != null && (iicVar = message2.reactions) != null) {
                            arrayList = iicVar.top_reactors;
                        }
                    }
                    ArrayList<lic> arrayList3 = arrayList;
                    f7b f7bVar = h7b.v(messageObject.K1, false).B;
                    if (f7bVar != null) {
                        f7bVar.b();
                    }
                    dxb dxbVar = yv1Var.y8;
                    dc7 dc7Var = messageObject;
                    cab cabVar = new cab(j5bVar.getContext(), yv1Var.getCurrentAccount(), yv1Var.a(), yv1Var, dc7Var, arrayList3, dxbVar == null || dxbVar.paid_reactions_available, false, 0L, yv1Var.getResourceProvider());
                    dc7Var.j1();
                    hh0 hh0Var3 = j5bVar.b;
                    cabVar.O1 = yv1Var;
                    cabVar.P1 = hh0Var3;
                    cabVar.show();
                    break;
                }
                break;
            case 15:
                TLObject tLObject = (TLObject) obj2;
                fq9 fq9Var = (fq9) obj;
                if (tLObject instanceof uid) {
                    fq9Var.a((uid) tLObject);
                    break;
                } else {
                    fq9Var.a(null);
                    break;
                }
            case 16:
                boolean[] zArr = (boolean[]) obj2;
                nbf nbfVar = (nbf) obj;
                if (!zArr[0]) {
                    nbfVar.a("cancelled", 0L);
                    zArr[0] = true;
                    break;
                }
                break;
            case 17:
                y6b y6bVar = (y6b) obj2;
                TLObject tLObject2 = (TLObject) obj;
                ArrayList arrayList4 = y6bVar.l;
                int i4 = y6bVar.a;
                if (tLObject2 instanceof cid) {
                    cid cidVar = (cid) tLObject2;
                    mk7.w1(i4).o4(cidVar.users, false);
                    mk7.w1(i4).h4(cidVar.chats, false);
                    if (cidVar.gifts.size() > 0) {
                        voc vocVar = cidVar.gifts.get(0);
                        int i5 = 0;
                        while (i5 < arrayList4.size() && ((voc) arrayList4.get(i5)).pinned_to_top) {
                            i5++;
                        }
                        arrayList4.add(i5, vocVar);
                        ex7.f(i4).k(ex7.M3, Long.valueOf(y6bVar.b), y6bVar);
                        break;
                    }
                }
                break;
            case 18:
                new v41(((dz0[]) obj2)[0].H, (ule) obj).Q(R.raw.copy, 36, fj6.M0(2131744367, null)).k(false);
                break;
            case 19:
                cab cabVar2 = (cab) obj2;
                cabVar2.M1 = true;
                cabVar2.A0(new d7b((f7b) obj, b3));
                nm.i3(new m9b(cabVar2, (byte) 1), 240L);
                break;
            case 20:
                ccb ccbVar = (ccb) obj;
                zd3 zd3Var = (zd3) ((xd1) ((h39) obj2).b).f;
                zd3Var.getClass();
                jn5 jn5Var = (jn5) zd3Var.b;
                wyh.q(jn5Var.k);
                fv5 fv5Var = ccbVar.e;
                HashSet hashSet4 = jn5Var.h;
                yr4 listIterator = fv5Var.listIterator(0);
                while (listIterator.hasNext()) {
                    acb acbVar = (acb) listIterator.next();
                    Object obj3 = acbVar.a;
                    bcb bcbVar = acbVar.c;
                    String str3 = acbVar.b;
                    if (hashSet4.contains(obj3) && !hashSet4.contains(str3)) {
                        dv5 dv5Var = new dv5(i);
                        dv5 dv5Var2 = new dv5(i);
                        fv5 fv5Var2 = jn5Var.d;
                        jv5 jv5Var = bcbVar.c;
                        int size = fv5Var2.size();
                        int i6 = i2;
                        while (i6 < size) {
                            Object obj4 = fv5Var2.get(i6);
                            i6++;
                            int i7 = i2;
                            fo5 fo5Var = (fo5) obj4;
                            Uri uri = (Uri) fo5Var.b.get(obj3);
                            String str4 = fo5Var.a.b;
                            uri.getClass();
                            if (jv5Var.containsKey(str4)) {
                                build = (Uri) jv5Var.get(str4);
                                build.getClass();
                            } else {
                                build = jn5.b(uri, bcbVar).build();
                            }
                            if (build != null) {
                                dv5Var.c(build);
                                dv5Var2.c(uri);
                            }
                            i2 = i7;
                        }
                        int i8 = i2;
                        jn5.d(acbVar, jn5Var.e, dv5Var, dv5Var2);
                        jn5.d(acbVar, jn5Var.f, dv5Var, dv5Var2);
                        jn5.d(acbVar, jn5Var.g, dv5Var, dv5Var2);
                        hashSet4.add(str3);
                        be3 be3Var = jn5Var.b;
                        gj9 g = dv5Var.g();
                        gj9 g2 = dv5Var2.g();
                        HashMap hashMap = ((fe3) be3Var.b).d;
                        wyh.q(g.d == g2.d ? 1 : i8);
                        for (int i9 = i8; i9 < g.d; i9++) {
                            ee3 ee3Var = (ee3) hashMap.get(g2.get(i9));
                            ee3Var.getClass();
                            Uri uri2 = (Uri) g.get(i9);
                            ee3Var.a.b.put(str3, uri2);
                            HashMap hashMap2 = ee3Var.b;
                            de3 de3Var = (de3) hashMap2.get(uri2);
                            if (de3Var == null) {
                                hashMap2.put(uri2, new de3(ee3Var.d, uri2, str3));
                            } else {
                                de3Var.b.add(str3);
                            }
                            hashMap.put(uri2, ee3Var);
                        }
                        i2 = i8;
                        i = 4;
                    }
                }
                jn5Var.m = ccbVar.d;
                jn5Var.e(-9223372036854775807L);
                break;
            case 21:
                fdb fdbVar = (fdb) obj2;
                fdbVar.K = false;
                cdb[] cdbVarArr = (cdb[]) ((ArrayList) obj).toArray(new cdb[0]);
                fdbVar.L = cdbVarArr;
                if (cdbVarArr.length > 0) {
                    fdbVar.f0.setScaleX(0.3f);
                    fdbVar.f0.setScaleY(0.3f);
                    fdbVar.f0.setAlpha(0.0f);
                    fdbVar.f0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).setInterpolator(i63.f).start();
                    break;
                }
                break;
            case 22:
                kdb kdbVar = (kdb) obj2;
                TLRPC.Document document3 = (TLRPC.Document) obj;
                if (kdbVar.r.documents.isEmpty()) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = kdbVar.r;
                    if (tL_messages_stickerSet.set.thumb_document_id == document3.id) {
                        tL_messages_stickerSet.documents.add(document3);
                        kdbVar.d(kdbVar.r, kdbVar.f, kdbVar.s);
                        break;
                    }
                }
                break;
            case 23:
                ((StickersActivity) obj2).z0((kdb) obj);
                break;
            case 24:
                ex7 f2 = ex7.f(t9f.w0);
                Boolean bool2 = Boolean.FALSE;
                f2.m(ex7.y3, bool2, (TLObject) obj2, (TLRPC.Document) obj, null, bool2);
                break;
            case 25:
                xw1 xw1Var = (xw1) obj2;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                if (xw1Var != null) {
                    xw1Var.a(Boolean.valueOf(tL_error2 == null));
                    break;
                }
                break;
            case 26:
                kfb kfbVar = (kfb) obj2;
                TLObject tLObject3 = (TLObject) obj;
                mfb mfbVar = kfbVar.q;
                int i10 = kfbVar.c;
                ArrayList arrayList5 = kfbVar.i;
                kfbVar.I = 0;
                if (tLObject3 instanceof mkd) {
                    mkd mkdVar = (mkd) tLObject3;
                    mk7.w1(i10).o4(mkdVar.users, false);
                    mk7.w1(i10).h4(mkdVar.chats, false);
                    ArrayList<i3c> arrayList6 = mkdVar.stories;
                    int size2 = arrayList6.size();
                    int i11 = 0;
                    while (i11 < size2) {
                        i3c i3cVar = arrayList6.get(i11);
                        i11++;
                        i3c i3cVar2 = i3cVar;
                        i3cVar2.storyItem.dialogId = gj3.n(i3cVar2.peer);
                        i3cVar2.storyItem.messageId = arrayList5.size();
                        dc7 dc7Var2 = new dc7(i10, i3cVar2.storyItem);
                        dc7Var2.s0(false);
                        ArrayList arrayList7 = new ArrayList();
                        arrayList7.add(Integer.valueOf(arrayList5.size()));
                        kfbVar.F.add(arrayList7);
                        arrayList5.add(dc7Var2);
                    }
                    kfbVar.J = Math.max(arrayList5.size(), mkdVar.count);
                    if (mkdVar.stories.isEmpty()) {
                        kfbVar.J = arrayList5.size();
                    }
                    if (arrayList5.size() < mkdVar.count && !mkdVar.stories.isEmpty()) {
                        str = mkdVar.next_offset;
                    }
                    kfbVar.H = str;
                    kfbVar.G = false;
                    nm.r(mfbVar);
                    nm.h3(mfbVar);
                    break;
                }
                break;
            case 27:
                lfb lfbVar = (lfb) obj2;
                ArrayList arrayList8 = lfbVar.h;
                arrayList8.clear();
                arrayList8.addAll((List) obj);
                lfbVar.d = true;
                lfbVar.e = false;
                lfbVar.d();
                ex7.f(lfbVar.a).k(ex7.p3, Long.valueOf(lfbVar.b), lfbVar);
                break;
            case 28:
                lfb lfbVar2 = (lfb) obj2;
                TLObject tLObject4 = (TLObject) obj;
                ArrayList arrayList9 = lfbVar2.g;
                ArrayList arrayList10 = lfbVar2.h;
                if (tLObject4 instanceof gkd) {
                    gkd gkdVar = (gkd) tLObject4;
                    ArrayList arrayList11 = new ArrayList(gkdVar.albums.size());
                    ArrayList<puc> arrayList12 = gkdVar.albums;
                    int size3 = arrayList12.size();
                    int i12 = 0;
                    while (i12 < size3) {
                        puc pucVar = arrayList12.get(i12);
                        i12++;
                        arrayList11.add(qfb.a(pucVar));
                    }
                    arrayList10.clear();
                    arrayList10.addAll(arrayList11);
                    arrayList9.clear();
                    arrayList9.addAll(arrayList11);
                    lfbVar2.f = true;
                    lfbVar2.e = false;
                    lfbVar2.g(true);
                    break;
                } else if (tLObject4 instanceof hkd) {
                    arrayList10.clear();
                    arrayList10.addAll(arrayList9);
                    lfbVar2.f = true;
                    lfbVar2.e = false;
                    ex7.f(lfbVar2.a).k(ex7.p3, Long.valueOf(lfbVar2.b), lfbVar2);
                    break;
                }
                break;
            default:
                ((ubf) obj).a((pfb) obj2);
                break;
        }
    }

    public /* synthetic */ o1b(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
