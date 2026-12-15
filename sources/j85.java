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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j85 implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ j85(Object obj, Object obj2, byte b) {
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
    @Override // qmc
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
                k3d k3dVar = (k3d) obj2;
                String str = (String) obj;
                if (str != null) {
                    c.m("disableBackupWithoutUpdatingPhrase: ".concat(str));
                    k3dVar.a(str);
                    break;
                } else {
                    c.S("sending disableBackup to server");
                    v98.a(cVar.a, new vb(b3), null, null, null, new zp0(cVar, k3dVar, b2), true, true, new a64((il4) null, (z75) null));
                    break;
                }
            case 1:
                j95 j95Var = (j95) obj3;
                j95Var.k = false;
                ov7.f(j95Var.a).k(ov7.g4, new Object[0]);
                ((x4d) obj2).a((String) obj);
                break;
            case 2:
                ((w85) obj3).close();
                ((j85) obj2).a((String) obj);
                break;
            case 3:
                bm.f3(new mj4(obj3, obj2, obj, (byte) 11));
                break;
            case 4:
                ((cb5) obj3).h = false;
                ((ia5) obj2).a(null, (String) obj);
                break;
            case 5:
                ((w85) obj3).close();
                ((rd) obj2).a((String) obj);
                break;
            case 6:
                ((w85) obj3).close();
                ((rd) obj2).a((String) obj);
                break;
            case 7:
                ff5 ff5Var = (ff5) obj3;
                ((wb) obj2).setVisibility(0);
                ff5Var.c = (Bitmap) obj;
                Paint paint = new Paint(1);
                ff5Var.d = paint;
                Bitmap bitmap = ff5Var.c;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                ff5Var.e = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                bm.i(colorMatrix, vxb.I.o() ? 0.05f : 0.25f);
                bm.h(colorMatrix, vxb.I.o() ? -0.02f : -0.04f);
                ff5Var.d.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            case 8:
                LaunchActivity launchActivity = (LaunchActivity) obj3;
                em9 em9Var = (em9) obj;
                String str2 = LaunchActivity.D1;
                launchActivity.s1 = null;
                em9Var.a0((Uri) obj2);
                launchActivity.t0(em9Var);
                break;
            case 9:
                sc6 sc6Var = (sc6) obj3;
                TLRPC.User[] userArr = (TLRPC.User[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                sc6Var.c();
                if (user != null) {
                    long j = userArr[0].id;
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    sc6Var.v(new rc6(bundle, user, userArr, j), false);
                    break;
                }
                break;
            case 10:
                bn8 bn8Var = (bn8) obj3;
                tg6 tg6Var = (tg6) obj2;
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                if (bn8Var != null) {
                    bn8Var.a();
                }
                if (tg6Var != null) {
                    tg6Var.c(surfaceTexture);
                    break;
                } else if (surfaceTexture != null) {
                    surfaceTexture.release();
                    break;
                }
                break;
            case 11:
                yo7 yo7Var = (yo7) obj3;
                String str3 = (String) obj2;
                List<TLRPC.User> list = (List) obj;
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = yo7Var.W1;
                arrayList2.clear();
                if (list != null) {
                    for (TLRPC.User user2 : list) {
                        if (user2 != null && !hashSet.contains(Long.valueOf(user2.id)) && yo7Var.T0(user2)) {
                            arrayList2.add(user2);
                            hashSet.add(Long.valueOf(user2.id));
                        }
                    }
                }
                Boolean bool = yo7Var.i2;
                if (bool == null || !bool.booleanValue()) {
                    yo7Var.W0(true, true);
                    break;
                } else {
                    j85 j85Var = new j85(yo7Var, hashSet, (byte) 12);
                    ij7 s1 = ij7.s1(wkc.t0);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(wkc.t0);
                    if (str3 == null || str3.isEmpty()) {
                        bm.f3(new uz(j85Var, (byte) 20));
                    } else {
                        TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                        tL_contacts_search.q = str3;
                        tL_contacts_search.limit = 50;
                        i2 = connectionsManager.sendRequest(tL_contacts_search, new km(s1, j85Var, b2));
                    }
                    yo7Var.d2 = i2;
                    break;
                }
                break;
            case 12:
                yo7 yo7Var2 = (yo7) obj3;
                HashSet hashSet2 = (HashSet) obj2;
                List<TLRPC.User> list2 = (List) obj;
                if (list2 != null) {
                    for (TLRPC.User user3 : list2) {
                        if (user3 != null && !hashSet2.contains(Long.valueOf(user3.id)) && yo7Var2.T0(user3)) {
                            yo7Var2.W1.add(user3);
                            hashSet2.add(Long.valueOf(user3.id));
                        }
                    }
                }
                yo7Var2.W0(true, true);
                break;
            case 13:
                bs7 bs7Var = (bs7) obj3;
                String str4 = (String) obj2;
                TLRPC.User user4 = (TLRPC.User) obj;
                if (user4 == null) {
                    bs7Var.G1.setImageDrawable(null);
                    bs7Var.p1.setText(bm.H2(bm.Q2(fi6.M0(2131747989, null), -1, 0, new cl7(bs7Var, str4, (byte) 5), null), true, bm.M(2.6666667f), bm.M(1.0f)));
                } else {
                    Drawable mutate = bs7Var.getContext().getResources().getDrawable(R.drawable.msg_text_check).mutate();
                    xyb.x(bs7Var.G1, mutate, vxb.p6, bs7Var.H0, PorterDuff.Mode.SRC_IN);
                    bs7Var.G1.setImageDrawable(mutate);
                    boolean z2 = user4.contact;
                    dd6 dd6Var = bs7Var.p1;
                    if (z2) {
                        dd6Var.setText(bm.H2(bm.Q2(fi6.M0(2131747990, null), -1, 0, new cl7(bs7Var, user4, b3), null), true, bm.M(2.6666667f), bm.M(1.0f)));
                    } else {
                        dd6Var.setText(fi6.M0(2131747988, null));
                    }
                }
                bs7Var.D0(false);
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
                            mf0VarArr[i3].k(qt5.b(document), "40_40", qt5.c(uf4.x(document.thumbs, 40, false, null, false), document), "40_40", oy3.f(str5), null);
                        }
                    }
                    break;
                }
                break;
            case 15:
                ((String[]) obj3)[0] = (String) obj;
                ((vy7) obj2).run();
                break;
            case 16:
                s18.x((TL_stars.TL_starGiftUnique) obj3, fi6.a0(null, null, ((Boolean) obj).booleanValue() ? 2131749438 : 2131749551, (String) obj2), null);
                break;
            case 17:
                ((e28) obj3).h0((View) obj2, (String) obj);
                break;
            case 18:
                rkb rkbVar = (rkb) obj3;
                mlb mlbVar = (mlb) obj2;
                int max = Math.max(0, Math.max(((Integer) obj).intValue() - mlbVar.getBottomPadding2(), rkbVar.Y1 - mlbVar.getPaddingUnderContainer()));
                rkbVar.K();
                if (max > 0) {
                    e74 e74Var = rkbVar.k0;
                    if ((e74Var instanceof pvb) && ((pvb) e74Var).getEditText().isFocused()) {
                        z = true;
                        animatorSet = rkbVar.o1;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        rkbVar.o1 = new AnimatorSet();
                        arrayList = new ArrayList();
                        r58 r58Var = rkbVar.E0;
                        Property property = View.TRANSLATION_Y;
                        arrayList.add(ObjectAnimator.ofFloat(r58Var, (Property<r58, Float>) property, max <= 0 ? Math.min(0.0f, ((-max) / 2.0f) - bm.M(8.0f)) : 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(rkbVar.u0, (Property<k58, Float>) property, max <= 0 ? Math.min(0, bm.M(40.0f) + (-max)) : 0));
                        h7 h7Var = rkbVar.x0;
                        Property property2 = View.ALPHA;
                        arrayList.add(ObjectAnimator.ofFloat(h7Var, (Property<h7, Float>) property2, !z ? 0.0f : 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(rkbVar.c0, (Property<q38, Float>) property2, (z || rkbVar.c1) ? 1.0f : 0.0f));
                        l38 l38Var = rkbVar.b0;
                        if (z && !rkbVar.c1) {
                            f = 0.0f;
                        }
                        arrayList.add(ObjectAnimator.ofFloat(l38Var, (Property<l38, Float>) property2, f));
                        rkbVar.N0();
                        rkbVar.o1.playTogether(arrayList);
                        AnimatorSet animatorSet2 = rkbVar.o1;
                        if (z) {
                            animatorSet2.setDuration(350L);
                            rkbVar.o1.setInterpolator(f73.h);
                        } else {
                            animatorSet2.setDuration(250L);
                            rkbVar.o1.setInterpolator(kb.w);
                        }
                        rkbVar.o1.start();
                        for (i = 0; i < arrayList.size(); i++) {
                            ((Animator) arrayList.get(i)).setDuration(z ? 350L : 250L);
                            ((Animator) arrayList.get(i)).setInterpolator(z ? f73.h : kb.w);
                            ((Animator) arrayList.get(i)).start();
                        }
                        if (!z) {
                            rkbVar.J0(false);
                        }
                        if (rkbVar.I1 != z) {
                            rkbVar.W();
                        }
                        rkbVar.I1 = z;
                        break;
                    }
                }
                z = false;
                animatorSet = rkbVar.o1;
                if (animatorSet != null) {
                }
                rkbVar.o1 = new AnimatorSet();
                arrayList = new ArrayList();
                r58 r58Var2 = rkbVar.E0;
                Property property3 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(r58Var2, (Property<r58, Float>) property3, max <= 0 ? Math.min(0.0f, ((-max) / 2.0f) - bm.M(8.0f)) : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(rkbVar.u0, (Property<k58, Float>) property3, max <= 0 ? Math.min(0, bm.M(40.0f) + (-max)) : 0));
                h7 h7Var2 = rkbVar.x0;
                Property property22 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(h7Var2, (Property<h7, Float>) property22, !z ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(rkbVar.c0, (Property<q38, Float>) property22, (z || rkbVar.c1) ? 1.0f : 0.0f));
                l38 l38Var2 = rkbVar.b0;
                if (z) {
                    f = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(l38Var2, (Property<l38, Float>) property22, f));
                rkbVar.N0();
                rkbVar.o1.playTogether(arrayList);
                AnimatorSet animatorSet22 = rkbVar.o1;
                if (z) {
                }
                rkbVar.o1.start();
                while (i < arrayList.size()) {
                }
                if (!z) {
                }
                if (rkbVar.I1 != z) {
                }
                rkbVar.I1 = z;
                break;
            case 19:
                o58 o58Var = (o58) obj3;
                d58 d58Var = (d58) obj2;
                k7d k7dVar = (k7d) obj;
                if (k7dVar != null) {
                    d58Var.dismiss();
                    o58Var.s0(false);
                    o58Var.U(o58Var.g0(k7dVar));
                    break;
                }
                break;
            case 20:
                o58 o58Var2 = (o58) obj3;
                gd6 gd6Var = (gd6) obj2;
                uc6 uc6Var = (uc6) obj;
                if (gd6Var != null) {
                    int i6 = o58Var2.g1;
                    gd6Var.w0 = uc6Var;
                    gd6Var.s0.b(i6, uc6Var, false);
                    gd6Var.m();
                    o58Var2.U(gd6Var);
                    break;
                } else {
                    o58Var2.U(o58Var2.Z(uc6Var));
                    break;
                }
            case 21:
                bf8 bf8Var = (bf8) obj3;
                ii1 ii1Var = (ii1) obj;
                bf8Var.k3 = ii1Var;
                za6.i1(new zv0(bf8Var, (byte) 9), (TL_stories.TL_premium_boostsStatus) obj2, ii1Var, bf8Var.c1, true);
                gmb gmbVar = bf8Var.k0;
                if (gmbVar != null) {
                    gmbVar.k1 = false;
                    gmbVar.U();
                    break;
                }
                break;
            case 22:
                ar8 ar8Var = (ar8) obj3;
                e eVar = (e) obj2;
                Long l = (Long) obj;
                Bundle bundle2 = new Bundle();
                if (l.longValue() >= 0) {
                    bundle2.putLong("user_id", l.longValue());
                } else {
                    bundle2.putLong("chat_id", -l.longValue());
                }
                eVar.presentFragment(new ProfileActivity(bundle2, null));
                ar8Var.b(false);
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
                profileActivity.getConnectionsManager().sendRequest(updatebirthday, new ew8(profileActivity, userFull, tL_birthday2, (byte) 4), 1024);
                break;
            case 24:
                ProfileActivity profileActivity2 = (ProfileActivity) obj3;
                RectF rectF2 = ProfileActivity.s7;
                profileActivity2.getClass();
                ((de) obj2).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    nlb D = nlb.D(profileActivity2.getParentActivity(), profileActivity2.getCurrentAccount());
                    long a = profileActivity2.a();
                    D.O = a;
                    dlb dlbVar = D.d1;
                    if (dlbVar != null) {
                        dlbVar.setDialogId(a);
                    }
                    D.R(null);
                    break;
                }
                break;
            case 25:
                m19 m19Var = (m19) obj3;
                String str6 = (String) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                TLRPC.Document j2 = jaa.j(tL_messages_stickerSet2, str6);
                if (j2 == null) {
                    StringBuilder p = zs8.p("couldn't find ", str6, " sticker in EmojiAnimations");
                    String[] strArr = p19.s;
                    zf4.d(p.toString());
                    break;
                } else {
                    o19 o19Var = new o19(null);
                    m19Var.c = o19Var;
                    m19Var.e.add(o19Var);
                    int f2 = sy3.f();
                    m19Var.c.M(0);
                    o19 o19Var2 = m19Var.c;
                    String str7 = f2 + "_" + f2 + "_precache";
                    dl8 dl8Var = new dl8(m19Var, (byte) 26);
                    o19Var2.getClass();
                    o19Var2.h1 = new n19(new Runnable[]{dl8Var});
                    o19Var2.d0(qt5.b(j2), str7, null, null, tL_messages_stickerSet2, 0);
                    m19Var.c.I();
                    m19Var.g[1] = true;
                    m19Var.a();
                    break;
                }
            case 26:
                ipa ipaVar = (ipa) obj3;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj2;
                String str8 = (String) obj;
                q6b q6bVar = ipaVar.e;
                int i7 = tL_starGiftCollection.collection_id;
                q6bVar.getClass();
                TL_stars.updateStarGiftCollection updatestargiftcollection = new TL_stars.updateStarGiftCollection();
                int i8 = q6bVar.a;
                updatestargiftcollection.peer = ij7.s1(i8).j1(q6bVar.b);
                updatestargiftcollection.collection_id = i7;
                updatestargiftcollection.flags |= 1;
                updatestargiftcollection.title = str8;
                ConnectionsManager.getInstance(i8).sendRequest(updatestargiftcollection, null);
                tL_starGiftCollection.title = str8;
                ipaVar.f(true);
                break;
            case 27:
                g99 g99Var = (g99) obj3;
                d99 d99Var = (d99) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (!d99Var.G && d99Var.e == null) {
                    g99Var.E0(d99Var, bitmap2);
                    break;
                }
                break;
            case 28:
                de deVar = (de) obj2;
                Boolean bool2 = (Boolean) obj;
                ((dm9) obj3).W1 = bool2.booleanValue();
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
