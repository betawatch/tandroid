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
import org.telegram.ui.Components.e0;
import org.telegram.ui.Components.w;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ixa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ixa(int i, Object obj, Object obj2, Object obj3, byte b) {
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
                kxa kxaVar = (kxa) obj3;
                TLObject tLObject = (TLObject) obj;
                String str = (String) obj2;
                HashMap hashMap = kxaVar.w;
                if (i3 != kxaVar.H) {
                    return;
                }
                kxaVar.y = 0;
                if (tLObject instanceof TL_account.webPagePreview) {
                    TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject;
                    kq7.w1(kxaVar.c).q4(webpagepreview.users, false);
                    kq7.w1(kxaVar.c).j4(webpagepreview.chats, false);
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
                            kxaVar.x = webPage;
                            kxa.a(kxaVar.a[0], webPage, str);
                            return;
                        }
                        if (webPage instanceof TLRPC.TL_webPagePending) {
                            kxaVar.x = webPage;
                            return;
                        }
                        if (webPage instanceof TLRPC.TL_webPageEmpty) {
                            kxaVar.x = null;
                            if (kxaVar.b != 0) {
                                kxaVar.b = (byte) 0;
                                jxa jxaVar = kxaVar.L;
                                if (jxaVar != null) {
                                    ((fn3) jxaVar).h(0);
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
                dl.c0(i3, (TLRPC.TL_error) obj, ((s1b) obj3).k1, (a5d) obj2, new Object[0]);
                return;
            case 2:
                ((s1b) obj3).T0((vh7) obj, (View) obj2, i3, false);
                return;
            case 3:
                ((s1b) obj3).H0(i3, (TL_stories.StoryItem) obj, (String) obj2);
                return;
            case 4:
                p0b p0bVar = (p0b) obj3;
                ArrayList arrayList = (ArrayList) obj;
                String str2 = (String) obj2;
                s1b s1bVar = p0bVar.w;
                if (p0bVar.h != 0) {
                    if (i3 == p0bVar.n) {
                        int b2 = p0bVar.b();
                        p0bVar.f = arrayList;
                        p0bVar.s--;
                        int b3 = p0bVar.b();
                        if (p0bVar.s == 0 || b3 != 0) {
                            s1bVar.D1(false);
                        }
                        int i4 = 0;
                        while (true) {
                            o0b[] o0bVarArr = s1bVar.b0;
                            if (i4 < o0bVarArr.length) {
                                o0b o0bVar = o0bVarArr[i4];
                                if (o0bVar.y == p0bVar.r) {
                                    if (p0bVar.s == 0 && b3 == 0) {
                                        o0bVar.r.d.setText(qo6.a0("NoResultFoundFor", null, 2131747735, str2));
                                        o0bVarArr[i4].r.f.setVisibility(8);
                                        o0bVarArr[i4].r.e(false, true);
                                    } else if (b2 == 0) {
                                        s1bVar.j(o0bVar.h, 0, null);
                                    }
                                }
                                i4++;
                            } else {
                                p0bVar.f();
                            }
                        }
                    }
                    p0bVar.h = 0;
                    return;
                }
                return;
            case 5:
                c4b c4bVar = (c4b) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                String str3 = (String) obj2;
                String str4 = c4bVar.U;
                c4bVar.d = i3 > 0 ? i3 : -1;
                c4bVar.f.clear();
                c4bVar.h = c4bVar.getConnectionsManager().getCurrentTime();
                c4bVar.S = "ok";
                c4bVar.X = null;
                c4bVar.V = true;
                c4bVar.b(updates, "bind");
                c4bVar.V = false;
                c4bVar.D();
                c4bVar.i(str3, str4);
                return;
            case 6:
                int i5 = this.b;
                geb gebVar = new geb((Context) obj3, i5, mfe.h(i5).e(), (krd) obj, null);
                gebVar.n2((TL_stars.SavedStarGift) obj2, null);
                gebVar.show();
                return;
            case 7:
                umb umbVar = (umb) obj3;
                umbVar.m((Bitmap) obj, this.b, umbVar.a0, umbVar.b0, (wq8) obj2);
                return;
            case 8:
                fpb fpbVar = (fpb) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) obj2;
                AbstractSet abstractSet = fpbVar.k;
                int i6 = fpbVar.f;
                AbstractSet abstractSet2 = fpbVar.l;
                fpbVar.A = -1;
                StringBuilder sb = new StringBuilder("StoriesList ");
                byte b4 = fpbVar.e;
                sb.append((int) b4);
                sb.append("{");
                long j = fpbVar.d;
                sb.append(j);
                sb.append("} loaded {");
                sb.append(npb.k0(arrayList2));
                de9.r("}", sb);
                ArrayList arrayList3 = fpbVar.g;
                arrayList3.clear();
                arrayList3.addAll(tL_stories_stories.pinned_to_top);
                int i7 = fpbVar.c;
                kq7.w1(i7).q4(tL_stories_stories.users, false);
                kq7.w1(i7).j4(tL_stories_stories.chats, false);
                at7.b0(i7).r1(tL_stories_stories.users, tL_stories_stories.chats, true, true);
                fpbVar.u = false;
                fpbVar.s = tL_stories_stories.count;
                for (int i8 = 0; i8 < arrayList2.size(); i8++) {
                    fpbVar.t((vh7) arrayList2.get(i8), false);
                }
                boolean z = abstractSet2.size() >= fpbVar.s;
                fpbVar.r = z;
                if (z) {
                    Iterator it2 = abstractSet.iterator();
                    while (it2.hasNext()) {
                        Integer num = (Integer) it2.next();
                        int intValue = num.intValue();
                        if (!abstractSet2.contains(num)) {
                            it2.remove();
                            fpbVar.u(intValue, false);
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
                    int n = fpbVar.n();
                    Iterator it3 = abstractSet.iterator();
                    while (it3.hasNext()) {
                        Integer num3 = (Integer) it3.next();
                        int intValue3 = num3.intValue();
                        if (!abstractSet2.contains(num3) && intValue3 >= i3 && intValue3 <= n) {
                            it3.remove();
                            fpbVar.u(intValue3, false);
                        }
                    }
                }
                fpbVar.d(true);
                if (fpbVar.r) {
                    HashMap hashMap2 = fpb.B;
                    if (hashMap2 == null) {
                        hashMap2 = new HashMap();
                        fpb.B = hashMap2;
                    }
                    hashMap2.put(Integer.valueOf(Objects.hash(Integer.valueOf(i7), Integer.valueOf(b4), Long.valueOf(j), Integer.valueOf(i6))), Long.valueOf(System.currentTimeMillis()));
                } else {
                    fpbVar.w();
                }
                fpbVar.x();
                return;
            case 9:
                ((jrb) obj3).k(i3, (crb) obj, (t63) obj2, null);
                return;
            case 10:
                czb czbVar = (czb) obj3;
                String[] strArr = (String[]) obj;
                String str5 = (String) obj2;
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int i10 = czbVar.a;
                q57.e0(i10).X(strArr, str5, true, new yh(czbVar, str5, this.b, hashSet, arrayList5), pxa.D && mfe.h(i10).p());
                return;
            case 11:
                czb czbVar2 = (czb) obj3;
                String str6 = (String) obj2;
                ArrayList arrayList6 = (ArrayList) obj;
                if (i3 == czbVar2.O) {
                    czbVar2.N = str6;
                    czbVar2.M = (byte) 2;
                    arrayList6.remove(arrayList6.size() - 1);
                    if (arrayList6.isEmpty()) {
                        czbVar2.y = true;
                        czbVar2.f();
                        return;
                    }
                    czbVar2.y = false;
                    czbVar2.w = false;
                    czbVar2.b();
                    asb asbVar = czbVar2.d;
                    if (asbVar != null) {
                        asbVar.setVisibility(0);
                        czbVar2.d.invalidate();
                    }
                    czbVar2.x = arrayList6;
                    ma2 ma2Var = czbVar2.f;
                    if (ma2Var != null) {
                        ma2Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 12:
                b1 b1Var = (b1) obj3;
                SparseIntArray sparseIntArray = (SparseIntArray) obj;
                np7 np7Var = (np7) obj2;
                if (i3 != ord.om) {
                    b1Var.run();
                    return;
                } else {
                    ord.cm = sparseIntArray;
                    np7Var.run();
                    return;
                }
            case 13:
                e0 e0Var = (e0) obj3;
                ArrayList arrayList7 = (ArrayList) obj;
                ArrayList arrayList8 = (ArrayList) obj2;
                ThemeEditorView.EditorAlert editorAlert = e0Var.r;
                w wVar = editorAlert.l1;
                if (i3 == e0Var.d) {
                    e0 e0Var2 = editorAlert.r1;
                    if (wVar.getAdapter() != e0Var2) {
                        editorAlert.y1 = editorAlert.z0();
                        wVar.setAdapter(e0Var2);
                        e0Var2.f();
                    }
                    boolean z2 = !e0Var.e.isEmpty() && arrayList7.isEmpty();
                    r6 = (e0Var.e.isEmpty() && arrayList7.isEmpty()) ? (byte) 1 : (byte) 0;
                    if (z2) {
                        editorAlert.y1 = editorAlert.z0();
                    }
                    e0Var.e = arrayList7;
                    e0Var.f = arrayList8;
                    e0Var.f();
                    if (r6 == 0 && !z2 && (i2 = editorAlert.y1) > 0) {
                        editorAlert.p1.g1(0, -i2);
                        editorAlert.y1 = -1000;
                    }
                    editorAlert.n1.c();
                    return;
                }
                return;
            case 14:
                wud wudVar = (wud) obj3;
                Bitmap bitmap = (Bitmap) obj2;
                Drawable drawable = ((si2) obj).b;
                if (drawable instanceof zu7) {
                    zu7 zu7Var = (zu7) drawable;
                    zu7Var.v(i3, wud.f(bitmap));
                    zu7Var.w(wudVar.P);
                    wudVar.invalidate();
                    return;
                }
                return;
            case 15:
                nxd nxdVar = (nxd) obj3;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) obj;
                rx1 rx1Var = (rx1) obj2;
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
                nxdVar.K.k.media = tL_messageMediaToDo;
                rx1Var.getSendMessagesHelper().s(nxdVar.K, null, null, null, null, null, null, null, false, false, null);
                rx1Var.Zd(false);
                nxdVar.b(false);
                return;
            case 16:
                c1e c1eVar = (c1e) obj3;
                ArrayList arrayList9 = (ArrayList) obj;
                ArrayList arrayList10 = (ArrayList) obj2;
                ArrayList arrayList11 = c1eVar.d;
                ArrayList arrayList12 = c1eVar.c;
                if (i3 == c1eVar.f) {
                    arrayList12.clear();
                    arrayList11.clear();
                    if (arrayList9 != null) {
                        arrayList12.addAll(arrayList9);
                        arrayList11.addAll(arrayList10);
                    }
                    c1eVar.f();
                    boolean isEmpty = arrayList12.isEmpty();
                    w94 w94Var = c1eVar.h.r;
                    if (isEmpty) {
                        w94Var.setVisibility(0);
                        return;
                    } else {
                        w94Var.setVisibility(8);
                        return;
                    }
                }
                return;
            case 17:
                tc0 tc0Var = (tc0) obj3;
                ld0 ld0Var = (ld0) obj;
                Runnable runnable = (Runnable) obj2;
                w9a w9aVar = (w9a) tc0Var.f;
                try {
                    try {
                        w9a w9aVar2 = (w9a) tc0Var.c;
                        Objects.requireNonNull(w9aVar2);
                        w9aVar.i(new cfe(w9aVar2, r6));
                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) ((Context) tc0Var.a).getSystemService("connectivity")).getActiveNetworkInfo();
                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                            w9aVar.i(new wg((Object) tc0Var, (Object) ld0Var, i3, (byte) 20));
                        } else {
                            tc0Var.a(ld0Var, i3);
                        }
                    } catch (u0c unused) {
                        ((t63) tc0Var.d).A(ld0Var, i3 + 1, false);
                    }
                    return;
                } finally {
                    runnable.run();
                }
            default:
                String str7 = (String) obj2;
                ((boolean[]) obj3)[0] = true;
                uge.g().edit().putBoolean(uge.d(i3, str7).concat("_accepted"), true).apply();
                uge.h(i3, str7, ((TLRPC.User) obj).id);
                return;
        }
    }

    public /* synthetic */ ixa(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ ixa(Object obj, int i, String str, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.e = str;
        this.d = obj2;
    }

    public /* synthetic */ ixa(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ ixa(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
