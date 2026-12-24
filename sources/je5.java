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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_account_updateBirthday;
import org.telegram.tlgen.TLMethod_contacts_search;
import org.telegram.tlgen.TLMethod_payments_updateStarGiftCollection;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class je5 implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ je5(c cVar, ve5 ve5Var, rgd rgdVar) {
        this.a = (byte) 1;
        this.b = ve5Var;
        this.c = rgdVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02a0  */
    @Override // kyc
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
        float f = 1.0f;
        int i2 = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((c) obj3).q.put((TL_wallet.walletTransaction) obj, (kyc) obj2);
                break;
            case 1:
                ve5 ve5Var = (ve5) obj3;
                rgd rgdVar = (rgd) obj2;
                String str = (String) obj;
                if (str != null) {
                    ve5Var.close();
                    c.o("prepare disable backup, failed to save secret phrase to local storage: ".concat(str));
                    rgdVar.a(null, str);
                    break;
                } else {
                    c.V("prepare disable backup: done!");
                    rgdVar.a(ve5Var, null);
                    break;
                }
            case 2:
                c cVar = (c) obj3;
                tgd tgdVar = (tgd) obj2;
                String str2 = (String) obj;
                if (str2 != null) {
                    c.o("disableBackupWithoutUpdatingPhrase: ".concat(str2));
                    tgdVar.a(str2);
                    break;
                } else {
                    c.V("sending disableBackup to server");
                    ei8.a(cVar.a, new vb((byte) 6), null, null, null, new pr0(cVar, tgdVar, b2), true, true, new da4((rb5) null, (be5) null));
                    break;
                }
            case 3:
                lf5 lf5Var = (lf5) obj3;
                lf5Var.l = false;
                j38.f(lf5Var.a).k(j38.k4, new Object[0]);
                ((hid) obj2).a((String) obj);
                break;
            case 4:
                ((ye5) obj3).close();
                ((je5) obj2).a((String) obj);
                break;
            case 5:
                cn.g3(new qn4(obj3, obj2, obj, (byte) 13));
                break;
            case 6:
                ((fh5) obj3).h = false;
                ((lg5) obj2).a(null, (String) obj);
                break;
            case 7:
                ((ye5) obj3).close();
                ((se) obj2).a((String) obj);
                break;
            case 8:
                ((ye5) obj3).close();
                ((se) obj2).a((String) obj);
                break;
            case 9:
                ll5 ll5Var = (ll5) obj3;
                ((wb) obj2).setVisibility(0);
                ll5Var.c = (Bitmap) obj;
                Paint paint = new Paint(1);
                ll5Var.d = paint;
                Bitmap bitmap = ll5Var.c;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                ll5Var.e = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                cn.i(colorMatrix, l8c.I.o() ? 0.05f : 0.25f);
                cn.h(colorMatrix, l8c.I.o() ? -0.02f : -0.04f);
                ll5Var.d.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            case 10:
                LaunchActivity launchActivity = (LaunchActivity) obj3;
                zu9 zu9Var = (zu9) obj;
                String str3 = LaunchActivity.J1;
                launchActivity.y1 = null;
                zu9Var.g0((Uri) obj2);
                launchActivity.u0(zu9Var);
                break;
            case 11:
                kj6 kj6Var = (kj6) obj3;
                TLRPC.User[] userArr = (TLRPC.User[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                kj6Var.c();
                if (user != null) {
                    long j = userArr[0].id;
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    kj6Var.v(new jj6(bundle, user, userArr, j), false);
                    break;
                }
                break;
            case 12:
                jv8 jv8Var = (jv8) obj3;
                ln6 ln6Var = (ln6) obj2;
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                if (jv8Var != null) {
                    jv8Var.a();
                }
                if (ln6Var != null) {
                    ln6Var.c(surfaceTexture);
                    break;
                } else if (surfaceTexture != null) {
                    surfaceTexture.release();
                    break;
                }
                break;
            case 13:
                kw7 kw7Var = (kw7) obj3;
                String str4 = (String) obj2;
                List<TLRPC.User> list = (List) obj;
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = kw7Var.Z1;
                arrayList2.clear();
                if (list != null) {
                    for (TLRPC.User user2 : list) {
                        if (user2 != null && !hashSet.contains(Long.valueOf(user2.id)) && kw7Var.U0(user2)) {
                            arrayList2.add(user2);
                            hashSet.add(Long.valueOf(user2.id));
                        }
                    }
                }
                Boolean bool = kw7Var.l2;
                if (bool == null || !bool.booleanValue()) {
                    kw7Var.X0(true, true);
                    break;
                } else {
                    je5 je5Var = new je5((Object) kw7Var, (Object) hashSet, (byte) 14);
                    pq7 v1 = pq7.v1(hwc.w0);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(hwc.w0);
                    if (str4 == null || str4.isEmpty()) {
                        cn.g3(new h00(je5Var, (byte) 21));
                    } else {
                        TLMethod_contacts_search tLMethod_contacts_search = new TLMethod_contacts_search();
                        tLMethod_contacts_search.q = str4;
                        tLMethod_contacts_search.limit = 50;
                        i2 = connectionsManager.sendRequest(tLMethod_contacts_search, new ln(v1, je5Var, b2));
                    }
                    kw7Var.g2 = i2;
                    break;
                }
                break;
            case 14:
                kw7 kw7Var2 = (kw7) obj3;
                HashSet hashSet2 = (HashSet) obj2;
                List<TLRPC.User> list2 = (List) obj;
                if (list2 != null) {
                    for (TLRPC.User user3 : list2) {
                        if (user3 != null && !hashSet2.contains(Long.valueOf(user3.id)) && kw7Var2.U0(user3)) {
                            kw7Var2.Z1.add(user3);
                            hashSet2.add(Long.valueOf(user3.id));
                        }
                    }
                }
                kw7Var2.X0(true, true);
                break;
            case 15:
                vz7 vz7Var = (vz7) obj3;
                String str5 = (String) obj2;
                TLRPC.User user4 = (TLRPC.User) obj;
                if (user4 == null) {
                    vz7Var.J1.setImageDrawable(null);
                    vz7Var.s1.setText(cn.I2(cn.R2(xo6.M0(2131747909, null), -1, 0, new ar7(vz7Var, str5, (byte) 18), null), true, cn.M(2.6666667f), cn.M(1.0f)));
                } else {
                    Drawable mutate = vz7Var.getContext().getResources().getDrawable(R.drawable.msg_text_check).mutate();
                    n9c.x(vz7Var.J1, mutate, l8c.p6, vz7Var.K0, PorterDuff.Mode.SRC_IN);
                    vz7Var.J1.setImageDrawable(mutate);
                    boolean z2 = user4.contact;
                    vj6 vj6Var = vz7Var.s1;
                    if (z2) {
                        vj6Var.setText(cn.I2(cn.R2(xo6.M0(2131747910, null), -1, 0, new ar7(vz7Var, user4, (byte) 19), null), true, cn.M(2.6666667f), cn.M(1.0f)));
                    } else {
                        vj6Var.setText(xo6.M0(2131747908, null));
                    }
                }
                vz7Var.E0(false);
                break;
            case 16:
                c18 c18Var = (c18) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((ar7) obj2).run();
                if (tL_error != null && "HIDDEN_CHANNELS_LIMIT".equals(tL_error.text) && !c18Var.h) {
                    ax2.v(null, 2131747868, d61.b0(c18Var), R.raw.error, 36);
                    break;
                }
                break;
            case 17:
                ArrayList arrayList3 = (ArrayList) obj3;
                yg0[] yg0VarArr = (yg0[]) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        String str6 = (String) arrayList3.get(i3);
                        int i4 = 0;
                        while (true) {
                            if (i4 < tL_messages_stickerSet.packs.size()) {
                                if (tL_messages_stickerSet.packs.get(i4).documents.isEmpty() || !TextUtils.equals(tL_messages_stickerSet.packs.get(i4).emoticon, str6)) {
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
                            yg0VarArr[i3].k(xz5.b(document), "40_40", xz5.c(ok4.y(document.thumbs, 40, false, null, false), document), "40_40", u24.f(str6), null);
                        }
                    }
                    break;
                }
                break;
            case 18:
                ((String[]) obj3)[0] = (String) obj;
                ((r68) obj2).run();
                break;
            case 19:
                z98.x((TL_stars.TL_starGiftUnique) obj3, xo6.a0(null, null, ((Boolean) obj).booleanValue() ? 2131749368 : 2131749481, (String) obj2), null);
                break;
            case 20:
                ((la8) obj3).n0((View) obj2, (String) obj);
                break;
            case 21:
                xub xubVar = (xub) obj3;
                rvb rvbVar = (rvb) obj2;
                int max = Math.max(0, Math.max(((Integer) obj).intValue() - rvbVar.getBottomPadding2(), xubVar.d2 - rvbVar.getPaddingUnderContainer()));
                xubVar.K();
                if (max > 0) {
                    jb4 jb4Var = xubVar.n0;
                    if ((jb4Var instanceof d6c) && ((d6c) jb4Var).getEditText().isFocused()) {
                        z = true;
                        animatorSet = xubVar.t1;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        xubVar.t1 = new AnimatorSet();
                        arrayList = new ArrayList();
                        ae8 ae8Var = xubVar.H0;
                        Property property = View.TRANSLATION_Y;
                        arrayList.add(ObjectAnimator.ofFloat(ae8Var, (Property<ae8, Float>) property, max <= 0 ? Math.min(0.0f, ((-max) / 2.0f) - cn.M(8.0f)) : 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(xubVar.x0, (Property<gd8, Float>) property, max <= 0 ? Math.min(0, cn.M(40.0f) + (-max)) : 0));
                        h7 h7Var = xubVar.A0;
                        Property property2 = View.ALPHA;
                        arrayList.add(ObjectAnimator.ofFloat(h7Var, (Property<h7, Float>) property2, !z ? 0.0f : 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(xubVar.f0, (Property<zb8, Float>) property2, (z || xubVar.h1) ? 1.0f : 0.0f));
                        ub8 ub8Var = xubVar.e0;
                        if (z && !xubVar.h1) {
                            f = 0.0f;
                        }
                        arrayList.add(ObjectAnimator.ofFloat(ub8Var, (Property<ub8, Float>) property2, f));
                        xubVar.N0();
                        xubVar.t1.playTogether(arrayList);
                        AnimatorSet animatorSet2 = xubVar.t1;
                        if (z) {
                            animatorSet2.setDuration(350L);
                            xubVar.t1.setInterpolator(m93.h);
                        } else {
                            animatorSet2.setDuration(250L);
                            xubVar.t1.setInterpolator(kb.w);
                        }
                        xubVar.t1.start();
                        for (i = 0; i < arrayList.size(); i++) {
                            ((Animator) arrayList.get(i)).setDuration(z ? 350L : 250L);
                            ((Animator) arrayList.get(i)).setInterpolator(z ? m93.h : kb.w);
                            ((Animator) arrayList.get(i)).start();
                        }
                        if (!z) {
                            xubVar.J0(false);
                        }
                        if (xubVar.N1 != z) {
                            xubVar.W();
                        }
                        xubVar.N1 = z;
                        break;
                    }
                }
                z = false;
                animatorSet = xubVar.t1;
                if (animatorSet != null) {
                }
                xubVar.t1 = new AnimatorSet();
                arrayList = new ArrayList();
                ae8 ae8Var2 = xubVar.H0;
                Property property3 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(ae8Var2, (Property<ae8, Float>) property3, max <= 0 ? Math.min(0.0f, ((-max) / 2.0f) - cn.M(8.0f)) : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(xubVar.x0, (Property<gd8, Float>) property3, max <= 0 ? Math.min(0, cn.M(40.0f) + (-max)) : 0));
                h7 h7Var2 = xubVar.A0;
                Property property22 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(h7Var2, (Property<h7, Float>) property22, !z ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(xubVar.f0, (Property<zb8, Float>) property22, (z || xubVar.h1) ? 1.0f : 0.0f));
                ub8 ub8Var2 = xubVar.e0;
                if (z) {
                    f = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(ub8Var2, (Property<ub8, Float>) property22, f));
                xubVar.N0();
                xubVar.t1.playTogether(arrayList);
                AnimatorSet animatorSet22 = xubVar.t1;
                if (z) {
                }
                xubVar.t1.start();
                while (i < arrayList.size()) {
                }
                if (!z) {
                }
                if (xubVar.N1 != z) {
                }
                xubVar.N1 = z;
                break;
            case 22:
                xd8 xd8Var = (xd8) obj3;
                nd8 nd8Var = (nd8) obj2;
                tkd tkdVar = (tkd) obj;
                if (tkdVar != null) {
                    nd8Var.dismiss();
                    xd8Var.s0(false);
                    xd8Var.U(xd8Var.g0(tkdVar));
                    break;
                }
                break;
            case 23:
                xd8 xd8Var2 = (xd8) obj3;
                yj6 yj6Var = (yj6) obj2;
                mj6 mj6Var = (mj6) obj;
                if (yj6Var != null) {
                    int i6 = xd8Var2.l1;
                    yj6Var.z0 = mj6Var;
                    yj6Var.v0.b(i6, mj6Var, false);
                    yj6Var.m();
                    xd8Var2.U(yj6Var);
                    break;
                } else {
                    xd8Var2.U(xd8Var2.Z(mj6Var));
                    break;
                }
            case 24:
                jn8 jn8Var = (jn8) obj3;
                ak1 ak1Var = (ak1) obj;
                jn8Var.n3 = ak1Var;
                rh6.j1(new mx0(jn8Var, (byte) 9), (TL_stories.TL_premium_boostsStatus) obj2, ak1Var, jn8Var.f1, true);
                lwb lwbVar = jn8Var.n0;
                if (lwbVar != null) {
                    lwbVar.n1 = false;
                    lwbVar.U();
                    break;
                }
                break;
            case 25:
                kz8 kz8Var = (kz8) obj3;
                e eVar = (e) obj2;
                Long l = (Long) obj;
                Bundle bundle2 = new Bundle();
                if (l.longValue() >= 0) {
                    bundle2.putLong("user_id", l.longValue());
                } else {
                    bundle2.putLong("chat_id", -l.longValue());
                }
                eVar.presentFragment(new ProfileActivity(bundle2, null));
                kz8Var.b(false);
                break;
            case 26:
                ProfileActivity profileActivity = (ProfileActivity) obj3;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj2;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) obj;
                RectF rectF = ProfileActivity.o7;
                TLMethod_account_updateBirthday tLMethod_account_updateBirthday = new TLMethod_account_updateBirthday();
                tLMethod_account_updateBirthday.birthday = tL_birthday;
                TL_account.TL_birthday tL_birthday2 = userFull.birthday;
                userFull.flags2 |= 32;
                userFull.birthday = tL_birthday;
                profileActivity.getMessagesController().m2();
                profileActivity.getConnectionsManager().sendRequest(tLMethod_account_updateBirthday, new zi8((Object) profileActivity, (Object) userFull, (Object) tL_birthday2, (byte) 7), 1024);
                break;
            case 27:
                ProfileActivity profileActivity2 = (ProfileActivity) obj3;
                RectF rectF2 = ProfileActivity.o7;
                profileActivity2.getClass();
                ((ef) obj2).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    svb D = svb.D(profileActivity2.getParentActivity(), profileActivity2.getCurrentAccount());
                    long a = profileActivity2.a();
                    D.R = a;
                    jvb jvbVar = D.g1;
                    if (jvbVar != null) {
                        jvbVar.setDialogId(a);
                    }
                    D.R(null);
                    break;
                }
                break;
            case 28:
                v99 v99Var = (v99) obj3;
                String str7 = (String) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                TLRPC.Document i7 = xja.i(tL_messages_stickerSet2, str7);
                if (i7 == null) {
                    StringBuilder p = j19.p("couldn't find ", str7, " sticker in EmojiAnimations");
                    String[] strArr = y99.s;
                    tk4.d(p.toString());
                    break;
                } else {
                    x99 x99Var = new x99(null);
                    v99Var.c = x99Var;
                    v99Var.e.add(x99Var);
                    int f2 = y24.f();
                    v99Var.c.L(0);
                    x99 x99Var2 = v99Var.c;
                    String str8 = f2 + "_" + f2 + "_precache";
                    h99 h99Var = new h99(v99Var, (byte) 2);
                    x99Var2.getClass();
                    x99Var2.k1 = new w99(new Runnable[]{h99Var});
                    x99Var2.c0(xz5.b(i7), str8, null, null, tL_messages_stickerSet2, 0);
                    v99Var.c.H();
                    v99Var.g[1] = true;
                    v99Var.a();
                    break;
                }
            default:
                dza dzaVar = (dza) obj3;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj2;
                String str9 = (String) obj;
                ogb ogbVar = dzaVar.e;
                int i8 = tL_starGiftCollection.collection_id;
                ogbVar.getClass();
                TLMethod_payments_updateStarGiftCollection tLMethod_payments_updateStarGiftCollection = new TLMethod_payments_updateStarGiftCollection();
                int i9 = ogbVar.a;
                tLMethod_payments_updateStarGiftCollection.peer = pq7.v1(i9).m1(ogbVar.b);
                tLMethod_payments_updateStarGiftCollection.collection_id = i8;
                tLMethod_payments_updateStarGiftCollection.title = str9;
                ConnectionsManager.getInstance(i9).sendRequest(tLMethod_payments_updateStarGiftCollection, null);
                tL_starGiftCollection.title = str9;
                dzaVar.f(true);
                break;
        }
    }

    public /* synthetic */ je5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
