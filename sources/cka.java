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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class cka implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ cka(int i, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    /* JADX WARN: Removed duplicated region for block: B:230:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x04a1  */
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
                    ika.b(i2, user, userFull, hv0Var);
                    return;
                }
            case 1:
                ska skaVar = (ska) obj3;
                oka okaVar = (oka) obj2;
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = skaVar.c;
                boolean z = okaVar != null;
                skaVar.d = z;
                if (!z || i2 < 0 || i2 >= arrayList2.size()) {
                    skaVar.i = arrayList;
                } else {
                    skaVar.a++;
                    ((rka) arrayList2.get(i2)).c++;
                    skaVar.g.edit().putInt(gp9.k(i2, "score"), ((rka) arrayList2.get(i2)).c).putInt("scoreall", skaVar.a).apply();
                    skaVar.i = null;
                }
                skaVar.e.a(okaVar);
                return;
            case 2:
                oma omaVar = (oma) obj3;
                TLObject tLObject = (TLObject) obj2;
                String str = (String) obj;
                HashMap hashMap = omaVar.w;
                if (i2 != omaVar.E) {
                    return;
                }
                omaVar.y = 0;
                if (tLObject instanceof TL_account.webPagePreview) {
                    TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject;
                    li7.s1(omaVar.c).k4(webpagepreview.users, false);
                    li7.s1(omaVar.c).d4(webpagepreview.chats, false);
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
                            omaVar.x = webPage;
                            oma.a(omaVar.a[0], webPage, str);
                            return;
                        }
                        if (webPage instanceof TLRPC.TL_webPagePending) {
                            omaVar.x = webPage;
                            return;
                        }
                        if (webPage instanceof TLRPC.TL_webPageEmpty) {
                            omaVar.x = null;
                            if (omaVar.b != 0) {
                                omaVar.b = (byte) 0;
                                nma nmaVar = omaVar.I;
                                if (nmaVar != null) {
                                    ((gj3) nmaVar).h(0);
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
                ck.c0(i2, (TLRPC.TL_error) obj2, ((era) obj3).y1, (TLRPC.TL_messages_editMessage) obj, new Object[0]);
                return;
            case 4:
                ((era) obj3).R0((ca7) obj2, (View) obj, i2, false);
                return;
            case 5:
                ((era) obj3).F0(i2, (TL_stories.StoryItem) obj2, (String) obj);
                return;
            case 6:
                aqa aqaVar = (aqa) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                String str2 = (String) obj;
                era eraVar = aqaVar.w;
                if (aqaVar.h != 0) {
                    if (i2 == aqaVar.n) {
                        int b2 = aqaVar.b();
                        aqaVar.f = arrayList3;
                        aqaVar.s--;
                        int b3 = aqaVar.b();
                        if (aqaVar.s == 0 || b3 != 0) {
                            eraVar.E1(false);
                        }
                        int i3 = 0;
                        while (true) {
                            ypa[] ypaVarArr = eraVar.n0;
                            if (i3 < ypaVarArr.length) {
                                ypa ypaVar = ypaVarArr[i3];
                                if (ypaVar.F == aqaVar.r) {
                                    if (aqaVar.s == 0 && b3 == 0) {
                                        ypaVar.w.d.setText(jh6.a0("NoResultFoundFor", null, 2131747828, str2));
                                        ypaVarArr[i3].w.f.setVisibility(8);
                                        ypaVarArr[i3].w.e(false, true);
                                    } else if (b2 == 0) {
                                        eraVar.j(ypaVar.h, 0, null);
                                    }
                                }
                                i3++;
                            } else {
                                aqaVar.f();
                            }
                        }
                    }
                    aqaVar.h = 0;
                    return;
                }
                return;
            case 7:
                int i4 = this.b;
                d3b d3bVar = new d3b((Context) obj3, i4, djc.h(i4).e(), (ewb) obj2, null);
                d3bVar.k2((TL_stars.SavedStarGift) obj, null);
                d3bVar.show();
                return;
            case 8:
                sbb sbbVar = (sbb) obj3;
                sbbVar.m((Bitmap) obj2, this.b, sbbVar.U, sbbVar.V, (qh8) obj);
                return;
            case 9:
                feb febVar = (feb) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) obj;
                AbstractSet abstractSet = febVar.k;
                int i5 = febVar.f;
                AbstractSet abstractSet2 = febVar.l;
                febVar.A = -1;
                StringBuilder sb = new StringBuilder("StoriesList ");
                byte b4 = febVar.e;
                sb.append((int) b4);
                sb.append("{");
                long j = febVar.d;
                sb.append(j);
                sb.append("} loaded {");
                sb.append(meb.k0(arrayList4));
                gp9.s("}", sb);
                ArrayList arrayList5 = febVar.g;
                arrayList5.clear();
                arrayList5.addAll(tL_stories_stories.pinned_to_top);
                int i6 = febVar.c;
                li7.s1(i6).k4(tL_stories_stories.users, false);
                li7.s1(i6).d4(tL_stories_stories.chats, false);
                zk7.a0(i6).o1(tL_stories_stories.users, tL_stories_stories.chats, true, true);
                febVar.u = false;
                febVar.s = tL_stories_stories.count;
                for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                    febVar.t((ca7) arrayList4.get(i7), false);
                }
                boolean z2 = abstractSet2.size() >= febVar.s;
                febVar.r = z2;
                if (z2) {
                    Iterator it2 = abstractSet.iterator();
                    while (it2.hasNext()) {
                        Integer num = (Integer) it2.next();
                        int intValue = num.intValue();
                        if (!abstractSet2.contains(num)) {
                            it2.remove();
                            febVar.u(intValue, false);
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
                    int n = febVar.n();
                    Iterator it3 = abstractSet.iterator();
                    while (it3.hasNext()) {
                        Integer num3 = (Integer) it3.next();
                        int intValue3 = num3.intValue();
                        if (!abstractSet2.contains(num3) && intValue3 >= i2 && intValue3 <= n) {
                            it3.remove();
                            febVar.u(intValue3, false);
                        }
                    }
                }
                febVar.d(true);
                if (febVar.r) {
                    HashMap hashMap2 = feb.B;
                    if (hashMap2 == null) {
                        hashMap2 = new HashMap();
                        feb.B = hashMap2;
                    }
                    hashMap2.put(Integer.valueOf(Objects.hash(Integer.valueOf(i6), Integer.valueOf(b4), Long.valueOf(j), Integer.valueOf(i5))), Long.valueOf(System.currentTimeMillis()));
                } else {
                    febVar.w();
                }
                febVar.x();
                return;
            case 10:
                jnb jnbVar = (jnb) obj3;
                String[] strArr = (String[]) obj2;
                String str3 = (String) obj;
                HashSet hashSet = new HashSet();
                ArrayList arrayList7 = new ArrayList();
                int i9 = jnbVar.a;
                rx6.d0(i9).W(strArr, str3, true, new xg(jnbVar, str3, this.b, hashSet, arrayList7), uma.E && djc.h(i9).p());
                return;
            case 11:
                jnb jnbVar2 = (jnb) obj3;
                String str4 = (String) obj2;
                ArrayList arrayList8 = (ArrayList) obj;
                if (i2 == jnbVar2.L) {
                    jnbVar2.K = str4;
                    jnbVar2.J = (byte) 2;
                    arrayList8.remove(arrayList8.size() - 1);
                    if (arrayList8.isEmpty()) {
                        jnbVar2.y = true;
                        jnbVar2.f();
                        return;
                    }
                    jnbVar2.y = false;
                    jnbVar2.w = false;
                    jnbVar2.b();
                    pgb pgbVar = jnbVar2.d;
                    if (pgbVar != null) {
                        pgbVar.setVisibility(0);
                        jnbVar2.d.invalidate();
                    }
                    jnbVar2.x = arrayList8;
                    t82 t82Var = jnbVar2.f;
                    if (t82Var != null) {
                        t82Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 12:
                c1 c1Var = (c1) obj3;
                SparseIntArray sparseIntArray = (SparseIntArray) obj2;
                nh7 nh7Var = (nh7) obj;
                if (i2 != jwb.um) {
                    c1Var.run();
                    return;
                } else {
                    jwb.im = sparseIntArray;
                    nh7Var.run();
                    return;
                }
            case 13:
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
            case 14:
                jzb jzbVar = (jzb) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Drawable drawable = ((lg2) obj2).b;
                if (drawable instanceof xm7) {
                    xm7 xm7Var = (xm7) drawable;
                    xm7Var.u(i2, jzb.f(bitmap));
                    xm7Var.v(jzbVar.M);
                    jzbVar.invalidate();
                    return;
                }
                return;
            case 15:
                t1c t1cVar = (t1c) obj3;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) obj2;
                hw1 hw1Var = (hw1) obj;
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
                t1cVar.H.k.media = tL_messageMediaToDo;
                hw1Var.getSendMessagesHelper().s(t1cVar.H, null, null, null, null, null, null, null, false, false, null);
                hw1Var.Jd(false);
                t1cVar.b(false);
                return;
            case 16:
                i5c i5cVar = (i5c) obj3;
                ArrayList arrayList11 = (ArrayList) obj2;
                ArrayList arrayList12 = (ArrayList) obj;
                ArrayList arrayList13 = i5cVar.d;
                ArrayList arrayList14 = i5cVar.c;
                if (i2 == i5cVar.f) {
                    arrayList14.clear();
                    arrayList13.clear();
                    if (arrayList11 != null) {
                        arrayList14.addAll(arrayList11);
                        arrayList13.addAll(arrayList12);
                    }
                    i5cVar.f();
                    boolean isEmpty = arrayList14.isEmpty();
                    l54 l54Var = i5cVar.h.r;
                    if (isEmpty) {
                        l54Var.setVisibility(0);
                        return;
                    } else {
                        l54Var.setVisibility(8);
                        return;
                    }
                }
                return;
            default:
                jb0 jb0Var = (jb0) obj3;
                bc0 bc0Var = (bc0) obj2;
                Runnable runnable = (Runnable) obj;
                rz9 rz9Var = (rz9) jb0Var.f;
                try {
                    try {
                        rz9 rz9Var2 = (rz9) jb0Var.c;
                        Objects.requireNonNull(rz9Var2);
                        rz9Var.f(new tic(rz9Var2, r5));
                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) ((Context) jb0Var.a).getSystemService("connectivity")).getActiveNetworkInfo();
                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                            rz9Var.f(new vf((Object) jb0Var, (Object) bc0Var, i2, (byte) 20));
                        } else {
                            jb0Var.a(bc0Var, i2);
                        }
                    } catch (apb unused) {
                        ((wo3) jb0Var.d).E(bc0Var, i2 + 1, false);
                    }
                    return;
                } finally {
                    runnable.run();
                }
        }
    }

    public /* synthetic */ cka(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ cka(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ cka(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
