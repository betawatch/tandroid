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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qla implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ qla(int i, Object obj, Object obj2, Object obj3, byte b) {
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
                    wla.b(i2, user, userFull, hv0Var);
                    return;
                }
            case 1:
                gma gmaVar = (gma) obj3;
                cma cmaVar = (cma) obj2;
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = gmaVar.c;
                boolean z = cmaVar != null;
                gmaVar.d = z;
                if (!z || i2 < 0 || i2 >= arrayList2.size()) {
                    gmaVar.i = arrayList;
                } else {
                    gmaVar.a++;
                    ((fma) arrayList2.get(i2)).c++;
                    gmaVar.g.edit().putInt(qs9.j(i2, "score"), ((fma) arrayList2.get(i2)).c).putInt("scoreall", gmaVar.a).apply();
                    gmaVar.i = null;
                }
                gmaVar.e.a(cmaVar);
                return;
            case 2:
                coa coaVar = (coa) obj3;
                TLObject tLObject = (TLObject) obj2;
                String str = (String) obj;
                HashMap hashMap = coaVar.w;
                if (i2 != coaVar.E) {
                    return;
                }
                coaVar.y = 0;
                if (tLObject instanceof TL_account.webPagePreview) {
                    TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject;
                    mj7.s1(coaVar.c).k4(webpagepreview.users, false);
                    mj7.s1(coaVar.c).d4(webpagepreview.chats, false);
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
                            coaVar.x = webPage;
                            coa.a(coaVar.a[0], webPage, str);
                            return;
                        }
                        if (webPage instanceof TLRPC.TL_webPagePending) {
                            coaVar.x = webPage;
                            return;
                        }
                        if (webPage instanceof TLRPC.TL_webPageEmpty) {
                            coaVar.x = null;
                            if (coaVar.b != 0) {
                                coaVar.b = (byte) 0;
                                boa boaVar = coaVar.I;
                                if (boaVar != null) {
                                    ((tj3) boaVar).f(0);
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
                dk.c0(i2, (TLRPC.TL_error) obj2, ((rsa) obj3).y1, (TLRPC.TL_messages_editMessage) obj, new Object[0]);
                return;
            case 4:
                ((rsa) obj3).R0((bb7) obj2, (View) obj, i2, false);
                return;
            case 5:
                ((rsa) obj3).F0(i2, (TL_stories.StoryItem) obj2, (String) obj);
                return;
            case 6:
                mra mraVar = (mra) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                String str2 = (String) obj;
                rsa rsaVar = mraVar.w;
                if (mraVar.h != 0) {
                    if (i2 == mraVar.n) {
                        int b2 = mraVar.b();
                        mraVar.f = arrayList3;
                        mraVar.s--;
                        int b3 = mraVar.b();
                        if (mraVar.s == 0 || b3 != 0) {
                            rsaVar.E1(false);
                        }
                        int i3 = 0;
                        while (true) {
                            lra[] lraVarArr = rsaVar.n0;
                            if (i3 < lraVarArr.length) {
                                lra lraVar = lraVarArr[i3];
                                if (lraVar.F == mraVar.r) {
                                    if (mraVar.s == 0 && b3 == 0) {
                                        lraVar.w.d.setText(ii6.a0("NoResultFoundFor", null, 2131747812, str2));
                                        lraVarArr[i3].w.f.setVisibility(8);
                                        lraVarArr[i3].w.e(false, true);
                                    } else if (b2 == 0) {
                                        rsaVar.j(lraVar.h, 0, null);
                                    }
                                }
                                i3++;
                            } else {
                                mraVar.f();
                            }
                        }
                    }
                    mraVar.h = 0;
                    return;
                }
                return;
            case 7:
                int i4 = this.b;
                t4b t4bVar = new t4b((Context) obj3, i4, glc.h(i4).e(), (ayb) obj2, null);
                t4bVar.j2((TL_stars.SavedStarGift) obj, null);
                t4bVar.show();
                return;
            case 8:
                jdb jdbVar = (jdb) obj3;
                jdbVar.m((Bitmap) obj2, this.b, jdbVar.U, jdbVar.V, (vi8) obj);
                return;
            case 9:
                vfb vfbVar = (vfb) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) obj;
                AbstractSet abstractSet = vfbVar.k;
                int i5 = vfbVar.f;
                AbstractSet abstractSet2 = vfbVar.l;
                vfbVar.A = -1;
                StringBuilder sb = new StringBuilder("StoriesList ");
                byte b4 = vfbVar.e;
                sb.append((int) b4);
                sb.append("{");
                long j = vfbVar.d;
                sb.append(j);
                sb.append("} loaded {");
                sb.append(cgb.k0(arrayList4));
                qs9.r("}", sb);
                ArrayList arrayList5 = vfbVar.g;
                arrayList5.clear();
                arrayList5.addAll(tL_stories_stories.pinned_to_top);
                int i6 = vfbVar.c;
                mj7.s1(i6).k4(tL_stories_stories.users, false);
                mj7.s1(i6).d4(tL_stories_stories.chats, false);
                am7.a0(i6).q1(tL_stories_stories.users, tL_stories_stories.chats, true, true);
                vfbVar.u = false;
                vfbVar.s = tL_stories_stories.count;
                for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                    vfbVar.t((bb7) arrayList4.get(i7), false);
                }
                boolean z2 = abstractSet2.size() >= vfbVar.s;
                vfbVar.r = z2;
                if (z2) {
                    Iterator it2 = abstractSet.iterator();
                    while (it2.hasNext()) {
                        Integer num = (Integer) it2.next();
                        int intValue = num.intValue();
                        if (!abstractSet2.contains(num)) {
                            it2.remove();
                            vfbVar.u(intValue, false);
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
                    int n = vfbVar.n();
                    Iterator it3 = abstractSet.iterator();
                    while (it3.hasNext()) {
                        Integer num3 = (Integer) it3.next();
                        int intValue3 = num3.intValue();
                        if (!abstractSet2.contains(num3) && intValue3 >= i2 && intValue3 <= n) {
                            it3.remove();
                            vfbVar.u(intValue3, false);
                        }
                    }
                }
                vfbVar.d(true);
                if (vfbVar.r) {
                    HashMap hashMap2 = vfb.B;
                    if (hashMap2 == null) {
                        hashMap2 = new HashMap();
                        vfb.B = hashMap2;
                    }
                    hashMap2.put(Integer.valueOf(Objects.hash(Integer.valueOf(i6), Integer.valueOf(b4), Long.valueOf(j), Integer.valueOf(i5))), Long.valueOf(System.currentTimeMillis()));
                } else {
                    vfbVar.w();
                }
                vfbVar.x();
                return;
            case 10:
                ((vhb) obj3).j(i2, (nhb) obj2, (lp3) obj, null);
                return;
            case 11:
                fpb fpbVar = (fpb) obj3;
                String[] strArr = (String[]) obj2;
                String str3 = (String) obj;
                HashSet hashSet = new HashSet();
                ArrayList arrayList7 = new ArrayList();
                int i9 = fpbVar.a;
                qy6.d0(i9).W(strArr, str3, true, new yg(fpbVar, str3, this.b, hashSet, arrayList7), hoa.E && glc.h(i9).p());
                return;
            case 12:
                fpb fpbVar2 = (fpb) obj3;
                String str4 = (String) obj2;
                ArrayList arrayList8 = (ArrayList) obj;
                if (i2 == fpbVar2.L) {
                    fpbVar2.K = str4;
                    fpbVar2.J = (byte) 2;
                    arrayList8.remove(arrayList8.size() - 1);
                    if (arrayList8.isEmpty()) {
                        fpbVar2.y = true;
                        fpbVar2.f();
                        return;
                    }
                    fpbVar2.y = false;
                    fpbVar2.w = false;
                    fpbVar2.b();
                    lib libVar = fpbVar2.d;
                    if (libVar != null) {
                        libVar.setVisibility(0);
                        fpbVar2.d.invalidate();
                    }
                    fpbVar2.x = arrayList8;
                    t82 t82Var = fpbVar2.f;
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
                oi7 oi7Var = (oi7) obj;
                if (i2 != eyb.om) {
                    c1Var.run();
                    return;
                } else {
                    eyb.cm = sparseIntArray;
                    oi7Var.run();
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
                j1c j1cVar = (j1c) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Drawable drawable = ((ug2) obj2).b;
                if (drawable instanceof yn7) {
                    yn7 yn7Var = (yn7) drawable;
                    yn7Var.v(i2, j1c.f(bitmap));
                    yn7Var.w(j1cVar.M);
                    j1cVar.invalidate();
                    return;
                }
                return;
            case 16:
                u3c u3cVar = (u3c) obj3;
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
                u3cVar.H.k.media = tL_messageMediaToDo;
                gw1Var.getSendMessagesHelper().s(u3cVar.H, null, null, null, null, null, null, null, false, false, null);
                gw1Var.Hd(false);
                u3cVar.b(false);
                return;
            case 17:
                k7c k7cVar = (k7c) obj3;
                ArrayList arrayList11 = (ArrayList) obj2;
                ArrayList arrayList12 = (ArrayList) obj;
                ArrayList arrayList13 = k7cVar.d;
                ArrayList arrayList14 = k7cVar.c;
                if (i2 == k7cVar.f) {
                    arrayList14.clear();
                    arrayList13.clear();
                    if (arrayList11 != null) {
                        arrayList14.addAll(arrayList11);
                        arrayList13.addAll(arrayList12);
                    }
                    k7cVar.f();
                    boolean isEmpty = arrayList14.isEmpty();
                    c64 c64Var = k7cVar.h.r;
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
                b1a b1aVar = (b1a) kb0Var.f;
                try {
                    try {
                        b1a b1aVar2 = (b1a) kb0Var.c;
                        Objects.requireNonNull(b1aVar2);
                        b1aVar.f(new vkc(b1aVar2, r5));
                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) ((Context) kb0Var.a).getSystemService("connectivity")).getActiveNetworkInfo();
                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                            b1aVar.f(new wf((Object) kb0Var, (Object) cc0Var, i2, (byte) 20));
                        } else {
                            kb0Var.a(cc0Var, i2);
                        }
                    } catch (wqb unused) {
                        ((lp3) kb0Var.d).C(cc0Var, i2 + 1, false);
                    }
                    return;
                } finally {
                    runnable.run();
                }
        }
    }

    public /* synthetic */ qla(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ qla(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ qla(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
