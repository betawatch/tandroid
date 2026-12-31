// default package

import android.app.Activity;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.regex.Pattern;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class tb5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ tb5(n96 n96Var, TLObject tLObject, HashSet hashSet, jxb jxbVar) {
        this.a = (byte) 12;
        this.b = n96Var;
        this.d = tLObject;
        this.c = hashSet;
        this.e = jxbVar;
    }

    private final void a() {
        cw6 cw6Var = (cw6) this.b;
        jxb jxbVar = (jxb) this.c;
        TLObject tLObject = (TLObject) this.d;
        SharedPreferences sharedPreferences = (SharedPreferences) this.e;
        ArrayList arrayList = cw6Var.K1;
        if (jxbVar == null && (tLObject instanceof fod)) {
            fod fodVar = (fod) tLObject;
            arrayList.clear();
            arrayList.addAll(fodVar.reactions);
            cw6.X1(sharedPreferences, fodVar.hash, fodVar.reactions);
            cw6Var.getNotificationCenter().k(ws7.n3, 0L);
        }
        cw6Var.N1 = false;
    }

    private final void b() {
        ((cw6) this.b).e1(5, true, false, false, new av6(this.c, this.d, this.e, (byte) 0));
    }

    private final void c() {
        cw6 cw6Var = (cw6) this.b;
        String[] strArr = (String[]) this.c;
        zv6 zv6Var = (zv6) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        for (String str : strArr) {
            if (cw6Var.F1.get(str) != null) {
                return;
            }
        }
        zv6Var.c(null, arrayList);
    }

    /* JADX WARN: Code restructure failed: missing block: B:338:0x0964, code lost:
    
        if (iif.z(r11) != false) goto L284;
     */
    /* JADX WARN: Type inference failed for: r5v24, types: [byte[], java.io.Serializable] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int b;
        bm6 bm6Var;
        ArrayList arrayList;
        boolean z;
        bm6 bm6Var2;
        String a0;
        int i;
        int i2;
        int i3;
        byte b2 = 3;
        byte b3 = 8;
        byte b4 = 10;
        byte b5 = 9;
        byte b6 = 2;
        boolean z2 = true;
        z2 = true;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        switch (this.a) {
            case 0:
                rd5 rd5Var = (rd5) this.b;
                HashSet hashSet = (HashSet) this.c;
                ed2 ed2Var = (ed2) this.d;
                String str = (String) this.e;
                rd5Var.getClass();
                mne mneVar = new mne();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Long l = (Long) it.next();
                    long longValue = l.longValue();
                    if (ed2Var != null) {
                        ed2Var.u(longValue);
                    }
                    arrayList2.add(gg7.w1(rd5Var.a).b2(l));
                    ArrayList<w7c> arrayList5 = mneVar.id;
                    gg7 w1 = gg7.w1(rd5Var.a);
                    arrayList5.add(w1.u1(w1.b2(l)));
                }
                t05 t05Var = new t05((Object) rd5Var, (Object) arrayList2, (Object) arrayList3, (Object) arrayList4, (Object) str, (byte) 7);
                if (zhf.h(rd5Var.a).p()) {
                    t05Var.run();
                    break;
                } else {
                    ConnectionsManager.getInstance(rd5Var.a).sendRequest(mneVar, new ub5(arrayList2, arrayList3, t05Var, (byte) 0));
                    break;
                }
            case 1:
                TLObject tLObject = (TLObject) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                t05 t05Var2 = (t05) this.e;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    for (int i4 = 0; i4 < Math.min(arrayList6.size(), vector.objects.size()); i4++) {
                        if (vector.objects.get(i4) instanceof qrc) {
                            arrayList7.add(Long.valueOf(((s8d) arrayList6.get(i4)).id));
                        }
                    }
                }
                t05Var2.run();
                break;
            case 2:
                cd5 cd5Var = (cd5) this.b;
                jxb jxbVar = (jxb) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str2 = (String) this.e;
                rd5 rd5Var2 = cd5Var.f;
                l5 l5Var = rd5Var2.m1;
                fc5 fc5Var = rd5Var2.k1;
                tq5 tq5Var = cd5Var.d;
                if (tq5Var != null) {
                    fc5Var.O0 = tq5Var;
                    fc5Var.u1 = null;
                    fc5Var.v1 = null;
                    cd5Var.d = null;
                }
                if (jxbVar == null) {
                    gg7 w12 = gg7.w1(l5Var.a);
                    int i5 = l5Var.a;
                    int i6 = l5Var.a;
                    s8d b22 = w12.b2(Long.valueOf(zhf.h(i5).e()));
                    if (b22 == null) {
                        b22 = zhf.h(i6).f();
                        if (b22 != null) {
                            gg7.w1(i6).n4(b22, false, false);
                        }
                    } else {
                        zhf.h(i6).v(b22);
                    }
                    jsd jsdVar = (jsd) tLObject2;
                    ArrayList<TLRPC.PhotoSize> arrayList8 = jsdVar.photo.sizes;
                    TLRPC.PhotoSize y = le4.y(arrayList8, ws7.f2, false, null, false);
                    TLRPC.PhotoSize y2 = le4.y(arrayList8, 800, false, null, false);
                    dbd dbdVar = jsdVar.photo.video_sizes.isEmpty() ? null : jsdVar.photo.video_sizes.get(0);
                    r9d r9dVar = new r9d();
                    b22.photo = r9dVar;
                    r9dVar.photo_id = jsdVar.photo.id;
                    if (y != null) {
                        r9dVar.photo_small = y.location;
                    }
                    if (y2 != null) {
                        r9dVar.photo_big = y2.location;
                    }
                    if (y != null && cd5Var.c != null) {
                        le4.I(rd5Var2.a);
                        File M = le4.M(y, null, true, true);
                        le4.I(rd5Var2.a);
                        le4.M(cd5Var.c, null, true, true).renameTo(M);
                        StringBuilder sb = new StringBuilder();
                        sb.append(cd5Var.c.volume_id);
                        sb.append("_");
                        String l2 = loa.l(sb, cd5Var.c.local_id, "@50_50");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(y.location.volume_id);
                        sb2.append("_");
                        z2 = true;
                        sq5.z().P(l2, loa.l(sb2, y.location.local_id, "@50_50"), tq5.l(rd5Var2.a, 1, b22));
                    }
                    if (y2 != null && cd5Var.b != null) {
                        le4.I(rd5Var2.a);
                        File M2 = le4.M(y2, null, z2, z2);
                        le4.I(rd5Var2.a);
                        le4.M(cd5Var.b, null, z2, z2).renameTo(M2);
                    }
                    if (dbdVar != null && str2 != null) {
                        le4.I(rd5Var2.a);
                        new File(str2).renameTo(le4.M(dbdVar, "mp4", z2, z2));
                    }
                    gg7.w1(i6).W0(b22.id).f();
                    ArrayList arrayList9 = new ArrayList();
                    arrayList9.add(b22);
                    wi7.c0(i6).s1(arrayList9, null, false, true);
                    s8d b23 = gg7.w1(i6).b2(Long.valueOf(cd5Var.e));
                    tq5 l3 = tq5.l(i6, 0, b23);
                    tq5 l4 = tq5.l(i6, 1, b23);
                    if (tq5.e(cd5Var.b) == null) {
                        l4 = tq5.e(cd5Var.c);
                    }
                    fc5Var.setCreateThumbFromParent(false);
                    fc5Var.H(null, l3, l4, true);
                    cd5Var.c = null;
                    cd5Var.b = null;
                    pm.a4(rd5Var2.I1);
                    cd5Var.a(1.0f);
                }
                ws7 f = ws7.f(l5Var.a);
                int i7 = gg7.A5;
                f.k(2, Integer.valueOf(gg7.A5));
                ws7.f(l5Var.a).k(49, new Object[0]);
                zhf.h(l5Var.a).u(true);
                break;
            case 3:
                ((qg5) this.b).k0((ArrayList) this.c, (ArrayList) this.d, (CountDownLatch) this.e);
                break;
            case 4:
                bh5 bh5Var = (bh5) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                ArrayList arrayList11 = (ArrayList) this.d;
                String str3 = (String) this.e;
                bh5Var.d = arrayList10;
                bh5Var.e = arrayList11;
                bh5Var.f();
                ch5 ch5Var = bh5Var.r;
                ch5Var.b.d.setVisibility(8);
                ch5Var.b.e.setText(rf6.a0(null, null, 2131752040, str3));
                ch5Var.b.e(false, true);
                break;
            case 5:
                gh5 gh5Var = (gh5) this.b;
                jxb jxbVar2 = (jxb) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                w2e w2eVar = (w2e) this.e;
                r5b r5bVar = gh5Var.s1;
                bm6 bm6Var3 = gh5Var.T1;
                bm6 bm6Var4 = gh5Var.U1;
                ArrayList arrayList12 = gh5Var.Q1;
                if (jxbVar2 == null) {
                    ihd ihdVar = (ihd) tLObject3;
                    gg7.w1(gh5Var.a).o4(ihdVar.users, false);
                    gg7.w1(gh5Var.a).h4(ihdVar.chats, false);
                    long e = zhf.h(gh5Var.a).e();
                    int i8 = 0;
                    while (true) {
                        if (i8 < ihdVar.participants.size()) {
                            if (z77.G1(ihdVar.participants.get(i8).peer) == e) {
                                ihdVar.participants.remove(i8);
                            } else {
                                i8++;
                            }
                        }
                    }
                    gh5Var.N1--;
                    if (w2eVar.filter instanceof fqb) {
                        arrayList = gh5Var.R1;
                        bm6Var = bm6Var4;
                    } else {
                        bm6Var = bm6Var3;
                        arrayList = arrayList12;
                    }
                    arrayList.clear();
                    arrayList.addAll(ihdVar.participants);
                    int size = ihdVar.participants.size();
                    for (int i9 = 0; i9 < size; i9++) {
                        TLRPC.ChannelParticipant channelParticipant = ihdVar.participants.get(i9);
                        bm6Var.k(z77.G1(channelParticipant.peer), channelParticipant);
                    }
                    int size2 = arrayList12.size();
                    int i10 = 0;
                    while (i10 < size2) {
                        long G1 = z77.G1(((TLRPC.ChannelParticipant) arrayList12.get(i10)).peer);
                        boolean z8 = bm6Var4.f(G1) != null || ((bm6Var2 = gh5Var.X1) != null && bm6Var2.h(G1) >= 0);
                        s8d b24 = gg7.w1(gh5Var.a).b2(Long.valueOf(G1));
                        if (b24 == null || !b24.bot) {
                            z = z8;
                            break;
                        }
                        z = true;
                        if (z) {
                            arrayList12.remove(i10);
                            bm6Var3.l(G1);
                            i10--;
                            size2--;
                        }
                        i10++;
                    }
                    try {
                        if (gh5Var.P1.participants_count <= 200) {
                            Collections.sort(arrayList, new of2(gh5Var, ConnectionsManager.getInstance(gh5Var.a).getCurrentTime(), z2 ? (byte) 1 : (byte) 0));
                        }
                    } catch (Exception e2) {
                        qe4.g(e2, true);
                    }
                }
                if (gh5Var.N1 <= 0) {
                    gh5Var.V1 = false;
                    gh5Var.W1 = true;
                    if (gh5Var.j2 == 1) {
                        b = 1;
                    } else {
                        qb9 qb9Var = gh5Var.o1;
                        b = qb9Var != null ? qb9Var.b() - 1 : 0;
                    }
                    gh5Var.E0(b);
                    if (arrayList12.isEmpty()) {
                        gh5Var.a2 = true;
                        gh5Var.I0();
                    }
                }
                gh5Var.K0();
                qb9 qb9Var2 = gh5Var.o1;
                if (qb9Var2 != null) {
                    qb9Var2.f();
                    if (r5bVar != null && gh5Var.o1.b() == 0 && gh5Var.W1) {
                        r5bVar.e(false, true);
                        break;
                    }
                }
                break;
            case 6:
                ((sq5) this.b).P((String) this.e, (String) this.c, (tq5) this.d);
                break;
            case 7:
                wz5 wz5Var = (wz5) this.b;
                jxb jxbVar3 = (jxb) this.c;
                g8d g8dVar = (g8d) this.d;
                tce tceVar = (tce) this.e;
                e eVar = wz5Var.m1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (jxbVar3 != null) {
                        "USER_ALREADY_PARTICIPANT".equals(jxbVar3.text);
                        sk.c0(wz5Var.a, jxbVar3, eVar, tceVar, new Object[0]);
                        break;
                    } else if (g8dVar != null && !g8dVar.chats.isEmpty()) {
                        iqb iqbVar = g8dVar.chats.get(0);
                        iqbVar.left = false;
                        iqbVar.kicked = false;
                        gg7.w1(wz5Var.a).o4(g8dVar.users, false);
                        gg7.w1(wz5Var.a).h4(g8dVar.chats, false);
                        long j = iqbVar.id;
                        boolean z9 = !gd2.V(iqbVar);
                        Bundle i11 = dd8.i(j, "chat_id");
                        gg7 w13 = gg7.w1(wz5Var.a);
                        e eVar2 = wz5Var.m1;
                        if (w13.C(i11, eVar2, null, null)) {
                            eVar2.presentFragment(new vz5(wz5Var, i11, z9, j), eVar2 instanceof wu1);
                            break;
                        }
                    }
                }
                break;
            case 8:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                b36 b36Var = (b36) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                jxb jxbVar4 = (jxb) this.e;
                String str4 = LaunchActivity.I1;
                try {
                    b36Var.run();
                } catch (Exception e3) {
                    qe4.g(e3, true);
                }
                if (tLObject4 instanceof k9c) {
                    k9c k9cVar = (k9c) tLObject4;
                    Pattern pattern = sk.a;
                    k9cVar.lang_code = k9cVar.lang_code.replace('-', '_').toLowerCase();
                    k9cVar.plural_code = k9cVar.plural_code.replace('-', '_').toLowerCase();
                    String str5 = k9cVar.base_lang_code;
                    if (str5 != null) {
                        k9cVar.base_lang_code = str5.replace('-', '_').toLowerCase();
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                    if (rf6.D0().B.c.equals(k9cVar.lang_code)) {
                        alertDialog$Builder.a.V = rf6.M0(2131748696, null);
                        a0 = rf6.a0("LanguageSame", null, 2131748687, k9cVar.name);
                        alertDialog$Builder.g(rf6.M0(2131747363, null), null);
                        alertDialog$Builder.h(rf6.M0(2131745512, null), new jf(launchActivity, b6));
                    } else if (k9cVar.strings_count == 0) {
                        alertDialog$Builder.a.V = rf6.M0(2131748682, null);
                        a0 = rf6.a0("LanguageUnknownCustomAlert", null, 2131748683, k9cVar.name);
                        alertDialog$Builder.g(rf6.M0(2131747363, null), null);
                    } else {
                        alertDialog$Builder.a.V = rf6.M0(2131748684, null);
                        boolean z10 = k9cVar.official;
                        String str6 = k9cVar.name;
                        int i12 = k9cVar.translated_count;
                        int i13 = k9cVar.strings_count;
                        a0 = z10 ? rf6.a0("LanguageAlert", null, 2131748695, str6, Integer.valueOf((int) Math.ceil((i12 / i13) * 100.0f))) : rf6.a0("LanguageCustomAlert", null, 2131748692, str6, Integer.valueOf((int) Math.ceil((i12 / i13) * 100.0f)));
                        alertDialog$Builder.j(rf6.M0(2131752495, null), new n(k9cVar, launchActivity, b5));
                        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pm.X2(a0));
                    int indexOf = TextUtils.indexOf((CharSequence) spannableStringBuilder, '[');
                    if (indexOf != -1) {
                        int i14 = indexOf + 1;
                        i = TextUtils.indexOf((CharSequence) spannableStringBuilder, ']', i14);
                        if (i != -1) {
                            spannableStringBuilder.delete(i, i + 1);
                            spannableStringBuilder.delete(indexOf, i14);
                        }
                    } else {
                        i = -1;
                    }
                    if (indexOf != -1 && i != -1) {
                        spannableStringBuilder.setSpan(new lj(k9cVar.translations_url, (Object) alertDialog$Builder, (byte) (z3 ? 1 : 0)), indexOf, i - 1, 33);
                    }
                    TextView textView = new TextView(launchActivity);
                    textView.setText(spannableStringBuilder);
                    textView.setTextSize(1, 16.0f);
                    bwe.G(textView, ave.e5, null);
                    bwe.C(textView, ave.f5, null);
                    textView.setPadding(pm.M(23.0f), 0, pm.M(23.0f), 0);
                    textView.setMovementMethod(new lm((byte) 0));
                    bwe.X(textView, ave.d5, null);
                    alertDialog$Builder.n(textView);
                    launchActivity.G0(alertDialog$Builder);
                    break;
                } else if (jxbVar4 != null) {
                    if ("LANG_CODE_NOT_SUPPORTED".equals(jxbVar4.text)) {
                        launchActivity.G0(sk.K(launchActivity, null, rf6.M0(2131748681, null)));
                        break;
                    } else {
                        launchActivity.G0(sk.K(launchActivity, null, rf6.M0(2131751028, null) + "\n" + jxbVar4.text));
                        break;
                    }
                }
                break;
            case 9:
                bf bfVar = (bf) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                x8 x8Var = (x8) this.d;
                jxb jxbVar5 = (jxb) this.e;
                String str7 = LaunchActivity.I1;
                try {
                    bfVar.dismiss();
                } catch (Exception unused) {
                }
                if (!(tLObject5 instanceof ykb)) {
                    pm.h3(new b36(x8Var, jxbVar5, b2));
                    break;
                }
                break;
            case 10:
                w86 w86Var = (w86) this.b;
                kxb kxbVar = (kxb) this.c;
                jxb jxbVar6 = (jxb) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                w86Var.H = false;
                w86Var.P = kxbVar.link;
                if (jxbVar6 == null) {
                    rld rldVar = (rld) tLObject6;
                    ArrayList<s8d> arrayList13 = kxbVar.importers;
                    if (arrayList13 == null) {
                        arrayList13 = new ArrayList<>(3);
                        kxbVar.importers = arrayList13;
                    }
                    arrayList13.clear();
                    for (int i15 = 0; i15 < rldVar.users.size(); i15++) {
                        kxbVar.importers.addAll(rldVar.users);
                    }
                    w86Var.e(kxbVar.usage, kxbVar.importers, true);
                    break;
                }
                break;
            case 11:
                p96 p96Var = (p96) this.b;
                e eVar3 = (e) this.c;
                s8d[] s8dVarArr = (s8d[]) this.d;
                b13.e(eVar3.getContext(), p96Var.b, s8dVarArr[0], (TLRPC.TL_requestPeerTypeCreateBot) this.e, true, new i75(p96Var, s8dVarArr, b5), eVar3.getResourceProvider(), p96.d());
                break;
            case 12:
                ((n96) this.b).H0((TLObject) this.d, (HashSet) this.c, (jxb) this.e);
                break;
            case 13:
                cf6.k((String) this.e, (ConcurrentHashMap) this.b, (ConcurrentHashMap) this.c, (boolean[]) this.d);
                break;
            case 14:
                ih6 ih6Var = (ih6) this.b;
                ArrayList arrayList14 = (ArrayList) this.c;
                ArrayList arrayList15 = (ArrayList) this.d;
                ArrayList arrayList16 = (ArrayList) this.e;
                ih6Var.getMessagesController().o4(arrayList14, true);
                ih6Var.getMessagesController().h4(arrayList15, true);
                Utilities.d.b(new eh6(ih6Var, arrayList16, z4 ? 1 : 0));
                break;
            case 15:
                m08 m08Var = (m08) this.b;
                View view = (View) this.c;
                EditText editText = (EditText) this.d;
                m00 m00Var = (m00) this.e;
                m08Var.a(0.0f);
                view.setTag(R.id.timeout_callback, null);
                if (editText != null) {
                    editText.post(new b36(editText, m00Var, (byte) 27));
                    break;
                }
                break;
            case 16:
                jj6 jj6Var = (jj6) this.b;
                String str8 = (String) this.e;
                String str9 = (String) this.c;
                q0e q0eVar = (q0e) this.d;
                byte[] k1 = str8 != null ? pm.k1(str8) : null;
                ij6 ij6Var = new ij6(jj6Var, str8, str9, z5 ? 1 : 0);
                umc umcVar = jj6Var.s.new_algo;
                if (umcVar instanceof vmc) {
                    if (str8 != null) {
                        q0eVar.new_settings.new_password_hash = k8i.b(k1, (vmc) umcVar);
                        if (q0eVar.new_settings.new_password_hash == null) {
                            jxb jxbVar7 = new jxb();
                            jxbVar7.text = "ALGO_INVALID";
                            ij6Var.run(null, jxbVar7);
                        }
                    }
                    i2 = ((e) jj6Var.K).currentAccount;
                    ConnectionsManager.getInstance(i2).sendRequest(q0eVar, ij6Var, 10);
                    break;
                } else {
                    jxb jxbVar8 = new jxb();
                    jxbVar8.text = "PASSWORD_HASH_INVALID";
                    ij6Var.run(null, jxbVar8);
                    break;
                }
            case 17:
                yj6 yj6Var = (yj6) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                String str10 = (String) this.e;
                jxb jxbVar9 = (jxb) this.d;
                tl6 tl6Var = yj6Var.H;
                tl6Var.O1(false, true);
                yj6Var.n = false;
                if (loa.d(flb.b, tLObject7)) {
                    Bundle bundle = new Bundle();
                    bundle.putString("emailCode", str10);
                    bundle.putString("password", yj6Var.h);
                    tl6Var.a2(9, true, bundle, false);
                    break;
                } else if (jxbVar9 != null && !jxbVar9.text.startsWith("CODE_INVALID")) {
                    if (jxbVar9.text.startsWith("FLOOD_WAIT")) {
                        int intValue = Utilities.A(jxbVar9.text).intValue();
                        tl6Var.P1(rf6.M0(2131745599, null), rf6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? rf6.G(intValue, "Seconds", new Object[0]) : rf6.G(intValue / 60, "Minutes", new Object[0])));
                        break;
                    } else {
                        tl6Var.P1(rf6.M0(2131745599, null), jxbVar9.text);
                        break;
                    }
                } else {
                    yj6Var.n(true);
                    break;
                }
                break;
            case 18:
                yk6 yk6Var = (yk6) this.b;
                jxb jxbVar10 = (jxb) this.c;
                Bundle bundle2 = (Bundle) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                tl6 tl6Var2 = yk6Var.y0;
                yk6Var.j0 = false;
                if (jxbVar10 == null) {
                    yk6Var.u0 = bundle2;
                    if (tLObject8 instanceof ahd) {
                        ahd ahdVar = (ahd) tLObject8;
                        yk6Var.v0 = ahdVar;
                        ogd ogdVar = ahdVar.type;
                        if (ogdVar instanceof ygd) {
                            yk6Var.m0 = 17;
                        } else if (ogdVar instanceof zgd) {
                            yk6Var.m0 = 16;
                        }
                        tl6Var2.F1(bundle2, ahdVar, true);
                    } else if (tLObject8 instanceof bhd) {
                        bhd bhdVar = (bhd) tLObject8;
                        bundle2.putString("product", bhdVar.store_product);
                        bundle2.putString("phoneHash", bhdVar.phone_code_hash);
                        bundle2.putString("support_email_address", bhdVar.support_email_address);
                        bundle2.putString("support_email_subject", bhdVar.support_email_subject);
                        bundle2.putString("currency", bhdVar.currency);
                        bundle2.putInt("premium_days", bhdVar.premium_days);
                        bundle2.putLong("amount", bhdVar.amount);
                        tl6Var2.a2(18, true, bundle2, true);
                    }
                } else {
                    String str11 = jxbVar10.text;
                    if (str11 != null) {
                        if (str11.contains("PHONE_NUMBER_INVALID")) {
                            tl6Var2.P1(rf6.M0(2131745599, null), rf6.M0(2131748821, null));
                        } else if (jxbVar10.text.contains("PHONE_CODE_EMPTY") || jxbVar10.text.contains("PHONE_CODE_INVALID")) {
                            tl6Var2.P1(rf6.M0(2131745599, null), rf6.M0(2131748825, null));
                        } else if (jxbVar10.text.contains("PHONE_CODE_EXPIRED")) {
                            yk6Var.c(true);
                            tl6Var2.a2(0, true, null, true);
                            tl6Var2.P1(rf6.M0(2131745599, null), rf6.M0(2131751944, null));
                        } else if (jxbVar10.text.startsWith("FLOOD_WAIT")) {
                            tl6Var2.P1(rf6.M0(2131745599, null), rf6.M0(2131750605, null));
                        } else if (jxbVar10.code != -1000) {
                            tl6Var2.P1(rf6.M0(2131745599, null), rf6.M0(2131751028, null) + "\n" + jxbVar10.text);
                        }
                    }
                }
                yk6Var.y(false);
                break;
            case 19:
                ((dl6) this.b).n((String) this.e, (String) this.c, (String) this.d);
                break;
            case 20:
                dl6 dl6Var = (dl6) this.b;
                zt8 zt8Var = (zt8) this.c;
                ol3 ol3Var = (ol3) this.d;
                i7c i7cVar = (i7c) this.e;
                tl6 tl6Var3 = dl6Var.w;
                tl6Var3.e = true;
                wj0.h().c(zt8Var.c, new lx(ol3Var, b4));
                wj0.h().h = new cl6(ol3Var, z7 ? 1 : 0);
                wj0 h = wj0.h();
                Activity parentActivity = tl6Var3.getParentActivity();
                i3 = ((e) tl6Var3).currentAccount;
                l5 a = l5.a(i3);
                uh2 uh2Var = new uh2(b3, z6 ? 1 : 0);
                uh2Var.q0(zt8Var);
                h.k(parentActivity, a, i7cVar, Collections.singletonList(uh2Var.S()));
                break;
            case 21:
                sl6 sl6Var = (sl6) this.b;
                jxb jxbVar11 = (jxb) this.c;
                TLObject tLObject9 = (TLObject) this.d;
                String str12 = (String) this.e;
                sl6Var.Q = false;
                tl6 tl6Var4 = sl6Var.n0;
                tl6Var4.b2(false, true);
                if (jxbVar11 == null) {
                    led ledVar = (led) tLObject9;
                    if (TwoStepVerificationActivity.i0(ledVar, true)) {
                        Bundle bundle3 = new Bundle();
                        SerializedData serializedData = new SerializedData(ledVar.getObjectSize());
                        ledVar.serializeToStream(serializedData);
                        bundle3.putString("password", Utilities.f(serializedData.toByteArray()));
                        bundle3.putString("phoneFormated", str12);
                        tl6Var4.a2(6, true, bundle3, false);
                        break;
                    } else {
                        sk.u0(tl6Var4.getParentActivity(), rf6.M0(2131743233, "UpdateAppAlert"), true);
                        break;
                    }
                } else {
                    tl6Var4.P1(rf6.M0(2131745599, null), jxbVar11.text);
                    break;
                }
            case 22:
                jq6 jq6Var = (jq6) this.b;
                boolean[] zArr = (boolean[]) this.c;
                ArrayList arrayList17 = (ArrayList) this.d;
                boolean[] zArr2 = (boolean[]) this.e;
                zArr[0] = true;
                pm.r(jq6Var.U);
                for (int i16 = 0; i16 < arrayList17.size(); i16++) {
                    ((e0d) arrayList17.get(i16)).pinned = zArr2[i16];
                }
                jq6Var.getMessagesController().S1().q0(jq6Var.e, arrayList17, false);
                break;
            case 23:
                try {
                    pm.h3(new tb5(this.b, (String) this.c, (Serializable) MediaController.getWaveform((String) this.e), this.d, (byte) 24));
                    break;
                } catch (Exception e4) {
                    qe4.g(e4, true);
                    return;
                }
            case 24:
                MediaController mediaController = (MediaController) this.b;
                String str13 = (String) this.e;
                byte[] bArr = (byte[]) this.c;
                z77 z77Var = (z77) this.d;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                z77 z77Var2 = (z77) mediaController.g0.remove(str13);
                if (z77Var2 != null) {
                    int i17 = z77Var2.K1;
                    if (bArr != null && z77Var2.I0() != null) {
                        int i18 = 0;
                        while (true) {
                            if (i18 < z77Var2.I0().attributes.size()) {
                                jvb jvbVar = z77Var2.I0().attributes.get(i18);
                                if (jvbVar instanceof TLRPC.TL_documentAttributeAudio) {
                                    jvbVar.waveform = bArr;
                                    jvbVar.flags |= 4;
                                } else {
                                    i18++;
                                }
                            }
                        }
                        rnd rndVar = new rnd();
                        rndVar.messages.add(z77Var2.k);
                        wi7.c0(i17).n1(-1, 0, z77Var.r1 ? 1 : 0, z77.E0(z77Var2.k), 0L, rndVar, false);
                        ws7.f(i17).k(52, Long.valueOf(z77.E0(z77Var2.k)), zo6.t(z77Var2));
                        break;
                    }
                }
                break;
            case 25:
                boolean[] zArr3 = (boolean[]) this.b;
                bf bfVar2 = (bf) this.c;
                Uri uri = (Uri) this.d;
                zl1 zl1Var = (zl1) this.e;
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                zArr3[0] = true;
                try {
                    if (bfVar2.isShowing()) {
                        bfVar2.dismiss();
                    }
                } catch (Exception e5) {
                    qe4.g(e5, true);
                }
                if (uri != null) {
                    zl1Var.a(uri);
                    break;
                }
                break;
            case 26:
                a();
                break;
            case 27:
                b();
                break;
            case 28:
                c();
                break;
            default:
                String str14 = (String) this.e;
                ArrayList arrayList18 = (ArrayList) this.b;
                ArrayList arrayList19 = (ArrayList) this.c;
                z3a z3aVar = (z3a) this.d;
                ArrayList arrayList20 = new ArrayList();
                ArrayList arrayList21 = new ArrayList();
                String lowerCase = str14.toLowerCase();
                for (int i19 = 0; i19 < arrayList18.size(); i19++) {
                    if (((dpd) arrayList18.get(i19)).keywords != null) {
                        ArrayList<pzc> arrayList22 = ((dpd) arrayList18.get(i19)).keywords;
                        for (int i20 = 0; i20 < arrayList22.size(); i20++) {
                            for (int i21 = 0; i21 < arrayList22.get(i20).keyword.size(); i21++) {
                                String str15 = arrayList22.get(i20).keyword.get(i21);
                                if (lowerCase.equals(str15)) {
                                    arrayList20.add(Long.valueOf(arrayList22.get(i20).document_id));
                                } else if (lowerCase.contains(str15) || str15.contains(lowerCase)) {
                                    arrayList21.add(Long.valueOf(arrayList22.get(i20).document_id));
                                }
                            }
                        }
                    }
                }
                for (int i22 = 0; i22 < arrayList19.size(); i22++) {
                    if ((arrayList19.get(i22) instanceof uzc) && ((uzc) arrayList19.get(i22)).keywords != null) {
                        ArrayList<pzc> arrayList23 = ((uzc) arrayList19.get(i22)).keywords;
                        for (int i23 = 0; i23 < arrayList23.size(); i23++) {
                            for (int i24 = 0; i24 < arrayList23.get(i23).keyword.size(); i24++) {
                                String str16 = arrayList23.get(i23).keyword.get(i24);
                                if (lowerCase.equals(str16)) {
                                    arrayList20.add(Long.valueOf(arrayList23.get(i23).document_id));
                                } else if (lowerCase.contains(str16) || str16.contains(lowerCase)) {
                                    arrayList21.add(Long.valueOf(arrayList23.get(i23).document_id));
                                }
                            }
                        }
                    }
                }
                arrayList20.addAll(arrayList21);
                z3aVar.a(arrayList20);
                break;
        }
    }

    public /* synthetic */ tb5(yj6 yj6Var, TLObject tLObject, String str, jxb jxbVar) {
        this.a = (byte) 17;
        this.b = yj6Var;
        this.c = tLObject;
        this.e = str;
        this.d = jxbVar;
    }

    public /* synthetic */ tb5(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ tb5(Object obj, String str, Serializable serializable, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.e = str;
        this.c = serializable;
        this.d = obj2;
    }

    public /* synthetic */ tb5(String str, Serializable serializable, Serializable serializable2, Object obj, byte b) {
        this.a = b;
        this.e = str;
        this.b = serializable;
        this.c = serializable2;
        this.d = obj;
    }
}
