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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t65 implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ t65(Object obj, Object obj2, byte b) {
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
    @Override // pic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        TLRPC.Document document;
        boolean z;
        AnimatorSet animatorSet;
        ArrayList arrayList;
        int i;
        lp6 a;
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
                y65 y65Var = (y65) obj3;
                y65Var.k = false;
                ds7.f(y65Var.a).k(256, new Object[0]);
                ((x0d) obj2).a((String) obj);
                break;
            case 1:
                ((l65) obj3).close();
                ((t65) obj2).a((String) obj);
                break;
            case 2:
                ol.d3(new oh4(obj3, obj2, obj, (byte) 13));
                break;
            case 3:
                ((r85) obj3).h = false;
                ((x75) obj2).a(null, (String) obj);
                break;
            case 4:
                ((l65) obj3).close();
                ((st) obj2).a((String) obj);
                break;
            case 5:
                ((l65) obj3).close();
                ((st) obj2).a((String) obj);
                break;
            case 6:
                pc5 pc5Var = (pc5) obj3;
                ((tb) obj2).setVisibility(0);
                pc5Var.c = (Bitmap) obj;
                Paint paint = new Paint(1);
                pc5Var.d = paint;
                Bitmap bitmap = pc5Var.c;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                pc5Var.e = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                ol.i(colorMatrix, wtb.I.o() ? 0.05f : 0.25f);
                ol.h(colorMatrix, wtb.I.o() ? -0.02f : -0.04f);
                pc5Var.d.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            case 7:
                ba6 ba6Var = (ba6) obj3;
                TLRPC.User[] userArr = (TLRPC.User[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ba6Var.c();
                if (user != null) {
                    long j = userArr[0].id;
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    ba6Var.u(new aa6(bundle, user, userArr, j), false);
                    break;
                }
                break;
            case 8:
                oj8 oj8Var = (oj8) obj3;
                ce6 ce6Var = (ce6) obj2;
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                if (oj8Var != null) {
                    oj8Var.a();
                }
                if (ce6Var != null) {
                    ce6Var.c(surfaceTexture);
                    break;
                } else if (surfaceTexture != null) {
                    surfaceTexture.release();
                    break;
                }
                break;
            case 9:
                qm7 qm7Var = (qm7) obj3;
                String str = (String) obj2;
                List<TLRPC.User> list = (List) obj;
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = qm7Var.W1;
                arrayList2.clear();
                if (list != null) {
                    for (TLRPC.User user2 : list) {
                        if (user2 != null && !hashSet.contains(Long.valueOf(user2.id)) && qm7Var.T0(user2)) {
                            arrayList2.add(user2);
                            hashSet.add(Long.valueOf(user2.id));
                        }
                    }
                }
                Boolean bool = qm7Var.i2;
                if (bool == null || !bool.booleanValue()) {
                    qm7Var.W0(true, true);
                    break;
                } else {
                    t65 t65Var = new t65(qm7Var, hashSet, (byte) 10);
                    yg7 s1 = yg7.s1(xgc.t0);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(xgc.t0);
                    if (str == null || str.isEmpty()) {
                        ol.d3(new e00(t65Var, (byte) 19));
                    } else {
                        TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                        tL_contacts_search.q = str;
                        tL_contacts_search.limit = 50;
                        i2 = connectionsManager.sendRequest(tL_contacts_search, new xl(s1, t65Var, (byte) 3));
                    }
                    qm7Var.d2 = i2;
                    break;
                }
                break;
            case 10:
                qm7 qm7Var2 = (qm7) obj3;
                HashSet hashSet2 = (HashSet) obj2;
                List<TLRPC.User> list2 = (List) obj;
                if (list2 != null) {
                    for (TLRPC.User user3 : list2) {
                        if (user3 != null && !hashSet2.contains(Long.valueOf(user3.id)) && qm7Var2.T0(user3)) {
                            qm7Var2.W1.add(user3);
                            hashSet2.add(Long.valueOf(user3.id));
                        }
                    }
                }
                qm7Var2.W0(true, true);
                break;
            case 11:
                tp7 tp7Var = (tp7) obj3;
                String str2 = (String) obj2;
                TLRPC.User user4 = (TLRPC.User) obj;
                if (user4 == null) {
                    tp7Var.G1.setImageDrawable(null);
                    tp7Var.p1.setText(ol.F2(ol.O2(of6.M0(2131748021, null), -1, 0, new rp7(tp7Var, str2, objArr == true ? 1 : 0), null), true, ol.M(2.6666667f), ol.M(1.0f)));
                } else {
                    Drawable mutate = tp7Var.getContext().getResources().getDrawable(R.drawable.msg_text_check).mutate();
                    uub.x(tp7Var.G1, mutate, wtb.v6, tp7Var.H0, PorterDuff.Mode.SRC_IN);
                    tp7Var.G1.setImageDrawable(mutate);
                    boolean z2 = user4.contact;
                    ma6 ma6Var = tp7Var.p1;
                    if (z2) {
                        ma6Var.setText(ol.F2(ol.O2(of6.M0(2131748022, null), -1, 0, new rp7(tp7Var, user4, b3), null), true, ol.M(2.6666667f), ol.M(1.0f)));
                    } else {
                        ma6Var.setText(of6.M0(2131748020, null));
                    }
                }
                tp7Var.D0(false);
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
                            af0VarArr[i3].k(cr5.b(document), "40_40", cr5.c(pe4.x(document.thumbs, 40, false, null, false), document), "40_40", sx3.f(str3), null);
                        }
                    }
                    break;
                }
                break;
            case 13:
                ((String[]) obj3)[0] = (String) obj;
                ((pv7) obj2).run();
                break;
            case 14:
                fy7.v((TL_stars.TL_starGiftUnique) obj3, of6.a0(null, null, ((Boolean) obj).booleanValue() ? 2131749463 : 2131749573, (String) obj2));
                break;
            case 15:
                ((sy7) obj3).g0((View) obj2, (String) obj);
                break;
            case 16:
                rgb rgbVar = (rgb) obj3;
                mhb mhbVar = (mhb) obj2;
                int max = Math.max(0, Math.max(((Integer) obj).intValue() - mhbVar.getBottomPadding2(), rgbVar.r2 - mhbVar.getPaddingUnderContainer()));
                rgbVar.S();
                if (max > 0) {
                    j64 j64Var = rgbVar.D0;
                    if ((j64Var instanceof prb) && ((prb) j64Var).getEditText().isFocused()) {
                        z = true;
                        animatorSet = rgbVar.H1;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        rgbVar.H1 = new AnimatorSet();
                        arrayList = new ArrayList();
                        e28 e28Var = rgbVar.X0;
                        Property property = View.TRANSLATION_Y;
                        arrayList.add(ObjectAnimator.ofFloat(e28Var, (Property<e28, Float>) property, max <= 0 ? Math.min(0.0f, ((-max) / 2.0f) - ol.M(8.0f)) : 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(rgbVar.N0, (Property<x18, Float>) property, max <= 0 ? Math.min(0, ol.M(40.0f) + (-max)) : 0));
                        f7 f7Var = rgbVar.Q0;
                        Property property2 = View.ALPHA;
                        arrayList.add(ObjectAnimator.ofFloat(f7Var, (Property<f7, Float>) property2, !z ? 0.0f : 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(rgbVar.v0, (Property<f08, Float>) property2, (z || rgbVar.v1) ? 1.0f : 0.0f));
                        a08 a08Var = rgbVar.u0;
                        if (z && !rgbVar.v1) {
                            f = 0.0f;
                        }
                        arrayList.add(ObjectAnimator.ofFloat(a08Var, (Property<a08, Float>) property2, f));
                        rgbVar.U0();
                        rgbVar.H1.playTogether(arrayList);
                        AnimatorSet animatorSet2 = rgbVar.H1;
                        if (z) {
                            animatorSet2.setDuration(350L);
                            rgbVar.H1.setInterpolator(j63.h);
                        } else {
                            animatorSet2.setDuration(250L);
                            rgbVar.H1.setInterpolator(hb.w);
                        }
                        rgbVar.H1.start();
                        for (i = 0; i < arrayList.size(); i++) {
                            ((Animator) arrayList.get(i)).setDuration(z ? 350L : 250L);
                            ((Animator) arrayList.get(i)).setInterpolator(z ? j63.h : hb.w);
                            ((Animator) arrayList.get(i)).start();
                        }
                        if (!z) {
                            rgbVar.Q0(false);
                        }
                        if (rgbVar.b2 != z) {
                            rgbVar.e0();
                        }
                        rgbVar.b2 = z;
                        break;
                    }
                }
                z = false;
                animatorSet = rgbVar.H1;
                if (animatorSet != null) {
                }
                rgbVar.H1 = new AnimatorSet();
                arrayList = new ArrayList();
                e28 e28Var2 = rgbVar.X0;
                Property property3 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(e28Var2, (Property<e28, Float>) property3, max <= 0 ? Math.min(0.0f, ((-max) / 2.0f) - ol.M(8.0f)) : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(rgbVar.N0, (Property<x18, Float>) property3, max <= 0 ? Math.min(0, ol.M(40.0f) + (-max)) : 0));
                f7 f7Var2 = rgbVar.Q0;
                Property property22 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(f7Var2, (Property<f7, Float>) property22, !z ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(rgbVar.v0, (Property<f08, Float>) property22, (z || rgbVar.v1) ? 1.0f : 0.0f));
                a08 a08Var2 = rgbVar.u0;
                if (z) {
                    f = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(a08Var2, (Property<a08, Float>) property22, f));
                rgbVar.U0();
                rgbVar.H1.playTogether(arrayList);
                AnimatorSet animatorSet22 = rgbVar.H1;
                if (z) {
                }
                rgbVar.H1.start();
                while (i < arrayList.size()) {
                }
                if (!z) {
                }
                if (rgbVar.b2 != z) {
                }
                rgbVar.b2 = z;
                break;
            case 17:
                b28 b28Var = (b28) obj3;
                q18 q18Var = (q18) obj2;
                i3d i3dVar = (i3d) obj;
                if (i3dVar != null) {
                    q18Var.dismiss();
                    b28Var.A0(false);
                    b28Var.c0(b28Var.o0(i3dVar));
                    break;
                }
                break;
            case 18:
                b28 b28Var2 = (b28) obj3;
                pa6 pa6Var = (pa6) obj2;
                da6 da6Var = (da6) obj;
                if (pa6Var != null) {
                    int i6 = b28Var2.z1;
                    pa6Var.w0 = da6Var;
                    pa6Var.s0.b(i6, da6Var, false);
                    pa6Var.m();
                    b28Var2.c0(pa6Var);
                    break;
                } else {
                    b28Var2.c0(b28Var2.h0(da6Var));
                    break;
                }
            case 19:
                nb8 nb8Var = (nb8) obj3;
                xh1 xh1Var = (xh1) obj;
                nb8Var.D3 = xh1Var;
                i86.i1(new ov0(nb8Var, (byte) 9), (TL_stories.TL_premium_boostsStatus) obj2, xh1Var, nb8Var.v1, true);
                gib gibVar = nb8Var.D0;
                if (gibVar != null) {
                    gibVar.k1 = false;
                    gibVar.U();
                    break;
                }
                break;
            case 20:
                on8 on8Var = (on8) obj3;
                e eVar = (e) obj2;
                Long l = (Long) obj;
                Bundle bundle2 = new Bundle();
                if (l.longValue() >= 0) {
                    bundle2.putLong("user_id", l.longValue());
                } else {
                    bundle2.putLong("chat_id", -l.longValue());
                }
                eVar.presentFragment(new ProfileActivity(bundle2, null));
                on8Var.b(false);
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
                profileActivity.getConnectionsManager().sendRequest(updatebirthday, new ss8(profileActivity, userFull, tL_birthday2, b2), 1024);
                break;
            case 22:
                ProfileActivity profileActivity2 = (ProfileActivity) obj3;
                RectF rectF2 = ProfileActivity.Z6;
                profileActivity2.getClass();
                ((pd) obj2).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    nhb D = nhb.D(profileActivity2.getParentActivity(), profileActivity2.getCurrentAccount());
                    long a2 = profileActivity2.a();
                    D.O = a2;
                    dhb dhbVar = D.d1;
                    if (dhbVar != null) {
                        dhbVar.setDialogId(a2);
                    }
                    D.R(null);
                    break;
                }
                break;
            case 23:
                tx8 tx8Var = (tx8) obj3;
                String str4 = (String) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                TLRPC.Document j2 = x6a.j(tL_messages_stickerSet2, str4);
                if (j2 == null) {
                    StringBuilder p = np8.p("couldn't find ", str4, " sticker in EmojiAnimations");
                    String[] strArr = wx8.s;
                    ue4.d(p.toString());
                    break;
                } else {
                    vx8 vx8Var = new vx8(null);
                    tx8Var.c = vx8Var;
                    tx8Var.e.add(vx8Var);
                    int f2 = wx3.f();
                    tx8Var.c.M(0);
                    vx8 vx8Var2 = tx8Var.c;
                    String str5 = f2 + "_" + f2 + "_precache";
                    qj8 qj8Var = new qj8(tx8Var, (byte) 16);
                    vx8Var2.getClass();
                    vx8Var2.h1 = new ux8(new Runnable[]{qj8Var});
                    vx8Var2.d0(cr5.b(j2), str5, null, null, tL_messages_stickerSet2, 0);
                    tx8Var.c.I();
                    tx8Var.g[1] = true;
                    tx8Var.a();
                    break;
                }
            case 24:
                qla qlaVar = (qla) obj3;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj2;
                String str6 = (String) obj;
                r2b r2bVar = qlaVar.e;
                int i7 = tL_starGiftCollection.collection_id;
                r2bVar.getClass();
                TL_stars.updateStarGiftCollection updatestargiftcollection = new TL_stars.updateStarGiftCollection();
                int i8 = r2bVar.a;
                updatestargiftcollection.peer = yg7.s1(i8).j1(r2bVar.b);
                updatestargiftcollection.collection_id = i7;
                updatestargiftcollection.flags |= 1;
                updatestargiftcollection.title = str6;
                ConnectionsManager.getInstance(i8).sendRequest(updatestargiftcollection, null);
                tL_starGiftCollection.title = str6;
                qlaVar.f(true);
                break;
            case 25:
                p59 p59Var = (p59) obj3;
                m59 m59Var = (m59) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (!m59Var.G && m59Var.e == null) {
                    p59Var.E0(m59Var, bitmap2);
                    break;
                }
                break;
            case 26:
                ((ym0) obj3).a((HashSet) obj2);
                break;
            case 27:
                ml9 ml9Var = (ml9) obj3;
                Object obj4 = (lp6) obj2;
                String str7 = (String) obj;
                if (!TextUtils.isEmpty(str7)) {
                    Editable text = ml9Var.getText();
                    int spanStart = text.getSpanStart(obj4);
                    int spanEnd = text.getSpanEnd(obj4);
                    if (spanStart >= 0 && spanEnd >= 0 && (a = lp6.a(str7, ml9Var.getCurrentTextColor(), ol.M(lka.R0 + 4))) != null) {
                        boolean z3 = ml9Var.n2;
                        if (z3) {
                            ml9Var.setLocked(false);
                        }
                        SpannableString spannableString = new SpannableString(" ");
                        spannableString.setSpan(a, 0, 1, 33);
                        int max2 = Math.max(0, Math.min(spanStart, ml9Var.length()));
                        text.replace(max2, Math.max(max2, Math.min(spanEnd, ml9Var.length())), spannableString);
                        ml9Var.setSelection(Math.min(max2 + 1, ml9Var.length()));
                        if (z3) {
                            ml9Var.setLocked(true);
                            break;
                        }
                    }
                }
                break;
            case 28:
                gm9 gm9Var = (gm9) obj3;
                TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) obj2;
                String str8 = (String) obj;
                if (pageblockmath != null) {
                    pageblockmath.source = str8;
                    gm9Var.Q.g3.O(false);
                    break;
                } else {
                    TL_iv.pageBlockMath pageblockmath2 = new TL_iv.pageBlockMath();
                    pageblockmath2.source = str8;
                    gm9Var.Q.U1(pageblockmath2);
                    break;
                }
            default:
                xn9 xn9Var = (xn9) obj3;
                TL_iv.pageBlockMath pageblockmath3 = (TL_iv.pageBlockMath) obj2;
                String str9 = (String) obj;
                xn9Var.getClass();
                if (!TextUtils.equals(str9, pageblockmath3.source)) {
                    km9 km9Var = xn9Var.R3;
                    if (km9Var != null) {
                        km9Var.d();
                    }
                    pageblockmath3.source = str9;
                    xn9Var.g3.O(false);
                    km9 km9Var2 = xn9Var.R3;
                    if (km9Var2 != null) {
                        km9Var2.h();
                    }
                    xn9Var.p3.onContentChanged();
                    break;
                }
                break;
        }
    }
}
