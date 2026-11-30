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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s45 implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ s45(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x031e  */
    @Override // gfc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        TLRPC.Document document;
        boolean z;
        AnimatorSet animatorSet;
        ArrayList arrayList;
        int i;
        sm6 a;
        byte b = this.a;
        float f = 1.0f;
        byte b2 = 9;
        byte b3 = 4;
        int i2 = 0;
        Object[] objArr = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((z35) obj3).close();
                ((s45) obj2).a((String) obj);
                break;
            case 1:
                gl.d3(new of4(obj3, obj2, obj, (byte) 14));
                break;
            case 2:
                ((x55) obj3).h = false;
                ((d55) obj2).a(null, (String) obj);
                break;
            case 3:
                ((z35) obj3).close();
                ((ft) obj2).a((String) obj);
                break;
            case 4:
                ((z35) obj3).close();
                ((ft) obj2).a((String) obj);
                break;
            case 5:
                u95 u95Var = (u95) obj3;
                ((sb) obj2).setVisibility(0);
                u95Var.c = (Bitmap) obj;
                Paint paint = new Paint(1);
                u95Var.d = paint;
                Bitmap bitmap = u95Var.c;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                u95Var.e = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                gl.i(colorMatrix, pqb.I.o() ? 0.05f : 0.25f);
                gl.h(colorMatrix, pqb.I.o() ? -0.02f : -0.04f);
                u95Var.d.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            case 6:
                h76 h76Var = (h76) obj3;
                TLRPC.User[] userArr = (TLRPC.User[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                h76Var.c();
                if (user != null) {
                    long j = userArr[0].id;
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    h76Var.u(new g76(bundle, user, userArr, j), false);
                    break;
                }
                break;
            case 7:
                mg8 mg8Var = (mg8) obj3;
                hb6 hb6Var = (hb6) obj2;
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                if (mg8Var != null) {
                    mg8Var.a();
                }
                if (hb6Var != null) {
                    hb6Var.c(surfaceTexture);
                    break;
                } else if (surfaceTexture != null) {
                    surfaceTexture.release();
                    break;
                }
                break;
            case 8:
                zj7 zj7Var = (zj7) obj3;
                String str = (String) obj2;
                List<TLRPC.User> list = (List) obj;
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = zj7Var.a2;
                arrayList2.clear();
                if (list != null) {
                    for (TLRPC.User user2 : list) {
                        if (user2 != null && !hashSet.contains(Long.valueOf(user2.id)) && zj7Var.Z0(user2)) {
                            arrayList2.add(user2);
                            hashSet.add(Long.valueOf(user2.id));
                        }
                    }
                }
                Boolean bool = zj7Var.m2;
                if (bool == null || !bool.booleanValue()) {
                    zj7Var.c1(true, true);
                    break;
                } else {
                    s45 s45Var = new s45(zj7Var, hashSet, b2);
                    ce7 s1 = ce7.s1(pdc.t0);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(pdc.t0);
                    if (str == null || str.isEmpty()) {
                        gl.d3(new oz(s45Var, (byte) 17));
                    } else {
                        TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                        tL_contacts_search.q = str;
                        tL_contacts_search.limit = 50;
                        i2 = connectionsManager.sendRequest(tL_contacts_search, new pl(s1, s45Var, (byte) 3));
                    }
                    zj7Var.h2 = i2;
                    break;
                }
                break;
            case 9:
                zj7 zj7Var2 = (zj7) obj3;
                HashSet hashSet2 = (HashSet) obj2;
                List<TLRPC.User> list2 = (List) obj;
                if (list2 != null) {
                    for (TLRPC.User user3 : list2) {
                        if (user3 != null && !hashSet2.contains(Long.valueOf(user3.id)) && zj7Var2.Z0(user3)) {
                            zj7Var2.a2.add(user3);
                            hashSet2.add(Long.valueOf(user3.id));
                        }
                    }
                }
                zj7Var2.c1(true, true);
                break;
            case 10:
                cn7 cn7Var = (cn7) obj3;
                String str2 = (String) obj2;
                TLRPC.User user4 = (TLRPC.User) obj;
                if (user4 == null) {
                    cn7Var.K1.setImageDrawable(null);
                    cn7Var.t1.setText(gl.F2(gl.O2(sc6.M0(2131748024, null), -1, 0, new aa7(cn7Var, str2, (byte) 29), null), true, gl.M(2.6666667f), gl.M(1.0f)));
                } else {
                    Drawable mutate = cn7Var.getContext().getResources().getDrawable(R.drawable.msg_text_check).mutate();
                    nrb.x(cn7Var.K1, mutate, pqb.v6, cn7Var.J0, PorterDuff.Mode.SRC_IN);
                    cn7Var.K1.setImageDrawable(mutate);
                    boolean z2 = user4.contact;
                    s76 s76Var = cn7Var.t1;
                    if (z2) {
                        s76Var.setText(gl.F2(gl.O2(sc6.M0(2131748025, null), -1, 0, new an7(cn7Var, user4, objArr == true ? 1 : 0), null), true, gl.M(2.6666667f), gl.M(1.0f)));
                    } else {
                        s76Var.setText(sc6.M0(2131748023, null));
                    }
                }
                cn7Var.J0(false);
                break;
            case 11:
                ArrayList arrayList3 = (ArrayList) obj3;
                de0[] de0VarArr = (de0[]) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        String str3 = (String) arrayList3.get(i3);
                        int i4 = 0;
                        while (true) {
                            if (i4 < tL_messages_stickerSet.packs.size()) {
                                if (tL_messages_stickerSet.packs.get(i4).documents.isEmpty() || !TextUtils.equals(tL_messages_stickerSet.packs.get(i4).emoticon, str3)) {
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
                            de0VarArr[i3].k(io5.b(document), "40_40", io5.c(tc4.x(document.thumbs, 40, false, null, false), document), "40_40", yv3.f(str3), null);
                        }
                    }
                    break;
                }
                break;
            case 12:
                ((String[]) obj3)[0] = (String) obj;
                ((ns7) obj2).run();
                break;
            case 13:
                ev7.v((TL_stars.TL_starGiftUnique) obj3, sc6.a0(null, null, ((Boolean) obj).booleanValue() ? 2131749463 : 2131749573, (String) obj2));
                break;
            case 14:
                ((rv7) obj3).e0((View) obj2, (String) obj);
                break;
            case 15:
                ndb ndbVar = (ndb) obj3;
                ieb iebVar = (ieb) obj2;
                int max = Math.max(0, Math.max(((Integer) obj).intValue() - iebVar.getBottomPadding2(), ndbVar.h2 - iebVar.getPaddingUnderContainer()));
                ndbVar.R();
                if (max > 0) {
                    q44 q44Var = ndbVar.t0;
                    if ((q44Var instanceof hob) && ((hob) q44Var).getEditText().isFocused()) {
                        z = true;
                        animatorSet = ndbVar.x1;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        ndbVar.x1 = new AnimatorSet();
                        arrayList = new ArrayList();
                        dz7 dz7Var = ndbVar.N0;
                        Property property = View.TRANSLATION_Y;
                        arrayList.add(ObjectAnimator.ofFloat(dz7Var, (Property<dz7, Float>) property, max <= 0 ? Math.min(0.0f, ((-max) / 2.0f) - gl.M(8.0f)) : 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(ndbVar.D0, (Property<wy7, Float>) property, max <= 0 ? Math.min(0, gl.M(40.0f) + (-max)) : 0));
                        f7 f7Var = ndbVar.G0;
                        Property property2 = View.ALPHA;
                        arrayList.add(ObjectAnimator.ofFloat(f7Var, (Property<f7, Float>) property2, !z ? 0.0f : 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(ndbVar.l0, (Property<ex7, Float>) property2, (z || ndbVar.l1) ? 1.0f : 0.0f));
                        zw7 zw7Var = ndbVar.k0;
                        if (z && !ndbVar.l1) {
                            f = 0.0f;
                        }
                        arrayList.add(ObjectAnimator.ofFloat(zw7Var, (Property<zw7, Float>) property2, f));
                        ndbVar.S0();
                        ndbVar.x1.playTogether(arrayList);
                        AnimatorSet animatorSet2 = ndbVar.x1;
                        if (z) {
                            animatorSet2.setDuration(350L);
                            ndbVar.x1.setInterpolator(t43.h);
                        } else {
                            animatorSet2.setDuration(250L);
                            ndbVar.x1.setInterpolator(gb.w);
                        }
                        ndbVar.x1.start();
                        for (i = 0; i < arrayList.size(); i++) {
                            ((Animator) arrayList.get(i)).setDuration(z ? 350L : 250L);
                            ((Animator) arrayList.get(i)).setInterpolator(z ? t43.h : gb.w);
                            ((Animator) arrayList.get(i)).start();
                        }
                        if (!z) {
                            ndbVar.O0(false);
                        }
                        if (ndbVar.R1 != z) {
                            ndbVar.c0();
                        }
                        ndbVar.R1 = z;
                        break;
                    }
                }
                z = false;
                animatorSet = ndbVar.x1;
                if (animatorSet != null) {
                }
                ndbVar.x1 = new AnimatorSet();
                arrayList = new ArrayList();
                dz7 dz7Var2 = ndbVar.N0;
                Property property3 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(dz7Var2, (Property<dz7, Float>) property3, max <= 0 ? Math.min(0.0f, ((-max) / 2.0f) - gl.M(8.0f)) : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(ndbVar.D0, (Property<wy7, Float>) property3, max <= 0 ? Math.min(0, gl.M(40.0f) + (-max)) : 0));
                f7 f7Var2 = ndbVar.G0;
                Property property22 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(f7Var2, (Property<f7, Float>) property22, !z ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(ndbVar.l0, (Property<ex7, Float>) property22, (z || ndbVar.l1) ? 1.0f : 0.0f));
                zw7 zw7Var2 = ndbVar.k0;
                if (z) {
                    f = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(zw7Var2, (Property<zw7, Float>) property22, f));
                ndbVar.S0();
                ndbVar.x1.playTogether(arrayList);
                AnimatorSet animatorSet22 = ndbVar.x1;
                if (z) {
                }
                ndbVar.x1.start();
                while (i < arrayList.size()) {
                }
                if (!z) {
                }
                if (ndbVar.R1 != z) {
                }
                ndbVar.R1 = z;
                break;
            case 16:
                az7 az7Var = (az7) obj3;
                py7 py7Var = (py7) obj2;
                qzc qzcVar = (qzc) obj;
                if (qzcVar != null) {
                    py7Var.dismiss();
                    az7Var.y0(false);
                    az7Var.a0(az7Var.m0(qzcVar));
                    break;
                }
                break;
            case 17:
                az7 az7Var2 = (az7) obj3;
                v76 v76Var = (v76) obj2;
                j76 j76Var = (j76) obj;
                if (v76Var != null) {
                    int i6 = az7Var2.p1;
                    v76Var.w0 = j76Var;
                    v76Var.s0.b(i6, j76Var, false);
                    v76Var.m();
                    az7Var2.a0(v76Var);
                    break;
                } else {
                    az7Var2.a0(az7Var2.f0(j76Var));
                    break;
                }
            case 18:
                m88 m88Var = (m88) obj3;
                yg1 yg1Var = (yg1) obj;
                m88Var.t3 = yg1Var;
                o56.o1(new qu0(m88Var, b2), (TL_stories.TL_premium_boostsStatus) obj2, yg1Var, m88Var.l1, true);
                cfb cfbVar = m88Var.t0;
                if (cfbVar != null) {
                    cfbVar.k1 = false;
                    cfbVar.U();
                    break;
                }
                break;
            case 19:
                lk8 lk8Var = (lk8) obj3;
                e eVar = (e) obj2;
                Long l = (Long) obj;
                Bundle bundle2 = new Bundle();
                if (l.longValue() >= 0) {
                    bundle2.putLong("user_id", l.longValue());
                } else {
                    bundle2.putLong("chat_id", -l.longValue());
                }
                eVar.presentFragment(new ProfileActivity(bundle2, null));
                lk8Var.b(false);
                break;
            case 20:
                ProfileActivity profileActivity = (ProfileActivity) obj3;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj2;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) obj;
                RectF rectF = ProfileActivity.Z6;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday;
                TL_account.TL_birthday tL_birthday2 = userFull.birthday;
                userFull.flags2 |= 32;
                userFull.birthday = tL_birthday;
                profileActivity.getMessagesController().j2();
                profileActivity.getConnectionsManager().sendRequest(updatebirthday, new qp8(profileActivity, userFull, tL_birthday2, b3), 1024);
                break;
            case 21:
                ProfileActivity profileActivity2 = (ProfileActivity) obj3;
                RectF rectF2 = ProfileActivity.Z6;
                profileActivity2.getClass();
                ((hd) obj2).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    jeb D = jeb.D(profileActivity2.getParentActivity(), profileActivity2.getCurrentAccount());
                    long a2 = profileActivity2.a();
                    D.O = a2;
                    zdb zdbVar = D.d1;
                    if (zdbVar != null) {
                        zdbVar.setDialogId(a2);
                    }
                    D.R(null);
                    break;
                }
                break;
            case 22:
                qu8 qu8Var = (qu8) obj3;
                String str4 = (String) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                TLRPC.Document j2 = y3a.j(tL_messages_stickerSet2, str4);
                if (j2 == null) {
                    StringBuilder p = km8.p("couldn't find ", str4, " sticker in EmojiAnimations");
                    String[] strArr = tu8.s;
                    yc4.d(p.toString());
                    break;
                } else {
                    su8 su8Var = new su8(null);
                    qu8Var.c = su8Var;
                    qu8Var.e.add(su8Var);
                    int f2 = cw3.f();
                    qu8Var.c.M(0);
                    su8 su8Var2 = qu8Var.c;
                    String str5 = f2 + "_" + f2 + "_precache";
                    om8 om8Var = new om8(qu8Var, (byte) 13);
                    su8Var2.getClass();
                    su8Var2.h1 = new ru8(new Runnable[]{om8Var});
                    su8Var2.d0(io5.b(j2), str5, null, null, tL_messages_stickerSet2, 0);
                    qu8Var.c.I();
                    qu8Var.g[1] = true;
                    qu8Var.a();
                    break;
                }
            case 23:
                pia piaVar = (pia) obj3;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj2;
                String str6 = (String) obj;
                mza mzaVar = piaVar.e;
                int i7 = tL_starGiftCollection.collection_id;
                mzaVar.getClass();
                TL_stars.updateStarGiftCollection updatestargiftcollection = new TL_stars.updateStarGiftCollection();
                int i8 = mzaVar.a;
                updatestargiftcollection.peer = ce7.s1(i8).j1(mzaVar.b);
                updatestargiftcollection.collection_id = i7;
                updatestargiftcollection.flags |= 1;
                updatestargiftcollection.title = str6;
                ConnectionsManager.getInstance(i8).sendRequest(updatestargiftcollection, null);
                tL_starGiftCollection.title = str6;
                piaVar.f(true);
                break;
            case 24:
                n29 n29Var = (n29) obj3;
                k29 k29Var = (k29) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (!k29Var.G && k29Var.e == null) {
                    n29Var.E0(k29Var, bitmap2);
                    break;
                }
                break;
            case 25:
                ((bm0) obj3).a((HashSet) obj2);
                break;
            case 26:
                mi9 mi9Var = (mi9) obj3;
                Object obj4 = (sm6) obj2;
                String str7 = (String) obj;
                if (!TextUtils.isEmpty(str7)) {
                    Editable text = mi9Var.getText();
                    int spanStart = text.getSpanStart(obj4);
                    int spanEnd = text.getSpanEnd(obj4);
                    if (spanStart >= 0 && spanEnd >= 0 && (a = sm6.a(str7, mi9Var.getCurrentTextColor(), gl.M(kha.S0 + 4))) != null) {
                        boolean z3 = mi9Var.n2;
                        if (z3) {
                            mi9Var.setLocked(false);
                        }
                        SpannableString spannableString = new SpannableString(" ");
                        spannableString.setSpan(a, 0, 1, 33);
                        int max2 = Math.max(0, Math.min(spanStart, mi9Var.length()));
                        text.replace(max2, Math.max(max2, Math.min(spanEnd, mi9Var.length())), spannableString);
                        mi9Var.setSelection(Math.min(max2 + 1, mi9Var.length()));
                        if (z3) {
                            mi9Var.setLocked(true);
                            break;
                        }
                    }
                }
                break;
            case 27:
                gj9 gj9Var = (gj9) obj3;
                TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) obj2;
                String str8 = (String) obj;
                if (pageblockmath != null) {
                    pageblockmath.source = str8;
                    gj9Var.Q.g3.O(false);
                    break;
                } else {
                    TL_iv.pageBlockMath pageblockmath2 = new TL_iv.pageBlockMath();
                    pageblockmath2.source = str8;
                    gj9Var.Q.Q1(pageblockmath2);
                    break;
                }
            case 28:
                xk9 xk9Var = (xk9) obj3;
                TL_iv.pageBlockMath pageblockmath3 = (TL_iv.pageBlockMath) obj2;
                String str9 = (String) obj;
                xk9Var.getClass();
                if (!TextUtils.equals(str9, pageblockmath3.source)) {
                    kj9 kj9Var = xk9Var.R3;
                    if (kj9Var != null) {
                        kj9Var.d();
                    }
                    pageblockmath3.source = str9;
                    xk9Var.g3.O(false);
                    kj9 kj9Var2 = xk9Var.R3;
                    if (kj9Var2 != null) {
                        kj9Var2.h();
                    }
                    xk9Var.p3.onContentChanged();
                    break;
                }
                break;
            default:
                st9 st9Var = (st9) obj3;
                mg8 mg8Var2 = (mg8) obj2;
                SurfaceTexture surfaceTexture2 = (SurfaceTexture) obj;
                if (mg8Var2 != null) {
                    mg8Var2.a();
                }
                if (surfaceTexture2 != null) {
                    surfaceTexture2.release();
                }
                st9Var.a();
                break;
        }
    }
}
