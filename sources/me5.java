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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class me5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ me5(bd6 bd6Var, TLObject tLObject, HashSet hashSet, TLRPC.TL_error tL_error) {
        this.a = (byte) 12;
        this.b = bd6Var;
        this.d = tLObject;
        this.c = hashSet;
        this.e = tL_error;
    }

    private final void a() {
        zz6 zz6Var = (zz6) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        SharedPreferences sharedPreferences = (SharedPreferences) this.e;
        ArrayList arrayList = zz6Var.K1;
        if (tL_error == null && (tLObject instanceof vfd)) {
            vfd vfdVar = (vfd) tLObject;
            arrayList.clear();
            arrayList.addAll(vfdVar.reactions);
            zz6.X1(sharedPreferences, vfdVar.hash, vfdVar.reactions);
            zz6Var.getNotificationCenter().k(ex7.n3, 0L);
        }
        zz6Var.N1 = false;
    }

    private final void b() {
        ((zz6) this.b).e1(5, true, false, false, new wy6(this.c, this.d, this.e, (byte) 0));
    }

    private final void c() {
        zz6 zz6Var = (zz6) this.b;
        String[] strArr = (String[]) this.c;
        wz6 wz6Var = (wz6) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        for (String str : strArr) {
            if (zz6Var.F1.get(str) != null) {
                return;
            }
        }
        wz6Var.c(null, arrayList);
    }

    /* JADX WARN: Code restructure failed: missing block: B:338:0x095f, code lost:
    
        if (faf.z(r11) != false) goto L284;
     */
    /* JADX WARN: Type inference failed for: r5v24, types: [byte[], java.io.Serializable] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int b;
        sp6 sp6Var;
        ArrayList arrayList;
        boolean z;
        sp6 sp6Var2;
        String a0;
        int i;
        int i2;
        int i3;
        byte b2 = 3;
        byte b3 = 10;
        byte b4 = 9;
        byte b5 = 2;
        boolean z2 = true;
        z2 = true;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        switch (this.a) {
            case 0:
                og5 og5Var = (og5) this.b;
                HashSet hashSet = (HashSet) this.c;
                oe2 oe2Var = (oe2) this.d;
                String str = (String) this.e;
                og5Var.getClass();
                lee leeVar = new lee();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Long l = (Long) it.next();
                    long longValue = l.longValue();
                    if (oe2Var != null) {
                        oe2Var.u(longValue);
                    }
                    arrayList2.add(mk7.w1(og5Var.a).b2(l));
                    ArrayList<sbc> arrayList5 = leeVar.id;
                    mk7 w1 = mk7.w1(og5Var.a);
                    arrayList5.add(w1.u1(w1.b2(l)));
                }
                j35 j35Var = new j35((Object) og5Var, (Object) arrayList2, (Object) arrayList3, (Object) arrayList4, (Object) str, (byte) 7);
                if (t9f.h(og5Var.a).p()) {
                    j35Var.run();
                    break;
                } else {
                    ConnectionsManager.getInstance(og5Var.a).sendRequest(leeVar, new oe5(arrayList2, arrayList3, j35Var, (byte) 0));
                    break;
                }
            case 1:
                TLObject tLObject = (TLObject) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                j35 j35Var2 = (j35) this.e;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    for (int i4 = 0; i4 < Math.min(arrayList6.size(), vector.objects.size()); i4++) {
                        if (vector.objects.get(i4) instanceof noc) {
                            arrayList7.add(Long.valueOf(((k2d) arrayList6.get(i4)).id));
                        }
                    }
                }
                j35Var2.run();
                break;
            case 2:
                zf5 zf5Var = (zf5) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str2 = (String) this.e;
                og5 og5Var2 = zf5Var.f;
                j5 j5Var = og5Var2.m1;
                af5 af5Var = og5Var2.k1;
                au5 au5Var = zf5Var.d;
                if (au5Var != null) {
                    af5Var.O0 = au5Var;
                    af5Var.u1 = null;
                    af5Var.v1 = null;
                    zf5Var.d = null;
                }
                if (tL_error == null) {
                    mk7 w12 = mk7.w1(j5Var.a);
                    int i5 = j5Var.a;
                    int i6 = j5Var.a;
                    k2d b22 = w12.b2(Long.valueOf(t9f.h(i5).e()));
                    if (b22 == null) {
                        b22 = t9f.h(i6).f();
                        if (b22 != null) {
                            mk7.w1(i6).n4(b22, false, false);
                        }
                    } else {
                        t9f.h(i6).v(b22);
                    }
                    pjd pjdVar = (pjd) tLObject2;
                    ArrayList<TLRPC.PhotoSize> arrayList8 = pjdVar.photo.sizes;
                    TLRPC.PhotoSize y = pg4.y(arrayList8, ex7.f2, false, null, false);
                    TLRPC.PhotoSize y2 = pg4.y(arrayList8, 800, false, null, false);
                    TLRPC.VideoSize videoSize = pjdVar.photo.video_sizes.isEmpty() ? null : pjdVar.photo.video_sizes.get(0);
                    TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                    b22.photo = tL_userProfilePhoto;
                    TLRPC.VideoSize videoSize2 = videoSize;
                    tL_userProfilePhoto.photo_id = pjdVar.photo.id;
                    if (y != null) {
                        tL_userProfilePhoto.photo_small = y.location;
                    }
                    if (y2 != null) {
                        tL_userProfilePhoto.photo_big = y2.location;
                    }
                    if (y != null && zf5Var.c != null) {
                        pg4.I(og5Var2.a);
                        File M = pg4.M(y, null, true, true);
                        pg4.I(og5Var2.a);
                        pg4.M(zf5Var.c, null, true, true).renameTo(M);
                        StringBuilder sb = new StringBuilder();
                        sb.append(zf5Var.c.volume_id);
                        sb.append("_");
                        String k = mob.k(sb, zf5Var.c.local_id, "@50_50");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(y.location.volume_id);
                        sb2.append("_");
                        z2 = true;
                        zt5.z().P(k, mob.k(sb2, y.location.local_id, "@50_50"), au5.l(og5Var2.a, 1, b22));
                    }
                    if (y2 != null && zf5Var.b != null) {
                        pg4.I(og5Var2.a);
                        File M2 = pg4.M(y2, null, z2, z2);
                        pg4.I(og5Var2.a);
                        pg4.M(zf5Var.b, null, z2, z2).renameTo(M2);
                    }
                    if (videoSize2 != null && str2 != null) {
                        pg4.I(og5Var2.a);
                        new File(str2).renameTo(pg4.M(videoSize2, "mp4", z2, z2));
                    }
                    mk7.w1(i6).W0(b22.id).f();
                    ArrayList arrayList9 = new ArrayList();
                    arrayList9.add(b22);
                    cn7.c0(i6).s1(arrayList9, null, false, true);
                    k2d b23 = mk7.w1(i6).b2(Long.valueOf(zf5Var.e));
                    au5 l2 = au5.l(i6, 0, b23);
                    au5 l3 = au5.l(i6, 1, b23);
                    if (au5.e(zf5Var.b) == null) {
                        l3 = au5.e(zf5Var.c);
                    }
                    af5Var.setCreateThumbFromParent(false);
                    af5Var.H(null, l2, l3, true);
                    zf5Var.c = null;
                    zf5Var.b = null;
                    nm.a4(og5Var2.I1);
                    zf5Var.a(1.0f);
                }
                ex7 f = ex7.f(j5Var.a);
                int i7 = mk7.A5;
                f.k(2, Integer.valueOf(mk7.A5));
                ex7.f(j5Var.a).k(49, new Object[0]);
                t9f.h(j5Var.a).u(true);
                break;
            case 3:
                ((pj5) this.b).l0((ArrayList) this.c, (ArrayList) this.d, (CountDownLatch) this.e);
                break;
            case 4:
                dk5 dk5Var = (dk5) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                ArrayList arrayList11 = (ArrayList) this.d;
                String str3 = (String) this.e;
                dk5Var.d = arrayList10;
                dk5Var.e = arrayList11;
                dk5Var.f();
                ek5 ek5Var = dk5Var.r;
                ek5Var.b.d.setVisibility(8);
                ek5Var.b.e.setText(fj6.a0(null, null, 2131752040, str3));
                ek5Var.b.e(false, true);
                break;
            case 5:
                ik5 ik5Var = (ik5) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                utd utdVar = (utd) this.e;
                scb scbVar = ik5Var.s1;
                sp6 sp6Var3 = ik5Var.T1;
                sp6 sp6Var4 = ik5Var.U1;
                ArrayList arrayList12 = ik5Var.Q1;
                if (tL_error2 == null) {
                    g9d g9dVar = (g9d) tLObject3;
                    mk7.w1(ik5Var.a).o4(g9dVar.users, false);
                    mk7.w1(ik5Var.a).h4(g9dVar.chats, false);
                    long e = t9f.h(ik5Var.a).e();
                    int i8 = 0;
                    while (true) {
                        if (i8 < g9dVar.participants.size()) {
                            if (dc7.G1(g9dVar.participants.get(i8).peer) == e) {
                                g9dVar.participants.remove(i8);
                            } else {
                                i8++;
                            }
                        }
                    }
                    ik5Var.N1--;
                    if (utdVar.filter instanceof ywb) {
                        arrayList = ik5Var.R1;
                        sp6Var = sp6Var4;
                    } else {
                        sp6Var = sp6Var3;
                        arrayList = arrayList12;
                    }
                    arrayList.clear();
                    arrayList.addAll(g9dVar.participants);
                    int size = g9dVar.participants.size();
                    for (int i9 = 0; i9 < size; i9++) {
                        TLRPC.ChannelParticipant channelParticipant = g9dVar.participants.get(i9);
                        sp6Var.k(dc7.G1(channelParticipant.peer), channelParticipant);
                    }
                    int size2 = arrayList12.size();
                    int i10 = 0;
                    while (i10 < size2) {
                        long G1 = dc7.G1(((TLRPC.ChannelParticipant) arrayList12.get(i10)).peer);
                        boolean z8 = sp6Var4.f(G1) != null || ((sp6Var2 = ik5Var.X1) != null && sp6Var2.h(G1) >= 0);
                        k2d b24 = mk7.w1(ik5Var.a).b2(Long.valueOf(G1));
                        if (b24 == null || !b24.bot) {
                            z = z8;
                            break;
                        }
                        z = true;
                        if (z) {
                            arrayList12.remove(i10);
                            sp6Var3.l(G1);
                            i10--;
                            size2--;
                        }
                        i10++;
                    }
                    try {
                        if (ik5Var.P1.participants_count <= 200) {
                            Collections.sort(arrayList, new bh2(ik5Var, ConnectionsManager.getInstance(ik5Var.a).getCurrentTime(), z2 ? (byte) 1 : (byte) 0));
                        }
                    } catch (Exception e2) {
                        ug4.g(e2, true);
                    }
                }
                if (ik5Var.N1 <= 0) {
                    ik5Var.V1 = false;
                    ik5Var.W1 = true;
                    if (ik5Var.j2 == 1) {
                        b = 1;
                    } else {
                        bh9 bh9Var = ik5Var.o1;
                        b = bh9Var != null ? bh9Var.b() - 1 : 0;
                    }
                    ik5Var.F0(b);
                    if (arrayList12.isEmpty()) {
                        ik5Var.a2 = true;
                        ik5Var.I0();
                    }
                }
                ik5Var.K0();
                bh9 bh9Var2 = ik5Var.o1;
                if (bh9Var2 != null) {
                    bh9Var2.f();
                    if (scbVar != null && ik5Var.o1.b() == 0 && ik5Var.W1) {
                        scbVar.e(false, true);
                        break;
                    }
                }
                break;
            case 6:
                ((zt5) this.b).P((String) this.e, (String) this.c, (au5) this.d);
                break;
            case 7:
                h36 h36Var = (h36) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                y1d y1dVar = (y1d) this.d;
                s3e s3eVar = (s3e) this.e;
                e eVar = h36Var.m1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 != null) {
                        "USER_ALREADY_PARTICIPANT".equals(tL_error3.text);
                        qk.c0(h36Var.a, tL_error3, eVar, s3eVar, new Object[0]);
                        break;
                    } else if (y1dVar != null && !y1dVar.chats.isEmpty()) {
                        bxb bxbVar = y1dVar.chats.get(0);
                        bxbVar.left = false;
                        bxbVar.kicked = false;
                        mk7.w1(h36Var.a).o4(y1dVar.users, false);
                        mk7.w1(h36Var.a).h4(y1dVar.chats, false);
                        long j = bxbVar.id;
                        boolean z9 = !qe2.V(bxbVar);
                        Bundle k2 = zt6.k(j, "chat_id");
                        mk7 w13 = mk7.w1(h36Var.a);
                        e eVar2 = h36Var.m1;
                        if (w13.C(k2, eVar2, null, null)) {
                            eVar2.presentFragment(new g36(h36Var, k2, z9, j), eVar2 instanceof yv1);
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
                if (!(tLObject4 instanceof isb)) {
                    nm.h3(new m66(v8Var, tL_error4, b2));
                    break;
                }
                break;
            case 9:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                m66 m66Var = (m66) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.e;
                String str5 = LaunchActivity.I1;
                try {
                    m66Var.run();
                } catch (Exception e3) {
                    ug4.g(e3, true);
                }
                if (tLObject5 instanceof fdc) {
                    fdc fdcVar = (fdc) tLObject5;
                    Pattern pattern = qk.a;
                    fdcVar.lang_code = fdcVar.lang_code.replace('-', '_').toLowerCase();
                    fdcVar.plural_code = fdcVar.plural_code.replace('-', '_').toLowerCase();
                    String str6 = fdcVar.base_lang_code;
                    if (str6 != null) {
                        fdcVar.base_lang_code = str6.replace('-', '_').toLowerCase();
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                    if (fj6.D0().B.c.equals(fdcVar.lang_code)) {
                        alertDialog$Builder.a.V = fj6.M0(2131748696, null);
                        a0 = fj6.a0("LanguageSame", null, 2131748687, fdcVar.name);
                        alertDialog$Builder.g(fj6.M0(2131747363, null), null);
                        alertDialog$Builder.h(fj6.M0(2131745512, null), new gf(launchActivity, b5));
                    } else if (fdcVar.strings_count == 0) {
                        alertDialog$Builder.a.V = fj6.M0(2131748682, null);
                        a0 = fj6.a0("LanguageUnknownCustomAlert", null, 2131748683, fdcVar.name);
                        alertDialog$Builder.g(fj6.M0(2131747363, null), null);
                    } else {
                        alertDialog$Builder.a.V = fj6.M0(2131748684, null);
                        boolean z10 = fdcVar.official;
                        String str7 = fdcVar.name;
                        int i11 = fdcVar.translated_count;
                        int i12 = fdcVar.strings_count;
                        a0 = z10 ? fj6.a0("LanguageAlert", null, 2131748695, str7, Integer.valueOf((int) Math.ceil((i11 / i12) * 100.0f))) : fj6.a0("LanguageCustomAlert", null, 2131748692, str7, Integer.valueOf((int) Math.ceil((i11 / i12) * 100.0f)));
                        alertDialog$Builder.j(fj6.M0(2131752495, null), new n(fdcVar, launchActivity, b4));
                        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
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
                        spannableStringBuilder.setSpan(new jj(fdcVar.translations_url, (Object) alertDialog$Builder, (byte) (z3 ? 1 : 0)), indexOf, i - 1, 33);
                    }
                    TextView textView = new TextView(launchActivity);
                    textView.setText(spannableStringBuilder);
                    textView.setTextSize(1, 16.0f);
                    ane.G(textView, yle.e5, null);
                    ane.C(textView, yle.f5, null);
                    textView.setPadding(nm.M(23.0f), 0, nm.M(23.0f), 0);
                    textView.setMovementMethod(new jm((byte) 0));
                    ane.X(textView, yle.d5, null);
                    alertDialog$Builder.n(textView);
                    launchActivity.G0(alertDialog$Builder);
                    break;
                } else if (tL_error5 != null) {
                    if ("LANG_CODE_NOT_SUPPORTED".equals(tL_error5.text)) {
                        launchActivity.G0(qk.K(launchActivity, null, fj6.M0(2131748681, null)));
                        break;
                    } else {
                        launchActivity.G0(qk.K(launchActivity, null, fj6.M0(2131751028, null) + "\n" + tL_error5.text));
                        break;
                    }
                }
                break;
            case 10:
                jc6 jc6Var = (jc6) this.b;
                o2c o2cVar = (o2c) this.c;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                jc6Var.H = false;
                jc6Var.P = o2cVar.link;
                if (tL_error6 == null) {
                    kdd kddVar = (kdd) tLObject6;
                    ArrayList<k2d> arrayList13 = o2cVar.importers;
                    if (arrayList13 == null) {
                        arrayList13 = new ArrayList<>(3);
                        o2cVar.importers = arrayList13;
                    }
                    arrayList13.clear();
                    for (int i14 = 0; i14 < kddVar.users.size(); i14++) {
                        o2cVar.importers.addAll(kddVar.users);
                    }
                    jc6Var.e(o2cVar.usage, o2cVar.importers, true);
                    break;
                }
                break;
            case 11:
                dd6 dd6Var = (dd6) this.b;
                e eVar3 = (e) this.c;
                k2d[] k2dVarArr = (k2d[]) this.d;
                q23.e(eVar3.getContext(), dd6Var.b, k2dVarArr[0], (TLRPC.TL_requestPeerTypeCreateBot) this.e, true, new ca5(dd6Var, k2dVarArr, b4), eVar3.getResourceProvider(), dd6.d());
                break;
            case 12:
                ((bd6) this.b).H0((TLObject) this.d, (HashSet) this.c, (TLRPC.TL_error) this.e);
                break;
            case 13:
                qi6.k((String) this.e, (ConcurrentHashMap) this.b, (ConcurrentHashMap) this.c, (boolean[]) this.d);
                break;
            case 14:
                zk6 zk6Var = (zk6) this.b;
                ArrayList arrayList14 = (ArrayList) this.c;
                ArrayList arrayList15 = (ArrayList) this.d;
                ArrayList arrayList16 = (ArrayList) this.e;
                zk6Var.getMessagesController().o4(arrayList14, true);
                zk6Var.getMessagesController().h4(arrayList15, true);
                Utilities.d.b(new vk6(zk6Var, arrayList16, z4 ? 1 : 0));
                break;
            case 15:
                w48 w48Var = (w48) this.b;
                View view = (View) this.c;
                EditText editText = (EditText) this.d;
                q00 q00Var = (q00) this.e;
                w48Var.a(0.0f);
                view.setTag(R.id.timeout_callback, null);
                if (editText != null) {
                    editText.post(new m66(editText, q00Var, (byte) 27));
                    break;
                }
                break;
            case 16:
                an6 an6Var = (an6) this.b;
                String str8 = (String) this.e;
                String str9 = (String) this.c;
                ord ordVar = (ord) this.d;
                byte[] k1 = str8 != null ? nm.k1(str8) : null;
                zm6 zm6Var = new zm6(an6Var, str8, str9, z5 ? 1 : 0);
                nkc nkcVar = an6Var.s.new_algo;
                if (nkcVar instanceof okc) {
                    if (str8 != null) {
                        ordVar.new_settings.new_password_hash = i0i.b(k1, (okc) nkcVar);
                        if (ordVar.new_settings.new_password_hash == null) {
                            TLRPC.TL_error tL_error7 = new TLRPC.TL_error();
                            tL_error7.text = "ALGO_INVALID";
                            zm6Var.run(null, tL_error7);
                        }
                    }
                    i2 = ((e) an6Var.K).currentAccount;
                    ConnectionsManager.getInstance(i2).sendRequest(ordVar, zm6Var, 10);
                    break;
                } else {
                    TLRPC.TL_error tL_error8 = new TLRPC.TL_error();
                    tL_error8.text = "PASSWORD_HASH_INVALID";
                    zm6Var.run(null, tL_error8);
                    break;
                }
            case 17:
                pn6 pn6Var = (pn6) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                String str10 = (String) this.e;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.d;
                kp6 kp6Var = pn6Var.H;
                kp6Var.O1(false, true);
                pn6Var.n = false;
                if (mob.d(psb.b, tLObject7)) {
                    Bundle bundle = new Bundle();
                    bundle.putString("emailCode", str10);
                    bundle.putString("password", pn6Var.h);
                    kp6Var.a2(9, true, bundle, false);
                    break;
                } else if (tL_error9 != null && !tL_error9.text.startsWith("CODE_INVALID")) {
                    if (tL_error9.text.startsWith("FLOOD_WAIT")) {
                        int intValue = Utilities.A(tL_error9.text).intValue();
                        kp6Var.P1(fj6.M0(2131745599, null), fj6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? fj6.G(intValue, "Seconds", new Object[0]) : fj6.G(intValue / 60, "Minutes", new Object[0])));
                        break;
                    } else {
                        kp6Var.P1(fj6.M0(2131745599, null), tL_error9.text);
                        break;
                    }
                } else {
                    pn6Var.n(true);
                    break;
                }
                break;
            case 18:
                po6 po6Var = (po6) this.b;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.c;
                Bundle bundle2 = (Bundle) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                kp6 kp6Var2 = po6Var.y0;
                po6Var.j0 = false;
                if (tL_error10 == null) {
                    po6Var.u0 = bundle2;
                    if (tLObject8 instanceof y8d) {
                        y8d y8dVar = (y8d) tLObject8;
                        po6Var.v0 = y8dVar;
                        m8d m8dVar = y8dVar.type;
                        if (m8dVar instanceof w8d) {
                            po6Var.m0 = 17;
                        } else if (m8dVar instanceof x8d) {
                            po6Var.m0 = 16;
                        }
                        kp6Var2.F1(bundle2, y8dVar, true);
                    } else if (tLObject8 instanceof z8d) {
                        z8d z8dVar = (z8d) tLObject8;
                        bundle2.putString("product", z8dVar.store_product);
                        bundle2.putString("phoneHash", z8dVar.phone_code_hash);
                        bundle2.putString("support_email_address", z8dVar.support_email_address);
                        bundle2.putString("support_email_subject", z8dVar.support_email_subject);
                        bundle2.putString("currency", z8dVar.currency);
                        bundle2.putInt("premium_days", z8dVar.premium_days);
                        bundle2.putLong("amount", z8dVar.amount);
                        kp6Var2.a2(18, true, bundle2, true);
                    }
                } else {
                    String str11 = tL_error10.text;
                    if (str11 != null) {
                        if (str11.contains("PHONE_NUMBER_INVALID")) {
                            kp6Var2.P1(fj6.M0(2131745599, null), fj6.M0(2131748821, null));
                        } else if (tL_error10.text.contains("PHONE_CODE_EMPTY") || tL_error10.text.contains("PHONE_CODE_INVALID")) {
                            kp6Var2.P1(fj6.M0(2131745599, null), fj6.M0(2131748825, null));
                        } else if (tL_error10.text.contains("PHONE_CODE_EXPIRED")) {
                            po6Var.c(true);
                            kp6Var2.a2(0, true, null, true);
                            kp6Var2.P1(fj6.M0(2131745599, null), fj6.M0(2131751944, null));
                        } else if (tL_error10.text.startsWith("FLOOD_WAIT")) {
                            kp6Var2.P1(fj6.M0(2131745599, null), fj6.M0(2131750605, null));
                        } else if (tL_error10.code != -1000) {
                            kp6Var2.P1(fj6.M0(2131745599, null), fj6.M0(2131751028, null) + "\n" + tL_error10.text);
                        }
                    }
                }
                po6Var.z(false);
                break;
            case 19:
                ((uo6) this.b).n((String) this.e, (String) this.c, (String) this.d);
                break;
            case 20:
                uo6 uo6Var = (uo6) this.b;
                zy8 zy8Var = (zy8) this.c;
                fn3 fn3Var = (fn3) this.d;
                ebc ebcVar = (ebc) this.e;
                kp6 kp6Var3 = uo6Var.w;
                kp6Var3.e = true;
                ck0.h().c(zy8Var.c, new px(fn3Var, b3));
                ck0.h().h = new to6(fn3Var, z7 ? 1 : 0);
                ck0 h = ck0.h();
                Activity parentActivity = kp6Var3.getParentActivity();
                i3 = ((e) kp6Var3).currentAccount;
                j5 a = j5.a(i3);
                gj2 gj2Var = new gj2(b4, z6 ? 1 : 0);
                gj2Var.l0(zy8Var);
                h.k(parentActivity, a, ebcVar, Collections.singletonList(gj2Var.r()));
                break;
            case 21:
                jp6 jp6Var = (jp6) this.b;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.c;
                TLObject tLObject9 = (TLObject) this.d;
                String str12 = (String) this.e;
                jp6Var.Q = false;
                kp6 kp6Var4 = jp6Var.m0;
                kp6Var4.b2(false, true);
                if (tL_error11 == null) {
                    j6d j6dVar = (j6d) tLObject9;
                    if (TwoStepVerificationActivity.j0(j6dVar, true)) {
                        Bundle bundle3 = new Bundle();
                        SerializedData serializedData = new SerializedData(j6dVar.getObjectSize());
                        j6dVar.serializeToStream(serializedData);
                        bundle3.putString("password", Utilities.f(serializedData.toByteArray()));
                        bundle3.putString("phoneFormated", str12);
                        kp6Var4.a2(6, true, bundle3, false);
                        break;
                    } else {
                        qk.u0(kp6Var4.getParentActivity(), fj6.M0(2131743235, "UpdateAppAlert"), true);
                        break;
                    }
                } else {
                    kp6Var4.P1(fj6.M0(2131745599, null), tL_error11.text);
                    break;
                }
            case 22:
                gu6 gu6Var = (gu6) this.b;
                boolean[] zArr = (boolean[]) this.c;
                ArrayList arrayList17 = (ArrayList) this.d;
                boolean[] zArr2 = (boolean[]) this.e;
                zArr[0] = true;
                nm.r(gu6Var.U);
                for (int i15 = 0; i15 < arrayList17.size(); i15++) {
                    ((TL_stories.StoryItem) arrayList17.get(i15)).pinned = zArr2[i15];
                }
                gu6Var.getMessagesController().S1().q0(gu6Var.e, arrayList17, false);
                break;
            case 23:
                try {
                    nm.h3(new me5(this.b, (String) this.c, (Serializable) MediaController.getWaveform((String) this.e), this.d, (byte) 24));
                    break;
                } catch (Exception e4) {
                    ug4.g(e4, true);
                    return;
                }
            case 24:
                MediaController mediaController = (MediaController) this.b;
                String str13 = (String) this.e;
                byte[] bArr = (byte[]) this.c;
                dc7 dc7Var = (dc7) this.d;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                dc7 dc7Var2 = (dc7) mediaController.g0.remove(str13);
                if (dc7Var2 != null) {
                    int i16 = dc7Var2.K1;
                    if (bArr != null && dc7Var2.I0() != null) {
                        int i17 = 0;
                        while (true) {
                            if (i17 < dc7Var2.I0().attributes.size()) {
                                u0c u0cVar = dc7Var2.I0().attributes.get(i17);
                                if (u0cVar instanceof TLRPC.TL_documentAttributeAudio) {
                                    u0cVar.waveform = bArr;
                                    u0cVar.flags |= 4;
                                } else {
                                    i17++;
                                }
                            }
                        }
                        kfd kfdVar = new kfd();
                        kfdVar.messages.add(dc7Var2.k);
                        cn7.c0(i16).n1(-1, 0, dc7Var.r1 ? 1 : 0, dc7.E0(dc7Var2.k), 0L, kfdVar, false);
                        ex7.f(i16).k(52, Long.valueOf(dc7.E0(dc7Var2.k)), zt6.t(dc7Var2));
                        break;
                    }
                }
                break;
            case 25:
                boolean[] zArr3 = (boolean[]) this.b;
                ze zeVar2 = (ze) this.c;
                Uri uri = (Uri) this.d;
                sm1 sm1Var = (sm1) this.e;
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                zArr3[0] = true;
                try {
                    if (zeVar2.isShowing()) {
                        zeVar2.dismiss();
                    }
                } catch (Exception e5) {
                    ug4.g(e5, true);
                }
                if (uri != null) {
                    sm1Var.a(uri);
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
                aaa aaaVar = (aaa) this.d;
                ArrayList arrayList20 = new ArrayList();
                ArrayList arrayList21 = new ArrayList();
                String lowerCase = str14.toLowerCase();
                for (int i18 = 0; i18 < arrayList18.size(); i18++) {
                    if (((TLRPC.TL_messages_stickerSet) arrayList18.get(i18)).keywords != null) {
                        ArrayList<huc> arrayList22 = ((TLRPC.TL_messages_stickerSet) arrayList18.get(i18)).keywords;
                        for (int i19 = 0; i19 < arrayList22.size(); i19++) {
                            for (int i20 = 0; i20 < arrayList22.get(i19).keyword.size(); i20++) {
                                String str15 = arrayList22.get(i19).keyword.get(i20);
                                if (lowerCase.equals(str15)) {
                                    arrayList20.add(Long.valueOf(arrayList22.get(i19).document_id));
                                } else if (lowerCase.contains(str15) || str15.contains(lowerCase)) {
                                    arrayList21.add(Long.valueOf(arrayList22.get(i19).document_id));
                                }
                            }
                        }
                    }
                }
                for (int i21 = 0; i21 < arrayList19.size(); i21++) {
                    if ((arrayList19.get(i21) instanceof luc) && ((luc) arrayList19.get(i21)).keywords != null) {
                        ArrayList<huc> arrayList23 = ((luc) arrayList19.get(i21)).keywords;
                        for (int i22 = 0; i22 < arrayList23.size(); i22++) {
                            for (int i23 = 0; i23 < arrayList23.get(i22).keyword.size(); i23++) {
                                String str16 = arrayList23.get(i22).keyword.get(i23);
                                if (lowerCase.equals(str16)) {
                                    arrayList20.add(Long.valueOf(arrayList23.get(i22).document_id));
                                } else if (lowerCase.contains(str16) || str16.contains(lowerCase)) {
                                    arrayList21.add(Long.valueOf(arrayList23.get(i22).document_id));
                                }
                            }
                        }
                    }
                }
                arrayList20.addAll(arrayList21);
                aaaVar.a(arrayList20);
                break;
        }
    }

    public /* synthetic */ me5(pn6 pn6Var, TLObject tLObject, String str, TLRPC.TL_error tL_error) {
        this.a = (byte) 17;
        this.b = pn6Var;
        this.c = tLObject;
        this.e = str;
        this.d = tL_error;
    }

    public /* synthetic */ me5(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ me5(Object obj, String str, Serializable serializable, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.e = str;
        this.c = serializable;
        this.d = obj2;
    }

    public /* synthetic */ me5(String str, Serializable serializable, Serializable serializable2, Object obj, byte b) {
        this.a = b;
        this.e = str;
        this.b = serializable;
        this.c = serializable2;
        this.d = obj;
    }
}
