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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o85 implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ o85(Object obj, Object obj2, byte b) {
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
    @Override // cnc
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
                y3d y3dVar = (y3d) obj2;
                String str = (String) obj;
                if (str != null) {
                    c.m("disableBackupWithoutUpdatingPhrase: ".concat(str));
                    y3dVar.a(str);
                    break;
                } else {
                    c.S("sending disableBackup to server");
                    ba8.a(cVar.a, new vb(b3), null, null, null, new zp0(cVar, y3dVar, b2), true, true, new d64((ll4) null, (e85) null));
                    break;
                }
            case 1:
                o95 o95Var = (o95) obj3;
                o95Var.k = false;
                uv7.f(o95Var.a).k(uv7.g4, new Object[0]);
                ((l5d) obj2).a((String) obj);
                break;
            case 2:
                ((b95) obj3).close();
                ((o85) obj2).a((String) obj);
                break;
            case 3:
                bm.f3(new pj4(obj3, obj2, obj, (byte) 11));
                break;
            case 4:
                ((ib5) obj3).h = false;
                ((na5) obj2).a(null, (String) obj);
                break;
            case 5:
                ((b95) obj3).close();
                ((rd) obj2).a((String) obj);
                break;
            case 6:
                ((b95) obj3).close();
                ((rd) obj2).a((String) obj);
                break;
            case 7:
                kf5 kf5Var = (kf5) obj3;
                ((wb) obj2).setVisibility(0);
                kf5Var.c = (Bitmap) obj;
                Paint paint = new Paint(1);
                kf5Var.d = paint;
                Bitmap bitmap = kf5Var.c;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                kf5Var.e = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                bm.i(colorMatrix, gyb.I.o() ? 0.05f : 0.25f);
                bm.h(colorMatrix, gyb.I.o() ? -0.02f : -0.04f);
                kf5Var.d.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            case 8:
                LaunchActivity launchActivity = (LaunchActivity) obj3;
                km9 km9Var = (km9) obj;
                String str2 = LaunchActivity.D1;
                launchActivity.s1 = null;
                km9Var.a0((Uri) obj2);
                launchActivity.t0(km9Var);
                break;
            case 9:
                xc6 xc6Var = (xc6) obj3;
                TLRPC.User[] userArr = (TLRPC.User[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                xc6Var.c();
                if (user != null) {
                    long j = userArr[0].id;
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    xc6Var.v(new wc6(bundle, user, userArr, j), false);
                    break;
                }
                break;
            case 10:
                hn8 hn8Var = (hn8) obj3;
                yg6 yg6Var = (yg6) obj2;
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                if (hn8Var != null) {
                    hn8Var.a();
                }
                if (yg6Var != null) {
                    yg6Var.c(surfaceTexture);
                    break;
                } else if (surfaceTexture != null) {
                    surfaceTexture.release();
                    break;
                }
                break;
            case 11:
                ep7 ep7Var = (ep7) obj3;
                String str3 = (String) obj2;
                List<TLRPC.User> list = (List) obj;
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = ep7Var.W1;
                arrayList2.clear();
                if (list != null) {
                    for (TLRPC.User user2 : list) {
                        if (user2 != null && !hashSet.contains(Long.valueOf(user2.id)) && ep7Var.T0(user2)) {
                            arrayList2.add(user2);
                            hashSet.add(Long.valueOf(user2.id));
                        }
                    }
                }
                Boolean bool = ep7Var.i2;
                if (bool == null || !bool.booleanValue()) {
                    ep7Var.W0(true, true);
                    break;
                } else {
                    o85 o85Var = new o85(ep7Var, hashSet, (byte) 12);
                    oj7 s1 = oj7.s1(ilc.t0);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(ilc.t0);
                    if (str3 == null || str3.isEmpty()) {
                        bm.f3(new uz(o85Var, (byte) 20));
                    } else {
                        TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                        tL_contacts_search.q = str3;
                        tL_contacts_search.limit = 50;
                        i2 = connectionsManager.sendRequest(tL_contacts_search, new km(s1, o85Var, b2));
                    }
                    ep7Var.d2 = i2;
                    break;
                }
                break;
            case 12:
                ep7 ep7Var2 = (ep7) obj3;
                HashSet hashSet2 = (HashSet) obj2;
                List<TLRPC.User> list2 = (List) obj;
                if (list2 != null) {
                    for (TLRPC.User user3 : list2) {
                        if (user3 != null && !hashSet2.contains(Long.valueOf(user3.id)) && ep7Var2.T0(user3)) {
                            ep7Var2.W1.add(user3);
                            hashSet2.add(Long.valueOf(user3.id));
                        }
                    }
                }
                ep7Var2.W0(true, true);
                break;
            case 13:
                hs7 hs7Var = (hs7) obj3;
                String str4 = (String) obj2;
                TLRPC.User user4 = (TLRPC.User) obj;
                if (user4 == null) {
                    hs7Var.G1.setImageDrawable(null);
                    hs7Var.p1.setText(bm.H2(bm.Q2(ki6.M0(2131747989, null), -1, 0, new il7(hs7Var, str4, b3), null), true, bm.M(2.6666667f), bm.M(1.0f)));
                } else {
                    Drawable mutate = hs7Var.getContext().getResources().getDrawable(R.drawable.msg_text_check).mutate();
                    izb.x(hs7Var.G1, mutate, gyb.p6, hs7Var.H0, PorterDuff.Mode.SRC_IN);
                    hs7Var.G1.setImageDrawable(mutate);
                    boolean z2 = user4.contact;
                    id6 id6Var = hs7Var.p1;
                    if (z2) {
                        id6Var.setText(bm.H2(bm.Q2(ki6.M0(2131747990, null), -1, 0, new il7(hs7Var, user4, (byte) 7), null), true, bm.M(2.6666667f), bm.M(1.0f)));
                    } else {
                        id6Var.setText(ki6.M0(2131747988, null));
                    }
                }
                hs7Var.D0(false);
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
                            mf0VarArr[i3].k(vt5.b(document), "40_40", vt5.c(xf4.x(document.thumbs, 40, false, null, false), document), "40_40", ry3.f(str5), null);
                        }
                    }
                    break;
                }
                break;
            case 15:
                ((String[]) obj3)[0] = (String) obj;
                ((bz7) obj2).run();
                break;
            case 16:
                y18.x((TL_stars.TL_starGiftUnique) obj3, ki6.a0(null, null, ((Boolean) obj).booleanValue() ? 2131749438 : 2131749551, (String) obj2), null);
                break;
            case 17:
                ((m28) obj3).h0((View) obj2, (String) obj);
                break;
            case 18:
                dlb dlbVar = (dlb) obj3;
                ylb ylbVar = (ylb) obj2;
                int max = Math.max(0, Math.max(((Integer) obj).intValue() - ylbVar.getBottomPadding2(), dlbVar.Y1 - ylbVar.getPaddingUnderContainer()));
                dlbVar.K();
                if (max > 0) {
                    h74 h74Var = dlbVar.k0;
                    if ((h74Var instanceof awb) && ((awb) h74Var).getEditText().isFocused()) {
                        z = true;
                        animatorSet = dlbVar.o1;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        dlbVar.o1 = new AnimatorSet();
                        arrayList = new ArrayList();
                        x58 x58Var = dlbVar.E0;
                        Property property = View.TRANSLATION_Y;
                        arrayList.add(ObjectAnimator.ofFloat(x58Var, (Property<x58, Float>) property, max <= 0 ? Math.min(0.0f, ((-max) / 2.0f) - bm.M(8.0f)) : 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(dlbVar.u0, (Property<q58, Float>) property, max <= 0 ? Math.min(0, bm.M(40.0f) + (-max)) : 0));
                        h7 h7Var = dlbVar.x0;
                        Property property2 = View.ALPHA;
                        arrayList.add(ObjectAnimator.ofFloat(h7Var, (Property<h7, Float>) property2, !z ? 0.0f : 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(dlbVar.c0, (Property<x38, Float>) property2, (z || dlbVar.c1) ? 1.0f : 0.0f));
                        s38 s38Var = dlbVar.b0;
                        if (z && !dlbVar.c1) {
                            f = 0.0f;
                        }
                        arrayList.add(ObjectAnimator.ofFloat(s38Var, (Property<s38, Float>) property2, f));
                        dlbVar.N0();
                        dlbVar.o1.playTogether(arrayList);
                        AnimatorSet animatorSet2 = dlbVar.o1;
                        if (z) {
                            animatorSet2.setDuration(350L);
                            dlbVar.o1.setInterpolator(f73.h);
                        } else {
                            animatorSet2.setDuration(250L);
                            dlbVar.o1.setInterpolator(kb.w);
                        }
                        dlbVar.o1.start();
                        for (i = 0; i < arrayList.size(); i++) {
                            ((Animator) arrayList.get(i)).setDuration(z ? 350L : 250L);
                            ((Animator) arrayList.get(i)).setInterpolator(z ? f73.h : kb.w);
                            ((Animator) arrayList.get(i)).start();
                        }
                        if (!z) {
                            dlbVar.J0(false);
                        }
                        if (dlbVar.I1 != z) {
                            dlbVar.W();
                        }
                        dlbVar.I1 = z;
                        break;
                    }
                }
                z = false;
                animatorSet = dlbVar.o1;
                if (animatorSet != null) {
                }
                dlbVar.o1 = new AnimatorSet();
                arrayList = new ArrayList();
                x58 x58Var2 = dlbVar.E0;
                Property property3 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(x58Var2, (Property<x58, Float>) property3, max <= 0 ? Math.min(0.0f, ((-max) / 2.0f) - bm.M(8.0f)) : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(dlbVar.u0, (Property<q58, Float>) property3, max <= 0 ? Math.min(0, bm.M(40.0f) + (-max)) : 0));
                h7 h7Var2 = dlbVar.x0;
                Property property22 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(h7Var2, (Property<h7, Float>) property22, !z ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(dlbVar.c0, (Property<x38, Float>) property22, (z || dlbVar.c1) ? 1.0f : 0.0f));
                s38 s38Var2 = dlbVar.b0;
                if (z) {
                    f = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(s38Var2, (Property<s38, Float>) property22, f));
                dlbVar.N0();
                dlbVar.o1.playTogether(arrayList);
                AnimatorSet animatorSet22 = dlbVar.o1;
                if (z) {
                }
                dlbVar.o1.start();
                while (i < arrayList.size()) {
                }
                if (!z) {
                }
                if (dlbVar.I1 != z) {
                }
                dlbVar.I1 = z;
                break;
            case 19:
                u58 u58Var = (u58) obj3;
                j58 j58Var = (j58) obj2;
                y7d y7dVar = (y7d) obj;
                if (y7dVar != null) {
                    j58Var.dismiss();
                    u58Var.s0(false);
                    u58Var.U(u58Var.g0(y7dVar));
                    break;
                }
                break;
            case 20:
                u58 u58Var2 = (u58) obj3;
                ld6 ld6Var = (ld6) obj2;
                zc6 zc6Var = (zc6) obj;
                if (ld6Var != null) {
                    int i6 = u58Var2.g1;
                    ld6Var.w0 = zc6Var;
                    ld6Var.s0.b(i6, zc6Var, false);
                    ld6Var.m();
                    u58Var2.U(ld6Var);
                    break;
                } else {
                    u58Var2.U(u58Var2.Z(zc6Var));
                    break;
                }
            case 21:
                hf8 hf8Var = (hf8) obj3;
                ii1 ii1Var = (ii1) obj;
                hf8Var.k3 = ii1Var;
                eb6.i1(new zv0(hf8Var, (byte) 9), (TL_stories.TL_premium_boostsStatus) obj2, ii1Var, hf8Var.c1, true);
                smb smbVar = hf8Var.k0;
                if (smbVar != null) {
                    smbVar.k1 = false;
                    smbVar.U();
                    break;
                }
                break;
            case 22:
                gr8 gr8Var = (gr8) obj3;
                e eVar = (e) obj2;
                Long l = (Long) obj;
                Bundle bundle2 = new Bundle();
                if (l.longValue() >= 0) {
                    bundle2.putLong("user_id", l.longValue());
                } else {
                    bundle2.putLong("chat_id", -l.longValue());
                }
                eVar.presentFragment(new ProfileActivity(bundle2, null));
                gr8Var.b(false);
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
                profileActivity.getConnectionsManager().sendRequest(updatebirthday, new kw8(profileActivity, userFull, tL_birthday2, (byte) 4), 1024);
                break;
            case 24:
                ProfileActivity profileActivity2 = (ProfileActivity) obj3;
                RectF rectF2 = ProfileActivity.s7;
                profileActivity2.getClass();
                ((de) obj2).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    zlb D = zlb.D(profileActivity2.getParentActivity(), profileActivity2.getCurrentAccount());
                    long a = profileActivity2.a();
                    D.O = a;
                    plb plbVar = D.d1;
                    if (plbVar != null) {
                        plbVar.setDialogId(a);
                    }
                    D.R(null);
                    break;
                }
                break;
            case 25:
                s19 s19Var = (s19) obj3;
                String str6 = (String) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                TLRPC.Document j2 = paa.j(tL_messages_stickerSet2, str6);
                if (j2 == null) {
                    StringBuilder p = ft8.p("couldn't find ", str6, " sticker in EmojiAnimations");
                    String[] strArr = v19.s;
                    cg4.d(p.toString());
                    break;
                } else {
                    u19 u19Var = new u19(null);
                    s19Var.c = u19Var;
                    s19Var.e.add(u19Var);
                    int f2 = vy3.f();
                    s19Var.c.M(0);
                    u19 u19Var2 = s19Var.c;
                    String str7 = f2 + "_" + f2 + "_precache";
                    il8 il8Var = new il8(s19Var, (byte) 27);
                    u19Var2.getClass();
                    u19Var2.h1 = new t19(new Runnable[]{il8Var});
                    u19Var2.d0(vt5.b(j2), str7, null, null, tL_messages_stickerSet2, 0);
                    s19Var.c.I();
                    s19Var.g[1] = true;
                    s19Var.a();
                    break;
                }
            case 26:
                opa opaVar = (opa) obj3;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj2;
                String str8 = (String) obj;
                w6b w6bVar = opaVar.e;
                int i7 = tL_starGiftCollection.collection_id;
                w6bVar.getClass();
                TL_stars.updateStarGiftCollection updatestargiftcollection = new TL_stars.updateStarGiftCollection();
                int i8 = w6bVar.a;
                updatestargiftcollection.peer = oj7.s1(i8).j1(w6bVar.b);
                updatestargiftcollection.collection_id = i7;
                updatestargiftcollection.flags |= 1;
                updatestargiftcollection.title = str8;
                ConnectionsManager.getInstance(i8).sendRequest(updatestargiftcollection, null);
                tL_starGiftCollection.title = str8;
                opaVar.f(true);
                break;
            case 27:
                m99 m99Var = (m99) obj3;
                j99 j99Var = (j99) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (!j99Var.G && j99Var.e == null) {
                    m99Var.E0(j99Var, bitmap2);
                    break;
                }
                break;
            case 28:
                de deVar = (de) obj2;
                Boolean bool2 = (Boolean) obj;
                ((jm9) obj3).W1 = bool2.booleanValue();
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
