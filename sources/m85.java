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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m85 implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ m85(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0301  */
    @Override // zmc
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
        byte b3 = 6;
        float f = 1.0f;
        int i2 = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                c cVar = (c) obj3;
                w3d w3dVar = (w3d) obj2;
                String str = (String) obj;
                if (str != null) {
                    c.m("disableBackupWithoutUpdatingPhrase: ".concat(str));
                    w3dVar.a(str);
                    break;
                } else {
                    c.S("sending disableBackup to server");
                    z98.a(cVar.a, new vb(b3), null, null, null, new zp0(cVar, w3dVar, b2), true, true, new d64((ll4) null, (c85) null));
                    break;
                }
            case 1:
                m95 m95Var = (m95) obj3;
                m95Var.k = false;
                sv7.f(m95Var.a).k(sv7.g4, new Object[0]);
                ((j5d) obj2).a((String) obj);
                break;
            case 2:
                ((z85) obj3).close();
                ((m85) obj2).a((String) obj);
                break;
            case 3:
                bm.f3(new pj4(obj3, obj2, obj, (byte) 11));
                break;
            case 4:
                ((fb5) obj3).h = false;
                ((la5) obj2).a(null, (String) obj);
                break;
            case 5:
                ((z85) obj3).close();
                ((rd) obj2).a((String) obj);
                break;
            case 6:
                ((z85) obj3).close();
                ((rd) obj2).a((String) obj);
                break;
            case 7:
                if5 if5Var = (if5) obj3;
                ((wb) obj2).setVisibility(0);
                if5Var.c = (Bitmap) obj;
                Paint paint = new Paint(1);
                if5Var.d = paint;
                Bitmap bitmap = if5Var.c;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                if5Var.e = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                bm.i(colorMatrix, eyb.I.o() ? 0.05f : 0.25f);
                bm.h(colorMatrix, eyb.I.o() ? -0.02f : -0.04f);
                if5Var.d.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            case 8:
                LaunchActivity launchActivity = (LaunchActivity) obj3;
                im9 im9Var = (im9) obj;
                String str2 = LaunchActivity.D1;
                launchActivity.s1 = null;
                im9Var.a0((Uri) obj2);
                launchActivity.t0(im9Var);
                break;
            case 9:
                vc6 vc6Var = (vc6) obj3;
                TLRPC.User[] userArr = (TLRPC.User[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                vc6Var.c();
                if (user != null) {
                    long j = userArr[0].id;
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    vc6Var.v(new uc6(bundle, user, userArr, j), false);
                    break;
                }
                break;
            case 10:
                fn8 fn8Var = (fn8) obj3;
                wg6 wg6Var = (wg6) obj2;
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                if (fn8Var != null) {
                    fn8Var.a();
                }
                if (wg6Var != null) {
                    wg6Var.c(surfaceTexture);
                    break;
                } else if (surfaceTexture != null) {
                    surfaceTexture.release();
                    break;
                }
                break;
            case 11:
                cp7 cp7Var = (cp7) obj3;
                String str3 = (String) obj2;
                List<TLRPC.User> list = (List) obj;
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = cp7Var.W1;
                arrayList2.clear();
                if (list != null) {
                    for (TLRPC.User user2 : list) {
                        if (user2 != null && !hashSet.contains(Long.valueOf(user2.id)) && cp7Var.T0(user2)) {
                            arrayList2.add(user2);
                            hashSet.add(Long.valueOf(user2.id));
                        }
                    }
                }
                Boolean bool = cp7Var.i2;
                if (bool == null || !bool.booleanValue()) {
                    cp7Var.W0(true, true);
                    break;
                } else {
                    m85 m85Var = new m85(cp7Var, hashSet, (byte) 12);
                    mj7 s1 = mj7.s1(glc.t0);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(glc.t0);
                    if (str3 == null || str3.isEmpty()) {
                        bm.f3(new uz(m85Var, (byte) 20));
                    } else {
                        TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                        tL_contacts_search.q = str3;
                        tL_contacts_search.limit = 50;
                        i2 = connectionsManager.sendRequest(tL_contacts_search, new km(s1, m85Var, b2));
                    }
                    cp7Var.d2 = i2;
                    break;
                }
                break;
            case 12:
                cp7 cp7Var2 = (cp7) obj3;
                HashSet hashSet2 = (HashSet) obj2;
                List<TLRPC.User> list2 = (List) obj;
                if (list2 != null) {
                    for (TLRPC.User user3 : list2) {
                        if (user3 != null && !hashSet2.contains(Long.valueOf(user3.id)) && cp7Var2.T0(user3)) {
                            cp7Var2.W1.add(user3);
                            hashSet2.add(Long.valueOf(user3.id));
                        }
                    }
                }
                cp7Var2.W0(true, true);
                break;
            case 13:
                fs7 fs7Var = (fs7) obj3;
                String str4 = (String) obj2;
                TLRPC.User user4 = (TLRPC.User) obj;
                if (user4 == null) {
                    fs7Var.G1.setImageDrawable(null);
                    fs7Var.p1.setText(bm.H2(bm.Q2(ii6.M0(2131747989, null), -1, 0, new gl7(fs7Var, str4, b3), null), true, bm.M(2.6666667f), bm.M(1.0f)));
                } else {
                    Drawable mutate = fs7Var.getContext().getResources().getDrawable(R.drawable.msg_text_check).mutate();
                    gzb.x(fs7Var.G1, mutate, eyb.p6, fs7Var.H0, PorterDuff.Mode.SRC_IN);
                    fs7Var.G1.setImageDrawable(mutate);
                    boolean z2 = user4.contact;
                    gd6 gd6Var = fs7Var.p1;
                    if (z2) {
                        gd6Var.setText(bm.H2(bm.Q2(ii6.M0(2131747990, null), -1, 0, new gl7(fs7Var, user4, (byte) 7), null), true, bm.M(2.6666667f), bm.M(1.0f)));
                    } else {
                        gd6Var.setText(ii6.M0(2131747988, null));
                    }
                }
                fs7Var.D0(false);
                break;
            case 14:
                ArrayList arrayList3 = (ArrayList) obj3;
                mf0[] mf0VarArr = (mf0[]) obj2;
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
                            mf0VarArr[i3].k(tt5.b(document), "40_40", tt5.c(xf4.x(document.thumbs, 40, false, null, false), document), "40_40", ry3.f(str5), null);
                        }
                    }
                    break;
                }
                break;
            case 15:
                ((String[]) obj3)[0] = (String) obj;
                ((zy7) obj2).run();
                break;
            case 16:
                w18.x((TL_stars.TL_starGiftUnique) obj3, ii6.a0(null, null, ((Boolean) obj).booleanValue() ? 2131749438 : 2131749551, (String) obj2), null);
                break;
            case 17:
                ((j28) obj3).h0((View) obj2, (String) obj);
                break;
            case 18:
                blb blbVar = (blb) obj3;
                wlb wlbVar = (wlb) obj2;
                int max = Math.max(0, Math.max(((Integer) obj).intValue() - wlbVar.getBottomPadding2(), blbVar.Y1 - wlbVar.getPaddingUnderContainer()));
                blbVar.K();
                if (max > 0) {
                    h74 h74Var = blbVar.k0;
                    if ((h74Var instanceof yvb) && ((yvb) h74Var).getEditText().isFocused()) {
                        z = true;
                        animatorSet = blbVar.o1;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        blbVar.o1 = new AnimatorSet();
                        arrayList = new ArrayList();
                        v58 v58Var = blbVar.E0;
                        Property property = View.TRANSLATION_Y;
                        arrayList.add(ObjectAnimator.ofFloat(v58Var, (Property<v58, Float>) property, max <= 0 ? Math.min(0.0f, ((-max) / 2.0f) - bm.M(8.0f)) : 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(blbVar.u0, (Property<o58, Float>) property, max <= 0 ? Math.min(0, bm.M(40.0f) + (-max)) : 0));
                        h7 h7Var = blbVar.x0;
                        Property property2 = View.ALPHA;
                        arrayList.add(ObjectAnimator.ofFloat(h7Var, (Property<h7, Float>) property2, !z ? 0.0f : 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(blbVar.c0, (Property<v38, Float>) property2, (z || blbVar.c1) ? 1.0f : 0.0f));
                        q38 q38Var = blbVar.b0;
                        if (z && !blbVar.c1) {
                            f = 0.0f;
                        }
                        arrayList.add(ObjectAnimator.ofFloat(q38Var, (Property<q38, Float>) property2, f));
                        blbVar.N0();
                        blbVar.o1.playTogether(arrayList);
                        AnimatorSet animatorSet2 = blbVar.o1;
                        if (z) {
                            animatorSet2.setDuration(350L);
                            blbVar.o1.setInterpolator(f73.h);
                        } else {
                            animatorSet2.setDuration(250L);
                            blbVar.o1.setInterpolator(kb.w);
                        }
                        blbVar.o1.start();
                        for (i = 0; i < arrayList.size(); i++) {
                            ((Animator) arrayList.get(i)).setDuration(z ? 350L : 250L);
                            ((Animator) arrayList.get(i)).setInterpolator(z ? f73.h : kb.w);
                            ((Animator) arrayList.get(i)).start();
                        }
                        if (!z) {
                            blbVar.J0(false);
                        }
                        if (blbVar.I1 != z) {
                            blbVar.W();
                        }
                        blbVar.I1 = z;
                        break;
                    }
                }
                z = false;
                animatorSet = blbVar.o1;
                if (animatorSet != null) {
                }
                blbVar.o1 = new AnimatorSet();
                arrayList = new ArrayList();
                v58 v58Var2 = blbVar.E0;
                Property property3 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(v58Var2, (Property<v58, Float>) property3, max <= 0 ? Math.min(0.0f, ((-max) / 2.0f) - bm.M(8.0f)) : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(blbVar.u0, (Property<o58, Float>) property3, max <= 0 ? Math.min(0, bm.M(40.0f) + (-max)) : 0));
                h7 h7Var2 = blbVar.x0;
                Property property22 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(h7Var2, (Property<h7, Float>) property22, !z ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(blbVar.c0, (Property<v38, Float>) property22, (z || blbVar.c1) ? 1.0f : 0.0f));
                q38 q38Var2 = blbVar.b0;
                if (z) {
                    f = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(q38Var2, (Property<q38, Float>) property22, f));
                blbVar.N0();
                blbVar.o1.playTogether(arrayList);
                AnimatorSet animatorSet22 = blbVar.o1;
                if (z) {
                }
                blbVar.o1.start();
                while (i < arrayList.size()) {
                }
                if (!z) {
                }
                if (blbVar.I1 != z) {
                }
                blbVar.I1 = z;
                break;
            case 19:
                s58 s58Var = (s58) obj3;
                h58 h58Var = (h58) obj2;
                w7d w7dVar = (w7d) obj;
                if (w7dVar != null) {
                    h58Var.dismiss();
                    s58Var.s0(false);
                    s58Var.U(s58Var.g0(w7dVar));
                    break;
                }
                break;
            case 20:
                s58 s58Var2 = (s58) obj3;
                jd6 jd6Var = (jd6) obj2;
                xc6 xc6Var = (xc6) obj;
                if (jd6Var != null) {
                    int i6 = s58Var2.g1;
                    jd6Var.w0 = xc6Var;
                    jd6Var.s0.b(i6, xc6Var, false);
                    jd6Var.m();
                    s58Var2.U(jd6Var);
                    break;
                } else {
                    s58Var2.U(s58Var2.Z(xc6Var));
                    break;
                }
            case 21:
                ff8 ff8Var = (ff8) obj3;
                ii1 ii1Var = (ii1) obj;
                ff8Var.k3 = ii1Var;
                cb6.i1(new zv0(ff8Var, (byte) 9), (TL_stories.TL_premium_boostsStatus) obj2, ii1Var, ff8Var.c1, true);
                qmb qmbVar = ff8Var.k0;
                if (qmbVar != null) {
                    qmbVar.k1 = false;
                    qmbVar.U();
                    break;
                }
                break;
            case 22:
                er8 er8Var = (er8) obj3;
                e eVar = (e) obj2;
                Long l = (Long) obj;
                Bundle bundle2 = new Bundle();
                if (l.longValue() >= 0) {
                    bundle2.putLong("user_id", l.longValue());
                } else {
                    bundle2.putLong("chat_id", -l.longValue());
                }
                eVar.presentFragment(new ProfileActivity(bundle2, null));
                er8Var.b(false);
                break;
            case 23:
                ProfileActivity profileActivity = (ProfileActivity) obj3;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj2;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) obj;
                RectF rectF = ProfileActivity.s7;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday;
                TL_account.TL_birthday tL_birthday2 = userFull.birthday;
                userFull.flags2 |= 32;
                userFull.birthday = tL_birthday;
                profileActivity.getMessagesController().j2();
                profileActivity.getConnectionsManager().sendRequest(updatebirthday, new iw8(profileActivity, userFull, tL_birthday2, (byte) 4), 1024);
                break;
            case 24:
                ProfileActivity profileActivity2 = (ProfileActivity) obj3;
                RectF rectF2 = ProfileActivity.s7;
                profileActivity2.getClass();
                ((de) obj2).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    xlb D = xlb.D(profileActivity2.getParentActivity(), profileActivity2.getCurrentAccount());
                    long a = profileActivity2.a();
                    D.O = a;
                    nlb nlbVar = D.d1;
                    if (nlbVar != null) {
                        nlbVar.setDialogId(a);
                    }
                    D.R(null);
                    break;
                }
                break;
            case 25:
                q19 q19Var = (q19) obj3;
                String str6 = (String) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                TLRPC.Document j2 = naa.j(tL_messages_stickerSet2, str6);
                if (j2 == null) {
                    StringBuilder p = dt8.p("couldn't find ", str6, " sticker in EmojiAnimations");
                    String[] strArr = t19.s;
                    cg4.d(p.toString());
                    break;
                } else {
                    s19 s19Var = new s19(null);
                    q19Var.c = s19Var;
                    q19Var.e.add(s19Var);
                    int f2 = vy3.f();
                    q19Var.c.M(0);
                    s19 s19Var2 = q19Var.c;
                    String str7 = f2 + "_" + f2 + "_precache";
                    hl8 hl8Var = new hl8(q19Var, (byte) 26);
                    s19Var2.getClass();
                    s19Var2.h1 = new r19(new Runnable[]{hl8Var});
                    s19Var2.d0(tt5.b(j2), str7, null, null, tL_messages_stickerSet2, 0);
                    q19Var.c.I();
                    q19Var.g[1] = true;
                    q19Var.a();
                    break;
                }
            case 26:
                mpa mpaVar = (mpa) obj3;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj2;
                String str8 = (String) obj;
                u6b u6bVar = mpaVar.e;
                int i7 = tL_starGiftCollection.collection_id;
                u6bVar.getClass();
                TL_stars.updateStarGiftCollection updatestargiftcollection = new TL_stars.updateStarGiftCollection();
                int i8 = u6bVar.a;
                updatestargiftcollection.peer = mj7.s1(i8).j1(u6bVar.b);
                updatestargiftcollection.collection_id = i7;
                updatestargiftcollection.flags |= 1;
                updatestargiftcollection.title = str8;
                ConnectionsManager.getInstance(i8).sendRequest(updatestargiftcollection, null);
                tL_starGiftCollection.title = str8;
                mpaVar.f(true);
                break;
            case 27:
                k99 k99Var = (k99) obj3;
                h99 h99Var = (h99) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (!h99Var.G && h99Var.e == null) {
                    k99Var.E0(h99Var, bitmap2);
                    break;
                }
                break;
            case 28:
                de deVar = (de) obj2;
                Boolean bool2 = (Boolean) obj;
                ((hm9) obj3).W1 = bool2.booleanValue();
                if (bool2.booleanValue()) {
                    deVar.r(400L);
                    break;
                } else {
                    deVar.dismiss();
                    break;
                }
            default:
                ((jn0) obj3).a((HashSet) obj2);
                break;
        }
    }
}
