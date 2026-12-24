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
import org.telegram.tlgen.TLMethod_messages_editMessage;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.Components.d0;
import org.telegram.ui.Components.v;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aqa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ aqa(int i, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    /* JADX WARN: Removed duplicated region for block: B:241:0x04db  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x050a  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TLRPC.WebPage webPage;
        int i;
        int i2;
        byte b = this.a;
        int i3 = this.b;
        Object obj = this.d;
        Object obj2 = this.e;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                cqa cqaVar = (cqa) obj3;
                TLObject tLObject = (TLObject) obj;
                String str = (String) obj2;
                HashMap hashMap = cqaVar.w;
                if (i3 != cqaVar.E) {
                    return;
                }
                cqaVar.y = 0;
                if (tLObject instanceof TL_account.webPagePreview) {
                    TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject;
                    pk7.u1(cqaVar.c).m4(webpagepreview.users, false);
                    pk7.u1(cqaVar.c).f4(webpagepreview.chats, false);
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
                            cqaVar.x = webPage;
                            cqa.a(cqaVar.a[0], webPage, str);
                            return;
                        }
                        if (webPage instanceof TLRPC.TL_webPagePending) {
                            cqaVar.x = webPage;
                            return;
                        }
                        if (webPage instanceof TLRPC.TL_webPageEmpty) {
                            cqaVar.x = null;
                            if (cqaVar.b != 0) {
                                cqaVar.b = (byte) 0;
                                bqa bqaVar = cqaVar.I;
                                if (bqaVar != null) {
                                    ((sj3) bqaVar).g(0);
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
            case 1:
                dk.c0(i3, (TLRPC.TL_error) obj, ((kua) obj3).h1, (TLMethod_messages_editMessage) obj2, new Object[0]);
                return;
            case 2:
                ((kua) obj3).T0((fc7) obj, (View) obj2, i3, false);
                return;
            case 3:
                ((kua) obj3).H0(i3, (TL_stories.StoryItem) obj, (String) obj2);
                return;
            case 4:
                hta htaVar = (hta) obj3;
                ArrayList arrayList = (ArrayList) obj;
                String str2 = (String) obj2;
                kua kuaVar = htaVar.w;
                if (htaVar.h != 0) {
                    if (i3 == htaVar.n) {
                        int b2 = htaVar.b();
                        htaVar.f = arrayList;
                        htaVar.s--;
                        int b3 = htaVar.b();
                        if (htaVar.s == 0 || b3 != 0) {
                            kuaVar.D1(false);
                        }
                        int i4 = 0;
                        while (true) {
                            gta[] gtaVarArr = kuaVar.V;
                            if (i4 < gtaVarArr.length) {
                                gta gtaVar = gtaVarArr[i4];
                                if (gtaVar.y == htaVar.r) {
                                    if (htaVar.s == 0 && b3 == 0) {
                                        gtaVar.r.d.setText(wi6.a0("NoResultFoundFor", null, 2131747763, str2));
                                        gtaVarArr[i4].r.f.setVisibility(8);
                                        gtaVarArr[i4].r.e(false, true);
                                    } else if (b2 == 0) {
                                        kuaVar.j(gtaVar.h, 0, null);
                                    }
                                }
                                i4++;
                            } else {
                                htaVar.f();
                            }
                        }
                    }
                    htaVar.h = 0;
                    return;
                }
                return;
            case 5:
                swa swaVar = (swa) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                String str3 = (String) obj2;
                String str4 = swaVar.R;
                swaVar.d = i3 > 0 ? i3 : -1;
                swaVar.f.clear();
                swaVar.h = swaVar.getConnectionsManager().getCurrentTime();
                swaVar.P = "ok";
                swaVar.U = null;
                swaVar.S = true;
                swaVar.b(updates, "bind");
                swaVar.S = false;
                swaVar.D();
                swaVar.i(str3, str4);
                return;
            case 6:
                int i5 = this.b;
                o6b o6bVar = new o6b((Context) obj3, i5, znc.h(i5).e(), (k0c) obj, null);
                o6bVar.n2((TL_stars.SavedStarGift) obj2, null);
                o6bVar.show();
                return;
            case 7:
                gfb gfbVar = (gfb) obj3;
                gfbVar.m((Bitmap) obj, this.b, gfbVar.U, gfbVar.V, (mk8) obj2);
                return;
            case 8:
                rhb rhbVar = (rhb) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) obj2;
                AbstractSet abstractSet = rhbVar.k;
                int i6 = rhbVar.f;
                AbstractSet abstractSet2 = rhbVar.l;
                rhbVar.A = -1;
                StringBuilder sb = new StringBuilder("StoriesList ");
                byte b4 = rhbVar.e;
                sb.append((int) b4);
                sb.append("{");
                long j = rhbVar.d;
                sb.append(j);
                sb.append("} loaded {");
                sb.append(yhb.k0(arrayList2));
                nu9.s("}", sb);
                ArrayList arrayList3 = rhbVar.g;
                arrayList3.clear();
                arrayList3.addAll(tL_stories_stories.pinned_to_top);
                int i7 = rhbVar.c;
                pk7.u1(i7).m4(tL_stories_stories.users, false);
                pk7.u1(i7).f4(tL_stories_stories.chats, false);
                en7.a0(i7).q1(tL_stories_stories.users, tL_stories_stories.chats, true, true);
                rhbVar.u = false;
                rhbVar.s = tL_stories_stories.count;
                for (int i8 = 0; i8 < arrayList2.size(); i8++) {
                    rhbVar.t((fc7) arrayList2.get(i8), false);
                }
                boolean z = abstractSet2.size() >= rhbVar.s;
                rhbVar.r = z;
                if (z) {
                    Iterator it2 = abstractSet.iterator();
                    while (it2.hasNext()) {
                        Integer num = (Integer) it2.next();
                        int intValue = num.intValue();
                        if (!abstractSet2.contains(num)) {
                            it2.remove();
                            rhbVar.u(intValue, false);
                        }
                    }
                } else if (i6 <= 0) {
                    if (i3 == -1) {
                        if (!abstractSet2.isEmpty()) {
                            ArrayList arrayList4 = new ArrayList(abstractSet2);
                            for (int i9 = 0; i9 < arrayList4.size(); i9++) {
                                Integer num2 = (Integer) arrayList4.get(i9);
                                int intValue2 = num2.intValue();
                                if (!arrayList3.contains(num2)) {
                                    i = intValue2;
                                    i3 = i;
                                }
                            }
                        }
                        i = -1;
                        i3 = i;
                    }
                    int n = rhbVar.n();
                    Iterator it3 = abstractSet.iterator();
                    while (it3.hasNext()) {
                        Integer num3 = (Integer) it3.next();
                        int intValue3 = num3.intValue();
                        if (!abstractSet2.contains(num3) && intValue3 >= i3 && intValue3 <= n) {
                            it3.remove();
                            rhbVar.u(intValue3, false);
                        }
                    }
                }
                rhbVar.d(true);
                if (rhbVar.r) {
                    HashMap hashMap2 = rhb.B;
                    if (hashMap2 == null) {
                        hashMap2 = new HashMap();
                        rhb.B = hashMap2;
                    }
                    hashMap2.put(Integer.valueOf(Objects.hash(Integer.valueOf(i7), Integer.valueOf(b4), Long.valueOf(j), Integer.valueOf(i6))), Long.valueOf(System.currentTimeMillis()));
                } else {
                    rhbVar.w();
                }
                rhbVar.x();
                return;
            case 9:
                ((wjb) obj3).k(i3, (pjb) obj, (ue3) obj2, null);
                return;
            case 10:
                nrb nrbVar = (nrb) obj3;
                String[] strArr = (String[]) obj;
                String str5 = (String) obj2;
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int i10 = nrbVar.a;
                uz6.e0(i10).X(strArr, str5, true, new yg(nrbVar, str5, this.b, hashSet, arrayList5), hqa.D && znc.h(i10).p());
                return;
            case 11:
                nrb nrbVar2 = (nrb) obj3;
                String str6 = (String) obj2;
                ArrayList arrayList6 = (ArrayList) obj;
                if (i3 == nrbVar2.L) {
                    nrbVar2.K = str6;
                    nrbVar2.J = (byte) 2;
                    arrayList6.remove(arrayList6.size() - 1);
                    if (arrayList6.isEmpty()) {
                        nrbVar2.y = true;
                        nrbVar2.f();
                        return;
                    }
                    nrbVar2.y = false;
                    nrbVar2.w = false;
                    nrbVar2.b();
                    lnb lnbVar = nrbVar2.d;
                    if (lnbVar != null) {
                        lnbVar.setVisibility(0);
                        nrbVar2.d.invalidate();
                    }
                    nrbVar2.x = arrayList6;
                    o82 o82Var = nrbVar2.f;
                    if (o82Var != null) {
                        o82Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 12:
                c1 c1Var = (c1) obj3;
                SparseIntArray sparseIntArray = (SparseIntArray) obj;
                sj7 sj7Var = (sj7) obj2;
                if (i3 != p0c.om) {
                    c1Var.run();
                    return;
                } else {
                    p0c.cm = sparseIntArray;
                    sj7Var.run();
                    return;
                }
            case 13:
                d0 d0Var = (d0) obj3;
                ArrayList arrayList7 = (ArrayList) obj;
                ArrayList arrayList8 = (ArrayList) obj2;
                ThemeEditorView.EditorAlert editorAlert = d0Var.r;
                v vVar = editorAlert.i1;
                if (i3 == d0Var.d) {
                    d0 d0Var2 = editorAlert.o1;
                    if (vVar.getAdapter() != d0Var2) {
                        editorAlert.v1 = editorAlert.z0();
                        vVar.setAdapter(d0Var2);
                        d0Var2.f();
                    }
                    boolean z2 = !d0Var.e.isEmpty() && arrayList7.isEmpty();
                    r6 = (d0Var.e.isEmpty() && arrayList7.isEmpty()) ? (byte) 1 : (byte) 0;
                    if (z2) {
                        editorAlert.v1 = editorAlert.z0();
                    }
                    d0Var.e = arrayList7;
                    d0Var.f = arrayList8;
                    d0Var.f();
                    if (r6 == 0 && !z2 && (i2 = editorAlert.v1) > 0) {
                        editorAlert.m1.g1(0, -i2);
                        editorAlert.v1 = -1000;
                    }
                    editorAlert.k1.c();
                    return;
                }
                return;
            case 14:
                v3c v3cVar = (v3c) obj3;
                Bitmap bitmap = (Bitmap) obj2;
                Drawable drawable = ((ug2) obj).b;
                if (drawable instanceof cp7) {
                    cp7 cp7Var = (cp7) drawable;
                    cp7Var.v(i3, v3c.f(bitmap));
                    cp7Var.w(v3cVar.M);
                    v3cVar.invalidate();
                    return;
                }
                return;
            case 15:
                m6c m6cVar = (m6c) obj3;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) obj;
                zv1 zv1Var = (zv1) obj2;
                int i11 = 0;
                while (i11 < tL_messageMediaToDo.todo.list.size()) {
                    if (tL_messageMediaToDo.todo.list.get(i11).id == i3) {
                        tL_messageMediaToDo.todo.list.remove(i11);
                        i11--;
                    }
                    i11++;
                }
                int i12 = 0;
                while (i12 < tL_messageMediaToDo.completions.size()) {
                    if (tL_messageMediaToDo.completions.get(i12).id == i3) {
                        tL_messageMediaToDo.completions.remove(i12);
                        if (tL_messageMediaToDo.completions.isEmpty()) {
                            tL_messageMediaToDo.flags &= -2;
                        }
                        i12--;
                    }
                    i12++;
                }
                m6cVar.H.k.media = tL_messageMediaToDo;
                zv1Var.getSendMessagesHelper().s(m6cVar.H, null, null, null, null, null, null, null, false, false, null);
                zv1Var.Ld(false);
                m6cVar.b(false);
                return;
            case 16:
                bac bacVar = (bac) obj3;
                ArrayList arrayList9 = (ArrayList) obj;
                ArrayList arrayList10 = (ArrayList) obj2;
                ArrayList arrayList11 = bacVar.d;
                ArrayList arrayList12 = bacVar.c;
                if (i3 == bacVar.f) {
                    arrayList12.clear();
                    arrayList11.clear();
                    if (arrayList9 != null) {
                        arrayList12.addAll(arrayList9);
                        arrayList11.addAll(arrayList10);
                    }
                    bacVar.f();
                    boolean isEmpty = arrayList12.isEmpty();
                    a64 a64Var = bacVar.h.r;
                    if (isEmpty) {
                        a64Var.setVisibility(0);
                        return;
                    } else {
                        a64Var.setVisibility(8);
                        return;
                    }
                }
                return;
            case 17:
                kb0 kb0Var = (kb0) obj3;
                cc0 cc0Var = (cc0) obj;
                Runnable runnable = (Runnable) obj2;
                w2a w2aVar = (w2a) kb0Var.f;
                try {
                    try {
                        w2a w2aVar2 = (w2a) kb0Var.c;
                        Objects.requireNonNull(w2aVar2);
                        w2aVar.g(new pnc(w2aVar2, r6));
                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) ((Context) kb0Var.a).getSystemService("connectivity")).getActiveNetworkInfo();
                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                            w2aVar.g(new wf((Object) kb0Var, (Object) cc0Var, i3, (byte) 20));
                        } else {
                            kb0Var.a(cc0Var, i3);
                        }
                    } catch (etb unused) {
                        ((ue3) kb0Var.d).D(cc0Var, i3 + 1, false);
                    }
                    return;
                } finally {
                    runnable.run();
                }
            default:
                String str7 = (String) obj2;
                ((boolean[]) obj3)[0] = true;
                fpc.g().edit().putBoolean(fpc.d(i3, str7).concat("_accepted"), true).apply();
                fpc.h(i3, str7, ((TLRPC.User) obj).id);
                return;
        }
    }

    public /* synthetic */ aqa(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ aqa(Object obj, int i, String str, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.e = str;
        this.d = obj2;
    }

    public /* synthetic */ aqa(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ aqa(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
