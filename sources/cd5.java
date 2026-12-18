// default package

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cd5 implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ cd5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02ff  */
    @Override // yvc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        TLRPC.Document document;
        boolean z;
        AnimatorSet animatorSet;
        ArrayList arrayList;
        int i;
        byte b = this.a;
        byte b2 = 3;
        float f = 1.0f;
        int i2 = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                c cVar = (c) obj3;
                ged gedVar = (ged) obj2;
                String str = (String) obj;
                if (str != null) {
                    c.m("disableBackupWithoutUpdatingPhrase: ".concat(str));
                    gedVar.a(str);
                    break;
                } else {
                    c.S("sending disableBackup to server");
                    sg8.a(cVar.a, new vb((byte) 6), null, null, null, new pq0(cVar, gedVar, b2), true, true, new w84((cp4) null, (sc5) null));
                    break;
                }
            case 1:
                ce5 ce5Var = (ce5) obj3;
                ce5Var.k = false;
                v18.f(ce5Var.a).k(v18.g4, new Object[0]);
                ((tfd) obj2).a((String) obj);
                break;
            case 2:
                ((pd5) obj3).close();
                ((cd5) obj2).a((String) obj);
                break;
            case 3:
                cm.f3(new dn4(obj3, obj2, obj, (byte) 11));
                break;
            case 4:
                ((wf5) obj3).h = false;
                ((bf5) obj2).a(null, (String) obj);
                break;
            case 5:
                ((pd5) obj3).close();
                ((sd) obj2).a((String) obj);
                break;
            case 6:
                ((pd5) obj3).close();
                ((sd) obj2).a((String) obj);
                break;
            case 7:
                ek5 ek5Var = (ek5) obj3;
                ((wb) obj2).setVisibility(0);
                ek5Var.c = (Bitmap) obj;
                Paint paint = new Paint(1);
                ek5Var.d = paint;
                Bitmap bitmap = ek5Var.c;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                ek5Var.e = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                cm.i(colorMatrix, j6c.I.o() ? 0.05f : 0.25f);
                cm.h(colorMatrix, j6c.I.o() ? -0.02f : -0.04f);
                ek5Var.d.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            case 8:
                LaunchActivity launchActivity = (LaunchActivity) obj3;
                it9 it9Var = (it9) obj;
                String str2 = LaunchActivity.G1;
                launchActivity.v1 = null;
                it9Var.g0((Uri) obj2);
                launchActivity.t0(it9Var);
                break;
            case 9:
                bi6 bi6Var = (bi6) obj3;
                TLRPC.User[] userArr = (TLRPC.User[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                bi6Var.c();
                if (user != null) {
                    long j = userArr[0].id;
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    bi6Var.v(new ai6(bundle, user, userArr, j), false);
                    break;
                }
                break;
            case 10:
                xt8 xt8Var = (xt8) obj3;
                cm6 cm6Var = (cm6) obj2;
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                if (xt8Var != null) {
                    xt8Var.a();
                }
                if (cm6Var != null) {
                    cm6Var.c(surfaceTexture);
                    break;
                } else if (surfaceTexture != null) {
                    surfaceTexture.release();
                    break;
                }
                break;
            case 11:
                zu7 zu7Var = (zu7) obj3;
                String str3 = (String) obj2;
                List<TLRPC.User> list = (List) obj;
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = zu7Var.Z1;
                arrayList2.clear();
                if (list != null) {
                    for (TLRPC.User user2 : list) {
                        if (user2 != null && !hashSet.contains(Long.valueOf(user2.id)) && zu7Var.T0(user2)) {
                            arrayList2.add(user2);
                            hashSet.add(Long.valueOf(user2.id));
                        }
                    }
                }
                Boolean bool = zu7Var.l2;
                if (bool == null || !bool.booleanValue()) {
                    zu7Var.W0(true, true);
                    break;
                } else {
                    cd5 cd5Var = new cd5(zu7Var, hashSet, (byte) 12);
                    ep7 s1 = ep7.s1(ztc.w0);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(ztc.w0);
                    if (str3 == null || str3.isEmpty()) {
                        cm.f3(new a00(cd5Var, (byte) 19));
                    } else {
                        TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                        tL_contacts_search.q = str3;
                        tL_contacts_search.limit = 50;
                        i2 = connectionsManager.sendRequest(tL_contacts_search, new lm(s1, cd5Var, b2));
                    }
                    zu7Var.g2 = i2;
                    break;
                }
                break;
            case 12:
                zu7 zu7Var2 = (zu7) obj3;
                HashSet hashSet2 = (HashSet) obj2;
                List<TLRPC.User> list2 = (List) obj;
                if (list2 != null) {
                    for (TLRPC.User user3 : list2) {
                        if (user3 != null && !hashSet2.contains(Long.valueOf(user3.id)) && zu7Var2.T0(user3)) {
                            zu7Var2.Z1.add(user3);
                            hashSet2.add(Long.valueOf(user3.id));
                        }
                    }
                }
                zu7Var2.W0(true, true);
                break;
            case 13:
                jy7 jy7Var = (jy7) obj3;
                String str4 = (String) obj2;
                TLRPC.User user4 = (TLRPC.User) obj;
                if (user4 == null) {
                    jy7Var.J1.setImageDrawable(null);
                    jy7Var.s1.setText(cm.H2(cm.Q2(on6.M0(2131747953, null), -1, 0, new dq7(jy7Var, str4, (byte) 16), null), true, cm.M(2.6666667f), cm.M(1.0f)));
                } else {
                    Drawable mutate = jy7Var.getContext().getResources().getDrawable(R.drawable.msg_text_check).mutate();
                    m7c.x(jy7Var.J1, mutate, j6c.p6, jy7Var.K0, PorterDuff.Mode.SRC_IN);
                    jy7Var.J1.setImageDrawable(mutate);
                    boolean z2 = user4.contact;
                    mi6 mi6Var = jy7Var.s1;
                    if (z2) {
                        mi6Var.setText(cm.H2(cm.Q2(on6.M0(2131747954, null), -1, 0, new dq7(jy7Var, user4, (byte) 17), null), true, cm.M(2.6666667f), cm.M(1.0f)));
                    } else {
                        mi6Var.setText(on6.M0(2131747952, null));
                    }
                }
                jy7Var.D0(false);
                break;
            case 14:
                ArrayList arrayList3 = (ArrayList) obj3;
                xf0[] xf0VarArr = (xf0[]) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        String str5 = (String) arrayList3.get(i3);
                        int i4 = 0;
                        while (true) {
                            if (i4 < tL_messages_stickerSet.packs.size()) {
                                if (tL_messages_stickerSet.packs.get(i4).documents.isEmpty() || !TextUtils.equals(tL_messages_stickerSet.packs.get(i4).emoticon, str5)) {
                                    i4++;
                                } else {
                                    long longValue = tL_messages_stickerSet.packs.get(i4).documents.get(0).longValue();
                                    for (int i5 = 0; i5 < tL_messages_stickerSet.documents.size(); i5++) {
                                        if (tL_messages_stickerSet.documents.get(i5).id == longValue) {
                                            document = tL_messages_stickerSet.documents.get(i5);
                                        }
                                    }
                                }
                            }
                        }
                        document = null;
                        if (document != null) {
                            xf0VarArr[i3].k(qy5.b(document), "40_40", qy5.c(kj4.x(document.thumbs, 40, false, null, false), document), "40_40", m14.f(str5), null);
                        }
                    }
                    break;
                }
                break;
            case 15:
                ((String[]) obj3)[0] = (String) obj;
                ((c58) obj2).run();
                break;
            case 16:
                j88.x((TL_stars.TL_starGiftUnique) obj3, on6.a0(null, null, ((Boolean) obj).booleanValue() ? 2131749414 : 2131749527, (String) obj2), null);
                break;
            case 17:
                ((w88) obj3).n0((View) obj2, (String) obj);
                break;
            case 18:
                vsb vsbVar = (vsb) obj3;
                ptb ptbVar = (ptb) obj2;
                int max = Math.max(0, Math.max(((Integer) obj).intValue() - ptbVar.getBottomPadding2(), vsbVar.b2 - ptbVar.getPaddingUnderContainer()));
                vsbVar.K();
                if (max > 0) {
                    ca4 ca4Var = vsbVar.n0;
                    if ((ca4Var instanceof b4c) && ((b4c) ca4Var).getEditText().isFocused()) {
                        z = true;
                        animatorSet = vsbVar.r1;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        vsbVar.r1 = new AnimatorSet();
                        arrayList = new ArrayList();
                        lc8 lc8Var = vsbVar.H0;
                        Property property = View.TRANSLATION_Y;
                        arrayList.add(ObjectAnimator.ofFloat(lc8Var, (Property<lc8, Float>) property, max <= 0 ? Math.min(0.0f, ((-max) / 2.0f) - cm.M(8.0f)) : 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(vsbVar.x0, (Property<ec8, Float>) property, max <= 0 ? Math.min(0, cm.M(40.0f) + (-max)) : 0));
                        h7 h7Var = vsbVar.A0;
                        Property property2 = View.ALPHA;
                        arrayList.add(ObjectAnimator.ofFloat(h7Var, (Property<h7, Float>) property2, !z ? 0.0f : 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(vsbVar.f0, (Property<ka8, Float>) property2, (z || vsbVar.f1) ? 1.0f : 0.0f));
                        fa8 fa8Var = vsbVar.e0;
                        if (z && !vsbVar.f1) {
                            f = 0.0f;
                        }
                        arrayList.add(ObjectAnimator.ofFloat(fa8Var, (Property<fa8, Float>) property2, f));
                        vsbVar.N0();
                        vsbVar.r1.playTogether(arrayList);
                        AnimatorSet animatorSet2 = vsbVar.r1;
                        if (z) {
                            animatorSet2.setDuration(350L);
                            vsbVar.r1.setInterpolator(i83.h);
                        } else {
                            animatorSet2.setDuration(250L);
                            vsbVar.r1.setInterpolator(kb.w);
                        }
                        vsbVar.r1.start();
                        for (i = 0; i < arrayList.size(); i++) {
                            ((Animator) arrayList.get(i)).setDuration(z ? 350L : 250L);
                            ((Animator) arrayList.get(i)).setInterpolator(z ? i83.h : kb.w);
                            ((Animator) arrayList.get(i)).start();
                        }
                        if (!z) {
                            vsbVar.J0(false);
                        }
                        if (vsbVar.L1 != z) {
                            vsbVar.W();
                        }
                        vsbVar.L1 = z;
                        break;
                    }
                }
                z = false;
                animatorSet = vsbVar.r1;
                if (animatorSet != null) {
                }
                vsbVar.r1 = new AnimatorSet();
                arrayList = new ArrayList();
                lc8 lc8Var2 = vsbVar.H0;
                Property property3 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(lc8Var2, (Property<lc8, Float>) property3, max <= 0 ? Math.min(0.0f, ((-max) / 2.0f) - cm.M(8.0f)) : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(vsbVar.x0, (Property<ec8, Float>) property3, max <= 0 ? Math.min(0, cm.M(40.0f) + (-max)) : 0));
                h7 h7Var2 = vsbVar.A0;
                Property property22 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(h7Var2, (Property<h7, Float>) property22, !z ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(vsbVar.f0, (Property<ka8, Float>) property22, (z || vsbVar.f1) ? 1.0f : 0.0f));
                fa8 fa8Var2 = vsbVar.e0;
                if (z) {
                    f = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(fa8Var2, (Property<fa8, Float>) property22, f));
                vsbVar.N0();
                vsbVar.r1.playTogether(arrayList);
                AnimatorSet animatorSet22 = vsbVar.r1;
                if (z) {
                }
                vsbVar.r1.start();
                while (i < arrayList.size()) {
                }
                if (!z) {
                }
                if (vsbVar.L1 != z) {
                }
                vsbVar.L1 = z;
                break;
            case 19:
                ic8 ic8Var = (ic8) obj3;
                xb8 xb8Var = (xb8) obj2;
                fid fidVar = (fid) obj;
                if (fidVar != null) {
                    xb8Var.dismiss();
                    ic8Var.s0(false);
                    ic8Var.U(ic8Var.g0(fidVar));
                    break;
                }
                break;
            case 20:
                ic8 ic8Var2 = (ic8) obj3;
                pi6 pi6Var = (pi6) obj2;
                di6 di6Var = (di6) obj;
                if (pi6Var != null) {
                    int i6 = ic8Var2.j1;
                    pi6Var.z0 = di6Var;
                    pi6Var.v0.b(i6, di6Var, false);
                    pi6Var.m();
                    ic8Var2.U(pi6Var);
                    break;
                } else {
                    ic8Var2.U(ic8Var2.Z(di6Var));
                    break;
                }
            case 21:
                xl8 xl8Var = (xl8) obj3;
                cj1 cj1Var = (cj1) obj;
                xl8Var.n3 = cj1Var;
                ig6.i1(new nw0(xl8Var, (byte) 9), (TL_stories.TL_premium_boostsStatus) obj2, cj1Var, xl8Var.f1, true);
                kub kubVar = xl8Var.n0;
                if (kubVar != null) {
                    kubVar.n1 = false;
                    kubVar.U();
                    break;
                }
                break;
            case 22:
                xx8 xx8Var = (xx8) obj3;
                e eVar = (e) obj2;
                Long l = (Long) obj;
                Bundle bundle2 = new Bundle();
                if (l.longValue() >= 0) {
                    bundle2.putLong("user_id", l.longValue());
                } else {
                    bundle2.putLong("chat_id", -l.longValue());
                }
                eVar.presentFragment(new ProfileActivity(bundle2, null));
                xx8Var.b(false);
                break;
            case 23:
                ProfileActivity profileActivity = (ProfileActivity) obj3;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj2;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) obj;
                RectF rectF = ProfileActivity.v7;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday;
                TL_account.TL_birthday tL_birthday2 = userFull.birthday;
                userFull.flags2 |= 32;
                userFull.birthday = tL_birthday;
                profileActivity.getMessagesController().j2();
                profileActivity.getConnectionsManager().sendRequest(updatebirthday, new nh8((Object) profileActivity, (Object) userFull, (Object) tL_birthday2, (byte) 7), 1024);
                break;
            case 24:
                ProfileActivity profileActivity2 = (ProfileActivity) obj3;
                RectF rectF2 = ProfileActivity.v7;
                profileActivity2.getClass();
                ((ee) obj2).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    qtb D = qtb.D(profileActivity2.getParentActivity(), profileActivity2.getCurrentAccount());
                    long a = profileActivity2.a();
                    D.R = a;
                    htb htbVar = D.g1;
                    if (htbVar != null) {
                        htbVar.setDialogId(a);
                    }
                    D.R(null);
                    break;
                }
                break;
            case 25:
                k89 k89Var = (k89) obj3;
                String str6 = (String) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                TLRPC.Document i7 = iia.i(tL_messages_stickerSet2, str6);
                if (i7 == null) {
                    StringBuilder p = wz8.p("couldn't find ", str6, " sticker in EmojiAnimations");
                    String[] strArr = n89.s;
                    pj4.d(p.toString());
                    break;
                } else {
                    m89 m89Var = new m89(null);
                    k89Var.c = m89Var;
                    k89Var.e.add(m89Var);
                    int f2 = q14.f();
                    k89Var.c.L(0);
                    m89 m89Var2 = k89Var.c;
                    String str7 = f2 + "_" + f2 + "_precache";
                    pr8 pr8Var = new pr8(k89Var, (byte) 27);
                    m89Var2.getClass();
                    m89Var2.k1 = new l89(new Runnable[]{pr8Var});
                    m89Var2.c0(qy5.b(i7), str7, null, null, tL_messages_stickerSet2, 0);
                    k89Var.c.H();
                    k89Var.g[1] = true;
                    k89Var.a();
                    break;
                }
            case 26:
                mxa mxaVar = (mxa) obj3;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj2;
                String str8 = (String) obj;
                qeb qebVar = mxaVar.e;
                int i8 = tL_starGiftCollection.collection_id;
                qebVar.getClass();
                TL_stars.updateStarGiftCollection updatestargiftcollection = new TL_stars.updateStarGiftCollection();
                int i9 = qebVar.a;
                updatestargiftcollection.peer = ep7.s1(i9).j1(qebVar.b);
                updatestargiftcollection.collection_id = i8;
                updatestargiftcollection.flags |= 1;
                updatestargiftcollection.title = str8;
                ConnectionsManager.getInstance(i9).sendRequest(updatestargiftcollection, null);
                tL_starGiftCollection.title = str8;
                mxaVar.f(true);
                break;
            case 27:
                hg9 hg9Var = (hg9) obj3;
                eg9 eg9Var = (eg9) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (!eg9Var.G && eg9Var.e == null) {
                    hg9Var.E0(eg9Var, bitmap2);
                    break;
                }
                break;
            case 28:
                ee eeVar = (ee) obj2;
                Boolean bool2 = (Boolean) obj;
                ((ht9) obj3).Z1 = bool2.booleanValue();
                if (bool2.booleanValue()) {
                    eeVar.r(400L);
                    break;
                } else {
                    eeVar.dismiss();
                    break;
                }
            default:
                ((ao0) obj3).a((HashSet) obj2);
                break;
        }
    }
}
