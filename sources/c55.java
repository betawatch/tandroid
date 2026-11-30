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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c55 implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ c55(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02df  */
    @Override // ngc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        TLRPC.Document document;
        boolean z;
        AnimatorSet animatorSet;
        ArrayList arrayList;
        int i;
        vn6 a;
        byte b = this.a;
        float f = 1.0f;
        byte b2 = 4;
        byte b3 = 1;
        int i2 = 0;
        Object[] objArr = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                h55 h55Var = (h55) obj3;
                h55Var.k = false;
                lq7.f(h55Var.a).k(256, new Object[0]);
                ((zyc) obj2).a((String) obj);
                break;
            case 1:
                ((u45) obj3).close();
                ((c55) obj2).a((String) obj);
                break;
            case 2:
                hl.d3(new uf4(obj3, obj2, obj, (byte) 14));
                break;
            case 3:
                ((a75) obj3).h = false;
                ((g65) obj2).a(null, (String) obj);
                break;
            case 4:
                ((u45) obj3).close();
                ((ft) obj2).a((String) obj);
                break;
            case 5:
                ((u45) obj3).close();
                ((ft) obj2).a((String) obj);
                break;
            case 6:
                ya5 ya5Var = (ya5) obj3;
                ((tb) obj2).setVisibility(0);
                ya5Var.c = (Bitmap) obj;
                Paint paint = new Paint(1);
                ya5Var.d = paint;
                Bitmap bitmap = ya5Var.c;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                ya5Var.e = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                hl.i(colorMatrix, xrb.I.o() ? 0.05f : 0.25f);
                hl.h(colorMatrix, xrb.I.o() ? -0.02f : -0.04f);
                ya5Var.d.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            case 7:
                k86 k86Var = (k86) obj3;
                TLRPC.User[] userArr = (TLRPC.User[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                k86Var.c();
                if (user != null) {
                    long j = userArr[0].id;
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    k86Var.u(new j86(bundle, user, userArr, j), false);
                    break;
                }
                break;
            case 8:
                uh8 uh8Var = (uh8) obj3;
                lc6 lc6Var = (lc6) obj2;
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                if (uh8Var != null) {
                    uh8Var.a();
                }
                if (lc6Var != null) {
                    lc6Var.c(surfaceTexture);
                    break;
                } else if (surfaceTexture != null) {
                    surfaceTexture.release();
                    break;
                }
                break;
            case 9:
                bl7 bl7Var = (bl7) obj3;
                String str = (String) obj2;
                List<TLRPC.User> list = (List) obj;
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = bl7Var.a2;
                arrayList2.clear();
                if (list != null) {
                    for (TLRPC.User user2 : list) {
                        if (user2 != null && !hashSet.contains(Long.valueOf(user2.id)) && bl7Var.Z0(user2)) {
                            arrayList2.add(user2);
                            hashSet.add(Long.valueOf(user2.id));
                        }
                    }
                }
                Boolean bool = bl7Var.m2;
                if (bool == null || !bool.booleanValue()) {
                    bl7Var.c1(true, true);
                    break;
                } else {
                    c55 c55Var = new c55(bl7Var, hashSet, (byte) 10);
                    ef7 s1 = ef7.s1(wec.t0);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(wec.t0);
                    if (str == null || str.isEmpty()) {
                        hl.d3(new oz(c55Var, (byte) 17));
                    } else {
                        TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                        tL_contacts_search.q = str;
                        tL_contacts_search.limit = 50;
                        i2 = connectionsManager.sendRequest(tL_contacts_search, new ql(s1, c55Var, (byte) 3));
                    }
                    bl7Var.h2 = i2;
                    break;
                }
                break;
            case 10:
                bl7 bl7Var2 = (bl7) obj3;
                HashSet hashSet2 = (HashSet) obj2;
                List<TLRPC.User> list2 = (List) obj;
                if (list2 != null) {
                    for (TLRPC.User user3 : list2) {
                        if (user3 != null && !hashSet2.contains(Long.valueOf(user3.id)) && bl7Var2.Z0(user3)) {
                            bl7Var2.a2.add(user3);
                            hashSet2.add(Long.valueOf(user3.id));
                        }
                    }
                }
                bl7Var2.c1(true, true);
                break;
            case 11:
                eo7 eo7Var = (eo7) obj3;
                String str2 = (String) obj2;
                TLRPC.User user4 = (TLRPC.User) obj;
                if (user4 == null) {
                    eo7Var.K1.setImageDrawable(null);
                    eo7Var.t1.setText(hl.F2(hl.O2(xd6.M0(2131748024, null), -1, 0, new co7(eo7Var, str2, objArr == true ? 1 : 0), null), true, hl.M(2.6666667f), hl.M(1.0f)));
                } else {
                    Drawable mutate = eo7Var.getContext().getResources().getDrawable(R.drawable.msg_text_check).mutate();
                    vsb.x(eo7Var.K1, mutate, xrb.v6, eo7Var.J0, PorterDuff.Mode.SRC_IN);
                    eo7Var.K1.setImageDrawable(mutate);
                    boolean z2 = user4.contact;
                    v86 v86Var = eo7Var.t1;
                    if (z2) {
                        v86Var.setText(hl.F2(hl.O2(xd6.M0(2131748025, null), -1, 0, new co7(eo7Var, user4, b3), null), true, hl.M(2.6666667f), hl.M(1.0f)));
                    } else {
                        v86Var.setText(xd6.M0(2131748023, null));
                    }
                }
                eo7Var.J0(false);
                break;
            case 12:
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
                            de0VarArr[i3].k(mp5.b(document), "40_40", mp5.c(zc4.x(document.thumbs, 40, false, null, false), document), "40_40", bw3.f(str3), null);
                        }
                    }
                    break;
                }
                break;
            case 13:
                ((String[]) obj3)[0] = (String) obj;
                ((vt7) obj2).run();
                break;
            case 14:
                lw7.v((TL_stars.TL_starGiftUnique) obj3, xd6.a0(null, null, ((Boolean) obj).booleanValue() ? 2131749463 : 2131749573, (String) obj2));
                break;
            case 15:
                ((yw7) obj3).f0((View) obj2, (String) obj);
                break;
            case 16:
                ueb uebVar = (ueb) obj3;
                pfb pfbVar = (pfb) obj2;
                int max = Math.max(0, Math.max(((Integer) obj).intValue() - pfbVar.getBottomPadding2(), uebVar.n2 - pfbVar.getPaddingUnderContainer()));
                uebVar.R();
                if (max > 0) {
                    t44 t44Var = uebVar.z0;
                    if ((t44Var instanceof ppb) && ((ppb) t44Var).getEditText().isFocused()) {
                        z = true;
                        animatorSet = uebVar.D1;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        uebVar.D1 = new AnimatorSet();
                        arrayList = new ArrayList();
                        k08 k08Var = uebVar.T0;
                        Property property = View.TRANSLATION_Y;
                        arrayList.add(ObjectAnimator.ofFloat(k08Var, (Property<k08, Float>) property, max <= 0 ? Math.min(0.0f, ((-max) / 2.0f) - hl.M(8.0f)) : 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(uebVar.J0, (Property<d08, Float>) property, max <= 0 ? Math.min(0, hl.M(40.0f) + (-max)) : 0));
                        f7 f7Var = uebVar.M0;
                        Property property2 = View.ALPHA;
                        arrayList.add(ObjectAnimator.ofFloat(f7Var, (Property<f7, Float>) property2, !z ? 0.0f : 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(uebVar.r0, (Property<ly7, Float>) property2, (z || uebVar.r1) ? 1.0f : 0.0f));
                        gy7 gy7Var = uebVar.q0;
                        if (z && !uebVar.r1) {
                            f = 0.0f;
                        }
                        arrayList.add(ObjectAnimator.ofFloat(gy7Var, (Property<gy7, Float>) property2, f));
                        uebVar.S0();
                        uebVar.D1.playTogether(arrayList);
                        AnimatorSet animatorSet2 = uebVar.D1;
                        if (z) {
                            animatorSet2.setDuration(350L);
                            uebVar.D1.setInterpolator(v43.h);
                        } else {
                            animatorSet2.setDuration(250L);
                            uebVar.D1.setInterpolator(hb.w);
                        }
                        uebVar.D1.start();
                        for (i = 0; i < arrayList.size(); i++) {
                            ((Animator) arrayList.get(i)).setDuration(z ? 350L : 250L);
                            ((Animator) arrayList.get(i)).setInterpolator(z ? v43.h : hb.w);
                            ((Animator) arrayList.get(i)).start();
                        }
                        if (!z) {
                            uebVar.O0(false);
                        }
                        if (uebVar.X1 != z) {
                            uebVar.c0();
                        }
                        uebVar.X1 = z;
                        break;
                    }
                }
                z = false;
                animatorSet = uebVar.D1;
                if (animatorSet != null) {
                }
                uebVar.D1 = new AnimatorSet();
                arrayList = new ArrayList();
                k08 k08Var2 = uebVar.T0;
                Property property3 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(k08Var2, (Property<k08, Float>) property3, max <= 0 ? Math.min(0.0f, ((-max) / 2.0f) - hl.M(8.0f)) : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(uebVar.J0, (Property<d08, Float>) property3, max <= 0 ? Math.min(0, hl.M(40.0f) + (-max)) : 0));
                f7 f7Var2 = uebVar.M0;
                Property property22 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(f7Var2, (Property<f7, Float>) property22, !z ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(uebVar.r0, (Property<ly7, Float>) property22, (z || uebVar.r1) ? 1.0f : 0.0f));
                gy7 gy7Var2 = uebVar.q0;
                if (z) {
                    f = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(gy7Var2, (Property<gy7, Float>) property22, f));
                uebVar.S0();
                uebVar.D1.playTogether(arrayList);
                AnimatorSet animatorSet22 = uebVar.D1;
                if (z) {
                }
                uebVar.D1.start();
                while (i < arrayList.size()) {
                }
                if (!z) {
                }
                if (uebVar.X1 != z) {
                }
                uebVar.X1 = z;
                break;
            case 17:
                h08 h08Var = (h08) obj3;
                wz7 wz7Var = (wz7) obj2;
                g1d g1dVar = (g1d) obj;
                if (g1dVar != null) {
                    wz7Var.dismiss();
                    h08Var.y0(false);
                    h08Var.a0(h08Var.m0(g1dVar));
                    break;
                }
                break;
            case 18:
                h08 h08Var2 = (h08) obj3;
                y86 y86Var = (y86) obj2;
                m86 m86Var = (m86) obj;
                if (y86Var != null) {
                    int i6 = h08Var2.v1;
                    y86Var.w0 = m86Var;
                    y86Var.s0.b(i6, m86Var, false);
                    y86Var.m();
                    h08Var2.a0(y86Var);
                    break;
                } else {
                    h08Var2.a0(h08Var2.f0(m86Var));
                    break;
                }
            case 19:
                t98 t98Var = (t98) obj3;
                yg1 yg1Var = (yg1) obj;
                t98Var.z3 = yg1Var;
                s66.o1(new qu0(t98Var, (byte) 9), (TL_stories.TL_premium_boostsStatus) obj2, yg1Var, t98Var.r1, true);
                jgb jgbVar = t98Var.z0;
                if (jgbVar != null) {
                    jgbVar.k1 = false;
                    jgbVar.U();
                    break;
                }
                break;
            case 20:
                ul8 ul8Var = (ul8) obj3;
                e eVar = (e) obj2;
                Long l = (Long) obj;
                Bundle bundle2 = new Bundle();
                if (l.longValue() >= 0) {
                    bundle2.putLong("user_id", l.longValue());
                } else {
                    bundle2.putLong("chat_id", -l.longValue());
                }
                eVar.presentFragment(new ProfileActivity(bundle2, null));
                ul8Var.b(false);
                break;
            case 21:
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
                profileActivity.getConnectionsManager().sendRequest(updatebirthday, new yq8(profileActivity, userFull, tL_birthday2, b2), 1024);
                break;
            case 22:
                ProfileActivity profileActivity2 = (ProfileActivity) obj3;
                RectF rectF2 = ProfileActivity.Z6;
                profileActivity2.getClass();
                ((id) obj2).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    qfb D = qfb.D(profileActivity2.getParentActivity(), profileActivity2.getCurrentAccount());
                    long a2 = profileActivity2.a();
                    D.O = a2;
                    gfb gfbVar = D.d1;
                    if (gfbVar != null) {
                        gfbVar.setDialogId(a2);
                    }
                    D.R(null);
                    break;
                }
                break;
            case 23:
                zv8 zv8Var = (zv8) obj3;
                String str4 = (String) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                TLRPC.Document j2 = f5a.j(tL_messages_stickerSet2, str4);
                if (j2 == null) {
                    StringBuilder p = tn8.p("couldn't find ", str4, " sticker in EmojiAnimations");
                    String[] strArr = cw8.s;
                    ed4.d(p.toString());
                    break;
                } else {
                    bw8 bw8Var = new bw8(null);
                    zv8Var.c = bw8Var;
                    zv8Var.e.add(bw8Var);
                    int f2 = fw3.f();
                    zv8Var.c.M(0);
                    bw8 bw8Var2 = zv8Var.c;
                    String str5 = f2 + "_" + f2 + "_precache";
                    hk8 hk8Var = new hk8(zv8Var, (byte) 13);
                    bw8Var2.getClass();
                    bw8Var2.h1 = new aw8(new Runnable[]{hk8Var});
                    bw8Var2.d0(mp5.b(j2), str5, null, null, tL_messages_stickerSet2, 0);
                    zv8Var.c.I();
                    zv8Var.g[1] = true;
                    zv8Var.a();
                    break;
                }
            case 24:
                wja wjaVar = (wja) obj3;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj2;
                String str6 = (String) obj;
                t0b t0bVar = wjaVar.e;
                int i7 = tL_starGiftCollection.collection_id;
                t0bVar.getClass();
                TL_stars.updateStarGiftCollection updatestargiftcollection = new TL_stars.updateStarGiftCollection();
                int i8 = t0bVar.a;
                updatestargiftcollection.peer = ef7.s1(i8).j1(t0bVar.b);
                updatestargiftcollection.collection_id = i7;
                updatestargiftcollection.flags |= 1;
                updatestargiftcollection.title = str6;
                ConnectionsManager.getInstance(i8).sendRequest(updatestargiftcollection, null);
                tL_starGiftCollection.title = str6;
                wjaVar.f(true);
                break;
            case 25:
                v39 v39Var = (v39) obj3;
                s39 s39Var = (s39) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (!s39Var.G && s39Var.e == null) {
                    v39Var.E0(s39Var, bitmap2);
                    break;
                }
                break;
            case 26:
                ((bm0) obj3).a((HashSet) obj2);
                break;
            case 27:
                tj9 tj9Var = (tj9) obj3;
                Object obj4 = (vn6) obj2;
                String str7 = (String) obj;
                if (!TextUtils.isEmpty(str7)) {
                    Editable text = tj9Var.getText();
                    int spanStart = text.getSpanStart(obj4);
                    int spanEnd = text.getSpanEnd(obj4);
                    if (spanStart >= 0 && spanEnd >= 0 && (a = vn6.a(str7, tj9Var.getCurrentTextColor(), hl.M(qia.S0 + 4))) != null) {
                        boolean z3 = tj9Var.n2;
                        if (z3) {
                            tj9Var.setLocked(false);
                        }
                        SpannableString spannableString = new SpannableString(" ");
                        spannableString.setSpan(a, 0, 1, 33);
                        int max2 = Math.max(0, Math.min(spanStart, tj9Var.length()));
                        text.replace(max2, Math.max(max2, Math.min(spanEnd, tj9Var.length())), spannableString);
                        tj9Var.setSelection(Math.min(max2 + 1, tj9Var.length()));
                        if (z3) {
                            tj9Var.setLocked(true);
                            break;
                        }
                    }
                }
                break;
            case 28:
                nk9 nk9Var = (nk9) obj3;
                TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) obj2;
                String str8 = (String) obj;
                if (pageblockmath != null) {
                    pageblockmath.source = str8;
                    nk9Var.Q.g3.O(false);
                    break;
                } else {
                    TL_iv.pageBlockMath pageblockmath2 = new TL_iv.pageBlockMath();
                    pageblockmath2.source = str8;
                    nk9Var.Q.Q1(pageblockmath2);
                    break;
                }
            default:
                em9 em9Var = (em9) obj3;
                TL_iv.pageBlockMath pageblockmath3 = (TL_iv.pageBlockMath) obj2;
                String str9 = (String) obj;
                em9Var.getClass();
                if (!TextUtils.equals(str9, pageblockmath3.source)) {
                    rk9 rk9Var = em9Var.R3;
                    if (rk9Var != null) {
                        rk9Var.d();
                    }
                    pageblockmath3.source = str9;
                    em9Var.g3.O(false);
                    rk9 rk9Var2 = em9Var.R3;
                    if (rk9Var2 != null) {
                        rk9Var2.h();
                    }
                    em9Var.p3.onContentChanged();
                    break;
                }
                break;
        }
    }
}
