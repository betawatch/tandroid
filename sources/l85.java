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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l85 implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ l85(Object obj, Object obj2, byte b) {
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
    @Override // xmc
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
                u3d u3dVar = (u3d) obj2;
                String str = (String) obj;
                if (str != null) {
                    c.m("disableBackupWithoutUpdatingPhrase: ".concat(str));
                    u3dVar.a(str);
                    break;
                } else {
                    c.S("sending disableBackup to server");
                    y98.a(cVar.a, new vb(b3), null, null, null, new zp0(cVar, u3dVar, b2), true, true, new c64((kl4) null, (b85) null));
                    break;
                }
            case 1:
                l95 l95Var = (l95) obj3;
                l95Var.k = false;
                rv7.f(l95Var.a).k(rv7.g4, new Object[0]);
                ((h5d) obj2).a((String) obj);
                break;
            case 2:
                ((y85) obj3).close();
                ((l85) obj2).a((String) obj);
                break;
            case 3:
                bm.f3(new oj4(obj3, obj2, obj, (byte) 11));
                break;
            case 4:
                ((eb5) obj3).h = false;
                ((ka5) obj2).a(null, (String) obj);
                break;
            case 5:
                ((y85) obj3).close();
                ((rd) obj2).a((String) obj);
                break;
            case 6:
                ((y85) obj3).close();
                ((rd) obj2).a((String) obj);
                break;
            case 7:
                hf5 hf5Var = (hf5) obj3;
                ((wb) obj2).setVisibility(0);
                hf5Var.c = (Bitmap) obj;
                Paint paint = new Paint(1);
                hf5Var.d = paint;
                Bitmap bitmap = hf5Var.c;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                hf5Var.e = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                bm.i(colorMatrix, cyb.I.o() ? 0.05f : 0.25f);
                bm.h(colorMatrix, cyb.I.o() ? -0.02f : -0.04f);
                hf5Var.d.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            case 8:
                LaunchActivity launchActivity = (LaunchActivity) obj3;
                hm9 hm9Var = (hm9) obj;
                String str2 = LaunchActivity.D1;
                launchActivity.s1 = null;
                hm9Var.a0((Uri) obj2);
                launchActivity.t0(hm9Var);
                break;
            case 9:
                uc6 uc6Var = (uc6) obj3;
                TLRPC.User[] userArr = (TLRPC.User[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                uc6Var.c();
                if (user != null) {
                    long j = userArr[0].id;
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    uc6Var.v(new tc6(bundle, user, userArr, j), false);
                    break;
                }
                break;
            case 10:
                en8 en8Var = (en8) obj3;
                vg6 vg6Var = (vg6) obj2;
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                if (en8Var != null) {
                    en8Var.a();
                }
                if (vg6Var != null) {
                    vg6Var.c(surfaceTexture);
                    break;
                } else if (surfaceTexture != null) {
                    surfaceTexture.release();
                    break;
                }
                break;
            case 11:
                bp7 bp7Var = (bp7) obj3;
                String str3 = (String) obj2;
                List<TLRPC.User> list = (List) obj;
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = bp7Var.W1;
                arrayList2.clear();
                if (list != null) {
                    for (TLRPC.User user2 : list) {
                        if (user2 != null && !hashSet.contains(Long.valueOf(user2.id)) && bp7Var.T0(user2)) {
                            arrayList2.add(user2);
                            hashSet.add(Long.valueOf(user2.id));
                        }
                    }
                }
                Boolean bool = bp7Var.i2;
                if (bool == null || !bool.booleanValue()) {
                    bp7Var.W0(true, true);
                    break;
                } else {
                    l85 l85Var = new l85(bp7Var, hashSet, (byte) 12);
                    lj7 s1 = lj7.s1(dlc.t0);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(dlc.t0);
                    if (str3 == null || str3.isEmpty()) {
                        bm.f3(new uz(l85Var, (byte) 20));
                    } else {
                        TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                        tL_contacts_search.q = str3;
                        tL_contacts_search.limit = 50;
                        i2 = connectionsManager.sendRequest(tL_contacts_search, new km(s1, l85Var, b2));
                    }
                    bp7Var.d2 = i2;
                    break;
                }
                break;
            case 12:
                bp7 bp7Var2 = (bp7) obj3;
                HashSet hashSet2 = (HashSet) obj2;
                List<TLRPC.User> list2 = (List) obj;
                if (list2 != null) {
                    for (TLRPC.User user3 : list2) {
                        if (user3 != null && !hashSet2.contains(Long.valueOf(user3.id)) && bp7Var2.T0(user3)) {
                            bp7Var2.W1.add(user3);
                            hashSet2.add(Long.valueOf(user3.id));
                        }
                    }
                }
                bp7Var2.W0(true, true);
                break;
            case 13:
                es7 es7Var = (es7) obj3;
                String str4 = (String) obj2;
                TLRPC.User user4 = (TLRPC.User) obj;
                if (user4 == null) {
                    es7Var.G1.setImageDrawable(null);
                    es7Var.p1.setText(bm.H2(bm.Q2(hi6.M0(2131747989, null), -1, 0, new fl7(es7Var, str4, b3), null), true, bm.M(2.6666667f), bm.M(1.0f)));
                } else {
                    Drawable mutate = es7Var.getContext().getResources().getDrawable(R.drawable.msg_text_check).mutate();
                    ezb.x(es7Var.G1, mutate, cyb.p6, es7Var.H0, PorterDuff.Mode.SRC_IN);
                    es7Var.G1.setImageDrawable(mutate);
                    boolean z2 = user4.contact;
                    fd6 fd6Var = es7Var.p1;
                    if (z2) {
                        fd6Var.setText(bm.H2(bm.Q2(hi6.M0(2131747990, null), -1, 0, new fl7(es7Var, user4, (byte) 7), null), true, bm.M(2.6666667f), bm.M(1.0f)));
                    } else {
                        fd6Var.setText(hi6.M0(2131747988, null));
                    }
                }
                es7Var.D0(false);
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
                            mf0VarArr[i3].k(st5.b(document), "40_40", st5.c(wf4.x(document.thumbs, 40, false, null, false), document), "40_40", qy3.f(str5), null);
                        }
                    }
                    break;
                }
                break;
            case 15:
                ((String[]) obj3)[0] = (String) obj;
                ((yy7) obj2).run();
                break;
            case 16:
                v18.x((TL_stars.TL_starGiftUnique) obj3, hi6.a0(null, null, ((Boolean) obj).booleanValue() ? 2131749438 : 2131749551, (String) obj2), null);
                break;
            case 17:
                ((i28) obj3).h0((View) obj2, (String) obj);
                break;
            case 18:
                ykb ykbVar = (ykb) obj3;
                tlb tlbVar = (tlb) obj2;
                int max = Math.max(0, Math.max(((Integer) obj).intValue() - tlbVar.getBottomPadding2(), ykbVar.Y1 - tlbVar.getPaddingUnderContainer()));
                ykbVar.K();
                if (max > 0) {
                    g74 g74Var = ykbVar.k0;
                    if ((g74Var instanceof wvb) && ((wvb) g74Var).getEditText().isFocused()) {
                        z = true;
                        animatorSet = ykbVar.o1;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        ykbVar.o1 = new AnimatorSet();
                        arrayList = new ArrayList();
                        u58 u58Var = ykbVar.E0;
                        Property property = View.TRANSLATION_Y;
                        arrayList.add(ObjectAnimator.ofFloat(u58Var, (Property<u58, Float>) property, max <= 0 ? Math.min(0.0f, ((-max) / 2.0f) - bm.M(8.0f)) : 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(ykbVar.u0, (Property<n58, Float>) property, max <= 0 ? Math.min(0, bm.M(40.0f) + (-max)) : 0));
                        h7 h7Var = ykbVar.x0;
                        Property property2 = View.ALPHA;
                        arrayList.add(ObjectAnimator.ofFloat(h7Var, (Property<h7, Float>) property2, !z ? 0.0f : 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(ykbVar.c0, (Property<u38, Float>) property2, (z || ykbVar.c1) ? 1.0f : 0.0f));
                        p38 p38Var = ykbVar.b0;
                        if (z && !ykbVar.c1) {
                            f = 0.0f;
                        }
                        arrayList.add(ObjectAnimator.ofFloat(p38Var, (Property<p38, Float>) property2, f));
                        ykbVar.N0();
                        ykbVar.o1.playTogether(arrayList);
                        AnimatorSet animatorSet2 = ykbVar.o1;
                        if (z) {
                            animatorSet2.setDuration(350L);
                            ykbVar.o1.setInterpolator(f73.h);
                        } else {
                            animatorSet2.setDuration(250L);
                            ykbVar.o1.setInterpolator(kb.w);
                        }
                        ykbVar.o1.start();
                        for (i = 0; i < arrayList.size(); i++) {
                            ((Animator) arrayList.get(i)).setDuration(z ? 350L : 250L);
                            ((Animator) arrayList.get(i)).setInterpolator(z ? f73.h : kb.w);
                            ((Animator) arrayList.get(i)).start();
                        }
                        if (!z) {
                            ykbVar.J0(false);
                        }
                        if (ykbVar.I1 != z) {
                            ykbVar.W();
                        }
                        ykbVar.I1 = z;
                        break;
                    }
                }
                z = false;
                animatorSet = ykbVar.o1;
                if (animatorSet != null) {
                }
                ykbVar.o1 = new AnimatorSet();
                arrayList = new ArrayList();
                u58 u58Var2 = ykbVar.E0;
                Property property3 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(u58Var2, (Property<u58, Float>) property3, max <= 0 ? Math.min(0.0f, ((-max) / 2.0f) - bm.M(8.0f)) : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(ykbVar.u0, (Property<n58, Float>) property3, max <= 0 ? Math.min(0, bm.M(40.0f) + (-max)) : 0));
                h7 h7Var2 = ykbVar.x0;
                Property property22 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(h7Var2, (Property<h7, Float>) property22, !z ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(ykbVar.c0, (Property<u38, Float>) property22, (z || ykbVar.c1) ? 1.0f : 0.0f));
                p38 p38Var2 = ykbVar.b0;
                if (z) {
                    f = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(p38Var2, (Property<p38, Float>) property22, f));
                ykbVar.N0();
                ykbVar.o1.playTogether(arrayList);
                AnimatorSet animatorSet22 = ykbVar.o1;
                if (z) {
                }
                ykbVar.o1.start();
                while (i < arrayList.size()) {
                }
                if (!z) {
                }
                if (ykbVar.I1 != z) {
                }
                ykbVar.I1 = z;
                break;
            case 19:
                r58 r58Var = (r58) obj3;
                g58 g58Var = (g58) obj2;
                u7d u7dVar = (u7d) obj;
                if (u7dVar != null) {
                    g58Var.dismiss();
                    r58Var.s0(false);
                    r58Var.U(r58Var.g0(u7dVar));
                    break;
                }
                break;
            case 20:
                r58 r58Var2 = (r58) obj3;
                id6 id6Var = (id6) obj2;
                wc6 wc6Var = (wc6) obj;
                if (id6Var != null) {
                    int i6 = r58Var2.g1;
                    id6Var.w0 = wc6Var;
                    id6Var.s0.b(i6, wc6Var, false);
                    id6Var.m();
                    r58Var2.U(id6Var);
                    break;
                } else {
                    r58Var2.U(r58Var2.Z(wc6Var));
                    break;
                }
            case 21:
                ef8 ef8Var = (ef8) obj3;
                ii1 ii1Var = (ii1) obj;
                ef8Var.k3 = ii1Var;
                bb6.i1(new zv0(ef8Var, (byte) 9), (TL_stories.TL_premium_boostsStatus) obj2, ii1Var, ef8Var.c1, true);
                nmb nmbVar = ef8Var.k0;
                if (nmbVar != null) {
                    nmbVar.k1 = false;
                    nmbVar.U();
                    break;
                }
                break;
            case 22:
                dr8 dr8Var = (dr8) obj3;
                e eVar = (e) obj2;
                Long l = (Long) obj;
                Bundle bundle2 = new Bundle();
                if (l.longValue() >= 0) {
                    bundle2.putLong("user_id", l.longValue());
                } else {
                    bundle2.putLong("chat_id", -l.longValue());
                }
                eVar.presentFragment(new ProfileActivity(bundle2, null));
                dr8Var.b(false);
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
                profileActivity.getConnectionsManager().sendRequest(updatebirthday, new hw8(profileActivity, userFull, tL_birthday2, (byte) 4), 1024);
                break;
            case 24:
                ProfileActivity profileActivity2 = (ProfileActivity) obj3;
                RectF rectF2 = ProfileActivity.s7;
                profileActivity2.getClass();
                ((de) obj2).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    ulb D = ulb.D(profileActivity2.getParentActivity(), profileActivity2.getCurrentAccount());
                    long a = profileActivity2.a();
                    D.O = a;
                    klb klbVar = D.d1;
                    if (klbVar != null) {
                        klbVar.setDialogId(a);
                    }
                    D.R(null);
                    break;
                }
                break;
            case 25:
                p19 p19Var = (p19) obj3;
                String str6 = (String) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                TLRPC.Document j2 = maa.j(tL_messages_stickerSet2, str6);
                if (j2 == null) {
                    StringBuilder p = ct8.p("couldn't find ", str6, " sticker in EmojiAnimations");
                    String[] strArr = s19.s;
                    bg4.d(p.toString());
                    break;
                } else {
                    r19 r19Var = new r19(null);
                    p19Var.c = r19Var;
                    p19Var.e.add(r19Var);
                    int f2 = uy3.f();
                    p19Var.c.M(0);
                    r19 r19Var2 = p19Var.c;
                    String str7 = f2 + "_" + f2 + "_precache";
                    gl8 gl8Var = new gl8(p19Var, (byte) 26);
                    r19Var2.getClass();
                    r19Var2.h1 = new q19(new Runnable[]{gl8Var});
                    r19Var2.d0(st5.b(j2), str7, null, null, tL_messages_stickerSet2, 0);
                    p19Var.c.I();
                    p19Var.g[1] = true;
                    p19Var.a();
                    break;
                }
            case 26:
                lpa lpaVar = (lpa) obj3;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj2;
                String str8 = (String) obj;
                t6b t6bVar = lpaVar.e;
                int i7 = tL_starGiftCollection.collection_id;
                t6bVar.getClass();
                TL_stars.updateStarGiftCollection updatestargiftcollection = new TL_stars.updateStarGiftCollection();
                int i8 = t6bVar.a;
                updatestargiftcollection.peer = lj7.s1(i8).j1(t6bVar.b);
                updatestargiftcollection.collection_id = i7;
                updatestargiftcollection.flags |= 1;
                updatestargiftcollection.title = str8;
                ConnectionsManager.getInstance(i8).sendRequest(updatestargiftcollection, null);
                tL_starGiftCollection.title = str8;
                lpaVar.f(true);
                break;
            case 27:
                j99 j99Var = (j99) obj3;
                g99 g99Var = (g99) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (!g99Var.G && g99Var.e == null) {
                    j99Var.E0(g99Var, bitmap2);
                    break;
                }
                break;
            case 28:
                de deVar = (de) obj2;
                Boolean bool2 = (Boolean) obj;
                ((gm9) obj3).W1 = bool2.booleanValue();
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
