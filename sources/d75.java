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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d75 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ d75(Object obj, Object obj2, byte b) {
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
    @Override // fkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        TLRPC.Document document;
        boolean z;
        AnimatorSet animatorSet;
        ArrayList arrayList;
        int i;
        xp6 a;
        byte b = this.a;
        byte b2 = 3;
        float f = 1.0f;
        byte b3 = 4;
        int i2 = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                i75 i75Var = (i75) obj3;
                i75Var.k = false;
                rt7.f(i75Var.a).k(rt7.g4, new Object[0]);
                ((m2d) obj2).a((String) obj);
                break;
            case 1:
                ((v65) obj3).close();
                ((d75) obj2).a((String) obj);
                break;
            case 2:
                pl.e3(new ai4(obj3, obj2, obj, (byte) 13));
                break;
            case 3:
                ((b95) obj3).h = false;
                ((h85) obj2).a(null, (String) obj);
                break;
            case 4:
                ((v65) obj3).close();
                ((tt) obj2).a((String) obj);
                break;
            case 5:
                ((v65) obj3).close();
                ((tt) obj2).a((String) obj);
                break;
            case 6:
                ad5 ad5Var = (ad5) obj3;
                ((tb) obj2).setVisibility(0);
                ad5Var.c = (Bitmap) obj;
                Paint paint = new Paint(1);
                ad5Var.d = paint;
                Bitmap bitmap = ad5Var.c;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                ad5Var.e = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                pl.i(colorMatrix, lvb.I.o() ? 0.05f : 0.25f);
                pl.h(colorMatrix, lvb.I.o() ? -0.02f : -0.04f);
                ad5Var.d.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            case 7:
                na6 na6Var = (na6) obj3;
                TLRPC.User[] userArr = (TLRPC.User[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                na6Var.c();
                if (user != null) {
                    long j = userArr[0].id;
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    na6Var.u(new ma6(bundle, user, userArr, j), false);
                    break;
                }
                break;
            case 8:
                xk8 xk8Var = (xk8) obj3;
                oe6 oe6Var = (oe6) obj2;
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                if (xk8Var != null) {
                    xk8Var.a();
                }
                if (oe6Var != null) {
                    oe6Var.c(surfaceTexture);
                    break;
                } else if (surfaceTexture != null) {
                    surfaceTexture.release();
                    break;
                }
                break;
            case 9:
                cn7 cn7Var = (cn7) obj3;
                String str = (String) obj2;
                List<TLRPC.User> list = (List) obj;
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = cn7Var.W1;
                arrayList2.clear();
                if (list != null) {
                    for (TLRPC.User user2 : list) {
                        if (user2 != null && !hashSet.contains(Long.valueOf(user2.id)) && cn7Var.T0(user2)) {
                            arrayList2.add(user2);
                            hashSet.add(Long.valueOf(user2.id));
                        }
                    }
                }
                Boolean bool = cn7Var.i2;
                if (bool == null || !bool.booleanValue()) {
                    cn7Var.W0(true, true);
                    break;
                } else {
                    d75 d75Var = new d75(cn7Var, hashSet, (byte) 10);
                    kh7 s1 = kh7.s1(nic.t0);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(nic.t0);
                    if (str == null || str.isEmpty()) {
                        pl.e3(new f00(d75Var, (byte) 19));
                    } else {
                        TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                        tL_contacts_search.q = str;
                        tL_contacts_search.limit = 50;
                        i2 = connectionsManager.sendRequest(tL_contacts_search, new yl(s1, d75Var, b2));
                    }
                    cn7Var.d2 = i2;
                    break;
                }
                break;
            case 10:
                cn7 cn7Var2 = (cn7) obj3;
                HashSet hashSet2 = (HashSet) obj2;
                List<TLRPC.User> list2 = (List) obj;
                if (list2 != null) {
                    for (TLRPC.User user3 : list2) {
                        if (user3 != null && !hashSet2.contains(Long.valueOf(user3.id)) && cn7Var2.T0(user3)) {
                            cn7Var2.W1.add(user3);
                            hashSet2.add(Long.valueOf(user3.id));
                        }
                    }
                }
                cn7Var2.W0(true, true);
                break;
            case 11:
                eq7 eq7Var = (eq7) obj3;
                String str2 = (String) obj2;
                TLRPC.User user4 = (TLRPC.User) obj;
                if (user4 == null) {
                    eq7Var.G1.setImageDrawable(null);
                    eq7Var.p1.setText(pl.G2(pl.P2(ag6.M0(2131748021, null), -1, 0, new mj7(eq7Var, str2, b2), null), true, pl.M(2.6666667f), pl.M(1.0f)));
                } else {
                    Drawable mutate = eq7Var.getContext().getResources().getDrawable(R.drawable.msg_text_check).mutate();
                    jwb.x(eq7Var.G1, mutate, lvb.v6, eq7Var.H0, PorterDuff.Mode.SRC_IN);
                    eq7Var.G1.setImageDrawable(mutate);
                    boolean z2 = user4.contact;
                    ya6 ya6Var = eq7Var.p1;
                    if (z2) {
                        ya6Var.setText(pl.G2(pl.P2(ag6.M0(2131748022, null), -1, 0, new mj7(eq7Var, user4, b3), null), true, pl.M(2.6666667f), pl.M(1.0f)));
                    } else {
                        ya6Var.setText(ag6.M0(2131748020, null));
                    }
                }
                eq7Var.D0(false);
                break;
            case 12:
                ArrayList arrayList3 = (ArrayList) obj3;
                bf0[] bf0VarArr = (bf0[]) obj2;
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
                            bf0VarArr[i3].k(lr5.b(document), "40_40", lr5.c(ze4.x(document.thumbs, 40, false, null, false), document), "40_40", ux3.f(str3), null);
                        }
                    }
                    break;
                }
                break;
            case 13:
                ((String[]) obj3)[0] = (String) obj;
                ((zw7) obj2).run();
                break;
            case 14:
                pz7.w((TL_stars.TL_starGiftUnique) obj3, ag6.a0(null, null, ((Boolean) obj).booleanValue() ? 2131749463 : 2131749573, (String) obj2));
                break;
            case 15:
                ((b08) obj3).g0((View) obj2, (String) obj);
                break;
            case 16:
                fib fibVar = (fib) obj3;
                ajb ajbVar = (ajb) obj2;
                int max = Math.max(0, Math.max(((Integer) obj).intValue() - ajbVar.getBottomPadding2(), fibVar.r2 - ajbVar.getPaddingUnderContainer()));
                fibVar.S();
                if (max > 0) {
                    j64 j64Var = fibVar.D0;
                    if ((j64Var instanceof dtb) && ((dtb) j64Var).getEditText().isFocused()) {
                        z = true;
                        animatorSet = fibVar.H1;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        fibVar.H1 = new AnimatorSet();
                        arrayList = new ArrayList();
                        m38 m38Var = fibVar.X0;
                        Property property = View.TRANSLATION_Y;
                        arrayList.add(ObjectAnimator.ofFloat(m38Var, (Property<m38, Float>) property, max <= 0 ? Math.min(0.0f, ((-max) / 2.0f) - pl.M(8.0f)) : 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(fibVar.N0, (Property<f38, Float>) property, max <= 0 ? Math.min(0, pl.M(40.0f) + (-max)) : 0));
                        g7 g7Var = fibVar.Q0;
                        Property property2 = View.ALPHA;
                        arrayList.add(ObjectAnimator.ofFloat(g7Var, (Property<g7, Float>) property2, !z ? 0.0f : 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(fibVar.v0, (Property<n18, Float>) property2, (z || fibVar.v1) ? 1.0f : 0.0f));
                        i18 i18Var = fibVar.u0;
                        if (z && !fibVar.v1) {
                            f = 0.0f;
                        }
                        arrayList.add(ObjectAnimator.ofFloat(i18Var, (Property<i18, Float>) property2, f));
                        fibVar.U0();
                        fibVar.H1.playTogether(arrayList);
                        AnimatorSet animatorSet2 = fibVar.H1;
                        if (z) {
                            animatorSet2.setDuration(350L);
                            fibVar.H1.setInterpolator(j63.h);
                        } else {
                            animatorSet2.setDuration(250L);
                            fibVar.H1.setInterpolator(hb.w);
                        }
                        fibVar.H1.start();
                        for (i = 0; i < arrayList.size(); i++) {
                            ((Animator) arrayList.get(i)).setDuration(z ? 350L : 250L);
                            ((Animator) arrayList.get(i)).setInterpolator(z ? j63.h : hb.w);
                            ((Animator) arrayList.get(i)).start();
                        }
                        if (!z) {
                            fibVar.Q0(false);
                        }
                        if (fibVar.b2 != z) {
                            fibVar.e0();
                        }
                        fibVar.b2 = z;
                        break;
                    }
                }
                z = false;
                animatorSet = fibVar.H1;
                if (animatorSet != null) {
                }
                fibVar.H1 = new AnimatorSet();
                arrayList = new ArrayList();
                m38 m38Var2 = fibVar.X0;
                Property property3 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(m38Var2, (Property<m38, Float>) property3, max <= 0 ? Math.min(0.0f, ((-max) / 2.0f) - pl.M(8.0f)) : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(fibVar.N0, (Property<f38, Float>) property3, max <= 0 ? Math.min(0, pl.M(40.0f) + (-max)) : 0));
                g7 g7Var2 = fibVar.Q0;
                Property property22 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(g7Var2, (Property<g7, Float>) property22, !z ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(fibVar.v0, (Property<n18, Float>) property22, (z || fibVar.v1) ? 1.0f : 0.0f));
                i18 i18Var2 = fibVar.u0;
                if (z) {
                    f = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(i18Var2, (Property<i18, Float>) property22, f));
                fibVar.U0();
                fibVar.H1.playTogether(arrayList);
                AnimatorSet animatorSet22 = fibVar.H1;
                if (z) {
                }
                fibVar.H1.start();
                while (i < arrayList.size()) {
                }
                if (!z) {
                }
                if (fibVar.b2 != z) {
                }
                fibVar.b2 = z;
                break;
            case 17:
                j38 j38Var = (j38) obj3;
                y28 y28Var = (y28) obj2;
                y4d y4dVar = (y4d) obj;
                if (y4dVar != null) {
                    y28Var.dismiss();
                    j38Var.A0(false);
                    j38Var.c0(j38Var.o0(y4dVar));
                    break;
                }
                break;
            case 18:
                j38 j38Var2 = (j38) obj3;
                bb6 bb6Var = (bb6) obj2;
                pa6 pa6Var = (pa6) obj;
                if (bb6Var != null) {
                    int i6 = j38Var2.z1;
                    bb6Var.w0 = pa6Var;
                    bb6Var.s0.b(i6, pa6Var, false);
                    bb6Var.m();
                    j38Var2.c0(bb6Var);
                    break;
                } else {
                    j38Var2.c0(j38Var2.h0(pa6Var));
                    break;
                }
            case 19:
                wc8 wc8Var = (wc8) obj3;
                xh1 xh1Var = (xh1) obj;
                wc8Var.D3 = xh1Var;
                u86.i1(new pv0(wc8Var, (byte) 9), (TL_stories.TL_premium_boostsStatus) obj2, xh1Var, wc8Var.v1, true);
                ujb ujbVar = wc8Var.D0;
                if (ujbVar != null) {
                    ujbVar.k1 = false;
                    ujbVar.U();
                    break;
                }
                break;
            case 20:
                xo8 xo8Var = (xo8) obj3;
                e eVar = (e) obj2;
                Long l = (Long) obj;
                Bundle bundle2 = new Bundle();
                if (l.longValue() >= 0) {
                    bundle2.putLong("user_id", l.longValue());
                } else {
                    bundle2.putLong("chat_id", -l.longValue());
                }
                eVar.presentFragment(new ProfileActivity(bundle2, null));
                xo8Var.b(false);
                break;
            case 21:
                ProfileActivity profileActivity = (ProfileActivity) obj3;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj2;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) obj;
                RectF rectF = ProfileActivity.a7;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday;
                TL_account.TL_birthday tL_birthday2 = userFull.birthday;
                userFull.flags2 |= 32;
                userFull.birthday = tL_birthday;
                profileActivity.getMessagesController().j2();
                profileActivity.getConnectionsManager().sendRequest(updatebirthday, new du8(profileActivity, userFull, tL_birthday2, b3), 1024);
                break;
            case 22:
                ProfileActivity profileActivity2 = (ProfileActivity) obj3;
                RectF rectF2 = ProfileActivity.a7;
                profileActivity2.getClass();
                ((qd) obj2).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    bjb D = bjb.D(profileActivity2.getParentActivity(), profileActivity2.getCurrentAccount());
                    long a2 = profileActivity2.a();
                    D.O = a2;
                    rib ribVar = D.d1;
                    if (ribVar != null) {
                        ribVar.setDialogId(a2);
                    }
                    D.R(null);
                    break;
                }
                break;
            case 23:
                cz8 cz8Var = (cz8) obj3;
                String str4 = (String) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                TLRPC.Document j2 = g8a.j(tL_messages_stickerSet2, str4);
                if (j2 == null) {
                    StringBuilder p = xq8.p("couldn't find ", str4, " sticker in EmojiAnimations");
                    String[] strArr = fz8.s;
                    ef4.d(p.toString());
                    break;
                } else {
                    ez8 ez8Var = new ez8(null);
                    cz8Var.c = ez8Var;
                    cz8Var.e.add(ez8Var);
                    int f2 = yx3.f();
                    cz8Var.c.M(0);
                    ez8 ez8Var2 = cz8Var.c;
                    String str5 = f2 + "_" + f2 + "_precache";
                    vj8 vj8Var = new vj8(cz8Var, (byte) 21);
                    ez8Var2.getClass();
                    ez8Var2.h1 = new dz8(new Runnable[]{vj8Var});
                    ez8Var2.d0(lr5.b(j2), str5, null, null, tL_messages_stickerSet2, 0);
                    cz8Var.c.I();
                    cz8Var.g[1] = true;
                    cz8Var.a();
                    break;
                }
            case 24:
                ana anaVar = (ana) obj3;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj2;
                String str6 = (String) obj;
                e4b e4bVar = anaVar.e;
                int i7 = tL_starGiftCollection.collection_id;
                e4bVar.getClass();
                TL_stars.updateStarGiftCollection updatestargiftcollection = new TL_stars.updateStarGiftCollection();
                int i8 = e4bVar.a;
                updatestargiftcollection.peer = kh7.s1(i8).j1(e4bVar.b);
                updatestargiftcollection.collection_id = i7;
                updatestargiftcollection.flags |= 1;
                updatestargiftcollection.title = str6;
                ConnectionsManager.getInstance(i8).sendRequest(updatestargiftcollection, null);
                tL_starGiftCollection.title = str6;
                anaVar.f(true);
                break;
            case 25:
                z69 z69Var = (z69) obj3;
                w69 w69Var = (w69) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (!w69Var.G && w69Var.e == null) {
                    z69Var.E0(w69Var, bitmap2);
                    break;
                }
                break;
            case 26:
                ((zm0) obj3).a((HashSet) obj2);
                break;
            case 27:
                tm9 tm9Var = (tm9) obj3;
                xp6 xp6Var = (xp6) obj2;
                String str7 = (String) obj;
                if (!TextUtils.isEmpty(str7)) {
                    Editable text = tm9Var.getText();
                    int spanStart = text.getSpanStart(xp6Var);
                    int spanEnd = text.getSpanEnd(xp6Var);
                    if (spanStart >= 0 && spanEnd >= 0 && (a = xp6.a(str7, tm9Var.getCurrentTextColor(), pl.M(tla.R0 + 4))) != null) {
                        boolean z3 = tm9Var.n2;
                        if (z3) {
                            tm9Var.setLocked(false);
                        }
                        SpannableString spannableString = new SpannableString(" ");
                        spannableString.setSpan(a, 0, 1, 33);
                        int max2 = Math.max(0, Math.min(spanStart, tm9Var.length()));
                        text.replace(max2, Math.max(max2, Math.min(spanEnd, tm9Var.length())), spannableString);
                        tm9Var.setSelection(Math.min(max2 + 1, tm9Var.length()));
                        if (z3) {
                            tm9Var.setLocked(true);
                            break;
                        }
                    }
                }
                break;
            case 28:
                nn9 nn9Var = (nn9) obj3;
                TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) obj2;
                String str8 = (String) obj;
                if (pageblockmath != null) {
                    pageblockmath.source = str8;
                    nn9Var.Q.g3.O(false);
                    break;
                } else {
                    TL_iv.pageBlockMath pageblockmath2 = new TL_iv.pageBlockMath();
                    pageblockmath2.source = str8;
                    nn9Var.Q.T1(pageblockmath2);
                    break;
                }
            default:
                dp9 dp9Var = (dp9) obj3;
                TL_iv.pageBlockMath pageblockmath3 = (TL_iv.pageBlockMath) obj2;
                String str9 = (String) obj;
                dp9Var.getClass();
                if (!TextUtils.equals(str9, pageblockmath3.source)) {
                    rn9 rn9Var = dp9Var.R3;
                    if (rn9Var != null) {
                        rn9Var.d();
                    }
                    pageblockmath3.source = str9;
                    dp9Var.g3.O(false);
                    rn9 rn9Var2 = dp9Var.R3;
                    if (rn9Var2 != null) {
                        rn9Var2.h();
                    }
                    dp9Var.p3.onContentChanged();
                    break;
                }
                break;
        }
    }
}
