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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u75 implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ u75(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x030e  */
    @Override // glc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        TLRPC.Document document;
        boolean z;
        AnimatorSet animatorSet;
        ArrayList arrayList;
        int i;
        kr6 a;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 6;
        float f = 1.0f;
        byte b4 = 4;
        int i2 = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                c cVar = (c) obj3;
                z1d z1dVar = (z1d) obj2;
                String str = (String) obj;
                if (str != null) {
                    c.m("disableBackupWithoutUpdatingPhrase: ".concat(str));
                    z1dVar.a(str);
                    break;
                } else {
                    c.S("sending disableBackup to server");
                    d98.a(cVar.a, new vb(b3), null, null, null, new yp0(cVar, z1dVar, b2), true, true, new o54((ok4) null, (j75) null));
                    break;
                }
            case 1:
                t85 t85Var = (t85) obj3;
                t85Var.k = false;
                dv7.f(t85Var.a).k(dv7.g4, new Object[0]);
                ((o3d) obj2).a((String) obj);
                break;
            case 2:
                ((h85) obj3).close();
                ((u75) obj2).a((String) obj);
                break;
            case 3:
                bm.f3(new ii4(obj3, obj2, obj, (byte) 12));
                break;
            case 4:
                ((ma5) obj3).h = false;
                ((s95) obj2).a(null, (String) obj);
                break;
            case 5:
                ((h85) obj3).close();
                ((rd) obj2).a((String) obj);
                break;
            case 6:
                ((h85) obj3).close();
                ((rd) obj2).a((String) obj);
                break;
            case 7:
                ke5 ke5Var = (ke5) obj3;
                ((wb) obj2).setVisibility(0);
                ke5Var.c = (Bitmap) obj;
                Paint paint = new Paint(1);
                ke5Var.d = paint;
                Bitmap bitmap = ke5Var.c;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                ke5Var.e = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                bm.i(colorMatrix, nwb.I.o() ? 0.05f : 0.25f);
                bm.h(colorMatrix, nwb.I.o() ? -0.02f : -0.04f);
                ke5Var.d.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            case 8:
                xb6 xb6Var = (xb6) obj3;
                TLRPC.User[] userArr = (TLRPC.User[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                xb6Var.c();
                if (user != null) {
                    long j = userArr[0].id;
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    xb6Var.u(new wb6(bundle, user, userArr, j), false);
                    break;
                }
                break;
            case 9:
                lm8 lm8Var = (lm8) obj3;
                yf6 yf6Var = (yf6) obj2;
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                if (lm8Var != null) {
                    lm8Var.a();
                }
                if (yf6Var != null) {
                    yf6Var.c(surfaceTexture);
                    break;
                } else if (surfaceTexture != null) {
                    surfaceTexture.release();
                    break;
                }
                break;
            case 10:
                po7 po7Var = (po7) obj3;
                String str2 = (String) obj2;
                List<TLRPC.User> list = (List) obj;
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = po7Var.W1;
                arrayList2.clear();
                if (list != null) {
                    for (TLRPC.User user2 : list) {
                        if (user2 != null && !hashSet.contains(Long.valueOf(user2.id)) && po7Var.T0(user2)) {
                            arrayList2.add(user2);
                            hashSet.add(Long.valueOf(user2.id));
                        }
                    }
                }
                Boolean bool = po7Var.i2;
                if (bool == null || !bool.booleanValue()) {
                    po7Var.W0(true, true);
                    break;
                } else {
                    u75 u75Var = new u75(po7Var, hashSet, (byte) 11);
                    xi7 s1 = xi7.s1(njc.t0);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(njc.t0);
                    if (str2 == null || str2.isEmpty()) {
                        bm.f3(new bz(u75Var, (byte) 21));
                    } else {
                        TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                        tL_contacts_search.q = str2;
                        tL_contacts_search.limit = 50;
                        i2 = connectionsManager.sendRequest(tL_contacts_search, new km(s1, u75Var, b2));
                    }
                    po7Var.d2 = i2;
                    break;
                }
                break;
            case 11:
                po7 po7Var2 = (po7) obj3;
                HashSet hashSet2 = (HashSet) obj2;
                List<TLRPC.User> list2 = (List) obj;
                if (list2 != null) {
                    for (TLRPC.User user3 : list2) {
                        if (user3 != null && !hashSet2.contains(Long.valueOf(user3.id)) && po7Var2.T0(user3)) {
                            po7Var2.W1.add(user3);
                            hashSet2.add(Long.valueOf(user3.id));
                        }
                    }
                }
                po7Var2.W0(true, true);
                break;
            case 12:
                sr7 sr7Var = (sr7) obj3;
                String str3 = (String) obj2;
                TLRPC.User user4 = (TLRPC.User) obj;
                if (user4 == null) {
                    sr7Var.G1.setImageDrawable(null);
                    sr7Var.p1.setText(bm.H2(bm.Q2(kh6.M0(2131748013, null), -1, 0, new sk7(sr7Var, str3, b3), null), true, bm.M(2.6666667f), bm.M(1.0f)));
                } else {
                    Drawable mutate = sr7Var.getContext().getResources().getDrawable(R.drawable.msg_text_check).mutate();
                    lxb.x(sr7Var.G1, mutate, nwb.v6, sr7Var.H0, PorterDuff.Mode.SRC_IN);
                    sr7Var.G1.setImageDrawable(mutate);
                    boolean z2 = user4.contact;
                    ic6 ic6Var = sr7Var.p1;
                    if (z2) {
                        ic6Var.setText(bm.H2(bm.Q2(kh6.M0(2131748014, null), -1, 0, new sk7(sr7Var, user4, (byte) 7), null), true, bm.M(2.6666667f), bm.M(1.0f)));
                    } else {
                        ic6Var.setText(kh6.M0(2131748012, null));
                    }
                }
                sr7Var.D0(false);
                break;
            case 13:
                ArrayList arrayList3 = (ArrayList) obj3;
                lf0[] lf0VarArr = (lf0[]) obj2;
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
                            lf0VarArr[i3].k(ws5.b(document), "40_40", ws5.c(hf4.x(document.thumbs, 40, false, null, false), document), "40_40", dy3.f(str4), null);
                        }
                    }
                    break;
                }
                break;
            case 14:
                ((String[]) obj3)[0] = (String) obj;
                ((ly7) obj2).run();
                break;
            case 15:
                b18.w((TL_stars.TL_starGiftUnique) obj3, kh6.a0(null, null, ((Boolean) obj).booleanValue() ? 2131749455 : 2131749565, (String) obj2));
                break;
            case 16:
                ((n18) obj3).g0((View) obj2, (String) obj);
                break;
            case 17:
                kjb kjbVar = (kjb) obj3;
                fkb fkbVar = (fkb) obj2;
                int max = Math.max(0, Math.max(((Integer) obj).intValue() - fkbVar.getBottomPadding2(), kjbVar.X1 - fkbVar.getPaddingUnderContainer()));
                kjbVar.K();
                if (max > 0) {
                    r64 r64Var = kjbVar.j0;
                    if ((r64Var instanceof gub) && ((gub) r64Var).getEditText().isFocused()) {
                        z = true;
                        animatorSet = kjbVar.n1;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        kjbVar.n1 = new AnimatorSet();
                        arrayList = new ArrayList();
                        b58 b58Var = kjbVar.D0;
                        Property property = View.TRANSLATION_Y;
                        arrayList.add(ObjectAnimator.ofFloat(b58Var, (Property<b58, Float>) property, max <= 0 ? Math.min(0.0f, ((-max) / 2.0f) - bm.M(8.0f)) : 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(kjbVar.t0, (Property<t48, Float>) property, max <= 0 ? Math.min(0, bm.M(40.0f) + (-max)) : 0));
                        h7 h7Var = kjbVar.w0;
                        Property property2 = View.ALPHA;
                        arrayList.add(ObjectAnimator.ofFloat(h7Var, (Property<h7, Float>) property2, !z ? 0.0f : 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(kjbVar.b0, (Property<a38, Float>) property2, (z || kjbVar.b1) ? 1.0f : 0.0f));
                        v28 v28Var = kjbVar.a0;
                        if (z && !kjbVar.b1) {
                            f = 0.0f;
                        }
                        arrayList.add(ObjectAnimator.ofFloat(v28Var, (Property<v28, Float>) property2, f));
                        kjbVar.N0();
                        kjbVar.n1.playTogether(arrayList);
                        AnimatorSet animatorSet2 = kjbVar.n1;
                        if (z) {
                            animatorSet2.setDuration(350L);
                            kjbVar.n1.setInterpolator(t63.h);
                        } else {
                            animatorSet2.setDuration(250L);
                            kjbVar.n1.setInterpolator(kb.w);
                        }
                        kjbVar.n1.start();
                        for (i = 0; i < arrayList.size(); i++) {
                            ((Animator) arrayList.get(i)).setDuration(z ? 350L : 250L);
                            ((Animator) arrayList.get(i)).setInterpolator(z ? t63.h : kb.w);
                            ((Animator) arrayList.get(i)).start();
                        }
                        if (!z) {
                            kjbVar.J0(false);
                        }
                        if (kjbVar.H1 != z) {
                            kjbVar.W();
                        }
                        kjbVar.H1 = z;
                        break;
                    }
                }
                z = false;
                animatorSet = kjbVar.n1;
                if (animatorSet != null) {
                }
                kjbVar.n1 = new AnimatorSet();
                arrayList = new ArrayList();
                b58 b58Var2 = kjbVar.D0;
                Property property3 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(b58Var2, (Property<b58, Float>) property3, max <= 0 ? Math.min(0.0f, ((-max) / 2.0f) - bm.M(8.0f)) : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(kjbVar.t0, (Property<t48, Float>) property3, max <= 0 ? Math.min(0, bm.M(40.0f) + (-max)) : 0));
                h7 h7Var2 = kjbVar.w0;
                Property property22 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(h7Var2, (Property<h7, Float>) property22, !z ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(kjbVar.b0, (Property<a38, Float>) property22, (z || kjbVar.b1) ? 1.0f : 0.0f));
                v28 v28Var2 = kjbVar.a0;
                if (z) {
                    f = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(v28Var2, (Property<v28, Float>) property22, f));
                kjbVar.N0();
                kjbVar.n1.playTogether(arrayList);
                AnimatorSet animatorSet22 = kjbVar.n1;
                if (z) {
                }
                kjbVar.n1.start();
                while (i < arrayList.size()) {
                }
                if (!z) {
                }
                if (kjbVar.H1 != z) {
                }
                kjbVar.H1 = z;
                break;
            case 18:
                y48 y48Var = (y48) obj3;
                m48 m48Var = (m48) obj2;
                a6d a6dVar = (a6d) obj;
                if (a6dVar != null) {
                    m48Var.dismiss();
                    y48Var.s0(false);
                    y48Var.U(y48Var.g0(a6dVar));
                    break;
                }
                break;
            case 19:
                y48 y48Var2 = (y48) obj3;
                lc6 lc6Var = (lc6) obj2;
                zb6 zb6Var = (zb6) obj;
                if (lc6Var != null) {
                    int i6 = y48Var2.f1;
                    lc6Var.w0 = zb6Var;
                    lc6Var.s0.b(i6, zb6Var, false);
                    lc6Var.m();
                    y48Var2.U(lc6Var);
                    break;
                } else {
                    y48Var2.U(y48Var2.Z(zb6Var));
                    break;
                }
            case 20:
                ie8 ie8Var = (ie8) obj3;
                hi1 hi1Var = (hi1) obj;
                ie8Var.j3 = hi1Var;
                fa6.i1(new zv0(ie8Var, (byte) 9), (TL_stories.TL_premium_boostsStatus) obj2, hi1Var, ie8Var.b1, true);
                zkb zkbVar = ie8Var.j0;
                if (zkbVar != null) {
                    zkbVar.k1 = false;
                    zkbVar.U();
                    break;
                }
                break;
            case 21:
                kq8 kq8Var = (kq8) obj3;
                e eVar = (e) obj2;
                Long l = (Long) obj;
                Bundle bundle2 = new Bundle();
                if (l.longValue() >= 0) {
                    bundle2.putLong("user_id", l.longValue());
                } else {
                    bundle2.putLong("chat_id", -l.longValue());
                }
                eVar.presentFragment(new ProfileActivity(bundle2, null));
                kq8Var.b(false);
                break;
            case 22:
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
                profileActivity.getConnectionsManager().sendRequest(updatebirthday, new ov8(profileActivity, userFull, tL_birthday2, b4), 1024);
                break;
            case 23:
                ProfileActivity profileActivity2 = (ProfileActivity) obj3;
                RectF rectF2 = ProfileActivity.s7;
                profileActivity2.getClass();
                ((de) obj2).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    gkb D = gkb.D(profileActivity2.getParentActivity(), profileActivity2.getCurrentAccount());
                    long a2 = profileActivity2.a();
                    D.O = a2;
                    wjb wjbVar = D.d1;
                    if (wjbVar != null) {
                        wjbVar.setDialogId(a2);
                    }
                    D.R(null);
                    break;
                }
                break;
            case 24:
                u09 u09Var = (u09) obj3;
                String str5 = (String) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                TLRPC.Document j2 = m9a.j(tL_messages_stickerSet2, str5);
                if (j2 == null) {
                    StringBuilder p = js8.p("couldn't find ", str5, " sticker in EmojiAnimations");
                    String[] strArr = x09.s;
                    mf4.d(p.toString());
                    break;
                } else {
                    w09 w09Var = new w09(null);
                    u09Var.c = w09Var;
                    u09Var.e.add(w09Var);
                    int f2 = hy3.f();
                    u09Var.c.M(0);
                    w09 w09Var2 = u09Var.c;
                    String str6 = f2 + "_" + f2 + "_precache";
                    mk8 mk8Var = new mk8(u09Var, (byte) 26);
                    w09Var2.getClass();
                    w09Var2.h1 = new v09(new Runnable[]{mk8Var});
                    w09Var2.d0(ws5.b(j2), str6, null, null, tL_messages_stickerSet2, 0);
                    u09Var.c.I();
                    u09Var.g[1] = true;
                    u09Var.a();
                    break;
                }
            case 25:
                goa goaVar = (goa) obj3;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj2;
                String str7 = (String) obj;
                i5b i5bVar = goaVar.e;
                int i7 = tL_starGiftCollection.collection_id;
                i5bVar.getClass();
                TL_stars.updateStarGiftCollection updatestargiftcollection = new TL_stars.updateStarGiftCollection();
                int i8 = i5bVar.a;
                updatestargiftcollection.peer = xi7.s1(i8).j1(i5bVar.b);
                updatestargiftcollection.collection_id = i7;
                updatestargiftcollection.flags |= 1;
                updatestargiftcollection.title = str7;
                ConnectionsManager.getInstance(i8).sendRequest(updatestargiftcollection, null);
                tL_starGiftCollection.title = str7;
                goaVar.f(true);
                break;
            case 26:
                o89 o89Var = (o89) obj3;
                l89 l89Var = (l89) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (!l89Var.G && l89Var.e == null) {
                    o89Var.E0(l89Var, bitmap2);
                    break;
                }
                break;
            case 27:
                ((jn0) obj3).a((HashSet) obj2);
                break;
            case 28:
                yn9 yn9Var = (yn9) obj3;
                kr6 kr6Var = (kr6) obj2;
                String str8 = (String) obj;
                if (!TextUtils.isEmpty(str8)) {
                    Editable text = yn9Var.getText();
                    int spanStart = text.getSpanStart(kr6Var);
                    int spanEnd = text.getSpanEnd(kr6Var);
                    if (spanStart >= 0 && spanEnd >= 0 && (a = kr6.a(str8, yn9Var.getCurrentTextColor(), bm.M(bna.R0 + 4))) != null) {
                        boolean z3 = yn9Var.n2;
                        if (z3) {
                            yn9Var.setLocked(false);
                        }
                        SpannableString spannableString = new SpannableString(" ");
                        spannableString.setSpan(a, 0, 1, 33);
                        int max2 = Math.max(0, Math.min(spanStart, yn9Var.length()));
                        text.replace(max2, Math.max(max2, Math.min(spanEnd, yn9Var.length())), spannableString);
                        yn9Var.setSelection(Math.min(max2 + 1, yn9Var.length()));
                        if (z3) {
                            yn9Var.setLocked(true);
                            break;
                        }
                    }
                }
                break;
            default:
                so9 so9Var = (so9) obj3;
                TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) obj2;
                String str9 = (String) obj;
                if (pageblockmath != null) {
                    pageblockmath.source = str9;
                    so9Var.Q.h3.O(false);
                    break;
                } else {
                    TL_iv.pageBlockMath pageblockmath2 = new TL_iv.pageBlockMath();
                    pageblockmath2.source = str9;
                    so9Var.Q.U1(pageblockmath2);
                    break;
                }
        }
    }
}
