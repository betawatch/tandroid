// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.SparseIntArray;
import android.view.View;
import j$.util.Objects;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.Components.d0;
import org.telegram.ui.Components.v;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sla implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ sla(int i, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    /* JADX WARN: Removed duplicated region for block: B:232:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x04ab  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TLRPC.WebPage webPage;
        int i;
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj3;
                hv0 hv0Var = (hv0) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                if (userFull == null) {
                    hv0Var.a(Boolean.FALSE, "cancelled");
                    return;
                } else {
                    yla.b(i2, user, userFull, hv0Var);
                    return;
                }
            case 1:
                ima imaVar = (ima) obj3;
                ema emaVar = (ema) obj2;
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = imaVar.c;
                boolean z = emaVar != null;
                imaVar.d = z;
                if (!z || i2 < 0 || i2 >= arrayList2.size()) {
                    imaVar.i = arrayList;
                } else {
                    imaVar.a++;
                    ((hma) arrayList2.get(i2)).c++;
                    imaVar.g.edit().putInt(ss9.j(i2, "score"), ((hma) arrayList2.get(i2)).c).putInt("scoreall", imaVar.a).apply();
                    imaVar.i = null;
                }
                imaVar.e.a(emaVar);
                return;
            case 2:
                eoa eoaVar = (eoa) obj3;
                TLObject tLObject = (TLObject) obj2;
                String str = (String) obj;
                HashMap hashMap = eoaVar.w;
                if (i2 != eoaVar.E) {
                    return;
                }
                eoaVar.y = 0;
                if (tLObject instanceof TL_account.webPagePreview) {
                    TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject;
                    oj7.s1(eoaVar.c).k4(webpagepreview.users, false);
                    oj7.s1(eoaVar.c).d4(webpagepreview.chats, false);
                    TLRPC.MessageMedia messageMedia = webpagepreview.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                        webPage = ((TLRPC.TL_messageMediaWebPage) messageMedia).webpage;
                        if (!(webPage instanceof TLRPC.TL_webPage)) {
                            if (hashMap.size() > 5) {
                                Iterator it = hashMap.keySet().iterator();
                                while (it.hasNext() && hashMap.size() > 5) {
                                    it.next();
                                    it.remove();
                                }
                            }
                            hashMap.put(str, webPage);
                            eoaVar.x = webPage;
                            eoa.a(eoaVar.a[0], webPage, str);
                            return;
                        }
                        if (webPage instanceof TLRPC.TL_webPagePending) {
                            eoaVar.x = webPage;
                            return;
                        }
                        if (webPage instanceof TLRPC.TL_webPageEmpty) {
                            eoaVar.x = null;
                            if (eoaVar.b != 0) {
                                eoaVar.b = (byte) 0;
                                doa doaVar = eoaVar.I;
                                if (doaVar != null) {
                                    ((tj3) doaVar).f(0);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                webPage = null;
                if (!(webPage instanceof TLRPC.TL_webPage)) {
                }
            case 3:
                dk.c0(i2, (TLRPC.TL_error) obj2, ((tsa) obj3).y1, (TLRPC.TL_messages_editMessage) obj, new Object[0]);
                return;
            case 4:
                ((tsa) obj3).R0((db7) obj2, (View) obj, i2, false);
                return;
            case 5:
                ((tsa) obj3).F0(i2, (TL_stories.StoryItem) obj2, (String) obj);
                return;
            case 6:
                ora oraVar = (ora) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                String str2 = (String) obj;
                tsa tsaVar = oraVar.w;
                if (oraVar.h != 0) {
                    if (i2 == oraVar.n) {
                        int b2 = oraVar.b();
                        oraVar.f = arrayList3;
                        oraVar.s--;
                        int b3 = oraVar.b();
                        if (oraVar.s == 0 || b3 != 0) {
                            tsaVar.E1(false);
                        }
                        int i3 = 0;
                        while (true) {
                            nra[] nraVarArr = tsaVar.n0;
                            if (i3 < nraVarArr.length) {
                                nra nraVar = nraVarArr[i3];
                                if (nraVar.F == oraVar.r) {
                                    if (oraVar.s == 0 && b3 == 0) {
                                        nraVar.w.d.setText(ki6.a0("NoResultFoundFor", null, 2131747812, str2));
                                        nraVarArr[i3].w.f.setVisibility(8);
                                        nraVarArr[i3].w.e(false, true);
                                    } else if (b2 == 0) {
                                        tsaVar.j(nraVar.h, 0, null);
                                    }
                                }
                                i3++;
                            } else {
                                oraVar.f();
                            }
                        }
                    }
                    oraVar.h = 0;
                    return;
                }
                return;
            case 7:
                int i4 = this.b;
                v4b v4bVar = new v4b((Context) obj3, i4, ilc.h(i4).e(), (cyb) obj2, null);
                v4bVar.j2((TL_stars.SavedStarGift) obj, null);
                v4bVar.show();
                return;
            case 8:
                ldb ldbVar = (ldb) obj3;
                ldbVar.m((Bitmap) obj2, this.b, ldbVar.U, ldbVar.V, (xi8) obj);
                return;
            case 9:
                xfb xfbVar = (xfb) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) obj;
                AbstractSet abstractSet = xfbVar.k;
                int i5 = xfbVar.f;
                AbstractSet abstractSet2 = xfbVar.l;
                xfbVar.A = -1;
                StringBuilder sb = new StringBuilder("StoriesList ");
                byte b4 = xfbVar.e;
                sb.append((int) b4);
                sb.append("{");
                long j = xfbVar.d;
                sb.append(j);
                sb.append("} loaded {");
                sb.append(egb.k0(arrayList4));
                ss9.r("}", sb);
                ArrayList arrayList5 = xfbVar.g;
                arrayList5.clear();
                arrayList5.addAll(tL_stories_stories.pinned_to_top);
                int i6 = xfbVar.c;
                oj7.s1(i6).k4(tL_stories_stories.users, false);
                oj7.s1(i6).d4(tL_stories_stories.chats, false);
                cm7.a0(i6).q1(tL_stories_stories.users, tL_stories_stories.chats, true, true);
                xfbVar.u = false;
                xfbVar.s = tL_stories_stories.count;
                for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                    xfbVar.t((db7) arrayList4.get(i7), false);
                }
                boolean z2 = abstractSet2.size() >= xfbVar.s;
                xfbVar.r = z2;
                if (z2) {
                    Iterator it2 = abstractSet.iterator();
                    while (it2.hasNext()) {
                        Integer num = (Integer) it2.next();
                        int intValue = num.intValue();
                        if (!abstractSet2.contains(num)) {
                            it2.remove();
                            xfbVar.u(intValue, false);
                        }
                    }
                } else if (i5 <= 0) {
                    if (i2 == -1) {
                        if (!abstractSet2.isEmpty()) {
                            ArrayList arrayList6 = new ArrayList(abstractSet2);
                            for (int i8 = 0; i8 < arrayList6.size(); i8++) {
                                Integer num2 = (Integer) arrayList6.get(i8);
                                int intValue2 = num2.intValue();
                                if (!arrayList5.contains(num2)) {
                                    i2 = intValue2;
                                }
                            }
                        }
                        i2 = -1;
                    }
                    int n = xfbVar.n();
                    Iterator it3 = abstractSet.iterator();
                    while (it3.hasNext()) {
                        Integer num3 = (Integer) it3.next();
                        int intValue3 = num3.intValue();
                        if (!abstractSet2.contains(num3) && intValue3 >= i2 && intValue3 <= n) {
                            it3.remove();
                            xfbVar.u(intValue3, false);
                        }
                    }
                }
                xfbVar.d(true);
                if (xfbVar.r) {
                    HashMap hashMap2 = xfb.B;
                    if (hashMap2 == null) {
                        hashMap2 = new HashMap();
                        xfb.B = hashMap2;
                    }
                    hashMap2.put(Integer.valueOf(Objects.hash(Integer.valueOf(i6), Integer.valueOf(b4), Long.valueOf(j), Integer.valueOf(i5))), Long.valueOf(System.currentTimeMillis()));
                } else {
                    xfbVar.w();
                }
                xfbVar.x();
                return;
            case 10:
                ((xhb) obj3).j(i2, (phb) obj2, (lp3) obj, null);
                return;
            case 11:
                hpb hpbVar = (hpb) obj3;
                String[] strArr = (String[]) obj2;
                String str3 = (String) obj;
                HashSet hashSet = new HashSet();
                ArrayList arrayList7 = new ArrayList();
                int i9 = hpbVar.a;
                sy6.d0(i9).W(strArr, str3, true, new yg(hpbVar, str3, this.b, hashSet, arrayList7), joa.E && ilc.h(i9).p());
                return;
            case 12:
                hpb hpbVar2 = (hpb) obj3;
                String str4 = (String) obj2;
                ArrayList arrayList8 = (ArrayList) obj;
                if (i2 == hpbVar2.L) {
                    hpbVar2.K = str4;
                    hpbVar2.J = (byte) 2;
                    arrayList8.remove(arrayList8.size() - 1);
                    if (arrayList8.isEmpty()) {
                        hpbVar2.y = true;
                        hpbVar2.f();
                        return;
                    }
                    hpbVar2.y = false;
                    hpbVar2.w = false;
                    hpbVar2.b();
                    nib nibVar = hpbVar2.d;
                    if (nibVar != null) {
                        nibVar.setVisibility(0);
                        hpbVar2.d.invalidate();
                    }
                    hpbVar2.x = arrayList8;
                    t82 t82Var = hpbVar2.f;
                    if (t82Var != null) {
                        t82Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                c1 c1Var = (c1) obj3;
                SparseIntArray sparseIntArray = (SparseIntArray) obj2;
                qi7 qi7Var = (qi7) obj;
                if (i2 != gyb.om) {
                    c1Var.run();
                    return;
                } else {
                    gyb.cm = sparseIntArray;
                    qi7Var.run();
                    return;
                }
            case 14:
                d0 d0Var = (d0) obj3;
                ArrayList arrayList9 = (ArrayList) obj2;
                ArrayList arrayList10 = (ArrayList) obj;
                ThemeEditorView.EditorAlert editorAlert = d0Var.r;
                v vVar = editorAlert.i1;
                if (i2 == d0Var.d) {
                    d0 d0Var2 = editorAlert.o1;
                    if (vVar.getAdapter() != d0Var2) {
                        editorAlert.v1 = editorAlert.y0();
                        vVar.setAdapter(d0Var2);
                        d0Var2.f();
                    }
                    boolean z3 = !d0Var.e.isEmpty() && arrayList9.isEmpty();
                    r5 = (d0Var.e.isEmpty() && arrayList9.isEmpty()) ? (byte) 1 : (byte) 0;
                    if (z3) {
                        editorAlert.v1 = editorAlert.y0();
                    }
                    d0Var.e = arrayList9;
                    d0Var.f = arrayList10;
                    d0Var.f();
                    if (r5 == 0 && !z3 && (i = editorAlert.v1) > 0) {
                        editorAlert.m1.g1(0, -i);
                        editorAlert.v1 = -1000;
                    }
                    editorAlert.k1.c();
                    return;
                }
                return;
            case 15:
                l1c l1cVar = (l1c) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Drawable drawable = ((ug2) obj2).b;
                if (drawable instanceof ao7) {
                    ao7 ao7Var = (ao7) drawable;
                    ao7Var.v(i2, l1c.f(bitmap));
                    ao7Var.w(l1cVar.M);
                    l1cVar.invalidate();
                    return;
                }
                return;
            case 16:
                w3c w3cVar = (w3c) obj3;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) obj2;
                gw1 gw1Var = (gw1) obj;
                int i10 = 0;
                while (i10 < tL_messageMediaToDo.todo.list.size()) {
                    if (tL_messageMediaToDo.todo.list.get(i10).id == i2) {
                        tL_messageMediaToDo.todo.list.remove(i10);
                        i10--;
                    }
                    i10++;
                }
                int i11 = 0;
                while (i11 < tL_messageMediaToDo.completions.size()) {
                    if (tL_messageMediaToDo.completions.get(i11).id == i2) {
                        tL_messageMediaToDo.completions.remove(i11);
                        if (tL_messageMediaToDo.completions.isEmpty()) {
                            tL_messageMediaToDo.flags &= -2;
                        }
                        i11--;
                    }
                    i11++;
                }
                w3cVar.H.k.media = tL_messageMediaToDo;
                gw1Var.getSendMessagesHelper().s(w3cVar.H, null, null, null, null, null, null, null, false, false, null);
                gw1Var.Hd(false);
                w3cVar.b(false);
                return;
            case 17:
                m7c m7cVar = (m7c) obj3;
                ArrayList arrayList11 = (ArrayList) obj2;
                ArrayList arrayList12 = (ArrayList) obj;
                ArrayList arrayList13 = m7cVar.d;
                ArrayList arrayList14 = m7cVar.c;
                if (i2 == m7cVar.f) {
                    arrayList14.clear();
                    arrayList13.clear();
                    if (arrayList11 != null) {
                        arrayList14.addAll(arrayList11);
                        arrayList13.addAll(arrayList12);
                    }
                    m7cVar.f();
                    boolean isEmpty = arrayList14.isEmpty();
                    c64 c64Var = m7cVar.h.r;
                    if (isEmpty) {
                        c64Var.setVisibility(0);
                        return;
                    } else {
                        c64Var.setVisibility(8);
                        return;
                    }
                }
                return;
            default:
                kb0 kb0Var = (kb0) obj3;
                cc0 cc0Var = (cc0) obj2;
                Runnable runnable = (Runnable) obj;
                d1a d1aVar = (d1a) kb0Var.f;
                try {
                    try {
                        d1a d1aVar2 = (d1a) kb0Var.c;
                        Objects.requireNonNull(d1aVar2);
                        d1aVar.f(new xkc(d1aVar2, r5));
                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) ((Context) kb0Var.a).getSystemService("connectivity")).getActiveNetworkInfo();
                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                            d1aVar.f(new wf((Object) kb0Var, (Object) cc0Var, i2, (byte) 20));
                        } else {
                            kb0Var.a(cc0Var, i2);
                        }
                    } catch (yqb unused) {
                        ((lp3) kb0Var.d).C(cc0Var, i2 + 1, false);
                    }
                    return;
                } finally {
                    runnable.run();
                }
        }
    }

    public /* synthetic */ sla(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ sla(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ sla(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
