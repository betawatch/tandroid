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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class j75 implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ j75(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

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
    @Override // mkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        TLRPC.Document document;
        boolean z;
        AnimatorSet animatorSet;
        ArrayList arrayList;
        int i;
        dq6 a;
        byte b = this.a;
        byte b2 = 3;
        float f = 1.0f;
        byte b3 = 4;
        int i2 = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                o75 o75Var = (o75) obj3;
                o75Var.k = false;
                yt7.f(o75Var.a).k(yt7.g4, new Object[0]);
                ((t2d) obj2).a((String) obj);
                break;
            case 1:
                ((b75) obj3).close();
                ((j75) obj2).a((String) obj);
                break;
            case 2:
                ul.e3(new ei4(obj3, obj2, obj, (byte) 13));
                break;
            case 3:
                ((h95) obj3).h = false;
                ((n85) obj2).a(null, (String) obj);
                break;
            case 4:
                ((b75) obj3).close();
                ((yt) obj2).a((String) obj);
                break;
            case 5:
                ((b75) obj3).close();
                ((yt) obj2).a((String) obj);
                break;
            case 6:
                gd5 gd5Var = (gd5) obj3;
                ((vb) obj2).setVisibility(0);
                gd5Var.c = (Bitmap) obj;
                Paint paint = new Paint(1);
                gd5Var.d = paint;
                Bitmap bitmap = gd5Var.c;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                gd5Var.e = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                ul.i(colorMatrix, svb.I.o() ? 0.05f : 0.25f);
                ul.h(colorMatrix, svb.I.o() ? -0.02f : -0.04f);
                gd5Var.d.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            case 7:
                sa6 sa6Var = (sa6) obj3;
                TLRPC.User[] userArr = (TLRPC.User[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                sa6Var.c();
                if (user != null) {
                    long j = userArr[0].id;
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    sa6Var.u(new ra6(bundle, user, userArr, j), false);
                    break;
                }
                break;
            case 8:
                el8 el8Var = (el8) obj3;
                te6 te6Var = (te6) obj2;
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                if (el8Var != null) {
                    el8Var.a();
                }
                if (te6Var != null) {
                    te6Var.c(surfaceTexture);
                    break;
                } else if (surfaceTexture != null) {
                    surfaceTexture.release();
                    break;
                }
                break;
            case 9:
                in7 in7Var = (in7) obj3;
                String str = (String) obj2;
                List<TLRPC.User> list = (List) obj;
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = in7Var.W1;
                arrayList2.clear();
                if (list != null) {
                    for (TLRPC.User user2 : list) {
                        if (user2 != null && !hashSet.contains(Long.valueOf(user2.id)) && in7Var.T0(user2)) {
                            arrayList2.add(user2);
                            hashSet.add(Long.valueOf(user2.id));
                        }
                    }
                }
                Boolean bool = in7Var.i2;
                if (bool == null || !bool.booleanValue()) {
                    in7Var.W0(true, true);
                    break;
                } else {
                    j75 j75Var = new j75(in7Var, hashSet, (byte) 10);
                    qh7 s1 = qh7.s1(uic.t0);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(uic.t0);
                    if (str == null || str.isEmpty()) {
                        ul.e3(new k00(j75Var, (byte) 19));
                    } else {
                        TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                        tL_contacts_search.q = str;
                        tL_contacts_search.limit = 50;
                        i2 = connectionsManager.sendRequest(tL_contacts_search, new dm(s1, j75Var, b2));
                    }
                    in7Var.d2 = i2;
                    break;
                }
                break;
            case 10:
                in7 in7Var2 = (in7) obj3;
                HashSet hashSet2 = (HashSet) obj2;
                List<TLRPC.User> list2 = (List) obj;
                if (list2 != null) {
                    for (TLRPC.User user3 : list2) {
                        if (user3 != null && !hashSet2.contains(Long.valueOf(user3.id)) && in7Var2.T0(user3)) {
                            in7Var2.W1.add(user3);
                            hashSet2.add(Long.valueOf(user3.id));
                        }
                    }
                }
                in7Var2.W0(true, true);
                break;
            case 11:
                kq7 kq7Var = (kq7) obj3;
                String str2 = (String) obj2;
                TLRPC.User user4 = (TLRPC.User) obj;
                if (user4 == null) {
                    kq7Var.G1.setImageDrawable(null);
                    kq7Var.p1.setText(ul.G2(ul.P2(fg6.M0(2131748022, null), -1, 0, new sj7(kq7Var, str2, b2), null), true, ul.M(2.6666667f), ul.M(1.0f)));
                } else {
                    Drawable mutate = kq7Var.getContext().getResources().getDrawable(R.drawable.msg_text_check).mutate();
                    qwb.x(kq7Var.G1, mutate, svb.v6, kq7Var.H0, PorterDuff.Mode.SRC_IN);
                    kq7Var.G1.setImageDrawable(mutate);
                    boolean z2 = user4.contact;
                    db6 db6Var = kq7Var.p1;
                    if (z2) {
                        db6Var.setText(ul.G2(ul.P2(fg6.M0(2131748023, null), -1, 0, new sj7(kq7Var, user4, b3), null), true, ul.M(2.6666667f), ul.M(1.0f)));
                    } else {
                        db6Var.setText(fg6.M0(2131748021, null));
                    }
                }
                kq7Var.D0(false);
                break;
            case 12:
                ArrayList arrayList3 = (ArrayList) obj3;
                gf0[] gf0VarArr = (gf0[]) obj2;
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
                            gf0VarArr[i3].k(sr5.b(document), "40_40", sr5.c(df4.x(document.thumbs, 40, false, null, false), document), "40_40", yx3.f(str3), null);
                        }
                    }
                    break;
                }
                break;
            case 13:
                ((String[]) obj3)[0] = (String) obj;
                ((gx7) obj2).run();
                break;
            case 14:
                wz7.w((TL_stars.TL_starGiftUnique) obj3, fg6.a0(null, null, ((Boolean) obj).booleanValue() ? 2131749464 : 2131749574, (String) obj2));
                break;
            case 15:
                ((i08) obj3).g0((View) obj2, (String) obj);
                break;
            case 16:
                oib oibVar = (oib) obj3;
                jjb jjbVar = (jjb) obj2;
                int max = Math.max(0, Math.max(((Integer) obj).intValue() - jjbVar.getBottomPadding2(), oibVar.X1 - jjbVar.getPaddingUnderContainer()));
                oibVar.K();
                if (max > 0) {
                    n64 n64Var = oibVar.j0;
                    if ((n64Var instanceof ktb) && ((ktb) n64Var).getEditText().isFocused()) {
                        z = true;
                        animatorSet = oibVar.n1;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        oibVar.n1 = new AnimatorSet();
                        arrayList = new ArrayList();
                        t38 t38Var = oibVar.D0;
                        Property property = View.TRANSLATION_Y;
                        arrayList.add(ObjectAnimator.ofFloat(t38Var, (Property<t38, Float>) property, max <= 0 ? Math.min(0.0f, ((-max) / 2.0f) - ul.M(8.0f)) : 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(oibVar.t0, (Property<m38, Float>) property, max <= 0 ? Math.min(0, ul.M(40.0f) + (-max)) : 0));
                        h7 h7Var = oibVar.w0;
                        Property property2 = View.ALPHA;
                        arrayList.add(ObjectAnimator.ofFloat(h7Var, (Property<h7, Float>) property2, !z ? 0.0f : 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(oibVar.b0, (Property<u18, Float>) property2, (z || oibVar.b1) ? 1.0f : 0.0f));
                        p18 p18Var = oibVar.a0;
                        if (z && !oibVar.b1) {
                            f = 0.0f;
                        }
                        arrayList.add(ObjectAnimator.ofFloat(p18Var, (Property<p18, Float>) property2, f));
                        oibVar.N0();
                        oibVar.n1.playTogether(arrayList);
                        AnimatorSet animatorSet2 = oibVar.n1;
                        if (z) {
                            animatorSet2.setDuration(350L);
                            oibVar.n1.setInterpolator(n63.h);
                        } else {
                            animatorSet2.setDuration(250L);
                            oibVar.n1.setInterpolator(jb.w);
                        }
                        oibVar.n1.start();
                        for (i = 0; i < arrayList.size(); i++) {
                            ((Animator) arrayList.get(i)).setDuration(z ? 350L : 250L);
                            ((Animator) arrayList.get(i)).setInterpolator(z ? n63.h : jb.w);
                            ((Animator) arrayList.get(i)).start();
                        }
                        if (!z) {
                            oibVar.J0(false);
                        }
                        if (oibVar.H1 != z) {
                            oibVar.W();
                        }
                        oibVar.H1 = z;
                        break;
                    }
                }
                z = false;
                animatorSet = oibVar.n1;
                if (animatorSet != null) {
                }
                oibVar.n1 = new AnimatorSet();
                arrayList = new ArrayList();
                t38 t38Var2 = oibVar.D0;
                Property property3 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(t38Var2, (Property<t38, Float>) property3, max <= 0 ? Math.min(0.0f, ((-max) / 2.0f) - ul.M(8.0f)) : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(oibVar.t0, (Property<m38, Float>) property3, max <= 0 ? Math.min(0, ul.M(40.0f) + (-max)) : 0));
                h7 h7Var2 = oibVar.w0;
                Property property22 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(h7Var2, (Property<h7, Float>) property22, !z ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(oibVar.b0, (Property<u18, Float>) property22, (z || oibVar.b1) ? 1.0f : 0.0f));
                p18 p18Var2 = oibVar.a0;
                if (z) {
                    f = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(p18Var2, (Property<p18, Float>) property22, f));
                oibVar.N0();
                oibVar.n1.playTogether(arrayList);
                AnimatorSet animatorSet22 = oibVar.n1;
                if (z) {
                }
                oibVar.n1.start();
                while (i < arrayList.size()) {
                }
                if (!z) {
                }
                if (oibVar.H1 != z) {
                }
                oibVar.H1 = z;
                break;
            case 17:
                q38 q38Var = (q38) obj3;
                f38 f38Var = (f38) obj2;
                f5d f5dVar = (f5d) obj;
                if (f5dVar != null) {
                    f38Var.dismiss();
                    q38Var.s0(false);
                    q38Var.U(q38Var.g0(f5dVar));
                    break;
                }
                break;
            case 18:
                q38 q38Var2 = (q38) obj3;
                gb6 gb6Var = (gb6) obj2;
                ua6 ua6Var = (ua6) obj;
                if (gb6Var != null) {
                    int i6 = q38Var2.f1;
                    gb6Var.w0 = ua6Var;
                    gb6Var.s0.b(i6, ua6Var, false);
                    gb6Var.m();
                    q38Var2.U(gb6Var);
                    break;
                } else {
                    q38Var2.U(q38Var2.Z(ua6Var));
                    break;
                }
            case 19:
                dd8 dd8Var = (dd8) obj3;
                di1 di1Var = (di1) obj;
                dd8Var.j3 = di1Var;
                z86.i1(new uv0(dd8Var, (byte) 9), (TL_stories.TL_premium_boostsStatus) obj2, di1Var, dd8Var.b1, true);
                dkb dkbVar = dd8Var.j0;
                if (dkbVar != null) {
                    dkbVar.k1 = false;
                    dkbVar.U();
                    break;
                }
                break;
            case 20:
                fp8 fp8Var = (fp8) obj3;
                e eVar = (e) obj2;
                Long l = (Long) obj;
                Bundle bundle2 = new Bundle();
                if (l.longValue() >= 0) {
                    bundle2.putLong("user_id", l.longValue());
                } else {
                    bundle2.putLong("chat_id", -l.longValue());
                }
                eVar.presentFragment(new ProfileActivity(bundle2, null));
                fp8Var.b(false);
                break;
            case 21:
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
                profileActivity.getConnectionsManager().sendRequest(updatebirthday, new ju8(profileActivity, userFull, tL_birthday2, b3), 1024);
                break;
            case 22:
                ProfileActivity profileActivity2 = (ProfileActivity) obj3;
                RectF rectF2 = ProfileActivity.s7;
                profileActivity2.getClass();
                ((wd) obj2).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    kjb D = kjb.D(profileActivity2.getParentActivity(), profileActivity2.getCurrentAccount());
                    long a2 = profileActivity2.a();
                    D.O = a2;
                    ajb ajbVar = D.d1;
                    if (ajbVar != null) {
                        ajbVar.setDialogId(a2);
                    }
                    D.R(null);
                    break;
                }
                break;
            case 23:
                mz8 mz8Var = (mz8) obj3;
                String str4 = (String) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                TLRPC.Document j2 = r8a.j(tL_messages_stickerSet2, str4);
                if (j2 == null) {
                    StringBuilder p = er8.p("couldn't find ", str4, " sticker in EmojiAnimations");
                    String[] strArr = pz8.s;
                    if4.d(p.toString());
                    break;
                } else {
                    oz8 oz8Var = new oz8(null);
                    mz8Var.c = oz8Var;
                    mz8Var.e.add(oz8Var);
                    int f2 = cy3.f();
                    mz8Var.c.M(0);
                    oz8 oz8Var2 = mz8Var.c;
                    String str5 = f2 + "_" + f2 + "_precache";
                    dk8 dk8Var = new dk8(mz8Var, (byte) 21);
                    oz8Var2.getClass();
                    oz8Var2.h1 = new nz8(new Runnable[]{dk8Var});
                    oz8Var2.d0(sr5.b(j2), str5, null, null, tL_messages_stickerSet2, 0);
                    mz8Var.c.I();
                    mz8Var.g[1] = true;
                    mz8Var.a();
                    break;
                }
            case 24:
                mna mnaVar = (mna) obj3;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj2;
                String str6 = (String) obj;
                n4b n4bVar = mnaVar.e;
                int i7 = tL_starGiftCollection.collection_id;
                n4bVar.getClass();
                TL_stars.updateStarGiftCollection updatestargiftcollection = new TL_stars.updateStarGiftCollection();
                int i8 = n4bVar.a;
                updatestargiftcollection.peer = qh7.s1(i8).j1(n4bVar.b);
                updatestargiftcollection.collection_id = i7;
                updatestargiftcollection.flags |= 1;
                updatestargiftcollection.title = str6;
                ConnectionsManager.getInstance(i8).sendRequest(updatestargiftcollection, null);
                tL_starGiftCollection.title = str6;
                mnaVar.f(true);
                break;
            case 25:
                i79 i79Var = (i79) obj3;
                f79 f79Var = (f79) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (!f79Var.G && f79Var.e == null) {
                    i79Var.E0(f79Var, bitmap2);
                    break;
                }
                break;
            case 26:
                ((en0) obj3).a((HashSet) obj2);
                break;
            case 27:
                en9 en9Var = (en9) obj3;
                dq6 dq6Var = (dq6) obj2;
                String str7 = (String) obj;
                if (!TextUtils.isEmpty(str7)) {
                    Editable text = en9Var.getText();
                    int spanStart = text.getSpanStart(dq6Var);
                    int spanEnd = text.getSpanEnd(dq6Var);
                    if (spanStart >= 0 && spanEnd >= 0 && (a = dq6.a(str7, en9Var.getCurrentTextColor(), ul.M(fma.R0 + 4))) != null) {
                        boolean z3 = en9Var.n2;
                        if (z3) {
                            en9Var.setLocked(false);
                        }
                        SpannableString spannableString = new SpannableString(" ");
                        spannableString.setSpan(a, 0, 1, 33);
                        int max2 = Math.max(0, Math.min(spanStart, en9Var.length()));
                        text.replace(max2, Math.max(max2, Math.min(spanEnd, en9Var.length())), spannableString);
                        en9Var.setSelection(Math.min(max2 + 1, en9Var.length()));
                        if (z3) {
                            en9Var.setLocked(true);
                            break;
                        }
                    }
                }
                break;
            case 28:
                yn9 yn9Var = (yn9) obj3;
                TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) obj2;
                String str8 = (String) obj;
                if (pageblockmath != null) {
                    pageblockmath.source = str8;
                    yn9Var.Q.h3.O(false);
                    break;
                } else {
                    TL_iv.pageBlockMath pageblockmath2 = new TL_iv.pageBlockMath();
                    pageblockmath2.source = str8;
                    yn9Var.Q.U1(pageblockmath2);
                    break;
                }
            default:
                op9 op9Var = (op9) obj3;
                TL_iv.pageBlockMath pageblockmath3 = (TL_iv.pageBlockMath) obj2;
                String str9 = (String) obj;
                op9Var.getClass();
                if (!TextUtils.equals(str9, pageblockmath3.source)) {
                    co9 co9Var = op9Var.S3;
                    if (co9Var != null) {
                        co9Var.d();
                    }
                    pageblockmath3.source = str9;
                    op9Var.h3.O(false);
                    co9 co9Var2 = op9Var.S3;
                    if (co9Var2 != null) {
                        co9Var2.h();
                    }
                    op9Var.q3.onContentChanged();
                    break;
                }
                break;
        }
    }
}
