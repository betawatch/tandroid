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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class t75 implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ t75(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02ed  */
    @Override // xkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        TLRPC.Document document;
        boolean z;
        AnimatorSet animatorSet;
        ArrayList arrayList;
        int i;
        jr6 a;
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
                q1d q1dVar = (q1d) obj2;
                String str = (String) obj;
                if (str != null) {
                    c.m("disableBackupWithoutUpdatingPhrase: ".concat(str));
                    q1dVar.a(str);
                    break;
                } else {
                    c.S("sending disableBackup to server");
                    t88.a(cVar.a, new ub(b3), null, null, null, new zp0(cVar, q1dVar, b2), true, true, new m54((wk4) null, (j75) null));
                    break;
                }
            case 1:
                s85 s85Var = (s85) obj3;
                s85Var.k = false;
                ru7.f(s85Var.a).k(ru7.g4, new Object[0]);
                ((e3d) obj2).a((String) obj);
                break;
            case 2:
                ((g85) obj3).close();
                ((t75) obj2).a((String) obj);
                break;
            case 3:
                am.f3(new qi4(obj3, obj2, obj, (byte) 11));
                break;
            case 4:
                ((la5) obj3).h = false;
                ((r95) obj2).a(null, (String) obj);
                break;
            case 5:
                ((g85) obj3).close();
                ((qd) obj2).a((String) obj);
                break;
            case 6:
                ((g85) obj3).close();
                ((qd) obj2).a((String) obj);
                break;
            case 7:
                ke5 ke5Var = (ke5) obj3;
                ((vb) obj2).setVisibility(0);
                ke5Var.c = (Bitmap) obj;
                Paint paint = new Paint(1);
                ke5Var.d = paint;
                Bitmap bitmap = ke5Var.c;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                ke5Var.e = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                am.i(colorMatrix, jwb.I.o() ? 0.05f : 0.25f);
                am.h(colorMatrix, jwb.I.o() ? -0.02f : -0.04f);
                ke5Var.d.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            case 8:
                LaunchActivity launchActivity = (LaunchActivity) obj3;
                bl9 bl9Var = (bl9) obj;
                String str2 = LaunchActivity.D1;
                launchActivity.s1 = null;
                bl9Var.a0((Uri) obj2);
                launchActivity.t0(bl9Var);
                break;
            case 9:
                wb6 wb6Var = (wb6) obj3;
                TLRPC.User[] userArr = (TLRPC.User[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                wb6Var.c();
                if (user != null) {
                    long j = userArr[0].id;
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    wb6Var.v(new vb6(bundle, user, userArr, j), false);
                    break;
                }
                break;
            case 10:
                bm8 bm8Var = (bm8) obj3;
                xf6 xf6Var = (xf6) obj2;
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                if (bm8Var != null) {
                    bm8Var.a();
                }
                if (xf6Var != null) {
                    xf6Var.c(surfaceTexture);
                    break;
                } else if (surfaceTexture != null) {
                    surfaceTexture.release();
                    break;
                }
                break;
            case 11:
                co7 co7Var = (co7) obj3;
                String str3 = (String) obj2;
                List<TLRPC.User> list = (List) obj;
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = co7Var.W1;
                arrayList2.clear();
                if (list != null) {
                    for (TLRPC.User user2 : list) {
                        if (user2 != null && !hashSet.contains(Long.valueOf(user2.id)) && co7Var.T0(user2)) {
                            arrayList2.add(user2);
                            hashSet.add(Long.valueOf(user2.id));
                        }
                    }
                }
                Boolean bool = co7Var.i2;
                if (bool == null || !bool.booleanValue()) {
                    co7Var.W0(true, true);
                    break;
                } else {
                    t75 t75Var = new t75(co7Var, hashSet, (byte) 12);
                    li7 s1 = li7.s1(djc.t0);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(djc.t0);
                    if (str3 == null || str3.isEmpty()) {
                        am.f3(new tz(t75Var, (byte) 20));
                    } else {
                        TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                        tL_contacts_search.q = str3;
                        tL_contacts_search.limit = 50;
                        i2 = connectionsManager.sendRequest(tL_contacts_search, new jm(s1, t75Var, b2));
                    }
                    co7Var.d2 = i2;
                    break;
                }
                break;
            case 12:
                co7 co7Var2 = (co7) obj3;
                HashSet hashSet2 = (HashSet) obj2;
                List<TLRPC.User> list2 = (List) obj;
                if (list2 != null) {
                    for (TLRPC.User user3 : list2) {
                        if (user3 != null && !hashSet2.contains(Long.valueOf(user3.id)) && co7Var2.T0(user3)) {
                            co7Var2.W1.add(user3);
                            hashSet2.add(Long.valueOf(user3.id));
                        }
                    }
                }
                co7Var2.W0(true, true);
                break;
            case 13:
                fr7 fr7Var = (fr7) obj3;
                String str4 = (String) obj2;
                TLRPC.User user4 = (TLRPC.User) obj;
                if (user4 == null) {
                    fr7Var.G1.setImageDrawable(null);
                    fr7Var.p1.setText(am.H2(am.Q2(jh6.M0(2131748005, null), -1, 0, new fk7(fr7Var, str4, b3), null), true, am.M(2.6666667f), am.M(1.0f)));
                } else {
                    Drawable mutate = fr7Var.getContext().getResources().getDrawable(R.drawable.msg_text_check).mutate();
                    hxb.x(fr7Var.G1, mutate, jwb.v6, fr7Var.H0, PorterDuff.Mode.SRC_IN);
                    fr7Var.G1.setImageDrawable(mutate);
                    boolean z2 = user4.contact;
                    hc6 hc6Var = fr7Var.p1;
                    if (z2) {
                        hc6Var.setText(am.H2(am.Q2(jh6.M0(2131748006, null), -1, 0, new fk7(fr7Var, user4, (byte) 7), null), true, am.M(2.6666667f), am.M(1.0f)));
                    } else {
                        hc6Var.setText(jh6.M0(2131748004, null));
                    }
                }
                fr7Var.D0(false);
                break;
            case 14:
                ArrayList arrayList3 = (ArrayList) obj3;
                lf0[] lf0VarArr = (lf0[]) obj2;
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
                            lf0VarArr[i3].k(vs5.b(document), "40_40", vs5.c(gf4.x(document.thumbs, 40, false, null, false), document), "40_40", ay3.f(str5), null);
                        }
                    }
                    break;
                }
                break;
            case 15:
                ((String[]) obj3)[0] = (String) obj;
                ((yx7) obj2).run();
                break;
            case 16:
                q08.x((TL_stars.TL_starGiftUnique) obj3, jh6.a0(null, null, ((Boolean) obj).booleanValue() ? 2131749447 : 2131749560, (String) obj2));
                break;
            case 17:
                ((c18) obj3).h0((View) obj2, (String) obj);
                break;
            case 18:
                fjb fjbVar = (fjb) obj3;
                akb akbVar = (akb) obj2;
                int max = Math.max(0, Math.max(((Integer) obj).intValue() - akbVar.getBottomPadding2(), fjbVar.X1 - akbVar.getPaddingUnderContainer()));
                fjbVar.K();
                if (max > 0) {
                    p64 p64Var = fjbVar.j0;
                    if ((p64Var instanceof bub) && ((bub) p64Var).getEditText().isFocused()) {
                        z = true;
                        animatorSet = fjbVar.n1;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        fjbVar.n1 = new AnimatorSet();
                        arrayList = new ArrayList();
                        p48 p48Var = fjbVar.D0;
                        Property property = View.TRANSLATION_Y;
                        arrayList.add(ObjectAnimator.ofFloat(p48Var, (Property<p48, Float>) property, max <= 0 ? Math.min(0.0f, ((-max) / 2.0f) - am.M(8.0f)) : 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(fjbVar.t0, (Property<h48, Float>) property, max <= 0 ? Math.min(0, am.M(40.0f) + (-max)) : 0));
                        h7 h7Var = fjbVar.w0;
                        Property property2 = View.ALPHA;
                        arrayList.add(ObjectAnimator.ofFloat(h7Var, (Property<h7, Float>) property2, !z ? 0.0f : 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(fjbVar.b0, (Property<o28, Float>) property2, (z || fjbVar.b1) ? 1.0f : 0.0f));
                        j28 j28Var = fjbVar.a0;
                        if (z && !fjbVar.b1) {
                            f = 0.0f;
                        }
                        arrayList.add(ObjectAnimator.ofFloat(j28Var, (Property<j28, Float>) property2, f));
                        fjbVar.N0();
                        fjbVar.n1.playTogether(arrayList);
                        AnimatorSet animatorSet2 = fjbVar.n1;
                        if (z) {
                            animatorSet2.setDuration(350L);
                            fjbVar.n1.setInterpolator(r63.h);
                        } else {
                            animatorSet2.setDuration(250L);
                            fjbVar.n1.setInterpolator(jb.w);
                        }
                        fjbVar.n1.start();
                        for (i = 0; i < arrayList.size(); i++) {
                            ((Animator) arrayList.get(i)).setDuration(z ? 350L : 250L);
                            ((Animator) arrayList.get(i)).setInterpolator(z ? r63.h : jb.w);
                            ((Animator) arrayList.get(i)).start();
                        }
                        if (!z) {
                            fjbVar.J0(false);
                        }
                        if (fjbVar.H1 != z) {
                            fjbVar.W();
                        }
                        fjbVar.H1 = z;
                        break;
                    }
                }
                z = false;
                animatorSet = fjbVar.n1;
                if (animatorSet != null) {
                }
                fjbVar.n1 = new AnimatorSet();
                arrayList = new ArrayList();
                p48 p48Var2 = fjbVar.D0;
                Property property3 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(p48Var2, (Property<p48, Float>) property3, max <= 0 ? Math.min(0.0f, ((-max) / 2.0f) - am.M(8.0f)) : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(fjbVar.t0, (Property<h48, Float>) property3, max <= 0 ? Math.min(0, am.M(40.0f) + (-max)) : 0));
                h7 h7Var2 = fjbVar.w0;
                Property property22 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(h7Var2, (Property<h7, Float>) property22, !z ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(fjbVar.b0, (Property<o28, Float>) property22, (z || fjbVar.b1) ? 1.0f : 0.0f));
                j28 j28Var2 = fjbVar.a0;
                if (z) {
                    f = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(j28Var2, (Property<j28, Float>) property22, f));
                fjbVar.N0();
                fjbVar.n1.playTogether(arrayList);
                AnimatorSet animatorSet22 = fjbVar.n1;
                if (z) {
                }
                fjbVar.n1.start();
                while (i < arrayList.size()) {
                }
                if (!z) {
                }
                if (fjbVar.H1 != z) {
                }
                fjbVar.H1 = z;
                break;
            case 19:
                m48 m48Var = (m48) obj3;
                a48 a48Var = (a48) obj2;
                q5d q5dVar = (q5d) obj;
                if (q5dVar != null) {
                    a48Var.dismiss();
                    m48Var.s0(false);
                    m48Var.U(m48Var.g0(q5dVar));
                    break;
                }
                break;
            case 20:
                m48 m48Var2 = (m48) obj3;
                kc6 kc6Var = (kc6) obj2;
                yb6 yb6Var = (yb6) obj;
                if (kc6Var != null) {
                    int i6 = m48Var2.f1;
                    kc6Var.w0 = yb6Var;
                    kc6Var.s0.b(i6, yb6Var, false);
                    kc6Var.m();
                    m48Var2.U(kc6Var);
                    break;
                } else {
                    m48Var2.U(m48Var2.Z(yb6Var));
                    break;
                }
            case 21:
                zd8 zd8Var = (zd8) obj3;
                fi1 fi1Var = (fi1) obj;
                zd8Var.j3 = fi1Var;
                da6.i1(new zv0(zd8Var, (byte) 9), (TL_stories.TL_premium_boostsStatus) obj2, fi1Var, zd8Var.b1, true);
                ukb ukbVar = zd8Var.j0;
                if (ukbVar != null) {
                    ukbVar.k1 = false;
                    ukbVar.U();
                    break;
                }
                break;
            case 22:
                aq8 aq8Var = (aq8) obj3;
                e eVar = (e) obj2;
                Long l = (Long) obj;
                Bundle bundle2 = new Bundle();
                if (l.longValue() >= 0) {
                    bundle2.putLong("user_id", l.longValue());
                } else {
                    bundle2.putLong("chat_id", -l.longValue());
                }
                eVar.presentFragment(new ProfileActivity(bundle2, null));
                aq8Var.b(false);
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
                profileActivity.getConnectionsManager().sendRequest(updatebirthday, new fv8(profileActivity, userFull, tL_birthday2, b4), 1024);
                break;
            case 24:
                ProfileActivity profileActivity2 = (ProfileActivity) obj3;
                RectF rectF2 = ProfileActivity.s7;
                profileActivity2.getClass();
                ((ce) obj2).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    bkb D = bkb.D(profileActivity2.getParentActivity(), profileActivity2.getCurrentAccount());
                    long a2 = profileActivity2.a();
                    D.O = a2;
                    rjb rjbVar = D.d1;
                    if (rjbVar != null) {
                        rjbVar.setDialogId(a2);
                    }
                    D.R(null);
                    break;
                }
                break;
            case 25:
                k09 k09Var = (k09) obj3;
                String str6 = (String) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                TLRPC.Document j2 = e9a.j(tL_messages_stickerSet2, str6);
                if (j2 == null) {
                    StringBuilder p = zr8.p("couldn't find ", str6, " sticker in EmojiAnimations");
                    String[] strArr = n09.s;
                    lf4.d(p.toString());
                    break;
                } else {
                    m09 m09Var = new m09(null);
                    k09Var.c = m09Var;
                    k09Var.e.add(m09Var);
                    int f2 = ey3.f();
                    k09Var.c.M(0);
                    m09 m09Var2 = k09Var.c;
                    String str7 = f2 + "_" + f2 + "_precache";
                    ok8 ok8Var = new ok8(k09Var, (byte) 24);
                    m09Var2.getClass();
                    m09Var2.h1 = new l09(new Runnable[]{ok8Var});
                    m09Var2.d0(vs5.b(j2), str7, null, null, tL_messages_stickerSet2, 0);
                    k09Var.c.I();
                    k09Var.g[1] = true;
                    k09Var.a();
                    break;
                }
            case 26:
                aoa aoaVar = (aoa) obj3;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj2;
                String str8 = (String) obj;
                e5b e5bVar = aoaVar.e;
                int i7 = tL_starGiftCollection.collection_id;
                e5bVar.getClass();
                TL_stars.updateStarGiftCollection updatestargiftcollection = new TL_stars.updateStarGiftCollection();
                int i8 = e5bVar.a;
                updatestargiftcollection.peer = li7.s1(i8).j1(e5bVar.b);
                updatestargiftcollection.collection_id = i7;
                updatestargiftcollection.flags |= 1;
                updatestargiftcollection.title = str8;
                ConnectionsManager.getInstance(i8).sendRequest(updatestargiftcollection, null);
                tL_starGiftCollection.title = str8;
                aoaVar.f(true);
                break;
            case 27:
                f89 f89Var = (f89) obj3;
                c89 c89Var = (c89) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (!c89Var.G && c89Var.e == null) {
                    f89Var.E0(c89Var, bitmap2);
                    break;
                }
                break;
            case 28:
                ((jn0) obj3).a((HashSet) obj2);
                break;
            default:
                pn9 pn9Var = (pn9) obj3;
                jr6 jr6Var = (jr6) obj2;
                String str9 = (String) obj;
                if (!TextUtils.isEmpty(str9)) {
                    Editable text = pn9Var.getText();
                    int spanStart = text.getSpanStart(jr6Var);
                    int spanEnd = text.getSpanEnd(jr6Var);
                    if (spanStart >= 0 && spanEnd >= 0 && (a = jr6.a(str9, pn9Var.getCurrentTextColor(), am.M(uma.R0 + 4))) != null) {
                        boolean z3 = pn9Var.n2;
                        if (z3) {
                            pn9Var.setLocked(false);
                        }
                        SpannableString spannableString = new SpannableString(" ");
                        spannableString.setSpan(a, 0, 1, 33);
                        int max2 = Math.max(0, Math.min(spanStart, pn9Var.length()));
                        text.replace(max2, Math.max(max2, Math.min(spanEnd, pn9Var.length())), spannableString);
                        pn9Var.setSelection(Math.min(max2 + 1, pn9Var.length()));
                        if (z3) {
                            pn9Var.setLocked(true);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
