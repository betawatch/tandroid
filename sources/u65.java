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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u65 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ u65(Object obj, Object obj2, byte b) {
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
    @Override // qic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        TLRPC.Document document;
        boolean z;
        AnimatorSet animatorSet;
        ArrayList arrayList;
        int i;
        mp6 a;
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
                z65 z65Var = (z65) obj3;
                z65Var.k = false;
                es7.f(z65Var.a).k(256, new Object[0]);
                ((y0d) obj2).a((String) obj);
                break;
            case 1:
                ((m65) obj3).close();
                ((u65) obj2).a((String) obj);
                break;
            case 2:
                ol.d3(new ph4(obj3, obj2, obj, (byte) 13));
                break;
            case 3:
                ((s85) obj3).h = false;
                ((y75) obj2).a(null, (String) obj);
                break;
            case 4:
                ((m65) obj3).close();
                ((st) obj2).a((String) obj);
                break;
            case 5:
                ((m65) obj3).close();
                ((st) obj2).a((String) obj);
                break;
            case 6:
                qc5 qc5Var = (qc5) obj3;
                ((tb) obj2).setVisibility(0);
                qc5Var.c = (Bitmap) obj;
                Paint paint = new Paint(1);
                qc5Var.d = paint;
                Bitmap bitmap = qc5Var.c;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                qc5Var.e = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                ol.i(colorMatrix, xtb.I.o() ? 0.05f : 0.25f);
                ol.h(colorMatrix, xtb.I.o() ? -0.02f : -0.04f);
                qc5Var.d.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            case 7:
                ca6 ca6Var = (ca6) obj3;
                TLRPC.User[] userArr = (TLRPC.User[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ca6Var.c();
                if (user != null) {
                    long j = userArr[0].id;
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    ca6Var.u(new ba6(bundle, user, userArr, j), false);
                    break;
                }
                break;
            case 8:
                pj8 pj8Var = (pj8) obj3;
                de6 de6Var = (de6) obj2;
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                if (pj8Var != null) {
                    pj8Var.a();
                }
                if (de6Var != null) {
                    de6Var.c(surfaceTexture);
                    break;
                } else if (surfaceTexture != null) {
                    surfaceTexture.release();
                    break;
                }
                break;
            case 9:
                rm7 rm7Var = (rm7) obj3;
                String str = (String) obj2;
                List<TLRPC.User> list = (List) obj;
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = rm7Var.W1;
                arrayList2.clear();
                if (list != null) {
                    for (TLRPC.User user2 : list) {
                        if (user2 != null && !hashSet.contains(Long.valueOf(user2.id)) && rm7Var.T0(user2)) {
                            arrayList2.add(user2);
                            hashSet.add(Long.valueOf(user2.id));
                        }
                    }
                }
                Boolean bool = rm7Var.i2;
                if (bool == null || !bool.booleanValue()) {
                    rm7Var.W0(true, true);
                    break;
                } else {
                    u65 u65Var = new u65(rm7Var, hashSet, (byte) 10);
                    zg7 s1 = zg7.s1(ygc.t0);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(ygc.t0);
                    if (str == null || str.isEmpty()) {
                        ol.d3(new e00(u65Var, (byte) 19));
                    } else {
                        TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                        tL_contacts_search.q = str;
                        tL_contacts_search.limit = 50;
                        i2 = connectionsManager.sendRequest(tL_contacts_search, new xl(s1, u65Var, (byte) 3));
                    }
                    rm7Var.d2 = i2;
                    break;
                }
                break;
            case 10:
                rm7 rm7Var2 = (rm7) obj3;
                HashSet hashSet2 = (HashSet) obj2;
                List<TLRPC.User> list2 = (List) obj;
                if (list2 != null) {
                    for (TLRPC.User user3 : list2) {
                        if (user3 != null && !hashSet2.contains(Long.valueOf(user3.id)) && rm7Var2.T0(user3)) {
                            rm7Var2.W1.add(user3);
                            hashSet2.add(Long.valueOf(user3.id));
                        }
                    }
                }
                rm7Var2.W0(true, true);
                break;
            case 11:
                up7 up7Var = (up7) obj3;
                String str2 = (String) obj2;
                TLRPC.User user4 = (TLRPC.User) obj;
                if (user4 == null) {
                    up7Var.G1.setImageDrawable(null);
                    up7Var.p1.setText(ol.F2(ol.O2(pf6.M0(2131748021, null), -1, 0, new sp7(up7Var, str2, objArr == true ? 1 : 0), null), true, ol.M(2.6666667f), ol.M(1.0f)));
                } else {
                    Drawable mutate = up7Var.getContext().getResources().getDrawable(R.drawable.msg_text_check).mutate();
                    vub.x(up7Var.G1, mutate, xtb.v6, up7Var.H0, PorterDuff.Mode.SRC_IN);
                    up7Var.G1.setImageDrawable(mutate);
                    boolean z2 = user4.contact;
                    na6 na6Var = up7Var.p1;
                    if (z2) {
                        na6Var.setText(ol.F2(ol.O2(pf6.M0(2131748022, null), -1, 0, new sp7(up7Var, user4, b3), null), true, ol.M(2.6666667f), ol.M(1.0f)));
                    } else {
                        na6Var.setText(pf6.M0(2131748020, null));
                    }
                }
                up7Var.D0(false);
                break;
            case 12:
                ArrayList arrayList3 = (ArrayList) obj3;
                af0[] af0VarArr = (af0[]) obj2;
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
                            af0VarArr[i3].k(dr5.b(document), "40_40", dr5.c(qe4.x(document.thumbs, 40, false, null, false), document), "40_40", sx3.f(str3), null);
                        }
                    }
                    break;
                }
                break;
            case 13:
                ((String[]) obj3)[0] = (String) obj;
                ((qv7) obj2).run();
                break;
            case 14:
                gy7.v((TL_stars.TL_starGiftUnique) obj3, pf6.a0(null, null, ((Boolean) obj).booleanValue() ? 2131749463 : 2131749573, (String) obj2));
                break;
            case 15:
                ((ty7) obj3).g0((View) obj2, (String) obj);
                break;
            case 16:
                sgb sgbVar = (sgb) obj3;
                nhb nhbVar = (nhb) obj2;
                int max = Math.max(0, Math.max(((Integer) obj).intValue() - nhbVar.getBottomPadding2(), sgbVar.r2 - nhbVar.getPaddingUnderContainer()));
                sgbVar.S();
                if (max > 0) {
                    j64 j64Var = sgbVar.D0;
                    if ((j64Var instanceof qrb) && ((qrb) j64Var).getEditText().isFocused()) {
                        z = true;
                        animatorSet = sgbVar.H1;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        sgbVar.H1 = new AnimatorSet();
                        arrayList = new ArrayList();
                        f28 f28Var = sgbVar.X0;
                        Property property = View.TRANSLATION_Y;
                        arrayList.add(ObjectAnimator.ofFloat(f28Var, (Property<f28, Float>) property, max <= 0 ? Math.min(0.0f, ((-max) / 2.0f) - ol.M(8.0f)) : 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(sgbVar.N0, (Property<y18, Float>) property, max <= 0 ? Math.min(0, ol.M(40.0f) + (-max)) : 0));
                        f7 f7Var = sgbVar.Q0;
                        Property property2 = View.ALPHA;
                        arrayList.add(ObjectAnimator.ofFloat(f7Var, (Property<f7, Float>) property2, !z ? 0.0f : 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(sgbVar.v0, (Property<g08, Float>) property2, (z || sgbVar.v1) ? 1.0f : 0.0f));
                        b08 b08Var = sgbVar.u0;
                        if (z && !sgbVar.v1) {
                            f = 0.0f;
                        }
                        arrayList.add(ObjectAnimator.ofFloat(b08Var, (Property<b08, Float>) property2, f));
                        sgbVar.U0();
                        sgbVar.H1.playTogether(arrayList);
                        AnimatorSet animatorSet2 = sgbVar.H1;
                        if (z) {
                            animatorSet2.setDuration(350L);
                            sgbVar.H1.setInterpolator(j63.h);
                        } else {
                            animatorSet2.setDuration(250L);
                            sgbVar.H1.setInterpolator(hb.w);
                        }
                        sgbVar.H1.start();
                        for (i = 0; i < arrayList.size(); i++) {
                            ((Animator) arrayList.get(i)).setDuration(z ? 350L : 250L);
                            ((Animator) arrayList.get(i)).setInterpolator(z ? j63.h : hb.w);
                            ((Animator) arrayList.get(i)).start();
                        }
                        if (!z) {
                            sgbVar.Q0(false);
                        }
                        if (sgbVar.b2 != z) {
                            sgbVar.e0();
                        }
                        sgbVar.b2 = z;
                        break;
                    }
                }
                z = false;
                animatorSet = sgbVar.H1;
                if (animatorSet != null) {
                }
                sgbVar.H1 = new AnimatorSet();
                arrayList = new ArrayList();
                f28 f28Var2 = sgbVar.X0;
                Property property3 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(f28Var2, (Property<f28, Float>) property3, max <= 0 ? Math.min(0.0f, ((-max) / 2.0f) - ol.M(8.0f)) : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(sgbVar.N0, (Property<y18, Float>) property3, max <= 0 ? Math.min(0, ol.M(40.0f) + (-max)) : 0));
                f7 f7Var2 = sgbVar.Q0;
                Property property22 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(f7Var2, (Property<f7, Float>) property22, !z ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(sgbVar.v0, (Property<g08, Float>) property22, (z || sgbVar.v1) ? 1.0f : 0.0f));
                b08 b08Var2 = sgbVar.u0;
                if (z) {
                    f = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(b08Var2, (Property<b08, Float>) property22, f));
                sgbVar.U0();
                sgbVar.H1.playTogether(arrayList);
                AnimatorSet animatorSet22 = sgbVar.H1;
                if (z) {
                }
                sgbVar.H1.start();
                while (i < arrayList.size()) {
                }
                if (!z) {
                }
                if (sgbVar.b2 != z) {
                }
                sgbVar.b2 = z;
                break;
            case 17:
                c28 c28Var = (c28) obj3;
                r18 r18Var = (r18) obj2;
                j3d j3dVar = (j3d) obj;
                if (j3dVar != null) {
                    r18Var.dismiss();
                    c28Var.A0(false);
                    c28Var.c0(c28Var.o0(j3dVar));
                    break;
                }
                break;
            case 18:
                c28 c28Var2 = (c28) obj3;
                qa6 qa6Var = (qa6) obj2;
                ea6 ea6Var = (ea6) obj;
                if (qa6Var != null) {
                    int i6 = c28Var2.z1;
                    qa6Var.w0 = ea6Var;
                    qa6Var.s0.b(i6, ea6Var, false);
                    qa6Var.m();
                    c28Var2.c0(qa6Var);
                    break;
                } else {
                    c28Var2.c0(c28Var2.h0(ea6Var));
                    break;
                }
            case 19:
                ob8 ob8Var = (ob8) obj3;
                xh1 xh1Var = (xh1) obj;
                ob8Var.D3 = xh1Var;
                j86.i1(new ov0(ob8Var, (byte) 9), (TL_stories.TL_premium_boostsStatus) obj2, xh1Var, ob8Var.v1, true);
                hib hibVar = ob8Var.D0;
                if (hibVar != null) {
                    hibVar.k1 = false;
                    hibVar.U();
                    break;
                }
                break;
            case 20:
                pn8 pn8Var = (pn8) obj3;
                e eVar = (e) obj2;
                Long l = (Long) obj;
                Bundle bundle2 = new Bundle();
                if (l.longValue() >= 0) {
                    bundle2.putLong("user_id", l.longValue());
                } else {
                    bundle2.putLong("chat_id", -l.longValue());
                }
                eVar.presentFragment(new ProfileActivity(bundle2, null));
                pn8Var.b(false);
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
                profileActivity.getConnectionsManager().sendRequest(updatebirthday, new ts8(profileActivity, userFull, tL_birthday2, b2), 1024);
                break;
            case 22:
                ProfileActivity profileActivity2 = (ProfileActivity) obj3;
                RectF rectF2 = ProfileActivity.Z6;
                profileActivity2.getClass();
                ((pd) obj2).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    ohb D = ohb.D(profileActivity2.getParentActivity(), profileActivity2.getCurrentAccount());
                    long a2 = profileActivity2.a();
                    D.O = a2;
                    ehb ehbVar = D.d1;
                    if (ehbVar != null) {
                        ehbVar.setDialogId(a2);
                    }
                    D.R(null);
                    break;
                }
                break;
            case 23:
                ux8 ux8Var = (ux8) obj3;
                String str4 = (String) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                TLRPC.Document j2 = y6a.j(tL_messages_stickerSet2, str4);
                if (j2 == null) {
                    StringBuilder p = op8.p("couldn't find ", str4, " sticker in EmojiAnimations");
                    String[] strArr = xx8.s;
                    ve4.d(p.toString());
                    break;
                } else {
                    wx8 wx8Var = new wx8(null);
                    ux8Var.c = wx8Var;
                    ux8Var.e.add(wx8Var);
                    int f2 = wx3.f();
                    ux8Var.c.M(0);
                    wx8 wx8Var2 = ux8Var.c;
                    String str5 = f2 + "_" + f2 + "_precache";
                    rj8 rj8Var = new rj8(ux8Var, (byte) 16);
                    wx8Var2.getClass();
                    wx8Var2.h1 = new vx8(new Runnable[]{rj8Var});
                    wx8Var2.d0(dr5.b(j2), str5, null, null, tL_messages_stickerSet2, 0);
                    ux8Var.c.I();
                    ux8Var.g[1] = true;
                    ux8Var.a();
                    break;
                }
            case 24:
                rla rlaVar = (rla) obj3;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj2;
                String str6 = (String) obj;
                s2b s2bVar = rlaVar.e;
                int i7 = tL_starGiftCollection.collection_id;
                s2bVar.getClass();
                TL_stars.updateStarGiftCollection updatestargiftcollection = new TL_stars.updateStarGiftCollection();
                int i8 = s2bVar.a;
                updatestargiftcollection.peer = zg7.s1(i8).j1(s2bVar.b);
                updatestargiftcollection.collection_id = i7;
                updatestargiftcollection.flags |= 1;
                updatestargiftcollection.title = str6;
                ConnectionsManager.getInstance(i8).sendRequest(updatestargiftcollection, null);
                tL_starGiftCollection.title = str6;
                rlaVar.f(true);
                break;
            case 25:
                q59 q59Var = (q59) obj3;
                n59 n59Var = (n59) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (!n59Var.G && n59Var.e == null) {
                    q59Var.E0(n59Var, bitmap2);
                    break;
                }
                break;
            case 26:
                ((ym0) obj3).a((HashSet) obj2);
                break;
            case 27:
                nl9 nl9Var = (nl9) obj3;
                Object obj4 = (mp6) obj2;
                String str7 = (String) obj;
                if (!TextUtils.isEmpty(str7)) {
                    Editable text = nl9Var.getText();
                    int spanStart = text.getSpanStart(obj4);
                    int spanEnd = text.getSpanEnd(obj4);
                    if (spanStart >= 0 && spanEnd >= 0 && (a = mp6.a(str7, nl9Var.getCurrentTextColor(), ol.M(mka.R0 + 4))) != null) {
                        boolean z3 = nl9Var.n2;
                        if (z3) {
                            nl9Var.setLocked(false);
                        }
                        SpannableString spannableString = new SpannableString(" ");
                        spannableString.setSpan(a, 0, 1, 33);
                        int max2 = Math.max(0, Math.min(spanStart, nl9Var.length()));
                        text.replace(max2, Math.max(max2, Math.min(spanEnd, nl9Var.length())), spannableString);
                        nl9Var.setSelection(Math.min(max2 + 1, nl9Var.length()));
                        if (z3) {
                            nl9Var.setLocked(true);
                            break;
                        }
                    }
                }
                break;
            case 28:
                hm9 hm9Var = (hm9) obj3;
                TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) obj2;
                String str8 = (String) obj;
                if (pageblockmath != null) {
                    pageblockmath.source = str8;
                    hm9Var.Q.g3.O(false);
                    break;
                } else {
                    TL_iv.pageBlockMath pageblockmath2 = new TL_iv.pageBlockMath();
                    pageblockmath2.source = str8;
                    hm9Var.Q.U1(pageblockmath2);
                    break;
                }
            default:
                yn9 yn9Var = (yn9) obj3;
                TL_iv.pageBlockMath pageblockmath3 = (TL_iv.pageBlockMath) obj2;
                String str9 = (String) obj;
                yn9Var.getClass();
                if (!TextUtils.equals(str9, pageblockmath3.source)) {
                    lm9 lm9Var = yn9Var.R3;
                    if (lm9Var != null) {
                        lm9Var.d();
                    }
                    pageblockmath3.source = str9;
                    yn9Var.g3.O(false);
                    lm9 lm9Var2 = yn9Var.R3;
                    if (lm9Var2 != null) {
                        lm9Var2.h();
                    }
                    yn9Var.p3.onContentChanged();
                    break;
                }
                break;
        }
    }
}
