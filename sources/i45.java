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
import android.text.Editable;
import android.text.SpannableString;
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
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i45 implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ i45(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02e1  */
    @Override // rfc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        TLRPC.Document document;
        boolean z;
        AnimatorSet animatorSet;
        ArrayList arrayList;
        int i;
        mn6 a;
        byte b = this.a;
        float f = 1.0f;
        byte b2 = 14;
        byte b3 = 3;
        byte b4 = 1;
        int i2 = 0;
        Object[] objArr = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                c cVar = (c) obj3;
                jwc jwcVar = (jwc) obj2;
                String str = (String) obj;
                if (str != null) {
                    c.m("disableBackupWithoutUpdatingPhrase: ".concat(str));
                    jwcVar.a(str);
                    break;
                } else {
                    c.P("sending disableBackup to server");
                    q38.a(cVar.a, new sb((byte) 6), null, null, null, new qp0(cVar, jwcVar, b3), true, true, new h44((qi4) null, (y35) null));
                    break;
                }
            case 1:
                ((v45) obj3).close();
                ((i45) obj2).a((String) obj);
                break;
            case 2:
                hm.c3(new wf4((n65) obj3, (gl3) obj2, (String) obj, b2));
                break;
            case 3:
                ((s65) obj3).h = false;
                ((y55) obj2).a(null, (String) obj);
                break;
            case 4:
                ((v45) obj3).close();
                ((gu) obj2).a((String) obj);
                break;
            case 5:
                ((v45) obj3).close();
                ((gu) obj2).a((String) obj);
                break;
            case 6:
                qa5 qa5Var = (qa5) obj3;
                ((tb) obj2).setVisibility(0);
                qa5Var.c = (Bitmap) obj;
                Paint paint = new Paint(1);
                qa5Var.d = paint;
                Bitmap bitmap = qa5Var.c;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                qa5Var.e = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                hm.i(colorMatrix, brb.I.o() ? 0.05f : 0.25f);
                hm.h(colorMatrix, brb.I.o() ? -0.02f : -0.04f);
                qa5Var.d.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            case 7:
                c86 c86Var = (c86) obj3;
                TLRPC.User[] userArr = (TLRPC.User[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                c86Var.c();
                if (user != null) {
                    long j = userArr[0].id;
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    c86Var.u(new b86(bundle, user, userArr, j), false);
                    break;
                }
                break;
            case 8:
                vg8 vg8Var = (vg8) obj3;
                cc6 cc6Var = (cc6) obj2;
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                if (vg8Var != null) {
                    vg8Var.a();
                }
                if (cc6Var != null) {
                    cc6Var.c(surfaceTexture);
                    break;
                } else if (surfaceTexture != null) {
                    surfaceTexture.release();
                    break;
                }
                break;
            case 9:
                uk7 uk7Var = (uk7) obj3;
                String str2 = (String) obj2;
                List<TLRPC.User> list = (List) obj;
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = uk7Var.a2;
                arrayList2.clear();
                if (list != null) {
                    for (TLRPC.User user2 : list) {
                        if (user2 != null && !hashSet.contains(Long.valueOf(user2.id)) && uk7Var.Z0(user2)) {
                            arrayList2.add(user2);
                            hashSet.add(Long.valueOf(user2.id));
                        }
                    }
                }
                Boolean bool = uk7Var.m2;
                if (bool == null || !bool.booleanValue()) {
                    uk7Var.c1(true, true);
                    break;
                } else {
                    i45 i45Var = new i45(uk7Var, hashSet, (byte) 10);
                    ye7 t1 = ye7.t1(aec.t0);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(aec.t0);
                    if (str2 == null || str2.isEmpty()) {
                        hm.c3(new f00(i45Var, (byte) 19));
                    } else {
                        TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                        tL_contacts_search.q = str2;
                        tL_contacts_search.limit = 50;
                        i2 = connectionsManager.sendRequest(tL_contacts_search, new qm(t1, i45Var, b3));
                    }
                    uk7Var.h2 = i2;
                    break;
                }
                break;
            case 10:
                uk7 uk7Var2 = (uk7) obj3;
                HashSet hashSet2 = (HashSet) obj2;
                List<TLRPC.User> list2 = (List) obj;
                if (list2 != null) {
                    for (TLRPC.User user3 : list2) {
                        if (user3 != null && !hashSet2.contains(Long.valueOf(user3.id)) && uk7Var2.Z0(user3)) {
                            uk7Var2.a2.add(user3);
                            hashSet2.add(Long.valueOf(user3.id));
                        }
                    }
                }
                uk7Var2.c1(true, true);
                break;
            case 11:
                xn7 xn7Var = (xn7) obj3;
                String str3 = (String) obj2;
                TLRPC.User user4 = (TLRPC.User) obj;
                if (user4 == null) {
                    xn7Var.K1.setImageDrawable(null);
                    xn7Var.t1.setText(hm.E2(hm.N2(nd6.M0(2131748000, null), -1, 0, new vn7(xn7Var, str3, objArr == true ? 1 : 0), null), true, hm.L(2.6666667f), hm.L(1.0f)));
                } else {
                    Drawable mutate = xn7Var.getContext().getResources().getDrawable(R.drawable.msg_text_check).mutate();
                    asb.x(xn7Var.K1, mutate, brb.v6, xn7Var.J0, PorterDuff.Mode.SRC_IN);
                    xn7Var.K1.setImageDrawable(mutate);
                    boolean z2 = user4.contact;
                    n86 n86Var = xn7Var.t1;
                    if (z2) {
                        n86Var.setText(hm.E2(hm.N2(nd6.M0(2131748001, null), -1, 0, new vn7(xn7Var, user4, b4), null), true, hm.L(2.6666667f), hm.L(1.0f)));
                    } else {
                        n86Var.setText(nd6.M0(2131747999, null));
                    }
                }
                xn7Var.J0(false);
                break;
            case 12:
                ArrayList arrayList3 = (ArrayList) obj3;
                df0[] df0VarArr = (df0[]) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        String str4 = (String) arrayList3.get(i3);
                        int i4 = 0;
                        while (true) {
                            if (i4 < tL_messages_stickerSet.packs.size()) {
                                if (tL_messages_stickerSet.packs.get(i4).documents.isEmpty() || !TextUtils.equals(tL_messages_stickerSet.packs.get(i4).emoticon, str4)) {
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
                            df0VarArr[i3].k(ep5.b(document), "40_40", ep5.c(ad4.w(document.thumbs, 40, false, null, false), document), "40_40", uw3.f(str4), null);
                        }
                    }
                    break;
                }
                break;
            case 13:
                ((String[]) obj3)[0] = (String) obj;
                ((xs7) obj2).run();
                break;
            case 14:
                nv7.v((TL_stars.TL_starGiftUnique) obj3, nd6.a0(null, null, ((Boolean) obj).booleanValue() ? 2131749439 : 2131749549, (String) obj2));
                break;
            case 15:
                ((aw7) obj3).g0((View) obj2, (String) obj);
                break;
            case 16:
                wdb wdbVar = (wdb) obj3;
                reb rebVar = (reb) obj2;
                int max = Math.max(0, Math.max(((Integer) obj).intValue() - rebVar.getBottomPadding2(), wdbVar.n2 - rebVar.getPaddingUnderContainer()));
                wdbVar.R();
                if (max > 0) {
                    m54 m54Var = wdbVar.z0;
                    if ((m54Var instanceof tob) && ((tob) m54Var).getEditText().isFocused()) {
                        z = true;
                        animatorSet = wdbVar.D1;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        wdbVar.D1 = new AnimatorSet();
                        arrayList = new ArrayList();
                        pz7 pz7Var = wdbVar.T0;
                        Property property = View.TRANSLATION_Y;
                        arrayList.add(ObjectAnimator.ofFloat(pz7Var, (Property<pz7, Float>) property, max <= 0 ? Math.min(0.0f, ((-max) / 2.0f) - hm.L(8.0f)) : 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(wdbVar.J0, (Property<iz7, Float>) property, max <= 0 ? Math.min(0, hm.L(40.0f) + (-max)) : 0));
                        f7 f7Var = wdbVar.M0;
                        Property property2 = View.ALPHA;
                        arrayList.add(ObjectAnimator.ofFloat(f7Var, (Property<f7, Float>) property2, !z ? 0.0f : 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(wdbVar.r0, (Property<px7, Float>) property2, (z || wdbVar.r1) ? 1.0f : 0.0f));
                        kx7 kx7Var = wdbVar.q0;
                        if (z && !wdbVar.r1) {
                            f = 0.0f;
                        }
                        arrayList.add(ObjectAnimator.ofFloat(kx7Var, (Property<kx7, Float>) property2, f));
                        wdbVar.S0();
                        wdbVar.D1.playTogether(arrayList);
                        AnimatorSet animatorSet2 = wdbVar.D1;
                        if (z) {
                            animatorSet2.setDuration(350L);
                            wdbVar.D1.setInterpolator(r53.h);
                        } else {
                            animatorSet2.setDuration(250L);
                            wdbVar.D1.setInterpolator(hb.w);
                        }
                        wdbVar.D1.start();
                        for (i = 0; i < arrayList.size(); i++) {
                            ((Animator) arrayList.get(i)).setDuration(z ? 350L : 250L);
                            ((Animator) arrayList.get(i)).setInterpolator(z ? r53.h : hb.w);
                            ((Animator) arrayList.get(i)).start();
                        }
                        if (!z) {
                            wdbVar.O0(false);
                        }
                        if (wdbVar.X1 != z) {
                            wdbVar.c0();
                        }
                        wdbVar.X1 = z;
                        break;
                    }
                }
                z = false;
                animatorSet = wdbVar.D1;
                if (animatorSet != null) {
                }
                wdbVar.D1 = new AnimatorSet();
                arrayList = new ArrayList();
                pz7 pz7Var2 = wdbVar.T0;
                Property property3 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(pz7Var2, (Property<pz7, Float>) property3, max <= 0 ? Math.min(0.0f, ((-max) / 2.0f) - hm.L(8.0f)) : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(wdbVar.J0, (Property<iz7, Float>) property3, max <= 0 ? Math.min(0, hm.L(40.0f) + (-max)) : 0));
                f7 f7Var2 = wdbVar.M0;
                Property property22 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(f7Var2, (Property<f7, Float>) property22, !z ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(wdbVar.r0, (Property<px7, Float>) property22, (z || wdbVar.r1) ? 1.0f : 0.0f));
                kx7 kx7Var2 = wdbVar.q0;
                if (z) {
                    f = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(kx7Var2, (Property<kx7, Float>) property22, f));
                wdbVar.S0();
                wdbVar.D1.playTogether(arrayList);
                AnimatorSet animatorSet22 = wdbVar.D1;
                if (z) {
                }
                wdbVar.D1.start();
                while (i < arrayList.size()) {
                }
                if (!z) {
                }
                if (wdbVar.X1 != z) {
                }
                wdbVar.X1 = z;
                break;
            case 17:
                mz7 mz7Var = (mz7) obj3;
                az7 az7Var = (az7) obj2;
                a0d a0dVar = (a0d) obj;
                if (a0dVar != null) {
                    az7Var.dismiss();
                    mz7Var.y0(false);
                    mz7Var.a0(mz7Var.m0(a0dVar));
                    break;
                }
                break;
            case 18:
                mz7 mz7Var2 = (mz7) obj3;
                q86 q86Var = (q86) obj2;
                e86 e86Var = (e86) obj;
                if (q86Var != null) {
                    int i6 = mz7Var2.v1;
                    q86Var.w0 = e86Var;
                    q86Var.s0.b(i6, e86Var, false);
                    q86Var.m();
                    mz7Var2.a0(q86Var);
                    break;
                } else {
                    mz7Var2.a0(mz7Var2.f0(e86Var));
                    break;
                }
            case 19:
                x88 x88Var = (x88) obj3;
                wh1 wh1Var = (wh1) obj;
                x88Var.z3 = wh1Var;
                j66.o1(new qv0(x88Var, (byte) 9), (TL_stories.TL_premium_boostsStatus) obj2, wh1Var, x88Var.r1, true);
                lfb lfbVar = x88Var.z0;
                if (lfbVar != null) {
                    lfbVar.k1 = false;
                    lfbVar.U();
                    break;
                }
                break;
            case 20:
                vk8 vk8Var = (vk8) obj3;
                e eVar = (e) obj2;
                Long l = (Long) obj;
                Bundle bundle2 = new Bundle();
                if (l.longValue() >= 0) {
                    bundle2.putLong("user_id", l.longValue());
                } else {
                    bundle2.putLong("chat_id", -l.longValue());
                }
                eVar.presentFragment(new ProfileActivity(bundle2, null));
                vk8Var.b(false);
                break;
            case 21:
                ProfileActivity profileActivity = (ProfileActivity) obj3;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj2;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) obj;
                RectF rectF = ProfileActivity.e7;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday;
                TL_account.TL_birthday tL_birthday2 = userFull.birthday;
                userFull.flags2 |= 32;
                userFull.birthday = tL_birthday;
                profileActivity.getMessagesController().k2();
                profileActivity.getConnectionsManager().sendRequest(updatebirthday, new dq8(profileActivity, userFull, tL_birthday2, b3), 1024);
                break;
            case 22:
                ProfileActivity profileActivity2 = (ProfileActivity) obj3;
                RectF rectF2 = ProfileActivity.e7;
                profileActivity2.getClass();
                ((ie) obj2).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    seb D = seb.D(profileActivity2.getParentActivity(), profileActivity2.getCurrentAccount());
                    long a2 = profileActivity2.a();
                    D.O = a2;
                    ieb iebVar = D.d1;
                    if (iebVar != null) {
                        iebVar.setDialogId(a2);
                    }
                    D.R(null);
                    break;
                }
                break;
            case 23:
                zu8 zu8Var = (zu8) obj3;
                String str5 = (String) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                TLRPC.Document j2 = g4a.j(tL_messages_stickerSet2, str5);
                if (j2 == null) {
                    StringBuilder p = um8.p("couldn't find ", str5, " sticker in EmojiAnimations");
                    String[] strArr = cv8.s;
                    fd4.d(p.toString());
                    break;
                } else {
                    bv8 bv8Var = new bv8(null);
                    zu8Var.c = bv8Var;
                    zu8Var.e.add(bv8Var);
                    int f2 = yw3.f();
                    zu8Var.c.M(0);
                    bv8 bv8Var2 = zu8Var.c;
                    String str6 = f2 + "_" + f2 + "_precache";
                    aj8 aj8Var = new aj8(zu8Var, b2);
                    bv8Var2.getClass();
                    bv8Var2.h1 = new av8(new Runnable[]{aj8Var});
                    bv8Var2.d0(ep5.b(j2), str6, null, null, tL_messages_stickerSet2, 0);
                    zu8Var.c.I();
                    zu8Var.g[1] = true;
                    zu8Var.a();
                    break;
                }
            case 24:
                xia xiaVar = (xia) obj3;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj2;
                String str7 = (String) obj;
                uza uzaVar = xiaVar.e;
                int i7 = tL_starGiftCollection.collection_id;
                uzaVar.getClass();
                TL_stars.updateStarGiftCollection updatestargiftcollection = new TL_stars.updateStarGiftCollection();
                int i8 = uzaVar.a;
                updatestargiftcollection.peer = ye7.t1(i8).k1(uzaVar.b);
                updatestargiftcollection.collection_id = i7;
                updatestargiftcollection.flags |= 1;
                updatestargiftcollection.title = str7;
                ConnectionsManager.getInstance(i8).sendRequest(updatestargiftcollection, null);
                tL_starGiftCollection.title = str7;
                xiaVar.f(true);
                break;
            case 25:
                w29 w29Var = (w29) obj3;
                t29 t29Var = (t29) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (!t29Var.G && t29Var.e == null) {
                    w29Var.E0(t29Var, bitmap2);
                    break;
                }
                break;
            case 26:
                ((bn0) obj3).a((HashSet) obj2);
                break;
            case 27:
                vi9 vi9Var = (vi9) obj3;
                Object obj4 = (mn6) obj2;
                String str8 = (String) obj;
                if (!TextUtils.isEmpty(str8)) {
                    Editable text = vi9Var.getText();
                    int spanStart = text.getSpanStart(obj4);
                    int spanEnd = text.getSpanEnd(obj4);
                    if (spanStart >= 0 && spanEnd >= 0 && (a = mn6.a(str8, vi9Var.getCurrentTextColor(), hm.L(rha.S0 + 4))) != null) {
                        boolean z3 = vi9Var.n2;
                        if (z3) {
                            vi9Var.setLocked(false);
                        }
                        SpannableString spannableString = new SpannableString(" ");
                        spannableString.setSpan(a, 0, 1, 33);
                        int max2 = Math.max(0, Math.min(spanStart, vi9Var.length()));
                        text.replace(max2, Math.max(max2, Math.min(spanEnd, vi9Var.length())), spannableString);
                        vi9Var.setSelection(Math.min(max2 + 1, vi9Var.length()));
                        if (z3) {
                            vi9Var.setLocked(true);
                            break;
                        }
                    }
                }
                break;
            case 28:
                qj9 qj9Var = (qj9) obj3;
                TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) obj2;
                String str9 = (String) obj;
                if (pageblockmath != null) {
                    pageblockmath.source = str9;
                    qj9Var.Q.g3.O(false);
                    break;
                } else {
                    TL_iv.pageBlockMath pageblockmath2 = new TL_iv.pageBlockMath();
                    pageblockmath2.source = str9;
                    qj9Var.Q.P1(pageblockmath2);
                    break;
                }
            default:
                hl9 hl9Var = (hl9) obj3;
                TL_iv.pageBlockMath pageblockmath3 = (TL_iv.pageBlockMath) obj2;
                String str10 = (String) obj;
                hl9Var.getClass();
                if (!TextUtils.equals(str10, pageblockmath3.source)) {
                    uj9 uj9Var = hl9Var.R3;
                    if (uj9Var != null) {
                        uj9Var.d();
                    }
                    pageblockmath3.source = str10;
                    hl9Var.g3.O(false);
                    uj9 uj9Var2 = hl9Var.R3;
                    if (uj9Var2 != null) {
                        uj9Var2.h();
                    }
                    hl9Var.p3.onContentChanged();
                    break;
                }
                break;
        }
    }
}
