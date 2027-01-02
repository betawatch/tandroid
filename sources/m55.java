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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class m55 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ m55(c cVar, w55 w55Var, a2g a2gVar) {
        this.a = (byte) 0;
        this.b = w55Var;
        this.c = a2gVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02f8  */
    @Override // xjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        dsb dsbVar;
        boolean z;
        AnimatorSet animatorSet;
        ArrayList arrayList;
        int i;
        byte b = this.a;
        byte b2 = 21;
        float f = 1.0f;
        byte b3 = 9;
        byte b4 = 3;
        int i2 = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                w55 w55Var = (w55) obj3;
                a2g a2gVar = (a2g) obj2;
                String str = (String) obj;
                if (str != null) {
                    w55Var.close();
                    c.o("prepare disable backup, failed to save secret phrase to local storage: ".concat(str));
                    a2gVar.a(null, str);
                    break;
                } else {
                    c.V("prepare disable backup: done!");
                    a2gVar.a(w55Var, null);
                    break;
                }
            case 1:
                c cVar = (c) obj3;
                c2g c2gVar = (c2g) obj2;
                String str2 = (String) obj;
                if (str2 != null) {
                    c.o("disableBackupWithoutUpdatingPhrase: ".concat(str2));
                    c2gVar.a(str2);
                    break;
                } else {
                    c.V("sending disableBackup to server");
                    n6i.a(cVar.a, new vb((byte) 6), null, null, null, new bq0(cVar, c2gVar, b4), true, true, new s24((c55) null, (a55) null));
                    break;
                }
            case 2:
                l65 l65Var = (l65) obj3;
                l65Var.l = false;
                jq7.f(l65Var.a).k(jq7.k4, new Object[0]);
                ((o3g) obj2).a((String) obj);
                break;
            case 3:
                ((z55) obj3).close();
                ((m55) obj2).a((String) obj);
                break;
            case 4:
                pm.h3(new pf4(obj3, obj2, obj, (byte) 14));
                break;
            case 5:
                ((e85) obj3).h = false;
                ((k75) obj2).a(null, (String) obj);
                break;
            case 6:
                ((z55) obj3).close();
                ((ec7) obj2).a((String) obj);
                break;
            case 7:
                ((z55) obj3).close();
                ((ec7) obj2).a((String) obj);
                break;
            case 8:
                ib5 ib5Var = (ib5) obj3;
                ((wb) obj2).setVisibility(0);
                ib5Var.c = (Bitmap) obj;
                Paint paint = new Paint(1);
                ib5Var.d = paint;
                Bitmap bitmap = ib5Var.c;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                ib5Var.e = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                pm.i(colorMatrix, eve.I.o() ? 0.05f : 0.25f);
                pm.h(colorMatrix, eve.I.o() ? -0.02f : -0.04f);
                ib5Var.d.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            case 9:
                m76 m76Var = (m76) obj3;
                w8d[] w8dVarArr = (w8d[]) obj2;
                w8d w8dVar = (w8d) obj;
                m76Var.c();
                if (w8dVar != null) {
                    long j = w8dVarArr[0].id;
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", w8dVar.id);
                    m76Var.v(new tv0(bundle, w8dVar, w8dVarArr, j), false);
                    break;
                }
                break;
            case 10:
                zg8 zg8Var = (zg8) obj3;
                mb6 mb6Var = (mb6) obj2;
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                if (zg8Var != null) {
                    zg8Var.a();
                }
                if (mb6Var != null) {
                    mb6Var.c(surfaceTexture);
                    break;
                } else if (surfaceTexture != null) {
                    surfaceTexture.release();
                    break;
                }
                break;
            case 11:
                mj7 mj7Var = (mj7) obj3;
                String str3 = (String) obj2;
                List<w8d> list = (List) obj;
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = mj7Var.Z1;
                arrayList2.clear();
                if (list != null) {
                    for (w8d w8dVar2 : list) {
                        if (w8dVar2 != null && !hashSet.contains(Long.valueOf(w8dVar2.id)) && mj7Var.U0(w8dVar2)) {
                            arrayList2.add(w8dVar2);
                            hashSet.add(Long.valueOf(w8dVar2.id));
                        }
                    }
                }
                Boolean bool = mj7Var.l2;
                if (bool == null || !bool.booleanValue()) {
                    mj7Var.X0(true, true);
                    break;
                } else {
                    m55 m55Var = new m55((Object) mj7Var, (Object) hashSet, (byte) 12);
                    rd7 w1 = rd7.w1(yhf.w0);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(yhf.w0);
                    if (str3 == null || str3.isEmpty()) {
                        pm.h3(new lz(m55Var, b2));
                    } else {
                        t5e t5eVar = new t5e();
                        t5eVar.q = str3;
                        t5eVar.limit = 50;
                        i2 = connectionsManager.sendRequest(t5eVar, new ym(w1, m55Var, b4));
                    }
                    mj7Var.g2 = i2;
                    break;
                }
                break;
            case 12:
                mj7 mj7Var2 = (mj7) obj3;
                HashSet hashSet2 = (HashSet) obj2;
                List<w8d> list2 = (List) obj;
                if (list2 != null) {
                    for (w8d w8dVar3 : list2) {
                        if (w8dVar3 != null && !hashSet2.contains(Long.valueOf(w8dVar3.id)) && mj7Var2.U0(w8dVar3)) {
                            mj7Var2.Z1.add(w8dVar3);
                            hashSet2.add(Long.valueOf(w8dVar3.id));
                        }
                    }
                }
                mj7Var2.X0(true, true);
                break;
            case 13:
                xm7 xm7Var = (xm7) obj3;
                String str4 = (String) obj2;
                w8d w8dVar4 = (w8d) obj;
                if (w8dVar4 == null) {
                    xm7Var.J1.setImageDrawable(null);
                    xm7Var.s1.setText(pm.J2(pm.S2(md6.M0(2131747879, null), -1, 0, new kd7(xm7Var, str4, b2), null), true, pm.M(2.6666667f), pm.M(1.0f)));
                } else {
                    Drawable mutate = xm7Var.getContext().getResources().getDrawable(R.drawable.msg_text_check).mutate();
                    fwe.x(xm7Var.J1, mutate, eve.p6, xm7Var.K0, PorterDuff.Mode.SRC_IN);
                    xm7Var.J1.setImageDrawable(mutate);
                    boolean z2 = w8dVar4.contact;
                    x76 x76Var = xm7Var.s1;
                    if (z2) {
                        x76Var.setText(pm.J2(pm.S2(md6.M0(2131747880, null), -1, 0, new kd7(xm7Var, w8dVar4, (byte) 22), null), true, pm.M(2.6666667f), pm.M(1.0f)));
                    } else {
                        x76Var.setText(md6.M0(2131747878, null));
                    }
                }
                xm7Var.E0(false);
                break;
            case 14:
                eo7 eo7Var = (eo7) obj3;
                bvb bvbVar = (bvb) obj;
                ((kd7) obj2).run();
                if (bvbVar != null && "HIDDEN_CHANNELS_LIMIT".equals(bvbVar.text) && !eo7Var.h) {
                    sr2.u(null, 2131747838, d41.b0(eo7Var), R.raw.error, 36);
                    break;
                }
                break;
            case 15:
                ArrayList arrayList3 = (ArrayList) obj3;
                vf0[] vf0VarArr = (vf0[]) obj2;
                jpd jpdVar = (jpd) obj;
                if (jpdVar != null && jpdVar.set != null) {
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        String str5 = (String) arrayList3.get(i3);
                        int i4 = 0;
                        while (true) {
                            if (i4 < jpdVar.packs.size()) {
                                if (jpdVar.packs.get(i4).documents.isEmpty() || !TextUtils.equals(jpdVar.packs.get(i4).emoticon, str5)) {
                                    i4++;
                                } else {
                                    long longValue = jpdVar.packs.get(i4).documents.get(0).longValue();
                                    for (int i5 = 0; i5 < jpdVar.documents.size(); i5++) {
                                        if (jpdVar.documents.get(i5).id == longValue) {
                                            dsbVar = jpdVar.documents.get(i5);
                                        }
                                    }
                                }
                            }
                        }
                        dsbVar = null;
                        if (dsbVar != null) {
                            vf0VarArr[i3].k(vo5.b(dsbVar), "40_40", vo5.c(sc4.y(dsbVar.thumbs, 40, false, null, false), dsbVar), "40_40", lw3.f(str5), null);
                        }
                    }
                    break;
                }
                break;
            case 16:
                ((String[]) obj3)[0] = (String) obj;
                ((qt7) obj2).run();
                break;
            case 17:
                ww7.x((kxc) obj3, md6.a0(null, null, ((Boolean) obj).booleanValue() ? 2131749371 : 2131749484, (String) obj2), null);
                break;
            case 18:
                ((hx7) obj3).n0((View) obj2, (String) obj);
                break;
            case 19:
                j8b j8bVar = (j8b) obj3;
                d9b d9bVar = (d9b) obj2;
                int max = Math.max(0, Math.max(((Integer) obj).intValue() - d9bVar.getBottomPadding2(), j8bVar.d2 - d9bVar.getPaddingUnderContainer()));
                j8bVar.K();
                if (max > 0) {
                    y34 y34Var = j8bVar.n0;
                    if ((y34Var instanceof wse) && ((wse) y34Var).getEditText().isFocused()) {
                        z = true;
                        animatorSet = j8bVar.t1;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        j8bVar.t1 = new AnimatorSet();
                        arrayList = new ArrayList();
                        t08 t08Var = j8bVar.H0;
                        Property property = View.TRANSLATION_Y;
                        arrayList.add(ObjectAnimator.ofFloat(t08Var, (Property<t08, Float>) property, max <= 0 ? Math.min(0.0f, ((-max) / 2.0f) - pm.M(8.0f)) : 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(j8bVar.x0, (Property<zz7, Float>) property, max <= 0 ? Math.min(0, pm.M(40.0f) + (-max)) : 0));
                        h7 h7Var = j8bVar.A0;
                        Property property2 = View.ALPHA;
                        arrayList.add(ObjectAnimator.ofFloat(h7Var, (Property<h7, Float>) property2, !z ? 0.0f : 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(j8bVar.f0, (Property<uy7, Float>) property2, (z || j8bVar.h1) ? 1.0f : 0.0f));
                        qy7 qy7Var = j8bVar.e0;
                        if (z && !j8bVar.h1) {
                            f = 0.0f;
                        }
                        arrayList.add(ObjectAnimator.ofFloat(qy7Var, (Property<qy7, Float>) property2, f));
                        j8bVar.N0();
                        j8bVar.t1.playTogether(arrayList);
                        AnimatorSet animatorSet2 = j8bVar.t1;
                        if (z) {
                            animatorSet2.setDuration(350L);
                            j8bVar.t1.setInterpolator(q33.h);
                        } else {
                            animatorSet2.setDuration(250L);
                            j8bVar.t1.setInterpolator(kb.w);
                        }
                        j8bVar.t1.start();
                        for (i = 0; i < arrayList.size(); i++) {
                            ((Animator) arrayList.get(i)).setDuration(z ? 350L : 250L);
                            ((Animator) arrayList.get(i)).setInterpolator(z ? q33.h : kb.w);
                            ((Animator) arrayList.get(i)).start();
                        }
                        if (!z) {
                            j8bVar.J0(false);
                        }
                        if (j8bVar.N1 != z) {
                            j8bVar.W();
                        }
                        j8bVar.N1 = z;
                        break;
                    }
                }
                z = false;
                animatorSet = j8bVar.t1;
                if (animatorSet != null) {
                }
                j8bVar.t1 = new AnimatorSet();
                arrayList = new ArrayList();
                t08 t08Var2 = j8bVar.H0;
                Property property3 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(t08Var2, (Property<t08, Float>) property3, max <= 0 ? Math.min(0.0f, ((-max) / 2.0f) - pm.M(8.0f)) : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(j8bVar.x0, (Property<zz7, Float>) property3, max <= 0 ? Math.min(0, pm.M(40.0f) + (-max)) : 0));
                h7 h7Var2 = j8bVar.A0;
                Property property22 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(h7Var2, (Property<h7, Float>) property22, !z ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(j8bVar.f0, (Property<uy7, Float>) property22, (z || j8bVar.h1) ? 1.0f : 0.0f));
                qy7 qy7Var2 = j8bVar.e0;
                if (z) {
                    f = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(qy7Var2, (Property<qy7, Float>) property22, f));
                j8bVar.N0();
                j8bVar.t1.playTogether(arrayList);
                AnimatorSet animatorSet22 = j8bVar.t1;
                if (z) {
                }
                j8bVar.t1.start();
                while (i < arrayList.size()) {
                }
                if (!z) {
                }
                if (j8bVar.N1 != z) {
                }
                j8bVar.N1 = z;
                break;
            case 20:
                q08 q08Var = (q08) obj3;
                h08 h08Var = (h08) obj2;
                w5g w5gVar = (w5g) obj;
                if (w5gVar != null) {
                    h08Var.dismiss();
                    q08Var.s0(false);
                    q08Var.U(q08Var.g0(w5gVar));
                    break;
                }
                break;
            case 21:
                q08 q08Var2 = (q08) obj3;
                a86 a86Var = (a86) obj2;
                o76 o76Var = (o76) obj;
                if (a86Var != null) {
                    int i6 = q08Var2.l1;
                    a86Var.z0 = o76Var;
                    a86Var.v0.b(i6, o76Var, false);
                    a86Var.m();
                    q08Var2.U(a86Var);
                    break;
                } else {
                    q08Var2.U(q08Var2.Z(o76Var));
                    break;
                }
            case 22:
                f98 f98Var = (f98) obj3;
                ph1 ph1Var = (ph1) obj;
                f98Var.n3 = ph1Var;
                u56.j1(new sv0(f98Var, b3), (usd) obj2, ph1Var, f98Var.f1, true);
                v9b v9bVar = f98Var.n0;
                if (v9bVar != null) {
                    v9bVar.n1 = false;
                    v9bVar.U();
                    break;
                }
                break;
            case 23:
                tk8 tk8Var = (tk8) obj3;
                e eVar = (e) obj2;
                Long l = (Long) obj;
                Bundle bundle2 = new Bundle();
                if (l.longValue() >= 0) {
                    bundle2.putLong("user_id", l.longValue());
                } else {
                    bundle2.putLong("chat_id", -l.longValue());
                }
                eVar.presentFragment(new ProfileActivity(bundle2, null));
                tk8Var.b(false);
                break;
            case 24:
                ProfileActivity profileActivity = (ProfileActivity) obj3;
                x8d x8dVar = (x8d) obj2;
                wfb wfbVar = (wfb) obj;
                RectF rectF = ProfileActivity.o7;
                azd azdVar = new azd();
                azdVar.birthday = wfbVar;
                wfb wfbVar2 = x8dVar.birthday;
                x8dVar.flags2 |= 32;
                x8dVar.birthday = wfbVar;
                profileActivity.getMessagesController().n2();
                profileActivity.getConnectionsManager().sendRequest(azdVar, new k58((Object) profileActivity, (Object) x8dVar, (Object) wfbVar2, (byte) 7), 1024);
                break;
            case 25:
                ProfileActivity profileActivity2 = (ProfileActivity) obj3;
                RectF rectF2 = ProfileActivity.o7;
                profileActivity2.getClass();
                ((bf) obj2).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    e9b D = e9b.D(profileActivity2.getParentActivity(), profileActivity2.getCurrentAccount());
                    long a = profileActivity2.a();
                    D.R = a;
                    v8b v8bVar = D.g1;
                    if (v8bVar != null) {
                        v8bVar.setDialogId(a);
                    }
                    D.R(null);
                    break;
                }
                break;
            case 26:
                ox6 ox6Var = (ox6) obj3;
                String str6 = (String) obj2;
                jpd jpdVar2 = (jpd) obj;
                dsb i7 = d1a.i(jpdVar2, str6);
                if (i7 == null) {
                    StringBuilder p = qm8.p("couldn't find ", str6, " sticker in EmojiAnimations");
                    String[] strArr = gu8.s;
                    xc4.d(p.toString());
                    break;
                } else {
                    fu8 fu8Var = new fu8(null);
                    ox6Var.f = fu8Var;
                    ((ArrayList) ox6Var.g).add(fu8Var);
                    int f2 = pw3.f();
                    ((fu8) ox6Var.f).L(0);
                    fu8 fu8Var2 = (fu8) ox6Var.f;
                    String str7 = f2 + "_" + f2 + "_precache";
                    xs8 xs8Var = new xs8(ox6Var, b4);
                    fu8Var2.getClass();
                    fu8Var2.k1 = new i88(new Runnable[]{xs8Var}, b3);
                    fu8Var2.b0(vo5.b(i7), str7, null, null, jpdVar2, 0);
                    ((fu8) ox6Var.f).H();
                    ((boolean[]) ox6Var.i)[1] = true;
                    ox6Var.b();
                    break;
                }
            case 27:
                cfa cfaVar = (cfa) obj3;
                hxc hxcVar = (hxc) obj2;
                String str8 = (String) obj;
                dva dvaVar = cfaVar.e;
                int i8 = hxcVar.collection_id;
                dvaVar.getClass();
                jje jjeVar = new jje();
                int i9 = dvaVar.a;
                jjeVar.peer = rd7.w1(i9).n1(dvaVar.b);
                jjeVar.collection_id = i8;
                jjeVar.title = str8;
                ConnectionsManager.getInstance(i9).sendRequest(jjeVar, null);
                hxcVar.title = str8;
                cfaVar.f(true);
                break;
            case 28:
                v19 v19Var = (v19) obj3;
                s19 s19Var = (s19) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (!s19Var.G && s19Var.e == null) {
                    v19Var.E0(s19Var, bitmap2);
                    break;
                }
                break;
            default:
                bf bfVar = (bf) obj2;
                Boolean bool2 = (Boolean) obj;
                ((yd9) obj3).Z1 = bool2.booleanValue();
                if (bool2.booleanValue()) {
                    bfVar.r(400L);
                    break;
                } else {
                    bfVar.dismiss();
                    break;
                }
        }
    }

    public /* synthetic */ m55(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
