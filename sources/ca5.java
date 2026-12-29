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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ca5 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ca5(c cVar, ma5 ma5Var, guf gufVar) {
        this.a = (byte) 0;
        this.b = ma5Var;
        this.c = gufVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02ec  */
    @Override // ubf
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
        byte b3 = 21;
        float f = 1.0f;
        byte b4 = 7;
        int i2 = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ma5 ma5Var = (ma5) obj3;
                guf gufVar = (guf) obj2;
                String str = (String) obj;
                if (str != null) {
                    ma5Var.close();
                    c.o("prepare disable backup, failed to save secret phrase to local storage: ".concat(str));
                    gufVar.a(null, str);
                    break;
                } else {
                    c.V("prepare disable backup: done!");
                    gufVar.a(ma5Var, null);
                    break;
                }
            case 1:
                c cVar = (c) obj3;
                iuf iufVar = (iuf) obj2;
                String str2 = (String) obj;
                if (str2 != null) {
                    c.o("disableBackupWithoutUpdatingPhrase: ".concat(str2));
                    iufVar.a(str2);
                    break;
                } else {
                    c.V("sending disableBackup to server");
                    tb8.a(cVar.a, new tb((byte) 6), null, null, null, new mq0(cVar, iufVar, b2), true, true, new i64((s45) null, (r95) null));
                    break;
                }
            case 2:
                bb5 bb5Var = (bb5) obj3;
                bb5Var.l = false;
                ex7.f(bb5Var.a).k(ex7.k4, new Object[0]);
                ((uvf) obj2).a((String) obj);
                break;
            case 3:
                nm.h3(new oj4(obj3, obj2, obj, (byte) 14));
                break;
            case 4:
                ((pa5) obj3).close();
                ((ca5) obj2).a((String) obj);
                break;
            case 5:
                ((uc5) obj3).h = false;
                ((ac5) obj2).a(null, (String) obj);
                break;
            case 6:
                ((pa5) obj3).close();
                ((xi7) obj2).a((String) obj);
                break;
            case 7:
                ((pa5) obj3).close();
                ((xi7) obj2).a((String) obj);
                break;
            case 8:
                bg5 bg5Var = (bg5) obj3;
                ((ub) obj2).setVisibility(0);
                bg5Var.c = (Bitmap) obj;
                Paint paint = new Paint(1);
                bg5Var.d = paint;
                Bitmap bitmap = bg5Var.c;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                bg5Var.e = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                nm.i(colorMatrix, yle.I.o() ? 0.05f : 0.25f);
                nm.h(colorMatrix, yle.I.o() ? -0.02f : -0.04f);
                bg5Var.d.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            case 9:
                dd6 dd6Var = (dd6) obj3;
                k2d[] k2dVarArr = (k2d[]) obj2;
                k2d k2dVar = (k2d) obj;
                dd6Var.c();
                if (k2dVar != null) {
                    long j = k2dVarArr[0].id;
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", k2dVar.id);
                    dd6Var.v(new iw0(bundle, k2dVar, k2dVarArr, j), false);
                    break;
                }
                break;
            case 10:
                no8 no8Var = (no8) obj3;
                ch6 ch6Var = (ch6) obj2;
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                if (no8Var != null) {
                    no8Var.a();
                }
                if (ch6Var != null) {
                    ch6Var.c(surfaceTexture);
                    break;
                } else if (surfaceTexture != null) {
                    surfaceTexture.release();
                    break;
                }
                break;
            case 11:
                hq7 hq7Var = (hq7) obj3;
                String str3 = (String) obj2;
                List<k2d> list = (List) obj;
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = hq7Var.Z1;
                arrayList2.clear();
                if (list != null) {
                    for (k2d k2dVar2 : list) {
                        if (k2dVar2 != null && !hashSet.contains(Long.valueOf(k2dVar2.id)) && hq7Var.U0(k2dVar2)) {
                            arrayList2.add(k2dVar2);
                            hashSet.add(Long.valueOf(k2dVar2.id));
                        }
                    }
                }
                Boolean bool = hq7Var.l2;
                if (bool == null || !bool.booleanValue()) {
                    hq7Var.X0(true, true);
                    break;
                } else {
                    ca5 ca5Var = new ca5((Object) hq7Var, (Object) hashSet, (byte) 12);
                    mk7 w1 = mk7.w1(t9f.w0);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(t9f.w0);
                    if (str3 == null || str3.isEmpty()) {
                        nm.h3(new qz(ca5Var, b3));
                    } else {
                        mwd mwdVar = new mwd();
                        mwdVar.q = str3;
                        mwdVar.limit = 50;
                        i2 = connectionsManager.sendRequest(mwdVar, new wm(w1, ca5Var, b2));
                    }
                    hq7Var.g2 = i2;
                    break;
                }
                break;
            case 12:
                hq7 hq7Var2 = (hq7) obj3;
                HashSet hashSet2 = (HashSet) obj2;
                List<k2d> list2 = (List) obj;
                if (list2 != null) {
                    for (k2d k2dVar3 : list2) {
                        if (k2dVar3 != null && !hashSet2.contains(Long.valueOf(k2dVar3.id)) && hq7Var2.U0(k2dVar3)) {
                            hq7Var2.Z1.add(k2dVar3);
                            hashSet2.add(Long.valueOf(k2dVar3.id));
                        }
                    }
                }
                hq7Var2.X0(true, true);
                break;
            case 13:
                qt7 qt7Var = (qt7) obj3;
                String str4 = (String) obj2;
                k2d k2dVar4 = (k2d) obj;
                if (k2dVar4 == null) {
                    qt7Var.J1.setImageDrawable(null);
                    qt7Var.s1.setText(nm.J2(nm.S2(fj6.M0(2131747879, null), -1, 0, new fk7(qt7Var, str4, b3), null), true, nm.M(2.6666667f), nm.M(1.0f)));
                } else {
                    Drawable mutate = qt7Var.getContext().getResources().getDrawable(R.drawable.msg_text_check).mutate();
                    ane.x(qt7Var.J1, mutate, yle.p6, qt7Var.K0, PorterDuff.Mode.SRC_IN);
                    qt7Var.J1.setImageDrawable(mutate);
                    boolean z2 = k2dVar4.contact;
                    od6 od6Var = qt7Var.s1;
                    if (z2) {
                        od6Var.setText(nm.J2(nm.S2(fj6.M0(2131747880, null), -1, 0, new fk7(qt7Var, k2dVar4, (byte) 22), null), true, nm.M(2.6666667f), nm.M(1.0f)));
                    } else {
                        od6Var.setText(fj6.M0(2131747878, null));
                    }
                }
                qt7Var.E0(false);
                break;
            case 14:
                xu7 xu7Var = (xu7) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((fk7) obj2).run();
                if (tL_error != null && "HIDDEN_CHANNELS_LIMIT".equals(tL_error.text) && !xu7Var.h) {
                    eu2.v(null, 2131747838, v41.b0(xu7Var), R.raw.error, 36);
                    break;
                }
                break;
            case 15:
                ArrayList arrayList3 = (ArrayList) obj3;
                cg0[] cg0VarArr = (cg0[]) obj2;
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
                            cg0VarArr[i3].k(au5.b(document), "40_40", au5.c(pg4.y(document.thumbs, 40, false, null, false), document), "40_40", oz3.f(str5), null);
                        }
                    }
                    break;
                }
                break;
            case 16:
                ((String[]) obj3)[0] = (String) obj;
                ((m08) obj2).run();
                break;
            case 17:
                v38.x((TL_stars.TL_starGiftUnique) obj3, fj6.a0(null, null, ((Boolean) obj).booleanValue() ? 2131749371 : 2131749484, (String) obj2), null);
                break;
            case 18:
                ((h48) obj3).o0((View) obj2, (String) obj);
                break;
            case 19:
                wkb wkbVar = (wkb) obj3;
                qlb qlbVar = (qlb) obj2;
                int max = Math.max(0, Math.max(((Integer) obj).intValue() - qlbVar.getBottomPadding2(), wkbVar.d2 - qlbVar.getPaddingUnderContainer()));
                wkbVar.K();
                if (max > 0) {
                    o74 o74Var = wkbVar.n0;
                    if ((o74Var instanceof pje) && ((pje) o74Var).getEditText().isFocused()) {
                        z = true;
                        animatorSet = wkbVar.t1;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        wkbVar.t1 = new AnimatorSet();
                        arrayList = new ArrayList();
                        t78 t78Var = wkbVar.H0;
                        Property property = View.TRANSLATION_Y;
                        arrayList.add(ObjectAnimator.ofFloat(t78Var, (Property<t78, Float>) property, max <= 0 ? Math.min(0.0f, ((-max) / 2.0f) - nm.M(8.0f)) : 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(wkbVar.x0, (Property<z68, Float>) property, max <= 0 ? Math.min(0, nm.M(40.0f) + (-max)) : 0));
                        f7 f7Var = wkbVar.A0;
                        Property property2 = View.ALPHA;
                        arrayList.add(ObjectAnimator.ofFloat(f7Var, (Property<f7, Float>) property2, !z ? 0.0f : 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(wkbVar.f0, (Property<u58, Float>) property2, (z || wkbVar.h1) ? 1.0f : 0.0f));
                        q58 q58Var = wkbVar.e0;
                        if (z && !wkbVar.h1) {
                            f = 0.0f;
                        }
                        arrayList.add(ObjectAnimator.ofFloat(q58Var, (Property<q58, Float>) property2, f));
                        wkbVar.N0();
                        wkbVar.t1.playTogether(arrayList);
                        AnimatorSet animatorSet2 = wkbVar.t1;
                        if (z) {
                            animatorSet2.setDuration(350L);
                            wkbVar.t1.setInterpolator(i63.h);
                        } else {
                            animatorSet2.setDuration(250L);
                            wkbVar.t1.setInterpolator(ib.w);
                        }
                        wkbVar.t1.start();
                        for (i = 0; i < arrayList.size(); i++) {
                            ((Animator) arrayList.get(i)).setDuration(z ? 350L : 250L);
                            ((Animator) arrayList.get(i)).setInterpolator(z ? i63.h : ib.w);
                            ((Animator) arrayList.get(i)).start();
                        }
                        if (!z) {
                            wkbVar.J0(false);
                        }
                        if (wkbVar.N1 != z) {
                            wkbVar.W();
                        }
                        wkbVar.N1 = z;
                        break;
                    }
                }
                z = false;
                animatorSet = wkbVar.t1;
                if (animatorSet != null) {
                }
                wkbVar.t1 = new AnimatorSet();
                arrayList = new ArrayList();
                t78 t78Var2 = wkbVar.H0;
                Property property3 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(t78Var2, (Property<t78, Float>) property3, max <= 0 ? Math.min(0.0f, ((-max) / 2.0f) - nm.M(8.0f)) : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(wkbVar.x0, (Property<z68, Float>) property3, max <= 0 ? Math.min(0, nm.M(40.0f) + (-max)) : 0));
                f7 f7Var2 = wkbVar.A0;
                Property property22 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(f7Var2, (Property<f7, Float>) property22, !z ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(wkbVar.f0, (Property<u58, Float>) property22, (z || wkbVar.h1) ? 1.0f : 0.0f));
                q58 q58Var2 = wkbVar.e0;
                if (z) {
                    f = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(q58Var2, (Property<q58, Float>) property22, f));
                wkbVar.N0();
                wkbVar.t1.playTogether(arrayList);
                AnimatorSet animatorSet22 = wkbVar.t1;
                if (z) {
                }
                wkbVar.t1.start();
                while (i < arrayList.size()) {
                }
                if (!z) {
                }
                if (wkbVar.N1 != z) {
                }
                wkbVar.N1 = z;
                break;
            case 20:
                q78 q78Var = (q78) obj3;
                g78 g78Var = (g78) obj2;
                hyf hyfVar = (hyf) obj;
                if (hyfVar != null) {
                    g78Var.dismiss();
                    q78Var.s0(false);
                    q78Var.U(q78Var.g0(hyfVar));
                    break;
                }
                break;
            case 21:
                q78 q78Var2 = (q78) obj3;
                rd6 rd6Var = (rd6) obj2;
                fd6 fd6Var = (fd6) obj;
                if (rd6Var != null) {
                    int i6 = q78Var2.l1;
                    rd6Var.z0 = fd6Var;
                    rd6Var.v0.b(i6, fd6Var, false);
                    rd6Var.m();
                    q78Var2.U(rd6Var);
                    break;
                } else {
                    q78Var2.U(q78Var2.Z(fd6Var));
                    break;
                }
            case 22:
                tg8 tg8Var = (tg8) obj3;
                ki1 ki1Var = (ki1) obj;
                tg8Var.n3 = ki1Var;
                kb6.j1(new hw0(tg8Var, (byte) 9), (ujd) obj2, ki1Var, tg8Var.f1, true);
                lmb lmbVar = tg8Var.n0;
                if (lmbVar != null) {
                    lmbVar.n1 = false;
                    lmbVar.U();
                    break;
                }
                break;
            case 23:
                ns8 ns8Var = (ns8) obj3;
                e eVar = (e) obj2;
                Long l = (Long) obj;
                Bundle bundle2 = new Bundle();
                if (l.longValue() >= 0) {
                    bundle2.putLong("user_id", l.longValue());
                } else {
                    bundle2.putLong("chat_id", -l.longValue());
                }
                eVar.presentFragment(new ProfileActivity(bundle2, null));
                ns8Var.b(false);
                break;
            case 24:
                ProfileActivity profileActivity = (ProfileActivity) obj3;
                l2d l2dVar = (l2d) obj2;
                osb osbVar = (osb) obj;
                RectF rectF = ProfileActivity.o7;
                tpd tpdVar = new tpd();
                tpdVar.birthday = osbVar;
                osb osbVar2 = l2dVar.birthday;
                l2dVar.flags2 |= 32;
                l2dVar.birthday = osbVar;
                profileActivity.getMessagesController().n2();
                profileActivity.getConnectionsManager().sendRequest(tpdVar, new pc8(profileActivity, l2dVar, osbVar2, b4), 1024);
                break;
            case 25:
                ProfileActivity profileActivity2 = (ProfileActivity) obj3;
                RectF rectF2 = ProfileActivity.o7;
                profileActivity2.getClass();
                ((ze) obj2).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    rlb D = rlb.D(profileActivity2.getParentActivity(), profileActivity2.getCurrentAccount());
                    long a = profileActivity2.a();
                    D.R = a;
                    ilb ilbVar = D.g1;
                    if (ilbVar != null) {
                        ilbVar.setDialogId(a);
                    }
                    D.R(null);
                    break;
                }
                break;
            case 26:
                o29 o29Var = (o29) obj3;
                String str6 = (String) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                TLRPC.Document i7 = qba.i(tL_messages_stickerSet2, str6);
                if (i7 == null) {
                    StringBuilder p = nu8.p("couldn't find ", str6, " sticker in EmojiAnimations");
                    String[] strArr = r29.s;
                    ug4.d(p.toString());
                    break;
                } else {
                    q29 q29Var = new q29(null);
                    o29Var.c = q29Var;
                    o29Var.e.add(q29Var);
                    int f2 = sz3.f();
                    o29Var.c.L(0);
                    q29 q29Var2 = o29Var.c;
                    String str7 = f2 + "_" + f2 + "_precache";
                    gz8 gz8Var = new gz8(o29Var, b4);
                    q29Var2.getClass();
                    q29Var2.k1 = new p29(new Runnable[]{gz8Var});
                    q29Var2.b0(au5.b(i7), str7, null, null, tL_messages_stickerSet2, 0);
                    o29Var.c.H();
                    o29Var.g[1] = true;
                    o29Var.a();
                    break;
                }
            case 27:
                eqa eqaVar = (eqa) obj3;
                atc atcVar = (atc) obj2;
                String str8 = (String) obj;
                x6b x6bVar = eqaVar.e;
                int i8 = atcVar.collection_id;
                x6bVar.getClass();
                aae aaeVar = new aae();
                int i9 = x6bVar.a;
                aaeVar.peer = mk7.w1(i9).n1(x6bVar.b);
                aaeVar.collection_id = i8;
                aaeVar.title = str8;
                ConnectionsManager.getInstance(i9).sendRequest(aaeVar, null);
                atcVar.title = str8;
                eqaVar.f(true);
                break;
            case 28:
                pa9 pa9Var = (pa9) obj3;
                ma9 ma9Var = (ma9) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (!ma9Var.G && ma9Var.e == null) {
                    pa9Var.E0(ma9Var, bitmap2);
                    break;
                }
                break;
            default:
                ze zeVar = (ze) obj2;
                Boolean bool2 = (Boolean) obj;
                ((gn9) obj3).Z1 = bool2.booleanValue();
                if (bool2.booleanValue()) {
                    zeVar.r(400L);
                    break;
                } else {
                    zeVar.dismiss();
                    break;
                }
        }
    }

    public /* synthetic */ ca5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
