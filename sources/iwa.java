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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iwa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ iwa(int i, Object obj, Object obj2, Object obj3, byte b) {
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
                kwa kwaVar = (kwa) obj3;
                TLObject tLObject = (TLObject) obj;
                String str = (String) obj2;
                HashMap hashMap = kwaVar.w;
                if (i3 != kwaVar.H) {
                    return;
                }
                kwaVar.y = 0;
                if (tLObject instanceof TL_account.webPagePreview) {
                    TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject;
                    wp7.w1(kwaVar.c).q4(webpagepreview.users, false);
                    wp7.w1(kwaVar.c).j4(webpagepreview.chats, false);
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
                            kwaVar.x = webPage;
                            kwa.a(kwaVar.a[0], webPage, str);
                            return;
                        }
                        if (webPage instanceof TLRPC.TL_webPagePending) {
                            kwaVar.x = webPage;
                            return;
                        }
                        if (webPage instanceof TLRPC.TL_webPageEmpty) {
                            kwaVar.x = null;
                            if (kwaVar.b != 0) {
                                kwaVar.b = (byte) 0;
                                jwa jwaVar = kwaVar.L;
                                if (jwaVar != null) {
                                    ((en3) jwaVar).g(0);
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
                dl.c0(i3, (TLRPC.TL_error) obj, ((t0b) obj3).k1, (s3d) obj2, new Object[0]);
                return;
            case 2:
                ((t0b) obj3).T0((hh7) obj, (View) obj2, i3, false);
                return;
            case 3:
                ((t0b) obj3).H0(i3, (TL_stories.StoryItem) obj, (String) obj2);
                return;
            case 4:
                qza qzaVar = (qza) obj3;
                ArrayList arrayList = (ArrayList) obj;
                String str2 = (String) obj2;
                t0b t0bVar = qzaVar.w;
                if (qzaVar.h != 0) {
                    if (i3 == qzaVar.n) {
                        int b2 = qzaVar.b();
                        qzaVar.f = arrayList;
                        qzaVar.s--;
                        int b3 = qzaVar.b();
                        if (qzaVar.s == 0 || b3 != 0) {
                            t0bVar.D1(false);
                        }
                        int i4 = 0;
                        while (true) {
                            pza[] pzaVarArr = t0bVar.b0;
                            if (i4 < pzaVarArr.length) {
                                pza pzaVar = pzaVarArr[i4];
                                if (pzaVar.y == qzaVar.r) {
                                    if (qzaVar.s == 0 && b3 == 0) {
                                        pzaVar.r.d.setText(oo6.a0("NoResultFoundFor", null, 2131747735, str2));
                                        pzaVarArr[i4].r.f.setVisibility(8);
                                        pzaVarArr[i4].r.e(false, true);
                                    } else if (b2 == 0) {
                                        t0bVar.j(pzaVar.h, 0, null);
                                    }
                                }
                                i4++;
                            } else {
                                qzaVar.f();
                            }
                        }
                    }
                    qzaVar.h = 0;
                    return;
                }
                return;
            case 5:
                d3b d3bVar = (d3b) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                String str3 = (String) obj2;
                String str4 = d3bVar.U;
                d3bVar.d = i3 > 0 ? i3 : -1;
                d3bVar.f.clear();
                d3bVar.h = d3bVar.getConnectionsManager().getCurrentTime();
                d3bVar.S = "ok";
                d3bVar.X = null;
                d3bVar.V = true;
                d3bVar.b(updates, "bind");
                d3bVar.V = false;
                d3bVar.D();
                d3bVar.i(str3, str4);
                return;
            case 6:
                int i5 = this.b;
                hdb hdbVar = new hdb((Context) obj3, i5, aee.h(i5).e(), (bqd) obj, null);
                hdbVar.n2((TL_stars.SavedStarGift) obj2, null);
                hdbVar.show();
                return;
            case 7:
                vlb vlbVar = (vlb) obj3;
                vlbVar.m((Bitmap) obj, this.b, vlbVar.a0, vlbVar.b0, (wp8) obj2);
                return;
            case 8:
                gob gobVar = (gob) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) obj2;
                AbstractSet abstractSet = gobVar.k;
                int i6 = gobVar.f;
                AbstractSet abstractSet2 = gobVar.l;
                gobVar.A = -1;
                StringBuilder sb = new StringBuilder("StoriesList ");
                byte b4 = gobVar.e;
                sb.append((int) b4);
                sb.append("{");
                long j = gobVar.d;
                sb.append(j);
                sb.append("} loaded {");
                sb.append(nob.k0(arrayList2));
                dd9.r("}", sb);
                ArrayList arrayList3 = gobVar.g;
                arrayList3.clear();
                arrayList3.addAll(tL_stories_stories.pinned_to_top);
                int i7 = gobVar.c;
                wp7.w1(i7).q4(tL_stories_stories.users, false);
                wp7.w1(i7).j4(tL_stories_stories.chats, false);
                ms7.b0(i7).r1(tL_stories_stories.users, tL_stories_stories.chats, true, true);
                gobVar.u = false;
                gobVar.s = tL_stories_stories.count;
                for (int i8 = 0; i8 < arrayList2.size(); i8++) {
                    gobVar.t((hh7) arrayList2.get(i8), false);
                }
                boolean z = abstractSet2.size() >= gobVar.s;
                gobVar.r = z;
                if (z) {
                    Iterator it2 = abstractSet.iterator();
                    while (it2.hasNext()) {
                        Integer num = (Integer) it2.next();
                        int intValue = num.intValue();
                        if (!abstractSet2.contains(num)) {
                            it2.remove();
                            gobVar.u(intValue, false);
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
                    int n = gobVar.n();
                    Iterator it3 = abstractSet.iterator();
                    while (it3.hasNext()) {
                        Integer num3 = (Integer) it3.next();
                        int intValue3 = num3.intValue();
                        if (!abstractSet2.contains(num3) && intValue3 >= i3 && intValue3 <= n) {
                            it3.remove();
                            gobVar.u(intValue3, false);
                        }
                    }
                }
                gobVar.d(true);
                if (gobVar.r) {
                    HashMap hashMap2 = gob.B;
                    if (hashMap2 == null) {
                        hashMap2 = new HashMap();
                        gob.B = hashMap2;
                    }
                    hashMap2.put(Integer.valueOf(Objects.hash(Integer.valueOf(i7), Integer.valueOf(b4), Long.valueOf(j), Integer.valueOf(i6))), Long.valueOf(System.currentTimeMillis()));
                } else {
                    gobVar.w();
                }
                gobVar.x();
                return;
            case 9:
                ((kqb) obj3).k(i3, (dqb) obj, (s63) obj2, null);
                return;
            case 10:
                vxb vxbVar = (vxb) obj3;
                String[] strArr = (String[]) obj;
                String str5 = (String) obj2;
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int i10 = vxbVar.a;
                c57.e0(i10).X(strArr, str5, true, new yh(vxbVar, str5, this.b, hashSet, arrayList5), pwa.D && aee.h(i10).p());
                return;
            case 11:
                vxb vxbVar2 = (vxb) obj3;
                String str6 = (String) obj2;
                ArrayList arrayList6 = (ArrayList) obj;
                if (i3 == vxbVar2.O) {
                    vxbVar2.N = str6;
                    vxbVar2.M = (byte) 2;
                    arrayList6.remove(arrayList6.size() - 1);
                    if (arrayList6.isEmpty()) {
                        vxbVar2.y = true;
                        vxbVar2.f();
                        return;
                    }
                    vxbVar2.y = false;
                    vxbVar2.w = false;
                    vxbVar2.b();
                    brb brbVar = vxbVar2.d;
                    if (brbVar != null) {
                        brbVar.setVisibility(0);
                        vxbVar2.d.invalidate();
                    }
                    vxbVar2.x = arrayList6;
                    la2 la2Var = vxbVar2.f;
                    if (la2Var != null) {
                        la2Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 12:
                b1 b1Var = (b1) obj3;
                SparseIntArray sparseIntArray = (SparseIntArray) obj;
                zo7 zo7Var = (zo7) obj2;
                if (i3 != fqd.om) {
                    b1Var.run();
                    return;
                } else {
                    fqd.cm = sparseIntArray;
                    zo7Var.run();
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
                mtd mtdVar = (mtd) obj3;
                Bitmap bitmap = (Bitmap) obj2;
                Drawable drawable = ((ri2) obj).b;
                if (drawable instanceof lu7) {
                    lu7 lu7Var = (lu7) drawable;
                    lu7Var.v(i3, mtd.f(bitmap));
                    lu7Var.w(mtdVar.P);
                    mtdVar.invalidate();
                    return;
                }
                return;
            case 15:
                bwd bwdVar = (bwd) obj3;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) obj;
                qx1 qx1Var = (qx1) obj2;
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
                bwdVar.K.k.media = tL_messageMediaToDo;
                qx1Var.getSendMessagesHelper().s(bwdVar.K, null, null, null, null, null, null, null, false, false, null);
                qx1Var.Zd(false);
                bwdVar.b(false);
                return;
            case 16:
                qzd qzdVar = (qzd) obj3;
                ArrayList arrayList9 = (ArrayList) obj;
                ArrayList arrayList10 = (ArrayList) obj2;
                ArrayList arrayList11 = qzdVar.d;
                ArrayList arrayList12 = qzdVar.c;
                if (i3 == qzdVar.f) {
                    arrayList12.clear();
                    arrayList11.clear();
                    if (arrayList9 != null) {
                        arrayList12.addAll(arrayList9);
                        arrayList11.addAll(arrayList10);
                    }
                    qzdVar.f();
                    boolean isEmpty = arrayList12.isEmpty();
                    v94 v94Var = qzdVar.h.r;
                    if (isEmpty) {
                        v94Var.setVisibility(0);
                        return;
                    } else {
                        v94Var.setVisibility(8);
                        return;
                    }
                }
                return;
            case 17:
                tc0 tc0Var = (tc0) obj3;
                ld0 ld0Var = (ld0) obj;
                Runnable runnable = (Runnable) obj2;
                x8a x8aVar = (x8a) tc0Var.f;
                try {
                    try {
                        x8a x8aVar2 = (x8a) tc0Var.c;
                        Objects.requireNonNull(x8aVar2);
                        x8aVar.i(new qde(x8aVar2, r6));
                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) ((Context) tc0Var.a).getSystemService("connectivity")).getActiveNetworkInfo();
                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                            x8aVar.i(new wg((Object) tc0Var, (Object) ld0Var, i3, (byte) 20));
                        } else {
                            tc0Var.a(ld0Var, i3);
                        }
                    } catch (nzb unused) {
                        ((s63) tc0Var.d).A(ld0Var, i3 + 1, false);
                    }
                    return;
                } finally {
                    runnable.run();
                }
            default:
                String str7 = (String) obj2;
                ((boolean[]) obj3)[0] = true;
                ife.g().edit().putBoolean(ife.d(i3, str7).concat("_accepted"), true).apply();
                ife.h(i3, str7, ((TLRPC.User) obj).id);
                return;
        }
    }

    public /* synthetic */ iwa(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ iwa(Object obj, int i, String str, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.e = str;
        this.d = obj2;
    }

    public /* synthetic */ iwa(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ iwa(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
