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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aa5 implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ aa5(c cVar, la5 la5Var, nqf nqfVar) {
        this.a = (byte) 1;
        this.b = la5Var;
        this.c = nqfVar;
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
    @Override // d8f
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
                ((c) obj3).q.put((TL_wallet.walletTransaction) obj, (d8f) obj2);
                break;
            case 1:
                la5 la5Var = (la5) obj3;
                nqf nqfVar = (nqf) obj2;
                String str = (String) obj;
                if (str != null) {
                    la5Var.close();
                    c.o("prepare disable backup, failed to save secret phrase to local storage: ".concat(str));
                    nqfVar.a(null, str);
                    break;
                } else {
                    c.V("prepare disable backup: done!");
                    nqfVar.a(la5Var, null);
                    break;
                }
            case 2:
                c cVar = (c) obj3;
                pqf pqfVar = (pqf) obj2;
                String str2 = (String) obj;
                if (str2 != null) {
                    c.o("disableBackupWithoutUpdatingPhrase: ".concat(str2));
                    pqfVar.a(str2);
                    break;
                } else {
                    c.V("sending disableBackup to server");
                    ba8.a(cVar.a, new tb((byte) 6), null, null, null, new mq0(cVar, pqfVar, b2), true, true, new h64((r45) null, (q95) null));
                    break;
                }
            case 3:
                za5 za5Var = (za5) obj3;
                za5Var.l = false;
                yv7.f(za5Var.a).k(yv7.k4, new Object[0]);
                ((bsf) obj2).a((String) obj);
                break;
            case 4:
                nm.h3(new rj4((oc5) obj3, (en3) obj2, (String) obj, b3));
                break;
            case 5:
                ((oa5) obj3).close();
                ((aa5) obj2).a((String) obj);
                break;
            case 6:
                ((sc5) obj3).h = false;
                ((yb5) obj2).a(null, (String) obj);
                break;
            case 7:
                ((oa5) obj3).close();
                ((sh7) obj2).a((String) obj);
                break;
            case 8:
                ((oa5) obj3).close();
                ((sh7) obj2).a((String) obj);
                break;
            case 9:
                zf5 zf5Var = (zf5) obj3;
                ((ub) obj2).setVisibility(0);
                zf5Var.c = (Bitmap) obj;
                Paint paint = new Paint(1);
                zf5Var.d = paint;
                Bitmap bitmap = zf5Var.c;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                zf5Var.e = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                nm.i(colorMatrix, aje.I.o() ? 0.05f : 0.25f);
                nm.h(colorMatrix, aje.I.o() ? -0.02f : -0.04f);
                zf5Var.d.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            case 10:
                zc6 zc6Var = (zc6) obj3;
                qzc[] qzcVarArr = (qzc[]) obj2;
                qzc qzcVar = (qzc) obj;
                zc6Var.c();
                if (qzcVar != null) {
                    long j = qzcVarArr[0].id;
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", qzcVar.id);
                    zc6Var.v(new iw0(bundle, qzcVar, qzcVarArr, j), false);
                    break;
                }
                break;
            case 11:
                vm8 vm8Var = (vm8) obj3;
                yg6 yg6Var = (yg6) obj2;
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                if (vm8Var != null) {
                    vm8Var.a();
                }
                if (yg6Var != null) {
                    yg6Var.c(surfaceTexture);
                    break;
                } else if (surfaceTexture != null) {
                    surfaceTexture.release();
                    break;
                }
                break;
            case 12:
                cp7 cp7Var = (cp7) obj3;
                String str3 = (String) obj2;
                List<qzc> list = (List) obj;
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = cp7Var.Z1;
                arrayList2.clear();
                if (list != null) {
                    for (qzc qzcVar2 : list) {
                        if (qzcVar2 != null && !hashSet.contains(Long.valueOf(qzcVar2.id)) && cp7Var.U0(qzcVar2)) {
                            arrayList2.add(qzcVar2);
                            hashSet.add(Long.valueOf(qzcVar2.id));
                        }
                    }
                }
                Boolean bool = cp7Var.l2;
                if (bool == null || !bool.booleanValue()) {
                    cp7Var.X0(true, true);
                    break;
                } else {
                    aa5 aa5Var = new aa5(cp7Var, hashSet, b3);
                    gj7 w1 = gj7.w1(b6f.w0);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(b6f.w0);
                    if (str3 == null || str3.isEmpty()) {
                        nm.h3(new qz(aa5Var, (byte) 21));
                    } else {
                        rtd rtdVar = new rtd();
                        rtdVar.q = str3;
                        rtdVar.limit = 50;
                        i2 = connectionsManager.sendRequest(rtdVar, new wm(w1, aa5Var, b2));
                    }
                    cp7Var.g2 = i2;
                    break;
                }
                break;
            case 13:
                cp7 cp7Var2 = (cp7) obj3;
                HashSet hashSet2 = (HashSet) obj2;
                List<qzc> list2 = (List) obj;
                if (list2 != null) {
                    for (qzc qzcVar3 : list2) {
                        if (qzcVar3 != null && !hashSet2.contains(Long.valueOf(qzcVar3.id)) && cp7Var2.U0(qzcVar3)) {
                            cp7Var2.Z1.add(qzcVar3);
                            hashSet2.add(Long.valueOf(qzcVar3.id));
                        }
                    }
                }
                cp7Var2.X0(true, true);
                break;
            case 14:
                ls7 ls7Var = (ls7) obj3;
                String str4 = (String) obj2;
                qzc qzcVar4 = (qzc) obj;
                if (qzcVar4 == null) {
                    ls7Var.J1.setImageDrawable(null);
                    ls7Var.s1.setText(nm.J2(nm.S2(ki6.M0(2131747912, null), -1, 0, new yj7(ls7Var, str4, (byte) 18), null), true, nm.M(2.6666667f), nm.M(1.0f)));
                } else {
                    Drawable mutate = ls7Var.getContext().getResources().getDrawable(R.drawable.msg_text_check).mutate();
                    cke.x(ls7Var.J1, mutate, aje.p6, ls7Var.K0, PorterDuff.Mode.SRC_IN);
                    ls7Var.J1.setImageDrawable(mutate);
                    boolean z2 = qzcVar4.contact;
                    kd6 kd6Var = ls7Var.s1;
                    if (z2) {
                        kd6Var.setText(nm.J2(nm.S2(ki6.M0(2131747913, null), -1, 0, new yj7(ls7Var, qzcVar4, (byte) 19), null), true, nm.M(2.6666667f), nm.M(1.0f)));
                    } else {
                        kd6Var.setText(ki6.M0(2131747911, null));
                    }
                }
                ls7Var.E0(false);
                break;
            case 15:
                st7 st7Var = (st7) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((yj7) obj2).run();
                if (tL_error != null && "HIDDEN_CHANNELS_LIMIT".equals(tL_error.text) && !st7Var.h) {
                    du2.v(null, 2131747871, u41.b0(st7Var), R.raw.error, 36);
                    break;
                }
                break;
            case 16:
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
                            cg0VarArr[i3].k(yt5.b(document), "40_40", yt5.c(og4.y(document.thumbs, 40, false, null, false), document), "40_40", nz3.f(str5), null);
                        }
                    }
                    break;
                }
                break;
            case 17:
                ((String[]) obj3)[0] = (String) obj;
                ((gz7) obj2).run();
                break;
            case 18:
                d28.x((TL_stars.TL_starGiftUnique) obj3, ki6.a0(null, null, ((Boolean) obj).booleanValue() ? 2131749371 : 2131749484, (String) obj2), null);
                break;
            case 19:
                ((q28) obj3).o0((View) obj2, (String) obj);
                break;
            case 20:
                bjb bjbVar = (bjb) obj3;
                wjb wjbVar = (wjb) obj2;
                int max = Math.max(0, Math.max(((Integer) obj).intValue() - wjbVar.getBottomPadding2(), bjbVar.d2 - wjbVar.getPaddingUnderContainer()));
                bjbVar.K();
                if (max > 0) {
                    n74 n74Var = bjbVar.n0;
                    if ((n74Var instanceof tge) && ((tge) n74Var).getEditText().isFocused()) {
                        z = true;
                        animatorSet = bjbVar.t1;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        bjbVar.t1 = new AnimatorSet();
                        arrayList = new ArrayList();
                        b68 b68Var = bjbVar.H0;
                        Property property = View.TRANSLATION_Y;
                        arrayList.add(ObjectAnimator.ofFloat(b68Var, (Property<b68, Float>) property, max <= 0 ? Math.min(0.0f, ((-max) / 2.0f) - nm.M(8.0f)) : 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(bjbVar.x0, (Property<h58, Float>) property, max <= 0 ? Math.min(0, nm.M(40.0f) + (-max)) : 0));
                        f7 f7Var = bjbVar.A0;
                        Property property2 = View.ALPHA;
                        arrayList.add(ObjectAnimator.ofFloat(f7Var, (Property<f7, Float>) property2, !z ? 0.0f : 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(bjbVar.f0, (Property<b48, Float>) property2, (z || bjbVar.h1) ? 1.0f : 0.0f));
                        x38 x38Var = bjbVar.e0;
                        if (z && !bjbVar.h1) {
                            f = 0.0f;
                        }
                        arrayList.add(ObjectAnimator.ofFloat(x38Var, (Property<x38, Float>) property2, f));
                        bjbVar.N0();
                        bjbVar.t1.playTogether(arrayList);
                        AnimatorSet animatorSet2 = bjbVar.t1;
                        if (z) {
                            animatorSet2.setDuration(350L);
                            bjbVar.t1.setInterpolator(h63.h);
                        } else {
                            animatorSet2.setDuration(250L);
                            bjbVar.t1.setInterpolator(ib.w);
                        }
                        bjbVar.t1.start();
                        for (i = 0; i < arrayList.size(); i++) {
                            ((Animator) arrayList.get(i)).setDuration(z ? 350L : 250L);
                            ((Animator) arrayList.get(i)).setInterpolator(z ? h63.h : ib.w);
                            ((Animator) arrayList.get(i)).start();
                        }
                        if (!z) {
                            bjbVar.J0(false);
                        }
                        if (bjbVar.N1 != z) {
                            bjbVar.W();
                        }
                        bjbVar.N1 = z;
                        break;
                    }
                }
                z = false;
                animatorSet = bjbVar.t1;
                if (animatorSet != null) {
                }
                bjbVar.t1 = new AnimatorSet();
                arrayList = new ArrayList();
                b68 b68Var2 = bjbVar.H0;
                Property property3 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(b68Var2, (Property<b68, Float>) property3, max <= 0 ? Math.min(0.0f, ((-max) / 2.0f) - nm.M(8.0f)) : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(bjbVar.x0, (Property<h58, Float>) property3, max <= 0 ? Math.min(0, nm.M(40.0f) + (-max)) : 0));
                f7 f7Var2 = bjbVar.A0;
                Property property22 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(f7Var2, (Property<f7, Float>) property22, !z ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(bjbVar.f0, (Property<b48, Float>) property22, (z || bjbVar.h1) ? 1.0f : 0.0f));
                x38 x38Var2 = bjbVar.e0;
                if (z) {
                    f = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(x38Var2, (Property<x38, Float>) property22, f));
                bjbVar.N0();
                bjbVar.t1.playTogether(arrayList);
                AnimatorSet animatorSet22 = bjbVar.t1;
                if (z) {
                }
                bjbVar.t1.start();
                while (i < arrayList.size()) {
                }
                if (!z) {
                }
                if (bjbVar.N1 != z) {
                }
                bjbVar.N1 = z;
                break;
            case 21:
                y58 y58Var = (y58) obj3;
                o58 o58Var = (o58) obj2;
                kuf kufVar = (kuf) obj;
                if (kufVar != null) {
                    o58Var.dismiss();
                    y58Var.s0(false);
                    y58Var.U(y58Var.g0(kufVar));
                    break;
                }
                break;
            case 22:
                y58 y58Var2 = (y58) obj3;
                nd6 nd6Var = (nd6) obj2;
                bd6 bd6Var = (bd6) obj;
                if (nd6Var != null) {
                    int i6 = y58Var2.l1;
                    nd6Var.z0 = bd6Var;
                    nd6Var.v0.b(i6, bd6Var, false);
                    nd6Var.m();
                    y58Var2.U(nd6Var);
                    break;
                } else {
                    y58Var2.U(y58Var2.Z(bd6Var));
                    break;
                }
            case 23:
                bf8 bf8Var = (bf8) obj3;
                ji1 ji1Var = (ji1) obj;
                bf8Var.n3 = ji1Var;
                gb6.j1(new hw0(bf8Var, (byte) 9), (ahd) obj2, ji1Var, bf8Var.f1, true);
                qkb qkbVar = bf8Var.n0;
                if (qkbVar != null) {
                    qkbVar.n1 = false;
                    qkbVar.U();
                    break;
                }
                break;
            case 24:
                vq8 vq8Var = (vq8) obj3;
                e eVar = (e) obj2;
                Long l = (Long) obj;
                Bundle bundle2 = new Bundle();
                if (l.longValue() >= 0) {
                    bundle2.putLong("user_id", l.longValue());
                } else {
                    bundle2.putLong("chat_id", -l.longValue());
                }
                eVar.presentFragment(new ProfileActivity(bundle2, null));
                vq8Var.b(false);
                break;
            case 25:
                ProfileActivity profileActivity = (ProfileActivity) obj3;
                rzc rzcVar = (rzc) obj2;
                gqb gqbVar = (gqb) obj;
                RectF rectF = ProfileActivity.o7;
                ymd ymdVar = new ymd();
                ymdVar.birthday = gqbVar;
                gqb gqbVar2 = rzcVar.birthday;
                rzcVar.flags2 |= 32;
                rzcVar.birthday = gqbVar;
                profileActivity.getMessagesController().n2();
                profileActivity.getConnectionsManager().sendRequest(ymdVar, new zv8(profileActivity, rzcVar, gqbVar2, (byte) 4), 1024);
                break;
            case 26:
                ProfileActivity profileActivity2 = (ProfileActivity) obj3;
                RectF rectF2 = ProfileActivity.o7;
                profileActivity2.getClass();
                ((ze) obj2).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    xjb D = xjb.D(profileActivity2.getParentActivity(), profileActivity2.getCurrentAccount());
                    long a = profileActivity2.a();
                    D.R = a;
                    njb njbVar = D.g1;
                    if (njbVar != null) {
                        njbVar.setDialogId(a);
                    }
                    D.R(null);
                    break;
                }
                break;
            case 27:
                x09 x09Var = (x09) obj3;
                String str6 = (String) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                TLRPC.Document i7 = v9a.i(tL_messages_stickerSet2, str6);
                if (i7 == null) {
                    StringBuilder p = vs8.p("couldn't find ", str6, " sticker in EmojiAnimations");
                    String[] strArr = a19.s;
                    tg4.d(p.toString());
                    break;
                } else {
                    z09 z09Var = new z09(null);
                    x09Var.c = z09Var;
                    x09Var.e.add(z09Var);
                    int f2 = rz3.f();
                    x09Var.c.L(0);
                    z09 z09Var2 = x09Var.c;
                    String str7 = f2 + "_" + f2 + "_precache";
                    qy8 qy8Var = new qy8(x09Var, (byte) 5);
                    z09Var2.getClass();
                    z09Var2.k1 = new y09(new Runnable[]{qy8Var});
                    z09Var2.b0(yt5.b(i7), str7, null, null, tL_messages_stickerSet2, 0);
                    x09Var.c.H();
                    x09Var.g[1] = true;
                    x09Var.a();
                    break;
                }
            case 28:
                loa loaVar = (loa) obj3;
                iqc iqcVar = (iqc) obj2;
                String str8 = (String) obj;
                e5b e5bVar = loaVar.e;
                int i8 = iqcVar.collection_id;
                e5bVar.getClass();
                d7e d7eVar = new d7e();
                int i9 = e5bVar.a;
                d7eVar.peer = gj7.w1(i9).n1(e5bVar.b);
                d7eVar.collection_id = i8;
                d7eVar.title = str8;
                ConnectionsManager.getInstance(i9).sendRequest(d7eVar, null);
                iqcVar.title = str8;
                loaVar.f(true);
                break;
            default:
                w89 w89Var = (w89) obj3;
                t89 t89Var = (t89) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (!t89Var.G && t89Var.e == null) {
                    w89Var.E0(t89Var, bitmap2);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ aa5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
