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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class i75 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ i75(c cVar, s75 s75Var, e2g e2gVar) {
        this.a = (byte) 0;
        this.b = s75Var;
        this.c = e2gVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02eb  */
    @Override // yjf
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
        int i2 = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                s75 s75Var = (s75) obj3;
                e2g e2gVar = (e2g) obj2;
                String str = (String) obj;
                if (str != null) {
                    s75Var.close();
                    c.o("prepare disable backup, failed to save secret phrase to local storage: ".concat(str));
                    e2gVar.a(null, str);
                    break;
                } else {
                    c.V("prepare disable backup: done!");
                    e2gVar.a(s75Var, null);
                    break;
                }
            case 1:
                c cVar = (c) obj3;
                g2g g2gVar = (g2g) obj2;
                String str2 = (String) obj;
                if (str2 != null) {
                    c.o("disableBackupWithoutUpdatingPhrase: ".concat(str2));
                    g2gVar.a(str2);
                    break;
                } else {
                    c.V("sending disableBackup to server");
                    e6i.a(cVar.a, new vb((byte) 6), null, null, null, new eq0(cVar, g2gVar, b2), true, true, new k44((u65) null, (x65) null));
                    break;
                }
            case 2:
                h85 h85Var = (h85) obj3;
                h85Var.l = false;
                ws7.f(h85Var.a).k(ws7.k4, new Object[0]);
                ((r3g) obj2).a((String) obj);
                break;
            case 3:
                ((v75) obj3).close();
                ((i75) obj2).a((String) obj);
                break;
            case 4:
                pm.h3(new ih4(obj3, obj2, obj, (byte) 14));
                break;
            case 5:
                ((aa5) obj3).h = false;
                ((g95) obj2).a(null, (String) obj);
                break;
            case 6:
                ((v75) obj3).close();
                ((se7) obj2).a((String) obj);
                break;
            case 7:
                ((v75) obj3).close();
                ((se7) obj2).a((String) obj);
                break;
            case 8:
                ed5 ed5Var = (ed5) obj3;
                ((wb) obj2).setVisibility(0);
                ed5Var.c = (Bitmap) obj;
                Paint paint = new Paint(1);
                ed5Var.d = paint;
                Bitmap bitmap = ed5Var.c;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                ed5Var.e = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                pm.i(colorMatrix, ave.I.o() ? 0.05f : 0.25f);
                pm.h(colorMatrix, ave.I.o() ? -0.02f : -0.04f);
                ed5Var.d.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            case 9:
                p96 p96Var = (p96) obj3;
                s8d[] s8dVarArr = (s8d[]) obj2;
                s8d s8dVar = (s8d) obj;
                p96Var.c();
                if (s8dVar != null) {
                    long j = s8dVarArr[0].id;
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", s8dVar.id);
                    p96Var.v(new xv0(bundle, s8dVar, s8dVarArr, j), false);
                    break;
                }
                break;
            case 10:
                tj8 tj8Var = (tj8) obj3;
                od6 od6Var = (od6) obj2;
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                if (tj8Var != null) {
                    tj8Var.a();
                }
                if (od6Var != null) {
                    od6Var.c(surfaceTexture);
                    break;
                } else if (surfaceTexture != null) {
                    surfaceTexture.release();
                    break;
                }
                break;
            case 11:
                bm7 bm7Var = (bm7) obj3;
                String str3 = (String) obj2;
                List<s8d> list = (List) obj;
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = bm7Var.Z1;
                arrayList2.clear();
                if (list != null) {
                    for (s8d s8dVar2 : list) {
                        if (s8dVar2 != null && !hashSet.contains(Long.valueOf(s8dVar2.id)) && bm7Var.U0(s8dVar2)) {
                            arrayList2.add(s8dVar2);
                            hashSet.add(Long.valueOf(s8dVar2.id));
                        }
                    }
                }
                Boolean bool = bm7Var.l2;
                if (bool == null || !bool.booleanValue()) {
                    bm7Var.X0(true, true);
                    break;
                } else {
                    i75 i75Var = new i75((Object) bm7Var, (Object) hashSet, (byte) 12);
                    gg7 w1 = gg7.w1(zhf.w0);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(zhf.w0);
                    if (str3 == null || str3.isEmpty()) {
                        pm.h3(new mz(i75Var, b3));
                    } else {
                        o5e o5eVar = new o5e();
                        o5eVar.q = str3;
                        o5eVar.limit = 50;
                        i2 = connectionsManager.sendRequest(o5eVar, new ym(w1, i75Var, b2));
                    }
                    bm7Var.g2 = i2;
                    break;
                }
                break;
            case 12:
                bm7 bm7Var2 = (bm7) obj3;
                HashSet hashSet2 = (HashSet) obj2;
                List<s8d> list2 = (List) obj;
                if (list2 != null) {
                    for (s8d s8dVar3 : list2) {
                        if (s8dVar3 != null && !hashSet2.contains(Long.valueOf(s8dVar3.id)) && bm7Var2.U0(s8dVar3)) {
                            bm7Var2.Z1.add(s8dVar3);
                            hashSet2.add(Long.valueOf(s8dVar3.id));
                        }
                    }
                }
                bm7Var2.X0(true, true);
                break;
            case 13:
                kp7 kp7Var = (kp7) obj3;
                String str4 = (String) obj2;
                s8d s8dVar4 = (s8d) obj;
                if (s8dVar4 == null) {
                    kp7Var.J1.setImageDrawable(null);
                    kp7Var.s1.setText(pm.J2(pm.S2(rf6.M0(2131747879, null), -1, 0, new zf7(kp7Var, str4, b3), null), true, pm.M(2.6666667f), pm.M(1.0f)));
                } else {
                    Drawable mutate = kp7Var.getContext().getResources().getDrawable(R.drawable.msg_text_check).mutate();
                    bwe.x(kp7Var.J1, mutate, ave.p6, kp7Var.K0, PorterDuff.Mode.SRC_IN);
                    kp7Var.J1.setImageDrawable(mutate);
                    boolean z2 = s8dVar4.contact;
                    aa6 aa6Var = kp7Var.s1;
                    if (z2) {
                        aa6Var.setText(pm.J2(pm.S2(rf6.M0(2131747880, null), -1, 0, new zf7(kp7Var, s8dVar4, (byte) 22), null), true, pm.M(2.6666667f), pm.M(1.0f)));
                    } else {
                        aa6Var.setText(rf6.M0(2131747878, null));
                    }
                }
                kp7Var.D0(false);
                break;
            case 14:
                rq7 rq7Var = (rq7) obj3;
                jxb jxbVar = (jxb) obj;
                ((zf7) obj2).run();
                if (jxbVar != null && "HIDDEN_CHANNELS_LIMIT".equals(jxbVar.text) && !rq7Var.h) {
                    os2.v(null, 2131747838, j41.b0(rq7Var), R.raw.error, 36);
                    break;
                }
                break;
            case 15:
                ArrayList arrayList3 = (ArrayList) obj3;
                wf0[] wf0VarArr = (wf0[]) obj2;
                dpd dpdVar = (dpd) obj;
                if (dpdVar != null && dpdVar.set != null) {
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        String str5 = (String) arrayList3.get(i3);
                        int i4 = 0;
                        while (true) {
                            if (i4 < dpdVar.packs.size()) {
                                if (dpdVar.packs.get(i4).documents.isEmpty() || !TextUtils.equals(dpdVar.packs.get(i4).emoticon, str5)) {
                                    i4++;
                                } else {
                                    long longValue = dpdVar.packs.get(i4).documents.get(0).longValue();
                                    for (int i5 = 0; i5 < dpdVar.documents.size(); i5++) {
                                        if (dpdVar.documents.get(i5).id == longValue) {
                                            document = dpdVar.documents.get(i5);
                                        }
                                    }
                                }
                            }
                        }
                        document = null;
                        if (document != null) {
                            wf0VarArr[i3].k(tq5.c(document), "40_40", tq5.d(le4.y(document.thumbs, 40, false, null, false), document), "40_40", wx3.f(str5), null);
                        }
                    }
                    break;
                }
                break;
            case 16:
                ((String[]) obj3)[0] = (String) obj;
                ((fw7) obj2).run();
                break;
            case 17:
                mz7.x((nxc) obj3, rf6.a0(null, null, ((Boolean) obj).booleanValue() ? 2131749371 : 2131749484, (String) obj2), null);
                break;
            case 18:
                ((xz7) obj3).o0((View) obj2, (String) obj);
                break;
            case 19:
                sdb sdbVar = (sdb) obj3;
                meb mebVar = (meb) obj2;
                int max = Math.max(0, Math.max(((Integer) obj).intValue() - mebVar.getBottomPadding2(), sdbVar.d2 - mebVar.getPaddingUnderContainer()));
                sdbVar.K();
                if (max > 0) {
                    p54 p54Var = sdbVar.n0;
                    if ((p54Var instanceof rse) && ((rse) p54Var).getEditText().isFocused()) {
                        z = true;
                        animatorSet = sdbVar.t1;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        sdbVar.t1 = new AnimatorSet();
                        arrayList = new ArrayList();
                        j38 j38Var = sdbVar.H0;
                        Property property = View.TRANSLATION_Y;
                        arrayList.add(ObjectAnimator.ofFloat(j38Var, (Property<j38, Float>) property, max <= 0 ? Math.min(0.0f, ((-max) / 2.0f) - pm.M(8.0f)) : 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(sdbVar.x0, (Property<p28, Float>) property, max <= 0 ? Math.min(0, pm.M(40.0f) + (-max)) : 0));
                        h7 h7Var = sdbVar.A0;
                        Property property2 = View.ALPHA;
                        arrayList.add(ObjectAnimator.ofFloat(h7Var, (Property<h7, Float>) property2, !z ? 0.0f : 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(sdbVar.f0, (Property<k18, Float>) property2, (z || sdbVar.h1) ? 1.0f : 0.0f));
                        g18 g18Var = sdbVar.e0;
                        if (z && !sdbVar.h1) {
                            f = 0.0f;
                        }
                        arrayList.add(ObjectAnimator.ofFloat(g18Var, (Property<g18, Float>) property2, f));
                        sdbVar.N0();
                        sdbVar.t1.playTogether(arrayList);
                        AnimatorSet animatorSet2 = sdbVar.t1;
                        if (z) {
                            animatorSet2.setDuration(350L);
                            sdbVar.t1.setInterpolator(t43.h);
                        } else {
                            animatorSet2.setDuration(250L);
                            sdbVar.t1.setInterpolator(kb.w);
                        }
                        sdbVar.t1.start();
                        for (i = 0; i < arrayList.size(); i++) {
                            ((Animator) arrayList.get(i)).setDuration(z ? 350L : 250L);
                            ((Animator) arrayList.get(i)).setInterpolator(z ? t43.h : kb.w);
                            ((Animator) arrayList.get(i)).start();
                        }
                        if (!z) {
                            sdbVar.J0(false);
                        }
                        if (sdbVar.N1 != z) {
                            sdbVar.W();
                        }
                        sdbVar.N1 = z;
                        break;
                    }
                }
                z = false;
                animatorSet = sdbVar.t1;
                if (animatorSet != null) {
                }
                sdbVar.t1 = new AnimatorSet();
                arrayList = new ArrayList();
                j38 j38Var2 = sdbVar.H0;
                Property property3 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(j38Var2, (Property<j38, Float>) property3, max <= 0 ? Math.min(0.0f, ((-max) / 2.0f) - pm.M(8.0f)) : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(sdbVar.x0, (Property<p28, Float>) property3, max <= 0 ? Math.min(0, pm.M(40.0f) + (-max)) : 0));
                h7 h7Var2 = sdbVar.A0;
                Property property22 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(h7Var2, (Property<h7, Float>) property22, !z ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(sdbVar.f0, (Property<k18, Float>) property22, (z || sdbVar.h1) ? 1.0f : 0.0f));
                g18 g18Var2 = sdbVar.e0;
                if (z) {
                    f = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(g18Var2, (Property<g18, Float>) property22, f));
                sdbVar.N0();
                sdbVar.t1.playTogether(arrayList);
                AnimatorSet animatorSet22 = sdbVar.t1;
                if (z) {
                }
                sdbVar.t1.start();
                while (i < arrayList.size()) {
                }
                if (!z) {
                }
                if (sdbVar.N1 != z) {
                }
                sdbVar.N1 = z;
                break;
            case 20:
                g38 g38Var = (g38) obj3;
                w28 w28Var = (w28) obj2;
                a6g a6gVar = (a6g) obj;
                if (a6gVar != null) {
                    w28Var.dismiss();
                    g38Var.s0(false);
                    g38Var.U(g38Var.g0(a6gVar));
                    break;
                }
                break;
            case 21:
                g38 g38Var2 = (g38) obj3;
                da6 da6Var = (da6) obj2;
                r96 r96Var = (r96) obj;
                if (da6Var != null) {
                    int i6 = g38Var2.l1;
                    da6Var.z0 = r96Var;
                    da6Var.v0.b(i6, r96Var, false);
                    da6Var.m();
                    g38Var2.U(da6Var);
                    break;
                } else {
                    g38Var2.U(g38Var2.Z(r96Var));
                    break;
                }
            case 22:
                xb8 xb8Var = (xb8) obj3;
                vh1 vh1Var = (vh1) obj;
                xb8Var.n3 = vh1Var;
                z76.j1(new wv0(xb8Var, (byte) 9), (osd) obj2, vh1Var, xb8Var.f1, true);
                efb efbVar = xb8Var.n0;
                if (efbVar != null) {
                    efbVar.n1 = false;
                    efbVar.U();
                    break;
                }
                break;
            case 23:
                sn8 sn8Var = (sn8) obj3;
                e eVar = (e) obj2;
                Long l = (Long) obj;
                Bundle bundle2 = new Bundle();
                if (l.longValue() >= 0) {
                    bundle2.putLong("user_id", l.longValue());
                } else {
                    bundle2.putLong("chat_id", -l.longValue());
                }
                eVar.presentFragment(new ProfileActivity(bundle2, null));
                sn8Var.b(false);
                break;
            case 24:
                ProfileActivity profileActivity = (ProfileActivity) obj3;
                t8d t8dVar = (t8d) obj2;
                elb elbVar = (elb) obj;
                RectF rectF = ProfileActivity.o7;
                vyd vydVar = new vyd();
                vydVar.birthday = elbVar;
                elb elbVar2 = t8dVar.birthday;
                t8dVar.flags2 |= 32;
                t8dVar.birthday = elbVar;
                profileActivity.getMessagesController().n2();
                profileActivity.getConnectionsManager().sendRequest(vydVar, new z78((Object) profileActivity, (Object) t8dVar, (Object) elbVar2, (byte) 7), 1024);
                break;
            case 25:
                ProfileActivity profileActivity2 = (ProfileActivity) obj3;
                RectF rectF2 = ProfileActivity.o7;
                profileActivity2.getClass();
                ((bf) obj2).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    neb D = neb.D(profileActivity2.getParentActivity(), profileActivity2.getCurrentAccount());
                    long a = profileActivity2.a();
                    D.R = a;
                    eeb eebVar = D.g1;
                    if (eebVar != null) {
                        eebVar.setDialogId(a);
                    }
                    D.R(null);
                    break;
                }
                break;
            case 26:
                lx8 lx8Var = (lx8) obj3;
                String str6 = (String) obj2;
                dpd dpdVar2 = (dpd) obj;
                TLRPC.Document i7 = q5a.i(dpdVar2, str6);
                if (i7 == null) {
                    StringBuilder p = qp8.p("couldn't find ", str6, " sticker in EmojiAnimations");
                    String[] strArr = ox8.s;
                    qe4.d(p.toString());
                    break;
                } else {
                    nx8 nx8Var = new nx8(null);
                    lx8Var.c = nx8Var;
                    lx8Var.e.add(nx8Var);
                    int f2 = by3.f();
                    lx8Var.c.L(0);
                    nx8 nx8Var2 = lx8Var.c;
                    String str7 = f2 + "_" + f2 + "_precache";
                    nv8 nv8Var = new nv8(lx8Var, (byte) 4);
                    nx8Var2.getClass();
                    nx8Var2.k1 = new mx8(new Runnable[]{nv8Var});
                    nx8Var2.b0(tq5.c(i7), str7, null, null, dpdVar2, 0);
                    lx8Var.c.H();
                    lx8Var.g[1] = true;
                    lx8Var.a();
                    break;
                }
            case 27:
                sja sjaVar = (sja) obj3;
                kxc kxcVar = (kxc) obj2;
                String str8 = (String) obj;
                b0b b0bVar = sjaVar.e;
                int i8 = kxcVar.collection_id;
                b0bVar.getClass();
                bje bjeVar = new bje();
                int i9 = b0bVar.a;
                bjeVar.peer = gg7.w1(i9).n1(b0bVar.b);
                bjeVar.collection_id = i8;
                bjeVar.title = str8;
                ConnectionsManager.getInstance(i9).sendRequest(bjeVar, null);
                kxcVar.title = str8;
                sjaVar.f(true);
                break;
            case 28:
                h59 h59Var = (h59) obj3;
                e59 e59Var = (e59) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (!e59Var.G && e59Var.e == null) {
                    h59Var.E0(e59Var, bitmap2);
                    break;
                }
                break;
            default:
                bf bfVar = (bf) obj2;
                Boolean bool2 = (Boolean) obj;
                ((th9) obj3).Z1 = bool2.booleanValue();
                if (bool2.booleanValue()) {
                    bfVar.r(400L);
                    break;
                } else {
                    bfVar.dismiss();
                    break;
                }
        }
    }

    public /* synthetic */ i75(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
