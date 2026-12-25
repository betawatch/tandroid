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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_account_updateBirthday;
import org.telegram.tlgen.TLMethod_contacts_search;
import org.telegram.tlgen.TLMethod_payments_updateStarGiftCollection;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class fe5 implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fe5(c cVar, re5 re5Var, kfd kfdVar) {
        this.a = (byte) 1;
        this.b = re5Var;
        this.c = kfdVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02ce  */
    @Override // cxc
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
        byte b3 = 13;
        float f = 1.0f;
        byte b4 = 4;
        int i2 = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((c) obj3).q.put((TL_wallet.walletTransaction) obj, (cxc) obj2);
                break;
            case 1:
                re5 re5Var = (re5) obj3;
                kfd kfdVar = (kfd) obj2;
                String str = (String) obj;
                if (str != null) {
                    re5Var.close();
                    c.o("prepare disable backup, failed to save secret phrase to local storage: ".concat(str));
                    kfdVar.a(null, str);
                    break;
                } else {
                    c.V("prepare disable backup: done!");
                    kfdVar.a(re5Var, null);
                    break;
                }
            case 2:
                c cVar = (c) obj3;
                mfd mfdVar = (mfd) obj2;
                String str2 = (String) obj;
                if (str2 != null) {
                    c.o("disableBackupWithoutUpdatingPhrase: ".concat(str2));
                    mfdVar.a(str2);
                    break;
                } else {
                    c.V("sending disableBackup to server");
                    eh8.a(cVar.a, new vb((byte) 6), null, null, null, new or0(cVar, mfdVar, b2), true, true, new ba4((w85) null, (xd5) null));
                    break;
                }
            case 3:
                hf5 hf5Var = (hf5) obj3;
                hf5Var.l = false;
                v28.f(hf5Var.a).k(v28.k4, new Object[0]);
                ((ygd) obj2).a((String) obj);
                break;
            case 4:
                ((ue5) obj3).close();
                ((fe5) obj2).a((String) obj);
                break;
            case 5:
                cn.g3(new on4((wg5) obj3, (jq3) obj2, (String) obj, b3));
                break;
            case 6:
                ((bh5) obj3).h = false;
                ((hg5) obj2).a(null, (String) obj);
                break;
            case 7:
                ((ue5) obj3).close();
                ((se) obj2).a((String) obj);
                break;
            case 8:
                ((ue5) obj3).close();
                ((se) obj2).a((String) obj);
                break;
            case 9:
                hl5 hl5Var = (hl5) obj3;
                ((wb) obj2).setVisibility(0);
                hl5Var.c = (Bitmap) obj;
                Paint paint = new Paint(1);
                hl5Var.d = paint;
                Bitmap bitmap = hl5Var.c;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                hl5Var.e = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                cn.i(colorMatrix, d7c.I.o() ? 0.05f : 0.25f);
                cn.h(colorMatrix, d7c.I.o() ? -0.02f : -0.04f);
                hl5Var.d.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            case 10:
                ij6 ij6Var = (ij6) obj3;
                TLRPC.User[] userArr = (TLRPC.User[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ij6Var.c();
                if (user != null) {
                    long j = userArr[0].id;
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    ij6Var.v(new hj6(bundle, user, userArr, j), false);
                    break;
                }
                break;
            case 11:
                ju8 ju8Var = (ju8) obj3;
                in6 in6Var = (in6) obj2;
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                if (ju8Var != null) {
                    ju8Var.a();
                }
                if (in6Var != null) {
                    in6Var.c(surfaceTexture);
                    break;
                } else if (surfaceTexture != null) {
                    surfaceTexture.release();
                    break;
                }
                break;
            case 12:
                wv7 wv7Var = (wv7) obj3;
                String str3 = (String) obj2;
                List<TLRPC.User> list = (List) obj;
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = wv7Var.Z1;
                arrayList2.clear();
                if (list != null) {
                    for (TLRPC.User user2 : list) {
                        if (user2 != null && !hashSet.contains(Long.valueOf(user2.id)) && wv7Var.U0(user2)) {
                            arrayList2.add(user2);
                            hashSet.add(Long.valueOf(user2.id));
                        }
                    }
                }
                Boolean bool = wv7Var.l2;
                if (bool == null || !bool.booleanValue()) {
                    wv7Var.X0(true, true);
                    break;
                } else {
                    fe5 fe5Var = new fe5(wv7Var, hashSet, b3);
                    cq7 w1 = cq7.w1(yuc.w0);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(yuc.w0);
                    if (str3 == null || str3.isEmpty()) {
                        cn.g3(new h00(fe5Var, (byte) 21));
                    } else {
                        TLMethod_contacts_search tLMethod_contacts_search = new TLMethod_contacts_search();
                        tLMethod_contacts_search.q = str3;
                        tLMethod_contacts_search.limit = 50;
                        i2 = connectionsManager.sendRequest(tLMethod_contacts_search, new ln(w1, fe5Var, b2));
                    }
                    wv7Var.g2 = i2;
                    break;
                }
                break;
            case 13:
                wv7 wv7Var2 = (wv7) obj3;
                HashSet hashSet2 = (HashSet) obj2;
                List<TLRPC.User> list2 = (List) obj;
                if (list2 != null) {
                    for (TLRPC.User user3 : list2) {
                        if (user3 != null && !hashSet2.contains(Long.valueOf(user3.id)) && wv7Var2.U0(user3)) {
                            wv7Var2.Z1.add(user3);
                            hashSet2.add(Long.valueOf(user3.id));
                        }
                    }
                }
                wv7Var2.X0(true, true);
                break;
            case 14:
                hz7 hz7Var = (hz7) obj3;
                String str4 = (String) obj2;
                TLRPC.User user4 = (TLRPC.User) obj;
                if (user4 == null) {
                    hz7Var.J1.setImageDrawable(null);
                    hz7Var.s1.setText(cn.I2(cn.R2(uo6.M0(2131747912, null), -1, 0, new wq7(hz7Var, str4, (byte) 17), null), true, cn.M(2.6666667f), cn.M(1.0f)));
                } else {
                    Drawable mutate = hz7Var.getContext().getResources().getDrawable(R.drawable.msg_text_check).mutate();
                    f8c.x(hz7Var.J1, mutate, d7c.p6, hz7Var.K0, PorterDuff.Mode.SRC_IN);
                    hz7Var.J1.setImageDrawable(mutate);
                    boolean z2 = user4.contact;
                    tj6 tj6Var = hz7Var.s1;
                    if (z2) {
                        tj6Var.setText(cn.I2(cn.R2(uo6.M0(2131747913, null), -1, 0, new wq7(hz7Var, user4, (byte) 18), null), true, cn.M(2.6666667f), cn.M(1.0f)));
                    } else {
                        tj6Var.setText(uo6.M0(2131747911, null));
                    }
                }
                hz7Var.E0(false);
                break;
            case 15:
                o08 o08Var = (o08) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((wq7) obj2).run();
                if (tL_error != null && "HIDDEN_CHANNELS_LIMIT".equals(tL_error.text) && !o08Var.h) {
                    yw2.v(null, 2131747871, b61.b0(o08Var), R.raw.error, 36);
                    break;
                }
                break;
            case 16:
                ArrayList arrayList3 = (ArrayList) obj3;
                yg0[] yg0VarArr = (yg0[]) obj2;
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
                            yg0VarArr[i3].k(tz5.b(document), "40_40", tz5.c(mk4.y(document.thumbs, 40, false, null, false), document), "40_40", s24.f(str5), null);
                        }
                    }
                    break;
                }
                break;
            case 17:
                ((String[]) obj3)[0] = (String) obj;
                ((d68) obj2).run();
                break;
            case 18:
                b98.x((TL_stars.TL_starGiftUnique) obj3, uo6.a0(null, null, ((Boolean) obj).booleanValue() ? 2131749371 : 2131749484, (String) obj2), null);
                break;
            case 19:
                ((o98) obj3).n0((View) obj2, (String) obj);
                break;
            case 20:
                ytb ytbVar = (ytb) obj3;
                tub tubVar = (tub) obj2;
                int max = Math.max(0, Math.max(((Integer) obj).intValue() - tubVar.getBottomPadding2(), ytbVar.d2 - tubVar.getPaddingUnderContainer()));
                ytbVar.K();
                if (max > 0) {
                    hb4 hb4Var = ytbVar.n0;
                    if ((hb4Var instanceof w4c) && ((w4c) hb4Var).getEditText().isFocused()) {
                        z = true;
                        animatorSet = ytbVar.t1;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        ytbVar.t1 = new AnimatorSet();
                        arrayList = new ArrayList();
                        ad8 ad8Var = ytbVar.H0;
                        Property property = View.TRANSLATION_Y;
                        arrayList.add(ObjectAnimator.ofFloat(ad8Var, (Property<ad8, Float>) property, max <= 0 ? Math.min(0.0f, ((-max) / 2.0f) - cn.M(8.0f)) : 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(ytbVar.x0, (Property<gc8, Float>) property, max <= 0 ? Math.min(0, cn.M(40.0f) + (-max)) : 0));
                        h7 h7Var = ytbVar.A0;
                        Property property2 = View.ALPHA;
                        arrayList.add(ObjectAnimator.ofFloat(h7Var, (Property<h7, Float>) property2, !z ? 0.0f : 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(ytbVar.f0, (Property<ab8, Float>) property2, (z || ytbVar.h1) ? 1.0f : 0.0f));
                        va8 va8Var = ytbVar.e0;
                        if (z && !ytbVar.h1) {
                            f = 0.0f;
                        }
                        arrayList.add(ObjectAnimator.ofFloat(va8Var, (Property<va8, Float>) property2, f));
                        ytbVar.N0();
                        ytbVar.t1.playTogether(arrayList);
                        AnimatorSet animatorSet2 = ytbVar.t1;
                        if (z) {
                            animatorSet2.setDuration(350L);
                            ytbVar.t1.setInterpolator(k93.h);
                        } else {
                            animatorSet2.setDuration(250L);
                            ytbVar.t1.setInterpolator(kb.w);
                        }
                        ytbVar.t1.start();
                        for (i = 0; i < arrayList.size(); i++) {
                            ((Animator) arrayList.get(i)).setDuration(z ? 350L : 250L);
                            ((Animator) arrayList.get(i)).setInterpolator(z ? k93.h : kb.w);
                            ((Animator) arrayList.get(i)).start();
                        }
                        if (!z) {
                            ytbVar.J0(false);
                        }
                        if (ytbVar.N1 != z) {
                            ytbVar.W();
                        }
                        ytbVar.N1 = z;
                        break;
                    }
                }
                z = false;
                animatorSet = ytbVar.t1;
                if (animatorSet != null) {
                }
                ytbVar.t1 = new AnimatorSet();
                arrayList = new ArrayList();
                ad8 ad8Var2 = ytbVar.H0;
                Property property3 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(ad8Var2, (Property<ad8, Float>) property3, max <= 0 ? Math.min(0.0f, ((-max) / 2.0f) - cn.M(8.0f)) : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(ytbVar.x0, (Property<gc8, Float>) property3, max <= 0 ? Math.min(0, cn.M(40.0f) + (-max)) : 0));
                h7 h7Var2 = ytbVar.A0;
                Property property22 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(h7Var2, (Property<h7, Float>) property22, !z ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(ytbVar.f0, (Property<ab8, Float>) property22, (z || ytbVar.h1) ? 1.0f : 0.0f));
                va8 va8Var2 = ytbVar.e0;
                if (z) {
                    f = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(va8Var2, (Property<va8, Float>) property22, f));
                ytbVar.N0();
                ytbVar.t1.playTogether(arrayList);
                AnimatorSet animatorSet22 = ytbVar.t1;
                if (z) {
                }
                ytbVar.t1.start();
                while (i < arrayList.size()) {
                }
                if (!z) {
                }
                if (ytbVar.N1 != z) {
                }
                ytbVar.N1 = z;
                break;
            case 21:
                xc8 xc8Var = (xc8) obj3;
                nc8 nc8Var = (nc8) obj2;
                kjd kjdVar = (kjd) obj;
                if (kjdVar != null) {
                    nc8Var.dismiss();
                    xc8Var.s0(false);
                    xc8Var.U(xc8Var.g0(kjdVar));
                    break;
                }
                break;
            case 22:
                xc8 xc8Var2 = (xc8) obj3;
                wj6 wj6Var = (wj6) obj2;
                kj6 kj6Var = (kj6) obj;
                if (wj6Var != null) {
                    int i6 = xc8Var2.l1;
                    wj6Var.z0 = kj6Var;
                    wj6Var.v0.b(i6, kj6Var, false);
                    wj6Var.m();
                    xc8Var2.U(wj6Var);
                    break;
                } else {
                    xc8Var2.U(xc8Var2.Z(kj6Var));
                    break;
                }
            case 23:
                jm8 jm8Var = (jm8) obj3;
                yj1 yj1Var = (yj1) obj;
                jm8Var.n3 = yj1Var;
                ph6.j1(new lx0(jm8Var, (byte) 9), (TL_stories.TL_premium_boostsStatus) obj2, yj1Var, jm8Var.f1, true);
                nvb nvbVar = jm8Var.n0;
                if (nvbVar != null) {
                    nvbVar.n1 = false;
                    nvbVar.U();
                    break;
                }
                break;
            case 24:
                ky8 ky8Var = (ky8) obj3;
                e eVar = (e) obj2;
                Long l = (Long) obj;
                Bundle bundle2 = new Bundle();
                if (l.longValue() >= 0) {
                    bundle2.putLong("user_id", l.longValue());
                } else {
                    bundle2.putLong("chat_id", -l.longValue());
                }
                eVar.presentFragment(new ProfileActivity(bundle2, null));
                ky8Var.b(false);
                break;
            case 25:
                ProfileActivity profileActivity = (ProfileActivity) obj3;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj2;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) obj;
                RectF rectF = ProfileActivity.o7;
                TLMethod_account_updateBirthday tLMethod_account_updateBirthday = new TLMethod_account_updateBirthday();
                tLMethod_account_updateBirthday.birthday = tL_birthday;
                TL_account.TL_birthday tL_birthday2 = userFull.birthday;
                userFull.flags2 |= 32;
                userFull.birthday = tL_birthday;
                profileActivity.getMessagesController().n2();
                profileActivity.getConnectionsManager().sendRequest(tLMethod_account_updateBirthday, new q39(profileActivity, userFull, tL_birthday2, b4), 1024);
                break;
            case 26:
                ProfileActivity profileActivity2 = (ProfileActivity) obj3;
                RectF rectF2 = ProfileActivity.o7;
                profileActivity2.getClass();
                ((ef) obj2).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    uub D = uub.D(profileActivity2.getParentActivity(), profileActivity2.getCurrentAccount());
                    long a = profileActivity2.a();
                    D.R = a;
                    kub kubVar = D.g1;
                    if (kubVar != null) {
                        kubVar.setDialogId(a);
                    }
                    D.R(null);
                    break;
                }
                break;
            case 27:
                w89 w89Var = (w89) obj3;
                String str6 = (String) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                TLRPC.Document i7 = xia.i(tL_messages_stickerSet2, str6);
                if (i7 == null) {
                    StringBuilder p = k09.p("couldn't find ", str6, " sticker in EmojiAnimations");
                    String[] strArr = z89.s;
                    rk4.d(p.toString());
                    break;
                } else {
                    y89 y89Var = new y89(null);
                    w89Var.c = y89Var;
                    w89Var.e.add(y89Var);
                    int f2 = w24.f();
                    w89Var.c.L(0);
                    y89 y89Var2 = w89Var.c;
                    String str7 = f2 + "_" + f2 + "_precache";
                    s69 s69Var = new s69(w89Var, b4);
                    y89Var2.getClass();
                    y89Var2.k1 = new x89(new Runnable[]{s69Var});
                    y89Var2.c0(tz5.b(i7), str7, null, null, tL_messages_stickerSet2, 0);
                    w89Var.c.H();
                    w89Var.g[1] = true;
                    w89Var.a();
                    break;
                }
            case 28:
                dya dyaVar = (dya) obj3;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj2;
                String str8 = (String) obj;
                pfb pfbVar = dyaVar.e;
                int i8 = tL_starGiftCollection.collection_id;
                pfbVar.getClass();
                TLMethod_payments_updateStarGiftCollection tLMethod_payments_updateStarGiftCollection = new TLMethod_payments_updateStarGiftCollection();
                int i9 = pfbVar.a;
                tLMethod_payments_updateStarGiftCollection.peer = cq7.w1(i9).n1(pfbVar.b);
                tLMethod_payments_updateStarGiftCollection.collection_id = i8;
                tLMethod_payments_updateStarGiftCollection.title = str8;
                ConnectionsManager.getInstance(i9).sendRequest(tLMethod_payments_updateStarGiftCollection, null);
                tL_starGiftCollection.title = str8;
                dyaVar.f(true);
                break;
            default:
                bh9 bh9Var = (bh9) obj3;
                yg9 yg9Var = (yg9) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (!yg9Var.G && yg9Var.e == null) {
                    bh9Var.E0(yg9Var, bitmap2);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ fe5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
