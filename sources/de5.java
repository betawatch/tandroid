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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class de5 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ de5(c cVar, ne5 ne5Var, mye myeVar) {
        this.a = (byte) 1;
        this.b = ne5Var;
        this.c = myeVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02cd  */
    @Override // ege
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
        int i2 = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((c) obj3).q.put((TL_wallet.walletTransaction) obj, (ege) obj2);
                break;
            case 1:
                ne5 ne5Var = (ne5) obj3;
                mye myeVar = (mye) obj2;
                String str = (String) obj;
                if (str != null) {
                    ne5Var.close();
                    c.o("prepare disable backup, failed to save secret phrase to local storage: ".concat(str));
                    myeVar.a(null, str);
                    break;
                } else {
                    c.V("prepare disable backup: done!");
                    myeVar.a(ne5Var, null);
                    break;
                }
            case 2:
                c cVar = (c) obj3;
                oye oyeVar = (oye) obj2;
                String str2 = (String) obj;
                if (str2 != null) {
                    c.o("disableBackupWithoutUpdatingPhrase: ".concat(str2));
                    oyeVar.a(str2);
                    break;
                } else {
                    c.V("sending disableBackup to server");
                    zg8.a(cVar.a, new vb((byte) 6), null, null, null, new kr0(cVar, oyeVar, b2), true, true, new w94((kb5) null, (td5) null));
                    break;
                }
            case 3:
                bf5 bf5Var = (bf5) obj3;
                bf5Var.l = false;
                q28.f(bf5Var.a).k(q28.k4, new Object[0]);
                ((a0f) obj2).a((String) obj);
                break;
            case 4:
                an.h3(new in4((qg5) obj3, (dq3) obj2, (String) obj, b3));
                break;
            case 5:
                ((qe5) obj3).close();
                ((de5) obj2).a((String) obj);
                break;
            case 6:
                ((ug5) obj3).h = false;
                ((bg5) obj2).a(null, (String) obj);
                break;
            case 7:
                ((qe5) obj3).close();
                ((ho7) obj2).a((String) obj);
                break;
            case 8:
                ((qe5) obj3).close();
                ((ho7) obj2).a((String) obj);
                break;
            case 9:
                al5 al5Var = (al5) obj3;
                ((wb) obj2).setVisibility(0);
                al5Var.c = (Bitmap) obj;
                Paint paint = new Paint(1);
                al5Var.d = paint;
                Bitmap bitmap = al5Var.c;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                al5Var.e = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                an.i(colorMatrix, fqd.I.o() ? 0.05f : 0.25f);
                an.h(colorMatrix, fqd.I.o() ? -0.02f : -0.04f);
                al5Var.d.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            case 10:
                cj6 cj6Var = (cj6) obj3;
                TLRPC.User[] userArr = (TLRPC.User[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                cj6Var.c();
                if (user != null) {
                    long j = userArr[0].id;
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    cj6Var.v(new bj6(bundle, user, userArr, j), false);
                    break;
                }
                break;
            case 11:
                fu8 fu8Var = (fu8) obj3;
                cn6 cn6Var = (cn6) obj2;
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                if (fu8Var != null) {
                    fu8Var.a();
                }
                if (cn6Var != null) {
                    cn6Var.c(surfaceTexture);
                    break;
                } else if (surfaceTexture != null) {
                    surfaceTexture.release();
                    break;
                }
                break;
            case 12:
                sv7 sv7Var = (sv7) obj3;
                String str3 = (String) obj2;
                List<TLRPC.User> list = (List) obj;
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = sv7Var.Z1;
                arrayList2.clear();
                if (list != null) {
                    for (TLRPC.User user2 : list) {
                        if (user2 != null && !hashSet.contains(Long.valueOf(user2.id)) && sv7Var.U0(user2)) {
                            arrayList2.add(user2);
                            hashSet.add(Long.valueOf(user2.id));
                        }
                    }
                }
                Boolean bool = sv7Var.l2;
                if (bool == null || !bool.booleanValue()) {
                    sv7Var.X0(true, true);
                    break;
                } else {
                    de5 de5Var = new de5(sv7Var, hashSet, b3);
                    wp7 w1 = wp7.w1(aee.w0);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(aee.w0);
                    if (str3 == null || str3.isEmpty()) {
                        an.h3(new f00(de5Var, (byte) 21));
                    } else {
                        g0d g0dVar = new g0d();
                        g0dVar.q = str3;
                        g0dVar.limit = 50;
                        i2 = connectionsManager.sendRequest(g0dVar, new jn(w1, de5Var, b2));
                    }
                    sv7Var.g2 = i2;
                    break;
                }
                break;
            case 13:
                sv7 sv7Var2 = (sv7) obj3;
                HashSet hashSet2 = (HashSet) obj2;
                List<TLRPC.User> list2 = (List) obj;
                if (list2 != null) {
                    for (TLRPC.User user3 : list2) {
                        if (user3 != null && !hashSet2.contains(Long.valueOf(user3.id)) && sv7Var2.U0(user3)) {
                            sv7Var2.Z1.add(user3);
                            hashSet2.add(Long.valueOf(user3.id));
                        }
                    }
                }
                sv7Var2.X0(true, true);
                break;
            case 14:
                dz7 dz7Var = (dz7) obj3;
                String str4 = (String) obj2;
                TLRPC.User user4 = (TLRPC.User) obj;
                if (user4 == null) {
                    dz7Var.J1.setImageDrawable(null);
                    dz7Var.s1.setText(an.J2(an.S2(oo6.M0(2131747912, null), -1, 0, new qq7(dz7Var, str4, (byte) 17), null), true, an.M(2.6666667f), an.M(1.0f)));
                } else {
                    Drawable mutate = dz7Var.getContext().getResources().getDrawable(R.drawable.msg_text_check).mutate();
                    hrd.x(dz7Var.J1, mutate, fqd.p6, dz7Var.K0, PorterDuff.Mode.SRC_IN);
                    dz7Var.J1.setImageDrawable(mutate);
                    boolean z2 = user4.contact;
                    nj6 nj6Var = dz7Var.s1;
                    if (z2) {
                        nj6Var.setText(an.J2(an.S2(oo6.M0(2131747913, null), -1, 0, new qq7(dz7Var, user4, (byte) 18), null), true, an.M(2.6666667f), an.M(1.0f)));
                    } else {
                        nj6Var.setText(oo6.M0(2131747911, null));
                    }
                }
                dz7Var.E0(false);
                break;
            case 15:
                k08 k08Var = (k08) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((qq7) obj2).run();
                if (tL_error != null && "HIDDEN_CHANNELS_LIMIT".equals(tL_error.text) && !k08Var.h) {
                    rw2.v(null, 2131747871, w51.b0(k08Var), R.raw.error, 36);
                    break;
                }
                break;
            case 16:
                ArrayList arrayList3 = (ArrayList) obj3;
                vg0[] vg0VarArr = (vg0[]) obj2;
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
                            vg0VarArr[i3].k(mz5.b(document), "40_40", mz5.c(gk4.y(document.thumbs, 40, false, null, false), document), "40_40", o24.f(str5), null);
                        }
                    }
                    break;
                }
                break;
            case 17:
                ((String[]) obj3)[0] = (String) obj;
                ((y58) obj2).run();
                break;
            case 18:
                w88.x((TL_stars.TL_starGiftUnique) obj3, oo6.a0(null, null, ((Boolean) obj).booleanValue() ? 2131749371 : 2131749484, (String) obj2), null);
                break;
            case 19:
                ((j98) obj3).o0((View) obj2, (String) obj);
                break;
            case 20:
                rtb rtbVar = (rtb) obj3;
                mub mubVar = (mub) obj2;
                int max = Math.max(0, Math.max(((Integer) obj).intValue() - mubVar.getBottomPadding2(), rtbVar.d2 - mubVar.getPaddingUnderContainer()));
                rtbVar.K();
                if (max > 0) {
                    cb4 cb4Var = rtbVar.n0;
                    if ((cb4Var instanceof ynd) && ((ynd) cb4Var).getEditText().isFocused()) {
                        z = true;
                        animatorSet = rtbVar.t1;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        rtbVar.t1 = new AnimatorSet();
                        arrayList = new ArrayList();
                        vc8 vc8Var = rtbVar.H0;
                        Property property = View.TRANSLATION_Y;
                        arrayList.add(ObjectAnimator.ofFloat(vc8Var, (Property<vc8, Float>) property, max <= 0 ? Math.min(0.0f, ((-max) / 2.0f) - an.M(8.0f)) : 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(rtbVar.x0, (Property<bc8, Float>) property, max <= 0 ? Math.min(0, an.M(40.0f) + (-max)) : 0));
                        h7 h7Var = rtbVar.A0;
                        Property property2 = View.ALPHA;
                        arrayList.add(ObjectAnimator.ofFloat(h7Var, (Property<h7, Float>) property2, !z ? 0.0f : 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(rtbVar.f0, (Property<va8, Float>) property2, (z || rtbVar.h1) ? 1.0f : 0.0f));
                        qa8 qa8Var = rtbVar.e0;
                        if (z && !rtbVar.h1) {
                            f = 0.0f;
                        }
                        arrayList.add(ObjectAnimator.ofFloat(qa8Var, (Property<qa8, Float>) property2, f));
                        rtbVar.N0();
                        rtbVar.t1.playTogether(arrayList);
                        AnimatorSet animatorSet2 = rtbVar.t1;
                        if (z) {
                            animatorSet2.setDuration(350L);
                            rtbVar.t1.setInterpolator(c93.h);
                        } else {
                            animatorSet2.setDuration(250L);
                            rtbVar.t1.setInterpolator(kb.w);
                        }
                        rtbVar.t1.start();
                        for (i = 0; i < arrayList.size(); i++) {
                            ((Animator) arrayList.get(i)).setDuration(z ? 350L : 250L);
                            ((Animator) arrayList.get(i)).setInterpolator(z ? c93.h : kb.w);
                            ((Animator) arrayList.get(i)).start();
                        }
                        if (!z) {
                            rtbVar.J0(false);
                        }
                        if (rtbVar.N1 != z) {
                            rtbVar.W();
                        }
                        rtbVar.N1 = z;
                        break;
                    }
                }
                z = false;
                animatorSet = rtbVar.t1;
                if (animatorSet != null) {
                }
                rtbVar.t1 = new AnimatorSet();
                arrayList = new ArrayList();
                vc8 vc8Var2 = rtbVar.H0;
                Property property3 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(vc8Var2, (Property<vc8, Float>) property3, max <= 0 ? Math.min(0.0f, ((-max) / 2.0f) - an.M(8.0f)) : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(rtbVar.x0, (Property<bc8, Float>) property3, max <= 0 ? Math.min(0, an.M(40.0f) + (-max)) : 0));
                h7 h7Var2 = rtbVar.A0;
                Property property22 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(h7Var2, (Property<h7, Float>) property22, !z ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(rtbVar.f0, (Property<va8, Float>) property22, (z || rtbVar.h1) ? 1.0f : 0.0f));
                qa8 qa8Var2 = rtbVar.e0;
                if (z) {
                    f = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(qa8Var2, (Property<qa8, Float>) property22, f));
                rtbVar.N0();
                rtbVar.t1.playTogether(arrayList);
                AnimatorSet animatorSet22 = rtbVar.t1;
                if (z) {
                }
                rtbVar.t1.start();
                while (i < arrayList.size()) {
                }
                if (!z) {
                }
                if (rtbVar.N1 != z) {
                }
                rtbVar.N1 = z;
                break;
            case 21:
                sc8 sc8Var = (sc8) obj3;
                ic8 ic8Var = (ic8) obj2;
                l2f l2fVar = (l2f) obj;
                if (l2fVar != null) {
                    ic8Var.dismiss();
                    sc8Var.s0(false);
                    sc8Var.U(sc8Var.g0(l2fVar));
                    break;
                }
                break;
            case 22:
                sc8 sc8Var2 = (sc8) obj3;
                qj6 qj6Var = (qj6) obj2;
                ej6 ej6Var = (ej6) obj;
                if (qj6Var != null) {
                    int i6 = sc8Var2.l1;
                    qj6Var.z0 = ej6Var;
                    qj6Var.v0.b(i6, ej6Var, false);
                    qj6Var.m();
                    sc8Var2.U(qj6Var);
                    break;
                } else {
                    sc8Var2.U(sc8Var2.Z(ej6Var));
                    break;
                }
            case 23:
                fm8 fm8Var = (fm8) obj3;
                tj1 tj1Var = (tj1) obj;
                fm8Var.n3 = tj1Var;
                ih6.j1(new hx0(fm8Var, (byte) 9), (goc) obj2, tj1Var, fm8Var.f1, true);
                gvb gvbVar = fm8Var.n0;
                if (gvbVar != null) {
                    gvbVar.n1 = false;
                    gvbVar.U();
                    break;
                }
                break;
            case 24:
                fy8 fy8Var = (fy8) obj3;
                e eVar = (e) obj2;
                Long l = (Long) obj;
                Bundle bundle2 = new Bundle();
                if (l.longValue() >= 0) {
                    bundle2.putLong("user_id", l.longValue());
                } else {
                    bundle2.putLong("chat_id", -l.longValue());
                }
                eVar.presentFragment(new ProfileActivity(bundle2, null));
                fy8Var.b(false);
                break;
            case 25:
                ProfileActivity profileActivity = (ProfileActivity) obj3;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj2;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) obj;
                RectF rectF = ProfileActivity.o7;
                ltc ltcVar = new ltc();
                ltcVar.birthday = tL_birthday;
                TL_account.TL_birthday tL_birthday2 = userFull.birthday;
                userFull.flags2 |= 32;
                userFull.birthday = tL_birthday;
                profileActivity.getMessagesController().n2();
                profileActivity.getConnectionsManager().sendRequest(ltcVar, new l39(profileActivity, userFull, tL_birthday2, (byte) 4), 1024);
                break;
            case 26:
                ProfileActivity profileActivity2 = (ProfileActivity) obj3;
                RectF rectF2 = ProfileActivity.o7;
                profileActivity2.getClass();
                ((df) obj2).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    nub D = nub.D(profileActivity2.getParentActivity(), profileActivity2.getCurrentAccount());
                    long a = profileActivity2.a();
                    D.R = a;
                    dub dubVar = D.g1;
                    if (dubVar != null) {
                        dubVar.setDialogId(a);
                    }
                    D.R(null);
                    break;
                }
                break;
            case 27:
                s89 s89Var = (s89) obj3;
                String str6 = (String) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                TLRPC.Document i7 = pia.i(tL_messages_stickerSet2, str6);
                if (i7 == null) {
                    StringBuilder p = g09.p("couldn't find ", str6, " sticker in EmojiAnimations");
                    String[] strArr = v89.s;
                    lk4.d(p.toString());
                    break;
                } else {
                    u89 u89Var = new u89(null);
                    s89Var.c = u89Var;
                    s89Var.e.add(u89Var);
                    int f2 = s24.f();
                    s89Var.c.L(0);
                    u89 u89Var2 = s89Var.c;
                    String str7 = f2 + "_" + f2 + "_precache";
                    e89 e89Var = new e89(s89Var, (byte) 2);
                    u89Var2.getClass();
                    u89Var2.k1 = new t89(new Runnable[]{e89Var});
                    u89Var2.c0(mz5.b(i7), str7, null, null, tL_messages_stickerSet2, 0);
                    s89Var.c.H();
                    s89Var.g[1] = true;
                    s89Var.a();
                    break;
                }
            case 28:
                vxa vxaVar = (vxa) obj3;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj2;
                String str8 = (String) obj;
                jfb jfbVar = vxaVar.e;
                int i8 = tL_starGiftCollection.collection_id;
                jfbVar.getClass();
                vdd vddVar = new vdd();
                int i9 = jfbVar.a;
                vddVar.peer = wp7.w1(i9).n1(jfbVar.b);
                vddVar.collection_id = i8;
                vddVar.title = str8;
                ConnectionsManager.getInstance(i9).sendRequest(vddVar, null);
                tL_starGiftCollection.title = str8;
                vxaVar.f(true);
                break;
            default:
                wg9 wg9Var = (wg9) obj3;
                tg9 tg9Var = (tg9) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (!tg9Var.G && tg9Var.e == null) {
                    wg9Var.E0(tg9Var, bitmap2);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ de5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
