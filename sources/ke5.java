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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ke5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ke5(xc6 xc6Var, TLObject tLObject, HashSet hashSet, TLRPC.TL_error tL_error) {
        this.a = (byte) 12;
        this.b = xc6Var;
        this.d = tLObject;
        this.c = hashSet;
        this.e = tL_error;
    }

    private final void a() {
        String str = (String) this.e;
        ArrayList arrayList = (ArrayList) this.b;
        ArrayList arrayList2 = (ArrayList) this.c;
        f8a f8aVar = (f8a) this.d;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        String lowerCase = str.toLowerCase();
        for (int i = 0; i < arrayList.size(); i++) {
            if (((TLRPC.TL_messages_stickerSet) arrayList.get(i)).keywords != null) {
                ArrayList<prc> arrayList5 = ((TLRPC.TL_messages_stickerSet) arrayList.get(i)).keywords;
                for (int i2 = 0; i2 < arrayList5.size(); i2++) {
                    for (int i3 = 0; i3 < arrayList5.get(i2).keyword.size(); i3++) {
                        String str2 = arrayList5.get(i2).keyword.get(i3);
                        if (lowerCase.equals(str2)) {
                            arrayList3.add(Long.valueOf(arrayList5.get(i2).document_id));
                        } else if (lowerCase.contains(str2) || str2.contains(lowerCase)) {
                            arrayList4.add(Long.valueOf(arrayList5.get(i2).document_id));
                        }
                    }
                }
            }
        }
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            if ((arrayList2.get(i4) instanceof trc) && ((trc) arrayList2.get(i4)).keywords != null) {
                ArrayList<prc> arrayList6 = ((trc) arrayList2.get(i4)).keywords;
                for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                    for (int i6 = 0; i6 < arrayList6.get(i5).keyword.size(); i6++) {
                        String str3 = arrayList6.get(i5).keyword.get(i6);
                        if (lowerCase.equals(str3)) {
                            arrayList3.add(Long.valueOf(arrayList6.get(i5).document_id));
                        } else if (lowerCase.contains(str3) || str3.contains(lowerCase)) {
                            arrayList4.add(Long.valueOf(arrayList6.get(i5).document_id));
                        }
                    }
                }
            }
        }
        arrayList3.addAll(arrayList4);
        f8aVar.a(arrayList3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:297:0x08c8, code lost:
    
        if (n6f.z(r11) != false) goto L253;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r13v11, types: [int] */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r5v24, types: [byte[], java.io.Serializable] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int b;
        xo6 xo6Var;
        ArrayList arrayList;
        boolean z;
        xo6 xo6Var2;
        String a0;
        int i;
        int i2;
        int i3;
        byte b2 = 3;
        byte b3 = 9;
        byte b4 = 10;
        byte b5 = 2;
        boolean z2 = true;
        z2 = true;
        ?? r13 = 0;
        switch (this.a) {
            case 0:
                mg5 mg5Var = (mg5) this.b;
                HashSet hashSet = (HashSet) this.c;
                ne2 ne2Var = (ne2) this.d;
                String str = (String) this.e;
                mg5Var.getClass();
                obe obeVar = new obe();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Long l = (Long) it.next();
                    long longValue = l.longValue();
                    if (ne2Var != null) {
                        ne2Var.u(longValue);
                    }
                    arrayList2.add(gj7.w1(mg5Var.a).b2(l));
                    ArrayList<b9c> arrayList5 = obeVar.id;
                    gj7 w1 = gj7.w1(mg5Var.a);
                    arrayList5.add(w1.u1(w1.b2(l)));
                }
                i35 i35Var = new i35((Object) mg5Var, (Object) arrayList2, (Object) arrayList3, (Object) arrayList4, (Object) str, (byte) 7);
                if (b6f.h(mg5Var.a).p()) {
                    i35Var.run();
                    break;
                } else {
                    ConnectionsManager.getInstance(mg5Var.a).sendRequest(obeVar, new me5(arrayList2, arrayList3, i35Var, (byte) 0));
                    break;
                }
            case 1:
                TLObject tLObject = (TLObject) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                i35 i35Var2 = (i35) this.e;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    for (int i4 = 0; i4 < Math.min(arrayList6.size(), vector.objects.size()); i4++) {
                        if (vector.objects.get(i4) instanceof vlc) {
                            arrayList7.add(Long.valueOf(((qzc) arrayList6.get(i4)).id));
                        }
                    }
                }
                i35Var2.run();
                break;
            case 2:
                xf5 xf5Var = (xf5) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str2 = (String) this.e;
                mg5 mg5Var2 = xf5Var.f;
                j5 j5Var = mg5Var2.m1;
                ye5 ye5Var = mg5Var2.k1;
                yt5 yt5Var = xf5Var.d;
                if (yt5Var != null) {
                    ye5Var.O0 = yt5Var;
                    ye5Var.u1 = null;
                    ye5Var.v1 = null;
                    xf5Var.d = null;
                }
                if (tL_error == null) {
                    gj7 w12 = gj7.w1(j5Var.a);
                    int i5 = j5Var.a;
                    int i6 = j5Var.a;
                    qzc b22 = w12.b2(Long.valueOf(b6f.h(i5).e()));
                    if (b22 == null) {
                        b22 = b6f.h(i6).f();
                        if (b22 != null) {
                            gj7.w1(i6).p4(b22, false, false);
                        }
                    } else {
                        b6f.h(i6).v(b22);
                    }
                    vgd vgdVar = (vgd) tLObject2;
                    ArrayList<TLRPC.PhotoSize> arrayList8 = vgdVar.photo.sizes;
                    TLRPC.PhotoSize y = og4.y(arrayList8, yv7.f2, false, null, false);
                    TLRPC.PhotoSize y2 = og4.y(arrayList8, 800, false, null, false);
                    TLRPC.VideoSize videoSize = vgdVar.photo.video_sizes.isEmpty() ? null : vgdVar.photo.video_sizes.get(0);
                    TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                    b22.photo = tL_userProfilePhoto;
                    TLRPC.VideoSize videoSize2 = videoSize;
                    tL_userProfilePhoto.photo_id = vgdVar.photo.id;
                    if (y != null) {
                        tL_userProfilePhoto.photo_small = y.location;
                    }
                    if (y2 != null) {
                        tL_userProfilePhoto.photo_big = y2.location;
                    }
                    if (y != null && xf5Var.c != null) {
                        og4.I(mg5Var2.a);
                        File M = og4.M(y, null, true, true);
                        og4.I(mg5Var2.a);
                        og4.M(xf5Var.c, null, true, true).renameTo(M);
                        StringBuilder sb = new StringBuilder();
                        sb.append(xf5Var.c.volume_id);
                        sb.append("_");
                        String k = emb.k(sb, xf5Var.c.local_id, "@50_50");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(y.location.volume_id);
                        sb2.append("_");
                        z2 = true;
                        xt5.z().P(k, emb.k(sb2, y.location.local_id, "@50_50"), yt5.l(mg5Var2.a, 1, b22));
                    }
                    if (y2 != null && xf5Var.b != null) {
                        og4.I(mg5Var2.a);
                        File M2 = og4.M(y2, null, z2, z2);
                        og4.I(mg5Var2.a);
                        og4.M(xf5Var.b, null, z2, z2).renameTo(M2);
                    }
                    if (videoSize2 != null && str2 != null) {
                        og4.I(mg5Var2.a);
                        new File(str2).renameTo(og4.M(videoSize2, "mp4", z2, z2));
                    }
                    gj7.w1(i6).W0(b22.id).f();
                    ArrayList arrayList9 = new ArrayList();
                    arrayList9.add(b22);
                    xl7.b0(i6).r1(arrayList9, null, false, true);
                    qzc b23 = gj7.w1(i6).b2(Long.valueOf(xf5Var.e));
                    yt5 l2 = yt5.l(i6, 0, b23);
                    yt5 l3 = yt5.l(i6, 1, b23);
                    if (yt5.e(xf5Var.b) == null) {
                        l3 = yt5.e(xf5Var.c);
                    }
                    ye5Var.setCreateThumbFromParent(false);
                    ye5Var.H(null, l2, l3, true);
                    xf5Var.c = null;
                    xf5Var.b = null;
                    nm.a4(mg5Var2.I1);
                    xf5Var.a(1.0f);
                }
                yv7 f = yv7.f(j5Var.a);
                int i7 = gj7.A5;
                f.k(2, Integer.valueOf(gj7.A5));
                yv7.f(j5Var.a).k(49, new Object[0]);
                b6f.h(j5Var.a).u(true);
                break;
            case 3:
                ((nj5) this.b).l0((ArrayList) this.c, (ArrayList) this.d, (CountDownLatch) this.e);
                break;
            case 4:
                bk5 bk5Var = (bk5) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                ArrayList arrayList11 = (ArrayList) this.d;
                String str3 = (String) this.e;
                bk5Var.d = arrayList10;
                bk5Var.e = arrayList11;
                bk5Var.f();
                ck5 ck5Var = bk5Var.r;
                ck5Var.b.d.setVisibility(8);
                ck5Var.b.e.setText(ki6.a0(null, null, 2131752040, str3));
                ck5Var.b.e(false, true);
                break;
            case 5:
                gk5 gk5Var = (gk5) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                zqd zqdVar = (zqd) this.e;
                zab zabVar = gk5Var.s1;
                xo6 xo6Var3 = gk5Var.T1;
                xo6 xo6Var4 = gk5Var.U1;
                ArrayList arrayList12 = gk5Var.Q1;
                if (tL_error2 == null) {
                    m6d m6dVar = (m6d) tLObject3;
                    gj7.w1(gk5Var.a).q4(m6dVar.users, false);
                    gj7.w1(gk5Var.a).j4(m6dVar.chats, false);
                    long e = b6f.h(gk5Var.a).e();
                    int i8 = 0;
                    while (true) {
                        if (i8 < m6dVar.participants.size()) {
                            if (xa7.G1(m6dVar.participants.get(i8).peer) == e) {
                                m6dVar.participants.remove(i8);
                            } else {
                                i8++;
                            }
                        }
                    }
                    gk5Var.N1--;
                    if (zqdVar.filter instanceof qub) {
                        arrayList = gk5Var.R1;
                        xo6Var = xo6Var4;
                    } else {
                        xo6Var = xo6Var3;
                        arrayList = arrayList12;
                    }
                    arrayList.clear();
                    arrayList.addAll(m6dVar.participants);
                    int size = m6dVar.participants.size();
                    for (int i9 = 0; i9 < size; i9++) {
                        TLRPC.ChannelParticipant channelParticipant = m6dVar.participants.get(i9);
                        xo6Var.k(xa7.G1(channelParticipant.peer), channelParticipant);
                    }
                    int size2 = arrayList12.size();
                    int i10 = 0;
                    while (i10 < size2) {
                        long G1 = xa7.G1(((TLRPC.ChannelParticipant) arrayList12.get(i10)).peer);
                        boolean z3 = xo6Var4.f(G1) != null || ((xo6Var2 = gk5Var.X1) != null && xo6Var2.h(G1) >= 0);
                        qzc b24 = gj7.w1(gk5Var.a).b2(Long.valueOf(G1));
                        if (b24 == null || !b24.bot) {
                            z = z3;
                            break;
                        }
                        z = true;
                        if (z) {
                            arrayList12.remove(i10);
                            xo6Var3.l(G1);
                            i10--;
                            size2--;
                        }
                        i10++;
                    }
                    try {
                        if (gk5Var.P1.participants_count <= 200) {
                            Collections.sort(arrayList, new ah2(gk5Var, ConnectionsManager.getInstance(gk5Var.a).getCurrentTime(), true ? (byte) 1 : (byte) 0));
                        }
                    } catch (Exception e2) {
                        tg4.g(e2, true);
                    }
                }
                if (gk5Var.N1 <= 0) {
                    gk5Var.V1 = false;
                    gk5Var.W1 = true;
                    if (gk5Var.j2 == 1) {
                        b = 1;
                    } else {
                        jf9 jf9Var = gk5Var.o1;
                        b = jf9Var != null ? jf9Var.b() - 1 : 0;
                    }
                    gk5Var.F0(b);
                    if (arrayList12.isEmpty()) {
                        gk5Var.a2 = true;
                        gk5Var.I0();
                    }
                }
                gk5Var.K0();
                jf9 jf9Var2 = gk5Var.o1;
                if (jf9Var2 != null) {
                    jf9Var2.f();
                    if (zabVar != null && gk5Var.o1.b() == 0 && gk5Var.W1) {
                        zabVar.e(false, true);
                        break;
                    }
                }
                break;
            case 6:
                ((xt5) this.b).P((String) this.e, (String) this.c, (yt5) this.d);
                break;
            case 7:
                g36 g36Var = (g36) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                ezc ezcVar = (ezc) this.d;
                v0e v0eVar = (v0e) this.e;
                e eVar = g36Var.m1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 != null) {
                        "USER_ALREADY_PARTICIPANT".equals(tL_error3.text);
                        qk.c0(g36Var.a, tL_error3, eVar, v0eVar, new Object[0]);
                        break;
                    } else if (ezcVar != null && !ezcVar.chats.isEmpty()) {
                        tub tubVar = ezcVar.chats.get(0);
                        tubVar.left = false;
                        tubVar.kicked = false;
                        gj7.w1(g36Var.a).q4(ezcVar.users, false);
                        gj7.w1(g36Var.a).j4(ezcVar.chats, false);
                        long j = tubVar.id;
                        boolean z4 = !pe2.V(tubVar);
                        Bundle k2 = ss6.k(j, "chat_id");
                        gj7 w13 = gj7.w1(g36Var.a);
                        e eVar2 = g36Var.m1;
                        if (w13.C(k2, eVar2, null, null)) {
                            eVar2.presentFragment(new f36(g36Var, k2, z4, j), eVar2 instanceof yv1);
                            break;
                        }
                    }
                }
                break;
            case 8:
                ze zeVar = (ze) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                v8 v8Var = (v8) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                String str4 = LaunchActivity.I1;
                try {
                    zeVar.dismiss();
                } catch (Exception unused) {
                }
                if (!(tLObject4 instanceof aqb)) {
                    nm.h3(new j66(v8Var, tL_error4, b2));
                    break;
                }
                break;
            case 9:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                j66 j66Var = (j66) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.e;
                String str5 = LaunchActivity.I1;
                try {
                    j66Var.run();
                } catch (Exception e3) {
                    tg4.g(e3, true);
                }
                if (tLObject5 instanceof oac) {
                    oac oacVar = (oac) tLObject5;
                    Pattern pattern = qk.a;
                    oacVar.lang_code = oacVar.lang_code.replace('-', '_').toLowerCase();
                    oacVar.plural_code = oacVar.plural_code.replace('-', '_').toLowerCase();
                    String str6 = oacVar.base_lang_code;
                    if (str6 != null) {
                        oacVar.base_lang_code = str6.replace('-', '_').toLowerCase();
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                    if (ki6.D0().B.c.equals(oacVar.lang_code)) {
                        alertDialog$Builder.a.V = ki6.M0(2131748696, null);
                        a0 = ki6.a0("LanguageSame", null, 2131748687, oacVar.name);
                        alertDialog$Builder.g(ki6.M0(2131747396, null), null);
                        alertDialog$Builder.h(ki6.M0(2131745545, null), new gf(launchActivity, b5));
                    } else if (oacVar.strings_count == 0) {
                        alertDialog$Builder.a.V = ki6.M0(2131748684, null);
                        a0 = ki6.a0("LanguageUnknownCustomAlert", null, 2131748685, oacVar.name);
                        alertDialog$Builder.g(ki6.M0(2131747396, null), null);
                    } else {
                        alertDialog$Builder.a.V = ki6.M0(2131748686, null);
                        boolean z5 = oacVar.official;
                        String str7 = oacVar.name;
                        int i11 = oacVar.translated_count;
                        int i12 = oacVar.strings_count;
                        a0 = z5 ? ki6.a0("LanguageAlert", null, 2131748695, str7, Integer.valueOf((int) Math.ceil((i11 / i12) * 100.0f))) : ki6.a0("LanguageCustomAlert", null, 2131748692, str7, Integer.valueOf((int) Math.ceil((i11 / i12) * 100.0f)));
                        alertDialog$Builder.j(ki6.M0(2131752495, null), new n(oacVar, launchActivity, b3));
                        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nm.X2(a0));
                    int indexOf = TextUtils.indexOf((CharSequence) spannableStringBuilder, '[');
                    if (indexOf != -1) {
                        int i13 = indexOf + 1;
                        i = TextUtils.indexOf((CharSequence) spannableStringBuilder, ']', i13);
                        if (i != -1) {
                            spannableStringBuilder.delete(i, i + 1);
                            spannableStringBuilder.delete(indexOf, i13);
                        }
                    } else {
                        i = -1;
                    }
                    if (indexOf != -1 && i != -1) {
                        spannableStringBuilder.setSpan(new jj(oacVar.translations_url, alertDialog$Builder, (byte) r13), indexOf, i - 1, 33);
                    }
                    TextView textView = new TextView(launchActivity);
                    textView.setText(spannableStringBuilder);
                    textView.setTextSize(1, 16.0f);
                    cke.G(textView, aje.e5, null);
                    cke.C(textView, aje.f5, null);
                    textView.setPadding(nm.M(23.0f), 0, nm.M(23.0f), 0);
                    textView.setMovementMethod(new jm((byte) 0));
                    cke.X(textView, aje.d5, null);
                    alertDialog$Builder.n(textView);
                    launchActivity.G0(alertDialog$Builder);
                    break;
                } else if (tL_error5 != null) {
                    if ("LANG_CODE_NOT_SUPPORTED".equals(tL_error5.text)) {
                        launchActivity.G0(qk.K(launchActivity, null, ki6.M0(2131748683, null)));
                        break;
                    } else {
                        launchActivity.G0(qk.K(launchActivity, null, ki6.M0(2131751028, null) + "\n" + tL_error5.text));
                        break;
                    }
                }
                break;
            case 10:
                fc6 fc6Var = (fc6) this.b;
                xzb xzbVar = (xzb) this.c;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                fc6Var.H = false;
                fc6Var.P = xzbVar.link;
                if (tL_error6 == null) {
                    qad qadVar = (qad) tLObject6;
                    ArrayList<qzc> arrayList13 = xzbVar.importers;
                    if (arrayList13 == null) {
                        arrayList13 = new ArrayList<>(3);
                        xzbVar.importers = arrayList13;
                    }
                    arrayList13.clear();
                    while (r13 < qadVar.users.size()) {
                        xzbVar.importers.addAll(qadVar.users);
                        r13++;
                    }
                    fc6Var.e(xzbVar.usage, xzbVar.importers, true);
                    break;
                }
                break;
            case 11:
                zc6 zc6Var = (zc6) this.b;
                e eVar3 = (e) this.c;
                qzc[] qzcVarArr = (qzc[]) this.d;
                p23.e(eVar3.getContext(), zc6Var.b, qzcVarArr[0], (TLRPC.TL_requestPeerTypeCreateBot) this.e, true, new aa5(zc6Var, qzcVarArr, b4), eVar3.getResourceProvider(), zc6.d());
                break;
            case 12:
                ((xc6) this.b).H0((TLObject) this.d, (HashSet) this.c, (TLRPC.TL_error) this.e);
                break;
            case 13:
                ek6 ek6Var = (ek6) this.b;
                ArrayList arrayList14 = (ArrayList) this.c;
                ArrayList arrayList15 = (ArrayList) this.d;
                ArrayList arrayList16 = (ArrayList) this.e;
                ek6Var.getMessagesController().q4(arrayList14, true);
                ek6Var.getMessagesController().j4(arrayList15, true);
                Utilities.d.b(new ak6(ek6Var, arrayList16, r13));
                break;
            case 14:
                f38 f38Var = (f38) this.b;
                View view = (View) this.c;
                EditText editText = (EditText) this.d;
                q00 q00Var = (q00) this.e;
                f38Var.a(0.0f);
                view.setTag(R.id.timeout_callback, null);
                if (editText != null) {
                    editText.post(new j66(editText, q00Var, (byte) 25));
                    break;
                }
                break;
            case 15:
                gm6 gm6Var = (gm6) this.b;
                String str8 = (String) this.e;
                String str9 = (String) this.c;
                tod todVar = (tod) this.d;
                byte[] k1 = str8 != null ? nm.k1(str8) : null;
                fm6 fm6Var = new fm6(gm6Var, str8, str9, r13);
                vhc vhcVar = gm6Var.s.new_algo;
                if (vhcVar instanceof whc) {
                    if (str8 != null) {
                        todVar.new_settings.new_password_hash = qwh.b(k1, (whc) vhcVar);
                        if (todVar.new_settings.new_password_hash == null) {
                            TLRPC.TL_error tL_error7 = new TLRPC.TL_error();
                            tL_error7.text = "ALGO_INVALID";
                            fm6Var.run(null, tL_error7);
                        }
                    }
                    i2 = ((e) gm6Var.K).currentAccount;
                    ConnectionsManager.getInstance(i2).sendRequest(todVar, fm6Var, 10);
                    break;
                } else {
                    TLRPC.TL_error tL_error8 = new TLRPC.TL_error();
                    tL_error8.text = "PASSWORD_HASH_INVALID";
                    fm6Var.run(null, tL_error8);
                    break;
                }
            case 16:
                tm6 tm6Var = (tm6) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                String str10 = (String) this.e;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.d;
                po6 po6Var = tm6Var.H;
                po6Var.O1(false, true);
                tm6Var.n = false;
                if (emb.d(hqb.b, tLObject7)) {
                    Bundle bundle = new Bundle();
                    bundle.putString("emailCode", str10);
                    bundle.putString("password", tm6Var.h);
                    po6Var.a2(9, true, bundle, false);
                    break;
                } else if (tL_error9 != null && !tL_error9.text.startsWith("CODE_INVALID")) {
                    if (tL_error9.text.startsWith("FLOOD_WAIT")) {
                        int intValue = Utilities.A(tL_error9.text).intValue();
                        po6Var.P1(ki6.M0(2131745632, null), ki6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? ki6.G(intValue, "Seconds", new Object[0]) : ki6.G(intValue / 60, "Minutes", new Object[0])));
                        break;
                    } else {
                        po6Var.P1(ki6.M0(2131745632, null), tL_error9.text);
                        break;
                    }
                } else {
                    tm6Var.n(true);
                    break;
                }
                break;
            case 17:
                un6 un6Var = (un6) this.b;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.c;
                Bundle bundle2 = (Bundle) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                po6 po6Var2 = un6Var.y0;
                un6Var.j0 = false;
                if (tL_error10 == null) {
                    un6Var.u0 = bundle2;
                    if (tLObject8 instanceof e6d) {
                        e6d e6dVar = (e6d) tLObject8;
                        un6Var.v0 = e6dVar;
                        s5d s5dVar = e6dVar.type;
                        if (s5dVar instanceof c6d) {
                            un6Var.m0 = 17;
                        } else if (s5dVar instanceof d6d) {
                            un6Var.m0 = 16;
                        }
                        po6Var2.F1(bundle2, e6dVar, true);
                    } else if (tLObject8 instanceof f6d) {
                        f6d f6dVar = (f6d) tLObject8;
                        bundle2.putString("product", f6dVar.store_product);
                        bundle2.putString("phoneHash", f6dVar.phone_code_hash);
                        bundle2.putString("support_email_address", f6dVar.support_email_address);
                        bundle2.putString("support_email_subject", f6dVar.support_email_subject);
                        bundle2.putString("currency", f6dVar.currency);
                        bundle2.putInt("premium_days", f6dVar.premium_days);
                        bundle2.putLong("amount", f6dVar.amount);
                        po6Var2.a2(18, true, bundle2, true);
                    }
                } else {
                    String str11 = tL_error10.text;
                    if (str11 != null) {
                        if (str11.contains("PHONE_NUMBER_INVALID")) {
                            po6Var2.P1(ki6.M0(2131745632, null), ki6.M0(2131748821, null));
                        } else if (tL_error10.text.contains("PHONE_CODE_EMPTY") || tL_error10.text.contains("PHONE_CODE_INVALID")) {
                            po6Var2.P1(ki6.M0(2131745632, null), ki6.M0(2131748825, null));
                        } else if (tL_error10.text.contains("PHONE_CODE_EXPIRED")) {
                            un6Var.c(true);
                            po6Var2.a2(0, true, null, true);
                            po6Var2.P1(ki6.M0(2131745632, null), ki6.M0(2131751944, null));
                        } else if (tL_error10.text.startsWith("FLOOD_WAIT")) {
                            po6Var2.P1(ki6.M0(2131745632, null), ki6.M0(2131750605, null));
                        } else if (tL_error10.code != -1000) {
                            po6Var2.P1(ki6.M0(2131745632, null), ki6.M0(2131751028, null) + "\n" + tL_error10.text);
                        }
                    }
                }
                un6Var.z(false);
                break;
            case 18:
                ((zn6) this.b).n((String) this.e, (String) this.c, (String) this.d);
                break;
            case 19:
                zn6 zn6Var = (zn6) this.b;
                ix8 ix8Var = (ix8) this.c;
                en3 en3Var = (en3) this.d;
                n8c n8cVar = (n8c) this.e;
                po6 po6Var3 = zn6Var.w;
                po6Var3.e = true;
                ck0.h().c(ix8Var.c, new px(en3Var, b4));
                ck0.h().h = new yn6(en3Var, r13);
                ck0 h = ck0.h();
                Activity parentActivity = po6Var3.getParentActivity();
                i3 = ((e) po6Var3).currentAccount;
                j5 a = j5.a(i3);
                fj2 fj2Var = new fj2(b3, (boolean) r13);
                fj2Var.m0(ix8Var);
                h.k(parentActivity, a, n8cVar, Collections.singletonList(fj2Var.r()));
                break;
            case 20:
                oo6 oo6Var = (oo6) this.b;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.c;
                TLObject tLObject9 = (TLObject) this.d;
                String str12 = (String) this.e;
                oo6Var.Q = false;
                po6 po6Var4 = oo6Var.m0;
                po6Var4.b2(false, true);
                if (tL_error11 == null) {
                    p3d p3dVar = (p3d) tLObject9;
                    if (TwoStepVerificationActivity.j0(p3dVar, true)) {
                        Bundle bundle3 = new Bundle();
                        SerializedData serializedData = new SerializedData(p3dVar.getObjectSize());
                        p3dVar.serializeToStream(serializedData);
                        bundle3.putString("password", Utilities.f(serializedData.toByteArray()));
                        bundle3.putString("phoneFormated", str12);
                        po6Var4.a2(6, true, bundle3, false);
                        break;
                    } else {
                        qk.u0(po6Var4.getParentActivity(), ki6.M0(2131743269, "UpdateAppAlert"), true);
                        break;
                    }
                } else {
                    po6Var4.P1(ki6.M0(2131745632, null), tL_error11.text);
                    break;
                }
            case 21:
                zs6 zs6Var = (zs6) this.b;
                boolean[] zArr = (boolean[]) this.c;
                ArrayList arrayList17 = (ArrayList) this.d;
                boolean[] zArr2 = (boolean[]) this.e;
                zArr[0] = true;
                nm.r(zs6Var.U);
                for (int i14 = 0; i14 < arrayList17.size(); i14++) {
                    ((TL_stories.StoryItem) arrayList17.get(i14)).pinned = zArr2[i14];
                }
                zs6Var.getMessagesController().S1().q0(zs6Var.e, arrayList17, false);
                break;
            case 22:
                try {
                    nm.h3(new ke5(this.b, (String) this.c, (Serializable) MediaController.getWaveform((String) this.e), this.d, (byte) 23));
                    break;
                } catch (Exception e4) {
                    tg4.g(e4, true);
                    return;
                }
            case 23:
                MediaController mediaController = (MediaController) this.b;
                String str13 = (String) this.e;
                byte[] bArr = (byte[]) this.c;
                xa7 xa7Var = (xa7) this.d;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                xa7 xa7Var2 = (xa7) mediaController.g0.remove(str13);
                if (xa7Var2 != null) {
                    int i15 = xa7Var2.K1;
                    if (bArr != null && xa7Var2.I0() != null) {
                        int i16 = 0;
                        while (true) {
                            if (i16 < xa7Var2.I0().attributes.size()) {
                                TLRPC.DocumentAttribute documentAttribute = xa7Var2.I0().attributes.get(i16);
                                if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                                    documentAttribute.waveform = bArr;
                                    documentAttribute.flags |= 4;
                                } else {
                                    i16++;
                                }
                            }
                        }
                        rcd rcdVar = new rcd();
                        rcdVar.messages.add(xa7Var2.k);
                        xl7.b0(i15).m1(-1, 0, xa7Var.r1 ? 1 : 0, xa7.E0(xa7Var2.k), 0L, rcdVar, false);
                        yv7.f(i15).k(52, Long.valueOf(xa7.E0(xa7Var2.k)), ss6.t(xa7Var2));
                        break;
                    }
                }
                break;
            case 24:
                boolean[] zArr3 = (boolean[]) this.b;
                ze zeVar2 = (ze) this.c;
                Uri uri = (Uri) this.d;
                rm1 rm1Var = (rm1) this.e;
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                zArr3[0] = true;
                try {
                    if (zeVar2.isShowing()) {
                        zeVar2.dismiss();
                    }
                } catch (Exception e5) {
                    tg4.g(e5, true);
                }
                if (uri != null) {
                    rm1Var.a(uri);
                    break;
                }
                break;
            case 25:
                sy6 sy6Var = (sy6) this.b;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.c;
                TLObject tLObject10 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                ArrayList arrayList18 = sy6Var.K1;
                if (tL_error12 == null && (tLObject10 instanceof cdd)) {
                    cdd cddVar = (cdd) tLObject10;
                    arrayList18.clear();
                    arrayList18.addAll(cddVar.reactions);
                    sy6.X1(sharedPreferences, cddVar.hash, cddVar.reactions);
                    sy6Var.getNotificationCenter().k(yv7.n3, 0L);
                }
                sy6Var.N1 = false;
                break;
            case 26:
                ((sy6) this.b).e1(5, true, false, false, new sh7((boolean[]) this.c, (ArrayList[]) this.d, (lx6) this.e, (byte) 28));
                break;
            case 27:
                sy6 sy6Var2 = (sy6) this.b;
                String[] strArr = (String[]) this.c;
                py6 py6Var = (py6) this.d;
                ArrayList arrayList19 = (ArrayList) this.e;
                for (String str14 : strArr) {
                    if (sy6Var2.F1.get(str14) != null) {
                        break;
                    }
                }
                py6Var.c(null, arrayList19);
                break;
            case 28:
                a();
                break;
            default:
                d47 d47Var = (d47) this.b;
                tl9 tl9Var = (tl9) this.c;
                try {
                    tl9Var.m(d47Var.b((c37) this.d, (vl6) this.e));
                    break;
                } catch (RuntimeException e6) {
                    tl9Var.l(e6);
                }
        }
    }

    public /* synthetic */ ke5(tm6 tm6Var, TLObject tLObject, String str, TLRPC.TL_error tL_error) {
        this.a = (byte) 16;
        this.b = tm6Var;
        this.c = tLObject;
        this.e = str;
        this.d = tL_error;
    }

    public /* synthetic */ ke5(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ ke5(Object obj, String str, Serializable serializable, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.e = str;
        this.c = serializable;
        this.d = obj2;
    }

    public /* synthetic */ ke5(String str, ArrayList arrayList, ArrayList arrayList2, f8a f8aVar) {
        this.a = (byte) 28;
        this.e = str;
        this.b = arrayList;
        this.c = arrayList2;
        this.d = f8aVar;
    }
}
