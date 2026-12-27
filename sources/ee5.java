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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ee5 implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ee5(c cVar, oe5 oe5Var, a0f a0fVar) {
        this.a = (byte) 1;
        this.b = oe5Var;
        this.c = a0fVar;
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
    @Override // qhe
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
                ((c) obj3).q.put((TL_wallet.walletTransaction) obj, (qhe) obj2);
                break;
            case 1:
                oe5 oe5Var = (oe5) obj3;
                a0f a0fVar = (a0f) obj2;
                String str = (String) obj;
                if (str != null) {
                    oe5Var.close();
                    c.o("prepare disable backup, failed to save secret phrase to local storage: ".concat(str));
                    a0fVar.a(null, str);
                    break;
                } else {
                    c.V("prepare disable backup: done!");
                    a0fVar.a(oe5Var, null);
                    break;
                }
            case 2:
                c cVar = (c) obj3;
                c0f c0fVar = (c0f) obj2;
                String str2 = (String) obj;
                if (str2 != null) {
                    c.o("disableBackupWithoutUpdatingPhrase: ".concat(str2));
                    c0fVar.a(str2);
                    break;
                } else {
                    c.V("sending disableBackup to server");
                    zh8.a(cVar.a, new vb((byte) 6), null, null, null, new kr0(cVar, c0fVar, b2), true, true, new x94((lb5) null, (ud5) null));
                    break;
                }
            case 3:
                df5 df5Var = (df5) obj3;
                df5Var.l = false;
                e38.f(df5Var.a).k(e38.k4, new Object[0]);
                ((p1f) obj2).a((String) obj);
                break;
            case 4:
                an.h3(new jn4((sg5) obj3, (eq3) obj2, (String) obj, b3));
                break;
            case 5:
                ((re5) obj3).close();
                ((ee5) obj2).a((String) obj);
                break;
            case 6:
                ((wg5) obj3).h = false;
                ((dg5) obj2).a(null, (String) obj);
                break;
            case 7:
                ((re5) obj3).close();
                ((vo7) obj2).a((String) obj);
                break;
            case 8:
                ((re5) obj3).close();
                ((vo7) obj2).a((String) obj);
                break;
            case 9:
                cl5 cl5Var = (cl5) obj3;
                ((wb) obj2).setVisibility(0);
                cl5Var.c = (Bitmap) obj;
                Paint paint = new Paint(1);
                cl5Var.d = paint;
                Bitmap bitmap = cl5Var.c;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                cl5Var.e = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                an.i(colorMatrix, ord.I.o() ? 0.05f : 0.25f);
                an.h(colorMatrix, ord.I.o() ? -0.02f : -0.04f);
                cl5Var.d.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            case 10:
                ej6 ej6Var = (ej6) obj3;
                TLRPC.User[] userArr = (TLRPC.User[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ej6Var.c();
                if (user != null) {
                    long j = userArr[0].id;
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    ej6Var.v(new dj6(bundle, user, userArr, j), false);
                    break;
                }
                break;
            case 11:
                fv8 fv8Var = (fv8) obj3;
                en6 en6Var = (en6) obj2;
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                if (fv8Var != null) {
                    fv8Var.a();
                }
                if (en6Var != null) {
                    en6Var.c(surfaceTexture);
                    break;
                } else if (surfaceTexture != null) {
                    surfaceTexture.release();
                    break;
                }
                break;
            case 12:
                gw7 gw7Var = (gw7) obj3;
                String str3 = (String) obj2;
                List<TLRPC.User> list = (List) obj;
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = gw7Var.Z1;
                arrayList2.clear();
                if (list != null) {
                    for (TLRPC.User user2 : list) {
                        if (user2 != null && !hashSet.contains(Long.valueOf(user2.id)) && gw7Var.U0(user2)) {
                            arrayList2.add(user2);
                            hashSet.add(Long.valueOf(user2.id));
                        }
                    }
                }
                Boolean bool = gw7Var.l2;
                if (bool == null || !bool.booleanValue()) {
                    gw7Var.X0(true, true);
                    break;
                } else {
                    ee5 ee5Var = new ee5(gw7Var, hashSet, b3);
                    kq7 w1 = kq7.w1(mfe.w0);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(mfe.w0);
                    if (str3 == null || str3.isEmpty()) {
                        an.h3(new f00(ee5Var, (byte) 21));
                    } else {
                        o1d o1dVar = new o1d();
                        o1dVar.q = str3;
                        o1dVar.limit = 50;
                        i2 = connectionsManager.sendRequest(o1dVar, new jn(w1, ee5Var, b2));
                    }
                    gw7Var.g2 = i2;
                    break;
                }
                break;
            case 13:
                gw7 gw7Var2 = (gw7) obj3;
                HashSet hashSet2 = (HashSet) obj2;
                List<TLRPC.User> list2 = (List) obj;
                if (list2 != null) {
                    for (TLRPC.User user3 : list2) {
                        if (user3 != null && !hashSet2.contains(Long.valueOf(user3.id)) && gw7Var2.U0(user3)) {
                            gw7Var2.Z1.add(user3);
                            hashSet2.add(Long.valueOf(user3.id));
                        }
                    }
                }
                gw7Var2.X0(true, true);
                break;
            case 14:
                rz7 rz7Var = (rz7) obj3;
                String str4 = (String) obj2;
                TLRPC.User user4 = (TLRPC.User) obj;
                if (user4 == null) {
                    rz7Var.J1.setImageDrawable(null);
                    rz7Var.s1.setText(an.J2(an.S2(qo6.M0(2131747912, null), -1, 0, new vq7(rz7Var, str4, (byte) 18), null), true, an.M(2.6666667f), an.M(1.0f)));
                } else {
                    Drawable mutate = rz7Var.getContext().getResources().getDrawable(R.drawable.msg_text_check).mutate();
                    qsd.x(rz7Var.J1, mutate, ord.p6, rz7Var.K0, PorterDuff.Mode.SRC_IN);
                    rz7Var.J1.setImageDrawable(mutate);
                    boolean z2 = user4.contact;
                    pj6 pj6Var = rz7Var.s1;
                    if (z2) {
                        pj6Var.setText(an.J2(an.S2(qo6.M0(2131747913, null), -1, 0, new vq7(rz7Var, user4, (byte) 19), null), true, an.M(2.6666667f), an.M(1.0f)));
                    } else {
                        pj6Var.setText(qo6.M0(2131747911, null));
                    }
                }
                rz7Var.E0(false);
                break;
            case 15:
                y08 y08Var = (y08) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((vq7) obj2).run();
                if (tL_error != null && "HIDDEN_CHANNELS_LIMIT".equals(tL_error.text) && !y08Var.h) {
                    sw2.v(null, 2131747871, x51.b0(y08Var), R.raw.error, 36);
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
                            vg0VarArr[i3].k(oz5.b(document), "40_40", oz5.c(hk4.y(document.thumbs, 40, false, null, false), document), "40_40", p24.f(str5), null);
                        }
                    }
                    break;
                }
                break;
            case 17:
                ((String[]) obj3)[0] = (String) obj;
                ((m68) obj2).run();
                break;
            case 18:
                u98.x((TL_stars.TL_starGiftUnique) obj3, qo6.a0(null, null, ((Boolean) obj).booleanValue() ? 2131749371 : 2131749484, (String) obj2), null);
                break;
            case 19:
                ((ga8) obj3).o0((View) obj2, (String) obj);
                break;
            case 20:
                qub qubVar = (qub) obj3;
                kvb kvbVar = (kvb) obj2;
                int max = Math.max(0, Math.max(((Integer) obj).intValue() - kvbVar.getBottomPadding2(), qubVar.d2 - kvbVar.getPaddingUnderContainer()));
                qubVar.K();
                if (max > 0) {
                    db4 db4Var = qubVar.n0;
                    if ((db4Var instanceof hpd) && ((hpd) db4Var).getEditText().isFocused()) {
                        z = true;
                        animatorSet = qubVar.t1;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        qubVar.t1 = new AnimatorSet();
                        arrayList = new ArrayList();
                        vd8 vd8Var = qubVar.H0;
                        Property property = View.TRANSLATION_Y;
                        arrayList.add(ObjectAnimator.ofFloat(vd8Var, (Property<vd8, Float>) property, max <= 0 ? Math.min(0.0f, ((-max) / 2.0f) - an.M(8.0f)) : 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(qubVar.x0, (Property<bd8, Float>) property, max <= 0 ? Math.min(0, an.M(40.0f) + (-max)) : 0));
                        h7 h7Var = qubVar.A0;
                        Property property2 = View.ALPHA;
                        arrayList.add(ObjectAnimator.ofFloat(h7Var, (Property<h7, Float>) property2, !z ? 0.0f : 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(qubVar.f0, (Property<vb8, Float>) property2, (z || qubVar.h1) ? 1.0f : 0.0f));
                        qb8 qb8Var = qubVar.e0;
                        if (z && !qubVar.h1) {
                            f = 0.0f;
                        }
                        arrayList.add(ObjectAnimator.ofFloat(qb8Var, (Property<qb8, Float>) property2, f));
                        qubVar.N0();
                        qubVar.t1.playTogether(arrayList);
                        AnimatorSet animatorSet2 = qubVar.t1;
                        if (z) {
                            animatorSet2.setDuration(350L);
                            qubVar.t1.setInterpolator(d93.h);
                        } else {
                            animatorSet2.setDuration(250L);
                            qubVar.t1.setInterpolator(kb.w);
                        }
                        qubVar.t1.start();
                        for (i = 0; i < arrayList.size(); i++) {
                            ((Animator) arrayList.get(i)).setDuration(z ? 350L : 250L);
                            ((Animator) arrayList.get(i)).setInterpolator(z ? d93.h : kb.w);
                            ((Animator) arrayList.get(i)).start();
                        }
                        if (!z) {
                            qubVar.J0(false);
                        }
                        if (qubVar.N1 != z) {
                            qubVar.W();
                        }
                        qubVar.N1 = z;
                        break;
                    }
                }
                z = false;
                animatorSet = qubVar.t1;
                if (animatorSet != null) {
                }
                qubVar.t1 = new AnimatorSet();
                arrayList = new ArrayList();
                vd8 vd8Var2 = qubVar.H0;
                Property property3 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(vd8Var2, (Property<vd8, Float>) property3, max <= 0 ? Math.min(0.0f, ((-max) / 2.0f) - an.M(8.0f)) : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(qubVar.x0, (Property<bd8, Float>) property3, max <= 0 ? Math.min(0, an.M(40.0f) + (-max)) : 0));
                h7 h7Var2 = qubVar.A0;
                Property property22 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(h7Var2, (Property<h7, Float>) property22, !z ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(qubVar.f0, (Property<vb8, Float>) property22, (z || qubVar.h1) ? 1.0f : 0.0f));
                qb8 qb8Var2 = qubVar.e0;
                if (z) {
                    f = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(qb8Var2, (Property<qb8, Float>) property22, f));
                qubVar.N0();
                qubVar.t1.playTogether(arrayList);
                AnimatorSet animatorSet22 = qubVar.t1;
                if (z) {
                }
                qubVar.t1.start();
                while (i < arrayList.size()) {
                }
                if (!z) {
                }
                if (qubVar.N1 != z) {
                }
                qubVar.N1 = z;
                break;
            case 21:
                sd8 sd8Var = (sd8) obj3;
                id8 id8Var = (id8) obj2;
                a4f a4fVar = (a4f) obj;
                if (a4fVar != null) {
                    id8Var.dismiss();
                    sd8Var.s0(false);
                    sd8Var.U(sd8Var.g0(a4fVar));
                    break;
                }
                break;
            case 22:
                sd8 sd8Var2 = (sd8) obj3;
                sj6 sj6Var = (sj6) obj2;
                gj6 gj6Var = (gj6) obj;
                if (sj6Var != null) {
                    int i6 = sd8Var2.l1;
                    sj6Var.z0 = gj6Var;
                    sj6Var.v0.b(i6, gj6Var, false);
                    sj6Var.m();
                    sd8Var2.U(sj6Var);
                    break;
                } else {
                    sd8Var2.U(sd8Var2.Z(gj6Var));
                    break;
                }
            case 23:
                fn8 fn8Var = (fn8) obj3;
                uj1 uj1Var = (uj1) obj;
                fn8Var.n3 = uj1Var;
                kh6.j1(new hx0(fn8Var, (byte) 9), (opc) obj2, uj1Var, fn8Var.f1, true);
                ewb ewbVar = fn8Var.n0;
                if (ewbVar != null) {
                    ewbVar.n1 = false;
                    ewbVar.U();
                    break;
                }
                break;
            case 24:
                fz8 fz8Var = (fz8) obj3;
                e eVar = (e) obj2;
                Long l = (Long) obj;
                Bundle bundle2 = new Bundle();
                if (l.longValue() >= 0) {
                    bundle2.putLong("user_id", l.longValue());
                } else {
                    bundle2.putLong("chat_id", -l.longValue());
                }
                eVar.presentFragment(new ProfileActivity(bundle2, null));
                fz8Var.b(false);
                break;
            case 25:
                ProfileActivity profileActivity = (ProfileActivity) obj3;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj2;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) obj;
                RectF rectF = ProfileActivity.o7;
                tuc tucVar = new tuc();
                tucVar.birthday = tL_birthday;
                TL_account.TL_birthday tL_birthday2 = userFull.birthday;
                userFull.flags2 |= 32;
                userFull.birthday = tL_birthday;
                profileActivity.getMessagesController().n2();
                profileActivity.getConnectionsManager().sendRequest(tucVar, new ui8((Object) profileActivity, (Object) userFull, (Object) tL_birthday2, (byte) 7), 1024);
                break;
            case 26:
                ProfileActivity profileActivity2 = (ProfileActivity) obj3;
                RectF rectF2 = ProfileActivity.o7;
                profileActivity2.getClass();
                ((df) obj2).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    lvb D = lvb.D(profileActivity2.getParentActivity(), profileActivity2.getCurrentAccount());
                    long a = profileActivity2.a();
                    D.R = a;
                    cvb cvbVar = D.g1;
                    if (cvbVar != null) {
                        cvbVar.setDialogId(a);
                    }
                    D.R(null);
                    break;
                }
                break;
            case 27:
                r99 r99Var = (r99) obj3;
                String str6 = (String) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                TLRPC.Document i7 = pja.i(tL_messages_stickerSet2, str6);
                if (i7 == null) {
                    StringBuilder p = g19.p("couldn't find ", str6, " sticker in EmojiAnimations");
                    String[] strArr = u99.s;
                    mk4.d(p.toString());
                    break;
                } else {
                    t99 t99Var = new t99(null);
                    r99Var.c = t99Var;
                    r99Var.e.add(t99Var);
                    int f2 = t24.f();
                    r99Var.c.L(0);
                    t99 t99Var2 = r99Var.c;
                    String str7 = f2 + "_" + f2 + "_precache";
                    d99 d99Var = new d99(r99Var, (byte) 2);
                    t99Var2.getClass();
                    t99Var2.k1 = new s99(new Runnable[]{d99Var});
                    t99Var2.c0(oz5.b(i7), str7, null, null, tL_messages_stickerSet2, 0);
                    r99Var.c.H();
                    r99Var.g[1] = true;
                    r99Var.a();
                    break;
                }
            case 28:
                uya uyaVar = (uya) obj3;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj2;
                String str8 = (String) obj;
                igb igbVar = uyaVar.e;
                int i8 = tL_starGiftCollection.collection_id;
                igbVar.getClass();
                ffd ffdVar = new ffd();
                int i9 = igbVar.a;
                ffdVar.peer = kq7.w1(i9).n1(igbVar.b);
                ffdVar.collection_id = i8;
                ffdVar.title = str8;
                ConnectionsManager.getInstance(i9).sendRequest(ffdVar, null);
                tL_starGiftCollection.title = str8;
                uyaVar.f(true);
                break;
            default:
                vh9 vh9Var = (vh9) obj3;
                sh9 sh9Var = (sh9) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (!sh9Var.G && sh9Var.e == null) {
                    vh9Var.E0(sh9Var, bitmap2);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ee5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
